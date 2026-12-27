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
public class b14 extends FrameLayout implements a38, a6b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final krd P;
    public boolean Q;
    public boolean R;
    public final u04 S;
    public a14 T;
    public t04 U;
    public ViewTreeObserver V;
    public int W;
    public final v04 a;
    public boolean a0;
    public final x61 b;
    public float b0;
    public final js9 c;
    public final bg3 c0;
    public w04 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public b6b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public b14(Context context, b6b b6bVar, e eVar, int i, boolean z, krd krdVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.I = true;
        this.S = new u04(this, (byte) 0);
        this.c0 = new bg3(this, (byte) 23);
        this.f0 = 2;
        this.M = z;
        this.P = krdVar;
        this.O = i;
        this.h = eVar;
        this.f = b6bVar;
        b6bVar.r.add(this);
        v04 v04Var = new v04(this, context, krdVar, i);
        this.a = v04Var;
        v04Var.setImeOptions(268435456);
        v04Var.setInputType(v04Var.getInputType() | 16384);
        v04Var.setFocusable(v04Var.isEnabled());
        v04Var.setCursorSize(an.M(20.0f));
        v04Var.setCursorWidth(1.5f);
        int i4 = ord.A6;
        qsd.l(v04Var, 30, i4, krdVar);
        if (i == 0) {
            v04Var.setTextSize(1, 18.0f);
            v04Var.setMaxLines(4);
            if (qo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            v04Var.setGravity(i2 | 16);
            v04Var.setBackground(null);
            qsd.F(v04Var, ord.e6, ord.f6, ord.j7, krdVar);
            qsd.D(v04Var, ord.B6, krdVar);
            qsd.X(v04Var, i4, krdVar);
            qsd.l(v04Var, 36, ord.gg, krdVar);
            if (qo6.a0) {
                i3 = an.M(40.0f);
            } else {
                i3 = 0;
            }
            if (qo6.a0) {
                M = 0;
            } else {
                M = an.M(40.0f);
            }
            v04Var.setPadding(i3, 0, M, an.M(11.0f));
            boolean z2 = qo6.a0;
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
            addView(v04Var, tzg.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                v04Var.setTextSize(1, 18.0f);
                v04Var.setMaxLines(4);
                v04Var.setGravity(19);
                qsd.D(v04Var, ord.n5, krdVar);
                qsd.X(v04Var, ord.d5, krdVar);
                v04Var.setBackground(null);
                v04Var.setPadding(0, an.M(11.0f), 0, an.M(12.0f));
                addView(v04Var, tzg.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                v04Var.setTextSize(1, 18.0f);
                v04Var.setMaxLines(4);
                v04Var.setGravity(19);
                qsd.D(v04Var, ord.n5, krdVar);
                qsd.X(v04Var, ord.d5, krdVar);
                v04Var.setBackground(null);
                v04Var.setPadding(0, an.M(11.0f), 0, an.M(12.0f));
                addView(v04Var, tzg.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            v04Var.setTextSize(1, 16.0f);
            v04Var.setMaxLines(8);
            v04Var.setGravity(19);
            v04Var.setAllowTextEntitiesIntersection(true);
            v04Var.setHintTextColor(-1929379841);
            v04Var.setTextColor(-1);
            v04Var.setCursorColor(-1);
            v04Var.setBackground(null);
            v04Var.setClipToPadding(false);
            v04Var.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
            v04Var.setHandlesColor(-1);
            v04Var.setHighlightColor(822083583);
            v04Var.setLinkTextColor(-12147733);
            v04Var.H = -1;
            v04Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(v04Var, tzg.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        x61 x61Var = new x61(this, context);
        this.b = x61Var;
        x61Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        js9 js9Var = new js9(context);
        this.c = js9Var;
        x61Var.setImageDrawable(js9Var);
        if (i == 0) {
            qsd.x(this, js9Var, ord.Ie, krdVar, PorterDuff.Mode.MULTIPLY);
            js9Var.a(2131232775, false);
            addView(x61Var, tzg.d(48, 48.0f, (qo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                qsd.x(this, js9Var, ord.Ie, krdVar, PorterDuff.Mode.MULTIPLY);
                js9Var.a(2131231522, false);
                addView(x61Var, tzg.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                qsd.x(this, js9Var, ord.Z6, krdVar, PorterDuff.Mode.MULTIPLY);
                js9Var.a(2131231522, false);
                addView(x61Var, tzg.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                qsd.x(this, js9Var, ord.Ie, krdVar, PorterDuff.Mode.MULTIPLY);
                js9Var.a(2131231522, false);
                addView(x61Var, tzg.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            js9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            js9Var.a(2131231522, false);
            addView(x61Var, tzg.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i5, krdVar), 1, -1);
        msd M2 = qsd.M(i5);
        x61Var.setBackground(d0);
        qsd.j(x61Var, d0, null, M2, krdVar);
        x61Var.setOnClickListener(new b0(this, b6bVar, krdVar, (byte) 28));
        x61Var.setContentDescription(qo6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        js9 js9Var = this.c;
        if (i == 1) {
            w04 w04Var = this.d;
            if (w04Var != null) {
                w04Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.b0 = 1.0f;
            w04 w04Var2 = this.d;
            a14 a14Var = this.T;
            if (a14Var != null) {
                i3 = ((mgf) a14Var).H0(this.y);
            } else {
                if (this.r <= 0) {
                    if (an.S1()) {
                        this.r = an.M(150.0f);
                    } else {
                        this.r = kq7.f1().getInt("kbd_height", an.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (an.S1()) {
                        i4 = an.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = an.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.N) {
                    i2 = an.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(an.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w04Var2.getLayoutParams();
            layoutParams.height = i3;
            w04Var2.setLayoutParams(layoutParams);
            if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.W = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.t04.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.U = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.V = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.U);
            } else if (this.T != null || (!an.E && !an.S1())) {
                d();
                l();
            }
            b6b b6bVar = this.f;
            if (b6bVar != null) {
                this.x = i3;
                b6bVar.requestLayout();
                js9Var.a(2131231514, true);
                y();
            }
            r();
            a14 a14Var2 = this.T;
            w04 w04Var3 = this.d;
            if (a14Var2 != null) {
                w04Var3.setAlpha(1.0f);
                this.b0 = 1.0f;
                return;
            }
            w04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.O == 0) {
                js9Var.a(2131232775, true);
            } else {
                js9Var.a(2131231522, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.T == null && (an.D || an.E)) {
                this.d.setVisibility(8);
                this.b0 = 0.0f;
            }
        }
        b6b b6bVar2 = this.f;
        if (b6bVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.b0 = 0.0f;
            }
            b6bVar2.requestLayout();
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
        if (this.T == null && i > an.M(50.0f) && ((this.w || (i6 = this.O) == 2 || i6 == 3) && !an.E && !an.S1())) {
            if (z) {
                this.s = i;
                kq7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                kq7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            a14 a14Var = this.T;
            if (a14Var != null) {
                i4 = ((mgf) a14Var).H0(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.N) {
                    i3 = an.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(an.M(200.0f) + i4, an.q.y);
                }
            }
            if (this.T != null) {
                i5 = -1;
            } else {
                i5 = an.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                b6b b6bVar = this.f;
                if (b6bVar != null) {
                    this.x = layoutParams.height;
                    b6bVar.requestLayout();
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
        v04 v04Var = this.a;
        if (i7 == i && this.L == z) {
            if (b()) {
                if (v04Var.isFocused() && i > 0) {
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
        if (!v04Var.isFocused() || i <= 0) {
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
            an.r(this.S);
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
        return this instanceof uj5;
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
        if (i == e38.r4) {
            w04 w04Var = this.d;
            if (w04Var != null) {
                w04Var.T.n1();
            }
            v04 v04Var = this.a;
            if (v04Var != null) {
                int currentTextColor = v04Var.getCurrentTextColor();
                v04Var.setTextColor(-1);
                v04Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T != null && this.Q) {
            this.Q = false;
            an.r(this.c0);
            an.r(this.S);
        }
    }

    public void g() {
        boolean z;
        w04 w04Var = this.d;
        if (w04Var != null && w04Var.g1 != mfe.w0) {
            this.f.removeView(w04Var);
            w04Var = null;
            this.d = null;
        }
        if (w04Var != null) {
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
        w04 w04Var2 = new w04(this, this.h, this.M, context, b, z, this.P, this.d0);
        this.d = w04Var2;
        w04Var2.c = this.f0;
        w04Var2.Y0 = this.a0;
        w04Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (an.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new y04(this));
        this.f.addView(this.d);
    }

    public o04 getEditText() {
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

    public j94 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        a14 a14Var = this.T;
        if (a14Var != null) {
            return ((mgf) a14Var).H0(this.y);
        }
        Point point = an.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.N) {
            i2 = an.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(an.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return pn.f();
    }

    public final void k() {
        w04 w04Var;
        if (!this.e && (w04Var = this.d) != null && w04Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            w04 w04Var2 = this.d;
            if (w04Var2 != null) {
                w04Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        a14 a14Var = this.T;
        v04 v04Var = this.a;
        if (a14Var != null) {
            ((t42) ((mgf) a14Var).b).j(v04Var);
        } else {
            an.x1(v04Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            w04 w04Var = this.d;
            if (w04Var != null && w04Var.getVisibility() == 0 && !this.Q) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new tz0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new qi2(this, (byte) 19));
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
            w04 w04Var2 = this.d;
            if (w04Var2 != null) {
                w04Var2.r(false);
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
        w04 w04Var = this.d;
        if (w04Var != null && w04Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        e38.e().n(this, e38.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        w04 w04Var = this.d;
        if (w04Var != null) {
            w04Var.z();
        }
        b6b b6bVar = this.f;
        if (b6bVar != null) {
            b6bVar.r.remove(this);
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
                b6b b6bVar = this.f;
                if (b6bVar != null) {
                    b6bVar.requestLayout();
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
        w04 w04Var = this.d;
        if (w04Var != null) {
            w04Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        v04 v04Var = this.a;
        v04Var.setEnabled(z);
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
        int M2 = an.M(f);
        if (z) {
            if (qo6.a0) {
                i2 = an.M(40.0f);
            } else {
                i2 = 0;
            }
            if (qo6.a0) {
                M = 0;
            } else {
                M = an.M(40.0f);
            }
            v04Var.setPadding(i2, 0, M, M2);
            return;
        }
        v04Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(a14 a14Var) {
        this.T = a14Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(b6b b6bVar) {
        b6b b6bVar2 = this.f;
        if (b6bVar2 != null) {
            b6bVar2.r.remove(this);
        }
        this.f = b6bVar;
        b6bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        v04 v04Var = this.a;
        int inputType = v04Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (v04Var.getInputType() != i) {
            v04Var.setInputType(i);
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
            v04 v04Var = this.a;
            v04Var.requestFocus();
            a14 a14Var = this.T;
            if (a14Var != null) {
                ((t42) ((mgf) a14Var).b).v(v04Var);
            } else {
                an.J3(v04Var);
            }
            if (!an.D && !this.w && !an.E && !an.S1()) {
                this.Q = true;
                x();
                u04 u04Var = this.S;
                an.r(u04Var);
                an.i3(u04Var, 100L);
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
        if (!an.D && !this.I) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        v04 v04Var = this.a;
        v04Var.requestFocus();
        a14 a14Var = this.T;
        if (a14Var != null) {
            ((t42) ((mgf) a14Var).b).v(v04Var);
        } else {
            an.J3(v04Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        a14 a14Var2 = this.T;
        u04 u04Var = this.S;
        if (a14Var2 != null) {
            if (v04Var.isFocused() && ((t42) ((mgf) this.T).b).J) {
                z = true;
            }
            this.w = z;
            if (!an.D && !z) {
                this.Q = true;
                bg3 bg3Var = this.c0;
                an.r(bg3Var);
                an.i3(bg3Var, 1500L);
                if (!an.E && !an.S1()) {
                    an.r(u04Var);
                    an.i3(u04Var, 100L);
                }
            }
        } else if (!an.D && !this.w && !an.E && !an.S1()) {
            this.Q = true;
            an.r(u04Var);
            an.i3(u04Var, 100L);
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

    public void setDelegate(z04 z04Var) {
    }

    public void h(Canvas canvas, w04 w04Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public b14(Context context, z01 z01Var, cd2 cd2Var) {
        this(context, z01Var, cd2Var, 0, false, null);
    }
}
