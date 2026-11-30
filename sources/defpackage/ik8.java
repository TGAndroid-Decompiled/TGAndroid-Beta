package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ik8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, qrb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final fm0 I;
    public final fm0 J;
    public final py a;
    public final xm4 b;
    public final jk8 c;
    public final cv1 d;
    public final FrameLayout.LayoutParams e;
    public final xpa f;
    public kk8 h;
    public fc2 n;
    public int r;
    public in1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public ik8(cv1 cv1Var, trb trbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        o28 o28Var = new o28(this, (byte) 8);
        v43 v43Var = v43.h;
        this.I = new fm0(0, o28Var, v43Var, 380L, false);
        this.J = new fm0(0, new o28(this, (byte) 8), v43Var, 380L, false);
        this.d = cv1Var;
        this.y = cv1Var.getMessagesController().l4.T.f();
        py pyVar = new py(this, activity, trbVar, (byte) 1);
        this.a = pyVar;
        pyVar.setAllowTextEntitiesIntersection(true);
        vsb.X(pyVar, xrb.G6, trbVar);
        vsb.G(pyVar, xrb.Xc, trbVar);
        vsb.D(pyVar, xrb.H6, trbVar);
        pyVar.setHint(xd6.M0(2131746902, null));
        pyVar.setTextSize(1, 15.0f);
        pyVar.setMaxLines(Integer.MAX_VALUE);
        pyVar.setBackground(null);
        pyVar.setImeOptions(268435462);
        pyVar.setInputType(pyVar.getInputType() | 16384);
        pyVar.addTextChangedListener(new xj6(this, (byte) 7));
        xm4 xm4Var = new xm4(activity);
        this.b = xm4Var;
        int i = xrb.Mi;
        hf0 f0 = xrb.f0(xrb.v0(i, trbVar), 1, -1);
        rsb M = vsb.M(i);
        xm4Var.setBackground(f0);
        vsb.j(xm4Var, f0, null, M, trbVar);
        c3f.a(xm4Var);
        jk8 jk8Var = new jk8(getContext(), 36);
        this.c = jk8Var;
        hf0 f02 = xrb.f0(xrb.v0(i, trbVar), 1, -1);
        rsb M2 = vsb.M(i);
        jk8Var.setBackground(f02);
        vsb.j(jk8Var, f02, null, M2, trbVar);
        jk8Var.setOnClickListener(new yx5(this, cv1Var, (byte) 23));
        c3f.a(jk8Var);
        xpa xpaVar = new xpa(getContext());
        this.f = xpaVar;
        xpaVar.setTextSize(13);
        xpaVar.setGravity(17);
        xpaVar.setTranslationY(hl.M(44.0f));
        xpaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, rwe.c(-2.0f, -1));
        b6Var2.addView(xpaVar, rwe.e(54, 24, 53));
        b6Var2.addView(xm4Var, rwe.e(44, 44, 51));
        b6Var2.addView(jk8Var, rwe.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(pyVar, rwe.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        pyVar.setPadding(hl.M(5.0f), hl.M(11.0f), hl.M(5.0f), hl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.p7));
    }

    public kk8 getAttachedMedia() {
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
        lc2 lc2Var;
        gk8 gk8Var;
        fc2 fc2Var = this.n;
        if (fc2Var != null) {
            int e1 = fc2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (lc2Var = this.n.x2) != null && (gk8Var = lc2Var.l) != null && lc2Var.s) {
                Rect bounds = gk8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                fc2 fc2Var2 = this.n;
                int[] iArr = this.E;
                fc2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(hl.M(0.66f) + rect.top);
                return true;
            }
            in1 in1Var = this.s;
            if (in1Var != null) {
                in1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(fc2 fc2Var) {
        this.n = fc2Var;
        this.r = fc2Var.getMessageObject().e1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            xm4 xm4Var = this.b;
            ((Drawable) xm4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) xm4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            py pyVar = this.a;
            pyVar.setCursorColor(i);
            pyVar.setHandlesColor(i);
            pyVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        cv1 cv1Var;
        try {
            xpa xpaVar = this.f;
            if (xpaVar != null && (cv1Var = this.d) != null) {
                xpaVar.setTextColor(fn2.f(this.J.e, xrb.v0(xrb.A6, cv1Var.getResourceProvider()), xrb.v0(xrb.p7, cv1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
