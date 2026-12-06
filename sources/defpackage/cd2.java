package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cd2 {
    public final qd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public cd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        qd2 qd2Var = this.a;
        ArrayList arrayList = qd2Var.K5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) qd2Var.O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = qd2Var.getWidthForButtons();
                if (qd2Var.S5.P3()) {
                    M = (qd2Var.getMeasuredWidth() - widthForButtons) - ul.M(10.0f);
                } else if (qd2Var.t2()) {
                    M = qd2Var.getCompactLeft();
                } else {
                    int i2 = qd2Var.P6;
                    if (qd2Var.E6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + ul.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    zp0 zp0Var = (zp0) arrayList.get(i3);
                    int M2 = (zp0Var.d + qd2Var.g7) - ul.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (zp0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (zp0Var.e * f3) + f4 && O1 >= M2 && O1 <= zp0Var.f + M2) {
                        qd2Var.P5 = i3;
                        qd2Var.q2();
                        if (zp0Var.s == null) {
                            kg0 Y = svb.Y(svb.w0(svb.ed, qd2Var.fc), 6, 6);
                            zp0Var.s = Y;
                            Y.setCallback(qd2Var);
                            kg0 kg0Var = zp0Var.s;
                            int i4 = ((int) (zp0Var.c * f3)) + M;
                            kg0Var.setBounds(i4, M2, ((int) (zp0Var.e * f3)) + i4, zp0Var.f + M2);
                        }
                        zp0Var.s.setHotspot(f2, O1);
                        zp0Var.s.setState(qd2Var.M2);
                        zp0Var.c(!zp0Var.m);
                        qd2Var.postDelayed(new ne(this, qd2Var.P5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (qd2Var.P5 != -1) {
                    qd2Var.playSoundEffect(0);
                    zp0 zp0Var2 = (zp0) arrayList.get(qd2Var.P5);
                    kg0 kg0Var2 = zp0Var2.s;
                    if (kg0Var2 != null) {
                        kg0Var2.setState(StateSet.NOTHING);
                    }
                    zp0Var2.c(false);
                    if (qd2Var.S5.r1) {
                        Toast.makeText(qd2Var.getContext(), fg6.M0(2131748274, null), 1).show();
                    } else {
                        kd2 kd2Var = qd2Var.hb;
                        if (kd2Var != null && !zp0Var2.m) {
                            lr0 lr0Var = zp0Var2.j;
                            if (lr0Var != null) {
                                kd2Var.A1(qd2Var, lr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = zp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    kd2Var.H0(qd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    qd2Var.P5 = -1;
                    qd2Var.q2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = qd2Var.P5) != -1) {
                zp0 zp0Var3 = (zp0) arrayList.get(i);
                kg0 kg0Var3 = zp0Var3.s;
                if (kg0Var3 != null) {
                    kg0Var3.setState(StateSet.NOTHING);
                }
                zp0Var3.c(false);
                qd2Var.P5 = -1;
                qd2Var.q2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.k97 r32, defpackage.rd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.c(k97, rd, int, boolean):void");
    }
}
