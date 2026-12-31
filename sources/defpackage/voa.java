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
public final class voa extends LinearLayout {
    public final poa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final ma6 e;
    public boolean f;

    public voa(Context context, poa poaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new ma6(new toa(this), t43.h, 380L);
        this.f = true;
        this.a = poaVar;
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
            if (!(view instanceof woa) || ((woa) view).I0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final woa a(int i, int i2) {
        return b(i, i2, null, null, pm.M(48.0f), null);
    }

    public final woa b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        int i4;
        int i5;
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        poa poaVar = this.a;
        boolean z2 = this.b;
        if (z2) {
            i4 = poaVar.x0;
        } else {
            i4 = poaVar.w0;
        }
        if (z2) {
            i5 = poaVar.v0;
        } else {
            i5 = poaVar.u0;
        }
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        woa woaVar = new woa(context, this, i4, i5, z, poaVar.a);
        woaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            woaVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = pm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z3 = drawable instanceof a79;
            d79 d79Var = woaVar.y;
            if (z3) {
                d79Var.setAnimation((a79) drawable);
            } else if (drawable != null) {
                d79Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                d79Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i6 = -pm.M(5.0f);
            layoutParams.rightMargin = i6;
            layoutParams.leftMargin = i6;
        }
        addView(woaVar, -1, layoutParams);
        woaVar.setOnClickListener(new ag(this, woaVar, i, (byte) 17));
        if (str2 != null) {
            woaVar.setContentDescription(str2);
        }
        return woaVar;
    }

    public final woa c(int i, int i2, int i3, String str) {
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
            ((uoa) it.next()).b = false;
        }
        float width = getWidth() - getPaddingRight();
        ma6 ma6Var = this.e;
        float f = ma6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / pm.M(46.0f));
        ArrayList arrayList = ma6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ja6 ja6Var = (ja6) obj;
            uoa uoaVar = (uoa) ja6Var.a;
            View view = uoaVar.a;
            RectF b = ja6Var.b();
            uoaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + ((LinearLayout.LayoutParams) view.getLayoutParams()).leftMargin) - view.getLeft());
            uoaVar.c(ja6Var.c(), min);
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
        la6 la6Var = this.e.d;
        return (pm.M(8.0f) * la6Var.c.a) + la6Var.f.a;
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
        return f + pm.M(8.0f);
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        poa poaVar = this.a;
        boolean z = this.b;
        if (z) {
            i = poaVar.v0;
        } else {
            i = poaVar.u0;
        }
        if (z) {
            i2 = poaVar.x0;
        } else {
            i2 = poaVar.w0;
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
                t7Var.setBackground(ave.d0(i2, i3, -1));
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
            uoa uoaVar = (uoa) hashMap.get(childAt);
            if (uoaVar != null && g(childAt)) {
                arrayList.add(uoaVar);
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
            uoa uoaVar2 = (uoa) hashMap.get(childAt2);
            if (uoaVar2 != null && !uoaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof woa) {
                    ((woa) childAt2).Y();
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
        this.c.put(view, new uoa(view));
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
