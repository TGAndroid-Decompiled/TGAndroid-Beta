package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class coa extends LinearLayout {
    public final vna a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final e86 e;
    public boolean f;

    public coa(Context context, vna vnaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new e86(new zna(this), t43.h, 380L);
        this.f = true;
        this.a = vnaVar;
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
            if (!(view instanceof doa) || ((doa) view).D0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final doa a(int i, int i2) {
        return b(i, i2, null, null, gl.M(48.0f), null);
    }

    public final doa b(final int i, int i2, String str, j49 j49Var, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        vna vnaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = vnaVar.p0;
        } else {
            i4 = vnaVar.o0;
        }
        if (z2) {
            i5 = vnaVar.n0;
        } else {
            i5 = vnaVar.m0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        final doa doaVar = new doa(context, this, i4, i5, z, vnaVar.a);
        doaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            doaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = gl.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean A = km8.A(j49Var);
            m49 m49Var = doaVar.y;
            if (A) {
                m49Var.setAnimation(j49Var);
            } else if (j49Var != null) {
                m49Var.setImageDrawable(j49Var);
            } else if (i2 != 0) {
                m49Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -gl.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(doaVar, -1, layoutParams);
        doaVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                vna vnaVar2 = coa.this.a;
                doa doaVar2 = doaVar;
                if (doaVar2.t()) {
                    d6 d6Var = vnaVar2.f0;
                    if (d6Var == null || d6Var.a()) {
                        doaVar2.U(null, null);
                    }
                } else if (doaVar2.B0) {
                    vnaVar2.F(true, true);
                } else {
                    d6 d6Var2 = vnaVar2.f0;
                    if (d6Var2 != null) {
                        d6Var2.b(i);
                    }
                }
            }
        });
        if (str2 != null) {
            doaVar.setContentDescription(str2);
        }
        return doaVar;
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
            ((boa) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        e86 e86Var = this.e;
        float f = e86Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / gl.M(46.0f));
        ArrayList arrayList = e86Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b86 b86Var = (b86) obj;
            boa boaVar = (boa) b86Var.a;
            View view = boaVar.a;
            RectF b = b86Var.b();
            boaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            boaVar.c(b86Var.c(), min);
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
        d86 d86Var = this.e.d;
        return (gl.M(8.0f) * d86Var.c.a) + d86Var.f.a;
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
        return f + gl.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        vna vnaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = vnaVar.n0;
        } else {
            i = vnaVar.m0;
        }
        if (z) {
            i2 = vnaVar.p0;
        } else {
            i2 = vnaVar.o0;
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
                r7Var.setBackground(pqb.f0(i2, i3, -1));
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
            boa boaVar = (boa) hashMap.get(childAt);
            if (boaVar != null && g(childAt)) {
                arrayList.add(boaVar);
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
            boa boaVar2 = (boa) hashMap.get(childAt2);
            if (boaVar2 != null && !boaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof doa) {
                    ((doa) childAt2).X();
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
        this.c.put(view, new boa(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
