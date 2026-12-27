package defpackage;

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class qi5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qi5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        on1 on1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                an.h3(new oi5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (j75) obj, (byte) 1));
                return;
            case 1:
                op5 op5Var = (op5) obj3;
                String str = (String) obj;
                pp5 pp5Var = op5Var.r;
                if (Objects.equals(op5Var.h, (String) obj2) && (tLObject instanceof cmc)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<TLRPC.StickerSetCovered> arrayList2 = ((cmc) tLObject).sets;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i2);
                        i2++;
                        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = stickerSetCovered2.covers;
                        if (!pp5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList u0 = q57.e0(pp5.i0(pp5Var)).u0(pp5Var.m0());
                    int size2 = u0.size();
                    while (i < size2) {
                        Object obj4 = u0.get(i);
                        i++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    an.h3(new oi5(op5Var, arrayList, arrayList3, str, (byte) 4));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.I1;
                an.h3(new j75((LaunchActivity) obj3, tLObject, (jad) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.I1;
                an.h3(new j75((LaunchActivity) obj3, (hc6) obj2, tLObject, (TLRPC.TL_wallPaper) obj, tL_error, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.I1;
                an.h3(new j75((LaunchActivity) obj3, tLObject, (df) obj2, (hc6) obj, tL_error, (byte) 14));
                return;
            case 5:
                an.h3(new j75((Object) ((ej6) obj3), tL_error, (Object) tLObject, (Object) ((TLRPC.TL_inputInvoiceSlug) obj2), (Object) ((String) obj), (byte) 15));
                return;
            case 6:
                an.h3(new c56((xp6) obj3, (df[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 23));
                return;
            case 7:
                an.h3(new j75((h6b) ((js6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((twc) obj), (byte) 17));
                return;
            case 8:
                an.h3(new j75((h6b) ((mt6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((nvc) obj), (byte) 18));
                return;
            case 9:
                an.h3(new j75((h6b) ((mt6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((duc) obj), (byte) 19));
                return;
            case 10:
                an.h3(new j75((hu6) obj3, tLObject, (TLRPC.TL_inputInvoicePremiumAuthCode) obj2, (TLRPC.TL_inputStorePaymentAuthCode) obj, tL_error, (byte) 21));
                return;
            case 11:
                ((ux6) obj3).e((sx6) obj2, (kjd) obj, tLObject, tL_error);
                return;
            case 12:
                ((ux6) obj3).e((sx6) obj2, (mjd) obj, tLObject, tL_error);
                return;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                return;
            case 14:
                q57 q57Var = (q57) obj3;
                d5d d5dVar = (d5d) obj;
                if (tL_error != null && jl4.r(tL_error.text) && obj2 != null) {
                    q57Var.getFileRefController().u(new Object[]{d5dVar}, obj2);
                    return;
                } else {
                    an.h3(new p27(q57Var, (byte) 6));
                    return;
                }
            case 15:
                q57 q57Var2 = (q57) obj3;
                oad oadVar = (oad) obj;
                if (tL_error != null && jl4.r(tL_error.text) && obj2 != null) {
                    q57Var2.getFileRefController().u(new Object[]{oadVar}, obj2);
                    return;
                }
                return;
            case 16:
                an.h3(new qb7(tL_error, (z71) obj3, (n91) obj2, (Runnable) obj, (byte) 4));
                return;
            case 17:
                gk7 gk7Var = (gk7) obj3;
                String str6 = (String) obj2;
                rhd rhdVar = (rhd) obj;
                gk7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        on1Var = elb.n0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    an.h3(new xd7(gk7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 3));
                }
                an.h3(new j75((Object) gk7Var, tL_error, (Object) on1Var, (Object) str6, (Object) rhdVar, (byte) 22));
                return;
            case 18:
                dk7 dk7Var = (dk7) obj3;
                String str7 = (String) obj2;
                jz jzVar = (jz) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        on1Var = elb.n0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), dk7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(dk7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                an.h3(new qb7(dk7Var, on1Var, str7, jzVar, (byte) 5));
                return;
            case 19:
                kq7 kq7Var = (kq7) obj3;
                e eVar = (e) obj2;
                x3d x3dVar = (x3d) obj;
                if (tL_error != null) {
                    an.h3(new dm7(kq7Var, tL_error, eVar, x3dVar, (byte) 2));
                    return;
                } else if (tLObject instanceof kmc) {
                    kmc kmcVar = (kmc) tLObject;
                    kq7Var.f4(kmcVar.updates, false);
                    an.h3(new aj2(kq7Var, kmcVar, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 20:
                kq7 kq7Var2 = (kq7) obj3;
                e eVar2 = (e) obj2;
                ayc aycVar = (ayc) obj;
                if (tL_error != null) {
                    an.h3(new dm7(kq7Var2, tL_error, eVar2, aycVar, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                kq7Var2.f4(updates, false);
                an.h3(new xd7(kq7Var2, updates, (byte) 18));
                return;
            case 21:
                kq7 kq7Var3 = (kq7) obj3;
                nad nadVar = (nad) obj;
                if (tL_error != null && jl4.r(tL_error.text)) {
                    kq7Var3.getFileRefController().u(new Object[]{nadVar}, obj2);
                    return;
                }
                return;
            case 22:
                an.h3(new j75((Object) ((kq7) obj3), tL_error, (Object) tLObject, (Object) ((Long) obj2), (Object) ((z54) obj), (byte) 25));
                return;
            case 23:
                kq7 kq7Var4 = (kq7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    an.h3(new rn7(kq7Var4, chatFull, str8, (byte) 3));
                    return;
                }
                return;
            case 24:
                kq7 kq7Var5 = (kq7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = yg2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        kq7Var5.c4(i3, i4, chat.id);
                    } else {
                        kq7Var5.d4(i3, -1, i4);
                    }
                    at7 messagesStorage = kq7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.j2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 25:
                kq7 kq7Var6 = (kq7) obj3;
                pn7 pn7Var = (pn7) obj2;
                ce2 ce2Var = (ce2) obj;
                kq7Var6.getClass();
                if (tLObject != null) {
                    kq7Var6.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var6, (byte) 13));
                    if (pn7Var != null) {
                        pn7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (ce2Var != null) {
                        ce2Var.run();
                        return;
                    }
                    return;
                } else if (pn7Var != null) {
                    pn7Var.run();
                    return;
                } else {
                    return;
                }
            case 26:
                an.h3(new qs7((rz7) obj3, (TLRPC.TL_contacts_importedContacts) tLObject, (TLRPC.TL_inputPhoneContact) obj2, tL_error, (i1d) obj, (byte) 1));
                return;
            case 27:
                an.h3(new qb7((m18) obj3, (qv1) obj2, tLObject, (lg5) obj, (byte) 13));
                return;
            case 28:
                an.h3(new qs7((nh8) obj3, tL_error, (Bundle) obj2, tLObject, (twc) obj, (byte) 4));
                return;
            default:
                p pVar = (p) obj3;
                y18 y18Var = (y18) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    an.h3(new m98(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, y18Var, (byte) 6));
                    return;
                } else {
                    an.h3(new m98(pVar, tL_error, tLMethod, (byte) 7));
                    return;
                }
        }
    }
}
