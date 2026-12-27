package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class tx8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, hrd {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final bp0 L;
    public final bp0 M;
    public final e10 a;
    public final dd b;
    public final ux8 c;
    public final rx1 d;
    public final FrameLayout.LayoutParams e;
    public final i5b f;
    public vx8 h;
    public wf2 n;
    public int r;
    public bq1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public tx8(rx1 rx1Var, krd krdVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        ha8 ha8Var = new ha8(this, (byte) 14);
        d93 d93Var = d93.h;
        this.L = new bp0(0, ha8Var, d93Var, 380L, false);
        this.M = new bp0(0, new ha8(this, (byte) 14), d93Var, 380L, false);
        this.d = rx1Var;
        this.y = rx1Var.getMessagesController().r4.a0.f();
        e10 e10Var = new e10(this, activity, krdVar, (byte) 1);
        this.a = e10Var;
        e10Var.setAllowTextEntitiesIntersection(true);
        qsd.X(e10Var, ord.A6, krdVar);
        qsd.G(e10Var, ord.Rc, krdVar);
        qsd.D(e10Var, ord.B6, krdVar);
        e10Var.setHint(qo6.M0(2131746747, null));
        e10Var.setTextSize(1, 15.0f);
        e10Var.setMaxLines(Integer.MAX_VALUE);
        e10Var.setBackground(null);
        e10Var.setImeOptions(268435462);
        e10Var.setInputType(e10Var.getInputType() | 16384);
        e10Var.addTextChangedListener(new is6(this, (byte) 10));
        dd ddVar = new dd(activity);
        this.b = ddVar;
        int i = ord.Ei;
        e4a d0 = ord.d0(ord.u0(i, krdVar), 1, -1);
        msd M = qsd.M(i);
        ddVar.setBackground(d0);
        qsd.j(ddVar, d0, null, M, krdVar);
        m6h.a(ddVar);
        ux8 ux8Var = new ux8(getContext(), 36);
        this.c = ux8Var;
        e4a d02 = ord.d0(ord.u0(i, krdVar), 1, -1);
        msd M2 = qsd.M(i);
        ux8Var.setBackground(d02);
        qsd.j(ux8Var, d02, null, M2, krdVar);
        ux8Var.setOnClickListener(new j46(this, rx1Var, (byte) 26));
        m6h.a(ux8Var);
        i5b i5bVar = new i5b(getContext());
        this.f = i5bVar;
        i5bVar.setTextSize(13);
        i5bVar.setGravity(17);
        i5bVar.setTranslationY(an.M(44.0f));
        i5bVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 29);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 28);
        this.w = b6Var2;
        b6Var.addView(b6Var2, tzg.c(-2.0f, -1));
        b6Var2.addView(i5bVar, tzg.e(54, 24, 53));
        b6Var2.addView(ddVar, tzg.e(44, 44, 51));
        b6Var2.addView(ux8Var, tzg.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(e10Var, tzg.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        e10Var.setPadding(an.M(5.0f), an.M(11.0f), an.M(5.0f), an.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.j7));
    }

    public vx8 getAttachedMedia() {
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
        cg2 cg2Var;
        sx8 sx8Var;
        wf2 wf2Var = this.n;
        if (wf2Var != null) {
            int i1 = wf2Var.getMessageObject().i1();
            if (this.n.isAttachedToWindow() && this.r == i1 && (cg2Var = this.n.A2) != null && (sx8Var = cg2Var.l) != null && cg2Var.s) {
                Rect bounds = sx8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                wf2 wf2Var2 = this.n;
                int[] iArr = this.H;
                wf2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(an.M(0.66f) + rect.top);
                return true;
            }
            bq1 bq1Var = this.s;
            if (bq1Var != null) {
                bq1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(wf2 wf2Var) {
        this.n = wf2Var;
        this.r = wf2Var.getMessageObject().i1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            dd ddVar = this.b;
            ((Drawable) ddVar.b).setColorFilter(porterDuffColorFilter);
            ((Drawable) ddVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            e10 e10Var = this.a;
            e10Var.setCursorColor(i);
            e10Var.setHandlesColor(i);
            e10Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        rx1 rx1Var;
        try {
            i5b i5bVar = this.f;
            if (i5bVar != null && (rx1Var = this.d) != null) {
                i5bVar.setTextColor(gr2.f(this.M.e, ord.u0(ord.u6, rx1Var.getResourceProvider()), ord.u0(ord.j7, rx1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
