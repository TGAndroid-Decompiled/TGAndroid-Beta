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
public final class oi5 extends e implements as7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final lbb d;
    public b6 e;
    public js1 f;
    public FrameLayout h;
    public li5 n;
    public ch7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public oi5(String str, stb stbVar) {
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
            i = ol.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void a0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        iw1 iw1Var;
        ru ruVar;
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
            li5 li5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            li5Var.setScaleX(f2);
            li5 li5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            li5Var2.setScaleY(f3);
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
            if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                ruVar.setScaleX(ol.S1(1.0f, 0.95f, this.F));
                this.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, this.F));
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
            ofFloat.addUpdateListener(new mi5(this, (byte) 1));
            this.G.addListener(new ni5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(j63.h);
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
        ch7 ch7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            ch7Var.setVisibility(i);
            ch7 ch7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -ol.M(48.0f);
            }
            ch7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = ol.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = ol.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        ch7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -ol.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new xgc((byte) 22, this, z)).setDuration(320L);
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new mi5(this, (byte) 0));
        this.y.addListener(new ni5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(j63Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        bra braVar = this.simpleActionBar;
        String str = this.a;
        braVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = xtb.d6;
        vub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, tye.e(-1, -1, 119));
        ol.w3(this.e, 0, Z(), 0, 0);
        xi5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        js1 js1Var = new js1(context, getParentLayout(), bundle, (byte) 1);
        js1Var.h = false;
        this.f = js1Var;
        this.e.addView(js1Var, tye.e(-1, -1, 119));
        li5 li5Var = new li5(this, context, new moa(null), this, new Object(), this.resourceProvider);
        this.n = li5Var;
        if (li5Var.getSearchOptionsItem() != null) {
            vub.s(this.n.getSearchOptionsItem(), xtb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        li5 li5Var2 = this.n;
        lbb lbbVar = this.d;
        li5Var2.X1 = lbbVar;
        dna dnaVar = li5Var2.f0;
        dnaVar.s = lbbVar;
        dnaVar.f();
        roa roaVar = li5Var2.g0;
        roaVar.s = lbbVar;
        roaVar.f();
        this.n.i1(0, ch0.g(ol.m) + ol.M(48.0f) + Z(), ol.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        vub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(ol.o());
        this.w.setTextSize(1, 15.0f);
        vub.X(this.w, xtb.qf, getResourceProvider());
        this.w.setText(pf6.G(lbbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, tye.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        vub.h(xtb.d7, this.resourceProvider, view);
        this.s.addView(view, tye.a(-1.0f, 1.0f / ol.p, 55));
        this.h.addView(this.s, tye.e(-1, 49, 87));
        this.e.addView(this.h, tye.e(-1, -1, 119));
        ch7 ch7Var = new ch7(context, this.resourceProvider);
        this.r = ch7Var;
        int themedColor = getThemedColor(i);
        int i2 = xtb.i6;
        eg0 g0 = xtb.g0(themedColor, getThemedColor(i2));
        rub M = vub.M(i);
        rub M2 = vub.M(i2);
        stb resourceProvider = getResourceProvider();
        ch7Var.setBackground(g0);
        vub.j(ch7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new ne5(this, (byte) 8));
        b0(this.r.a(lbbVar), false);
        this.r.b(xi5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, tye.e(-1, 48, 55));
        ol.w3(this.r, 0, Z(), 0, 0);
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new bh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        bra braVar2 = this.simpleActionBar;
        braVar2.setBackground(baseSimpleGlass.b(braVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        js1 js1Var;
        if (i == es7.A5) {
            Object obj = objArr[0];
            lbb lbbVar = this.d;
            if (obj == lbbVar) {
                ch7 ch7Var = this.r;
                if (ch7Var != null) {
                    b0(ch7Var.a(lbbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(pf6.G(lbbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == es7.I0 && (js1Var = this.f) != null && js1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            ch7 ch7Var2 = this.r;
            if (ch7Var2 != null) {
                ch7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(xtb.w0(null, xtb.d6, true)) > 0.699999988079071d) {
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
