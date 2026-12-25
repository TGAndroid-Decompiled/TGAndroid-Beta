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
public class e14 extends FrameLayout implements r28, i5b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final z6c P;
    public boolean Q;
    public boolean R;
    public final x04 S;
    public d14 T;
    public w04 U;
    public ViewTreeObserver V;
    public int W;
    public final y04 a;
    public boolean a0;
    public final b71 b;
    public float b0;
    public final pr9 c;
    public final hg3 c0;
    public z04 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public j5b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public e14(Context context, j5b j5bVar, e eVar, int i, boolean z, z6c z6cVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.I = true;
        this.S = new x04(this, (byte) 0);
        this.c0 = new hg3(this, (byte) 25);
        this.f0 = 2;
        this.M = z;
        this.P = z6cVar;
        this.O = i;
        this.h = eVar;
        this.f = j5bVar;
        j5bVar.r.add(this);
        y04 y04Var = new y04(this, context, z6cVar, i);
        this.a = y04Var;
        y04Var.setImeOptions(268435456);
        y04Var.setInputType(y04Var.getInputType() | 16384);
        y04Var.setFocusable(y04Var.isEnabled());
        y04Var.setCursorSize(cn.M(20.0f));
        y04Var.setCursorWidth(1.5f);
        int i4 = d7c.A6;
        f8c.l(y04Var, 30, i4, z6cVar);
        if (i == 0) {
            y04Var.setTextSize(1, 18.0f);
            y04Var.setMaxLines(4);
            if (uo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            y04Var.setGravity(i2 | 16);
            y04Var.setBackground(null);
            f8c.F(y04Var, d7c.e6, d7c.f6, d7c.j7, z6cVar);
            f8c.D(y04Var, d7c.B6, z6cVar);
            f8c.X(y04Var, i4, z6cVar);
            f8c.l(y04Var, 36, d7c.gg, z6cVar);
            if (uo6.a0) {
                i3 = cn.M(40.0f);
            } else {
                i3 = 0;
            }
            if (uo6.a0) {
                M = 0;
            } else {
                M = cn.M(40.0f);
            }
            y04Var.setPadding(i3, 0, M, cn.M(11.0f));
            boolean z2 = uo6.a0;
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
            addView(y04Var, eff.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                y04Var.setTextSize(1, 18.0f);
                y04Var.setMaxLines(4);
                y04Var.setGravity(19);
                f8c.D(y04Var, d7c.n5, z6cVar);
                f8c.X(y04Var, d7c.d5, z6cVar);
                y04Var.setBackground(null);
                y04Var.setPadding(0, cn.M(11.0f), 0, cn.M(12.0f));
                addView(y04Var, eff.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                y04Var.setTextSize(1, 18.0f);
                y04Var.setMaxLines(4);
                y04Var.setGravity(19);
                f8c.D(y04Var, d7c.n5, z6cVar);
                f8c.X(y04Var, d7c.d5, z6cVar);
                y04Var.setBackground(null);
                y04Var.setPadding(0, cn.M(11.0f), 0, cn.M(12.0f));
                addView(y04Var, eff.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            y04Var.setTextSize(1, 16.0f);
            y04Var.setMaxLines(8);
            y04Var.setGravity(19);
            y04Var.setAllowTextEntitiesIntersection(true);
            y04Var.setHintTextColor(-1929379841);
            y04Var.setTextColor(-1);
            y04Var.setCursorColor(-1);
            y04Var.setBackground(null);
            y04Var.setClipToPadding(false);
            y04Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
            y04Var.setHandlesColor(-1);
            y04Var.setHighlightColor(822083583);
            y04Var.setLinkTextColor(-12147733);
            y04Var.H = -1;
            y04Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(y04Var, eff.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        b71 b71Var = new b71(this, context);
        this.b = b71Var;
        b71Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        pr9 pr9Var = new pr9(context);
        this.c = pr9Var;
        b71Var.setImageDrawable(pr9Var);
        if (i == 0) {
            f8c.x(this, pr9Var, d7c.Ie, z6cVar, PorterDuff.Mode.MULTIPLY);
            pr9Var.a(2131232775, false);
            addView(b71Var, eff.d(48, 48.0f, (uo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                f8c.x(this, pr9Var, d7c.Ie, z6cVar, PorterDuff.Mode.MULTIPLY);
                pr9Var.a(2131231522, false);
                addView(b71Var, eff.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                f8c.x(this, pr9Var, d7c.Z6, z6cVar, PorterDuff.Mode.MULTIPLY);
                pr9Var.a(2131231522, false);
                addView(b71Var, eff.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f8c.x(this, pr9Var, d7c.Ie, z6cVar, PorterDuff.Mode.MULTIPLY);
                pr9Var.a(2131231522, false);
                addView(b71Var, eff.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            pr9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            pr9Var.a(2131231522, false);
            addView(b71Var, eff.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i5, z6cVar), 1, -1);
        b8c M2 = f8c.M(i5);
        b71Var.setBackground(d0);
        f8c.j(b71Var, d0, null, M2, z6cVar);
        b71Var.setOnClickListener(new b0(this, j5bVar, z6cVar, (byte) 28));
        b71Var.setContentDescription(uo6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        pr9 pr9Var = this.c;
        if (i == 1) {
            z04 z04Var = this.d;
            if (z04Var != null) {
                z04Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.b0 = 1.0f;
            z04 z04Var2 = this.d;
            d14 d14Var = this.T;
            if (d14Var != null) {
                i3 = ((wvd) d14Var).p(this.y);
            } else {
                if (this.r <= 0) {
                    if (cn.S1()) {
                        this.r = cn.M(150.0f);
                    } else {
                        this.r = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (cn.S1()) {
                        i4 = cn.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = cq7.f1().getInt("kbd_height_land3", cn.M(200.0f));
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
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) z04Var2.getLayoutParams();
            layoutParams.height = i3;
            z04Var2.setLayoutParams(layoutParams);
            if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.W = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.w04.onPreDraw():boolean");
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
            j5b j5bVar = this.f;
            if (j5bVar != null) {
                this.x = i3;
                j5bVar.requestLayout();
                pr9Var.a(2131231514, true);
                y();
            }
            r();
            d14 d14Var2 = this.T;
            z04 z04Var3 = this.d;
            if (d14Var2 != null) {
                z04Var3.setAlpha(1.0f);
                this.b0 = 1.0f;
                return;
            }
            z04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.O == 0) {
                pr9Var.a(2131232775, true);
            } else {
                pr9Var.a(2131231522, true);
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
        j5b j5bVar2 = this.f;
        if (j5bVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.b0 = 0.0f;
            }
            j5bVar2.requestLayout();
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
                cq7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                cq7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            d14 d14Var = this.T;
            if (d14Var != null) {
                i4 = ((wvd) d14Var).p(this.y);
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
                j5b j5bVar = this.f;
                if (j5bVar != null) {
                    this.x = layoutParams.height;
                    j5bVar.requestLayout();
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
        y04 y04Var = this.a;
        if (i7 == i && this.L == z) {
            if (b()) {
                if (y04Var.isFocused() && i > 0) {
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
        if (!y04Var.isFocused() || i <= 0) {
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
        return this instanceof zj5;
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
        if (i == v28.r4) {
            z04 z04Var = this.d;
            if (z04Var != null) {
                z04Var.T.n1();
            }
            y04 y04Var = this.a;
            if (y04Var != null) {
                int currentTextColor = y04Var.getCurrentTextColor();
                y04Var.setTextColor(-1);
                y04Var.setTextColor(currentTextColor);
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
        z04 z04Var = this.d;
        if (z04Var != null && z04Var.g1 != yuc.w0) {
            this.f.removeView(z04Var);
            z04Var = null;
            this.d = null;
        }
        if (z04Var != null) {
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
        z04 z04Var2 = new z04(this, this.h, this.M, context, b, z, this.P, this.d0);
        this.d = z04Var2;
        z04Var2.c = this.f0;
        z04Var2.Y0 = this.a0;
        z04Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (cn.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new b14(this));
        this.f.addView(this.d);
    }

    public r04 getEditText() {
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

    public n94 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        d14 d14Var = this.T;
        if (d14Var != null) {
            return ((wvd) d14Var).p(this.y);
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
        z04 z04Var;
        if (!this.e && (z04Var = this.d) != null && z04Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            z04 z04Var2 = this.d;
            if (z04Var2 != null) {
                z04Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        d14 d14Var = this.T;
        y04 y04Var = this.a;
        if (d14Var != null) {
            ((y42) ((wvd) d14Var).b).j(y04Var);
        } else {
            cn.x1(y04Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            z04 z04Var = this.d;
            if (z04Var != null && z04Var.getVisibility() == 0 && !this.Q) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new xz0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new xi2(this, (byte) 19));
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
            z04 z04Var2 = this.d;
            if (z04Var2 != null) {
                z04Var2.r(false);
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
        z04 z04Var = this.d;
        if (z04Var != null && z04Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        v28.e().n(this, v28.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        z04 z04Var = this.d;
        if (z04Var != null) {
            z04Var.A();
        }
        j5b j5bVar = this.f;
        if (j5bVar != null) {
            j5bVar.r.remove(this);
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
                j5b j5bVar = this.f;
                if (j5bVar != null) {
                    j5bVar.requestLayout();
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
        z04 z04Var = this.d;
        if (z04Var != null) {
            z04Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        y04 y04Var = this.a;
        y04Var.setEnabled(z);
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
            if (uo6.a0) {
                i2 = cn.M(40.0f);
            } else {
                i2 = 0;
            }
            if (uo6.a0) {
                M = 0;
            } else {
                M = cn.M(40.0f);
            }
            y04Var.setPadding(i2, 0, M, M2);
            return;
        }
        y04Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(d14 d14Var) {
        this.T = d14Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(j5b j5bVar) {
        j5b j5bVar2 = this.f;
        if (j5bVar2 != null) {
            j5bVar2.r.remove(this);
        }
        this.f = j5bVar;
        j5bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        y04 y04Var = this.a;
        int inputType = y04Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (y04Var.getInputType() != i) {
            y04Var.setInputType(i);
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
            y04 y04Var = this.a;
            y04Var.requestFocus();
            d14 d14Var = this.T;
            if (d14Var != null) {
                ((y42) ((wvd) d14Var).b).v(y04Var);
            } else {
                cn.I3(y04Var);
            }
            if (!cn.D && !this.w && !cn.E && !cn.S1()) {
                this.Q = true;
                x();
                x04 x04Var = this.S;
                cn.r(x04Var);
                cn.h3(x04Var, 100L);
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
        y04 y04Var = this.a;
        y04Var.requestFocus();
        d14 d14Var = this.T;
        if (d14Var != null) {
            ((y42) ((wvd) d14Var).b).v(y04Var);
        } else {
            cn.I3(y04Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        d14 d14Var2 = this.T;
        x04 x04Var = this.S;
        if (d14Var2 != null) {
            if (y04Var.isFocused() && ((y42) ((wvd) this.T).b).J) {
                z = true;
            }
            this.w = z;
            if (!cn.D && !z) {
                this.Q = true;
                hg3 hg3Var = this.c0;
                cn.r(hg3Var);
                cn.h3(hg3Var, 1500L);
                if (!cn.E && !cn.S1()) {
                    cn.r(x04Var);
                    cn.h3(x04Var, 100L);
                }
            }
        } else if (!cn.D && !this.w && !cn.E && !cn.S1()) {
            this.Q = true;
            cn.r(x04Var);
            cn.h3(x04Var, 100L);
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

    public void setDelegate(c14 c14Var) {
    }

    public void h(Canvas canvas, z04 z04Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public e14(Context context, e11 e11Var, id2 id2Var) {
        this(context, e11Var, id2Var, 0, false, null);
    }
}
