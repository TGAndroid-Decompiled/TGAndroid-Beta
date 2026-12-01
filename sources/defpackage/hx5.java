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
public final class hx5 {
    public int A;
    public View A0;
    public float B;
    public final int[] B0;
    public dx5 C;
    public rs1 D;
    public final Rect E;
    public ViewGroup F;
    public final LinearLayout G;
    public int H;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public byte R;
    public int S;
    public int T;
    public int U;
    public int V;
    public ArrayList W;
    public ArrayList X;
    public boolean Y;
    public float Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public boolean b0;
    public final e c;
    public boolean c0;
    public final vsb d;
    public int d0;
    public final Context e;
    public short e0;
    public final View f;
    public boolean f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public int i0;
    public boolean j;
    public boolean j0;
    public int k;
    public boolean k0;
    public int l;
    public float l0;
    public bx5 m;
    public float m0;
    public c25 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public View p0;
    public float q;
    public bd q0;
    public float r;
    public dl1 r0;
    public short s;
    public final int[] s0;
    public boolean t;
    public Integer t0;
    public boolean u;
    public Integer u0;
    public boolean v;
    public Integer v0;
    public boolean w;
    public Integer w0;
    public boolean x;
    public ValueAnimator x0;
    public boolean y;
    public boolean y0;
    public boolean z;
    public a7 z0;

