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
public abstract class eoa extends FrameLayout implements vsb, jr7, pg3, nb9 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final dh3 u2 = new dh3((byte) 3);
    public static final int v2 = gl.M(7.0f);
    public static final int w2 = gl.M(7.0f) + gl.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final sm4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final qd0 G0;
    public final tma G1;
    public final a H;
    public final ArrayList H0;
    public lj5 H1;
    public final kqa I;
    public final ArrayList I0;
    public final ysb I1;
    public final rqa J;
    public final ArrayList J0;
    public final e25 J1;
    public final lma K;
    public final ArrayList K0;
    public final rda K1;
    public final yna L;
    public final bma L0;
    public boolean L1;
    public final sna M;
    public final yla M0;
    public final on M1;
    public final rna N;
    public final rl1 N0;
    public q79 N1;
    public final rna O;
    public AnimatorSet O0;
    public int O1;
    public final rna P;
    public final dka P0;
    public boolean P1;
    public final nna Q;
    public final ArrayList Q0;
    public int Q1;
    public final uma R;
    public float R0;
    public AnimatorSet R1;
    public final sma S;
    public final bl3 S0;
    public final SparseArray S1;
    public final qma T;
    public final FrameLayout T0;
    public long T1;
    public final pna U;
    public final xla U0;
    public boolean U1;
    public final qna V;
    public final int V0;
    public int V1;
    public final mma W;
    public final Paint W0;
    public final ima W1;
    public boolean X0;
    public wab X1;
    public boolean Y0;
    public float Y1;
    public m99 Z0;
    public boolean Z1;
    public boolean a;
    public final ala a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final bla b0;
    public int b1;
    public int b2;
    public boolean c;
    public final fla c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final rma d0;
    public int d1;
    public int d2;
    public int e;
    public final ox5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final oma f0;
    public long f1;
    public int f2;
    public final boa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final zka h0;
    public TLRPC.UserFull h1;
    public k15 h2;
    public final boa i0;
    public AnimatorSet i1;
    public float i2;
    public final bna j0;
    public boolean j1;
    public final RectF j2;
    public final bna k0;
    public boolean k1;
    public Runnable k2;
    public final bna l0;
    public boolean l1;
    public int l2;
    public final xma m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final zma[] n0;
    public boolean n1;
    public final HashMap n2;
    public final r7 o0;
    public boolean o1;
    public int o2;
    public final r7 p0;
    public final int[] p1;
    public int p2;
    public final r7 q0;
    public float q1;
    public boolean q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public int r2;
    public int s;
    public float s0;
    public int s1;
    public int s2;
    public final TextView t0;
    public int t1;
    public final ImageView u0;
    public final lla u1;
    public final u69 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final tna[] w1;
    public int x;
    public final r7 x0;
    public final wna x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public eoa(Context context, long j, wna wnaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, tma tmaVar, int i4, ysb ysbVar, wl0 wl0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        wl0 wl0Var2;
        int i5;
        boolean z;
        ?? r14;
        eoa eoaVar;
        boolean z2;
        zma zmaVar;
        hla hlaVar;
        db9 db9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        eoa eoaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        ysb ysbVar2 = ysbVar;
        eoaVar2.y = new Rect();
        eoaVar2.n0 = new zma[2];
        eoaVar2.H0 = new ArrayList(10);
        eoaVar2.I0 = new ArrayList(10);
        eoaVar2.J0 = new ArrayList(10);
        eoaVar2.K0 = new ArrayList(10);
        eoaVar2.P0 = new dka(eoaVar2, (byte) 14);
        eoaVar2.Q0 = new ArrayList();
        eoaVar2.W0 = new Paint();
        eoaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        eoaVar2.n1 = false;
        eoaVar2.o1 = false;
        eoaVar2.p1 = new int[]{3, 3};
        eoaVar2.u1 = new lla(eoaVar2);
        eoaVar2.v1 = -5.0f;
        eoaVar2.w1 = new tna[9];
        eoaVar2.M1 = new on((int[]) null);
        eoaVar2.S1 = new SparseArray();
        eoaVar2.V1 = -1;
        eoaVar2.W1 = new ima(eoaVar2);
        eoaVar2.Y1 = 0.0f;
        eoaVar2.g2 = Integer.MAX_VALUE;
        eoaVar2.j2 = new RectF();
        eoaVar2.l2 = -1;
        eoaVar2.m2 = new HashMap();
        eoaVar2.n2 = new HashMap();
        eoaVar2.q2 = true;
        e25 e25Var = new e25();
        eoaVar2.J1 = e25Var;
        e25Var.a(eoaVar2.c0(ctb.d6));
        wl0 wl0Var3 = wl0Var == null ? new wl0(e25Var, e25Var, e25Var) : wl0Var;
        eoaVar2.F = i4;
        eoaVar2.I1 = ysbVar2;
        sm4 sm4Var = new sm4(context, null);
        eoaVar2.E = sm4Var;
        sm4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        eoaVar2.x1 = wnaVar;
        eoaVar2.G1 = tmaVar;
        int[] iArr = wnaVar.c;
        long j2 = wnaVar.s;
        eoaVar2.G = j2;
        int i11 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i11 == 0 ? i : 0, iArr[7], iArr[8]};
        eoaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                eoaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                eoaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || eoaVar2.s0()))) {
                eoaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                eoaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i12 = iArr2[1];
                    i6 = -1;
                    if (i12 == -1 || i12 > 0) {
                        eoaVar2.b1 = 1;
                    }
                } else {
                    i6 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                    eoaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                    eoaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                    eoaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                    eoaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || eoaVar2.s0())) {
                    eoaVar2.b1 = eoaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i13 = -1;
                    if (i2 != -1 && i11 == 0) {
                        eoaVar2.b1 = i2;
                    } else {
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = eoaVar2.a1;
                            if (i14 >= iArr3.length) {
                                break;
                            }
                            int i15 = iArr3[i14];
                            if (i15 == i13 || i15 > 0) {
                                break;
                            }
                            i14++;
                            i13 = -1;
                        }
                        eoaVar2.b1 = i14;
                    }
                } else {
                    eoaVar2.b1 = 14;
                }
            }
        } else {
            eoaVar2.b1 = i2;
        }
        eoaVar2.T0(i2);
        eoaVar2.g1 = chatFull2;
        eoaVar2.h1 = userFull;
        if (chatFull2 != null) {
            eoaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        eoaVar2.m1 = j3;
        int i16 = 0;
        while (true) {
            tna[] tnaVarArr = eoaVar2.w1;
            if (i16 >= tnaVarArr.length) {
                break;
            }
            tnaVarArr[i16] = new tna();
            eoaVar2.w1[i16].j[0] = bh3.B(eoaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            eoaVar2.w1[i16].j[1] = Integer.MAX_VALUE;
            eoaVar2.J(i16);
            if (eoaVar2.f1 != 0 && eoaVar2.g1 != null && eoaVar2.w1[i16].b[1].size() == 0) {
                tna tnaVar = eoaVar2.w1[i16];
                tnaVar.j[1] = eoaVar2.g1.migrated_from_max_id;
                tnaVar.i[1] = false;
            }
            i16++;
        }
        eoaVar2.y1 = eVar;
        eoaVar2.H = eVar.getActionBar();
        eoaVar2.I = eVar.getSimpleActionBar();
        eoaVar2.p1[0] = eoaVar2.Z0() <= 0 ? vja.p1 : eoaVar2.Z0();
        eoaVar2.p1[1] = eoaVar2.Z0() <= 0 ? vja.q1 : eoaVar2.Z0();
        nr7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        rda rdaVar = new rda(notificationCenter, eoaVar2);
        rdaVar.b(nr7.V);
        rdaVar.b(nr7.v);
        rdaVar.b(1);
        rdaVar.b(nr7.J);
        rdaVar.b(nr7.f2);
        rdaVar.b(nr7.g2);
        rdaVar.b(nr7.h2);
        rdaVar.b(nr7.A5);
        rdaVar.b(nr7.y5);
        rdaVar.b(nr7.g3);
        rdaVar.b(nr7.h3);
        rdaVar.b(nr7.r);
        rdaVar.b(nr7.H3);
        rdaVar.b(nr7.Y3);
        rdaVar.b(nr7.f1);
        eoaVar2.K1 = rdaVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i2 == 4) {
                wla wlaVar = new wla(eoaVar2, context);
                wlaVar.U.c();
                eoaVar2.J0.add(wlaVar);
            }
        }
        eoaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        eoaVar2.Y0 = false;
        eoaVar2.Z0 = null;
        yla ylaVar = eoaVar2.M0;
        if (ylaVar != null) {
            ylaVar.g(false);
        }
        eoaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(2131232554);
        eoaVar2.B0 = drawable;
        aub.x(eoaVar2, drawable, ctb.b7, ysbVar2, PorterDuff.Mode.MULTIPLY);
        bma bmaVar = eoaVar2.L0;
        int currentTabId = bmaVar != null ? bmaVar.getCurrentTabId() : i2;
        bma bmaVar2 = new bma(eoaVar2, context, eoaVar2.I1);
        int i18 = eoaVar2.b1;
        if (i18 != -1) {
            bmaVar2.setInitialTabId(i18);
            eoaVar2.b1 = -1;
        }
        bmaVar2.c0 = (short) 320;
        int i19 = ctb.wi;
        int i20 = ctb.vi;
        bmaVar2.M = i19;
        bmaVar2.N = i20;
        bmaVar2.updateColors();
        bmaVar2.setUseMinimalWidth(true);
        bmaVar2.setDelegate(new dma(eoaVar2));
        eoaVar2.L0 = bmaVar2;
        for (int i21 = 1; i21 >= 0; i21--) {
            eoaVar2.c1[i21].clear();
        }
        eoaVar2.d1 = 0;
        eoaVar2.Q0.clear();
        pna pnaVar = eoaVar2.U;
        if (pnaVar != null) {
            pnaVar.x.clear();
        }
        if (eoaVar2 instanceof rh5) {
            f = 10.0f;
        } else {
            kqa kqaVar = eoaVar2.I;
            if (kqaVar != null) {
                qqa F = kqaVar.F();
                a = F.a(0, 2131232505);
                if (eoaVar2.k0() || eoaVar2.q0()) {
                    f = 10.0f;
                } else {
                    rqa a2 = F.a(0, 2131231250);
                    eoaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(ve6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 x = eoaVar2.H.x();
                x.addOnLayoutChangeListener(new cma(eoaVar2));
                if (eoaVar2.m1 == eoaVar2.y1.getUserConfig().e() && (eoaVar2.y1 instanceof kp6) && eoaVar2.q()) {
                    eoaVar2.p0 = x.a(11, 2131232505);
                }
                a = x.a(0, 0);
            }
            r7 K = a.M().K(new jma(eoaVar2));
            eoaVar2.q0 = K;
            yla ylaVar2 = eoaVar2.M0;
            K.setSearchFieldHint(ve6.M0((ylaVar2 != null && ylaVar2.a() && eoaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(ve6.M0(2131745556, "Search"));
            if (eoaVar2.I != null) {
                ((rqa) K).Y(false, false);
            } else {
                K.setTranslationY(gl.M(f));
                eoaVar2.setSearchItemVisibility(eoaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        eoaVar2.u0 = imageView;
        imageView.setContentDescription(ve6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(gl.M(f));
        imageView.setVisibility(4);
        if (eoaVar2.I != null || eoaVar2.k0() || eoaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            eoaVar2.H.addView(imageView, uxe.e(48, 56, 85));
            ?? imageView2 = new ImageView(context);
            eoaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            aub.s(imageView2, ctb.y8, ysbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            eoaVar2.H.addView((View) imageView2, uxe.e(48, 56, 85));
        }
        imageView.setOnClickListener(new cka(eoaVar2, (byte) 4));
        rqa rqaVar = eoaVar2.J;
        if (rqaVar != null) {
            rqaVar.setOnClickListener(new cka(eoaVar2, (byte) 0));
        }
        r7 r7Var = eoaVar2.q0;
        if (r7Var != null && eoaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i22 = ctb.G6;
            aub.X(searchField, i22, ysbVar2);
            aub.D(searchField, ctb.Jj, ysbVar2);
            aub.v(searchField, i22, ysbVar2);
        }
        eoaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        eoaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context);
        eoaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        qd0 qd0Var = new qd0(true);
        eoaVar2.G0 = qd0Var;
        imageView3.setImageDrawable(qd0Var);
        int i23 = ctb.y8;
        qd0Var.a(eoaVar2.c0(i23));
        int i24 = ctb.z8;
        aub.R(imageView3, ctb.e0(eoaVar2.c0(i24), 1), null, aub.M(i24), ysbVar2);
        imageView3.setContentDescription(ve6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        eoaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new cka(eoaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        eoaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(gl.o());
        numberTextView.setTextColor(eoaVar2.c0(i23));
        linearLayout.addView(numberTextView, uxe.m(1.0f, 0, -1, 18, 0, 0));
        eoaVar2.Q0.add(numberTextView);
        if (!bh3.B(eoaVar2.m1)) {
            if (!eoaVar2.s0()) {
                eoaVar2.x0 = eoaVar2.F(context, 102, 2131232232, ve6.L0(2131754873));
                eoaVar2.w0 = eoaVar2.F(context, 100, 2131232173, ve6.L0(2131750539));
            }
            r7 F2 = eoaVar2.F(context, 103, 2131232301, ve6.L0(2131746964));
            eoaVar2.y0 = F2;
            F2.setVisibility(8);
            r7 F3 = eoaVar2.F(context, 104, 2131232421, ve6.L0(2131743491));
            eoaVar2.z0 = F3;
            F3.setVisibility(8);
            eoaVar2.E1();
        }
        eoaVar2.o0 = eoaVar2.F(context, 101, 2131232116, ve6.M0(2131751555, "Delete"));
        eoaVar2.K = new lma(eoaVar2, context);
        eoaVar2.L = new yna(eoaVar2, context);
        eoaVar2.N = new rna(eoaVar2, context, 1);
        eoaVar2.O = new rna(eoaVar2, context, 2);
        eoaVar2.P = new rna(eoaVar2, context, 4);
        eoaVar2.Q = new nna(eoaVar2, context, eoaVar2.y1.getCurrentAccount(), eoaVar2.y1.getResourceProvider());
        eoaVar2.R = new uma(eoaVar2, context);
        eoaVar2.j0 = new bna(eoaVar2, context, 1);
        eoaVar2.k0 = new bna(eoaVar2, context, 4);
        eoaVar2.l0 = new bna(eoaVar2, context, 3);
        eoaVar2.m0 = new xma(eoaVar2, context);
        eoaVar2.S = new sma(eoaVar2, context);
        eoaVar2.T = new qma(eoaVar2, context);
        eoaVar2.U = new pna(eoaVar2, context);
        eoaVar2.V = new qna(eoaVar2, context);
        if (!eoaVar2.s0() && !eoaVar2.h0() && eoaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", eoaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            mma mmaVar = new mma(eoaVar2, context, eoaVar2.y1.getParentLayout(), bundle);
            eoaVar2.W = mmaVar;
            long j4 = eoaVar2.m1;
            vv1 vv1Var = mmaVar.a;
            vv1Var.s4 = j4;
            vv1Var.pb = true;
            mmaVar.setClipToOutline(true);
            mmaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        rma rmaVar = new rma(eoaVar2, context);
        eoaVar2.d0 = rmaVar;
        if (eoaVar2.G == 0) {
            rmaVar.e = arrayList;
            rmaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        eoaVar2.f0 = new oma(eoaVar2, context);
        eoaVar2.e0 = new ox5(new pma(eoaVar2));
        eoaVar2.g0 = new boa(eoaVar2, context, false);
        eoaVar2.h0 = new zka(eoaVar2, context);
        eoaVar2.i0 = new boa(eoaVar2, context, true);
        eoaVar2.M = new sna(eoaVar2, context);
        boolean l0 = eoaVar2.l0();
        e eVar2 = eoaVar2.y1;
        if (l0) {
            eoaVar2.a0 = new ala(eoaVar2, context, eVar2, eoaVar2.m1);
            wl0Var2 = wl0Var3;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                eoaVar2.t0 = textView;
                textView.setText(ve6.L0(2131745666).toUpperCase());
                textView.setTypeface(gl.o());
                int i25 = ctb.Fi;
                aub.X(textView, i25, ysbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                aub.R(textView, ctb.e0(ctb.p1(0.15f, eoaVar2.c0(i25)), 3), null, aub.K(0.15f, i25), ysbVar2);
                textView.setPadding(gl.M(19.0f), 0, gl.M(19.0f), 0);
                ViewGroup viewGroup = eoaVar2.I;
                (viewGroup == null ? eoaVar2.H : viewGroup).addView(textView, uxe.e(-2, 56, 85));
                textView.setOnClickListener(new cka(eoaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = eoaVar2.y1;
                wl0Var2 = wl0Var3;
                i5 = 1;
                bla blaVar = new bla(eoaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) eoaVar2.y1).a(), ysbVar2, wl0Var2);
                ysbVar2 = ysbVar2;
                eoaVar2.b0 = blaVar;
                eoaVar2.F1();
                eoaVar2.c0 = new fla(eoaVar2, context, eoaVar2.getStoriesController().A(eoaVar2.m1, true), new ela(eoaVar2, context, eVar, ysbVar2));
            } else {
                wl0Var2 = wl0Var3;
                i5 = 1;
            }
            z = false;
        }
        eoaVar2.setWillNotDraw(z);
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (true) {
            zma[] zmaVarArr = eoaVar2.n0;
            if (i28 >= zmaVarArr.length) {
                break;
            }
            if (i28 == 0 && (zmaVar = zmaVarArr[i28]) != null && (hlaVar = zmaVar.x) != null) {
                i27 = hlaVar.K0();
                if (i27 == eoaVar2.n0[i28].x.A() - i5 || (db9Var = (db9) eoaVar2.n0[i28].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = db9Var.a.getTop();
                }
            }
            gla glaVar = new gla(eoaVar2, context);
            eoaVar2.addView(glaVar, uxe.d(-1, -1.0f, 51, 0.0f, eoaVar2.I0(), 0.0f, 0.0f));
            if (i28 == i5) {
                glaVar.setTranslationX(gl.q.x);
            }
            eoaVar2.n0[i28] = glaVar;
            glaVar.O = ysbVar2;
            hla hlaVar2 = new hla(eoaVar2, glaVar);
            glaVar.x = hlaVar2;
            hlaVar2.O = new ila(eoaVar2, glaVar);
            eoaVar2.n0[i28].d = new fd3();
            eoaVar2.n0[i28].d.n(280L);
            eoaVar2.n0[i28].d.o(q53.h);
            zma zmaVar2 = eoaVar2.n0[i28];
            zmaVar2.d.m = false;
            jla jlaVar = new jla(eoaVar2, context, ysbVar2, glaVar, hlaVar2);
            int i29 = i27;
            zmaVar2.h = jlaVar;
            eoaVar2.n0[i28].h.setFastScrollEnabled(1);
            eoaVar2.n0[i28].h.setScrollingTouchSlop(1);
            eoaVar2.n0[i28].h.setPinnedSectionOffsetY(-gl.M(f2));
            eoaVar2.n0[i28].h.setPadding(0, gl.M(54.0f), 0, 0);
            eoaVar2.n0[i28].h.setItemAnimator(null);
            eoaVar2.n0[i28].h.setClipToPadding(false);
            eoaVar2.n0[i28].h.setSectionsType(2);
            eoaVar2.n0[i28].h.setLayoutManager(hlaVar2);
            zma zmaVar3 = eoaVar2.n0[i28];
            int i30 = i26;
            zmaVar3.addView(zmaVar3.h, uxe.c(-1.0f, -1));
            eoaVar2.n0[i28].n = new tb9(context);
            zma zmaVar4 = eoaVar2.n0[i28];
            yma ymaVar = zmaVar4.n;
            kla klaVar = new kla(eoaVar2);
            zmaVar4.r = klaVar;
            ymaVar.setLayoutManager(klaVar);
            zma zmaVar5 = eoaVar2.n0[i28];
            zmaVar5.addView(zmaVar5.n, uxe.c(-1.0f, -1));
            eoaVar2.n0[i28].n.setVisibility(8);
            eoaVar2.n0[i28].n.i(new mla(glaVar));
            eoaVar2.n0[i28].h.i(new nla(eoaVar2, glaVar));
            eoaVar2.n0[i28].h.setOnItemClickListener(new cp1(eoaVar2, glaVar, context, j3, ysbVar, (byte) 1));
            eoaVar2.n0[i28].h.setOnScrollListener(new qla(eoaVar2, glaVar, hlaVar2));
            eoaVar2.n0[i28].h.setOnItemLongClickListener(new rla(eoaVar2, glaVar));
            if (i28 == 0 && i29 != -1) {
                hlaVar2.g1(i29, i30);
            }
            zma zmaVar6 = eoaVar2.n0[i28];
            zmaVar6.y = new sla(context, zmaVar6.h);
            eoaVar2.n0[i28].y.setVisibility(8);
            zma zmaVar7 = eoaVar2.n0[i28];
            jla jlaVar2 = zmaVar7.h;
            sla slaVar = zmaVar7.y;
            FrameLayout.LayoutParams c = uxe.c(-1.0f, -1);
            g56 g56Var = jlaVar2.c1;
            if (g56Var == null) {
                g56Var = new g56((byte) 17, jlaVar2.getContext(), jlaVar2);
                jlaVar2.c1 = g56Var;
            }
            g56Var.addView(slaVar, c);
            eoaVar2.n0[i28].s = new tla(eoaVar2, context, glaVar);
            tla tlaVar = eoaVar2.n0[i28].s;
            tlaVar.x = false;
            tlaVar.setClipToOutline(true);
            eoaVar2.n0[i28].s.setOutlineProvider(new ViewOutlineProvider());
            if (i28 != 0) {
                eoaVar2.n0[i28].setVisibility(8);
            }
            zma zmaVar8 = eoaVar2.n0[i28];
            zmaVar8.w = new vla(eoaVar2, context, zmaVar8.s);
            eoaVar2.n0[i28].w.d(8, false);
            eoaVar2.n0[i28].w.setAnimateLayoutChange(true);
            zma zmaVar9 = eoaVar2.n0[i28];
            zmaVar9.addView(zmaVar9.w, uxe.c(-1.0f, -1));
            eoaVar2.n0[i28].w.setOnTouchListener(new q02((byte) 25));
            eoaVar2.n0[i28].w.e(true, false);
            eoaVar2.n0[i28].w.d.setText(ve6.M0(2131747890, "NoResult"));
            eoaVar2.n0[i28].w.f.setVisibility(8);
            eoaVar2.n0[i28].w.e.setText(ve6.L0(2131745527));
            eoaVar2.n0[i28].w.f.setVisibility(8);
            zma zmaVar10 = eoaVar2.n0[i28];
            zmaVar10.w.addView(zmaVar10.s, uxe.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            zma zmaVar11 = eoaVar2.n0[i28];
            zmaVar11.h.setEmptyView(zmaVar11.w);
            eoaVar2.n0[i28].h.v1(0, true);
            zma[] zmaVarArr2 = eoaVar2.n0;
            zma zmaVar12 = zmaVarArr2[i28];
            zmaVar12.E = new lz6(zmaVar12.h, zmaVarArr2[i28].x);
            i28++;
            ysbVar2 = ysbVar;
            i27 = i29;
            i26 = i30;
            i5 = 1;
            j3 = j;
        }
        View view = eoaVar2.c0;
        if (view != null) {
            eoaVar2.addView(view, uxe.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        rl1 rl1Var = new rl1(context);
        eoaVar2.N0 = rl1Var;
        rl1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        rl1Var.setAlpha(0.0f);
        int i31 = ctb.nd;
        int i32 = ctb.be;
        rl1Var.U0 = i31;
        rl1Var.V0 = i32;
        rl1Var.setTranslationY(-gl.M(48.0f));
        eoaVar2.addView(rl1Var, uxe.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (zma zmaVar13 : eoaVar2.n0) {
            ab9 fastScroll = zmaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(wl0Var2, eoaVar2.I != null ? hzd.l(ysbVar) : hzd.n(ysbVar));
            }
        }
        if (eoaVar2.H()) {
            r14 = 0;
            eoaVar = eoaVar2;
        } else {
            zl0 l = eoaVar2.I != null ? hzd.l(ysbVar) : hzd.n(ysbVar);
            bl3 bl3Var = new bl3(context);
            eoaVar2.S0 = bl3Var;
            int M = gl.M(11.0f);
            int i33 = w2;
            bl3Var.setPadding(M, i33, gl.M(11.0f), i33);
            ul0 b = wl0Var2.b(bl3Var, l);
            b.s(gl.M(24.0f));
            b.r(gl.M(7.0f));
            bl3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            eoaVar2.T0 = frameLayout;
            bl3Var.addView(frameLayout);
            bl3Var.j(frameLayout, true, false);
            bl3Var.setOnAnimatedHeightChangedListener(new dka(eoaVar2, (byte) 0));
            xla xlaVar = new xla(eoaVar2, context, eVar, this, ysbVar);
            eoaVar2.U0 = xlaVar;
            frameLayout.addView(xlaVar);
            bl3Var.setCallFragmentContextView(xlaVar);
            eoaVar2.addView(bl3Var, uxe.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            xlaVar.setDelegate(new eka(eoaVar2));
            ul0 b2 = wl0Var2.b(eoaVar2.L0, l);
            yo8.r(b2, gl.M(18.0f), 6.666f);
            eoaVar2.L0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
            eoaVar2.L0.setClipToPadding(false);
            eoaVar2.L0.setBackground(null);
            eoaVar2.L0.setBlurredBackground(b2);
            eoaVar2.L0.setOpen(false);
            eoaVar2.addView(eoaVar2.L0, uxe.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = eoaVar2.getContext();
            e eVar4 = eoaVar2.y1;
            yla ylaVar3 = new yla(eoaVar2, context2, eVar4, eVar4.getCurrentAccount(), eoaVar2.h0() ? 0L : eoaVar2.m1, ysbVar);
            eoa eoaVar3 = eoaVar2;
            eoaVar3.M0 = ylaVar3;
            ylaVar3.d(wl0Var2, l);
            ylaVar3.setShown(0.0f);
            eoaVar3.addView(ylaVar3, uxe.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (eoaVar3.I == null) {
                ul0 b3 = wl0Var2.b(eoaVar3.E0, l);
                yo8.r(b3, gl.M(18.0f), 6.666f);
                eoaVar3.E0.setBackground(b3);
                z2 = false;
                eoaVar3.E0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                eoaVar3.addView(eoaVar3.E0, uxe.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            eoaVar3.n();
            eoaVar = eoaVar3;
            r14 = z2;
        }
        eoaVar.N1(r14);
        eoaVar.z1(r14);
        eoaVar.B(r14, r14);
        if (eoaVar.a1[r14] >= 0) {
            eoaVar.G0(r14);
        }
        fla flaVar = eoaVar.c0;
        if (flaVar == null || i3 <= 0) {
            return;
        }
        flaVar.setInitialTabId(i3);
    }

    public static bi G(int i, long j, ysb ysbVar, Context context) {
        bi biVar = new bi(context, ysbVar);
        ImageView imageView = (ImageView) biVar.d;
        TextView textView = (TextView) biVar.c;
        if (i == 0) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747919, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747921, null));
            return biVar;
        } else if (i == 1) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747880, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747881, null));
            return biVar;
        } else if (i == 2) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747875, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747876, null));
            return biVar;
        } else if (i == 3) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747877, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747878, null));
            return biVar;
        } else if (i == 4) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747882, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747883, null));
            return biVar;
        } else if (i == 5) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747879, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747931, null));
            return biVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ve6.M0(2131747929, null));
            return biVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return biVar;
        }
    }

    public static int Q(View view) {
        if (view instanceof ioa) {
            return ((ioa) view).getMessageId();
        }
        if (view instanceof xja) {
            return ((xja) view).getMessage().e1();
        }
        if (view instanceof tja) {
            return ((tja) view).getMessage().e1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Y(int i, boolean z) {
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

    public static int Z(TLRPC.ProfileTab profileTab) {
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

    public static dbb b(eoa eoaVar) {
        return eoaVar.getStoriesController();
    }

    public long getPlaylistTopicId() {
        if (ae2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    public dbb getStoriesController() {
        return fg7.s1(this.y1.getCurrentAccount()).O1();
    }

    public static boolean j0(int i) {
        if (i != 8 && i != 9 && !t0(i)) {
            return false;
        }
        return true;
    }

    public static void k1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static void m1(zma zmaVar, tna[] tnaVarArr, boolean z) {
        bca bcaVar;
        if (z) {
            if (vja.r1 > 0 && zmaVar.G == null && !zmaVar.I && zmaVar.h.getFastScroll() != null && zmaVar.h.getFastScroll().b0 && zmaVar.h.getFastScroll().getVisibility() == 0 && tnaVarArr[0].e() >= 50) {
                int i = vja.r1;
                int i2 = i - 1;
                if (i != i2) {
                    vja.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", vja.r1).apply();
                }
                zmaVar.I = true;
                Context context = zmaVar.getContext();
                aw8 aw8Var = new aw8(context, (byte) 7);
                TextView textView = new TextView(context);
                of4.v(14.0f, 2131745128, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = ctb.gg;
                aub.X(textView, i3, null);
                int M = gl.M(6.0f);
                int i4 = ctb.hg;
                ShapeDrawable b0 = ctb.b0(M, ctb.w0(null, i4, false));
                wtb M2 = aub.M(i4);
                aw8Var.setBackground(b0);
                aub.j(aw8Var, b0, M2, null, null);
                aw8Var.addView(textView, uxe.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(yn2.o(ctb.w0(null, i3, false), 76));
                paint2.setColor(ctb.w0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, gl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                aw8Var.addView((View) view, uxe.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                zmaVar.G = aw8Var;
                zmaVar.addView(aw8Var, uxe.c(-2.0f, -2));
                zmaVar.G.setAlpha(0.0f);
                zmaVar.G.setScaleX(0.8f);
                zmaVar.G.setScaleY(0.8f);
                zmaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                zmaVar.invalidate();
                bca bcaVar2 = new bca(zmaVar, aw8Var, (byte) 7);
                zmaVar.H = bcaVar2;
                gl.e3(bcaVar2, 4000L);
            }
        } else if (zmaVar.G != null && (bcaVar = zmaVar.H) != null) {
            gl.r(bcaVar);
            zmaVar.H.run();
            zmaVar.H = null;
            zmaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        kqa kqaVar = this.I;
        if (kqaVar != null) {
            kqaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(yma ymaVar) {
        if (this.c2 && ymaVar != null) {
            ymaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ymaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.e2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.f2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.f2;
                    ymaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.q0;
        if (r7Var == null) {
            return;
        }
        if (this.I != null) {
            B(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static boolean t0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final boolean A(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.A(android.view.MotionEvent):boolean");
    }

    public final void A0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void A1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!a8Var2.getCheckView().a.q && a8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            gl.B3(f, a8Var, null);
            return;
        }
        a8Var.setChecked(!a8Var.getCheckView().a.q);
        runnable.run();
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.q2 && !o0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            r7 r7Var = this.q0;
            if (r7Var != null) {
                if (z3 && q() && (p0(closestTab) || (closestTab == 11 && h0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((rqa) r7Var).Y(z4, z);
            }
            rqa rqaVar = this.J;
            if (rqaVar != null) {
                if (z3 && q() && !k0() && f0(closestTab)) {
                    z5 = true;
                }
                rqaVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        q79 q79Var = new q79(this, i, storyItem, (byte) 7);
        dbb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        p31.b0(this.y1).K(2131623980, gl.T2(ve6.G(1, "StoryRemovedFromAlbumTitle", str)), ve6.M0(2131743532, null), q79Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(ctb.y8);
                int c02 = c0(ctb.z8);
                if (c0 != this.r2 || c02 != this.s2) {
                    this.r2 = c0;
                    this.s2 = c02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(c0);
                            if (r7Var.getBackground() != null) {
                                ctb.F1(r7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int S;
        float f;
        float measuredWidth;
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[0];
        if (zmaVar != null && zmaVarArr[1] != null) {
            float f2 = 0.0f;
            fla flaVar = this.c0;
            if (flaVar != null) {
                if (j0(zmaVar.F) && zmaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (zmaVarArr[1].getVisibility() == 0) {
                    if (j0(zmaVarArr[1].F) && zmaVarArr[1].F != 9) {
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
                        measuredWidth = zmaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    flaVar.setTranslationX(measuredWidth);
                } else {
                    flaVar.setTranslationX(zmaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(flaVar.getTranslationX()) / flaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < zmaVarArr.length; i++) {
                    if (zmaVarArr[i].getVisibility() == 0) {
                        jla jlaVar = zmaVarArr[i].h;
                        if (jlaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = jlaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - jlaVar.getPaddingTop();
                        } else if (jlaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -gl.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (zmaVarArr[i].getTranslationX() / zmaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / gl.O(48.0f)));
                float S1 = gl.S1(0.9f, 1.0f, l);
                flaVar.setAlpha(l);
                flaVar.setScaleX(S1);
                flaVar.setScaleY(S1);
                flaVar.setTranslationY(this.O1 + f3);
                f2 = abs;
            }
            bl3 bl3Var = this.S0;
            if (bl3Var != null) {
                bl3Var.setTranslationY(this.O1);
            }
            if (this.Y1 != f2) {
                this.Y1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        p31.b0(this.y1).G(2131623980, 5000, ve6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new dka(this, (byte) 12));
            return;
        }
        lma lmaVar = this.K;
        if (lmaVar != null) {
            lmaVar.f();
        }
        rna rnaVar = this.N;
        if (rnaVar != null) {
            rnaVar.f();
        }
        rna rnaVar2 = this.O;
        if (rnaVar2 != null) {
            rnaVar2.f();
        }
        sna snaVar = this.M;
        if (snaVar != null) {
            snaVar.X(false);
        }
        rna rnaVar3 = this.P;
        if (rnaVar3 != null) {
            rnaVar3.f();
        }
        nna nnaVar = this.Q;
        if (nnaVar != null) {
            nnaVar.f();
        }
        uma umaVar = this.R;
        if (umaVar != null) {
            umaVar.f();
        }
        oma omaVar = this.f0;
        if (omaVar != null) {
            omaVar.f();
        }
        for (doa doaVar : this.m2.values()) {
            doaVar.c.f();
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.D():boolean");
    }

    public final void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(zma zmaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (zmaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        ab9 fastScroll = zmaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = zmaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            zmaVar.c.cancel();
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
                zmaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new fh4(fastScroll));
            zmaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final boolean E(boolean z) {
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
        J0(sparseArrayArr[0]);
        ala alaVar = this.a0;
        if (alaVar != null) {
            alaVar.h();
            alaVar.j();
        }
        l1(false);
        J1(z);
        pna pnaVar = this.U;
        if (pnaVar != null) {
            pnaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        sab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((xab) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        boolean z;
        float f;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            if (!this.y1.getMessagesController().E2(this.m1) && !e0()) {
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
                int i = ctb.z8;
                rf0 f0 = ctb.f0(c0(i), 5, -1);
                wtb M = aub.M(i);
                r7Var.setBackground(f0);
                aub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        kqa kqaVar = this.I;
        if (kqaVar != null) {
            r7Var = kqaVar.A().a(i, i2);
        } else {
            int i3 = ctb.z8;
            int c0 = c0(i3);
            int i4 = ctb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            u69 iconView = r7Var2.getIconView();
            ysb ysbVar = this.I1;
            if (iconView != null) {
                aub.s(r7Var2.getIconView(), i4, ysbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                wtb M = aub.M(i3);
                r7Var2.setBackground(background);
                aub.j(r7Var2, background, null, M, ysbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new hb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        sab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((xab) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        int i;
        bla blaVar = this.b0;
        if (blaVar != null) {
            int M = gl.M(48.0f) + this.d2;
            bl3 bl3Var = this.S0;
            if (bl3Var != null) {
                i = (int) bl3Var.c(gl.M(7.0f));
            } else {
                i = 0;
            }
            blaVar.setPaddingTop(M + i);
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !q0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = t2[i2];
                tna[] tnaVarArr = this.w1;
                if (!tnaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!bh3.B(j2)) {
                        tnaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = tnaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new rq6(this, tnaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void G1(boolean z) {
        bla blaVar;
        fla flaVar;
        boolean z2 = true;
        B(true, true);
        u69 u69Var = this.v0;
        if (u69Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((blaVar = this.b0) == null || !blaVar.g()) && ((flaVar = this.c0) == null || !flaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        u69Var.setAlpha(f);
        if (z) {
            if (U(1.0f) <= 0.5f) {
                z2 = false;
            }
            j(z2);
        } else if (this.A0 == 2) {
            if (this.s0 <= 0.1f) {
                z2 = false;
            }
            j(z2);
        } else {
            if (this.r0 >= 0.1f) {
                z2 = false;
            }
            j(z2);
        }
    }

    public boolean H() {
        return this instanceof rh5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        tna[] tnaVarArr = this.w1;
        if (i == 0) {
            byte b = tnaVarArr[0].q;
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
        tnaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, tnaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), tnaVarArr[i].p, null, null);
    }

    public final void H1(zma zmaVar) {
        boolean z;
        boolean g1 = zmaVar.h.g1();
        if (g1) {
            zmaVar.h.setSectionsDrawBackground(this.c2);
        }
        if (this.c2 && !g1 && zmaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        zmaVar.setDrawPageBackground(z);
        if (zmaVar.F == 15) {
            Drawable drawable = zmaVar.P;
            if (drawable == null) {
                drawable = zmaVar.getBackground();
            }
            Drawable d = dr8.d(drawable, this.y1.getCurrentAccount(), this.m1, ctb.I.o());
            if (!this.c2) {
                zmaVar.setWallpaper(null);
                zmaVar.setBackground(d);
                zmaVar.setOutlineProvider(new xi((byte) 17));
                zmaVar.setClipToOutline(true);
                return;
            }
            zmaVar.setBackground(null);
            zmaVar.setClipToOutline(false);
            zmaVar.setWallpaper(d);
            return;
        }
        zmaVar.setClipToOutline(false);
        zmaVar.setBackground(null);
        zmaVar.setWallpaper(null);
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        zma[] zmaVarArr = this.n0;
        motionEvent.offsetLocation(x - zmaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - zmaVarArr[0].getY()) - zmaVarArr[0].h.getFastScroll().getY());
        return zmaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(zma zmaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = zmaVar.F;
        if (i2 != 0 && !j0(i2)) {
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
        FrameLayout.LayoutParams d = uxe.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(zmaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = zmaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        zmaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        tna[] tnaVarArr = this.x1.n;
        if (tnaVarArr == null) {
            return false;
        }
        tna[] tnaVarArr2 = this.w1;
        if (i == 0) {
            tna tnaVar = tnaVarArr2[i];
            if (!tnaVar.h) {
                int[] iArr = tnaVar.f;
                int[] iArr2 = tnaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = tnaVarArr2[i].f;
            int[] iArr4 = tnaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        tnaVarArr2[i].a.addAll(tnaVarArr[i].a);
        tnaVarArr2[i].c.addAll(tnaVarArr[i].c);
        for (Map.Entry entry : tnaVarArr[i].d.entrySet()) {
            tnaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            tnaVarArr2[i].b[i2] = tnaVarArr[i].b[i2].clone();
            tna tnaVar2 = tnaVarArr2[i];
            int[] iArr5 = tnaVar2.j;
            tna tnaVar3 = tnaVarArr[i];
            iArr5[i2] = tnaVar3.j[i2];
            tnaVar2.i[i2] = tnaVar3.i[i2];
        }
        tnaVarArr2[i].e.addAll(tnaVarArr[i].e);
        return !tnaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i < zmaVarArr.length) {
                int childCount = zmaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zmaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof xja) {
                        ((xja) childAt).b(false, z);
                    } else if (childAt instanceof ioa) {
                        ((ioa) childAt).i(false, z);
                    } else if (childAt instanceof aka) {
                        ((aka) childAt).f(false, z);
                    } else if (childAt instanceof tja) {
                        ((tja) childAt).e(false, z);
                    } else if (childAt instanceof zx2) {
                        ((zx2) childAt).c(false, z);
                    } else if (childAt instanceof tg3) {
                        ((tg3) childAt).d0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean K(int i, dna dnaVar) {
        final ?? r15;
        dna dnaVar2;
        dna dnaVar3;
        boolean z;
        boolean z2;
        wab wabVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ala alaVar;
        ala alaVar2;
        ?? r11;
        byte b;
        int i2;
        z1b z1bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        dna dnaVar4;
        a8 a8Var2;
        a8 a8Var3;
        doa u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        fg7 s1 = fg7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i3 = u1.b;
            dnaVar.e0(2131231770, new hka(this, i3, (byte) 0), ve6.M0(2131744447, null), false, true);
            g(dnaVar, eVar, this.m1, i3);
            dnaVar.e0(2131232800, new hka(this, i3, (byte) 2), ve6.M0(2131744439, null), false, true);
            dnaVar.e0(2131232116, new hka(this, i3, (byte) 3), ve6.M0(2131744445, null), true, true);
            dnaVar.J();
            h(dnaVar);
            return true;
        }
        if (i == 14) {
            bla blaVar = this.b0;
            if (blaVar != null) {
                sy8 currentPage = blaVar.getCurrentPage();
                if (currentPage == null) {
                    z1bVar = null;
                } else {
                    z1bVar = currentPage.e;
                }
                if (z1bVar != null) {
                    long j2 = blaVar.c;
                    int i4 = blaVar.b;
                    if (j2 == bgc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = ae2.w(5, fg7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!z1bVar.c) {
                        str = 0;
                        a8Var = dnaVar.e0(2131231897, new bca(z1bVar, runnableArr, (byte) 8), ve6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (blaVar.b()) {
                        dnaVar.e0(2131231832, new dka(this, (byte) 10), ve6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (blaVar.e.h()) {
                        if (z1bVar.i().isEmpty() && !currentPage.d) {
                            dnaVar4 = dnaVar;
                        } else {
                            dnaVar.e0(2131232800, new dka(this, (byte) 11), ve6.M0(2131749983, str), false, true);
                            dnaVar4 = dnaVar;
                        }
                        z3 = true;
                    } else {
                        dnaVar4 = dnaVar;
                    }
                    if (z3) {
                        dnaVar4.J();
                    }
                    a8 M = dnaVar4.M(ve6.M0(2131750146, str));
                    a8 M2 = dnaVar4.M(ve6.M0(2131750150, str));
                    a8 M3 = dnaVar4.M(ve6.M0(2131750145, str));
                    a8 M4 = dnaVar4.M(ve6.M0(2131750147, str));
                    if (w) {
                        dnaVar4.J();
                        a8 M5 = dnaVar4.M(ve6.M0(2131750152, str));
                        a8Var3 = dnaVar4.M(ve6.M0(2131750151, str));
                        a8Var2 = M5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    z1b z1bVar2 = z1bVar;
                    a7a a7aVar = new a7a(a8Var, z1bVar2, M, M2, M3, M4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = a7aVar;
                    a7aVar.run();
                    wy8.j(M, z1bVar2, runnableArr[0], 1);
                    wy8.j(M2, z1bVar2, runnableArr[0], 2);
                    wy8.j(M3, z1bVar2, runnableArr[0], 4);
                    wy8.j(M4, z1bVar2, runnableArr[0], 8);
                    if (w) {
                        wy8.j(a8Var4, z1bVar2, runnableArr[0], 256);
                        wy8.j(a8Var5, z1bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (alaVar = this.a0) != null) {
            int itemsCount = alaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
                r11 = 0;
                alaVar2 = alaVar;
                b = 5;
                dnaVar.e0(2131232052, new dka(this, (byte) 3), ve6.M0(2131746436, null), false, true);
            } else {
                alaVar2 = alaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !alaVar2.d()) {
                dnaVar.e0(2131232800, new dka(this, (byte) 4), ve6.M0(2131746409, r11), false, true);
            }
            if (itemsCount > 0) {
                if (alaVar2.d()) {
                    i2 = 2131746407;
                } else {
                    i2 = 2131746408;
                }
                dnaVar.e0(2131232365, new dka(this, b), ve6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(alaVar2.getCurrentLang())) {
                dnaVar.e0(2131232116, new dka(this, (byte) 6), ve6.a0(r11, r11, 2131746410, u8c.E0(alaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            dnaVar.e0(2131232121, new dka(this, (byte) 7), ve6.M0(2131745584, null), false, true);
            dnaVar.J();
            dnaVar.e0(2131232191, new dka(this, (byte) 8), ve6.M0(2131754383, null), false, true);
            dnaVar.e0(2131232116, new dka(this, (byte) 9), ve6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                dnaVar2 = dnaVar;
                dnaVar2.e0(2131231772, new dka(this, (byte) 1), ve6.M0(2131744456, null), false, true);
                dnaVar2.J();
            } else {
                dnaVar2 = dnaVar;
                r15 = 1;
            }
            h(dnaVar2);
            if (!bh3.B(j)) {
                if (X1 == null || !X1.bot) {
                    dnaVar2.e0(2131232085, new hka(this, i, r15), ve6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !s0() && (M0 = fg7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        dnaVar3 = dnaVar;
                        dnaVar3.e0(2131232059, new dka(this, (byte) 2), ve6.M0(2131747529, null), false, true);
                    } else {
                        dnaVar3 = dnaVar;
                    }
                    tna[] tnaVarArr = this.w1;
                    if (!j0) {
                        tna tnaVar = tnaVarArr[0];
                        if (!tnaVar.w || !tnaVar.v) {
                            boolean[] zArr = tnaVar.i;
                            if (zArr[0] && zArr[r15] && tnaVar.l) {
                                return r15;
                            }
                        }
                    }
                    dnaVar3.J();
                    final a8 M6 = dnaVar3.M(ve6.M0(2131748399, null));
                    final a8 M7 = dnaVar3.M(ve6.M0(2131748398, null));
                    if (j0) {
                        final boa v1 = v1(i);
                        if (v1 != null && (wabVar = v1.s) != null) {
                            M6.setChecked(wabVar.n);
                            M7.setChecked(v1.s.o);
                        }
                        M6.setOnClickListener(new View.OnClickListener(this) {
                            public final eoa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final boa boaVar = v1;
                                final a8 a8Var6 = M7;
                                final a8 a8Var7 = M6;
                                eoa eoaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wab wabVar2;
                                                wab wabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                boa boaVar2 = boaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wabVar2.n = z4;
                                                            wabVar2.o = z5;
                                                            wabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wabVar3.n = z6;
                                                            wabVar3.o = z7;
                                                            wabVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wab wabVar2;
                                                wab wabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                boa boaVar2 = boaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wabVar2.n = z4;
                                                            wabVar2.o = z5;
                                                            wabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wabVar3.n = z6;
                                                            wabVar3.o = z7;
                                                            wabVar3.d(true);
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
                        M7.setOnClickListener(new View.OnClickListener(this) {
                            public final eoa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final boa boaVar = v1;
                                final a8 a8Var6 = M6;
                                final a8 a8Var7 = M7;
                                eoa eoaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wab wabVar2;
                                                wab wabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                boa boaVar2 = boaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wabVar2.n = z4;
                                                            wabVar2.o = z5;
                                                            wabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wabVar3.n = z6;
                                                            wabVar3.o = z7;
                                                            wabVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wab wabVar2;
                                                wab wabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                boa boaVar2 = boaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wabVar2.n = z4;
                                                            wabVar2.o = z5;
                                                            wabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wabVar3.n = z6;
                                                            wabVar3.o = z7;
                                                            wabVar3.d(true);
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
                    byte b2 = tnaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    M6.setChecked(z);
                    byte b3 = tnaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    M7.setChecked(z2);
                    M6.setOnClickListener(new View.OnClickListener(this) {
                        public final eoa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = M7;
                            final a8 a8Var7 = M6;
                            final eoa eoaVar = this.b;
                            switch (b4) {
                                case 0:
                                    eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            eoa eoaVar2 = eoaVar;
                                            switch (b5) {
                                                case 0:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eoaVar2.x();
                                                    return;
                                                default:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eoaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            eoa eoaVar2 = eoaVar;
                                            switch (b5) {
                                                case 0:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eoaVar2.x();
                                                    return;
                                                default:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eoaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    M7.setOnClickListener(new View.OnClickListener(this) {
                        public final eoa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final a8 a8Var6 = M6;
                            final a8 a8Var7 = M7;
                            final eoa eoaVar = this.b;
                            switch (b4) {
                                case 0:
                                    eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            eoa eoaVar2 = eoaVar;
                                            switch (b5) {
                                                case 0:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eoaVar2.x();
                                                    return;
                                                default:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eoaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    eoaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            eoa eoaVar2 = eoaVar;
                                            switch (b5) {
                                                case 0:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eoaVar2.x();
                                                    return;
                                                default:
                                                    eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eoaVar2.x();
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

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        float f2 = 0.0f;
        if (zmaVar != null && zmaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        zma zmaVar2 = zmaVarArr[0];
        if (zmaVar2 != null && zmaVar2.F == 11) {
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

    public final void L(int i, tb9 tb9Var, boolean z) {
        ena enaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((b86) tb9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((ena) arrayList.get(i2)).b) {
                        enaVar = (ena) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    enaVar = null;
                    break;
                }
            }
            if (enaVar == null) {
                enaVar = (ena) m00.g(1, arrayList);
            }
            if (enaVar != null) {
                v0(i, enaVar.d, enaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        wab wabVar;
        wab wabVar2;
        this.K1.a();
        oma omaVar = this.f0;
        if (omaVar != null && (wabVar2 = omaVar.s) != null && wabVar2 != null) {
            wabVar2.z(omaVar.w);
        }
        zka zkaVar = this.h0;
        if (zkaVar != null && (wabVar = zkaVar.s) != null && wabVar != null) {
            wabVar.z(zkaVar.w);
        }
        for (doa doaVar : this.m2.values()) {
            coa coaVar = doaVar.c;
            wab wabVar3 = coaVar.s;
            if (wabVar3 != null && wabVar3 != null) {
                wabVar3.z(coaVar.w);
            }
        }
    }

    public final void L1() {
        float f;
        float f2;
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        boolean z = true;
        zma zmaVar = this.n0[1];
        if (zmaVar == null || zmaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new a88((byte) 12, this, z)).setDuration(420L).setInterpolator(q53.h).start();
    }

    public final void M() {
        zma[] zmaVarArr;
        zma zmaVar;
        boolean z;
        int i;
        bc9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                zmaVarArr = this.n0;
                if (i2 < zmaVarArr.length) {
                    zmaVar = zmaVarArr[i2];
                    if (zmaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    zmaVar = null;
                    break;
                }
            }
            if (zmaVar != null) {
                boolean j0 = j0(zmaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                tna[] tnaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[j0 ? 1 : 0] = i4;
                    if (!j0) {
                        vja.A(i4);
                    } else if (W(zmaVar.F) >= 5) {
                        vja.E(this.t1);
                    }
                    for (int i5 = 0; i5 < zmaVarArr.length; i5++) {
                        zma zmaVar2 = zmaVarArr[i5];
                        if (zmaVar2 != null && zmaVar2.h != null && (((i = zmaVar2.F) == 0 || j0(i)) && (adapter = zmaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                tnaVarArr[0].g(false);
                            }
                            zmaVarArr[i5].n.setVisibility(8);
                            zmaVarArr[i5].x.x1(iArr[j0 ? 1 : 0]);
                            zmaVarArr[i5].h.c0();
                            zmaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                gl.W3(zmaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < zmaVarArr.length; i6++) {
                            zma zmaVar3 = zmaVarArr[i6];
                            if (zmaVar3.F == this.s1) {
                                View m = zmaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                zma zmaVar4 = zmaVarArr[i6];
                                zmaVar4.x.g1(this.s, (-zmaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    e1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        tnaVarArr[0].g(false);
                    }
                    zmaVar.n.setVisibility(8);
                    zmaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new ama(this, zmaVar, (byte) 0));
                    ofFloat.addListener(new tq1(this, z, j0 ? 1 : 0, zmaVar));
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void M0(int i, View view, a87 a87Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (a87Var != null && !this.r1) {
            fla flaVar = this.c0;
            if (flaVar == null || !flaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                wab wabVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || p()) {
                        if (a87.B0(a87Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                            sparseArrayArr[c].remove(a87Var.e1());
                            if (!a87Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(a87Var.e1(), a87Var);
                                if (!a87Var.s(null, false)) {
                                    this.d1++;
                                }
                            } else {
                                return;
                            }
                        }
                        J0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            l1(false);
                        } else {
                            j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
                            M1();
                        }
                        this.e1 = false;
                        if (view instanceof xja) {
                            xja xjaVar = (xja) view;
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z2 = true;
                            }
                            xjaVar.b(z2, true);
                        } else if (view instanceof joa) {
                            joa joaVar = (joa) view;
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            joaVar.b(0, z, true);
                        } else if (view instanceof aka) {
                            aka akaVar = (aka) view;
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z3 = true;
                            }
                            akaVar.f(z3, true);
                        } else if (view instanceof tja) {
                            tja tjaVar = (tja) view;
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z4 = true;
                            }
                            tjaVar.e(z4, true);
                        } else if (view instanceof zx2) {
                            zx2 zx2Var = (zx2) view;
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z5 = true;
                            }
                            zx2Var.c(z5, true);
                        } else if (view instanceof ioa) {
                            ioa ioaVar = (ioa) view;
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z6 = true;
                            }
                            ioaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    lla llaVar = this.u1;
                    tna[] tnaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        tna tnaVar = tnaVarArr[i2];
                        int i7 = i - tnaVar.m;
                        if (i7 >= 0 && i7 < tnaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(tnaVarArr[i2].a, i7, this.m1, this.f1, this.G, llaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = tnaVarArr[i2].a.indexOf(a87Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(of4.u(a87Var), 0, 0L, 0L, 0L, llaVar);
                            } else {
                                PhotoViewer.r0().n1(tnaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, llaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof xja) {
                                xja xjaVar2 = (xja) view;
                                TLRPC.Document F0 = a87Var.F0();
                                if (xjaVar2.H) {
                                    if (a87Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = tnaVarArr[i2].a.indexOf(a87Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(of4.u(a87Var), 0, 0L, 0L, 0L, llaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(tnaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, llaVar);
                                        return;
                                    }
                                    gl.r2(a87Var, eVar.getParentActivity(), eVar);
                                } else if (!xjaVar2.G) {
                                    a87 message = xjaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    xjaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    xjaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (a87.n1(a87Var.k) != null) {
                                    webPage = a87.n1(a87Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a87Var) == null) {
                                            eVar.createArticleViewer(false).L(a87Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        sw3.D0(eVar, a87Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((aka) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    Y0(str);
                                }
                            } catch (Exception e) {
                                ae4.g(e, true);
                            }
                        } else if (j0(i2)) {
                            boa v1 = v1(i2);
                            if (v1 != null) {
                                wabVar = v1.s;
                            }
                            if (wabVar != null) {
                                nhb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int e1 = a87Var.e1();
                                lbb a = lbb.a(this.n0[0].h);
                                a.e = new fg9(wabVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = gl.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, e1, wabVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof tja) {
                        ((tja) view).a();
                    }
                }
                E1();
            }
        }
    }

    public final void M1() {
        boolean z;
        int i;
        wab wabVar;
        boolean l0 = l0();
        r7 r7Var = this.z0;
        r7 r7Var2 = this.y0;
        int i2 = 8;
        if (l0) {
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
                    a87 a87Var = (a87) sparseArrayArr[0].valueAt(i3);
                    oma omaVar = this.f0;
                    if (omaVar != null && (wabVar = omaVar.s) != null && !wabVar.m(a87Var.e1())) {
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
        } else if (t0(getClosestTab())) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        }
    }

    public final void N(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!gl.P1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.D0.setTextSize(18);
            } else {
                this.D0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(a87 a87Var, View view, int i, boolean z) {
        fla flaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        oma omaVar;
        wab wabVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && a87Var != null && ((flaVar = this.c0) == null || !flaVar.f)) {
                gl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((t0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof ioa) {
                        ioa ioaVar = (ioa) view;
                        ioaVar.k(ioaVar.r, ioaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = a87Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean t0 = t0(getClosestTab());
                        ix5 L = ix5.L(eVar, view);
                        ix5 M = L.M();
                        M.b(2131231246, ve6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                        M.k();
                        ix5.e(M, getStoriesController().A(j, true), hashSet, true, new os9(this, storyItem2, L, (byte) 19), new wu0(this, hashSet, storyItem2, L, (byte) 21));
                        L.b(2131231772, ve6.M0(2131744454, null), new m10(L, M, (byte) 12), false);
                        L.k();
                        eoa eoaVar = this;
                        L.b(2131232365, ve6.M0(2131744438, null), new qka(eoaVar, a87Var, view, i, (byte) 0), false);
                        if (t0) {
                            int s1 = eoaVar.s1(eoaVar.getClosestTab());
                            String v = eoaVar.getStoriesController().v(s1, j);
                            L.b(2131232800, ve6.M0(2131744439, null), new hka(eoaVar, s1, (byte) 4), false);
                            String M0 = ve6.M0(2131744440, null);
                            qka qkaVar = new qka((byte) 1, s1, v, this, storyItem2);
                            eoaVar = this;
                            storyItem = storyItem2;
                            L.b(2131232337, M0, qkaVar, false);
                        } else {
                            storyItem = storyItem2;
                            if (eoaVar.getClosestTab() == 8 && (omaVar = eoaVar.f0) != null && (wabVar = omaVar.s) != null) {
                                if (wabVar.m(storyItem.id)) {
                                    L.b(2131231007, ve6.M0(2131744436, null), new Runnable(eoaVar) {
                                        public final eoa b;

                                        {
                                            this.b = eoaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            eoa eoaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                                    String M02 = ve6.M0(2131751444, null);
                                                    hd hdVar = alertDialog$Builder.a;
                                                    hdVar.S = M02;
                                                    hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                                    alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                                    hdVar.show();
                                                    hdVar.h();
                                                    return;
                                                case 1:
                                                    eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    eoaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, ve6.M0(2131744441, null), new Runnable(eoaVar) {
                                        public final eoa b;

                                        {
                                            this.b = eoaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            eoa eoaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                                    String M02 = ve6.M0(2131751444, null);
                                                    hd hdVar = alertDialog$Builder.a;
                                                    hdVar.S = M02;
                                                    hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                                    alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                                    hdVar.show();
                                                    hdVar.h();
                                                    return;
                                                case 1:
                                                    eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    eoaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, ve6.M0(2131744446, null), new Runnable(eoaVar) {
                                public final eoa b;

                                {
                                    this.b = eoaVar;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    eoa eoaVar2 = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                            String M02 = ve6.M0(2131751444, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M02;
                                            hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                            alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                            hdVar.show();
                                            hdVar.h();
                                            return;
                                        case 1:
                                            eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            eoaVar2.C0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, ve6.M0(2131751555, null), new Runnable(eoaVar) {
                            public final eoa b;

                            {
                                this.b = eoaVar;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                eoa eoaVar2 = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                        String M02 = ve6.M0(2131751444, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M02;
                                        hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                        hdVar.show();
                                        hdVar.h();
                                        return;
                                    case 1:
                                        eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        eoaVar2.C0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.Q = true;
                        L.R = (byte) 3;
                        Point point = gl.q;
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
                    if (a87.B0(a87Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(a87Var.e1(), a87Var);
                    if (!a87Var.s(null, false)) {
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
                    j1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.Q0;
                        if (i5 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i5);
                        gl.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof xja) {
                        ((xja) view).b(true, true);
                    } else if (view instanceof joa) {
                        ((joa) view).b(i, true, true);
                    } else if (view instanceof aka) {
                        ((aka) view).f(true, true);
                    } else if (view instanceof tja) {
                        ((tja) view).e(true, true);
                    } else if (view instanceof zx2) {
                        ((zx2) view).c(true, true);
                    } else if (view instanceof ioa) {
                        ((ioa) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
            }
        }
        return false;
    }

    public void N1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.N1(boolean):void");
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        ala alaVar;
        if (!l0()) {
            return ve6.M0(2131752990, null);
        }
        if (z && (alaVar = this.a0) != null) {
            return alaVar.getBotPreviewsSubtitle();
        }
        oma omaVar = this.f0;
        if (omaVar != null && omaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < omaVar.s.i.size(); i3++) {
                a87 a87Var = (a87) omaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = a87Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (a87.J4(messageMedia.document)) {
                        i2++;
                    } else if (a87Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return ve6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ve6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ve6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (!this.r1) {
            zma[] zmaVarArr = this.n0;
            boolean z = false;
            zma zmaVar = zmaVarArr[0];
            if (zmaVar != null) {
                int i = zmaVar.F;
                this.s1 = i;
                boolean j0 = j0(i);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], true);
                if (view != null && R == R(j0 ? 1 : 0, R, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[j0 ? 1 : 0] != R) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!j0) {
                        vja.A(R);
                    } else if (W(zmaVarArr[0].F) >= 5 || t0(zmaVarArr[0].F)) {
                        vja.E(R);
                    }
                    l(R);
                }
                if (R != R(j0 ? 1 : 0, R, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final zma P(int i) {
        int i2 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 < zmaVarArr.length) {
                zma zmaVar = zmaVarArr[i2];
                if (zmaVar != null && zmaVar.F == i) {
                    return zmaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void P0(float f) {
        zma zmaVar;
        int i;
        int i2;
        zma zmaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        zma[] zmaVarArr = this.n0;
        if (i3 != 0 || zmaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                zmaVarArr[0].setTranslationX((-f) * zmaVar2.getMeasuredWidth());
                zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() - (zmaVarArr[0].getMeasuredWidth() * f));
            } else {
                zmaVarArr[0].setTranslationX(zmaVar.getMeasuredWidth() * f);
                zmaVarArr[1].setTranslationX((zmaVarArr[0].getMeasuredWidth() * f) - zmaVarArr[0].getMeasuredWidth());
            }
            T0(getTabProgress());
            float U = U(f);
            this.s0 = U;
            int i4 = 4;
            if (U != 0.0f && q() && !k0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.u0.setVisibility(i);
            r7 r7Var = this.q0;
            if (r7Var != null && !q()) {
                if (s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = V(f);
                L1();
            }
            G1(false);
            if (i3 == 0) {
                zma zmaVar3 = zmaVarArr[0];
                zmaVarArr[0] = zmaVarArr[1];
                zmaVarArr[1] = zmaVar3;
                zmaVar3.setVisibility(8);
                if (r7Var != null && this.A0 == 2) {
                    if (s0()) {
                        i4 = 8;
                    }
                    setSearchItemVisibility(i4);
                }
                this.A0 = (byte) 0;
                q1();
            }
        }
    }

    public final Boolean P1(View view, View view2) {
        if (!this.r1) {
            zma[] zmaVarArr = this.n0;
            boolean z = false;
            zma zmaVar = zmaVarArr[0];
            if (zmaVar != null) {
                if (!this.n1 || !j0(zmaVar.F)) {
                    int i = zmaVarArr[0].F;
                    this.s1 = i;
                    boolean j0 = j0(i);
                    int[] iArr = this.p1;
                    int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], false);
                    if (view2 != null && R == R(j0 ? 1 : 0, R, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[j0 ? 1 : 0] != R) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!j0) {
                            vja.A(R);
                        } else if (W(zmaVarArr[0].F) >= 5 || t0(zmaVarArr[0].F)) {
                            vja.E(R);
                        }
                        l(R);
                    }
                    if (R != R(j0 ? 1 : 0, R, false)) {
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

    public final int R(int i, int i2, boolean z) {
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

    public final int S(boolean z) {
        int i;
        int i2 = this.b2 + this.f2;
        if (z) {
            i = gl.M(52.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public void S0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!s0() && !k0()) {
            z = false;
        } else {
            z = true;
        }
        zna znaVar = this.h0.x;
        if (znaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            znaVar.b(z4);
        }
        zna znaVar2 = this.f0.x;
        if (znaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            znaVar2.b(z3);
        }
        for (doa doaVar : this.m2.values()) {
            coa coaVar = doaVar.c;
            if (coaVar.s != null) {
                zna znaVar3 = coaVar.x;
                if (z && getClosestTab() == doaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                znaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            yla ylaVar = this.M0;
            if (ylaVar != null && ylaVar.a() && getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var.setSearchFieldHint(ve6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        int i2;
        int i3 = this.d2 + this.e2;
        int X = X(i) + gl.M(54.0f) + i3 + this.p2;
        if (i == 9) {
            i2 = gl.M(64.0f);
        } else {
            i2 = 0;
        }
        return X + i2;
    }

    public void T0(float f) {
        K0();
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        if (zmaVar != null && f0(zmaVar.F)) {
            f2 = 0.0f + f;
        }
        zma zmaVar2 = zmaVarArr[0];
        if (zmaVar2 != null && f0(zmaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(int i, long j, e eVar) {
        new f7a(eVar, j, this.p1[1], new tx7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        if (zmaVar != null && p0(zmaVar.F) && zmaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        zma zmaVar2 = zmaVarArr[0];
        if (zmaVar2 != null && p0(zmaVar2.F) && zmaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(int i, long j, e eVar) {
        ij.s0(eVar, ve6.M0(2131751555, null), gl.T2(ve6.a0(null, null, 2131744444, getStoriesController().v(i, j))), ve6.M0(2131751555, null), true, new mc2(this, j, i, (byte) 5));
    }

    public final int W(int i) {
        boa v1;
        wab wabVar;
        if (j0(i) && (v1 = v1(i)) != null && (wabVar = v1.s) != null) {
            return wabVar.g();
        }
        return 0;
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ysb resourceProvider = eVar.getResourceProvider();
        kf kfVar = new kf(this, j, i, (byte) 6);
        Pattern pattern = ij.a;
        ij.O(context, eVar, ve6.M0(2131744431, null), ve6.M0(2131744430, null), ve6.M0(2131744429, null), v, 12, ve6.M0(2131745997, null), resourceProvider, kfVar);
    }

    public final int X(int i) {
        float f;
        fla flaVar = this.c0;
        if (flaVar != null && (t0(i) || i == 8)) {
            f = flaVar.getVisibilityFactor() * gl.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void X0(int i, boolean z) {
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr[0].F == i) {
            return;
        }
        zma zmaVar = zmaVarArr[1];
        zmaVar.F = i;
        zmaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean E3 = gl.E3(str);
        e eVar = this.y1;
        if (E3) {
            ij.n0(eVar, str, true, true);
        } else {
            y01.u(eVar.getParentActivity(), str);
        }
    }

    public int Z0() {
        return -1;
    }

    public final float a0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                break;
            }
            zma zmaVar = zmaVarArr[i2];
            if (zmaVar != null) {
                int i4 = zmaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = zmaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void a1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        oma omaVar = this.f0;
        if (omaVar != null && omaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().l4.y2.f()) {
                m00.v(ve6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), 2131623982, 36);
                return;
            }
            wab wabVar = omaVar.s;
            int i = wabVar.c;
            ArrayList arrayList2 = wabVar.g;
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
            if (arrayList3.size() > fg7.s1(i).l4.y2.f()) {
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
                    wabVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = fg7.s1(i).j1(wabVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ag2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                m00.v(ve6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), 2131623982, 36);
            } else if (z) {
                p31.b0(eVar).I(2131624055, gl.T2(ve6.G(arrayList.size(), "StoriesPinned", new Object[0])), ve6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                m00.v(ve6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), p31.b0(eVar), 2131624061, 36);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Ci));
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.Ai));
        hashSet.add(Integer.valueOf(ctb.Bi));
        hashSet.add(Integer.valueOf(ctb.K6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.sj));
        hashSet.add(Integer.valueOf(ctb.zi));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.li));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.x7));
        hashSet.add(Integer.valueOf(ctb.t7));
        hashSet.add(Integer.valueOf(ctb.w7));
        hashSet.add(Integer.valueOf(ctb.be));
        hashSet.add(Integer.valueOf(ctb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 < zmaVarArr.length) {
                zma zmaVar = zmaVarArr[i2];
                if (zmaVar != null) {
                    int i3 = zmaVar.F;
                    if ((z && i == 8 && t0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(zmaVarArr[i2].getTranslationX() / getWidth())) + f;
                    }
                }
                i2++;
            } else {
                return f;
            }
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        int i;
        zma zmaVar;
        ala alaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        bma bmaVar = this.L0;
        SparseIntArray sparseIntArray = bmaVar.P;
        int i4 = bmaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        fla flaVar = this.c0;
        if (flaVar != null) {
            if (!t0(closestTab) && closestTab != 8) {
                if (t0(i6) || i6 == 8) {
                    i5 = flaVar.getCurrentAlbumId();
                }
            } else {
                wnc wncVar = flaVar.b;
                SparseIntArray sparseIntArray2 = wncVar.c0;
                int i7 = wncVar.G;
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
                i6 = t1(i5).a;
            }
        }
        if (i6 >= 0) {
            if (this.q0 != null && !q()) {
                if (s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = V(0.0f);
                K1(0.0f);
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!p() || !this.F1 || (getClosestTab() != 8 && !t0(getClosestTab())))) {
                zma[] zmaVarArr = this.n0;
                zma zmaVar2 = zmaVarArr[0];
                if (zmaVar2 != null && zmaVar2.F == 13 && (alaVar = this.a0) != null) {
                    fr0 fr0Var = alaVar.n;
                    if (!z) {
                    }
                }
                zma zmaVar3 = zmaVarArr[0];
                bla blaVar = this.b0;
                if (zmaVar3 != null && zmaVar3.F == 14 && blaVar != null) {
                    fr0 fr0Var2 = blaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (zmaVar = zmaVarArr[0]) == null || zmaVar.F != 13) && ((blaVar == null || !blaVar.g()) && (flaVar == null || !flaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    bmaVar.setEnabled(false);
                    zma zmaVar4 = zmaVarArr[1];
                    zmaVar4.F = i6;
                    zmaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth());
                    } else {
                        zmaVarArr[1].setTranslationX(-zmaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        ysb ysbVar = this.I1;
        if (ysbVar != null) {
            return ysbVar.i(i);
        }
        return ctb.w0(null, i, false);
    }

    public final boolean d0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final void d1(bc9 bc9Var) {
        if (bc9Var instanceof yna) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (bc9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            nna nnaVar = this.Q;
            if (bc9Var == nnaVar) {
                nnaVar.r = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        bma bmaVar = this.L0;
        if (bmaVar != null) {
            canvas.save();
            canvas.translate(bmaVar.getX(), bmaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        xla xlaVar = this.U0;
        if (xlaVar != null) {
            int i = xlaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(xlaVar.getX(), xlaVar.getY());
                xlaVar.setDrawOverlay(true);
                xlaVar.draw(canvas);
                xlaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof zma) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            zma[] zmaVarArr = this.n0;
            float top = zmaVarArr[0].getTop();
            fla flaVar = this.c0;
            if (flaVar != null && ((i = zmaVarArr[0].F) == 8 || t0(i))) {
                top -= flaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + gl.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e(View view) {
        zma[] zmaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(zmaVarArr[0]), indexOfChild(zmaVarArr[1])) + 1, uxe.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        a87 a87Var;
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
                if (num.intValue() > 0 && (a87Var = (a87) sparseArrayArr[i].get(num.intValue())) != null && (message = a87Var.k) != null && message.noforwards) {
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

    public final void e1() {
        int i;
        int i2 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 < zmaVarArr.length) {
                jla jlaVar = zmaVarArr[i2].h;
                if (jlaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < jlaVar.getChildCount(); i5++) {
                        View childAt = jlaVar.getChildAt(i5);
                        if (childAt instanceof ioa) {
                            ioa ioaVar = (ioa) childAt;
                            int messageId = ioaVar.getMessageId();
                            i4 = ioaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof xja) {
                            xja xjaVar = (xja) childAt;
                            int e1 = xjaVar.getMessage().e1();
                            i4 = xjaVar.getTop();
                            i3 = e1;
                        }
                        if (childAt instanceof tja) {
                            tja tjaVar = (tja) childAt;
                            i3 = tjaVar.getMessage().e1();
                            i4 = tjaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = zmaVarArr[i2].F;
                        int i7 = -1;
                        if (j0(i6)) {
                            boa v1 = v1(i6);
                            if (v1 != null && v1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= v1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((a87) v1.s.i.get(i8)).e1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            tna[] tnaVarArr = this.w1;
                            if (i6 < tnaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= tnaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((a87) tnaVarArr[i6].a.get(i9)).e1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = tnaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((b86) jlaVar.getLayoutManager()).g1(i, (-zmaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                zma zmaVar = zmaVarArr[i2];
                                zmaVar.r.g1(i, (-zmaVar.h.getPaddingTop()) + i4);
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

    public final SpannableStringBuilder f() {
        if (this.a2 == null) {
            this.a2 = new SpannableStringBuilder();
            boolean l0 = l0();
            SpannableStringBuilder spannableStringBuilder = this.a2;
            if (l0) {
                spannableStringBuilder.append((CharSequence) ve6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new zn2(2131231151, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) ve6.M0(2131744458, null));
            }
        }
        return this.a2;
    }

    public final boolean f0(int i) {
        if (i != 0) {
            if (((i != 8 && !t0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.b0 == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void f1(int i) {
        bma bmaVar;
        if (!this.P1 && (bmaVar = this.L0) != null) {
            bmaVar.g(null, i, bmaVar.Q.get(i));
        }
    }

    public final void g(dna dnaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = ogc.p(fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = ae2.K(fg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        sw6.v(sb, fg7.s1(eVar.getCurrentAccount()).N2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        dnaVar.e0(2131231764, new os9(this, sb2, eVar, (byte) 18), ve6.M0(2131744437, null), false, true);
    }

    public final void g0() {
        gl.r(this.P0);
        rl1 rl1Var = this.N0;
        if (rl1Var.getTag() == null) {
            return;
        }
        rl1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(rl1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(rl1Var, View.TRANSLATION_Y, (-gl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(q53.g);
        this.O0.addListener(new ema(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        int i2;
        bma bmaVar = this.L0;
        if (bmaVar != null) {
            if (t0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            bmaVar.i(f, i2);
        }
        fla flaVar = this.c0;
        if (flaVar != null) {
            wnc wncVar = flaVar.b;
            if (t0(i)) {
                wncVar.g(f, s1(i));
            } else if (i == 8) {
                wncVar.g(f, 0);
            }
        }
    }

    public SparseArray<a87> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        zma zmaVar;
        zma zmaVar2;
        boolean z;
        boolean z2;
        wab wabVar;
        wab wabVar2;
        float f = 1.0f;
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (zmaVar2 = zmaVarArr[1]) != null && zmaVar.w != null && zmaVar2.w != null) {
            int i = zmaVar.F;
            int i2 = zmaVar2.F;
            if (!t0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!t0(i2) && i2 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - zmaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - zmaVarArr[1].w.getVisibilityFactor();
                boa v1 = v1(zmaVarArr[0].F);
                if (i == 8 || (v1 != null && (wabVar2 = v1.s) != null && wabVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                boa v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (wabVar = v12.s) == null || wabVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return gl.S1(visibilityFactor, f, Math.abs(zmaVarArr[0].getTranslationX() / zmaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        if (zmaVar != null && zmaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return zmaVarArr[1].F;
            }
            if (Math.abs(zmaVarArr[1].getTranslationX()) < zmaVarArr[1].getMeasuredWidth() / 2.0f) {
                return zmaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public tb9 getCurrentListView() {
        mma mmaVar;
        zma zmaVar = this.n0[0];
        int i = zmaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (mmaVar = this.W) != null) {
            return mmaVar.a.A0;
        }
        return zmaVar.h;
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

    public u69 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        fla flaVar = this.c0;
        if (flaVar != null && currentTabId == 8) {
            int currentAlbumId = flaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return t1(currentAlbumId).a;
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
            zma[] zmaVarArr = this.n0;
            if (i < zmaVarArr.length) {
                zma zmaVar = zmaVarArr[i];
                if (zmaVar != null) {
                    f = ((1.0f - Math.abs(zmaVar.getTranslationX() / getWidth())) * zmaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<cub> getThemeDescriptions() {
        ArrayList<cub> arrayList = new ArrayList<>();
        arrayList.add(new cub(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.z6));
        int i = ctb.z8;
        arrayList.add(new cub(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new cub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new cub(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = ctb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new cub(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (bub) null, i2));
        arrayList.add(new cub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bub) null, ctb.xi));
        bma bmaVar = this.L0;
        arrayList.add(new cub(bmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.wi));
        arrayList.add(new cub(bmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.vi));
        arrayList.add(new cub(bmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.yi));
        xla xlaVar = this.U0;
        if (xlaVar != null) {
            arrayList.add(new cub(xlaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bub) null, ctb.v7));
            arrayList.add(new cub(xlaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bub) null, ctb.u7));
            arrayList.add(new cub(xlaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bub) null, ctb.y7));
            arrayList.add(new cub(xlaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bub) null, ctb.A7));
        }
        final int i3 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i3 < zmaVarArr.length) {
                bub bubVar = new bub() {
                    @Override
                    public final void b() {
                        zma[] zmaVarArr2 = eoa.this.n0;
                        int i4 = i3;
                        jla jlaVar = zmaVarArr2[i4].h;
                        if (jlaVar != null) {
                            int childCount = jlaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = zmaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof joa) {
                                    joa joaVar = (joa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        joaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof tz8) {
                                    ((tz8) childAt).z(0);
                                } else if (childAt instanceof yfc) {
                                    ((yfc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new cub(zmaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
                arrayList.add(new cub(zmaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.i6));
                arrayList.add(new cub(zmaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
                int i4 = ctb.h6;
                arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, i4));
                arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{yfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, bubVar, ctb.n6));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.O7));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.P7));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.Q7));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.R7));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.S7));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.T7));
                arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.U7));
                int i5 = ctb.i7;
                arrayList.add(new cub(zmaVarArr[i3].h, 8192, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i5));
                int i6 = ctb.k7;
                arrayList.add(new cub(zmaVarArr[i3].h, 16384, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i6));
                arrayList.add(new cub(zmaVarArr[i3].h, 8, new Class[]{xja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bub) null, ctb.qj));
                arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, i4));
                arrayList.add(new cub(zmaVarArr[i3].h, 8192, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i5));
                arrayList.add(new cub(zmaVarArr[i3].h, 16384, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i6));
                arrayList.add(new cub(zmaVarArr[i3].h, 8192, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i5));
                arrayList.add(new cub(zmaVarArr[i3].h, 16384, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i6));
                arrayList.add(new cub(zmaVarArr[i3].h, 8192, new Class[]{joa.class}, (Paint) null, (Drawable[]) null, bubVar, i5));
                arrayList.add(new cub(zmaVarArr[i3].h, 16384, new Class[]{joa.class}, (Paint) null, (Drawable[]) null, bubVar, i6));
                arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{zx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (bub) null, ctb.Ci));
                arrayList.add(new cub(zmaVarArr[i3].h, 8192, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, bubVar, i5));
                arrayList.add(new cub(zmaVarArr[i3].h, 16384, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, bubVar, i6));
                arrayList.add(new cub(zmaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (bub) null, ctb.b7));
                arrayList.add(new cub(zmaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
                arrayList.add(new cub(zmaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(dna dnaVar) {
        float f;
        final View[] viewArr = {dnaVar.e0(2131232446, new Runnable(this) {
            public final eoa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                eoa eoaVar = this.b;
                switch (b) {
                    case 0:
                        eoaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        eoaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ve6.M0(2131748396, null), false, false), dnaVar.e0(2131232447, new Runnable(this) {
            public final eoa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                eoa eoaVar = this.b;
                switch (b) {
                    case 0:
                        eoaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        eoaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ve6.M0(2131748395, null), false, false)};
        View view = viewArr[0];
        float f2 = 0.5f;
        if (view != null) {
            view.setEnabled(s());
            View view2 = viewArr[0];
            if (s()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view2.setAlpha(f);
        }
        View view3 = viewArr[1];
        if (view3 != null) {
            view3.setEnabled(t());
            View view4 = viewArr[1];
            if (t()) {
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public boolean h0() {
        return false;
    }

    public final void h1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i < zmaVarArr.length) {
                zma zmaVar = zmaVarArr[i];
                if (zmaVar.F != 7 || zmaVar.h.getAdapter() == null || zmaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    rma rmaVar = this.d0;
                    rmaVar.d = chatFull;
                    rmaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < zmaVarArr.length; i2++) {
                    zma zmaVar2 = zmaVarArr[i2];
                    if (zmaVar2.F == 7 && zmaVar2.h.getAdapter() != null) {
                        gl.q2(zmaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void i(jla jlaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = jlaVar.getChildCount();
        sm4 sm4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = jlaVar.getChildAt(i2);
            if (childAt instanceof sm4) {
                sm4Var = childAt;
            }
        }
        if (sm4Var != null) {
            jlaVar.removeView(sm4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new gma(this, jlaVar, sparseBooleanArray, sm4Var, i));
    }

    public boolean i0() {
        return !(this instanceof rh5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        zma[] zmaVarArr;
        boolean z;
        boolean z2;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        bla blaVar = this.b0;
        if (blaVar != null) {
            if (blaVar.M != i2 || blaVar.N != i3) {
                blaVar.M = i2;
                blaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                blaVar.setClipChildren(z);
                fr0 fr0Var = blaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fr0Var.setClipChildren(z2);
                blaVar.n();
            }
            F1();
        }
        for (zma zmaVar : this.n0) {
            if (zmaVar != null) {
                zmaVar.setClipChildren(false);
                H1(zmaVar);
                setPageOverscan(zmaVar.h);
                setPageOverscan(zmaVar.n);
                int paddingTop = zmaVar.h.getPaddingTop();
                jla jlaVar = zmaVar.h;
                int paddingLeft = jlaVar.getPaddingLeft();
                jla jlaVar2 = zmaVar.h;
                int T = T(zmaVar.F);
                jlaVar2.h3 = T;
                int paddingRight = zmaVar.h.getPaddingRight();
                jla jlaVar3 = zmaVar.h;
                int S = S(s0());
                jlaVar3.i3 = S;
                jlaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - zmaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(zmaVar.h, new gka(zmaVar, paddingTop2, (byte) 1));
                }
                zmaVar.w.setPadding(0, i, 0, i4);
                mma mmaVar = this.W;
                if (mmaVar != null && mmaVar.getParent() == zmaVar) {
                    k1(gl.M(56.0f) + i, mmaVar);
                }
                ala alaVar = this.a0;
                if (alaVar != null && alaVar.getParent() == zmaVar) {
                    k1(i, alaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        int i;
        u69 u69Var = this.v0;
        if (u69Var != null && this.Z1 != z) {
            this.Z1 = z;
            if (!z && u69Var.getAnimatedDrawable().b0 < 20) {
                u69Var.getAnimatedDrawable().K(0);
            } else {
                r69 animatedDrawable = u69Var.getAnimatedDrawable();
                if (this.Z1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.K(i);
            }
            u69Var.getAnimatedDrawable().start();
        }
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        kqa kqaVar = this.I;
        if (kqaVar != null) {
            kqaVar.Z(i, z);
        }
    }

    @Override
    public final void k(tg3 tg3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            nhb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = tg3Var.getDialogId();
            lbb a = lbb.a((tb9) tg3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = gl.M(68.0f);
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

    public final void l(int i) {
        int i2;
        zma P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.G0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            yma ymaVar = P.n;
            if (j0) {
                ymaVar.setAdapter(w1(this.s1));
            } else {
                ymaVar.setAdapter(this.L);
            }
            yma ymaVar2 = P.n;
            int paddingLeft = ymaVar2.getPaddingLeft();
            yma ymaVar3 = P.n;
            int T = T(P.F);
            ymaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            yma ymaVar4 = P.n;
            int S = S(s0());
            ymaVar4.i3 = S;
            ymaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                zma[] zmaVarArr = this.n0;
                if (i3 >= zmaVarArr.length) {
                    break;
                }
                zma zmaVar = zmaVarArr[i3];
                if (zmaVar != null && ((i2 = zmaVar.F) == 0 || j0(i2))) {
                    gl.W3(zmaVarArr[i3].h);
                }
                i3++;
            }
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            e1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new ama(this, P, (byte) 1));
            ofFloat.addListener(new xw0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(q53.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = fg7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    public void l1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            kqa kqaVar = this.I;
            if (kqaVar != null) {
                if (z) {
                    M1();
                    kqaVar.g0();
                } else {
                    kqaVar.M();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.R1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.R1.setDuration(180L);
            this.R1.addListener(new c6a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 != null && (eVar = this.y1) != null) {
            return ae2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((gl.M(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(gl.M(52.0f) + i + i2, this.N0);
        k1(gl.M(4.0f) + i + i2, this.M0);
        k1(gl.M(48.0f) + i + i2, this.c0);
        if (this.l2 != i2) {
            this.l2 = i2;
            Runnable runnable = this.k2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean n0() {
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return false;
            }
            zma zmaVar = zmaVarArr[i];
            if (zmaVar != null) {
                jla jlaVar = zmaVar.h;
                if (jlaVar == null || !jlaVar.e0()) {
                    yma ymaVar = zmaVarArr[i].n;
                    if (ymaVar != null && ymaVar.e0()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            i++;
        }
    }

    public final void n1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.n1(int, boolean):void");
    }

    public final boolean o0() {
        bla blaVar = this.b0;
        if (blaVar == null || !blaVar.g()) {
            fla flaVar = this.c0;
            if (flaVar != null && flaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        fla flaVar = this.c0;
        if (s1 != i) {
            if (flaVar != null) {
                flaVar.b.e(i, flaVar.d.i(i));
                return;
            }
            return;
        }
        flaVar.setReorderingAlbums(true);
        doa t1 = t1(i);
        zma P = P(t1.a);
        if (P == null) {
            return;
        }
        jla jlaVar = P.h;
        for (int i2 = 0; i2 < jlaVar.getChildCount(); i2++) {
            View childAt = jlaVar.getChildAt(i2);
            if (childAt instanceof ioa) {
                ((ioa) childAt).l(true, true);
            }
        }
        coa coaVar = t1.c;
        if (coaVar != null && !coaVar.y) {
            coaVar.y = true;
        }
        G1(true);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i < zmaVarArr.length) {
                jla jlaVar = zmaVarArr[i].h;
                if (jlaVar != null) {
                    jlaVar.getViewTreeObserver().addOnPreDrawListener(new hma(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!D() && !this.L0.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        eoa eoaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        tma tmaVar = this.G1;
        if (tmaVar.e() != null) {
            i3 = tmaVar.e().getHeight();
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
                if (childAt instanceof zma) {
                    eoaVar = this;
                    i4 = i;
                    eoaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    jla jlaVar = ((zma) childAt).h;
                    jlaVar.setPadding(0, jlaVar.f3, 0, jlaVar.g3);
                } else {
                    eoaVar = this;
                    i4 = i;
                    i5 = i2;
                    eoaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = eoaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                eoaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = eoaVar;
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
        if (!this.P1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    lj5 lj5Var = this.H1;
                    if (lj5Var != null) {
                        lj5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= gl.M(90.0f) + this.d2) {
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
                    zma[] zmaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!b1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            zmaVarArr[0].setTranslationX(0.0f);
                            zma zmaVar = zmaVarArr[1];
                            if (this.k1) {
                                i2 = zmaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -zmaVarArr[0].getMeasuredWidth();
                            }
                            zmaVar.setTranslationX(i2);
                            g1(0.0f, zmaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            b1(motionEvent, z2);
                        }
                    } else if (this.A1) {
                        zmaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            zmaVarArr[1].setTranslationX(x - zmaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / zmaVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.r0 = 0.0f;
                        } else {
                            this.r0 = V(abs2);
                            K1(abs2);
                            float U = U(abs2);
                            this.s0 = U;
                            if (U != 0.0f && q() && !k0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.u0.setVisibility(i);
                        }
                        G1(false);
                        g1(abs2, zmaVarArr[1].F);
                        T0(getTabProgress());
                        S0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    r1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean l0 = l0();
        long j = this.m1;
        e eVar = this.y1;
        if (l0) {
            TLRPC.User X1 = fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            if (X1 == null || !X1.bot || !X1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!s0()) {
            if (eVar == null || !eVar.getMessagesController().O1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0(int i) {
        if (i == 7) {
            return this.G1.X();
        }
        if (!q0() && i != 0 && !j0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void p1(boolean z) {
        zma[] zmaVarArr;
        zma zmaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                zmaVarArr = this.n0;
                if (i < zmaVarArr.length) {
                    int i2 = zmaVarArr[i].F;
                    if (i2 == 0 || j0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    zmaVar = null;
                    break;
                }
            }
            zmaVar = zmaVarArr[i];
            if (zmaVar != null) {
                int i3 = zmaVar.F;
                this.s1 = i3;
                boolean j0 = j0(i3);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
                this.t1 = R;
                if (R != iArr[j0 ? 1 : 0]) {
                    if (!this.n1 || !j0(this.s1)) {
                        zmaVar.n.setVisibility(0);
                        boolean j02 = j0(this.s1);
                        yma ymaVar = zmaVar.n;
                        if (j02) {
                            ymaVar.setAdapter(w1(this.s1));
                        } else {
                            ymaVar.setAdapter(this.L);
                        }
                        yma ymaVar2 = zmaVar.n;
                        ymaVar2.setPadding(ymaVar2.getPaddingLeft(), T(this.s1), zmaVar.n.getPaddingRight(), S(s0()));
                        zmaVar.r.x1(R);
                        zmaVar.n.c0();
                        zmaVar.r.O = new zla(this, zmaVar, (byte) 0);
                        gl.W3(zmaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (zma zmaVar2 : zmaVarArr) {
                                if (zmaVar2.F == this.s1) {
                                    zmaVar2.r.g1(this.s, this.w - zmaVar2.n.getPaddingTop());
                                }
                            }
                            return;
                        }
                        e1();
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof rh5);
    }

    public boolean q0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i < zmaVarArr.length) {
                int childCount = zmaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zmaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof zx2) {
                        ImageReceiver photoImage = ((zx2) childAt).getPhotoImage();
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

    public boolean r0() {
        return false;
    }

    public final void r1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        zma zmaVar;
        zma zmaVar2;
        int measuredWidth2;
        zma zmaVar3;
        zma zmaVar4;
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
                    b1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.A1) {
                zma[] zmaVarArr = this.n0;
                float x = zmaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < zmaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mia(this, (byte) 1));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(zmaVarArr[1], property, zmaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(zmaVarArr[1], property, -zmaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = zmaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], property, -zmaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(zmaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], property, zmaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(zmaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new ema(this, (byte) 1));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                S0();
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

    public final boolean s() {
        zma zmaVar;
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null) {
            boolean j0 = j0(zmaVar.F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public boolean s0() {
        return false;
    }

    public final int s1(int i) {
        doa u1 = u1(i);
        if (u1 == null) {
            return -1;
        }
        return u1.b;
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
                    tna[] tnaVarArr = this.w1;
                    if (i2 >= tnaVarArr.length) {
                        break;
                    }
                    if (tnaVarArr[i2].b[1].size() == 0) {
                        tna tnaVar = tnaVarArr[i2];
                        tnaVar.j[1] = this.g1.migrated_from_max_id;
                        tnaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            bma bmaVar = this.L0;
            if (bmaVar != null) {
                if (k0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                bmaVar.setInitialTabId(i);
            }
            N1(true);
            z1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        N1(true);
        y();
    }

    public void setForwardRestrictedHint(lj5 lj5Var) {
        this.H1 = lj5Var;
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
        N1(true);
        y();
        if (iArr2[0] >= 0) {
            G0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.k2 = runnable;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.O1 = i2;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i6 >= zmaVarArr.length) {
                break;
            }
            zmaVarArr[i6].setTranslationY(this.O1);
            i6++;
        }
        bl3 bl3Var = this.S0;
        if (bl3Var != null) {
            if (bl3Var != null) {
                bl3Var.setTranslationY(this.O1);
            }
        } else {
            xla xlaVar = this.U0;
            if (xlaVar != null) {
                xlaVar.setTranslationY(gl.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        rl1 rl1Var = this.N0;
        if (rl1Var.getTag() == null) {
            i5 = -gl.M(48.0f);
        }
        rl1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(k15 k15Var) {
        zma[] zmaVarArr;
        this.h2 = k15Var;
        bla blaVar = this.b0;
        if (blaVar != null) {
            blaVar.setGlassEngine(k15Var);
        }
        for (zma zmaVar : this.n0) {
            if (zmaVar != null) {
                zmaVar.h.setCaptureSectionsDecoratorAllowed(true);
                k15Var.b(zmaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            zma[] zmaVarArr = this.n0;
            if (zmaVarArr != null) {
                for (zma zmaVar : zmaVarArr) {
                    if (zmaVar != null) {
                        jla jlaVar = zmaVar.h;
                        int paddingLeft = jlaVar.getPaddingLeft();
                        jla jlaVar2 = zmaVar.h;
                        int i2 = jlaVar2.f3;
                        int paddingRight = jlaVar2.getPaddingRight();
                        jla jlaVar3 = zmaVar.h;
                        int S = S(s0());
                        jlaVar3.i3 = S;
                        jlaVar.setPadding(paddingLeft, i2, paddingRight, S);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.g2 != i) {
            this.g2 = i;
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
                zma[] zmaVarArr = this.n0;
                if (i < zmaVarArr.length) {
                    D1(zmaVarArr[i], true);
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
        N1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            f1(8);
        }
    }

    public void setVisibleHeight(int i) {
        float f;
        this.Q1 = i;
        int i2 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (zmaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, gl.M(f)))) / 2.0f;
            zmaVarArr[i2].w.setTranslationY(f2);
            zmaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        ala alaVar = this.a0;
        if (alaVar != null) {
            alaVar.setVisibleHeight(i);
        }
        bla blaVar = this.b0;
        if (blaVar != null) {
            blaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        zma zmaVar;
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (!this.n1 || !j0(zmaVar.F))) {
            boolean j0 = j0(zmaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final doa t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        doa doaVar = (doa) hashMap.get(valueOf);
        if (doaVar == null) {
            doa doaVar2 = new doa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), doaVar2);
            this.n2.put(Integer.valueOf(doaVar2.a), Integer.valueOf(i));
            return doaVar2;
        }
        return doaVar;
    }

    public final boolean u0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !t0(getClosestTab())) || !this.F1)) {
            bla blaVar = this.b0;
            if (blaVar == null || !blaVar.g()) {
                fla flaVar = this.c0;
                if ((flaVar == null || !flaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final doa u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (doa) this.m2.get(num);
    }

    @Override
    public final void updateColors() {
        zma[] zmaVarArr;
        try {
            this.J1.a(c0(ctb.d6));
            qd0 qd0Var = this.G0;
            if (qd0Var != null) {
                qd0Var.a(c0(ctb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(ctb.y8));
            }
            B1();
            invalidate();
            for (zma zmaVar : this.n0) {
                if (zmaVar != null && zmaVar.M) {
                    zmaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void v(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        zma[] zmaVarArr;
        tb9 tb9Var;
        ala alaVar;
        mma mmaVar;
        bla blaVar;
        View[] viewPages;
        for (zma zmaVar : this.n0) {
            if (zmaVar != null && zmaVar.getVisibility() == 0) {
                if (zmaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (aoc.c(zmaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        zmaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (zmaVar.F == 14 && (blaVar = this.b0) != null && blaVar.getParent() == zmaVar) {
                    for (View view : blaVar.h.getViewPages()) {
                        if ((view instanceof sy8) && view.getVisibility() == 0) {
                            va vaVar = ((sy8) view).f;
                            fl0.a(vaVar, canvas, rectF, vaVar, viewGroup);
                        }
                    }
                } else {
                    if (zmaVar.F == 12 && (mmaVar = this.W) != null && mmaVar.getParent() == zmaVar) {
                        tb9Var = mmaVar.a.A0;
                    } else if (zmaVar.F == 13 && (alaVar = this.a0) != null && alaVar.getParent() == zmaVar) {
                        tb9Var = alaVar.getCurrentListView();
                    } else {
                        tb9Var = zmaVar.h;
                    }
                    if (tb9Var != null && tb9Var.getVisibility() == 0) {
                        fl0.a(tb9Var, canvas, rectF, tb9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        tna[] tnaVarArr = this.w1;
        tnaVarArr[i].a.clear();
        tnaVarArr[i].b[0].clear();
        tnaVarArr[i].b[1].clear();
        tna tnaVar = tnaVarArr[i];
        tnaVar.j[0] = i2;
        tnaVar.i[0] = false;
        tnaVar.l = false;
        tnaVar.m = i3;
        tnaVar.n = (tnaVar.e() - i3) - 1;
        tna tnaVar2 = tnaVarArr[i];
        if (tnaVar2.n < 0) {
            tnaVar2.n = 0;
        }
        tnaVar2.k = i2;
        tnaVar2.o = true;
        tnaVar2.g = false;
        tnaVar2.p++;
        zma P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                zma[] zmaVarArr = this.n0;
                if (i4 < zmaVarArr.length) {
                    zma zmaVar = zmaVarArr[i4];
                    if (zmaVar.F == i) {
                        zmaVar.x.g1(Math.min(tnaVarArr[i].e() - 1, tnaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final boa v1(int i) {
        doa u1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (t0(i) && (u1 = u1(i)) != null) {
            return u1.c;
        }
        return null;
    }

    public final void w0(String str) {
        getStoriesController().q(this.m1, str, new xka(this, (byte) 0));
    }

    public final boa w1(int i) {
        doa u1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!t0(i) || (u1 = u1(i)) == null) {
            return null;
        }
        return u1.d;
    }

    public final void x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.x():void");
    }

    public final void x0(TL_stories.StoryItem storyItem, xab xabVar) {
        getStoriesController().b(xabVar.a, this.m1, storyItem);
        gl.e3(new bca(this, xabVar, (byte) 9), 100L);
    }

    public final int x1(bc9 bc9Var) {
        if (bc9Var == this.f0) {
            return 8;
        }
        if (bc9Var == this.h0) {
            return 9;
        }
        for (doa doaVar : this.m2.values()) {
            if (doaVar.c == bc9Var) {
                return doaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        bma bmaVar = this.L0;
        if (!bmaVar.d(bmaVar.getCurrentTabId())) {
            int firstTabId = bmaVar.getFirstTabId();
            bmaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            z1(false);
        }
    }

    public final void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new yv9(this, storyItem, (byte) 7));
    }

    public final int y1(bc9 bc9Var) {
        if (bc9Var == this.g0) {
            return 8;
        }
        if (bc9Var == this.i0) {
            return 9;
        }
        for (doa doaVar : this.m2.values()) {
            if (doaVar.d == bc9Var) {
                return doaVar.a;
            }
        }
        return -1;
    }

    public final void z(zma zmaVar, tb9 tb9Var, b86 b86Var) {
        int abs;
        int b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        yc9 L;
        boolean z;
        a87 a87Var;
        jla jlaVar;
        wab wabVar;
        if (!this.r1 && this.N1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (tb9Var.getFastScroll() == null || !tb9Var.getFastScroll().n || currentTimeMillis - zmaVar.a >= 300) {
                zmaVar.a = currentTimeMillis;
                if ((!this.Y0 || !this.X0 || zmaVar.F == 11) && zmaVar.F != 7) {
                    int K0 = b86Var.K0();
                    if (K0 == -1) {
                        abs = 0;
                    } else {
                        abs = Math.abs(b86Var.M0() - K0) + 1;
                    }
                    if (tb9Var.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = tb9Var.getAdapter().b();
                    }
                    int i6 = zmaVar.F;
                    int[] iArr = this.p1;
                    tna[] tnaVarArr = this.w1;
                    if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 4) {
                        i = false;
                    } else {
                        b = tnaVarArr[i6].d() + tnaVarArr[i6].a.size();
                        tna tnaVar = tnaVarArr[i6];
                        i = false;
                        if (tnaVar.h && tnaVar.e.size() > 2 && zmaVar.F == 0 && tnaVarArr[i6].a.size() != 0) {
                            if (i6 == 0) {
                                i2 = iArr[0];
                            } else {
                                i2 = 1;
                            }
                            float f = i2;
                            int measuredHeight = (int) ((tb9Var.getMeasuredHeight() / (tb9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((ena) tnaVarArr[i6].e.get(1)).b) {
                                measuredHeight = ((ena) tnaVarArr[i6].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i3 = K0 + abs) < tnaVarArr[i6].m && tnaVarArr[0].m - i3 > measuredHeight)) {
                                q79 q79Var = new q79(this, i6, tb9Var, (byte) 6);
                                this.N1 = q79Var;
                                gl.d3(q79Var);
                                return;
                            }
                        }
                    }
                    int i7 = zmaVar.F;
                    if (i7 != 7) {
                        boolean j0 = j0(i7);
                        int i8 = zmaVar.F;
                        if (j0) {
                            boa v1 = v1(i8);
                            if (v1 != null && (wabVar = v1.s) != null && K0 + abs > wabVar.i() - iArr[1]) {
                                v1.P();
                            }
                        } else if (i8 == 6) {
                            if (abs > 0) {
                                sma smaVar = this.S;
                                boolean z2 = smaVar.h;
                                ArrayList arrayList = smaVar.d;
                                if (!z2 && !smaVar.e && !arrayList.isEmpty() && K0 + abs >= b - 5) {
                                    smaVar.E(((TLRPC.Chat) m00.g(1, arrayList)).id);
                                }
                            }
                        } else {
                            e eVar = this.y1;
                            if (i8 == 11) {
                                int i9 = i;
                                int i10 = -1;
                                while (true) {
                                    int childCount = zmaVar.h.getChildCount();
                                    jlaVar = zmaVar.h;
                                    if (i9 >= childCount) {
                                        break;
                                    }
                                    View childAt = jlaVar.getChildAt(i9);
                                    zmaVar.h.getClass();
                                    i10 = Math.max(RecyclerView.S(childAt), i10);
                                    i9++;
                                }
                                bc9 adapter = jlaVar.getAdapter();
                                qna qnaVar = this.V;
                                int i11 = i10 + 1;
                                if (adapter == qnaVar) {
                                    if (i11 >= qnaVar.h.size() + qnaVar.e.size() && !qnaVar.s && !qnaVar.r) {
                                        qnaVar.r = true;
                                        qnaVar.F();
                                        return;
                                    }
                                    return;
                                } else if (i11 >= eVar.getMessagesController().F1().i.size()) {
                                    eVar.getMessagesController().F1().g(i);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            int i12 = 10;
                            if (i8 != 10 && i8 != 12 && i8 != 13 && i8 != 14) {
                                if (i8 == 0) {
                                    i12 = 3;
                                } else if (i8 != 5) {
                                    i12 = 6;
                                }
                                if (i8 == 15) {
                                    i4 = 8;
                                } else {
                                    i4 = i8;
                                }
                                if (abs + K0 > b - i12 || tnaVarArr[i4].o) {
                                    tna tnaVar2 = tnaVarArr[i4];
                                    if (!tnaVar2.g) {
                                        if (i8 == 0) {
                                            byte b2 = tnaVarArr[0].q;
                                            if (b2 == 1) {
                                                i5 = 6;
                                            } else if (b2 == 2) {
                                                i5 = 7;
                                            } else {
                                                i5 = 0;
                                            }
                                        } else {
                                            int i13 = 2;
                                            if (i8 == 1) {
                                                i5 = 1;
                                            } else {
                                                if (i8 != 2) {
                                                    i13 = 4;
                                                    if (i8 != 4) {
                                                        if (i8 == 5) {
                                                            i5 = 5;
                                                        } else if (i8 == 15) {
                                                            i5 = 8;
                                                        } else {
                                                            i5 = 3;
                                                        }
                                                    }
                                                }
                                                i5 = i13;
                                            }
                                        }
                                        boolean[] zArr = tnaVar2.i;
                                        if (!zArr[0]) {
                                            tnaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, tnaVarArr[i4].j[0], 0, i5, this.G, 1, eVar.getClassGuid(), tnaVarArr[i4].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            tnaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, tnaVarArr[i4].j[1], 0, i5, this.G, 1, eVar.getClassGuid(), tnaVarArr[i4].p, null, null);
                                        }
                                    }
                                }
                                int i14 = tnaVarArr[i4].m;
                                if (i4 == 0) {
                                    i14 = this.K.L(0);
                                }
                                if (K0 - i14 < i12 + 1) {
                                    tna tnaVar3 = tnaVarArr[i4];
                                    if (!tnaVar3.g && !tnaVar3.l && !tnaVar3.o) {
                                        H0(zmaVar.F);
                                    }
                                }
                                zma zmaVar2 = this.n0[0];
                                if (zmaVar2.h == tb9Var) {
                                    int i15 = zmaVar2.F;
                                    if ((i15 == 0 || i15 == 5) && K0 != -1 && (L = tb9Var.L(K0)) != null) {
                                        int i16 = L.f;
                                        if (i16 == 0 || i16 == 12) {
                                            View view = L.a;
                                            boolean z3 = view instanceof joa;
                                            rl1 rl1Var = this.N0;
                                            if (z3) {
                                                joa joaVar = (joa) view;
                                                if (joaVar.e <= 0) {
                                                    a87Var = null;
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    a87Var = joaVar.b[0];
                                                }
                                                if (a87Var != null) {
                                                    rl1Var.h0(a87Var.k.date, z, true);
                                                }
                                            } else if (view instanceof zx2) {
                                                rl1Var.h0(((zx2) view).getDate(), false, true);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, ix5 ix5Var, xab xabVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(xabVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(xabVar.a, j, storyItem);
            a0 = ve6.a0(null, null, 2131744380, xabVar.b);
        } else {
            dbb storiesController = getStoriesController();
            int i = xabVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ve6.a0(null, null, 2131744140, xabVar.b);
        }
        p31.b0(this.y1).Q(2131623990, 36, gl.T2(a0)).j();
        ix5Var.v();
    }

    public final void z1(boolean z) {
        zma[] zmaVarArr;
        zma[] zmaVarArr2;
        r7 r7Var;
        qc9 qc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        qc9 qc9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z7;
        qc9 qc9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        qc9 qc9Var4;
        bla blaVar = this.b0;
        if (blaVar != null) {
            blaVar.i();
        }
        int i13 = 0;
        while (true) {
            zmaVarArr = this.n0;
            if (i13 >= zmaVarArr.length) {
                break;
            }
            zmaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zmaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = gl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        bc9 adapter = zmaVarArr[z ? 1 : 0].h.getAdapter();
        bc9 bc9Var = this.f0;
        ox5 ox5Var = this.e0;
        if (adapter == bc9Var) {
            ox5Var.h(null);
        }
        boolean z12 = this.Y0;
        kqa kqaVar = this.I;
        tma tmaVar = this.G1;
        a aVar = this.H;
        String str = "";
        nna nnaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            zma zmaVar = zmaVarArr[z ? 1 : 0];
            if (zmaVar.f == null) {
                zmaVar.f = new qc9();
            }
            zma zmaVar2 = zmaVarArr[z ? 1 : 0];
            qc9 qc9Var5 = zmaVar2.f;
            qna qnaVar = this.V;
            xma xmaVar = this.m0;
            bna bnaVar = this.k0;
            bna bnaVar2 = this.l0;
            bna bnaVar3 = this.j0;
            if (z) {
                int i15 = zmaVar2.F;
                if (i15 != 0) {
                    qc9Var4 = qc9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || tmaVar.X())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = zmaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (bnaVar3 != null) {
                                bnaVar3.G(str2, false);
                                if (adapter != bnaVar3) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (bnaVar2 != null) {
                                bnaVar2.G(str2, false);
                                if (adapter != bnaVar2) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (bnaVar != null) {
                                bnaVar.G(str2, false);
                                if (adapter != bnaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (xmaVar != null) {
                                xmaVar.F(str2, false);
                                if (adapter != xmaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(xmaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (qnaVar != null) {
                                qnaVar.E(this.Z0, str2);
                                if (adapter != qnaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                                }
                            }
                        } else if (i16 == 15 && nnaVar != null && adapter != nnaVar) {
                            d1(adapter);
                            jla jlaVar = zmaVarArr[z ? 1 : 0].h;
                            nnaVar.r = jlaVar;
                            jlaVar.setAdapter(nnaVar);
                        }
                    }
                }
                this.Y0 = false;
                yla ylaVar = this.M0;
                if (ylaVar != null) {
                    ylaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            qc9Var4 = qc9Var5;
            if (zmaVar2.h != null) {
                int i17 = zmaVar2.F;
                if (i17 == 1) {
                    if (adapter != bnaVar3) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar3);
                    }
                    bnaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != bnaVar2) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar2);
                    }
                    bnaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != bnaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar);
                    }
                    bnaVar.f();
                } else if (i17 == 7) {
                    if (adapter != xmaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(xmaVar);
                    }
                    xmaVar.f();
                } else if (i17 == 11) {
                    if (adapter != qnaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                    }
                    qnaVar.f();
                }
            }
            zmaVarArr2 = zmaVarArr;
            r7Var = r7Var2;
            qc9Var3 = qc9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            zma zmaVar3 = zmaVarArr[z ? 1 : 0];
            if (zmaVar3.e == null) {
                zmaVar3.e = new qc9();
            }
            zma zmaVar4 = zmaVarArr[z ? 1 : 0];
            qc9 qc9Var6 = zmaVar4.e;
            zmaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = zmaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || t0(i18)) {
                layoutParams.topMargin = gl.M(I0());
            }
            jla jlaVar2 = zmaVarArr[z ? 1 : 0].h;
            int paddingLeft = jlaVar2.getPaddingLeft();
            zma zmaVar5 = zmaVarArr[z ? 1 : 0];
            zmaVarArr2 = zmaVarArr;
            jla jlaVar3 = zmaVar5.h;
            int T = T(zmaVar5.F);
            jlaVar3.h3 = T;
            int paddingRight = zmaVarArr2[z ? 1 : 0].h.getPaddingRight();
            jla jlaVar4 = zmaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            jlaVar4.i3 = S;
            jlaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i19 = zmaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            bc9 bc9Var2 = this.N;
            sma smaVar = this.S;
            pna pnaVar = this.U;
            View view = this.a0;
            mma mmaVar = this.W;
            r7Var = r7Var2;
            tna[] tnaVarArr = this.w1;
            if (i19 == 0) {
                bc9 bc9Var3 = this.K;
                if (adapter != bc9Var3) {
                    d1(adapter);
                    zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var3);
                }
                int i20 = -gl.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                tna tnaVar = tnaVarArr[0];
                if (tnaVar.h && !tnaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                zmaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                qc9Var = tnaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    tna tnaVar2 = tnaVarArr[1];
                    if (tnaVar2.h && !tnaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != bc9Var2) {
                        d1(adapter);
                        zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var2);
                    }
                } else if (i19 == 2) {
                    tna tnaVar3 = tnaVarArr[2];
                    if (tnaVar3.h && !tnaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bc9 bc9Var4 = this.O;
                    if (adapter != bc9Var4) {
                        d1(adapter);
                        zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        bc9 bc9Var5 = this.M;
                        if (adapter != bc9Var5) {
                            d1(adapter);
                            zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var5);
                        }
                    } else if (i19 == 4) {
                        tna tnaVar4 = tnaVarArr[4];
                        if (tnaVar4.h && !tnaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        bc9 bc9Var6 = this.P;
                        if (adapter != bc9Var6) {
                            d1(adapter);
                            zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            bc9 bc9Var7 = this.R;
                            if (adapter != bc9Var7) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != nnaVar) {
                                d1(adapter);
                                jla jlaVar5 = zmaVarArr2[z ? 1 : 0].h;
                                nnaVar.r = jlaVar5;
                                jlaVar5.setAdapter(nnaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != smaVar) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(smaVar);
                            }
                        } else if (i19 == 7) {
                            bc9 bc9Var8 = this.d0;
                            if (adapter != bc9Var8) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var8);
                            }
                        } else if (j0(i19)) {
                            bc9 v1 = v1(zmaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                zmaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            zma zmaVar6 = zmaVarArr2[z ? 1 : 0];
                            if (zmaVar6.F != 9) {
                                ox5Var.h(zmaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = zmaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                bc9 bc9Var9 = this.T;
                                if (adapter != bc9Var9) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != pnaVar) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(pnaVar);
                                    ox5 ox5Var2 = pnaVar.w;
                                    jla jlaVar6 = zmaVarArr2[z ? 1 : 0].h;
                                    pnaVar.s = jlaVar6;
                                    ox5Var2.h(jlaVar6);
                                }
                                qc9Var = pnaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mmaVar.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(mmaVar);
                                    zmaVarArr2[z ? 1 : 0].addView(mmaVar, uxe.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(gl.M(56.0f) + this.d2, mmaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(view);
                                    zmaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (blaVar != null && blaVar.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(blaVar);
                                    zmaVarArr2[z ? 1 : 0].addView(blaVar);
                                    zmaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        qc9Var = qc9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    qc9Var = qc9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                qc9Var = qc9Var6;
                z2 = true;
            }
            I1(zmaVarArr2[z ? 1 : 0]);
            if (z2) {
                zmaVarArr2[z ? 1 : 0].h.setSections(false);
                qc9Var2 = qc9Var;
            } else {
                jla jlaVar7 = zmaVarArr2[z ? 1 : 0].h;
                jlaVar7.getClass();
                qc9Var2 = qc9Var;
                aub.l(jlaVar7, 20, ctb.i6, jlaVar7.o2);
                jlaVar7.U2 = false;
                jlaVar7.I2 = null;
                jlaVar7.J2 = null;
                jlaVar7.M2 = 0.0f;
                jlaVar7.N2 = null;
                jlaVar7.O2 = null;
                jlaVar7.K2 = null;
                fb9 fb9Var = jlaVar7.H2;
                if (fb9Var != null) {
                    jlaVar7.t0(fb9Var);
                    jlaVar7.H2 = null;
                }
                kk0 kk0Var = jlaVar7.S2;
                if (kk0Var != null) {
                    jlaVar7.t0(kk0Var);
                    jlaVar7.S2 = null;
                }
            }
            H1(zmaVarArr2[z ? 1 : 0]);
            zma zmaVar7 = zmaVarArr2[z ? 1 : 0];
            int i22 = zmaVar7.F;
            jla jlaVar8 = zmaVar7.h;
            if (i22 == 11) {
                jlaVar8.setItemAnimator(zmaVar7.d);
            } else {
                jlaVar8.setItemAnimator(null);
                if (pnaVar != null && zmaVarArr2[z ? 1 : 0].h == pnaVar.s) {
                    ox5 ox5Var3 = pnaVar.w;
                    pnaVar.s = null;
                    ox5Var3.h(null);
                }
            }
            if (mmaVar != null && zmaVarArr2[z ? 1 : 0].F != 12 && mmaVar.getParent() == zmaVarArr2[z ? 1 : 0]) {
                mmaVar.a.onRemoveFromParent();
                zmaVarArr2[z ? 1 : 0].removeView(mmaVar);
            }
            if (view != null && zmaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                zma zmaVar8 = zmaVarArr2[z ? 1 : 0];
                if (parent == zmaVar8) {
                    zmaVar8.removeView(view);
                }
            }
            if (blaVar != null && zmaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = blaVar.getParent();
                zma zmaVar9 = zmaVarArr2[z ? 1 : 0];
                if (parent2 == zmaVar9) {
                    zmaVar9.removeView(blaVar);
                }
            }
            int i23 = zmaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !j0(i23) && (i8 = zmaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || tmaVar.X()) && (i9 = zmaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (kqaVar != null) {
                            z9 = kqaVar.N;
                        } else {
                            z9 = aVar.o0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.A0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (s0()) {
                                    i11 = 8;
                                } else {
                                    i11 = 4;
                                }
                                setSearchItemVisibility(i11);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.r0 = V(f);
                            K1(1.0f - f);
                            i = 4;
                            z8 = false;
                            G1(z8);
                        }
                    }
                    z8 = false;
                    this.A0 = (byte) 0;
                    this.r0 = 1.0f;
                    i = 4;
                    G1(z8);
                } else {
                    z8 = false;
                    if (r7Var != null) {
                        i = 4;
                        if (r7Var.getVisibility() == 4) {
                            if (q()) {
                                this.A0 = (byte) 0;
                                this.r0 = 1.0f;
                                setSearchItemVisibility(0);
                            } else {
                                if (s0()) {
                                    i10 = 8;
                                } else {
                                    i10 = 4;
                                }
                                setSearchItemVisibility(i10);
                                this.r0 = 0.0f;
                            }
                        }
                        G1(z8);
                    }
                    i = 4;
                    G1(z8);
                }
            } else {
                i = 4;
                if (z) {
                    this.A0 = (byte) 2;
                } else {
                    this.A0 = (byte) 0;
                    if (r7Var != null) {
                        if (!s0() && !this.Y0) {
                            i2 = 4;
                        } else {
                            i2 = 8;
                        }
                        setSearchItemVisibility(i2);
                    }
                }
            }
            int i24 = zmaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!smaVar.e && !smaVar.h && smaVar.d.isEmpty()) {
                    smaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (j0(i24)) {
                    boa v12 = v1(zmaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        wab wabVar = v12.s;
                        v12.P();
                        vla vlaVar = zmaVarArr2[z ? 1 : 0].w;
                        if (wabVar != null && (wabVar.k() || (d0() && wabVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        vlaVar.e(z5, z);
                        if (wabVar != null && wabVar.g() > 0 && !q0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = zmaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        tna tnaVar5 = tnaVarArr[i25];
                        if (!tnaVar5.g && !tnaVar5.i[0] && tnaVar5.a.isEmpty()) {
                            tnaVarArr[i25].g = true;
                            bc9Var2.f();
                            if (i25 == 0) {
                                byte b = tnaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar.getClassGuid(), tnaVarArr[i3].p, null, null);
                            }
                            i3 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar2.getClassGuid(), tnaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i26 = zmaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !t0(i26)) {
                zma zmaVar10 = zmaVarArr2[z ? 1 : 0];
                if (zmaVar10.F == 9) {
                    if (r0()) {
                        zmaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        zmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        zmaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        zmaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        zmaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        zmaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    zmaVarArr2[z ? 1 : 0].w.d.setText(ve6.M0(2131747969, null));
                    t96 t96Var = zmaVarArr2[z ? 1 : 0].w.e;
                    if (s0()) {
                        str = ve6.M0(2131747970, null);
                    }
                    t96Var.setText(str);
                    zmaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new cka(this, (byte) 3));
                    i5 = 8;
                } else {
                    zmaVar10.w.b.setVisibility(0);
                    zmaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    zmaVarArr2[z ? 1 : 0].w.d.setText(ve6.M0(2131747890, null));
                    zmaVarArr2[z ? 1 : 0].w.e.setText(ve6.M0(2131745527, null));
                    i5 = 8;
                    zmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                zma zmaVar11 = zmaVarArr2[z ? 1 : 0];
                vla vlaVar2 = zmaVar11.w;
                boolean t0 = t0(zmaVar11.F);
                int s1 = s1(zmaVarArr2[z ? 1 : 0].F);
                ne0 ne0Var = vlaVar2.b;
                o51 o51Var = vlaVar2.f;
                if (!t0 && !r0() && !l0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                ne0Var.setVisibility(i4);
                if (t0) {
                    o51Var.setVisibility(0);
                    o51Var.h(ve6.M0(2131744454, null), false);
                    i5 = 8;
                } else if (r0()) {
                    i5 = 8;
                    o51Var.setVisibility(8);
                } else {
                    i5 = 8;
                    vlaVar2.setStickerType(11);
                    if (!q0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    o51Var.setVisibility(i6);
                    o51Var.h(f(), false);
                }
                rua ruaVar = vlaVar2.d;
                if (t0) {
                    ruaVar.setText(ve6.M0(2131744432, null));
                    vlaVar2.e.setText(ve6.M0(2131744433, null));
                } else {
                    if (!q0()) {
                        if (s0()) {
                            i7 = 2131747899;
                        } else {
                            i7 = 2131747870;
                        }
                    } else {
                        i7 = 2131747927;
                    }
                    ruaVar.setText(ve6.M0(i7, null));
                    t96 t96Var2 = vlaVar2.e;
                    if (s0()) {
                        str = ve6.M0(2131747871, null);
                    }
                    t96Var2.setText(str);
                }
                o51Var.setOnClickListener(new cy8(this, t0, s1, (byte) 1));
            }
            z7 = false;
            zmaVarArr2[z ? 1 : 0].h.setVisibility(0);
            qc9Var3 = qc9Var2;
        }
        int i27 = i14;
        zma zmaVar12 = zmaVarArr2[z ? 1 : 0];
        zmaVar12.b = z4;
        D1(zmaVar12, z7);
        zmaVarArr2[z ? 1 : 0].x.x1(i27);
        zmaVarArr2[z ? 1 : 0].h.c0();
        if (qc9Var3 != null) {
            zmaVarArr2[z ? 1 : 0].h.setRecycledViewPool(qc9Var3);
            zmaVarArr2[z ? 1 : 0].n.setRecycledViewPool(qc9Var3);
        }
        if (this.A0 == 2) {
            if (kqaVar != null) {
                z11 = kqaVar.N;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (kqaVar != null) {
                    kqaVar.x(true);
                } else {
                    aVar.r(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (r7Var != null) {
                    if (s0()) {
                        i12 = i5;
                    } else {
                        i12 = i;
                    }
                    setSearchItemVisibility(i12);
                }
                G1(false);
            }
        }
    }

    public void J0(SparseArray sparseArray) {
    }

    public void K0() {
    }

    public void Q0() {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
        return i;
    }

    @Override
    public final void o(tg3 tg3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(tg3 tg3Var) {
    }

    @Override
    public final void w(tg3 tg3Var) {
    }
}
