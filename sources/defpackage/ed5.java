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
public abstract class ed5 extends e {
    public zt0 H;
    public int I;
    public bi6 J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public final Paint O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final bd5 a;
    public final bd5 b;
    public un9 c;
    public Drawable d;
    public udb e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public dd5 s;
    public float w;
    public final Canvas x;
    public float y;

    public ed5() {
        super(null);
        int i = d7c.yk;
        int i2 = d7c.zk;
        int i3 = d7c.Ak;
        int i4 = d7c.Bk;
        this.a = new bd5(i, i2, i3, i4, null, (byte) 0);
        bd5 bd5Var = new bd5(i, i2, i3, i4, null, (byte) 1);
        this.b = bd5Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        bd5Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        un9 un9Var = this.c;
        if (un9Var != null && un9Var.getChildCount() > 0) {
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
                this.T = i;
                this.U = view.getTop();
            }
        }
    }

    public final Paint D0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        bd5 bd5Var = this.b;
        bd5Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return bd5Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            bd5 bd5Var = this.a;
            bd5Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), bd5Var.f);
            canvas.restore();
        }
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(d7c.b5));
                if (this.actionBar != null) {
                    int v0 = d7c.v0(null, d7c.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.M(v0, false);
                    }
                    int p = mr2.p(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.t0 != p) {
                        aVar.L(p, false);
                    }
                }
                this.e.a.g();
                zt0 zt0Var = this.H;
                if (zt0Var != null) {
                    boolean z = this.Q;
                    TextView textView = (TextView) zt0Var.b;
                    if (z) {
                        int i = d7c.A6;
                        textView.setTextColor(d7c.v0(null, i, false));
                        ((tj6) this.H.c).setTextColor(d7c.v0(null, i, false));
                        ((tj6) this.H.c).setLinkTextColor(d7c.v0(null, d7c.Rc, false));
                    } else {
                        int i2 = d7c.Ck;
                        textView.setTextColor(d7c.v0(null, i2, false));
                        ((tj6) this.H.c).setTextColor(d7c.v0(null, i2, false));
                        ((tj6) this.H.c).setLinkTextColor(d7c.v0(null, d7c.Rc, false));
                    }
                }
                E0();
            }
        }
    }

    public final void G0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean H0() {
        return this instanceof eib;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232760).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(d7c.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            i = 0;
        } else {
            i = cn.m;
        }
        this.M = i;
        this.s = new dd5(this, getParentActivity());
        if (this.simpleActionBar == null) {
            dx5 dx5Var2 = this.parentLayout;
            if (dx5Var2 != null && ((ActionBarLayout) dx5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new un9(context, null);
        bi6 s0 = s0(context);
        this.J = s0;
        this.c.setLayoutManager(s0);
        bi6 bi6Var = this.J;
        if (bi6Var instanceof km4) {
            ((km4) bi6Var).R = true;
        }
        zn9 r0 = r0();
        this.c.setAdapter(r0);
        boolean z = r0 instanceof jtc;
        un9 un9Var = this.c;
        if (z) {
            a52 a52Var = new a52(this, (byte) 2);
            int M = cn.M(12.0f);
            float M2 = cn.M(16.0f);
            un9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(un9Var, a52Var, sparseIntArray, (byte) 3), new a52(sparseIntArray, (byte) 8));
            un9Var.B1((dxc) pair.first, (dxc) pair.second, M, M2, true);
        } else {
            un9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new zs2(this, (byte) 18));
        this.H = new zt0(context);
        dd5 dd5Var = this.s;
        udb t0 = t0();
        this.e = t0;
        dd5Var.addView(t0, eff.c(-2.0f, -1));
        this.s.addView(this.H, eff.c(-2.0f, -1));
        p0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        zk2 zk2Var = new zk2(this, (byte) 22);
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231249);
            this.simpleActionBar.setActionBarMenuOnItemClick(zk2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setActionBarMenuOnItemClick(zk2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 7), d7c.uk, d7c.vk, d7c.wk, d7c.xk, d7c.yk, d7c.zk, d7c.Ak, d7c.Bk, d7c.Ck, d7c.Ek, d7c.Fk, d7c.Dk, d7c.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !d7c.I.o()) {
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

    public void o0() {
        un9 un9Var = this.c;
        if (un9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            un9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        G0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        udb udbVar = this.e;
        if (udbVar != null) {
            udbVar.setPaused(true);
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
            int themedColor = getThemedColor(d7c.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            udb udbVar = this.e;
            if (udbVar != null && udbVar.a != null && this.s != null) {
                F0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void p0() {
        this.s.addView(this.c, eff.c(-1.0f, -1));
    }

    public final void q0(String str, CharSequence charSequence, FrameLayout frameLayout, gr0 gr0Var) {
        zt0 zt0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) zt0Var.e;
        ((TextView) zt0Var.b).setText(str);
        tj6 tj6Var = (tj6) zt0Var.c;
        tj6Var.setText(charSequence);
        tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) zt0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, eff.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (gr0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(gr0Var, eff.e(-1, -2, 1));
            frameLayout2.setClickable(gr0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        zt0Var.requestLayout();
    }

    public abstract zn9 r0();

    public bi6 s0(Context context) {
        if (this.K) {
            return new km4((cn.M(68.0f) + this.M) - cn.M(16.0f), this.c);
        }
        return new bi6();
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
        G0(z);
        return showDialog;
    }

    public udb t0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean v0() {
        return !(this instanceof eib);
    }

    public View w0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout x0() {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            return v3bVar;
        }
        return this.actionBar;
    }

    public float y0() {
        return 0.0f;
    }

    public View z0() {
        return this.c;
    }

    public void A0(boolean z) {
    }

    public void B0(float f) {
    }
}
