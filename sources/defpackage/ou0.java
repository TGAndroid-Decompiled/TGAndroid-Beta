package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ou0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ou0(de deVar, long j, k5 k5Var, tl7 tl7Var) {
        this.a = (byte) 2;
        this.d = deVar;
        this.b = j;
        this.c = k5Var;
        this.e = tl7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new wg7((tu0) obj3, (de) obj2, tLObject, this.b, (cnc) obj));
                return;
            case 1:
                bm.f3(new vn1((e) obj3, tLObject, (ti7) obj2, tL_error, (wy3) obj, this.b, (byte) 2));
                return;
            case 2:
                bm.f3(new wg7((de) obj2, tLObject, this.b, (k5) obj3, (tl7) obj, (byte) 8));
                return;
            case 3:
                bm.f3(new wg7((oj7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 10));
                return;
            case 4:
                oj7 oj7Var = (oj7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        oj7Var.g0(j, iArr[0], inputPeer);
                    }
                    oj7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    cm7 messagesStorage = oj7Var.getMessagesStorage();
                    messagesStorage.a.b(new el7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                bm.f3(new vn1((v4b) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                bm.f3(new wg7((g7b) obj3, tLObject, (db7) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                d9c d9cVar = (d9c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                d9cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            d9cVar.a(j2, arrayList, true);
                            bm.f3(new ch2(d9cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        bm.f3(new or2((Object) d9cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ou0(oj7 oj7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = oj7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public ou0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ou0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
