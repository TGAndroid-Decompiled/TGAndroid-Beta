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
public final class hra extends LinearLayout {
    public final bra a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final ab6 e;
    public boolean f;

    public hra(Context context, bra braVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new ab6(new fra(this), k63.h, 380L);
        this.f = true;
        this.a = braVar;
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
            if (!(view instanceof ira) || ((ira) view).F0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final ira a(int i, int i2) {
        return b(i, i2, null, null, pl.M(48.0f), null);
    }

    public final ira b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        bra braVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = braVar.u0;
        } else {
            i4 = braVar.t0;
        }
        if (z2) {
            i5 = braVar.s0;
        } else {
            i5 = braVar.r0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        ira iraVar = new ira(context, this, i4, i5, z, braVar.a);
        iraVar.setTag(Integer.valueOf(i));
        if (str != null) {
            iraVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = pl.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof l79;
            o79 o79Var = iraVar.y;
            if (z3) {
                o79Var.setAnimation((l79) drawable);
            } else if (drawable != null) {
                o79Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                o79Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -pl.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(iraVar, -1, layoutParams);
        iraVar.setOnClickListener(new ie(this, iraVar, i, (byte) 17));
        if (str2 != null) {
            iraVar.setContentDescription(str2);
        }
        return iraVar;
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
            ((gra) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        ab6 ab6Var = this.e;
        float f = ab6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / pl.M(46.0f));
        ArrayList arrayList = ab6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xa6 xa6Var = (xa6) obj;
            gra graVar = (gra) xa6Var.a;
            View view = graVar.a;
            RectF b = xa6Var.b();
            graVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            graVar.c(xa6Var.c(), min);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof r7) {
                ((r7) childAt).p();
            }
        }
    }

    public float getPillWidth() {
        za6 za6Var = this.e.d;
        return (pl.M(8.0f) * za6Var.c.a) + za6Var.f.a;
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
        return f + pl.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        bra braVar = this.a;
        boolean z = this.b;
        if (z) {
            i = braVar.s0;
        } else {
            i = braVar.r0;
        }
        if (z) {
            i2 = braVar.u0;
        } else {
            i2 = braVar.t0;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                TextView textView = r7Var.F;
                r7Var.setIconColor(i);
                if (textView != null) {
                    textView.setTextColor(i);
                    i3 = 5;
                } else {
                    i3 = 1;
                }
                r7Var.setBackground(wtb.f0(i2, i3, -1));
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
            gra graVar = (gra) hashMap.get(childAt);
            if (graVar != null && g(childAt)) {
                arrayList.add(graVar);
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
            gra graVar2 = (gra) hashMap.get(childAt2);
            if (graVar2 != null && !graVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof ira) {
                    ((ira) childAt2).X();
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
        this.c.put(view, new gra(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
