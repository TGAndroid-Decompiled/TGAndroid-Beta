package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class mg implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public mg(int i, long j, h8c h8cVar, kyc kycVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = h8cVar;
        this.h = kycVar;
        this.n = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = null;
        long j = this.b;
        int i = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                h8c h8cVar = (h8c) obj2;
                kyc kycVar = (kyc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = ygb.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new sib(activity, h8cVar, j3, 13, km3.r(i, longValue), new uh(kycVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                kycVar.a(hashMap);
                return;
            case 1:
                final fh5 fh5Var = (fh5) obj5;
                final bh5 bh5Var = (bh5) obj3;
                final ej2 ej2Var = (ej2) obj2;
                String str = (String) obj;
                ye5 ye5Var = (ye5) obj4;
                fh5Var.h = false;
                if (bh5Var == null) {
                    ej2Var.a(null, str);
                    return;
                }
                String str2 = bh5Var.e;
                if (fh5Var.A(bh5Var) && !fh5Var.i(bh5Var)) {
                    fh5Var.g = bh5Var;
                    if ("sendTransaction".equals(str2) && bh5Var.f != null && pq7.v1(fh5Var.a).d4.contains(fh5.k(j, i).concat(".transfer"))) {
                        bh5Var.m = true;
                        fh5Var.B(bh5Var, ye5Var, new kyc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ej2 ej2Var2 = ej2Var;
                                bh5 bh5Var2 = bh5Var;
                                fh5 fh5Var2 = fh5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        fh5Var2.getClass();
                                        bh5Var2.m = false;
                                        fh5Var2.u(bh5Var2);
                                        ej2Var2.a(null, str3);
                                        return;
                                    default:
                                        fh5Var2.u(bh5Var2);
                                        ej2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (bh5Var.l < 0 && !"disconnect".equals(str2)) {
                        ej2Var.a(bh5Var, null);
                        return;
                    } else {
                        ye5Var.close();
                        fh5Var.e(bh5Var, false, new kyc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ej2 ej2Var2 = ej2Var;
                                bh5 bh5Var2 = bh5Var;
                                fh5 fh5Var2 = fh5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        fh5Var2.getClass();
                                        bh5Var2.m = false;
                                        fh5Var2.u(bh5Var2);
                                        ej2Var2.a(null, str3);
                                        return;
                                    default:
                                        fh5Var2.u(bh5Var2);
                                        ej2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                ej2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                j38.f(i).k(141, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                pq7 pq7Var = (pq7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                eq7 eq7Var = (eq7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        pq7Var.getMessagesController().f4(chat, true);
                        runnableArr[0] = pq7Var.r0(j, i, eq7Var);
                        return;
                    } else if (eq7Var != null) {
                        eq7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                pq7 pq7Var2 = (pq7) obj5;
                TLObject tLObject = (TLObject) obj2;
                mv6 mv6Var = (mv6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        pq7Var2.o4(webpagepreview.users, false);
                        pq7Var2.h4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((fi7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((fi7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            mv6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((fi7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    wz5.S(((fi7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((fi7) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        et7 messagesStorage = pq7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.l1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        pq7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mg(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public mg(pq7 pq7Var, HashMap hashMap, String str, TLObject tLObject, mv6 mv6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = pq7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = mv6Var;
        this.b = j;
        this.c = i;
    }

    public mg(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable;
        this.b = j;
        this.c = i;
        this.n = obj4;
    }
}
