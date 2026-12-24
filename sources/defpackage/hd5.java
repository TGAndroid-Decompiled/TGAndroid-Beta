package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class hd5 extends e {
    public au0 H;
    public int I;
    public di6 J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public final Paint O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final ed5 a;
    public final ed5 b;
    public uo9 c;
    public Drawable d;
    public teb e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public gd5 s;
    public float w;
    public final Canvas x;
    public float y;

    public hd5() {
        super(null);
        int i = l8c.yk;
        int i2 = l8c.zk;
        int i3 = l8c.Ak;
        int i4 = l8c.Bk;
        this.a = new ed5(i, i2, i3, i4, null, (byte) 0);
        ed5 ed5Var = new ed5(i, i2, i3, i4, null, (byte) 1);
        this.b = ed5Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        ed5Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        uo9 uo9Var = this.c;
        if (uo9Var != null && uo9Var.getChildCount() > 0) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.getChildCount()) {
                    view = this.c.getChildAt(i2);
                    this.c.getClass();
                    i = RecyclerView.U(view);
                    if (i >= 0 && view.getTop() < Integer.MAX_VALUE) {
                        view.getTop();
                        break;
                    }
                    i2++;
                } else {
                    view = null;
                    i = -1;
                    break;
                }
            }
            if (view != null) {
                this.T = i;
                this.U = view.getTop();
            }
        }
    }

    public final Paint D0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        ed5 ed5Var = this.b;
        ed5Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return ed5Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            ed5 ed5Var = this.a;
            ed5Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), ed5Var.f);
            canvas.restore();
        }
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(l8c.b5));
                if (this.actionBar != null) {
                    int v0 = l8c.v0(null, l8c.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.L(v0, false);
                    }
                    int p = or2.p(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.t0 != p) {
                        aVar.K(p, false);
                    }
                }
                this.e.a.g();
                au0 au0Var = this.H;
                if (au0Var != null) {
                    boolean z = this.Q;
                    TextView textView = (TextView) au0Var.b;
                    if (z) {
                        int i = l8c.A6;
                        textView.setTextColor(l8c.v0(null, i, false));
                        ((vj6) this.H.c).setTextColor(l8c.v0(null, i, false));
                        ((vj6) this.H.c).setLinkTextColor(l8c.v0(null, l8c.Rc, false));
                    } else {
                        int i2 = l8c.Ck;
                        textView.setTextColor(l8c.v0(null, i2, false));
                        ((vj6) this.H.c).setTextColor(l8c.v0(null, i2, false));
                        ((vj6) this.H.c).setLinkTextColor(l8c.v0(null, l8c.Rc, false));
                    }
                }
                E0();
            }
        }
    }

    public final void G0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean H0() {
        return this instanceof djb;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232760).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(l8c.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            i = 0;
        } else {
            i = cn.m;
        }
        this.M = i;
        this.s = new gd5(this, getParentActivity());
        if (this.simpleActionBar == null) {
            hx5 hx5Var2 = this.parentLayout;
            if (hx5Var2 != null && ((ActionBarLayout) hx5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new uo9(context, null);
        di6 s0 = s0(context);
        this.J = s0;
        this.c.setLayoutManager(s0);
        di6 di6Var = this.J;
        if (di6Var instanceof mm4) {
            ((mm4) di6Var).R = true;
        }
        zo9 r0 = r0();
        this.c.setAdapter(r0);
        boolean z = r0 instanceof suc;
        uo9 uo9Var = this.c;
        if (z) {
            c52 c52Var = new c52(this, (byte) 2);
            int M = cn.M(12.0f);
            float M2 = cn.M(16.0f);
            uo9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(uo9Var, c52Var, sparseIntArray, (byte) 3), new c52(sparseIntArray, (byte) 8));
            uo9Var.B1((lyc) pair.first, (lyc) pair.second, M, M2, true);
        } else {
            uo9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new bt2(this, (byte) 18));
        this.H = new au0(context);
        gd5 gd5Var = this.s;
        teb t0 = t0();
        this.e = t0;
        gd5Var.addView(t0, mgf.c(-2.0f, -1));
        this.s.addView(this.H, mgf.c(-2.0f, -1));
        p0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        bl2 bl2Var = new bl2(this, (byte) 22);
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231249);
            this.simpleActionBar.setActionBarMenuOnItemClick(bl2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setActionBarMenuOnItemClick(bl2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 7), l8c.uk, l8c.vk, l8c.wk, l8c.xk, l8c.yk, l8c.zk, l8c.Ak, l8c.Bk, l8c.Ck, l8c.Ek, l8c.Fk, l8c.Dk, l8c.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !l8c.I.o()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void o0() {
        uo9 uo9Var = this.c;
        if (uo9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            uo9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        G0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        teb tebVar = this.e;
        if (tebVar != null) {
            tebVar.setPaused(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.e.setPaused(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            int themedColor = getThemedColor(l8c.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            teb tebVar = this.e;
            if (tebVar != null && tebVar.a != null && this.s != null) {
                F0();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void p0() {
        this.s.addView(this.c, mgf.c(-1.0f, -1));
    }

    public final void q0(String str, CharSequence charSequence, FrameLayout frameLayout, hr0 hr0Var) {
        au0 au0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) au0Var.e;
        ((TextView) au0Var.b).setText(str);
        vj6 vj6Var = (vj6) au0Var.c;
        vj6Var.setText(charSequence);
        vj6Var.setMaxWidth(ws5.a(vj6Var.getText(), vj6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) au0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, mgf.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (hr0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(hr0Var, mgf.e(-1, -2, 1));
            frameLayout2.setClickable(hr0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        au0Var.requestLayout();
    }

    public abstract zo9 r0();

    public di6 s0(Context context) {
        if (this.K) {
            return new mm4((cn.M(68.0f) + this.M) - cn.M(16.0f), this.c);
        }
        return new di6();
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        boolean z;
        Dialog showDialog = super.showDialog(dialog);
        if (showDialog != null) {
            z = true;
        } else {
            z = false;
        }
        G0(z);
        return showDialog;
    }

    public teb t0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean u0() {
        return !(this instanceof djb);
    }

    public View w0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout x0() {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            return v4bVar;
        }
        return this.actionBar;
    }

    public float y0() {
        return 0.0f;
    }

    public View z0() {
        return this.c;
    }

    public void A0(boolean z) {
    }

    public void B0(float f) {
    }
}
