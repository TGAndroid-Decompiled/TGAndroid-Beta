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
public final class ji2 extends e implements tw7 {
    public int A0;
    public long A1;
    public int B0;
    public boolean B1;
    public int C0;
    public po4 C1;
    public int D0;
    public RadialProgressView D1;
    public TLRPC.TL_chatBannedRights E;
    public int E0;
    public int E1;
    public final ArrayList F;
    public int F0;
    public int F1;
    public final ArrayList G;
    public int G0;
    public final ArrayList H;
    public int H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public int J0;
    public final kp6 K;
    public int K0;
    public final kp6 L;
    public int L0;
    public final kp6 M;
    public int M0;
    public long N;
    public int N0;
    public final int O;
    public int O0;
    public final boolean P;
    public int P0;
    public boolean Q;
    public int Q0;
    public boolean R;
    public int R0;
    public int S;
    public int S0;
    public int T;
    public int T0;
    public int U;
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
    public fi2 a;
    public int a0;
    public int a1;
    public teb b;
    public int b0;
    public int b1;
    public cv c;
    public int c0;
    public int c1;
    public wh2 d;
    public int d0;
    public int d1;
    public ii2 e;
    public int e0;
    public final int e1;
    public kxa f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public UndoView h;
    public int h0;
    public int h1;
    public int i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public int l0;
    public boolean l1;
    public int m0;
    public ci2 m1;
    public TLRPC.Chat n;
    public int n0;
    public final boolean n1;
    public int o0;
    public boolean o1;
    public int p0;
    public int p1;
    public int q0;
    public int q1;
    public TLRPC.ChatFull r;
    public int r0;
    public boolean r1;
    public final boolean s;
    public int s0;
    public int s1;
    public int t0;
    public final boolean t1;
    public int u0;
    public final boolean u1;
    public int v0;
    public boolean v1;
    public final boolean w;
    public boolean w0;
    public boolean w1;
    public final boolean x;
    public int x0;
    public boolean x1;
    public final String y;
    public int y0;
    public boolean y1;
    public int z0;
    public long z1;

