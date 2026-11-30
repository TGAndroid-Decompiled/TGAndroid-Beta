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
public abstract class sla extends FrameLayout implements hqb, ap7, tf3, f99 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final hg3 u2 = new hg3((byte) 3);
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
    public final pl4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final gd0 G0;
    public final hka G1;
    public final a H;
    public final ArrayList H0;
    public jh5 H1;
    public final vna I;
    public final ArrayList I0;
    public final kqb I1;
    public final doa J;
    public final ArrayList J0;
    public final l05 J1;
    public final zja K;
    public final ArrayList K0;
    public final hba K1;
    public final mla L;
    public final pja L0;
    public boolean L1;
    public final gla M;
    public final mja M0;
    public final on M1;
    public final fla N;
    public final fl1 N0;
    public i59 N1;
    public final fla O;
    public AnimatorSet O0;
    public int O1;
    public final fla P;
    public final sha P0;
    public boolean P1;
    public final bla Q;
    public final ArrayList Q0;
    public int Q1;
    public final ika R;
    public float R0;
    public AnimatorSet R1;
    public final gka S;
    public final gk3 S0;
    public final SparseArray S1;
    public final eka T;
    public final FrameLayout T0;
    public long T1;
    public final dla U;
    public final lja U0;
    public boolean U1;
    public final ela V;
    public final int V0;
    public int V1;
    public final aka W;
    public final Paint W0;
    public final wja W1;
    public boolean X0;
    public l8b X1;
    public boolean Y0;
    public float Y1;
    public e79 Z0;
    public boolean Z1;
    public boolean a;
    public final oia a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final pia b0;
    public int b1;
    public int b2;
    public boolean c;
    public final tia c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final fka d0;
    public int d1;
    public int d2;
    public int e;
    public final mv5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final cka f0;
    public long f1;
    public int f2;
    public final pla g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final nia h0;
    public TLRPC.UserFull h1;
    public sz4 h2;
    public final pla i0;
    public AnimatorSet i1;
    public float i2;
    public final pka j0;
    public boolean j1;
    public final RectF j2;
    public final pka k0;
    public boolean k1;
    public Runnable k2;
    public final pka l0;
    public boolean l1;
    public int l2;
    public final lka m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final nka[] n0;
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
    public final zia u1;
    public final m49 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final hla[] w1;
    public int x;
    public final r7 x0;
    public final kla x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public sla(Context context, long j, kla klaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, hka hkaVar, int i4, kqb kqbVar, ll0 ll0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        ll0 ll0Var2;
        int i5;
        boolean z;
        ?? r14;
        sla slaVar;
        boolean z2;
        nka nkaVar;
        via viaVar;
        v89 v89Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        sla slaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        kqb kqbVar2 = kqbVar;
        slaVar2.y = new Rect();
        slaVar2.n0 = new nka[2];
        slaVar2.H0 = new ArrayList(10);
        slaVar2.I0 = new ArrayList(10);
        slaVar2.J0 = new ArrayList(10);
        slaVar2.K0 = new ArrayList(10);
        slaVar2.P0 = new sha(slaVar2, (byte) 14);
        slaVar2.Q0 = new ArrayList();
        slaVar2.W0 = new Paint();
        slaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        slaVar2.n1 = false;
        slaVar2.o1 = false;
        slaVar2.p1 = new int[]{3, 3};
        slaVar2.u1 = new zia(slaVar2);
        slaVar2.v1 = -5.0f;
        slaVar2.w1 = new hla[9];
        slaVar2.M1 = new on(null);
        slaVar2.S1 = new SparseArray();
        slaVar2.V1 = -1;
        slaVar2.W1 = new wja(slaVar2);
        slaVar2.Y1 = 0.0f;
        slaVar2.g2 = Integer.MAX_VALUE;
        slaVar2.j2 = new RectF();
        slaVar2.l2 = -1;
        slaVar2.m2 = new HashMap();
        slaVar2.n2 = new HashMap();
        slaVar2.q2 = true;
        l05 l05Var = new l05();
        slaVar2.J1 = l05Var;
        l05Var.a(slaVar2.c0(pqb.d6));
        ll0 ll0Var3 = ll0Var == null ? new ll0(l05Var, l05Var, l05Var) : ll0Var;
        slaVar2.F = i4;
        slaVar2.I1 = kqbVar2;
        pl4 pl4Var = new pl4(context, null);
        slaVar2.E = pl4Var;
        pl4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        slaVar2.x1 = klaVar;
        slaVar2.G1 = hkaVar;
        int[] iArr = klaVar.c;
        long j2 = klaVar.s;
        slaVar2.G = j2;
        int i11 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i11 == 0 ? i : 0, iArr[7], iArr[8]};
        slaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                slaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                slaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || slaVar2.s0()))) {
                slaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                slaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i12 = iArr2[1];
                    i6 = -1;
                    if (i12 == -1 || i12 > 0) {
                        slaVar2.b1 = 1;
                    }
                } else {
                    i6 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                    slaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                    slaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                    slaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                    slaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || slaVar2.s0())) {
                    slaVar2.b1 = slaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i13 = -1;
                    if (i2 != -1 && i11 == 0) {
                        slaVar2.b1 = i2;
                    } else {
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = slaVar2.a1;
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
                        slaVar2.b1 = i14;
                    }
                } else {
                    slaVar2.b1 = 14;
                }
            }
        } else {
            slaVar2.b1 = i2;
        }
        slaVar2.T0(i2);
        slaVar2.g1 = chatFull2;
        slaVar2.h1 = userFull;
        if (chatFull2 != null) {
            slaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        slaVar2.m1 = j3;
        int i16 = 0;
        while (true) {
            hla[] hlaVarArr = slaVar2.w1;
            if (i16 >= hlaVarArr.length) {
                break;
            }
            hlaVarArr[i16] = new hla();
            slaVar2.w1[i16].j[0] = fg3.B(slaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            slaVar2.w1[i16].j[1] = Integer.MAX_VALUE;
            slaVar2.J(i16);
            if (slaVar2.f1 != 0 && slaVar2.g1 != null && slaVar2.w1[i16].b[1].size() == 0) {
                hla hlaVar = slaVar2.w1[i16];
                hlaVar.j[1] = slaVar2.g1.migrated_from_max_id;
                hlaVar.i[1] = false;
            }
            i16++;
        }
        slaVar2.y1 = eVar;
        slaVar2.H = eVar.getActionBar();
        slaVar2.I = eVar.getSimpleActionBar();
        slaVar2.p1[0] = slaVar2.Z0() <= 0 ? kha.p1 : slaVar2.Z0();
        slaVar2.p1[1] = slaVar2.Z0() <= 0 ? kha.q1 : slaVar2.Z0();
        ep7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar = new hba(notificationCenter, slaVar2);
        hbaVar.b(ep7.V);
        hbaVar.b(ep7.v);
        hbaVar.b(1);
        hbaVar.b(ep7.J);
        hbaVar.b(ep7.f2);
        hbaVar.b(ep7.g2);
        hbaVar.b(ep7.h2);
        hbaVar.b(ep7.A5);
        hbaVar.b(ep7.y5);
        hbaVar.b(ep7.h3);
        hbaVar.b(ep7.i3);
        hbaVar.b(ep7.r);
        hbaVar.b(ep7.I3);
        hbaVar.b(ep7.Z3);
        hbaVar.b(ep7.f1);
        slaVar2.K1 = hbaVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i2 == 4) {
                kja kjaVar = new kja(slaVar2, context);
                kjaVar.U.c();
                slaVar2.J0.add(kjaVar);
            }
        }
        slaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        slaVar2.Y0 = false;
        slaVar2.Z0 = null;
        mja mjaVar = slaVar2.M0;
        if (mjaVar != null) {
            mjaVar.g(false);
        }
        slaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(2131232554);
        slaVar2.B0 = drawable;
        nrb.x(slaVar2, drawable, pqb.b7, kqbVar2, PorterDuff.Mode.MULTIPLY);
        pja pjaVar = slaVar2.L0;
        int currentTabId = pjaVar != null ? pjaVar.getCurrentTabId() : i2;
        pja pjaVar2 = new pja(slaVar2, context, slaVar2.I1);
        int i18 = slaVar2.b1;
        if (i18 != -1) {
            pjaVar2.setInitialTabId(i18);
            slaVar2.b1 = -1;
        }
        pjaVar2.c0 = (short) 320;
        int i19 = pqb.wi;
        int i20 = pqb.vi;
        pjaVar2.M = i19;
        pjaVar2.N = i20;
        pjaVar2.updateColors();
        pjaVar2.setUseMinimalWidth(true);
        pjaVar2.setDelegate(new rja(slaVar2));
        slaVar2.L0 = pjaVar2;
        for (int i21 = 1; i21 >= 0; i21--) {
            slaVar2.c1[i21].clear();
        }
        slaVar2.d1 = 0;
        slaVar2.Q0.clear();
        dla dlaVar = slaVar2.U;
        if (dlaVar != null) {
            dlaVar.x.clear();
        }
        if (slaVar2 instanceof pf5) {
            f = 10.0f;
        } else {
            vna vnaVar = slaVar2.I;
            if (vnaVar != null) {
                coa v = vnaVar.v();
                a = v.a(0, 2131232505);
                if (slaVar2.k0() || slaVar2.q0()) {
                    f = 10.0f;
                } else {
                    doa a2 = v.a(0, 2131231250);
                    slaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(sc6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 u = slaVar2.H.u();
                u.addOnLayoutChangeListener(new qja(slaVar2));
                if (slaVar2.m1 == slaVar2.y1.getUserConfig().e() && (slaVar2.y1 instanceof jn6) && slaVar2.q()) {
                    slaVar2.p0 = u.a(11, 2131232505);
                }
                a = u.a(0, 0);
            }
            r7 K = a.M().K(new xja(slaVar2));
            slaVar2.q0 = K;
            mja mjaVar2 = slaVar2.M0;
            K.setSearchFieldHint(sc6.M0((mjaVar2 != null && mjaVar2.a() && slaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(sc6.M0(2131745556, "Search"));
            if (slaVar2.I != null) {
                ((doa) K).Y(false, false);
            } else {
                K.setTranslationY(gl.M(f));
                slaVar2.setSearchItemVisibility(slaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        slaVar2.u0 = imageView;
        imageView.setContentDescription(sc6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(gl.M(f));
        imageView.setVisibility(4);
        if (slaVar2.I != null || slaVar2.k0() || slaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            slaVar2.H.addView(imageView, que.e(48, 56, 85));
            ?? imageView2 = new ImageView(context);
            slaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            nrb.s(imageView2, pqb.y8, kqbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            slaVar2.H.addView((View) imageView2, que.e(48, 56, 85));
        }
        imageView.setOnClickListener(new rha(slaVar2, (byte) 4));
        doa doaVar = slaVar2.J;
        if (doaVar != null) {
            doaVar.setOnClickListener(new rha(slaVar2, (byte) 0));
        }
        r7 r7Var = slaVar2.q0;
        if (r7Var != null && slaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i22 = pqb.G6;
            nrb.X(searchField, i22, kqbVar2);
            nrb.D(searchField, pqb.Jj, kqbVar2);
            nrb.v(searchField, i22, kqbVar2);
        }
        slaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        slaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context);
        slaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        slaVar2.G0 = gd0Var;
        imageView3.setImageDrawable(gd0Var);
        int i23 = pqb.y8;
        gd0Var.a(slaVar2.c0(i23));
        int i24 = pqb.z8;
        nrb.R(imageView3, pqb.e0(slaVar2.c0(i24), 1), null, nrb.M(i24), kqbVar2);
        imageView3.setContentDescription(sc6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        slaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new rha(slaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        slaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(gl.o());
        numberTextView.setTextColor(slaVar2.c0(i23));
        linearLayout.addView(numberTextView, que.m(1.0f, 0, -1, 18, 0, 0));
        slaVar2.Q0.add(numberTextView);
        if (!fg3.B(slaVar2.m1)) {
            if (!slaVar2.s0()) {
                slaVar2.x0 = slaVar2.F(context, 102, 2131232232, sc6.L0(2131754873));
                slaVar2.w0 = slaVar2.F(context, 100, 2131232173, sc6.L0(2131750539));
            }
            r7 F = slaVar2.F(context, 103, 2131232301, sc6.L0(2131746964));
            slaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = slaVar2.F(context, 104, 2131232421, sc6.L0(2131743491));
            slaVar2.z0 = F2;
            F2.setVisibility(8);
            slaVar2.E1();
        }
        slaVar2.o0 = slaVar2.F(context, 101, 2131232116, sc6.M0(2131751555, "Delete"));
        slaVar2.K = new zja(slaVar2, context);
        slaVar2.L = new mla(slaVar2, context);
        slaVar2.N = new fla(slaVar2, context, 1);
        slaVar2.O = new fla(slaVar2, context, 2);
        slaVar2.P = new fla(slaVar2, context, 4);
        slaVar2.Q = new bla(slaVar2, context, slaVar2.y1.getCurrentAccount(), slaVar2.y1.getResourceProvider());
        slaVar2.R = new ika(slaVar2, context);
        slaVar2.j0 = new pka(slaVar2, context, 1);
        slaVar2.k0 = new pka(slaVar2, context, 4);
        slaVar2.l0 = new pka(slaVar2, context, 3);
        slaVar2.m0 = new lka(slaVar2, context);
        slaVar2.S = new gka(slaVar2, context);
        slaVar2.T = new eka(slaVar2, context);
        slaVar2.U = new dla(slaVar2, context);
        slaVar2.V = new ela(slaVar2, context);
        if (!slaVar2.s0() && !slaVar2.h0() && slaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", slaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            aka akaVar = new aka(slaVar2, context, slaVar2.y1.getParentLayout(), bundle);
            slaVar2.W = akaVar;
            long j4 = slaVar2.m1;
            jv1 jv1Var = akaVar.a;
            jv1Var.s4 = j4;
            jv1Var.ob = true;
            akaVar.setClipToOutline(true);
            akaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        fka fkaVar = new fka(slaVar2, context);
        slaVar2.d0 = fkaVar;
        if (slaVar2.G == 0) {
            fkaVar.e = arrayList;
            fkaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        slaVar2.f0 = new cka(slaVar2, context);
        slaVar2.e0 = new mv5(new dka(slaVar2));
        slaVar2.g0 = new pla(slaVar2, context, false);
        slaVar2.h0 = new nia(slaVar2, context);
        slaVar2.i0 = new pla(slaVar2, context, true);
        slaVar2.M = new gla(slaVar2, context);
        boolean l0 = slaVar2.l0();
        e eVar2 = slaVar2.y1;
        if (l0) {
            slaVar2.a0 = new oia(slaVar2, context, eVar2, slaVar2.m1);
            ll0Var2 = ll0Var3;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                slaVar2.t0 = textView;
                textView.setText(sc6.L0(2131745666).toUpperCase());
                textView.setTypeface(gl.o());
                int i25 = pqb.Fi;
                nrb.X(textView, i25, kqbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                nrb.R(textView, pqb.e0(pqb.p1(0.15f, slaVar2.c0(i25)), 3), null, nrb.K(0.15f, i25), kqbVar2);
                textView.setPadding(gl.M(19.0f), 0, gl.M(19.0f), 0);
                ViewGroup viewGroup = slaVar2.I;
                (viewGroup == null ? slaVar2.H : viewGroup).addView(textView, que.e(-2, 56, 85));
                textView.setOnClickListener(new rha(slaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = slaVar2.y1;
                ll0Var2 = ll0Var3;
                i5 = 1;
                pia piaVar = new pia(slaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) slaVar2.y1).a(), kqbVar2, ll0Var2);
                kqbVar2 = kqbVar2;
                slaVar2.b0 = piaVar;
                slaVar2.F1();
                slaVar2.c0 = new tia(slaVar2, context, slaVar2.getStoriesController().A(slaVar2.m1, true), new sia(slaVar2, context, eVar, kqbVar2));
            } else {
                ll0Var2 = ll0Var3;
                i5 = 1;
            }
            z = false;
        }
        slaVar2.setWillNotDraw(z);
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (true) {
            nka[] nkaVarArr = slaVar2.n0;
            if (i28 >= nkaVarArr.length) {
                break;
            }
            if (i28 == 0 && (nkaVar = nkaVarArr[i28]) != null && (viaVar = nkaVar.x) != null) {
                i27 = viaVar.K0();
                if (i27 == slaVar2.n0[i28].x.A() - i5 || (v89Var = (v89) slaVar2.n0[i28].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = v89Var.a.getTop();
                }
            }
            uia uiaVar = new uia(slaVar2, context);
            slaVar2.addView(uiaVar, que.d(-1, -1.0f, 51, 0.0f, slaVar2.I0(), 0.0f, 0.0f));
            if (i28 == i5) {
                uiaVar.setTranslationX(gl.q.x);
            }
            slaVar2.n0[i28] = uiaVar;
            uiaVar.O = kqbVar2;
            via viaVar2 = new via(slaVar2, uiaVar);
            uiaVar.x = viaVar2;
            viaVar2.O = new wia(slaVar2, uiaVar);
            slaVar2.n0[i28].d = new ic3();
            slaVar2.n0[i28].d.n(280L);
            slaVar2.n0[i28].d.o(t43.h);
            nka nkaVar2 = slaVar2.n0[i28];
            nkaVar2.d.m = false;
            xia xiaVar = new xia(slaVar2, context, kqbVar2, uiaVar, viaVar2);
            int i29 = i27;
            nkaVar2.h = xiaVar;
            slaVar2.n0[i28].h.setFastScrollEnabled(1);
            slaVar2.n0[i28].h.setScrollingTouchSlop(1);
            slaVar2.n0[i28].h.setPinnedSectionOffsetY(-gl.M(f2));
            slaVar2.n0[i28].h.setPadding(0, gl.M(54.0f), 0, 0);
            slaVar2.n0[i28].h.setItemAnimator(null);
            slaVar2.n0[i28].h.setClipToPadding(false);
            slaVar2.n0[i28].h.setSectionsType(2);
            slaVar2.n0[i28].h.setLayoutManager(viaVar2);
            nka nkaVar3 = slaVar2.n0[i28];
            int i30 = i26;
            nkaVar3.addView(nkaVar3.h, que.c(-1.0f, -1));
            slaVar2.n0[i28].n = new l99(context);
            nka nkaVar4 = slaVar2.n0[i28];
            mka mkaVar = nkaVar4.n;
            yia yiaVar = new yia(slaVar2);
            nkaVar4.r = yiaVar;
            mkaVar.setLayoutManager(yiaVar);
            nka nkaVar5 = slaVar2.n0[i28];
            nkaVar5.addView(nkaVar5.n, que.c(-1.0f, -1));
            slaVar2.n0[i28].n.setVisibility(8);
            slaVar2.n0[i28].n.i(new aja(uiaVar));
            slaVar2.n0[i28].h.i(new bja(slaVar2, uiaVar));
            slaVar2.n0[i28].h.setOnItemClickListener(new qo1(slaVar2, uiaVar, context, j3, kqbVar, (byte) 1));
            slaVar2.n0[i28].h.setOnScrollListener(new eja(slaVar2, uiaVar, viaVar2));
            slaVar2.n0[i28].h.setOnItemLongClickListener(new fja(slaVar2, uiaVar));
            if (i28 == 0 && i29 != -1) {
                viaVar2.g1(i29, i30);
            }
            nka nkaVar6 = slaVar2.n0[i28];
            nkaVar6.y = new gja(context, nkaVar6.h);
            slaVar2.n0[i28].y.setVisibility(8);
            nka nkaVar7 = slaVar2.n0[i28];
            xia xiaVar2 = nkaVar7.h;
            gja gjaVar = nkaVar7.y;
            FrameLayout.LayoutParams c = que.c(-1.0f, -1);
            f36 f36Var = xiaVar2.c1;
            if (f36Var == null) {
                f36Var = new f36((byte) 17, xiaVar2.getContext(), xiaVar2);
                xiaVar2.c1 = f36Var;
            }
            f36Var.addView(gjaVar, c);
            slaVar2.n0[i28].s = new hja(slaVar2, context, uiaVar);
            hja hjaVar = slaVar2.n0[i28].s;
            hjaVar.x = false;
            hjaVar.setClipToOutline(true);
            slaVar2.n0[i28].s.setOutlineProvider(new ViewOutlineProvider());
            if (i28 != 0) {
                slaVar2.n0[i28].setVisibility(8);
            }
            nka nkaVar8 = slaVar2.n0[i28];
            nkaVar8.w = new jja(slaVar2, context, nkaVar8.s);
            slaVar2.n0[i28].w.d(8, false);
            slaVar2.n0[i28].w.setAnimateLayoutChange(true);
            nka nkaVar9 = slaVar2.n0[i28];
            nkaVar9.addView(nkaVar9.w, que.c(-1.0f, -1));
            slaVar2.n0[i28].w.setOnTouchListener(new e02((byte) 25));
            slaVar2.n0[i28].w.e(true, false);
            slaVar2.n0[i28].w.d.setText(sc6.M0(2131747890, "NoResult"));
            slaVar2.n0[i28].w.f.setVisibility(8);
            slaVar2.n0[i28].w.e.setText(sc6.L0(2131745527));
            slaVar2.n0[i28].w.f.setVisibility(8);
            nka nkaVar10 = slaVar2.n0[i28];
            nkaVar10.w.addView(nkaVar10.s, que.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            nka nkaVar11 = slaVar2.n0[i28];
            nkaVar11.h.setEmptyView(nkaVar11.w);
            slaVar2.n0[i28].h.s1(0, true);
            nka[] nkaVarArr2 = slaVar2.n0;
            nka nkaVar12 = nkaVarArr2[i28];
            nkaVar12.E = new lx6(nkaVar12.h, nkaVarArr2[i28].x);
            i28++;
            kqbVar2 = kqbVar;
            i27 = i29;
            i26 = i30;
            i5 = 1;
            j3 = j;
        }
        View view = slaVar2.c0;
        if (view != null) {
            slaVar2.addView(view, que.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        fl1 fl1Var = new fl1(context);
        slaVar2.N0 = fl1Var;
        fl1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        fl1Var.setAlpha(0.0f);
        int i31 = pqb.nd;
        int i32 = pqb.be;
        fl1Var.U0 = i31;
        fl1Var.V0 = i32;
        fl1Var.setTranslationY(-gl.M(48.0f));
        slaVar2.addView(fl1Var, que.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (nka nkaVar13 : slaVar2.n0) {
            s89 fastScroll = nkaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(ll0Var2, slaVar2.I != null ? awd.l(kqbVar) : awd.n(kqbVar));
            }
        }
        if (slaVar2.H()) {
            r14 = 0;
            slaVar = slaVar2;
        } else {
            ol0 l = slaVar2.I != null ? awd.l(kqbVar) : awd.n(kqbVar);
            gk3 gk3Var = new gk3(context);
            slaVar2.S0 = gk3Var;
            int M = gl.M(11.0f);
            int i33 = w2;
            gk3Var.setPadding(M, i33, gl.M(11.0f), i33);
            jl0 b = ll0Var2.b(gk3Var, l);
            b.s(gl.M(24.0f));
            b.r(gl.M(7.0f));
            gk3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            slaVar2.T0 = frameLayout;
            gk3Var.addView(frameLayout);
            gk3Var.j(frameLayout, true, false);
            gk3Var.setOnAnimatedHeightChangedListener(new sha(slaVar2, (byte) 0));
            lja ljaVar = new lja(slaVar2, context, eVar, this, kqbVar);
            slaVar2.U0 = ljaVar;
            frameLayout.addView(ljaVar);
            gk3Var.setCallFragmentContextView(ljaVar);
            slaVar2.addView(gk3Var, que.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            ljaVar.setDelegate(new tha(slaVar2));
            jl0 b2 = ll0Var2.b(slaVar2.L0, l);
            km8.r(b2, gl.M(18.0f), 6.666f);
            slaVar2.L0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
            slaVar2.L0.setClipToPadding(false);
            slaVar2.L0.setBackground(null);
            slaVar2.L0.setBlurredBackground(b2);
            slaVar2.L0.setOpen(false);
            slaVar2.addView(slaVar2.L0, que.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = slaVar2.getContext();
            e eVar4 = slaVar2.y1;
            mja mjaVar3 = new mja(slaVar2, context2, eVar4, eVar4.getCurrentAccount(), slaVar2.h0() ? 0L : slaVar2.m1, kqbVar);
            sla slaVar3 = slaVar2;
            slaVar3.M0 = mjaVar3;
            mjaVar3.d(ll0Var2, l);
            mjaVar3.setShown(0.0f);
            slaVar3.addView(mjaVar3, que.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (slaVar3.I == null) {
                jl0 b3 = ll0Var2.b(slaVar3.E0, l);
                km8.r(b3, gl.M(18.0f), 6.666f);
                slaVar3.E0.setBackground(b3);
                z2 = false;
                slaVar3.E0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                slaVar3.addView(slaVar3.E0, que.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            slaVar3.n();
            slaVar = slaVar3;
            r14 = z2;
        }
        slaVar.N1(r14);
        slaVar.z1(r14);
        slaVar.B(r14, r14);
        if (slaVar.a1[r14] >= 0) {
            slaVar.G0(r14);
        }
        tia tiaVar = slaVar.c0;
        if (tiaVar == null || i3 <= 0) {
            return;
        }
        tiaVar.setInitialTabId(i3);
    }

    public static bi G(int i, long j, kqb kqbVar, Context context) {
        bi biVar = new bi(context, kqbVar);
        ImageView imageView = (ImageView) biVar.d;
        TextView textView = (TextView) biVar.c;
        if (i == 0) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747919, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747921, null));
            return biVar;
        } else if (i == 1) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747880, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747881, null));
            return biVar;
        } else if (i == 2) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747875, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747876, null));
            return biVar;
        } else if (i == 3) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747877, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747878, null));
            return biVar;
        } else if (i == 4) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747882, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747883, null));
            return biVar;
        } else if (i == 5) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747879, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747931, null));
            return biVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(sc6.M0(2131747929, null));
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
        if (view instanceof vla) {
            return ((vla) view).getMessageId();
        }
        if (view instanceof mha) {
            return ((mha) view).getMessage().e1();
        }
        if (view instanceof iha) {
            return ((iha) view).getMessage().e1();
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

    public static s8b b(sla slaVar) {
        return slaVar.getStoriesController();
    }

    public long getPlaylistTopicId() {
        if (fd2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    public s8b getStoriesController() {
        return ce7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void m1(nka nkaVar, hla[] hlaVarArr, boolean z) {
        x9a x9aVar;
        if (z) {
            if (kha.r1 > 0 && nkaVar.G == null && !nkaVar.I && nkaVar.h.getFastScroll() != null && nkaVar.h.getFastScroll().b0 && nkaVar.h.getFastScroll().getVisibility() == 0 && hlaVarArr[0].e() >= 50) {
                int i = kha.r1;
                int i2 = i - 1;
                if (i != i2) {
                    kha.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", kha.r1).apply();
                }
                nkaVar.I = true;
                Context context = nkaVar.getContext();
                ot8 ot8Var = new ot8(context, (byte) 7);
                TextView textView = new TextView(context);
                me4.u(14.0f, 2131745128, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = pqb.gg;
                nrb.X(textView, i3, null);
                int M = gl.M(6.0f);
                int i4 = pqb.hg;
                ShapeDrawable b0 = pqb.b0(M, pqb.w0(null, i4, false));
                jrb M2 = nrb.M(i4);
                ot8Var.setBackground(b0);
                nrb.j(ot8Var, b0, M2, null, null);
                ot8Var.addView(textView, que.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(en2.o(pqb.w0(null, i3, false), 76));
                paint2.setColor(pqb.w0(null, i3, false));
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
                ot8Var.addView((View) view, que.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                nkaVar.G = ot8Var;
                nkaVar.addView(ot8Var, que.c(-2.0f, -2));
                nkaVar.G.setAlpha(0.0f);
                nkaVar.G.setScaleX(0.8f);
                nkaVar.G.setScaleY(0.8f);
                nkaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                nkaVar.invalidate();
                x9a x9aVar2 = new x9a(nkaVar, ot8Var, (byte) 6);
                nkaVar.H = x9aVar2;
                gl.e3(x9aVar2, 4000L);
            }
        } else if (nkaVar.G != null && (x9aVar = nkaVar.H) != null) {
            gl.r(x9aVar);
            nkaVar.H.run();
            nkaVar.H = null;
            nkaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        vna vnaVar = this.I;
        if (vnaVar != null) {
            vnaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(mka mkaVar) {
        if (this.c2 && mkaVar != null) {
            mkaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mkaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.e2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.f2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.f2;
                    mkaVar.setLayoutParams(marginLayoutParams);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sla.A(android.view.MotionEvent):boolean");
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
                ((doa) r7Var).Y(z4, z);
            }
            doa doaVar = this.J;
            if (doaVar != null) {
                if (z3 && q() && !k0() && f0(closestTab)) {
                    z5 = true;
                }
                doaVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        i59 i59Var = new i59(this, i, storyItem, (byte) 7);
        s8b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        e31.b0(this.y1).K(2131623980, gl.T2(sc6.G(1, "StoryRemovedFromAlbumTitle", str)), sc6.M0(2131743532, null), i59Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(pqb.y8);
                int c02 = c0(pqb.z8);
                if (c0 != this.r2 || c02 != this.s2) {
                    this.r2 = c0;
                    this.s2 = c02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(c0);
                            if (r7Var.getBackground() != null) {
                                pqb.F1(r7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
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
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[0];
        if (nkaVar != null && nkaVarArr[1] != null) {
            float f2 = 0.0f;
            tia tiaVar = this.c0;
            if (tiaVar != null) {
                if (j0(nkaVar.F) && nkaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (nkaVarArr[1].getVisibility() == 0) {
                    if (j0(nkaVarArr[1].F) && nkaVarArr[1].F != 9) {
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
                        measuredWidth = nkaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    tiaVar.setTranslationX(measuredWidth);
                } else {
                    tiaVar.setTranslationX(nkaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(tiaVar.getTranslationX()) / tiaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < nkaVarArr.length; i++) {
                    if (nkaVarArr[i].getVisibility() == 0) {
                        xia xiaVar = nkaVarArr[i].h;
                        if (xiaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = xiaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - xiaVar.getPaddingTop();
                        } else if (xiaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -gl.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (nkaVarArr[i].getTranslationX() / nkaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / gl.O(48.0f)));
                float S1 = gl.S1(0.9f, 1.0f, l);
                tiaVar.setAlpha(l);
                tiaVar.setScaleX(S1);
                tiaVar.setScaleY(S1);
                tiaVar.setTranslationY(this.O1 + f3);
                f2 = abs;
            }
            gk3 gk3Var = this.S0;
            if (gk3Var != null) {
                gk3Var.setTranslationY(this.O1);
            }
            if (this.Y1 != f2) {
                this.Y1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        e31.b0(this.y1).G(2131623980, 5000, sc6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new sha(this, (byte) 12));
            return;
        }
        zja zjaVar = this.K;
        if (zjaVar != null) {
            zjaVar.f();
        }
        fla flaVar = this.N;
        if (flaVar != null) {
            flaVar.f();
        }
        fla flaVar2 = this.O;
        if (flaVar2 != null) {
            flaVar2.f();
        }
        gla glaVar = this.M;
        if (glaVar != null) {
            glaVar.X(false);
        }
        fla flaVar3 = this.P;
        if (flaVar3 != null) {
            flaVar3.f();
        }
        bla blaVar = this.Q;
        if (blaVar != null) {
            blaVar.f();
        }
        ika ikaVar = this.R;
        if (ikaVar != null) {
            ikaVar.f();
        }
        cka ckaVar = this.f0;
        if (ckaVar != null) {
            ckaVar.f();
        }
        for (rla rlaVar : this.m2.values()) {
            rlaVar.c.f();
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sla.D():boolean");
    }

    public final void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(nka nkaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (nkaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        s89 fastScroll = nkaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = nkaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            nkaVar.c.cancel();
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
                nkaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new dg4(fastScroll));
            nkaVar.c = ofFloat2;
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
        oia oiaVar = this.a0;
        if (oiaVar != null) {
            oiaVar.h();
            oiaVar.j();
        }
        l1(false);
        J1(z);
        dla dlaVar = this.U;
        if (dlaVar != null) {
            dlaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        h8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ce7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((m8b) A.h.remove(c)).a;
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
                int i = pqb.z8;
                hf0 f0 = pqb.f0(c0(i), 5, -1);
                jrb M = nrb.M(i);
                r7Var.setBackground(f0);
                nrb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        vna vnaVar = this.I;
        if (vnaVar != null) {
            r7Var = vnaVar.r().a(i, i2);
        } else {
            int i3 = pqb.z8;
            int c0 = c0(i3);
            int i4 = pqb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            m49 iconView = r7Var2.getIconView();
            kqb kqbVar = this.I1;
            if (iconView != null) {
                nrb.s(r7Var2.getIconView(), i4, kqbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                jrb M = nrb.M(i3);
                r7Var2.setBackground(background);
                nrb.j(r7Var2, background, null, M, kqbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new hb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        h8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((m8b) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ce7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        int i;
        pia piaVar = this.b0;
        if (piaVar != null) {
            int M = gl.M(48.0f) + this.d2;
            gk3 gk3Var = this.S0;
            if (gk3Var != null) {
                i = (int) gk3Var.c(gl.M(7.0f));
            } else {
                i = 0;
            }
            piaVar.setPaddingTop(M + i);
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !q0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = t2[i2];
                hla[] hlaVarArr = this.w1;
                if (!hlaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!fg3.B(j2)) {
                        hlaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = hlaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new qo6(this, hlaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        pia piaVar;
        tia tiaVar;
        boolean z2 = true;
        B(true, true);
        m49 m49Var = this.v0;
        if (m49Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((piaVar = this.b0) == null || !piaVar.g()) && ((tiaVar = this.c0) == null || !tiaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        m49Var.setAlpha(f);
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
        return this instanceof pf5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        hla[] hlaVarArr = this.w1;
        if (i == 0) {
            byte b = hlaVarArr[0].q;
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
        hlaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, hlaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), hlaVarArr[i].p, null, null);
    }

    public final void H1(nka nkaVar) {
        boolean z;
        boolean f1 = nkaVar.h.f1();
        if (f1) {
            nkaVar.h.setSectionsDrawBackground(this.c2);
        }
        if (this.c2 && !f1 && nkaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        nkaVar.setDrawPageBackground(z);
        if (nkaVar.F == 15) {
            Drawable drawable = nkaVar.P;
            if (drawable == null) {
                drawable = nkaVar.getBackground();
            }
            Drawable d = ro8.d(drawable, this.y1.getCurrentAccount(), this.m1, pqb.I.o());
            if (!this.c2) {
                nkaVar.setWallpaper(null);
                nkaVar.setBackground(d);
                nkaVar.setOutlineProvider(new xi((byte) 17));
                nkaVar.setClipToOutline(true);
                return;
            }
            nkaVar.setBackground(null);
            nkaVar.setClipToOutline(false);
            nkaVar.setWallpaper(d);
            return;
        }
        nkaVar.setClipToOutline(false);
        nkaVar.setBackground(null);
        nkaVar.setWallpaper(null);
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        nka[] nkaVarArr = this.n0;
        motionEvent.offsetLocation(x - nkaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - nkaVarArr[0].getY()) - nkaVarArr[0].h.getFastScroll().getY());
        return nkaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(nka nkaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = nkaVar.F;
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
        FrameLayout.LayoutParams d = que.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(nkaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = nkaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        nkaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        hla[] hlaVarArr = this.x1.n;
        if (hlaVarArr == null) {
            return false;
        }
        hla[] hlaVarArr2 = this.w1;
        if (i == 0) {
            hla hlaVar = hlaVarArr2[i];
            if (!hlaVar.h) {
                int[] iArr = hlaVar.f;
                int[] iArr2 = hlaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = hlaVarArr2[i].f;
            int[] iArr4 = hlaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        hlaVarArr2[i].a.addAll(hlaVarArr[i].a);
        hlaVarArr2[i].c.addAll(hlaVarArr[i].c);
        for (Map.Entry entry : hlaVarArr[i].d.entrySet()) {
            hlaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            hlaVarArr2[i].b[i2] = hlaVarArr[i].b[i2].clone();
            hla hlaVar2 = hlaVarArr2[i];
            int[] iArr5 = hlaVar2.j;
            hla hlaVar3 = hlaVarArr[i];
            iArr5[i2] = hlaVar3.j[i2];
            hlaVar2.i[i2] = hlaVar3.i[i2];
        }
        hlaVarArr2[i].e.addAll(hlaVarArr[i].e);
        return !hlaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i < nkaVarArr.length) {
                int childCount = nkaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = nkaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof mha) {
                        ((mha) childAt).b(false, z);
                    } else if (childAt instanceof vla) {
                        ((vla) childAt).i(false, z);
                    } else if (childAt instanceof pha) {
                        ((pha) childAt).f(false, z);
                    } else if (childAt instanceof iha) {
                        ((iha) childAt).e(false, z);
                    } else if (childAt instanceof ex2) {
                        ((ex2) childAt).c(false, z);
                    } else if (childAt instanceof xf3) {
                        ((xf3) childAt).d0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean K(int i, rka rkaVar) {
        final ?? r14;
        rka rkaVar2;
        rka rkaVar3;
        boolean z;
        boolean z2;
        l8b l8bVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        oia oiaVar;
        oia oiaVar2;
        ?? r11;
        byte b;
        int i2;
        nza nzaVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        rka rkaVar4;
        a8 a8Var2;
        a8 a8Var3;
        rla u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ce7 s1 = ce7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i3 = u1.b;
            rkaVar.Z(2131231770, new wha(this, i3, (byte) 0), sc6.M0(2131744447, null), false, true);
            g(rkaVar, eVar, this.m1, i3);
            rkaVar.Z(2131232800, new wha(this, i3, (byte) 2), sc6.M0(2131744439, null), false, true);
            rkaVar.Z(2131232116, new wha(this, i3, (byte) 3), sc6.M0(2131744445, null), true, true);
            rkaVar.H();
            h(rkaVar);
            return true;
        }
        if (i == 14) {
            pia piaVar = this.b0;
            if (piaVar != null) {
                gw8 currentPage = piaVar.getCurrentPage();
                if (currentPage == null) {
                    nzaVar = null;
                } else {
                    nzaVar = currentPage.e;
                }
                if (nzaVar != null) {
                    long j2 = piaVar.c;
                    int i4 = piaVar.b;
                    if (j2 == pdc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = fd2.w(5, ce7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!nzaVar.c) {
                        str = 0;
                        a8Var = rkaVar.Z(2131231897, new x9a(nzaVar, runnableArr, (byte) 7), sc6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (piaVar.b()) {
                        rkaVar.Z(2131231832, new sha(this, (byte) 10), sc6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (piaVar.e.h()) {
                        if (nzaVar.i().isEmpty() && !currentPage.d) {
                            rkaVar4 = rkaVar;
                        } else {
                            rkaVar.Z(2131232800, new sha(this, (byte) 11), sc6.M0(2131749983, str), false, true);
                            rkaVar4 = rkaVar;
                        }
                        z3 = true;
                    } else {
                        rkaVar4 = rkaVar;
                    }
                    if (z3) {
                        rkaVar4.H();
                    }
                    a8 K = rkaVar4.K(sc6.M0(2131750146, str));
                    a8 K2 = rkaVar4.K(sc6.M0(2131750150, str));
                    a8 K3 = rkaVar4.K(sc6.M0(2131750145, str));
                    a8 K4 = rkaVar4.K(sc6.M0(2131750147, str));
                    if (w) {
                        rkaVar4.H();
                        a8 K5 = rkaVar4.K(sc6.M0(2131750152, str));
                        a8Var3 = rkaVar4.K(sc6.M0(2131750151, str));
                        a8Var2 = K5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    nza nzaVar2 = nzaVar;
                    q4a q4aVar = new q4a(a8Var, nzaVar2, K, K2, K3, K4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = q4aVar;
                    q4aVar.run();
                    kw8.j(K, nzaVar2, runnableArr[0], 1);
                    kw8.j(K2, nzaVar2, runnableArr[0], 2);
                    kw8.j(K3, nzaVar2, runnableArr[0], 4);
                    kw8.j(K4, nzaVar2, runnableArr[0], 8);
                    if (w) {
                        kw8.j(a8Var4, nzaVar2, runnableArr[0], 256);
                        kw8.j(a8Var5, nzaVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (oiaVar = this.a0) != null) {
            int itemsCount = oiaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().l4.A2.f()) {
                r11 = 0;
                oiaVar2 = oiaVar;
                b = 5;
                rkaVar.Z(2131232052, new sha(this, (byte) 3), sc6.M0(2131746436, null), false, true);
            } else {
                oiaVar2 = oiaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !oiaVar2.d()) {
                rkaVar.Z(2131232800, new sha(this, (byte) 4), sc6.M0(2131746409, r11), false, true);
            }
            if (itemsCount > 0) {
                if (oiaVar2.d()) {
                    i2 = 2131746407;
                } else {
                    i2 = 2131746408;
                }
                rkaVar.Z(2131232365, new sha(this, b), sc6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(oiaVar2.getCurrentLang())) {
                rkaVar.Z(2131232116, new sha(this, (byte) 6), sc6.a0(r11, r11, 2131746410, i6c.K0(oiaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            rkaVar.Z(2131232121, new sha(this, (byte) 7), sc6.M0(2131745584, null), false, true);
            rkaVar.H();
            rkaVar.Z(2131232191, new sha(this, (byte) 8), sc6.M0(2131754383, null), false, true);
            rkaVar.Z(2131232116, new sha(this, (byte) 9), sc6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || t0(i)) && h) {
                r14 = 1;
                rkaVar2 = rkaVar;
                rkaVar2.Z(2131231772, new sha(this, (byte) 1), sc6.M0(2131744456, null), false, true);
                rkaVar2.H();
            } else {
                rkaVar2 = rkaVar;
                r14 = 1;
            }
            h(rkaVar2);
            if (!fg3.B(j)) {
                if (X1 == null || !X1.bot) {
                    rkaVar2.Z(2131232085, new wha(this, i, r14), sc6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !s0() && (M0 = ce7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        rkaVar3 = rkaVar;
                        rkaVar3.Z(2131232059, new sha(this, (byte) 2), sc6.M0(2131747529, null), false, true);
                    } else {
                        rkaVar3 = rkaVar;
                    }
                    hla[] hlaVarArr = this.w1;
                    if (!j0) {
                        hla hlaVar = hlaVarArr[0];
                        if (!hlaVar.w || !hlaVar.v) {
                            boolean[] zArr = hlaVar.i;
                            if (zArr[0] && zArr[r14] && hlaVar.l) {
                                return r14;
                            }
                        }
                    }
                    rkaVar3.H();
                    final a8 K6 = rkaVar3.K(sc6.M0(2131748399, null));
                    final a8 K7 = rkaVar3.K(sc6.M0(2131748398, null));
                    if (j0) {
                        final pla v1 = v1(i);
                        if (v1 != null && (l8bVar = v1.s) != null) {
                            K6.setChecked(l8bVar.n);
                            K7.setChecked(v1.s.o);
                        }
                        K6.setOnClickListener(new View.OnClickListener(this) {
                            public final sla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final pla plaVar = v1;
                                final a8 a8Var6 = K7;
                                final a8 a8Var7 = K6;
                                sla slaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                pla plaVar2 = plaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                pla plaVar2 = plaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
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
                        K7.setOnClickListener(new View.OnClickListener(this) {
                            public final sla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final pla plaVar = v1;
                                final a8 a8Var6 = K6;
                                final a8 a8Var7 = K7;
                                sla slaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                pla plaVar2 = plaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                pla plaVar2 = plaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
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
                        return r14;
                    }
                    byte b2 = hlaVarArr[0].q;
                    if (b2 != 0 && b2 != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    K6.setChecked(z);
                    byte b3 = hlaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r14;
                    }
                    K7.setChecked(z2);
                    K6.setOnClickListener(new View.OnClickListener(this) {
                        public final sla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = K7;
                            final a8 a8Var7 = K6;
                            final sla slaVar = this.b;
                            switch (b4) {
                                case 0:
                                    slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            sla slaVar2 = slaVar;
                                            switch (b5) {
                                                case 0:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    slaVar2.x();
                                                    return;
                                                default:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    slaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            sla slaVar2 = slaVar;
                                            switch (b5) {
                                                case 0:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    slaVar2.x();
                                                    return;
                                                default:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    slaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    K7.setOnClickListener(new View.OnClickListener(this) {
                        public final sla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r14;
                            final a8 a8Var6 = K6;
                            final a8 a8Var7 = K7;
                            final sla slaVar = this.b;
                            switch (b4) {
                                case 0:
                                    slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            sla slaVar2 = slaVar;
                                            switch (b5) {
                                                case 0:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    slaVar2.x();
                                                    return;
                                                default:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    slaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    slaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            sla slaVar2 = slaVar;
                                            switch (b5) {
                                                case 0:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    slaVar2.x();
                                                    return;
                                                default:
                                                    slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    slaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r14;
                }
                return r14;
            }
            return r14;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        float f2 = 0.0f;
        if (nkaVar != null && nkaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        nka nkaVar2 = nkaVarArr[0];
        if (nkaVar2 != null && nkaVar2.F == 11) {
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

    public final void L(int i, l99 l99Var, boolean z) {
        ska skaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((a66) l99Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((ska) arrayList.get(i2)).b) {
                        skaVar = (ska) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    skaVar = null;
                    break;
                }
            }
            if (skaVar == null) {
                skaVar = (ska) b00.g(1, arrayList);
            }
            if (skaVar != null) {
                v0(i, skaVar.d, skaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        l8b l8bVar;
        l8b l8bVar2;
        this.K1.a();
        cka ckaVar = this.f0;
        if (ckaVar != null && (l8bVar2 = ckaVar.s) != null && l8bVar2 != null) {
            l8bVar2.z(ckaVar.w);
        }
        nia niaVar = this.h0;
        if (niaVar != null && (l8bVar = niaVar.s) != null && l8bVar != null) {
            l8bVar.z(niaVar.w);
        }
        for (rla rlaVar : this.m2.values()) {
            qla qlaVar = rlaVar.c;
            l8b l8bVar3 = qlaVar.s;
            if (l8bVar3 != null && l8bVar3 != null) {
                l8bVar3.z(qlaVar.w);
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
        nka nkaVar = this.n0[1];
        if (nkaVar == null || nkaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new q58((byte) 12, this, z)).setDuration(420L).setInterpolator(t43.h).start();
    }

    public final void M() {
        nka[] nkaVarArr;
        nka nkaVar;
        boolean z;
        int i;
        r99 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                nkaVarArr = this.n0;
                if (i2 < nkaVarArr.length) {
                    nkaVar = nkaVarArr[i2];
                    if (nkaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    nkaVar = null;
                    break;
                }
            }
            if (nkaVar != null) {
                boolean j0 = j0(nkaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                hla[] hlaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[j0 ? 1 : 0] = i4;
                    if (!j0) {
                        kha.A(i4);
                    } else if (W(nkaVar.F) >= 5) {
                        kha.E(this.t1);
                    }
                    for (int i5 = 0; i5 < nkaVarArr.length; i5++) {
                        nka nkaVar2 = nkaVarArr[i5];
                        if (nkaVar2 != null && nkaVar2.h != null && (((i = nkaVar2.F) == 0 || j0(i)) && (adapter = nkaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                hlaVarArr[0].g(false);
                            }
                            nkaVarArr[i5].n.setVisibility(8);
                            nkaVarArr[i5].x.x1(iArr[j0 ? 1 : 0]);
                            nkaVarArr[i5].h.c0();
                            nkaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                gl.W3(nkaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < nkaVarArr.length; i6++) {
                            nka nkaVar3 = nkaVarArr[i6];
                            if (nkaVar3.F == this.s1) {
                                View m = nkaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                nka nkaVar4 = nkaVarArr[i6];
                                nkaVar4.x.g1(this.s, (-nkaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    e1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        hlaVarArr[0].g(false);
                    }
                    nkaVar.n.setVisibility(8);
                    nkaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new oja(this, nkaVar, (byte) 0));
                    ofFloat.addListener(new hq1(this, z, j0 ? 1 : 0, nkaVar));
                    ofFloat.setInterpolator(t43.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void M0(int i, View view, y57 y57Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (y57Var != null && !this.r1) {
            tia tiaVar = this.c0;
            if (tiaVar == null || !tiaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                l8b l8bVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || p()) {
                        if (y57.B0(y57Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                            sparseArrayArr[c].remove(y57Var.e1());
                            if (!y57Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(y57Var.e1(), y57Var);
                                if (!y57Var.s(null, false)) {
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
                        if (view instanceof mha) {
                            mha mhaVar = (mha) view;
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z2 = true;
                            }
                            mhaVar.b(z2, true);
                        } else if (view instanceof wla) {
                            wla wlaVar = (wla) view;
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wlaVar.b(0, z, true);
                        } else if (view instanceof pha) {
                            pha phaVar = (pha) view;
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z3 = true;
                            }
                            phaVar.f(z3, true);
                        } else if (view instanceof iha) {
                            iha ihaVar = (iha) view;
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z4 = true;
                            }
                            ihaVar.e(z4, true);
                        } else if (view instanceof ex2) {
                            ex2 ex2Var = (ex2) view;
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z5 = true;
                            }
                            ex2Var.c(z5, true);
                        } else if (view instanceof vla) {
                            vla vlaVar = (vla) view;
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z6 = true;
                            }
                            vlaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    zia ziaVar = this.u1;
                    hla[] hlaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        hla hlaVar = hlaVarArr[i2];
                        int i7 = i - hlaVar.m;
                        if (i7 >= 0 && i7 < hlaVar.a.size()) {
                            PhotoViewer.q0().T1(null, eVar, null);
                            PhotoViewer.q0().n1(hlaVarArr[i2].a, i7, this.m1, this.f1, this.G, ziaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.q0().T1(null, eVar, null);
                            int indexOf = hlaVarArr[i2].a.indexOf(y57Var);
                            if (indexOf < 0) {
                                PhotoViewer.q0().n1(me4.t(y57Var), 0, 0L, 0L, 0L, ziaVar);
                            } else {
                                PhotoViewer.q0().n1(hlaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, ziaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof mha) {
                                mha mhaVar2 = (mha) view;
                                TLRPC.Document F0 = y57Var.F0();
                                if (mhaVar2.H) {
                                    if (y57Var.x()) {
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        int indexOf2 = hlaVarArr[i2].a.indexOf(y57Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.q0().n1(me4.t(y57Var), 0, 0L, 0L, 0L, ziaVar);
                                            return;
                                        }
                                        PhotoViewer.q0().n1(hlaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, ziaVar);
                                        return;
                                    }
                                    gl.r2(y57Var, eVar.getParentActivity(), eVar);
                                } else if (!mhaVar2.G) {
                                    y57 message = mhaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Y(F0, message, 0, 0);
                                    mhaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    mhaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (y57.n1(y57Var.k) != null) {
                                    webPage = y57.n1(y57Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var) == null) {
                                            eVar.createArticleViewer(false).L(y57Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        rv3.J0(eVar, y57Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((pha) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    Y0(str);
                                }
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                        } else if (j0(i2)) {
                            pla v1 = v1(i2);
                            if (v1 != null) {
                                l8bVar = v1.s;
                            }
                            if (l8bVar != null) {
                                cfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int e1 = y57Var.e1();
                                a9b a = a9b.a(this.n0[0].h);
                                a.e = new ud9(l8bVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = gl.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, e1, l8bVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof iha) {
                        ((iha) view).a();
                    }
                }
                E1();
            }
        }
    }

    public final void M1() {
        boolean z;
        int i;
        l8b l8bVar;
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
                    y57 y57Var = (y57) sparseArrayArr[0].valueAt(i3);
                    cka ckaVar = this.f0;
                    if (ckaVar != null && (l8bVar = ckaVar.s) != null && !l8bVar.m(y57Var.e1())) {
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

    public final boolean N0(y57 y57Var, View view, int i, boolean z) {
        tia tiaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        cka ckaVar;
        l8b l8bVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && y57Var != null && ((tiaVar = this.c0) == null || !tiaVar.f)) {
                gl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((t0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof vla) {
                        vla vlaVar = (vla) view;
                        vlaVar.k(vlaVar.r, vlaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = y57Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean t0 = t0(getClosestTab());
                        gv5 L = gv5.L(eVar, view);
                        gv5 M = L.M();
                        M.b(2131231246, sc6.M0(2131753741, null), new xn1(L, (byte) 0), false);
                        M.k();
                        gv5.e(M, getStoriesController().A(j, true), hashSet, true, new hp9(this, storyItem2, L, (byte) 20), new ku0(this, hashSet, storyItem2, L, (byte) 21));
                        L.b(2131231772, sc6.M0(2131744454, null), new b10(L, M, (byte) 11), false);
                        L.k();
                        sla slaVar = this;
                        L.b(2131232365, sc6.M0(2131744438, null), new fia(slaVar, y57Var, view, i, (byte) 0), false);
                        if (t0) {
                            int s1 = slaVar.s1(slaVar.getClosestTab());
                            String v = slaVar.getStoriesController().v(s1, j);
                            L.b(2131232800, sc6.M0(2131744439, null), new wha(slaVar, s1, (byte) 4), false);
                            String M0 = sc6.M0(2131744440, null);
                            fia fiaVar = new fia((byte) 1, s1, v, this, storyItem2);
                            slaVar = this;
                            storyItem = storyItem2;
                            L.b(2131232337, M0, fiaVar, false);
                        } else {
                            storyItem = storyItem2;
                            if (slaVar.getClosestTab() == 8 && (ckaVar = slaVar.f0) != null && (l8bVar = ckaVar.s) != null) {
                                if (l8bVar.m(storyItem.id)) {
                                    L.b(2131231007, sc6.M0(2131744436, null), new Runnable(slaVar) {
                                        public final sla b;

                                        {
                                            this.b = slaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            sla slaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                                    String M02 = sc6.M0(2131751444, null);
                                                    hd hdVar = alertDialog$Builder.a;
                                                    hdVar.S = M02;
                                                    hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                                    alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                                    hdVar.show();
                                                    hdVar.h();
                                                    return;
                                                case 1:
                                                    slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    slaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, sc6.M0(2131744441, null), new Runnable(slaVar) {
                                        public final sla b;

                                        {
                                            this.b = slaVar;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            sla slaVar2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                                    String M02 = sc6.M0(2131751444, null);
                                                    hd hdVar = alertDialog$Builder.a;
                                                    hdVar.S = M02;
                                                    hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                                    alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                                    hdVar.show();
                                                    hdVar.h();
                                                    return;
                                                case 1:
                                                    slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    slaVar2.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, sc6.M0(2131744446, null), new Runnable(slaVar) {
                                public final sla b;

                                {
                                    this.b = slaVar;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    sla slaVar2 = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                            String M02 = sc6.M0(2131751444, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M02;
                                            hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                            alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                            hdVar.show();
                                            hdVar.h();
                                            return;
                                        case 1:
                                            slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            slaVar2.C0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, sc6.M0(2131751555, null), new Runnable(slaVar) {
                            public final sla b;

                            {
                                this.b = slaVar;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                sla slaVar2 = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                        String M02 = sc6.M0(2131751444, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M02;
                                        hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                        hdVar.show();
                                        hdVar.h();
                                        return;
                                    case 1:
                                        slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        slaVar2.C0(storyItem3);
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
                    if (y57.B0(y57Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(y57Var.e1(), y57Var);
                    if (!y57Var.s(null, false)) {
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
                    if (view instanceof mha) {
                        ((mha) view).b(true, true);
                    } else if (view instanceof wla) {
                        ((wla) view).b(i, true, true);
                    } else if (view instanceof pha) {
                        ((pha) view).f(true, true);
                    } else if (view instanceof iha) {
                        ((iha) view).e(true, true);
                    } else if (view instanceof ex2) {
                        ((ex2) view).c(true, true);
                    } else if (view instanceof vla) {
                        ((vla) view).i(true, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sla.N1(boolean):void");
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        oia oiaVar;
        if (!l0()) {
            return sc6.M0(2131752990, null);
        }
        if (z && (oiaVar = this.a0) != null) {
            return oiaVar.getBotPreviewsSubtitle();
        }
        cka ckaVar = this.f0;
        if (ckaVar != null && ckaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < ckaVar.s.i.size(); i3++) {
                y57 y57Var = (y57) ckaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = y57Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (y57.J4(messageMedia.document)) {
                        i2++;
                    } else if (y57Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return sc6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(sc6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(sc6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (!this.r1) {
            nka[] nkaVarArr = this.n0;
            boolean z = false;
            nka nkaVar = nkaVarArr[0];
            if (nkaVar != null) {
                int i = nkaVar.F;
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
                        kha.A(R);
                    } else if (W(nkaVarArr[0].F) >= 5 || t0(nkaVarArr[0].F)) {
                        kha.E(R);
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

    public final nka P(int i) {
        int i2 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i2 < nkaVarArr.length) {
                nka nkaVar = nkaVarArr[i2];
                if (nkaVar != null && nkaVar.F == i) {
                    return nkaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void P0(float f) {
        nka nkaVar;
        int i;
        int i2;
        nka nkaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        nka[] nkaVarArr = this.n0;
        if (i3 != 0 || nkaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                nkaVarArr[0].setTranslationX((-f) * nkaVar2.getMeasuredWidth());
                nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth() - (nkaVarArr[0].getMeasuredWidth() * f));
            } else {
                nkaVarArr[0].setTranslationX(nkaVar.getMeasuredWidth() * f);
                nkaVarArr[1].setTranslationX((nkaVarArr[0].getMeasuredWidth() * f) - nkaVarArr[0].getMeasuredWidth());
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
                nka nkaVar3 = nkaVarArr[0];
                nkaVarArr[0] = nkaVarArr[1];
                nkaVarArr[1] = nkaVar3;
                nkaVar3.setVisibility(8);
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
            nka[] nkaVarArr = this.n0;
            boolean z = false;
            nka nkaVar = nkaVarArr[0];
            if (nkaVar != null) {
                if (!this.n1 || !j0(nkaVar.F)) {
                    int i = nkaVarArr[0].F;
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
                            kha.A(R);
                        } else if (W(nkaVarArr[0].F) >= 5 || t0(nkaVarArr[0].F)) {
                            kha.E(R);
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
        nla nlaVar = this.h0.x;
        if (nlaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            nlaVar.b(z4);
        }
        nla nlaVar2 = this.f0.x;
        if (nlaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            nlaVar2.b(z3);
        }
        for (rla rlaVar : this.m2.values()) {
            qla qlaVar = rlaVar.c;
            if (qlaVar.s != null) {
                nla nlaVar3 = qlaVar.x;
                if (z && getClosestTab() == rlaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nlaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            mja mjaVar = this.M0;
            if (mjaVar != null && mjaVar.a() && getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var.setSearchFieldHint(sc6.M0(i, null));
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
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null && f0(nkaVar.F)) {
            f2 = 0.0f + f;
        }
        nka nkaVar2 = nkaVarArr[0];
        if (nkaVar2 != null && f0(nkaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(int i, long j, e eVar) {
        new v4a(eVar, j, this.p1[1], new iv7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null && p0(nkaVar.F) && nkaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        nka nkaVar2 = nkaVarArr[0];
        if (nkaVar2 != null && p0(nkaVar2.F) && nkaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(int i, long j, e eVar) {
        ij.s0(eVar, sc6.M0(2131751555, null), gl.T2(sc6.a0(null, null, 2131744444, getStoriesController().v(i, j))), sc6.M0(2131751555, null), true, new sb2(this, j, i, (byte) 5));
    }

    public final int W(int i) {
        pla v1;
        l8b l8bVar;
        if (j0(i) && (v1 = v1(i)) != null && (l8bVar = v1.s) != null) {
            return l8bVar.g();
        }
        return 0;
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        kqb resourceProvider = eVar.getResourceProvider();
        kf kfVar = new kf(this, j, i, (byte) 6);
        Pattern pattern = ij.a;
        ij.O(context, eVar, sc6.M0(2131744431, null), sc6.M0(2131744430, null), sc6.M0(2131744429, null), v, 12, sc6.M0(2131745997, null), resourceProvider, kfVar);
    }

    public final int X(int i) {
        float f;
        tia tiaVar = this.c0;
        if (tiaVar != null && (t0(i) || i == 8)) {
            f = tiaVar.getVisibilityFactor() * gl.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void X0(int i, boolean z) {
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr[0].F == i) {
            return;
        }
        nka nkaVar = nkaVarArr[1];
        nkaVar.F = i;
        nkaVar.setVisibility(0);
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
            n01.u(eVar.getParentActivity(), str);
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
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                break;
            }
            nka nkaVar = nkaVarArr[i2];
            if (nkaVar != null) {
                int i4 = nkaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = nkaVarArr[i2].getTranslationX();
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
        cka ckaVar = this.f0;
        if (ckaVar != null && ckaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().l4.x2.f()) {
                b00.v(sc6.G(eVar.getMessagesController().l4.x2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), 2131623982, 36);
                return;
            }
            l8b l8bVar = ckaVar.s;
            int i = l8bVar.c;
            ArrayList arrayList2 = l8bVar.g;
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
            if (arrayList3.size() > ce7.s1(i).l4.x2.f()) {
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
                    l8bVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = ce7.s1(i).j1(l8bVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new gf2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                b00.v(sc6.G(eVar.getMessagesController().l4.x2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), 2131623982, 36);
            } else if (z) {
                e31.b0(eVar).I(2131624055, gl.T2(sc6.G(arrayList.size(), "StoriesPinned", new Object[0])), sc6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                b00.v(sc6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), e31.b0(eVar), 2131624061, 36);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Ci));
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.Ai));
        hashSet.add(Integer.valueOf(pqb.Bi));
        hashSet.add(Integer.valueOf(pqb.K6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.sj));
        hashSet.add(Integer.valueOf(pqb.zi));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.li));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.x7));
        hashSet.add(Integer.valueOf(pqb.t7));
        hashSet.add(Integer.valueOf(pqb.w7));
        hashSet.add(Integer.valueOf(pqb.be));
        hashSet.add(Integer.valueOf(pqb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i2 < nkaVarArr.length) {
                nka nkaVar = nkaVarArr[i2];
                if (nkaVar != null) {
                    int i3 = nkaVar.F;
                    if ((z && i == 8 && t0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(nkaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        nka nkaVar;
        oia oiaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        pja pjaVar = this.L0;
        SparseIntArray sparseIntArray = pjaVar.P;
        int i4 = pjaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        tia tiaVar = this.c0;
        if (tiaVar != null) {
            if (!t0(closestTab) && closestTab != 8) {
                if (t0(i6) || i6 == 8) {
                    i5 = tiaVar.getCurrentAlbumId();
                }
            } else {
                llc llcVar = tiaVar.b;
                SparseIntArray sparseIntArray2 = llcVar.c0;
                int i7 = llcVar.G;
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
                nka[] nkaVarArr = this.n0;
                nka nkaVar2 = nkaVarArr[0];
                if (nkaVar2 != null && nkaVar2.F == 13 && (oiaVar = this.a0) != null) {
                    uq0 uq0Var = oiaVar.n;
                    if (!z) {
                    }
                }
                nka nkaVar3 = nkaVarArr[0];
                pia piaVar = this.b0;
                if (nkaVar3 != null && nkaVar3.F == 14 && piaVar != null) {
                    uq0 uq0Var2 = piaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (nkaVar = nkaVarArr[0]) == null || nkaVar.F != 13) && ((piaVar == null || !piaVar.g()) && (tiaVar == null || !tiaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    pjaVar.setEnabled(false);
                    nka nkaVar4 = nkaVarArr[1];
                    nkaVar4.F = i6;
                    nkaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth());
                    } else {
                        nkaVarArr[1].setTranslationX(-nkaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        kqb kqbVar = this.I1;
        if (kqbVar != null) {
            return kqbVar.h(i);
        }
        return pqb.w0(null, i, false);
    }

    public final boolean d0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final void d1(r99 r99Var) {
        if (r99Var instanceof mla) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (r99Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            bla blaVar = this.Q;
            if (r99Var == blaVar) {
                blaVar.r = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sla.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pja pjaVar = this.L0;
        if (pjaVar != null) {
            canvas.save();
            canvas.translate(pjaVar.getX(), pjaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        lja ljaVar = this.U0;
        if (ljaVar != null) {
            int i = ljaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(ljaVar.getX(), ljaVar.getY());
                ljaVar.setDrawOverlay(true);
                ljaVar.draw(canvas);
                ljaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof nka) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            nka[] nkaVarArr = this.n0;
            float top = nkaVarArr[0].getTop();
            tia tiaVar = this.c0;
            if (tiaVar != null && ((i = nkaVarArr[0].F) == 8 || t0(i))) {
                top -= tiaVar.getVisualHeight();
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
        nka[] nkaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(nkaVarArr[0]), indexOfChild(nkaVarArr[1])) + 1, que.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        y57 y57Var;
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
                if (num.intValue() > 0 && (y57Var = (y57) sparseArrayArr[i].get(num.intValue())) != null && (message = y57Var.k) != null && message.noforwards) {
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
            nka[] nkaVarArr = this.n0;
            if (i2 < nkaVarArr.length) {
                xia xiaVar = nkaVarArr[i2].h;
                if (xiaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < xiaVar.getChildCount(); i5++) {
                        View childAt = xiaVar.getChildAt(i5);
                        if (childAt instanceof vla) {
                            vla vlaVar = (vla) childAt;
                            int messageId = vlaVar.getMessageId();
                            i4 = vlaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof mha) {
                            mha mhaVar = (mha) childAt;
                            int e1 = mhaVar.getMessage().e1();
                            i4 = mhaVar.getTop();
                            i3 = e1;
                        }
                        if (childAt instanceof iha) {
                            iha ihaVar = (iha) childAt;
                            i3 = ihaVar.getMessage().e1();
                            i4 = ihaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = nkaVarArr[i2].F;
                        int i7 = -1;
                        if (j0(i6)) {
                            pla v1 = v1(i6);
                            if (v1 != null && v1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= v1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((y57) v1.s.i.get(i8)).e1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            hla[] hlaVarArr = this.w1;
                            if (i6 < hlaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= hlaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((y57) hlaVarArr[i6].a.get(i9)).e1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = hlaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((a66) xiaVar.getLayoutManager()).g1(i, (-nkaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                nka nkaVar = nkaVarArr[i2];
                                nkaVar.r.g1(i, (-nkaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) sc6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new fn2(2131231151, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131744458, null));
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
        pja pjaVar;
        if (!this.P1 && (pjaVar = this.L0) != null) {
            pjaVar.g(null, i, pjaVar.Q.get(i));
        }
    }

    public final void g(rka rkaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = cec.p(ce7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = fd2.K(ce7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        uv6.u(sb, ce7.s1(eVar.getCurrentAccount()).N2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        rkaVar.Z(2131231764, new hp9(this, sb2, eVar, (byte) 19), sc6.M0(2131744437, null), false, true);
    }

    public final void g0() {
        gl.r(this.P0);
        fl1 fl1Var = this.N0;
        if (fl1Var.getTag() == null) {
            return;
        }
        fl1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(fl1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fl1Var, View.TRANSLATION_Y, (-gl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(t43.g);
        this.O0.addListener(new sja(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        int i2;
        pja pjaVar = this.L0;
        if (pjaVar != null) {
            if (t0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            pjaVar.i(f, i2);
        }
        tia tiaVar = this.c0;
        if (tiaVar != null) {
            llc llcVar = tiaVar.b;
            if (t0(i)) {
                llcVar.g(f, s1(i));
            } else if (i == 8) {
                llcVar.g(f, 0);
            }
        }
    }

    public SparseArray<y57> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        nka nkaVar;
        nka nkaVar2;
        boolean z;
        boolean z2;
        l8b l8bVar;
        l8b l8bVar2;
        float f = 1.0f;
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null && (nkaVar2 = nkaVarArr[1]) != null && nkaVar.w != null && nkaVar2.w != null) {
            int i = nkaVar.F;
            int i2 = nkaVar2.F;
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
                float visibilityFactor = 1.0f - nkaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - nkaVarArr[1].w.getVisibilityFactor();
                pla v1 = v1(nkaVarArr[0].F);
                if (i == 8 || (v1 != null && (l8bVar2 = v1.s) != null && l8bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                pla v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (l8bVar = v12.s) == null || l8bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return gl.S1(visibilityFactor, f, Math.abs(nkaVarArr[0].getTranslationX() / nkaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null && nkaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return nkaVarArr[1].F;
            }
            if (Math.abs(nkaVarArr[1].getTranslationX()) < nkaVarArr[1].getMeasuredWidth() / 2.0f) {
                return nkaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public l99 getCurrentListView() {
        aka akaVar;
        nka nkaVar = this.n0[0];
        int i = nkaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (akaVar = this.W) != null) {
            return akaVar.a.A0;
        }
        return nkaVar.h;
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

    public m49 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        tia tiaVar = this.c0;
        if (tiaVar != null && currentTabId == 8) {
            int currentAlbumId = tiaVar.getCurrentAlbumId();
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
            nka[] nkaVarArr = this.n0;
            if (i < nkaVarArr.length) {
                nka nkaVar = nkaVarArr[i];
                if (nkaVar != null) {
                    f = ((1.0f - Math.abs(nkaVar.getTranslationX() / getWidth())) * nkaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.z6));
        int i = pqb.z8;
        arrayList.add(new prb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new prb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new prb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = pqb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new prb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (orb) null, i2));
        arrayList.add(new prb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (orb) null, pqb.xi));
        pja pjaVar = this.L0;
        arrayList.add(new prb(pjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.wi));
        arrayList.add(new prb(pjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.vi));
        arrayList.add(new prb(pjaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.yi));
        lja ljaVar = this.U0;
        if (ljaVar != null) {
            arrayList.add(new prb(ljaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.v7));
            arrayList.add(new prb(ljaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (orb) null, pqb.u7));
            arrayList.add(new prb(ljaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.y7));
            arrayList.add(new prb(ljaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (orb) null, pqb.A7));
        }
        final int i3 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i3 < nkaVarArr.length) {
                orb orbVar = new orb() {
                    @Override
                    public final void b() {
                        nka[] nkaVarArr2 = sla.this.n0;
                        int i4 = i3;
                        xia xiaVar = nkaVarArr2[i4].h;
                        if (xiaVar != null) {
                            int childCount = xiaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = nkaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof wla) {
                                    wla wlaVar = (wla) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        wlaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof hx8) {
                                    ((hx8) childAt).D(0);
                                } else if (childAt instanceof mdc) {
                                    ((mdc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new prb(nkaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
                arrayList.add(new prb(nkaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i6));
                arrayList.add(new prb(nkaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
                int i4 = pqb.h6;
                arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, i4));
                arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, orbVar, pqb.n6));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.O7));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.P7));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.Q7));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.R7));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.S7));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.T7));
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.U7));
                int i5 = pqb.i7;
                arrayList.add(new prb(nkaVarArr[i3].h, 8192, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i5));
                int i6 = pqb.k7;
                arrayList.add(new prb(nkaVarArr[i3].h, 16384, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i6));
                arrayList.add(new prb(nkaVarArr[i3].h, 8, new Class[]{mha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (orb) null, pqb.qj));
                arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, i4));
                arrayList.add(new prb(nkaVarArr[i3].h, 8192, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i5));
                arrayList.add(new prb(nkaVarArr[i3].h, 16384, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i6));
                arrayList.add(new prb(nkaVarArr[i3].h, 8192, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i5));
                arrayList.add(new prb(nkaVarArr[i3].h, 16384, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i6));
                arrayList.add(new prb(nkaVarArr[i3].h, 8192, new Class[]{wla.class}, (Paint) null, (Drawable[]) null, orbVar, i5));
                arrayList.add(new prb(nkaVarArr[i3].h, 16384, new Class[]{wla.class}, (Paint) null, (Drawable[]) null, orbVar, i6));
                arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{ex2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (orb) null, pqb.Ci));
                arrayList.add(new prb(nkaVarArr[i3].h, 8192, new Class[]{ex2.class}, (Paint) null, (Drawable[]) null, orbVar, i5));
                arrayList.add(new prb(nkaVarArr[i3].h, 16384, new Class[]{ex2.class}, (Paint) null, (Drawable[]) null, orbVar, i6));
                arrayList.add(new prb(nkaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (orb) null, pqb.b7));
                arrayList.add(new prb(nkaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
                arrayList.add(new prb(nkaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(rka rkaVar) {
        float f;
        final View[] viewArr = {rkaVar.Z(2131232446, new Runnable(this) {
            public final sla b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                sla slaVar = this.b;
                switch (b) {
                    case 0:
                        slaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        slaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, sc6.M0(2131748396, null), false, false), rkaVar.Z(2131232447, new Runnable(this) {
            public final sla b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                sla slaVar = this.b;
                switch (b) {
                    case 0:
                        slaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        slaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, sc6.M0(2131748395, null), false, false)};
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
            nka[] nkaVarArr = this.n0;
            if (i < nkaVarArr.length) {
                nka nkaVar = nkaVarArr[i];
                if (nkaVar.F != 7 || nkaVar.h.getAdapter() == null || nkaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    fka fkaVar = this.d0;
                    fkaVar.d = chatFull;
                    fkaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < nkaVarArr.length; i2++) {
                    nka nkaVar2 = nkaVarArr[i2];
                    if (nkaVar2.F == 7 && nkaVar2.h.getAdapter() != null) {
                        gl.q2(nkaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void i(xia xiaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = xiaVar.getChildCount();
        pl4 pl4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = xiaVar.getChildAt(i2);
            if (childAt instanceof pl4) {
                pl4Var = childAt;
            }
        }
        if (pl4Var != null) {
            xiaVar.removeView(pl4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new uja(this, xiaVar, sparseBooleanArray, pl4Var, i));
    }

    public boolean i0() {
        return !(this instanceof pf5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        nka[] nkaVarArr;
        boolean z;
        boolean z2;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        pia piaVar = this.b0;
        if (piaVar != null) {
            if (piaVar.M != i2 || piaVar.N != i3) {
                piaVar.M = i2;
                piaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                piaVar.setClipChildren(z);
                uq0 uq0Var = piaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uq0Var.setClipChildren(z2);
                piaVar.n();
            }
            F1();
        }
        for (nka nkaVar : this.n0) {
            if (nkaVar != null) {
                nkaVar.setClipChildren(false);
                H1(nkaVar);
                setPageOverscan(nkaVar.h);
                setPageOverscan(nkaVar.n);
                int paddingTop = nkaVar.h.getPaddingTop();
                xia xiaVar = nkaVar.h;
                int paddingLeft = xiaVar.getPaddingLeft();
                xia xiaVar2 = nkaVar.h;
                int T = T(nkaVar.F);
                xiaVar2.h3 = T;
                int paddingRight = nkaVar.h.getPaddingRight();
                xia xiaVar3 = nkaVar.h;
                int S = S(s0());
                xiaVar3.i3 = S;
                xiaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - nkaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(nkaVar.h, new vha(nkaVar, paddingTop2, (byte) 1));
                }
                nkaVar.w.setPadding(0, i, 0, i4);
                aka akaVar = this.W;
                if (akaVar != null && akaVar.getParent() == nkaVar) {
                    k1(gl.M(56.0f) + i, akaVar);
                }
                oia oiaVar = this.a0;
                if (oiaVar != null && oiaVar.getParent() == nkaVar) {
                    k1(i, oiaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        int i;
        m49 m49Var = this.v0;
        if (m49Var != null && this.Z1 != z) {
            this.Z1 = z;
            if (!z && m49Var.getAnimatedDrawable().b0 < 20) {
                m49Var.getAnimatedDrawable().K(0);
            } else {
                j49 animatedDrawable = m49Var.getAnimatedDrawable();
                if (this.Z1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.K(i);
            }
            m49Var.getAnimatedDrawable().start();
        }
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        vna vnaVar = this.I;
        if (vnaVar != null) {
            vnaVar.H(i, z);
        }
    }

    @Override
    public final void k(xf3 xf3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(xf3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            cfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = xf3Var.getDialogId();
            a9b a = a9b.a((l99) xf3Var.getParent());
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
        nka P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.F0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            mka mkaVar = P.n;
            if (j0) {
                mkaVar.setAdapter(w1(this.s1));
            } else {
                mkaVar.setAdapter(this.L);
            }
            mka mkaVar2 = P.n;
            int paddingLeft = mkaVar2.getPaddingLeft();
            mka mkaVar3 = P.n;
            int T = T(P.F);
            mkaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            mka mkaVar4 = P.n;
            int S = S(s0());
            mkaVar4.i3 = S;
            mkaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                nka[] nkaVarArr = this.n0;
                if (i3 >= nkaVarArr.length) {
                    break;
                }
                nka nkaVar = nkaVarArr[i3];
                if (nkaVar != null && ((i2 = nkaVar.F) == 0 || j0(i2))) {
                    gl.W3(nkaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new oja(this, P, (byte) 1));
            ofFloat.addListener(new mw0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(t43.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = ce7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    public void l1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            vna vnaVar = this.I;
            if (vnaVar != null) {
                if (z) {
                    M1();
                    vnaVar.L();
                } else {
                    vnaVar.y();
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
            this.R1.addListener(new t3a((byte) 2, this, z));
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
            return fd2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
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
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return false;
            }
            nka nkaVar = nkaVarArr[i];
            if (nkaVar != null) {
                xia xiaVar = nkaVar.h;
                if (xiaVar == null || !xiaVar.e0()) {
                    mka mkaVar = nkaVarArr[i].n;
                    if (mkaVar != null && mkaVar.e0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sla.n1(int, boolean):void");
    }

    public final boolean o0() {
        pia piaVar = this.b0;
        if (piaVar == null || !piaVar.g()) {
            tia tiaVar = this.c0;
            if (tiaVar != null && tiaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        tia tiaVar = this.c0;
        if (s1 != i) {
            if (tiaVar != null) {
                tiaVar.b.e(i, tiaVar.d.i(i));
                return;
            }
            return;
        }
        tiaVar.setReorderingAlbums(true);
        rla t1 = t1(i);
        nka P = P(t1.a);
        if (P == null) {
            return;
        }
        xia xiaVar = P.h;
        for (int i2 = 0; i2 < xiaVar.getChildCount(); i2++) {
            View childAt = xiaVar.getChildAt(i2);
            if (childAt instanceof vla) {
                ((vla) childAt).l(true, true);
            }
        }
        qla qlaVar = t1.c;
        if (qlaVar != null && !qlaVar.y) {
            qlaVar.y = true;
        }
        G1(true);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i < nkaVarArr.length) {
                xia xiaVar = nkaVarArr[i].h;
                if (xiaVar != null) {
                    xiaVar.getViewTreeObserver().addOnPreDrawListener(new vja(this, i, (byte) 0));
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
        sla slaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        hka hkaVar = this.G1;
        if (hkaVar.d() != null) {
            i3 = hkaVar.d().getHeight();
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
                if (childAt instanceof nka) {
                    slaVar = this;
                    i4 = i;
                    slaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    xia xiaVar = ((nka) childAt).h;
                    xiaVar.setPadding(0, xiaVar.f3, 0, xiaVar.g3);
                } else {
                    slaVar = this;
                    i4 = i;
                    i5 = i2;
                    slaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = slaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                slaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = slaVar;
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
                    jh5 jh5Var = this.H1;
                    if (jh5Var != null) {
                        jh5Var.f(true);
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
                    nka[] nkaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!b1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            nkaVarArr[0].setTranslationX(0.0f);
                            nka nkaVar = nkaVarArr[1];
                            if (this.k1) {
                                i2 = nkaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -nkaVarArr[0].getMeasuredWidth();
                            }
                            nkaVar.setTranslationX(i2);
                            g1(0.0f, nkaVarArr[1].F);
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
                        nkaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            nkaVarArr[1].setTranslationX(x - nkaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / nkaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, nkaVarArr[1].F);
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
            TLRPC.User X1 = ce7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            return this.G1.W();
        }
        if (!q0() && i != 0 && !j0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void p1(boolean z) {
        nka[] nkaVarArr;
        nka nkaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                nkaVarArr = this.n0;
                if (i < nkaVarArr.length) {
                    int i2 = nkaVarArr[i].F;
                    if (i2 == 0 || j0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    nkaVar = null;
                    break;
                }
            }
            nkaVar = nkaVarArr[i];
            if (nkaVar != null) {
                int i3 = nkaVar.F;
                this.s1 = i3;
                boolean j0 = j0(i3);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
                this.t1 = R;
                if (R != iArr[j0 ? 1 : 0]) {
                    if (!this.n1 || !j0(this.s1)) {
                        nkaVar.n.setVisibility(0);
                        boolean j02 = j0(this.s1);
                        mka mkaVar = nkaVar.n;
                        if (j02) {
                            mkaVar.setAdapter(w1(this.s1));
                        } else {
                            mkaVar.setAdapter(this.L);
                        }
                        mka mkaVar2 = nkaVar.n;
                        mkaVar2.setPadding(mkaVar2.getPaddingLeft(), T(this.s1), nkaVar.n.getPaddingRight(), S(s0()));
                        nkaVar.r.x1(R);
                        nkaVar.n.c0();
                        nkaVar.r.O = new nja(this, nkaVar, (byte) 0);
                        gl.W3(nkaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (nka nkaVar2 : nkaVarArr) {
                                if (nkaVar2.F == this.s1) {
                                    nkaVar2.r.g1(this.s, this.w - nkaVar2.n.getPaddingTop());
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
        return !(this instanceof pf5);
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
            nka[] nkaVarArr = this.n0;
            if (i < nkaVarArr.length) {
                int childCount = nkaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = nkaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof ex2) {
                        ImageReceiver photoImage = ((ex2) childAt).getPhotoImage();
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
        nka nkaVar;
        nka nkaVar2;
        int measuredWidth2;
        nka nkaVar3;
        nka nkaVar4;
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
                nka[] nkaVarArr = this.n0;
                float x = nkaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < nkaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new k69(this, (byte) 27));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nkaVarArr[1], property, nkaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nkaVarArr[1], property, -nkaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = nkaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], property, -nkaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(nkaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], property, nkaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(nkaVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new sja(this, (byte) 1));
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
        nka nkaVar;
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null) {
            boolean j0 = j0(nkaVar.F);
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
        rla u1 = u1(i);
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
                    hla[] hlaVarArr = this.w1;
                    if (i2 >= hlaVarArr.length) {
                        break;
                    }
                    if (hlaVarArr[i2].b[1].size() == 0) {
                        hla hlaVar = hlaVarArr[i2];
                        hlaVar.j[1] = this.g1.migrated_from_max_id;
                        hlaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            pja pjaVar = this.L0;
            if (pjaVar != null) {
                if (k0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                pjaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(jh5 jh5Var) {
        this.H1 = jh5Var;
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
            nka[] nkaVarArr = this.n0;
            if (i6 >= nkaVarArr.length) {
                break;
            }
            nkaVarArr[i6].setTranslationY(this.O1);
            i6++;
        }
        gk3 gk3Var = this.S0;
        if (gk3Var != null) {
            if (gk3Var != null) {
                gk3Var.setTranslationY(this.O1);
            }
        } else {
            lja ljaVar = this.U0;
            if (ljaVar != null) {
                ljaVar.setTranslationY(gl.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        fl1 fl1Var = this.N0;
        if (fl1Var.getTag() == null) {
            i5 = -gl.M(48.0f);
        }
        fl1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(sz4 sz4Var) {
        nka[] nkaVarArr;
        this.h2 = sz4Var;
        pia piaVar = this.b0;
        if (piaVar != null) {
            piaVar.setGlassEngine(sz4Var);
        }
        for (nka nkaVar : this.n0) {
            if (nkaVar != null) {
                nkaVar.h.setCaptureSectionsDecoratorAllowed(true);
                sz4Var.b(nkaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            nka[] nkaVarArr = this.n0;
            if (nkaVarArr != null) {
                for (nka nkaVar : nkaVarArr) {
                    if (nkaVar != null) {
                        xia xiaVar = nkaVar.h;
                        int paddingLeft = xiaVar.getPaddingLeft();
                        xia xiaVar2 = nkaVar.h;
                        int i2 = xiaVar2.f3;
                        int paddingRight = xiaVar2.getPaddingRight();
                        xia xiaVar3 = nkaVar.h;
                        int S = S(s0());
                        xiaVar3.i3 = S;
                        xiaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
                nka[] nkaVarArr = this.n0;
                if (i < nkaVarArr.length) {
                    D1(nkaVarArr[i], true);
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
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (nkaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, gl.M(f)))) / 2.0f;
            nkaVarArr[i2].w.setTranslationY(f2);
            nkaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        oia oiaVar = this.a0;
        if (oiaVar != null) {
            oiaVar.setVisibleHeight(i);
        }
        pia piaVar = this.b0;
        if (piaVar != null) {
            piaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        nka nkaVar;
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null && (!this.n1 || !j0(nkaVar.F))) {
            boolean j0 = j0(nkaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final rla t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        rla rlaVar = (rla) hashMap.get(valueOf);
        if (rlaVar == null) {
            rla rlaVar2 = new rla(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), rlaVar2);
            this.n2.put(Integer.valueOf(rlaVar2.a), Integer.valueOf(i));
            return rlaVar2;
        }
        return rlaVar;
    }

    public final void u(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        nka[] nkaVarArr;
        l99 l99Var;
        oia oiaVar;
        aka akaVar;
        pia piaVar;
        View[] viewPages;
        for (nka nkaVar : this.n0) {
            if (nkaVar != null && nkaVar.getVisibility() == 0) {
                if (nkaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (plc.c(nkaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        nkaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (nkaVar.F == 14 && (piaVar = this.b0) != null && piaVar.getParent() == nkaVar) {
                    for (View view : piaVar.h.getViewPages()) {
                        if ((view instanceof gw8) && view.getVisibility() == 0) {
                            va vaVar = ((gw8) view).f;
                            uk0.a(vaVar, canvas, rectF, vaVar, viewGroup);
                        }
                    }
                } else {
                    if (nkaVar.F == 12 && (akaVar = this.W) != null && akaVar.getParent() == nkaVar) {
                        l99Var = akaVar.a.A0;
                    } else if (nkaVar.F == 13 && (oiaVar = this.a0) != null && oiaVar.getParent() == nkaVar) {
                        l99Var = oiaVar.getCurrentListView();
                    } else {
                        l99Var = nkaVar.h;
                    }
                    if (l99Var != null && l99Var.getVisibility() == 0) {
                        uk0.a(l99Var, canvas, rectF, l99Var, viewGroup);
                    }
                }
            }
        }
    }

    public final boolean u0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !t0(getClosestTab())) || !this.F1)) {
            pia piaVar = this.b0;
            if (piaVar == null || !piaVar.g()) {
                tia tiaVar = this.c0;
                if ((tiaVar == null || !tiaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final rla u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (rla) this.m2.get(num);
    }

    @Override
    public final void updateColors() {
        nka[] nkaVarArr;
        try {
            this.J1.a(c0(pqb.d6));
            gd0 gd0Var = this.G0;
            if (gd0Var != null) {
                gd0Var.a(c0(pqb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(pqb.y8));
            }
            B1();
            invalidate();
            for (nka nkaVar : this.n0) {
                if (nkaVar != null && nkaVar.M) {
                    nkaVar.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        hla[] hlaVarArr = this.w1;
        hlaVarArr[i].a.clear();
        hlaVarArr[i].b[0].clear();
        hlaVarArr[i].b[1].clear();
        hla hlaVar = hlaVarArr[i];
        hlaVar.j[0] = i2;
        hlaVar.i[0] = false;
        hlaVar.l = false;
        hlaVar.m = i3;
        hlaVar.n = (hlaVar.e() - i3) - 1;
        hla hlaVar2 = hlaVarArr[i];
        if (hlaVar2.n < 0) {
            hlaVar2.n = 0;
        }
        hlaVar2.k = i2;
        hlaVar2.o = true;
        hlaVar2.g = false;
        hlaVar2.p++;
        nka P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                nka[] nkaVarArr = this.n0;
                if (i4 < nkaVarArr.length) {
                    nka nkaVar = nkaVarArr[i4];
                    if (nkaVar.F == i) {
                        nkaVar.x.g1(Math.min(hlaVarArr[i].e() - 1, hlaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final pla v1(int i) {
        rla u1;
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
        getStoriesController().q(this.m1, str, new lia(this, (byte) 0));
    }

    public final pla w1(int i) {
        rla u1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sla.x():void");
    }

    public final void x0(TL_stories.StoryItem storyItem, m8b m8bVar) {
        getStoriesController().b(m8bVar.a, this.m1, storyItem);
        gl.e3(new x9a(this, m8bVar, (byte) 8), 100L);
    }

    public final int x1(r99 r99Var) {
        if (r99Var == this.f0) {
            return 8;
        }
        if (r99Var == this.h0) {
            return 9;
        }
        for (rla rlaVar : this.m2.values()) {
            if (rlaVar.c == r99Var) {
                return rlaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        pja pjaVar = this.L0;
        if (!pjaVar.d(pjaVar.getCurrentTabId())) {
            int firstTabId = pjaVar.getFirstTabId();
            pjaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            z1(false);
        }
    }

    public final void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new tw9(this, storyItem, (byte) 6));
    }

    public final int y1(r99 r99Var) {
        if (r99Var == this.g0) {
            return 8;
        }
        if (r99Var == this.i0) {
            return 9;
        }
        for (rla rlaVar : this.m2.values()) {
            if (rlaVar.d == r99Var) {
                return rlaVar.a;
            }
        }
        return -1;
    }

    public final void z(nka nkaVar, l99 l99Var, a66 a66Var) {
        int abs;
        int b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        na9 L;
        boolean z;
        y57 y57Var;
        xia xiaVar;
        l8b l8bVar;
        if (!this.r1 && this.N1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (l99Var.getFastScroll() == null || !l99Var.getFastScroll().n || currentTimeMillis - nkaVar.a >= 300) {
                nkaVar.a = currentTimeMillis;
                if ((!this.Y0 || !this.X0 || nkaVar.F == 11) && nkaVar.F != 7) {
                    int K0 = a66Var.K0();
                    if (K0 == -1) {
                        abs = 0;
                    } else {
                        abs = Math.abs(a66Var.M0() - K0) + 1;
                    }
                    if (l99Var.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = l99Var.getAdapter().b();
                    }
                    int i6 = nkaVar.F;
                    int[] iArr = this.p1;
                    hla[] hlaVarArr = this.w1;
                    if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 4) {
                        i = false;
                    } else {
                        b = hlaVarArr[i6].d() + hlaVarArr[i6].a.size();
                        hla hlaVar = hlaVarArr[i6];
                        i = false;
                        if (hlaVar.h && hlaVar.e.size() > 2 && nkaVar.F == 0 && hlaVarArr[i6].a.size() != 0) {
                            if (i6 == 0) {
                                i2 = iArr[0];
                            } else {
                                i2 = 1;
                            }
                            float f = i2;
                            int measuredHeight = (int) ((l99Var.getMeasuredHeight() / (l99Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((ska) hlaVarArr[i6].e.get(1)).b) {
                                measuredHeight = ((ska) hlaVarArr[i6].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i3 = K0 + abs) < hlaVarArr[i6].m && hlaVarArr[0].m - i3 > measuredHeight)) {
                                i59 i59Var = new i59(this, i6, l99Var, (byte) 6);
                                this.N1 = i59Var;
                                gl.d3(i59Var);
                                return;
                            }
                        }
                    }
                    int i7 = nkaVar.F;
                    if (i7 != 7) {
                        boolean j0 = j0(i7);
                        int i8 = nkaVar.F;
                        if (j0) {
                            pla v1 = v1(i8);
                            if (v1 != null && (l8bVar = v1.s) != null && K0 + abs > l8bVar.i() - iArr[1]) {
                                v1.P();
                            }
                        } else if (i8 == 6) {
                            if (abs > 0) {
                                gka gkaVar = this.S;
                                boolean z2 = gkaVar.h;
                                ArrayList arrayList = gkaVar.d;
                                if (!z2 && !gkaVar.e && !arrayList.isEmpty() && K0 + abs >= b - 5) {
                                    gkaVar.E(((TLRPC.Chat) b00.g(1, arrayList)).id);
                                }
                            }
                        } else {
                            e eVar = this.y1;
                            if (i8 == 11) {
                                int i9 = i;
                                int i10 = -1;
                                while (true) {
                                    int childCount = nkaVar.h.getChildCount();
                                    xiaVar = nkaVar.h;
                                    if (i9 >= childCount) {
                                        break;
                                    }
                                    View childAt = xiaVar.getChildAt(i9);
                                    nkaVar.h.getClass();
                                    i10 = Math.max(RecyclerView.S(childAt), i10);
                                    i9++;
                                }
                                r99 adapter = xiaVar.getAdapter();
                                ela elaVar = this.V;
                                int i11 = i10 + 1;
                                if (adapter == elaVar) {
                                    if (i11 >= elaVar.h.size() + elaVar.e.size() && !elaVar.s && !elaVar.r) {
                                        elaVar.r = true;
                                        elaVar.F();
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
                                if (abs + K0 > b - i12 || hlaVarArr[i4].o) {
                                    hla hlaVar2 = hlaVarArr[i4];
                                    if (!hlaVar2.g) {
                                        if (i8 == 0) {
                                            byte b2 = hlaVarArr[0].q;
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
                                        boolean[] zArr = hlaVar2.i;
                                        if (!zArr[0]) {
                                            hlaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, hlaVarArr[i4].j[0], 0, i5, this.G, 1, eVar.getClassGuid(), hlaVarArr[i4].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            hlaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, hlaVarArr[i4].j[1], 0, i5, this.G, 1, eVar.getClassGuid(), hlaVarArr[i4].p, null, null);
                                        }
                                    }
                                }
                                int i14 = hlaVarArr[i4].m;
                                if (i4 == 0) {
                                    i14 = this.K.L(0);
                                }
                                if (K0 - i14 < i12 + 1) {
                                    hla hlaVar3 = hlaVarArr[i4];
                                    if (!hlaVar3.g && !hlaVar3.l && !hlaVar3.o) {
                                        H0(nkaVar.F);
                                    }
                                }
                                nka nkaVar2 = this.n0[0];
                                if (nkaVar2.h == l99Var) {
                                    int i15 = nkaVar2.F;
                                    if ((i15 == 0 || i15 == 5) && K0 != -1 && (L = l99Var.L(K0)) != null) {
                                        int i16 = L.f;
                                        if (i16 == 0 || i16 == 12) {
                                            View view = L.a;
                                            boolean z3 = view instanceof wla;
                                            fl1 fl1Var = this.N0;
                                            if (z3) {
                                                wla wlaVar = (wla) view;
                                                if (wlaVar.e <= 0) {
                                                    y57Var = null;
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    y57Var = wlaVar.b[0];
                                                }
                                                if (y57Var != null) {
                                                    fl1Var.h0(y57Var.k.date, z, true);
                                                }
                                            } else if (view instanceof ex2) {
                                                fl1Var.h0(((ex2) view).getDate(), false, true);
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

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, gv5 gv5Var, m8b m8bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(m8bVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(m8bVar.a, j, storyItem);
            a0 = sc6.a0(null, null, 2131744380, m8bVar.b);
        } else {
            s8b storiesController = getStoriesController();
            int i = m8bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = sc6.a0(null, null, 2131744140, m8bVar.b);
        }
        e31.b0(this.y1).Q(2131623990, 36, gl.T2(a0)).j();
        gv5Var.v();
    }

    public final void z1(boolean z) {
        nka[] nkaVarArr;
        nka[] nkaVarArr2;
        r7 r7Var;
        fa9 fa9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        fa9 fa9Var2;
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
        fa9 fa9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        fa9 fa9Var4;
        pia piaVar = this.b0;
        if (piaVar != null) {
            piaVar.i();
        }
        int i13 = 0;
        while (true) {
            nkaVarArr = this.n0;
            if (i13 >= nkaVarArr.length) {
                break;
            }
            nkaVarArr[i13].h.F0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nkaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = gl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        r99 adapter = nkaVarArr[z ? 1 : 0].h.getAdapter();
        r99 r99Var = this.f0;
        mv5 mv5Var = this.e0;
        if (adapter == r99Var) {
            mv5Var.h(null);
        }
        boolean z12 = this.Y0;
        vna vnaVar = this.I;
        hka hkaVar = this.G1;
        a aVar = this.H;
        String str = "";
        bla blaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            nka nkaVar = nkaVarArr[z ? 1 : 0];
            if (nkaVar.f == null) {
                nkaVar.f = new fa9();
            }
            nka nkaVar2 = nkaVarArr[z ? 1 : 0];
            fa9 fa9Var5 = nkaVar2.f;
            ela elaVar = this.V;
            lka lkaVar = this.m0;
            pka pkaVar = this.k0;
            pka pkaVar2 = this.l0;
            pka pkaVar3 = this.j0;
            if (z) {
                int i15 = nkaVar2.F;
                if (i15 != 0) {
                    fa9Var4 = fa9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || hkaVar.W())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = nkaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (pkaVar3 != null) {
                                pkaVar3.G(str2, false);
                                if (adapter != pkaVar3) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (pkaVar2 != null) {
                                pkaVar2.G(str2, false);
                                if (adapter != pkaVar2) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (pkaVar != null) {
                                pkaVar.G(str2, false);
                                if (adapter != pkaVar) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (lkaVar != null) {
                                lkaVar.F(str2, false);
                                if (adapter != lkaVar) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(lkaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (elaVar != null) {
                                elaVar.E(this.Z0, str2);
                                if (adapter != elaVar) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(elaVar);
                                }
                            }
                        } else if (i16 == 15 && blaVar != null && adapter != blaVar) {
                            d1(adapter);
                            xia xiaVar = nkaVarArr[z ? 1 : 0].h;
                            blaVar.r = xiaVar;
                            xiaVar.setAdapter(blaVar);
                        }
                    }
                }
                this.Y0 = false;
                mja mjaVar = this.M0;
                if (mjaVar != null) {
                    mjaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            fa9Var4 = fa9Var5;
            if (nkaVar2.h != null) {
                int i17 = nkaVar2.F;
                if (i17 == 1) {
                    if (adapter != pkaVar3) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar3);
                    }
                    pkaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != pkaVar2) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar2);
                    }
                    pkaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != pkaVar) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar);
                    }
                    pkaVar.f();
                } else if (i17 == 7) {
                    if (adapter != lkaVar) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(lkaVar);
                    }
                    lkaVar.f();
                } else if (i17 == 11) {
                    if (adapter != elaVar) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(elaVar);
                    }
                    elaVar.f();
                }
            }
            nkaVarArr2 = nkaVarArr;
            r7Var = r7Var2;
            fa9Var3 = fa9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            nka nkaVar3 = nkaVarArr[z ? 1 : 0];
            if (nkaVar3.e == null) {
                nkaVar3.e = new fa9();
            }
            nka nkaVar4 = nkaVarArr[z ? 1 : 0];
            fa9 fa9Var6 = nkaVar4.e;
            nkaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = nkaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || t0(i18)) {
                layoutParams.topMargin = gl.M(I0());
            }
            xia xiaVar2 = nkaVarArr[z ? 1 : 0].h;
            int paddingLeft = xiaVar2.getPaddingLeft();
            nka nkaVar5 = nkaVarArr[z ? 1 : 0];
            nkaVarArr2 = nkaVarArr;
            xia xiaVar3 = nkaVar5.h;
            int T = T(nkaVar5.F);
            xiaVar3.h3 = T;
            int paddingRight = nkaVarArr2[z ? 1 : 0].h.getPaddingRight();
            xia xiaVar4 = nkaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            xiaVar4.i3 = S;
            xiaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i19 = nkaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            r99 r99Var2 = this.N;
            gka gkaVar = this.S;
            dla dlaVar = this.U;
            View view = this.a0;
            aka akaVar = this.W;
            r7Var = r7Var2;
            hla[] hlaVarArr = this.w1;
            if (i19 == 0) {
                r99 r99Var3 = this.K;
                if (adapter != r99Var3) {
                    d1(adapter);
                    nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var3);
                }
                int i20 = -gl.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                hla hlaVar = hlaVarArr[0];
                if (hlaVar.h && !hlaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                nkaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                fa9Var = hlaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    hla hlaVar2 = hlaVarArr[1];
                    if (hlaVar2.h && !hlaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != r99Var2) {
                        d1(adapter);
                        nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var2);
                    }
                } else if (i19 == 2) {
                    hla hlaVar3 = hlaVarArr[2];
                    if (hlaVar3.h && !hlaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    r99 r99Var4 = this.O;
                    if (adapter != r99Var4) {
                        d1(adapter);
                        nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var4);
                    }
                } else {
                    if (i19 == 3) {
                        r99 r99Var5 = this.M;
                        if (adapter != r99Var5) {
                            d1(adapter);
                            nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var5);
                        }
                    } else if (i19 == 4) {
                        hla hlaVar4 = hlaVarArr[4];
                        if (hlaVar4.h && !hlaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        r99 r99Var6 = this.P;
                        if (adapter != r99Var6) {
                            d1(adapter);
                            nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            r99 r99Var7 = this.R;
                            if (adapter != r99Var7) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != blaVar) {
                                d1(adapter);
                                xia xiaVar5 = nkaVarArr2[z ? 1 : 0].h;
                                blaVar.r = xiaVar5;
                                xiaVar5.setAdapter(blaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != gkaVar) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(gkaVar);
                            }
                        } else if (i19 == 7) {
                            r99 r99Var8 = this.d0;
                            if (adapter != r99Var8) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var8);
                            }
                        } else if (j0(i19)) {
                            r99 v1 = v1(nkaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                nkaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            nka nkaVar6 = nkaVarArr2[z ? 1 : 0];
                            if (nkaVar6.F != 9) {
                                mv5Var.h(nkaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = nkaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                r99 r99Var9 = this.T;
                                if (adapter != r99Var9) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != dlaVar) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(dlaVar);
                                    mv5 mv5Var2 = dlaVar.w;
                                    xia xiaVar6 = nkaVarArr2[z ? 1 : 0].h;
                                    dlaVar.s = xiaVar6;
                                    mv5Var2.h(xiaVar6);
                                }
                                fa9Var = dlaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (akaVar.getParent() != nkaVarArr2[z ? 1 : 0]) {
                                    gl.C2(akaVar);
                                    nkaVarArr2[z ? 1 : 0].addView(akaVar, que.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(gl.M(56.0f) + this.d2, akaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != nkaVarArr2[z ? 1 : 0]) {
                                    gl.C2(view);
                                    nkaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (piaVar != null && piaVar.getParent() != nkaVarArr2[z ? 1 : 0]) {
                                    gl.C2(piaVar);
                                    nkaVarArr2[z ? 1 : 0].addView(piaVar);
                                    nkaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        fa9Var = fa9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    fa9Var = fa9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                fa9Var = fa9Var6;
                z2 = true;
            }
            I1(nkaVarArr2[z ? 1 : 0]);
            if (z2) {
                nkaVarArr2[z ? 1 : 0].h.setSections(false);
                fa9Var2 = fa9Var;
            } else {
                xia xiaVar7 = nkaVarArr2[z ? 1 : 0].h;
                xiaVar7.getClass();
                fa9Var2 = fa9Var;
                nrb.l(xiaVar7, 20, pqb.i6, xiaVar7.o2);
                xiaVar7.U2 = false;
                xiaVar7.I2 = null;
                xiaVar7.J2 = null;
                xiaVar7.M2 = 0.0f;
                xiaVar7.N2 = null;
                xiaVar7.O2 = null;
                xiaVar7.K2 = null;
                x89 x89Var = xiaVar7.H2;
                if (x89Var != null) {
                    xiaVar7.t0(x89Var);
                    xiaVar7.H2 = null;
                }
                zj0 zj0Var = xiaVar7.S2;
                if (zj0Var != null) {
                    xiaVar7.t0(zj0Var);
                    xiaVar7.S2 = null;
                }
            }
            H1(nkaVarArr2[z ? 1 : 0]);
            nka nkaVar7 = nkaVarArr2[z ? 1 : 0];
            int i22 = nkaVar7.F;
            xia xiaVar8 = nkaVar7.h;
            if (i22 == 11) {
                xiaVar8.setItemAnimator(nkaVar7.d);
            } else {
                xiaVar8.setItemAnimator(null);
                if (dlaVar != null && nkaVarArr2[z ? 1 : 0].h == dlaVar.s) {
                    mv5 mv5Var3 = dlaVar.w;
                    dlaVar.s = null;
                    mv5Var3.h(null);
                }
            }
            if (akaVar != null && nkaVarArr2[z ? 1 : 0].F != 12 && akaVar.getParent() == nkaVarArr2[z ? 1 : 0]) {
                akaVar.a.onRemoveFromParent();
                nkaVarArr2[z ? 1 : 0].removeView(akaVar);
            }
            if (view != null && nkaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                nka nkaVar8 = nkaVarArr2[z ? 1 : 0];
                if (parent == nkaVar8) {
                    nkaVar8.removeView(view);
                }
            }
            if (piaVar != null && nkaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = piaVar.getParent();
                nka nkaVar9 = nkaVarArr2[z ? 1 : 0];
                if (parent2 == nkaVar9) {
                    nkaVar9.removeView(piaVar);
                }
            }
            int i23 = nkaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !j0(i23) && (i8 = nkaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || hkaVar.W()) && (i9 = nkaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (vnaVar != null) {
                            z9 = vnaVar.L;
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
            int i24 = nkaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!gkaVar.e && !gkaVar.h && gkaVar.d.isEmpty()) {
                    gkaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (j0(i24)) {
                    pla v12 = v1(nkaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        l8b l8bVar = v12.s;
                        v12.P();
                        jja jjaVar = nkaVarArr2[z ? 1 : 0].w;
                        if (l8bVar != null && (l8bVar.k() || (d0() && l8bVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        jjaVar.e(z5, z);
                        if (l8bVar != null && l8bVar.g() > 0 && !q0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = nkaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        hla hlaVar5 = hlaVarArr[i25];
                        if (!hlaVar5.g && !hlaVar5.i[0] && hlaVar5.a.isEmpty()) {
                            hlaVarArr[i25].g = true;
                            r99Var2.f();
                            if (i25 == 0) {
                                byte b = hlaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar.getClassGuid(), hlaVarArr[i3].p, null, null);
                            }
                            i3 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar2.getClassGuid(), hlaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i26 = nkaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !t0(i26)) {
                nka nkaVar10 = nkaVarArr2[z ? 1 : 0];
                if (nkaVar10.F == 9) {
                    if (r0()) {
                        nkaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        nkaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        nkaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        nkaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        nkaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        nkaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    nkaVarArr2[z ? 1 : 0].w.d.setText(sc6.M0(2131747969, null));
                    s76 s76Var = nkaVarArr2[z ? 1 : 0].w.e;
                    if (s0()) {
                        str = sc6.M0(2131747970, null);
                    }
                    s76Var.setText(str);
                    nkaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new rha(this, (byte) 3));
                    i5 = 8;
                } else {
                    nkaVar10.w.b.setVisibility(0);
                    nkaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    nkaVarArr2[z ? 1 : 0].w.d.setText(sc6.M0(2131747890, null));
                    nkaVarArr2[z ? 1 : 0].w.e.setText(sc6.M0(2131745527, null));
                    i5 = 8;
                    nkaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                nka nkaVar11 = nkaVarArr2[z ? 1 : 0];
                jja jjaVar2 = nkaVar11.w;
                boolean t0 = t0(nkaVar11.F);
                int s1 = s1(nkaVarArr2[z ? 1 : 0].F);
                de0 de0Var = jjaVar2.b;
                d51 d51Var = jjaVar2.f;
                if (!t0 && !r0() && !l0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                de0Var.setVisibility(i4);
                if (t0) {
                    d51Var.setVisibility(0);
                    d51Var.h(sc6.M0(2131744454, null), false);
                    i5 = 8;
                } else if (r0()) {
                    i5 = 8;
                    d51Var.setVisibility(8);
                } else {
                    i5 = 8;
                    jjaVar2.setStickerType(11);
                    if (!q0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    d51Var.setVisibility(i6);
                    d51Var.h(f(), false);
                }
                fsa fsaVar = jjaVar2.d;
                if (t0) {
                    fsaVar.setText(sc6.M0(2131744432, null));
                    jjaVar2.e.setText(sc6.M0(2131744433, null));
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
                    fsaVar.setText(sc6.M0(i7, null));
                    s76 s76Var2 = jjaVar2.e;
                    if (s0()) {
                        str = sc6.M0(2131747871, null);
                    }
                    s76Var2.setText(str);
                }
                d51Var.setOnClickListener(new qv8(this, t0, s1, (byte) 1));
            }
            z7 = false;
            nkaVarArr2[z ? 1 : 0].h.setVisibility(0);
            fa9Var3 = fa9Var2;
        }
        int i27 = i14;
        nka nkaVar12 = nkaVarArr2[z ? 1 : 0];
        nkaVar12.b = z4;
        D1(nkaVar12, z7);
        nkaVarArr2[z ? 1 : 0].x.x1(i27);
        nkaVarArr2[z ? 1 : 0].h.c0();
        if (fa9Var3 != null) {
            nkaVarArr2[z ? 1 : 0].h.setRecycledViewPool(fa9Var3);
            nkaVarArr2[z ? 1 : 0].n.setRecycledViewPool(fa9Var3);
        }
        if (this.A0 == 2) {
            if (vnaVar != null) {
                z11 = vnaVar.L;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (vnaVar != null) {
                    vnaVar.o(true);
                } else {
                    aVar.o(true);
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
    public final void o(xf3 xf3Var) {
    }

    @Override
    public final void v(xf3 xf3Var) {
    }

    @Override
    public final void w(xf3 xf3Var) {
    }
}
