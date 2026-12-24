package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class jd2 {
    public final yd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public jd2(yd2 yd2Var) {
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
            int R1 = (int) yd2Var.R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = yd2Var.getWidthForButtons();
                if (yd2Var.T5.Y3()) {
                    M = (yd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
                } else if (yd2Var.B2()) {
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
                    dq0 dq0Var = (dq0) arrayList.get(i3);
                    int M2 = (dq0Var.d + yd2Var.j7) - bm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (dq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (dq0Var.e * f3) + f4 && R1 >= M2 && R1 <= dq0Var.f + M2) {
                        yd2Var.Q5 = i3;
                        yd2Var.y2();
                        if (dq0Var.s == null) {
                            tx9 W = p0c.W(p0c.u0(p0c.Yc, yd2Var.ic), 6, 6);
                            dq0Var.s = W;
                            W.setCallback(yd2Var);
                            tx9 tx9Var = dq0Var.s;
                            int i4 = ((int) (dq0Var.c * f3)) + M;
                            tx9Var.setBounds(i4, M2, ((int) (dq0Var.e * f3)) + i4, dq0Var.f + M2);
                        }
                        dq0Var.s.setHotspot(f2, R1);
                        dq0Var.s.setState(yd2Var.N2);
                        dq0Var.c(!dq0Var.m);
                        yd2Var.postDelayed(new be(this, yd2Var.Q5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (yd2Var.Q5 != -1) {
                    yd2Var.playSoundEffect(0);
                    dq0 dq0Var2 = (dq0) arrayList.get(yd2Var.Q5);
                    tx9 tx9Var2 = dq0Var2.s;
                    if (tx9Var2 != null) {
                        tx9Var2.setState(StateSet.NOTHING);
                    }
                    dq0Var2.c(false);
                    if (yd2Var.T5.r1) {
                        Toast.makeText(yd2Var.getContext(), wi6.M0(2131748199, null), 1).show();
                    } else {
                        rd2 rd2Var = yd2Var.kb;
                        if (rd2Var != null && !dq0Var2.m) {
                            pr0 pr0Var = dq0Var2.j;
                            if (pr0Var != null) {
                                rd2Var.G1(yd2Var, pr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = dq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    rd2Var.R0(yd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    yd2Var.Q5 = -1;
                    yd2Var.y2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = yd2Var.Q5) != -1) {
                dq0 dq0Var3 = (dq0) arrayList.get(i);
                tx9 tx9Var3 = dq0Var3.s;
                if (tx9Var3 != null) {
                    tx9Var3.setState(StateSet.NOTHING);
                }
                dq0Var3.c(false);
                yd2Var.Q5 = -1;
                yd2Var.y2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.fc7 r32, defpackage.qd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd2.c(fc7, qd, int, boolean):void");
    }
}
