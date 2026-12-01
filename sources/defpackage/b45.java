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
public abstract class b45 extends e {
    public or0 E;
    public int F;
    public a86 G;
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
    public final y35 a;
    public final y35 b;
    public ub9 c;
    public Drawable d;
    public e0b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public a45 s;
    public float w;
    public final Canvas x;
    public float y;

    public b45() {
        super(null);
        int i = etb.Gk;
        int i2 = etb.Hk;
        int i3 = etb.Ik;
        int i4 = etb.Jk;
        this.a = new y35(i, i2, i3, i4, null, (byte) 0);
        y35 y35Var = new y35(i, i2, i3, i4, null, (byte) 1);
        this.b = y35Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        y35Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232748).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(etb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            i = 0;
        } else {
            i = gl.m;
        }
        this.J = i;
        this.s = new a45(this, getParentActivity());
        if (this.simpleActionBar == null) {
            wn5 wn5Var2 = this.parentLayout;
            if (wn5Var2 != null && ((ActionBarLayout) wn5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new ub9(context, null);
        a86 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        a86 a86Var = this.G;
        if (a86Var instanceof qf4) {
            ((qf4) a86Var).R = true;
        }
        cc9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof qec;
        ub9 ub9Var = this.c;
        if (z) {
            l22 l22Var = new l22(this, (byte) 2);
            int M = gl.M(12.0f);
            float M2 = gl.M(16.0f);
            ub9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(ub9Var, l22Var, sparseIntArray, (byte) 3), new l22(sparseIntArray, (byte) 7));
            ub9Var.z1((whc) pair.first, (whc) pair.second, M, M2, true);
        } else {
            ub9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new tp2(this, (byte) 16));
        this.E = new or0(context);
        a45 a45Var = this.s;
        e0b m0 = m0();
        this.e = m0;
        a45Var.addView(m0, vxe.c(-2.0f, -1));
        this.s.addView(this.E, vxe.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        ro2 ro2Var = new ro2(this, (byte) 21);
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            lqaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(ro2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(ro2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return w4f.a(new e10(this, (byte) 7), etb.Ck, etb.Dk, etb.Ek, etb.Fk, etb.Gk, etb.Hk, etb.Ik, etb.Jk, etb.Kk, etb.Mk, etb.Nk, etb.Lk, etb.Qk);
    }

    public void h0() {
        ub9 ub9Var = this.c;
        if (ub9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            ub9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, vxe.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !etb.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, to0 to0Var) {
        or0 or0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) or0Var.e;
        ((TextView) or0Var.b).setText(str);
        t96 t96Var = (t96) or0Var.c;
        t96Var.setText(charSequence);
        t96Var.setMaxWidth(kj5.a(t96Var.getText(), t96Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) or0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, vxe.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (to0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(to0Var, vxe.e(-1, -2, 1));
            frameLayout2.setClickable(to0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        or0Var.requestLayout();
    }

    public abstract cc9 k0();

    public a86 l0(Context context) {
        if (this.H) {
            return new qf4((gl.M(68.0f) + this.J) - gl.M(16.0f), this.c);
        }
        return new a86();
    }

    public e0b m0() {
        return new ub(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof m4b);
    }

    public View o0(Context context) {
        sb sbVar = new sb((byte) 14, (Activity) context, this);
        sbVar.setTag(-33024);
        return sbVar;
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
        e0b e0bVar = this.e;
        if (e0bVar != null) {
            e0bVar.setPaused(true);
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
            int themedColor = getThemedColor(etb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            e0b e0bVar = this.e;
            if (e0bVar != null && e0bVar.a != null && this.s != null) {
                x0();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final FrameLayout p0() {
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            return lqaVar;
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
        ub9 ub9Var = this.c;
        if (ub9Var != null && ub9Var.getChildCount() > 0) {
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
        y35 y35Var = this.b;
        y35Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return y35Var.f;
    }

    public final void w0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            y35 y35Var = this.a;
            y35Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), y35Var.f);
            canvas.restore();
        }
    }

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(etb.h5));
                if (this.actionBar != null) {
                    int w0 = etb.w0(null, etb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.L(w0, false);
                    }
                    int o = yn2.o(w0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.K(o, false);
                    }
                }
                this.e.a.g();
                or0 or0Var = this.E;
                if (or0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) or0Var.b;
                    if (z) {
                        int i = etb.G6;
                        textView.setTextColor(etb.w0(null, i, false));
                        ((t96) this.E.c).setTextColor(etb.w0(null, i, false));
                        ((t96) this.E.c).setLinkTextColor(etb.w0(null, etb.Xc, false));
                    } else {
                        int i2 = etb.Kk;
                        textView.setTextColor(etb.w0(null, i2, false));
                        ((t96) this.E.c).setTextColor(etb.w0(null, i2, false));
                        ((t96) this.E.c).setLinkTextColor(etb.w0(null, etb.Xc, false));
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
        return this instanceof m4b;
    }

    public void s0(boolean z) {
    }

    public void t0(float f) {
    }
}
