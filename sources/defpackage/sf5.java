package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class sf5 extends e implements ap7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final g8b d;
    public b6 e;
    public lr1 f;
    public FrameLayout h;
    public pf5 n;
    public fe7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public sf5(String str, kqb kqbVar) {
        super(null);
        setResourceProvider(kqbVar);
        String str2 = "";
        String trim = (str == null ? "" : str).trim();
        if (!trim.startsWith("#") && !trim.startsWith("$")) {
            trim = "#".concat(trim);
        }
        int indexOf = trim.indexOf("@");
        if (indexOf > 0) {
            String substring = trim.substring(0, indexOf);
            this.b = substring;
            this.c = trim.substring(indexOf + 1);
            trim = substring;
        } else {
            this.b = trim;
            this.c = null;
        }
        if (!TextUtils.isEmpty(this.c)) {
            str2 = "@" + this.c;
        }
        this.a = trim.concat(str2);
        this.d = new g8b(this.currentAccount, this.c, trim);
    }

    public final int X() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void Y(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        jv1 jv1Var;
        fu fuVar;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = 0;
        float f4 = 0.0f;
        if (!z2) {
            this.E = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.F = f;
            pf5 pf5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            pf5Var.setScaleX(f2);
            pf5 pf5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            pf5Var2.setScaleY(f3);
            FrameLayout frameLayout = this.h;
            if (z) {
                f4 = 1.0f;
            }
            frameLayout.setAlpha(f4);
            FrameLayout frameLayout2 = this.h;
            if (!z) {
                i = 8;
            }
            frameLayout2.setVisibility(i);
            lr1 lr1Var = this.f;
            if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                fuVar.setScaleX(gl.S1(1.0f, 0.95f, this.F));
                this.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, this.F));
            }
        } else if (this.E == z) {
        } else {
            this.E = z;
            this.h.setVisibility(0);
            float f5 = this.F;
            if (z) {
                f4 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new qf5(this, (byte) 1));
            this.G.addListener(new rf5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(t43.h);
            this.G.start();
        }
    }

    public final void Z(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        fe7 fe7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            fe7Var.setVisibility(i);
            fe7 fe7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -gl.M(48.0f);
            }
            fe7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = gl.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = gl.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        fe7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -gl.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new odc((byte) 22, this, z)).setDuration(320L);
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new qf5(this, (byte) 0));
        this.y.addListener(new rf5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(t43Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        vna vnaVar = this.simpleActionBar;
        String str = this.a;
        vnaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = pqb.d6;
        nrb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, que.e(-1, -1, 119));
        gl.w3(this.e, 0, X(), 0, 0);
        bg5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        lr1 lr1Var = new lr1(context, getParentLayout(), bundle, (byte) 1);
        lr1Var.h = false;
        this.f = lr1Var;
        this.e.addView(lr1Var, que.e(-1, -1, 119));
        pf5 pf5Var = new pf5(this, context, new kla(null), this, new Object(), this.resourceProvider);
        this.n = pf5Var;
        if (pf5Var.getSearchOptionsItem() != null) {
            nrb.s(this.n.getSearchOptionsItem(), pqb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        pf5 pf5Var2 = this.n;
        g8b g8bVar = this.d;
        pf5Var2.X1 = g8bVar;
        cka ckaVar = pf5Var2.f0;
        ckaVar.s = g8bVar;
        ckaVar.f();
        pla plaVar = pf5Var2.g0;
        plaVar.s = g8bVar;
        plaVar.f();
        this.n.i1(0, eg0.e(gl.m) + gl.M(48.0f) + X(), gl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, que.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        nrb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(gl.o());
        this.w.setTextSize(1, 15.0f);
        nrb.X(this.w, pqb.qf, getResourceProvider());
        this.w.setText(sc6.G(g8bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, que.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        nrb.h(pqb.d7, this.resourceProvider, view);
        this.s.addView(view, que.a(-1.0f, 1.0f / gl.p, 55));
        this.h.addView(this.s, que.e(-1, 49, 87));
        this.e.addView(this.h, que.e(-1, -1, 119));
        fe7 fe7Var = new fe7(context, this.resourceProvider);
        this.r = fe7Var;
        int themedColor = getThemedColor(i);
        int i2 = pqb.i6;
        hf0 g0 = pqb.g0(themedColor, getThemedColor(i2));
        jrb M = nrb.M(i);
        jrb M2 = nrb.M(i2);
        kqb resourceProvider = getResourceProvider();
        fe7Var.setBackground(g0);
        nrb.j(fe7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new qb5(this, (byte) 8));
        Z(this.r.a(g8bVar), false);
        this.r.b(bg5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, que.e(-1, 48, 55));
        gl.w3(this.r, 0, X(), 0, 0);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.i(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new dg0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        vna vnaVar2 = this.simpleActionBar;
        vnaVar2.setBackground(baseSimpleGlass.a(vnaVar2));
        Y(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lr1 lr1Var;
        if (i == ep7.A5) {
            Object obj = objArr[0];
            g8b g8bVar = this.d;
            if (obj == g8bVar) {
                fe7 fe7Var = this.r;
                if (fe7Var != null) {
                    Z(fe7Var.a(g8bVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(sc6.G(g8bVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == ep7.I0 && (lr1Var = this.f) != null && lr1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            fe7 fe7Var2 = this.r;
            if (fe7Var2 != null) {
                fe7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        g8b g8bVar = this.d;
        arrayList.add(g8bVar);
        ep7.f(this.currentAccount).b(this, ep7.A5);
        ep7.f(this.currentAccount).b(this, ep7.I0);
        g8bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        ep7.f(this.currentAccount).n(this, ep7.A5);
        ep7.f(this.currentAccount).n(this, ep7.I0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
