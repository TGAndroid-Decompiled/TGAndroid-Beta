package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_channels_getInactiveChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class ph6 extends j11 implements r28 {
    public static final int Q2 = 0;
    public d81 A2;
    public Runnable B2;
    public boolean C2;
    public zm9 D2;
    public final e E2;
    public wb F2;
    public oh6 G2;
    public boolean H2;
    public TLRPC.Chat I2;
    public final ns4 J2;
    public Runnable K2;
    public int L2;
    public final d81 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public TL_stories.TL_premium_boostsStatus V1;
    public yj1 W1;
    public nh6 X1;
    public boolean Y1;
    public boolean Z1;
    public dg2 a2;
    public final int b2;
    public final ArrayList c2;
    public boolean d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public ArrayList o2;
    public boolean p2;
    public int q2;
    public mh6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public dh6 y2;
    public final TextView z2;

    public ph6(int i, int i2, z6c z6cVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), z6cVar);
        this.T1 = -1;
        this.Z1 = false;
        this.c2 = new ArrayList();
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.l2 = -1;
        this.m2 = -1;
        this.n2 = -1;
        this.q2 = -1;
        this.s2 = new HashSet();
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.C2 = false;
        this.L2 = 0;
        this.O2 = -4;
        F(d7c.u0(d7c.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        S0();
        t1();
        if (i == 2) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new yg6(this, (byte) 0));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getInactiveChannels(), new yg6(this, (byte) 2));
        }
        s1();
        if (i == 32 || d1()) {
            ns4 ns4Var = new ns4(getContext());
            this.J2 = ns4Var;
            this.c.addView(ns4Var, eff.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            wb wbVar = this.F2;
            if (wbVar != null) {
                ((ViewGroup) wbVar.getParent()).removeView(this.F2);
            }
            this.m1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.z2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(cn.o());
            textView.setText(this.y2.getTextView().getText());
            f8c.X(textView, d7c.Bi, z6cVar);
            textView.setOnClickListener(new xg6(this, (byte) 0));
            int M = cn.M(8.0f);
            int i3 = d7c.xi;
            int u0 = d7c.u0(i3, z6cVar);
            int i4 = d7c.X5;
            int p = mr2.p(d7c.u0(i4, z6cVar), 120);
            k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
            b8c M2 = f8c.M(i3);
            b8c g = f8c.g(i4, 120);
            textView.setBackground(h0);
            f8c.j(textView, h0, M2, g, z6cVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            d81 d81Var = new d81(z6cVar, context, true);
            this.M2 = d81Var;
            d81Var.k();
            d81Var.i(uo6.M0(2131753580, null), false, true);
            d81Var.setOnClickListener(new xg6(this, (byte) 1));
            this.b.addView(d81Var, eff.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new zg6(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new zg6(this, (byte) 4));
    }

    public static oh6 b1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.d = null;
        obj.e = null;
        obj.f = null;
        obj.b = 0;
        obj.c = 0;
        if (i == 0) {
            obj.b = cq7.w1(i2).r4.s1.f();
            obj.c = cq7.w1(i2).r4.t1.f();
            obj.a = 2131232216;
            obj.d = uo6.a0("LimitReachedPinDialogs", null, 2131748593, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedPinDialogsPremium", null, 2131748591, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedPinDialogsLocked", null, 2131748592, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 33) {
            obj.b = cq7.w1(i2).r4.w2.f();
            obj.c = cq7.w1(i2).r4.x2.f();
            obj.a = 2131232216;
            obj.d = uo6.a0(null, null, 2131748590, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0(null, null, 2131748588, Integer.valueOf(obj.c));
            obj.f = uo6.a0(null, null, 2131748589, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 2) {
            obj.b = cq7.w1(i2).r4.w3.f();
            obj.c = cq7.w1(i2).r4.u1.f();
            obj.a = 2131232215;
            obj.d = uo6.a0("LimitReachedPublicLinks", null, 2131748586, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedPublicLinksPremium", null, 2131748584, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedPublicLinksLocked", null, 2131748585, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 12) {
            obj.b = cq7.w1(i2).r4.J1.f();
            obj.c = cq7.w1(i2).r4.I3.f();
            obj.a = 2131232215;
            obj.d = uo6.a0("LimitReachedFolderLinks", null, 2131748599, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedFolderLinksPremium", null, 2131748597, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedFolderLinksLocked", null, 2131748598, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 13) {
            obj.b = cq7.w1(i2).r4.S1.f();
            obj.c = cq7.w1(i2).r4.J3.f();
            obj.a = 2131232213;
            obj.d = uo6.a0("LimitReachedSharedFolders", null, 2131748582, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedSharedFoldersPremium", null, 2131748580, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedSharedFoldersLocked", null, 2131748581, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 3) {
            obj.b = cq7.w1(i2).r4.o1.f();
            obj.c = cq7.w1(i2).r4.p1.f();
            obj.a = 2131232213;
            obj.d = uo6.a0("LimitReachedFolders", null, 2131748596, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedFoldersPremium", null, 2131748594, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedFoldersLocked", null, 2131748595, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 4) {
            obj.b = cq7.w1(i2).r4.q1.f();
            obj.c = cq7.w1(i2).r4.r1.f();
            obj.a = 2131232212;
            obj.d = uo6.a0("LimitReachedChatInFolders", null, 2131748614, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedChatInFoldersPremium", null, 2131748612, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedChatInFoldersLocked", null, 2131748613, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 5) {
            obj.b = cq7.w1(i2).r4.A3.f();
            obj.c = cq7.w1(i2).r4.B3.f();
            obj.a = 2131232214;
            obj.d = uo6.a0("LimitReachedCommunities", null, 2131748611, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedCommunitiesPremium", null, 2131748609, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedCommunitiesLocked", null, 2131748610, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 6) {
            obj.b = 100;
            obj.c = 200;
            obj.a = 2131232213;
            obj.d = uo6.a0("LimitReachedFileSize", null, 2131748602, "2 GB", "4 GB");
            obj.e = uo6.a0("LimitReachedFileSizePremium", null, 2131748600, "4 GB");
            obj.f = uo6.a0("LimitReachedFileSizeLocked", null, 2131748601, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.b = 3;
            obj.c = 4;
            obj.a = 2131232211;
            obj.d = uo6.a0("LimitReachedAccounts", null, 2131748616, 3, Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 11) {
            obj.b = 0;
            obj.c = 0;
            obj.a = 2131232215;
            obj.d = uo6.a0("LimitReachedAccounts", null, 2131748616, 0, Integer.valueOf(obj.c));
            obj.e = "";
            obj.f = "";
            return obj;
        } else if (i == 14) {
            obj.b = cq7.w1(i2).r4.K1.f();
            obj.c = cq7.w1(i2).r4.L1.f();
            obj.a = 2131232217;
            obj.d = uo6.H(',', "LimitReachedStoriesCount2First", obj.b) + "\n" + uo6.H(',', "LimitReachedStoriesCount2Second", obj.c);
            obj.e = uo6.H(',', "LimitReachedStoriesCount2Premium", obj.c);
            obj.f = uo6.H(',', "LimitReachedStoriesCount2Premium", obj.b);
            return obj;
        } else if (i == 15) {
            obj.b = cq7.w1(i2).r4.O1.f();
            obj.c = cq7.w1(i2).r4.P1.f();
            obj.a = 2131232217;
            obj.d = uo6.a0("LimitReachedStoriesWeekly", null, 2131748568, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 16) {
            obj.b = cq7.w1(i2).r4.Q1.f();
            obj.c = cq7.w1(i2).r4.R1.f();
            obj.a = 2131232217;
            obj.d = uo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.b));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.b = cq7.w1(i2).r4.Q1.f();
            obj.c = cq7.w1(i2).r4.R1.f();
            obj.a = 2131231133;
            obj.d = uo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = uo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.c));
            obj.f = uo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.b));
            return obj;
        }
    }

    public static boolean c1(int i) {
        if (i != 0 && i != 33 && i != 3 && i != 4 && i != 6 && i != 7 && i != 12 && i != 13 && i != 14 && i != 15 && i != 16) {
            return false;
        }
        return true;
    }

    public static String h1(int i) {
        switch (i) {
            case 0:
                return "double_limits__dialog_pinned";
            case 1:
            case 7:
            case 11:
            default:
                return null;
            case 2:
                return "double_limits__channels_public";
            case 3:
                return "double_limits__dialog_filters";
            case 4:
                return "double_limits__dialog_filters_chats";
            case 5:
                return "double_limits__channels";
            case 6:
                return "double_limits__upload_max_fileparts";
            case 8:
                return "double_limits__caption_length";
            case 9:
                return "double_limits__saved_gifs";
            case 10:
                return "double_limits__stickers_faved";
            case 12:
                return "double_limits__chatlist_invites";
            case 13:
                return "double_limits__chatlists_joined";
        }
    }

    public static void j1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yj1 yj1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && yj1Var != null && eVar.getContext() != null) {
            ph6 ph6Var = new ph6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            ph6Var.n1(yj1Var);
            ph6Var.m1(tL_premium_boostsStatus, true);
            ph6Var.o1(j);
            if (z) {
                eVar.showDialog(ph6Var);
            } else {
                ph6Var.show();
            }
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        return new hh6(this);
    }

    @Override
    public final CharSequence F0() {
        int i = this.b2;
        if (i != 11) {
            if (i != 34) {
                if (i != 35) {
                    int i2 = 2131753580;
                    switch (i) {
                        case 18:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                            return uo6.M0(2131743323, null);
                        case 19:
                        case 30:
                            if (!e1()) {
                                i2 = 2131753618;
                            }
                            return uo6.M0(i2, null);
                        case 31:
                            return uo6.M0(2131753555, null);
                        case 32:
                            return uo6.M0(2131753580, null);
                        default:
                            return uo6.M0(2131748617, null);
                    }
                }
                return uo6.M0(2131743323, null);
            }
            return uo6.M0(2131752565, null);
        }
        return uo6.M0(2131752332, null);
    }

    @Override
    public final void L0(j5b j5bVar) {
        int i;
        Context context = j5bVar.getContext();
        d81 d81Var = new d81(this.K0, context, true);
        this.A2 = d81Var;
        d81Var.setFlickeringLoading(true);
        this.A2.i(uo6.M0(2131753619, null), false, true);
        this.A2.setOnClickListener(new xg6(this, (byte) 2));
        dh6 dh6Var = new dh6(this, context, this.K0);
        this.y2 = dh6Var;
        slf.b(dh6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            wb wbVar = new wb((byte) 20, context, this);
            this.F2 = wbVar;
            f8c.h(d7c.b5, this.K0, wbVar);
            j5bVar.addView(this.F2, eff.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        dh6 dh6Var2 = this.y2;
        float f = (this.v0 / cn.p) + 16.0f;
        j5bVar.addView(dh6Var2, eff.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = cn.M(72.0f);
        un9 un9Var = this.m1;
        un9Var.setPadding(0, 0, 0, M);
        un9Var.setClipToPadding(false);
        un9Var.setClipChildren(false);
        un9Var.setOnItemClickListener(new cp4(this, (byte) 11));
        un9Var.setOnItemLongClickListener(new ah6(this, (byte) 2));
        this.y2.y.setOnClickListener(new o46(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new xg6(this, (byte) 3));
        this.D2 = new zm9(un9Var, true);
    }

    public final void U0(final pn6 pn6Var, boolean z) {
        if (pn6Var.a() && !z) {
            return;
        }
        pn6Var.setLoading(true);
        cq7.w1(this.a).I0();
        long j = this.U1;
        int i = this.W1.g;
        mq0.a(-j, Arrays.asList(Integer.valueOf(i)), new cxc(this) {
            public final ph6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                pn6 pn6Var2 = pn6Var;
                ph6 ph6Var = this.b;
                switch (b) {
                    case 0:
                        cq7.w1(ph6Var.a).I0().a(ph6Var.U1, new se(ph6Var, pn6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                cn.h3(new mc6(ph6Var, pn6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            wp0.g(intValue);
                        }
                        pn6Var2.setLoading(false);
                        return;
                }
            }
        }, new cxc(this) {
            public final ph6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                pn6 pn6Var2 = pn6Var;
                ph6 ph6Var = this.b;
                switch (b) {
                    case 0:
                        cq7.w1(ph6Var.a).I0().a(ph6Var.U1, new se(ph6Var, pn6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                cn.h3(new mc6(ph6Var, pn6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            wp0.g(intValue);
                        }
                        pn6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void V0() {
        if (this.A2.isAttachedToWindow()) {
            U0(this.A2, false);
            return;
        }
        d81 d81Var = this.M2;
        if (d81Var != null && d81Var.isAttachedToWindow()) {
            U0(d81Var, false);
        } else {
            U0(this.y2, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        cq7 w1 = cq7.w1(i);
        long j2 = -j;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(fh2.K(O0, false))) {
            return "https://t.me/boost/" + fh2.K(O0, false);
        }
        return jz6.m(j2, "https://t.me/boost/?c=");
    }

    public final String Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.b2 == 32) {
            TLRPC.Chat a1 = a1();
            TLRPC.ChatFull P0 = cq7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (a1 == null) {
                str2 = "";
            } else {
                str2 = a1.title;
            }
            return uo6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            if (e1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = uo6.M0(i2, null);
        } else {
            str = O0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752283;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            if (e1()) {
                i3 = 2131749062;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.V1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return uo6.a0(null, null, i3, str, uo6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752385;
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                if (e1()) {
                    i = 2131749135;
                } else {
                    i = 2131752386;
                }
                return uo6.a0(null, null, i, new Object[0]);
            }
            if (e1()) {
                i5 = 2131749134;
            }
            return uo6.a0(null, null, i5, Integer.valueOf(this.V1.level), uo6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.V1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (e1()) {
                    i3 = 2131749062;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.V1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return uo6.a0(null, null, i3, str, uo6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (e1()) {
                    i5 = 2131749134;
                }
                return uo6.a0(null, null, i5, Integer.valueOf(this.V1.level), uo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (e1()) {
                    i3 = 2131749062;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.V1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return uo6.a0(null, null, i3, str, uo6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (e1()) {
                i3 = 2131749062;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.V1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return uo6.a0(null, null, i3, str, uo6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (e1()) {
                i5 = 2131749134;
            }
            return uo6.a0(null, null, i5, Integer.valueOf(this.V1.level), uo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (e1()) {
                i3 = 2131749062;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.V1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return uo6.a0(null, null, i3, str, uo6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Z0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return uo6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        int i3 = 2131753618;
        if (tL_premium_boostsStatus.level > 0 && !this.W1.d) {
            if (e1()) {
                i3 = 2131753580;
            }
            return uo6.M0(i3, null);
        }
        boolean z = this.Y1;
        int i4 = this.b2;
        if (z) {
            if (i4 == 32) {
                if (e1()) {
                    i3 = 2131753580;
                }
                return uo6.M0(i3, null);
            }
            TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-this.U1));
            if (this.W1.d) {
                return uo6.a0("YouBoostedChannel2", null, 2131742186, O0.title);
            }
            if (e1()) {
                i3 = 2131753580;
            }
            return uo6.M0(i3, null);
        } else if (i4 == 32) {
            if (e1()) {
                i3 = 2131753580;
            }
            return uo6.M0(i3, null);
        } else if (this.W1.d) {
            if (e1()) {
                i2 = 2131742185;
            } else {
                i2 = 2131742187;
            }
            return uo6.M0(i2, null);
        } else {
            if (e1()) {
                i = 2131753482;
            } else {
                i = 2131753483;
            }
            return uo6.M0(i, null);
        }
    }

    public final TLRPC.Chat a1() {
        return cq7.w1(this.a).O0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull P0;
        e eVar;
        e eVar2;
        if (i == v28.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.q1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof tc2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) bs1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) bs1.n(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) bs1.n(4, fragmentStack);
                }
                if (eVar instanceof id2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    wp0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                wp0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof wx1) && booleanValue) {
                wp0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof yk1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof wx1) && !(eVar5 instanceof eq3)) {
                        arrayList.add(eVar5);
                    } else {
                        eVar4 = eVar5;
                        break;
                    }
                }
                if (eVar4 != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((ActionBarLayout) eVar3.getParentLayout()).c0((e) obj, false);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    wp0.f(eVar4, chat, true);
                }
            } else {
                uub uubVar = uub.K2;
                if (booleanValue) {
                    if (uubVar != null && uubVar.d) {
                        wx1 oa = wx1.oa(-chat.id);
                        LaunchActivity.R().presentFragment(oa, false, false);
                        uub.w();
                        dismiss();
                        wp0.f(oa, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) bs1.n(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof wx1) {
                        wp0.f(eVar4, chat, true);
                    }
                } else if (uubVar != null && uubVar.d) {
                    wx1 oa2 = wx1.oa(-chat.id);
                    LaunchActivity.R().presentFragment(oa2, false, false);
                    uub.w();
                    dismiss();
                    wp0.f(oa2, chat, false);
                } else {
                    dismiss();
                    wp0.f(LaunchActivity.R(), chat, false);
                }
            }
        } else if (i == v28.X2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.W1 != null) {
                this.V1.boosts += intValue;
                if (this.b2 == 32 && (P0 = cq7.w1(this.a).P0(-this.U1)) != null) {
                    P0.boosts_applied += intValue;
                }
                g1();
                m1(tL_premium_boostsStatus, this.Y1);
                yj1 yj1Var = this.W1;
                if (this.V1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yj1Var.m = z;
                yj1Var.l = true;
                yj1Var.a(tL_premium_myBoosts);
                if (i1()) {
                    u51 Q = new b61(this.c, this.K0).Q(2131624067, 30, uo6.G(intValue, "BoostingReassignedFromPlural", uo6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == v28.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        return !fh2.V(cq7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        if (d1() && fh2.N(a1())) {
            return true;
        }
        return false;
    }

    public final void g1() {
        int i;
        mh6 mh6Var = this.r2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        mh6Var.b++;
        mh6Var.a = igf.a((i2 - i) / i3, 0.0f, 1.0f);
        mh6Var.d0 = true;
        mh6Var.e0 = mh6Var.n;
        mh6Var.j(i2, true);
        mh6Var.M.requestLayout();
        mh6Var.requestLayout();
    }

    public final boolean i1() {
        int f;
        int i;
        int f2;
        int i2;
        int f3;
        int i3;
        int i4;
        int f4;
        int i5;
        int f5;
        int i6;
        int i7;
        int i8;
        v28 f6 = v28.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        yj1 yj1Var = this.W1;
        yj1Var.getClass();
        yj1 yj1Var2 = new yj1();
        yj1Var2.a = yj1Var.a;
        yj1Var2.b = yj1Var.b;
        yj1Var2.c = yj1Var.c;
        yj1Var2.d = yj1Var.d;
        yj1Var2.e = yj1Var.e;
        yj1Var2.g = yj1Var.g;
        yj1Var2.h = yj1Var.h;
        yj1Var2.i = yj1Var.i;
        yj1Var2.j = yj1Var.j;
        yj1Var2.k = yj1Var.k;
        yj1Var2.m = yj1Var.m;
        f6.m(v28.v3, tL_premium_boostsStatus, yj1Var2, Long.valueOf(this.U1));
        d81 d81Var = this.M2;
        if (d81Var != null) {
            TLRPC.ChatFull P0 = cq7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                v28.f(this.a).m(v28.u3, new Object[0]);
                dismiss();
                return false;
            }
            d81Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        nh6 nh6Var = this.X1;
        lp0 lp0Var = nh6Var.c;
        int indexOfChild = nh6Var.indexOfChild(nh6Var.b);
        ph6 ph6Var = nh6Var.e;
        if (ph6Var.Y1) {
            int indexOfChild2 = nh6Var.indexOfChild(nh6Var.d);
            nh6Var.removeView(nh6Var.d);
            nh6Var.d.removeView(nh6Var.a);
            nh6Var.d.removeView(lp0Var);
            LinearLayout linearLayout = new LinearLayout(nh6Var.getContext());
            nh6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            nh6Var.d.setWeightSum(1.0f);
            nh6Var.d.addView(nh6Var.a, eff.p(-2, -2, 1.0f, 0));
            nh6Var.d.addView(lp0Var, eff.t(-2, -2, 48, 0, 2, 0, 0));
            nh6Var.addView(nh6Var.d, indexOfChild2, eff.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = nh6Var.indexOfChild(nh6Var.a);
            nh6Var.removeView(nh6Var.a);
            TextView textView = new TextView(nh6Var.getContext());
            nh6Var.a = textView;
            textView.setTypeface(cn.o());
            nh6Var.a.setTextSize(1, 20.0f);
            f8c.X(nh6Var.a, d7c.A6, ph6Var.K0);
            nh6Var.a.setGravity(17);
            nh6Var.addView(nh6Var.a, indexOfChild3, eff.t(-2, -2, 1, 0, 22, 0, 0));
        }
        nh6Var.removeView(nh6Var.b);
        TextView textView2 = new TextView(nh6Var.getContext());
        nh6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = nh6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), nh6Var.b.getLineSpacingMultiplier() * 1.1f);
        nh6Var.b.setGravity(1);
        f8c.X(nh6Var.b, d7c.A6, ph6Var.K0);
        nh6Var.addView(nh6Var.b, indexOfChild, eff.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ht htVar = cq7.w1(this.a).r4;
        boolean e1 = e1();
        int i9 = this.b2;
        String str = null;
        if (i9 == 20) {
            if (e1) {
                i8 = 2131749060;
            } else {
                i8 = 2131752280;
            }
            str = uo6.a0(null, null, i8, Integer.valueOf(W0()));
        } else if (i9 == 24) {
            if (e1) {
                i7 = 2131749056;
            } else {
                i7 = 2131752277;
            }
            str = uo6.a0(null, null, i7, Integer.valueOf(W0()));
        } else if (i9 == 29) {
            str = uo6.a0(null, null, 2131749059, Integer.valueOf(htVar.s2.f()));
        } else if (i9 == 30) {
            str = uo6.a0(null, null, 2131752274, Integer.valueOf(htVar.i2.f()));
        } else if (i9 == 35) {
            str = uo6.a0(null, null, 2131752281, Integer.valueOf(htVar.j2.f()));
        } else if (i9 == 25) {
            if (e1) {
                f5 = htVar.r2.f();
                i6 = 2131749057;
            } else {
                f5 = htVar.m2.f();
                i6 = 2131752278;
            }
            str = uo6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (e1) {
                f4 = htVar.r2.f();
                i5 = 2131749052;
            } else {
                f4 = htVar.m2.f();
                i5 = 2131752272;
            }
            str = uo6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (e1) {
                i4 = 2131749054;
            } else {
                i4 = 2131752275;
            }
            str = uo6.a0(null, null, i4, Integer.valueOf(htVar.k2.f()));
        } else if (i9 == 28) {
            if (e1) {
                f3 = htVar.t2.f();
                i3 = 2131749055;
            } else {
                f3 = htVar.l2.f();
                i3 = 2131752276;
            }
            str = uo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (e1) {
                f2 = htVar.q2.f();
                i2 = 2131749053;
            } else {
                f2 = htVar.u2.f();
                i2 = 2131752273;
            }
            str = uo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (e1) {
                f = htVar.n2.f();
                i = 2131749058;
            } else {
                f = htVar.v2.f();
                i = 2131752279;
            }
            str = uo6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(cn.W2(str));
        r1();
        ns4 ns4Var = this.J2;
        ns4Var.c(false);
        try {
            ns4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.X1.c.a(this.W1.i, true);
        this.m1.E0(0);
        if (i9 == 32) {
            this.X1.c.setVisibility(8);
        }
        return true;
    }

    public final void k1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String G = uo6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ef efVar = alertDialog$Builder.a;
        efVar.V = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                efVar.X = cn.W2(uo6.a0("RevokeLinkAlertChannel", null, 2131745582, cq7.w1(i).S2 + "/" + fh2.K(chat, false), chat.title));
            } else {
                efVar.X = cn.W2(uo6.a0("RevokeLinkAlert", null, 2131745583, cq7.w1(i).S2 + "/" + fh2.K(chat, false), chat.title));
            }
        } else if (this.p2) {
            efVar.X = cn.W2(uo6.a0("RevokeLinksAlertChannel", null, 2131745579, new Object[0]));
        } else {
            efVar.X = cn.W2(uo6.a0("RevokeLinksAlert", null, 2131745580, new Object[0]));
        }
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131745585, null), new v44(this, arrayList, (byte) 20));
        efVar.show();
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, this.K0);
        }
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.N2 && (u0 = d7c.u0(d7c.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.N2 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.P2)) {
            str = this.P2;
        } else {
            TLRPC.ChatFull P0 = cq7.w1(this.a).P0(this.I2.id);
            if (P0 == null) {
                dismiss();
                return;
            } else if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = P0.exported_invite;
                if (tL_chatInviteExported != null) {
                    str = tL_chatInviteExported.link;
                } else {
                    dismiss();
                    return;
                }
            }
        }
        String str2 = str;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet = this.s2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long Q1 = cq7.w1(this.a).Q1(user.id);
            if (Q1 <= 0) {
                Q1 = im3.j(cq7.w1(this.a).T2(user.id));
            }
            if (Q1 >= 0) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList3;
            }
            arrayList.add(user);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList4.add(Long.valueOf(((TLRPC.User) obj).id));
            }
            el.Z(this.a, arrayList4, 1, new jq3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            if (hashMap2 == null) {
                longValue = 0;
            } else {
                longValue = ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            }
            boolean z3 = z;
            Iterator it3 = it2;
            cpa b = cpa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            epa.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            cn.g3(new zg6(this, (byte) 2));
        }
        dismiss();
    }

    public final void m1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.V1 = tL_premium_boostsStatus;
        this.Y1 = z;
        t1();
    }

    public final void n1(yj1 yj1Var) {
        this.W1 = yj1Var;
        r1();
        s1();
    }

    public final void o1(long j) {
        this.U1 = j;
        t1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.Y2);
        v28.f(this.a).b(this, v28.X2);
        v28.f(this.a).b(this, v28.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.Y2);
        v28.f(this.a).n(this, v28.X2);
        v28.f(this.a).n(this, v28.W2);
    }

    public final void p1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.I2 = chat;
        this.P2 = str;
        if (TextUtils.isEmpty(str) && !fh2.y(3, chat)) {
            z = false;
        } else {
            z = true;
        }
        this.S1 = z;
        this.v2 = new ArrayList(arrayList);
        this.w2 = arrayList2;
        this.x2 = arrayList3;
        HashSet hashSet = this.s2;
        hashSet.clear();
        if (this.S1) {
            ArrayList arrayList4 = this.v2;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                TLRPC.User user = (TLRPC.User) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(user.id))) {
                    hashSet.add(user);
                }
            }
        }
        t1();
        r1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !cq7.w1(this.a).S3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.v2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    dh6 dh6Var = this.y2;
                    if (dh6Var != null && dh6Var.getParent() != null) {
                        ((ViewGroup) this.y2.getParent()).removeView(this.y2);
                    }
                    wb wbVar = this.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) this.F2.getParent()).removeView(this.F2);
                    }
                    un9 un9Var = this.m1;
                    if (un9Var != null) {
                        un9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    public final void q1() {
        int i;
        int i2;
        int i3;
        int max;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        String str2;
        this.o2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus != null) {
            i = tL_premium_boostsStatus.level + 1;
        } else {
            i = 1;
        }
        if (this.b2 == 31) {
            i = 1;
        }
        cq7 w1 = cq7.w1(this.a);
        ht htVar = w1.r4;
        tp7 tp7Var = w1.K3;
        if (tp7Var != null) {
            i2 = tp7Var.e(e1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        tp7 tp7Var2 = w1.L3;
        if (tp7Var2 != null) {
            i3 = tp7Var2.e(e1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (e1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, htVar.o2.f()), htVar.q2.f()), htVar.n2.f()), htVar.r2.f()), htVar.t2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, htVar.k2.f()), htVar.l2.f()), htVar.m2.f()), htVar.u2.f()), htVar.v2.f()), htVar.i2.f()), htVar.j2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            cq7 w12 = cq7.w1(this.a);
            ht htVar2 = w12.r4;
            if (!e1 && i >= htVar2.j2.f()) {
                arrayList2.add(jh6.a(2131231832, 2131753615));
            }
            jh6 b = jh6.b(2131231829, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                jh6 b2 = jh6.b(2131231824, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            tp7 tp7Var3 = w12.K3;
            if (tp7Var3 != null) {
                i4 = tp7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            tp7 tp7Var4 = w12.L3;
            if (tp7Var4 != null) {
                i5 = tp7Var4.a(i, e1);
            } else {
                i5 = 0;
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(jh6.b(2131231810, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(jh6.b(2131231818, i4, "BoostFeatureReplyColor"));
            }
            if (!e1 && i >= htVar2.k2.f()) {
                arrayList2.add(jh6.a(2131231819, 2131753588));
            }
            if (i5 > 0) {
                if (e1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(jh6.b(2131231811, i5, str2));
            }
            if (e1 && i >= htVar2.s2.f()) {
                arrayList2.add(jh6.a(2131231821, 2131753606));
            }
            if (e1 ? i >= htVar2.t2.f() : i >= htVar2.l2.f()) {
                if (e1) {
                    i7 = 2131753592;
                } else {
                    i7 = 2131753593;
                }
                arrayList2.add(jh6.a(2131231812, i7));
            }
            if (e1 && i >= htVar2.o2.f()) {
                arrayList2.add(jh6.a(2131231835, 2131753583));
            }
            if (e1 ? i >= htVar2.r2.f() : i >= htVar2.m2.f()) {
                arrayList2.add(new jh6(2131231828, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i >= htVar2.q2.f() : i >= htVar2.u2.f()) {
                if (e1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(jh6.b(2131231836, 8, str));
            }
            if (e1 ? i >= htVar2.n2.f() : i >= htVar2.v2.f()) {
                if (e1) {
                    i6 = 2131753607;
                } else {
                    i6 = 2131753608;
                }
                arrayList2.add(jh6.a(2131231814, i6));
            }
            if (!e1 && i >= htVar2.i2.f()) {
                arrayList2.add(jh6.a(2131231820, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    jh6 jh6Var = (jh6) arrayList.get(i8);
                    jh6 jh6Var2 = (jh6) arrayList2.get(i8);
                    int i9 = jh6Var.e;
                    if (jh6Var2 != null && ((jh6Var.f && i9 > 2) || (jh6Var.a == jh6Var2.a && jh6Var.b == jh6Var2.b && TextUtils.equals(jh6Var.c, jh6Var2.c) && TextUtils.equals(jh6Var.d, jh6Var2.d) && i9 == jh6Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new ih6(i, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void r1() {
        int i;
        String str = null;
        if (this.d2) {
            this.y2.c(uo6.M0(2131748772, null), false, false);
            return;
        }
        int i2 = this.b2;
        if (i2 != 19 && i2 != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = uo6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = uo6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
                dh6 dh6Var = this.y2;
                dh6Var.w = false;
                dh6Var.d(true);
                return;
            }
            dh6 dh6Var2 = this.y2;
            if (dh6Var2.O == null) {
                a33 a33Var = new a33(dh6Var2.getContext(), null);
                dh6Var2.O = a33Var;
                a33Var.setGravity(3);
                a33 a33Var2 = dh6Var2.O;
                int i3 = d7c.xi;
                int i4 = d7c.Bi;
                z23 z23Var = a33Var2.a;
                z23Var.u = i3;
                z23Var.v = i4;
                z23Var.b = 0.8f;
                dh6Var2.setClipChildren(false);
                dh6Var2.addView(dh6Var2.O, eff.e(-1, 24, 16));
            }
            if (!this.S1) {
                this.y2.c(uo6.M0(2131751964, null), true, true);
            } else {
                int size = hashSet.size();
                dh6 dh6Var3 = this.y2;
                if (size > 0) {
                    dh6Var3.c(uo6.M0(2131745175, null), true, true);
                } else {
                    dh6Var3.c(uo6.M0(2131754550, null), true, true);
                }
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        yj1 yj1Var = this.W1;
        boolean z = yj1Var.a;
        if ((z || yj1Var.b) && !yj1Var.l && !yj1Var.d) {
            boolean z2 = yj1Var.m;
            dh6 dh6Var4 = this.y2;
            if (z2) {
                dh6Var4.c(uo6.M0(2131747396, null), true, true);
                return;
            }
            dh6Var4.w = false;
            dh6Var4.d(true);
            return;
        }
        d81 d81Var = this.M2;
        if (z) {
            boolean k = mq0.k();
            dh6 dh6Var5 = this.y2;
            if (k) {
                dh6Var5.c(uo6.M0(2131753546, null), true, true);
            } else {
                if (e1()) {
                    i = 2131753580;
                } else {
                    i = 2131753618;
                }
                dh6Var5.c(uo6.M0(i, null), true, true);
            }
            this.A2.i(uo6.M0(2131753619, null), true, true);
            if (d81Var != null) {
                d81Var.i(uo6.M0(2131753580, null), true, true);
            }
        } else if (yj1Var.m) {
            this.A2.i(uo6.M0(2131747396, null), true, true);
            if (d81Var != null) {
                d81Var.i(uo6.M0(2131747396, null), true, true);
            }
            this.y2.c(uo6.M0(2131747396, null), true, true);
        } else if (mq0.k()) {
            if (d81Var != null) {
                d81Var.i(uo6.M0(2131753580, null), true, true);
            }
            this.A2.i(uo6.M0(2131753619, null), true, true);
            this.y2.c(uo6.M0(2131753546, null), true, true);
        } else {
            if (d81Var != null) {
                d81Var.i(uo6.M0(2131747396, null), true, true);
            }
            this.A2.i(uo6.M0(2131747396, null), true, true);
            this.y2.c(uo6.M0(2131747396, null), true, true);
        }
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(uo6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!yuc.h(this.a).p() && !cq7.w1(this.a).S3() && !this.H2) {
                    this.y2.n.setText(uo6.M0(2131748841, null));
                    oh6 oh6Var = this.G2;
                    if (oh6Var != null) {
                        int i2 = oh6Var.b;
                        int i3 = i2 + 1;
                        int i4 = oh6Var.c;
                        if (i3 == i4) {
                            this.y2.setIcon(2131623936);
                            return;
                        }
                        if (i2 != 0 && i4 != 0) {
                            float f = i4 / i2;
                            if (f >= 1.6f && f <= 2.5f) {
                                this.y2.setIcon(2131624002);
                                return;
                            }
                        }
                        dh6 dh6Var = this.y2;
                        dh6Var.J.p = null;
                        dh6Var.L.setVisibility(8);
                        return;
                    }
                    dh6 dh6Var2 = this.y2;
                    dh6Var2.J.p = null;
                    dh6Var2.L.setVisibility(8);
                    return;
                }
                this.y2.n.setText(uo6.M0(2131747396, null));
                dh6 dh6Var3 = this.y2;
                dh6Var3.J.p = null;
                dh6Var3.L.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new nr2(2131232119, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) uo6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        boolean k = mq0.k();
        dh6 dh6Var4 = this.y2;
        int i5 = 2131753618;
        if (k) {
            p09 p09Var = dh6Var4.n;
            yj1 yj1Var = this.W1;
            if (yj1Var != null && yj1Var.d) {
                M0 = uo6.M0(2131753546, null);
            } else {
                if (e1()) {
                    i5 = 2131753580;
                }
                M0 = uo6.M0(i5, null);
            }
            p09Var.setText(M0);
            yj1 yj1Var2 = this.W1;
            if (yj1Var2 != null && yj1Var2.m) {
                this.y2.n.setText(uo6.M0(2131747396, null));
                return;
            }
            return;
        }
        p09 p09Var2 = dh6Var4.n;
        if (e1()) {
            i5 = 2131753580;
        }
        p09Var2.setText(uo6.M0(i5, null));
    }

    public final void t1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph6.t1():void");
    }
}
