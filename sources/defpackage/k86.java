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
public class k86 extends mz0 implements as7 {
    public static final int N2 = 0;
    public qb9 A2;
    public final e B2;
    public tb C2;
    public j86 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final mm4 G2;
    public Runnable H2;
    public int I2;
    public final b61 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public yh1 T1;
    public i86 U1;
    public boolean V1;
    public boolean W1;
    public md2 X1;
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
    public h86 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public y76 v2;
    public final TextView w2;
    public b61 x2;
    public Runnable y2;
    public boolean z2;

    public k86(int i, int i2, stb stbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), stbVar);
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
        H(wtb.v0(wtb.h5, this.H0));
        this.K2 = this.F0;
        this.B2 = eVar;
        this.a = i2;
        this.Y1 = i;
        R0();
        s1();
        if (i == 2) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new t76(this, (byte) 0));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new t76(this, (byte) 2));
        }
        r1();
        if (i == 32 || c1()) {
            mm4 mm4Var = new mm4(getContext());
            this.G2 = mm4Var;
            this.c.addView(mm4Var, sye.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            tb tbVar = this.C2;
            if (tbVar != null) {
                ((ViewGroup) tbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pl.o());
            textView.setText(this.v2.getTextView().getText());
            uub.X(textView, wtb.Ji, stbVar);
            textView.setOnClickListener(new s76(this, (byte) 0));
            int M = pl.M(8.0f);
            int i3 = wtb.Fi;
            int v0 = wtb.v0(i3, stbVar);
            int i4 = wtb.d6;
            int o = mo2.o(wtb.v0(i4, stbVar), 120);
            fg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
            qub M2 = uub.M(i3);
            qub g = uub.g(i4, 120);
            textView.setBackground(i0);
            uub.j(textView, i0, M2, g, stbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            b61 b61Var = new b61(stbVar, context, true);
            this.J2 = b61Var;
            b61Var.k();
            b61Var.i(qf6.M0(2131753610, null), false, true);
            b61Var.setOnClickListener(new s76(this, (byte) 1));
            this.b.addView(b61Var, sye.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new u76(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new u76(this, (byte) 4));
    }

    public static j86 a1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = ah7.s1(i2).n4.n1.f();
            obj.f = ah7.s1(i2).n4.o1.f();
            obj.a = 2131232209;
            obj.b = qf6.a0("LimitReachedPinDialogs", null, 2131748697, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedPinDialogsPremium", null, 2131748695, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedPinDialogsLocked", null, 2131748696, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = ah7.s1(i2).n4.r2.f();
            obj.f = ah7.s1(i2).n4.s2.f();
            obj.a = 2131232209;
            obj.b = qf6.a0(null, null, 2131748694, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0(null, null, 2131748692, Integer.valueOf(obj.f));
            obj.d = qf6.a0(null, null, 2131748693, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = ah7.s1(i2).n4.r3.f();
            obj.f = ah7.s1(i2).n4.p1.f();
            obj.a = 2131232208;
            obj.b = qf6.a0("LimitReachedPublicLinks", null, 2131748690, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedPublicLinksPremium", null, 2131748688, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedPublicLinksLocked", null, 2131748689, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = ah7.s1(i2).n4.E1.f();
            obj.f = ah7.s1(i2).n4.D3.f();
            obj.a = 2131232208;
            obj.b = qf6.a0("LimitReachedFolderLinks", null, 2131748703, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedFolderLinksPremium", null, 2131748701, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedFolderLinksLocked", null, 2131748702, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = ah7.s1(i2).n4.N1.f();
            obj.f = ah7.s1(i2).n4.E3.f();
            obj.a = 2131232206;
            obj.b = qf6.a0("LimitReachedSharedFolders", null, 2131748686, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedSharedFoldersPremium", null, 2131748684, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedSharedFoldersLocked", null, 2131748685, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = ah7.s1(i2).n4.j1.f();
            obj.f = ah7.s1(i2).n4.k1.f();
            obj.a = 2131232206;
            obj.b = qf6.a0("LimitReachedFolders", null, 2131748700, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedFoldersPremium", null, 2131748698, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedFoldersLocked", null, 2131748699, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = ah7.s1(i2).n4.l1.f();
            obj.f = ah7.s1(i2).n4.m1.f();
            obj.a = 2131232205;
            obj.b = qf6.a0("LimitReachedChatInFolders", null, 2131748718, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedChatInFoldersPremium", null, 2131748716, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedChatInFoldersLocked", null, 2131748717, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = ah7.s1(i2).n4.v3.f();
            obj.f = ah7.s1(i2).n4.w3.f();
            obj.a = 2131232207;
            obj.b = qf6.a0("LimitReachedCommunities", null, 2131748715, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedCommunitiesPremium", null, 2131748713, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedCommunitiesLocked", null, 2131748714, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232206;
            obj.b = qf6.a0("LimitReachedFileSize", null, 2131748706, "2 GB", "4 GB");
            obj.c = qf6.a0("LimitReachedFileSizePremium", null, 2131748704, "4 GB");
            obj.d = qf6.a0("LimitReachedFileSizeLocked", null, 2131748705, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232204;
            obj.b = qf6.a0("LimitReachedAccounts", null, 2131748720, 3, Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedAccountsPremium", null, 2131748719, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedAccountsPremium", null, 2131748719, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232208;
            obj.b = qf6.a0("LimitReachedAccounts", null, 2131748720, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = ah7.s1(i2).n4.F1.f();
            obj.f = ah7.s1(i2).n4.G1.f();
            obj.a = 2131232210;
            obj.b = qf6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + qf6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = qf6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = qf6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = ah7.s1(i2).n4.J1.f();
            obj.f = ah7.s1(i2).n4.K1.f();
            obj.a = 2131232210;
            obj.b = qf6.a0("LimitReachedStoriesWeekly", null, 2131748672, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748671, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748671, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = ah7.s1(i2).n4.L1.f();
            obj.f = ah7.s1(i2).n4.M1.f();
            obj.a = 2131232210;
            obj.b = qf6.a0("LimitReachedStoriesMonthly", null, 2131748674, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = ah7.s1(i2).n4.L1.f();
            obj.f = ah7.s1(i2).n4.M1.f();
            obj.a = 2131231132;
            obj.b = qf6.a0("LimitReachedStoriesMonthly", null, 2131748674, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(obj.f));
            obj.d = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(obj.e));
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yh1 yh1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && yh1Var != null && eVar.getContext() != null) {
            k86 k86Var = new k86(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            k86Var.m1(yh1Var);
            k86Var.l1(tL_premium_boostsStatus, true);
            k86Var.n1(j);
            if (z) {
                eVar.showDialog(k86Var);
            } else {
                k86Var.show();
            }
        }
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        return new c86(this);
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
                            return qf6.M0(2131743513, null);
                        case 19:
                        case 30:
                            if (!d1()) {
                                i2 = 2131753648;
                            }
                            return qf6.M0(i2, null);
                        case 31:
                            return qf6.M0(2131753585, null);
                        case 32:
                            return qf6.M0(2131753610, null);
                        default:
                            return qf6.M0(2131748721, null);
                    }
                }
                return qf6.M0(2131743513, null);
            }
            return qf6.M0(2131752595, null);
        }
        return qf6.M0(2131752365, null);
    }

    @Override
    public final void K0(psa psaVar) {
        int i;
        Context context = psaVar.getContext();
        b61 b61Var = new b61(this.H0, context, true);
        this.x2 = b61Var;
        b61Var.setFlickeringLoading(true);
        this.x2.i(qf6.M0(2131753649, null), false, true);
        this.x2.setOnClickListener(new s76(this, (byte) 2));
        y76 y76Var = new y76(this, context, this.H0);
        this.v2 = y76Var;
        d5f.b(y76Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            tb tbVar = new tb((byte) 20, context, this);
            this.C2 = tbVar;
            uub.h(wtb.h5, this.H0, tbVar);
            psaVar.addView(this.C2, sye.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        y76 y76Var2 = this.v2;
        float f = (this.s0 / pl.p) + 16.0f;
        psaVar.addView(y76Var2, sye.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = pl.M(72.0f);
        mc9 mc9Var = this.j1;
        mc9Var.setPadding(0, 0, 0, M);
        mc9Var.setClipToPadding(false);
        mc9Var.setClipChildren(false);
        mc9Var.setOnItemClickListener(new vj4(this, (byte) 9));
        mc9Var.setOnItemLongClickListener(new v76(this, (byte) 2));
        this.v2.w.setOnClickListener(new sz5(this, context, (byte) 3));
        this.v2.h.setOnClickListener(new s76(this, (byte) 3));
        this.A2 = new qb9(mc9Var, true);
    }

    public final void T0(final le6 le6Var, boolean z) {
        if (le6Var.a() && !z) {
            return;
        }
        le6Var.setLoading(true);
        ah7.s1(this.a).G0();
        long j = this.R1;
        int i = this.T1.g;
        mo0.a(-j, Arrays.asList(Integer.valueOf(i)), new qic(this) {
            public final k86 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                le6 le6Var2 = le6Var;
                k86 k86Var = this.b;
                switch (b) {
                    case 0:
                        ah7.s1(k86Var.a).G0().a(k86Var.R1, new tt(k86Var, le6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                pl.f3(new pk5(k86Var, le6Var2, (byte) 29), intValue * 1000);
                                return;
                            }
                            wn0.g(intValue);
                        }
                        le6Var2.setLoading(false);
                        return;
                }
            }
        }, new qic(this) {
            public final k86 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                le6 le6Var2 = le6Var;
                k86 k86Var = this.b;
                switch (b) {
                    case 0:
                        ah7.s1(k86Var.a).G0().a(k86Var.R1, new tt(k86Var, le6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                pl.f3(new pk5(k86Var, le6Var2, (byte) 29), intValue * 1000);
                                return;
                            }
                            wn0.g(intValue);
                        }
                        le6Var2.setLoading(false);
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
        b61 b61Var = this.J2;
        if (b61Var != null && b61Var.isAttachedToWindow()) {
            T0(b61Var, false);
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
        ah7 s1 = ah7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(oe2.K(M0, false))) {
            return "https://t.me/boost/" + oe2.K(M0, false);
        }
        return x07.n(j2, "https://t.me/boost/?c=");
    }

    public final String X0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = ah7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (Z0 == null) {
                str2 = "";
            } else {
                str2 = Z0.title;
            }
            return qf6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            if (d1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = qf6.M0(i2, null);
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
            return qf6.a0(null, null, i3, str, qf6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752415;
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                if (d1()) {
                    i = 2131749239;
                } else {
                    i = 2131752416;
                }
                return qf6.a0(null, null, i, new Object[0]);
            }
            if (d1()) {
                i5 = 2131749238;
            }
            return qf6.a0(null, null, i5, Integer.valueOf(this.S1.level), qf6.G(this.S1.level, "BoostStories", new Object[0]));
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
                return qf6.a0(null, null, i3, str, qf6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (d1()) {
                    i5 = 2131749238;
                }
                return qf6.a0(null, null, i5, Integer.valueOf(this.S1.level), qf6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (d1()) {
                    i3 = 2131749166;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return qf6.a0(null, null, i3, str, qf6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (d1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return qf6.a0(null, null, i3, str, qf6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (d1()) {
                i5 = 2131749238;
            }
            return qf6.a0(null, null, i5, Integer.valueOf(this.S1.level), qf6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (d1()) {
                i3 = 2131749166;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return qf6.a0(null, null, i3, str, qf6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Y0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return qf6.a0("BoostsMaxLevelReached", null, 2131753143, new Object[0]);
        }
        int i3 = 2131753648;
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            if (d1()) {
                i3 = 2131753610;
            }
            return qf6.M0(i3, null);
        }
        boolean z = this.V1;
        int i4 = this.Y1;
        if (z) {
            if (i4 == 32) {
                if (d1()) {
                    i3 = 2131753610;
                }
                return qf6.M0(i3, null);
            }
            TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-this.R1));
            if (this.T1.d) {
                return qf6.a0("YouBoostedChannel2", null, 2131742382, M0.title);
            }
            if (d1()) {
                i3 = 2131753610;
            }
            return qf6.M0(i3, null);
        } else if (i4 == 32) {
            if (d1()) {
                i3 = 2131753610;
            }
            return qf6.M0(i3, null);
        } else if (this.T1.d) {
            if (d1()) {
                i2 = 2131742381;
            } else {
                i2 = 2131742383;
            }
            return qf6.M0(i2, null);
        } else {
            if (d1()) {
                i = 2131753512;
            } else {
                i = 2131753513;
            }
            return qf6.M0(i, null);
        }
    }

    public final TLRPC.Chat Z0() {
        return ah7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean d1() {
        return !oe2.V(ah7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == es7.W2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.n1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof ia2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) dq1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) dq1.n(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) dq1.n(4, fragmentStack);
                }
                if (eVar instanceof va2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    wn0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                wn0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof cw1) && booleanValue) {
                wn0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof yi1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof cw1) && !(eVar5 instanceof sl3)) {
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
                    wn0.f(eVar4, chat, true);
                }
            } else {
                ohb ohbVar = ohb.H2;
                if (booleanValue) {
                    if (ohbVar != null && ohbVar.d) {
                        cw1 ga = cw1.ga(-chat.id);
                        LaunchActivity.Q().presentFragment(ga, false, false);
                        ohb.w();
                        dismiss();
                        wn0.f(ga, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) dq1.n(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof cw1) {
                        wn0.f(eVar4, chat, true);
                    }
                } else if (ohbVar != null && ohbVar.d) {
                    cw1 ga2 = cw1.ga(-chat.id);
                    LaunchActivity.Q().presentFragment(ga2, false, false);
                    ohb.w();
                    dismiss();
                    wn0.f(ga2, chat, false);
                } else {
                    dismiss();
                    wn0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == es7.V2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.T1 != null) {
                this.S1.boosts += intValue;
                if (this.Y1 == 32 && (N0 = ah7.s1(this.a).N0(-this.R1)) != null) {
                    N0.boosts_applied += intValue;
                }
                f1();
                l1(tL_premium_boostsStatus, this.V1);
                yh1 yh1Var = this.T1;
                if (this.S1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yh1Var.m = z;
                yh1Var.l = true;
                yh1Var.a(tL_premium_myBoosts);
                if (h1()) {
                    u31 Q = new c41(this.c, this.H0).Q(2131624051, 30, qf6.G(intValue, "BoostingReassignedFromPlural", qf6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == es7.U2) {
            dismiss();
        }
    }

    public final boolean e1() {
        if (c1() && oe2.N(Z0())) {
            return true;
        }
        return false;
    }

    public final void f1() {
        int i;
        h86 h86Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        h86Var.b++;
        h86Var.a = yze.a((i2 - i) / i3, 0.0f, 1.0f);
        h86Var.a0 = true;
        h86Var.b0 = h86Var.n;
        h86Var.j(i2, true);
        h86Var.J.requestLayout();
        h86Var.requestLayout();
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
        es7 f6 = es7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        yh1 yh1Var = this.T1;
        yh1Var.getClass();
        yh1 yh1Var2 = new yh1();
        yh1Var2.a = yh1Var.a;
        yh1Var2.b = yh1Var.b;
        yh1Var2.c = yh1Var.c;
        yh1Var2.d = yh1Var.d;
        yh1Var2.e = yh1Var.e;
        yh1Var2.g = yh1Var.g;
        yh1Var2.h = yh1Var.h;
        yh1Var2.i = yh1Var.i;
        yh1Var2.j = yh1Var.j;
        yh1Var2.k = yh1Var.k;
        yh1Var2.m = yh1Var.m;
        f6.m(es7.q3, tL_premium_boostsStatus, yh1Var2, Long.valueOf(this.R1));
        b61 b61Var = this.J2;
        if (b61Var != null) {
            TLRPC.ChatFull N0 = ah7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                es7.f(this.a).m(es7.p3, new Object[0]);
                dismiss();
                return false;
            }
            b61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        i86 i86Var = this.U1;
        kn0 kn0Var = i86Var.c;
        int indexOfChild = i86Var.indexOfChild(i86Var.b);
        k86 k86Var = i86Var.e;
        if (k86Var.V1) {
            int indexOfChild2 = i86Var.indexOfChild(i86Var.d);
            i86Var.removeView(i86Var.d);
            i86Var.d.removeView(i86Var.a);
            i86Var.d.removeView(kn0Var);
            LinearLayout linearLayout = new LinearLayout(i86Var.getContext());
            i86Var.d = linearLayout;
            linearLayout.setOrientation(0);
            i86Var.d.setWeightSum(1.0f);
            i86Var.d.addView(i86Var.a, sye.p(-2, -2, 1.0f, 0));
            i86Var.d.addView(kn0Var, sye.t(-2, -2, 48, 0, 2, 0, 0));
            i86Var.addView(i86Var.d, indexOfChild2, sye.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = i86Var.indexOfChild(i86Var.a);
            i86Var.removeView(i86Var.a);
            TextView textView = new TextView(i86Var.getContext());
            i86Var.a = textView;
            textView.setTypeface(pl.o());
            i86Var.a.setTextSize(1, 20.0f);
            uub.X(i86Var.a, wtb.G6, k86Var.H0);
            i86Var.a.setGravity(17);
            i86Var.addView(i86Var.a, indexOfChild3, sye.t(-2, -2, 1, 0, 22, 0, 0));
        }
        i86Var.removeView(i86Var.b);
        TextView textView2 = new TextView(i86Var.getContext());
        i86Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = i86Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), i86Var.b.getLineSpacingMultiplier() * 1.1f);
        i86Var.b.setGravity(1);
        uub.X(i86Var.b, wtb.G6, k86Var.H0);
        i86Var.addView(i86Var.b, indexOfChild, sye.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        tr trVar = ah7.s1(this.a).n4;
        boolean d1 = d1();
        int i9 = this.Y1;
        String str = null;
        if (i9 == 20) {
            if (d1) {
                i8 = 2131749164;
            } else {
                i8 = 2131752313;
            }
            str = qf6.a0(null, null, i8, Integer.valueOf(V0()));
        } else if (i9 == 24) {
            if (d1) {
                i7 = 2131749160;
            } else {
                i7 = 2131752310;
            }
            str = qf6.a0(null, null, i7, Integer.valueOf(V0()));
        } else if (i9 == 29) {
            str = qf6.a0(null, null, 2131749163, Integer.valueOf(trVar.n2.f()));
        } else if (i9 == 30) {
            str = qf6.a0(null, null, 2131752307, Integer.valueOf(trVar.d2.f()));
        } else if (i9 == 35) {
            str = qf6.a0(null, null, 2131752314, Integer.valueOf(trVar.e2.f()));
        } else if (i9 == 25) {
            if (d1) {
                f5 = trVar.m2.f();
                i6 = 2131749161;
            } else {
                f5 = trVar.h2.f();
                i6 = 2131752311;
            }
            str = qf6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (d1) {
                f4 = trVar.m2.f();
                i5 = 2131749156;
            } else {
                f4 = trVar.h2.f();
                i5 = 2131752305;
            }
            str = qf6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (d1) {
                i4 = 2131749158;
            } else {
                i4 = 2131752308;
            }
            str = qf6.a0(null, null, i4, Integer.valueOf(trVar.f2.f()));
        } else if (i9 == 28) {
            if (d1) {
                f3 = trVar.o2.f();
                i3 = 2131749159;
            } else {
                f3 = trVar.g2.f();
                i3 = 2131752309;
            }
            str = qf6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (d1) {
                f2 = trVar.l2.f();
                i2 = 2131749157;
            } else {
                f2 = trVar.p2.f();
                i2 = 2131752306;
            }
            str = qf6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (d1) {
                f = trVar.i2.f();
                i = 2131749162;
            } else {
                f = trVar.q2.f();
                i = 2131752312;
            }
            str = qf6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(pl.U2(str));
        q1();
        mm4 mm4Var = this.G2;
        mm4Var.c(false);
        try {
            mm4Var.performHapticFeedback(3);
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
        String G = qf6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                qdVar.U = pl.U2(qf6.a0("RevokeLinkAlertChannel", null, 2131745733, ah7.s1(i).P2 + "/" + oe2.K(chat, false), chat.title));
            } else {
                qdVar.U = pl.U2(qf6.a0("RevokeLinkAlert", null, 2131745734, ah7.s1(i).P2 + "/" + oe2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            qdVar.U = pl.U2(qf6.a0("RevokeLinksAlertChannel", null, 2131745730, new Object[0]));
        } else {
            qdVar.U = pl.U2(qf6.a0("RevokeLinksAlert", null, 2131745731, new Object[0]));
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131745736, null), new y54(this, arrayList, (byte) 17));
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, this.H0);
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
            TLRPC.ChatFull N0 = ah7.s1(this.a).N0(this.F2.id);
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
            long M1 = ah7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = vh3.j(ah7.s1(this.a).P2(user.id));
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
            rj.Z(this.a, arrayList4, 1, new xl3(this, (byte) 21));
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
            bda b = bda.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            dda.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            pl.e3(new u76(this, (byte) 2));
        }
        dismiss();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.K2 && (v0 = wtb.v0(wtb.h5, this.H0)) != this.F0) {
                this.F0 = v0;
                this.K2 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(yh1 yh1Var) {
        this.T1 = yh1Var;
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
        if (TextUtils.isEmpty(str) && !oe2.y(3, chat)) {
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
        if ((i2 == 11 || i2 == 34) && !ah7.s1(this.a).N3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.s2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    y76 y76Var = this.v2;
                    if (y76Var != null && y76Var.getParent() != null) {
                        ((ViewGroup) this.v2.getParent()).removeView(this.v2);
                    }
                    tb tbVar = this.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) this.C2.getParent()).removeView(this.C2);
                    }
                    mc9 mc9Var = this.j1;
                    if (mc9Var != null) {
                        mc9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.W2);
        es7.f(this.a).b(this, es7.V2);
        es7.f(this.a).b(this, es7.U2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.W2);
        es7.f(this.a).n(this, es7.V2);
        es7.f(this.a).n(this, es7.U2);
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
        ah7 s1 = ah7.s1(this.a);
        tr trVar = s1.n4;
        rg7 rg7Var = s1.H3;
        if (rg7Var != null) {
            i2 = rg7Var.e(d1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        rg7 rg7Var2 = s1.I3;
        if (rg7Var2 != null) {
            i3 = rg7Var2.e(d1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (d1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, trVar.j2.f()), trVar.l2.f()), trVar.i2.f()), trVar.m2.f()), trVar.o2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, trVar.f2.f()), trVar.g2.f()), trVar.h2.f()), trVar.p2.f()), trVar.q2.f()), trVar.d2.f()), trVar.e2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            ah7 s12 = ah7.s1(this.a);
            tr trVar2 = s12.n4;
            if (!d1 && i >= trVar2.e2.f()) {
                arrayList2.add(e86.a(2131231826, 2131753645));
            }
            e86 b = e86.b(2131231823, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                e86 b2 = e86.b(2131231818, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            rg7 rg7Var3 = s12.H3;
            if (rg7Var3 != null) {
                i4 = rg7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            rg7 rg7Var4 = s12.I3;
            if (rg7Var4 != null) {
                i5 = rg7Var4.a(i, d1);
            } else {
                i5 = 0;
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(e86.b(2131231804, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(e86.b(2131231812, i4, "BoostFeatureReplyColor"));
            }
            if (!d1 && i >= trVar2.f2.f()) {
                arrayList2.add(e86.a(2131231813, 2131753618));
            }
            if (i5 > 0) {
                if (d1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(e86.b(2131231805, i5, str2));
            }
            if (d1 && i >= trVar2.n2.f()) {
                arrayList2.add(e86.a(2131231815, 2131753636));
            }
            if (d1 ? i >= trVar2.o2.f() : i >= trVar2.g2.f()) {
                if (d1) {
                    i7 = 2131753622;
                } else {
                    i7 = 2131753623;
                }
                arrayList2.add(e86.a(2131231806, i7));
            }
            if (d1 && i >= trVar2.j2.f()) {
                arrayList2.add(e86.a(2131231829, 2131753613));
            }
            if (d1 ? i >= trVar2.m2.f() : i >= trVar2.h2.f()) {
                arrayList2.add(new e86(2131231822, 2131753632, -1, "1000+", null));
            }
            if (d1 ? i >= trVar2.l2.f() : i >= trVar2.p2.f()) {
                if (d1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(e86.b(2131231830, 8, str));
            }
            if (d1 ? i >= trVar2.i2.f() : i >= trVar2.q2.f()) {
                if (d1) {
                    i6 = 2131753637;
                } else {
                    i6 = 2131753638;
                }
                arrayList2.add(e86.a(2131231808, i6));
            }
            if (!d1 && i >= trVar2.d2.f()) {
                arrayList2.add(e86.a(2131231814, 2131753614));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    e86 e86Var = (e86) arrayList.get(i8);
                    e86 e86Var2 = (e86) arrayList2.get(i8);
                    int i9 = e86Var.e;
                    if (e86Var2 != null && ((e86Var.f && i9 > 2) || (e86Var.a == e86Var2.a && e86Var.b == e86Var2.b && TextUtils.equals(e86Var.c, e86Var2.c) && TextUtils.equals(e86Var.d, e86Var2.d) && i9 == e86Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new d86(i, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void q1() {
        int i;
        String str = null;
        if (this.a2) {
            this.v2.c(qf6.M0(2131748876, null), false, false);
            return;
        }
        int i2 = this.Y1;
        if (i2 != 19 && i2 != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = qf6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = qf6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
                y76 y76Var = this.v2;
                y76Var.r = false;
                y76Var.d(true);
                return;
            }
            y76 y76Var2 = this.v2;
            if (y76Var2.J == null) {
                c03 c03Var = new c03(y76Var2.getContext(), null);
                y76Var2.J = c03Var;
                c03Var.setGravity(3);
                c03 c03Var2 = y76Var2.J;
                int i3 = wtb.Fi;
                int i4 = wtb.Ji;
                b03 b03Var = c03Var2.a;
                b03Var.v = i3;
                b03Var.w = i4;
                b03Var.b = 0.8f;
                y76Var2.setClipChildren(false);
                y76Var2.addView(y76Var2.J, sye.e(-1, 24, 16));
            }
            if (!this.P1) {
                this.v2.c(qf6.M0(2131751998, null), true, true);
            } else {
                int size = hashSet.size();
                y76 y76Var3 = this.v2;
                if (size > 0) {
                    y76Var3.c(qf6.M0(2131745332, null), true, true);
                } else {
                    y76Var3.c(qf6.M0(2131754550, null), true, true);
                }
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        yh1 yh1Var = this.T1;
        boolean z = yh1Var.a;
        if ((z || yh1Var.b) && !yh1Var.l && !yh1Var.d) {
            boolean z2 = yh1Var.m;
            y76 y76Var4 = this.v2;
            if (z2) {
                y76Var4.c(qf6.M0(2131747545, null), true, true);
                return;
            }
            y76Var4.r = false;
            y76Var4.d(true);
            return;
        }
        b61 b61Var = this.J2;
        if (z) {
            boolean k = mo0.k();
            y76 y76Var5 = this.v2;
            if (k) {
                y76Var5.c(qf6.M0(2131753576, null), true, true);
            } else {
                if (d1()) {
                    i = 2131753610;
                } else {
                    i = 2131753648;
                }
                y76Var5.c(qf6.M0(i, null), true, true);
            }
            this.x2.i(qf6.M0(2131753649, null), true, true);
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131753610, null), true, true);
            }
        } else if (yh1Var.m) {
            this.x2.i(qf6.M0(2131747545, null), true, true);
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131747545, null), true, true);
            }
            this.v2.c(qf6.M0(2131747545, null), true, true);
        } else if (mo0.k()) {
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131753610, null), true, true);
            }
            this.x2.i(qf6.M0(2131753649, null), true, true);
            this.v2.c(qf6.M0(2131753576, null), true, true);
        } else {
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131747545, null), true, true);
            }
            this.x2.i(qf6.M0(2131747545, null), true, true);
            this.v2.c(qf6.M0(2131747545, null), true, true);
        }
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(qf6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!ygc.h(this.a).p() && !ah7.s1(this.a).N3() && !this.E2) {
                    this.v2.f.setText(qf6.M0(2131748945, null));
                    j86 j86Var = this.D2;
                    if (j86Var != null) {
                        int i2 = j86Var.e;
                        int i3 = i2 + 1;
                        int i4 = j86Var.f;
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
                        y76 y76Var = this.v2;
                        y76Var.E.p = null;
                        y76Var.G.setVisibility(8);
                        return;
                    }
                    y76 y76Var2 = this.v2;
                    y76Var2.E.p = null;
                    y76Var2.G.setVisibility(8);
                    return;
                }
                this.v2.f.setText(qf6.M0(2131747545, null));
                y76 y76Var3 = this.v2;
                y76Var3.E.p = null;
                y76Var3.G.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new no2(2131232112, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131751719, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        boolean k = mo0.k();
        y76 y76Var4 = this.v2;
        int i5 = 2131753648;
        if (k) {
            sp8 sp8Var = y76Var4.f;
            yh1 yh1Var = this.T1;
            if (yh1Var != null && yh1Var.d) {
                M0 = qf6.M0(2131753576, null);
            } else {
                if (d1()) {
                    i5 = 2131753610;
                }
                M0 = qf6.M0(i5, null);
            }
            sp8Var.setText(M0);
            yh1 yh1Var2 = this.T1;
            if (yh1Var2 != null && yh1Var2.m) {
                this.v2.f.setText(qf6.M0(2131747545, null));
                return;
            }
            return;
        }
        sp8 sp8Var2 = y76Var4.f;
        if (d1()) {
            i5 = 2131753610;
        }
        sp8Var2.setText(qf6.M0(i5, null));
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k86.s1():void");
    }
}
