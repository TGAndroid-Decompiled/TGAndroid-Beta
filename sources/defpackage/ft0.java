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

    public ft0(hd hdVar, long j, k5 k5Var, jg7 jg7Var) {
        this.a = (byte) 2;
        this.d = hdVar;
        this.b = j;
        this.c = k5Var;
        this.e = jg7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gl.d3(new lb7((kt0) obj3, (hd) obj2, tLObject, this.b, (gfc) obj));
                return;
            case 1:
                gl.d3(new pm1((e) obj3, tLObject, (id7) obj2, tL_error, (uw3) obj, this.b, (byte) 2));
                return;
            case 2:
                gl.d3(new lb7((hd) obj2, tLObject, this.b, (k5) obj3, (jg7) obj, (byte) 8));
                return;
            case 3:
                gl.d3(new lb7((ce7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                ce7 ce7Var = (ce7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ce7Var.g0(j, iArr[0], inputPeer);
                    }
                    ce7Var.W3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    rg7 messagesStorage = ce7Var.getMessagesStorage();
                    messagesStorage.a.c(new tf7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                gl.d3(new pm1((kxa) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                gl.d3(new lb7((wza) obj3, tLObject, (y57) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                h1c h1cVar = (h1c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                h1cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            h1cVar.a(j2, arrayList, true);
                            gl.d3(new ef2(h1cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        gl.d3(new mp2((Object) h1cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ft0(ce7 ce7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ce7Var;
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
