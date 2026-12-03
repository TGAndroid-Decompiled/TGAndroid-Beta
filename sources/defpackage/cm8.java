package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class cm8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, otb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final cn0 I;
    public final cn0 J;
    public final oz a;
    public final no4 b;
    public final dm8 c;
    public final bw1 d;
    public final FrameLayout.LayoutParams e;
    public final tra f;
    public em8 h;
    public ld2 n;
    public int r;
    public ho1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public cm8(bw1 bw1Var, rtb rtbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        h48 h48Var = new h48(this, (byte) 8);
        j63 j63Var = j63.h;
        this.I = new cn0(0, h48Var, j63Var, 380L, false);
        this.J = new cn0(0, new h48(this, (byte) 8), j63Var, 380L, false);
        this.d = bw1Var;
        this.y = bw1Var.getMessagesController().l4.U.f();
        oz ozVar = new oz(this, activity, rtbVar, (byte) 1);
        this.a = ozVar;
        ozVar.setAllowTextEntitiesIntersection(true);
        uub.X(ozVar, wtb.G6, rtbVar);
        uub.G(ozVar, wtb.Xc, rtbVar);
        uub.D(ozVar, wtb.H6, rtbVar);
        ozVar.setHint(of6.M0(2131746897, null));
        ozVar.setTextSize(1, 15.0f);
        ozVar.setMaxLines(Integer.MAX_VALUE);
        ozVar.setBackground(null);
        ozVar.setImeOptions(268435462);
        ozVar.setInputType(ozVar.getInputType() | 16384);
        ozVar.addTextChangedListener(new ol6(this, (byte) 7));
        no4 no4Var = new no4(activity);
        this.b = no4Var;
        int i = wtb.Mi;
        eg0 f0 = wtb.f0(wtb.v0(i, rtbVar), 1, -1);
        qub M = uub.M(i);
        no4Var.setBackground(f0);
        uub.j(no4Var, f0, null, M, rtbVar);
        d5f.a(no4Var);
        dm8 dm8Var = new dm8(getContext(), 36);
        this.c = dm8Var;
        eg0 f02 = wtb.f0(wtb.v0(i, rtbVar), 1, -1);
        qub M2 = uub.M(i);
        dm8Var.setBackground(f02);
        uub.j(dm8Var, f02, null, M2, rtbVar);
        dm8Var.setOnClickListener(new qz5(this, bw1Var, (byte) 23));
        d5f.a(dm8Var);
        tra traVar = new tra(getContext());
        this.f = traVar;
        traVar.setTextSize(13);
        traVar.setGravity(17);
        traVar.setTranslationY(ol.M(44.0f));
        traVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, sye.c(-2.0f, -1));
        b6Var2.addView(traVar, sye.e(54, 24, 53));
        b6Var2.addView(no4Var, sye.e(44, 44, 51));
        b6Var2.addView(dm8Var, sye.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(ozVar, sye.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        ozVar.setPadding(ol.M(5.0f), ol.M(11.0f), ol.M(5.0f), ol.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.p7));
    }

    public em8 getAttachedMedia() {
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
        rd2 rd2Var;
        bm8 bm8Var;
        ld2 ld2Var = this.n;
        if (ld2Var != null) {
            int e1 = ld2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (rd2Var = this.n.x2) != null && (bm8Var = rd2Var.l) != null && rd2Var.s) {
                Rect bounds = bm8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                ld2 ld2Var2 = this.n;
                int[] iArr = this.E;
                ld2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(ol.M(0.66f) + rect.top);
                return true;
            }
            ho1 ho1Var = this.s;
            if (ho1Var != null) {
                ho1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(ld2 ld2Var) {
        this.n = ld2Var;
        this.r = ld2Var.getMessageObject().e1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            no4 no4Var = this.b;
            ((Drawable) no4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) no4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            oz ozVar = this.a;
            ozVar.setCursorColor(i);
            ozVar.setHandlesColor(i);
            ozVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        bw1 bw1Var;
        try {
            tra traVar = this.f;
            if (traVar != null && (bw1Var = this.d) != null) {
                traVar.setTextColor(lo2.f(this.J.e, wtb.v0(wtb.A6, bw1Var.getResourceProvider()), wtb.v0(wtb.p7, bw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
