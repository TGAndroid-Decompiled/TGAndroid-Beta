package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.e;
public abstract class mq2 {
    public static SpannableStringBuilder a(s67 s67Var, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.Message message = s67Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        if (fh3.n(message.peer_id) == fh3.n(message.from_id)) {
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
                    i6 = 2131751801;
                } else if (z) {
                    i6 = 2131751795;
                } else {
                    i6 = 2131751789;
                }
                return hm.S2(nd6.M0(i6, null));
            }
            if (z2) {
                i5 = 2131751803;
            } else if (z) {
                i5 = 2131751797;
            } else {
                i5 = 2131751791;
            }
            return hm.S2(nd6.a0(null, null, i5, str));
        } else if (s67Var.N3()) {
            if (z4) {
                if (z2) {
                    i4 = 2131751799;
                } else if (z) {
                    i4 = 2131751793;
                } else {
                    i4 = 2131751787;
                }
                return hm.S2(nd6.M0(i4, null));
            }
            if (z2) {
                i3 = 2131751800;
            } else if (z) {
                i3 = 2131751794;
            } else {
                i3 = 2131751788;
            }
            return hm.S2(nd6.a0(null, null, i3, str));
        } else if (z4) {
            if (z2) {
                i2 = 2131751802;
            } else if (z) {
                i2 = 2131751796;
            } else {
                i2 = 2131751790;
            }
            return hm.S2(nd6.a0(null, null, i2, str2));
        } else {
            if (z2) {
                i = 2131751804;
            } else if (z) {
                i = 2131751798;
            } else {
                i = 2131751792;
            }
            return hm.S2(nd6.a0(null, null, i, str2, str));
        }
    }

    public static int b(int i, long j) {
        TLRPC.Chat N0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull O0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.Dialog dialog = null;
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            if (Y1 == null) {
                return 0;
            }
            j2 = Y1.linked_community_id;
            user = Y1;
            N0 = null;
        } else {
            N0 = ye7.t1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                return 0;
            }
            j2 = N0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (O0 = ye7.t1(i).O0(j2)) != null && (arrayList = O0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (fh3.n(communityPeer2.peer) == j) {
                    if (user != null) {
                        dialog = ye7.t1(i).T0(user.id);
                    }
                    return c(N0, dialog, user, communityPeer2);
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
            if (!de2.j0(chat)) {
                if (!de2.t0(chat) && !communityPeer.can_view_history) {
                    if (nwd.a(communityPeer.flags, 1) && !communityPeer.visible) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq2.d(int, long, org.telegram.ui.ActionBar.e):void");
    }

    public static void e(ie[] ieVarArr, e eVar, int i, TLRPC.Chat chat) {
        if (ieVarArr[0] != null) {
            return;
        }
        ye7 t1 = ye7.t1(i);
        f fVar = new f(ieVarArr, eVar, i, chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = t1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new lc((byte) 0), new yb7(t1, fVar, (byte) 0));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ie ieVar = new ie(3, null, eVar.getContext());
        ieVarArr[0] = ieVar;
        ieVar.q(500L);
        ieVarArr[0].setOnCancelListener(new eq2(i, sendRequestTyped, ieVarArr, (byte) 0));
    }

    public static void f(d41 d41Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        int i4;
        if (i == 2) {
            i2 = 2131624288;
            i3 = 24;
        } else {
            i2 = 2131623990;
            i3 = 36;
        }
        if (i == 0) {
            M0 = nd6.M0(2131751876, null);
        } else if (i == 1) {
            if (z) {
                i4 = 2131751875;
            } else {
                i4 = 2131751874;
            }
            M0 = nd6.M0(i4, null);
        } else {
            M0 = nd6.M0(2131751873, null);
        }
        d41Var.G(i2, i3, M0).j();
    }
}
