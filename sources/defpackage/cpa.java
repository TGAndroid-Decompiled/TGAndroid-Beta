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
public class cpa extends FrameLayout implements d94, hq7, qrb, u47, gw5 {
    public final RectF A0;
    public int B0;
    public boolean C0;
    public float D0;
    public ImageView E;
    public View F;
    public boolean G;
    public final RectF H;
    public kpa I;
    public CharSequence J;
    public CharSequence K;
    public boolean L;
    public boolean M;
    public jl0 N;
    public jl0 O;
    public jl0 P;
    public jl0 Q;
    public float R;
    public ll0 S;
    public ol0 T;
    public bl0 U;
    public ll0 V;
    public fgc W;
    public final trb a;
    public mpa a0;
    public final zoa b;
    public r7 b0;
    public final xc8 c;
    public final fm0 c0;
    public jpa d;
    public final fm0 d0;
    public jpa e;
    public final fm0 e0;
    public in f;
    public d6 f0;
    public boolean g0;
    public in h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public fpa n;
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
    public ll0 v0;
    public ImageView w;
    public h15 w0;
    public TextView x;
    public final RectF x0;
    public LinearLayout y;
    public float y0;
    private final Path z0;

    public cpa(Context context, trb trbVar) {
        super(context);
        this.H = new RectF();
        this.R = -1.0f;
        v43 v43Var = v43.h;
        this.c0 = new fm0(0, this, v43Var, 380L, false);
        this.d0 = new fm0(1, this, v43Var, 380L, false);
        this.e0 = new fm0(2, this, v43Var, 250L, false);
        this.g0 = true;
        this.u0 = true;
        this.x0 = new RectF();
        this.y0 = 1.0f;
        this.z0 = new Path();
        this.A0 = new RectF();
        this.D0 = 1.0f;
        this.a = trbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        G();
        xc8 xc8Var = new xc8(this, context);
        this.c = xc8Var;
        addView(xc8Var, rwe.e(-1, -2, 51));
        zoa zoaVar = new zoa(this, context);
        this.b = zoaVar;
        zoaVar.setVisibility(8);
        zoaVar.setContentDescription(xd6.M0(2131754874, null));
        zoaVar.setOnClickListener(new yoa(this, (byte) 0));
        addView(zoaVar, rwe.e(46, 46, 51));
    }

