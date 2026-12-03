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
public final class pi5 extends e implements as7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final lbb d;
    public b6 e;
    public ks1 f;
    public FrameLayout h;
    public mi5 n;
    public dh7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public pi5(String str, stb stbVar) {
        super(null);
        setResourceProvider(stbVar);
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
        this.d = new lbb(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void a0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        jw1 jw1Var;
        su suVar;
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
            mi5 mi5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            mi5Var.setScaleX(f2);
            mi5 mi5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            mi5Var2.setScaleY(f3);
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
            ks1 ks1Var = this.f;
            if (ks1Var != null && (jw1Var = ks1Var.a) != null && (suVar = jw1Var.a4) != null) {
                suVar.setScaleX(pl.T1(1.0f, 0.95f, this.F));
                this.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, this.F));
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
            ofFloat.addUpdateListener(new ni5(this, (byte) 1));
            this.G.addListener(new oi5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(k63.h);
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
        dh7 dh7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            dh7Var.setVisibility(i);
            dh7 dh7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -pl.M(48.0f);
            }
            dh7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = pl.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = pl.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        dh7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -pl.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new xgc((byte) 22, this, z)).setDuration(320L);
        k63 k63Var = k63.h;
        duration.setInterpolator(k63Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new ni5(this, (byte) 0));
        this.y.addListener(new oi5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(k63Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        bra braVar = this.simpleActionBar;
        String str = this.a;
        braVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = wtb.d6;
        uub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, sye.e(-1, -1, 119));
        pl.x3(this.e, 0, Z(), 0, 0);
        yi5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ks1 ks1Var = new ks1(context, getParentLayout(), bundle, (byte) 1);
        ks1Var.h = false;
        this.f = ks1Var;
        this.e.addView(ks1Var, sye.e(-1, -1, 119));
        mi5 mi5Var = new mi5(this, context, new moa(null), this, new Object(), this.resourceProvider);
        this.n = mi5Var;
        if (mi5Var.getSearchOptionsItem() != null) {
            uub.s(this.n.getSearchOptionsItem(), wtb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        mi5 mi5Var2 = this.n;
        lbb lbbVar = this.d;
        mi5Var2.Z1 = lbbVar;
        ena enaVar = mi5Var2.f0;
        enaVar.s = lbbVar;
        enaVar.f();
        roa roaVar = mi5Var2.g0;
        roaVar.s = lbbVar;
        roaVar.f();
        this.n.m1(0, dh0.g(pl.m) + pl.M(48.0f) + Z(), pl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        uub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(pl.o());
        this.w.setTextSize(1, 15.0f);
        uub.X(this.w, wtb.qf, getResourceProvider());
        this.w.setText(qf6.G(lbbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, sye.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        uub.h(wtb.d7, this.resourceProvider, view);
        this.s.addView(view, sye.a(-1.0f, 1.0f / pl.p, 55));
        this.h.addView(this.s, sye.e(-1, 49, 87));
        this.e.addView(this.h, sye.e(-1, -1, 119));
        dh7 dh7Var = new dh7(context, this.resourceProvider);
        this.r = dh7Var;
        int themedColor = getThemedColor(i);
        int i2 = wtb.i6;
        fg0 g0 = wtb.g0(themedColor, getThemedColor(i2));
        qub M = uub.M(i);
        qub M2 = uub.M(i2);
        stb resourceProvider = getResourceProvider();
        dh7Var.setBackground(g0);
        uub.j(dh7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new oe5(this, (byte) 8));
        b0(this.r.a(lbbVar), false);
        this.r.b(yi5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, sye.e(-1, 48, 55));
        pl.x3(this.r, 0, Z(), 0, 0);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new ch0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        bra braVar2 = this.simpleActionBar;
        braVar2.setBackground(baseSimpleGlass.b(braVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ks1 ks1Var;
        if (i == es7.A5) {
            Object obj = objArr[0];
            lbb lbbVar = this.d;
            if (obj == lbbVar) {
                dh7 dh7Var = this.r;
                if (dh7Var != null) {
                    b0(dh7Var.a(lbbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(qf6.G(lbbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == es7.I0 && (ks1Var = this.f) != null && ks1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            dh7 dh7Var2 = this.r;
            if (dh7Var2 != null) {
                dh7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(wtb.w0(null, wtb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        lbb lbbVar = this.d;
        arrayList.add(lbbVar);
        es7.f(this.currentAccount).b(this, es7.A5);
        es7.f(this.currentAccount).b(this, es7.I0);
        lbbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        es7.f(this.currentAccount).n(this, es7.A5);
        es7.f(this.currentAccount).n(this, es7.I0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
