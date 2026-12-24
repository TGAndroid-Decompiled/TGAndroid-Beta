package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_getSavedReactionTags;
import org.telegram.ui.ActionBar.e;
public final class ku0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ku0(de deVar, long j, k5 k5Var, vm7 vm7Var) {
        this.a = (byte) 2;
        this.d = deVar;
        this.b = j;
        this.c = k5Var;
        this.e = vm7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.g3(new rh7((pu0) this.c, (de) this.d, tLObject, this.b, (cqc) this.e));
                return;
            case 1:
                bm.g3(new rn1((e) this.c, tLObject, (vj7) this.d, tL_error, (nz3) this.e, this.b, (byte) 2));
                return;
            case 2:
                bm.g3(new rh7((de) this.d, tLObject, this.b, (k5) this.c, (vm7) this.e, (byte) 8));
                return;
            case 3:
                zr6 zr6Var = (zr6) this.c;
                long j = this.b;
                xr6 xr6Var = (xr6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (zr6Var) {
                    if (tLObject instanceof Vector) {
                        zr6Var.a(((Vector) tLObject).objects);
                    }
                    if (zr6Var.p.containsKey(Long.valueOf(j))) {
                        zr6.q.postRunnable(new wr6(zr6Var, xr6Var, bArr, (byte) 0));
                    } else {
                        zr6Var.k = false;
                        zr6Var.d(xr6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                bm.g3(new rh7((pk7) this.c, tLObject, this.b, (TLRPC.messages_SavedReactionTags) this.d, (TLMethod_messages_getSavedReactionTags) this.e, (byte) 10));
                return;
            case 5:
                pk7 pk7Var = (pk7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.e;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    if (tL_messages_affectedHistory.offset > 0) {
                        pk7Var.g0(j2, iArr[0], inputPeer);
                    }
                    pk7Var.Z3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    en7 messagesStorage = pk7Var.getMessagesStorage();
                    messagesStorage.a.b(new gm7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                bm.g3(new rn1((o6b) this.c, tLObject, (String) this.d, (TL_stars.InputSavedStarGift) this.e, tL_error, this.b, (byte) 4));
                return;
            case 7:
                bm.g3(new rh7((a9b) this.c, tLObject, (fc7) this.d, this.b, (Runnable) this.e, (byte) 17));
                return;
            default:
                sbc sbcVar = (sbc) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                sbcVar.getClass();
                if (tL_error != null) {
                    if ("PINNED_TOO_MUCH".equals(tL_error.text)) {
                        if (eVar != null) {
                            sbcVar.a(j3, arrayList, true);
                            bm.g3(new ch2(sbcVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        bm.g3(new mr2((Object) sbcVar, j3, false, (byte) 4));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ku0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ku0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ku0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
