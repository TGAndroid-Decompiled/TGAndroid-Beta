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
public final class ng5 extends e implements kp7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final n8b d;
    public b6 e;
    public js1 f;
    public FrameLayout h;
    public kg5 n;
    public bf7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public ng5(String str, wqb wqbVar) {
        super(null);
        setResourceProvider(wqbVar);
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
        this.d = new n8b(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = hm.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void a0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        gw1 gw1Var;
        fv fvVar;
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
            kg5 kg5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            kg5Var.setScaleX(f2);
            kg5 kg5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            kg5Var2.setScaleY(f3);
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
            js1 js1Var = this.f;
            if (js1Var != null && (gw1Var = js1Var.a) != null && (fvVar = gw1Var.a4) != null) {
                fvVar.setScaleX(hm.R1(1.0f, 0.95f, this.F));
                this.f.a.a4.setScaleY(hm.R1(1.0f, 0.95f, this.F));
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
            ofFloat.addUpdateListener(new lg5(this, (byte) 1));
            this.G.addListener(new mg5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(r53.h);
            this.G.start();
        }
    }

    public final void b0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        bf7 bf7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            bf7Var.setVisibility(i);
            bf7 bf7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -hm.L(48.0f);
            }
            bf7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = hm.L(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = hm.L(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        bf7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -hm.L(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new zdc((byte) 22, this, z)).setDuration(320L);
        r53 r53Var = r53.h;
        duration.setInterpolator(r53Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new lg5(this, (byte) 0));
        this.y.addListener(new mg5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(r53Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231244);
        eoa eoaVar = this.simpleActionBar;
        String str = this.a;
        eoaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = brb.d6;
        asb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, dve.e(-1, -1, 119));
        hm.v3(this.e, 0, Z(), 0, 0);
        wg5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        js1 js1Var = new js1(context, getParentLayout(), bundle, (byte) 1);
        js1Var.h = false;
        this.f = js1Var;
        this.e.addView(js1Var, dve.e(-1, -1, 119));
        kg5 kg5Var = new kg5(this, context, new rla(null), this, new Object(), this.resourceProvider);
        this.n = kg5Var;
        if (kg5Var.getSearchOptionsItem() != null) {
            asb.s(this.n.getSearchOptionsItem(), brb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        kg5 kg5Var2 = this.n;
        n8b n8bVar = this.d;
        kg5Var2.X1 = n8bVar;
        jka jkaVar = kg5Var2.f0;
        jkaVar.s = n8bVar;
        jkaVar.f();
        wla wlaVar = kg5Var2.g0;
        wlaVar.s = n8bVar;
        wlaVar.f();
        this.n.i1(0, fh0.e(hm.m) + hm.L(48.0f) + Z(), hm.L(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        asb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(hm.o());
        this.w.setTextSize(1, 15.0f);
        asb.X(this.w, brb.qf, getResourceProvider());
        this.w.setText(nd6.G(n8bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, dve.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        asb.h(brb.d7, this.resourceProvider, view);
        this.s.addView(view, dve.a(-1.0f, 1.0f / hm.p, 55));
        this.h.addView(this.s, dve.e(-1, 49, 87));
        this.e.addView(this.h, dve.e(-1, -1, 119));
        bf7 bf7Var = new bf7(context, this.resourceProvider);
        this.r = bf7Var;
        int themedColor = getThemedColor(i);
        int i2 = brb.i6;
        hg0 g0 = brb.g0(themedColor, getThemedColor(i2));
        wrb M = asb.M(i);
        wrb M2 = asb.M(i2);
        wqb resourceProvider = getResourceProvider();
        bf7Var.setBackground(g0);
        asb.j(bf7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new fc5(this, (byte) 9));
        b0(this.r.a(n8bVar), false);
        this.r.b(wg5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, dve.e(-1, 48, 55));
        hm.v3(this.r, 0, Z(), 0, 0);
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.i(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new eh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        eoa eoaVar2 = this.simpleActionBar;
        eoaVar2.setBackground(baseSimpleGlass.a(eoaVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        js1 js1Var;
        if (i == op7.A5) {
            Object obj = objArr[0];
            n8b n8bVar = this.d;
            if (obj == n8bVar) {
                bf7 bf7Var = this.r;
                if (bf7Var != null) {
                    b0(bf7Var.a(n8bVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(nd6.G(n8bVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == op7.I0 && (js1Var = this.f) != null && js1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            bf7 bf7Var2 = this.r;
            if (bf7Var2 != null) {
                bf7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (co2.h(brb.w0(null, brb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().P1().I;
        n8b n8bVar = this.d;
        arrayList.add(n8bVar);
        op7.f(this.currentAccount).b(this, op7.A5);
        op7.f(this.currentAccount).b(this, op7.I0);
        n8bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().P1().I.remove(this.d);
        op7.f(this.currentAccount).n(this, op7.A5);
        op7.f(this.currentAccount).n(this, op7.I0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
