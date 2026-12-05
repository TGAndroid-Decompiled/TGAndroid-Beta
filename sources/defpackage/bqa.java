package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public abstract class bqa extends FrameLayout implements evb, nt7, ih3, nd9 {
    public static final int[] v2 = {0, 1, 2, 4};
    public static final wh3 w2 = new wh3((byte) 3);
    public static final int x2 = pl.M(7.0f);
    public static final int y2 = pl.M(7.0f) + pl.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final vn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final ee0 G0;
    public final roa G1;
    public final a H;
    public final ArrayList H0;
    public ok5 H1;
    public final nsa I;
    public final ArrayList I0;
    public final hvb I1;
    public final usa J;
    public final ArrayList J0;
    public final h35 J1;
    public final joa K;
    public final ArrayList K0;
    public final ofa K1;
    public final vpa L;
    public final zna L0;
    public boolean L1;
    public final ppa M;
    public final wna M0;
    public final co M1;
    public final opa N;
    public final em1 N0;
    public ArrayList N1;
    public final opa O;
    public AnimatorSet O0;
    public a69 O1;
    public final opa P;
    public final cma P0;
    public final qsa P1;
    public final kpa Q;
    public final ArrayList Q0;
    public int Q1;
    public final soa R;
    public float R0;
    public boolean R1;
    public final qoa S;
    public final ul3 S0;
    public int S1;
    public final ooa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final mpa U;
    public final vna U0;
    public final SparseArray U1;
    public final npa V;
    public final int V0;
    public long V1;
    public final koa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final goa Y1;
    public nb9 Z0;
    public fdb Z1;
    public boolean a;
    public final zma a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final ana b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final dna c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final poa d0;
    public int d1;
    public int d2;
    public int e;
    public final ty5 e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public final moa f0;
    public long f1;
    public int f2;
    public final ypa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final xma h0;
    public TLRPC.UserFull h1;
    public int h2;
    public final ypa i0;
    public AnimatorSet i1;
    public int i2;
    public final yoa j0;
    public boolean j1;
    public n25 j2;
    public final yoa k0;
    public boolean k1;
    public float k2;
    public final yoa l0;
    public boolean l1;
    public final RectF l2;
    public final voa m0;
    public final long m1;
    public Runnable m2;
    public float n;
    public final xoa[] n0;
    public boolean n1;
    public int n2;
    public final s7 o0;
    public boolean o1;
    public final HashMap o2;
    public final s7 p0;
    public final int[] p1;
    public final HashMap p2;
    public final s7 q0;
    public float q1;
    public int q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public int r2;
    public int s;
    public float s0;
    public int s1;
    public boolean s2;
    public final TextView t0;
    public int t1;
    public int t2;
    public final ImageView u0;
    public final jna u1;
    public int u2;
    public final x89 v0;
    public float v1;
    public int w;
    public final s7 w0;
    public final qpa[] w1;
    public int x;
    public final s7 x0;
    public final tpa x1;
    public final Rect y;
    public final s7 y0;
    public final e y1;
    public final s7 z0;
    public int z1;

    public bqa(Context context, long j, tpa tpaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, roa roaVar, int i4, hvb hvbVar, jm0 jm0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        nsa nsaVar;
        boolean z;
        jm0 jm0Var2;
        boolean z2;
        ?? r14;
        bqa bqaVar;
        boolean z3;
        xoa xoaVar;
        fna fnaVar;
        dd9 dd9Var;
        s7 a;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        TL_bots.BotInfo botInfo;
        bqa bqaVar2 = this;
        Context context2 = context;
        TLRPC.ChatFull chatFull2 = chatFull;
        hvb hvbVar2 = hvbVar;
        bqaVar2.y = new Rect();
        bqaVar2.n0 = new xoa[2];
        bqaVar2.H0 = new ArrayList(10);
        bqaVar2.I0 = new ArrayList(10);
        bqaVar2.J0 = new ArrayList(10);
        bqaVar2.K0 = new ArrayList(10);
        bqaVar2.P0 = new cma(bqaVar2, (byte) 14);
        bqaVar2.Q0 = new ArrayList();
        bqaVar2.W0 = new Paint();
        bqaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        bqaVar2.n1 = false;
        bqaVar2.o1 = false;
        bqaVar2.p1 = new int[]{3, 3};
        bqaVar2.u1 = new jna(bqaVar2);
        bqaVar2.v1 = -5.0f;
        bqaVar2.w1 = new qpa[9];
        bqaVar2.M1 = new co((byte) 0);
        bqaVar2.U1 = new SparseArray();
        bqaVar2.X1 = -1;
        bqaVar2.Y1 = new goa(bqaVar2);
        bqaVar2.a2 = 0.0f;
        bqaVar2.i2 = Integer.MAX_VALUE;
        bqaVar2.l2 = new RectF();
        bqaVar2.n2 = -1;
        bqaVar2.o2 = new HashMap();
        bqaVar2.p2 = new HashMap();
        bqaVar2.s2 = true;
        h35 h35Var = new h35();
        bqaVar2.J1 = h35Var;
        h35Var.a(bqaVar2.e0(lvb.d6));
        jm0 jm0Var3 = jm0Var == null ? new jm0(h35Var, h35Var, h35Var) : jm0Var;
        bqaVar2.F = i4;
        bqaVar2.I1 = hvbVar2;
        vn4 vn4Var = new vn4(context2);
        bqaVar2.E = vn4Var;
        vn4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        bqaVar2.x1 = tpaVar;
        bqaVar2.G1 = roaVar;
        int[] iArr = tpaVar.c;
        long j2 = tpaVar.s;
        bqaVar2.G = j2;
        int i10 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i10 == 0 ? i : 0, iArr[7], iArr[8]};
        bqaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                bqaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                bqaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || bqaVar2.w0()))) {
                bqaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                bqaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i11 = iArr2[1];
                    i5 = -1;
                    if (i11 == -1 || i11 > 0) {
                        bqaVar2.b1 = 1;
                    }
                } else {
                    i5 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i9 = iArr2[5]) == i5 || i9 > 0)) {
                    bqaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i8 = iArr2[3]) == i5 || i8 > 0)) {
                    bqaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i7 = iArr2[4]) == i5 || i7 > 0)) {
                    bqaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i6 = iArr2[2]) == i5 || i6 > 0)) {
                    bqaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || bqaVar2.w0())) {
                    bqaVar2.b1 = bqaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i12 = -1;
                    if (i2 != -1 && i10 == 0) {
                        bqaVar2.b1 = i2;
                    } else {
                        int i13 = 0;
                        while (true) {
                            int[] iArr3 = bqaVar2.a1;
                            if (i13 >= iArr3.length) {
                                break;
                            }
                            int i14 = iArr3[i13];
                            if (i14 == i12 || i14 > 0) {
                                break;
                            }
                            i13++;
                            i12 = -1;
                        }
                        bqaVar2.b1 = i13;
                    }
                } else {
                    bqaVar2.b1 = 14;
                }
            }
        } else {
            bqaVar2.b1 = i2;
        }
        bqaVar2.X0(i2);
        bqaVar2.g1 = chatFull2;
        bqaVar2.h1 = userFull;
        if (chatFull2 != null) {
            bqaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        bqaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            qpa[] qpaVarArr = bqaVar2.w1;
            if (i15 >= qpaVarArr.length) {
                break;
            }
            qpaVarArr[i15] = new qpa();
            bqaVar2.w1[i15].j[0] = uh3.B(bqaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            bqaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            bqaVar2.L(i15);
            if (bqaVar2.f1 != 0 && bqaVar2.g1 != null && bqaVar2.w1[i15].b[1].size() == 0) {
                qpa qpaVar = bqaVar2.w1[i15];
                qpaVar.j[1] = bqaVar2.g1.migrated_from_max_id;
                qpaVar.i[1] = false;
            }
            i15++;
        }
        bqaVar2.y1 = eVar;
        bqaVar2.H = eVar.getActionBar();
        bqaVar2.I = eVar.getSimpleActionBar();
        bqaVar2.p1[0] = bqaVar2.d1() <= 0 ? tla.o1 : bqaVar2.d1();
        bqaVar2.p1[1] = bqaVar2.d1() <= 0 ? tla.p1 : bqaVar2.d1();
        rt7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar = new ofa(notificationCenter, bqaVar2);
        ofaVar.b(rt7.X);
        ofaVar.b(rt7.v);
        ofaVar.b(1);
        ofaVar.b(rt7.J);
        ofaVar.b(rt7.h2);
        ofaVar.b(rt7.i2);
        ofaVar.b(rt7.j2);
        ofaVar.b(rt7.C5);
        ofaVar.b(rt7.A5);
        ofaVar.b(rt7.i3);
        ofaVar.b(rt7.j3);
        ofaVar.b(rt7.r);
        ofaVar.b(rt7.J3);
        ofaVar.b(rt7.a4);
        ofaVar.b(rt7.h1);
        bqaVar2.K1 = ofaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                una unaVar = new una(bqaVar2, context2);
                unaVar.U.c();
                bqaVar2.J0.add(unaVar);
            }
        }
        bqaVar2.V0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        bqaVar2.Y0 = false;
        bqaVar2.Z0 = null;
        wna wnaVar = bqaVar2.M0;
        if (wnaVar != null) {
            wnaVar.g(false);
        }
        bqaVar2.X0 = false;
        Drawable drawable = context2.getResources().getDrawable(2131232559);
        bqaVar2.B0 = drawable;
        jwb.x(bqaVar2, drawable, lvb.b7, hvbVar2, PorterDuff.Mode.MULTIPLY);
        zna znaVar = bqaVar2.L0;
        int currentTabId = znaVar != null ? znaVar.getCurrentTabId() : i2;
        zna znaVar2 = new zna(bqaVar2, context2, bqaVar2.I1);
        int i17 = bqaVar2.b1;
        if (i17 != -1) {
            znaVar2.setInitialTabId(i17);
            bqaVar2.b1 = -1;
        }
        znaVar2.c0 = (short) 320;
        int i18 = lvb.wi;
        int i19 = lvb.vi;
        znaVar2.M = i18;
        znaVar2.N = i19;
        znaVar2.updateColors();
        znaVar2.setUseMinimalWidth(true);
        znaVar2.setDelegate(new boa(bqaVar2));
        bqaVar2.L0 = znaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            bqaVar2.c1[i20].clear();
        }
        bqaVar2.d1 = 0;
        bqaVar2.Q0.clear();
        mpa mpaVar = bqaVar2.U;
        if (mpaVar != null) {
            mpaVar.x.clear();
        }
        if (bqaVar2 instanceof ui5) {
            f = 10.0f;
        } else {
            nsa nsaVar2 = bqaVar2.I;
            if (nsaVar2 != null) {
                tsa D = nsaVar2.D();
                a = D.a(0, 2131232510);
                if (!bqaVar2.n0() && !bqaVar2.u0()) {
                    usa a2 = D.a(0, 2131231250);
                    bqaVar2.J = a2;
                    a2.setContentDescription(ag6.L0(2131754834));
                    a2.Y(false, false);
                }
                f = 10.0f;
            } else {
                r6 w = bqaVar2.H.w();
                w.addOnLayoutChangeListener(new aoa(bqaVar2));
                f = 10.0f;
                if (bqaVar2.m1 == bqaVar2.y1.getUserConfig().e() && (bqaVar2.y1 instanceof pq6) && bqaVar2.s()) {
                    bqaVar2.p0 = w.a(11, 2131232510);
                }
                a = w.a(0, 0);
            }
            s7 K = a.M().K(new hoa(bqaVar2));
            bqaVar2.q0 = K;
            wna wnaVar2 = bqaVar2.M0;
            K.setSearchFieldHint(ag6.L0((wnaVar2 != null && wnaVar2.a() && bqaVar2.getSelectedTab() == 11) ? 2131745540 : 2131745508));
            K.setContentDescription(ag6.M0(2131745508, "Search"));
            if (bqaVar2.I != null) {
                ((usa) K).Y(false, false);
            } else {
                K.setTranslationY(pl.M(f));
                bqaVar2.setSearchItemVisibility(bqaVar2.w0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        bqaVar2.u0 = imageView;
        imageView.setContentDescription(ag6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(pl.M(f));
        imageView.setVisibility(4);
        if (bqaVar2.I != null || bqaVar2.n0() || bqaVar2.u0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            bqaVar2.H.addView(imageView, j0f.e(48, 56, 85));
            ?? imageView2 = new ImageView(context2);
            bqaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            jwb.s(imageView2, lvb.y8, hvbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            bqaVar2.H.addView(imageView2, j0f.e(48, 56, 85));
        }
        imageView.setOnClickListener(new bma(bqaVar2, (byte) 0));
        usa usaVar = bqaVar2.J;
        if (usaVar != null) {
            usaVar.setOnClickListener(new bma(bqaVar2, (byte) 1));
        }
        s7 s7Var = bqaVar2.q0;
        if (s7Var != null && bqaVar2.I == null) {
            EditTextBoldCursor searchField = s7Var.getSearchField();
            int i21 = lvb.G6;
            jwb.X(searchField, i21, hvbVar2);
            jwb.D(searchField, lvb.Jj, hvbVar2);
            jwb.v(searchField, i21, hvbVar2);
        }
        bqaVar2.A0 = (byte) 0;
        ?? linearLayout = new LinearLayout(context2);
        bqaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context2);
        bqaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        ee0 ee0Var = new ee0(true);
        bqaVar2.G0 = ee0Var;
        imageView3.setImageDrawable(ee0Var);
        int i22 = lvb.y8;
        ee0Var.a(bqaVar2.e0(i22));
        int i23 = lvb.z8;
        jwb.R(imageView3, lvb.e0(bqaVar2.e0(i23), 1), null, jwb.M(i23), hvbVar2);
        imageView3.setContentDescription(ag6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        bqaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new bma(bqaVar2, (byte) 2));
        NumberTextView numberTextView = new NumberTextView(context2);
        bqaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(pl.o());
        numberTextView.setTextColor(bqaVar2.e0(i22));
        linearLayout.addView(numberTextView, j0f.m(1.0f, 0, -1, 18, 0, 0));
        bqaVar2.Q0.add(numberTextView);
        if (!uh3.B(bqaVar2.m1)) {
            if (!bqaVar2.w0()) {
                bqaVar2.x0 = bqaVar2.G(context2, 102, 2131232232, ag6.L0(2131754873));
                bqaVar2.w0 = bqaVar2.G(context2, 100, 2131232173, ag6.L0(2131750539));
            }
            s7 G = bqaVar2.G(context2, 103, 2131232301, ag6.L0(2131746919));
            bqaVar2.y0 = G;
            G.setVisibility(8);
            s7 G2 = bqaVar2.G(context2, 104, 2131232421, ag6.L0(2131743440));
            bqaVar2.z0 = G2;
            G2.setVisibility(8);
            bqaVar2.J1();
        }
        bqaVar2.o0 = bqaVar2.G(context2, 101, 2131232116, ag6.M0(2131751555, "Delete"));
        bqaVar2.K = new joa(bqaVar2, context2);
        bqaVar2.L = new vpa(bqaVar2, context2);
        bqaVar2.N = new opa(bqaVar2, context2, 1);
        bqaVar2.O = new opa(bqaVar2, context2, 2);
        bqaVar2.P = new opa(bqaVar2, context2, 4);
        bqaVar2.Q = new kpa(bqaVar2, context2, bqaVar2.y1.getCurrentAccount(), bqaVar2.y1.getResourceProvider());
        bqaVar2.R = new soa(bqaVar2, context2);
        bqaVar2.j0 = new yoa(bqaVar2, context2, 1);
        bqaVar2.k0 = new yoa(bqaVar2, context2, 4);
        bqaVar2.l0 = new yoa(bqaVar2, context2, 3);
        bqaVar2.m0 = new voa(bqaVar2, context2);
        bqaVar2.S = new qoa(bqaVar2, context2);
        bqaVar2.T = new ooa(bqaVar2, context2);
        bqaVar2.U = new mpa(bqaVar2, context2);
        bqaVar2.V = new npa(bqaVar2, context2);
        if (!bqaVar2.w0() && !bqaVar2.k0() && bqaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", bqaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            koa koaVar = new koa(bqaVar2, context2, bqaVar2.y1.getParentLayout(), bundle);
            bqaVar2.W = koaVar;
            long j4 = bqaVar2.m1;
            iw1 iw1Var = koaVar.a;
            iw1Var.s4 = j4;
            iw1Var.pb = true;
            koaVar.setClipToOutline(true);
            koaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        poa poaVar = new poa(bqaVar2, context2);
        bqaVar2.d0 = poaVar;
        if (bqaVar2.G == 0) {
            poaVar.e = arrayList;
            poaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        bqaVar2.f0 = new moa(bqaVar2, context2);
        bqaVar2.e0 = new ty5(new noa(bqaVar2));
        bqaVar2.g0 = new ypa(bqaVar2, context2, false);
        bqaVar2.h0 = new xma(bqaVar2, context2);
        bqaVar2.i0 = new ypa(bqaVar2, context2, true);
        bqaVar2.M = new ppa(bqaVar2, context2);
        boolean o0 = bqaVar2.o0();
        e eVar2 = bqaVar2.y1;
        if (o0) {
            bqaVar2.a0 = new zma(bqaVar2, context2, eVar2, bqaVar2.m1);
        } else if ((eVar2 instanceof ProfileActivity) && (nsaVar = bqaVar2.I) != null) {
            qsa C = nsaVar.C(1592593678, ag6.L0(2131745618), null, null);
            bqaVar2.P1 = C;
            C.a(true, false);
            C.c(false, false);
        }
        if ((bqaVar2.y1 instanceof ProfileActivity) && bqaVar2.t0 == null && bqaVar2.P1 == null && bqaVar2.H != null) {
            TextView textView = new TextView(context2);
            bqaVar2.t0 = textView;
            textView.setText(ag6.L0(2131745618).toUpperCase());
            textView.setTypeface(pl.o());
            int i24 = lvb.Fi;
            jwb.X(textView, i24, hvbVar2);
            z = true;
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            jwb.R(textView, lvb.e0(lvb.p1(0.15f, bqaVar2.e0(i24)), 3), null, jwb.K(0.15f, i24), hvbVar2);
            textView.setPadding(pl.M(19.0f), 0, pl.M(19.0f), 0);
            bqaVar2.H.addView(textView, j0f.e(-2, 56, 85));
            textView.setOnClickListener(new bma(bqaVar2, (byte) 3));
            textView.setVisibility(8);
            textView.setAlpha(0.0f);
            textView.setScaleX(0.4f);
            textView.setScaleY(0.4f);
        } else {
            z = true;
        }
        if (bqaVar2.y1 instanceof ProfileActivity) {
            e eVar3 = bqaVar2.y1;
            jm0Var2 = jm0Var3;
            boolean z4 = z;
            ana anaVar = new ana(bqaVar2, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) bqaVar2.y1).a(), hvbVar2, jm0Var2);
            hvbVar2 = hvbVar2;
            bqaVar2.b0 = anaVar;
            bqaVar2.K1();
            bqaVar2.c0 = new dna(bqaVar2, context2, bqaVar2.getStoriesController().A(bqaVar2.m1, z4), new cna(bqaVar2, context2, eVar, hvbVar2));
            z2 = z4;
        } else {
            jm0Var2 = jm0Var3;
            z2 = z;
        }
        bqaVar2.setWillNotDraw(false);
        int i25 = 0;
        int i26 = 0;
        int i27 = -1;
        ?? r15 = z2;
        while (true) {
            xoa[] xoaVarArr = bqaVar2.n0;
            if (i25 >= xoaVarArr.length) {
                break;
            }
            if (i25 == 0 && (xoaVar = xoaVarArr[i25]) != null && (fnaVar = xoaVar.x) != null) {
                i27 = fnaVar.K0();
                if (i27 == bqaVar2.n0[i25].x.A() - r15 || (dd9Var = (dd9) bqaVar2.n0[i25].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = dd9Var.a.getTop();
                }
            }
            ena enaVar = new ena(bqaVar2, context2);
            bqaVar2.addView(enaVar, j0f.d(-1, -1.0f, 51, 0.0f, bqaVar2.M0(), 0.0f, 0.0f));
            if (i25 == r15) {
                enaVar.setTranslationX(pl.q.x);
            }
            bqaVar2.n0[i25] = enaVar;
            enaVar.O = hvbVar2;
            fna fnaVar2 = new fna(bqaVar2, enaVar);
            enaVar.x = fnaVar2;
            fnaVar2.O = new gna(bqaVar2, enaVar);
            bqaVar2.n0[i25].d = new yd3();
            int i28 = i26;
            bqaVar2.n0[i25].d.n(280L);
            bqaVar2.n0[i25].d.o(j63.h);
            xoa xoaVar2 = bqaVar2.n0[i25];
            xoaVar2.d.m = false;
            context2 = context;
            xoaVar2.h = new hna(bqaVar2, context, hvbVar2, enaVar, fnaVar2);
            bqaVar2.n0[i25].h.setFastScrollEnabled(r15);
            bqaVar2.n0[i25].h.setScrollingTouchSlop(r15);
            bqaVar2.n0[i25].h.setPinnedSectionOffsetY(-pl.M(f2));
            bqaVar2.n0[i25].h.setPadding(0, pl.M(54.0f), 0, 0);
            bqaVar2.n0[i25].h.setItemAnimator(null);
            bqaVar2.n0[i25].h.setClipToPadding(false);
            bqaVar2.n0[i25].h.setSectionsType(2);
            bqaVar2.n0[i25].h.setLayoutManager(fnaVar2);
            xoa xoaVar3 = bqaVar2.n0[i25];
            int i29 = i25;
            xoaVar3.addView(xoaVar3.h, j0f.c(-1.0f, -1));
            bqaVar2.n0[i29].n = new td9(context2);
            xoa xoaVar4 = bqaVar2.n0[i29];
            woa woaVar = xoaVar4.n;
            ina inaVar = new ina(bqaVar2);
            xoaVar4.r = inaVar;
            woaVar.setLayoutManager(inaVar);
            xoa xoaVar5 = bqaVar2.n0[i29];
            xoaVar5.addView(xoaVar5.n, j0f.c(-1.0f, -1));
            bqaVar2.n0[i29].n.setVisibility(8);
            bqaVar2.n0[i29].n.i(new kna(enaVar));
            bqaVar2.n0[i29].h.i(new lna(bqaVar2, enaVar));
            long j5 = j3;
            int i30 = i27;
            bqaVar2.n0[i29].h.setOnItemClickListener(new qp1(bqaVar2, enaVar, context2, j5, hvbVar, (byte) 1));
            bqaVar2.n0[i29].h.setOnScrollListener(new ona(bqaVar2, enaVar, fnaVar2));
            bqaVar2.n0[i29].h.setOnItemLongClickListener(new pna(bqaVar2, enaVar));
            if (i29 == 0 && i30 != -1) {
                fnaVar2.g1(i30, i28);
            }
            xoa xoaVar6 = bqaVar2.n0[i29];
            xoaVar6.y = new qna(context2, xoaVar6.h);
            bqaVar2.n0[i29].y.setVisibility(8);
            xoa xoaVar7 = bqaVar2.n0[i29];
            hna hnaVar = xoaVar7.h;
            qna qnaVar = xoaVar7.y;
            FrameLayout.LayoutParams c = j0f.c(-1.0f, -1);
            k66 k66Var = hnaVar.c1;
            if (k66Var == null) {
                k66Var = new k66((byte) 17, hnaVar.getContext(), hnaVar);
                hnaVar.c1 = k66Var;
            }
            k66Var.addView(qnaVar, c);
            bqaVar2.n0[i29].s = new rna(bqaVar2, context2, enaVar);
            rna rnaVar = bqaVar2.n0[i29].s;
            rnaVar.x = false;
            rnaVar.setClipToOutline(true);
            bqaVar2.n0[i29].s.setOutlineProvider(new ViewOutlineProvider());
            if (i29 != 0) {
                bqaVar2.n0[i29].setVisibility(8);
            }
            xoa xoaVar8 = bqaVar2.n0[i29];
            xoaVar8.w = new tna(bqaVar2, context2, xoaVar8.s);
            bqaVar2.n0[i29].w.d(8, false);
            bqaVar2.n0[i29].w.setAnimateLayoutChange(true);
            xoa xoaVar9 = bqaVar2.n0[i29];
            xoaVar9.addView(xoaVar9.w, j0f.c(-1.0f, -1));
            bqaVar2.n0[i29].w.setOnTouchListener(new d12((byte) 25));
            bqaVar2.n0[i29].w.e(true, false);
            bqaVar2.n0[i29].w.d.setText(ag6.M0(2131747845, "NoResult"));
            bqaVar2.n0[i29].w.f.setVisibility(8);
            bqaVar2.n0[i29].w.e.setText(ag6.L0(2131745479));
            bqaVar2.n0[i29].w.f.setVisibility(8);
            xoa xoaVar10 = bqaVar2.n0[i29];
            xoaVar10.w.addView(xoaVar10.s, j0f.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            xoa xoaVar11 = bqaVar2.n0[i29];
            xoaVar11.h.setEmptyView(xoaVar11.w);
            bqaVar2.n0[i29].h.v1(0, true);
            xoa[] xoaVarArr2 = bqaVar2.n0;
            xoa xoaVar12 = xoaVarArr2[i29];
            xoaVar12.E = new p07(xoaVar12.h, xoaVarArr2[i29].x);
            i25 = i29 + 1;
            hvbVar2 = hvbVar;
            i27 = i30;
            i26 = i28;
            r15 = 1;
            j3 = j;
        }
        dna dnaVar = bqaVar2.c0;
        if (dnaVar != null) {
            bqaVar2.addView(dnaVar, j0f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        em1 em1Var = new em1(context2);
        bqaVar2.N0 = em1Var;
        em1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        em1Var.setAlpha(0.0f);
        int i31 = lvb.nd;
        int i32 = lvb.be;
        em1Var.U0 = i31;
        em1Var.V0 = i32;
        em1Var.setTranslationY(-pl.M(48.0f));
        bqaVar2.addView(em1Var, j0f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (xoa xoaVar13 : bqaVar2.n0) {
            ad9 fastScroll = xoaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(jm0Var2, bqaVar2.I != null ? x1e.l(hvbVar) : x1e.n(hvbVar));
            }
        }
        if (bqaVar2.I()) {
            r14 = 0;
            bqaVar = bqaVar2;
        } else {
            mm0 l = bqaVar2.I != null ? x1e.l(hvbVar) : x1e.n(hvbVar);
            ?? ul3Var = new ul3(context2);
            bqaVar2.S0 = ul3Var;
            int M = pl.M(11.0f);
            int i33 = y2;
            ul3Var.setPadding(M, i33, pl.M(11.0f), i33);
            hm0 b = jm0Var2.b(ul3Var, l);
            b.s(pl.M(24.0f));
            b.r(pl.M(7.0f));
            ul3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context2);
            bqaVar2.T0 = frameLayout;
            ul3Var.addView(frameLayout);
            ul3Var.j(frameLayout, true, false);
            ul3Var.setOnAnimatedHeightChangedListener(new cma(bqaVar2, (byte) 0));
            vna vnaVar = new vna(bqaVar2, context2, eVar, this, hvbVar);
            bqaVar2.U0 = vnaVar;
            frameLayout.addView(vnaVar);
            ul3Var.setCallFragmentContextView(vnaVar);
            bqaVar2.addView((View) ul3Var, j0f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            vnaVar.setDelegate(new dma(bqaVar2));
            hm0 b2 = jm0Var2.b(bqaVar2.L0, l);
            xq8.r(b2, pl.M(18.0f), 6.666f);
            bqaVar2.L0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
            bqaVar2.L0.setClipToPadding(false);
            bqaVar2.L0.setBackground(null);
            bqaVar2.L0.setBlurredBackground(b2);
            bqaVar2.L0.setOpen(false);
            bqaVar2.addView(bqaVar2.L0, j0f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = bqaVar2.getContext();
            e eVar4 = bqaVar2.y1;
            wna wnaVar3 = new wna(bqaVar2, context3, eVar4, eVar4.getCurrentAccount(), bqaVar2.k0() ? 0L : bqaVar2.m1, hvbVar);
            bqa bqaVar3 = bqaVar2;
            bqaVar3.M0 = wnaVar3;
            wnaVar3.d(jm0Var2, l);
            wnaVar3.setShown(0.0f);
            bqaVar3.addView(wnaVar3, j0f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (bqaVar3.I == null) {
                hm0 b3 = jm0Var2.b(bqaVar3.E0, l);
                xq8.r(b3, pl.M(18.0f), 6.666f);
                bqaVar3.E0.setBackground(b3);
                z3 = false;
                bqaVar3.E0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                bqaVar3.addView(bqaVar3.E0, j0f.e(-1, 50, 51));
            } else {
                z3 = false;
            }
            bqaVar3.p();
            bqaVar = bqaVar3;
            r14 = z3;
        }
        bqaVar.S1(r14);
        bqaVar.E1(r14);
        bqaVar.C(r14, r14);
        if (bqaVar.a1[r14] >= 0) {
            bqaVar.K0(r14);
        }
        dna dnaVar2 = bqaVar.c0;
        if (dnaVar2 == null || i3 <= 0) {
            return;
        }
        dnaVar2.setInitialTabId(i3);
    }

    public static ki H(int i, long j, hvb hvbVar, Context context) {
        ki kiVar = new ki(context, hvbVar);
        ImageView imageView = (ImageView) kiVar.d;
        TextView textView = (TextView) kiVar.c;
        if (i == 0) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747874, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747876, null));
            return kiVar;
        } else if (i == 1) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747835, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747836, null));
            return kiVar;
        } else if (i == 2) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747830, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747831, null));
            return kiVar;
        } else if (i == 3) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747832, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747833, null));
            return kiVar;
        } else if (i == 4) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747837, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747838, null));
            return kiVar;
        } else if (i == 5) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747834, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747886, null));
            return kiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ag6.M0(2131747884, null));
            return kiVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return kiVar;
        }
    }

    public static int S(View view) {
        if (view instanceof fqa) {
            return ((fqa) view).getMessageId();
        }
        if (view instanceof vla) {
            return ((vla) view).getMessage().f1();
        }
        if (view instanceof qla) {
            return ((qla) view).getMessage().f1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 8) {
                                    if (i != 14) {
                                        return null;
                                    }
                                    return new TLRPC.TL_profileTabGifts();
                                }
                                return new TLRPC.TL_profileTabPosts();
                            }
                            return new TLRPC.TL_profileTabGifs();
                        }
                        return new TLRPC.TL_profileTabMusic();
                    }
                    return new TLRPC.TL_profileTabLinks();
                }
                return new TLRPC.TL_profileTabVoice();
            }
            return new TLRPC.TL_profileTabFiles();
        }
        return new TLRPC.TL_profileTabMedia();
    }

    public static mdb b(bqa bqaVar) {
        return bqaVar.getStoriesController();
    }

    public static int b0(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifs) {
            return 5;
        }
        return -1;
    }

    public long getPlaylistTopicId() {
        if (ne2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private ypa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public mdb getStoriesController() {
        return kh7.s1(this.y1.getCurrentAccount()).O1();
    }

    public static boolean m0(int i) {
        if (i != 8 && i != 9 && !x0(i)) {
            return false;
        }
        return true;
    }

    public static void o1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static void q1(xoa xoaVar, qpa[] qpaVarArr, boolean z) {
        r3a r3aVar;
        if (z) {
            if (tla.q1 > 0 && xoaVar.G == null && !xoaVar.I && xoaVar.h.getFastScroll() != null && xoaVar.h.getFastScroll().b0 && xoaVar.h.getFastScroll().getVisibility() == 0 && qpaVarArr[0].e() >= 50) {
                int i = tla.q1;
                int i2 = i - 1;
                if (i != i2) {
                    tla.q1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", tla.q1).apply();
                }
                xoaVar.I = true;
                Context context = xoaVar.getContext();
                yx8 yx8Var = new yx8(context, (byte) 7);
                TextView textView = new TextView(context);
                tg4.v(14.0f, 2131745080, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = lvb.gg;
                jwb.X(textView, i3, null);
                int M = pl.M(6.0f);
                int i4 = lvb.hg;
                ShapeDrawable b0 = lvb.b0(M, lvb.w0(null, i4, false));
                fwb M2 = jwb.M(i4);
                yx8Var.setBackground(b0);
                jwb.j(yx8Var, b0, M2, null, null);
                yx8Var.addView(textView, j0f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(mo2.o(lvb.w0(null, i3, false), 76));
                paint2.setColor(lvb.w0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, pl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                yx8Var.addView((View) view, j0f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                xoaVar.G = yx8Var;
                xoaVar.addView(yx8Var, j0f.c(-2.0f, -2));
                xoaVar.G.setAlpha(0.0f);
                xoaVar.G.setScaleX(0.8f);
                xoaVar.G.setScaleY(0.8f);
                xoaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                xoaVar.invalidate();
                r3a r3aVar2 = new r3a(xoaVar, yx8Var, (byte) 18);
                xoaVar.H = r3aVar2;
                pl.f3(r3aVar2, 4000L);
            }
        } else if (xoaVar.G != null && (r3aVar = xoaVar.H) != null) {
            pl.r(r3aVar);
            xoaVar.H.run();
            xoaVar.H = null;
            xoaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        nsa nsaVar = this.I;
        if (nsaVar != null) {
            nsaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(woa woaVar) {
        if (this.e2 && woaVar != null) {
            woaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) woaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.g2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.h2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.h2;
                    woaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        qsa qsaVar = this.P1;
        if (qsaVar != null) {
            qsaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        ViewPropertyAnimator animate = textView.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.4f;
        }
        scaleX.scaleY(f3).withEndAction(new mma(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        s7 s7Var = this.q0;
        if (s7Var == null) {
            return;
        }
        if (this.I != null) {
            C(true, true);
        } else {
            s7Var.setVisibility(i);
        }
    }

    public static boolean x0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final void A(defpackage.xoa r34, defpackage.td9 r35, defpackage.g96 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.A(xoa, td9, g96):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new sma(this, (byte) 0));
    }

    public final ypa A1(int i) {
        aqa z1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (x0(i) && (z1 = z1(i)) != null) {
            return z1.c;
        }
        return null;
    }

    public final boolean B(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, gdb gdbVar) {
        getStoriesController().b(gdbVar.a, this.m1, storyItem);
        pl.f3(new r3a(this, gdbVar, (byte) 20), 100L);
    }

    public final ypa B1(int i) {
        aqa z1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!x0(i) || (z1 = z1(i)) == null) {
            return null;
        }
        return z1.d;
    }

    public final void C(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.s2 && !s0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            s7 s7Var = this.q0;
            if (s7Var != null) {
                if (z3 && s() && (t0(closestTab) || (closestTab == 11 && k0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((usa) s7Var).Y(z4, z);
            }
            usa usaVar = this.J;
            if (usaVar != null) {
                if (z3 && s() && !n0() && h0(closestTab)) {
                    z5 = true;
                }
                usaVar.Y(z5, z2);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new xx9(this, storyItem, (byte) 7));
    }

    public final int C1(yd9 yd9Var) {
        if (yd9Var == this.f0) {
            return 8;
        }
        if (yd9Var == this.h0) {
            return 9;
        }
        for (aqa aqaVar : this.o2.values()) {
            if (aqaVar.c == yd9Var) {
                return aqaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        char c;
        char c2;
        float abs;
        View childAt;
        int S;
        float f;
        float measuredWidth;
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[0];
        if (xoaVar != null && xoaVarArr[1] != null) {
            float f2 = 0.0f;
            dna dnaVar = this.c0;
            if (dnaVar != null) {
                if (m0(xoaVar.F) && xoaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (xoaVarArr[1].getVisibility() == 0) {
                    if (m0(xoaVarArr[1].F) && xoaVarArr[1].F != 9) {
                        c2 = 1;
                    } else {
                        c2 = 0;
                    }
                } else {
                    c2 = c;
                }
                if (c == c2) {
                    if (c != 0) {
                        measuredWidth = 0.0f;
                        abs = 1.0f;
                    } else {
                        measuredWidth = xoaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    dnaVar.setTranslationX(measuredWidth);
                } else {
                    dnaVar.setTranslationX(xoaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(dnaVar.getTranslationX()) / dnaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < xoaVarArr.length; i++) {
                    if (xoaVarArr[i].getVisibility() == 0) {
                        hna hnaVar = xoaVarArr[i].h;
                        if (hnaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = hnaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - hnaVar.getPaddingTop();
                        } else if (hnaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -pl.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (xoaVarArr[i].getTranslationX() / xoaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / pl.O(48.0f)));
                float T1 = pl.T1(0.9f, 1.0f, l);
                dnaVar.setAlpha(l);
                dnaVar.setScaleX(T1);
                dnaVar.setScaleY(T1);
                dnaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            ul3 ul3Var = this.S0;
            if (ul3Var != null) {
                ul3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, ny5 ny5Var, gdb gdbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(gdbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(gdbVar.a, j, storyItem);
            a0 = ag6.a0(null, null, 2131744329, gdbVar.b);
        } else {
            mdb storiesController = getStoriesController();
            int i = gdbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ag6.a0(null, null, 2131744089, gdbVar.b);
        }
        c41.b0(this.y1).Q(2131623990, 36, pl.U2(a0)).j();
        ny5Var.v();
    }

    public final int D1(yd9 yd9Var) {
        if (yd9Var == this.g0) {
            return 8;
        }
        if (yd9Var == this.i0) {
            return 9;
        }
        for (aqa aqaVar : this.o2.values()) {
            if (aqaVar.d == yd9Var) {
                return aqaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        xoa[] xoaVarArr;
        xoa[] xoaVarArr2;
        s7 s7Var;
        me9 me9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        me9 me9Var2;
        int i;
        int i2;
        boolean z5;
        boolean z6;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z7;
        me9 me9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        me9 me9Var4;
        ana anaVar = this.b0;
        if (anaVar != null) {
            anaVar.j();
        }
        int i13 = 0;
        while (true) {
            xoaVarArr = this.n0;
            if (i13 >= xoaVarArr.length) {
                break;
            }
            xoaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xoaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pl.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        yd9 adapter = xoaVarArr[z ? 1 : 0].h.getAdapter();
        yd9 yd9Var = this.f0;
        ty5 ty5Var = this.e0;
        if (adapter == yd9Var) {
            ty5Var.h(null);
        }
        boolean z12 = this.Y0;
        nsa nsaVar = this.I;
        roa roaVar = this.G1;
        a aVar = this.H;
        String str = "";
        kpa kpaVar = this.Q;
        s7 s7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            xoa xoaVar = xoaVarArr[z ? 1 : 0];
            if (xoaVar.f == null) {
                xoaVar.f = new me9();
            }
            xoa xoaVar2 = xoaVarArr[z ? 1 : 0];
            me9 me9Var5 = xoaVar2.f;
            npa npaVar = this.V;
            voa voaVar = this.m0;
            yoa yoaVar = this.k0;
            yoa yoaVar2 = this.l0;
            yoa yoaVar3 = this.j0;
            if (z) {
                int i15 = xoaVar2.F;
                if (i15 != 0) {
                    me9Var4 = me9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || roaVar.Y())) {
                        if (s7Var2 != null) {
                            str = s7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = xoaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (yoaVar3 != null) {
                                yoaVar3.G(str2, false);
                                if (adapter != yoaVar3) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (yoaVar2 != null) {
                                yoaVar2.G(str2, false);
                                if (adapter != yoaVar2) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (yoaVar != null) {
                                yoaVar.G(str2, false);
                                if (adapter != yoaVar) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (voaVar != null) {
                                voaVar.F(str2, false);
                                if (adapter != voaVar) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(voaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (npaVar != null) {
                                npaVar.E(this.Z0, str2);
                                if (adapter != npaVar) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(npaVar);
                                }
                            }
                        } else if (i16 == 15 && kpaVar != null && adapter != kpaVar) {
                            h1(adapter);
                            hna hnaVar = xoaVarArr[z ? 1 : 0].h;
                            kpaVar.r = hnaVar;
                            hnaVar.setAdapter(kpaVar);
                        }
                    }
                }
                this.Y0 = false;
                wna wnaVar = this.M0;
                if (wnaVar != null) {
                    wnaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            me9Var4 = me9Var5;
            if (xoaVar2.h != null) {
                int i17 = xoaVar2.F;
                if (i17 == 1) {
                    if (adapter != yoaVar3) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar3);
                    }
                    yoaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != yoaVar2) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar2);
                    }
                    yoaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != yoaVar) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar);
                    }
                    yoaVar.f();
                } else if (i17 == 7) {
                    if (adapter != voaVar) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(voaVar);
                    }
                    voaVar.f();
                } else if (i17 == 11) {
                    if (adapter != npaVar) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(npaVar);
                    }
                    npaVar.f();
                }
            }
            xoaVarArr2 = xoaVarArr;
            s7Var = s7Var2;
            me9Var3 = me9Var4;
            i3 = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            xoa xoaVar3 = xoaVarArr[z ? 1 : 0];
            if (xoaVar3.e == null) {
                xoaVar3.e = new me9();
            }
            xoa xoaVar4 = xoaVarArr[z ? 1 : 0];
            me9 me9Var6 = xoaVar4.e;
            xoaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = xoaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = pl.M(M0());
            }
            hna hnaVar2 = xoaVarArr[z ? 1 : 0].h;
            int paddingLeft = hnaVar2.getPaddingLeft();
            xoa xoaVar5 = xoaVarArr[z ? 1 : 0];
            xoaVarArr2 = xoaVarArr;
            hna hnaVar3 = xoaVar5.h;
            int V = V(xoaVar5.F);
            hnaVar3.h3 = V;
            int paddingRight = xoaVarArr2[z ? 1 : 0].h.getPaddingRight();
            hna hnaVar4 = xoaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            hnaVar4.i3 = U;
            hnaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = xoaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            yd9 yd9Var2 = this.N;
            qoa qoaVar = this.S;
            mpa mpaVar = this.U;
            View view = this.a0;
            koa koaVar = this.W;
            s7Var = s7Var2;
            qpa[] qpaVarArr = this.w1;
            if (i19 == 0) {
                yd9 yd9Var3 = this.K;
                if (adapter != yd9Var3) {
                    h1(adapter);
                    xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var3);
                }
                int i20 = -pl.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                qpa qpaVar = qpaVarArr[0];
                if (qpaVar.h && !qpaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                xoaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                me9Var = qpaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    qpa qpaVar2 = qpaVarArr[1];
                    if (qpaVar2.h && !qpaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != yd9Var2) {
                        h1(adapter);
                        xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var2);
                    }
                } else if (i19 == 2) {
                    qpa qpaVar3 = qpaVarArr[2];
                    if (qpaVar3.h && !qpaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yd9 yd9Var4 = this.O;
                    if (adapter != yd9Var4) {
                        h1(adapter);
                        xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        yd9 yd9Var5 = this.M;
                        if (adapter != yd9Var5) {
                            h1(adapter);
                            xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var5);
                        }
                    } else if (i19 == 4) {
                        qpa qpaVar4 = qpaVarArr[4];
                        if (qpaVar4.h && !qpaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yd9 yd9Var6 = this.P;
                        if (adapter != yd9Var6) {
                            h1(adapter);
                            xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            yd9 yd9Var7 = this.R;
                            if (adapter != yd9Var7) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != kpaVar) {
                                h1(adapter);
                                hna hnaVar5 = xoaVarArr2[z ? 1 : 0].h;
                                kpaVar.r = hnaVar5;
                                hnaVar5.setAdapter(kpaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != qoaVar) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(qoaVar);
                            }
                        } else if (i19 == 7) {
                            yd9 yd9Var8 = this.d0;
                            if (adapter != yd9Var8) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var8);
                            }
                        } else if (m0(i19)) {
                            yd9 A1 = A1(xoaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                xoaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            xoa xoaVar6 = xoaVarArr2[z ? 1 : 0];
                            if (xoaVar6.F != 9) {
                                ty5Var.h(xoaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = xoaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                yd9 yd9Var9 = this.T;
                                if (adapter != yd9Var9) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != mpaVar) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(mpaVar);
                                    ty5 ty5Var2 = mpaVar.w;
                                    hna hnaVar6 = xoaVarArr2[z ? 1 : 0].h;
                                    mpaVar.s = hnaVar6;
                                    ty5Var2.h(hnaVar6);
                                }
                                me9Var = mpaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (koaVar.getParent() != xoaVarArr2[z ? 1 : 0]) {
                                    pl.D2(koaVar);
                                    xoaVarArr2[z ? 1 : 0].addView(koaVar, j0f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(pl.M(56.0f) + this.f2, koaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != xoaVarArr2[z ? 1 : 0]) {
                                    pl.D2(view);
                                    xoaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.f2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (anaVar != null && anaVar.getParent() != xoaVarArr2[z ? 1 : 0]) {
                                    pl.D2(anaVar);
                                    xoaVarArr2[z ? 1 : 0].addView(anaVar);
                                    xoaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        me9Var = me9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    me9Var = me9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                me9Var = me9Var6;
                z2 = true;
            }
            N1(xoaVarArr2[z ? 1 : 0]);
            if (z2) {
                xoaVarArr2[z ? 1 : 0].h.setSections(false);
                me9Var2 = me9Var;
            } else {
                hna hnaVar7 = xoaVarArr2[z ? 1 : 0].h;
                hnaVar7.getClass();
                me9Var2 = me9Var;
                jwb.l(hnaVar7, 20, lvb.i6, hnaVar7.o2);
                hnaVar7.U2 = false;
                hnaVar7.I2 = null;
                hnaVar7.J2 = null;
                hnaVar7.M2 = 0.0f;
                hnaVar7.N2 = null;
                hnaVar7.O2 = null;
                hnaVar7.K2 = null;
                fd9 fd9Var = hnaVar7.H2;
                if (fd9Var != null) {
                    hnaVar7.t0(fd9Var);
                    hnaVar7.H2 = null;
                }
                xk0 xk0Var = hnaVar7.S2;
                if (xk0Var != null) {
                    hnaVar7.t0(xk0Var);
                    hnaVar7.S2 = null;
                }
            }
            M1(xoaVarArr2[z ? 1 : 0]);
            xoa xoaVar7 = xoaVarArr2[z ? 1 : 0];
            int i22 = xoaVar7.F;
            hna hnaVar8 = xoaVar7.h;
            if (i22 == 11) {
                hnaVar8.setItemAnimator(xoaVar7.d);
            } else {
                hnaVar8.setItemAnimator(null);
                if (mpaVar != null && xoaVarArr2[z ? 1 : 0].h == mpaVar.s) {
                    ty5 ty5Var3 = mpaVar.w;
                    mpaVar.s = null;
                    ty5Var3.h(null);
                }
            }
            if (koaVar != null && xoaVarArr2[z ? 1 : 0].F != 12 && koaVar.getParent() == xoaVarArr2[z ? 1 : 0]) {
                koaVar.a.onRemoveFromParent();
                xoaVarArr2[z ? 1 : 0].removeView(koaVar);
            }
            if (view != null && xoaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                xoa xoaVar8 = xoaVarArr2[z ? 1 : 0];
                if (parent == xoaVar8) {
                    xoaVar8.removeView(view);
                }
            }
            if (anaVar != null && xoaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = anaVar.getParent();
                xoa xoaVar9 = xoaVarArr2[z ? 1 : 0];
                if (parent2 == xoaVar9) {
                    xoaVar9.removeView(anaVar);
                }
            }
            int i23 = xoaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = xoaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || roaVar.Y()) && (i9 = xoaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (s7Var != null && s7Var.getVisibility() == 4) {
                        if (nsaVar != null) {
                            z9 = nsaVar.N;
                        } else {
                            z9 = aVar.o0;
                        }
                        if (!z9) {
                            if (s()) {
                                this.A0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (w0()) {
                                    i11 = 8;
                                } else {
                                    i11 = 4;
                                }
                                setSearchItemVisibility(i11);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.r0 = X(f);
                            P1(1.0f - f);
                            z8 = false;
                        }
                    }
                    z8 = false;
                    this.A0 = (byte) 0;
                    this.r0 = 1.0f;
                } else {
                    z8 = false;
                    if (s7Var != null && s7Var.getVisibility() == 4) {
                        if (s()) {
                            this.A0 = (byte) 0;
                            this.r0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            if (w0()) {
                                i10 = 8;
                            } else {
                                i10 = 4;
                            }
                            setSearchItemVisibility(i10);
                            this.r0 = 0.0f;
                        }
                    }
                }
                L1(z8);
            } else if (z) {
                this.A0 = (byte) 2;
            } else {
                this.A0 = (byte) 0;
                if (s7Var != null) {
                    if (!w0() && !this.Y0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i24 = xoaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!qoaVar.e && !qoaVar.h && qoaVar.d.isEmpty()) {
                    qoaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    ypa A12 = A1(xoaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        fdb fdbVar = A12.s;
                        A12.Q();
                        tna tnaVar = xoaVarArr2[z ? 1 : 0].w;
                        if (fdbVar != null && (fdbVar.k() || (f0() && fdbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tnaVar.e(z5, z);
                        if (fdbVar != null && fdbVar.g() > 0 && !u0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = xoaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        qpa qpaVar5 = qpaVarArr[i25];
                        if (!qpaVar5.g && !qpaVar5.i[0] && qpaVar5.a.isEmpty()) {
                            qpaVarArr[i25].g = true;
                            yd9Var2.f();
                            if (i25 == 0) {
                                byte b = qpaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), qpaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), qpaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = xoaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                xoa xoaVar10 = xoaVarArr2[z ? 1 : 0];
                if (xoaVar10.F == 9) {
                    if (v0()) {
                        xoaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        xoaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        xoaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        xoaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        xoaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        xoaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    xoaVarArr2[z ? 1 : 0].w.d.setText(ag6.M0(2131747924, null));
                    ya6 ya6Var = xoaVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = ag6.M0(2131747925, null);
                    }
                    ya6Var.setText(str);
                    i3 = 4;
                    xoaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new bma(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    xoaVar10.w.b.setVisibility(0);
                    xoaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    xoaVarArr2[z ? 1 : 0].w.d.setText(ag6.M0(2131747845, null));
                    xoaVarArr2[z ? 1 : 0].w.e.setText(ag6.M0(2131745479, null));
                    i5 = 8;
                    xoaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                xoa xoaVar11 = xoaVarArr2[z ? 1 : 0];
                tna tnaVar2 = xoaVar11.w;
                boolean x0 = x0(xoaVar11.F);
                int x1 = x1(xoaVarArr2[z ? 1 : 0].F);
                bf0 bf0Var = tnaVar2.b;
                b61 b61Var = tnaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                bf0Var.setVisibility(i4);
                if (x0) {
                    b61Var.setVisibility(0);
                    b61Var.h(ag6.M0(2131744403, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    b61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    tnaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    b61Var.setVisibility(i6);
                    b61Var.h(g(), false);
                }
                ywa ywaVar = tnaVar2.d;
                if (x0) {
                    ywaVar.setText(ag6.M0(2131744381, null));
                    tnaVar2.e.setText(ag6.M0(2131744382, null));
                } else {
                    if (!u0()) {
                        if (w0()) {
                            i7 = 2131747854;
                        } else {
                            i7 = 2131747825;
                        }
                    } else {
                        i7 = 2131747882;
                    }
                    ywaVar.setText(ag6.M0(i7, null));
                    ya6 ya6Var2 = tnaVar2.e;
                    if (w0()) {
                        str = ag6.M0(2131747826, null);
                    }
                    ya6Var2.setText(str);
                }
                b61Var.setOnClickListener(new c09(this, x0, x1, (byte) 1));
            }
            z7 = false;
            xoaVarArr2[z ? 1 : 0].h.setVisibility(0);
            me9Var3 = me9Var2;
        }
        int i27 = i14;
        xoa xoaVar12 = xoaVarArr2[z ? 1 : 0];
        xoaVar12.b = z4;
        I1(xoaVar12, z7);
        xoaVarArr2[z ? 1 : 0].x.x1(i27);
        xoaVarArr2[z ? 1 : 0].h.c0();
        if (me9Var3 != null) {
            xoaVarArr2[z ? 1 : 0].h.setRecycledViewPool(me9Var3);
            xoaVarArr2[z ? 1 : 0].n.setRecycledViewPool(me9Var3);
        }
        if (this.A0 == 2) {
            if (nsaVar != null) {
                z11 = nsaVar.N;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (nsaVar != null) {
                    nsaVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (s7Var != null) {
                    if (w0()) {
                        i12 = i5;
                    } else {
                        i12 = i3;
                    }
                    setSearchItemVisibility(i12);
                }
                L1(false);
            }
        }
    }

    public final boolean F(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.F1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.c1;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.d1 = 0;
        N0(sparseArrayArr[0]);
        zma zmaVar = this.a0;
        if (zmaVar != null) {
            zmaVar.h();
            zmaVar.j();
        }
        p1(false);
        O1(z);
        mpa mpaVar = this.U;
        if (mpaVar != null) {
            mpaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        a69 a69Var = new a69(this, i, storyItem, (byte) 8);
        mdb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        c41.b0(this.y1).K(2131623980, pl.U2(ag6.G(1, "StoryRemovedFromAlbumTitle", str)), ag6.M0(2131743481, null), a69Var).j();
    }

    public final void F1(b8 b8Var, b8 b8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!b8Var2.getCheckView().a.q && b8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            pl.C3(f, b8Var, null);
            return;
        }
        b8Var.setChecked(!b8Var.getCheckView().a.q);
        runnable.run();
    }

    public final s7 G(Context context, int i, int i2, String str) {
        s7 s7Var;
        nsa nsaVar = this.I;
        if (nsaVar != null) {
            s7Var = nsaVar.z().a(i, i2);
        } else {
            int i3 = lvb.z8;
            int e0 = e0(i3);
            int i4 = lvb.y8;
            s7 s7Var2 = new s7(context, null, e0, e0(i4), false, null);
            s7Var2.setIcon(i2);
            s7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(s7Var2, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
            this.Q0.add(s7Var2);
            x89 iconView = s7Var2.getIconView();
            hvb hvbVar = this.I1;
            if (iconView != null) {
                jwb.s(s7Var2.getIconView(), i4, hvbVar, PorterDuff.Mode.SRC_IN);
            }
            if (s7Var2.getBackground() != null) {
                Drawable background = s7Var2.getBackground();
                fwb M = jwb.M(i3);
                s7Var2.setBackground(background);
                jwb.j(s7Var2, background, null, M, hvbVar);
            }
            s7Var = s7Var2;
        }
        s7Var.setContentDescription(str);
        s7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return s7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        c41.b0(this.y1).G(2131623980, 5000, ag6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(lvb.y8);
                int e02 = e0(lvb.z8);
                if (e0 != this.t2 || e02 != this.u2) {
                    this.t2 = e0;
                    this.u2 = e02;
                    s7[] s7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        s7 s7Var = s7VarArr[i];
                        if (s7Var != null) {
                            s7Var.setIconColor(e0);
                            if (s7Var.getBackground() != null) {
                                lvb.F1(s7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new cma(this, (byte) 12));
            return;
        }
        joa joaVar = this.K;
        if (joaVar != null) {
            joaVar.f();
        }
        opa opaVar = this.N;
        if (opaVar != null) {
            opaVar.f();
        }
        opa opaVar2 = this.O;
        if (opaVar2 != null) {
            opaVar2.f();
        }
        ppa ppaVar = this.M;
        if (ppaVar != null) {
            ppaVar.X(false);
        }
        opa opaVar3 = this.P;
        if (opaVar3 != null) {
            opaVar3.f();
        }
        kpa kpaVar = this.Q;
        if (kpaVar != null) {
            kpaVar.f();
        }
        soa soaVar = this.R;
        if (soaVar != null) {
            soaVar.f();
        }
        moa moaVar = this.f0;
        if (moaVar != null) {
            moaVar.f();
        }
        for (aqa aqaVar : this.o2.values()) {
            aqaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof ui5;
    }

    public final void I0(int i, long j) {
        bdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = kh7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((gdb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(xoa xoaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (xoaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        ad9 fastScroll = xoaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = xoaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            xoaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            if (!z2) {
                i = 8;
            }
            fastScroll.setVisibility(i);
            if (!z2) {
                num = null;
            }
            fastScroll.setTag(num);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (z2) {
            if (fastScroll.getTag() == null) {
                fastScroll.animate().setListener(null).cancel();
                if (fastScroll.getVisibility() != 0) {
                    fastScroll.setVisibility(0);
                    fastScroll.setAlpha(0.0f);
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 1.0f);
                xoaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new ki4(fastScroll));
            xoaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        ana anaVar = this.b0;
        if (anaVar != null && anaVar.h()) {
            s09 currentPage = anaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            anaVar.l(false, false);
        }
        dna dnaVar = this.c0;
        if (dnaVar != null && dnaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        bdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((gdb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = kh7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void J1() {
        boolean z;
        float f;
        s7 s7Var = this.w0;
        if (s7Var != null) {
            if (!this.y1.getMessagesController().E2(this.m1) && !g0()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            s7Var.setAlpha(f);
            if (z) {
                if (s7Var.getBackground() != null) {
                    s7Var.setBackground(null);
                }
            } else if (s7Var.getBackground() == null) {
                int i = lvb.z8;
                fg0 f0 = lvb.f0(e0(i), 5, -1);
                fwb M = jwb.M(i);
                s7Var.setBackground(f0);
                jwb.j(s7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        xoa[] xoaVarArr = this.n0;
        motionEvent.offsetLocation(x - xoaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - xoaVarArr[0].getY()) - xoaVarArr[0].h.getFastScroll().getY());
        return xoaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = v2[i2];
                qpa[] qpaVarArr = this.w1;
                if (!qpaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!uh3.B(j2)) {
                        qpaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = qpaVarArr[i3].q;
                            if (b == 1) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i3 == 1) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i3 == 2) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tL_messages_getSearchResultsPositions.limit = 100;
                        e eVar = this.y1;
                        tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j2);
                        if (i != 0 && eVar.getUserConfig().e() == j2) {
                            tL_messages_getSearchResultsPositions.flags |= 4;
                            tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new wr6(this, qpaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void K1() {
        int i;
        ana anaVar = this.b0;
        if (anaVar != null) {
            int M = pl.M(48.0f) + this.f2;
            ul3 ul3Var = this.S0;
            if (ul3Var != null) {
                i = (int) ul3Var.c(pl.M(7.0f));
            } else {
                i = 0;
            }
            anaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        qpa[] qpaVarArr = this.x1.n;
        if (qpaVarArr == null) {
            return false;
        }
        qpa[] qpaVarArr2 = this.w1;
        if (i == 0) {
            qpa qpaVar = qpaVarArr2[i];
            if (!qpaVar.h) {
                int[] iArr = qpaVar.f;
                int[] iArr2 = qpaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = qpaVarArr2[i].f;
            int[] iArr4 = qpaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        qpaVarArr2[i].a.addAll(qpaVarArr[i].a);
        qpaVarArr2[i].c.addAll(qpaVarArr[i].c);
        for (Map.Entry entry : qpaVarArr[i].d.entrySet()) {
            qpaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            qpaVarArr2[i].b[i2] = qpaVarArr[i].b[i2].clone();
            qpa qpaVar2 = qpaVarArr2[i];
            int[] iArr5 = qpaVar2.j;
            qpa qpaVar3 = qpaVarArr[i];
            iArr5[i2] = qpaVar3.j[i2];
            qpaVar2.i[i2] = qpaVar3.i[i2];
        }
        qpaVarArr2[i].e.addAll(qpaVarArr[i].e);
        return !qpaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        qpa[] qpaVarArr = this.w1;
        if (i == 0) {
            byte b = qpaVarArr[0].q;
            if (b == 1) {
                i3 = 6;
            } else if (b == 2) {
                i3 = 7;
            } else {
                i2 = 0;
            }
            i2 = i3;
        } else if (i == 1) {
            i2 = 1;
        } else {
            if (i != 2) {
                i3 = 4;
                if (i != 4) {
                    i3 = 5;
                    if (i != 5) {
                        i3 = 3;
                    }
                }
            }
            i2 = i3;
        }
        qpaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, qpaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), qpaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        ana anaVar;
        dna dnaVar;
        boolean z2 = true;
        C(true, true);
        x89 x89Var = this.v0;
        if (x89Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((anaVar = this.b0) == null || !anaVar.h()) && ((dnaVar = this.c0) == null || !dnaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        x89Var.setAlpha(f);
        if (z) {
            if (W(1.0f) <= 0.5f) {
                z2 = false;
            }
            m(z2);
        } else if (this.A0 == 2) {
            if (this.s0 <= 0.1f) {
                z2 = false;
            }
            m(z2);
        } else {
            if (this.r0 >= 0.1f) {
                z2 = false;
            }
            m(z2);
        }
    }

    public final boolean M(int i, apa apaVar) {
        final ?? r15;
        apa apaVar2;
        apa apaVar3;
        boolean z;
        boolean z2;
        fdb fdbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zma zmaVar;
        zma zmaVar2;
        ?? r11;
        byte b;
        int i2;
        f4b f4bVar;
        boolean w;
        String str;
        b8 b8Var;
        boolean z3;
        apa apaVar4;
        b8 b8Var2;
        b8 b8Var3;
        aqa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        kh7 s1 = kh7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            apaVar.X(2131231770, new gma(this, i3, (byte) 0), ag6.M0(2131744396, null), false, true);
            h(apaVar, eVar, this.m1, i3);
            apaVar.X(2131232805, new gma(this, i3, (byte) 2), ag6.M0(2131744388, null), false, true);
            apaVar.X(2131232116, new gma(this, i3, (byte) 3), ag6.M0(2131744394, null), true, true);
            apaVar.D();
            i(apaVar);
            return true;
        }
        if (i == 14) {
            ana anaVar = this.b0;
            if (anaVar != null) {
                s09 currentPage = anaVar.getCurrentPage();
                if (currentPage == null) {
                    f4bVar = null;
                } else {
                    f4bVar = currentPage.e;
                }
                if (f4bVar != null) {
                    long j2 = anaVar.c;
                    int i4 = anaVar.b;
                    if (j2 == nic.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = ne2.w(5, kh7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!f4bVar.c) {
                        str = 0;
                        b8Var = apaVar.X(2131231897, new r3a(f4bVar, runnableArr, (byte) 19), ag6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        b8Var = null;
                        z3 = false;
                    }
                    if (anaVar.b()) {
                        apaVar.X(2131231832, new cma(this, (byte) 10), ag6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (anaVar.e.h()) {
                        if (f4bVar.i().isEmpty() && !currentPage.d) {
                            apaVar4 = apaVar;
                        } else {
                            apaVar.X(2131232805, new cma(this, (byte) 11), ag6.M0(2131749983, str), false, true);
                            apaVar4 = apaVar;
                        }
                        z3 = true;
                    } else {
                        apaVar4 = apaVar;
                    }
                    if (z3) {
                        apaVar4.D();
                    }
                    b8 H = apaVar4.H(ag6.M0(2131750146, str));
                    b8 H2 = apaVar4.H(ag6.M0(2131750150, str));
                    b8 H3 = apaVar4.H(ag6.M0(2131750145, str));
                    b8 H4 = apaVar4.H(ag6.M0(2131750147, str));
                    if (w) {
                        apaVar4.D();
                        b8 H5 = apaVar4.H(ag6.M0(2131750152, str));
                        b8Var3 = apaVar4.H(ag6.M0(2131750151, str));
                        b8Var2 = H5;
                    } else {
                        b8Var2 = str;
                        b8Var3 = b8Var2;
                    }
                    f4b f4bVar2 = f4bVar;
                    x8a x8aVar = new x8a(b8Var, f4bVar2, H, H2, H3, H4, w, b8Var2, b8Var3);
                    b8 b8Var4 = b8Var2;
                    b8 b8Var5 = b8Var3;
                    runnableArr[0] = x8aVar;
                    x8aVar.run();
                    w09.k(H, f4bVar2, runnableArr[0], 1);
                    w09.k(H2, f4bVar2, runnableArr[0], 2);
                    w09.k(H3, f4bVar2, runnableArr[0], 4);
                    w09.k(H4, f4bVar2, runnableArr[0], 8);
                    if (w) {
                        w09.k(b8Var4, f4bVar2, runnableArr[0], 256);
                        w09.k(b8Var5, f4bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (zmaVar = this.a0) != null) {
            int itemsCount = zmaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.D2.f()) {
                r11 = 0;
                zmaVar2 = zmaVar;
                b = 5;
                apaVar.X(2131232052, new cma(this, (byte) 3), ag6.M0(2131746391, null), false, true);
            } else {
                zmaVar2 = zmaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !zmaVar2.d()) {
                apaVar.X(2131232805, new cma(this, (byte) 4), ag6.M0(2131746364, r11), false, true);
            }
            if (itemsCount > 0) {
                if (zmaVar2.d()) {
                    i2 = 2131746362;
                } else {
                    i2 = 2131746363;
                }
                apaVar.X(2131232365, new cma(this, b), ag6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(zmaVar2.getCurrentLang())) {
                apaVar.X(2131232116, new cma(this, (byte) 6), ag6.a0(r11, r11, 2131746365, dbc.F0(zmaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            apaVar.X(2131232121, new cma(this, (byte) 7), ag6.M0(2131745536, null), false, true);
            apaVar.D();
            apaVar.X(2131232191, new cma(this, (byte) 8), ag6.M0(2131754383, null), false, true);
            apaVar.X(2131232116, new cma(this, (byte) 9), ag6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r15 = 1;
                apaVar2 = apaVar;
                apaVar2.X(2131231772, new cma(this, (byte) 1), ag6.M0(2131744405, null), false, true);
                apaVar2.D();
            } else {
                apaVar2 = apaVar;
                r15 = 1;
            }
            i(apaVar2);
            if (!uh3.B(j)) {
                if (X1 == null || !X1.bot) {
                    apaVar2.X(2131232085, new gma(this, i, r15), ag6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = kh7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        apaVar3 = apaVar;
                        apaVar3.X(2131232059, new cma(this, (byte) 2), ag6.M0(2131747484, null), false, true);
                    } else {
                        apaVar3 = apaVar;
                    }
                    qpa[] qpaVarArr = this.w1;
                    if (!m0) {
                        qpa qpaVar = qpaVarArr[0];
                        if (!qpaVar.w || !qpaVar.v) {
                            boolean[] zArr = qpaVar.i;
                            if (zArr[0] && zArr[r15] && qpaVar.l) {
                                return r15;
                            }
                        }
                    }
                    apaVar3.D();
                    final b8 H6 = apaVar3.H(ag6.M0(2131748396, null));
                    final b8 H7 = apaVar3.H(ag6.M0(2131748395, null));
                    if (m0) {
                        final ypa A1 = A1(i);
                        if (A1 != null && (fdbVar = A1.s) != null) {
                            H6.setChecked(fdbVar.n);
                            H7.setChecked(A1.s.o);
                        }
                        H6.setOnClickListener(new View.OnClickListener(this) {
                            public final bqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final ypa ypaVar = A1;
                                final b8 b8Var6 = H7;
                                final b8 b8Var7 = H6;
                                bqa bqaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fdb fdbVar2;
                                                fdb fdbVar3;
                                                byte b3 = r4;
                                                b8 b8Var8 = b8Var6;
                                                b8 b8Var9 = b8Var7;
                                                ypa ypaVar2 = ypaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                            boolean z4 = b8Var9.getCheckView().a.q;
                                                            boolean z5 = b8Var8.getCheckView().a.q;
                                                            fdbVar2.n = z4;
                                                            fdbVar2.o = z5;
                                                            fdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                            boolean z6 = b8Var9.getCheckView().a.q;
                                                            boolean z7 = b8Var8.getCheckView().a.q;
                                                            fdbVar3.n = z6;
                                                            fdbVar3.o = z7;
                                                            fdbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fdb fdbVar2;
                                                fdb fdbVar3;
                                                byte b3 = r4;
                                                b8 b8Var8 = b8Var7;
                                                b8 b8Var9 = b8Var6;
                                                ypa ypaVar2 = ypaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                            boolean z4 = b8Var9.getCheckView().a.q;
                                                            boolean z5 = b8Var8.getCheckView().a.q;
                                                            fdbVar2.n = z4;
                                                            fdbVar2.o = z5;
                                                            fdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                            boolean z6 = b8Var9.getCheckView().a.q;
                                                            boolean z7 = b8Var8.getCheckView().a.q;
                                                            fdbVar3.n = z6;
                                                            fdbVar3.o = z7;
                                                            fdbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        H7.setOnClickListener(new View.OnClickListener(this) {
                            public final bqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final ypa ypaVar = A1;
                                final b8 b8Var6 = H6;
                                final b8 b8Var7 = H7;
                                bqa bqaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fdb fdbVar2;
                                                fdb fdbVar3;
                                                byte b3 = r4;
                                                b8 b8Var8 = b8Var6;
                                                b8 b8Var9 = b8Var7;
                                                ypa ypaVar2 = ypaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                            boolean z4 = b8Var9.getCheckView().a.q;
                                                            boolean z5 = b8Var8.getCheckView().a.q;
                                                            fdbVar2.n = z4;
                                                            fdbVar2.o = z5;
                                                            fdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                            boolean z6 = b8Var9.getCheckView().a.q;
                                                            boolean z7 = b8Var8.getCheckView().a.q;
                                                            fdbVar3.n = z6;
                                                            fdbVar3.o = z7;
                                                            fdbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fdb fdbVar2;
                                                fdb fdbVar3;
                                                byte b3 = r4;
                                                b8 b8Var8 = b8Var7;
                                                b8 b8Var9 = b8Var6;
                                                ypa ypaVar2 = ypaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                            boolean z4 = b8Var9.getCheckView().a.q;
                                                            boolean z5 = b8Var8.getCheckView().a.q;
                                                            fdbVar2.n = z4;
                                                            fdbVar2.o = z5;
                                                            fdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                            boolean z6 = b8Var9.getCheckView().a.q;
                                                            boolean z7 = b8Var8.getCheckView().a.q;
                                                            fdbVar3.n = z6;
                                                            fdbVar3.o = z7;
                                                            fdbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return r15;
                    }
                    byte b2 = qpaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    H6.setChecked(z);
                    byte b3 = qpaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    H7.setChecked(z2);
                    H6.setOnClickListener(new View.OnClickListener(this) {
                        public final bqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final b8 b8Var6 = H7;
                            final b8 b8Var7 = H6;
                            final bqa bqaVar = this.b;
                            switch (b4) {
                                case 0:
                                    bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            b8 b8Var8 = b8Var6;
                                            b8 b8Var9 = b8Var7;
                                            bqa bqaVar2 = bqaVar;
                                            switch (b5) {
                                                case 0:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    bqaVar2.y();
                                                    return;
                                                default:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    bqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            b8 b8Var8 = b8Var7;
                                            b8 b8Var9 = b8Var6;
                                            bqa bqaVar2 = bqaVar;
                                            switch (b5) {
                                                case 0:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    bqaVar2.y();
                                                    return;
                                                default:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    bqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    H7.setOnClickListener(new View.OnClickListener(this) {
                        public final bqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final b8 b8Var6 = H6;
                            final b8 b8Var7 = H7;
                            final bqa bqaVar = this.b;
                            switch (b4) {
                                case 0:
                                    bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            b8 b8Var8 = b8Var6;
                                            b8 b8Var9 = b8Var7;
                                            bqa bqaVar2 = bqaVar;
                                            switch (b5) {
                                                case 0:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    bqaVar2.y();
                                                    return;
                                                default:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    bqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    bqaVar.F1(b8Var7, b8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            b8 b8Var8 = b8Var7;
                                            b8 b8Var9 = b8Var6;
                                            bqa bqaVar2 = bqaVar;
                                            switch (b5) {
                                                case 0:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    bqaVar2.y();
                                                    return;
                                                default:
                                                    bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    bqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r15;
                }
                return r15;
            }
            return r15;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(xoa xoaVar) {
        boolean z;
        boolean f1 = xoaVar.h.f1();
        if (f1) {
            xoaVar.h.setSectionsDrawBackground(this.e2);
        }
        if (this.e2 && !f1 && xoaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        xoaVar.setDrawPageBackground(z);
        if (xoaVar.F == 15) {
            Drawable drawable = xoaVar.P;
            if (drawable == null) {
                drawable = xoaVar.getBackground();
            }
            Drawable d = dt8.d(drawable, this.y1.getCurrentAccount(), this.m1, lvb.I.o());
            if (!this.e2) {
                xoaVar.setWallpaper(null);
                xoaVar.setBackground(d);
                xoaVar.setOutlineProvider(new gj((byte) 17));
                xoaVar.setClipToOutline(true);
                return;
            }
            xoaVar.setBackground(null);
            xoaVar.setClipToOutline(false);
            xoaVar.setWallpaper(d);
            return;
        }
        xoaVar.setClipToOutline(false);
        xoaVar.setBackground(null);
        xoaVar.setWallpaper(null);
    }

    public final void N(int i, td9 td9Var, boolean z) {
        bpa bpaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((g96) td9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((bpa) arrayList.get(i2)).b) {
                        bpaVar = (bpa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    bpaVar = null;
                    break;
                }
            }
            if (bpaVar == null) {
                bpaVar = (bpa) a10.g(1, arrayList);
            }
            if (bpaVar != null) {
                z0(i, bpaVar.d, bpaVar.b + 1, z);
            }
        }
    }

    public final void N1(xoa xoaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = xoaVar.F;
        if (i2 != 0 && !m0(i2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 12.0f;
        }
        if (z) {
            i = 8;
        } else {
            i = 12;
        }
        float f3 = i + 48;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
        }
        FrameLayout.LayoutParams d = j0f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(xoaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = xoaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        xoaVar.s.setLayoutParams(d);
    }

    public final void O() {
        xoa[] xoaVarArr;
        xoa xoaVar;
        boolean z;
        int i;
        yd9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                xoaVarArr = this.n0;
                if (i2 < xoaVarArr.length) {
                    xoaVar = xoaVarArr[i2];
                    if (xoaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    xoaVar = null;
                    break;
                }
            }
            if (xoaVar != null) {
                boolean m0 = m0(xoaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                qpa[] qpaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        tla.A(i4);
                    } else if (Y(xoaVar.F) >= 5) {
                        tla.E(this.t1);
                    }
                    for (int i5 = 0; i5 < xoaVarArr.length; i5++) {
                        xoa xoaVar2 = xoaVarArr[i5];
                        if (xoaVar2 != null && xoaVar2.h != null && (((i = xoaVar2.F) == 0 || m0(i)) && (adapter = xoaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                qpaVarArr[0].g(false);
                            }
                            xoaVarArr[i5].n.setVisibility(8);
                            xoaVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            xoaVarArr[i5].h.c0();
                            xoaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                pl.X3(xoaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < xoaVarArr.length; i6++) {
                            xoa xoaVar3 = xoaVarArr[i6];
                            if (xoaVar3.F == this.s1) {
                                View m = xoaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                xoa xoaVar4 = xoaVarArr[i6];
                                xoaVar4.x.g1(this.s, (-xoaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        qpaVarArr[0].g(false);
                    }
                    xoaVar.n.setVisibility(8);
                    xoaVar.h.invalidate();
                } else {
                    if (f > 0.2f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                    ofFloat.addUpdateListener(new yna(this, xoaVar, (byte) 0));
                    ofFloat.addListener(new gr1(this, z, m0 ? 1 : 0, xoaVar));
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i < xoaVarArr.length) {
                int childCount = xoaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = xoaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof vla) {
                        ((vla) childAt).b(false, z);
                    } else if (childAt instanceof fqa) {
                        ((fqa) childAt).i(false, z);
                    } else if (childAt instanceof yla) {
                        ((yla) childAt).f(false, z);
                    } else if (childAt instanceof qla) {
                        ((qla) childAt).e(false, z);
                    } else if (childAt instanceof sy2) {
                        ((sy2) childAt).c(false, z);
                    } else if (childAt instanceof mh3) {
                        ((mh3) childAt).d0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void P(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!pl.Q1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.D0.setTextSize(18);
            } else {
                this.D0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final void P0() {
        fdb fdbVar;
        fdb fdbVar2;
        this.K1.a();
        moa moaVar = this.f0;
        if (moaVar != null && (fdbVar2 = moaVar.s) != null && fdbVar2 != null) {
            fdbVar2.z(moaVar.w);
        }
        xma xmaVar = this.h0;
        if (xmaVar != null && (fdbVar = xmaVar.s) != null && fdbVar != null) {
            fdbVar.z(xmaVar.w);
        }
        for (aqa aqaVar : this.o2.values()) {
            zpa zpaVar = aqaVar.c;
            fdb fdbVar3 = zpaVar.s;
            if (fdbVar3 != null && fdbVar3 != null) {
                fdbVar3.z(zpaVar.w);
            }
        }
    }

    public final void P1(float f) {
        s7 s7Var = this.p0;
        if (s7Var == null) {
            return;
        }
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        float f2 = 0.0f;
        if (xoaVar != null && xoaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        xoa xoaVar2 = xoaVarArr[0];
        if (xoaVar2 != null && xoaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        s7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        s7Var.setScaleX(f3);
        s7Var.setScaleY(f3);
        if (f2 <= 0.01f) {
            i = 8;
        }
        s7Var.setVisibility(i);
    }

    public final String Q(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        zma zmaVar;
        if (!o0()) {
            return ag6.M0(2131752990, null);
        }
        if (z && (zmaVar = this.a0) != null) {
            return zmaVar.getBotPreviewsSubtitle();
        }
        moa moaVar = this.f0;
        if (moaVar != null && moaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < moaVar.s.i.size(); i3++) {
                e97 e97Var = (e97) moaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = e97Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (e97.K4(messageMedia.document)) {
                        i2++;
                    } else if (e97Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return ag6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ag6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ag6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, e97 e97Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (e97Var != null && !this.r1) {
            dna dnaVar = this.c0;
            if (dnaVar == null || !dnaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                fdb fdbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (e97.B0(e97Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(e97Var.f1());
                            if (!e97Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(e97Var.f1(), e97Var);
                                if (!e97Var.s(null, false)) {
                                    this.d1++;
                                }
                            } else {
                                return;
                            }
                        }
                        N0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            p1(false);
                        } else {
                            n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                            if (this.d1 == 0) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            this.o0.setVisibility(i3);
                            s7 s7Var = this.x0;
                            if (s7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i4 = 0;
                                } else {
                                    i4 = 8;
                                }
                                s7Var.setVisibility(i4);
                            }
                            s7 s7Var2 = this.w0;
                            if (s7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i6 = 0;
                                }
                                s7Var2.setVisibility(i6);
                            }
                            R1();
                        }
                        this.e1 = false;
                        if (view instanceof vla) {
                            vla vlaVar = (vla) view;
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z2 = true;
                            }
                            vlaVar.b(z2, true);
                        } else if (view instanceof gqa) {
                            gqa gqaVar = (gqa) view;
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            gqaVar.b(0, z, true);
                        } else if (view instanceof yla) {
                            yla ylaVar = (yla) view;
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z3 = true;
                            }
                            ylaVar.f(z3, true);
                        } else if (view instanceof qla) {
                            qla qlaVar = (qla) view;
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z4 = true;
                            }
                            qlaVar.e(z4, true);
                        } else if (view instanceof sy2) {
                            sy2 sy2Var = (sy2) view;
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z5 = true;
                            }
                            sy2Var.c(z5, true);
                        } else if (view instanceof fqa) {
                            fqa fqaVar = (fqa) view;
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z6 = true;
                            }
                            fqaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    jna jnaVar = this.u1;
                    qpa[] qpaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        qpa qpaVar = qpaVarArr[i2];
                        int i7 = i - qpaVar.m;
                        if (i7 >= 0 && i7 < qpaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(qpaVarArr[i2].a, i7, this.m1, this.f1, this.G, jnaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = qpaVarArr[i2].a.indexOf(e97Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(tg4.u(e97Var), 0, 0L, 0L, 0L, jnaVar);
                            } else {
                                PhotoViewer.r0().n1(qpaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, jnaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof vla) {
                                vla vlaVar2 = (vla) view;
                                TLRPC.Document F0 = e97Var.F0();
                                if (vlaVar2.H) {
                                    if (e97Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = qpaVarArr[i2].a.indexOf(e97Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(tg4.u(e97Var), 0, 0L, 0L, 0L, jnaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(qpaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, jnaVar);
                                        return;
                                    }
                                    pl.s2(e97Var, eVar.getParentActivity(), eVar);
                                } else if (!vlaVar2.G) {
                                    e97 message = vlaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    vlaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    vlaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (e97.o1(e97Var.k) != null) {
                                    webPage = e97.o1(e97Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(e97Var) == null) {
                                            eVar.createArticleViewer(false).L(e97Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        nx3.D0(eVar, e97Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((yla) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            ypa A1 = A1(i2);
                            if (A1 != null) {
                                fdbVar = A1.s;
                            }
                            if (fdbVar != null) {
                                ujb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = e97Var.f1();
                                udb a = udb.a(this.n0[0].h);
                                a.e = new pl9(fdbVar, (byte) 28);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = pl.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, fdbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof qla) {
                        ((qla) view).a();
                    }
                }
                J1();
            }
        }
    }

    public final void Q1() {
        float f;
        float f2;
        s7 s7Var = this.p0;
        if (s7Var == null) {
            return;
        }
        boolean z = true;
        xoa xoaVar = this.n0[1];
        if (xoaVar == null || xoaVar.F != 11) {
            z = false;
        }
        if (z) {
            s7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = s7Var.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.85f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.85f;
        }
        scaleX.scaleY(f3).withEndAction(new mma(this, z, (byte) 0)).setDuration(420L).setInterpolator(j63.h).start();
    }

    public final xoa R(int i) {
        int i2 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 < xoaVarArr.length) {
                xoa xoaVar = xoaVarArr[i2];
                if (xoaVar != null && xoaVar.F == i) {
                    return xoaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(e97 e97Var, View view, int i, boolean z) {
        dna dnaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        moa moaVar;
        fdb fdbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && e97Var != null && ((dnaVar = this.c0) == null || !dnaVar.f)) {
                pl.v1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof fqa) {
                        fqa fqaVar = (fqa) view;
                        fqaVar.k(fqaVar.r, fqaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = e97Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        ny5 L = ny5.L(eVar, view);
                        ny5 M = L.M();
                        M.b(2131231246, ag6.M0(2131753741, null), new oo1(L, (byte) 0), false);
                        M.k();
                        ny5.e(M, getStoriesController().A(j, true), hashSet, true, new ts9(this, storyItem2, L, (byte) 21), new jv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231772, ag6.M0(2131744403, null), new a20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232365, ag6.M0(2131744387, null), new ama(this, e97Var, view, i, (byte) 1), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232805, ag6.M0(2131744388, null), new gma(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232337, ag6.M0(2131744389, null), new ama(this, x1, storyItem, v, (byte) 2), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (moaVar = this.f0) != null && (fdbVar = moaVar.s) != null) {
                                if (fdbVar.m(storyItem.id)) {
                                    L.b(2131231007, ag6.M0(2131744385, null), new Runnable(this) {
                                        public final bqa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            bqa bqaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                                    String M0 = ag6.M0(2131751444, null);
                                                    qd qdVar = alertDialog$Builder.a;
                                                    qdVar.S = M0;
                                                    qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                                    alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                                    qdVar.show();
                                                    qdVar.h();
                                                    return;
                                                case 1:
                                                    bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    bqaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, ag6.M0(2131744390, null), new Runnable(this) {
                                        public final bqa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            bqa bqaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                                    String M0 = ag6.M0(2131751444, null);
                                                    qd qdVar = alertDialog$Builder.a;
                                                    qdVar.S = M0;
                                                    qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                                    alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                                    qdVar.show();
                                                    qdVar.h();
                                                    return;
                                                case 1:
                                                    bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    bqaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, ag6.M0(2131744395, null), new Runnable(this) {
                                public final bqa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    bqa bqaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                            String M0 = ag6.M0(2131751444, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                            alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                            qdVar.show();
                                            qdVar.h();
                                            return;
                                        case 1:
                                            bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            bqaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, ag6.M0(2131751555, null), new Runnable(this) {
                            public final bqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                bqa bqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                        String M0 = ag6.M0(2131751444, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M0;
                                        qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                        qdVar.show();
                                        qdVar.h();
                                        return;
                                    case 1:
                                        bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        bqaVar.G0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.R = true;
                        L.S = (byte) 3;
                        Point point = pl.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        L.T = min;
                        L.U = (min << 2) / 3;
                        L.t = true;
                        L.f0 = true;
                        L.n0 = true;
                        L.c0();
                        return true;
                    }
                } else {
                    if (e97.B0(e97Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(e97Var.f1(), e97Var);
                    if (!e97Var.s(null, false)) {
                        this.d1++;
                    }
                    if (this.d1 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    this.o0.setVisibility(i2);
                    s7 s7Var = this.x0;
                    if (s7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                        s7Var.setVisibility(i3);
                    }
                    s7 s7Var2 = this.w0;
                    if (s7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        s7Var2.setVisibility(i4);
                    }
                    n1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.Q0;
                        if (i5 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i5);
                        pl.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof vla) {
                        ((vla) view).b(true, true);
                    } else if (view instanceof gqa) {
                        ((gqa) view).b(i, true, true);
                    } else if (view instanceof yla) {
                        ((yla) view).f(true, true);
                    } else if (view instanceof qla) {
                        ((qla) view).e(true, true);
                    } else if (view instanceof sy2) {
                        ((sy2) view).c(true, true);
                    } else if (view instanceof fqa) {
                        ((fqa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
            }
        }
        return false;
    }

    public final void R1() {
        boolean z;
        int i;
        fdb fdbVar;
        boolean o0 = o0();
        s7 s7Var = this.z0;
        s7 s7Var2 = this.y0;
        int i2 = 8;
        if (o0) {
            if (s7Var2 != null) {
                s7Var2.setVisibility(8);
            }
            if (s7Var != null) {
                s7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 9) {
            if (s7Var2 != null) {
                s7Var2.setVisibility(8);
            }
            if (s7Var != null) {
                s7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 8) {
            int i3 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.c1;
                if (i3 < sparseArrayArr[0].size()) {
                    e97 e97Var = (e97) sparseArrayArr[0].valueAt(i3);
                    moa moaVar = this.f0;
                    if (moaVar != null && (fdbVar = moaVar.s) != null && !fdbVar.m(e97Var.f1())) {
                        z = true;
                        break;
                    }
                    i3++;
                } else {
                    z = false;
                    break;
                }
            }
            if (s7Var2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                s7Var2.setVisibility(i);
            }
            if (s7Var != null) {
                if (!z) {
                    i2 = 0;
                }
                s7Var.setVisibility(i2);
            }
        } else if (x0(getClosestTab())) {
            if (s7Var2 != null) {
                s7Var2.setVisibility(8);
            }
            if (s7Var != null) {
                s7Var.setVisibility(8);
            }
        }
    }

    public boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.S1(boolean):void");
    }

    public final int T(int i, int i2, boolean z) {
        int i3;
        int i4 = 1;
        if (!z) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        int i5 = i2 + i3;
        if (i5 > 6) {
            if (!z) {
                i5 = 9;
            } else {
                i5 = 6;
            }
        }
        return Utilities.j(i5, 9, (this.n1 && i == 1) ? 2 : 2);
    }

    public final void T0(float f) {
        xoa xoaVar;
        int i;
        int i2;
        xoa xoaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        xoa[] xoaVarArr = this.n0;
        if (i3 != 0 || xoaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                xoaVarArr[0].setTranslationX((-f) * xoaVar2.getMeasuredWidth());
                xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() - (xoaVarArr[0].getMeasuredWidth() * f));
            } else {
                xoaVarArr[0].setTranslationX(xoaVar.getMeasuredWidth() * f);
                xoaVarArr[1].setTranslationX((xoaVarArr[0].getMeasuredWidth() * f) - xoaVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            int i4 = 4;
            if (W != 0.0f && s() && !n0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.u0.setVisibility(i);
            s7 s7Var = this.q0;
            if (s7Var != null && !s()) {
                if (w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = X(f);
                Q1();
            }
            L1(false);
            if (i3 == 0) {
                xoa xoaVar3 = xoaVarArr[0];
                xoaVarArr[0] = xoaVarArr[1];
                xoaVarArr[1] = xoaVar3;
                xoaVar3.setVisibility(8);
                if (s7Var != null && this.A0 == 2) {
                    if (w0()) {
                        i4 = 8;
                    }
                    setSearchItemVisibility(i4);
                }
                this.A0 = (byte) 0;
                u1();
            }
        }
    }

    public final Boolean T1(View view, View view2) {
        if (!this.r1) {
            xoa[] xoaVarArr = this.n0;
            boolean z = false;
            xoa xoaVar = xoaVarArr[0];
            if (xoaVar != null) {
                int i = xoaVar.F;
                this.s1 = i;
                boolean m0 = m0(i);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
                if (view != null && T == T(m0 ? 1 : 0, T, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[m0 ? 1 : 0] != T) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!m0) {
                        tla.A(T);
                    } else if (Y(xoaVarArr[0].F) >= 5 || x0(xoaVarArr[0].F)) {
                        tla.E(T);
                    }
                    n(T);
                }
                if (T != T(m0 ? 1 : 0, T, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final int U(boolean z) {
        int i;
        int i2 = this.d2 + this.h2;
        if (z) {
            i = pl.M(52.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final Boolean U1(View view, View view2) {
        if (!this.r1) {
            xoa[] xoaVarArr = this.n0;
            boolean z = false;
            xoa xoaVar = xoaVarArr[0];
            if (xoaVar != null) {
                if (!this.n1 || !m0(xoaVar.F)) {
                    int i = xoaVarArr[0].F;
                    this.s1 = i;
                    boolean m0 = m0(i);
                    int[] iArr = this.p1;
                    int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
                    if (view2 != null && T == T(m0 ? 1 : 0, T, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[m0 ? 1 : 0] != T) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!m0) {
                            tla.A(T);
                        } else if (Y(xoaVarArr[0].F) >= 5 || x0(xoaVarArr[0].F)) {
                            tla.E(T);
                        }
                        n(T);
                    }
                    if (T != T(m0 ? 1 : 0, T, false)) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final int V(int i) {
        int i2;
        int i3 = this.f2 + this.g2;
        int Z = Z(i) + pl.M(54.0f) + i3 + this.r2;
        if (i == 9) {
            i2 = pl.M(64.0f);
        } else {
            i2 = 0;
        }
        return Z + i2;
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        if (xoaVar != null && h0(xoaVar.F)) {
            f2 = 0.0f + f;
        }
        xoa xoaVar2 = xoaVarArr[0];
        if (xoaVar2 != null && h0(xoaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void W0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!w0() && !n0()) {
            z = false;
        } else {
            z = true;
        }
        wpa wpaVar = this.h0.x;
        if (wpaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            wpaVar.b(z4);
        }
        wpa wpaVar2 = this.f0.x;
        if (wpaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            wpaVar2.b(z3);
        }
        for (aqa aqaVar : this.o2.values()) {
            zpa zpaVar = aqaVar.c;
            if (zpaVar.s != null) {
                wpa wpaVar3 = zpaVar.x;
                if (z && getClosestTab() == aqaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wpaVar3.b(z2);
            }
        }
        s7 s7Var = this.q0;
        if (s7Var != null) {
            wna wnaVar = this.M0;
            if (wnaVar != null && wnaVar.a() && getSelectedTab() == 11) {
                i = 2131745540;
            } else {
                i = 2131745508;
            }
            s7Var.setSearchFieldHint(ag6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        if (xoaVar != null && t0(xoaVar.F) && xoaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        xoa xoaVar2 = xoaVarArr[0];
        if (xoaVar2 != null && t0(xoaVar2.F) && xoaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        ypa A1;
        fdb fdbVar;
        if (m0(i) && (A1 = A1(i)) != null && (fdbVar = A1.s) != null) {
            return fdbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new c9a(eVar, j, this.p1[1], new pr7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        dna dnaVar = this.c0;
        if (dnaVar != null && (x0(i) || i == 8)) {
            f = dnaVar.getVisibilityFactor() * pl.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        rj.s0(eVar, ag6.M0(2131751555, null), pl.U2(ag6.a0(null, null, 2131744393, getStoriesController().v(i, j))), ag6.M0(2131751555, null), true, new yc2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        hvb resourceProvider = eVar.getResourceProvider();
        tf tfVar = new tf(this, j, i, (byte) 6);
        Pattern pattern = rj.a;
        rj.O(context, eVar, ag6.M0(2131744380, null), ag6.M0(2131744379, null), ag6.M0(2131744378, null), v, 12, ag6.M0(2131745952, null), resourceProvider, tfVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Ci));
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.Ai));
        hashSet.add(Integer.valueOf(lvb.Bi));
        hashSet.add(Integer.valueOf(lvb.K6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.sj));
        hashSet.add(Integer.valueOf(lvb.zi));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.li));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.x7));
        hashSet.add(Integer.valueOf(lvb.t7));
        hashSet.add(Integer.valueOf(lvb.w7));
        hashSet.add(Integer.valueOf(lvb.be));
        hashSet.add(Integer.valueOf(lvb.nd));
    }

    public final void b1(int i, boolean z) {
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr[0].F == i) {
            return;
        }
        xoa xoaVar = xoaVarArr[1];
        xoaVar.F = i;
        xoaVar.setVisibility(0);
        j0();
        E1(true);
        this.k1 = z;
        W0();
        m(!t0(i));
        L1(true);
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                break;
            }
            xoa xoaVar = xoaVarArr[i2];
            if (xoaVar != null) {
                int i4 = xoaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = xoaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void c1(String str) {
        boolean F3 = pl.F3(str);
        e eVar = this.y1;
        if (F3) {
            rj.n0(eVar, str, true, true);
        } else {
            l11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 < xoaVarArr.length) {
                xoa xoaVar = xoaVarArr[i2];
                if (xoaVar != null) {
                    int i3 = xoaVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(xoaVarArr[i2].getTranslationX() / getWidth())) + f;
                    }
                }
                i2++;
            } else {
                return f;
            }
        }
    }

    public int d1() {
        return -1;
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zna znaVar = this.L0;
        if (znaVar != null) {
            canvas.save();
            canvas.translate(znaVar.getX(), znaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        vna vnaVar = this.U0;
        if (vnaVar != null) {
            int i = vnaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(vnaVar.getX(), vnaVar.getY());
                vnaVar.setDrawOverlay(true);
                vnaVar.draw(canvas);
                vnaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.e2 && (view instanceof xoa) && this.i2 < this.g2) {
            canvas.save();
            canvas.clipRect(0, -this.i2, getWidth(), getHeight() + this.h2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            xoa[] xoaVarArr = this.n0;
            float top = xoaVarArr[0].getTop();
            dna dnaVar = this.c0;
            if (dnaVar != null && ((i = xoaVarArr[0].F) == 8 || x0(i))) {
                top -= dnaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + pl.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final int e0(int i) {
        hvb hvbVar = this.I1;
        if (hvbVar != null) {
            return hvbVar.i(i);
        }
        return lvb.w0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        moa moaVar = this.f0;
        if (moaVar != null && moaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.A2.f()) {
                a10.v(ag6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), 2131623982, 36);
                return;
            }
            fdb fdbVar = moaVar.s;
            int i = fdbVar.c;
            ArrayList arrayList2 = fdbVar.g;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            boolean z4 = true;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Integer num = (Integer) arrayList.get(size);
                num.getClass();
                if (z) {
                    if (!arrayList3.contains(num)) {
                        arrayList3.add(0, num);
                    }
                } else if (arrayList3.contains(num)) {
                    arrayList3.remove(num);
                }
            }
            if (arrayList3.size() > kh7.s1(i).n4.A2.f()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (arrayList2.size() != arrayList3.size()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList2.size()) {
                            break;
                        } else if (arrayList2.get(i2) != arrayList3.get(i2)) {
                            z3 = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (z3) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList3);
                    fdbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = kh7.s1(i).j1(fdbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ng2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                a10.v(ag6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), 2131623982, 36);
            } else if (z) {
                c41.b0(eVar).I(2131624055, pl.U2(ag6.G(arrayList.size(), "StoriesPinned", new Object[0])), ag6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                a10.v(ag6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), c41.b0(eVar), 2131624061, 36);
            }
        }
    }

    public final void f(View view) {
        xoa[] xoaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(xoaVarArr[0]), indexOfChild(xoaVarArr[1])) + 1, j0f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        int i;
        xoa xoaVar;
        zma zmaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        zna znaVar = this.L0;
        SparseIntArray sparseIntArray = znaVar.P;
        int i4 = znaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        dna dnaVar = this.c0;
        if (dnaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = dnaVar.getCurrentAlbumId();
                }
            } else {
                lqc lqcVar = dnaVar.b;
                SparseIntArray sparseIntArray2 = lqcVar.c0;
                int i7 = lqcVar.G;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = -1;
                }
                i5 = sparseIntArray2.get(i7 + i3, -1);
            }
            if (i5 == 0) {
                i6 = 8;
            } else if (i5 > 0) {
                i6 = y1(i5).a;
            }
        }
        if (i6 >= 0) {
            if (this.q0 != null && !s()) {
                if (w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = X(0.0f);
                P1(0.0f);
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!q() || !this.F1 || (getClosestTab() != 8 && !x0(getClosestTab())))) {
                xoa[] xoaVarArr = this.n0;
                xoa xoaVar2 = xoaVarArr[0];
                if (xoaVar2 != null && xoaVar2.F == 13 && (zmaVar = this.a0) != null) {
                    sr0 sr0Var = zmaVar.n;
                    if (!z) {
                    }
                }
                xoa xoaVar3 = xoaVarArr[0];
                ana anaVar = this.b0;
                if (xoaVar3 != null && xoaVar3.F == 14 && anaVar != null) {
                    sr0 sr0Var2 = anaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (xoaVar = xoaVarArr[0]) == null || xoaVar.F != 13) && ((anaVar == null || !anaVar.h()) && (dnaVar == null || !dnaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    znaVar.setEnabled(false);
                    xoa xoaVar4 = xoaVarArr[1];
                    xoaVar4.F = i6;
                    xoaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth());
                    } else {
                        xoaVarArr[1].setTranslationX(-xoaVarArr[0].getMeasuredWidth());
                    }
                    X0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final SpannableStringBuilder g() {
        if (this.c2 == null) {
            this.c2 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.c2;
            if (o0) {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131746376, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new no2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) ag6.M0(2131744407, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        e97 e97Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                sparseArrayArr = this.c1;
                if (i2 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i2)));
                i2++;
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList.get(i3);
                i3++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (e97Var = (e97) sparseArrayArr[i].get(num.intValue())) != null && (message = e97Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public SparseArray<e97> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        xoa xoaVar;
        xoa xoaVar2;
        boolean z;
        boolean z2;
        fdb fdbVar;
        fdb fdbVar2;
        float f = 1.0f;
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null && (xoaVar2 = xoaVarArr[1]) != null && xoaVar.w != null && xoaVar2.w != null) {
            int i = xoaVar.F;
            int i2 = xoaVar2.F;
            if (!x0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!x0(i2) && i2 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - xoaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - xoaVarArr[1].w.getVisibilityFactor();
                ypa A1 = A1(xoaVarArr[0].F);
                if (i == 8 || (A1 != null && (fdbVar2 = A1.s) != null && fdbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                ypa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (fdbVar = A12.s) == null || fdbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pl.T1(visibilityFactor, f, Math.abs(xoaVarArr[0].getTranslationX() / xoaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        if (xoaVar != null && xoaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return xoaVarArr[1].F;
            }
            if (Math.abs(xoaVarArr[1].getTranslationX()) < xoaVarArr[1].getMeasuredWidth() / 2.0f) {
                return xoaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public td9 getCurrentListView() {
        koa koaVar;
        xoa xoaVar = this.n0[0];
        int i = xoaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (koaVar = this.W) != null) {
            return koaVar.a.A0;
        }
        return xoaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.w1[0].q;
    }

    public TextView getSaveItem() {
        return this.t0;
    }

    public s7 getSearchItem() {
        return this.q0;
    }

    public x89 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSectionContentAboveTop() {
        if (this.e2) {
            return Math.min(this.i2, this.g2);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        dna dnaVar = this.c0;
        if (dnaVar != null && currentTabId == 8) {
            int currentAlbumId = dnaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return y1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i < xoaVarArr.length) {
                xoa xoaVar = xoaVarArr[i];
                if (xoaVar != null) {
                    f = ((1.0f - Math.abs(xoaVar.getTranslationX() / getWidth())) * xoaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        arrayList.add(new lwb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.z6));
        int i = lvb.z8;
        arrayList.add(new lwb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        s7 s7Var = this.x0;
        if (s7Var != null) {
            arrayList.add(new lwb(s7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        s7 s7Var2 = this.w0;
        if (s7Var2 != null) {
            arrayList.add(new lwb(s7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = lvb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new lwb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (kwb) null, i2));
        arrayList.add(new lwb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (kwb) null, lvb.xi));
        zna znaVar = this.L0;
        arrayList.add(new lwb(znaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.wi));
        arrayList.add(new lwb(znaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.vi));
        arrayList.add(new lwb(znaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.yi));
        vna vnaVar = this.U0;
        if (vnaVar != null) {
            arrayList.add(new lwb(vnaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (kwb) null, lvb.v7));
            arrayList.add(new lwb(vnaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (kwb) null, lvb.u7));
            arrayList.add(new lwb(vnaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (kwb) null, lvb.y7));
            arrayList.add(new lwb(vnaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (kwb) null, lvb.A7));
        }
        final int i3 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i3 < xoaVarArr.length) {
                kwb kwbVar = new kwb() {
                    @Override
                    public final void b() {
                        xoa[] xoaVarArr2 = bqa.this.n0;
                        int i4 = i3;
                        hna hnaVar = xoaVarArr2[i4].h;
                        if (hnaVar != null) {
                            int childCount = hnaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = xoaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof gqa) {
                                    gqa gqaVar = (gqa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        gqaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof t19) {
                                    ((t19) childAt).y(0);
                                } else if (childAt instanceof kic) {
                                    ((kic) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new lwb(xoaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
                arrayList.add(new lwb(xoaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i6));
                arrayList.add(new lwb(xoaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
                int i4 = lvb.h6;
                arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, i4));
                arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, kwbVar, lvb.n6));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.O7));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.P7));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.Q7));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.R7));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.S7));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.T7));
                arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.U7));
                int i5 = lvb.i7;
                arrayList.add(new lwb(xoaVarArr[i3].h, 8192, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i5));
                int i6 = lvb.k7;
                arrayList.add(new lwb(xoaVarArr[i3].h, 16384, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i6));
                arrayList.add(new lwb(xoaVarArr[i3].h, 8, new Class[]{vla.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (kwb) null, lvb.qj));
                arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, i4));
                arrayList.add(new lwb(xoaVarArr[i3].h, 8192, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i5));
                arrayList.add(new lwb(xoaVarArr[i3].h, 16384, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i6));
                arrayList.add(new lwb(xoaVarArr[i3].h, 8192, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i5));
                arrayList.add(new lwb(xoaVarArr[i3].h, 16384, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i6));
                arrayList.add(new lwb(xoaVarArr[i3].h, 8192, new Class[]{gqa.class}, (Paint) null, (Drawable[]) null, kwbVar, i5));
                arrayList.add(new lwb(xoaVarArr[i3].h, 16384, new Class[]{gqa.class}, (Paint) null, (Drawable[]) null, kwbVar, i6));
                arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{sy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (kwb) null, lvb.Ci));
                arrayList.add(new lwb(xoaVarArr[i3].h, 8192, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, kwbVar, i5));
                arrayList.add(new lwb(xoaVarArr[i3].h, 16384, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, kwbVar, i6));
                arrayList.add(new lwb(xoaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (kwb) null, lvb.b7));
                arrayList.add(new lwb(xoaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
                arrayList.add(new lwb(xoaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.r2;
    }

    public final void h(apa apaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = bjc.p(kh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = ne2.K(kh7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        wx6.v(sb, kh7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        apaVar.X(2131231764, new ts9(this, sb2, eVar, (byte) 20), ag6.M0(2131744386, null), false, true);
    }

    public final boolean h0(int i) {
        if (i != 0) {
            if (((i != 8 && !x0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.b0 == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void h1(yd9 yd9Var) {
        if (yd9Var instanceof vpa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (yd9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            kpa kpaVar = this.Q;
            if (yd9Var == kpaVar) {
                kpaVar.r = null;
            }
        }
    }

    public final void i(apa apaVar) {
        float f;
        final View[] viewArr = {apaVar.X(2131232446, new Runnable(this) {
            public final bqa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                bqa bqaVar = this.b;
                switch (b) {
                    case 0:
                        bqaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        bqaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ag6.M0(2131748393, null), false, false), apaVar.X(2131232447, new Runnable(this) {
            public final bqa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                bqa bqaVar = this.b;
                switch (b) {
                    case 0:
                        bqaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        bqaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ag6.M0(2131748392, null), false, false)};
        View view = viewArr[0];
        float f2 = 0.5f;
        if (view != null) {
            view.setEnabled(t());
            View view2 = viewArr[0];
            if (t()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view2.setAlpha(f);
        }
        View view3 = viewArr[1];
        if (view3 != null) {
            view3.setEnabled(w());
            View view4 = viewArr[1];
            if (w()) {
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        ana anaVar = this.b0;
        if (anaVar != null && anaVar.h()) {
            return anaVar.g();
        }
        dna dnaVar = this.c0;
        if (dnaVar != null && dnaVar.f) {
            if (!dnaVar.a()) {
                ypa reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.N1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 < xoaVarArr.length) {
                hna hnaVar = xoaVarArr[i2].h;
                if (hnaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < hnaVar.getChildCount(); i5++) {
                        View childAt = hnaVar.getChildAt(i5);
                        if (childAt instanceof fqa) {
                            fqa fqaVar = (fqa) childAt;
                            int messageId = fqaVar.getMessageId();
                            i4 = fqaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof vla) {
                            vla vlaVar = (vla) childAt;
                            int f1 = vlaVar.getMessage().f1();
                            i4 = vlaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof qla) {
                            qla qlaVar = (qla) childAt;
                            i3 = qlaVar.getMessage().f1();
                            i4 = qlaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = xoaVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            ypa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((e97) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            qpa[] qpaVarArr = this.w1;
                            if (i6 < qpaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= qpaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((e97) qpaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = qpaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((g96) hnaVar.getLayoutManager()).g1(i, (-xoaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                xoa xoaVar = xoaVarArr[i2];
                                xoaVar.r.g1(i, (-xoaVar.h.getPaddingTop()) + i4);
                            }
                        }
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void j(hna hnaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = hnaVar.getChildCount();
        vn4 vn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hnaVar.getChildAt(i2);
            if (childAt instanceof vn4) {
                vn4Var = childAt;
            }
        }
        if (vn4Var != null) {
            hnaVar.removeView(vn4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new eoa(this, hnaVar, sparseBooleanArray, vn4Var, i));
    }

    public final void j0() {
        pl.r(this.P0);
        em1 em1Var = this.N0;
        if (em1Var.getTag() == null) {
            return;
        }
        em1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(em1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(em1Var, View.TRANSLATION_Y, (-pl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(j63.g);
        this.O0.addListener(new coa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        zna znaVar;
        if (!this.R1 && (znaVar = this.L0) != null) {
            znaVar.g(null, i, znaVar.Q.get(i));
        }
    }

    @Override
    public final void k(mh3 mh3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(mh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            ujb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = mh3Var.getDialogId();
            udb a = udb.a((td9) mh3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = pl.M(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        int i2;
        zna znaVar = this.L0;
        if (znaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            znaVar.i(f, i2);
        }
        dna dnaVar = this.c0;
        if (dnaVar != null) {
            lqc lqcVar = dnaVar.b;
            if (x0(i)) {
                lqcVar.g(f, x1(i));
            } else if (i == 8) {
                lqcVar.g(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof ui5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i < xoaVarArr.length) {
                xoa xoaVar = xoaVarArr[i];
                if (xoaVar.F != 7 || xoaVar.h.getAdapter() == null || xoaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    poa poaVar = this.d0;
                    poaVar.d = chatFull;
                    poaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < xoaVarArr.length; i2++) {
                    xoa xoaVar2 = xoaVarArr[i2];
                    if (xoaVar2.F == 7 && xoaVar2.h.getAdapter() != null) {
                        pl.r2(xoaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        x89 x89Var = this.v0;
        if (x89Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && x89Var.getAnimatedDrawable().b0 < 20) {
                x89Var.getAnimatedDrawable().L(0);
            } else {
                u89 animatedDrawable = x89Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            x89Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        xoa[] xoaVarArr;
        boolean z;
        boolean z2;
        this.e2 = true;
        this.f2 = i;
        this.g2 = i2;
        this.h2 = i3;
        this.d2 = i4;
        p();
        ana anaVar = this.b0;
        if (anaVar != null) {
            if (anaVar.M != i2 || anaVar.N != i3) {
                anaVar.M = i2;
                anaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                anaVar.setClipChildren(z);
                sr0 sr0Var = anaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sr0Var.setClipChildren(z2);
                anaVar.p();
            }
            K1();
        }
        for (xoa xoaVar : this.n0) {
            if (xoaVar != null) {
                xoaVar.setClipChildren(false);
                M1(xoaVar);
                setPageOverscan(xoaVar.h);
                setPageOverscan(xoaVar.n);
                int paddingTop = xoaVar.h.getPaddingTop();
                hna hnaVar = xoaVar.h;
                int paddingLeft = hnaVar.getPaddingLeft();
                hna hnaVar2 = xoaVar.h;
                int V = V(xoaVar.F);
                hnaVar2.h3 = V;
                int paddingRight = xoaVar.h.getPaddingRight();
                hna hnaVar3 = xoaVar.h;
                int U = U(w0());
                hnaVar3.i3 = U;
                hnaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - xoaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(xoaVar.h, new fma(xoaVar, paddingTop2, (byte) 1));
                }
                xoaVar.w.setPadding(0, i, 0, i4);
                koa koaVar = this.W;
                if (koaVar != null && koaVar.getParent() == xoaVar) {
                    o1(pl.M(56.0f) + i, koaVar);
                }
                zma zmaVar = this.a0;
                if (zmaVar != null && zmaVar.getParent() == xoaVar) {
                    o1(i, zmaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        xoa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            woa woaVar = R.n;
            if (m0) {
                woaVar.setAdapter(B1(this.s1));
            } else {
                woaVar.setAdapter(this.L);
            }
            woa woaVar2 = R.n;
            int paddingLeft = woaVar2.getPaddingLeft();
            woa woaVar3 = R.n;
            int V = V(R.F);
            woaVar3.h3 = V;
            int paddingRight = R.n.getPaddingRight();
            woa woaVar4 = R.n;
            int U = U(w0());
            woaVar4.i3 = U;
            woaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                xoa[] xoaVarArr = this.n0;
                if (i3 >= xoaVarArr.length) {
                    break;
                }
                xoa xoaVar = xoaVarArr[i3];
                if (xoaVar != null && ((i2 = xoaVar.F) == 0 || m0(i2))) {
                    pl.X3(xoaVarArr[i3].h);
                }
                i3++;
            }
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            i1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new yna(this, R, (byte) 1));
            ofFloat.addListener(new kx0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(j63.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(int i, boolean z) {
        this.D0.a(i, z);
        nsa nsaVar = this.I;
        if (nsaVar != null) {
            nsaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = kh7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i < xoaVarArr.length) {
                hna hnaVar = xoaVarArr[i].h;
                if (hnaVar != null) {
                    hnaVar.getViewTreeObserver().addOnPreDrawListener(new foa(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!E() && !this.L0.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        bqa bqaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        roa roaVar = this.G1;
        if (roaVar.e() != null) {
            i3 = roaVar.e().getHeight();
        } else {
            i3 = 0;
        }
        if (i3 == 0) {
            i3 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, i3);
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt instanceof xoa) {
                    bqaVar = this;
                    i4 = i;
                    bqaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    hna hnaVar = ((xoa) childAt).h;
                    hnaVar.setPadding(0, hnaVar.f3, 0, hnaVar.g3);
                } else {
                    bqaVar = this;
                    i4 = i;
                    i5 = i2;
                    bqaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = bqaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                bqaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = bqaVar;
            i = i4;
            i2 = i5;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int i2;
        boolean z2 = false;
        if (!this.R1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !E() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ok5 ok5Var = this.H1;
                    if (ok5Var != null) {
                        ok5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= pl.M(90.0f) + this.f2) {
                        this.z1 = motionEvent.getPointerId(0);
                        this.B1 = true;
                        this.C1 = (int) motionEvent.getX();
                        this.D1 = (int) motionEvent.getY();
                        this.E1.clear();
                        return this.A1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.z1) {
                    int x = (int) (motionEvent.getX() - this.C1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.D1);
                    boolean z3 = this.A1;
                    xoa[] xoaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            xoaVarArr[0].setTranslationX(0.0f);
                            xoa xoaVar = xoaVarArr[1];
                            if (this.k1) {
                                i2 = xoaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -xoaVarArr[0].getMeasuredWidth();
                            }
                            xoaVar.setTranslationX(i2);
                            k1(0.0f, xoaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            f1(motionEvent, z2);
                        }
                    } else if (this.A1) {
                        xoaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            xoaVarArr[1].setTranslationX(x - xoaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / xoaVarArr[0].getMeasuredWidth();
                        if (!s()) {
                            this.r0 = 0.0f;
                        } else {
                            this.r0 = X(abs2);
                            P1(abs2);
                            float W = W(abs2);
                            this.s0 = W;
                            if (W != 0.0f && s() && !n0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.u0.setVisibility(i);
                        }
                        L1(false);
                        k1(abs2, xoaVarArr[1].F);
                        X0(getTabProgress());
                        W0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    w1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final void p() {
        int i = this.f2;
        int i2 = this.r2;
        o1((pl.M(6.666f) + i) - y2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(pl.M(52.0f) + i + i2, this.N0);
        o1(pl.M(4.0f) + i + i2, this.M0);
        o1(pl.M(48.0f) + i + i2, this.c0);
        if (this.n2 != i2) {
            this.n2 = i2;
            Runnable runnable = this.m2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean p0() {
        e eVar;
        if (this.g1 != null && (eVar = this.y1) != null) {
            return ne2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public void p1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            nsa nsaVar = this.I;
            if (nsaVar != null) {
                if (z) {
                    R1();
                    nsaVar.f0();
                } else {
                    nsaVar.L();
                }
                C(true, true);
                return;
            }
            AnimatorSet animatorSet = this.T1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.T1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.T1.setDuration(180L);
            this.T1.addListener(new b8a((byte) 2, this, z));
            this.T1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean q() {
        boolean o0 = o0();
        long j = this.m1;
        e eVar = this.y1;
        if (o0) {
            TLRPC.User X1 = kh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            if (X1 == null || !X1.bot || !X1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!w0()) {
            if (eVar == null || !eVar.getMessagesController().O1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean q0() {
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return false;
            }
            xoa xoaVar = xoaVarArr[i];
            if (xoaVar != null) {
                hna hnaVar = xoaVar.h;
                if (hnaVar == null || !hnaVar.e0()) {
                    woa woaVar = xoaVarArr[i].n;
                    if (woaVar != null && woaVar.e0()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean r0() {
        if (!s0()) {
            int closestTab = getClosestTab();
            if (q() && this.F1) {
                if (closestTab == 8 || closestTab == 13 || x0(closestTab)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof ui5);
    }

    public final boolean s0() {
        ana anaVar = this.b0;
        if (anaVar == null || !anaVar.h()) {
            dna dnaVar = this.c0;
            if (dnaVar != null && dnaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        dna dnaVar = this.c0;
        if (x1 != i) {
            if (dnaVar != null) {
                dnaVar.b.e(i, dnaVar.d.i(i));
                return;
            }
            return;
        }
        dnaVar.setReorderingAlbums(true);
        aqa y1 = y1(i);
        zpa zpaVar = y1.c;
        xoa R = R(y1.a);
        if (R == null) {
            return;
        }
        hna hnaVar = R.h;
        for (int i2 = 0; i2 < hnaVar.getChildCount(); i2++) {
            View childAt = hnaVar.getChildAt(i2);
            if (childAt instanceof fqa) {
                ((fqa) childAt).l(true, true);
            }
        }
        if (zpaVar != null) {
            if (!zpaVar.y) {
                zpaVar.y = true;
            }
            this.N1 = zpaVar.P();
        }
        L1(true);
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.g1;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.g1 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.f1 == 0) {
                this.f1 = -j;
                int i2 = 0;
                while (true) {
                    qpa[] qpaVarArr = this.w1;
                    if (i2 >= qpaVarArr.length) {
                        break;
                    }
                    if (qpaVarArr[i2].b[1].size() == 0) {
                        qpa qpaVar = qpaVarArr[i2];
                        qpaVar.j[1] = this.g1.migrated_from_max_id;
                        qpaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            zna znaVar = this.L0;
            if (znaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                znaVar.setInitialTabId(i);
            }
            S1(true);
            E1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(ok5 ok5Var) {
        this.H1 = ok5Var;
    }

    public void setMergeDialogId(long j) {
        this.f1 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.a1;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            }
            i++;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (iArr2[0] >= 0) {
            K0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.m2 = runnable;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.Q1 = i2;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i6 >= xoaVarArr.length) {
                break;
            }
            xoaVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        ul3 ul3Var = this.S0;
        if (ul3Var != null) {
            if (ul3Var != null) {
                ul3Var.setTranslationY(this.Q1);
            }
        } else {
            vna vnaVar = this.U0;
            if (vnaVar != null) {
                vnaVar.setTranslationY(pl.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        em1 em1Var = this.N0;
        if (em1Var.getTag() == null) {
            i5 = -pl.M(48.0f);
        }
        em1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(n25 n25Var) {
        xoa[] xoaVarArr;
        this.j2 = n25Var;
        ana anaVar = this.b0;
        if (anaVar != null) {
            anaVar.setGlassEngine(n25Var);
        }
        for (xoa xoaVar : this.n0) {
            if (xoaVar != null) {
                xoaVar.h.setCaptureSectionsDecoratorAllowed(true);
                n25Var.b(xoaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            xoa[] xoaVarArr = this.n0;
            if (xoaVarArr != null) {
                for (xoa xoaVar : xoaVarArr) {
                    if (xoaVar != null) {
                        hna hnaVar = xoaVar.h;
                        int paddingLeft = hnaVar.getPaddingLeft();
                        hna hnaVar2 = xoaVar.h;
                        int i2 = hnaVar2.f3;
                        int paddingRight = hnaVar2.getPaddingRight();
                        hna hnaVar3 = xoaVar.h;
                        int U = U(w0());
                        hnaVar3.i3 = U;
                        hnaVar.setPadding(paddingLeft, i2, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.i2 != i) {
            this.i2 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.d != z) {
            this.d = z;
            int i = 0;
            while (true) {
                xoa[] xoaVarArr = this.n0;
                if (i < xoaVarArr.length) {
                    I1(xoaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.h1;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = userFull;
        S1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            j1(8);
        }
    }

    public void setVisibleHeight(int i) {
        float f;
        this.S1 = i;
        int i2 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (xoaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, pl.M(f)))) / 2.0f;
            xoaVarArr[i2].w.setTranslationY(f2);
            xoaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        zma zmaVar = this.a0;
        if (zmaVar != null) {
            zmaVar.setVisibleHeight(i);
        }
        ana anaVar = this.b0;
        if (anaVar != null) {
            anaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        xoa xoaVar;
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null) {
            boolean m0 = m0(xoaVar.F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0(int i) {
        if (i == 7) {
            return this.G1.Y();
        }
        if (!u0() && i != 0 && !m0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void t1(boolean z) {
        xoa[] xoaVarArr;
        xoa xoaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                xoaVarArr = this.n0;
                if (i < xoaVarArr.length) {
                    int i2 = xoaVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    xoaVar = null;
                    break;
                }
            }
            xoaVar = xoaVarArr[i];
            if (xoaVar != null) {
                int i3 = xoaVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        xoaVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        woa woaVar = xoaVar.n;
                        if (m02) {
                            woaVar.setAdapter(B1(this.s1));
                        } else {
                            woaVar.setAdapter(this.L);
                        }
                        woa woaVar2 = xoaVar.n;
                        woaVar2.setPadding(woaVar2.getPaddingLeft(), V(this.s1), xoaVar.n.getPaddingRight(), U(w0()));
                        xoaVar.r.x1(T);
                        xoaVar.n.c0();
                        xoaVar.r.O = new xna(this, xoaVar, (byte) 0);
                        pl.X3(xoaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (xoa xoaVar2 : xoaVarArr) {
                                if (xoaVar2.F == this.s1) {
                                    xoaVar2.r.g1(this.s, this.w - xoaVar2.n.getPaddingTop());
                                }
                            }
                            return;
                        }
                        i1();
                    }
                }
            }
        }
    }

    public boolean u0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i < xoaVarArr.length) {
                int childCount = xoaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = xoaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof sy2) {
                        ImageReceiver photoImage = ((sy2) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.u0 = true;
                            photoImage.w0(false);
                        } else {
                            photoImage.u0 = false;
                            photoImage.x0();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        xoa[] xoaVarArr;
        try {
            this.J1.a(e0(lvb.d6));
            ee0 ee0Var = this.G0;
            if (ee0Var != null) {
                ee0Var.a(e0(lvb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(lvb.y8));
            }
            G1();
            invalidate();
            for (xoa xoaVar : this.n0) {
                if (xoaVar != null && xoaVar.M) {
                    xoaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z2;
        aqa y1 = y1(x1(getClosestTab()));
        zpa zpaVar = y1.c;
        if (zpaVar != null && zpaVar.s != null) {
            ArrayList P = zpaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.N1 == null || z2) {
                    zpaVar.s.C(P, true);
                }
            } else if (z2) {
                zpaVar.s.C(this.N1, false);
                zpaVar.f();
            }
        }
        this.N1 = null;
        dna dnaVar = this.c0;
        if (z) {
            dnaVar.setReorderingAlbums(false);
        } else {
            dnaVar.d(false, false);
        }
        xoa R = R(y1.a);
        if (R != null) {
            hna hnaVar = R.h;
            for (int i = 0; i < hnaVar.getChildCount(); i++) {
                View childAt = hnaVar.getChildAt(i);
                if (childAt instanceof fqa) {
                    ((fqa) childAt).l(false, true);
                }
            }
        }
        if (zpaVar != null && zpaVar.y) {
            zpaVar.y = false;
        }
    }

    public final boolean w() {
        xoa xoaVar;
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null && (!this.n1 || !m0(xoaVar.F))) {
            boolean m0 = m0(xoaVarArr[0].F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public boolean w0() {
        return false;
    }

    public final void w1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        xoa xoaVar;
        xoa xoaVar2;
        int measuredWidth2;
        xoa xoaVar3;
        xoa xoaVar4;
        boolean z2;
        VelocityTracker velocityTracker = this.E1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.V0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.E1.getXVelocity();
                f2 = this.E1.getYVelocity();
                if (!this.A1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.A1) {
                xoa[] xoaVarArr = this.n0;
                float x = xoaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < xoaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new saa(this, (byte) 5));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(xoaVarArr[1], property, xoaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(xoaVarArr[1], property, -xoaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = xoaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], property, -xoaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(xoaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], property, xoaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(xoaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(w2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new coa(this, (byte) 1));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                W0();
            } else {
                this.B1 = false;
                setHeaderEnabled(true);
                this.L0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.E1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.E1 = null;
            }
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        xoa[] xoaVarArr;
        td9 td9Var;
        zma zmaVar;
        koa koaVar;
        ana anaVar;
        View[] viewPages;
        for (xoa xoaVar : this.n0) {
            if (xoaVar != null && xoaVar.getVisibility() == 0) {
                if (xoaVar.P != null) {
                    RectF rectF2 = this.l2;
                    if (pqc.c(xoaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        xoaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (xoaVar.F == 14 && (anaVar = this.b0) != null && anaVar.getParent() == xoaVar) {
                    for (View view : anaVar.h.getViewPages()) {
                        if ((view instanceof s09) && view.getVisibility() == 0) {
                            wa waVar = ((s09) view).f;
                            sl0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    if (xoaVar.F == 12 && (koaVar = this.W) != null && koaVar.getParent() == xoaVar) {
                        td9Var = koaVar.a.A0;
                    } else if (xoaVar.F == 13 && (zmaVar = this.a0) != null && zmaVar.getParent() == xoaVar) {
                        td9Var = zmaVar.getCurrentListView();
                    } else {
                        td9Var = xoaVar.h;
                    }
                    if (td9Var != null && td9Var.getVisibility() == 0) {
                        sl0.a(td9Var, canvas, rectF, td9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        aqa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            ana anaVar = this.b0;
            if (anaVar == null || !anaVar.h()) {
                dna dnaVar = this.c0;
                if ((dnaVar == null || !dnaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final aqa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.o2;
        aqa aqaVar = (aqa) hashMap.get(valueOf);
        if (aqaVar == null) {
            aqa aqaVar2 = new aqa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), aqaVar2);
            this.p2.put(Integer.valueOf(aqaVar2.a), Integer.valueOf(i));
            return aqaVar2;
        }
        return aqaVar;
    }

    public final void z() {
        zna znaVar = this.L0;
        if (!znaVar.d(znaVar.getCurrentTabId())) {
            int firstTabId = znaVar.getFirstTabId();
            znaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        qpa[] qpaVarArr = this.w1;
        qpaVarArr[i].a.clear();
        qpaVarArr[i].b[0].clear();
        qpaVarArr[i].b[1].clear();
        qpa qpaVar = qpaVarArr[i];
        qpaVar.j[0] = i2;
        qpaVar.i[0] = false;
        qpaVar.l = false;
        qpaVar.m = i3;
        qpaVar.n = (qpaVar.e() - i3) - 1;
        qpa qpaVar2 = qpaVarArr[i];
        if (qpaVar2.n < 0) {
            qpaVar2.n = 0;
        }
        qpaVar2.k = i2;
        qpaVar2.o = true;
        qpaVar2.g = false;
        qpaVar2.p++;
        xoa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                xoa[] xoaVarArr = this.n0;
                if (i4 < xoaVarArr.length) {
                    xoa xoaVar = xoaVarArr[i4];
                    if (xoaVar.F == i) {
                        xoaVar.x.g1(Math.min(qpaVarArr[i].e() - 1, qpaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final aqa z1(int i) {
        Integer num = (Integer) this.p2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (aqa) this.o2.get(num);
    }

    public void N0(SparseArray sparseArray) {
    }

    public void O0() {
    }

    public void U0() {
    }

    public void V0(boolean z) {
    }

    public int g1(int i) {
        return i;
    }

    @Override
    public final void o(mh3 mh3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(mh3 mh3Var) {
    }

    @Override
    public final void v(mh3 mh3Var) {
    }
}
