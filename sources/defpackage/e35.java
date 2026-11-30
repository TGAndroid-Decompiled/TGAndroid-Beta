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
public abstract class e35 extends e {
    public dr0 E;
    public int F;
    public e76 G;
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
    public final b35 a;
    public final b35 b;
    public ra9 c;
    public Drawable d;
    public zya e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public d35 s;
    public float w;
    public final Canvas x;
    public float y;

    public e35() {
        super(null);
        int i = xrb.Gk;
        int i2 = xrb.Hk;
        int i3 = xrb.Ik;
        int i4 = xrb.Jk;
        this.a = new b35(i, i2, i3, i4, null, (byte) 0);
        b35 b35Var = new b35(i, i2, i3, i4, null, (byte) 1);
        this.b = b35Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        b35Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232747).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(xrb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            i = 0;
        } else {
            i = hl.m;
        }
        this.J = i;
        this.s = new d35(this, getParentActivity());
        if (this.simpleActionBar == null) {
            zm5 zm5Var2 = this.parentLayout;
            if (zm5Var2 != null && ((ActionBarLayout) zm5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new ra9(context, null);
        e76 k0 = k0(context);
        this.G = k0;
        this.c.setLayoutManager(k0);
        e76 e76Var = this.G;
        if (e76Var instanceof ve4) {
            ((ve4) e76Var).R = true;
        }
        xa9 j0 = j0();
        this.c.setAdapter(j0);
        boolean z = j0 instanceof jdc;
        ra9 ra9Var = this.c;
        if (z) {
            u12 u12Var = new u12(this, (byte) 2);
            int M = hl.M(12.0f);
            float M2 = hl.M(16.0f);
            ra9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(ra9Var, u12Var, sparseIntArray, (byte) 3), new u12(sparseIntArray, (byte) 7));
            ra9Var.w1((ogc) pair.first, (ogc) pair.second, M, M2, true);
        } else {
            ra9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new dp2(this, (byte) 15));
        this.E = new dr0(context);
        d35 d35Var = this.s;
        zya l0 = l0();
        this.e = l0;
        d35Var.addView(l0, rwe.c(-2.0f, -1));
        this.s.addView(this.E, rwe.c(-2.0f, -1));
        h0();
        this.s.addView(o0());
        this.fragmentView = this.s;
        ug2 ug2Var = new ug2(this, (byte) 22);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(ug2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(ug2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        w0();
        return this.fragmentView;
    }

    public void g0() {
        ra9 ra9Var = this.c;
        if (ra9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            ra9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 7), xrb.Ck, xrb.Dk, xrb.Ek, xrb.Fk, xrb.Gk, xrb.Hk, xrb.Ik, xrb.Jk, xrb.Kk, xrb.Mk, xrb.Nk, xrb.Lk, xrb.Qk);
    }

    public void h0() {
        this.s.addView(this.c, rwe.c(-1.0f, -1));
    }

    public final void i0(String str, CharSequence charSequence, FrameLayout frameLayout, io0 io0Var) {
        dr0 dr0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.e;
        ((TextView) dr0Var.b).setText(str);
        v86 v86Var = (v86) dr0Var.c;
        v86Var.setText(charSequence);
        v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) dr0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, rwe.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (io0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(io0Var, rwe.e(-1, -2, 1));
            frameLayout2.setClickable(io0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        dr0Var.requestLayout();
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !xrb.I.o()) {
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

    public abstract xa9 j0();

    public e76 k0(Context context) {
        if (this.H) {
            return new ve4((hl.M(68.0f) + this.J) - hl.M(16.0f), this.c);
        }
        return new e76();
    }

    public zya l0() {
        return new vb(getParentActivity(), (byte) 3);
    }

    public boolean m0() {
        return !(this instanceof h3b);
    }

    public View n0(Context context) {
        tb tbVar = new tb((byte) 14, (Activity) context, this);
        tbVar.setTag(-33024);
        return tbVar;
    }

    public final FrameLayout o0() {
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            return cpaVar;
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
        zya zyaVar = this.e;
        if (zyaVar != null) {
            zyaVar.setPaused(true);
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
            int themedColor = getThemedColor(xrb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            zya zyaVar = this.e;
            if (zyaVar != null && zyaVar.a != null && this.s != null) {
                w0();
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
        ra9 ra9Var = this.c;
        if (ra9Var != null && ra9Var.getChildCount() > 0) {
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
        b35 b35Var = this.b;
        b35Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return b35Var.f;
    }

    public final void v0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            b35 b35Var = this.a;
            b35Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), b35Var.f);
            canvas.restore();
        }
    }

    public final void w0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(xrb.h5));
                if (this.actionBar != null) {
                    int w0 = xrb.w0(null, xrb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.H(w0, false);
                    }
                    int o = fn2.o(w0, 60);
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
                        int i = xrb.G6;
                        textView.setTextColor(xrb.w0(null, i, false));
                        ((v86) this.E.c).setTextColor(xrb.w0(null, i, false));
                        ((v86) this.E.c).setLinkTextColor(xrb.w0(null, xrb.Xc, false));
                    } else {
                        int i2 = xrb.Kk;
                        textView.setTextColor(xrb.w0(null, i2, false));
                        ((v86) this.E.c).setTextColor(xrb.w0(null, i2, false));
                        ((v86) this.E.c).setLinkTextColor(xrb.w0(null, xrb.Xc, false));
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
        return this instanceof h3b;
    }

    public void r0(boolean z) {
    }

    public void s0(float f) {
    }
}
