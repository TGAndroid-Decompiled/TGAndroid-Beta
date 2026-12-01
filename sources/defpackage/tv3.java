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
public class tv3 extends FrameLayout implements gr7, rra {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final vsb M;
    public boolean N;
    public boolean O;
    public final lv3 P;
    public sv3 Q;
    public kv3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final ie3 W;
    public final mv3 a;
    public boolean a0;
    public final p41 b;
    public boolean b0;
    public final of9 c;
    public int c0;
    public nv3 d;
    public boolean e;
    public sra f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public tv3(Context context, sra sraVar, e eVar, int i, boolean z, vsb vsbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new lv3(this, (byte) 0);
        this.W = new ie3(this, (byte) 22);
        this.c0 = 2;
        this.J = z;
        this.M = vsbVar;
        this.L = i;
        this.h = eVar;
        this.f = sraVar;
        sraVar.r.add(this);
        mv3 mv3Var = new mv3(this, context, vsbVar, i);
        this.a = mv3Var;
        mv3Var.setImeOptions(268435456);
        mv3Var.setInputType(mv3Var.getInputType() | 16384);
        mv3Var.setFocusable(mv3Var.isEnabled());
        mv3Var.setCursorSize(gl.M(20.0f));
        mv3Var.setCursorWidth(1.5f);
        int i4 = zsb.G6;
        xtb.l(mv3Var, 30, i4, vsbVar);
        if (i == 0) {
            mv3Var.setTextSize(1, 18.0f);
            mv3Var.setMaxLines(4);
            if (ue6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            mv3Var.setGravity(i2 | 16);
            mv3Var.setBackground(null);
            xtb.F(mv3Var, zsb.k6, zsb.l6, zsb.p7, vsbVar);
            xtb.D(mv3Var, zsb.H6, vsbVar);
            xtb.X(mv3Var, i4, vsbVar);
            xtb.l(mv3Var, 36, zsb.mg, vsbVar);
            if (ue6.a0) {
                i3 = gl.M(40.0f);
            } else {
                i3 = 0;
            }
            if (ue6.a0) {
                M = 0;
            } else {
                M = gl.M(40.0f);
            }
            mv3Var.setPadding(i3, 0, M, gl.M(11.0f));
            boolean z2 = ue6.a0;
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
            addView(mv3Var, rxe.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                mv3Var.setTextSize(1, 18.0f);
                mv3Var.setMaxLines(4);
                mv3Var.setGravity(19);
                xtb.D(mv3Var, zsb.t5, vsbVar);
                xtb.X(mv3Var, zsb.j5, vsbVar);
                mv3Var.setBackground(null);
                mv3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
                addView(mv3Var, rxe.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                mv3Var.setTextSize(1, 18.0f);
                mv3Var.setMaxLines(4);
                mv3Var.setGravity(19);
                xtb.D(mv3Var, zsb.t5, vsbVar);
                xtb.X(mv3Var, zsb.j5, vsbVar);
                mv3Var.setBackground(null);
                mv3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
                addView(mv3Var, rxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            mv3Var.setTextSize(1, 16.0f);
            mv3Var.setMaxLines(8);
            mv3Var.setGravity(19);
            mv3Var.setAllowTextEntitiesIntersection(true);
            mv3Var.setHintTextColor(-1929379841);
            mv3Var.setTextColor(-1);
            mv3Var.setCursorColor(-1);
            mv3Var.setBackground(null);
            mv3Var.setClipToPadding(false);
            mv3Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
            mv3Var.setHandlesColor(-1);
            mv3Var.setHighlightColor(822083583);
            mv3Var.setLinkTextColor(-12147733);
            mv3Var.E = -1;
            mv3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(mv3Var, rxe.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        p41 p41Var = new p41(this, context);
        this.b = p41Var;
        p41Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        of9 of9Var = new of9(context);
        this.c = of9Var;
        p41Var.setImageDrawable(of9Var);
        if (i == 0) {
            xtb.x(this, of9Var, zsb.Oe, vsbVar, PorterDuff.Mode.MULTIPLY);
            of9Var.a(2131232762, false);
            addView(p41Var, rxe.d(48, 48.0f, (ue6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                xtb.x(this, of9Var, zsb.Oe, vsbVar, PorterDuff.Mode.MULTIPLY);
                of9Var.a(2131231519, false);
                addView(p41Var, rxe.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                xtb.x(this, of9Var, zsb.f7, vsbVar, PorterDuff.Mode.MULTIPLY);
                of9Var.a(2131231519, false);
                addView(p41Var, rxe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                xtb.x(this, of9Var, zsb.Oe, vsbVar, PorterDuff.Mode.MULTIPLY);
                of9Var.a(2131231519, false);
                addView(p41Var, rxe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            of9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            of9Var.a(2131231519, false);
            addView(p41Var, rxe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i5, vsbVar), 1, -1);
        ttb M2 = xtb.M(i5);
        p41Var.setBackground(f0);
        xtb.j(p41Var, f0, null, M2, vsbVar);
        p41Var.setOnClickListener(new c0(this, sraVar, vsbVar, (byte) 28));
        p41Var.setContentDescription(ue6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        of9 of9Var = this.c;
        if (i == 1) {
            nv3 nv3Var = this.d;
            if (nv3Var != null) {
                nv3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            nv3 nv3Var2 = this.d;
            sv3 sv3Var = this.Q;
            if (sv3Var != null) {
                i3 = ((oed) sv3Var).I0(this.y);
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
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nv3Var2.getLayoutParams();
            layoutParams.height = i3;
            nv3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv3.onPreDraw():boolean");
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
            sra sraVar = this.f;
            if (sraVar != null) {
                this.x = i3;
                sraVar.requestLayout();
                of9Var.a(2131231511, true);
                y();
            }
            r();
            sv3 sv3Var2 = this.Q;
            nv3 nv3Var3 = this.d;
            if (sv3Var2 != null) {
                nv3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            nv3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                of9Var.a(2131232762, true);
            } else {
                of9Var.a(2131231519, true);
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
        sra sraVar2 = this.f;
        if (sraVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            sraVar2.requestLayout();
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
            sv3 sv3Var = this.Q;
            if (sv3Var != null) {
                i4 = ((oed) sv3Var).I0(this.y);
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
                sra sraVar = this.f;
                if (sraVar != null) {
                    this.x = layoutParams.height;
                    sraVar.requestLayout();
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
        mv3 mv3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (mv3Var.isFocused() && i > 0) {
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
        if (!mv3Var.isFocused() || i <= 0) {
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
        return this instanceof oa5;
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
        if (i == kr7.l4) {
            nv3 nv3Var = this.d;
            if (nv3Var != null) {
                nv3Var.Q.l1();
            }
            mv3 mv3Var = this.a;
            if (mv3Var != null) {
                int currentTextColor = mv3Var.getCurrentTextColor();
                mv3Var.setTextColor(-1);
                mv3Var.setTextColor(currentTextColor);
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
        nv3 nv3Var = this.d;
        if (nv3Var != null && nv3Var.d1 != yfc.t0) {
            this.f.removeView(nv3Var);
            nv3Var = null;
            this.d = null;
        }
        if (nv3Var != null) {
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
        nv3 nv3Var2 = new nv3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = nv3Var2;
        nv3Var2.c = this.c0;
        nv3Var2.V0 = this.U;
        nv3Var2.setVisibility(8);
        this.V = 0.0f;
        if (gl.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new qv3(this));
        this.f.addView(this.d);
    }

    public fv3 getEditText() {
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

    public w34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        sv3 sv3Var = this.Q;
        if (sv3Var != null) {
            return ((oed) sv3Var).I0(this.y);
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
        nv3 nv3Var;
        if (!this.e && (nv3Var = this.d) != null && nv3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            nv3 nv3Var2 = this.d;
            if (nv3Var2 != null) {
                nv3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        sv3 sv3Var = this.Q;
        mv3 mv3Var = this.a;
        if (sv3Var != null) {
            ((j22) ((oed) sv3Var).a).j(mv3Var);
        } else {
            gl.u1(mv3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            nv3 nv3Var = this.d;
            if (nv3Var != null && nv3Var.getVisibility() == 0 && !this.N) {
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
            nv3 nv3Var2 = this.d;
            if (nv3Var2 != null) {
                nv3Var2.r(false);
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
        nv3 nv3Var = this.d;
        if (nv3Var != null && nv3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.e().b(this, kr7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        kr7.e().n(this, kr7.l4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        nv3 nv3Var = this.d;
        if (nv3Var != null) {
            nv3Var.A();
        }
        sra sraVar = this.f;
        if (sraVar != null) {
            sraVar.r.remove(this);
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
                sra sraVar = this.f;
                if (sraVar != null) {
                    sraVar.requestLayout();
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
        nv3 nv3Var = this.d;
        if (nv3Var != null) {
            nv3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        mv3 mv3Var = this.a;
        mv3Var.setEnabled(z);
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
            if (ue6.a0) {
                i2 = gl.M(40.0f);
            } else {
                i2 = 0;
            }
            if (ue6.a0) {
                M = 0;
            } else {
                M = gl.M(40.0f);
            }
            mv3Var.setPadding(i2, 0, M, M2);
            return;
        }
        mv3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(sv3 sv3Var) {
        this.Q = sv3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(sra sraVar) {
        sra sraVar2 = this.f;
        if (sraVar2 != null) {
            sraVar2.r.remove(this);
        }
        this.f = sraVar;
        sraVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        mv3 mv3Var = this.a;
        int inputType = mv3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (mv3Var.getInputType() != i) {
            mv3Var.setInputType(i);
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
            mv3 mv3Var = this.a;
            mv3Var.requestFocus();
            sv3 sv3Var = this.Q;
            if (sv3Var != null) {
                ((j22) ((oed) sv3Var).a).w(mv3Var);
            } else {
                gl.F3(mv3Var);
            }
            if (!gl.D && !this.w && !gl.E && !gl.P1()) {
                this.N = true;
                x();
                lv3 lv3Var = this.P;
                gl.r(lv3Var);
                gl.e3(lv3Var, 100L);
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
        mv3 mv3Var = this.a;
        mv3Var.requestFocus();
        sv3 sv3Var = this.Q;
        if (sv3Var != null) {
            ((j22) ((oed) sv3Var).a).w(mv3Var);
        } else {
            gl.F3(mv3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        sv3 sv3Var2 = this.Q;
        lv3 lv3Var = this.P;
        if (sv3Var2 != null) {
            if (mv3Var.isFocused() && ((j22) ((oed) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!gl.D && !z) {
                this.N = true;
                ie3 ie3Var = this.W;
                gl.r(ie3Var);
                gl.e3(ie3Var, 1500L);
                if (!gl.E && !gl.P1()) {
                    gl.r(lv3Var);
                    gl.e3(lv3Var, 100L);
                }
            }
        } else if (!gl.D && !this.w && !gl.E && !gl.P1()) {
            this.N = true;
            gl.r(lv3Var);
            gl.e3(lv3Var, 100L);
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

    public void x() {
    }

    public void setDelegate(rv3 rv3Var) {
    }

    public void h(Canvas canvas, nv3 nv3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public tv3(Context context, uy0 uy0Var, ha2 ha2Var) {
        this(context, uy0Var, ha2Var, 0, false, null);
    }
}
