package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.e;
public abstract class fr2 {
    public static SpannableStringBuilder a(ca7 ca7Var, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.Message message = ca7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        if (fi3.n(message.peer_id) == fi3.n(message.from_id)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (tL_messageActionChangeCommunity.community_id == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3) {
            if (z4) {
                if (z2) {
                    i6 = 2131751827;
                } else if (z) {
                    i6 = 2131751821;
                } else {
                    i6 = 2131751815;
                }
                return am.V2(jh6.M0(i6, null));
            }
            if (z2) {
                i5 = 2131751829;
            } else if (z) {
                i5 = 2131751823;
            } else {
                i5 = 2131751817;
            }
            return am.V2(jh6.a0(null, null, i5, str));
        } else if (ca7Var.O3()) {
            if (z4) {
                if (z2) {
                    i4 = 2131751825;
                } else if (z) {
                    i4 = 2131751819;
                } else {
                    i4 = 2131751813;
                }
                return am.V2(jh6.M0(i4, null));
            }
            if (z2) {
                i3 = 2131751826;
            } else if (z) {
                i3 = 2131751820;
            } else {
                i3 = 2131751814;
            }
            return am.V2(jh6.a0(null, null, i3, str));
        } else if (z4) {
            if (z2) {
                i2 = 2131751828;
            } else if (z) {
                i2 = 2131751822;
            } else {
                i2 = 2131751816;
            }
            return am.V2(jh6.a0(null, null, i2, str2));
        } else {
            if (z2) {
                i = 2131751830;
            } else if (z) {
                i = 2131751824;
            } else {
                i = 2131751818;
            }
            return am.V2(jh6.a0(null, null, i, str2, str));
        }
    }

    public static int b(int i, long j) {
        TLRPC.Chat M0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull N0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.Dialog dialog = null;
        if (j > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            if (X1 == null) {
                return 0;
            }
            j2 = X1.linked_community_id;
            user = X1;
            M0 = null;
        } else {
            M0 = li7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = li7.s1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (fi3.n(communityPeer2.peer) == j) {
                    if (user != null) {
                        dialog = li7.s1(i).S0(user.id);
                    }
                    return c(M0, dialog, user, communityPeer2);
                }
            }
        }
        return 0;
    }

    public static int c(TLRPC.Chat chat, TLRPC.Dialog dialog, TLRPC.User user, TL_communities.CommunityPeer communityPeer) {
        if (user != null) {
            if (dialog == null) {
                return 2;
            }
        } else if (chat != null) {
            if (!ve2.j0(chat)) {
                if (!ve2.t0(chat) && !communityPeer.can_view_history) {
                    if (h2e.a(communityPeer.flags, 1) && !communityPeer.visible) {
                        return 4;
                    }
                    return 3;
                }
                return 2;
            }
        } else {
            return 0;
        }
        return 1;
    }

    public static void d(int r8, long r9, org.telegram.ui.ActionBar.e r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr2.d(int, long, org.telegram.ui.ActionBar.e):void");
    }

    public static void e(ce[] ceVarArr, e eVar, int i, TLRPC.Chat chat) {
        if (ceVarArr[0] != null) {
            return;
        }
        li7 s1 = li7.s1(i);
        f fVar = new f(ceVarArr, eVar, i, chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new sc((byte) 0), new og2(s1, fVar, (byte) 28));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ce ceVar = new ce(3, null, eVar.getContext());
        ceVarArr[0] = ceVar;
        ceVar.r(500L);
        ceVarArr[0].setOnCancelListener(new xq2(i, sendRequestTyped, ceVarArr, (byte) 0));
    }

    public static void f(m41 m41Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        int i4;
        if (i == 2) {
            i2 = 2131624291;
            i3 = 24;
        } else {
            i2 = 2131623990;
            i3 = 36;
        }
        if (i == 0) {
            M0 = jh6.M0(2131751902, null);
        } else if (i == 1) {
            if (z) {
                i4 = 2131751901;
            } else {
                i4 = 2131751900;
            }
            M0 = jh6.M0(i4, null);
        } else {
            M0 = jh6.M0(2131751899, null);
        }
        m41Var.G(i2, i3, M0).j();
    }
}
