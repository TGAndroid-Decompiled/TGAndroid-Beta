package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class ad2 {
    public final yc2 a;
    public boolean b;
    public ppb c;
    public ppb d;
    public h51 e;
    public h51 f;
    public StaticLayout g;
    public StaticLayout h;
    public q96 i;
    public u96 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public qf9 t;
    public boolean u;
    public boolean v;

    public ad2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        sc2 sc2Var;
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new h51(yc2Var);
        }
        if (this.f == null) {
            h51 h51Var = new h51(yc2Var);
            this.f = h51Var;
            h51Var.f = new jc2(yc2Var, (byte) 0);
        }
        float backgroundDrawableRight = yc2Var.getBackgroundDrawableRight();
        if (fd2Var != null) {
            f = fd2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (yc2Var.Q5.O3() && !yc2Var.C6 && !yc2Var.K) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - gl.M(10 + i)) - yc2Var.getExtraTextX();
        u77 u77Var = yc2Var.L;
        if (u77Var != null && !u77Var.i) {
            i2 = (int) yc2Var.s3;
        } else {
            float f3 = 12.0f;
            if (yc2Var.Q5.O3()) {
                i2 = yc2Var.getExtraTextX() + gl.M(12.0f) + yc2Var.N6;
                if (yc2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (gl.M(14.0f) + (Math.max(yc2Var.X7, yc2Var.Z7) + i2)) - gl.q.x);
                }
            } else {
                boolean z3 = yc2Var.C6;
                int i3 = yc2Var.N6;
                if (z3) {
                    M = gl.M(12.0f) + i3;
                    extraTextX = yc2Var.getExtraTextX();
                } else {
                    if (!yc2Var.K) {
                        f3 = 18.0f;
                    }
                    M = gl.M(f3) + i3;
                    extraTextX = yc2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + fd2Var.h0)) - gl.M(1.33f);
        int i4 = yc2Var.r0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) yc2Var.P1(motionEvent);
        int M4 = (int) (gl.M(10.0f) + M3 + this.c.c + gl.M(4.0f));
        int M5 = gl.M(4.33f) + i4;
        RectF rectF = gl.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + gl.M(4.0f), gl.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), yc2Var.P1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !yc2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), yc2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !yc2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                q96 q96Var = new q96(yc2Var);
                this.i = q96Var;
                q96Var.d = new jc2(yc2Var, (byte) 0);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, fdc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof ddc) || ddc.h) && !gl.B1())) {
                                int action = motionEvent.getAction();
                                u96 u96Var = this.j;
                                if (action == 0) {
                                    if (u96Var == null || u96Var.i != characterStyleArr[0]) {
                                        this.i.l(u96Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        vsb vsbVar = yc2Var.dc;
                                        float f7 = i6;
                                        float[] fArr = yc2.Jd;
                                        u96 u96Var2 = new u96(characterStyle, vsbVar, f6, f7, 0);
                                        this.j = u96Var2;
                                        qf9 qf9Var = this.t;
                                        if (qf9Var != null) {
                                            u96Var2.d(zsb.p1(0.1f, qf9Var.h()));
                                        }
                                        try {
                                            j96 b = this.j.b();
                                            int[] Z1 = yc2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    yc2Var.invalidate();
                                } else if (u96Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = u96Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        yc2Var.fb.M(yc2Var, characterStyle3, false);
                                        yc2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                } else {
                    yc2Var.i3(1);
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
                sc2 sc2Var2 = yc2Var.fb;
                if (sc2Var2 != null) {
                    sc2Var2.o0(yc2Var, (int) ((this.d.c / 2.0f) + gl.M(4.0f) + M4), M5);
                }
            } else if (this.v && !fd2Var.a3 && (sc2Var = yc2Var.fb) != null) {
                sc2Var.M0(yc2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            q96 q96Var2 = this.i;
            if (q96Var2 != null) {
                q96Var2.e(true);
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
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        r77 r77Var = yc2Var.M;
        if (r77Var == null || r77Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (fd2Var.S2) {
                f = gl.S1(1.0f - f, f, fd2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = yc2Var.getBackgroundDrawableRight();
            if (fd2Var != null) {
                f2 = fd2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (yc2Var.Q5.O3() && !yc2Var.C6 && !yc2Var.K) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - gl.M(10 + i)) - yc2Var.getExtraTextX();
            u77 u77Var = yc2Var.L;
            if (u77Var != null && !u77Var.i) {
                i2 = (int) yc2Var.s3;
            } else if (yc2Var.Q5.O3()) {
                i2 = yc2Var.getExtraTextX() + gl.M(12.0f) + yc2Var.N6;
                if (yc2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (gl.M(14.0f) + (Math.max(yc2Var.X7, yc2Var.Z7) + i2)) - gl.q.x);
                }
            } else {
                boolean z = yc2Var.C6;
                int i3 = yc2Var.N6;
                if (z) {
                    M = gl.M(12.0f) + i3;
                    extraTextX = yc2Var.getExtraTextX();
                } else {
                    if (yc2Var.K) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = gl.M(f3) + i3;
                    extraTextX = yc2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + fd2Var.h0)) - gl.M(1.33f);
            int i4 = yc2Var.r0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (fd2Var.Y2) {
                i6 = gl.V1(fd2Var.L1, fd2Var.U2, i6);
            }
            if (this.n && yc2Var.getPrimaryMessageObject() != null) {
                boolean z2 = yc2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = fd2Var.a3;
            qf9 qf9Var = this.t;
            if (qf9Var == null) {
                qf9Var = new qf9(yc2Var);
                this.t = qf9Var;
            }
            int n = qf9Var.n(yc2Var.dc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            h51 h51Var = this.f;
            if (h51Var != null) {
                f4 = h51Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            ppb ppbVar = this.c;
            if (ppbVar != null) {
                ppbVar.c(gl.M(10.0f), gl.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (gl.M(10.0f) + this.c.c + gl.M(4.0f)), gl.M(4.33f), gl.M(10.0f) + M2 + this.d.c, gl.M(21.66f));
                    h51 h51Var2 = this.e;
                    if (h51Var2 != null) {
                        f5 = h51Var2.a(0.1f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad2.c(android.graphics.Canvas):void");
    }
}
