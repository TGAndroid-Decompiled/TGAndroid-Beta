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
public final class gra extends LinearLayout {
    public final ara a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final ya6 e;
    public boolean f;

    public gra(Context context, ara araVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new ya6(new era(this), j63.h, 380L);
        this.f = true;
        this.a = araVar;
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
            if (!(view instanceof hra) || ((hra) view).F0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final hra a(int i, int i2) {
        return b(i, i2, null, null, ol.M(48.0f), null);
    }

    public final hra b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        ara araVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = araVar.u0;
        } else {
            i4 = araVar.t0;
        }
        if (z2) {
            i5 = araVar.s0;
        } else {
            i5 = araVar.r0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        hra hraVar = new hra(context, this, i4, i5, z, araVar.a);
        hraVar.setTag(Integer.valueOf(i));
        if (str != null) {
            hraVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = ol.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof k79;
            n79 n79Var = hraVar.y;
            if (z3) {
                n79Var.setAnimation((k79) drawable);
            } else if (drawable != null) {
                n79Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                n79Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -ol.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(hraVar, -1, layoutParams);
        hraVar.setOnClickListener(new he(this, hraVar, i, (byte) 17));
        if (str2 != null) {
            hraVar.setContentDescription(str2);
        }
        return hraVar;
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
            ((fra) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        ya6 ya6Var = this.e;
        float f = ya6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / ol.M(46.0f));
        ArrayList arrayList = ya6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            va6 va6Var = (va6) obj;
            fra fraVar = (fra) va6Var.a;
            View view = fraVar.a;
            RectF b = va6Var.b();
            fraVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            fraVar.c(va6Var.c(), min);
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
        xa6 xa6Var = this.e.d;
        return (ol.M(8.0f) * xa6Var.c.a) + xa6Var.f.a;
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
        return f + ol.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        ara araVar = this.a;
        boolean z = this.b;
        if (z) {
            i = araVar.s0;
        } else {
            i = araVar.r0;
        }
        if (z) {
            i2 = araVar.u0;
        } else {
            i2 = araVar.t0;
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
            fra fraVar = (fra) hashMap.get(childAt);
            if (fraVar != null && g(childAt)) {
                arrayList.add(fraVar);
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
            fra fraVar2 = (fra) hashMap.get(childAt2);
            if (fraVar2 != null && !fraVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof hra) {
                    ((hra) childAt2).X();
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
        this.c.put(view, new fra(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
