package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class df2 {
    public final bf2 a;
    public boolean b;
    public y2c c;
    public y2c d;
    public v61 e;
    public v61 f;
    public StaticLayout g;
    public StaticLayout h;
    public ji6 i;
    public ni6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ar9 t;
    public boolean u;
    public boolean v;

    public df2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        ve2 ve2Var;
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new v61(bf2Var);
        }
        if (this.f == null) {
            v61 v61Var = new v61(bf2Var);
            this.f = v61Var;
            v61Var.f = new le2(bf2Var, (byte) 0);
        }
        float backgroundDrawableRight = bf2Var.getBackgroundDrawableRight();
        if (if2Var != null) {
            f = if2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (bf2Var.W5.T3() && !bf2Var.I6 && !bf2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - cm.M(10 + i)) - bf2Var.getExtraTextX();
        pg7 pg7Var = bf2Var.N;
        if (pg7Var != null && !pg7Var.i) {
            i2 = (int) bf2Var.y3;
        } else {
            float f3 = 12.0f;
            if (bf2Var.W5.T3()) {
                i2 = bf2Var.getExtraTextX() + cm.M(12.0f) + bf2Var.V6;
                if (bf2Var.W5.D == 19) {
                    i2 -= Math.max(0, (cm.M(14.0f) + (Math.max(bf2Var.f8, bf2Var.h8) + i2)) - cm.q.x);
                }
            } else {
                boolean z3 = bf2Var.I6;
                int i3 = bf2Var.V6;
                if (z3) {
                    M = cm.M(12.0f) + i3;
                    extraTextX = bf2Var.getExtraTextX();
                } else {
                    if (!bf2Var.M) {
                        f3 = 18.0f;
                    }
                    M = cm.M(f3) + i3;
                    extraTextX = bf2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + if2Var.h0)) - cm.M(1.33f);
        int i4 = bf2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) bf2Var.P1(motionEvent);
        int M4 = (int) (cm.M(10.0f) + M3 + this.c.c + cm.M(4.0f));
        int M5 = cm.M(4.33f) + i4;
        RectF rectF = cm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + cm.M(4.0f), cm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), bf2Var.P1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !bf2Var.cd && this.j == null && rectF.contains(motionEvent.getX(), bf2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !bf2Var.cd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ji6 ji6Var = new ji6(bf2Var);
                this.i = ji6Var;
                ji6Var.d = new le2(bf2Var, (byte) 0);
            }
            int M6 = (cm.M(10.0f) + M3) - this.o;
            int M7 = cm.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, crc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof arc) || arc.h) && !cm.D1())) {
                                int action = motionEvent.getAction();
                                ni6 ni6Var = this.j;
                                if (action == 0) {
                                    if (ni6Var == null || ni6Var.i != characterStyleArr[0]) {
                                        this.i.l(ni6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        f6c f6cVar = bf2Var.pc;
                                        float f7 = i6;
                                        float[] fArr = bf2.ne;
                                        ni6 ni6Var2 = new ni6(characterStyle, f6cVar, f6, f7, 0);
                                        this.j = ni6Var2;
                                        ar9 ar9Var = this.t;
                                        if (ar9Var != null) {
                                            ni6Var2.d(j6c.p1(0.1f, ar9Var.h()));
                                        }
                                        try {
                                            ci6 b = this.j.b();
                                            int[] Z1 = bf2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    bf2Var.invalidate();
                                } else if (ni6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ni6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        bf2Var.rb.J(bf2Var, characterStyle3, false);
                                        bf2Var.m3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                } else {
                    bf2Var.m3(1);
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
                ve2 ve2Var2 = bf2Var.rb;
                if (ve2Var2 != null) {
                    ve2Var2.l0(bf2Var, (int) ((this.d.c / 2.0f) + cm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !if2Var.a3 && (ve2Var = bf2Var.rb) != null) {
                ve2Var.L0(bf2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ji6 ji6Var2 = this.i;
            if (ji6Var2 != null) {
                ji6Var2.e(true);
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
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        mg7 mg7Var = bf2Var.O;
        if (mg7Var == null || mg7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (if2Var.S2) {
                f = cm.U1(1.0f - f, f, if2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = bf2Var.getBackgroundDrawableRight();
            if (if2Var != null) {
                f2 = if2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (bf2Var.W5.T3() && !bf2Var.I6 && !bf2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - cm.M(10 + i)) - bf2Var.getExtraTextX();
            pg7 pg7Var = bf2Var.N;
            if (pg7Var != null && !pg7Var.i) {
                i2 = (int) bf2Var.y3;
            } else if (bf2Var.W5.T3()) {
                i2 = bf2Var.getExtraTextX() + cm.M(12.0f) + bf2Var.V6;
                if (bf2Var.W5.D == 19) {
                    i2 -= Math.max(0, (cm.M(14.0f) + (Math.max(bf2Var.f8, bf2Var.h8) + i2)) - cm.q.x);
                }
            } else {
                boolean z = bf2Var.I6;
                int i3 = bf2Var.V6;
                if (z) {
                    M = cm.M(12.0f) + i3;
                    extraTextX = bf2Var.getExtraTextX();
                } else {
                    if (bf2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = cm.M(f3) + i3;
                    extraTextX = bf2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + if2Var.h0)) - cm.M(1.33f);
            int i4 = bf2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (if2Var.Y2) {
                i6 = cm.X1(if2Var.L1, if2Var.U2, i6);
            }
            if (this.n && bf2Var.getPrimaryMessageObject() != null) {
                boolean z2 = bf2Var.getPrimaryMessageObject().g3;
            }
            boolean z3 = if2Var.a3;
            ar9 ar9Var = this.t;
            if (ar9Var == null) {
                ar9Var = new ar9(bf2Var);
                this.t = ar9Var;
            }
            int n = ar9Var.n(bf2Var.pc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            v61 v61Var = this.f;
            if (v61Var != null) {
                f4 = v61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            y2c y2cVar = this.c;
            if (y2cVar != null) {
                y2cVar.c(cm.M(10.0f), cm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (cm.M(10.0f) + this.c.c + cm.M(4.0f)), cm.M(4.33f), cm.M(10.0f) + M2 + this.d.c, cm.M(21.66f));
                    v61 v61Var2 = this.e;
                    if (v61Var2 != null) {
                        f5 = v61Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cm.M(17.0f), cm.M(17.0f), this.t.g);
                    this.d.c(cm.M(5.0f) + M2, cm.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df2.c(android.graphics.Canvas):void");
    }
}
