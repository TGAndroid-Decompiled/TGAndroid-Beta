package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class dv7 implements cqc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dv7(h7d h7dVar, cqc cqcVar, c cVar, y95 y95Var) {
        this.a = (byte) 20;
        this.c = h7dVar;
        this.d = cqcVar;
        this.b = y95Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        lhb lhbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        j41 j;
        int i2;
        String str;
        int i3 = 2131623990;
        int i4 = 0;
        switch (this.a) {
            case 0:
                hv7 hv7Var = (hv7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (hv7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", yx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = znc.h(hv7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ?? obj2 = new Object();
                                obj2.a = split[2];
                                String str3 = split[0];
                                obj2.c = str3;
                                obj2.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(obj2);
                            } else {
                                bufferedReader.close();
                                String str5 = (f == null || (str5 = f.phone) == null) ? "" : "";
                                int min = Math.min(4, str5.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str5.substring(0, min));
                                        if (list2 != null && list2.size() > 0) {
                                            String str6 = ((u03) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ho4.x("+", str6, str2);
                                            i4 = 1;
                                        } else {
                                            min--;
                                        }
                                    }
                                }
                                if (i4 == 0) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = ho4.x("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    hv7Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 1:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                Boolean bool2 = (Boolean) this.d;
                String str7 = (String) this.b;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749514;
                } else if (bool2.booleanValue()) {
                    i = 2131749511;
                } else {
                    i = 2131749512;
                }
                l38.x(tL_starGiftUnique, wi6.a0(null, null, i, str7), null);
                return;
            case 2:
                gg8 gg8Var = (gg8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                l14 l14Var = new l14(((qob) this.d).f, gg8Var.getContext(), (n83) this.b, arrayList3);
                rg8 rg8Var = gg8Var.z0.r1;
                if (rg8Var != null) {
                    ((hob) rg8Var).h(l14Var);
                    return;
                }
                return;
            case 3:
                qg8 qg8Var = (qg8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                cqc cqcVar = (cqc) obj;
                vg8 vg8Var = qg8Var.x;
                if ((storyItem instanceof khb) && (lhbVar = ((khb) storyItem).a) != null) {
                    w38 w38Var = new w38(lhbVar, storyItem2, cqcVar, (byte) 10);
                    if (lhbVar.F != 0) {
                        ConnectionsManager.getInstance(lhbVar.c).cancelRequest(lhbVar.F, true);
                        lhbVar.F = 0;
                    }
                    lhbVar.C = false;
                    lhbVar.D = false;
                    lhbVar.H(w38Var);
                    return;
                }
                TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
                tLMethod_stories_getStoriesByID.peer = pk7.u1(vg8Var.d2).l1(storyItem.dialogId);
                tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(vg8Var.d2).sendRequest(tLMethod_stories_getStoriesByID, new lc8(qg8Var, storyItem, cqcVar, (byte) 1));
                return;
            case 4:
                shb shbVar = (shb) obj;
                vg8 vg8Var2 = ((qg8) this.c).x;
                vg8Var2.t1.b(shbVar.a, vg8Var2.c1, (TL_stories.StoryItem) this.d);
                o40.w(wi6.a0(null, null, 2131744212, shbVar.b), new j41(vg8Var2.D0, (n83) this.b), 2131623990, 36);
                return;
            case 5:
                d39 d39Var = (d39) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i5 = jca.i(tL_messages_stickerSet, num + "️⃣");
                    if (i5 == null) {
                        i5 = jca.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i5 == null) {
                        String[] strArr = g39.s;
                        zf4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, i5);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    d39Var.e.add(imageReceiver);
                    imageReceiver.h1 = new e39(new Runnable[]{new d09(d39Var, imageReceiver, (byte) 10)});
                    imageReceiver.b0(gu5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.H();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    Integer num3 = (Integer) arrayList4.get(i6);
                    num3.getClass();
                    d39Var.d.add((f39) hashMap3.get(num3));
                }
                d39Var.g[0] = true;
                d39Var.a();
                return;
            case 6:
                t4a t4aVar = (t4a) this.c;
                pk7 pk7Var = (pk7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    t4aVar.a(null);
                    return;
                }
                TLObject d2 = pk7Var.d2(l.longValue());
                if (d2 instanceof TLRPC.User) {
                    t4aVar.a(new u4a(str8, (TLRPC.User) d2));
                    return;
                } else if (d2 instanceof TLRPC.Chat) {
                    t4aVar.a(new v4a(str8, (TLRPC.Chat) d2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i7 = ((jca) this.c).W;
                ArrayList u0 = uz6.e0(i7).u0(5);
                HashSet hashSet = new HashSet();
                String M3 = bm.M3((String) this.b);
                String concat = " ".concat(M3);
                if (u0 != null) {
                    for (int i8 = 0; i8 < u0.size(); i8++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i8);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String M32 = bm.M3(tL_messages_stickerSet2.set.title);
                            if (M32.startsWith(M3) || M32.contains(concat)) {
                                arrayList5.add(new gca(M32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = uz6.e0(i7).t0[1];
                if (arrayList6 != null) {
                    while (i4 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i4);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String M33 = bm.M3(stickerSetCovered.set.title);
                            if (M33.startsWith(M3) || M33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = uz6.e0(i7).n0(uz6.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList = n0.documents;
                                    } else {
                                        arrayList = null;
                                    }
                                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                    arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                } else {
                                    arrayList = stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new gca(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i4++;
                    }
                }
                runnable.run();
                return;
            case 8:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                qm.g(((jca) this.c).W).f(arrayList7);
                int size = arrayList7.size();
                while (i4 < size) {
                    Object obj3 = arrayList7.get(i4);
                    i4++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                o6b o6bVar = (o6b) this.c;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                co9 co9Var = (co9) this.b;
                Boolean bool3 = (Boolean) obj;
                if (bool3.booleanValue()) {
                    o6bVar.T2.add(starGift.slug);
                }
                co9Var.a(bool3);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                pv0 pv0Var = (pv0) this.d;
                int[] iArr = (int[]) this.b;
                Boolean bool4 = (Boolean) obj;
                if (!zArr[0]) {
                    if (!bool4.booleanValue()) {
                        zArr[0] = true;
                        pv0Var.a(Boolean.FALSE);
                        return;
                    }
                    int i9 = iArr[0] - 1;
                    iArr[0] = i9;
                    if (i9 == 0) {
                        pv0Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                o6b o6bVar2 = (o6b) this.c;
                r11 r11Var = (r11) obj;
                r11Var.d();
                o6bVar2.j1(((Long) this.d).longValue(), new dv7(o6bVar2, r11Var, (e35[]) this.b, (byte) 14));
                return;
            case 12:
                o6b o6bVar3 = (o6b) this.c;
                e35 e35Var = (e35) this.b;
                String str9 = (String) obj;
                ((r11) this.d).b();
                if (!c.P(str9)) {
                    if (str9 != null) {
                        if (e35Var != null) {
                            j = new j41(e35Var.c, o6bVar3.H0);
                        } else {
                            j = o6bVar3.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (e35Var != null) {
                        e35Var.dismiss();
                    }
                    o6bVar3.dismiss();
                    e T = LaunchActivity.T();
                    if (T instanceof s4d) {
                        ((s4d) T).X0();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                o6b o6bVar4 = (o6b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                dv7 dv7Var = (dv7) this.b;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    o6bVar4.S2.add(tL_starGiftUnique2.slug);
                }
                dv7Var.a(bool5);
                return;
            case 14:
                o6b o6bVar5 = (o6b) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((r11) this.d).b();
                ((e35[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    bm.g3(new qma(o6bVar5, tL_error, (byte) 23));
                    return;
                } else {
                    o6bVar5.dismiss();
                    return;
                }
            case 15:
                de deVar = (de) this.d;
                qgb qgbVar = (qgb) this.b;
                ((de) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    deVar.dismiss();
                    return;
                }
                qgbVar.setErrorText(".");
                bm.E3(-6.0f, qgbVar, null);
                cy0.APP_ERROR.a();
                bm.I3(qgbVar);
                return;
            case 16:
                cqc cqcVar2 = (cqc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((de) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    cqcVar2.a(inputPeer);
                    return;
                }
                return;
            case 17:
                cpc cpcVar = (cpc) this.c;
                h95 h95Var = (h95) this.d;
                String str10 = (String) this.b;
                Boolean bool6 = (Boolean) obj;
                if (bool6.booleanValue()) {
                    cv4 cv4Var = cpcVar.c;
                    if (!cv4Var.I) {
                        int i10 = cpcVar.b;
                        String str11 = cpcVar.d;
                        d0 d0Var = new d0(cv4Var, i10, (byte) 1);
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = str11;
                        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_fragment_getCollectibleInfo, new v75(d0Var, (byte) 1));
                    }
                }
                if (!bool6.booleanValue() && h95Var.m) {
                    epc.j(epc.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                }
                j41 k = epc.k();
                if (!bool6.booleanValue()) {
                    i3 = 2131624012;
                }
                if (bool6.booleanValue()) {
                    i2 = 2131750442;
                } else {
                    i2 = 2131750441;
                }
                o40.w(wi6.a0(null, null, i2, str10), k, i3, 36);
                return;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                zm5 zm5Var = (zm5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    zm5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 19:
                ct7[] ct7VarArr = (ct7[]) this.d;
                k0c k0cVar = (k0c) this.b;
                String str12 = (String) obj;
                ((l61) this.c).setLoading(false);
                if (!c.P(str12)) {
                    if (!TextUtils.isEmpty(str12)) {
                        new j41(ct7VarArr[0].E, k0cVar).f0(str12, false);
                        return;
                    } else {
                        ct7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 20:
                ((h7d) this.c).f0((cqc) this.d, (y95) this.b, (j95) obj);
                return;
            case 21:
                m8d m8dVar = (m8d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str13 = (String) obj;
                if (!m8dVar.r) {
                    if (!TextUtils.isEmpty(str13) && c.b(m8dVar.f, cVar.A())) {
                        b95 b95Var = new b95(cVar, str13, m8dVar.e, null, new sv0(m8dVar, cVar, user2, str13));
                        cVar.H0(b95Var);
                        m8dVar.n = new mn4(b95Var, (byte) 27);
                        return;
                    }
                    m8dVar.h = false;
                    m8dVar.a0.setLoading(false);
                    j41 b0 = j41.b0(m8dVar);
                    if (TextUtils.isEmpty(str13)) {
                        str = wi6.M0(2131742489, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 22:
                ((d69) ((View) obj)).x((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                ct7 ct7Var = (ct7) this.d;
                k0c k0cVar2 = (k0c) this.b;
                String str14 = (String) obj;
                ((l61) this.c).setLoading(false);
                if (str14 == null) {
                    ct7Var.dismiss();
                    return;
                } else {
                    j41.d0(str14, ct7Var.E, k0cVar2);
                    return;
                }
        }
    }

    public dv7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public dv7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public dv7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 22;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
