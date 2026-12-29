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
public class r7 extends FrameLayout {
    public pva A0;
    public nva B0;
    public AnimatorSet C0;
    public ArrayList D0;
    public HashMap E0;
    public int H;
    public final TextView I;
    public k7 J;
    public boolean K;
    public n7 L;
    public Rect M;
    public int[] N;
    public View O;
    public s9f P;
    public int Q;
    public int R;
    public int S;
    public m7 T;
    public o7 U;
    public boolean V;
    public boolean W;
    public FrameLayout a;
    public boolean a0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout b;
    public boolean b0;
    public final r6 c;
    public boolean c0;
    public m8 d;
    public d7 d0;
    public l7 e;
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
    public final cp m0;
    public CharSequence n;
    public float n0;
    public float o0;
    public r7 p0;
    public final ule q0;
    public CharSequence r;
    public int r0;
    public c7 s;
    public View.OnClickListener s0;
    public boolean t0;
    public boolean u0;
    public PorterDuffColorFilter v0;
    public AnimatorSet w;
    public int w0;
    public View x;
    public kn0 x0;
    public final lc9 y;
    public nn0 y0;
    public mbf z0;

    public r7(Context context, r6 r6Var, int i, int i2, boolean z, ule uleVar) {
        super(context);
        int i3;
        this.V = true;
        this.c0 = true;
        this.h0 = true;
        this.j0 = true;
        this.k0 = new ArrayList();
        this.l0 = -1;
        this.m0 = new cp((int[]) null);
        this.q0 = uleVar;
        if (i != 0) {
            if (z) {
                i3 = 5;
            } else {
                i3 = 1;
            }
            setBackgroundDrawable(yle.d0(i, i3, -1));
        }
        this.c = r6Var;
        if (z) {
            TextView textView = new TextView(context);
            this.I = textView;
            textView.setTextSize(1, 15.0f);
            textView.setTypeface(nm.o());
            textView.setGravity(17);
            textView.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            textView.setImportantForAccessibility(2);
            if (i2 != 0) {
                textView.setTextColor(i2);
            }
            addView(textView, euh.c(-1.0f, -2));
            return;
        }
        ?? imageView = new ImageView(context);
        this.y = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, euh.c(-1.0f, -1));
        if (i2 != 0) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
    }

    public static a8 c(boolean z, boolean z2, ViewGroup viewGroup, int i, CharSequence charSequence, boolean z3, ule uleVar) {
        a8 a8Var = new a8(z3 ? 1 : 0, uleVar, viewGroup.getContext(), z, z2);
        a8Var.k(charSequence, i, null);
        a8Var.setMinimumWidth(nm.M(196.0f));
        viewGroup.addView(a8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a8Var.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(48.0f);
        a8Var.setLayoutParams(layoutParams);
        return a8Var;
    }

    private pva getShownSubMenuOverlay() {
        pva pvaVar;
        pva pvaVar2 = this.A0;
        if (pvaVar2 != null && pvaVar2.f(this.B0)) {
            return this.A0;
        }
        y97 subMenuOverlayHost = getSubMenuOverlayHost();
        if (subMenuOverlayHost != null) {
            pvaVar = subMenuOverlayHost.getOpenMenuOverlay();
        } else {
            pvaVar = null;
        }
        if (pvaVar == null || !pvaVar.f(this)) {
            return null;
        }
        return pvaVar;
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
                p7 p7Var = (p7) arrayList.get(i);
                p7Var.getClass();
                q();
                View view = p7Var.j;
                if (view != null) {
                    this.b.addView(view);
                } else {
                    byte b = p7Var.a;
                    if (b == 0) {
                        a8 a8Var = new a8(0, this.q0, getContext(), false, false);
                        a8Var.k(p7Var.e, p7Var.c, p7Var.d);
                        a8Var.setMinimumWidth(nm.M(196.0f));
                        a8Var.setTag(Integer.valueOf(p7Var.b));
                        this.b.addView(a8Var);
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a8Var.getLayoutParams();
                        if (fj6.a0) {
                            layoutParams.gravity = 5;
                        }
                        layoutParams.width = -1;
                        layoutParams.height = nm.M(48.0f);
                        a8Var.setLayoutParams(layoutParams);
                        a8Var.setOnClickListener(new s(p7Var, this, (byte) 5));
                        Integer num = p7Var.n;
                        if (num != null && p7Var.o != null) {
                            a8Var.d(num.intValue(), p7Var.o.intValue());
                        }
                        p7Var.j = a8Var;
                    } else if (b == 1) {
                        j8 j8Var = new j8(yle.B8, this.q0, getContext());
                        j8Var.setTag(2131296439, 1);
                        this.b.a(j8Var, euh.o(-1, 8));
                        p7Var.j = j8Var;
                    } else if (b == 2) {
                        a8 a8Var2 = new a8(0, this.q0, getContext(), false, false);
                        a8Var2.k(p7Var.e, p7Var.c, p7Var.d);
                        a8Var2.setMinimumWidth(nm.M(196.0f));
                        a8Var2.setRightIcon(2131232074);
                        a8Var2.getRightIcon().setVisibility(p7Var.m);
                        this.b.addView(a8Var2);
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a8Var2.getLayoutParams();
                        if (fj6.a0) {
                            layoutParams2.gravity = 5;
                        }
                        layoutParams2.width = -1;
                        layoutParams2.height = nm.M(48.0f);
                        a8Var2.setLayoutParams(layoutParams2);
                        jq1 jq1Var = p7Var.h;
                        if (jq1Var != null) {
                            p7Var.g = (View) jq1Var.run();
                            p7Var.h = null;
                        }
                        a8Var2.T = new z6(this, this.b.b(p7Var.g), (byte) 1);
                        a8Var2.setOnClickListener(new a7(a8Var2, (byte) 1));
                        this.b.c = true;
                        Integer num2 = p7Var.n;
                        if (num2 != null && p7Var.o != null) {
                            a8Var2.d(num2.intValue(), p7Var.o.intValue());
                        }
                        p7Var.j = a8Var2;
                    } else if (b == 3) {
                        od6 od6Var = new od6(getContext(), null);
                        od6Var.setTag(2131296439, 1);
                        od6Var.setPadding(nm.M(13.0f), 0, nm.M(13.0f), nm.M(8.0f));
                        od6Var.setTextSize(1, p7Var.i);
                        ane.X(od6Var, yle.y8, null);
                        od6Var.setMovementMethod(LinkMovementMethod.getInstance());
                        ane.G(od6Var, yle.D6, null);
                        od6Var.setText(p7Var.e);
                        od6Var.setMaxWidth(nm.M(200.0f));
                        this.b.a(od6Var, euh.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                        p7Var.j = od6Var;
                    }
                }
                View view2 = p7Var.j;
                if (view2 != null) {
                    view2.setVisibility(p7Var.l);
                    fq1 fq1Var = p7Var.k;
                    if (fq1Var != null) {
                        p7Var.j.setOnClickListener(fq1Var);
                    }
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final p7 B(int i, int i2, String str) {
        p7 p7Var = new p7(0);
        p7Var.b = i;
        p7Var.c = i2;
        p7Var.d = null;
        p7Var.e = str;
        p7Var.f = true;
        I(p7Var);
        return p7Var;
    }

    public final void C(ic9 ic9Var, String str) {
        p7 p7Var = new p7(0);
        p7Var.b = (byte) 29;
        p7Var.c = 0;
        p7Var.d = ic9Var;
        p7Var.e = str;
        p7Var.f = true;
        I(p7Var);
    }

    public final p7 D(jq1 jq1Var) {
        p7 p7Var = new p7(2);
        p7Var.c = 2131232271;
        p7Var.d = null;
        p7Var.e = null;
        p7Var.g = null;
        p7Var.h = jq1Var;
        I(p7Var);
        return p7Var;
    }

    public final p7 E() {
        p7 p7Var = new p7(3);
        p7Var.e = "";
        p7Var.i = (byte) 13;
        I(p7Var);
        return p7Var;
    }

    public final void F() {
        Integer num;
        boolean z;
        ArrayList arrayList = this.k0;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = new ArrayList(arrayList);
        k7 k7Var = this.J;
        if (k7Var != null && k7Var.getTag() != null) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new h7((byte) 0).setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) i63.g);
            transitionSet.addListener((Transition.TransitionListener) new i7(this, (byte) 0));
            TransitionManager.beginDelayedTransition(this.f, transitionSet);
        }
        if (this.f != null) {
            int i = 0;
            while (i < this.f.getChildCount()) {
                if (!arrayList2.remove(((q7) this.f.getChildAt(i)).getFilter())) {
                    this.f.removeViewAt(i);
                    i--;
                }
                i++;
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            lm4 lm4Var = (lm4) arrayList2.get(i2);
            lm4Var.getClass();
            q7 q7Var = new q7(getContext(), this.q0);
            q7Var.setData(lm4Var);
            q7Var.setOnClickListener(new s(this, q7Var, (byte) 4));
            this.f.addView(q7Var, euh.t(-2, -1, 0, 0, 0, 6, 0));
        }
        if (this.f != null) {
            for (int i3 = 0; i3 < this.f.getChildCount(); i3++) {
                q7 q7Var2 = (q7) this.f.getChildAt(i3);
                if (i3 == this.l0) {
                    z = true;
                } else {
                    z = false;
                }
                q7Var2.setExpanded(z);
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
            this.e.getViewTreeObserver().addOnPreDrawListener(new j7(this, x));
        }
        k();
    }

    public void G() {
        n7 n7Var = this.L;
        if (n7Var != null) {
            n7Var.k(this.e);
        }
    }

    public void H(boolean z) {
        r6 r6Var;
        l();
        k7 k7Var = this.J;
        if (k7Var != null && k7Var.getVisibility() != 0 && (r6Var = this.c) != null) {
            r6Var.b.H(U(z));
        }
    }

    public final p7 I(p7 p7Var) {
        ArrayList arrayList = this.D0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.D0 = arrayList;
        }
        arrayList.add(p7Var);
        HashMap hashMap = this.E0;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.E0 = hashMap;
        }
        hashMap.put(Integer.valueOf(p7Var.b), p7Var);
        return p7Var;
    }

    public final void J(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundColor() != i) {
            this.b.setBackgroundColor(i);
            m8 m8Var = this.d;
            if (m8Var != null && m8Var.isShowing()) {
                this.b.invalidate();
            }
        }
    }

    public final void K(lm4 lm4Var) {
        if (!lm4Var.h) {
            return;
        }
        ArrayList arrayList = this.k0;
        arrayList.remove(lm4Var);
        int i = this.l0;
        if (i < 0 || i > arrayList.size() - 1) {
            this.l0 = arrayList.size() - 1;
        }
        F();
        this.e.m();
    }

    public r7 L(n7 n7Var) {
        this.L = n7Var;
        return this;
    }

    public final void M(kn0 kn0Var, nn0 nn0Var) {
        this.x0 = kn0Var;
        this.y0 = nn0Var;
        View view = this.b;
        if (view != null && kn0Var != null) {
            in0 c = kn0Var.c(view, null, true);
            c.q(nn0Var);
            c.s(nm.M(12.0f));
            c.r(nm.M(8.0f));
            view.setBackground(c);
        }
    }

    public r7 N() {
        return O();
    }

    public r7 O() {
        if (this.c == null) {
            return this;
        }
        this.K = true;
        return this;
    }

    public final void P(int i, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            mme mmeVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
            int childCount = mmeVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = mmeVar.getChildAt(i2);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setTextColor(i);
                } else if (childAt instanceof a8) {
                    if (z) {
                        ((a8) childAt).setIconColor(i);
                    } else {
                        ((a8) childAt).setTextColor(i);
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
        p7 p7Var;
        View findViewWithTag;
        HashMap hashMap = this.E0;
        if (hashMap == null) {
            p7Var = null;
        } else {
            p7Var = (p7) hashMap.get(Integer.valueOf(i));
        }
        if (p7Var != null) {
            p7Var.e(0);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(Integer.valueOf(i))) != null && findViewWithTag.getVisibility() != 0) {
            findViewWithTag.setAlpha(0.0f);
            nu8.u(findViewWithTag.animate().alpha(1.0f), i63.f, 150L);
            findViewWithTag.setVisibility(0);
        }
    }

    public boolean U(boolean z) {
        r6 r6Var;
        AnimatorSet animatorSet;
        lc9 iconView;
        Animator e;
        l();
        n7 n7Var = this.L;
        if (this.J == null || (n7Var != null && !n7Var.c())) {
            return false;
        }
        n7 n7Var2 = this.L;
        if (n7Var2 != null && (e = n7Var2.e()) != null) {
            e.start();
            return true;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            r6Var = this.c;
            if (i >= r6Var.getChildCount()) {
                break;
            }
            View childAt = r6Var.getChildAt(i);
            if ((childAt instanceof r7) && (iconView = ((r7) childAt).getIconView()) != null) {
                arrayList.add(iconView);
            }
            i++;
        }
        Object tag = this.J.getTag();
        k7 k7Var = this.J;
        Property property = View.ALPHA;
        if (tag != null) {
            k7Var.setTag(null);
            AnimatorSet animatorSet2 = this.C0;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
                this.C0.cancel();
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.C0 = animatorSet3;
            k7 k7Var2 = this.J;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(k7Var2, property, k7Var2.getAlpha(), 0.0f));
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((View) arrayList.get(i2)).setAlpha(0.0f);
                this.C0.playTogether(ObjectAnimator.ofFloat((View) arrayList.get(i2), property, ((View) arrayList.get(i2)).getAlpha(), 1.0f));
            }
            this.C0.setDuration(150L);
            this.C0.addListener(new g7(this, arrayList, (byte) 0));
            this.C0.start();
            this.e.clearFocus();
            setVisibility(0);
            ArrayList arrayList2 = this.k0;
            if (!arrayList2.isEmpty() && this.L != null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((lm4) arrayList2.get(i3)).h) {
                        this.L.j((lm4) arrayList2.get(i3));
                    }
                }
            }
            n7 n7Var3 = this.L;
            if (n7Var3 != null) {
                n7Var3.h();
            }
            if (z) {
                nm.x1(this.e);
            }
            r6Var.requestLayout();
            requestLayout();
            return false;
        }
        k7Var.setVisibility(0);
        this.J.setAlpha(0.0f);
        AnimatorSet animatorSet4 = this.C0;
        if (animatorSet4 != null) {
            animatorSet4.removeAllListeners();
            this.C0.cancel();
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.C0 = animatorSet5;
        k7 k7Var3 = this.J;
        animatorSet5.playTogether(ObjectAnimator.ofFloat(k7Var3, property, k7Var3.getAlpha(), 1.0f));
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
        this.C0.addListener(new g7(this, arrayList, (byte) 1));
        this.C0.start();
        setVisibility(8);
        n();
        this.e.setText("");
        this.e.requestFocus();
        if (z) {
            nm.J3(this.e);
        }
        this.J.setTag(1);
        n7 n7Var4 = this.L;
        if (n7Var4 != null) {
            n7Var4.i();
        }
        return true;
    }

    public final void V(View view, r7 r7Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        View childAt;
        long j;
        a aVar;
        pva pvaVar;
        m8 m8Var;
        FrameLayout frameLayout = null;
        if (view == null) {
            y97 subMenuOverlayHost = getSubMenuOverlayHost();
            if (subMenuOverlayHost != null) {
                pvaVar = getSubMenuOverlay();
            } else {
                pvaVar = null;
            }
            if (pvaVar != null && ((m8Var = this.d) == null || !m8Var.isShowing())) {
                A();
                if (t() && j()) {
                    if (pvaVar.f(this) && pvaVar.L) {
                        pvaVar.a(true);
                        return;
                    }
                    this.a0 = false;
                    o7 o7Var = this.U;
                    if (o7Var != null) {
                        o7Var.O();
                    }
                    pvaVar.h(subMenuOverlayHost, this, getPopupLayout());
                    return;
                }
                return;
            }
        }
        m8 m8Var2 = this.d;
        if (m8Var2 == null || !m8Var2.isShowing()) {
            A();
        }
        if (this.b != null) {
            r6 r6Var = this.c;
            if (r6Var == null || !r6Var.c || (aVar = r6Var.b) == null || aVar.D()) {
                s9f s9fVar = this.P;
                if (s9fVar != null) {
                    nm.r(s9fVar);
                    this.P = null;
                }
                m8 m8Var3 = this.d;
                if (m8Var3 != null && m8Var3.isShowing()) {
                    this.d.d(true);
                    return;
                }
                this.p0 = r7Var;
                o7 o7Var2 = this.U;
                if (o7Var2 != null) {
                    o7Var2.O();
                }
                if (this.b.getParent() != null) {
                    ((ViewGroup) this.b.getParent()).removeView(this.b);
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.b;
                if (view != null) {
                    ?? f7Var = new f7(this, getContext(), view);
                    f7Var.setOrientation(1);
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
                    if ((view instanceof a8) || (view instanceof LinearLayout)) {
                        kn0 kn0Var = this.x0;
                        if (kn0Var != null) {
                            in0 c = kn0Var.c(this.b, null, true);
                            c.q(this.y0);
                            nu8.s(c, nm.M(12.0f), 8.0f);
                            c.V.e = true;
                            frameLayout2.setBackground(c);
                        } else {
                            Drawable mutate = getContext().getDrawable(2131232596).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(this.b.getBackgroundColor(), PorterDuff.Mode.MULTIPLY));
                            frameLayout2.setBackground(mutate);
                        }
                    }
                    frameLayout2.addView(view, euh.c(-2.0f, -1));
                    f7Var.addView(frameLayout2, euh.o(-1, -2));
                    f7Var.addView(this.b, euh.t(-2, -2, 0, 0, -10, 0, 0));
                    this.b.setTopView(frameLayout2);
                    frameLayout = frameLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout = f7Var;
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setTopView(null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                }
                if (this.x0 != null) {
                    h16.X(this.b, yle.q1(0.06f, yle.u0(yle.y8, this.q0)));
                }
                m8 m8Var4 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                this.d = m8Var4;
                if (this.c0) {
                    m8Var4.setAnimationStyle(0);
                } else {
                    m8Var4.setAnimationStyle(2131755191);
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
                actionBarPopupWindow$ActionBarPopupWindowLayout.setOnKeyListener(new x6(this, (byte) 0));
                this.d.setOnDismissListener(new y6(this, (byte) 0));
                Point point = nm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(nu8.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                if (frameLayout != null && frameLayout.getLayoutParams() != null && this.b.getSwipeBack() != null && (childAt = this.b.getSwipeBack().getChildAt(0)) != null && childAt.getMeasuredWidth() > 0) {
                    frameLayout.getLayoutParams().width = nm.M(16.0f) + childAt.getMeasuredWidth();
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
                if (this.f.getChildAt(i) instanceof q7) {
                    ((q7) this.f.getChildAt(i)).updateColors();
                }
            }
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        ule uleVar = this.q0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            for (int i2 = 0; i2 < this.b.getItemsCount(); i2++) {
                if (this.b.P.getChildAt(i2) instanceof a8) {
                    ((a8) this.b.P.getChildAt(i2)).setSelectorColor(yle.u0(yle.C5, uleVar));
                }
            }
        }
        l7 l7Var = this.e;
        if (l7Var != null) {
            int i3 = yle.w8;
            ane.l(l7Var, 30, i3, uleVar);
            ane.D(this.e, yle.x8, uleVar);
            ane.X(this.e, i3, uleVar);
            ane.C(this.e, yle.fg, uleVar);
            ane.y(this.e, yle.gg, uleVar);
        }
    }

    public final void X(boolean z, boolean z2) {
        float f;
        int i;
        int i2;
        ScrollView scrollView;
        r6 r6Var = this.c;
        if (r6Var != null) {
            i2 = r6Var.getTop() + (-r6Var.b.getMeasuredHeight());
            i = r6Var.getPaddingTop();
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
        r7 r7Var = this.p0;
        if (r7Var == null) {
            r7Var = this;
        }
        if (r6Var != null) {
            a aVar = r6Var.b;
            if (this.Q == 0) {
                if (z) {
                    this.d.showAsDropDown(aVar, ((r7Var.getMeasuredWidth() + (r6Var.getLeft() + r7Var.getLeft())) - this.d.getContentView().getMeasuredWidth()) + ((int) getTranslationX()) + this.S, i3);
                }
                if (z2) {
                    this.d.update(aVar, ((r7Var.getMeasuredWidth() + (r6Var.getLeft() + r7Var.getLeft())) - this.d.getContentView().getMeasuredWidth()) + ((int) getTranslationX()) + this.S, i3, -1, -1);
                    return;
                }
                return;
            }
            if (z) {
                boolean z3 = this.i0;
                m8 m8Var = this.d;
                if (z3) {
                    m8Var.showAtLocation(aVar, 51, (getLeft() - nm.M(8.0f)) + ((int) getTranslationX()) + this.S, i3);
                } else {
                    m8Var.showAsDropDown(aVar, (getLeft() - nm.M(8.0f)) + ((int) getTranslationX()) + this.S, i3);
                }
            }
            if (z2) {
                this.d.update(aVar, (getLeft() - nm.M(8.0f)) + ((int) getTranslationX()) + this.S, i3, -1, -1);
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
                this.d.showAsDropDown(this, (-nm.M(8.0f)) + this.f0 + this.S, i3);
            }
            if (z2) {
                this.d.update(this, (-nm.M(8.0f)) + this.f0 + this.S, i3, -1, -1);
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

    public final j8 a(int i) {
        q();
        Context context = getContext();
        j8 j8Var = new j8(yle.B8, this.q0, context);
        if (i != -1) {
            j8Var.setTag(Integer.valueOf(i));
        }
        j8Var.setTag(2131296439, 1);
        this.b.a(j8Var, euh.o(-1, 8));
        return j8Var;
    }

    public final TextView b(int i) {
        q();
        TextView textView = new TextView(getContext());
        textView.setBackgroundColor(i);
        textView.setMinimumWidth(nm.M(196.0f));
        this.b.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = 1;
        int M = nm.M(3.0f);
        layoutParams.bottomMargin = M;
        layoutParams.topMargin = M;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final a8 d(int i, int i2, Drawable drawable, String str, boolean z, boolean z2, ule uleVar) {
        q();
        a8 a8Var = new a8(z2 ? 1 : 0, uleVar, getContext(), false, false);
        a8Var.k(str, i2, drawable);
        a8Var.setMinimumWidth(nm.M(196.0f));
        a8Var.setTag(Integer.valueOf(i));
        this.b.addView(a8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a8Var.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(48.0f);
        a8Var.setLayoutParams(layoutParams);
        a8Var.setOnClickListener(new w6(this, z, (byte) 0));
        return a8Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.t0) {
            getBackground().draw(canvas);
        }
        super.draw(canvas);
    }

    public final a8 e(int i, int i2, String str) {
        return d(i, i2, null, str, true, false, this.q0);
    }

    public final a8 f(Drawable drawable, String str, int i, boolean z, int i2) {
        return d(i, i2, drawable, str, z, false, this.q0);
    }

    public final void g(int i, String str) {
        q();
        TextView textView = new TextView(getContext());
        ane.X(textView, yle.y8, this.q0);
        textView.setBackgroundDrawable(yle.L0(false));
        if (!fj6.a0) {
            textView.setGravity(16);
        } else {
            textView.setGravity(21);
        }
        textView.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        textView.setTextSize(1, 16.0f);
        textView.setMinWidth(nm.M(196.0f));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        this.b.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(48.0f);
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new t6(this, (byte) 2));
    }

    public View getContentView() {
        lc9 lc9Var = this.y;
        if (lc9Var != null) {
            return lc9Var;
        }
        return this.I;
    }

    public lc9 getIconView() {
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

    public pva getSubMenuOverlay() {
        mbf mbfVar = this.z0;
        if (mbfVar != null) {
            return (pva) mbfVar.run();
        }
        return null;
    }

    public y97 getSubMenuOverlayHost() {
        r6 r6Var;
        if (this.z0 != null && (r6Var = this.c) != null) {
            return r6Var.b;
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

    public final void h(k5 k5Var, int i) {
        q();
        k5Var.setLayoutParams(new LinearLayout.LayoutParams(-2, i));
        this.b.addView(k5Var);
        k5Var.setTag(8);
        k5Var.setOnClickListener(new t6(this, (byte) 1));
        k5Var.setBackgroundDrawable(yle.L0(false));
    }

    public final a8 i(int i, yqe yqeVar, String str, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        q();
        a8 a8Var = new a8(0, this.q0, getContext(), false, false);
        a8Var.k(str, i, yqeVar);
        a8Var.setMinimumWidth(nm.M(196.0f));
        a8Var.setRightIcon(2131232074);
        this.b.addView(a8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a8Var.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(48.0f);
        a8Var.setLayoutParams(layoutParams);
        a8Var.T = new z6(this, this.b.b(actionBarPopupWindow$ActionBarPopupWindowLayout), (byte) 0);
        a8Var.setOnClickListener(new a7(a8Var, (byte) 0));
        this.b.c = true;
        return a8Var;
    }

    public boolean j() {
        a aVar;
        r6 r6Var = this.c;
        if (r6Var != null && r6Var.c && (aVar = r6Var.b) != null && !aVar.D()) {
            return false;
        }
        return true;
    }

    public final void k() {
        n7 n7Var;
        TextView textView;
        n7 n7Var2;
        if (this.s != null) {
            boolean s = s();
            Property property = View.ROTATION;
            Property property2 = View.SCALE_Y;
            Property property3 = View.SCALE_X;
            Property property4 = View.ALPHA;
            if (!s && TextUtils.isEmpty(this.e.getText()) && (((n7Var = this.L) == null || !n7Var.d()) && ((textView = this.h) == null || textView.getVisibility() != 0 || ((n7Var2 = this.L) != null && !n7Var2.m())))) {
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
                            public final r7 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                r7 r7Var = this.b;
                                switch (b) {
                                    case 0:
                                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        View view = r7Var.x;
                                        if (view != null) {
                                            view.setTranslationX(nm.M(32.0f) * floatValue);
                                            return;
                                        }
                                        return;
                                    default:
                                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        View view2 = r7Var.x;
                                        if (view2 != null) {
                                            view2.setTranslationX(nm.M(32.0f) * floatValue2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        duration.playTogether(ObjectAnimator.ofFloat(this.s, property4, 0.0f), ObjectAnimator.ofFloat(this.s, property3, 0.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f), ObjectAnimator.ofFloat(this.s, property, 45.0f), ofFloat);
                        duration.addListener(new e7(this, (byte) 0));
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
                        public final r7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            r7 r7Var = this.b;
                            switch (b) {
                                case 0:
                                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    View view = r7Var.x;
                                    if (view != null) {
                                        view.setTranslationX(nm.M(32.0f) * floatValue);
                                        return;
                                    }
                                    return;
                                default:
                                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    View view2 = r7Var.x;
                                    if (view2 != null) {
                                        view2.setTranslationX(nm.M(32.0f) * floatValue2);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    duration2.playTogether(ObjectAnimator.ofFloat(this.s, property4, 1.0f), ObjectAnimator.ofFloat(this.s, property3, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property, 0.0f), ofFloat2);
                    duration2.addListener(new e7(this, (byte) 1));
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
            k7 k7Var = new k7((byte) 0, getContext(), this);
            this.J = k7Var;
            if (this.r0 != 0) {
                z = true;
            } else {
                z = false;
            }
            k7Var.setClipChildren(z);
            this.a = null;
            k7 k7Var2 = this.J;
            LinearLayout.LayoutParams m = euh.m(1.0f, 0, -1, this.r0 + 6, 0, 0);
            r6 r6Var = this.c;
            r6Var.addView(k7Var2, 0, m);
            this.J.setVisibility(8);
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setTextSize(1, 18.0f);
            TextView textView2 = this.h;
            int i2 = yle.w8;
            ule uleVar = this.q0;
            ane.X(textView2, i2, uleVar);
            this.h.setSingleLine(true);
            this.h.setEllipsize(TextUtils.TruncateAt.END);
            this.h.setVisibility(8);
            TextView textView3 = this.h;
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView3.setGravity(i);
            l7 l7Var = new l7((byte) 0, getContext(), this);
            this.e = l7Var;
            l7Var.setScrollContainer(false);
            this.e.setCursorWidth(1.5f);
            ane.v(this.e, i2, uleVar);
            this.e.setTextSize(1, 18.0f);
            ane.D(this.e, yle.x8, uleVar);
            ane.X(this.e, i2, uleVar);
            this.e.setSingleLine(true);
            this.e.setBackgroundResource(0);
            this.e.setPadding(0, 0, 0, 0);
            this.e.setInputType(this.e.getInputType() | 524288);
            this.e.setOnEditorActionListener(new s6(this, (byte) 0));
            this.e.addTextChangedListener(new u(this, (byte) 1));
            this.e.setImeOptions(234881027);
            this.e.setTextIsSelectable(false);
            ane.C(this.e, yle.fg, uleVar);
            ane.y(this.e, yle.gg, uleVar);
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
            boolean z2 = fj6.a0;
            k7 k7Var3 = this.J;
            if (!z2) {
                k7Var3.addView(this.h, euh.d(-2, 36.0f, 19, 0.0f, 5.5f, 0.0f, 0.0f));
                this.J.addView(this.e, euh.d(-1, 36.0f, 16, 6.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.f, euh.d(-2, 32.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
            } else {
                k7Var3.addView(this.f, euh.d(-2, 32.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.e, euh.d(-1, 36.0f, 16, 0.0f, 0.0f, 48.0f, 0.0f));
                this.J.addView(this.h, euh.d(-2, 36.0f, 21, 0.0f, 5.5f, 48.0f, 0.0f));
            }
            this.f.setClipChildren(false);
            c7 c7Var = new c7((byte) 0, getContext(), this);
            this.s = c7Var;
            d7 d7Var = new d7(this, (byte) 0);
            this.d0 = d7Var;
            c7Var.setImageDrawable(d7Var);
            this.s.setBackground(yle.d0(r6Var.b.u0, 1, -1));
            this.s.setScaleType(ImageView.ScaleType.CENTER);
            this.s.setAlpha(0.0f);
            this.s.setRotation(45.0f);
            this.s.setScaleX(0.0f);
            this.s.setScaleY(0.0f);
            this.s.setOnClickListener(new t6(this, (byte) 0));
            this.s.setContentDescription(fj6.M0(2131752022, null));
            this.J.addView(this.s, euh.e(48, -1, 21));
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
                if (((lm4) arrayList.get(i)).h) {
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
        l7 l7Var = this.e;
        if (l7Var == null) {
            return;
        }
        l7Var.setText("");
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
        m8 m8Var = this.d;
        if (m8Var != null && m8Var.isShowing()) {
            X(false, true);
        }
        n7 n7Var = this.L;
        if (n7Var != null) {
            n7Var.g();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        s9f s9fVar;
        s9f s9fVar2;
        long j;
        pva shownSubMenuOverlay = getShownSubMenuOverlay();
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
        m8 m8Var = this.d;
        if (m8Var != null && m8Var.isShowing()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.u0 = false;
            if ((this.g0 || z2) && t() && !z3 && !z) {
                s9f s9fVar3 = this.P;
                if (s9fVar3 != null) {
                    nm.r(s9fVar3);
                    this.P = null;
                }
                s9f s9fVar4 = new s9f(this, z2, (byte) 2);
                this.P = s9fVar4;
                if (z2) {
                    j = ViewConfiguration.getLongPressTimeout();
                } else {
                    j = 200;
                }
                nm.i3(s9fVar4, j);
            }
        } else if (motionEvent.getActionMasked() == 2) {
            if (this.P != null) {
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                float f = -scaledTouchSlop;
                if ((motionEvent.getX() < f || motionEvent.getY() < f || motionEvent.getX() >= getWidth() + scaledTouchSlop || motionEvent.getY() >= getHeight() + scaledTouchSlop) && (s9fVar2 = this.P) != null) {
                    nm.r(s9fVar2);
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
            s9f s9fVar5 = this.P;
            if (s9fVar5 != null) {
                nm.r(s9fVar5);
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
                    r6 r6Var = this.c;
                    if (r6Var != null) {
                        r6Var.n(((Integer) tag2).intValue());
                    } else {
                        m7 m7Var = this.T;
                        if (m7Var != null) {
                            m7Var.h(((Integer) tag2).intValue());
                        }
                    }
                    if (z) {
                        shownSubMenuOverlay.a(true);
                    } else {
                        m8 m8Var2 = this.d;
                        if (m8Var2 != null) {
                            m8Var2.d(this.V);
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
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (s9fVar = this.P) != null) {
                nm.r(s9fVar);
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
        pva shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            shownSubMenuOverlay.a(true);
            return;
        }
        m8 m8Var = this.d;
        if (m8Var != null && m8Var.isShowing()) {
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
        kn0 kn0Var = this.x0;
        if (kn0Var != null) {
            in0 c = kn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, true);
            c.q(this.y0);
            c.s(nm.M(12.0f));
            c.r(nm.M(8.0f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        }
        this.b.setOnTouchListener(new b7(this, (byte) 0));
        this.b.setDispatchKeyEventListener(new l0(this, (byte) 2));
    }

    public final void r() {
        pva shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            shownSubMenuOverlay.a(true);
            return;
        }
        m8 m8Var = this.d;
        if (m8Var != null) {
            m8Var.d(this.V);
        }
    }

    public final boolean s() {
        ArrayList arrayList = this.k0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((lm4) arrayList.get(i)).h) {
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

    public void setDelegate(m7 m7Var) {
        this.T = m7Var;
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
        lc9 lc9Var = this.y;
        if (lc9Var == null) {
            return;
        }
        if (drawable instanceof ic9) {
            lc9Var.setAnimation((ic9) drawable);
        } else {
            lc9Var.setImageDrawable(drawable);
        }
        this.H = 0;
    }

    public void setIconColor(int i) {
        if (this.v0 == null || this.w0 != i) {
            this.v0 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.w0 = i;
        }
        lc9 lc9Var = this.y;
        if (lc9Var != null) {
            ColorFilter colorFilter = lc9Var.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.v0;
            if (colorFilter != porterDuffColorFilter) {
                lc9Var.setColorFilter(porterDuffColorFilter);
            }
        }
        TextView textView = this.I;
        if (textView != null) {
            textView.setTextColor(i);
        }
        c7 c7Var = this.s;
        if (c7Var != null) {
            ColorFilter colorFilter2 = c7Var.getColorFilter();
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

    public void setOnMenuDismiss(final ubf ubfVar) {
        m8 m8Var = this.d;
        if (m8Var != null) {
            m8Var.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public final void onDismiss() {
                    ubf ubfVar2 = ubfVar;
                    if (ubfVar2 != null) {
                        ubfVar2.a(Boolean.valueOf(r7.this.a0));
                    }
                }
            });
        }
    }

    public void setPopupAnimationEnabled(boolean z) {
        m8 m8Var = this.d;
        if (m8Var != null) {
            m8Var.b = z;
        }
        this.c0 = z;
    }

    public void setPopupItemsSelectorColor(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            mme mmeVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
            int childCount = mmeVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = mmeVar.getChildAt(i2);
                if (childAt instanceof a8) {
                    ((a8) childAt).setSelectorColor(i);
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
        k7 k7Var = this.J;
        if (k7Var != null) {
            ((ViewGroup.MarginLayoutParams) k7Var.getLayoutParams()).leftMargin = nm.M(i);
            k7 k7Var2 = this.J;
            if (this.r0 != 0) {
                z = true;
            } else {
                z = false;
            }
            k7Var2.setClipChildren(z);
            k7 k7Var3 = this.J;
            k7Var3.setLayoutParams(k7Var3.getLayoutParams());
        }
    }

    public void setShowSearchProgress(boolean z) {
        d7 d7Var = this.d0;
        if (d7Var == null) {
            return;
        }
        if (z) {
            d7Var.e = true;
            d7Var.b = System.currentTimeMillis();
            d7Var.invalidateSelf();
            return;
        }
        d7Var.e = false;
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

    public void setSubMenuDelegate(o7 o7Var) {
        this.U = o7Var;
    }

    public void setSubMenuOpenSide(int i) {
        this.Q = i;
    }

    public void setSubMenuOverlayProvider(mbf mbfVar) {
        this.z0 = mbfVar;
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
        p7 p7Var;
        View findViewWithTag;
        HashMap hashMap = this.E0;
        if (hashMap == null) {
            p7Var = null;
        } else {
            p7Var = (p7) hashMap.get(Integer.valueOf(i));
        }
        if (p7Var != null) {
            p7Var.e(8);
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
        k7 k7Var = this.J;
        if (k7Var != null && k7Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public boolean x() {
        k7 k7Var = this.J;
        if (k7Var != null && k7Var.getTag() != null) {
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
        pva shownSubMenuOverlay = getShownSubMenuOverlay();
        if (shownSubMenuOverlay != null) {
            return shownSubMenuOverlay.L;
        }
        m8 m8Var = this.d;
        if (m8Var != null && m8Var.isShowing()) {
            return true;
        }
        return false;
    }

    public void setIcon(int i) {
        lc9 lc9Var = this.y;
        if (lc9Var == null) {
            return;
        }
        this.H = i;
        lc9Var.setImageResource(i);
    }

    public r7(Context context, r6 r6Var, int i) {
        this(context, r6Var, 0, i, false, null);
    }

    public r7(Context context, int i, int i2) {
        this(context, null, i, i2, true, null);
    }
}
