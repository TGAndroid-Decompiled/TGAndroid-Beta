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
public final class lq7 implements shc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lq7(ryc rycVar, shc shcVar, c cVar, j65 j65Var) {
        this.a = (byte) 16;
        this.c = rycVar;
        this.d = shcVar;
        this.b = j65Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        qab qabVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        p31 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (pq7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", pw2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = bgc.h(pq7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ae4.g(e, true);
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
                                            String str6 = ((kz2) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = sw6.o("+", str6, str2);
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
                                    str2 = sw6.o("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    pq7Var.a.getParentActivity().startActivity(intent2);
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
                px7.v(tL_starGiftUnique, ve6.a0(null, null, i, str7));
                return;
            case 2:
                ga8 ga8Var = (ga8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                uz3 uz3Var = new uz3(((nhb) this.d).f, ga8Var.getContext(), (d73) this.b, arrayList3);
                sa8 sa8Var = ga8Var.z0.G1;
                if (sa8Var != null) {
                    ((ehb) sa8Var).h(uz3Var);
                    return;
                }
                return;
            case 3:
                ra8 ra8Var = (ra8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                shc shcVar = (shc) obj;
                xa8 xa8Var = ra8Var.x;
                if ((storyItem instanceof pab) && (qabVar = ((pab) storyItem).a) != null) {
                    zg7 zg7Var = new zg7(qabVar, storyItem2, shcVar, (byte) 29);
                    if (qabVar.F != 0) {
                        ConnectionsManager.getInstance(qabVar.c).cancelRequest(qabVar.F, true);
                        qabVar.F = 0;
                    }
                    qabVar.C = false;
                    qabVar.D = false;
                    qabVar.H(zg7Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = fg7.s1(xa8Var.s2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(xa8Var.s2).sendRequest(tL_stories_getStoriesByID, new l95(ra8Var, storyItem, shcVar, (byte) 28));
                return;
            case 4:
                xab xabVar = (xab) obj;
                xa8 xa8Var2 = ((ra8) this.c).x;
                xa8Var2.I1.b(xabVar.a, xa8Var2.r1, (TL_stories.StoryItem) this.d);
                m00.v(ve6.a0(null, null, 2131744380, xabVar.b), new p31(xa8Var2.S0, (d73) this.b), 2131623990, 36);
                return;
            case 5:
                cx8 cx8Var = (cx8) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = h6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = h6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = fx8.s;
                        ae4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, j2);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    cx8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new dx8(new Runnable[]{new is8(cx8Var, imageReceiver, (byte) 20)});
                    imageReceiver.d0(jq5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    cx8Var.d.add((ex8) hashMap3.get(num3));
                }
                cx8Var.g[0] = true;
                cx8Var.a();
                return;
            case 6:
                sy9 sy9Var = (sy9) this.c;
                fg7 fg7Var = (fg7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    sy9Var.a(null);
                    return;
                }
                TLObject b2 = fg7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    sy9Var.a(new ty9(str8, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    sy9Var.a(new uy9(str8, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = ((h6a) this.c).W;
                ArrayList t0 = ov6.d0(i4).t0(5);
                HashSet hashSet = new HashSet();
                String J3 = gl.J3((String) this.b);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = gl.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new e6a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = ov6.d0(i4).t0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = gl.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = ov6.d0(i4).m0(ov6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new e6a(stickerSetCovered.set.title));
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
                vl.g(((h6a) this.c).W).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                wza wzaVar = (wza) this.c;
                x01 x01Var = (x01) obj;
                x01Var.d();
                wzaVar.f1(((Long) this.d).longValue(), new lq7(wzaVar, x01Var, (qz4[]) this.b, (byte) 11));
                return;
            case 10:
                wza wzaVar2 = (wza) this.c;
                qz4 qz4Var = (qz4) this.b;
                String str9 = (String) obj;
                ((x01) this.d).b();
                if (!c.N(str9)) {
                    if (str9 != null) {
                        if (qz4Var != null) {
                            j = new p31(qz4Var.c, wzaVar2.H0);
                        } else {
                            j = wzaVar2.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (qz4Var != null) {
                        qz4Var.dismiss();
                    }
                    wzaVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof cwc) {
                        ((cwc) S).V0();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                wza wzaVar3 = (wza) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((x01) this.d).b();
                ((qz4[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    gl.d3(new bca(wzaVar3, tL_error, (byte) 19));
                    return;
                } else {
                    wzaVar3.dismiss();
                    return;
                }
            case 12:
                hd hdVar = (hd) this.d;
                w9b w9bVar = (w9b) this.b;
                ((hd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    hdVar.dismiss();
                    return;
                }
                w9bVar.setErrorText(".");
                gl.B3(-6.0f, w9bVar, null);
                jx0.APP_ERROR.a();
                gl.F3(w9bVar);
                return;
            case 13:
                shc shcVar2 = (shc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((hd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    shcVar2.a(inputPeer);
                    return;
                }
                return;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                cj5 cj5Var = (cj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    cj5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 15:
                wo7[] wo7VarArr = (wo7[]) this.d;
                ysb ysbVar = (ysb) this.b;
                String str10 = (String) obj;
                ((o51) this.c).setLoading(false);
                if (!c.N(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new p31(wo7VarArr[0].E, ysbVar).f0(str10, false);
                        return;
                    } else {
                        wo7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((ryc) this.c).e0((shc) this.d, (j65) this.b, (s55) obj);
                return;
            case 17:
                vzc vzcVar = (vzc) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!vzcVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(vzcVar.f, cVar.y())) {
                        k55 k55Var = new k55(cVar, str11, vzcVar.e, null, new zu0(vzcVar, cVar, user2, str11));
                        cVar.D0(k55Var);
                        vzcVar.n = new ql4(k55Var, (byte) 24);
                        return;
                    }
                    vzcVar.h = false;
                    vzcVar.a0.setLoading(false);
                    p31 b0 = p31.b0(vzcVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = ve6.M0(2131742662, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 18:
                ((tz8) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                wo7 wo7Var = (wo7) this.d;
                ysb ysbVar2 = (ysb) this.b;
                String str12 = (String) obj;
                ((o51) this.c).setLoading(false);
                if (str12 == null) {
                    wo7Var.dismiss();
                    return;
                } else {
                    p31.d0(str12, wo7Var.E, ysbVar2);
                    return;
                }
        }
    }

    public lq7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public lq7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public lq7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
