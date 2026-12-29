package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class rd2 {
    public final pd2 a;
    public boolean b;
    public mie c;
    public mie d;
    public m61 e;
    public m61 f;
    public StaticLayout g;
    public StaticLayout h;
    public ld6 i;
    public pd6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public al9 t;
    public boolean u;
    public boolean v;

    public rd2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        id2 id2Var;
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new m61(pd2Var);
        }
        if (this.f == null) {
            m61 m61Var = new m61(pd2Var);
            this.f = m61Var;
            m61Var.f = new xc2(pd2Var, (byte) 0);
        }
        float backgroundDrawableRight = pd2Var.getBackgroundDrawableRight();
        if (wd2Var != null) {
            f = wd2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (pd2Var.W5.c4() && !pd2Var.I6 && !pd2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - nm.M(10 + i)) - pd2Var.getExtraTextX();
        xb7 xb7Var = pd2Var.N;
        if (xb7Var != null && !xb7Var.i) {
            i2 = (int) pd2Var.y3;
        } else {
            float f3 = 12.0f;
            if (pd2Var.W5.c4()) {
                i2 = pd2Var.getExtraTextX() + nm.M(12.0f) + pd2Var.V6;
                if (pd2Var.W5.D == 19) {
                    i2 -= Math.max(0, (nm.M(14.0f) + (Math.max(pd2Var.f8, pd2Var.h8) + i2)) - nm.q.x);
                }
            } else {
                boolean z3 = pd2Var.I6;
                int i3 = pd2Var.V6;
                if (z3) {
                    M = nm.M(12.0f) + i3;
                    extraTextX = pd2Var.getExtraTextX();
                } else {
                    if (!pd2Var.M) {
                        f3 = 18.0f;
                    }
                    M = nm.M(f3) + i3;
                    extraTextX = pd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + wd2Var.h0)) - nm.M(1.33f);
        int i4 = pd2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int V1 = (int) pd2Var.V1(motionEvent);
        int M4 = (int) (nm.M(10.0f) + M3 + this.c.c + nm.M(4.0f));
        int M5 = nm.M(4.33f) + i4;
        RectF rectF = nm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + nm.M(4.0f), nm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), pd2Var.V1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !pd2Var.zd && this.j == null && rectF.contains(motionEvent.getX(), pd2Var.V1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !pd2Var.zd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ld6 ld6Var = new ld6(pd2Var);
                this.i = ld6Var;
                ld6Var.d = new xc2(pd2Var, (byte) 0);
            }
            int M6 = (nm.M(10.0f) + M3) - this.o;
            int M7 = nm.M(22.0f) + i4;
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, y6f.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof w6f) || w6f.h) && !nm.E1())) {
                                int action = motionEvent.getAction();
                                pd6 pd6Var = this.j;
                                if (action == 0) {
                                    if (pd6Var == null || pd6Var.i != characterStyleArr[0]) {
                                        this.i.l(pd6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        ule uleVar = pd2Var.Dc;
                                        float f7 = i6;
                                        float[] fArr = pd2.Se;
                                        pd6 pd6Var2 = new pd6(characterStyle, uleVar, f6, f7, 0);
                                        this.j = pd6Var2;
                                        al9 al9Var = this.t;
                                        if (al9Var != null) {
                                            pd6Var2.d(yle.q1(0.1f, al9Var.h()));
                                        }
                                        try {
                                            ed6 b = this.j.b();
                                            int[] f22 = pd2.f2(spannable, this.j.i);
                                            b.d(this.g, f22[0], 0.0f);
                                            this.g.getSelectionPath(f22[0], f22[1], b);
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    pd2Var.invalidate();
                                } else if (pd6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = pd6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        pd2Var.Eb.K(pd2Var, characterStyle3, false);
                                        pd2Var.x3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                } else {
                    pd2Var.x3(1);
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
                id2 id2Var2 = pd2Var.Eb;
                if (id2Var2 != null) {
                    id2Var2.l0(pd2Var, (int) ((this.d.c / 2.0f) + nm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !wd2Var.c3 && (id2Var = pd2Var.Eb) != null) {
                id2Var.S0(pd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ld6 ld6Var2 = this.i;
            if (ld6Var2 != null) {
                ld6Var2.e(true);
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
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        ub7 ub7Var = pd2Var.O;
        if (ub7Var == null || ub7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (wd2Var.U2) {
                f = nm.V1(1.0f - f, f, wd2Var.N1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = pd2Var.getBackgroundDrawableRight();
            if (wd2Var != null) {
                f2 = wd2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (pd2Var.W5.c4() && !pd2Var.I6 && !pd2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - nm.M(10 + i)) - pd2Var.getExtraTextX();
            xb7 xb7Var = pd2Var.N;
            if (xb7Var != null && !xb7Var.i) {
                i2 = (int) pd2Var.y3;
            } else if (pd2Var.W5.c4()) {
                i2 = pd2Var.getExtraTextX() + nm.M(12.0f) + pd2Var.V6;
                if (pd2Var.W5.D == 19) {
                    i2 -= Math.max(0, (nm.M(14.0f) + (Math.max(pd2Var.f8, pd2Var.h8) + i2)) - nm.q.x);
                }
            } else {
                boolean z = pd2Var.I6;
                int i3 = pd2Var.V6;
                if (z) {
                    M = nm.M(12.0f) + i3;
                    extraTextX = pd2Var.getExtraTextX();
                } else {
                    if (pd2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = nm.M(f3) + i3;
                    extraTextX = pd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + wd2Var.h0)) - nm.M(1.33f);
            int i4 = pd2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (wd2Var.a3) {
                i6 = nm.Y1(wd2Var.N1, wd2Var.W2, i6);
            }
            if (this.n && pd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = pd2Var.getPrimaryMessageObject().l3;
            }
            boolean z3 = wd2Var.c3;
            al9 al9Var = this.t;
            if (al9Var == null) {
                al9Var = new al9(pd2Var);
                this.t = al9Var;
            }
            int n = al9Var.n(pd2Var.Dc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            m61 m61Var = this.f;
            if (m61Var != null) {
                f4 = m61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            mie mieVar = this.c;
            if (mieVar != null) {
                mieVar.c(nm.M(10.0f), nm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (nm.M(10.0f) + this.c.c + nm.M(4.0f)), nm.M(4.33f), nm.M(10.0f) + M2 + this.d.c, nm.M(21.66f));
                    m61 m61Var2 = this.e;
                    if (m61Var2 != null) {
                        f5 = m61Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, nm.M(17.0f), nm.M(17.0f), this.t.g);
                    this.d.c(nm.M(5.0f) + M2, nm.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.c(android.graphics.Canvas):void");
    }
}
