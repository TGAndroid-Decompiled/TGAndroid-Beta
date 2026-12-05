package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class eu0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eu0(qd qdVar, long j, k5 k5Var, rj7 rj7Var) {
        this.a = (byte) 2;
        this.d = qdVar;
        this.b = j;
        this.c = k5Var;
        this.e = rj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pl.e3(new me7((ju0) obj3, (qd) obj2, tLObject, this.b, (fkc) obj));
                return;
            case 1:
                pl.e3(new on1((e) obj3, tLObject, (qg7) obj2, tL_error, (zx3) obj, this.b, (byte) 2));
                return;
            case 2:
                pl.e3(new me7((qd) obj2, tLObject, this.b, (k5) obj3, (rj7) obj, (byte) 8));
                return;
            case 3:
                pl.e3(new me7((kh7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                kh7 kh7Var = (kh7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        kh7Var.g0(j, iArr[0], inputPeer);
                    }
                    kh7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    ak7 messagesStorage = kh7Var.getMessagesStorage();
                    messagesStorage.a.b(new bj7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                pl.e3(new on1((d2b) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                pl.e3(new me7((o4b) obj3, tLObject, (e97) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                e6c e6cVar = (e6c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                e6cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            e6cVar.a(j2, arrayList, true);
                            pl.e3(new lg2(e6cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        pl.e3(new uq2((Object) e6cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public eu0(kh7 kh7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = kh7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public eu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public eu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
