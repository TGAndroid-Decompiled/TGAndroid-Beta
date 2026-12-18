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
public final class f3b extends LinearLayout {
    public final z2b a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final yi6 e;
    public boolean f;

    public f3b(Context context, z2b z2bVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new yi6(new d3b(this), i83.h, 380L);
        this.f = true;
        this.a = z2bVar;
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
            if (!(view instanceof g3b) || ((g3b) view).I0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final g3b a(int i, int i2) {
        return b(i, i2, null, null, cm.M(48.0f), null);
    }

    public final g3b b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        z2b z2bVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = z2bVar.x0;
        } else {
            i4 = z2bVar.w0;
        }
        if (z2) {
            i5 = z2bVar.v0;
        } else {
            i5 = z2bVar.u0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        g3b g3bVar = new g3b(context, this, i4, i5, z, z2bVar.a);
        g3bVar.setTag(Integer.valueOf(i));
        if (str != null) {
            g3bVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = cm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof bi9;
            ei9 ei9Var = g3bVar.y;
            if (z3) {
                ei9Var.setAnimation((bi9) drawable);
            } else if (drawable != null) {
                ei9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                ei9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -cm.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(g3bVar, -1, layoutParams);
        g3bVar.setOnClickListener(new ve(this, g3bVar, i, (byte) 17));
        if (str2 != null) {
            g3bVar.setContentDescription(str2);
        }
        return g3bVar;
    }

    public final g3b c(int i, int i2, int i3, String str) {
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
            ((e3b) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        yi6 yi6Var = this.e;
        float f = yi6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / cm.M(46.0f));
        ArrayList arrayList = yi6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vi6 vi6Var = (vi6) obj;
            e3b e3bVar = (e3b) vi6Var.a;
            View view = e3bVar.a;
            RectF b = vi6Var.b();
            e3bVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            e3bVar.c(vi6Var.c(), min);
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
        xi6 xi6Var = this.e.d;
        return (cm.M(8.0f) * xi6Var.c.a) + xi6Var.f.a;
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
        return f + cm.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        z2b z2bVar = this.a;
        boolean z = this.b;
        if (z) {
            i = z2bVar.v0;
        } else {
            i = z2bVar.u0;
        }
        if (z) {
            i2 = z2bVar.x0;
        } else {
            i2 = z2bVar.w0;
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
                t7Var.setBackground(j6c.c0(i2, i3, -1));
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
            e3b e3bVar = (e3b) hashMap.get(childAt);
            if (e3bVar != null && g(childAt)) {
                arrayList.add(e3bVar);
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
            e3b e3bVar2 = (e3b) hashMap.get(childAt2);
            if (e3bVar2 != null && !e3bVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof g3b) {
                    ((g3b) childAt2).X();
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
        this.c.put(view, new e3b(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
