package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class rb2 {
    public final hc2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public rb2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        hc2 hc2Var = this.a;
        ArrayList arrayList = hc2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) hc2Var.V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = hc2Var.getWidthForButtons();
                if (hc2Var.W5.c4()) {
                    M = (hc2Var.getMeasuredWidth() - widthForButtons) - pm.M(10.0f);
                } else if (hc2Var.E2()) {
                    M = hc2Var.getCompactLeft();
                } else {
                    int i2 = hc2Var.V6;
                    if (hc2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + pm.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    kq0 kq0Var = (kq0) arrayList.get(i3);
                    int M2 = (kq0Var.d + hc2Var.m7) - pm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (kq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (kq0Var.e * f3) + f4 && V1 >= M2 && V1 <= kq0Var.f + M2) {
                        hc2Var.T5 = i3;
                        hc2Var.B2();
                        if (kq0Var.s == null) {
                            rq9 W = ave.W(ave.u0(ave.Yc, hc2Var.Dc), 6, 6);
                            kq0Var.s = W;
                            W.setCallback(hc2Var);
                            rq9 rq9Var = kq0Var.s;
                            int i4 = ((int) (kq0Var.c * f3)) + M;
                            rq9Var.setBounds(i4, M2, ((int) (kq0Var.e * f3)) + i4, kq0Var.f + M2);
                        }
                        kq0Var.s.setHotspot(f2, V1);
                        kq0Var.s.setState(hc2Var.Q2);
                        kq0Var.c(!kq0Var.m);
                        hc2Var.postDelayed(new ze(this, hc2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (hc2Var.T5 != -1) {
                    hc2Var.playSoundEffect(0);
                    kq0 kq0Var2 = (kq0) arrayList.get(hc2Var.T5);
                    rq9 rq9Var2 = kq0Var2.s;
                    if (rq9Var2 != null) {
                        rq9Var2.setState(StateSet.NOTHING);
                    }
                    kq0Var2.c(false);
                    if (hc2Var.W5.r1) {
                        Toast.makeText(hc2Var.getContext(), rf6.M0(2131748136, null), 1).show();
                    } else {
                        ac2 ac2Var = hc2Var.Eb;
                        if (ac2Var != null && !kq0Var2.m) {
                            wr0 wr0Var = kq0Var2.j;
                            if (wr0Var != null) {
                                ac2Var.A1(hc2Var, wr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = kq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    ac2Var.L0(hc2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    hc2Var.T5 = -1;
                    hc2Var.B2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = hc2Var.T5) != -1) {
                kq0 kq0Var3 = (kq0) arrayList.get(i);
                rq9 rq9Var3 = kq0Var3.s;
                if (rq9Var3 != null) {
                    rq9Var3.setState(StateSet.NOTHING);
                }
                kq0Var3.c(false);
                hc2Var.T5 = -1;
                hc2Var.B2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.z77 r32, defpackage.pe r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb2.c(z77, pe, int, boolean):void");
    }
}
