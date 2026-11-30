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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class uu7 implements gfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uu7(cwc cwcVar, gfc gfcVar, c cVar, h45 h45Var) {
        this.a = (byte) 15;
        this.b = cwcVar;
        this.c = gfcVar;
        this.d = h45Var;
    }

    @Override
    public final void a(Object obj) {
        int i;
        f8b f8bVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        e31 j;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                Boolean bool = (Boolean) obj3;
                String str2 = (String) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749573;
                } else if (bool.booleanValue()) {
                    i = 2131749570;
                } else {
                    i = 2131749571;
                }
                ev7.v(tL_starGiftUnique, sc6.a0(null, null, i, str2));
                return;
            case 1:
                w78 w78Var = (w78) obj4;
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add((TLRPC.InputStickerSet) obj);
                uy3 uy3Var = new uy3(((cfb) obj3).f, w78Var.getContext(), (g63) obj2, arrayList2);
                i88 i88Var = w78Var.z0.A1;
                if (i88Var != null) {
                    ((teb) i88Var).h(uy3Var);
                    return;
                }
                return;
            case 2:
                h88 h88Var = (h88) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj2;
                gfc gfcVar = (gfc) obj;
                m88 m88Var = h88Var.x;
                if ((storyItem instanceof e8b) && (f8bVar = ((e8b) storyItem).a) != null) {
                    a88 a88Var = new a88(f8bVar, storyItem2, gfcVar, (byte) 0);
                    if (f8bVar.F != 0) {
                        ConnectionsManager.getInstance(f8bVar.c).cancelRequest(f8bVar.F, true);
                        f8bVar.F = 0;
                    }
                    f8bVar.C = false;
                    f8bVar.D = false;
                    f8bVar.H(a88Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = ce7.s1(m88Var.m2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(m88Var.m2).sendRequest(tL_stories_getStoriesByID, new j75(h88Var, storyItem, gfcVar, (byte) 28));
                return;
            case 3:
                m8b m8bVar = (m8b) obj;
                m88 m88Var2 = ((h88) obj4).x;
                m88Var2.C1.b(m8bVar.a, m88Var2.l1, (TL_stories.StoryItem) obj3);
                b00.v(sc6.a0(null, null, 2131744380, m8bVar.b), new e31(m88Var2.M0, (g63) obj2), 2131623990, 36);
                return;
            case 4:
                qu8 qu8Var = (qu8) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap = new HashMap();
                Iterator it = ((HashSet) obj3).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = y3a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = y3a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = tu8.s;
                        yc4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap.put(num, j2);
                }
                HashMap hashMap2 = new HashMap();
                for (Map.Entry entry : hashMap.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    qu8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new ru8(new Runnable[]{new wp8(qu8Var, imageReceiver, (byte) 19)});
                    imageReceiver.d0(io5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap2.put(num2, imageReceiver);
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    Integer num3 = (Integer) arrayList3.get(i3);
                    num3.getClass();
                    qu8Var.d.add((su8) hashMap2.get(num3));
                }
                qu8Var.g[0] = true;
                qu8Var.a();
                return;
            case 5:
                iw9 iw9Var = (iw9) obj4;
                ce7 ce7Var = (ce7) obj3;
                String str3 = (String) obj2;
                Long l = (Long) obj;
                if (l == null) {
                    iw9Var.a(null);
                    return;
                }
                TLObject b2 = ce7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    iw9Var.a(new jw9(str3, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    iw9Var.a(new kw9(str3, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 6:
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable = (Runnable) obj;
                int i4 = ((y3a) obj4).W;
                ArrayList t0 = ot6.d0(i4).t0(5);
                HashSet hashSet = new HashSet();
                String J3 = gl.J3((String) obj2);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = gl.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList4.add(new v3a(J32));
                                arrayList4.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList5 = ot6.d0(i4).t0[1];
                if (arrayList5 != null) {
                    while (i2 < arrayList5.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList5.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = gl.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = ot6.d0(i4).m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList4.add(new v3a(stickerSetCovered.set.title));
                                    arrayList4.addAll(arrayList);
                                    hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                return;
            case 7:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                vl.g(((y3a) obj4).W).f(arrayList6);
                int size = arrayList6.size();
                while (i2 < size) {
                    Object obj5 = arrayList6.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj5).id));
                }
                runnable2.run();
                return;
            case 8:
                kxa kxaVar = (kxa) obj4;
                m01 m01Var = (m01) obj;
                m01Var.d();
                kxaVar.l1(((Long) obj3).longValue(), new uu7(kxaVar, m01Var, (yx4[]) obj2, (byte) 10));
                return;
            case 9:
                kxa kxaVar2 = (kxa) obj4;
                yx4 yx4Var = (yx4) obj2;
                String str4 = (String) obj;
                ((m01) obj3).b();
                if (!c.K(str4)) {
                    if (str4 != null) {
                        if (yx4Var != null) {
                            j = new e31(yx4Var.c, kxaVar2.J0);
                        } else {
                            j = kxaVar2.j();
                        }
                        j.f0(str4, false);
                        return;
                    }
                    if (yx4Var != null) {
                        yx4Var.dismiss();
                    }
                    kxaVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof otc) {
                        ((otc) S).R0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                kxa kxaVar3 = (kxa) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((m01) obj3).b();
                ((yx4[]) obj2)[0].dismiss();
                if (tL_error != null) {
                    gl.d3(new x9a(kxaVar3, tL_error, (byte) 18));
                    return;
                } else {
                    kxaVar3.dismiss();
                    return;
                }
            case 11:
                hd hdVar = (hd) obj3;
                l7b l7bVar = (l7b) obj2;
                ((hd) obj4).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    hdVar.dismiss();
                    return;
                }
                l7bVar.setErrorText(".");
                gl.B3(-6.0f, l7bVar, null);
                yw0.APP_ERROR.a();
                gl.F3(l7bVar);
                return;
            case 12:
                gfc gfcVar2 = (gfc) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                ((hd) obj4).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    gfcVar2.a(inputPeer);
                    return;
                }
                return;
            case 13:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj4;
                ah5 ah5Var = (ah5) obj3;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    ah5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 14:
                um7[] um7VarArr = (um7[]) obj3;
                kqb kqbVar = (kqb) obj2;
                String str5 = (String) obj;
                ((d51) obj4).setLoading(false);
                if (!c.K(str5)) {
                    if (!TextUtils.isEmpty(str5)) {
                        new e31(um7VarArr[0].F, kqbVar).f0(str5, false);
                        return;
                    } else {
                        um7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 15:
                ((cwc) obj4).d0((gfc) obj3, (h45) obj2, (z35) obj);
                return;
            case 16:
                hxc hxcVar = (hxc) obj4;
                c cVar = (c) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str6 = (String) obj;
                if (!hxcVar.r) {
                    if (!TextUtils.isEmpty(str6) && c.b(hxcVar.f, cVar.x())) {
                        r35 r35Var = new r35(cVar, str6, hxcVar.e, null, new nu0(hxcVar, cVar, user, str6));
                        cVar.A0(r35Var);
                        hxcVar.n = new lm4(r35Var, (byte) 21);
                        return;
                    }
                    hxcVar.h = false;
                    hxcVar.a0.setLoading(false);
                    e31 b0 = e31.b0(hxcVar);
                    if (TextUtils.isEmpty(str6)) {
                        str = sc6.M0(2131742662, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 17:
                ((hx8) ((View) obj)).C((TLRPC.User) obj4, null, (CharSequence) obj3, (CharSequence) obj2, false, false);
                return;
            default:
                um7 um7Var = (um7) obj3;
                kqb kqbVar2 = (kqb) obj2;
                String str7 = (String) obj;
                ((d51) obj4).setLoading(false);
                if (str7 == null) {
                    um7Var.dismiss();
                    return;
                } else {
                    e31.d0(str7, um7Var.F, kqbVar2);
                    return;
                }
        }
    }

    public uu7(y3a y3aVar, String str, ArrayList arrayList) {
        this.a = (byte) 6;
        this.b = y3aVar;
        this.d = str;
        this.c = arrayList;
    }

    public uu7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
