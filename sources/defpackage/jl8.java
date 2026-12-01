package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class jl8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, ssb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final qm0 I;
    public final qm0 J;
    public final bz a;
    public final un4 b;
    public final kl8 c;
    public final ov1 d;
    public final FrameLayout.LayoutParams e;
    public final ara f;
    public ll8 h;
    public yc2 n;
    public int r;
    public un1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public jl8(ov1 ov1Var, vsb vsbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        a38 a38Var = new a38(this, (byte) 9);
        q53 q53Var = q53.h;
        this.I = new qm0(0, a38Var, q53Var, 380L, false);
        this.J = new qm0(0, new a38(this, (byte) 9), q53Var, 380L, false);
        this.d = ov1Var;
        this.y = ov1Var.getMessagesController().l4.T.f();
        bz bzVar = new bz(this, activity, vsbVar, (byte) 1);
        this.a = bzVar;
        bzVar.setAllowTextEntitiesIntersection(true);
        xtb.X(bzVar, zsb.G6, vsbVar);
        xtb.G(bzVar, zsb.Xc, vsbVar);
        xtb.D(bzVar, zsb.H6, vsbVar);
        bzVar.setHint(ue6.M0(2131746902, null));
        bzVar.setTextSize(1, 15.0f);
        bzVar.setMaxLines(Integer.MAX_VALUE);
        bzVar.setBackground(null);
        bzVar.setImeOptions(268435462);
        bzVar.setInputType(bzVar.getInputType() | 16384);
        bzVar.addTextChangedListener(new uk6(this, (byte) 7));
        un4 un4Var = new un4(activity);
        this.b = un4Var;
        int i = zsb.Mi;
        rf0 f0 = zsb.f0(zsb.v0(i, vsbVar), 1, -1);
        ttb M = xtb.M(i);
        un4Var.setBackground(f0);
        xtb.j(un4Var, f0, null, M, vsbVar);
        c4f.a(un4Var);
        kl8 kl8Var = new kl8(getContext(), 36);
        this.c = kl8Var;
        rf0 f02 = zsb.f0(zsb.v0(i, vsbVar), 1, -1);
        ttb M2 = xtb.M(i);
        kl8Var.setBackground(f02);
        xtb.j(kl8Var, f02, null, M2, vsbVar);
        kl8Var.setOnClickListener(new wy5(this, ov1Var, (byte) 23));
        c4f.a(kl8Var);
        ara araVar = new ara(getContext());
        this.f = araVar;
        araVar.setTextSize(13);
        araVar.setGravity(17);
        araVar.setTranslationY(gl.M(44.0f));
        araVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, rxe.c(-2.0f, -1));
        b6Var2.addView(araVar, rxe.e(54, 24, 53));
        b6Var2.addView(un4Var, rxe.e(44, 44, 51));
        b6Var2.addView(kl8Var, rxe.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(bzVar, rxe.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        bzVar.setPadding(gl.M(5.0f), gl.M(11.0f), gl.M(5.0f), gl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.p7));
    }

    public ll8 getAttachedMedia() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.G = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.G;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.G.removeOnPreDrawListener(this);
        }
        this.G = null;
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onPreDraw() {
        ed2 ed2Var;
        il8 il8Var;
        yc2 yc2Var = this.n;
        if (yc2Var != null) {
            int e1 = yc2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (ed2Var = this.n.x2) != null && (il8Var = ed2Var.l) != null && ed2Var.s) {
                Rect bounds = il8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                yc2 yc2Var2 = this.n;
                int[] iArr = this.E;
                yc2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                b6 b6Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    b6Var.setLayoutParams(layoutParams);
                }
                b6Var.setTranslationX(rect.left);
                b6Var.setTranslationY(gl.M(0.66f) + rect.top);
                return true;
            }
            un1 un1Var = this.s;
            if (un1Var != null) {
                un1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(yc2 yc2Var) {
        this.n = yc2Var;
        this.r = yc2Var.getMessageObject().e1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            un4 un4Var = this.b;
            ((Drawable) un4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) un4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            bz bzVar = this.a;
            bzVar.setCursorColor(i);
            bzVar.setHandlesColor(i);
            bzVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        ov1 ov1Var;
        try {
            ara araVar = this.f;
            if (araVar != null && (ov1Var = this.d) != null) {
                araVar.setTextColor(yn2.f(this.J.e, zsb.v0(zsb.A6, ov1Var.getResourceProvider()), zsb.v0(zsb.p7, ov1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
