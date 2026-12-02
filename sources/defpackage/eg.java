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
public final class eg implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public eg(Calendar calendar, fv7 fv7Var, tn0 tn0Var, un0 un0Var, po0 po0Var, sfd sfdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = fv7Var;
        this.e = tn0Var;
        this.f = un0Var;
        this.h = po0Var;
        this.d = sfdVar;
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
                fv7 fv7Var = (fv7) callback;
                mi miVar = (mi) obj5;
                oi oiVar = (oi) obj4;
                Calendar calendar = (Calendar) obj3;
                oj ojVar = (oj) obj2;
                sfd sfdVar = (sfd) obj;
                boolean g = qj.g(null, null, 0L, 0L, 0, fv7Var, miVar, oiVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, fv7Var.getValue());
                calendar.set(11, miVar.getValue());
                calendar.set(12, oiVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                ojVar.y((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((ky0) sfdVar.a).w0.run();
                return;
            case 1:
                fv7 fv7Var2 = (fv7) callback;
                vi viVar = (vi) obj5;
                wi wiVar = (wi) obj4;
                Calendar calendar2 = (Calendar) obj3;
                k2a k2aVar = (k2a) obj2;
                sfd sfdVar2 = (sfd) obj;
                boolean g2 = qj.g(null, null, 0L, 0L, 0, fv7Var2, viVar, wiVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, fv7Var2.getValue());
                calendar2.set(11, viVar.getValue());
                calendar2.set(12, wiVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) k2aVar.c)[0] = true;
                ((n5a) k2aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((ky0) sfdVar2.a).w0.run();
                return;
            case 2:
                fv7 fv7Var3 = (fv7) callback;
                fv7 fv7Var4 = (fv7) obj5;
                fv7 fv7Var5 = (fv7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                qj.b(fv7Var3, fv7Var4, fv7Var5);
                calendar3.set(1, fv7Var5.getValue());
                calendar3.set(2, fv7Var4.getValue());
                calendar3.set(5, fv7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((ij7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((ky0) ((sfd) obj).a).w0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((fv7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((tn0) obj5).getValue());
                calendar4.set(12, ((un0) obj4).getValue() * 5);
                ((po0) obj2).y((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((ky0) ((sfd) obj).a).w0.run();
                return;
            case 4:
                nab nabVar = (nab) callback;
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
                        nabVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(nabVar.a).sendRequest(tL_stickers_suggestShortName, new fo0(nabVar, editTextBoldCursor, textView, textView2, iArr, (byte) 19));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!nabVar.g2) {
                            ol.A3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        ol.u1(editTextBoldCursor);
                        dda B = dda.B(nabVar.a);
                        String str = nabVar.h2;
                        String str2 = nabVar.e2;
                        String str3 = nabVar.Q1;
                        ArrayList arrayList = nabVar.O1;
                        y9b y9bVar = new y9b(nabVar);
                        if (B.G.get(str2) != null) {
                            y9bVar.a(null);
                        } else {
                            new Thread(new d7a(B, str, str2, str3, arrayList, y9bVar, (byte) 1)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        nabVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ky0 ky0Var = (ky0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                oc0 oc0Var = (oc0) obj2;
                af0 af0Var = (af0) obj;
                cy5 I = cy5.I(ky0Var.c, ky0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = ygc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new ypb(iArr2, intValue, oc0Var, f, af0Var, (byte) 2));
                    }
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-ol.M(8.0f), -ol.M(8.0f));
                I.c0();
                return;
        }
    }

    public eg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
