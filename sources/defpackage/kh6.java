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
public class kh6 extends e11 implements a38 {
    public static final int Q2 = 0;
    public z71 A2;
    public Runnable B2;
    public boolean C2;
    public tn9 D2;
    public final e E2;
    public wb F2;
    public jh6 G2;
    public boolean H2;
    public TLRPC.Chat I2;
    public final hs4 J2;
    public Runnable K2;
    public int L2;
    public final z71 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public opc V1;
    public uj1 W1;
    public ih6 X1;
    public boolean Y1;
    public boolean Z1;
    public wf2 a2;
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
    public hh6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public yg6 y2;
    public final TextView z2;

    public kh6(int i, int i2, krd krdVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), krdVar);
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
        E(ord.u0(ord.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        S0();
        t1();
        if (i == 2) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new tg6(this, (byte) 0));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new asc((byte) 12), new tg6(this, (byte) 2));
        }
        s1();
        if (i == 32 || d1()) {
            hs4 hs4Var = new hs4(getContext());
            this.J2 = hs4Var;
            this.c.addView(hs4Var, tzg.c(-1.0f, -1));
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
            textView.setTypeface(an.o());
            textView.setText(this.y2.getTextView().getText());
            qsd.X(textView, ord.Bi, krdVar);
            textView.setOnClickListener(new sg6(this, (byte) 0));
            int M = an.M(8.0f);
            int i3 = ord.xi;
            int u0 = ord.u0(i3, krdVar);
            int i4 = ord.X5;
            int p = gr2.p(ord.u0(i4, krdVar), 120);
            e4a h0 = ord.h0(M, M, M, M, u0, p, p);
            msd M2 = qsd.M(i3);
            msd g = qsd.g(i4, 120);
            textView.setBackground(h0);
            qsd.j(textView, h0, M2, g, krdVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            z71 z71Var = new z71(krdVar, context, true);
            this.M2 = z71Var;
            z71Var.k();
            z71Var.i(qo6.M0(2131753580, null), false, true);
            z71Var.setOnClickListener(new sg6(this, (byte) 1));
            this.b.addView(z71Var, tzg.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new ug6(this, (byte) 3));
        }
        if (i != 19 && i != 18) {
            return;
        }
        this.b.post(new ug6(this, (byte) 4));
    }

    public static jh6 b1(int i, int i2) {
        ?? obj = new Object();
        obj.a = 0;
        obj.d = null;
        obj.e = null;
        obj.f = null;
        obj.b = 0;
        obj.c = 0;
        if (i == 0) {
            obj.b = kq7.w1(i2).r4.u1.f();
            obj.c = kq7.w1(i2).r4.v1.f();
            obj.a = 2131232216;
            obj.d = qo6.a0("LimitReachedPinDialogs", null, 2131748593, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedPinDialogsPremium", null, 2131748591, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedPinDialogsLocked", null, 2131748592, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 33) {
            obj.b = kq7.w1(i2).r4.y2.f();
            obj.c = kq7.w1(i2).r4.z2.f();
            obj.a = 2131232216;
            obj.d = qo6.a0(null, null, 2131748590, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0(null, null, 2131748588, Integer.valueOf(obj.c));
            obj.f = qo6.a0(null, null, 2131748589, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 2) {
            obj.b = kq7.w1(i2).r4.y3.f();
            obj.c = kq7.w1(i2).r4.w1.f();
            obj.a = 2131232215;
            obj.d = qo6.a0("LimitReachedPublicLinks", null, 2131748586, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedPublicLinksPremium", null, 2131748584, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedPublicLinksLocked", null, 2131748585, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 12) {
            obj.b = kq7.w1(i2).r4.L1.f();
            obj.c = kq7.w1(i2).r4.K3.f();
            obj.a = 2131232215;
            obj.d = qo6.a0("LimitReachedFolderLinks", null, 2131748599, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedFolderLinksPremium", null, 2131748597, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedFolderLinksLocked", null, 2131748598, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 13) {
            obj.b = kq7.w1(i2).r4.U1.f();
            obj.c = kq7.w1(i2).r4.L3.f();
            obj.a = 2131232213;
            obj.d = qo6.a0("LimitReachedSharedFolders", null, 2131748582, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedSharedFoldersPremium", null, 2131748580, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedSharedFoldersLocked", null, 2131748581, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 3) {
            obj.b = kq7.w1(i2).r4.q1.f();
            obj.c = kq7.w1(i2).r4.r1.f();
            obj.a = 2131232213;
            obj.d = qo6.a0("LimitReachedFolders", null, 2131748596, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedFoldersPremium", null, 2131748594, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedFoldersLocked", null, 2131748595, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 4) {
            obj.b = kq7.w1(i2).r4.s1.f();
            obj.c = kq7.w1(i2).r4.t1.f();
            obj.a = 2131232212;
            obj.d = qo6.a0("LimitReachedChatInFolders", null, 2131748614, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedChatInFoldersPremium", null, 2131748612, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedChatInFoldersLocked", null, 2131748613, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 5) {
            obj.b = kq7.w1(i2).r4.C3.f();
            obj.c = kq7.w1(i2).r4.D3.f();
            obj.a = 2131232214;
            obj.d = qo6.a0("LimitReachedCommunities", null, 2131748611, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedCommunitiesPremium", null, 2131748609, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedCommunitiesLocked", null, 2131748610, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 6) {
            obj.b = 100;
            obj.c = 200;
            obj.a = 2131232213;
            obj.d = qo6.a0("LimitReachedFileSize", null, 2131748602, "2 GB", "4 GB");
            obj.e = qo6.a0("LimitReachedFileSizePremium", null, 2131748600, "4 GB");
            obj.f = qo6.a0("LimitReachedFileSizeLocked", null, 2131748601, "2 GB");
            return obj;
        } else if (i == 7) {
            obj.b = 3;
            obj.c = 4;
            obj.a = 2131232211;
            obj.d = qo6.a0("LimitReachedAccounts", null, 2131748616, 3, Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 11) {
            obj.b = 0;
            obj.c = 0;
            obj.a = 2131232215;
            obj.d = qo6.a0("LimitReachedAccounts", null, 2131748616, 0, Integer.valueOf(obj.c));
            obj.e = "";
            obj.f = "";
            return obj;
        } else if (i == 14) {
            obj.b = kq7.w1(i2).r4.M1.f();
            obj.c = kq7.w1(i2).r4.N1.f();
            obj.a = 2131232217;
            obj.d = qo6.H(',', "LimitReachedStoriesCount2First", obj.b) + "\n" + qo6.H(',', "LimitReachedStoriesCount2Second", obj.c);
            obj.e = qo6.H(',', "LimitReachedStoriesCount2Premium", obj.c);
            obj.f = qo6.H(',', "LimitReachedStoriesCount2Premium", obj.b);
            return obj;
        } else if (i == 15) {
            obj.b = kq7.w1(i2).r4.Q1.f();
            obj.c = kq7.w1(i2).r4.R1.f();
            obj.a = 2131232217;
            obj.d = qo6.a0("LimitReachedStoriesWeekly", null, 2131748568, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(obj.b));
            return obj;
        } else if (i == 16) {
            obj.b = kq7.w1(i2).r4.S1.f();
            obj.c = kq7.w1(i2).r4.T1.f();
            obj.a = 2131232217;
            obj.d = qo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.b));
            return obj;
        } else if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return obj;
        } else {
            obj.b = kq7.w1(i2).r4.S1.f();
            obj.c = kq7.w1(i2).r4.T1.f();
            obj.a = 2131231133;
            obj.d = qo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(obj.b), Integer.valueOf(obj.c));
            obj.e = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.c));
            obj.f = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(obj.b));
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

    public static void j1(e eVar, opc opcVar, uj1 uj1Var, long j, boolean z) {
        if (opcVar != null && uj1Var != null && eVar.getContext() != null) {
            kh6 kh6Var = new kh6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
            kh6Var.n1(uj1Var);
            kh6Var.m1(opcVar, true);
            kh6Var.o1(j);
            if (z) {
                eVar.showDialog(kh6Var);
            } else {
                kh6Var.show();
            }
        }
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        return new ch6(this);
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
                            return qo6.M0(2131743323, null);
                        case 19:
                        case 30:
                            if (!e1()) {
                                i2 = 2131753618;
                            }
                            return qo6.M0(i2, null);
                        case 31:
                            return qo6.M0(2131753555, null);
                        case 32:
                            return qo6.M0(2131753580, null);
                        default:
                            return qo6.M0(2131748617, null);
                    }
                }
                return qo6.M0(2131743323, null);
            }
            return qo6.M0(2131752565, null);
        }
        return qo6.M0(2131752332, null);
    }

    @Override
    public final void L0(b6b b6bVar) {
        int i;
        Context context = b6bVar.getContext();
        z71 z71Var = new z71(this.K0, context, true);
        this.A2 = z71Var;
        z71Var.setFlickeringLoading(true);
        this.A2.i(qo6.M0(2131753619, null), false, true);
        this.A2.setOnClickListener(new sg6(this, (byte) 2));
        yg6 yg6Var = new yg6(this, context, this.K0);
        this.y2 = yg6Var;
        m6h.b(yg6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
            wb wbVar = new wb((byte) 20, context, this);
            this.F2 = wbVar;
            qsd.h(ord.b5, this.K0, wbVar);
            b6bVar.addView(this.F2, tzg.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        yg6 yg6Var2 = this.y2;
        float f = (this.v0 / an.p) + 16.0f;
        b6bVar.addView(yg6Var2, tzg.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = an.M(72.0f);
        oo9 oo9Var = this.m1;
        oo9Var.setPadding(0, 0, 0, M);
        oo9Var.setClipToPadding(false);
        oo9Var.setClipChildren(false);
        oo9Var.setOnItemClickListener(new uo4(this, (byte) 11));
        oo9Var.setOnItemLongClickListener(new vg6(this, (byte) 2));
        this.y2.y.setOnClickListener(new j46(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new sg6(this, (byte) 3));
        this.D2 = new tn9(oo9Var, true);
    }

    public final void U0(final ln6 ln6Var, boolean z) {
        if (ln6Var.a() && !z) {
            return;
        }
        ln6Var.setLoading(true);
        kq7.w1(this.a).I0();
        long j = this.U1;
        int i = this.W1.g;
        jq0.a(-j, Arrays.asList(Integer.valueOf(i)), new qhe(this) {
            public final kh6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                ln6 ln6Var2 = ln6Var;
                kh6 kh6Var = this.b;
                switch (b) {
                    case 0:
                        kq7.w1(kh6Var.a).I0().a(kh6Var.U1, new vo7(kh6Var, ln6Var2, (ppc) obj, (byte) 26));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                an.i3(new hc6(kh6Var, ln6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            tp0.g(intValue);
                        }
                        ln6Var2.setLoading(false);
                        return;
                }
            }
        }, new qhe(this) {
            public final kh6 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r3;
                ln6 ln6Var2 = ln6Var;
                kh6 kh6Var = this.b;
                switch (b) {
                    case 0:
                        kq7.w1(kh6Var.a).I0().a(kh6Var.U1, new vo7(kh6Var, ln6Var2, (ppc) obj, (byte) 26));
                        return;
                    default:
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            if (intValue <= 5) {
                                an.i3(new hc6(kh6Var, ln6Var2, (byte) 12), intValue * 1000);
                                return;
                            }
                            tp0.g(intValue);
                        }
                        ln6Var2.setLoading(false);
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
        z71 z71Var = this.M2;
        if (z71Var != null && z71Var.isAttachedToWindow()) {
            U0(z71Var, false);
        } else {
            U0(this.y2, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        opc opcVar = this.V1;
        if (opcVar != null && !TextUtils.isEmpty(opcVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        kq7 w1 = kq7.w1(i);
        long j2 = -j;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j2));
        if (!TextUtils.isEmpty(yg2.K(O0, false))) {
            return "https://t.me/boost/" + yg2.K(O0, false);
        }
        return qz6.m(j2, "https://t.me/boost/?c=");
    }

    public final String Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        if (this.b2 == 32) {
            TLRPC.Chat a1 = a1();
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (a1 == null) {
                str2 = "";
            } else {
                str2 = a1.title;
            }
            return qo6.G(max, "BoostingRemoveRestrictionsSubtitle", str2);
        }
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            if (e1()) {
                i2 = 2131754872;
            } else {
                i2 = 2131754900;
            }
            str = qo6.M0(i2, null);
        } else {
            str = O0.title;
        }
        opc opcVar = this.V1;
        if (opcVar.boosts == opcVar.current_level_boosts) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 2131752283;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            if (e1()) {
                i3 = 2131749062;
            }
            opc opcVar2 = this.V1;
            int i4 = opcVar2.next_level_boosts - opcVar2.boosts;
            return qo6.a0(null, null, i3, str, qo6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        int i5 = 2131752385;
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                if (e1()) {
                    i = 2131749135;
                } else {
                    i = 2131752386;
                }
                return qo6.a0(null, null, i, new Object[0]);
            }
            if (e1()) {
                i5 = 2131749134;
            }
            return qo6.a0(null, null, i5, Integer.valueOf(this.V1.level), qo6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        opc opcVar3 = this.V1;
        if (z3) {
            if (opcVar3.level == 0) {
                if (e1()) {
                    i3 = 2131749062;
                }
                opc opcVar4 = this.V1;
                int i6 = opcVar4.next_level_boosts - opcVar4.boosts;
                return qo6.a0(null, null, i3, str, qo6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
            } else if (opcVar3.next_level_boosts == 0) {
                if (e1()) {
                    i5 = 2131749134;
                }
                return qo6.a0(null, null, i5, Integer.valueOf(this.V1.level), qo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            } else {
                if (e1()) {
                    i3 = 2131749062;
                }
                opc opcVar5 = this.V1;
                int i7 = opcVar5.next_level_boosts - opcVar5.boosts;
                return qo6.a0(null, null, i3, str, qo6.G(i7, "MoreBoosts", Integer.valueOf(i7)));
            }
        } else if (opcVar3.level == 0) {
            if (e1()) {
                i3 = 2131749062;
            }
            opc opcVar6 = this.V1;
            int i8 = opcVar6.next_level_boosts - opcVar6.boosts;
            return qo6.a0(null, null, i3, str, qo6.G(i8, "MoreBoosts", Integer.valueOf(i8)));
        } else if (opcVar3.next_level_boosts == 0) {
            if (e1()) {
                i5 = 2131749134;
            }
            return qo6.a0(null, null, i5, Integer.valueOf(this.V1.level), qo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        } else {
            if (e1()) {
                i3 = 2131749062;
            }
            opc opcVar7 = this.V1;
            int i9 = opcVar7.next_level_boosts - opcVar7.boosts;
            return qo6.a0(null, null, i3, str, qo6.G(i9, "MoreBoosts", Integer.valueOf(i9)));
        }
    }

    public final String Z0() {
        int i;
        int i2;
        opc opcVar = this.V1;
        if (opcVar.next_level_boosts == 0) {
            return qo6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        int i3 = 2131753618;
        if (opcVar.level > 0 && !this.W1.d) {
            if (e1()) {
                i3 = 2131753580;
            }
            return qo6.M0(i3, null);
        }
        boolean z = this.Y1;
        int i4 = this.b2;
        if (z) {
            if (i4 == 32) {
                if (e1()) {
                    i3 = 2131753580;
                }
                return qo6.M0(i3, null);
            }
            TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-this.U1));
            if (this.W1.d) {
                return qo6.a0("YouBoostedChannel2", null, 2131742186, O0.title);
            }
            if (e1()) {
                i3 = 2131753580;
            }
            return qo6.M0(i3, null);
        } else if (i4 == 32) {
            if (e1()) {
                i3 = 2131753580;
            }
            return qo6.M0(i3, null);
        } else if (this.W1.d) {
            if (e1()) {
                i2 = 2131742185;
            } else {
                i2 = 2131742187;
            }
            return qo6.M0(i2, null);
        } else {
            if (e1()) {
                i = 2131753482;
            } else {
                i = 2131753483;
            }
            return qo6.M0(i, null);
        }
    }

    public final TLRPC.Chat a1() {
        return kq7.w1(this.a).O0(Long.valueOf(-this.U1));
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
        if (i == e38.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            e eVar3 = this.q1;
            e lastFragment = eVar3.getParentLayout().getLastFragment();
            e eVar4 = null;
            if (lastFragment instanceof nc2) {
                List fragmentStack = eVar3.getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) xr1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (fragmentStack.size() >= 3) {
                    eVar2 = (e) xr1.n(3, fragmentStack);
                } else {
                    eVar2 = null;
                }
                if (fragmentStack.size() >= 4) {
                    eVar4 = (e) xr1.n(4, fragmentStack);
                }
                if (eVar instanceof cd2) {
                    ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar, false);
                }
                dismiss();
                if (booleanValue) {
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) eVar3.getParentLayout()).c0(eVar2, false);
                    }
                    lastFragment.finishFragment();
                    tp0.f(eVar4, chat, true);
                    return;
                }
                lastFragment.finishFragment();
                tp0.f(eVar2, chat, false);
            } else if ((lastFragment instanceof rx1) && booleanValue) {
                tp0.f(lastFragment, chat, true);
            } else if ((lastFragment instanceof uk1) && booleanValue) {
                List fragmentStack2 = eVar3.getParentLayout().getFragmentStack();
                ArrayList arrayList = new ArrayList();
                for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                    e eVar5 = (e) fragmentStack2.get(size);
                    if (!(eVar5 instanceof rx1) && !(eVar5 instanceof zp3)) {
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
                    tp0.f(eVar4, chat, true);
                }
            } else {
                lvb lvbVar = lvb.K2;
                if (booleanValue) {
                    if (lvbVar != null && lvbVar.d) {
                        rx1 ra = rx1.ra(-chat.id);
                        LaunchActivity.R().presentFragment(ra, false, false);
                        lvb.w();
                        dismiss();
                        tp0.f(ra, chat, true);
                        return;
                    }
                    List fragmentStack3 = eVar3.getParentLayout().getFragmentStack();
                    if (fragmentStack3.size() >= 2) {
                        eVar4 = (e) xr1.n(2, fragmentStack3);
                    }
                    eVar3.finishFragment();
                    dismiss();
                    if (eVar4 instanceof rx1) {
                        tp0.f(eVar4, chat, true);
                    }
                } else if (lvbVar != null && lvbVar.d) {
                    rx1 ra2 = rx1.ra(-chat.id);
                    LaunchActivity.R().presentFragment(ra2, false, false);
                    lvb.w();
                    dismiss();
                    tp0.f(ra2, chat, false);
                } else {
                    dismiss();
                    tp0.f(LaunchActivity.R(), chat, false);
                }
            }
        } else if (i == e38.X2) {
            ppc ppcVar = (ppc) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            opc opcVar = (opc) objArr[3];
            if (opcVar != null && this.W1 != null) {
                this.V1.boosts += intValue;
                if (this.b2 == 32 && (P0 = kq7.w1(this.a).P0(-this.U1)) != null) {
                    P0.boosts_applied += intValue;
                }
                g1();
                m1(opcVar, this.Y1);
                uj1 uj1Var = this.W1;
                if (this.V1.next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                uj1Var.m = z;
                uj1Var.l = true;
                uj1Var.a(ppcVar);
                if (i1()) {
                    q51 Q = new x51(this.c, this.K0).Q(2131624067, 30, qo6.G(intValue, "BoostingReassignedFromPlural", qo6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                    Q.j = 4000;
                    Q.k(true);
                }
            }
        } else if (i == e38.W2) {
            dismiss();
        }
    }

    public final boolean e1() {
        return !yg2.V(kq7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        if (d1() && yg2.N(a1())) {
            return true;
        }
        return false;
    }

    public final void g1() {
        int i;
        hh6 hh6Var = this.r2;
        opc opcVar = this.V1;
        int i2 = opcVar.boosts;
        int i3 = opcVar.next_level_boosts - opcVar.current_level_boosts;
        hh6Var.b++;
        hh6Var.a = x0h.a((i2 - i) / i3, 0.0f, 1.0f);
        hh6Var.d0 = true;
        hh6Var.e0 = hh6Var.n;
        hh6Var.j(i2, true);
        hh6Var.M.requestLayout();
        hh6Var.requestLayout();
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
        e38 f6 = e38.f(this.a);
        opc opcVar = this.V1;
        uj1 uj1Var = this.W1;
        uj1Var.getClass();
        uj1 uj1Var2 = new uj1();
        uj1Var2.a = uj1Var.a;
        uj1Var2.b = uj1Var.b;
        uj1Var2.c = uj1Var.c;
        uj1Var2.d = uj1Var.d;
        uj1Var2.e = uj1Var.e;
        uj1Var2.g = uj1Var.g;
        uj1Var2.h = uj1Var.h;
        uj1Var2.i = uj1Var.i;
        uj1Var2.j = uj1Var.j;
        uj1Var2.k = uj1Var.k;
        uj1Var2.m = uj1Var.m;
        f6.m(e38.v3, opcVar, uj1Var2, Long.valueOf(this.U1));
        z71 z71Var = this.M2;
        if (z71Var != null) {
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                e38.f(this.a).m(e38.u3, new Object[0]);
                dismiss();
                return false;
            }
            z71Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7((byte) 2));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        ih6 ih6Var = this.X1;
        ip0 ip0Var = ih6Var.c;
        int indexOfChild = ih6Var.indexOfChild(ih6Var.b);
        kh6 kh6Var = ih6Var.e;
        if (kh6Var.Y1) {
            int indexOfChild2 = ih6Var.indexOfChild(ih6Var.d);
            ih6Var.removeView(ih6Var.d);
            ih6Var.d.removeView(ih6Var.a);
            ih6Var.d.removeView(ip0Var);
            LinearLayout linearLayout = new LinearLayout(ih6Var.getContext());
            ih6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            ih6Var.d.setWeightSum(1.0f);
            ih6Var.d.addView(ih6Var.a, tzg.p(-2, -2, 1.0f, 0));
            ih6Var.d.addView(ip0Var, tzg.t(-2, -2, 48, 0, 2, 0, 0));
            ih6Var.addView(ih6Var.d, indexOfChild2, tzg.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = ih6Var.indexOfChild(ih6Var.a);
            ih6Var.removeView(ih6Var.a);
            TextView textView = new TextView(ih6Var.getContext());
            ih6Var.a = textView;
            textView.setTypeface(an.o());
            ih6Var.a.setTextSize(1, 20.0f);
            qsd.X(ih6Var.a, ord.A6, kh6Var.K0);
            ih6Var.a.setGravity(17);
            ih6Var.addView(ih6Var.a, indexOfChild3, tzg.t(-2, -2, 1, 0, 22, 0, 0));
        }
        ih6Var.removeView(ih6Var.b);
        TextView textView2 = new TextView(ih6Var.getContext());
        ih6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = ih6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), ih6Var.b.getLineSpacingMultiplier() * 1.1f);
        ih6Var.b.setGravity(1);
        qsd.X(ih6Var.b, ord.A6, kh6Var.K0);
        ih6Var.addView(ih6Var.b, indexOfChild, tzg.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ft ftVar = kq7.w1(this.a).r4;
        boolean e1 = e1();
        int i9 = this.b2;
        String str = null;
        if (i9 == 20) {
            if (e1) {
                i8 = 2131749060;
            } else {
                i8 = 2131752280;
            }
            str = qo6.a0(null, null, i8, Integer.valueOf(W0()));
        } else if (i9 == 24) {
            if (e1) {
                i7 = 2131749056;
            } else {
                i7 = 2131752277;
            }
            str = qo6.a0(null, null, i7, Integer.valueOf(W0()));
        } else if (i9 == 29) {
            str = qo6.a0(null, null, 2131749059, Integer.valueOf(ftVar.u2.f()));
        } else if (i9 == 30) {
            str = qo6.a0(null, null, 2131752274, Integer.valueOf(ftVar.k2.f()));
        } else if (i9 == 35) {
            str = qo6.a0(null, null, 2131752281, Integer.valueOf(ftVar.l2.f()));
        } else if (i9 == 25) {
            if (e1) {
                f5 = ftVar.t2.f();
                i6 = 2131749057;
            } else {
                f5 = ftVar.o2.f();
                i6 = 2131752278;
            }
            str = qo6.a0(null, null, i6, Integer.valueOf(f5));
        } else if (i9 == 26) {
            if (e1) {
                f4 = ftVar.t2.f();
                i5 = 2131749052;
            } else {
                f4 = ftVar.o2.f();
                i5 = 2131752272;
            }
            str = qo6.a0(null, null, i5, Integer.valueOf(f4));
        } else if (i9 == 27) {
            if (e1) {
                i4 = 2131749054;
            } else {
                i4 = 2131752275;
            }
            str = qo6.a0(null, null, i4, Integer.valueOf(ftVar.m2.f()));
        } else if (i9 == 28) {
            if (e1) {
                f3 = ftVar.v2.f();
                i3 = 2131749055;
            } else {
                f3 = ftVar.n2.f();
                i3 = 2131752276;
            }
            str = qo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i9 == 22) {
            if (e1) {
                f2 = ftVar.s2.f();
                i2 = 2131749053;
            } else {
                f2 = ftVar.w2.f();
                i2 = 2131752273;
            }
            str = qo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i9 == 23) {
            if (e1) {
                f = ftVar.p2.f();
                i = 2131749058;
            } else {
                f = ftVar.x2.f();
                i = 2131752279;
            }
            str = qo6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(an.X2(str));
        r1();
        hs4 hs4Var = this.J2;
        hs4Var.c(false);
        try {
            hs4Var.performHapticFeedback(3);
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
        String G = qo6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                dfVar.X = an.X2(qo6.a0("RevokeLinkAlertChannel", null, 2131745582, kq7.w1(i).S2 + "/" + yg2.K(chat, false), chat.title));
            } else {
                dfVar.X = an.X2(qo6.a0("RevokeLinkAlert", null, 2131745583, kq7.w1(i).S2 + "/" + yg2.K(chat, false), chat.title));
            }
        } else if (this.p2) {
            dfVar.X = an.X2(qo6.a0("RevokeLinksAlertChannel", null, 2131745579, new Object[0]));
        } else {
            dfVar.X = an.X2(qo6.a0("RevokeLinksAlert", null, 2131745580, new Object[0]));
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131745585, null), new j04(this, arrayList, (byte) 21));
        dfVar.show();
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, this.K0);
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
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(this.I2.id);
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
            long Q1 = kq7.w1(this.a).Q1(user.id);
            if (Q1 <= 0) {
                Q1 = dm3.j(kq7.w1(this.a).T2(user.id));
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
            dl.Z(this.a, arrayList4, 1, new eq3(this, (byte) 23));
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
            upa b = upa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            wpa.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            an.h3(new ug6(this, (byte) 2));
        }
        dismiss();
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.N2 && (u0 = ord.u0(ord.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.N2 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void m1(opc opcVar, boolean z) {
        this.V1 = opcVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(uj1 uj1Var) {
        this.W1 = uj1Var;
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
        e38.f(this.a).b(this, e38.Y2);
        e38.f(this.a).b(this, e38.X2);
        e38.f(this.a).b(this, e38.W2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.Y2);
        e38.f(this.a).n(this, e38.X2);
        e38.f(this.a).n(this, e38.W2);
    }

    public final void p1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        boolean z;
        this.I2 = chat;
        this.P2 = str;
        if (TextUtils.isEmpty(str) && !yg2.y(3, chat)) {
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
        if ((i2 == 11 || i2 == 34) && !kq7.w1(this.a).T3()) {
            if (((arrayList3 != null && !arrayList3.isEmpty()) || (arrayList2 != null && arrayList2.size() >= this.v2.size())) && arrayList3 != null && arrayList2 != null) {
                if ((arrayList3.size() == 1 && arrayList2.size() == 1) || arrayList2.size() >= arrayList3.size()) {
                    yg6 yg6Var = this.y2;
                    if (yg6Var != null && yg6Var.getParent() != null) {
                        ((ViewGroup) this.y2.getParent()).removeView(this.y2);
                    }
                    wb wbVar = this.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) this.F2.getParent()).removeView(this.F2);
                    }
                    oo9 oo9Var = this.m1;
                    if (oo9Var != null) {
                        oo9Var.setPadding(0, 0, 0, 0);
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
        opc opcVar = this.V1;
        if (opcVar != null) {
            i = opcVar.level + 1;
        } else {
            i = 1;
        }
        if (this.b2 == 31) {
            i = 1;
        }
        kq7 w1 = kq7.w1(this.a);
        ft ftVar = w1.r4;
        bq7 bq7Var = w1.K3;
        if (bq7Var != null) {
            i2 = bq7Var.e(e1());
        } else {
            i2 = 0;
        }
        int max2 = Math.max(10, i2);
        bq7 bq7Var2 = w1.L3;
        if (bq7Var2 != null) {
            i3 = bq7Var2.e(e1());
        } else {
            i3 = 0;
        }
        int max3 = Math.max(max2, i3);
        if (e1()) {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(max3, ftVar.q2.f()), ftVar.s2.f()), ftVar.p2.f()), ftVar.t2.f()), ftVar.v2.f());
        } else {
            max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max3, ftVar.m2.f()), ftVar.n2.f()), ftVar.o2.f()), ftVar.w2.f()), ftVar.x2.f()), ftVar.k2.f()), ftVar.l2.f());
        }
        ArrayList arrayList = null;
        while (i <= max) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            kq7 w12 = kq7.w1(this.a);
            ft ftVar2 = w12.r4;
            if (!e1 && i >= ftVar2.l2.f()) {
                arrayList2.add(eh6.a(2131231832, 2131753615));
            }
            eh6 b = eh6.b(2131231829, i, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                eh6 b2 = eh6.b(2131231824, i, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            bq7 bq7Var3 = w12.K3;
            if (bq7Var3 != null) {
                i4 = bq7Var3.a(i, false);
            } else {
                i4 = 0;
            }
            bq7 bq7Var4 = w12.L3;
            if (bq7Var4 != null) {
                i5 = bq7Var4.a(i, e1);
            } else {
                i5 = 0;
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(eh6.b(2131231810, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && i4 > 0) {
                arrayList2.add(eh6.b(2131231818, i4, "BoostFeatureReplyColor"));
            }
            if (!e1 && i >= ftVar2.m2.f()) {
                arrayList2.add(eh6.a(2131231819, 2131753588));
            }
            if (i5 > 0) {
                if (e1) {
                    str2 = "BoostFeatureProfileColorGroup";
                } else {
                    str2 = "BoostFeatureProfileColor";
                }
                arrayList2.add(eh6.b(2131231811, i5, str2));
            }
            if (e1 && i >= ftVar2.u2.f()) {
                arrayList2.add(eh6.a(2131231821, 2131753606));
            }
            if (e1 ? i >= ftVar2.v2.f() : i >= ftVar2.n2.f()) {
                if (e1) {
                    i7 = 2131753592;
                } else {
                    i7 = 2131753593;
                }
                arrayList2.add(eh6.a(2131231812, i7));
            }
            if (e1 && i >= ftVar2.q2.f()) {
                arrayList2.add(eh6.a(2131231835, 2131753583));
            }
            if (e1 ? i >= ftVar2.t2.f() : i >= ftVar2.o2.f()) {
                arrayList2.add(new eh6(2131231828, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i >= ftVar2.s2.f() : i >= ftVar2.w2.f()) {
                if (e1) {
                    str = "BoostFeatureBackgroundGroup";
                } else {
                    str = "BoostFeatureBackground";
                }
                arrayList2.add(eh6.b(2131231836, 8, str));
            }
            if (e1 ? i >= ftVar2.p2.f() : i >= ftVar2.x2.f()) {
                if (e1) {
                    i6 = 2131753607;
                } else {
                    i6 = 2131753608;
                }
                arrayList2.add(eh6.a(2131231814, i6));
            }
            if (!e1 && i >= ftVar2.k2.f()) {
                arrayList2.add(eh6.a(2131231820, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    eh6 eh6Var = (eh6) arrayList.get(i8);
                    eh6 eh6Var2 = (eh6) arrayList2.get(i8);
                    int i9 = eh6Var.e;
                    if (eh6Var2 != null && ((eh6Var.f && i9 > 2) || (eh6Var.a == eh6Var2.a && eh6Var.b == eh6Var2.b && TextUtils.equals(eh6Var.c, eh6Var2.c) && TextUtils.equals(eh6Var.d, eh6Var2.d) && i9 == eh6Var2.e))) {
                    }
                }
                i++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new dh6(i, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i++;
        }
    }

    public final void r1() {
        int i;
        String str = null;
        if (this.d2) {
            this.y2.c(qo6.M0(2131748772, null), false, false);
            return;
        }
        int i2 = this.b2;
        if (i2 != 19 && i2 != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i2 != 11 && i2 != 34) {
                if (hashSet.size() > 0) {
                    if (i2 == 2) {
                        str = qo6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i2 == 5) {
                        str = qo6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
                yg6 yg6Var = this.y2;
                yg6Var.w = false;
                yg6Var.d(true);
                return;
            }
            yg6 yg6Var2 = this.y2;
            if (yg6Var2.O == null) {
                u23 u23Var = new u23(yg6Var2.getContext(), null);
                yg6Var2.O = u23Var;
                u23Var.setGravity(3);
                u23 u23Var2 = yg6Var2.O;
                int i3 = ord.xi;
                int i4 = ord.Bi;
                t23 t23Var = u23Var2.a;
                t23Var.u = i3;
                t23Var.v = i4;
                t23Var.b = 0.8f;
                yg6Var2.setClipChildren(false);
                yg6Var2.addView(yg6Var2.O, tzg.e(-1, 24, 16));
            }
            if (!this.S1) {
                this.y2.c(qo6.M0(2131751964, null), true, true);
            } else {
                int size = hashSet.size();
                yg6 yg6Var3 = this.y2;
                if (size > 0) {
                    yg6Var3.c(qo6.M0(2131745175, null), true, true);
                } else {
                    yg6Var3.c(qo6.M0(2131754550, null), true, true);
                }
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        uj1 uj1Var = this.W1;
        boolean z = uj1Var.a;
        if ((z || uj1Var.b) && !uj1Var.l && !uj1Var.d) {
            boolean z2 = uj1Var.m;
            yg6 yg6Var4 = this.y2;
            if (z2) {
                yg6Var4.c(qo6.M0(2131747396, null), true, true);
                return;
            }
            yg6Var4.w = false;
            yg6Var4.d(true);
            return;
        }
        z71 z71Var = this.M2;
        if (z) {
            boolean k = jq0.k();
            yg6 yg6Var5 = this.y2;
            if (k) {
                yg6Var5.c(qo6.M0(2131753546, null), true, true);
            } else {
                if (e1()) {
                    i = 2131753580;
                } else {
                    i = 2131753618;
                }
                yg6Var5.c(qo6.M0(i, null), true, true);
            }
            this.A2.i(qo6.M0(2131753619, null), true, true);
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131753580, null), true, true);
            }
        } else if (uj1Var.m) {
            this.A2.i(qo6.M0(2131747396, null), true, true);
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131747396, null), true, true);
            }
            this.y2.c(qo6.M0(2131747396, null), true, true);
        } else if (jq0.k()) {
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131753580, null), true, true);
            }
            this.A2.i(qo6.M0(2131753619, null), true, true);
            this.y2.c(qo6.M0(2131753546, null), true, true);
        } else {
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131747396, null), true, true);
            }
            this.A2.i(qo6.M0(2131747396, null), true, true);
            this.y2.c(qo6.M0(2131747396, null), true, true);
        }
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(qo6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            if (i != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                if (!mfe.h(this.a).p() && !kq7.w1(this.a).T3() && !this.H2) {
                    this.y2.n.setText(qo6.M0(2131748841, null));
                    jh6 jh6Var = this.G2;
                    if (jh6Var != null) {
                        int i2 = jh6Var.b;
                        int i3 = i2 + 1;
                        int i4 = jh6Var.c;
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
                        yg6 yg6Var = this.y2;
                        yg6Var.J.p = null;
                        yg6Var.L.setVisibility(8);
                        return;
                    }
                    yg6 yg6Var2 = this.y2;
                    yg6Var2.J.p = null;
                    yg6Var2.L.setVisibility(8);
                    return;
                }
                this.y2.n.setText(qo6.M0(2131747396, null));
                yg6 yg6Var3 = this.y2;
                yg6Var3.J.p = null;
                yg6Var3.L.setVisibility(8);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new hr2(2131232119, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        boolean k = jq0.k();
        yg6 yg6Var4 = this.y2;
        int i5 = 2131753618;
        if (k) {
            l19 l19Var = yg6Var4.n;
            uj1 uj1Var = this.W1;
            if (uj1Var != null && uj1Var.d) {
                M0 = qo6.M0(2131753546, null);
            } else {
                if (e1()) {
                    i5 = 2131753580;
                }
                M0 = qo6.M0(i5, null);
            }
            l19Var.setText(M0);
            uj1 uj1Var2 = this.W1;
            if (uj1Var2 != null && uj1Var2.m) {
                this.y2.n.setText(qo6.M0(2131747396, null));
                return;
            }
            return;
        }
        l19 l19Var2 = yg6Var4.n;
        if (e1()) {
            i5 = 2131753580;
        }
        l19Var2.setText(qo6.M0(i5, null));
    }

    public final void t1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh6.t1():void");
    }
}
