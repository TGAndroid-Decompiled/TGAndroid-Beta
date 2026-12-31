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
public abstract class e65 extends e {
    public os0 H;
    public int I;
    public l86 J;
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
    public final b65 a;
    public final b65 b;
    public rb9 c;
    public Drawable d;
    public gya e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public d65 s;
    public float w;
    public final Canvas x;
    public float y;

    public e65() {
        super(null);
        int i = ave.yk;
        int i2 = ave.zk;
        int i3 = ave.Ak;
        int i4 = ave.Bk;
        this.a = new b65(i, i2, i3, i4, null, (byte) 0);
        b65 b65Var = new b65(i, i2, i3, i4, null, (byte) 1);
        this.b = b65Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        b65Var.n = true;
        this.T = -1;
    }

    public void B0() {
        View view;
        int i;
        rb9 rb9Var = this.c;
        if (rb9Var != null && rb9Var.getChildCount() > 0) {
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

    public final Paint C0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        b65 b65Var = this.b;
        b65Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return b65Var.f;
    }

    public final void D0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            b65 b65Var = this.a;
            b65Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), b65Var.f);
            canvas.restore();
        }
    }

    public final void E0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(ave.b5));
                if (this.actionBar != null) {
                    int v0 = ave.v0(null, ave.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.L(v0, false);
                    }
                    int p = en2.p(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.t0 != p) {
                        aVar.K(p, false);
                    }
                }
                this.e.a.g();
                os0 os0Var = this.H;
                if (os0Var != null) {
                    boolean z = this.Q;
                    TextView textView = (TextView) os0Var.b;
                    if (z) {
                        int i = ave.A6;
                        textView.setTextColor(ave.v0(null, i, false));
                        ((aa6) this.H.c).setTextColor(ave.v0(null, i, false));
                        ((aa6) this.H.c).setLinkTextColor(ave.v0(null, ave.Rc, false));
                    } else {
                        int i2 = ave.Ck;
                        textView.setTextColor(ave.v0(null, i2, false));
                        ((aa6) this.H.c).setTextColor(ave.v0(null, i2, false));
                        ((aa6) this.H.c).setLinkTextColor(ave.v0(null, ave.Rc, false));
                    }
                }
                D0();
            }
        }
    }

    public final void F0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean H0() {
        return this instanceof n2b;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232760).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(ave.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            i = 0;
        } else {
            i = pm.m;
        }
        this.M = i;
        this.s = new d65(this, getParentActivity());
        if (this.simpleActionBar == null) {
            fo5 fo5Var2 = this.parentLayout;
            if (fo5Var2 != null && ((ActionBarLayout) fo5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new rb9(context, null);
        l86 s0 = s0(context);
        this.J = s0;
        this.c.setLayoutManager(s0);
        l86 l86Var = this.J;
        if (l86Var instanceof jg4) {
            ((jg4) l86Var).R = true;
        }
        vb9 r0 = r0();
        this.c.setAdapter(r0);
        boolean z = r0 instanceof kgf;
        rb9 rb9Var = this.c;
        if (z) {
            u12 u12Var = new u12(this, (byte) 2);
            int M = pm.M(12.0f);
            float M2 = pm.M(16.0f);
            rb9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(rb9Var, u12Var, sparseIntArray, (byte) 3), new u12(sparseIntArray, (byte) 8));
            rb9Var.B1((zjf) pair.first, (zjf) pair.second, M, M2, true);
        } else {
            rb9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new qo2(this, (byte) 19));
        this.H = new os0(context);
        d65 d65Var = this.s;
        gya t0 = t0();
        this.e = t0;
        d65Var.addView(t0, g2i.c(-2.0f, -1));
        this.s.addView(this.H, g2i.c(-2.0f, -1));
        p0();
        this.s.addView(w0());
        this.fragmentView = this.s;
        tg2 tg2Var = new tg2(this, (byte) 22);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231249);
            this.simpleActionBar.setActionBarMenuOnItemClick(tg2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setActionBarMenuOnItemClick(tg2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        E0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 7), ave.uk, ave.vk, ave.wk, ave.xk, ave.yk, ave.zk, ave.Ak, ave.Bk, ave.Ck, ave.Ek, ave.Fk, ave.Dk, ave.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !ave.I.o()) {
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
        rb9 rb9Var = this.c;
        if (rb9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            rb9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        F0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        gya gyaVar = this.e;
        if (gyaVar != null) {
            gyaVar.setPaused(true);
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
            int themedColor = getThemedColor(ave.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            gya gyaVar = this.e;
            if (gyaVar != null && gyaVar.a != null && this.s != null) {
                E0();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void p0() {
        this.s.addView(this.c, g2i.c(-1.0f, -1));
    }

    public final void q0(String str, CharSequence charSequence, FrameLayout frameLayout, ke keVar) {
        os0 os0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) os0Var.e;
        ((TextView) os0Var.b).setText(str);
        aa6 aa6Var = (aa6) os0Var.c;
        aa6Var.setText(charSequence);
        aa6Var.setMaxWidth(wj5.a(aa6Var.getText(), aa6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) os0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, g2i.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (keVar != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(keVar, g2i.e(-1, -2, 1));
            frameLayout2.setClickable(keVar.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        os0Var.requestLayout();
    }

    public abstract vb9 r0();

    public l86 s0(Context context) {
        if (this.K) {
            return new jg4((pm.M(68.0f) + this.M) - pm.M(16.0f), this.c);
        }
        return new l86();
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
        F0(z);
        return showDialog;
    }

    public gya t0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean u0() {
        return !(this instanceof n2b);
    }

    public View v0(Context context) {
        wb wbVar = new wb((byte) 15, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout w0() {
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            return poaVar;
        }
        return this.actionBar;
    }

    public float x0() {
        return 0.0f;
    }

    public View y0() {
        return this.c;
    }

    public void A0(float f) {
    }

    public void z0(boolean z) {
    }
}
