package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class dd2 {
    public final bd2 a;
    public boolean b;
    public qnb c;
    public qnb d;
    public v51 e;
    public v51 f;
    public StaticLayout g;
    public StaticLayout h;
    public k86 i;
    public o86 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public td9 t;
    public boolean u;
    public boolean v;

    public dd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int L;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        vc2 vc2Var;
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new v51(bd2Var);
        }
        if (this.f == null) {
            v51 v51Var = new v51(bd2Var);
            this.f = v51Var;
            v51Var.f = new mc2(bd2Var, (byte) 0);
        }
        float backgroundDrawableRight = bd2Var.getBackgroundDrawableRight();
        if (id2Var != null) {
            f = id2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (bd2Var.Q5.O3() && !bd2Var.C6 && !bd2Var.K) {
            i = 6;
        } else {
            i = 0;
        }
        float L2 = (f2 - hm.L(10 + i)) - bd2Var.getExtraTextX();
        n67 n67Var = bd2Var.L;
        if (n67Var != null && !n67Var.i) {
            i2 = (int) bd2Var.s3;
        } else {
            float f3 = 12.0f;
            if (bd2Var.Q5.O3()) {
                i2 = bd2Var.getExtraTextX() + hm.L(12.0f) + bd2Var.N6;
                if (bd2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (hm.L(14.0f) + (Math.max(bd2Var.X7, bd2Var.Z7) + i2)) - hm.q.x);
                }
            } else {
                boolean z3 = bd2Var.C6;
                int i3 = bd2Var.N6;
                if (z3) {
                    L = hm.L(12.0f) + i3;
                    extraTextX = bd2Var.getExtraTextX();
                } else {
                    if (!bd2Var.K) {
                        f3 = 18.0f;
                    }
                    L = hm.L(f3) + i3;
                    extraTextX = bd2Var.getExtraTextX();
                }
                i2 = L + extraTextX;
            }
        }
        int L3 = ((int) (i2 + id2Var.h0)) - hm.L(1.33f);
        int i4 = bd2Var.r0;
        float f4 = L3;
        int i5 = (int) (L2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) bd2Var.P1(motionEvent);
        int L4 = (int) (hm.L(10.0f) + L3 + this.c.c + hm.L(4.0f));
        int L5 = hm.L(4.33f) + i4;
        RectF rectF = hm.P;
        float f5 = L4;
        rectF.set(f5, L5, this.d.c + f5 + hm.L(4.0f), hm.L(17.33f) + L5);
        boolean contains = rectF.contains(motionEvent.getX(), bd2Var.P1(motionEvent));
        rectF.set(f4, i4, L3 + i5, this.r + i4);
        if (!contains && !bd2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), bd2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !bd2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                k86 k86Var = new k86(bd2Var);
                this.i = k86Var;
                k86Var.d = new mc2(bd2Var, (byte) 0);
            }
            int L6 = (hm.L(10.0f) + L3) - this.o;
            int L7 = hm.L(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= L6 && P1 >= L7 && x <= L6 + i5 && P1 <= this.g.getHeight() + L7) {
                    try {
                        int i6 = P1 - L7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - L6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hbc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof fbc) || fbc.h) && !hm.A1())) {
                                int action = motionEvent.getAction();
                                o86 o86Var = this.j;
                                if (action == 0) {
                                    if (o86Var == null || o86Var.i != characterStyleArr[0]) {
                                        this.i.l(o86Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        wqb wqbVar = bd2Var.dc;
                                        float f7 = i6;
                                        float[] fArr = bd2.Jd;
                                        o86 o86Var2 = new o86(characterStyle, wqbVar, f6, f7, 0);
                                        this.j = o86Var2;
                                        td9 td9Var = this.t;
                                        if (td9Var != null) {
                                            o86Var2.d(brb.p1(0.1f, td9Var.h()));
                                        }
                                        try {
                                            d86 b = this.j.b();
                                            int[] Z1 = bd2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    bd2Var.invalidate();
                                } else if (o86Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = o86Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        bd2Var.fb.L(bd2Var, characterStyle3, false);
                                        bd2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                } else {
                    bd2Var.i3(1);
                }
            }
        }
        if (this.n && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (motionEvent.getAction() == 0) {
            this.u = contains;
            this.v = z2;
        } else if (motionEvent.getAction() == 2) {
            this.u = contains;
            this.v = z2;
        } else if (motionEvent.getAction() == 1) {
            if (this.u) {
                vc2 vc2Var2 = bd2Var.fb;
                if (vc2Var2 != null) {
                    vc2Var2.n0(bd2Var, (int) ((this.d.c / 2.0f) + hm.L(4.0f) + L4), L5);
                }
            } else if (this.v && !id2Var.a3 && (vc2Var = bd2Var.fb) != null) {
                vc2Var.J0(bd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            k86 k86Var2 = this.i;
            if (k86Var2 != null) {
                k86Var2.e(true);
            }
            this.j = null;
        }
        this.e.c(this.u);
        this.f.c(this.v);
        if (this.u || this.v || this.j != null) {
            return true;
        }
        return false;
    }

    public final void b(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        int L;
        int extraTextX;
        int i2;
        float f4;
        int L2;
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        k67 k67Var = bd2Var.M;
        if (k67Var == null || k67Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (id2Var.S2) {
                f = hm.R1(1.0f - f, f, id2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = bd2Var.getBackgroundDrawableRight();
            if (id2Var != null) {
                f2 = id2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (bd2Var.Q5.O3() && !bd2Var.C6 && !bd2Var.K) {
                i = 6;
            } else {
                i = 0;
            }
            float L3 = (f7 - hm.L(10 + i)) - bd2Var.getExtraTextX();
            n67 n67Var = bd2Var.L;
            if (n67Var != null && !n67Var.i) {
                i2 = (int) bd2Var.s3;
            } else if (bd2Var.Q5.O3()) {
                i2 = bd2Var.getExtraTextX() + hm.L(12.0f) + bd2Var.N6;
                if (bd2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (hm.L(14.0f) + (Math.max(bd2Var.X7, bd2Var.Z7) + i2)) - hm.q.x);
                }
            } else {
                boolean z = bd2Var.C6;
                int i3 = bd2Var.N6;
                if (z) {
                    L = hm.L(12.0f) + i3;
                    extraTextX = bd2Var.getExtraTextX();
                } else {
                    if (bd2Var.K) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    L = hm.L(f3) + i3;
                    extraTextX = bd2Var.getExtraTextX();
                }
                i2 = L + extraTextX;
            }
            int L4 = ((int) (i2 + id2Var.h0)) - hm.L(1.33f);
            int i4 = bd2Var.r0;
            float f8 = L4;
            int i5 = (int) (L3 - f8);
            int i6 = this.r;
            if (id2Var.Y2) {
                i6 = hm.U1(id2Var.L1, id2Var.U2, i6);
            }
            if (this.n && bd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = bd2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = id2Var.a3;
            td9 td9Var = this.t;
            if (td9Var == null) {
                td9Var = new td9(bd2Var);
                this.t = td9Var;
            }
            int n = td9Var.n(bd2Var.dc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            v51 v51Var = this.f;
            if (v51Var != null) {
                f4 = v51Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            qnb qnbVar = this.c;
            if (qnbVar != null) {
                qnbVar.c(hm.L(10.0f), hm.L(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (hm.L(10.0f) + this.c.c + hm.L(4.0f)), hm.L(4.33f), hm.L(10.0f) + L2 + this.d.c, hm.L(21.66f));
                    v51 v51Var2 = this.e;
                    if (v51Var2 != null) {
                        f5 = v51Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, hm.L(17.0f), hm.L(17.0f), this.t.g);
                    this.d.c(hm.L(5.0f) + L2, hm.L(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd2.c(android.graphics.Canvas):void");
    }
}
