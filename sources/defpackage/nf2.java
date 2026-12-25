package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class nf2 {
    public final dg2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public nf2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        dg2 dg2Var = this.a;
        ArrayList arrayList = dg2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int S1 = (int) dg2Var.S1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = dg2Var.getWidthForButtons();
                if (dg2Var.W5.a4()) {
                    M = (dg2Var.getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
                } else if (dg2Var.B2()) {
                    M = dg2Var.getCompactLeft();
                } else {
                    int i2 = dg2Var.V6;
                    if (dg2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + cn.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ur0 ur0Var = (ur0) arrayList.get(i3);
                    int M2 = (ur0Var.d + dg2Var.m7) - cn.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (ur0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (ur0Var.e * f3) + f4 && S1 >= M2 && S1 <= ur0Var.f + M2) {
                        dg2Var.T5 = i3;
                        dg2Var.y2();
                        if (ur0Var.s == null) {
                            k3a W = d7c.W(d7c.u0(d7c.Yc, dg2Var.pc), 6, 6);
                            ur0Var.s = W;
                            W.setCallback(dg2Var);
                            k3a k3aVar = ur0Var.s;
                            int i4 = ((int) (ur0Var.c * f3)) + M;
                            k3aVar.setBounds(i4, M2, ((int) (ur0Var.e * f3)) + i4, ur0Var.f + M2);
                        }
                        ur0Var.s.setHotspot(f2, S1);
                        ur0Var.s.setState(dg2Var.Q2);
                        ur0Var.c(!ur0Var.m);
                        dg2Var.postDelayed(new cf(this, dg2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (dg2Var.T5 != -1) {
                    dg2Var.playSoundEffect(0);
                    ur0 ur0Var2 = (ur0) arrayList.get(dg2Var.T5);
                    k3a k3aVar2 = ur0Var2.s;
                    if (k3aVar2 != null) {
                        k3aVar2.setState(StateSet.NOTHING);
                    }
                    ur0Var2.c(false);
                    if (dg2Var.W5.r1) {
                        Toast.makeText(dg2Var.getContext(), uo6.M0(2131748169, null), 1).show();
                    } else {
                        wf2 wf2Var = dg2Var.rb;
                        if (wf2Var != null && !ur0Var2.m) {
                            gt0 gt0Var = ur0Var2.j;
                            if (gt0Var != null) {
                                wf2Var.t1(dg2Var, gt0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = ur0Var2.i;
                                if (keyboardInlineButton != null) {
                                    wf2Var.H0(dg2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    dg2Var.T5 = -1;
                    dg2Var.y2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = dg2Var.T5) != -1) {
                ur0 ur0Var3 = (ur0) arrayList.get(i);
                k3a k3aVar3 = ur0Var3.s;
                if (k3aVar3 != null) {
                    k3aVar3.setState(StateSet.NOTHING);
                }
                ur0Var3.c(false);
                dg2Var.T5 = -1;
                dg2Var.y2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.qh7 r32, defpackage.re r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf2.c(qh7, re, int, boolean):void");
    }
}
