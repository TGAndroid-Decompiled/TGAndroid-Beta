package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class kf implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public kf(int i, long j, ewb ewbVar, xkc xkcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = ewbVar;
        this.h = xkcVar;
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
                ewb ewbVar = (ewb) obj2;
                xkc xkcVar = (xkc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = o5b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new i7b(activity, ewbVar, j3, 13, fi3.r(i, longValue), new sg(xkcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                xkcVar.a(hashMap);
                return;
            case 1:
                final la5 la5Var = (la5) obj5;
                final ha5 ha5Var = (ha5) obj3;
                final og2 og2Var = (og2) obj2;
                String str = (String) obj;
                g85 g85Var = (g85) obj4;
                la5Var.h = false;
                if (ha5Var == null) {
                    og2Var.a(null, str);
                    return;
                }
                String str2 = ha5Var.e;
                if (la5Var.A(ha5Var) && !la5Var.i(ha5Var)) {
                    la5Var.g = ha5Var;
                    if ("sendTransaction".equals(str2) && ha5Var.f != null && li7.s1(la5Var.a).a4.contains(la5.k(j, i).concat(".transfer"))) {
                        ha5Var.m = true;
                        la5Var.B(ha5Var, g85Var, new xkc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                og2 og2Var2 = og2Var;
                                ha5 ha5Var2 = ha5Var;
                                la5 la5Var2 = la5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        la5Var2.getClass();
                                        ha5Var2.m = false;
                                        la5Var2.u(ha5Var2);
                                        og2Var2.a(null, str3);
                                        return;
                                    default:
                                        la5Var2.u(ha5Var2);
                                        og2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (ha5Var.l < 0 && !"disconnect".equals(str2)) {
                        og2Var.a(ha5Var, null);
                        return;
                    } else {
                        g85Var.close();
                        la5Var.e(ha5Var, false, new xkc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                og2 og2Var2 = og2Var;
                                ha5 ha5Var2 = ha5Var;
                                la5 la5Var2 = la5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        la5Var2.getClass();
                                        ha5Var2.m = false;
                                        la5Var2.u(ha5Var2);
                                        og2Var2.a(null, str3);
                                        return;
                                    default:
                                        la5Var2.u(ha5Var2);
                                        og2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                og2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                ru7.f(i).k(141, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                li7 li7Var = (li7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                zh7 zh7Var = (zh7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        li7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = li7Var.r0(j, i, zh7Var);
                        return;
                    } else if (zh7Var != null) {
                        zh7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                li7 li7Var2 = (li7) obj5;
                TLObject tLObject = (TLObject) obj2;
                vn6 vn6Var = (vn6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        li7Var2.k4(webpagepreview.users, false);
                        li7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((ca7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((ca7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            vn6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((ca7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    us5.S(((ca7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((ca7) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        zk7 messagesStorage = li7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.j1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        li7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public kf(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public kf(li7 li7Var, HashMap hashMap, String str, TLObject tLObject, vn6 vn6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = li7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = vn6Var;
        this.b = j;
        this.c = i;
    }

    public kf(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
