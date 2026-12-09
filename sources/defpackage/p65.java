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
    public ls0 E;
    public int F;
    public ra6 G;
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
    public hf9 c;
    public Drawable d;
    public o3b e;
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
        int i = nwb.Ek;
        int i2 = nwb.Fk;
        int i3 = nwb.Gk;
        int i4 = nwb.Hk;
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

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232755).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(nwb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            i = 0;
        } else {
            i = bm.m;
        }
        this.J = i;
        this.s = new o65(this, getParentActivity());
        if (this.simpleActionBar == null) {
            jq5 jq5Var2 = this.parentLayout;
            if (jq5Var2 != null && ((ActionBarLayout) jq5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new hf9(context, null);
        ra6 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        ra6 ra6Var = this.G;
        if (ra6Var instanceof eh4) {
            ((eh4) ra6Var).R = true;
        }
        mf9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof bic;
        hf9 hf9Var = this.c;
        if (z) {
            h32 h32Var = new h32(this, (byte) 2);
            int M = bm.M(12.0f);
            float M2 = bm.M(16.0f);
            hf9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(hf9Var, h32Var, sparseIntArray, (byte) 3), new h32(sparseIntArray, (byte) 7));
            hf9Var.A1((hlc) pair.first, (hlc) pair.second, M, M2, true);
        } else {
            hf9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new qq2(this, (byte) 17));
        this.E = new ls0(context);
        o65 o65Var = this.s;
        o3b m0 = m0();
        this.e = m0;
        o65Var.addView(m0, k1f.c(-2.0f, -1));
        this.s.addView(this.E, k1f.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        op2 op2Var = new op2(this, (byte) 21);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(op2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(op2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 7), nwb.Ak, nwb.Bk, nwb.Ck, nwb.Dk, nwb.Ek, nwb.Fk, nwb.Gk, nwb.Hk, nwb.Ik, nwb.Kk, nwb.Lk, nwb.Jk, nwb.Ok);
    }

    public void h0() {
        hf9 hf9Var = this.c;
        if (hf9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            hf9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, k1f.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !nwb.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, qp0 qp0Var) {
        ls0 ls0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) ls0Var.e;
        ((TextView) ls0Var.b).setText(str);
        ic6 ic6Var = (ic6) ls0Var.c;
        ic6Var.setText(charSequence);
        ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ls0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, k1f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (qp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(qp0Var, k1f.e(-1, -2, 1));
            frameLayout2.setClickable(qp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ls0Var.requestLayout();
    }

    public abstract mf9 k0();

    public ra6 l0(Context context) {
        if (this.H) {
            return new eh4((bm.M(68.0f) + this.J) - bm.M(16.0f), this.c);
        }
        return new ra6();
    }

    public o3b m0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof y7b);
    }

    public View o0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        y0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        o3b o3bVar = this.e;
        if (o3bVar != null) {
            o3bVar.setPaused(true);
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
            int themedColor = getThemedColor(nwb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            o3b o3bVar = this.e;
            if (o3bVar != null && o3bVar.a != null && this.s != null) {
                x0();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final FrameLayout p0() {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            return xtaVar;
        }
        return this.actionBar;
    }

    public float q0() {
        return 0.0f;
    }

    public View r0() {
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
        y0(z);
        return showDialog;
    }

    public void u0() {
        View view;
        int i;
        hf9 hf9Var = this.c;
        if (hf9Var != null && hf9Var.getChildCount() > 0) {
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

    public final Paint v0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        m65 m65Var = this.b;
        m65Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return m65Var.f;
    }

    public final void w0() {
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

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(nwb.h5));
                if (this.actionBar != null) {
                    int x0 = nwb.x0(null, nwb.Ik, false);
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
                ls0 ls0Var = this.E;
                if (ls0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) ls0Var.b;
                    if (z) {
                        int i = nwb.G6;
                        textView.setTextColor(nwb.x0(null, i, false));
                        ((ic6) this.E.c).setTextColor(nwb.x0(null, i, false));
                        ((ic6) this.E.c).setLinkTextColor(nwb.x0(null, nwb.Xc, false));
                    } else {
                        int i2 = nwb.Ik;
                        textView.setTextColor(nwb.x0(null, i2, false));
                        ((ic6) this.E.c).setTextColor(nwb.x0(null, i2, false));
                        ((ic6) this.E.c).setLinkTextColor(nwb.x0(null, nwb.Xc, false));
                    }
                }
                w0();
            }
        }
    }

    public final void y0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean z0() {
        return this instanceof y7b;
    }

    public void s0(boolean z) {
    }

    public void t0(float f) {
    }
}
