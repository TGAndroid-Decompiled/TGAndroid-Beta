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
public class lx3 extends FrameLayout implements nv7, lwa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final yxb M;
    public boolean N;
    public boolean O;
    public final dx3 P;
    public kx3 Q;
    public cx3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final xf3 W;
    public final ex3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final xj9 c;
    public int c0;
    public fx3 d;
    public boolean e;
    public mwa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public lx3(Context context, mwa mwaVar, e eVar, int i, boolean z, yxb yxbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new dx3(this, (byte) 0);
        this.W = new xf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = yxbVar;
        this.L = i;
        this.h = eVar;
        this.f = mwaVar;
        mwaVar.r.add(this);
        ex3 ex3Var = new ex3(this, context, yxbVar, i);
        this.a = ex3Var;
        ex3Var.setImeOptions(268435456);
        ex3Var.setInputType(ex3Var.getInputType() | 16384);
        ex3Var.setFocusable(ex3Var.isEnabled());
        ex3Var.setCursorSize(bm.M(20.0f));
        ex3Var.setCursorWidth(1.5f);
        int i4 = cyb.A6;
        ezb.l(ex3Var, 30, i4, yxbVar);
        if (i == 0) {
            ex3Var.setTextSize(1, 18.0f);
            ex3Var.setMaxLines(4);
            if (hi6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            ex3Var.setGravity(i2 | 16);
            ex3Var.setBackground(null);
            ezb.F(ex3Var, cyb.e6, cyb.f6, cyb.j7, yxbVar);
            ezb.D(ex3Var, cyb.B6, yxbVar);
            ezb.X(ex3Var, i4, yxbVar);
            ezb.l(ex3Var, 36, cyb.gg, yxbVar);
            if (hi6.a0) {
                i3 = bm.M(40.0f);
            } else {
                i3 = 0;
            }
            if (hi6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            ex3Var.setPadding(i3, 0, M, bm.M(11.0f));
            boolean z2 = hi6.a0;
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
            addView(ex3Var, h3f.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                ex3Var.setTextSize(1, 18.0f);
                ex3Var.setMaxLines(4);
                ex3Var.setGravity(19);
                ezb.D(ex3Var, cyb.n5, yxbVar);
                ezb.X(ex3Var, cyb.d5, yxbVar);
                ex3Var.setBackground(null);
                ex3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(ex3Var, h3f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                ex3Var.setTextSize(1, 18.0f);
                ex3Var.setMaxLines(4);
                ex3Var.setGravity(19);
                ezb.D(ex3Var, cyb.n5, yxbVar);
                ezb.X(ex3Var, cyb.d5, yxbVar);
                ex3Var.setBackground(null);
                ex3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(ex3Var, h3f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            ex3Var.setTextSize(1, 16.0f);
            ex3Var.setMaxLines(8);
            ex3Var.setGravity(19);
            ex3Var.setAllowTextEntitiesIntersection(true);
            ex3Var.setHintTextColor(-1929379841);
            ex3Var.setTextColor(-1);
            ex3Var.setCursorColor(-1);
            ex3Var.setBackground(null);
            ex3Var.setClipToPadding(false);
            ex3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            ex3Var.setHandlesColor(-1);
            ex3Var.setHighlightColor(822083583);
            ex3Var.setLinkTextColor(-12147733);
            ex3Var.E = -1;
            ex3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(ex3Var, h3f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        xj9 xj9Var = new xj9(context);
        this.c = xj9Var;
        m51Var.setImageDrawable(xj9Var);
        if (i == 0) {
            ezb.x(this, xj9Var, cyb.Ie, yxbVar, PorterDuff.Mode.MULTIPLY);
            xj9Var.a(2131232770, false);
            addView(m51Var, h3f.d(48, 48.0f, (hi6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                ezb.x(this, xj9Var, cyb.Ie, yxbVar, PorterDuff.Mode.MULTIPLY);
                xj9Var.a(2131231519, false);
                addView(m51Var, h3f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                ezb.x(this, xj9Var, cyb.Z6, yxbVar, PorterDuff.Mode.MULTIPLY);
                xj9Var.a(2131231519, false);
                addView(m51Var, h3f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                ezb.x(this, xj9Var, cyb.Ie, yxbVar, PorterDuff.Mode.MULTIPLY);
                xj9Var.a(2131231519, false);
                addView(m51Var, h3f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            xj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            xj9Var.a(2131231519, false);
            addView(m51Var, h3f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i5, yxbVar), 1, -1);
        azb M2 = ezb.M(i5);
        m51Var.setBackground(c0);
        ezb.j(m51Var, c0, null, M2, yxbVar);
        m51Var.setOnClickListener(new c0(this, mwaVar, yxbVar, (byte) 28));
        m51Var.setContentDescription(hi6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        xj9 xj9Var = this.c;
        if (i == 1) {
            fx3 fx3Var = this.d;
            if (fx3Var != null) {
                fx3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            fx3 fx3Var2 = this.d;
            kx3 kx3Var = this.Q;
            if (kx3Var != null) {
                i3 = ((akd) kx3Var).I2(this.y);
            } else {
                if (this.r <= 0) {
                    if (bm.R1()) {
                        this.r = bm.M(150.0f);
                    } else {
                        this.r = lj7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (bm.R1()) {
                        i4 = bm.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = bm.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.K) {
                    i2 = bm.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(bm.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fx3Var2.getLayoutParams();
            layoutParams.height = i3;
            fx3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.R = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.S = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.R);
            } else if (this.Q != null || (!bm.E && !bm.R1())) {
                d();
                l();
            }
            mwa mwaVar = this.f;
            if (mwaVar != null) {
                this.x = i3;
                mwaVar.requestLayout();
                xj9Var.a(2131231511, true);
                y();
            }
            r();
            kx3 kx3Var2 = this.Q;
            fx3 fx3Var3 = this.d;
            if (kx3Var2 != null) {
                fx3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            fx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                xj9Var.a(2131232770, true);
            } else {
                xj9Var.a(2131231519, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.Q == null && (bm.D || bm.E)) {
                this.d.setVisibility(8);
                this.V = 0.0f;
            }
        }
        mwa mwaVar2 = this.f;
        if (mwaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            mwaVar2.requestLayout();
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
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i6 = this.L) == 2 || i6 == 3) && !bm.E && !bm.R1())) {
            if (z) {
                this.s = i;
                lj7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                lj7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            kx3 kx3Var = this.Q;
            if (kx3Var != null) {
                i4 = ((akd) kx3Var).I2(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.K) {
                    i3 = bm.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(bm.M(200.0f) + i4, bm.q.y);
                }
            }
            if (this.Q != null) {
                i5 = -1;
            } else {
                i5 = bm.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                mwa mwaVar = this.f;
                if (mwaVar != null) {
                    this.x = layoutParams.height;
                    mwaVar.requestLayout();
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
        ex3 ex3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (ex3Var.isFocused() && i > 0) {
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
        if (!ex3Var.isFocused() || i <= 0) {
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
            bm.r(this.P);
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
        return this instanceof ae5;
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
        if (i == rv7.n4) {
            fx3 fx3Var = this.d;
            if (fx3Var != null) {
                fx3Var.Q.m1();
            }
            ex3 ex3Var = this.a;
            if (ex3Var != null) {
                int currentTextColor = ex3Var.getCurrentTextColor();
                ex3Var.setTextColor(-1);
                ex3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q != null && this.N) {
            this.N = false;
            bm.r(this.W);
            bm.r(this.P);
        }
    }

    public void g() {
        boolean z;
        fx3 fx3Var = this.d;
        if (fx3Var != null && fx3Var.d1 != dlc.t0) {
            this.f.removeView(fx3Var);
            fx3Var = null;
            this.d = null;
        }
        if (fx3Var != null) {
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
        fx3 fx3Var2 = new fx3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = fx3Var2;
        fx3Var2.c = this.c0;
        fx3Var2.V0 = this.U;
        fx3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new ix3(this));
        this.f.addView(this.d);
    }

    public xw3 getEditText() {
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

    public o54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        kx3 kx3Var = this.Q;
        if (kx3Var != null) {
            return ((akd) kx3Var).I2(this.y);
        }
        Point point = bm.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.K) {
            i2 = bm.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(bm.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return qm.f();
    }

    public final void k() {
        fx3 fx3Var;
        if (!this.e && (fx3Var = this.d) != null && fx3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            fx3 fx3Var2 = this.d;
            if (fx3Var2 != null) {
                fx3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        kx3 kx3Var = this.Q;
        ex3 ex3Var = this.a;
        if (kx3Var != null) {
            ((b32) ((akd) kx3Var).a).j(ex3Var);
        } else {
            bm.w1(ex3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            fx3 fx3Var = this.d;
            if (fx3Var != null && fx3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ly0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new zi2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            } else {
                k();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            fx3 fx3Var2 = this.d;
            if (fx3Var2 != null) {
                fx3Var2.r(false);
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
        fx3 fx3Var = this.d;
        if (fx3Var != null && fx3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        rv7.e().n(this, rv7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        fx3 fx3Var = this.d;
        if (fx3Var != null) {
            fx3Var.A();
        }
        mwa mwaVar = this.f;
        if (mwaVar != null) {
            mwaVar.r.remove(this);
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
                mwa mwaVar = this.f;
                if (mwaVar != null) {
                    mwaVar.requestLayout();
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
        fx3 fx3Var = this.d;
        if (fx3Var != null) {
            fx3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        ex3 ex3Var = this.a;
        ex3Var.setEnabled(z);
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
        int M2 = bm.M(f);
        if (z) {
            if (hi6.a0) {
                i2 = bm.M(40.0f);
            } else {
                i2 = 0;
            }
            if (hi6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            ex3Var.setPadding(i2, 0, M, M2);
            return;
        }
        ex3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(kx3 kx3Var) {
        this.Q = kx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(mwa mwaVar) {
        mwa mwaVar2 = this.f;
        if (mwaVar2 != null) {
            mwaVar2.r.remove(this);
        }
        this.f = mwaVar;
        mwaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        ex3 ex3Var = this.a;
        int inputType = ex3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (ex3Var.getInputType() != i) {
            ex3Var.setInputType(i);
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
            ex3 ex3Var = this.a;
            ex3Var.requestFocus();
            kx3 kx3Var = this.Q;
            if (kx3Var != null) {
                ((b32) ((akd) kx3Var).a).w(ex3Var);
            } else {
                bm.H3(ex3Var);
            }
            if (!bm.D && !this.w && !bm.E && !bm.R1()) {
                this.N = true;
                x();
                dx3 dx3Var = this.P;
                bm.r(dx3Var);
                bm.g3(dx3Var, 100L);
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
        if (!bm.D && !this.F) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        ex3 ex3Var = this.a;
        ex3Var.requestFocus();
        kx3 kx3Var = this.Q;
        if (kx3Var != null) {
            ((b32) ((akd) kx3Var).a).w(ex3Var);
        } else {
            bm.H3(ex3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        kx3 kx3Var2 = this.Q;
        dx3 dx3Var = this.P;
        if (kx3Var2 != null) {
            if (ex3Var.isFocused() && ((b32) ((akd) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!bm.D && !z) {
                this.N = true;
                xf3 xf3Var = this.W;
                bm.r(xf3Var);
                bm.g3(xf3Var, 1500L);
                if (!bm.E && !bm.R1()) {
                    bm.r(dx3Var);
                    bm.g3(dx3Var, 100L);
                }
            }
        } else if (!bm.D && !this.w && !bm.E && !bm.R1()) {
            this.N = true;
            bm.r(dx3Var);
            bm.g3(dx3Var, 100L);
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

    public void setDelegate(jx3 jx3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, fx3 fx3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public lx3(Context context, rz0 rz0Var, fb2 fb2Var) {
        this(context, rz0Var, fb2Var, 0, false, null);
    }
}
