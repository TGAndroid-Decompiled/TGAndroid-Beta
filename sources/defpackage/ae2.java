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
    public dxb c;
    public dxb d;
    public b61 e;
    public b61 f;
    public StaticLayout g;
    public StaticLayout h;
    public rd6 i;
    public vd6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public yl9 t;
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
        rd2 rd2Var;
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new b61(yd2Var);
        }
        if (this.f == null) {
            b61 b61Var = new b61(yd2Var);
            this.f = b61Var;
            b61Var.f = new hd2(yd2Var, (byte) 0);
        }
        float backgroundDrawableRight = yd2Var.getBackgroundDrawableRight();
        if (fe2Var != null) {
            f = fe2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (yd2Var.T5.Y3() && !yd2Var.F6 && !yd2Var.J) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - bm.M(10 + i)) - yd2Var.getExtraTextX();
        ac7 ac7Var = yd2Var.K;
        if (ac7Var != null && !ac7Var.i) {
            i2 = (int) yd2Var.v3;
        } else {
            float f3 = 12.0f;
            if (yd2Var.T5.Y3()) {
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
        int R1 = (int) yd2Var.R1(motionEvent);
        int M4 = (int) (bm.M(10.0f) + M3 + this.c.c + bm.M(4.0f));
        int M5 = bm.M(4.33f) + i4;
        RectF rectF = bm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + bm.M(4.0f), bm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), yd2Var.R1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !yd2Var.cd && this.j == null && rectF.contains(motionEvent.getX(), yd2Var.R1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !yd2Var.cd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                rd6 rd6Var = new rd6(yd2Var);
                this.i = rd6Var;
                rd6Var.d = new hd2(yd2Var, (byte) 0);
            }
            int M6 = (bm.M(10.0f) + M3) - this.o;
            int M7 = bm.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && R1 >= M7 && x <= M6 + i5 && R1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = R1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, blc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof zkc) || zkc.h) && !bm.E1())) {
                                int action = motionEvent.getAction();
                                vd6 vd6Var = this.j;
                                if (action == 0) {
                                    if (vd6Var == null || vd6Var.i != characterStyleArr[0]) {
                                        this.i.l(vd6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        k0c k0cVar = yd2Var.ic;
                                        float f7 = i6;
                                        float[] fArr = yd2.ve;
                                        vd6 vd6Var2 = new vd6(characterStyle, k0cVar, f6, f7, 0);
                                        this.j = vd6Var2;
                                        yl9 yl9Var = this.t;
                                        if (yl9Var != null) {
                                            vd6Var2.d(p0c.p1(0.1f, yl9Var.h()));
                                        }
                                        try {
                                            kd6 b = this.j.b();
                                            int[] c2 = yd2.c2(spannable, this.j.i);
                                            b.d(this.g, c2[0], 0.0f);
                                            this.g.getSelectionPath(c2[0], c2[1], b);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    yd2Var.invalidate();
                                } else if (vd6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = vd6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        yd2Var.kb.O(yd2Var, characterStyle3, false);
                                        yd2Var.t3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                } else {
                    yd2Var.t3(1);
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
                rd2 rd2Var2 = yd2Var.kb;
                if (rd2Var2 != null) {
                    rd2Var2.s0(yd2Var, (int) ((this.d.c / 2.0f) + bm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !fe2Var.a3 && (rd2Var = yd2Var.kb) != null) {
                rd2Var.U0(yd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            rd6 rd6Var2 = this.i;
            if (rd6Var2 != null) {
                rd6Var2.e(true);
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
        xb7 xb7Var = yd2Var.L;
        if (xb7Var == null || xb7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (fe2Var.S2) {
                f = bm.V1(1.0f - f, f, fe2Var.L1);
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
            if (yd2Var.T5.Y3() && !yd2Var.F6 && !yd2Var.J) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - bm.M(10 + i)) - yd2Var.getExtraTextX();
            ac7 ac7Var = yd2Var.K;
            if (ac7Var != null && !ac7Var.i) {
                i2 = (int) yd2Var.v3;
            } else if (yd2Var.T5.Y3()) {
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
                i6 = bm.Y1(fe2Var.L1, fe2Var.U2, i6);
            }
            if (this.n && yd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = yd2Var.getPrimaryMessageObject().j3;
            }
            boolean z3 = fe2Var.a3;
            yl9 yl9Var = this.t;
            if (yl9Var == null) {
                yl9Var = new yl9(yd2Var);
                this.t = yl9Var;
            }
            int n = yl9Var.n(yd2Var.ic);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            b61 b61Var = this.f;
            if (b61Var != null) {
                f4 = b61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            dxb dxbVar = this.c;
            if (dxbVar != null) {
                dxbVar.c(bm.M(10.0f), bm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (bm.M(10.0f) + this.c.c + bm.M(4.0f)), bm.M(4.33f), bm.M(10.0f) + M2 + this.d.c, bm.M(21.66f));
                    b61 b61Var2 = this.e;
                    if (b61Var2 != null) {
                        f5 = b61Var2.a(0.1f);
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
