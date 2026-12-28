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
public final class jf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jf7(q77 q77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, gj7 gj7Var, xl7 xl7Var) {
        this.a = (byte) 21;
        this.c = q77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = gj7Var;
        this.f = xl7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        zu7 zu7Var = (zu7) this.b;
        uu7 uu7Var = (uu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        zu7Var.g.remove(uu7Var);
        if (!uu7Var.e) {
            if (tLObject instanceof ied) {
                arrayList = ((ied) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                g59.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    zu7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = uu7Var.b[i];
                if (uu7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    zu7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        xu7 b = xu7.b(zu7Var.a);
                        String str4 = (String) zu7Var.c.get(zu7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        vu7 vu7Var = b.f;
                        if (vu7Var != null) {
                            nm.r(vu7Var);
                        }
                        vu7 vu7Var2 = new vu7(b, (byte) 0);
                        b.f = vu7Var2;
                        nm.i3(vu7Var2, 2000L);
                    } else {
                        zu7Var.f.add(str3);
                    }
                    zu7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        ((u98) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (l01) this.d, (TLObject) this.e, (jmd) this.f);
    }

    private final void c() {
        rj9 rj9Var;
        rj9 rj9Var2;
        v61 v61Var;
        uj9 uj9Var = (uj9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        ms1 ms1Var = uj9Var.k1;
        if ((ms1Var.getCurrentView() instanceof tj9) && (v61Var = ((tj9) ms1Var.getCurrentView()).s) != null) {
            v61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof r6d;
            if (!z && !(tLObject instanceof qlc) && !(tLObject instanceof plc)) {
                if (tLObject instanceof q6d) {
                    gj7.w1(uj9Var.a).o0(false);
                    rj9 rj9Var3 = uj9Var.t1;
                    if (rj9Var3 != null) {
                        rj9Var3.j();
                        uj9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof s6d) || (tLObject instanceof rlc)) && (rj9Var2 = uj9Var.t1) != null) {
                    rj9Var2.c();
                    uj9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            ms1Var.E(ms1Var.b + 1);
            tj9 tj9Var = (tj9) ms1Var.getViewPages()[1];
            if (tj9Var != null) {
                t4f t4fVar = tj9Var.f;
                if (tLObject instanceof qlc) {
                    tj9Var.b = null;
                    tj9Var.c = (qlc) tLObject;
                    tj9Var.d = null;
                    t4fVar.j3.O(false);
                } else if (tLObject instanceof plc) {
                    tj9Var.b((plc) tLObject);
                } else if (z) {
                    tj9Var.b = (r6d) tLObject;
                    tj9Var.c = null;
                    tj9Var.d = null;
                    t4fVar.j3.O(false);
                }
                if (charSequence != null) {
                    fq0 fq0Var = tj9Var.h;
                    ((TextView) fq0Var.b).setText(charSequence);
                    ((TextView) fq0Var.b).getText();
                    fq0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), Integer.MIN_VALUE));
                    if (t4fVar != null) {
                        t4fVar.j3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!uj9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = uj9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = yv1.Yd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (fj3.D(j)) {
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
                rj9 rj9Var4 = uj9Var.t1;
                if (rj9Var4 != null) {
                    rj9Var4.k();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (rj9Var = uj9Var.t1) != null) {
                rj9Var.c();
            }
            uj9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf7.run():void");
    }

    public jf7(hx0 hx0Var, File file, ze zeVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hx0Var;
        this.f = file;
        this.c = zeVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public jf7(xa7 xa7Var, File file, AtomicBoolean atomicBoolean, ze zeVar, boolean[] zArr, rm1 rm1Var) {
        this.a = (byte) 20;
        this.b = xa7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = zeVar;
        this.e = zArr;
        this.h = rm1Var;
    }

    public jf7(u98 u98Var, TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, jmd jmdVar) {
        this.a = (byte) 27;
        this.b = u98Var;
        this.c = tL_error;
        this.h = str;
        this.d = l01Var;
        this.e = tLObject;
        this.f = jmdVar;
    }

    public jf7(File file, File file2, boolean[] zArr, d8f d8fVar, ze zeVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = d8fVar;
        this.e = zeVar;
        this.h = zArr2;
    }

    public jf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public jf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public jf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public jf7(Runnable[] runnableArr, boolean[] zArr, bl2 bl2Var, vxe vxeVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = bl2Var;
        this.e = vxeVar;
        this.h = str;
        this.f = jArr;
    }
}
