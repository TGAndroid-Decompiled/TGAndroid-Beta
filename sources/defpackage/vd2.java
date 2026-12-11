package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class vd2 {
    public final td2 a;
    public boolean b;
    public ysb c;
    public ysb d;
    public e61 e;
    public e61 f;
    public StaticLayout g;
    public StaticLayout h;
    public ec6 i;
    public ic6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ui9 t;
    public boolean u;
    public boolean v;

    public vd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        nd2 nd2Var;
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new e61(td2Var);
        }
        if (this.f == null) {
            e61 e61Var = new e61(td2Var);
            this.f = e61Var;
            e61Var.f = new dd2(td2Var, (byte) 0);
        }
        float backgroundDrawableRight = td2Var.getBackgroundDrawableRight();
        if (ae2Var != null) {
            f = ae2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (td2Var.S5.P3() && !td2Var.E6 && !td2Var.J) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - am.M(10 + i)) - td2Var.getExtraTextX();
        x97 x97Var = td2Var.K;
        if (x97Var != null && !x97Var.i) {
            i2 = (int) td2Var.u3;
        } else {
            float f3 = 12.0f;
            if (td2Var.S5.P3()) {
                i2 = td2Var.getExtraTextX() + am.M(12.0f) + td2Var.P6;
                if (td2Var.S5.D == 19) {
                    i2 -= Math.max(0, (am.M(14.0f) + (Math.max(td2Var.Z7, td2Var.b8) + i2)) - am.q.x);
                }
            } else {
                boolean z3 = td2Var.E6;
                int i3 = td2Var.P6;
                if (z3) {
                    M = am.M(12.0f) + i3;
                    extraTextX = td2Var.getExtraTextX();
                } else {
                    if (!td2Var.J) {
                        f3 = 18.0f;
                    }
                    M = am.M(f3) + i3;
                    extraTextX = td2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + ae2Var.h0)) - am.M(1.33f);
        int i4 = td2Var.q0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int R1 = (int) td2Var.R1(motionEvent);
        int M4 = (int) (am.M(10.0f) + M3 + this.c.c + am.M(4.0f));
        int M5 = am.M(4.33f) + i4;
        RectF rectF = am.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + am.M(4.0f), am.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), td2Var.R1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !td2Var.Sc && this.j == null && rectF.contains(motionEvent.getX(), td2Var.R1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !td2Var.Sc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ec6 ec6Var = new ec6(td2Var);
                this.i = ec6Var;
                ec6Var.d = new dd2(td2Var, (byte) 0);
            }
            int M6 = (am.M(10.0f) + M3) - this.o;
            int M7 = am.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, jgc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof hgc) || hgc.h) && !am.D1())) {
                                int action = motionEvent.getAction();
                                ic6 ic6Var = this.j;
                                if (action == 0) {
                                    if (ic6Var == null || ic6Var.i != characterStyleArr[0]) {
                                        this.i.l(ic6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        ewb ewbVar = td2Var.fc;
                                        float f7 = i6;
                                        float[] fArr = td2.Vd;
                                        ic6 ic6Var2 = new ic6(characterStyle, ewbVar, f6, f7, 0);
                                        this.j = ic6Var2;
                                        ui9 ui9Var = this.t;
                                        if (ui9Var != null) {
                                            ic6Var2.d(jwb.r1(0.1f, ui9Var.h()));
                                        }
                                        try {
                                            xb6 b = this.j.b();
                                            int[] b2 = td2.b2(spannable, this.j.i);
                                            b.d(this.g, b2[0], 0.0f);
                                            this.g.getSelectionPath(b2[0], b2[1], b);
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    td2Var.invalidate();
                                } else if (ic6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ic6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        td2Var.hb.L(td2Var, characterStyle3, false);
                                        td2Var.j3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                } else {
                    td2Var.j3(1);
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
                nd2 nd2Var2 = td2Var.hb;
                if (nd2Var2 != null) {
                    nd2Var2.m0(td2Var, (int) ((this.d.c / 2.0f) + am.M(4.0f) + M4), M5);
                }
            } else if (this.v && !ae2Var.a3 && (nd2Var = td2Var.hb) != null) {
                nd2Var.K0(td2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ec6 ec6Var2 = this.i;
            if (ec6Var2 != null) {
                ec6Var2.e(true);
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
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        u97 u97Var = td2Var.L;
        if (u97Var == null || u97Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (ae2Var.S2) {
                f = am.U1(1.0f - f, f, ae2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = td2Var.getBackgroundDrawableRight();
            if (ae2Var != null) {
                f2 = ae2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (td2Var.S5.P3() && !td2Var.E6 && !td2Var.J) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - am.M(10 + i)) - td2Var.getExtraTextX();
            x97 x97Var = td2Var.K;
            if (x97Var != null && !x97Var.i) {
                i2 = (int) td2Var.u3;
            } else if (td2Var.S5.P3()) {
                i2 = td2Var.getExtraTextX() + am.M(12.0f) + td2Var.P6;
                if (td2Var.S5.D == 19) {
                    i2 -= Math.max(0, (am.M(14.0f) + (Math.max(td2Var.Z7, td2Var.b8) + i2)) - am.q.x);
                }
            } else {
                boolean z = td2Var.E6;
                int i3 = td2Var.P6;
                if (z) {
                    M = am.M(12.0f) + i3;
                    extraTextX = td2Var.getExtraTextX();
                } else {
                    if (td2Var.J) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = am.M(f3) + i3;
                    extraTextX = td2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + ae2Var.h0)) - am.M(1.33f);
            int i4 = td2Var.q0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (ae2Var.Y2) {
                i6 = am.X1(ae2Var.L1, ae2Var.U2, i6);
            }
            if (this.n && td2Var.getPrimaryMessageObject() != null) {
                boolean z2 = td2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = ae2Var.a3;
            ui9 ui9Var = this.t;
            if (ui9Var == null) {
                ui9Var = new ui9(td2Var);
                this.t = ui9Var;
            }
            int n = ui9Var.n(td2Var.fc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = am.P;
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
            ysb ysbVar = this.c;
            if (ysbVar != null) {
                ysbVar.c(am.M(10.0f), am.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (am.M(10.0f) + this.c.c + am.M(4.0f)), am.M(4.33f), am.M(10.0f) + M2 + this.d.c, am.M(21.66f));
                    e61 e61Var2 = this.e;
                    if (e61Var2 != null) {
                        f5 = e61Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, am.M(17.0f), am.M(17.0f), this.t.g);
                    this.d.c(am.M(5.0f) + M2, am.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.c(android.graphics.Canvas):void");
    }
}
