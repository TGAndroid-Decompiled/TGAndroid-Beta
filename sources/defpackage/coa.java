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
public abstract class coa extends FrameLayout implements ssb, gr7, pg3, kb9 {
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
    public final rm4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final qd0 G0;
    public final qma G1;
    public final a H;
    public final ArrayList H0;
    public kj5 H1;
    public final hqa I;
    public final ArrayList I0;
    public final vsb I1;
    public final oqa J;
    public final ArrayList J0;
    public final d25 J1;
    public final ima K;
    public final ArrayList K0;
    public final oda K1;
    public final wna L;
    public final yla L0;
    public boolean L1;
    public final qna M;
    public final vla M0;
    public final on M1;
    public final pna N;
    public final rl1 N0;
    public n79 N1;
    public final pna O;
    public AnimatorSet O0;
    public int O1;
    public final pna P;
    public final aka P0;
    public boolean P1;
    public final kna Q;
    public final ArrayList Q0;
    public int Q1;
    public final rma R;
    public float R0;
    public AnimatorSet R1;
    public final pma S;
    public final bl3 S0;
    public final SparseArray S1;
    public final nma T;
    public final FrameLayout T0;
    public long T1;
    public final nna U;
    public final ula U0;
    public boolean U1;
    public final ona V;
    public final int V0;
    public int V1;
    public final jma W;
    public final Paint W0;
    public final fma W1;
    public boolean X0;
    public tab X1;
    public boolean Y0;
    public float Y1;
    public k99 Z0;
    public boolean Z1;
    public boolean a;
    public final xka a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final yka b0;
    public int b1;
    public int b2;
    public boolean c;
    public final cla c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final oma d0;
    public int d1;
    public int d2;
    public int e;
    public final nx5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final lma f0;
    public long f1;
    public int f2;
    public final zna g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final wka h0;
    public TLRPC.UserFull h1;
    public j15 h2;
    public final zna i0;
    public AnimatorSet i1;
    public float i2;
    public final yma j0;
    public boolean j1;
    public final RectF j2;
    public final yma k0;
    public boolean k1;
    public Runnable k2;
    public final yma l0;
    public boolean l1;
    public int l2;
    public final uma m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final wma[] n0;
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
    public final ila u1;
    public final r69 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final rna[] w1;
    public int x;
    public final r7 x0;
    public final una x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public coa(Context context, long j, una unaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, qma qmaVar, int i4, vsb vsbVar, wl0 wl0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        wl0 wl0Var2;
        int i5;
        boolean z;
        ?? r14;
        coa coaVar;
        boolean z2;
        wma wmaVar;
        ela elaVar;
        ab9 ab9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        coa coaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        vsb vsbVar2 = vsbVar;
        coaVar2.y = new Rect();
        coaVar2.n0 = new wma[2];
        coaVar2.H0 = new ArrayList(10);
        coaVar2.I0 = new ArrayList(10);
        coaVar2.J0 = new ArrayList(10);
        coaVar2.K0 = new ArrayList(10);
        coaVar2.P0 = new aka(coaVar2, (byte) 14);
        coaVar2.Q0 = new ArrayList();
        coaVar2.W0 = new Paint();
        coaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        coaVar2.n1 = false;
        coaVar2.o1 = false;
        coaVar2.p1 = new int[]{3, 3};
        coaVar2.u1 = new ila(coaVar2);
        coaVar2.v1 = -5.0f;
        coaVar2.w1 = new rna[9];
        coaVar2.M1 = new on((int[]) null);
        coaVar2.S1 = new SparseArray();
        coaVar2.V1 = -1;
        coaVar2.W1 = new fma(coaVar2);
        coaVar2.Y1 = 0.0f;
        coaVar2.g2 = Integer.MAX_VALUE;
        coaVar2.j2 = new RectF();
        coaVar2.l2 = -1;
        coaVar2.m2 = new HashMap();
        coaVar2.n2 = new HashMap();
        coaVar2.q2 = true;
        d25 d25Var = new d25();
        coaVar2.J1 = d25Var;
        d25Var.a(coaVar2.c0(zsb.d6));
        wl0 wl0Var3 = wl0Var == null ? new wl0(d25Var, d25Var, d25Var) : wl0Var;
        coaVar2.F = i4;
        coaVar2.I1 = vsbVar2;
        rm4 rm4Var = new rm4(context, null);
        coaVar2.E = rm4Var;
        rm4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        coaVar2.x1 = unaVar;
        coaVar2.G1 = qmaVar;
        int[] iArr = unaVar.c;
        long j2 = unaVar.s;
        coaVar2.G = j2;
        int i11 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i11 == 0 ? i : 0, iArr[7], iArr[8]};
        coaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                coaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                coaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || coaVar2.s0()))) {
                coaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                coaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i12 = iArr2[1];
                    i6 = -1;
                    if (i12 == -1 || i12 > 0) {
                        coaVar2.b1 = 1;
                    }
                } else {
                    i6 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                    coaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                    coaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                    coaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                    coaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || coaVar2.s0())) {
                    coaVar2.b1 = coaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i13 = -1;
                    if (i2 != -1 && i11 == 0) {
                        coaVar2.b1 = i2;
                    } else {
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = coaVar2.a1;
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
                        coaVar2.b1 = i14;
                    }
                } else {
                    coaVar2.b1 = 14;
                }
            }
        } else {
            coaVar2.b1 = i2;
        }
        coaVar2.T0(i2);
        coaVar2.g1 = chatFull2;
        coaVar2.h1 = userFull;
        if (chatFull2 != null) {
            coaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        coaVar2.m1 = j3;
        int i16 = 0;
        while (true) {
            rna[] rnaVarArr = coaVar2.w1;
            if (i16 >= rnaVarArr.length) {
                break;
            }
            rnaVarArr[i16] = new rna();
            coaVar2.w1[i16].j[0] = bh3.B(coaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            coaVar2.w1[i16].j[1] = Integer.MAX_VALUE;
            coaVar2.J(i16);
            if (coaVar2.f1 != 0 && coaVar2.g1 != null && coaVar2.w1[i16].b[1].size() == 0) {
                rna rnaVar = coaVar2.w1[i16];
                rnaVar.j[1] = coaVar2.g1.migrated_from_max_id;
                rnaVar.i[1] = false;
            }
            i16++;
        }
        coaVar2.y1 = eVar;
        coaVar2.H = eVar.getActionBar();
        coaVar2.I = eVar.getSimpleActionBar();
        coaVar2.p1[0] = coaVar2.Z0() <= 0 ? sja.p1 : coaVar2.Z0();
        coaVar2.p1[1] = coaVar2.Z0() <= 0 ? sja.q1 : coaVar2.Z0();
        kr7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        oda odaVar = new oda(notificationCenter, coaVar2);
        odaVar.b(kr7.V);
        odaVar.b(kr7.v);
        odaVar.b(1);
        odaVar.b(kr7.J);
        odaVar.b(kr7.f2);
        odaVar.b(kr7.g2);
        odaVar.b(kr7.h2);
        odaVar.b(kr7.A5);
        odaVar.b(kr7.y5);
        odaVar.b(kr7.g3);
        odaVar.b(kr7.h3);
        odaVar.b(kr7.r);
        odaVar.b(kr7.H3);
        odaVar.b(kr7.Y3);
        odaVar.b(kr7.f1);
        coaVar2.K1 = odaVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i2 == 4) {
                tla tlaVar = new tla(coaVar2, context);
                tlaVar.U.c();
                coaVar2.J0.add(tlaVar);
            }
        }
        coaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        coaVar2.Y0 = false;
        coaVar2.Z0 = null;
        vla vlaVar = coaVar2.M0;
        if (vlaVar != null) {
            vlaVar.g(false);
        }
        coaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(2131232554);
        coaVar2.B0 = drawable;
        xtb.x(coaVar2, drawable, zsb.b7, vsbVar2, PorterDuff.Mode.MULTIPLY);
        yla ylaVar = coaVar2.L0;
        int currentTabId = ylaVar != null ? ylaVar.getCurrentTabId() : i2;
        yla ylaVar2 = new yla(coaVar2, context, coaVar2.I1);
        int i18 = coaVar2.b1;
        if (i18 != -1) {
            ylaVar2.setInitialTabId(i18);
            coaVar2.b1 = -1;
        }
        ylaVar2.c0 = (short) 320;
        int i19 = zsb.wi;
        int i20 = zsb.vi;
        ylaVar2.M = i19;
        ylaVar2.N = i20;
        ylaVar2.updateColors();
        ylaVar2.setUseMinimalWidth(true);
        ylaVar2.setDelegate(new ama(coaVar2));
        coaVar2.L0 = ylaVar2;
        for (int i21 = 1; i21 >= 0; i21--) {
            coaVar2.c1[i21].clear();
        }
        coaVar2.d1 = 0;
        coaVar2.Q0.clear();
        nna nnaVar = coaVar2.U;
        if (nnaVar != null) {
            nnaVar.x.clear();
        }
        if (coaVar2 instanceof qh5) {
            f = 10.0f;
        } else {
            hqa hqaVar = coaVar2.I;
            if (hqaVar != null) {
                nqa F = hqaVar.F();
                a = F.a(0, 2131232505);
                if (coaVar2.k0() || coaVar2.q0()) {
                    f = 10.0f;
                } else {
                    oqa a2 = F.a(0, 2131231250);
                    coaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(ue6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 x = coaVar2.H.x();
                x.addOnLayoutChangeListener(new zla(coaVar2));
                if (coaVar2.m1 == coaVar2.y1.getUserConfig().e() && (coaVar2.y1 instanceof jp6) && coaVar2.q()) {
                    coaVar2.p0 = x.a(11, 2131232505);
                }
                a = x.a(0, 0);
            }
            r7 K = a.M().K(new gma(coaVar2));
            coaVar2.q0 = K;
            vla vlaVar2 = coaVar2.M0;
            K.setSearchFieldHint(ue6.M0((vlaVar2 != null && vlaVar2.a() && coaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(ue6.M0(2131745556, "Search"));
            if (coaVar2.I != null) {
                ((oqa) K).Y(false, false);
            } else {
                K.setTranslationY(gl.M(f));
                coaVar2.setSearchItemVisibility(coaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        coaVar2.u0 = imageView;
        imageView.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(gl.M(f));
        imageView.setVisibility(4);
        if (coaVar2.I != null || coaVar2.k0() || coaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            coaVar2.H.addView(imageView, rxe.e(48, 56, 85));
            ?? imageView2 = new ImageView(context);
            coaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            xtb.s(imageView2, zsb.y8, vsbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            coaVar2.H.addView((View) imageView2, rxe.e(48, 56, 85));
        }
        imageView.setOnClickListener(new zja(coaVar2, (byte) 4));
        oqa oqaVar = coaVar2.J;
        if (oqaVar != null) {
            oqaVar.setOnClickListener(new zja(coaVar2, (byte) 0));
        }
        r7 r7Var = coaVar2.q0;
        if (r7Var != null && coaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i22 = zsb.G6;
            xtb.X(searchField, i22, vsbVar2);
            xtb.D(searchField, zsb.Jj, vsbVar2);
            xtb.v(searchField, i22, vsbVar2);
        }
        coaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        coaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context);
        coaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        qd0 qd0Var = new qd0(true);
        coaVar2.G0 = qd0Var;
        imageView3.setImageDrawable(qd0Var);
        int i23 = zsb.y8;
        qd0Var.a(coaVar2.c0(i23));
        int i24 = zsb.z8;
        xtb.R(imageView3, zsb.e0(coaVar2.c0(i24), 1), null, xtb.M(i24), vsbVar2);
        imageView3.setContentDescription(ue6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        coaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new zja(coaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        coaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(gl.o());
        numberTextView.setTextColor(coaVar2.c0(i23));
        linearLayout.addView(numberTextView, rxe.m(1.0f, 0, -1, 18, 0, 0));
        coaVar2.Q0.add(numberTextView);
        if (!bh3.B(coaVar2.m1)) {
            if (!coaVar2.s0()) {
                coaVar2.x0 = coaVar2.F(context, 102, 2131232232, ue6.L0(2131754873));
                coaVar2.w0 = coaVar2.F(context, 100, 2131232173, ue6.L0(2131750539));
            }
            r7 F2 = coaVar2.F(context, 103, 2131232301, ue6.L0(2131746964));
            coaVar2.y0 = F2;
            F2.setVisibility(8);
            r7 F3 = coaVar2.F(context, 104, 2131232421, ue6.L0(2131743491));
            coaVar2.z0 = F3;
            F3.setVisibility(8);
            coaVar2.E1();
        }
        coaVar2.o0 = coaVar2.F(context, 101, 2131232116, ue6.M0(2131751555, "Delete"));
        coaVar2.K = new ima(coaVar2, context);
        coaVar2.L = new wna(coaVar2, context);
        coaVar2.N = new pna(coaVar2, context, 1);
        coaVar2.O = new pna(coaVar2, context, 2);
        coaVar2.P = new pna(coaVar2, context, 4);
        coaVar2.Q = new kna(coaVar2, context, coaVar2.y1.getCurrentAccount(), coaVar2.y1.getResourceProvider());
        coaVar2.R = new rma(coaVar2, context);
        coaVar2.j0 = new yma(coaVar2, context, 1);
        coaVar2.k0 = new yma(coaVar2, context, 4);
        coaVar2.l0 = new yma(coaVar2, context, 3);
        coaVar2.m0 = new uma(coaVar2, context);
        coaVar2.S = new pma(coaVar2, context);
        coaVar2.T = new nma(coaVar2, context);
        coaVar2.U = new nna(coaVar2, context);
        coaVar2.V = new ona(coaVar2, context);
        if (!coaVar2.s0() && !coaVar2.h0() && coaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", coaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            jma jmaVar = new jma(coaVar2, context, coaVar2.y1.getParentLayout(), bundle);
            coaVar2.W = jmaVar;
            long j4 = coaVar2.m1;
            vv1 vv1Var = jmaVar.a;
            vv1Var.s4 = j4;
            vv1Var.pb = true;
            jmaVar.setClipToOutline(true);
            jmaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        oma omaVar = new oma(coaVar2, context);
        coaVar2.d0 = omaVar;
        if (coaVar2.G == 0) {
            omaVar.e = arrayList;
            omaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        coaVar2.f0 = new lma(coaVar2, context);
        coaVar2.e0 = new nx5(new mma(coaVar2));
        coaVar2.g0 = new zna(coaVar2, context, false);
        coaVar2.h0 = new wka(coaVar2, context);
        coaVar2.i0 = new zna(coaVar2, context, true);
        coaVar2.M = new qna(coaVar2, context);
        boolean l0 = coaVar2.l0();
        e eVar2 = coaVar2.y1;
        if (l0) {
            coaVar2.a0 = new xka(coaVar2, context, eVar2, coaVar2.m1);
            wl0Var2 = wl0Var3;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                coaVar2.t0 = textView;
                textView.setText(ue6.L0(2131745666).toUpperCase());
                textView.setTypeface(gl.o());
                int i25 = zsb.Fi;
                xtb.X(textView, i25, vsbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                xtb.R(textView, zsb.e0(zsb.p1(0.15f, coaVar2.c0(i25)), 3), null, xtb.K(0.15f, i25), vsbVar2);
                textView.setPadding(gl.M(19.0f), 0, gl.M(19.0f), 0);
                ViewGroup viewGroup = coaVar2.I;
                (viewGroup == null ? coaVar2.H : viewGroup).addView(textView, rxe.e(-2, 56, 85));
                textView.setOnClickListener(new zja(coaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = coaVar2.y1;
                wl0Var2 = wl0Var3;
                i5 = 1;
                yka ykaVar = new yka(coaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) coaVar2.y1).a(), vsbVar2, wl0Var2);
                vsbVar2 = vsbVar2;
                coaVar2.b0 = ykaVar;
                coaVar2.F1();
                coaVar2.c0 = new cla(coaVar2, context, coaVar2.getStoriesController().A(coaVar2.m1, true), new bla(coaVar2, context, eVar, vsbVar2));
            } else {
                wl0Var2 = wl0Var3;
                i5 = 1;
            }
            z = false;
        }
        coaVar2.setWillNotDraw(z);
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (true) {
            wma[] wmaVarArr = coaVar2.n0;
            if (i28 >= wmaVarArr.length) {
                break;
            }
            if (i28 == 0 && (wmaVar = wmaVarArr[i28]) != null && (elaVar = wmaVar.x) != null) {
                i27 = elaVar.K0();
                if (i27 == coaVar2.n0[i28].x.A() - i5 || (ab9Var = (ab9) coaVar2.n0[i28].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = ab9Var.a.getTop();
                }
            }
            dla dlaVar = new dla(coaVar2, context);
            coaVar2.addView(dlaVar, rxe.d(-1, -1.0f, 51, 0.0f, coaVar2.I0(), 0.0f, 0.0f));
            if (i28 == i5) {
                dlaVar.setTranslationX(gl.q.x);
            }
            coaVar2.n0[i28] = dlaVar;
            dlaVar.O = vsbVar2;
            ela elaVar2 = new ela(coaVar2, dlaVar);
            dlaVar.x = elaVar2;
            elaVar2.O = new fla(coaVar2, dlaVar);
            coaVar2.n0[i28].d = new fd3();
            coaVar2.n0[i28].d.n(280L);
            coaVar2.n0[i28].d.o(q53.h);
            wma wmaVar2 = coaVar2.n0[i28];
            wmaVar2.d.m = false;
            gla glaVar = new gla(coaVar2, context, vsbVar2, dlaVar, elaVar2);
            int i29 = i27;
            wmaVar2.h = glaVar;
            coaVar2.n0[i28].h.setFastScrollEnabled(1);
            coaVar2.n0[i28].h.setScrollingTouchSlop(1);
            coaVar2.n0[i28].h.setPinnedSectionOffsetY(-gl.M(f2));
            coaVar2.n0[i28].h.setPadding(0, gl.M(54.0f), 0, 0);
            coaVar2.n0[i28].h.setItemAnimator(null);
            coaVar2.n0[i28].h.setClipToPadding(false);
            coaVar2.n0[i28].h.setSectionsType(2);
            coaVar2.n0[i28].h.setLayoutManager(elaVar2);
            wma wmaVar3 = coaVar2.n0[i28];
            int i30 = i26;
            wmaVar3.addView(wmaVar3.h, rxe.c(-1.0f, -1));
            coaVar2.n0[i28].n = new qb9(context);
            wma wmaVar4 = coaVar2.n0[i28];
            vma vmaVar = wmaVar4.n;
            hla hlaVar = new hla(coaVar2);
            wmaVar4.r = hlaVar;
            vmaVar.setLayoutManager(hlaVar);
            wma wmaVar5 = coaVar2.n0[i28];
            wmaVar5.addView(wmaVar5.n, rxe.c(-1.0f, -1));
            coaVar2.n0[i28].n.setVisibility(8);
            coaVar2.n0[i28].n.i(new jla(dlaVar));
            coaVar2.n0[i28].h.i(new kla(coaVar2, dlaVar));
            coaVar2.n0[i28].h.setOnItemClickListener(new cp1(coaVar2, dlaVar, context, j3, vsbVar, (byte) 1));
            coaVar2.n0[i28].h.setOnScrollListener(new nla(coaVar2, dlaVar, elaVar2));
            coaVar2.n0[i28].h.setOnItemLongClickListener(new ola(coaVar2, dlaVar));
            if (i28 == 0 && i29 != -1) {
                elaVar2.g1(i29, i30);
            }
            wma wmaVar6 = coaVar2.n0[i28];
            wmaVar6.y = new pla(context, wmaVar6.h);
            coaVar2.n0[i28].y.setVisibility(8);
            wma wmaVar7 = coaVar2.n0[i28];
            gla glaVar2 = wmaVar7.h;
            pla plaVar = wmaVar7.y;
            FrameLayout.LayoutParams c = rxe.c(-1.0f, -1);
            f56 f56Var = glaVar2.c1;
            if (f56Var == null) {
                f56Var = new f56((byte) 17, glaVar2.getContext(), glaVar2);
                glaVar2.c1 = f56Var;
            }
            f56Var.addView(plaVar, c);
            coaVar2.n0[i28].s = new qla(coaVar2, context, dlaVar);
            qla qlaVar = coaVar2.n0[i28].s;
            qlaVar.x = false;
            qlaVar.setClipToOutline(true);
            coaVar2.n0[i28].s.setOutlineProvider(new ViewOutlineProvider());
            if (i28 != 0) {
                coaVar2.n0[i28].setVisibility(8);
            }
            wma wmaVar8 = coaVar2.n0[i28];
            wmaVar8.w = new sla(coaVar2, context, wmaVar8.s);
            coaVar2.n0[i28].w.d(8, false);
            coaVar2.n0[i28].w.setAnimateLayoutChange(true);
            wma wmaVar9 = coaVar2.n0[i28];
            wmaVar9.addView(wmaVar9.w, rxe.c(-1.0f, -1));
            coaVar2.n0[i28].w.setOnTouchListener(new q02((byte) 25));
            coaVar2.n0[i28].w.e(true, false);
            coaVar2.n0[i28].w.d.setText(ue6.M0(2131747890, "NoResult"));
            coaVar2.n0[i28].w.f.setVisibility(8);
            coaVar2.n0[i28].w.e.setText(ue6.L0(2131745527));
            coaVar2.n0[i28].w.f.setVisibility(8);
            wma wmaVar10 = coaVar2.n0[i28];
            wmaVar10.w.addView(wmaVar10.s, rxe.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            wma wmaVar11 = coaVar2.n0[i28];
            wmaVar11.h.setEmptyView(wmaVar11.w);
            coaVar2.n0[i28].h.v1(0, true);
            wma[] wmaVarArr2 = coaVar2.n0;
            wma wmaVar12 = wmaVarArr2[i28];
            wmaVar12.E = new kz6(wmaVar12.h, wmaVarArr2[i28].x);
            i28++;
            vsbVar2 = vsbVar;
            i27 = i29;
            i26 = i30;
            i5 = 1;
            j3 = j;
        }
        View view = coaVar2.c0;
        if (view != null) {
            coaVar2.addView(view, rxe.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        rl1 rl1Var = new rl1(context);
        coaVar2.N0 = rl1Var;
        rl1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        rl1Var.setAlpha(0.0f);
        int i31 = zsb.nd;
        int i32 = zsb.be;
        rl1Var.U0 = i31;
        rl1Var.V0 = i32;
        rl1Var.setTranslationY(-gl.M(48.0f));
        coaVar2.addView(rl1Var, rxe.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (wma wmaVar13 : coaVar2.n0) {
            xa9 fastScroll = wmaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(wl0Var2, coaVar2.I != null ? ezd.l(vsbVar) : ezd.n(vsbVar));
            }
        }
        if (coaVar2.H()) {
            r14 = 0;
            coaVar = coaVar2;
        } else {
            zl0 l = coaVar2.I != null ? ezd.l(vsbVar) : ezd.n(vsbVar);
            bl3 bl3Var = new bl3(context);
            coaVar2.S0 = bl3Var;
            int M = gl.M(11.0f);
            int i33 = w2;
            bl3Var.setPadding(M, i33, gl.M(11.0f), i33);
            ul0 b = wl0Var2.b(bl3Var, l);
            b.s(gl.M(24.0f));
            b.r(gl.M(7.0f));
            bl3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            coaVar2.T0 = frameLayout;
            bl3Var.addView(frameLayout);
            bl3Var.j(frameLayout, true, false);
            bl3Var.setOnAnimatedHeightChangedListener(new aka(coaVar2, (byte) 0));
            ula ulaVar = new ula(coaVar2, context, eVar, this, vsbVar);
            coaVar2.U0 = ulaVar;
            frameLayout.addView(ulaVar);
            bl3Var.setCallFragmentContextView(ulaVar);
            coaVar2.addView(bl3Var, rxe.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            ulaVar.setDelegate(new bka(coaVar2));
            ul0 b2 = wl0Var2.b(coaVar2.L0, l);
            vo8.r(b2, gl.M(18.0f), 6.666f);
            coaVar2.L0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
            coaVar2.L0.setClipToPadding(false);
            coaVar2.L0.setBackground(null);
            coaVar2.L0.setBlurredBackground(b2);
            coaVar2.L0.setOpen(false);
            coaVar2.addView(coaVar2.L0, rxe.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = coaVar2.getContext();
            e eVar4 = coaVar2.y1;
            vla vlaVar3 = new vla(coaVar2, context2, eVar4, eVar4.getCurrentAccount(), coaVar2.h0() ? 0L : coaVar2.m1, vsbVar);
            coa coaVar3 = coaVar2;
            coaVar3.M0 = vlaVar3;
            vlaVar3.d(wl0Var2, l);
            vlaVar3.setShown(0.0f);
            coaVar3.addView(vlaVar3, rxe.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (coaVar3.I == null) {
                ul0 b3 = wl0Var2.b(coaVar3.E0, l);
                vo8.r(b3, gl.M(18.0f), 6.666f);
                coaVar3.E0.setBackground(b3);
                z2 = false;
                coaVar3.E0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                coaVar3.addView(coaVar3.E0, rxe.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            coaVar3.n();
            coaVar = coaVar3;
            r14 = z2;
        }
        coaVar.N1(r14);
        coaVar.z1(r14);
        coaVar.B(r14, r14);
        if (coaVar.a1[r14] >= 0) {
            coaVar.G0(r14);
        }
        cla claVar = coaVar.c0;
        if (claVar == null || i3 <= 0) {
            return;
        }
        claVar.setInitialTabId(i3);
    }

    public static bi G(int i, long j, vsb vsbVar, Context context) {
        bi biVar = new bi(context, vsbVar);
        ImageView imageView = (ImageView) biVar.d;
        TextView textView = (TextView) biVar.c;
        if (i == 0) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747919, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747921, null));
            return biVar;
        } else if (i == 1) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747880, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747881, null));
            return biVar;
        } else if (i == 2) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747875, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747876, null));
            return biVar;
        } else if (i == 3) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747877, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747878, null));
            return biVar;
        } else if (i == 4) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747882, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747883, null));
            return biVar;
        } else if (i == 5) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747879, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747931, null));
            return biVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ue6.M0(2131747929, null));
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
        if (view instanceof foa) {
            return ((foa) view).getMessageId();
        }
        if (view instanceof uja) {
            return ((uja) view).getMessage().e1();
        }
        if (view instanceof qja) {
            return ((qja) view).getMessage().e1();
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

    public static abb b(coa coaVar) {
        return coaVar.getStoriesController();
    }

    public long getPlaylistTopicId() {
        if (ae2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    public abb getStoriesController() {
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

    public static void m1(wma wmaVar, rna[] rnaVarArr, boolean z) {
        yba ybaVar;
        if (z) {
            if (sja.r1 > 0 && wmaVar.G == null && !wmaVar.I && wmaVar.h.getFastScroll() != null && wmaVar.h.getFastScroll().b0 && wmaVar.h.getFastScroll().getVisibility() == 0 && rnaVarArr[0].e() >= 50) {
                int i = sja.r1;
                int i2 = i - 1;
                if (i != i2) {
                    sja.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", sja.r1).apply();
                }
                wmaVar.I = true;
                Context context = wmaVar.getContext();
                xv8 xv8Var = new xv8(context, (byte) 7);
                TextView textView = new TextView(context);
                nf4.v(14.0f, 2131745128, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = zsb.gg;
                xtb.X(textView, i3, null);
                int M = gl.M(6.0f);
                int i4 = zsb.hg;
                ShapeDrawable b0 = zsb.b0(M, zsb.w0(null, i4, false));
                ttb M2 = xtb.M(i4);
                xv8Var.setBackground(b0);
                xtb.j(xv8Var, b0, M2, null, null);
                xv8Var.addView(textView, rxe.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(yn2.o(zsb.w0(null, i3, false), 76));
                paint2.setColor(zsb.w0(null, i3, false));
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
                xv8Var.addView((View) view, rxe.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                wmaVar.G = xv8Var;
                wmaVar.addView(xv8Var, rxe.c(-2.0f, -2));
                wmaVar.G.setAlpha(0.0f);
                wmaVar.G.setScaleX(0.8f);
                wmaVar.G.setScaleY(0.8f);
                wmaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                wmaVar.invalidate();
                yba ybaVar2 = new yba(wmaVar, xv8Var, (byte) 7);
                wmaVar.H = ybaVar2;
                gl.e3(ybaVar2, 4000L);
            }
        } else if (wmaVar.G != null && (ybaVar = wmaVar.H) != null) {
            gl.r(ybaVar);
            wmaVar.H.run();
            wmaVar.H = null;
            wmaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        hqa hqaVar = this.I;
        if (hqaVar != null) {
            hqaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(vma vmaVar) {
        if (this.c2 && vmaVar != null) {
            vmaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vmaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.e2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.f2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.f2;
                    vmaVar.setLayoutParams(marginLayoutParams);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.A(android.view.MotionEvent):boolean");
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
                ((oqa) r7Var).Y(z4, z);
            }
            oqa oqaVar = this.J;
            if (oqaVar != null) {
                if (z3 && q() && !k0() && f0(closestTab)) {
                    z5 = true;
                }
                oqaVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        n79 n79Var = new n79(this, i, storyItem, (byte) 7);
        abb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        p31.b0(this.y1).K(2131623980, gl.T2(ue6.G(1, "StoryRemovedFromAlbumTitle", str)), ue6.M0(2131743532, null), n79Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(zsb.y8);
                int c02 = c0(zsb.z8);
                if (c0 != this.r2 || c02 != this.s2) {
                    this.r2 = c0;
                    this.s2 = c02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(c0);
                            if (r7Var.getBackground() != null) {
                                zsb.F1(r7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
        wma[] wmaVarArr = this.n0;
        wma wmaVar = wmaVarArr[0];
        if (wmaVar != null && wmaVarArr[1] != null) {
            float f2 = 0.0f;
            cla claVar = this.c0;
            if (claVar != null) {
                if (j0(wmaVar.F) && wmaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (wmaVarArr[1].getVisibility() == 0) {
                    if (j0(wmaVarArr[1].F) && wmaVarArr[1].F != 9) {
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
                        measuredWidth = wmaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    claVar.setTranslationX(measuredWidth);
                } else {
                    claVar.setTranslationX(wmaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(claVar.getTranslationX()) / claVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < wmaVarArr.length; i++) {
                    if (wmaVarArr[i].getVisibility() == 0) {
                        gla glaVar = wmaVarArr[i].h;
                        if (glaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = glaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - glaVar.getPaddingTop();
                        } else if (glaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -gl.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (wmaVarArr[i].getTranslationX() / wmaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / gl.O(48.0f)));
                float S1 = gl.S1(0.9f, 1.0f, l);
                claVar.setAlpha(l);
                claVar.setScaleX(S1);
                claVar.setScaleY(S1);
                claVar.setTranslationY(this.O1 + f3);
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
        p31.b0(this.y1).G(2131623980, 5000, ue6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new aka(this, (byte) 12));
            return;
        }
        ima imaVar = this.K;
        if (imaVar != null) {
            imaVar.f();
        }
        pna pnaVar = this.N;
        if (pnaVar != null) {
            pnaVar.f();
        }
        pna pnaVar2 = this.O;
        if (pnaVar2 != null) {
            pnaVar2.f();
        }
        qna qnaVar = this.M;
        if (qnaVar != null) {
            qnaVar.X(false);
        }
        pna pnaVar3 = this.P;
        if (pnaVar3 != null) {
            pnaVar3.f();
        }
        kna knaVar = this.Q;
        if (knaVar != null) {
            knaVar.f();
        }
        rma rmaVar = this.R;
        if (rmaVar != null) {
            rmaVar.f();
        }
        lma lmaVar = this.f0;
        if (lmaVar != null) {
            lmaVar.f();
        }
        for (boa boaVar : this.m2.values()) {
            boaVar.c.f();
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.D():boolean");
    }

    public final void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(wma wmaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (wmaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        xa9 fastScroll = wmaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = wmaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            wmaVar.c.cancel();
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
                wmaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new eh4(fastScroll));
            wmaVar.c = ofFloat2;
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
        xka xkaVar = this.a0;
        if (xkaVar != null) {
            xkaVar.h();
            xkaVar.j();
        }
        l1(false);
        J1(z);
        nna nnaVar = this.U;
        if (nnaVar != null) {
            nnaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        pab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((uab) A.h.remove(c)).a;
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
                int i = zsb.z8;
                rf0 f0 = zsb.f0(c0(i), 5, -1);
                ttb M = xtb.M(i);
                r7Var.setBackground(f0);
                xtb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        hqa hqaVar = this.I;
        if (hqaVar != null) {
            r7Var = hqaVar.A().a(i, i2);
        } else {
            int i3 = zsb.z8;
            int c0 = c0(i3);
            int i4 = zsb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            r69 iconView = r7Var2.getIconView();
            vsb vsbVar = this.I1;
            if (iconView != null) {
                xtb.s(r7Var2.getIconView(), i4, vsbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                ttb M = xtb.M(i3);
                r7Var2.setBackground(background);
                xtb.j(r7Var2, background, null, M, vsbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new hb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        pab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((uab) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        int i;
        yka ykaVar = this.b0;
        if (ykaVar != null) {
            int M = gl.M(48.0f) + this.d2;
            bl3 bl3Var = this.S0;
            if (bl3Var != null) {
                i = (int) bl3Var.c(gl.M(7.0f));
            } else {
                i = 0;
            }
            ykaVar.setPaddingTop(M + i);
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !q0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = t2[i2];
                rna[] rnaVarArr = this.w1;
                if (!rnaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!bh3.B(j2)) {
                        rnaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = rnaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new qq6(this, rnaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        yka ykaVar;
        cla claVar;
        boolean z2 = true;
        B(true, true);
        r69 r69Var = this.v0;
        if (r69Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((ykaVar = this.b0) == null || !ykaVar.g()) && ((claVar = this.c0) == null || !claVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        r69Var.setAlpha(f);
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
        return this instanceof qh5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        rna[] rnaVarArr = this.w1;
        if (i == 0) {
            byte b = rnaVarArr[0].q;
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
        rnaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, rnaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), rnaVarArr[i].p, null, null);
    }

    public final void H1(wma wmaVar) {
        boolean z;
        boolean g1 = wmaVar.h.g1();
        if (g1) {
            wmaVar.h.setSectionsDrawBackground(this.c2);
        }
        if (this.c2 && !g1 && wmaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        wmaVar.setDrawPageBackground(z);
        if (wmaVar.F == 15) {
            Drawable drawable = wmaVar.P;
            if (drawable == null) {
                drawable = wmaVar.getBackground();
            }
            Drawable d = ar8.d(drawable, this.y1.getCurrentAccount(), this.m1, zsb.I.o());
            if (!this.c2) {
                wmaVar.setWallpaper(null);
                wmaVar.setBackground(d);
                wmaVar.setOutlineProvider(new xi((byte) 17));
                wmaVar.setClipToOutline(true);
                return;
            }
            wmaVar.setBackground(null);
            wmaVar.setClipToOutline(false);
            wmaVar.setWallpaper(d);
            return;
        }
        wmaVar.setClipToOutline(false);
        wmaVar.setBackground(null);
        wmaVar.setWallpaper(null);
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        wma[] wmaVarArr = this.n0;
        motionEvent.offsetLocation(x - wmaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - wmaVarArr[0].getY()) - wmaVarArr[0].h.getFastScroll().getY());
        return wmaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(wma wmaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = wmaVar.F;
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
        FrameLayout.LayoutParams d = rxe.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(wmaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = wmaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        wmaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        rna[] rnaVarArr = this.x1.n;
        if (rnaVarArr == null) {
            return false;
        }
        rna[] rnaVarArr2 = this.w1;
        if (i == 0) {
            rna rnaVar = rnaVarArr2[i];
            if (!rnaVar.h) {
                int[] iArr = rnaVar.f;
                int[] iArr2 = rnaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = rnaVarArr2[i].f;
            int[] iArr4 = rnaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        rnaVarArr2[i].a.addAll(rnaVarArr[i].a);
        rnaVarArr2[i].c.addAll(rnaVarArr[i].c);
        for (Map.Entry entry : rnaVarArr[i].d.entrySet()) {
            rnaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            rnaVarArr2[i].b[i2] = rnaVarArr[i].b[i2].clone();
            rna rnaVar2 = rnaVarArr2[i];
            int[] iArr5 = rnaVar2.j;
            rna rnaVar3 = rnaVarArr[i];
            iArr5[i2] = rnaVar3.j[i2];
            rnaVar2.i[i2] = rnaVar3.i[i2];
        }
        rnaVarArr2[i].e.addAll(rnaVarArr[i].e);
        return !rnaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            wma[] wmaVarArr = this.n0;
            if (i < wmaVarArr.length) {
                int childCount = wmaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = wmaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof uja) {
                        ((uja) childAt).b(false, z);
                    } else if (childAt instanceof foa) {
                        ((foa) childAt).i(false, z);
                    } else if (childAt instanceof xja) {
                        ((xja) childAt).f(false, z);
                    } else if (childAt instanceof qja) {
                        ((qja) childAt).e(false, z);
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

    public final boolean K(int i, ana anaVar) {
        final ?? r15;
        ana anaVar2;
        ana anaVar3;
        boolean z;
        boolean z2;
        tab tabVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        xka xkaVar;
        xka xkaVar2;
        ?? r11;
        byte b;
        int i2;
        w1b w1bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        ana anaVar4;
        a8 a8Var2;
        a8 a8Var3;
        boa u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        fg7 s1 = fg7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i3 = u1.b;
            anaVar.e0(2131231770, new eka(this, i3, (byte) 0), ue6.M0(2131744447, null), false, true);
            g(anaVar, eVar, this.m1, i3);
            anaVar.e0(2131232800, new eka(this, i3, (byte) 2), ue6.M0(2131744439, null), false, true);
            anaVar.e0(2131232116, new eka(this, i3, (byte) 3), ue6.M0(2131744445, null), true, true);
            anaVar.J();
            h(anaVar);
            return true;
        }
        if (i == 14) {
            yka ykaVar = this.b0;
            if (ykaVar != null) {
                py8 currentPage = ykaVar.getCurrentPage();
                if (currentPage == null) {
                    w1bVar = null;
                } else {
                    w1bVar = currentPage.e;
                }
                if (w1bVar != null) {
                    long j2 = ykaVar.c;
                    int i4 = ykaVar.b;
                    if (j2 == yfc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = ae2.w(5, fg7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!w1bVar.c) {
                        str = 0;
                        a8Var = anaVar.e0(2131231897, new yba(w1bVar, runnableArr, (byte) 8), ue6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (ykaVar.b()) {
                        anaVar.e0(2131231832, new aka(this, (byte) 10), ue6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (ykaVar.e.h()) {
                        if (w1bVar.i().isEmpty() && !currentPage.d) {
                            anaVar4 = anaVar;
                        } else {
                            anaVar.e0(2131232800, new aka(this, (byte) 11), ue6.M0(2131749983, str), false, true);
                            anaVar4 = anaVar;
                        }
                        z3 = true;
                    } else {
                        anaVar4 = anaVar;
                    }
                    if (z3) {
                        anaVar4.J();
                    }
                    a8 M = anaVar4.M(ue6.M0(2131750146, str));
                    a8 M2 = anaVar4.M(ue6.M0(2131750150, str));
                    a8 M3 = anaVar4.M(ue6.M0(2131750145, str));
                    a8 M4 = anaVar4.M(ue6.M0(2131750147, str));
                    if (w) {
                        anaVar4.J();
                        a8 M5 = anaVar4.M(ue6.M0(2131750152, str));
                        a8Var3 = anaVar4.M(ue6.M0(2131750151, str));
                        a8Var2 = M5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    w1b w1bVar2 = w1bVar;
                    x6a x6aVar = new x6a(a8Var, w1bVar2, M, M2, M3, M4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = x6aVar;
                    x6aVar.run();
                    ty8.j(M, w1bVar2, runnableArr[0], 1);
                    ty8.j(M2, w1bVar2, runnableArr[0], 2);
                    ty8.j(M3, w1bVar2, runnableArr[0], 4);
                    ty8.j(M4, w1bVar2, runnableArr[0], 8);
                    if (w) {
                        ty8.j(a8Var4, w1bVar2, runnableArr[0], 256);
                        ty8.j(a8Var5, w1bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (xkaVar = this.a0) != null) {
            int itemsCount = xkaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
                r11 = 0;
                xkaVar2 = xkaVar;
                b = 5;
                anaVar.e0(2131232052, new aka(this, (byte) 3), ue6.M0(2131746436, null), false, true);
            } else {
                xkaVar2 = xkaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !xkaVar2.d()) {
                anaVar.e0(2131232800, new aka(this, (byte) 4), ue6.M0(2131746409, r11), false, true);
            }
            if (itemsCount > 0) {
                if (xkaVar2.d()) {
                    i2 = 2131746407;
                } else {
                    i2 = 2131746408;
                }
                anaVar.e0(2131232365, new aka(this, b), ue6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(xkaVar2.getCurrentLang())) {
                anaVar.e0(2131232116, new aka(this, (byte) 6), ue6.a0(r11, r11, 2131746410, r8c.E0(xkaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            anaVar.e0(2131232121, new aka(this, (byte) 7), ue6.M0(2131745584, null), false, true);
            anaVar.J();
            anaVar.e0(2131232191, new aka(this, (byte) 8), ue6.M0(2131754383, null), false, true);
            anaVar.e0(2131232116, new aka(this, (byte) 9), ue6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                anaVar2 = anaVar;
                anaVar2.e0(2131231772, new aka(this, (byte) 1), ue6.M0(2131744456, null), false, true);
                anaVar2.J();
            } else {
                anaVar2 = anaVar;
                r15 = 1;
            }
            h(anaVar2);
            if (!bh3.B(j)) {
                if (X1 == null || !X1.bot) {
                    anaVar2.e0(2131232085, new eka(this, i, r15), ue6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !s0() && (M0 = fg7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        anaVar3 = anaVar;
                        anaVar3.e0(2131232059, new aka(this, (byte) 2), ue6.M0(2131747529, null), false, true);
                    } else {
                        anaVar3 = anaVar;
                    }
                    rna[] rnaVarArr = this.w1;
                    if (!j0) {
                        rna rnaVar = rnaVarArr[0];
                        if (!rnaVar.w || !rnaVar.v) {
                            boolean[] zArr = rnaVar.i;
                            if (zArr[0] && zArr[r15] && rnaVar.l) {
                                return r15;
                            }
                        }
                    }
                    anaVar3.J();
                    final a8 M6 = anaVar3.M(ue6.M0(2131748399, null));
                    final a8 M7 = anaVar3.M(ue6.M0(2131748398, null));
                    if (j0) {
                        final zna v1 = v1(i);
                        if (v1 != null && (tabVar = v1.s) != null) {
                            M6.setChecked(tabVar.n);
                            M7.setChecked(v1.s.o);
                        }
                        M6.setOnClickListener(new View.OnClickListener(this) {
                            public final coa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final zna znaVar = v1;
                                final a8 a8Var6 = M7;
                                final a8 a8Var7 = M6;
                                coa coaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                tab tabVar2;
                                                tab tabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                zna znaVar2 = znaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (znaVar2 != null && (tabVar2 = znaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            tabVar2.n = z4;
                                                            tabVar2.o = z5;
                                                            tabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (znaVar2 != null && (tabVar3 = znaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            tabVar3.n = z6;
                                                            tabVar3.o = z7;
                                                            tabVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                tab tabVar2;
                                                tab tabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                zna znaVar2 = znaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (znaVar2 != null && (tabVar2 = znaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            tabVar2.n = z4;
                                                            tabVar2.o = z5;
                                                            tabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (znaVar2 != null && (tabVar3 = znaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            tabVar3.n = z6;
                                                            tabVar3.o = z7;
                                                            tabVar3.d(true);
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
                            public final coa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final zna znaVar = v1;
                                final a8 a8Var6 = M6;
                                final a8 a8Var7 = M7;
                                coa coaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                tab tabVar2;
                                                tab tabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                zna znaVar2 = znaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (znaVar2 != null && (tabVar2 = znaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            tabVar2.n = z4;
                                                            tabVar2.o = z5;
                                                            tabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (znaVar2 != null && (tabVar3 = znaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            tabVar3.n = z6;
                                                            tabVar3.o = z7;
                                                            tabVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                tab tabVar2;
                                                tab tabVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                zna znaVar2 = znaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (znaVar2 != null && (tabVar2 = znaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            tabVar2.n = z4;
                                                            tabVar2.o = z5;
                                                            tabVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (znaVar2 != null && (tabVar3 = znaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            tabVar3.n = z6;
                                                            tabVar3.o = z7;
                                                            tabVar3.d(true);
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
                    byte b2 = rnaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    M6.setChecked(z);
                    byte b3 = rnaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    M7.setChecked(z2);
                    M6.setOnClickListener(new View.OnClickListener(this) {
                        public final coa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = M7;
                            final a8 a8Var7 = M6;
                            final coa coaVar = this.b;
                            switch (b4) {
                                case 0:
                                    coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            coa coaVar2 = coaVar;
                                            switch (b5) {
                                                case 0:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    coaVar2.x();
                                                    return;
                                                default:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    coaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            coa coaVar2 = coaVar;
                                            switch (b5) {
                                                case 0:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    coaVar2.x();
                                                    return;
                                                default:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    coaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    M7.setOnClickListener(new View.OnClickListener(this) {
                        public final coa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final a8 a8Var6 = M6;
                            final a8 a8Var7 = M7;
                            final coa coaVar = this.b;
                            switch (b4) {
                                case 0:
                                    coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            coa coaVar2 = coaVar;
                                            switch (b5) {
                                                case 0:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    coaVar2.x();
                                                    return;
                                                default:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    coaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    coaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            coa coaVar2 = coaVar;
                                            switch (b5) {
                                                case 0:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    coaVar2.x();
                                                    return;
                                                default:
                                                    coaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    coaVar2.x();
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
        wma[] wmaVarArr = this.n0;
        wma wmaVar = wmaVarArr[1];
        float f2 = 0.0f;
        if (wmaVar != null && wmaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        wma wmaVar2 = wmaVarArr[0];
        if (wmaVar2 != null && wmaVar2.F == 11) {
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

    public final void L(int i, qb9 qb9Var, boolean z) {
        bna bnaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((a86) qb9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((bna) arrayList.get(i2)).b) {
                        bnaVar = (bna) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    bnaVar = null;
                    break;
                }
            }
            if (bnaVar == null) {
                bnaVar = (bna) m00.g(1, arrayList);
            }
            if (bnaVar != null) {
                v0(i, bnaVar.d, bnaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        tab tabVar;
        tab tabVar2;
        this.K1.a();
        lma lmaVar = this.f0;
        if (lmaVar != null && (tabVar2 = lmaVar.s) != null && tabVar2 != null) {
            tabVar2.z(lmaVar.w);
        }
        wka wkaVar = this.h0;
        if (wkaVar != null && (tabVar = wkaVar.s) != null && tabVar != null) {
            tabVar.z(wkaVar.w);
        }
        for (boa boaVar : this.m2.values()) {
            aoa aoaVar = boaVar.c;
            tab tabVar3 = aoaVar.s;
            if (tabVar3 != null && tabVar3 != null) {
                tabVar3.z(aoaVar.w);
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
        wma wmaVar = this.n0[1];
        if (wmaVar == null || wmaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new x78((byte) 12, this, z)).setDuration(420L).setInterpolator(q53.h).start();
    }

    public final void M() {
        wma[] wmaVarArr;
        wma wmaVar;
        boolean z;
        int i;
        yb9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                wmaVarArr = this.n0;
                if (i2 < wmaVarArr.length) {
                    wmaVar = wmaVarArr[i2];
                    if (wmaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    wmaVar = null;
                    break;
                }
            }
            if (wmaVar != null) {
                boolean j0 = j0(wmaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                rna[] rnaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[j0 ? 1 : 0] = i4;
                    if (!j0) {
                        sja.A(i4);
                    } else if (W(wmaVar.F) >= 5) {
                        sja.E(this.t1);
                    }
                    for (int i5 = 0; i5 < wmaVarArr.length; i5++) {
                        wma wmaVar2 = wmaVarArr[i5];
                        if (wmaVar2 != null && wmaVar2.h != null && (((i = wmaVar2.F) == 0 || j0(i)) && (adapter = wmaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                rnaVarArr[0].g(false);
                            }
                            wmaVarArr[i5].n.setVisibility(8);
                            wmaVarArr[i5].x.x1(iArr[j0 ? 1 : 0]);
                            wmaVarArr[i5].h.c0();
                            wmaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                gl.W3(wmaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < wmaVarArr.length; i6++) {
                            wma wmaVar3 = wmaVarArr[i6];
                            if (wmaVar3.F == this.s1) {
                                View m = wmaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                wma wmaVar4 = wmaVarArr[i6];
                                wmaVar4.x.g1(this.s, (-wmaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    e1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        rnaVarArr[0].g(false);
                    }
                    wmaVar.n.setVisibility(8);
                    wmaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new xla(this, wmaVar, (byte) 0));
                    ofFloat.addListener(new tq1(this, z, j0 ? 1 : 0, wmaVar));
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void M0(int i, View view, z77 z77Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (z77Var != null && !this.r1) {
            cla claVar = this.c0;
            if (claVar == null || !claVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                tab tabVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || p()) {
                        if (z77.B0(z77Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                            sparseArrayArr[c].remove(z77Var.e1());
                            if (!z77Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(z77Var.e1(), z77Var);
                                if (!z77Var.s(null, false)) {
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
                        if (view instanceof uja) {
                            uja ujaVar = (uja) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z2 = true;
                            }
                            ujaVar.b(z2, true);
                        } else if (view instanceof goa) {
                            goa goaVar = (goa) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            goaVar.b(0, z, true);
                        } else if (view instanceof xja) {
                            xja xjaVar = (xja) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z3 = true;
                            }
                            xjaVar.f(z3, true);
                        } else if (view instanceof qja) {
                            qja qjaVar = (qja) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z4 = true;
                            }
                            qjaVar.e(z4, true);
                        } else if (view instanceof zx2) {
                            zx2 zx2Var = (zx2) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z5 = true;
                            }
                            zx2Var.c(z5, true);
                        } else if (view instanceof foa) {
                            foa foaVar = (foa) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z6 = true;
                            }
                            foaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    ila ilaVar = this.u1;
                    rna[] rnaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        rna rnaVar = rnaVarArr[i2];
                        int i7 = i - rnaVar.m;
                        if (i7 >= 0 && i7 < rnaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(rnaVarArr[i2].a, i7, this.m1, this.f1, this.G, ilaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = rnaVarArr[i2].a.indexOf(z77Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(nf4.u(z77Var), 0, 0L, 0L, 0L, ilaVar);
                            } else {
                                PhotoViewer.r0().n1(rnaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, ilaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof uja) {
                                uja ujaVar2 = (uja) view;
                                TLRPC.Document F0 = z77Var.F0();
                                if (ujaVar2.H) {
                                    if (z77Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = rnaVarArr[i2].a.indexOf(z77Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(nf4.u(z77Var), 0, 0L, 0L, 0L, ilaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(rnaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, ilaVar);
                                        return;
                                    }
                                    gl.r2(z77Var, eVar.getParentActivity(), eVar);
                                } else if (!ujaVar2.G) {
                                    z77 message = ujaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    ujaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    ujaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (z77.n1(z77Var.k) != null) {
                                    webPage = z77.n1(z77Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(z77Var) == null) {
                                            eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        rw3.D0(eVar, z77Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((xja) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    Y0(str);
                                }
                            } catch (Exception e) {
                                zd4.g(e, true);
                            }
                        } else if (j0(i2)) {
                            zna v1 = v1(i2);
                            if (v1 != null) {
                                tabVar = v1.s;
                            }
                            if (tabVar != null) {
                                khb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int e1 = z77Var.e1();
                                ibb a = ibb.a(this.n0[0].h);
                                a.e = new cg9(tabVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = gl.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, e1, tabVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof qja) {
                        ((qja) view).a();
                    }
                }
                E1();
            }
        }
    }

    public final void M1() {
        boolean z;
        int i;
        tab tabVar;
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
                    z77 z77Var = (z77) sparseArrayArr[0].valueAt(i3);
                    lma lmaVar = this.f0;
                    if (lmaVar != null && (tabVar = lmaVar.s) != null && !tabVar.m(z77Var.e1())) {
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

    public final boolean N0(z77 z77Var, View view, int i, boolean z) {
        cla claVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        lma lmaVar;
        tab tabVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && z77Var != null && ((claVar = this.c0) == null || !claVar.f)) {
                gl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((t0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof foa) {
                        foa foaVar = (foa) view;
                        foaVar.k(foaVar.r, foaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = z77Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean t0 = t0(getClosestTab());
                        hx5 L = hx5.L(eVar, view);
                        hx5 M = L.M();
                        M.b(2131231246, ue6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                        M.k();
                        hx5.e(M, getStoriesController().A(j, true), hashSet, true, new ls9(this, storyItem2, L, (byte) 19), new wu0(this, hashSet, storyItem2, L, (byte) 21));
                        L.b(2131231772, ue6.M0(2131744454, null), new m10(L, M, (byte) 12), false);
                        L.k();
                        coa coaVar = this;
                        L.b(2131232365, ue6.M0(2131744438, null), new nka(coaVar, z77Var, view, i, (byte) 0), false);
                        if (t0) {
                            int s1 = coaVar.s1(coaVar.getClosestTab());
                            String v = coaVar.getStoriesController().v(s1, j);
                            L.b(2131232800, ue6.M0(2131744439, null), new eka(coaVar, s1, (byte) 4), false);
                            String M0 = ue6.M0(2131744440, null);
                            nka nkaVar = new nka((byte) 1, s1, v, this, storyItem2);
                            coaVar = this;
                            storyItem = storyItem2;
                            L.b(2131232337, M0, nkaVar, false);
                        } else {
                            storyItem = storyItem2;
                            if (coaVar.getClosestTab() == 8 && (lmaVar = coaVar.f0) != null && (tabVar = lmaVar.s) != null) {
                                if (tabVar.m(storyItem.id)) {
                                    L.b(2131231007, ue6.M0(2131744436, null), new Runnable(coaVar) {
                                        public final coa b;

                                        {
                                            this.b = coaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            coa coaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, coaVar2.I1, coaVar2.getContext());
                                                    String M02 = ue6.M0(2131751444, null);
                                                    hd hdVar = alertDialog$Builder.a;
                                                    hdVar.S = M02;
                                                    hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ue6.M0(2131751555, null), new qka(coaVar2, storyItem3));
                                                    alertDialog$Builder.g(ue6.M0(2131752562, null), new ska((byte) 0));
                                                    hdVar.show();
                                                    hdVar.h();
                                                    return;
                                                case 1:
                                                    coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    coaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, ue6.M0(2131744441, null), new Runnable(coaVar) {
                                        public final coa b;

                                        {
                                            this.b = coaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            coa coaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, coaVar2.I1, coaVar2.getContext());
                                                    String M02 = ue6.M0(2131751444, null);
                                                    hd hdVar = alertDialog$Builder.a;
                                                    hdVar.S = M02;
                                                    hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ue6.M0(2131751555, null), new qka(coaVar2, storyItem3));
                                                    alertDialog$Builder.g(ue6.M0(2131752562, null), new ska((byte) 0));
                                                    hdVar.show();
                                                    hdVar.h();
                                                    return;
                                                case 1:
                                                    coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    coaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, ue6.M0(2131744446, null), new Runnable(coaVar) {
                                public final coa b;

                                {
                                    this.b = coaVar;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    coa coaVar2 = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, coaVar2.I1, coaVar2.getContext());
                                            String M02 = ue6.M0(2131751444, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M02;
                                            hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(ue6.M0(2131751555, null), new qka(coaVar2, storyItem3));
                                            alertDialog$Builder.g(ue6.M0(2131752562, null), new ska((byte) 0));
                                            hdVar.show();
                                            hdVar.h();
                                            return;
                                        case 1:
                                            coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            coaVar2.C0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, ue6.M0(2131751555, null), new Runnable(coaVar) {
                            public final coa b;

                            {
                                this.b = coaVar;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                coa coaVar2 = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, coaVar2.I1, coaVar2.getContext());
                                        String M02 = ue6.M0(2131751444, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M02;
                                        hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ue6.M0(2131751555, null), new qka(coaVar2, storyItem3));
                                        alertDialog$Builder.g(ue6.M0(2131752562, null), new ska((byte) 0));
                                        hdVar.show();
                                        hdVar.h();
                                        return;
                                    case 1:
                                        coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        coaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        coaVar2.C0(storyItem3);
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
                    if (z77.B0(z77Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(z77Var.e1(), z77Var);
                    if (!z77Var.s(null, false)) {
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
                    if (view instanceof uja) {
                        ((uja) view).b(true, true);
                    } else if (view instanceof goa) {
                        ((goa) view).b(i, true, true);
                    } else if (view instanceof xja) {
                        ((xja) view).f(true, true);
                    } else if (view instanceof qja) {
                        ((qja) view).e(true, true);
                    } else if (view instanceof zx2) {
                        ((zx2) view).c(true, true);
                    } else if (view instanceof foa) {
                        ((foa) view).i(true, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.N1(boolean):void");
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        xka xkaVar;
        if (!l0()) {
            return ue6.M0(2131752990, null);
        }
        if (z && (xkaVar = this.a0) != null) {
            return xkaVar.getBotPreviewsSubtitle();
        }
        lma lmaVar = this.f0;
        if (lmaVar != null && lmaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < lmaVar.s.i.size(); i3++) {
                z77 z77Var = (z77) lmaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = z77Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (z77.J4(messageMedia.document)) {
                        i2++;
                    } else if (z77Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return ue6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ue6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ue6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (!this.r1) {
            wma[] wmaVarArr = this.n0;
            boolean z = false;
            wma wmaVar = wmaVarArr[0];
            if (wmaVar != null) {
                int i = wmaVar.F;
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
                        sja.A(R);
                    } else if (W(wmaVarArr[0].F) >= 5 || t0(wmaVarArr[0].F)) {
                        sja.E(R);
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

    public final wma P(int i) {
        int i2 = 0;
        while (true) {
            wma[] wmaVarArr = this.n0;
            if (i2 < wmaVarArr.length) {
                wma wmaVar = wmaVarArr[i2];
                if (wmaVar != null && wmaVar.F == i) {
                    return wmaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void P0(float f) {
        wma wmaVar;
        int i;
        int i2;
        wma wmaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        wma[] wmaVarArr = this.n0;
        if (i3 != 0 || wmaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                wmaVarArr[0].setTranslationX((-f) * wmaVar2.getMeasuredWidth());
                wmaVarArr[1].setTranslationX(wmaVarArr[0].getMeasuredWidth() - (wmaVarArr[0].getMeasuredWidth() * f));
            } else {
                wmaVarArr[0].setTranslationX(wmaVar.getMeasuredWidth() * f);
                wmaVarArr[1].setTranslationX((wmaVarArr[0].getMeasuredWidth() * f) - wmaVarArr[0].getMeasuredWidth());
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
                wma wmaVar3 = wmaVarArr[0];
                wmaVarArr[0] = wmaVarArr[1];
                wmaVarArr[1] = wmaVar3;
                wmaVar3.setVisibility(8);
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
            wma[] wmaVarArr = this.n0;
            boolean z = false;
            wma wmaVar = wmaVarArr[0];
            if (wmaVar != null) {
                if (!this.n1 || !j0(wmaVar.F)) {
                    int i = wmaVarArr[0].F;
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
                            sja.A(R);
                        } else if (W(wmaVarArr[0].F) >= 5 || t0(wmaVarArr[0].F)) {
                            sja.E(R);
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
        xna xnaVar = this.h0.x;
        if (xnaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            xnaVar.b(z4);
        }
        xna xnaVar2 = this.f0.x;
        if (xnaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            xnaVar2.b(z3);
        }
        for (boa boaVar : this.m2.values()) {
            aoa aoaVar = boaVar.c;
            if (aoaVar.s != null) {
                xna xnaVar3 = aoaVar.x;
                if (z && getClosestTab() == boaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xnaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            vla vlaVar = this.M0;
            if (vlaVar != null && vlaVar.a() && getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var.setSearchFieldHint(ue6.M0(i, null));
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
        wma[] wmaVarArr = this.n0;
        wma wmaVar = wmaVarArr[1];
        if (wmaVar != null && f0(wmaVar.F)) {
            f2 = 0.0f + f;
        }
        wma wmaVar2 = wmaVarArr[0];
        if (wmaVar2 != null && f0(wmaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(int i, long j, e eVar) {
        new c7a(eVar, j, this.p1[1], new qx7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        wma[] wmaVarArr = this.n0;
        wma wmaVar = wmaVarArr[1];
        if (wmaVar != null && p0(wmaVar.F) && wmaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        wma wmaVar2 = wmaVarArr[0];
        if (wmaVar2 != null && p0(wmaVar2.F) && wmaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(int i, long j, e eVar) {
        ij.s0(eVar, ue6.M0(2131751555, null), gl.T2(ue6.a0(null, null, 2131744444, getStoriesController().v(i, j))), ue6.M0(2131751555, null), true, new mc2(this, j, i, (byte) 5));
    }

    public final int W(int i) {
        zna v1;
        tab tabVar;
        if (j0(i) && (v1 = v1(i)) != null && (tabVar = v1.s) != null) {
            return tabVar.g();
        }
        return 0;
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        vsb resourceProvider = eVar.getResourceProvider();
        kf kfVar = new kf(this, j, i, (byte) 6);
        Pattern pattern = ij.a;
        ij.O(context, eVar, ue6.M0(2131744431, null), ue6.M0(2131744430, null), ue6.M0(2131744429, null), v, 12, ue6.M0(2131745997, null), resourceProvider, kfVar);
    }

    public final int X(int i) {
        float f;
        cla claVar = this.c0;
        if (claVar != null && (t0(i) || i == 8)) {
            f = claVar.getVisibilityFactor() * gl.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void X0(int i, boolean z) {
        wma[] wmaVarArr = this.n0;
        if (wmaVarArr[0].F == i) {
            return;
        }
        wma wmaVar = wmaVarArr[1];
        wmaVar.F = i;
        wmaVar.setVisibility(0);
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
            wma[] wmaVarArr = this.n0;
            if (i2 >= wmaVarArr.length) {
                break;
            }
            wma wmaVar = wmaVarArr[i2];
            if (wmaVar != null) {
                int i4 = wmaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = wmaVarArr[i2].getTranslationX();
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
        lma lmaVar = this.f0;
        if (lmaVar != null && lmaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().l4.y2.f()) {
                m00.v(ue6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), 2131623982, 36);
                return;
            }
            tab tabVar = lmaVar.s;
            int i = tabVar.c;
            ArrayList arrayList2 = tabVar.g;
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
                    tabVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = fg7.s1(i).j1(tabVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ag2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                m00.v(ue6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), 2131623982, 36);
            } else if (z) {
                p31.b0(eVar).I(2131624055, gl.T2(ue6.G(arrayList.size(), "StoriesPinned", new Object[0])), ue6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                m00.v(ue6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), p31.b0(eVar), 2131624061, 36);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Ci));
        hashSet.add(Integer.valueOf(zsb.d6));
        hashSet.add(Integer.valueOf(zsb.Ai));
        hashSet.add(Integer.valueOf(zsb.Bi));
        hashSet.add(Integer.valueOf(zsb.K6));
        hashSet.add(Integer.valueOf(zsb.J6));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.sj));
        hashSet.add(Integer.valueOf(zsb.zi));
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.Z8));
        hashSet.add(Integer.valueOf(zsb.X8));
        hashSet.add(Integer.valueOf(zsb.y6));
        hashSet.add(Integer.valueOf(zsb.m6));
        hashSet.add(Integer.valueOf(zsb.li));
        hashSet.add(Integer.valueOf(zsb.e7));
        hashSet.add(Integer.valueOf(zsb.f7));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.x7));
        hashSet.add(Integer.valueOf(zsb.t7));
        hashSet.add(Integer.valueOf(zsb.w7));
        hashSet.add(Integer.valueOf(zsb.be));
        hashSet.add(Integer.valueOf(zsb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            wma[] wmaVarArr = this.n0;
            if (i2 < wmaVarArr.length) {
                wma wmaVar = wmaVarArr[i2];
                if (wmaVar != null) {
                    int i3 = wmaVar.F;
                    if ((z && i == 8 && t0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(wmaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        wma wmaVar;
        xka xkaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        yla ylaVar = this.L0;
        SparseIntArray sparseIntArray = ylaVar.P;
        int i4 = ylaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        cla claVar = this.c0;
        if (claVar != null) {
            if (!t0(closestTab) && closestTab != 8) {
                if (t0(i6) || i6 == 8) {
                    i5 = claVar.getCurrentAlbumId();
                }
            } else {
                tnc tncVar = claVar.b;
                SparseIntArray sparseIntArray2 = tncVar.c0;
                int i7 = tncVar.G;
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
                wma[] wmaVarArr = this.n0;
                wma wmaVar2 = wmaVarArr[0];
                if (wmaVar2 != null && wmaVar2.F == 13 && (xkaVar = this.a0) != null) {
                    fr0 fr0Var = xkaVar.n;
                    if (!z) {
                    }
                }
                wma wmaVar3 = wmaVarArr[0];
                yka ykaVar = this.b0;
                if (wmaVar3 != null && wmaVar3.F == 14 && ykaVar != null) {
                    fr0 fr0Var2 = ykaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (wmaVar = wmaVarArr[0]) == null || wmaVar.F != 13) && ((ykaVar == null || !ykaVar.g()) && (claVar == null || !claVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    ylaVar.setEnabled(false);
                    wma wmaVar4 = wmaVarArr[1];
                    wmaVar4.F = i6;
                    wmaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        wmaVarArr[1].setTranslationX(wmaVarArr[0].getMeasuredWidth());
                    } else {
                        wmaVarArr[1].setTranslationX(-wmaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        vsb vsbVar = this.I1;
        if (vsbVar != null) {
            return vsbVar.i(i);
        }
        return zsb.w0(null, i, false);
    }

    public final boolean d0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final void d1(yb9 yb9Var) {
        if (yb9Var instanceof wna) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (yb9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            kna knaVar = this.Q;
            if (yb9Var == knaVar) {
                knaVar.r = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yla ylaVar = this.L0;
        if (ylaVar != null) {
            canvas.save();
            canvas.translate(ylaVar.getX(), ylaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        ula ulaVar = this.U0;
        if (ulaVar != null) {
            int i = ulaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(ulaVar.getX(), ulaVar.getY());
                ulaVar.setDrawOverlay(true);
                ulaVar.draw(canvas);
                ulaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof wma) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            wma[] wmaVarArr = this.n0;
            float top = wmaVarArr[0].getTop();
            cla claVar = this.c0;
            if (claVar != null && ((i = wmaVarArr[0].F) == 8 || t0(i))) {
                top -= claVar.getVisualHeight();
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
        wma[] wmaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(wmaVarArr[0]), indexOfChild(wmaVarArr[1])) + 1, rxe.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        z77 z77Var;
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
                if (num.intValue() > 0 && (z77Var = (z77) sparseArrayArr[i].get(num.intValue())) != null && (message = z77Var.k) != null && message.noforwards) {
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
            wma[] wmaVarArr = this.n0;
            if (i2 < wmaVarArr.length) {
                gla glaVar = wmaVarArr[i2].h;
                if (glaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < glaVar.getChildCount(); i5++) {
                        View childAt = glaVar.getChildAt(i5);
                        if (childAt instanceof foa) {
                            foa foaVar = (foa) childAt;
                            int messageId = foaVar.getMessageId();
                            i4 = foaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof uja) {
                            uja ujaVar = (uja) childAt;
                            int e1 = ujaVar.getMessage().e1();
                            i4 = ujaVar.getTop();
                            i3 = e1;
                        }
                        if (childAt instanceof qja) {
                            qja qjaVar = (qja) childAt;
                            i3 = qjaVar.getMessage().e1();
                            i4 = qjaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = wmaVarArr[i2].F;
                        int i7 = -1;
                        if (j0(i6)) {
                            zna v1 = v1(i6);
                            if (v1 != null && v1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= v1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((z77) v1.s.i.get(i8)).e1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            rna[] rnaVarArr = this.w1;
                            if (i6 < rnaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= rnaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((z77) rnaVarArr[i6].a.get(i9)).e1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = rnaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((a86) glaVar.getLayoutManager()).g1(i, (-wmaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                wma wmaVar = wmaVarArr[i2];
                                wmaVar.r.g1(i, (-wmaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) ue6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new zn2(2131231151, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131744458, null));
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
        yla ylaVar;
        if (!this.P1 && (ylaVar = this.L0) != null) {
            ylaVar.g(null, i, ylaVar.Q.get(i));
        }
    }

    public final void g(ana anaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = lgc.p(fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = ae2.K(fg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        rw6.v(sb, fg7.s1(eVar.getCurrentAccount()).N2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        anaVar.e0(2131231764, new ls9(this, sb2, eVar, (byte) 18), ue6.M0(2131744437, null), false, true);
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
        this.O0.addListener(new bma(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        int i2;
        yla ylaVar = this.L0;
        if (ylaVar != null) {
            if (t0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            ylaVar.i(f, i2);
        }
        cla claVar = this.c0;
        if (claVar != null) {
            tnc tncVar = claVar.b;
            if (t0(i)) {
                tncVar.g(f, s1(i));
            } else if (i == 8) {
                tncVar.g(f, 0);
            }
        }
    }

    public SparseArray<z77> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        wma wmaVar;
        wma wmaVar2;
        boolean z;
        boolean z2;
        tab tabVar;
        tab tabVar2;
        float f = 1.0f;
        wma[] wmaVarArr = this.n0;
        if (wmaVarArr != null && (wmaVar = wmaVarArr[0]) != null && (wmaVar2 = wmaVarArr[1]) != null && wmaVar.w != null && wmaVar2.w != null) {
            int i = wmaVar.F;
            int i2 = wmaVar2.F;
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
                float visibilityFactor = 1.0f - wmaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - wmaVarArr[1].w.getVisibilityFactor();
                zna v1 = v1(wmaVarArr[0].F);
                if (i == 8 || (v1 != null && (tabVar2 = v1.s) != null && tabVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                zna v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (tabVar = v12.s) == null || tabVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return gl.S1(visibilityFactor, f, Math.abs(wmaVarArr[0].getTranslationX() / wmaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        wma[] wmaVarArr = this.n0;
        wma wmaVar = wmaVarArr[1];
        if (wmaVar != null && wmaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return wmaVarArr[1].F;
            }
            if (Math.abs(wmaVarArr[1].getTranslationX()) < wmaVarArr[1].getMeasuredWidth() / 2.0f) {
                return wmaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public qb9 getCurrentListView() {
        jma jmaVar;
        wma wmaVar = this.n0[0];
        int i = wmaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (jmaVar = this.W) != null) {
            return jmaVar.a.A0;
        }
        return wmaVar.h;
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

    public r69 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        cla claVar = this.c0;
        if (claVar != null && currentTabId == 8) {
            int currentAlbumId = claVar.getCurrentAlbumId();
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
            wma[] wmaVarArr = this.n0;
            if (i < wmaVarArr.length) {
                wma wmaVar = wmaVarArr[i];
                if (wmaVar != null) {
                    f = ((1.0f - Math.abs(wmaVar.getTranslationX() / getWidth())) * wmaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<ztb> getThemeDescriptions() {
        ArrayList<ztb> arrayList = new ArrayList<>();
        arrayList.add(new ztb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.z6));
        int i = zsb.z8;
        arrayList.add(new ztb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new ztb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new ztb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = zsb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new ztb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (ytb) null, i2));
        arrayList.add(new ztb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        arrayList.add(new ztb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ytb) null, zsb.xi));
        yla ylaVar = this.L0;
        arrayList.add(new ztb(ylaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.wi));
        arrayList.add(new ztb(ylaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.vi));
        arrayList.add(new ztb(ylaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.yi));
        ula ulaVar = this.U0;
        if (ulaVar != null) {
            arrayList.add(new ztb(ulaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ytb) null, zsb.v7));
            arrayList.add(new ztb(ulaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ytb) null, zsb.u7));
            arrayList.add(new ztb(ulaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ytb) null, zsb.y7));
            arrayList.add(new ztb(ulaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ytb) null, zsb.A7));
        }
        final int i3 = 0;
        while (true) {
            wma[] wmaVarArr = this.n0;
            if (i3 < wmaVarArr.length) {
                ytb ytbVar = new ytb() {
                    @Override
                    public final void b() {
                        wma[] wmaVarArr2 = coa.this.n0;
                        int i4 = i3;
                        gla glaVar = wmaVarArr2[i4].h;
                        if (glaVar != null) {
                            int childCount = glaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = wmaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof goa) {
                                    goa goaVar = (goa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        goaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof qz8) {
                                    ((qz8) childAt).z(0);
                                } else if (childAt instanceof vfc) {
                                    ((vfc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new ztb(wmaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.s8));
                arrayList.add(new ztb(wmaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.i6));
                arrayList.add(new ztb(wmaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.c7));
                int i4 = zsb.h6;
                arrayList.add(new ztb(wmaVarArr[i3].h, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ytb) null, i4));
                arrayList.add(new ztb(wmaVarArr[i3].h, 0, new Class[]{vfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ytbVar, zsb.n6));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.O7));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.P7));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.Q7));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.R7));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.S7));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.T7));
                arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, zsb.U7));
                int i5 = zsb.i7;
                arrayList.add(new ztb(wmaVarArr[i3].h, 8192, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i5));
                int i6 = zsb.k7;
                arrayList.add(new ztb(wmaVarArr[i3].h, 16384, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i6));
                arrayList.add(new ztb(wmaVarArr[i3].h, 8, new Class[]{uja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ytb) null, zsb.qj));
                arrayList.add(new ztb(wmaVarArr[i3].h, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ytb) null, i4));
                arrayList.add(new ztb(wmaVarArr[i3].h, 8192, new Class[]{qja.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i5));
                arrayList.add(new ztb(wmaVarArr[i3].h, 16384, new Class[]{qja.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i6));
                arrayList.add(new ztb(wmaVarArr[i3].h, 8192, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i5));
                arrayList.add(new ztb(wmaVarArr[i3].h, 16384, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i6));
                arrayList.add(new ztb(wmaVarArr[i3].h, 8192, new Class[]{goa.class}, (Paint) null, (Drawable[]) null, ytbVar, i5));
                arrayList.add(new ztb(wmaVarArr[i3].h, 16384, new Class[]{goa.class}, (Paint) null, (Drawable[]) null, ytbVar, i6));
                arrayList.add(new ztb(wmaVarArr[i3].h, 0, new Class[]{zx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (ytb) null, zsb.Ci));
                arrayList.add(new ztb(wmaVarArr[i3].h, 8192, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, ytbVar, i5));
                arrayList.add(new ztb(wmaVarArr[i3].h, 16384, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, ytbVar, i6));
                arrayList.add(new ztb(wmaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (ytb) null, zsb.b7));
                arrayList.add(new ztb(wmaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.G6));
                arrayList.add(new ztb(wmaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(ana anaVar) {
        float f;
        final View[] viewArr = {anaVar.e0(2131232446, new Runnable(this) {
            public final coa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                coa coaVar = this.b;
                switch (b) {
                    case 0:
                        coaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        coaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ue6.M0(2131748396, null), false, false), anaVar.e0(2131232447, new Runnable(this) {
            public final coa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                coa coaVar = this.b;
                switch (b) {
                    case 0:
                        coaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        coaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ue6.M0(2131748395, null), false, false)};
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
            wma[] wmaVarArr = this.n0;
            if (i < wmaVarArr.length) {
                wma wmaVar = wmaVarArr[i];
                if (wmaVar.F != 7 || wmaVar.h.getAdapter() == null || wmaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    oma omaVar = this.d0;
                    omaVar.d = chatFull;
                    omaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < wmaVarArr.length; i2++) {
                    wma wmaVar2 = wmaVarArr[i2];
                    if (wmaVar2.F == 7 && wmaVar2.h.getAdapter() != null) {
                        gl.q2(wmaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void i(gla glaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = glaVar.getChildCount();
        rm4 rm4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = glaVar.getChildAt(i2);
            if (childAt instanceof rm4) {
                rm4Var = childAt;
            }
        }
        if (rm4Var != null) {
            glaVar.removeView(rm4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new dma(this, glaVar, sparseBooleanArray, rm4Var, i));
    }

    public boolean i0() {
        return !(this instanceof qh5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        wma[] wmaVarArr;
        boolean z;
        boolean z2;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        yka ykaVar = this.b0;
        if (ykaVar != null) {
            if (ykaVar.M != i2 || ykaVar.N != i3) {
                ykaVar.M = i2;
                ykaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ykaVar.setClipChildren(z);
                fr0 fr0Var = ykaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fr0Var.setClipChildren(z2);
                ykaVar.n();
            }
            F1();
        }
        for (wma wmaVar : this.n0) {
            if (wmaVar != null) {
                wmaVar.setClipChildren(false);
                H1(wmaVar);
                setPageOverscan(wmaVar.h);
                setPageOverscan(wmaVar.n);
                int paddingTop = wmaVar.h.getPaddingTop();
                gla glaVar = wmaVar.h;
                int paddingLeft = glaVar.getPaddingLeft();
                gla glaVar2 = wmaVar.h;
                int T = T(wmaVar.F);
                glaVar2.h3 = T;
                int paddingRight = wmaVar.h.getPaddingRight();
                gla glaVar3 = wmaVar.h;
                int S = S(s0());
                glaVar3.i3 = S;
                glaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - wmaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(wmaVar.h, new dka(wmaVar, paddingTop2, (byte) 1));
                }
                wmaVar.w.setPadding(0, i, 0, i4);
                jma jmaVar = this.W;
                if (jmaVar != null && jmaVar.getParent() == wmaVar) {
                    k1(gl.M(56.0f) + i, jmaVar);
                }
                xka xkaVar = this.a0;
                if (xkaVar != null && xkaVar.getParent() == wmaVar) {
                    k1(i, xkaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        int i;
        r69 r69Var = this.v0;
        if (r69Var != null && this.Z1 != z) {
            this.Z1 = z;
            if (!z && r69Var.getAnimatedDrawable().b0 < 20) {
                r69Var.getAnimatedDrawable().K(0);
            } else {
                o69 animatedDrawable = r69Var.getAnimatedDrawable();
                if (this.Z1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.K(i);
            }
            r69Var.getAnimatedDrawable().start();
        }
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        hqa hqaVar = this.I;
        if (hqaVar != null) {
            hqaVar.Z(i, z);
        }
    }

    @Override
    public final void k(tg3 tg3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            khb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = tg3Var.getDialogId();
            ibb a = ibb.a((qb9) tg3Var.getParent());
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
        wma P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.G0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            vma vmaVar = P.n;
            if (j0) {
                vmaVar.setAdapter(w1(this.s1));
            } else {
                vmaVar.setAdapter(this.L);
            }
            vma vmaVar2 = P.n;
            int paddingLeft = vmaVar2.getPaddingLeft();
            vma vmaVar3 = P.n;
            int T = T(P.F);
            vmaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            vma vmaVar4 = P.n;
            int S = S(s0());
            vmaVar4.i3 = S;
            vmaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                wma[] wmaVarArr = this.n0;
                if (i3 >= wmaVarArr.length) {
                    break;
                }
                wma wmaVar = wmaVarArr[i3];
                if (wmaVar != null && ((i2 = wmaVar.F) == 0 || j0(i2))) {
                    gl.W3(wmaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new xla(this, P, (byte) 1));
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
            hqa hqaVar = this.I;
            if (hqaVar != null) {
                if (z) {
                    M1();
                    hqaVar.g0();
                } else {
                    hqaVar.M();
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
            this.R1.addListener(new z5a((byte) 2, this, z));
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
            wma[] wmaVarArr = this.n0;
            if (i >= wmaVarArr.length) {
                return false;
            }
            wma wmaVar = wmaVarArr[i];
            if (wmaVar != null) {
                gla glaVar = wmaVar.h;
                if (glaVar == null || !glaVar.e0()) {
                    vma vmaVar = wmaVarArr[i].n;
                    if (vmaVar != null && vmaVar.e0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.n1(int, boolean):void");
    }

    public final boolean o0() {
        yka ykaVar = this.b0;
        if (ykaVar == null || !ykaVar.g()) {
            cla claVar = this.c0;
            if (claVar != null && claVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        cla claVar = this.c0;
        if (s1 != i) {
            if (claVar != null) {
                claVar.b.e(i, claVar.d.i(i));
                return;
            }
            return;
        }
        claVar.setReorderingAlbums(true);
        boa t1 = t1(i);
        wma P = P(t1.a);
        if (P == null) {
            return;
        }
        gla glaVar = P.h;
        for (int i2 = 0; i2 < glaVar.getChildCount(); i2++) {
            View childAt = glaVar.getChildAt(i2);
            if (childAt instanceof foa) {
                ((foa) childAt).l(true, true);
            }
        }
        aoa aoaVar = t1.c;
        if (aoaVar != null && !aoaVar.y) {
            aoaVar.y = true;
        }
        G1(true);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            wma[] wmaVarArr = this.n0;
            if (i < wmaVarArr.length) {
                gla glaVar = wmaVarArr[i].h;
                if (glaVar != null) {
                    glaVar.getViewTreeObserver().addOnPreDrawListener(new ema(this, i, (byte) 0));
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
        coa coaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        qma qmaVar = this.G1;
        if (qmaVar.e() != null) {
            i3 = qmaVar.e().getHeight();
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
                if (childAt instanceof wma) {
                    coaVar = this;
                    i4 = i;
                    coaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    gla glaVar = ((wma) childAt).h;
                    glaVar.setPadding(0, glaVar.f3, 0, glaVar.g3);
                } else {
                    coaVar = this;
                    i4 = i;
                    i5 = i2;
                    coaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = coaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                coaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = coaVar;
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
                    kj5 kj5Var = this.H1;
                    if (kj5Var != null) {
                        kj5Var.f(true);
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
                    wma[] wmaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!b1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            wmaVarArr[0].setTranslationX(0.0f);
                            wma wmaVar = wmaVarArr[1];
                            if (this.k1) {
                                i2 = wmaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -wmaVarArr[0].getMeasuredWidth();
                            }
                            wmaVar.setTranslationX(i2);
                            g1(0.0f, wmaVarArr[1].F);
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
                        wmaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            wmaVarArr[1].setTranslationX(wmaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            wmaVarArr[1].setTranslationX(x - wmaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / wmaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, wmaVarArr[1].F);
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
        wma[] wmaVarArr;
        wma wmaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                wmaVarArr = this.n0;
                if (i < wmaVarArr.length) {
                    int i2 = wmaVarArr[i].F;
                    if (i2 == 0 || j0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    wmaVar = null;
                    break;
                }
            }
            wmaVar = wmaVarArr[i];
            if (wmaVar != null) {
                int i3 = wmaVar.F;
                this.s1 = i3;
                boolean j0 = j0(i3);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
                this.t1 = R;
                if (R != iArr[j0 ? 1 : 0]) {
                    if (!this.n1 || !j0(this.s1)) {
                        wmaVar.n.setVisibility(0);
                        boolean j02 = j0(this.s1);
                        vma vmaVar = wmaVar.n;
                        if (j02) {
                            vmaVar.setAdapter(w1(this.s1));
                        } else {
                            vmaVar.setAdapter(this.L);
                        }
                        vma vmaVar2 = wmaVar.n;
                        vmaVar2.setPadding(vmaVar2.getPaddingLeft(), T(this.s1), wmaVar.n.getPaddingRight(), S(s0()));
                        wmaVar.r.x1(R);
                        wmaVar.n.c0();
                        wmaVar.r.O = new wla(this, wmaVar, (byte) 0);
                        gl.W3(wmaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (wma wmaVar2 : wmaVarArr) {
                                if (wmaVar2.F == this.s1) {
                                    wmaVar2.r.g1(this.s, this.w - wmaVar2.n.getPaddingTop());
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
        return !(this instanceof qh5);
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
            wma[] wmaVarArr = this.n0;
            if (i < wmaVarArr.length) {
                int childCount = wmaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = wmaVarArr[i].h.getChildAt(i2);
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
        wma wmaVar;
        wma wmaVar2;
        int measuredWidth2;
        wma wmaVar3;
        wma wmaVar4;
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
                wma[] wmaVarArr = this.n0;
                float x = wmaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < wmaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jia(this, (byte) 1));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wmaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(wmaVarArr[1], property, wmaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wmaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(wmaVarArr[1], property, -wmaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = wmaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wmaVarArr[0], property, -wmaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(wmaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wmaVarArr[0], property, wmaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(wmaVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new bma(this, (byte) 1));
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
        wma wmaVar;
        wma[] wmaVarArr = this.n0;
        if (wmaVarArr != null && (wmaVar = wmaVarArr[0]) != null) {
            boolean j0 = j0(wmaVar.F);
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
        boa u1 = u1(i);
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
                    rna[] rnaVarArr = this.w1;
                    if (i2 >= rnaVarArr.length) {
                        break;
                    }
                    if (rnaVarArr[i2].b[1].size() == 0) {
                        rna rnaVar = rnaVarArr[i2];
                        rnaVar.j[1] = this.g1.migrated_from_max_id;
                        rnaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            yla ylaVar = this.L0;
            if (ylaVar != null) {
                if (k0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                ylaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(kj5 kj5Var) {
        this.H1 = kj5Var;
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
            wma[] wmaVarArr = this.n0;
            if (i6 >= wmaVarArr.length) {
                break;
            }
            wmaVarArr[i6].setTranslationY(this.O1);
            i6++;
        }
        bl3 bl3Var = this.S0;
        if (bl3Var != null) {
            if (bl3Var != null) {
                bl3Var.setTranslationY(this.O1);
            }
        } else {
            ula ulaVar = this.U0;
            if (ulaVar != null) {
                ulaVar.setTranslationY(gl.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        rl1 rl1Var = this.N0;
        if (rl1Var.getTag() == null) {
            i5 = -gl.M(48.0f);
        }
        rl1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(j15 j15Var) {
        wma[] wmaVarArr;
        this.h2 = j15Var;
        yka ykaVar = this.b0;
        if (ykaVar != null) {
            ykaVar.setGlassEngine(j15Var);
        }
        for (wma wmaVar : this.n0) {
            if (wmaVar != null) {
                wmaVar.h.setCaptureSectionsDecoratorAllowed(true);
                j15Var.b(wmaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            wma[] wmaVarArr = this.n0;
            if (wmaVarArr != null) {
                for (wma wmaVar : wmaVarArr) {
                    if (wmaVar != null) {
                        gla glaVar = wmaVar.h;
                        int paddingLeft = glaVar.getPaddingLeft();
                        gla glaVar2 = wmaVar.h;
                        int i2 = glaVar2.f3;
                        int paddingRight = glaVar2.getPaddingRight();
                        gla glaVar3 = wmaVar.h;
                        int S = S(s0());
                        glaVar3.i3 = S;
                        glaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
                wma[] wmaVarArr = this.n0;
                if (i < wmaVarArr.length) {
                    D1(wmaVarArr[i], true);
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
            wma[] wmaVarArr = this.n0;
            if (i2 >= wmaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (wmaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, gl.M(f)))) / 2.0f;
            wmaVarArr[i2].w.setTranslationY(f2);
            wmaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        xka xkaVar = this.a0;
        if (xkaVar != null) {
            xkaVar.setVisibleHeight(i);
        }
        yka ykaVar = this.b0;
        if (ykaVar != null) {
            ykaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        wma wmaVar;
        wma[] wmaVarArr = this.n0;
        if (wmaVarArr != null && (wmaVar = wmaVarArr[0]) != null && (!this.n1 || !j0(wmaVar.F))) {
            boolean j0 = j0(wmaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boa t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        boa boaVar = (boa) hashMap.get(valueOf);
        if (boaVar == null) {
            boa boaVar2 = new boa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), boaVar2);
            this.n2.put(Integer.valueOf(boaVar2.a), Integer.valueOf(i));
            return boaVar2;
        }
        return boaVar;
    }

    public final boolean u0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !t0(getClosestTab())) || !this.F1)) {
            yka ykaVar = this.b0;
            if (ykaVar == null || !ykaVar.g()) {
                cla claVar = this.c0;
                if ((claVar == null || !claVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boa u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (boa) this.m2.get(num);
    }

    @Override
    public final void updateColors() {
        wma[] wmaVarArr;
        try {
            this.J1.a(c0(zsb.d6));
            qd0 qd0Var = this.G0;
            if (qd0Var != null) {
                qd0Var.a(c0(zsb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(zsb.y8));
            }
            B1();
            invalidate();
            for (wma wmaVar : this.n0) {
                if (wmaVar != null && wmaVar.M) {
                    wmaVar.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void v(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        wma[] wmaVarArr;
        qb9 qb9Var;
        xka xkaVar;
        jma jmaVar;
        yka ykaVar;
        View[] viewPages;
        for (wma wmaVar : this.n0) {
            if (wmaVar != null && wmaVar.getVisibility() == 0) {
                if (wmaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (xnc.c(wmaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        wmaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (wmaVar.F == 14 && (ykaVar = this.b0) != null && ykaVar.getParent() == wmaVar) {
                    for (View view : ykaVar.h.getViewPages()) {
                        if ((view instanceof py8) && view.getVisibility() == 0) {
                            va vaVar = ((py8) view).f;
                            fl0.a(vaVar, canvas, rectF, vaVar, viewGroup);
                        }
                    }
                } else {
                    if (wmaVar.F == 12 && (jmaVar = this.W) != null && jmaVar.getParent() == wmaVar) {
                        qb9Var = jmaVar.a.A0;
                    } else if (wmaVar.F == 13 && (xkaVar = this.a0) != null && xkaVar.getParent() == wmaVar) {
                        qb9Var = xkaVar.getCurrentListView();
                    } else {
                        qb9Var = wmaVar.h;
                    }
                    if (qb9Var != null && qb9Var.getVisibility() == 0) {
                        fl0.a(qb9Var, canvas, rectF, qb9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        rna[] rnaVarArr = this.w1;
        rnaVarArr[i].a.clear();
        rnaVarArr[i].b[0].clear();
        rnaVarArr[i].b[1].clear();
        rna rnaVar = rnaVarArr[i];
        rnaVar.j[0] = i2;
        rnaVar.i[0] = false;
        rnaVar.l = false;
        rnaVar.m = i3;
        rnaVar.n = (rnaVar.e() - i3) - 1;
        rna rnaVar2 = rnaVarArr[i];
        if (rnaVar2.n < 0) {
            rnaVar2.n = 0;
        }
        rnaVar2.k = i2;
        rnaVar2.o = true;
        rnaVar2.g = false;
        rnaVar2.p++;
        wma P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                wma[] wmaVarArr = this.n0;
                if (i4 < wmaVarArr.length) {
                    wma wmaVar = wmaVarArr[i4];
                    if (wmaVar.F == i) {
                        wmaVar.x.g1(Math.min(rnaVarArr[i].e() - 1, rnaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final zna v1(int i) {
        boa u1;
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
        getStoriesController().q(this.m1, str, new uka(this, (byte) 0));
    }

    public final zna w1(int i) {
        boa u1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.x():void");
    }

    public final void x0(TL_stories.StoryItem storyItem, uab uabVar) {
        getStoriesController().b(uabVar.a, this.m1, storyItem);
        gl.e3(new yba(this, uabVar, (byte) 9), 100L);
    }

    public final int x1(yb9 yb9Var) {
        if (yb9Var == this.f0) {
            return 8;
        }
        if (yb9Var == this.h0) {
            return 9;
        }
        for (boa boaVar : this.m2.values()) {
            if (boaVar.c == yb9Var) {
                return boaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        yla ylaVar = this.L0;
        if (!ylaVar.d(ylaVar.getCurrentTabId())) {
            int firstTabId = ylaVar.getFirstTabId();
            ylaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            z1(false);
        }
    }

    public final void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new vv9(this, storyItem, (byte) 7));
    }

    public final int y1(yb9 yb9Var) {
        if (yb9Var == this.g0) {
            return 8;
        }
        if (yb9Var == this.i0) {
            return 9;
        }
        for (boa boaVar : this.m2.values()) {
            if (boaVar.d == yb9Var) {
                return boaVar.a;
            }
        }
        return -1;
    }

    public final void z(wma wmaVar, qb9 qb9Var, a86 a86Var) {
        int abs;
        int b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        vc9 L;
        boolean z;
        z77 z77Var;
        gla glaVar;
        tab tabVar;
        if (!this.r1 && this.N1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (qb9Var.getFastScroll() == null || !qb9Var.getFastScroll().n || currentTimeMillis - wmaVar.a >= 300) {
                wmaVar.a = currentTimeMillis;
                if ((!this.Y0 || !this.X0 || wmaVar.F == 11) && wmaVar.F != 7) {
                    int K0 = a86Var.K0();
                    if (K0 == -1) {
                        abs = 0;
                    } else {
                        abs = Math.abs(a86Var.M0() - K0) + 1;
                    }
                    if (qb9Var.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = qb9Var.getAdapter().b();
                    }
                    int i6 = wmaVar.F;
                    int[] iArr = this.p1;
                    rna[] rnaVarArr = this.w1;
                    if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 4) {
                        i = false;
                    } else {
                        b = rnaVarArr[i6].d() + rnaVarArr[i6].a.size();
                        rna rnaVar = rnaVarArr[i6];
                        i = false;
                        if (rnaVar.h && rnaVar.e.size() > 2 && wmaVar.F == 0 && rnaVarArr[i6].a.size() != 0) {
                            if (i6 == 0) {
                                i2 = iArr[0];
                            } else {
                                i2 = 1;
                            }
                            float f = i2;
                            int measuredHeight = (int) ((qb9Var.getMeasuredHeight() / (qb9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((bna) rnaVarArr[i6].e.get(1)).b) {
                                measuredHeight = ((bna) rnaVarArr[i6].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i3 = K0 + abs) < rnaVarArr[i6].m && rnaVarArr[0].m - i3 > measuredHeight)) {
                                n79 n79Var = new n79(this, i6, qb9Var, (byte) 6);
                                this.N1 = n79Var;
                                gl.d3(n79Var);
                                return;
                            }
                        }
                    }
                    int i7 = wmaVar.F;
                    if (i7 != 7) {
                        boolean j0 = j0(i7);
                        int i8 = wmaVar.F;
                        if (j0) {
                            zna v1 = v1(i8);
                            if (v1 != null && (tabVar = v1.s) != null && K0 + abs > tabVar.i() - iArr[1]) {
                                v1.O();
                            }
                        } else if (i8 == 6) {
                            if (abs > 0) {
                                pma pmaVar = this.S;
                                boolean z2 = pmaVar.h;
                                ArrayList arrayList = pmaVar.d;
                                if (!z2 && !pmaVar.e && !arrayList.isEmpty() && K0 + abs >= b - 5) {
                                    pmaVar.E(((TLRPC.Chat) m00.g(1, arrayList)).id);
                                }
                            }
                        } else {
                            e eVar = this.y1;
                            if (i8 == 11) {
                                int i9 = i;
                                int i10 = -1;
                                while (true) {
                                    int childCount = wmaVar.h.getChildCount();
                                    glaVar = wmaVar.h;
                                    if (i9 >= childCount) {
                                        break;
                                    }
                                    View childAt = glaVar.getChildAt(i9);
                                    wmaVar.h.getClass();
                                    i10 = Math.max(RecyclerView.S(childAt), i10);
                                    i9++;
                                }
                                yb9 adapter = glaVar.getAdapter();
                                ona onaVar = this.V;
                                int i11 = i10 + 1;
                                if (adapter == onaVar) {
                                    if (i11 >= onaVar.h.size() + onaVar.e.size() && !onaVar.s && !onaVar.r) {
                                        onaVar.r = true;
                                        onaVar.F();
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
                                if (abs + K0 > b - i12 || rnaVarArr[i4].o) {
                                    rna rnaVar2 = rnaVarArr[i4];
                                    if (!rnaVar2.g) {
                                        if (i8 == 0) {
                                            byte b2 = rnaVarArr[0].q;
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
                                        boolean[] zArr = rnaVar2.i;
                                        if (!zArr[0]) {
                                            rnaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, rnaVarArr[i4].j[0], 0, i5, this.G, 1, eVar.getClassGuid(), rnaVarArr[i4].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            rnaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, rnaVarArr[i4].j[1], 0, i5, this.G, 1, eVar.getClassGuid(), rnaVarArr[i4].p, null, null);
                                        }
                                    }
                                }
                                rna rnaVar3 = rnaVarArr[i4];
                                int i14 = rnaVar3.m;
                                if (i4 == 0) {
                                    i14 = this.K.f.w1[0].m;
                                }
                                if (K0 - i14 < i12 + 1 && !rnaVar3.g && !rnaVar3.l && !rnaVar3.o) {
                                    H0(wmaVar.F);
                                }
                                wma wmaVar2 = this.n0[0];
                                if (wmaVar2.h == qb9Var) {
                                    int i15 = wmaVar2.F;
                                    if ((i15 == 0 || i15 == 5) && K0 != -1 && (L = qb9Var.L(K0)) != null) {
                                        int i16 = L.f;
                                        if (i16 == 0 || i16 == 12) {
                                            View view = L.a;
                                            boolean z3 = view instanceof goa;
                                            rl1 rl1Var = this.N0;
                                            if (z3) {
                                                goa goaVar = (goa) view;
                                                if (goaVar.e <= 0) {
                                                    z77Var = null;
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    z77Var = goaVar.b[0];
                                                }
                                                if (z77Var != null) {
                                                    rl1Var.h0(z77Var.k.date, z, true);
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

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, hx5 hx5Var, uab uabVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(uabVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(uabVar.a, j, storyItem);
            a0 = ue6.a0(null, null, 2131744380, uabVar.b);
        } else {
            abb storiesController = getStoriesController();
            int i = uabVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ue6.a0(null, null, 2131744140, uabVar.b);
        }
        p31.b0(this.y1).Q(2131623990, 36, gl.T2(a0)).j();
        hx5Var.v();
    }

    public final void z1(boolean z) {
        wma[] wmaVarArr;
        wma[] wmaVarArr2;
        r7 r7Var;
        nc9 nc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        nc9 nc9Var2;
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
        nc9 nc9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        nc9 nc9Var4;
        yka ykaVar = this.b0;
        if (ykaVar != null) {
            ykaVar.i();
        }
        int i13 = 0;
        while (true) {
            wmaVarArr = this.n0;
            if (i13 >= wmaVarArr.length) {
                break;
            }
            wmaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wmaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = gl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        yb9 adapter = wmaVarArr[z ? 1 : 0].h.getAdapter();
        yb9 yb9Var = this.f0;
        nx5 nx5Var = this.e0;
        if (adapter == yb9Var) {
            nx5Var.h(null);
        }
        boolean z12 = this.Y0;
        hqa hqaVar = this.I;
        qma qmaVar = this.G1;
        a aVar = this.H;
        String str = "";
        kna knaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            wma wmaVar = wmaVarArr[z ? 1 : 0];
            if (wmaVar.f == null) {
                wmaVar.f = new nc9();
            }
            wma wmaVar2 = wmaVarArr[z ? 1 : 0];
            nc9 nc9Var5 = wmaVar2.f;
            ona onaVar = this.V;
            uma umaVar = this.m0;
            yma ymaVar = this.k0;
            yma ymaVar2 = this.l0;
            yma ymaVar3 = this.j0;
            if (z) {
                int i15 = wmaVar2.F;
                if (i15 != 0) {
                    nc9Var4 = nc9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || qmaVar.X())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = wmaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (ymaVar3 != null) {
                                ymaVar3.G(str2, false);
                                if (adapter != ymaVar3) {
                                    d1(adapter);
                                    wmaVarArr[z ? 1 : 0].h.setAdapter(ymaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (ymaVar2 != null) {
                                ymaVar2.G(str2, false);
                                if (adapter != ymaVar2) {
                                    d1(adapter);
                                    wmaVarArr[z ? 1 : 0].h.setAdapter(ymaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (ymaVar != null) {
                                ymaVar.G(str2, false);
                                if (adapter != ymaVar) {
                                    d1(adapter);
                                    wmaVarArr[z ? 1 : 0].h.setAdapter(ymaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (umaVar != null) {
                                umaVar.F(str2, false);
                                if (adapter != umaVar) {
                                    d1(adapter);
                                    wmaVarArr[z ? 1 : 0].h.setAdapter(umaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (onaVar != null) {
                                onaVar.E(this.Z0, str2);
                                if (adapter != onaVar) {
                                    d1(adapter);
                                    wmaVarArr[z ? 1 : 0].h.setAdapter(onaVar);
                                }
                            }
                        } else if (i16 == 15 && knaVar != null && adapter != knaVar) {
                            d1(adapter);
                            gla glaVar = wmaVarArr[z ? 1 : 0].h;
                            knaVar.r = glaVar;
                            glaVar.setAdapter(knaVar);
                        }
                    }
                }
                this.Y0 = false;
                vla vlaVar = this.M0;
                if (vlaVar != null) {
                    vlaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            nc9Var4 = nc9Var5;
            if (wmaVar2.h != null) {
                int i17 = wmaVar2.F;
                if (i17 == 1) {
                    if (adapter != ymaVar3) {
                        d1(adapter);
                        wmaVarArr[z ? 1 : 0].h.setAdapter(ymaVar3);
                    }
                    ymaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != ymaVar2) {
                        d1(adapter);
                        wmaVarArr[z ? 1 : 0].h.setAdapter(ymaVar2);
                    }
                    ymaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != ymaVar) {
                        d1(adapter);
                        wmaVarArr[z ? 1 : 0].h.setAdapter(ymaVar);
                    }
                    ymaVar.f();
                } else if (i17 == 7) {
                    if (adapter != umaVar) {
                        d1(adapter);
                        wmaVarArr[z ? 1 : 0].h.setAdapter(umaVar);
                    }
                    umaVar.f();
                } else if (i17 == 11) {
                    if (adapter != onaVar) {
                        d1(adapter);
                        wmaVarArr[z ? 1 : 0].h.setAdapter(onaVar);
                    }
                    onaVar.f();
                }
            }
            wmaVarArr2 = wmaVarArr;
            r7Var = r7Var2;
            nc9Var3 = nc9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            wma wmaVar3 = wmaVarArr[z ? 1 : 0];
            if (wmaVar3.e == null) {
                wmaVar3.e = new nc9();
            }
            wma wmaVar4 = wmaVarArr[z ? 1 : 0];
            nc9 nc9Var6 = wmaVar4.e;
            wmaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = wmaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || t0(i18)) {
                layoutParams.topMargin = gl.M(I0());
            }
            gla glaVar2 = wmaVarArr[z ? 1 : 0].h;
            int paddingLeft = glaVar2.getPaddingLeft();
            wma wmaVar5 = wmaVarArr[z ? 1 : 0];
            wmaVarArr2 = wmaVarArr;
            gla glaVar3 = wmaVar5.h;
            int T = T(wmaVar5.F);
            glaVar3.h3 = T;
            int paddingRight = wmaVarArr2[z ? 1 : 0].h.getPaddingRight();
            gla glaVar4 = wmaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            glaVar4.i3 = S;
            glaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i19 = wmaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            yb9 yb9Var2 = this.N;
            pma pmaVar = this.S;
            nna nnaVar = this.U;
            View view = this.a0;
            jma jmaVar = this.W;
            r7Var = r7Var2;
            rna[] rnaVarArr = this.w1;
            if (i19 == 0) {
                yb9 yb9Var3 = this.K;
                if (adapter != yb9Var3) {
                    d1(adapter);
                    wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var3);
                }
                int i20 = -gl.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                rna rnaVar = rnaVarArr[0];
                if (rnaVar.h && !rnaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                wmaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                nc9Var = rnaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    rna rnaVar2 = rnaVarArr[1];
                    if (rnaVar2.h && !rnaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != yb9Var2) {
                        d1(adapter);
                        wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var2);
                    }
                } else if (i19 == 2) {
                    rna rnaVar3 = rnaVarArr[2];
                    if (rnaVar3.h && !rnaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yb9 yb9Var4 = this.O;
                    if (adapter != yb9Var4) {
                        d1(adapter);
                        wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        yb9 yb9Var5 = this.M;
                        if (adapter != yb9Var5) {
                            d1(adapter);
                            wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var5);
                        }
                    } else if (i19 == 4) {
                        rna rnaVar4 = rnaVarArr[4];
                        if (rnaVar4.h && !rnaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yb9 yb9Var6 = this.P;
                        if (adapter != yb9Var6) {
                            d1(adapter);
                            wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            yb9 yb9Var7 = this.R;
                            if (adapter != yb9Var7) {
                                d1(adapter);
                                wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != knaVar) {
                                d1(adapter);
                                gla glaVar5 = wmaVarArr2[z ? 1 : 0].h;
                                knaVar.r = glaVar5;
                                glaVar5.setAdapter(knaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != pmaVar) {
                                d1(adapter);
                                wmaVarArr2[z ? 1 : 0].h.setAdapter(pmaVar);
                            }
                        } else if (i19 == 7) {
                            yb9 yb9Var8 = this.d0;
                            if (adapter != yb9Var8) {
                                d1(adapter);
                                wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var8);
                            }
                        } else if (j0(i19)) {
                            yb9 v1 = v1(wmaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                wmaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                wmaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            wma wmaVar6 = wmaVarArr2[z ? 1 : 0];
                            if (wmaVar6.F != 9) {
                                nx5Var.h(wmaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = wmaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                yb9 yb9Var9 = this.T;
                                if (adapter != yb9Var9) {
                                    d1(adapter);
                                    wmaVarArr2[z ? 1 : 0].h.setAdapter(yb9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != nnaVar) {
                                    d1(adapter);
                                    wmaVarArr2[z ? 1 : 0].h.setAdapter(nnaVar);
                                    nx5 nx5Var2 = nnaVar.w;
                                    gla glaVar6 = wmaVarArr2[z ? 1 : 0].h;
                                    nnaVar.s = glaVar6;
                                    nx5Var2.h(glaVar6);
                                }
                                nc9Var = nnaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    wmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (jmaVar.getParent() != wmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(jmaVar);
                                    wmaVarArr2[z ? 1 : 0].addView(jmaVar, rxe.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(gl.M(56.0f) + this.d2, jmaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    wmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != wmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(view);
                                    wmaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    wmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (ykaVar != null && ykaVar.getParent() != wmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(ykaVar);
                                    wmaVarArr2[z ? 1 : 0].addView(ykaVar);
                                    wmaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        nc9Var = nc9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    nc9Var = nc9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                nc9Var = nc9Var6;
                z2 = true;
            }
            I1(wmaVarArr2[z ? 1 : 0]);
            if (z2) {
                wmaVarArr2[z ? 1 : 0].h.setSections(false);
                nc9Var2 = nc9Var;
            } else {
                gla glaVar7 = wmaVarArr2[z ? 1 : 0].h;
                glaVar7.getClass();
                nc9Var2 = nc9Var;
                xtb.l(glaVar7, 20, zsb.i6, glaVar7.o2);
                glaVar7.U2 = false;
                glaVar7.I2 = null;
                glaVar7.J2 = null;
                glaVar7.M2 = 0.0f;
                glaVar7.N2 = null;
                glaVar7.O2 = null;
                glaVar7.K2 = null;
                cb9 cb9Var = glaVar7.H2;
                if (cb9Var != null) {
                    glaVar7.t0(cb9Var);
                    glaVar7.H2 = null;
                }
                kk0 kk0Var = glaVar7.S2;
                if (kk0Var != null) {
                    glaVar7.t0(kk0Var);
                    glaVar7.S2 = null;
                }
            }
            H1(wmaVarArr2[z ? 1 : 0]);
            wma wmaVar7 = wmaVarArr2[z ? 1 : 0];
            int i22 = wmaVar7.F;
            gla glaVar8 = wmaVar7.h;
            if (i22 == 11) {
                glaVar8.setItemAnimator(wmaVar7.d);
            } else {
                glaVar8.setItemAnimator(null);
                if (nnaVar != null && wmaVarArr2[z ? 1 : 0].h == nnaVar.s) {
                    nx5 nx5Var3 = nnaVar.w;
                    nnaVar.s = null;
                    nx5Var3.h(null);
                }
            }
            if (jmaVar != null && wmaVarArr2[z ? 1 : 0].F != 12 && jmaVar.getParent() == wmaVarArr2[z ? 1 : 0]) {
                jmaVar.a.onRemoveFromParent();
                wmaVarArr2[z ? 1 : 0].removeView(jmaVar);
            }
            if (view != null && wmaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                wma wmaVar8 = wmaVarArr2[z ? 1 : 0];
                if (parent == wmaVar8) {
                    wmaVar8.removeView(view);
                }
            }
            if (ykaVar != null && wmaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = ykaVar.getParent();
                wma wmaVar9 = wmaVarArr2[z ? 1 : 0];
                if (parent2 == wmaVar9) {
                    wmaVar9.removeView(ykaVar);
                }
            }
            int i23 = wmaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !j0(i23) && (i8 = wmaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || qmaVar.X()) && (i9 = wmaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (hqaVar != null) {
                            z9 = hqaVar.N;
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
            int i24 = wmaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!pmaVar.e && !pmaVar.h && pmaVar.d.isEmpty()) {
                    pmaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (j0(i24)) {
                    zna v12 = v1(wmaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        tab tabVar = v12.s;
                        v12.O();
                        sla slaVar = wmaVarArr2[z ? 1 : 0].w;
                        if (tabVar != null && (tabVar.k() || (d0() && tabVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        slaVar.e(z5, z);
                        if (tabVar != null && tabVar.g() > 0 && !q0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = wmaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        rna rnaVar5 = rnaVarArr[i25];
                        if (!rnaVar5.g && !rnaVar5.i[0] && rnaVar5.a.isEmpty()) {
                            rnaVarArr[i25].g = true;
                            yb9Var2.f();
                            if (i25 == 0) {
                                byte b = rnaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar.getClassGuid(), rnaVarArr[i3].p, null, null);
                            }
                            i3 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar2.getClassGuid(), rnaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i26 = wmaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !t0(i26)) {
                wma wmaVar10 = wmaVarArr2[z ? 1 : 0];
                if (wmaVar10.F == 9) {
                    if (r0()) {
                        wmaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        wmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        wmaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        wmaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        wmaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        wmaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    wmaVarArr2[z ? 1 : 0].w.d.setText(ue6.M0(2131747969, null));
                    t96 t96Var = wmaVarArr2[z ? 1 : 0].w.e;
                    if (s0()) {
                        str = ue6.M0(2131747970, null);
                    }
                    t96Var.setText(str);
                    wmaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new zja(this, (byte) 3));
                    i5 = 8;
                } else {
                    wmaVar10.w.b.setVisibility(0);
                    wmaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    wmaVarArr2[z ? 1 : 0].w.d.setText(ue6.M0(2131747890, null));
                    wmaVarArr2[z ? 1 : 0].w.e.setText(ue6.M0(2131745527, null));
                    i5 = 8;
                    wmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                wma wmaVar11 = wmaVarArr2[z ? 1 : 0];
                sla slaVar2 = wmaVar11.w;
                boolean t0 = t0(wmaVar11.F);
                int s1 = s1(wmaVarArr2[z ? 1 : 0].F);
                ne0 ne0Var = slaVar2.b;
                o51 o51Var = slaVar2.f;
                if (!t0 && !r0() && !l0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                ne0Var.setVisibility(i4);
                if (t0) {
                    o51Var.setVisibility(0);
                    o51Var.h(ue6.M0(2131744454, null), false);
                    i5 = 8;
                } else if (r0()) {
                    i5 = 8;
                    o51Var.setVisibility(8);
                } else {
                    i5 = 8;
                    slaVar2.setStickerType(11);
                    if (!q0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    o51Var.setVisibility(i6);
                    o51Var.h(f(), false);
                }
                oua ouaVar = slaVar2.d;
                if (t0) {
                    ouaVar.setText(ue6.M0(2131744432, null));
                    slaVar2.e.setText(ue6.M0(2131744433, null));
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
                    ouaVar.setText(ue6.M0(i7, null));
                    t96 t96Var2 = slaVar2.e;
                    if (s0()) {
                        str = ue6.M0(2131747871, null);
                    }
                    t96Var2.setText(str);
                }
                o51Var.setOnClickListener(new zx8(this, t0, s1, (byte) 1));
            }
            z7 = false;
            wmaVarArr2[z ? 1 : 0].h.setVisibility(0);
            nc9Var3 = nc9Var2;
        }
        int i27 = i14;
        wma wmaVar12 = wmaVarArr2[z ? 1 : 0];
        wmaVar12.b = z4;
        D1(wmaVar12, z7);
        wmaVarArr2[z ? 1 : 0].x.x1(i27);
        wmaVarArr2[z ? 1 : 0].h.c0();
        if (nc9Var3 != null) {
            wmaVarArr2[z ? 1 : 0].h.setRecycledViewPool(nc9Var3);
            wmaVarArr2[z ? 1 : 0].n.setRecycledViewPool(nc9Var3);
        }
        if (this.A0 == 2) {
            if (hqaVar != null) {
                z11 = hqaVar.N;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (hqaVar != null) {
                    hqaVar.x(true);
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

    public void K0() {
    }

    public void Q0() {
    }

    @Override
    public final void r() {
    }

    public void J0(SparseArray sparseArray) {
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
    public final void u(tg3 tg3Var) {
    }

    @Override
    public final void w(tg3 tg3Var) {
    }
}
