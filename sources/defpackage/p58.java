package defpackage;

import android.app.Activity;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class p58 extends yv1 {
    public final w7f je;
    public final y58 ke;

    public p58(y58 y58Var, w7f w7fVar) {
        super(null);
        this.ke = y58Var;
        this.je = w7fVar;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        Object obj;
        Object obj2;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            ?? tLObject = new TLObject();
            tLObject.geo = messageMedia.geo;
            obj2 = tLObject;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) messageMedia;
            long j2 = tL_messageMediaVenue.query_id;
            if (j2 != -1 && j2 != -2) {
                ?? tLObject2 = new TLObject();
                tLObject2.query_id = tL_messageMediaVenue.query_id;
                tLObject2.result_id = tL_messageMediaVenue.result_id;
                obj = tLObject2;
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.geo = messageMedia.geo;
                TL_stories.TL_geoPointAddress tL_geoPointAddress = tL_messageMediaVenue.geoAddress;
                tLObject3.address = tL_geoPointAddress;
                if (tL_geoPointAddress != null) {
                    tLObject3.flags |= 1;
                }
                Utilities.e.b(new wu7(messageMedia, tLObject3, (byte) 14));
                obj = tLObject3;
            }
            obj2 = obj;
        } else {
            return;
        }
        this.je.a(messageMedia, obj2);
    }

    @Override
    public final boolean g8() {
        return false;
    }

    @Override
    public final Activity getParentActivity() {
        return nm.X(this.ke.getContext());
    }

    @Override
    public final wie getResourceProvider() {
        return this.ke.m1;
    }

    @Override
    public final qzc i() {
        return b6f.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
