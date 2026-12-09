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

    public ou0(de deVar, long j, k5 k5Var, dl7 dl7Var) {
        this.a = (byte) 2;
        this.d = deVar;
        this.b = j;
        this.c = k5Var;
        this.e = dl7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new gg7((tu0) obj3, (de) obj2, tLObject, this.b, (glc) obj));
                return;
            case 1:
                bm.f3(new zn1((e) obj3, tLObject, (di7) obj2, tL_error, (ok4) obj, this.b, (byte) 2));
                return;
            case 2:
                bm.f3(new gg7((de) obj2, tLObject, this.b, (k5) obj3, (dl7) obj, (byte) 8));
                return;
            case 3:
                bm.f3(new gg7((xi7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 10));
                return;
            case 4:
                xi7 xi7Var = (xi7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        xi7Var.g0(j, iArr[0], inputPeer);
                    }
                    xi7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    ml7 messagesStorage = xi7Var.getMessagesStorage();
                    messagesStorage.a.b(new nk7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                bm.f3(new zn1((h3b) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                bm.f3(new gg7((s5b) obj3, tLObject, (pa7) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                f7c f7cVar = (f7c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                f7cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            f7cVar.a(j2, arrayList, true);
                            bm.f3(new ug2(f7cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        bm.f3(new dr2((Object) f7cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ou0(xi7 xi7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = xi7Var;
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
