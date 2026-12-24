package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.LaunchActivity;
public final class gd6 extends pj5 {
    public gd6(jd6 jd6Var, Bundle bundle) {
        super(bundle);
    }

    public final void A0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            pk7.u1(this.currentAccount).m4(updates.users, false);
            pk7.u1(this.currentAccount).f4(updates.chats, false);
            ArrayList z0 = pk7.z0(updates, TL_update.TL_updateGroupCall.class);
            int size = z0.size();
            TLRPC.GroupCall groupCall = null;
            while (i < size) {
                Object obj = z0.get(i);
                i++;
                groupCall = ((TL_update.TL_updateGroupCall) obj).call;
            }
            if (LaunchActivity.L1 != null && groupCall != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall.id = groupCall.id;
                tL_inputGroupCall.access_hash = groupCall.access_hash;
                syc.g(LaunchActivity.L1, this.currentAccount, tL_inputGroupCall, false, groupCall, hashSet);
            }
        } else if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            pk7.u1(this.currentAccount).m4(groupcall.users, false);
            pk7.u1(this.currentAccount).f4(groupcall.chats, false);
            if (LaunchActivity.L1 != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                TLRPC.GroupCall groupCall2 = groupcall.call;
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                syc.g(LaunchActivity.L1, this.currentAccount, tL_inputGroupCall2, false, groupCall2, hashSet);
            }
        } else if (tL_error != null) {
            jd6.d().g0(tL_error, false);
        }
    }

    @Override
    public final void s0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            TLRPC.User Z1 = getMessagesController().Z1((Long) hashSet.iterator().next());
            TLRPC.UserFull a2 = getMessagesController().a2(Z1.id);
            if (a2 == null) {
                TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                tLMethod_users_getFullUser.id = getMessagesController().q1(Z1.id);
                getConnectionsManager().sendRequest(tLMethod_users_getFullUser, new oz3(this, Z1, (byte) 18));
                return;
            }
            syc.m(Z1, false, a2.video_calls_available, getParentActivity(), a2, getAccountInstance());
        } else {
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_phone_createConferenceCall, new oz3(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
