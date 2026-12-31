package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class jc2 {
    public final hc2 a;
    public boolean b;
    public ore c;
    public ore d;
    public a61 e;
    public a61 f;
    public StaticLayout g;
    public StaticLayout h;
    public x96 i;
    public ba6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public pf9 t;
    public boolean u;
    public boolean v;

    public jc2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        ac2 ac2Var;
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new a61(hc2Var);
        }
        if (this.f == null) {
            a61 a61Var = new a61(hc2Var);
            this.f = a61Var;
            a61Var.f = new pb2(hc2Var, (byte) 0);
        }
        float backgroundDrawableRight = hc2Var.getBackgroundDrawableRight();
        if (nc2Var != null) {
            f = nc2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (hc2Var.W5.c4() && !hc2Var.I6 && !hc2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - pm.M(10 + i)) - hc2Var.getExtraTextX();
        u77 u77Var = hc2Var.N;
        if (u77Var != null && !u77Var.i) {
            i2 = (int) hc2Var.y3;
        } else {
            float f3 = 12.0f;
            if (hc2Var.W5.c4()) {
                i2 = hc2Var.getExtraTextX() + pm.M(12.0f) + hc2Var.V6;
                if (hc2Var.W5.D == 19) {
                    i2 -= Math.max(0, (pm.M(14.0f) + (Math.max(hc2Var.f8, hc2Var.h8) + i2)) - pm.q.x);
                }
            } else {
                boolean z3 = hc2Var.I6;
                int i3 = hc2Var.V6;
                if (z3) {
                    M = pm.M(12.0f) + i3;
                    extraTextX = hc2Var.getExtraTextX();
                } else {
                    if (!hc2Var.M) {
                        f3 = 18.0f;
                    }
                    M = pm.M(f3) + i3;
                    extraTextX = hc2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + nc2Var.h0)) - pm.M(1.33f);
        int i4 = hc2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int V1 = (int) hc2Var.V1(motionEvent);
        int M4 = (int) (pm.M(10.0f) + M3 + this.c.c + pm.M(4.0f));
        int M5 = pm.M(4.33f) + i4;
        RectF rectF = pm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + pm.M(4.0f), pm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), hc2Var.V1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !hc2Var.zd && this.j == null && rectF.contains(motionEvent.getX(), hc2Var.V1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !hc2Var.zd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                x96 x96Var = new x96(hc2Var);
                this.i = x96Var;
                x96Var.d = new pb2(hc2Var, (byte) 0);
            }
            int M6 = (pm.M(10.0f) + M3) - this.o;
            int M7 = pm.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && V1 >= M7 && x <= M6 + i5 && V1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = V1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, dff.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof bff) || bff.h) && !pm.E1())) {
                                int action = motionEvent.getAction();
                                ba6 ba6Var = this.j;
                                if (action == 0) {
                                    if (ba6Var == null || ba6Var.i != characterStyleArr[0]) {
                                        this.i.l(ba6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        wue wueVar = hc2Var.Dc;
                                        float f7 = i6;
                                        float[] fArr = hc2.Se;
                                        ba6 ba6Var2 = new ba6(characterStyle, wueVar, f6, f7, 0);
                                        this.j = ba6Var2;
                                        pf9 pf9Var = this.t;
                                        if (pf9Var != null) {
                                            ba6Var2.d(ave.q1(0.1f, pf9Var.h()));
                                        }
                                        try {
                                            q96 b = this.j.b();
                                            int[] f22 = hc2.f2(spannable, this.j.i);
                                            b.d(this.g, f22[0], 0.0f);
                                            this.g.getSelectionPath(f22[0], f22[1], b);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    hc2Var.invalidate();
                                } else if (ba6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ba6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        hc2Var.Eb.J(hc2Var, characterStyle3, false);
                                        hc2Var.x3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                } else {
                    hc2Var.x3(1);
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
                ac2 ac2Var2 = hc2Var.Eb;
                if (ac2Var2 != null) {
                    ac2Var2.m0(hc2Var, (int) ((this.d.c / 2.0f) + pm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !nc2Var.c3 && (ac2Var = hc2Var.Eb) != null) {
                ac2Var.N0(hc2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            x96 x96Var2 = this.i;
            if (x96Var2 != null) {
                x96Var2.e(true);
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
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        r77 r77Var = hc2Var.O;
        if (r77Var == null || r77Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (nc2Var.U2) {
                f = pm.V1(1.0f - f, f, nc2Var.N1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = hc2Var.getBackgroundDrawableRight();
            if (nc2Var != null) {
                f2 = nc2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (hc2Var.W5.c4() && !hc2Var.I6 && !hc2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - pm.M(10 + i)) - hc2Var.getExtraTextX();
            u77 u77Var = hc2Var.N;
            if (u77Var != null && !u77Var.i) {
                i2 = (int) hc2Var.y3;
            } else if (hc2Var.W5.c4()) {
                i2 = hc2Var.getExtraTextX() + pm.M(12.0f) + hc2Var.V6;
                if (hc2Var.W5.D == 19) {
                    i2 -= Math.max(0, (pm.M(14.0f) + (Math.max(hc2Var.f8, hc2Var.h8) + i2)) - pm.q.x);
                }
            } else {
                boolean z = hc2Var.I6;
                int i3 = hc2Var.V6;
                if (z) {
                    M = pm.M(12.0f) + i3;
                    extraTextX = hc2Var.getExtraTextX();
                } else {
                    if (hc2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = pm.M(f3) + i3;
                    extraTextX = hc2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + nc2Var.h0)) - pm.M(1.33f);
            int i4 = hc2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (nc2Var.a3) {
                i6 = pm.Y1(nc2Var.N1, nc2Var.W2, i6);
            }
            if (this.n && hc2Var.getPrimaryMessageObject() != null) {
                boolean z2 = hc2Var.getPrimaryMessageObject().l3;
            }
            boolean z3 = nc2Var.c3;
            pf9 pf9Var = this.t;
            if (pf9Var == null) {
                pf9Var = new pf9(hc2Var);
                this.t = pf9Var;
            }
            int n = pf9Var.n(hc2Var.Dc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            a61 a61Var = this.f;
            if (a61Var != null) {
                f4 = a61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            ore oreVar = this.c;
            if (oreVar != null) {
                oreVar.c(pm.M(10.0f), pm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (pm.M(10.0f) + this.c.c + pm.M(4.0f)), pm.M(4.33f), pm.M(10.0f) + M2 + this.d.c, pm.M(21.66f));
                    a61 a61Var2 = this.e;
                    if (a61Var2 != null) {
                        f5 = a61Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, pm.M(17.0f), pm.M(17.0f), this.t.g);
                    this.d.c(pm.M(5.0f) + M2, pm.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc2.c(android.graphics.Canvas):void");
    }
}
