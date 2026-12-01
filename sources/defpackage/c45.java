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
public abstract class c45 extends e {
    public or0 E;
    public int F;
    public b86 G;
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
    public final z35 a;
    public final z35 b;
    public tb9 c;
    public Drawable d;
    public d0b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public b45 s;
    public float w;
    public final Canvas x;
    public float y;

    public c45() {
        super(null);
        int i = ctb.Gk;
        int i2 = ctb.Hk;
        int i3 = ctb.Ik;
        int i4 = ctb.Jk;
        this.a = new z35(i, i2, i3, i4, null, (byte) 0);
        z35 z35Var = new z35(i, i2, i3, i4, null, (byte) 1);
        this.b = z35Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        z35Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232747).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(ctb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            i = 0;
        } else {
            i = gl.m;
        }
        this.J = i;
        this.s = new b45(this, getParentActivity());
        if (this.simpleActionBar == null) {
            xn5 xn5Var2 = this.parentLayout;
            if (xn5Var2 != null && ((ActionBarLayout) xn5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new tb9(context, null);
        b86 k0 = k0(context);
        this.G = k0;
        this.c.setLayoutManager(k0);
        b86 b86Var = this.G;
        if (b86Var instanceof rf4) {
            ((rf4) b86Var).R = true;
        }
        bc9 j0 = j0();
        this.c.setAdapter(j0);
        boolean z = j0 instanceof oec;
        tb9 tb9Var = this.c;
        if (z) {
            l22 l22Var = new l22(this, (byte) 2);
            int M = gl.M(12.0f);
            float M2 = gl.M(16.0f);
            tb9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(tb9Var, l22Var, sparseIntArray, (byte) 3), new l22(sparseIntArray, (byte) 7));
            tb9Var.z1((thc) pair.first, (thc) pair.second, M, M2, true);
        } else {
            tb9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new tp2(this, (byte) 16));
        this.E = new or0(context);
        b45 b45Var = this.s;
        d0b l0 = l0();
        this.e = l0;
        b45Var.addView(l0, uxe.c(-2.0f, -1));
        this.s.addView(this.E, uxe.c(-2.0f, -1));
        h0();
        this.s.addView(o0());
        this.fragmentView = this.s;
        ro2 ro2Var = new ro2(this, (byte) 21);
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.setBackground(null);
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
        w0();
        return this.fragmentView;
    }

    public void g0() {
        tb9 tb9Var = this.c;
        if (tb9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            tb9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v4f.a(new e10(this, (byte) 7), ctb.Ck, ctb.Dk, ctb.Ek, ctb.Fk, ctb.Gk, ctb.Hk, ctb.Ik, ctb.Jk, ctb.Kk, ctb.Mk, ctb.Nk, ctb.Lk, ctb.Qk);
    }

    public void h0() {
        this.s.addView(this.c, uxe.c(-1.0f, -1));
    }

    public final void i0(String str, CharSequence charSequence, FrameLayout frameLayout, to0 to0Var) {
        or0 or0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) or0Var.e;
        ((TextView) or0Var.b).setText(str);
        t96 t96Var = (t96) or0Var.c;
        t96Var.setText(charSequence);
        t96Var.setMaxWidth(lj5.a(t96Var.getText(), t96Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) or0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, uxe.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (to0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(to0Var, uxe.e(-1, -2, 1));
            frameLayout2.setClickable(to0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        or0Var.requestLayout();
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !ctb.I.o()) {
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

    public abstract bc9 j0();

    public b86 k0(Context context) {
        if (this.H) {
            return new rf4((gl.M(68.0f) + this.J) - gl.M(16.0f), this.c);
        }
        return new b86();
    }

    public d0b l0() {
        return new ub(getParentActivity(), (byte) 3);
    }

    public boolean m0() {
        return !(this instanceof l4b);
    }

    public View n0(Context context) {
        sb sbVar = new sb((byte) 14, (Activity) context, this);
        sbVar.setTag(-33024);
        return sbVar;
    }

    public final FrameLayout o0() {
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            return kqaVar;
        }
        return this.actionBar;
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
        d0b d0bVar = this.e;
        if (d0bVar != null) {
            d0bVar.setPaused(true);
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
            int themedColor = getThemedColor(ctb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            d0b d0bVar = this.e;
            if (d0bVar != null && d0bVar.a != null && this.s != null) {
                w0();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public float p0() {
        return 0.0f;
    }

    public View q0() {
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
        x0(z);
        return showDialog;
    }

    public void t0() {
        View view;
        int i;
        tb9 tb9Var = this.c;
        if (tb9Var != null && tb9Var.getChildCount() > 0) {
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

    public final Paint u0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        z35 z35Var = this.b;
        z35Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return z35Var.f;
    }

    public final void v0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            z35 z35Var = this.a;
            z35Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), z35Var.f);
            canvas.restore();
        }
    }

    public final void w0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(ctb.h5));
                if (this.actionBar != null) {
                    int w0 = ctb.w0(null, ctb.Kk, false);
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
                        int i = ctb.G6;
                        textView.setTextColor(ctb.w0(null, i, false));
                        ((t96) this.E.c).setTextColor(ctb.w0(null, i, false));
                        ((t96) this.E.c).setLinkTextColor(ctb.w0(null, ctb.Xc, false));
                    } else {
                        int i2 = ctb.Kk;
                        textView.setTextColor(ctb.w0(null, i2, false));
                        ((t96) this.E.c).setTextColor(ctb.w0(null, i2, false));
                        ((t96) this.E.c).setLinkTextColor(ctb.w0(null, ctb.Xc, false));
                    }
                }
                v0();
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
        return this instanceof l4b;
    }

    public void r0(boolean z) {
    }

    public void s0(float f) {
    }
}
