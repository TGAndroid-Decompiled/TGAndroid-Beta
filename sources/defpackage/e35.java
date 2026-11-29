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
    public ds0 E;
    public int F;
    public v66 G;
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
    public u99 c;
    public Drawable d;
    public zxa e;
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
        int i = brb.Gk;
        int i2 = brb.Hk;
        int i3 = brb.Ik;
        int i4 = brb.Jk;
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
        Drawable mutate = context.getDrawable(2131232745).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(brb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            i = 0;
        } else {
            i = hm.m;
        }
        this.J = i;
        this.s = new d35(this, getParentActivity());
        if (this.simpleActionBar == null) {
            qm5 qm5Var2 = this.parentLayout;
            if (qm5Var2 != null && ((ActionBarLayout) qm5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new u99(context, null);
        v66 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        v66 v66Var = this.G;
        if (v66Var instanceof we4) {
            ((we4) v66Var).R = true;
        }
        aa9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof ncc;
        u99 u99Var = this.c;
        if (z) {
            q22 q22Var = new q22(this, (byte) 2);
            int L = hm.L(12.0f);
            float L2 = hm.L(16.0f);
            u99Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(u99Var, q22Var, sparseIntArray, (byte) 3), new q22(sparseIntArray, (byte) 7));
            u99Var.v1((sfc) pair.first, (sfc) pair.second, L, L2, true);
        } else {
            u99Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new wp2(this, (byte) 16));
        this.E = new ds0(context);
        d35 d35Var = this.s;
        zxa m0 = m0();
        this.e = m0;
        d35Var.addView(m0, dve.c(-2.0f, -1));
        this.s.addView(this.E, dve.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        qh2 qh2Var = new qh2(this, (byte) 22);
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231244);
            this.simpleActionBar.setActionBarMenuOnItemClick(qh2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231244);
            this.actionBar.setActionBarMenuOnItemClick(qh2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 7), brb.Ck, brb.Dk, brb.Ek, brb.Fk, brb.Gk, brb.Hk, brb.Ik, brb.Jk, brb.Kk, brb.Mk, brb.Nk, brb.Lk, brb.Qk);
    }

    public void h0() {
        u99 u99Var = this.c;
        if (u99Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            u99Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, dve.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !brb.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, ip0 ip0Var) {
        ds0 ds0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) ds0Var.e;
        ((TextView) ds0Var.b).setText(str);
        n86 n86Var = (n86) ds0Var.c;
        n86Var.setText(charSequence);
        n86Var.setMaxWidth(ei5.a(n86Var.getText(), n86Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ds0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, dve.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (ip0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(ip0Var, dve.e(-1, -2, 1));
            frameLayout2.setClickable(ip0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ds0Var.requestLayout();
    }

    public abstract aa9 k0();

    public v66 l0(Context context) {
        if (this.H) {
            return new we4((hm.L(68.0f) + this.J) - hm.L(16.0f), this.c);
        }
        return new v66();
    }

    public zxa m0() {
        return new vb(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof h2b);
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
        zxa zxaVar = this.e;
        if (zxaVar != null) {
            zxaVar.setPaused(true);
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
            int themedColor = getThemedColor(brb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            zxa zxaVar = this.e;
            if (zxaVar != null && zxaVar.a != null && this.s != null) {
                x0();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final FrameLayout p0() {
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            return eoaVar;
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
        u99 u99Var = this.c;
        if (u99Var != null && u99Var.getChildCount() > 0) {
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
        b35 b35Var = this.b;
        b35Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return b35Var.f;
    }

    public final void w0() {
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

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(brb.h5));
                if (this.actionBar != null) {
                    int w0 = brb.w0(null, brb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.I(w0, false);
                    }
                    int p = co2.p(w0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != p) {
                        aVar.H(p, false);
                    }
                }
                this.e.a.g();
                ds0 ds0Var = this.E;
                if (ds0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) ds0Var.b;
                    if (z) {
                        int i = brb.G6;
                        textView.setTextColor(brb.w0(null, i, false));
                        ((n86) this.E.c).setTextColor(brb.w0(null, i, false));
                        ((n86) this.E.c).setLinkTextColor(brb.w0(null, brb.Xc, false));
                    } else {
                        int i2 = brb.Kk;
                        textView.setTextColor(brb.w0(null, i2, false));
                        ((n86) this.E.c).setTextColor(brb.w0(null, i2, false));
                        ((n86) this.E.c).setLinkTextColor(brb.w0(null, brb.Xc, false));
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
        return this instanceof h2b;
    }

    public void s0(boolean z) {
    }

    public void t0(float f) {
    }
}
