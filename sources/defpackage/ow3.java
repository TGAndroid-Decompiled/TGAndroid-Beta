package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Editable;
import android.text.InputFilter;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public class ow3 extends FrameLayout implements as7, osa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final stb M;
    public boolean N;
    public boolean O;
    public final gw3 P;
    public nw3 Q;
    public fw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final cf3 W;
    public final hw3 a;
    public boolean a0;
    public final c51 b;
    public boolean b0;
    public final ig9 c;
    public int c0;
    public iw3 d;
    public boolean e;
    public psa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public ow3(Context context, psa psaVar, e eVar, int i, boolean z, stb stbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new gw3(this, (byte) 0);
        this.W = new cf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = stbVar;
        this.L = i;
        this.h = eVar;
        this.f = psaVar;
        psaVar.r.add(this);
        hw3 hw3Var = new hw3(this, context, stbVar, i);
        this.a = hw3Var;
        hw3Var.setImeOptions(268435456);
        hw3Var.setInputType(hw3Var.getInputType() | 16384);
        hw3Var.setFocusable(hw3Var.isEnabled());
        hw3Var.setCursorSize(pl.M(20.0f));
        hw3Var.setCursorWidth(1.5f);
        int i4 = wtb.G6;
        uub.l(hw3Var, 30, i4, stbVar);
        if (i == 0) {
            hw3Var.setTextSize(1, 18.0f);
            hw3Var.setMaxLines(4);
            if (qf6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            hw3Var.setGravity(i2 | 16);
            hw3Var.setBackground(null);
            uub.F(hw3Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
            uub.D(hw3Var, wtb.H6, stbVar);
            uub.X(hw3Var, i4, stbVar);
            uub.l(hw3Var, 36, wtb.mg, stbVar);
            if (qf6.a0) {
                i3 = pl.M(40.0f);
            } else {
                i3 = 0;
            }
            if (qf6.a0) {
                M = 0;
            } else {
                M = pl.M(40.0f);
            }
            hw3Var.setPadding(i3, 0, M, pl.M(11.0f));
            boolean z2 = qf6.a0;
            if (z2) {
                f = 11.0f;
            } else {
                f = 0.0f;
            }
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = 11.0f;
            }
            addView(hw3Var, sye.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                hw3Var.setTextSize(1, 18.0f);
                hw3Var.setMaxLines(4);
                hw3Var.setGravity(19);
                uub.D(hw3Var, wtb.t5, stbVar);
                uub.X(hw3Var, wtb.j5, stbVar);
                hw3Var.setBackground(null);
                hw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
                addView(hw3Var, sye.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                hw3Var.setTextSize(1, 18.0f);
                hw3Var.setMaxLines(4);
                hw3Var.setGravity(19);
                uub.D(hw3Var, wtb.t5, stbVar);
                uub.X(hw3Var, wtb.j5, stbVar);
                hw3Var.setBackground(null);
                hw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
                addView(hw3Var, sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            hw3Var.setTextSize(1, 16.0f);
            hw3Var.setMaxLines(8);
            hw3Var.setGravity(19);
            hw3Var.setAllowTextEntitiesIntersection(true);
            hw3Var.setHintTextColor(-1929379841);
            hw3Var.setTextColor(-1);
            hw3Var.setCursorColor(-1);
            hw3Var.setBackground(null);
            hw3Var.setClipToPadding(false);
            hw3Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
            hw3Var.setHandlesColor(-1);
            hw3Var.setHighlightColor(822083583);
            hw3Var.setLinkTextColor(-12147733);
            hw3Var.E = -1;
            hw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(hw3Var, sye.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        c51 c51Var = new c51(this, context);
        this.b = c51Var;
        c51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ig9 ig9Var = new ig9(context);
        this.c = ig9Var;
        c51Var.setImageDrawable(ig9Var);
        if (i == 0) {
            uub.x(this, ig9Var, wtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(2131232763, false);
            addView(c51Var, sye.d(48, 48.0f, (qf6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                uub.x(this, ig9Var, wtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
                ig9Var.a(2131231519, false);
                addView(c51Var, sye.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                uub.x(this, ig9Var, wtb.f7, stbVar, PorterDuff.Mode.MULTIPLY);
                ig9Var.a(2131231519, false);
                addView(c51Var, sye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                uub.x(this, ig9Var, wtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
                ig9Var.a(2131231519, false);
                addView(c51Var, sye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            ig9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            ig9Var.a(2131231519, false);
            addView(c51Var, sye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i5, stbVar), 1, -1);
        qub M2 = uub.M(i5);
        c51Var.setBackground(f0);
        uub.j(c51Var, f0, null, M2, stbVar);
        c51Var.setOnClickListener(new c0(this, psaVar, stbVar, (byte) 28));
        c51Var.setContentDescription(qf6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        ig9 ig9Var = this.c;
        if (i == 1) {
            iw3 iw3Var = this.d;
            if (iw3Var != null) {
                iw3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            iw3 iw3Var2 = this.d;
            nw3 nw3Var = this.Q;
            if (nw3Var != null) {
                i3 = ((rfd) nw3Var).O0(this.y);
            } else {
                if (this.r <= 0) {
                    if (pl.Q1()) {
                        this.r = pl.M(150.0f);
                    } else {
                        this.r = ah7.d1().getInt("kbd_height", pl.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (pl.Q1()) {
                        i4 = pl.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = ah7.d1().getInt("kbd_height_land3", pl.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = pl.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.K) {
                    i2 = pl.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(pl.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iw3Var2.getLayoutParams();
            layoutParams.height = i3;
            iw3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.R = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.S = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.R);
            } else if (this.Q != null || (!pl.E && !pl.Q1())) {
                d();
                l();
            }
            psa psaVar = this.f;
            if (psaVar != null) {
                this.x = i3;
                psaVar.requestLayout();
                ig9Var.a(2131231511, true);
                y();
            }
            r();
            nw3 nw3Var2 = this.Q;
            iw3 iw3Var3 = this.d;
            if (nw3Var2 != null) {
                iw3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            iw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                ig9Var.a(2131232763, true);
            } else {
                ig9Var.a(2131231519, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.Q == null && (pl.D || pl.E)) {
                this.d.setVisibility(8);
                this.V = 0.0f;
            }
        }
        psa psaVar2 = this.f;
        if (psaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            psaVar2.requestLayout();
            y();
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.Q == null && i > pl.M(50.0f) && ((this.w || (i6 = this.L) == 2 || i6 == 3) && !pl.E && !pl.Q1())) {
            if (z) {
                this.s = i;
                ah7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ah7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            nw3 nw3Var = this.Q;
            if (nw3Var != null) {
                i4 = ((rfd) nw3Var).O0(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.K) {
                    i3 = pl.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(pl.M(200.0f) + i4, pl.q.y);
                }
            }
            if (this.Q != null) {
                i5 = -1;
            } else {
                i5 = pl.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                psa psaVar = this.f;
                if (psaVar != null) {
                    this.x = layoutParams.height;
                    psaVar.requestLayout();
                    y();
                    if (this.b0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.b0 = this.y;
        if (this.Q != null) {
            y();
            return;
        }
        int i7 = this.H;
        boolean z4 = true;
        hw3 hw3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (hw3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z5 = this.w;
        if (!hw3Var.isFocused() || i <= 0) {
            z4 = false;
        }
        this.w = z4;
        if (z4 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z5 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.N) {
            this.N = false;
            pl.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        if (i != 2 && i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public boolean b() {
        return this instanceof kb5;
    }

    public final void d() {
        if (this.R != null) {
            ViewTreeObserver viewTreeObserver = this.S;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.S.removeOnPreDrawListener(this.R);
            }
            this.R = null;
            this.S = null;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            iw3 iw3Var = this.d;
            if (iw3Var != null) {
                iw3Var.Q.m1();
            }
            hw3 hw3Var = this.a;
            if (hw3Var != null) {
                int currentTextColor = hw3Var.getCurrentTextColor();
                hw3Var.setTextColor(-1);
                hw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q != null && this.N) {
            this.N = false;
            pl.r(this.W);
            pl.r(this.P);
        }
    }

    public void g() {
        boolean z;
        iw3 iw3Var = this.d;
        if (iw3Var != null && iw3Var.d1 != ygc.t0) {
            this.f.removeView(iw3Var);
            iw3Var = null;
            this.d = null;
        }
        if (iw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        if (i != 2 && i != 3 && i != 5) {
            z = true;
        } else {
            z = false;
        }
        iw3 iw3Var2 = new iw3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = iw3Var2;
        iw3Var2.c = this.c0;
        iw3Var2.V0 = this.U;
        iw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (pl.Q1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new lw3(this));
        this.f.addView(this.d);
    }

    public aw3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.V;
    }

    public s44 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        nw3 nw3Var = this.Q;
        if (nw3Var != null) {
            return ((rfd) nw3Var).O0(this.y);
        }
        Point point = pl.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.K) {
            i2 = pl.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(pl.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return em.f();
    }

    public final void k() {
        iw3 iw3Var;
        if (!this.e && (iw3Var = this.d) != null && iw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            iw3 iw3Var2 = this.d;
            if (iw3Var2 != null) {
                iw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        nw3 nw3Var = this.Q;
        hw3 hw3Var = this.a;
        if (nw3Var != null) {
            ((x22) ((rfd) nw3Var).a).j(hw3Var);
        } else {
            pl.v1(hw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            iw3 iw3Var = this.d;
            if (iw3Var != null && iw3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new by0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new fi2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            } else {
                k();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            iw3 iw3Var2 = this.d;
            if (iw3Var2 != null) {
                iw3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        if (view == this.d) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        iw3 iw3Var = this.d;
        if (iw3Var != null && iw3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        es7.e().n(this, es7.l4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        iw3 iw3Var = this.d;
        if (iw3Var != null) {
            iw3Var.z();
        }
        psa psaVar = this.f;
        if (psaVar != null) {
            psaVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        if (this.Q != null) {
            boolean z4 = this.w;
            if (this.a.isFocused() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.w = z2;
            if (z2 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z3 = this.w) && z3 != z4 && !this.e) {
                this.x = 0;
                psa psaVar = this.f;
                if (psaVar != null) {
                    psaVar.requestLayout();
                }
            }
            if (this.w) {
                e();
            }
            if (this.f != null) {
                y();
            }
        }
    }

    public void setEmojiViewCacheType(int i) {
        this.c0 = i;
        iw3 iw3Var = this.d;
        if (iw3Var != null) {
            iw3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        hw3 hw3Var = this.a;
        hw3Var.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b.setVisibility(i);
        if (this.L == 0) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        int M2 = pl.M(f);
        if (z) {
            if (qf6.a0) {
                i2 = pl.M(40.0f);
            } else {
                i2 = 0;
            }
            if (qf6.a0) {
                M = 0;
            } else {
                M = pl.M(40.0f);
            }
            hw3Var.setPadding(i2, 0, M, M2);
            return;
        }
        hw3Var.setPadding(0, 0, 0, M2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.a.setFilters(inputFilterArr);
    }

    @Override
    public void setFocusable(boolean z) {
        this.a.setFocusable(z);
    }

    public void setHint(CharSequence charSequence) {
        this.a.setHint(charSequence);
    }

    public void setKeyboardHost(nw3 nw3Var) {
        this.Q = nw3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(psa psaVar) {
        psa psaVar2 = this.f;
        if (psaVar2 != null) {
            psaVar2.r.remove(this);
        }
        this.f = psaVar;
        psaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        hw3 hw3Var = this.a;
        int inputType = hw3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (hw3Var.getInputType() != i) {
            hw3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.F = true;
        l();
    }

    public final void v() {
        this.F = false;
        if (this.G) {
            this.G = false;
            hw3 hw3Var = this.a;
            hw3Var.requestFocus();
            nw3 nw3Var = this.Q;
            if (nw3Var != null) {
                ((x22) ((rfd) nw3Var).a).v(hw3Var);
            } else {
                pl.G3(hw3Var);
            }
            if (!pl.D && !this.w && !pl.E && !pl.Q1()) {
                this.N = true;
                x();
                gw3 gw3Var = this.P;
                pl.r(gw3Var);
                pl.f3(gw3Var, 100L);
            }
        }
    }

    public boolean w(int i) {
        return true;
    }

    public final void y() {
        this.f.getHeight();
    }

    public final void z() {
        int i;
        x();
        boolean z = false;
        if (!pl.D && !this.F) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        hw3 hw3Var = this.a;
        hw3Var.requestFocus();
        nw3 nw3Var = this.Q;
        if (nw3Var != null) {
            ((x22) ((rfd) nw3Var).a).v(hw3Var);
        } else {
            pl.G3(hw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        nw3 nw3Var2 = this.Q;
        gw3 gw3Var = this.P;
        if (nw3Var2 != null) {
            if (hw3Var.isFocused() && ((x22) ((rfd) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!pl.D && !z) {
                this.N = true;
                cf3 cf3Var = this.W;
                pl.r(cf3Var);
                pl.f3(cf3Var, 1500L);
                if (!pl.E && !pl.Q1()) {
                    pl.r(gw3Var);
                    pl.f3(gw3Var, 100L);
                }
            }
        } else if (!pl.D && !this.w && !pl.E && !pl.Q1()) {
            this.N = true;
            pl.r(gw3Var);
            pl.f3(gw3Var, 100L);
        }
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(mw3 mw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, iw3 iw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public ow3(Context context, hz0 hz0Var, va2 va2Var) {
        this(context, hz0Var, va2Var, 0, false, null);
    }
}
