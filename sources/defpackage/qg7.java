package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qg7(w87 w87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, mk7 mk7Var, cn7 cn7Var) {
        this.a = (byte) 21;
        this.c = w87Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = mk7Var;
        this.f = cn7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fw7 fw7Var = (fw7) this.b;
        bw7 bw7Var = (bw7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        fw7Var.g.remove(bw7Var);
        if (!bw7Var.e) {
            if (tLObject instanceof chd) {
                arrayList = ((chd) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                y69.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    fw7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = bw7Var.b[i];
                if (bw7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    fw7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        dw7 b = dw7.b(fw7Var.a);
                        String str4 = (String) fw7Var.c.get(fw7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        cw7 cw7Var = b.f;
                        if (cw7Var != null) {
                            nm.r(cw7Var);
                        }
                        cw7 cw7Var2 = new cw7(b, (byte) 0);
                        b.f = cw7Var2;
                        nm.i3(cw7Var2, 2000L);
                    } else {
                        fw7Var.f.add(str3);
                    }
                    fw7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        ((mb8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (l01) this.d, (TLObject) this.e, (epd) this.f);
    }

    private final void c() {
        jl9 jl9Var;
        jl9 jl9Var2;
        w61 w61Var;
        ml9 ml9Var = (ml9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        os1 os1Var = ml9Var.k1;
        if ((os1Var.getCurrentView() instanceof ll9) && (w61Var = ((ll9) os1Var.getCurrentView()).s) != null) {
            w61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof l9d;
            if (!z && !(tLObject instanceof ioc) && !(tLObject instanceof hoc)) {
                if (tLObject instanceof k9d) {
                    mk7.w1(ml9Var.a).o0(false);
                    jl9 jl9Var3 = ml9Var.t1;
                    if (jl9Var3 != null) {
                        jl9Var3.j();
                        ml9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof m9d) || (tLObject instanceof joc)) && (jl9Var2 = ml9Var.t1) != null) {
                    jl9Var2.c();
                    ml9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            os1Var.E(os1Var.b + 1);
            ll9 ll9Var = (ll9) os1Var.getViewPages()[1];
            if (ll9Var != null) {
                l8f l8fVar = ll9Var.f;
                if (tLObject instanceof ioc) {
                    ll9Var.b = null;
                    ll9Var.c = (ioc) tLObject;
                    ll9Var.d = null;
                    l8fVar.j3.O(false);
                } else if (tLObject instanceof hoc) {
                    ll9Var.b((hoc) tLObject);
                } else if (z) {
                    ll9Var.b = (l9d) tLObject;
                    ll9Var.c = null;
                    ll9Var.d = null;
                    l8fVar.j3.O(false);
                }
                if (charSequence != null) {
                    fq0 fq0Var = ll9Var.h;
                    ((TextView) fq0Var.b).setText(charSequence);
                    ((TextView) fq0Var.b).getText();
                    fq0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), Integer.MIN_VALUE));
                    if (l8fVar != null) {
                        l8fVar.j3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!ml9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = ml9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = yv1.Yd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (gj3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    T.presentFragment(new yv1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                jl9 jl9Var4 = ml9Var.t1;
                if (jl9Var4 != null) {
                    jl9Var4.k();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (jl9Var = ml9Var.t1) != null) {
                jl9Var.c();
            }
            ml9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg7.run():void");
    }

    public qg7(hx0 hx0Var, File file, ze zeVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hx0Var;
        this.f = file;
        this.c = zeVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public qg7(dc7 dc7Var, File file, AtomicBoolean atomicBoolean, ze zeVar, boolean[] zArr, sm1 sm1Var) {
        this.a = (byte) 20;
        this.b = dc7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = zeVar;
        this.e = zArr;
        this.h = sm1Var;
    }

    public qg7(mb8 mb8Var, TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, epd epdVar) {
        this.a = (byte) 27;
        this.b = mb8Var;
        this.c = tL_error;
        this.h = str;
        this.d = l01Var;
        this.e = tLObject;
        this.f = epdVar;
    }

    public qg7(File file, File file2, boolean[] zArr, ubf ubfVar, ze zeVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = ubfVar;
        this.e = zeVar;
        this.h = zArr2;
    }

    public qg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public qg7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public qg7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public qg7(Runnable[] runnableArr, boolean[] zArr, cl2 cl2Var, y0f y0fVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = cl2Var;
        this.e = y0fVar;
        this.h = str;
        this.f = jArr;
    }
}
