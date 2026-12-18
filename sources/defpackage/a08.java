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
public final class a08 implements yvc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public a08(jed jedVar, yvc yvcVar, c cVar, ge5 ge5Var) {
        this.a = (byte) 16;
        this.c = jedVar;
        this.d = yvcVar;
        this.b = ge5Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        inb inbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        d51 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                e08 e08Var = (e08) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (e08Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", gz2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = ztc.h(e08Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            pj4.g(e, true);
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
                                            String str6 = ((c23) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ny6.m("+", str6, str2);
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
                                    str2 = ny6.m("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    e08Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 1:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                Boolean bool2 = (Boolean) this.d;
                String str7 = (String) this.b;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749527;
                } else if (bool2.booleanValue()) {
                    i = 2131749524;
                } else {
                    i = 2131749525;
                }
                j88.x(tL_starGiftUnique, on6.a0(null, null, i, str7), null);
                return;
            case 2:
                il8 il8Var = (il8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                h44 h44Var = new h44(((kub) this.d).f, il8Var.getContext(), (y93) this.b, arrayList3);
                tl8 tl8Var = il8Var.C0.u1;
                if (tl8Var != null) {
                    ((bub) tl8Var).h(h44Var);
                    return;
                }
                return;
            case 3:
                sl8 sl8Var = (sl8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                yvc yvcVar = (yvc) obj;
                xl8 xl8Var = sl8Var.x;
                if ((storyItem instanceof hnb) && (inbVar = ((hnb) storyItem).a) != null) {
                    yf8 yf8Var = new yf8(inbVar, storyItem2, yvcVar, (byte) 6);
                    if (inbVar.F != 0) {
                        ConnectionsManager.getInstance(inbVar.c).cancelRequest(inbVar.F, true);
                        inbVar.F = 0;
                    }
                    inbVar.C = false;
                    inbVar.D = false;
                    inbVar.H(yf8Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = ep7.s1(xl8Var.g2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(xl8Var.g2).sendRequest(tL_stories_getStoriesByID, new nh8(sl8Var, storyItem, yvcVar, (byte) 1));
                return;
            case 4:
                pnb pnbVar = (pnb) obj;
                xl8 xl8Var2 = ((sl8) this.c).x;
                xl8Var2.w1.b(pnbVar.a, xl8Var2.f1, (TL_stories.StoryItem) this.d);
                y40.w(on6.a0(null, null, 2131744255, pnbVar.b), new d51(xl8Var2.G0, (y93) this.b), 2131623990, 36);
                return;
            case 5:
                k89 k89Var = (k89) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i3 = iia.i(tL_messages_stickerSet, num + "️⃣");
                    if (i3 == null) {
                        i3 = iia.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i3 == null) {
                        String[] strArr = n89.s;
                        pj4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, i3);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    k89Var.e.add(imageReceiver);
                    imageReceiver.k1 = new l89(new Runnable[]{new k39(k89Var, imageReceiver, (byte) 18)});
                    imageReceiver.c0(qy5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.H();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Integer num3 = (Integer) arrayList4.get(i4);
                    num3.getClass();
                    k89Var.d.add((m89) hashMap3.get(num3));
                }
                k89Var.g[0] = true;
                k89Var.a();
                return;
            case 6:
                paa paaVar = (paa) this.c;
                ep7 ep7Var = (ep7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    paaVar.a(null);
                    return;
                }
                TLObject b2 = ep7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    paaVar.a(new qaa(str8, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    paaVar.a(new raa(str8, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = ((iia) this.c).c0;
                ArrayList t0 = l47.d0(i5).t0(5);
                HashSet hashSet = new HashSet();
                String L3 = cm.L3((String) this.b);
                String concat = " ".concat(L3);
                if (t0 != null) {
                    for (int i6 = 0; i6 < t0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String L32 = cm.L3(tL_messages_stickerSet2.set.title);
                            if (L32.startsWith(L3) || L32.contains(concat)) {
                                arrayList5.add(new fia(L32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = l47.d0(i5).w0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String L33 = cm.L3(stickerSetCovered.set.title);
                            if (L33.startsWith(L3) || L33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = l47.d0(i5).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new fia(stickerSetCovered.set.title));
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
                rm.g(((iia) this.c).c0).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                pcb pcbVar = (pcb) this.c;
                k21 k21Var = (k21) obj;
                k21Var.d();
                pcbVar.h1(((Long) this.d).longValue(), new a08(pcbVar, k21Var, (y65[]) this.b, (byte) 10));
                return;
            case 10:
                pcb pcbVar2 = (pcb) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((k21) this.d).b();
                ((y65[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    cm.f3(new gka(pcbVar2, tL_error, (byte) 28));
                    return;
                } else {
                    pcbVar2.dismiss();
                    return;
                }
            case 11:
                pcb pcbVar3 = (pcb) this.c;
                y65 y65Var = (y65) this.b;
                String str9 = (String) obj;
                ((k21) this.d).b();
                if (!c.N(str9)) {
                    if (str9 != null) {
                        if (y65Var != null) {
                            j = new d51(y65Var.c, pcbVar3.K0);
                        } else {
                            j = pcbVar3.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (y65Var != null) {
                        y65Var.dismiss();
                    }
                    pcbVar3.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof vbd) {
                        ((vbd) S).e1();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ee eeVar = (ee) this.d;
                omb ombVar = (omb) this.b;
                ((ee) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    eeVar.dismiss();
                    return;
                }
                ombVar.setErrorText(".");
                cm.D3(-6.0f, ombVar, null);
                uy0.APP_ERROR.a();
                cm.H3(ombVar);
                return;
            case 13:
                yvc yvcVar2 = (yvc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((ee) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    yvcVar2.a(inputPeer);
                    return;
                }
                return;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                gr5 gr5Var = (gr5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    gr5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 15:
                dy7[] dy7VarArr = (dy7[]) this.d;
                f6c f6cVar = (f6c) this.b;
                String str10 = (String) obj;
                ((f71) this.c).setLoading(false);
                if (!c.N(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new d51(dy7VarArr[0].H, f6cVar).f0(str10, false);
                        return;
                    } else {
                        dy7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((jed) this.c).m0((yvc) this.d, (ge5) this.b, (pd5) obj);
                return;
            case 17:
                nfd nfdVar = (nfd) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!nfdVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(nfdVar.f, cVar.y())) {
                        hd5 hd5Var = new hd5(cVar, str11, nfdVar.e, null, new kw0(nfdVar, cVar, user2, str11));
                        cVar.E0(hd5Var);
                        nfdVar.n = new cp4(hd5Var, (byte) 28);
                        return;
                    }
                    nfdVar.h = false;
                    nfdVar.d0.setLoading(false);
                    d51 b0 = d51.b0(nfdVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = on6.M0(2131742534, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 18:
                ((cb9) ((View) obj)).x((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                dy7 dy7Var = (dy7) this.d;
                f6c f6cVar2 = (f6c) this.b;
                String str12 = (String) obj;
                ((f71) this.c).setLoading(false);
                if (str12 == null) {
                    dy7Var.dismiss();
                    return;
                } else {
                    d51.d0(str12, dy7Var.H, f6cVar2);
                    return;
                }
        }
    }

    public a08(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public a08(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public a08(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
