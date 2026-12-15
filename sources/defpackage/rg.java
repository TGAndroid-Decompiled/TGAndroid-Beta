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
public final class rg implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public rg(Calendar calendar, py7 py7Var, fo0 fo0Var, go0 go0Var, bp0 bp0Var, ckd ckdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = py7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.h = bp0Var;
        this.d = ckdVar;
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
                py7 py7Var = (py7) callback;
                zi ziVar = (zi) obj5;
                bj bjVar = (bj) obj4;
                Calendar calendar = (Calendar) obj3;
                bk bkVar = (bk) obj2;
                ckd ckdVar = (ckd) obj;
                boolean g = dk.g(null, null, 0L, 0L, 0, py7Var, ziVar, bjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, py7Var.getValue());
                calendar.set(11, ziVar.getValue());
                calendar.set(12, bjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                bkVar.H((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((vy0) ckdVar.a).w0.run();
                return;
            case 1:
                py7 py7Var2 = (py7) callback;
                ij ijVar = (ij) obj5;
                jj jjVar = (jj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                y0a y0aVar = (y0a) obj2;
                ckd ckdVar2 = (ckd) obj;
                boolean g2 = dk.g(null, null, 0L, 0L, 0, py7Var2, ijVar, jjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, py7Var2.getValue());
                calendar2.set(11, ijVar.getValue());
                calendar2.set(12, jjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) y0aVar.c)[0] = true;
                ((b9a) y0aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((vy0) ckdVar2.a).w0.run();
                return;
            case 2:
                py7 py7Var3 = (py7) callback;
                py7 py7Var4 = (py7) obj5;
                py7 py7Var5 = (py7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                dk.b(py7Var3, py7Var4, py7Var5);
                calendar3.set(1, py7Var5.getValue());
                calendar3.set(2, py7Var4.getValue());
                calendar3.set(5, py7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((tl7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((vy0) ((ckd) obj).a).w0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((py7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((fo0) obj5).getValue());
                calendar4.set(12, ((go0) obj4).getValue() * 5);
                ((bp0) obj2).H((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((vy0) ((ckd) obj).a).w0.run();
                return;
            case 4:
                qeb qebVar = (qeb) callback;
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
                        qebVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(qebVar.a).sendRequest(tL_stickers_suggestShortName, new ro0(qebVar, editTextBoldCursor, textView, textView2, iArr, (byte) 19));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!qebVar.g2) {
                            bm.C3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        bm.w1(editTextBoldCursor);
                        rga B = rga.B(qebVar.a);
                        String str = qebVar.h2;
                        String str2 = qebVar.e2;
                        String str3 = qebVar.Q1;
                        ArrayList arrayList = qebVar.O1;
                        ceb cebVar = new ceb(qebVar);
                        if (B.G.get(str2) != null) {
                            cebVar.a(null);
                        } else {
                            new Thread(new q6a(B, str, str2, str3, arrayList, cebVar, (byte) 2)).start();
                        }
                        alertDialog$Builder.a.J0.run();
                        qebVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                vy0 vy0Var = (vy0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                ad0 ad0Var = (ad0) obj2;
                mf0 mf0Var = (mf0) obj;
                t06 I = t06.I(vy0Var.c, vy0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = glc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new jhb(iArr2, intValue, ad0Var, f, mf0Var, (byte) 3));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-bm.M(8.0f), -bm.M(8.0f));
                I.c0();
                return;
        }
    }

    public rg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
