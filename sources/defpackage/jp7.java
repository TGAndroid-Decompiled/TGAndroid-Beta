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
public final class jp7 implements ngc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jp7(nxc nxcVar, ngc ngcVar, c cVar, l55 l55Var) {
        this.a = (byte) 16;
        this.c = nxcVar;
        this.d = ngcVar;
        this.b = l55Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        m9b m9bVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        e31 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                np7 np7Var = (np7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (np7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", wv2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = wec.h(np7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ed4.g(e, true);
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
                                            String str6 = ((ry2) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = uv6.o("+", str6, str2);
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
                                    str2 = uv6.o("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    np7Var.a.getParentActivity().startActivity(intent2);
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
                lw7.v(tL_starGiftUnique, xd6.a0(null, null, i, str7));
                return;
            case 2:
                d98 d98Var = (d98) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                xy3 xy3Var = new xy3(((jgb) this.d).f, d98Var.getContext(), (j63) this.b, arrayList3);
                p98 p98Var = d98Var.z0.G1;
                if (p98Var != null) {
                    ((agb) p98Var).h(xy3Var);
                    return;
                }
                return;
            case 3:
                o98 o98Var = (o98) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                ngc ngcVar = (ngc) obj;
                t98 t98Var = o98Var.x;
                if ((storyItem instanceof l9b) && (m9bVar = ((l9b) storyItem).a) != null) {
                    h98 h98Var = new h98(m9bVar, storyItem2, ngcVar, (byte) 0);
                    if (m9bVar.F != 0) {
                        ConnectionsManager.getInstance(m9bVar.c).cancelRequest(m9bVar.F, true);
                        m9bVar.F = 0;
                    }
                    m9bVar.C = false;
                    m9bVar.D = false;
                    m9bVar.H(h98Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = ef7.s1(t98Var.s2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(t98Var.s2).sendRequest(tL_stories_getStoriesByID, new n85(o98Var, storyItem, ngcVar, (byte) 28));
                return;
            case 4:
                t9b t9bVar = (t9b) obj;
                t98 t98Var2 = ((o98) this.c).x;
                t98Var2.I1.b(t9bVar.a, t98Var2.r1, (TL_stories.StoryItem) this.d);
                b00.v(xd6.a0(null, null, 2131744380, t9bVar.b), new e31(t98Var2.S0, (j63) this.b), 2131623990, 36);
                return;
            case 5:
                zv8 zv8Var = (zv8) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = f5a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = f5a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = cw8.s;
                        ed4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, j2);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    zv8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new aw8(new Runnable[]{new er8(zv8Var, imageReceiver, (byte) 20)});
                    imageReceiver.d0(mp5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    zv8Var.d.add((bw8) hashMap3.get(num3));
                }
                zv8Var.g[0] = true;
                zv8Var.a();
                return;
            case 6:
                qx9 qx9Var = (qx9) this.c;
                ef7 ef7Var = (ef7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    qx9Var.a(null);
                    return;
                }
                TLObject b2 = ef7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    qx9Var.a(new rx9(str8, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    qx9Var.a(new sx9(str8, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = ((f5a) this.c).W;
                ArrayList t0 = qu6.d0(i4).t0(5);
                HashSet hashSet = new HashSet();
                String J3 = hl.J3((String) this.b);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = hl.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new c5a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = qu6.d0(i4).t0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = hl.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = qu6.d0(i4).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new c5a(stickerSetCovered.set.title));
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
                wl.g(((f5a) this.c).W).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                sya syaVar = (sya) this.c;
                m01 m01Var = (m01) obj;
                m01Var.d();
                syaVar.l1(((Long) this.d).longValue(), new jp7(syaVar, m01Var, (ty4[]) this.b, (byte) 11));
                return;
            case 10:
                sya syaVar2 = (sya) this.c;
                ty4 ty4Var = (ty4) this.b;
                String str9 = (String) obj;
                ((m01) this.d).b();
                if (!c.N(str9)) {
                    if (str9 != null) {
                        if (ty4Var != null) {
                            j = new e31(ty4Var.c, syaVar2.J0);
                        } else {
                            j = syaVar2.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (ty4Var != null) {
                        ty4Var.dismiss();
                    }
                    syaVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof zuc) {
                        ((zuc) S).V0();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                sya syaVar3 = (sya) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((m01) this.d).b();
                ((ty4[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    hl.d3(new yaa(syaVar3, tL_error, (byte) 19));
                    return;
                } else {
                    syaVar3.dismiss();
                    return;
                }
            case 12:
                id idVar = (id) this.d;
                s8b s8bVar = (s8b) this.b;
                ((id) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    idVar.dismiss();
                    return;
                }
                s8bVar.setErrorText(".");
                hl.B3(-6.0f, s8bVar, null);
                yw0.APP_ERROR.a();
                hl.F3(s8bVar);
                return;
            case 13:
                ngc ngcVar2 = (ngc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((id) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ngcVar2.a(inputPeer);
                    return;
                }
                return;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ei5 ei5Var = (ei5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    ei5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 15:
                wn7[] wn7VarArr = (wn7[]) this.d;
                trb trbVar = (trb) this.b;
                String str10 = (String) obj;
                ((d51) this.c).setLoading(false);
                if (!c.N(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new e31(wn7VarArr[0].F, trbVar).f0(str10, false);
                        return;
                    } else {
                        wn7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((nxc) this.c).e0((ngc) this.d, (l55) this.b, (u45) obj);
                return;
            case 17:
                syc sycVar = (syc) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!sycVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(sycVar.f, cVar.y())) {
                        m45 m45Var = new m45(cVar, str11, sycVar.e, null, new nu0(sycVar, cVar, user2, str11));
                        cVar.D0(m45Var);
                        sycVar.n = new qm4(m45Var, (byte) 23);
                        return;
                    }
                    sycVar.h = false;
                    sycVar.a0.setLoading(false);
                    e31 b0 = e31.b0(sycVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = xd6.M0(2131742662, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 18:
                ((qy8) ((View) obj)).z((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                wn7 wn7Var = (wn7) this.d;
                trb trbVar2 = (trb) this.b;
                String str12 = (String) obj;
                ((d51) this.c).setLoading(false);
                if (str12 == null) {
                    wn7Var.dismiss();
                    return;
                } else {
                    e31.d0(str12, wn7Var.F, trbVar2);
                    return;
                }
        }
    }

    public jp7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public jp7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public jp7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
