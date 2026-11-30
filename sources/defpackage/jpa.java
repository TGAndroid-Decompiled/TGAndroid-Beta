package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class jpa extends LinearLayout {
    public final cpa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final h96 e;
    public boolean f;

    public jpa(Context context, cpa cpaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new h96(new gpa(this), v43.h, 380L);
        this.f = true;
        this.a = cpaVar;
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
            if (!(view instanceof kpa) || ((kpa) view).D0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final kpa a(int i, int i2) {
        return b(i, i2, null, null, hl.M(48.0f), null);
    }

    public final kpa b(final int i, int i2, String str, p59 p59Var, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        cpa cpaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = cpaVar.p0;
        } else {
            i4 = cpaVar.o0;
        }
        if (z2) {
            i5 = cpaVar.n0;
        } else {
            i5 = cpaVar.m0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        final kpa kpaVar = new kpa(context, this, i4, i5, z, cpaVar.a);
        kpaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            kpaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = hl.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean A = tn8.A(p59Var);
            s59 s59Var = kpaVar.y;
            if (A) {
                s59Var.setAnimation(p59Var);
            } else if (p59Var != null) {
                s59Var.setImageDrawable(p59Var);
            } else if (i2 != 0) {
                s59Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -hl.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(kpaVar, -1, layoutParams);
        kpaVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                cpa cpaVar2 = jpa.this.a;
                kpa kpaVar2 = kpaVar;
                if (kpaVar2.t()) {
                    d6 d6Var = cpaVar2.f0;
                    if (d6Var == null || d6Var.a()) {
                        kpaVar2.U(null, null);
                    }
                } else if (kpaVar2.B0) {
                    cpaVar2.F(true, true);
                } else {
                    d6 d6Var2 = cpaVar2.f0;
                    if (d6Var2 != null) {
                        d6Var2.b(i);
                    }
                }
            }
        });
        if (str2 != null) {
            kpaVar.setContentDescription(str2);
        }
        return kpaVar;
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
            ((ipa) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        h96 h96Var = this.e;
        float f = h96Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / hl.M(46.0f));
        ArrayList arrayList = h96Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e96 e96Var = (e96) obj;
            ipa ipaVar = (ipa) e96Var.a;
            View view = ipaVar.a;
            RectF b = e96Var.b();
            ipaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            ipaVar.c(e96Var.c(), min);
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
        g96 g96Var = this.e.d;
        return (hl.M(8.0f) * g96Var.c.a) + g96Var.f.a;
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
        return f + hl.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        cpa cpaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = cpaVar.n0;
        } else {
            i = cpaVar.m0;
        }
        if (z) {
            i2 = cpaVar.p0;
        } else {
            i2 = cpaVar.o0;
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
                r7Var.setBackground(xrb.f0(i2, i3, -1));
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
            ipa ipaVar = (ipa) hashMap.get(childAt);
            if (ipaVar != null && g(childAt)) {
                arrayList.add(ipaVar);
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
            ipa ipaVar2 = (ipa) hashMap.get(childAt2);
            if (ipaVar2 != null && !ipaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof kpa) {
                    ((kpa) childAt2).X();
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
        this.c.put(view, new ipa(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
