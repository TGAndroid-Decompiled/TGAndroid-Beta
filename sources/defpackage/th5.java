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
public final class th5 extends e implements kr7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final sab d;
    public b6 e;
    public wr1 f;
    public FrameLayout h;
    public qh5 n;
    public ig7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public th5(String str, atb atbVar) {
        super(null);
        setResourceProvider(atbVar);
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
        this.d = new sab(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void a0(boolean z, boolean z2) {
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
            qh5 qh5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            qh5Var.setScaleX(f2);
            qh5 qh5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            qh5Var2.setScaleY(f3);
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
            ofFloat.addUpdateListener(new rh5(this, (byte) 1));
            this.G.addListener(new sh5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(q53.h);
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
        ig7 ig7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            ig7Var.setVisibility(i);
            ig7 ig7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -gl.M(48.0f);
            }
            ig7Var2.setTranslationY(f2);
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
        ig7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -gl.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new cgc((byte) 22, this, z)).setDuration(320L);
        q53 q53Var = q53.h;
        duration.setInterpolator(q53Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new rh5(this, (byte) 0));
        this.y.addListener(new sh5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(q53Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        lqa lqaVar = this.simpleActionBar;
        String str = this.a;
        lqaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = etb.d6;
        cub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, vxe.e(-1, -1, 119));
        gl.w3(this.e, 0, Z(), 0, 0);
        ci5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        wr1 wr1Var = new wr1(context, getParentLayout(), bundle, (byte) 1);
        wr1Var.h = false;
        this.f = wr1Var;
        this.e.addView(wr1Var, vxe.e(-1, -1, 119));
        qh5 qh5Var = new qh5(this, context, new xna(null), this, new Object(), this.resourceProvider);
        this.n = qh5Var;
        if (qh5Var.getSearchOptionsItem() != null) {
            cub.s(this.n.getSearchOptionsItem(), etb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        qh5 qh5Var2 = this.n;
        sab sabVar = this.d;
        qh5Var2.X1 = sabVar;
        oma omaVar = qh5Var2.f0;
        omaVar.s = sabVar;
        omaVar.f();
        coa coaVar = qh5Var2.g0;
        coaVar.s = sabVar;
        coaVar.f();
        this.n.i1(0, pg0.g(gl.m) + gl.M(48.0f) + Z(), gl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, vxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        cub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(gl.o());
        this.w.setTextSize(1, 15.0f);
        cub.X(this.w, etb.qf, getResourceProvider());
        this.w.setText(ue6.G(sabVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, vxe.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        cub.h(etb.d7, this.resourceProvider, view);
        this.s.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 55));
        this.h.addView(this.s, vxe.e(-1, 49, 87));
        this.e.addView(this.h, vxe.e(-1, -1, 119));
        ig7 ig7Var = new ig7(context, this.resourceProvider);
        this.r = ig7Var;
        int themedColor = getThemedColor(i);
        int i2 = etb.i6;
        rf0 g0 = etb.g0(themedColor, getThemedColor(i2));
        ytb M = cub.M(i);
        ytb M2 = cub.M(i2);
        atb resourceProvider = getResourceProvider();
        ig7Var.setBackground(g0);
        cub.j(ig7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new sd5(this, (byte) 8));
        b0(this.r.a(sabVar), false);
        this.r.b(ci5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, vxe.e(-1, 48, 55));
        gl.w3(this.r, 0, Z(), 0, 0);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new og0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        lqa lqaVar2 = this.simpleActionBar;
        lqaVar2.setBackground(baseSimpleGlass.b(lqaVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wr1 wr1Var;
        if (i == or7.A5) {
            Object obj = objArr[0];
            sab sabVar = this.d;
            if (obj == sabVar) {
                ig7 ig7Var = this.r;
                if (ig7Var != null) {
                    b0(ig7Var.a(sabVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(ue6.G(sabVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == or7.I0 && (wr1Var = this.f) != null && wr1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            ig7 ig7Var2 = this.r;
            if (ig7Var2 != null) {
                ig7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(etb.w0(null, etb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        sab sabVar = this.d;
        arrayList.add(sabVar);
        or7.f(this.currentAccount).b(this, or7.A5);
        or7.f(this.currentAccount).b(this, or7.I0);
        sabVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        or7.f(this.currentAccount).n(this, or7.A5);
        or7.f(this.currentAccount).n(this, or7.I0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