    public static void I(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void J(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowTop() {
        if (this.g0) {
            return hl.m;
        }
        return 0;
    }

    public n7 getSearchListener() {
        kpa kpaVar = this.I;
        if (kpaVar != null) {
            return kpaVar.getSearchListener();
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
        return hl.M(f);
    }

    public static n7 j(cpa cpaVar) {
        return cpaVar.getSearchListener();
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
        marginLayoutParams.rightMargin = hl.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.E) {
            return false;
        }
        return true;
    }

    @Override
    public void B(int i, float f, float f2, e94 e94Var) {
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
        l();
    }

    public final boolean C() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void D(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        hl.u1(this.s);
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean E() {
        mpa mpaVar = this.a0;
        if (mpaVar != null) {
            mpaVar.a(true);
            return true;
        } else if (!this.M && this.L) {
            o(true);
            return true;
        } else {
            return false;
        }
    }

    public final boolean F(boolean z, boolean z2) {
        n7 searchListener;
        boolean z3;
        boolean z4;
        v43 v43Var;
        long j;
        jpa jpaVar;
        boolean z5 = false;
        if (this.I == null || this.L || this.M || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        v();
        if (this.F != null && ((jpaVar = this.d) == null || jpaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.L = true;
        jpa jpaVar2 = this.d;
        if (jpaVar2 != null) {
            jpaVar2.f();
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
            hl.F3(this.s);
        }
        jpa jpaVar3 = this.d;
        if (jpaVar3 != null && jpaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            v43Var = v43.h;
        } else {
            v43Var = v43.f;
        }
        fm0 fm0Var = this.c0;
        fm0Var.c = v43Var;
        e94 e94Var = fm0Var.h;
        if (e94Var != null) {
            e94Var.c = v43Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        fm0Var.d = j;
        if (e94Var != null) {
            e94Var.d = j;
        }
        if (z2 && z()) {
            z5 = true;
        }
        fm0Var.a(true, z5);
        l();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void G() {
        boolean z = this.q0;
        trb trbVar = this.a;
        if (!z) {
            this.k0 = xrb.v0(xrb.G6, trbVar);
        }
        if (!this.r0) {
            this.l0 = xrb.v0(xrb.y6, trbVar);
        }
        if (!this.s0) {
            this.m0 = xrb.v0(xrb.G6, trbVar);
        }
        this.n0 = xrb.v0(xrb.G6, trbVar);
        if (!this.t0) {
            this.o0 = xrb.v0(xrb.i6, trbVar);
        }
        this.p0 = xrb.v0(xrb.i6, trbVar);
    }

    public final void H(int i, boolean z) {
        boolean z2;
        String E = xd6.E(i, ' ');
        r();
        in inVar = this.f;
        if (z && z() && this.M) {
            z2 = true;
        } else {
            z2 = false;
        }
        inVar.c(E, z2, true);
    }

    public final void K(CharSequence charSequence, boolean z, long j, v43 v43Var) {
        int M;
        if (!z()) {
            setTitle(charSequence);
            return;
        }
        xc8 xc8Var = this.c;
        xc8Var.b(0);
        xc8Var.b(1);
        xpa[] xpaVarArr = (xpa[]) xc8Var.c;
        xpa xpaVar = xpaVarArr[0];
        xpa xpaVar2 = xpaVarArr[1];
        xpaVarArr[0] = xpaVar2;
        xpaVarArr[1] = xpaVar;
        xpaVar2.animate().cancel();
        xpaVar2.k(charSequence);
        xpaVar2.setVisibility(0);
        xpaVar2.setAlpha(0.0f);
        int M2 = hl.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        xpaVar2.setTranslationY(M2);
        xpaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(v43Var).start();
        xpaVar.animate().cancel();
        ViewPropertyAnimator alpha = xpaVar.animate().alpha(0.0f);
        if (z) {
            M = -hl.M(16.0f);
        } else {
            M = hl.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(v43Var).withEndAction(new bpa(xpaVar, (byte) 1)).start();
        xc8Var.requestLayout();
    }

    public final void L() {
        if (this.e != null && !this.M) {
            this.M = true;
            jpa jpaVar = this.d;
            if (jpaVar != null) {
                jpaVar.f();
            }
            l7 l7Var = this.s;
            if (l7Var != null && this.L) {
                hl.u1(l7Var);
            }
            this.d0.a(true, z());
            l();
            this.b.b(true, z());
            lq7.e().k(lq7.u4, new Object[0]);
        }
    }

    public final void M() {
        jl0 jl0Var = this.N;
        if (jl0Var != null) {
            jl0Var.updateColors();
            this.O.updateColors();
            this.P.updateColors();
            this.Q.updateColors();
        }
        invalidate();
        mpa mpaVar = this.a0;
        if (mpaVar != null) {
            mpaVar.invalidate();
        }
    }

    public final void N() {
        l7 l7Var = this.s;
        int i = xrb.G6;
        trb trbVar = this.a;
        l7Var.setTextColor(xrb.v0(i, trbVar));
        this.x.setTextColor(xrb.v0(i, trbVar));
        this.s.setHintTextColor(xrb.v0(xrb.H6, trbVar));
        this.s.setCursorColor(xrb.v0(i, trbVar));
        this.s.setHighlightColor(xrb.v0(xrb.lg, trbVar));
        this.s.setHandlesColor(xrb.v0(xrb.mg, trbVar));
        int v0 = xrb.v0(xrb.m6, trbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.w.setColorFilter(new PorterDuffColorFilter(v0, mode));
        this.w.setBackground(xrb.f0(this.o0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.m0, mode));
        this.E.setBackground(xrb.f0(this.o0, 1, -1));
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(mpa mpaVar, r7 r7Var) {
        this.a0 = mpaVar;
        this.b0 = r7Var;
        invalidate();
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        float f = 0.0f;
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            p(rectF);
            return true;
        }
        float M = hl.M(23.0f);
        View view = (View) r7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + f;
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        rectF.set(width - M, currentActionBarHeight - M, width + M, currentActionBarHeight + M);
        return false;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.q4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        fpa fpaVar;
        this.i0 = this.j0;
        int M = hl.M(6.0f);
        if (this.N != null) {
            zoa zoaVar = this.b;
            if (zoaVar.getVisibility() == 0 && zoaVar.getAlpha() > 0.0f) {
                float width = (zoaVar.getWidth() / 2.0f) + zoaVar.getX();
                float height = (zoaVar.getHeight() / 2.0f) + zoaVar.getY();
                float scaleX = zoaVar.getScaleX() * (zoaVar.getWidth() / 2.0f);
                float scaleY = zoaVar.getScaleY() * (zoaVar.getHeight() / 2.0f);
                this.N.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.N.setAlpha((int) (zoaVar.getAlpha() * 255.0f));
                this.N.draw(canvas);
            }
        }
        if (this.P != null && (fpaVar = this.n) != null && fpaVar.c == epa.a && fpaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float width2 = (this.n.getWidth() / 2.0f) + this.n.getX();
            float height2 = (this.n.getHeight() / 2.0f) + this.n.getY();
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.P.setBounds(((int) (width2 - scaleX2)) - M, ((int) (height2 - scaleY2)) - M, ((int) (width2 + scaleX2)) + M, ((int) (height2 + scaleY2)) + M);
            this.P.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.P.draw(canvas);
        }
        if (this.O != null) {
            RectF rectF = this.x0;
            float p = p(rectF);
            r7 r7Var = this.b0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z = true;
            } else {
                z = false;
            }
            if (p > 0.0f && rectF.width() > 0.0f && !z) {
                float height3 = rectF.height() / 2.0f;
                if (Math.abs(height3 - this.R) > 0.5f) {
                    this.R = height3;
                    this.O.s(height3);
                }
                this.O.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                this.O.setAlpha((int) (p * 255.0f * this.y0));
                this.O.draw(canvas);
            }
        }
        if (this.Q != null) {
            RectF rectF2 = this.H;
            if (q(rectF2)) {
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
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
            p(rectF);
            canvas.save();
            canvas.clipRect(rectF);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(ew5 ew5Var) {
        fpa fpaVar;
        if (this.N != null) {
            zoa zoaVar = this.b;
            if (zoaVar.getVisibility() == 0 && zoaVar.getAlpha() > 0.0f) {
                k(zoaVar, ew5Var);
            }
        }
        if (this.P != null && (fpaVar = this.n) != null && fpaVar.c == epa.a && fpaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            k(this.n, ew5Var);
        }
        jl0 jl0Var = this.O;
        RectF rectF = this.A0;
        if (jl0Var != null && p(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.z0.rewind();
            this.z0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            ew5Var.a(this.z0);
        }
        if (this.Q != null && q(rectF)) {
            this.z0.rewind();
            this.z0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            ew5Var.a(this.z0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!A(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof jl0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.z0.rewind();
                this.z0.addPath(((jl0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                ew5Var.a(this.z0);
            }
        }
    }

    @Override
    public final boolean f() {
        return this.u0;
    }

    @Override
    public final boolean g() {
        return false;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.f0;
    }

    public jpa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.d0.e;
    }

    public in getActionModeTitle() {
        r();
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
        bl0 bl0Var = this.U;
        if (bl0Var == null) {
            bl0Var = this.T;
        }
        if (bl0Var != null) {
            return bl0Var.Q1();
        }
        return 0;
    }

    @Override
    public bl0 getButtonsGlassColorProvider() {
        bl0 bl0Var = this.U;
        if (bl0Var != null) {
            return bl0Var;
        }
        return this.T;
    }

    public fpa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.h0;
    }

    public jpa getMenu() {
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
    public bl0 getMenuGlassColorProvider() {
        return this.T;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public mpa getMenuOverlay() {
        fgc fgcVar = this.W;
        if (fgcVar != null) {
            return (mpa) fgcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.x0;
        p(rectF);
        return rectF.left;
    }

    @Override
    public trb getMenuResourcesProvider() {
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
    public mpa getOpenMenuOverlay() {
        return this.a0;
    }

    public float getSearchFactor() {
        return this.c0.e;
    }

    public EditTextBoldCursor getSearchField() {
        v();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = (CharSequence) this.c.f;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public xpa getSubtitleTextView() {
        return (xpa) this.c.d;
    }

    public String getTitle() {
        CharSequence charSequence;
        xpa xpaVar = ((xpa[]) this.c.c)[0];
        if (xpaVar != null) {
            charSequence = xpaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        xc8 xc8Var = this.c;
        xc8Var.b(0);
        return ((xpa[]) xc8Var.c)[0].getTextPaint().getFontMetricsInt();
    }

    public xpa getTitleTextView() {
        return ((xpa[]) this.c.c)[0];
    }

    public xpa getTitleTextView2() {
        return ((xpa[]) this.c.c)[1];
    }

    public float getTitlesAlpha() {
        return this.D0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final jl0 i(mpa mpaVar) {
        ll0 ll0Var = this.v0;
        if (ll0Var == null) {
            ll0Var = this.S;
        }
        if (ll0Var == null) {
            return null;
        }
        jl0 c = ll0Var.c(mpaVar, null, false);
        c.q(this.T);
        tn8.r(c, hl.M(23.0f), 6.0f);
        return c;
    }

    public final void k(View view, ew5 ew5Var) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        float height = (view.getHeight() / 2.0f) + view.getY();
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.A0;
        rectF.set(width - scaleX, height - scaleY, width + scaleX, height + scaleY);
        this.z0.rewind();
        this.z0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        ew5Var.a(this.z0);
    }

    public final void l() {
        float f;
        jpa jpaVar;
        jpa jpaVar2;
        float f2;
        float f3;
        jpa jpaVar3;
        jpa jpaVar4;
        float S1;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f4 = 1.0f - actionModeFactor;
        float f5 = searchFactor * f4;
        float f6 = (1.0f - searchFactor) * f4;
        float S12 = hl.S1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        xc8 xc8Var = this.c;
        I(xc8Var, this.D0 * f6);
        xc8Var.setScaleX(S12);
        xc8Var.setScaleY(S12);
        fpa fpaVar = this.n;
        if (fpaVar != null) {
            float visibleFactor = fpaVar.getVisibleFactor() * f6;
            I(this.n, visibleFactor);
            if (this.n.c == epa.a) {
                S1 = hl.S1(0.6f, 1.0f, visibleFactor);
            } else {
                S1 = hl.S1(0.8f, 1.0f, f6);
            }
            this.n.setScaleX(S1);
            this.n.setScaleY(S1);
        }
        jpa jpaVar5 = this.d;
        float f7 = 2.0f;
        int i = 0;
        if (jpaVar5 != null) {
            jpaVar5.setTranslationX(-w(false));
            I(this.d, f6);
            float S13 = hl.S1(0.7f, 1.0f, f6);
            this.d.setPivotX(jpaVar3.getWidth() - hl.M(19.0f));
            this.d.setPivotY(jpaVar4.getHeight() / 2.0f);
            this.d.setScaleX(S13);
            this.d.setScaleY(S13);
        }
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            float f8 = 0.0f;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (!A(childAt)) {
                f2 = f7;
                if (childAt.getVisibility() != 8) {
                    if (childAt == this.F) {
                        if (this.G) {
                            f3 = f5;
                        } else {
                            f3 = 0.0f;
                        }
                        ((hg9) ((apa) childAt)).setSearchCloseMorph(f3);
                        if (this.G) {
                            if (f3 < 1.0f) {
                                f8 = 1.0f;
                            }
                            I(childAt, f8);
                        }
                    }
                    I(childAt, f6);
                }
            } else {
                f2 = f7;
            }
            i2++;
            f7 = f2;
        }
        float f9 = f7;
        jpa jpaVar6 = this.e;
        if (jpaVar6 != null) {
            I(jpaVar6, actionModeFactor);
            float S14 = hl.S1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(jpaVar.getWidth() - hl.M(19.0f));
            this.e.setPivotY(jpaVar2.getHeight() / f9);
            this.e.setScaleX(S14);
            this.e.setScaleY(S14);
        }
        in inVar = this.f;
        if (inVar != null) {
            I(inVar, actionModeFactor);
            this.f.setTranslationX((-hl.M(16.0f)) * f4);
        }
        in inVar2 = this.h;
        if (inVar2 != null) {
            I(inVar2, actionModeFactor);
            this.h.setTranslationX((-hl.M(16.0f)) * f4);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f5;
            } else {
                f = 0.0f;
            }
            I(imageView, f);
            this.E.setScaleX(hl.S1(0.5f, 1.0f, f));
            this.E.setScaleY(hl.S1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            I(frameLayout, f5);
            RectF rectF = this.x0;
            p(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        zoa zoaVar = this.b;
        if (((Drawable) zoaVar.b) != null) {
            zoaVar.setVisibility(0);
            zoaVar.setAlpha(1.0f);
            zoaVar.setScaleX(1.0f);
            zoaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            zoaVar.setVisibility(i);
            zoaVar.setAlpha(actionModeFactor);
            zoaVar.setScaleX(hl.S1(0.6f, 1.0f, actionModeFactor));
            zoaVar.setScaleY(hl.S1(0.6f, 1.0f, actionModeFactor));
        }
        zoaVar.invalidate();
        invalidate();
    }

    public final void m() {
        boolean z;
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!C() || (searchListener != null && !searchListener.m())) && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!z() || !this.L) {
            z2 = false;
        }
        this.e0.a(z, z2);
        this.w.setEnabled(z);
    }

    public final void n() {
        n7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            m();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    public final void o(boolean z) {
        boolean z2;
        v43 v43Var;
        long j;
        if (this.L) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                this.L = false;
                this.s.clearFocus();
                if (z) {
                    hl.u1(this.s);
                }
                jpa jpaVar = this.d;
                if (jpaVar != null && jpaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    v43Var = v43.h;
                } else {
                    v43Var = v43.f;
                }
                fm0 fm0Var = this.c0;
                fm0Var.c = v43Var;
                e94 e94Var = fm0Var.h;
                if (e94Var != null) {
                    e94Var.c = v43Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                fm0Var.d = j;
                if (e94Var != null) {
                    e94Var.d = j;
                }
                fm0Var.a(false, z());
                l();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j0 = true;
        lq7.e().b(this, lq7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j0 = false;
        this.i0 = false;
        lq7.e().n(this, lq7.q4);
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
            if (!A(childAt) && childAt.getVisibility() != 8) {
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
                        g = tn8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (tn8.g(currentActionBarHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (tn8.g(currentActionBarHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, g22, measuredWidth + i5, measuredHeight + g22);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int M2;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int i4 = rowTop + currentActionBarHeight + this.h0;
        zoa zoaVar = this.b;
        boolean z2 = true;
        if (((Drawable) zoaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((currentActionBarHeight - hl.M(46.0f)) / 2) + rowTop;
        J(zoaVar, hl.M(6.0f), M3, 0);
        jpa jpaVar = this.d;
        float f2 = 0.0f;
        if (jpaVar != null && jpaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float w = w(true);
        if (z) {
            M = hl.M(64.0f);
        } else {
            M = hl.M(18.0f);
        }
        if (f <= 0.0f && w <= 0.0f) {
            M2 = 0;
        } else {
            M2 = hl.M(18.0f) + ((int) (f + w));
        }
        int max = Math.max(Math.max(M, M2), this.B0);
        xc8 xc8Var = this.c;
        if (xc8Var.b != max) {
            xc8Var.b = max;
            xc8Var.requestLayout();
        }
        J(xc8Var, 0, rowTop, 0);
        xc8Var.getLayoutParams().height = currentActionBarHeight;
        jpa jpaVar2 = this.d;
        if (jpaVar2 != null) {
            J(jpaVar2, 0, rowTop, hl.M(10.0f));
            this.d.getLayoutParams().height = currentActionBarHeight;
        }
        jpa jpaVar3 = this.e;
        if (jpaVar3 != null) {
            J(jpaVar3, 0, rowTop, hl.M(10.0f));
            this.e.getLayoutParams().height = currentActionBarHeight;
        }
        if (this.f != null) {
            jpa jpaVar4 = this.e;
            if (jpaVar4 != null) {
                f2 = jpaVar4.getTargetPillWidth();
            }
            int M4 = hl.M(18.0f) + ((int) f2);
            in inVar = this.h;
            if (inVar == null || inVar.getTag() == null) {
                z2 = false;
            }
            in inVar2 = this.f;
            if (z2) {
                int i5 = (currentActionBarHeight / 2) + rowTop;
                J(inVar2, hl.M(66.0f), i5 - hl.M(22.0f), M4);
                this.f.getLayoutParams().height = hl.M(22.0f);
                J(this.h, hl.M(66.0f), hl.M(1.0f) + i5, M4);
                this.h.getLayoutParams().height = hl.M(18.0f);
            } else {
                J(inVar2, hl.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = currentActionBarHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = hl.M(6.0f);
            if (this.G) {
                i3 = hl.M(52.0f);
            } else {
                i3 = 0;
            }
            J(frameLayout, searchPillLeft, M3, M5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            J(imageView, 0, M3, hl.M(6.0f));
        }
        fpa fpaVar = this.n;
        if (fpaVar != null) {
            J(fpaVar, 0, M3, hl.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.C0;
    }

    public final float p(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = hl.M(6.0f);
        float M2 = hl.M(23.0f);
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        jpa jpaVar = this.d;
        float f6 = 0.0f;
        if (jpaVar != null && jpaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        jpa jpaVar2 = this.e;
        if (jpaVar2 != null) {
            f2 = jpaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * hl.M(12.0f);
                float S1 = hl.S1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.G) {
                    f6 = (M2 * 2.0f) + M;
                }
                rectF.set(getSearchPillLeft() + M3, currentActionBarHeight - S1, (width - f6) - M3, currentActionBarHeight + S1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = hl.S1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float S12 = hl.S1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - w(false);
        float max = width2 - Math.max(f, f9);
        float f11 = currentActionBarHeight - M2;
        float f12 = currentActionBarHeight + M2;
        if (S12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = uv6.B(1.0f, S12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - B;
            width2 = f13 + B;
            float f15 = M2 * S12;
            float f16 = currentActionBarHeight - f15;
            f5 = currentActionBarHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(hl.S1(max, getSearchPillLeft(), f8), hl.S1(f4, f11, f8), hl.S1(width2, getWidth() - M, f8), hl.S1(f5, f12, f8));
        return hl.S1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean q(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = hl.M(6.0f);
            float M3 = hl.M(23.0f);
            float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                hg9 hg9Var = (hg9) ((apa) view);
                float M4 = hl.M(6.0f);
                rectF.set(M4, M4, hg9Var.getWidth() - M, hg9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, currentActionBarHeight - M3, width, currentActionBarHeight + M3);
            }
            rectF.set(hl.S1(rectF.left, f, actionModeFactor), hl.S1(rectF.top, currentActionBarHeight - M3, actionModeFactor), hl.S1(rectF.right, width, actionModeFactor), hl.S1(rectF.bottom, currentActionBarHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final jpa r() {
        if (this.e == null) {
            jpa jpaVar = new jpa(getContext(), this, true);
            this.e = jpaVar;
            View view = this.b;
            addView(jpaVar, indexOfChild(view), rwe.e(-2, -2, 53));
            in inVar = new in(getContext(), true, true, true);
            this.f = inVar;
            inVar.setTextSize(hl.M(18.0f));
            this.f.setTypeface(hl.o());
            this.f.setTextColor(this.n0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, v43.h);
            addView(this.f, indexOfChild(view), rwe.e(-1, -2, 51));
            l();
        }
        return this.e;
    }

    public final void s() {
        ll0 ll0Var = this.V;
        if (ll0Var == null) {
            ll0Var = this.S;
        }
        if (ll0Var == null) {
            return;
        }
        bl0 bl0Var = this.U;
        if (bl0Var == null) {
            bl0Var = this.T;
        }
        jl0 c = ll0Var.c(this, null, false);
        c.q(bl0Var);
        tn8.r(c, hl.M(23.0f), 6.0f);
        this.N = c;
        jl0 c2 = ll0Var.c(this, null, false);
        c2.q(bl0Var);
        tn8.r(c2, hl.M(23.0f), 6.0f);
        this.O = c2;
        jl0 c3 = ll0Var.c(this, null, false);
        c3.q(bl0Var);
        tn8.r(c3, hl.M(23.0f), 6.0f);
        this.P = c3;
        jl0 c4 = ll0Var.c(this, null, false);
        c4.q(bl0Var);
        tn8.r(c4, hl.M(23.0f), 6.0f);
        this.Q = c4;
        this.R = hl.M(23.0f);
        invalidate();
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.f0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        l();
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
        zoa zoaVar = this.b;
        Drawable drawable = (Drawable) zoaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        e94 e94Var = (e94) zoaVar.f;
        if (drawable != null && ((cpa) zoaVar.h).z()) {
            zoaVar.c(mutate);
            zoaVar.c = (Drawable) zoaVar.b;
            e94Var.c(0.0f);
            e94Var.a(1.0f);
        } else {
            zoaVar.c(mutate);
        }
        if (!z) {
            l();
            requestLayout();
        }
    }

    public void setButtonsGlass(ll0 ll0Var) {
        this.V = ll0Var;
        if (this.S != null) {
            s();
        }
    }

    public void setButtonsGlassColorProvider(bl0 bl0Var) {
        this.U = bl0Var;
        if (bl0Var == null) {
            bl0Var = this.T;
        }
        jl0 jl0Var = this.N;
        if (jl0Var != null) {
            jl0Var.q(bl0Var);
            this.O.q(bl0Var);
            this.P.q(bl0Var);
            this.Q.q(bl0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        jpa jpaVar = this.d;
        if (jpaVar != null) {
            jpaVar.setEnabled(z);
        }
        fpa fpaVar = this.n;
        if (fpaVar != null) {
            fpaVar.setEnabled(z);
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
        h15 h15Var = this.w0;
        if (h15Var != null) {
            h15Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.u0 = z;
    }

    public void setMenuOverlayProvider(fgc fgcVar) {
        this.W = fgcVar;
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
        if (view != null && !(view instanceof apa)) {
            wd6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((hg9) ((apa) view2)).setSearchCloseMorph(0.0f);
            I(this.F, 1.0f);
        }
        this.F = view;
        l();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        v();
        this.x.setText(charSequence);
        TextView textView = this.x;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        m();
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

    public void setSearchItem(kpa kpaVar) {
        if (kpaVar == null && this.I != null && this.L) {
            o(true);
        }
        this.I = kpaVar;
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.c(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!z()) {
            setSubtitle(charSequence);
            return;
        }
        xc8 xc8Var = this.c;
        xpa xpaVar = (xpa) xc8Var.d;
        if (xpaVar != null && xpaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals((CharSequence) xc8Var.f, charSequence)) {
            xc8Var.f = charSequence;
            xpa xpaVar2 = (xpa) xc8Var.e;
            if (xpaVar2 == null) {
                xpaVar2 = xc8Var.a();
                xc8Var.e = xpaVar2;
            }
            xpa xpaVar3 = (xpa) xc8Var.d;
            xc8Var.d = xpaVar2;
            xc8Var.e = xpaVar3;
            xpaVar2.animate().cancel();
            ((xpa) xc8Var.d).l(charSequence, false);
            ((xpa) xc8Var.d).setVisibility(0);
            ((xpa) xc8Var.d).setAlpha(0.0f);
            ((xpa) xc8Var.d).setTranslationY(hl.M(6.0f));
            ViewPropertyAnimator duration = ((xpa) xc8Var.d).animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).start();
            xpaVar3.animate().cancel();
            xpaVar3.animate().alpha(0.0f).translationY(-hl.M(6.0f)).setDuration(380L).setInterpolator(v43Var).withEndAction(new bpa(xpaVar3, (byte) 0)).start();
            xc8Var.requestLayout();
        } else if (!TextUtils.equals((CharSequence) xc8Var.f, charSequence)) {
            xc8Var.c(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.r0 = true;
        this.l0 = i;
        this.c.d();
    }

    public void setTitle(CharSequence charSequence) {
        xc8 xc8Var = this.c;
        int i = 0;
        xc8Var.b(0);
        xpa[] xpaVarArr = (xpa[]) xc8Var.c;
        xpa xpaVar = xpaVarArr[1];
        if (xpaVar != null) {
            xpaVar.animate().cancel();
            xpaVarArr[1].setVisibility(8);
        }
        xpaVarArr[0].animate().cancel();
        xpaVarArr[0].setAlpha(1.0f);
        xpaVarArr[0].setTranslationY(0.0f);
        xpaVarArr[0].k(charSequence);
        xpa xpaVar2 = xpaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        xpaVar2.setVisibility(i);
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
            l();
        }
    }

    public final fpa t(String str) {
        if (this.n == null) {
            fpa fpaVar = new fpa(getContext(), this, str);
            this.n = fpaVar;
            addView(fpaVar, indexOfChild(this.b), rwe.e(-2, 46, 53));
            l();
        }
        return this.n;
    }

    public final jpa u() {
        if (this.d == null) {
            jpa jpaVar = new jpa(getContext(), this, false);
            this.d = jpaVar;
            addView(jpaVar, indexOfChild(this.b), rwe.e(-2, -2, 53));
            l();
        }
        return this.d;
    }

    @Override
    public final void updateColors() {
        G();
        this.c.d();
        this.b.d();
        jpa jpaVar = this.d;
        if (jpaVar != null) {
            jpaVar.h();
        }
        jpa jpaVar2 = this.e;
        if (jpaVar2 != null) {
            jpaVar2.h();
        }
        in inVar = this.f;
        if (inVar != null) {
            inVar.setTextColor(this.n0);
        }
        fpa fpaVar = this.n;
        if (fpaVar != null) {
            fpaVar.c();
        }
        in inVar2 = this.h;
        if (inVar2 != null) {
            inVar2.setTextColor(this.l0);
        }
        if (this.s != null) {
            N();
        }
        jl0 jl0Var = this.N;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        jl0 jl0Var2 = this.O;
        if (jl0Var2 != null) {
            jl0Var2.updateColors();
        }
        invalidate();
    }

    public final void v() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), rwe.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, rwe.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, hl.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, rwe.o(-2, -1));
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
        this.s.setCursorSize(hl.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.J;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 25));
        this.s.addTextChangedListener(new xj6(this, (byte) 14));
        this.y.addView(this.s, rwe.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(xd6.M0(2131752056, null));
        this.w.setOnClickListener(new yoa(this, (byte) 1));
        this.r.addView(this.w, rwe.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(xd6.M0(2131751998, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new yoa(this, (byte) 2));
        addView(this.E, rwe.e(46, 46, 53));
        N();
        m();
        B(2, this.e0.e, 0.0f, null);
    }

    public final float w(boolean z) {
        float actionModeFactor;
        fpa fpaVar = this.n;
        if (fpaVar != null) {
            if (fpaVar.getVisibility() != 8 || !z) {
                fpa fpaVar2 = this.n;
                if (z) {
                    actionModeFactor = fpaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * fpaVar2.getVisibleFactor();
                }
                return (hl.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void x() {
        jpa jpaVar = this.e;
        if (jpaVar != null && this.M) {
            this.M = false;
            jpaVar.f();
            this.d0.a(false, z());
            l();
            this.b.b(false, z());
            lq7.e().k(lq7.u4, new Object[0]);
        }
    }

    public final boolean y() {
        if (this.e != null && this.M) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        if (this.i0 && this.j0) {
            return true;
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void X(float f, int i) {
    }
}
