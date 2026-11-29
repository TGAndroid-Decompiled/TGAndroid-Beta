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
public final class bw5 {
    public ViewGroup A;
    public final LinearLayout B;
    public int C;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public byte M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public float U;
    public boolean V;
    public boolean W;
    public boolean X;
    public int Y;
    public short Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public boolean b0;
    public final e c;
    public boolean c0;
    public final wqb d;
    public int d0;
    public final Context e;
    public boolean e0;
    public final View f;
    public boolean f0;
    public Drawable g;
    public float g0;
    public int h;
    public float h0;
    public byte i;
    public boolean i0;
    public boolean j;
    public boolean j0;
    public int k;
    public View k0;
    public int l;
    public ce l0;
    public vv5 m;
    public pl1 m0;
    public g15 n;
    public final int[] n0;
    public final float[] o;
    public Integer o0;
    public Runnable p;
    public Integer p0;
    public float q;
    public Integer q0;
    public float r;
    public Integer r0;
    public short s;
    public ValueAnimator s0;
    public boolean t;
    public boolean t0;
    public boolean u;
    public a7 u0;
    public boolean v;
    public View v0;
    public boolean w;
    public final int[] w0;
    public xv5 x;
    public dc y;
    public final Rect z;

    public bw5(e eVar, View view, boolean z, boolean z2) {
        short s;
        qm5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.z = new Rect();
        this.J = true;
        this.K = -4;
        this.U = 1.0f;
        this.n0 = new int[2];
        this.w0 = new int[2];
        if (eVar.getContext() == null) {
            return;
        }
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof bl3) && ((bl3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof mea) && ((mea) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof fl6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        wqb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        if (hm.B(brb.v0(brb.d6, resourceProvider)) > 0.705d) {
            s = 102;
        } else {
            s = 51;
        }
        this.s = s;
        this.E = z;
        this.G = z2;
        this.F = false;
        C();
    }

    public static void B(View view, ViewGroup viewGroup, float[] fArr) {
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

    public static bw5 G(ViewGroup viewGroup, wqb wqbVar, View view) {
        return new bw5(viewGroup, wqbVar, view, false, false, false);
    }

    public static bw5 H(ViewGroup viewGroup, wqb wqbVar, View view, boolean z) {
        return new bw5(viewGroup, wqbVar, view, z, false, false);
    }

    public static bw5 I(e eVar, View view) {
        return new bw5(eVar, view, false, true);
    }

    public static bw5 J(e eVar, View view) {
        return new bw5(eVar, view, true, true);
    }

    public static void V(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof j8) {
                    ((j8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    V((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(bw5 bw5Var, o8b o8bVar, final HashSet hashSet, boolean z, Runnable runnable, final rfc rfcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = bw5Var.e;
        ak3 ak3Var = new ak3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        ak3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        bw5Var.q(ak3Var, dve.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            a8 a8Var = new a8(2, bw5Var.d, bw5Var.e, false, false);
            a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
            int i = brb.E8;
            a8Var.c(i, brb.F8);
            a8Var.h(0.12f, i);
            a8Var.j(nd6.M0(2131744410, null), 2131231770, null);
            a8Var.setOnClickListener(new lm3(runnable, (byte) 3));
            linearLayout.addView(a8Var, dve.o(-1, -2));
        }
        ArrayList arrayList2 = o8bVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final t8b t8bVar = (t8b) obj;
            final int i3 = t8bVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            a8 a8Var2 = new a8(2, bw5Var.d, bw5Var.e, false, false);
            a8Var2.setChecked(contains);
            a8Var2.setPadding(hm.L(f3), 0, hm.L(f3), 0);
            int i4 = brb.E8;
            a8Var2.c(i4, brb.F8);
            a8Var2.h(f, i4);
            TLRPC.Photo photo = t8bVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                a8Var2.k(t8bVar.b, ep5.f(ad4.w(t8bVar.c.sizes, hm.L(24.0f), false, ad4.w(arrayList, 50, false, null, false), true), t8bVar.c), "50_50", null, null);
            } else {
                a8Var2.j(t8bVar.b, 2131232162, null);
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
                    rfcVar.a(t8bVar);
                }
            });
            linearLayout.addView(a8Var2, dve.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void s(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof yv5) {
                arrayList.add(view);
            }
            if (view instanceof zv5) {
                arrayList2.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    s(viewGroup.getChildAt(i), arrayList, arrayList2);
                }
            }
        }
    }

    public static View w(View view, int i, int i2) {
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
                        View w = w(viewGroup.getChildAt(childCount), i, i2);
                        if (w != null) {
                            return w;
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

    public final View A() {
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.D;
            return actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
        }
        return null;
    }

    public final void C() {
        int i;
        int i2 = 0;
        if (this.F) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (this.E ? 1 : 0) | i;
        if (!this.G) {
            i2 = 4;
        }
        uv5 uv5Var = new uv5(this, this.e, this.d, i3 | i2);
        this.D = uv5Var;
        uv5Var.setDispatchKeyEventListener(new qv5(this, (byte) 0));
        this.A = this.D;
    }

    public final void D() {
        O();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.k0 = view;
        view.getLocationOnScreen(this.n0);
        this.l0 = new ce(this, (byte) 2);
        this.k0.getViewTreeObserver().addOnScrollChangedListener(this.l0);
        pl1 pl1Var = new pl1(this, (byte) 3);
        this.m0 = pl1Var;
        this.k0.addOnLayoutChangeListener(pl1Var);
    }

    public final boolean E() {
        vv5 vv5Var = this.m;
        if (vv5Var != null && vv5Var.isShowing()) {
            return true;
        }
        return false;
    }

    public final void F() {
        if (this.e != null && this.D.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                ((a8) childAt).setMultiline(false);
            }
        }
    }

    public final bw5 K() {
        bw5 bw5Var = new bw5(this.D, this.d);
        bw5Var.C = this.D.b(bw5Var.B);
        return bw5Var;
    }

    public final void L(bw5 bw5Var) {
        this.t0 = true;
        this.D.getSwipeBack().e(bw5Var.C);
    }

    public final void M() {
        if (this.e != null && this.D.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                a8 a8Var = (a8) childAt;
                a8Var.setRightIcon(2131232404);
                a8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                a8Var.getRightIcon().setScaleX(0.85f);
                a8Var.getRightIcon().setScaleY(0.85f);
            }
        }
    }

    public final void N(Runnable runnable) {
        if (runnable != null && this.e != null && this.D.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                a8 a8Var = (a8) childAt;
                a8Var.setRightIcon(2131232249);
                a8Var.getRightIcon().setAlpha(0.4f);
                a8Var.setOnClickListener(new rv5(this, runnable, (byte) 2));
            }
        }
    }

    public final void O() {
        View view = this.k0;
        if (view != null) {
            if (this.l0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.l0);
                }
            }
            pl1 pl1Var = this.m0;
            if (pl1Var != null) {
                this.k0.removeOnLayoutChangeListener(pl1Var);
            }
        }
        this.l0 = null;
        this.m0 = null;
        this.k0 = null;
    }

    public final void P() {
        View view;
        ViewGroup viewGroup;
        int i;
        int x;
        float width;
        float f;
        float height;
        int y;
        int[] iArr;
        vv5 vv5Var = this.m;
        if (vv5Var != null && vv5Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.A != null && this.D != null) {
            float[] fArr = this.o;
            B(view, viewGroup, fArr);
            float f2 = fArr[1];
            float f3 = fArr[0];
            if (this.i0) {
                viewGroup.getLocationOnScreen(new int[2]);
                f3 += iArr[0];
                f2 += iArr[1];
            }
            RectF rectF = new RectF();
            if (view instanceof aw5) {
                ((aw5) view).e(rectF);
            } else {
                int i2 = this.N;
                if (i2 != 0 && (i = this.O) != 0) {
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
            this.A.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), Integer.MIN_VALUE));
            RectF rectF2 = new RectF();
            Rect padding = this.D.getPadding();
            rectF2.set(padding.left, padding.top, this.A.getMeasuredWidth() - padding.right, this.A.getMeasuredHeight() - padding.bottom);
            if (hm.O1()) {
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
                    f = this.A.getMeasuredWidth() / 2.0f;
                } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else {
                    x = (int) ((viewGroup.getX() + f4) - rectF2.left);
                }
                x = (int) (width - f);
            }
            if (this.e0) {
                height = 0.0f;
            } else {
                height = rectF.height();
            }
            if (this.c0) {
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, hm.q.y) - this.A.getMeasuredHeight()));
            } else {
                if (this.a0 || f5 + height + this.A.getMeasuredHeight() + hm.L(16.0f) > hm.q.y - hm.n) {
                    f5 = (f5 - height) - this.A.getMeasuredHeight();
                    if (this.b0 && Math.max(0.0f, f5 + height) + this.A.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                        f5 = (((viewGroup.getHeight() - this.A.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                    }
                }
                y = (int) (viewGroup.getY() + f5 + height);
            }
            float f6 = x + this.q;
            this.g0 = f6;
            float f7 = y + this.r;
            this.h0 = f7;
            this.m.update((int) f6, (int) f7, -1, -1);
        }
    }

    public final void Q(int i) {
        View childAt;
        for (int i2 = 0; i2 < this.A.getChildCount(); i2++) {
            if (i2 == this.A.getChildCount() - 1) {
                childAt = this.D;
            } else {
                childAt = this.A.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
        }
    }

    public final void R(lm0 lm0Var, om0 om0Var, boolean z) {
        View view = this.A;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            jm0 c = lm0Var.c(view, null, z);
            c.q(om0Var);
            c.r(hm.L(8.0f));
            c.S.e = true;
            c.s(hm.L(12.0f));
            view.setBackground(c);
        }
    }

    public final void S(tm0 tm0Var, float f, float f2) {
        Drawable e = b10.e(this.e, 2131232584);
        ViewGroup viewGroup = this.A;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new wm0(new xm0(tm0Var, viewGroup, 5, false), this.A.getX() + this.g0 + f, this.A.getY() + this.h0 + f2, e, hm.L(12.0f)));
            return;
        }
        for (int i = 0; i < this.A.getChildCount(); i++) {
            View childAt = this.A.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new wm0(new xm0(tm0Var, childAt, 5, false), this.A.getX() + this.g0 + f + childAt.getX(), this.A.getY() + this.h0 + f2 + childAt.getY(), e, hm.L(12.0f)));
            }
        }
    }

    public final void T(int i, int i2) {
        View childAt;
        this.p0 = Integer.valueOf(i);
        this.q0 = Integer.valueOf(i2);
        for (int i3 = 0; i3 < this.A.getChildCount(); i3++) {
            if (i3 == this.A.getChildCount() - 1) {
                childAt = this.D;
            } else {
                childAt = this.A.getChildAt(i3);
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

    public final void U(int i) {
        View childAt;
        this.o0 = Integer.valueOf(i);
        if (this.A != null) {
            for (int i2 = 0; i2 < this.A.getChildCount(); i2++) {
                if (i2 == this.A.getChildCount() - 1) {
                    childAt = this.D;
                } else {
                    childAt = this.A.getChildAt(i2);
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

    public final void W(int i) {
        this.i = i;
        if (i == 5 && this.E) {
            ViewGroup viewGroup = this.A;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).c = true;
            }
        }
    }

    public final void X(Drawable drawable) {
        this.g = drawable;
        this.h = 0;
        if ((drawable instanceof ShapeDrawable) && Build.VERSION.SDK_INT >= 29) {
            this.h = ((ShapeDrawable) drawable).getPaint().getShadowLayerColor();
        }
    }

    public final void Y(float f) {
        vv5 vv5Var = this.m;
        if (vv5Var != null) {
            vv5Var.update((int) this.g0, (int) (this.h0 + f), -1, -1);
        }
    }

    public final void Z() {
        View childAt;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        if (this.A != null) {
            for (int i5 = 0; i5 < this.A.getChildCount(); i5++) {
                if (i5 == this.A.getChildCount() - 1) {
                    childAt = this.D;
                } else {
                    childAt = this.A.getChildAt(i5);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    qrb qrbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = qrbVar.getChildAt(0);
                        View childAt3 = qrbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof a8;
                        wqb wqbVar = this.d;
                        if (z3) {
                            a8 a8Var = (a8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a8Var.n(true, z2);
                        } else if (!(childAt2 instanceof s77) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i6 = brb.I5;
                                int v0 = brb.v0(i6, wqbVar);
                                if (childAt2 == childAt3) {
                                    i2 = 12;
                                } else {
                                    i2 = 0;
                                }
                                hg0 Y = brb.Y(v0, 12, i2);
                                wrb M = asb.M(i6);
                                childAt2.setBackground(Y);
                                asb.j(childAt2, Y, null, M, wqbVar);
                            }
                        } else {
                            int i7 = brb.I5;
                            int v02 = brb.v0(i7, wqbVar);
                            if (childAt2 == childAt3) {
                                i = 12;
                            } else {
                                i = 0;
                            }
                            asb.R(childAt2, brb.Y(v02, 12, i), null, asb.M(i7), wqbVar);
                        }
                        if (childAt3 instanceof a8) {
                            a8 a8Var2 = (a8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            a8Var2.n(z, true);
                        } else if (!(childAt3 instanceof s77) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i8 = brb.I5;
                                int v03 = brb.v0(i8, wqbVar);
                                if (childAt2 == childAt3) {
                                    i4 = 12;
                                } else {
                                    i4 = 0;
                                }
                                hg0 Y2 = brb.Y(v03, i4, 12);
                                wrb M2 = asb.M(i8);
                                childAt3.setBackground(Y2);
                                asb.j(childAt3, Y2, null, M2, wqbVar);
                            }
                        } else {
                            int i9 = brb.I5;
                            int v04 = brb.v0(i9, wqbVar);
                            if (childAt2 == childAt3) {
                                i3 = 12;
                            } else {
                                i3 = 0;
                            }
                            asb.R(childAt3, brb.Y(v04, i3, 12), null, asb.M(i9), wqbVar);
                        }
                    }
                }
            }
        }
    }

    public final void a(int r8, android.graphics.drawable.Drawable r9, java.lang.CharSequence r10, java.lang.String r11, int r12, int r13, java.lang.Runnable r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.a0():void");
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = brb.p7;
            i3 = i2;
        } else {
            i2 = brb.F8;
            i3 = brb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void c(defpackage.a8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.c(a8):void");
    }

    public final void c0(int i, int i2) {
        View w = w(this.A, i, i2);
        View view = this.v0;
        if (w != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.v0 = w;
            if (w != null) {
                w.setPressed(true);
            }
        }
        View view2 = this.v0;
        if (view2 != null) {
            int[] iArr = this.w0;
            view2.getLocationOnScreen(iArr);
            this.v0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.d(int, boolean, java.lang.Runnable):void");
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.a8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.g():a8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.oj9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw5.i(boolean, int, oj9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j() {
        j8 j8Var = new j8(this.e, this.d);
        j8Var.setTag(2131296439, 1);
        Integer num = this.o0;
        if (num != null) {
            j8Var.setColor(num.intValue());
        }
        q(j8Var, dve.o(-1, 8));
    }

    public final void k(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, brb.F8, brb.E8, runnable);
    }

    public final void l(int i, Runnable runnable, String str, boolean z, boolean z2) {
        if (!z) {
            return;
        }
        b(i, str, runnable, z2);
    }

    public final void m(TLObject tLObject, String str, Runnable runnable) {
        Context context = this.e;
        FrameLayout frameLayout = new FrameLayout(context);
        int i = brb.i6;
        wqb wqbVar = this.d;
        hg0 Y = brb.Y(brb.v0(i, wqbVar), 0, 12);
        wrb M = asb.M(i);
        frameLayout.setBackground(Y);
        asb.j(frameLayout, Y, null, M, wqbVar);
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(17.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        df0Var.g(tLObject, rc0Var);
        frameLayout.addView(df0Var, dve.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(nec.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = um8.l(frameLayout, textView, dve.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        asb.X(l, brb.q5, wqbVar);
        l.setTextSize(1, 13.0f);
        l.setText(hm.E2(str, false, hm.L(1.0f), hm.L(0.66f)));
        frameLayout.addView(l, dve.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new rv5(this, runnable, (byte) 1));
        q(frameLayout, dve.o(-1, 52));
    }

    public final void n(boolean z) {
        int i;
        int i2;
        int i3;
        float f;
        boolean z2 = this.A instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.A = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.A;
            View view = this.D;
            int i4 = this.d0;
            if (i4 > 0) {
                f = i4 / hm.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dve.z(-1.0f), dve.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, i, this.d, context);
        this.D = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new qv5(this, (byte) 1));
        ViewGroup viewGroup2 = this.A;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.D;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, dve.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void o(int i, int i2, CharSequence charSequence) {
        xb xbVar = new xb(this.e, (byte) 22);
        xbVar.setTextSize(1, i);
        asb.X(xbVar, brb.j5, this.d);
        xbVar.setPadding(hm.L(13.0f), hm.L(8.0f), hm.L(13.0f), hm.L(8.0f));
        xbVar.setText(uw3.m(charSequence, xbVar.getPaint().getFontMetricsInt(), false, null, 0));
        xbVar.setTag(2131296439, 1);
        xbVar.setTypeface(null);
        op7.i(xbVar);
        if (i2 > 0) {
            xbVar.setMaxWidth(i2);
        }
        q(xbVar, dve.o(-1, -2));
    }

    public final void p(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        q(view, dve.o(-1, -2));
    }

    public final void q(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.D.a(view, layoutParams);
        }
    }

    public final void r() {
        this.t0 = true;
        this.D.getSwipeBack().b(true);
    }

    public final void t() {
        if (this.e != null && this.D.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof a8) {
                gn textView = ((a8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ei5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void u() {
        if (this.t0) {
            this.t0 = false;
            return;
        }
        vv5 vv5Var = this.m;
        if (vv5Var != null) {
            vv5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void v(ViewGroup viewGroup) {
        xv5 xv5Var = this.x;
        if (xv5Var == null) {
            return;
        }
        this.x = null;
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(xv5Var.x, 0.0f);
        this.s0 = ofFloat;
        ofFloat.addUpdateListener(new ah4(xv5Var, (byte) 17));
        this.s0.addListener(new i8(this, xv5Var, viewGroup, (byte) 8));
        boolean z = this.L;
        ValueAnimator valueAnimator2 = this.s0;
        if (z) {
            valueAnimator2.setDuration(380L);
            this.s0.setInterpolator(r53.h);
        } else {
            valueAnimator2.setDuration(150L);
        }
        this.s0.start();
    }

    public final View x(int i) {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null || this.A != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.A) {
                return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
            }
            for (int i2 = 0; i2 < this.A.getChildCount() - 1; i2++) {
                if (i2 == this.A.getChildCount() - 1) {
                    childAt = this.D;
                } else {
                    childAt = this.A.getChildAt(i2);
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

    public final int y() {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.A == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.A) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.A.getChildCount() - 1; i2++) {
            if (i2 == this.A.getChildCount() - 1) {
                childAt = this.D;
            } else {
                childAt = this.A.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i;
            }
        }
        return i;
    }

    public final a8 z() {
        LinearLayout linearLayout = this.B;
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.D;
            View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
            if (childAt2 instanceof a8) {
                return (a8) childAt2;
            }
            return null;
        }
        return null;
    }

    public bw5(ViewGroup viewGroup, wqb wqbVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.z = new Rect();
        this.J = true;
        this.K = -4;
        this.U = 1.0f;
        this.n0 = new int[2];
        this.w0 = new int[2];
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = wqbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) hm.B(brb.v0(brb.d6, wqbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.E = z;
        this.F = z2;
        this.G = z3;
        C();
    }

    public bw5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, wqb wqbVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.z = new Rect();
        this.J = true;
        this.K = -4;
        this.U = 1.0f;
        this.n0 = new int[2];
        this.w0 = new int[2];
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.B = linearLayout;
        linearLayout.setOrientation(1);
        this.d = wqbVar;
    }
}
