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
    public yoa A0;
    public woa B0;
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
    public yhf P;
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
    public final t6 c;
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
    public final ep m0;
    public CharSequence n;
    public float n0;
    public float o0;
    public t7 p0;
    public final wue q0;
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
    public en0 x0;
    public final d79 y;
    public hn0 y0;
    public qjf z0;

    public t7(Context context, t6 t6Var, int i, int i2, boolean z, wue wueVar) {
        super(context);
        int i3;
        this.V = true;
        this.c0 = true;
        this.h0 = true;
        this.j0 = true;
        this.k0 = new ArrayList();
        this.l0 = -1;
        this.m0 = new ep((int[]) null);
        this.q0 = wueVar;
        if (i != 0) {
            if (z) {
                i3 = 5;
            } else {
                i3 = 1;
            }
            setBackgroundDrawable(ave.d0(i, i3, -1));
        }
        this.c = t6Var;
        if (z) {
            TextView textView = new TextView(context);
            this.I = textView;
            textView.setTextSize(1, 15.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(17);
            textView.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            textView.setImportantForAccessibility(2);
            if (i2 != 0) {
                textView.setTextColor(i2);
            }
            addView(textView, g2i.c(-1.0f, -2));
            return;
        }
        ?? imageView = new ImageView(context);
        this.y = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, g2i.c(-1.0f, -1));
        if (i2 != 0) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
    }

    public static c8 c(boolean z, boolean z2, ViewGroup viewGroup, int i, CharSequence charSequence, boolean z3, wue wueVar) {
        c8 c8Var = new c8(z3 ? 1 : 0, wueVar, viewGroup.getContext(), z, z2);
        c8Var.k(charSequence, i, null);
        c8Var.setMinimumWidth(pm.M(196.0f));
        viewGroup.addView(c8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(48.0f);
        c8Var.setLayoutParams(layoutParams);
        return c8Var;
    }

    private yoa getShownSubMenuOverlay() {
        yoa yoaVar;
        yoa yoaVar2 = this.A0;
        if (yoaVar2 != null && yoaVar2.f(this.B0)) {
            return this.A0;
        }
        y57 subMenuOverlayHost = getSubMenuOverlayHost();
        if (subMenuOverlayHost != null) {
            yoaVar = subMenuOverlayHost.getOpenMenuOverlay();
        } else {
            yoaVar = null;
        }
        if (yoaVar == null || !yoaVar.f(this)) {
            return null;
        }
        return yoaVar;
    }

    public final void A() {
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
                        c8Var.setMinimumWidth(pm.M(196.0f));
                        c8Var.setTag(Integer.valueOf(r7Var.b));
                        this.b.addView(c8Var);
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
                        if (rf6.a0) {
                            layoutParams.gravity = 5;
                        }
                        layoutParams.width = -1;
                        layoutParams.height = pm.M(48.0f);
                        c8Var.setLayoutParams(layoutParams);
                        c8Var.setOnClickListener(new s(r7Var, this, (byte) 5));
                        Integer num = r7Var.n;
                        if (num != null && r7Var.o != null) {
                            c8Var.d(num.intValue(), r7Var.o.intValue());
                        }
                        r7Var.j = c8Var;
                    } else if (b == 1) {
                        l8 l8Var = new l8(ave.B8, this.q0, getContext());
                        l8Var.setTag(2131296439, 1);
                        this.b.a(l8Var, g2i.o(-1, 8));
                        r7Var.j = l8Var;
                    } else if (b == 2) {
                        c8 c8Var2 = new c8(0, this.q0, getContext(), false, false);
                        c8Var2.k(r7Var.e, r7Var.c, r7Var.d);
                        c8Var2.setMinimumWidth(pm.M(196.0f));
                        c8Var2.setRightIcon(2131232074);
                        c8Var2.getRightIcon().setVisibility(r7Var.m);
                        this.b.addView(c8Var2);
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) c8Var2.getLayoutParams();
                        if (rf6.a0) {
                            layoutParams2.gravity = 5;
                        }
                        layoutParams2.width = -1;
                        layoutParams2.height = pm.M(48.0f);
                        c8Var2.setLayoutParams(layoutParams2);
                        qp1 qp1Var = r7Var.h;
                        if (qp1Var != null) {
                            r7Var.g = (View) qp1Var.run();
                            r7Var.h = null;
                        }
                        c8Var2.T = new b7(this, this.b.b(r7Var.g), (byte) 1);
                        c8Var2.setOnClickListener(new c7(c8Var2, (byte) 1));
                        this.b.c = true;
                        Integer num2 = r7Var.n;
                        if (num2 != null && r7Var.o != null) {
                            c8Var2.d(num2.intValue(), r7Var.o.intValue());
                        }
                        r7Var.j = c8Var2;
                    } else if (b == 3) {
                        aa6 aa6Var = new aa6(getContext(), null);
                        aa6Var.setTag(2131296439, 1);
                        aa6Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), pm.M(8.0f));
                        aa6Var.setTextSize(1, r7Var.i);
                        bwe.X(aa6Var, ave.y8, null);
                        aa6Var.setMovementMethod(LinkMovementMethod.getInstance());
                        bwe.G(aa6Var, ave.D6, null);
                        aa6Var.setText(r7Var.e);
                        aa6Var.setMaxWidth(pm.M(200.0f));
                        this.b.a(aa6Var, g2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                        r7Var.j = aa6Var;
                    }
                }
                View view2 = r7Var.j;
                if (view2 != null) {
                    view2.setVisibility(r7Var.l);
                    mp1 mp1Var = r7Var.k;
                    if (mp1Var != null) {
                        r7Var.j.setOnClickListener(mp1Var);
                    }
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final r7 B(int i, int i2, String str) {
        r7 r7Var = new r7(0);
        r7Var.b = i;
        r7Var.c = i2;
        r7Var.d = null;
        r7Var.e = str;
        r7Var.f = true;
        I(r7Var);
        return r7Var;
    }

    public final void C(a79 a79Var, String str) {
        r7 r7Var = new r7(0);
        r7Var.b = (byte) 29;
        r7Var.c = 0;
        r7Var.d = a79Var;
        r7Var.e = str;
        r7Var.f = true;
        I(r7Var);
    }

    public final r7 D(qp1 qp1Var) {
        r7 r7Var = new r7(2);
        r7Var.c = 2131232271;
        r7Var.d = null;
        r7Var.e = null;
        r7Var.g = null;
        r7Var.h = qp1Var;
        I(r7Var);
        return r7Var;
    }

    public final r7 E() {
        r7 r7Var = new r7(3);
        r7Var.e = "";
        r7Var.i = (byte) 13;
        I(r7Var);
        return r7Var;
    }

    public final void F() {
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
            transitionSet.setInterpolator((TimeInterpolator) t43.g);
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
            yj4 yj4Var = (yj4) arrayList2.get(i2);
            yj4Var.getClass();
            s7 s7Var = new s7(getContext(), this.q0);
            s7Var.setData(yj4Var);
            s7Var.setOnClickListener(new s(this, s7Var, (byte) 4));
            this.f.addView(s7Var, g2i.t(-2, -1, 0, 0, 0, 6, 0));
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

    public void G() {
        p7 p7Var = this.L;
        if (p7Var != null) {
            p7Var.k(this.e);
        }
    }

    public void H(boolean z) {
        t6 t6Var;
        l();
        m7 m7Var = this.J;
        if (m7Var != null && m7Var.getVisibility() != 0 && (t6Var = this.c) != null) {
            t6Var.b.G(U(z));
        }
    }

    public final r7 I(r7 r7Var) {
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

    public final void J(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundColor() != i) {
            this.b.setBackgroundColor(i);
            o8 o8Var = this.d;
            if (o8Var != null && o8Var.isShowing()) {
                this.b.invalidate();
            }
        }
    }

    public final void K(yj4 yj4Var) {
        if (!yj4Var.h) {
            return;
        }
        ArrayList arrayList = this.k0;
        arrayList.remove(yj4Var);
        int i = this.l0;
        if (i < 0 || i > arrayList.size() - 1) {
            this.l0 = arrayList.size() - 1;
        }
        F();
        this.e.m();
    }

    public t7 L(p7 p7Var) {
        this.L = p7Var;
        return this;
    }

    public final void M(en0 en0Var, hn0 hn0Var) {
        this.x0 = en0Var;
        this.y0 = hn0Var;
        View view = this.b;
        if (view != null && en0Var != null) {
            cn0 c = en0Var.c(view, null, true);
            c.q(hn0Var);
            c.s(pm.M(12.0f));
            c.r(pm.M(8.0f));
            view.setBackground(c);
        }
    }

    public t7 N() {
        return O();
    }

    public t7 O() {
        if (this.c == null) {
            return this;
        }
        this.K = true;
        return this;
    }

    public final void P(int i, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            nve nveVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
            int childCount = nveVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nveVar.getChildAt(i2);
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

    public void Q(CharSequence charSequence, boolean z) {
        this.r = charSequence;
        if (this.h != null) {
            this.h0 = z;
            this.e.setText(charSequence);
            if (!TextUtils.isEmpty(charSequence)) {
                this.e.setSelection(charSequence.length());
            }
        }
    }

    public final void R(int i, boolean z) {
        if (z) {
            T(i);
        } else {
            u(i);
        }
    }

    public final void S(int i) {
        T(i);
    }

    public final void T(int i) {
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
            qp8.u(findViewWithTag.animate().alpha(1.0f), t43.f, 150L);
            findViewWithTag.setVisibility(0);
        }
    }

    public boolean U(boolean z) {
        t6 t6Var;
        AnimatorSet animatorSet;
        d79 iconView;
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
            t6Var = this.c;
            if (i >= t6Var.getChildCount()) {
                break;
            }
            View childAt = t6Var.getChildAt(i);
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
                    if (((yj4) arrayList2.get(i3)).h) {
                        this.L.j((yj4) arrayList2.get(i3));
                    }
                }
            }
            p7 p7Var3 = this.L;
            if (p7Var3 != null) {
                p7Var3.h();
            }
            if (z) {
                pm.x1(this.e);
            }
            t6Var.requestLayout();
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
            pm.J3(this.e);
        }
        this.J.setTag(1);
        p7 p7Var4 = this.L;
        if (p7Var4 != null) {
            p7Var4.i();
        }
        return true;
    }

    public final void V(View view, t7 t7Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        View childAt;
        long j;
        a aVar;
        yoa yoaVar;
        o8 o8Var;
        FrameLayout frameLayout = null;
        if (view == null) {
            y57 subMenuOverlayHost = getSubMenuOverlayHost();
            if (subMenuOverlayHost != null) {
                yoaVar = getSubMenuOverlay();
            } else {
                yoaVar = null;
            }
            if (yoaVar != null && ((o8Var = this.d) == null || !o8Var.isShowing())) {
                A();
                if (t() && j()) {
                    if (yoaVar.f(this) && yoaVar.L) {
                        yoaVar.a(true);
                        return;
                    }
                    this.a0 = false;
                    q7 q7Var = this.U;
                    if (q7Var != null) {
                        q7Var.V();
                    }
                    yoaVar.h(subMenuOverlayHost, this, getPopupLayout());
                    return;
                }
                return;
            }
        }
        o8 o8Var2 = this.d;
        if (o8Var2 == null || !o8Var2.isShowing()) {
            A();
        }
        if (this.b != null) {
            t6 t6Var = this.c;
            if (t6Var == null || !t6Var.c || (aVar = t6Var.b) == null || aVar.D()) {
                yhf yhfVar = this.P;
                if (yhfVar != null) {
                    pm.r(yhfVar);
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
                    q7Var2.V();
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
                        en0 en0Var = this.x0;
                        if (en0Var != null) {
                            cn0 c = en0Var.c(this.b, null, true);
                            c.q(this.y0);
                            qp8.s(c, pm.M(12.0f), 8.0f);
                            c.V.e = true;
                            frameLayout2.setBackground(c);
                        } else {
                            Drawable mutate = getContext().getDrawable(2131232596).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(this.b.getBackgroundColor(), PorterDuff.Mode.MULTIPLY));
                            frameLayout2.setBackground(mutate);
                        }
                    }
                    frameLayout2.addView(view, g2i.c(-2.0f, -1));
                    h7Var.addView(frameLayout2, g2i.o(-1, -2));
                    h7Var.addView(this.b, g2i.t(-2, -2, 0, 0, -10, 0, 0));
                    this.b.setTopView(frameLayout2);
                    frameLayout = frameLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout = h7Var;
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setTopView(null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                }
                if (this.x0 != null) {
                    wx5.X(this.b, ave.q1(0.06f, ave.u0(ave.y8, this.q0)));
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
                actionBarPopupWindow$ActionBarPopupWindowLayout.setOnKeyListener(new z6(this, (byte) 0));
                this.d.setOnDismissListener(new a7(this, (byte) 0));
                Point point = pm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(qp8.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                if (frameLayout != null && frameLayout.getLayoutParams() != null && this.b.getSwipeBack() != null && (childAt = this.b.getSwipeBack().getChildAt(0)) != null && childAt.getMeasuredWidth() > 0) {
                    frameLayout.getLayoutParams().width = pm.M(16.0f) + childAt.getMeasuredWidth();
                }
                this.a0 = false;
                this.d.setFocusable(true);
                if (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                X(true, z);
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

    public final void W() {
        if (this.f != null) {
            for (int i = 0; i < this.f.getChildCount(); i++) {
                if (this.f.getChildAt(i) instanceof s7) {
                    ((s7) this.f.getChildAt(i)).updateColors();
                }
            }
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        wue wueVar = this.q0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            for (int i2 = 0; i2 < this.b.getItemsCount(); i2++) {
                if (this.b.P.getChildAt(i2) instanceof c8) {
                    ((c8) this.b.P.getChildAt(i2)).setSelectorColor(ave.u0(ave.C5, wueVar));
                }
            }
        }
        n7 n7Var = this.e;
        if (n7Var != null) {
            int i3 = ave.w8;
            bwe.l(n7Var, 30, i3, wueVar);
            bwe.D(this.e, ave.x8, wueVar);
            bwe.X(this.e, i3, wueVar);
            bwe.C(this.e, ave.fg, wueVar);
            bwe.y(this.e, ave.gg, wueVar);
        }
    }

    public final void X(boolean z, boolean z2) {
        float f;
        int i;
        int i2;
        ScrollView scrollView;
        t6 t6Var = this.c;
        if (t6Var != null) {
            i2 = t6Var.getTop() + (-t6Var.b.getMeasuredHeight());
            i = t6Var.getPaddingTop();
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
        if (t6Var != null) {
            a aVar = t6Var.b;
            if (this.Q == 0) {
                if (z) {
                    this.d.showAsDropDown(aVar, ((t7Var.getMeasuredWidth() + (t6Var.getLeft() + t7Var.getLeft())) - this.d.getContentView().getMeasuredWidth()) + ((int) getTranslationX()) + this.S, i3);
                }
                if (z2) {
                    this.d.update(aVar, ((t7Var.getMeasuredWidth() + (t6Var.getLeft() + t7Var.getLeft())) - this.d.getContentView().getMeasuredWidth()) + ((int) getTranslationX()) + this.S, i3, -1, -1);
                    return;
                }
                return;
            }
            if (z) {
                boolean z3 = this.i0;
                o8 o8Var = this.d;
                if (z3) {
                    o8Var.showAtLocation(aVar, 51, (getLeft() - pm.M(8.0f)) + ((int) getTranslationX()) + this.S, i3);
                } else {
                    o8Var.showAsDropDown(aVar, (getLeft() - pm.M(8.0f)) + ((int) getTranslationX()) + this.S, i3);
                }
            }
            if (z2) {
                this.d.update(aVar, (getLeft() - pm.M(8.0f)) + ((int) getTranslationX()) + this.S, i3, -1, -1);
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
                this.d.showAsDropDown(this, (-pm.M(8.0f)) + this.f0 + this.S, i3);
            }
            if (z2) {
                this.d.update(this, (-pm.M(8.0f)) + this.f0 + this.S, i3, -1, -1);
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
        l8 l8Var = new l8(ave.B8, this.q0, context);
        if (i != -1) {
            l8Var.setTag(Integer.valueOf(i));
        }
        l8Var.setTag(2131296439, 1);
        this.b.a(l8Var, g2i.o(-1, 8));
        return l8Var;
    }

    public final TextView b(int i) {
        q();
        TextView textView = new TextView(getContext());
        textView.setBackgroundColor(i);
        textView.setMinimumWidth(pm.M(196.0f));
        this.b.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = 1;
        int M = pm.M(3.0f);
        layoutParams.bottomMargin = M;
        layoutParams.topMargin = M;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final c8 d(int i, int i2, Drawable drawable, String str, boolean z, boolean z2, wue wueVar) {
        q();
        c8 c8Var = new c8(z2 ? 1 : 0, wueVar, getContext(), false, false);
        c8Var.k(str, i2, drawable);
        c8Var.setMinimumWidth(pm.M(196.0f));
        c8Var.setTag(Integer.valueOf(i));
        this.b.addView(c8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(48.0f);
        c8Var.setLayoutParams(layoutParams);
        c8Var.setOnClickListener(new y6(this, z, (byte) 0));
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
        bwe.X(textView, ave.y8, this.q0);
        textView.setBackgroundDrawable(ave.L0(false));
        if (!rf6.a0) {
            textView.setGravity(16);
        } else {
            textView.setGravity(21);
        }
        textView.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        textView.setTextSize(1, 16.0f);
        textView.setMinWidth(pm.M(196.0f));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        this.b.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(48.0f);
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new v6(this, (byte) 2));
    }

    public View getContentView() {
        d79 d79Var = this.y;
        if (d79Var != null) {
            return d79Var;
        }
        return this.I;
    }

    public d79 getIconView() {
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

    public yoa getSubMenuOverlay() {
        qjf qjfVar = this.z0;
        if (qjfVar != null) {
            return (yoa) qjfVar.run();
        }
        return null;
    }

    public y57 getSubMenuOverlayHost() {
        t6 t6Var;
        if (this.z0 != null && (t6Var = this.c) != null) {
            return t6Var.b;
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

    public final void h(m5 m5Var, int i) {
        q();
        m5Var.setLayoutParams(new LinearLayout.LayoutParams(-2, i));
        this.b.addView(m5Var);
        m5Var.setTag(8);
        m5Var.setOnClickListener(new v6(this, (byte) 1));
        m5Var.setBackgroundDrawable(ave.L0(false));
    }

    public final c8 i(int i, vze vzeVar, String str, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        q();
        c8 c8Var = new c8(0, this.q0, getContext(), false, false);
        c8Var.k(str, i, vzeVar);
        c8Var.setMinimumWidth(pm.M(196.0f));
        c8Var.setRightIcon(2131232074);
        this.b.addView(c8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c8Var.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(48.0f);
        c8Var.setLayoutParams(layoutParams);
        c8Var.T = new b7(this, this.b.b(actionBarPopupWindow$ActionBarPopupWindowLayout), (byte) 0);
        c8Var.setOnClickListener(new c7(c8Var, (byte) 0));
        this.b.c = true;
        return c8Var;
    }

    public boolean j() {
        a aVar;
        t6 t6Var = this.c;
        if (t6Var != null && t6Var.c && (aVar = t6Var.b) != null && !aVar.D()) {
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
                                            view.setTranslationX(pm.M(32.0f) * floatValue);
                                            return;
                                        }
                                        return;
                                    default:
                                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        View view2 = t7Var.x;
                                        if (view2 != null) {
                                            view2.setTranslationX(pm.M(32.0f) * floatValue2);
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
                                        view.setTranslationX(pm.M(32.0f) * floatValue);
                                        return;
                                    }
                                    return;
                                default:
                                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    View view2 = t7Var.x;
                                    if (view2 != null) {
                                        view2.setTranslationX(pm.M(32.0f) * floatValue2);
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
            LinearLayout.LayoutParams m = g2i.m(1.0f, 0, -1, this.r0 + 6, 0, 0);
            t6 t6Var = this.c;
            t6Var.addView(m7Var2, 0, m);
            this.J.setVisibility(8);
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setTextSize(1, 18.0f);
            TextView textView2 = this.h;
            int i2 = ave.w8;
            wue wueVar = this.q0;
            bwe.X(textView2, i2, wueVar);
            this.h.setSingleLine(true);
            this.h.setEllipsize(TextUtils.TruncateAt.END);
            this.h.setVisibility(8);
            TextView textView3 = this.h;
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView3.setGravity(i);
            n7 n7Var = new n7((byte) 0, getContext(), this);
            this.e = n7Var;
            n7Var.setScrollContainer(false);
            this.e.setCursorWidth(1.5f);
            bwe.v(this.e, i2, wueVar);
            this.e.setTextSize(1, 18.0f);
            bwe.D(this.e, ave.x8, wueVar);
            bwe.X(this.e, i2, wueVar);
            this.e.setSingleLine(true);
            this.e.setBackgroundResource(0);
            this.e.setPadding(0, 0, 0, 0);
            this.e.setInputType(this.e.getInputType() | 524288);
            this.e.setOnEditorActionListener(new u6(this, (byte) 0));
            this.e.addTextChangedListener(new u(this, (byte) 1));
            this.e.setImeOptions(234881027);
            this.e.setTextIsSelectable(false);
            bwe.C(this.e, ave.fg, wueVar);
            bwe.y(this.e, ave.gg, wueVar);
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
            boolean z2 = rf6.a0;
            m7 m7Var3 = this.J;
            if (!z2) {
                m7Var3.addView(this.h, g2i.d(-2, 36.0f, 19, 0.0f, 5.5f, 0.0f, 0.0f));
                this.J.addView(this.e, g2i.d(-1, 36.0f, 16, 6.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.f, g2i.d(-2, 32.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
            } else {
                m7Var3.addView(this.f, g2i.d(-2, 32.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.e, g2i.d(-1, 36.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.h, g2i.d(-2, 36.0f, 21, 0.0f, 5.5f, 48.0f, 0.0f));
            }
            this.f.setClipChildren(false);
            e7 e7Var = new e7((byte) 0, getContext(), this);
            this.s = e7Var;
            f7 f7Var = new f7(this, (byte) 0);
            this.d0 = f7Var;
            e7Var.setImageDrawable(f7Var);
            this.s.setBackground(ave.d0(t6Var.b.u0, 1, -1));
            this.s.setScaleType(ImageView.ScaleType.CENTER);
            this.s.setAlpha(0.0f);
            this.s.setRotation(45.0f);
            this.s.setScaleX(0.0f);
            this.s.setScaleY(0.0f);
            this.s.setOnClickListener(new v6(this, (byte) 0));
            this.s.setContentDescription(rf6.M0(2131752022, null));
            this.J.addView(this.s, g2i.e(48, -1, 21));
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
                if (((yj4) arrayList.get(i)).h) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                F();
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
            X(false, true);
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
        yhf yhfVar;
        yhf yhfVar2;
        long j;
        yoa shownSubMenuOverlay = getShownSubMenuOverlay();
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
                yhf yhfVar3 = this.P;
                if (yhfVar3 != null) {
                    pm.r(yhfVar3);
                    this.P = null;
                }
                yhf yhfVar4 = new yhf(this, z2, (byte) 2);
                this.P = yhfVar4;
                if (z2) {
                    j = ViewConfiguration.getLongPressTimeout();
                } else {
                    j = 200;
                }
                pm.i3(yhfVar4, j);
            }
        } else if (motionEvent.getActionMasked() == 2) {
            if (this.P != null) {
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                float f = -scaledTouchSlop;
                if ((motionEvent.getX() < f || motionEvent.getY() < f || motionEvent.getX() >= getWidth() + scaledTouchSlop || motionEvent.getY() >= getHeight() + scaledTouchSlop) && (yhfVar2 = this.P) != null) {
                    pm.r(yhfVar2);
                    this.P = null;
                }
            }
            if (this.j0 && !z2 && t() && !z3) {
                if (motionEvent.getY() > getHeight()) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    V(null, null);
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
            yhf yhfVar5 = this.P;
            if (yhfVar5 != null) {
                pm.r(yhfVar5);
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
                    t6 t6Var = this.c;
                    if (t6Var != null) {
                        t6Var.n(((Integer) tag2).intValue());
                    } else {
                        o7 o7Var = this.T;
                        if (o7Var != null) {
                            o7Var.l(((Integer) tag2).intValue());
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
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (yhfVar = this.P) != null) {
                pm.r(yhfVar);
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
        yoa shownSubMenuOverlay = getShownSubMenuOverlay();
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
        en0 en0Var = this.x0;
        if (en0Var != null) {
            cn0 c = en0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, true);
            c.q(this.y0);
            c.s(pm.M(12.0f));
            c.r(pm.M(8.0f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        }
        this.b.setOnTouchListener(new d7(this, (byte) 0));
        this.b.setDispatchKeyEventListener(new l0(this, (byte) 2));
    }

    public final void r() {
        yoa shownSubMenuOverlay = getShownSubMenuOverlay();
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
                if (((yj4) arrayList.get(i)).h) {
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
        d79 d79Var = this.y;
        if (d79Var == null) {
            return;
        }
        if (drawable instanceof a79) {
            d79Var.setAnimation((a79) drawable);
        } else {
            d79Var.setImageDrawable(drawable);
        }
        this.H = 0;
    }

    public void setIconColor(int i) {
        if (this.v0 == null || this.w0 != i) {
            this.v0 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.w0 = i;
        }
        d79 d79Var = this.y;
        if (d79Var != null) {
            ColorFilter colorFilter = d79Var.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.v0;
            if (colorFilter != porterDuffColorFilter) {
                d79Var.setColorFilter(porterDuffColorFilter);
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

    public void setOnMenuDismiss(final yjf yjfVar) {
        o8 o8Var = this.d;
        if (o8Var != null) {
            o8Var.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public final void onDismiss() {
                    yjf yjfVar2 = yjfVar;
                    if (yjfVar2 != null) {
                        yjfVar2.a(Boolean.valueOf(t7.this.a0));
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
            nve nveVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
            int childCount = nveVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nveVar.getChildAt(i2);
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
            ((ViewGroup.MarginLayoutParams) m7Var.getLayoutParams()).leftMargin = pm.M(i);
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

    public void setSubMenuOverlayProvider(qjf qjfVar) {
        this.z0 = qjfVar;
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

    public final boolean y(int i) {
        View findViewWithTag;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(Integer.valueOf(i))) != null && findViewWithTag.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        yoa shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            return shownSubMenuOverlay.L;
        }
        o8 o8Var = this.d;
        if (o8Var != null && o8Var.isShowing()) {
            return true;
        }
        return false;
    }

    public void setIcon(int i) {
        d79 d79Var = this.y;
        if (d79Var == null) {
            return;
        }
        this.H = i;
        d79Var.setImageResource(i);
    }

    public t7(Context context, t6 t6Var, int i) {
        this(context, t6Var, 0, i, false, null);
    }

    public t7(Context context, int i, int i2) {
        this(context, null, i, i2, true, null);
    }
}
