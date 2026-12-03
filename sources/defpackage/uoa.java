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
public abstract class uoa extends FrameLayout implements ptb, as7, jh3, gc9 {
    public static final int[] v2 = {0, 1, 2, 4};
    public static final xh3 w2 = new xh3((byte) 3);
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
    public final mn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final ee0 G0;
    public final jna G1;
    public final a H;
    public final ArrayList H0;
    public gk5 H1;
    public final bra I;
    public final ArrayList I0;
    public final stb I1;
    public final ira J;
    public final ArrayList J0;
    public final z25 J1;
    public final bna K;
    public final ArrayList K0;
    public final hea K1;
    public final ooa L;
    public final rma L0;
    public boolean L1;
    public final ioa M;
    public final oma M0;
    public final co M1;
    public final hoa N;
    public final fm1 N0;
    public ArrayList N1;
    public final hoa O;
    public AnimatorSet O0;
    public q49 O1;
    public final hoa P;
    public final vka P0;
    public final era P1;
    public final coa Q;
    public final ArrayList Q0;
    public int Q1;
    public final kna R;
    public float R0;
    public boolean R1;
    public final ina S;
    public final vl3 S0;
    public int S1;
    public final gna T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final foa U;
    public final nma U0;
    public final SparseArray U1;
    public final goa V;
    public final int V0;
    public long V1;
    public final cna W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final yma Y1;
    public ga9 Z0;
    public qbb Z1;
    public boolean a;
    public final rla a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final sla b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final vla c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final hna d0;
    public int d1;
    public int d2;
    public int e;
    public final jy5 e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public final ena f0;
    public long f1;
    public int f2;
    public final roa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final qla h0;
    public TLRPC.UserFull h1;
    public int h2;
    public final roa i0;
    public AnimatorSet i1;
    public int i2;
    public final qna j0;
    public boolean j1;
    public f25 j2;
    public final qna k0;
    public boolean k1;
    public float k2;
    public final qna l0;
    public boolean l1;
    public final RectF l2;
    public final nna m0;
    public final long m1;
    public Runnable m2;
    public float n;
    public final pna[] n0;
    public boolean n1;
    public int n2;
    public final r7 o0;
    public boolean o1;
    public final HashMap o2;
    public final r7 p0;
    public final int[] p1;
    public final HashMap p2;
    public final r7 q0;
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
    public final bma u1;
    public int u2;
    public final o79 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final joa[] w1;
    public int x;
    public final r7 x0;
    public final moa x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public uoa(Context context, long j, moa moaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, jna jnaVar, int i4, stb stbVar, jm0 jm0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        bra braVar;
        boolean z;
        jm0 jm0Var2;
        boolean z2;
        ?? r14;
        uoa uoaVar;
        boolean z3;
        pna pnaVar;
        xla xlaVar;
        wb9 wb9Var;
        r7 a;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        TL_bots.BotInfo botInfo;
        uoa uoaVar2 = this;
        Context context2 = context;
        TLRPC.ChatFull chatFull2 = chatFull;
        stb stbVar2 = stbVar;
        uoaVar2.y = new Rect();
        uoaVar2.n0 = new pna[2];
        uoaVar2.H0 = new ArrayList(10);
        uoaVar2.I0 = new ArrayList(10);
        uoaVar2.J0 = new ArrayList(10);
        uoaVar2.K0 = new ArrayList(10);
        uoaVar2.P0 = new vka(uoaVar2, (byte) 14);
        uoaVar2.Q0 = new ArrayList();
        uoaVar2.W0 = new Paint();
        uoaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        uoaVar2.n1 = false;
        uoaVar2.o1 = false;
        uoaVar2.p1 = new int[]{3, 3};
        uoaVar2.u1 = new bma(uoaVar2);
        uoaVar2.v1 = -5.0f;
        uoaVar2.w1 = new joa[9];
        uoaVar2.M1 = new co((byte) 0);
        uoaVar2.U1 = new SparseArray();
        uoaVar2.X1 = -1;
        uoaVar2.Y1 = new yma(uoaVar2);
        uoaVar2.a2 = 0.0f;
        uoaVar2.i2 = Integer.MAX_VALUE;
        uoaVar2.l2 = new RectF();
        uoaVar2.n2 = -1;
        uoaVar2.o2 = new HashMap();
        uoaVar2.p2 = new HashMap();
        uoaVar2.s2 = true;
        z25 z25Var = new z25();
        uoaVar2.J1 = z25Var;
        z25Var.a(uoaVar2.e0(wtb.d6));
        jm0 jm0Var3 = jm0Var == null ? new jm0(z25Var, z25Var, z25Var) : jm0Var;
        uoaVar2.F = i4;
        uoaVar2.I1 = stbVar2;
        mn4 mn4Var = new mn4(context2);
        uoaVar2.E = mn4Var;
        mn4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        uoaVar2.x1 = moaVar;
        uoaVar2.G1 = jnaVar;
        int[] iArr = moaVar.c;
        long j2 = moaVar.s;
        uoaVar2.G = j2;
        int i10 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i10 == 0 ? i : 0, iArr[7], iArr[8]};
        uoaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                uoaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                uoaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || uoaVar2.w0()))) {
                uoaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                uoaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i11 = iArr2[1];
                    i5 = -1;
                    if (i11 == -1 || i11 > 0) {
                        uoaVar2.b1 = 1;
                    }
                } else {
                    i5 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i9 = iArr2[5]) == i5 || i9 > 0)) {
                    uoaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i8 = iArr2[3]) == i5 || i8 > 0)) {
                    uoaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i7 = iArr2[4]) == i5 || i7 > 0)) {
                    uoaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i6 = iArr2[2]) == i5 || i6 > 0)) {
                    uoaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || uoaVar2.w0())) {
                    uoaVar2.b1 = uoaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i12 = -1;
                    if (i2 != -1 && i10 == 0) {
                        uoaVar2.b1 = i2;
                    } else {
                        int i13 = 0;
                        while (true) {
                            int[] iArr3 = uoaVar2.a1;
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
                        uoaVar2.b1 = i13;
                    }
                } else {
                    uoaVar2.b1 = 14;
                }
            }
        } else {
            uoaVar2.b1 = i2;
        }
        uoaVar2.X0(i2);
        uoaVar2.g1 = chatFull2;
        uoaVar2.h1 = userFull;
        if (chatFull2 != null) {
            uoaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        uoaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            joa[] joaVarArr = uoaVar2.w1;
            if (i15 >= joaVarArr.length) {
                break;
            }
            joaVarArr[i15] = new joa();
            uoaVar2.w1[i15].j[0] = vh3.B(uoaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            uoaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            uoaVar2.L(i15);
            if (uoaVar2.f1 != 0 && uoaVar2.g1 != null && uoaVar2.w1[i15].b[1].size() == 0) {
                joa joaVar = uoaVar2.w1[i15];
                joaVar.j[1] = uoaVar2.g1.migrated_from_max_id;
                joaVar.i[1] = false;
            }
            i15++;
        }
        uoaVar2.y1 = eVar;
        uoaVar2.H = eVar.getActionBar();
        uoaVar2.I = eVar.getSimpleActionBar();
        uoaVar2.p1[0] = uoaVar2.d1() <= 0 ? mka.o1 : uoaVar2.d1();
        uoaVar2.p1[1] = uoaVar2.d1() <= 0 ? mka.p1 : uoaVar2.d1();
        es7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar = new hea(notificationCenter, uoaVar2);
        heaVar.b(es7.V);
        heaVar.b(es7.v);
        heaVar.b(1);
        heaVar.b(es7.J);
        heaVar.b(es7.f2);
        heaVar.b(es7.g2);
        heaVar.b(es7.h2);
        heaVar.b(es7.A5);
        heaVar.b(es7.y5);
        heaVar.b(es7.g3);
        heaVar.b(es7.h3);
        heaVar.b(es7.r);
        heaVar.b(es7.H3);
        heaVar.b(es7.Y3);
        heaVar.b(es7.f1);
        uoaVar2.K1 = heaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                mma mmaVar = new mma(uoaVar2, context2);
                mmaVar.U.c();
                uoaVar2.J0.add(mmaVar);
            }
        }
        uoaVar2.V0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        uoaVar2.Y0 = false;
        uoaVar2.Z0 = null;
        oma omaVar = uoaVar2.M0;
        if (omaVar != null) {
            omaVar.g(false);
        }
        uoaVar2.X0 = false;
        Drawable drawable = context2.getResources().getDrawable(2131232555);
        uoaVar2.B0 = drawable;
        uub.x(uoaVar2, drawable, wtb.b7, stbVar2, PorterDuff.Mode.MULTIPLY);
        rma rmaVar = uoaVar2.L0;
        int currentTabId = rmaVar != null ? rmaVar.getCurrentTabId() : i2;
        rma rmaVar2 = new rma(uoaVar2, context2, uoaVar2.I1);
        int i17 = uoaVar2.b1;
        if (i17 != -1) {
            rmaVar2.setInitialTabId(i17);
            uoaVar2.b1 = -1;
        }
        rmaVar2.c0 = (short) 320;
        int i18 = wtb.wi;
        int i19 = wtb.vi;
        rmaVar2.M = i18;
        rmaVar2.N = i19;
        rmaVar2.updateColors();
        rmaVar2.setUseMinimalWidth(true);
        rmaVar2.setDelegate(new tma(uoaVar2));
        uoaVar2.L0 = rmaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            uoaVar2.c1[i20].clear();
        }
        uoaVar2.d1 = 0;
        uoaVar2.Q0.clear();
        foa foaVar = uoaVar2.U;
        if (foaVar != null) {
            foaVar.x.clear();
        }
        if (uoaVar2 instanceof mi5) {
            f = 10.0f;
        } else {
            bra braVar2 = uoaVar2.I;
            if (braVar2 != null) {
                hra C = braVar2.C();
                a = C.a(0, 2131232506);
                if (!uoaVar2.n0() && !uoaVar2.u0()) {
                    ira a2 = C.a(0, 2131231250);
                    uoaVar2.J = a2;
                    a2.setContentDescription(qf6.L0(2131754834));
                    a2.Y(false, false);
                }
                f = 10.0f;
            } else {
                r6 w = uoaVar2.H.w();
                w.addOnLayoutChangeListener(new sma(uoaVar2));
                f = 10.0f;
                if (uoaVar2.m1 == uoaVar2.y1.getUserConfig().e() && (uoaVar2.y1 instanceof eq6) && uoaVar2.s()) {
                    uoaVar2.p0 = w.a(11, 2131232506);
                }
                a = w.a(0, 0);
            }
            r7 K = a.M().K(new zma(uoaVar2));
            uoaVar2.q0 = K;
            oma omaVar2 = uoaVar2.M0;
            K.setSearchFieldHint(qf6.L0((omaVar2 != null && omaVar2.a() && uoaVar2.getSelectedTab() == 11) ? 2131745581 : 2131745549));
            K.setContentDescription(qf6.M0(2131745549, "Search"));
            if (uoaVar2.I != null) {
                ((ira) K).Y(false, false);
            } else {
                K.setTranslationY(pl.M(f));
                uoaVar2.setSearchItemVisibility(uoaVar2.w0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        uoaVar2.u0 = imageView;
        imageView.setContentDescription(qf6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(pl.M(f));
        imageView.setVisibility(4);
        if (uoaVar2.I != null || uoaVar2.n0() || uoaVar2.u0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            uoaVar2.H.addView(imageView, sye.e(48, 56, 85));
            ?? imageView2 = new ImageView(context2);
            uoaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            uub.s(imageView2, wtb.y8, stbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            uoaVar2.H.addView(imageView2, sye.e(48, 56, 85));
        }
        imageView.setOnClickListener(new uka(uoaVar2, (byte) 0));
        ira iraVar = uoaVar2.J;
        if (iraVar != null) {
            iraVar.setOnClickListener(new uka(uoaVar2, (byte) 1));
        }
        r7 r7Var = uoaVar2.q0;
        if (r7Var != null && uoaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = wtb.G6;
            uub.X(searchField, i21, stbVar2);
            uub.D(searchField, wtb.Jj, stbVar2);
            uub.v(searchField, i21, stbVar2);
        }
        uoaVar2.A0 = (byte) 0;
        ?? linearLayout = new LinearLayout(context2);
        uoaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context2);
        uoaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        ee0 ee0Var = new ee0(true);
        uoaVar2.G0 = ee0Var;
        imageView3.setImageDrawable(ee0Var);
        int i22 = wtb.y8;
        ee0Var.a(uoaVar2.e0(i22));
        int i23 = wtb.z8;
        uub.R(imageView3, wtb.e0(uoaVar2.e0(i23), 1), null, uub.M(i23), stbVar2);
        imageView3.setContentDescription(qf6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        uoaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new uka(uoaVar2, (byte) 2));
        NumberTextView numberTextView = new NumberTextView(context2);
        uoaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(pl.o());
        numberTextView.setTextColor(uoaVar2.e0(i22));
        linearLayout.addView(numberTextView, sye.m(1.0f, 0, -1, 18, 0, 0));
        uoaVar2.Q0.add(numberTextView);
        if (!vh3.B(uoaVar2.m1)) {
            if (!uoaVar2.w0()) {
                uoaVar2.x0 = uoaVar2.G(context2, 102, 2131232232, qf6.L0(2131754873));
                uoaVar2.w0 = uoaVar2.G(context2, 100, 2131232173, qf6.L0(2131750539));
            }
            r7 G = uoaVar2.G(context2, 103, 2131232301, qf6.L0(2131746959));
            uoaVar2.y0 = G;
            G.setVisibility(8);
            r7 G2 = uoaVar2.G(context2, 104, 2131232421, qf6.L0(2131743483));
            uoaVar2.z0 = G2;
            G2.setVisibility(8);
            uoaVar2.J1();
        }
        uoaVar2.o0 = uoaVar2.G(context2, 101, 2131232116, qf6.M0(2131751555, "Delete"));
        uoaVar2.K = new bna(uoaVar2, context2);
        uoaVar2.L = new ooa(uoaVar2, context2);
        uoaVar2.N = new hoa(uoaVar2, context2, 1);
        uoaVar2.O = new hoa(uoaVar2, context2, 2);
        uoaVar2.P = new hoa(uoaVar2, context2, 4);
        uoaVar2.Q = new coa(uoaVar2, context2, uoaVar2.y1.getCurrentAccount(), uoaVar2.y1.getResourceProvider());
        uoaVar2.R = new kna(uoaVar2, context2);
        uoaVar2.j0 = new qna(uoaVar2, context2, 1);
        uoaVar2.k0 = new qna(uoaVar2, context2, 4);
        uoaVar2.l0 = new qna(uoaVar2, context2, 3);
        uoaVar2.m0 = new nna(uoaVar2, context2);
        uoaVar2.S = new ina(uoaVar2, context2);
        uoaVar2.T = new gna(uoaVar2, context2);
        uoaVar2.U = new foa(uoaVar2, context2);
        uoaVar2.V = new goa(uoaVar2, context2);
        if (!uoaVar2.w0() && !uoaVar2.k0() && uoaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", uoaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            cna cnaVar = new cna(uoaVar2, context2, uoaVar2.y1.getParentLayout(), bundle);
            uoaVar2.W = cnaVar;
            long j4 = uoaVar2.m1;
            jw1 jw1Var = cnaVar.a;
            jw1Var.s4 = j4;
            jw1Var.pb = true;
            cnaVar.setClipToOutline(true);
            cnaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        hna hnaVar = new hna(uoaVar2, context2);
        uoaVar2.d0 = hnaVar;
        if (uoaVar2.G == 0) {
            hnaVar.e = arrayList;
            hnaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        uoaVar2.f0 = new ena(uoaVar2, context2);
        uoaVar2.e0 = new jy5(new fna(uoaVar2));
        uoaVar2.g0 = new roa(uoaVar2, context2, false);
        uoaVar2.h0 = new qla(uoaVar2, context2);
        uoaVar2.i0 = new roa(uoaVar2, context2, true);
        uoaVar2.M = new ioa(uoaVar2, context2);
        boolean o0 = uoaVar2.o0();
        e eVar2 = uoaVar2.y1;
        if (o0) {
            uoaVar2.a0 = new rla(uoaVar2, context2, eVar2, uoaVar2.m1);
        } else if ((eVar2 instanceof ProfileActivity) && (braVar = uoaVar2.I) != null) {
            era B = braVar.B(1592593678, qf6.L0(2131745659), null, null);
            uoaVar2.P1 = B;
            B.a(true, false);
            B.c(false, false);
        }
        if ((uoaVar2.y1 instanceof ProfileActivity) && uoaVar2.t0 == null && uoaVar2.P1 == null && uoaVar2.H != null) {
            TextView textView = new TextView(context2);
            uoaVar2.t0 = textView;
            textView.setText(qf6.L0(2131745659).toUpperCase());
            textView.setTypeface(pl.o());
            int i24 = wtb.Fi;
            uub.X(textView, i24, stbVar2);
            z = true;
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            uub.R(textView, wtb.e0(wtb.p1(0.15f, uoaVar2.e0(i24)), 3), null, uub.K(0.15f, i24), stbVar2);
            textView.setPadding(pl.M(19.0f), 0, pl.M(19.0f), 0);
            uoaVar2.H.addView(textView, sye.e(-2, 56, 85));
            textView.setOnClickListener(new uka(uoaVar2, (byte) 3));
            textView.setVisibility(8);
            textView.setAlpha(0.0f);
            textView.setScaleX(0.4f);
            textView.setScaleY(0.4f);
        } else {
            z = true;
        }
        if (uoaVar2.y1 instanceof ProfileActivity) {
            e eVar3 = uoaVar2.y1;
            jm0Var2 = jm0Var3;
            boolean z4 = z;
            sla slaVar = new sla(uoaVar2, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) uoaVar2.y1).a(), stbVar2, jm0Var2);
            stbVar2 = stbVar2;
            uoaVar2.b0 = slaVar;
            uoaVar2.K1();
            uoaVar2.c0 = new vla(uoaVar2, context2, uoaVar2.getStoriesController().A(uoaVar2.m1, z4), new ula(uoaVar2, context2, eVar, stbVar2));
            z2 = z4;
        } else {
            jm0Var2 = jm0Var3;
            z2 = z;
        }
        uoaVar2.setWillNotDraw(false);
        int i25 = 0;
        int i26 = 0;
        int i27 = -1;
        ?? r15 = z2;
        while (true) {
            pna[] pnaVarArr = uoaVar2.n0;
            if (i25 >= pnaVarArr.length) {
                break;
            }
            if (i25 == 0 && (pnaVar = pnaVarArr[i25]) != null && (xlaVar = pnaVar.x) != null) {
                i27 = xlaVar.K0();
                if (i27 == uoaVar2.n0[i25].x.A() - r15 || (wb9Var = (wb9) uoaVar2.n0[i25].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = wb9Var.a.getTop();
                }
            }
            wla wlaVar = new wla(uoaVar2, context2);
            uoaVar2.addView(wlaVar, sye.d(-1, -1.0f, 51, 0.0f, uoaVar2.M0(), 0.0f, 0.0f));
            if (i25 == r15) {
                wlaVar.setTranslationX(pl.q.x);
            }
            uoaVar2.n0[i25] = wlaVar;
            wlaVar.O = stbVar2;
            xla xlaVar2 = new xla(uoaVar2, wlaVar);
            wlaVar.x = xlaVar2;
            xlaVar2.O = new yla(uoaVar2, wlaVar);
            uoaVar2.n0[i25].d = new zd3();
            int i28 = i26;
            uoaVar2.n0[i25].d.n(280L);
            uoaVar2.n0[i25].d.o(k63.h);
            pna pnaVar2 = uoaVar2.n0[i25];
            pnaVar2.d.m = false;
            context2 = context;
            pnaVar2.h = new zla(uoaVar2, context, stbVar2, wlaVar, xlaVar2);
            uoaVar2.n0[i25].h.setFastScrollEnabled(r15);
            uoaVar2.n0[i25].h.setScrollingTouchSlop(r15);
            uoaVar2.n0[i25].h.setPinnedSectionOffsetY(-pl.M(f2));
            uoaVar2.n0[i25].h.setPadding(0, pl.M(54.0f), 0, 0);
            uoaVar2.n0[i25].h.setItemAnimator(null);
            uoaVar2.n0[i25].h.setClipToPadding(false);
            uoaVar2.n0[i25].h.setSectionsType(2);
            uoaVar2.n0[i25].h.setLayoutManager(xlaVar2);
            pna pnaVar3 = uoaVar2.n0[i25];
            int i29 = i25;
            pnaVar3.addView(pnaVar3.h, sye.c(-1.0f, -1));
            uoaVar2.n0[i29].n = new mc9(context2);
            pna pnaVar4 = uoaVar2.n0[i29];
            ona onaVar = pnaVar4.n;
            ama amaVar = new ama(uoaVar2);
            pnaVar4.r = amaVar;
            onaVar.setLayoutManager(amaVar);
            pna pnaVar5 = uoaVar2.n0[i29];
            pnaVar5.addView(pnaVar5.n, sye.c(-1.0f, -1));
            uoaVar2.n0[i29].n.setVisibility(8);
            uoaVar2.n0[i29].n.i(new cma(wlaVar));
            uoaVar2.n0[i29].h.i(new dma(uoaVar2, wlaVar));
            long j5 = j3;
            int i30 = i27;
            uoaVar2.n0[i29].h.setOnItemClickListener(new rp1(uoaVar2, wlaVar, context2, j5, stbVar, (byte) 1));
            uoaVar2.n0[i29].h.setOnScrollListener(new gma(uoaVar2, wlaVar, xlaVar2));
            uoaVar2.n0[i29].h.setOnItemLongClickListener(new hma(uoaVar2, wlaVar));
            if (i29 == 0 && i30 != -1) {
                xlaVar2.g1(i30, i28);
            }
            pna pnaVar6 = uoaVar2.n0[i29];
            pnaVar6.y = new ima(context2, pnaVar6.h);
            uoaVar2.n0[i29].y.setVisibility(8);
            pna pnaVar7 = uoaVar2.n0[i29];
            zla zlaVar = pnaVar7.h;
            ima imaVar = pnaVar7.y;
            FrameLayout.LayoutParams c = sye.c(-1.0f, -1);
            b66 b66Var = zlaVar.c1;
            if (b66Var == null) {
                b66Var = new b66((byte) 17, zlaVar.getContext(), zlaVar);
                zlaVar.c1 = b66Var;
            }
            b66Var.addView(imaVar, c);
            uoaVar2.n0[i29].s = new jma(uoaVar2, context2, wlaVar);
            jma jmaVar = uoaVar2.n0[i29].s;
            jmaVar.x = false;
            jmaVar.setClipToOutline(true);
            uoaVar2.n0[i29].s.setOutlineProvider(new ViewOutlineProvider());
            if (i29 != 0) {
                uoaVar2.n0[i29].setVisibility(8);
            }
            pna pnaVar8 = uoaVar2.n0[i29];
            pnaVar8.w = new lma(uoaVar2, context2, pnaVar8.s);
            uoaVar2.n0[i29].w.d(8, false);
            uoaVar2.n0[i29].w.setAnimateLayoutChange(true);
            pna pnaVar9 = uoaVar2.n0[i29];
            pnaVar9.addView(pnaVar9.w, sye.c(-1.0f, -1));
            uoaVar2.n0[i29].w.setOnTouchListener(new e12((byte) 25));
            uoaVar2.n0[i29].w.e(true, false);
            uoaVar2.n0[i29].w.d.setText(qf6.M0(2131747885, "NoResult"));
            uoaVar2.n0[i29].w.f.setVisibility(8);
            uoaVar2.n0[i29].w.e.setText(qf6.L0(2131745520));
            uoaVar2.n0[i29].w.f.setVisibility(8);
            pna pnaVar10 = uoaVar2.n0[i29];
            pnaVar10.w.addView(pnaVar10.s, sye.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            pna pnaVar11 = uoaVar2.n0[i29];
            pnaVar11.h.setEmptyView(pnaVar11.w);
            uoaVar2.n0[i29].h.w1(0, true);
            pna[] pnaVarArr2 = uoaVar2.n0;
            pna pnaVar12 = pnaVarArr2[i29];
            pnaVar12.E = new e07(pnaVar12.h, pnaVarArr2[i29].x);
            i25 = i29 + 1;
            stbVar2 = stbVar;
            i27 = i30;
            i26 = i28;
            r15 = 1;
            j3 = j;
        }
        vla vlaVar = uoaVar2.c0;
        if (vlaVar != null) {
            uoaVar2.addView(vlaVar, sye.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        fm1 fm1Var = new fm1(context2);
        uoaVar2.N0 = fm1Var;
        fm1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        fm1Var.setAlpha(0.0f);
        int i31 = wtb.nd;
        int i32 = wtb.be;
        fm1Var.U0 = i31;
        fm1Var.V0 = i32;
        fm1Var.setTranslationY(-pl.M(48.0f));
        uoaVar2.addView(fm1Var, sye.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (pna pnaVar13 : uoaVar2.n0) {
            tb9 fastScroll = pnaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(jm0Var2, uoaVar2.I != null ? h0e.l(stbVar) : h0e.n(stbVar));
            }
        }
        if (uoaVar2.I()) {
            r14 = 0;
            uoaVar = uoaVar2;
        } else {
            mm0 l = uoaVar2.I != null ? h0e.l(stbVar) : h0e.n(stbVar);
            ?? vl3Var = new vl3(context2);
            uoaVar2.S0 = vl3Var;
            int M = pl.M(11.0f);
            int i33 = y2;
            vl3Var.setPadding(M, i33, pl.M(11.0f), i33);
            hm0 b = jm0Var2.b(vl3Var, l);
            b.s(pl.M(24.0f));
            b.r(pl.M(7.0f));
            vl3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context2);
            uoaVar2.T0 = frameLayout;
            vl3Var.addView(frameLayout);
            vl3Var.j(frameLayout, true, false);
            vl3Var.setOnAnimatedHeightChangedListener(new vka(uoaVar2, (byte) 0));
            nma nmaVar = new nma(uoaVar2, context2, eVar, this, stbVar);
            uoaVar2.U0 = nmaVar;
            frameLayout.addView(nmaVar);
            vl3Var.setCallFragmentContextView(nmaVar);
            uoaVar2.addView((View) vl3Var, sye.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            nmaVar.setDelegate(new wka(uoaVar2));
            hm0 b2 = jm0Var2.b(uoaVar2.L0, l);
            op8.r(b2, pl.M(18.0f), 6.666f);
            uoaVar2.L0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
            uoaVar2.L0.setClipToPadding(false);
            uoaVar2.L0.setBackground(null);
            uoaVar2.L0.setBlurredBackground(b2);
            uoaVar2.L0.setOpen(false);
            uoaVar2.addView(uoaVar2.L0, sye.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = uoaVar2.getContext();
            e eVar4 = uoaVar2.y1;
            oma omaVar3 = new oma(uoaVar2, context3, eVar4, eVar4.getCurrentAccount(), uoaVar2.k0() ? 0L : uoaVar2.m1, stbVar);
            uoa uoaVar3 = uoaVar2;
            uoaVar3.M0 = omaVar3;
            omaVar3.d(jm0Var2, l);
            omaVar3.setShown(0.0f);
            uoaVar3.addView(omaVar3, sye.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (uoaVar3.I == null) {
                hm0 b3 = jm0Var2.b(uoaVar3.E0, l);
                op8.r(b3, pl.M(18.0f), 6.666f);
                uoaVar3.E0.setBackground(b3);
                z3 = false;
                uoaVar3.E0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                uoaVar3.addView(uoaVar3.E0, sye.e(-1, 50, 51));
            } else {
                z3 = false;
            }
            uoaVar3.p();
            uoaVar = uoaVar3;
            r14 = z3;
        }
        uoaVar.S1(r14);
        uoaVar.E1(r14);
        uoaVar.C(r14, r14);
        if (uoaVar.a1[r14] >= 0) {
            uoaVar.K0(r14);
        }
        vla vlaVar2 = uoaVar.c0;
        if (vlaVar2 == null || i3 <= 0) {
            return;
        }
        vlaVar2.setInitialTabId(i3);
    }

    public static ki H(int i, long j, stb stbVar, Context context) {
        ki kiVar = new ki(context, stbVar);
        ImageView imageView = (ImageView) kiVar.d;
        TextView textView = (TextView) kiVar.c;
        if (i == 0) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747914, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747916, null));
            return kiVar;
        } else if (i == 1) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747875, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747876, null));
            return kiVar;
        } else if (i == 2) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747870, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747871, null));
            return kiVar;
        } else if (i == 3) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747872, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747873, null));
            return kiVar;
        } else if (i == 4) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747877, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747878, null));
            return kiVar;
        } else if (i == 5) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747874, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747926, null));
            return kiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(qf6.M0(2131747924, null));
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
        if (view instanceof yoa) {
            return ((yoa) view).getMessageId();
        }
        if (view instanceof oka) {
            return ((oka) view).getMessage().f1();
        }
        if (view instanceof kka) {
            return ((kka) view).getMessage().f1();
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

    public static xbb b(uoa uoaVar) {
        return uoaVar.getStoriesController();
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
        if (oe2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private roa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public xbb getStoriesController() {
        return ah7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(pna pnaVar, joa[] joaVarArr, boolean z) {
        kca kcaVar;
        if (z) {
            if (mka.q1 > 0 && pnaVar.G == null && !pnaVar.I && pnaVar.h.getFastScroll() != null && pnaVar.h.getFastScroll().b0 && pnaVar.h.getFastScroll().getVisibility() == 0 && joaVarArr[0].e() >= 50) {
                int i = mka.q1;
                int i2 = i - 1;
                if (i != i2) {
                    mka.q1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", mka.q1).apply();
                }
                pnaVar.I = true;
                Context context = pnaVar.getContext();
                sw8 sw8Var = new sw8(context, (byte) 7);
                TextView textView = new TextView(context);
                en4.u(14.0f, 2131745121, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = wtb.gg;
                uub.X(textView, i3, null);
                int M = pl.M(6.0f);
                int i4 = wtb.hg;
                ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i4, false));
                qub M2 = uub.M(i4);
                sw8Var.setBackground(b0);
                uub.j(sw8Var, b0, M2, null, null);
                sw8Var.addView(textView, sye.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(mo2.o(wtb.w0(null, i3, false), 76));
                paint2.setColor(wtb.w0(null, i3, false));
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
                sw8Var.addView((View) view, sye.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                pnaVar.G = sw8Var;
                pnaVar.addView(sw8Var, sye.c(-2.0f, -2));
                pnaVar.G.setAlpha(0.0f);
                pnaVar.G.setScaleX(0.8f);
                pnaVar.G.setScaleY(0.8f);
                pnaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                pnaVar.invalidate();
                kca kcaVar2 = new kca(pnaVar, sw8Var, (byte) 8);
                pnaVar.H = kcaVar2;
                pl.f3(kcaVar2, 4000L);
            }
        } else if (pnaVar.G != null && (kcaVar = pnaVar.H) != null) {
            pl.r(kcaVar);
            pnaVar.H.run();
            pnaVar.H = null;
            pnaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        bra braVar = this.I;
        if (braVar != null) {
            braVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(ona onaVar) {
        if (this.e2 && onaVar != null) {
            onaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) onaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.g2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.h2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.h2;
                    onaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        era eraVar = this.P1;
        if (eraVar != null) {
            eraVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new fla(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.q0;
        if (r7Var == null) {
            return;
        }
        if (this.I != null) {
            C(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static boolean x0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final void A(defpackage.pna r34, defpackage.mc9 r35, defpackage.w86 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.A(pna, mc9, w86):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new lla(this, (byte) 0));
    }

    public final roa A1(int i) {
        toa z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, rbb rbbVar) {
        getStoriesController().b(rbbVar.a, this.m1, storyItem);
        pl.f3(new kca(this, rbbVar, (byte) 10), 100L);
    }

    public final roa B1(int i) {
        toa z1;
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
            r7 r7Var = this.q0;
            if (r7Var != null) {
                if (z3 && s() && (t0(closestTab) || (closestTab == 11 && k0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((ira) r7Var).Y(z4, z);
            }
            ira iraVar = this.J;
            if (iraVar != null) {
                if (z3 && s() && !n0() && h0(closestTab)) {
                    z5 = true;
                }
                iraVar.Y(z5, z2);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new pw9(this, storyItem, (byte) 7));
    }

    public final int C1(sc9 sc9Var) {
        if (sc9Var == this.f0) {
            return 8;
        }
        if (sc9Var == this.h0) {
            return 9;
        }
        for (toa toaVar : this.o2.values()) {
            if (toaVar.c == sc9Var) {
                return toaVar.a;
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
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[0];
        if (pnaVar != null && pnaVarArr[1] != null) {
            float f2 = 0.0f;
            vla vlaVar = this.c0;
            if (vlaVar != null) {
                if (m0(pnaVar.F) && pnaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (pnaVarArr[1].getVisibility() == 0) {
                    if (m0(pnaVarArr[1].F) && pnaVarArr[1].F != 9) {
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
                        measuredWidth = pnaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    vlaVar.setTranslationX(measuredWidth);
                } else {
                    vlaVar.setTranslationX(pnaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(vlaVar.getTranslationX()) / vlaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < pnaVarArr.length; i++) {
                    if (pnaVarArr[i].getVisibility() == 0) {
                        zla zlaVar = pnaVarArr[i].h;
                        if (zlaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = zlaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - zlaVar.getPaddingTop();
                        } else if (zlaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -pl.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (pnaVarArr[i].getTranslationX() / pnaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / pl.O(48.0f)));
                float T1 = pl.T1(0.9f, 1.0f, l);
                vlaVar.setAlpha(l);
                vlaVar.setScaleX(T1);
                vlaVar.setScaleY(T1);
                vlaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            vl3 vl3Var = this.S0;
            if (vl3Var != null) {
                vl3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, dy5 dy5Var, rbb rbbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(rbbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(rbbVar.a, j, storyItem);
            a0 = qf6.a0(null, null, 2131744372, rbbVar.b);
        } else {
            xbb storiesController = getStoriesController();
            int i = rbbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = qf6.a0(null, null, 2131744132, rbbVar.b);
        }
        c41.b0(this.y1).Q(2131623990, 36, pl.U2(a0)).j();
        dy5Var.v();
    }

    public final int D1(sc9 sc9Var) {
        if (sc9Var == this.g0) {
            return 8;
        }
        if (sc9Var == this.i0) {
            return 9;
        }
        for (toa toaVar : this.o2.values()) {
            if (toaVar.d == sc9Var) {
                return toaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        pna[] pnaVarArr;
        pna[] pnaVarArr2;
        r7 r7Var;
        hd9 hd9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        hd9 hd9Var2;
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
        hd9 hd9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        hd9 hd9Var4;
        sla slaVar = this.b0;
        if (slaVar != null) {
            slaVar.j();
        }
        int i13 = 0;
        while (true) {
            pnaVarArr = this.n0;
            if (i13 >= pnaVarArr.length) {
                break;
            }
            pnaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pnaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pl.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        sc9 adapter = pnaVarArr[z ? 1 : 0].h.getAdapter();
        sc9 sc9Var = this.f0;
        jy5 jy5Var = this.e0;
        if (adapter == sc9Var) {
            jy5Var.h(null);
        }
        boolean z12 = this.Y0;
        bra braVar = this.I;
        jna jnaVar = this.G1;
        a aVar = this.H;
        String str = "";
        coa coaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            pna pnaVar = pnaVarArr[z ? 1 : 0];
            if (pnaVar.f == null) {
                pnaVar.f = new hd9();
            }
            pna pnaVar2 = pnaVarArr[z ? 1 : 0];
            hd9 hd9Var5 = pnaVar2.f;
            goa goaVar = this.V;
            nna nnaVar = this.m0;
            qna qnaVar = this.k0;
            qna qnaVar2 = this.l0;
            qna qnaVar3 = this.j0;
            if (z) {
                int i15 = pnaVar2.F;
                if (i15 != 0) {
                    hd9Var4 = hd9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || jnaVar.Y())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = pnaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (qnaVar3 != null) {
                                qnaVar3.G(str2, false);
                                if (adapter != qnaVar3) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (qnaVar2 != null) {
                                qnaVar2.G(str2, false);
                                if (adapter != qnaVar2) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (qnaVar != null) {
                                qnaVar.G(str2, false);
                                if (adapter != qnaVar) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (nnaVar != null) {
                                nnaVar.F(str2, false);
                                if (adapter != nnaVar) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(nnaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (goaVar != null) {
                                goaVar.E(this.Z0, str2);
                                if (adapter != goaVar) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(goaVar);
                                }
                            }
                        } else if (i16 == 15 && coaVar != null && adapter != coaVar) {
                            h1(adapter);
                            zla zlaVar = pnaVarArr[z ? 1 : 0].h;
                            coaVar.r = zlaVar;
                            zlaVar.setAdapter(coaVar);
                        }
                    }
                }
                this.Y0 = false;
                oma omaVar = this.M0;
                if (omaVar != null) {
                    omaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            hd9Var4 = hd9Var5;
            if (pnaVar2.h != null) {
                int i17 = pnaVar2.F;
                if (i17 == 1) {
                    if (adapter != qnaVar3) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar3);
                    }
                    qnaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != qnaVar2) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar2);
                    }
                    qnaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != qnaVar) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                    }
                    qnaVar.f();
                } else if (i17 == 7) {
                    if (adapter != nnaVar) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(nnaVar);
                    }
                    nnaVar.f();
                } else if (i17 == 11) {
                    if (adapter != goaVar) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(goaVar);
                    }
                    goaVar.f();
                }
            }
            pnaVarArr2 = pnaVarArr;
            r7Var = r7Var2;
            hd9Var3 = hd9Var4;
            i3 = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            pna pnaVar3 = pnaVarArr[z ? 1 : 0];
            if (pnaVar3.e == null) {
                pnaVar3.e = new hd9();
            }
            pna pnaVar4 = pnaVarArr[z ? 1 : 0];
            hd9 hd9Var6 = pnaVar4.e;
            pnaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = pnaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = pl.M(M0());
            }
            zla zlaVar2 = pnaVarArr[z ? 1 : 0].h;
            int paddingLeft = zlaVar2.getPaddingLeft();
            pna pnaVar5 = pnaVarArr[z ? 1 : 0];
            pnaVarArr2 = pnaVarArr;
            zla zlaVar3 = pnaVar5.h;
            int V = V(pnaVar5.F);
            zlaVar3.h3 = V;
            int paddingRight = pnaVarArr2[z ? 1 : 0].h.getPaddingRight();
            zla zlaVar4 = pnaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            zlaVar4.i3 = U;
            zlaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = pnaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            sc9 sc9Var2 = this.N;
            ina inaVar = this.S;
            foa foaVar = this.U;
            View view = this.a0;
            cna cnaVar = this.W;
            r7Var = r7Var2;
            joa[] joaVarArr = this.w1;
            if (i19 == 0) {
                sc9 sc9Var3 = this.K;
                if (adapter != sc9Var3) {
                    h1(adapter);
                    pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var3);
                }
                int i20 = -pl.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                joa joaVar = joaVarArr[0];
                if (joaVar.h && !joaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                pnaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                hd9Var = joaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    joa joaVar2 = joaVarArr[1];
                    if (joaVar2.h && !joaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != sc9Var2) {
                        h1(adapter);
                        pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var2);
                    }
                } else if (i19 == 2) {
                    joa joaVar3 = joaVarArr[2];
                    if (joaVar3.h && !joaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sc9 sc9Var4 = this.O;
                    if (adapter != sc9Var4) {
                        h1(adapter);
                        pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        sc9 sc9Var5 = this.M;
                        if (adapter != sc9Var5) {
                            h1(adapter);
                            pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var5);
                        }
                    } else if (i19 == 4) {
                        joa joaVar4 = joaVarArr[4];
                        if (joaVar4.h && !joaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sc9 sc9Var6 = this.P;
                        if (adapter != sc9Var6) {
                            h1(adapter);
                            pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            sc9 sc9Var7 = this.R;
                            if (adapter != sc9Var7) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != coaVar) {
                                h1(adapter);
                                zla zlaVar5 = pnaVarArr2[z ? 1 : 0].h;
                                coaVar.r = zlaVar5;
                                zlaVar5.setAdapter(coaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != inaVar) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(inaVar);
                            }
                        } else if (i19 == 7) {
                            sc9 sc9Var8 = this.d0;
                            if (adapter != sc9Var8) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var8);
                            }
                        } else if (m0(i19)) {
                            sc9 A1 = A1(pnaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                pnaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            pna pnaVar6 = pnaVarArr2[z ? 1 : 0];
                            if (pnaVar6.F != 9) {
                                jy5Var.h(pnaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = pnaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                sc9 sc9Var9 = this.T;
                                if (adapter != sc9Var9) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != foaVar) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(foaVar);
                                    jy5 jy5Var2 = foaVar.w;
                                    zla zlaVar6 = pnaVarArr2[z ? 1 : 0].h;
                                    foaVar.s = zlaVar6;
                                    jy5Var2.h(zlaVar6);
                                }
                                hd9Var = foaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (cnaVar.getParent() != pnaVarArr2[z ? 1 : 0]) {
                                    pl.D2(cnaVar);
                                    pnaVarArr2[z ? 1 : 0].addView(cnaVar, sye.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(pl.M(56.0f) + this.f2, cnaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != pnaVarArr2[z ? 1 : 0]) {
                                    pl.D2(view);
                                    pnaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.f2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (slaVar != null && slaVar.getParent() != pnaVarArr2[z ? 1 : 0]) {
                                    pl.D2(slaVar);
                                    pnaVarArr2[z ? 1 : 0].addView(slaVar);
                                    pnaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        hd9Var = hd9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    hd9Var = hd9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                hd9Var = hd9Var6;
                z2 = true;
            }
            N1(pnaVarArr2[z ? 1 : 0]);
            if (z2) {
                pnaVarArr2[z ? 1 : 0].h.setSections(false);
                hd9Var2 = hd9Var;
            } else {
                zla zlaVar7 = pnaVarArr2[z ? 1 : 0].h;
                zlaVar7.getClass();
                hd9Var2 = hd9Var;
                uub.l(zlaVar7, 20, wtb.i6, zlaVar7.o2);
                zlaVar7.U2 = false;
                zlaVar7.I2 = null;
                zlaVar7.J2 = null;
                zlaVar7.M2 = 0.0f;
                zlaVar7.N2 = null;
                zlaVar7.O2 = null;
                zlaVar7.K2 = null;
                yb9 yb9Var = zlaVar7.H2;
                if (yb9Var != null) {
                    zlaVar7.t0(yb9Var);
                    zlaVar7.H2 = null;
                }
                xk0 xk0Var = zlaVar7.S2;
                if (xk0Var != null) {
                    zlaVar7.t0(xk0Var);
                    zlaVar7.S2 = null;
                }
            }
            M1(pnaVarArr2[z ? 1 : 0]);
            pna pnaVar7 = pnaVarArr2[z ? 1 : 0];
            int i22 = pnaVar7.F;
            zla zlaVar8 = pnaVar7.h;
            if (i22 == 11) {
                zlaVar8.setItemAnimator(pnaVar7.d);
            } else {
                zlaVar8.setItemAnimator(null);
                if (foaVar != null && pnaVarArr2[z ? 1 : 0].h == foaVar.s) {
                    jy5 jy5Var3 = foaVar.w;
                    foaVar.s = null;
                    jy5Var3.h(null);
                }
            }
            if (cnaVar != null && pnaVarArr2[z ? 1 : 0].F != 12 && cnaVar.getParent() == pnaVarArr2[z ? 1 : 0]) {
                cnaVar.a.onRemoveFromParent();
                pnaVarArr2[z ? 1 : 0].removeView(cnaVar);
            }
            if (view != null && pnaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                pna pnaVar8 = pnaVarArr2[z ? 1 : 0];
                if (parent == pnaVar8) {
                    pnaVar8.removeView(view);
                }
            }
            if (slaVar != null && pnaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = slaVar.getParent();
                pna pnaVar9 = pnaVarArr2[z ? 1 : 0];
                if (parent2 == pnaVar9) {
                    pnaVar9.removeView(slaVar);
                }
            }
            int i23 = pnaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = pnaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || jnaVar.Y()) && (i9 = pnaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (braVar != null) {
                            z9 = braVar.N;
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
                    if (r7Var != null && r7Var.getVisibility() == 4) {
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
                if (r7Var != null) {
                    if (!w0() && !this.Y0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i24 = pnaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!inaVar.e && !inaVar.h && inaVar.d.isEmpty()) {
                    inaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    roa A12 = A1(pnaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        qbb qbbVar = A12.s;
                        A12.Q();
                        lma lmaVar = pnaVarArr2[z ? 1 : 0].w;
                        if (qbbVar != null && (qbbVar.k() || (f0() && qbbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        lmaVar.e(z5, z);
                        if (qbbVar != null && qbbVar.g() > 0 && !u0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = pnaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        joa joaVar5 = joaVarArr[i25];
                        if (!joaVar5.g && !joaVar5.i[0] && joaVar5.a.isEmpty()) {
                            joaVarArr[i25].g = true;
                            sc9Var2.f();
                            if (i25 == 0) {
                                byte b = joaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), joaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), joaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = pnaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                pna pnaVar10 = pnaVarArr2[z ? 1 : 0];
                if (pnaVar10.F == 9) {
                    if (v0()) {
                        pnaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        pnaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        pnaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        pnaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        pnaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        pnaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    pnaVarArr2[z ? 1 : 0].w.d.setText(qf6.M0(2131747964, null));
                    oa6 oa6Var = pnaVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = qf6.M0(2131747965, null);
                    }
                    oa6Var.setText(str);
                    i3 = 4;
                    pnaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new uka(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    pnaVar10.w.b.setVisibility(0);
                    pnaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    pnaVarArr2[z ? 1 : 0].w.d.setText(qf6.M0(2131747885, null));
                    pnaVarArr2[z ? 1 : 0].w.e.setText(qf6.M0(2131745520, null));
                    i5 = 8;
                    pnaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                pna pnaVar11 = pnaVarArr2[z ? 1 : 0];
                lma lmaVar2 = pnaVar11.w;
                boolean x0 = x0(pnaVar11.F);
                int x1 = x1(pnaVarArr2[z ? 1 : 0].F);
                bf0 bf0Var = lmaVar2.b;
                b61 b61Var = lmaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                bf0Var.setVisibility(i4);
                if (x0) {
                    b61Var.setVisibility(0);
                    b61Var.h(qf6.M0(2131744446, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    b61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    lmaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    b61Var.setVisibility(i6);
                    b61Var.h(g(), false);
                }
                lva lvaVar = lmaVar2.d;
                if (x0) {
                    lvaVar.setText(qf6.M0(2131744424, null));
                    lmaVar2.e.setText(qf6.M0(2131744425, null));
                } else {
                    if (!u0()) {
                        if (w0()) {
                            i7 = 2131747894;
                        } else {
                            i7 = 2131747865;
                        }
                    } else {
                        i7 = 2131747922;
                    }
                    lvaVar.setText(qf6.M0(i7, null));
                    oa6 oa6Var2 = lmaVar2.e;
                    if (w0()) {
                        str = qf6.M0(2131747866, null);
                    }
                    oa6Var2.setText(str);
                }
                b61Var.setOnClickListener(new vy8(this, x0, x1, (byte) 1));
            }
            z7 = false;
            pnaVarArr2[z ? 1 : 0].h.setVisibility(0);
            hd9Var3 = hd9Var2;
        }
        int i27 = i14;
        pna pnaVar12 = pnaVarArr2[z ? 1 : 0];
        pnaVar12.b = z4;
        I1(pnaVar12, z7);
        pnaVarArr2[z ? 1 : 0].x.x1(i27);
        pnaVarArr2[z ? 1 : 0].h.c0();
        if (hd9Var3 != null) {
            pnaVarArr2[z ? 1 : 0].h.setRecycledViewPool(hd9Var3);
            pnaVarArr2[z ? 1 : 0].n.setRecycledViewPool(hd9Var3);
        }
        if (this.A0 == 2) {
            if (braVar != null) {
                z11 = braVar.N;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (braVar != null) {
                    braVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (r7Var != null) {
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
        rla rlaVar = this.a0;
        if (rlaVar != null) {
            rlaVar.h();
            rlaVar.j();
        }
        p1(false);
        O1(z);
        foa foaVar = this.U;
        if (foaVar != null) {
            foaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        q49 q49Var = new q49(this, i, storyItem, (byte) 8);
        xbb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        c41.b0(this.y1).K(2131623980, pl.U2(qf6.G(1, "StoryRemovedFromAlbumTitle", str)), qf6.M0(2131743524, null), q49Var).j();
    }

    public final void F1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!a8Var2.getCheckView().a.q && a8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            pl.C3(f, a8Var, null);
            return;
        }
        a8Var.setChecked(!a8Var.getCheckView().a.q);
        runnable.run();
    }

    public final r7 G(Context context, int i, int i2, String str) {
        r7 r7Var;
        bra braVar = this.I;
        if (braVar != null) {
            r7Var = braVar.z().a(i, i2);
        } else {
            int i3 = wtb.z8;
            int e0 = e0(i3);
            int i4 = wtb.y8;
            r7 r7Var2 = new r7(context, null, e0, e0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            o79 iconView = r7Var2.getIconView();
            stb stbVar = this.I1;
            if (iconView != null) {
                uub.s(r7Var2.getIconView(), i4, stbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                qub M = uub.M(i3);
                r7Var2.setBackground(background);
                uub.j(r7Var2, background, null, M, stbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        c41.b0(this.y1).G(2131623980, 5000, qf6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(wtb.y8);
                int e02 = e0(wtb.z8);
                if (e0 != this.t2 || e02 != this.u2) {
                    this.t2 = e0;
                    this.u2 = e02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(e0);
                            if (r7Var.getBackground() != null) {
                                wtb.F1(r7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new vka(this, (byte) 12));
            return;
        }
        bna bnaVar = this.K;
        if (bnaVar != null) {
            bnaVar.f();
        }
        hoa hoaVar = this.N;
        if (hoaVar != null) {
            hoaVar.f();
        }
        hoa hoaVar2 = this.O;
        if (hoaVar2 != null) {
            hoaVar2.f();
        }
        ioa ioaVar = this.M;
        if (ioaVar != null) {
            ioaVar.X(false);
        }
        hoa hoaVar3 = this.P;
        if (hoaVar3 != null) {
            hoaVar3.f();
        }
        coa coaVar = this.Q;
        if (coaVar != null) {
            coaVar.f();
        }
        kna knaVar = this.R;
        if (knaVar != null) {
            knaVar.f();
        }
        ena enaVar = this.f0;
        if (enaVar != null) {
            enaVar.f();
        }
        for (toa toaVar : this.o2.values()) {
            toaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof mi5;
    }

    public final void I0(int i, long j) {
        mbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ah7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((rbb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(pna pnaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (pnaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        tb9 fastScroll = pnaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = pnaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            pnaVar.c.cancel();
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
                pnaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new ai4(fastScroll));
            pnaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        sla slaVar = this.b0;
        if (slaVar != null && slaVar.h()) {
            lz8 currentPage = slaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            slaVar.l(false, false);
        }
        vla vlaVar = this.c0;
        if (vlaVar != null && vlaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        mbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((rbb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ah7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void J1() {
        boolean z;
        float f;
        r7 r7Var = this.w0;
        if (r7Var != null) {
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
            r7Var.setAlpha(f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = wtb.z8;
                fg0 f0 = wtb.f0(e0(i), 5, -1);
                qub M = uub.M(i);
                r7Var.setBackground(f0);
                uub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        pna[] pnaVarArr = this.n0;
        motionEvent.offsetLocation(x - pnaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - pnaVarArr[0].getY()) - pnaVarArr[0].h.getFastScroll().getY());
        return pnaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = v2[i2];
                joa[] joaVarArr = this.w1;
                if (!joaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!vh3.B(j2)) {
                        joaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = joaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new lr6(this, joaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        sla slaVar = this.b0;
        if (slaVar != null) {
            int M = pl.M(48.0f) + this.f2;
            vl3 vl3Var = this.S0;
            if (vl3Var != null) {
                i = (int) vl3Var.c(pl.M(7.0f));
            } else {
                i = 0;
            }
            slaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        joa[] joaVarArr = this.x1.n;
        if (joaVarArr == null) {
            return false;
        }
        joa[] joaVarArr2 = this.w1;
        if (i == 0) {
            joa joaVar = joaVarArr2[i];
            if (!joaVar.h) {
                int[] iArr = joaVar.f;
                int[] iArr2 = joaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = joaVarArr2[i].f;
            int[] iArr4 = joaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        joaVarArr2[i].a.addAll(joaVarArr[i].a);
        joaVarArr2[i].c.addAll(joaVarArr[i].c);
        for (Map.Entry entry : joaVarArr[i].d.entrySet()) {
            joaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            joaVarArr2[i].b[i2] = joaVarArr[i].b[i2].clone();
            joa joaVar2 = joaVarArr2[i];
            int[] iArr5 = joaVar2.j;
            joa joaVar3 = joaVarArr[i];
            iArr5[i2] = joaVar3.j[i2];
            joaVar2.i[i2] = joaVar3.i[i2];
        }
        joaVarArr2[i].e.addAll(joaVarArr[i].e);
        return !joaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        joa[] joaVarArr = this.w1;
        if (i == 0) {
            byte b = joaVarArr[0].q;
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
        joaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, joaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), joaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        sla slaVar;
        vla vlaVar;
        boolean z2 = true;
        C(true, true);
        o79 o79Var = this.v0;
        if (o79Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((slaVar = this.b0) == null || !slaVar.h()) && ((vlaVar = this.c0) == null || !vlaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        o79Var.setAlpha(f);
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

    public final boolean M(int i, sna snaVar) {
        final ?? r15;
        sna snaVar2;
        sna snaVar3;
        boolean z;
        boolean z2;
        qbb qbbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        rla rlaVar;
        rla rlaVar2;
        byte b;
        ?? r11;
        int i2;
        t2b t2bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        sna snaVar4;
        a8 a8Var2;
        a8 a8Var3;
        toa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ah7 s1 = ah7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            snaVar.X(2131231770, new zka(this, i3, (byte) 0), qf6.M0(2131744439, null), false, true);
            h(snaVar, eVar, this.m1, i3);
            snaVar.X(2131232801, new zka(this, i3, (byte) 2), qf6.M0(2131744431, null), false, true);
            snaVar.X(2131232116, new zka(this, i3, (byte) 3), qf6.M0(2131744437, null), true, true);
            snaVar.I();
            i(snaVar);
            return true;
        }
        if (i == 14) {
            sla slaVar = this.b0;
            if (slaVar != null) {
                lz8 currentPage = slaVar.getCurrentPage();
                if (currentPage == null) {
                    t2bVar = null;
                } else {
                    t2bVar = currentPage.e;
                }
                if (t2bVar != null) {
                    long j2 = slaVar.c;
                    int i4 = slaVar.b;
                    if (j2 == ygc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = oe2.w(5, ah7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!t2bVar.c) {
                        str = 0;
                        a8Var = snaVar.X(2131231897, new kca(t2bVar, runnableArr, (byte) 9), qf6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (slaVar.b()) {
                        snaVar.X(2131231832, new vka(this, (byte) 10), qf6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (slaVar.e.h()) {
                        if (t2bVar.i().isEmpty() && !currentPage.d) {
                            snaVar4 = snaVar;
                        } else {
                            snaVar.X(2131232801, new vka(this, (byte) 11), qf6.M0(2131749983, str), false, true);
                            snaVar4 = snaVar;
                        }
                        z3 = true;
                    } else {
                        snaVar4 = snaVar;
                    }
                    if (z3) {
                        snaVar4.I();
                    }
                    a8 J = snaVar4.J(qf6.M0(2131750146, str));
                    a8 J2 = snaVar4.J(qf6.M0(2131750150, str));
                    a8 J3 = snaVar4.J(qf6.M0(2131750145, str));
                    a8 J4 = snaVar4.J(qf6.M0(2131750147, str));
                    if (w) {
                        snaVar4.I();
                        a8 J5 = snaVar4.J(qf6.M0(2131750152, str));
                        a8Var3 = snaVar4.J(qf6.M0(2131750151, str));
                        a8Var2 = J5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    t2b t2bVar2 = t2bVar;
                    q7a q7aVar = new q7a(a8Var, t2bVar2, J, J2, J3, J4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = q7aVar;
                    q7aVar.run();
                    pz8.k(J, t2bVar2, runnableArr[0], 1);
                    pz8.k(J2, t2bVar2, runnableArr[0], 2);
                    pz8.k(J3, t2bVar2, runnableArr[0], 4);
                    pz8.k(J4, t2bVar2, runnableArr[0], 8);
                    if (w) {
                        pz8.k(a8Var4, t2bVar2, runnableArr[0], 256);
                        pz8.k(a8Var5, t2bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (rlaVar = this.a0) != null) {
            int itemsCount = rlaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.C2.f()) {
                rlaVar2 = rlaVar;
                b = 5;
                r11 = 0;
                snaVar.X(2131232052, new vka(this, (byte) 3), qf6.M0(2131746431, null), false, true);
            } else {
                rlaVar2 = rlaVar;
                b = 5;
                r11 = 0;
            }
            if (itemsCount > 1 && !rlaVar2.d()) {
                snaVar.X(2131232801, new vka(this, (byte) 4), qf6.M0(2131746404, r11), false, true);
            }
            if (itemsCount > 0) {
                if (rlaVar2.d()) {
                    i2 = 2131746402;
                } else {
                    i2 = 2131746403;
                }
                snaVar.X(2131232365, new vka(this, b), qf6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(rlaVar2.getCurrentLang())) {
                snaVar.X(2131232116, new vka(this, (byte) 6), qf6.a0(r11, r11, 2131746405, p9c.E0(rlaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            snaVar.X(2131232121, new vka(this, (byte) 7), qf6.M0(2131745577, null), false, true);
            snaVar.I();
            snaVar.X(2131232191, new vka(this, (byte) 8), qf6.M0(2131754383, null), false, true);
            snaVar.X(2131232116, new vka(this, (byte) 9), qf6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r15 = 1;
                snaVar2 = snaVar;
                snaVar2.X(2131231772, new vka(this, (byte) 1), qf6.M0(2131744448, null), false, true);
                snaVar2.I();
            } else {
                snaVar2 = snaVar;
                r15 = 1;
            }
            i(snaVar2);
            if (!vh3.B(j)) {
                if (X1 == null || !X1.bot) {
                    snaVar2.X(2131232085, new zka(this, i, r15), qf6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = ah7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        snaVar3 = snaVar;
                        snaVar3.X(2131232059, new vka(this, (byte) 2), qf6.M0(2131747524, null), false, true);
                    } else {
                        snaVar3 = snaVar;
                    }
                    joa[] joaVarArr = this.w1;
                    if (!m0) {
                        joa joaVar = joaVarArr[0];
                        if (!joaVar.w || !joaVar.v) {
                            boolean[] zArr = joaVar.i;
                            if (zArr[0] && zArr[r15] && joaVar.l) {
                                return r15;
                            }
                        }
                    }
                    snaVar3.I();
                    final a8 J6 = snaVar3.J(qf6.M0(2131748396, null));
                    final a8 J7 = snaVar3.J(qf6.M0(2131748395, null));
                    if (m0) {
                        final roa A1 = A1(i);
                        if (A1 != null && (qbbVar = A1.s) != null) {
                            J6.setChecked(qbbVar.n);
                            J7.setChecked(A1.s.o);
                        }
                        J6.setOnClickListener(new View.OnClickListener(this) {
                            public final uoa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final roa roaVar = A1;
                                final a8 a8Var6 = J7;
                                final a8 a8Var7 = J6;
                                uoa uoaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                qbb qbbVar2;
                                                qbb qbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                roa roaVar2 = roaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            qbbVar2.n = z4;
                                                            qbbVar2.o = z5;
                                                            qbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            qbbVar3.n = z6;
                                                            qbbVar3.o = z7;
                                                            qbbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                qbb qbbVar2;
                                                qbb qbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                roa roaVar2 = roaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            qbbVar2.n = z4;
                                                            qbbVar2.o = z5;
                                                            qbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            qbbVar3.n = z6;
                                                            qbbVar3.o = z7;
                                                            qbbVar3.d(true);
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
                        J7.setOnClickListener(new View.OnClickListener(this) {
                            public final uoa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final roa roaVar = A1;
                                final a8 a8Var6 = J6;
                                final a8 a8Var7 = J7;
                                uoa uoaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                qbb qbbVar2;
                                                qbb qbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                roa roaVar2 = roaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            qbbVar2.n = z4;
                                                            qbbVar2.o = z5;
                                                            qbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            qbbVar3.n = z6;
                                                            qbbVar3.o = z7;
                                                            qbbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                qbb qbbVar2;
                                                qbb qbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                roa roaVar2 = roaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            qbbVar2.n = z4;
                                                            qbbVar2.o = z5;
                                                            qbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            qbbVar3.n = z6;
                                                            qbbVar3.o = z7;
                                                            qbbVar3.d(true);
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
                    byte b2 = joaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    J6.setChecked(z);
                    byte b3 = joaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    J7.setChecked(z2);
                    J6.setOnClickListener(new View.OnClickListener(this) {
                        public final uoa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = J7;
                            final a8 a8Var7 = J6;
                            final uoa uoaVar = this.b;
                            switch (b4) {
                                case 0:
                                    uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            uoa uoaVar2 = uoaVar;
                                            switch (b5) {
                                                case 0:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uoaVar2.y();
                                                    return;
                                                default:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uoaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            uoa uoaVar2 = uoaVar;
                                            switch (b5) {
                                                case 0:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uoaVar2.y();
                                                    return;
                                                default:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uoaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    J7.setOnClickListener(new View.OnClickListener(this) {
                        public final uoa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final a8 a8Var6 = J6;
                            final a8 a8Var7 = J7;
                            final uoa uoaVar = this.b;
                            switch (b4) {
                                case 0:
                                    uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            uoa uoaVar2 = uoaVar;
                                            switch (b5) {
                                                case 0:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uoaVar2.y();
                                                    return;
                                                default:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uoaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    uoaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            uoa uoaVar2 = uoaVar;
                                            switch (b5) {
                                                case 0:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uoaVar2.y();
                                                    return;
                                                default:
                                                    uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uoaVar2.y();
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

    public final void M1(pna pnaVar) {
        boolean z;
        boolean g1 = pnaVar.h.g1();
        if (g1) {
            pnaVar.h.setSectionsDrawBackground(this.e2);
        }
        if (this.e2 && !g1 && pnaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        pnaVar.setDrawPageBackground(z);
        if (pnaVar.F == 15) {
            Drawable drawable = pnaVar.P;
            if (drawable == null) {
                drawable = pnaVar.getBackground();
            }
            Drawable d = tr8.d(drawable, this.y1.getCurrentAccount(), this.m1, wtb.I.o());
            if (!this.e2) {
                pnaVar.setWallpaper(null);
                pnaVar.setBackground(d);
                pnaVar.setOutlineProvider(new gj((byte) 17));
                pnaVar.setClipToOutline(true);
                return;
            }
            pnaVar.setBackground(null);
            pnaVar.setClipToOutline(false);
            pnaVar.setWallpaper(d);
            return;
        }
        pnaVar.setClipToOutline(false);
        pnaVar.setBackground(null);
        pnaVar.setWallpaper(null);
    }

    public final void N(int i, mc9 mc9Var, boolean z) {
        tna tnaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((w86) mc9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((tna) arrayList.get(i2)).b) {
                        tnaVar = (tna) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    tnaVar = null;
                    break;
                }
            }
            if (tnaVar == null) {
                tnaVar = (tna) a10.g(1, arrayList);
            }
            if (tnaVar != null) {
                z0(i, tnaVar.d, tnaVar.b + 1, z);
            }
        }
    }

    public final void N1(pna pnaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = pnaVar.F;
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
        FrameLayout.LayoutParams d = sye.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(pnaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = pnaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        pnaVar.s.setLayoutParams(d);
    }

    public final void O() {
        pna[] pnaVarArr;
        pna pnaVar;
        boolean z;
        int i;
        sc9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                pnaVarArr = this.n0;
                if (i2 < pnaVarArr.length) {
                    pnaVar = pnaVarArr[i2];
                    if (pnaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    pnaVar = null;
                    break;
                }
            }
            if (pnaVar != null) {
                boolean m0 = m0(pnaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                joa[] joaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        mka.A(i4);
                    } else if (Y(pnaVar.F) >= 5) {
                        mka.E(this.t1);
                    }
                    for (int i5 = 0; i5 < pnaVarArr.length; i5++) {
                        pna pnaVar2 = pnaVarArr[i5];
                        if (pnaVar2 != null && pnaVar2.h != null && (((i = pnaVar2.F) == 0 || m0(i)) && (adapter = pnaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                joaVarArr[0].g(false);
                            }
                            pnaVarArr[i5].n.setVisibility(8);
                            pnaVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            pnaVarArr[i5].h.c0();
                            pnaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                pl.X3(pnaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < pnaVarArr.length; i6++) {
                            pna pnaVar3 = pnaVarArr[i6];
                            if (pnaVar3.F == this.s1) {
                                View m = pnaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                pna pnaVar4 = pnaVarArr[i6];
                                pnaVar4.x.g1(this.s, (-pnaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        joaVarArr[0].g(false);
                    }
                    pnaVar.n.setVisibility(8);
                    pnaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new qma(this, pnaVar, (byte) 0));
                    ofFloat.addListener(new hr1(this, z, m0 ? 1 : 0, pnaVar));
                    ofFloat.setInterpolator(k63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i < pnaVarArr.length) {
                int childCount = pnaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = pnaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof oka) {
                        ((oka) childAt).b(false, z);
                    } else if (childAt instanceof yoa) {
                        ((yoa) childAt).i(false, z);
                    } else if (childAt instanceof rka) {
                        ((rka) childAt).f(false, z);
                    } else if (childAt instanceof kka) {
                        ((kka) childAt).e(false, z);
                    } else if (childAt instanceof ty2) {
                        ((ty2) childAt).c(false, z);
                    } else if (childAt instanceof nh3) {
                        ((nh3) childAt).e0(false, z);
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
        qbb qbbVar;
        qbb qbbVar2;
        this.K1.a();
        ena enaVar = this.f0;
        if (enaVar != null && (qbbVar2 = enaVar.s) != null && qbbVar2 != null) {
            qbbVar2.z(enaVar.w);
        }
        qla qlaVar = this.h0;
        if (qlaVar != null && (qbbVar = qlaVar.s) != null && qbbVar != null) {
            qbbVar.z(qlaVar.w);
        }
        for (toa toaVar : this.o2.values()) {
            soa soaVar = toaVar.c;
            qbb qbbVar3 = soaVar.s;
            if (qbbVar3 != null && qbbVar3 != null) {
                qbbVar3.z(soaVar.w);
            }
        }
    }

    public final void P1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        float f2 = 0.0f;
        if (pnaVar != null && pnaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        pna pnaVar2 = pnaVarArr[0];
        if (pnaVar2 != null && pnaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        if (f2 <= 0.01f) {
            i = 8;
        }
        r7Var.setVisibility(i);
    }

    public final String Q(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        rla rlaVar;
        if (!o0()) {
            return qf6.M0(2131752990, null);
        }
        if (z && (rlaVar = this.a0) != null) {
            return rlaVar.getBotPreviewsSubtitle();
        }
        ena enaVar = this.f0;
        if (enaVar != null && enaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < enaVar.s.i.size(); i3++) {
                u87 u87Var = (u87) enaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = u87Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (u87.K4(messageMedia.document)) {
                        i2++;
                    } else if (u87Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return qf6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(qf6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(qf6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, u87 u87Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (u87Var != null && !this.r1) {
            vla vlaVar = this.c0;
            if (vlaVar == null || !vlaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                qbb qbbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (u87.B0(u87Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(u87Var.f1());
                            if (!u87Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(u87Var.f1(), u87Var);
                                if (!u87Var.s(null, false)) {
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
                            r7 r7Var = this.x0;
                            if (r7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i4 = 0;
                                } else {
                                    i4 = 8;
                                }
                                r7Var.setVisibility(i4);
                            }
                            r7 r7Var2 = this.w0;
                            if (r7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i6 = 0;
                                }
                                r7Var2.setVisibility(i6);
                            }
                            R1();
                        }
                        this.e1 = false;
                        if (view instanceof oka) {
                            oka okaVar = (oka) view;
                            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                                z2 = true;
                            }
                            okaVar.b(z2, true);
                        } else if (view instanceof zoa) {
                            zoa zoaVar = (zoa) view;
                            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zoaVar.b(0, z, true);
                        } else if (view instanceof rka) {
                            rka rkaVar = (rka) view;
                            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                                z3 = true;
                            }
                            rkaVar.f(z3, true);
                        } else if (view instanceof kka) {
                            kka kkaVar = (kka) view;
                            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                                z4 = true;
                            }
                            kkaVar.e(z4, true);
                        } else if (view instanceof ty2) {
                            ty2 ty2Var = (ty2) view;
                            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                                z5 = true;
                            }
                            ty2Var.c(z5, true);
                        } else if (view instanceof yoa) {
                            yoa yoaVar = (yoa) view;
                            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                                z6 = true;
                            }
                            yoaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    bma bmaVar = this.u1;
                    joa[] joaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        joa joaVar = joaVarArr[i2];
                        int i7 = i - joaVar.m;
                        if (i7 >= 0 && i7 < joaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(joaVarArr[i2].a, i7, this.m1, this.f1, this.G, bmaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = joaVarArr[i2].a.indexOf(u87Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(en4.t(u87Var), 0, 0L, 0L, 0L, bmaVar);
                            } else {
                                PhotoViewer.r0().n1(joaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, bmaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof oka) {
                                oka okaVar2 = (oka) view;
                                TLRPC.Document F0 = u87Var.F0();
                                if (okaVar2.H) {
                                    if (u87Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = joaVarArr[i2].a.indexOf(u87Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(en4.t(u87Var), 0, 0L, 0L, 0L, bmaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(joaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, bmaVar);
                                        return;
                                    }
                                    pl.s2(u87Var, eVar.getParentActivity(), eVar);
                                } else if (!okaVar2.G) {
                                    u87 message = okaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    okaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    okaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (u87.o1(u87Var.k) != null) {
                                    webPage = u87.o1(u87Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(u87Var) == null) {
                                            eVar.createArticleViewer(false).L(u87Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        mx3.D0(eVar, u87Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((rka) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            roa A1 = A1(i2);
                            if (A1 != null) {
                                qbbVar = A1.s;
                            }
                            if (qbbVar != null) {
                                hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = u87Var.f1();
                                fcb a = fcb.a(this.n0[0].h);
                                a.e = new jk9(qbbVar, (byte) 28);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = pl.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, qbbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof kka) {
                        ((kka) view).a();
                    }
                }
                J1();
            }
        }
    }

    public final void Q1() {
        float f;
        float f2;
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        boolean z = true;
        pna pnaVar = this.n0[1];
        if (pnaVar == null || pnaVar.F != 11) {
            z = false;
        }
        if (z) {
            r7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = r7Var.animate();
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
        scaleX.scaleY(f3).withEndAction(new fla(this, z, (byte) 0)).setDuration(420L).setInterpolator(k63.h).start();
    }

    public final pna R(int i) {
        int i2 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i2 < pnaVarArr.length) {
                pna pnaVar = pnaVarArr[i2];
                if (pnaVar != null && pnaVar.F == i) {
                    return pnaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(u87 u87Var, View view, int i, boolean z) {
        vla vlaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        ena enaVar;
        qbb qbbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && u87Var != null && ((vlaVar = this.c0) == null || !vlaVar.f)) {
                pl.v1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof yoa) {
                        yoa yoaVar = (yoa) view;
                        yoaVar.k(yoaVar.r, yoaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = u87Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        dy5 L = dy5.L(eVar, view);
                        dy5 M = L.M();
                        M.b(2131231246, qf6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                        M.k();
                        dy5.e(M, getStoriesController().A(j, true), hashSet, true, new is9(this, storyItem2, L, (byte) 20), new jv0(this, hashSet, storyItem2, L, (byte) 21));
                        L.b(2131231772, qf6.M0(2131744446, null), new a20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232365, qf6.M0(2131744430, null), new tka(this, u87Var, view, i, (byte) 1), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232801, qf6.M0(2131744431, null), new zka(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232337, qf6.M0(2131744432, null), new tka(this, x1, storyItem, v, (byte) 2), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (enaVar = this.f0) != null && (qbbVar = enaVar.s) != null) {
                                if (qbbVar.m(storyItem.id)) {
                                    L.b(2131231007, qf6.M0(2131744428, null), new Runnable(this) {
                                        public final uoa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            uoa uoaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                                    String M0 = qf6.M0(2131751444, null);
                                                    qd qdVar = alertDialog$Builder.a;
                                                    qdVar.S = M0;
                                                    qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                                    alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                                    qdVar.show();
                                                    qdVar.h();
                                                    return;
                                                case 1:
                                                    uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    uoaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, qf6.M0(2131744433, null), new Runnable(this) {
                                        public final uoa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            uoa uoaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                                    String M0 = qf6.M0(2131751444, null);
                                                    qd qdVar = alertDialog$Builder.a;
                                                    qdVar.S = M0;
                                                    qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                                    alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                                    qdVar.show();
                                                    qdVar.h();
                                                    return;
                                                case 1:
                                                    uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    uoaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, qf6.M0(2131744438, null), new Runnable(this) {
                                public final uoa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    uoa uoaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                            String M0 = qf6.M0(2131751444, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                            alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                            qdVar.show();
                                            qdVar.h();
                                            return;
                                        case 1:
                                            uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            uoaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, qf6.M0(2131751555, null), new Runnable(this) {
                            public final uoa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                uoa uoaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                        String M0 = qf6.M0(2131751444, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M0;
                                        qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                        qdVar.show();
                                        qdVar.h();
                                        return;
                                    case 1:
                                        uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        uoaVar.G0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.Q = true;
                        L.R = (byte) 3;
                        Point point = pl.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        L.S = min;
                        L.T = (min << 2) / 3;
                        L.t = true;
                        L.a0 = true;
                        L.h0 = true;
                        L.c0();
                        return true;
                    }
                } else {
                    if (u87.B0(u87Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(u87Var.f1(), u87Var);
                    if (!u87Var.s(null, false)) {
                        this.d1++;
                    }
                    if (this.d1 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    this.o0.setVisibility(i2);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                        r7Var.setVisibility(i3);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        r7Var2.setVisibility(i4);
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
                    if (view instanceof oka) {
                        ((oka) view).b(true, true);
                    } else if (view instanceof zoa) {
                        ((zoa) view).b(i, true, true);
                    } else if (view instanceof rka) {
                        ((rka) view).f(true, true);
                    } else if (view instanceof kka) {
                        ((kka) view).e(true, true);
                    } else if (view instanceof ty2) {
                        ((ty2) view).c(true, true);
                    } else if (view instanceof yoa) {
                        ((yoa) view).i(true, true);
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
        qbb qbbVar;
        boolean o0 = o0();
        r7 r7Var = this.z0;
        r7 r7Var2 = this.y0;
        int i2 = 8;
        if (o0) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 9) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 8) {
            int i3 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.c1;
                if (i3 < sparseArrayArr[0].size()) {
                    u87 u87Var = (u87) sparseArrayArr[0].valueAt(i3);
                    ena enaVar = this.f0;
                    if (enaVar != null && (qbbVar = enaVar.s) != null && !qbbVar.m(u87Var.f1())) {
                        z = true;
                        break;
                    }
                    i3++;
                } else {
                    z = false;
                    break;
                }
            }
            if (r7Var2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var2.setVisibility(i);
            }
            if (r7Var != null) {
                if (!z) {
                    i2 = 0;
                }
                r7Var.setVisibility(i2);
            }
        } else if (x0(getClosestTab())) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        }
    }

    public boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.S1(boolean):void");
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
        pna pnaVar;
        int i;
        int i2;
        pna pnaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        pna[] pnaVarArr = this.n0;
        if (i3 != 0 || pnaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                pnaVarArr[0].setTranslationX((-f) * pnaVar2.getMeasuredWidth());
                pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth() - (pnaVarArr[0].getMeasuredWidth() * f));
            } else {
                pnaVarArr[0].setTranslationX(pnaVar.getMeasuredWidth() * f);
                pnaVarArr[1].setTranslationX((pnaVarArr[0].getMeasuredWidth() * f) - pnaVarArr[0].getMeasuredWidth());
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
            r7 r7Var = this.q0;
            if (r7Var != null && !s()) {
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
                pna pnaVar3 = pnaVarArr[0];
                pnaVarArr[0] = pnaVarArr[1];
                pnaVarArr[1] = pnaVar3;
                pnaVar3.setVisibility(8);
                if (r7Var != null && this.A0 == 2) {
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
            pna[] pnaVarArr = this.n0;
            boolean z = false;
            pna pnaVar = pnaVarArr[0];
            if (pnaVar != null) {
                int i = pnaVar.F;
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
                        mka.A(T);
                    } else if (Y(pnaVarArr[0].F) >= 5 || x0(pnaVarArr[0].F)) {
                        mka.E(T);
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
            pna[] pnaVarArr = this.n0;
            boolean z = false;
            pna pnaVar = pnaVarArr[0];
            if (pnaVar != null) {
                if (!this.n1 || !m0(pnaVar.F)) {
                    int i = pnaVarArr[0].F;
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
                            mka.A(T);
                        } else if (Y(pnaVarArr[0].F) >= 5 || x0(pnaVarArr[0].F)) {
                            mka.E(T);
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
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        if (pnaVar != null && h0(pnaVar.F)) {
            f2 = 0.0f + f;
        }
        pna pnaVar2 = pnaVarArr[0];
        if (pnaVar2 != null && h0(pnaVar2.F)) {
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
        poa poaVar = this.h0.x;
        if (poaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            poaVar.b(z4);
        }
        poa poaVar2 = this.f0.x;
        if (poaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            poaVar2.b(z3);
        }
        for (toa toaVar : this.o2.values()) {
            soa soaVar = toaVar.c;
            if (soaVar.s != null) {
                poa poaVar3 = soaVar.x;
                if (z && getClosestTab() == toaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                poaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            oma omaVar = this.M0;
            if (omaVar != null && omaVar.a() && getSelectedTab() == 11) {
                i = 2131745581;
            } else {
                i = 2131745549;
            }
            r7Var.setSearchFieldHint(qf6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        if (pnaVar != null && t0(pnaVar.F) && pnaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        pna pnaVar2 = pnaVarArr[0];
        if (pnaVar2 != null && t0(pnaVar2.F) && pnaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        roa A1;
        qbb qbbVar;
        if (m0(i) && (A1 = A1(i)) != null && (qbbVar = A1.s) != null) {
            return qbbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new v7a(eVar, j, this.p1[1], new ky7(this, j, i, (byte) 1)).show();
    }

    public final int Z(int i) {
        float f;
        vla vlaVar = this.c0;
        if (vlaVar != null && (x0(i) || i == 8)) {
            f = vlaVar.getVisibilityFactor() * pl.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        rj.s0(eVar, qf6.M0(2131751555, null), pl.U2(qf6.a0(null, null, 2131744436, getStoriesController().v(i, j))), qf6.M0(2131751555, null), true, new zc2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        stb resourceProvider = eVar.getResourceProvider();
        tf tfVar = new tf(this, j, i, (byte) 6);
        Pattern pattern = rj.a;
        rj.O(context, eVar, qf6.M0(2131744423, null), qf6.M0(2131744422, null), qf6.M0(2131744421, null), v, 12, qf6.M0(2131745992, null), resourceProvider, tfVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ci));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.Ai));
        hashSet.add(Integer.valueOf(wtb.Bi));
        hashSet.add(Integer.valueOf(wtb.K6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.sj));
        hashSet.add(Integer.valueOf(wtb.zi));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.li));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.x7));
        hashSet.add(Integer.valueOf(wtb.t7));
        hashSet.add(Integer.valueOf(wtb.w7));
        hashSet.add(Integer.valueOf(wtb.be));
        hashSet.add(Integer.valueOf(wtb.nd));
    }

    public final void b1(int i, boolean z) {
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr[0].F == i) {
            return;
        }
        pna pnaVar = pnaVarArr[1];
        pnaVar.F = i;
        pnaVar.setVisibility(0);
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
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                break;
            }
            pna pnaVar = pnaVarArr[i2];
            if (pnaVar != null) {
                int i4 = pnaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = pnaVarArr[i2].getTranslationX();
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
            pna[] pnaVarArr = this.n0;
            if (i2 < pnaVarArr.length) {
                pna pnaVar = pnaVarArr[i2];
                if (pnaVar != null) {
                    int i3 = pnaVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(pnaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rma rmaVar = this.L0;
        if (rmaVar != null) {
            canvas.save();
            canvas.translate(rmaVar.getX(), rmaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        nma nmaVar = this.U0;
        if (nmaVar != null) {
            int i = nmaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(nmaVar.getX(), nmaVar.getY());
                nmaVar.setDrawOverlay(true);
                nmaVar.draw(canvas);
                nmaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.e2 && (view instanceof pna) && this.i2 < this.g2) {
            canvas.save();
            canvas.clipRect(0, -this.i2, getWidth(), getHeight() + this.h2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            pna[] pnaVarArr = this.n0;
            float top = pnaVarArr[0].getTop();
            vla vlaVar = this.c0;
            if (vlaVar != null && ((i = pnaVarArr[0].F) == 8 || x0(i))) {
                top -= vlaVar.getVisualHeight();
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
        stb stbVar = this.I1;
        if (stbVar != null) {
            return stbVar.i(i);
        }
        return wtb.w0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        ena enaVar = this.f0;
        if (enaVar != null && enaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.z2.f()) {
                a10.v(qf6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), 2131623982, 36);
                return;
            }
            qbb qbbVar = enaVar.s;
            int i = qbbVar.c;
            ArrayList arrayList2 = qbbVar.g;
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
            if (arrayList3.size() > ah7.s1(i).n4.z2.f()) {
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
                    qbbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = ah7.s1(i).j1(qbbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new og2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                a10.v(qf6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), 2131623982, 36);
            } else if (z) {
                c41.b0(eVar).I(2131624055, pl.U2(qf6.G(arrayList.size(), "StoriesPinned", new Object[0])), qf6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                a10.v(qf6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), c41.b0(eVar), 2131624061, 36);
            }
        }
    }

    public final void f(View view) {
        pna[] pnaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(pnaVarArr[0]), indexOfChild(pnaVarArr[1])) + 1, sye.e(-1, 0, 48));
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
        pna pnaVar;
        rla rlaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        rma rmaVar = this.L0;
        SparseIntArray sparseIntArray = rmaVar.P;
        int i4 = rmaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        vla vlaVar = this.c0;
        if (vlaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = vlaVar.getCurrentAlbumId();
                }
            } else {
                voc vocVar = vlaVar.b;
                SparseIntArray sparseIntArray2 = vocVar.c0;
                int i7 = vocVar.G;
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
                pna[] pnaVarArr = this.n0;
                pna pnaVar2 = pnaVarArr[0];
                if (pnaVar2 != null && pnaVar2.F == 13 && (rlaVar = this.a0) != null) {
                    sr0 sr0Var = rlaVar.n;
                    if (!z) {
                    }
                }
                pna pnaVar3 = pnaVarArr[0];
                sla slaVar = this.b0;
                if (pnaVar3 != null && pnaVar3.F == 14 && slaVar != null) {
                    sr0 sr0Var2 = slaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (pnaVar = pnaVarArr[0]) == null || pnaVar.F != 13) && ((slaVar == null || !slaVar.h()) && (vlaVar == null || !vlaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    rmaVar.setEnabled(false);
                    pna pnaVar4 = pnaVarArr[1];
                    pnaVar4.F = i6;
                    pnaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth());
                    } else {
                        pnaVarArr[1].setTranslationX(-pnaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) qf6.M0(2131746416, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new no2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) qf6.M0(2131744450, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        u87 u87Var;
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
                if (num.intValue() > 0 && (u87Var = (u87) sparseArrayArr[i].get(num.intValue())) != null && (message = u87Var.k) != null && message.noforwards) {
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

    public SparseArray<u87> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        pna pnaVar;
        pna pnaVar2;
        boolean z;
        boolean z2;
        qbb qbbVar;
        qbb qbbVar2;
        float f = 1.0f;
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null && (pnaVar2 = pnaVarArr[1]) != null && pnaVar.w != null && pnaVar2.w != null) {
            int i = pnaVar.F;
            int i2 = pnaVar2.F;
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
                float visibilityFactor = 1.0f - pnaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - pnaVarArr[1].w.getVisibilityFactor();
                roa A1 = A1(pnaVarArr[0].F);
                if (i == 8 || (A1 != null && (qbbVar2 = A1.s) != null && qbbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                roa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (qbbVar = A12.s) == null || qbbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pl.T1(visibilityFactor, f, Math.abs(pnaVarArr[0].getTranslationX() / pnaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        if (pnaVar != null && pnaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return pnaVarArr[1].F;
            }
            if (Math.abs(pnaVarArr[1].getTranslationX()) < pnaVarArr[1].getMeasuredWidth() / 2.0f) {
                return pnaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public mc9 getCurrentListView() {
        cna cnaVar;
        pna pnaVar = this.n0[0];
        int i = pnaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (cnaVar = this.W) != null) {
            return cnaVar.a.A0;
        }
        return pnaVar.h;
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

    public r7 getSearchItem() {
        return this.q0;
    }

    public o79 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        vla vlaVar = this.c0;
        if (vlaVar != null && currentTabId == 8) {
            int currentAlbumId = vlaVar.getCurrentAlbumId();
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
            pna[] pnaVarArr = this.n0;
            if (i < pnaVarArr.length) {
                pna pnaVar = pnaVarArr[i];
                if (pnaVar != null) {
                    f = ((1.0f - Math.abs(pnaVar.getTranslationX() / getWidth())) * pnaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.z6));
        int i = wtb.z8;
        arrayList.add(new wub(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new wub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new wub(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = wtb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new wub(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (vub) null, i2));
        arrayList.add(new wub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (vub) null, wtb.xi));
        rma rmaVar = this.L0;
        arrayList.add(new wub(rmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.wi));
        arrayList.add(new wub(rmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.vi));
        arrayList.add(new wub(rmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.yi));
        nma nmaVar = this.U0;
        if (nmaVar != null) {
            arrayList.add(new wub(nmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.v7));
            arrayList.add(new wub(nmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.u7));
            arrayList.add(new wub(nmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.y7));
            arrayList.add(new wub(nmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.A7));
        }
        final int i3 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i3 < pnaVarArr.length) {
                vub vubVar = new vub() {
                    @Override
                    public final void b() {
                        pna[] pnaVarArr2 = uoa.this.n0;
                        int i4 = i3;
                        zla zlaVar = pnaVarArr2[i4].h;
                        if (zlaVar != null) {
                            int childCount = zlaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = pnaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof zoa) {
                                    zoa zoaVar = (zoa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        zoaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof m09) {
                                    ((m09) childAt).z(0);
                                } else if (childAt instanceof vgc) {
                                    ((vgc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new wub(pnaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
                arrayList.add(new wub(pnaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
                arrayList.add(new wub(pnaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
                int i4 = wtb.h6;
                arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, i4));
                arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, vubVar, wtb.n6));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.O7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.P7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.Q7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.R7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.S7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.T7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.U7));
                int i5 = wtb.i7;
                arrayList.add(new wub(pnaVarArr[i3].h, 8192, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
                int i6 = wtb.k7;
                arrayList.add(new wub(pnaVarArr[i3].h, 16384, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
                arrayList.add(new wub(pnaVarArr[i3].h, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
                arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, i4));
                arrayList.add(new wub(pnaVarArr[i3].h, 8192, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
                arrayList.add(new wub(pnaVarArr[i3].h, 16384, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
                arrayList.add(new wub(pnaVarArr[i3].h, 8192, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
                arrayList.add(new wub(pnaVarArr[i3].h, 16384, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
                arrayList.add(new wub(pnaVarArr[i3].h, 8192, new Class[]{zoa.class}, (Paint) null, (Drawable[]) null, vubVar, i5));
                arrayList.add(new wub(pnaVarArr[i3].h, 16384, new Class[]{zoa.class}, (Paint) null, (Drawable[]) null, vubVar, i6));
                arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{ty2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (vub) null, wtb.Ci));
                arrayList.add(new wub(pnaVarArr[i3].h, 8192, new Class[]{ty2.class}, (Paint) null, (Drawable[]) null, vubVar, i5));
                arrayList.add(new wub(pnaVarArr[i3].h, 16384, new Class[]{ty2.class}, (Paint) null, (Drawable[]) null, vubVar, i6));
                arrayList.add(new wub(pnaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (vub) null, wtb.b7));
                arrayList.add(new wub(pnaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
                arrayList.add(new wub(pnaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.r2;
    }

    public final void h(sna snaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = mhc.p(ah7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = oe2.K(ah7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        x07.u(sb, ah7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        snaVar.X(2131231764, new is9(this, sb2, eVar, (byte) 19), qf6.M0(2131744429, null), false, true);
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

    public final void h1(sc9 sc9Var) {
        if (sc9Var instanceof ooa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (sc9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            coa coaVar = this.Q;
            if (sc9Var == coaVar) {
                coaVar.r = null;
            }
        }
    }

    public final void i(sna snaVar) {
        float f;
        final View[] viewArr = {snaVar.X(2131232446, new Runnable(this) {
            public final uoa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                uoa uoaVar = this.b;
                switch (b) {
                    case 0:
                        uoaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        uoaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, qf6.M0(2131748393, null), false, false), snaVar.X(2131232447, new Runnable(this) {
            public final uoa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                uoa uoaVar = this.b;
                switch (b) {
                    case 0:
                        uoaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        uoaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, qf6.M0(2131748392, null), false, false)};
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
        sla slaVar = this.b0;
        if (slaVar != null && slaVar.h()) {
            return slaVar.g();
        }
        vla vlaVar = this.c0;
        if (vlaVar != null && vlaVar.f) {
            if (!vlaVar.a()) {
                roa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
            pna[] pnaVarArr = this.n0;
            if (i2 < pnaVarArr.length) {
                zla zlaVar = pnaVarArr[i2].h;
                if (zlaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < zlaVar.getChildCount(); i5++) {
                        View childAt = zlaVar.getChildAt(i5);
                        if (childAt instanceof yoa) {
                            yoa yoaVar = (yoa) childAt;
                            int messageId = yoaVar.getMessageId();
                            i4 = yoaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof oka) {
                            oka okaVar = (oka) childAt;
                            int f1 = okaVar.getMessage().f1();
                            i4 = okaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof kka) {
                            kka kkaVar = (kka) childAt;
                            i3 = kkaVar.getMessage().f1();
                            i4 = kkaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = pnaVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            roa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((u87) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            joa[] joaVarArr = this.w1;
                            if (i6 < joaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= joaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((u87) joaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = joaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((w86) zlaVar.getLayoutManager()).g1(i, (-pnaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                pna pnaVar = pnaVarArr[i2];
                                pnaVar.r.g1(i, (-pnaVar.h.getPaddingTop()) + i4);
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

    public final void j(zla zlaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = zlaVar.getChildCount();
        mn4 mn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zlaVar.getChildAt(i2);
            if (childAt instanceof mn4) {
                mn4Var = childAt;
            }
        }
        if (mn4Var != null) {
            zlaVar.removeView(mn4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new wma(this, zlaVar, sparseBooleanArray, mn4Var, i));
    }

    public final void j0() {
        pl.r(this.P0);
        fm1 fm1Var = this.N0;
        if (fm1Var.getTag() == null) {
            return;
        }
        fm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(fm1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fm1Var, View.TRANSLATION_Y, (-pl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(k63.g);
        this.O0.addListener(new uma(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        rma rmaVar;
        if (!this.R1 && (rmaVar = this.L0) != null) {
            rmaVar.g(null, i, rmaVar.Q.get(i));
        }
    }

    @Override
    public final void k(nh3 nh3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(nh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = nh3Var.getDialogId();
            fcb a = fcb.a((mc9) nh3Var.getParent());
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
        rma rmaVar = this.L0;
        if (rmaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            rmaVar.i(f, i2);
        }
        vla vlaVar = this.c0;
        if (vlaVar != null) {
            voc vocVar = vlaVar.b;
            if (x0(i)) {
                vocVar.g(f, x1(i));
            } else if (i == 8) {
                vocVar.g(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof mi5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i < pnaVarArr.length) {
                pna pnaVar = pnaVarArr[i];
                if (pnaVar.F != 7 || pnaVar.h.getAdapter() == null || pnaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    hna hnaVar = this.d0;
                    hnaVar.d = chatFull;
                    hnaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < pnaVarArr.length; i2++) {
                    pna pnaVar2 = pnaVarArr[i2];
                    if (pnaVar2.F == 7 && pnaVar2.h.getAdapter() != null) {
                        pl.r2(pnaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        o79 o79Var = this.v0;
        if (o79Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && o79Var.getAnimatedDrawable().b0 < 20) {
                o79Var.getAnimatedDrawable().L(0);
            } else {
                l79 animatedDrawable = o79Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            o79Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        pna[] pnaVarArr;
        boolean z;
        boolean z2;
        this.e2 = true;
        this.f2 = i;
        this.g2 = i2;
        this.h2 = i3;
        this.d2 = i4;
        p();
        sla slaVar = this.b0;
        if (slaVar != null) {
            if (slaVar.M != i2 || slaVar.N != i3) {
                slaVar.M = i2;
                slaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                slaVar.setClipChildren(z);
                sr0 sr0Var = slaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sr0Var.setClipChildren(z2);
                slaVar.p();
            }
            K1();
        }
        for (pna pnaVar : this.n0) {
            if (pnaVar != null) {
                pnaVar.setClipChildren(false);
                M1(pnaVar);
                setPageOverscan(pnaVar.h);
                setPageOverscan(pnaVar.n);
                int paddingTop = pnaVar.h.getPaddingTop();
                zla zlaVar = pnaVar.h;
                int paddingLeft = zlaVar.getPaddingLeft();
                zla zlaVar2 = pnaVar.h;
                int V = V(pnaVar.F);
                zlaVar2.h3 = V;
                int paddingRight = pnaVar.h.getPaddingRight();
                zla zlaVar3 = pnaVar.h;
                int U = U(w0());
                zlaVar3.i3 = U;
                zlaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - pnaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(pnaVar.h, new yka(pnaVar, paddingTop2, (byte) 1));
                }
                pnaVar.w.setPadding(0, i, 0, i4);
                cna cnaVar = this.W;
                if (cnaVar != null && cnaVar.getParent() == pnaVar) {
                    o1(pl.M(56.0f) + i, cnaVar);
                }
                rla rlaVar = this.a0;
                if (rlaVar != null && rlaVar.getParent() == pnaVar) {
                    o1(i, rlaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        pna R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            ona onaVar = R.n;
            if (m0) {
                onaVar.setAdapter(B1(this.s1));
            } else {
                onaVar.setAdapter(this.L);
            }
            ona onaVar2 = R.n;
            int paddingLeft = onaVar2.getPaddingLeft();
            ona onaVar3 = R.n;
            int V = V(R.F);
            onaVar3.h3 = V;
            int paddingRight = R.n.getPaddingRight();
            ona onaVar4 = R.n;
            int U = U(w0());
            onaVar4.i3 = U;
            onaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                pna[] pnaVarArr = this.n0;
                if (i3 >= pnaVarArr.length) {
                    break;
                }
                pna pnaVar = pnaVarArr[i3];
                if (pnaVar != null && ((i2 = pnaVar.F) == 0 || m0(i2))) {
                    pl.X3(pnaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new qma(this, R, (byte) 1));
            ofFloat.addListener(new kx0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(k63.f);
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
        bra braVar = this.I;
        if (braVar != null) {
            braVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = ah7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i < pnaVarArr.length) {
                zla zlaVar = pnaVarArr[i].h;
                if (zlaVar != null) {
                    zlaVar.getViewTreeObserver().addOnPreDrawListener(new xma(this, i, (byte) 0));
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
        uoa uoaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        jna jnaVar = this.G1;
        if (jnaVar.e() != null) {
            i3 = jnaVar.e().getHeight();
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
                if (childAt instanceof pna) {
                    uoaVar = this;
                    i4 = i;
                    uoaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    zla zlaVar = ((pna) childAt).h;
                    zlaVar.setPadding(0, zlaVar.f3, 0, zlaVar.g3);
                } else {
                    uoaVar = this;
                    i4 = i;
                    i5 = i2;
                    uoaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = uoaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                uoaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = uoaVar;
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
                    gk5 gk5Var = this.H1;
                    if (gk5Var != null) {
                        gk5Var.f(true);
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
                    pna[] pnaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            pnaVarArr[0].setTranslationX(0.0f);
                            pna pnaVar = pnaVarArr[1];
                            if (this.k1) {
                                i2 = pnaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -pnaVarArr[0].getMeasuredWidth();
                            }
                            pnaVar.setTranslationX(i2);
                            k1(0.0f, pnaVarArr[1].F);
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
                        pnaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            pnaVarArr[1].setTranslationX(x - pnaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / pnaVarArr[0].getMeasuredWidth();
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
                        k1(abs2, pnaVarArr[1].F);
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
            return oe2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public void p1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            bra braVar = this.I;
            if (braVar != null) {
                if (z) {
                    R1();
                    braVar.f0();
                } else {
                    braVar.L();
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
            this.T1.addListener(new t6a((byte) 2, this, z));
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
            TLRPC.User X1 = ah7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return false;
            }
            pna pnaVar = pnaVarArr[i];
            if (pnaVar != null) {
                zla zlaVar = pnaVar.h;
                if (zlaVar == null || !zlaVar.e0()) {
                    ona onaVar = pnaVarArr[i].n;
                    if (onaVar != null && onaVar.e0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof mi5);
    }

    public final boolean s0() {
        sla slaVar = this.b0;
        if (slaVar == null || !slaVar.h()) {
            vla vlaVar = this.c0;
            if (vlaVar != null && vlaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        vla vlaVar = this.c0;
        if (x1 != i) {
            if (vlaVar != null) {
                vlaVar.b.e(i, vlaVar.d.i(i));
                return;
            }
            return;
        }
        vlaVar.setReorderingAlbums(true);
        toa y1 = y1(i);
        soa soaVar = y1.c;
        pna R = R(y1.a);
        if (R == null) {
            return;
        }
        zla zlaVar = R.h;
        for (int i2 = 0; i2 < zlaVar.getChildCount(); i2++) {
            View childAt = zlaVar.getChildAt(i2);
            if (childAt instanceof yoa) {
                ((yoa) childAt).l(true, true);
            }
        }
        if (soaVar != null) {
            if (!soaVar.y) {
                soaVar.y = true;
            }
            this.N1 = soaVar.P();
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
                    joa[] joaVarArr = this.w1;
                    if (i2 >= joaVarArr.length) {
                        break;
                    }
                    if (joaVarArr[i2].b[1].size() == 0) {
                        joa joaVar = joaVarArr[i2];
                        joaVar.j[1] = this.g1.migrated_from_max_id;
                        joaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            rma rmaVar = this.L0;
            if (rmaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                rmaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(gk5 gk5Var) {
        this.H1 = gk5Var;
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
            pna[] pnaVarArr = this.n0;
            if (i6 >= pnaVarArr.length) {
                break;
            }
            pnaVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        vl3 vl3Var = this.S0;
        if (vl3Var != null) {
            if (vl3Var != null) {
                vl3Var.setTranslationY(this.Q1);
            }
        } else {
            nma nmaVar = this.U0;
            if (nmaVar != null) {
                nmaVar.setTranslationY(pl.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        fm1 fm1Var = this.N0;
        if (fm1Var.getTag() == null) {
            i5 = -pl.M(48.0f);
        }
        fm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(f25 f25Var) {
        pna[] pnaVarArr;
        this.j2 = f25Var;
        sla slaVar = this.b0;
        if (slaVar != null) {
            slaVar.setGlassEngine(f25Var);
        }
        for (pna pnaVar : this.n0) {
            if (pnaVar != null) {
                pnaVar.h.setCaptureSectionsDecoratorAllowed(true);
                f25Var.b(pnaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            pna[] pnaVarArr = this.n0;
            if (pnaVarArr != null) {
                for (pna pnaVar : pnaVarArr) {
                    if (pnaVar != null) {
                        zla zlaVar = pnaVar.h;
                        int paddingLeft = zlaVar.getPaddingLeft();
                        zla zlaVar2 = pnaVar.h;
                        int i2 = zlaVar2.f3;
                        int paddingRight = zlaVar2.getPaddingRight();
                        zla zlaVar3 = pnaVar.h;
                        int U = U(w0());
                        zlaVar3.i3 = U;
                        zlaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                pna[] pnaVarArr = this.n0;
                if (i < pnaVarArr.length) {
                    I1(pnaVarArr[i], true);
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
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (pnaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, pl.M(f)))) / 2.0f;
            pnaVarArr[i2].w.setTranslationY(f2);
            pnaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        rla rlaVar = this.a0;
        if (rlaVar != null) {
            rlaVar.setVisibleHeight(i);
        }
        sla slaVar = this.b0;
        if (slaVar != null) {
            slaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        pna pnaVar;
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null) {
            boolean m0 = m0(pnaVar.F);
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
        pna[] pnaVarArr;
        pna pnaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                pnaVarArr = this.n0;
                if (i < pnaVarArr.length) {
                    int i2 = pnaVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    pnaVar = null;
                    break;
                }
            }
            pnaVar = pnaVarArr[i];
            if (pnaVar != null) {
                int i3 = pnaVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        pnaVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        ona onaVar = pnaVar.n;
                        if (m02) {
                            onaVar.setAdapter(B1(this.s1));
                        } else {
                            onaVar.setAdapter(this.L);
                        }
                        ona onaVar2 = pnaVar.n;
                        onaVar2.setPadding(onaVar2.getPaddingLeft(), V(this.s1), pnaVar.n.getPaddingRight(), U(w0()));
                        pnaVar.r.x1(T);
                        pnaVar.n.c0();
                        pnaVar.r.O = new pma(this, pnaVar, (byte) 0);
                        pl.X3(pnaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (pna pnaVar2 : pnaVarArr) {
                                if (pnaVar2.F == this.s1) {
                                    pnaVar2.r.g1(this.s, this.w - pnaVar2.n.getPaddingTop());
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
            pna[] pnaVarArr = this.n0;
            if (i < pnaVarArr.length) {
                int childCount = pnaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = pnaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof ty2) {
                        ImageReceiver photoImage = ((ty2) childAt).getPhotoImage();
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
        pna[] pnaVarArr;
        try {
            this.J1.a(e0(wtb.d6));
            ee0 ee0Var = this.G0;
            if (ee0Var != null) {
                ee0Var.a(e0(wtb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(wtb.y8));
            }
            G1();
            invalidate();
            for (pna pnaVar : this.n0) {
                if (pnaVar != null && pnaVar.M) {
                    pnaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z2;
        toa y1 = y1(x1(getClosestTab()));
        soa soaVar = y1.c;
        if (soaVar != null && soaVar.s != null) {
            ArrayList P = soaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.N1 == null || z2) {
                    soaVar.s.C(P, true);
                }
            } else if (z2) {
                soaVar.s.C(this.N1, false);
                soaVar.f();
            }
        }
        this.N1 = null;
        vla vlaVar = this.c0;
        if (z) {
            vlaVar.setReorderingAlbums(false);
        } else {
            vlaVar.d(false, false);
        }
        pna R = R(y1.a);
        if (R != null) {
            zla zlaVar = R.h;
            for (int i = 0; i < zlaVar.getChildCount(); i++) {
                View childAt = zlaVar.getChildAt(i);
                if (childAt instanceof yoa) {
                    ((yoa) childAt).l(false, true);
                }
            }
        }
        if (soaVar != null && soaVar.y) {
            soaVar.y = false;
        }
    }

    public final boolean w() {
        pna pnaVar;
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null && (!this.n1 || !m0(pnaVar.F))) {
            boolean m0 = m0(pnaVarArr[0].F);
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
        pna pnaVar;
        pna pnaVar2;
        int measuredWidth2;
        pna pnaVar3;
        pna pnaVar4;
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
                pna[] pnaVarArr = this.n0;
                float x = pnaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < pnaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dja(this, (byte) 1));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(pnaVarArr[1], property, pnaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(pnaVarArr[1], property, -pnaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = pnaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], property, -pnaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(pnaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], property, pnaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(pnaVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new uma(this, (byte) 1));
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
        pna[] pnaVarArr;
        mc9 mc9Var;
        rla rlaVar;
        cna cnaVar;
        sla slaVar;
        View[] viewPages;
        for (pna pnaVar : this.n0) {
            if (pnaVar != null && pnaVar.getVisibility() == 0) {
                if (pnaVar.P != null) {
                    RectF rectF2 = this.l2;
                    if (zoc.c(pnaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        pnaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (pnaVar.F == 14 && (slaVar = this.b0) != null && slaVar.getParent() == pnaVar) {
                    for (View view : slaVar.h.getViewPages()) {
                        if ((view instanceof lz8) && view.getVisibility() == 0) {
                            wa waVar = ((lz8) view).f;
                            sl0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    if (pnaVar.F == 12 && (cnaVar = this.W) != null && cnaVar.getParent() == pnaVar) {
                        mc9Var = cnaVar.a.A0;
                    } else if (pnaVar.F == 13 && (rlaVar = this.a0) != null && rlaVar.getParent() == pnaVar) {
                        mc9Var = rlaVar.getCurrentListView();
                    } else {
                        mc9Var = pnaVar.h;
                    }
                    if (mc9Var != null && mc9Var.getVisibility() == 0) {
                        sl0.a(mc9Var, canvas, rectF, mc9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        toa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            sla slaVar = this.b0;
            if (slaVar == null || !slaVar.h()) {
                vla vlaVar = this.c0;
                if ((vlaVar == null || !vlaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final toa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.o2;
        toa toaVar = (toa) hashMap.get(valueOf);
        if (toaVar == null) {
            toa toaVar2 = new toa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), toaVar2);
            this.p2.put(Integer.valueOf(toaVar2.a), Integer.valueOf(i));
            return toaVar2;
        }
        return toaVar;
    }

    public final void z() {
        rma rmaVar = this.L0;
        if (!rmaVar.d(rmaVar.getCurrentTabId())) {
            int firstTabId = rmaVar.getFirstTabId();
            rmaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        joa[] joaVarArr = this.w1;
        joaVarArr[i].a.clear();
        joaVarArr[i].b[0].clear();
        joaVarArr[i].b[1].clear();
        joa joaVar = joaVarArr[i];
        joaVar.j[0] = i2;
        joaVar.i[0] = false;
        joaVar.l = false;
        joaVar.m = i3;
        joaVar.n = (joaVar.e() - i3) - 1;
        joa joaVar2 = joaVarArr[i];
        if (joaVar2.n < 0) {
            joaVar2.n = 0;
        }
        joaVar2.k = i2;
        joaVar2.o = true;
        joaVar2.g = false;
        joaVar2.p++;
        pna R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                pna[] pnaVarArr = this.n0;
                if (i4 < pnaVarArr.length) {
                    pna pnaVar = pnaVarArr[i4];
                    if (pnaVar.F == i) {
                        pnaVar.x.g1(Math.min(joaVarArr[i].e() - 1, joaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final toa z1(int i) {
        Integer num = (Integer) this.p2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (toa) this.o2.get(num);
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
    public final void o(nh3 nh3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(nh3 nh3Var) {
    }

    @Override
    public final void v(nh3 nh3Var) {
    }
}
