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
public final class qk2 extends e implements f38 {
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
    public pt4 F1;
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
    public final mv6 N;
    public int N0;
    public final mv6 O;
    public int O0;
    public final mv6 P;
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
    public mk2 a;
    public int a0;
    public int a1;
    public omb b;
    public int b0;
    public int b1;
    public ew c;
    public int c0;
    public int c1;
    public dk2 d;
    public int d0;
    public int d1;
    public pk2 e;
    public int e0;
    public int e1;
    public c5b f;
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
    public jk2 p1;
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

    public qk2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new mv6();
        this.O = new mv6();
        this.P = new mv6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt("type");
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.Q));
        this.n = N0;
        boolean z = false;
        if (N0 != null && (tL_chatBannedRights = N0.default_banned_rights) != null) {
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
        this.y = hh2.D(this.H);
        boolean Y = hh2.Y(this.n);
        this.w = Y;
        if (hh2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = hh2.c0(this.n);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.A0(int, android.view.View):void");
    }

    public final void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = pq7.v1(this.currentAccount).N0(Long.valueOf(j));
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
            mv6 mv6Var = this.O;
            ArrayList arrayList = this.J;
            mv6 mv6Var2 = this.P;
            ArrayList arrayList2 = this.K;
            mv6 mv6Var3 = this.N;
            ArrayList arrayList3 = this.I;
            if (z && i2 == 2) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                mv6Var3.b();
                mv6Var2.b();
                mv6Var.b();
                HashMap hashMap = j03.r(this.currentAccount).k0;
                ArrayList arrayList4 = j03.r(this.currentAccount).l0;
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
                        arrayList3.add(getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)));
                    }
                }
                N0();
                mk2 mk2Var = this.a;
                if (mk2Var != null) {
                    mk2Var.f();
                }
            } else if (!hh2.T(this.n)) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                mv6Var3.b();
                mv6Var2.b();
                mv6Var.b();
                if (i2 == 1) {
                    TLRPC.ChatFull chatFull2 = this.r;
                    if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                        int size3 = chatParticipants.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            mv6Var3.k(chatParticipant.user_id, chatParticipant);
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
                                    mv6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!uwc.z(getMessagesController().a2(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    mv6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                mv6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(chatParticipant2.user_id));
                                if (a2 != null && a2.bot) {
                                    arrayList.add(chatParticipant2);
                                    mv6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    mv6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                mk2 mk2Var2 = this.a;
                if (mk2Var2 != null) {
                    mk2Var2.f();
                }
                N0();
                mk2 mk2Var3 = this.a;
                if (mk2Var3 != null) {
                    mk2Var3.f();
                }
            } else {
                this.T = true;
                omb ombVar = this.b;
                if (ombVar != null) {
                    ombVar.e(true, false);
                }
                mk2 mk2Var4 = this.a;
                if (mk2Var4 != null) {
                    mk2Var4.f();
                }
                ArrayList D0 = D0();
                ArrayList arrayList6 = new ArrayList();
                jr1 jr1Var = new jr1(this, D0, arrayList6, (byte) 20);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < D0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) D0.get(i6), new ax0(arrayList6, i6, atomicInteger, D0, jr1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList D0() {
        TLRPC.Chat chat;
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tLMethod_channels_getParticipants);
        tLMethod_channels_getParticipants.channel = getMessagesController().i1(this.Q);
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
        mv6 mv6Var;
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
            mv6Var = this.N;
            arrayList = this.I;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                mv6Var = this.P;
                arrayList = this.K;
            } else if (i2 == 1) {
                mv6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) mv6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                mv6Var.k(j2, tL_channelParticipantCreator);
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
            TLObject tLObject2 = (TLObject) mv6Var.f(e);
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
                mv6Var.k(e, tL_channelParticipantAdmin);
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
            mv6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            N0();
        }
        this.a.f();
        jk2 jk2Var = this.p1;
        if (jk2Var != null) {
            jk2Var.a(user);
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
        di2 di2Var = new di2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        di2Var.b1 = new ak2(this, tLObject, j, z2);
        presentFragment(di2Var, z2);
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.G0():void");
    }

    public final void H0(long j) {
        mv6 mv6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        kk2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                mv6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                mv6Var = this.O;
                arrayList = this.J;
            } else {
                mv6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) mv6Var.f(j);
            if (tLObject != null) {
                mv6Var.l(j);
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
        zo9 adapter = this.c.getAdapter();
        pk2 pk2Var = this.e;
        if (adapter == pk2Var) {
            wda wdaVar = pk2Var.h;
            Object f = wdaVar.f.f(j);
            if (f != null) {
                wdaVar.e.remove(f);
            }
            Object f2 = wdaVar.h.f(j);
            if (f2 != null) {
                wdaVar.g.remove(f2);
            }
            Object f3 = pk2Var.e.f(j);
            if (f3 != null) {
                pk2Var.d.remove(f3);
            }
            pk2Var.f();
        }
    }

    public final kk2 I0() {
        kk2 kk2Var = new kk2(this);
        kk2Var.a = this.g1;
        kk2Var.h = this.a1;
        kk2Var.i = this.b1;
        kk2Var.k.clear();
        kk2Var.k.addAll(this.J);
        kk2Var.g = this.Y0;
        kk2Var.f = this.X0;
        kk2Var.l.clear();
        kk2Var.l.addAll(this.K);
        kk2Var.d = this.H0;
        kk2Var.e = this.I0;
        kk2Var.j.clear();
        kk2Var.j.addAll(this.I);
        kk2Var.e(kk2Var.b);
        return kk2Var;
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
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.Q));
            if (N0 == null) {
                j = 0;
            } else {
                j = N0.send_paid_messages_stars;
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
                pt4 pt4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof pt4) {
                        pt4Var = childAt;
                    }
                }
                if (pt4Var != null) {
                    this.c.removeView(pt4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new d72(this, pt4Var, i, (byte) 1));
            }
        }
    }

    public final void L0(kk2 kk2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        kk2Var.e(kk2Var.c);
        v28.a(kk2Var, true).c(this.a);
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
        mv6 mv6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                mv6Var = this.P;
            } else if (i == 1) {
                mv6Var = this.O;
            } else {
                mv6Var = this.N;
            }
            TLObject tLObject = (TLObject) mv6Var.f(fi7.F1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void N0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.N0():void");
    }

    public final void O0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = l8c.v0(null, l8c.s6, false);
                int v02 = l8c.v0(null, l8c.h6, false);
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
                            if (R instanceof yw6) {
                                ((yw6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.p6));
        hashSet.add(Integer.valueOf(l8c.o6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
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
            this.simpleActionBar.setTitle(xo6.M0(2131752262, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(xo6.M0(2131752389, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(xo6.M0(2131752454, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                v4b v4bVar = this.simpleActionBar;
                if (this.s) {
                    v4bVar.setTitle(xo6.M0(2131752214, null));
                } else {
                    v4bVar.setTitle(xo6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(xo6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(xo6.M0(2131752388, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(xo6.M0(2131752470, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new nhd(this, (byte) 1));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && hh2.V(this.n) && hh2.N(this.n)) {
                this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
            }
        } else {
            this.e = new pk2(this, context);
            c5b a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new j40(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.U) {
                a.setVisibility(8);
            }
            c5b c5bVar = this.f;
            if (i3 == 3) {
                c5bVar.setSearchFieldHint(xo6.M0(2131752232, "ChannelSearchException"));
            } else {
                c5bVar.setSearchFieldHint(xo6.M0(2131745395, "Search"));
            }
            if (!hh2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        pt4 pt4Var = new pt4(context, null);
        this.F1 = pt4Var;
        pt4Var.setViewType(6);
        pt4 pt4Var2 = this.F1;
        pt4Var2.x = false;
        pt4Var2.setUseHeaderOffset(false);
        pt4 pt4Var3 = this.F1;
        int i4 = l8c.A8;
        int i5 = l8c.c6;
        pt4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.F1, mgf.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, mgf.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        omb ombVar = new omb(context, frameLayout2, 1, null);
        this.b = ombVar;
        ombVar.d.setText(xo6.M0(2131747733, null));
        this.b.e.setText(xo6.M0(2131745366, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        ew ewVar = new ew((byte) 13, context, this);
        this.c = ewVar;
        ewVar.z1();
        this.c.setSectionsDrawBackground(true);
        ew ewVar2 = this.c;
        dk2 dk2Var = new dk2(this, (byte) 0);
        this.d = dk2Var;
        ewVar2.setLayoutManager(dk2Var);
        ek2 ek2Var = new ek2(this);
        ek2Var.n(420L);
        ek2Var.o(m93.h);
        ek2Var.C = false;
        ek2Var.m = false;
        this.c.setItemAnimator(ek2Var);
        ew ewVar3 = this.c;
        ewVar3.a2 = true;
        ewVar3.b2 = false;
        mk2 mk2Var = new mk2(this, context);
        this.a = mk2Var;
        ewVar3.setAdapter(mk2Var);
        ew ewVar4 = this.c;
        if (!xo6.a0) {
            i = 2;
        }
        ewVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, mgf.c(-1.0f, -1));
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        this.c.setOnItemClickListener(new tj2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new tj2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, (byte) 29));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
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
        if (i == j38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (chatFull.id == this.Q) {
                if (!booleanValue || !hh2.T(this.n)) {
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
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.Q));
                        if (N0 == null) {
                            j = 0;
                        } else {
                            j = N0.send_paid_messages_stars;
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
                    cn.g3(new rj2(this, (byte) 0));
                }
            }
        } else if (i == j38.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && hx5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 2);
        arrayList.add(new p9c(this.c, 16, new Class[]{xr5.class, yw6.class, vw6.class, f5c.class, b7c.class, l6b.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.c, 0, new Class[]{f5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.O6));
        arrayList.add(new p9c(this.c, 0, new Class[]{f5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.P6));
        int i = l8c.s6;
        arrayList.add(new p9c(this.c, 0, new Class[]{yw6.class}, new String[]{"statusColor"}, (Drawable[]) null, je2Var, i));
        arrayList.add(new p9c(this.c, 0, new Class[]{yw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
        arrayList.add(new p9c(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.o0(boolean):boolean");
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
        getNotificationCenter().b(this, j38.V);
        getNotificationCenter().b(this, j38.A1);
        C0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.V);
        getNotificationCenter().n(this, j38.A1);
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
        mk2 mk2Var = this.a;
        if (mk2Var != null) {
            mk2Var.f();
        }
        omb ombVar = this.b;
        if (ombVar != null) {
            ombVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            tk4.g(e, true);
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
        boolean z2;
        String str;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i2;
        final byte b;
        boolean z3;
        String str2;
        int i3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str3;
        int i4;
        boolean z11;
        String str4;
        int i5;
        if (tLObject != null && (i = this.h1) == 0) {
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                j = fi7.F1(channelParticipant.peer);
                boolean z12 = channelParticipant.can_edit;
                tL_chatBannedRights = channelParticipant.banned_rights;
                tL_chatAdminRights = channelParticipant.admin_rights;
                i2 = channelParticipant.date;
                str = channelParticipant.rank;
                z2 = z12;
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) tLObject;
                j = chatParticipant.user_id;
                i2 = chatParticipant.date;
                str = "";
                z2 = hh2.w(4, this.n);
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
            } else {
                j = 0;
                z2 = false;
                str = null;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
                i2 = 0;
            }
            int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i6 != 0 && j != getUserConfig().e()) {
                boolean z13 = this.s;
                int i7 = this.R;
                if (i7 == 2) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
                    if (hh2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z14 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                    if ((!z14 && !(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) || z2) {
                        z6 = z5;
                        j2 = j;
                        tL_chatBannedRights2 = tL_chatBannedRights;
                        z7 = true;
                    } else {
                        z6 = z5;
                        j2 = j;
                        tL_chatBannedRights2 = tL_chatBannedRights;
                        z7 = false;
                    }
                    if (!z14 && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (hh2.w(2, this.n) && z7 && !z13 && hh2.T(this.n) && !this.n.gigagroup) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (i == 0) {
                        z6 = (!uwc.z(a2)) & z6;
                    }
                    if (!z6 && (!hh2.w(2, this.n) || !z7)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z && z10) {
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                        boolean z15 = z9;
                        hg hgVar = new hg(this, j2, i2, tLObject, tL_chatAdminRights2, tL_chatBannedRights2, str, z7);
                        long j3 = j2;
                        g76 K = g76.K(this, view);
                        K.Z(this.c.c1(view, false));
                        if (z8) {
                            i4 = 2131751227;
                            str3 = null;
                        } else {
                            str3 = null;
                            i4 = 2131745100;
                        }
                        K.l(2131232064, xo6.M0(i4, str3), new mg2(hgVar, (byte) 4), z6);
                        K.l(2131232291, xo6.M0(2131752483, "ChangePermissions"), new dr1(this, tLObject, a2, hgVar, (byte) 10), z15);
                        if (hh2.w(2, this.n) && z7) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z13) {
                            str4 = "ChannelRemoveUser";
                            i5 = 2131752241;
                        } else {
                            str4 = "KickFromGroup";
                            i5 = 2131748694;
                        }
                        K.m(2131232343, new ij2(this, a2, j3, (byte) 19), xo6.M0(i5, str4), z11, true);
                        K.j0 = 190;
                        K.c0();
                        return true;
                    }
                    return z10;
                }
                TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
                g76 K2 = g76.K(this, view);
                final long j4 = j;
                if (i7 == 3 && hh2.w(2, this.n)) {
                    K2.b(2131232291, xo6.M0(2131752345, null), new sn7(this, j4, tL_chatBannedRights, str, tLObject, (byte) 2), false);
                    K2.b(2131232123, xo6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                        public final qk2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r4;
                            qk2 qk2Var = this.b;
                            long j5 = j4;
                            switch (b2) {
                                case 0:
                                    qk2Var.q0(j5);
                                    return;
                                case 1:
                                    qk2 qk2Var2 = this.b;
                                    qk2Var2.q0(j5);
                                    qk2Var2.getMessagesController().k(qk2Var2.Q, qk2Var2.getMessagesController().a2(Long.valueOf(j5)), null, qk2Var2, false, null, null);
                                    return;
                                case 2:
                                    qk2Var.q0(j5);
                                    return;
                                default:
                                    qk2 qk2Var3 = this.b;
                                    qk2Var3.getMessagesController().i5(qk2Var3.Q, qk2Var3.getMessagesController().a2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !qk2Var3.s, qk2Var3, false, false, null, null, null);
                                    qk2Var3.H0(j5);
                                    return;
                            }
                        }
                    }, true);
                } else {
                    boolean z16 = z2;
                    String str5 = str;
                    if (i7 == 0 && hh2.w(2, this.n)) {
                        if (hh2.w(3, this.n) && i6 > 0 && !hh2.Y(this.n)) {
                            if (z13) {
                                i3 = 2131752467;
                                str2 = null;
                            } else {
                                str2 = null;
                                i3 = 2131752465;
                            }
                            z3 = true;
                            K2.b(2131232114, xo6.M0(i3, str2), new Runnable(this) {
                                public final qk2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b2 = r4;
                                    qk2 qk2Var = this.b;
                                    long j5 = j4;
                                    switch (b2) {
                                        case 0:
                                            qk2Var.q0(j5);
                                            return;
                                        case 1:
                                            qk2 qk2Var2 = this.b;
                                            qk2Var2.q0(j5);
                                            qk2Var2.getMessagesController().k(qk2Var2.Q, qk2Var2.getMessagesController().a2(Long.valueOf(j5)), null, qk2Var2, false, null, null);
                                            return;
                                        case 2:
                                            qk2Var.q0(j5);
                                            return;
                                        default:
                                            qk2 qk2Var3 = this.b;
                                            qk2Var3.getMessagesController().i5(qk2Var3.Q, qk2Var3.getMessagesController().a2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !qk2Var3.s, qk2Var3, false, false, null, null, null);
                                            qk2Var3.H0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            z3 = true;
                        }
                        K2.b(2131232123, xo6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final qk2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r4;
                                qk2 qk2Var = this.b;
                                long j5 = j4;
                                switch (b2) {
                                    case 0:
                                        qk2Var.q0(j5);
                                        return;
                                    case 1:
                                        qk2 qk2Var2 = this.b;
                                        qk2Var2.q0(j5);
                                        qk2Var2.getMessagesController().k(qk2Var2.Q, qk2Var2.getMessagesController().a2(Long.valueOf(j5)), null, qk2Var2, false, null, null);
                                        return;
                                    case 2:
                                        qk2Var.q0(j5);
                                        return;
                                    default:
                                        qk2 qk2Var3 = this.b;
                                        qk2Var3.getMessagesController().i5(qk2Var3.Q, qk2Var3.getMessagesController().a2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !qk2Var3.s, qk2Var3, false, false, null, null, null);
                                        qk2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, z3);
                    } else if (i7 == 1 && hh2.w(4, this.n) && z16) {
                        if (!this.n.creator && (tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            b = 3;
                        } else {
                            b = 3;
                            K2.b(2131232064, xo6.M0(2131751227, "EditAdminRights"), new sn7(this, j4, tL_chatAdminRights3, str5, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232343, xo6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final qk2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = b;
                                qk2 qk2Var = this.b;
                                long j5 = j4;
                                switch (b2) {
                                    case 0:
                                        qk2Var.q0(j5);
                                        return;
                                    case 1:
                                        qk2 qk2Var2 = this.b;
                                        qk2Var2.q0(j5);
                                        qk2Var2.getMessagesController().k(qk2Var2.Q, qk2Var2.getMessagesController().a2(Long.valueOf(j5)), null, qk2Var2, false, null, null);
                                        return;
                                    case 2:
                                        qk2Var.q0(j5);
                                        return;
                                    default:
                                        qk2 qk2Var3 = this.b;
                                        qk2Var3.getMessagesController().i5(qk2Var3.Q, qk2Var3.getMessagesController().a2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !qk2Var3.s, qk2Var3, false, false, null, null, null);
                                        qk2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    }
                }
                K2.Z(this.c.c1(view, false));
                K2.j0 = 190;
                if (K2.A() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z && z4) {
                    K2.c0();
                    return true;
                }
                return z4;
            }
            return false;
        }
        return false;
    }

    public final void q0(long j) {
        if (this.w) {
            TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
            tLMethod_communities_toggleParticipantBanned.participant = getMessagesController().m1(j);
            tLMethod_communities_toggleParticipantBanned.community = getMessagesController().i1(this.Q);
            tLMethod_communities_toggleParticipantBanned.unban = true;
            getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleParticipantBanned, new oc((byte) 0), new pc2(this, (byte) 3));
            return;
        }
        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
        tLMethod_channels_editBanned.participant = getMessagesController().m1(j);
        tLMethod_channels_editBanned.channel = getMessagesController().i1(this.Q);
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
        if (chat.megagroup && !chat.gigagroup && hh2.y(13, chat)) {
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
