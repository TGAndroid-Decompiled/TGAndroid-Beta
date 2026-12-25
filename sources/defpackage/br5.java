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
public final class br5 extends e implements r28 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final iob d;
    public b6 e;
    public fu1 f;
    public FrameLayout h;
    public yq5 n;
    public fq7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public br5(String str, z6c z6cVar) {
        super(null);
        setResourceProvider(z6cVar);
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
        this.d = new iob(this.currentAccount, this.c, trim);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        v3b v3bVar = this.simpleActionBar;
        String str = this.a;
        v3bVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = d7c.X5;
        f8c.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, eff.e(-1, -1, 119));
        cn.z3(this.e, 0, g0(), 0, 0);
        kr5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        fu1 fu1Var = new fu1(context, getParentLayout(), bundle, (byte) 1);
        fu1Var.h = false;
        this.f = fu1Var;
        this.e.addView(fu1Var, eff.e(-1, -1, 119));
        yq5 yq5Var = new yq5(this, context, new s0b(null), this, new Object(), this.resourceProvider);
        this.n = yq5Var;
        if (yq5Var.getSearchOptionsItem() != null) {
            f8c.s(this.n.getSearchOptionsItem(), d7c.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        yq5 yq5Var2 = this.n;
        iob iobVar = this.d;
        yq5Var2.K1 = iobVar;
        kza kzaVar = yq5Var2.S;
        kzaVar.s = iobVar;
        kzaVar.f();
        this.n.o1(0, zi0.g(cn.m) + cn.M(48.0f) + g0(), cn.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        f8c.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(cn.o());
        this.w.setTextSize(1, 15.0f);
        f8c.X(this.w, d7c.kf, getResourceProvider());
        this.w.setText(uo6.G(iobVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, eff.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        f8c.h(d7c.X6, this.resourceProvider, view);
        this.s.addView(view, eff.a(-1.0f, 1.0f / cn.p, 55));
        this.h.addView(this.s, eff.e(-1, 49, 87));
        this.e.addView(this.h, eff.e(-1, -1, 119));
        fq7 fq7Var = new fq7(context, this.resourceProvider);
        this.r = fq7Var;
        int themedColor = getThemedColor(i);
        int i2 = d7c.c6;
        k3a e0 = d7c.e0(themedColor, getThemedColor(i2));
        b8c M = f8c.M(i);
        b8c M2 = f8c.M(i2);
        z6c resourceProvider = getResourceProvider();
        fq7Var.setBackground(e0);
        f8c.j(fq7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new w75(this, (byte) 14));
        i0(this.r.a(iobVar), false);
        this.r.b(kr5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, eff.e(-1, 48, 55));
        cn.z3(this.r, 0, g0(), 0, 0);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new yi0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        v3b v3bVar2 = this.simpleActionBar;
        v3bVar2.setBackground(baseSimpleGlass.b(v3bVar2));
        h0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fu1 fu1Var;
        if (i == v28.G5) {
            Object obj = objArr[0];
            iob iobVar = this.d;
            if (obj == iobVar) {
                fq7 fq7Var = this.r;
                if (fq7Var != null) {
                    i0(fq7Var.a(iobVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(uo6.G(iobVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == v28.K0 && (fu1Var = this.f) != null && fu1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            fq7 fq7Var2 = this.r;
            if (fq7Var2 != null) {
                fq7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    public final int g0() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void h0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        ey1 ey1Var;
        ew ewVar;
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
            yq5 yq5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            yq5Var.setScaleX(f2);
            yq5 yq5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            yq5Var2.setScaleY(f3);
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
            fu1 fu1Var = this.f;
            if (fu1Var != null && (ey1Var = fu1Var.a) != null && (ewVar = ey1Var.e4) != null) {
                ewVar.setScaleX(cn.V1(1.0f, 0.95f, this.I));
                this.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, this.I));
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
            ofFloat.addUpdateListener(new zq5(this, (byte) 1));
            this.J.addListener(new ar5(this, z, (byte) 1));
            this.J.setDuration(320L);
            this.J.setInterpolator(k93.h);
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
        fq7 fq7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            fq7Var.setVisibility(i);
            fq7 fq7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -cn.M(48.0f);
            }
            fq7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = cn.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = cn.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        fq7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -cn.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new xuc((byte) 22, this, z)).setDuration(320L);
        k93 k93Var = k93.h;
        duration.setInterpolator(k93Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new zq5(this, (byte) 0));
        this.y.addListener(new ar5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(k93Var);
        this.y.start();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mr2.h(d7c.v0(null, d7c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        iob iobVar = this.d;
        arrayList.add(iobVar);
        v28.f(this.currentAccount).b(this, v28.G5);
        v28.f(this.currentAccount).b(this, v28.K0);
        iobVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        v28.f(this.currentAccount).n(this, v28.G5);
        v28.f(this.currentAccount).n(this, v28.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
