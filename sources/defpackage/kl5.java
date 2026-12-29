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
public final class kl5 extends e implements ax7 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final kfb d;
    public a6 e;
    public ps1 f;
    public FrameLayout h;
    public hl5 n;
    public pk7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public kl5(String str, ule uleVar) {
        super(null);
        setResourceProvider(uleVar);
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
        this.d = new kfb(this.currentAccount, this.c, trim);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        gva gvaVar = this.simpleActionBar;
        String str = this.a;
        gvaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = yle.X5;
        ane.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        a6 a6Var = new a6(context, (byte) 21);
        this.e = a6Var;
        a6Var.setClipChildren(false);
        frameLayout.addView(this.e, euh.e(-1, -1, 119));
        nm.A3(this.e, 0, h0(), 0, 0);
        tl5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ps1 ps1Var = new ps1(context, getParentLayout(), bundle, (byte) 1);
        ps1Var.h = false;
        this.f = ps1Var;
        this.e.addView(ps1Var, euh.e(-1, -1, 119));
        hl5 hl5Var = new hl5(this, context, new gsa(null), this, new Object(), this.resourceProvider);
        this.n = hl5Var;
        if (hl5Var.getSearchOptionsItem() != null) {
            ane.s(this.n.getSearchOptionsItem(), yle.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        hl5 hl5Var2 = this.n;
        kfb kfbVar = this.d;
        hl5Var2.K1 = kfbVar;
        ara araVar = hl5Var2.S;
        araVar.s = kfbVar;
        araVar.f();
        this.n.p1(0, di0.g(nm.m) + nm.M(48.0f) + h0(), nm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        ane.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(nm.o());
        this.w.setTextSize(1, 15.0f);
        ane.X(this.w, yle.kf, getResourceProvider());
        this.w.setText(fj6.G(kfbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, euh.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        ane.h(yle.X6, this.resourceProvider, view);
        this.s.addView(view, euh.a(-1.0f, 1.0f / nm.p, 55));
        this.h.addView(this.s, euh.e(-1, 49, 87));
        this.e.addView(this.h, euh.e(-1, -1, 119));
        pk7 pk7Var = new pk7(context, this.resourceProvider);
        this.r = pk7Var;
        int themedColor = getThemedColor(i);
        int i2 = yle.c6;
        qw9 e0 = yle.e0(themedColor, getThemedColor(i2));
        wme M = ane.M(i);
        wme M2 = ane.M(i2);
        ule resourceProvider = getResourceProvider();
        pk7Var.setBackground(e0);
        ane.j(pk7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new t35(this, (byte) 14));
        j0(this.r.a(kfbVar), false);
        this.r.b(tl5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, euh.e(-1, 48, 55));
        nm.A3(this.r, 0, h0(), 0, 0);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new ci0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        gva gvaVar2 = this.simpleActionBar;
        gvaVar2.setBackground(baseSimpleGlass.b(gvaVar2));
        i0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ps1 ps1Var;
        if (i == ex7.G5) {
            Object obj = objArr[0];
            kfb kfbVar = this.d;
            if (obj == kfbVar) {
                pk7 pk7Var = this.r;
                if (pk7Var != null) {
                    j0(pk7Var.a(kfbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(fj6.G(kfbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == ex7.K0 && (ps1Var = this.f) != null && ps1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            pk7 pk7Var2 = this.r;
            if (pk7Var2 != null) {
                pk7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    public final int h0() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        wh1 wh1Var;
        ov ovVar;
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
            hl5 hl5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            hl5Var.setScaleX(f2);
            hl5 hl5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            hl5Var2.setScaleY(f3);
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
            ps1 ps1Var = this.f;
            if (ps1Var != null && (wh1Var = ps1Var.a) != null && (ovVar = wh1Var.e4) != null) {
                ovVar.setScaleX(nm.V1(1.0f, 0.95f, this.I));
                this.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, this.I));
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
            ofFloat.addUpdateListener(new il5(this, (byte) 1));
            this.J.addListener(new jl5(this, z, (byte) 1));
            this.J.setDuration(320L);
            this.J.setInterpolator(i63.h);
            this.J.start();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        pk7 pk7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            pk7Var.setVisibility(i);
            pk7 pk7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -nm.M(48.0f);
            }
            pk7Var2.setTranslationY(f2);
            a6 a6Var = this.e;
            if (z) {
                f3 = nm.M(48.0f);
            }
            a6Var.setTranslationY(f3);
            a6 a6Var2 = this.e;
            if (z) {
                i2 = nm.M(48.0f);
            } else {
                i2 = 0;
            }
            a6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        pk7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -nm.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new s9f(this, z, (byte) 22)).setDuration(320L);
        i63 i63Var = i63.h;
        duration.setInterpolator(i63Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new il5(this, (byte) 0));
        this.y.addListener(new jl5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(i63Var);
        this.y.start();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        kfb kfbVar = this.d;
        arrayList.add(kfbVar);
        ex7.f(this.currentAccount).b(this, ex7.G5);
        ex7.f(this.currentAccount).b(this, ex7.K0);
        kfbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        ex7.f(this.currentAccount).n(this, ex7.G5);
        ex7.f(this.currentAccount).n(this, ex7.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
