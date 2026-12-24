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
public final class g16 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public c16 E;
    public Integer E0;
    public nd F;
    public ValueAnimator F0;
    public final Rect G;
    public boolean G0;
    public ViewGroup H;
    public c7 H0;
    public final LinearLayout I;
    public View I0;
    public int J;
    public final int[] J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public qm0 K0;
    public final boolean L;
    public final RectF L0;
    public final boolean M;
    public final boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public int R;
    public boolean S;
    public byte T;
    public int U;
    public int V;
    public int W;
    public int X;
    public ArrayList Y;
    public ArrayList Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public float b0;
    public final e c;
    public boolean c0;
    public final k0c d;
    public float d0;
    public final Context e;
    public float e0;
    public final View f;
    public float f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public boolean i0;
    public boolean j;
    public int j0;
    public int k;
    public short k0;
    public int l;
    public boolean l0;
    public z06 m;
    public boolean m0;
    public t55 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public int p0;
    public float q;
    public boolean q0;
    public float r;
    public boolean r0;
    public short s;
    public float s0;
    public boolean t;
    public float t0;
    public boolean u;
    public boolean u0;
    public boolean v;
    public qm0 v0;
    public boolean w;
    public boolean w0;
    public im0 x;
    public View x0;
    public boolean y;
    public od y0;
    public boolean z;
    public yl1 z0;

    public g16(e eVar, View view, boolean z) {
        short s;
        tr5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.J0 = new int[2];
        this.L0 = new RectF();
        if (eVar.getContext() != null) {
            im0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof om3) && ((om3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof bna) && ((bna) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof qq6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            k0c resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            if (bm.B(p0c.u0(p0c.X5, resourceProvider)) > 0.705d) {
                s = 102;
            } else {
                s = 51;
            }
            this.s = s;
            this.L = z;
            this.N = true;
            this.M = false;
            E();
            if (itemOptionsGlassColors != null) {
                this.x = itemOptionsGlassColors;
                this.v = true;
                this.s = (short) 26;
            }
        }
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

    public static g16 I(ViewGroup viewGroup, k0c k0cVar, View view) {
        return new g16(viewGroup, k0cVar, view, false, false, false);
    }

    public static g16 J(ViewGroup viewGroup, k0c k0cVar, View view, boolean z) {
        return new g16(viewGroup, k0cVar, view, z, false, false);
    }

    public static g16 K(e eVar, View view) {
        return new g16(eVar, view, false);
    }

    public static g16 L(e eVar, View view) {
        return new g16(eVar, view, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(g16 g16Var, nhb nhbVar, final HashSet hashSet, boolean z, Runnable runnable, final cqc cqcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = g16Var.e;
        nl3 nl3Var = new nl3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        nl3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        g16Var.r(nl3Var, o6f.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, g16Var.d, g16Var.e, false, false);
            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            int i = p0c.y8;
            c8Var.c(i, p0c.z8);
            c8Var.i(0.12f, i);
            c8Var.k(wi6.M0(2131744266, null), 2131231777, null);
            c8Var.setOnClickListener(new xn3(runnable, (byte) 5));
            linearLayout.addView(c8Var, o6f.o(-1, -2));
        }
        ArrayList arrayList2 = nhbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final shb shbVar = (shb) obj;
            final int i3 = shbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, g16Var.d, g16Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(bm.M(f3), 0, bm.M(f3), 0);
            int i4 = p0c.y8;
            c8Var2.c(i4, p0c.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = shbVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                c8Var2.l(shbVar.b, gu5.f(uf4.y(shbVar.c.sizes, bm.M(24.0f), false, uf4.y(arrayList, 50, false, null, false), true), shbVar.c), "50_50", null, null);
            } else {
                c8Var2.k(shbVar.b, 2131232170, null);
            }
            c8Var2.setOnClickListener(new View.OnClickListener() {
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
                    cqcVar.a(shbVar);
                }
            });
            linearLayout.addView(c8Var2, o6f.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof d16) {
                arrayList.add(view);
            }
            if (view instanceof e16) {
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
                if (view.isClickable() && view.isEnabled() && !(view instanceof l8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.H.getChildCount() - 1; i2++) {
            if (i2 == this.H.getChildCount() - 1) {
                childAt = this.K;
            } else {
                childAt = this.H.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i;
            }
        }
        return i;
    }

    public final c8 B() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                if (childAt instanceof c8) {
                    return (c8) childAt;
                }
                return null;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
            View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
            if (childAt2 instanceof c8) {
                return (c8) childAt2;
            }
            return null;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
            return actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
        }
        return null;
    }

    public final void E() {
        int i;
        int i2 = 0;
        if (this.M) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (this.L ? 1 : 0) | i;
        if (!this.N) {
            i2 = 4;
        }
        y06 y06Var = new y06(this, this.e, this.d, i3 | i2);
        this.K = y06Var;
        y06Var.setDispatchKeyEventListener(new u06(this, (byte) 0));
        this.H = this.K;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.x0 = view;
        view.getLocationOnScreen(this.A0);
        this.y0 = new od(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        yl1 yl1Var = new yl1(this, (byte) 6);
        this.z0 = yl1Var;
        this.x0.addOnLayoutChangeListener(yl1Var);
    }

    public final boolean G() {
        z06 z06Var = this.m;
        if (z06Var != null && z06Var.isShowing()) {
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                ((c8) childAt).setMultiline(false);
            }
        }
    }

    public final g16 M() {
        g16 g16Var = new g16(this.K, this.d);
        g16Var.J = this.K.b(g16Var.I);
        return g16Var;
    }

    public final void N(g16 g16Var) {
        this.G0 = true;
        this.K.getSwipeBack().e(g16Var.J);
    }

    public final void O() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232412);
                c8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                c8Var.getRightIcon().setScaleX(0.85f);
                c8Var.getRightIcon().setScaleY(0.85f);
            }
        }
    }

    public final void P(Runnable runnable) {
        if (runnable != null && this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232257);
                c8Var.getRightIcon().setAlpha(0.4f);
                c8Var.setOnClickListener(new v06(this, runnable, (byte) 2));
            }
        }
    }

    public final void Q() {
        View view = this.x0;
        if (view != null) {
            if (this.y0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.y0);
                }
            }
            yl1 yl1Var = this.z0;
            if (yl1Var != null) {
                this.x0.removeOnLayoutChangeListener(yl1Var);
            }
        }
        this.y0 = null;
        this.z0 = null;
        this.x0 = null;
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
        z06 z06Var = this.m;
        if (z06Var != null && z06Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.H != null && this.K != null) {
            float[] fArr = this.o;
            D(view, viewGroup, fArr);
            float f2 = fArr[1];
            float f3 = fArr[0];
            if (this.u0) {
                viewGroup.getLocationOnScreen(new int[2]);
                f3 += iArr[0];
                f2 += iArr[1];
            }
            RectF rectF = new RectF();
            if (view instanceof f16) {
                ((f16) view).e(rectF);
            } else {
                int i2 = this.U;
                if (i2 != 0 && (i = this.V) != 0) {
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
            this.H.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), Integer.MIN_VALUE));
            RectF rectF2 = new RectF();
            Rect padding = this.K.getPadding();
            rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
            if (bm.S1()) {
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
                    f = this.H.getMeasuredWidth() / 2.0f;
                } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else {
                    x = (int) ((viewGroup.getX() + f4) - rectF2.left);
                }
                x = (int) (width - f);
            }
            if (this.q0) {
                height = 0.0f;
            } else {
                height = rectF.height();
            }
            if (this.o0) {
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, bm.q.y) - this.H.getMeasuredHeight()));
            } else {
                if (this.l0 || f5 + height + this.H.getMeasuredHeight() + bm.M(16.0f) > bm.q.y - bm.n) {
                    f5 = (f5 - height) - this.H.getMeasuredHeight();
                    if (this.m0 && Math.max(0.0f, f5 + height) + this.H.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                        f5 = (((viewGroup.getHeight() - this.H.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                    }
                }
                y = (int) (viewGroup.getY() + f5 + height);
            }
            float f6 = x + this.q;
            this.s0 = f6;
            float f7 = y + this.r;
            this.t0 = f7;
            this.m.update((int) f6, (int) f7, -1, -1);
        }
    }

    public final void S(int i) {
        View childAt;
        for (int i2 = 0; i2 < this.H.getChildCount(); i2++) {
            if (i2 == this.H.getChildCount() - 1) {
                childAt = this.K;
            } else {
                childAt = this.H.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
        }
    }

    public final void T(sm0 sm0Var, vm0 vm0Var, boolean z) {
        View view = this.H;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            qm0 c = sm0Var.c(view, null, z);
            c.q(vm0Var);
            c.r(bm.M(8.0f));
            c.S.e = true;
            c.s(bm.M(12.0f));
            view.setBackground(c);
        }
    }

    public final void U(an0 an0Var, float f, float f2) {
        Drawable e = o40.e(this.e, 2131232597);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new dn0(new en0(an0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, bm.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new dn0(new en0(an0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, bm.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        View childAt;
        this.C0 = Integer.valueOf(i);
        this.D0 = Integer.valueOf(i2);
        for (int i3 = 0; i3 < this.H.getChildCount(); i3++) {
            if (i3 == this.H.getChildCount() - 1) {
                childAt = this.K;
            } else {
                childAt = this.H.getChildAt(i3);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i4);
                    if (childAt2 instanceof c8) {
                        ((c8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof c8) {
                ((c8) childAt).d(i, i2);
            }
        }
    }

    public final void W(int i) {
        View childAt;
        this.B0 = Integer.valueOf(i);
        if (this.H != null) {
            for (int i2 = 0; i2 < this.H.getChildCount(); i2++) {
                if (i2 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                        if (childAt2 instanceof l8) {
                            ((l8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                }
            }
        }
    }

    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.L) {
            ViewGroup viewGroup = this.H;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0(float f) {
        z06 z06Var = this.m;
        if (z06Var != null) {
            z06Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            qm0 qm0Var = this.v0;
            if (qm0Var != null) {
                qm0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = p0c.j7;
            i3 = i2;
        } else {
            i2 = p0c.z8;
            i3 = p0c.y8;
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
        if (this.H != null) {
            int i6 = this.C;
            if (i6 > 0) {
                i = Math.round(i6 / bm.p);
            } else {
                i = 12;
            }
            for (int i7 = 0; i7 < this.H.getChildCount(); i7++) {
                if (i7 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i7);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    d1c d1cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = d1cVar.getChildAt(0);
                        View childAt3 = d1cVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof c8;
                        k0c k0cVar = this.d;
                        if (z3) {
                            c8 c8Var = (c8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var.n(i, true, z2);
                        } else if (!(childAt2 instanceof gd7) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i8 = p0c.C5;
                                int u0 = p0c.u0(i8, k0cVar);
                                if (childAt2 == childAt3) {
                                    i3 = i;
                                } else {
                                    i3 = 0;
                                }
                                tx9 W = p0c.W(u0, i, i3);
                                n1c M = r1c.M(i8);
                                childAt2.setBackground(W);
                                r1c.j(childAt2, W, null, M, k0cVar);
                            }
                        } else {
                            int i9 = p0c.C5;
                            int u02 = p0c.u0(i9, k0cVar);
                            if (childAt2 == childAt3) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                            r1c.R(childAt2, p0c.W(u02, i, i2), null, r1c.M(i9), k0cVar);
                        }
                        if (childAt3 instanceof c8) {
                            c8 c8Var2 = (c8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8Var2.n(i, z, true);
                        } else if (!(childAt3 instanceof gd7) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i10 = p0c.C5;
                                int u03 = p0c.u0(i10, k0cVar);
                                if (childAt2 == childAt3) {
                                    i5 = i;
                                } else {
                                    i5 = 0;
                                }
                                tx9 W2 = p0c.W(u03, i5, i);
                                n1c M2 = r1c.M(i10);
                                childAt3.setBackground(W2);
                                r1c.j(childAt3, W2, null, M2, k0cVar);
                            }
                        } else {
                            int i11 = p0c.C5;
                            int u04 = p0c.u0(i11, k0cVar);
                            if (childAt2 == childAt3) {
                                i4 = i;
                            } else {
                                i4 = 0;
                            }
                            r1c.R(childAt3, p0c.W(u04, i4, i), null, r1c.M(i11), k0cVar);
                        }
                    }
                }
            }
        }
    }

    public final void c(defpackage.c8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.c(c8):void");
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.c0():void");
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.d(int, boolean, java.lang.Runnable):void");
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.H, i, i2);
        View view = this.I0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.I0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.I0;
        if (view2 != null) {
            int[] iArr = this.J0;
            view2.getLocationOnScreen(iArr);
            this.I0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.c8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.g():c8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.qr9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g16.i(boolean, int, qr9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j(int i, long j, Runnable runnable) {
        boolean z;
        int i2;
        TLObject d2 = pk7.u1(i).d2(j);
        boolean z2 = d2 instanceof TLRPC.User;
        if ((d2 instanceof TLRPC.Chat) && bf2.V((TLRPC.Chat) d2)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            i2 = 2131743020;
        } else if (z) {
            i2 = 2131743034;
        } else {
            i2 = 2131743027;
        }
        n(d2, wi6.M0(i2, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(2131296439, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, o6f.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, p0c.z8, p0c.y8, runnable);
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
        int i = p0c.c6;
        k0c k0cVar = this.d;
        tx9 W = p0c.W(p0c.u0(i, k0cVar), 0, 12);
        n1c M = r1c.M(i);
        frameLayout.setBackground(W);
        r1c.j(frameLayout, W, null, M, k0cVar);
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(17.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        mf0Var.g(tLObject, ad0Var);
        frameLayout.addView(mf0Var, o6f.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(moc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView m = vu8.m(frameLayout, textView, o6f.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        r1c.X(m, p0c.k5, k0cVar);
        m.setTextSize(1, 13.0f);
        m.setText(bm.I2(str, false, bm.M(1.0f), bm.M(0.66f)));
        frameLayout.addView(m, o6f.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new v06(this, runnable, (byte) 1));
        r(frameLayout, o6f.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        int i3;
        float f;
        boolean z2 = this.H instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.H = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.H;
            View view = this.K;
            int i4 = this.p0;
            if (i4 > 0) {
                f = i4 / bm.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(o6f.z(-1.0f), o6f.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, i, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new u06(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, o6f.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 22);
        acVar.setTextSize(1, i);
        r1c.X(acVar, p0c.d5, this.d);
        acVar.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        acVar.setText(sy3.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(2131296439, 1);
        acVar.setTypeface(null);
        xw7.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, o6f.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        r(view, o6f.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.K.a(view, layoutParams);
        }
    }

    public final void s() {
        this.G0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                an textView = ((c8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + in5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void v() {
        if (this.G0) {
            this.G0 = false;
            return;
        }
        z06 z06Var = this.m;
        if (z06Var != null) {
            z06Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        boolean z;
        c16 c16Var = this.E;
        if (c16Var == null) {
            return;
        }
        this.E = null;
        if (this.B && this.S) {
            z = true;
        } else {
            z = false;
        }
        c16Var.a = z;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(c16Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new kd4(c16Var, (byte) 24));
        this.F0.addListener(new k8(this, c16Var, viewGroup, (byte) 8));
        if (c16Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(a73.g);
        } else {
            boolean z2 = this.S;
            if (z2 && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(a73.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z2) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(a73.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        z06 z06Var;
        View contentView;
        if (this.y && this.S && (z06Var = this.m) != null && (contentView = z06Var.getContentView()) != null) {
            float f2 = 0.0f;
            float g = xu2.g(f, 0.35f, 0.45f, 1.0f, 0.0f);
            contentView.setPivotX(0.0f);
            if (this.A) {
                f2 = contentView.getHeight();
            }
            contentView.setPivotY(f2);
            contentView.setAlpha(g);
            float V1 = bm.V1(0.94f, 1.0f, g);
            contentView.setScaleX(V1);
            contentView.setScaleY(V1);
        }
    }

    public final View z(int i) {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null || this.H != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
                return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
            }
            for (int i2 = 0; i2 < this.H.getChildCount() - 1; i2++) {
                if (i2 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i2);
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

    public g16(ViewGroup viewGroup, k0c k0cVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.J0 = new int[2];
        this.L0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = k0cVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) bm.B(p0c.u0(p0c.X5, k0cVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public g16(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, k0c k0cVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.J0 = new int[2];
        this.L0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = k0cVar;
    }
}