    public hx5(e eVar, View view, boolean z, boolean z2) {
        short s;
        wn5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.B = -1.0f;
        this.E = new Rect();
        this.O = true;
        this.P = -4;
        this.Z = 1.0f;
        this.s0 = new int[2];
        this.B0 = new int[2];
        if (eVar.getContext() == null) {
            return;
        }
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof yk3) && ((yk3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof nga) && ((nga) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof lm6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        vsb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        if (gl.B(zsb.v0(zsb.d6, resourceProvider)) > 0.705d) {
            s = 102;
        } else {
            s = 51;
        }
        this.s = s;
        this.J = z;
        this.L = z2;
        this.K = false;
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

    public static hx5 I(ViewGroup viewGroup, vsb vsbVar, View view) {
        return new hx5(viewGroup, vsbVar, view, false, false, false);
    }

    public static hx5 J(ViewGroup viewGroup, vsb vsbVar, View view, boolean z) {
        return new hx5(viewGroup, vsbVar, view, z, false, false);
    }

    public static hx5 K(e eVar, View view) {
        return new hx5(eVar, view, false, true);
    }

    public static hx5 L(e eVar, View view) {
        return new hx5(eVar, view, true, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof j8) {
                    ((j8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(hx5 hx5Var, pab pabVar, final HashSet hashSet, boolean z, Runnable runnable, final phc phcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = hx5Var.e;
        yj3 yj3Var = new yj3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        yj3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        hx5Var.r(yj3Var, rxe.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            a8 a8Var = new a8(2, hx5Var.d, hx5Var.e, false, false);
            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            int i = zsb.E8;
            a8Var.c(i, zsb.F8);
            a8Var.h(0.12f, i);
            a8Var.j(ue6.M0(2131744434, null), 2131231772, null);
            a8Var.setOnClickListener(new im3(runnable, (byte) 3));
            linearLayout.addView(a8Var, rxe.o(-1, -2));
        }
        ArrayList arrayList2 = pabVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final uab uabVar = (uab) obj;
            final int i3 = uabVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            a8 a8Var2 = new a8(2, hx5Var.d, hx5Var.e, false, false);
            a8Var2.setChecked(contains);
            a8Var2.setPadding(gl.M(f3), 0, gl.M(f3), 0);
            int i4 = zsb.E8;
            a8Var2.c(i4, zsb.F8);
            a8Var2.h(f, i4);
            TLRPC.Photo photo = uabVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                a8Var2.k(uabVar.b, iq5.f(ud4.x(uabVar.c.sizes, gl.M(24.0f), false, ud4.x(arrayList, 50, false, null, false), true), uabVar.c), "50_50", null, null);
            } else {
                a8Var2.j(uabVar.b, 2131232164, null);
            }
            a8Var2.setOnClickListener(new View.OnClickListener() {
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
                    phcVar.a(uabVar);
                }
            });
            linearLayout.addView(a8Var2, rxe.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof ex5) {
                arrayList.add(view);
            }
            if (view instanceof fx5) {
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
                if (view.isClickable() && view.isEnabled() && !(view instanceof j8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.F == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.F) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.F.getChildCount() - 1; i2++) {
            if (i2 == this.F.getChildCount() - 1) {
                childAt = this.I;
            } else {
                childAt = this.F.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i;
            }
        }
        return i;
    }

    public final a8 B() {
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                if (childAt instanceof a8) {
                    return (a8) childAt;
                }
                return null;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.I;
            View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
            if (childAt2 instanceof a8) {
                return (a8) childAt2;
            }
            return null;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.I;
            return actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
        }
        return null;
    }

    public final void E() {
        int i;
        int i2 = 0;
        if (this.K) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (this.J ? 1 : 0) | i;
        if (!this.L) {
            i2 = 4;
        }
        ax5 ax5Var = new ax5(this, this.e, this.d, i3 | i2);
        this.I = ax5Var;
        ax5Var.setDispatchKeyEventListener(new ww5(this, (byte) 0));
        this.F = this.I;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.p0 = view;
        view.getLocationOnScreen(this.s0);
        this.q0 = new bd(this, (byte) 2);
        this.p0.getViewTreeObserver().addOnScrollChangedListener(this.q0);
        dl1 dl1Var = new dl1(this, (byte) 4);
        this.r0 = dl1Var;
        this.p0.addOnLayoutChangeListener(dl1Var);
    }

    public final boolean G() {
        bx5 bx5Var = this.m;
        if (bx5Var != null && bx5Var.isShowing()) {
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.e != null && this.I.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                ((a8) childAt).setMultiline(false);
            }
        }
    }

    public final hx5 M() {
        hx5 hx5Var = new hx5(this.I, this.d);
        hx5Var.H = this.I.b(hx5Var.G);
        return hx5Var;
    }

    public final void N(hx5 hx5Var) {
        this.y0 = true;
        this.I.getSwipeBack().e(hx5Var.H);
    }

    public final void O() {
        if (this.e != null && this.I.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                a8 a8Var = (a8) childAt;
                a8Var.setRightIcon(2131232406);
                a8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                a8Var.getRightIcon().setScaleX(0.85f);
                a8Var.getRightIcon().setScaleY(0.85f);
            }
        }
    }

    public final void P(Runnable runnable) {
        if (runnable != null && this.e != null && this.I.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                a8 a8Var = (a8) childAt;
                a8Var.setRightIcon(2131232251);
                a8Var.getRightIcon().setAlpha(0.4f);
                a8Var.setOnClickListener(new xw5(this, runnable, (byte) 2));
            }
        }
    }

    public final void Q() {
        View view = this.p0;
        if (view != null) {
            if (this.q0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.q0);
                }
            }
            dl1 dl1Var = this.r0;
            if (dl1Var != null) {
                this.p0.removeOnLayoutChangeListener(dl1Var);
            }
        }
        this.q0 = null;
        this.r0 = null;
        this.p0 = null;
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
        bx5 bx5Var = this.m;
        if (bx5Var != null && bx5Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.F != null && this.I != null) {
            float[] fArr = this.o;
            D(view, viewGroup, fArr);
            float f2 = fArr[1];
            float f3 = fArr[0];
            if (this.n0) {
                viewGroup.getLocationOnScreen(new int[2]);
                f3 += iArr[0];
                f2 += iArr[1];
            }
            RectF rectF = new RectF();
            if (view instanceof gx5) {
                ((gx5) view).e(rectF);
            } else {
                int i2 = this.S;
                if (i2 != 0 && (i = this.T) != 0) {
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
            this.F.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), Integer.MIN_VALUE));
            RectF rectF2 = new RectF();
            Rect padding = this.I.getPadding();
            rectF2.set(padding.left, padding.top, this.F.getMeasuredWidth() - padding.right, this.F.getMeasuredHeight() - padding.bottom);
            if (gl.P1()) {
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
                    f = this.F.getMeasuredWidth() / 2.0f;
                } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else {
                    x = (int) ((viewGroup.getX() + f4) - rectF2.left);
                }
                x = (int) (width - f);
            }
            if (this.j0) {
                height = 0.0f;
            } else {
                height = rectF.height();
            }
            if (this.h0) {
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, gl.q.y) - this.F.getMeasuredHeight()));
            } else {
                if (this.f0 || f5 + height + this.F.getMeasuredHeight() + gl.M(16.0f) > gl.q.y - gl.n) {
                    f5 = (f5 - height) - this.F.getMeasuredHeight();
                    if (this.g0 && Math.max(0.0f, f5 + height) + this.F.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                        f5 = (((viewGroup.getHeight() - this.F.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                    }
                }
                y = (int) (viewGroup.getY() + f5 + height);
            }
            float f6 = x + this.q;
            this.l0 = f6;
            float f7 = y + this.r;
            this.m0 = f7;
            this.m.update((int) f6, (int) f7, -1, -1);
        }
    }

    public final void S(int i) {
        View childAt;
        for (int i2 = 0; i2 < this.F.getChildCount(); i2++) {
            if (i2 == this.F.getChildCount() - 1) {
                childAt = this.I;
            } else {
                childAt = this.F.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
        }
    }

    public final void T(wl0 wl0Var, zl0 zl0Var, boolean z) {
        View view = this.F;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            ul0 c = wl0Var.c(view, null, z);
            c.q(zl0Var);
            c.r(gl.M(8.0f));
            c.S.e = true;
            c.s(gl.M(12.0f));
            view.setBackground(c);
        }
    }

    public final void U(em0 em0Var, float f, float f2) {
        Drawable e = m00.e(this.e, 2131232586);
        ViewGroup viewGroup = this.F;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new hm0(new im0(em0Var, viewGroup, 5, false), this.F.getX() + this.l0 + f, this.F.getY() + this.m0 + f2, e, gl.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.F.getChildCount(); i++) {
            View childAt = this.F.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new hm0(new im0(em0Var, childAt, 5, false), this.F.getX() + this.l0 + f + childAt.getX(), this.F.getY() + this.m0 + f2 + childAt.getY(), e, gl.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        View childAt;
        this.u0 = Integer.valueOf(i);
        this.v0 = Integer.valueOf(i2);
        for (int i3 = 0; i3 < this.F.getChildCount(); i3++) {
            if (i3 == this.F.getChildCount() - 1) {
                childAt = this.I;
            } else {
                childAt = this.F.getChildAt(i3);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i4);
                    if (childAt2 instanceof a8) {
                        ((a8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof a8) {
                ((a8) childAt).d(i, i2);
            }
        }
    }

    public final void W(int i) {
        View childAt;
        this.t0 = Integer.valueOf(i);
        if (this.F != null) {
            for (int i2 = 0; i2 < this.F.getChildCount(); i2++) {
                if (i2 == this.F.getChildCount() - 1) {
                    childAt = this.I;
                } else {
                    childAt = this.F.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                        if (childAt2 instanceof j8) {
                            ((j8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof j8) {
                    ((j8) childAt).setColor(i);
                }
            }
        }
    }

    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.J) {
            ViewGroup viewGroup = this.F;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0(float f) {
        bx5 bx5Var = this.m;
        if (bx5Var != null) {
            bx5Var.update((int) this.l0, (int) (this.m0 + f), -1, -1);
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = zsb.p7;
            i3 = i2;
        } else {
            i2 = zsb.F8;
            i3 = zsb.E8;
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
        if (this.F != null) {
            int i6 = this.A;
            if (i6 > 0) {
                i = Math.round(i6 / gl.p);
            } else {
                i = 12;
            }
            for (int i7 = 0; i7 < this.F.getChildCount(); i7++) {
                if (i7 == this.F.getChildCount() - 1) {
                    childAt = this.I;
                } else {
                    childAt = this.F.getChildAt(i7);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    ntb ntbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = ntbVar.getChildAt(0);
                        View childAt3 = ntbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof a8;
                        vsb vsbVar = this.d;
                        if (z3) {
                            a8 a8Var = (a8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a8Var.m(i, true, z2);
                        } else if (!(childAt2 instanceof a97) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i8 = zsb.I5;
                                int v0 = zsb.v0(i8, vsbVar);
                                if (childAt2 == childAt3) {
                                    i3 = i;
                                } else {
                                    i3 = 0;
                                }
                                rf0 Y = zsb.Y(v0, i, i3);
                                ttb M = xtb.M(i8);
                                childAt2.setBackground(Y);
                                xtb.j(childAt2, Y, null, M, vsbVar);
                            }
                        } else {
                            int i9 = zsb.I5;
                            int v02 = zsb.v0(i9, vsbVar);
                            if (childAt2 == childAt3) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                            xtb.R(childAt2, zsb.Y(v02, i, i2), null, xtb.M(i9), vsbVar);
                        }
                        if (childAt3 instanceof a8) {
                            a8 a8Var2 = (a8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            a8Var2.m(i, z, true);
                        } else if (!(childAt3 instanceof a97) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i10 = zsb.I5;
                                int v03 = zsb.v0(i10, vsbVar);
                                if (childAt2 == childAt3) {
                                    i5 = i;
                                } else {
                                    i5 = 0;
                                }
                                rf0 Y2 = zsb.Y(v03, i5, i);
                                ttb M2 = xtb.M(i10);
                                childAt3.setBackground(Y2);
                                xtb.j(childAt3, Y2, null, M2, vsbVar);
                            }
                        } else {
                            int i11 = zsb.I5;
                            int v04 = zsb.v0(i11, vsbVar);
                            if (childAt2 == childAt3) {
                                i4 = i;
                            } else {
                                i4 = 0;
                            }
                            xtb.R(childAt3, zsb.Y(v04, i4, i), null, xtb.M(i11), vsbVar);
                        }
                    }
                }
            }
        }
    }

    public final void c(defpackage.a8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.c(a8):void");
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.c0():void");
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.d(int, boolean, java.lang.Runnable):void");
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.F, i, i2);
        View view = this.A0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.A0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.A0;
        if (view2 != null) {
            int[] iArr = this.B0;
            view2.getLocationOnScreen(iArr);
            this.A0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.a8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.g():a8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.ll9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx5.i(boolean, int, ll9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j(int i, long j, Runnable runnable) {
        boolean z;
        int i2;
        TLObject b2 = fg7.s1(i).b2(j);
        boolean z2 = b2 instanceof TLRPC.User;
        if ((b2 instanceof TLRPC.Chat) && ae2.V((TLRPC.Chat) b2)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            i2 = 2131743190;
        } else if (z) {
            i2 = 2131743204;
        } else {
            i2 = 2131743197;
        }
        n(b2, ue6.M0(i2, null), runnable);
    }

    public final void k() {
        j8 j8Var = new j8(this.e, this.d);
        j8Var.setTag(2131296439, 1);
        Integer num = this.t0;
        if (num != null) {
            j8Var.setColor(num.intValue());
        }
        r(j8Var, rxe.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, zsb.F8, zsb.E8, runnable);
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
        int i = zsb.i6;
        vsb vsbVar = this.d;
        rf0 Y = zsb.Y(zsb.v0(i, vsbVar), 0, 12);
        ttb M = xtb.M(i);
        frameLayout.setBackground(Y);
        xtb.j(frameLayout, Y, null, M, vsbVar);
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(17.0f));
        bc0 bc0Var = new bc0((vsb) null);
        bc0Var.k(tLObject);
        ne0Var.g(tLObject, bc0Var);
        frameLayout.addView(ne0Var, rxe.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        xtb.X(textView, zsb.j5, vsbVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(lgc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = vo8.l(frameLayout, textView, rxe.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        xtb.X(l, zsb.q5, vsbVar);
        l.setTextSize(1, 13.0f);
        l.setText(gl.F2(str, false, gl.M(1.0f), gl.M(0.66f)));
        frameLayout.addView(l, rxe.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new xw5(this, runnable, (byte) 1));
        r(frameLayout, rxe.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        int i3;
        float f;
        boolean z2 = this.F instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.F = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.F;
            View view = this.I;
            int i4 = this.i0;
            if (i4 > 0) {
                f = i4 / gl.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(rxe.z(-1.0f), rxe.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, i, this.d, context);
        this.I = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ww5(this, (byte) 1));
        ViewGroup viewGroup2 = this.F;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.I;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, rxe.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        wb wbVar = new wb(this.e, (byte) 22);
        wbVar.setTextSize(1, i);
        xtb.X(wbVar, zsb.j5, this.d);
        wbVar.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        wbVar.setText(yw3.m(charSequence, wbVar.getPaint().getFontMetricsInt(), false, null, 0));
        wbVar.setTag(2131296439, 1);
        wbVar.setTypeface(null);
        kr7.i(wbVar);
        if (i2 > 0) {
            wbVar.setMaxWidth(i2);
        }
        r(wbVar, rxe.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        r(view, rxe.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.I.a(view, layoutParams);
        }
    }

    public final void s() {
        this.y0 = true;
        this.I.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e != null && this.I.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                fm textView = ((a8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + kj5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void v() {
        if (this.y0) {
            this.y0 = false;
            return;
        }
        bx5 bx5Var = this.m;
        if (bx5Var != null) {
            bx5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        dx5 dx5Var = this.C;
        if (dx5Var == null) {
            return;
        }
        this.C = null;
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(dx5Var.x, 0.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new ch4(dx5Var, (byte) 19));
        this.x0.addListener(new i8(this, dx5Var, viewGroup, (byte) 8));
        boolean z = this.Q;
        if (z && this.x) {
            this.x0.setDuration(250L);
            this.x0.setInterpolator(q53.g);
        } else {
            ValueAnimator valueAnimator2 = this.x0;
            if (z) {
                valueAnimator2.setDuration(380L);
                this.x0.setInterpolator(q53.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
        }
        this.x0.start();
    }

    public final void y(float f) {
        bx5 bx5Var;
        View contentView;
        if (this.x && this.Q && (bx5Var = this.m) != null && (contentView = bx5Var.getContentView()) != null) {
            float f2 = 0.0f;
            float max = Math.max(0.0f, Math.min(1.0f, (f - 0.35f) / 0.45f));
            contentView.setPivotX(0.0f);
            if (this.z) {
                f2 = contentView.getHeight();
            }
            contentView.setPivotY(f2);
            contentView.setAlpha(max);
            float S1 = gl.S1(0.94f, 1.0f, max);
            contentView.setScaleX(S1);
            contentView.setScaleY(S1);
        }
    }

    public final View z(int i) {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null || this.F != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.F) {
                return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
            }
            for (int i2 = 0; i2 < this.F.getChildCount() - 1; i2++) {
                if (i2 == this.F.getChildCount() - 1) {
                    childAt = this.I;
                } else {
                    childAt = this.F.getChildAt(i2);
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

    public hx5(ViewGroup viewGroup, vsb vsbVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.B = -1.0f;
        this.E = new Rect();
        this.O = true;
        this.P = -4;
        this.Z = 1.0f;
        this.s0 = new int[2];
        this.B0 = new int[2];
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = vsbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) gl.B(zsb.v0(zsb.d6, vsbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.J = z;
        this.K = z2;
        this.L = z3;
        E();
    }

    public hx5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, vsb vsbVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.B = -1.0f;
        this.E = new Rect();
        this.O = true;
        this.P = -4;
        this.Z = 1.0f;
        this.s0 = new int[2];
        this.B0 = new int[2];
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(1);
        this.d = vsbVar;
    }
}
