package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class of2 {
    public final eg2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public of2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        eg2 eg2Var = this.a;
        ArrayList arrayList = eg2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int S1 = (int) eg2Var.S1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = eg2Var.getWidthForButtons();
                if (eg2Var.W5.a4()) {
                    M = (eg2Var.getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
                } else if (eg2Var.B2()) {
                    M = eg2Var.getCompactLeft();
                } else {
                    int i2 = eg2Var.V6;
                    if (eg2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + cn.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vr0 vr0Var = (vr0) arrayList.get(i3);
                    int M2 = (vr0Var.d + eg2Var.m7) - cn.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (vr0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (vr0Var.e * f3) + f4 && S1 >= M2 && S1 <= vr0Var.f + M2) {
                        eg2Var.T5 = i3;
                        eg2Var.y2();
                        if (vr0Var.s == null) {
                            l4a W = l8c.W(l8c.u0(l8c.Yc, eg2Var.pc), 6, 6);
                            vr0Var.s = W;
                            W.setCallback(eg2Var);
                            l4a l4aVar = vr0Var.s;
                            int i4 = ((int) (vr0Var.c * f3)) + M;
                            l4aVar.setBounds(i4, M2, ((int) (vr0Var.e * f3)) + i4, vr0Var.f + M2);
                        }
                        vr0Var.s.setHotspot(f2, S1);
                        vr0Var.s.setState(eg2Var.Q2);
                        vr0Var.c(!vr0Var.m);
                        eg2Var.postDelayed(new cf(this, eg2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (eg2Var.T5 != -1) {
                    eg2Var.playSoundEffect(0);
                    vr0 vr0Var2 = (vr0) arrayList.get(eg2Var.T5);
                    l4a l4aVar2 = vr0Var2.s;
                    if (l4aVar2 != null) {
                        l4aVar2.setState(StateSet.NOTHING);
                    }
                    vr0Var2.c(false);
                    if (eg2Var.W5.r1) {
                        Toast.makeText(eg2Var.getContext(), xo6.M0(2131748166, null), 1).show();
                    } else {
                        xf2 xf2Var = eg2Var.rb;
                        if (xf2Var != null && !vr0Var2.m) {
                            ht0 ht0Var = vr0Var2.j;
                            if (ht0Var != null) {
                                xf2Var.u1(eg2Var, ht0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = vr0Var2.i;
                                if (keyboardInlineButton != null) {
                                    xf2Var.I0(eg2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    eg2Var.T5 = -1;
                    eg2Var.y2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = eg2Var.T5) != -1) {
                vr0 vr0Var3 = (vr0) arrayList.get(i);
                l4a l4aVar3 = vr0Var3.s;
                if (l4aVar3 != null) {
                    l4aVar3.setState(StateSet.NOTHING);
                }
                vr0Var3.c(false);
                eg2Var.T5 = -1;
                eg2Var.y2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.fi7 r32, defpackage.re r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of2.c(fi7, re, int, boolean):void");
    }
}
