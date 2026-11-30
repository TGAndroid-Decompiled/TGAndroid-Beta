package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class qe implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qe(int i, long j, trb trbVar, ngc ngcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = trbVar;
        this.h = ngcVar;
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
                trb trbVar = (trb) obj2;
                ngc ngcVar = (ngc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = e1b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new x2b(activity, trbVar, j3, 13, ig3.r(i, longValue), new zf(ngcVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                ngcVar.a(hashMap);
                return;
            case 1:
                final a75 a75Var = (a75) obj5;
                final w65 w65Var = (w65) obj3;
                final af2 af2Var = (af2) obj2;
                String str = (String) obj;
                u45 u45Var = (u45) obj4;
                a75Var.h = false;
                if (w65Var == null) {
                    af2Var.a(null, str);
                    return;
                }
                String str2 = w65Var.e;
                if (a75Var.A(w65Var) && !a75Var.i(w65Var)) {
                    a75Var.g = w65Var;
                    if ("sendTransaction".equals(str2) && w65Var.f != null && ef7.s1(a75Var.a).Y3.contains(a75.k(j, i).concat(".transfer"))) {
                        w65Var.m = true;
                        a75Var.B(w65Var, u45Var, new ngc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                af2 af2Var2 = af2Var;
                                w65 w65Var2 = w65Var;
                                a75 a75Var2 = a75Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        a75Var2.getClass();
                                        w65Var2.m = false;
                                        a75Var2.u(w65Var2);
                                        af2Var2.a(null, str3);
                                        return;
                                    default:
                                        a75Var2.u(w65Var2);
                                        af2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (w65Var.l < 0 && !"disconnect".equals(str2)) {
                        af2Var.a(w65Var, null);
                        return;
                    } else {
                        u45Var.close();
                        a75Var.e(w65Var, false, new ngc() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                af2 af2Var2 = af2Var;
                                w65 w65Var2 = w65Var;
                                a75 a75Var2 = a75Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        a75Var2.getClass();
                                        w65Var2.m = false;
                                        a75Var2.u(w65Var2);
                                        af2Var2.a(null, str3);
                                        return;
                                    default:
                                        a75Var2.u(w65Var2);
                                        af2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                af2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                lq7.f(i).k(139, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                ef7 ef7Var = (ef7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                te7 te7Var = (te7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ef7Var.getMessagesController().a4(chat, true);
                        runnableArr[0] = ef7Var.r0(j, i, te7Var);
                        return;
                    } else if (te7Var != null) {
                        te7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ef7 ef7Var2 = (ef7) obj5;
                TLObject tLObject = (TLObject) obj2;
                ik6 ik6Var = (ik6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ef7Var2.j4(webpagepreview.users, false);
                        ef7Var2.c4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((a77) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((a77) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            ik6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((a77) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    lp5.R(((a77) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((a77) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        uh7 messagesStorage = ef7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ef7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public qe(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public qe(ef7 ef7Var, HashMap hashMap, String str, TLObject tLObject, ik6 ik6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ef7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = ik6Var;
        this.b = j;
        this.c = i;
    }

    public qe(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
