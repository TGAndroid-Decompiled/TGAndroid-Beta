package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
public final class n4b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public n4b(WalletEngine2 walletEngine2, y7f y7fVar, fce fceVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = y7fVar;
        this.e = fceVar;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        long j;
        boolean z;
        int i;
        long j2;
        int i2;
        String str;
        byte b = this.a;
        hqb hqbVar = hqb.boolTrue;
        SQLiteCursor sQLiteCursor = null;
        sQLiteCursor = null;
        JSONObject jSONObject = null;
        jl9 jl9Var = null;
        m mVar = null;
        r4 = null;
        dmc dmcVar = null;
        int i3 = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.b;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((boolean[]) obj5)[0] = true;
                ((o5b) obj4).Z((String) obj2, (dwb) obj3, new x95((w7f) obj, (byte) 1));
                return;
            case 1:
                xl7 xl7Var = (xl7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                saa saaVar = (saa) obj;
                try {
                    try {
                        sQLiteCursor = xl7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i4 = 0;
                        long j3 = 0;
                        while (sQLiteCursor.next()) {
                            try {
                                try {
                                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                    if (byteBufferValue != null) {
                                        TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        if (TLdeserialize != null) {
                                            arrayList.add(TLdeserialize);
                                        }
                                        byteBufferValue.reuse();
                                        i4 = (int) sQLiteCursor.longValue(1);
                                        j3 = sQLiteCursor.longValue(2);
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    i = i4;
                                    z = true;
                                    j = j3;
                                    tg4.g(e, z);
                                    j2 = j;
                                    i2 = i;
                                    nm.h3(new tf(saaVar, arrayList, i2, j2, arrayList3, arrayList2));
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                i = i4;
                                j = j3;
                                z = true;
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj6 = arrayList.get(i5);
                            i5++;
                            cic cicVar = ((TL_stars.StarGift) obj6).released_by;
                            if (cicVar != null) {
                                long n = fj3.n(cicVar);
                                int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                                if (i6 > 0) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (i6 < 0) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                        }
                        if (!arrayList5.isEmpty()) {
                            xl7Var.S(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            xl7Var.n0(arrayList4, arrayList3, false);
                        }
                        sQLiteCursor.dispose();
                        j2 = j3;
                        i2 = i4;
                    } catch (Exception e3) {
                        e = e3;
                        j = 0;
                        z = true;
                        i = 0;
                    }
                    nm.h3(new tf(saaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                TLObject tLObject = (TLObject) obj2;
                f7c f7cVar = (f7c) obj3;
                d8f d8fVar = (d8f) obj;
                int i7 = ((o5b) obj4).a;
                ((ze) obj5).dismiss();
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    gj7.w1(i7).q4(ifdVar.users, false);
                    gj7.w1(i7).j4(ifdVar.chats, false);
                    while (i3 < ifdVar.gifts.size()) {
                        dmc dmcVar2 = ifdVar.gifts.get(i3);
                        if (((f7cVar instanceof i7c) && ((i7c) f7cVar).msg_id == dmcVar2.msg_id) || ((f7cVar instanceof g7c) && ((g7c) f7cVar).saved_id == dmcVar2.saved_id)) {
                            dmcVar = dmcVar2;
                        } else {
                            i3++;
                        }
                    }
                }
                d8fVar.a(dmcVar);
                return;
            case 3:
                o5b o5bVar = (o5b) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                w7f w7fVar = (w7f) obj;
                TLObject tLObject2 = (TLObject) obj2;
                z4c z4cVar = (z4c) obj3;
                if (tL_error != null) {
                    w7fVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject2 instanceof yed) {
                    yed yedVar = (yed) tLObject2;
                    yedVar.invoice.recurring = true;
                    gj7.w1(o5bVar.a).q4(yedVar.users, false);
                    mVar = new m(yedVar, z4cVar, null);
                } else if (tLObject2 instanceof cfd) {
                    mVar = new m((cfd) tLObject2);
                }
                if (mVar != null) {
                    mVar.d1 = new saa(w7fVar, (byte) 13);
                    e R = LaunchActivity.R();
                    if (R != 0) {
                        if (nm.w1(R)) {
                            ?? obj7 = new Object();
                            obj7.a = true;
                            R.showAsSheet(mVar, obj7);
                            return;
                        }
                        R.presentFragment(mVar);
                        return;
                    }
                    return;
                }
                w7fVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 4:
                List list = (List) obj4;
                w7f w7fVar2 = (w7f) obj;
                u8c u8cVar = (u8c) obj5;
                uqc uqcVar = (uqc) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    tg4.b("StarsController.buy queryProductDetails done: no products");
                    nm.h3(new q95(w7fVar2, (byte) 4));
                    return;
                }
                ix8 ix8Var = (ix8) list.get(0);
                fx8 a = ix8Var.a();
                if (a == null) {
                    tg4.b("StarsController.buy queryProductDetails done: no details");
                    nm.h3(new q95(w7fVar2, (byte) 5));
                    return;
                }
                u8cVar.currency = a.c;
                u8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a.b / 1000000.0d));
                ck0.h().c(ix8Var.c, new px(w7fVar2, (byte) 17));
                ck0.h().h = new q95(w7fVar2, (byte) 6);
                tg4.b("StarsController.buy launchBillingFlow");
                ck0 h = ck0.h();
                j5 a2 = j5.a(b6f.w0);
                fj2 fj2Var = new fj2((byte) 9, false);
                fj2Var.m0((ix8) list.get(0));
                h.k(activity, a2, u8cVar, Collections.singletonList(fj2Var.r()));
                return;
            case 5:
                tcb tcbVar = (tcb) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                tcbVar.i2 = 0;
                String str3 = tcbVar.h2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 == null && emb.d(hqbVar, tLObject3)) {
                        textView.setText(ki6.M0(2131748877, null));
                        cke.X(textView, aje.q6, tcbVar.K0);
                        tcbVar.j2 = true;
                        return;
                    }
                    textView.setText(ki6.M0(2131748872, null));
                    cke.X(textView, aje.j7, tcbVar.K0);
                    tcbVar.j2 = false;
                    return;
                }
                return;
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((i0e) obj5).emoticon;
                zcb zcbVar = ((ycb) obj4).a;
                if (str4.equals(zcbVar.V)) {
                    zcbVar.S = 0;
                    if (tLObject4 instanceof eed) {
                        eed eedVar = (eed) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = eedVar.stickers.size();
                        while (i3 < size3) {
                            TLRPC.Document document = eedVar.stickers.get(i3);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                            i3++;
                        }
                        if (size2 != arrayList6.size()) {
                            zcbVar.M.put(arrayList6, zcbVar.V);
                            if (size2 == 0) {
                                zcbVar.N.add(arrayList6);
                            }
                            zcbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                xhb xhbVar = (xhb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                d8e d8eVar = (d8e) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                cib cibVar = xhbVar.d0;
                ((ze) obj5).dismiss();
                if (tLObject5 instanceof rgd) {
                    t33[] t33VarArr = new t33[1];
                    Context context = xhbVar.getContext();
                    int i8 = cib.W1;
                    int i9 = cibVar.a;
                    rgd rgdVar = (rgd) tLObject5;
                    if (!cibVar.E1) {
                        jl9Var = new jl9(xhbVar, t33VarArr, (byte) 23);
                    }
                    t33 t33Var = new t33(context, i9, d8eVar, rgdVar, jl9Var, new x73());
                    t33VarArr[0] = t33Var;
                    t33Var.show();
                    return;
                } else if (tL_error3 != null) {
                    uy0 uy0Var = cibVar.c;
                    int i10 = cib.W1;
                    new u41(uy0Var, cibVar.K0).g0(tL_error3, true);
                    return;
                } else {
                    return;
                }
            case 8:
                anb anbVar = (anb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                rzc rzcVar = (rzc) obj2;
                gqb gqbVar = (gqb) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (emb.d(hqbVar, tLObject6)) {
                        n41 I = u41.b0(T).I(2131624048, ki6.M0(2131746422, null), ki6.M0(2131746421, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (rzcVar != null) {
                        int i11 = rzcVar.flags2;
                        if (gqbVar == null) {
                            rzcVar.flags2 = i11 & (-33);
                        } else {
                            rzcVar.flags2 = i11 | 32;
                        }
                        rzcVar.birthday = gqbVar;
                        xl7.b0(anbVar.a).q2(rzcVar, false);
                    }
                    if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(anbVar.b.getContext());
                        String M0 = ki6.M0(2131746418, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131746419, null);
                        h50.v(null, 2131747396, alertDialog$Builder, null);
                        return;
                    }
                    du2.v(null, 2131743328, u41.b0(T), 2131624012, 36);
                    return;
                }
                return;
            case 9:
                ((qne) obj4).k((ViewGroup) obj5, (wie) obj2, (tn0) obj3, (kjb) obj);
                return;
            case 10:
                nwe nweVar = (nwe) obj4;
                gj7 gj7Var = (gj7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                g16 g16Var = (g16) obj3;
                g16 g16Var2 = (g16) obj;
                yv1 yv1Var = nweVar.s;
                if (gj7Var.t2(nweVar.f, tL_forumTopic.id, null)) {
                    g16Var.v();
                    xx7.n(nweVar.e).G(nweVar.f, tL_forumTopic.id, false);
                    if (u41.a(yv1Var)) {
                        u41.z(yv1Var, 4, 0, nweVar.h).j();
                        return;
                    }
                    return;
                }
                g16Var.N(g16Var2);
                return;
            case 11:
                i0f i0fVar = (i0f) obj4;
                xa7 xa7Var = (xa7) obj5;
                String str5 = (String) obj2;
                o31 o31Var = (o31) obj3;
                xa7Var.k.originalLanguage = str5;
                i0fVar.getMessagesStorage().d2(o31Var.a, xa7Var.k);
                i0fVar.Q.remove(o31Var);
                ((vq2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (w7f) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((y7f) obj5, (fce) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                cvf cvfVar = (cvf) obj3;
                String str6 = (String) obj2;
                yv0 yv0Var = (yv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z2 = y21.a;
                    webView.onPause();
                    webView.destroy();
                    nm.F2(webView);
                    nm.F2(cvfVar);
                    try {
                        jSONObject = twh.c(str6);
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                    }
                    yv0Var.a(jSONObject);
                    return;
                }
                return;
        }
    }

    public n4b(tcb tcbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = tcbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public n4b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public n4b(List list, w7f w7fVar, u8c u8cVar, uqc uqcVar, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = w7fVar;
        this.c = u8cVar;
        this.d = uqcVar;
        this.e = activity;
    }

    public n4b(o5b o5bVar, TLRPC.TL_error tL_error, w7f w7fVar, TLObject tLObject, z4c z4cVar) {
        this.a = (byte) 3;
        this.b = o5bVar;
        this.c = tL_error;
        this.f = w7fVar;
        this.d = tLObject;
        this.e = z4cVar;
    }

    public n4b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, w7f w7fVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = w7fVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public n4b(boolean[] zArr, WebView webView, cvf cvfVar, String str, yv0 yv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = cvfVar;
        this.d = str;
        this.f = yv0Var;
    }
}
