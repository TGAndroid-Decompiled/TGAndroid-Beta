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
public final class n18 implements kyc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public n18(wgd wgdVar, kyc kycVar, c cVar, pf5 pf5Var) {
        this.a = (byte) 20;
        this.c = wgdVar;
        this.d = kycVar;
        this.b = pf5Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        gpb gpbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        d61 j;
        int i2;
        String str;
        int i3 = 2131623990;
        int i4 = 0;
        switch (this.a) {
            case 0:
                r18 r18Var = (r18) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (r18Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", j03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = hwc.h(r18Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            tk4.g(e, true);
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
                                            String str6 = ((e33) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = yz6.m("+", str6, str2);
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
                                    str2 = yz6.m("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    r18Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 1:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                Boolean bool2 = (Boolean) this.d;
                String str7 = (String) this.b;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749481;
                } else if (bool2.booleanValue()) {
                    i = 2131749478;
                } else {
                    i = 2131749479;
                }
                z98.x(tL_starGiftUnique, xo6.a0(null, null, i, str7), null);
                return;
            case 2:
                um8 um8Var = (um8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                o54 o54Var = new o54(((lwb) this.d).f, um8Var.getContext(), (cb3) this.b, arrayList3);
                fn8 fn8Var = um8Var.C0.u1;
                if (fn8Var != null) {
                    ((cwb) fn8Var).h(o54Var);
                    return;
                }
                return;
            case 3:
                en8 en8Var = (en8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                kyc kycVar = (kyc) obj;
                jn8 jn8Var = en8Var.x;
                if ((storyItem instanceof epb) && (gpbVar = ((epb) storyItem).a) != null) {
                    r98 r98Var = new r98(gpbVar, storyItem2, kycVar, (byte) 11);
                    if (gpbVar.F != 0) {
                        ConnectionsManager.getInstance(gpbVar.c).cancelRequest(gpbVar.F, true);
                        gpbVar.F = 0;
                    }
                    gpbVar.C = false;
                    gpbVar.D = false;
                    gpbVar.H(r98Var);
                    return;
                }
                TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
                tLMethod_stories_getStoriesByID.peer = pq7.v1(jn8Var.g2).m1(storyItem.dialogId);
                tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(jn8Var.g2).sendRequest(tLMethod_stories_getStoriesByID, new zi8(en8Var, storyItem, kycVar, (byte) 1));
                return;
            case 4:
                npb npbVar = (npb) obj;
                jn8 jn8Var2 = ((en8) this.c).x;
                jn8Var2.w1.b(npbVar.a, jn8Var2.f1, (TL_stories.StoryItem) this.d);
                y50.w(xo6.a0(null, null, 2131744181, npbVar.b), new d61(jn8Var2.G0, (cb3) this.b), 2131623990, 36);
                return;
            case 5:
                v99 v99Var = (v99) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i5 = xja.i(tL_messages_stickerSet, num + "️⃣");
                    if (i5 == null) {
                        i5 = xja.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i5 == null) {
                        String[] strArr = y99.s;
                        tk4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, i5);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    v99Var.e.add(imageReceiver);
                    imageReceiver.k1 = new w99(new Runnable[]{new l49(v99Var, imageReceiver, (byte) 22)});
                    imageReceiver.c0(xz5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.H();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    Integer num3 = (Integer) arrayList4.get(i6);
                    num3.getClass();
                    v99Var.d.add((x99) hashMap3.get(num3));
                }
                v99Var.g[0] = true;
                v99Var.a();
                return;
            case 6:
                dca dcaVar = (dca) this.c;
                pq7 pq7Var = (pq7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    dcaVar.a(null);
                    return;
                }
                TLObject e2 = pq7Var.e2(l.longValue());
                if (e2 instanceof TLRPC.User) {
                    dcaVar.a(new eca(str8, (TLRPC.User) e2));
                    return;
                } else if (e2 instanceof TLRPC.Chat) {
                    dcaVar.a(new fca(str8, (TLRPC.Chat) e2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i7 = ((xja) this.c).c0;
                ArrayList u0 = x57.e0(i7).u0(5);
                HashSet hashSet = new HashSet();
                String M3 = cn.M3((String) this.b);
                String concat = " ".concat(M3);
                if (u0 != null) {
                    for (int i8 = 0; i8 < u0.size(); i8++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i8);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String M32 = cn.M3(tL_messages_stickerSet2.set.title);
                            if (M32.startsWith(M3) || M32.contains(concat)) {
                                arrayList5.add(new uja(M32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = x57.e0(i7).w0[1];
                if (arrayList6 != null) {
                    while (i4 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i4);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String M33 = cn.M3(stickerSetCovered.set.title);
                            if (M33.startsWith(M3) || M33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = x57.e0(i7).n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new uja(stickerSetCovered.set.title));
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
                rn.g(((xja) this.c).c0).f(arrayList7);
                int size = arrayList7.size();
                while (i4 < size) {
                    Object obj3 = arrayList7.get(i4);
                    i4++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                meb mebVar = (meb) this.c;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                vh9 vh9Var = (vh9) this.b;
                Boolean bool3 = (Boolean) obj;
                if (bool3.booleanValue()) {
                    mebVar.W2.add(starGift.slug);
                }
                vh9Var.a(bool3);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                gx0 gx0Var = (gx0) this.d;
                int[] iArr = (int[]) this.b;
                Boolean bool4 = (Boolean) obj;
                if (!zArr[0]) {
                    if (!bool4.booleanValue()) {
                        zArr[0] = true;
                        gx0Var.a(Boolean.FALSE);
                        return;
                    }
                    int i9 = iArr[0] - 1;
                    iArr[0] = i9;
                    if (i9 == 0) {
                        gx0Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                meb mebVar2 = (meb) this.c;
                l31 l31Var = (l31) obj;
                l31Var.d();
                mebVar2.j1(((Long) this.d).longValue(), new n18(mebVar2, l31Var, (g85[]) this.b, (byte) 14));
                return;
            case 12:
                meb mebVar3 = (meb) this.c;
                g85 g85Var = (g85) this.b;
                String str9 = (String) obj;
                ((l31) this.d).b();
                if (!c.P(str9)) {
                    if (str9 != null) {
                        if (g85Var != null) {
                            j = new d61(g85Var.c, mebVar3.K0);
                        } else {
                            j = mebVar3.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (g85Var != null) {
                        g85Var.dismiss();
                    }
                    mebVar3.dismiss();
                    e T = LaunchActivity.T();
                    if (T instanceof ied) {
                        ((ied) T).e1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                meb mebVar4 = (meb) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                n18 n18Var = (n18) this.b;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    mebVar4.V2.add(tL_starGiftUnique2.slug);
                }
                n18Var.a(bool5);
                return;
            case 14:
                meb mebVar5 = (meb) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((l31) this.d).b();
                ((g85[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    cn.g3(new abb(mebVar5, tL_error, (byte) 7));
                    return;
                } else {
                    mebVar5.dismiss();
                    return;
                }
            case 15:
                ef efVar = (ef) this.d;
                lob lobVar = (lob) this.b;
                ((ef) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    efVar.dismiss();
                    return;
                }
                lobVar.setErrorText(".");
                cn.E3(-6.0f, lobVar, null);
                tz0.APP_ERROR.a();
                cn.I3(lobVar);
                return;
            case 16:
                kyc kycVar2 = (kyc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((ef) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    kycVar2.a(inputPeer);
                    return;
                }
                return;
            case 17:
                lxc lxcVar = (lxc) this.c;
                we5 we5Var = (we5) this.d;
                String str10 = (String) this.b;
                Boolean bool6 = (Boolean) obj;
                if (bool6.booleanValue()) {
                    c05 c05Var = lxcVar.c;
                    if (!c05Var.L) {
                        int i10 = lxcVar.b;
                        String str11 = lxcVar.d;
                        c0 c0Var = new c0(c05Var, i10, (byte) 1);
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = str11;
                        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_fragment_getCollectibleInfo, new kd5(c0Var, (byte) 1));
                    }
                }
                if (!bool6.booleanValue() && we5Var.m) {
                    nxc.j(nxc.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                }
                d61 k = nxc.k();
                if (!bool6.booleanValue()) {
                    i3 = 2131624012;
                }
                if (bool6.booleanValue()) {
                    i2 = 2131750409;
                } else {
                    i2 = 2131750408;
                }
                y50.w(xo6.a0(null, null, i2, str10), k, i3, 36);
                return;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ns5 ns5Var = (ns5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    ns5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 19:
                oz7[] oz7VarArr = (oz7[]) this.d;
                h8c h8cVar = (h8c) this.b;
                String str12 = (String) obj;
                ((f81) this.c).setLoading(false);
                if (!c.P(str12)) {
                    if (!TextUtils.isEmpty(str12)) {
                        new d61(oz7VarArr[0].H, h8cVar).f0(str12, false);
                        return;
                    } else {
                        oz7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 20:
                ((wgd) this.c).m0((kyc) this.d, (pf5) this.b, (ye5) obj);
                return;
            case 21:
                cid cidVar = (cid) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str13 = (String) obj;
                if (!cidVar.r) {
                    if (!TextUtils.isEmpty(str13) && c.b(cidVar.f, cVar.A())) {
                        qe5 qe5Var = new qe5(cVar, str13, cidVar.e, null, new jx0(cidVar, cVar, user2, str13));
                        cVar.H0(qe5Var);
                        cidVar.n = new rb5(qe5Var, (byte) 3);
                        return;
                    }
                    cidVar.h = false;
                    cidVar.d0.setLoading(false);
                    d61 b0 = d61.b0(cidVar);
                    if (TextUtils.isEmpty(str13)) {
                        str = xo6.M0(2131742458, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 22:
                ((tc9) ((View) obj)).v((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                oz7 oz7Var = (oz7) this.d;
                h8c h8cVar2 = (h8c) this.b;
                String str14 = (String) obj;
                ((f81) this.c).setLoading(false);
                if (str14 == null) {
                    oz7Var.dismiss();
                    return;
                } else {
                    d61.d0(str14, oz7Var.H, h8cVar2);
                    return;
                }
        }
    }

    public n18(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public n18(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public n18(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 22;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
