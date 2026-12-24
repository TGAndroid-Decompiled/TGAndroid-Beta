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
public class nx3 extends FrameLayout implements tw7, nya {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final k0c M;
    public boolean N;
    public boolean O;
    public final gx3 P;
    public mx3 Q;
    public fx3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final uf3 W;
    public final hx3 a;
    public boolean a0;
    public final j51 b;
    public boolean b0;
    public final vl9 c;
    public int c0;
    public ix3 d;
    public boolean e;
    public oya f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public nx3(Context context, oya oyaVar, e eVar, int i, boolean z, k0c k0cVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new gx3(this, (byte) 0);
        this.W = new uf3(this, (byte) 19);
        this.c0 = 2;
        this.J = z;
        this.M = k0cVar;
        this.L = i;
        this.h = eVar;
        this.f = oyaVar;
        oyaVar.r.add(this);
        hx3 hx3Var = new hx3(this, context, k0cVar, i);
        this.a = hx3Var;
        hx3Var.setImeOptions(268435456);
        hx3Var.setInputType(hx3Var.getInputType() | 16384);
        hx3Var.setFocusable(hx3Var.isEnabled());
        hx3Var.setCursorSize(bm.M(20.0f));
        hx3Var.setCursorWidth(1.5f);
        int i5 = p0c.A6;
        r1c.l(hx3Var, 30, i5, k0cVar);
        if (i == 0) {
            hx3Var.setTextSize(1, 18.0f);
            hx3Var.setMaxLines(4);
            if (wi6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            hx3Var.setGravity(i3 | 16);
            hx3Var.setBackground(null);
            r1c.F(hx3Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
            r1c.D(hx3Var, p0c.B6, k0cVar);
            r1c.X(hx3Var, i5, k0cVar);
            r1c.l(hx3Var, 36, p0c.gg, k0cVar);
            if (wi6.a0) {
                i4 = bm.M(40.0f);
            } else {
                i4 = 0;
            }
            if (wi6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            hx3Var.setPadding(i4, 0, M, bm.M(11.0f));
            boolean z2 = wi6.a0;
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
            addView(hx3Var, o6f.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                hx3Var.setTextSize(1, 18.0f);
                hx3Var.setMaxLines(4);
                hx3Var.setGravity(19);
                r1c.D(hx3Var, p0c.n5, k0cVar);
                r1c.X(hx3Var, p0c.d5, k0cVar);
                hx3Var.setBackground(null);
                hx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(hx3Var, o6f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                hx3Var.setTextSize(1, 18.0f);
                hx3Var.setMaxLines(4);
                hx3Var.setGravity(19);
                r1c.D(hx3Var, p0c.n5, k0cVar);
                r1c.X(hx3Var, p0c.d5, k0cVar);
                hx3Var.setBackground(null);
                hx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(hx3Var, o6f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            hx3Var.setTextSize(1, 16.0f);
            hx3Var.setMaxLines(8);
            hx3Var.setGravity(19);
            hx3Var.setAllowTextEntitiesIntersection(true);
            hx3Var.setHintTextColor(-1929379841);
            hx3Var.setTextColor(-1);
            hx3Var.setCursorColor(-1);
            hx3Var.setBackground(null);
            hx3Var.setClipToPadding(false);
            hx3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            hx3Var.setHandlesColor(-1);
            hx3Var.setHighlightColor(822083583);
            hx3Var.setLinkTextColor(-12147733);
            hx3Var.E = -1;
            hx3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(hx3Var, o6f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        j51 j51Var = new j51(this, context);
        this.b = j51Var;
        j51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        vl9 vl9Var = new vl9(context);
        this.c = vl9Var;
        j51Var.setImageDrawable(vl9Var);
        if (i == 0) {
            r1c.x(this, vl9Var, p0c.Ie, k0cVar, PorterDuff.Mode.MULTIPLY);
            vl9Var.a(2131232774, false);
            if (wi6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(j51Var, o6f.d(48, 48.0f, i2 | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                r1c.x(this, vl9Var, p0c.Ie, k0cVar, PorterDuff.Mode.MULTIPLY);
                vl9Var.a(2131231521, false);
                addView(j51Var, o6f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                r1c.x(this, vl9Var, p0c.Z6, k0cVar, PorterDuff.Mode.MULTIPLY);
                vl9Var.a(2131231521, false);
                addView(j51Var, o6f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                r1c.x(this, vl9Var, p0c.Ie, k0cVar, PorterDuff.Mode.MULTIPLY);
                vl9Var.a(2131231521, false);
                addView(j51Var, o6f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            vl9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            vl9Var.a(2131231521, false);
            addView(j51Var, o6f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i6 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i6, k0cVar), 1, -1);
        n1c M2 = r1c.M(i6);
        j51Var.setBackground(d0);
        r1c.j(j51Var, d0, null, M2, k0cVar);
        j51Var.setOnClickListener(new c0(this, oyaVar, k0cVar, (byte) 28));
        j51Var.setContentDescription(wi6.M0(2131751152, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        vl9 vl9Var = this.c;
        if (i == 1) {
            ix3 ix3Var = this.d;
            if (ix3Var != null) {
                ix3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            ix3 ix3Var2 = this.d;
            mx3 mx3Var = this.Q;
            if (mx3Var != null) {
                i3 = ((mnd) mx3Var).p(this.y);
            } else {
                if (this.r <= 0) {
                    if (bm.S1()) {
                        this.r = bm.M(150.0f);
                    } else {
                        this.r = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (bm.S1()) {
                        i4 = bm.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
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
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ix3Var2.getLayoutParams();
            layoutParams.height = i3;
            ix3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.R = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.S = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.R);
            } else if (this.Q != null || (!bm.E && !bm.S1())) {
                d();
                l();
            }
            oya oyaVar = this.f;
            if (oyaVar != null) {
                this.x = i3;
                oyaVar.requestLayout();
                vl9Var.a(2131231513, true);
                y();
            }
            r();
            mx3 mx3Var2 = this.Q;
            ix3 ix3Var3 = this.d;
            if (mx3Var2 != null) {
                ix3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            ix3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                vl9Var.a(2131232774, true);
            } else {
                vl9Var.a(2131231521, true);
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
        oya oyaVar2 = this.f;
        if (oyaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            oyaVar2.requestLayout();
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
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i6 = this.L) == 2 || i6 == 3) && !bm.E && !bm.S1())) {
            if (z) {
                this.s = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                pk7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            mx3 mx3Var = this.Q;
            if (mx3Var != null) {
                i4 = ((mnd) mx3Var).p(this.y);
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
                oya oyaVar = this.f;
                if (oyaVar != null) {
                    this.x = layoutParams.height;
                    oyaVar.requestLayout();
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
        hx3 hx3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (hx3Var.isFocused() && i > 0) {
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
        if (!hx3Var.isFocused() || i <= 0) {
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
        return this instanceof ne5;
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
        if (i == xw7.q4) {
            ix3 ix3Var = this.d;
            if (ix3Var != null) {
                ix3Var.Q.n1();
            }
            hx3 hx3Var = this.a;
            if (hx3Var != null) {
                int currentTextColor = hx3Var.getCurrentTextColor();
                hx3Var.setTextColor(-1);
                hx3Var.setTextColor(currentTextColor);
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
        ix3 ix3Var = this.d;
        if (ix3Var != null && ix3Var.d1 != znc.t0) {
            this.f.removeView(ix3Var);
            ix3Var = null;
            this.d = null;
        }
        if (ix3Var != null) {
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
        ix3 ix3Var2 = new ix3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = ix3Var2;
        ix3Var2.c = this.c0;
        ix3Var2.V0 = this.U;
        ix3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new kx3(this));
        this.f.addView(this.d);
    }

    public zw3 getEditText() {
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

    public n54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        mx3 mx3Var = this.Q;
        if (mx3Var != null) {
            return ((mnd) mx3Var).p(this.y);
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
        ix3 ix3Var;
        if (!this.e && (ix3Var = this.d) != null && ix3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            ix3 ix3Var2 = this.d;
            if (ix3Var2 != null) {
                ix3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        mx3 mx3Var = this.Q;
        hx3 hx3Var = this.a;
        if (mx3Var != null) {
            ((u22) ((mnd) mx3Var).b).j(hx3Var);
        } else {
            bm.x1(hx3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            ix3 ix3Var = this.d;
            if (ix3Var != null && ix3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new hy0(this, measuredHeight, (byte) 1));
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
            ix3 ix3Var2 = this.d;
            if (ix3Var2 != null) {
                ix3Var2.r(false);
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
        ix3 ix3Var = this.d;
        if (ix3Var != null && ix3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        xw7.e().n(this, xw7.q4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        ix3 ix3Var = this.d;
        if (ix3Var != null) {
            ix3Var.A();
        }
        oya oyaVar = this.f;
        if (oyaVar != null) {
            oyaVar.r.remove(this);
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
                oya oyaVar = this.f;
                if (oyaVar != null) {
                    oyaVar.requestLayout();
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
        ix3 ix3Var = this.d;
        if (ix3Var != null) {
            ix3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        hx3 hx3Var = this.a;
        hx3Var.setEnabled(z);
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
            if (wi6.a0) {
                i2 = bm.M(40.0f);
            } else {
                i2 = 0;
            }
            if (wi6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            hx3Var.setPadding(i2, 0, M, M2);
            return;
        }
        hx3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(mx3 mx3Var) {
        this.Q = mx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(oya oyaVar) {
        oya oyaVar2 = this.f;
        if (oyaVar2 != null) {
            oyaVar2.r.remove(this);
        }
        this.f = oyaVar;
        oyaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        hx3 hx3Var = this.a;
        int inputType = hx3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (hx3Var.getInputType() != i) {
            hx3Var.setInputType(i);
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
            hx3 hx3Var = this.a;
            hx3Var.requestFocus();
            mx3 mx3Var = this.Q;
            if (mx3Var != null) {
                ((u22) ((mnd) mx3Var).b).v(hx3Var);
            } else {
                bm.I3(hx3Var);
            }
            if (!bm.D && !this.w && !bm.E && !bm.S1()) {
                this.N = true;
                x();
                gx3 gx3Var = this.P;
                bm.r(gx3Var);
                bm.h3(gx3Var, 100L);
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
        hx3 hx3Var = this.a;
        hx3Var.requestFocus();
        mx3 mx3Var = this.Q;
        if (mx3Var != null) {
            ((u22) ((mnd) mx3Var).b).v(hx3Var);
        } else {
            bm.I3(hx3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        mx3 mx3Var2 = this.Q;
        gx3 gx3Var = this.P;
        if (mx3Var2 != null) {
            if (hx3Var.isFocused() && ((u22) ((mnd) this.Q).b).G) {
                z = true;
            }
            this.w = z;
            if (!bm.D && !z) {
                this.N = true;
                uf3 uf3Var = this.W;
                bm.r(uf3Var);
                bm.h3(uf3Var, 1500L);
                if (!bm.E && !bm.S1()) {
                    bm.r(gx3Var);
                    bm.h3(gx3Var, 100L);
                }
            }
        } else if (!bm.D && !this.w && !bm.E && !bm.S1()) {
            this.N = true;
            bm.r(gx3Var);
            bm.h3(gx3Var, 100L);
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

    public void setDelegate(lx3 lx3Var) {
    }

    public void h(Canvas canvas, ix3 ix3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public nx3(Context context, nz0 nz0Var, eb2 eb2Var) {
        this(context, nz0Var, eb2Var, 0, false, null);
    }
}
