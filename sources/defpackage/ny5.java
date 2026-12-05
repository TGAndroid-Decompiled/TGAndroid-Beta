package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.ProfileActivity;
public final class ny5 {
    public boolean A;
    public Integer A0;
    public int B;
    public Integer B0;
    public float C;
    public Integer C0;
    public jy5 D;
    public Integer D0;
    public et1 E;
    public ValueAnimator E0;
    public final Rect F;
    public boolean F0;
    public ViewGroup G;
    public b7 G0;
    public final LinearLayout H;
    public View H0;
    public int I;
    public final int[] I0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public byte S;
    public int T;
    public int U;
    public int V;
    public int W;
    public ArrayList X;
    public ArrayList Y;
    public boolean Z;
    public final ViewGroup a;
    public float a0;
    public ViewGroup b;
    public boolean b0;
    public final e c;
    public float c0;
    public final hvb d;
    public float d0;
    public final Context e;
    public float e0;
    public final View f;
    public boolean f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public int i0;
    public boolean j;
    public short j0;
    public int k;
    public boolean k0;
    public int l;
    public boolean l0;
    public gy5 m;
    public boolean m0;
    public g35 n;
    public boolean n0;
    public final float[] o;
    public int o0;
    public Runnable p;
    public boolean p0;
    public float q;
    public boolean q0;
    public float r;
    public float r0;
    public short s;
    public float s0;
    public boolean t;
    public boolean t0;
    public boolean u;
    public hm0 u0;
    public boolean v;
    public boolean v0;
    public boolean w;
    public View w0;
    public boolean x;
    public kd x0;
    public boolean y;
    public ql1 y0;
    public boolean z;
    public final int[] z0;

