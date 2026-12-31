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
public final class hi5 extends e implements ss7 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final g8b d;
    public c6 e;
    public ur1 f;
    public FrameLayout h;
    public ei5 n;
    public jg7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public hi5(String str, wue wueVar) {
        super(null);
        setResourceProvider(wueVar);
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

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        String str = this.a;
        poaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = ave.X5;
        bwe.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        c6 c6Var = new c6(context, (byte) 21);
        this.e = c6Var;
        c6Var.setClipChildren(false);
        frameLayout.addView(this.e, g2i.e(-1, -1, 119));
        pm.A3(this.e, 0, e0(), 0, 0);
        qi5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ur1 ur1Var = new ur1(context, getParentLayout(), bundle, (byte) 1);
        ur1Var.h = false;
        this.f = ur1Var;
        this.e.addView(ur1Var, g2i.e(-1, -1, 119));
        ei5 ei5Var = new ei5(this, context, new nla(null), this, new jri((byte) 21), this.resourceProvider);
        this.n = ei5Var;
        if (ei5Var.getSearchOptionsItem() != null) {
            bwe.s(this.n.getSearchOptionsItem(), ave.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        ei5 ei5Var2 = this.n;
        g8b g8bVar = this.d;
        ei5Var2.K1 = g8bVar;
        lka lkaVar = ei5Var2.S;
        lkaVar.s = g8bVar;
        lkaVar.f();
        this.n.p1(0, xh0.g(pm.m) + pm.M(48.0f) + e0(), pm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        bwe.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(pm.o());
        this.w.setTextSize(1, 15.0f);
        bwe.X(this.w, ave.kf, getResourceProvider());
        this.w.setText(rf6.G(g8bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, g2i.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        bwe.h(ave.X6, this.resourceProvider, view);
        this.s.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 55));
        this.h.addView(this.s, g2i.e(-1, 49, 87));
        this.e.addView(this.h, g2i.e(-1, -1, 119));
        jg7 jg7Var = new jg7(context, this.resourceProvider);
        this.r = jg7Var;
        int themedColor = getThemedColor(i);
        int i2 = ave.c6;
        rq9 e0 = ave.e0(themedColor, getThemedColor(i2));
        xve M = bwe.M(i);
        xve M2 = bwe.M(i2);
        wue resourceProvider = getResourceProvider();
        jg7Var.setBackground(e0);
        bwe.j(jg7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new c15(this, (byte) 14));
        i0(this.r.a(g8bVar), false);
        this.r.b(qi5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, g2i.e(-1, 48, 55));
        pm.A3(this.r, 0, e0(), 0, 0);
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new wh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        poa poaVar2 = this.simpleActionBar;
        poaVar2.setBackground(baseSimpleGlass.b(poaVar2));
        f0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ur1 ur1Var;
        if (i == ws7.G5) {
            Object obj = objArr[0];
            g8b g8bVar = this.d;
            if (obj == g8bVar) {
                jg7 jg7Var = this.r;
                if (jg7Var != null) {
                    i0(jg7Var.a(g8bVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(rf6.G(g8bVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == ws7.K0 && (ur1Var = this.f) != null && ur1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            jg7 jg7Var2 = this.r;
            if (jg7Var2 != null) {
                jg7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    public final int e0() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void f0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        hh1 hh1Var;
        pv pvVar;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = 0;
        float f4 = 0.0f;
        if (!z2) {
            this.H = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.I = f;
            ei5 ei5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            ei5Var.setScaleX(f2);
            ei5 ei5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            ei5Var2.setScaleY(f3);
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
            ur1 ur1Var = this.f;
            if (ur1Var != null && (hh1Var = ur1Var.a) != null && (pvVar = hh1Var.e4) != null) {
                pvVar.setScaleX(pm.V1(1.0f, 0.95f, this.I));
                this.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, this.I));
            }
        } else if (this.H == z) {
        } else {
            this.H = z;
            this.h.setVisibility(0);
            float f5 = this.I;
            if (z) {
                f4 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new fi5(this, (byte) 1));
            this.J.addListener(new gi5(this, z, (byte) 1));
            this.J.setDuration(320L);
            this.J.setInterpolator(t43.h);
            this.J.start();
        }
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jg7 jg7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            jg7Var.setVisibility(i);
            jg7 jg7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -pm.M(48.0f);
            }
            jg7Var2.setTranslationY(f2);
            c6 c6Var = this.e;
            if (z) {
                f3 = pm.M(48.0f);
            }
            c6Var.setTranslationY(f3);
            c6 c6Var2 = this.e;
            if (z) {
                i2 = pm.M(48.0f);
            } else {
                i2 = 0;
            }
            c6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        jg7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -pm.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new yhf(this, z, (byte) 22)).setDuration(320L);
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new fi5(this, (byte) 0));
        this.y.addListener(new gi5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(t43Var);
        this.y.start();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        g8b g8bVar = this.d;
        arrayList.add(g8bVar);
        ws7.f(this.currentAccount).b(this, ws7.G5);
        ws7.f(this.currentAccount).b(this, ws7.K0);
        g8bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        ws7.f(this.currentAccount).n(this, ws7.G5);
        ws7.f(this.currentAccount).n(this, ws7.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
