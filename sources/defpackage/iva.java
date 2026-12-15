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
public final class iva extends LinearLayout {
    public final cva a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final sd6 e;
    public boolean f;

    public iva(Context context, cva cvaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new sd6(new gva(this), f73.h, 380L);
        this.f = true;
        this.a = cvaVar;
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
            if (!(view instanceof jva) || ((jva) view).F0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final jva a(int i, int i2) {
        return b(i, i2, null, null, bm.M(48.0f), null);
    }

    public final jva b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        cva cvaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = cvaVar.u0;
        } else {
            i4 = cvaVar.t0;
        }
        if (z2) {
            i5 = cvaVar.s0;
        } else {
            i5 = cvaVar.r0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        jva jvaVar = new jva(context, this, i4, i5, z, cvaVar.a);
        jvaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            jvaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = bm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof eb9;
            hb9 hb9Var = jvaVar.y;
            if (z3) {
                hb9Var.setAnimation((eb9) drawable);
            } else if (drawable != null) {
                hb9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                hb9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -bm.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(jvaVar, -1, layoutParams);
        jvaVar.setOnClickListener(new ue(this, jvaVar, i, (byte) 17));
        if (str2 != null) {
            jvaVar.setContentDescription(str2);
        }
        return jvaVar;
    }

    public final jva c(int i, int i2, int i3, String str) {
        return b(i, i2, null, null, i3, str);
    }

    public final void d() {
        int i;
        Iterator it = this.c.values().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ((hva) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        sd6 sd6Var = this.e;
        float f = sd6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / bm.M(46.0f));
        ArrayList arrayList = sd6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pd6 pd6Var = (pd6) obj;
            hva hvaVar = (hva) pd6Var.a;
            View view = hvaVar.a;
            RectF b = pd6Var.b();
            hvaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            hvaVar.c(pd6Var.c(), min);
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
        rd6 rd6Var = this.e.d;
        return (bm.M(8.0f) * rd6Var.c.a) + rd6Var.f.a;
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
        return f + bm.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        cva cvaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = cvaVar.s0;
        } else {
            i = cvaVar.r0;
        }
        if (z) {
            i2 = cvaVar.u0;
        } else {
            i2 = cvaVar.t0;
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
                t7Var.setBackground(eyb.c0(i2, i3, -1));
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
            hva hvaVar = (hva) hashMap.get(childAt);
            if (hvaVar != null && g(childAt)) {
                arrayList.add(hvaVar);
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
            hva hvaVar2 = (hva) hashMap.get(childAt2);
            if (hvaVar2 != null && !hvaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof jva) {
                    ((jva) childAt2).X();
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
        this.c.put(view, new hva(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
