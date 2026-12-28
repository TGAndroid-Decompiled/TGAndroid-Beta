package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class oh implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public oh(Calendar calendar, wy7 wy7Var, vo0 vo0Var, wo0 wo0Var, qp0 qp0Var, i75 i75Var) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = wy7Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.h = qp0Var;
        this.d = i75Var;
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
                wy7 wy7Var = (wy7) callback;
                qj qjVar = (qj) obj5;
                sj sjVar = (sj) obj4;
                Calendar calendar = (Calendar) obj3;
                ok okVar = (ok) obj2;
                i75 i75Var = (i75) obj;
                boolean g = qk.g(null, null, 0L, 0L, 0, wy7Var, qjVar, sjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, wy7Var.getValue());
                calendar.set(11, qjVar.getValue());
                calendar.set(12, sjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                okVar.C((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((dz0) i75Var.b).z0.run();
                return;
            case 1:
                wy7 wy7Var2 = (wy7) callback;
                yj yjVar = (yj) obj5;
                zj zjVar = (zj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                dx9 dx9Var = (dx9) obj2;
                i75 i75Var2 = (i75) obj;
                boolean g2 = qk.g(null, null, 0L, 0L, 0, wy7Var2, yjVar, zjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, wy7Var2.getValue());
                calendar2.set(11, yjVar.getValue());
                calendar2.set(12, zjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) dx9Var.c)[0] = true;
                ((l8a) dx9Var.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((dz0) i75Var2.b).z0.run();
                return;
            case 2:
                wy7 wy7Var3 = (wy7) callback;
                wy7 wy7Var4 = (wy7) obj5;
                wy7 wy7Var5 = (wy7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                qk.b(wy7Var3, wy7Var4, wy7Var5);
                calendar3.set(1, wy7Var5.getValue());
                calendar3.set(2, wy7Var4.getValue());
                calendar3.set(5, wy7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((ql7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((dz0) ((i75) obj).b).z0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((wy7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((vo0) obj5).getValue());
                calendar4.set(12, ((wo0) obj4).getValue() * 5);
                ((qp0) obj2).C((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((dz0) ((i75) obj).b).z0.run();
                return;
            case 4:
                tcb tcbVar = (tcb) callback;
                int[] iArr = (int[]) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                int i = iArr[0];
                if (i != 1) {
                    if (i == 0) {
                        iArr[0] = 1;
                        ?? tLMethod = new TLMethod();
                        String obj6 = editTextBoldCursor.getText().toString();
                        tcbVar.k2 = obj6;
                        tLMethod.title = obj6;
                        ConnectionsManager.getInstance(tcbVar.a).sendRequest(tLMethod, new hp0(tcbVar, editTextBoldCursor, textView, textView2, iArr, (byte) 18));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!tcbVar.j2) {
                            nm.E3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        nm.x1(editTextBoldCursor);
                        vfa B = vfa.B(tcbVar.a);
                        String str = tcbVar.k2;
                        String str2 = tcbVar.h2;
                        String str3 = tcbVar.T1;
                        ArrayList arrayList = tcbVar.R1;
                        fcb fcbVar = new fcb(tcbVar);
                        if (B.J.get(str2) != null) {
                            fcbVar.a(null);
                        } else {
                            new Thread(new p1a(B, str, str2, str3, arrayList, fcbVar)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        tcbVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                dz0 dz0Var = (dz0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                sd0 sd0Var = (sd0) obj2;
                cg0 cg0Var = (cg0) obj;
                g16 I = g16.I(dz0Var.c, dz0Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    qzc f = b6f.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new dbb(iArr2, intValue, sd0Var, f, cg0Var, (byte) 5));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-nm.M(8.0f), -nm.M(8.0f));
                I.c0();
                return;
        }
    }

    public oh(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
