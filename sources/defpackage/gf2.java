package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gf2 {
    public final wf2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public gf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        wf2 wf2Var = this.a;
        ArrayList arrayList = wf2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int T1 = (int) wf2Var.T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = wf2Var.getWidthForButtons();
                if (wf2Var.W5.a4()) {
                    M = (wf2Var.getMeasuredWidth() - widthForButtons) - an.M(10.0f);
                } else if (wf2Var.C2()) {
                    M = wf2Var.getCompactLeft();
                } else {
                    int i2 = wf2Var.V6;
                    if (wf2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + an.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qr0 qr0Var = (qr0) arrayList.get(i3);
                    int M2 = (qr0Var.d + wf2Var.m7) - an.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (qr0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (qr0Var.e * f3) + f4 && T1 >= M2 && T1 <= qr0Var.f + M2) {
                        wf2Var.T5 = i3;
                        wf2Var.z2();
                        if (qr0Var.s == null) {
                            e4a W = ord.W(ord.u0(ord.Yc, wf2Var.pc), 6, 6);
                            qr0Var.s = W;
                            W.setCallback(wf2Var);
                            e4a e4aVar = qr0Var.s;
                            int i4 = ((int) (qr0Var.c * f3)) + M;
                            e4aVar.setBounds(i4, M2, ((int) (qr0Var.e * f3)) + i4, qr0Var.f + M2);
                        }
                        qr0Var.s.setHotspot(f2, T1);
                        qr0Var.s.setState(wf2Var.Q2);
                        qr0Var.c(!qr0Var.m);
                        wf2Var.postDelayed(new bf(this, wf2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (wf2Var.T5 != -1) {
                    wf2Var.playSoundEffect(0);
                    qr0 qr0Var2 = (qr0) arrayList.get(wf2Var.T5);
                    e4a e4aVar2 = qr0Var2.s;
                    if (e4aVar2 != null) {
                        e4aVar2.setState(StateSet.NOTHING);
                    }
                    qr0Var2.c(false);
                    if (wf2Var.W5.r1) {
                        Toast.makeText(wf2Var.getContext(), qo6.M0(2131748169, null), 1).show();
                    } else {
                        pf2 pf2Var = wf2Var.rb;
                        if (pf2Var != null && !qr0Var2.m) {
                            ct0 ct0Var = qr0Var2.j;
                            if (ct0Var != null) {
                                pf2Var.y1(wf2Var, ct0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = qr0Var2.i;
                                if (keyboardInlineButton != null) {
                                    pf2Var.I0(wf2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    wf2Var.T5 = -1;
                    wf2Var.z2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = wf2Var.T5) != -1) {
                qr0 qr0Var3 = (qr0) arrayList.get(i);
                e4a e4aVar3 = qr0Var3.s;
                if (e4aVar3 != null) {
                    e4aVar3.setState(StateSet.NOTHING);
                }
                qr0Var3.c(false);
                wf2Var.T5 = -1;
                wf2Var.z2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.vh7 r32, defpackage.re r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.c(vh7, re, int, boolean):void");
    }
}
