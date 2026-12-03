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
public final class cr7 implements qic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public cr7(nzc nzcVar, qic qicVar, c cVar, e75 e75Var) {
        this.a = (byte) 16;
        this.c = nzcVar;
        this.d = qicVar;
        this.b = e75Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        kbb kbbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        c41 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                gr7 gr7Var = (gr7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (gr7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", jx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = ygc.h(gr7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ve4.g(e, true);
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
                                            String str6 = ((e03) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = en4.x("+", str6, str2);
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
                                    str2 = en4.x("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    gr7Var.a.getParentActivity().startActivity(intent2);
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
                gy7.v(tL_starGiftUnique, qf6.a0(null, null, i, str7));
                return;
            case 2:
                xa8 xa8Var = (xa8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                p04 p04Var = new p04(((hib) this.d).f, xa8Var.getContext(), (x73) this.b, arrayList3);
                jb8 jb8Var = xa8Var.z0.K1;
                if (jb8Var != null) {
                    ((yhb) jb8Var).h(p04Var);
                    return;
                }
                return;
            case 3:
                ib8 ib8Var = (ib8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                qic qicVar = (qic) obj;
                ob8 ob8Var = ib8Var.x;
                if ((storyItem instanceof jbb) && (kbbVar = ((jbb) storyItem).a) != null) {
                    bb8 bb8Var = new bb8(kbbVar, storyItem2, qicVar, (byte) 0);
                    if (kbbVar.F != 0) {
                        ConnectionsManager.getInstance(kbbVar.c).cancelRequest(kbbVar.F, true);
                        kbbVar.F = 0;
                    }
                    kbbVar.C = false;
                    kbbVar.D = false;
                    kbbVar.H(bb8Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = ah7.s1(ob8Var.w2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(ob8Var.w2).sendRequest(tL_stories_getStoriesByID, new ga5(ib8Var, storyItem, qicVar, (byte) 28));
                return;
            case 4:
                rbb rbbVar = (rbb) obj;
                ob8 ob8Var2 = ((ib8) this.c).x;
                ob8Var2.M1.b(rbbVar.a, ob8Var2.v1, (TL_stories.StoryItem) this.d);
                a10.v(qf6.a0(null, null, 2131744372, rbbVar.b), new c41(ob8Var2.W0, (x73) this.b), 2131623990, 36);
                return;
            case 5:
                vx8 vx8Var = (vx8) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = y6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = y6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = yx8.s;
                        ve4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, j2);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    vx8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new wx8(new Runnable[]{new ns8(vx8Var, imageReceiver, (byte) 21)});
                    imageReceiver.d0(er5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    vx8Var.d.add((xx8) hashMap3.get(num3));
                }
                vx8Var.g[0] = true;
                vx8Var.a();
                return;
            case 6:
                jz9 jz9Var = (jz9) this.c;
                ah7 ah7Var = (ah7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    jz9Var.a(null);
                    return;
                }
                TLObject b2 = ah7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    jz9Var.a(new kz9(str8, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    jz9Var.a(new lz9(str8, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = ((y6a) this.c).W;
                ArrayList t0 = iw6.d0(i4).t0(5);
                HashSet hashSet = new HashSet();
                String K3 = pl.K3((String) this.b);
                String concat = " ".concat(K3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String K32 = pl.K3(tL_messages_stickerSet2.set.title);
                            if (K32.startsWith(K3) || K32.contains(concat)) {
                                arrayList5.add(new v6a(K32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = iw6.d0(i4).t0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String K33 = pl.K3(stickerSetCovered.set.title);
                            if (K33.startsWith(K3) || K33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = iw6.d0(i4).m0(iw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new v6a(stickerSetCovered.set.title));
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
                em.g(((y6a) this.c).W).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                q0b q0bVar = (q0b) this.c;
                k11 k11Var = (k11) obj;
                k11Var.d();
                q0bVar.f1(((Long) this.d).longValue(), new cr7(q0bVar, k11Var, (l05[]) this.b, (byte) 11));
                return;
            case 10:
                q0b q0bVar2 = (q0b) this.c;
                l05 l05Var = (l05) this.b;
                String str9 = (String) obj;
                ((k11) this.d).b();
                if (!c.N(str9)) {
                    if (str9 != null) {
                        if (l05Var != null) {
                            j = new c41(l05Var.c, q0bVar2.H0);
                        } else {
                            j = q0bVar2.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (l05Var != null) {
                        l05Var.dismiss();
                    }
                    q0bVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof ywc) {
                        ((ywc) S).W0();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                q0b q0bVar3 = (q0b) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((k11) this.d).b();
                ((l05[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    pl.e3(new kca(q0bVar3, tL_error, (byte) 20));
                    return;
                } else {
                    q0bVar3.dismiss();
                    return;
                }
            case 12:
                qd qdVar = (qd) this.d;
                qab qabVar = (qab) this.b;
                ((qd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qdVar.dismiss();
                    return;
                }
                qabVar.setErrorText(".");
                pl.C3(-6.0f, qabVar, null);
                wx0.APP_ERROR.a();
                pl.G3(qabVar);
                return;
            case 13:
                qic qicVar2 = (qic) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((qd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qicVar2.a(inputPeer);
                    return;
                }
                return;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                xj5 xj5Var = (xj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    xj5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 15:
                mp7[] mp7VarArr = (mp7[]) this.d;
                stb stbVar = (stb) this.b;
                String str10 = (String) obj;
                ((b61) this.c).setLoading(false);
                if (!c.N(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new c41(mp7VarArr[0].E, stbVar).f0(str10, false);
                        return;
                    } else {
                        mp7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((nzc) this.c).f0((qic) this.d, (e75) this.b, (n65) obj);
                return;
            case 17:
                s0d s0dVar = (s0d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!s0dVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(s0dVar.f, cVar.y())) {
                        f65 f65Var = new f65(cVar, str11, s0dVar.e, null, new mv0(s0dVar, cVar, user2, str11));
                        cVar.D0(f65Var);
                        s0dVar.n = new vl4(f65Var, (byte) 25);
                        return;
                    }
                    s0dVar.h = false;
                    s0dVar.a0.setLoading(false);
                    c41 b0 = c41.b0(s0dVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = qf6.M0(2131742654, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 18:
                ((m09) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                mp7 mp7Var = (mp7) this.d;
                stb stbVar2 = (stb) this.b;
                String str12 = (String) obj;
                ((b61) this.c).setLoading(false);
                if (str12 == null) {
                    mp7Var.dismiss();
                    return;
                } else {
                    c41.d0(str12, mp7Var.E, stbVar2);
                    return;
                }
        }
    }

    public cr7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public cr7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public cr7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
