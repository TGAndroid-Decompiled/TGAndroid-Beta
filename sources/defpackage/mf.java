package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class mf implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public mf(int i, long j, f6c f6cVar, yvc yvcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = f6cVar;
        this.h = yvcVar;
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
                f6c f6cVar = (f6c) obj2;
                yvc yvcVar = (yvc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = afb.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new ugb(activity, f6cVar, j3, 13, gl3.r(i, longValue), new ug(yvcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                yvcVar.a(hashMap);
                return;
            case 1:
                final wf5 wf5Var = (wf5) obj5;
                final sf5 sf5Var = (sf5) obj3;
                final ai2 ai2Var = (ai2) obj2;
                String str = (String) obj;
                pd5 pd5Var = (pd5) obj4;
                wf5Var.h = false;
                if (sf5Var == null) {
                    ai2Var.a(null, str);
                    return;
                }
                String str2 = sf5Var.e;
                if (wf5Var.A(sf5Var) && !wf5Var.i(sf5Var)) {
                    wf5Var.g = sf5Var;
                    if ("sendTransaction".equals(str2) && sf5Var.f != null && ep7.s1(wf5Var.a).d4.contains(wf5.k(j, i).concat(".transfer"))) {
                        sf5Var.m = true;
                        wf5Var.B(sf5Var, pd5Var, new yvc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ai2 ai2Var2 = ai2Var;
                                sf5 sf5Var2 = sf5Var;
                                wf5 wf5Var2 = wf5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        wf5Var2.getClass();
                                        sf5Var2.m = false;
                                        wf5Var2.u(sf5Var2);
                                        ai2Var2.a(null, str3);
                                        return;
                                    default:
                                        wf5Var2.u(sf5Var2);
                                        ai2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (sf5Var.l < 0 && !"disconnect".equals(str2)) {
                        ai2Var.a(sf5Var, null);
                        return;
                    } else {
                        pd5Var.close();
                        wf5Var.e(sf5Var, false, new yvc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ai2 ai2Var2 = ai2Var;
                                sf5 sf5Var2 = sf5Var;
                                wf5 wf5Var2 = wf5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        wf5Var2.getClass();
                                        sf5Var2.m = false;
                                        wf5Var2.u(sf5Var2);
                                        ai2Var2.a(null, str3);
                                        return;
                                    default:
                                        wf5Var2.u(sf5Var2);
                                        ai2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                ai2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                v18.f(i).k(141, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                ep7 ep7Var = (ep7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                to7 to7Var = (to7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ep7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = ep7Var.r0(j, i, to7Var);
                        return;
                    } else if (to7Var != null) {
                        to7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ep7 ep7Var2 = (ep7) obj5;
                TLObject tLObject = (TLObject) obj2;
                cu6 cu6Var = (cu6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ep7Var2.k4(webpagepreview.users, false);
                        ep7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((ug7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((ug7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            cu6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((ug7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    py5.S(((ug7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((ug7) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        sr7 messagesStorage = ep7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.l1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ep7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mf(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public mf(ep7 ep7Var, HashMap hashMap, String str, TLObject tLObject, cu6 cu6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ep7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = cu6Var;
        this.b = j;
        this.c = i;
    }

    public mf(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
