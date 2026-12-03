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
public abstract class toa extends FrameLayout implements otb, zr7, ih3, fc9 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final wh3 u2 = new wh3((byte) 3);
    public static final int v2 = ol.M(7.0f);
    public static final int w2 = ol.M(7.0f) + ol.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final kn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final de0 G0;
    public final hna G1;
    public final a H;
    public final ArrayList H0;
    public ek5 H1;
    public final ara I;
    public final ArrayList I0;
    public final rtb I1;
    public final hra J;
    public final ArrayList J0;
    public final x25 J1;
    public final zma K;
    public final ArrayList K0;
    public final gea K1;
    public final noa L;
    public final pma L0;
    public boolean L1;
    public final hoa M;
    public final mma M0;
    public final bo M1;
    public final goa N;
    public final em1 N0;
    public p49 N1;
    public final goa O;
    public AnimatorSet O0;
    public int O1;
    public final goa P;
    public final uka P0;
    public boolean P1;
    public final boa Q;
    public final ArrayList Q0;
    public int Q1;
    public final ina R;
    public float R0;
    public AnimatorSet R1;
    public final gna S;
    public final ul3 S0;
    public final SparseArray S1;
    public final ena T;
    public final FrameLayout T0;
    public long T1;
    public final doa U;
    public final lma U0;
    public boolean U1;
    public final foa V;
    public final int V0;
    public int V1;
    public final ana W;
    public final Paint W0;
    public final wma W1;
    public boolean X0;
    public pbb X1;
    public boolean Y0;
    public float Y1;
    public ea9 Z0;
    public boolean Z1;
    public boolean a;
    public final pla a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final qla b0;
    public int b1;
    public int b2;
    public boolean c;
    public final tla c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final fna d0;
    public int d1;
    public int d2;
    public int e;
    public final hy5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final cna f0;
    public long f1;
    public int f2;
    public final qoa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final ola h0;
    public TLRPC.UserFull h1;
    public d25 h2;
    public final qoa i0;
    public AnimatorSet i1;
    public float i2;
    public final pna j0;
    public boolean j1;
    public final RectF j2;
    public final pna k0;
    public boolean k1;
    public Runnable k2;
    public final pna l0;
    public boolean l1;
    public int l2;
    public final lna m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final nna[] n0;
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
    public final zla u1;
    public final n79 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final ioa[] w1;
    public int x;
    public final r7 x0;
    public final loa x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    public toa(Context context, long j, loa loaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, hna hnaVar, int i4, rtb rtbVar, im0 im0Var) {
        super(context);
        TLRPC.ProfileTab profileTab;
        float f;
        float f2;
        im0 im0Var2;
        int i5;
        boolean z;
        ?? r14;
        toa toaVar;
        boolean z2;
        nna nnaVar;
        vla vlaVar;
        vb9 vb9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        toa toaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        rtb rtbVar2 = rtbVar;
        toaVar2.y = new Rect();
        toaVar2.n0 = new nna[2];
        toaVar2.H0 = new ArrayList(10);
        toaVar2.I0 = new ArrayList(10);
        toaVar2.J0 = new ArrayList(10);
        toaVar2.K0 = new ArrayList(10);
        toaVar2.P0 = new uka(toaVar2, (byte) 14);
        toaVar2.Q0 = new ArrayList();
        toaVar2.W0 = new Paint();
        toaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        toaVar2.n1 = false;
        toaVar2.o1 = false;
        toaVar2.p1 = new int[]{3, 3};
        toaVar2.u1 = new zla(toaVar2);
        toaVar2.v1 = -5.0f;
        toaVar2.w1 = new ioa[9];
        toaVar2.M1 = new bo((int[]) null);
        toaVar2.S1 = new SparseArray();
        toaVar2.V1 = -1;
        toaVar2.W1 = new wma(toaVar2);
        toaVar2.Y1 = 0.0f;
        toaVar2.g2 = Integer.MAX_VALUE;
        toaVar2.j2 = new RectF();
        toaVar2.l2 = -1;
        toaVar2.m2 = new HashMap();
        toaVar2.n2 = new HashMap();
        toaVar2.q2 = true;
        x25 x25Var = new x25();
        toaVar2.J1 = x25Var;
        x25Var.a(toaVar2.c0(wtb.d6));
        im0 im0Var3 = im0Var == null ? new im0(x25Var, x25Var, x25Var) : im0Var;
        toaVar2.F = i4;
        toaVar2.I1 = rtbVar2;
        kn4 kn4Var = new kn4(context, null);
        toaVar2.E = kn4Var;
        kn4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        toaVar2.x1 = loaVar;
        toaVar2.G1 = hnaVar;
        int[] iArr = loaVar.c;
        long j2 = loaVar.s;
        toaVar2.G = j2;
        int i11 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], i11 == 0 ? i : 0, iArr[7], iArr[8]};
        toaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            profileTab = chatFull2 != null ? chatFull2.main_tab : null;
        }
        if (i2 != 14 && i2 != 10 && i2 != 11 && i2 != 6) {
            if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                toaVar2.b1 = 13;
            } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                toaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || toaVar2.s0()))) {
                toaVar2.b1 = 8;
            } else if ((profileTab instanceof TLRPC.TL_profileTabGifts) && ((userFull != null && userFull.stargifts_count > 0) || (chatFull2 != null && chatFull2.stargifts_count > 0))) {
                toaVar2.b1 = 14;
            } else {
                if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                    int i12 = iArr2[1];
                    i6 = -1;
                    if (i12 == -1 || i12 > 0) {
                        toaVar2.b1 = 1;
                    }
                } else {
                    i6 = -1;
                }
                if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                    toaVar2.b1 = 5;
                } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                    toaVar2.b1 = 3;
                } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                    toaVar2.b1 = 4;
                } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                    toaVar2.b1 = 2;
                } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || toaVar2.s0())) {
                    toaVar2.b1 = toaVar2.getInitialTab();
                } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                    int i13 = -1;
                    if (i2 != -1 && i11 == 0) {
                        toaVar2.b1 = i2;
                    } else {
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = toaVar2.a1;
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
                        toaVar2.b1 = i14;
                    }
                } else {
                    toaVar2.b1 = 14;
                }
            }
        } else {
            toaVar2.b1 = i2;
        }
        toaVar2.T0(i2);
        toaVar2.g1 = chatFull2;
        toaVar2.h1 = userFull;
        if (chatFull2 != null) {
            toaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        toaVar2.m1 = j3;
        int i16 = 0;
        while (true) {
            ioa[] ioaVarArr = toaVar2.w1;
            if (i16 >= ioaVarArr.length) {
                break;
            }
            ioaVarArr[i16] = new ioa();
            toaVar2.w1[i16].j[0] = uh3.B(toaVar2.m1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            toaVar2.w1[i16].j[1] = Integer.MAX_VALUE;
            toaVar2.J(i16);
            if (toaVar2.f1 != 0 && toaVar2.g1 != null && toaVar2.w1[i16].b[1].size() == 0) {
                ioa ioaVar = toaVar2.w1[i16];
                ioaVar.j[1] = toaVar2.g1.migrated_from_max_id;
                ioaVar.i[1] = false;
            }
            i16++;
        }
        toaVar2.y1 = eVar;
        toaVar2.H = eVar.getActionBar();
        toaVar2.I = eVar.getSimpleActionBar();
        toaVar2.p1[0] = toaVar2.Z0() <= 0 ? lka.o1 : toaVar2.Z0();
        toaVar2.p1[1] = toaVar2.Z0() <= 0 ? lka.p1 : toaVar2.Z0();
        ds7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        gea geaVar = new gea(notificationCenter, toaVar2);
        geaVar.b(ds7.V);
        geaVar.b(ds7.v);
        geaVar.b(1);
        geaVar.b(ds7.J);
        geaVar.b(ds7.f2);
        geaVar.b(ds7.g2);
        geaVar.b(ds7.h2);
        geaVar.b(ds7.A5);
        geaVar.b(ds7.y5);
        geaVar.b(ds7.g3);
        geaVar.b(ds7.h3);
        geaVar.b(ds7.r);
        geaVar.b(ds7.H3);
        geaVar.b(ds7.Y3);
        geaVar.b(ds7.f1);
        toaVar2.K1 = geaVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i2 == 4) {
                kma kmaVar = new kma(toaVar2, context);
                kmaVar.U.c();
                toaVar2.J0.add(kmaVar);
            }
        }
        toaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        toaVar2.Y0 = false;
        toaVar2.Z0 = null;
        mma mmaVar = toaVar2.M0;
        if (mmaVar != null) {
            mmaVar.g(false);
        }
        toaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(2131232555);
        toaVar2.B0 = drawable;
        uub.x(toaVar2, drawable, wtb.b7, rtbVar2, PorterDuff.Mode.MULTIPLY);
        pma pmaVar = toaVar2.L0;
        int currentTabId = pmaVar != null ? pmaVar.getCurrentTabId() : i2;
        pma pmaVar2 = new pma(toaVar2, context, toaVar2.I1);
        int i18 = toaVar2.b1;
        if (i18 != -1) {
            pmaVar2.setInitialTabId(i18);
            toaVar2.b1 = -1;
        }
        pmaVar2.c0 = (short) 320;
        int i19 = wtb.wi;
        int i20 = wtb.vi;
        pmaVar2.M = i19;
        pmaVar2.N = i20;
        pmaVar2.updateColors();
        pmaVar2.setUseMinimalWidth(true);
        pmaVar2.setDelegate(new rma(toaVar2));
        toaVar2.L0 = pmaVar2;
        for (int i21 = 1; i21 >= 0; i21--) {
            toaVar2.c1[i21].clear();
        }
        toaVar2.d1 = 0;
        toaVar2.Q0.clear();
        doa doaVar = toaVar2.U;
        if (doaVar != null) {
            doaVar.x.clear();
        }
        if (toaVar2 instanceof ki5) {
            f = 10.0f;
        } else {
            ara araVar = toaVar2.I;
            if (araVar != null) {
                gra E = araVar.E();
                a = E.a(0, 2131232506);
                if (toaVar2.k0() || toaVar2.q0()) {
                    f = 10.0f;
                } else {
                    hra a2 = E.a(0, 2131231250);
                    toaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(of6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 w = toaVar2.H.w();
                w.addOnLayoutChangeListener(new qma(toaVar2));
                if (toaVar2.m1 == toaVar2.y1.getUserConfig().e() && (toaVar2.y1 instanceof cq6) && toaVar2.q()) {
                    toaVar2.p0 = w.a(11, 2131232506);
                }
                a = w.a(0, 0);
            }
            r7 K = a.M().K(new xma(toaVar2));
            toaVar2.q0 = K;
            mma mmaVar2 = toaVar2.M0;
            K.setSearchFieldHint(of6.M0((mmaVar2 != null && mmaVar2.a() && toaVar2.getSelectedTab() == 11) ? 2131745583 : 2131745551, null));
            K.setContentDescription(of6.M0(2131745551, "Search"));
            if (toaVar2.I != null) {
                ((hra) K).Y(false, false);
            } else {
                K.setTranslationY(ol.M(f));
                toaVar2.setSearchItemVisibility(toaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        toaVar2.u0 = imageView;
        imageView.setContentDescription(of6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(ol.M(f));
        imageView.setVisibility(4);
        if (toaVar2.I != null || toaVar2.k0() || toaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            toaVar2.H.addView(imageView, sye.e(48, 56, 85));
            ?? imageView2 = new ImageView(context);
            toaVar2.v0 = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.e(2131624113, 24, 24);
            imageView2.getAnimatedDrawable().G *= 2.0f;
            imageView2.getAnimatedDrawable().h = true;
            uub.s(imageView2, wtb.y8, rtbVar2, PorterDuff.Mode.SRC_IN);
            imageView2.setVisibility(8);
            toaVar2.H.addView((View) imageView2, sye.e(48, 56, 85));
        }
        imageView.setOnClickListener(new tka(toaVar2, (byte) 4));
        hra hraVar = toaVar2.J;
        if (hraVar != null) {
            hraVar.setOnClickListener(new tka(toaVar2, (byte) 0));
        }
        r7 r7Var = toaVar2.q0;
        if (r7Var != null && toaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i22 = wtb.G6;
            uub.X(searchField, i22, rtbVar2);
            uub.D(searchField, wtb.Jj, rtbVar2);
            uub.v(searchField, i22, rtbVar2);
        }
        toaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        toaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView3 = new ImageView(context);
        toaVar2.F0 = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        de0 de0Var = new de0(true);
        toaVar2.G0 = de0Var;
        imageView3.setImageDrawable(de0Var);
        int i23 = wtb.y8;
        de0Var.a(toaVar2.c0(i23));
        int i24 = wtb.z8;
        uub.R(imageView3, wtb.e0(toaVar2.c0(i24), 1), null, uub.M(i24), rtbVar2);
        imageView3.setContentDescription(of6.M0(2131751998, "Close"));
        linearLayout.addView(imageView3, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
        toaVar2.Q0.add(imageView3);
        imageView3.setOnClickListener(new tka(toaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        toaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(ol.o());
        numberTextView.setTextColor(toaVar2.c0(i23));
        linearLayout.addView(numberTextView, sye.m(1.0f, 0, -1, 18, 0, 0));
        toaVar2.Q0.add(numberTextView);
        if (!uh3.B(toaVar2.m1)) {
            if (!toaVar2.s0()) {
                toaVar2.x0 = toaVar2.F(context, 102, 2131232232, of6.L0(2131754873));
                toaVar2.w0 = toaVar2.F(context, 100, 2131232173, of6.L0(2131750539));
            }
            r7 F = toaVar2.F(context, 103, 2131232301, of6.L0(2131746959));
            toaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = toaVar2.F(context, 104, 2131232421, of6.L0(2131743485));
            toaVar2.z0 = F2;
            F2.setVisibility(8);
            toaVar2.E1();
        }
        toaVar2.o0 = toaVar2.F(context, 101, 2131232116, of6.M0(2131751555, "Delete"));
        toaVar2.K = new zma(toaVar2, context);
        toaVar2.L = new noa(toaVar2, context);
        toaVar2.N = new goa(toaVar2, context, 1);
        toaVar2.O = new goa(toaVar2, context, 2);
        toaVar2.P = new goa(toaVar2, context, 4);
        toaVar2.Q = new boa(toaVar2, context, toaVar2.y1.getCurrentAccount(), toaVar2.y1.getResourceProvider());
        toaVar2.R = new ina(toaVar2, context);
        toaVar2.j0 = new pna(toaVar2, context, 1);
        toaVar2.k0 = new pna(toaVar2, context, 4);
        toaVar2.l0 = new pna(toaVar2, context, 3);
        toaVar2.m0 = new lna(toaVar2, context);
        toaVar2.S = new gna(toaVar2, context);
        toaVar2.T = new ena(toaVar2, context);
        toaVar2.U = new doa(toaVar2, context);
        toaVar2.V = new foa(toaVar2, context);
        if (!toaVar2.s0() && !toaVar2.h0() && toaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", toaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            ana anaVar = new ana(toaVar2, context, toaVar2.y1.getParentLayout(), bundle);
            toaVar2.W = anaVar;
            long j4 = toaVar2.m1;
            iw1 iw1Var = anaVar.a;
            iw1Var.s4 = j4;
            iw1Var.pb = true;
            anaVar.setClipToOutline(true);
            anaVar.setOutlineProvider(new ViewOutlineProvider());
        }
        fna fnaVar = new fna(toaVar2, context);
        toaVar2.d0 = fnaVar;
        if (toaVar2.G == 0) {
            fnaVar.e = arrayList;
            fnaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        toaVar2.f0 = new cna(toaVar2, context);
        toaVar2.e0 = new hy5(new dna(toaVar2));
        toaVar2.g0 = new qoa(toaVar2, context, false);
        toaVar2.h0 = new ola(toaVar2, context);
        toaVar2.i0 = new qoa(toaVar2, context, true);
        toaVar2.M = new hoa(toaVar2, context);
        boolean l0 = toaVar2.l0();
        e eVar2 = toaVar2.y1;
        if (l0) {
            toaVar2.a0 = new pla(toaVar2, context, eVar2, toaVar2.m1);
            im0Var2 = im0Var3;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                toaVar2.t0 = textView;
                textView.setText(of6.L0(2131745661).toUpperCase());
                textView.setTypeface(ol.o());
                int i25 = wtb.Fi;
                uub.X(textView, i25, rtbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                uub.R(textView, wtb.e0(wtb.p1(0.15f, toaVar2.c0(i25)), 3), null, uub.K(0.15f, i25), rtbVar2);
                textView.setPadding(ol.M(19.0f), 0, ol.M(19.0f), 0);
                ViewGroup viewGroup = toaVar2.I;
                (viewGroup == null ? toaVar2.H : viewGroup).addView(textView, sye.e(-2, 56, 85));
                textView.setOnClickListener(new tka(toaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = toaVar2.y1;
                im0Var2 = im0Var3;
                i5 = 1;
                qla qlaVar = new qla(toaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) toaVar2.y1).a(), rtbVar2, im0Var2);
                rtbVar2 = rtbVar2;
                toaVar2.b0 = qlaVar;
                toaVar2.F1();
                toaVar2.c0 = new tla(toaVar2, context, toaVar2.getStoriesController().A(toaVar2.m1, true), new sla(toaVar2, context, eVar, rtbVar2));
            } else {
                im0Var2 = im0Var3;
                i5 = 1;
            }
            z = false;
        }
        toaVar2.setWillNotDraw(z);
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (true) {
            nna[] nnaVarArr = toaVar2.n0;
            if (i28 >= nnaVarArr.length) {
                break;
            }
            if (i28 == 0 && (nnaVar = nnaVarArr[i28]) != null && (vlaVar = nnaVar.x) != null) {
                i27 = vlaVar.K0();
                if (i27 == toaVar2.n0[i28].x.A() - i5 || (vb9Var = (vb9) toaVar2.n0[i28].h.L(i27)) == null) {
                    i27 = -1;
                } else {
                    i26 = vb9Var.a.getTop();
                }
            }
            ula ulaVar = new ula(toaVar2, context);
            toaVar2.addView(ulaVar, sye.d(-1, -1.0f, 51, 0.0f, toaVar2.I0(), 0.0f, 0.0f));
            if (i28 == i5) {
                ulaVar.setTranslationX(ol.q.x);
            }
            toaVar2.n0[i28] = ulaVar;
            ulaVar.O = rtbVar2;
            vla vlaVar2 = new vla(toaVar2, ulaVar);
            ulaVar.x = vlaVar2;
            vlaVar2.O = new wla(toaVar2, ulaVar);
            toaVar2.n0[i28].d = new yd3();
            toaVar2.n0[i28].d.n(280L);
            toaVar2.n0[i28].d.o(j63.h);
            nna nnaVar2 = toaVar2.n0[i28];
            nnaVar2.d.m = false;
            xla xlaVar = new xla(toaVar2, context, rtbVar2, ulaVar, vlaVar2);
            int i29 = i27;
            nnaVar2.h = xlaVar;
            toaVar2.n0[i28].h.setFastScrollEnabled(1);
            toaVar2.n0[i28].h.setScrollingTouchSlop(1);
            toaVar2.n0[i28].h.setPinnedSectionOffsetY(-ol.M(f2));
            toaVar2.n0[i28].h.setPadding(0, ol.M(54.0f), 0, 0);
            toaVar2.n0[i28].h.setItemAnimator(null);
            toaVar2.n0[i28].h.setClipToPadding(false);
            toaVar2.n0[i28].h.setSectionsType(2);
            toaVar2.n0[i28].h.setLayoutManager(vlaVar2);
            nna nnaVar3 = toaVar2.n0[i28];
            int i30 = i26;
            nnaVar3.addView(nnaVar3.h, sye.c(-1.0f, -1));
            toaVar2.n0[i28].n = new lc9(context);
            nna nnaVar4 = toaVar2.n0[i28];
            mna mnaVar = nnaVar4.n;
            yla ylaVar = new yla(toaVar2);
            nnaVar4.r = ylaVar;
            mnaVar.setLayoutManager(ylaVar);
            nna nnaVar5 = toaVar2.n0[i28];
            nnaVar5.addView(nnaVar5.n, sye.c(-1.0f, -1));
            toaVar2.n0[i28].n.setVisibility(8);
            toaVar2.n0[i28].n.i(new ama(ulaVar));
            toaVar2.n0[i28].h.i(new bma(toaVar2, ulaVar));
            toaVar2.n0[i28].h.setOnItemClickListener(new pp1(toaVar2, ulaVar, context, j3, rtbVar, (byte) 1));
            toaVar2.n0[i28].h.setOnScrollListener(new ema(toaVar2, ulaVar, vlaVar2));
            toaVar2.n0[i28].h.setOnItemLongClickListener(new fma(toaVar2, ulaVar));
            if (i28 == 0 && i29 != -1) {
                vlaVar2.g1(i29, i30);
            }
            nna nnaVar6 = toaVar2.n0[i28];
            nnaVar6.y = new gma(context, nnaVar6.h);
            toaVar2.n0[i28].y.setVisibility(8);
            nna nnaVar7 = toaVar2.n0[i28];
            xla xlaVar2 = nnaVar7.h;
            gma gmaVar = nnaVar7.y;
            FrameLayout.LayoutParams c = sye.c(-1.0f, -1);
            z56 z56Var = xlaVar2.c1;
            if (z56Var == null) {
                z56Var = new z56((byte) 17, xlaVar2.getContext(), xlaVar2);
                xlaVar2.c1 = z56Var;
            }
            z56Var.addView(gmaVar, c);
            toaVar2.n0[i28].s = new hma(toaVar2, context, ulaVar);
            hma hmaVar = toaVar2.n0[i28].s;
            hmaVar.x = false;
            hmaVar.setClipToOutline(true);
            toaVar2.n0[i28].s.setOutlineProvider(new ViewOutlineProvider());
            if (i28 != 0) {
                toaVar2.n0[i28].setVisibility(8);
            }
            nna nnaVar8 = toaVar2.n0[i28];
            nnaVar8.w = new jma(toaVar2, context, nnaVar8.s);
            toaVar2.n0[i28].w.d(8, false);
            toaVar2.n0[i28].w.setAnimateLayoutChange(true);
            nna nnaVar9 = toaVar2.n0[i28];
            nnaVar9.addView(nnaVar9.w, sye.c(-1.0f, -1));
            toaVar2.n0[i28].w.setOnTouchListener(new d12((byte) 25));
            toaVar2.n0[i28].w.e(true, false);
            toaVar2.n0[i28].w.d.setText(of6.M0(2131747885, "NoResult"));
            toaVar2.n0[i28].w.f.setVisibility(8);
            toaVar2.n0[i28].w.e.setText(of6.L0(2131745522));
            toaVar2.n0[i28].w.f.setVisibility(8);
            nna nnaVar10 = toaVar2.n0[i28];
            nnaVar10.w.addView(nnaVar10.s, sye.d(-1, -1.0f, 119, 12.0f, 60.0f, 12.0f, 12.0f));
            nna nnaVar11 = toaVar2.n0[i28];
            nnaVar11.h.setEmptyView(nnaVar11.w);
            toaVar2.n0[i28].h.w1(0, true);
            nna[] nnaVarArr2 = toaVar2.n0;
            nna nnaVar12 = nnaVarArr2[i28];
            nnaVar12.E = new d07(nnaVar12.h, nnaVarArr2[i28].x);
            i28++;
            rtbVar2 = rtbVar;
            i27 = i29;
            i26 = i30;
            i5 = 1;
            j3 = j;
        }
        View view = toaVar2.c0;
        if (view != null) {
            toaVar2.addView(view, sye.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        em1 em1Var = new em1(context);
        toaVar2.N0 = em1Var;
        em1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        em1Var.setAlpha(0.0f);
        int i31 = wtb.nd;
        int i32 = wtb.be;
        em1Var.U0 = i31;
        em1Var.V0 = i32;
        em1Var.setTranslationY(-ol.M(48.0f));
        toaVar2.addView(em1Var, sye.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (nna nnaVar13 : toaVar2.n0) {
            sb9 fastScroll = nnaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(im0Var2, toaVar2.I != null ? h0e.l(rtbVar) : h0e.n(rtbVar));
            }
        }
        if (toaVar2.H()) {
            r14 = 0;
            toaVar = toaVar2;
        } else {
            lm0 l = toaVar2.I != null ? h0e.l(rtbVar) : h0e.n(rtbVar);
            ul3 ul3Var = new ul3(context);
            toaVar2.S0 = ul3Var;
            int M = ol.M(11.0f);
            int i33 = w2;
            ul3Var.setPadding(M, i33, ol.M(11.0f), i33);
            gm0 b = im0Var2.b(ul3Var, l);
            b.s(ol.M(24.0f));
            b.r(ol.M(7.0f));
            ul3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            toaVar2.T0 = frameLayout;
            ul3Var.addView(frameLayout);
            ul3Var.j(frameLayout, true, false);
            ul3Var.setOnAnimatedHeightChangedListener(new uka(toaVar2, (byte) 0));
            lma lmaVar = new lma(toaVar2, context, eVar, this, rtbVar);
            toaVar2.U0 = lmaVar;
            frameLayout.addView(lmaVar);
            ul3Var.setCallFragmentContextView(lmaVar);
            toaVar2.addView(ul3Var, sye.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            lmaVar.setDelegate(new vka(toaVar2));
            gm0 b2 = im0Var2.b(toaVar2.L0, l);
            np8.r(b2, ol.M(18.0f), 6.666f);
            toaVar2.L0.setPadding(0, ol.M(7.0f), 0, ol.M(7.0f));
            toaVar2.L0.setClipToPadding(false);
            toaVar2.L0.setBackground(null);
            toaVar2.L0.setBlurredBackground(b2);
            toaVar2.L0.setOpen(false);
            toaVar2.addView(toaVar2.L0, sye.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = toaVar2.getContext();
            e eVar4 = toaVar2.y1;
            mma mmaVar3 = new mma(toaVar2, context2, eVar4, eVar4.getCurrentAccount(), toaVar2.h0() ? 0L : toaVar2.m1, rtbVar);
            toa toaVar3 = toaVar2;
            toaVar3.M0 = mmaVar3;
            mmaVar3.d(im0Var2, l);
            mmaVar3.setShown(0.0f);
            toaVar3.addView(mmaVar3, sye.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (toaVar3.I == null) {
                gm0 b3 = im0Var2.b(toaVar3.E0, l);
                np8.r(b3, ol.M(18.0f), 6.666f);
                toaVar3.E0.setBackground(b3);
                z2 = false;
                toaVar3.E0.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                toaVar3.addView(toaVar3.E0, sye.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            toaVar3.n();
            toaVar = toaVar3;
            r14 = z2;
        }
        toaVar.N1(r14);
        toaVar.z1(r14);
        toaVar.B(r14, r14);
        if (toaVar.a1[r14] >= 0) {
            toaVar.G0(r14);
        }
        tla tlaVar = toaVar.c0;
        if (tlaVar == null || i3 <= 0) {
            return;
        }
        tlaVar.setInitialTabId(i3);
    }

    public static ji G(int i, long j, rtb rtbVar, Context context) {
        ji jiVar = new ji(context, rtbVar);
        ImageView imageView = (ImageView) jiVar.d;
        TextView textView = (TextView) jiVar.c;
        if (i == 0) {
            if (uh3.B(j)) {
                textView.setText(of6.M0(2131747914, null));
                return jiVar;
            }
            textView.setText(of6.M0(2131747916, null));
            return jiVar;
        } else if (i == 1) {
            if (uh3.B(j)) {
                textView.setText(of6.M0(2131747875, null));
                return jiVar;
            }
            textView.setText(of6.M0(2131747876, null));
            return jiVar;
        } else if (i == 2) {
            if (uh3.B(j)) {
                textView.setText(of6.M0(2131747870, null));
                return jiVar;
            }
            textView.setText(of6.M0(2131747871, null));
            return jiVar;
        } else if (i == 3) {
            if (uh3.B(j)) {
                textView.setText(of6.M0(2131747872, null));
                return jiVar;
            }
            textView.setText(of6.M0(2131747873, null));
            return jiVar;
        } else if (i == 4) {
            if (uh3.B(j)) {
                textView.setText(of6.M0(2131747877, null));
                return jiVar;
            }
            textView.setText(of6.M0(2131747878, null));
            return jiVar;
        } else if (i == 5) {
            if (uh3.B(j)) {
                textView.setText(of6.M0(2131747874, null));
                return jiVar;
            }
            textView.setText(of6.M0(2131747926, null));
            return jiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(of6.M0(2131747924, null));
            return jiVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return jiVar;
        }
    }

    public static int Q(View view) {
        if (view instanceof xoa) {
            return ((xoa) view).getMessageId();
        }
        if (view instanceof nka) {
            return ((nka) view).getMessage().e1();
        }
        if (view instanceof jka) {
            return ((jka) view).getMessage().e1();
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

    public static wbb b(toa toaVar) {
        return toaVar.getStoriesController();
    }

    public long getPlaylistTopicId() {
        if (ne2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    public wbb getStoriesController() {
        return yg7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void m1(nna nnaVar, ioa[] ioaVarArr, boolean z) {
        jca jcaVar;
        if (z) {
            if (lka.q1 > 0 && nnaVar.G == null && !nnaVar.I && nnaVar.h.getFastScroll() != null && nnaVar.h.getFastScroll().b0 && nnaVar.h.getFastScroll().getVisibility() == 0 && ioaVarArr[0].e() >= 50) {
                int i = lka.q1;
                int i2 = i - 1;
                if (i != i2) {
                    lka.q1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", lka.q1).apply();
                }
                nnaVar.I = true;
                Context context = nnaVar.getContext();
                rw8 rw8Var = new rw8(context, (byte) 7);
                TextView textView = new TextView(context);
                ig4.u(14.0f, 2131745123, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = wtb.gg;
                uub.X(textView, i3, null);
                int M = ol.M(6.0f);
                int i4 = wtb.hg;
                ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i4, false));
                qub M2 = uub.M(i4);
                rw8Var.setBackground(b0);
                uub.j(rw8Var, b0, M2, null, null);
                rw8Var.addView(textView, sye.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(lo2.o(wtb.w0(null, i3, false), 76));
                paint2.setColor(wtb.w0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, ol.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                rw8Var.addView((View) view, sye.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                nnaVar.G = rw8Var;
                nnaVar.addView(rw8Var, sye.c(-2.0f, -2));
                nnaVar.G.setAlpha(0.0f);
                nnaVar.G.setScaleX(0.8f);
                nnaVar.G.setScaleY(0.8f);
                nnaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                nnaVar.invalidate();
                jca jcaVar2 = new jca(nnaVar, rw8Var, (byte) 8);
                nnaVar.H = jcaVar2;
                ol.e3(jcaVar2, 4000L);
            }
        } else if (nnaVar.G != null && (jcaVar = nnaVar.H) != null) {
            ol.r(jcaVar);
            nnaVar.H.run();
            nnaVar.H = null;
            nnaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        ara araVar = this.I;
        if (araVar != null) {
            araVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(mna mnaVar) {
        if (this.c2 && mnaVar != null) {
            mnaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mnaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.e2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.f2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.f2;
                    mnaVar.setLayoutParams(marginLayoutParams);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.A(android.view.MotionEvent):boolean");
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
            ol.B3(f, a8Var, null);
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
                ((hra) r7Var).Y(z4, z);
            }
            hra hraVar = this.J;
            if (hraVar != null) {
                if (z3 && q() && !k0() && f0(closestTab)) {
                    z5 = true;
                }
                hraVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        p49 p49Var = new p49(this, i, storyItem, (byte) 8);
        wbb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        b41.b0(this.y1).K(2131623980, ol.T2(of6.G(1, "StoryRemovedFromAlbumTitle", str)), of6.M0(2131743526, null), p49Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(wtb.y8);
                int c02 = c0(wtb.z8);
                if (c0 != this.r2 || c02 != this.s2) {
                    this.r2 = c0;
                    this.s2 = c02;
                    r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(c0);
                            if (r7Var.getBackground() != null) {
                                wtb.F1(r7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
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
        nna[] nnaVarArr = this.n0;
        nna nnaVar = nnaVarArr[0];
        if (nnaVar != null && nnaVarArr[1] != null) {
            float f2 = 0.0f;
            tla tlaVar = this.c0;
            if (tlaVar != null) {
                if (j0(nnaVar.F) && nnaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (nnaVarArr[1].getVisibility() == 0) {
                    if (j0(nnaVarArr[1].F) && nnaVarArr[1].F != 9) {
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
                        measuredWidth = nnaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    tlaVar.setTranslationX(measuredWidth);
                } else {
                    tlaVar.setTranslationX(nnaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(tlaVar.getTranslationX()) / tlaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < nnaVarArr.length; i++) {
                    if (nnaVarArr[i].getVisibility() == 0) {
                        xla xlaVar = nnaVarArr[i].h;
                        if (xlaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = xlaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - xlaVar.getPaddingTop();
                        } else if (xlaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -ol.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (nnaVarArr[i].getTranslationX() / nnaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / ol.O(48.0f)));
                float S1 = ol.S1(0.9f, 1.0f, l);
                tlaVar.setAlpha(l);
                tlaVar.setScaleX(S1);
                tlaVar.setScaleY(S1);
                tlaVar.setTranslationY(this.O1 + f3);
                f2 = abs;
            }
            ul3 ul3Var = this.S0;
            if (ul3Var != null) {
                ul3Var.setTranslationY(this.O1);
            }
            if (this.Y1 != f2) {
                this.Y1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        b41.b0(this.y1).G(2131623980, 5000, of6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new uka(this, (byte) 12));
            return;
        }
        zma zmaVar = this.K;
        if (zmaVar != null) {
            zmaVar.f();
        }
        goa goaVar = this.N;
        if (goaVar != null) {
            goaVar.f();
        }
        goa goaVar2 = this.O;
        if (goaVar2 != null) {
            goaVar2.f();
        }
        hoa hoaVar = this.M;
        if (hoaVar != null) {
            hoaVar.X(false);
        }
        goa goaVar3 = this.P;
        if (goaVar3 != null) {
            goaVar3.f();
        }
        boa boaVar = this.Q;
        if (boaVar != null) {
            boaVar.f();
        }
        ina inaVar = this.R;
        if (inaVar != null) {
            inaVar.f();
        }
        cna cnaVar = this.f0;
        if (cnaVar != null) {
            cnaVar.f();
        }
        for (soa soaVar : this.m2.values()) {
            soaVar.c.f();
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.D():boolean");
    }

    public final void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(nna nnaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (nnaVar.b && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb9 fastScroll = nnaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = nnaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            nnaVar.c.cancel();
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
                nnaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new zh4(fastScroll));
            nnaVar.c = ofFloat2;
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
        pla plaVar = this.a0;
        if (plaVar != null) {
            plaVar.h();
            plaVar.j();
        }
        l1(false);
        J1(z);
        doa doaVar = this.U;
        if (doaVar != null) {
            doaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        lbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = yg7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((qbb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        boolean z;
        float f;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            if (!this.y1.getMessagesController().D2(this.m1) && !e0()) {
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
                eg0 f0 = wtb.f0(c0(i), 5, -1);
                qub M = uub.M(i);
                r7Var.setBackground(f0);
                uub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        ara araVar = this.I;
        if (araVar != null) {
            r7Var = araVar.z().a(i, i2);
        } else {
            int i3 = wtb.z8;
            int c0 = c0(i3);
            int i4 = wtb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
            this.Q0.add(r7Var2);
            n79 iconView = r7Var2.getIconView();
            rtb rtbVar = this.I1;
            if (iconView != null) {
                uub.s(r7Var2.getIconView(), i4, rtbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                qub M = uub.M(i3);
                r7Var2.setBackground(background);
                uub.j(r7Var2, background, null, M, rtbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        lbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((qbb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = yg7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        int i;
        qla qlaVar = this.b0;
        if (qlaVar != null) {
            int M = ol.M(48.0f) + this.d2;
            ul3 ul3Var = this.S0;
            if (ul3Var != null) {
                i = (int) ul3Var.c(ol.M(7.0f));
            } else {
                i = 0;
            }
            qlaVar.setPaddingTop(M + i);
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !q0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = t2[i2];
                ioa[] ioaVarArr = this.w1;
                if (!ioaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!uh3.B(j2)) {
                        ioaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = ioaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new jr6(this, ioaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        qla qlaVar;
        tla tlaVar;
        boolean z2 = true;
        B(true, true);
        n79 n79Var = this.v0;
        if (n79Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((qlaVar = this.b0) == null || !qlaVar.g()) && ((tlaVar = this.c0) == null || !tlaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        n79Var.setAlpha(f);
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
        return this instanceof ki5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        ioa[] ioaVarArr = this.w1;
        if (i == 0) {
            byte b = ioaVarArr[0].q;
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
        ioaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, ioaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), ioaVarArr[i].p, null, null);
    }

    public final void H1(nna nnaVar) {
        boolean z;
        boolean g1 = nnaVar.h.g1();
        if (g1) {
            nnaVar.h.setSectionsDrawBackground(this.c2);
        }
        if (this.c2 && !g1 && nnaVar.F != 15) {
            z = true;
        } else {
            z = false;
        }
        nnaVar.setDrawPageBackground(z);
        if (nnaVar.F == 15) {
            Drawable drawable = nnaVar.P;
            if (drawable == null) {
                drawable = nnaVar.getBackground();
            }
            Drawable d = sr8.d(drawable, this.y1.getCurrentAccount(), this.m1, wtb.I.o());
            if (!this.c2) {
                nnaVar.setWallpaper(null);
                nnaVar.setBackground(d);
                nnaVar.setOutlineProvider(new fj((byte) 17));
                nnaVar.setClipToOutline(true);
                return;
            }
            nnaVar.setBackground(null);
            nnaVar.setClipToOutline(false);
            nnaVar.setWallpaper(d);
            return;
        }
        nnaVar.setClipToOutline(false);
        nnaVar.setBackground(null);
        nnaVar.setWallpaper(null);
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        nna[] nnaVarArr = this.n0;
        motionEvent.offsetLocation(x - nnaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - nnaVarArr[0].getY()) - nnaVarArr[0].h.getFastScroll().getY());
        return nnaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(nna nnaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = nnaVar.F;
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
        FrameLayout.LayoutParams d = sye.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(nnaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = nnaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        nnaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        ioa[] ioaVarArr = this.x1.n;
        if (ioaVarArr == null) {
            return false;
        }
        ioa[] ioaVarArr2 = this.w1;
        if (i == 0) {
            ioa ioaVar = ioaVarArr2[i];
            if (!ioaVar.h) {
                int[] iArr = ioaVar.f;
                int[] iArr2 = ioaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = ioaVarArr2[i].f;
            int[] iArr4 = ioaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        ioaVarArr2[i].a.addAll(ioaVarArr[i].a);
        ioaVarArr2[i].c.addAll(ioaVarArr[i].c);
        for (Map.Entry entry : ioaVarArr[i].d.entrySet()) {
            ioaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            ioaVarArr2[i].b[i2] = ioaVarArr[i].b[i2].clone();
            ioa ioaVar2 = ioaVarArr2[i];
            int[] iArr5 = ioaVar2.j;
            ioa ioaVar3 = ioaVarArr[i];
            iArr5[i2] = ioaVar3.j[i2];
            ioaVar2.i[i2] = ioaVar3.i[i2];
        }
        ioaVarArr2[i].e.addAll(ioaVarArr[i].e);
        return !ioaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            nna[] nnaVarArr = this.n0;
            if (i < nnaVarArr.length) {
                int childCount = nnaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = nnaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof nka) {
                        ((nka) childAt).b(false, z);
                    } else if (childAt instanceof xoa) {
                        ((xoa) childAt).i(false, z);
                    } else if (childAt instanceof qka) {
                        ((qka) childAt).f(false, z);
                    } else if (childAt instanceof jka) {
                        ((jka) childAt).e(false, z);
                    } else if (childAt instanceof sy2) {
                        ((sy2) childAt).c(false, z);
                    } else if (childAt instanceof mh3) {
                        ((mh3) childAt).e0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean K(int i, rna rnaVar) {
        final ?? r15;
        rna rnaVar2;
        rna rnaVar3;
        boolean z;
        boolean z2;
        pbb pbbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        pla plaVar;
        pla plaVar2;
        byte b;
        ?? r11;
        int i2;
        s2b s2bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        rna rnaVar4;
        a8 a8Var2;
        a8 a8Var3;
        soa u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        yg7 s1 = yg7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i3 = u1.b;
            rnaVar.X(2131231770, new yka(this, i3, (byte) 0), of6.M0(2131744441, null), false, true);
            g(rnaVar, eVar, this.m1, i3);
            rnaVar.X(2131232801, new yka(this, i3, (byte) 2), of6.M0(2131744433, null), false, true);
            rnaVar.X(2131232116, new yka(this, i3, (byte) 3), of6.M0(2131744439, null), true, true);
            rnaVar.I();
            h(rnaVar);
            return true;
        }
        if (i == 14) {
            qla qlaVar = this.b0;
            if (qlaVar != null) {
                jz8 currentPage = qlaVar.getCurrentPage();
                if (currentPage == null) {
                    s2bVar = null;
                } else {
                    s2bVar = currentPage.e;
                }
                if (s2bVar != null) {
                    long j2 = qlaVar.c;
                    int i4 = qlaVar.b;
                    if (j2 == xgc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = ne2.w(5, yg7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!s2bVar.c) {
                        str = 0;
                        a8Var = rnaVar.X(2131231897, new jca(s2bVar, runnableArr, (byte) 9), of6.M0(2131750148, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (qlaVar.b()) {
                        rnaVar.X(2131231832, new uka(this, (byte) 10), of6.M0(2131750049, str), false, true);
                        z3 = true;
                    }
                    if (qlaVar.e.h()) {
                        if (s2bVar.i().isEmpty() && !currentPage.d) {
                            rnaVar4 = rnaVar;
                        } else {
                            rnaVar.X(2131232801, new uka(this, (byte) 11), of6.M0(2131749983, str), false, true);
                            rnaVar4 = rnaVar;
                        }
                        z3 = true;
                    } else {
                        rnaVar4 = rnaVar;
                    }
                    if (z3) {
                        rnaVar4.I();
                    }
                    a8 J = rnaVar4.J(of6.M0(2131750146, str));
                    a8 J2 = rnaVar4.J(of6.M0(2131750150, str));
                    a8 J3 = rnaVar4.J(of6.M0(2131750145, str));
                    a8 J4 = rnaVar4.J(of6.M0(2131750147, str));
                    if (w) {
                        rnaVar4.I();
                        a8 J5 = rnaVar4.J(of6.M0(2131750152, str));
                        a8Var3 = rnaVar4.J(of6.M0(2131750151, str));
                        a8Var2 = J5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    s2b s2bVar2 = s2bVar;
                    p7a p7aVar = new p7a(a8Var, s2bVar2, J, J2, J3, J4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = p7aVar;
                    p7aVar.run();
                    nz8.j(J, s2bVar2, runnableArr[0], 1);
                    nz8.j(J2, s2bVar2, runnableArr[0], 2);
                    nz8.j(J3, s2bVar2, runnableArr[0], 4);
                    nz8.j(J4, s2bVar2, runnableArr[0], 8);
                    if (w) {
                        nz8.j(a8Var4, s2bVar2, runnableArr[0], 256);
                        nz8.j(a8Var5, s2bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (plaVar = this.a0) != null) {
            int itemsCount = plaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().l4.C2.f()) {
                plaVar2 = plaVar;
                b = 5;
                r11 = 0;
                rnaVar.X(2131232052, new uka(this, (byte) 3), of6.M0(2131746431, null), false, true);
            } else {
                plaVar2 = plaVar;
                b = 5;
                r11 = 0;
            }
            if (itemsCount > 1 && !plaVar2.d()) {
                rnaVar.X(2131232801, new uka(this, (byte) 4), of6.M0(2131746404, r11), false, true);
            }
            if (itemsCount > 0) {
                if (plaVar2.d()) {
                    i2 = 2131746402;
                } else {
                    i2 = 2131746403;
                }
                rnaVar.X(2131232365, new uka(this, b), of6.M0(i2, r11), false, true);
            }
            if (!TextUtils.isEmpty(plaVar2.getCurrentLang())) {
                rnaVar.X(2131232116, new uka(this, (byte) 6), of6.a0(r11, r11, 2131746405, o9c.E0(plaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            rnaVar.X(2131232121, new uka(this, (byte) 7), of6.M0(2131745579, null), false, true);
            rnaVar.I();
            rnaVar.X(2131232191, new uka(this, (byte) 8), of6.M0(2131754383, null), false, true);
            rnaVar.X(2131232116, new uka(this, (byte) 9), of6.M0(2131751547, null), false, true);
            return true;
        } else {
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                rnaVar2 = rnaVar;
                rnaVar2.X(2131231772, new uka(this, (byte) 1), of6.M0(2131744450, null), false, true);
                rnaVar2.I();
            } else {
                rnaVar2 = rnaVar;
                r15 = 1;
            }
            h(rnaVar2);
            if (!uh3.B(j)) {
                if (X1 == null || !X1.bot) {
                    rnaVar2.X(2131232085, new yka(this, i, r15), of6.M0(2131752615, null), false, true);
                    if (this.g1 != null && !s0() && (M0 = yg7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        rnaVar3 = rnaVar;
                        rnaVar3.X(2131232059, new uka(this, (byte) 2), of6.M0(2131747524, null), false, true);
                    } else {
                        rnaVar3 = rnaVar;
                    }
                    ioa[] ioaVarArr = this.w1;
                    if (!j0) {
                        ioa ioaVar = ioaVarArr[0];
                        if (!ioaVar.w || !ioaVar.v) {
                            boolean[] zArr = ioaVar.i;
                            if (zArr[0] && zArr[r15] && ioaVar.l) {
                                return r15;
                            }
                        }
                    }
                    rnaVar3.I();
                    final a8 J6 = rnaVar3.J(of6.M0(2131748396, null));
                    final a8 J7 = rnaVar3.J(of6.M0(2131748395, null));
                    if (j0) {
                        final qoa v1 = v1(i);
                        if (v1 != null && (pbbVar = v1.s) != null) {
                            J6.setChecked(pbbVar.n);
                            J7.setChecked(v1.s.o);
                        }
                        J6.setOnClickListener(new View.OnClickListener(this) {
                            public final toa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final qoa qoaVar = v1;
                                final a8 a8Var6 = J7;
                                final a8 a8Var7 = J6;
                                toa toaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pbb pbbVar2;
                                                pbb pbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                qoa qoaVar2 = qoaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (qoaVar2 != null && (pbbVar2 = qoaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pbbVar2.n = z4;
                                                            pbbVar2.o = z5;
                                                            pbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qoaVar2 != null && (pbbVar3 = qoaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pbbVar3.n = z6;
                                                            pbbVar3.o = z7;
                                                            pbbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pbb pbbVar2;
                                                pbb pbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                qoa qoaVar2 = qoaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (qoaVar2 != null && (pbbVar2 = qoaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pbbVar2.n = z4;
                                                            pbbVar2.o = z5;
                                                            pbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qoaVar2 != null && (pbbVar3 = qoaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pbbVar3.n = z6;
                                                            pbbVar3.o = z7;
                                                            pbbVar3.d(true);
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
                            public final toa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final qoa qoaVar = v1;
                                final a8 a8Var6 = J6;
                                final a8 a8Var7 = J7;
                                toa toaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pbb pbbVar2;
                                                pbb pbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                qoa qoaVar2 = qoaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (qoaVar2 != null && (pbbVar2 = qoaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pbbVar2.n = z4;
                                                            pbbVar2.o = z5;
                                                            pbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qoaVar2 != null && (pbbVar3 = qoaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pbbVar3.n = z6;
                                                            pbbVar3.o = z7;
                                                            pbbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pbb pbbVar2;
                                                pbb pbbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                qoa qoaVar2 = qoaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (qoaVar2 != null && (pbbVar2 = qoaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pbbVar2.n = z4;
                                                            pbbVar2.o = z5;
                                                            pbbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qoaVar2 != null && (pbbVar3 = qoaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pbbVar3.n = z6;
                                                            pbbVar3.o = z7;
                                                            pbbVar3.d(true);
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
                    byte b2 = ioaVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    J6.setChecked(z);
                    byte b3 = ioaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    J7.setChecked(z2);
                    J6.setOnClickListener(new View.OnClickListener(this) {
                        public final toa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = J7;
                            final a8 a8Var7 = J6;
                            final toa toaVar = this.b;
                            switch (b4) {
                                case 0:
                                    toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            toa toaVar2 = toaVar;
                                            switch (b5) {
                                                case 0:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    toaVar2.x();
                                                    return;
                                                default:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    toaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            toa toaVar2 = toaVar;
                                            switch (b5) {
                                                case 0:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    toaVar2.x();
                                                    return;
                                                default:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    toaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    J7.setOnClickListener(new View.OnClickListener(this) {
                        public final toa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final a8 a8Var6 = J6;
                            final a8 a8Var7 = J7;
                            final toa toaVar = this.b;
                            switch (b4) {
                                case 0:
                                    toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            toa toaVar2 = toaVar;
                                            switch (b5) {
                                                case 0:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    toaVar2.x();
                                                    return;
                                                default:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    toaVar2.x();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    toaVar.A1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            toa toaVar2 = toaVar;
                                            switch (b5) {
                                                case 0:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    toaVar2.x();
                                                    return;
                                                default:
                                                    toaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    toaVar2.x();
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
        nna[] nnaVarArr = this.n0;
        nna nnaVar = nnaVarArr[1];
        float f2 = 0.0f;
        if (nnaVar != null && nnaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        nna nnaVar2 = nnaVarArr[0];
        if (nnaVar2 != null && nnaVar2.F == 11) {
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

    public final void L(int i, lc9 lc9Var, boolean z) {
        sna snaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((u86) lc9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((sna) arrayList.get(i2)).b) {
                        snaVar = (sna) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    snaVar = null;
                    break;
                }
            }
            if (snaVar == null) {
                snaVar = (sna) z00.g(1, arrayList);
            }
            if (snaVar != null) {
                v0(i, snaVar.d, snaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        pbb pbbVar;
        pbb pbbVar2;
        this.K1.a();
        cna cnaVar = this.f0;
        if (cnaVar != null && (pbbVar2 = cnaVar.s) != null && pbbVar2 != null) {
            pbbVar2.z(cnaVar.w);
        }
        ola olaVar = this.h0;
        if (olaVar != null && (pbbVar = olaVar.s) != null && pbbVar != null) {
            pbbVar.z(olaVar.w);
        }
        for (soa soaVar : this.m2.values()) {
            roa roaVar = soaVar.c;
            pbb pbbVar3 = roaVar.s;
            if (pbbVar3 != null && pbbVar3 != null) {
                pbbVar3.z(roaVar.w);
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
        nna nnaVar = this.n0[1];
        if (nnaVar == null || nnaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new q88((byte) 12, this, z)).setDuration(420L).setInterpolator(j63.h).start();
    }

    public final void M() {
        nna[] nnaVarArr;
        nna nnaVar;
        boolean z;
        int i;
        rc9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                nnaVarArr = this.n0;
                if (i2 < nnaVarArr.length) {
                    nnaVar = nnaVarArr[i2];
                    if (nnaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    nnaVar = null;
                    break;
                }
            }
            if (nnaVar != null) {
                boolean j0 = j0(nnaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                ioa[] ioaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[j0 ? 1 : 0] = i4;
                    if (!j0) {
                        lka.A(i4);
                    } else if (W(nnaVar.F) >= 5) {
                        lka.E(this.t1);
                    }
                    for (int i5 = 0; i5 < nnaVarArr.length; i5++) {
                        nna nnaVar2 = nnaVarArr[i5];
                        if (nnaVar2 != null && nnaVar2.h != null && (((i = nnaVar2.F) == 0 || j0(i)) && (adapter = nnaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                ioaVarArr[0].g(false);
                            }
                            nnaVarArr[i5].n.setVisibility(8);
                            nnaVarArr[i5].x.x1(iArr[j0 ? 1 : 0]);
                            nnaVarArr[i5].h.c0();
                            nnaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                ol.W3(nnaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < nnaVarArr.length; i6++) {
                            nna nnaVar3 = nnaVarArr[i6];
                            if (nnaVar3.F == this.s1) {
                                View m = nnaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                nna nnaVar4 = nnaVarArr[i6];
                                nnaVar4.x.g1(this.s, (-nnaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    e1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        ioaVarArr[0].g(false);
                    }
                    nnaVar.n.setVisibility(8);
                    nnaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new oma(this, nnaVar, (byte) 0));
                    ofFloat.addListener(new gr1(this, z, j0 ? 1 : 0, nnaVar));
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void M0(int i, View view, s87 s87Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (s87Var != null && !this.r1) {
            tla tlaVar = this.c0;
            if (tlaVar == null || !tlaVar.f) {
                int i5 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i5 = 0;
                String str2 = null;
                pbb pbbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || p()) {
                        if (s87.B0(s87Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                            sparseArrayArr[c].remove(s87Var.e1());
                            if (!s87Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(s87Var.e1(), s87Var);
                                if (!s87Var.s(null, false)) {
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
                        if (view instanceof nka) {
                            nka nkaVar = (nka) view;
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z2 = true;
                            }
                            nkaVar.b(z2, true);
                        } else if (view instanceof yoa) {
                            yoa yoaVar = (yoa) view;
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yoaVar.b(0, z, true);
                        } else if (view instanceof qka) {
                            qka qkaVar = (qka) view;
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z3 = true;
                            }
                            qkaVar.f(z3, true);
                        } else if (view instanceof jka) {
                            jka jkaVar = (jka) view;
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z4 = true;
                            }
                            jkaVar.e(z4, true);
                        } else if (view instanceof sy2) {
                            sy2 sy2Var = (sy2) view;
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z5 = true;
                            }
                            sy2Var.c(z5, true);
                        } else if (view instanceof xoa) {
                            xoa xoaVar = (xoa) view;
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z6 = true;
                            }
                            xoaVar.i(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    zla zlaVar = this.u1;
                    ioa[] ioaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        ioa ioaVar = ioaVarArr[i2];
                        int i7 = i - ioaVar.m;
                        if (i7 >= 0 && i7 < ioaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(ioaVarArr[i2].a, i7, this.m1, this.f1, this.G, zlaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = ioaVarArr[i2].a.indexOf(s87Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(ig4.t(s87Var), 0, 0L, 0L, 0L, zlaVar);
                            } else {
                                PhotoViewer.r0().n1(ioaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, zlaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof nka) {
                                nka nkaVar2 = (nka) view;
                                TLRPC.Document F0 = s87Var.F0();
                                if (nkaVar2.H) {
                                    if (s87Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = ioaVarArr[i2].a.indexOf(s87Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(ig4.t(s87Var), 0, 0L, 0L, 0L, zlaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(ioaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, zlaVar);
                                        return;
                                    }
                                    ol.r2(s87Var, eVar.getParentActivity(), eVar);
                                } else if (!nkaVar2.G) {
                                    s87 message = nkaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    nkaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    nkaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (s87.n1(s87Var.k) != null) {
                                    webPage = s87.n1(s87Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s87Var) == null) {
                                            eVar.createArticleViewer(false).L(s87Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        lx3.D0(eVar, s87Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((qka) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    Y0(str);
                                }
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                        } else if (j0(i2)) {
                            qoa v1 = v1(i2);
                            if (v1 != null) {
                                pbbVar = v1.s;
                            }
                            if (pbbVar != null) {
                                gib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int e1 = s87Var.e1();
                                ecb a = ecb.a(this.n0[0].h);
                                a.e = new ik9(pbbVar, (byte) 28);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = ol.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, e1, pbbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof jka) {
                        ((jka) view).a();
                    }
                }
                E1();
            }
        }
    }

    public final void M1() {
        boolean z;
        int i;
        pbb pbbVar;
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
                    s87 s87Var = (s87) sparseArrayArr[0].valueAt(i3);
                    cna cnaVar = this.f0;
                    if (cnaVar != null && (pbbVar = cnaVar.s) != null && !pbbVar.m(s87Var.e1())) {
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
            if (!ol.P1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.D0.setTextSize(18);
            } else {
                this.D0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(s87 s87Var, View view, int i, boolean z) {
        tla tlaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        cna cnaVar;
        pbb pbbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && s87Var != null && ((tlaVar = this.c0) == null || !tlaVar.f)) {
                ol.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((t0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof xoa) {
                        xoa xoaVar = (xoa) view;
                        xoaVar.k(xoaVar.r, xoaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = s87Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean t0 = t0(getClosestTab());
                        by5 L = by5.L(eVar, view);
                        by5 M = L.M();
                        M.b(2131231246, of6.M0(2131753741, null), new wo1(L, (byte) 0), false);
                        M.k();
                        by5.e(M, getStoriesController().A(j, true), hashSet, true, new hs9(this, storyItem2, L, (byte) 20), new iv0(this, hashSet, storyItem2, L, (byte) 21));
                        L.b(2131231772, of6.M0(2131744448, null), new z10(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232365, of6.M0(2131744432, null), new ska(this, s87Var, view, i, (byte) 1), false);
                        if (t0) {
                            int s1 = s1(getClosestTab());
                            String v = getStoriesController().v(s1, j);
                            L.b(2131232801, of6.M0(2131744433, null), new yka(this, s1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232337, of6.M0(2131744434, null), new ska(this, s1, storyItem, v, (byte) 2), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (cnaVar = this.f0) != null && (pbbVar = cnaVar.s) != null) {
                                if (pbbVar.m(storyItem.id)) {
                                    L.b(2131231007, of6.M0(2131744430, null), new Runnable(this) {
                                        public final toa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            toa toaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, toaVar.I1, toaVar.getContext());
                                                    String M0 = of6.M0(2131751444, null);
                                                    pd pdVar = alertDialog$Builder.a;
                                                    pdVar.S = M0;
                                                    pdVar.U = of6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(of6.M0(2131751555, null), new jla(toaVar, storyItem3));
                                                    alertDialog$Builder.g(of6.M0(2131752562, null), new cx9((byte) 29));
                                                    pdVar.show();
                                                    pdVar.h();
                                                    return;
                                                case 1:
                                                    toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    toaVar.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, of6.M0(2131744435, null), new Runnable(this) {
                                        public final toa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            toa toaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, toaVar.I1, toaVar.getContext());
                                                    String M0 = of6.M0(2131751444, null);
                                                    pd pdVar = alertDialog$Builder.a;
                                                    pdVar.S = M0;
                                                    pdVar.U = of6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(of6.M0(2131751555, null), new jla(toaVar, storyItem3));
                                                    alertDialog$Builder.g(of6.M0(2131752562, null), new cx9((byte) 29));
                                                    pdVar.show();
                                                    pdVar.h();
                                                    return;
                                                case 1:
                                                    toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    toaVar.C0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, of6.M0(2131744440, null), new Runnable(this) {
                                public final toa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    toa toaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, toaVar.I1, toaVar.getContext());
                                            String M0 = of6.M0(2131751444, null);
                                            pd pdVar = alertDialog$Builder.a;
                                            pdVar.S = M0;
                                            pdVar.U = of6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(of6.M0(2131751555, null), new jla(toaVar, storyItem3));
                                            alertDialog$Builder.g(of6.M0(2131752562, null), new cx9((byte) 29));
                                            pdVar.show();
                                            pdVar.h();
                                            return;
                                        case 1:
                                            toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            toaVar.C0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, of6.M0(2131751555, null), new Runnable(this) {
                            public final toa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                toa toaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, toaVar.I1, toaVar.getContext());
                                        String M0 = of6.M0(2131751444, null);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.S = M0;
                                        pdVar.U = of6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(of6.M0(2131751555, null), new jla(toaVar, storyItem3));
                                        alertDialog$Builder.g(of6.M0(2131752562, null), new cx9((byte) 29));
                                        pdVar.show();
                                        pdVar.h();
                                        return;
                                    case 1:
                                        toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        toaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        toaVar.C0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.Q = true;
                        L.R = (byte) 3;
                        Point point = ol.q;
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
                    if (s87.B0(s87Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(s87Var.e1(), s87Var);
                    if (!s87Var.s(null, false)) {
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
                        ol.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof nka) {
                        ((nka) view).b(true, true);
                    } else if (view instanceof yoa) {
                        ((yoa) view).b(i, true, true);
                    } else if (view instanceof qka) {
                        ((qka) view).f(true, true);
                    } else if (view instanceof jka) {
                        ((jka) view).e(true, true);
                    } else if (view instanceof sy2) {
                        ((sy2) view).c(true, true);
                    } else if (view instanceof xoa) {
                        ((xoa) view).i(true, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.N1(boolean):void");
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        pla plaVar;
        if (!l0()) {
            return of6.M0(2131752990, null);
        }
        if (z && (plaVar = this.a0) != null) {
            return plaVar.getBotPreviewsSubtitle();
        }
        cna cnaVar = this.f0;
        if (cnaVar != null && cnaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < cnaVar.s.i.size(); i3++) {
                s87 s87Var = (s87) cnaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = s87Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (s87.J4(messageMedia.document)) {
                        i2++;
                    } else if (s87Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return of6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(of6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(of6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (!this.r1) {
            nna[] nnaVarArr = this.n0;
            boolean z = false;
            nna nnaVar = nnaVarArr[0];
            if (nnaVar != null) {
                int i = nnaVar.F;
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
                        lka.A(R);
                    } else if (W(nnaVarArr[0].F) >= 5 || t0(nnaVarArr[0].F)) {
                        lka.E(R);
                    }
                    m(R);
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

    public final nna P(int i) {
        int i2 = 0;
        while (true) {
            nna[] nnaVarArr = this.n0;
            if (i2 < nnaVarArr.length) {
                nna nnaVar = nnaVarArr[i2];
                if (nnaVar != null && nnaVar.F == i) {
                    return nnaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void P0(float f) {
        nna nnaVar;
        int i;
        int i2;
        nna nnaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        nna[] nnaVarArr = this.n0;
        if (i3 != 0 || nnaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                nnaVarArr[0].setTranslationX((-f) * nnaVar2.getMeasuredWidth());
                nnaVarArr[1].setTranslationX(nnaVarArr[0].getMeasuredWidth() - (nnaVarArr[0].getMeasuredWidth() * f));
            } else {
                nnaVarArr[0].setTranslationX(nnaVar.getMeasuredWidth() * f);
                nnaVarArr[1].setTranslationX((nnaVarArr[0].getMeasuredWidth() * f) - nnaVarArr[0].getMeasuredWidth());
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
                nna nnaVar3 = nnaVarArr[0];
                nnaVarArr[0] = nnaVarArr[1];
                nnaVarArr[1] = nnaVar3;
                nnaVar3.setVisibility(8);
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
            nna[] nnaVarArr = this.n0;
            boolean z = false;
            nna nnaVar = nnaVarArr[0];
            if (nnaVar != null) {
                if (!this.n1 || !j0(nnaVar.F)) {
                    int i = nnaVarArr[0].F;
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
                            lka.A(R);
                        } else if (W(nnaVarArr[0].F) >= 5 || t0(nnaVarArr[0].F)) {
                            lka.E(R);
                        }
                        m(R);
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
            i = ol.M(52.0f);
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
        ooa ooaVar = this.h0.x;
        if (ooaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            ooaVar.b(z4);
        }
        ooa ooaVar2 = this.f0.x;
        if (ooaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            ooaVar2.b(z3);
        }
        for (soa soaVar : this.m2.values()) {
            roa roaVar = soaVar.c;
            if (roaVar.s != null) {
                ooa ooaVar3 = roaVar.x;
                if (z && getClosestTab() == soaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ooaVar3.b(z2);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            mma mmaVar = this.M0;
            if (mmaVar != null && mmaVar.a() && getSelectedTab() == 11) {
                i = 2131745583;
            } else {
                i = 2131745551;
            }
            r7Var.setSearchFieldHint(of6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        int i2;
        int i3 = this.d2 + this.e2;
        int X = X(i) + ol.M(54.0f) + i3 + this.p2;
        if (i == 9) {
            i2 = ol.M(64.0f);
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
        nna[] nnaVarArr = this.n0;
        nna nnaVar = nnaVarArr[1];
        if (nnaVar != null && f0(nnaVar.F)) {
            f2 = 0.0f + f;
        }
        nna nnaVar2 = nnaVarArr[0];
        if (nnaVar2 != null && f0(nnaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(int i, long j, e eVar) {
        new u7a(eVar, j, this.p1[1], new jy7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        nna[] nnaVarArr = this.n0;
        nna nnaVar = nnaVarArr[1];
        if (nnaVar != null && p0(nnaVar.F) && nnaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        nna nnaVar2 = nnaVarArr[0];
        if (nnaVar2 != null && p0(nnaVar2.F) && nnaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(int i, long j, e eVar) {
        qj.s0(eVar, of6.M0(2131751555, null), ol.T2(of6.a0(null, null, 2131744438, getStoriesController().v(i, j))), of6.M0(2131751555, null), true, new yc2(this, j, i, (byte) 5));
    }

    public final int W(int i) {
        qoa v1;
        pbb pbbVar;
        if (j0(i) && (v1 = v1(i)) != null && (pbbVar = v1.s) != null) {
            return pbbVar.g();
        }
        return 0;
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        rtb resourceProvider = eVar.getResourceProvider();
        sf sfVar = new sf(this, j, i, (byte) 6);
        Pattern pattern = qj.a;
        qj.O(context, eVar, of6.M0(2131744425, null), of6.M0(2131744424, null), of6.M0(2131744423, null), v, 12, of6.M0(2131745992, null), resourceProvider, sfVar);
    }

    public final int X(int i) {
        float f;
        tla tlaVar = this.c0;
        if (tlaVar != null && (t0(i) || i == 8)) {
            f = tlaVar.getVisibilityFactor() * ol.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void X0(int i, boolean z) {
        nna[] nnaVarArr = this.n0;
        if (nnaVarArr[0].F == i) {
            return;
        }
        nna nnaVar = nnaVarArr[1];
        nnaVar.F = i;
        nnaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean E3 = ol.E3(str);
        e eVar = this.y1;
        if (E3) {
            qj.n0(eVar, str, true, true);
        } else {
            k11.u(eVar.getParentActivity(), str);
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
            nna[] nnaVarArr = this.n0;
            if (i2 >= nnaVarArr.length) {
                break;
            }
            nna nnaVar = nnaVarArr[i2];
            if (nnaVar != null) {
                int i4 = nnaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = nnaVarArr[i2].getTranslationX();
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
        cna cnaVar = this.f0;
        if (cnaVar != null && cnaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().l4.z2.f()) {
                z00.v(of6.G(eVar.getMessagesController().l4.z2.f(), "StoriesPinLimit", new Object[0]), b41.b0(eVar), 2131623982, 36);
                return;
            }
            pbb pbbVar = cnaVar.s;
            int i = pbbVar.c;
            ArrayList arrayList2 = pbbVar.g;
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
            if (arrayList3.size() > yg7.s1(i).l4.z2.f()) {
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
                    pbbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = yg7.s1(i).j1(pbbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ng2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                z00.v(of6.G(eVar.getMessagesController().l4.z2.f(), "StoriesPinLimit", new Object[0]), b41.b0(eVar), 2131623982, 36);
            } else if (z) {
                b41.b0(eVar).I(2131624055, ol.T2(of6.G(arrayList.size(), "StoriesPinned", new Object[0])), of6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                z00.v(of6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), b41.b0(eVar), 2131624061, 36);
            }
        }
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

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            nna[] nnaVarArr = this.n0;
            if (i2 < nnaVarArr.length) {
                nna nnaVar = nnaVarArr[i2];
                if (nnaVar != null) {
                    int i3 = nnaVar.F;
                    if ((z && i == 8 && t0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(nnaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        nna nnaVar;
        pla plaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        pma pmaVar = this.L0;
        SparseIntArray sparseIntArray = pmaVar.P;
        int i4 = pmaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        tla tlaVar = this.c0;
        if (tlaVar != null) {
            if (!t0(closestTab) && closestTab != 8) {
                if (t0(i6) || i6 == 8) {
                    i5 = tlaVar.getCurrentAlbumId();
                }
            } else {
                uoc uocVar = tlaVar.b;
                SparseIntArray sparseIntArray2 = uocVar.c0;
                int i7 = uocVar.G;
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
                nna[] nnaVarArr = this.n0;
                nna nnaVar2 = nnaVarArr[0];
                if (nnaVar2 != null && nnaVar2.F == 13 && (plaVar = this.a0) != null) {
                    rr0 rr0Var = plaVar.n;
                    if (!z) {
                    }
                }
                nna nnaVar3 = nnaVarArr[0];
                qla qlaVar = this.b0;
                if (nnaVar3 != null && nnaVar3.F == 14 && qlaVar != null) {
                    rr0 rr0Var2 = qlaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (nnaVar = nnaVarArr[0]) == null || nnaVar.F != 13) && ((qlaVar == null || !qlaVar.g()) && (tlaVar == null || !tlaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    pmaVar.setEnabled(false);
                    nna nnaVar4 = nnaVarArr[1];
                    nnaVar4.F = i6;
                    nnaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        nnaVarArr[1].setTranslationX(nnaVarArr[0].getMeasuredWidth());
                    } else {
                        nnaVarArr[1].setTranslationX(-nnaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        rtb rtbVar = this.I1;
        if (rtbVar != null) {
            return rtbVar.i(i);
        }
        return wtb.w0(null, i, false);
    }

    public final boolean d0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final void d1(rc9 rc9Var) {
        if (rc9Var instanceof noa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (rc9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            boa boaVar = this.Q;
            if (rc9Var == boaVar) {
                boaVar.r = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pma pmaVar = this.L0;
        if (pmaVar != null) {
            canvas.save();
            canvas.translate(pmaVar.getX(), pmaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        lma lmaVar = this.U0;
        if (lmaVar != null) {
            int i = lmaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(lmaVar.getX(), lmaVar.getY());
                lmaVar.setDrawOverlay(true);
                lmaVar.draw(canvas);
                lmaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof nna) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            nna[] nnaVarArr = this.n0;
            float top = nnaVarArr[0].getTop();
            tla tlaVar = this.c0;
            if (tlaVar != null && ((i = nnaVarArr[0].F) == 8 || t0(i))) {
                top -= tlaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + ol.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e(View view) {
        nna[] nnaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(nnaVarArr[0]), indexOfChild(nnaVarArr[1])) + 1, sye.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        s87 s87Var;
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
                if (num.intValue() > 0 && (s87Var = (s87) sparseArrayArr[i].get(num.intValue())) != null && (message = s87Var.k) != null && message.noforwards) {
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
            nna[] nnaVarArr = this.n0;
            if (i2 < nnaVarArr.length) {
                xla xlaVar = nnaVarArr[i2].h;
                if (xlaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < xlaVar.getChildCount(); i5++) {
                        View childAt = xlaVar.getChildAt(i5);
                        if (childAt instanceof xoa) {
                            xoa xoaVar = (xoa) childAt;
                            int messageId = xoaVar.getMessageId();
                            i4 = xoaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof nka) {
                            nka nkaVar = (nka) childAt;
                            int e1 = nkaVar.getMessage().e1();
                            i4 = nkaVar.getTop();
                            i3 = e1;
                        }
                        if (childAt instanceof jka) {
                            jka jkaVar = (jka) childAt;
                            i3 = jkaVar.getMessage().e1();
                            i4 = jkaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = nnaVarArr[i2].F;
                        int i7 = -1;
                        if (j0(i6)) {
                            qoa v1 = v1(i6);
                            if (v1 != null && v1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= v1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((s87) v1.s.i.get(i8)).e1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            ioa[] ioaVarArr = this.w1;
                            if (i6 < ioaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= ioaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((s87) ioaVarArr[i6].a.get(i9)).e1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = ioaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((u86) xlaVar.getLayoutManager()).g1(i, (-nnaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                nna nnaVar = nnaVarArr[i2];
                                nnaVar.r.g1(i, (-nnaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) of6.M0(2131746416, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new mo2(2131231151, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) of6.M0(2131744452, null));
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
        pma pmaVar;
        if (!this.P1 && (pmaVar = this.L0) != null) {
            pmaVar.g(null, i, pmaVar.Q.get(i));
        }
    }

    public final void g(rna rnaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = lhc.p(yg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = ne2.K(yg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        my6.u(sb, yg7.s1(eVar.getCurrentAccount()).N2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        rnaVar.X(2131231764, new hs9(this, sb2, eVar, (byte) 19), of6.M0(2131744431, null), false, true);
    }

    public final void g0() {
        ol.r(this.P0);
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
        this.O0.playTogether(ObjectAnimator.ofFloat(em1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(em1Var, View.TRANSLATION_Y, (-ol.M(48.0f)) + this.R0));
        this.O0.setInterpolator(j63.g);
        this.O0.addListener(new sma(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        int i2;
        pma pmaVar = this.L0;
        if (pmaVar != null) {
            if (t0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            pmaVar.i(f, i2);
        }
        tla tlaVar = this.c0;
        if (tlaVar != null) {
            uoc uocVar = tlaVar.b;
            if (t0(i)) {
                uocVar.g(f, s1(i));
            } else if (i == 8) {
                uocVar.g(f, 0);
            }
        }
    }

    public SparseArray<s87> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        nna nnaVar;
        nna nnaVar2;
        boolean z;
        boolean z2;
        pbb pbbVar;
        pbb pbbVar2;
        float f = 1.0f;
        nna[] nnaVarArr = this.n0;
        if (nnaVarArr != null && (nnaVar = nnaVarArr[0]) != null && (nnaVar2 = nnaVarArr[1]) != null && nnaVar.w != null && nnaVar2.w != null) {
            int i = nnaVar.F;
            int i2 = nnaVar2.F;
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
                float visibilityFactor = 1.0f - nnaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - nnaVarArr[1].w.getVisibilityFactor();
                qoa v1 = v1(nnaVarArr[0].F);
                if (i == 8 || (v1 != null && (pbbVar2 = v1.s) != null && pbbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                qoa v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (pbbVar = v12.s) == null || pbbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return ol.S1(visibilityFactor, f, Math.abs(nnaVarArr[0].getTranslationX() / nnaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        nna[] nnaVarArr = this.n0;
        nna nnaVar = nnaVarArr[1];
        if (nnaVar != null && nnaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return nnaVarArr[1].F;
            }
            if (Math.abs(nnaVarArr[1].getTranslationX()) < nnaVarArr[1].getMeasuredWidth() / 2.0f) {
                return nnaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public lc9 getCurrentListView() {
        ana anaVar;
        nna nnaVar = this.n0[0];
        int i = nnaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (anaVar = this.W) != null) {
            return anaVar.a.A0;
        }
        return nnaVar.h;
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

    public n79 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        tla tlaVar = this.c0;
        if (tlaVar != null && currentTabId == 8) {
            int currentAlbumId = tlaVar.getCurrentAlbumId();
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
            nna[] nnaVarArr = this.n0;
            if (i < nnaVarArr.length) {
                nna nnaVar = nnaVarArr[i];
                if (nnaVar != null) {
                    f = ((1.0f - Math.abs(nnaVar.getTranslationX() / getWidth())) * nnaVar.F) + f;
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
        pma pmaVar = this.L0;
        arrayList.add(new wub(pmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.wi));
        arrayList.add(new wub(pmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.vi));
        arrayList.add(new wub(pmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.yi));
        lma lmaVar = this.U0;
        if (lmaVar != null) {
            arrayList.add(new wub(lmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.v7));
            arrayList.add(new wub(lmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.u7));
            arrayList.add(new wub(lmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.y7));
            arrayList.add(new wub(lmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.A7));
        }
        final int i3 = 0;
        while (true) {
            nna[] nnaVarArr = this.n0;
            if (i3 < nnaVarArr.length) {
                vub vubVar = new vub() {
                    @Override
                    public final void b() {
                        nna[] nnaVarArr2 = toa.this.n0;
                        int i4 = i3;
                        xla xlaVar = nnaVarArr2[i4].h;
                        if (xlaVar != null) {
                            int childCount = xlaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = nnaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof yoa) {
                                    yoa yoaVar = (yoa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        yoaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof k09) {
                                    ((k09) childAt).z(0);
                                } else if (childAt instanceof ugc) {
                                    ((ugc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new wub(nnaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
                arrayList.add(new wub(nnaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
                arrayList.add(new wub(nnaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
                int i4 = wtb.h6;
                arrayList.add(new wub(nnaVarArr[i3].h, 0, new Class[]{te6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, i4));
                arrayList.add(new wub(nnaVarArr[i3].h, 0, new Class[]{ugc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, vubVar, wtb.n6));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.O7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.P7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.Q7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.R7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.S7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.T7));
                arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.U7));
                int i5 = wtb.i7;
                arrayList.add(new wub(nnaVarArr[i3].h, 8192, new Class[]{nka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
                int i6 = wtb.k7;
                arrayList.add(new wub(nnaVarArr[i3].h, 16384, new Class[]{nka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
                arrayList.add(new wub(nnaVarArr[i3].h, 8, new Class[]{nka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
                arrayList.add(new wub(nnaVarArr[i3].h, 0, new Class[]{te6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, i4));
                arrayList.add(new wub(nnaVarArr[i3].h, 8192, new Class[]{jka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
                arrayList.add(new wub(nnaVarArr[i3].h, 16384, new Class[]{jka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
                arrayList.add(new wub(nnaVarArr[i3].h, 8192, new Class[]{qka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
                arrayList.add(new wub(nnaVarArr[i3].h, 16384, new Class[]{qka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
                arrayList.add(new wub(nnaVarArr[i3].h, 8192, new Class[]{yoa.class}, (Paint) null, (Drawable[]) null, vubVar, i5));
                arrayList.add(new wub(nnaVarArr[i3].h, 16384, new Class[]{yoa.class}, (Paint) null, (Drawable[]) null, vubVar, i6));
                arrayList.add(new wub(nnaVarArr[i3].h, 0, new Class[]{sy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (vub) null, wtb.Ci));
                arrayList.add(new wub(nnaVarArr[i3].h, 8192, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, vubVar, i5));
                arrayList.add(new wub(nnaVarArr[i3].h, 16384, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, vubVar, i6));
                arrayList.add(new wub(nnaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (vub) null, wtb.b7));
                arrayList.add(new wub(nnaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
                arrayList.add(new wub(nnaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(rna rnaVar) {
        float f;
        final View[] viewArr = {rnaVar.X(2131232446, new Runnable(this) {
            public final toa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                toa toaVar = this.b;
                switch (b) {
                    case 0:
                        toaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        toaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, of6.M0(2131748393, null), false, false), rnaVar.X(2131232447, new Runnable(this) {
            public final toa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                toa toaVar = this.b;
                switch (b) {
                    case 0:
                        toaVar.O1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        toaVar.P1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, of6.M0(2131748392, null), false, false)};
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
            nna[] nnaVarArr = this.n0;
            if (i < nnaVarArr.length) {
                nna nnaVar = nnaVarArr[i];
                if (nnaVar.F != 7 || nnaVar.h.getAdapter() == null || nnaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    fna fnaVar = this.d0;
                    fnaVar.d = chatFull;
                    fnaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < nnaVarArr.length; i2++) {
                    nna nnaVar2 = nnaVarArr[i2];
                    if (nnaVar2.F == 7 && nnaVar2.h.getAdapter() != null) {
                        ol.q2(nnaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void i(xla xlaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = xlaVar.getChildCount();
        kn4 kn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = xlaVar.getChildAt(i2);
            if (childAt instanceof kn4) {
                kn4Var = childAt;
            }
        }
        if (kn4Var != null) {
            xlaVar.removeView(kn4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new uma(this, xlaVar, sparseBooleanArray, kn4Var, i));
    }

    public boolean i0() {
        return !(this instanceof ki5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        nna[] nnaVarArr;
        boolean z;
        boolean z2;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        qla qlaVar = this.b0;
        if (qlaVar != null) {
            if (qlaVar.M != i2 || qlaVar.N != i3) {
                qlaVar.M = i2;
                qlaVar.N = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                qlaVar.setClipChildren(z);
                rr0 rr0Var = qlaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rr0Var.setClipChildren(z2);
                qlaVar.n();
            }
            F1();
        }
        for (nna nnaVar : this.n0) {
            if (nnaVar != null) {
                nnaVar.setClipChildren(false);
                H1(nnaVar);
                setPageOverscan(nnaVar.h);
                setPageOverscan(nnaVar.n);
                int paddingTop = nnaVar.h.getPaddingTop();
                xla xlaVar = nnaVar.h;
                int paddingLeft = xlaVar.getPaddingLeft();
                xla xlaVar2 = nnaVar.h;
                int T = T(nnaVar.F);
                xlaVar2.h3 = T;
                int paddingRight = nnaVar.h.getPaddingRight();
                xla xlaVar3 = nnaVar.h;
                int S = S(s0());
                xlaVar3.i3 = S;
                xlaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - nnaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    ol.K(nnaVar.h, new xka(nnaVar, paddingTop2, (byte) 1));
                }
                nnaVar.w.setPadding(0, i, 0, i4);
                ana anaVar = this.W;
                if (anaVar != null && anaVar.getParent() == nnaVar) {
                    k1(ol.M(56.0f) + i, anaVar);
                }
                pla plaVar = this.a0;
                if (plaVar != null && plaVar.getParent() == nnaVar) {
                    k1(i, plaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        int i;
        n79 n79Var = this.v0;
        if (n79Var != null && this.Z1 != z) {
            this.Z1 = z;
            if (!z && n79Var.getAnimatedDrawable().b0 < 20) {
                n79Var.getAnimatedDrawable().L(0);
            } else {
                k79 animatedDrawable = n79Var.getAnimatedDrawable();
                if (this.Z1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            n79Var.getAnimatedDrawable().start();
        }
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        ara araVar = this.I;
        if (araVar != null) {
            araVar.Z(i, z);
        }
    }

    @Override
    public final void k(mh3 mh3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(mh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            gib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = mh3Var.getDialogId();
            ecb a = ecb.a((lc9) mh3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = ol.M(68.0f);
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

    @Override
    public final boolean l() {
        return false;
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = yg7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    public void l1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            ara araVar = this.I;
            if (araVar != null) {
                if (z) {
                    M1();
                    araVar.g0();
                } else {
                    araVar.M();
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
            this.R1.addListener(new s6a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    public final void m(int i) {
        int i2;
        nna P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.G0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            mna mnaVar = P.n;
            if (j0) {
                mnaVar.setAdapter(w1(this.s1));
            } else {
                mnaVar.setAdapter(this.L);
            }
            mna mnaVar2 = P.n;
            int paddingLeft = mnaVar2.getPaddingLeft();
            mna mnaVar3 = P.n;
            int T = T(P.F);
            mnaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            mna mnaVar4 = P.n;
            int S = S(s0());
            mnaVar4.i3 = S;
            mnaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                nna[] nnaVarArr = this.n0;
                if (i3 >= nnaVarArr.length) {
                    break;
                }
                nna nnaVar = nnaVarArr[i3];
                if (nnaVar != null && ((i2 = nnaVar.F) == 0 || j0(i2))) {
                    ol.W3(nnaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new oma(this, P, (byte) 1));
            ofFloat.addListener(new jx0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(j63.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 != null && (eVar = this.y1) != null) {
            return ne2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((ol.M(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(ol.M(52.0f) + i + i2, this.N0);
        k1(ol.M(4.0f) + i + i2, this.M0);
        k1(ol.M(48.0f) + i + i2, this.c0);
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
            nna[] nnaVarArr = this.n0;
            if (i >= nnaVarArr.length) {
                return false;
            }
            nna nnaVar = nnaVarArr[i];
            if (nnaVar != null) {
                xla xlaVar = nnaVar.h;
                if (xlaVar == null || !xlaVar.e0()) {
                    mna mnaVar = nnaVarArr[i].n;
                    if (mnaVar != null && mnaVar.e0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.n1(int, boolean):void");
    }

    public final boolean o0() {
        qla qlaVar = this.b0;
        if (qlaVar == null || !qlaVar.g()) {
            tla tlaVar = this.c0;
            if (tlaVar != null && tlaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        tla tlaVar = this.c0;
        if (s1 != i) {
            if (tlaVar != null) {
                tlaVar.b.e(i, tlaVar.d.i(i));
                return;
            }
            return;
        }
        tlaVar.setReorderingAlbums(true);
        soa t1 = t1(i);
        nna P = P(t1.a);
        if (P == null) {
            return;
        }
        xla xlaVar = P.h;
        for (int i2 = 0; i2 < xlaVar.getChildCount(); i2++) {
            View childAt = xlaVar.getChildAt(i2);
            if (childAt instanceof xoa) {
                ((xoa) childAt).l(true, true);
            }
        }
        roa roaVar = t1.c;
        if (roaVar != null && !roaVar.y) {
            roaVar.y = true;
        }
        G1(true);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            nna[] nnaVarArr = this.n0;
            if (i < nnaVarArr.length) {
                xla xlaVar = nnaVarArr[i].h;
                if (xlaVar != null) {
                    xlaVar.getViewTreeObserver().addOnPreDrawListener(new vma(this, i, (byte) 0));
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
        toa toaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        hna hnaVar = this.G1;
        if (hnaVar.e() != null) {
            i3 = hnaVar.e().getHeight();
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
                if (childAt instanceof nna) {
                    toaVar = this;
                    i4 = i;
                    toaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    xla xlaVar = ((nna) childAt).h;
                    xlaVar.setPadding(0, xlaVar.f3, 0, xlaVar.g3);
                } else {
                    toaVar = this;
                    i4 = i;
                    i5 = i2;
                    toaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = toaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                toaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = toaVar;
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
                    ek5 ek5Var = this.H1;
                    if (ek5Var != null) {
                        ek5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= ol.M(90.0f) + this.d2) {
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
                    nna[] nnaVarArr = this.n0;
                    if (z3 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!b1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            nnaVarArr[0].setTranslationX(0.0f);
                            nna nnaVar = nnaVarArr[1];
                            if (this.k1) {
                                i2 = nnaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -nnaVarArr[0].getMeasuredWidth();
                            }
                            nnaVar.setTranslationX(i2);
                            g1(0.0f, nnaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= ol.a1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            b1(motionEvent, z2);
                        }
                    } else if (this.A1) {
                        nnaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            nnaVarArr[1].setTranslationX(nnaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            nnaVarArr[1].setTranslationX(x - nnaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / nnaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, nnaVarArr[1].F);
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
            TLRPC.User X1 = yg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            return this.G1.Y();
        }
        if (!q0() && i != 0 && !j0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void p1(boolean z) {
        nna[] nnaVarArr;
        nna nnaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                nnaVarArr = this.n0;
                if (i < nnaVarArr.length) {
                    int i2 = nnaVarArr[i].F;
                    if (i2 == 0 || j0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    nnaVar = null;
                    break;
                }
            }
            nnaVar = nnaVarArr[i];
            if (nnaVar != null) {
                int i3 = nnaVar.F;
                this.s1 = i3;
                boolean j0 = j0(i3);
                int[] iArr = this.p1;
                int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
                this.t1 = R;
                if (R != iArr[j0 ? 1 : 0]) {
                    if (!this.n1 || !j0(this.s1)) {
                        nnaVar.n.setVisibility(0);
                        boolean j02 = j0(this.s1);
                        mna mnaVar = nnaVar.n;
                        if (j02) {
                            mnaVar.setAdapter(w1(this.s1));
                        } else {
                            mnaVar.setAdapter(this.L);
                        }
                        mna mnaVar2 = nnaVar.n;
                        mnaVar2.setPadding(mnaVar2.getPaddingLeft(), T(this.s1), nnaVar.n.getPaddingRight(), S(s0()));
                        nnaVar.r.x1(R);
                        nnaVar.n.c0();
                        nnaVar.r.O = new nma(this, nnaVar, (byte) 0);
                        ol.W3(nnaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (nna nnaVar2 : nnaVarArr) {
                                if (nnaVar2.F == this.s1) {
                                    nnaVar2.r.g1(this.s, this.w - nnaVar2.n.getPaddingTop());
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
        return !(this instanceof ki5);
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
            nna[] nnaVarArr = this.n0;
            if (i < nnaVarArr.length) {
                int childCount = nnaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = nnaVarArr[i].h.getChildAt(i2);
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

    public boolean r0() {
        return false;
    }

    public final void r1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        nna nnaVar;
        nna nnaVar2;
        int measuredWidth2;
        nna nnaVar3;
        nna nnaVar4;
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
                nna[] nnaVarArr = this.n0;
                float x = nnaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < nnaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new cja(this, (byte) 1));
                boolean z3 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nnaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nnaVarArr[1], property, nnaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nnaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nnaVarArr[1], property, -nnaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = nnaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nnaVarArr[0], property, -nnaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(nnaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nnaVarArr[0], property, nnaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(nnaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (ol.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new sma(this, (byte) 1));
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
        nna nnaVar;
        nna[] nnaVarArr = this.n0;
        if (nnaVarArr != null && (nnaVar = nnaVarArr[0]) != null) {
            boolean j0 = j0(nnaVar.F);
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
        soa u1 = u1(i);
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
                    ioa[] ioaVarArr = this.w1;
                    if (i2 >= ioaVarArr.length) {
                        break;
                    }
                    if (ioaVarArr[i2].b[1].size() == 0) {
                        ioa ioaVar = ioaVarArr[i2];
                        ioaVar.j[1] = this.g1.migrated_from_max_id;
                        ioaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            pma pmaVar = this.L0;
            if (pmaVar != null) {
                if (k0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                pmaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(ek5 ek5Var) {
        this.H1 = ek5Var;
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
            nna[] nnaVarArr = this.n0;
            if (i6 >= nnaVarArr.length) {
                break;
            }
            nnaVarArr[i6].setTranslationY(this.O1);
            i6++;
        }
        ul3 ul3Var = this.S0;
        if (ul3Var != null) {
            if (ul3Var != null) {
                ul3Var.setTranslationY(this.O1);
            }
        } else {
            lma lmaVar = this.U0;
            if (lmaVar != null) {
                lmaVar.setTranslationY(ol.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        em1 em1Var = this.N0;
        if (em1Var.getTag() == null) {
            i5 = -ol.M(48.0f);
        }
        em1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesGlassEngine(d25 d25Var) {
        nna[] nnaVarArr;
        this.h2 = d25Var;
        qla qlaVar = this.b0;
        if (qlaVar != null) {
            qlaVar.setGlassEngine(d25Var);
        }
        for (nna nnaVar : this.n0) {
            if (nnaVar != null) {
                nnaVar.h.setCaptureSectionsDecoratorAllowed(true);
                d25Var.b(nnaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            nna[] nnaVarArr = this.n0;
            if (nnaVarArr != null) {
                for (nna nnaVar : nnaVarArr) {
                    if (nnaVar != null) {
                        xla xlaVar = nnaVar.h;
                        int paddingLeft = xlaVar.getPaddingLeft();
                        xla xlaVar2 = nnaVar.h;
                        int i2 = xlaVar2.f3;
                        int paddingRight = xlaVar2.getPaddingRight();
                        xla xlaVar3 = nnaVar.h;
                        int S = S(s0());
                        xlaVar3.i3 = S;
                        xlaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
                nna[] nnaVarArr = this.n0;
                if (i < nnaVarArr.length) {
                    D1(nnaVarArr[i], true);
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
            nna[] nnaVarArr = this.n0;
            if (i2 >= nnaVarArr.length) {
                break;
            }
            int measuredHeight = getMeasuredHeight();
            if (nnaVarArr[i2].F == 8) {
                f = 280.0f;
            } else {
                f = 120.0f;
            }
            float f2 = (-(measuredHeight - Math.max(i, ol.M(f)))) / 2.0f;
            nnaVarArr[i2].w.setTranslationY(f2);
            nnaVarArr[i2].s.setTranslationY(-f2);
            i2++;
        }
        pla plaVar = this.a0;
        if (plaVar != null) {
            plaVar.setVisibleHeight(i);
        }
        qla qlaVar = this.b0;
        if (qlaVar != null) {
            qlaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        nna nnaVar;
        nna[] nnaVarArr = this.n0;
        if (nnaVarArr != null && (nnaVar = nnaVarArr[0]) != null && (!this.n1 || !j0(nnaVar.F))) {
            boolean j0 = j0(nnaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final soa t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        soa soaVar = (soa) hashMap.get(valueOf);
        if (soaVar == null) {
            soa soaVar2 = new soa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), soaVar2);
            this.n2.put(Integer.valueOf(soaVar2.a), Integer.valueOf(i));
            return soaVar2;
        }
        return soaVar;
    }

    public final boolean u0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !t0(getClosestTab())) || !this.F1)) {
            qla qlaVar = this.b0;
            if (qlaVar == null || !qlaVar.g()) {
                tla tlaVar = this.c0;
                if ((tlaVar == null || !tlaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final soa u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (soa) this.m2.get(num);
    }

    @Override
    public final void updateColors() {
        nna[] nnaVarArr;
        try {
            this.J1.a(c0(wtb.d6));
            de0 de0Var = this.G0;
            if (de0Var != null) {
                de0Var.a(c0(wtb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(wtb.y8));
            }
            B1();
            invalidate();
            for (nna nnaVar : this.n0) {
                if (nnaVar != null && nnaVar.M) {
                    nnaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        ioa[] ioaVarArr = this.w1;
        ioaVarArr[i].a.clear();
        ioaVarArr[i].b[0].clear();
        ioaVarArr[i].b[1].clear();
        ioa ioaVar = ioaVarArr[i];
        ioaVar.j[0] = i2;
        ioaVar.i[0] = false;
        ioaVar.l = false;
        ioaVar.m = i3;
        ioaVar.n = (ioaVar.e() - i3) - 1;
        ioa ioaVar2 = ioaVarArr[i];
        if (ioaVar2.n < 0) {
            ioaVar2.n = 0;
        }
        ioaVar2.k = i2;
        ioaVar2.o = true;
        ioaVar2.g = false;
        ioaVar2.p++;
        nna P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                nna[] nnaVarArr = this.n0;
                if (i4 < nnaVarArr.length) {
                    nna nnaVar = nnaVarArr[i4];
                    if (nnaVar.F == i) {
                        nnaVar.x.g1(Math.min(ioaVarArr[i].e() - 1, ioaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final qoa v1(int i) {
        soa u1;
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

    public final void w(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        nna[] nnaVarArr;
        lc9 lc9Var;
        pla plaVar;
        ana anaVar;
        qla qlaVar;
        View[] viewPages;
        for (nna nnaVar : this.n0) {
            if (nnaVar != null && nnaVar.getVisibility() == 0) {
                if (nnaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (yoc.c(nnaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        nnaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (nnaVar.F == 14 && (qlaVar = this.b0) != null && qlaVar.getParent() == nnaVar) {
                    for (View view : qlaVar.h.getViewPages()) {
                        if ((view instanceof jz8) && view.getVisibility() == 0) {
                            wa waVar = ((jz8) view).f;
                            rl0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    if (nnaVar.F == 12 && (anaVar = this.W) != null && anaVar.getParent() == nnaVar) {
                        lc9Var = anaVar.a.A0;
                    } else if (nnaVar.F == 13 && (plaVar = this.a0) != null && plaVar.getParent() == nnaVar) {
                        lc9Var = plaVar.getCurrentListView();
                    } else {
                        lc9Var = nnaVar.h;
                    }
                    if (lc9Var != null && lc9Var.getVisibility() == 0) {
                        rl0.a(lc9Var, canvas, rectF, lc9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final void w0(String str) {
        getStoriesController().q(this.m1, str, new mla(this, (byte) 0));
    }

    public final qoa w1(int i) {
        soa u1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.x():void");
    }

    public final void x0(TL_stories.StoryItem storyItem, qbb qbbVar) {
        getStoriesController().b(qbbVar.a, this.m1, storyItem);
        ol.e3(new jca(this, qbbVar, (byte) 10), 100L);
    }

    public final int x1(rc9 rc9Var) {
        if (rc9Var == this.f0) {
            return 8;
        }
        if (rc9Var == this.h0) {
            return 9;
        }
        for (soa soaVar : this.m2.values()) {
            if (soaVar.c == rc9Var) {
                return soaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        pma pmaVar = this.L0;
        if (!pmaVar.d(pmaVar.getCurrentTabId())) {
            int firstTabId = pmaVar.getFirstTabId();
            pmaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            z1(false);
        }
    }

    public final void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new ow9(this, storyItem, (byte) 7));
    }

    public final int y1(rc9 rc9Var) {
        if (rc9Var == this.g0) {
            return 8;
        }
        if (rc9Var == this.i0) {
            return 9;
        }
        for (soa soaVar : this.m2.values()) {
            if (soaVar.d == rc9Var) {
                return soaVar.a;
            }
        }
        return -1;
    }

    public final void z(defpackage.nna r34, defpackage.lc9 r35, defpackage.u86 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toa.z(nna, lc9, u86):void");
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, by5 by5Var, qbb qbbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(qbbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(qbbVar.a, j, storyItem);
            a0 = of6.a0(null, null, 2131744374, qbbVar.b);
        } else {
            wbb storiesController = getStoriesController();
            int i = qbbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = of6.a0(null, null, 2131744134, qbbVar.b);
        }
        b41.b0(this.y1).Q(2131623990, 36, ol.T2(a0)).j();
        by5Var.v();
    }

    public final void z1(boolean z) {
        nna[] nnaVarArr;
        nna[] nnaVarArr2;
        r7 r7Var;
        gd9 gd9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        gd9 gd9Var2;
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
        gd9 gd9Var3;
        int i8;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        gd9 gd9Var4;
        qla qlaVar = this.b0;
        if (qlaVar != null) {
            qlaVar.i();
        }
        int i13 = 0;
        while (true) {
            nnaVarArr = this.n0;
            if (i13 >= nnaVarArr.length) {
                break;
            }
            nnaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nnaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = ol.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        rc9 adapter = nnaVarArr[z ? 1 : 0].h.getAdapter();
        rc9 rc9Var = this.f0;
        hy5 hy5Var = this.e0;
        if (adapter == rc9Var) {
            hy5Var.h(null);
        }
        boolean z12 = this.Y0;
        ara araVar = this.I;
        hna hnaVar = this.G1;
        a aVar = this.H;
        String str = "";
        boa boaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i14 = 100;
        if (z12 && this.X0) {
            nna nnaVar = nnaVarArr[z ? 1 : 0];
            if (nnaVar.f == null) {
                nnaVar.f = new gd9();
            }
            nna nnaVar2 = nnaVarArr[z ? 1 : 0];
            gd9 gd9Var5 = nnaVar2.f;
            foa foaVar = this.V;
            lna lnaVar = this.m0;
            pna pnaVar = this.k0;
            pna pnaVar2 = this.l0;
            pna pnaVar3 = this.j0;
            if (z) {
                int i15 = nnaVar2.F;
                if (i15 != 0) {
                    gd9Var4 = gd9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || hnaVar.Y())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = nnaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (pnaVar3 != null) {
                                pnaVar3.G(str2, false);
                                if (adapter != pnaVar3) {
                                    d1(adapter);
                                    nnaVarArr[z ? 1 : 0].h.setAdapter(pnaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (pnaVar2 != null) {
                                pnaVar2.G(str2, false);
                                if (adapter != pnaVar2) {
                                    d1(adapter);
                                    nnaVarArr[z ? 1 : 0].h.setAdapter(pnaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (pnaVar != null) {
                                pnaVar.G(str2, false);
                                if (adapter != pnaVar) {
                                    d1(adapter);
                                    nnaVarArr[z ? 1 : 0].h.setAdapter(pnaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (lnaVar != null) {
                                lnaVar.F(str2, false);
                                if (adapter != lnaVar) {
                                    d1(adapter);
                                    nnaVarArr[z ? 1 : 0].h.setAdapter(lnaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (foaVar != null) {
                                foaVar.E(this.Z0, str2);
                                if (adapter != foaVar) {
                                    d1(adapter);
                                    nnaVarArr[z ? 1 : 0].h.setAdapter(foaVar);
                                }
                            }
                        } else if (i16 == 15 && boaVar != null && adapter != boaVar) {
                            d1(adapter);
                            xla xlaVar = nnaVarArr[z ? 1 : 0].h;
                            boaVar.r = xlaVar;
                            xlaVar.setAdapter(boaVar);
                        }
                    }
                }
                this.Y0 = false;
                mma mmaVar = this.M0;
                if (mmaVar != null) {
                    mmaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            gd9Var4 = gd9Var5;
            if (nnaVar2.h != null) {
                int i17 = nnaVar2.F;
                if (i17 == 1) {
                    if (adapter != pnaVar3) {
                        d1(adapter);
                        nnaVarArr[z ? 1 : 0].h.setAdapter(pnaVar3);
                    }
                    pnaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != pnaVar2) {
                        d1(adapter);
                        nnaVarArr[z ? 1 : 0].h.setAdapter(pnaVar2);
                    }
                    pnaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != pnaVar) {
                        d1(adapter);
                        nnaVarArr[z ? 1 : 0].h.setAdapter(pnaVar);
                    }
                    pnaVar.f();
                } else if (i17 == 7) {
                    if (adapter != lnaVar) {
                        d1(adapter);
                        nnaVarArr[z ? 1 : 0].h.setAdapter(lnaVar);
                    }
                    lnaVar.f();
                } else if (i17 == 11) {
                    if (adapter != foaVar) {
                        d1(adapter);
                        nnaVarArr[z ? 1 : 0].h.setAdapter(foaVar);
                    }
                    foaVar.f();
                }
            }
            nnaVarArr2 = nnaVarArr;
            r7Var = r7Var2;
            gd9Var3 = gd9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i5 = 8;
        } else {
            nna nnaVar3 = nnaVarArr[z ? 1 : 0];
            if (nnaVar3.e == null) {
                nnaVar3.e = new gd9();
            }
            nna nnaVar4 = nnaVarArr[z ? 1 : 0];
            gd9 gd9Var6 = nnaVar4.e;
            nnaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = nnaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || t0(i18)) {
                layoutParams.topMargin = ol.M(I0());
            }
            xla xlaVar2 = nnaVarArr[z ? 1 : 0].h;
            int paddingLeft = xlaVar2.getPaddingLeft();
            nna nnaVar5 = nnaVarArr[z ? 1 : 0];
            nnaVarArr2 = nnaVarArr;
            xla xlaVar3 = nnaVar5.h;
            int T = T(nnaVar5.F);
            xlaVar3.h3 = T;
            int paddingRight = nnaVarArr2[z ? 1 : 0].h.getPaddingRight();
            xla xlaVar4 = nnaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            xlaVar4.i3 = S;
            xlaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i19 = nnaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            rc9 rc9Var2 = this.N;
            gna gnaVar = this.S;
            doa doaVar = this.U;
            View view = this.a0;
            ana anaVar = this.W;
            r7Var = r7Var2;
            ioa[] ioaVarArr = this.w1;
            if (i19 == 0) {
                rc9 rc9Var3 = this.K;
                if (adapter != rc9Var3) {
                    d1(adapter);
                    nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var3);
                }
                int i20 = -ol.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                ioa ioaVar = ioaVarArr[0];
                if (ioaVar.h && !ioaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = iArr[0];
                nnaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                gd9Var = ioaVarArr[0].x;
                z4 = z10;
                z2 = false;
            } else {
                if (i19 == 1) {
                    ioa ioaVar2 = ioaVarArr[1];
                    if (ioaVar2.h && !ioaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != rc9Var2) {
                        d1(adapter);
                        nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var2);
                    }
                } else if (i19 == 2) {
                    ioa ioaVar3 = ioaVarArr[2];
                    if (ioaVar3.h && !ioaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    rc9 rc9Var4 = this.O;
                    if (adapter != rc9Var4) {
                        d1(adapter);
                        nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        rc9 rc9Var5 = this.M;
                        if (adapter != rc9Var5) {
                            d1(adapter);
                            nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var5);
                        }
                    } else if (i19 == 4) {
                        ioa ioaVar4 = ioaVarArr[4];
                        if (ioaVar4.h && !ioaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        rc9 rc9Var6 = this.P;
                        if (adapter != rc9Var6) {
                            d1(adapter);
                            nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            rc9 rc9Var7 = this.R;
                            if (adapter != rc9Var7) {
                                d1(adapter);
                                nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != boaVar) {
                                d1(adapter);
                                xla xlaVar5 = nnaVarArr2[z ? 1 : 0].h;
                                boaVar.r = xlaVar5;
                                xlaVar5.setAdapter(boaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != gnaVar) {
                                d1(adapter);
                                nnaVarArr2[z ? 1 : 0].h.setAdapter(gnaVar);
                            }
                        } else if (i19 == 7) {
                            rc9 rc9Var8 = this.d0;
                            if (adapter != rc9Var8) {
                                d1(adapter);
                                nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var8);
                            }
                        } else if (j0(i19)) {
                            rc9 v1 = v1(nnaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                nnaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                nnaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            nna nnaVar6 = nnaVarArr2[z ? 1 : 0];
                            if (nnaVar6.F != 9) {
                                hy5Var.h(nnaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = nnaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                rc9 rc9Var9 = this.T;
                                if (adapter != rc9Var9) {
                                    d1(adapter);
                                    nnaVarArr2[z ? 1 : 0].h.setAdapter(rc9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != doaVar) {
                                    d1(adapter);
                                    nnaVarArr2[z ? 1 : 0].h.setAdapter(doaVar);
                                    hy5 hy5Var2 = doaVar.w;
                                    xla xlaVar6 = nnaVarArr2[z ? 1 : 0].h;
                                    doaVar.s = xlaVar6;
                                    hy5Var2.h(xlaVar6);
                                }
                                gd9Var = doaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (anaVar.getParent() != nnaVarArr2[z ? 1 : 0]) {
                                    ol.C2(anaVar);
                                    nnaVarArr2[z ? 1 : 0].addView(anaVar, sye.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(ol.M(56.0f) + this.d2, anaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != nnaVarArr2[z ? 1 : 0]) {
                                    ol.C2(view);
                                    nnaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (qlaVar != null && qlaVar.getParent() != nnaVarArr2[z ? 1 : 0]) {
                                    ol.C2(qlaVar);
                                    nnaVarArr2[z ? 1 : 0].addView(qlaVar);
                                    nnaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        gd9Var = gd9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    gd9Var = gd9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                gd9Var = gd9Var6;
                z2 = true;
            }
            I1(nnaVarArr2[z ? 1 : 0]);
            if (z2) {
                nnaVarArr2[z ? 1 : 0].h.setSections(false);
                gd9Var2 = gd9Var;
            } else {
                xla xlaVar7 = nnaVarArr2[z ? 1 : 0].h;
                xlaVar7.getClass();
                gd9Var2 = gd9Var;
                uub.l(xlaVar7, 20, wtb.i6, xlaVar7.o2);
                xlaVar7.U2 = false;
                xlaVar7.I2 = null;
                xlaVar7.J2 = null;
                xlaVar7.M2 = 0.0f;
                xlaVar7.N2 = null;
                xlaVar7.O2 = null;
                xlaVar7.K2 = null;
                xb9 xb9Var = xlaVar7.H2;
                if (xb9Var != null) {
                    xlaVar7.t0(xb9Var);
                    xlaVar7.H2 = null;
                }
                wk0 wk0Var = xlaVar7.S2;
                if (wk0Var != null) {
                    xlaVar7.t0(wk0Var);
                    xlaVar7.S2 = null;
                }
            }
            H1(nnaVarArr2[z ? 1 : 0]);
            nna nnaVar7 = nnaVarArr2[z ? 1 : 0];
            int i22 = nnaVar7.F;
            xla xlaVar8 = nnaVar7.h;
            if (i22 == 11) {
                xlaVar8.setItemAnimator(nnaVar7.d);
            } else {
                xlaVar8.setItemAnimator(null);
                if (doaVar != null && nnaVarArr2[z ? 1 : 0].h == doaVar.s) {
                    hy5 hy5Var3 = doaVar.w;
                    doaVar.s = null;
                    hy5Var3.h(null);
                }
            }
            if (anaVar != null && nnaVarArr2[z ? 1 : 0].F != 12 && anaVar.getParent() == nnaVarArr2[z ? 1 : 0]) {
                anaVar.a.onRemoveFromParent();
                nnaVarArr2[z ? 1 : 0].removeView(anaVar);
            }
            if (view != null && nnaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                nna nnaVar8 = nnaVarArr2[z ? 1 : 0];
                if (parent == nnaVar8) {
                    nnaVar8.removeView(view);
                }
            }
            if (qlaVar != null && nnaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = qlaVar.getParent();
                nna nnaVar9 = nnaVarArr2[z ? 1 : 0];
                if (parent2 == nnaVar9) {
                    nnaVar9.removeView(qlaVar);
                }
            }
            int i23 = nnaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !j0(i23) && (i8 = nnaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || hnaVar.Y()) && (i9 = nnaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (araVar != null) {
                            z9 = araVar.N;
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
            int i24 = nnaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!gnaVar.e && !gnaVar.h && gnaVar.d.isEmpty()) {
                    gnaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (j0(i24)) {
                    qoa v12 = v1(nnaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        pbb pbbVar = v12.s;
                        v12.P();
                        jma jmaVar = nnaVarArr2[z ? 1 : 0].w;
                        if (pbbVar != null && (pbbVar.k() || (d0() && pbbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        jmaVar.e(z5, z);
                        if (pbbVar != null && pbbVar.g() > 0 && !q0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i25 = nnaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        ioa ioaVar5 = ioaVarArr[i25];
                        if (!ioaVar5.g && !ioaVar5.i[0] && ioaVar5.a.isEmpty()) {
                            ioaVarArr[i25].g = true;
                            rc9Var2.f();
                            if (i25 == 0) {
                                byte b = ioaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar.getClassGuid(), ioaVarArr[i3].p, null, null);
                            }
                            i3 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i3, this.G, 1, eVar2.getClassGuid(), ioaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i26 = nnaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !t0(i26)) {
                nna nnaVar10 = nnaVarArr2[z ? 1 : 0];
                if (nnaVar10.F == 9) {
                    if (r0()) {
                        nnaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        nnaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        nnaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        nnaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        nnaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        nnaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    nnaVarArr2[z ? 1 : 0].w.d.setText(of6.M0(2131747964, null));
                    ma6 ma6Var = nnaVarArr2[z ? 1 : 0].w.e;
                    if (s0()) {
                        str = of6.M0(2131747965, null);
                    }
                    ma6Var.setText(str);
                    nnaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new tka(this, (byte) 3));
                    i5 = 8;
                } else {
                    nnaVar10.w.b.setVisibility(0);
                    nnaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    nnaVarArr2[z ? 1 : 0].w.d.setText(of6.M0(2131747885, null));
                    nnaVarArr2[z ? 1 : 0].w.e.setText(of6.M0(2131745522, null));
                    i5 = 8;
                    nnaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                nna nnaVar11 = nnaVarArr2[z ? 1 : 0];
                jma jmaVar2 = nnaVar11.w;
                boolean t0 = t0(nnaVar11.F);
                int s1 = s1(nnaVarArr2[z ? 1 : 0].F);
                af0 af0Var = jmaVar2.b;
                a61 a61Var = jmaVar2.f;
                if (!t0 && !r0() && !l0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                af0Var.setVisibility(i4);
                if (t0) {
                    a61Var.setVisibility(0);
                    a61Var.h(of6.M0(2131744448, null), false);
                    i5 = 8;
                } else if (r0()) {
                    i5 = 8;
                    a61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    jmaVar2.setStickerType(11);
                    if (!q0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    a61Var.setVisibility(i6);
                    a61Var.h(f(), false);
                }
                kva kvaVar = jmaVar2.d;
                if (t0) {
                    kvaVar.setText(of6.M0(2131744426, null));
                    jmaVar2.e.setText(of6.M0(2131744427, null));
                } else {
                    if (!q0()) {
                        if (s0()) {
                            i7 = 2131747894;
                        } else {
                            i7 = 2131747865;
                        }
                    } else {
                        i7 = 2131747922;
                    }
                    kvaVar.setText(of6.M0(i7, null));
                    ma6 ma6Var2 = jmaVar2.e;
                    if (s0()) {
                        str = of6.M0(2131747866, null);
                    }
                    ma6Var2.setText(str);
                }
                a61Var.setOnClickListener(new ty8(this, t0, s1, (byte) 1));
            }
            z7 = false;
            nnaVarArr2[z ? 1 : 0].h.setVisibility(0);
            gd9Var3 = gd9Var2;
        }
        int i27 = i14;
        nna nnaVar12 = nnaVarArr2[z ? 1 : 0];
        nnaVar12.b = z4;
        D1(nnaVar12, z7);
        nnaVarArr2[z ? 1 : 0].x.x1(i27);
        nnaVarArr2[z ? 1 : 0].h.c0();
        if (gd9Var3 != null) {
            nnaVarArr2[z ? 1 : 0].h.setRecycledViewPool(gd9Var3);
            nnaVarArr2[z ? 1 : 0].n.setRecycledViewPool(gd9Var3);
        }
        if (this.A0 == 2) {
            if (araVar != null) {
                z11 = araVar.N;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.C0 = true;
                if (araVar != null) {
                    araVar.w(true);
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
