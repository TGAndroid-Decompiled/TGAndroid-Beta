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
public abstract class l55 extends e {
    public gs0 E;
    public int F;
    public l96 G;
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
    public final i55 a;
    public final i55 b;
    public ce9 c;
    public Drawable d;
    public t2b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public k55 s;
    public float w;
    public final Canvas x;
    public float y;

    public l55() {
        super(null);
        int i = svb.Ek;
        int i2 = svb.Fk;
        int i3 = svb.Gk;
        int i4 = svb.Hk;
        this.a = new i55(i, i2, i3, i4, null, (byte) 0);
        i55 i55Var = new i55(i, i2, i3, i4, null, (byte) 1);
        this.b = i55Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        i55Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232752).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(svb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            i = 0;
        } else {
            i = ul.m;
        }
        this.J = i;
        this.s = new k55(this, getParentActivity());
        if (this.simpleActionBar == null) {
            fp5 fp5Var2 = this.parentLayout;
            if (fp5Var2 != null && ((ActionBarLayout) fp5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new ce9(context, null);
        l96 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        l96 l96Var = this.G;
        if (l96Var instanceof ah4) {
            ((ah4) l96Var).R = true;
        }
        ie9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof hhc;
        ce9 ce9Var = this.c;
        if (z) {
            d32 d32Var = new d32(this, (byte) 2);
            int M = ul.M(12.0f);
            float M2 = ul.M(16.0f);
            ce9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(ce9Var, d32Var, sparseIntArray, (byte) 3), new d32(sparseIntArray, (byte) 7));
            ce9Var.A1((nkc) pair.first, (nkc) pair.second, M, M2, true);
        } else {
            ce9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new lq2(this, (byte) 16));
        this.E = new gs0(context);
        k55 k55Var = this.s;
        t2b m0 = m0();
        this.e = m0;
        k55Var.addView(m0, n0f.c(-2.0f, -1));
        this.s.addView(this.E, n0f.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        jp2 jp2Var = new jp2(this, (byte) 21);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(jp2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(jp2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 7), svb.Ak, svb.Bk, svb.Ck, svb.Dk, svb.Ek, svb.Fk, svb.Gk, svb.Hk, svb.Ik, svb.Kk, svb.Lk, svb.Jk, svb.Ok);
    }

    public void h0() {
        ce9 ce9Var = this.c;
        if (ce9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            ce9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, n0f.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !svb.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, lp0 lp0Var) {
        gs0 gs0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) gs0Var.e;
        ((TextView) gs0Var.b).setText(str);
        db6 db6Var = (db6) gs0Var.c;
        db6Var.setText(charSequence);
        db6Var.setMaxWidth(uk5.a(db6Var.getText(), db6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) gs0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, n0f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (lp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(lp0Var, n0f.e(-1, -2, 1));
            frameLayout2.setClickable(lp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        gs0Var.requestLayout();
    }

    public abstract ie9 k0();

    public l96 l0(Context context) {
        if (this.H) {
            return new ah4((ul.M(68.0f) + this.J) - ul.M(16.0f), this.c);
        }
        return new l96();
    }

    public t2b m0() {
        return new xb(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof c7b);
    }

    public View o0(Context context) {
        vb vbVar = new vb((byte) 14, (Activity) context, this);
        vbVar.setTag(-33024);
        return vbVar;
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
        t2b t2bVar = this.e;
        if (t2bVar != null) {
            t2bVar.setPaused(true);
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
            int themedColor = getThemedColor(svb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            t2b t2bVar = this.e;
            if (t2bVar != null && t2bVar.a != null && this.s != null) {
                x0();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final FrameLayout p0() {
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            return ataVar;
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
        ce9 ce9Var = this.c;
        if (ce9Var != null && ce9Var.getChildCount() > 0) {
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
        i55 i55Var = this.b;
        i55Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return i55Var.f;
    }

    public final void w0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            i55 i55Var = this.a;
            i55Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), i55Var.f);
            canvas.restore();
        }
    }

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(svb.h5));
                if (this.actionBar != null) {
                    int x0 = svb.x0(null, svb.Ik, false);
                    if (x0 != this.O) {
                        this.O = x0;
                        this.actionBar.L(x0, false);
                    }
                    int o = qo2.o(x0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.K(o, false);
                    }
                }
                this.e.a.g();
                gs0 gs0Var = this.E;
                if (gs0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) gs0Var.b;
                    if (z) {
                        int i = svb.G6;
                        textView.setTextColor(svb.x0(null, i, false));
                        ((db6) this.E.c).setTextColor(svb.x0(null, i, false));
                        ((db6) this.E.c).setLinkTextColor(svb.x0(null, svb.Xc, false));
                    } else {
                        int i2 = svb.Ik;
                        textView.setTextColor(svb.x0(null, i2, false));
                        ((db6) this.E.c).setTextColor(svb.x0(null, i2, false));
                        ((db6) this.E.c).setLinkTextColor(svb.x0(null, svb.Xc, false));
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
        return this instanceof c7b;
    }

    public void s0(boolean z) {
    }

    public void t0(float f) {
    }
}
