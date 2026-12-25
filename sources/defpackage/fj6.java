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
public final class fj6 extends ap5 {
    public fj6(ij6 ij6Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            cq7.w1(this.currentAccount).p4(updates.users, false);
            cq7.w1(this.currentAccount).i4(updates.chats, false);
            ArrayList A0 = cq7.A0(updates, TL_update.TL_updateGroupCall.class);
            int size = A0.size();
            TLRPC.GroupCall groupCall = null;
            while (i < size) {
                Object obj = A0.get(i);
                i++;
                groupCall = ((TL_update.TL_updateGroupCall) obj).call;
            }
            if (LaunchActivity.N1 != null && groupCall != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall.id = groupCall.id;
                tL_inputGroupCall.access_hash = groupCall.access_hash;
                t6d.g(LaunchActivity.N1, this.currentAccount, tL_inputGroupCall, false, groupCall, hashSet);
            }
        } else if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            cq7.w1(this.currentAccount).p4(groupcall.users, false);
            cq7.w1(this.currentAccount).i4(groupcall.chats, false);
            if (LaunchActivity.N1 != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                TLRPC.GroupCall groupCall2 = groupcall.call;
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                t6d.g(LaunchActivity.N1, this.currentAccount, tL_inputGroupCall2, false, groupCall2, hashSet);
            }
        } else if (tL_error != null) {
            ij6.d().g0(tL_error, false);
        }
    }

    @Override
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            TLRPC.User b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            TLRPC.UserFull c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                tLMethod_users_getFullUser.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(tLMethod_users_getFullUser, new o34(this, b2, (byte) 18));
                return;
            }
            t6d.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_phone_createConferenceCall, new o34(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
