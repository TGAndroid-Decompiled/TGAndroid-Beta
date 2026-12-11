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
public abstract class p65 extends e {
    public ms0 E;
    public int F;
    public pa6 G;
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
    public final m65 a;
    public final m65 b;
    public ye9 c;
    public Drawable d;
    public k3b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public o65 s;
    public float w;
    public final Canvas x;
    public float y;

    public p65() {
        super(null);
        int i = jwb.Ek;
        int i2 = jwb.Fk;
        int i3 = jwb.Gk;
        int i4 = jwb.Hk;
        this.a = new m65(i, i2, i3, i4, null, (byte) 0);
        m65 m65Var = new m65(i, i2, i3, i4, null, (byte) 1);
        this.b = m65Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        m65Var.n = true;
        this.Q = -1;
    }

    public boolean A0() {
        return this instanceof t7b;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232755).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(jwb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            i = 0;
        } else {
            i = am.m;
        }
        this.J = i;
        this.s = new o65(this, getParentActivity());
        if (this.simpleActionBar == null) {
            iq5 iq5Var2 = this.parentLayout;
            if (iq5Var2 != null && ((ActionBarLayout) iq5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new ye9(context, null);
        pa6 m0 = m0(context);
        this.G = m0;
        this.c.setLayoutManager(m0);
        pa6 pa6Var = this.G;
        if (pa6Var instanceof dh4) {
            ((dh4) pa6Var).R = true;
        }
        df9 l0 = l0();
        this.c.setAdapter(l0);
        boolean z = l0 instanceof rhc;
        ye9 ye9Var = this.c;
        if (z) {
            d32 d32Var = new d32(this, (byte) 2);
            int M = am.M(12.0f);
            float M2 = am.M(16.0f);
            ye9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(ye9Var, d32Var, sparseIntArray, (byte) 3), new d32(sparseIntArray, (byte) 8));
            ye9Var.A1((ykc) pair.first, (ykc) pair.second, M, M2, true);
        } else {
            ye9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new pq2(this, (byte) 17));
        this.E = new ms0(context);
        o65 o65Var = this.s;
        k3b n0 = n0();
        this.e = n0;
        o65Var.addView(n0, b1f.c(-2.0f, -1));
        this.s.addView(this.E, b1f.c(-2.0f, -1));
        j0();
        this.s.addView(q0());
        this.fragmentView = this.s;
        ii2 ii2Var = new ii2(this, (byte) 22);
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(ii2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(ii2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        y0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 7), jwb.Ak, jwb.Bk, jwb.Ck, jwb.Dk, jwb.Ek, jwb.Fk, jwb.Gk, jwb.Hk, jwb.Ik, jwb.Kk, jwb.Lk, jwb.Jk, jwb.Ok);
    }

    public void i0() {
        ye9 ye9Var = this.c;
        if (ye9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            ye9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !jwb.I.o()) {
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

    public void j0() {
        this.s.addView(this.c, b1f.c(-1.0f, -1));
    }

    public final void k0(String str, CharSequence charSequence, FrameLayout frameLayout, rp0 rp0Var) {
        ms0 ms0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.e;
        ((TextView) ms0Var.b).setText(str);
        hc6 hc6Var = (hc6) ms0Var.c;
        hc6Var.setText(charSequence);
        hc6Var.setMaxWidth(xl5.a(hc6Var.getText(), hc6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ms0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, b1f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (rp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(rp0Var, b1f.e(-1, -2, 1));
            frameLayout2.setClickable(rp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ms0Var.requestLayout();
    }

    public abstract df9 l0();

    public pa6 m0(Context context) {
        if (this.H) {
            return new dh4((am.M(68.0f) + this.J) - am.M(16.0f), this.c);
        }
        return new pa6();
    }

    public k3b n0() {
        return new xb(getParentActivity(), (byte) 3);
    }

    public boolean o0() {
        return !(this instanceof t7b);
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        z0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        k3b k3bVar = this.e;
        if (k3bVar != null) {
            k3bVar.setPaused(true);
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
            int themedColor = getThemedColor(jwb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            k3b k3bVar = this.e;
            if (k3bVar != null && k3bVar.a != null && this.s != null) {
                y0();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public View p0(Context context) {
        vb vbVar = new vb((byte) 14, (Activity) context, this);
        vbVar.setTag(-33024);
        return vbVar;
    }

    public final FrameLayout q0() {
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            return qtaVar;
        }
        return this.actionBar;
    }

    public float r0() {
        return 0.0f;
    }

    public View s0() {
        return this.c;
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
        z0(z);
        return showDialog;
    }

    public void v0() {
        View view;
        int i;
        ye9 ye9Var = this.c;
        if (ye9Var != null && ye9Var.getChildCount() > 0) {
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

    public final Paint w0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        m65 m65Var = this.b;
        m65Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return m65Var.f;
    }

    public final void x0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            m65 m65Var = this.a;
            m65Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), m65Var.f);
            canvas.restore();
        }
    }

    public final void y0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(jwb.h5));
                if (this.actionBar != null) {
                    int x0 = jwb.x0(null, jwb.Ik, false);
                    if (x0 != this.O) {
                        this.O = x0;
                        this.actionBar.L(x0, false);
                    }
                    int o = vo2.o(x0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.K(o, false);
                    }
                }
                this.e.a.g();
                ms0 ms0Var = this.E;
                if (ms0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) ms0Var.b;
                    if (z) {
                        int i = jwb.G6;
                        textView.setTextColor(jwb.x0(null, i, false));
                        ((hc6) this.E.c).setTextColor(jwb.x0(null, i, false));
                        ((hc6) this.E.c).setLinkTextColor(jwb.x0(null, jwb.Xc, false));
                    } else {
                        int i2 = jwb.Ik;
                        textView.setTextColor(jwb.x0(null, i2, false));
                        ((hc6) this.E.c).setTextColor(jwb.x0(null, i2, false));
                        ((hc6) this.E.c).setLinkTextColor(jwb.x0(null, jwb.Xc, false));
                    }
                }
                x0();
            }
        }
    }

    public final void z0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public void t0(boolean z) {
    }

    public void u0(float f) {
    }
}
