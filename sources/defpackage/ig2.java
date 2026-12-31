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
public final class ig2 extends e implements ss7 {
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
    public zm4 F1;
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
    public final bm6 N;
    public int N0;
    public final bm6 O;
    public int O0;
    public final bm6 P;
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
    public eg2 a;
    public int a0;
    public int a1;
    public r5b b;
    public int b0;
    public int b1;
    public pv c;
    public int c0;
    public int c1;
    public wf2 d;
    public int d0;
    public int d1;
    public hg2 e;
    public int e0;
    public int e1;
    public woa f;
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
    public iqb n;
    public int n0;
    public int n1;
    public int o0;
    public boolean o1;
    public int p0;
    public bg2 p1;
    public int q0;
    public final boolean q1;
    public lqb r;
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

    public ig2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new bm6();
        this.O = new bm6();
        this.P = new bm6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt("type");
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        iqb O0 = getMessagesController().O0(Long.valueOf(this.Q));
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
        this.y = gd2.D(this.H);
        boolean Y = gd2.Y(this.n);
        this.w = Y;
        if (gd2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = gd2.c0(this.n);
        iqb iqbVar = this.n;
        if (iqbVar != null) {
            boolean z9 = iqbVar.signatures;
            this.y1 = z9;
            this.w1 = z9;
            boolean z10 = iqbVar.signature_profiles;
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

    public final void A0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = gg7.w1(this.currentAccount).O0(Long.valueOf(j));
            F0();
        }
    }

