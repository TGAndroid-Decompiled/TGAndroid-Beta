package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public class t7 extends FrameLayout {
    public e5b A0;
    public c5b B0;
    public AnimatorSet C0;
    public ArrayList D0;
    public HashMap E0;
    public int H;
    public final TextView I;
    public m7 J;
    public boolean K;
    public p7 L;
    public Rect M;
    public int[] N;
    public View O;
    public gwc P;
    public int Q;
    public int R;
    public int S;
    public o7 T;
    public q7 U;
    public boolean V;
    public boolean W;
    public FrameLayout a;
    public boolean a0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout b;
    public boolean b0;
    public final s6 c;
    public boolean c0;
    public o8 d;
    public f7 d0;
    public n7 e;
    public int e0;
    public LinearLayout f;
    public int f0;
    public boolean g0;
    public TextView h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final ArrayList k0;
    public int l0;
    public final rp m0;
    public CharSequence n;
    public float n0;
    public float o0;
    public t7 p0;
    public final h8c q0;
    public CharSequence r;
    public int r0;
    public e7 s;
    public View.OnClickListener s0;
    public boolean t0;
    public boolean u0;
    public PorterDuffColorFilter v0;
    public AnimatorSet w;
    public int w0;
    public View x;
    public ko0 x0;
    public final yj9 y;
    public no0 y0;
    public cyc z0;

    public t7(Context context, s6 s6Var, int i, int i2, boolean z, h8c h8cVar) {
        super(context);
        int i3;
        this.V = true;
        this.c0 = true;
        this.h0 = true;
        this.j0 = true;
        this.k0 = new ArrayList();
        this.l0 = -1;
        this.m0 = new rp((int[]) null);
        this.q0 = h8cVar;
        if (i != 0) {
            if (z) {
                i3 = 5;
            } else {
                i3 = 1;
            }
            setBackgroundDrawable(l8c.d0(i, i3, -1));
        }
        this.c = s6Var;
        if (z) {
            TextView textView = new TextView(context);
            this.I = textView;
            textView.setTextSize(1, 15.0f);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            textView.setImportantForAccessibility(2);
            if (i2 != 0) {
                textView.setTextColor(i2);
            }
            addView(textView, mgf.c(-1.0f, -2));
            return;
        }
        ?? imageView = new ImageView(context);
        this.y = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, mgf.c(-1.0f, -1));
        if (i2 != 0) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
    }

    public static c8 c(boolean z, boolean z2, ViewGroup viewGroup, int i, CharSequence charSequence, boolean z3, h8c h8cVar) {
        c8 c8Var = new c8(z3 ? 1 : 0, h8cVar, viewGroup.getContext(), z, z2);
        c8Var.k(charSequence, i, null);
        c8Var.setMinimumWidth(cn.M(196.0f));
        viewGroup.addView(c8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        c8Var.setLayoutParams(layoutParams);
        return c8Var;
    }

    private e5b getShownSubMenuOverlay() {
        e5b e5bVar;
        e5b e5bVar2 = this.A0;
        if (e5bVar2 != null && e5bVar2.d(this.B0)) {
            return this.A0;
        }
        zf7 subMenuOverlayHost = getSubMenuOverlayHost();
        if (subMenuOverlayHost != null) {
            e5bVar = subMenuOverlayHost.getOpenMenuOverlay();
        } else {
            e5bVar = null;
        }
        if (e5bVar == null || !e5bVar.d(this)) {
            return null;
        }
        return e5bVar;
    }

    public final r7 A(int i, int i2, String str) {
        r7 r7Var = new r7(0);
        r7Var.b = i;
        r7Var.c = i2;
        r7Var.d = null;
        r7Var.e = str;
        r7Var.f = true;
        H(r7Var);
        return r7Var;
    }

    public final void B(vj9 vj9Var, String str) {
        r7 r7Var = new r7(0);
        r7Var.b = (byte) 29;
        r7Var.c = 0;
        r7Var.d = vj9Var;
        r7Var.e = str;
        r7Var.f = true;
        H(r7Var);
    }

    public final r7 C(yr1 yr1Var) {
        r7 r7Var = new r7(2);
        r7Var.c = 2131232271;
        r7Var.d = null;
        r7Var.e = null;
        r7Var.g = null;
        r7Var.h = yr1Var;
        H(r7Var);
        return r7Var;
    }

    public final r7 D() {
        r7 r7Var = new r7(3);
        r7Var.e = "";
        r7Var.i = (byte) 13;
        H(r7Var);
        return r7Var;
    }

    public final void E() {
        Integer num;
        boolean z;
        ArrayList arrayList = this.k0;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = new ArrayList(arrayList);
        m7 m7Var = this.J;
        if (m7Var != null && m7Var.getTag() != null) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new j7((byte) 0).setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) m93.g);
            transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 0));
            TransitionManager.beginDelayedTransition(this.f, transitionSet);
        }
        if (this.f != null) {
            int i = 0;
            while (i < this.f.getChildCount()) {
                if (!arrayList2.remove(((s7) this.f.getChildAt(i)).getFilter())) {
                    this.f.removeViewAt(i);
                    i--;
                }
                i++;
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            nq4 nq4Var = (nq4) arrayList2.get(i2);
            nq4Var.getClass();
            s7 s7Var = new s7(getContext(), this.q0);
            s7Var.setData(nq4Var);
            s7Var.setOnClickListener(new s(this, s7Var, (byte) 4));
            this.f.addView(s7Var, mgf.t(-2, -1, 0, 0, 0, 6, 0));
        }
        if (this.f != null) {
            for (int i3 = 0; i3 < this.f.getChildCount(); i3++) {
                s7 s7Var2 = (s7) this.f.getChildAt(i3);
                if (i3 == this.l0) {
                    z = true;
                } else {
                    z = false;
                }
                s7Var2.setExpanded(z);
            }
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            if (!isEmpty) {
                num = 1;
            } else {
                num = null;
            }
            linearLayout.setTag(num);
        }
        float x = this.e.getX();
        if (this.J.getTag() != null) {
            this.e.getViewTreeObserver().addOnPreDrawListener(new l7(this, x));
        }
        k();
    }

    public void F() {
        p7 p7Var = this.L;
        if (p7Var != null) {
            p7Var.k(this.e);
        }
    }

    public void G(boolean z) {
        s6 s6Var;
        l();
        m7 m7Var = this.J;
        if (m7Var != null && m7Var.getVisibility() != 0 && (s6Var = this.c) != null) {
            s6Var.b.G(T(z));
        }
    }

    public final r7 H(r7 r7Var) {
        ArrayList arrayList = this.D0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.D0 = arrayList;
        }
        arrayList.add(r7Var);
        HashMap hashMap = this.E0;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.E0 = hashMap;
        }
        hashMap.put(Integer.valueOf(r7Var.b), r7Var);
        return r7Var;
    }

    public final void I(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundColor() != i) {
            this.b.setBackgroundColor(i);
            o8 o8Var = this.d;
            if (o8Var != null && o8Var.isShowing()) {
                this.b.invalidate();
            }
        }
    }

    public final void J(nq4 nq4Var) {
        if (!nq4Var.h) {
            return;
        }
        ArrayList arrayList = this.k0;
        arrayList.remove(nq4Var);
        int i = this.l0;
        if (i < 0 || i > arrayList.size() - 1) {
            this.l0 = arrayList.size() - 1;
        }
        E();
        this.e.m();
    }

    public t7 K(p7 p7Var) {
        this.L = p7Var;
        return this;
    }

    public final void L(ko0 ko0Var, no0 no0Var) {
        this.x0 = ko0Var;
        this.y0 = no0Var;
        View view = this.b;
        if (view != null && ko0Var != null) {
            io0 c = ko0Var.c(view, null, true);
            c.q(no0Var);
            c.s(cn.M(12.0f));
            c.r(cn.M(8.0f));
            view.setBackground(c);
        }
    }

    public t7 M() {
        return N();
    }

    public t7 N() {
        if (this.c == null) {
            return this;
        }
        this.K = true;
        return this;
    }

    public final void O(int i, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            z8c z8cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
            int childCount = z8cVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = z8cVar.getChildAt(i2);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setTextColor(i);
                } else if (childAt instanceof c8) {
                    if (z) {
                        ((c8) childAt).setIconColor(i);
                    } else {
                        ((c8) childAt).setTextColor(i);
                    }
                }
            }
        }
    }

    public void P(CharSequence charSequence, boolean z) {
        this.r = charSequence;
        if (this.h != null) {
            this.h0 = z;
            this.e.setText(charSequence);
            if (!TextUtils.isEmpty(charSequence)) {
                this.e.setSelection(charSequence.length());
            }
        }
    }

    public final void Q(int i, boolean z) {
        if (z) {
            S(i);
        } else {
            u(i);
        }
    }

    public final void R(int i) {
        S(i);
    }

    public final void S(int i) {
        r7 r7Var;
        View findViewWithTag;
        HashMap hashMap = this.E0;
        if (hashMap == null) {
            r7Var = null;
        } else {
            r7Var = (r7) hashMap.get(Integer.valueOf(i));
        }
        if (r7Var != null) {
            r7Var.e(0);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(Integer.valueOf(i))) != null && findViewWithTag.getVisibility() != 0) {
            findViewWithTag.setAlpha(0.0f);
            j19.u(findViewWithTag.animate().alpha(1.0f), m93.f, 150L);
            findViewWithTag.setVisibility(0);
        }
    }

    public boolean T(boolean z) {
        s6 s6Var;
        AnimatorSet animatorSet;
        yj9 iconView;
        Animator e;
        l();
        p7 p7Var = this.L;
        if (this.J == null || (p7Var != null && !p7Var.c())) {
            return false;
        }
        p7 p7Var2 = this.L;
        if (p7Var2 != null && (e = p7Var2.e()) != null) {
            e.start();
            return true;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            s6Var = this.c;
            if (i >= s6Var.getChildCount()) {
                break;
            }
            View childAt = s6Var.getChildAt(i);
            if ((childAt instanceof t7) && (iconView = ((t7) childAt).getIconView()) != null) {
                arrayList.add(iconView);
            }
            i++;
        }
        Object tag = this.J.getTag();
        m7 m7Var = this.J;
        Property property = View.ALPHA;
        if (tag != null) {
            m7Var.setTag(null);
            AnimatorSet animatorSet2 = this.C0;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
                this.C0.cancel();
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.C0 = animatorSet3;
            m7 m7Var2 = this.J;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(m7Var2, property, m7Var2.getAlpha(), 0.0f));
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((View) arrayList.get(i2)).setAlpha(0.0f);
                this.C0.playTogether(ObjectAnimator.ofFloat((View) arrayList.get(i2), property, ((View) arrayList.get(i2)).getAlpha(), 1.0f));
            }
            this.C0.setDuration(150L);
            this.C0.addListener(new i7(this, arrayList, (byte) 0));
            this.C0.start();
            this.e.clearFocus();
            setVisibility(0);
            ArrayList arrayList2 = this.k0;
            if (!arrayList2.isEmpty() && this.L != null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((nq4) arrayList2.get(i3)).h) {
                        this.L.j((nq4) arrayList2.get(i3));
                    }
                }
            }
            p7 p7Var3 = this.L;
            if (p7Var3 != null) {
                p7Var3.h();
            }
            if (z) {
                cn.x1(this.e);
            }
            s6Var.requestLayout();
            requestLayout();
            return false;
        }
        m7Var.setVisibility(0);
        this.J.setAlpha(0.0f);
        AnimatorSet animatorSet4 = this.C0;
        if (animatorSet4 != null) {
            animatorSet4.removeAllListeners();
            this.C0.cancel();
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.C0 = animatorSet5;
        m7 m7Var3 = this.J;
        animatorSet5.playTogether(ObjectAnimator.ofFloat(m7Var3, property, m7Var3.getAlpha(), 1.0f));
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            animatorSet = this.C0;
            if (i4 >= size) {
                break;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat((View) arrayList.get(i4), property, ((View) arrayList.get(i4)).getAlpha(), 0.0f));
            i4++;
        }
        animatorSet.setDuration(150L);
        this.C0.addListener(new i7(this, arrayList, (byte) 1));
        this.C0.start();
        setVisibility(8);
        n();
        this.e.setText("");
        this.e.requestFocus();
        if (z) {
            cn.I3(this.e);
        }
        this.J.setTag(1);
        p7 p7Var4 = this.L;
        if (p7Var4 != null) {
            p7Var4.i();
        }
        return true;
    }

    public final void U(View view, t7 t7Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        View childAt;
        long j;
        a aVar;
        e5b e5bVar;
        o8 o8Var;
        FrameLayout frameLayout = null;
        if (view == null) {
            zf7 subMenuOverlayHost = getSubMenuOverlayHost();
            if (subMenuOverlayHost != null) {
                e5bVar = getSubMenuOverlay();
            } else {
                e5bVar = null;
            }
            if (e5bVar != null && ((o8Var = this.d) == null || !o8Var.isShowing())) {
                z();
                if (t() && j()) {
                    if (e5bVar.d(this) && e5bVar.L) {
                        e5bVar.a(true);
                        return;
                    }
                    this.a0 = false;
                    q7 q7Var = this.U;
                    if (q7Var != null) {
                        q7Var.t();
                    }
                    e5bVar.f(subMenuOverlayHost, this, getPopupLayout());
                    return;
                }
                return;
            }
        }
        o8 o8Var2 = this.d;
        if (o8Var2 == null || !o8Var2.isShowing()) {
            z();
        }
        if (this.b != null) {
            s6 s6Var = this.c;
            if (s6Var == null || !s6Var.c || (aVar = s6Var.b) == null || aVar.D()) {
                gwc gwcVar = this.P;
                if (gwcVar != null) {
                    cn.r(gwcVar);
                    this.P = null;
                }
                o8 o8Var3 = this.d;
                if (o8Var3 != null && o8Var3.isShowing()) {
                    this.d.d(true);
                    return;
                }
                this.p0 = t7Var;
                q7 q7Var2 = this.U;
                if (q7Var2 != null) {
                    q7Var2.t();
                }
                if (this.b.getParent() != null) {
                    ((ViewGroup) this.b.getParent()).removeView(this.b);
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.b;
                if (view != null) {
                    ?? h7Var = new h7(this, getContext(), view);
                    h7Var.setOrientation(1);
                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                    frameLayout2.setAlpha(0.0f);
                    ViewPropertyAnimator duration = frameLayout2.animate().alpha(1.0f).setDuration(100L);
                    if (this.b.w) {
                        j = 165;
                    } else {
                        j = 0;
                    }
                    duration.setStartDelay(j).start();
                    if (view.getParent() instanceof ViewGroup) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    if ((view instanceof c8) || (view instanceof LinearLayout)) {
                        ko0 ko0Var = this.x0;
                        if (ko0Var != null) {
                            io0 c = ko0Var.c(this.b, null, true);
                            c.q(this.y0);
                            j19.s(c, cn.M(12.0f), 8.0f);
                            c.V.e = true;
                            frameLayout2.setBackground(c);
                        } else {
                            Drawable mutate = getContext().getDrawable(2131232596).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(this.b.getBackgroundColor(), PorterDuff.Mode.MULTIPLY));
                            frameLayout2.setBackground(mutate);
                        }
                    }
                    frameLayout2.addView(view, mgf.c(-2.0f, -1));
                    h7Var.addView(frameLayout2, mgf.o(-1, -2));
                    h7Var.addView(this.b, mgf.t(-2, -2, 0, 0, -10, 0, 0));
                    this.b.setTopView(frameLayout2);
                    frameLayout = frameLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout = h7Var;
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setTopView(null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                }
                if (this.x0 != null) {
                    g76.X(this.b, l8c.q1(0.06f, l8c.u0(l8c.y8, this.q0)));
                }
                o8 o8Var4 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                this.d = o8Var4;
                if (this.c0) {
                    o8Var4.setAnimationStyle(0);
                } else {
                    o8Var4.setAnimationStyle(2131755191);
                }
                boolean z2 = this.c0;
                if (!z2) {
                    this.d.b = z2;
                }
                this.d.setOutsideTouchable(true);
                this.d.setClippingEnabled(true);
                if (this.b0) {
                    this.d.g();
                }
                this.d.setInputMethodMode(2);
                this.d.setSoftInputMode(0);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setFocusableInTouchMode(true);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setOnKeyListener(new y6(this, (byte) 0));
                this.d.setOnDismissListener(new z6(this, (byte) 0));
                Point point = cn.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(j19.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                if (frameLayout != null && frameLayout.getLayoutParams() != null && this.b.getSwipeBack() != null && (childAt = this.b.getSwipeBack().getChildAt(0)) != null && childAt.getMeasuredWidth() > 0) {
                    frameLayout.getLayoutParams().width = cn.M(16.0f) + childAt.getMeasuredWidth();
                }
                this.a0 = false;
                this.d.setFocusable(true);
                if (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                W(true, z);
                this.b.f();
                if (this.b.getSwipeBack() != null) {
                    this.b.getSwipeBack().b(false);
                }
                this.d.h();
                float f = this.n0;
                if (f > 0.0f) {
                    this.d.c(f);
                }
            }
        }
    }

    public final void V() {
        if (this.f != null) {
            for (int i = 0; i < this.f.getChildCount(); i++) {
                if (this.f.getChildAt(i) instanceof s7) {
                    ((s7) this.f.getChildAt(i)).updateColors();
                }
            }
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        h8c h8cVar = this.q0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            for (int i2 = 0; i2 < this.b.getItemsCount(); i2++) {
                if (this.b.P.getChildAt(i2) instanceof c8) {
                    ((c8) this.b.P.getChildAt(i2)).setSelectorColor(l8c.u0(l8c.C5, h8cVar));
                }
            }
        }
        n7 n7Var = this.e;
        if (n7Var != null) {
            int i3 = l8c.w8;
            n9c.l(n7Var, 30, i3, h8cVar);
            n9c.D(this.e, l8c.x8, h8cVar);
            n9c.X(this.e, i3, h8cVar);
            n9c.C(this.e, l8c.fg, h8cVar);
            n9c.y(this.e, l8c.gg, h8cVar);
        }
    }

    public final void W(boolean z, boolean z2) {
        float f;
        int i;
        int i2;
        ScrollView scrollView;
        s6 s6Var = this.c;
        if (s6Var != null) {
            i2 = s6Var.getTop() + (-s6Var.b.getMeasuredHeight());
            i = s6Var.getPaddingTop();
        } else {
            float scaleY = getScaleY();
            float measuredHeight = getMeasuredHeight() * scaleY;
            if (this.Q != 2) {
                f = getTranslationY();
            } else {
                f = 0.0f;
            }
            i = -((int) (measuredHeight - (f / scaleY)));
            i2 = this.e0;
        }
        int i3 = i + i2 + this.R;
        if (z && (scrollView = this.b.O) != null) {
            scrollView.scrollTo(0, 0);
        }
        t7 t7Var = this.p0;
        if (t7Var == null) {
            t7Var = this;
        }
        if (s6Var != null) {
            a aVar = s6Var.b;
            if (this.Q == 0) {
                if (z) {
                    this.d.showAsDropDown(aVar, ((t7Var.getMeasuredWidth() + (s6Var.getLeft() + t7Var.getLeft())) - this.d.getContentView().getMeasuredWidth()) + ((int) getTranslationX()) + this.S, i3);
                }
                if (z2) {
                    this.d.update(aVar, ((t7Var.getMeasuredWidth() + (s6Var.getLeft() + t7Var.getLeft())) - this.d.getContentView().getMeasuredWidth()) + ((int) getTranslationX()) + this.S, i3, -1, -1);
                    return;
                }
                return;
            }
            if (z) {
                boolean z3 = this.i0;
                o8 o8Var = this.d;
                if (z3) {
                    o8Var.showAtLocation(aVar, 51, (getLeft() - cn.M(8.0f)) + ((int) getTranslationX()) + this.S, i3);
                } else {
                    o8Var.showAsDropDown(aVar, (getLeft() - cn.M(8.0f)) + ((int) getTranslationX()) + this.S, i3);
                }
            }
            if (z2) {
                this.d.update(aVar, (getLeft() - cn.M(8.0f)) + ((int) getTranslationX()) + this.S, i3, -1, -1);
                return;
            }
            return;
        }
        int i4 = this.Q;
        if (i4 == 0) {
            if (getParent() != null) {
                View view = (View) getParent();
                if (z) {
                    this.d.showAsDropDown(view, ((getMeasuredWidth() + getLeft()) - this.d.getContentView().getMeasuredWidth()) + this.f0 + this.S, i3);
                }
                if (z2) {
                    this.d.update(view, ((getMeasuredWidth() + getLeft()) - this.d.getContentView().getMeasuredWidth()) + this.f0 + this.S, i3, -1, -1);
                }
            }
        } else if (i4 == 1) {
            if (z) {
                this.d.showAsDropDown(this, (-cn.M(8.0f)) + this.f0 + this.S, i3);
            }
            if (z2) {
                this.d.update(this, (-cn.M(8.0f)) + this.f0 + this.S, i3, -1, -1);
            }
        } else {
            if (z) {
                this.d.showAsDropDown(this, (getMeasuredWidth() - this.d.getContentView().getMeasuredWidth()) + this.f0 + this.S, i3);
            }
            if (z2) {
                this.d.update(this, (getMeasuredWidth() - this.d.getContentView().getMeasuredWidth()) + this.f0 + this.S, i3, -1, -1);
            }
        }
    }

    public final l8 a(int i) {
        q();
        Context context = getContext();
        l8 l8Var = new l8(l8c.B8, this.q0, context);
        if (i != -1) {
            l8Var.setTag(Integer.valueOf(i));
        }
        l8Var.setTag(2131296439, 1);
        this.b.a(l8Var, mgf.o(-1, 8));
        return l8Var;
    }

    public final TextView b(int i) {
        q();
        TextView textView = new TextView(getContext());
        textView.setBackgroundColor(i);
        textView.setMinimumWidth(cn.M(196.0f));
        this.b.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = 1;
        int M = cn.M(3.0f);
        layoutParams.bottomMargin = M;
        layoutParams.topMargin = M;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final c8 d(int i, int i2, Drawable drawable, String str, boolean z, boolean z2, h8c h8cVar) {
        q();
        c8 c8Var = new c8(z2 ? 1 : 0, h8cVar, getContext(), false, false);
        c8Var.k(str, i2, drawable);
        c8Var.setMinimumWidth(cn.M(196.0f));
        c8Var.setTag(Integer.valueOf(i));
        this.b.addView(c8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        c8Var.setLayoutParams(layoutParams);
        c8Var.setOnClickListener(new x6((byte) 0, this, z));
        return c8Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.t0) {
            getBackground().draw(canvas);
        }
        super.draw(canvas);
    }

    public final c8 e(int i, int i2, String str) {
        return d(i, i2, null, str, true, false, this.q0);
    }

    public final c8 f(Drawable drawable, String str, int i, boolean z, int i2) {
        return d(i, i2, drawable, str, z, false, this.q0);
    }

    public final void g(int i, String str) {
        q();
        TextView textView = new TextView(getContext());
        n9c.X(textView, l8c.y8, this.q0);
        textView.setBackgroundDrawable(l8c.L0(false));
        if (!xo6.a0) {
            textView.setGravity(16);
        } else {
            textView.setGravity(21);
        }
        textView.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        textView.setTextSize(1, 16.0f);
        textView.setMinWidth(cn.M(196.0f));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        this.b.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new u6(this, (byte) 2));
    }

    public View getContentView() {
        yj9 yj9Var = this.y;
        if (yj9Var != null) {
            return yj9Var;
        }
        return this.I;
    }

    public yj9 getIconView() {
        return this.y;
    }

    public View.OnClickListener getOnClickListener() {
        return this.s0;
    }

    public ActionBarPopupWindow$ActionBarPopupWindowLayout getPopupLayout() {
        if (this.b == null) {
            q();
        }
        return this.b;
    }

    public ImageView getSearchClearButton() {
        return this.s;
    }

    public FrameLayout getSearchContainer() {
        return this.J;
    }

    public EditTextBoldCursor getSearchField() {
        l();
        return this.e;
    }

    public e5b getSubMenuOverlay() {
        cyc cycVar = this.z0;
        if (cycVar != null) {
            return (e5b) cycVar.run();
        }
        return null;
    }

    public zf7 getSubMenuOverlayHost() {
        s6 s6Var;
        if (this.z0 != null && (s6Var = this.c) != null) {
            return s6Var.b;
        }
        return null;
    }

    public TextView getTextView() {
        return this.I;
    }

    public int getVisibleSubItemsCount() {
        int i = 0;
        for (int i2 = 0; i2 < this.b.getItemsCount(); i2++) {
            View childAt = this.b.P.getChildAt(i2);
            if (childAt != null && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    public final void h(l5 l5Var, int i) {
        q();
        l5Var.setLayoutParams(new LinearLayout.LayoutParams(-2, i));
        this.b.addView(l5Var);
        l5Var.setTag(8);
        l5Var.setOnClickListener(new u6(this, (byte) 1));
        l5Var.setBackgroundDrawable(l8c.L0(false));
    }

    public final c8 i(int i, rdc rdcVar, String str, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        q();
        c8 c8Var = new c8(0, this.q0, getContext(), false, false);
        c8Var.k(str, i, rdcVar);
        c8Var.setMinimumWidth(cn.M(196.0f));
        c8Var.setRightIcon(2131232074);
        this.b.addView(c8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        c8Var.setLayoutParams(layoutParams);
        c8Var.T = new a7(this, this.b.b(actionBarPopupWindow$ActionBarPopupWindowLayout), (byte) 0);
        c8Var.setOnClickListener(new b7(c8Var, (byte) 0));
        this.b.c = true;
        return c8Var;
    }

    public boolean j() {
        a aVar;
        s6 s6Var = this.c;
        if (s6Var != null && s6Var.c && (aVar = s6Var.b) != null && !aVar.D()) {
            return false;
        }
        return true;
    }

    public final void k() {
        p7 p7Var;
        TextView textView;
        p7 p7Var2;
        if (this.s != null) {
            boolean s = s();
            Property property = View.ROTATION;
            Property property2 = View.SCALE_Y;
            Property property3 = View.SCALE_X;
            Property property4 = View.ALPHA;
            if (!s && TextUtils.isEmpty(this.e.getText()) && (((p7Var = this.L) == null || !p7Var.d()) && ((textView = this.h) == null || textView.getVisibility() != 0 || ((p7Var2 = this.L) != null && !p7Var2.m())))) {
                if (this.s.getTag() != null) {
                    this.s.setTag(null);
                    AnimatorSet animatorSet = this.w;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    if (this.h0) {
                        AnimatorSet duration = new AnimatorSet().setDuration(180L);
                        duration.setInterpolator(new DecelerateInterpolator());
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final t7 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                t7 t7Var = this.b;
                                switch (b) {
                                    case 0:
                                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        View view = t7Var.x;
                                        if (view != null) {
                                            view.setTranslationX(cn.M(32.0f) * floatValue);
                                            return;
                                        }
                                        return;
                                    default:
                                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        View view2 = t7Var.x;
                                        if (view2 != null) {
                                            view2.setTranslationX(cn.M(32.0f) * floatValue2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        duration.playTogether(ObjectAnimator.ofFloat(this.s, property4, 0.0f), ObjectAnimator.ofFloat(this.s, property3, 0.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f), ObjectAnimator.ofFloat(this.s, property, 45.0f), ofFloat);
                        duration.addListener(new g7(this, (byte) 0));
                        duration.start();
                        this.w = duration;
                        return;
                    }
                    this.s.setAlpha(0.0f);
                    this.s.setRotation(45.0f);
                    this.s.setScaleX(0.0f);
                    this.s.setScaleY(0.0f);
                    this.s.setVisibility(4);
                    this.h0 = true;
                }
            } else if (this.s.getTag() == null) {
                this.s.setTag(1);
                AnimatorSet animatorSet2 = this.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                this.s.setVisibility(0);
                if (this.h0) {
                    AnimatorSet duration2 = new AnimatorSet().setDuration(180L);
                    duration2.setInterpolator(new DecelerateInterpolator());
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final t7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            t7 t7Var = this.b;
                            switch (b) {
                                case 0:
                                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    View view = t7Var.x;
                                    if (view != null) {
                                        view.setTranslationX(cn.M(32.0f) * floatValue);
                                        return;
                                    }
                                    return;
                                default:
                                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    View view2 = t7Var.x;
                                    if (view2 != null) {
                                        view2.setTranslationX(cn.M(32.0f) * floatValue2);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    duration2.playTogether(ObjectAnimator.ofFloat(this.s, property4, 1.0f), ObjectAnimator.ofFloat(this.s, property3, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property, 0.0f), ofFloat2);
                    duration2.addListener(new g7(this, (byte) 1));
                    duration2.start();
                    this.w = duration2;
                    return;
                }
                this.s.setAlpha(1.0f);
                this.s.setRotation(0.0f);
                this.s.setScaleX(1.0f);
                this.s.setScaleY(1.0f);
                View view = this.x;
                if (view != null) {
                    view.setTranslationX(0.0f);
                }
                this.h0 = true;
            }
        }
    }

    public final void l() {
        boolean z;
        int i;
        if (this.J == null && this.K) {
            m7 m7Var = new m7((byte) 0, getContext(), this);
            this.J = m7Var;
            if (this.r0 != 0) {
                z = true;
            } else {
                z = false;
            }
            m7Var.setClipChildren(z);
            this.a = null;
            m7 m7Var2 = this.J;
            LinearLayout.LayoutParams m = mgf.m(1.0f, 0, -1, this.r0 + 6, 0, 0);
            s6 s6Var = this.c;
            s6Var.addView(m7Var2, 0, m);
            this.J.setVisibility(8);
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setTextSize(1, 18.0f);
            TextView textView2 = this.h;
            int i2 = l8c.w8;
            h8c h8cVar = this.q0;
            n9c.X(textView2, i2, h8cVar);
            this.h.setSingleLine(true);
            this.h.setEllipsize(TextUtils.TruncateAt.END);
            this.h.setVisibility(8);
            TextView textView3 = this.h;
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView3.setGravity(i);
            n7 n7Var = new n7((byte) 0, getContext(), this);
            this.e = n7Var;
            n7Var.setScrollContainer(false);
            this.e.setCursorWidth(1.5f);
            n9c.v(this.e, i2, h8cVar);
            this.e.setTextSize(1, 18.0f);
            n9c.D(this.e, l8c.x8, h8cVar);
            n9c.X(this.e, i2, h8cVar);
            this.e.setSingleLine(true);
            this.e.setBackgroundResource(0);
            this.e.setPadding(0, 0, 0, 0);
            this.e.setInputType(this.e.getInputType() | 524288);
            this.e.setOnEditorActionListener(new t6(this, (byte) 0));
            this.e.addTextChangedListener(new d7(this, (byte) 0));
            this.e.setImeOptions(234881027);
            this.e.setTextIsSelectable(false);
            n9c.C(this.e, l8c.fg, h8cVar);
            n9c.y(this.e, l8c.gg, h8cVar);
            CharSequence charSequence = this.n;
            if (charSequence != null) {
                this.e.setHint(charSequence);
                setContentDescription(this.n);
            }
            CharSequence charSequence2 = this.r;
            if (charSequence2 != null) {
                this.e.setText(charSequence2);
            }
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.f.setVisibility(0);
            boolean z2 = xo6.a0;
            m7 m7Var3 = this.J;
            if (!z2) {
                m7Var3.addView(this.h, mgf.d(-2, 36.0f, 19, 0.0f, 5.5f, 0.0f, 0.0f));
                this.J.addView(this.e, mgf.d(-1, 36.0f, 16, 6.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.f, mgf.d(-2, 32.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
            } else {
                m7Var3.addView(this.f, mgf.d(-2, 32.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.e, mgf.d(-1, 36.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.h, mgf.d(-2, 36.0f, 21, 0.0f, 5.5f, 48.0f, 0.0f));
            }
            this.f.setClipChildren(false);
            e7 e7Var = new e7((byte) 0, getContext(), this);
            this.s = e7Var;
            f7 f7Var = new f7(this, (byte) 0);
            this.d0 = f7Var;
            e7Var.setImageDrawable(f7Var);
            this.s.setBackground(l8c.d0(s6Var.b.u0, 1, -1));
            this.s.setScaleType(ImageView.ScaleType.CENTER);
            this.s.setAlpha(0.0f);
            this.s.setRotation(45.0f);
            this.s.setScaleX(0.0f);
            this.s.setScaleY(0.0f);
            this.s.setOnClickListener(new u6(this, (byte) 0));
            this.s.setContentDescription(xo6.M0(2131752022, null));
            this.J.addView(this.s, mgf.e(48, -1, 21));
        }
    }

    public final void m() {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < this.b.getItemsCount()) {
                if (this.b.P.getChildAt(i2).getVisibility() == 0) {
                    break;
                }
                i2++;
            } else {
                i = 8;
                break;
            }
        }
        if (i != getVisibility()) {
            setVisibility(i);
        }
    }

    public final void n() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k0;
            if (i < arrayList.size()) {
                if (((nq4) arrayList.get(i)).h) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                E();
                return;
            }
        }
    }

    public void o() {
        this.r = null;
        n7 n7Var = this.e;
        if (n7Var == null) {
            return;
        }
        n7Var.setText("");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.y != null) {
            accessibilityNodeInfo.setClassName("android.widget.ImageButton");
            return;
        }
        TextView textView = this.I;
        if (textView != null) {
            accessibilityNodeInfo.setClassName("android.widget.Button");
            if (TextUtils.isEmpty(accessibilityNodeInfo.getText())) {
                accessibilityNodeInfo.setText(textView.getText());
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        o8 o8Var = this.d;
        if (o8Var != null && o8Var.isShowing()) {
            W(false, true);
        }
        p7 p7Var = this.L;
        if (p7Var != null) {
            p7Var.g();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        gwc gwcVar;
        gwc gwcVar2;
        long j;
        e5b shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null && shownSubMenuOverlay.L) {
            z = true;
        } else {
            z = false;
        }
        if (getSubMenuOverlayHost() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        o8 o8Var = this.d;
        if (o8Var != null && o8Var.isShowing()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.u0 = false;
            if ((this.g0 || z2) && t() && !z3 && !z) {
                gwc gwcVar3 = this.P;
                if (gwcVar3 != null) {
                    cn.r(gwcVar3);
                    this.P = null;
                }
                gwc gwcVar4 = new gwc((byte) 2, this, z2);
                this.P = gwcVar4;
                if (z2) {
                    j = ViewConfiguration.getLongPressTimeout();
                } else {
                    j = 200;
                }
                cn.h3(gwcVar4, j);
            }
        } else if (motionEvent.getActionMasked() == 2) {
            if (this.P != null) {
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                float f = -scaledTouchSlop;
                if ((motionEvent.getX() < f || motionEvent.getY() < f || motionEvent.getX() >= getWidth() + scaledTouchSlop || motionEvent.getY() >= getHeight() + scaledTouchSlop) && (gwcVar2 = this.P) != null) {
                    cn.r(gwcVar2);
                    this.P = null;
                }
            }
            if (this.j0 && !z2 && t() && !z3) {
                if (motionEvent.getY() > getHeight()) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    U(null, null);
                    this.u0 = true;
                    return true;
                }
            } else if ((this.j0 || this.u0) && (z3 || z)) {
                getLocationOnScreen(this.N);
                float x = motionEvent.getX() + this.N[0];
                float y = motionEvent.getY() + this.N[1];
                this.O = null;
                for (int i = 0; i < this.b.getItemsCount(); i++) {
                    View childAt = this.b.P.getChildAt(i);
                    Object tag = childAt.getTag();
                    if (tag instanceof Integer) {
                        if (((Integer) tag).intValue() >= 100) {
                        }
                        ((View) childAt.getParent()).getLocationOnScreen(this.N);
                        int[] iArr = this.N;
                        float f2 = x - iArr[0];
                        float f3 = y - iArr[1];
                        childAt.getHitRect(this.M);
                        if (childAt.getVisibility() != 0 && this.M.contains((int) f2, (int) f3)) {
                            childAt.setPressed(true);
                            childAt.setSelected(true);
                            childAt.drawableHotspotChanged(f2 - childAt.getLeft(), f3 - childAt.getTop());
                            this.O = childAt;
                        } else {
                            childAt.setPressed(false);
                            childAt.setSelected(false);
                        }
                    } else {
                        if (!childAt.hasOnClickListeners()) {
                        }
                        ((View) childAt.getParent()).getLocationOnScreen(this.N);
                        int[] iArr2 = this.N;
                        float f22 = x - iArr2[0];
                        float f32 = y - iArr2[1];
                        childAt.getHitRect(this.M);
                        if (childAt.getVisibility() != 0) {
                        }
                        childAt.setPressed(false);
                        childAt.setSelected(false);
                    }
                }
            }
        } else if (motionEvent.getActionMasked() == 1 && (z3 || z)) {
            gwc gwcVar5 = this.P;
            if (gwcVar5 != null) {
                cn.r(gwcVar5);
                this.P = null;
            }
            View view = this.O;
            if (view != null) {
                view.setSelected(false);
                this.O.setPressed(false);
                View view2 = this.O;
                Object tag2 = view2.getTag();
                this.O = null;
                if (!(tag2 instanceof Integer)) {
                    view2.performClick();
                } else {
                    s6 s6Var = this.c;
                    if (s6Var != null) {
                        s6Var.n(((Integer) tag2).intValue());
                    } else {
                        o7 o7Var = this.T;
                        if (o7Var != null) {
                            o7Var.h(((Integer) tag2).intValue());
                        }
                    }
                    if (z) {
                        shownSubMenuOverlay.a(true);
                    } else {
                        o8 o8Var2 = this.d;
                        if (o8Var2 != null) {
                            o8Var2.d(this.V);
                        }
                    }
                }
            } else if (this.j0 && !z) {
                this.d.d(true);
            }
            if (this.u0) {
                this.u0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        } else {
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (gwcVar = this.P) != null) {
                cn.r(gwcVar);
                this.P = null;
            }
            View view3 = this.O;
            if (view3 != null) {
                view3.setSelected(false);
                this.O.setPressed(false);
                this.O = null;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p() {
        e5b shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            shownSubMenuOverlay.a(true);
            return;
        }
        o8 o8Var = this.d;
        if (o8Var != null && o8Var.isShowing()) {
            this.d.dismiss();
        }
    }

    public final void q() {
        if (this.b != null) {
            return;
        }
        this.M = new Rect();
        this.N = new int[2];
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 1, this.q0, getContext());
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        ko0 ko0Var = this.x0;
        if (ko0Var != null) {
            io0 c = ko0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, true);
            c.q(this.y0);
            c.s(cn.M(12.0f));
            c.r(cn.M(8.0f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        }
        this.b.setOnTouchListener(new c7(this, (byte) 0));
        this.b.setDispatchKeyEventListener(new l0(this, (byte) 2));
    }

    public final void r() {
        e5b shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            shownSubMenuOverlay.a(true);
            return;
        }
        o8 o8Var = this.d;
        if (o8Var != null) {
            o8Var.d(this.V);
        }
    }

    public final boolean s() {
        ArrayList arrayList = this.k0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((nq4) arrayList.get(i)).h) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setAdditionalXOffset(int i) {
        this.f0 = i;
    }

    public void setAdditionalYOffset(int i) {
        this.e0 = i;
    }

    public void setDelegate(o7 o7Var) {
        this.T = o7Var;
    }

    public void setDimMenu(float f) {
        this.n0 = f;
    }

    public void setFitSubItems(boolean z) {
        this.b.setFitItems(z);
    }

    public void setFixBackground(boolean z) {
        this.t0 = z;
        invalidate();
    }

    public void setForceSmoothKeyboard(boolean z) {
        this.i0 = z;
    }

    public void setIcon(Drawable drawable) {
        yj9 yj9Var = this.y;
        if (yj9Var == null) {
            return;
        }
        if (drawable instanceof vj9) {
            yj9Var.setAnimation((vj9) drawable);
        } else {
            yj9Var.setImageDrawable(drawable);
        }
        this.H = 0;
    }

    public void setIconColor(int i) {
        if (this.v0 == null || this.w0 != i) {
            this.v0 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.w0 = i;
        }
        yj9 yj9Var = this.y;
        if (yj9Var != null) {
            ColorFilter colorFilter = yj9Var.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.v0;
            if (colorFilter != porterDuffColorFilter) {
                yj9Var.setColorFilter(porterDuffColorFilter);
            }
        }
        TextView textView = this.I;
        if (textView != null) {
            textView.setTextColor(i);
        }
        e7 e7Var = this.s;
        if (e7Var != null) {
            ColorFilter colorFilter2 = e7Var.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.v0;
            if (colorFilter2 != porterDuffColorFilter2) {
                this.s.setColorFilter(porterDuffColorFilter2);
            }
        }
    }

    public void setLayoutInScreen(boolean z) {
        this.b0 = z;
    }

    public void setLongClickEnabled(boolean z) {
        this.g0 = z;
    }

    public void setMenuXOffset(int i) {
        this.S = i;
    }

    public void setMenuYOffset(int i) {
        this.R = i;
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.s0 = onClickListener;
        super.setOnClickListener(onClickListener);
    }

    public void setOnMenuDismiss(final kyc kycVar) {
        o8 o8Var = this.d;
        if (o8Var != null) {
            o8Var.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public final void onDismiss() {
                    kyc kycVar2 = kycVar;
                    if (kycVar2 != null) {
                        kycVar2.a(Boolean.valueOf(t7.this.a0));
                    }
                }
            });
        }
    }

    public void setPopupAnimationEnabled(boolean z) {
        o8 o8Var = this.d;
        if (o8Var != null) {
            o8Var.b = z;
        }
        this.c0 = z;
    }

    public void setPopupItemsSelectorColor(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            z8c z8cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
            int childCount = z8cVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = z8cVar.getChildAt(i2);
                if (childAt instanceof c8) {
                    ((c8) childAt).setSelectorColor(i);
                }
            }
        }
    }

    public void setSearchAdditionalButton(View view) {
        this.x = view;
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        if (this.h == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.h;
        if (isEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        this.h.setText(charSequence);
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.n = charSequence;
        if (this.h == null) {
            return;
        }
        this.e.setHint(charSequence);
        setContentDescription(charSequence);
    }

    public void setSearchPaddingStart(int i) {
        boolean z;
        this.r0 = i;
        m7 m7Var = this.J;
        if (m7Var != null) {
            ((ViewGroup.MarginLayoutParams) m7Var.getLayoutParams()).leftMargin = cn.M(i);
            m7 m7Var2 = this.J;
            if (this.r0 != 0) {
                z = true;
            } else {
                z = false;
            }
            m7Var2.setClipChildren(z);
            m7 m7Var3 = this.J;
            m7Var3.setLayoutParams(m7Var3.getLayoutParams());
        }
    }

    public void setShowSearchProgress(boolean z) {
        f7 f7Var = this.d0;
        if (f7Var == null) {
            return;
        }
        if (z) {
            f7Var.e = true;
            f7Var.b = System.currentTimeMillis();
            f7Var.invalidateSelf();
            return;
        }
        f7Var.e = false;
    }

    public void setShowSubmenuByMove(boolean z) {
        this.j0 = z;
    }

    public void setShowedFromBottom(boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(z);
    }

    public void setSubMenuDelegate(q7 q7Var) {
        this.U = q7Var;
    }

    public void setSubMenuOpenSide(int i) {
        this.Q = i;
    }

    public void setSubMenuOverlayProvider(cyc cycVar) {
        this.z0 = cycVar;
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.I;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setTransitionOffset(float f) {
        this.o0 = f;
        setTranslationX(0.0f);
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f + this.o0);
    }

    public void setupPopupRadialSelectors(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.setupRadialSelectors(i);
        }
    }

    public final boolean t() {
        if (this.b == null) {
            ArrayList arrayList = this.D0;
            if (arrayList == null || arrayList.isEmpty()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void u(int i) {
        r7 r7Var;
        View findViewWithTag;
        HashMap hashMap = this.E0;
        if (hashMap == null) {
            r7Var = null;
        } else {
            r7Var = (r7) hashMap.get(Integer.valueOf(i));
        }
        if (r7Var != null) {
            r7Var.e(8);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(Integer.valueOf(i))) != null && findViewWithTag.getVisibility() != 8) {
            findViewWithTag.setVisibility(8);
        }
    }

    public boolean v() {
        return this.K;
    }

    public boolean w() {
        m7 m7Var = this.J;
        if (m7Var != null && m7Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public boolean x() {
        m7 m7Var = this.J;
        if (m7Var != null && m7Var.getTag() != null) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        e5b shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            return shownSubMenuOverlay.L;
        }
        o8 o8Var = this.d;
        if (o8Var != null && o8Var.isShowing()) {
            return true;
        }
        return false;
    }

    public final void z() {
        if (this.D0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.D0.size();
            ArrayList arrayList = this.D0;
            if (i < size) {
                r7 r7Var = (r7) arrayList.get(i);
                r7Var.getClass();
                q();
                View view = r7Var.j;
                if (view != null) {
                    this.b.addView(view);
                } else {
                    byte b = r7Var.a;
                    if (b == 0) {
                        c8 c8Var = new c8(0, this.q0, getContext(), false, false);
                        c8Var.k(r7Var.e, r7Var.c, r7Var.d);
                        c8Var.setMinimumWidth(cn.M(196.0f));
                        c8Var.setTag(Integer.valueOf(r7Var.b));
                        this.b.addView(c8Var);
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
                        if (xo6.a0) {
                            layoutParams.gravity = 5;
                        }
                        layoutParams.width = -1;
                        layoutParams.height = cn.M(48.0f);
                        c8Var.setLayoutParams(layoutParams);
                        c8Var.setOnClickListener(new s(r7Var, this, (byte) 5));
                        Integer num = r7Var.n;
                        if (num != null && r7Var.o != null) {
                            c8Var.d(num.intValue(), r7Var.o.intValue());
                        }
                        r7Var.j = c8Var;
                    } else if (b == 1) {
                        l8 l8Var = new l8(l8c.B8, this.q0, getContext());
                        l8Var.setTag(2131296439, 1);
                        this.b.a(l8Var, mgf.o(-1, 8));
                        r7Var.j = l8Var;
                    } else if (b == 2) {
                        c8 c8Var2 = new c8(0, this.q0, getContext(), false, false);
                        c8Var2.k(r7Var.e, r7Var.c, r7Var.d);
                        c8Var2.setMinimumWidth(cn.M(196.0f));
                        c8Var2.setRightIcon(2131232074);
                        c8Var2.getRightIcon().setVisibility(r7Var.m);
                        this.b.addView(c8Var2);
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) c8Var2.getLayoutParams();
                        if (xo6.a0) {
                            layoutParams2.gravity = 5;
                        }
                        layoutParams2.width = -1;
                        layoutParams2.height = cn.M(48.0f);
                        c8Var2.setLayoutParams(layoutParams2);
                        yr1 yr1Var = r7Var.h;
                        if (yr1Var != null) {
                            r7Var.g = (View) yr1Var.run();
                            r7Var.h = null;
                        }
                        c8Var2.T = new a7(this, this.b.b(r7Var.g), (byte) 1);
                        c8Var2.setOnClickListener(new b7(c8Var2, (byte) 1));
                        this.b.c = true;
                        Integer num2 = r7Var.n;
                        if (num2 != null && r7Var.o != null) {
                            c8Var2.d(num2.intValue(), r7Var.o.intValue());
                        }
                        r7Var.j = c8Var2;
                    } else if (b == 3) {
                        vj6 vj6Var = new vj6(getContext(), null);
                        vj6Var.setTag(2131296439, 1);
                        vj6Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), cn.M(8.0f));
                        vj6Var.setTextSize(1, r7Var.i);
                        n9c.X(vj6Var, l8c.y8, null);
                        vj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                        n9c.G(vj6Var, l8c.D6, null);
                        vj6Var.setText(r7Var.e);
                        vj6Var.setMaxWidth(cn.M(200.0f));
                        this.b.a(vj6Var, mgf.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                        r7Var.j = vj6Var;
                    }
                }
                View view2 = r7Var.j;
                if (view2 != null) {
                    view2.setVisibility(r7Var.l);
                    vr1 vr1Var = r7Var.k;
                    if (vr1Var != null) {
                        r7Var.j.setOnClickListener(vr1Var);
                    }
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public void setIcon(int i) {
        yj9 yj9Var = this.y;
        if (yj9Var == null) {
            return;
        }
        this.H = i;
        yj9Var.setImageResource(i);
    }

    public t7(Context context, s6 s6Var, int i) {
        this(context, s6Var, 0, i, false, null);
    }

    public t7(Context context, int i, int i2) {
        this(context, null, i, i2, true, null);
    }
}
