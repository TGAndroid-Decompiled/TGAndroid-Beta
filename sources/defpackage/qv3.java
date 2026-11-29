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
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public class qv3 extends FrameLayout implements kp7, qpa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public hb L;
    public final int M;
    public final wqb N;
    public boolean O;
    public boolean P;
    public final p1 Q;
    public boolean R;
    public float S;
    public boolean T;
    public boolean U;
    public int V;
    public final lv3 a;
    public final d51 b;
    public final qd9 c;
    public mv3 d;
    public boolean e;
    public rpa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public qv3(Context context, rpa rpaVar, e eVar, int i, boolean z, wqb wqbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int L;
        float f;
        float f2;
        this.F = true;
        this.Q = new p1(this, (byte) 28);
        this.V = 2;
        this.J = z;
        this.N = wqbVar;
        this.M = i;
        this.h = eVar;
        this.f = rpaVar;
        rpaVar.r.add(this);
        lv3 lv3Var = new lv3(this, context, wqbVar, i);
        this.a = lv3Var;
        lv3Var.setImeOptions(268435456);
        lv3Var.setInputType(lv3Var.getInputType() | 16384);
        lv3Var.setFocusable(lv3Var.isEnabled());
        lv3Var.setCursorSize(hm.L(20.0f));
        lv3Var.setCursorWidth(1.5f);
        int i5 = brb.G6;
        asb.l(lv3Var, 30, i5, wqbVar);
        if (i == 0) {
            lv3Var.setTextSize(1, 18.0f);
            lv3Var.setMaxLines(4);
            if (nd6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            lv3Var.setGravity(i3 | 16);
            lv3Var.setBackground(null);
            asb.F(lv3Var, brb.k6, brb.l6, brb.p7, wqbVar);
            asb.D(lv3Var, brb.H6, wqbVar);
            asb.X(lv3Var, i5, wqbVar);
            asb.l(lv3Var, 36, brb.mg, wqbVar);
            if (nd6.a0) {
                i4 = hm.L(40.0f);
            } else {
                i4 = 0;
            }
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(40.0f);
            }
            lv3Var.setPadding(i4, 0, L, hm.L(11.0f));
            boolean z2 = nd6.a0;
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
            addView(lv3Var, dve.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                lv3Var.setTextSize(1, 18.0f);
                lv3Var.setMaxLines(4);
                lv3Var.setGravity(19);
                asb.D(lv3Var, brb.t5, wqbVar);
                asb.X(lv3Var, brb.j5, wqbVar);
                lv3Var.setBackground(null);
                lv3Var.setPadding(0, hm.L(11.0f), 0, hm.L(12.0f));
                addView(lv3Var, dve.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                lv3Var.setTextSize(1, 18.0f);
                lv3Var.setMaxLines(4);
                lv3Var.setGravity(19);
                asb.D(lv3Var, brb.t5, wqbVar);
                asb.X(lv3Var, brb.j5, wqbVar);
                lv3Var.setBackground(null);
                lv3Var.setPadding(0, hm.L(11.0f), 0, hm.L(12.0f));
                addView(lv3Var, dve.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            lv3Var.setTextSize(1, 16.0f);
            lv3Var.setMaxLines(8);
            lv3Var.setGravity(19);
            lv3Var.setAllowTextEntitiesIntersection(true);
            lv3Var.setHintTextColor(-1929379841);
            lv3Var.setTextColor(-1);
            lv3Var.setCursorColor(-1);
            lv3Var.setBackground(null);
            lv3Var.setClipToPadding(false);
            lv3Var.setPadding(0, hm.L(9.0f), 0, hm.L(9.0f));
            lv3Var.setHandlesColor(-1);
            lv3Var.setHighlightColor(822083583);
            lv3Var.setLinkTextColor(-12147733);
            lv3Var.E = -1;
            lv3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(lv3Var, dve.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        d51 d51Var = new d51(this, context);
        this.b = d51Var;
        d51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        qd9 qd9Var = new qd9(context);
        this.c = qd9Var;
        d51Var.setImageDrawable(qd9Var);
        if (i == 0) {
            asb.x(this, qd9Var, brb.Oe, wqbVar, PorterDuff.Mode.MULTIPLY);
            qd9Var.a(2131232760, false);
            if (nd6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(d51Var, dve.d(48, 48.0f, i2 | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                asb.x(this, qd9Var, brb.Oe, wqbVar, PorterDuff.Mode.MULTIPLY);
                qd9Var.a(2131231517, false);
                addView(d51Var, dve.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                asb.x(this, qd9Var, brb.f7, wqbVar, PorterDuff.Mode.MULTIPLY);
                qd9Var.a(2131231517, false);
                addView(d51Var, dve.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                asb.x(this, qd9Var, brb.Oe, wqbVar, PorterDuff.Mode.MULTIPLY);
                qd9Var.a(2131231517, false);
                addView(d51Var, dve.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            qd9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            qd9Var.a(2131231517, false);
            addView(d51Var, dve.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i6 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i6, wqbVar), 1, -1);
        wrb M = asb.M(i6);
        d51Var.setBackground(f0);
        asb.j(d51Var, f0, null, M, wqbVar);
        d51Var.setOnClickListener(new c0(this, rpaVar, wqbVar, (byte) 28));
        d51Var.setContentDescription(nd6.M0(2131751129, null));
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        if (i > hm.L(50.0f) && ((this.w || (i4 = this.M) == 2 || i4 == 3) && !hm.E && !hm.O1())) {
            if (z) {
                this.s = i;
                ye7.e1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ye7.e1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            if (z) {
                i2 = this.s;
            } else {
                i2 = this.r;
            }
            if (this.K) {
                i3 = hm.n;
            } else {
                i3 = 0;
            }
            int i5 = i2 + i3;
            if (this.y) {
                i5 = Math.min(hm.L(200.0f) + i5, hm.q.y);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            int i6 = layoutParams.width;
            int i7 = hm.q.x;
            if (i6 != i7 || layoutParams.height != i5) {
                layoutParams.width = i7;
                layoutParams.height = i5;
                this.d.setLayoutParams(layoutParams);
                rpa rpaVar = this.f;
                if (rpaVar != null) {
                    this.x = layoutParams.height;
                    rpaVar.requestLayout();
                    this.f.getHeight();
                    if (this.U != this.y) {
                        p();
                    }
                }
            }
        }
        this.U = this.y;
        int i8 = this.H;
        boolean z4 = true;
        lv3 lv3Var = this.a;
        if (i8 == i && this.I == z) {
            if (b()) {
                if (lv3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            this.f.getHeight();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z5 = this.w;
        if (!lv3Var.isFocused() || i <= 0) {
            z4 = false;
        }
        this.w = z4;
        if (z4 && this.e) {
            x(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z5 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.O) {
            this.O = false;
            hm.r(this.Q);
        }
        this.f.getHeight();
    }

    public boolean a() {
        int i = this.M;
        if (i != 2 && i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public boolean b() {
        return this instanceof i95;
    }

    public final void d() {
        hm.t1(this.a);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            mv3 mv3Var = this.d;
            if (mv3Var != null) {
                mv3Var.Q.j1();
            }
            lv3 lv3Var = this.a;
            if (lv3Var != null) {
                int currentTextColor = lv3Var.getCurrentTextColor();
                lv3Var.setTextColor(-1);
                lv3Var.setTextColor(currentTextColor);
            }
        }
    }

    public void f() {
        boolean z;
        mv3 mv3Var = this.d;
        if (mv3Var != null && mv3Var.d1 != aec.t0) {
            this.f.removeView(mv3Var);
            mv3Var = null;
            this.d = null;
        }
        if (mv3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.M;
        if (i != 2 && i != 3 && i != 5) {
            z = true;
        } else {
            z = false;
        }
        mv3 mv3Var2 = new mv3(this, this.h, this.J, context, b, z, this.N, this.T);
        this.d = mv3Var2;
        mv3Var2.c = this.V;
        mv3Var2.V0 = this.R;
        mv3Var2.setVisibility(8);
        this.S = 0.0f;
        if (hm.O1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new ov3(this));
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
        return this.S;
    }

    public t34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        Point point = hm.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.K) {
            i2 = hm.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(hm.L(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int h() {
        return wm.f();
    }

    public final void j() {
        mv3 mv3Var;
        if (!this.e && (mv3Var = this.d) != null && mv3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.S = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            mv3 mv3Var2 = this.d;
            if (mv3Var2 != null) {
                mv3Var2.r(false);
            }
            y();
        }
    }

    public final void k(boolean z) {
        if (this.e) {
            x(0);
        }
        if (z) {
            mv3 mv3Var = this.d;
            if (mv3Var != null && mv3Var.getVisibility() == 0 && !this.O) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.S = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new cy0(this, measuredHeight, (byte) 1));
                this.P = true;
                ofFloat.addListener(new wh2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            } else {
                j();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            mv3 mv3Var2 = this.d;
            if (mv3Var2 != null) {
                mv3Var2.r(false);
            }
            y();
        }
    }

    public final boolean l(View view) {
        if (view == this.d) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        mv3 mv3Var = this.d;
        if (mv3Var != null && mv3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final int n() {
        return this.a.length();
    }

    public final void o() {
        this.E = true;
        mv3 mv3Var = this.d;
        if (mv3Var != null) {
            mv3Var.z();
        }
        rpa rpaVar = this.f;
        if (rpaVar != null) {
            rpaVar.r.remove(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    public final void r() {
        this.F = true;
        d();
    }

    public final void s() {
        this.F = false;
        if (this.G) {
            this.G = false;
            lv3 lv3Var = this.a;
            lv3Var.requestFocus();
            hm.E3(lv3Var);
            if (!hm.D && !this.w && !hm.E && !hm.O1()) {
                this.O = true;
                u();
                p1 p1Var = this.Q;
                hm.r(p1Var);
                hm.d3(p1Var, 100L);
            }
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.L = hbVar;
    }

    public void setEmojiViewCacheType(int i) {
        this.V = i;
        mv3 mv3Var = this.d;
        if (mv3Var != null) {
            mv3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int L;
        lv3 lv3Var = this.a;
        lv3Var.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b.setVisibility(i);
        if (this.M == 0) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        int L2 = hm.L(f);
        if (z) {
            if (nd6.a0) {
                i2 = hm.L(40.0f);
            } else {
                i2 = 0;
            }
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(40.0f);
            }
            lv3Var.setPadding(i2, 0, L, L2);
            return;
        }
        lv3Var.setPadding(0, 0, 0, L2);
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

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(rpa rpaVar) {
        rpa rpaVar2 = this.f;
        if (rpaVar2 != null) {
            rpaVar2.r.remove(this);
        }
        this.f = rpaVar;
        rpaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        lv3 lv3Var = this.a;
        int inputType = lv3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (lv3Var.getInputType() != i) {
            lv3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public boolean t(int i) {
        return true;
    }

    public final void v() {
        int i;
        u();
        if (!hm.D && !this.F) {
            i = 2;
        } else {
            i = 0;
        }
        x(i);
        lv3 lv3Var = this.a;
        lv3Var.requestFocus();
        hm.E3(lv3Var);
        if (this.F) {
            this.G = true;
        } else if (!hm.D && !this.w && !hm.E && !hm.O1()) {
            this.O = true;
            p1 p1Var = this.Q;
            hm.r(p1Var);
            hm.d3(p1Var, 100L);
        }
    }

    public final void w(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void x(int i) {
        qd9 qd9Var = this.c;
        int i2 = 0;
        if (i == 1) {
            mv3 mv3Var = this.d;
            if (mv3Var != null) {
                mv3Var.getVisibility();
            }
            f();
            this.d.setVisibility(0);
            this.e = true;
            this.S = 1.0f;
            mv3 mv3Var2 = this.d;
            if (this.r <= 0) {
                if (hm.O1()) {
                    this.r = hm.L(150.0f);
                } else {
                    this.r = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (hm.O1()) {
                    i3 = hm.L(150.0f);
                    this.s = i3;
                } else {
                    i3 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
                    this.s = i3;
                }
            }
            Point point = hm.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            if (this.K) {
                i2 = hm.n;
            }
            int i4 = i3 + i2;
            if (this.y) {
                i4 = Math.min(hm.L(200.0f) + i4, point.y);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mv3Var2.getLayoutParams();
            layoutParams.height = i4;
            mv3Var2.setLayoutParams(layoutParams);
            if (!hm.E && !hm.O1()) {
                hm.t1(this.a);
            }
            rpa rpaVar = this.f;
            if (rpaVar != null) {
                this.x = i4;
                rpaVar.requestLayout();
                qd9Var.a(2131231509, true);
                this.f.getHeight();
            }
            p();
            this.d.setAlpha(1.0f);
            this.S = 1.0f;
            c(0.0f);
            return;
        }
        if (this.b != null) {
            if (this.M == 0) {
                qd9Var.a(2131232760, true);
            } else {
                qd9Var.a(2131231517, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            p();
            if (hm.D || hm.E) {
                this.d.setVisibility(8);
                this.S = 0.0f;
            }
        }
        rpa rpaVar2 = this.f;
        if (rpaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.S = 0.0f;
            }
            rpaVar2.requestLayout();
            this.f.getHeight();
        }
    }

    public void e() {
    }

    public void p() {
    }

    public void u() {
    }

    public void y() {
    }

    public void c(float f) {
    }

    public void setDelegate(pv3 pv3Var) {
    }

    public void g(Canvas canvas, mv3 mv3Var) {
    }

    public void i(ActionMode actionMode, Menu menu) {
    }

    public void q(int i, int i2) {
    }

    public qv3(Context context, iz0 iz0Var, ja2 ja2Var) {
        this(context, iz0Var, ja2Var, 0, false, null);
    }
}
