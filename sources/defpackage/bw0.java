package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_getSavedReactionTags;
import org.telegram.ui.ActionBar.e;
public final class bw0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bw0(ef efVar, long j, k5 k5Var, vs7 vs7Var) {
        this.a = (byte) 2;
        this.d = efVar;
        this.b = j;
        this.c = k5Var;
        this.e = vs7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new sn7((gw0) this.c, (ef) this.d, tLObject, this.b, (kyc) this.e));
                return;
            case 1:
                cn.g3(new op1((e) this.c, tLObject, (vp7) this.d, tL_error, (dp4) this.e, this.b, (byte) 2));
                return;
            case 2:
                cn.g3(new sn7((ef) this.d, tLObject, this.b, (k5) this.c, (vs7) this.e, (byte) 8));
                return;
            case 3:
                by6 by6Var = (by6) this.c;
                long j = this.b;
                zx6 zx6Var = (zx6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (by6Var) {
                    if (tLObject instanceof Vector) {
                        by6Var.a(((Vector) tLObject).objects);
                    }
                    if (by6Var.p.containsKey(Long.valueOf(j))) {
                        by6.q.postRunnable(new yx6(by6Var, zx6Var, bArr, (byte) 0));
                    } else {
                        by6Var.k = false;
                        by6Var.d(zx6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                cn.g3(new sn7((pq7) this.c, tLObject, this.b, (TLRPC.messages_SavedReactionTags) this.d, (TLMethod_messages_getSavedReactionTags) this.e, (byte) 10));
                return;
            case 5:
                pq7 pq7Var = (pq7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.e;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    if (tL_messages_affectedHistory.offset > 0) {
                        pq7Var.g0(j2, iArr[0], inputPeer);
                    }
                    pq7Var.b4(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    et7 messagesStorage = pq7Var.getMessagesStorage();
                    messagesStorage.a.b(new hs7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                cn.g3(new op1((meb) this.c, tLObject, (String) this.d, (TL_stars.InputSavedStarGift) this.e, tL_error, this.b, (byte) 4));
                return;
            case 7:
                cn.g3(new sn7((ygb) this.c, tLObject, (fi7) this.d, this.b, (Runnable) this.e, (byte) 17));
                return;
            default:
                qjc qjcVar = (qjc) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                qjcVar.getClass();
                if (tL_error != null) {
                    if ("PINNED_TOO_MUCH".equals(tL_error.text)) {
                        if (eVar != null) {
                            qjcVar.a(j3, arrayList, true);
                            cn.g3(new jj2(qjcVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        cn.g3(new wt2((Object) qjcVar, j3, false, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public bw0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public bw0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public bw0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
