package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ml8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, vsb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final qm0 I;
    public final qm0 J;
    public final bz a;
    public final vn4 b;
    public final nl8 c;
    public final ov1 d;
    public final FrameLayout.LayoutParams e;
    public final dra f;
    public ol8 h;
    public yc2 n;
    public int r;
    public un1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public ml8(ov1 ov1Var, ysb ysbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        d38 d38Var = new d38(this, (byte) 9);
        q53 q53Var = q53.h;
        this.I = new qm0(0, d38Var, q53Var, 380L, false);
        this.J = new qm0(0, new d38(this, (byte) 9), q53Var, 380L, false);
        this.d = ov1Var;
        this.y = ov1Var.getMessagesController().l4.T.f();
        bz bzVar = new bz(this, activity, ysbVar, (byte) 1);
        this.a = bzVar;
        bzVar.setAllowTextEntitiesIntersection(true);
        aub.X(bzVar, ctb.G6, ysbVar);
        aub.G(bzVar, ctb.Xc, ysbVar);
        aub.D(bzVar, ctb.H6, ysbVar);
        bzVar.setHint(ve6.M0(2131746902, null));
        bzVar.setTextSize(1, 15.0f);
        bzVar.setMaxLines(Integer.MAX_VALUE);
        bzVar.setBackground(null);
        bzVar.setImeOptions(268435462);
        bzVar.setInputType(bzVar.getInputType() | 16384);
        bzVar.addTextChangedListener(new vk6(this, (byte) 7));
        vn4 vn4Var = new vn4(activity);
        this.b = vn4Var;
        int i = ctb.Mi;
        rf0 f0 = ctb.f0(ctb.v0(i, ysbVar), 1, -1);
        wtb M = aub.M(i);
        vn4Var.setBackground(f0);
        aub.j(vn4Var, f0, null, M, ysbVar);
        f4f.a(vn4Var);
        nl8 nl8Var = new nl8(getContext(), 36);
        this.c = nl8Var;
        rf0 f02 = ctb.f0(ctb.v0(i, ysbVar), 1, -1);
        wtb M2 = aub.M(i);
        nl8Var.setBackground(f02);
        aub.j(nl8Var, f02, null, M2, ysbVar);
        nl8Var.setOnClickListener(new xy5(this, ov1Var, (byte) 23));
        f4f.a(nl8Var);
        dra draVar = new dra(getContext());
        this.f = draVar;
        draVar.setTextSize(13);
        draVar.setGravity(17);
        draVar.setTranslationY(gl.M(44.0f));
        draVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, uxe.c(-2.0f, -1));
        b6Var2.addView(draVar, uxe.e(54, 24, 53));
        b6Var2.addView(vn4Var, uxe.e(44, 44, 51));
        b6Var2.addView(nl8Var, uxe.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(bzVar, uxe.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        bzVar.setPadding(gl.M(5.0f), gl.M(11.0f), gl.M(5.0f), gl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.p7));
    }

    public ol8 getAttachedMedia() {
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
        ll8 ll8Var;
        yc2 yc2Var = this.n;
        if (yc2Var != null) {
            int e1 = yc2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (ed2Var = this.n.x2) != null && (ll8Var = ed2Var.l) != null && ed2Var.s) {
                Rect bounds = ll8Var.getBounds();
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
            vn4 vn4Var = this.b;
            ((Drawable) vn4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) vn4Var.d).setColorFilter(porterDuffColorFilter);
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
            dra draVar = this.f;
            if (draVar != null && (ov1Var = this.d) != null) {
                draVar.setTextColor(yn2.f(this.J.e, ctb.v0(ctb.A6, ov1Var.getResourceProvider()), ctb.v0(ctb.p7, ov1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
