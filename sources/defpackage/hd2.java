package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class hd2 {
    public final vd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public hd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        vd2 vd2Var = this.a;
        ArrayList arrayList = vd2Var.K5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) vd2Var.O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = vd2Var.getWidthForButtons();
                if (vd2Var.S5.P3()) {
                    M = (vd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
                } else if (vd2Var.t2()) {
                    M = vd2Var.getCompactLeft();
                } else {
                    int i2 = vd2Var.P6;
                    if (vd2Var.E6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + bm.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    eq0 eq0Var = (eq0) arrayList.get(i3);
                    int M2 = (eq0Var.d + vd2Var.g7) - bm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (eq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (eq0Var.e * f3) + f4 && O1 >= M2 && O1 <= eq0Var.f + M2) {
                        vd2Var.P5 = i3;
                        vd2Var.q2();
                        if (eq0Var.s == null) {
                            pg0 Y = nwb.Y(nwb.w0(nwb.ed, vd2Var.fc), 6, 6);
                            eq0Var.s = Y;
                            Y.setCallback(vd2Var);
                            pg0 pg0Var = eq0Var.s;
                            int i4 = ((int) (eq0Var.c * f3)) + M;
                            pg0Var.setBounds(i4, M2, ((int) (eq0Var.e * f3)) + i4, eq0Var.f + M2);
                        }
                        eq0Var.s.setHotspot(f2, O1);
                        eq0Var.s.setState(vd2Var.M2);
                        eq0Var.c(!eq0Var.m);
                        vd2Var.postDelayed(new be(this, vd2Var.P5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (vd2Var.P5 != -1) {
                    vd2Var.playSoundEffect(0);
                    eq0 eq0Var2 = (eq0) arrayList.get(vd2Var.P5);
                    pg0 pg0Var2 = eq0Var2.s;
                    if (pg0Var2 != null) {
                        pg0Var2.setState(StateSet.NOTHING);
                    }
                    eq0Var2.c(false);
                    if (vd2Var.S5.r1) {
                        Toast.makeText(vd2Var.getContext(), kh6.M0(2131748265, null), 1).show();
                    } else {
                        pd2 pd2Var = vd2Var.hb;
                        if (pd2Var != null && !eq0Var2.m) {
                            qr0 qr0Var = eq0Var2.j;
                            if (qr0Var != null) {
                                pd2Var.A1(vd2Var, qr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = eq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    pd2Var.J0(vd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    vd2Var.P5 = -1;
                    vd2Var.q2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = vd2Var.P5) != -1) {
                eq0 eq0Var3 = (eq0) arrayList.get(i);
                pg0 pg0Var3 = eq0Var3.s;
                if (pg0Var3 != null) {
                    pg0Var3.setState(StateSet.NOTHING);
                }
                eq0Var3.c(false);
                vd2Var.P5 = -1;
                vd2Var.q2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.pa7 r32, defpackage.qd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.c(pa7, qd, int, boolean):void");
    }
}
