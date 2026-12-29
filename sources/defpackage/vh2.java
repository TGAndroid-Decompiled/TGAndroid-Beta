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
public final class vh2 extends e implements ax7 {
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
    public lp4 F1;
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
    public final sp6 N;
    public int N0;
    public final sp6 O;
    public int O0;
    public final sp6 P;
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
    public rh2 a;
    public int a0;
    public int a1;
    public scb b;
    public int b0;
    public int b1;
    public ov c;
    public int c0;
    public int c1;
    public jh2 d;
    public int d0;
    public int d1;
    public uh2 e;
    public int e0;
    public int e1;
    public nva f;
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
    public bxb n;
    public int n0;
    public int n1;
    public int o0;
    public boolean o1;
    public int p0;
    public oh2 p1;
    public int q0;
    public final boolean q1;
    public dxb r;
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

    public vh2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new sp6();
        this.O = new sp6();
        this.P = new sp6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt("type");
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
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
        this.y = qe2.D(this.H);
        boolean Y = qe2.Y(this.n);
        this.w = Y;
        if (qe2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = qe2.c0(this.n);
        bxb bxbVar = this.n;
        if (bxbVar != null) {
            boolean z9 = bxbVar.signatures;
            this.y1 = z9;
            this.w1 = z9;
            boolean z10 = bxbVar.signature_profiles;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.A0(int, android.view.View):void");
    }

    public final void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = mk7.w1(this.currentAccount).O0(Long.valueOf(j));
            G0();
        }
    }

    public final void C0() {
        dxb dxbVar;
        tyb tybVar;
        if (!this.T) {
            int i = 0;
            this.M = false;
            this.L = false;
            boolean z = this.w;
            int i2 = this.R;
            sp6 sp6Var = this.O;
            ArrayList arrayList = this.J;
            sp6 sp6Var2 = this.P;
            ArrayList arrayList2 = this.K;
            sp6 sp6Var3 = this.N;
            ArrayList arrayList3 = this.I;
            if (z && i2 == 2) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                sp6Var3.b();
                sp6Var2.b();
                sp6Var.b();
                HashMap hashMap = jx2.r(this.currentAccount).k0;
                ArrayList arrayList4 = jx2.r(this.currentAccount).l0;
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
                        arrayList3.add(getMessagesController().b2(Long.valueOf(((zzb) obj2).user_id)));
                    }
                }
                N0();
                rh2 rh2Var = this.a;
                if (rh2Var != null) {
                    rh2Var.f();
                }
            } else if (!qe2.T(this.n)) {
                this.T = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                sp6Var3.b();
                sp6Var2.b();
                sp6Var.b();
                if (i2 == 1) {
                    dxb dxbVar2 = this.r;
                    if (dxbVar2 != null && (tybVar = dxbVar2.participants) != null) {
                        int size3 = tybVar.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            sp6Var3.k(chatParticipant.user_id, chatParticipant);
                            i++;
                        }
                    }
                } else if (i2 == 2 && (dxbVar = this.r) != null && dxbVar.participants != null) {
                    long j = getUserConfig().n;
                    int size4 = this.r.participants.participants.size();
                    while (i < size4) {
                        TLRPC.ChatParticipant chatParticipant2 = this.r.participants.participants.get(i);
                        int i5 = this.h1;
                        if (i5 == 0 || chatParticipant2.user_id != j) {
                            if (i5 == 1) {
                                if (getContactsController().x(chatParticipant2.user_id)) {
                                    arrayList2.add(chatParticipant2);
                                    sp6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!faf.z(getMessagesController().b2(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    sp6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                sp6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                k2d b2 = getMessagesController().b2(Long.valueOf(chatParticipant2.user_id));
                                if (b2 != null && b2.bot) {
                                    arrayList.add(chatParticipant2);
                                    sp6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    sp6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                rh2 rh2Var2 = this.a;
                if (rh2Var2 != null) {
                    rh2Var2.f();
                }
                N0();
                rh2 rh2Var3 = this.a;
                if (rh2Var3 != null) {
                    rh2Var3.f();
                }
            } else {
                this.T = true;
                scb scbVar = this.b;
                if (scbVar != null) {
                    scbVar.e(true, false);
                }
                rh2 rh2Var4 = this.a;
                if (rh2Var4 != null) {
                    rh2Var4.f();
                }
                ArrayList D0 = D0();
                ArrayList arrayList6 = new ArrayList();
                ip1 ip1Var = new ip1(this, D0, arrayList6, (byte) 21);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < D0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) D0.get(i6), new vv0(arrayList6, i6, atomicInteger, D0, ip1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList D0() {
        bxb bxbVar;
        ?? tLMethod = new TLMethod();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tLMethod);
        tLMethod.channel = getMessagesController().j1(this.Q);
        int i = this.R;
        if (i == 0) {
            tLMethod.filter = new wwb((byte) 2);
        } else if (i == 1) {
            tLMethod.filter = new wwb((byte) 0);
        } else if (i == 2) {
            dxb dxbVar = this.r;
            if (dxbVar != null && dxbVar.participants_count <= 200 && (bxbVar = this.n) != null && bxbVar.megagroup) {
                tLMethod.filter = new wwb((byte) 3);
            } else {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (!z) {
                        this.n1 = 2;
                        tLMethod.filter = new TLObject();
                        this.M = true;
                        arrayList.addAll(D0());
                    } else {
                        tLMethod.filter = new wwb((byte) 3);
                    }
                } else if (!z) {
                    this.n1 = 3;
                    tLMethod.filter = new TLObject();
                    this.M = true;
                    arrayList.addAll(D0());
                } else if (!this.L) {
                    tLMethod.filter = new TLObject();
                    this.L = true;
                    arrayList.addAll(D0());
                } else {
                    tLMethod.filter = new wwb((byte) 3);
                }
            }
        } else if (i == 3) {
            tLMethod.filter = new wwb((byte) 1);
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        return arrayList;
    }

    public final void E0(k2d k2dVar) {
        int i;
        sp6 sp6Var;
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
        undoView.m(j, k2dVar, i);
        this.n.creator = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            sp6Var = this.N;
            arrayList = this.I;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                sp6Var = this.P;
                arrayList = this.K;
            } else if (i2 == 1) {
                sp6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) sp6Var.f(k2dVar.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                ?? tLObject2 = new TLObject();
                tL_channelParticipantCreator.peer = tLObject2;
                long j2 = k2dVar.id;
                tLObject2.user_id = j2;
                sp6Var.k(j2, tL_channelParticipantCreator);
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
            TLObject tLObject3 = (TLObject) sp6Var.f(e);
            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                ?? tLObject4 = new TLObject();
                tL_channelParticipantAdmin.peer = tLObject4;
                tLObject4.user_id = e;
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
                sp6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject3);
                if (indexOf2 >= 0) {
                    arrayList.set(indexOf2, tL_channelParticipantAdmin);
                }
            } else {
                z4 = z;
            }
            if (z4) {
                Collections.sort(arrayList, new ua((byte) 27));
            }
            i2++;
        }
        if (!z3) {
            TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator2 = new TLRPC.TL_channelParticipantCreator();
            ?? tLObject5 = new TLObject();
            tL_channelParticipantCreator2.peer = tLObject5;
            long j3 = k2dVar.id;
            tLObject5.user_id = j3;
            sp6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new ua((byte) 26));
            N0();
        }
        this.a.f();
        oh2 oh2Var = this.p1;
        if (oh2Var != null) {
            oh2Var.a(k2dVar);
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
        mf2 mf2Var = new mf2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        mf2Var.b1 = new gh2(this, tLObject, j, z2);
        presentFragment(mf2Var, z2);
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.G0():void");
    }

    public final void H0(long j) {
        sp6 sp6Var;
        ArrayList arrayList;
        dxb dxbVar;
        ph2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                sp6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                sp6Var = this.O;
                arrayList = this.J;
            } else {
                sp6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) sp6Var.f(j);
            if (tLObject != null) {
                sp6Var.l(j);
                arrayList.remove(tLObject);
                if (this.R == 0 && (dxbVar = this.r) != null) {
                    dxbVar.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            L0(I0);
        }
        gh9 adapter = this.c.getAdapter();
        uh2 uh2Var = this.e;
        if (adapter == uh2Var) {
            q5a q5aVar = uh2Var.h;
            Object f = q5aVar.f.f(j);
            if (f != null) {
                q5aVar.e.remove(f);
            }
            Object f2 = q5aVar.h.f(j);
            if (f2 != null) {
                q5aVar.g.remove(f2);
            }
            Object f3 = uh2Var.e.f(j);
            if (f3 != null) {
                uh2Var.d.remove(f3);
            }
            uh2Var.f();
        }
    }

    public final ph2 I0() {
        ph2 ph2Var = new ph2(this);
        ph2Var.a = this.g1;
        ph2Var.h = this.a1;
        ph2Var.i = this.b1;
        ph2Var.k.clear();
        ph2Var.k.addAll(this.J);
        ph2Var.g = this.Y0;
        ph2Var.f = this.X0;
        ph2Var.l.clear();
        ph2Var.l.addAll(this.K);
        ph2Var.d = this.H0;
        ph2Var.e = this.I0;
        ph2Var.j.clear();
        ph2Var.j.addAll(this.I);
        ph2Var.e(ph2Var.b);
        return ph2Var;
    }

    public final void J0(dxb dxbVar) {
        boolean z;
        long j;
        this.r = dxbVar;
        if (dxbVar != null) {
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
            bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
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
                lp4 lp4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof lp4) {
                        lp4Var = childAt;
                    }
                }
                if (lp4Var != null) {
                    this.c.removeView(lp4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new z42(this, lp4Var, i, (byte) 1));
            }
        }
    }

    public final void L0(ph2 ph2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        ph2Var.e(ph2Var.c);
        p88.a(ph2Var, true).c(this.a);
        ov ovVar = this.c;
        if (ovVar != null && this.d != null && ovVar.getChildCount() > 0) {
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
        sp6 sp6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                sp6Var = this.P;
            } else if (i == 1) {
                sp6Var = this.O;
            } else {
                sp6Var = this.N;
            }
            TLObject tLObject = (TLObject) sp6Var.f(dc7.G1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void N0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.N0():void");
    }

    public final void O0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.h6, false);
                if (v0 != this.H1 || v02 != this.I1) {
                    this.H1 = v0;
                    this.I1 = v02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            ov ovVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = ovVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ovVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ovVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.c.getChildAt(i2);
                            } else {
                                ov ovVar2 = this.c;
                                if (i == 1) {
                                    R = ovVar2.Z(i2);
                                } else if (i == 2) {
                                    R = ovVar2.S(i2);
                                } else {
                                    R = ovVar2.R(i2);
                                }
                            }
                            if (R instanceof fr6) {
                                ((fr6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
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
            this.simpleActionBar.setTitle(fj6.M0(2131752262, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131752389, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131752454, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                gva gvaVar = this.simpleActionBar;
                if (this.s) {
                    gvaVar.setTitle(fj6.M0(2131752214, null));
                } else {
                    gvaVar.setTitle(fj6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(fj6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(fj6.M0(2131752388, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(fj6.M0(2131752470, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 29));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && qe2.V(this.n) && qe2.N(this.n)) {
                this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
            }
        } else {
            this.e = new uh2(this, context);
            nva a = this.simpleActionBar.E().a(0, 2131232517);
            a.O();
            a.H0 = new s30(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.U) {
                a.setVisibility(8);
            }
            nva nvaVar = this.f;
            if (i3 == 3) {
                nvaVar.setSearchFieldHint(fj6.M0(2131752232, "ChannelSearchException"));
            } else {
                nvaVar.setSearchFieldHint(fj6.M0(2131745365, "Search"));
            }
            if (!qe2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        lp4 lp4Var = new lp4(context, null);
        this.F1 = lp4Var;
        lp4Var.setViewType(6);
        lp4 lp4Var2 = this.F1;
        lp4Var2.x = false;
        lp4Var2.setUseHeaderOffset(false);
        lp4 lp4Var3 = this.F1;
        int i4 = yle.A8;
        int i5 = yle.c6;
        lp4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.F1, euh.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, euh.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        scb scbVar = new scb(context, frameLayout2, 1, null);
        this.b = scbVar;
        scbVar.d.setText(fj6.M0(2131747703, null));
        this.b.e.setText(fj6.M0(2131745336, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        ov ovVar = new ov((byte) 13, context, this);
        this.c = ovVar;
        ovVar.z1();
        this.c.setSectionsDrawBackground(true);
        ov ovVar2 = this.c;
        jh2 jh2Var = new jh2(this, (byte) 0);
        this.d = jh2Var;
        ovVar2.setLayoutManager(jh2Var);
        kh2 kh2Var = new kh2(this);
        kh2Var.n(420L);
        kh2Var.o(i63.h);
        kh2Var.C = false;
        kh2Var.m = false;
        this.c.setItemAnimator(kh2Var);
        ov ovVar3 = this.c;
        ovVar3.a2 = true;
        ovVar3.b2 = false;
        rh2 rh2Var = new rh2(this, context);
        this.a = rh2Var;
        ovVar3.setAdapter(rh2Var);
        ov ovVar4 = this.c;
        if (!fj6.a0) {
            i = 2;
        }
        ovVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, euh.c(-1.0f, -1));
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.c.setOnItemClickListener(new yg2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new yg2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, (byte) 29));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        ov ovVar5 = this.c;
        ovVar5.a2 = false;
        ovVar5.b2 = false;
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
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (dxbVar.id == this.Q) {
                if (!booleanValue || !qe2.T(this.n)) {
                    boolean z3 = true;
                    if (this.r != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.r = dxbVar;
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
                        bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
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
                    nm.h3(new wg2(this, (byte) 0));
                }
            }
        } else if (i == ex7.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && lr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 2);
        arrayList.add(new cne(this.c, 16, new Class[]{bm5.class, fr6.class, br6.class, sie.class, nke.class, xwa.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.c, 0, new Class[]{sie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.O6));
        arrayList.add(new cne(this.c, 0, new Class[]{sie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.P6));
        int i = yle.s6;
        arrayList.add(new cne(this.c, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, zb2Var, i));
        arrayList.add(new cne(this.c, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        arrayList.add(new cne(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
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
        getNotificationCenter().b(this, ex7.V);
        getNotificationCenter().b(this, ex7.A1);
        C0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        getNotificationCenter().n(this, ex7.A1);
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
        nm.a3(getParentActivity(), this.classGuid);
        rh2 rh2Var = this.a;
        if (rh2Var != null) {
            rh2Var.f();
        }
        scb scbVar = this.b;
        if (scbVar != null) {
            scbVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (!z2 && this.q1) {
                this.f.getSearchField().requestFocus();
                nm.J3(this.f.getSearchField());
                this.f.setVisibility(8);
            }
        }
    }

    public final boolean p0(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.p0(boolean):boolean");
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
                j3 = dc7.G1(channelParticipant.peer);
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
                z2 = qe2.w(4, this.n);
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
                        k2d b2 = getMessagesController().b2(Long.valueOf(j2));
                        if (qe2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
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
                        if (qe2.w(2, this.n) && z5 && !z11 && qe2.T(this.n) && !this.n.gigagroup) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i == 0) {
                            z4 &= !faf.z(b2);
                        }
                        if (!z4) {
                            z8 = z7;
                            if (!qe2.w(2, this.n) || !z5) {
                                z9 = false;
                                if (z && z9) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z13 = z4;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                                    boolean z14 = z8;
                                    boolean z15 = z6;
                                    uf ufVar = new uf(this, j2, i8, tLObject, tL_chatAdminRights2, tL_chatBannedRights3, str, z5);
                                    long j4 = j2;
                                    h16 K = h16.K(this, view);
                                    K.Z(this.c.c1(view, false));
                                    if (z15) {
                                        i5 = 2131751227;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745070;
                                    }
                                    K.l(2131232064, fj6.M0(i5, str4), new wa2(ufVar, (byte) 5), z13);
                                    K.l(2131232291, fj6.M0(2131752483, "ChangePermissions"), new qp1(this, tLObject, b2, ufVar, (byte) 10), z14);
                                    if (qe2.w(2, this.n) && z5) {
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
                                    K.m(2131232343, new og2(this, b2, j4, (byte) 19), fj6.M0(i6, str5), z10, true);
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
                    h16 K2 = h16.K(this, view);
                    if (i7 == 3 && qe2.w(2, this.n)) {
                        K2.b(2131232291, fj6.M0(2131752345, null), new sh7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232123, fj6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final vh2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                vh2 vh2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        vh2Var.r0(j5);
                                        return;
                                    case 1:
                                        vh2 vh2Var2 = this.b;
                                        vh2Var2.r0(j5);
                                        vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j5)), null, vh2Var2, false, null, null);
                                        return;
                                    case 2:
                                        vh2Var.r0(j5);
                                        return;
                                    default:
                                        vh2 vh2Var3 = this.b;
                                        vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                        vh2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && qe2.w(2, this.n)) {
                        if (qe2.w(3, this.n) && i3 > 0 && !qe2.Y(this.n)) {
                            if (z11) {
                                i4 = 2131752467;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752465;
                            }
                            K2.b(2131232114, fj6.M0(i4, str3), new Runnable(this) {
                                public final vh2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b3 = r4;
                                    vh2 vh2Var = this.b;
                                    long j5 = j2;
                                    switch (b3) {
                                        case 0:
                                            vh2Var.r0(j5);
                                            return;
                                        case 1:
                                            vh2 vh2Var2 = this.b;
                                            vh2Var2.r0(j5);
                                            vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j5)), null, vh2Var2, false, null, null);
                                            return;
                                        case 2:
                                            vh2Var.r0(j5);
                                            return;
                                        default:
                                            vh2 vh2Var3 = this.b;
                                            vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                            vh2Var3.H0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        K2.b(2131232123, fj6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) {
                            public final vh2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = r4;
                                vh2 vh2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        vh2Var.r0(j5);
                                        return;
                                    case 1:
                                        vh2 vh2Var2 = this.b;
                                        vh2Var2.r0(j5);
                                        vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j5)), null, vh2Var2, false, null, null);
                                        return;
                                    case 2:
                                        vh2Var.r0(j5);
                                        return;
                                    default:
                                        vh2 vh2Var3 = this.b;
                                        vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                        vh2Var3.H0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 1 && qe2.w(4, this.n) && z2) {
                        if (!this.n.creator && (tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            b = 3;
                        } else {
                            b = 3;
                            K2.b(2131232064, fj6.M0(2131751227, "EditAdminRights"), new sh7(this, j2, tL_chatAdminRights3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232343, fj6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final vh2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b3 = b;
                                vh2 vh2Var = this.b;
                                long j5 = j2;
                                switch (b3) {
                                    case 0:
                                        vh2Var.r0(j5);
                                        return;
                                    case 1:
                                        vh2 vh2Var2 = this.b;
                                        vh2Var2.r0(j5);
                                        vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j5)), null, vh2Var2, false, null, null);
                                        return;
                                    case 2:
                                        vh2Var.r0(j5);
                                        return;
                                    default:
                                        vh2 vh2Var3 = this.b;
                                        vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                        vh2Var3.H0(j5);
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
            getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new ga2(this, (byte) 3));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.participant = getMessagesController().n1(j);
        tLMethod2.channel = getMessagesController().j1(this.Q);
        tLMethod2.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tLMethod2, new fg(this, (byte) 14));
    }

    public final int t0() {
        dxb dxbVar = this.r;
        if (dxbVar != null) {
            int i = dxbVar.slowmode_seconds;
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
        dxb dxbVar = this.r;
        if (dxbVar == null) {
            return 0;
        }
        int i = dxbVar.participants_count;
        tyb tybVar = dxbVar.participants;
        if (tybVar != null && (arrayList = tybVar.participants) != null) {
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
        dxb dxbVar = this.r;
        if (dxbVar != null) {
            int i = dxbVar.boosts_unrestrict;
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
        bxb bxbVar = this.n;
        if (bxbVar.megagroup && !bxbVar.gigagroup && qe2.y(13, bxbVar)) {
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
