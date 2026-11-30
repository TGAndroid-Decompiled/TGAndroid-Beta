package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class gc2 {
    public final ec2 a;
    public boolean b;
    public enb c;
    public enb d;
    public w41 e;
    public w41 f;
    public StaticLayout g;
    public StaticLayout h;
    public p76 i;
    public t76 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public id9 t;
    public boolean u;
    public boolean v;

    public gc2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        yb2 yb2Var;
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new w41(ec2Var);
        }
        if (this.f == null) {
            w41 w41Var = new w41(ec2Var);
            this.f = w41Var;
            w41Var.f = new pb2(ec2Var, (byte) 0);
        }
        float backgroundDrawableRight = ec2Var.getBackgroundDrawableRight();
        if (lc2Var != null) {
            f = lc2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (ec2Var.Q5.O3() && !ec2Var.C6 && !ec2Var.K) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - gl.M(10 + i)) - ec2Var.getExtraTextX();
        t57 t57Var = ec2Var.L;
        if (t57Var != null && !t57Var.i) {
            i2 = (int) ec2Var.s3;
        } else {
            float f3 = 12.0f;
            if (ec2Var.Q5.O3()) {
                i2 = ec2Var.getExtraTextX() + gl.M(12.0f) + ec2Var.N6;
                if (ec2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (gl.M(14.0f) + (Math.max(ec2Var.X7, ec2Var.Z7) + i2)) - gl.q.x);
                }
            } else {
                boolean z3 = ec2Var.C6;
                int i3 = ec2Var.N6;
                if (z3) {
                    M = gl.M(12.0f) + i3;
                    extraTextX = ec2Var.getExtraTextX();
                } else {
                    if (!ec2Var.K) {
                        f3 = 18.0f;
                    }
                    M = gl.M(f3) + i3;
                    extraTextX = ec2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + lc2Var.h0)) - gl.M(1.33f);
        int i4 = ec2Var.r0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) ec2Var.P1(motionEvent);
        int M4 = (int) (gl.M(10.0f) + M3 + this.c.c + gl.M(4.0f));
        int M5 = gl.M(4.33f) + i4;
        RectF rectF = gl.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + gl.M(4.0f), gl.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), ec2Var.P1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !ec2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), ec2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !ec2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                p76 p76Var = new p76(ec2Var);
                this.i = p76Var;
                p76Var.d = new pb2(ec2Var, (byte) 0);
            }
            int M6 = (gl.M(10.0f) + M3) - this.o;
            int M7 = gl.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && P1 >= M7 && x <= M6 + i5 && P1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = P1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wac.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof uac) || uac.h) && !gl.B1())) {
                                int action = motionEvent.getAction();
                                t76 t76Var = this.j;
                                if (action == 0) {
                                    if (t76Var == null || t76Var.i != characterStyleArr[0]) {
                                        this.i.l(t76Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        kqb kqbVar = ec2Var.dc;
                                        float f7 = i6;
                                        float[] fArr = ec2.Jd;
                                        t76 t76Var2 = new t76(characterStyle, kqbVar, f6, f7, 0);
                                        this.j = t76Var2;
                                        id9 id9Var = this.t;
                                        if (id9Var != null) {
                                            t76Var2.d(pqb.p1(0.1f, id9Var.h()));
                                        }
                                        try {
                                            i76 b = this.j.b();
                                            int[] Z1 = ec2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    ec2Var.invalidate();
                                } else if (t76Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = t76Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        ec2Var.fb.L(ec2Var, characterStyle3, false);
                                        ec2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                } else {
                    ec2Var.i3(1);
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
                yb2 yb2Var2 = ec2Var.fb;
                if (yb2Var2 != null) {
                    yb2Var2.n0(ec2Var, (int) ((this.d.c / 2.0f) + gl.M(4.0f) + M4), M5);
                }
            } else if (this.v && !lc2Var.a3 && (yb2Var = ec2Var.fb) != null) {
                yb2Var.J0(ec2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            p76 p76Var2 = this.i;
            if (p76Var2 != null) {
                p76Var2.e(true);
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
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        q57 q57Var = ec2Var.M;
        if (q57Var == null || q57Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (lc2Var.S2) {
                f = gl.S1(1.0f - f, f, lc2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ec2Var.getBackgroundDrawableRight();
            if (lc2Var != null) {
                f2 = lc2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (ec2Var.Q5.O3() && !ec2Var.C6 && !ec2Var.K) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - gl.M(10 + i)) - ec2Var.getExtraTextX();
            t57 t57Var = ec2Var.L;
            if (t57Var != null && !t57Var.i) {
                i2 = (int) ec2Var.s3;
            } else if (ec2Var.Q5.O3()) {
                i2 = ec2Var.getExtraTextX() + gl.M(12.0f) + ec2Var.N6;
                if (ec2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (gl.M(14.0f) + (Math.max(ec2Var.X7, ec2Var.Z7) + i2)) - gl.q.x);
                }
            } else {
                boolean z = ec2Var.C6;
                int i3 = ec2Var.N6;
                if (z) {
                    M = gl.M(12.0f) + i3;
                    extraTextX = ec2Var.getExtraTextX();
                } else {
                    if (ec2Var.K) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = gl.M(f3) + i3;
                    extraTextX = ec2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + lc2Var.h0)) - gl.M(1.33f);
            int i4 = ec2Var.r0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (lc2Var.Y2) {
                i6 = gl.V1(lc2Var.L1, lc2Var.U2, i6);
            }
            if (this.n && ec2Var.getPrimaryMessageObject() != null) {
                boolean z2 = ec2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = lc2Var.a3;
            id9 id9Var = this.t;
            if (id9Var == null) {
                id9Var = new id9(ec2Var);
                this.t = id9Var;
            }
            int n = id9Var.n(ec2Var.dc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            w41 w41Var = this.f;
            if (w41Var != null) {
                f4 = w41Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            enb enbVar = this.c;
            if (enbVar != null) {
                enbVar.c(gl.M(10.0f), gl.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (gl.M(10.0f) + this.c.c + gl.M(4.0f)), gl.M(4.33f), gl.M(10.0f) + M2 + this.d.c, gl.M(21.66f));
                    w41 w41Var2 = this.e;
                    if (w41Var2 != null) {
                        f5 = w41Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, gl.M(17.0f), gl.M(17.0f), this.t.g);
                    this.d.c(gl.M(5.0f) + M2, gl.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc2.c(android.graphics.Canvas):void");
    }
}
