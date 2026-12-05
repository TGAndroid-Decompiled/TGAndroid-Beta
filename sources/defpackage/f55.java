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
public abstract class f55 extends e {
    public bs0 E;
    public int F;
    public g96 G;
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
    public final c55 a;
    public final c55 b;
    public td9 c;
    public Drawable d;
    public k2b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public e55 s;
    public float w;
    public final Canvas x;
    public float y;

    public f55() {
        super(null);
        int i = lvb.Gk;
        int i2 = lvb.Hk;
        int i3 = lvb.Ik;
        int i4 = lvb.Jk;
        this.a = new c55(i, i2, i3, i4, null, (byte) 0);
        c55 c55Var = new c55(i, i2, i3, i4, null, (byte) 1);
        this.b = c55Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        c55Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232752).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(lvb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            i = 0;
        } else {
            i = pl.m;
        }
        this.J = i;
        this.s = new e55(this, getParentActivity());
        if (this.simpleActionBar == null) {
            zo5 zo5Var2 = this.parentLayout;
            if (zo5Var2 != null && ((ActionBarLayout) zo5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new td9(context, null);
        g96 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        g96 g96Var = this.G;
        if (g96Var instanceof wg4) {
            ((wg4) g96Var).R = true;
        }
        yd9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof ahc;
        td9 td9Var = this.c;
        if (z) {
            y22 y22Var = new y22(this, (byte) 2);
            int M = pl.M(12.0f);
            float M2 = pl.M(16.0f);
            td9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(td9Var, y22Var, sparseIntArray, (byte) 3), new y22(sparseIntArray, (byte) 7));
            td9Var.z1((gkc) pair.first, (gkc) pair.second, M, M2, true);
        } else {
            td9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new hq2(this, (byte) 16));
        this.E = new bs0(context);
        e55 e55Var = this.s;
        k2b m0 = m0();
        this.e = m0;
        e55Var.addView(m0, j0f.c(-2.0f, -1));
        this.s.addView(this.E, j0f.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        fp2 fp2Var = new fp2(this, (byte) 21);
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(fp2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(fp2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 7), lvb.Ck, lvb.Dk, lvb.Ek, lvb.Fk, lvb.Gk, lvb.Hk, lvb.Ik, lvb.Jk, lvb.Kk, lvb.Mk, lvb.Nk, lvb.Lk, lvb.Qk);
    }

    public void h0() {
        td9 td9Var = this.c;
        if (td9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            td9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, j0f.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !lvb.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, gp0 gp0Var) {
        bs0 bs0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.e;
        ((TextView) bs0Var.b).setText(str);
        ya6 ya6Var = (ya6) bs0Var.c;
        ya6Var.setText(charSequence);
        ya6Var.setMaxWidth(ok5.a(ya6Var.getText(), ya6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) bs0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, j0f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (gp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(gp0Var, j0f.e(-1, -2, 1));
            frameLayout2.setClickable(gp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        bs0Var.requestLayout();
    }

    public abstract yd9 k0();

    public g96 l0(Context context) {
        if (this.H) {
            return new wg4((pl.M(68.0f) + this.J) - pl.M(16.0f), this.c);
        }
        return new g96();
    }

    public k2b m0() {
        return new vb(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof t6b);
    }

    public View o0(Context context) {
        tb tbVar = new tb((byte) 14, (Activity) context, this);
        tbVar.setTag(-33024);
        return tbVar;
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
        k2b k2bVar = this.e;
        if (k2bVar != null) {
            k2bVar.setPaused(true);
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
            int themedColor = getThemedColor(lvb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            k2b k2bVar = this.e;
            if (k2bVar != null && k2bVar.a != null && this.s != null) {
                x0();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final FrameLayout p0() {
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            return nsaVar;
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
        td9 td9Var = this.c;
        if (td9Var != null && td9Var.getChildCount() > 0) {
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
        c55 c55Var = this.b;
        c55Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return c55Var.f;
    }

    public final void w0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            c55 c55Var = this.a;
            c55Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), c55Var.f);
            canvas.restore();
        }
    }

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(lvb.h5));
                if (this.actionBar != null) {
                    int w0 = lvb.w0(null, lvb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.L(w0, false);
                    }
                    int o = mo2.o(w0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.K(o, false);
                    }
                }
                this.e.a.g();
                bs0 bs0Var = this.E;
                if (bs0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) bs0Var.b;
                    if (z) {
                        int i = lvb.G6;
                        textView.setTextColor(lvb.w0(null, i, false));
                        ((ya6) this.E.c).setTextColor(lvb.w0(null, i, false));
                        ((ya6) this.E.c).setLinkTextColor(lvb.w0(null, lvb.Xc, false));
                    } else {
                        int i2 = lvb.Kk;
                        textView.setTextColor(lvb.w0(null, i2, false));
                        ((ya6) this.E.c).setTextColor(lvb.w0(null, i2, false));
                        ((ya6) this.E.c).setLinkTextColor(lvb.w0(null, lvb.Xc, false));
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
        return this instanceof t6b;
    }

    public void s0(boolean z) {
    }

    public void t0(float f) {
    }
}
