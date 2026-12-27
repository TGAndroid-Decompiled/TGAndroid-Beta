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
public abstract class bd5 extends e {
    public vt0 H;
    public int I;
    public xh6 J;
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
    public final yc5 a;
    public final yc5 b;
    public oo9 c;
    public Drawable d;
    public neb e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public ad5 s;
    public float w;
    public final Canvas x;
    public float y;

    public bd5() {
        super(null);
        int i = ord.yk;
        int i2 = ord.zk;
        int i3 = ord.Ak;
        int i4 = ord.Bk;
        this.a = new yc5(i, i2, i3, i4, null, (byte) 0);
        yc5 yc5Var = new yc5(i, i2, i3, i4, null, (byte) 1);
        this.b = yc5Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        yc5Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        oo9 oo9Var = this.c;
        if (oo9Var != null && oo9Var.getChildCount() > 0) {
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
        yc5 yc5Var = this.b;
        yc5Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return yc5Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            yc5 yc5Var = this.a;
            yc5Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), yc5Var.f);
            canvas.restore();
        }
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(ord.b5));
                if (this.actionBar != null) {
                    int v0 = ord.v0(null, ord.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.L(v0, false);
                    }
                    int p = gr2.p(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.t0 != p) {
                        aVar.K(p, false);
                    }
                }
                this.e.a.g();
                vt0 vt0Var = this.H;
                if (vt0Var != null) {
                    boolean z = this.Q;
                    TextView textView = (TextView) vt0Var.b;
                    if (z) {
                        int i = ord.A6;
                        textView.setTextColor(ord.v0(null, i, false));
                        ((pj6) this.H.c).setTextColor(ord.v0(null, i, false));
                        ((pj6) this.H.c).setLinkTextColor(ord.v0(null, ord.Rc, false));
                    } else {
                        int i2 = ord.Ck;
                        textView.setTextColor(ord.v0(null, i2, false));
                        ((pj6) this.H.c).setTextColor(ord.v0(null, i2, false));
                        ((pj6) this.H.c).setLinkTextColor(ord.v0(null, ord.Rc, false));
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
        return this instanceof wib;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232760).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(ord.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            i = 0;
        } else {
            i = an.m;
        }
        this.M = i;
        this.s = new ad5(this, getParentActivity());
        if (this.simpleActionBar == null) {
            yw5 yw5Var2 = this.parentLayout;
            if (yw5Var2 != null && ((ActionBarLayout) yw5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new oo9(context, null);
        xh6 t0 = t0(context);
        this.J = t0;
        this.c.setLayoutManager(t0);
        xh6 xh6Var = this.J;
        if (xh6Var instanceof fm4) {
            ((fm4) xh6Var).R = true;
        }
        to9 s0 = s0();
        this.c.setAdapter(s0);
        boolean z = s0 instanceof wde;
        oo9 oo9Var = this.c;
        if (z) {
            v42 v42Var = new v42(this, (byte) 2);
            int M = an.M(12.0f);
            float M2 = an.M(16.0f);
            oo9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(oo9Var, v42Var, sparseIntArray, (byte) 3), new v42(sparseIntArray, (byte) 8));
            oo9Var.B1((rhe) pair.first, (rhe) pair.second, M, M2, true);
        } else {
            oo9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new ts2(this, (byte) 18));
        this.H = new vt0(context);
        ad5 ad5Var = this.s;
        neb u0 = u0();
        this.e = u0;
        ad5Var.addView(u0, tzg.c(-2.0f, -1));
        this.s.addView(this.H, tzg.c(-2.0f, -1));
        q0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        sk2 sk2Var = new sk2(this, (byte) 22);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231249);
            this.simpleActionBar.setActionBarMenuOnItemClick(sk2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setActionBarMenuOnItemClick(sk2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 7), ord.uk, ord.vk, ord.wk, ord.xk, ord.yk, ord.zk, ord.Ak, ord.Bk, ord.Ck, ord.Ek, ord.Fk, ord.Dk, ord.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !ord.I.o()) {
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
        neb nebVar = this.e;
        if (nebVar != null) {
            nebVar.setPaused(true);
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
            int themedColor = getThemedColor(ord.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            neb nebVar = this.e;
            if (nebVar != null && nebVar.a != null && this.s != null) {
                F0();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public void p0() {
        oo9 oo9Var = this.c;
        if (oo9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            oo9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    public void q0() {
        this.s.addView(this.c, tzg.c(-1.0f, -1));
    }

    public final void r0(String str, CharSequence charSequence, FrameLayout frameLayout, cr0 cr0Var) {
        vt0 vt0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) vt0Var.e;
        ((TextView) vt0Var.b).setText(str);
        pj6 pj6Var = (pj6) vt0Var.c;
        pj6Var.setText(charSequence);
        pj6Var.setMaxWidth(ns5.a(pj6Var.getText(), pj6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) vt0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, tzg.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (cr0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(cr0Var, tzg.e(-1, -2, 1));
            frameLayout2.setClickable(cr0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        vt0Var.requestLayout();
    }

    public abstract to9 s0();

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

    public xh6 t0(Context context) {
        if (this.K) {
            return new fm4((an.M(68.0f) + this.M) - an.M(16.0f), this.c);
        }
        return new xh6();
    }

    public neb u0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean v0() {
        return !(this instanceof wib);
    }

    public View w0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout x0() {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            return n4bVar;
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
