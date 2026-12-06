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
public final class ds7 implements mkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ds7(j1d j1dVar, mkc mkcVar, c cVar, s75 s75Var) {
        this.a = (byte) 16;
        this.c = j1dVar;
        this.d = mkcVar;
        this.b = s75Var;
    }

    @Override
    public final void a(Object obj) {
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        idb idbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        h41 j;
        String str;
        int i2 = 0;
        switch (this.a) {
            case 0:
                hs7 hs7Var = (hs7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (hs7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", nx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = uic.h(hs7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            if4.g(e, true);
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
                                            String str6 = ((i03) list2.get(0)).c;
                                            if (str6.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = xg4.y("+", str6, str2);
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
                                    str2 = xg4.y("+", country, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    hs7Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 1:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                Boolean bool2 = (Boolean) this.d;
                String str7 = (String) this.b;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749574;
                } else if (bool2.booleanValue()) {
                    i = 2131749571;
                } else {
                    i = 2131749572;
                }
                wz7.w(tL_starGiftUnique, fg6.a0(null, null, i, str7));
                return;
            case 2:
                oc8 oc8Var = (oc8) this.c;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                t04 t04Var = new t04(((dkb) this.d).f, oc8Var.getContext(), (b83) this.b, arrayList3);
                zc8 zc8Var = oc8Var.z0.q1;
                if (zc8Var != null) {
                    ((ujb) zc8Var).h(t04Var);
                    return;
                }
                return;
            case 3:
                yc8 yc8Var = (yc8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                mkc mkcVar = (mkc) obj;
                dd8 dd8Var = yc8Var.x;
                if ((storyItem instanceof hdb) && (idbVar = ((hdb) storyItem).a) != null) {
                    ic8 ic8Var = new ic8(idbVar, storyItem2, mkcVar, (byte) 1);
                    if (idbVar.F != 0) {
                        ConnectionsManager.getInstance(idbVar.c).cancelRequest(idbVar.F, true);
                        idbVar.F = 0;
                    }
                    idbVar.C = false;
                    idbVar.D = false;
                    idbVar.H(ic8Var);
                    return;
                }
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = qh7.s1(dd8Var.c2).j1(storyItem.dialogId);
                tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(dd8Var.c2).sendRequest(tL_stories_getStoriesByID, new ua5(yc8Var, storyItem, mkcVar, (byte) 28));
                return;
            case 4:
                pdb pdbVar = (pdb) obj;
                dd8 dd8Var2 = ((yc8) this.c).x;
                dd8Var2.s1.b(pdbVar.a, dd8Var2.b1, (TL_stories.StoryItem) this.d);
                f10.v(fg6.a0(null, null, 2131744330, pdbVar.b), new h41(dd8Var2.C0, (b83) this.b), 2131623990, 36);
                return;
            case 5:
                mz8 mz8Var = (mz8) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.d).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j2 = r8a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j2 == null) {
                        j2 = r8a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j2 == null) {
                        String[] strArr = pz8.s;
                        if4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, j2);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    mz8Var.e.add(imageReceiver);
                    imageReceiver.h1 = new nz8(new Runnable[]{new zy8(mz8Var, imageReceiver, (byte) 1)});
                    imageReceiver.d0(sr5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet, 0);
                    imageReceiver.I();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    mz8Var.d.add((oz8) hashMap3.get(num3));
                }
                mz8Var.g[0] = true;
                mz8Var.a();
                return;
            case 6:
                b1a b1aVar = (b1a) this.c;
                qh7 qh7Var = (qh7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    b1aVar.a(null);
                    return;
                }
                TLObject b2 = qh7Var.b2(l.longValue());
                if (b2 instanceof TLRPC.User) {
                    b1aVar.a(new c1a(str8, (TLRPC.User) b2));
                    return;
                } else if (b2 instanceof TLRPC.Chat) {
                    b1aVar.a(new d1a(str8, (TLRPC.Chat) b2));
                    return;
                } else {
                    return;
                }
            case 7:
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = ((r8a) this.c).W;
                ArrayList t0 = yw6.d0(i4).t0(5);
                HashSet hashSet = new HashSet();
                String K3 = ul.K3((String) this.b);
                String concat = " ".concat(K3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String K32 = ul.K3(tL_messages_stickerSet2.set.title);
                            if (K32.startsWith(K3) || K32.contains(concat)) {
                                arrayList5.add(new o8a(K32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = yw6.d0(i4).t0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String K33 = ul.K3(stickerSetCovered.set.title);
                            if (K33.startsWith(K3) || K33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = yw6.d0(i4).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                                    arrayList5.add(new o8a(stickerSetCovered.set.title));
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
                jm.g(((r8a) this.c).W).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                return;
            case 9:
                m2b m2bVar = (m2b) this.c;
                p11 p11Var = (p11) obj;
                p11Var.d();
                m2bVar.f1(((Long) this.d).longValue(), new ds7(m2bVar, p11Var, (z05[]) this.b, (byte) 11));
                return;
            case 10:
                m2b m2bVar2 = (m2b) this.c;
                z05 z05Var = (z05) this.b;
                String str9 = (String) obj;
                ((p11) this.d).b();
                if (!c.N(str9)) {
                    if (str9 != null) {
                        if (z05Var != null) {
                            j = new h41(z05Var.c, m2bVar2.H0);
                        } else {
                            j = m2bVar2.j();
                        }
                        j.f0(str9, false);
                        return;
                    }
                    if (z05Var != null) {
                        z05Var.dismiss();
                    }
                    m2bVar2.dismiss();
                    e S = LaunchActivity.S();
                    if (S instanceof wyc) {
                        ((wyc) S).W0();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                m2b m2bVar3 = (m2b) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((p11) this.d).b();
                ((z05[]) this.b)[0].dismiss();
                if (tL_error != null) {
                    ul.e3(new yza(m2bVar3, tL_error, (byte) 1));
                    return;
                } else {
                    m2bVar3.dismiss();
                    return;
                }
            case 12:
                wd wdVar = (wd) this.d;
                lcb lcbVar = (lcb) this.b;
                ((wd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    wdVar.dismiss();
                    return;
                }
                lcbVar.setErrorText(".");
                ul.C3(-6.0f, lcbVar, null);
                by0.APP_ERROR.a();
                ul.G3(lcbVar);
                return;
            case 13:
                mkc mkcVar2 = (mkc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ((wd) this.c).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    mkcVar2.a(inputPeer);
                    return;
                }
                return;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                lk5 lk5Var = (lk5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    lk5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 15:
                dq7[] dq7VarArr = (dq7[]) this.d;
                nvb nvbVar = (nvb) this.b;
                String str10 = (String) obj;
                ((g61) this.c).setLoading(false);
                if (!c.N(str10)) {
                    if (!TextUtils.isEmpty(str10)) {
                        new h41(dq7VarArr[0].E, nvbVar).f0(str10, false);
                        return;
                    } else {
                        dq7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((j1d) this.c).f0((mkc) this.d, (s75) this.b, (b75) obj);
                return;
            case 17:
                m2d m2dVar = (m2d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str11 = (String) obj;
                if (!m2dVar.r) {
                    if (!TextUtils.isEmpty(str11) && c.b(m2dVar.f, cVar.y())) {
                        t65 t65Var = new t65(cVar, str11, m2dVar.e, null, new rv0(m2dVar, cVar, user2, str11));
                        cVar.D0(t65Var);
                        m2dVar.n = new sk4(t65Var, (byte) 26);
                        return;
                    }
                    m2dVar.h = false;
                    m2dVar.a0.setLoading(false);
                    h41 b0 = h41.b0(m2dVar);
                    if (TextUtils.isEmpty(str11)) {
                        str = fg6.M0(2131742612, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            case 18:
                ((c29) ((View) obj)).z((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                return;
            default:
                dq7 dq7Var = (dq7) this.d;
                nvb nvbVar2 = (nvb) this.b;
                String str12 = (String) obj;
                ((g61) this.c).setLoading(false);
                if (str12 == null) {
                    dq7Var.dismiss();
                    return;
                } else {
                    h41.d0(str12, dq7Var.E, nvbVar2);
                    return;
                }
        }
    }

    public ds7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public ds7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ds7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
