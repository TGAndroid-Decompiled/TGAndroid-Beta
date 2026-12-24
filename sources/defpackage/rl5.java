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
public final class rl5 extends e implements tw7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final mhb d;
    public b6 e;
    public ls1 f;
    public FrameLayout h;
    public ol5 n;
    public sk7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public rl5(String str, k0c k0cVar) {
        super(null);
        setResourceProvider(k0cVar);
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
        this.d = new mhb(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void a0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        hw1 hw1Var;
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
            ol5 ol5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            ol5Var.setScaleX(f2);
            ol5 ol5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            ol5Var2.setScaleY(f3);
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
            ls1 ls1Var = this.f;
            if (ls1Var != null && (hw1Var = ls1Var.a) != null && (cvVar = hw1Var.b4) != null) {
                cvVar.setScaleX(bm.V1(1.0f, 0.95f, this.F));
                this.f.a.b4.setScaleY(bm.V1(1.0f, 0.95f, this.F));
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
            ofFloat.addUpdateListener(new pl5(this, (byte) 1));
            this.G.addListener(new ql5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(a73.h);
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
        sk7 sk7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            sk7Var.setVisibility(i);
            sk7 sk7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -bm.M(48.0f);
            }
            sk7Var2.setTranslationY(f2);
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
        sk7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -bm.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new ync((byte) 22, this, z)).setDuration(320L);
        a73 a73Var = a73.h;
        duration.setInterpolator(a73Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new pl5(this, (byte) 0));
        this.y.addListener(new ql5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(a73Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        dxa dxaVar = this.simpleActionBar;
        String str = this.a;
        dxaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = p0c.X5;
        r1c.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, n6f.e(-1, -1, 119));
        bm.z3(this.e, 0, Z(), 0, 0);
        am5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ls1 ls1Var = new ls1(context, getParentLayout(), bundle, (byte) 1);
        ls1Var.h = false;
        this.f = ls1Var;
        this.e.addView(ls1Var, n6f.e(-1, -1, 119));
        ol5 ol5Var = new ol5(this, context, new cua(null), this, new Object(), this.resourceProvider);
        this.n = ol5Var;
        if (ol5Var.getSearchOptionsItem() != null) {
            r1c.s(this.n.getSearchOptionsItem(), p0c.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.f0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        ol5 ol5Var2 = this.n;
        mhb mhbVar = this.d;
        ol5Var2.H1 = mhbVar;
        tsa tsaVar = ol5Var2.P;
        tsaVar.s = mhbVar;
        tsaVar.f();
        this.n.o1(0, oh0.g(bm.m) + bm.M(48.0f) + Z(), bm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        r1c.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(bm.o());
        this.w.setTextSize(1, 15.0f);
        r1c.X(this.w, p0c.kf, getResourceProvider());
        this.w.setText(wi6.G(mhbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, n6f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        r1c.h(p0c.X6, this.resourceProvider, view);
        this.s.addView(view, n6f.a(-1.0f, 1.0f / bm.p, 55));
        this.h.addView(this.s, n6f.e(-1, 49, 87));
        this.e.addView(this.h, n6f.e(-1, -1, 119));
        sk7 sk7Var = new sk7(context, this.resourceProvider);
        this.r = sk7Var;
        int themedColor = getThemedColor(i);
        int i2 = p0c.c6;
        tx9 e0 = p0c.e0(themedColor, getThemedColor(i2));
        n1c M = r1c.M(i);
        n1c M2 = r1c.M(i2);
        k0c resourceProvider = getResourceProvider();
        sk7Var.setBackground(e0);
        r1c.j(sk7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new uf5(this, (byte) 12));
        b0(this.r.a(mhbVar), false);
        this.r.b(am5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, n6f.e(-1, 48, 55));
        bm.z3(this.r, 0, Z(), 0, 0);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new nh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        dxa dxaVar2 = this.simpleActionBar;
        dxaVar2.setBackground(baseSimpleGlass.b(dxaVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ls1 ls1Var;
        if (i == xw7.F5) {
            Object obj = objArr[0];
            mhb mhbVar = this.d;
            if (obj == mhbVar) {
                sk7 sk7Var = this.r;
                if (sk7Var != null) {
                    b0(sk7Var.a(mhbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(wi6.G(mhbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == xw7.K0 && (ls1Var = this.f) != null && ls1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            sk7 sk7Var2 = this.r;
            if (sk7Var2 != null) {
                sk7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fp2.h(p0c.v0(null, p0c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().Q1().I;
        mhb mhbVar = this.d;
        arrayList.add(mhbVar);
        xw7.f(this.currentAccount).b(this, xw7.F5);
        xw7.f(this.currentAccount).b(this, xw7.K0);
        mhbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().Q1().I.remove(this.d);
        xw7.f(this.currentAccount).n(this, xw7.F5);
        xw7.f(this.currentAccount).n(this, xw7.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
