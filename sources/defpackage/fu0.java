package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class fu0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fu0(ie ieVar, long j, k5 k5Var, fh7 fh7Var) {
        this.a = (byte) 2;
        this.d = ieVar;
        this.b = j;
        this.c = k5Var;
        this.e = fh7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hm.c3(new ic7((ku0) obj3, (ie) obj2, tLObject, this.b, (rfc) obj));
                return;
            case 1:
                hm.c3(new nn1((e) obj3, tLObject, (ee7) obj2, tL_error, (zw3) obj, this.b, (byte) 2));
                return;
            case 2:
                hm.c3(new ic7((ie) obj2, tLObject, this.b, (k5) obj3, (fh7) obj, (byte) 8));
                return;
            case 3:
                hm.c3(new ic7((ye7) obj3, tLObject, this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, (byte) 11));
                return;
            case 4:
                ye7 ye7Var = (ye7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ye7Var.g0(j, iArr[0], inputPeer);
                    }
                    ye7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    nh7 messagesStorage = ye7Var.getMessagesStorage();
                    messagesStorage.a.c(new pg7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                hm.c3(new nn1((sxa) obj3, tLObject, (String) obj2, (TL_stars.InputSavedStarGift) obj, tL_error, this.b, (byte) 3));
                return;
            case 6:
                hm.c3(new ic7((e0b) obj3, tLObject, (s67) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                s1c s1cVar = (s1c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                s1cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            s1cVar.a(j2, arrayList, true);
                            hm.c3(new bg2(s1cVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        hm.c3(new jq2((Object) s1cVar, j2, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public fu0(ye7 ye7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ye7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public fu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public fu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
