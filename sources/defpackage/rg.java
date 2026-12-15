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

    public rg(Calendar calendar, ry7 ry7Var, fo0 fo0Var, go0 go0Var, bp0 bp0Var, ekd ekdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = ry7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.h = bp0Var;
        this.d = ekdVar;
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
                ry7 ry7Var = (ry7) callback;
                zi ziVar = (zi) obj5;
                bj bjVar = (bj) obj4;
                Calendar calendar = (Calendar) obj3;
                bk bkVar = (bk) obj2;
                ekd ekdVar = (ekd) obj;
                boolean g = dk.g(null, null, 0L, 0L, 0, ry7Var, ziVar, bjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, ry7Var.getValue());
                calendar.set(11, ziVar.getValue());
                calendar.set(12, bjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                bkVar.H((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((vy0) ekdVar.a).w0.run();
                return;
            case 1:
                ry7 ry7Var2 = (ry7) callback;
                ij ijVar = (ij) obj5;
                jj jjVar = (jj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                a1a a1aVar = (a1a) obj2;
                ekd ekdVar2 = (ekd) obj;
                boolean g2 = dk.g(null, null, 0L, 0L, 0, ry7Var2, ijVar, jjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, ry7Var2.getValue());
                calendar2.set(11, ijVar.getValue());
                calendar2.set(12, jjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) a1aVar.c)[0] = true;
                ((d9a) a1aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((vy0) ekdVar2.a).w0.run();
                return;
            case 2:
                ry7 ry7Var3 = (ry7) callback;
                ry7 ry7Var4 = (ry7) obj5;
                ry7 ry7Var5 = (ry7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                dk.b(ry7Var3, ry7Var4, ry7Var5);
                calendar3.set(1, ry7Var5.getValue());
                calendar3.set(2, ry7Var4.getValue());
                calendar3.set(5, ry7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((vl7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((vy0) ((ekd) obj).a).w0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((ry7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((fo0) obj5).getValue());
                calendar4.set(12, ((go0) obj4).getValue() * 5);
                ((bp0) obj2).H((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((vy0) ((ekd) obj).a).w0.run();
                return;
            case 4:
                seb sebVar = (seb) callback;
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
                        sebVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(sebVar.a).sendRequest(tL_stickers_suggestShortName, new ro0(sebVar, editTextBoldCursor, textView, textView2, iArr, (byte) 19));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!sebVar.g2) {
                            bm.C3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        bm.w1(editTextBoldCursor);
                        tga B = tga.B(sebVar.a);
                        String str = sebVar.h2;
                        String str2 = sebVar.e2;
                        String str3 = sebVar.Q1;
                        ArrayList arrayList = sebVar.O1;
                        eeb eebVar = new eeb(sebVar);
                        if (B.G.get(str2) != null) {
                            eebVar.a(null);
                        } else {
                            new Thread(new s6a(B, str, str2, str3, arrayList, eebVar, (byte) 2)).start();
                        }
                        alertDialog$Builder.a.J0.run();
                        sebVar.dismiss();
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
                v06 I = v06.I(vy0Var.c, vy0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = ilc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new lhb(iArr2, intValue, ad0Var, f, mf0Var, (byte) 3));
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
