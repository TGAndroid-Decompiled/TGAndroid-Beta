package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public class eoa extends FrameLayout implements v94, kp7, tqb, m47, yv5 {
    public final RectF A0;
    public int B0;
    public boolean C0;
    public float D0;
    public ImageView E;
    public View F;
    public boolean G;
    public final RectF H;
    public moa I;
    public CharSequence J;
    public CharSequence K;
    public boolean L;
    public boolean M;
    public jm0 N;
    public jm0 O;
    public jm0 P;
    public jm0 Q;
    public float R;
    public lm0 S;
    public om0 T;
    public bm0 U;
    public lm0 V;
    public jfc W;
    public final wqb a;
    public ooa a0;
    public final boa b;
    public r7 b0;
    public final zb8 c;
    public final fn0 c0;
    public loa d;
    public final fn0 d0;
    public loa e;
    public final fn0 e0;
    public jo f;
    public d6 f0;
    public boolean g0;
    public jo h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public hoa n;
    public int n0;
    public int o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public l7 s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public lm0 v0;
    public ImageView w;
    public i15 w0;
    public TextView x;
    public final RectF x0;
    public LinearLayout y;
    public float y0;
    private final Path z0;

    public eoa(Context context, wqb wqbVar) {
        super(context);
        this.H = new RectF();
        this.R = -1.0f;
        r53 r53Var = r53.h;
        this.c0 = new fn0(0, this, r53Var, 380L, false);
        this.d0 = new fn0(1, this, r53Var, 380L, false);
        this.e0 = new fn0(2, this, r53Var, 250L, false);
        this.g0 = true;
        this.u0 = true;
        this.x0 = new RectF();
        this.y0 = 1.0f;
        this.z0 = new Path();
        this.A0 = new RectF();
        this.D0 = 1.0f;
        this.a = wqbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        H();
        zb8 zb8Var = new zb8(this, context);
        this.c = zb8Var;
        addView(zb8Var, dve.e(-1, -2, 51));
        boa boaVar = new boa(this, context);
        this.b = boaVar;
        boaVar.setVisibility(8);
        boaVar.setContentDescription(nd6.M0(2131754874, null));
        boaVar.setOnClickListener(new aoa(this, (byte) 0));
        addView(boaVar, dve.e(46, 46, 51));
    }

    public static void J(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void K(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowTop() {
        if (this.g0) {
            return hm.m;
        }
        return 0;
    }

    public n7 getSearchListener() {
        moa moaVar = this.I;
        if (moaVar != null) {
            return moaVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        float f;
        if (((Drawable) this.b.b) != null) {
            f = 58.0f;
        } else {
            f = 6.0f;
        }
        return hm.L(f);
    }

    public static n7 k(eoa eoaVar) {
        return eoaVar.getSearchListener();
    }

    private void setSearchCloseCircle(boolean z) {
        int i;
        float f;
        if (this.G == z) {
            return;
        }
        this.G = z;
        ImageView imageView = this.w;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        if (z) {
            f = 18.0f;
        } else {
            f = 42.0f;
        }
        marginLayoutParams.rightMargin = hm.L(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A() {
        if (this.i0 && this.j0) {
            return true;
        }
        return false;
    }

    @Override
    public void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        if (i == 2) {
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.setAlpha(f);
                float f3 = (f * 0.5f) + 0.5f;
                this.w.setScaleX(f3);
                this.w.setScaleY(f3);
                ImageView imageView2 = this.w;
                if (this.G) {
                    i2 = 8;
                } else if (f > 0.0f) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                imageView2.setVisibility(i2);
                return;
            }
            return;
        }
        m();
    }

    public final boolean C(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.E) {
            return false;
        }
        return true;
    }

    public final boolean D() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void E(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        hm.t1(this.s);
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean F() {
        ooa ooaVar = this.a0;
        if (ooaVar != null) {
            ooaVar.a(true);
            return true;
        } else if (!this.M && this.L) {
            p(true);
            return true;
        } else {
            return false;
        }
    }

    public final boolean G(boolean z, boolean z2) {
        n7 searchListener;
        boolean z3;
        boolean z4;
        r53 r53Var;
        long j;
        loa loaVar;
        boolean z5 = false;
        if (this.I == null || this.L || this.M || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        w();
        if (this.F != null && ((loaVar = this.d) == null || loaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.L = true;
        loa loaVar2 = this.d;
        if (loaVar2 != null) {
            loaVar2.f();
        }
        l7 l7Var = this.s;
        CharSequence charSequence = this.K;
        if (charSequence == null) {
            charSequence = "";
        }
        l7Var.setText(charSequence);
        this.K = null;
        this.s.requestFocus();
        if (z) {
            hm.E3(this.s);
        }
        loa loaVar3 = this.d;
        if (loaVar3 != null && loaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            r53Var = r53.h;
        } else {
            r53Var = r53.f;
        }
        fn0 fn0Var = this.c0;
        fn0Var.c = r53Var;
        w94 w94Var = fn0Var.h;
        if (w94Var != null) {
            w94Var.c = r53Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        fn0Var.d = j;
        if (w94Var != null) {
            w94Var.d = j;
        }
        if (z2 && A()) {
            z5 = true;
        }
        fn0Var.a(true, z5);
        m();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void H() {
        boolean z = this.q0;
        wqb wqbVar = this.a;
        if (!z) {
            this.k0 = brb.v0(brb.G6, wqbVar);
        }
        if (!this.r0) {
            this.l0 = brb.v0(brb.y6, wqbVar);
        }
        if (!this.s0) {
            this.m0 = brb.v0(brb.G6, wqbVar);
        }
        this.n0 = brb.v0(brb.G6, wqbVar);
        if (!this.t0) {
            this.o0 = brb.v0(brb.i6, wqbVar);
        }
        this.p0 = brb.v0(brb.i6, wqbVar);
    }

    public final void I(int i, boolean z) {
        boolean z2;
        String E = nd6.E(i, ' ');
        s();
        jo joVar = this.f;
        if (z && A() && this.M) {
            z2 = true;
        } else {
            z2 = false;
        }
        joVar.c(E, z2, true);
    }

    public final void L(CharSequence charSequence, boolean z, long j, r53 r53Var) {
        int L;
        if (!A()) {
            setTitle(charSequence);
            return;
        }
        zb8 zb8Var = this.c;
        zb8Var.b(0);
        zb8Var.b(1);
        yoa[] yoaVarArr = (yoa[]) zb8Var.c;
        yoa yoaVar = yoaVarArr[0];
        yoa yoaVar2 = yoaVarArr[1];
        yoaVarArr[0] = yoaVar2;
        yoaVarArr[1] = yoaVar;
        yoaVar2.animate().cancel();
        yoaVar2.k(charSequence);
        yoaVar2.setVisibility(0);
        yoaVar2.setAlpha(0.0f);
        int L2 = hm.L(16.0f);
        if (!z) {
            L2 = -L2;
        }
        yoaVar2.setTranslationY(L2);
        yoaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(r53Var).start();
        yoaVar.animate().cancel();
        ViewPropertyAnimator alpha = yoaVar.animate().alpha(0.0f);
        if (z) {
            L = -hm.L(16.0f);
        } else {
            L = hm.L(16.0f);
        }
        alpha.translationY(L).setDuration(j).setInterpolator(r53Var).withEndAction(new doa(yoaVar, (byte) 1)).start();
        zb8Var.requestLayout();
    }

    public final void M() {
        if (this.e != null && !this.M) {
            this.M = true;
            loa loaVar = this.d;
            if (loaVar != null) {
                loaVar.f();
            }
            l7 l7Var = this.s;
            if (l7Var != null && this.L) {
                hm.t1(l7Var);
            }
            this.d0.a(true, A());
            m();
            this.b.b(true, A());
            op7.e().k(op7.u4, new Object[0]);
        }
    }

    public final void N() {
        jm0 jm0Var = this.N;
        if (jm0Var != null) {
            jm0Var.updateColors();
            this.O.updateColors();
            this.P.updateColors();
            this.Q.updateColors();
        }
        invalidate();
        ooa ooaVar = this.a0;
        if (ooaVar != null) {
            ooaVar.invalidate();
        }
    }

    public final void O() {
        l7 l7Var = this.s;
        int i = brb.G6;
        wqb wqbVar = this.a;
        l7Var.setTextColor(brb.v0(i, wqbVar));
        this.x.setTextColor(brb.v0(i, wqbVar));
        this.s.setHintTextColor(brb.v0(brb.H6, wqbVar));
        this.s.setCursorColor(brb.v0(i, wqbVar));
        this.s.setHighlightColor(brb.v0(brb.lg, wqbVar));
        this.s.setHandlesColor(brb.v0(brb.mg, wqbVar));
        int v0 = brb.v0(brb.m6, wqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.w.setColorFilter(new PorterDuffColorFilter(v0, mode));
        this.w.setBackground(brb.f0(this.o0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.m0, mode));
        this.E.setBackground(brb.f0(this.o0, 1, -1));
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(ooa ooaVar, r7 r7Var) {
        this.a0 = ooaVar;
        this.b0 = r7Var;
        invalidate();
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        float f = 0.0f;
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            q(rectF);
            return true;
        }
        float L = hm.L(23.0f);
        View view = (View) r7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + f;
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        rectF.set(width - L, currentActionBarHeight - L, width + L, currentActionBarHeight + L);
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.q4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        hoa hoaVar;
        this.i0 = this.j0;
        int L = hm.L(6.0f);
        if (this.N != null) {
            boa boaVar = this.b;
            if (boaVar.getVisibility() == 0 && boaVar.getAlpha() > 0.0f) {
                float width = (boaVar.getWidth() / 2.0f) + boaVar.getX();
                float height = (boaVar.getHeight() / 2.0f) + boaVar.getY();
                float scaleX = boaVar.getScaleX() * (boaVar.getWidth() / 2.0f);
                float scaleY = boaVar.getScaleY() * (boaVar.getHeight() / 2.0f);
                this.N.setBounds(((int) (width - scaleX)) - L, ((int) (height - scaleY)) - L, ((int) (width + scaleX)) + L, ((int) (height + scaleY)) + L);
                this.N.setAlpha((int) (boaVar.getAlpha() * 255.0f));
                this.N.draw(canvas);
            }
        }
        if (this.P != null && (hoaVar = this.n) != null && hoaVar.c == goa.a && hoaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float width2 = (this.n.getWidth() / 2.0f) + this.n.getX();
            float height2 = (this.n.getHeight() / 2.0f) + this.n.getY();
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.P.setBounds(((int) (width2 - scaleX2)) - L, ((int) (height2 - scaleY2)) - L, ((int) (width2 + scaleX2)) + L, ((int) (height2 + scaleY2)) + L);
            this.P.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.P.draw(canvas);
        }
        if (this.O != null) {
            RectF rectF = this.x0;
            float q = q(rectF);
            r7 r7Var = this.b0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z = true;
            } else {
                z = false;
            }
            if (q > 0.0f && rectF.width() > 0.0f && !z) {
                float height3 = rectF.height() / 2.0f;
                if (Math.abs(height3 - this.R) > 0.5f) {
                    this.R = height3;
                    this.O.s(height3);
                }
                this.O.setBounds(((int) rectF.left) - L, ((int) rectF.top) - L, ((int) rectF.right) + L, ((int) rectF.bottom) + L);
                this.O.setAlpha((int) (q * 255.0f * this.y0));
                this.O.draw(canvas);
            }
        }
        if (this.Q != null) {
            RectF rectF2 = this.H;
            if (r(rectF2)) {
                this.Q.setBounds(((int) rectF2.left) - L, ((int) rectF2.top) - L, ((int) rectF2.right) + L, ((int) rectF2.bottom) + L);
                this.Q.setAlpha(255);
                this.Q.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r7 r7Var;
        if (view == this.d && (r7Var = this.b0) != null && r7Var.getParent() == this.d) {
            return false;
        }
        if (view == this.r && getSearchFactor() < 1.0f) {
            RectF rectF = this.x0;
            q(rectF);
            canvas.save();
            canvas.clipRect(rectF);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(wv5 wv5Var) {
        hoa hoaVar;
        if (this.N != null) {
            boa boaVar = this.b;
            if (boaVar.getVisibility() == 0 && boaVar.getAlpha() > 0.0f) {
                l(boaVar, wv5Var);
            }
        }
        if (this.P != null && (hoaVar = this.n) != null && hoaVar.c == goa.a && hoaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            l(this.n, wv5Var);
        }
        jm0 jm0Var = this.O;
        RectF rectF = this.A0;
        if (jm0Var != null && q(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.z0.rewind();
            this.z0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            wv5Var.a(this.z0);
        }
        if (this.Q != null && r(rectF)) {
            this.z0.rewind();
            this.z0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            wv5Var.a(this.z0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!C(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof jm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.z0.rewind();
                this.z0.addPath(((jm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                wv5Var.a(this.z0);
            }
        }
    }

    @Override
    public final boolean g() {
        return this.u0;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.f0;
    }

    public loa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.d0.e;
    }

    public jo getActionModeTitle() {
        s();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        bm0 bm0Var = this.U;
        if (bm0Var == null) {
            bm0Var = this.T;
        }
        if (bm0Var != null) {
            return bm0Var.Q1();
        }
        return 0;
    }

    @Override
    public bm0 getButtonsGlassColorProvider() {
        bm0 bm0Var = this.U;
        if (bm0Var != null) {
            return bm0Var;
        }
        return this.T;
    }

    public hoa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.h0;
    }

    public loa getMenu() {
        return this.d;
    }

    @Override
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public bm0 getMenuGlassColorProvider() {
        return this.T;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public ooa getMenuOverlay() {
        jfc jfcVar = this.W;
        if (jfcVar != null) {
            return (ooa) jfcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.x0;
        q(rectF);
        return rectF.left;
    }

    @Override
    public wqb getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public View getMenuView() {
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.g0;
    }

    @Override
    public ooa getOpenMenuOverlay() {
        return this.a0;
    }

    public float getSearchFactor() {
        return this.c0.e;
    }

    public EditTextBoldCursor getSearchField() {
        w();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = (CharSequence) this.c.f;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public yoa getSubtitleTextView() {
        return (yoa) this.c.d;
    }

    public String getTitle() {
        CharSequence charSequence;
        yoa yoaVar = ((yoa[]) this.c.c)[0];
        if (yoaVar != null) {
            charSequence = yoaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        zb8 zb8Var = this.c;
        zb8Var.b(0);
        return ((yoa[]) zb8Var.c)[0].getTextPaint().getFontMetricsInt();
    }

    public yoa getTitleTextView() {
        return ((yoa[]) this.c.c)[0];
    }

    public yoa getTitleTextView2() {
        return ((yoa[]) this.c.c)[1];
    }

    public float getTitlesAlpha() {
        return this.D0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final jm0 j(ooa ooaVar) {
        lm0 lm0Var = this.v0;
        if (lm0Var == null) {
            lm0Var = this.S;
        }
        if (lm0Var == null) {
            return null;
        }
        jm0 c = lm0Var.c(ooaVar, null, false);
        c.q(this.T);
        um8.r(c, hm.L(23.0f), 6.0f);
        return c;
    }

    public final void l(View view, wv5 wv5Var) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        float height = (view.getHeight() / 2.0f) + view.getY();
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.A0;
        rectF.set(width - scaleX, height - scaleY, width + scaleX, height + scaleY);
        this.z0.rewind();
        this.z0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        wv5Var.a(this.z0);
    }

    public final void m() {
        float f;
        loa loaVar;
        loa loaVar2;
        float f2;
        float f3;
        loa loaVar3;
        loa loaVar4;
        float R1;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f4 = 1.0f - actionModeFactor;
        float f5 = searchFactor * f4;
        float f6 = (1.0f - searchFactor) * f4;
        float R12 = hm.R1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        zb8 zb8Var = this.c;
        J(zb8Var, this.D0 * f6);
        zb8Var.setScaleX(R12);
        zb8Var.setScaleY(R12);
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            float visibleFactor = hoaVar.getVisibleFactor() * f6;
            J(this.n, visibleFactor);
            if (this.n.c == goa.a) {
                R1 = hm.R1(0.6f, 1.0f, visibleFactor);
            } else {
                R1 = hm.R1(0.8f, 1.0f, f6);
            }
            this.n.setScaleX(R1);
            this.n.setScaleY(R1);
        }
        loa loaVar5 = this.d;
        float f7 = 2.0f;
        int i = 0;
        if (loaVar5 != null) {
            loaVar5.setTranslationX(-x(false));
            J(this.d, f6);
            float R13 = hm.R1(0.7f, 1.0f, f6);
            this.d.setPivotX(loaVar3.getWidth() - hm.L(19.0f));
            this.d.setPivotY(loaVar4.getHeight() / 2.0f);
            this.d.setScaleX(R13);
            this.d.setScaleY(R13);
        }
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            float f8 = 0.0f;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (!C(childAt)) {
                f2 = f7;
                if (childAt.getVisibility() != 8) {
                    if (childAt == this.F) {
                        if (this.G) {
                            f3 = f5;
                        } else {
                            f3 = 0.0f;
                        }
                        ((kf9) ((coa) childAt)).setSearchCloseMorph(f3);
                        if (this.G) {
                            if (f3 < 1.0f) {
                                f8 = 1.0f;
                            }
                            J(childAt, f8);
                        }
                    }
                    J(childAt, f6);
                }
            } else {
                f2 = f7;
            }
            i2++;
            f7 = f2;
        }
        float f9 = f7;
        loa loaVar6 = this.e;
        if (loaVar6 != null) {
            J(loaVar6, actionModeFactor);
            float R14 = hm.R1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(loaVar.getWidth() - hm.L(19.0f));
            this.e.setPivotY(loaVar2.getHeight() / f9);
            this.e.setScaleX(R14);
            this.e.setScaleY(R14);
        }
        jo joVar = this.f;
        if (joVar != null) {
            J(joVar, actionModeFactor);
            this.f.setTranslationX((-hm.L(16.0f)) * f4);
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            J(joVar2, actionModeFactor);
            this.h.setTranslationX((-hm.L(16.0f)) * f4);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f5;
            } else {
                f = 0.0f;
            }
            J(imageView, f);
            this.E.setScaleX(hm.R1(0.5f, 1.0f, f));
            this.E.setScaleY(hm.R1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            J(frameLayout, f5);
            RectF rectF = this.x0;
            q(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        boa boaVar = this.b;
        if (((Drawable) boaVar.b) != null) {
            boaVar.setVisibility(0);
            boaVar.setAlpha(1.0f);
            boaVar.setScaleX(1.0f);
            boaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            boaVar.setVisibility(i);
            boaVar.setAlpha(actionModeFactor);
            boaVar.setScaleX(hm.R1(0.6f, 1.0f, actionModeFactor));
            boaVar.setScaleY(hm.R1(0.6f, 1.0f, actionModeFactor));
        }
        boaVar.invalidate();
        invalidate();
    }

    public final void n() {
        boolean z;
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!D() || (searchListener != null && !searchListener.m())) && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!A() || !this.L) {
            z2 = false;
        }
        this.e0.a(z, z2);
        this.w.setEnabled(z);
    }

    public final void o() {
        n7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            n();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j0 = true;
        op7.e().b(this, op7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j0 = false;
        this.i0 = false;
        op7.e().n(this, op7.q4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        int rowTop = getRowTop();
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!C(childAt) && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                if (absoluteGravity == 5) {
                    g = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        g = um8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (um8.g(currentActionBarHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (um8.g(currentActionBarHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, g22, measuredWidth + i5, measuredHeight + g22);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int L;
        int L2;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int i4 = rowTop + currentActionBarHeight + this.h0;
        boa boaVar = this.b;
        boolean z2 = true;
        if (((Drawable) boaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int L3 = ((currentActionBarHeight - hm.L(46.0f)) / 2) + rowTop;
        K(boaVar, hm.L(6.0f), L3, 0);
        loa loaVar = this.d;
        float f2 = 0.0f;
        if (loaVar != null && loaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float x = x(true);
        if (z) {
            L = hm.L(64.0f);
        } else {
            L = hm.L(18.0f);
        }
        if (f <= 0.0f && x <= 0.0f) {
            L2 = 0;
        } else {
            L2 = hm.L(18.0f) + ((int) (f + x));
        }
        int max = Math.max(Math.max(L, L2), this.B0);
        zb8 zb8Var = this.c;
        if (zb8Var.b != max) {
            zb8Var.b = max;
            zb8Var.requestLayout();
        }
        K(zb8Var, 0, rowTop, 0);
        zb8Var.getLayoutParams().height = currentActionBarHeight;
        loa loaVar2 = this.d;
        if (loaVar2 != null) {
            K(loaVar2, 0, rowTop, hm.L(10.0f));
            this.d.getLayoutParams().height = currentActionBarHeight;
        }
        loa loaVar3 = this.e;
        if (loaVar3 != null) {
            K(loaVar3, 0, rowTop, hm.L(10.0f));
            this.e.getLayoutParams().height = currentActionBarHeight;
        }
        if (this.f != null) {
            loa loaVar4 = this.e;
            if (loaVar4 != null) {
                f2 = loaVar4.getTargetPillWidth();
            }
            int L4 = hm.L(18.0f) + ((int) f2);
            jo joVar = this.h;
            if (joVar == null || joVar.getTag() == null) {
                z2 = false;
            }
            jo joVar2 = this.f;
            if (z2) {
                int i5 = (currentActionBarHeight / 2) + rowTop;
                K(joVar2, hm.L(66.0f), i5 - hm.L(22.0f), L4);
                this.f.getLayoutParams().height = hm.L(22.0f);
                K(this.h, hm.L(66.0f), hm.L(1.0f) + i5, L4);
                this.h.getLayoutParams().height = hm.L(18.0f);
            } else {
                K(joVar2, hm.L(66.0f), rowTop, L4);
                this.f.getLayoutParams().height = currentActionBarHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int L5 = hm.L(6.0f);
            if (this.G) {
                i3 = hm.L(52.0f);
            } else {
                i3 = 0;
            }
            K(frameLayout, searchPillLeft, L3, L5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            K(imageView, 0, L3, hm.L(6.0f));
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            K(hoaVar, 0, L3, hm.L(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.C0;
    }

    public final void p(boolean z) {
        boolean z2;
        r53 r53Var;
        long j;
        if (this.L) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                this.L = false;
                this.s.clearFocus();
                if (z) {
                    hm.t1(this.s);
                }
                loa loaVar = this.d;
                if (loaVar != null && loaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    r53Var = r53.h;
                } else {
                    r53Var = r53.f;
                }
                fn0 fn0Var = this.c0;
                fn0Var.c = r53Var;
                w94 w94Var = fn0Var.h;
                if (w94Var != null) {
                    w94Var.c = r53Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                fn0Var.d = j;
                if (w94Var != null) {
                    w94Var.d = j;
                }
                fn0Var.a(false, A());
                m();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float q(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int L = hm.L(6.0f);
        float L2 = hm.L(23.0f);
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        loa loaVar = this.d;
        float f6 = 0.0f;
        if (loaVar != null && loaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        loa loaVar2 = this.e;
        if (loaVar2 != null) {
            f2 = loaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float L3 = (1.0f - f7) * hm.L(12.0f);
                float R1 = hm.R1(0.85f, 1.0f, f7) * L2;
                float width = getWidth() - L;
                if (this.G) {
                    f6 = (L2 * 2.0f) + L;
                }
                rectF.set(getSearchPillLeft() + L3, currentActionBarHeight - R1, (width - f6) - L3, currentActionBarHeight + R1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = hm.R1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = L2 * 2.0f;
        float f10 = f / f9;
        float R12 = hm.R1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - L) - x(false);
        float max = width2 - Math.max(f, f9);
        float f11 = currentActionBarHeight - L2;
        float f12 = currentActionBarHeight + L2;
        if (R12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = ow6.B(1.0f, R12, L2, (width2 - max) / 2.0f);
            float f14 = f13 - B;
            width2 = f13 + B;
            float f15 = L2 * R12;
            float f16 = currentActionBarHeight - f15;
            f5 = currentActionBarHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(hm.R1(max, getSearchPillLeft(), f8), hm.R1(f4, f11, f8), hm.R1(width2, getWidth() - L, f8), hm.R1(f5, f12, f8));
        return hm.R1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean r(RectF rectF) {
        int L;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int L2 = hm.L(6.0f);
            float L3 = hm.L(23.0f);
            float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
            float width = getWidth() - L2;
            float f = width - (2.0f * L3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                kf9 kf9Var = (kf9) ((coa) view);
                float L4 = hm.L(6.0f);
                rectF.set(L4, L4, kf9Var.getWidth() - L, kf9Var.getHeight() - L);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, currentActionBarHeight - L3, width, currentActionBarHeight + L3);
            }
            rectF.set(hm.R1(rectF.left, f, actionModeFactor), hm.R1(rectF.top, currentActionBarHeight - L3, actionModeFactor), hm.R1(rectF.right, width, actionModeFactor), hm.R1(rectF.bottom, currentActionBarHeight + L3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final loa s() {
        if (this.e == null) {
            loa loaVar = new loa(getContext(), this, true);
            this.e = loaVar;
            View view = this.b;
            addView(loaVar, indexOfChild(view), dve.e(-2, -2, 53));
            jo joVar = new jo(getContext(), true, true, true);
            this.f = joVar;
            joVar.setTextSize(hm.L(18.0f));
            this.f.setTypeface(hm.o());
            this.f.setTextColor(this.n0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, r53.h);
            addView(this.f, indexOfChild(view), dve.e(-1, -2, 51));
            m();
        }
        return this.e;
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.f0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        m();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = getContext().getDrawable(i).mutate();
        } else {
            drawable = null;
        }
        setBackButtonDrawable(drawable);
    }

    public void setBackButtonImageAnimated(int i) {
        boolean z;
        Drawable mutate = getContext().getDrawable(i).mutate();
        boa boaVar = this.b;
        Drawable drawable = (Drawable) boaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        w94 w94Var = (w94) boaVar.f;
        if (drawable != null && ((eoa) boaVar.h).A()) {
            boaVar.c(mutate);
            boaVar.c = (Drawable) boaVar.b;
            w94Var.c(0.0f);
            w94Var.a(1.0f);
        } else {
            boaVar.c(mutate);
        }
        if (!z) {
            m();
            requestLayout();
        }
    }

    public void setButtonsGlass(lm0 lm0Var) {
        this.V = lm0Var;
        if (this.S != null) {
            t();
        }
    }

    public void setButtonsGlassColorProvider(bm0 bm0Var) {
        this.U = bm0Var;
        if (bm0Var == null) {
            bm0Var = this.T;
        }
        jm0 jm0Var = this.N;
        if (jm0Var != null) {
            jm0Var.q(bm0Var);
            this.O.q(bm0Var);
            this.P.q(bm0Var);
            this.Q.q(bm0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        loa loaVar = this.d;
        if (loaVar != null) {
            loaVar.setEnabled(z);
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            hoaVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.h0 != i) {
            this.h0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.C0 = z;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = this.w0;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.u0 = z;
    }

    public void setMenuOverlayProvider(jfc jfcVar) {
        this.W = jfcVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.y0 == f) {
            return;
        }
        this.y0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.g0 != z) {
            this.g0 = z;
            requestLayout();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof coa)) {
            no5.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((kf9) ((coa) view2)).setSearchCloseMorph(0.0f);
            J(this.F, 1.0f);
        }
        this.F = view;
        m();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        w();
        this.x.setText(charSequence);
        TextView textView = this.x;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        n();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.J = charSequence;
        l7 l7Var = this.s;
        if (l7Var != null) {
            l7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        l7 l7Var = this.s;
        if (l7Var == null) {
            this.K = charSequence;
            return;
        }
        l7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchItem(moa moaVar) {
        if (moaVar == null && this.I != null && this.L) {
            p(true);
        }
        this.I = moaVar;
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.c(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!A()) {
            setSubtitle(charSequence);
            return;
        }
        zb8 zb8Var = this.c;
        yoa yoaVar = (yoa) zb8Var.d;
        if (yoaVar != null && yoaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals((CharSequence) zb8Var.f, charSequence)) {
            zb8Var.f = charSequence;
            yoa yoaVar2 = (yoa) zb8Var.e;
            if (yoaVar2 == null) {
                yoaVar2 = zb8Var.a();
                zb8Var.e = yoaVar2;
            }
            yoa yoaVar3 = (yoa) zb8Var.d;
            zb8Var.d = yoaVar2;
            zb8Var.e = yoaVar3;
            yoaVar2.animate().cancel();
            ((yoa) zb8Var.d).l(charSequence, false);
            ((yoa) zb8Var.d).setVisibility(0);
            ((yoa) zb8Var.d).setAlpha(0.0f);
            ((yoa) zb8Var.d).setTranslationY(hm.L(6.0f));
            ViewPropertyAnimator duration = ((yoa) zb8Var.d).animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            yoaVar3.animate().cancel();
            yoaVar3.animate().alpha(0.0f).translationY(-hm.L(6.0f)).setDuration(380L).setInterpolator(r53Var).withEndAction(new doa(yoaVar3, (byte) 0)).start();
            zb8Var.requestLayout();
        } else if (!TextUtils.equals((CharSequence) zb8Var.f, charSequence)) {
            zb8Var.c(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.r0 = true;
        this.l0 = i;
        this.c.d();
    }

    public void setTitle(CharSequence charSequence) {
        zb8 zb8Var = this.c;
        int i = 0;
        zb8Var.b(0);
        yoa[] yoaVarArr = (yoa[]) zb8Var.c;
        yoa yoaVar = yoaVarArr[1];
        if (yoaVar != null) {
            yoaVar.animate().cancel();
            yoaVarArr[1].setVisibility(8);
        }
        yoaVarArr[0].animate().cancel();
        yoaVarArr[0].setAlpha(1.0f);
        yoaVarArr[0].setTranslationY(0.0f);
        yoaVarArr[0].k(charSequence);
        yoa yoaVar2 = yoaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        yoaVar2.setVisibility(i);
    }

    public void setTitleColor(int i) {
        this.q0 = true;
        this.k0 = i;
        this.c.d();
    }

    public void setTitleMinSideInset(int i) {
        if (this.B0 != i) {
            this.B0 = i;
            requestLayout();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.D0 != f) {
            this.D0 = f;
            m();
        }
    }

    public final void t() {
        lm0 lm0Var = this.V;
        if (lm0Var == null) {
            lm0Var = this.S;
        }
        if (lm0Var == null) {
            return;
        }
        bm0 bm0Var = this.U;
        if (bm0Var == null) {
            bm0Var = this.T;
        }
        jm0 c = lm0Var.c(this, null, false);
        c.q(bm0Var);
        um8.r(c, hm.L(23.0f), 6.0f);
        this.N = c;
        jm0 c2 = lm0Var.c(this, null, false);
        c2.q(bm0Var);
        um8.r(c2, hm.L(23.0f), 6.0f);
        this.O = c2;
        jm0 c3 = lm0Var.c(this, null, false);
        c3.q(bm0Var);
        um8.r(c3, hm.L(23.0f), 6.0f);
        this.P = c3;
        jm0 c4 = lm0Var.c(this, null, false);
        c4.q(bm0Var);
        um8.r(c4, hm.L(23.0f), 6.0f);
        this.Q = c4;
        this.R = hm.L(23.0f);
        invalidate();
    }

    public final hoa u(String str) {
        if (this.n == null) {
            hoa hoaVar = new hoa(getContext(), this, str);
            this.n = hoaVar;
            addView(hoaVar, indexOfChild(this.b), dve.e(-2, 46, 53));
            m();
        }
        return this.n;
    }

    @Override
    public final void updateColors() {
        H();
        this.c.d();
        this.b.d();
        loa loaVar = this.d;
        if (loaVar != null) {
            loaVar.h();
        }
        loa loaVar2 = this.e;
        if (loaVar2 != null) {
            loaVar2.h();
        }
        jo joVar = this.f;
        if (joVar != null) {
            joVar.setTextColor(this.n0);
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            hoaVar.c();
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            joVar2.setTextColor(this.l0);
        }
        if (this.s != null) {
            O();
        }
        jm0 jm0Var = this.N;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        jm0 jm0Var2 = this.O;
        if (jm0Var2 != null) {
            jm0Var2.updateColors();
        }
        invalidate();
    }

    public final loa v() {
        if (this.d == null) {
            loa loaVar = new loa(getContext(), this, false);
            this.d = loaVar;
            addView(loaVar, indexOfChild(this.b), dve.e(-2, -2, 53));
            m();
        }
        return this.d;
    }

    public final void w() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), dve.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, dve.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, hm.L(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, dve.o(-2, -1));
        l7 l7Var = new l7((byte) 7, context, this);
        this.s = l7Var;
        l7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        l7 l7Var2 = this.s;
        l7Var2.setInputType(l7Var2.getInputType() | 524288);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(hm.L(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.J;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 26));
        this.s.addTextChangedListener(new ti6(this, (byte) 15));
        this.y.addView(this.s, dve.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231273);
        this.w.setContentDescription(nd6.M0(2131752032, null));
        this.w.setOnClickListener(new aoa(this, (byte) 1));
        this.r.addView(this.w, dve.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231273);
        this.E.setContentDescription(nd6.M0(2131751974, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new aoa(this, (byte) 2));
        addView(this.E, dve.e(46, 46, 53));
        O();
        n();
        B(2, this.e0.e, 0.0f, null);
    }

    public final float x(boolean z) {
        float actionModeFactor;
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            if (hoaVar.getVisibility() != 8 || !z) {
                hoa hoaVar2 = this.n;
                if (z) {
                    actionModeFactor = hoaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * hoaVar2.getVisibleFactor();
                }
                return (hm.L(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void y() {
        loa loaVar = this.e;
        if (loaVar != null && this.M) {
            this.M = false;
            loaVar.f();
            this.d0.a(false, A());
            m();
            this.b.b(false, A());
            op7.e().k(op7.u4, new Object[0]);
        }
    }

    public final boolean z() {
        if (this.e != null && this.M) {
            return true;
        }
        return false;
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
