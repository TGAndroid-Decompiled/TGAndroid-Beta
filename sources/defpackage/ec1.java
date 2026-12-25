package defpackage;

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.ActionBar.e;
public final class ec1 extends ap5 {
    public final e A0;
    public final int z0;

    public ec1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            TLRPC.User b2 = cq7.w1(i).b2((Long) hashSet.iterator().next());
            TLRPC.UserFull c2 = cq7.w1(i).c2(b2.id);
            if (c2 == null) {
                TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                tLMethod_users_getFullUser.id = cq7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_users_getFullUser, new no7(this, i, b2, (byte) 2));
                return;
            }
            t6d.m(b2, false, c2.video_calls_available, getParentActivity(), c2, k5.a(i));
        } else {
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_createConferenceCall, new no7(i, hashSet, this.A0, (byte) 3));
        }
        finishFragment();
    }
}
