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
public final class bg7 implements d8f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bg7(sqf sqfVar, d8f d8fVar, c cVar, db5 db5Var) {
        this.a = (byte) 20;
        this.b = sqfVar;
        this.c = d8fVar;
        this.d = db5Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        qdb qdbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        u41 i2;
        String str;
        int i3 = 0;
        switch (this.a) {
            case 0:
                oqb[] oqbVarArr = (oqb[]) this.c;
                ve7 ve7Var = (ve7) this.d;
                rzc rzcVar = (rzc) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (rzcVar != null) {
                        oqbVarArr[0] = rzcVar.bot_info;
                    }
                    nm.h3(ve7Var);
                    return;
                }
                return;
            case 1:
                gu7 gu7Var = (gu7) this.b;
                qzc qzcVar = (qzc) this.c;
                String str2 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (gu7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (qzcVar != null) {
                        intent2.putExtra("name", hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        qzc f = b6f.h(gu7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            tg4.g(e, true);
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
                                            String str6 = ((b03) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ss6.o("+", str6, str2);
                                            i3 = 1;
                                        } else {
                                            min--;
                                        }
                                    }
                                }
                                if (i3 == 0) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = ss6.o("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    gu7Var.a.getParentActivity().startActivity(intent2);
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
                d28.x(tL_starGiftUnique, ki6.a0(null, null, i, str7), null);
                return;
            case 3:
                me8 me8Var = (me8) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((x7c) obj);
                e24 e24Var = new e24(((qkb) this.c).f, me8Var.getContext(), (x73) this.d, arrayList3);
                xe8 xe8Var = me8Var.C0.u1;
                if (xe8Var != null) {
                    ((hkb) xe8Var).h(e24Var);
                    return;
                }
                return;
            case 4:
                we8 we8Var = (we8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                d8f d8fVar = (d8f) obj;
                bf8 bf8Var = we8Var.x;
                if ((storyItem instanceof odb) && (qdbVar = ((odb) storyItem).a) != null) {
                    o28 o28Var = new o28(qdbVar, storyItem2, d8fVar, (byte) 10);
                    if (qdbVar.F != 0) {
                        ConnectionsManager.getInstance(qdbVar.c).cancelRequest(qdbVar.F, true);
                        qdbVar.F = 0;
                    }
                    qdbVar.C = false;
                    qdbVar.D = false;
                    qdbVar.H(o28Var);
                    return;
                }
                nae naeVar = new nae();
                naeVar.peer = gj7.w1(bf8Var.g2).n1(storyItem.dialogId);
                naeVar.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(bf8Var.g2).sendRequest(naeVar, new me5(we8Var, storyItem, d8fVar, (byte) 28));
                return;
            case 5:
                xdb xdbVar = (xdb) obj;
                bf8 bf8Var2 = ((we8) this.b).x;
                bf8Var2.w1.b(xdbVar.a, bf8Var2.f1, (TL_stories.StoryItem) this.c);
                h50.w(ki6.a0(null, null, 2131744184, xdbVar.b), new u41(bf8Var2.G0, (x73) this.d), 2131623990, 36);
                return;
            case 6:
                x09 x09Var = (x09) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.c).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i4 = v9a.i(tL_messages_stickerSet, num + "️⃣");
                    if (i4 == null) {
                        i4 = v9a.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i4 == null) {
                        String[] strArr = a19.s;
                        tg4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, i4);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    x09Var.e.add(imageReceiver);
                    imageReceiver.k1 = new y09(new Runnable[]{new fw8(x09Var, imageReceiver, (byte) 19)});
                    imageReceiver.b0(yt5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.H();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    Integer num3 = (Integer) arrayList4.get(i5);
                    num3.getClass();
                    x09Var.d.add((z09) hashMap3.get(num3));
                }
                x09Var.g[0] = true;
                x09Var.a();
                return;
            case 7:
                f2a f2aVar = (f2a) this.b;
                gj7 gj7Var = (gj7) this.c;
                String str8 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    f2aVar.a(null);
                    return;
                }
                TLObject f2 = gj7Var.f2(l.longValue());
                if (f2 instanceof qzc) {
                    f2aVar.a(new g2a(str8, (qzc) f2, (byte) 0));
                    return;
                } else if (f2 instanceof tub) {
                    f2aVar.a(new g2a(str8, (tub) f2, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 8:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i6 = ((v9a) this.b).c0;
                ArrayList u0 = sy6.e0(i6).u0(5);
                HashSet hashSet = new HashSet();
                String N3 = nm.N3((String) this.c);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i7 = 0; i7 < u0.size(); i7++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i7);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = nm.N3(tL_messages_stickerSet2.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList5.add(new s9a(N32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = sy6.e0(i6).w0[1];
                if (arrayList6 != null) {
                    while (i3 < arrayList6.size()) {
                        rrc rrcVar = (rrc) arrayList6.get(i3);
                        if (rrcVar != null && (stickerSet = rrcVar.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = nm.N3(rrcVar.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (rrcVar instanceof vrc) {
                                    TLRPC.TL_messages_stickerSet n0 = sy6.e0(i6).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList = n0.documents;
                                    } else {
                                        arrayList = null;
                                    }
                                } else if (rrcVar instanceof trc) {
                                    arrayList = ((trc) rrcVar).documents;
                                } else {
                                    arrayList = rrcVar.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new s9a(rrcVar.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet.add(Long.valueOf(rrcVar.set.id));
                                }
                            }
                        }
                        i3++;
                    }
                }
                runnable.run();
                return;
            case 9:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                cn.g(((v9a) this.b).c0).f(arrayList7);
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj3 = arrayList7.get(i3);
                    i3++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 10:
                c3b c3bVar = (c3b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                jl9 jl9Var = (jl9) this.d;
                Boolean bool3 = (Boolean) obj;
                if (bool3.booleanValue()) {
                    c3bVar.W2.add(starGift.slug);
                }
                jl9Var.a(bool3);
                return;
            case 11:
                boolean[] zArr = (boolean[]) this.b;
                bw0 bw0Var = (bw0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool4 = (Boolean) obj;
                if (!zArr[0]) {
                    if (!bool4.booleanValue()) {
                        zArr[0] = true;
                        bw0Var.a(Boolean.FALSE);
                        return;
                    }
                    int i8 = iArr[0] - 1;
                    iArr[0] = i8;
                    if (i8 == 0) {
                        bw0Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                c3b c3bVar2 = (c3b) this.b;
                d21 d21Var = (d21) obj;
                d21Var.d();
                c3bVar2.j1(((Long) this.c).longValue(), new bg7(c3bVar2, d21Var, (z35[]) this.d, (byte) 15));
                return;
            case 13:
                c3b c3bVar3 = (c3b) this.b;
                z35 z35Var = (z35) this.d;
                String str9 = (String) obj;
                ((d21) this.c).b();
                if (!c.P(str9)) {
                    if (str9 != null) {
                        if (z35Var != null) {
                            i2 = new u41(z35Var.c, c3bVar3.K0);
                        } else {
                            i2 = c3bVar3.i();
                        }
                        i2.f0(str9, false);
                        return;
                    }
                    if (z35Var != null) {
                        z35Var.dismiss();
                    }
                    c3bVar3.dismiss();
                    e T = LaunchActivity.T();
                    if (T instanceof cof) {
                        ((cof) T).h1();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                c3b c3bVar4 = (c3b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                bg7 bg7Var = (bg7) this.d;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    c3bVar4.V2.add(tL_starGiftUnique2.slug);
                }
                bg7Var.a(bool5);
                return;
            case 15:
                c3b c3bVar5 = (c3b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((d21) this.c).b();
                ((z35[]) this.d)[0].dismiss();
                if (tL_error != null) {
                    nm.h3(new r0b(c3bVar5, tL_error, (byte) 1));
                    return;
                } else {
                    c3bVar5.dismiss();
                    return;
                }
            case 16:
                ze zeVar = (ze) this.c;
                vcb vcbVar = (vcb) this.d;
                ((ze) this.b).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zeVar.dismiss();
                    return;
                }
                vcbVar.setErrorText(".");
                nm.F3(-6.0f, vcbVar, null);
                oy0.APP_ERROR.a();
                nm.J3(vcbVar);
                return;
            case 17:
                d8f d8fVar2 = (d8f) this.c;
                p5c p5cVar = (p5c) this.d;
                ((ze) this.b).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    d8fVar2.a(p5cVar);
                    return;
                }
                return;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                pm5 pm5Var = (pm5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    pm5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 19:
                fs7[] fs7VarArr = (fs7[]) this.c;
                wie wieVar = (wie) this.d;
                String str10 = (String) obj;
                ((v61) this.b).setLoading(false);
                if (!c.P(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new u41(fs7VarArr[0].H, wieVar).f0(str10, false);
                        return;
                    } else {
                        fs7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 20:
                ((sqf) this.b).n0((d8f) this.c, (db5) this.d, (oa5) obj);
                return;
            case 21:
                ((t39) ((View) obj)).w((qzc) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                return;
            case 22:
                wrf wrfVar = (wrf) this.b;
                c cVar = (c) this.c;
                qzc qzcVar2 = (qzc) this.d;
                String str11 = (String) obj;
                if (!wrfVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(wrfVar.f, cVar.A())) {
                        ga5 ga5Var = new ga5(cVar, str11, wrfVar.e, null, new ew0(wrfVar, cVar, qzcVar2, str11));
                        cVar.H0(ga5Var);
                        wrfVar.n = new r45(ga5Var, (byte) 5);
                        return;
                    }
                    wrfVar.h = false;
                    wrfVar.d0.setLoading(false);
                    u41 b0 = u41.b0(wrfVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = ki6.M0(2131742461, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            default:
                fs7 fs7Var = (fs7) this.c;
                wie wieVar2 = (wie) this.d;
                String str12 = (String) obj;
                ((v61) this.b).setLoading(false);
                if (str12 == null) {
                    fs7Var.dismiss();
                    return;
                } else {
                    u41.d0(str12, fs7Var.H, wieVar2);
                    return;
                }
        }
    }

    public bg7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
