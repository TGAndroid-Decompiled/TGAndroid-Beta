package defpackage;

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class ub5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ub5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        long j;
        byte b = this.a;
        ll1 ll1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                pm.h3(new tb5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (t05) obj, (byte) 1));
                return;
            case 1:
                bh5 bh5Var = (bh5) obj3;
                String str = (String) obj;
                ch5 ch5Var = bh5Var.r;
                if (Objects.equals(bh5Var.h, (String) obj2) && (tLObject instanceof dnd)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<szc> arrayList2 = ((dnd) tLObject).sets;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        szc szcVar = arrayList2.get(i2);
                        i2++;
                        szc szcVar2 = szcVar;
                        dpd dpdVar = new dpd();
                        rzc rzcVar = szcVar2.set;
                        dpdVar.set = rzcVar;
                        dpdVar.documents = szcVar2.covers;
                        if (!ch5Var.R || rzcVar.emojis) {
                            arrayList.add(dpdVar);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList u0 = cw6.e0(ch5.f0(ch5Var)).u0(ch5Var.l0());
                    int size2 = u0.size();
                    while (i < size2) {
                        Object obj4 = u0.get(i);
                        i++;
                        dpd dpdVar2 = (dpd) obj4;
                        String str2 = dpdVar2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || dpdVar2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(dpdVar2);
                        }
                    }
                    pm.h3(new tb5(bh5Var, arrayList, arrayList3, str, (byte) 4));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.I1;
                pm.h3(new t05((LaunchActivity) obj3, tLObject, (fee) obj2, (String) obj, jxbVar, (byte) 14));
                return;
            case 3:
                String str4 = LaunchActivity.I1;
                pm.h3(new t05((LaunchActivity) obj3, (b36) obj2, tLObject, (mbd) obj, jxbVar, (byte) 12));
                return;
            case 4:
                String str5 = LaunchActivity.I1;
                pm.h3(new t05((LaunchActivity) obj3, tLObject, (bf) obj2, (b36) obj, jxbVar, (byte) 11));
                return;
            case 5:
                pm.h3(new t05((Object) ((p96) obj3), jxbVar, (Object) tLObject, (Object) ((m2c) obj2), (Object) ((String) obj), (byte) 15));
                return;
            case 6:
                pm.h3(new vv5((vg6) obj3, (bf[]) obj2, (mgc) obj, (byte) 24));
                return;
            case 7:
                pm.h3(new t05((iqa) ((ej6) obj3), tLObject, (Bundle) obj2, jxbVar, (TLMethod) ((t0e) obj), (byte) 17));
                return;
            case 8:
                pm.h3(new t05((iqa) ((kk6) obj3), tLObject, (Bundle) obj2, jxbVar, (TLMethod) ((pzd) obj), (byte) 19));
                return;
            case 9:
                pm.h3(new t05((iqa) ((kk6) obj3), tLObject, (Bundle) obj2, jxbVar, (TLMethod) ((fyd) obj), (byte) 18));
                return;
            case 10:
                pm.h3(new t05((dl6) obj3, tLObject, (j2c) obj2, (i7c) obj, jxbVar, (byte) 21));
                return;
            case 11:
                ((ko6) obj3).e((io6) obj2, (ene) obj, tLObject, jxbVar);
                return;
            case 12:
                ((ko6) obj3).e((io6) obj2, (gne) obj, tLObject, jxbVar);
                return;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(jxbVar);
                ((CountDownLatch) obj).countDown();
                return;
            case 14:
                cw6 cw6Var = (cw6) obj3;
                b9e b9eVar = (b9e) obj;
                if (jxbVar != null && nf4.r(jxbVar.text) && obj2 != null) {
                    cw6Var.getFileRefController().u(new Object[]{b9eVar}, obj2);
                    return;
                } else {
                    pm.h3(new rv6(cw6Var, (byte) 8));
                    return;
                }
            case 15:
                cw6 cw6Var2 = (cw6) obj3;
                kee keeVar = (kee) obj;
                if (jxbVar != null && nf4.r(jxbVar.text) && obj2 != null) {
                    cw6Var2.getFileRefController().u(new Object[]{keeVar}, obj2);
                    return;
                }
                return;
            case 16:
                pm.h3(new h17(jxbVar, (k61) obj3, (x71) obj2, (Runnable) obj, (byte) 5));
                return;
            case 17:
                da7 da7Var = (da7) obj3;
                String str6 = (String) obj2;
                nle nleVar = (nle) obj;
                da7Var.getClass();
                if (tLObject instanceof hzc) {
                    try {
                        ll1Var = t4b.m0(new JSONObject(((hzc) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof jzc) {
                    pm.h3(new a27(da7Var, (jzc) tLObject, (byte) 5));
                }
                pm.h3(new t05((Object) da7Var, jxbVar, (Object) ll1Var, (Object) str6, (Object) nleVar, (byte) 22));
                return;
            case 18:
                ba7 ba7Var = (ba7) obj3;
                String str7 = (String) obj2;
                qy qyVar = (qy) obj;
                if (tLObject instanceof hzc) {
                    try {
                        ll1Var = t4b.m0(new JSONObject(((hzc) tLObject).json.data), ba7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof jzc) {
                    Toast.makeText(ba7Var.getContext(), ((jzc) tLObject).error, 1).show();
                }
                pm.h3(new h17(ba7Var, ll1Var, str7, qyVar, (byte) 6));
                return;
            case 19:
                gg7 gg7Var = (gg7) obj3;
                e eVar = (e) obj2;
                v7e v7eVar = (v7e) obj;
                if (jxbVar != null) {
                    pm.h3(new ic7(gg7Var, jxbVar, eVar, v7eVar, (byte) 1));
                    return;
                } else if (tLObject instanceof lnd) {
                    lnd lndVar = (lnd) tLObject;
                    gg7Var.d4(lndVar.updates, false);
                    pm.h3(new cf2(gg7Var, lndVar, (byte) 8));
                    return;
                } else {
                    return;
                }
            case 20:
                gg7 gg7Var2 = (gg7) obj3;
                e eVar2 = (e) obj2;
                a2e a2eVar = (a2e) obj;
                if (jxbVar != null) {
                    pm.h3(new ic7(gg7Var2, jxbVar, eVar2, a2eVar, (byte) 2));
                    return;
                }
                g8d g8dVar = (g8d) tLObject;
                gg7Var2.d4(g8dVar, false);
                pm.h3(new a27(gg7Var2, g8dVar, (byte) 23));
                return;
            case 21:
                gg7 gg7Var3 = (gg7) obj3;
                jee jeeVar = (jee) obj;
                if (jxbVar != null && nf4.r(jxbVar.text)) {
                    gg7Var3.getFileRefController().u(new Object[]{jeeVar}, obj2);
                    return;
                }
                return;
            case 22:
                pm.h3(new t05((Object) ((gg7) obj3), jxbVar, (Object) tLObject, (Object) ((Long) obj2), (Object) ((c14) obj), (byte) 25));
                return;
            case 23:
                gg7 gg7Var4 = (gg7) obj3;
                lqb lqbVar = (lqb) obj2;
                String str8 = (String) obj;
                if (loa.d(flb.boolTrue, tLObject) && lqbVar != null) {
                    pm.h3(new xc7(gg7Var4, lqbVar, str8, (byte) 4));
                    return;
                }
                return;
            case 24:
                gg7 gg7Var5 = (gg7) obj3;
                iqb iqbVar = (iqb) obj2;
                s8d s8dVar = (s8d) obj;
                if (tLObject != null) {
                    wkd wkdVar = (wkd) tLObject;
                    boolean T = gd2.T(iqbVar);
                    int i3 = wkdVar.pts;
                    int i4 = wkdVar.pts_count;
                    if (T) {
                        gg7Var5.a4(i3, i4, iqbVar.id);
                    } else {
                        gg7Var5.b4(i3, -1, i4);
                    }
                    wi7 messagesStorage = gg7Var5.getMessagesStorage();
                    if (iqbVar != null) {
                        j = -iqbVar.id;
                    } else {
                        j = s8dVar.id;
                    }
                    messagesStorage.k2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 25:
                gg7 gg7Var6 = (gg7) obj3;
                kd7 kd7Var = (kd7) obj2;
                sa2 sa2Var = (sa2) obj;
                gg7Var6.getClass();
                if (tLObject != null) {
                    gg7Var6.d4((g8d) tLObject, false);
                    pm.h3(new je7(gg7Var6, (byte) 7));
                    if (kd7Var != null) {
                        kd7Var.run();
                        return;
                    }
                    return;
                } else if (jxbVar != null && !"CHAT_NOT_MODIFIED".equals(jxbVar.text)) {
                    if (sa2Var != null) {
                        sa2Var.run();
                        return;
                    }
                    return;
                } else if (kd7Var != null) {
                    kd7Var.run();
                    return;
                } else {
                    return;
                }
            case 26:
                pm.h3(new li7((kp7) obj3, (gid) tLObject, (x0c) obj2, jxbVar, (i5e) obj, (byte) 1));
                return;
            case 27:
                pm.h3(new h17((sca) obj3, (fv) obj2, tLObject, (o95) obj, (byte) 14));
                return;
            case 28:
                pm.h3(new li7((t68) obj3, jxbVar, (Bundle) obj2, tLObject, (t0e) obj, (byte) 4));
                return;
            default:
                m mVar = (m) obj3;
                dr7 dr7Var = (dr7) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                mVar.getClass();
                if (tLObject instanceof asd) {
                    pm.h3(new ky7(mVar, (asd) tLObject, dr7Var, (byte) 8));
                    return;
                } else {
                    pm.h3(new ky7(mVar, jxbVar, tLMethod, (byte) 9));
                    return;
                }
        }
    }
}
