package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
public final class bj6 extends vo5 {
    public bj6(ej6 ej6Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            kq7.w1(this.currentAccount).q4(updates.users, false);
            kq7.w1(this.currentAccount).j4(updates.chats, false);
            ArrayList A0 = kq7.A0(updates, fcc.class);
            int size = A0.size();
            TLRPC.GroupCall groupCall = null;
            while (i < size) {
                Object obj = A0.get(i);
                i++;
                groupCall = ((fcc) obj).call;
            }
            if (LaunchActivity.N1 != null && groupCall != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall.id = groupCall.id;
                tL_inputGroupCall.access_hash = groupCall.access_hash;
                lre.g(LaunchActivity.N1, this.currentAccount, tL_inputGroupCall, false, groupCall, hashSet);
            }
        } else if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            kq7.w1(this.currentAccount).q4(groupcall.users, false);
            kq7.w1(this.currentAccount).j4(groupcall.chats, false);
            if (LaunchActivity.N1 != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                TLRPC.GroupCall groupCall2 = groupcall.call;
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                lre.g(LaunchActivity.N1, this.currentAccount, tL_inputGroupCall2, false, groupCall2, hashSet);
            }
        } else if (tL_error != null) {
            ej6.d().g0(tL_error, false);
        }
    }

    @Override
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            TLRPC.User b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            TLRPC.UserFull c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(tLMethod, new l34(this, b2, (byte) 18));
                return;
            }
            lre.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new l34(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
