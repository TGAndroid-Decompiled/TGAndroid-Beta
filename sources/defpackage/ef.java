package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class ef implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ef(int i, long j, nvb nvbVar, mkc mkcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = nvbVar;
        this.h = mkcVar;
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
                nvb nvbVar = (nvb) obj2;
                mkc mkcVar = (mkc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = x4b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new q6b(activity, nvbVar, j3, 13, ai3.r(i, longValue), new ng(mkcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                mkcVar.a(hashMap);
                return;
            case 1:
                final h95 h95Var = (h95) obj5;
                final d95 d95Var = (d95) obj3;
                final lg2 lg2Var = (lg2) obj2;
                String str = (String) obj;
                b75 b75Var = (b75) obj4;
                h95Var.h = false;
                if (d95Var == null) {
                    lg2Var.a(null, str);
                    return;
                }
                String str2 = d95Var.e;
                if (h95Var.A(d95Var) && !h95Var.i(d95Var)) {
                    h95Var.g = d95Var;
                    if ("sendTransaction".equals(str2) && d95Var.f != null && qh7.s1(h95Var.a).a4.contains(h95.k(j, i).concat(".transfer"))) {
                        d95Var.m = true;
                        h95Var.B(d95Var, b75Var, new mkc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                lg2 lg2Var2 = lg2Var;
                                d95 d95Var2 = d95Var;
                                h95 h95Var2 = h95Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        h95Var2.getClass();
                                        d95Var2.m = false;
                                        h95Var2.u(d95Var2);
                                        lg2Var2.a(null, str3);
                                        return;
                                    default:
                                        h95Var2.u(d95Var2);
                                        lg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (d95Var.l < 0 && !"disconnect".equals(str2)) {
                        lg2Var.a(d95Var, null);
                        return;
                    } else {
                        b75Var.close();
                        h95Var.e(d95Var, false, new mkc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                lg2 lg2Var2 = lg2Var;
                                d95 d95Var2 = d95Var;
                                h95 h95Var2 = h95Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        h95Var2.getClass();
                                        d95Var2.m = false;
                                        h95Var2.u(d95Var2);
                                        lg2Var2.a(null, str3);
                                        return;
                                    default:
                                        h95Var2.u(d95Var2);
                                        lg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                lg2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                yt7.f(i).k(141, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                qh7 qh7Var = (qh7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                fh7 fh7Var = (fh7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        qh7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = qh7Var.r0(j, i, fh7Var);
                        return;
                    } else if (fh7Var != null) {
                        fh7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                qh7 qh7Var2 = (qh7) obj5;
                TLObject tLObject = (TLObject) obj2;
                qm6 qm6Var = (qm6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        qh7Var2.k4(webpagepreview.users, false);
                        qh7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((k97) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((k97) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            qm6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((k97) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    rr5.S(((k97) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((k97) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        gk7 messagesStorage = qh7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.j1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        qh7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ef(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public ef(qh7 qh7Var, HashMap hashMap, String str, TLObject tLObject, qm6 qm6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = qh7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = qm6Var;
        this.b = j;
        this.c = i;
    }

    public ef(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
