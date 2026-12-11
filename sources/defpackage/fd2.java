package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class fd2 {
    public final td2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public fd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        td2 td2Var = this.a;
        ArrayList arrayList = td2Var.K5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int R1 = (int) td2Var.R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = td2Var.getWidthForButtons();
                if (td2Var.S5.P3()) {
                    M = (td2Var.getMeasuredWidth() - widthForButtons) - am.M(10.0f);
                } else if (td2Var.w2()) {
                    M = td2Var.getCompactLeft();
                } else {
                    int i2 = td2Var.P6;
                    if (td2Var.E6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + am.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fq0 fq0Var = (fq0) arrayList.get(i3);
                    int M2 = (fq0Var.d + td2Var.g7) - am.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (fq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (fq0Var.e * f3) + f4 && R1 >= M2 && R1 <= fq0Var.f + M2) {
                        td2Var.P5 = i3;
                        td2Var.t2();
                        if (fq0Var.s == null) {
                            pg0 Y = jwb.Y(jwb.w0(jwb.ed, td2Var.fc), 6, 6);
                            fq0Var.s = Y;
                            Y.setCallback(td2Var);
                            pg0 pg0Var = fq0Var.s;
                            int i4 = ((int) (fq0Var.c * f3)) + M;
                            pg0Var.setBounds(i4, M2, ((int) (fq0Var.e * f3)) + i4, fq0Var.f + M2);
                        }
                        fq0Var.s.setHotspot(f2, R1);
                        fq0Var.s.setState(td2Var.M2);
                        fq0Var.c(!fq0Var.m);
                        td2Var.postDelayed(new ae(this, td2Var.P5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (td2Var.P5 != -1) {
                    td2Var.playSoundEffect(0);
                    fq0 fq0Var2 = (fq0) arrayList.get(td2Var.P5);
                    pg0 pg0Var2 = fq0Var2.s;
                    if (pg0Var2 != null) {
                        pg0Var2.setState(StateSet.NOTHING);
                    }
                    fq0Var2.c(false);
                    if (td2Var.S5.r1) {
                        Toast.makeText(td2Var.getContext(), jh6.M0(2131748257, null), 1).show();
                    } else {
                        nd2 nd2Var = td2Var.hb;
                        if (nd2Var != null && !fq0Var2.m) {
                            rr0 rr0Var = fq0Var2.j;
                            if (rr0Var != null) {
                                nd2Var.B1(td2Var, rr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    nd2Var.I0(td2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    td2Var.P5 = -1;
                    td2Var.t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = td2Var.P5) != -1) {
                fq0 fq0Var3 = (fq0) arrayList.get(i);
                pg0 pg0Var3 = fq0Var3.s;
                if (pg0Var3 != null) {
                    pg0Var3.setState(StateSet.NOTHING);
                }
                fq0Var3.c(false);
                td2Var.P5 = -1;
                td2Var.t2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.ca7 r32, defpackage.pd r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd2.c(ca7, pd, int, boolean):void");
    }
}
