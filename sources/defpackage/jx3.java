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
public class jx3 extends FrameLayout implements kv7, iwa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final rxb M;
    public boolean N;
    public boolean O;
    public final bx3 P;
    public ix3 Q;
    public ax3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final xf3 W;
    public final cx3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final uj9 c;
    public int c0;
    public dx3 d;
    public boolean e;
    public jwa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public jx3(Context context, jwa jwaVar, e eVar, int i, boolean z, rxb rxbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new bx3(this, (byte) 0);
        this.W = new xf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = rxbVar;
        this.L = i;
        this.h = eVar;
        this.f = jwaVar;
        jwaVar.r.add(this);
        cx3 cx3Var = new cx3(this, context, rxbVar, i);
        this.a = cx3Var;
        cx3Var.setImeOptions(268435456);
        cx3Var.setInputType(cx3Var.getInputType() | 16384);
        cx3Var.setFocusable(cx3Var.isEnabled());
        cx3Var.setCursorSize(bm.M(20.0f));
        cx3Var.setCursorWidth(1.5f);
        int i4 = vxb.A6;
        xyb.l(cx3Var, 30, i4, rxbVar);
        if (i == 0) {
            cx3Var.setTextSize(1, 18.0f);
            cx3Var.setMaxLines(4);
            if (fi6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            cx3Var.setGravity(i2 | 16);
            cx3Var.setBackground(null);
            xyb.F(cx3Var, vxb.e6, vxb.f6, vxb.j7, rxbVar);
            xyb.D(cx3Var, vxb.B6, rxbVar);
            xyb.X(cx3Var, i4, rxbVar);
            xyb.l(cx3Var, 36, vxb.gg, rxbVar);
            if (fi6.a0) {
                i3 = bm.M(40.0f);
            } else {
                i3 = 0;
            }
            if (fi6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            cx3Var.setPadding(i3, 0, M, bm.M(11.0f));
            boolean z2 = fi6.a0;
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
            addView(cx3Var, x2f.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                cx3Var.setTextSize(1, 18.0f);
                cx3Var.setMaxLines(4);
                cx3Var.setGravity(19);
                xyb.D(cx3Var, vxb.n5, rxbVar);
                xyb.X(cx3Var, vxb.d5, rxbVar);
                cx3Var.setBackground(null);
                cx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(cx3Var, x2f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                cx3Var.setTextSize(1, 18.0f);
                cx3Var.setMaxLines(4);
                cx3Var.setGravity(19);
                xyb.D(cx3Var, vxb.n5, rxbVar);
                xyb.X(cx3Var, vxb.d5, rxbVar);
                cx3Var.setBackground(null);
                cx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(cx3Var, x2f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            cx3Var.setTextSize(1, 16.0f);
            cx3Var.setMaxLines(8);
            cx3Var.setGravity(19);
            cx3Var.setAllowTextEntitiesIntersection(true);
            cx3Var.setHintTextColor(-1929379841);
            cx3Var.setTextColor(-1);
            cx3Var.setCursorColor(-1);
            cx3Var.setBackground(null);
            cx3Var.setClipToPadding(false);
            cx3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            cx3Var.setHandlesColor(-1);
            cx3Var.setHighlightColor(822083583);
            cx3Var.setLinkTextColor(-12147733);
            cx3Var.E = -1;
            cx3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(cx3Var, x2f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        uj9 uj9Var = new uj9(context);
        this.c = uj9Var;
        m51Var.setImageDrawable(uj9Var);
        if (i == 0) {
            xyb.x(this, uj9Var, vxb.Ie, rxbVar, PorterDuff.Mode.MULTIPLY);
            uj9Var.a(2131232770, false);
            addView(m51Var, x2f.d(48, 48.0f, (fi6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                xyb.x(this, uj9Var, vxb.Ie, rxbVar, PorterDuff.Mode.MULTIPLY);
                uj9Var.a(2131231519, false);
                addView(m51Var, x2f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                xyb.x(this, uj9Var, vxb.Z6, rxbVar, PorterDuff.Mode.MULTIPLY);
                uj9Var.a(2131231519, false);
                addView(m51Var, x2f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                xyb.x(this, uj9Var, vxb.Ie, rxbVar, PorterDuff.Mode.MULTIPLY);
                uj9Var.a(2131231519, false);
                addView(m51Var, x2f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            uj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            uj9Var.a(2131231519, false);
            addView(m51Var, x2f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i5, rxbVar), 1, -1);
        tyb M2 = xyb.M(i5);
        m51Var.setBackground(c0);
        xyb.j(m51Var, c0, null, M2, rxbVar);
        m51Var.setOnClickListener(new c0(this, jwaVar, rxbVar, (byte) 28));
        m51Var.setContentDescription(fi6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        uj9 uj9Var = this.c;
        if (i == 1) {
            dx3 dx3Var = this.d;
            if (dx3Var != null) {
                dx3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            dx3 dx3Var2 = this.d;
            ix3 ix3Var = this.Q;
            if (ix3Var != null) {
                i3 = ((rjd) ix3Var).I2(this.y);
            } else {
                if (this.r <= 0) {
                    if (bm.R1()) {
                        this.r = bm.M(150.0f);
                    } else {
                        this.r = ij7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (bm.R1()) {
                        i4 = bm.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = ij7.d1().getInt("kbd_height_land3", bm.M(200.0f));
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
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dx3Var2.getLayoutParams();
            layoutParams.height = i3;
            dx3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax3.onPreDraw():boolean");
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
            jwa jwaVar = this.f;
            if (jwaVar != null) {
                this.x = i3;
                jwaVar.requestLayout();
                uj9Var.a(2131231511, true);
                y();
            }
            r();
            ix3 ix3Var2 = this.Q;
            dx3 dx3Var3 = this.d;
            if (ix3Var2 != null) {
                dx3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            dx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                uj9Var.a(2131232770, true);
            } else {
                uj9Var.a(2131231519, true);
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
        jwa jwaVar2 = this.f;
        if (jwaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            jwaVar2.requestLayout();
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
                ij7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ij7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            ix3 ix3Var = this.Q;
            if (ix3Var != null) {
                i4 = ((rjd) ix3Var).I2(this.y);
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
                jwa jwaVar = this.f;
                if (jwaVar != null) {
                    this.x = layoutParams.height;
                    jwaVar.requestLayout();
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
        cx3 cx3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (cx3Var.isFocused() && i > 0) {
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
        if (!cx3Var.isFocused() || i <= 0) {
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
        return this instanceof yd5;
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
        if (i == ov7.n4) {
            dx3 dx3Var = this.d;
            if (dx3Var != null) {
                dx3Var.Q.m1();
            }
            cx3 cx3Var = this.a;
            if (cx3Var != null) {
                int currentTextColor = cx3Var.getCurrentTextColor();
                cx3Var.setTextColor(-1);
                cx3Var.setTextColor(currentTextColor);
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
        dx3 dx3Var = this.d;
        if (dx3Var != null && dx3Var.d1 != wkc.t0) {
            this.f.removeView(dx3Var);
            dx3Var = null;
            this.d = null;
        }
        if (dx3Var != null) {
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
        dx3 dx3Var2 = new dx3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = dx3Var2;
        dx3Var2.c = this.c0;
        dx3Var2.V0 = this.U;
        dx3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new gx3(this));
        this.f.addView(this.d);
    }

    public vw3 getEditText() {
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

    public m54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        ix3 ix3Var = this.Q;
        if (ix3Var != null) {
            return ((rjd) ix3Var).I2(this.y);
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
        dx3 dx3Var;
        if (!this.e && (dx3Var = this.d) != null && dx3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            dx3 dx3Var2 = this.d;
            if (dx3Var2 != null) {
                dx3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        ix3 ix3Var = this.Q;
        cx3 cx3Var = this.a;
        if (ix3Var != null) {
            ((b32) ((rjd) ix3Var).a).j(cx3Var);
        } else {
            bm.w1(cx3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            dx3 dx3Var = this.d;
            if (dx3Var != null && dx3Var.getVisibility() == 0 && !this.N) {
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
            dx3 dx3Var2 = this.d;
            if (dx3Var2 != null) {
                dx3Var2.r(false);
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
        dx3 dx3Var = this.d;
        if (dx3Var != null && dx3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        ov7.e().n(this, ov7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            dx3Var.A();
        }
        jwa jwaVar = this.f;
        if (jwaVar != null) {
            jwaVar.r.remove(this);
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
                jwa jwaVar = this.f;
                if (jwaVar != null) {
                    jwaVar.requestLayout();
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
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            dx3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        cx3 cx3Var = this.a;
        cx3Var.setEnabled(z);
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
            if (fi6.a0) {
                i2 = bm.M(40.0f);
            } else {
                i2 = 0;
            }
            if (fi6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            cx3Var.setPadding(i2, 0, M, M2);
            return;
        }
        cx3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(ix3 ix3Var) {
        this.Q = ix3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(jwa jwaVar) {
        jwa jwaVar2 = this.f;
        if (jwaVar2 != null) {
            jwaVar2.r.remove(this);
        }
        this.f = jwaVar;
        jwaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        cx3 cx3Var = this.a;
        int inputType = cx3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (cx3Var.getInputType() != i) {
            cx3Var.setInputType(i);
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
            cx3 cx3Var = this.a;
            cx3Var.requestFocus();
            ix3 ix3Var = this.Q;
            if (ix3Var != null) {
                ((b32) ((rjd) ix3Var).a).v(cx3Var);
            } else {
                bm.H3(cx3Var);
            }
            if (!bm.D && !this.w && !bm.E && !bm.R1()) {
                this.N = true;
                x();
                bx3 bx3Var = this.P;
                bm.r(bx3Var);
                bm.g3(bx3Var, 100L);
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
        cx3 cx3Var = this.a;
        cx3Var.requestFocus();
        ix3 ix3Var = this.Q;
        if (ix3Var != null) {
            ((b32) ((rjd) ix3Var).a).v(cx3Var);
        } else {
            bm.H3(cx3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        ix3 ix3Var2 = this.Q;
        bx3 bx3Var = this.P;
        if (ix3Var2 != null) {
            if (cx3Var.isFocused() && ((b32) ((rjd) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!bm.D && !z) {
                this.N = true;
                xf3 xf3Var = this.W;
                bm.r(xf3Var);
                bm.g3(xf3Var, 1500L);
                if (!bm.E && !bm.R1()) {
                    bm.r(bx3Var);
                    bm.g3(bx3Var, 100L);
                }
            }
        } else if (!bm.D && !this.w && !bm.E && !bm.R1()) {
            this.N = true;
            bm.r(bx3Var);
            bm.g3(bx3Var, 100L);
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

    public void setDelegate(hx3 hx3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, dx3 dx3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public jx3(Context context, rz0 rz0Var, fb2 fb2Var) {
        this(context, rz0Var, fb2Var, 0, false, null);
    }
}
