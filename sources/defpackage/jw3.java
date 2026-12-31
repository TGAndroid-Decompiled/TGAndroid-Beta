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
public class jw3 extends FrameLayout implements ss7, bqa {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final wue P;
    public boolean Q;
    public boolean R;
    public final bt3 S;
    public iw3 T;
    public cw3 U;
    public ViewTreeObserver V;
    public int W;
    public final dw3 a;
    public boolean a0;
    public final j51 b;
    public float b0;
    public final mf9 c;
    public final qb3 c0;
    public ew3 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public cqa f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public jw3(Context context, cqa cqaVar, e eVar, int i, boolean z, wue wueVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int M;
        float f;
        float f2;
        this.I = true;
        this.S = new bt3(this, (byte) 2);
        this.c0 = new qb3(this, (byte) 22);
        this.f0 = 2;
        this.M = z;
        this.P = wueVar;
        this.O = i;
        this.h = eVar;
        this.f = cqaVar;
        cqaVar.r.add(this);
        dw3 dw3Var = new dw3(this, context, wueVar, i);
        this.a = dw3Var;
        dw3Var.setImeOptions(268435456);
        dw3Var.setInputType(dw3Var.getInputType() | 16384);
        dw3Var.setFocusable(dw3Var.isEnabled());
        dw3Var.setCursorSize(pm.M(20.0f));
        dw3Var.setCursorWidth(1.5f);
        int i5 = ave.A6;
        bwe.l(dw3Var, 30, i5, wueVar);
        if (i == 0) {
            dw3Var.setTextSize(1, 18.0f);
            dw3Var.setMaxLines(4);
            if (rf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            dw3Var.setGravity(i3 | 16);
            dw3Var.setBackground(null);
            bwe.F(dw3Var, ave.e6, ave.f6, ave.j7, wueVar);
            bwe.D(dw3Var, ave.B6, wueVar);
            bwe.X(dw3Var, i5, wueVar);
            bwe.l(dw3Var, 36, ave.gg, wueVar);
            if (rf6.a0) {
                i4 = pm.M(40.0f);
            } else {
                i4 = 0;
            }
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(40.0f);
            }
            dw3Var.setPadding(i4, 0, M, pm.M(11.0f));
            boolean z2 = rf6.a0;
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
            addView(dw3Var, g2i.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                dw3Var.setTextSize(1, 18.0f);
                dw3Var.setMaxLines(4);
                dw3Var.setGravity(19);
                bwe.D(dw3Var, ave.n5, wueVar);
                bwe.X(dw3Var, ave.d5, wueVar);
                dw3Var.setBackground(null);
                dw3Var.setPadding(0, pm.M(11.0f), 0, pm.M(12.0f));
                addView(dw3Var, g2i.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                dw3Var.setTextSize(1, 18.0f);
                dw3Var.setMaxLines(4);
                dw3Var.setGravity(19);
                bwe.D(dw3Var, ave.n5, wueVar);
                bwe.X(dw3Var, ave.d5, wueVar);
                dw3Var.setBackground(null);
                dw3Var.setPadding(0, pm.M(11.0f), 0, pm.M(12.0f));
                addView(dw3Var, g2i.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            dw3Var.setTextSize(1, 16.0f);
            dw3Var.setMaxLines(8);
            dw3Var.setGravity(19);
            dw3Var.setAllowTextEntitiesIntersection(true);
            dw3Var.setHintTextColor(-1929379841);
            dw3Var.setTextColor(-1);
            dw3Var.setCursorColor(-1);
            dw3Var.setBackground(null);
            dw3Var.setClipToPadding(false);
            dw3Var.setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
            dw3Var.setHandlesColor(-1);
            dw3Var.setHighlightColor(822083583);
            dw3Var.setLinkTextColor(-12147733);
            dw3Var.H = -1;
            dw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(dw3Var, g2i.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        j51 j51Var = new j51(this, context);
        this.b = j51Var;
        j51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        mf9 mf9Var = new mf9(context);
        this.c = mf9Var;
        j51Var.setImageDrawable(mf9Var);
        if (i == 0) {
            bwe.x(this, mf9Var, ave.Ie, wueVar, PorterDuff.Mode.MULTIPLY);
            mf9Var.a(2131232775, false);
            if (rf6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(j51Var, g2i.d(48, 48.0f, i2 | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                bwe.x(this, mf9Var, ave.Ie, wueVar, PorterDuff.Mode.MULTIPLY);
                mf9Var.a(2131231522, false);
                addView(j51Var, g2i.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                bwe.x(this, mf9Var, ave.Z6, wueVar, PorterDuff.Mode.MULTIPLY);
                mf9Var.a(2131231522, false);
                addView(j51Var, g2i.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                bwe.x(this, mf9Var, ave.Ie, wueVar, PorterDuff.Mode.MULTIPLY);
                mf9Var.a(2131231522, false);
                addView(j51Var, g2i.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            mf9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            mf9Var.a(2131231522, false);
            addView(j51Var, g2i.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i6 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i6, wueVar), 1, -1);
        xve M2 = bwe.M(i6);
        j51Var.setBackground(d0);
        bwe.j(j51Var, d0, null, M2, wueVar);
        j51Var.setOnClickListener(new b0(this, cqaVar, wueVar, (byte) 28));
        j51Var.setContentDescription(rf6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        mf9 mf9Var = this.c;
        if (i == 1) {
            ew3 ew3Var = this.d;
            if (ew3Var != null) {
                ew3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.b0 = 1.0f;
            ew3 ew3Var2 = this.d;
            iw3 iw3Var = this.T;
            if (iw3Var != null) {
                i3 = ((jt2) iw3Var).l(this.y);
            } else {
                if (this.r <= 0) {
                    if (pm.S1()) {
                        this.r = pm.M(150.0f);
                    } else {
                        this.r = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (pm.S1()) {
                        i4 = pm.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = pm.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.N) {
                    i2 = pm.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(pm.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ew3Var2.getLayoutParams();
            layoutParams.height = i3;
            ew3Var2.setLayoutParams(layoutParams);
            if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.W = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.U = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.V = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.U);
            } else if (this.T != null || (!pm.E && !pm.S1())) {
                d();
                l();
            }
            cqa cqaVar = this.f;
            if (cqaVar != null) {
                this.x = i3;
                cqaVar.requestLayout();
                mf9Var.a(2131231514, true);
                y();
            }
            r();
            iw3 iw3Var2 = this.T;
            ew3 ew3Var3 = this.d;
            if (iw3Var2 != null) {
                ew3Var3.setAlpha(1.0f);
                this.b0 = 1.0f;
                return;
            }
            ew3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.O == 0) {
                mf9Var.a(2131232775, true);
            } else {
                mf9Var.a(2131231522, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.T == null && (pm.D || pm.E)) {
                this.d.setVisibility(8);
                this.b0 = 0.0f;
            }
        }
        cqa cqaVar2 = this.f;
        if (cqaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.b0 = 0.0f;
            }
            cqaVar2.requestLayout();
            y();
        }
    }

    @Override
    public final void P(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.T == null && i > pm.M(50.0f) && ((this.w || (i6 = this.O) == 2 || i6 == 3) && !pm.E && !pm.S1())) {
            if (z) {
                this.s = i;
                gg7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                gg7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            iw3 iw3Var = this.T;
            if (iw3Var != null) {
                i4 = ((jt2) iw3Var).l(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.N) {
                    i3 = pm.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(pm.M(200.0f) + i4, pm.q.y);
                }
            }
            if (this.T != null) {
                i5 = -1;
            } else {
                i5 = pm.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                cqa cqaVar = this.f;
                if (cqaVar != null) {
                    this.x = layoutParams.height;
                    cqaVar.requestLayout();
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
        dw3 dw3Var = this.a;
        if (i7 == i && this.L == z) {
            if (b()) {
                if (dw3Var.isFocused() && i > 0) {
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
        if (!dw3Var.isFocused() || i <= 0) {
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
            pm.r(this.S);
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
        return this instanceof jc5;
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
        if (i == ws7.r4) {
            ew3 ew3Var = this.d;
            if (ew3Var != null) {
                ew3Var.T.n1();
            }
            dw3 dw3Var = this.a;
            if (dw3Var != null) {
                int currentTextColor = dw3Var.getCurrentTextColor();
                dw3Var.setTextColor(-1);
                dw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T != null && this.Q) {
            this.Q = false;
            pm.r(this.c0);
            pm.r(this.S);
        }
    }

    public void g() {
        boolean z;
        ew3 ew3Var = this.d;
        if (ew3Var != null && ew3Var.g1 != zhf.w0) {
            this.f.removeView(ew3Var);
            ew3Var = null;
            this.d = null;
        }
        if (ew3Var != null) {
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
        ew3 ew3Var2 = new ew3(this, this.h, this.M, context, b, z, this.P, this.d0);
        this.d = ew3Var2;
        ew3Var2.c = this.f0;
        ew3Var2.Y0 = this.a0;
        ew3Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (pm.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new gw3(this));
        this.f.addView(this.d);
    }

    public xv3 getEditText() {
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

    public w34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        iw3 iw3Var = this.T;
        if (iw3Var != null) {
            return ((jt2) iw3Var).l(this.y);
        }
        Point point = pm.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.N) {
            i2 = pm.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(pm.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return en.f();
    }

    public final void k() {
        ew3 ew3Var;
        if (!this.e && (ew3Var = this.d) != null && ew3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            ew3 ew3Var2 = this.d;
            if (ew3Var2 != null) {
                ew3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        iw3 iw3Var = this.T;
        dw3 dw3Var = this.a;
        if (iw3Var != null) {
            ((s12) ((jt2) iw3Var).b).j(dw3Var);
        } else {
            pm.x1(dw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            ew3 ew3Var = this.d;
            if (ew3Var != null && ew3Var.getVisibility() == 0 && !this.Q) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new iy0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new qf2(this, (byte) 18));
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
            ew3 ew3Var2 = this.d;
            if (ew3Var2 != null) {
                ew3Var2.r(false);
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
        ew3 ew3Var = this.d;
        if (ew3Var != null && ew3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        ws7.e().n(this, ws7.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        ew3 ew3Var = this.d;
        if (ew3Var != null) {
            ew3Var.z();
        }
        cqa cqaVar = this.f;
        if (cqaVar != null) {
            cqaVar.r.remove(this);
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
                cqa cqaVar = this.f;
                if (cqaVar != null) {
                    cqaVar.requestLayout();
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
        ew3 ew3Var = this.d;
        if (ew3Var != null) {
            ew3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        dw3 dw3Var = this.a;
        dw3Var.setEnabled(z);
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
        int M2 = pm.M(f);
        if (z) {
            if (rf6.a0) {
                i2 = pm.M(40.0f);
            } else {
                i2 = 0;
            }
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(40.0f);
            }
            dw3Var.setPadding(i2, 0, M, M2);
            return;
        }
        dw3Var.setPadding(0, 0, 0, M2);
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

    public void setKeyboardHost(iw3 iw3Var) {
        this.T = iw3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(cqa cqaVar) {
        cqa cqaVar2 = this.f;
        if (cqaVar2 != null) {
            cqaVar2.r.remove(this);
        }
        this.f = cqaVar;
        cqaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        dw3 dw3Var = this.a;
        int inputType = dw3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (dw3Var.getInputType() != i) {
            dw3Var.setInputType(i);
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
            dw3 dw3Var = this.a;
            dw3Var.requestFocus();
            iw3 iw3Var = this.T;
            if (iw3Var != null) {
                ((s12) ((jt2) iw3Var).b).v(dw3Var);
            } else {
                pm.J3(dw3Var);
            }
            if (!pm.D && !this.w && !pm.E && !pm.S1()) {
                this.Q = true;
                x();
                bt3 bt3Var = this.S;
                pm.r(bt3Var);
                pm.i3(bt3Var, 100L);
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
        if (!pm.D && !this.I) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        dw3 dw3Var = this.a;
        dw3Var.requestFocus();
        iw3 iw3Var = this.T;
        if (iw3Var != null) {
            ((s12) ((jt2) iw3Var).b).v(dw3Var);
        } else {
            pm.J3(dw3Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        iw3 iw3Var2 = this.T;
        bt3 bt3Var = this.S;
        if (iw3Var2 != null) {
            if (dw3Var.isFocused() && ((s12) ((jt2) this.T).b).J) {
                z = true;
            }
            this.w = z;
            if (!pm.D && !z) {
                this.Q = true;
                qb3 qb3Var = this.c0;
                pm.r(qb3Var);
                pm.i3(qb3Var, 1500L);
                if (!pm.E && !pm.S1()) {
                    pm.r(bt3Var);
                    pm.i3(bt3Var, 100L);
                }
            }
        } else if (!pm.D && !this.w && !pm.E && !pm.S1()) {
            this.Q = true;
            pm.r(bt3Var);
            pm.i3(bt3Var, 100L);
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

    public void setDelegate(hw3 hw3Var) {
    }

    public void h(Canvas canvas, ew3 ew3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public jw3(Context context, oz0 oz0Var, u92 u92Var) {
        this(context, oz0Var, u92Var, 0, false, null);
    }
}
