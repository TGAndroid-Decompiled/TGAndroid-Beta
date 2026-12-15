package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kd2 {
    public final yd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public kd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        yd2 yd2Var = this.a;
        ArrayList arrayList = yd2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) yd2Var.O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = yd2Var.getWidthForButtons();
                if (yd2Var.T5.Q3()) {
                    M = (yd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
                } else if (yd2Var.v2()) {
                    M = yd2Var.getCompactLeft();
                } else {
                    int i2 = yd2Var.S6;
                    if (yd2Var.F6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + bm.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fq0 fq0Var = (fq0) arrayList.get(i3);
                    int M2 = (fq0Var.d + yd2Var.j7) - bm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (fq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (fq0Var.e * f3) + f4 && O1 >= M2 && O1 <= fq0Var.f + M2) {
                        yd2Var.Q5 = i3;
                        yd2Var.s2();
                        if (fq0Var.s == null) {
                            xv9 V = eyb.V(eyb.u0(eyb.Yc, yd2Var.ic), 6, 6);
                            fq0Var.s = V;
                            V.setCallback(yd2Var);
                            xv9 xv9Var = fq0Var.s;
                            int i4 = ((int) (fq0Var.c * f3)) + M;
                            xv9Var.setBounds(i4, M2, ((int) (fq0Var.e * f3)) + i4, fq0Var.f + M2);
                        }
                        fq0Var.s.setHotspot(f2, O1);
                        fq0Var.s.setState(yd2Var.N2);
                        fq0Var.c(!fq0Var.m);
                        yd2Var.postDelayed(new be(this, yd2Var.Q5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (yd2Var.Q5 != -1) {
                    yd2Var.playSoundEffect(0);
                    fq0 fq0Var2 = (fq0) arrayList.get(yd2Var.Q5);
                    xv9 xv9Var2 = fq0Var2.s;
                    if (xv9Var2 != null) {
                        xv9Var2.setState(StateSet.NOTHING);
                    }
                    fq0Var2.c(false);
                    if (yd2Var.T5.r1) {
                        Toast.makeText(yd2Var.getContext(), ii6.M0(2131748248, null), 1).show();
                    } else {
                        sd2 sd2Var = yd2Var.kb;
                        if (sd2Var != null && !fq0Var2.m) {
                            rr0 rr0Var = fq0Var2.j;
                            if (rr0Var != null) {
                                sd2Var.N1(yd2Var, rr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    sd2Var.Z0(yd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    yd2Var.Q5 = -1;
                    yd2Var.s2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = yd2Var.Q5) != -1) {
                fq0 fq0Var3 = (fq0) arrayList.get(i);
                xv9 xv9Var3 = fq0Var3.s;
                if (xv9Var3 != null) {
                    xv9Var3.setState(StateSet.NOTHING);
                }
                fq0Var3.c(false);
                yd2Var.Q5 = -1;
                yd2Var.s2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.bb7 r32, defpackage.qd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd2.c(bb7, qd, int, boolean):void");
    }
}
