package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class br8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, rle {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final fo0 L;
    public final fo0 M;
    public final p00 a;
    public final zc b;
    public final cr8 c;
    public final yv1 d;
    public final FrameLayout.LayoutParams e;
    public final bwa f;
    public dr8 h;
    public pd2 n;
    public int r;
    public so1 s;
    public final sn8 w;
    public final sn8 x;
    public final int y;

    public br8(yv1 yv1Var, ule uleVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        c18 c18Var = new c18(this, (byte) 16);
        i63 i63Var = i63.h;
        this.L = new fo0(0, c18Var, i63Var, 380L, false);
        this.M = new fo0(0, new c18(this, (byte) 16), i63Var, 380L, false);
        this.d = yv1Var;
        this.y = yv1Var.getMessagesController().r4.a0.f();
        p00 p00Var = new p00(this, activity, uleVar, (byte) 1);
        this.a = p00Var;
        p00Var.setAllowTextEntitiesIntersection(true);
        ane.X(p00Var, yle.A6, uleVar);
        ane.G(p00Var, yle.Rc, uleVar);
        ane.D(p00Var, yle.B6, uleVar);
        p00Var.setHint(fj6.M0(2131746714, null));
        p00Var.setTextSize(1, 15.0f);
        p00Var.setMaxLines(Integer.MAX_VALUE);
        p00Var.setBackground(null);
        p00Var.setImeOptions(268435462);
        p00Var.setInputType(p00Var.getInputType() | 16384);
        p00Var.addTextChangedListener(new i25(this, (byte) 15));
        zc zcVar = new zc(activity, (byte) 7);
        this.b = zcVar;
        int i = yle.Ei;
        qw9 d0 = yle.d0(yle.u0(i, uleVar), 1, -1);
        wme M = ane.M(i);
        zcVar.setBackground(d0);
        ane.j(zcVar, d0, null, M, uleVar);
        u0i.a(zcVar);
        cr8 cr8Var = new cr8(getContext(), 36);
        this.c = cr8Var;
        qw9 d02 = yle.d0(yle.u0(i, uleVar), 1, -1);
        wme M2 = ane.M(i);
        cr8Var.setBackground(d02);
        ane.j(cr8Var, d02, null, M2, uleVar);
        cr8Var.setOnClickListener(new wy5(this, yv1Var, (byte) 26));
        u0i.a(cr8Var);
        bwa bwaVar = new bwa(getContext());
        this.f = bwaVar;
        bwaVar.setTextSize(13);
        bwaVar.setGravity(17);
        bwaVar.setTranslationY(nm.M(44.0f));
        bwaVar.setVisibility(8);
        sn8 sn8Var = new sn8(activity, (byte) 2);
        this.x = sn8Var;
        addView(sn8Var, layoutParams);
        sn8 sn8Var2 = new sn8(activity, (byte) 1);
        this.w = sn8Var2;
        sn8Var.addView(sn8Var2, euh.c(-2.0f, -1));
        sn8Var2.addView(bwaVar, euh.e(54, 24, 53));
        sn8Var2.addView(zcVar, euh.e(44, 44, 51));
        sn8Var2.addView(cr8Var, euh.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        sn8Var2.addView(p00Var, euh.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        p00Var.setPadding(nm.M(5.0f), nm.M(11.0f), nm.M(5.0f), nm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.j7));
    }

    public dr8 getAttachedMedia() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
        }
        this.J = null;
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onPreDraw() {
        vd2 vd2Var;
        ar8 ar8Var;
        pd2 pd2Var = this.n;
        if (pd2Var != null) {
            int j1 = pd2Var.getMessageObject().j1();
            if (this.n.isAttachedToWindow() && this.r == j1 && (vd2Var = this.n.A2) != null && (ar8Var = vd2Var.l) != null && vd2Var.s) {
                Rect bounds = ar8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                pd2 pd2Var2 = this.n;
                int[] iArr = this.H;
                pd2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                sn8 sn8Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    sn8Var.setLayoutParams(layoutParams);
                }
                sn8Var.setTranslationX(rect.left);
                sn8Var.setTranslationY(nm.M(0.66f) + rect.top);
                return true;
            }
            so1 so1Var = this.s;
            if (so1Var != null) {
                so1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(pd2 pd2Var) {
        this.n = pd2Var;
        this.r = pd2Var.getMessageObject().j1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            zc zcVar = this.b;
            ((Drawable) zcVar.b).setColorFilter(porterDuffColorFilter);
            ((Drawable) zcVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            p00 p00Var = this.a;
            p00Var.setCursorColor(i);
            p00Var.setHandlesColor(i);
            p00Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        yv1 yv1Var;
        try {
            bwa bwaVar = this.f;
            if (bwaVar != null && (yv1Var = this.d) != null) {
                bwaVar.setTextColor(so2.f(this.M.e, yle.u0(yle.u6, yv1Var.getResourceProvider()), yle.u0(yle.j7, yv1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