    public final void B0() {
        lqb lqbVar;
        rsb rsbVar;
        if (!this.T) {
            int i = 0;
            this.M = false;
            this.L = false;
            boolean z = this.w;
            int i2 = this.R;
            bm6 bm6Var = this.O;
            ArrayList arrayList = this.J;
            bm6 bm6Var2 = this.P;
            ArrayList arrayList2 = this.K;
            bm6 bm6Var3 = this.N;
            ArrayList arrayList3 = this.I;
            if (z && i2 == 2) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                bm6Var3.b();
                bm6Var2.b();
                bm6Var.b();
                HashMap hashMap = uv2.r(this.currentAccount).k0;
                ArrayList arrayList4 = uv2.r(this.currentAccount).l0;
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
                        arrayList3.add(getMessagesController().b2(Long.valueOf(((jub) obj2).user_id)));
                    }
                }
                N0();
                eg2 eg2Var = this.a;
                if (eg2Var != null) {
                    eg2Var.f();
                }
            } else if (!gd2.T(this.n)) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                bm6Var3.b();
                bm6Var2.b();
                bm6Var.b();
                if (i2 == 1) {
                    lqb lqbVar2 = this.r;
                    if (lqbVar2 != null && (rsbVar = lqbVar2.participants) != null) {
                        int size3 = rsbVar.participants.size();
                        while (i < size3) {
                            ksb ksbVar = this.r.participants.participants.get(i);
                            if ((ksbVar instanceof osb) || (ksbVar instanceof msb)) {
                                arrayList3.add(ksbVar);
                            }
                            bm6Var3.k(ksbVar.user_id, ksbVar);
                            i++;
                        }
                    }
                } else if (i2 == 2 && (lqbVar = this.r) != null && lqbVar.participants != null) {
                    long j = getUserConfig().n;
                    int size4 = this.r.participants.participants.size();
                    while (i < size4) {
                        ksb ksbVar2 = this.r.participants.participants.get(i);
                        int i5 = this.h1;
                        if (i5 == 0 || ksbVar2.user_id != j) {
                            if (i5 == 1) {
                                if (getContactsController().x(ksbVar2.user_id)) {
                                    arrayList2.add(ksbVar2);
                                    bm6Var2.k(ksbVar2.user_id, ksbVar2);
                                } else if (!iif.z(getMessagesController().b2(Long.valueOf(ksbVar2.user_id)))) {
                                    arrayList3.add(ksbVar2);
                                    bm6Var3.k(ksbVar2.user_id, ksbVar2);
                                }
                            } else if (getContactsController().x(ksbVar2.user_id)) {
                                arrayList2.add(ksbVar2);
                                bm6Var2.k(ksbVar2.user_id, ksbVar2);
                            } else {
                                s8d b2 = getMessagesController().b2(Long.valueOf(ksbVar2.user_id));
                                if (b2 != null && b2.bot) {
                                    arrayList.add(ksbVar2);
                                    bm6Var.k(ksbVar2.user_id, ksbVar2);
                                } else {
                                    arrayList3.add(ksbVar2);
                                    bm6Var3.k(ksbVar2.user_id, ksbVar2);
                                }
                            }
                        }
                        i++;
                    }
                }
                eg2 eg2Var2 = this.a;
                if (eg2Var2 != null) {
                    eg2Var2.f();
                }
                N0();
                eg2 eg2Var3 = this.a;
                if (eg2Var3 != null) {
                    eg2Var3.f();
                }
            } else {
                this.T = true;
                r5b r5bVar = this.b;
                if (r5bVar != null) {
                    r5bVar.e(true, false);
                }
                eg2 eg2Var4 = this.a;
                if (eg2Var4 != null) {
                    eg2Var4.f();
                }
                ArrayList C0 = C0();
                ArrayList arrayList6 = new ArrayList();
                qo1 qo1Var = new qo1(this, C0, arrayList6, (byte) 21);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < C0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) C0.get(i6), new kv0(arrayList6, i6, atomicInteger, C0, qo1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList C0() {
        iqb iqbVar;
        ?? tLMethod = new TLMethod();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tLMethod);
        tLMethod.channel = getMessagesController().j1(this.Q);
        int i = this.R;
        if (i == 0) {
            tLMethod.filter = new dqb((byte) 2);
        } else if (i == 1) {
            tLMethod.filter = new dqb((byte) 0);
        } else if (i == 2) {
            lqb lqbVar = this.r;
            if (lqbVar != null && lqbVar.participants_count <= 200 && (iqbVar = this.n) != null && iqbVar.megagroup) {
                tLMethod.filter = new dqb((byte) 3);
            } else {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (!z) {
                        this.n1 = 2;
                        tLMethod.filter = new TLObject();
                        this.M = true;
                        arrayList.addAll(C0());
                    } else {
                        tLMethod.filter = new dqb((byte) 3);
                    }
                } else if (!z) {
                    this.n1 = 3;
                    tLMethod.filter = new TLObject();
                    this.M = true;
                    arrayList.addAll(C0());
                } else if (!this.L) {
                    tLMethod.filter = new TLObject();
                    this.L = true;
                    arrayList.addAll(C0());
                } else {
                    tLMethod.filter = new dqb((byte) 3);
                }
            }
        } else if (i == 3) {
            tLMethod.filter = new dqb((byte) 1);
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        return arrayList;
    }

    public final void D0(s8d s8dVar) {
        int i;
        bm6 bm6Var;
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
        undoView.m(j, s8dVar, i);
        this.n.creator = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            bm6Var = this.N;
            arrayList = this.I;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                bm6Var = this.P;
                arrayList = this.K;
            } else if (i2 == 1) {
                bm6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) bm6Var.f(s8dVar.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                ?? tLObject2 = new TLObject();
                tL_channelParticipantCreator.peer = tLObject2;
                long j2 = s8dVar.id;
                tLObject2.user_id = j2;
                bm6Var.k(j2, tL_channelParticipantCreator);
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
            TLObject tLObject3 = (TLObject) bm6Var.f(e);
            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                ?? tLObject4 = new TLObject();
                tL_channelParticipantAdmin.peer = tLObject4;
                tLObject4.user_id = e;
                tL_channelParticipantAdmin.self = true;
                tL_channelParticipantAdmin.inviter_id = e;
                tL_channelParticipantAdmin.promoted_by = e;
                tL_channelParticipantAdmin.date = (int) (System.currentTimeMillis() / 1000);
                ?? tLObject5 = new TLObject();
                tL_channelParticipantAdmin.admin_rights = tLObject5;
                tLObject5.add_admins = true;
                tLObject5.manage_ranks = true;
                tLObject5.pin_messages = true;
                tLObject5.manage_topics = true;
                tLObject5.invite_users = true;
                tLObject5.ban_users = true;
                tLObject5.delete_messages = true;
                tLObject5.edit_messages = true;
                tLObject5.post_messages = true;
                tLObject5.change_info = true;
                if (!z2) {
                    tLObject5.manage_call = true;
                }
                bm6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject3);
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
            ?? tLObject6 = new TLObject();
            tL_channelParticipantCreator2.peer = tLObject6;
            long j3 = s8dVar.id;
            tLObject6.user_id = j3;
            bm6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            N0();
        }
        this.a.f();
        bg2 bg2Var = this.p1;
        if (bg2Var != null) {
            bg2Var.a(s8dVar);
        }
    }

    public final void E0(long j, TLObject tLObject, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, int i, boolean z2) {
        boolean z3;
        long j2 = this.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.H;
        if (tLObject == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        ce2 ce2Var = new ce2(j, j2, jqbVar, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        ce2Var.b1 = new tf2(this, tLObject, j, z2);
        presentFragment(ce2Var, z2);
    }

    public final void F0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.F0():void");
    }

    public final void H0(long j) {
        bm6 bm6Var;
        ArrayList arrayList;
        lqb lqbVar;
        cg2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                bm6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                bm6Var = this.O;
                arrayList = this.J;
            } else {
                bm6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) bm6Var.f(j);
            if (tLObject != null) {
                bm6Var.l(j);
                arrayList.remove(tLObject);
                if (this.R == 0 && (lqbVar = this.r) != null) {
                    lqbVar.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            L0(I0);
        }
        vb9 adapter = this.c.getAdapter();
        hg2 hg2Var = this.e;
        if (adapter == hg2Var) {
            sz9 sz9Var = hg2Var.h;
            Object f = sz9Var.f.f(j);
            if (f != null) {
                sz9Var.e.remove(f);
            }
            Object f2 = sz9Var.h.f(j);
            if (f2 != null) {
                sz9Var.g.remove(f2);
            }
            Object f3 = hg2Var.e.f(j);
            if (f3 != null) {
                hg2Var.d.remove(f3);
            }
            hg2Var.f();
        }
    }

    public final cg2 I0() {
        cg2 cg2Var = new cg2(this);
        cg2Var.a = this.g1;
        cg2Var.h = this.a1;
        cg2Var.i = this.b1;
        cg2Var.k.clear();
        cg2Var.k.addAll(this.J);
        cg2Var.g = this.Y0;
        cg2Var.f = this.X0;
        cg2Var.l.clear();
        cg2Var.l.addAll(this.K);
        cg2Var.d = this.H0;
        cg2Var.e = this.I0;
        cg2Var.j.clear();
        cg2Var.j.addAll(this.I);
        cg2Var.e(cg2Var.b);
        return cg2Var;
    }

    public final void J0(lqb lqbVar) {
        boolean z;
        long j;
        this.r = lqbVar;
        if (lqbVar != null) {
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
            iqb O0 = getMessagesController().O0(Long.valueOf(this.Q));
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
            long k = Utilities.k(j, getMessagesController().r4.Z1.f(), 1L);
            this.D1 = k;
            this.C1 = k;
        }
    }

    public final void K0(int i) {
        if (!this.isPaused && this.E1) {
            if (this.c.getAdapter() != this.a || !this.U) {
                zm4 zm4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof zm4) {
                        zm4Var = childAt;
                    }
                }
                if (zm4Var != null) {
                    this.c.removeView(zm4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new v32(this, zm4Var, i, (byte) 1));
            }
        }
    }

    public final void L0(cg2 cg2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        cg2Var.e(cg2Var.c);
        f48.a(cg2Var, true).c(this.a);
        pv pvVar = this.c;
        if (pvVar != null && this.d != null && pvVar.getChildCount() > 0) {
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

    public final void M0(TLRPC.ChannelParticipant channelParticipant, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        bm6 bm6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                bm6Var = this.P;
            } else if (i == 1) {
                bm6Var = this.O;
            } else {
                bm6Var = this.N;
            }
            TLObject tLObject = (TLObject) bm6Var.f(z77.G1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = jqbVar;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void N0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.N0():void");
    }

    public final void O0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.h6, false);
                if (v0 != this.H1 || v02 != this.I1) {
                    this.H1 = v0;
                    this.I1 = v02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            pv pvVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = pvVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = pvVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = pvVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.c.getChildAt(i2);
                            } else {
                                pv pvVar2 = this.c;
                                if (i == 1) {
                                    R = pvVar2.Z(i2);
                                } else if (i == 2) {
                                    R = pvVar2.S(i2);
                                } else {
                                    R = pvVar2.R(i2);
                                }
                            }
                            if (R instanceof nn6) {
                                ((nn6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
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
            this.simpleActionBar.setTitle(rf6.M0(2131752262, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(rf6.M0(2131752389, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(rf6.M0(2131752454, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                poa poaVar = this.simpleActionBar;
                if (this.s) {
                    poaVar.setTitle(rf6.M0(2131752214, null));
                } else {
                    poaVar.setTitle(rf6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(rf6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(rf6.M0(2131752388, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(rf6.M0(2131752470, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 29));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && gd2.V(this.n) && gd2.N(this.n)) {
                this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
            }
        } else {
            this.e = new hg2(this, context);
            woa a = this.simpleActionBar.E().a(0, 2131232517);
            a.O();
            a.H0 = new n30(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.U) {
                a.setVisibility(8);
            }
            woa woaVar = this.f;
            if (i3 == 3) {
                woaVar.setSearchFieldHint(rf6.M0(2131752232, "ChannelSearchException"));
            } else {
                woaVar.setSearchFieldHint(rf6.M0(2131745365, "Search"));
            }
            if (!gd2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        zm4 zm4Var = new zm4(context, null);
        this.F1 = zm4Var;
        zm4Var.setViewType(6);
        zm4 zm4Var2 = this.F1;
        zm4Var2.x = false;
        zm4Var2.setUseHeaderOffset(false);
        zm4 zm4Var3 = this.F1;
        int i4 = ave.A8;
        int i5 = ave.c6;
        zm4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.F1, g2i.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, g2i.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        r5b r5bVar = new r5b(context, frameLayout2, 1, null);
        this.b = r5bVar;
        r5bVar.d.setText(rf6.M0(2131747703, null));
        this.b.e.setText(rf6.M0(2131745336, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        pv pvVar = new pv((byte) 13, context, this);
        this.c = pvVar;
        pvVar.z1();
        this.c.setSectionsDrawBackground(true);
        pv pvVar2 = this.c;
        wf2 wf2Var = new wf2(this, (byte) 0);
        this.d = wf2Var;
        pvVar2.setLayoutManager(wf2Var);
        xf2 xf2Var = new xf2(this);
        xf2Var.n(420L);
        xf2Var.o(t43.h);
        xf2Var.C = false;
        xf2Var.m = false;
        this.c.setItemAnimator(xf2Var);
        pv pvVar3 = this.c;
        pvVar3.a2 = true;
        pvVar3.b2 = false;
        eg2 eg2Var = new eg2(this, context);
        this.a = eg2Var;
        pvVar3.setAdapter(eg2Var);
        pv pvVar4 = this.c;
        if (!rf6.a0) {
            i = 2;
        }
        pvVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, g2i.c(-1.0f, -1));
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.c.setOnItemClickListener(new lf2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new lf2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, (byte) 29));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        pv pvVar5 = this.c;
        pvVar5.a2 = false;
        pvVar5.b2 = false;
        if (this.q1) {
            this.f.H(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        boolean z2;
        long j;
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (lqbVar.id == this.Q) {
                if (!booleanValue || !gd2.T(this.n)) {
                    boolean z3 = true;
                    if (this.r != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.r = lqbVar;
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
                        iqb O0 = getMessagesController().O0(Long.valueOf(this.Q));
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
                        long k = Utilities.k(j, getMessagesController().r4.Z1.f(), 1L);
                        this.D1 = k;
                        this.C1 = k;
                    }
                    pm.h3(new jf2(this, (byte) 0));
                }
            }
        } else if (i == ws7.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && fo5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 2);
        arrayList.add(new dwe(this.c, 16, new Class[]{xi5.class, nn6.class, kn6.class, ure.class, pte.class, fqa.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.c, 0, new Class[]{ure.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.O6));
        arrayList.add(new dwe(this.c, 0, new Class[]{ure.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.P6));
        int i = ave.s6;
        arrayList.add(new dwe(this.c, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, i));
        arrayList.add(new dwe(this.c, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        arrayList.add(new dwe(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.o0(boolean):boolean");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return o0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ws7.V);
        getNotificationCenter().b(this, ws7.A1);
        B0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.V);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        eg2 eg2Var = this.a;
        if (eg2Var != null) {
            eg2Var.f();
        }
        r5b r5bVar = this.b;
        if (r5bVar != null) {
            r5bVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (!z2 && this.q1) {
                this.f.getSearchField().requestFocus();
                pm.J3(this.f.getSearchField());
                this.f.setVisibility(8);
            }
        }
    }

    public final boolean p0(TLObject tLObject, boolean z, View view) {
        int i;
        long j;
        String str;
        boolean z2;
        jqb jqbVar;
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
                j3 = z77.G1(channelParticipant.peer);
                z2 = channelParticipant.can_edit;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = channelParticipant.banned_rights;
                jqbVar = channelParticipant.admin_rights;
                i2 = channelParticipant.date;
                str2 = channelParticipant.rank;
                j = 0;
                tL_chatBannedRights = tL_chatBannedRights2;
            } else if (tLObject instanceof ksb) {
                ksb ksbVar = (ksb) tLObject;
                j3 = ksbVar.user_id;
                i2 = ksbVar.date;
                z2 = gd2.w(4, this.n);
                str2 = "";
                j = 0;
                tL_chatBannedRights = null;
                jqbVar = null;
            } else {
                j = 0;
                str = null;
                z2 = false;
                jqbVar = null;
                i2 = 0;
                j2 = 0;
                tL_chatBannedRights = null;
                i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i3 == 0 && j2 != getUserConfig().e()) {
                    boolean z11 = this.s;
                    int i7 = this.R;
                    if (i7 == 2) {
                        s8d b2 = getMessagesController().b2(Long.valueOf(j2));
                        if (gd2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof lsb) || z2)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z12 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                        if ((!z12 && !(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof osb) && !(tLObject instanceof msb)) || z2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z12 && !(tLObject instanceof msb)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (gd2.w(2, this.n) && z5 && !z11 && gd2.T(this.n) && !this.n.gigagroup) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i == 0) {
                            z4 &= !iif.z(b2);
                        }
                        if (!z4) {
                            z8 = z7;
                            if (!gd2.w(2, this.n) || !z5) {
                                z9 = false;
                                if (z && z9) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z13 = z4;
                                    jqb jqbVar2 = jqbVar;
                                    boolean z14 = z8;
                                    boolean z15 = z6;
                                    wf wfVar = new wf(this, j2, i8, tLObject, jqbVar2, tL_chatBannedRights3, str, z5);
                                    long j4 = j2;
                                    wx5 K = wx5.K(this, view);
                                    K.Z(this.c.c1(view, false));
                                    if (z15) {
                                        i5 = 2131751227;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745070;
                                    }
                                    K.l(2131232064, rf6.M0(i5, str4), new p92(wfVar, (byte) 5), z13);
                                    K.l(2131232291, rf6.M0(2131752483, "ChangePermissions"), new wo1(this, tLObject, b2, wfVar, (byte) 10), z14);
                                    if (gd2.w(2, this.n) && z5) {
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
                                    K.m(2131232343, new bf2(this, b2, j4, (byte) 19), rf6.M0(i6, str5), z10, true);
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
                    jqb jqbVar3 = jqbVar;
                    wx5 K2 = wx5.K(this, view);
                    if (i7 == 3 && gd2.w(2, this.n)) {
                        K2.b(2131232291, rf6.M0(2131752345, null), new fd7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232123, rf6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final ig2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                ig2 ig2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        ig2Var.q0(j5);
                                        return;
                                    case 1:
                                        ig2 ig2Var2 = this.b;
                                        ig2Var2.q0(j5);
                                        ig2Var2.getMessagesController().k(ig2Var2.Q, ig2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ig2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ig2Var.q0(j5);
                                        return;
                                    default:
                                        ig2 ig2Var3 = this.b;
                                        ig2Var3.getMessagesController().i5(ig2Var3.Q, ig2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLObject(), "", !ig2Var3.s, ig2Var3, false, false, null, null, null);
                                        ig2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && gd2.w(2, this.n)) {
                        if (gd2.w(3, this.n) && i3 > 0 && !gd2.Y(this.n)) {
                            if (z11) {
                                i4 = 2131752467;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752465;
                            }
                            K2.b(2131232114, rf6.M0(i4, str3), new Runnable(this) {
                                public final ig2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b3 = r4;
                                    ig2 ig2Var = this.b;
                                    long j5 = j2;
                                    switch (b3) {
                                        case 0:
                                            ig2Var.q0(j5);
                                            return;
                                        case 1:
                                            ig2 ig2Var2 = this.b;
                                            ig2Var2.q0(j5);
                                            ig2Var2.getMessagesController().k(ig2Var2.Q, ig2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ig2Var2, false, null, null);
                                            return;
                                        case 2:
                                            ig2Var.q0(j5);
                                            return;
                                        default:
                                            ig2 ig2Var3 = this.b;
                                            ig2Var3.getMessagesController().i5(ig2Var3.Q, ig2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLObject(), "", !ig2Var3.s, ig2Var3, false, false, null, null, null);
                                            ig2Var3.H0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        K2.b(2131232123, rf6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final ig2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                ig2 ig2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        ig2Var.q0(j5);
                                        return;
                                    case 1:
                                        ig2 ig2Var2 = this.b;
                                        ig2Var2.q0(j5);
                                        ig2Var2.getMessagesController().k(ig2Var2.Q, ig2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ig2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ig2Var.q0(j5);
                                        return;
                                    default:
                                        ig2 ig2Var3 = this.b;
                                        ig2Var3.getMessagesController().i5(ig2Var3.Q, ig2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLObject(), "", !ig2Var3.s, ig2Var3, false, false, null, null, null);
                                        ig2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 1 && gd2.w(4, this.n) && z2) {
                        if (!this.n.creator && (tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            b = 3;
                        } else {
                            b = 3;
                            K2.b(2131232064, rf6.M0(2131751227, "EditAdminRights"), new fd7(this, j2, jqbVar3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232343, rf6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final ig2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = b;
                                ig2 ig2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        ig2Var.q0(j5);
                                        return;
                                    case 1:
                                        ig2 ig2Var2 = this.b;
                                        ig2Var2.q0(j5);
                                        ig2Var2.getMessagesController().k(ig2Var2.Q, ig2Var2.getMessagesController().b2(Long.valueOf(j5)), null, ig2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ig2Var.q0(j5);
                                        return;
                                    default:
                                        ig2 ig2Var3 = this.b;
                                        ig2Var3.getMessagesController().i5(ig2Var3.Q, ig2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLObject(), "", !ig2Var3.s, ig2Var3, false, false, null, null, null);
                                        ig2Var3.H0(j5);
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
            ?? tLMethod = new TLMethod();
            tLMethod.participant = getMessagesController().n1(j);
            tLMethod.community = getMessagesController().j1(this.Q);
            tLMethod.unban = true;
            getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new z82(this, (byte) 3));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.participant = getMessagesController().n1(j);
        tLMethod2.channel = getMessagesController().j1(this.Q);
        tLMethod2.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tLMethod2, new hg(this, (byte) 14));
    }

    public final int s0() {
        lqb lqbVar = this.r;
        if (lqbVar != null) {
            int i = lqbVar.slowmode_seconds;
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
        ArrayList<ksb> arrayList;
        lqb lqbVar = this.r;
        if (lqbVar == null) {
            return 0;
        }
        int i = lqbVar.participants_count;
        rsb rsbVar = lqbVar.participants;
        if (rsbVar != null && (arrayList = rsbVar.participants) != null) {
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
        lqb lqbVar = this.r;
        if (lqbVar != null) {
            int i = lqbVar.boosts_unrestrict;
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
        iqb iqbVar = this.n;
        if (iqbVar.megagroup && !iqbVar.gigagroup && gd2.y(13, iqbVar)) {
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

    public final void z0(int r34, android.view.View r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.z0(int, android.view.View):void");
    }
}
