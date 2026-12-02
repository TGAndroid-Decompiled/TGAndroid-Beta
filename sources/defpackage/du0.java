package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class du0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public du0(pd pdVar, long j, k5 k5Var, gj7 gj7Var) {
        this.a = (byte) 2;
        this.d = pdVar;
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
                ol.d3(new he7((iu0) obj3, (pd) obj2, tLObject, this.b, (qic) obj));
                return;
            case 1:
                ol.d3(new on1((e) obj3, tLObject, (fg7) obj2, tL_error, (xx3) obj, this.b, (byte) 2));
                return;
            case 2:
                ol.d3(new he7((pd) obj2, tLObject, this.b, (k5) obj3, (gj7) obj, (byte) 8));
                return;
            case 3:
                ol.d3(new he7((zg7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                zg7 zg7Var = (zg7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        zg7Var.g0(j, iArr[0], inputPeer);
                    }
                    zg7Var.V3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    pj7 messagesStorage = zg7Var.getMessagesStorage();
                    messagesStorage.a.c(new ri7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                ol.d3(new on1((q0b) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                ol.d3(new he7((c3b) obj3, tLObject, (t87) obj2, this.b, (Runnable) obj, (byte) 17));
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
                            ol.d3(new lg2(q4cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        ol.d3(new tq2((Object) q4cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public du0(zg7 zg7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = zg7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public du0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public du0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
