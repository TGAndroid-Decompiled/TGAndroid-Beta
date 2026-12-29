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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class oe5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public oe5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        em1 em1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nm.h3(new me5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (j35) obj, (byte) 1));
                return;
            case 1:
                dk5 dk5Var = (dk5) obj3;
                String str = (String) obj;
                ek5 ek5Var = dk5Var.r;
                if (Objects.equals(dk5Var.h, (String) obj2) && (tLObject instanceof wed)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<juc> arrayList2 = ((wed) tLObject).sets;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        juc jucVar = arrayList2.get(i2);
                        i2++;
                        juc jucVar2 = jucVar;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = jucVar2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = jucVar2.covers;
                        if (!ek5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList u0 = zz6.e0(ek5.i0(ek5Var)).u0(ek5Var.m0());
                    int size2 = u0.size();
                    while (i < size2) {
                        Object obj4 = u0.get(i);
                        i++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    nm.h3(new me5(dk5Var, arrayList, arrayList3, str, (byte) 4));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.I1;
                nm.h3(new j35((LaunchActivity) obj3, tLObject, (e5e) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.I1;
                nm.h3(new j35((LaunchActivity) obj3, (m66) obj2, tLObject, (q4d) obj, tL_error, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.I1;
                nm.h3(new j35((LaunchActivity) obj3, tLObject, (ze) obj2, (m66) obj, tL_error, (byte) 14));
                return;
            case 5:
                nm.h3(new j35((Object) ((dd6) obj3), tL_error, (Object) tLObject, (Object) ((i7c) obj2), (Object) ((String) obj), (byte) 15));
                return;
            case 6:
                nm.h3(new hz5((lk6) obj3, (ze[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 24));
                return;
            case 7:
                nm.h3(new j35((axa) ((vm6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((rrd) obj), (byte) 17));
                return;
            case 8:
                nm.h3(new j35((axa) ((bo6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((nqd) obj), (byte) 18));
                return;
            case 9:
                nm.h3(new j35((axa) ((bo6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((dpd) obj), (byte) 19));
                return;
            case 10:
                nm.h3(new j35((uo6) obj3, tLObject, (f7c) obj2, (ebc) obj, tL_error, (byte) 21));
                return;
            case 11:
                ((ds6) obj3).e((bs6) obj2, (dee) obj, tLObject, tL_error);
                return;
            case 12:
                ((ds6) obj3).e((bs6) obj2, (fee) obj, tLObject, tL_error);
                return;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                return;
            case 14:
                zz6 zz6Var = (zz6) obj3;
                a0e a0eVar = (a0e) obj;
                if (tL_error != null && rh4.r(tL_error.text) && obj2 != null) {
                    zz6Var.getFileRefController().u(new Object[]{a0eVar}, obj2);
                    return;
                } else {
                    nm.h3(new mz6(zz6Var, (byte) 6));
                    return;
                }
            case 15:
                zz6 zz6Var2 = (zz6) obj3;
                j5e j5eVar = (j5e) obj;
                if (tL_error != null && rh4.r(tL_error.text) && obj2 != null) {
                    zz6Var2.getFileRefController().u(new Object[]{j5eVar}, obj2);
                    return;
                }
                return;
            case 16:
                nm.h3(new f57(tL_error, (w61) obj3, (j81) obj2, (Runnable) obj, (byte) 5));
                return;
            case 17:
                je7 je7Var = (je7) obj3;
                String str6 = (String) obj2;
                mce mceVar = (mce) obj;
                je7Var.getClass();
                if (tLObject instanceof ztc) {
                    try {
                        em1Var = sbb.n0(new JSONObject(((ztc) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof buc) {
                    nm.h3(new y57(je7Var, (buc) tLObject, (byte) 5));
                }
                nm.h3(new j35((Object) je7Var, tL_error, (Object) em1Var, (Object) str6, (Object) mceVar, (byte) 22));
                return;
            case 18:
                ge7 ge7Var = (ge7) obj3;
                String str7 = (String) obj2;
                uy uyVar = (uy) obj;
                if (tLObject instanceof ztc) {
                    try {
                        em1Var = sbb.n0(new JSONObject(((ztc) tLObject).json.data), ge7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof buc) {
                    Toast.makeText(ge7Var.getContext(), ((buc) tLObject).error, 1).show();
                }
                nm.h3(new f57(ge7Var, em1Var, str7, uyVar, (byte) 6));
                return;
            case 19:
                mk7 mk7Var = (mk7) obj3;
                e eVar = (e) obj2;
                uyd uydVar = (uyd) obj;
                if (tL_error != null) {
                    nm.h3(new jg7(mk7Var, tL_error, eVar, uydVar, (byte) 2));
                    return;
                } else if (tLObject instanceof efd) {
                    efd efdVar = (efd) tLObject;
                    mk7Var.d4(efdVar.updates, false);
                    nm.h3(new pg2(mk7Var, efdVar, (byte) 8));
                    return;
                } else {
                    return;
                }
            case 20:
                mk7 mk7Var2 = (mk7) obj3;
                e eVar2 = (e) obj2;
                ysd ysdVar = (ysd) obj;
                if (tL_error != null) {
                    nm.h3(new jg7(mk7Var2, tL_error, eVar2, ysdVar, (byte) 1));
                    return;
                }
                y1d y1dVar = (y1d) tLObject;
                mk7Var2.d4(y1dVar, false);
                nm.h3(new y57(mk7Var2, y1dVar, (byte) 21));
                return;
            case 21:
                mk7 mk7Var3 = (mk7) obj3;
                i5e i5eVar = (i5e) obj;
                if (tL_error != null && rh4.r(tL_error.text)) {
                    mk7Var3.getFileRefController().u(new Object[]{i5eVar}, obj2);
                    return;
                }
                return;
            case 22:
                nm.h3(new j35((Object) ((mk7) obj3), tL_error, (Object) tLObject, (Object) ((Long) obj2), (Object) ((w24) obj), (byte) 25));
                return;
            case 23:
                mk7 mk7Var4 = (mk7) obj3;
                dxb dxbVar = (dxb) obj2;
                String str8 = (String) obj;
                if (mob.d(psb.boolTrue, tLObject) && dxbVar != null) {
                    nm.h3(new kh7(mk7Var4, dxbVar, str8, (byte) 4));
                    return;
                }
                return;
            case 24:
                mk7 mk7Var5 = (mk7) obj3;
                bxb bxbVar = (bxb) obj2;
                k2d k2dVar = (k2d) obj;
                if (tLObject != null) {
                    qcd qcdVar = (qcd) tLObject;
                    boolean T = qe2.T(bxbVar);
                    int i3 = qcdVar.pts;
                    int i4 = qcdVar.pts_count;
                    if (T) {
                        mk7Var5.a4(i3, i4, bxbVar.id);
                    } else {
                        mk7Var5.b4(i3, -1, i4);
                    }
                    cn7 messagesStorage = mk7Var5.getMessagesStorage();
                    if (bxbVar != null) {
                        j = -bxbVar.id;
                    } else {
                        j = k2dVar.id;
                    }
                    messagesStorage.k2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 25:
                mk7 mk7Var6 = (mk7) obj3;
                lh7 lh7Var = (lh7) obj2;
                ac2 ac2Var = (ac2) obj;
                mk7Var6.getClass();
                if (tLObject != null) {
                    mk7Var6.d4((y1d) tLObject, false);
                    nm.h3(new ei7(mk7Var6, (byte) 11));
                    if (lh7Var != null) {
                        lh7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (ac2Var != null) {
                        ac2Var.run();
                        return;
                    }
                    return;
                } else if (lh7Var != null) {
                    lh7Var.run();
                    return;
                } else {
                    return;
                }
            case 26:
                nm.h3(new rm7((qt7) obj3, (ead) tLObject, (t5c) obj2, tL_error, (gwd) obj, (byte) 1));
                return;
            case 27:
                nm.h3(new f57((ov7) obj3, (ev) obj2, tLObject, (ic5) obj, (byte) 14));
                return;
            case 28:
                nm.h3(new rm7((ib8) obj3, tL_error, (Bundle) obj2, tLObject, (rrd) obj, (byte) 4));
                return;
            default:
                m mVar = (m) obj3;
                lv7 lv7Var = (lv7) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                mVar.getClass();
                if (tLObject instanceof gjd) {
                    nm.h3(new s28(mVar, (gjd) tLObject, lv7Var, (byte) 8));
                    return;
                } else {
                    nm.h3(new s28(mVar, tL_error, tLMethod, (byte) 9));
                    return;
                }
        }
    }
}
