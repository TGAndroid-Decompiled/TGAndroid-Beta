package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class pe implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pe(int i, long j, ysb ysbVar, shc shcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = ysbVar;
        this.h = shcVar;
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
                ysb ysbVar = (ysb) obj2;
                shc shcVar = (shc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = i2b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new b4b(activity, ysbVar, j3, 13, bh3.r(i, longValue), new yf(shcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                shcVar.a(hashMap);
                return;
            case 1:
                final y75 y75Var = (y75) obj5;
                final u75 u75Var = (u75) obj3;
                final tf2 tf2Var = (tf2) obj2;
                String str = (String) obj;
                s55 s55Var = (s55) obj4;
                y75Var.h = false;
                if (u75Var == null) {
                    tf2Var.a(null, str);
                    return;
                }
                String str2 = u75Var.e;
                if (y75Var.A(u75Var) && !y75Var.i(u75Var)) {
                    y75Var.g = u75Var;
                    if ("sendTransaction".equals(str2) && u75Var.f != null && fg7.s1(y75Var.a).Y3.contains(y75.k(j, i).concat(".transfer"))) {
                        u75Var.m = true;
                        y75Var.B(u75Var, s55Var, new shc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                tf2 tf2Var2 = tf2Var;
                                u75 u75Var2 = u75Var;
                                y75 y75Var2 = y75Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        y75Var2.getClass();
                                        u75Var2.m = false;
                                        y75Var2.u(u75Var2);
                                        tf2Var2.a(null, str3);
                                        return;
                                    default:
                                        y75Var2.u(u75Var2);
                                        tf2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (u75Var.l < 0 && !"disconnect".equals(str2)) {
                        tf2Var.a(u75Var, null);
                        return;
                    } else {
                        s55Var.close();
                        y75Var.e(u75Var, false, new shc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                tf2 tf2Var2 = tf2Var;
                                u75 u75Var2 = u75Var;
                                y75 y75Var2 = y75Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        y75Var2.getClass();
                                        u75Var2.m = false;
                                        y75Var2.u(u75Var2);
                                        tf2Var2.a(null, str3);
                                        return;
                                    default:
                                        y75Var2.u(u75Var2);
                                        tf2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                tf2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                nr7.f(i).k(139, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                fg7 fg7Var = (fg7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                uf7 uf7Var = (uf7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        fg7Var.getMessagesController().a4(chat, true);
                        runnableArr[0] = fg7Var.r0(j, i, uf7Var);
                        return;
                    } else if (uf7Var != null) {
                        uf7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                fg7 fg7Var2 = (fg7) obj5;
                TLObject tLObject = (TLObject) obj2;
                gl6 gl6Var = (gl6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        fg7Var2.j4(webpagepreview.users, false);
                        fg7Var2.c4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((a87) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((a87) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            gl6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((a87) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    iq5.R(((a87) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((a87) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        vi7 messagesStorage = fg7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        fg7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public pe(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public pe(fg7 fg7Var, HashMap hashMap, String str, TLObject tLObject, gl6 gl6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = fg7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = gl6Var;
        this.b = j;
        this.c = i;
    }

    public pe(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
