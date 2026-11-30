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

    public pe(int i, long j, kqb kqbVar, gfc gfcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = kqbVar;
        this.h = gfcVar;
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
                kqb kqbVar = (kqb) obj2;
                gfc gfcVar = (gfc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = wza.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new r1b(activity, kqbVar, j3, 13, fg3.r(i, longValue), new yf(gfcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                gfcVar.a(hashMap);
                return;
            case 1:
                final x55 x55Var = (x55) obj5;
                final t55 t55Var = (t55) obj3;
                final ze2 ze2Var = (ze2) obj2;
                String str = (String) obj;
                z35 z35Var = (z35) obj4;
                x55Var.h = false;
                if (t55Var == null) {
                    ze2Var.a(null, str);
                    return;
                }
                String str2 = t55Var.e;
                if (x55Var.A(t55Var) && !x55Var.i(t55Var)) {
                    x55Var.g = t55Var;
                    if ("sendTransaction".equals(str2) && t55Var.f != null && ce7.s1(x55Var.a).Y3.contains(x55.k(j, i).concat(".transfer"))) {
                        t55Var.m = true;
                        x55Var.B(t55Var, z35Var, new gfc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ze2 ze2Var2 = ze2Var;
                                t55 t55Var2 = t55Var;
                                x55 x55Var2 = x55Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        x55Var2.getClass();
                                        t55Var2.m = false;
                                        x55Var2.u(t55Var2);
                                        ze2Var2.a(null, str3);
                                        return;
                                    default:
                                        x55Var2.u(t55Var2);
                                        ze2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (t55Var.l < 0 && !"disconnect".equals(str2)) {
                        ze2Var.a(t55Var, null);
                        return;
                    } else {
                        z35Var.close();
                        x55Var.e(t55Var, false, new gfc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ze2 ze2Var2 = ze2Var;
                                t55 t55Var2 = t55Var;
                                x55 x55Var2 = x55Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        x55Var2.getClass();
                                        t55Var2.m = false;
                                        x55Var2.u(t55Var2);
                                        ze2Var2.a(null, str3);
                                        return;
                                    default:
                                        x55Var2.u(t55Var2);
                                        ze2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                ze2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                ep7.f(i).k(139, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                ce7 ce7Var = (ce7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                rd7 rd7Var = (rd7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ce7Var.getMessagesController().a4(chat, true);
                        runnableArr[0] = ce7Var.r0(j, i, rd7Var);
                        return;
                    } else if (rd7Var != null) {
                        rd7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ce7 ce7Var2 = (ce7) obj5;
                TLObject tLObject = (TLObject) obj2;
                ej6 ej6Var = (ej6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ce7Var2.j4(webpagepreview.users, false);
                        ce7Var2.c4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((y57) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((y57) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            ej6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((y57) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    ho5.R(((y57) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((y57) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        rg7 messagesStorage = ce7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ce7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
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

    public pe(ce7 ce7Var, HashMap hashMap, String str, TLObject tLObject, ej6 ej6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ce7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = ej6Var;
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
