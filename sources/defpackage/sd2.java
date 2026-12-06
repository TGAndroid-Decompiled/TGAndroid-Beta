package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class sd2 {
    public final qd2 a;
    public boolean b;
    public hsb c;
    public hsb d;
    public z51 e;
    public z51 f;
    public StaticLayout g;
    public StaticLayout h;
    public ab6 i;
    public eb6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ai9 t;
    public boolean u;
    public boolean v;

    public sd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        kd2 kd2Var;
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new z51(qd2Var);
        }
        if (this.f == null) {
            z51 z51Var = new z51(qd2Var);
            this.f = z51Var;
            z51Var.f = new ad2(qd2Var, (byte) 0);
        }
        float backgroundDrawableRight = qd2Var.getBackgroundDrawableRight();
        if (xd2Var != null) {
            f = xd2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (qd2Var.S5.P3() && !qd2Var.E6 && !qd2Var.J) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - ul.M(10 + i)) - qd2Var.getExtraTextX();
        f97 f97Var = qd2Var.K;
        if (f97Var != null && !f97Var.i) {
            i2 = (int) qd2Var.u3;
        } else {
            float f3 = 12.0f;
            if (qd2Var.S5.P3()) {
                i2 = qd2Var.getExtraTextX() + ul.M(12.0f) + qd2Var.P6;
                if (qd2Var.S5.D == 19) {
                    i2 -= Math.max(0, (ul.M(14.0f) + (Math.max(qd2Var.Z7, qd2Var.b8) + i2)) - ul.q.x);
                }
            } else {
                boolean z3 = qd2Var.E6;
                int i3 = qd2Var.P6;
                if (z3) {
                    M = ul.M(12.0f) + i3;
                    extraTextX = qd2Var.getExtraTextX();
                } else {
                    if (!qd2Var.J) {
                        f3 = 18.0f;
                    }
                    M = ul.M(f3) + i3;
                    extraTextX = qd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + xd2Var.h0)) - ul.M(1.33f);
        int i4 = qd2Var.q0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int O1 = (int) qd2Var.O1(motionEvent);
        int M4 = (int) (ul.M(10.0f) + M3 + this.c.c + ul.M(4.0f));
        int M5 = ul.M(4.33f) + i4;
        RectF rectF = ul.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + ul.M(4.0f), ul.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), qd2Var.O1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !qd2Var.Pc && this.j == null && rectF.contains(motionEvent.getX(), qd2Var.O1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !qd2Var.Pc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ab6 ab6Var = new ab6(qd2Var);
                this.i = ab6Var;
                ab6Var.d = new ad2(qd2Var, (byte) 0);
            }
            int M6 = (ul.M(10.0f) + M3) - this.o;
            int M7 = ul.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && O1 >= M7 && x <= M6 + i5 && O1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = O1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bgc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof zfc) || zfc.h) && !ul.C1())) {
                                int action = motionEvent.getAction();
                                eb6 eb6Var = this.j;
                                if (action == 0) {
                                    if (eb6Var == null || eb6Var.i != characterStyleArr[0]) {
                                        this.i.l(eb6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        nvb nvbVar = qd2Var.fc;
                                        float f7 = i6;
                                        float[] fArr = qd2.Kd;
                                        eb6 eb6Var2 = new eb6(characterStyle, nvbVar, f6, f7, 0);
                                        this.j = eb6Var2;
                                        ai9 ai9Var = this.t;
                                        if (ai9Var != null) {
                                            eb6Var2.d(svb.r1(0.1f, ai9Var.h()));
                                        }
                                        try {
                                            ta6 b = this.j.b();
                                            int[] Y1 = qd2.Y1(spannable, this.j.i);
                                            b.d(this.g, Y1[0], 0.0f);
                                            this.g.getSelectionPath(Y1[0], Y1[1], b);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    qd2Var.invalidate();
                                } else if (eb6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = eb6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        qd2Var.hb.K(qd2Var, characterStyle3, false);
                                        qd2Var.f3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                } else {
                    qd2Var.f3(1);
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
                kd2 kd2Var2 = qd2Var.hb;
                if (kd2Var2 != null) {
                    kd2Var2.m0(qd2Var, (int) ((this.d.c / 2.0f) + ul.M(4.0f) + M4), M5);
                }
            } else if (this.v && !xd2Var.a3 && (kd2Var = qd2Var.hb) != null) {
                kd2Var.J0(qd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ab6 ab6Var2 = this.i;
            if (ab6Var2 != null) {
                ab6Var2.e(true);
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
        int M;
        int extraTextX;
        int i2;
        float f4;
        int M2;
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        c97 c97Var = qd2Var.L;
        if (c97Var == null || c97Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (xd2Var.S2) {
                f = ul.T1(1.0f - f, f, xd2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = qd2Var.getBackgroundDrawableRight();
            if (xd2Var != null) {
                f2 = xd2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (qd2Var.S5.P3() && !qd2Var.E6 && !qd2Var.J) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - ul.M(10 + i)) - qd2Var.getExtraTextX();
            f97 f97Var = qd2Var.K;
            if (f97Var != null && !f97Var.i) {
                i2 = (int) qd2Var.u3;
            } else if (qd2Var.S5.P3()) {
                i2 = qd2Var.getExtraTextX() + ul.M(12.0f) + qd2Var.P6;
                if (qd2Var.S5.D == 19) {
                    i2 -= Math.max(0, (ul.M(14.0f) + (Math.max(qd2Var.Z7, qd2Var.b8) + i2)) - ul.q.x);
                }
            } else {
                boolean z = qd2Var.E6;
                int i3 = qd2Var.P6;
                if (z) {
                    M = ul.M(12.0f) + i3;
                    extraTextX = qd2Var.getExtraTextX();
                } else {
                    if (qd2Var.J) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = ul.M(f3) + i3;
                    extraTextX = qd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + xd2Var.h0)) - ul.M(1.33f);
            int i4 = qd2Var.q0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (xd2Var.Y2) {
                i6 = ul.W1(xd2Var.L1, xd2Var.U2, i6);
            }
            if (this.n && qd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = qd2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = xd2Var.a3;
            ai9 ai9Var = this.t;
            if (ai9Var == null) {
                ai9Var = new ai9(qd2Var);
                this.t = ai9Var;
            }
            int n = ai9Var.n(qd2Var.fc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            z51 z51Var = this.f;
            if (z51Var != null) {
                f4 = z51Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            hsb hsbVar = this.c;
            if (hsbVar != null) {
                hsbVar.c(ul.M(10.0f), ul.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (ul.M(10.0f) + this.c.c + ul.M(4.0f)), ul.M(4.33f), ul.M(10.0f) + M2 + this.d.c, ul.M(21.66f));
                    z51 z51Var2 = this.e;
                    if (z51Var2 != null) {
                        f5 = z51Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, ul.M(17.0f), ul.M(17.0f), this.t.g);
                    this.d.c(ul.M(5.0f) + M2, ul.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd2.c(android.graphics.Canvas):void");
    }
}
