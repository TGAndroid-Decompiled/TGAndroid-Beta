package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class rf implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rf(int i, long j, wqb wqbVar, rfc rfcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = wqbVar;
        this.h = rfcVar;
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
                wqb wqbVar = (wqb) obj2;
                rfc rfcVar = (rfc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = e0b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new x1b(activity, wqbVar, j3, 13, fh3.r(i, longValue), new zg(rfcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                rfcVar.a(hashMap);
                return;
            case 1:
                final s65 s65Var = (s65) obj5;
                final o65 o65Var = (o65) obj3;
                final wf2 wf2Var = (wf2) obj2;
                String str = (String) obj;
                v45 v45Var = (v45) obj4;
                s65Var.h = false;
                if (o65Var == null) {
                    wf2Var.a(null, str);
                    return;
                }
                String str2 = o65Var.e;
                if (s65Var.A(o65Var) && !s65Var.i(o65Var)) {
                    s65Var.g = o65Var;
                    if ("sendTransaction".equals(str2) && o65Var.f != null && ye7.t1(s65Var.a).Y3.contains(s65.k(j, i).concat(".transfer"))) {
                        o65Var.m = true;
                        s65Var.B(o65Var, v45Var, new rfc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                wf2 wf2Var2 = wf2Var;
                                o65 o65Var2 = o65Var;
                                s65 s65Var2 = s65Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        s65Var2.getClass();
                                        o65Var2.m = false;
                                        s65Var2.u(o65Var2);
                                        wf2Var2.a(null, str3);
                                        return;
                                    default:
                                        s65Var2.u(o65Var2);
                                        wf2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (o65Var.l < 0 && !"disconnect".equals(str2)) {
                        wf2Var.a(o65Var, null);
                        return;
                    } else {
                        v45Var.close();
                        s65Var.e(o65Var, false, new rfc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                wf2 wf2Var2 = wf2Var;
                                o65 o65Var2 = o65Var;
                                s65 s65Var2 = s65Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        s65Var2.getClass();
                                        o65Var2.m = false;
                                        s65Var2.u(o65Var2);
                                        wf2Var2.a(null, str3);
                                        return;
                                    default:
                                        s65Var2.u(o65Var2);
                                        wf2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                wf2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                op7.f(i).k(139, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                ye7 ye7Var = (ye7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                ne7 ne7Var = (ne7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ye7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = ye7Var.r0(j, i, ne7Var);
                        return;
                    } else if (ne7Var != null) {
                        ne7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ye7 ye7Var2 = (ye7) obj5;
                TLObject tLObject = (TLObject) obj2;
                zj6 zj6Var = (zj6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ye7Var2.k4(webpagepreview.users, false);
                        ye7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((s67) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((s67) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            zj6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((s67) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    dp5.R(((s67) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((s67) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        nh7 messagesStorage = ye7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ye7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rf(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public rf(ye7 ye7Var, HashMap hashMap, String str, TLObject tLObject, zj6 zj6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ye7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = zj6Var;
        this.b = j;
        this.c = i;
    }

    public rf(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
