package defpackage;

import android.app.Activity;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class h78 extends yv1 {
    public final nbf je;
    public final q78 ke;

    public h78(q78 q78Var, nbf nbfVar) {
        super(null);
        this.ke = q78Var;
        this.je = nbfVar;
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
                Utilities.e.b(new lv7(messageMedia, tLObject3, (byte) 19));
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
    public final ule getResourceProvider() {
        return this.ke.m1;
    }

    @Override
    public final k2d i() {
        return t9f.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
