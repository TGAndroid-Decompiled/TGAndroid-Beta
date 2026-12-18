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
public class ig6 extends k01 implements r18 {
    public static final int Q2 = 0;
    public f71 A2;
    public Runnable B2;
    public boolean C2;
    public fm9 D2;
    public final e E2;
    public wb F2;
    public hg6 G2;
    public boolean H2;
    public TLRPC.Chat I2;
    public final jr4 J2;
    public Runnable K2;
    public int L2;
    public final f71 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public TL_stories.TL_premium_boostsStatus V1;
    public cj1 W1;
    public gg6 X1;
    public boolean Y1;
    public boolean Z1;
    public bf2 a2;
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
    public fg6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public wf6 y2;
    public final TextView z2;

    public ig6(int i, int i2, f6c f6cVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), f6cVar);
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
        E(j6c.u0(j6c.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        R0();
        s1();
        if (i == 2) {
            this.C2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new rf6(this, (byte) 0));
        } else if (i == 5) {
            this.C2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new rf6(this, (byte) 2));
        }
        r1();
        if (i == 32 || c1()) {
            jr4 jr4Var = new jr4(getContext());
            this.J2 = jr4Var;
            this.c.addView(jr4Var, zdf.c(-1.0f, -1));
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
            textView.setTypeface(cm.o());
            textView.setText(this.y2.getTextView().getText());
            m7c.X(textView, j6c.Bi, f6cVar);
            textView.setOnClickListener(new qf6(this, (byte) 0));
            int M = cm.M(8.0f);
            int i3 = j6c.xi;
            int u0 = j6c.u0(i3, f6cVar);
            int i4 = j6c.X5;
            int o = lq2.o(j6c.u0(i4, f6cVar), 120);
            w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
            i7c M2 = m7c.M(i3);
            i7c g = m7c.g(i4, 120);
            textView.setBackground(g0);
            m7c.j(textView, g0, M2, g, f6cVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            f71 f71Var = new f71(f6cVar, context, true);
            this.M2 = f71Var;
            f71Var.k();
            f71Var.i(on6.M0(2131753612, null), false, true);
            f71Var.setOnClickListener(new qf6(this, (byte) 1));
            this.b.addView(f71Var, zdf.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new sf6(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new sf6(this, (byte) 4));
    }

    public static hg6 a1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.d = null;
        obj.e = null;
        obj.f = null;
        obj.b = 0;
        obj.c = 0;
        if (i == 0) {
            obj.b = ep7.s1(i2).q4.n1.f();
            obj.c = ep7.s1(i2).q4.o1.f();
            obj.a = 2131232215;
            obj.d = on6.a0("LimitReachedPinDialogs", null, 2131748636, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedPinDialogsPremium", null, 2131748634, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedPinDialogsLocked", null, 2131748635, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 33) {
            obj.b = ep7.s1(i2).q4.r2.f();
            obj.c = ep7.s1(i2).q4.s2.f();
            obj.a = 2131232215;
            obj.d = on6.a0(null, null, 2131748633, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0(null, null, 2131748631, Integer.valueOf(obj.c));
            obj.f = on6.a0(null, null, 2131748632, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 2) {
            obj.b = ep7.s1(i2).q4.r3.f();
            obj.c = ep7.s1(i2).q4.p1.f();
            obj.a = 2131232214;
            obj.d = on6.a0("LimitReachedPublicLinks", null, 2131748629, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedPublicLinksPremium", null, 2131748627, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedPublicLinksLocked", null, 2131748628, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 12) {
            obj.b = ep7.s1(i2).q4.E1.f();
            obj.c = ep7.s1(i2).q4.D3.f();
            obj.a = 2131232214;
            obj.d = on6.a0("LimitReachedFolderLinks", null, 2131748642, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedFolderLinksPremium", null, 2131748640, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedFolderLinksLocked", null, 2131748641, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 13) {
            obj.b = ep7.s1(i2).q4.N1.f();
            obj.c = ep7.s1(i2).q4.E3.f();
            obj.a = 2131232212;
            obj.d = on6.a0("LimitReachedSharedFolders", null, 2131748625, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedSharedFoldersPremium", null, 2131748623, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedSharedFoldersLocked", null, 2131748624, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 3) {
            obj.b = ep7.s1(i2).q4.j1.f();
            obj.c = ep7.s1(i2).q4.k1.f();
            obj.a = 2131232212;
            obj.d = on6.a0("LimitReachedFolders", null, 2131748639, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedFoldersPremium", null, 2131748637, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedFoldersLocked", null, 2131748638, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 4) {
            obj.b = ep7.s1(i2).q4.l1.f();
            obj.c = ep7.s1(i2).q4.m1.f();
            obj.a = 2131232211;
            obj.d = on6.a0("LimitReachedChatInFolders", null, 2131748657, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedChatInFoldersPremium", null, 2131748655, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedChatInFoldersLocked", null, 2131748656, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 5) {
            obj.b = ep7.s1(i2).q4.v3.f();
            obj.c = ep7.s1(i2).q4.w3.f();
            obj.a = 2131232213;
            obj.d = on6.a0("LimitReachedCommunities", null, 2131748654, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedCommunitiesPremium", null, 2131748652, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedCommunitiesLocked", null, 2131748653, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 6) {
            obj.b = 100;
            obj.c = 200;
            obj.a = 2131232212;
            obj.d = on6.a0("LimitReachedFileSize", null, 2131748645, "2 GB", "4 GB");
            obj.e = on6.a0("LimitReachedFileSizePremium", null, 2131748643, "4 GB");
            obj.f = on6.a0("LimitReachedFileSizeLocked", null, 2131748644, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.b = 3;
            obj.c = 4;
            obj.a = 2131232210;
            obj.d = on6.a0("LimitReachedAccounts", null, 2131748659, 3, Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedAccountsPremium", null, 2131748658, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedAccountsPremium", null, 2131748658, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 11) {
            obj.b = 0;
            obj.c = 0;
            obj.a = 2131232214;
            obj.d = on6.a0("LimitReachedAccounts", null, 2131748659, 0, Integer.valueOf(obj.c));
            obj.e = "";
            obj.f = "";
            return obj;
        } else if (i == 14) {
            obj.b = ep7.s1(i2).q4.F1.f();
            obj.c = ep7.s1(i2).q4.G1.f();
            obj.a = 2131232216;
            obj.d = on6.H(',', "LimitReachedStoriesCount2First", obj.b) + "\n" + on6.H(',', "LimitReachedStoriesCount2Second", obj.c);
            obj.e = on6.H(',', "LimitReachedStoriesCount2Premium", obj.c);
            obj.f = on6.H(',', "LimitReachedStoriesCount2Premium", obj.b);
            return obj;
        } else if (i == 15) {
            obj.b = ep7.s1(i2).q4.J1.f();
            obj.c = ep7.s1(i2).q4.K1.f();
            obj.a = 2131232216;
            obj.d = on6.a0("LimitReachedStoriesWeekly", null, 2131748611, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748610, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748610, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 16) {
            obj.b = ep7.s1(i2).q4.L1.f();
            obj.c = ep7.s1(i2).q4.M1.f();
            obj.a = 2131232216;
            obj.d = on6.a0("LimitReachedStoriesMonthly", null, 2131748613, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748612, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748612, Integer.valueOf(obj.b));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.b = ep7.s1(i2).q4.L1.f();
            obj.c = ep7.s1(i2).q4.M1.f();
            obj.a = 2131231132;
            obj.d = on6.a0("LimitReachedStoriesMonthly", null, 2131748613, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = on6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748612, Integer.valueOf(obj.c));
            obj.f = on6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748612, Integer.valueOf(obj.b));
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, cj1 cj1Var, long j, boolean z) {
        if (tL_premium_boostsStatus != null && cj1Var != null && eVar.getContext() != null) {
            ig6 ig6Var = new ig6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            ig6Var.m1(cj1Var);
            ig6Var.l1(tL_premium_boostsStatus, true);
            ig6Var.n1(j);
            if (z) {
                eVar.showDialog(ig6Var);
            } else {
                ig6Var.show();
            }
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        return new ag6(this);
    }

    @Override
    public final CharSequence E0() {
        int i = this.b2;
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
                            return on6.M0(2131743396, null);
                        case 19:
                        case 30:
                            if (!d1()) {
                                i2 = 2131753650;
                            }
                            return on6.M0(i2, null);
                        case 31:
                            return on6.M0(2131753587, null);
                        case 32:
                            return on6.M0(2131753612, null);
                        default:
                            return on6.M0(2131748660, null);
                    }
                }
                return on6.M0(2131743396, null);
            }
            return on6.M0(2131752597, null);
        }
        return on6.M0(2131752367, null);
    }

    @Override
    public final void K0(l4b l4bVar) {
        int i;
        Context context = l4bVar.getContext();
        f71 f71Var = new f71(this.K0, context, true);
        this.A2 = f71Var;
        f71Var.setFlickeringLoading(true);
        this.A2.i(on6.M0(2131753651, null), false, true);
        this.A2.setOnClickListener(new qf6(this, (byte) 2));
        wf6 wf6Var = new wf6(this, context, this.K0);
        this.y2 = wf6Var;
        nkf.b(wf6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            wb wbVar = new wb((byte) 20, context, this);
            this.F2 = wbVar;
            m7c.h(j6c.b5, this.K0, wbVar);
            l4bVar.addView(this.F2, zdf.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        wf6 wf6Var2 = this.y2;
        float f = (this.v0 / cm.p) + 16.0f;
        l4bVar.addView(wf6Var2, zdf.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = cm.M(72.0f);
        bn9 bn9Var = this.m1;
        bn9Var.setPadding(0, 0, 0, M);
        bn9Var.setClipToPadding(false);
        bn9Var.setClipChildren(false);
        bn9Var.setOnItemClickListener(new qo4(this, (byte) 10));
        bn9Var.setOnItemLongClickListener(new tf6(this, (byte) 2));
        this.y2.y.setOnClickListener(new k36(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new qf6(this, (byte) 3));
        this.D2 = new fm9(bn9Var, true);
    }

    public final void T0(final jm6 jm6Var, boolean z) {
        if (jm6Var.a() && !z) {
            return;
        }
        jm6Var.setLoading(true);
        ep7.s1(this.a).G0();
        long j = this.U1;
        int i = this.W1.g;
        np0.a(-j, Arrays.asList(Integer.valueOf(i)), new yvc(this) {
            public final ig6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                jm6 jm6Var2 = jm6Var;
                ig6 ig6Var = this.b;
                switch (b) {
                    case 0:
                        ep7.s1(ig6Var.a).G0().a(ig6Var.U1, new sd(ig6Var, jm6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                cm.g3(new xb6(ig6Var, jm6Var2, (byte) 10), intValue * 1000);
                                return;
                            }
                            xo0.g(intValue);
                        }
                        jm6Var2.setLoading(false);
                        return;
                }
            }
        }, new yvc(this) {
            public final ig6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                jm6 jm6Var2 = jm6Var;
                ig6 ig6Var = this.b;
                switch (b) {
                    case 0:
                        ep7.s1(ig6Var.a).G0().a(ig6Var.U1, new sd(ig6Var, jm6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                cm.g3(new xb6(ig6Var, jm6Var2, (byte) 10), intValue * 1000);
                                return;
                            }
                            xo0.g(intValue);
                        }
                        jm6Var2.setLoading(false);
                        return;
                }
            }
        });
    }

    public final void U0() {
        if (this.A2.isAttachedToWindow()) {
            T0(this.A2, false);
            return;
        }
        f71 f71Var = this.M2;
        if (f71Var != null && f71Var.isAttachedToWindow()) {
            T0(f71Var, false);
        } else {
            T0(this.y2, false);
        }
    }

    public int V0() {
        return 0;
    }

    public final String W0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        ep7 s1 = ep7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(dg2.K(M0, false))) {
            return "https://t.me/boost/" + dg2.K(M0, false);
        }
        return ny6.l(j2, "https://t.me/boost/?c=");
    }

    public final String X0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.b2 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = ep7.s1(this.a).N0(-this.U1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (Z0 == null) {
                str2 = "";
            } else {
                str2 = Z0.title;
            }
            return on6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-this.U1));
        if (M0 == null) {
            if (d1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = on6.M0(i2, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752318;
        if (e1() && this.V1.next_level_boosts != 0 && z) {
            if (d1()) {
                i3 = 2131749105;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.V1;
            int i4 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return on6.a0(null, null, i3, str, on6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752417;
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                if (d1()) {
                    i = 2131749178;
                } else {
                    i = 2131752418;
                }
                return on6.a0(null, null, i, new Object[0]);
            }
            if (d1()) {
                i5 = 2131749177;
            }
            return on6.a0(null, null, i5, Integer.valueOf(this.V1.level), on6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.V1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                if (d1()) {
                    i3 = 2131749105;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.V1;
                int i6 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return on6.a0(null, null, i3, str, on6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                if (d1()) {
                    i5 = 2131749177;
                }
                return on6.a0(null, null, i5, Integer.valueOf(this.V1.level), on6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (d1()) {
                    i3 = 2131749105;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.V1;
                int i7 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
                return on6.a0(null, null, i3, str, on6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (tL_premium_boostsStatus3.level == 0) {
            if (d1()) {
                i3 = 2131749105;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.V1;
            int i8 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return on6.a0(null, null, i3, str, on6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            if (d1()) {
                i5 = 2131749177;
            }
            return on6.a0(null, null, i5, Integer.valueOf(this.V1.level), on6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (d1()) {
                i3 = 2131749105;
            }
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.V1;
            int i9 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
            return on6.a0(null, null, i3, str, on6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Y0() {
        int i;
        int i2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return on6.a0("BoostsMaxLevelReached", null, 2131753145, new Object[0]);
        }
        int i3 = 2131753650;
        if (tL_premium_boostsStatus.level > 0 && !this.W1.d) {
            if (d1()) {
                i3 = 2131753612;
            }
            return on6.M0(i3, null);
        }
        boolean z = this.Y1;
        int i4 = this.b2;
        if (z) {
            if (i4 == 32) {
                if (d1()) {
                    i3 = 2131753612;
                }
                return on6.M0(i3, null);
            }
            TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-this.U1));
            if (this.W1.d) {
                return on6.a0("YouBoostedChannel2", null, 2131742259, M0.title);
            }
            if (d1()) {
                i3 = 2131753612;
            }
            return on6.M0(i3, null);
        } else if (i4 == 32) {
            if (d1()) {
                i3 = 2131753612;
            }
            return on6.M0(i3, null);
        } else if (this.W1.d) {
            if (d1()) {
                i2 = 2131742258;
            } else {
                i2 = 2131742260;
            }
            return on6.M0(i2, null);
        } else {
            if (d1()) {
                i = 2131753514;
            } else {
                i = 2131753515;
            }
            return on6.M0(i, null);
        }
    }

    public final TLRPC.Chat Z0() {
        return ep7.s1(this.a).M0(Long.valueOf(-this.U1));
    }

    public final boolean c1() {
        int i = this.b2;
        if (i != 19 && i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 27 && i != 28 && i != 23 && i != 30 && i != 35) {
            return false;
        }
        return true;
    }

    public final boolean d1() {
        return !dg2.V(ep7.s1(this.a).M0(Long.valueOf(-this.U1)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        TLRPC.ChatFull N0;
        e eVar;
        e eVar2;
        if (i == v18.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.q1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof ub2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) fr1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) fr1.n(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) fr1.n(4, fragmentStack);
                }
                if (eVar instanceof ic2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).b0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).b0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    xo0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                xo0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof zw1) && booleanValue) {
                xo0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof ck1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof zw1) && !(eVar5 instanceof bp3)) {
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
                    xo0.f(eVar4, chat, true);
                }
            } else {
                qtb qtbVar = qtb.K2;
                if (booleanValue) {
                    if (qtbVar != null && qtbVar.d) {
                        zw1 ka = zw1.ka(-chat.id);
                        LaunchActivity.Q().presentFragment(ka, false, false);
                        qtb.w();
                        dismiss();
                        xo0.f(ka, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) fr1.n(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof zw1) {
                        xo0.f(eVar4, chat, true);
                    }
                } else if (qtbVar != null && qtbVar.d) {
                    zw1 ka2 = zw1.ka(-chat.id);
                    LaunchActivity.Q().presentFragment(ka2, false, false);
                    qtb.w();
                    dismiss();
                    xo0.f(ka2, chat, false);
                } else {
                    dismiss();
                    xo0.f(LaunchActivity.Q(), chat, false);
                }
            }
        } else if (i == v18.X2) {
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus != null && this.W1 != null) {
                this.V1.boosts += intValue;
                if (this.b2 == 32 && (N0 = ep7.s1(this.a).N0(-this.U1)) != null) {
                    N0.boosts_applied += intValue;
                }
                f1();
                l1(tL_premium_boostsStatus, this.Y1);
                cj1 cj1Var = this.W1;
                if (this.V1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                cj1Var.m = z;
                cj1Var.l = true;
                cj1Var.a(tL_premium_myBoosts);
                if (h1()) {
                    w41 Q = new d51(this.c, this.K0).Q(2131624066, 30, on6.G(intValue, "BoostingReassignedFromPlural", on6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == v18.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        if (c1() && dg2.N(Z0())) {
            return true;
        }
        return false;
    }

    public final void f1() {
        int i;
        fg6 fg6Var = this.r2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        int i2 = tL_premium_boostsStatus.boosts;
        int i3 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        fg6Var.b++;
        fg6Var.a = dff.a((i2 - i) / i3, 0.0f, 1.0f);
        fg6Var.d0 = true;
        fg6Var.e0 = fg6Var.n;
        fg6Var.j(i2, true);
        fg6Var.M.requestLayout();
        fg6Var.requestLayout();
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
        v18 f6 = v18.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        cj1 cj1Var = this.W1;
        cj1Var.getClass();
        cj1 cj1Var2 = new cj1();
        cj1Var2.a = cj1Var.a;
        cj1Var2.b = cj1Var.b;
        cj1Var2.c = cj1Var.c;
        cj1Var2.d = cj1Var.d;
        cj1Var2.e = cj1Var.e;
        cj1Var2.g = cj1Var.g;
        cj1Var2.h = cj1Var.h;
        cj1Var2.i = cj1Var.i;
        cj1Var2.j = cj1Var.j;
        cj1Var2.k = cj1Var.k;
        cj1Var2.m = cj1Var.m;
        f6.m(v18.s3, tL_premium_boostsStatus, cj1Var2, Long.valueOf(this.U1));
        f71 f71Var = this.M2;
        if (f71Var != null) {
            TLRPC.ChatFull N0 = ep7.s1(this.a).N0(-this.U1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                v18.f(this.a).m(v18.r3, new Object[0]);
                dismiss();
                return false;
            }
            f71Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        gg6 gg6Var = this.X1;
        mo0 mo0Var = gg6Var.c;
        int indexOfChild = gg6Var.indexOfChild(gg6Var.b);
        ig6 ig6Var = gg6Var.e;
        if (ig6Var.Y1) {
            int indexOfChild2 = gg6Var.indexOfChild(gg6Var.d);
            gg6Var.removeView(gg6Var.d);
            gg6Var.d.removeView(gg6Var.a);
            gg6Var.d.removeView(mo0Var);
            LinearLayout linearLayout = new LinearLayout(gg6Var.getContext());
            gg6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            gg6Var.d.setWeightSum(1.0f);
            gg6Var.d.addView(gg6Var.a, zdf.p(-2, -2, 1.0f, 0));
            gg6Var.d.addView(mo0Var, zdf.t(-2, -2, 48, 0, 2, 0, 0));
            gg6Var.addView(gg6Var.d, indexOfChild2, zdf.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = gg6Var.indexOfChild(gg6Var.a);
            gg6Var.removeView(gg6Var.a);
            TextView textView = new TextView(gg6Var.getContext());
            gg6Var.a = textView;
            textView.setTypeface(cm.o());
            gg6Var.a.setTextSize(1, 20.0f);
            m7c.X(gg6Var.a, j6c.A6, ig6Var.K0);
            gg6Var.a.setGravity(17);
            gg6Var.addView(gg6Var.a, indexOfChild3, zdf.t(-2, -2, 1, 0, 22, 0, 0));
        }
        gg6Var.removeView(gg6Var.b);
        TextView textView2 = new TextView(gg6Var.getContext());
        gg6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = gg6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), gg6Var.b.getLineSpacingMultiplier() * 1.1f);
        gg6Var.b.setGravity(1);
        m7c.X(gg6Var.b, j6c.A6, ig6Var.K0);
        gg6Var.addView(gg6Var.b, indexOfChild, zdf.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Y0());
        TextView textView4 = this.X1.b;
        hs hsVar = ep7.s1(this.a).q4;
        boolean d1 = d1();
        int i9 = this.b2;
        String str = null;
        if (i9 == 20) {
            if (d1) {
                i8 = 2131749103;
            } else {
                i8 = 2131752315;
            }
            str = on6.a0(null, null, i8, Integer.valueOf(V0()));
        } else if (i9 == 24) {
            if (d1) {
                i7 = 2131749099;
            } else {
                i7 = 2131752312;
            }
            str = on6.a0(null, null, i7, Integer.valueOf(V0()));
        } else if (i9 == 29) {
            str = on6.a0(null, null, 2131749102, Integer.valueOf(hsVar.n2.f()));
        } else if (i9 == 30) {
            str = on6.a0(null, null, 2131752309, Integer.valueOf(hsVar.d2.f()));
        } else if (i9 == 35) {
            str = on6.a0(null, null, 2131752316, Integer.valueOf(hsVar.e2.f()));
        } else if (i9 == 25) {
            if (d1) {
                f5 = hsVar.m2.f();
                i6 = 2131749100;
            } else {
                f5 = hsVar.h2.f();
                i6 = 2131752313;
            }
            str = on6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (d1) {
                f4 = hsVar.m2.f();
                i5 = 2131749095;
            } else {
                f4 = hsVar.h2.f();
                i5 = 2131752307;
            }
            str = on6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (d1) {
                i4 = 2131749097;
            } else {
                i4 = 2131752310;
            }
            str = on6.a0(null, null, i4, Integer.valueOf(hsVar.f2.f()));
        } else if (i9 == 28) {
            if (d1) {
                f3 = hsVar.o2.f();
                i3 = 2131749098;
            } else {
                f3 = hsVar.g2.f();
                i3 = 2131752311;
            }
            str = on6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (d1) {
                f2 = hsVar.l2.f();
                i2 = 2131749096;
            } else {
                f2 = hsVar.p2.f();
                i2 = 2131752308;
            }
            str = on6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (d1) {
                f = hsVar.i2.f();
                i = 2131749101;
            } else {
                f = hsVar.q2.f();
                i = 2131752314;
            }
            str = on6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(cm.V2(str));
        q1();
        jr4 jr4Var = this.J2;
        jr4Var.c(false);
        try {
            jr4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.X1.c.a(this.W1.i, true);
        this.m1.E0(0);
        if (i9 == 32) {
            this.X1.c.setVisibility(8);
        }
        return true;
    }

    public final void j1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String G = on6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                eeVar.X = cm.V2(on6.a0("RevokeLinkAlertChannel", null, 2131745624, ep7.s1(i).S2 + "/" + dg2.K(chat, false), chat.title));
            } else {
                eeVar.X = cm.V2(on6.a0("RevokeLinkAlert", null, 2131745625, ep7.s1(i).S2 + "/" + dg2.K(chat, false), chat.title));
            }
        } else if (this.p2) {
            eeVar.X = cm.V2(on6.a0("RevokeLinksAlertChannel", null, 2131745621, new Object[0]));
        } else {
            eeVar.X = cm.V2(on6.a0("RevokeLinksAlert", null, 2131745622, new Object[0]));
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131745627, null), new p34(this, arrayList, (byte) 20));
        eeVar.show();
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, this.K0);
        }
    }

    @Override
    public final void k0() {
        int u0;
        super.k0();
        try {
            if (this.H0 < 0 && this.I0 == this.N2 && (u0 = j6c.u0(j6c.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.N2 = u0;
                s0(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        long longValue;
        ArrayList arrayList;
        HashMap hashMap2 = hashMap;
        if (!TextUtils.isEmpty(this.P2)) {
            str = this.P2;
        } else {
            TLRPC.ChatFull N0 = ep7.s1(this.a).N0(this.I2.id);
            if (N0 == null) {
                dismiss();
                return;
            } else if (this.I2.username != null) {
                str = "@" + this.I2.username;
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
        HashSet hashSet = this.s2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long M1 = ep7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = gl3.j(ep7.s1(this.a).P2(user.id));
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
            ek.Z(this.a, arrayList4, 1, new gp3(this, (byte) 22));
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
            loa b = loa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            noa.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            cm.f3(new sf6(this, (byte) 2));
        }
        dismiss();
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.V1 = tL_premium_boostsStatus;
        this.Y1 = z;
        s1();
    }

    public final void m1(cj1 cj1Var) {
        this.W1 = cj1Var;
        q1();
        r1();
    }

    public final void n1(long j) {
        this.U1 = j;
        s1();
    }

    public final void o1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.I2 = chat;
        this.P2 = str;
        if (TextUtils.isEmpty(str) && !dg2.y(3, chat)) {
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
        s1();
        q1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !ep7.s1(this.a).N3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.v2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    wf6 wf6Var = this.y2;
                    if (wf6Var != null && wf6Var.getParent() != null) {
                        ((ViewGroup) this.y2.getParent()).removeView(this.y2);
                    }
                    wb wbVar = this.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) this.F2.getParent()).removeView(this.F2);
                    }
                    bn9 bn9Var = this.m1;
                    if (bn9Var != null) {
                        bn9Var.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.Y2);
        v18.f(this.a).b(this, v18.X2);
        v18.f(this.a).b(this, v18.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.Y2);
        v18.f(this.a).n(this, v18.X2);
        v18.f(this.a).n(this, v18.W2);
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
        ep7 s1 = ep7.s1(this.a);
        hs hsVar = s1.q4;
        vo7 vo7Var = s1.K3;
        if (vo7Var != null) {
            i2 = vo7Var.e(d1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        vo7 vo7Var2 = s1.L3;
        if (vo7Var2 != null) {
            i3 = vo7Var2.e(d1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (d1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, hsVar.j2.f()), hsVar.l2.f()), hsVar.i2.f()), hsVar.m2.f()), hsVar.o2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, hsVar.f2.f()), hsVar.g2.f()), hsVar.h2.f()), hsVar.p2.f()), hsVar.q2.f()), hsVar.d2.f()), hsVar.e2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            ep7 s12 = ep7.s1(this.a);
            hs hsVar2 = s12.q4;
            if (!d1 && i >= hsVar2.e2.f()) {
                arrayList2.add(cg6.a(2131231831, 2131753647));
            }
            cg6 b = cg6.b(2131231828, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                cg6 b2 = cg6.b(2131231823, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            vo7 vo7Var3 = s12.K3;
            if (vo7Var3 != null) {
                i4 = vo7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            vo7 vo7Var4 = s12.L3;
            if (vo7Var4 != null) {
                i5 = vo7Var4.a(i, d1);
            } else {
                i5 = 0;
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(cg6.b(2131231809, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && i4 > 0) {
                arrayList2.add(cg6.b(2131231817, i4, "BoostFeatureReplyColor"));
            }
            if (!d1 && i >= hsVar2.f2.f()) {
                arrayList2.add(cg6.a(2131231818, 2131753620));
            }
            if (i5 > 0) {
                if (d1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(cg6.b(2131231810, i5, str2));
            }
            if (d1 && i >= hsVar2.n2.f()) {
                arrayList2.add(cg6.a(2131231820, 2131753638));
            }
            if (d1 ? i >= hsVar2.o2.f() : i >= hsVar2.g2.f()) {
                if (d1) {
                    i7 = 2131753624;
                } else {
                    i7 = 2131753625;
                }
                arrayList2.add(cg6.a(2131231811, i7));
            }
            if (d1 && i >= hsVar2.j2.f()) {
                arrayList2.add(cg6.a(2131231834, 2131753615));
            }
            if (d1 ? i >= hsVar2.m2.f() : i >= hsVar2.h2.f()) {
                arrayList2.add(new cg6(2131231827, 2131753634, -1, "1000+", null));
            }
            if (d1 ? i >= hsVar2.l2.f() : i >= hsVar2.p2.f()) {
                if (d1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(cg6.b(2131231835, 8, str));
            }
            if (d1 ? i >= hsVar2.i2.f() : i >= hsVar2.q2.f()) {
                if (d1) {
                    i6 = 2131753639;
                } else {
                    i6 = 2131753640;
                }
                arrayList2.add(cg6.a(2131231813, i6));
            }
            if (!d1 && i >= hsVar2.d2.f()) {
                arrayList2.add(cg6.a(2131231819, 2131753616));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    cg6 cg6Var = (cg6) arrayList.get(i8);
                    cg6 cg6Var2 = (cg6) arrayList2.get(i8);
                    int i9 = cg6Var.e;
                    if (cg6Var2 != null && ((cg6Var.f && i9 > 2) || (cg6Var.a == cg6Var2.a && cg6Var.b == cg6Var2.b && TextUtils.equals(cg6Var.c, cg6Var2.c) && TextUtils.equals(cg6Var.d, cg6Var2.d) && i9 == cg6Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new bg6(i, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void q1() {
        int i;
        String str = null;
        if (this.d2) {
            this.y2.c(on6.M0(2131748815, null), false, false);
            return;
        }
        int i2 = this.b2;
        if (i2 != 19 && i2 != 32 && !e1()) {
            HashSet hashSet = this.s2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = on6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = on6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
                wf6 wf6Var = this.y2;
                wf6Var.w = false;
                wf6Var.d(true);
                return;
            }
            wf6 wf6Var2 = this.y2;
            if (wf6Var2.O == null) {
                a23 a23Var = new a23(wf6Var2.getContext(), null);
                wf6Var2.O = a23Var;
                a23Var.setGravity(3);
                a23 a23Var2 = wf6Var2.O;
                int i3 = j6c.xi;
                int i4 = j6c.Bi;
                z13 z13Var = a23Var2.a;
                z13Var.u = i3;
                z13Var.v = i4;
                z13Var.b = 0.8f;
                wf6Var2.setClipChildren(false);
                wf6Var2.addView(wf6Var2.O, zdf.e(-1, 24, 16));
            }
            if (!this.S1) {
                this.y2.c(on6.M0(2131752000, null), true, true);
            } else {
                int size = hashSet.size();
                wf6 wf6Var3 = this.y2;
                if (size > 0) {
                    wf6Var3.c(on6.M0(2131745217, null), true, true);
                } else {
                    wf6Var3.c(on6.M0(2131754550, null), true, true);
                }
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        cj1 cj1Var = this.W1;
        boolean z = cj1Var.a;
        if ((z || cj1Var.b) && !cj1Var.l && !cj1Var.d) {
            boolean z2 = cj1Var.m;
            wf6 wf6Var4 = this.y2;
            if (z2) {
                wf6Var4.c(on6.M0(2131747437, null), true, true);
                return;
            }
            wf6Var4.w = false;
            wf6Var4.d(true);
            return;
        }
        f71 f71Var = this.M2;
        if (z) {
            boolean k = np0.k();
            wf6 wf6Var5 = this.y2;
            if (k) {
                wf6Var5.c(on6.M0(2131753578, null), true, true);
            } else {
                if (d1()) {
                    i = 2131753612;
                } else {
                    i = 2131753650;
                }
                wf6Var5.c(on6.M0(i, null), true, true);
            }
            this.A2.i(on6.M0(2131753651, null), true, true);
            if (f71Var != null) {
                f71Var.i(on6.M0(2131753612, null), true, true);
            }
        } else if (cj1Var.m) {
            this.A2.i(on6.M0(2131747437, null), true, true);
            if (f71Var != null) {
                f71Var.i(on6.M0(2131747437, null), true, true);
            }
            this.y2.c(on6.M0(2131747437, null), true, true);
        } else if (np0.k()) {
            if (f71Var != null) {
                f71Var.i(on6.M0(2131753612, null), true, true);
            }
            this.A2.i(on6.M0(2131753651, null), true, true);
            this.y2.c(on6.M0(2131753578, null), true, true);
        } else {
            if (f71Var != null) {
                f71Var.i(on6.M0(2131747437, null), true, true);
            }
            this.A2.i(on6.M0(2131747437, null), true, true);
            this.y2.c(on6.M0(2131747437, null), true, true);
        }
    }

    public final void r1() {
        String M0;
        if (this.d2) {
            this.y2.c(on6.M0(2131748815, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !e1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!ztc.h(this.a).p() && !ep7.s1(this.a).N3() && !this.H2) {
                    this.y2.n.setText(on6.M0(2131748884, null));
                    hg6 hg6Var = this.G2;
                    if (hg6Var != null) {
                        int i2 = hg6Var.b;
                        int i3 = i2 + 1;
                        int i4 = hg6Var.c;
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
                        wf6 wf6Var = this.y2;
                        wf6Var.J.p = null;
                        wf6Var.L.setVisibility(8);
                        return;
                    }
                    wf6 wf6Var2 = this.y2;
                    wf6Var2.J.p = null;
                    wf6Var2.L.setVisibility(8);
                    return;
                }
                this.y2.n.setText(on6.M0(2131747437, null));
                wf6 wf6Var3 = this.y2;
                wf6Var3.J.p = null;
                wf6Var3.L.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new mq2(2131232118, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) on6.M0(2131751721, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        boolean k = np0.k();
        wf6 wf6Var4 = this.y2;
        int i5 = 2131753650;
        if (k) {
            b09 b09Var = wf6Var4.n;
            cj1 cj1Var = this.W1;
            if (cj1Var != null && cj1Var.d) {
                M0 = on6.M0(2131753578, null);
            } else {
                if (d1()) {
                    i5 = 2131753612;
                }
                M0 = on6.M0(i5, null);
            }
            b09Var.setText(M0);
            cj1 cj1Var2 = this.W1;
            if (cj1Var2 != null && cj1Var2.m) {
                this.y2.n.setText(on6.M0(2131747437, null));
                return;
            }
            return;
        }
        b09 b09Var2 = wf6Var4.n;
        if (d1()) {
            i5 = 2131753612;
        }
        b09Var2.setText(on6.M0(i5, null));
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig6.s1():void");
    }
}
