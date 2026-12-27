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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class hk2 extends e implements a38 {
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
    public it4 F1;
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
    public final fv6 N;
    public int N0;
    public final fv6 O;
    public int O0;
    public final fv6 P;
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
    public dk2 a;
    public int a0;
    public int a1;
    public hmb b;
    public int b0;
    public int b1;
    public cw c;
    public int c0;
    public int c1;
    public uj2 d;
    public int d0;
    public int d1;
    public gk2 e;
    public int e0;
    public int e1;
    public u4b f;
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
    public ak2 p1;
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

    public hk2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new fv6();
        this.O = new fv6();
        this.P = new fv6();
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
        this.y = yg2.D(this.H);
        boolean Y = yg2.Y(this.n);
        this.w = Y;
        if (yg2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = yg2.c0(this.n);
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

    public static int s0(TLObject tLObject) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk2.A0(int, android.view.View):void");
    }

    public final void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = kq7.w1(this.currentAccount).O0(Long.valueOf(j));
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
            fv6 fv6Var = this.O;
            ArrayList arrayList = this.J;
            fv6 fv6Var2 = this.P;
            ArrayList arrayList2 = this.K;
            fv6 fv6Var3 = this.N;
            ArrayList arrayList3 = this.I;
            if (z && i2 == 2) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                fv6Var3.b();
                fv6Var2.b();
                fv6Var.b();
                HashMap hashMap = b03.r(this.currentAccount).k0;
                ArrayList arrayList4 = b03.r(this.currentAccount).l0;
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
                dk2 dk2Var = this.a;
                if (dk2Var != null) {
                    dk2Var.f();
                }
            } else if (!yg2.T(this.n)) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                fv6Var3.b();
                fv6Var2.b();
                fv6Var.b();
                if (i2 == 1) {
                    TLRPC.ChatFull chatFull2 = this.r;
                    if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                        int size3 = chatParticipants.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            fv6Var3.k(chatParticipant.user_id, chatParticipant);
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
                                    fv6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!zfe.z(getMessagesController().b2(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    fv6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                fv6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(chatParticipant2.user_id));
                                if (b2 != null && b2.bot) {
                                    arrayList.add(chatParticipant2);
                                    fv6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    fv6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                dk2 dk2Var2 = this.a;
                if (dk2Var2 != null) {
                    dk2Var2.f();
                }
                N0();
                dk2 dk2Var3 = this.a;
                if (dk2Var3 != null) {
                    dk2Var3.f();
                }
            } else {
                this.T = true;
                hmb hmbVar = this.b;
                if (hmbVar != null) {
                    hmbVar.e(true, false);
                }
                dk2 dk2Var4 = this.a;
                if (dk2Var4 != null) {
                    dk2Var4.f();
                }
                ArrayList D0 = D0();
                ArrayList arrayList6 = new ArrayList();
                dr1 dr1Var = new dr1(this, D0, arrayList6, (byte) 20);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < D0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) D0.get(i6), new vw0(arrayList6, i6, atomicInteger, D0, dr1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList D0() {
        TLRPC.Chat chat;
        ?? tLMethod = new TLMethod();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tLMethod);
        tLMethod.channel = getMessagesController().j1(this.Q);
        int i = this.R;
        if (i == 0) {
            tLMethod.filter = new TLRPC.TL_channelParticipantsKicked();
        } else if (i == 1) {
            tLMethod.filter = new TLRPC.TL_channelParticipantsAdmins();
        } else if (i == 2) {
            TLRPC.ChatFull chatFull = this.r;
            if (chatFull != null && chatFull.participants_count <= 200 && (chat = this.n) != null && chat.megagroup) {
                tLMethod.filter = new TLRPC.TL_channelParticipantsRecent();
            } else {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (!z) {
                        this.n1 = 2;
                        tLMethod.filter = new TLRPC.TL_channelParticipantsContacts();
                        this.M = true;
                        arrayList.addAll(D0());
                    } else {
                        tLMethod.filter = new TLRPC.TL_channelParticipantsRecent();
                    }
                } else if (!z) {
                    this.n1 = 3;
                    tLMethod.filter = new TLRPC.TL_channelParticipantsContacts();
                    this.M = true;
                    arrayList.addAll(D0());
                } else if (!this.L) {
                    tLMethod.filter = new TLRPC.TL_channelParticipantsBots();
                    this.L = true;
                    arrayList.addAll(D0());
                } else {
                    tLMethod.filter = new TLRPC.TL_channelParticipantsRecent();
                }
            }
        } else if (i == 3) {
            tLMethod.filter = new TLRPC.TL_channelParticipantsBanned();
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        return arrayList;
    }

    public final void E0(TLRPC.User user) {
        int i;
        fv6 fv6Var;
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
            fv6Var = this.N;
            arrayList = this.I;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                fv6Var = this.P;
                arrayList = this.K;
            } else if (i2 == 1) {
                fv6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) fv6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                fv6Var.k(j2, tL_channelParticipantCreator);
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
            TLObject tLObject2 = (TLObject) fv6Var.f(e);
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
                fv6Var.k(e, tL_channelParticipantAdmin);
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
            fv6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            N0();
        }
        this.a.f();
        ak2 ak2Var = this.p1;
        if (ak2Var != null) {
            ak2Var.a(user);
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
        uh2 uh2Var = new uh2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        uh2Var.b1 = new rj2(this, tLObject, j, z2);
        presentFragment(uh2Var, z2);
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk2.G0():void");
    }

    public final void H0(long j) {
        fv6 fv6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        bk2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                fv6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                fv6Var = this.O;
                arrayList = this.J;
            } else {
                fv6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) fv6Var.f(j);
            if (tLObject != null) {
                fv6Var.l(j);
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
        to9 adapter = this.c.getAdapter();
        gk2 gk2Var = this.e;
        if (adapter == gk2Var) {
            oda odaVar = gk2Var.h;
            Object f = odaVar.f.f(j);
            if (f != null) {
                odaVar.e.remove(f);
            }
            Object f2 = odaVar.h.f(j);
            if (f2 != null) {
                odaVar.g.remove(f2);
            }
            Object f3 = gk2Var.e.f(j);
            if (f3 != null) {
                gk2Var.d.remove(f3);
            }
            gk2Var.f();
        }
    }

    public final bk2 I0() {
        bk2 bk2Var = new bk2(this);
        bk2Var.a = this.g1;
        bk2Var.h = this.a1;
        bk2Var.i = this.b1;
        bk2Var.k.clear();
        bk2Var.k.addAll(this.J);
        bk2Var.g = this.Y0;
        bk2Var.f = this.X0;
        bk2Var.l.clear();
        bk2Var.l.addAll(this.K);
        bk2Var.d = this.H0;
        bk2Var.e = this.I0;
        bk2Var.j.clear();
        bk2Var.j.addAll(this.I);
        bk2Var.e(bk2Var.b);
        return bk2Var;
    }

    public final void J0(TLRPC.ChatFull chatFull) {
        boolean z;
        long j;
        this.r = chatFull;
        if (chatFull != null) {
            int t0 = t0();
            this.t1 = t0;
            this.s1 = t0;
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
            long k = Utilities.k(j, getMessagesController().r4.Y1.f(), 1L);
            this.D1 = k;
            this.C1 = k;
        }
    }

    public final void K0(int i) {
        if (!this.isPaused && this.E1) {
            if (this.c.getAdapter() != this.a || !this.U) {
                it4 it4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof it4) {
                        it4Var = childAt;
                    }
                }
                if (it4Var != null) {
                    this.c.removeView(it4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new w62(this, it4Var, i, (byte) 1));
            }
        }
    }

    public final void L0(bk2 bk2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        bk2Var.e(bk2Var.c);
        re8.a(bk2Var, true).c(this.a);
        cw cwVar = this.c;
        if (cwVar != null && this.d != null && cwVar.getChildCount() > 0) {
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
        fv6 fv6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                fv6Var = this.P;
            } else if (i == 1) {
                fv6Var = this.O;
            } else {
                fv6Var = this.N;
            }
            TLObject tLObject = (TLObject) fv6Var.f(vh7.F1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void N0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk2.N0():void");
    }

    public final void O0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.h6, false);
                if (v0 != this.H1 || v02 != this.I1) {
                    this.H1 = v0;
                    this.I1 = v02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            cw cwVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = cwVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = cwVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = cwVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.c.getChildAt(i2);
                            } else {
                                cw cwVar2 = this.c;
                                if (i == 1) {
                                    R = cwVar2.Z(i2);
                                } else if (i == 2) {
                                    R = cwVar2.S(i2);
                                } else {
                                    R = cwVar2.R(i2);
                                }
                            }
                            if (R instanceof sw6) {
                                ((sw6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.p6));
        hashSet.add(Integer.valueOf(ord.o6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return p0(true);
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
            this.simpleActionBar.setTitle(qo6.M0(2131752262, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(qo6.M0(2131752389, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(qo6.M0(2131752454, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                n4b n4bVar = this.simpleActionBar;
                if (this.s) {
                    n4bVar.setTitle(qo6.M0(2131752214, null));
                } else {
                    n4bVar.setTitle(qo6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(qo6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(qo6.M0(2131752388, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(qo6.M0(2131752470, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v0f(this, (byte) 1));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && yg2.V(this.n) && yg2.N(this.n)) {
                this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
            }
        } else {
            this.e = new gk2(this, context);
            u4b a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new h40(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.U) {
                a.setVisibility(8);
            }
            u4b u4bVar = this.f;
            if (i3 == 3) {
                u4bVar.setSearchFieldHint(qo6.M0(2131752232, "ChannelSearchException"));
            } else {
                u4bVar.setSearchFieldHint(qo6.M0(2131745398, "Search"));
            }
            if (!yg2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        it4 it4Var = new it4(context, null);
        this.F1 = it4Var;
        it4Var.setViewType(6);
        it4 it4Var2 = this.F1;
        it4Var2.x = false;
        it4Var2.setUseHeaderOffset(false);
        it4 it4Var3 = this.F1;
        int i4 = ord.A8;
        int i5 = ord.c6;
        it4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.F1, tzg.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, tzg.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        hmb hmbVar = new hmb(context, frameLayout2, 1, null);
        this.b = hmbVar;
        hmbVar.d.setText(qo6.M0(2131747736, null));
        this.b.e.setText(qo6.M0(2131745369, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        cw cwVar = new cw((byte) 13, context, this);
        this.c = cwVar;
        cwVar.z1();
        this.c.setSectionsDrawBackground(true);
        cw cwVar2 = this.c;
        uj2 uj2Var = new uj2(this, (byte) 0);
        this.d = uj2Var;
        cwVar2.setLayoutManager(uj2Var);
        vj2 vj2Var = new vj2(this);
        vj2Var.n(420L);
        vj2Var.o(d93.h);
        vj2Var.C = false;
        vj2Var.m = false;
        this.c.setItemAnimator(vj2Var);
        cw cwVar3 = this.c;
        cwVar3.a2 = true;
        cwVar3.b2 = false;
        dk2 dk2Var = new dk2(this, context);
        this.a = dk2Var;
        cwVar3.setAdapter(dk2Var);
        cw cwVar4 = this.c;
        if (!qo6.a0) {
            i = 2;
        }
        cwVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, tzg.c(-1.0f, -1));
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.c.setOnItemClickListener(new kj2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new kj2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, (byte) 29));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        cw cwVar5 = this.c;
        cwVar5.a2 = false;
        cwVar5.b2 = false;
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
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (chatFull.id == this.Q) {
                if (!booleanValue || !yg2.T(this.n)) {
                    boolean z3 = true;
                    if (this.r != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.r = chatFull;
                    if (!z) {
                        int t0 = t0();
                        this.t1 = t0;
                        this.s1 = t0;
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
                        long k = Utilities.k(j, getMessagesController().r4.Y1.f(), 1L);
                        this.D1 = k;
                        this.C1 = k;
                    }
                    an.h3(new ij2(this, (byte) 0));
                }
            }
        } else if (i == e38.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && yw5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 2);
        arrayList.add(new ssd(this.c, 16, new Class[]{or5.class, sw6.class, ow6.class, kod.class, fqd.class, e6b.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.c, 0, new Class[]{kod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.O6));
        arrayList.add(new ssd(this.c, 0, new Class[]{kod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.P6));
        int i = ord.s6;
        arrayList.add(new ssd(this.c, 0, new Class[]{sw6.class}, new String[]{"statusColor"}, (Drawable[]) null, be2Var, i));
        arrayList.add(new ssd(this.c, 0, new Class[]{sw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        arrayList.add(new ssd(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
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

    @Override
    public final boolean onBackPressed(boolean z) {
        return p0(z);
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
        getNotificationCenter().b(this, e38.V);
        getNotificationCenter().b(this, e38.A1);
        C0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.V);
        getNotificationCenter().n(this, e38.A1);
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
        an.a3(getParentActivity(), this.classGuid);
        dk2 dk2Var = this.a;
        if (dk2Var != null) {
            dk2Var.f();
        }
        hmb hmbVar = this.b;
        if (hmbVar != null) {
            hmbVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (!z2 && this.q1) {
                this.f.getSearchField().requestFocus();
                an.J3(this.f.getSearchField());
                this.f.setVisibility(8);
            }
        }
    }

    public final boolean p0(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk2.p0(boolean):boolean");
    }

    public final boolean q0(TLObject tLObject, boolean z, View view) {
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
                j3 = vh7.F1(channelParticipant.peer);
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
                z2 = yg2.w(4, this.n);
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
                        if (yg2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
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
                        if (yg2.w(2, this.n) && z5 && !z11 && yg2.T(this.n) && !this.n.gigagroup) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i == 0) {
                            z4 &= !zfe.z(b2);
                        }
                        if (!z4) {
                            z8 = z7;
                            if (!yg2.w(2, this.n) || !z5) {
                                z9 = false;
                                if (z && z9) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z13 = z4;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                                    boolean z14 = z8;
                                    boolean z15 = z6;
                                    gg ggVar = new gg(this, j2, i8, tLObject, tL_chatAdminRights2, tL_chatBannedRights3, str, z5);
                                    long j4 = j2;
                                    y66 K = y66.K(this, view);
                                    K.Z(this.c.c1(view, false));
                                    if (z15) {
                                        i5 = 2131751227;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745103;
                                    }
                                    K.l(2131232064, qo6.M0(i5, str4), new xc2(ggVar, (byte) 5), z13);
                                    K.l(2131232291, qo6.M0(2131752483, "ChangePermissions"), new xq1(this, tLObject, b2, ggVar, (byte) 10), z14);
                                    if (yg2.w(2, this.n) && z5) {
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
                                    K.m(2131232343, new zi2(this, b2, j4, (byte) 19), qo6.M0(i6, str5), z10, true);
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
                    y66 K2 = y66.K(this, view);
                    if (i7 == 3 && yg2.w(2, this.n)) {
                        K2.b(2131232291, qo6.M0(2131752345, null), new un7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232123, qo6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final hk2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                hk2 hk2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        hk2Var.r0(j5);
                                        return;
                                    case 1:
                                        hk2 hk2Var2 = this.b;
                                        hk2Var2.r0(j5);
                                        hk2Var2.getMessagesController().k(hk2Var2.Q, hk2Var2.getMessagesController().b2(Long.valueOf(j5)), null, hk2Var2, false, null, null);
                                        return;
                                    case 2:
                                        hk2Var.r0(j5);
                                        return;
                                    default:
                                        hk2 hk2Var3 = this.b;
                                        hk2Var3.getMessagesController().k5(hk2Var3.Q, hk2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !hk2Var3.s, hk2Var3, false, false, null, null, null);
                                        hk2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && yg2.w(2, this.n)) {
                        if (yg2.w(3, this.n) && i3 > 0 && !yg2.Y(this.n)) {
                            if (z11) {
                                i4 = 2131752467;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752465;
                            }
                            K2.b(2131232114, qo6.M0(i4, str3), new Runnable(this) {
                                public final hk2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b3 = r4;
                                    hk2 hk2Var = this.b;
                                    long j5 = j2;
                                    switch (b3) {
                                        case 0:
                                            hk2Var.r0(j5);
                                            return;
                                        case 1:
                                            hk2 hk2Var2 = this.b;
                                            hk2Var2.r0(j5);
                                            hk2Var2.getMessagesController().k(hk2Var2.Q, hk2Var2.getMessagesController().b2(Long.valueOf(j5)), null, hk2Var2, false, null, null);
                                            return;
                                        case 2:
                                            hk2Var.r0(j5);
                                            return;
                                        default:
                                            hk2 hk2Var3 = this.b;
                                            hk2Var3.getMessagesController().k5(hk2Var3.Q, hk2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !hk2Var3.s, hk2Var3, false, false, null, null, null);
                                            hk2Var3.H0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        K2.b(2131232123, qo6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final hk2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                hk2 hk2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        hk2Var.r0(j5);
                                        return;
                                    case 1:
                                        hk2 hk2Var2 = this.b;
                                        hk2Var2.r0(j5);
                                        hk2Var2.getMessagesController().k(hk2Var2.Q, hk2Var2.getMessagesController().b2(Long.valueOf(j5)), null, hk2Var2, false, null, null);
                                        return;
                                    case 2:
                                        hk2Var.r0(j5);
                                        return;
                                    default:
                                        hk2 hk2Var3 = this.b;
                                        hk2Var3.getMessagesController().k5(hk2Var3.Q, hk2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !hk2Var3.s, hk2Var3, false, false, null, null, null);
                                        hk2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 1 && yg2.w(4, this.n) && z2) {
                        if (!this.n.creator && (tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            b = 3;
                        } else {
                            b = 3;
                            K2.b(2131232064, qo6.M0(2131751227, "EditAdminRights"), new un7(this, j2, tL_chatAdminRights3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232343, qo6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final hk2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = b;
                                hk2 hk2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        hk2Var.r0(j5);
                                        return;
                                    case 1:
                                        hk2 hk2Var2 = this.b;
                                        hk2Var2.r0(j5);
                                        hk2Var2.getMessagesController().k(hk2Var2.Q, hk2Var2.getMessagesController().b2(Long.valueOf(j5)), null, hk2Var2, false, null, null);
                                        return;
                                    case 2:
                                        hk2Var.r0(j5);
                                        return;
                                    default:
                                        hk2 hk2Var3 = this.b;
                                        hk2Var3.getMessagesController().k5(hk2Var3.Q, hk2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !hk2Var3.s, hk2Var3, false, false, null, null, null);
                                        hk2Var3.H0(j5);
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

    public final void r0(long j) {
        if (this.w) {
            ?? tLMethod = new TLMethod();
            tLMethod.participant = getMessagesController().n1(j);
            tLMethod.community = getMessagesController().j1(this.Q);
            tLMethod.unban = true;
            getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new hc2(this, (byte) 3));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.participant = getMessagesController().n1(j);
        tLMethod2.channel = getMessagesController().j1(this.Q);
        tLMethod2.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tLMethod2, new sg(this, (byte) 14));
    }

    public final int t0() {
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

    public final int u0() {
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
        if (chat.megagroup && !chat.gigagroup && yg2.y(13, chat)) {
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
