package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class sb2 {
    public final fc2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public sb2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        fc2 fc2Var = this.a;
        ArrayList arrayList = fc2Var.I5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) fc2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = fc2Var.getWidthForButtons();
                if (fc2Var.Q5.O3()) {
                    M = (fc2Var.getMeasuredWidth() - widthForButtons) - hl.M(10.0f);
                } else if (fc2Var.v2()) {
                    M = fc2Var.getCompactLeft();
                } else {
                    int i2 = fc2Var.N6;
                    if (fc2Var.C6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + hl.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    wo0 wo0Var = (wo0) arrayList.get(i3);
                    int M2 = (wo0Var.d + fc2Var.e7) - hl.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (wo0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (wo0Var.e * f3) + f4 && P1 >= M2 && P1 <= wo0Var.f + M2) {
                        fc2Var.N5 = i3;
                        fc2Var.r2();
                        if (wo0Var.s == null) {
                            hf0 Y = xrb.Y(xrb.v0(xrb.ed, fc2Var.dc), 6, 6);
                            wo0Var.s = Y;
                            Y.setCallback(fc2Var);
                            hf0 hf0Var = wo0Var.s;
                            int i4 = ((int) (wo0Var.c * f3)) + M;
                            hf0Var.setBounds(i4, M2, ((int) (wo0Var.e * f3)) + i4, wo0Var.f + M2);
                        }
                        wo0Var.s.setHotspot(f2, P1);
                        wo0Var.s.setState(fc2Var.N2);
                        wo0Var.c(!wo0Var.m);
                        fc2Var.postDelayed(new zd(this, fc2Var.N5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (fc2Var.N5 != -1) {
                    fc2Var.playSoundEffect(0);
                    wo0 wo0Var2 = (wo0) arrayList.get(fc2Var.N5);
                    hf0 hf0Var2 = wo0Var2.s;
                    if (hf0Var2 != null) {
                        hf0Var2.setState(StateSet.NOTHING);
                    }
                    wo0Var2.c(false);
                    if (fc2Var.Q5.r1) {
                        Toast.makeText(fc2Var.getContext(), xd6.M0(2131748276, null), 1).show();
                    } else {
                        zb2 zb2Var = fc2Var.fb;
                        if (zb2Var != null && !wo0Var2.m) {
                            iq0 iq0Var = wo0Var2.j;
                            if (iq0Var != null) {
                                zb2Var.y1(fc2Var, iq0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = wo0Var2.i;
                                if (keyboardInlineButton != null) {
                                    zb2Var.I0(fc2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    fc2Var.N5 = -1;
                    fc2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = fc2Var.N5) != -1) {
                wo0 wo0Var3 = (wo0) arrayList.get(i);
                hf0 hf0Var3 = wo0Var3.s;
                if (hf0Var3 != null) {
                    hf0Var3.setState(StateSet.NOTHING);
                }
                wo0Var3.c(false);
                fc2Var.N5 = -1;
                fc2Var.r2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.a77 r32, defpackage.ed r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb2.c(a77, ed, int, boolean):void");
    }
}
