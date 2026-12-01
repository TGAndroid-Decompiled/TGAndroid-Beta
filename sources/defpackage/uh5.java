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
public final class uh5 extends e implements jr7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final rab d;
    public b6 e;
    public wr1 f;
    public FrameLayout h;
    public rh5 n;
    public jg7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public uh5(String str, ysb ysbVar) {
        super(null);
        setResourceProvider(ysbVar);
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
        this.d = new rab(this.currentAccount, this.c, trim);
    }

    public final int Y() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void Z(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        vv1 vv1Var;
        eu euVar;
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
            rh5 rh5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            rh5Var.setScaleX(f2);
            rh5 rh5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            rh5Var2.setScaleY(f3);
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
            wr1 wr1Var = this.f;
            if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                euVar.setScaleX(gl.S1(1.0f, 0.95f, this.F));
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
            ofFloat.addUpdateListener(new sh5(this, (byte) 1));
            this.G.addListener(new th5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(q53.h);
            this.G.start();
        }
    }

    public final void a0(boolean z, boolean z2) {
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
                f2 = -gl.M(48.0f);
            }
            jg7Var2.setTranslationY(f2);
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
        jg7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -gl.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new agc((byte) 22, this, z)).setDuration(320L);
        q53 q53Var = q53.h;
        duration.setInterpolator(q53Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new sh5(this, (byte) 0));
        this.y.addListener(new th5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(q53Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        kqa kqaVar = this.simpleActionBar;
        String str = this.a;
        kqaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = ctb.d6;
        aub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, uxe.e(-1, -1, 119));
        gl.w3(this.e, 0, Y(), 0, 0);
        di5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        wr1 wr1Var = new wr1(context, getParentLayout(), bundle, (byte) 1);
        wr1Var.h = false;
        this.f = wr1Var;
        this.e.addView(wr1Var, uxe.e(-1, -1, 119));
        rh5 rh5Var = new rh5(this, context, new wna(null), this, new Object(), this.resourceProvider);
        this.n = rh5Var;
        if (rh5Var.getSearchOptionsItem() != null) {
            aub.s(this.n.getSearchOptionsItem(), ctb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        rh5 rh5Var2 = this.n;
        rab rabVar = this.d;
        rh5Var2.X1 = rabVar;
        oma omaVar = rh5Var2.f0;
        omaVar.s = rabVar;
        omaVar.f();
        boa boaVar = rh5Var2.g0;
        boaVar.s = rabVar;
        boaVar.f();
        this.n.i1(0, pg0.g(gl.m) + gl.M(48.0f) + Y(), gl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        aub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(gl.o());
        this.w.setTextSize(1, 15.0f);
        aub.X(this.w, ctb.qf, getResourceProvider());
        this.w.setText(ve6.G(rabVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, uxe.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        aub.h(ctb.d7, this.resourceProvider, view);
        this.s.addView(view, uxe.a(-1.0f, 1.0f / gl.p, 55));
        this.h.addView(this.s, uxe.e(-1, 49, 87));
        this.e.addView(this.h, uxe.e(-1, -1, 119));
        jg7 jg7Var = new jg7(context, this.resourceProvider);
        this.r = jg7Var;
        int themedColor = getThemedColor(i);
        int i2 = ctb.i6;
        rf0 g0 = ctb.g0(themedColor, getThemedColor(i2));
        wtb M = aub.M(i);
        wtb M2 = aub.M(i2);
        ysb resourceProvider = getResourceProvider();
        jg7Var.setBackground(g0);
        aub.j(jg7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new td5(this, (byte) 8));
        a0(this.r.a(rabVar), false);
        this.r.b(di5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, uxe.e(-1, 48, 55));
        gl.w3(this.r, 0, Y(), 0, 0);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new og0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        kqa kqaVar2 = this.simpleActionBar;
        kqaVar2.setBackground(baseSimpleGlass.b(kqaVar2));
        Z(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wr1 wr1Var;
        if (i == nr7.A5) {
            Object obj = objArr[0];
            rab rabVar = this.d;
            if (obj == rabVar) {
                jg7 jg7Var = this.r;
                if (jg7Var != null) {
                    a0(jg7Var.a(rabVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(ve6.G(rabVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == nr7.I0 && (wr1Var = this.f) != null && wr1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            jg7 jg7Var2 = this.r;
            if (jg7Var2 != null) {
                jg7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        rab rabVar = this.d;
        arrayList.add(rabVar);
        nr7.f(this.currentAccount).b(this, nr7.A5);
        nr7.f(this.currentAccount).b(this, nr7.I0);
        rabVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        nr7.f(this.currentAccount).n(this, nr7.A5);
        nr7.f(this.currentAccount).n(this, nr7.I0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
