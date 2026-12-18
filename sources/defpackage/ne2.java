package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ne2 {
    public final bf2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public ne2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        bf2 bf2Var = this.a;
        ArrayList arrayList = bf2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) bf2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = bf2Var.getWidthForButtons();
                if (bf2Var.W5.T3()) {
                    M = (bf2Var.getMeasuredWidth() - widthForButtons) - cm.M(10.0f);
                } else if (bf2Var.w2()) {
                    M = bf2Var.getCompactLeft();
                } else {
                    int i2 = bf2Var.V6;
                    if (bf2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + cm.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vq0 vq0Var = (vq0) arrayList.get(i3);
                    int M2 = (vq0Var.d + bf2Var.m7) - cm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (vq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (vq0Var.e * f3) + f4 && P1 >= M2 && P1 <= vq0Var.f + M2) {
                        bf2Var.T5 = i3;
                        bf2Var.t2();
                        if (vq0Var.s == null) {
                            w2a V = j6c.V(j6c.u0(j6c.Yc, bf2Var.pc), 6, 6);
                            vq0Var.s = V;
                            V.setCallback(bf2Var);
                            w2a w2aVar = vq0Var.s;
                            int i4 = ((int) (vq0Var.c * f3)) + M;
                            w2aVar.setBounds(i4, M2, ((int) (vq0Var.e * f3)) + i4, vq0Var.f + M2);
                        }
                        vq0Var.s.setHotspot(f2, P1);
                        vq0Var.s.setState(bf2Var.Q2);
                        vq0Var.c(!vq0Var.m);
                        bf2Var.postDelayed(new ce(this, bf2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (bf2Var.T5 != -1) {
                    bf2Var.playSoundEffect(0);
                    vq0 vq0Var2 = (vq0) arrayList.get(bf2Var.T5);
                    w2a w2aVar2 = vq0Var2.s;
                    if (w2aVar2 != null) {
                        w2aVar2.setState(StateSet.NOTHING);
                    }
                    vq0Var2.c(false);
                    if (bf2Var.W5.r1) {
                        Toast.makeText(bf2Var.getContext(), on6.M0(2131748212, null), 1).show();
                    } else {
                        ve2 ve2Var = bf2Var.rb;
                        if (ve2Var != null && !vq0Var2.m) {
                            hs0 hs0Var = vq0Var2.j;
                            if (hs0Var != null) {
                                ve2Var.v1(bf2Var, hs0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = vq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    ve2Var.I0(bf2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    bf2Var.T5 = -1;
                    bf2Var.t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = bf2Var.T5) != -1) {
                vq0 vq0Var3 = (vq0) arrayList.get(i);
                w2a w2aVar3 = vq0Var3.s;
                if (w2aVar3 != null) {
                    w2aVar3.setState(StateSet.NOTHING);
                }
                vq0Var3.c(false);
                bf2Var.T5 = -1;
                bf2Var.t2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.ug7 r32, defpackage.rd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne2.c(ug7, rd, int, boolean):void");
    }
}
