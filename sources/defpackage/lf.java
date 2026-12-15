package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class lf implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public lf(int i, long j, rxb rxbVar, qmc qmcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = rxbVar;
        this.h = qmcVar;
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
                rxb rxbVar = (rxb) obj2;
                qmc qmcVar = (qmc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = a7b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new v8b(activity, rxbVar, j3, 13, ri3.r(i, longValue), new tg(qmcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                qmcVar.a(hashMap);
                return;
            case 1:
                final cb5 cb5Var = (cb5) obj5;
                final ya5 ya5Var = (ya5) obj3;
                final xg2 xg2Var = (xg2) obj2;
                String str = (String) obj;
                w85 w85Var = (w85) obj4;
                cb5Var.h = false;
                if (ya5Var == null) {
                    xg2Var.a(null, str);
                    return;
                }
                String str2 = ya5Var.e;
                if (cb5Var.A(ya5Var) && !cb5Var.i(ya5Var)) {
                    cb5Var.g = ya5Var;
                    if ("sendTransaction".equals(str2) && ya5Var.f != null && ij7.s1(cb5Var.a).a4.contains(cb5.k(j, i).concat(".transfer"))) {
                        ya5Var.m = true;
                        cb5Var.B(ya5Var, w85Var, new qmc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                xg2 xg2Var2 = xg2Var;
                                ya5 ya5Var2 = ya5Var;
                                cb5 cb5Var2 = cb5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        cb5Var2.getClass();
                                        ya5Var2.m = false;
                                        cb5Var2.u(ya5Var2);
                                        xg2Var2.a(null, str3);
                                        return;
                                    default:
                                        cb5Var2.u(ya5Var2);
                                        xg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (ya5Var.l < 0 && !"disconnect".equals(str2)) {
                        xg2Var.a(ya5Var, null);
                        return;
                    } else {
                        w85Var.close();
                        cb5Var.e(ya5Var, false, new qmc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                xg2 xg2Var2 = xg2Var;
                                ya5 ya5Var2 = ya5Var;
                                cb5 cb5Var2 = cb5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        cb5Var2.getClass();
                                        ya5Var2.m = false;
                                        cb5Var2.u(ya5Var2);
                                        xg2Var2.a(null, str3);
                                        return;
                                    default:
                                        cb5Var2.u(ya5Var2);
                                        xg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                xg2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                ov7.f(i).k(141, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                ij7 ij7Var = (ij7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                wi7 wi7Var = (wi7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ij7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = ij7Var.r0(j, i, wi7Var);
                        return;
                    } else if (wi7Var != null) {
                        wi7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ij7 ij7Var2 = (ij7) obj5;
                TLObject tLObject = (TLObject) obj2;
                ro6 ro6Var = (ro6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ij7Var2.k4(webpagepreview.users, false);
                        ij7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((xa7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((xa7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            ro6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((xa7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    pt5.S(((xa7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((xa7) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        wl7 messagesStorage = ij7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.k1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ij7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lf(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public lf(ij7 ij7Var, HashMap hashMap, String str, TLObject tLObject, ro6 ro6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ij7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = ro6Var;
        this.b = j;
        this.c = i;
    }

    public lf(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