    public ny5(e eVar, View view, boolean z, boolean z2) {
        short s;
        zo5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.C = -1.0f;
        this.F = new Rect();
        this.P = true;
        this.Q = -4;
        this.a0 = 1.0f;
        this.z0 = new int[2];
        this.I0 = new int[2];
        if (eVar.getContext() == null) {
            return;
        }
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof rl3) && ((rl3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof nia) && ((nia) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof qn6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        hvb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        if (pl.B(lvb.v0(lvb.d6, resourceProvider)) > 0.705d) {
            s = 102;
        } else {
            s = 51;
        }
        this.s = s;
        this.K = z;
        this.M = z2;
        this.L = false;
        E();
    }

    public static void D(View view, ViewGroup viewGroup, float[] fArr) {
        if (view != null && viewGroup != null) {
            float f = 0.0f;
            float f2 = 0.0f;
            while (view != viewGroup) {
                float y = view.getY() + f;
                float x = view.getX() + f2;
                if ((view instanceof ScrollView) || (view instanceof HorizontalScrollView)) {
                    x -= view.getScrollX();
                    y -= view.getScrollY();
                }
                f2 = x;
                f = y;
                if (!(view.getParent() instanceof View)) {
                    break;
                }
                view = (View) view.getParent();
                if (!(view instanceof ViewGroup)) {
                    return;
                }
            }
            fArr[0] = f2 - viewGroup.getPaddingLeft();
            fArr[1] = f - viewGroup.getPaddingTop();
        }
    }

    public static ny5 I(ViewGroup viewGroup, hvb hvbVar, View view) {
        return new ny5(viewGroup, hvbVar, view, false, false, false);
    }

    public static ny5 J(ViewGroup viewGroup, hvb hvbVar, View view, boolean z) {
        return new ny5(viewGroup, hvbVar, view, z, false, false);
    }

    public static ny5 K(e eVar, View view) {
        return new ny5(eVar, view, false, true);
    }

    public static ny5 L(e eVar, View view) {
        return new ny5(eVar, view, true, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof k8) {
                    ((k8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(ny5 ny5Var, bdb bdbVar, final HashSet hashSet, boolean z, Runnable runnable, final fkc fkcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = ny5Var.e;
        rk3 rk3Var = new rk3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        rk3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        ny5Var.r(rk3Var, j0f.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            b8 b8Var = new b8(2, ny5Var.d, ny5Var.e, false, false);
            b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
            int i = lvb.E8;
            b8Var.c(i, lvb.F8);
            b8Var.h(0.12f, i);
            b8Var.j(ag6.M0(2131744383, null), 2131231772, null);
            b8Var.setOnClickListener(new bn3(runnable, (byte) 4));
            linearLayout.addView(b8Var, j0f.o(-1, -2));
        }
        ArrayList arrayList2 = bdbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final gdb gdbVar = (gdb) obj;
            final int i3 = gdbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            b8 b8Var2 = new b8(2, ny5Var.d, ny5Var.e, false, false);
            b8Var2.setChecked(contains);
            b8Var2.setPadding(pl.M(f3), 0, pl.M(f3), 0);
            int i4 = lvb.E8;
            b8Var2.c(i4, lvb.F8);
            b8Var2.h(f, i4);
            TLRPC.Photo photo = gdbVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                b8Var2.k(gdbVar.b, lr5.f(ze4.x(gdbVar.c.sizes, pl.M(24.0f), false, ze4.x(arrayList, 50, false, null, false), true), gdbVar.c), "50_50", null, null);
            } else {
                b8Var2.j(gdbVar.b, 2131232164, null);
            }
            b8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    boolean z2 = contains;
                    HashSet hashSet2 = hashSet;
                    int i5 = i3;
                    if (z2) {
                        hashSet2.remove(Integer.valueOf(i5));
                    } else {
                        hashSet2.add(Integer.valueOf(i5));
                    }
                    fkcVar.a(gdbVar);
                }
            });
            linearLayout.addView(b8Var2, j0f.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof ky5) {
                arrayList.add(view);
            }
            if (view instanceof ly5) {
                arrayList2.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    t(viewGroup.getChildAt(i), arrayList, arrayList2);
                }
            }
        }
    }

    public static View x(View view, int i, int i2) {
        if (view != null && view.getVisibility() == 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int width = view.getWidth() + i3;
            int height = view.getHeight() + i4;
            if (i >= i3 && i < width && i2 >= i4 && i2 < height) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View x = x(viewGroup.getChildAt(childCount), i, i2);
                        if (x != null) {
                            return x;
                        }
                    }
                }
                if (view.isClickable() && view.isEnabled() && !(view instanceof k8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.G == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.G) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.G.getChildCount() - 1; i2++) {
            if (i2 == this.G.getChildCount() - 1) {
                childAt = this.J;
            } else {
                childAt = this.G.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i;
            }
        }
        return i;
    }

    public final b8 B() {
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                if (childAt instanceof b8) {
                    return (b8) childAt;
                }
                return null;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.J;
            View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
            if (childAt2 instanceof b8) {
                return (b8) childAt2;
            }
            return null;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.J;
            return actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
        }
        return null;
    }

    public final void E() {
        int i;
        int i2 = 0;
        if (this.L) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (this.K ? 1 : 0) | i;
        if (!this.M) {
            i2 = 4;
        }
        fy5 fy5Var = new fy5(this, this.e, this.d, i3 | i2);
        this.J = fy5Var;
        fy5Var.setDispatchKeyEventListener(new ay5(this, (byte) 0));
        this.G = this.J;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.w0 = view;
        view.getLocationOnScreen(this.z0);
        this.x0 = new kd(this, (byte) 2);
        this.w0.getViewTreeObserver().addOnScrollChangedListener(this.x0);
        ql1 ql1Var = new ql1(this, (byte) 5);
        this.y0 = ql1Var;
        this.w0.addOnLayoutChangeListener(ql1Var);
    }

    public final boolean G() {
        gy5 gy5Var = this.m;
        if (gy5Var != null && gy5Var.isShowing()) {
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.e != null && this.J.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof b8) {
                ((b8) childAt).setMultiline(false);
            }
        }
    }

    public final ny5 M() {
        ny5 ny5Var = new ny5(this.J, this.d);
        ny5Var.I = this.J.b(ny5Var.H);
        return ny5Var;
    }

    public final void N(ny5 ny5Var) {
        this.F0 = true;
        this.J.getSwipeBack().e(ny5Var.I);
    }

    public final void O() {
        if (this.e != null && this.J.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof b8) {
                b8 b8Var = (b8) childAt;
                b8Var.setRightIcon(2131232406);
                b8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                b8Var.getRightIcon().setScaleX(0.85f);
                b8Var.getRightIcon().setScaleY(0.85f);
            }
        }
    }

    public final void P(Runnable runnable) {
        if (runnable != null && this.e != null && this.J.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof b8) {
                b8 b8Var = (b8) childAt;
                b8Var.setRightIcon(2131232251);
                b8Var.getRightIcon().setAlpha(0.4f);
                b8Var.setOnClickListener(new by5(this, runnable, (byte) 2));
            }
        }
    }

    public final void Q() {
        View view = this.w0;
        if (view != null) {
            if (this.x0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.x0);
                }
            }
            ql1 ql1Var = this.y0;
            if (ql1Var != null) {
                this.w0.removeOnLayoutChangeListener(ql1Var);
            }
        }
        this.x0 = null;
        this.y0 = null;
        this.w0 = null;
    }

    public final void R() {
        View view;
        ViewGroup viewGroup;
        int i;
        int x;
        float width;
        float f;
        float height;
        int y;
        int[] iArr;
        gy5 gy5Var = this.m;
        if (gy5Var != null && gy5Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.G != null && this.J != null) {
            float[] fArr = this.o;
            D(view, viewGroup, fArr);
            float f2 = fArr[1];
            float f3 = fArr[0];
            if (this.t0) {
                viewGroup.getLocationOnScreen(new int[2]);
                f3 += iArr[0];
                f2 += iArr[1];
            }
            RectF rectF = new RectF();
            if (view instanceof my5) {
                ((my5) view).e(rectF);
            } else {
                int i2 = this.T;
                if (i2 != 0 && (i = this.U) != 0) {
                    rectF.set(0.0f, 0.0f, i2, i);
                } else {
                    rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
            }
            float f4 = f3 + rectF.left;
            float f5 = f2 + rectF.top;
            if (this.j) {
                fArr[0] = 0.0f;
                f4 = 0.0f;
            }
            this.G.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), Integer.MIN_VALUE));
            RectF rectF2 = new RectF();
            Rect padding = this.J.getPadding();
            rectF2.set(padding.left, padding.top, this.G.getMeasuredWidth() - padding.right, this.G.getMeasuredHeight() - padding.bottom);
            if (pl.Q1()) {
                f5 += viewGroup.getPaddingTop();
                f4 -= viewGroup.getPaddingLeft();
            }
            byte b = this.i;
            if (b == 3) {
                x = (int) (viewGroup.getX() + f4);
            } else {
                if (b == 5) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else if (b == 1) {
                    width = (rectF.width() / 2.0f) + viewGroup.getX() + f4;
                    f = this.G.getMeasuredWidth() / 2.0f;
                } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else {
                    x = (int) ((viewGroup.getX() + f4) - rectF2.left);
                }
                x = (int) (width - f);
            }
            if (this.p0) {
                height = 0.0f;
            } else {
                height = rectF.height();
            }
            if (this.n0) {
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, pl.q.y) - this.G.getMeasuredHeight()));
            } else {
                if (this.k0 || f5 + height + this.G.getMeasuredHeight() + pl.M(16.0f) > pl.q.y - pl.n) {
                    f5 = (f5 - height) - this.G.getMeasuredHeight();
                    if (this.l0 && Math.max(0.0f, f5 + height) + this.G.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                        f5 = (((viewGroup.getHeight() - this.G.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                    }
                }
                y = (int) (viewGroup.getY() + f5 + height);
            }
            float f6 = x + this.q;
            this.r0 = f6;
            float f7 = y + this.r;
            this.s0 = f7;
            this.m.update((int) f6, (int) f7, -1, -1);
        }
    }

    public final void S(int i) {
        View childAt;
        for (int i2 = 0; i2 < this.G.getChildCount(); i2++) {
            if (i2 == this.G.getChildCount() - 1) {
                childAt = this.J;
            } else {
                childAt = this.G.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
        }
    }

    public final void T(jm0 jm0Var, mm0 mm0Var, boolean z) {
        View view = this.G;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            hm0 c = jm0Var.c(view, null, z);
            c.q(mm0Var);
            c.r(pl.M(8.0f));
            c.S.e = true;
            c.s(pl.M(12.0f));
            view.setBackground(c);
        }
    }

    public final void U(rm0 rm0Var, float f, float f2) {
        Drawable e = a10.e(this.e, 2131232591);
        ViewGroup viewGroup = this.G;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new um0(new vm0(rm0Var, viewGroup, 5, false), this.G.getX() + this.r0 + f, this.G.getY() + this.s0 + f2, e, pl.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.G.getChildCount(); i++) {
            View childAt = this.G.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new um0(new vm0(rm0Var, childAt, 5, false), this.G.getX() + this.r0 + f + childAt.getX(), this.G.getY() + this.s0 + f2 + childAt.getY(), e, pl.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        View childAt;
        this.B0 = Integer.valueOf(i);
        this.C0 = Integer.valueOf(i2);
        for (int i3 = 0; i3 < this.G.getChildCount(); i3++) {
            if (i3 == this.G.getChildCount() - 1) {
                childAt = this.J;
            } else {
                childAt = this.G.getChildAt(i3);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i4);
                    if (childAt2 instanceof b8) {
                        ((b8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof b8) {
                ((b8) childAt).d(i, i2);
            }
        }
    }

    public final void W(int i) {
        View childAt;
        this.A0 = Integer.valueOf(i);
        if (this.G != null) {
            for (int i2 = 0; i2 < this.G.getChildCount(); i2++) {
                if (i2 == this.G.getChildCount() - 1) {
                    childAt = this.J;
                } else {
                    childAt = this.G.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                        if (childAt2 instanceof k8) {
                            ((k8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof k8) {
                    ((k8) childAt).setColor(i);
                }
            }
        }
    }

    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.K) {
            ViewGroup viewGroup = this.G;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).c = true;
            }
        }
    }

    public final void Z(Drawable drawable) {
        this.g = drawable;
        this.h = 0;
        if ((drawable instanceof ShapeDrawable) && Build.VERSION.SDK_INT >= 29) {
            this.h = ((ShapeDrawable) drawable).getPaint().getShadowLayerColor();
        }
    }

    public final void a(int r8, android.graphics.drawable.Drawable r9, java.lang.CharSequence r10, java.lang.String r11, int r12, int r13, java.lang.Runnable r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0(float f) {
        gy5 gy5Var = this.m;
        if (gy5Var != null) {
            gy5Var.update((int) this.r0, (int) (this.s0 + f), -1, -1);
            hm0 hm0Var = this.u0;
            if (hm0Var != null) {
                hm0Var.i(this.r0, this.s0 + f);
                this.u0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = lvb.p7;
            i3 = i2;
        } else {
            i2 = lvb.F8;
            i3 = lvb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        int i;
        View childAt;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        if (this.G != null) {
            int i6 = this.B;
            if (i6 > 0) {
                i = Math.round(i6 / pl.p);
            } else {
                i = 12;
            }
            for (int i7 = 0; i7 < this.G.getChildCount(); i7++) {
                if (i7 == this.G.getChildCount() - 1) {
                    childAt = this.J;
                } else {
                    childAt = this.G.getChildAt(i7);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    zvb zvbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = zvbVar.getChildAt(0);
                        View childAt3 = zvbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof b8;
                        hvb hvbVar = this.d;
                        if (z3) {
                            b8 b8Var = (b8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            b8Var.m(i, true, z2);
                        } else if (!(childAt2 instanceof fa7) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i8 = lvb.I5;
                                int v0 = lvb.v0(i8, hvbVar);
                                if (childAt2 == childAt3) {
                                    i3 = i;
                                } else {
                                    i3 = 0;
                                }
                                fg0 Y = lvb.Y(v0, i, i3);
                                fwb M = jwb.M(i8);
                                childAt2.setBackground(Y);
                                jwb.j(childAt2, Y, null, M, hvbVar);
                            }
                        } else {
                            int i9 = lvb.I5;
                            int v02 = lvb.v0(i9, hvbVar);
                            if (childAt2 == childAt3) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                            jwb.R(childAt2, lvb.Y(v02, i, i2), null, jwb.M(i9), hvbVar);
                        }
                        if (childAt3 instanceof b8) {
                            b8 b8Var2 = (b8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            b8Var2.m(i, z, true);
                        } else if (!(childAt3 instanceof fa7) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i10 = lvb.I5;
                                int v03 = lvb.v0(i10, hvbVar);
                                if (childAt2 == childAt3) {
                                    i5 = i;
                                } else {
                                    i5 = 0;
                                }
                                fg0 Y2 = lvb.Y(v03, i5, i);
                                fwb M2 = jwb.M(i10);
                                childAt3.setBackground(Y2);
                                jwb.j(childAt3, Y2, null, M2, hvbVar);
                            }
                        } else {
                            int i11 = lvb.I5;
                            int v04 = lvb.v0(i11, hvbVar);
                            if (childAt2 == childAt3) {
                                i4 = i;
                            } else {
                                i4 = 0;
                            }
                            jwb.R(childAt3, lvb.Y(v04, i4, i), null, jwb.M(i11), hvbVar);
                        }
                    }
                }
            }
        }
    }

    public final void c(defpackage.b8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.c(b8):void");
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.c0():void");
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.d(int, boolean, java.lang.Runnable):void");
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.G, i, i2);
        View view = this.H0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.H0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.H0;
        if (view2 != null) {
            int[] iArr = this.I0;
            view2.getLocationOnScreen(iArr);
            this.H0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.b8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.g():b8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.ln9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.i(boolean, int, ln9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j(int i, long j, Runnable runnable) {
        boolean z;
        int i2;
        TLObject b2 = kh7.s1(i).b2(j);
        boolean z2 = b2 instanceof TLRPC.User;
        if ((b2 instanceof TLRPC.Chat) && ne2.V((TLRPC.Chat) b2)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            i2 = 2131743139;
        } else if (z) {
            i2 = 2131743153;
        } else {
            i2 = 2131743146;
        }
        n(b2, ag6.M0(i2, null), runnable);
    }

    public final void k() {
        k8 k8Var = new k8(this.e, this.d);
        k8Var.setTag(2131296439, 1);
        Integer num = this.A0;
        if (num != null) {
            k8Var.setColor(num.intValue());
        }
        r(k8Var, j0f.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, lvb.F8, lvb.E8, runnable);
    }

    public final void m(int i, Runnable runnable, String str, boolean z, boolean z2) {
        if (!z) {
            return;
        }
        b(i, str, runnable, z2);
    }

    public final void n(TLObject tLObject, String str, Runnable runnable) {
        Context context = this.e;
        FrameLayout frameLayout = new FrameLayout(context);
        int i = lvb.i6;
        hvb hvbVar = this.d;
        fg0 Y = lvb.Y(lvb.v0(i, hvbVar), 0, 12);
        fwb M = jwb.M(i);
        frameLayout.setBackground(Y);
        jwb.j(frameLayout, Y, null, M, hvbVar);
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(17.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        bf0Var.g(tLObject, pc0Var);
        frameLayout.addView(bf0Var, j0f.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        jwb.X(textView, lvb.j5, hvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(bjc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = xq8.l(frameLayout, textView, j0f.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        jwb.X(l, lvb.q5, hvbVar);
        l.setTextSize(1, 13.0f);
        l.setText(pl.G2(str, false, pl.M(1.0f), pl.M(0.66f)));
        frameLayout.addView(l, j0f.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new by5(this, runnable, (byte) 1));
        r(frameLayout, j0f.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        int i3;
        float f;
        boolean z2 = this.G instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.G = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.G;
            View view = this.J;
            int i4 = this.o0;
            if (i4 > 0) {
                f = i4 / pl.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(j0f.z(-1.0f), j0f.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, i, this.d, context);
        this.J = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ay5(this, (byte) 1));
        ViewGroup viewGroup2 = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.J;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, j0f.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        xb xbVar = new xb(this.e, (byte) 22);
        xbVar.setTextSize(1, i);
        jwb.X(xbVar, lvb.j5, this.d);
        xbVar.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        xbVar.setText(ux3.m(charSequence, xbVar.getPaint().getFontMetricsInt(), false, null, 0));
        xbVar.setTag(2131296439, 1);
        xbVar.setTypeface(null);
        rt7.i(xbVar);
        if (i2 > 0) {
            xbVar.setMaxWidth(i2);
        }
        r(xbVar, j0f.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        r(view, j0f.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.J.a(view, layoutParams);
        }
    }

    public final void s() {
        this.F0 = true;
        this.J.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e != null && this.J.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof b8) {
                om textView = ((b8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ok5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void v() {
        if (this.F0) {
            this.F0 = false;
            return;
        }
        gy5 gy5Var = this.m;
        if (gy5Var != null) {
            gy5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        boolean z;
        jy5 jy5Var = this.D;
        if (jy5Var == null) {
            return;
        }
        this.D = null;
        if (this.A && this.R) {
            z = true;
        } else {
            z = false;
        }
        jy5Var.a = z;
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(jy5Var.y, 0.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new zb4(jy5Var, (byte) 22));
        this.E0.addListener(new j8(this, jy5Var, viewGroup, (byte) 8));
        if (jy5Var.a) {
            this.E0.setDuration(220L);
            this.E0.setInterpolator(j63.g);
        } else {
            boolean z2 = this.R;
            if (z2 && this.x) {
                this.E0.setDuration(250L);
                this.E0.setInterpolator(j63.g);
            } else {
                ValueAnimator valueAnimator2 = this.E0;
                if (z2) {
                    valueAnimator2.setDuration(380L);
                    this.E0.setInterpolator(j63.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.E0.start();
    }

    public final void y(float f) {
        gy5 gy5Var;
        View contentView;
        if (this.x && this.R && (gy5Var = this.m) != null && (contentView = gy5Var.getContentView()) != null) {
            float f2 = 0.0f;
            float i = zt2.i(f, 0.35f, 0.45f, 1.0f, 0.0f);
            contentView.setPivotX(0.0f);
            if (this.z) {
                f2 = contentView.getHeight();
            }
            contentView.setPivotY(f2);
            contentView.setAlpha(i);
            float T1 = pl.T1(0.94f, 1.0f, i);
            contentView.setScaleX(T1);
            contentView.setScaleY(T1);
        }
    }

    public final View z(int i) {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null || this.G != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.G) {
                return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
            }
            for (int i2 = 0; i2 < this.G.getChildCount() - 1; i2++) {
                if (i2 == this.G.getChildCount() - 1) {
                    childAt = this.J;
                } else {
                    childAt = this.G.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i);
                    if (childAt2 != null) {
                        return childAt2;
                    }
                    i -= actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount();
                }
            }
            return null;
        }
        return null;
    }

    public ny5(ViewGroup viewGroup, hvb hvbVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.C = -1.0f;
        this.F = new Rect();
        this.P = true;
        this.Q = -4;
        this.a0 = 1.0f;
        this.z0 = new int[2];
        this.I0 = new int[2];
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = hvbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) pl.B(lvb.v0(lvb.d6, hvbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.K = z;
        this.L = z2;
        this.M = z3;
        E();
    }

    public ny5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, hvb hvbVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.C = -1.0f;
        this.F = new Rect();
        this.P = true;
        this.Q = -4;
        this.a0 = 1.0f;
        this.z0 = new int[2];
        this.I0 = new int[2];
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.d = hvbVar;
    }
}
