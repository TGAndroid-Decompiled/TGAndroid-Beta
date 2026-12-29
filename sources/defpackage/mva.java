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
public final class mva extends LinearLayout {
    public final gva a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final ae6 e;
    public boolean f;

    public mva(Context context, gva gvaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new ae6(new kva(this), i63.h, 380L);
        this.f = true;
        this.a = gvaVar;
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
            if (!(view instanceof nva) || ((nva) view).I0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final nva a(int i, int i2) {
        return b(i, i2, null, null, nm.M(48.0f), null);
    }

    public final nva b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        gva gvaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = gvaVar.x0;
        } else {
            i4 = gvaVar.w0;
        }
        if (z2) {
            i5 = gvaVar.v0;
        } else {
            i5 = gvaVar.u0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        nva nvaVar = new nva(context, this, i4, i5, z, gvaVar.a);
        nvaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            nvaVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = nm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof ic9;
            lc9 lc9Var = nvaVar.y;
            if (z3) {
                lc9Var.setAnimation((ic9) drawable);
            } else if (drawable != null) {
                lc9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                lc9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -nm.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(nvaVar, -1, layoutParams);
        nvaVar.setOnClickListener(new yf(this, nvaVar, i, (byte) 17));
        if (str2 != null) {
            nvaVar.setContentDescription(str2);
        }
        return nvaVar;
    }

    public final nva c(int i, int i2, int i3, String str) {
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
            ((lva) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        ae6 ae6Var = this.e;
        float f = ae6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / nm.M(46.0f));
        ArrayList arrayList = ae6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xd6 xd6Var = (xd6) obj;
            lva lvaVar = (lva) xd6Var.a;
            View view = lvaVar.a;
            RectF b = xd6Var.b();
            lvaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            lvaVar.c(xd6Var.c(), min);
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
        zd6 zd6Var = this.e.d;
        return (nm.M(8.0f) * zd6Var.c.a) + zd6Var.f.a;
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
        return f + nm.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        gva gvaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = gvaVar.v0;
        } else {
            i = gvaVar.u0;
        }
        if (z) {
            i2 = gvaVar.x0;
        } else {
            i2 = gvaVar.w0;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                TextView textView = r7Var.I;
                r7Var.setIconColor(i);
                if (textView != null) {
                    textView.setTextColor(i);
                    i3 = 5;
                } else {
                    i3 = 1;
                }
                r7Var.setBackground(yle.d0(i2, i3, -1));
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
            lva lvaVar = (lva) hashMap.get(childAt);
            if (lvaVar != null && g(childAt)) {
                arrayList.add(lvaVar);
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
            lva lvaVar2 = (lva) hashMap.get(childAt2);
            if (lvaVar2 != null && !lvaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof nva) {
                    ((nva) childAt2).Y();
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
        this.c.put(view, new lva(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
