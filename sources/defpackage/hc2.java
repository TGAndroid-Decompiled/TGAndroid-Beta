package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class hc2 {
    public final fc2 a;
    public boolean b;
    public mob c;
    public mob d;
    public w41 e;
    public w41 f;
    public StaticLayout g;
    public StaticLayout h;
    public s86 i;
    public w86 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public qe9 t;
    public boolean u;
    public boolean v;

    public hc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        zb2 zb2Var;
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new w41(fc2Var);
        }
        if (this.f == null) {
            w41 w41Var = new w41(fc2Var);
            this.f = w41Var;
            w41Var.f = new qb2(fc2Var, (byte) 0);
        }
        float backgroundDrawableRight = fc2Var.getBackgroundDrawableRight();
        if (mc2Var != null) {
            f = mc2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (fc2Var.Q5.O3() && !fc2Var.C6 && !fc2Var.K) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - hl.M(10 + i)) - fc2Var.getExtraTextX();
        v67 v67Var = fc2Var.L;
        if (v67Var != null && !v67Var.i) {
            i2 = (int) fc2Var.s3;
        } else {
            float f3 = 12.0f;
            if (fc2Var.Q5.O3()) {
                i2 = fc2Var.getExtraTextX() + hl.M(12.0f) + fc2Var.N6;
                if (fc2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (hl.M(14.0f) + (Math.max(fc2Var.X7, fc2Var.Z7) + i2)) - hl.q.x);
                }
            } else {
                boolean z3 = fc2Var.C6;
                int i3 = fc2Var.N6;
                if (z3) {
                    M = hl.M(12.0f) + i3;
                    extraTextX = fc2Var.getExtraTextX();
                } else {
                    if (!fc2Var.K) {
                        f3 = 18.0f;
                    }
                    M = hl.M(f3) + i3;
                    extraTextX = fc2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + mc2Var.h0)) - hl.M(1.33f);
        int i4 = fc2Var.r0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) fc2Var.P1(motionEvent);
        int M4 = (int) (hl.M(10.0f) + M3 + this.c.c + hl.M(4.0f));
        int M5 = hl.M(4.33f) + i4;
        RectF rectF = hl.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + hl.M(4.0f), hl.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), fc2Var.P1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !fc2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), fc2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !fc2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                s86 s86Var = new s86(fc2Var);
                this.i = s86Var;
                s86Var.d = new qb2(fc2Var, (byte) 0);
            }
            int M6 = (hl.M(10.0f) + M3) - this.o;
            int M7 = hl.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, dcc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof bcc) || bcc.h) && !hl.B1())) {
                                int action = motionEvent.getAction();
                                w86 w86Var = this.j;
                                if (action == 0) {
                                    if (w86Var == null || w86Var.i != characterStyleArr[0]) {
                                        this.i.l(w86Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        trb trbVar = fc2Var.dc;
                                        float f7 = i6;
                                        float[] fArr = fc2.Jd;
                                        w86 w86Var2 = new w86(characterStyle, trbVar, f6, f7, 0);
                                        this.j = w86Var2;
                                        qe9 qe9Var = this.t;
                                        if (qe9Var != null) {
                                            w86Var2.d(xrb.p1(0.1f, qe9Var.h()));
                                        }
                                        try {
                                            l86 b = this.j.b();
                                            int[] Z1 = fc2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    fc2Var.invalidate();
                                } else if (w86Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = w86Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        fc2Var.fb.L(fc2Var, characterStyle3, false);
                                        fc2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                } else {
                    fc2Var.i3(1);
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
                zb2 zb2Var2 = fc2Var.fb;
                if (zb2Var2 != null) {
                    zb2Var2.n0(fc2Var, (int) ((this.d.c / 2.0f) + hl.M(4.0f) + M4), M5);
                }
            } else if (this.v && !mc2Var.a3 && (zb2Var = fc2Var.fb) != null) {
                zb2Var.J0(fc2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            s86 s86Var2 = this.i;
            if (s86Var2 != null) {
                s86Var2.e(true);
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
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        s67 s67Var = fc2Var.M;
        if (s67Var == null || s67Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (mc2Var.S2) {
                f = hl.S1(1.0f - f, f, mc2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = fc2Var.getBackgroundDrawableRight();
            if (mc2Var != null) {
                f2 = mc2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (fc2Var.Q5.O3() && !fc2Var.C6 && !fc2Var.K) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - hl.M(10 + i)) - fc2Var.getExtraTextX();
            v67 v67Var = fc2Var.L;
            if (v67Var != null && !v67Var.i) {
                i2 = (int) fc2Var.s3;
            } else if (fc2Var.Q5.O3()) {
                i2 = fc2Var.getExtraTextX() + hl.M(12.0f) + fc2Var.N6;
                if (fc2Var.Q5.D == 19) {
                    i2 -= Math.max(0, (hl.M(14.0f) + (Math.max(fc2Var.X7, fc2Var.Z7) + i2)) - hl.q.x);
                }
            } else {
                boolean z = fc2Var.C6;
                int i3 = fc2Var.N6;
                if (z) {
                    M = hl.M(12.0f) + i3;
                    extraTextX = fc2Var.getExtraTextX();
                } else {
                    if (fc2Var.K) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = hl.M(f3) + i3;
                    extraTextX = fc2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + mc2Var.h0)) - hl.M(1.33f);
            int i4 = fc2Var.r0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (mc2Var.Y2) {
                i6 = hl.V1(mc2Var.L1, mc2Var.U2, i6);
            }
            if (this.n && fc2Var.getPrimaryMessageObject() != null) {
                boolean z2 = fc2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = mc2Var.a3;
            qe9 qe9Var = this.t;
            if (qe9Var == null) {
                qe9Var = new qe9(fc2Var);
                this.t = qe9Var;
            }
            int n = qe9Var.n(fc2Var.dc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = hl.P;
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
            mob mobVar = this.c;
            if (mobVar != null) {
                mobVar.c(hl.M(10.0f), hl.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (hl.M(10.0f) + this.c.c + hl.M(4.0f)), hl.M(4.33f), hl.M(10.0f) + M2 + this.d.c, hl.M(21.66f));
                    w41 w41Var2 = this.e;
                    if (w41Var2 != null) {
                        f5 = w41Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, hl.M(17.0f), hl.M(17.0f), this.t.g);
                    this.d.c(hl.M(5.0f) + M2, hl.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.c(android.graphics.Canvas):void");
    }
}
