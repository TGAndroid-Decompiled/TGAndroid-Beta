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
public final class d76 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public z66 E;
    public Integer E0;
    public gc F;
    public ValueAnimator F0;
    public final Rect G;
    public e4b G0;
    public ViewGroup H;
    public i4b H0;
    public final LinearLayout I;
    public boolean I0;
    public int J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public c7 K0;
    public final boolean L;
    public View L0;
    public final boolean M;
    public final int[] M0;
    public final boolean N;
    public ho0 N0;
    public boolean O;
    public final RectF O0;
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
    public final z6c d;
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
    public w66 m;
    public boolean m0;
    public eb5 n;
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
    public ho0 v0;
    public boolean w;
    public boolean w0;
    public zn0 x;
    public View x0;
    public boolean y;
    public pe y0;
    public boolean z;
    public tn1 z0;

    public d76(e eVar, View view, boolean z) {
        short s;
        dx5 parentLayout;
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
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (eVar.getContext() != null) {
            zn0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof eq3) && ((eq3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof rta) && ((rta) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof pw6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            z6c resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            if (cn.B(d7c.u0(d7c.X5, resourceProvider)) > 0.705d) {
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

    public static d76 I(ViewGroup viewGroup, z6c z6cVar, View view) {
        return new d76(viewGroup, z6cVar, view, false, false, false);
    }

    public static d76 J(ViewGroup viewGroup, z6c z6cVar, View view, boolean z) {
        return new d76(viewGroup, z6cVar, view, z, false, false);
    }

    public static d76 K(e eVar, View view) {
        return new d76(eVar, view, false);
    }

    public static d76 L(e eVar, View view) {
        return new d76(eVar, view, true);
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

    public static void e(d76 d76Var, job jobVar, final HashSet hashSet, boolean z, Runnable runnable, final cxc cxcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = d76Var.e;
        ep3 ep3Var = new ep3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        ep3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        d76Var.r(ep3Var, eff.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, d76Var.d, d76Var.e, false, false);
            c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
            int i = d7c.y8;
            c8Var.c(i, d7c.z8);
            c8Var.i(0.12f, i);
            c8Var.k(uo6.M0(2131744238, null), 2131231778, null);
            c8Var.setOnClickListener(new or3(runnable, (byte) 5));
            linearLayout.addView(c8Var, eff.o(-1, -2));
        }
        ArrayList arrayList2 = jobVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final oob oobVar = (oob) obj;
            final int i3 = oobVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, d76Var.d, d76Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(cn.M(f3), 0, cn.M(f3), 0);
            int i4 = d7c.y8;
            c8Var2.c(i4, d7c.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = oobVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                c8Var2.l(oobVar.b, tz5.f(mk4.y(oobVar.c.sizes, cn.M(24.0f), false, mk4.y(arrayList, 50, false, null, false), true), oobVar.c), "50_50", null, null);
            } else {
                c8Var2.k(oobVar.b, 2131232171, null);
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
                    cxcVar.a(oobVar);
                }
            });
            linearLayout.addView(c8Var2, eff.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof a76) {
                arrayList.add(view);
            }
            if (view instanceof b76) {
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
            View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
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
            return actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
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
        v66 v66Var = new v66(this, this.e, this.d, i3 | i2);
        this.K = v66Var;
        v66Var.setDispatchKeyEventListener(new r66(this, (byte) 0));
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
        this.y0 = new pe(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        tn1 tn1Var = new tn1(this, (byte) 6);
        this.z0 = tn1Var;
        this.x0.addOnLayoutChangeListener(tn1Var);
    }

    public final boolean G() {
        w66 w66Var = this.m;
        if ((w66Var != null && w66Var.isShowing()) || this.I0) {
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                ((c8) childAt).setMultiline(false);
            }
        }
    }

    public final d76 M() {
        d76 d76Var = new d76(this.K, this.d);
        d76Var.J = this.K.b(d76Var.I);
        return d76Var;
    }

    public final void N(d76 d76Var) {
        this.J0 = true;
        this.K.getSwipeBack().e(d76Var.J);
    }

    public final void O() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232413);
                c8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                c8Var.getRightIcon().setScaleX(0.85f);
                c8Var.getRightIcon().setScaleY(0.85f);
            }
        }
    }

    public final void P(Runnable runnable) {
        if (runnable != null && this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232258);
                c8Var.getRightIcon().setAlpha(0.4f);
                c8Var.setOnClickListener(new s66(this, runnable, (byte) 2));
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
            tn1 tn1Var = this.z0;
            if (tn1Var != null) {
                this.x0.removeOnLayoutChangeListener(tn1Var);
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
        w66 w66Var = this.m;
        if (w66Var != null && w66Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.H != null && this.K != null) {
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
            if (view instanceof c76) {
                ((c76) view).d(rectF);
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
            if (cn.S1()) {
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
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, cn.q.y) - this.H.getMeasuredHeight()));
            } else {
                if (this.l0 || f5 + height + this.H.getMeasuredHeight() + cn.M(16.0f) > cn.q.y - cn.n) {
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

    public final void T(jo0 jo0Var, mo0 mo0Var, boolean z) {
        View view = this.H;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            ho0 c = jo0Var.c(view, null, z);
            c.q(mo0Var);
            c.r(cn.M(8.0f));
            c.V.e = true;
            c.s(cn.M(12.0f));
            view.setBackground(c);
        }
    }

    public final void U(so0 so0Var, float f, float f2) {
        Drawable e = y50.e(this.e, 2131232598);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new vo0(new wo0(so0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, cn.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new vo0(new wo0(so0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, cn.M(12.0f)));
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
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i4);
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
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0(float f) {
        w66 w66Var = this.m;
        if (w66Var != null) {
            w66Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            ho0 ho0Var = this.v0;
            if (ho0Var != null) {
                ho0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = d7c.j7;
            i3 = i2;
        } else {
            i2 = d7c.z8;
            i3 = d7c.y8;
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
                i = Math.round(i6 / cn.p);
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
                    r7c r7cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = r7cVar.getChildAt(0);
                        View childAt3 = r7cVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof c8;
                        z6c z6cVar = this.d;
                        if (z3) {
                            c8 c8Var = (c8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var.n(i, true, z2);
                        } else if (!(childAt2 instanceof ri7) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i8 = d7c.C5;
                                int u0 = d7c.u0(i8, z6cVar);
                                if (childAt2 == childAt3) {
                                    i3 = i;
                                } else {
                                    i3 = 0;
                                }
                                k3a W = d7c.W(u0, i, i3);
                                b8c M = f8c.M(i8);
                                childAt2.setBackground(W);
                                f8c.j(childAt2, W, null, M, z6cVar);
                            }
                        } else {
                            int i9 = d7c.C5;
                            int u02 = d7c.u0(i9, z6cVar);
                            if (childAt2 == childAt3) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                            f8c.R(childAt2, d7c.W(u02, i, i2), null, f8c.M(i9), z6cVar);
                        }
                        if (childAt3 instanceof c8) {
                            c8 c8Var2 = (c8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8Var2.n(i, z, true);
                        } else if (!(childAt3 instanceof ri7) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i10 = d7c.C5;
                                int u03 = d7c.u0(i10, z6cVar);
                                if (childAt2 == childAt3) {
                                    i5 = i;
                                } else {
                                    i5 = 0;
                                }
                                k3a W2 = d7c.W(u03, i5, i);
                                b8c M2 = f8c.M(i10);
                                childAt3.setBackground(W2);
                                f8c.j(childAt3, W2, null, M2, z6cVar);
                            }
                        } else {
                            int i11 = d7c.C5;
                            int u04 = d7c.u0(i11, z6cVar);
                            if (childAt2 == childAt3) {
                                i4 = i;
                            } else {
                                i4 = 0;
                            }
                            f8c.R(childAt3, d7c.W(u04, i4, i), null, f8c.M(i11), z6cVar);
                        }
                    }
                }
            }
        }
    }

    public final void c(defpackage.c8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.c(c8):void");
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.c0():void");
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.d(int, boolean, java.lang.Runnable):void");
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.H, i, i2);
        View view = this.L0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.L0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.L0;
        if (view2 != null) {
            int[] iArr = this.M0;
            view2.getLocationOnScreen(iArr);
            this.L0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.c8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.g():c8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.ix9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.i(boolean, int, ix9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j(int i, long j, Runnable runnable) {
        boolean z;
        int i2;
        TLObject f2 = cq7.w1(i).f2(j);
        boolean z2 = f2 instanceof TLRPC.User;
        if ((f2 instanceof TLRPC.Chat) && fh2.V((TLRPC.Chat) f2)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            i2 = 2131742992;
        } else if (z) {
            i2 = 2131743006;
        } else {
            i2 = 2131742999;
        }
        n(f2, uo6.M0(i2, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(2131296439, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, eff.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, d7c.z8, d7c.y8, runnable);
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
        int i = d7c.c6;
        z6c z6cVar = this.d;
        k3a W = d7c.W(d7c.u0(i, z6cVar), 0, 12);
        b8c M = f8c.M(i);
        frameLayout.setBackground(W);
        f8c.j(frameLayout, W, null, M, z6cVar);
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(17.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.k(tLObject);
        yg0Var.g(tLObject, le0Var);
        frameLayout.addView(yg0Var, eff.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(lvc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView m = k09.m(frameLayout, textView, eff.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        f8c.X(m, d7c.k5, z6cVar);
        m.setTextSize(1, 13.0f);
        m.setText(cn.I2(str, false, cn.M(1.0f), cn.M(0.66f)));
        frameLayout.addView(m, eff.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new s66(this, runnable, (byte) 1));
        r(frameLayout, eff.o(-1, 52));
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
                f = i4 / cn.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(eff.z(-1.0f), eff.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, i, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new r66(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, eff.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 22);
        acVar.setTextSize(1, i);
        f8c.X(acVar, d7c.d5, this.d);
        acVar.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        acVar.setText(s24.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(2131296439, 1);
        acVar.setTypeface(null);
        v28.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, eff.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        r(view, eff.o(-1, -2));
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
        this.J0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                bo textView = ((c8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ss5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void v() {
        e4b e4bVar;
        if (this.J0) {
            this.J0 = false;
        } else if (this.I0 && (e4bVar = this.G0) != null) {
            e4bVar.a(true);
        } else {
            w66 w66Var = this.m;
            if (w66Var != null) {
                w66Var.dismiss();
                return;
            }
            Runnable runnable = this.p;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void w(ViewGroup viewGroup) {
        boolean z;
        z66 z66Var = this.E;
        if (z66Var == null) {
            return;
        }
        this.E = null;
        if (this.B && this.S) {
            z = true;
        } else {
            z = false;
        }
        z66Var.a = z;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z66Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new lh4(z66Var, (byte) 27));
        this.F0.addListener(new k8(this, z66Var, viewGroup, (byte) 8));
        if (z66Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(k93.g);
        } else {
            boolean z2 = this.S;
            if (z2 && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(k93.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z2) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(k93.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        w66 w66Var;
        View contentView;
        if (this.y && this.S && (w66Var = this.m) != null && (contentView = w66Var.getContentView()) != null) {
            float f2 = 0.0f;
            float j = yw2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
            contentView.setPivotX(0.0f);
            if (this.A) {
                f2 = contentView.getHeight();
            }
            contentView.setPivotY(f2);
            contentView.setAlpha(j);
            float V1 = cn.V1(0.94f, 1.0f, j);
            contentView.setScaleX(V1);
            contentView.setScaleY(V1);
        }
    }

    public final View z(int i) {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null || this.H != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
                return actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
            }
            for (int i2 = 0; i2 < this.H.getChildCount() - 1; i2++) {
                if (i2 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(i);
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

    public d76(ViewGroup viewGroup, z6c z6cVar, View view, boolean z, boolean z2, boolean z3) {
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
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = z6cVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) cn.B(d7c.u0(d7c.X5, z6cVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public d76(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, z6c z6cVar) {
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
        this.M0 = new int[2];
        this.O0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = z6cVar;
    }
}
