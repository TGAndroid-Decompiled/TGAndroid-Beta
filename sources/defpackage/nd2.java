package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class nd2 {
    public final ld2 a;
    public boolean b;
    public mqb c;
    public mqb d;
    public t51 e;
    public t51 f;
    public StaticLayout g;
    public StaticLayout h;
    public ja6 i;
    public na6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public jg9 t;
    public boolean u;
    public boolean v;

    public nd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        fd2 fd2Var;
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new t51(ld2Var);
        }
        if (this.f == null) {
            t51 t51Var = new t51(ld2Var);
            this.f = t51Var;
            t51Var.f = new vc2(ld2Var, (byte) 0);
        }
        float backgroundDrawableRight = ld2Var.getBackgroundDrawableRight();
        if (sd2Var != null) {
            f = sd2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (ld2Var.T5.O3() && !ld2Var.F6 && !ld2Var.K) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - ol.M(10 + i)) - ld2Var.getExtraTextX();
        n87 n87Var = ld2Var.L;
        if (n87Var != null && !n87Var.i) {
            i2 = (int) ld2Var.v3;
        } else {
            float f3 = 12.0f;
            if (ld2Var.T5.O3()) {
                i2 = ld2Var.getExtraTextX() + ol.M(12.0f) + ld2Var.Q6;
                if (ld2Var.T5.D == 19) {
                    i2 -= Math.max(0, (ol.M(14.0f) + (Math.max(ld2Var.a8, ld2Var.c8) + i2)) - ol.q.x);
                }
            } else {
                boolean z3 = ld2Var.F6;
                int i3 = ld2Var.Q6;
                if (z3) {
                    M = ol.M(12.0f) + i3;
                    extraTextX = ld2Var.getExtraTextX();
                } else {
                    if (!ld2Var.K) {
                        f3 = 18.0f;
                    }
                    M = ol.M(f3) + i3;
                    extraTextX = ld2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + sd2Var.h0)) - ol.M(1.33f);
        int i4 = ld2Var.r0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) ld2Var.P1(motionEvent);
        int M4 = (int) (ol.M(10.0f) + M3 + this.c.c + ol.M(4.0f));
        int M5 = ol.M(4.33f) + i4;
        RectF rectF = ol.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + ol.M(4.0f), ol.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), ld2Var.P1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !ld2Var.Rc && this.j == null && rectF.contains(motionEvent.getX(), ld2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !ld2Var.Rc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ja6 ja6Var = new ja6(ld2Var);
                this.i = ja6Var;
                ja6Var.d = new vc2(ld2Var, (byte) 0);
            }
            int M6 = (ol.M(10.0f) + M3) - this.o;
            int M7 = ol.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, eec.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof cec) || cec.h) && !ol.B1())) {
                                int action = motionEvent.getAction();
                                na6 na6Var = this.j;
                                if (action == 0) {
                                    if (na6Var == null || na6Var.i != characterStyleArr[0]) {
                                        this.i.l(na6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        rtb rtbVar = ld2Var.gc;
                                        float f7 = i6;
                                        float[] fArr = ld2.Md;
                                        na6 na6Var2 = new na6(characterStyle, rtbVar, f6, f7, 0);
                                        this.j = na6Var2;
                                        jg9 jg9Var = this.t;
                                        if (jg9Var != null) {
                                            na6Var2.d(wtb.p1(0.1f, jg9Var.h()));
                                        }
                                        try {
                                            ca6 b = this.j.b();
                                            int[] Z1 = ld2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    ld2Var.invalidate();
                                } else if (na6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = na6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        ld2Var.ib.L(ld2Var, characterStyle3, false);
                                        ld2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                } else {
                    ld2Var.i3(1);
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
                fd2 fd2Var2 = ld2Var.ib;
                if (fd2Var2 != null) {
                    fd2Var2.n0(ld2Var, (int) ((this.d.c / 2.0f) + ol.M(4.0f) + M4), M5);
                }
            } else if (this.v && !sd2Var.a3 && (fd2Var = ld2Var.ib) != null) {
                fd2Var.J0(ld2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ja6 ja6Var2 = this.i;
            if (ja6Var2 != null) {
                ja6Var2.e(true);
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
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        k87 k87Var = ld2Var.M;
        if (k87Var == null || k87Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (sd2Var.S2) {
                f = ol.S1(1.0f - f, f, sd2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ld2Var.getBackgroundDrawableRight();
            if (sd2Var != null) {
                f2 = sd2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (ld2Var.T5.O3() && !ld2Var.F6 && !ld2Var.K) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - ol.M(10 + i)) - ld2Var.getExtraTextX();
            n87 n87Var = ld2Var.L;
            if (n87Var != null && !n87Var.i) {
                i2 = (int) ld2Var.v3;
            } else if (ld2Var.T5.O3()) {
                i2 = ld2Var.getExtraTextX() + ol.M(12.0f) + ld2Var.Q6;
                if (ld2Var.T5.D == 19) {
                    i2 -= Math.max(0, (ol.M(14.0f) + (Math.max(ld2Var.a8, ld2Var.c8) + i2)) - ol.q.x);
                }
            } else {
                boolean z = ld2Var.F6;
                int i3 = ld2Var.Q6;
                if (z) {
                    M = ol.M(12.0f) + i3;
                    extraTextX = ld2Var.getExtraTextX();
                } else {
                    if (ld2Var.K) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = ol.M(f3) + i3;
                    extraTextX = ld2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + sd2Var.h0)) - ol.M(1.33f);
            int i4 = ld2Var.r0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (sd2Var.Y2) {
                i6 = ol.V1(sd2Var.L1, sd2Var.U2, i6);
            }
            if (this.n && ld2Var.getPrimaryMessageObject() != null) {
                boolean z2 = ld2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = sd2Var.a3;
            jg9 jg9Var = this.t;
            if (jg9Var == null) {
                jg9Var = new jg9(ld2Var);
                this.t = jg9Var;
            }
            int n = jg9Var.n(ld2Var.gc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            t51 t51Var = this.f;
            if (t51Var != null) {
                f4 = t51Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            mqb mqbVar = this.c;
            if (mqbVar != null) {
                mqbVar.c(ol.M(10.0f), ol.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (ol.M(10.0f) + this.c.c + ol.M(4.0f)), ol.M(4.33f), ol.M(10.0f) + M2 + this.d.c, ol.M(21.66f));
                    t51 t51Var2 = this.e;
                    if (t51Var2 != null) {
                        f5 = t51Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, ol.M(17.0f), ol.M(17.0f), this.t.g);
                    this.d.c(ol.M(5.0f) + M2, ol.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd2.c(android.graphics.Canvas):void");
    }
}
