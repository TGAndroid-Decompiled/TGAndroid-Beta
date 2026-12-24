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
public abstract class s75 extends e {
    public is0 E;
    public int F;
    public cc6 G;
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
    public final p75 a;
    public final p75 b;
    public bi9 c;
    public Drawable d;
    public v6b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public r75 s;
    public float w;
    public final Canvas x;
    public float y;

    public s75() {
        super(null);
        int i = p0c.yk;
        int i2 = p0c.zk;
        int i3 = p0c.Ak;
        int i4 = p0c.Bk;
        this.a = new p75(i, i2, i3, i4, null, (byte) 0);
        p75 p75Var = new p75(i, i2, i3, i4, null, (byte) 1);
        this.b = p75Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        p75Var.n = true;
        this.Q = -1;
    }

    public boolean A0() {
        return this instanceof fbb;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232759).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(p0c.b5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            i = 0;
        } else {
            i = bm.m;
        }
        this.J = i;
        this.s = new r75(this, getParentActivity());
        if (this.simpleActionBar == null) {
            tr5 tr5Var2 = this.parentLayout;
            if (tr5Var2 != null && ((ActionBarLayout) tr5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new bi9(context, null);
        cc6 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        cc6 cc6Var = this.G;
        if (cc6Var instanceof qh4) {
            ((qh4) cc6Var).R = true;
        }
        gi9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof jmc;
        bi9 bi9Var = this.c;
        if (z) {
            w22 w22Var = new w22(this, (byte) 2);
            int M = bm.M(12.0f);
            float M2 = bm.M(16.0f);
            bi9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(bi9Var, w22Var, sparseIntArray, (byte) 3), new w22(sparseIntArray, (byte) 8));
            bi9Var.B1((dqc) pair.first, (dqc) pair.second, M, M2, true);
        } else {
            bi9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new zq2(this, (byte) 17));
        this.E = new is0(context);
        r75 r75Var = this.s;
        v6b m0 = m0();
        this.e = m0;
        r75Var.addView(m0, n6f.c(-2.0f, -1));
        this.s.addView(this.E, n6f.c(-2.0f, -1));
        i0();
        this.s.addView(q0());
        this.fragmentView = this.s;
        ui2 ui2Var = new ui2(this, (byte) 22);
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231248);
            this.simpleActionBar.setActionBarMenuOnItemClick(ui2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231248);
            this.actionBar.setActionBarMenuOnItemClick(ui2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        y0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return rdf.a(new b20(this, (byte) 7), p0c.uk, p0c.vk, p0c.wk, p0c.xk, p0c.yk, p0c.zk, p0c.Ak, p0c.Bk, p0c.Ck, p0c.Ek, p0c.Fk, p0c.Dk, p0c.Ik);
    }

    public void h0() {
        bi9 bi9Var = this.c;
        if (bi9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            bi9Var.N(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, n6f.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !p0c.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, pp0 pp0Var) {
        is0 is0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) is0Var.e;
        ((TextView) is0Var.b).setText(str);
        ud6 ud6Var = (ud6) is0Var.c;
        ud6Var.setText(charSequence);
        ud6Var.setMaxWidth(in5.a(ud6Var.getText(), ud6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) is0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, n6f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (pp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(pp0Var, n6f.e(-1, -2, 1));
            frameLayout2.setClickable(pp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        is0Var.requestLayout();
    }

    public abstract gi9 k0();

    public cc6 l0(Context context) {
        if (this.H) {
            return new qh4((bm.M(68.0f) + this.J) - bm.M(16.0f), this.c);
        }
        return new cc6();
    }

    public v6b m0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof fbb);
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
        v6b v6bVar = this.e;
        if (v6bVar != null) {
            v6bVar.setPaused(true);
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
            int themedColor = getThemedColor(p0c.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            v6b v6bVar = this.e;
            if (v6bVar != null && v6bVar.a != null && this.s != null) {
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
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            return dxaVar;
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
        bi9 bi9Var = this.c;
        if (bi9Var != null && bi9Var.getChildCount() > 0) {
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
                this.Q = i;
                this.R = view.getTop();
            }
        }
    }

    public final Paint w0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        p75 p75Var = this.b;
        p75Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return p75Var.f;
    }

    public final void x0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            p75 p75Var = this.a;
            p75Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), p75Var.f);
            canvas.restore();
        }
    }

    public final void y0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(p0c.b5));
                if (this.actionBar != null) {
                    int v0 = p0c.v0(null, p0c.Ck, false);
                    if (v0 != this.O) {
                        this.O = v0;
                        this.actionBar.K(v0, false);
                    }
                    int p = fp2.p(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != p) {
                        aVar.J(p, false);
                    }
                }
                this.e.a.g();
                is0 is0Var = this.E;
                if (is0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) is0Var.b;
                    if (z) {
                        int i = p0c.A6;
                        textView.setTextColor(p0c.v0(null, i, false));
                        ((ud6) this.E.c).setTextColor(p0c.v0(null, i, false));
                        ((ud6) this.E.c).setLinkTextColor(p0c.v0(null, p0c.Rc, false));
                    } else {
                        int i2 = p0c.Ck;
                        textView.setTextColor(p0c.v0(null, i2, false));
                        ((ud6) this.E.c).setTextColor(p0c.v0(null, i2, false));
                        ((ud6) this.E.c).setLinkTextColor(p0c.v0(null, p0c.Rc, false));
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
