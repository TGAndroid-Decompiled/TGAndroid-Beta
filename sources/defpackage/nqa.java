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
public final class nqa extends LinearLayout {
    public final hqa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final fa6 e;
    public boolean f;

    public nqa(Context context, hqa hqaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new fa6(new lqa(this), q53.h, 380L);
        this.f = true;
        this.a = hqaVar;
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
            if (!(view instanceof oqa) || ((oqa) view).F0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final oqa a(int i, int i2) {
        return b(i, i2, null, null, gl.M(48.0f), null);
    }

    public final oqa b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        hqa hqaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = hqaVar.u0;
        } else {
            i4 = hqaVar.t0;
        }
        if (z2) {
            i5 = hqaVar.s0;
        } else {
            i5 = hqaVar.r0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        oqa oqaVar = new oqa(context, this, i4, i5, z, hqaVar.a);
        oqaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            oqaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = gl.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof o69;
            r69 r69Var = oqaVar.y;
            if (z3) {
                r69Var.setAnimation((o69) drawable);
            } else if (drawable != null) {
                r69Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                r69Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -gl.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(oqaVar, -1, layoutParams);
        oqaVar.setOnClickListener(new zd(this, oqaVar, i, (byte) 17));
        if (str2 != null) {
            oqaVar.setContentDescription(str2);
        }
        return oqaVar;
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
            ((mqa) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        fa6 fa6Var = this.e;
        float f = fa6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / gl.M(46.0f));
        ArrayList arrayList = fa6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ca6 ca6Var = (ca6) obj;
            mqa mqaVar = (mqa) ca6Var.a;
            View view = mqaVar.a;
            RectF b = ca6Var.b();
            mqaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            mqaVar.c(ca6Var.c(), min);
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
        ea6 ea6Var = this.e.d;
        return (gl.M(8.0f) * ea6Var.c.a) + ea6Var.f.a;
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
        hqa hqaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = hqaVar.s0;
        } else {
            i = hqaVar.r0;
        }
        if (z) {
            i2 = hqaVar.u0;
        } else {
            i2 = hqaVar.t0;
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
                r7Var.setBackground(zsb.f0(i2, i3, -1));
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
            mqa mqaVar = (mqa) hashMap.get(childAt);
            if (mqaVar != null && g(childAt)) {
                arrayList.add(mqaVar);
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
            mqa mqaVar2 = (mqa) hashMap.get(childAt2);
            if (mqaVar2 != null && !mqaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof oqa) {
                    ((oqa) childAt2).X();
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
        this.c.put(view, new mqa(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
