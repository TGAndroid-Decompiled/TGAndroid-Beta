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
public class nw3 extends FrameLayout implements zr7, nsa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final rtb M;
    public boolean N;
    public boolean O;
    public final fw3 P;
    public mw3 Q;
    public ew3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final bf3 W;
    public final gw3 a;
    public boolean a0;
    public final b51 b;
    public boolean b0;
    public final hg9 c;
    public int c0;
    public hw3 d;
    public boolean e;
    public osa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public nw3(Context context, osa osaVar, e eVar, int i, boolean z, rtb rtbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new fw3(this, (byte) 0);
        this.W = new bf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = rtbVar;
        this.L = i;
        this.h = eVar;
        this.f = osaVar;
        osaVar.r.add(this);
        gw3 gw3Var = new gw3(this, context, rtbVar, i);
        this.a = gw3Var;
        gw3Var.setImeOptions(268435456);
        gw3Var.setInputType(gw3Var.getInputType() | 16384);
        gw3Var.setFocusable(gw3Var.isEnabled());
        gw3Var.setCursorSize(ol.M(20.0f));
        gw3Var.setCursorWidth(1.5f);
        int i4 = wtb.G6;
        uub.l(gw3Var, 30, i4, rtbVar);
        if (i == 0) {
            gw3Var.setTextSize(1, 18.0f);
            gw3Var.setMaxLines(4);
            if (of6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            gw3Var.setGravity(i2 | 16);
            gw3Var.setBackground(null);
            uub.F(gw3Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
            uub.D(gw3Var, wtb.H6, rtbVar);
            uub.X(gw3Var, i4, rtbVar);
            uub.l(gw3Var, 36, wtb.mg, rtbVar);
            if (of6.a0) {
                i3 = ol.M(40.0f);
            } else {
                i3 = 0;
            }
            if (of6.a0) {
                M = 0;
            } else {
                M = ol.M(40.0f);
            }
            gw3Var.setPadding(i3, 0, M, ol.M(11.0f));
            boolean z2 = of6.a0;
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
            addView(gw3Var, sye.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                gw3Var.setTextSize(1, 18.0f);
                gw3Var.setMaxLines(4);
                gw3Var.setGravity(19);
                uub.D(gw3Var, wtb.t5, rtbVar);
                uub.X(gw3Var, wtb.j5, rtbVar);
                gw3Var.setBackground(null);
                gw3Var.setPadding(0, ol.M(11.0f), 0, ol.M(12.0f));
                addView(gw3Var, sye.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                gw3Var.setTextSize(1, 18.0f);
                gw3Var.setMaxLines(4);
                gw3Var.setGravity(19);
                uub.D(gw3Var, wtb.t5, rtbVar);
                uub.X(gw3Var, wtb.j5, rtbVar);
                gw3Var.setBackground(null);
                gw3Var.setPadding(0, ol.M(11.0f), 0, ol.M(12.0f));
                addView(gw3Var, sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            gw3Var.setTextSize(1, 16.0f);
            gw3Var.setMaxLines(8);
            gw3Var.setGravity(19);
            gw3Var.setAllowTextEntitiesIntersection(true);
            gw3Var.setHintTextColor(-1929379841);
            gw3Var.setTextColor(-1);
            gw3Var.setCursorColor(-1);
            gw3Var.setBackground(null);
            gw3Var.setClipToPadding(false);
            gw3Var.setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
            gw3Var.setHandlesColor(-1);
            gw3Var.setHighlightColor(822083583);
            gw3Var.setLinkTextColor(-12147733);
            gw3Var.E = -1;
            gw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(gw3Var, sye.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        b51 b51Var = new b51(this, context);
        this.b = b51Var;
        b51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        hg9 hg9Var = new hg9(context);
        this.c = hg9Var;
        b51Var.setImageDrawable(hg9Var);
        if (i == 0) {
            uub.x(this, hg9Var, wtb.Oe, rtbVar, PorterDuff.Mode.MULTIPLY);
            hg9Var.a(2131232763, false);
            addView(b51Var, sye.d(48, 48.0f, (of6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                uub.x(this, hg9Var, wtb.Oe, rtbVar, PorterDuff.Mode.MULTIPLY);
                hg9Var.a(2131231519, false);
                addView(b51Var, sye.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                uub.x(this, hg9Var, wtb.f7, rtbVar, PorterDuff.Mode.MULTIPLY);
                hg9Var.a(2131231519, false);
                addView(b51Var, sye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                uub.x(this, hg9Var, wtb.Oe, rtbVar, PorterDuff.Mode.MULTIPLY);
                hg9Var.a(2131231519, false);
                addView(b51Var, sye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            hg9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            hg9Var.a(2131231519, false);
            addView(b51Var, sye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i5, rtbVar), 1, -1);
        qub M2 = uub.M(i5);
        b51Var.setBackground(f0);
        uub.j(b51Var, f0, null, M2, rtbVar);
        b51Var.setOnClickListener(new c0(this, osaVar, rtbVar, (byte) 28));
        b51Var.setContentDescription(of6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        hg9 hg9Var = this.c;
        if (i == 1) {
            hw3 hw3Var = this.d;
            if (hw3Var != null) {
                hw3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            hw3 hw3Var2 = this.d;
            mw3 mw3Var = this.Q;
            if (mw3Var != null) {
                i3 = ((rfd) mw3Var).O0(this.y);
            } else {
                if (this.r <= 0) {
                    if (ol.P1()) {
                        this.r = ol.M(150.0f);
                    } else {
                        this.r = yg7.d1().getInt("kbd_height", ol.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (ol.P1()) {
                        i4 = ol.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = yg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = ol.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.K) {
                    i2 = ol.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(ol.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hw3Var2.getLayoutParams();
            layoutParams.height = i3;
            hw3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.R = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.S = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.R);
            } else if (this.Q != null || (!ol.E && !ol.P1())) {
                d();
                l();
            }
            osa osaVar = this.f;
            if (osaVar != null) {
                this.x = i3;
                osaVar.requestLayout();
                hg9Var.a(2131231511, true);
                y();
            }
            r();
            mw3 mw3Var2 = this.Q;
            hw3 hw3Var3 = this.d;
            if (mw3Var2 != null) {
                hw3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            hw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                hg9Var.a(2131232763, true);
            } else {
                hg9Var.a(2131231519, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.Q == null && (ol.D || ol.E)) {
                this.d.setVisibility(8);
                this.V = 0.0f;
            }
        }
        osa osaVar2 = this.f;
        if (osaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            osaVar2.requestLayout();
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
        if (this.Q == null && i > ol.M(50.0f) && ((this.w || (i6 = this.L) == 2 || i6 == 3) && !ol.E && !ol.P1())) {
            if (z) {
                this.s = i;
                yg7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                yg7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            mw3 mw3Var = this.Q;
            if (mw3Var != null) {
                i4 = ((rfd) mw3Var).O0(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.K) {
                    i3 = ol.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(ol.M(200.0f) + i4, ol.q.y);
                }
            }
            if (this.Q != null) {
                i5 = -1;
            } else {
                i5 = ol.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                osa osaVar = this.f;
                if (osaVar != null) {
                    this.x = layoutParams.height;
                    osaVar.requestLayout();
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
        gw3 gw3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (gw3Var.isFocused() && i > 0) {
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
        if (!gw3Var.isFocused() || i <= 0) {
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
            ol.r(this.P);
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
        return this instanceof ib5;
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
        if (i == ds7.l4) {
            hw3 hw3Var = this.d;
            if (hw3Var != null) {
                hw3Var.Q.m1();
            }
            gw3 gw3Var = this.a;
            if (gw3Var != null) {
                int currentTextColor = gw3Var.getCurrentTextColor();
                gw3Var.setTextColor(-1);
                gw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q != null && this.N) {
            this.N = false;
            ol.r(this.W);
            ol.r(this.P);
        }
    }

    public void g() {
        boolean z;
        hw3 hw3Var = this.d;
        if (hw3Var != null && hw3Var.d1 != xgc.t0) {
            this.f.removeView(hw3Var);
            hw3Var = null;
            this.d = null;
        }
        if (hw3Var != null) {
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
        hw3 hw3Var2 = new hw3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = hw3Var2;
        hw3Var2.c = this.c0;
        hw3Var2.V0 = this.U;
        hw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (ol.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new kw3(this));
        this.f.addView(this.d);
    }

    public zv3 getEditText() {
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

    public r44 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        mw3 mw3Var = this.Q;
        if (mw3Var != null) {
            return ((rfd) mw3Var).O0(this.y);
        }
        Point point = ol.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.K) {
            i2 = ol.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(ol.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return dm.f();
    }

    public final void k() {
        hw3 hw3Var;
        if (!this.e && (hw3Var = this.d) != null && hw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            hw3 hw3Var2 = this.d;
            if (hw3Var2 != null) {
                hw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        mw3 mw3Var = this.Q;
        gw3 gw3Var = this.a;
        if (mw3Var != null) {
            ((w22) ((rfd) mw3Var).a).j(gw3Var);
        } else {
            ol.u1(gw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            hw3 hw3Var = this.d;
            if (hw3Var != null && hw3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ay0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new ei2(this, (byte) 16));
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
            hw3 hw3Var2 = this.d;
            if (hw3Var2 != null) {
                hw3Var2.r(false);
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
        hw3 hw3Var = this.d;
        if (hw3Var != null && hw3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        ds7.e().n(this, ds7.l4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        hw3 hw3Var = this.d;
        if (hw3Var != null) {
            hw3Var.z();
        }
        osa osaVar = this.f;
        if (osaVar != null) {
            osaVar.r.remove(this);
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
                osa osaVar = this.f;
                if (osaVar != null) {
                    osaVar.requestLayout();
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
        hw3 hw3Var = this.d;
        if (hw3Var != null) {
            hw3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        gw3 gw3Var = this.a;
        gw3Var.setEnabled(z);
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
        int M2 = ol.M(f);
        if (z) {
            if (of6.a0) {
                i2 = ol.M(40.0f);
            } else {
                i2 = 0;
            }
            if (of6.a0) {
                M = 0;
            } else {
                M = ol.M(40.0f);
            }
            gw3Var.setPadding(i2, 0, M, M2);
            return;
        }
        gw3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(mw3 mw3Var) {
        this.Q = mw3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(osa osaVar) {
        osa osaVar2 = this.f;
        if (osaVar2 != null) {
            osaVar2.r.remove(this);
        }
        this.f = osaVar;
        osaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        gw3 gw3Var = this.a;
        int inputType = gw3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (gw3Var.getInputType() != i) {
            gw3Var.setInputType(i);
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
            gw3 gw3Var = this.a;
            gw3Var.requestFocus();
            mw3 mw3Var = this.Q;
            if (mw3Var != null) {
                ((w22) ((rfd) mw3Var).a).v(gw3Var);
            } else {
                ol.F3(gw3Var);
            }
            if (!ol.D && !this.w && !ol.E && !ol.P1()) {
                this.N = true;
                x();
                fw3 fw3Var = this.P;
                ol.r(fw3Var);
                ol.e3(fw3Var, 100L);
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
        if (!ol.D && !this.F) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        gw3 gw3Var = this.a;
        gw3Var.requestFocus();
        mw3 mw3Var = this.Q;
        if (mw3Var != null) {
            ((w22) ((rfd) mw3Var).a).v(gw3Var);
        } else {
            ol.F3(gw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        mw3 mw3Var2 = this.Q;
        fw3 fw3Var = this.P;
        if (mw3Var2 != null) {
            if (gw3Var.isFocused() && ((w22) ((rfd) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!ol.D && !z) {
                this.N = true;
                bf3 bf3Var = this.W;
                ol.r(bf3Var);
                ol.e3(bf3Var, 1500L);
                if (!ol.E && !ol.P1()) {
                    ol.r(fw3Var);
                    ol.e3(fw3Var, 100L);
                }
            }
        } else if (!ol.D && !this.w && !ol.E && !ol.P1()) {
            this.N = true;
            ol.r(fw3Var);
            ol.e3(fw3Var, 100L);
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

    public void setDelegate(lw3 lw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, hw3 hw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public nw3(Context context, gz0 gz0Var, ua2 ua2Var) {
        this(context, gz0Var, ua2Var, 0, false, null);
    }
}
