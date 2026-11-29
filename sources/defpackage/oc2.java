package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class oc2 {
    public final bd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public oc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int L;
        bd2 bd2Var = this.a;
        ArrayList arrayList = bd2Var.I5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) bd2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = bd2Var.getWidthForButtons();
                if (bd2Var.Q5.O3()) {
                    L = (bd2Var.getMeasuredWidth() - widthForButtons) - hm.L(10.0f);
                } else if (bd2Var.v2()) {
                    L = bd2Var.getCompactLeft();
                } else {
                    int i2 = bd2Var.N6;
                    if (bd2Var.C6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    L = i2 + hm.L(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    wp0 wp0Var = (wp0) arrayList.get(i3);
                    int L2 = (wp0Var.d + bd2Var.e7) - hm.L(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (wp0Var.c * f3) + L;
                    if (f2 >= f4 && f2 <= (wp0Var.e * f3) + f4 && P1 >= L2 && P1 <= wp0Var.f + L2) {
                        bd2Var.N5 = i3;
                        bd2Var.r2();
                        if (wp0Var.s == null) {
                            hg0 Y = brb.Y(brb.v0(brb.ed, bd2Var.dc), 6, 6);
                            wp0Var.s = Y;
                            Y.setCallback(bd2Var);
                            hg0 hg0Var = wp0Var.s;
                            int i4 = ((int) (wp0Var.c * f3)) + L;
                            hg0Var.setBounds(i4, L2, ((int) (wp0Var.e * f3)) + i4, wp0Var.f + L2);
                        }
                        wp0Var.s.setHotspot(f2, P1);
                        wp0Var.s.setState(bd2Var.N2);
                        wp0Var.c(!wp0Var.m);
                        bd2Var.postDelayed(new ze(this, bd2Var.N5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (bd2Var.N5 != -1) {
                    bd2Var.playSoundEffect(0);
                    wp0 wp0Var2 = (wp0) arrayList.get(bd2Var.N5);
                    hg0 hg0Var2 = wp0Var2.s;
                    if (hg0Var2 != null) {
                        hg0Var2.setState(StateSet.NOTHING);
                    }
                    wp0Var2.c(false);
                    if (bd2Var.Q5.r1) {
                        Toast.makeText(bd2Var.getContext(), nd6.M0(2131748252, null), 1).show();
                    } else {
                        vc2 vc2Var = bd2Var.fb;
                        if (vc2Var != null && !wp0Var2.m) {
                            ir0 ir0Var = wp0Var2.j;
                            if (ir0Var != null) {
                                vc2Var.y1(bd2Var, ir0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = wp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    vc2Var.I0(bd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    bd2Var.N5 = -1;
                    bd2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = bd2Var.N5) != -1) {
                wp0 wp0Var3 = (wp0) arrayList.get(i);
                hg0 hg0Var3 = wp0Var3.s;
                if (hg0Var3 != null) {
                    hg0Var3.setState(StateSet.NOTHING);
                }
                wp0Var3.c(false);
                bd2Var.N5 = -1;
                bd2Var.r2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.s67 r32, defpackage.ee r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc2.c(s67, ee, int, boolean):void");
    }
}
