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
public class p76 extends zy0 implements jr7 {
    public static final int N2 = 0;
    public xa9 A2;
    public final e B2;
    public sb C2;
    public o76 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final sl4 G2;
    public Runnable H2;
    public int I2;
    public final o51 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public kh1 T1;
    public n76 U1;
    public boolean V1;
    public boolean W1;
    public yc2 X1;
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
    public m76 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public d76 v2;
    public final TextView w2;
    public o51 x2;
    public Runnable y2;
    public boolean z2;

    public p76(int i, int i2, ysb ysbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), ysbVar);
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
        H(ctb.v0(ctb.h5, this.H0));
        this.K2 = this.F0;
        this.B2 = eVar;
        this.a = i2;
        this.Y1 = i;
        R0();
        s1();
        if (i == 2) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new y66(this, (byte) 0));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new y66(this, (byte) 2));
        }
        r1();
        if (i == 32 || c1()) {
            sl4 sl4Var = new sl4(getContext());
            this.G2 = sl4Var;
            this.c.addView(sl4Var, uxe.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            sb sbVar = this.C2;
            if (sbVar != null) {
                ((ViewGroup) sbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(gl.o());
            textView.setText(this.v2.getTextView().getText());
            aub.X(textView, ctb.Ji, ysbVar);
            textView.setOnClickListener(new x66(this, (byte) 0));
            int M = gl.M(8.0f);
            int i3 = ctb.Fi;
            int v0 = ctb.v0(i3, ysbVar);
            int i4 = ctb.d6;
            int o = yn2.o(ctb.v0(i4, ysbVar), 120);
            rf0 i0 = ctb.i0(M, M, M, M, v0, o, o);
            wtb M2 = aub.M(i3);
            wtb g = aub.g(i4, 120);
            textView.setBackground(i0);
            aub.j(textView, i0, M2, g, ysbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            o51 o51Var = new o51(ysbVar, context, true);
            this.J2 = o51Var;
            o51Var.k();
            o51Var.i(ve6.M0(2131753610, null), false, true);
            o51Var.setOnClickListener(new x66(this, (byte) 1));
            this.b.addView(o51Var, uxe.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new z66(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new z66(this, (byte) 4));
    }

    public static o76 a1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = fg7.s1(i2).l4.m1.f();
            obj.f = fg7.s1(i2).l4.n1.f();
            obj.a = 2131232209;
            obj.b = ve6.a0("LimitReachedPinDialogs", null, 2131748700, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedPinDialogsPremium", null, 2131748698, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedPinDialogsLocked", null, 2131748699, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = fg7.s1(i2).l4.q2.f();
            obj.f = fg7.s1(i2).l4.r2.f();
            obj.a = 2131232209;
            obj.b = ve6.a0(null, null, 2131748697, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0(null, null, 2131748695, Integer.valueOf(obj.f));
            obj.d = ve6.a0(null, null, 2131748696, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = fg7.s1(i2).l4.q3.f();
            obj.f = fg7.s1(i2).l4.o1.f();
            obj.a = 2131232208;
            obj.b = ve6.a0("LimitReachedPublicLinks", null, 2131748693, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedPublicLinksPremium", null, 2131748691, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedPublicLinksLocked", null, 2131748692, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = fg7.s1(i2).l4.D1.f();
            obj.f = fg7.s1(i2).l4.C3.f();
            obj.a = 2131232208;
            obj.b = ve6.a0("LimitReachedFolderLinks", null, 2131748706, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedFolderLinksPremium", null, 2131748704, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedFolderLinksLocked", null, 2131748705, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = fg7.s1(i2).l4.M1.f();
            obj.f = fg7.s1(i2).l4.D3.f();
            obj.a = 2131232206;
            obj.b = ve6.a0("LimitReachedSharedFolders", null, 2131748689, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedSharedFoldersPremium", null, 2131748687, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedSharedFoldersLocked", null, 2131748688, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = fg7.s1(i2).l4.i1.f();
            obj.f = fg7.s1(i2).l4.j1.f();
            obj.a = 2131232206;
            obj.b = ve6.a0("LimitReachedFolders", null, 2131748703, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedFoldersPremium", null, 2131748701, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedFoldersLocked", null, 2131748702, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = fg7.s1(i2).l4.k1.f();
            obj.f = fg7.s1(i2).l4.l1.f();
            obj.a = 2131232205;
            obj.b = ve6.a0("LimitReachedChatInFolders", null, 2131748721, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedChatInFoldersPremium", null, 2131748719, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedChatInFoldersLocked", null, 2131748720, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = fg7.s1(i2).l4.u3.f();
            obj.f = fg7.s1(i2).l4.v3.f();
            obj.a = 2131232207;
            obj.b = ve6.a0("LimitReachedCommunities", null, 2131748718, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedCommunitiesPremium", null, 2131748716, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedCommunitiesLocked", null, 2131748717, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232206;
            obj.b = ve6.a0("LimitReachedFileSize", null, 2131748709, "2 GB", "4 GB");
            obj.c = ve6.a0("LimitReachedFileSizePremium", null, 2131748707, "4 GB");
            obj.d = ve6.a0("LimitReachedFileSizeLocked", null, 2131748708, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232204;
            obj.b = ve6.a0("LimitReachedAccounts", null, 2131748723, 3, Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedAccountsPremium", null, 2131748722, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedAccountsPremium", null, 2131748722, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232208;
            obj.b = ve6.a0("LimitReachedAccounts", null, 2131748723, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = fg7.s1(i2).l4.E1.f();
            obj.f = fg7.s1(i2).l4.F1.f();
            obj.a = 2131232210;
            obj.b = ve6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + ve6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = ve6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = ve6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = fg7.s1(i2).l4.I1.f();
            obj.f = fg7.s1(i2).l4.J1.f();
            obj.a = 2131232210;
            obj.b = ve6.a0("LimitReachedStoriesWeekly", null, 2131748675, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748674, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748674, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = fg7.s1(i2).l4.K1.f();
            obj.f = fg7.s1(i2).l4.L1.f();
            obj.a = 2131232210;
            obj.b = ve6.a0("LimitReachedStoriesMonthly", null, 2131748677, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = fg7.s1(i2).l4.K1.f();
            obj.f = fg7.s1(i2).l4.L1.f();
            obj.a = 2131231132;
            obj.b = ve6.a0("LimitReachedStoriesMonthly", null, 2131748677, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = ve6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.f));
            obj.d = ve6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(obj.e));
            return obj;
        }
    }

    public static boolean b1(int i) {
        if (i != 0 && i != 33 && i != 3 && i != 4 && i != 6 && i != 7 && i != 12 && i != 13 && i != 14 && i != 15 && i != 16) {
            return false;
        }
        return true;
    }

    public static String g1(int i) {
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, kh1 kh1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && kh1Var != null && eVar.getContext() != null) {
            p76 p76Var = new p76(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            p76Var.m1(kh1Var);
            p76Var.l1(tL_premium_boostsStatus, true);
            p76Var.n1(j);
            if (z) {
                eVar.showDialog(p76Var);
            } else {
                p76Var.show();
            }
        }
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        return new h76(this);
    }

    @Override
    public final CharSequence E0() {
        int i = this.Y1;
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
                            return ve6.M0(2131743521, null);
                        case 19:
                        case 30:
                            if (!d1()) {
                                i2 = 2131753648;
                            }
                            return ve6.M0(i2, null);
                        case 31:
                            return ve6.M0(2131753585, null);
                        case 32:
                            return ve6.M0(2131753610, null);
                        default:
                            return ve6.M0(2131748724, null);
                    }
                }
                return ve6.M0(2131743521, null);
            }
            return ve6.M0(2131752595, null);
        }
        return ve6.M0(2131752365, null);
    }

    @Override
    public final void K0(vra vraVar) {
        int i;
        Context context = vraVar.getContext();
        o51 o51Var = new o51(this.H0, context, true);
        this.x2 = o51Var;
        o51Var.setFlickeringLoading(true);
        this.x2.i(ve6.M0(2131753649, null), false, true);
        this.x2.setOnClickListener(new x66(this, (byte) 2));
        d76 d76Var = new d76(this, context, this.H0);
        this.v2 = d76Var;
        f4f.b(d76Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            sb sbVar = new sb((byte) 20, context, this);
            this.C2 = sbVar;
            aub.h(ctb.h5, this.H0, sbVar);
            vraVar.addView(this.C2, uxe.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        d76 d76Var2 = this.v2;
        float f = (this.s0 / gl.p) + 16.0f;
        vraVar.addView(d76Var2, uxe.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = gl.M(72.0f);
        tb9 tb9Var = this.j1;
        tb9Var.setPadding(0, 0, 0, M);
        tb9Var.setClipToPadding(false);
        tb9Var.setClipChildren(false);
        tb9Var.setOnItemClickListener(new bj4(this, (byte) 9));
        tb9Var.setOnItemLongClickListener(new a76(this, (byte) 2));
        this.v2.w.setOnClickListener(new xy5(this, context, (byte) 3));
        this.v2.h.setOnClickListener(new x66(this, (byte) 3));
        this.A2 = new xa9(tb9Var, true);
    }

    public final void T0(final qd6 qd6Var, boolean z) {
        if (qd6Var.a() && !z) {
            return;
        }
        qd6Var.setLoading(true);
        fg7.s1(this.a).G0();
        long j = this.R1;
        int i = this.T1.g;
        zn0.a(-j, Arrays.asList(Integer.valueOf(i)), new shc(this) {
            public final p76 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                qd6 qd6Var2 = qd6Var;
                p76 p76Var = this.b;
                switch (b) {
                    case 0:
                        fg7.s1(p76Var.a).G0().a(p76Var.R1, new et(p76Var, qd6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                gl.e3(new uj5(p76Var, qd6Var2, (byte) 29), intValue * 1000);
                                return;
                            }
                            jn0.g(intValue);
                        }
                        qd6Var2.setLoading(false);
                        return;
                }
            }
        }, new shc(this) {
            public final p76 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                qd6 qd6Var2 = qd6Var;
                p76 p76Var = this.b;
                switch (b) {
                    case 0:
                        fg7.s1(p76Var.a).G0().a(p76Var.R1, new et(p76Var, qd6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                gl.e3(new uj5(p76Var, qd6Var2, (byte) 29), intValue * 1000);
                                return;
                            }
                            jn0.g(intValue);
                        }
                        qd6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void U0() {
        if (this.x2.isAttachedToWindow()) {
            T0(this.x2, false);
            return;
        }
        o51 o51Var = this.J2;
        if (o51Var != null && o51Var.isAttachedToWindow()) {
            T0(o51Var, false);
        } else {
            T0(this.v2, false);
        }
    }

    public int V0() {
        return 0;
    }

    public final String W0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.S1.boost_url;
        }
        int i = this.a;
        long j = this.R1;
        fg7 s1 = fg7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(ae2.K(M0, false))) {
            return "https://t.me/boost/" + ae2.K(M0, false);
        }
        return sw6.n(j2, "https://t.me/boost/?c=");
    }

    public final String X0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = fg7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (Z0 == null) {
                str2 = "";
            } else {
                str2 = Z0.title;
            }
            return ve6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            if (d1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = ve6.M0(i2, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752316;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            if (d1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return ve6.a0(null, null, i3, str, ve6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752415;
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                if (d1()) {
                    i = 2131749239;
                } else {
                    i = 2131752416;
                }
                return ve6.a0(null, null, i, new Object[0]);
            }
            if (d1()) {
                i5 = 2131749238;
            }
            return ve6.a0(null, null, i5, Integer.valueOf(this.S1.level), ve6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (d1()) {
                    i3 = 2131749166;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return ve6.a0(null, null, i3, str, ve6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (d1()) {
                    i5 = 2131749238;
                }
                return ve6.a0(null, null, i5, Integer.valueOf(this.S1.level), ve6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (d1()) {
                    i3 = 2131749166;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return ve6.a0(null, null, i3, str, ve6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (d1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return ve6.a0(null, null, i3, str, ve6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (d1()) {
                i5 = 2131749238;
            }
            return ve6.a0(null, null, i5, Integer.valueOf(this.S1.level), ve6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (d1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return ve6.a0(null, null, i3, str, ve6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Y0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return ve6.a0("BoostsMaxLevelReached", null, 2131753143, new Object[0]);
        }
        int i3 = 2131753648;
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            if (d1()) {
                i3 = 2131753610;
            }
            return ve6.M0(i3, null);
        }
        boolean z = this.V1;
        int i4 = this.Y1;
        if (z) {
            if (i4 == 32) {
                if (d1()) {
                    i3 = 2131753610;
                }
                return ve6.M0(i3, null);
            }
            TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-this.R1));
            if (this.T1.d) {
                return ve6.a0("YouBoostedChannel2", null, 2131742390, M0.title);
            }
            if (d1()) {
                i3 = 2131753610;
            }
            return ve6.M0(i3, null);
        } else if (i4 == 32) {
            if (d1()) {
                i3 = 2131753610;
            }
            return ve6.M0(i3, null);
        } else if (this.T1.d) {
            if (d1()) {
                i2 = 2131742389;
            } else {
                i2 = 2131742391;
            }
            return ve6.M0(i2, null);
        } else {
            if (d1()) {
                i = 2131753512;
            } else {
                i = 2131753513;
            }
            return ve6.M0(i, null);
        }
    }

    public final TLRPC.Chat Z0() {
        return fg7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean d1() {
        return !ae2.V(fg7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == nr7.W2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.n1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof u92) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) pp1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) pp1.m(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) pp1.m(4, fragmentStack);
                }
                if (eVar instanceof ha2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    jn0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                jn0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof ov1) && booleanValue) {
                jn0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof ki1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof ov1) && !(eVar5 instanceof yk3)) {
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
                    jn0.f(eVar4, chat, true);
                }
            } else {
                ugb ugbVar = ugb.H2;
                if (booleanValue) {
                    if (ugbVar != null && ugbVar.d) {
                        ov1 fa = ov1.fa(-chat.id);
                        LaunchActivity.Q().presentFragment(fa, false, false);
                        ugb.w();
                        dismiss();
                        jn0.f(fa, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) pp1.m(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof ov1) {
                        jn0.f(eVar4, chat, true);
                    }
                } else if (ugbVar != null && ugbVar.d) {
                    ov1 fa2 = ov1.fa(-chat.id);
                    LaunchActivity.Q().presentFragment(fa2, false, false);
                    ugb.w();
                    dismiss();
                    jn0.f(fa2, chat, false);
                } else {
                    dismiss();
                    jn0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == nr7.V2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.T1 != null) {
                this.S1.boosts += intValue;
                if (this.Y1 == 32 && (N0 = fg7.s1(this.a).N0(-this.R1)) != null) {
                    N0.boosts_applied += intValue;
                }
                f1();
                l1(tL_premium_boostsStatus, this.V1);
                kh1 kh1Var = this.T1;
                if (this.S1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                kh1Var.m = z;
                kh1Var.l = true;
                kh1Var.a(tL_premium_myBoosts);
                if (h1()) {
                    h31 Q = new p31(this.c, this.H0).Q(2131624051, 30, ve6.G(intValue, "BoostingReassignedFromPlural", ve6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == nr7.U2) {
            dismiss();
        }
    }

    public final boolean e1() {
        if (c1() && ae2.N(Z0())) {
            return true;
        }
        return false;
    }

    public final void f1() {
        int i;
        m76 m76Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        m76Var.b++;
        m76Var.a = aze.a((i2 - i) / i3, 0.0f, 1.0f);
        m76Var.a0 = true;
        m76Var.b0 = m76Var.n;
        m76Var.j(i2, true);
        m76Var.J.requestLayout();
        m76Var.requestLayout();
    }

    public final boolean h1() {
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
        nr7 f6 = nr7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        kh1 kh1Var = this.T1;
        kh1Var.getClass();
        kh1 kh1Var2 = new kh1();
        kh1Var2.a = kh1Var.a;
        kh1Var2.b = kh1Var.b;
        kh1Var2.c = kh1Var.c;
        kh1Var2.d = kh1Var.d;
        kh1Var2.e = kh1Var.e;
        kh1Var2.g = kh1Var.g;
        kh1Var2.h = kh1Var.h;
        kh1Var2.i = kh1Var.i;
        kh1Var2.j = kh1Var.j;
        kh1Var2.k = kh1Var.k;
        kh1Var2.m = kh1Var.m;
        f6.m(nr7.q3, tL_premium_boostsStatus, kh1Var2, Long.valueOf(this.R1));
        o51 o51Var = this.J2;
        if (o51Var != null) {
            TLRPC.ChatFull N0 = fg7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                nr7.f(this.a).m(nr7.p3, new Object[0]);
                dismiss();
                return false;
            }
            o51Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        n76 n76Var = this.U1;
        xm0 xm0Var = n76Var.c;
        int indexOfChild = n76Var.indexOfChild(n76Var.b);
        p76 p76Var = n76Var.e;
        if (p76Var.V1) {
            int indexOfChild2 = n76Var.indexOfChild(n76Var.d);
            n76Var.removeView(n76Var.d);
            n76Var.d.removeView(n76Var.a);
            n76Var.d.removeView(xm0Var);
            LinearLayout linearLayout = new LinearLayout(n76Var.getContext());
            n76Var.d = linearLayout;
            linearLayout.setOrientation(0);
            n76Var.d.setWeightSum(1.0f);
            n76Var.d.addView(n76Var.a, uxe.p(-2, -2, 1.0f, 0));
            n76Var.d.addView(xm0Var, uxe.t(-2, -2, 48, 0, 2, 0, 0));
            n76Var.addView(n76Var.d, indexOfChild2, uxe.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = n76Var.indexOfChild(n76Var.a);
            n76Var.removeView(n76Var.a);
            TextView textView = new TextView(n76Var.getContext());
            n76Var.a = textView;
            textView.setTypeface(gl.o());
            n76Var.a.setTextSize(1, 20.0f);
            aub.X(n76Var.a, ctb.G6, p76Var.H0);
            n76Var.a.setGravity(17);
            n76Var.addView(n76Var.a, indexOfChild3, uxe.t(-2, -2, 1, 0, 22, 0, 0));
        }
        n76Var.removeView(n76Var.b);
        TextView textView2 = new TextView(n76Var.getContext());
        n76Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = n76Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), n76Var.b.getLineSpacingMultiplier() * 1.1f);
        n76Var.b.setGravity(1);
        aub.X(n76Var.b, ctb.G6, p76Var.H0);
        n76Var.addView(n76Var.b, indexOfChild, uxe.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        fr frVar = fg7.s1(this.a).l4;
        boolean d1 = d1();
        int i9 = this.Y1;
        String str = null;
        if (i9 == 20) {
            if (d1) {
                i8 = 2131749164;
            } else {
                i8 = 2131752313;
            }
            str = ve6.a0(null, null, i8, Integer.valueOf(V0()));
        } else if (i9 == 24) {
            if (d1) {
                i7 = 2131749160;
            } else {
                i7 = 2131752310;
            }
            str = ve6.a0(null, null, i7, Integer.valueOf(V0()));
        } else if (i9 == 29) {
            str = ve6.a0(null, null, 2131749163, Integer.valueOf(frVar.m2.f()));
        } else if (i9 == 30) {
            str = ve6.a0(null, null, 2131752307, Integer.valueOf(frVar.c2.f()));
        } else if (i9 == 35) {
            str = ve6.a0(null, null, 2131752314, Integer.valueOf(frVar.d2.f()));
        } else if (i9 == 25) {
            if (d1) {
                f5 = frVar.l2.f();
                i6 = 2131749161;
            } else {
                f5 = frVar.g2.f();
                i6 = 2131752311;
            }
            str = ve6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (d1) {
                f4 = frVar.l2.f();
                i5 = 2131749156;
            } else {
                f4 = frVar.g2.f();
                i5 = 2131752305;
            }
            str = ve6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (d1) {
                i4 = 2131749158;
            } else {
                i4 = 2131752308;
            }
            str = ve6.a0(null, null, i4, Integer.valueOf(frVar.e2.f()));
        } else if (i9 == 28) {
            if (d1) {
                f3 = frVar.n2.f();
                i3 = 2131749159;
            } else {
                f3 = frVar.f2.f();
                i3 = 2131752309;
            }
            str = ve6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (d1) {
                f2 = frVar.k2.f();
                i2 = 2131749157;
            } else {
                f2 = frVar.o2.f();
                i2 = 2131752306;
            }
            str = ve6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (d1) {
                f = frVar.h2.f();
                i = 2131749162;
            } else {
                f = frVar.p2.f();
                i = 2131752312;
            }
            str = ve6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(gl.T2(str));
        q1();
        sl4 sl4Var = this.G2;
        sl4Var.c(false);
        try {
            sl4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.U1.c.a(this.T1.i, true);
        this.j1.C0(0);
        if (i9 == 32) {
            this.U1.c.setVisibility(8);
        }
        return true;
    }

    public final void j1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String G = ve6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                hdVar.U = gl.T2(ve6.a0("RevokeLinkAlertChannel", null, 2131745740, fg7.s1(i).N2 + "/" + ae2.K(chat, false), chat.title));
            } else {
                hdVar.U = gl.T2(ve6.a0("RevokeLinkAlert", null, 2131745741, fg7.s1(i).N2 + "/" + ae2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            hdVar.U = gl.T2(ve6.a0("RevokeLinksAlertChannel", null, 2131745737, new Object[0]));
        } else {
            hdVar.U = gl.T2(ve6.a0("RevokeLinksAlert", null, 2131745738, new Object[0]));
        }
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131745743, null), new d54(this, arrayList, (byte) 17));
        hdVar.show();
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, this.H0);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.M2)) {
            str = this.M2;
        } else {
            TLRPC.ChatFull N0 = fg7.s1(this.a).N0(this.F2.id);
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
            long M1 = fg7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = bh3.j(fg7.s1(this.a).P2(user.id));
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
            ij.Z(this.a, arrayList4, 1, new dl3(this, (byte) 21));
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
            lca b = lca.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            nca.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            gl.d3(new z66(this, (byte) 2));
        }
        dismiss();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.K2 && (v0 = ctb.v0(ctb.h5, this.H0)) != this.F0) {
                this.F0 = v0;
                this.K2 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(kh1 kh1Var) {
        this.T1 = kh1Var;
        q1();
        r1();
    }

    public final void n1(long j) {
        this.R1 = j;
        s1();
    }

    public final void o1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.F2 = chat;
        this.M2 = str;
        if (TextUtils.isEmpty(str) && !ae2.y(3, chat)) {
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
        s1();
        q1();
        int i2 = this.Y1;
        if ((i2 == 11 || i2 == 34) && !fg7.s1(this.a).M3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.s2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    d76 d76Var = this.v2;
                    if (d76Var != null && d76Var.getParent() != null) {
                        ((ViewGroup) this.v2.getParent()).removeView(this.v2);
                    }
                    sb sbVar = this.C2;
                    if (sbVar != null && sbVar.getParent() != null) {
                        ((ViewGroup) this.C2.getParent()).removeView(this.C2);
                    }
                    tb9 tb9Var = this.j1;
                    if (tb9Var != null) {
                        tb9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.a).b(this, nr7.W2);
        nr7.f(this.a).b(this, nr7.V2);
        nr7.f(this.a).b(this, nr7.U2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.a).n(this, nr7.W2);
        nr7.f(this.a).n(this, nr7.V2);
        nr7.f(this.a).n(this, nr7.U2);
    }

    public final void p1() {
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
        fg7 s1 = fg7.s1(this.a);
        fr frVar = s1.l4;
        wf7 wf7Var = s1.F3;
        if (wf7Var != null) {
            i2 = wf7Var.e(d1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        wf7 wf7Var2 = s1.G3;
        if (wf7Var2 != null) {
            i3 = wf7Var2.e(d1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (d1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, frVar.i2.f()), frVar.k2.f()), frVar.h2.f()), frVar.l2.f()), frVar.n2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, frVar.e2.f()), frVar.f2.f()), frVar.g2.f()), frVar.o2.f()), frVar.p2.f()), frVar.c2.f()), frVar.d2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            fg7 s12 = fg7.s1(this.a);
            fr frVar2 = s12.l4;
            if (!d1 && i >= frVar2.d2.f()) {
                arrayList2.add(j76.a(2131231826, 2131753645));
            }
            j76 b = j76.b(2131231823, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                j76 b2 = j76.b(2131231818, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            wf7 wf7Var3 = s12.F3;
            if (wf7Var3 != null) {
                i4 = wf7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            wf7 wf7Var4 = s12.G3;
            if (wf7Var4 != null) {
                i5 = wf7Var4.a(i, d1);
            } else {
                i5 = 0;
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(j76.b(2131231804, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(j76.b(2131231812, i4, "BoostFeatureReplyColor"));
            }
            if (!d1 && i >= frVar2.e2.f()) {
                arrayList2.add(j76.a(2131231813, 2131753618));
            }
            if (i5 > 0) {
                if (d1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(j76.b(2131231805, i5, str2));
            }
            if (d1 && i >= frVar2.m2.f()) {
                arrayList2.add(j76.a(2131231815, 2131753636));
            }
            if (d1 ? i >= frVar2.n2.f() : i >= frVar2.f2.f()) {
                if (d1) {
                    i7 = 2131753622;
                } else {
                    i7 = 2131753623;
                }
                arrayList2.add(j76.a(2131231806, i7));
            }
            if (d1 && i >= frVar2.i2.f()) {
                arrayList2.add(j76.a(2131231829, 2131753613));
            }
            if (d1 ? i >= frVar2.l2.f() : i >= frVar2.g2.f()) {
                arrayList2.add(new j76(2131231822, 2131753632, -1, "1000+", null));
            }
            if (d1 ? i >= frVar2.k2.f() : i >= frVar2.o2.f()) {
                if (d1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(j76.b(2131231830, 8, str));
            }
            if (d1 ? i >= frVar2.h2.f() : i >= frVar2.p2.f()) {
                if (d1) {
                    i6 = 2131753637;
                } else {
                    i6 = 2131753638;
                }
                arrayList2.add(j76.a(2131231808, i6));
            }
            if (!d1 && i >= frVar2.c2.f()) {
                arrayList2.add(j76.a(2131231814, 2131753614));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    j76 j76Var = (j76) arrayList.get(i8);
                    j76 j76Var2 = (j76) arrayList2.get(i8);
                    int i9 = j76Var.e;
                    if (j76Var2 != null && ((j76Var.f && i9 > 2) || (j76Var.a == j76Var2.a && j76Var.b == j76Var2.b && TextUtils.equals(j76Var.c, j76Var2.c) && TextUtils.equals(j76Var.d, j76Var2.d) && i9 == j76Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new i76(i, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void q1() {
        int i;
        String str = null;
        if (this.a2) {
            this.v2.c(ve6.M0(2131748876, null), false, false);
            return;
        }
        int i2 = this.Y1;
        if (i2 != 19 && i2 != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = ve6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = ve6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
                d76 d76Var = this.v2;
                d76Var.r = false;
                d76Var.d(true);
                return;
            }
            d76 d76Var2 = this.v2;
            if (d76Var2.J == null) {
                iz2 iz2Var = new iz2(d76Var2.getContext(), null);
                d76Var2.J = iz2Var;
                iz2Var.setGravity(3);
                iz2 iz2Var2 = d76Var2.J;
                int i3 = ctb.Fi;
                int i4 = ctb.Ji;
                hz2 hz2Var = iz2Var2.a;
                hz2Var.v = i3;
                hz2Var.w = i4;
                hz2Var.b = 0.8f;
                d76Var2.setClipChildren(false);
                d76Var2.addView(d76Var2.J, uxe.e(-1, 24, 16));
            }
            if (!this.P1) {
                this.v2.c(ve6.M0(2131751998, null), true, true);
            } else {
                int size = hashSet.size();
                d76 d76Var3 = this.v2;
                if (size > 0) {
                    d76Var3.c(ve6.M0(2131745339, null), true, true);
                } else {
                    d76Var3.c(ve6.M0(2131754550, null), true, true);
                }
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        kh1 kh1Var = this.T1;
        boolean z = kh1Var.a;
        if ((z || kh1Var.b) && !kh1Var.l && !kh1Var.d) {
            boolean z2 = kh1Var.m;
            d76 d76Var4 = this.v2;
            if (z2) {
                d76Var4.c(ve6.M0(2131747550, null), true, true);
                return;
            }
            d76Var4.r = false;
            d76Var4.d(true);
            return;
        }
        o51 o51Var = this.J2;
        if (z) {
            boolean k = zn0.k();
            d76 d76Var5 = this.v2;
            if (k) {
                d76Var5.c(ve6.M0(2131753576, null), true, true);
            } else {
                if (d1()) {
                    i = 2131753610;
                } else {
                    i = 2131753648;
                }
                d76Var5.c(ve6.M0(i, null), true, true);
            }
            this.x2.i(ve6.M0(2131753649, null), true, true);
            if (o51Var != null) {
                o51Var.i(ve6.M0(2131753610, null), true, true);
            }
        } else if (kh1Var.m) {
            this.x2.i(ve6.M0(2131747550, null), true, true);
            if (o51Var != null) {
                o51Var.i(ve6.M0(2131747550, null), true, true);
            }
            this.v2.c(ve6.M0(2131747550, null), true, true);
        } else if (zn0.k()) {
            if (o51Var != null) {
                o51Var.i(ve6.M0(2131753610, null), true, true);
            }
            this.x2.i(ve6.M0(2131753649, null), true, true);
            this.v2.c(ve6.M0(2131753576, null), true, true);
        } else {
            if (o51Var != null) {
                o51Var.i(ve6.M0(2131747550, null), true, true);
            }
            this.x2.i(ve6.M0(2131747550, null), true, true);
            this.v2.c(ve6.M0(2131747550, null), true, true);
        }
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(ve6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!bgc.h(this.a).p() && !fg7.s1(this.a).M3() && !this.E2) {
                    this.v2.f.setText(ve6.M0(2131748945, null));
                    o76 o76Var = this.D2;
                    if (o76Var != null) {
                        int i2 = o76Var.e;
                        int i3 = i2 + 1;
                        int i4 = o76Var.f;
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
                        d76 d76Var = this.v2;
                        d76Var.E.p = null;
                        d76Var.G.setVisibility(8);
                        return;
                    }
                    d76 d76Var2 = this.v2;
                    d76Var2.E.p = null;
                    d76Var2.G.setVisibility(8);
                    return;
                }
                this.v2.f.setText(ve6.M0(2131747550, null));
                d76 d76Var3 = this.v2;
                d76Var3.E.p = null;
                d76Var3.G.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new zn2(2131232112, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ve6.M0(2131751719, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        boolean k = zn0.k();
        d76 d76Var4 = this.v2;
        int i5 = 2131753648;
        if (k) {
            cp8 cp8Var = d76Var4.f;
            kh1 kh1Var = this.T1;
            if (kh1Var != null && kh1Var.d) {
                M0 = ve6.M0(2131753576, null);
            } else {
                if (d1()) {
                    i5 = 2131753610;
                }
                M0 = ve6.M0(i5, null);
            }
            cp8Var.setText(M0);
            kh1 kh1Var2 = this.T1;
            if (kh1Var2 != null && kh1Var2.m) {
                this.v2.f.setText(ve6.M0(2131747550, null));
                return;
            }
            return;
        }
        cp8 cp8Var2 = d76Var4.f;
        if (d1()) {
            i5 = 2131753610;
        }
        cp8Var2.setText(ve6.M0(i5, null));
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p76.s1():void");
    }
}
