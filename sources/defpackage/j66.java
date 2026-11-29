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
public class j66 extends nz0 implements kp7 {
    public static final int R2 = 0;
    public final TextView A2;
    public c61 B2;
    public Runnable C2;
    public boolean D2;
    public x89 E2;
    public final e F2;
    public tb G2;
    public i66 H2;
    public boolean I2;
    public TLRPC.Chat J2;
    public final xk4 K2;
    public Runnable L2;
    public int M2;
    public final c61 N2;
    public int O2;
    public int P2;
    public String Q2;
    public int S1;
    public boolean T1;
    public int U1;
    public long V1;
    public TL_stories.TL_premium_boostsStatus W1;
    public wh1 X1;
    public h66 Y1;
    public boolean Z1;
    public boolean a2;
    public bd2 b2;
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
    public g66 s2;
    public final HashSet t2;
    public final ArrayList u2;
    public final ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public ArrayList y2;
    public y56 z2;

    public j66(int i, int i2, wqb wqbVar, Context context, e eVar) {
        super(context, eVar, false, h1(i), wqbVar);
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
        K(brb.v0(brb.h5, this.J0));
        this.O2 = this.H0;
        this.F2 = eVar;
        this.a = i2;
        this.c2 = i;
        X0();
        y1();
        if (i == 2) {
            this.D2 = true;
            y1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new s56(this, (byte) 0));
        } else if (i == 5) {
            this.D2 = true;
            y1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new s56(this, (byte) 2));
        }
        x1();
        if (i == 32 || i1()) {
            xk4 xk4Var = new xk4(getContext());
            this.K2 = xk4Var;
            this.c.addView(xk4Var, dve.c(-1.0f, -1));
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
            textView.setTypeface(hm.o());
            textView.setText(this.z2.getTextView().getText());
            asb.X(textView, brb.Ji, wqbVar);
            textView.setOnClickListener(new r56(this, (byte) 0));
            int L = hm.L(8.0f);
            int i3 = brb.Fi;
            int v0 = brb.v0(i3, wqbVar);
            int i4 = brb.d6;
            int p = co2.p(brb.v0(i4, wqbVar), 120);
            hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
            wrb M = asb.M(i3);
            wrb g = asb.g(i4, 120);
            textView.setBackground(i0);
            asb.j(textView, i0, M, g, wqbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.z2.getParent()).removeView(this.z2);
            c61 c61Var = new c61(wqbVar, context, true);
            this.N2 = c61Var;
            c61Var.k();
            c61Var.i(nd6.M0(2131753586, null), false, true);
            c61Var.setOnClickListener(new r56(this, (byte) 1));
            this.b.addView(c61Var, dve.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new t56(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new t56(this, (byte) 4));
    }

    public static i66 g1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = 0;
        obj.f = 0;
        if (i == 0) {
            obj.e = ye7.t1(i2).m4.l1.f();
            obj.f = ye7.t1(i2).m4.m1.f();
            obj.a = 2131232207;
            obj.b = nd6.a0("LimitReachedPinDialogs", null, 2131748676, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedPinDialogsPremium", null, 2131748674, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedPinDialogsLocked", null, 2131748675, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 33) {
            obj.e = ye7.t1(i2).m4.p2.f();
            obj.f = ye7.t1(i2).m4.q2.f();
            obj.a = 2131232207;
            obj.b = nd6.a0(null, null, 2131748673, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0(null, null, 2131748671, Integer.valueOf(obj.f));
            obj.d = nd6.a0(null, null, 2131748672, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 2) {
            obj.e = ye7.t1(i2).m4.p3.f();
            obj.f = ye7.t1(i2).m4.n1.f();
            obj.a = 2131232206;
            obj.b = nd6.a0("LimitReachedPublicLinks", null, 2131748669, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedPublicLinksPremium", null, 2131748667, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedPublicLinksLocked", null, 2131748668, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 12) {
            obj.e = ye7.t1(i2).m4.C1.f();
            obj.f = ye7.t1(i2).m4.B3.f();
            obj.a = 2131232206;
            obj.b = nd6.a0("LimitReachedFolderLinks", null, 2131748682, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedFolderLinksPremium", null, 2131748680, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedFolderLinksLocked", null, 2131748681, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 13) {
            obj.e = ye7.t1(i2).m4.L1.f();
            obj.f = ye7.t1(i2).m4.C3.f();
            obj.a = 2131232204;
            obj.b = nd6.a0("LimitReachedSharedFolders", null, 2131748665, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedSharedFoldersPremium", null, 2131748663, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedSharedFoldersLocked", null, 2131748664, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 3) {
            obj.e = ye7.t1(i2).m4.h1.f();
            obj.f = ye7.t1(i2).m4.i1.f();
            obj.a = 2131232204;
            obj.b = nd6.a0("LimitReachedFolders", null, 2131748679, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedFoldersPremium", null, 2131748677, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedFoldersLocked", null, 2131748678, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 4) {
            obj.e = ye7.t1(i2).m4.j1.f();
            obj.f = ye7.t1(i2).m4.k1.f();
            obj.a = 2131232203;
            obj.b = nd6.a0("LimitReachedChatInFolders", null, 2131748697, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedChatInFoldersPremium", null, 2131748695, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedChatInFoldersLocked", null, 2131748696, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 5) {
            obj.e = ye7.t1(i2).m4.t3.f();
            obj.f = ye7.t1(i2).m4.u3.f();
            obj.a = 2131232205;
            obj.b = nd6.a0("LimitReachedCommunities", null, 2131748694, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedCommunitiesPremium", null, 2131748692, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedCommunitiesLocked", null, 2131748693, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 6) {
            obj.e = 100;
            obj.f = 200;
            obj.a = 2131232204;
            obj.b = nd6.a0("LimitReachedFileSize", null, 2131748685, "2 GB", "4 GB");
            obj.c = nd6.a0("LimitReachedFileSizePremium", null, 2131748683, "4 GB");
            obj.d = nd6.a0("LimitReachedFileSizeLocked", null, 2131748684, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.e = 3;
            obj.f = 4;
            obj.a = 2131232202;
            obj.b = nd6.a0("LimitReachedAccounts", null, 2131748699, 3, Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedAccountsPremium", null, 2131748698, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedAccountsPremium", null, 2131748698, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 11) {
            obj.e = 0;
            obj.f = 0;
            obj.a = 2131232206;
            obj.b = nd6.a0("LimitReachedAccounts", null, 2131748699, 0, Integer.valueOf(obj.f));
            obj.c = "";
            obj.d = "";
            return obj;
        } else if (i == 14) {
            obj.e = ye7.t1(i2).m4.D1.f();
            obj.f = ye7.t1(i2).m4.E1.f();
            obj.a = 2131232208;
            obj.b = nd6.H(',', "LimitReachedStoriesCount2First", obj.e) + "\n" + nd6.H(',', "LimitReachedStoriesCount2Second", obj.f);
            obj.c = nd6.H(',', "LimitReachedStoriesCount2Premium", obj.f);
            obj.d = nd6.H(',', "LimitReachedStoriesCount2Premium", obj.e);
            return obj;
        } else if (i == 15) {
            obj.e = ye7.t1(i2).m4.H1.f();
            obj.f = ye7.t1(i2).m4.I1.f();
            obj.a = 2131232208;
            obj.b = nd6.a0("LimitReachedStoriesWeekly", null, 2131748651, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748650, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748650, Integer.valueOf(obj.e));
            return obj;
        } else if (i == 16) {
            obj.e = ye7.t1(i2).m4.J1.f();
            obj.f = ye7.t1(i2).m4.K1.f();
            obj.a = 2131232208;
            obj.b = nd6.a0("LimitReachedStoriesMonthly", null, 2131748653, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748652, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748652, Integer.valueOf(obj.e));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.e = ye7.t1(i2).m4.J1.f();
            obj.f = ye7.t1(i2).m4.K1.f();
            obj.a = 2131231130;
            obj.b = nd6.a0("LimitReachedStoriesMonthly", null, 2131748653, Integer.valueOf(obj.e), Integer.valueOf(obj.f));
            obj.c = nd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748652, Integer.valueOf(obj.f));
            obj.d = nd6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748652, Integer.valueOf(obj.e));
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

    public static void o1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, wh1 wh1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && wh1Var != null && eVar.getContext() != null) {
            j66 j66Var = new j66(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            j66Var.s1(wh1Var);
            j66Var.r1(tL_premium_boostsStatus, true);
            j66Var.t1(j);
            if (z) {
                eVar.showDialog(j66Var);
            } else {
                j66Var.show();
            }
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        return new b66(this);
    }

    @Override
    public final CharSequence K0() {
        int i = this.c2;
        if (i != 11) {
            if (i != 34) {
                if (i != 35) {
                    int i2 = 2131753586;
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
                            return nd6.M0(2131743497, null);
                        case 19:
                        case 30:
                            if (!j1()) {
                                i2 = 2131753624;
                            }
                            return nd6.M0(i2, null);
                        case 31:
                            return nd6.M0(2131753561, null);
                        case 32:
                            return nd6.M0(2131753586, null);
                        default:
                            return nd6.M0(2131748700, null);
                    }
                }
                return nd6.M0(2131743497, null);
            }
            return nd6.M0(2131752571, null);
        }
        return nd6.M0(2131752341, null);
    }

    @Override
    public final void Q0(rpa rpaVar) {
        int i;
        Context context = rpaVar.getContext();
        c61 c61Var = new c61(this.J0, context, true);
        this.B2 = c61Var;
        c61Var.setFlickeringLoading(true);
        this.B2.i(nd6.M0(2131753625, null), false, true);
        this.B2.setOnClickListener(new r56(this, (byte) 2));
        y56 y56Var = new y56(this, context, this.J0);
        this.z2 = y56Var;
        s1f.b(y56Var, 0.02f, 1.2f);
        if (!this.s1 && (i = this.c2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            tb tbVar = new tb((byte) 20, context, this);
            this.G2 = tbVar;
            asb.h(brb.h5, this.J0, tbVar);
            rpaVar.addView(this.G2, dve.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        y56 y56Var2 = this.z2;
        float f = (this.u0 / hm.p) + 16.0f;
        rpaVar.addView(y56Var2, dve.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int L = hm.L(72.0f);
        u99 u99Var = this.n1;
        u99Var.setPadding(0, 0, 0, L);
        u99Var.setClipToPadding(false);
        u99Var.setClipChildren(false);
        u99Var.setOnItemClickListener(new mh4(this, (byte) 10));
        u99Var.setOnItemLongClickListener(new u56(this, (byte) 2));
        this.z2.w.setOnClickListener(new qx5(this, context, (byte) 3));
        this.z2.h.setOnClickListener(new r56(this, (byte) 3));
        this.E2 = new x89(u99Var, true);
    }

    public final void Z0(final jc6 jc6Var, boolean z) {
        if (jc6Var.a() && !z) {
            return;
        }
        jc6Var.setLoading(true);
        ye7.t1(this.a).H0();
        long j = this.V1;
        int i = this.X1.g;
        oo0.a(-j, Arrays.asList(Integer.valueOf(i)), new rfc(this) {
            public final j66 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                jc6 jc6Var2 = jc6Var;
                j66 j66Var = this.b;
                switch (b) {
                    case 0:
                        ye7.t1(j66Var.a).H0().a(j66Var.V1, new gu(j66Var, jc6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 24));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                hm.d3(new x56(j66Var, jc6Var2, (byte) 0), intValue * 1000);
                                return;
                            }
                            yn0.g(intValue);
                        }
                        jc6Var2.setLoading(false);
                        return;
                }
            }
        }, new rfc(this) {
            public final j66 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                jc6 jc6Var2 = jc6Var;
                j66 j66Var = this.b;
                switch (b) {
                    case 0:
                        ye7.t1(j66Var.a).H0().a(j66Var.V1, new gu(j66Var, jc6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 24));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                hm.d3(new x56(j66Var, jc6Var2, (byte) 0), intValue * 1000);
                                return;
                            }
                            yn0.g(intValue);
                        }
                        jc6Var2.setLoading(false);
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
        c61 c61Var = this.N2;
        if (c61Var != null && c61Var.isAttachedToWindow()) {
            Z0(c61Var, false);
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
        ye7 t1 = ye7.t1(i);
        long j2 = -j;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(de2.K(N0, false))) {
            return "https://t.me/boost/" + de2.K(N0, false);
        }
        return ow6.n(j2, "https://t.me/boost/?c=");
    }

    public final String d1(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.c2 == 32) {
            TLRPC.Chat f1 = f1();
            TLRPC.ChatFull O0 = ye7.t1(this.a).O0(-this.V1);
            int max = Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0);
            if (f1 == null) {
                str2 = "";
            } else {
                str2 = f1.title;
            }
            return nd6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-this.V1));
        if (N0 == null) {
            if (j1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = nd6.M0(i2, null);
        } else {
            str = N0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752292;
        if (k1() && this.W1.next_level_boosts != 0 && z) {
            if (j1()) {
                i3 = 2131749142;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.W1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return nd6.a0(null, null, i3, str, nd6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752391;
        if (z2 && this.X1.d) {
            if (this.W1.level == 1) {
                if (j1()) {
                    i = 2131749215;
                } else {
                    i = 2131752392;
                }
                return nd6.a0(null, null, i, new Object[0]);
            }
            if (j1()) {
                i5 = 2131749214;
            }
            return nd6.a0(null, null, i5, Integer.valueOf(this.W1.level), nd6.G(this.W1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.X1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.W1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (j1()) {
                    i3 = 2131749142;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.W1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return nd6.a0(null, null, i3, str, nd6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (j1()) {
                    i5 = 2131749214;
                }
                return nd6.a0(null, null, i5, Integer.valueOf(this.W1.level), nd6.G(this.W1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (j1()) {
                    i3 = 2131749142;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.W1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return nd6.a0(null, null, i3, str, nd6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (j1()) {
                i3 = 2131749142;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.W1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return nd6.a0(null, null, i3, str, nd6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (j1()) {
                i5 = 2131749214;
            }
            return nd6.a0(null, null, i5, Integer.valueOf(this.W1.level), nd6.G(this.W1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (j1()) {
                i3 = 2131749142;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.W1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return nd6.a0(null, null, i3, str, nd6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull O0;
        e eVar;
        e eVar2;
        if (i == op7.W2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.r1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof w92) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) bq1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) bq1.m(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) bq1.m(4, fragmentStack);
                }
                if (eVar instanceof ja2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    yn0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                yn0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof zv1) && booleanValue) {
                yn0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof wi1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof zv1) && !(eVar5 instanceof bl3)) {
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
                    yn0.f(eVar4, chat, true);
                }
            } else {
                seb sebVar = seb.H2;
                if (booleanValue) {
                    if (sebVar != null && sebVar.d) {
                        zv1 ha = zv1.ha(-chat.id);
                        LaunchActivity.Q().presentFragment(ha, false, false);
                        seb.w();
                        dismiss();
                        yn0.f(ha, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) bq1.m(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof zv1) {
                        yn0.f(eVar4, chat, true);
                    }
                } else if (sebVar != null && sebVar.d) {
                    zv1 ha2 = zv1.ha(-chat.id);
                    LaunchActivity.Q().presentFragment(ha2, false, false);
                    seb.w();
                    dismiss();
                    yn0.f(ha2, chat, false);
                } else {
                    dismiss();
                    yn0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == op7.V2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.X1 != null) {
                this.W1.boosts += intValue;
                if (this.c2 == 32 && (O0 = ye7.t1(this.a).O0(-this.V1)) != null) {
                    O0.boosts_applied += intValue;
                }
                l1();
                r1(tL_premium_boostsStatus, this.Z1);
                wh1 wh1Var = this.X1;
                if (this.W1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                wh1Var.m = z;
                wh1Var.l = true;
                wh1Var.a(tL_premium_myBoosts);
                if (n1()) {
                    v31 Q = new d41(this.c, this.J0).Q(2131624051, 30, nd6.G(intValue, "BoostingReassignedFromPlural", nd6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == op7.U2) {
            dismiss();
        }
    }

    public final String e1() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return nd6.a0("BoostsMaxLevelReached", null, 2131753119, new Object[0]);
        }
        int i3 = 2131753624;
        if (tL_premium_boostsStatus.level > 0 && !this.X1.d) {
            if (j1()) {
                i3 = 2131753586;
            }
            return nd6.M0(i3, null);
        }
        boolean z = this.Z1;
        int i4 = this.c2;
        if (z) {
            if (i4 == 32) {
                if (j1()) {
                    i3 = 2131753586;
                }
                return nd6.M0(i3, null);
            }
            TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-this.V1));
            if (this.X1.d) {
                return nd6.a0("YouBoostedChannel2", null, 2131742439, N0.title);
            }
            if (j1()) {
                i3 = 2131753586;
            }
            return nd6.M0(i3, null);
        } else if (i4 == 32) {
            if (j1()) {
                i3 = 2131753586;
            }
            return nd6.M0(i3, null);
        } else if (this.X1.d) {
            if (j1()) {
                i2 = 2131742438;
            } else {
                i2 = 2131742440;
            }
            return nd6.M0(i2, null);
        } else {
            if (j1()) {
                i = 2131753488;
            } else {
                i = 2131753489;
            }
            return nd6.M0(i, null);
        }
    }

    public final TLRPC.Chat f1() {
        return ye7.t1(this.a).N0(Long.valueOf(-this.V1));
    }

    public final boolean i1() {
        int i = this.c2;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean j1() {
        return !de2.V(ye7.t1(this.a).N0(Long.valueOf(-this.V1)));
    }

    public final boolean k1() {
        if (i1() && de2.N(f1())) {
            return true;
        }
        return false;
    }

    public final void l1() {
        int i;
        g66 g66Var = this.s2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        g66Var.b++;
        g66Var.a = owe.a((i2 - i) / i3, 0.0f, 1.0f);
        g66Var.a0 = true;
        g66Var.b0 = g66Var.n;
        g66Var.j(i2, true);
        g66Var.J.requestLayout();
        g66Var.requestLayout();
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
        op7 f6 = op7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        wh1 wh1Var = this.X1;
        wh1Var.getClass();
        wh1 wh1Var2 = new wh1();
        wh1Var2.a = wh1Var.a;
        wh1Var2.b = wh1Var.b;
        wh1Var2.c = wh1Var.c;
        wh1Var2.d = wh1Var.d;
        wh1Var2.e = wh1Var.e;
        wh1Var2.g = wh1Var.g;
        wh1Var2.h = wh1Var.h;
        wh1Var2.i = wh1Var.i;
        wh1Var2.j = wh1Var.j;
        wh1Var2.k = wh1Var.k;
        wh1Var2.m = wh1Var.m;
        f6.m(op7.q3, tL_premium_boostsStatus, wh1Var2, Long.valueOf(this.V1));
        c61 c61Var = this.N2;
        if (c61Var != null) {
            TLRPC.ChatFull O0 = ye7.t1(this.a).O0(-this.V1);
            int max = Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0);
            if (max == 0) {
                op7.f(this.a).m(op7.p3, new Object[0]);
                dismiss();
                return false;
            }
            c61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.Y1, transitionSet);
        h66 h66Var = this.Y1;
        mn0 mn0Var = h66Var.c;
        int indexOfChild = h66Var.indexOfChild(h66Var.b);
        j66 j66Var = h66Var.e;
        if (j66Var.Z1) {
            int indexOfChild2 = h66Var.indexOfChild(h66Var.d);
            h66Var.removeView(h66Var.d);
            h66Var.d.removeView(h66Var.a);
            h66Var.d.removeView(mn0Var);
            LinearLayout linearLayout = new LinearLayout(h66Var.getContext());
            h66Var.d = linearLayout;
            linearLayout.setOrientation(0);
            h66Var.d.setWeightSum(1.0f);
            h66Var.d.addView(h66Var.a, dve.p(-2, -2, 1.0f, 0));
            h66Var.d.addView(mn0Var, dve.t(-2, -2, 48, 0, 2, 0, 0));
            h66Var.addView(h66Var.d, indexOfChild2, dve.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = h66Var.indexOfChild(h66Var.a);
            h66Var.removeView(h66Var.a);
            TextView textView = new TextView(h66Var.getContext());
            h66Var.a = textView;
            textView.setTypeface(hm.o());
            h66Var.a.setTextSize(1, 20.0f);
            asb.X(h66Var.a, brb.G6, j66Var.J0);
            h66Var.a.setGravity(17);
            h66Var.addView(h66Var.a, indexOfChild3, dve.t(-2, -2, 1, 0, 22, 0, 0));
        }
        h66Var.removeView(h66Var.b);
        TextView textView2 = new TextView(h66Var.getContext());
        h66Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = h66Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), h66Var.b.getLineSpacingMultiplier() * 1.1f);
        h66Var.b.setGravity(1);
        asb.X(h66Var.b, brb.G6, j66Var.J0);
        h66Var.addView(h66Var.b, indexOfChild, dve.t(-2, -2, 1, 24, -2, 24, 17));
        this.Y1.a.setText(e1());
        TextView textView4 = this.Y1.b;
        gs gsVar = ye7.t1(this.a).m4;
        boolean j1 = j1();
        int i9 = this.c2;
        String str = null;
        if (i9 == 20) {
            if (j1) {
                i8 = 2131749140;
            } else {
                i8 = 2131752289;
            }
            str = nd6.a0(null, null, i8, Integer.valueOf(b1()));
        } else if (i9 == 24) {
            if (j1) {
                i7 = 2131749136;
            } else {
                i7 = 2131752286;
            }
            str = nd6.a0(null, null, i7, Integer.valueOf(b1()));
        } else if (i9 == 29) {
            str = nd6.a0(null, null, 2131749139, Integer.valueOf(gsVar.l2.f()));
        } else if (i9 == 30) {
            str = nd6.a0(null, null, 2131752283, Integer.valueOf(gsVar.b2.f()));
        } else if (i9 == 35) {
            str = nd6.a0(null, null, 2131752290, Integer.valueOf(gsVar.c2.f()));
        } else if (i9 == 25) {
            if (j1) {
                f5 = gsVar.k2.f();
                i6 = 2131749137;
            } else {
                f5 = gsVar.f2.f();
                i6 = 2131752287;
            }
            str = nd6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (j1) {
                f4 = gsVar.k2.f();
                i5 = 2131749132;
            } else {
                f4 = gsVar.f2.f();
                i5 = 2131752281;
            }
            str = nd6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (j1) {
                i4 = 2131749134;
            } else {
                i4 = 2131752284;
            }
            str = nd6.a0(null, null, i4, Integer.valueOf(gsVar.d2.f()));
        } else if (i9 == 28) {
            if (j1) {
                f3 = gsVar.m2.f();
                i3 = 2131749135;
            } else {
                f3 = gsVar.e2.f();
                i3 = 2131752285;
            }
            str = nd6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (j1) {
                f2 = gsVar.j2.f();
                i2 = 2131749133;
            } else {
                f2 = gsVar.n2.f();
                i2 = 2131752282;
            }
            str = nd6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (j1) {
                f = gsVar.g2.f();
                i = 2131749138;
            } else {
                f = gsVar.o2.f();
                i = 2131752288;
            }
            str = nd6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = d1(false);
        }
        textView4.setText(hm.S2(str));
        w1();
        xk4 xk4Var = this.K2;
        xk4Var.c(false);
        try {
            xk4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.Y1.c.a(this.X1.i, true);
        this.n1.A0(0);
        if (i9 == 32) {
            this.Y1.c.setVisibility(8);
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.W2);
        op7.f(this.a).b(this, op7.V2);
        op7.f(this.a).b(this, op7.U2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.W2);
        op7.f(this.a).n(this, op7.V2);
        op7.f(this.a).n(this, op7.U2);
    }

    public final void p1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String G = nd6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.q2;
            int i = this.a;
            if (z) {
                ieVar.U = hm.S2(nd6.a0("RevokeLinkAlertChannel", null, 2131745716, ye7.t1(i).N2 + "/" + de2.K(chat, false), chat.title));
            } else {
                ieVar.U = hm.S2(nd6.a0("RevokeLinkAlert", null, 2131745717, ye7.t1(i).N2 + "/" + de2.K(chat, false), chat.title));
            }
        } else if (this.q2) {
            ieVar.U = hm.S2(nd6.a0("RevokeLinksAlertChannel", null, 2131745713, new Object[0]));
        } else {
            ieVar.U = hm.S2(nd6.a0("RevokeLinksAlert", null, 2131745714, new Object[0]));
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131745719, null), new z44(this, arrayList, (byte) 17));
        ieVar.show();
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, this.J0);
        }
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 < 0 && this.H0 == this.O2 && (v0 = brb.v0(brb.h5, this.J0)) != this.H0) {
                this.H0 = v0;
                this.O2 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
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
            TLRPC.ChatFull O0 = ye7.t1(this.a).O0(this.J2.id);
            if (O0 == null) {
                dismiss();
                return;
            } else if (this.J2.username != null) {
                str = "@" + this.J2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = O0.exported_invite;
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
            long N1 = ye7.t1(this.a).N1(user.id);
            if (N1 <= 0) {
                N1 = fh3.j(ye7.t1(this.a).Q2(user.id));
            }
            if (N1 >= 0) {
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
            jk.Z(this.a, arrayList4, 1, new gl3(this, (byte) 21));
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
            haa b = haa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            jaa.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            hm.c3(new t56(this, (byte) 2));
        }
        dismiss();
    }

    public final void r1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.W1 = tL_premium_boostsStatus;
        this.Z1 = z;
        y1();
    }

    public final void s1(wh1 wh1Var) {
        this.X1 = wh1Var;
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
        if (TextUtils.isEmpty(str) && !de2.y(3, chat)) {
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
        if ((i2 == 11 || i2 == 34) && !ye7.t1(this.a).N3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.w2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    y56 y56Var = this.z2;
                    if (y56Var != null && y56Var.getParent() != null) {
                        ((ViewGroup) this.z2.getParent()).removeView(this.z2);
                    }
                    tb tbVar = this.G2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) this.G2.getParent()).removeView(this.G2);
                    }
                    u99 u99Var = this.n1;
                    if (u99Var != null) {
                        u99Var.setPadding(0, 0, 0, 0);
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
        ye7 t1 = ye7.t1(this.a);
        gs gsVar = t1.m4;
        pe7 pe7Var = t1.F3;
        if (pe7Var != null) {
            i2 = pe7Var.e(j1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        pe7 pe7Var2 = t1.G3;
        if (pe7Var2 != null) {
            i3 = pe7Var2.e(j1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (j1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, gsVar.h2.f()), gsVar.j2.f()), gsVar.g2.f()), gsVar.k2.f()), gsVar.m2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, gsVar.d2.f()), gsVar.e2.f()), gsVar.f2.f()), gsVar.n2.f()), gsVar.o2.f()), gsVar.b2.f()), gsVar.c2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean j1 = j1();
            ArrayList arrayList2 = new ArrayList();
            ye7 t12 = ye7.t1(this.a);
            gs gsVar2 = t12.m4;
            if (!j1 && i >= gsVar2.c2.f()) {
                arrayList2.add(d66.a(2131231824, 2131753621));
            }
            d66 b = d66.b(2131231821, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!j1) {
                d66 b2 = d66.b(2131231816, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            pe7 pe7Var3 = t12.F3;
            if (pe7Var3 != null) {
                i4 = pe7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            pe7 pe7Var4 = t12.G3;
            if (pe7Var4 != null) {
                i5 = pe7Var4.a(i, j1);
            } else {
                i5 = 0;
            }
            if (!j1 && i4 > 0) {
                arrayList2.add(d66.b(2131231802, 7, "BoostFeatureNameColor"));
            }
            if (!j1 && i4 > 0) {
                arrayList2.add(d66.b(2131231810, i4, "BoostFeatureReplyColor"));
            }
            if (!j1 && i >= gsVar2.d2.f()) {
                arrayList2.add(d66.a(2131231811, 2131753594));
            }
            if (i5 > 0) {
                if (j1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(d66.b(2131231803, i5, str2));
            }
            if (j1 && i >= gsVar2.l2.f()) {
                arrayList2.add(d66.a(2131231813, 2131753612));
            }
            if (j1 ? i >= gsVar2.m2.f() : i >= gsVar2.e2.f()) {
                if (j1) {
                    i7 = 2131753598;
                } else {
                    i7 = 2131753599;
                }
                arrayList2.add(d66.a(2131231804, i7));
            }
            if (j1 && i >= gsVar2.h2.f()) {
                arrayList2.add(d66.a(2131231827, 2131753589));
            }
            if (j1 ? i >= gsVar2.k2.f() : i >= gsVar2.f2.f()) {
                arrayList2.add(new d66(2131231820, 2131753608, -1, "1000+", null));
            }
            if (j1 ? i >= gsVar2.j2.f() : i >= gsVar2.n2.f()) {
                if (j1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(d66.b(2131231828, 8, str));
            }
            if (j1 ? i >= gsVar2.g2.f() : i >= gsVar2.o2.f()) {
                if (j1) {
                    i6 = 2131753613;
                } else {
                    i6 = 2131753614;
                }
                arrayList2.add(d66.a(2131231806, i6));
            }
            if (!j1 && i >= gsVar2.b2.f()) {
                arrayList2.add(d66.a(2131231812, 2131753590));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    d66 d66Var = (d66) arrayList.get(i8);
                    d66 d66Var2 = (d66) arrayList2.get(i8);
                    int i9 = d66Var.e;
                    if (d66Var2 != null && ((d66Var.f && i9 > 2) || (d66Var.a == d66Var2.a && d66Var.b == d66Var2.b && TextUtils.equals(d66Var.c, d66Var2.c) && TextUtils.equals(d66Var.d, d66Var2.d) && i9 == d66Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.p2;
            arrayList3.add(new c66(i, arrayList3.isEmpty()));
            this.p2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void w1() {
        int i;
        String str = null;
        if (this.e2) {
            this.z2.c(nd6.M0(2131748852, null), false, false);
            return;
        }
        int i2 = this.c2;
        if (i2 != 19 && i2 != 32 && !k1()) {
            HashSet hashSet = this.t2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = nd6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = nd6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.z2.c(str, true, true);
                    return;
                }
                y56 y56Var = this.z2;
                y56Var.r = false;
                y56Var.d(true);
                return;
            }
            y56 y56Var2 = this.z2;
            if (y56Var2.J == null) {
                kz2 kz2Var = new kz2(y56Var2.getContext(), null);
                y56Var2.J = kz2Var;
                kz2Var.setGravity(3);
                kz2 kz2Var2 = y56Var2.J;
                int i3 = brb.Fi;
                int i4 = brb.Ji;
                jz2 jz2Var = kz2Var2.a;
                jz2Var.v = i3;
                jz2Var.w = i4;
                jz2Var.b = 0.8f;
                y56Var2.setClipChildren(false);
                y56Var2.addView(y56Var2.J, dve.e(-1, 24, 16));
            }
            if (!this.T1) {
                this.z2.c(nd6.M0(2131751974, null), true, true);
            } else {
                int size = hashSet.size();
                y56 y56Var3 = this.z2;
                if (size > 0) {
                    y56Var3.c(nd6.M0(2131745315, null), true, true);
                } else {
                    y56Var3.c(nd6.M0(2131754550, null), true, true);
                }
            }
            this.z2.J.a.c(hashSet.size(), true);
            this.z2.invalidate();
            return;
        }
        wh1 wh1Var = this.X1;
        boolean z = wh1Var.a;
        if ((z || wh1Var.b) && !wh1Var.l && !wh1Var.d) {
            boolean z2 = wh1Var.m;
            y56 y56Var4 = this.z2;
            if (z2) {
                y56Var4.c(nd6.M0(2131747526, null), true, true);
                return;
            }
            y56Var4.r = false;
            y56Var4.d(true);
            return;
        }
        c61 c61Var = this.N2;
        if (z) {
            boolean k = oo0.k();
            y56 y56Var5 = this.z2;
            if (k) {
                y56Var5.c(nd6.M0(2131753552, null), true, true);
            } else {
                if (j1()) {
                    i = 2131753586;
                } else {
                    i = 2131753624;
                }
                y56Var5.c(nd6.M0(i, null), true, true);
            }
            this.B2.i(nd6.M0(2131753625, null), true, true);
            if (c61Var != null) {
                c61Var.i(nd6.M0(2131753586, null), true, true);
            }
        } else if (wh1Var.m) {
            this.B2.i(nd6.M0(2131747526, null), true, true);
            if (c61Var != null) {
                c61Var.i(nd6.M0(2131747526, null), true, true);
            }
            this.z2.c(nd6.M0(2131747526, null), true, true);
        } else if (oo0.k()) {
            if (c61Var != null) {
                c61Var.i(nd6.M0(2131753586, null), true, true);
            }
            this.B2.i(nd6.M0(2131753625, null), true, true);
            this.z2.c(nd6.M0(2131753552, null), true, true);
        } else {
            if (c61Var != null) {
                c61Var.i(nd6.M0(2131747526, null), true, true);
            }
            this.B2.i(nd6.M0(2131747526, null), true, true);
            this.z2.c(nd6.M0(2131747526, null), true, true);
        }
    }

    public final void x1() {
        String M0;
        if (this.e2) {
            this.z2.c(nd6.M0(2131748852, null), false, false);
            return;
        }
        int i = this.c2;
        if (i != 19 && i != 32 && !k1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!aec.h(this.a).p() && !ye7.t1(this.a).N3() && !this.I2) {
                    this.z2.f.setText(nd6.M0(2131748921, null));
                    i66 i66Var = this.H2;
                    if (i66Var != null) {
                        int i2 = i66Var.e;
                        int i3 = i2 + 1;
                        int i4 = i66Var.f;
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
                        y56 y56Var = this.z2;
                        y56Var.E.p = null;
                        y56Var.G.setVisibility(8);
                        return;
                    }
                    y56 y56Var2 = this.z2;
                    y56Var2.E.p = null;
                    y56Var2.G.setVisibility(8);
                    return;
                }
                this.z2.f.setText(nd6.M0(2131747526, null));
                y56 y56Var3 = this.z2;
                y56Var3.E.p = null;
                y56Var3.G.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new do2(2131232110, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131751695, null));
            this.z2.f.setText(spannableStringBuilder);
            return;
        }
        boolean k = oo0.k();
        y56 y56Var4 = this.z2;
        int i5 = 2131753624;
        if (k) {
            ym8 ym8Var = y56Var4.f;
            wh1 wh1Var = this.X1;
            if (wh1Var != null && wh1Var.d) {
                M0 = nd6.M0(2131753552, null);
            } else {
                if (j1()) {
                    i5 = 2131753586;
                }
                M0 = nd6.M0(i5, null);
            }
            ym8Var.setText(M0);
            wh1 wh1Var2 = this.X1;
            if (wh1Var2 != null && wh1Var2.m) {
                this.z2.f.setText(nd6.M0(2131747526, null));
                return;
            }
            return;
        }
        ym8 ym8Var2 = y56Var4.f;
        if (j1()) {
            i5 = 2131753586;
        }
        ym8Var2.setText(nd6.M0(i5, null));
    }

    public final void y1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j66.y1():void");
    }
}
