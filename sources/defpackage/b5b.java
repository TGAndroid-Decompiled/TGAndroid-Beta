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
public final class b5b extends LinearLayout {
    public final v4b a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final hk6 e;
    public boolean f;

    public b5b(Context context, v4b v4bVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new hk6(new z4b(this), m93.h, 380L);
        this.f = true;
        this.a = v4bVar;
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
            if (!(view instanceof c5b) || ((c5b) view).I0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final c5b a(int i, int i2) {
        return b(i, i2, null, null, cn.M(48.0f), null);
    }

    public final c5b b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        v4b v4bVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = v4bVar.x0;
        } else {
            i4 = v4bVar.w0;
        }
        if (z2) {
            i5 = v4bVar.v0;
        } else {
            i5 = v4bVar.u0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        c5b c5bVar = new c5b(context, this, i4, i5, z, v4bVar.a);
        c5bVar.setTag(Integer.valueOf(i));
        if (str != null) {
            c5bVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = cn.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof vj9;
            yj9 yj9Var = c5bVar.y;
            if (z3) {
                yj9Var.setAnimation((vj9) drawable);
            } else if (drawable != null) {
                yj9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                yj9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -cn.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(c5bVar, -1, layoutParams);
        c5bVar.setOnClickListener(new wf(this, c5bVar, i, (byte) 17));
        if (str2 != null) {
            c5bVar.setContentDescription(str2);
        }
        return c5bVar;
    }

    public final c5b c(int i, int i2, int i3, String str) {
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
            ((a5b) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        hk6 hk6Var = this.e;
        float f = hk6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / cn.M(46.0f));
        ArrayList arrayList = hk6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ek6 ek6Var = (ek6) obj;
            a5b a5bVar = (a5b) ek6Var.a;
            View view = a5bVar.a;
            RectF b = ek6Var.b();
            a5bVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            a5bVar.c(ek6Var.c(), min);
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
        gk6 gk6Var = this.e.d;
        return (cn.M(8.0f) * gk6Var.c.a) + gk6Var.f.a;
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
        return f + cn.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        v4b v4bVar = this.a;
        boolean z = this.b;
        if (z) {
            i = v4bVar.v0;
        } else {
            i = v4bVar.u0;
        }
        if (z) {
            i2 = v4bVar.x0;
        } else {
            i2 = v4bVar.w0;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                TextView textView = t7Var.I;
                t7Var.setIconColor(i);
                if (textView != null) {
                    textView.setTextColor(i);
                    i3 = 5;
                } else {
                    i3 = 1;
                }
                t7Var.setBackground(l8c.d0(i2, i3, -1));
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
            a5b a5bVar = (a5b) hashMap.get(childAt);
            if (a5bVar != null && g(childAt)) {
                arrayList.add(a5bVar);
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
            a5b a5bVar2 = (a5b) hashMap.get(childAt2);
            if (a5bVar2 != null && !a5bVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof c5b) {
                    ((c5b) childAt2).X();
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
        this.c.put(view, new a5b(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
