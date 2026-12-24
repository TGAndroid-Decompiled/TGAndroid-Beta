package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_messages_getMessages;
import org.telegram.tlgen.TLMethod_payments_cancelStarGiftOnchainSale;
import org.telegram.tlgen.TLMethod_payments_depositStarGift;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getStarGiftWithdrawalUrl;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.tlgen.TLMethod_payments_transferStarGift;
import org.telegram.tlgen.TLMethod_payments_upgradeStarGift;
import org.telegram.tlgen.TLMethod_payments_withdrawStarGift;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public class o6b extends sz0 implements tw7 {
    public static final int[] B3 = {0, 2000, 3000, 5000, 10000, 15000};
    public s8b A2;
    public View A3;
    public fc7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public a6b J2;
    public boolean K2;
    public z4b L2;
    public boolean M2;
    public an9 N2;
    public final long O1;
    public final int[] O2;
    public final a5b P1;
    public sy0 P2;
    public final w4b Q1;
    public int Q2;
    public final on4 R1;
    public String R2;
    public final View S1;
    public final HashSet S2;
    public o35 T1;
    public final HashSet T2;
    public o35 U1;
    public fo9 U2;
    public final y4b V1;
    public gp2 V2;
    public final k6b W1;
    public boolean W2;
    public final x4b X1;
    public p4b X2;
    public final ud6 Y1;
    public Float Y2;
    public final vvb Z1;
    public q5b Z2;
    public final ud6 a2;
    public ValueAnimator a3;
    public final l61 b2;
    public gp2 b3;
    public final l61 c2;
    public boolean c3;
    public boolean d2;
    public TL_wallet.nftItem d3;
    public e35 e2;
    public b4d e3;
    public final FrameLayout f2;
    public c4d f3;
    public final ud6 g2;
    public TL_wallet.walletTransaction g3;
    public final FrameLayout h2;
    public final LinearLayout h3;
    public final View i2;
    public final TextView i3;
    public final FrameLayout j2;
    public final TextView j3;
    public m6b k2;
    public View k3;
    public boolean l2;
    public n49 l3;
    public final x4b m2;
    public boolean m3;
    public final ec[] n2;
    public Boolean n3;
    public final View o2;
    public boolean o3;
    public final LinearLayout p2;
    public ArrayList p3;
    public final yi2 q2;
    public ArrayList q3;
    public final TextView r2;
    public ArrayList r3;
    public final LinearLayout s2;
    public boolean s3;
    public final yi2 t2;
    public TLRPC.PaymentForm t3;
    public boolean u2;
    public final gp2[] u3;
    public final x4b v2;
    public final y2b v3;
    public final TextView w2;
    public int w3;
    public final x4b x2;
    public Boolean x3;
    public boolean y2;
    public boolean y3;
    public TL_stars.SavedStarGift z2;
    public in5 z3;

    public o6b(Context context, int i, long j, k0c k0cVar, View view) {
        super(context, (e) null, false, false, k0cVar);
        this.l2 = false;
        this.O2 = new int[2];
        this.Q2 = -1;
        this.R2 = "";
        this.S2 = new HashSet();
        this.T2 = new HashSet();
        this.Z2 = new q5b(0, 0);
        this.c3 = true;
        this.u3 = new gp2[1];
        this.v3 = new y2b(this, (byte) 15);
        this.y3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new bm6((byte) 25, context, this);
        a5b a5bVar = new a5b(this, context);
        this.P1 = a5bVar;
        w4b w4bVar = new w4b(this, context);
        this.Q1 = w4bVar;
        w4bVar.setAdapter(new io0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = p0c.b5;
        r1c.h(i2, k0cVar, view2);
        FrameLayout.LayoutParams e = o6f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(w4bVar, o6f.e(-1, -1, 119));
        H(i2);
        bm.F2(this.j1);
        a5bVar.addView(this.j1, o6f.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        x4b x4bVar = new x4b(this, context, (byte) 0);
        this.X1 = x4bVar;
        x4bVar.setOrientation(1);
        x4bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        a5bVar.addView(x4bVar, o6f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.i3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        xu2.r(textView, 1, 40.0f);
        int i4 = p0c.xi;
        r1c.X(textView, i4, k0cVar);
        linearLayout.addView(textView, o6f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.j3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.t6, k0cVar);
        linearLayout.addView(textView2, o6f.t(-1, 20, 1, 0, 3, 0, 0));
        x4bVar.addView(linearLayout, o6f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        ud6 ud6Var = new ud6(context, k0cVar);
        this.Y1 = ud6Var;
        int i5 = p0c.k5;
        r1c.X(ud6Var, i5, k0cVar);
        ud6Var.setTextSize(1, 12.0f);
        ud6Var.setGravity(17);
        ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setDisablePaddingsOffsetY(true);
        x4bVar.addView(ud6Var, o6f.t(-2, -2, 1, 4, -2, 4, 16));
        ud6Var.setVisibility(8);
        vvb vvbVar = new vvb(context, k0cVar);
        this.Z1 = vvbVar;
        x4bVar.addView(vvbVar, o6f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        ud6 ud6Var2 = new ud6(context, k0cVar);
        this.a2 = ud6Var2;
        r1c.X(ud6Var2, i5, k0cVar);
        ud6Var2.setTextSize(1, 12.0f);
        ud6Var2.setGravity(17);
        ud6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        r1c.G(ud6Var2, i4, k0cVar);
        ud6Var2.setDisablePaddingsOffsetY(true);
        ud6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        x4bVar.addView(ud6Var2, o6f.t(-2, -2, 1, 4, 2, 4, 8));
        ud6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i6, k0cVar), 21, 21);
        n1c M = r1c.M(i6);
        linearLayout2.setBackground(W);
        r1c.j(linearLayout2, W, null, M, k0cVar);
        yi2 yi2Var = new yi2(24, k0cVar, context);
        this.t2 = yi2Var;
        int i7 = p0c.b7;
        int i8 = p0c.d7;
        int i9 = p0c.e7;
        yi2Var.b(i7, i8, i9);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, o6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = p0c.d5;
        r1c.X(textView3, i10, k0cVar);
        xu2.p(14.0f, 1, 2131750303, textView3, null);
        linearLayout2.addView(textView3, o6f.t(-2, -2, 16, 9, 0, 0, 0));
        x4bVar.addView(linearLayout2, o6f.t(-2, -2, 1, 0, -4, 0, 4));
        cdf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new v2b(this, (byte) 27));
        linearLayout2.setVisibility(8);
        x4b x4bVar2 = new x4b(this, context, (byte) 1);
        this.m2 = x4bVar2;
        x4bVar2.setOrientation(1);
        x4bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        a5bVar.addView(x4bVar2, o6f.e(-1, -1, 55));
        this.n2 = r6;
        ec ecVar = new ec(k0cVar, context, false);
        ecVar.a(2131231833, wi6.M0(2131749765, null), wi6.M0(2131749264, null));
        x4bVar2.addView(r6[0], o6f.o(-1, -2));
        ec ecVar2 = new ec(k0cVar, context, false);
        ecVar2.a(2131231829, wi6.M0(2131749759, null), wi6.M0(2131749262, null));
        x4bVar2.addView(r6[1], o6f.o(-1, -2));
        ec ecVar3 = new ec(k0cVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231936, wi6.M0(2131749259, null), wi6.M0(2131749260, null));
        x4bVar2.addView(ecVarArr[2], o6f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = p0c.X6;
        r1c.h(i11, k0cVar, view3);
        x4bVar2.addView(view3, o6f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        tx9 W2 = p0c.W(p0c.u0(i6, k0cVar), 6, 6);
        n1c M2 = r1c.M(i6);
        linearLayout3.setBackground(W2);
        r1c.j(linearLayout3, W2, null, M2, k0cVar);
        yi2 yi2Var2 = new yi2(24, k0cVar, context);
        this.q2 = yi2Var2;
        yi2Var2.b(i7, i8, i9);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(false, false);
        yi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(yi2Var2, o6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        r1c.X(textView4, i10, k0cVar);
        xu2.p(14.0f, 1, 2131750311, textView4, null);
        linearLayout3.addView(textView4, o6f.t(-2, -2, 16, 9, 0, 0, 0));
        x4bVar2.addView(linearLayout3, o6f.t(-2, -2, 1, 0, 0, 0, 4));
        cdf.b(linearLayout3, 0.025f, 1.5f);
        x4b x4bVar3 = new x4b(this, context, (byte) 2);
        this.v2 = x4bVar3;
        x4bVar3.setOrientation(1);
        x4bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        a5bVar.addView(x4bVar3, o6f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        r1c.X(textView5, i10, k0cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        x4bVar3.addView(textView5, o6f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        r1c.X(textView6, i10, k0cVar);
        textView6.setTextSize(1, 14.0f);
        nu9.q(textView6, 17, null, 2131749734);
        x4bVar3.addView(textView6, o6f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(k0cVar, context, false);
        ecVar4.a(2131231833, wi6.M0(2131749740, null), wi6.M0(2131749741, null));
        x4bVar3.addView(r6[0], o6f.o(-1, -2));
        ec ecVar5 = new ec(k0cVar, context, false);
        ecVar5.a(2131231811, wi6.M0(2131749738, null), wi6.M0(2131749739, null));
        x4bVar3.addView(r6[1], o6f.o(-1, -2));
        ec ecVar6 = new ec(k0cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231923, wi6.M0(2131749736, null), wi6.M0(2131749737, null));
        x4bVar3.addView(ecVarArr2[2], o6f.o(-1, -2));
        x4b x4bVar4 = new x4b(this, context, (byte) 3);
        this.x2 = x4bVar4;
        x4bVar4.setOrientation(1);
        x4bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        a5bVar.addView(x4bVar4, o6f.e(-1, -1, 55));
        ec ecVar7 = new ec(k0cVar, context, false);
        ecVar7.a(2131231833, wi6.M0(2131749685, null), wi6.M0(2131749686, null));
        x4bVar4.addView(r7[0], o6f.o(-1, -2));
        ec ecVar8 = new ec(k0cVar, context, false);
        ecVar8.a(2131231885, wi6.M0(2131749683, null), wi6.M0(2131749684, null));
        x4bVar4.addView(r7[1], o6f.o(-1, -2));
        ec ecVar9 = new ec(k0cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231807, wi6.M0(2131749681, null), wi6.M0(2131749682, null));
        x4bVar4.addView(ecVarArr3[2], o6f.o(-1, -2));
        x4bVar.setAlpha(1.0f);
        x4bVar2.setAlpha(0.0f);
        x4bVar3.setAlpha(0.0f);
        x4bVar4.setAlpha(0.0f);
        k6b k6bVar = new k6b(context, k0cVar, new y2b(this, (byte) 16), new v2b(this, (byte) 28), new v2b(this, (byte) 29), new i4b(this, (byte) 0), new i4b(this, (byte) 1), new i4b(this, (byte) 2), new i4b(this, (byte) 3), new i4b(this, (byte) 4));
        this.W1 = k6bVar;
        k6bVar.N.c.setOnClickListener(new v2b(this, (byte) 24));
        int i12 = this.s0;
        k6bVar.setPadding(i12, 0, i12, 0);
        a5bVar.addView(k6bVar, o6f.e(-1, -2, 55));
        ys ysVar = this.i1;
        this.F1 = true;
        ysVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        r1c.h(i2, k0cVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        r1c.h(i11, k0cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, o6f.a(-1.0f, 1.0f / bm.p, 55));
        l61 i13 = m0c.i(24, k0cVar, context, true);
        this.b2 = i13;
        i13.i(wi6.M0(2131747424, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        a5bVar.addView(frameLayout, o6f.e(-1, 72, 87));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        this.c2 = l61Var;
        l61Var.i(wi6.M0(2131749635, null), false, true);
        l61Var.setVisibility(8);
        l61Var.setOnClickListener(new v2b(this, (byte) 25));
        FrameLayout.LayoutParams d2 = o6f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(l61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        r1c.h(i2, k0cVar, frameLayout2);
        ud6 ud6Var3 = new ud6(context, null);
        this.g2 = ud6Var3;
        ud6Var3.setTextSize(1, 12.0f);
        r1c.X(ud6Var3, i4, k0cVar);
        r1c.G(ud6Var3, i4, k0cVar);
        ud6Var3.setGravity(17);
        frameLayout2.addView(ud6Var3, o6f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        a5bVar.addView(frameLayout2, o6f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new eq7(this, (byte) 29));
        linearLayout3.setOnClickListener(new v2b(this, (byte) 26));
        on4 on4Var = new on4(context);
        this.R1 = on4Var;
        a5bVar.addView(on4Var, o6f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        a5bVar.addView(frameLayout3, o6f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.F2(this.k1);
        a5bVar.addView(this.k1, o6f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        y4b y4bVar = new y4b(context);
        this.V1 = y4bVar;
        a5bVar.addView(y4bVar, o6f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.o2(new gr9(y4bVar, (byte) 13), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (l38.p(starGift)) {
            gs gsVar = pk7.u1(i).n4;
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !gsVar.s.f;
        }
        return false;
    }

    public static boolean F1(int i, long j) {
        if (j >= 0) {
            if (znc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return bf2.w(5, pk7.u1(i).M0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (znc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
        if (M0 == null || !M0.creator) {
            return false;
        }
        return true;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = qi3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(n));
            if (Z1 != null) {
                TLRPC.EmojiStatus emojiStatus = Z1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(vvb vvbVar, String str, String str2, float f, float f2, k0c k0cVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return vvbVar.g(str, str2, null, null);
        }
        float M = bm.M(f);
        TextView s4bVar = new s4b(vvbVar.getContext(), M);
        s4bVar.setTypeface(bm.r1("fonts/rmono.ttf"));
        int i = 0;
        s4bVar.setTextSize(0, M);
        s4bVar.setLineSpacing(bm.O(f2), 1.0f);
        r1c.X(s4bVar, p0c.A6, k0cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (i < str2.length()) {
            int i3 = i2 / 4;
            int i4 = i2 % 4;
            if (i2 > 0) {
                if (i4 == 0) {
                    str3 = "\n";
                } else {
                    str3 = " ";
                }
                spannableStringBuilder.append((CharSequence) str3);
            }
            int length = spannableStringBuilder.length();
            int i5 = i + 4;
            spannableStringBuilder.append((CharSequence) str2, i, Math.min(str2.length(), i5));
            if (((i3 + i4) & 1) == 1) {
                spannableStringBuilder.setSpan(new fs4(p0c.s6, k0cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        s4bVar.setText(spannableStringBuilder);
        return vvbVar.d(s4bVar, str);
    }

    public static void W0(vvb vvbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = wi6.M0(2131750301, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = wi6.M0(2131750294, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = wi6.M0(2131750302, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        vvbVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e T = LaunchActivity.T();
        if (T == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        T.showAsSheet(eVar, obj);
    }

    public static SpannableStringBuilder k2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new gp2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new gp2(2131231169, 0), 0, spannableString2.length(), 33);
        bm.M2(spannableStringBuilder, spannableString, "👌");
        bm.M2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean l1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        if (savedStarGift != savedStarGift2) {
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                TL_stars.StarGift starGift2 = savedStarGift2.gift;
                if (starGift != starGift2) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) {
                        if (starGift.id == starGift2.id) {
                            return true;
                        }
                        return false;
                    } else if ((starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && savedStarGift.date == savedStarGift2.date) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean m1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique != tL_starGiftUnique2) {
            if (tL_starGiftUnique != null) {
                if (tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static String n1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        wi6 D0 = wi6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return wi6.a0(null, null, 2131742157, r0.format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return j47.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return wi6.M0(2131750104, null);
        }
    }

    public static String y1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return wi6.M0(2131749338, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return wi6.M0(2131749339, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return wi6.M0(2131749341, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return wi6.M0(2131749340, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return fc.K0(i);
        } else {
            return "";
        }
    }

    @Override
    public final boolean A() {
        if (this.Z2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    public final TL_stars.TL_starGiftUnique A1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) q1;
        }
        return null;
    }

    public final boolean A2() {
        if (!l38.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = wi6.M0(2131749818, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131749406, null);
        if (f1()) {
            alertDialog$Builder.j(wi6.M0(2131750346, null), new o3b(this, (byte) 2));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean B() {
        if (this.Z2.c(4) && this.W1.N.j0) {
            return false;
        }
        return this.c0;
    }

    public final boolean B1(boolean z) {
        if (w1(z) == null && x1(z) == null) {
            return false;
        }
        return true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (vu8.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !l38.p(tL_starGiftUnique)) {
            c F = c.F(this.a);
            if (c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        sy0 sy0Var = new sy0(this, (byte) 10);
        this.P2 = sy0Var;
        return sy0Var;
    }

    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, hb5 hb5Var) {
        TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 == null) {
            if (hb5Var != null) {
                hb5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TLMethod_payments_withdrawStarGift tLMethod_payments_withdrawStarGift = new TLMethod_payments_withdrawStarGift();
            tLMethod_payments_withdrawStarGift.keep_on_profile = this.y3;
            tLMethod_payments_withdrawStarGift.stargift = t1;
            tLMethod_payments_withdrawStarGift.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_withdrawStarGift;
        } else {
            TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl2 = new TLMethod_payments_getStarGiftWithdrawalUrl();
            tLMethod_payments_getStarGiftWithdrawalUrl2.stargift = t1;
            tLMethod_payments_getStarGiftWithdrawalUrl2.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_getStarGiftWithdrawalUrl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftWithdrawalUrl, new bk1(this, hb5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, de deVar, r11 r11Var, Runnable runnable) {
        r11Var.d();
        znc h = znc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            Z1(z, r11Var, runnable);
        } else {
            C1(tmppassword2.tmp_password, null, z, new hb5(this, z, r11Var, runnable, deVar));
        }
    }

    @Override
    public final boolean D(MotionEvent motionEvent) {
        if (this.Z2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    public final void D2(int r13, boolean r14, defpackage.n68 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.D2(int, boolean, n68):void");
    }

    @Override
    public final int E0() {
        return bm.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || qi3.n(peer) != znc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        o6b o6bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        pk7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        l61 l61Var = this.b2;
        if (I12) {
            pk7.u1(this.a).x5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            o6bVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!znc.h(this.a).p()) {
                    b41 P = j().P(2131624215, bm.R2(wi6.M0(2131750337, null), -1, 2, new y2b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                pk7 u1 = pk7.u1(this.a);
                l61Var.setLoading(true);
                pk7.u1(this.a).G0().a(p1, new ohc(this, u1, p1, (byte) 8));
                return;
            }
            o6bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            pk7.u1(o6bVar.a).x5(o6bVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        l99 l99Var = o6bVar.W1.J[1];
        if (!I1) {
            i = 2131231107;
            i2 = 2131750336;
        } else {
            i = 2131231108;
            i2 = 2131750339;
        }
        l99Var.a(i, wi6.M0(i2, null), true);
        if (o6bVar.u2) {
            o6bVar.dismiss();
            return;
        }
        n68 n68Var = new n68((byte) 16, o6bVar, z2);
        if (o6bVar.Z2.c(0)) {
            n68Var.run();
        } else {
            o6bVar.D2(0, true, n68Var);
        }
        l61Var.i(wi6.M0(2131747424, null), !o6bVar.c3, true);
        l61Var.g(null, !o6bVar.c3);
        l61Var.setOnClickListener(new v2b(o6bVar, (byte) 16));
    }

    @Override
    public final CharSequence F0() {
        return this.R2;
    }

    public final void F2() {
        FrameLayout frameLayout = this.h2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.j2;
        FrameLayout frameLayout3 = this.f2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.Z2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.Z2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.Z2.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void G2() {
        boolean B1 = B1(false);
        w4b w4bVar = this.Q1;
        w4bVar.setPosition(B1 ? 1 : 0);
        w4bVar.D(false);
        if (this.A2 != null && !B1(true) && this.A2.e() < this.A2.c()) {
            this.A2.a();
        }
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (vu8.B(tL_starGiftUnique) && l38.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.d3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || qi3.n(peer) != znc.h(this.a).e()) {
                    if (!TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.F(this.a).A())) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void H2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        TL_wallet.nftItem nftitem = this.d3;
        LinearLayout linearLayout = this.s2;
        if (nftitem != null && A1 != null) {
            this.Y1.setVisibility(8);
            this.a2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (A1.host_id != null) {
                z = true;
            }
            this.t2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final TL_wallet.nftItem I2() {
        TL_wallet.nftItem nftitem = this.d3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (B2(A1)) {
            return c.F(this.a).g(A1);
        }
        return null;
    }

    public final void J1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.D2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(de deVar, fc7 fc7Var) {
        deVar.dismiss();
        this.G2 = true;
        l2(fc7Var, null);
        super.show();
    }

    public final void L1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.I2 = true;
            n2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            b41 Q = j41.b0(T).Q(2131624012, 36, wi6.M0(2131748221, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        jk jkVar;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!this.b2.R && A1 != null && !D1(this.a, A1) && !H1(A1)) {
            if (l38.p(A1) && !pk7.u1(this.a).n4.B0.f) {
                e T = LaunchActivity.T();
                dismiss();
                if (T != null) {
                    T.presentFragment(new hub());
                }
            } else if (l38.p(A1)) {
                if (this.D2 != null && this.E2 && j != znc.h(this.a).e()) {
                    k25 k25Var = new k25(getContext(), this.H0, A1, j);
                    k25Var.A1 = new cp1(this, k25Var, A1, j, (byte) 9);
                    k25Var.show();
                    return;
                }
                a1(A1, j, null, true, null);
            } else {
                if (A1.resale_ton_only) {
                    jkVar = jk.b;
                } else {
                    jkVar = jk.a;
                }
                jk jkVar2 = jkVar;
                if (this.D2 != null && this.E2 && j != znc.h(this.a).e()) {
                    k25 k25Var2 = new k25(getContext(), this.H0, A1, j);
                    k25Var2.A1 = new up1(this, k25Var2, A1, j, jkVar2, (byte) 3);
                    k25Var2.show();
                    return;
                }
                this.b2.setLoading(true);
                a9b.u(this.a, jkVar2).E(A1, j, null, true, new g3b(this, null, jkVar2, A1, j, null, true));
            }
        }
    }

    public final void N1() {
        p4b p4bVar = this.X2;
        if (p4bVar != null && !p4bVar.I) {
            p4bVar.dismiss();
        }
        String u1 = u1();
        p4b p4bVar2 = new p4b(this, getContext(), u1, u1, this.H0);
        this.X2 = p4bVar2;
        p4bVar2.j2 = new hm8(this, (byte) 21);
        p4bVar2.show();
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.O1():void");
    }

    public final void P1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            j41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getPassword(), new w2b(this, twoStepVerificationActivity, z, (byte) 0), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                l38.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                m0c.x(null, 2131750638, j41.Y(), null);
            } else {
                j41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = wi6.M0(2131749800, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = p0c.d5;
            r1c.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (wi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(bm.W2(wi6.M0(2131749804, null)));
            linearLayout.addView(textView, o6f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231632);
            if (wi6.a0) {
                i2 = bm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = bm.M(9.0f);
            if (wi6.a0) {
                M = 0;
            } else {
                M = bm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            r1c.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (wi6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(bm.W2(wi6.M0(2131749803, null)));
            if (wi6.a0) {
                linearLayout2.addView(textView2, o6f.o(-1, -2));
                linearLayout2.addView(imageView, o6f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, o6f.o(-2, -2));
                linearLayout2.addView(textView2, o6f.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231632);
            if (wi6.a0) {
                i4 = bm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = bm.M(9.0f);
            if (wi6.a0) {
                M2 = 0;
            } else {
                M2 = bm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            r1c.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            r1c.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (wi6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(bm.W2(wi6.M0(2131749802, null)));
            if (wi6.a0) {
                linearLayout3.addView(textView3, o6f.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, o6f.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, o6f.o(-2, -2));
                linearLayout3.addView(textView3, o6f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(wi6.M0(2131749799, null), new ila(this, (byte) 13));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                r1c.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (wi6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                nu9.q(textView4, i7 | 48, null, 2131749801);
                linearLayout.addView(textView4, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(wi6.M0(2131747424, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(deVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    @Override
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (l38.B(A1)) {
            if (f1()) {
                V1();
                return;
            } else {
                l38.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                return;
            }
        }
        fbb.k1(getContext(), this.a, A1, new m4b(this, A1, (byte) 2), this.H0);
    }

    public final void R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.R1():void");
    }

    public final void S1() {
        if (znc.h(this.a).p() && (I1(this.a, A1()) || this.W2)) {
            E2(false);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        TLRPC.Peer peer = A1.owner_id;
        if (peer == null) {
            peer = A1.host_id;
        }
        long n = qi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.w2.setText(wi6.a0(null, null, 2131749733, j47.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749735, null));
        if (!znc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            gp2 gp2Var = this.V2;
            if (gp2Var == null) {
                gp2Var = new gp2(2131232257, 0);
                this.V2 = gp2Var;
            }
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new v2b(this, (byte) 12));
        this.W1.setWearPreview(pk7.u1(this.a).d2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        fc7 fc7Var = this.B2;
        int i2 = 0;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder.a.S = wi6.M0(2131749677, null);
            alertDialog$Builder.a.U = wi6.a0(null, null, 2131749678, wi6.x(i, true));
            o40.v(null, 2131747424, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !pk7.u1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = wi6.M0(2131749692, null);
            alertDialog$Builder2.a.U = wi6.M0(2131749693, null);
            o40.v(null, 2131747424, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                n5b n5bVar = this.W1.N;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    n5bVar.getClass();
                } else {
                    while (true) {
                        l5b[] l5bVarArr = n5bVar.n;
                        if (i2 >= l5bVarArr.length) {
                            break;
                        }
                        l5b l5bVar = l5bVarArr[i2];
                        TL_stars.StarGift starGift = l5bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            l5bVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    n5bVar.e(true);
                }
            }
        }
        this.W1.N.setOnCraft(new e3b(this, (byte) 1));
        if (this.U2 == null) {
            fo9 fo9Var = new fo9(this.a, A1.gift_id);
            this.U2 = fo9Var;
            fo9Var.a();
        }
        this.W1.N.setOnAddGift(new m4b(this, A1, (byte) 1));
        this.W1.N.setOnClose(new j4b(this, (byte) 1));
        this.W1.N.setOnPendingTap(new j4b(this, (byte) 2));
        D2(4, true, null);
    }

    public final j41 U0() {
        iy0 iy0Var = this.c;
        b41.a(iy0Var, new v4b(this, iy0Var));
        return new j41(iy0Var, this.H0);
    }

    public final void U1(long j) {
        if (j > 0 && moc.c(pk7.u1(this.a).a2(j))) {
            j().Q(2131624012, 36, bm.W2(wi6.a0(null, null, 2131743219, qi3.s(j)))).k(false);
        } else {
            new a45(getContext(), this.a, j, null, new b3b(this, (byte) 0)).show();
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && A1.fixed_sale) {
            if (!f1()) {
                return;
            }
            r38 r38Var = new r38(this.a, this.H0, new h3b(this, r5, A1, (byte) 1), getContext());
            r38[] r38VarArr = {r38Var};
            jk jkVar = jk.b;
            long j = A1.getResellAmount(jkVar).b;
            r38Var.q1 = true;
            r38Var.r1 = j;
            r38Var.n1.setText(wi6.M0(2131750176, null));
            if (j > 0) {
                String b = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = r38Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                r38Var.s1 = true;
                editTextBoldCursor.setText(b);
                r38Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            r38Var.z0(r38Var.o1);
            r38VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = wi6.M0(2131750176, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131749545, null);
        alertDialog$Builder.j(wi6.M0(2131750346, null), new o3b(this, (byte) 0));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public final void W1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!f1()) {
            return;
        }
        r38[] r38VarArr = {new r38(this.a, this.H0, new h3b(this, r38VarArr, A1, (byte) 0), getContext())};
        gs gsVar = pk7.u1(this.a).n4;
        r38 r38Var = r38VarArr[0];
        if (A1 != null && A1.onchain_sale) {
            z = A1.fixed_sale;
        } else {
            z = gsVar.t.f;
        }
        r38Var.t1 = z;
        if (!r38Var.q1) {
            TextView textView = r38Var.n1;
            if (z) {
                i = 2131749420;
            } else {
                i = 2131749407;
            }
            textView.setText(wi6.M0(i, null));
        }
        r38Var.z0(r38Var.o1);
        r38VarArr[0].show();
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        a6b a6bVar;
        boolean z2;
        Runnable runnable;
        Runnable zz8Var;
        i61[] i61VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = wi6.M0(2131750301, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = wi6.M0(2131750294, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = wi6.M0(2131750302, null);
            z = false;
        } else {
            return;
        }
        if (!this.K2 && ((a6bVar = this.J2) == null || !a6bVar.o)) {
            boolean[] zArr = new boolean[1];
            h61[] h61VarArr = new h61[1];
            Integer[] numArr = new Integer[1];
            String y1 = y1(starGiftAttribute.rarity, numArr);
            if (this.N2 != null && (q1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                zz8Var = new qma(this, starGiftAttribute, (byte) 16);
            } else if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                zz8Var = new zz8(this, zArr, starGiftAttribute, h61VarArr, (byte) 29);
            } else {
                runnable = null;
                TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                h61VarArr[0] = (h61) ((svb) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof svb) {
                        svb svbVar = (svb) childAt;
                        if (svbVar.getChildCount() > 0 && (svbVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) svbVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (i61 i61Var : (i61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), i61.class)) {
                                    i61Var.n = bm.M(1.0f);
                                    int u0 = p0c.u0(p0c.C6, this.H0);
                                    Integer num = i61Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        i61Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    i61Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new z3b(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        k91 k91Var = new k91(getContext(), p0c.u0(p0c.C6, this.H0));
                        k91Var.setContentDescription(wi6.M0(2131749645, null));
                        k91Var.setOnClickListener(new wsa(f2, (byte) 6));
                        cdf.b(k91Var, 0.15f, 1.5f);
                        viewGroup.addView(k91Var, o6f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new xn3(runnable, (byte) 10));
                    return;
                }
                return;
            }
            runnable = zz8Var;
            TableRow f22 = this.Z1.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
            h61VarArr[0] = (h61) ((svb) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        f6b f6bVar = new f6b(getContext(), this.H0, new e3b(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        vvb vvbVar = this.Z1;
        tableRow.addView(new uvb(vvbVar, M0), layoutParams);
        tableRow.addView(new svb(vvbVar, f6bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        vvbVar.addView(tableRow);
        a6b a6bVar2 = this.J2;
        if (a6bVar2 != null) {
            if (!z) {
                a6bVar2.d = f6bVar;
            }
            if (z) {
                a6bVar2.c = f6bVar;
            }
            if (z) {
                a6bVar2.b = f6bVar;
            }
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            k0c k0cVar = this.H0;
            l61 l61Var = this.b2;
            Objects.requireNonNull(l61Var);
            qc7 qc7Var = new qc7(l61Var, (byte) 8);
            j41 j = j();
            y2b y2bVar = new y2b(this, (byte) 8);
            HashMap hashMap = l38.a;
            if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                TLMethod_payments_cancelStarGiftOnchainSale tLMethod_payments_cancelStarGiftOnchainSale = new TLMethod_payments_cancelStarGiftOnchainSale();
                tLMethod_payments_cancelStarGiftOnchainSale.slug = A1.slug;
                l38.s(context, i, tLMethod_payments_cancelStarGiftOnchainSale, Boolean.valueOf(A1.fixed_sale), k0cVar, qc7Var, j, new qb5(A1, context, i, k0cVar, l38.j(A1), y2bVar), null);
            }
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        k0c k0cVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView, i3, k0cVar, mode);
        if (i2 < 15) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i2 < 15) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        linearLayout.addView(imageView, o6f.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = p0c.l5;
        r1c.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, o6f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232264);
            r1c.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, o6f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T != null && !moc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == znc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            T.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void Z0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            a9b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        TLRPC.Update update = updates.update;
        if (update instanceof TL_update.TL_updateNewMessage) {
            message = ((TL_update.TL_updateNewMessage) update).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    TLRPC.Update update2 = updates.updates.get(i);
                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                        message = ((TL_update.TL_updateNewMessage) update2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    this.K2 = true;
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.SavedStarGift savedStarGift2 = this.z2;
                    savedStarGift2.gift = tL_messageActionStarGiftUnique.gift;
                    savedStarGift2.msg_id = message.id;
                    savedStarGift2.flags = (savedStarGift2.flags | 8) & (-2049);
                    savedStarGift2.saved_id = 0L;
                    savedStarGift2.unsaved = !tL_messageActionStarGiftUnique.saved;
                    savedStarGift2.refunded = tL_messageActionStarGiftUnique.refunded;
                    savedStarGift2.can_upgrade = false;
                    savedStarGift2.can_resell_at = tL_messageActionStarGiftUnique.can_resell_at;
                    savedStarGift2.can_transfer_at = tL_messageActionStarGiftUnique.can_transfer_at;
                    savedStarGift2.can_export_at = tL_messageActionStarGiftUnique.can_export_at;
                    n2(savedStarGift2, this.A2);
                    this.p3 = null;
                    this.K2 = false;
                    s8b s8bVar = this.A2;
                    if (s8bVar != null) {
                        s8bVar.d();
                    } else {
                        a9b.v(this.a, false).M(this.O1);
                    }
                    bm.g3(runnable);
                    return;
                }
            }
            if (this.A2 == null) {
                a9b.v(this.a, false).M(p1());
            }
            this.K2 = true;
            this.z2 = null;
            this.y2 = false;
            fc7 fc7Var = new fc7(this.a, message, false, false);
            fc7Var.X5();
            l2(fc7Var, this.A2);
            this.p3 = null;
            this.K2 = false;
            bm.g3(runnable);
            return;
        }
        a9b.v(this.a, false).M(p1());
        dismiss();
    }

    public final void Z1(boolean z, r11 r11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        vh vhVar = new vh(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.Z = b;
        twoStepVerificationActivity.b0 = vhVar;
        twoStepVerificationActivity.a0 = r1();
        twoStepVerificationActivity.y0(new dra(this, runnable, r11Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, k25 k25Var) {
        j41 j2;
        s8b s8bVar = this.A2;
        if (k25Var != null) {
            iy0 iy0Var = k25Var.c;
            bm.x1(iy0Var.findFocus());
            j2 = new j41(iy0Var, this.H0);
        } else {
            j2 = j();
        }
        l38.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new l3b(this, k25Var, (byte) 0), j2, new m3b(this, k25Var, (byte) 0), new n3b(s8bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void a2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.a2():void");
    }

    public final boolean b1() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (t1() == null) {
            return false;
        }
        fc7 fc7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (fc7Var != null) {
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean Y3 = fc7Var.Y3();
                if (fc7.E0(this.B2.k) == znc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) pk7.u1(this.a).n4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                if (((z || (Y3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !G1(this.a, qi3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g2 = ((int) pk7.u1(this.a).n4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.O1;
                if (G1(i2, j)) {
                    int i3 = this.z2.flags;
                    if (j < 0) {
                        i = 2048;
                    } else {
                        i = 8;
                    }
                    if ((i & i3) != 0 && (i3 & 16) != 0 && (i3 & 2) != 0 && g2 > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, cqc cqcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder W2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
            str = moc.l(Z1);
            user = Z1;
        } else {
            TLRPC.Chat M02 = pk7.u1(i2).M0(Long.valueOf(-j));
            if (M02 == null) {
                str = "";
                user = M02;
            } else {
                str = M02.title;
                user = M02;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new p5b(getContext(), A1, user), o6f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        r1c.X(textView, p0c.d5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            W2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = wi6.K("Gift2TransferPriceText", (int) j2, ',', r1(), qi3.s(j));
            } else {
                a0 = wi6.a0(null, null, 2131749813, r1(), str);
            }
            W2 = bm.W2(a0);
        }
        textView.setText(W2);
        linearLayout.addView(textView, o6f.t(-1, -2, 48, 24, 4, 24, 4));
        vvb vvbVar = new vvb(getContext(), this.H0);
        W0(vvbVar, a9b.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(vvbVar, a9b.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(vvbVar, a9b.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            mj0.h();
            vvbVar.g(wi6.M0(2131749281, null), o40.j("~", mj0.f(A1.value_currency, mj0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(vvbVar, o6f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = fbb.U0(wi6.a0(null, null, 2131749820, Integer.valueOf((int) j2)));
        } else {
            M0 = wi6.M0(2131749821, null);
        }
        alertDialog$Builder.j(M0, new u72(cqcVar, (byte) 3));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !A1.crafted && !l38.p(A1)) {
            if (pk7.u1(this.a).n4.B0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                        return true;
                    }
                }
            }
            if (G1(this.a, qi3.n(A1.owner_id))) {
                fc7 fc7Var = this.B2;
                if (fc7Var != null) {
                    TLRPC.Message message = fc7Var.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    TL_stars.SavedStarGift savedStarGift = this.z2;
                    if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        i = savedStarGift.can_craft_at;
                    } else {
                        return false;
                    }
                }
                int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                if (i > 0 && currentTime >= i) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void c2(long j, cqc cqcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            fc7 fc7Var = this.B2;
            if (fc7Var != null && (message = fc7Var.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                        j2 = tL_messageActionStarGiftUnique.transfer_stars;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        b2(j, j2, null, true, cqcVar);
    }

    public final boolean d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.d1():boolean");
    }

    public final void d2() {
        TL_stars.InputSavedStarGift t1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        boolean z5;
        int i;
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
        if (this.a3 == null && (t1 = t1()) != null) {
            fc7 fc7Var = this.B2;
            long j4 = this.O1;
            if (fc7Var != null) {
                TLRPC.MessageAction messageAction = fc7Var.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    j2 = tL_messageActionStarGift.gift.id;
                    j3 = tL_messageActionStarGift.upgrade_stars;
                    z = tL_messageActionStarGift.name_hidden;
                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j = 0;
                    z3 = tL_messageActionStarGift.peer instanceof TLRPC.TL_peerChannel;
                    str = tL_messageActionStarGift.prepaid_upgrade_hash;
                    if (tL_messageActionStarGift.prepaid_upgrade) {
                        if (qi3.n(tL_messageActionStarGift.from_id) != this.B2.d1()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = tL_messageActionStarGift.upgrade_separate;
                    }
                } else {
                    return;
                }
            } else {
                j = 0;
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    j2 = starGift.id;
                    j3 = savedStarGift.upgrade_stars;
                    if ((starGift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                        z = true;
                    } else {
                        z = false;
                    }
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = savedStarGift.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j4 < 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TL_stars.SavedStarGift savedStarGift2 = this.z2;
                    str = savedStarGift2.prepaid_upgrade_hash;
                    z4 = savedStarGift2.upgrade_separate;
                } else {
                    return;
                }
            }
            TextView textView = this.r2;
            if (z) {
                if (z3) {
                    i = 2131750312;
                } else {
                    i = 2131750313;
                }
                textView.setText(wi6.M0(i, null));
            } else if (z2) {
                textView.setText(wi6.M0(2131750310, null));
            } else {
                textView.setText(wi6.M0(2131750311, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            yi2 yi2Var = this.q2;
            yi2Var.a(z5, false);
            if (this.p3 != null) {
                if (j3 > j || this.t3 != null) {
                    e2();
                    return;
                }
            } else {
                a9b.v(this.a, false).H(j2, new b3b(this, (byte) 2));
            }
            if (j3 <= j && this.t3 == null) {
                this.s3 = true;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pk7.u1(this.a).l1(j4);
                    tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                    tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = by0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new o4b(this, (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.M3;
        k6b k6bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.A2 == ((r8b) objArr[1])) {
                n5b n5bVar = k6bVar.N;
                if (n5bVar == null || !n5bVar.j0) {
                    G2();
                }
            }
        } else if (i == xw7.h4) {
            k6bVar.setInWallet((this.g3 == null && this.d3 == null && B2(A1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.Z2.c(4) && this.W1.N.j0) {
            return;
        }
        fo9 fo9Var = this.U2;
        if (fo9Var != null) {
            fo9Var.b();
            this.U2 = null;
        }
        b41.h(this.c);
        a6b a6bVar = this.J2;
        if (a6bVar != null) {
            a6bVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        boolean z;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        TLRPC.Peer peer;
        if (this.g3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            if (this.d3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || qi3.n(peer) != znc.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = t28.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && pk7.u1(i).n4.B0.f)) {
                long n = qi3.n(A12.owner_id);
                if ((n == 0 || n != znc.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.e2():void");
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.d3 != null || H1(A1) || E1(A1) || (l38.B(A1) && F1(this.a, qi3.n(A1.owner_id)))) {
                gs gsVar = pk7.u1(this.a).n4;
                if (gsVar.B0.f) {
                    if (gsVar.s.f || gsVar.t.f || H1(A1)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!A2() && I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
            ?? obj = new Object();
            obj.a = wi6.M0(2131749814, null);
            obj.b = true;
            obj.e = new k4b(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            e35 e35Var = new e35(context, i, false, yk0.a(i).b(), null, obj, this.H0);
            e35[] e35VarArr = {e35Var};
            e35Var.show();
        }
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.d2 && this.E2 && this.D2 != null && A1 != null && A1.resell_amount != null && z1() == znc.h(this.a).e() && !D1(this.a, A1) && !H1(A1)) {
            return true;
        }
        return false;
    }

    public final void g2(ArrayList arrayList, int i, dv7 dv7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        ir2 ir2Var = new ir2(this, arrayList, i, dv7Var, (byte) 8);
        dv7 dv7Var2 = new dv7(this, tL_starGiftUnique, dv7Var, (byte) 13);
        int i2 = this.a;
        c F = c.F(i2);
        long e = znc.h(i2).e();
        qma qmaVar = new qma(ir2Var, dv7Var2, (byte) 21);
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = pk7.u1(i2).l1(e);
        tLMethod_payments_depositStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_depositStarGift, new tc((byte) 0), new fb5(this, qmaVar, F, i2, e, tL_starGiftUnique, ir2Var, dv7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = wi6.M0(2131750178, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131750179, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(wi6.M0(2131747398, null), new l4b(this, A1, (byte) 1));
        }
        vu8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final void i1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, r11 r11Var, e35 e35Var) {
        boolean z;
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.d3 != null) {
                z = true;
            } else {
                z = false;
            }
            String r1 = r1();
            r11Var.d();
            y3b y3bVar = new y3b(this, j2, r11Var, j, A1, I2, e35Var, z, r1);
            if (stargiftdepositpayload != null) {
                y3bVar.a(stargiftdepositpayload);
                return;
            }
            TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
            tLMethod_payments_depositStarGift.peer = pk7.u1(this.a).l1(j);
            tLMethod_payments_depositStarGift.slug = A1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_payments_depositStarGift, new tc((byte) 0), new sv0(this, r11Var, e35Var, y3bVar, (byte) 16));
        }
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = qi3.q(pk7.u1(this.a).d2(qi3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.R2(wi6.a0(null, null, 2131749954, o40.j("@", q)), -1, 0, new r3b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override
    public j41 j() {
        return new j41(this.j2, this.H0);
    }

    public final void j1(long j, cqc cqcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            } else {
                fc7 fc7Var = this.B2;
                if (fc7Var != null && (message = fc7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = qi3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                        j2 = tL_messageActionStarGiftUnique.transfer_stars;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            long j3 = n;
            if (j2 <= 0) {
                TLMethod_payments_transferStarGift tLMethod_payments_transferStarGift = new TLMethod_payments_transferStarGift();
                tLMethod_payments_transferStarGift.stargift = t1;
                tLMethod_payments_transferStarGift.to_id = pk7.u1(this.a).l1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_transferStarGift, new yw6(this, cqcVar, j, j3, (byte) 2));
                return;
            }
            a9b v = a9b.v(this.a, false);
            if (!v.e) {
                v.o(new zb9(this, v, j, cqcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = pk7.u1(this.a).l1(j);
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = by0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new zg5(this, tL_inputInvoiceStarGiftTransfer, j, j3, cqcVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return i2(starGift.released_by);
        }
        return null;
    }

    @Override
    public final void k0() {
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
    }

    public final void k1() {
        TL_stars.InputSavedStarGift t1;
        long j;
        l61 l61Var = this.b2;
        if (!l61Var.R && (t1 = t1()) != null) {
            fc7 fc7Var = this.B2;
            String str = null;
            long j2 = 0;
            if (fc7Var != null) {
                TLRPC.MessageAction messageAction = fc7Var.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    j = tL_messageActionStarGift.upgrade_stars;
                    if (j <= 0) {
                        str = tL_messageActionStarGift.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    j = savedStarGift.upgrade_stars;
                    if (j <= 0) {
                        str = savedStarGift.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0 || this.t3 != null) {
                l61Var.setLoading(true);
                yi2 yi2Var = this.q2;
                if (i > 0) {
                    TLMethod_payments_upgradeStarGift tLMethod_payments_upgradeStarGift = new TLMethod_payments_upgradeStarGift();
                    tLMethod_payments_upgradeStarGift.keep_original_details = yi2Var.a.q;
                    tLMethod_payments_upgradeStarGift.stargift = t1;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_upgradeStarGift, new nwa(this, t1, (byte) 4));
                    return;
                }
                int i2 = 0;
                a9b v = a9b.v(this.a, false);
                if (!v.e) {
                    v.o(new qma(this, v, (byte) 19));
                    return;
                }
                TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                tLMethod_payments_sendStarsForm.form_id = this.t3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pk7.u1(this.a).l1(this.O1);
                    tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                    tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.t3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new ku0(this, str, t1, j2, (byte) 6));
            }
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            H(p0c.b5);
            k6b k6bVar = this.W1;
            if (k6bVar != null) {
                k6bVar.l();
            }
            gp2 gp2Var = this.b3;
            if (gp2Var != null) {
                Drawable drawable = gp2Var.c;
                if (drawable instanceof l6b) {
                    ((l6b) drawable).d.setColor(p0c.u0(p0c.xi, this.H0));
                    l61 l61Var = this.b2;
                    if (l61Var != null) {
                        l61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void l2(defpackage.fc7 r54, defpackage.s8b r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.l2(fc7, s8b):void");
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, s8b s8bVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        a6b a6bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = s8bVar;
        if (this.g3 == null && tL_starGiftUnique.resell_amount != null && !F1(this.a, qi3.n(tL_starGiftUnique.owner_id)) && !D1(this.a, tL_starGiftUnique) && !H1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.E2 = z;
        if (!this.K2 && (a6bVar = this.J2) != null && a6bVar.o && (tL_starGiftUnique2 = a6bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            a6bVar.a();
            this.J2 = null;
            k6b k6bVar = this.W1;
            k6bVar.b.setAlpha(1.0f);
            k6bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.g3;
        int i = 8;
        ud6 ud6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            ud6Var.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str3, (byte) 0), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            ud6Var.setVisibility(0);
            r1c.X(ud6Var, p0c.k5, this.H0);
        } else {
            f = 0.66f;
            ud6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.g3;
        ud6 ud6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            ud6Var2.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str3, (byte) 1), null), true, bm.M(2.6666667f), bm.M(f)));
            ud6Var2.setVisibility(0);
        } else {
            ud6Var2.setVisibility(8);
        }
        H2();
        if (this.E2) {
            p2(tL_starGiftUnique);
            this.b2.setOnClickListener(new v2b(this, (byte) 18));
        }
        boolean g1 = g1();
        l61 l61Var = this.c2;
        if (l61Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != g1) {
            if (g1) {
                i = 0;
            }
            l61Var.setVisibility(i);
            x4b x4bVar = this.X1;
            int paddingLeft = x4bVar.getPaddingLeft();
            int paddingTop = x4bVar.getPaddingTop();
            int paddingRight = x4bVar.getPaddingRight();
            if (g1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            x4bVar.setPadding(paddingLeft, paddingTop, paddingRight, bm.M(f2));
        }
        if (this.c3) {
            D2(0, false, null);
            this.i1.m0(1);
            this.c3 = false;
        }
        G2();
    }

    public final void n2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r36, defpackage.s8b r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.n2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, s8b):void");
    }

    public final int o1() {
        if (this.Z2.d(1)) {
            return this.m2.getMeasuredHeight();
        }
        if (this.Z2.d(2)) {
            return this.v2.getMeasuredHeight();
        }
        if (this.Z2.d(3)) {
            return this.x2.getMeasuredHeight();
        }
        if (this.Z2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void o2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r48, boolean r49, org.telegram.tgnet.TLObject r50, org.telegram.tgnet.TLRPC.TL_textWithEntities r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.o2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.M3);
        xw7.f(this.a).b(this, xw7.h4);
    }

    @Override
    public final void onBackPressed() {
        k6b k6bVar;
        n5b n5bVar;
        if (this.Z2.c(4) && (k6bVar = this.W1) != null && (n5bVar = k6bVar.N) != null) {
            if (n5bVar.j0) {
                return;
            }
            if (n5bVar.k0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.u2 && this.Z2.b > 0 && !this.b2.R && !this.o3) {
            fc7 fc7Var = this.B2;
            if (fc7Var != null) {
                l2(fc7Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    n2(savedStarGift, this.A2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                    if (tL_starGiftUnique != null) {
                        m2(this.C2, tL_starGiftUnique, this.A2);
                    }
                }
            }
            D2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.M3);
        xw7.f(this.a).n(this, xw7.h4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        fc7 fc7Var = this.B2;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return qi3.n(peer2);
                    }
                    if (fc7Var.Y3()) {
                        return fc7.E0(this.B2.k);
                    }
                    return znc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return qi3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return qi3.n(peer3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return qi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
        if (tL_starGiftUnique != null) {
            return qi3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        jk jkVar = jk.b;
        CharSequence charSequence = null;
        l61 l61Var = this.b2;
        if (z) {
            l61Var.i(fbb.u1(fbb.W0(wi6.a0(null, null, 2131745735, tL_starGiftUnique.getResellAmount(jkVar).d()), true), true), !this.c3, true);
            if (!l38.p(tL_starGiftUnique)) {
                charSequence = fbb.U0(wi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            l61Var.g(charSequence, !this.c3);
            return;
        }
        l61Var.i(fbb.U0(wi6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.c3, true);
        ik resellAmount2 = tL_starGiftUnique.getResellAmount(jkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && l38.g(this.a, tL_starGiftUnique, z1())) {
            charSequence = fbb.u1(fbb.W0(wi6.a0(null, null, 2131745736, resellAmount2.d()), true), true);
        }
        l61Var.g(charSequence, !this.c3);
    }

    public final TL_stars.StarGift q1() {
        fc7 fc7Var = this.B2;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message == null) {
                return null;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                return ((TLRPC.TL_messageActionStarGift) messageAction).gift;
            }
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                return ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        k6b k6bVar = this.W1;
        k6bVar.P = true;
        x4b x4bVar = this.X1;
        x4bVar.setPadding(x4bVar.getPaddingLeft(), bm.M(18.0f), x4bVar.getPaddingRight(), x4bVar.getPaddingBottom());
        vvb vvbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vvbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        vvbVar.setLayoutParams(marginLayoutParams);
        k6bVar.d[0].setOnClickListener(new v2b(this, (byte) 15));
        ud6 ud6Var = k6bVar.E[0];
        if (ud6Var != null) {
            ud6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return j47.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = znc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        H2();
    }

    public final void s2(boolean z) {
        int i;
        Object obj;
        o35 o35Var;
        o35 o35Var2;
        o35 o35Var3;
        int v1 = v1();
        if (v1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + v1;
            int i3 = this.Q2;
            if (i3 >= 0 && (!z ? i3 < v1 : i3 > v1)) {
                i2 = i3;
            }
            s8b s8bVar = this.A2;
            if (s8bVar != null && i2 >= 0 && i2 < s8bVar.e()) {
                obj = this.A2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    o35Var = this.U1;
                } else {
                    o35Var = this.T1;
                }
                if (o35Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            o35Var3 = this.U1;
                        } else {
                            o35Var3 = this.T1;
                        }
                        if (l1(o35Var3.z2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            o35Var2 = this.U1;
                        } else {
                            o35Var2 = this.T1;
                        }
                        if (m1(o35Var2.D2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                o35 o35Var4 = new o35(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    o35Var4.q2();
                }
                an9 an9Var = this.N2;
                if (an9Var != null) {
                    o35Var4.N2 = an9Var;
                }
                if (this.d2) {
                    o35Var4.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o35Var4.n2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o35Var4.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                bm.F2(o35Var4.b);
                if (z) {
                    this.U1 = o35Var4;
                } else {
                    this.T1 = o35Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        fc7 fc7Var;
        TLRPC.Message message;
        String str;
        if (pk7.u1(this.a).y2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.d3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift, new lc8((tw7) this, (Object) nftitem, str, (byte) 22));
        }
        if (this.C2 != null && this.D2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift2 = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift2, new nwa(this, deVar, (byte) 2));
        } else if (this.z2 == null && (fc7Var = this.B2) != null && (message = fc7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                        tLMethod_messages_getMessages.id.add(pk7.j1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new lc8(this, tL_messageActionStarGift, deVar2, (byte) 21));
                        return;
                    } else if (t1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        a9b.v(this.a, false).J(t1(), new co9(this, deVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final TL_stars.InputSavedStarGift t1() {
        TLRPC.Message message;
        long E0;
        TLRPC.Message message2;
        long E02;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = pk7.u1(this.a).l1(j);
            fc7 fc7Var = this.B2;
            if (fc7Var != null && (message3 = fc7Var.k) != null) {
                TLRPC.MessageAction messageAction = message3.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    if ((tL_messageActionStarGift.flags & 4096) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                } else if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return null;
                } else {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGiftUnique.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
            }
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                if ((savedStarGift.flags & 2048) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            } else if (this.D2 != null && !TextUtils.isEmpty(this.C2)) {
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.C2;
                return tL_inputSavedStarGiftSlug;
            } else {
                return tL_inputSavedStarGiftChat;
            }
        }
        fc7 fc7Var2 = this.B2;
        if (fc7Var2 != null && (message2 = fc7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                pk7 u1 = pk7.u1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    E02 = qi3.n(peer);
                } else {
                    E02 = fc7.E0(this.B2.k);
                }
                tL_inputSavedStarGiftChat2.peer = u1.l1(E02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (fc7Var2 != null && (message = fc7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                pk7 u12 = pk7.u1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    E0 = qi3.n(peer2);
                } else {
                    E0 = fc7.E0(this.B2.k);
                }
                tL_inputSavedStarGiftChat3.peer = u12.l1(E0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        fc7 fc7Var3 = this.B2;
        if (fc7Var3 != null) {
            TLRPC.Message message4 = fc7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = fc7Var3.i1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.z2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        } else if (this.D2 != null && !TextUtils.isEmpty(this.C2)) {
            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
            tL_inputSavedStarGiftSlug2.slug = this.C2;
            return tL_inputSavedStarGiftSlug2;
        } else {
            return tL_inputSavedStarGiftUser;
        }
    }

    public final void t2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        TLRPC.Peer peer = A1.owner_id;
        if (peer == null) {
            peer = A1.host_id;
        }
        long n = qi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.w2.setText(wi6.a0(null, null, 2131749733, j47.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749735, null));
        if (n == znc.h(this.a).e() && !znc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            gp2 gp2Var = this.V2;
            if (gp2Var == null) {
                gp2Var = new gp2(2131232257, 0);
                this.V2 = gp2Var;
            }
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new v2b(this, (byte) 13));
        this.W1.setWearPreview(pk7.u1(this.a).d2(n));
        D2(2, false, null);
        this.u2 = true;
    }

    @Override
    public final void u0(int i) {
        super.u0(i);
        bm.s3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if ((q1 instanceof TL_stars.TL_starGiftUnique) && q1.slug != null) {
            return pk7.u1(this.a).P2 + "/nft/" + q1.slug;
        }
        return null;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new n83(), getContext());
        String M0 = wi6.M0(2131749652, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.M0(2131749654, null));
        o40.v(null, 2131747424, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        s8b s8bVar = this.A2;
        if (s8bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                indexOf = s8bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    indexOf = s8bVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift q1 = q1();
            for (int i = 0; i < this.A2.e(); i++) {
                Object obj = this.A2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.z2;
                    if (savedStarGift2 != null) {
                        if (l1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                            return i;
                        }
                    }
                    if (q1 != null) {
                        TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                        if (q1 != starGift) {
                            if ((q1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && q1.id == starGift.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && m1(this.D2, (TL_stars.TL_starGiftUnique) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final void v2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique A1 = A1();
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 != null && A1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = t1;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = by0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new fv0(this, charSequence, A1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
        }
    }

    public final TL_stars.SavedStarGift w1(boolean z) {
        int i;
        Object obj;
        int v1 = v1();
        if (v1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + v1;
            int i3 = this.Q2;
            if (i3 >= 0 && (!z ? i3 < v1 : i3 > v1)) {
                i2 = i3;
            }
            s8b s8bVar = this.A2;
            if (s8bVar != null && i2 >= 0 && i2 < s8bVar.e()) {
                obj = this.A2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new s25(this.a, qi3.n(A1.owner_id), new y2b(this, (byte) 6), this.H0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int i;
        Object obj;
        int v1 = v1();
        if (v1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + v1;
            int i3 = this.Q2;
            if (i3 >= 0 && (!z ? i3 < v1 : i3 > v1)) {
                i2 = i3;
            }
            s8b s8bVar = this.A2;
            if (s8bVar != null && i2 >= 0 && i2 < s8bVar.e()) {
                obj = this.A2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        i61 i61Var;
        float primaryHorizontal;
        int i;
        in5 in5Var = this.z3;
        if ((in5Var == null || !in5Var.W || this.A3 != view) && view != null) {
            if (z) {
                if (view instanceof xxa) {
                    xxa xxaVar = (xxa) view;
                    primaryHorizontal = (xxaVar.getRightDrawableWidth() / 2.0f) + xxaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof xxa) {
                    layout = ((xxa) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        i61[] i61VarArr = (i61[]) spanned.getSpans(0, spanned.length(), i61.class);
                        if (i61VarArr != null && i61VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(i61VarArr[i61VarArr.length - 1])) + view.getPaddingLeft() + (i61Var.a() / 2.0f);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            int[] iArr = new int[2];
            view.getLocationOnScreen(r5);
            a5b a5bVar = this.P1;
            a5bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            in5 in5Var2 = this.z3;
            if (in5Var2 != null) {
                in5Var2.f(true);
                this.z3 = null;
            }
            in5 in5Var3 = new in5(getContext(), 3);
            in5Var3.q(!z);
            in5Var3.u(charSequence);
            in5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
            float M = (iArr2[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            in5Var3.setTranslationY(M + bm.M(i + 4.33f));
            in5Var3.d = 3000L;
            in5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
            in5Var3.r0 = new oh(in5Var3, (byte) 8);
            in5Var3.x();
            a5bVar.addView(in5Var3, o6f.c(100.0f, -1));
            this.z3 = in5Var3;
            this.A3 = view;
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new q38(this.a, qi3.n(A1.owner_id), new y2b(this, (byte) 3), this.H0, context, A1).show();
    }

    public final long z1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return znc.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout i4 = nu9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i5 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i5, this.H0));
        n1c M2 = r1c.M(i5);
        k0c k0cVar = this.H0;
        frameLayout.setBackground(I);
        r1c.j(frameLayout, I, M2, null, k0cVar);
        i4.addView(frameLayout, o6f.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624291, 42, 42, null);
        frameLayout.addView((View) imageView, o6f.r(64, 64, 17));
        imageView.d();
        TextView b = tef.b(context, 20.0f, p0c.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749905;
        } else {
            i2 = 2131749811;
        }
        b.setText(wi6.M0(i2, null));
        i4.addView(b, o6f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = tef.b(context, 14.0f, p0c.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749906;
        } else {
            i3 = 2131749812;
        }
        b2.setText(wi6.a0(null, null, i3, wi6.c0(Math.max(10, i))));
        i4.addView(b2, o6f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i4);
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        alertDialog$Builder.o();
    }
}
