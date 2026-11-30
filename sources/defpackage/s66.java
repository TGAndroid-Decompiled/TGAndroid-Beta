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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class s66 extends oy0 implements hq7 {
    public static final int R2 = 0;
    public final TextView A2;
    public d51 B2;
    public Runnable C2;
    public boolean D2;
    public w99 E2;
    public final e F2;
    public tb G2;
    public r66 H2;
    public boolean I2;
    public TLRPC.Chat J2;
    public final uk4 K2;
    public Runnable L2;
    public int M2;
    public final d51 N2;
    public int O2;
    public int P2;
    public String Q2;
    public int S1;
    public boolean T1;
    public int U1;
    public long V1;
    public TL_stories.TL_premium_boostsStatus W1;
    public yg1 X1;
    public q66 Y1;
    public boolean Z1;
    public boolean a2;
    public fc2 b2;
    public final int c2;
    public final ArrayList d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public ArrayList p2;
    public boolean q2;
    public int r2;
    public p66 s2;
    public final HashSet t2;
    public final ArrayList u2;
    public final ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public ArrayList y2;
    public g66 z2;

    public s66(int i, int i2, trb trbVar, Context context, e eVar) {
        super(context, eVar, false, h1(i), trbVar);
        this.U1 = -1;
        this.a2 = false;
        this.d2 = new ArrayList();
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.l2 = -1;
        this.m2 = -1;
        this.n2 = -1;
        this.o2 = -1;
        this.r2 = -1;
        this.t2 = new HashSet();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.D2 = false;
        this.M2 = 0;
        this.P2 = -4;
        K(xrb.v0(xrb.h5, this.J0));
        this.O2 = this.H0;
        this.F2 = eVar;
        this.a = i2;
        this.c2 = i;
        X0();
        y1();
        if (i == 2) {
            this.D2 = true;
            y1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new a66(this, (byte) 0));
        } else if (i == 5) {
            this.D2 = true;
            y1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new a66(this, (byte) 2));
        }
        x1();
        if (i == 32 || i1()) {
            uk4 uk4Var = new uk4(getContext());
            this.K2 = uk4Var;
            this.c.addView(uk4Var, rwe.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.z2.getParent()).removeView(this.z2);
            tb tbVar = this.G2;
            if (tbVar != null) {
                ((ViewGroup) tbVar.getParent()).removeView(this.G2);
            }
            this.n1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.A2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(hl.o());
            textView.setText(this.z2.getTextView().getText());
            vsb.X(textView, xrb.Ji, trbVar);
            textView.setOnClickListener(new z56(this, (byte) 0));
            int M = hl.M(8.0f);
            int i3 = xrb.Fi;
            int v0 = xrb.v0(i3, trbVar);
            int i4 = xrb.d6;
            int o = fn2.o(xrb.v0(i4, trbVar), 120);
            hf0 i0 = xrb.i0(M, M, M, M, v0, o, o);
            rsb M2 = vsb.M(i3);
            rsb g = vsb.g(i4, 120);
            textView.setBackground(i0);
            vsb.j(textView, i0, M2, g, trbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.z2.getParent()).removeView(this.z2);
            d51 d51Var = new d51(trbVar, context, true);
            this.N2 = d51Var;
            d51Var.k();
            d51Var.i(xd6.M0(2131753610, null), false, true);
            d51Var.setOnClickListener(new z56(this, (byte) 1));
            this.b.addView(d51Var, rwe.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new b66(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new b66(this, (byte) 4));
    }

    public static r66 g1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = ef7.s1(i2).l4.m1.f();
            obj.f = ef7.s1(i2).l4.n1.f();
            obj.a = 2131232209;
            obj.b = xd6.a0("LimitReachedPinDialogs", null, 2131748700, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedPinDialogsPremium", null, 2131748698, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedPinDialogsLocked", null, 2131748699, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = ef7.s1(i2).l4.q2.f();
            obj.f = ef7.s1(i2).l4.r2.f();
            obj.a = 2131232209;
            obj.b = xd6.a0(null, null, 2131748697, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0(null, null, 2131748695, Integer.valueOf(obj.f));
            obj.d = xd6.a0(null, null, 2131748696, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = ef7.s1(i2).l4.q3.f();
            obj.f = ef7.s1(i2).l4.o1.f();
            obj.a = 2131232208;
            obj.b = xd6.a0("LimitReachedPublicLinks", null, 2131748693, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedPublicLinksPremium", null, 2131748691, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedPublicLinksLocked", null, 2131748692, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = ef7.s1(i2).l4.D1.f();
            obj.f = ef7.s1(i2).l4.C3.f();
            obj.a = 2131232208;
            obj.b = xd6.a0("LimitReachedFolderLinks", null, 2131748706, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedFolderLinksPremium", null, 2131748704, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedFolderLinksLocked", null, 2131748705, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = ef7.s1(i2).l4.M1.f();
            obj.f = ef7.s1(i2).l4.D3.f();
            obj.a = 2131232206;
            obj.b = xd6.a0("LimitReachedSharedFolders", null, 2131748689, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedSharedFoldersPremium", null, 2131748687, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedSharedFoldersLocked", null, 2131748688, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = ef7.s1(i2).l4.i1.f();
            obj.f = ef7.s1(i2).l4.j1.f();
            obj.a = 2131232206;
            obj.b = xd6.a0("LimitReachedFolders", null, 2131748703, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedFoldersPremium", null, 2131748701, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedFoldersLocked", null, 2131748702, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = ef7.s1(i2).l4.k1.f();
            obj.f = ef7.s1(i2).l4.l1.f();
            obj.a = 2131232205;
            obj.b = xd6.a0("LimitReachedChatInFolders", null, 2131748721, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedChatInFoldersPremium", null, 2131748719, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedChatInFoldersLocked", null, 2131748720, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = ef7.s1(i2).l4.u3.f();
            obj.f = ef7.s1(i2).l4.v3.f();
            obj.a = 2131232207;
            obj.b = xd6.a0("LimitReachedCommunities", null, 2131748718, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedCommunitiesPremium", null, 2131748716, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedCommunitiesLocked", null, 2131748717, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232206;
            obj.b = xd6.a0("LimitReachedFileSize", null, 2131748709, "2 GB", "4 GB");
            obj.c = xd6.a0("LimitReachedFileSizePremium", null, 2131748707, "4 GB");
            obj.d = xd6.a0("LimitReachedFileSizeLocked", null, 2131748708, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232204;
            obj.b = xd6.a0("LimitReachedAccounts", null, 2131748723, 3, Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedAccountsPremium", null, 2131748722, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedAccountsPremium", null, 2131748722, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232208;
            obj.b = xd6.a0("LimitReachedAccounts", null, 2131748723, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = ef7.s1(i2).l4.E1.f();
            obj.f = ef7.s1(i2).l4.F1.f();
            obj.a = 2131232210;
            obj.b = xd6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + xd6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = xd6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = xd6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = ef7.s1(i2).l4.I1.f();
            obj.f = ef7.s1(i2).l4.J1.f();
            obj.a = 2131232210;
            obj.b = xd6.a0("LimitReachedStoriesWeekly", null, 2131748675, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748674, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748674, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = ef7.s1(i2).l4.K1.f();
            obj.f = ef7.s1(i2).l4.L1.f();
            obj.a = 2131232210;
            obj.b = xd6.a0("LimitReachedStoriesMonthly", null, 2131748677, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = ef7.s1(i2).l4.K1.f();
            obj.f = ef7.s1(i2).l4.L1.f();
            obj.a = 2131231132;
            obj.b = xd6.a0("LimitReachedStoriesMonthly", null, 2131748677, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = xd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.f));
            obj.d = xd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.e));
            return obj;
        }
    }

    public static boolean h1(int i) {
        if (i != 0 && i != 33 && i != 3 && i != 4 && i != 6 && i != 7 && i != 12 && i != 13 && i != 14 && i != 15 && i != 16) {
            return false;
        }
        return true;
    }

    public static String m1(int i) {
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

    public static void o1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yg1 yg1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && yg1Var != null && eVar.getContext() != null) {
            s66 s66Var = new s66(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            s66Var.s1(yg1Var);
            s66Var.r1(tL_premium_boostsStatus, true);
            s66Var.t1(j);
            if (z) {
                eVar.showDialog(s66Var);
            } else {
                s66Var.show();
            }
        }
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        return new k66(this);
    }

    @Override
    public final CharSequence K0() {
        int i = this.c2;
        if (i != 11) {
            if (i != 34) {
                if (i != 35) {
                    int i2 = 2131753610;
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
                            return xd6.M0(2131743521, null);
                        case 19:
                        case 30:
                            if (!j1()) {
                                i2 = 2131753648;
                            }
                            return xd6.M0(i2, null);
                        case 31:
                            return xd6.M0(2131753585, null);
                        case 32:
                            return xd6.M0(2131753610, null);
                        default:
                            return xd6.M0(2131748724, null);
                    }
                }
                return xd6.M0(2131743521, null);
            }
            return xd6.M0(2131752595, null);
        }
        return xd6.M0(2131752365, null);
    }

    @Override
    public final void Q0(rqa rqaVar) {
        int i;
        Context context = rqaVar.getContext();
        d51 d51Var = new d51(this.J0, context, true);
        this.B2 = d51Var;
        d51Var.setFlickeringLoading(true);
        this.B2.i(xd6.M0(2131753649, null), false, true);
        this.B2.setOnClickListener(new z56(this, (byte) 2));
        g66 g66Var = new g66(this, context, this.J0);
        this.z2 = g66Var;
        c3f.b(g66Var, 0.02f, 1.2f);
        if (!this.s1 && (i = this.c2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            tb tbVar = new tb((byte) 20, context, this);
            this.G2 = tbVar;
            vsb.h(xrb.h5, this.J0, tbVar);
            rqaVar.addView(this.G2, rwe.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        g66 g66Var2 = this.z2;
        float f = (this.u0 / hl.p) + 16.0f;
        rqaVar.addView(g66Var2, rwe.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = hl.M(72.0f);
        ra9 ra9Var = this.n1;
        ra9Var.setPadding(0, 0, 0, M);
        ra9Var.setClipToPadding(false);
        ra9Var.setClipChildren(false);
        ra9Var.setOnItemClickListener(new di4(this, (byte) 9));
        ra9Var.setOnItemLongClickListener(new c66(this, (byte) 2));
        this.z2.w.setOnClickListener(new yx5(this, context, (byte) 3));
        this.z2.h.setOnClickListener(new z56(this, (byte) 3));
        this.E2 = new w99(ra9Var, true);
    }

    public final void Z0(final sc6 sc6Var, boolean z) {
        if (sc6Var.a() && !z) {
            return;
        }
        sc6Var.setLoading(true);
        ef7.s1(this.a).G0();
        long j = this.V1;
        int i = this.X1.g;
        on0.a(-j, Arrays.asList(Integer.valueOf(i)), new ngc(this) {
            public final s66 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                sc6 sc6Var2 = sc6Var;
                s66 s66Var = this.b;
                switch (b) {
                    case 0:
                        ef7.s1(s66Var.a).G0().a(s66Var.V1, new ft(s66Var, sc6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                hl.e3(new f66(s66Var, sc6Var2, (byte) 0), intValue * 1000);
                                return;
                            }
                            ym0.g(intValue);
                        }
                        sc6Var2.setLoading(false);
                        return;
                }
            }
        }, new ngc(this) {
            public final s66 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                sc6 sc6Var2 = sc6Var;
                s66 s66Var = this.b;
                switch (b) {
                    case 0:
                        ef7.s1(s66Var.a).G0().a(s66Var.V1, new ft(s66Var, sc6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                hl.e3(new f66(s66Var, sc6Var2, (byte) 0), intValue * 1000);
                                return;
                            }
                            ym0.g(intValue);
                        }
                        sc6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void a1() {
        if (this.B2.isAttachedToWindow()) {
            Z0(this.B2, false);
            return;
        }
        d51 d51Var = this.N2;
        if (d51Var != null && d51Var.isAttachedToWindow()) {
            Z0(d51Var, false);
        } else {
            Z0(this.z2, false);
        }
    }

    public int b1() {
        return 0;
    }

    public final String c1() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.W1.boost_url;
        }
        int i = this.a;
        long j = this.V1;
        ef7 s1 = ef7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(gd2.K(M0, false))) {
            return "https://t.me/boost/" + gd2.K(M0, false);
        }
        return uv6.n(j2, "https://t.me/boost/?c=");
    }

    public final String d1(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.c2 == 32) {
            TLRPC.Chat f1 = f1();
            TLRPC.ChatFull N0 = ef7.s1(this.a).N0(-this.V1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (f1 == null) {
                str2 = "";
            } else {
                str2 = f1.title;
            }
            return xd6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-this.V1));
        if (M0 == null) {
            if (j1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = xd6.M0(i2, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752316;
        if (k1() && this.W1.next_level_boosts != 0 && z) {
            if (j1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.W1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return xd6.a0(null, null, i3, str, xd6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752415;
        if (z2 && this.X1.d) {
            if (this.W1.level == 1) {
                if (j1()) {
                    i = 2131749239;
                } else {
                    i = 2131752416;
                }
                return xd6.a0(null, null, i, new Object[0]);
            }
            if (j1()) {
                i5 = 2131749238;
            }
            return xd6.a0(null, null, i5, Integer.valueOf(this.W1.level), xd6.G(this.W1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.X1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.W1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (j1()) {
                    i3 = 2131749166;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.W1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return xd6.a0(null, null, i3, str, xd6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (j1()) {
                    i5 = 2131749238;
                }
                return xd6.a0(null, null, i5, Integer.valueOf(this.W1.level), xd6.G(this.W1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (j1()) {
                    i3 = 2131749166;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.W1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return xd6.a0(null, null, i3, str, xd6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (j1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.W1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return xd6.a0(null, null, i3, str, xd6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (j1()) {
                i5 = 2131749238;
            }
            return xd6.a0(null, null, i5, Integer.valueOf(this.W1.level), xd6.G(this.W1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (j1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.W1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return xd6.a0(null, null, i3, str, xd6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == lq7.W2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.r1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof a92) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) dp1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) dp1.m(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) dp1.m(4, fragmentStack);
                }
                if (eVar instanceof n92) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    ym0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                ym0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof cv1) && booleanValue) {
                ym0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof yh1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof cv1) && !(eVar5 instanceof gk3)) {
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
                    ym0.f(eVar4, chat, true);
                }
            } else {
                qfb qfbVar = qfb.H2;
                if (booleanValue) {
                    if (qfbVar != null && qfbVar.d) {
                        cv1 fa = cv1.fa(-chat.id);
                        LaunchActivity.Q().presentFragment(fa, false, false);
                        qfb.w();
                        dismiss();
                        ym0.f(fa, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) dp1.m(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof cv1) {
                        ym0.f(eVar4, chat, true);
                    }
                } else if (qfbVar != null && qfbVar.d) {
                    cv1 fa2 = cv1.fa(-chat.id);
                    LaunchActivity.Q().presentFragment(fa2, false, false);
                    qfb.w();
                    dismiss();
                    ym0.f(fa2, chat, false);
                } else {
                    dismiss();
                    ym0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == lq7.V2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.X1 != null) {
                this.W1.boosts += intValue;
                if (this.c2 == 32 && (N0 = ef7.s1(this.a).N0(-this.V1)) != null) {
                    N0.boosts_applied += intValue;
                }
                l1();
                r1(tL_premium_boostsStatus, this.Z1);
                yg1 yg1Var = this.X1;
                if (this.W1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yg1Var.m = z;
                yg1Var.l = true;
                yg1Var.a(tL_premium_myBoosts);
                if (n1()) {
                    w21 Q = new e31(this.c, this.J0).Q(2131624051, 30, xd6.G(intValue, "BoostingReassignedFromPlural", xd6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == lq7.U2) {
            dismiss();
        }
    }

    public final String e1() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return xd6.a0("BoostsMaxLevelReached", null, 2131753143, new Object[0]);
        }
        int i3 = 2131753648;
        if (tL_premium_boostsStatus.level > 0 && !this.X1.d) {
            if (j1()) {
                i3 = 2131753610;
            }
            return xd6.M0(i3, null);
        }
        boolean z = this.Z1;
        int i4 = this.c2;
        if (z) {
            if (i4 == 32) {
                if (j1()) {
                    i3 = 2131753610;
                }
                return xd6.M0(i3, null);
            }
            TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-this.V1));
            if (this.X1.d) {
                return xd6.a0("YouBoostedChannel2", null, 2131742390, M0.title);
            }
            if (j1()) {
                i3 = 2131753610;
            }
            return xd6.M0(i3, null);
        } else if (i4 == 32) {
            if (j1()) {
                i3 = 2131753610;
            }
            return xd6.M0(i3, null);
        } else if (this.X1.d) {
            if (j1()) {
                i2 = 2131742389;
            } else {
                i2 = 2131742391;
            }
            return xd6.M0(i2, null);
        } else {
            if (j1()) {
                i = 2131753512;
            } else {
                i = 2131753513;
            }
            return xd6.M0(i, null);
        }
    }

    public final TLRPC.Chat f1() {
        return ef7.s1(this.a).M0(Long.valueOf(-this.V1));
    }

    public final boolean i1() {
        int i = this.c2;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean j1() {
        return !gd2.V(ef7.s1(this.a).M0(Long.valueOf(-this.V1)));
    }

    public final boolean k1() {
        if (i1() && gd2.N(f1())) {
            return true;
        }
        return false;
    }

    public final void l1() {
        int i;
        p66 p66Var = this.s2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        p66Var.b++;
        p66Var.a = xxe.a((i2 - i) / i3, 0.0f, 1.0f);
        p66Var.a0 = true;
        p66Var.b0 = p66Var.n;
        p66Var.j(i2, true);
        p66Var.J.requestLayout();
        p66Var.requestLayout();
    }

    public final boolean n1() {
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
        lq7 f6 = lq7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        yg1 yg1Var = this.X1;
        yg1Var.getClass();
        yg1 yg1Var2 = new yg1();
        yg1Var2.a = yg1Var.a;
        yg1Var2.b = yg1Var.b;
        yg1Var2.c = yg1Var.c;
        yg1Var2.d = yg1Var.d;
        yg1Var2.e = yg1Var.e;
        yg1Var2.g = yg1Var.g;
        yg1Var2.h = yg1Var.h;
        yg1Var2.i = yg1Var.i;
        yg1Var2.j = yg1Var.j;
        yg1Var2.k = yg1Var.k;
        yg1Var2.m = yg1Var.m;
        f6.m(lq7.q3, tL_premium_boostsStatus, yg1Var2, Long.valueOf(this.V1));
        d51 d51Var = this.N2;
        if (d51Var != null) {
            TLRPC.ChatFull N0 = ef7.s1(this.a).N0(-this.V1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                lq7.f(this.a).m(lq7.p3, new Object[0]);
                dismiss();
                return false;
            }
            d51Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.Y1, transitionSet);
        q66 q66Var = this.Y1;
        mm0 mm0Var = q66Var.c;
        int indexOfChild = q66Var.indexOfChild(q66Var.b);
        s66 s66Var = q66Var.e;
        if (s66Var.Z1) {
            int indexOfChild2 = q66Var.indexOfChild(q66Var.d);
            q66Var.removeView(q66Var.d);
            q66Var.d.removeView(q66Var.a);
            q66Var.d.removeView(mm0Var);
            LinearLayout linearLayout = new LinearLayout(q66Var.getContext());
            q66Var.d = linearLayout;
            linearLayout.setOrientation(0);
            q66Var.d.setWeightSum(1.0f);
            q66Var.d.addView(q66Var.a, rwe.p(-2, -2, 1.0f, 0));
            q66Var.d.addView(mm0Var, rwe.t(-2, -2, 48, 0, 2, 0, 0));
            q66Var.addView(q66Var.d, indexOfChild2, rwe.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = q66Var.indexOfChild(q66Var.a);
            q66Var.removeView(q66Var.a);
            TextView textView = new TextView(q66Var.getContext());
            q66Var.a = textView;
            textView.setTypeface(hl.o());
            q66Var.a.setTextSize(1, 20.0f);
            vsb.X(q66Var.a, xrb.G6, s66Var.J0);
            q66Var.a.setGravity(17);
            q66Var.addView(q66Var.a, indexOfChild3, rwe.t(-2, -2, 1, 0, 22, 0, 0));
        }
        q66Var.removeView(q66Var.b);
        TextView textView2 = new TextView(q66Var.getContext());
        q66Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = q66Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), q66Var.b.getLineSpacingMultiplier() * 1.1f);
        q66Var.b.setGravity(1);
        vsb.X(q66Var.b, xrb.G6, s66Var.J0);
        q66Var.addView(q66Var.b, indexOfChild, rwe.t(-2, -2, 1, 24, -2, 24, 17));
        this.Y1.a.setText(e1());
        TextView textView4 = this.Y1.b;
        gr grVar = ef7.s1(this.a).l4;
        boolean j1 = j1();
        int i9 = this.c2;
        String str = null;
        if (i9 == 20) {
            if (j1) {
                i8 = 2131749164;
            } else {
                i8 = 2131752313;
            }
            str = xd6.a0(null, null, i8, Integer.valueOf(b1()));
        } else if (i9 == 24) {
            if (j1) {
                i7 = 2131749160;
            } else {
                i7 = 2131752310;
            }
            str = xd6.a0(null, null, i7, Integer.valueOf(b1()));
        } else if (i9 == 29) {
            str = xd6.a0(null, null, 2131749163, Integer.valueOf(grVar.m2.f()));
        } else if (i9 == 30) {
            str = xd6.a0(null, null, 2131752307, Integer.valueOf(grVar.c2.f()));
        } else if (i9 == 35) {
            str = xd6.a0(null, null, 2131752314, Integer.valueOf(grVar.d2.f()));
        } else if (i9 == 25) {
            if (j1) {
                f5 = grVar.l2.f();
                i6 = 2131749161;
            } else {
                f5 = grVar.g2.f();
                i6 = 2131752311;
            }
            str = xd6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (j1) {
                f4 = grVar.l2.f();
                i5 = 2131749156;
            } else {
                f4 = grVar.g2.f();
                i5 = 2131752305;
            }
            str = xd6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (j1) {
                i4 = 2131749158;
            } else {
                i4 = 2131752308;
            }
            str = xd6.a0(null, null, i4, Integer.valueOf(grVar.e2.f()));
        } else if (i9 == 28) {
            if (j1) {
                f3 = grVar.n2.f();
                i3 = 2131749159;
            } else {
                f3 = grVar.f2.f();
                i3 = 2131752309;
            }
            str = xd6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (j1) {
                f2 = grVar.k2.f();
                i2 = 2131749157;
            } else {
                f2 = grVar.o2.f();
                i2 = 2131752306;
            }
            str = xd6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (j1) {
                f = grVar.h2.f();
                i = 2131749162;
            } else {
                f = grVar.p2.f();
                i = 2131752312;
            }
            str = xd6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = d1(false);
        }
        textView4.setText(hl.T2(str));
        w1();
        uk4 uk4Var = this.K2;
        uk4Var.c(false);
        try {
            uk4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.Y1.c.a(this.X1.i, true);
        this.n1.B0(0);
        if (i9 == 32) {
            this.Y1.c.setVisibility(8);
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.W2);
        lq7.f(this.a).b(this, lq7.V2);
        lq7.f(this.a).b(this, lq7.U2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.W2);
        lq7.f(this.a).n(this, lq7.V2);
        lq7.f(this.a).n(this, lq7.U2);
    }

    public final void p1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String G = xd6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        id idVar = alertDialog$Builder.a;
        idVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.q2;
            int i = this.a;
            if (z) {
                idVar.U = hl.T2(xd6.a0("RevokeLinkAlertChannel", null, 2131745740, ef7.s1(i).N2 + "/" + gd2.K(chat, false), chat.title));
            } else {
                idVar.U = hl.T2(xd6.a0("RevokeLinkAlert", null, 2131745741, ef7.s1(i).N2 + "/" + gd2.K(chat, false), chat.title));
            }
        } else if (this.q2) {
            idVar.U = hl.T2(xd6.a0("RevokeLinksAlertChannel", null, 2131745737, new Object[0]));
        } else {
            idVar.U = hl.T2(xd6.a0("RevokeLinksAlert", null, 2131745738, new Object[0]));
        }
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131745743, null), new g44(this, arrayList, (byte) 17));
        idVar.show();
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, this.J0);
        }
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 < 0 && this.H0 == this.O2 && (v0 = xrb.v0(xrb.h5, this.J0)) != this.H0) {
                this.H0 = v0;
                this.O2 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void q1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.Q2)) {
            str = this.Q2;
        } else {
            TLRPC.ChatFull N0 = ef7.s1(this.a).N0(this.J2.id);
            if (N0 == null) {
                dismiss();
                return;
            } else if (this.J2.username != null) {
                str = "@" + this.J2.username;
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
        HashSet hashSet = this.t2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long M1 = ef7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = ig3.j(ef7.s1(this.a).P2(user.id));
            }
            if (M1 >= 0) {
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
            jj.Z(this.a, arrayList4, 1, new lk3(this, (byte) 21));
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
            iba b = iba.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            kba.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            hl.d3(new b66(this, (byte) 2));
        }
        dismiss();
    }

    public final void r1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.W1 = tL_premium_boostsStatus;
        this.Z1 = z;
        y1();
    }

    public final void s1(yg1 yg1Var) {
        this.X1 = yg1Var;
        w1();
        x1();
    }

    public final void t1(long j) {
        this.V1 = j;
        y1();
    }

    public final void u1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.J2 = chat;
        this.Q2 = str;
        if (TextUtils.isEmpty(str) && !gd2.y(3, chat)) {
            z = false;
        } else {
            z = true;
        }
        this.T1 = z;
        this.w2 = new ArrayList(arrayList);
        this.x2 = arrayList2;
        this.y2 = arrayList3;
        HashSet hashSet = this.t2;
        hashSet.clear();
        if (this.T1) {
            ArrayList arrayList4 = this.w2;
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
        y1();
        w1();
        int i2 = this.c2;
        if ((i2 == 11 || i2 == 34) && !ef7.s1(this.a).M3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.w2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    g66 g66Var = this.z2;
                    if (g66Var != null && g66Var.getParent() != null) {
                        ((ViewGroup) this.z2.getParent()).removeView(this.z2);
                    }
                    tb tbVar = this.G2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) this.G2.getParent()).removeView(this.G2);
                    }
                    ra9 ra9Var = this.n1;
                    if (ra9Var != null) {
                        ra9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    public final void v1() {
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
        this.p2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus != null) {
            i = tL_premium_boostsStatus.level + 1;
        } else {
            i = 1;
        }
        if (this.c2 == 31) {
            i = 1;
        }
        ef7 s1 = ef7.s1(this.a);
        gr grVar = s1.l4;
        ve7 ve7Var = s1.F3;
        if (ve7Var != null) {
            i2 = ve7Var.e(j1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        ve7 ve7Var2 = s1.G3;
        if (ve7Var2 != null) {
            i3 = ve7Var2.e(j1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (j1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, grVar.i2.f()), grVar.k2.f()), grVar.h2.f()), grVar.l2.f()), grVar.n2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, grVar.e2.f()), grVar.f2.f()), grVar.g2.f()), grVar.o2.f()), grVar.p2.f()), grVar.c2.f()), grVar.d2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean j1 = j1();
            ArrayList arrayList2 = new ArrayList();
            ef7 s12 = ef7.s1(this.a);
            gr grVar2 = s12.l4;
            if (!j1 && i >= grVar2.d2.f()) {
                arrayList2.add(m66.a(2131231826, 2131753645));
            }
            m66 b = m66.b(2131231823, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!j1) {
                m66 b2 = m66.b(2131231818, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            ve7 ve7Var3 = s12.F3;
            if (ve7Var3 != null) {
                i4 = ve7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            ve7 ve7Var4 = s12.G3;
            if (ve7Var4 != null) {
                i5 = ve7Var4.a(i, j1);
            } else {
                i5 = 0;
            }
            if (!j1 && i4 > 0) {
                arrayList2.add(m66.b(2131231804, 7, "BoostFeatureNameColor"));
            }
            if (!j1 && i4 > 0) {
                arrayList2.add(m66.b(2131231812, i4, "BoostFeatureReplyColor"));
            }
            if (!j1 && i >= grVar2.e2.f()) {
                arrayList2.add(m66.a(2131231813, 2131753618));
            }
            if (i5 > 0) {
                if (j1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(m66.b(2131231805, i5, str2));
            }
            if (j1 && i >= grVar2.m2.f()) {
                arrayList2.add(m66.a(2131231815, 2131753636));
            }
            if (j1 ? i >= grVar2.n2.f() : i >= grVar2.f2.f()) {
                if (j1) {
                    i7 = 2131753622;
                } else {
                    i7 = 2131753623;
                }
                arrayList2.add(m66.a(2131231806, i7));
            }
            if (j1 && i >= grVar2.i2.f()) {
                arrayList2.add(m66.a(2131231829, 2131753613));
            }
            if (j1 ? i >= grVar2.l2.f() : i >= grVar2.g2.f()) {
                arrayList2.add(new m66(2131231822, 2131753632, -1, "1000+", null));
            }
            if (j1 ? i >= grVar2.k2.f() : i >= grVar2.o2.f()) {
                if (j1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(m66.b(2131231830, 8, str));
            }
            if (j1 ? i >= grVar2.h2.f() : i >= grVar2.p2.f()) {
                if (j1) {
                    i6 = 2131753637;
                } else {
                    i6 = 2131753638;
                }
                arrayList2.add(m66.a(2131231808, i6));
            }
            if (!j1 && i >= grVar2.c2.f()) {
                arrayList2.add(m66.a(2131231814, 2131753614));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    m66 m66Var = (m66) arrayList.get(i8);
                    m66 m66Var2 = (m66) arrayList2.get(i8);
                    int i9 = m66Var.e;
                    if (m66Var2 != null && ((m66Var.f && i9 > 2) || (m66Var.a == m66Var2.a && m66Var.b == m66Var2.b && TextUtils.equals(m66Var.c, m66Var2.c) && TextUtils.equals(m66Var.d, m66Var2.d) && i9 == m66Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.p2;
            arrayList3.add(new l66(i, arrayList3.isEmpty()));
            this.p2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void w1() {
        int i;
        String str = null;
        if (this.e2) {
            this.z2.c(xd6.M0(2131748876, null), false, false);
            return;
        }
        int i2 = this.c2;
        if (i2 != 19 && i2 != 32 && !k1()) {
            HashSet hashSet = this.t2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = xd6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = xd6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.z2.c(str, true, true);
                    return;
                }
                g66 g66Var = this.z2;
                g66Var.r = false;
                g66Var.d(true);
                return;
            }
            g66 g66Var2 = this.z2;
            if (g66Var2.J == null) {
                py2 py2Var = new py2(g66Var2.getContext(), null);
                g66Var2.J = py2Var;
                py2Var.setGravity(3);
                py2 py2Var2 = g66Var2.J;
                int i3 = xrb.Fi;
                int i4 = xrb.Ji;
                oy2 oy2Var = py2Var2.a;
                oy2Var.v = i3;
                oy2Var.w = i4;
                oy2Var.b = 0.8f;
                g66Var2.setClipChildren(false);
                g66Var2.addView(g66Var2.J, rwe.e(-1, 24, 16));
            }
            if (!this.T1) {
                this.z2.c(xd6.M0(2131751998, null), true, true);
            } else {
                int size = hashSet.size();
                g66 g66Var3 = this.z2;
                if (size > 0) {
                    g66Var3.c(xd6.M0(2131745339, null), true, true);
                } else {
                    g66Var3.c(xd6.M0(2131754550, null), true, true);
                }
            }
            this.z2.J.a.c(hashSet.size(), true);
            this.z2.invalidate();
            return;
        }
        yg1 yg1Var = this.X1;
        boolean z = yg1Var.a;
        if ((z || yg1Var.b) && !yg1Var.l && !yg1Var.d) {
            boolean z2 = yg1Var.m;
            g66 g66Var4 = this.z2;
            if (z2) {
                g66Var4.c(xd6.M0(2131747550, null), true, true);
                return;
            }
            g66Var4.r = false;
            g66Var4.d(true);
            return;
        }
        d51 d51Var = this.N2;
        if (z) {
            boolean k = on0.k();
            g66 g66Var5 = this.z2;
            if (k) {
                g66Var5.c(xd6.M0(2131753576, null), true, true);
            } else {
                if (j1()) {
                    i = 2131753610;
                } else {
                    i = 2131753648;
                }
                g66Var5.c(xd6.M0(i, null), true, true);
            }
            this.B2.i(xd6.M0(2131753649, null), true, true);
            if (d51Var != null) {
                d51Var.i(xd6.M0(2131753610, null), true, true);
            }
        } else if (yg1Var.m) {
            this.B2.i(xd6.M0(2131747550, null), true, true);
            if (d51Var != null) {
                d51Var.i(xd6.M0(2131747550, null), true, true);
            }
            this.z2.c(xd6.M0(2131747550, null), true, true);
        } else if (on0.k()) {
            if (d51Var != null) {
                d51Var.i(xd6.M0(2131753610, null), true, true);
            }
            this.B2.i(xd6.M0(2131753649, null), true, true);
            this.z2.c(xd6.M0(2131753576, null), true, true);
        } else {
            if (d51Var != null) {
                d51Var.i(xd6.M0(2131747550, null), true, true);
            }
            this.B2.i(xd6.M0(2131747550, null), true, true);
            this.z2.c(xd6.M0(2131747550, null), true, true);
        }
    }

    public final void x1() {
        String M0;
        if (this.e2) {
            this.z2.c(xd6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.c2;
        if (i != 19 && i != 32 && !k1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!wec.h(this.a).p() && !ef7.s1(this.a).M3() && !this.I2) {
                    this.z2.f.setText(xd6.M0(2131748945, null));
                    r66 r66Var = this.H2;
                    if (r66Var != null) {
                        int i2 = r66Var.e;
                        int i3 = i2 + 1;
                        int i4 = r66Var.f;
                        if (i3 == i4) {
                            this.z2.setIcon(2131623936);
                            return;
                        }
                        if (i2 != 0 && i4 != 0) {
                            float f = i4 / i2;
                            if (f >= 1.6f && f <= 2.5f) {
                                this.z2.setIcon(2131624002);
                                return;
                            }
                        }
                        g66 g66Var = this.z2;
                        g66Var.E.p = null;
                        g66Var.G.setVisibility(8);
                        return;
                    }
                    g66 g66Var2 = this.z2;
                    g66Var2.E.p = null;
                    g66Var2.G.setVisibility(8);
                    return;
                }
                this.z2.f.setText(xd6.M0(2131747550, null));
                g66 g66Var3 = this.z2;
                g66Var3.E.p = null;
                g66Var3.G.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new gn2(2131232112, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131751719, null));
            this.z2.f.setText(spannableStringBuilder);
            return;
        }
        boolean k = on0.k();
        g66 g66Var4 = this.z2;
        int i5 = 2131753648;
        if (k) {
            xn8 xn8Var = g66Var4.f;
            yg1 yg1Var = this.X1;
            if (yg1Var != null && yg1Var.d) {
                M0 = xd6.M0(2131753576, null);
            } else {
                if (j1()) {
                    i5 = 2131753610;
                }
                M0 = xd6.M0(i5, null);
            }
            xn8Var.setText(M0);
            yg1 yg1Var2 = this.X1;
            if (yg1Var2 != null && yg1Var2.m) {
                this.z2.f.setText(xd6.M0(2131747550, null));
                return;
            }
            return;
        }
        xn8 xn8Var2 = g66Var4.f;
        if (j1()) {
            i5 = 2131753610;
        }
        xn8Var2.setText(xd6.M0(i5, null));
    }

    public final void y1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s66.y1():void");
    }
}
