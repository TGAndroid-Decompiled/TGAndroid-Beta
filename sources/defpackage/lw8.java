package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class lw8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, c6c {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final fo0 L;
    public final fo0 M;
    public final g00 a;
    public final dt1 b;
    public final mw8 c;
    public final zw1 d;
    public final FrameLayout.LayoutParams e;
    public final t3b f;
    public nw8 h;
    public bf2 n;
    public int r;
    public jp1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public lw8(zw1 zw1Var, f6c f6cVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        td8 td8Var = new td8(this, (byte) 10);
        i83 i83Var = i83.h;
        this.L = new fo0(0, td8Var, i83Var, 380L, false);
        this.M = new fo0(0, new td8(this, (byte) 10), i83Var, 380L, false);
        this.d = zw1Var;
        this.y = zw1Var.getMessagesController().q4.W.f();
        g00 g00Var = new g00(this, activity, f6cVar, (byte) 1);
        this.a = g00Var;
        g00Var.setAllowTextEntitiesIntersection(true);
        m7c.X(g00Var, j6c.A6, f6cVar);
        m7c.G(g00Var, j6c.Rc, f6cVar);
        m7c.D(g00Var, j6c.B6, f6cVar);
        g00Var.setHint(on6.M0(2131746789, null));
        g00Var.setTextSize(1, 15.0f);
        g00Var.setMaxLines(Integer.MAX_VALUE);
        g00Var.setBackground(null);
        g00Var.setImeOptions(268435462);
        g00Var.setInputType(g00Var.getInputType() | 16384);
        g00Var.addTextChangedListener(new xr6(this, (byte) 9));
        dt1 dt1Var = new dt1(activity);
        this.b = dt1Var;
        int i = j6c.Ei;
        w2a c0 = j6c.c0(j6c.u0(i, f6cVar), 1, -1);
        i7c M = m7c.M(i);
        dt1Var.setBackground(c0);
        m7c.j(dt1Var, c0, null, M, f6cVar);
        nkf.a(dt1Var);
        mw8 mw8Var = new mw8(getContext(), 36);
        this.c = mw8Var;
        w2a c02 = j6c.c0(j6c.u0(i, f6cVar), 1, -1);
        i7c M2 = m7c.M(i);
        mw8Var.setBackground(c02);
        m7c.j(mw8Var, c02, null, M2, f6cVar);
        mw8Var.setOnClickListener(new k36(this, zw1Var, (byte) 26));
        nkf.a(mw8Var);
        t3b t3bVar = new t3b(getContext());
        this.f = t3bVar;
        t3bVar.setTextSize(13);
        t3bVar.setGravity(17);
        t3bVar.setTranslationY(cm.M(44.0f));
        t3bVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, zdf.c(-2.0f, -1));
        b6Var2.addView(t3bVar, zdf.e(54, 24, 53));
        b6Var2.addView(dt1Var, zdf.e(44, 44, 51));
        b6Var2.addView(mw8Var, zdf.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(g00Var, zdf.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        g00Var.setPadding(cm.M(5.0f), cm.M(11.0f), cm.M(5.0f), cm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.j7));
    }

    public nw8 getAttachedMedia() {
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
        hf2 hf2Var;
        kw8 kw8Var;
        bf2 bf2Var = this.n;
        if (bf2Var != null) {
            int f1 = bf2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (hf2Var = this.n.A2) != null && (kw8Var = hf2Var.l) != null && hf2Var.s) {
                Rect bounds = kw8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                bf2 bf2Var2 = this.n;
                int[] iArr = this.H;
                bf2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(cm.M(0.66f) + rect.top);
                return true;
            }
            jp1 jp1Var = this.s;
            if (jp1Var != null) {
                jp1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(bf2 bf2Var) {
        this.n = bf2Var;
        this.r = bf2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            dt1 dt1Var = this.b;
            ((Drawable) dt1Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) dt1Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            g00 g00Var = this.a;
            g00Var.setCursorColor(i);
            g00Var.setHandlesColor(i);
            g00Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        zw1 zw1Var;
        try {
            t3b t3bVar = this.f;
            if (t3bVar != null && (zw1Var = this.d) != null) {
                t3bVar.setTextColor(lq2.f(this.M.e, j6c.u0(j6c.u6, zw1Var.getResourceProvider()), j6c.u0(j6c.j7, zw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
