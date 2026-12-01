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
public class uv3 extends FrameLayout implements jr7, ura {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final ysb M;
    public boolean N;
    public boolean O;
    public final mv3 P;
    public tv3 Q;
    public lv3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final ie3 W;
    public final nv3 a;
    public boolean a0;
    public final p41 b;
    public boolean b0;
    public final rf9 c;
    public int c0;
    public ov3 d;
    public boolean e;
    public vra f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public uv3(Context context, vra vraVar, e eVar, int i, boolean z, ysb ysbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new mv3(this, (byte) 0);
        this.W = new ie3(this, (byte) 20);
        this.c0 = 2;
        this.J = z;
        this.M = ysbVar;
        this.L = i;
        this.h = eVar;
        this.f = vraVar;
        vraVar.r.add(this);
        nv3 nv3Var = new nv3(this, context, ysbVar, i);
        this.a = nv3Var;
        nv3Var.setImeOptions(268435456);
        nv3Var.setInputType(nv3Var.getInputType() | 16384);
        nv3Var.setFocusable(nv3Var.isEnabled());
        nv3Var.setCursorSize(gl.M(20.0f));
        nv3Var.setCursorWidth(1.5f);
        int i4 = ctb.G6;
        aub.l(nv3Var, 30, i4, ysbVar);
        if (i == 0) {
            nv3Var.setTextSize(1, 18.0f);
            nv3Var.setMaxLines(4);
            if (ve6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            nv3Var.setGravity(i2 | 16);
            nv3Var.setBackground(null);
            aub.F(nv3Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
            aub.D(nv3Var, ctb.H6, ysbVar);
            aub.X(nv3Var, i4, ysbVar);
            aub.l(nv3Var, 36, ctb.mg, ysbVar);
            if (ve6.a0) {
                i3 = gl.M(40.0f);
            } else {
                i3 = 0;
            }
            if (ve6.a0) {
                M = 0;
            } else {
                M = gl.M(40.0f);
            }
            nv3Var.setPadding(i3, 0, M, gl.M(11.0f));
            boolean z2 = ve6.a0;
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
            addView(nv3Var, uxe.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                nv3Var.setTextSize(1, 18.0f);
                nv3Var.setMaxLines(4);
                nv3Var.setGravity(19);
                aub.D(nv3Var, ctb.t5, ysbVar);
                aub.X(nv3Var, ctb.j5, ysbVar);
                nv3Var.setBackground(null);
                nv3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
                addView(nv3Var, uxe.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                nv3Var.setTextSize(1, 18.0f);
                nv3Var.setMaxLines(4);
                nv3Var.setGravity(19);
                aub.D(nv3Var, ctb.t5, ysbVar);
                aub.X(nv3Var, ctb.j5, ysbVar);
                nv3Var.setBackground(null);
                nv3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
                addView(nv3Var, uxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            nv3Var.setTextSize(1, 16.0f);
            nv3Var.setMaxLines(8);
            nv3Var.setGravity(19);
            nv3Var.setAllowTextEntitiesIntersection(true);
            nv3Var.setHintTextColor(-1929379841);
            nv3Var.setTextColor(-1);
            nv3Var.setCursorColor(-1);
            nv3Var.setBackground(null);
            nv3Var.setClipToPadding(false);
            nv3Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
            nv3Var.setHandlesColor(-1);
            nv3Var.setHighlightColor(822083583);
            nv3Var.setLinkTextColor(-12147733);
            nv3Var.E = -1;
            nv3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(nv3Var, uxe.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        p41 p41Var = new p41(this, context);
        this.b = p41Var;
        p41Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        rf9 rf9Var = new rf9(context);
        this.c = rf9Var;
        p41Var.setImageDrawable(rf9Var);
        if (i == 0) {
            aub.x(this, rf9Var, ctb.Oe, ysbVar, PorterDuff.Mode.MULTIPLY);
            rf9Var.a(2131232762, false);
            addView(p41Var, uxe.d(48, 48.0f, (ve6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                aub.x(this, rf9Var, ctb.Oe, ysbVar, PorterDuff.Mode.MULTIPLY);
                rf9Var.a(2131231519, false);
                addView(p41Var, uxe.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                aub.x(this, rf9Var, ctb.f7, ysbVar, PorterDuff.Mode.MULTIPLY);
                rf9Var.a(2131231519, false);
                addView(p41Var, uxe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                aub.x(this, rf9Var, ctb.Oe, ysbVar, PorterDuff.Mode.MULTIPLY);
                rf9Var.a(2131231519, false);
                addView(p41Var, uxe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            rf9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            rf9Var.a(2131231519, false);
            addView(p41Var, uxe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i5, ysbVar), 1, -1);
        wtb M2 = aub.M(i5);
        p41Var.setBackground(f0);
        aub.j(p41Var, f0, null, M2, ysbVar);
        p41Var.setOnClickListener(new c0(this, vraVar, ysbVar, (byte) 28));
        p41Var.setContentDescription(ve6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        rf9 rf9Var = this.c;
        if (i == 1) {
            ov3 ov3Var = this.d;
            if (ov3Var != null) {
                ov3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            ov3 ov3Var2 = this.d;
            tv3 tv3Var = this.Q;
            if (tv3Var != null) {
                i3 = ((red) tv3Var).I0(this.y);
            } else {
                if (this.r <= 0) {
                    if (gl.P1()) {
                        this.r = gl.M(150.0f);
                    } else {
                        this.r = fg7.d1().getInt("kbd_height", gl.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (gl.P1()) {
                        i4 = gl.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = fg7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = gl.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.K) {
                    i2 = gl.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(gl.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ov3Var2.getLayoutParams();
            layoutParams.height = i3;
            ov3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.R = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.S = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.R);
            } else if (this.Q != null || (!gl.E && !gl.P1())) {
                d();
                l();
            }
            vra vraVar = this.f;
            if (vraVar != null) {
                this.x = i3;
                vraVar.requestLayout();
                rf9Var.a(2131231511, true);
                y();
            }
            r();
            tv3 tv3Var2 = this.Q;
            ov3 ov3Var3 = this.d;
            if (tv3Var2 != null) {
                ov3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            ov3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                rf9Var.a(2131232762, true);
            } else {
                rf9Var.a(2131231519, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.Q == null && (gl.D || gl.E)) {
                this.d.setVisibility(8);
                this.V = 0.0f;
            }
        }
        vra vraVar2 = this.f;
        if (vraVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            vraVar2.requestLayout();
            y();
        }
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.Q == null && i > gl.M(50.0f) && ((this.w || (i6 = this.L) == 2 || i6 == 3) && !gl.E && !gl.P1())) {
            if (z) {
                this.s = i;
                fg7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                fg7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            tv3 tv3Var = this.Q;
            if (tv3Var != null) {
                i4 = ((red) tv3Var).I0(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.K) {
                    i3 = gl.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(gl.M(200.0f) + i4, gl.q.y);
                }
            }
            if (this.Q != null) {
                i5 = -1;
            } else {
                i5 = gl.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                vra vraVar = this.f;
                if (vraVar != null) {
                    this.x = layoutParams.height;
                    vraVar.requestLayout();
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
        nv3 nv3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (nv3Var.isFocused() && i > 0) {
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
        if (!nv3Var.isFocused() || i <= 0) {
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
            gl.r(this.P);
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
        return this instanceof pa5;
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
        if (i == nr7.l4) {
            ov3 ov3Var = this.d;
            if (ov3Var != null) {
                ov3Var.Q.l1();
            }
            nv3 nv3Var = this.a;
            if (nv3Var != null) {
                int currentTextColor = nv3Var.getCurrentTextColor();
                nv3Var.setTextColor(-1);
                nv3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q != null && this.N) {
            this.N = false;
            gl.r(this.W);
            gl.r(this.P);
        }
    }

    public void g() {
        boolean z;
        ov3 ov3Var = this.d;
        if (ov3Var != null && ov3Var.d1 != bgc.t0) {
            this.f.removeView(ov3Var);
            ov3Var = null;
            this.d = null;
        }
        if (ov3Var != null) {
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
        ov3 ov3Var2 = new ov3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = ov3Var2;
        ov3Var2.c = this.c0;
        ov3Var2.V0 = this.U;
        ov3Var2.setVisibility(8);
        this.V = 0.0f;
        if (gl.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new rv3(this));
        this.f.addView(this.d);
    }

    public gv3 getEditText() {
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

    public x34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        tv3 tv3Var = this.Q;
        if (tv3Var != null) {
            return ((red) tv3Var).I0(this.y);
        }
        Point point = gl.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.K) {
            i2 = gl.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(gl.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return vl.f();
    }

    public final void k() {
        ov3 ov3Var;
        if (!this.e && (ov3Var = this.d) != null && ov3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            ov3 ov3Var2 = this.d;
            if (ov3Var2 != null) {
                ov3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        tv3 tv3Var = this.Q;
        nv3 nv3Var = this.a;
        if (tv3Var != null) {
            ((j22) ((red) tv3Var).a).j(nv3Var);
        } else {
            gl.u1(nv3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            ov3 ov3Var = this.d;
            if (ov3Var != null && ov3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ox0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new rh2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
            } else {
                k();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            ov3 ov3Var2 = this.d;
            if (ov3Var2 != null) {
                ov3Var2.r(false);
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
        ov3 ov3Var = this.d;
        if (ov3Var != null && ov3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        nr7.e().n(this, nr7.l4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        ov3 ov3Var = this.d;
        if (ov3Var != null) {
            ov3Var.A();
        }
        vra vraVar = this.f;
        if (vraVar != null) {
            vraVar.r.remove(this);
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
                vra vraVar = this.f;
                if (vraVar != null) {
                    vraVar.requestLayout();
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
        ov3 ov3Var = this.d;
        if (ov3Var != null) {
            ov3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        nv3 nv3Var = this.a;
        nv3Var.setEnabled(z);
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
        int M2 = gl.M(f);
        if (z) {
            if (ve6.a0) {
                i2 = gl.M(40.0f);
            } else {
                i2 = 0;
            }
            if (ve6.a0) {
                M = 0;
            } else {
                M = gl.M(40.0f);
            }
            nv3Var.setPadding(i2, 0, M, M2);
            return;
        }
        nv3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(tv3 tv3Var) {
        this.Q = tv3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(vra vraVar) {
        vra vraVar2 = this.f;
        if (vraVar2 != null) {
            vraVar2.r.remove(this);
        }
        this.f = vraVar;
        vraVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        nv3 nv3Var = this.a;
        int inputType = nv3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (nv3Var.getInputType() != i) {
            nv3Var.setInputType(i);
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
            nv3 nv3Var = this.a;
            nv3Var.requestFocus();
            tv3 tv3Var = this.Q;
            if (tv3Var != null) {
                ((j22) ((red) tv3Var).a).w(nv3Var);
            } else {
                gl.F3(nv3Var);
            }
            if (!gl.D && !this.w && !gl.E && !gl.P1()) {
                this.N = true;
                x();
                mv3 mv3Var = this.P;
                gl.r(mv3Var);
                gl.e3(mv3Var, 100L);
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
        if (!gl.D && !this.F) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        nv3 nv3Var = this.a;
        nv3Var.requestFocus();
        tv3 tv3Var = this.Q;
        if (tv3Var != null) {
            ((j22) ((red) tv3Var).a).w(nv3Var);
        } else {
            gl.F3(nv3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        tv3 tv3Var2 = this.Q;
        mv3 mv3Var = this.P;
        if (tv3Var2 != null) {
            if (nv3Var.isFocused() && ((j22) ((red) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!gl.D && !z) {
                this.N = true;
                ie3 ie3Var = this.W;
                gl.r(ie3Var);
                gl.e3(ie3Var, 1500L);
                if (!gl.E && !gl.P1()) {
                    gl.r(mv3Var);
                    gl.e3(mv3Var, 100L);
                }
            }
        } else if (!gl.D && !this.w && !gl.E && !gl.P1()) {
            this.N = true;
            gl.r(mv3Var);
            gl.e3(mv3Var, 100L);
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

    public void setDelegate(sv3 sv3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, ov3 ov3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public uv3(Context context, uy0 uy0Var, ha2 ha2Var) {
        this(context, uy0Var, ha2Var, 0, false, null);
    }
}
