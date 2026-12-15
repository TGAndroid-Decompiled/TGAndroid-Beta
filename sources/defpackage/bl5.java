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
public final class bl5 extends e implements kv7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final mfb d;
    public b6 e;
    public ss1 f;
    public FrameLayout h;
    public yk5 n;
    public lj7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public bl5(String str, rxb rxbVar) {
        super(null);
        setResourceProvider(rxbVar);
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
        this.d = new mfb(this.currentAccount, this.c, trim);
    }

    public final int a0() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void b0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        ow1 ow1Var;
        cv cvVar;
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
            yk5 yk5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            yk5Var.setScaleX(f2);
            yk5 yk5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            yk5Var2.setScaleY(f3);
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
            ss1 ss1Var = this.f;
            if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                cvVar.setScaleX(bm.U1(1.0f, 0.95f, this.F));
                this.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, this.F));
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
            ofFloat.addUpdateListener(new zk5(this, (byte) 1));
            this.G.addListener(new al5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(f73.h);
            this.G.start();
        }
    }

    public final void c0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        lj7 lj7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            lj7Var.setVisibility(i);
            lj7 lj7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -bm.M(48.0f);
            }
            lj7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = bm.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = bm.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        lj7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -bm.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new vkc((byte) 22, this, z)).setDuration(320L);
        f73 f73Var = f73.h;
        duration.setInterpolator(f73Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new zk5(this, (byte) 0));
        this.y.addListener(new al5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(f73Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        yua yuaVar = this.simpleActionBar;
        String str = this.a;
        yuaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = vxb.X5;
        xyb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, x2f.e(-1, -1, 119));
        bm.y3(this.e, 0, a0(), 0, 0);
        kl5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ss1 ss1Var = new ss1(context, getParentLayout(), bundle, (byte) 1);
        ss1Var.h = false;
        this.f = ss1Var;
        this.e.addView(ss1Var, x2f.e(-1, -1, 119));
        yk5 yk5Var = new yk5(this, context, new fsa(null), this, new Object(), this.resourceProvider);
        this.n = yk5Var;
        if (yk5Var.getSearchOptionsItem() != null) {
            xyb.s(this.n.getSearchOptionsItem(), vxb.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        yk5 yk5Var2 = this.n;
        mfb mfbVar = this.d;
        yk5Var2.Z1 = mfbVar;
        vqa vqaVar = yk5Var2.f0;
        vqaVar.s = mfbVar;
        vqaVar.f();
        ksa ksaVar = yk5Var2.g0;
        ksaVar.s = mfbVar;
        ksaVar.f();
        this.n.m1(0, oh0.g(bm.m) + bm.M(48.0f) + a0(), bm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, x2f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        xyb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(bm.o());
        this.w.setTextSize(1, 15.0f);
        xyb.X(this.w, vxb.kf, getResourceProvider());
        this.w.setText(fi6.G(mfbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, x2f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        xyb.h(vxb.X6, this.resourceProvider, view);
        this.s.addView(view, x2f.a(-1.0f, 1.0f / bm.p, 55));
        this.h.addView(this.s, x2f.e(-1, 49, 87));
        this.e.addView(this.h, x2f.e(-1, -1, 119));
        lj7 lj7Var = new lj7(context, this.resourceProvider);
        this.r = lj7Var;
        int themedColor = getThemedColor(i);
        int i2 = vxb.c6;
        tv9 d0 = vxb.d0(themedColor, getThemedColor(i2));
        tyb M = xyb.M(i);
        tyb M2 = xyb.M(i2);
        rxb resourceProvider = getResourceProvider();
        lj7Var.setBackground(d0);
        xyb.j(lj7Var, d0, M, M2, resourceProvider);
        this.r.setOnClickListener(new og5(this, (byte) 11));
        c0(this.r.a(mfbVar), false);
        this.r.b(kl5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, x2f.e(-1, 48, 55));
        bm.y3(this.r, 0, a0(), 0, 0);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new nh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        yua yuaVar2 = this.simpleActionBar;
        yuaVar2.setBackground(baseSimpleGlass.b(yuaVar2));
        b0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ss1 ss1Var;
        if (i == ov7.C5) {
            Object obj = objArr[0];
            mfb mfbVar = this.d;
            if (obj == mfbVar) {
                lj7 lj7Var = this.r;
                if (lj7Var != null) {
                    c0(lj7Var.a(mfbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(fi6.G(mfbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == ov7.K0 && (ss1Var = this.f) != null && ss1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            lj7 lj7Var2 = this.r;
            if (lj7Var2 != null) {
                lj7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(vxb.v0(null, vxb.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        mfb mfbVar = this.d;
        arrayList.add(mfbVar);
        ov7.f(this.currentAccount).b(this, ov7.C5);
        ov7.f(this.currentAccount).b(this, ov7.K0);
        mfbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        ov7.f(this.currentAccount).n(this, ov7.C5);
        ov7.f(this.currentAccount).n(this, ov7.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
