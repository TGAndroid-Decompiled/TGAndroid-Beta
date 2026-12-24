package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_suggestShortName;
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

    public rg(Calendar calendar, uz7 uz7Var, do0 do0Var, eo0 eo0Var, zo0 zo0Var, mnd mndVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = uz7Var;
        this.e = do0Var;
        this.f = eo0Var;
        this.h = zo0Var;
        this.d = mndVar;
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
                uz7 uz7Var = (uz7) callback;
                zi ziVar = (zi) obj5;
                bj bjVar = (bj) obj4;
                Calendar calendar = (Calendar) obj3;
                bk bkVar = (bk) obj2;
                mnd mndVar = (mnd) obj;
                boolean g = dk.g(null, null, 0L, 0L, 0, uz7Var, ziVar, bjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, uz7Var.getValue());
                calendar.set(11, ziVar.getValue());
                calendar.set(12, bjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                bkVar.F((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((ry0) mndVar.b).w0.run();
                return;
            case 1:
                uz7 uz7Var2 = (uz7) callback;
                ij ijVar = (ij) obj5;
                jj jjVar = (jj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                n2a n2aVar = (n2a) obj2;
                mnd mndVar2 = (mnd) obj;
                boolean g2 = dk.g(null, null, 0L, 0L, 0, uz7Var2, ijVar, jjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, uz7Var2.getValue());
                calendar2.set(11, ijVar.getValue());
                calendar2.set(12, jjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) n2aVar.c)[0] = true;
                ((yaa) n2aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((ry0) mndVar2.b).w0.run();
                return;
            case 2:
                uz7 uz7Var3 = (uz7) callback;
                uz7 uz7Var4 = (uz7) obj5;
                uz7 uz7Var5 = (uz7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                dk.b(uz7Var3, uz7Var4, uz7Var5);
                calendar3.set(1, uz7Var5.getValue());
                calendar3.set(2, uz7Var4.getValue());
                calendar3.set(5, uz7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((xm7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((ry0) ((mnd) obj).b).w0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((uz7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((do0) obj5).getValue());
                calendar4.set(12, ((eo0) obj4).getValue() * 5);
                ((zo0) obj2).F((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((ry0) ((mnd) obj).b).w0.run();
                return;
            case 4:
                ngb ngbVar = (ngb) callback;
                int[] iArr = (int[]) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                int i = iArr[0];
                if (i != 1) {
                    if (i == 0) {
                        iArr[0] = 1;
                        TLMethod_stickers_suggestShortName tLMethod_stickers_suggestShortName = new TLMethod_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        ngbVar.h2 = obj6;
                        tLMethod_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(ngbVar.a).sendRequest(tLMethod_stickers_suggestShortName, new po0(ngbVar, editTextBoldCursor, textView, textView2, iArr, (byte) 18));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!ngbVar.g2) {
                            bm.D3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        bm.x1(editTextBoldCursor);
                        pia B = pia.B(ngbVar.a);
                        String str = ngbVar.h2;
                        String str2 = ngbVar.e2;
                        String str3 = ngbVar.Q1;
                        ArrayList arrayList = ngbVar.O1;
                        zfb zfbVar = new zfb(ngbVar);
                        if (B.G.get(str2) != null) {
                            zfbVar.a(null);
                        } else {
                            new Thread(new f4a(B, str, str2, str3, arrayList, zfbVar)).start();
                        }
                        alertDialog$Builder.a.J0.run();
                        ngbVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ry0 ry0Var = (ry0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                ad0 ad0Var = (ad0) obj2;
                mf0 mf0Var = (mf0) obj;
                g16 I = g16.I(ry0Var.c, ry0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = znc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new xeb(iArr2, intValue, ad0Var, f, mf0Var, (byte) 5));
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
