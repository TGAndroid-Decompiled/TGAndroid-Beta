package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class qd2 {
    public final od2 a;
    public boolean b;
    public qfe c;
    public qfe d;
    public l61 e;
    public l61 f;
    public StaticLayout g;
    public StaticLayout h;
    public hd6 i;
    public ld6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ij9 t;
    public boolean u;
    public boolean v;

    public qd2(od2 od2Var) {
        this.a = od2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        hd2 hd2Var;
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new l61(od2Var);
        }
        if (this.f == null) {
            l61 l61Var = new l61(od2Var);
            this.f = l61Var;
            l61Var.f = new wc2(od2Var, (byte) 0);
        }
        float backgroundDrawableRight = od2Var.getBackgroundDrawableRight();
        if (vd2Var != null) {
            f = vd2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (od2Var.W5.b4() && !od2Var.I6 && !od2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - nm.M(10 + i)) - od2Var.getExtraTextX();
        ra7 ra7Var = od2Var.N;
        if (ra7Var != null && !ra7Var.i) {
            i2 = (int) od2Var.y3;
        } else {
            float f3 = 12.0f;
            if (od2Var.W5.b4()) {
                i2 = od2Var.getExtraTextX() + nm.M(12.0f) + od2Var.V6;
                if (od2Var.W5.D == 19) {
                    i2 -= Math.max(0, (nm.M(14.0f) + (Math.max(od2Var.f8, od2Var.h8) + i2)) - nm.q.x);
                }
            } else {
                boolean z3 = od2Var.I6;
                int i3 = od2Var.V6;
                if (z3) {
                    M = nm.M(12.0f) + i3;
                    extraTextX = od2Var.getExtraTextX();
                } else {
                    if (!od2Var.M) {
                        f3 = 18.0f;
                    }
                    M = nm.M(f3) + i3;
                    extraTextX = od2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + vd2Var.h0)) - nm.M(1.33f);
        int i4 = od2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int T1 = (int) od2Var.T1(motionEvent);
        int M4 = (int) (nm.M(10.0f) + M3 + this.c.c + nm.M(4.0f));
        int M5 = nm.M(4.33f) + i4;
        RectF rectF = nm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + nm.M(4.0f), nm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), od2Var.T1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !od2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), od2Var.T1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !od2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                hd6 hd6Var = new hd6(od2Var);
                this.i = hd6Var;
                hd6Var.d = new wc2(od2Var, (byte) 0);
            }
            int M6 = (nm.M(10.0f) + M3) - this.o;
            int M7 = nm.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && T1 >= M7 && x <= M6 + i5 && T1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = T1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, g3f.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof e3f) || e3f.h) && !nm.E1())) {
                                int action = motionEvent.getAction();
                                ld6 ld6Var = this.j;
                                if (action == 0) {
                                    if (ld6Var == null || ld6Var.i != characterStyleArr[0]) {
                                        this.i.l(ld6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        wie wieVar = od2Var.pc;
                                        float f7 = i6;
                                        float[] fArr = od2.Ee;
                                        ld6 ld6Var2 = new ld6(characterStyle, wieVar, f6, f7, 0);
                                        this.j = ld6Var2;
                                        ij9 ij9Var = this.t;
                                        if (ij9Var != null) {
                                            ld6Var2.d(aje.q1(0.1f, ij9Var.h()));
                                        }
                                        try {
                                            ad6 b = this.j.b();
                                            int[] d2 = od2.d2(spannable, this.j.i);
                                            b.d(this.g, d2[0], 0.0f);
                                            this.g.getSelectionPath(d2[0], d2[1], b);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    od2Var.invalidate();
                                } else if (ld6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ld6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        od2Var.rb.K(od2Var, characterStyle3, false);
                                        od2Var.v3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                } else {
                    od2Var.v3(1);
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
                hd2 hd2Var2 = od2Var.rb;
                if (hd2Var2 != null) {
                    hd2Var2.m0(od2Var, (int) ((this.d.c / 2.0f) + nm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !vd2Var.c3 && (hd2Var = od2Var.rb) != null) {
                hd2Var.S0(od2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            hd6 hd6Var2 = this.i;
            if (hd6Var2 != null) {
                hd6Var2.e(true);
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
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        oa7 oa7Var = od2Var.O;
        if (oa7Var == null || oa7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (vd2Var.U2) {
                f = nm.V1(1.0f - f, f, vd2Var.N1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = od2Var.getBackgroundDrawableRight();
            if (vd2Var != null) {
                f2 = vd2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (od2Var.W5.b4() && !od2Var.I6 && !od2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - nm.M(10 + i)) - od2Var.getExtraTextX();
            ra7 ra7Var = od2Var.N;
            if (ra7Var != null && !ra7Var.i) {
                i2 = (int) od2Var.y3;
            } else if (od2Var.W5.b4()) {
                i2 = od2Var.getExtraTextX() + nm.M(12.0f) + od2Var.V6;
                if (od2Var.W5.D == 19) {
                    i2 -= Math.max(0, (nm.M(14.0f) + (Math.max(od2Var.f8, od2Var.h8) + i2)) - nm.q.x);
                }
            } else {
                boolean z = od2Var.I6;
                int i3 = od2Var.V6;
                if (z) {
                    M = nm.M(12.0f) + i3;
                    extraTextX = od2Var.getExtraTextX();
                } else {
                    if (od2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = nm.M(f3) + i3;
                    extraTextX = od2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + vd2Var.h0)) - nm.M(1.33f);
            int i4 = od2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (vd2Var.a3) {
                i6 = nm.Y1(vd2Var.N1, vd2Var.W2, i6);
            }
            if (this.n && od2Var.getPrimaryMessageObject() != null) {
                boolean z2 = od2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = vd2Var.c3;
            ij9 ij9Var = this.t;
            if (ij9Var == null) {
                ij9Var = new ij9(od2Var);
                this.t = ij9Var;
            }
            int n = ij9Var.n(od2Var.pc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            l61 l61Var = this.f;
            if (l61Var != null) {
                f4 = l61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            qfe qfeVar = this.c;
            if (qfeVar != null) {
                qfeVar.c(nm.M(10.0f), nm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (nm.M(10.0f) + this.c.c + nm.M(4.0f)), nm.M(4.33f), nm.M(10.0f) + M2 + this.d.c, nm.M(21.66f));
                    l61 l61Var2 = this.e;
                    if (l61Var2 != null) {
                        f5 = l61Var2.a(0.1f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.c(android.graphics.Canvas):void");
    }
}
