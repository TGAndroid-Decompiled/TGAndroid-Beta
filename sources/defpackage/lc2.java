package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class lc2 {
    public final yc2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public lc2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        yc2 yc2Var = this.a;
        ArrayList arrayList = yc2Var.I5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) yc2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = yc2Var.getWidthForButtons();
                if (yc2Var.Q5.O3()) {
                    M = (yc2Var.getMeasuredWidth() - widthForButtons) - gl.M(10.0f);
                } else if (yc2Var.v2()) {
                    M = yc2Var.getCompactLeft();
                } else {
                    int i2 = yc2Var.N6;
                    if (yc2Var.C6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + gl.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    hp0 hp0Var = (hp0) arrayList.get(i3);
                    int M2 = (hp0Var.d + yc2Var.e7) - gl.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (hp0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (hp0Var.e * f3) + f4 && P1 >= M2 && P1 <= hp0Var.f + M2) {
                        yc2Var.N5 = i3;
                        yc2Var.r2();
                        if (hp0Var.s == null) {
                            rf0 Y = etb.Y(etb.v0(etb.ed, yc2Var.dc), 6, 6);
                            hp0Var.s = Y;
                            Y.setCallback(yc2Var);
                            rf0 rf0Var = hp0Var.s;
                            int i4 = ((int) (hp0Var.c * f3)) + M;
                            rf0Var.setBounds(i4, M2, ((int) (hp0Var.e * f3)) + i4, hp0Var.f + M2);
                        }
                        hp0Var.s.setHotspot(f2, P1);
                        hp0Var.s.setState(yc2Var.N2);
                        hp0Var.c(!hp0Var.m);
                        yc2Var.postDelayed(new yd(this, yc2Var.N5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (yc2Var.N5 != -1) {
                    yc2Var.playSoundEffect(0);
                    hp0 hp0Var2 = (hp0) arrayList.get(yc2Var.N5);
                    rf0 rf0Var2 = hp0Var2.s;
                    if (rf0Var2 != null) {
                        rf0Var2.setState(StateSet.NOTHING);
                    }
                    hp0Var2.c(false);
                    if (yc2Var.Q5.r1) {
                        Toast.makeText(yc2Var.getContext(), ue6.M0(2131748273, null), 1).show();
                    } else {
                        sc2 sc2Var = yc2Var.fb;
                        if (sc2Var != null && !hp0Var2.m) {
                            tq0 tq0Var = hp0Var2.j;
                            if (tq0Var != null) {
                                sc2Var.B1(yc2Var, tq0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = hp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    sc2Var.L0(yc2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    yc2Var.N5 = -1;
                    yc2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = yc2Var.N5) != -1) {
                hp0 hp0Var3 = (hp0) arrayList.get(i);
                rf0 rf0Var3 = hp0Var3.s;
                if (rf0Var3 != null) {
                    rf0Var3.setState(StateSet.NOTHING);
                }
                hp0Var3.c(false);
                yc2Var.N5 = -1;
                yc2Var.r2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.z77 r32, defpackage.dd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.c(z77, dd, int, boolean):void");
    }
}
