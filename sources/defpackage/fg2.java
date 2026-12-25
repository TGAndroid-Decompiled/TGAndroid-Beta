package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class fg2 {
    public final dg2 a;
    public boolean b;
    public t3c c;
    public t3c d;
    public t71 e;
    public t71 f;
    public StaticLayout g;
    public StaticLayout h;
    public qj6 i;
    public uj6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public sr9 t;
    public boolean u;
    public boolean v;

    public fg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        wf2 wf2Var;
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new t71(dg2Var);
        }
        if (this.f == null) {
            t71 t71Var = new t71(dg2Var);
            this.f = t71Var;
            t71Var.f = new lf2(dg2Var, (byte) 0);
        }
        float backgroundDrawableRight = dg2Var.getBackgroundDrawableRight();
        if (kg2Var != null) {
            f = kg2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (dg2Var.W5.a4() && !dg2Var.I6 && !dg2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - cn.M(10 + i)) - dg2Var.getExtraTextX();
        lh7 lh7Var = dg2Var.N;
        if (lh7Var != null && !lh7Var.i) {
            i2 = (int) dg2Var.y3;
        } else {
            float f3 = 12.0f;
            if (dg2Var.W5.a4()) {
                i2 = dg2Var.getExtraTextX() + cn.M(12.0f) + dg2Var.V6;
                if (dg2Var.W5.D == 19) {
                    i2 -= Math.max(0, (cn.M(14.0f) + (Math.max(dg2Var.f8, dg2Var.h8) + i2)) - cn.q.x);
                }
            } else {
                boolean z3 = dg2Var.I6;
                int i3 = dg2Var.V6;
                if (z3) {
                    M = cn.M(12.0f) + i3;
                    extraTextX = dg2Var.getExtraTextX();
                } else {
                    if (!dg2Var.M) {
                        f3 = 18.0f;
                    }
                    M = cn.M(f3) + i3;
                    extraTextX = dg2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + kg2Var.h0)) - cn.M(1.33f);
        int i4 = dg2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int S1 = (int) dg2Var.S1(motionEvent);
        int M4 = (int) (cn.M(10.0f) + M3 + this.c.c + cn.M(4.0f));
        int M5 = cn.M(4.33f) + i4;
        RectF rectF = cn.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + cn.M(4.0f), cn.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), dg2Var.S1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !dg2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), dg2Var.S1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !dg2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                qj6 qj6Var = new qj6(dg2Var);
                this.i = qj6Var;
                qj6Var.d = new lf2(dg2Var, (byte) 0);
            }
            int M6 = (cn.M(10.0f) + M3) - this.o;
            int M7 = cn.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && S1 >= M7 && x <= M6 + i5 && S1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = S1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bsc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof zrc) || zrc.h) && !cn.E1())) {
                                int action = motionEvent.getAction();
                                uj6 uj6Var = this.j;
                                if (action == 0) {
                                    if (uj6Var == null || uj6Var.i != characterStyleArr[0]) {
                                        this.i.l(uj6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        z6c z6cVar = dg2Var.pc;
                                        float f7 = i6;
                                        float[] fArr = dg2.Ee;
                                        uj6 uj6Var2 = new uj6(characterStyle, z6cVar, f6, f7, 0);
                                        this.j = uj6Var2;
                                        sr9 sr9Var = this.t;
                                        if (sr9Var != null) {
                                            uj6Var2.d(d7c.q1(0.1f, sr9Var.h()));
                                        }
                                        try {
                                            jj6 b = this.j.b();
                                            int[] c2 = dg2.c2(spannable, this.j.i);
                                            b.d(this.g, c2[0], 0.0f);
                                            this.g.getSelectionPath(c2[0], c2[1], b);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    dg2Var.invalidate();
                                } else if (uj6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = uj6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        dg2Var.rb.H(dg2Var, characterStyle3, false);
                                        dg2Var.u3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                } else {
                    dg2Var.u3(1);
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
                wf2 wf2Var2 = dg2Var.rb;
                if (wf2Var2 != null) {
                    wf2Var2.k0(dg2Var, (int) ((this.d.c / 2.0f) + cn.M(4.0f) + M4), M5);
                }
            } else if (this.v && !kg2Var.c3 && (wf2Var = dg2Var.rb) != null) {
                wf2Var.K0(dg2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            qj6 qj6Var2 = this.i;
            if (qj6Var2 != null) {
                qj6Var2.e(true);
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
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        ih7 ih7Var = dg2Var.O;
        if (ih7Var == null || ih7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (kg2Var.U2) {
                f = cn.V1(1.0f - f, f, kg2Var.N1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = dg2Var.getBackgroundDrawableRight();
            if (kg2Var != null) {
                f2 = kg2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (dg2Var.W5.a4() && !dg2Var.I6 && !dg2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - cn.M(10 + i)) - dg2Var.getExtraTextX();
            lh7 lh7Var = dg2Var.N;
            if (lh7Var != null && !lh7Var.i) {
                i2 = (int) dg2Var.y3;
            } else if (dg2Var.W5.a4()) {
                i2 = dg2Var.getExtraTextX() + cn.M(12.0f) + dg2Var.V6;
                if (dg2Var.W5.D == 19) {
                    i2 -= Math.max(0, (cn.M(14.0f) + (Math.max(dg2Var.f8, dg2Var.h8) + i2)) - cn.q.x);
                }
            } else {
                boolean z = dg2Var.I6;
                int i3 = dg2Var.V6;
                if (z) {
                    M = cn.M(12.0f) + i3;
                    extraTextX = dg2Var.getExtraTextX();
                } else {
                    if (dg2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = cn.M(f3) + i3;
                    extraTextX = dg2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + kg2Var.h0)) - cn.M(1.33f);
            int i4 = dg2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (kg2Var.a3) {
                i6 = cn.Y1(kg2Var.N1, kg2Var.W2, i6);
            }
            if (this.n && dg2Var.getPrimaryMessageObject() != null) {
                boolean z2 = dg2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = kg2Var.c3;
            sr9 sr9Var = this.t;
            if (sr9Var == null) {
                sr9Var = new sr9(dg2Var);
                this.t = sr9Var;
            }
            int n = sr9Var.n(dg2Var.pc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            t71 t71Var = this.f;
            if (t71Var != null) {
                f4 = t71Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            t3c t3cVar = this.c;
            if (t3cVar != null) {
                t3cVar.c(cn.M(10.0f), cn.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (cn.M(10.0f) + this.c.c + cn.M(4.0f)), cn.M(4.33f), cn.M(10.0f) + M2 + this.d.c, cn.M(21.66f));
                    t71 t71Var2 = this.e;
                    if (t71Var2 != null) {
                        f5 = t71Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cn.M(17.0f), cn.M(17.0f), this.t.g);
                    this.d.c(cn.M(5.0f) + M2, cn.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.c(android.graphics.Canvas):void");
    }
}
