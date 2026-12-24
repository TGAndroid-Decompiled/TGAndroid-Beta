package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.e;
public abstract class pr2 {
    public static SpannableStringBuilder a(fc7 fc7Var, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.Message message = fc7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        if (qi3.n(message.peer_id) == qi3.n(message.from_id)) {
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
                    i6 = 2131751824;
                } else if (z) {
                    i6 = 2131751818;
                } else {
                    i6 = 2131751812;
                }
                return bm.W2(wi6.M0(i6, null));
            }
            if (z2) {
                i5 = 2131751826;
            } else if (z) {
                i5 = 2131751820;
            } else {
                i5 = 2131751814;
            }
            return bm.W2(wi6.a0(null, null, i5, str));
        } else if (fc7Var.X3()) {
            if (z4) {
                if (z2) {
                    i4 = 2131751822;
                } else if (z) {
                    i4 = 2131751816;
                } else {
                    i4 = 2131751810;
                }
                return bm.W2(wi6.M0(i4, null));
            }
            if (z2) {
                i3 = 2131751823;
            } else if (z) {
                i3 = 2131751817;
            } else {
                i3 = 2131751811;
            }
            return bm.W2(wi6.a0(null, null, i3, str));
        } else if (z4) {
            if (z2) {
                i2 = 2131751825;
            } else if (z) {
                i2 = 2131751819;
            } else {
                i2 = 2131751813;
            }
            return bm.W2(wi6.a0(null, null, i2, str2));
        } else {
            if (z2) {
                i = 2131751827;
            } else if (z) {
                i = 2131751821;
            } else {
                i = 2131751815;
            }
            return bm.W2(wi6.a0(null, null, i, str2, str));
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
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            if (Z1 == null) {
                return 0;
            }
            j2 = Z1.linked_community_id;
            user = Z1;
            M0 = null;
        } else {
            M0 = pk7.u1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = pk7.u1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (qi3.n(communityPeer2.peer) == j) {
                    if (user != null) {
                        dialog = pk7.u1(i).S0(user.id);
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
            if (!bf2.j0(chat)) {
                if (!bf2.t0(chat) && !communityPeer.can_view_history) {
                    if (q7e.a(communityPeer.flags, 1) && !communityPeer.visible) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pr2.d(int, long, org.telegram.ui.ActionBar.e):void");
    }

    public static void e(de[] deVarArr, e eVar, int i, TLRPC.Chat chat) {
        if (deVarArr[0] != null) {
            return;
        }
        pk7 u1 = pk7.u1(i);
        f fVar = new f(deVarArr, eVar, i, chat, (byte) 5);
        TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
        tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = u1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new tc((byte) 0), new xg2(u1, fVar, (byte) 27));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        de deVar = new de(3, null, eVar.getContext());
        deVarArr[0] = deVar;
        deVar.r(500L);
        deVarArr[0].setOnCancelListener(new hr2(i, sendRequestTyped, deVarArr, (byte) 0));
    }

    public static void f(j41 j41Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        int i4;
        if (i == 2) {
            i2 = 2131624292;
            i3 = 24;
        } else {
            i2 = 2131623990;
            i3 = 36;
        }
        if (i == 0) {
            M0 = wi6.M0(2131751899, null);
        } else if (i == 1) {
            if (z) {
                i4 = 2131751898;
            } else {
                i4 = 2131751897;
            }
            M0 = wi6.M0(i4, null);
        } else {
            M0 = wi6.M0(2131751896, null);
        }
        j41Var.G(i2, i3, M0).j();
    }
}
