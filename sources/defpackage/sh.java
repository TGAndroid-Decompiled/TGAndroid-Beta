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
public final class sh implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public sh(Calendar calendar, t58 t58Var, up0 up0Var, vp0 vp0Var, qq0 qq0Var, wvd wvdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = t58Var;
        this.e = up0Var;
        this.f = vp0Var;
        this.h = qq0Var;
        this.d = wvdVar;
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
                t58 t58Var = (t58) callback;
                ak akVar = (ak) obj5;
                ck ckVar = (ck) obj4;
                Calendar calendar = (Calendar) obj3;
                cl clVar = (cl) obj2;
                wvd wvdVar = (wvd) obj;
                boolean g = el.g(null, null, 0L, 0L, 0, t58Var, akVar, ckVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, t58Var.getValue());
                calendar.set(11, akVar.getValue());
                calendar.set(12, ckVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                clVar.B((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((h01) wvdVar.b).z0.run();
                return;
            case 1:
                t58 t58Var2 = (t58) callback;
                jk jkVar = (jk) obj5;
                kk kkVar = (kk) obj4;
                Calendar calendar2 = (Calendar) obj3;
                l8a l8aVar = (l8a) obj2;
                wvd wvdVar2 = (wvd) obj;
                boolean g2 = el.g(null, null, 0L, 0L, 0, t58Var2, jkVar, kkVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, t58Var2.getValue());
                calendar2.set(11, jkVar.getValue());
                calendar2.set(12, kkVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) l8aVar.c)[0] = true;
                ((mha) l8aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((h01) wvdVar2.b).z0.run();
                return;
            case 2:
                t58 t58Var3 = (t58) callback;
                t58 t58Var4 = (t58) obj5;
                t58 t58Var5 = (t58) obj4;
                Calendar calendar3 = (Calendar) obj3;
                el.b(t58Var3, t58Var4, t58Var5);
                calendar3.set(1, t58Var5.getValue());
                calendar3.set(2, t58Var4.getValue());
                calendar3.set(5, t58Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((js7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((h01) ((wvd) obj).b).z0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((t58) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((up0) obj5).getValue());
                calendar4.set(12, ((vp0) obj4).getValue() * 5);
                ((qq0) obj2).B((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((h01) ((wvd) obj).b).z0.run();
                return;
            case 4:
                jnb jnbVar = (jnb) callback;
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
                        jnbVar.k2 = obj6;
                        tLMethod_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(jnbVar.a).sendRequest(tLMethod_stickers_suggestShortName, new gq0(jnbVar, editTextBoldCursor, textView, textView2, iArr, (byte) 18));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!jnbVar.j2) {
                            cn.D3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        cn.x1(editTextBoldCursor);
                        epa B = epa.B(jnbVar.a);
                        String str = jnbVar.k2;
                        String str2 = jnbVar.h2;
                        String str3 = jnbVar.T1;
                        ArrayList arrayList = jnbVar.R1;
                        vmb vmbVar = new vmb(jnbVar);
                        if (B.J.get(str2) != null) {
                            vmbVar.a(null);
                        } else {
                            new Thread(new naa(B, str, str2, str3, arrayList, vmbVar)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        jnbVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                h01 h01Var = (h01) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                le0 le0Var = (le0) obj2;
                yg0 yg0Var = (yg0) obj;
                d76 I = d76.I(h01Var.c, h01Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = yuc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new tlb(iArr2, intValue, le0Var, f, yg0Var, (byte) 5));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-cn.M(8.0f), -cn.M(8.0f));
                I.c0();
                return;
        }
    }

    public sh(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
