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
public class g14 extends FrameLayout implements f38, h6b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final h8c P;
    public boolean Q;
    public boolean R;
    public final z04 S;
    public f14 T;
    public y04 U;
    public ViewTreeObserver V;
    public int W;
    public final a14 a;
    public boolean a0;
    public final d71 b;
    public float b0;
    public final ps9 c;
    public final kg3 c0;
    public b14 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public i6b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public g14(Context context, i6b i6bVar, e eVar, int i, boolean z, h8c h8cVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.I = true;
        this.S = new z04(this, (byte) 0);
        this.c0 = new kg3(this, (byte) 24);
        this.f0 = 2;
        this.M = z;
        this.P = h8cVar;
        this.O = i;
        this.h = eVar;
        this.f = i6bVar;
        i6bVar.r.add(this);
        a14 a14Var = new a14(this, context, h8cVar, i);
        this.a = a14Var;
        a14Var.setImeOptions(268435456);
        a14Var.setInputType(a14Var.getInputType() | 16384);
        a14Var.setFocusable(a14Var.isEnabled());
        a14Var.setCursorSize(cn.M(20.0f));
        a14Var.setCursorWidth(1.5f);
        int i4 = l8c.A6;
        n9c.l(a14Var, 30, i4, h8cVar);
        if (i == 0) {
            a14Var.setTextSize(1, 18.0f);
            a14Var.setMaxLines(4);
            if (xo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            a14Var.setGravity(i2 | 16);
            a14Var.setBackground(null);
            n9c.F(a14Var, l8c.e6, l8c.f6, l8c.j7, h8cVar);
            n9c.D(a14Var, l8c.B6, h8cVar);
            n9c.X(a14Var, i4, h8cVar);
            n9c.l(a14Var, 36, l8c.gg, h8cVar);
            if (xo6.a0) {
                i3 = cn.M(40.0f);
            } else {
                i3 = 0;
            }
            if (xo6.a0) {
                M = 0;
            } else {
                M = cn.M(40.0f);
            }
            a14Var.setPadding(i3, 0, M, cn.M(11.0f));
            boolean z2 = xo6.a0;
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
            addView(a14Var, mgf.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                a14Var.setTextSize(1, 18.0f);
                a14Var.setMaxLines(4);
                a14Var.setGravity(19);
                n9c.D(a14Var, l8c.n5, h8cVar);
                n9c.X(a14Var, l8c.d5, h8cVar);
                a14Var.setBackground(null);
                a14Var.setPadding(0, cn.M(11.0f), 0, cn.M(12.0f));
                addView(a14Var, mgf.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                a14Var.setTextSize(1, 18.0f);
                a14Var.setMaxLines(4);
                a14Var.setGravity(19);
                n9c.D(a14Var, l8c.n5, h8cVar);
                n9c.X(a14Var, l8c.d5, h8cVar);
                a14Var.setBackground(null);
                a14Var.setPadding(0, cn.M(11.0f), 0, cn.M(12.0f));
                addView(a14Var, mgf.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            a14Var.setTextSize(1, 16.0f);
            a14Var.setMaxLines(8);
            a14Var.setGravity(19);
            a14Var.setAllowTextEntitiesIntersection(true);
            a14Var.setHintTextColor(-1929379841);
            a14Var.setTextColor(-1);
            a14Var.setCursorColor(-1);
            a14Var.setBackground(null);
            a14Var.setClipToPadding(false);
            a14Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
            a14Var.setHandlesColor(-1);
            a14Var.setHighlightColor(822083583);
            a14Var.setLinkTextColor(-12147733);
            a14Var.H = -1;
            a14Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(a14Var, mgf.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        d71 d71Var = new d71(this, context);
        this.b = d71Var;
        d71Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ps9 ps9Var = new ps9(context);
        this.c = ps9Var;
        d71Var.setImageDrawable(ps9Var);
        if (i == 0) {
            n9c.x(this, ps9Var, l8c.Ie, h8cVar, PorterDuff.Mode.MULTIPLY);
            ps9Var.a(2131232775, false);
            addView(d71Var, mgf.d(48, 48.0f, (xo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                n9c.x(this, ps9Var, l8c.Ie, h8cVar, PorterDuff.Mode.MULTIPLY);
                ps9Var.a(2131231522, false);
                addView(d71Var, mgf.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                n9c.x(this, ps9Var, l8c.Z6, h8cVar, PorterDuff.Mode.MULTIPLY);
                ps9Var.a(2131231522, false);
                addView(d71Var, mgf.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                n9c.x(this, ps9Var, l8c.Ie, h8cVar, PorterDuff.Mode.MULTIPLY);
                ps9Var.a(2131231522, false);
                addView(d71Var, mgf.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            ps9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            ps9Var.a(2131231522, false);
            addView(d71Var, mgf.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i5, h8cVar), 1, -1);
        j9c M2 = n9c.M(i5);
        d71Var.setBackground(d0);
        n9c.j(d71Var, d0, null, M2, h8cVar);
        d71Var.setOnClickListener(new b0(this, i6bVar, h8cVar, (byte) 28));
        d71Var.setContentDescription(xo6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        ps9 ps9Var = this.c;
        if (i == 1) {
            b14 b14Var = this.d;
            if (b14Var != null) {
                b14Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.b0 = 1.0f;
            b14 b14Var2 = this.d;
            f14 f14Var = this.T;
            if (f14Var != null) {
                i3 = ((fxd) f14Var).p(this.y);
            } else {
                if (this.r <= 0) {
                    if (cn.S1()) {
                        this.r = cn.M(150.0f);
                    } else {
                        this.r = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (cn.S1()) {
                        i4 = cn.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = cn.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.N) {
                    i2 = cn.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(cn.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b14Var2.getLayoutParams();
            layoutParams.height = i3;
            b14Var2.setLayoutParams(layoutParams);
            if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.W = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.y04.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.U = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.V = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.U);
            } else if (this.T != null || (!cn.E && !cn.S1())) {
                d();
                l();
            }
            i6b i6bVar = this.f;
            if (i6bVar != null) {
                this.x = i3;
                i6bVar.requestLayout();
                ps9Var.a(2131231514, true);
                y();
            }
            r();
            f14 f14Var2 = this.T;
            b14 b14Var3 = this.d;
            if (f14Var2 != null) {
                b14Var3.setAlpha(1.0f);
                this.b0 = 1.0f;
                return;
            }
            b14Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.O == 0) {
                ps9Var.a(2131232775, true);
            } else {
                ps9Var.a(2131231522, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.T == null && (cn.D || cn.E)) {
                this.d.setVisibility(8);
                this.b0 = 0.0f;
            }
        }
        i6b i6bVar2 = this.f;
        if (i6bVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.b0 = 0.0f;
            }
            i6bVar2.requestLayout();
            y();
        }
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.T == null && i > cn.M(50.0f) && ((this.w || (i6 = this.O) == 2 || i6 == 3) && !cn.E && !cn.S1())) {
            if (z) {
                this.s = i;
                pq7.e1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                pq7.e1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            f14 f14Var = this.T;
            if (f14Var != null) {
                i4 = ((fxd) f14Var).p(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.N) {
                    i3 = cn.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(cn.M(200.0f) + i4, cn.q.y);
                }
            }
            if (this.T != null) {
                i5 = -1;
            } else {
                i5 = cn.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                i6b i6bVar = this.f;
                if (i6bVar != null) {
                    this.x = layoutParams.height;
                    i6bVar.requestLayout();
                    y();
                    if (this.e0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.e0 = this.y;
        if (this.T != null) {
            y();
            return;
        }
        int i7 = this.K;
        boolean z4 = true;
        a14 a14Var = this.a;
        if (i7 == i && this.L == z) {
            if (b()) {
                if (a14Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.K = i;
        this.L = z;
        boolean z5 = this.w;
        if (!a14Var.isFocused() || i <= 0) {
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
        if (this.w && this.Q) {
            this.Q = false;
            cn.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        if (i != 2 && i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public boolean b() {
        return this instanceof dk5;
    }

    public final void d() {
        if (this.U != null) {
            ViewTreeObserver viewTreeObserver = this.V;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.V.removeOnPreDrawListener(this.U);
            }
            this.U = null;
            this.V = null;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            b14 b14Var = this.d;
            if (b14Var != null) {
                b14Var.T.n1();
            }
            a14 a14Var = this.a;
            if (a14Var != null) {
                int currentTextColor = a14Var.getCurrentTextColor();
                a14Var.setTextColor(-1);
                a14Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T != null && this.Q) {
            this.Q = false;
            cn.r(this.c0);
            cn.r(this.S);
        }
    }

    public void g() {
        boolean z;
        b14 b14Var = this.d;
        if (b14Var != null && b14Var.g1 != hwc.w0) {
            this.f.removeView(b14Var);
            b14Var = null;
            this.d = null;
        }
        if (b14Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        if (i != 2 && i != 3 && i != 5) {
            z = true;
        } else {
            z = false;
        }
        b14 b14Var2 = new b14(this, this.h, this.M, context, b, z, this.P, this.d0);
        this.d = b14Var2;
        b14Var2.c = this.f0;
        b14Var2.Y0 = this.a0;
        b14Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (cn.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new d14(this));
        this.f.addView(this.d);
    }

    public t04 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.b0;
    }

    public p94 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        f14 f14Var = this.T;
        if (f14Var != null) {
            return ((fxd) f14Var).p(this.y);
        }
        Point point = cn.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.N) {
            i2 = cn.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(cn.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return rn.f();
    }

    public final void k() {
        b14 b14Var;
        if (!this.e && (b14Var = this.d) != null && b14Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            b14 b14Var2 = this.d;
            if (b14Var2 != null) {
                b14Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        f14 f14Var = this.T;
        a14 a14Var = this.a;
        if (f14Var != null) {
            ((a52) ((fxd) f14Var).b).j(a14Var);
        } else {
            cn.x1(a14Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            b14 b14Var = this.d;
            if (b14Var != null && b14Var.getVisibility() == 0 && !this.Q) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new yz0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new zi2(this, (byte) 19));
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
            b14 b14Var2 = this.d;
            if (b14Var2 != null) {
                b14Var2.r(false);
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
        b14 b14Var = this.d;
        if (b14Var != null && b14Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        j38.e().n(this, j38.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        b14 b14Var = this.d;
        if (b14Var != null) {
            b14Var.A();
        }
        i6b i6bVar = this.f;
        if (i6bVar != null) {
            i6bVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        if (this.T != null) {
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
                i6b i6bVar = this.f;
                if (i6bVar != null) {
                    i6bVar.requestLayout();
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
        this.f0 = i;
        b14 b14Var = this.d;
        if (b14Var != null) {
            b14Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        a14 a14Var = this.a;
        a14Var.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b.setVisibility(i);
        if (this.O == 0) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        int M2 = cn.M(f);
        if (z) {
            if (xo6.a0) {
                i2 = cn.M(40.0f);
            } else {
                i2 = 0;
            }
            if (xo6.a0) {
                M = 0;
            } else {
                M = cn.M(40.0f);
            }
            a14Var.setPadding(i2, 0, M, M2);
            return;
        }
        a14Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(f14 f14Var) {
        this.T = f14Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(i6b i6bVar) {
        i6b i6bVar2 = this.f;
        if (i6bVar2 != null) {
            i6bVar2.r.remove(this);
        }
        this.f = i6bVar;
        i6bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        a14 a14Var = this.a;
        int inputType = a14Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (a14Var.getInputType() != i) {
            a14Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.I = true;
        l();
    }

    public final void v() {
        this.I = false;
        if (this.J) {
            this.J = false;
            a14 a14Var = this.a;
            a14Var.requestFocus();
            f14 f14Var = this.T;
            if (f14Var != null) {
                ((a52) ((fxd) f14Var).b).v(a14Var);
            } else {
                cn.I3(a14Var);
            }
            if (!cn.D && !this.w && !cn.E && !cn.S1()) {
                this.Q = true;
                x();
                z04 z04Var = this.S;
                cn.r(z04Var);
                cn.h3(z04Var, 100L);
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
        if (!cn.D && !this.I) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        a14 a14Var = this.a;
        a14Var.requestFocus();
        f14 f14Var = this.T;
        if (f14Var != null) {
            ((a52) ((fxd) f14Var).b).v(a14Var);
        } else {
            cn.I3(a14Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        f14 f14Var2 = this.T;
        z04 z04Var = this.S;
        if (f14Var2 != null) {
            if (a14Var.isFocused() && ((a52) ((fxd) this.T).b).J) {
                z = true;
            }
            this.w = z;
            if (!cn.D && !z) {
                this.Q = true;
                kg3 kg3Var = this.c0;
                cn.r(kg3Var);
                cn.h3(kg3Var, 1500L);
                if (!cn.E && !cn.S1()) {
                    cn.r(z04Var);
                    cn.h3(z04Var, 100L);
                }
            }
        } else if (!cn.D && !this.w && !cn.E && !cn.S1()) {
            this.Q = true;
            cn.r(z04Var);
            cn.h3(z04Var, 100L);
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

    public void setDelegate(e14 e14Var) {
    }

    public void h(Canvas canvas, b14 b14Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public g14(Context context, f11 f11Var, jd2 jd2Var) {
        this(context, f11Var, jd2Var, 0, false, null);
    }
}
