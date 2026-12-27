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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class mn7 implements qhe {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mn7(f0f f0fVar, qhe qheVar, c cVar, hf5 hf5Var) {
        this.a = (byte) 20;
        this.b = f0fVar;
        this.c = qheVar;
        this.d = hf5Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        zob zobVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        x51 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                lm7 lm7Var = (lm7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    an.h3(lm7Var);
                    return;
                }
                return;
            case 1:
                m18 m18Var = (m18) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str2 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (m18Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", b03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = mfe.h(m18Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            mk4.g(e, true);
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
                                            String str6 = ((w23) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = qz6.n("+", str6, str2);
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
                                    str2 = qz6.n("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    m18Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 2:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                Boolean bool2 = (Boolean) this.c;
                String str7 = (String) this.d;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749484;
                } else if (bool2.booleanValue()) {
                    i = 2131749481;
                } else {
                    i = 2131749482;
                }
                u98.x(tL_starGiftUnique, qo6.a0(null, null, i, str7), null);
                return;
            case 3:
                qm8 qm8Var = (qm8) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                i54 i54Var = new i54(((ewb) this.c).f, qm8Var.getContext(), (ua3) this.d, arrayList3);
                bn8 bn8Var = qm8Var.C0.u1;
                if (bn8Var != null) {
                    ((vvb) bn8Var).h(i54Var);
                    return;
                }
                return;
            case 4:
                an8 an8Var = (an8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                qhe qheVar = (qhe) obj;
                fn8 fn8Var = an8Var.x;
                if ((storyItem instanceof xob) && (zobVar = ((xob) storyItem).a) != null) {
                    m98 m98Var = new m98(zobVar, storyItem2, qheVar, (byte) 11);
                    if (zobVar.F != 0) {
                        ConnectionsManager.getInstance(zobVar.c).cancelRequest(zobVar.F, true);
                        zobVar.F = 0;
                    }
                    zobVar.C = false;
                    zobVar.D = false;
                    zobVar.H(m98Var);
                    return;
                }
                qid qidVar = new qid();
                qidVar.peer = kq7.w1(fn8Var.g2).n1(storyItem.dialogId);
                qidVar.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(fn8Var.g2).sendRequest(qidVar, new ui8(an8Var, storyItem, qheVar, (byte) 1));
                return;
            case 5:
                gpb gpbVar = (gpb) obj;
                fn8 fn8Var2 = ((an8) this.b).x;
                fn8Var2.w1.b(gpbVar.a, fn8Var2.f1, (TL_stories.StoryItem) this.c);
                w50.w(qo6.a0(null, null, 2131744184, gpbVar.b), new x51(fn8Var2.G0, (ua3) this.d), 2131623990, 36);
                return;
            case 6:
                r99 r99Var = (r99) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.c).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i3 = pja.i(tL_messages_stickerSet, num + "️⃣");
                    if (i3 == null) {
                        i3 = pja.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i3 == null) {
                        String[] strArr = u99.s;
                        mk4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, i3);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    r99Var.e.add(imageReceiver);
                    imageReceiver.k1 = new s99(new Runnable[]{new g49(r99Var, imageReceiver, (byte) 22)});
                    imageReceiver.c0(oz5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.H();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Integer num3 = (Integer) arrayList4.get(i4);
                    num3.getClass();
                    r99Var.d.add((t99) hashMap3.get(num3));
                }
                r99Var.g[0] = true;
                r99Var.a();
                return;
            case 7:
                vba vbaVar = (vba) this.b;
                kq7 kq7Var = (kq7) this.c;
                String str8 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    vbaVar.a(null);
                    return;
                }
                TLObject f2 = kq7Var.f2(l.longValue());
                if (f2 instanceof TLRPC.User) {
                    vbaVar.a(new wba(str8, (TLRPC.User) f2));
                    return;
                } else if (f2 instanceof TLRPC.Chat) {
                    vbaVar.a(new xba(str8, (TLRPC.Chat) f2));
                    return;
                } else {
                    return;
                }
            case 8:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = ((pja) this.b).c0;
                ArrayList u0 = q57.e0(i5).u0(5);
                HashSet hashSet = new HashSet();
                String N3 = an.N3((String) this.c);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i6 = 0; i6 < u0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = an.N3(tL_messages_stickerSet2.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList5.add(new mja(N32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = q57.e0(i5).w0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = an.N3(stickerSetCovered.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = q57.e0(i5).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new mja(stickerSetCovered.set.title));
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
            case 9:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                pn.g(((pja) this.b).c0).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 10:
                geb gebVar = (geb) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                pu9 pu9Var = (pu9) this.d;
                Boolean bool3 = (Boolean) obj;
                if (bool3.booleanValue()) {
                    gebVar.W2.add(starGift.slug);
                }
                pu9Var.a(bool3);
                return;
            case 11:
                boolean[] zArr = (boolean[]) this.b;
                bx0 bx0Var = (bx0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool4 = (Boolean) obj;
                if (!zArr[0]) {
                    if (!bool4.booleanValue()) {
                        zArr[0] = true;
                        bx0Var.a(Boolean.FALSE);
                        return;
                    }
                    int i7 = iArr[0] - 1;
                    iArr[0] = i7;
                    if (i7 == 0) {
                        bx0Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                geb gebVar2 = (geb) this.b;
                f31 f31Var = (f31) obj;
                f31Var.d();
                gebVar2.j1(((Long) this.c).longValue(), new mn7(gebVar2, f31Var, (b85[]) this.d, (byte) 15));
                return;
            case 13:
                geb gebVar3 = (geb) this.b;
                b85 b85Var = (b85) this.d;
                String str9 = (String) obj;
                ((f31) this.c).b();
                if (!c.P(str9)) {
                    if (str9 != null) {
                        if (b85Var != null) {
                            j = new x51(b85Var.c, gebVar3.K0);
                        } else {
                            j = gebVar3.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (b85Var != null) {
                        b85Var.dismiss();
                    }
                    gebVar3.dismiss();
                    e T = LaunchActivity.T();
                    if (T instanceof pxe) {
                        ((pxe) T).h1();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                geb gebVar4 = (geb) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                mn7 mn7Var = (mn7) this.d;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    gebVar4.V2.add(tL_starGiftUnique2.slug);
                }
                mn7Var.a(bool5);
                return;
            case 15:
                geb gebVar5 = (geb) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((f31) this.c).b();
                ((b85[]) this.d)[0].dismiss();
                if (tL_error != null) {
                    an.h3(new jbb(gebVar5, tL_error, (byte) 5));
                    return;
                } else {
                    gebVar5.dismiss();
                    return;
                }
            case 16:
                df dfVar = (df) this.c;
                eob eobVar = (eob) this.d;
                ((df) this.b).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    dfVar.dismiss();
                    return;
                }
                eobVar.setErrorText(".");
                an.F3(-6.0f, eobVar, null);
                oz0.APP_ERROR.a();
                an.J3(eobVar);
                return;
            case 17:
                qhe qheVar2 = (qhe) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                ((df) this.b).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qheVar2.a(inputPeer);
                    return;
                }
                return;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                es5 es5Var = (es5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    es5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 19:
                lz7[] lz7VarArr = (lz7[]) this.c;
                krd krdVar = (krd) this.d;
                String str10 = (String) obj;
                ((z71) this.b).setLoading(false);
                if (!c.P(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new x51(lz7VarArr[0].H, krdVar).f0(str10, false);
                        return;
                    } else {
                        lz7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 20:
                ((f0f) this.b).n0((qhe) this.c, (hf5) this.d, (re5) obj);
                return;
            case 21:
                k1f k1fVar = (k1f) this.b;
                c cVar = (c) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!k1fVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(k1fVar.f, cVar.A())) {
                        je5 je5Var = new je5(cVar, str11, k1fVar.e, null, new ex0(k1fVar, cVar, user2, str11));
                        cVar.H0(je5Var);
                        k1fVar.n = new lb5(je5Var, (byte) 3);
                        return;
                    }
                    k1fVar.h = false;
                    k1fVar.d0.setLoading(false);
                    x51 b0 = x51.b0(k1fVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = qo6.M0(2131742461, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 22:
                ((pc9) ((View) obj)).t((TLRPC.User) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                return;
            default:
                lz7 lz7Var = (lz7) this.c;
                krd krdVar2 = (krd) this.d;
                String str12 = (String) obj;
                ((z71) this.b).setLoading(false);
                if (str12 == null) {
                    lz7Var.dismiss();
                    return;
                } else {
                    x51.d0(str12, lz7Var.H, krdVar2);
                    return;
                }
        }
    }

    public mn7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
