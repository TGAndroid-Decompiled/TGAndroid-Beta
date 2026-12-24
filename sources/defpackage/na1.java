package defpackage;

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.ActionBar.e;
public final class na1 extends pj5 {
    public final int w0;
    public final e x0;

    public na1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.w0 = i;
        this.x0 = eVar;
    }

    @Override
    public final void s0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.w0;
        if (size == 1) {
            TLRPC.User Z1 = pk7.u1(i).Z1((Long) hashSet.iterator().next());
            TLRPC.UserFull a2 = pk7.u1(i).a2(Z1.id);
            if (a2 == null) {
                TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                tLMethod_users_getFullUser.id = pk7.u1(i).q1(Z1.id);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_users_getFullUser, new aj7(this, i, Z1, (byte) 2));
                return;
            }
            syc.m(Z1, false, a2.video_calls_available, getParentActivity(), a2, k5.a(i));
        } else {
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_createConferenceCall, new aj7(i, hashSet, this.x0, (byte) 3));
        }
        finishFragment();
    }
}
