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
public final class t4b extends LinearLayout {
    public final n4b a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final bk6 e;
    public boolean f;

    public t4b(Context context, n4b n4bVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new bk6(new r4b(this), d93.h, 380L);
        this.f = true;
        this.a = n4bVar;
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
            if (!(view instanceof u4b) || ((u4b) view).I0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final u4b a(int i, int i2) {
        return b(i, i2, null, null, an.M(48.0f), null);
    }

    public final u4b b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        n4b n4bVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = n4bVar.x0;
        } else {
            i4 = n4bVar.w0;
        }
        if (z2) {
            i5 = n4bVar.v0;
        } else {
            i5 = n4bVar.u0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        u4b u4bVar = new u4b(context, this, i4, i5, z, n4bVar.a);
        u4bVar.setTag(Integer.valueOf(i));
        if (str != null) {
            u4bVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = an.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof qj9;
            tj9 tj9Var = u4bVar.y;
            if (z3) {
                tj9Var.setAnimation((qj9) drawable);
            } else if (drawable != null) {
                tj9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                tj9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -an.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(u4bVar, -1, layoutParams);
        u4bVar.setOnClickListener(new vf(this, u4bVar, i, (byte) 17));
        if (str2 != null) {
            u4bVar.setContentDescription(str2);
        }
        return u4bVar;
    }

    public final u4b c(int i, int i2, int i3, String str) {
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
            ((s4b) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        bk6 bk6Var = this.e;
        float f = bk6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / an.M(46.0f));
        ArrayList arrayList = bk6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yj6 yj6Var = (yj6) obj;
            s4b s4bVar = (s4b) yj6Var.a;
            View view = s4bVar.a;
            RectF b = yj6Var.b();
            s4bVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            s4bVar.c(yj6Var.c(), min);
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
        ak6 ak6Var = this.e.d;
        return (an.M(8.0f) * ak6Var.c.a) + ak6Var.f.a;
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
        return f + an.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        n4b n4bVar = this.a;
        boolean z = this.b;
        if (z) {
            i = n4bVar.v0;
        } else {
            i = n4bVar.u0;
        }
        if (z) {
            i2 = n4bVar.x0;
        } else {
            i2 = n4bVar.w0;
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
                t7Var.setBackground(ord.d0(i2, i3, -1));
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
            s4b s4bVar = (s4b) hashMap.get(childAt);
            if (s4bVar != null && g(childAt)) {
                arrayList.add(s4bVar);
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
            s4b s4bVar2 = (s4b) hashMap.get(childAt2);
            if (s4bVar2 != null && !s4bVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof u4b) {
                    ((u4b) childAt2).X();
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
        this.c.put(view, new s4b(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
