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
public class pw3 extends FrameLayout implements nt7, aua {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final hvb M;
    public boolean N;
    public boolean O;
    public final hw3 P;
    public ow3 Q;
    public gw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final bf3 W;
    public final iw3 a;
    public boolean a0;
    public final c51 b;
    public boolean b0;
    public final nh9 c;
    public int c0;
    public jw3 d;
    public boolean e;
    public bua f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public pw3(Context context, bua buaVar, e eVar, int i, boolean z, hvb hvbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new hw3(this, (byte) 0);
        this.W = new bf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = hvbVar;
        this.L = i;
        this.h = eVar;
        this.f = buaVar;
        buaVar.r.add(this);
        iw3 iw3Var = new iw3(this, context, hvbVar, i);
        this.a = iw3Var;
        iw3Var.setImeOptions(268435456);
        iw3Var.setInputType(iw3Var.getInputType() | 16384);
        iw3Var.setFocusable(iw3Var.isEnabled());
        iw3Var.setCursorSize(pl.M(20.0f));
        iw3Var.setCursorWidth(1.5f);
        int i4 = lvb.G6;
        jwb.l(iw3Var, 30, i4, hvbVar);
        if (i == 0) {
            iw3Var.setTextSize(1, 18.0f);
            iw3Var.setMaxLines(4);
            if (ag6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            iw3Var.setGravity(i2 | 16);
            iw3Var.setBackground(null);
            jwb.F(iw3Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
            jwb.D(iw3Var, lvb.H6, hvbVar);
            jwb.X(iw3Var, i4, hvbVar);
            jwb.l(iw3Var, 36, lvb.mg, hvbVar);
            if (ag6.a0) {
                i3 = pl.M(40.0f);
            } else {
                i3 = 0;
            }
            if (ag6.a0) {
                M = 0;
            } else {
                M = pl.M(40.0f);
            }
            iw3Var.setPadding(i3, 0, M, pl.M(11.0f));
            boolean z2 = ag6.a0;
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
            addView(iw3Var, j0f.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                iw3Var.setTextSize(1, 18.0f);
                iw3Var.setMaxLines(4);
                iw3Var.setGravity(19);
                jwb.D(iw3Var, lvb.t5, hvbVar);
                jwb.X(iw3Var, lvb.j5, hvbVar);
                iw3Var.setBackground(null);
                iw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
                addView(iw3Var, j0f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                iw3Var.setTextSize(1, 18.0f);
                iw3Var.setMaxLines(4);
                iw3Var.setGravity(19);
                jwb.D(iw3Var, lvb.t5, hvbVar);
                jwb.X(iw3Var, lvb.j5, hvbVar);
                iw3Var.setBackground(null);
                iw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
                addView(iw3Var, j0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            iw3Var.setTextSize(1, 16.0f);
            iw3Var.setMaxLines(8);
            iw3Var.setGravity(19);
            iw3Var.setAllowTextEntitiesIntersection(true);
            iw3Var.setHintTextColor(-1929379841);
            iw3Var.setTextColor(-1);
            iw3Var.setCursorColor(-1);
            iw3Var.setBackground(null);
            iw3Var.setClipToPadding(false);
            iw3Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
            iw3Var.setHandlesColor(-1);
            iw3Var.setHighlightColor(822083583);
            iw3Var.setLinkTextColor(-12147733);
            iw3Var.E = -1;
            iw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(iw3Var, j0f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        c51 c51Var = new c51(this, context);
        this.b = c51Var;
        c51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        nh9 nh9Var = new nh9(context);
        this.c = nh9Var;
        c51Var.setImageDrawable(nh9Var);
        if (i == 0) {
            jwb.x(this, nh9Var, lvb.Oe, hvbVar, PorterDuff.Mode.MULTIPLY);
            nh9Var.a(2131232767, false);
            addView(c51Var, j0f.d(48, 48.0f, (ag6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                jwb.x(this, nh9Var, lvb.Oe, hvbVar, PorterDuff.Mode.MULTIPLY);
                nh9Var.a(2131231519, false);
                addView(c51Var, j0f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                jwb.x(this, nh9Var, lvb.f7, hvbVar, PorterDuff.Mode.MULTIPLY);
                nh9Var.a(2131231519, false);
                addView(c51Var, j0f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                jwb.x(this, nh9Var, lvb.Oe, hvbVar, PorterDuff.Mode.MULTIPLY);
                nh9Var.a(2131231519, false);
                addView(c51Var, j0f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            nh9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            nh9Var.a(2131231519, false);
            addView(c51Var, j0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i5, hvbVar), 1, -1);
        fwb M2 = jwb.M(i5);
        c51Var.setBackground(f0);
        jwb.j(c51Var, f0, null, M2, hvbVar);
        c51Var.setOnClickListener(new c0(this, buaVar, hvbVar, (byte) 28));
        c51Var.setContentDescription(ag6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        nh9 nh9Var = this.c;
        if (i == 1) {
            jw3 jw3Var = this.d;
            if (jw3Var != null) {
                jw3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            jw3 jw3Var2 = this.d;
            ow3 ow3Var = this.Q;
            if (ow3Var != null) {
                i3 = ((ghd) ow3Var).M0(this.y);
            } else {
                if (this.r <= 0) {
                    if (pl.Q1()) {
                        this.r = pl.M(150.0f);
                    } else {
                        this.r = kh7.d1().getInt("kbd_height", pl.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (pl.Q1()) {
                        i4 = pl.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = kh7.d1().getInt("kbd_height_land3", pl.M(200.0f));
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
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jw3Var2.getLayoutParams();
            layoutParams.height = i3;
            jw3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw3.onPreDraw():boolean");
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
            bua buaVar = this.f;
            if (buaVar != null) {
                this.x = i3;
                buaVar.requestLayout();
                nh9Var.a(2131231511, true);
                y();
            }
            r();
            ow3 ow3Var2 = this.Q;
            jw3 jw3Var3 = this.d;
            if (ow3Var2 != null) {
                jw3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            jw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                nh9Var.a(2131232767, true);
            } else {
                nh9Var.a(2131231519, true);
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
        bua buaVar2 = this.f;
        if (buaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            buaVar2.requestLayout();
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
                kh7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                kh7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            ow3 ow3Var = this.Q;
            if (ow3Var != null) {
                i4 = ((ghd) ow3Var).M0(this.y);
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
                bua buaVar = this.f;
                if (buaVar != null) {
                    this.x = layoutParams.height;
                    buaVar.requestLayout();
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
        iw3 iw3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (iw3Var.isFocused() && i > 0) {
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
        if (!iw3Var.isFocused() || i <= 0) {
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
        return this instanceof sb5;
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
        if (i == rt7.n4) {
            jw3 jw3Var = this.d;
            if (jw3Var != null) {
                jw3Var.Q.l1();
            }
            iw3 iw3Var = this.a;
            if (iw3Var != null) {
                int currentTextColor = iw3Var.getCurrentTextColor();
                iw3Var.setTextColor(-1);
                iw3Var.setTextColor(currentTextColor);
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
        jw3 jw3Var = this.d;
        if (jw3Var != null && jw3Var.d1 != nic.t0) {
            this.f.removeView(jw3Var);
            jw3Var = null;
            this.d = null;
        }
        if (jw3Var != null) {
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
        jw3 jw3Var2 = new jw3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = jw3Var2;
        jw3Var2.c = this.c0;
        jw3Var2.V0 = this.U;
        jw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (pl.Q1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new mw3(this));
        this.f.addView(this.d);
    }

    public bw3 getEditText() {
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
        ow3 ow3Var = this.Q;
        if (ow3Var != null) {
            return ((ghd) ow3Var).M0(this.y);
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
        jw3 jw3Var;
        if (!this.e && (jw3Var = this.d) != null && jw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            jw3 jw3Var2 = this.d;
            if (jw3Var2 != null) {
                jw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        ow3 ow3Var = this.Q;
        iw3 iw3Var = this.a;
        if (ow3Var != null) {
            ((w22) ((ghd) ow3Var).a).j(iw3Var);
        } else {
            pl.v1(iw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            jw3 jw3Var = this.d;
            if (jw3Var != null && jw3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new by0(this, measuredHeight, (byte) 1));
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
            jw3 jw3Var2 = this.d;
            if (jw3Var2 != null) {
                jw3Var2.r(false);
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
        jw3 jw3Var = this.d;
        if (jw3Var != null && jw3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        rt7.e().n(this, rt7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        jw3 jw3Var = this.d;
        if (jw3Var != null) {
            jw3Var.z();
        }
        bua buaVar = this.f;
        if (buaVar != null) {
            buaVar.r.remove(this);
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
                bua buaVar = this.f;
                if (buaVar != null) {
                    buaVar.requestLayout();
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
        jw3 jw3Var = this.d;
        if (jw3Var != null) {
            jw3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        iw3 iw3Var = this.a;
        iw3Var.setEnabled(z);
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
            if (ag6.a0) {
                i2 = pl.M(40.0f);
            } else {
                i2 = 0;
            }
            if (ag6.a0) {
                M = 0;
            } else {
                M = pl.M(40.0f);
            }
            iw3Var.setPadding(i2, 0, M, M2);
            return;
        }
        iw3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(ow3 ow3Var) {
        this.Q = ow3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(bua buaVar) {
        bua buaVar2 = this.f;
        if (buaVar2 != null) {
            buaVar2.r.remove(this);
        }
        this.f = buaVar;
        buaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        iw3 iw3Var = this.a;
        int inputType = iw3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (iw3Var.getInputType() != i) {
            iw3Var.setInputType(i);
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
            iw3 iw3Var = this.a;
            iw3Var.requestFocus();
            ow3 ow3Var = this.Q;
            if (ow3Var != null) {
                ((w22) ((ghd) ow3Var).a).v(iw3Var);
            } else {
                pl.G3(iw3Var);
            }
            if (!pl.D && !this.w && !pl.E && !pl.Q1()) {
                this.N = true;
                x();
                hw3 hw3Var = this.P;
                pl.r(hw3Var);
                pl.f3(hw3Var, 100L);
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
        iw3 iw3Var = this.a;
        iw3Var.requestFocus();
        ow3 ow3Var = this.Q;
        if (ow3Var != null) {
            ((w22) ((ghd) ow3Var).a).v(iw3Var);
        } else {
            pl.G3(iw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        ow3 ow3Var2 = this.Q;
        hw3 hw3Var = this.P;
        if (ow3Var2 != null) {
            if (iw3Var.isFocused() && ((w22) ((ghd) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!pl.D && !z) {
                this.N = true;
                bf3 bf3Var = this.W;
                pl.r(bf3Var);
                pl.f3(bf3Var, 1500L);
                if (!pl.E && !pl.Q1()) {
                    pl.r(hw3Var);
                    pl.f3(hw3Var, 100L);
                }
            }
        } else if (!pl.D && !this.w && !pl.E && !pl.Q1()) {
            this.N = true;
            pl.r(hw3Var);
            pl.f3(hw3Var, 100L);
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

    public void setDelegate(nw3 nw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, jw3 jw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public pw3(Context context, hz0 hz0Var, ua2 ua2Var) {
        this(context, hz0Var, ua2Var, 0, false, null);
    }
}
