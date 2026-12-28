package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class jp8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, tie {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final fo0 L;
    public final fo0 M;
    public final p00 a;
    public final zc b;
    public final kp8 c;
    public final yv1 d;
    public final FrameLayout.LayoutParams e;
    public final hua f;
    public lp8 h;
    public od2 n;
    public int r;
    public qo1 s;
    public final am8 w;
    public final am8 x;
    public final int y;

    public jp8(yv1 yv1Var, wie wieVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        e58 e58Var = new e58(this, (byte) 12);
        h63 h63Var = h63.h;
        this.L = new fo0(0, e58Var, h63Var, 380L, false);
        this.M = new fo0(0, new e58(this, (byte) 12), h63Var, 380L, false);
        this.d = yv1Var;
        this.y = yv1Var.getMessagesController().r4.Z.f();
        p00 p00Var = new p00(this, activity, wieVar, (byte) 1);
        this.a = p00Var;
        p00Var.setAllowTextEntitiesIntersection(true);
        cke.X(p00Var, aje.A6, wieVar);
        cke.G(p00Var, aje.Rc, wieVar);
        cke.D(p00Var, aje.B6, wieVar);
        p00Var.setHint(ki6.M0(2131746747, null));
        p00Var.setTextSize(1, 15.0f);
        p00Var.setMaxLines(Integer.MAX_VALUE);
        p00Var.setBackground(null);
        p00Var.setImeOptions(268435462);
        p00Var.setInputType(p00Var.getInputType() | 16384);
        p00Var.addTextChangedListener(new h25(this, (byte) 15));
        zc zcVar = new zc(activity, (byte) 7);
        this.b = zcVar;
        int i = aje.Ei;
        wu9 d0 = aje.d0(aje.u0(i, wieVar), 1, -1);
        yje M = cke.M(i);
        zcVar.setBackground(d0);
        cke.j(zcVar, d0, null, M, wieVar);
        cxh.a(zcVar);
        kp8 kp8Var = new kp8(getContext(), 36);
        this.c = kp8Var;
        wu9 d02 = aje.d0(aje.u0(i, wieVar), 1, -1);
        yje M2 = cke.M(i);
        kp8Var.setBackground(d02);
        cke.j(kp8Var, d02, null, M2, wieVar);
        kp8Var.setOnClickListener(new vy5(this, yv1Var, (byte) 26));
        cxh.a(kp8Var);
        hua huaVar = new hua(getContext());
        this.f = huaVar;
        huaVar.setTextSize(13);
        huaVar.setGravity(17);
        huaVar.setTranslationY(nm.M(44.0f));
        huaVar.setVisibility(8);
        am8 am8Var = new am8(activity, (byte) 2);
        this.x = am8Var;
        addView(am8Var, layoutParams);
        am8 am8Var2 = new am8(activity, (byte) 1);
        this.w = am8Var2;
        am8Var.addView(am8Var2, nqh.c(-2.0f, -1));
        am8Var2.addView(huaVar, nqh.e(54, 24, 53));
        am8Var2.addView(zcVar, nqh.e(44, 44, 51));
        am8Var2.addView(kp8Var, nqh.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        am8Var2.addView(p00Var, nqh.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        p00Var.setPadding(nm.M(5.0f), nm.M(11.0f), nm.M(5.0f), nm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.j7));
    }

    public lp8 getAttachedMedia() {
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
        ud2 ud2Var;
        ip8 ip8Var;
        od2 od2Var = this.n;
        if (od2Var != null) {
            int j1 = od2Var.getMessageObject().j1();
            if (this.n.isAttachedToWindow() && this.r == j1 && (ud2Var = this.n.A2) != null && (ip8Var = ud2Var.l) != null && ud2Var.s) {
                Rect bounds = ip8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                od2 od2Var2 = this.n;
                int[] iArr = this.H;
                od2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                am8 am8Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    am8Var.setLayoutParams(layoutParams);
                }
                am8Var.setTranslationX(rect.left);
                am8Var.setTranslationY(nm.M(0.66f) + rect.top);
                return true;
            }
            qo1 qo1Var = this.s;
            if (qo1Var != null) {
                qo1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(od2 od2Var) {
        this.n = od2Var;
        this.r = od2Var.getMessageObject().j1();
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
            hua huaVar = this.f;
            if (huaVar != null && (yv1Var = this.d) != null) {
                huaVar.setTextColor(ro2.f(this.M.e, aje.u0(aje.u6, yv1Var.getResourceProvider()), aje.u0(aje.j7, yv1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
