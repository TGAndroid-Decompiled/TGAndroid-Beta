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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class gb6 extends d01 implements uv7 {
    public static final int Q2 = 0;
    public v61 A2;
    public Runnable B2;
    public boolean C2;
    public pe9 D2;
    public final e E2;
    public ub F2;
    public fb6 G2;
    public boolean H2;
    public tub I2;
    public final lo4 J2;
    public Runnable K2;
    public int L2;
    public final v61 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public ahd V1;
    public ji1 W1;
    public eb6 X1;
    public boolean Y1;
    public boolean Z1;
    public od2 a2;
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
    public db6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public wa6 y2;
    public final TextView z2;

    public gb6(int i, int i2, wie wieVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), wieVar);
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
        E(aje.u0(aje.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        S0();
        t1();
        if (i == 2) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new ra6(this, (byte) 0));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new hkd((byte) 19), new ra6(this, (byte) 2));
        }
        s1();
        if (i == 32 || d1()) {
            lo4 lo4Var = new lo4(getContext());
            this.J2 = lo4Var;
            this.c.addView(lo4Var, nqh.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            ub ubVar = this.F2;
            if (ubVar != null) {
                ((ViewGroup) ubVar.getParent()).removeView(this.F2);
            }
            this.m1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.z2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(nm.o());
            textView.setText(this.y2.getTextView().getText());
            cke.X(textView, aje.Bi, wieVar);
            textView.setOnClickListener(new qa6(this, (byte) 0));
            int M = nm.M(8.0f);
            int i3 = aje.xi;
            int u0 = aje.u0(i3, wieVar);
            int i4 = aje.X5;
            int p = ro2.p(aje.u0(i4, wieVar), 120);
            wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
            yje M2 = cke.M(i3);
            yje g = cke.g(i4, 120);
            textView.setBackground(h0);
            cke.j(textView, h0, M2, g, wieVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            v61 v61Var = new v61(wieVar, context, true);
            this.M2 = v61Var;
            v61Var.k();
            v61Var.i(ki6.M0(2131753580, null), false, true);
            v61Var.setOnClickListener(new qa6(this, (byte) 1));
            this.b.addView(v61Var, nqh.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new sa6(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new sa6(this, (byte) 4));
    }

    public static fb6 b1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.d = null;
        obj.e = null;
        obj.f = null;
        obj.b = 0;
        obj.c = 0;
        if (i == 0) {
            obj.b = gj7.w1(i2).r4.t1.f();
            obj.c = gj7.w1(i2).r4.u1.f();
            obj.a = 2131232216;
            obj.d = ki6.a0("LimitReachedPinDialogs", null, 2131748593, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedPinDialogsPremium", null, 2131748591, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedPinDialogsLocked", null, 2131748592, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 33) {
            obj.b = gj7.w1(i2).r4.x2.f();
            obj.c = gj7.w1(i2).r4.y2.f();
            obj.a = 2131232216;
            obj.d = ki6.a0(null, null, 2131748590, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0(null, null, 2131748588, Integer.valueOf(obj.c));
            obj.f = ki6.a0(null, null, 2131748589, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 2) {
            obj.b = gj7.w1(i2).r4.x3.f();
            obj.c = gj7.w1(i2).r4.v1.f();
            obj.a = 2131232215;
            obj.d = ki6.a0("LimitReachedPublicLinks", null, 2131748586, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedPublicLinksPremium", null, 2131748584, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedPublicLinksLocked", null, 2131748585, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 12) {
            obj.b = gj7.w1(i2).r4.K1.f();
            obj.c = gj7.w1(i2).r4.J3.f();
            obj.a = 2131232215;
            obj.d = ki6.a0("LimitReachedFolderLinks", null, 2131748599, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedFolderLinksPremium", null, 2131748597, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedFolderLinksLocked", null, 2131748598, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 13) {
            obj.b = gj7.w1(i2).r4.T1.f();
            obj.c = gj7.w1(i2).r4.K3.f();
            obj.a = 2131232213;
            obj.d = ki6.a0("LimitReachedSharedFolders", null, 2131748582, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedSharedFoldersPremium", null, 2131748580, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedSharedFoldersLocked", null, 2131748581, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 3) {
            obj.b = gj7.w1(i2).r4.p1.f();
            obj.c = gj7.w1(i2).r4.q1.f();
            obj.a = 2131232213;
            obj.d = ki6.a0("LimitReachedFolders", null, 2131748596, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedFoldersPremium", null, 2131748594, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedFoldersLocked", null, 2131748595, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 4) {
            obj.b = gj7.w1(i2).r4.r1.f();
            obj.c = gj7.w1(i2).r4.s1.f();
            obj.a = 2131232212;
            obj.d = ki6.a0("LimitReachedChatInFolders", null, 2131748614, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedChatInFoldersPremium", null, 2131748612, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedChatInFoldersLocked", null, 2131748613, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 5) {
            obj.b = gj7.w1(i2).r4.B3.f();
            obj.c = gj7.w1(i2).r4.C3.f();
            obj.a = 2131232214;
            obj.d = ki6.a0("LimitReachedCommunities", null, 2131748611, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedCommunitiesPremium", null, 2131748609, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedCommunitiesLocked", null, 2131748610, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 6) {
            obj.b = 100;
            obj.c = 200;
            obj.a = 2131232213;
            obj.d = ki6.a0("LimitReachedFileSize", null, 2131748602, "2 GB", "4 GB");
            obj.e = ki6.a0("LimitReachedFileSizePremium", null, 2131748600, "4 GB");
            obj.f = ki6.a0("LimitReachedFileSizeLocked", null, 2131748601, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.b = 3;
            obj.c = 4;
            obj.a = 2131232211;
            obj.d = ki6.a0("LimitReachedAccounts", null, 2131748616, 3, Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 11) {
            obj.b = 0;
            obj.c = 0;
            obj.a = 2131232215;
            obj.d = ki6.a0("LimitReachedAccounts", null, 2131748616, 0, Integer.valueOf(obj.c));
            obj.e = "";
            obj.f = "";
            return obj;
        } else if (i == 14) {
            obj.b = gj7.w1(i2).r4.L1.f();
            obj.c = gj7.w1(i2).r4.M1.f();
            obj.a = 2131232217;
            obj.d = ki6.H(',', "LimitReachedStoriesCount2First", obj.b) + "\n" + ki6.H(',', "LimitReachedStoriesCount2Second", obj.c);
            obj.e = ki6.H(',', "LimitReachedStoriesCount2Premium", obj.c);
            obj.f = ki6.H(',', "LimitReachedStoriesCount2Premium", obj.b);
            return obj;
        } else if (i == 15) {
            obj.b = gj7.w1(i2).r4.P1.f();
            obj.c = gj7.w1(i2).r4.Q1.f();
            obj.a = 2131232217;
            obj.d = ki6.a0("LimitReachedStoriesWeekly", null, 2131748568, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 16) {
            obj.b = gj7.w1(i2).r4.R1.f();
            obj.c = gj7.w1(i2).r4.S1.f();
            obj.a = 2131232217;
            obj.d = ki6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.b));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.b = gj7.w1(i2).r4.R1.f();
            obj.c = gj7.w1(i2).r4.S1.f();
            obj.a = 2131231133;
            obj.d = ki6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.c));
            obj.f = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.b));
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

    public static void j1(e eVar, ahd ahdVar, ji1 ji1Var, long j, boolean z) {
        if (ahdVar != null && ji1Var != null && eVar.getContext() != null) {
            gb6 gb6Var = new gb6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            gb6Var.n1(ji1Var);
            gb6Var.m1(ahdVar, true);
            gb6Var.o1(j);
            if (z) {
                eVar.showDialog(gb6Var);
            } else {
                gb6Var.show();
            }
        }
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 10);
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
                            return ki6.M0(2131743323, null);
                        case 19:
                        case 30:
                            if (!e1()) {
                                i2 = 2131753618;
                            }
                            return ki6.M0(i2, null);
                        case 31:
                            return ki6.M0(2131753555, null);
                        case 32:
                            return ki6.M0(2131753580, null);
                        default:
                            return ki6.M0(2131748617, null);
                    }
                }
                return ki6.M0(2131743323, null);
            }
            return ki6.M0(2131752565, null);
        }
        return ki6.M0(2131752332, null);
    }

    @Override
    public final void L0(zua zuaVar) {
        int i;
        Context context = zuaVar.getContext();
        v61 v61Var = new v61(this.K0, context, true);
        this.A2 = v61Var;
        v61Var.setFlickeringLoading(true);
        this.A2.i(ki6.M0(2131753619, null), false, true);
        this.A2.setOnClickListener(new qa6(this, (byte) 2));
        wa6 wa6Var = new wa6(this, context, this.K0);
        this.y2 = wa6Var;
        cxh.b(wa6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            ub ubVar = new ub((byte) 21, context, this);
            this.F2 = ubVar;
            cke.h(aje.b5, this.K0, ubVar);
            zuaVar.addView(this.F2, nqh.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        wa6 wa6Var2 = this.y2;
        float f = (this.v0 / nm.p) + 16.0f;
        zuaVar.addView(wa6Var2, nqh.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = nm.M(72.0f);
        kf9 kf9Var = this.m1;
        kf9Var.setPadding(0, 0, 0, M);
        kf9Var.setClipToPadding(false);
        kf9Var.setClipChildren(false);
        kf9Var.setOnItemClickListener(new dl4(this, (byte) 11));
        kf9Var.setOnItemLongClickListener(new ta6(this, (byte) 2));
        this.y2.y.setOnClickListener(new vy5(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new qa6(this, (byte) 3));
        this.D2 = new pe9(kf9Var, true);
    }

    public final void U0(final fh6 fh6Var, boolean z) {
        if (fh6Var.a() && !z) {
            return;
        }
        fh6Var.setLoading(true);
        gj7.w1(this.a).I0();
        long j = this.U1;
        int i = this.W1.g;
        mp0.a(-j, Arrays.asList(Integer.valueOf(i)), new d8f(this) {
            public final gb6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                fh6 fh6Var2 = fh6Var;
                gb6 gb6Var = this.b;
                switch (b) {
                    case 0:
                        gj7.w1(gb6Var.a).I0().a(gb6Var.U1, new sh7(gb6Var, fh6Var2, (bhd) obj, (byte) 26));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.A(tL_error.text).intValue();
                            if (intValue <= 5) {
                                nm.i3(new j66(gb6Var, fh6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            xo0.g(intValue);
                        }
                        fh6Var2.setLoading(false);
                        return;
                }
            }
        }, new d8f(this) {
            public final gb6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                fh6 fh6Var2 = fh6Var;
                gb6 gb6Var = this.b;
                switch (b) {
                    case 0:
                        gj7.w1(gb6Var.a).I0().a(gb6Var.U1, new sh7(gb6Var, fh6Var2, (bhd) obj, (byte) 26));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.A(tL_error.text).intValue();
                            if (intValue <= 5) {
                                nm.i3(new j66(gb6Var, fh6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            xo0.g(intValue);
                        }
                        fh6Var2.setLoading(false);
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
        v61 v61Var = this.M2;
        if (v61Var != null && v61Var.isAttachedToWindow()) {
            U0(v61Var, false);
        } else {
            U0(this.y2, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        ahd ahdVar = this.V1;
        if (ahdVar != null && !TextUtils.isEmpty(ahdVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        gj7 w1 = gj7.w1(i);
        long j2 = -j;
        tub O0 = w1.O0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(pe2.K(O0, false))) {
            return "https://t.me/boost/" + pe2.K(O0, false);
        }
        return ss6.n(j2, "https://t.me/boost/?c=");
    }

    public final String Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.b2 == 32) {
            tub a1 = a1();
            vub P0 = gj7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (a1 == null) {
                str2 = "";
            } else {
                str2 = a1.title;
            }
            return ki6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            if (e1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = ki6.M0(i2, null);
        } else {
            str = O0.title;
        }
        ahd ahdVar = this.V1;
        if (ahdVar.boosts == ahdVar.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752283;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            if (e1()) {
                i3 = 2131749062;
            }
            ahd ahdVar2 = this.V1;
            int i4 = ahdVar2.next_level_boosts - ahdVar2.boosts;
            return ki6.a0(null, null, i3, str, ki6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752385;
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                if (e1()) {
                    i = 2131749135;
                } else {
                    i = 2131752386;
                }
                return ki6.a0(null, null, i, new Object[0]);
            }
            if (e1()) {
                i5 = 2131749134;
            }
            return ki6.a0(null, null, i5, Integer.valueOf(this.V1.level), ki6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        ahd ahdVar3 = this.V1;
        if (z3) {
            if (ahdVar3.level == 0) {
                if (e1()) {
                    i3 = 2131749062;
                }
                ahd ahdVar4 = this.V1;
                int i6 = ahdVar4.next_level_boosts - ahdVar4.boosts;
                return ki6.a0(null, null, i3, str, ki6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (ahdVar3.next_level_boosts == 0) {
                if (e1()) {
                    i5 = 2131749134;
                }
                return ki6.a0(null, null, i5, Integer.valueOf(this.V1.level), ki6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (e1()) {
                    i3 = 2131749062;
                }
                ahd ahdVar5 = this.V1;
                int i7 = ahdVar5.next_level_boosts - ahdVar5.boosts;
                return ki6.a0(null, null, i3, str, ki6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (ahdVar3.level == 0) {
            if (e1()) {
                i3 = 2131749062;
            }
            ahd ahdVar6 = this.V1;
            int i8 = ahdVar6.next_level_boosts - ahdVar6.boosts;
            return ki6.a0(null, null, i3, str, ki6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (ahdVar3.next_level_boosts == 0) {
            if (e1()) {
                i5 = 2131749134;
            }
            return ki6.a0(null, null, i5, Integer.valueOf(this.V1.level), ki6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (e1()) {
                i3 = 2131749062;
            }
            ahd ahdVar7 = this.V1;
            int i9 = ahdVar7.next_level_boosts - ahdVar7.boosts;
            return ki6.a0(null, null, i3, str, ki6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Z0() {
        int i;
        int i2;
        ahd ahdVar = this.V1;
        if (ahdVar.next_level_boosts == 0) {
            return ki6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        int i3 = 2131753618;
        if (ahdVar.level > 0 && !this.W1.d) {
            if (e1()) {
                i3 = 2131753580;
            }
            return ki6.M0(i3, null);
        }
        boolean z = this.Y1;
        int i4 = this.b2;
        if (z) {
            if (i4 == 32) {
                if (e1()) {
                    i3 = 2131753580;
                }
                return ki6.M0(i3, null);
            }
            tub O0 = gj7.w1(this.a).O0(Long.valueOf(-this.U1));
            if (this.W1.d) {
                return ki6.a0("YouBoostedChannel2", null, 2131742186, O0.title);
            }
            if (e1()) {
                i3 = 2131753580;
            }
            return ki6.M0(i3, null);
        } else if (i4 == 32) {
            if (e1()) {
                i3 = 2131753580;
            }
            return ki6.M0(i3, null);
        } else if (this.W1.d) {
            if (e1()) {
                i2 = 2131742185;
            } else {
                i2 = 2131742187;
            }
            return ki6.M0(i2, null);
        } else {
            if (e1()) {
                i = 2131753482;
            } else {
                i = 2131753483;
            }
            return ki6.M0(i, null);
        }
    }

    public final tub a1() {
        return gj7.w1(this.a).O0(Long.valueOf(-this.U1));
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
        vub P0;
        e eVar;
        e eVar2;
        if (i == yv7.Y2) {
            tub tubVar = (tub) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.q1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof la2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) mq1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) mq1.n(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) mq1.n(4, fragmentStack);
                }
                if (eVar instanceof ab2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    xo0.f(eVar4, tubVar, true);
                    return;
                }
                lastFragment.finishFragment();
                xo0.f(eVar2, tubVar, false);
            } else if ((lastFragment instanceof yv1) && booleanValue) {
                xo0.f(lastFragment, tubVar, true);
            } else if ((lastFragment instanceof jj1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof yv1) && !(eVar5 instanceof zm3)) {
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
                    xo0.f(eVar4, tubVar, true);
                }
            } else {
                xjb xjbVar = xjb.K2;
                if (booleanValue) {
                    if (xjbVar != null && xjbVar.d) {
                        yv1 ra = yv1.ra(-tubVar.id);
                        LaunchActivity.R().presentFragment(ra, false, false);
                        xjb.w();
                        dismiss();
                        xo0.f(ra, tubVar, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) mq1.n(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof yv1) {
                        xo0.f(eVar4, tubVar, true);
                    }
                } else if (xjbVar != null && xjbVar.d) {
                    yv1 ra2 = yv1.ra(-tubVar.id);
                    LaunchActivity.R().presentFragment(ra2, false, false);
                    xjb.w();
                    dismiss();
                    xo0.f(ra2, tubVar, false);
                } else {
                    dismiss();
                    xo0.f(LaunchActivity.R(), tubVar, false);
                }
            }
        } else if (i == yv7.X2) {
            bhd bhdVar = (bhd) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            ahd ahdVar = (ahd) objArr[3];
            if (ahdVar != null && this.W1 != null) {
                this.V1.boosts += intValue;
                if (this.b2 == 32 && (P0 = gj7.w1(this.a).P0(-this.U1)) != null) {
                    P0.boosts_applied += intValue;
                }
                g1();
                m1(ahdVar, this.Y1);
                ji1 ji1Var = this.W1;
                if (this.V1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ji1Var.m = z;
                ji1Var.l = true;
                ji1Var.a(bhdVar);
                if (i1()) {
                    n41 Q = new u41(this.c, this.K0).Q(2131624067, 30, ki6.G(intValue, "BoostingReassignedFromPlural", ki6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == yv7.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        return !pe2.V(gj7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        if (d1() && pe2.N(a1())) {
            return true;
        }
        return false;
    }

    public final void g1() {
        int i;
        db6 db6Var = this.r2;
        ahd ahdVar = this.V1;
        int i2 = ahdVar.boosts;
        int i3 = ahdVar.next_level_boosts - ahdVar.current_level_boosts;
        db6Var.b++;
        db6Var.a = trh.a((i2 - i) / i3, 0.0f, 1.0f);
        db6Var.d0 = true;
        db6Var.e0 = db6Var.n;
        db6Var.j(i2, true);
        db6Var.M.requestLayout();
        db6Var.requestLayout();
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
        yv7 f6 = yv7.f(this.a);
        ahd ahdVar = this.V1;
        ji1 ji1Var = this.W1;
        ji1Var.getClass();
        ji1 ji1Var2 = new ji1();
        ji1Var2.a = ji1Var.a;
        ji1Var2.b = ji1Var.b;
        ji1Var2.c = ji1Var.c;
        ji1Var2.d = ji1Var.d;
        ji1Var2.e = ji1Var.e;
        ji1Var2.g = ji1Var.g;
        ji1Var2.h = ji1Var.h;
        ji1Var2.i = ji1Var.i;
        ji1Var2.j = ji1Var.j;
        ji1Var2.k = ji1Var.k;
        ji1Var2.m = ji1Var.m;
        f6.m(yv7.v3, ahdVar, ji1Var2, Long.valueOf(this.U1));
        v61 v61Var = this.M2;
        if (v61Var != null) {
            vub P0 = gj7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                yv7.f(this.a).m(yv7.u3, new Object[0]);
                dismiss();
                return false;
            }
            v61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        eb6 eb6Var = this.X1;
        mo0 mo0Var = eb6Var.c;
        int indexOfChild = eb6Var.indexOfChild(eb6Var.b);
        gb6 gb6Var = eb6Var.e;
        if (gb6Var.Y1) {
            int indexOfChild2 = eb6Var.indexOfChild(eb6Var.d);
            eb6Var.removeView(eb6Var.d);
            eb6Var.d.removeView(eb6Var.a);
            eb6Var.d.removeView(mo0Var);
            LinearLayout linearLayout = new LinearLayout(eb6Var.getContext());
            eb6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            eb6Var.d.setWeightSum(1.0f);
            eb6Var.d.addView(eb6Var.a, nqh.p(-2, -2, 1.0f, 0));
            eb6Var.d.addView(mo0Var, nqh.t(-2, -2, 48, 0, 2, 0, 0));
            eb6Var.addView(eb6Var.d, indexOfChild2, nqh.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = eb6Var.indexOfChild(eb6Var.a);
            eb6Var.removeView(eb6Var.a);
            TextView textView = new TextView(eb6Var.getContext());
            eb6Var.a = textView;
            textView.setTypeface(nm.o());
            eb6Var.a.setTextSize(1, 20.0f);
            cke.X(eb6Var.a, aje.A6, gb6Var.K0);
            eb6Var.a.setGravity(17);
            eb6Var.addView(eb6Var.a, indexOfChild3, nqh.t(-2, -2, 1, 0, 22, 0, 0));
        }
        eb6Var.removeView(eb6Var.b);
        TextView textView2 = new TextView(eb6Var.getContext());
        eb6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = eb6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), eb6Var.b.getLineSpacingMultiplier() * 1.1f);
        eb6Var.b.setGravity(1);
        cke.X(eb6Var.b, aje.A6, gb6Var.K0);
        eb6Var.addView(eb6Var.b, indexOfChild, nqh.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ss ssVar = gj7.w1(this.a).r4;
        boolean e1 = e1();
        int i9 = this.b2;
        String str = null;
        if (i9 == 20) {
            if (e1) {
                i8 = 2131749060;
            } else {
                i8 = 2131752280;
            }
            str = ki6.a0(null, null, i8, Integer.valueOf(W0()));
        } else if (i9 == 24) {
            if (e1) {
                i7 = 2131749056;
            } else {
                i7 = 2131752277;
            }
            str = ki6.a0(null, null, i7, Integer.valueOf(W0()));
        } else if (i9 == 29) {
            str = ki6.a0(null, null, 2131749059, Integer.valueOf(ssVar.t2.f()));
        } else if (i9 == 30) {
            str = ki6.a0(null, null, 2131752274, Integer.valueOf(ssVar.j2.f()));
        } else if (i9 == 35) {
            str = ki6.a0(null, null, 2131752281, Integer.valueOf(ssVar.k2.f()));
        } else if (i9 == 25) {
            if (e1) {
                f5 = ssVar.s2.f();
                i6 = 2131749057;
            } else {
                f5 = ssVar.n2.f();
                i6 = 2131752278;
            }
            str = ki6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (e1) {
                f4 = ssVar.s2.f();
                i5 = 2131749052;
            } else {
                f4 = ssVar.n2.f();
                i5 = 2131752272;
            }
            str = ki6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (e1) {
                i4 = 2131749054;
            } else {
                i4 = 2131752275;
            }
            str = ki6.a0(null, null, i4, Integer.valueOf(ssVar.l2.f()));
        } else if (i9 == 28) {
            if (e1) {
                f3 = ssVar.u2.f();
                i3 = 2131749055;
            } else {
                f3 = ssVar.m2.f();
                i3 = 2131752276;
            }
            str = ki6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (e1) {
                f2 = ssVar.r2.f();
                i2 = 2131749053;
            } else {
                f2 = ssVar.v2.f();
                i2 = 2131752273;
            }
            str = ki6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (e1) {
                f = ssVar.o2.f();
                i = 2131749058;
            } else {
                f = ssVar.w2.f();
                i = 2131752279;
            }
            str = ki6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(nm.X2(str));
        r1();
        lo4 lo4Var = this.J2;
        lo4Var.c(false);
        try {
            lo4Var.performHapticFeedback(3);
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
        String G = ki6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = G;
        if (arrayList.size() == 1) {
            tub tubVar = (tub) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                zeVar.X = nm.X2(ki6.a0("RevokeLinkAlertChannel", null, 2131745582, gj7.w1(i).S2 + "/" + pe2.K(tubVar, false), tubVar.title));
            } else {
                zeVar.X = nm.X2(ki6.a0("RevokeLinkAlert", null, 2131745583, gj7.w1(i).S2 + "/" + pe2.K(tubVar, false), tubVar.title));
            }
        } else if (this.p2) {
            zeVar.X = nm.X2(ki6.a0("RevokeLinksAlertChannel", null, 2131745579, new Object[0]));
        } else {
            zeVar.X = nm.X2(ki6.a0("RevokeLinksAlert", null, 2131745580, new Object[0]));
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131745585, null), new ix3(this, arrayList, (byte) 21));
        zeVar.show();
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, this.K0);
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
            vub P0 = gj7.w1(this.a).P0(this.I2.id);
            if (P0 == null) {
                dismiss();
                return;
            } else if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                xzb xzbVar = P0.exported_invite;
                if (xzbVar != null) {
                    str = xzbVar.link;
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
            qzc qzcVar = (qzc) it.next();
            long Q1 = gj7.w1(this.a).Q1(qzcVar.id);
            if (Q1 <= 0) {
                Q1 = fj3.j(gj7.w1(this.a).T2(qzcVar.id));
            }
            if (Q1 >= 0) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList3;
            }
            arrayList.add(qzcVar);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList4.add(Long.valueOf(((qzc) obj).id));
            }
            qk.Z(this.a, arrayList4, 1, new en3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            qzc qzcVar2 = (qzc) it2.next();
            if (hashMap2 == null) {
                longValue = 0;
            } else {
                longValue = ((Long) hashMap2.get(Long.valueOf(qzcVar2.id))).longValue();
            }
            boolean z3 = z;
            Iterator it3 = it2;
            tfa c = tfa.c(str2, qzcVar2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            c.S = longValue;
            vfa.B(this.a).q0(c);
            if (c.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            nm.h3(new sa6(this, (byte) 2));
        }
        dismiss();
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.N2 && (u0 = aje.u0(aje.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.N2 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void m1(ahd ahdVar, boolean z) {
        this.V1 = ahdVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(ji1 ji1Var) {
        this.W1 = ji1Var;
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
        yv7.f(this.a).b(this, yv7.Y2);
        yv7.f(this.a).b(this, yv7.X2);
        yv7.f(this.a).b(this, yv7.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.Y2);
        yv7.f(this.a).n(this, yv7.X2);
        yv7.f(this.a).n(this, yv7.W2);
    }

    public final void p1(tub tubVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.I2 = tubVar;
        this.P2 = str;
        if (TextUtils.isEmpty(str) && !pe2.y(3, tubVar)) {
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
                qzc qzcVar = (qzc) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(qzcVar.id))) {
                    hashSet.add(qzcVar);
                }
            }
        }
        t1();
        r1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !gj7.w1(this.a).T3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.v2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    wa6 wa6Var = this.y2;
                    if (wa6Var != null && wa6Var.getParent() != null) {
                        ((ViewGroup) this.y2.getParent()).removeView(this.y2);
                    }
                    ub ubVar = this.F2;
                    if (ubVar != null && ubVar.getParent() != null) {
                        ((ViewGroup) this.F2.getParent()).removeView(this.F2);
                    }
                    kf9 kf9Var = this.m1;
                    if (kf9Var != null) {
                        kf9Var.setPadding(0, 0, 0, 0);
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
        ahd ahdVar = this.V1;
        if (ahdVar != null) {
            i = ahdVar.level + 1;
        } else {
            i = 1;
        }
        if (this.b2 == 31) {
            i = 1;
        }
        gj7 w1 = gj7.w1(this.a);
        ss ssVar = w1.r4;
        l01 l01Var = w1.K3;
        if (l01Var != null) {
            i2 = l01Var.i(e1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        l01 l01Var2 = w1.L3;
        if (l01Var2 != null) {
            i3 = l01Var2.i(e1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (e1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, ssVar.p2.f()), ssVar.r2.f()), ssVar.o2.f()), ssVar.s2.f()), ssVar.u2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, ssVar.l2.f()), ssVar.m2.f()), ssVar.n2.f()), ssVar.v2.f()), ssVar.w2.f()), ssVar.j2.f()), ssVar.k2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            gj7 w12 = gj7.w1(this.a);
            ss ssVar2 = w12.r4;
            if (!e1 && i >= ssVar2.k2.f()) {
                arrayList2.add(ab6.a(2131231832, 2131753615));
            }
            ab6 b = ab6.b(2131231829, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                ab6 b2 = ab6.b(2131231824, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            l01 l01Var3 = w12.K3;
            if (l01Var3 != null) {
                i4 = l01Var3.a(i, false);
            } else {
                i4 = 0;
            }
            l01 l01Var4 = w12.L3;
            if (l01Var4 != null) {
                i5 = l01Var4.a(i, e1);
            } else {
                i5 = 0;
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(ab6.b(2131231810, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(ab6.b(2131231818, i4, "BoostFeatureReplyColor"));
            }
            if (!e1 && i >= ssVar2.l2.f()) {
                arrayList2.add(ab6.a(2131231819, 2131753588));
            }
            if (i5 > 0) {
                if (e1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(ab6.b(2131231811, i5, str2));
            }
            if (e1 && i >= ssVar2.t2.f()) {
                arrayList2.add(ab6.a(2131231821, 2131753606));
            }
            if (e1 ? i >= ssVar2.u2.f() : i >= ssVar2.m2.f()) {
                if (e1) {
                    i7 = 2131753592;
                } else {
                    i7 = 2131753593;
                }
                arrayList2.add(ab6.a(2131231812, i7));
            }
            if (e1 && i >= ssVar2.p2.f()) {
                arrayList2.add(ab6.a(2131231835, 2131753583));
            }
            if (e1 ? i >= ssVar2.s2.f() : i >= ssVar2.n2.f()) {
                arrayList2.add(new ab6(2131231828, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i >= ssVar2.r2.f() : i >= ssVar2.v2.f()) {
                if (e1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(ab6.b(2131231836, 8, str));
            }
            if (e1 ? i >= ssVar2.o2.f() : i >= ssVar2.w2.f()) {
                if (e1) {
                    i6 = 2131753607;
                } else {
                    i6 = 2131753608;
                }
                arrayList2.add(ab6.a(2131231814, i6));
            }
            if (!e1 && i >= ssVar2.j2.f()) {
                arrayList2.add(ab6.a(2131231820, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    ab6 ab6Var = (ab6) arrayList.get(i8);
                    ab6 ab6Var2 = (ab6) arrayList2.get(i8);
                    int i9 = ab6Var.e;
                    if (ab6Var2 != null && ((ab6Var.f && i9 > 2) || (ab6Var.a == ab6Var2.a && ab6Var.b == ab6Var2.b && TextUtils.equals(ab6Var.c, ab6Var2.c) && TextUtils.equals(ab6Var.d, ab6Var2.d) && i9 == ab6Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new za6(i, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void r1() {
        int i;
        String str = null;
        if (this.d2) {
            this.y2.c(ki6.M0(2131748772, null), false, false);
            return;
        }
        int i2 = this.b2;
        if (i2 != 19 && i2 != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = ki6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = ki6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
                wa6 wa6Var = this.y2;
                wa6Var.w = false;
                wa6Var.d(true);
                return;
            }
            wa6 wa6Var2 = this.y2;
            if (wa6Var2.O == null) {
                zz2 zz2Var = new zz2(wa6Var2.getContext(), null);
                wa6Var2.O = zz2Var;
                zz2Var.setGravity(3);
                zz2 zz2Var2 = wa6Var2.O;
                int i3 = aje.xi;
                int i4 = aje.Bi;
                yz2 yz2Var = zz2Var2.a;
                yz2Var.u = i3;
                yz2Var.v = i4;
                yz2Var.b = 0.8f;
                wa6Var2.setClipChildren(false);
                wa6Var2.addView(wa6Var2.O, nqh.e(-1, 24, 16));
            }
            if (!this.S1) {
                this.y2.c(ki6.M0(2131751964, null), true, true);
            } else {
                int size = hashSet.size();
                wa6 wa6Var3 = this.y2;
                if (size > 0) {
                    wa6Var3.c(ki6.M0(2131745175, null), true, true);
                } else {
                    wa6Var3.c(ki6.M0(2131754550, null), true, true);
                }
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        ji1 ji1Var = this.W1;
        boolean z = ji1Var.a;
        if ((z || ji1Var.b) && !ji1Var.l && !ji1Var.d) {
            boolean z2 = ji1Var.m;
            wa6 wa6Var4 = this.y2;
            if (z2) {
                wa6Var4.c(ki6.M0(2131747396, null), true, true);
                return;
            }
            wa6Var4.w = false;
            wa6Var4.d(true);
            return;
        }
        v61 v61Var = this.M2;
        if (z) {
            boolean k = mp0.k();
            wa6 wa6Var5 = this.y2;
            if (k) {
                wa6Var5.c(ki6.M0(2131753546, null), true, true);
            } else {
                if (e1()) {
                    i = 2131753580;
                } else {
                    i = 2131753618;
                }
                wa6Var5.c(ki6.M0(i, null), true, true);
            }
            this.A2.i(ki6.M0(2131753619, null), true, true);
            if (v61Var != null) {
                v61Var.i(ki6.M0(2131753580, null), true, true);
            }
        } else if (ji1Var.m) {
            this.A2.i(ki6.M0(2131747396, null), true, true);
            if (v61Var != null) {
                v61Var.i(ki6.M0(2131747396, null), true, true);
            }
            this.y2.c(ki6.M0(2131747396, null), true, true);
        } else if (mp0.k()) {
            if (v61Var != null) {
                v61Var.i(ki6.M0(2131753580, null), true, true);
            }
            this.A2.i(ki6.M0(2131753619, null), true, true);
            this.y2.c(ki6.M0(2131753546, null), true, true);
        } else {
            if (v61Var != null) {
                v61Var.i(ki6.M0(2131747396, null), true, true);
            }
            this.A2.i(ki6.M0(2131747396, null), true, true);
            this.y2.c(ki6.M0(2131747396, null), true, true);
        }
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(ki6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!b6f.h(this.a).p() && !gj7.w1(this.a).T3() && !this.H2) {
                    this.y2.n.setText(ki6.M0(2131748841, null));
                    fb6 fb6Var = this.G2;
                    if (fb6Var != null) {
                        int i2 = fb6Var.b;
                        int i3 = i2 + 1;
                        int i4 = fb6Var.c;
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
                        wa6 wa6Var = this.y2;
                        wa6Var.J.p = null;
                        wa6Var.L.setVisibility(8);
                        return;
                    }
                    wa6 wa6Var2 = this.y2;
                    wa6Var2.J.p = null;
                    wa6Var2.L.setVisibility(8);
                    return;
                }
                this.y2.n.setText(ki6.M0(2131747396, null));
                wa6 wa6Var3 = this.y2;
                wa6Var3.J.p = null;
                wa6Var3.L.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new so2(2131232119, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        boolean k = mp0.k();
        wa6 wa6Var4 = this.y2;
        int i5 = 2131753618;
        if (k) {
            at8 at8Var = wa6Var4.n;
            ji1 ji1Var = this.W1;
            if (ji1Var != null && ji1Var.d) {
                M0 = ki6.M0(2131753546, null);
            } else {
                if (e1()) {
                    i5 = 2131753580;
                }
                M0 = ki6.M0(i5, null);
            }
            at8Var.setText(M0);
            ji1 ji1Var2 = this.W1;
            if (ji1Var2 != null && ji1Var2.m) {
                this.y2.n.setText(ki6.M0(2131747396, null));
                return;
            }
            return;
        }
        at8 at8Var2 = wa6Var4.n;
        if (e1()) {
            i5 = 2131753580;
        }
        at8Var2.setText(ki6.M0(i5, null));
    }

    public final void t1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb6.t1():void");
    }
}
