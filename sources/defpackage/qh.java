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
public final class qh implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qh(Calendar calendar, vv7 vv7Var, po0 po0Var, qo0 qo0Var, jp0 jp0Var, jt2 jt2Var) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = vv7Var;
        this.e = po0Var;
        this.f = qo0Var;
        this.h = jp0Var;
        this.d = jt2Var;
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
                vv7 vv7Var = (vv7) callback;
                sj sjVar = (sj) obj5;
                uj ujVar = (uj) obj4;
                Calendar calendar = (Calendar) obj3;
                qk qkVar = (qk) obj2;
                jt2 jt2Var = (jt2) obj;
                boolean g = sk.g(null, null, 0L, 0L, 0, vv7Var, sjVar, ujVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, vv7Var.getValue());
                calendar.set(11, sjVar.getValue());
                calendar.set(12, ujVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                qkVar.B((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((sy0) jt2Var.b).z0.run();
                return;
            case 1:
                vv7 vv7Var2 = (vv7) callback;
                ak akVar = (ak) obj5;
                bk bkVar = (bk) obj4;
                Calendar calendar2 = (Calendar) obj3;
                zs9 zs9Var = (zs9) obj2;
                jt2 jt2Var2 = (jt2) obj;
                boolean g2 = sk.g(null, null, 0L, 0L, 0, vv7Var2, akVar, bkVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, vv7Var2.getValue());
                calendar2.set(11, akVar.getValue());
                calendar2.set(12, bkVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) zs9Var.c)[0] = true;
                ((f4a) zs9Var.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((sy0) jt2Var2.b).z0.run();
                return;
            case 2:
                vv7 vv7Var3 = (vv7) callback;
                vv7 vv7Var4 = (vv7) obj5;
                vv7 vv7Var5 = (vv7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                sk.b(vv7Var3, vv7Var4, vv7Var5);
                calendar3.set(1, vv7Var5.getValue());
                calendar3.set(2, vv7Var4.getValue());
                calendar3.set(5, vv7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((pi7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((sy0) ((jt2) obj).b).z0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((vv7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((po0) obj5).getValue());
                calendar4.set(12, ((qo0) obj4).getValue() * 5);
                ((jp0) obj2).B((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((sy0) ((jt2) obj).b).z0.run();
                return;
            case 4:
                l7b l7bVar = (l7b) callback;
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
                        l7bVar.k2 = obj6;
                        tLMethod.title = obj6;
                        ConnectionsManager.getInstance(l7bVar.a).sendRequest(tLMethod, new zo0(l7bVar, editTextBoldCursor, textView, textView2, iArr, (byte) 18));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!l7bVar.j2) {
                            pm.E3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        pm.x1(editTextBoldCursor);
                        hba B = hba.B(l7bVar.a);
                        String str = l7bVar.k2;
                        String str2 = l7bVar.h2;
                        String str3 = l7bVar.T1;
                        ArrayList arrayList = l7bVar.R1;
                        y6b y6bVar = new y6b(l7bVar);
                        if (B.J.get(str2) != null) {
                            y6bVar.a(null);
                        } else {
                            new Thread(new kx9(B, str, str2, str3, arrayList, y6bVar)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        l7bVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                sy0 sy0Var = (sy0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                nd0 nd0Var = (nd0) obj2;
                wf0 wf0Var = (wf0) obj;
                wx5 I = wx5.I(sy0Var.c, sy0Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    s8d f = zhf.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new v5b(iArr2, intValue, nd0Var, f, wf0Var, (byte) 5));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-pm.M(8.0f), -pm.M(8.0f));
                I.c0();
                return;
        }
    }

    public qh(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
