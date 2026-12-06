package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ju0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ju0(wd wdVar, long j, k5 k5Var, xj7 xj7Var) {
        this.a = (byte) 2;
        this.d = wdVar;
        this.b = j;
        this.c = k5Var;
        this.e = xj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ul.e3(new af7((ou0) obj3, (wd) obj2, tLObject, this.b, (mkc) obj));
                return;
            case 1:
                ul.e3(new un1((e) obj3, tLObject, (wg7) obj2, tL_error, (dy3) obj, this.b, (byte) 2));
                return;
            case 2:
                ul.e3(new af7((wd) obj2, tLObject, this.b, (k5) obj3, (xj7) obj, (byte) 8));
                return;
            case 3:
                ul.e3(new af7((qh7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 10));
                return;
            case 4:
                qh7 qh7Var = (qh7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        qh7Var.g0(j, iArr[0], inputPeer);
                    }
                    qh7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    gk7 messagesStorage = qh7Var.getMessagesStorage();
                    messagesStorage.a.b(new hj7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                ul.e3(new un1((m2b) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                ul.e3(new af7((x4b) obj3, tLObject, (k97) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                l6c l6cVar = (l6c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                l6cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            l6cVar.a(j2, arrayList, true);
                            ul.e3(new qg2(l6cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        ul.e3(new yq2((Object) l6cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ju0(qh7 qh7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = qh7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public ju0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ju0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
