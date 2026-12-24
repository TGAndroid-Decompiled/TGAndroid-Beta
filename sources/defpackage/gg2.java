package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class gg2 {
    public final eg2 a;
    public boolean b;
    public z4c c;
    public z4c d;
    public v71 e;
    public v71 f;
    public StaticLayout g;
    public StaticLayout h;
    public sj6 i;
    public wj6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ss9 t;
    public boolean u;
    public boolean v;

    public gg2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        xf2 xf2Var;
        eg2 eg2Var = this.a;
        lg2 lg2Var = eg2Var.Hb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new v71(eg2Var);
        }
        if (this.f == null) {
            v71 v71Var = new v71(eg2Var);
            this.f = v71Var;
            v71Var.f = new mf2(eg2Var, (byte) 0);
        }
        float backgroundDrawableRight = eg2Var.getBackgroundDrawableRight();
        if (lg2Var != null) {
            f = lg2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (eg2Var.W5.a4() && !eg2Var.I6 && !eg2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - cn.M(10 + i)) - eg2Var.getExtraTextX();
        ai7 ai7Var = eg2Var.N;
        if (ai7Var != null && !ai7Var.i) {
            i2 = (int) eg2Var.y3;
        } else {
            float f3 = 12.0f;
            if (eg2Var.W5.a4()) {
                i2 = eg2Var.getExtraTextX() + cn.M(12.0f) + eg2Var.V6;
                if (eg2Var.W5.D == 19) {
                    i2 -= Math.max(0, (cn.M(14.0f) + (Math.max(eg2Var.f8, eg2Var.h8) + i2)) - cn.q.x);
                }
            } else {
                boolean z3 = eg2Var.I6;
                int i3 = eg2Var.V6;
                if (z3) {
                    M = cn.M(12.0f) + i3;
                    extraTextX = eg2Var.getExtraTextX();
                } else {
                    if (!eg2Var.M) {
                        f3 = 18.0f;
                    }
                    M = cn.M(f3) + i3;
                    extraTextX = eg2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + lg2Var.h0)) - cn.M(1.33f);
        int i4 = eg2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int S1 = (int) eg2Var.S1(motionEvent);
        int M4 = (int) (cn.M(10.0f) + M3 + this.c.c + cn.M(4.0f));
        int M5 = cn.M(4.33f) + i4;
        RectF rectF = cn.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + cn.M(4.0f), cn.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), eg2Var.S1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !eg2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), eg2Var.S1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !eg2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                sj6 sj6Var = new sj6(eg2Var);
                this.i = sj6Var;
                sj6Var.d = new mf2(eg2Var, (byte) 0);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ktc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof itc) || itc.h) && !cn.E1())) {
                                int action = motionEvent.getAction();
                                wj6 wj6Var = this.j;
                                if (action == 0) {
                                    if (wj6Var == null || wj6Var.i != characterStyleArr[0]) {
                                        this.i.l(wj6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        h8c h8cVar = eg2Var.pc;
                                        float f7 = i6;
                                        float[] fArr = eg2.Ee;
                                        wj6 wj6Var2 = new wj6(characterStyle, h8cVar, f6, f7, 0);
                                        this.j = wj6Var2;
                                        ss9 ss9Var = this.t;
                                        if (ss9Var != null) {
                                            wj6Var2.d(l8c.q1(0.1f, ss9Var.h()));
                                        }
                                        try {
                                            lj6 b = this.j.b();
                                            int[] c2 = eg2.c2(spannable, this.j.i);
                                            b.d(this.g, c2[0], 0.0f);
                                            this.g.getSelectionPath(c2[0], c2[1], b);
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    eg2Var.invalidate();
                                } else if (wj6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = wj6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        eg2Var.rb.H(eg2Var, characterStyle3, false);
                                        eg2Var.u3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                } else {
                    eg2Var.u3(1);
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
                xf2 xf2Var2 = eg2Var.rb;
                if (xf2Var2 != null) {
                    xf2Var2.l0(eg2Var, (int) ((this.d.c / 2.0f) + cn.M(4.0f) + M4), M5);
                }
            } else if (this.v && !lg2Var.c3 && (xf2Var = eg2Var.rb) != null) {
                xf2Var.L0(eg2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            sj6 sj6Var2 = this.i;
            if (sj6Var2 != null) {
                sj6Var2.e(true);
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
        eg2 eg2Var = this.a;
        lg2 lg2Var = eg2Var.Hb;
        xh7 xh7Var = eg2Var.O;
        if (xh7Var == null || xh7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (lg2Var.U2) {
                f = cn.V1(1.0f - f, f, lg2Var.N1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = eg2Var.getBackgroundDrawableRight();
            if (lg2Var != null) {
                f2 = lg2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (eg2Var.W5.a4() && !eg2Var.I6 && !eg2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - cn.M(10 + i)) - eg2Var.getExtraTextX();
            ai7 ai7Var = eg2Var.N;
            if (ai7Var != null && !ai7Var.i) {
                i2 = (int) eg2Var.y3;
            } else if (eg2Var.W5.a4()) {
                i2 = eg2Var.getExtraTextX() + cn.M(12.0f) + eg2Var.V6;
                if (eg2Var.W5.D == 19) {
                    i2 -= Math.max(0, (cn.M(14.0f) + (Math.max(eg2Var.f8, eg2Var.h8) + i2)) - cn.q.x);
                }
            } else {
                boolean z = eg2Var.I6;
                int i3 = eg2Var.V6;
                if (z) {
                    M = cn.M(12.0f) + i3;
                    extraTextX = eg2Var.getExtraTextX();
                } else {
                    if (eg2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = cn.M(f3) + i3;
                    extraTextX = eg2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + lg2Var.h0)) - cn.M(1.33f);
            int i4 = eg2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (lg2Var.a3) {
                i6 = cn.Y1(lg2Var.N1, lg2Var.W2, i6);
            }
            if (this.n && eg2Var.getPrimaryMessageObject() != null) {
                boolean z2 = eg2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = lg2Var.c3;
            ss9 ss9Var = this.t;
            if (ss9Var == null) {
                ss9Var = new ss9(eg2Var);
                this.t = ss9Var;
            }
            int n = ss9Var.n(eg2Var.pc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            v71 v71Var = this.f;
            if (v71Var != null) {
                f4 = v71Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            z4c z4cVar = this.c;
            if (z4cVar != null) {
                z4cVar.c(cn.M(10.0f), cn.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (cn.M(10.0f) + this.c.c + cn.M(4.0f)), cn.M(4.33f), cn.M(10.0f) + M2 + this.d.c, cn.M(21.66f));
                    v71 v71Var2 = this.e;
                    if (v71Var2 != null) {
                        f5 = v71Var2.a(0.1f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.c(android.graphics.Canvas):void");
    }
}