    public ji2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.E = new TLRPC.TL_chatBannedRights();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.K = new kp6();
        this.L = new kp6();
        this.M = new kp6();
        this.z1 = 10L;
        this.A1 = 10L;
        this.N = this.arguments.getLong("chat_id");
        this.O = this.arguments.getInt("type");
        this.P = this.arguments.getBoolean("transfer");
        this.n1 = this.arguments.getBoolean("open_search");
        this.e1 = this.arguments.getInt("selectType");
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
        this.n = M0;
        boolean z = false;
        if (M0 != null && (tL_chatBannedRights = M0.default_banned_rights) != null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.E;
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
        this.y = bf2.D(this.E);
        boolean Y = bf2.Y(this.n);
        this.w = Y;
        if (bf2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = bf2.c0(this.n);
        TLRPC.Chat chat = this.n;
        if (chat != null) {
            boolean z9 = chat.signatures;
            this.v1 = z9;
            this.t1 = z9;
            boolean z10 = chat.signature_profiles;
            this.w1 = z10;
            this.u1 = z10;
        }
    }

    public static int k0(TLObject tLObject) {
        if (!(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_channelParticipantSelf)) {
            if (!(tLObject instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject instanceof TLRPC.TL_channelParticipant)) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static int n0(int i) {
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

    public static int p0(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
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
        kp6 kp6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        di2 B0 = B0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                kp6Var = this.M;
                arrayList = this.H;
            } else if (i == 1) {
                kp6Var = this.L;
                arrayList = this.G;
            } else {
                kp6Var = this.K;
                arrayList = this.F;
            }
            TLObject tLObject = (TLObject) kp6Var.f(j);
            if (tLObject != null) {
                kp6Var.l(j);
                arrayList.remove(tLObject);
                if (this.O == 0 && (chatFull = this.r) != null) {
                    chatFull.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            E0(B0);
        }
        gi9 adapter = this.c.getAdapter();
        ii2 ii2Var = this.e;
        if (adapter == ii2Var) {
            m6a m6aVar = ii2Var.h;
            Object f = m6aVar.f.f(j);
            if (f != null) {
                m6aVar.e.remove(f);
            }
            Object f2 = m6aVar.h.f(j);
            if (f2 != null) {
                m6aVar.g.remove(f2);
            }
            Object f3 = ii2Var.e.f(j);
            if (f3 != null) {
                ii2Var.d.remove(f3);
            }
            ii2Var.f();
        }
    }

    public final di2 B0() {
        di2 di2Var = new di2(this);
        di2Var.a = this.d1;
        di2Var.h = this.X0;
        di2Var.i = this.Y0;
        di2Var.k.clear();
        di2Var.k.addAll(this.G);
        di2Var.g = this.V0;
        di2Var.f = this.U0;
        di2Var.l.clear();
        di2Var.l.addAll(this.H);
        di2Var.d = this.E0;
        di2Var.e = this.F0;
        di2Var.j.clear();
        di2Var.j.addAll(this.F);
        di2Var.e(di2Var.b);
        return di2Var;
    }

    public final void C0(TLRPC.ChatFull chatFull) {
        boolean z;
        long j;
        this.r = chatFull;
        if (chatFull != null) {
            int l0 = l0();
            this.q1 = l0;
            this.p1 = l0;
            int i = this.r.boosts_unrestrict;
            boolean z2 = false;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            this.r1 = z;
            this.s1 = i;
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
            if (M0 == null) {
                j = 0;
            } else {
                j = M0.send_paid_messages_stars;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i2 > 0) {
                z2 = true;
            }
            this.y1 = z2;
            this.x1 = z2;
            if (i2 <= 0) {
                j = 10;
            }
            long k = Utilities.k(j, getMessagesController().n4.W1.f(), 1L);
            this.A1 = k;
            this.z1 = k;
        }
    }

    public final void D0(int i) {
        if (!this.isPaused && this.B1) {
            if (this.c.getAdapter() != this.a || !this.R) {
                po4 po4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof po4) {
                        po4Var = childAt;
                    }
                }
                if (po4Var != null) {
                    this.c.removeView(po4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new y42(this, po4Var, i, (byte) 1));
            }
        }
    }

    public final void E0(di2 di2Var) {
        View view;
        if (this.a == null) {
            G0();
            return;
        }
        G0();
        di2Var.e(di2Var.c);
        kw7.a(di2Var, true).c(this.a);
        cv cvVar = this.c;
        if (cvVar != null && this.d != null && cvVar.getChildCount() > 0) {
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

    public final void F0(TLRPC.ChannelParticipant channelParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        kp6 kp6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                kp6Var = this.M;
            } else if (i == 1) {
                kp6Var = this.L;
            } else {
                kp6Var = this.K;
            }
            TLObject tLObject = (TLObject) kp6Var.f(fc7.F1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji2.G0():void");
    }

    public final void H0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.c != null) {
                int v0 = p0c.v0(null, p0c.s6, false);
                int v02 = p0c.v0(null, p0c.h6, false);
                if (v0 != this.E1 || v02 != this.F1) {
                    this.E1 = v0;
                    this.F1 = v02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            cv cvVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = cvVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = cvVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = cvVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.c.getChildAt(i2);
                            } else {
                                cv cvVar2 = this.c;
                                if (i == 1) {
                                    R = cvVar2.Z(i2);
                                } else if (i == 2) {
                                    R = cvVar2.S(i2);
                                } else {
                                    R = cvVar2.R(i2);
                                }
                            }
                            if (R instanceof xq6) {
                                ((xq6) R).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.p6));
        hashSet.add(Integer.valueOf(p0c.o6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.o1 = false;
        this.simpleActionBar.setBackButtonImage(2131231248);
        int i2 = this.e1;
        int i3 = this.O;
        if (i3 == 3) {
            this.simpleActionBar.setTitle(wi6.M0(2131752294, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(wi6.M0(2131752421, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(wi6.M0(2131752486, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                dxa dxaVar = this.simpleActionBar;
                if (this.s) {
                    dxaVar.setTitle(wi6.M0(2131752246, null));
                } else {
                    dxaVar.setTitle(wi6.M0(2131752340, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(wi6.M0(2131752503, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(wi6.M0(2131752420, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(wi6.M0(2131752502, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y7d(this, (byte) 1));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && bf2.V(this.n) && bf2.N(this.n)) {
                this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
            }
        } else {
            this.e = new ii2(this, context);
            kxa a = this.simpleActionBar.D().a(0, 2131232516);
            a.N();
            a.E0 = new y20(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.R) {
                a.setVisibility(8);
            }
            kxa kxaVar = this.f;
            if (i3 == 3) {
                kxaVar.setSearchFieldHint(wi6.M0(2131752264, "ChannelSearchException"));
            } else {
                kxaVar.setSearchFieldHint(wi6.M0(2131745426, "Search"));
            }
            if (!bf2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        po4 po4Var = new po4(context, null);
        this.C1 = po4Var;
        po4Var.setViewType(6);
        po4 po4Var2 = this.C1;
        po4Var2.x = false;
        po4Var2.setUseHeaderOffset(false);
        po4 po4Var3 = this.C1;
        int i4 = p0c.A8;
        int i5 = p0c.c6;
        po4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.C1, n6f.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.D1 = radialProgressView;
        frameLayout2.addView(radialProgressView, n6f.e(-2, -2, 17));
        this.C1.setVisibility(8);
        this.D1.setVisibility(8);
        teb tebVar = new teb(context, frameLayout2, 1, null);
        this.b = tebVar;
        tebVar.d.setText(wi6.M0(2131747764, null));
        this.b.e.setText(wi6.M0(2131745397, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        cv cvVar = new cv((byte) 13, context, this);
        this.c = cvVar;
        cvVar.z1();
        this.c.setSectionsDrawBackground(true);
        cv cvVar2 = this.c;
        wh2 wh2Var = new wh2(this, (byte) 0);
        this.d = wh2Var;
        cvVar2.setLayoutManager(wh2Var);
        xh2 xh2Var = new xh2(this);
        xh2Var.n(420L);
        xh2Var.o(a73.h);
        xh2Var.C = false;
        xh2Var.m = false;
        this.c.setItemAnimator(xh2Var);
        cv cvVar3 = this.c;
        cvVar3.X1 = true;
        cvVar3.Y1 = false;
        fi2 fi2Var = new fi2(this, context);
        this.a = fi2Var;
        cvVar3.setAdapter(fi2Var);
        cv cvVar4 = this.c;
        if (!wi6.a0) {
            i = 2;
        }
        cvVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, n6f.c(-1.0f, -1));
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        this.c.setOnItemClickListener(new mh2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new mh2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new y(this, (byte) 28));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        G0();
        this.c.setEmptyView(this.b);
        cv cvVar5 = this.c;
        cvVar5.X1 = false;
        cvVar5.Y1 = false;
        if (this.n1) {
            this.f.G(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        boolean z2;
        long j;
        if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (chatFull.id == this.N) {
                if (!booleanValue || !bf2.T(this.n)) {
                    boolean z3 = true;
                    if (this.r != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.r = chatFull;
                    if (!z) {
                        int l0 = l0();
                        this.q1 = l0;
                        this.p1 = l0;
                        int i3 = this.r.boosts_unrestrict;
                        if (i3 > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.r1 = z2;
                        this.s1 = i3;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
                        if (M0 == null) {
                            j = 0;
                        } else {
                            j = M0.send_paid_messages_stars;
                        }
                        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i4 <= 0) {
                            z3 = false;
                        }
                        this.y1 = z3;
                        this.x1 = z3;
                        if (i4 <= 0) {
                            j = 10;
                        }
                        long k = Utilities.k(j, getMessagesController().n4.W1.f(), 1L);
                        this.A1 = k;
                        this.z1 = k;
                    }
                    bm.g3(new kh2(this, (byte) 0));
                }
            }
        } else if (i == xw7.A1 && ((Long) objArr[0]).longValue() == (-this.N)) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && tr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 2);
        arrayList.add(new t1c(this.c, 16, new Class[]{jm5.class, xq6.class, uq6.class, jxb.class, fzb.class, rya.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.c, 0, new Class[]{jxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.O6));
        arrayList.add(new t1c(this.c, 0, new Class[]{jxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.P6));
        int i = p0c.s6;
        arrayList.add(new t1c(this.c, 0, new Class[]{xq6.class}, new String[]{"statusColor"}, (Drawable[]) null, ec2Var, i));
        arrayList.add(new t1c(this.c, 0, new Class[]{xq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        arrayList.add(new t1c(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        return arrayList;
    }

    public final boolean h0(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji2.h0(boolean):boolean");
    }

    public final boolean i0(TLObject tLObject, boolean z, View view) {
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
        boolean z3;
        String str3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str4;
        int i5;
        boolean z11;
        String str5;
        int i6;
        if (tLObject != null && (i = this.e1) == 0) {
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                j3 = fc7.F1(channelParticipant.peer);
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
                z2 = bf2.w(4, this.n);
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
                    boolean z12 = this.s;
                    int i7 = this.O;
                    if (i7 == 2) {
                        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
                        if (bf2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z13 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                        if ((!z13 && !(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) || z2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z13 && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (bf2.w(2, this.n) && z6 && !z12 && bf2.T(this.n) && !this.n.gigagroup) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (i == 0) {
                            z5 &= !moc.z(Z1);
                        }
                        if (!z5) {
                            z9 = z8;
                            if (!bf2.w(2, this.n) || !z6) {
                                z10 = false;
                                if (z && z10) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z14 = z5;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                                    boolean z15 = z9;
                                    boolean z16 = z7;
                                    ff ffVar = new ff(this, j2, i8, tLObject, tL_chatAdminRights2, tL_chatBannedRights3, str, z6);
                                    long j4 = j2;
                                    g16 K = g16.K(this, view);
                                    K.Z(this.c.c1(view, false));
                                    if (z16) {
                                        i5 = 2131751260;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745131;
                                    }
                                    K.l(2131232063, wi6.M0(i5, str4), new pe2(ffVar, (byte) 3), z14);
                                    K.l(2131232290, wi6.M0(2131752515, "ChangePermissions"), new hp1(this, tLObject, Z1, ffVar, (byte) 10), z15);
                                    if (bf2.w(2, this.n) && z6) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z12) {
                                        str5 = "ChannelRemoveUser";
                                        i6 = 2131752273;
                                    } else {
                                        str5 = "KickFromGroup";
                                        i6 = 2131748727;
                                    }
                                    K.m(2131232342, new bh2(this, Z1, j4, (byte) 19), wi6.M0(i6, str5), z11, true);
                                    K.j0 = 190;
                                    K.c0();
                                    return true;
                                }
                                return z10;
                            }
                        } else {
                            z9 = z8;
                        }
                        z10 = true;
                        if (z) {
                        }
                        return z10;
                    }
                    String str6 = str;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
                    g16 K2 = g16.K(this, view);
                    if (i7 == 3 && bf2.w(2, this.n)) {
                        K2.b(2131232290, wi6.M0(2131752377, null), new rh7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232122, wi6.M0(2131752385, "ChannelDeleteFromList"), new Runnable(this) {
                            public final ji2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                ji2 ji2Var = this.b;
                                long j5 = j2;
                                switch (b) {
                                    case 0:
                                        ji2Var.j0(j5);
                                        return;
                                    case 1:
                                        ji2 ji2Var2 = this.b;
                                        ji2Var2.j0(j5);
                                        ji2Var2.getMessagesController().k(ji2Var2.N, ji2Var2.getMessagesController().Z1(Long.valueOf(j5)), null, ji2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ji2Var.j0(j5);
                                        return;
                                    default:
                                        ji2 ji2Var3 = this.b;
                                        ji2Var3.getMessagesController().g5(ji2Var3.N, ji2Var3.getMessagesController().Z1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ji2Var3.s, ji2Var3, false, false, null, null, null);
                                        ji2Var3.A0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && bf2.w(2, this.n)) {
                        if (bf2.w(3, this.n) && i3 > 0 && !bf2.Y(this.n)) {
                            if (z12) {
                                i4 = 2131752499;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752497;
                            }
                            z3 = true;
                            K2.b(2131232113, wi6.M0(i4, str3), new Runnable(this) {
                                public final ji2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r4;
                                    ji2 ji2Var = this.b;
                                    long j5 = j2;
                                    switch (b) {
                                        case 0:
                                            ji2Var.j0(j5);
                                            return;
                                        case 1:
                                            ji2 ji2Var2 = this.b;
                                            ji2Var2.j0(j5);
                                            ji2Var2.getMessagesController().k(ji2Var2.N, ji2Var2.getMessagesController().Z1(Long.valueOf(j5)), null, ji2Var2, false, null, null);
                                            return;
                                        case 2:
                                            ji2Var.j0(j5);
                                            return;
                                        default:
                                            ji2 ji2Var3 = this.b;
                                            ji2Var3.getMessagesController().g5(ji2Var3.N, ji2Var3.getMessagesController().Z1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ji2Var3.s, ji2Var3, false, false, null, null, null);
                                            ji2Var3.A0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            z3 = true;
                        }
                        K2.b(2131232122, wi6.M0(2131752385, "ChannelDeleteFromList"), new Runnable(this) {
                            public final ji2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                ji2 ji2Var = this.b;
                                long j5 = j2;
                                switch (b) {
                                    case 0:
                                        ji2Var.j0(j5);
                                        return;
                                    case 1:
                                        ji2 ji2Var2 = this.b;
                                        ji2Var2.j0(j5);
                                        ji2Var2.getMessagesController().k(ji2Var2.N, ji2Var2.getMessagesController().Z1(Long.valueOf(j5)), null, ji2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ji2Var.j0(j5);
                                        return;
                                    default:
                                        ji2 ji2Var3 = this.b;
                                        ji2Var3.getMessagesController().g5(ji2Var3.N, ji2Var3.getMessagesController().Z1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ji2Var3.s, ji2Var3, false, false, null, null, null);
                                        ji2Var3.A0(j5);
                                        return;
                                }
                            }
                        }, z3);
                    } else if (i7 == 1 && bf2.w(4, this.n) && z2) {
                        if (this.n.creator || !(tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            K2.b(2131232063, wi6.M0(2131751260, "EditAdminRights"), new rh7(this, j2, tL_chatAdminRights3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232342, wi6.M0(2131752272, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final ji2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                ji2 ji2Var = this.b;
                                long j5 = j2;
                                switch (b) {
                                    case 0:
                                        ji2Var.j0(j5);
                                        return;
                                    case 1:
                                        ji2 ji2Var2 = this.b;
                                        ji2Var2.j0(j5);
                                        ji2Var2.getMessagesController().k(ji2Var2.N, ji2Var2.getMessagesController().Z1(Long.valueOf(j5)), null, ji2Var2, false, null, null);
                                        return;
                                    case 2:
                                        ji2Var.j0(j5);
                                        return;
                                    default:
                                        ji2 ji2Var3 = this.b;
                                        ji2Var3.getMessagesController().g5(ji2Var3.N, ji2Var3.getMessagesController().Z1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !ji2Var3.s, ji2Var3, false, false, null, null, null);
                                        ji2Var3.A0(j5);
                                        return;
                                }
                            }
                        }, true);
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
            }
            str = str2;
            j2 = j3;
            i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
            return i3 == 0 ? false : false;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j) {
        if (this.w) {
            TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
            tLMethod_communities_toggleParticipantBanned.participant = getMessagesController().l1(j);
            tLMethod_communities_toggleParticipantBanned.community = getMessagesController().h1(this.N);
            tLMethod_communities_toggleParticipantBanned.unban = true;
            getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleParticipantBanned, new tc((byte) 0), new ka2(this, (byte) 3));
            return;
        }
        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
        tLMethod_channels_editBanned.participant = getMessagesController().l1(j);
        tLMethod_channels_editBanned.channel = getMessagesController().h1(this.N);
        tLMethod_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tLMethod_channels_editBanned, new tf(this, (byte) 14));
    }

    public final int l0() {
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

    public final int m0() {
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
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return h0(z);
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
        getNotificationCenter().b(this, xw7.V);
        getNotificationCenter().b(this, xw7.A1);
        v0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.V);
        getNotificationCenter().n(this, xw7.A1);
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
        bm.Z2(getParentActivity(), this.classGuid);
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.f();
        }
        teb tebVar = this.b;
        if (tebVar != null) {
            tebVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            H0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.B1 = true;
            if (!z2 && this.n1) {
                this.f.getSearchField().requestFocus();
                bm.I3(this.f.getSearchField());
                this.f.setVisibility(8);
            }
        }
    }

    public final boolean q0() {
        boolean z;
        if (this.r1 && s0()) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull != null) {
            int i = chatFull.boosts_unrestrict;
            int i2 = this.s1;
            if (i != i2 || (!z ? i2 != 0 : i2 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r0(int i) {
        if (i != this.V && i != this.W && i != this.X && i != this.Y && i != this.Z && i != this.a0 && i != this.k0 && i != this.b0 && i != this.c0 && i != this.d0) {
            return false;
        }
        return true;
    }

    public final boolean s0() {
        TLRPC.Chat chat = this.n;
        if (chat.megagroup && !chat.gigagroup && bf2.y(13, chat)) {
            if (this.p1 <= 0) {
                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.E;
                if (tL_chatBannedRights.send_plain || tL_chatBannedRights.send_media || tL_chatBannedRights.send_photos || tL_chatBannedRights.send_videos || tL_chatBannedRights.send_stickers || tL_chatBannedRights.send_audios || tL_chatBannedRights.send_docs || tL_chatBannedRights.send_voices || tL_chatBannedRights.send_roundvideos || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_polls || tL_chatBannedRights.send_reactions) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void t0(int r34, android.view.View r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji2.t0(int, android.view.View):void");
    }

    public final void u0(long j) {
        if (j != 0) {
            this.N = j;
            this.n = pk7.u1(this.currentAccount).M0(Long.valueOf(j));
            z0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        TLRPC.ChatFull chatFull;
        TLRPC.ChatParticipants chatParticipants;
        if (!this.Q) {
            int i = 0;
            this.J = false;
            this.I = false;
            boolean z = this.w;
            int i2 = this.O;
            kp6 kp6Var = this.L;
            ArrayList arrayList = this.G;
            kp6 kp6Var2 = this.M;
            ArrayList arrayList2 = this.H;
            kp6 kp6Var3 = this.K;
            ArrayList arrayList3 = this.F;
            if (z && i2 == 2) {
                this.Q = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                kp6Var3.b();
                kp6Var2.b();
                kp6Var.b();
                HashMap hashMap = yx2.r(this.currentAccount).h0;
                ArrayList arrayList4 = yx2.r(this.currentAccount).i0;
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
                        arrayList3.add(getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)));
                    }
                }
                G0();
                fi2 fi2Var = this.a;
                if (fi2Var != null) {
                    fi2Var.f();
                }
            } else if (!bf2.T(this.n)) {
                this.Q = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                kp6Var3.b();
                kp6Var2.b();
                kp6Var.b();
                if (i2 == 1) {
                    TLRPC.ChatFull chatFull2 = this.r;
                    if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                        int size3 = chatParticipants.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            kp6Var3.k(chatParticipant.user_id, chatParticipant);
                            i++;
                        }
                    }
                } else if (i2 == 2 && (chatFull = this.r) != null && chatFull.participants != null) {
                    long j = getUserConfig().n;
                    int size4 = this.r.participants.participants.size();
                    while (i < size4) {
                        TLRPC.ChatParticipant chatParticipant2 = this.r.participants.participants.get(i);
                        int i5 = this.e1;
                        if (i5 == 0 || chatParticipant2.user_id != j) {
                            if (i5 == 1) {
                                if (getContactsController().x(chatParticipant2.user_id)) {
                                    arrayList2.add(chatParticipant2);
                                    kp6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!moc.z(getMessagesController().Z1(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    kp6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                kp6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(chatParticipant2.user_id));
                                if (Z1 != null && Z1.bot) {
                                    arrayList.add(chatParticipant2);
                                    kp6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    kp6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                fi2 fi2Var2 = this.a;
                if (fi2Var2 != null) {
                    fi2Var2.f();
                }
                G0();
                fi2 fi2Var3 = this.a;
                if (fi2Var3 != null) {
                    fi2Var3.f();
                }
            } else {
                this.Q = true;
                teb tebVar = this.b;
                if (tebVar != null) {
                    tebVar.e(true, false);
                }
                fi2 fi2Var4 = this.a;
                if (fi2Var4 != null) {
                    fi2Var4.f();
                }
                ArrayList w0 = w0();
                ArrayList arrayList6 = new ArrayList();
                op1 op1Var = new op1(this, w0, arrayList6, (byte) 20);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < w0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) w0.get(i6), new jv0(arrayList6, i6, atomicInteger, w0, op1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    public final ArrayList w0() {
        TLRPC.Chat chat;
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tLMethod_channels_getParticipants);
        tLMethod_channels_getParticipants.channel = getMessagesController().h1(this.N);
        int i = this.O;
        if (i == 0) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsKicked();
        } else if (i == 1) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        } else if (i == 2) {
            TLRPC.ChatFull chatFull = this.r;
            if (chatFull != null && chatFull.participants_count <= 200 && (chat = this.n) != null && chat.megagroup) {
                tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            } else {
                boolean z = this.J;
                if (this.e1 == 1) {
                    if (!z) {
                        this.k1 = 2;
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                        this.J = true;
                        arrayList.addAll(w0());
                    } else {
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                    }
                } else if (!z) {
                    this.k1 = 3;
                    tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                    this.J = true;
                    arrayList.addAll(w0());
                } else if (!this.I) {
                    tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBots();
                    this.I = true;
                    arrayList.addAll(w0());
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

    public final void x0(TLRPC.User user) {
        int i;
        kp6 kp6Var;
        ArrayList arrayList;
        boolean z;
        UndoView undoView = this.h;
        long j = -this.N;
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
            kp6Var = this.K;
            arrayList = this.F;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                kp6Var = this.M;
                arrayList = this.H;
            } else if (i2 == 1) {
                kp6Var = this.L;
                arrayList = this.G;
            }
            TLObject tLObject = (TLObject) kp6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                kp6Var.k(j2, tL_channelParticipantCreator);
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
            TLObject tLObject2 = (TLObject) kp6Var.f(e);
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
                kp6Var.k(e, tL_channelParticipantAdmin);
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
            kp6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            G0();
        }
        this.a.f();
        ci2 ci2Var = this.m1;
        if (ci2Var != null) {
            ci2Var.a(user);
        }
    }

    public final void y0(long j, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, int i, boolean z2) {
        boolean z3;
        long j2 = this.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.E;
        if (tLObject == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        xf2 xf2Var = new xf2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        xf2Var.Y0 = new th2(this, tLObject, j, z2);
        presentFragment(xf2Var, z2);
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji2.z0():void");
    }
}
