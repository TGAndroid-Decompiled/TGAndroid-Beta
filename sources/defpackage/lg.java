package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lg implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public lg(Calendar calendar, ww7 ww7Var, zn0 zn0Var, ao0 ao0Var, vo0 vo0Var, in6 in6Var) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = ww7Var;
        this.e = zn0Var;
        this.f = ao0Var;
        this.h = vo0Var;
        this.d = in6Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.h;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ww7 ww7Var = (ww7) callback;
                ti tiVar = (ti) obj5;
                vi viVar = (vi) obj4;
                Calendar calendar = (Calendar) obj3;
                vj vjVar = (vj) obj2;
                in6 in6Var = (in6) obj;
                boolean g = xj.g(null, null, 0L, 0L, 0, ww7Var, tiVar, viVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, ww7Var.getValue());
                calendar.set(11, tiVar.getValue());
                calendar.set(12, viVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                vjVar.B((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((qy0) in6Var.a).w0.run();
                return;
            case 1:
                ww7 ww7Var2 = (ww7) callback;
                cj cjVar = (cj) obj5;
                dj djVar = (dj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                b7a b7aVar = (b7a) obj2;
                in6 in6Var2 = (in6) obj;
                boolean g2 = xj.g(null, null, 0L, 0L, 0, ww7Var2, cjVar, djVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, ww7Var2.getValue());
                calendar2.set(11, cjVar.getValue());
                calendar2.set(12, djVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) b7aVar.c)[0] = true;
                ((g7a) b7aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((qy0) in6Var2.a).w0.run();
                return;
            case 2:
                ww7 ww7Var3 = (ww7) callback;
                ww7 ww7Var4 = (ww7) obj5;
                ww7 ww7Var5 = (ww7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                xj.b(ww7Var3, ww7Var4, ww7Var5);
                calendar3.set(1, ww7Var5.getValue());
                calendar3.set(2, ww7Var4.getValue());
                calendar3.set(5, ww7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((zj7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((qy0) ((in6) obj).a).w0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((ww7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((zn0) obj5).getValue());
                calendar4.set(12, ((ao0) obj4).getValue() * 5);
                ((vo0) obj2).B((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((qy0) ((in6) obj).a).w0.run();
                return;
            case 4:
                icb icbVar = (icb) callback;
                int[] iArr = (int[]) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                int i = iArr[0];
                if (i != 1) {
                    if (i == 0) {
                        iArr[0] = 1;
                        TLRPC.TL_stickers_suggestShortName tL_stickers_suggestShortName = new TLRPC.TL_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        icbVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(icbVar.a).sendRequest(tL_stickers_suggestShortName, new lo0(icbVar, editTextBoldCursor, textView, textView2, iArr, (byte) 19));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!icbVar.g2) {
                            ul.B3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        ul.v1(editTextBoldCursor);
                        vea B = vea.B(icbVar.a);
                        String str = icbVar.h2;
                        String str2 = icbVar.e2;
                        String str3 = icbVar.Q1;
                        ArrayList arrayList = icbVar.O1;
                        ubb ubbVar = new ubb(icbVar);
                        if (B.G.get(str2) != null) {
                            ubbVar.a(null);
                        } else {
                            new Thread(new w4a(B, str, str2, str3, arrayList, ubbVar, (byte) 2)).start();
                        }
                        alertDialog$Builder.a.J0.run();
                        icbVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                qy0 qy0Var = (qy0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                uc0 uc0Var = (uc0) obj2;
                gf0 gf0Var = (gf0) obj;
                sy5 I = sy5.I(qy0Var.c, qy0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = uic.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new srb(iArr2, intValue, uc0Var, f, gf0Var, (byte) 2));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-ul.M(8.0f), -ul.M(8.0f));
                I.c0();
                return;
        }
    }

    public lg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
