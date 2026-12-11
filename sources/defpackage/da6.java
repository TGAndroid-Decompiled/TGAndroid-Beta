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
public class da6 extends wz0 implements nu7 {
    public static final int N2 = 0;
    public ce9 A2;
    public final e B2;
    public vb C2;
    public ca6 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final an4 G2;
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
    public ba6 U1;
    public boolean V1;
    public boolean W1;
    public td2 X1;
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
    public aa6 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public r96 v2;
    public final TextView w2;
    public l61 x2;
    public Runnable y2;
    public boolean z2;

    public da6(int i, int i2, ewb ewbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), ewbVar);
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
        G(jwb.w0(jwb.h5, this.H0));
        this.K2 = this.F0;
        this.B2 = eVar;
        this.a = i2;
        this.Y1 = i;
        R0();
        s1();
        if (i == 2) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new m96(this, (byte) 0));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new m96(this, (byte) 2));
        }
        r1();
        if (i == 32 || c1()) {
            an4 an4Var = new an4(getContext());
            this.G2 = an4Var;
            this.c.addView(an4Var, b1f.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            vb vbVar = this.C2;
            if (vbVar != null) {
                ((ViewGroup) vbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(am.o());
            textView.setText(this.v2.getTextView().getText());
            hxb.X(textView, jwb.Hi, ewbVar);
            textView.setOnClickListener(new l96(this, (byte) 0));
            int M = am.M(8.0f);
            int i3 = jwb.Di;
            int w0 = jwb.w0(i3, ewbVar);
            int i4 = jwb.d6;
            int o = vo2.o(jwb.w0(i4, ewbVar), 120);
            pg0 i0 = jwb.i0(M, M, M, M, w0, o, o);
            dxb M2 = hxb.M(i3);
            dxb g = hxb.g(i4, 120);
            textView.setBackground(i0);
            hxb.j(textView, i0, M2, g, ewbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            l61 l61Var = new l61(ewbVar, context, true);
            this.J2 = l61Var;
            l61Var.k();
            l61Var.i(jh6.M0(2131753612, null), false, true);
            l61Var.setOnClickListener(new l96(this, (byte) 1));
            this.b.addView(l61Var, b1f.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new n96(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new n96(this, (byte) 4));
    }

    public static ca6 a1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = li7.s1(i2).n4.n1.f();
            obj.f = li7.s1(i2).n4.o1.f();
            obj.a = 2131232211;
            obj.b = jh6.a0("LimitReachedPinDialogs", null, 2131748681, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedPinDialogsPremium", null, 2131748679, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedPinDialogsLocked", null, 2131748680, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = li7.s1(i2).n4.r2.f();
            obj.f = li7.s1(i2).n4.s2.f();
            obj.a = 2131232211;
            obj.b = jh6.a0(null, null, 2131748678, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0(null, null, 2131748676, Integer.valueOf(obj.f));
            obj.d = jh6.a0(null, null, 2131748677, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = li7.s1(i2).n4.r3.f();
            obj.f = li7.s1(i2).n4.p1.f();
            obj.a = 2131232210;
            obj.b = jh6.a0("LimitReachedPublicLinks", null, 2131748674, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedPublicLinksPremium", null, 2131748672, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedPublicLinksLocked", null, 2131748673, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = li7.s1(i2).n4.E1.f();
            obj.f = li7.s1(i2).n4.D3.f();
            obj.a = 2131232210;
            obj.b = jh6.a0("LimitReachedFolderLinks", null, 2131748687, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedFolderLinksPremium", null, 2131748685, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedFolderLinksLocked", null, 2131748686, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = li7.s1(i2).n4.N1.f();
            obj.f = li7.s1(i2).n4.E3.f();
            obj.a = 2131232208;
            obj.b = jh6.a0("LimitReachedSharedFolders", null, 2131748670, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedSharedFoldersPremium", null, 2131748668, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedSharedFoldersLocked", null, 2131748669, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = li7.s1(i2).n4.j1.f();
            obj.f = li7.s1(i2).n4.k1.f();
            obj.a = 2131232208;
            obj.b = jh6.a0("LimitReachedFolders", null, 2131748684, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedFoldersPremium", null, 2131748682, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedFoldersLocked", null, 2131748683, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = li7.s1(i2).n4.l1.f();
            obj.f = li7.s1(i2).n4.m1.f();
            obj.a = 2131232207;
            obj.b = jh6.a0("LimitReachedChatInFolders", null, 2131748702, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedChatInFoldersPremium", null, 2131748700, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedChatInFoldersLocked", null, 2131748701, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = li7.s1(i2).n4.v3.f();
            obj.f = li7.s1(i2).n4.w3.f();
            obj.a = 2131232209;
            obj.b = jh6.a0("LimitReachedCommunities", null, 2131748699, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedCommunitiesPremium", null, 2131748697, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedCommunitiesLocked", null, 2131748698, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232208;
            obj.b = jh6.a0("LimitReachedFileSize", null, 2131748690, "2 GB", "4 GB");
            obj.c = jh6.a0("LimitReachedFileSizePremium", null, 2131748688, "4 GB");
            obj.d = jh6.a0("LimitReachedFileSizeLocked", null, 2131748689, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232206;
            obj.b = jh6.a0("LimitReachedAccounts", null, 2131748704, 3, Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedAccountsPremium", null, 2131748703, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedAccountsPremium", null, 2131748703, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232210;
            obj.b = jh6.a0("LimitReachedAccounts", null, 2131748704, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = li7.s1(i2).n4.F1.f();
            obj.f = li7.s1(i2).n4.G1.f();
            obj.a = 2131232212;
            obj.b = jh6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + jh6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = jh6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = jh6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = li7.s1(i2).n4.J1.f();
            obj.f = li7.s1(i2).n4.K1.f();
            obj.a = 2131232212;
            obj.b = jh6.a0("LimitReachedStoriesWeekly", null, 2131748656, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748655, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748655, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = li7.s1(i2).n4.L1.f();
            obj.f = li7.s1(i2).n4.M1.f();
            obj.a = 2131232212;
            obj.b = jh6.a0("LimitReachedStoriesMonthly", null, 2131748658, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748657, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748657, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = li7.s1(i2).n4.L1.f();
            obj.f = li7.s1(i2).n4.M1.f();
            obj.a = 2131231132;
            obj.b = jh6.a0("LimitReachedStoriesMonthly", null, 2131748658, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = jh6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748657, Integer.valueOf(obj.f));
            obj.d = jh6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748657, Integer.valueOf(obj.e));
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, fi1 fi1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && fi1Var != null && eVar.getContext() != null) {
            da6 da6Var = new da6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            da6Var.m1(fi1Var);
            da6Var.l1(tL_premium_boostsStatus, true);
            da6Var.n1(j);
            if (z) {
                eVar.showDialog(da6Var);
            } else {
                da6Var.show();
            }
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        return new v96(this);
    }

    @Override
    public final CharSequence E0() {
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
                            return jh6.M0(2131743448, null);
                        case 19:
                        case 30:
                            if (!d1()) {
                                i2 = 2131753650;
                            }
                            return jh6.M0(i2, null);
                        case 31:
                            return jh6.M0(2131753587, null);
                        case 32:
                            return jh6.M0(2131753612, null);
                        default:
                            return jh6.M0(2131748705, null);
                    }
                }
                return jh6.M0(2131743448, null);
            }
            return jh6.M0(2131752597, null);
        }
        return jh6.M0(2131752367, null);
    }

    @Override
    public final void K0(bva bvaVar) {
        int i;
        Context context = bvaVar.getContext();
        l61 l61Var = new l61(this.H0, context, true);
        this.x2 = l61Var;
        l61Var.setFlickeringLoading(true);
        this.x2.i(jh6.M0(2131753651, null), false, true);
        this.x2.setOnClickListener(new l96(this, (byte) 2));
        r96 r96Var = new r96(this, context, this.H0);
        this.v2 = r96Var;
        n7f.b(r96Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            vb vbVar = new vb((byte) 20, context, this);
            this.C2 = vbVar;
            hxb.h(jwb.h5, this.H0, vbVar);
            bvaVar.addView(this.C2, b1f.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        r96 r96Var2 = this.v2;
        float f = (this.s0 / am.p) + 16.0f;
        bvaVar.addView(r96Var2, b1f.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = am.M(72.0f);
        ye9 ye9Var = this.j1;
        ye9Var.setPadding(0, 0, 0, M);
        ye9Var.setClipToPadding(false);
        ye9Var.setClipChildren(false);
        ye9Var.setOnItemClickListener(new lk4(this, (byte) 10));
        ye9Var.setOnItemLongClickListener(new o96(this, (byte) 2));
        this.v2.w.setOnClickListener(new gx5(this, context, (byte) 6));
        this.v2.h.setOnClickListener(new l96(this, (byte) 3));
        this.A2 = new ce9(ye9Var, true);
    }

    public final void T0(final eg6 eg6Var, boolean z) {
        if (eg6Var.a() && !z) {
            return;
        }
        eg6Var.setLoading(true);
        li7.s1(this.a).G0();
        long j = this.R1;
        int i = this.T1.g;
        xo0.a(-j, Arrays.asList(Integer.valueOf(i)), new xkc(this) {
            public final da6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                eg6 eg6Var2 = eg6Var;
                da6 da6Var = this.b;
                switch (b) {
                    case 0:
                        li7.s1(da6Var.a).G0().a(da6Var.R1, new qd(da6Var, eg6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                am.g3(new b76(da6Var, eg6Var2, (byte) 4), intValue * 1000);
                                return;
                            }
                            ho0.g(intValue);
                        }
                        eg6Var2.setLoading(false);
                        return;
                }
            }
        }, new xkc(this) {
            public final da6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                eg6 eg6Var2 = eg6Var;
                da6 da6Var = this.b;
                switch (b) {
                    case 0:
                        li7.s1(da6Var.a).G0().a(da6Var.R1, new qd(da6Var, eg6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                am.g3(new b76(da6Var, eg6Var2, (byte) 4), intValue * 1000);
                                return;
                            }
                            ho0.g(intValue);
                        }
                        eg6Var2.setLoading(false);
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
        l61 l61Var = this.J2;
        if (l61Var != null && l61Var.isAttachedToWindow()) {
            T0(l61Var, false);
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
        li7 s1 = li7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(ve2.K(M0, false))) {
            return "https://t.me/boost/" + ve2.K(M0, false);
        }
        return xz6.n(j2, "https://t.me/boost/?c=");
    }

    public final String X0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = li7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (Z0 == null) {
                str2 = "";
            } else {
                str2 = Z0.title;
            }
            return jh6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            if (d1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = jh6.M0(i2, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752318;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            if (d1()) {
                i3 = 2131749150;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return jh6.a0(null, null, i3, str, jh6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752417;
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                if (d1()) {
                    i = 2131749223;
                } else {
                    i = 2131752418;
                }
                return jh6.a0(null, null, i, new Object[0]);
            }
            if (d1()) {
                i5 = 2131749222;
            }
            return jh6.a0(null, null, i5, Integer.valueOf(this.S1.level), jh6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (d1()) {
                    i3 = 2131749150;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return jh6.a0(null, null, i3, str, jh6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (d1()) {
                    i5 = 2131749222;
                }
                return jh6.a0(null, null, i5, Integer.valueOf(this.S1.level), jh6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (d1()) {
                    i3 = 2131749150;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return jh6.a0(null, null, i3, str, jh6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (d1()) {
                i3 = 2131749150;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return jh6.a0(null, null, i3, str, jh6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (d1()) {
                i5 = 2131749222;
            }
            return jh6.a0(null, null, i5, Integer.valueOf(this.S1.level), jh6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (d1()) {
                i3 = 2131749150;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return jh6.a0(null, null, i3, str, jh6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Y0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return jh6.a0("BoostsMaxLevelReached", null, 2131753145, new Object[0]);
        }
        int i3 = 2131753650;
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            if (d1()) {
                i3 = 2131753612;
            }
            return jh6.M0(i3, null);
        }
        boolean z = this.V1;
        int i4 = this.Y1;
        if (z) {
            if (i4 == 32) {
                if (d1()) {
                    i3 = 2131753612;
                }
                return jh6.M0(i3, null);
            }
            TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-this.R1));
            if (this.T1.d) {
                return jh6.a0("YouBoostedChannel2", null, 2131742317, M0.title);
            }
            if (d1()) {
                i3 = 2131753612;
            }
            return jh6.M0(i3, null);
        } else if (i4 == 32) {
            if (d1()) {
                i3 = 2131753612;
            }
            return jh6.M0(i3, null);
        } else if (this.T1.d) {
            if (d1()) {
                i2 = 2131742316;
            } else {
                i2 = 2131742318;
            }
            return jh6.M0(i2, null);
        } else {
            if (d1()) {
                i = 2131753514;
            } else {
                i = 2131753515;
            }
            return jh6.M0(i, null);
        }
    }

    public final TLRPC.Chat Z0() {
        return li7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean d1() {
        return !ve2.V(li7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == ru7.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.n1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof oa2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) kq1.o(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) kq1.o(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) kq1.o(4, fragmentStack);
                }
                if (eVar instanceof cb2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).b0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).b0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    ho0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                ho0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof hw1) && booleanValue) {
                ho0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof fj1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof hw1) && !(eVar5 instanceof am3)) {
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
                    ho0.f(eVar4, chat, true);
                }
            } else {
                bkb bkbVar = bkb.H2;
                if (booleanValue) {
                    if (bkbVar != null && bkbVar.d) {
                        hw1 ha = hw1.ha(-chat.id);
                        LaunchActivity.Q().presentFragment(ha, false, false);
                        bkb.w();
                        dismiss();
                        ho0.f(ha, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) kq1.o(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof hw1) {
                        ho0.f(eVar4, chat, true);
                    }
                } else if (bkbVar != null && bkbVar.d) {
                    hw1 ha2 = hw1.ha(-chat.id);
                    LaunchActivity.Q().presentFragment(ha2, false, false);
                    bkb.w();
                    dismiss();
                    ho0.f(ha2, chat, false);
                } else {
                    dismiss();
                    ho0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == ru7.X2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.T1 != null) {
                this.S1.boosts += intValue;
                if (this.Y1 == 32 && (N0 = li7.s1(this.a).N0(-this.R1)) != null) {
                    N0.boosts_applied += intValue;
                }
                f1();
                l1(tL_premium_boostsStatus, this.V1);
                fi1 fi1Var = this.T1;
                if (this.S1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                fi1Var.m = z;
                fi1Var.l = true;
                fi1Var.a(tL_premium_myBoosts);
                if (h1()) {
                    e41 Q = new m41(this.c, this.H0).Q(2131624052, 30, jh6.G(intValue, "BoostingReassignedFromPlural", jh6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == ru7.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        if (c1() && ve2.N(Z0())) {
            return true;
        }
        return false;
    }

    public final void f1() {
        int i;
        aa6 aa6Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        aa6Var.b++;
        aa6Var.a = i2f.a((i2 - i) / i3, 0.0f, 1.0f);
        aa6Var.a0 = true;
        aa6Var.b0 = aa6Var.n;
        aa6Var.j(i2, true);
        aa6Var.J.requestLayout();
        aa6Var.requestLayout();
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
        ru7 f6 = ru7.f(this.a);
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
        f6.m(ru7.s3, tL_premium_boostsStatus, fi1Var2, Long.valueOf(this.R1));
        l61 l61Var = this.J2;
        if (l61Var != null) {
            TLRPC.ChatFull N0 = li7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                ru7.f(this.a).m(ru7.r3, new Object[0]);
                dismiss();
                return false;
            }
            l61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        ba6 ba6Var = this.U1;
        vn0 vn0Var = ba6Var.c;
        int indexOfChild = ba6Var.indexOfChild(ba6Var.b);
        da6 da6Var = ba6Var.e;
        if (da6Var.V1) {
            int indexOfChild2 = ba6Var.indexOfChild(ba6Var.d);
            ba6Var.removeView(ba6Var.d);
            ba6Var.d.removeView(ba6Var.a);
            ba6Var.d.removeView(vn0Var);
            LinearLayout linearLayout = new LinearLayout(ba6Var.getContext());
            ba6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            ba6Var.d.setWeightSum(1.0f);
            ba6Var.d.addView(ba6Var.a, b1f.p(-2, -2, 1.0f, 0));
            ba6Var.d.addView(vn0Var, b1f.t(-2, -2, 48, 0, 2, 0, 0));
            ba6Var.addView(ba6Var.d, indexOfChild2, b1f.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = ba6Var.indexOfChild(ba6Var.a);
            ba6Var.removeView(ba6Var.a);
            TextView textView = new TextView(ba6Var.getContext());
            ba6Var.a = textView;
            textView.setTypeface(am.o());
            ba6Var.a.setTextSize(1, 20.0f);
            hxb.X(ba6Var.a, jwb.G6, da6Var.H0);
            ba6Var.a.setGravity(17);
            ba6Var.addView(ba6Var.a, indexOfChild3, b1f.t(-2, -2, 1, 0, 22, 0, 0));
        }
        ba6Var.removeView(ba6Var.b);
        TextView textView2 = new TextView(ba6Var.getContext());
        ba6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = ba6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), ba6Var.b.getLineSpacingMultiplier() * 1.1f);
        ba6Var.b.setGravity(1);
        hxb.X(ba6Var.b, jwb.G6, da6Var.H0);
        ba6Var.addView(ba6Var.b, indexOfChild, b1f.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        fs fsVar = li7.s1(this.a).n4;
        boolean d1 = d1();
        int i9 = this.Y1;
        String str = null;
        if (i9 == 20) {
            if (d1) {
                i8 = 2131749148;
            } else {
                i8 = 2131752315;
            }
            str = jh6.a0(null, null, i8, Integer.valueOf(V0()));
        } else if (i9 == 24) {
            if (d1) {
                i7 = 2131749144;
            } else {
                i7 = 2131752312;
            }
            str = jh6.a0(null, null, i7, Integer.valueOf(V0()));
        } else if (i9 == 29) {
            str = jh6.a0(null, null, 2131749147, Integer.valueOf(fsVar.n2.f()));
        } else if (i9 == 30) {
            str = jh6.a0(null, null, 2131752309, Integer.valueOf(fsVar.d2.f()));
        } else if (i9 == 35) {
            str = jh6.a0(null, null, 2131752316, Integer.valueOf(fsVar.e2.f()));
        } else if (i9 == 25) {
            if (d1) {
                f5 = fsVar.m2.f();
                i6 = 2131749145;
            } else {
                f5 = fsVar.h2.f();
                i6 = 2131752313;
            }
            str = jh6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (d1) {
                f4 = fsVar.m2.f();
                i5 = 2131749140;
            } else {
                f4 = fsVar.h2.f();
                i5 = 2131752307;
            }
            str = jh6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (d1) {
                i4 = 2131749142;
            } else {
                i4 = 2131752310;
            }
            str = jh6.a0(null, null, i4, Integer.valueOf(fsVar.f2.f()));
        } else if (i9 == 28) {
            if (d1) {
                f3 = fsVar.o2.f();
                i3 = 2131749143;
            } else {
                f3 = fsVar.g2.f();
                i3 = 2131752311;
            }
            str = jh6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (d1) {
                f2 = fsVar.l2.f();
                i2 = 2131749141;
            } else {
                f2 = fsVar.p2.f();
                i2 = 2131752308;
            }
            str = jh6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (d1) {
                f = fsVar.i2.f();
                i = 2131749146;
            } else {
                f = fsVar.q2.f();
                i = 2131752314;
            }
            str = jh6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(am.V2(str));
        q1();
        an4 an4Var = this.G2;
        an4Var.c(false);
        try {
            an4Var.performHapticFeedback(3);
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
        String G = jh6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                ceVar.U = am.V2(jh6.a0("RevokeLinkAlertChannel", null, 2131745676, li7.s1(i).P2 + "/" + ve2.K(chat, false), chat.title));
            } else {
                ceVar.U = am.V2(jh6.a0("RevokeLinkAlert", null, 2131745677, li7.s1(i).P2 + "/" + ve2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            ceVar.U = am.V2(jh6.a0("RevokeLinksAlertChannel", null, 2131745673, new Object[0]));
        } else {
            ceVar.U = am.V2(jh6.a0("RevokeLinksAlert", null, 2131745674, new Object[0]));
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131745679, null), new e64(this, arrayList, (byte) 17));
        ceVar.show();
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, this.H0);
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
            TLRPC.ChatFull N0 = li7.s1(this.a).N0(this.F2.id);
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
            long M1 = li7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = fi3.j(li7.s1(this.a).P2(user.id));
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
            ck.Z(this.a, arrayList4, 1, new fm3(this, (byte) 21));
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
            gfa b = gfa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            ifa.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            am.f3(new n96(this, (byte) 2));
        }
        dismiss();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.K2 && (w0 = jwb.w0(jwb.h5, this.H0)) != this.F0) {
                this.F0 = w0;
                this.K2 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(fi1 fi1Var) {
        this.T1 = fi1Var;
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
        if (TextUtils.isEmpty(str) && !ve2.y(3, chat)) {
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
        if ((i2 == 11 || i2 == 34) && !li7.s1(this.a).N3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.s2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    r96 r96Var = this.v2;
                    if (r96Var != null && r96Var.getParent() != null) {
                        ((ViewGroup) this.v2.getParent()).removeView(this.v2);
                    }
                    vb vbVar = this.C2;
                    if (vbVar != null && vbVar.getParent() != null) {
                        ((ViewGroup) this.C2.getParent()).removeView(this.C2);
                    }
                    ye9 ye9Var = this.j1;
                    if (ye9Var != null) {
                        ye9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.Y2);
        ru7.f(this.a).b(this, ru7.X2);
        ru7.f(this.a).b(this, ru7.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.Y2);
        ru7.f(this.a).n(this, ru7.X2);
        ru7.f(this.a).n(this, ru7.W2);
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
        li7 s1 = li7.s1(this.a);
        fs fsVar = s1.n4;
        bi7 bi7Var = s1.H3;
        if (bi7Var != null) {
            i2 = bi7Var.e(d1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        bi7 bi7Var2 = s1.I3;
        if (bi7Var2 != null) {
            i3 = bi7Var2.e(d1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (d1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, fsVar.j2.f()), fsVar.l2.f()), fsVar.i2.f()), fsVar.m2.f()), fsVar.o2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, fsVar.f2.f()), fsVar.g2.f()), fsVar.h2.f()), fsVar.p2.f()), fsVar.q2.f()), fsVar.d2.f()), fsVar.e2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            li7 s12 = li7.s1(this.a);
            fs fsVar2 = s12.n4;
            if (!d1 && i >= fsVar2.e2.f()) {
                arrayList2.add(x96.a(2131231827, 2131753647));
            }
            x96 b = x96.b(2131231824, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                x96 b2 = x96.b(2131231819, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            bi7 bi7Var3 = s12.H3;
            if (bi7Var3 != null) {
                i4 = bi7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            bi7 bi7Var4 = s12.I3;
            if (bi7Var4 != null) {
                i5 = bi7Var4.a(i, d1);
            } else {
                i5 = 0;
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(x96.b(2131231805, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(x96.b(2131231813, i4, "BoostFeatureReplyColor"));
            }
            if (!d1 && i >= fsVar2.f2.f()) {
                arrayList2.add(x96.a(2131231814, 2131753620));
            }
            if (i5 > 0) {
                if (d1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(x96.b(2131231806, i5, str2));
            }
            if (d1 && i >= fsVar2.n2.f()) {
                arrayList2.add(x96.a(2131231816, 2131753638));
            }
            if (d1 ? i >= fsVar2.o2.f() : i >= fsVar2.g2.f()) {
                if (d1) {
                    i7 = 2131753624;
                } else {
                    i7 = 2131753625;
                }
                arrayList2.add(x96.a(2131231807, i7));
            }
            if (d1 && i >= fsVar2.j2.f()) {
                arrayList2.add(x96.a(2131231830, 2131753615));
            }
            if (d1 ? i >= fsVar2.m2.f() : i >= fsVar2.h2.f()) {
                arrayList2.add(new x96(2131231823, 2131753634, -1, "1000+", null));
            }
            if (d1 ? i >= fsVar2.l2.f() : i >= fsVar2.p2.f()) {
                if (d1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(x96.b(2131231831, 8, str));
            }
            if (d1 ? i >= fsVar2.i2.f() : i >= fsVar2.q2.f()) {
                if (d1) {
                    i6 = 2131753639;
                } else {
                    i6 = 2131753640;
                }
                arrayList2.add(x96.a(2131231809, i6));
            }
            if (!d1 && i >= fsVar2.d2.f()) {
                arrayList2.add(x96.a(2131231815, 2131753616));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    x96 x96Var = (x96) arrayList.get(i8);
                    x96 x96Var2 = (x96) arrayList2.get(i8);
                    int i9 = x96Var.e;
                    if (x96Var2 != null && ((x96Var.f && i9 > 2) || (x96Var.a == x96Var2.a && x96Var.b == x96Var2.b && TextUtils.equals(x96Var.c, x96Var2.c) && TextUtils.equals(x96Var.d, x96Var2.d) && i9 == x96Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new w96(i, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void q1() {
        int i;
        String str = null;
        if (this.a2) {
            this.v2.c(jh6.M0(2131748860, null), false, false);
            return;
        }
        int i2 = this.Y1;
        if (i2 != 19 && i2 != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = jh6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = jh6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
                r96 r96Var = this.v2;
                r96Var.r = false;
                r96Var.d(true);
                return;
            }
            r96 r96Var2 = this.v2;
            if (r96Var2.J == null) {
                i03 i03Var = new i03(r96Var2.getContext(), null);
                r96Var2.J = i03Var;
                i03Var.setGravity(3);
                i03 i03Var2 = r96Var2.J;
                int i3 = jwb.Di;
                int i4 = jwb.Hi;
                h03 h03Var = i03Var2.a;
                h03Var.v = i3;
                h03Var.w = i4;
                h03Var.b = 0.8f;
                r96Var2.setClipChildren(false);
                r96Var2.addView(r96Var2.J, b1f.e(-1, 24, 16));
            }
            if (!this.P1) {
                this.v2.c(jh6.M0(2131752000, null), true, true);
            } else {
                int size = hashSet.size();
                r96 r96Var3 = this.v2;
                if (size > 0) {
                    r96Var3.c(jh6.M0(2131745269, null), true, true);
                } else {
                    r96Var3.c(jh6.M0(2131754550, null), true, true);
                }
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        fi1 fi1Var = this.T1;
        boolean z = fi1Var.a;
        if ((z || fi1Var.b) && !fi1Var.l && !fi1Var.d) {
            boolean z2 = fi1Var.m;
            r96 r96Var4 = this.v2;
            if (z2) {
                r96Var4.c(jh6.M0(2131747489, null), true, true);
                return;
            }
            r96Var4.r = false;
            r96Var4.d(true);
            return;
        }
        l61 l61Var = this.J2;
        if (z) {
            boolean k = xo0.k();
            r96 r96Var5 = this.v2;
            if (k) {
                r96Var5.c(jh6.M0(2131753578, null), true, true);
            } else {
                if (d1()) {
                    i = 2131753612;
                } else {
                    i = 2131753650;
                }
                r96Var5.c(jh6.M0(i, null), true, true);
            }
            this.x2.i(jh6.M0(2131753651, null), true, true);
            if (l61Var != null) {
                l61Var.i(jh6.M0(2131753612, null), true, true);
            }
        } else if (fi1Var.m) {
            this.x2.i(jh6.M0(2131747489, null), true, true);
            if (l61Var != null) {
                l61Var.i(jh6.M0(2131747489, null), true, true);
            }
            this.v2.c(jh6.M0(2131747489, null), true, true);
        } else if (xo0.k()) {
            if (l61Var != null) {
                l61Var.i(jh6.M0(2131753612, null), true, true);
            }
            this.x2.i(jh6.M0(2131753651, null), true, true);
            this.v2.c(jh6.M0(2131753578, null), true, true);
        } else {
            if (l61Var != null) {
                l61Var.i(jh6.M0(2131747489, null), true, true);
            }
            this.x2.i(jh6.M0(2131747489, null), true, true);
            this.v2.c(jh6.M0(2131747489, null), true, true);
        }
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(jh6.M0(2131748860, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!djc.h(this.a).p() && !li7.s1(this.a).N3() && !this.E2) {
                    this.v2.f.setText(jh6.M0(2131748929, null));
                    ca6 ca6Var = this.D2;
                    if (ca6Var != null) {
                        int i2 = ca6Var.e;
                        int i3 = i2 + 1;
                        int i4 = ca6Var.f;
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
                        r96 r96Var = this.v2;
                        r96Var.E.p = null;
                        r96Var.G.setVisibility(8);
                        return;
                    }
                    r96 r96Var2 = this.v2;
                    r96Var2.E.p = null;
                    r96Var2.G.setVisibility(8);
                    return;
                }
                this.v2.f.setText(jh6.M0(2131747489, null));
                r96 r96Var3 = this.v2;
                r96Var3.E.p = null;
                r96Var3.G.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new wo2(2131232114, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131751721, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        boolean k = xo0.k();
        r96 r96Var4 = this.v2;
        int i5 = 2131753650;
        if (k) {
            ds8 ds8Var = r96Var4.f;
            fi1 fi1Var = this.T1;
            if (fi1Var != null && fi1Var.d) {
                M0 = jh6.M0(2131753578, null);
            } else {
                if (d1()) {
                    i5 = 2131753612;
                }
                M0 = jh6.M0(i5, null);
            }
            ds8Var.setText(M0);
            fi1 fi1Var2 = this.T1;
            if (fi1Var2 != null && fi1Var2.m) {
                this.v2.f.setText(jh6.M0(2131747489, null));
                return;
            }
            return;
        }
        ds8 ds8Var2 = r96Var4.f;
        if (d1()) {
            i5 = 2131753612;
        }
        ds8Var2.setText(jh6.M0(i5, null));
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.s1():void");
    }
}
