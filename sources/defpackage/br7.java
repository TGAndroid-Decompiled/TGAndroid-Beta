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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class br7 implements pic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public br7(mzc mzcVar, pic picVar, c cVar, c75 c75Var) {
        this.a = (byte) 16;
        this.c = mzcVar;
        this.d = picVar;
        this.b = c75Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        jbb jbbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        b41 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                fr7 fr7Var = (fr7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (fr7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", ix2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = xgc.h(fr7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ue4.g(e, true);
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
                                            String str6 = ((d03) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ig4.y("+", str6, str2);
                                            i2 = 1;
                                        } else {
                                            min--;
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = ig4.y("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    fr7Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 1:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                Boolean bool2 = (Boolean) this.d;
                String str7 = (String) this.b;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749573;
                } else if (bool2.booleanValue()) {
                    i = 2131749570;
                } else {
                    i = 2131749571;
                }
                fy7.v(tL_starGiftUnique, of6.a0(null, null, i, str7));
                return;
            case 2:
                wa8 wa8Var = (wa8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                o04 o04Var = new o04(((gib) this.d).f, wa8Var.getContext(), (w73) this.b, arrayList3);
                ib8 ib8Var = wa8Var.z0.K1;
                if (ib8Var != null) {
                    ((xhb) ib8Var).h(o04Var);
                    return;
                }
                return;
            case 3:
                hb8 hb8Var = (hb8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                pic picVar = (pic) obj;
                nb8 nb8Var = hb8Var.x;
                if ((storyItem instanceof ibb) && (jbbVar = ((ibb) storyItem).a) != null) {
                    ab8 ab8Var = new ab8(jbbVar, storyItem2, picVar, (byte) 0);
                    if (jbbVar.F != 0) {
                        ConnectionsManager.getInstance(jbbVar.c).cancelRequest(jbbVar.F, true);
                        jbbVar.F = 0;
                    }
                    jbbVar.C = false;
                    jbbVar.D = false;
                    jbbVar.H(ab8Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = yg7.s1(nb8Var.w2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(nb8Var.w2).sendRequest(tL_stories_getStoriesByID, new ea5(hb8Var, storyItem, picVar, (byte) 28));
                return;
            case 4:
                qbb qbbVar = (qbb) obj;
                nb8 nb8Var2 = ((hb8) this.c).x;
                nb8Var2.M1.b(qbbVar.a, nb8Var2.v1, (TL_stories.StoryItem) this.d);
                z00.v(of6.a0(null, null, 2131744374, qbbVar.b), new b41(nb8Var2.W0, (w73) this.b), 2131623990, 36);
                return;
            case 5:
                tx8 tx8Var = (tx8) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = x6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = x6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = wx8.s;
                        ue4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, j2);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    tx8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new ux8(new Runnable[]{new ms8(tx8Var, imageReceiver, (byte) 21)});
                    imageReceiver.d0(cr5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    tx8Var.d.add((vx8) hashMap3.get(num3));
                }
                tx8Var.g[0] = true;
                tx8Var.a();
                return;
            case 6:
                iz9 iz9Var = (iz9) this.c;
                yg7 yg7Var = (yg7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    iz9Var.a(null);
                    return;
                }
                TLObject b2 = yg7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    iz9Var.a(new jz9(str8, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    iz9Var.a(new kz9(str8, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = ((x6a) this.c).W;
                ArrayList t0 = gw6.d0(i4).t0(5);
                HashSet hashSet = new HashSet();
                String J3 = ol.J3((String) this.b);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = ol.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new u6a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = gw6.d0(i4).t0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = ol.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = gw6.d0(i4).m0(gw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new u6a(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                return;
            case 8:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                dm.g(((x6a) this.c).W).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                p0b p0bVar = (p0b) this.c;
                j11 j11Var = (j11) obj;
                j11Var.d();
                p0bVar.f1(((Long) this.d).longValue(), new br7(p0bVar, j11Var, (j05[]) this.b, (byte) 11));
                return;
            case 10:
                p0b p0bVar2 = (p0b) this.c;
                j05 j05Var = (j05) this.b;
                String str9 = (String) obj;
                ((j11) this.d).b();
                if (!c.N(str9)) {
                    if (str9 != null) {
                        if (j05Var != null) {
                            j = new b41(j05Var.c, p0bVar2.H0);
                        } else {
                            j = p0bVar2.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (j05Var != null) {
                        j05Var.dismiss();
                    }
                    p0bVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof xwc) {
                        ((xwc) S).W0();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                p0b p0bVar3 = (p0b) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((j11) this.d).b();
                ((j05[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    ol.d3(new jca(p0bVar3, tL_error, (byte) 20));
                    return;
                } else {
                    p0bVar3.dismiss();
                    return;
                }
            case 12:
                pd pdVar = (pd) this.d;
                pab pabVar = (pab) this.b;
                ((pd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    pdVar.dismiss();
                    return;
                }
                pabVar.setErrorText(".");
                ol.B3(-6.0f, pabVar, null);
                vx0.APP_ERROR.a();
                ol.F3(pabVar);
                return;
            case 13:
                pic picVar2 = (pic) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((pd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    picVar2.a(inputPeer);
                    return;
                }
                return;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                vj5 vj5Var = (vj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    vj5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 15:
                lp7[] lp7VarArr = (lp7[]) this.d;
                rtb rtbVar = (rtb) this.b;
                String str10 = (String) obj;
                ((a61) this.c).setLoading(false);
                if (!c.N(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new b41(lp7VarArr[0].E, rtbVar).f0(str10, false);
                        return;
                    } else {
                        lp7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((mzc) this.c).f0((pic) this.d, (c75) this.b, (l65) obj);
                return;
            case 17:
                r0d r0dVar = (r0d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!r0dVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(r0dVar.f, cVar.y())) {
                        d65 d65Var = new d65(cVar, str11, r0dVar.e, null, new lv0(r0dVar, cVar, user2, str11));
                        cVar.D0(d65Var);
                        r0dVar.n = new ul4(d65Var, (byte) 25);
                        return;
                    }
                    r0dVar.h = false;
                    r0dVar.a0.setLoading(false);
                    b41 b0 = b41.b0(r0dVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = of6.M0(2131742656, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 18:
                ((k09) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                lp7 lp7Var = (lp7) this.d;
                rtb rtbVar2 = (rtb) this.b;
                String str12 = (String) obj;
                ((a61) this.c).setLoading(false);
                if (str12 == null) {
                    lp7Var.dismiss();
                    return;
                } else {
                    b41.d0(str12, lp7Var.E, rtbVar2);
                    return;
                }
        }
    }

    public br7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public br7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public br7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
