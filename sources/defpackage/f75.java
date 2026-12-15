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
public abstract class f75 extends e {
    public ms0 E;
    public int F;
    public lb6 G;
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
    public final c75 a;
    public final c75 b;
    public ag9 c;
    public Drawable d;
    public w4b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public e75 s;
    public float w;
    public final Canvas x;
    public float y;

    public f75() {
        super(null);
        int i = vxb.yk;
        int i2 = vxb.zk;
        int i3 = vxb.Ak;
        int i4 = vxb.Bk;
        this.a = new c75(i, i2, i3, i4, null, (byte) 0);
        c75 c75Var = new c75(i, i2, i3, i4, null, (byte) 1);
        this.b = c75Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        c75Var.n = true;
        this.Q = -1;
    }

    public boolean A0() {
        return this instanceof g9b;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232755).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(vxb.b5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            i = 0;
        } else {
            i = bm.m;
        }
        this.J = i;
        this.s = new e75(this, getParentActivity());
        if (this.simpleActionBar == null) {
            dr5 dr5Var2 = this.parentLayout;
            if (dr5Var2 != null && ((ActionBarLayout) dr5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new ag9(context, null);
        lb6 m0 = m0(context);
        this.G = m0;
        this.c.setLayoutManager(m0);
        lb6 lb6Var = this.G;
        if (lb6Var instanceof qh4) {
            ((qh4) lb6Var).R = true;
        }
        fg9 l0 = l0();
        this.c.setAdapter(l0);
        boolean z = l0 instanceof kjc;
        ag9 ag9Var = this.c;
        if (z) {
            d32 d32Var = new d32(this, (byte) 2);
            int M = bm.M(12.0f);
            float M2 = bm.M(16.0f);
            ag9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(ag9Var, d32Var, sparseIntArray, (byte) 3), new d32(sparseIntArray, (byte) 8));
            ag9Var.A1((rmc) pair.first, (rmc) pair.second, M, M2, true);
        } else {
            ag9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.k(new br2(this, (byte) 17));
        this.E = new ms0(context);
        e75 e75Var = this.s;
        w4b n0 = n0();
        this.e = n0;
        e75Var.addView(n0, x2f.c(-2.0f, -1));
        this.s.addView(this.E, x2f.c(-2.0f, -1));
        j0();
        this.s.addView(q0());
        this.fragmentView = this.s;
        ui2 ui2Var = new ui2(this, (byte) 22);
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            yuaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(ui2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(ui2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        y0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return z9f.a(new b20(this, (byte) 7), vxb.uk, vxb.vk, vxb.wk, vxb.xk, vxb.yk, vxb.zk, vxb.Ak, vxb.Bk, vxb.Ck, vxb.Ek, vxb.Fk, vxb.Dk, vxb.Ik);
    }

    public void i0() {
        ag9 ag9Var = this.c;
        if (ag9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            ag9Var.M(0);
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
        if (this.N && !vxb.I.o()) {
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
        this.s.addView(this.c, x2f.c(-1.0f, -1));
    }

    public final void k0(String str, CharSequence charSequence, FrameLayout frameLayout, rp0 rp0Var) {
        ms0 ms0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.e;
        ((TextView) ms0Var.b).setText(str);
        dd6 dd6Var = (dd6) ms0Var.c;
        dd6Var.setText(charSequence);
        dd6Var.setMaxWidth(sm5.a(dd6Var.getText(), dd6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ms0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, x2f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (rp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(rp0Var, x2f.e(-1, -2, 1));
            frameLayout2.setClickable(rp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ms0Var.requestLayout();
    }

    public abstract fg9 l0();

    public lb6 m0(Context context) {
        if (this.H) {
            return new qh4((bm.M(68.0f) + this.J) - bm.M(16.0f), this.c);
        }
        return new lb6();
    }

    public w4b n0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean o0() {
        return !(this instanceof g9b);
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
        w4b w4bVar = this.e;
        if (w4bVar != null) {
            w4bVar.setPaused(true);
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
            int themedColor = getThemedColor(vxb.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            w4b w4bVar = this.e;
            if (w4bVar != null && w4bVar.a != null && this.s != null) {
                y0();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public View p0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout q0() {
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            return yuaVar;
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
        ag9 ag9Var = this.c;
        if (ag9Var != null && ag9Var.getChildCount() > 0) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.getChildCount()) {
                    view = this.c.getChildAt(i2);
                    this.c.getClass();
                    i = RecyclerView.T(view);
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
        c75 c75Var = this.b;
        c75Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return c75Var.f;
    }

    public final void x0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            c75 c75Var = this.a;
            c75Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), c75Var.f);
            canvas.restore();
        }
    }

    public final void y0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(vxb.b5));
                if (this.actionBar != null) {
                    int v0 = vxb.v0(null, vxb.Ck, false);
                    if (v0 != this.O) {
                        this.O = v0;
                        this.actionBar.L(v0, false);
                    }
                    int o = hp2.o(v0, 60);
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
                        int i = vxb.A6;
                        textView.setTextColor(vxb.v0(null, i, false));
                        ((dd6) this.E.c).setTextColor(vxb.v0(null, i, false));
                        ((dd6) this.E.c).setLinkTextColor(vxb.v0(null, vxb.Rc, false));
                    } else {
                        int i2 = vxb.Ck;
                        textView.setTextColor(vxb.v0(null, i2, false));
                        ((dd6) this.E.c).setTextColor(vxb.v0(null, i2, false));
                        ((dd6) this.E.c).setLinkTextColor(vxb.v0(null, vxb.Rc, false));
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
