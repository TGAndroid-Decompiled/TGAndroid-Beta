package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class od2 {
    public final md2 a;
    public boolean b;
    public nqb c;
    public nqb d;
    public u51 e;
    public u51 f;
    public StaticLayout g;
    public StaticLayout h;
    public la6 i;
    public pa6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public kg9 t;
    public boolean u;
    public boolean v;

    public od2(md2 md2Var) {
        this.a = md2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        gd2 gd2Var;
        md2 md2Var = this.a;
        td2 td2Var = md2Var.yb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new u51(md2Var);
        }
        if (this.f == null) {
            u51 u51Var = new u51(md2Var);
            this.f = u51Var;
            u51Var.f = new wc2(md2Var, (byte) 0);
        }
        float backgroundDrawableRight = md2Var.getBackgroundDrawableRight();
        if (td2Var != null) {
            f = td2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (md2Var.T5.P3() && !md2Var.F6 && !md2Var.K) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - pl.M(10 + i)) - md2Var.getExtraTextX();
        p87 p87Var = md2Var.L;
        if (p87Var != null && !p87Var.i) {
            i2 = (int) md2Var.v3;
        } else {
            float f3 = 12.0f;
            if (md2Var.T5.P3()) {
                i2 = md2Var.getExtraTextX() + pl.M(12.0f) + md2Var.Q6;
                if (md2Var.T5.D == 19) {
                    i2 -= Math.max(0, (pl.M(14.0f) + (Math.max(md2Var.a8, md2Var.c8) + i2)) - pl.q.x);
                }
            } else {
                boolean z3 = md2Var.F6;
                int i3 = md2Var.Q6;
                if (z3) {
                    M = pl.M(12.0f) + i3;
                    extraTextX = md2Var.getExtraTextX();
                } else {
                    if (!md2Var.K) {
                        f3 = 18.0f;
                    }
                    M = pl.M(f3) + i3;
                    extraTextX = md2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + td2Var.h0)) - pl.M(1.33f);
        int i4 = md2Var.r0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int P1 = (int) md2Var.P1(motionEvent);
        int M4 = (int) (pl.M(10.0f) + M3 + this.c.c + pl.M(4.0f));
        int M5 = pl.M(4.33f) + i4;
        RectF rectF = pl.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + pl.M(4.0f), pl.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), md2Var.P1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !md2Var.Rc && this.j == null && rectF.contains(motionEvent.getX(), md2Var.P1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !md2Var.Rc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                la6 la6Var = new la6(md2Var);
                this.i = la6Var;
                la6Var.d = new wc2(md2Var, (byte) 0);
            }
            int M6 = (pl.M(10.0f) + M3) - this.o;
            int M7 = pl.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, fec.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof dec) || dec.h) && !pl.C1())) {
                                int action = motionEvent.getAction();
                                pa6 pa6Var = this.j;
                                if (action == 0) {
                                    if (pa6Var == null || pa6Var.i != characterStyleArr[0]) {
                                        this.i.l(pa6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        stb stbVar = md2Var.gc;
                                        float f7 = i6;
                                        float[] fArr = md2.Md;
                                        pa6 pa6Var2 = new pa6(characterStyle, stbVar, f6, f7, 0);
                                        this.j = pa6Var2;
                                        kg9 kg9Var = this.t;
                                        if (kg9Var != null) {
                                            pa6Var2.d(wtb.p1(0.1f, kg9Var.h()));
                                        }
                                        try {
                                            ea6 b = this.j.b();
                                            int[] Z1 = md2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    md2Var.invalidate();
                                } else if (pa6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = pa6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        md2Var.ib.L(md2Var, characterStyle3, false);
                                        md2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                } else {
                    md2Var.i3(1);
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
                gd2 gd2Var2 = md2Var.ib;
                if (gd2Var2 != null) {
                    gd2Var2.n0(md2Var, (int) ((this.d.c / 2.0f) + pl.M(4.0f) + M4), M5);
                }
            } else if (this.v && !td2Var.a3 && (gd2Var = md2Var.ib) != null) {
                gd2Var.J0(md2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            la6 la6Var2 = this.i;
            if (la6Var2 != null) {
                la6Var2.e(true);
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
        md2 md2Var = this.a;
        td2 td2Var = md2Var.yb;
        m87 m87Var = md2Var.M;
        if (m87Var == null || m87Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (td2Var.S2) {
                f = pl.T1(1.0f - f, f, td2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = md2Var.getBackgroundDrawableRight();
            if (td2Var != null) {
                f2 = td2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (md2Var.T5.P3() && !md2Var.F6 && !md2Var.K) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - pl.M(10 + i)) - md2Var.getExtraTextX();
            p87 p87Var = md2Var.L;
            if (p87Var != null && !p87Var.i) {
                i2 = (int) md2Var.v3;
            } else if (md2Var.T5.P3()) {
                i2 = md2Var.getExtraTextX() + pl.M(12.0f) + md2Var.Q6;
                if (md2Var.T5.D == 19) {
                    i2 -= Math.max(0, (pl.M(14.0f) + (Math.max(md2Var.a8, md2Var.c8) + i2)) - pl.q.x);
                }
            } else {
                boolean z = md2Var.F6;
                int i3 = md2Var.Q6;
                if (z) {
                    M = pl.M(12.0f) + i3;
                    extraTextX = md2Var.getExtraTextX();
                } else {
                    if (md2Var.K) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = pl.M(f3) + i3;
                    extraTextX = md2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + td2Var.h0)) - pl.M(1.33f);
            int i4 = md2Var.r0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (td2Var.Y2) {
                i6 = pl.W1(td2Var.L1, td2Var.U2, i6);
            }
            if (this.n && md2Var.getPrimaryMessageObject() != null) {
                boolean z2 = md2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = td2Var.a3;
            kg9 kg9Var = this.t;
            if (kg9Var == null) {
                kg9Var = new kg9(md2Var);
                this.t = kg9Var;
            }
            int n = kg9Var.n(md2Var.gc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            u51 u51Var = this.f;
            if (u51Var != null) {
                f4 = u51Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            nqb nqbVar = this.c;
            if (nqbVar != null) {
                nqbVar.c(pl.M(10.0f), pl.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (pl.M(10.0f) + this.c.c + pl.M(4.0f)), pl.M(4.33f), pl.M(10.0f) + M2 + this.d.c, pl.M(21.66f));
                    u51 u51Var2 = this.e;
                    if (u51Var2 != null) {
                        f5 = u51Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, pl.M(17.0f), pl.M(17.0f), this.t.g);
                    this.d.c(pl.M(5.0f) + M2, pl.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.c(android.graphics.Canvas):void");
    }
}
