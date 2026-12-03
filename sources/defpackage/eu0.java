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

    public eu0(qd qdVar, long j, k5 k5Var, gj7 gj7Var) {
        this.a = (byte) 2;
        this.d = qdVar;
        this.b = j;
        this.c = k5Var;
        this.e = gj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pl.e3(new ce7((ju0) obj3, (qd) obj2, tLObject, this.b, (qic) obj));
                return;
            case 1:
                pl.e3(new pn1((e) obj3, tLObject, (gg7) obj2, tL_error, (yx3) obj, this.b, (byte) 2));
                return;
            case 2:
                pl.e3(new ce7((qd) obj2, tLObject, this.b, (k5) obj3, (gj7) obj, (byte) 8));
                return;
            case 3:
                pl.e3(new ce7((ah7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                ah7 ah7Var = (ah7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ah7Var.g0(j, iArr[0], inputPeer);
                    }
                    ah7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    pj7 messagesStorage = ah7Var.getMessagesStorage();
                    messagesStorage.a.b(new ri7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                pl.e3(new pn1((q0b) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                pl.e3(new ce7((c3b) obj3, tLObject, (u87) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                q4c q4cVar = (q4c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                q4cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            q4cVar.a(j2, arrayList, true);
                            pl.e3(new mg2(q4cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        pl.e3(new uq2((Object) q4cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public eu0(ah7 ah7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ah7Var;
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
