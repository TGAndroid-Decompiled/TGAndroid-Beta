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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class mj2 extends e implements r18 {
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
    public js4 F1;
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
    public final cu6 N;
    public int N0;
    public final cu6 O;
    public int O0;
    public final cu6 P;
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
    public ij2 a;
    public int a0;
    public int a1;
    public rkb b;
    public int b0;
    public int b1;
    public ev c;
    public int c0;
    public int c1;
    public zi2 d;
    public int d0;
    public int d1;
    public lj2 e;
    public int e0;
    public int e1;
    public g3b f;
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
    public fj2 p1;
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

    public mj2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new cu6();
        this.O = new cu6();
        this.P = new cu6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt("type");
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.Q));
        this.n = M0;
        boolean z = false;
        if (M0 != null && (tL_chatBannedRights = M0.default_banned_rights) != null) {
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
        this.y = dg2.D(this.H);
        boolean Y = dg2.Y(this.n);
        this.w = Y;
        if (dg2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = dg2.c0(this.n);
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

    public static int u0(int i) {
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

    public static int v0(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.A0(int, android.view.View):void");
    }

    public final void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = ep7.s1(this.currentAccount).M0(Long.valueOf(j));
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
            cu6 cu6Var = this.O;
            ArrayList arrayList = this.J;
            cu6 cu6Var2 = this.P;
            ArrayList arrayList2 = this.K;
            cu6 cu6Var3 = this.N;
            ArrayList arrayList3 = this.I;
            if (z && i2 == 2) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                cu6Var3.b();
                cu6Var2.b();
                cu6Var.b();
                HashMap hashMap = gz2.r(this.currentAccount).k0;
                ArrayList arrayList4 = gz2.r(this.currentAccount).l0;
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
                        arrayList3.add(getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)));
                    }
                }
                N0();
                ij2 ij2Var = this.a;
                if (ij2Var != null) {
                    ij2Var.f();
                }
            } else if (!dg2.T(this.n)) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                cu6Var3.b();
                cu6Var2.b();
                cu6Var.b();
                if (i2 == 1) {
                    TLRPC.ChatFull chatFull2 = this.r;
                    if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                        int size3 = chatParticipants.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            cu6Var3.k(chatParticipant.user_id, chatParticipant);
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
                                    cu6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!muc.z(getMessagesController().X1(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    cu6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                cu6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(chatParticipant2.user_id));
                                if (X1 != null && X1.bot) {
                                    arrayList.add(chatParticipant2);
                                    cu6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    cu6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                ij2 ij2Var2 = this.a;
                if (ij2Var2 != null) {
                    ij2Var2.f();
                }
                N0();
                ij2 ij2Var3 = this.a;
                if (ij2Var3 != null) {
                    ij2Var3.f();
                }
            } else {
                this.T = true;
                rkb rkbVar = this.b;
                if (rkbVar != null) {
                    rkbVar.e(true, false);
                }
                ij2 ij2Var4 = this.a;
                if (ij2Var4 != null) {
                    ij2Var4.f();
                }
                ArrayList D0 = D0();
                ArrayList arrayList6 = new ArrayList();
                hq1 hq1Var = new hq1(this, D0, arrayList6, (byte) 19);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < D0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLObject) D0.get(i6), new bw0(arrayList6, i6, atomicInteger, D0, hq1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList D0() {
        TLRPC.Chat chat;
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_channels_getParticipants);
        tL_channels_getParticipants.channel = getMessagesController().h1(this.Q);
        int i = this.R;
        if (i == 0) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsKicked();
        } else if (i == 1) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        } else if (i == 2) {
            TLRPC.ChatFull chatFull = this.r;
            if (chatFull != null && chatFull.participants_count <= 200 && (chat = this.n) != null && chat.megagroup) {
                tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            } else {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (!z) {
                        this.n1 = 2;
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                        this.M = true;
                        arrayList.addAll(D0());
                    } else {
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                    }
                } else if (!z) {
                    this.n1 = 3;
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                    this.M = true;
                    arrayList.addAll(D0());
                } else if (!this.L) {
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBots();
                    this.L = true;
                    arrayList.addAll(D0());
                } else {
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                }
            }
        } else if (i == 3) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBanned();
        }
        tL_channels_getParticipants.filter.q = "";
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        return arrayList;
    }

    public final void E0(TLRPC.User user) {
        int i;
        cu6 cu6Var;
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
            cu6Var = this.N;
            arrayList = this.I;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                cu6Var = this.P;
                arrayList = this.K;
            } else if (i2 == 1) {
                cu6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) cu6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                cu6Var.k(j2, tL_channelParticipantCreator);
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
            TLObject tLObject2 = (TLObject) cu6Var.f(e);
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
                cu6Var.k(e, tL_channelParticipantAdmin);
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
            cu6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            N0();
        }
        this.a.f();
        fj2 fj2Var = this.p1;
        if (fj2Var != null) {
            fj2Var.a(user);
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
        ah2 ah2Var = new ah2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        ah2Var.b1 = new wi2(this, tLObject, j, z2);
        presentFragment(ah2Var, z2);
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.G0():void");
    }

    public final void H0(long j) {
        cu6 cu6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        gj2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                cu6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                cu6Var = this.O;
                arrayList = this.J;
            } else {
                cu6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) cu6Var.f(j);
            if (tLObject != null) {
                cu6Var.l(j);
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
        gn9 adapter = this.c.getAdapter();
        lj2 lj2Var = this.e;
        if (adapter == lj2Var) {
            ica icaVar = lj2Var.h;
            Object f = icaVar.f.f(j);
            if (f != null) {
                icaVar.e.remove(f);
            }
            Object f2 = icaVar.h.f(j);
            if (f2 != null) {
                icaVar.g.remove(f2);
            }
            Object f3 = lj2Var.e.f(j);
            if (f3 != null) {
                lj2Var.d.remove(f3);
            }
            lj2Var.f();
        }
    }

    public final gj2 I0() {
        gj2 gj2Var = new gj2(this);
        gj2Var.a = this.g1;
        gj2Var.h = this.a1;
        gj2Var.i = this.b1;
        gj2Var.k.clear();
        gj2Var.k.addAll(this.J);
        gj2Var.g = this.Y0;
        gj2Var.f = this.X0;
        gj2Var.l.clear();
        gj2Var.l.addAll(this.K);
        gj2Var.d = this.H0;
        gj2Var.e = this.I0;
        gj2Var.j.clear();
        gj2Var.j.addAll(this.I);
        gj2Var.e(gj2Var.b);
        return gj2Var;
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
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.Q));
            if (M0 == null) {
                j = 0;
            } else {
                j = M0.send_paid_messages_stars;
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
            long k = Utilities.k(j, getMessagesController().q4.R1.f(), 1L);
            this.D1 = k;
            this.C1 = k;
        }
    }

    public final void K0(int i) {
        if (!this.isPaused && this.E1) {
            if (this.c.getAdapter() != this.a || !this.U) {
                js4 js4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof js4) {
                        js4Var = childAt;
                    }
                }
                if (js4Var != null) {
                    this.c.removeView(js4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new g62(this, js4Var, i, (byte) 1));
            }
        }
    }

    public final void L0(gj2 gj2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        gj2Var.e(gj2Var.c);
        h18.a(gj2Var, true).c(this.a);
        ev evVar = this.c;
        if (evVar != null && this.d != null && evVar.getChildCount() > 0) {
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
        cu6 cu6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                cu6Var = this.P;
            } else if (i == 1) {
                cu6Var = this.O;
            } else {
                cu6Var = this.N;
            }
            TLObject tLObject = (TLObject) cu6Var.f(ug7.C1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void N0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.N0():void");
    }

    public final void O0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = j6c.v0(null, j6c.s6, false);
                int v02 = j6c.v0(null, j6c.h6, false);
                if (v0 != this.H1 || v02 != this.I1) {
                    this.H1 = v0;
                    this.I1 = v02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            ev evVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = evVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = evVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = evVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.c.getChildAt(i2);
                            } else {
                                ev evVar2 = this.c;
                                if (i == 1) {
                                    R = evVar2.Z(i2);
                                } else if (i == 2) {
                                    R = evVar2.S(i2);
                                } else {
                                    R = evVar2.R(i2);
                                }
                            }
                            if (R instanceof ov6) {
                                ((ov6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.p6));
        hashSet.add(Integer.valueOf(j6c.o6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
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
        this.simpleActionBar.setBackButtonImage(2131231248);
        int i2 = this.h1;
        int i3 = this.R;
        if (i3 == 3) {
            this.simpleActionBar.setTitle(on6.M0(2131752297, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(on6.M0(2131752421, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(on6.M0(2131752486, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                z2b z2bVar = this.simpleActionBar;
                if (this.s) {
                    z2bVar.setTitle(on6.M0(2131752249, null));
                } else {
                    z2bVar.setTitle(on6.M0(2131752343, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(on6.M0(2131752503, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(on6.M0(2131752420, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(on6.M0(2131752502, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 29));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && dg2.V(this.n) && dg2.N(this.n)) {
                this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
            }
        } else {
            this.e = new lj2(this, context);
            g3b a = this.simpleActionBar.C().a(0, 2131232516);
            a.N();
            a.H0 = new i30(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.U) {
                a.setVisibility(8);
            }
            g3b g3bVar = this.f;
            if (i3 == 3) {
                g3bVar.setSearchFieldHint(on6.M0(2131752267, "ChannelSearchException"));
            } else {
                g3bVar.setSearchFieldHint(on6.M0(2131745440, "Search"));
            }
            if (!dg2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        js4 js4Var = new js4(context, null);
        this.F1 = js4Var;
        js4Var.setViewType(6);
        js4 js4Var2 = this.F1;
        js4Var2.x = false;
        js4Var2.setUseHeaderOffset(false);
        js4 js4Var3 = this.F1;
        int i4 = j6c.A8;
        int i5 = j6c.c6;
        js4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.F1, zdf.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, zdf.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        rkb rkbVar = new rkb(context, frameLayout2, 1, null);
        this.b = rkbVar;
        rkbVar.d.setText(on6.M0(2131747777, null));
        this.b.e.setText(on6.M0(2131745411, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        ev evVar = new ev((byte) 13, context, this);
        this.c = evVar;
        evVar.y1();
        this.c.setSectionsDrawBackground(true);
        ev evVar2 = this.c;
        zi2 zi2Var = new zi2(this, (byte) 0);
        this.d = zi2Var;
        evVar2.setLayoutManager(zi2Var);
        aj2 aj2Var = new aj2(this);
        aj2Var.n(420L);
        aj2Var.o(i83.h);
        aj2Var.C = false;
        aj2Var.m = false;
        this.c.setItemAnimator(aj2Var);
        ev evVar3 = this.c;
        evVar3.a2 = true;
        evVar3.b2 = false;
        ij2 ij2Var = new ij2(this, context);
        this.a = ij2Var;
        evVar3.setAdapter(ij2Var);
        ev evVar4 = this.c;
        if (!on6.a0) {
            i = 2;
        }
        evVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, zdf.c(-1.0f, -1));
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.c.setOnItemClickListener(new pi2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new pi2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, (byte) 28));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        ev evVar5 = this.c;
        evVar5.a2 = false;
        evVar5.b2 = false;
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
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (chatFull.id == this.Q) {
                if (!booleanValue || !dg2.T(this.n)) {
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
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.Q));
                        if (M0 == null) {
                            j = 0;
                        } else {
                            j = M0.send_paid_messages_stars;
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
                        long k = Utilities.k(j, getMessagesController().q4.R1.f(), 1L);
                        this.D1 = k;
                        this.C1 = k;
                    }
                    cm.f3(new ni2(this, (byte) 0));
                }
            }
        } else if (i == v18.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null && aw5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 2);
        arrayList.add(new o7c(this.c, 16, new Class[]{qq5.class, ov6.class, lv6.class, e3c.class, z4c.class, o4b.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.c, 0, new Class[]{e3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.O6));
        arrayList.add(new o7c(this.c, 0, new Class[]{e3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.P6));
        int i = j6c.s6;
        arrayList.add(new o7c(this.c, 0, new Class[]{ov6.class}, new String[]{"statusColor"}, (Drawable[]) null, id2Var, i));
        arrayList.add(new o7c(this.c, 0, new Class[]{ov6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        arrayList.add(new o7c(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.o0(boolean):boolean");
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
        getNotificationCenter().b(this, v18.V);
        getNotificationCenter().b(this, v18.A1);
        C0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.V);
        getNotificationCenter().n(this, v18.A1);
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
        cm.Y2(getParentActivity(), this.classGuid);
        ij2 ij2Var = this.a;
        if (ij2Var != null) {
            ij2Var.f();
        }
        rkb rkbVar = this.b;
        if (rkbVar != null) {
            rkbVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (!z2 && this.q1) {
                this.f.getSearchField().requestFocus();
                cm.H3(this.f.getSearchField());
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
                j3 = ug7.C1(channelParticipant.peer);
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
                z2 = dg2.w(4, this.n);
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
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                        if (dg2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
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
                        if (dg2.w(2, this.n) && z5 && !z11 && dg2.T(this.n) && !this.n.gigagroup) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i == 0) {
                            z4 &= !muc.z(X1);
                        }
                        if (!z4) {
                            z8 = z7;
                            if (!dg2.w(2, this.n) || !z5) {
                                z9 = false;
                                if (z && z9) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z13 = z4;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                                    boolean z14 = z8;
                                    boolean z15 = z6;
                                    gf gfVar = new gf(this, j2, i8, tLObject, tL_chatAdminRights2, tL_chatBannedRights3, str, z5);
                                    long j4 = j2;
                                    y56 K = y56.K(this, view);
                                    K.Z(this.c.b1(view, false));
                                    if (z15) {
                                        i5 = 2131751263;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745145;
                                    }
                                    K.l(2131232063, on6.M0(i5, str4), new og2(gfVar, (byte) 2), z13);
                                    K.l(2131232290, on6.M0(2131752515, "ChangePermissions"), new eq1(this, tLObject, X1, gfVar, (byte) 10), z14);
                                    if (dg2.w(2, this.n) && z5) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z11) {
                                        str5 = "ChannelRemoveUser";
                                        i6 = 2131752276;
                                    } else {
                                        str5 = "KickFromGroup";
                                        i6 = 2131748740;
                                    }
                                    K.m(2131232342, new ei2(this, X1, j4, (byte) 19), on6.M0(i6, str5), z10, true);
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
                    y56 K2 = y56.K(this, view);
                    if (i7 == 3 && dg2.w(2, this.n)) {
                        K2.b(2131232290, on6.M0(2131752380, null), new lm7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232122, on6.M0(2131752388, "ChannelDeleteFromList"), new Runnable(this) {
                            public final mj2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r4;
                                mj2 mj2Var = this.b;
                                long j5 = j2;
                                switch (b2) {
                                    case 0:
                                        mj2Var.q0(j5);
                                        return;
                                    case 1:
                                        mj2 mj2Var2 = this.b;
                                        mj2Var2.q0(j5);
                                        mj2Var2.getMessagesController().k(mj2Var2.Q, mj2Var2.getMessagesController().X1(Long.valueOf(j5)), null, mj2Var2, false, null, null);
                                        return;
                                    case 2:
                                        mj2Var.q0(j5);
                                        return;
                                    default:
                                        mj2 mj2Var3 = this.b;
                                        mj2Var3.getMessagesController().e5(mj2Var3.Q, mj2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !mj2Var3.s, mj2Var3, false, false, null, null, null);
                                        mj2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && dg2.w(2, this.n)) {
                        if (dg2.w(3, this.n) && i3 > 0 && !dg2.Y(this.n)) {
                            if (z11) {
                                i4 = 2131752499;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752497;
                            }
                            K2.b(2131232113, on6.M0(i4, str3), new Runnable(this) {
                                public final mj2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b2 = r4;
                                    mj2 mj2Var = this.b;
                                    long j5 = j2;
                                    switch (b2) {
                                        case 0:
                                            mj2Var.q0(j5);
                                            return;
                                        case 1:
                                            mj2 mj2Var2 = this.b;
                                            mj2Var2.q0(j5);
                                            mj2Var2.getMessagesController().k(mj2Var2.Q, mj2Var2.getMessagesController().X1(Long.valueOf(j5)), null, mj2Var2, false, null, null);
                                            return;
                                        case 2:
                                            mj2Var.q0(j5);
                                            return;
                                        default:
                                            mj2 mj2Var3 = this.b;
                                            mj2Var3.getMessagesController().e5(mj2Var3.Q, mj2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !mj2Var3.s, mj2Var3, false, false, null, null, null);
                                            mj2Var3.H0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        K2.b(2131232122, on6.M0(2131752388, "ChannelDeleteFromList"), new Runnable(this) {
                            public final mj2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r4;
                                mj2 mj2Var = this.b;
                                long j5 = j2;
                                switch (b2) {
                                    case 0:
                                        mj2Var.q0(j5);
                                        return;
                                    case 1:
                                        mj2 mj2Var2 = this.b;
                                        mj2Var2.q0(j5);
                                        mj2Var2.getMessagesController().k(mj2Var2.Q, mj2Var2.getMessagesController().X1(Long.valueOf(j5)), null, mj2Var2, false, null, null);
                                        return;
                                    case 2:
                                        mj2Var.q0(j5);
                                        return;
                                    default:
                                        mj2 mj2Var3 = this.b;
                                        mj2Var3.getMessagesController().e5(mj2Var3.Q, mj2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !mj2Var3.s, mj2Var3, false, false, null, null, null);
                                        mj2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 1 && dg2.w(4, this.n) && z2) {
                        if (!this.n.creator && (tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            b = 3;
                        } else {
                            b = 3;
                            K2.b(2131232063, on6.M0(2131751263, "EditAdminRights"), new lm7(this, j2, tL_chatAdminRights3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232342, on6.M0(2131752275, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final mj2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = b;
                                mj2 mj2Var = this.b;
                                long j5 = j2;
                                switch (b2) {
                                    case 0:
                                        mj2Var.q0(j5);
                                        return;
                                    case 1:
                                        mj2 mj2Var2 = this.b;
                                        mj2Var2.q0(j5);
                                        mj2Var2.getMessagesController().k(mj2Var2.Q, mj2Var2.getMessagesController().X1(Long.valueOf(j5)), null, mj2Var2, false, null, null);
                                        return;
                                    case 2:
                                        mj2Var.q0(j5);
                                        return;
                                    default:
                                        mj2 mj2Var3 = this.b;
                                        mj2Var3.getMessagesController().e5(mj2Var3.Q, mj2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !mj2Var3.s, mj2Var3, false, false, null, null, null);
                                        mj2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    }
                    K2.Z(this.c.b1(view, false));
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
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.participant = getMessagesController().j1(j);
            tL_communities_toggleParticipantBanned.community = getMessagesController().h1(this.Q);
            tL_communities_toggleParticipantBanned.unban = true;
            getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new tc((byte) 0), new ob2(this, (byte) 3));
            return;
        }
        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
        tL_channels_editBanned.participant = getMessagesController().j1(j);
        tL_channels_editBanned.channel = getMessagesController().h1(this.Q);
        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tL_channels_editBanned, new uf(this, (byte) 14));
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

    public final boolean w0() {
        boolean z;
        if (this.u1 && y0()) {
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

    public final boolean x0(int i) {
        if (i != this.Y && i != this.Z && i != this.a0 && i != this.b0 && i != this.c0 && i != this.d0 && i != this.n0 && i != this.e0 && i != this.f0 && i != this.g0) {
            return false;
        }
        return true;
    }

    public final boolean y0() {
        TLRPC.Chat chat = this.n;
        if (chat.megagroup && !chat.gigagroup && dg2.y(13, chat)) {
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
