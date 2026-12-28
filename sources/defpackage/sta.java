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
public final class sta extends LinearLayout {
    public final mta a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final wd6 e;
    public boolean f;

    public sta(Context context, mta mtaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new wd6(new qta(this), h63.h, 380L);
        this.f = true;
        this.a = mtaVar;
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
            if (!(view instanceof tta) || ((tta) view).I0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final tta a(int i, int i2) {
        return b(i, i2, null, null, nm.M(48.0f), null);
    }

    public final tta b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        mta mtaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = mtaVar.x0;
        } else {
            i4 = mtaVar.w0;
        }
        if (z2) {
            i5 = mtaVar.v0;
        } else {
            i5 = mtaVar.u0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        tta ttaVar = new tta(context, this, i4, i5, z, mtaVar.a);
        ttaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            ttaVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = nm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof pa9;
            sa9 sa9Var = ttaVar.y;
            if (z3) {
                sa9Var.setAnimation((pa9) drawable);
            } else if (drawable != null) {
                sa9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                sa9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -nm.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(ttaVar, -1, layoutParams);
        ttaVar.setOnClickListener(new yf(this, ttaVar, i, (byte) 17));
        if (str2 != null) {
            ttaVar.setContentDescription(str2);
        }
        return ttaVar;
    }

    public final tta c(int i, int i2, int i3, String str) {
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
            ((rta) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        wd6 wd6Var = this.e;
        float f = wd6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / nm.M(46.0f));
        ArrayList arrayList = wd6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            td6 td6Var = (td6) obj;
            rta rtaVar = (rta) td6Var.a;
            View view = rtaVar.a;
            RectF b = td6Var.b();
            rtaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            rtaVar.c(td6Var.c(), min);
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
        vd6 vd6Var = this.e.d;
        return (nm.M(8.0f) * vd6Var.c.a) + vd6Var.f.a;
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
        mta mtaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = mtaVar.v0;
        } else {
            i = mtaVar.u0;
        }
        if (z) {
            i2 = mtaVar.x0;
        } else {
            i2 = mtaVar.w0;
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
                r7Var.setBackground(aje.d0(i2, i3, -1));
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
            rta rtaVar = (rta) hashMap.get(childAt);
            if (rtaVar != null && g(childAt)) {
                arrayList.add(rtaVar);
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
            rta rtaVar2 = (rta) hashMap.get(childAt2);
            if (rtaVar2 != null && !rtaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof tta) {
                    ((tta) childAt2).X();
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
        this.c.put(view, new rta(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
