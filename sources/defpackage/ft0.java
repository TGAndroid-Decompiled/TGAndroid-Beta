package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ft0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ft0(id idVar, long j, k5 k5Var, mh7 mh7Var) {
        this.a = (byte) 2;
        this.d = idVar;
        this.b = j;
        this.c = k5Var;
        this.e = mh7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hl.d3(new nc7((kt0) obj3, (id) obj2, tLObject, this.b, (ngc) obj));
                return;
            case 1:
                hl.d3(new pm1((e) obj3, tLObject, (ke7) obj2, tL_error, (xw3) obj, this.b, (byte) 2));
                return;
            case 2:
                hl.d3(new nc7((id) obj2, tLObject, this.b, (k5) obj3, (mh7) obj, (byte) 8));
                return;
            case 3:
                hl.d3(new nc7((ef7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                ef7 ef7Var = (ef7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ef7Var.g0(j, iArr[0], inputPeer);
                    }
                    ef7Var.W3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    uh7 messagesStorage = ef7Var.getMessagesStorage();
                    messagesStorage.a.c(new wg7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                hl.d3(new pm1((sya) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                hl.d3(new nc7((e1b) obj3, tLObject, (a77) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                p2c p2cVar = (p2c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                p2cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            p2cVar.a(j2, arrayList, true);
                            hl.d3(new ff2(p2cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        hl.d3(new np2((Object) p2cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ft0(ef7 ef7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ef7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public ft0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ft0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
