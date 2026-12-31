package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class hm8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, tue {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final zn0 L;
    public final zn0 M;
    public final l00 a;
    public final bd b;
    public final im8 c;
    public final wu1 d;
    public final FrameLayout.LayoutParams e;
    public final kpa f;
    public jm8 h;
    public hc2 n;
    public int r;
    public zn1 s;
    public final yi8 w;
    public final yi8 x;
    public final int y;

    public hm8(wu1 wu1Var, wue wueVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        kv7 kv7Var = new kv7(this, (byte) 18);
        t43 t43Var = t43.h;
        this.L = new zn0(0, kv7Var, t43Var, 380L, false);
        this.M = new zn0(0, new kv7(this, (byte) 18), t43Var, 380L, false);
        this.d = wu1Var;
        this.y = wu1Var.getMessagesController().r4.a0.f();
        l00 l00Var = new l00(this, activity, wueVar, (byte) 1);
        this.a = l00Var;
        l00Var.setAllowTextEntitiesIntersection(true);
        bwe.X(l00Var, ave.A6, wueVar);
        bwe.G(l00Var, ave.Rc, wueVar);
        bwe.D(l00Var, ave.B6, wueVar);
        l00Var.setHint(rf6.M0(2131746714, null));
        l00Var.setTextSize(1, 15.0f);
        l00Var.setMaxLines(Integer.MAX_VALUE);
        l00Var.setBackground(null);
        l00Var.setImeOptions(268435462);
        l00Var.setInputType(l00Var.getInputType() | 16384);
        l00Var.addTextChangedListener(new ez4(this, (byte) 19));
        bd bdVar = new bd(activity, (byte) 8);
        this.b = bdVar;
        int i = ave.Ei;
        rq9 d0 = ave.d0(ave.u0(i, wueVar), 1, -1);
        xve M = bwe.M(i);
        bdVar.setBackground(d0);
        bwe.j(bdVar, d0, null, M, wueVar);
        u8i.a(bdVar);
        im8 im8Var = new im8(getContext(), 36);
        this.c = im8Var;
        rq9 d02 = ave.d0(ave.u0(i, wueVar), 1, -1);
        xve M2 = bwe.M(i);
        im8Var.setBackground(d02);
        bwe.j(im8Var, d02, null, M2, wueVar);
        im8Var.setOnClickListener(new kx5(this, wu1Var, (byte) 25));
        u8i.a(im8Var);
        kpa kpaVar = new kpa(getContext());
        this.f = kpaVar;
        kpaVar.setTextSize(13);
        kpaVar.setGravity(17);
        kpaVar.setTranslationY(pm.M(44.0f));
        kpaVar.setVisibility(8);
        yi8 yi8Var = new yi8(activity, (byte) 2);
        this.x = yi8Var;
        addView(yi8Var, layoutParams);
        yi8 yi8Var2 = new yi8(activity, (byte) 1);
        this.w = yi8Var2;
        yi8Var.addView(yi8Var2, g2i.c(-2.0f, -1));
        yi8Var2.addView(kpaVar, g2i.e(54, 24, 53));
        yi8Var2.addView(bdVar, g2i.e(44, 44, 51));
        yi8Var2.addView(im8Var, g2i.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        yi8Var2.addView(l00Var, g2i.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        l00Var.setPadding(pm.M(5.0f), pm.M(11.0f), pm.M(5.0f), pm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.j7));
    }

    public jm8 getAttachedMedia() {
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
        mc2 mc2Var;
        gm8 gm8Var;
        hc2 hc2Var = this.n;
        if (hc2Var != null) {
            int j1 = hc2Var.getMessageObject().j1();
            if (this.n.isAttachedToWindow() && this.r == j1 && (mc2Var = this.n.A2) != null && (gm8Var = mc2Var.l) != null && mc2Var.s) {
                Rect bounds = gm8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                hc2 hc2Var2 = this.n;
                int[] iArr = this.H;
                hc2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                yi8 yi8Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    yi8Var.setLayoutParams(layoutParams);
                }
                yi8Var.setTranslationX(rect.left);
                yi8Var.setTranslationY(pm.M(0.66f) + rect.top);
                return true;
            }
            zn1 zn1Var = this.s;
            if (zn1Var != null) {
                zn1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(hc2 hc2Var) {
        this.n = hc2Var;
        this.r = hc2Var.getMessageObject().j1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            bd bdVar = this.b;
            ((Drawable) bdVar.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) bdVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            l00 l00Var = this.a;
            l00Var.setCursorColor(i);
            l00Var.setHandlesColor(i);
            l00Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        wu1 wu1Var;
        try {
            kpa kpaVar = this.f;
            if (kpaVar != null && (wu1Var = this.d) != null) {
                kpaVar.setTextColor(en2.f(this.M.e, ave.u0(ave.u6, wu1Var.getResourceProvider()), ave.u0(ave.j7, wu1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
