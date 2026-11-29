package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class e88 implements rfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public e88(mwc mwcVar, rfc rfcVar, c cVar, d55 d55Var) {
        this.a = (byte) 14;
        this.b = mwcVar;
        this.c = rfcVar;
        this.d = d55Var;
    }

    @Override
    public final void a(Object obj) {
        m8b m8bVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        d41 j;
        String str;
        byte b = this.a;
        int i = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                h88 h88Var = (h88) obj4;
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add((TLRPC.InputStickerSet) obj);
                qz3 qz3Var = new qz3(((lfb) obj3).f, h88Var.getContext(), (f73) obj2, arrayList2);
                s88 s88Var = h88Var.z0.G1;
                if (s88Var != null) {
                    ((cfb) s88Var).h(qz3Var);
                    return;
                }
                return;
            case 1:
                r88 r88Var = (r88) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj2;
                rfc rfcVar = (rfc) obj;
                x88 x88Var = r88Var.x;
                if ((storyItem instanceof l8b) && (m8bVar = ((l8b) storyItem).a) != null) {
                    kf7 kf7Var = new kf7(m8bVar, storyItem2, rfcVar, (byte) 25);
                    if (m8bVar.F != 0) {
                        ConnectionsManager.getInstance(m8bVar.c).cancelRequest(m8bVar.F, true);
                        m8bVar.F = 0;
                    }
                    m8bVar.C = false;
                    m8bVar.D = false;
                    m8bVar.H(kf7Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = ye7.t1(x88Var.s2).k1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(x88Var.s2).sendRequest(tL_stories_getStoriesByID, new e85(r88Var, storyItem, rfcVar, (byte) 27));
                return;
            case 2:
                t8b t8bVar = (t8b) obj;
                x88 x88Var2 = ((r88) obj4).x;
                x88Var2.I1.b(t8bVar.a, x88Var2.r1, (TL_stories.StoryItem) obj3);
                b10.v(nd6.a0(null, null, 2131744356, t8bVar.b), new d41(x88Var2.S0, (f73) obj2), 2131623990, 36);
                return;
            case 3:
                zu8 zu8Var = (zu8) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap = new HashMap();
                Iterator it = ((HashSet) obj3).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = g4a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = g4a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = cv8.s;
                        fd4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap.put(num, j2);
                }
                HashMap hashMap2 = new HashMap();
                for (Map.Entry entry : hashMap.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    zu8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new av8(new Runnable[]{new lr8(zu8Var, imageReceiver, (byte) 17)});
                    imageReceiver.d0(ep5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap2.put(num2, imageReceiver);
                }
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    Integer num3 = (Integer) arrayList3.get(i2);
                    num3.getClass();
                    zu8Var.d.add((bv8) hashMap2.get(num3));
                }
                zu8Var.g[0] = true;
                zu8Var.a();
                return;
            case 4:
                sw9 sw9Var = (sw9) obj4;
                ye7 ye7Var = (ye7) obj3;
                String str2 = (String) obj2;
                Long l = (Long) obj;
                if (l == null) {
                    sw9Var.a(null);
                    return;
                }
                TLObject c2 = ye7Var.c2(l.longValue());
                if (c2 instanceof TLRPC.User) {
                    sw9Var.a(new tw9(str2, (TLRPC.User) c2));
                    return;
                } else if (c2 instanceof TLRPC.Chat) {
                    sw9Var.a(new uw9(str2, (TLRPC.Chat) c2));
                    return;
                } else {
                    return;
                }
            case 5:
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                int i3 = ((g4a) obj4).W;
                ArrayList t0 = iu6.d0(i3).t0(5);
                HashSet hashSet = new HashSet();
                String I3 = hm.I3((String) obj3);
                String concat = " ".concat(I3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String I32 = hm.I3(tL_messages_stickerSet2.set.title);
                            if (I32.startsWith(I3) || I32.contains(concat)) {
                                arrayList4.add(new d4a(I32));
                                arrayList4.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList5 = iu6.d0(i3).t0[1];
                if (arrayList5 != null) {
                    while (i < arrayList5.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList5.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String I33 = hm.I3(stickerSetCovered.set.title);
                            if (I33.startsWith(I3) || I33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = iu6.d0(i3).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (m0 != null) {
                                        arrayList = m0.documents;
                                    } else {
                                        arrayList = null;
                                    }
                                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                    arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                } else {
                                    arrayList = stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList4.add(new d4a(stickerSetCovered.set.title));
                                    arrayList4.addAll(arrayList);
                                    hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i++;
                    }
                }
                runnable.run();
                return;
            case 6:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                wm.g(((g4a) obj4).W).f(arrayList6);
                int size = arrayList6.size();
                while (i < size) {
                    Object obj5 = arrayList6.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj5).id));
                }
                runnable2.run();
                return;
            case 7:
                sxa sxaVar = (sxa) obj4;
                l11 l11Var = (l11) obj;
                l11Var.d();
                sxaVar.l1(((Long) obj3).longValue(), new e88(sxaVar, l11Var, (uy4[]) obj2, (byte) 9));
                return;
            case 8:
                sxa sxaVar2 = (sxa) obj4;
                uy4 uy4Var = (uy4) obj2;
                String str3 = (String) obj;
                ((l11) obj3).b();
                if (!c.K(str3)) {
                    if (str3 != null) {
                        if (uy4Var != null) {
                            j = new d41(uy4Var.c, sxaVar2.J0);
                        } else {
                            j = sxaVar2.j();
                        }
                        j.f0(str3, false);
                        return;
                    }
                    if (uy4Var != null) {
                        uy4Var.dismiss();
                    }
                    sxaVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof ytc) {
                        ((ytc) S).S0();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                sxa sxaVar3 = (sxa) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((l11) obj3).b();
                ((uy4[]) obj2)[0].dismiss();
                if (tL_error != null) {
                    hm.c3(new naa(sxaVar3, tL_error, (byte) 16));
                    return;
                } else {
                    sxaVar3.dismiss();
                    return;
                }
            case 10:
                ie ieVar = (ie) obj3;
                s7b s7bVar = (s7b) obj2;
                ((ie) obj4).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ieVar.dismiss();
                    return;
                }
                s7bVar.setErrorText(".");
                hm.A3(-6.0f, s7bVar, null);
                xx0.APP_ERROR.a();
                hm.E3(s7bVar);
                return;
            case 11:
                rfc rfcVar2 = (rfc) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                ((ie) obj4).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    rfcVar2.a(inputPeer);
                    return;
                }
                return;
            case 12:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj4;
                vh5 vh5Var = (vh5) obj3;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    vh5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 13:
                pn7[] pn7VarArr = (pn7[]) obj3;
                wqb wqbVar = (wqb) obj2;
                String str4 = (String) obj;
                ((c61) obj4).setLoading(false);
                if (!c.K(str4)) {
                    if (!TextUtils.isEmpty(str4)) {
                        new d41(pn7VarArr[0].F, wqbVar).f0(str4, false);
                        return;
                    } else {
                        pn7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 14:
                ((mwc) obj4).f0((rfc) obj3, (d55) obj2, (v45) obj);
                return;
            case 15:
                rxc rxcVar = (rxc) obj4;
                c cVar = (c) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str5 = (String) obj;
                if (!rxcVar.r) {
                    if (!TextUtils.isEmpty(str5) && c.b(rxcVar.f, cVar.x())) {
                        n45 n45Var = new n45(cVar, str5, rxcVar.e, null, new nv0(rxcVar, cVar, user, str5));
                        cVar.A0(n45Var);
                        rxcVar.n = new qi4(n45Var, (byte) 26);
                        return;
                    }
                    rxcVar.h = false;
                    rxcVar.a0.setLoading(false);
                    d41 b0 = d41.b0(rxcVar);
                    if (TextUtils.isEmpty(str5)) {
                        str = nd6.M0(2131742638, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 16:
                ((rx8) ((View) obj)).z((TLRPC.User) obj4, null, (CharSequence) obj3, (CharSequence) obj2, false, false);
                return;
            default:
                pn7 pn7Var = (pn7) obj3;
                wqb wqbVar2 = (wqb) obj2;
                String str6 = (String) obj;
                ((c61) obj4).setLoading(false);
                if (str6 == null) {
                    pn7Var.dismiss();
                    return;
                } else {
                    d41.d0(str6, pn7Var.F, wqbVar2);
                    return;
                }
        }
    }

    public e88(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
