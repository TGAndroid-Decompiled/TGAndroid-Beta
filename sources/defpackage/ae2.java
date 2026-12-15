package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class ae2 {
    public final yd2 a;
    public boolean b;
    public xub c;
    public xub d;
    public e61 e;
    public e61 f;
    public StaticLayout g;
    public StaticLayout h;
    public fd6 i;
    public jd6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ck9 t;
    public boolean u;
    public boolean v;

    public ae2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        sd2 sd2Var;
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new e61(yd2Var);
        }
        if (this.f == null) {
            e61 e61Var = new e61(yd2Var);
            this.f = e61Var;
            e61Var.f = new id2(yd2Var, (byte) 0);
        }
        float backgroundDrawableRight = yd2Var.getBackgroundDrawableRight();
        if (fe2Var != null) {
            f = fe2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (yd2Var.T5.Q3() && !yd2Var.F6 && !yd2Var.J) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - bm.M(10 + i)) - yd2Var.getExtraTextX();
        ya7 ya7Var = yd2Var.K;
        if (ya7Var != null && !ya7Var.i) {
            i2 = (int) yd2Var.v3;
        } else {
            float f3 = 12.0f;
            if (yd2Var.T5.Q3()) {
                i2 = yd2Var.getExtraTextX() + bm.M(12.0f) + yd2Var.S6;
                if (yd2Var.T5.D == 19) {
                    i2 -= Math.max(0, (bm.M(14.0f) + (Math.max(yd2Var.c8, yd2Var.e8) + i2)) - bm.q.x);
                }
            } else {
                boolean z3 = yd2Var.F6;
                int i3 = yd2Var.S6;
                if (z3) {
                    M = bm.M(12.0f) + i3;
                    extraTextX = yd2Var.getExtraTextX();
                } else {
                    if (!yd2Var.J) {
                        f3 = 18.0f;
                    }
                    M = bm.M(f3) + i3;
                    extraTextX = yd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + fe2Var.h0)) - bm.M(1.33f);
        int i4 = yd2Var.r0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int O1 = (int) yd2Var.O1(motionEvent);
        int M4 = (int) (bm.M(10.0f) + M3 + this.c.c + bm.M(4.0f));
        int M5 = bm.M(4.33f) + i4;
        RectF rectF = bm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + bm.M(4.0f), bm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), yd2Var.O1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !yd2Var.Vc && this.j == null && rectF.contains(motionEvent.getX(), yd2Var.O1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !yd2Var.Vc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                fd6 fd6Var = new fd6(yd2Var);
                this.i = fd6Var;
                fd6Var.d = new id2(yd2Var, (byte) 0);
            }
            int M6 = (bm.M(10.0f) + M3) - this.o;
            int M7 = bm.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nic.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof lic) || lic.h) && !bm.D1())) {
                                int action = motionEvent.getAction();
                                jd6 jd6Var = this.j;
                                if (action == 0) {
                                    if (jd6Var == null || jd6Var.i != characterStyleArr[0]) {
                                        this.i.l(jd6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        cyb cybVar = yd2Var.ic;
                                        float f7 = i6;
                                        float[] fArr = yd2.ge;
                                        jd6 jd6Var2 = new jd6(characterStyle, cybVar, f6, f7, 0);
                                        this.j = jd6Var2;
                                        ck9 ck9Var = this.t;
                                        if (ck9Var != null) {
                                            jd6Var2.d(gyb.p1(0.1f, ck9Var.h()));
                                        }
                                        try {
                                            yc6 b = this.j.b();
                                            int[] Y1 = yd2.Y1(spannable, this.j.i);
                                            b.d(this.g, Y1[0], 0.0f);
                                            this.g.getSelectionPath(Y1[0], Y1[1], b);
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    yd2Var.invalidate();
                                } else if (jd6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = jd6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        yd2Var.kb.Q(yd2Var, characterStyle3, false);
                                        yd2Var.k3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                } else {
                    yd2Var.k3(1);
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
                sd2 sd2Var2 = yd2Var.kb;
                if (sd2Var2 != null) {
                    sd2Var2.y0(yd2Var, (int) ((this.d.c / 2.0f) + bm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !fe2Var.a3 && (sd2Var = yd2Var.kb) != null) {
                sd2Var.a1(yd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            fd6 fd6Var2 = this.i;
            if (fd6Var2 != null) {
                fd6Var2.e(true);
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
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        va7 va7Var = yd2Var.L;
        if (va7Var == null || va7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (fe2Var.S2) {
                f = bm.U1(1.0f - f, f, fe2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = yd2Var.getBackgroundDrawableRight();
            if (fe2Var != null) {
                f2 = fe2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (yd2Var.T5.Q3() && !yd2Var.F6 && !yd2Var.J) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - bm.M(10 + i)) - yd2Var.getExtraTextX();
            ya7 ya7Var = yd2Var.K;
            if (ya7Var != null && !ya7Var.i) {
                i2 = (int) yd2Var.v3;
            } else if (yd2Var.T5.Q3()) {
                i2 = yd2Var.getExtraTextX() + bm.M(12.0f) + yd2Var.S6;
                if (yd2Var.T5.D == 19) {
                    i2 -= Math.max(0, (bm.M(14.0f) + (Math.max(yd2Var.c8, yd2Var.e8) + i2)) - bm.q.x);
                }
            } else {
                boolean z = yd2Var.F6;
                int i3 = yd2Var.S6;
                if (z) {
                    M = bm.M(12.0f) + i3;
                    extraTextX = yd2Var.getExtraTextX();
                } else {
                    if (yd2Var.J) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = bm.M(f3) + i3;
                    extraTextX = yd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + fe2Var.h0)) - bm.M(1.33f);
            int i4 = yd2Var.r0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (fe2Var.Y2) {
                i6 = bm.X1(fe2Var.L1, fe2Var.U2, i6);
            }
            if (this.n && yd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = yd2Var.getPrimaryMessageObject().d3;
            }
            boolean z3 = fe2Var.a3;
            ck9 ck9Var = this.t;
            if (ck9Var == null) {
                ck9Var = new ck9(yd2Var);
                this.t = ck9Var;
            }
            int n = ck9Var.n(yd2Var.ic);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            e61 e61Var = this.f;
            if (e61Var != null) {
                f4 = e61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            xub xubVar = this.c;
            if (xubVar != null) {
                xubVar.c(bm.M(10.0f), bm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (bm.M(10.0f) + this.c.c + bm.M(4.0f)), bm.M(4.33f), bm.M(10.0f) + M2 + this.d.c, bm.M(21.66f));
                    e61 e61Var2 = this.e;
                    if (e61Var2 != null) {
                        f5 = e61Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, bm.M(17.0f), bm.M(17.0f), this.t.g);
                    this.d.c(bm.M(5.0f) + M2, bm.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae2.c(android.graphics.Canvas):void");
    }
}
