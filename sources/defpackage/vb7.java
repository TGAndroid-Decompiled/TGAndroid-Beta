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
public final class vb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public vb7(w47 w47Var, String str, jxb jxbVar, TLObject tLObject, gg7 gg7Var, wi7 wi7Var) {
        this.a = (byte) 21;
        this.c = w47Var;
        this.h = str;
        this.d = jxbVar;
        this.e = tLObject;
        this.b = gg7Var;
        this.f = wi7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xr7 xr7Var = (xr7) this.b;
        tr7 tr7Var = (tr7) this.c;
        TLObject tLObject = (TLObject) this.d;
        jxb jxbVar = (jxb) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        xr7Var.g.remove(tr7Var);
        if (!tr7Var.e) {
            if (tLObject instanceof qpd) {
                arrayList = ((qpd) tLObject).result;
            } else {
                arrayList = null;
            }
            if (jxbVar != null) {
                dd8.q(jxbVar.text, new StringBuilder("news translate: "));
                String str2 = jxbVar.text;
                if (str2 != null && (str2.contains("QUOTA") || jxbVar.text.contains("PREMIUM") || jxbVar.text.contains("FLOOD"))) {
                    xr7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = tr7Var.b[i];
                if (tr7Var.c.contains(str3)) {
                    fac facVar = (fac) arrayList2.get(i);
                    xr7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, facVar.message)) {
                        facVar.translatedText = tL_textWithEntities;
                        facVar.translatedToLanguage = str;
                        vr7 b = vr7.b(xr7Var.a);
                        String str4 = (String) xr7Var.c.get(xr7.g(facVar));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        ur7 ur7Var = b.f;
                        if (ur7Var != null) {
                            pm.r(ur7Var);
                        }
                        ur7 ur7Var2 = new ur7(b, (byte) 0);
                        b.f = ur7Var2;
                        pm.i3(ur7Var2, 2000L);
                    } else {
                        xr7Var.f.add(str3);
                    }
                    xr7Var.b.a(facVar);
                }
            }
        }
    }

    private final void b() {
        ((x68) this.b).G1((jxb) this.c, (String) this.h, (a01) this.d, (TLObject) this.e, (gyd) this.f);
    }

    private final void c() {
        yf9 yf9Var;
        yf9 yf9Var2;
        k61 k61Var;
        bg9 bg9Var = (bg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        jxb jxbVar = (jxb) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        tr1 tr1Var = bg9Var.k1;
        if ((tr1Var.getCurrentView() instanceof ag9) && (k61Var = ((ag9) tr1Var.getCurrentView()).s) != null) {
            k61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof nhd;
            if (!z && !(tLObject instanceof lrc) && !(tLObject instanceof krc)) {
                if (tLObject instanceof mhd) {
                    gg7.w1(bg9Var.a).o0(false);
                    yf9 yf9Var3 = bg9Var.t1;
                    if (yf9Var3 != null) {
                        yf9Var3.i();
                        bg9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof ohd) || (tLObject instanceof mrc)) && (yf9Var2 = bg9Var.t1) != null) {
                    yf9Var2.f();
                    bg9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            tr1Var.C(tr1Var.b + 1);
            ag9 ag9Var = (ag9) tr1Var.getViewPages()[1];
            if (ag9Var != null) {
                pgf pgfVar = ag9Var.f;
                if (tLObject instanceof lrc) {
                    ag9Var.b = null;
                    ag9Var.c = (lrc) tLObject;
                    ag9Var.d = null;
                    pgfVar.j3.O(false);
                } else if (tLObject instanceof krc) {
                    ag9Var.b((krc) tLObject);
                } else if (z) {
                    ag9Var.b = (nhd) tLObject;
                    ag9Var.c = null;
                    ag9Var.d = null;
                    pgfVar.j3.O(false);
                }
                if (charSequence != null) {
                    xp0 xp0Var = ag9Var.h;
                    ((TextView) xp0Var.b).setText(charSequence);
                    ((TextView) xp0Var.b).getText();
                    xp0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), Integer.MIN_VALUE));
                    if (pgfVar != null) {
                        pgfVar.j3.O(true);
                    }
                }
            }
        } else if (jxbVar != null) {
            if (!bg9Var.n1 && "MESSAGE_ID_REQUIRED".equals(jxbVar.text)) {
                long j = bg9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = wu1.Yd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (nth.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    T.presentFragment(new wu1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(jxbVar.text)) {
                yf9 yf9Var4 = bg9Var.t1;
                if (yf9Var4 != null) {
                    yf9Var4.k();
                }
            } else if ("AD_EXPIRED".equals(jxbVar.text) && (yf9Var = bg9Var.t1) != null) {
                yf9Var.f();
            }
            bg9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb7.run():void");
    }

    public vb7(ww0 ww0Var, File file, bf bfVar, String str, String str2, String str3) {
        this.a = (byte) 3;
        this.b = ww0Var;
        this.f = file;
        this.c = bfVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public vb7(z77 z77Var, File file, AtomicBoolean atomicBoolean, bf bfVar, boolean[] zArr, zl1 zl1Var) {
        this.a = (byte) 20;
        this.b = z77Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = bfVar;
        this.e = zArr;
        this.h = zl1Var;
    }

    public vb7(x68 x68Var, jxb jxbVar, String str, a01 a01Var, TLObject tLObject, gyd gydVar) {
        this.a = (byte) 27;
        this.b = x68Var;
        this.c = jxbVar;
        this.h = str;
        this.d = a01Var;
        this.e = tLObject;
        this.f = gydVar;
    }

    public vb7(File file, File file2, boolean[] zArr, yjf yjfVar, bf bfVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = yjfVar;
        this.e = bfVar;
        this.h = zArr2;
    }

    public vb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public vb7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public vb7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public vb7(Runnable[] runnableArr, boolean[] zArr, oh2 oh2Var, i9f i9fVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = oh2Var;
        this.e = i9fVar;
        this.h = str;
        this.f = jArr;
    }
}
