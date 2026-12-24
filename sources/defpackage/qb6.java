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
public class qb6 extends sz0 implements tw7 {
    public static final int N2 = 0;
    public fh9 A2;
    public final e B2;
    public wb C2;
    public pb6 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final on4 G2;
    public Runnable H2;
    public int I2;
    public final l61 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public fi1 T1;
    public ob6 U1;
    public boolean V1;
    public boolean W1;
    public yd2 X1;
    public final int Y1;
    public final ArrayList Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public ArrayList l2;
    public boolean m2;
    public int n2;
    public nb6 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public eb6 v2;
    public final TextView w2;
    public l61 x2;
    public Runnable y2;
    public boolean z2;

    public qb6(int i, int i2, k0c k0cVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), k0cVar);
        this.Q1 = -1;
        this.W1 = false;
        this.Z1 = new ArrayList();
        this.c2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.n2 = -1;
        this.p2 = new HashSet();
        this.q2 = new ArrayList();
        this.r2 = new ArrayList();
        this.s2 = new ArrayList();
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.z2 = false;
        this.I2 = 0;
        this.L2 = -4;
        G(p0c.u0(p0c.b5, this.H0));
        this.K2 = this.F0;
        this.B2 = eVar;
        this.a = i2;
        this.Y1 = i;
        S0();
        t1();
        if (i == 2) {
            this.z2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new za6(this, (byte) 0));
        } else if (i == 5) {
            this.z2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getInactiveChannels(), new za6(this, (byte) 2));
        }
        s1();
        if (i == 32 || d1()) {
            on4 on4Var = new on4(getContext());
            this.G2 = on4Var;
            this.c.addView(on4Var, n6f.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            wb wbVar = this.C2;
            if (wbVar != null) {
                ((ViewGroup) wbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(bm.o());
            textView.setText(this.v2.getTextView().getText());
            r1c.X(textView, p0c.Bi, k0cVar);
            textView.setOnClickListener(new ya6(this, (byte) 0));
            int M = bm.M(8.0f);
            int i3 = p0c.xi;
            int u0 = p0c.u0(i3, k0cVar);
            int i4 = p0c.X5;
            int p = fp2.p(p0c.u0(i4, k0cVar), 120);
            tx9 h0 = p0c.h0(M, M, M, M, u0, p, p);
            n1c M2 = r1c.M(i3);
            n1c g = r1c.g(i4, 120);
            textView.setBackground(h0);
            r1c.j(textView, h0, M2, g, k0cVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            l61 l61Var = new l61(k0cVar, context, true);
            this.J2 = l61Var;
            l61Var.k();
            l61Var.i(wi6.M0(2131753612, null), false, true);
            l61Var.setOnClickListener(new ya6(this, (byte) 1));
            this.b.addView(l61Var, n6f.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new ab6(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new ab6(this, (byte) 4));
    }

    public static pb6 b1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = pk7.u1(i2).n4.s1.f();
            obj.f = pk7.u1(i2).n4.t1.f();
            obj.a = 2131232215;
            obj.b = wi6.a0("LimitReachedPinDialogs", null, 2131748623, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedPinDialogsPremium", null, 2131748621, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedPinDialogsLocked", null, 2131748622, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = pk7.u1(i2).n4.w2.f();
            obj.f = pk7.u1(i2).n4.x2.f();
            obj.a = 2131232215;
            obj.b = wi6.a0(null, null, 2131748620, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0(null, null, 2131748618, Integer.valueOf(obj.f));
            obj.d = wi6.a0(null, null, 2131748619, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = pk7.u1(i2).n4.w3.f();
            obj.f = pk7.u1(i2).n4.u1.f();
            obj.a = 2131232214;
            obj.b = wi6.a0("LimitReachedPublicLinks", null, 2131748616, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedPublicLinksPremium", null, 2131748614, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedPublicLinksLocked", null, 2131748615, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = pk7.u1(i2).n4.J1.f();
            obj.f = pk7.u1(i2).n4.I3.f();
            obj.a = 2131232214;
            obj.b = wi6.a0("LimitReachedFolderLinks", null, 2131748629, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedFolderLinksPremium", null, 2131748627, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedFolderLinksLocked", null, 2131748628, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = pk7.u1(i2).n4.S1.f();
            obj.f = pk7.u1(i2).n4.J3.f();
            obj.a = 2131232212;
            obj.b = wi6.a0("LimitReachedSharedFolders", null, 2131748612, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedSharedFoldersPremium", null, 2131748610, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedSharedFoldersLocked", null, 2131748611, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = pk7.u1(i2).n4.o1.f();
            obj.f = pk7.u1(i2).n4.p1.f();
            obj.a = 2131232212;
            obj.b = wi6.a0("LimitReachedFolders", null, 2131748626, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedFoldersPremium", null, 2131748624, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedFoldersLocked", null, 2131748625, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = pk7.u1(i2).n4.q1.f();
            obj.f = pk7.u1(i2).n4.r1.f();
            obj.a = 2131232211;
            obj.b = wi6.a0("LimitReachedChatInFolders", null, 2131748644, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedChatInFoldersPremium", null, 2131748642, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedChatInFoldersLocked", null, 2131748643, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = pk7.u1(i2).n4.A3.f();
            obj.f = pk7.u1(i2).n4.B3.f();
            obj.a = 2131232213;
            obj.b = wi6.a0("LimitReachedCommunities", null, 2131748641, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedCommunitiesPremium", null, 2131748639, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedCommunitiesLocked", null, 2131748640, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232212;
            obj.b = wi6.a0("LimitReachedFileSize", null, 2131748632, "2 GB", "4 GB");
            obj.c = wi6.a0("LimitReachedFileSizePremium", null, 2131748630, "4 GB");
            obj.d = wi6.a0("LimitReachedFileSizeLocked", null, 2131748631, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232210;
            obj.b = wi6.a0("LimitReachedAccounts", null, 2131748646, 3, Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedAccountsPremium", null, 2131748645, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedAccountsPremium", null, 2131748645, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232214;
            obj.b = wi6.a0("LimitReachedAccounts", null, 2131748646, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = pk7.u1(i2).n4.K1.f();
            obj.f = pk7.u1(i2).n4.L1.f();
            obj.a = 2131232216;
            obj.b = wi6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + wi6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = wi6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = wi6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = pk7.u1(i2).n4.O1.f();
            obj.f = pk7.u1(i2).n4.P1.f();
            obj.a = 2131232216;
            obj.b = wi6.a0("LimitReachedStoriesWeekly", null, 2131748598, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748597, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748597, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = pk7.u1(i2).n4.Q1.f();
            obj.f = pk7.u1(i2).n4.R1.f();
            obj.a = 2131232216;
            obj.b = wi6.a0("LimitReachedStoriesMonthly", null, 2131748600, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748599, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748599, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = pk7.u1(i2).n4.Q1.f();
            obj.f = pk7.u1(i2).n4.R1.f();
            obj.a = 2131231132;
            obj.b = wi6.a0("LimitReachedStoriesMonthly", null, 2131748600, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = wi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748599, Integer.valueOf(obj.f));
            obj.d = wi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748599, Integer.valueOf(obj.e));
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

    public static void j1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, fi1 fi1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && fi1Var != null && eVar.getContext() != null) {
            qb6 qb6Var = new qb6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            qb6Var.n1(fi1Var);
            qb6Var.m1(tL_premium_boostsStatus, true);
            qb6Var.o1(j);
            if (z) {
                eVar.showDialog(qb6Var);
            } else {
                qb6Var.show();
            }
        }
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        return new ib6(this);
    }

    @Override
    public final CharSequence F0() {
        int i = this.Y1;
        if (i != 11) {
            if (i != 34) {
                if (i != 35) {
                    int i2 = 2131753612;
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
                            return wi6.M0(2131743351, null);
                        case 19:
                        case 30:
                            if (!e1()) {
                                i2 = 2131753650;
                            }
                            return wi6.M0(i2, null);
                        case 31:
                            return wi6.M0(2131753587, null);
                        case 32:
                            return wi6.M0(2131753612, null);
                        default:
                            return wi6.M0(2131748647, null);
                    }
                }
                return wi6.M0(2131743351, null);
            }
            return wi6.M0(2131752597, null);
        }
        return wi6.M0(2131752364, null);
    }

    @Override
    public final void L0(oya oyaVar) {
        int i;
        Context context = oyaVar.getContext();
        l61 l61Var = new l61(this.H0, context, true);
        this.x2 = l61Var;
        l61Var.setFlickeringLoading(true);
        this.x2.i(wi6.M0(2131753651, null), false, true);
        this.x2.setOnClickListener(new ya6(this, (byte) 2));
        eb6 eb6Var = new eb6(this, context, this.H0);
        this.v2 = eb6Var;
        bdf.b(eb6Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            wb wbVar = new wb((byte) 20, context, this);
            this.C2 = wbVar;
            r1c.h(p0c.b5, this.H0, wbVar);
            oyaVar.addView(this.C2, n6f.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        eb6 eb6Var2 = this.v2;
        float f = (this.s0 / bm.p) + 16.0f;
        oyaVar.addView(eb6Var2, n6f.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = bm.M(72.0f);
        bi9 bi9Var = this.j1;
        bi9Var.setPadding(0, 0, 0, M);
        bi9Var.setClipToPadding(false);
        bi9Var.setClipChildren(false);
        bi9Var.setOnItemClickListener(new wk4(this, (byte) 10));
        bi9Var.setOnItemLongClickListener(new bb6(this, (byte) 2));
        this.v2.y.setOnClickListener(new sy5(this, context, (byte) 6));
        this.v2.r.setOnClickListener(new ya6(this, (byte) 3));
        this.A2 = new fh9(bi9Var, true);
    }

    public final void U0(final rh6 rh6Var, boolean z) {
        if (rh6Var.a() && !z) {
            return;
        }
        rh6Var.setLoading(true);
        pk7.u1(this.a).G0();
        long j = this.R1;
        int i = this.T1.g;
        vo0.a(-j, Arrays.asList(Integer.valueOf(i)), new cqc(this) {
            public final qb6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                rh6 rh6Var2 = rh6Var;
                qb6 qb6Var = this.b;
                switch (b) {
                    case 0:
                        pk7.u1(qb6Var.a).G0().a(qb6Var.R1, new rd(qb6Var, rh6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                bm.h3(new n86(qb6Var, rh6Var2, (byte) 4), intValue * 1000);
                                return;
                            }
                            fo0.g(intValue);
                        }
                        rh6Var2.setLoading(false);
                        return;
                }
            }
        }, new cqc(this) {
            public final qb6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                rh6 rh6Var2 = rh6Var;
                qb6 qb6Var = this.b;
                switch (b) {
                    case 0:
                        pk7.u1(qb6Var.a).G0().a(qb6Var.R1, new rd(qb6Var, rh6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                bm.h3(new n86(qb6Var, rh6Var2, (byte) 4), intValue * 1000);
                                return;
                            }
                            fo0.g(intValue);
                        }
                        rh6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void V0() {
        if (this.x2.isAttachedToWindow()) {
            U0(this.x2, false);
            return;
        }
        l61 l61Var = this.J2;
        if (l61Var != null && l61Var.isAttachedToWindow()) {
            U0(l61Var, false);
        } else {
            U0(this.v2, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.S1.boost_url;
        }
        int i = this.a;
        long j = this.R1;
        pk7 u1 = pk7.u1(i);
        long j2 = -j;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(bf2.K(M0, false))) {
            return "https://t.me/boost/" + bf2.K(M0, false);
        }
        return j47.n(j2, "https://t.me/boost/?c=");
    }

    public final String Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.Y1 == 32) {
            TLRPC.Chat a1 = a1();
            TLRPC.ChatFull N0 = pk7.u1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (a1 == null) {
                str2 = "";
            } else {
                str2 = a1.title;
            }
            return wi6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            if (e1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = wi6.M0(i2, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752315;
        if (f1() && this.S1.next_level_boosts != 0 && z) {
            if (e1()) {
                i3 = 2131749092;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return wi6.a0(null, null, i3, str, wi6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752417;
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                if (e1()) {
                    i = 2131749165;
                } else {
                    i = 2131752418;
                }
                return wi6.a0(null, null, i, new Object[0]);
            }
            if (e1()) {
                i5 = 2131749164;
            }
            return wi6.a0(null, null, i5, Integer.valueOf(this.S1.level), wi6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (e1()) {
                    i3 = 2131749092;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return wi6.a0(null, null, i3, str, wi6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (e1()) {
                    i5 = 2131749164;
                }
                return wi6.a0(null, null, i5, Integer.valueOf(this.S1.level), wi6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (e1()) {
                    i3 = 2131749092;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return wi6.a0(null, null, i3, str, wi6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (e1()) {
                i3 = 2131749092;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return wi6.a0(null, null, i3, str, wi6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (e1()) {
                i5 = 2131749164;
            }
            return wi6.a0(null, null, i5, Integer.valueOf(this.S1.level), wi6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (e1()) {
                i3 = 2131749092;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return wi6.a0(null, null, i3, str, wi6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Z0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return wi6.a0("BoostsMaxLevelReached", null, 2131753145, new Object[0]);
        }
        int i3 = 2131753650;
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            if (e1()) {
                i3 = 2131753612;
            }
            return wi6.M0(i3, null);
        }
        boolean z = this.V1;
        int i4 = this.Y1;
        if (z) {
            if (i4 == 32) {
                if (e1()) {
                    i3 = 2131753612;
                }
                return wi6.M0(i3, null);
            }
            TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-this.R1));
            if (this.T1.d) {
                return wi6.a0("YouBoostedChannel2", null, 2131742214, M0.title);
            }
            if (e1()) {
                i3 = 2131753612;
            }
            return wi6.M0(i3, null);
        } else if (i4 == 32) {
            if (e1()) {
                i3 = 2131753612;
            }
            return wi6.M0(i3, null);
        } else if (this.T1.d) {
            if (e1()) {
                i2 = 2131742213;
            } else {
                i2 = 2131742215;
            }
            return wi6.M0(i2, null);
        } else {
            if (e1()) {
                i = 2131753514;
            } else {
                i = 2131753515;
            }
            return wi6.M0(i, null);
        }
    }

    public final TLRPC.Chat a1() {
        return pk7.u1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean d1() {
        int i = this.Y1;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == xw7.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.n1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof qa2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) xr1.p(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) xr1.p(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) xr1.p(4, fragmentStack);
                }
                if (eVar instanceof eb2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).b0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).b0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    fo0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                fo0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof zv1) && booleanValue) {
                fo0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof fj1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof zv1) && !(eVar5 instanceof om3)) {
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
                        ((ActionBarLayout) eVar3.getParentLayout()).b0((e) obj, false);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    fo0.f(eVar4, chat, true);
                }
            } else {
                xnb xnbVar = xnb.H2;
                if (booleanValue) {
                    if (xnbVar != null && xnbVar.d) {
                        zv1 fa = zv1.fa(-chat.id);
                        LaunchActivity.R().presentFragment(fa, false, false);
                        xnb.w();
                        dismiss();
                        fo0.f(fa, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) xr1.p(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof zv1) {
                        fo0.f(eVar4, chat, true);
                    }
                } else if (xnbVar != null && xnbVar.d) {
                    zv1 fa2 = zv1.fa(-chat.id);
                    LaunchActivity.R().presentFragment(fa2, false, false);
                    xnb.w();
                    dismiss();
                    fo0.f(fa2, chat, false);
                } else {
                    dismiss();
                    fo0.f(LaunchActivity.R(), chat, false);
                }
            }
        } else if (i == xw7.X2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.T1 != null) {
                this.S1.boosts += intValue;
                if (this.Y1 == 32 && (N0 = pk7.u1(this.a).N0(-this.R1)) != null) {
                    N0.boosts_applied += intValue;
                }
                g1();
                m1(tL_premium_boostsStatus, this.V1);
                fi1 fi1Var = this.T1;
                if (this.S1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                fi1Var.m = z;
                fi1Var.l = true;
                fi1Var.a(tL_premium_myBoosts);
                if (i1()) {
                    b41 Q = new j41(this.c, this.H0).Q(2131624053, 30, wi6.G(intValue, "BoostingReassignedFromPlural", wi6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == xw7.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        return !bf2.V(pk7.u1(this.a).M0(Long.valueOf(-this.R1)));
    }

    public final boolean f1() {
        if (d1() && bf2.N(a1())) {
            return true;
        }
        return false;
    }

    public final void g1() {
        int i;
        nb6 nb6Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        nb6Var.b++;
        nb6Var.a = t7f.a((i2 - i) / i3, 0.0f, 1.0f);
        nb6Var.a0 = true;
        nb6Var.b0 = nb6Var.n;
        nb6Var.j(i2, true);
        nb6Var.J.requestLayout();
        nb6Var.requestLayout();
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
        xw7 f6 = xw7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        fi1 fi1Var = this.T1;
        fi1Var.getClass();
        fi1 fi1Var2 = new fi1();
        fi1Var2.a = fi1Var.a;
        fi1Var2.b = fi1Var.b;
        fi1Var2.c = fi1Var.c;
        fi1Var2.d = fi1Var.d;
        fi1Var2.e = fi1Var.e;
        fi1Var2.g = fi1Var.g;
        fi1Var2.h = fi1Var.h;
        fi1Var2.i = fi1Var.i;
        fi1Var2.j = fi1Var.j;
        fi1Var2.k = fi1Var.k;
        fi1Var2.m = fi1Var.m;
        f6.m(xw7.v3, tL_premium_boostsStatus, fi1Var2, Long.valueOf(this.R1));
        l61 l61Var = this.J2;
        if (l61Var != null) {
            TLRPC.ChatFull N0 = pk7.u1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                xw7.f(this.a).m(xw7.u3, new Object[0]);
                dismiss();
                return false;
            }
            l61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        ob6 ob6Var = this.U1;
        tn0 tn0Var = ob6Var.c;
        int indexOfChild = ob6Var.indexOfChild(ob6Var.b);
        qb6 qb6Var = ob6Var.e;
        if (qb6Var.V1) {
            int indexOfChild2 = ob6Var.indexOfChild(ob6Var.d);
            ob6Var.removeView(ob6Var.d);
            ob6Var.d.removeView(ob6Var.a);
            ob6Var.d.removeView(tn0Var);
            LinearLayout linearLayout = new LinearLayout(ob6Var.getContext());
            ob6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            ob6Var.d.setWeightSum(1.0f);
            ob6Var.d.addView(ob6Var.a, n6f.p(-2, -2, 1.0f, 0));
            ob6Var.d.addView(tn0Var, n6f.t(-2, -2, 48, 0, 2, 0, 0));
            ob6Var.addView(ob6Var.d, indexOfChild2, n6f.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = ob6Var.indexOfChild(ob6Var.a);
            ob6Var.removeView(ob6Var.a);
            TextView textView = new TextView(ob6Var.getContext());
            ob6Var.a = textView;
            textView.setTypeface(bm.o());
            ob6Var.a.setTextSize(1, 20.0f);
            r1c.X(ob6Var.a, p0c.A6, qb6Var.H0);
            ob6Var.a.setGravity(17);
            ob6Var.addView(ob6Var.a, indexOfChild3, n6f.t(-2, -2, 1, 0, 22, 0, 0));
        }
        ob6Var.removeView(ob6Var.b);
        TextView textView2 = new TextView(ob6Var.getContext());
        ob6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = ob6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), ob6Var.b.getLineSpacingMultiplier() * 1.1f);
        ob6Var.b.setGravity(1);
        r1c.X(ob6Var.b, p0c.A6, qb6Var.H0);
        ob6Var.addView(ob6Var.b, indexOfChild, n6f.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Z0());
        TextView textView4 = this.U1.b;
        gs gsVar = pk7.u1(this.a).n4;
        boolean e1 = e1();
        int i9 = this.Y1;
        String str = null;
        if (i9 == 20) {
            if (e1) {
                i8 = 2131749090;
            } else {
                i8 = 2131752312;
            }
            str = wi6.a0(null, null, i8, Integer.valueOf(W0()));
        } else if (i9 == 24) {
            if (e1) {
                i7 = 2131749086;
            } else {
                i7 = 2131752309;
            }
            str = wi6.a0(null, null, i7, Integer.valueOf(W0()));
        } else if (i9 == 29) {
            str = wi6.a0(null, null, 2131749089, Integer.valueOf(gsVar.s2.f()));
        } else if (i9 == 30) {
            str = wi6.a0(null, null, 2131752306, Integer.valueOf(gsVar.i2.f()));
        } else if (i9 == 35) {
            str = wi6.a0(null, null, 2131752313, Integer.valueOf(gsVar.j2.f()));
        } else if (i9 == 25) {
            if (e1) {
                f5 = gsVar.r2.f();
                i6 = 2131749087;
            } else {
                f5 = gsVar.m2.f();
                i6 = 2131752310;
            }
            str = wi6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (e1) {
                f4 = gsVar.r2.f();
                i5 = 2131749082;
            } else {
                f4 = gsVar.m2.f();
                i5 = 2131752304;
            }
            str = wi6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (e1) {
                i4 = 2131749084;
            } else {
                i4 = 2131752307;
            }
            str = wi6.a0(null, null, i4, Integer.valueOf(gsVar.k2.f()));
        } else if (i9 == 28) {
            if (e1) {
                f3 = gsVar.t2.f();
                i3 = 2131749085;
            } else {
                f3 = gsVar.l2.f();
                i3 = 2131752308;
            }
            str = wi6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (e1) {
                f2 = gsVar.q2.f();
                i2 = 2131749083;
            } else {
                f2 = gsVar.u2.f();
                i2 = 2131752305;
            }
            str = wi6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (e1) {
                f = gsVar.n2.f();
                i = 2131749088;
            } else {
                f = gsVar.v2.f();
                i = 2131752311;
            }
            str = wi6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(bm.W2(str));
        r1();
        on4 on4Var = this.G2;
        on4Var.c(false);
        try {
            on4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.U1.c.a(this.T1.i, true);
        this.j1.E0(0);
        if (i9 == 32) {
            this.U1.c.setVisibility(8);
        }
        return true;
    }

    public final void k1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String G = wi6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        de deVar = alertDialog$Builder.a;
        deVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                deVar.U = bm.W2(wi6.a0("RevokeLinkAlertChannel", null, 2131745610, pk7.u1(i).P2 + "/" + bf2.K(chat, false), chat.title));
            } else {
                deVar.U = bm.W2(wi6.a0("RevokeLinkAlert", null, 2131745611, pk7.u1(i).P2 + "/" + bf2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            deVar.U = bm.W2(wi6.a0("RevokeLinksAlertChannel", null, 2131745607, new Object[0]));
        } else {
            deVar.U = bm.W2(wi6.a0("RevokeLinksAlert", null, 2131745608, new Object[0]));
        }
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131745613, null), new t64(this, arrayList, (byte) 18));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, this.H0);
        }
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.K2 && (u0 = p0c.u0(p0c.b5, this.H0)) != this.F0) {
                this.F0 = u0;
                this.K2 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.M2)) {
            str = this.M2;
        } else {
            TLRPC.ChatFull N0 = pk7.u1(this.a).N0(this.F2.id);
            if (N0 == null) {
                dismiss();
                return;
            } else if (this.F2.username != null) {
                str = "@" + this.F2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = N0.exported_invite;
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
        HashSet hashSet = this.p2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long O1 = pk7.u1(this.a).O1(user.id);
            if (O1 <= 0) {
                O1 = qi3.j(pk7.u1(this.a).Q2(user.id));
            }
            if (O1 >= 0) {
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
            dk.Z(this.a, arrayList4, 1, new zh3(this, (byte) 23));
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
            nia b = nia.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            pia.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            bm.g3(new ab6(this, (byte) 2));
        }
        dismiss();
    }

    public final void m1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        t1();
    }

    public final void n1(fi1 fi1Var) {
        this.T1 = fi1Var;
        r1();
        s1();
    }

    public final void o1(long j) {
        this.R1 = j;
        t1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.Y2);
        xw7.f(this.a).b(this, xw7.X2);
        xw7.f(this.a).b(this, xw7.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.Y2);
        xw7.f(this.a).n(this, xw7.X2);
        xw7.f(this.a).n(this, xw7.W2);
    }

    public final void p1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.F2 = chat;
        this.M2 = str;
        if (TextUtils.isEmpty(str) && !bf2.y(3, chat)) {
            z = false;
        } else {
            z = true;
        }
        this.P1 = z;
        this.s2 = new ArrayList(arrayList);
        this.t2 = arrayList2;
        this.u2 = arrayList3;
        HashSet hashSet = this.p2;
        hashSet.clear();
        if (this.P1) {
            ArrayList arrayList4 = this.s2;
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
        int i2 = this.Y1;
        if ((i2 == 11 || i2 == 34) && !pk7.u1(this.a).P3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.s2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    eb6 eb6Var = this.v2;
                    if (eb6Var != null && eb6Var.getParent() != null) {
                        ((ViewGroup) this.v2.getParent()).removeView(this.v2);
                    }
                    wb wbVar = this.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) this.C2.getParent()).removeView(this.C2);
                    }
                    bi9 bi9Var = this.j1;
                    if (bi9Var != null) {
                        bi9Var.setPadding(0, 0, 0, 0);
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
        this.l2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus != null) {
            i = tL_premium_boostsStatus.level + 1;
        } else {
            i = 1;
        }
        if (this.Y1 == 31) {
            i = 1;
        }
        pk7 u1 = pk7.u1(this.a);
        gs gsVar = u1.n4;
        gk7 gk7Var = u1.H3;
        if (gk7Var != null) {
            i2 = gk7Var.e(e1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        gk7 gk7Var2 = u1.I3;
        if (gk7Var2 != null) {
            i3 = gk7Var2.e(e1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (e1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, gsVar.o2.f()), gsVar.q2.f()), gsVar.n2.f()), gsVar.r2.f()), gsVar.t2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, gsVar.k2.f()), gsVar.l2.f()), gsVar.m2.f()), gsVar.u2.f()), gsVar.v2.f()), gsVar.i2.f()), gsVar.j2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            pk7 u12 = pk7.u1(this.a);
            gs gsVar2 = u12.n4;
            if (!e1 && i >= gsVar2.j2.f()) {
                arrayList2.add(kb6.a(2131231831, 2131753647));
            }
            kb6 b = kb6.b(2131231828, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                kb6 b2 = kb6.b(2131231823, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            gk7 gk7Var3 = u12.H3;
            if (gk7Var3 != null) {
                i4 = gk7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            gk7 gk7Var4 = u12.I3;
            if (gk7Var4 != null) {
                i5 = gk7Var4.a(i, e1);
            } else {
                i5 = 0;
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(kb6.b(2131231809, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(kb6.b(2131231817, i4, "BoostFeatureReplyColor"));
            }
            if (!e1 && i >= gsVar2.k2.f()) {
                arrayList2.add(kb6.a(2131231818, 2131753620));
            }
            if (i5 > 0) {
                if (e1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(kb6.b(2131231810, i5, str2));
            }
            if (e1 && i >= gsVar2.s2.f()) {
                arrayList2.add(kb6.a(2131231820, 2131753638));
            }
            if (e1 ? i >= gsVar2.t2.f() : i >= gsVar2.l2.f()) {
                if (e1) {
                    i7 = 2131753624;
                } else {
                    i7 = 2131753625;
                }
                arrayList2.add(kb6.a(2131231811, i7));
            }
            if (e1 && i >= gsVar2.o2.f()) {
                arrayList2.add(kb6.a(2131231834, 2131753615));
            }
            if (e1 ? i >= gsVar2.r2.f() : i >= gsVar2.m2.f()) {
                arrayList2.add(new kb6(2131231827, 2131753634, -1, "1000+", null));
            }
            if (e1 ? i >= gsVar2.q2.f() : i >= gsVar2.u2.f()) {
                if (e1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(kb6.b(2131231835, 8, str));
            }
            if (e1 ? i >= gsVar2.n2.f() : i >= gsVar2.v2.f()) {
                if (e1) {
                    i6 = 2131753639;
                } else {
                    i6 = 2131753640;
                }
                arrayList2.add(kb6.a(2131231813, i6));
            }
            if (!e1 && i >= gsVar2.i2.f()) {
                arrayList2.add(kb6.a(2131231819, 2131753616));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    kb6 kb6Var = (kb6) arrayList.get(i8);
                    kb6 kb6Var2 = (kb6) arrayList2.get(i8);
                    int i9 = kb6Var.e;
                    if (kb6Var2 != null && ((kb6Var.f && i9 > 2) || (kb6Var.a == kb6Var2.a && kb6Var.b == kb6Var2.b && TextUtils.equals(kb6Var.c, kb6Var2.c) && TextUtils.equals(kb6Var.d, kb6Var2.d) && i9 == kb6Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new jb6(i, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void r1() {
        int i;
        String str = null;
        if (this.a2) {
            this.v2.c(wi6.M0(2131748802, null), false, false);
            return;
        }
        int i2 = this.Y1;
        if (i2 != 19 && i2 != 32 && !f1()) {
            HashSet hashSet = this.p2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = wi6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = wi6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
                eb6 eb6Var = this.v2;
                eb6Var.w = false;
                eb6Var.d(true);
                return;
            }
            eb6 eb6Var2 = this.v2;
            if (eb6Var2.L == null) {
                s03 s03Var = new s03(eb6Var2.getContext(), null);
                eb6Var2.L = s03Var;
                s03Var.setGravity(3);
                s03 s03Var2 = eb6Var2.L;
                int i3 = p0c.xi;
                int i4 = p0c.Bi;
                r03 r03Var = s03Var2.a;
                r03Var.u = i3;
                r03Var.v = i4;
                r03Var.b = 0.8f;
                eb6Var2.setClipChildren(false);
                eb6Var2.addView(eb6Var2.L, n6f.e(-1, 24, 16));
            }
            if (!this.P1) {
                this.v2.c(wi6.M0(2131751997, null), true, true);
            } else {
                int size = hashSet.size();
                eb6 eb6Var3 = this.v2;
                if (size > 0) {
                    eb6Var3.c(wi6.M0(2131745203, null), true, true);
                } else {
                    eb6Var3.c(wi6.M0(2131754550, null), true, true);
                }
            }
            this.v2.L.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        fi1 fi1Var = this.T1;
        boolean z = fi1Var.a;
        if ((z || fi1Var.b) && !fi1Var.l && !fi1Var.d) {
            boolean z2 = fi1Var.m;
            eb6 eb6Var4 = this.v2;
            if (z2) {
                eb6Var4.c(wi6.M0(2131747424, null), true, true);
                return;
            }
            eb6Var4.w = false;
            eb6Var4.d(true);
            return;
        }
        l61 l61Var = this.J2;
        if (z) {
            boolean k = vo0.k();
            eb6 eb6Var5 = this.v2;
            if (k) {
                eb6Var5.c(wi6.M0(2131753578, null), true, true);
            } else {
                if (e1()) {
                    i = 2131753612;
                } else {
                    i = 2131753650;
                }
                eb6Var5.c(wi6.M0(i, null), true, true);
            }
            this.x2.i(wi6.M0(2131753651, null), true, true);
            if (l61Var != null) {
                l61Var.i(wi6.M0(2131753612, null), true, true);
            }
        } else if (fi1Var.m) {
            this.x2.i(wi6.M0(2131747424, null), true, true);
            if (l61Var != null) {
                l61Var.i(wi6.M0(2131747424, null), true, true);
            }
            this.v2.c(wi6.M0(2131747424, null), true, true);
        } else if (vo0.k()) {
            if (l61Var != null) {
                l61Var.i(wi6.M0(2131753612, null), true, true);
            }
            this.x2.i(wi6.M0(2131753651, null), true, true);
            this.v2.c(wi6.M0(2131753578, null), true, true);
        } else {
            if (l61Var != null) {
                l61Var.i(wi6.M0(2131747424, null), true, true);
            }
            this.x2.i(wi6.M0(2131747424, null), true, true);
            this.v2.c(wi6.M0(2131747424, null), true, true);
        }
    }

    public final void s1() {
        String M0;
        if (this.a2) {
            this.v2.c(wi6.M0(2131748802, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !f1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!znc.h(this.a).p() && !pk7.u1(this.a).P3() && !this.E2) {
                    this.v2.n.setText(wi6.M0(2131748871, null));
                    pb6 pb6Var = this.D2;
                    if (pb6Var != null) {
                        int i2 = pb6Var.e;
                        int i3 = i2 + 1;
                        int i4 = pb6Var.f;
                        if (i3 == i4) {
                            this.v2.setIcon(2131623936);
                            return;
                        }
                        if (i2 != 0 && i4 != 0) {
                            float f = i4 / i2;
                            if (f >= 1.6f && f <= 2.5f) {
                                this.v2.setIcon(2131624002);
                                return;
                            }
                        }
                        eb6 eb6Var = this.v2;
                        eb6Var.G.p = null;
                        eb6Var.I.setVisibility(8);
                        return;
                    }
                    eb6 eb6Var2 = this.v2;
                    eb6Var2.G.p = null;
                    eb6Var2.I.setVisibility(8);
                    return;
                }
                this.v2.n.setText(wi6.M0(2131747424, null));
                eb6 eb6Var3 = this.v2;
                eb6Var3.G.p = null;
                eb6Var3.I.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new gp2(2131232118, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) wi6.M0(2131751718, null));
            this.v2.n.setText(spannableStringBuilder);
            return;
        }
        boolean k = vo0.k();
        eb6 eb6Var4 = this.v2;
        int i5 = 2131753650;
        if (k) {
            av8 av8Var = eb6Var4.n;
            fi1 fi1Var = this.T1;
            if (fi1Var != null && fi1Var.d) {
                M0 = wi6.M0(2131753578, null);
            } else {
                if (e1()) {
                    i5 = 2131753612;
                }
                M0 = wi6.M0(i5, null);
            }
            av8Var.setText(M0);
            fi1 fi1Var2 = this.T1;
            if (fi1Var2 != null && fi1Var2.m) {
                this.v2.n.setText(wi6.M0(2131747424, null));
                return;
            }
            return;
        }
        av8 av8Var2 = eb6Var4.n;
        if (e1()) {
            i5 = 2131753612;
        }
        av8Var2.setText(wi6.M0(i5, null));
    }

    public final void t1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb6.t1():void");
    }
}
