package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class gta extends LinearLayout {
    public final ata a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final pb6 e;
    public boolean f;

    public gta(Context context, ata ataVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new pb6(new eta(this), n63.h, 380L);
        this.f = true;
        this.a = ataVar;
        this.b = z;
        setOrientation(0);
        setGravity(21);
    }

    public static int e(View view) {
        int measuredWidth;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (view.getMeasuredWidth() > 0 || (measuredWidth = layoutParams.width) <= 0) {
            measuredWidth = view.getMeasuredWidth();
        }
        return measuredWidth + layoutParams.leftMargin + layoutParams.rightMargin;
    }

    public static boolean g(View view) {
        if (view.getVisibility() != 8) {
            if (!(view instanceof hta) || ((hta) view).F0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final hta a(int i, int i2) {
        return b(i, i2, null, null, ul.M(48.0f), null);
    }

    public final hta b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        ata ataVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = ataVar.u0;
        } else {
            i4 = ataVar.t0;
        }
        if (z2) {
            i5 = ataVar.s0;
        } else {
            i5 = ataVar.r0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        hta htaVar = new hta(context, this, i4, i5, z, ataVar.a);
        htaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            htaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = ul.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof d99;
            g99 g99Var = htaVar.y;
            if (z3) {
                g99Var.setAnimation((d99) drawable);
            } else if (drawable != null) {
                g99Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                g99Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -ul.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(htaVar, -1, layoutParams);
        htaVar.setOnClickListener(new oe(this, htaVar, i, (byte) 17));
        if (str2 != null) {
            htaVar.setContentDescription(str2);
        }
        return htaVar;
    }

    public final void c(int i, int i2, int i3, String str) {
        b(i, i2, null, null, i3, str);
    }

    public final void d() {
        int i;
        Iterator it = this.c.values().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ((fta) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        pb6 pb6Var = this.e;
        float f = pb6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / ul.M(46.0f));
        ArrayList arrayList = pb6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mb6 mb6Var = (mb6) obj;
            fta ftaVar = (fta) mb6Var.a;
            View view = ftaVar.a;
            RectF b = mb6Var.b();
            ftaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            ftaVar.c(mb6Var.c(), min);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                ((t7) childAt).p();
            }
        }
    }

    public float getPillWidth() {
        ob6 ob6Var = this.e.d;
        return (ul.M(8.0f) * ob6Var.c.a) + ob6Var.f.a;
    }

    public float getTargetPillWidth() {
        View childAt;
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            if (g(getChildAt(i))) {
                f += e(childAt);
            }
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        return f + ul.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        ata ataVar = this.a;
        boolean z = this.b;
        if (z) {
            i = ataVar.s0;
        } else {
            i = ataVar.r0;
        }
        if (z) {
            i2 = ataVar.u0;
        } else {
            i2 = ataVar.t0;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                TextView textView = t7Var.F;
                t7Var.setIconColor(i);
                if (textView != null) {
                    textView.setTextColor(i);
                    i3 = 5;
                } else {
                    i3 = 1;
                }
                t7Var.setBackground(svb.f0(i2, i3, -1));
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        HashMap hashMap;
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        ArrayList arrayList = this.d;
        arrayList.clear();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            hashMap = this.c;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            fta ftaVar = (fta) hashMap.get(childAt);
            if (ftaVar != null && g(childAt)) {
                arrayList.add(ftaVar);
            }
            i5++;
        }
        if (!this.f && isLaidOut()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e.m(arrayList, z2);
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            fta ftaVar2 = (fta) hashMap.get(childAt2);
            if (ftaVar2 != null && !ftaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof hta) {
                    ((hta) childAt2).X();
                } else {
                    childAt2.setVisibility(8);
                }
            }
        }
        this.a.invalidate();
    }

    @Override
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.c.put(view, new fta(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
