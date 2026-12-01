package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class nl8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, xsb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final qm0 I;
    public final qm0 J;
    public final bz a;
    public final un4 b;
    public final ol8 c;
    public final ov1 d;
    public final FrameLayout.LayoutParams e;
    public final era f;
    public pl8 h;
    public yc2 n;
    public int r;
    public un1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public nl8(ov1 ov1Var, atb atbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        s38 s38Var = new s38(this, (byte) 8);
        q53 q53Var = q53.h;
        this.I = new qm0(0, s38Var, q53Var, 380L, false);
        this.J = new qm0(0, new s38(this, (byte) 8), q53Var, 380L, false);
        this.d = ov1Var;
        this.y = ov1Var.getMessagesController().l4.T.f();
        bz bzVar = new bz(this, activity, atbVar, (byte) 1);
        this.a = bzVar;
        bzVar.setAllowTextEntitiesIntersection(true);
        cub.X(bzVar, etb.G6, atbVar);
        cub.G(bzVar, etb.Xc, atbVar);
        cub.D(bzVar, etb.H6, atbVar);
        bzVar.setHint(ue6.M0(2131746900, null));
        bzVar.setTextSize(1, 15.0f);
        bzVar.setMaxLines(Integer.MAX_VALUE);
        bzVar.setBackground(null);
        bzVar.setImeOptions(268435462);
        bzVar.setInputType(bzVar.getInputType() | 16384);
        bzVar.addTextChangedListener(new uk6(this, (byte) 7));
        un4 un4Var = new un4(activity);
        this.b = un4Var;
        int i = etb.Mi;
        rf0 f0 = etb.f0(etb.v0(i, atbVar), 1, -1);
        ytb M = cub.M(i);
        un4Var.setBackground(f0);
        cub.j(un4Var, f0, null, M, atbVar);
        g4f.a(un4Var);
        ol8 ol8Var = new ol8(getContext(), 36);
        this.c = ol8Var;
        rf0 f02 = etb.f0(etb.v0(i, atbVar), 1, -1);
        ytb M2 = cub.M(i);
        ol8Var.setBackground(f02);
        cub.j(ol8Var, f02, null, M2, atbVar);
        ol8Var.setOnClickListener(new wy5(this, ov1Var, (byte) 23));
        g4f.a(ol8Var);
        era eraVar = new era(getContext());
        this.f = eraVar;
        eraVar.setTextSize(13);
        eraVar.setGravity(17);
        eraVar.setTranslationY(gl.M(44.0f));
        eraVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, vxe.c(-2.0f, -1));
        b6Var2.addView(eraVar, vxe.e(54, 24, 53));
        b6Var2.addView(un4Var, vxe.e(44, 44, 51));
        b6Var2.addView(ol8Var, vxe.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(bzVar, vxe.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        bzVar.setPadding(gl.M(5.0f), gl.M(11.0f), gl.M(5.0f), gl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.p7));
    }

    public pl8 getAttachedMedia() {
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
        ml8 ml8Var;
        yc2 yc2Var = this.n;
        if (yc2Var != null) {
            int e1 = yc2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (ed2Var = this.n.x2) != null && (ml8Var = ed2Var.l) != null && ed2Var.s) {
                Rect bounds = ml8Var.getBounds();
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
            era eraVar = this.f;
            if (eraVar != null && (ov1Var = this.d) != null) {
                eraVar.setTextColor(yn2.f(this.J.e, etb.v0(etb.A6, ov1Var.getResourceProvider()), etb.v0(etb.p7, ov1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
