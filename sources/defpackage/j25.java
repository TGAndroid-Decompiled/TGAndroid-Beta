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
public abstract class j25 extends e {
    public dr0 E;
    public int F;
    public a66 G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public final Paint L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final g25 a;
    public final g25 b;
    public l99 c;
    public Drawable d;
    public sxa e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public i25 s;
    public float w;
    public final Canvas x;
    public float y;

    public j25() {
        super(null);
        int i = pqb.Gk;
        int i2 = pqb.Hk;
        int i3 = pqb.Ik;
        int i4 = pqb.Jk;
        this.a = new g25(i, i2, i3, i4, null, (byte) 0);
        g25 g25Var = new g25(i, i2, i3, i4, null, (byte) 1);
        this.b = g25Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        g25Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232747).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(pqb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            i = 0;
        } else {
            i = gl.m;
        }
        this.J = i;
        this.s = new i25(this, getParentActivity());
        if (this.simpleActionBar == null) {
            vl5 vl5Var2 = this.parentLayout;
            if (vl5Var2 != null && ((ActionBarLayout) vl5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new l99(context, null);
        a66 j0 = j0(context);
        this.G = j0;
        this.c.setLayoutManager(j0);
        a66 a66Var = this.G;
        if (a66Var instanceof pe4) {
            ((pe4) a66Var).R = true;
        }
        r99 i0 = i0();
        this.c.setAdapter(i0);
        boolean z = i0 instanceof ccc;
        l99 l99Var = this.c;
        if (z) {
            u12 u12Var = new u12(this, (byte) 2);
            int M = gl.M(12.0f);
            float M2 = gl.M(16.0f);
            l99Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(l99Var, u12Var, sparseIntArray, (byte) 3), new u12(sparseIntArray, (byte) 7));
            l99Var.w1((hfc) pair.first, (hfc) pair.second, M, M2, true);
        } else {
            l99Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new cp2(this, (byte) 15));
        this.E = new dr0(context);
        i25 i25Var = this.s;
        sxa k0 = k0();
        this.e = k0;
        i25Var.addView(k0, que.c(-2.0f, -1));
        this.s.addView(this.E, que.c(-2.0f, -1));
        g0();
        this.s.addView(n0());
        this.fragmentView = this.s;
        tg2 tg2Var = new tg2(this, (byte) 22);
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(tg2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(tg2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        w0();
        return this.fragmentView;
    }

    public void f0() {
        l99 l99Var = this.c;
        if (l99Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            l99Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void g0() {
        this.s.addView(this.c, que.c(-1.0f, -1));
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 7), pqb.Ck, pqb.Dk, pqb.Ek, pqb.Fk, pqb.Gk, pqb.Hk, pqb.Ik, pqb.Jk, pqb.Kk, pqb.Mk, pqb.Nk, pqb.Lk, pqb.Qk);
    }

    public final void h0(String str, CharSequence charSequence, FrameLayout frameLayout, io0 io0Var) {
        dr0 dr0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.e;
        ((TextView) dr0Var.b).setText(str);
        s76 s76Var = (s76) dr0Var.c;
        s76Var.setText(charSequence);
        s76Var.setMaxWidth(jh5.a(s76Var.getText(), s76Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) dr0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, que.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (io0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(io0Var, que.e(-1, -2, 1));
            frameLayout2.setClickable(io0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        dr0Var.requestLayout();
    }

    public abstract r99 i0();

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !pqb.I.o()) {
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

    public a66 j0(Context context) {
        if (this.H) {
            return new pe4((gl.M(68.0f) + this.J) - gl.M(16.0f), this.c);
        }
        return new a66();
    }

    public sxa k0() {
        return new ub(getParentActivity(), (byte) 3);
    }

    public boolean l0() {
        return !(this instanceof b2b);
    }

    public View m0(Context context) {
        sb sbVar = new sb((byte) 14, (Activity) context, this);
        sbVar.setTag(-33024);
        return sbVar;
    }

    public final FrameLayout n0() {
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            return vnaVar;
        }
        return this.actionBar;
    }

    public float o0() {
        return 0.0f;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        x0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        sxa sxaVar = this.e;
        if (sxaVar != null) {
            sxaVar.setPaused(true);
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
            int themedColor = getThemedColor(pqb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            sxa sxaVar = this.e;
            if (sxaVar != null && sxaVar.a != null && this.s != null) {
                w0();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public View p0() {
        return this.c;
    }

    public void s0() {
        View view;
        int i;
        l99 l99Var = this.c;
        if (l99Var != null && l99Var.getChildCount() > 0) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.getChildCount()) {
                    view = this.c.getChildAt(i2);
                    this.c.getClass();
                    i = RecyclerView.S(view);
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
                this.Q = i;
                this.R = view.getTop();
            }
        }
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
        x0(z);
        return showDialog;
    }

    public final Paint t0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        g25 g25Var = this.b;
        g25Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return g25Var.f;
    }

    public final void u0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            g25 g25Var = this.a;
            g25Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), g25Var.f);
            canvas.restore();
        }
    }

    public final void w0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(pqb.h5));
                if (this.actionBar != null) {
                    int w0 = pqb.w0(null, pqb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.H(w0, false);
                    }
                    int o = en2.o(w0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.G(o, false);
                    }
                }
                this.e.a.g();
                dr0 dr0Var = this.E;
                if (dr0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) dr0Var.b;
                    if (z) {
                        int i = pqb.G6;
                        textView.setTextColor(pqb.w0(null, i, false));
                        ((s76) this.E.c).setTextColor(pqb.w0(null, i, false));
                        ((s76) this.E.c).setLinkTextColor(pqb.w0(null, pqb.Xc, false));
                    } else {
                        int i2 = pqb.Kk;
                        textView.setTextColor(pqb.w0(null, i2, false));
                        ((s76) this.E.c).setTextColor(pqb.w0(null, i2, false));
                        ((s76) this.E.c).setLinkTextColor(pqb.w0(null, pqb.Xc, false));
                    }
                }
                u0();
            }
        }
    }

    public final void x0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean y0() {
        return this instanceof b2b;
    }

    public void q0(boolean z) {
    }

    public void r0(float f) {
    }
}
