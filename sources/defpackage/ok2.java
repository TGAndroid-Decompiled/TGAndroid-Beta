package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_communities_toggleParticipantBanned;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class ok2 extends e implements r28 {
    public int A0;
    public boolean A1;
    public int B0;
    public boolean B1;
    public int C0;
    public long C1;
    public int D0;
    public long D1;
    public int E0;
    public boolean E1;
    public int F0;
    public nt4 F1;
    public int G0;
    public RadialProgressView G1;
    public TLRPC.TL_chatBannedRights H;
    public int H0;
    public int H1;
    public final ArrayList I;
    public int I0;
    public int I1;
    public final ArrayList J;
    public int J0;
    public final ArrayList K;
    public int K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public int M0;
    public final jv6 N;
    public int N0;
    public final jv6 O;
    public int O0;
    public final jv6 P;
    public int P0;
    public long Q;
    public int Q0;
    public final int R;
    public int R0;
    public final boolean S;
    public int S0;
    public boolean T;
    public int T0;
    public boolean U;
    public int U0;
    public int V;
    public int V0;
    public int W;
    public int W0;
    public int X;
    public int X0;
    public int Y;
    public int Y0;
    public int Z;
    public int Z0;
    public kk2 a;
    public int a0;
    public int a1;
    public plb b;
    public int b0;
    public int b1;
    public ew c;
    public int c0;
    public int c1;
    public bk2 d;
    public int d0;
    public int d1;
    public nk2 e;
    public int e0;
    public int e1;
    public c4b f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public UndoView h;
    public int h0;
    public final int h1;
    public int i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public int l0;
    public int l1;
    public int m0;
    public int m1;
    public TLRPC.Chat n;
    public int n0;
    public int n1;
    public int o0;
    public boolean o1;
    public int p0;
    public hk2 p1;
    public int q0;
    public final boolean q1;
    public TLRPC.ChatFull r;
    public int r0;
    public boolean r1;
    public final boolean s;
    public int s0;
    public int s1;
    public int t0;
    public int t1;
    public int u0;
    public boolean u1;
    public int v0;
    public int v1;
    public final boolean w;
    public int w0;
    public final boolean w1;
    public final boolean x;
    public int x0;
    public final boolean x1;
    public final String y;
    public int y0;
    public boolean y1;
    public boolean z0;
    public boolean z1;

    public ok2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new jv6();
        this.O = new jv6();
        this.P = new jv6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt("type");
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.Q));
        this.n = O0;
        boolean z = false;
        if (O0 != null && (tL_chatBannedRights = O0.default_banned_rights) != null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.H;
            tL_chatBannedRights2.view_messages = tL_chatBannedRights.view_messages;
            tL_chatBannedRights2.send_stickers = tL_chatBannedRights.send_stickers;
            boolean z2 = tL_chatBannedRights.send_media;
            tL_chatBannedRights2.send_media = z2;
            tL_chatBannedRights2.embed_links = tL_chatBannedRights.embed_links;
            tL_chatBannedRights2.send_messages = tL_chatBannedRights.send_messages;
            tL_chatBannedRights2.send_games = tL_chatBannedRights.send_games;
            tL_chatBannedRights2.send_inline = tL_chatBannedRights.send_inline;
            tL_chatBannedRights2.send_gifs = tL_chatBannedRights.send_gifs;
            tL_chatBannedRights2.pin_messages = tL_chatBannedRights.pin_messages;
            tL_chatBannedRights2.edit_rank = tL_chatBannedRights.edit_rank;
            tL_chatBannedRights2.send_reactions = tL_chatBannedRights.send_reactions;
            tL_chatBannedRights2.send_polls = tL_chatBannedRights.send_polls;
            tL_chatBannedRights2.invite_users = tL_chatBannedRights.invite_users;
            tL_chatBannedRights2.manage_topics = tL_chatBannedRights.manage_topics;
            tL_chatBannedRights2.change_info = tL_chatBannedRights.change_info;
            tL_chatBannedRights2.manage_linked_peers = tL_chatBannedRights.manage_linked_peers;
            boolean z3 = tL_chatBannedRights.send_photos;
            tL_chatBannedRights2.send_photos = z3;
            boolean z4 = tL_chatBannedRights.send_videos;
            tL_chatBannedRights2.send_videos = z4;
            boolean z5 = tL_chatBannedRights.send_roundvideos;
            tL_chatBannedRights2.send_roundvideos = z5;
            boolean z6 = tL_chatBannedRights.send_audios;
            tL_chatBannedRights2.send_audios = z6;
            boolean z7 = tL_chatBannedRights.send_voices;
            tL_chatBannedRights2.send_voices = z7;
            boolean z8 = tL_chatBannedRights.send_docs;
            tL_chatBannedRights2.send_docs = z8;
            tL_chatBannedRights2.send_plain = tL_chatBannedRights.send_plain;
            if (!z2 && z8 && z7 && z6 && z5 && z4 && z3) {
                tL_chatBannedRights2.send_photos = false;
                tL_chatBannedRights2.send_videos = false;
                tL_chatBannedRights2.send_roundvideos = false;
                tL_chatBannedRights2.send_audios = false;
                tL_chatBannedRights2.send_voices = false;
                tL_chatBannedRights2.send_docs = false;
            }
        }
        this.y = fh2.D(this.H);
        boolean Y = fh2.Y(this.n);
        this.w = Y;
        if (fh2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = fh2.c0(this.n);
        TLRPC.Chat chat = this.n;
        if (chat != null) {
            boolean z9 = chat.signatures;
            this.y1 = z9;
            this.w1 = z9;
            boolean z10 = chat.signature_profiles;
            this.z1 = z10;
            this.x1 = z10;
        }
    }

    public static int r0(TLObject tLObject) {
        if (!(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_channelParticipantSelf)) {
            if (!(tLObject instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject instanceof TLRPC.TL_channelParticipant)) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static int v0(int i) {
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 10;
        }
        if (i == 3) {
            return 30;
        }
        if (i == 4) {
            return 60;
        }
        if (i == 5) {
            return 300;
        }
        if (i == 6) {
            return 900;
        }
        if (i == 7) {
            return 3600;
        }
        return 0;
    }

    public static int w0(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        int i = !tL_chatBannedRights.send_photos ? 1 : 0;
        if (!tL_chatBannedRights.send_videos) {
            i++;
        }
        if (!tL_chatBannedRights.send_stickers) {
            i++;
        }
        if (!tL_chatBannedRights.send_audios) {
            i++;
        }
        if (!tL_chatBannedRights.send_docs) {
            i++;
        }
        if (!tL_chatBannedRights.send_voices) {
            i++;
        }
        if (!tL_chatBannedRights.send_roundvideos) {
            i++;
        }
        if (!tL_chatBannedRights.embed_links && !tL_chatBannedRights.send_plain) {
            i++;
        }
        if (!tL_chatBannedRights.send_polls) {
            i++;
        }
        if (!tL_chatBannedRights.send_reactions) {
            return i + 1;
        }
        return i;
    }

    public final void A0(int r34, android.view.View r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok2.A0(int, android.view.View):void");
    }

    public final void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = cq7.w1(this.currentAccount).O0(Long.valueOf(j));
            G0();
        }
    }

    public final void C0() {
        TLRPC.ChatFull chatFull;
        TLRPC.ChatParticipants chatParticipants;
        if (!this.T) {
            int i = 0;
            this.M = false;
            this.L = false;
            boolean z = this.w;
            int i2 = this.R;
            jv6 jv6Var = this.O;
            ArrayList arrayList = this.J;
            jv6 jv6Var2 = this.P;
            ArrayList arrayList2 = this.K;
            jv6 jv6Var3 = this.N;
            ArrayList arrayList3 = this.I;
            if (z && i2 == 2) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                jv6Var3.b();
                jv6Var2.b();
                jv6Var.b();
                HashMap hashMap = h03.r(this.currentAccount).k0;
                ArrayList arrayList4 = h03.r(this.currentAccount).l0;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ArrayList arrayList5 = (ArrayList) hashMap.get((String) obj);
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        arrayList3.add(getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)));
                    }
                }
                N0();
                kk2 kk2Var = this.a;
                if (kk2Var != null) {
                    kk2Var.f();
                }
            } else if (!fh2.T(this.n)) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                jv6Var3.b();
                jv6Var2.b();
                jv6Var.b();
                if (i2 == 1) {
                    TLRPC.ChatFull chatFull2 = this.r;
                    if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                        int size3 = chatParticipants.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            jv6Var3.k(chatParticipant.user_id, chatParticipant);
                            i++;
                        }
                    }
                } else if (i2 == 2 && (chatFull = this.r) != null && chatFull.participants != null) {
                    long j = getUserConfig().n;
                    int size4 = this.r.participants.participants.size();
                    while (i < size4) {
                        TLRPC.ChatParticipant chatParticipant2 = this.r.participants.participants.get(i);
                        int i5 = this.h1;
                        if (i5 == 0 || chatParticipant2.user_id != j) {
                            if (i5 == 1) {
                                if (getContactsController().x(chatParticipant2.user_id)) {
                                    arrayList2.add(chatParticipant2);
                                    jv6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!lvc.z(getMessagesController().b2(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    jv6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                jv6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(chatParticipant2.user_id));
                                if (b2 != null && b2.bot) {
                                    arrayList.add(chatParticipant2);
                                    jv6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    jv6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                kk2 kk2Var2 = this.a;
                if (kk2Var2 != null) {
                    kk2Var2.f();
                }
                N0();
                kk2 kk2Var3 = this.a;
                if (kk2Var3 != null) {
                    kk2Var3.f();
                }
            } else {
                this.T = true;
                plb plbVar = this.b;
                if (plbVar != null) {
                    plbVar.e(true, false);
                }
                kk2 kk2Var4 = this.a;
                if (kk2Var4 != null) {
                    kk2Var4.f();
                }
                ArrayList D0 = D0();
                ArrayList arrayList6 = new ArrayList();
                hr1 hr1Var = new hr1(this, D0, arrayList6, (byte) 20);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < D0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) D0.get(i6), new zw0(arrayList6, i6, atomicInteger, D0, hr1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList D0() {
        TLRPC.Chat chat;
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tLMethod_channels_getParticipants);
        tLMethod_channels_getParticipants.channel = getMessagesController().j1(this.Q);
        int i = this.R;
        if (i == 0) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsKicked();
        } else if (i == 1) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        } else if (i == 2) {
            TLRPC.ChatFull chatFull = this.r;
            if (chatFull != null && chatFull.participants_count <= 200 && (chat = this.n) != null && chat.megagroup) {
                tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            } else {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (!z) {
                        this.n1 = 2;
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                        this.M = true;
                        arrayList.addAll(D0());
                    } else {
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                    }
                } else if (!z) {
                    this.n1 = 3;
                    tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                    this.M = true;
                    arrayList.addAll(D0());
                } else if (!this.L) {
                    tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBots();
                    this.L = true;
                    arrayList.addAll(D0());
                } else {
                    tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                }
            }
        } else if (i == 3) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBanned();
        }
        tLMethod_channels_getParticipants.filter.q = "";
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 200;
        return arrayList;
    }

    public final void E0(TLRPC.User user) {
        int i;
        jv6 jv6Var;
        ArrayList arrayList;
        boolean z;
        UndoView undoView = this.h;
        long j = -this.Q;
        boolean z2 = this.s;
        if (z2) {
            i = 9;
        } else {
            i = 10;
        }
        undoView.m(j, user, i);
        this.n.creator = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            jv6Var = this.N;
            arrayList = this.I;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                jv6Var = this.P;
                arrayList = this.K;
            } else if (i2 == 1) {
                jv6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) jv6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                jv6Var.k(j2, tL_channelParticipantCreator);
                int indexOf = arrayList.indexOf(tLObject);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_channelParticipantCreator);
                }
                z3 = true;
                z = true;
            } else {
                z = false;
            }
            long e = getUserConfig().e();
            TLObject tLObject2 = (TLObject) jv6Var.f(e);
            if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_channelParticipantAdmin.peer = tL_peerUser2;
                tL_peerUser2.user_id = e;
                tL_channelParticipantAdmin.self = true;
                tL_channelParticipantAdmin.inviter_id = e;
                tL_channelParticipantAdmin.promoted_by = e;
                tL_channelParticipantAdmin.date = (int) (System.currentTimeMillis() / 1000);
                TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
                tL_channelParticipantAdmin.admin_rights = tL_chatAdminRights;
                tL_chatAdminRights.add_admins = true;
                tL_chatAdminRights.manage_ranks = true;
                tL_chatAdminRights.pin_messages = true;
                tL_chatAdminRights.manage_topics = true;
                tL_chatAdminRights.invite_users = true;
                tL_chatAdminRights.ban_users = true;
                tL_chatAdminRights.delete_messages = true;
                tL_chatAdminRights.edit_messages = true;
                tL_chatAdminRights.post_messages = true;
                tL_chatAdminRights.change_info = true;
                if (!z2) {
                    tL_chatAdminRights.manage_call = true;
                }
                jv6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject2);
                if (indexOf2 >= 0) {
                    arrayList.set(indexOf2, tL_channelParticipantAdmin);
                }
            } else {
                z4 = z;
            }
            if (z4) {
                Collections.sort(arrayList, new wa((byte) 27));
            }
            i2++;
        }
        if (!z3) {
            TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator2 = new TLRPC.TL_channelParticipantCreator();
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_channelParticipantCreator2.peer = tL_peerUser3;
            long j3 = user.id;
            tL_peerUser3.user_id = j3;
            jv6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            N0();
        }
        this.a.f();
        hk2 hk2Var = this.p1;
        if (hk2Var != null) {
            hk2Var.a(user);
        }
    }

    public final void F0(long j, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, int i, boolean z2) {
        boolean z3;
        long j2 = this.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.H;
        if (tLObject == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        bi2 bi2Var = new bi2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        bi2Var.b1 = new yj2(this, tLObject, j, z2);
        presentFragment(bi2Var, z2);
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok2.G0():void");
    }

    public final void H0(long j) {
        jv6 jv6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        ik2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                jv6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                jv6Var = this.O;
                arrayList = this.J;
            } else {
                jv6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) jv6Var.f(j);
            if (tLObject != null) {
                jv6Var.l(j);
                arrayList.remove(tLObject);
                if (this.R == 0 && (chatFull = this.r) != null) {
                    chatFull.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            L0(I0);
        }
        zn9 adapter = this.c.getAdapter();
        nk2 nk2Var = this.e;
        if (adapter == nk2Var) {
            wca wcaVar = nk2Var.h;
            Object f = wcaVar.f.f(j);
            if (f != null) {
                wcaVar.e.remove(f);
            }
            Object f2 = wcaVar.h.f(j);
            if (f2 != null) {
                wcaVar.g.remove(f2);
            }
            Object f3 = nk2Var.e.f(j);
            if (f3 != null) {
                nk2Var.d.remove(f3);
            }
            nk2Var.f();
        }
    }

    public final ik2 I0() {
        ik2 ik2Var = new ik2(this);
        ik2Var.a = this.g1;
        ik2Var.h = this.a1;
        ik2Var.i = this.b1;
        ik2Var.k.clear();
        ik2Var.k.addAll(this.J);
        ik2Var.g = this.Y0;
        ik2Var.f = this.X0;
        ik2Var.l.clear();
        ik2Var.l.addAll(this.K);
        ik2Var.d = this.H0;
        ik2Var.e = this.I0;
        ik2Var.j.clear();
        ik2Var.j.addAll(this.I);
        ik2Var.e(ik2Var.b);
        return ik2Var;
    }

    public final void J0(TLRPC.ChatFull chatFull) {
        boolean z;
        long j;
        this.r = chatFull;
        if (chatFull != null) {
            int s0 = s0();
            this.t1 = s0;
            this.s1 = s0;
            int i = this.r.boosts_unrestrict;
            boolean z2 = false;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            this.u1 = z;
            this.v1 = i;
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.Q));
            if (O0 == null) {
                j = 0;
            } else {
                j = O0.send_paid_messages_stars;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i2 > 0) {
                z2 = true;
            }
            this.B1 = z2;
            this.A1 = z2;
            if (i2 <= 0) {
                j = 10;
            }
            long k = Utilities.k(j, getMessagesController().r4.W1.f(), 1L);
            this.D1 = k;
            this.C1 = k;
        }
    }

    public final void K0(int i) {
        if (!this.isPaused && this.E1) {
            if (this.c.getAdapter() != this.a || !this.U) {
                nt4 nt4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof nt4) {
                        nt4Var = childAt;
                    }
                }
                if (nt4Var != null) {
                    this.c.removeView(nt4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new b72(this, nt4Var, i, (byte) 1));
            }
        }
    }

    public final void L0(ik2 ik2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        ik2Var.e(ik2Var.c);
        wd8.a(ik2Var, true).c(this.a);
        ew ewVar = this.c;
        if (ewVar != null && this.d != null && ewVar.getChildCount() > 0) {
            int i = 0;
            int i2 = -1;
            while (true) {
                if (i < this.c.getChildCount()) {
                    i2 = RecyclerView.U(this.c.getChildAt(i));
                    if (i2 != -1) {
                        view = this.c.getChildAt(i);
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                this.d.g1(i2, view.getTop() - this.c.getPaddingTop());
            }
        }
    }

    public final void M0(TLRPC.ChannelParticipant channelParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        jv6 jv6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                jv6Var = this.P;
            } else if (i == 1) {
                jv6Var = this.O;
            } else {
                jv6Var = this.N;
            }
            TLObject tLObject = (TLObject) jv6Var.f(qh7.F1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void N0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok2.N0():void");
    }

    public final void O0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = d7c.v0(null, d7c.s6, false);
                int v02 = d7c.v0(null, d7c.h6, false);
                if (v0 != this.H1 || v02 != this.I1) {
                    this.H1 = v0;
                    this.I1 = v02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            ew ewVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = ewVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ewVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ewVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.c.getChildAt(i2);
                            } else {
                                ew ewVar2 = this.c;
                                if (i == 1) {
                                    R = ewVar2.Z(i2);
                                } else if (i == 2) {
                                    R = ewVar2.S(i2);
                                } else {
                                    R = ewVar2.R(i2);
                                }
                            }
                            if (R instanceof ww6) {
                                ((ww6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.p6));
        hashSet.add(Integer.valueOf(d7c.o6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return o0(true);
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.r1 = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        int i2 = this.h1;
        int i3 = this.R;
        if (i3 == 3) {
            this.simpleActionBar.setTitle(uo6.M0(2131752262, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(uo6.M0(2131752389, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(uo6.M0(2131752454, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                v3b v3bVar = this.simpleActionBar;
                if (this.s) {
                    v3bVar.setTitle(uo6.M0(2131752214, null));
                } else {
                    v3bVar.setTitle(uo6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(uo6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(uo6.M0(2131752388, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(uo6.M0(2131752470, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 29));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && fh2.V(this.n) && fh2.N(this.n)) {
                this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
            }
        } else {
            this.e = new nk2(this, context);
            c4b a = this.simpleActionBar.F().a(0, 2131232517);
            a.N();
            a.H0 = new j40(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.U) {
                a.setVisibility(8);
            }
            c4b c4bVar = this.f;
            if (i3 == 3) {
                c4bVar.setSearchFieldHint(uo6.M0(2131752232, "ChannelSearchException"));
            } else {
                c4bVar.setSearchFieldHint(uo6.M0(2131745398, "Search"));
            }
            if (!fh2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        nt4 nt4Var = new nt4(context, null);
        this.F1 = nt4Var;
        nt4Var.setViewType(6);
        nt4 nt4Var2 = this.F1;
        nt4Var2.x = false;
        nt4Var2.setUseHeaderOffset(false);
        nt4 nt4Var3 = this.F1;
        int i4 = d7c.A8;
        int i5 = d7c.c6;
        nt4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.F1, eff.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, eff.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        plb plbVar = new plb(context, frameLayout2, 1, null);
        this.b = plbVar;
        plbVar.d.setText(uo6.M0(2131747736, null));
        this.b.e.setText(uo6.M0(2131745369, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        ew ewVar = new ew((byte) 13, context, this);
        this.c = ewVar;
        ewVar.z1();
        this.c.setSectionsDrawBackground(true);
        ew ewVar2 = this.c;
        bk2 bk2Var = new bk2(this, (byte) 0);
        this.d = bk2Var;
        ewVar2.setLayoutManager(bk2Var);
        ck2 ck2Var = new ck2(this);
        ck2Var.n(420L);
        ck2Var.o(k93.h);
        ck2Var.C = false;
        ck2Var.m = false;
        this.c.setItemAnimator(ck2Var);
        ew ewVar3 = this.c;
        ewVar3.a2 = true;
        ewVar3.b2 = false;
        kk2 kk2Var = new kk2(this, context);
        this.a = kk2Var;
        ewVar3.setAdapter(kk2Var);
        ew ewVar4 = this.c;
        if (!uo6.a0) {
            i = 2;
        }
        ewVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, eff.c(-1.0f, -1));
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.c.setOnItemClickListener(new rj2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new rj2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, (byte) 29));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        ew ewVar5 = this.c;
        ewVar5.a2 = false;
        ewVar5.b2 = false;
        if (this.q1) {
            this.f.G(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        boolean z2;
        long j;
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (chatFull.id == this.Q) {
                if (!booleanValue || !fh2.T(this.n)) {
                    boolean z3 = true;
                    if (this.r != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.r = chatFull;
                    if (!z) {
                        int s0 = s0();
                        this.t1 = s0;
                        this.s1 = s0;
                        int i3 = this.r.boosts_unrestrict;
                        if (i3 > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.u1 = z2;
                        this.v1 = i3;
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.Q));
                        if (O0 == null) {
                            j = 0;
                        } else {
                            j = O0.send_paid_messages_stars;
                        }
                        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i4 <= 0) {
                            z3 = false;
                        }
                        this.B1 = z3;
                        this.A1 = z3;
                        if (i4 <= 0) {
                            j = 10;
                        }
                        long k = Utilities.k(j, getMessagesController().r4.W1.f(), 1L);
                        this.D1 = k;
                        this.C1 = k;
                    }
                    cn.g3(new pj2(this, (byte) 0));
                }
            }
        } else if (i == v28.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && dx5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 2);
        arrayList.add(new h8c(this.c, 16, new Class[]{tr5.class, ww6.class, sw6.class, z3c.class, u5c.class, m5b.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.c, 0, new Class[]{z3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.O6));
        arrayList.add(new h8c(this.c, 0, new Class[]{z3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.P6));
        int i = d7c.s6;
        arrayList.add(new h8c(this.c, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, ie2Var, i));
        arrayList.add(new h8c(this.c, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        arrayList.add(new h8c(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
        arrayList.add(new h8c(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final boolean o0(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok2.o0(boolean):boolean");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return o0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, v28.V);
        getNotificationCenter().b(this, v28.A1);
        C0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.V);
        getNotificationCenter().n(this, v28.A1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        kk2 kk2Var = this.a;
        if (kk2Var != null) {
            kk2Var.f();
        }
        plb plbVar = this.b;
        if (plbVar != null) {
            plbVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (!z2 && this.q1) {
                this.f.getSearchField().requestFocus();
                cn.I3(this.f.getSearchField());
                this.f.setVisibility(8);
            }
        }
    }

    public final boolean p0(TLObject tLObject, boolean z, View view) {
        int i;
        long j;
        String str;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i2;
        final long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        long j3;
        String str2;
        int i3;
        final byte b;
        String str3;
        int i4;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        String str4;
        int i5;
        boolean z10;
        String str5;
        int i6;
        if (tLObject != null && (i = this.h1) == 0) {
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                j3 = qh7.F1(channelParticipant.peer);
                z2 = channelParticipant.can_edit;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = channelParticipant.banned_rights;
                tL_chatAdminRights = channelParticipant.admin_rights;
                i2 = channelParticipant.date;
                str2 = channelParticipant.rank;
                j = 0;
                tL_chatBannedRights = tL_chatBannedRights2;
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) tLObject;
                j3 = chatParticipant.user_id;
                i2 = chatParticipant.date;
                z2 = fh2.w(4, this.n);
                str2 = "";
                j = 0;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
            } else {
                j = 0;
                str = null;
                z2 = false;
                tL_chatAdminRights = null;
                i2 = 0;
                j2 = 0;
                tL_chatBannedRights = null;
                i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i3 == 0 && j2 != getUserConfig().e()) {
                    boolean z11 = this.s;
                    int i7 = this.R;
                    if (i7 == 2) {
                        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
                        if (fh2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z12 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                        if ((!z12 && !(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) || z2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z12 && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (fh2.w(2, this.n) && z5 && !z11 && fh2.T(this.n) && !this.n.gigagroup) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i == 0) {
                            z4 &= !lvc.z(b2);
                        }
                        if (!z4) {
                            z8 = z7;
                            if (!fh2.w(2, this.n) || !z5) {
                                z9 = false;
                                if (z && z9) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z13 = z4;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                                    boolean z14 = z8;
                                    boolean z15 = z6;
                                    hg hgVar = new hg(this, j2, i8, tLObject, tL_chatAdminRights2, tL_chatBannedRights3, str, z5);
                                    long j4 = j2;
                                    d76 K = d76.K(this, view);
                                    K.Z(this.c.c1(view, false));
                                    if (z15) {
                                        i5 = 2131751227;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745103;
                                    }
                                    K.l(2131232064, uo6.M0(i5, str4), new dd2(hgVar, (byte) 5), z13);
                                    K.l(2131232291, uo6.M0(2131752483, "ChangePermissions"), new br1(this, tLObject, b2, hgVar, (byte) 10), z14);
                                    if (fh2.w(2, this.n) && z5) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z11) {
                                        str5 = "ChannelRemoveUser";
                                        i6 = 2131752241;
                                    } else {
                                        str5 = "KickFromGroup";
                                        i6 = 2131748697;
                                    }
                                    K.m(2131232343, new gj2(this, b2, j4, (byte) 19), uo6.M0(i6, str5), z10, true);
                                    K.j0 = 190;
                                    K.c0();
                                    return true;
                                }
                                return z9;
                            }
                        } else {
                            z8 = z7;
                        }
                        z9 = true;
                        if (z) {
                        }
                        return z9;
                    }
                    String str6 = str;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
                    d76 K2 = d76.K(this, view);
                    if (i7 == 3 && fh2.w(2, this.n)) {
                        K2.b(2131232291, uo6.M0(2131752345, null), new dn7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232123, uo6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final ok2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                ok2 ok2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        ok2Var.q0(j5);
                                        return;
                                    case 1:
                                        ok2 ok2Var2 = this.b;
                                        ok2Var2.q0(j5);
                                        ok2Var2.getMessagesController().k(ok2Var2.Q, ok2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ok2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ok2Var.q0(j5);
                                        return;
                                    default:
                                        ok2 ok2Var3 = this.b;
                                        ok2Var3.getMessagesController().j5(ok2Var3.Q, ok2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ok2Var3.s, ok2Var3, false, false, null, null, null);
                                        ok2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && fh2.w(2, this.n)) {
                        if (fh2.w(3, this.n) && i3 > 0 && !fh2.Y(this.n)) {
                            if (z11) {
                                i4 = 2131752467;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752465;
                            }
                            K2.b(2131232114, uo6.M0(i4, str3), new Runnable(this) {
                                public final ok2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b3 = r4;
                                    ok2 ok2Var = this.b;
                                    long j5 = j2;
                                    switch (b3) {
                                        case 0:
                                            ok2Var.q0(j5);
                                            return;
                                        case 1:
                                            ok2 ok2Var2 = this.b;
                                            ok2Var2.q0(j5);
                                            ok2Var2.getMessagesController().k(ok2Var2.Q, ok2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ok2Var2, false, null, null);
                                            return;
                                        case 2:
                                            ok2Var.q0(j5);
                                            return;
                                        default:
                                            ok2 ok2Var3 = this.b;
                                            ok2Var3.getMessagesController().j5(ok2Var3.Q, ok2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ok2Var3.s, ok2Var3, false, false, null, null, null);
                                            ok2Var3.H0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        K2.b(2131232123, uo6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final ok2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                ok2 ok2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        ok2Var.q0(j5);
                                        return;
                                    case 1:
                                        ok2 ok2Var2 = this.b;
                                        ok2Var2.q0(j5);
                                        ok2Var2.getMessagesController().k(ok2Var2.Q, ok2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ok2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ok2Var.q0(j5);
                                        return;
                                    default:
                                        ok2 ok2Var3 = this.b;
                                        ok2Var3.getMessagesController().j5(ok2Var3.Q, ok2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ok2Var3.s, ok2Var3, false, false, null, null, null);
                                        ok2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 1 && fh2.w(4, this.n) && z2) {
                        if (!this.n.creator && (tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            b = 3;
                        } else {
                            b = 3;
                            K2.b(2131232064, uo6.M0(2131751227, "EditAdminRights"), new dn7(this, j2, tL_chatAdminRights3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232343, uo6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final ok2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = b;
                                ok2 ok2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        ok2Var.q0(j5);
                                        return;
                                    case 1:
                                        ok2 ok2Var2 = this.b;
                                        ok2Var2.q0(j5);
                                        ok2Var2.getMessagesController().k(ok2Var2.Q, ok2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ok2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ok2Var.q0(j5);
                                        return;
                                    default:
                                        ok2 ok2Var3 = this.b;
                                        ok2Var3.getMessagesController().j5(ok2Var3.Q, ok2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ok2Var3.s, ok2Var3, false, false, null, null, null);
                                        ok2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    }
                    K2.Z(this.c.c1(view, false));
                    K2.j0 = 190;
                    if (K2.A() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z && z3) {
                        K2.c0();
                        return true;
                    }
                    return z3;
                }
            }
            str = str2;
            j2 = j3;
            i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
            return i3 == 0 ? false : false;
        }
        return false;
    }

    public final void q0(long j) {
        if (this.w) {
            TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
            tLMethod_communities_toggleParticipantBanned.participant = getMessagesController().n1(j);
            tLMethod_communities_toggleParticipantBanned.community = getMessagesController().j1(this.Q);
            tLMethod_communities_toggleParticipantBanned.unban = true;
            getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleParticipantBanned, new oc((byte) 0), new nc2(this, (byte) 3));
            return;
        }
        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
        tLMethod_channels_editBanned.participant = getMessagesController().n1(j);
        tLMethod_channels_editBanned.channel = getMessagesController().j1(this.Q);
        tLMethod_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tLMethod_channels_editBanned, new ug(this, (byte) 14));
    }

    public final int s0() {
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull != null) {
            int i = chatFull.slowmode_seconds;
            if (i == 5) {
                return 1;
            }
            if (i == 10) {
                return 2;
            }
            if (i == 30) {
                return 3;
            }
            if (i == 60) {
                return 4;
            }
            if (i == 300) {
                return 5;
            }
            if (i == 900) {
                return 6;
            }
            if (i == 3600) {
                return 7;
            }
            return 0;
        }
        return 0;
    }

    public final int t0() {
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull == null) {
            return 0;
        }
        int i = chatFull.participants_count;
        TLRPC.ChatParticipants chatParticipants = chatFull.participants;
        if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
            return Math.max(i, arrayList.size());
        }
        return i;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean x0() {
        boolean z;
        if (this.u1 && z0()) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull != null) {
            int i = chatFull.boosts_unrestrict;
            int i2 = this.v1;
            if (i != i2 || (!z ? i2 != 0 : i2 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean y0(int i) {
        if (i != this.Y && i != this.Z && i != this.a0 && i != this.b0 && i != this.c0 && i != this.d0 && i != this.n0 && i != this.e0 && i != this.f0 && i != this.g0) {
            return false;
        }
        return true;
    }

    public final boolean z0() {
        TLRPC.Chat chat = this.n;
        if (chat.megagroup && !chat.gigagroup && fh2.y(13, chat)) {
            if (this.s1 <= 0) {
                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.H;
                if (tL_chatBannedRights.send_plain || tL_chatBannedRights.send_media || tL_chatBannedRights.send_photos || tL_chatBannedRights.send_videos || tL_chatBannedRights.send_stickers || tL_chatBannedRights.send_audios || tL_chatBannedRights.send_docs || tL_chatBannedRights.send_voices || tL_chatBannedRights.send_roundvideos || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_polls || tL_chatBannedRights.send_reactions) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
