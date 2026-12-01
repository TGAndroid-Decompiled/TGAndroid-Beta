package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class rt0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rt0(hd hdVar, long j, k5 k5Var, mi7 mi7Var) {
        this.a = (byte) 2;
        this.d = hdVar;
        this.b = j;
        this.c = k5Var;
        this.e = mi7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gl.d3(new od7((wt0) obj3, (hd) obj2, tLObject, this.b, (phc) obj));
                return;
            case 1:
                gl.d3(new bn1((e) obj3, tLObject, (lf7) obj2, tL_error, (zw3) obj, this.b, (byte) 2));
                return;
            case 2:
                gl.d3(new od7((hd) obj2, tLObject, this.b, (k5) obj3, (mi7) obj, (byte) 8));
                return;
            case 3:
                gl.d3(new od7((fg7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                fg7 fg7Var = (fg7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        fg7Var.g0(j, iArr[0], inputPeer);
                    }
                    fg7Var.W3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    ui7 messagesStorage = fg7Var.getMessagesStorage();
                    messagesStorage.a.c(new wh7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                gl.d3(new bn1((tza) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                gl.d3(new od7((f2b) obj3, tLObject, (z77) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                s3c s3cVar = (s3c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                s3cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            s3cVar.a(j2, arrayList, true);
                            gl.d3(new yf2(s3cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        gl.d3(new gq2((Object) s3cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public rt0(fg7 fg7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = fg7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public rt0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public rt0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
