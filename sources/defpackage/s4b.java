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
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public class s4b extends wz0 implements nv7 {
    public static final int y3 = 0;
    public v6b A2;
    public ab7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public d4b J2;
    public boolean K2;
    public c3b L2;
    public dl9 M2;
    public final int[] N2;
    public final long O1;
    public wy0 O2;
    public final d3b P1;
    public int P2;
    public final z2b Q1;
    public String Q2;
    public final qn4 R1;
    public fm9 R2;
    public final View S1;
    public ip2 S2;
    public d35 T1;
    public boolean T2;
    public d35 U1;
    public r2b U2;
    public final b3b V1;
    public Float V2;
    public final o4b W1;
    public t3b W2;
    public final a3b X1;
    public ValueAnimator X2;
    public final fd6 Y1;
    public ip2 Y2;
    public final jtb Z1;
    public boolean Z2;
    public final fd6 a2;
    public TL_wallet.nftItem a3;
    public final o61 b2;
    public r0d b3;
    public final o61 c2;
    public s0d c3;
    public boolean d2;
    public TL_wallet.walletTransaction d3;
    public t25 e2;
    public final LinearLayout e3;
    public final FrameLayout f2;
    public final TextView f3;
    public final fd6 g2;
    public final TextView g3;
    public final FrameLayout h2;
    public View h3;
    public final View i2;
    public v29 i3;
    public final FrameLayout j2;
    public boolean j3;
    public q4b k2;
    public Boolean k3;
    public boolean l2;
    public boolean l3;
    public final a3b m2;
    public ArrayList m3;
    public final ec[] n2;
    public ArrayList n3;
    public final View o2;
    public ArrayList o3;
    public final LinearLayout p2;
    public boolean p3;
    public final yi2 q2;
    public TLRPC.PaymentForm q3;
    public final TextView r2;
    public final ip2[] r3;
    public final LinearLayout s2;
    public final a1b s3;
    public final yi2 t2;
    public int t3;
    public boolean u2;
    public Boolean u3;
    public final a3b v2;
    public boolean v3;
    public final TextView w2;
    public um5 w3;
    public final a3b x2;
    public View x3;
    public boolean y2;
    public TL_stars.SavedStarGift z2;

    public s4b(Context context, int i, long j, yxb yxbVar, View view) {
        super(context, null, false, false, yxbVar);
        this.l2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new t3b(0, 0);
        this.Z2 = true;
        this.r3 = new ip2[1];
        this.s3 = new a1b(this, (byte) 16);
        this.v3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new s86((byte) 26, context, this);
        d3b d3bVar = new d3b(this, context);
        this.P1 = d3bVar;
        z2b z2bVar = new z2b(this, context);
        this.Q1 = z2bVar;
        z2bVar.setAdapter(new ko0((byte) 7, context, this));
        z2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = cyb.b5;
        ezb.h(i2, yxbVar, view2);
        FrameLayout.LayoutParams e = h3f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(z2bVar, h3f.e(-1, -1, 119));
        I(i2);
        bm.E2(this.j1);
        d3bVar.addView(this.j1, h3f.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        a3b a3bVar = new a3b(this, context, (byte) 0);
        this.X1 = a3bVar;
        a3bVar.setOrientation(1);
        a3bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        d3bVar.addView(a3bVar, h3f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        zu2.r(textView, 1, 40.0f);
        int i4 = cyb.xi;
        ezb.X(textView, i4, yxbVar);
        linearLayout.addView(textView, h3f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, cyb.t6, yxbVar);
        linearLayout.addView(textView2, h3f.t(-1, 20, 1, 0, 3, 0, 0));
        a3bVar.addView(linearLayout, h3f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        fd6 fd6Var = new fd6(context, yxbVar);
        this.Y1 = fd6Var;
        int i5 = cyb.k5;
        ezb.X(fd6Var, i5, yxbVar);
        fd6Var.setTextSize(1, 12.0f);
        fd6Var.setGravity(17);
        fd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        fd6Var.setDisablePaddingsOffsetY(true);
        a3bVar.addView(fd6Var, h3f.t(-2, -2, 1, 4, -2, 4, 16));
        fd6Var.setVisibility(8);
        jtb jtbVar = new jtb(context, yxbVar);
        this.Z1 = jtbVar;
        a3bVar.addView(jtbVar, h3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        fd6 fd6Var2 = new fd6(context, yxbVar);
        this.a2 = fd6Var2;
        ezb.X(fd6Var2, i5, yxbVar);
        fd6Var2.setTextSize(1, 12.0f);
        fd6Var2.setGravity(17);
        fd6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        ezb.G(fd6Var2, i4, yxbVar);
        fd6Var2.setDisablePaddingsOffsetY(true);
        fd6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        a3bVar.addView(fd6Var2, h3f.t(-2, -2, 1, 4, 2, 4, 8));
        fd6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = cyb.c6;
        wv9 V = cyb.V(cyb.u0(i6, yxbVar), 21, 21);
        azb M = ezb.M(i6);
        linearLayout2.setBackground(V);
        ezb.j(linearLayout2, V, null, M, yxbVar);
        yi2 yi2Var = new yi2(24, yxbVar, context);
        this.t2 = yi2Var;
        int i7 = cyb.b7;
        int i8 = cyb.d7;
        int i9 = cyb.e7;
        yi2Var.b(i7, i8, i9);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, h3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = cyb.d5;
        ezb.X(textView3, i10, yxbVar);
        zu2.p(14.0f, 1, 2131750340, textView3, null);
        linearLayout2.addView(textView3, h3f.t(-2, -2, 16, 9, 0, 0, 0));
        a3bVar.addView(linearLayout2, h3f.t(-2, -2, 1, 0, -4, 0, 4));
        r9f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new y0b(this, (byte) 25));
        linearLayout2.setVisibility(8);
        a3b a3bVar2 = new a3b(this, context, (byte) 1);
        this.m2 = a3bVar2;
        a3bVar2.setOrientation(1);
        a3bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        d3bVar.addView(a3bVar2, h3f.e(-1, -1, 55));
        this.n2 = r6;
        ec ecVar = new ec(yxbVar, context, false);
        ecVar.a(2131231829, hi6.M0(2131749802, null), hi6.M0(2131749313, null));
        a3bVar2.addView(r6[0], h3f.o(-1, -2));
        ec ecVar2 = new ec(yxbVar, context, false);
        ecVar2.a(2131231825, hi6.M0(2131749796, null), hi6.M0(2131749311, null));
        a3bVar2.addView(r6[1], h3f.o(-1, -2));
        ec ecVar3 = new ec(yxbVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231932, hi6.M0(2131749308, null), hi6.M0(2131749309, null));
        a3bVar2.addView(ecVarArr[2], h3f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = cyb.X6;
        ezb.h(i11, yxbVar, view3);
        a3bVar2.addView(view3, h3f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        wv9 V2 = cyb.V(cyb.u0(i6, yxbVar), 6, 6);
        azb M2 = ezb.M(i6);
        linearLayout3.setBackground(V2);
        ezb.j(linearLayout3, V2, null, M2, yxbVar);
        yi2 yi2Var2 = new yi2(24, yxbVar, context);
        this.q2 = yi2Var2;
        yi2Var2.b(i7, i8, i9);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(false, false);
        yi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(yi2Var2, h3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        ezb.X(textView4, i10, yxbVar);
        zu2.p(14.0f, 1, 2131750348, textView4, null);
        linearLayout3.addView(textView4, h3f.t(-2, -2, 16, 9, 0, 0, 0));
        a3bVar2.addView(linearLayout3, h3f.t(-2, -2, 1, 0, 0, 0, 4));
        r9f.b(linearLayout3, 0.025f, 1.5f);
        a3b a3bVar3 = new a3b(this, context, (byte) 2);
        this.v2 = a3bVar3;
        a3bVar3.setOrientation(1);
        a3bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        d3bVar.addView(a3bVar3, h3f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        ezb.X(textView5, i10, yxbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        a3bVar3.addView(textView5, h3f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        ezb.X(textView6, i10, yxbVar);
        textView6.setTextSize(1, 14.0f);
        ps9.p(textView6, 17, null, 2131749771);
        a3bVar3.addView(textView6, h3f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(yxbVar, context, false);
        ecVar4.a(2131231829, hi6.M0(2131749777, null), hi6.M0(2131749778, null));
        a3bVar3.addView(r6[0], h3f.o(-1, -2));
        ec ecVar5 = new ec(yxbVar, context, false);
        ecVar5.a(2131231807, hi6.M0(2131749775, null), hi6.M0(2131749776, null));
        a3bVar3.addView(r6[1], h3f.o(-1, -2));
        ec ecVar6 = new ec(yxbVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231919, hi6.M0(2131749773, null), hi6.M0(2131749774, null));
        a3bVar3.addView(ecVarArr2[2], h3f.o(-1, -2));
        a3b a3bVar4 = new a3b(this, context, (byte) 3);
        this.x2 = a3bVar4;
        a3bVar4.setOrientation(1);
        a3bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        d3bVar.addView(a3bVar4, h3f.e(-1, -1, 55));
        ec ecVar7 = new ec(yxbVar, context, false);
        ecVar7.a(2131231829, hi6.M0(2131749722, null), hi6.M0(2131749723, null));
        a3bVar4.addView(r7[0], h3f.o(-1, -2));
        ec ecVar8 = new ec(yxbVar, context, false);
        ecVar8.a(2131231881, hi6.M0(2131749720, null), hi6.M0(2131749721, null));
        a3bVar4.addView(r7[1], h3f.o(-1, -2));
        ec ecVar9 = new ec(yxbVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231803, hi6.M0(2131749718, null), hi6.M0(2131749719, null));
        a3bVar4.addView(ecVarArr3[2], h3f.o(-1, -2));
        a3bVar.setAlpha(1.0f);
        a3bVar2.setAlpha(0.0f);
        a3bVar3.setAlpha(0.0f);
        a3bVar4.setAlpha(0.0f);
        o4b o4bVar = new o4b(context, yxbVar, new a1b(this, (byte) 17), new y0b(this, (byte) 26), new y0b(this, (byte) 27), new y0b(this, (byte) 28), new y0b(this, (byte) 29), new j2b(this, (byte) 0), new j2b(this, (byte) 1), new j2b(this, (byte) 2));
        this.W1 = o4bVar;
        o4bVar.N.c.setOnClickListener(new y0b(this, (byte) 22));
        int i12 = this.s0;
        o4bVar.setPadding(i12, 0, i12, 0);
        d3bVar.addView(o4bVar, h3f.e(-1, -2, 55));
        ys ysVar = this.i1;
        this.F1 = true;
        ysVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        ezb.h(i2, yxbVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        ezb.h(i11, yxbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, h3f.a(-1.0f, 1.0f / bm.p, 55));
        o61 i13 = j4c.i(24, yxbVar, context, true);
        this.b2 = i13;
        i13.i(hi6.M0(2131747473, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = h3f.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        d3bVar.addView(frameLayout, h3f.e(-1, 72, 87));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        this.c2 = o61Var;
        o61Var.i(hi6.M0(2131749672, null), false, true);
        o61Var.setVisibility(8);
        o61Var.setOnClickListener(new y0b(this, (byte) 23));
        FrameLayout.LayoutParams d2 = h3f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(o61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        ezb.h(i2, yxbVar, frameLayout2);
        fd6 fd6Var3 = new fd6(context, null);
        this.g2 = fd6Var3;
        fd6Var3.setTextSize(1, 12.0f);
        ezb.X(fd6Var3, i4, yxbVar);
        ezb.G(fd6Var3, i4, yxbVar);
        fd6Var3.setGravity(17);
        frameLayout2.addView(fd6Var3, h3f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        d3bVar.addView(frameLayout2, h3f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new zo7(this, (byte) 29));
        linearLayout3.setOnClickListener(new y0b(this, (byte) 24));
        qn4 qn4Var = new qn4(context);
        this.R1 = qn4Var;
        d3bVar.addView(qn4Var, h3f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        d3bVar.addView(frameLayout3, h3f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.E2(this.k1);
        d3bVar.addView(this.k1, h3f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        b3b b3bVar = new b3b(context);
        this.V1 = b3bVar;
        d3bVar.addView(b3bVar, h3f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.n2(new hp9(b3bVar, (byte) 10), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, TL_stars.StarGift starGift) {
        if (v18.p(starGift)) {
            gs gsVar = lj7.s1(i).n4;
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !gsVar.s.f;
        }
        return false;
    }

    public static boolean C1(int i, long j) {
        if (j >= 0) {
            if (dlc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return bf2.w(5, lj7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean D1(int i, long j) {
        if (j >= 0) {
            if (dlc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || !M0.creator) {
            return false;
        }
        return true;
    }

    public static boolean F1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = si3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(jtb jtbVar, String str, String str2, yxb yxbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return jtbVar.g(str, str2, null, null);
        }
        float M = bm.M(14.0f);
        TextView v2bVar = new v2b(jtbVar.getContext(), M);
        v2bVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        int i = 0;
        v2bVar.setTextSize(0, M);
        v2bVar.setLineSpacing(bm.M(2.0f), 1.0f);
        ezb.X(v2bVar, cyb.A6, yxbVar);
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
                spannableStringBuilder.setSpan(new es4(cyb.s6, yxbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        v2bVar.setText(spannableStringBuilder);
        return jtbVar.d(v2bVar, str);
    }

    public static void U0(jtb jtbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = hi6.M0(2131750338, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = hi6.M0(2131750331, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = hi6.M0(2131750339, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        jtbVar.f(str, starGiftAttribute.name, v1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void d2(e eVar) {
        e S = LaunchActivity.S();
        if (S == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        S.showAsSheet(eVar, obj);
    }

    public static SpannableStringBuilder g2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new ip2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new ip2(2131231169, 0), 0, spannableString2.length(), 33);
        bm.L2(spannableStringBuilder, spannableString, "👌");
        bm.L2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean i1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean j1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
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

    public static String k1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        hi6 D0 = hi6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return hi6.a0(null, null, 2131742240, r0.format(date), D0.o0().format(date));
    }

    public static String p1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return d37.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return hi6.M0(2131750141, null);
        }
    }

    public static String v1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return hi6.M0(2131749375, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return hi6.M0(2131749376, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return hi6.M0(2131749378, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return hi6.M0(2131749377, null);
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
        if (this.W2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    public final void A2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        TL_wallet.nftItem nftitem = this.a3;
        LinearLayout linearLayout = this.s2;
        if (nftitem != null && x1 != null) {
            this.Y1.setVisibility(8);
            this.a2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (x1.host_id != null) {
                z = true;
            }
            this.t2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    @Override
    public final boolean B() {
        if (this.W2.c(4) && this.W1.N.j0) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        wy0 wy0Var = new wy0(this, (byte) 10);
        this.O2 = wy0Var;
        return wy0Var;
    }

    public final boolean B1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || si3.n(peer) != dlc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem B2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (u2(x1)) {
            c D = c.D(this.a);
            if (x1 != null && !TextUtils.isEmpty(x1.gift_address)) {
                ArrayList arrayList = D.B().b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
                    if (c.b(nftitem2.address, x1.gift_address)) {
                        return nftitem2;
                    }
                }
                TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
                nftitem3.address = x1.gift_address;
                nftitem3.owner_address = D.y();
                nftitem3.index = "";
                nftitem3.name = x1.title + " #" + x1.num;
                nftitem3.gift = x1;
                return nftitem3;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean D(MotionEvent motionEvent) {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    @Override
    public final int D0() {
        return bm.M(12.0f);
    }

    @Override
    public final CharSequence E0() {
        return this.Q2;
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (ct8.B(tL_starGiftUnique) && v18.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.a3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || si3.n(peer) != dlc.h(this.a).e()) {
                    if (!TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y())) {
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

    public final void G1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.D2 = tL_starGiftUnique;
        k2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void H1(de deVar, ab7 ab7Var) {
        deVar.dismiss();
        this.G2 = true;
        h2(ab7Var, null);
        super.show();
    }

    public final void I1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.I2 = true;
            j2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(2131624012, 36, hi6.M0(2131748270, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void J1(long j) {
        jk jkVar;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!this.b2.R && x1 != null && !A1(this.a, x1) && !E1(x1)) {
            if (v18.p(x1) && !lj7.s1(this.a).n4.w0.f) {
                e S = LaunchActivity.S();
                dismiss();
                if (S != null) {
                    S.presentFragment(new urb());
                }
            } else if (v18.p(x1)) {
                if (this.D2 != null && this.E2 && j != dlc.h(this.a).e()) {
                    a25 a25Var = new a25(getContext(), this.H0, x1, j);
                    a25Var.A1 = new fp1(this, a25Var, x1, j, (byte) 9);
                    a25Var.show();
                    return;
                }
                Y0(x1, j, null, true, null);
            } else {
                if (x1.resale_ton_only) {
                    jkVar = jk.b;
                } else {
                    jkVar = jk.a;
                }
                jk jkVar2 = jkVar;
                if (this.D2 != null && this.E2 && j != dlc.h(this.a).e()) {
                    a25 a25Var2 = new a25(getContext(), this.H0, x1, j);
                    a25Var2.A1 = new xp1(this, a25Var2, x1, j, jkVar2, (byte) 4);
                    a25Var2.show();
                    return;
                }
                this.b2.setLoading(true);
                d7b.u(this.a, jkVar2).E(x1, j, null, true, new h1b(this, null, jkVar2, x1, j, null, true));
            }
        }
    }

    public final void K1() {
        r2b r2bVar = this.U2;
        if (r2bVar != null && !r2bVar.I) {
            r2bVar.dismiss();
        }
        String r1 = r1();
        r2b r2bVar2 = new r2b(this, getContext(), r1, r1, this.H0);
        this.U2 = r2bVar2;
        r2bVar2.j2 = new iv8(this, (byte) 18);
        r2bVar2.show();
    }

    public final void L1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.L1():void");
    }

    public final void M1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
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
            m41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new h2b(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                v18.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                j4c.x(null, 2131750641, m41.Y(), null);
            } else {
                m41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = hi6.M0(2131749837, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = cyb.d5;
            ezb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (hi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(bm.V2(hi6.M0(2131749841, null)));
            linearLayout.addView(textView, h3f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (hi6.a0) {
                i2 = bm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = bm.M(9.0f);
            if (hi6.a0) {
                M = 0;
            } else {
                M = bm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ezb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            ezb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (hi6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(bm.V2(hi6.M0(2131749840, null)));
            if (hi6.a0) {
                linearLayout2.addView(textView2, h3f.o(-1, -2));
                linearLayout2.addView(imageView, h3f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, h3f.o(-2, -2));
                linearLayout2.addView(textView2, h3f.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (hi6.a0) {
                i4 = bm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = bm.M(9.0f);
            if (hi6.a0) {
                M2 = 0;
            } else {
                M2 = bm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            ezb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            ezb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (hi6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(bm.V2(hi6.M0(2131749839, null)));
            if (hi6.a0) {
                linearLayout3.addView(textView3, h3f.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, h3f.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, h3f.o(-2, -2));
                linearLayout3.addView(textView3, h3f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(hi6.M0(2131749836, null), new jja(this, (byte) 13));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                ezb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (hi6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                ps9.p(textView4, i7 | 48, null, 2131749838);
                linearLayout.addView(textView4, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(hi6.M0(2131747473, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(deVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    public final void N1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (v18.A(x1)) {
            if (c1()) {
                S1();
                return;
            } else {
                v18.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                return;
            }
        }
        j9b.k1(getContext(), this.a, x1, new n2b(this, x1, (byte) 2), this.H0);
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.O1():void");
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1() {
        if (dlc.h(this.a).p() && (F1(this.a, x1()) || this.T2)) {
            x2(false);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = si3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(hi6.a0(null, null, 2131749770, d37.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131749772, null));
        if (!dlc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ip2 ip2Var = this.S2;
            if (ip2Var == null) {
                ip2Var = new ip2(2131232253, 0);
                this.S2 = ip2Var;
            }
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o61 o61Var = this.b2;
        o61Var.i(spannableStringBuilder, true, true);
        o61Var.g(null, true);
        o61Var.setOnClickListener(new y0b(this, (byte) 10));
        this.W1.setWearPreview(lj7.s1(this.a).b2(n));
        w2(2, true, null);
    }

    public final void Q1(boolean z) {
        int i;
        ab7 ab7Var = this.B2;
        int i2 = 0;
        if (ab7Var != null) {
            TLRPC.Message message = ab7Var.k;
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
            alertDialog$Builder.a.S = hi6.M0(2131749714, null);
            alertDialog$Builder.a.U = hi6.a0(null, null, 2131749715, hi6.x(i, true));
            o40.v(null, 2131747473, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(x1.gift_address) && !lj7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = hi6.M0(2131749729, null);
            alertDialog$Builder2.a.U = hi6.M0(2131749730, null);
            o40.v(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.b(this.a, x1.gift_id, x1.getDocument(), x1.title);
            if (a1()) {
                q3b q3bVar = this.W1.N;
                TL_stars.TL_starGiftUnique x12 = x1();
                if (x12 == null) {
                    q3bVar.getClass();
                } else {
                    while (true) {
                        o3b[] o3bVarArr = q3bVar.n;
                        if (i2 >= o3bVarArr.length) {
                            break;
                        }
                        o3b o3bVar = o3bVarArr[i2];
                        TL_stars.StarGift starGift = o3bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            o3bVar.a(x12, true);
                            break;
                        }
                        i2++;
                    }
                    q3bVar.e(true);
                }
            }
        }
        this.W1.N.setOnCraft(new g1b(this, (byte) 1));
        if (this.R2 == null) {
            fm9 fm9Var = new fm9(this.a, x1.gift_id);
            this.R2 = fm9Var;
            fm9Var.a();
        }
        this.W1.N.setOnAddGift(new n2b(this, x1, (byte) 1));
        this.W1.N.setOnClose(new k2b(this, (byte) 2));
        this.W1.N.setOnPendingTap(new k2b(this, (byte) 3));
        w2(4, true, null);
    }

    public final void R1(long j) {
        if (j > 0 && rlc.c(lj7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, bm.V2(hi6.a0(null, null, 2131743300, si3.s(j)))).k(false);
        } else {
            new p35(getContext(), this.a, j, null, new d1b(this, (byte) 0)).show();
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && x1.fixed_sale) {
            if (!c1()) {
                return;
            }
            b28 b28Var = new b28(this.a, this.H0, new j1b(this, r5, x1, (byte) 1), getContext());
            b28[] b28VarArr = {b28Var};
            jk jkVar = jk.b;
            long j = x1.getResellAmount(jkVar).b;
            b28Var.q1 = true;
            b28Var.r1 = j;
            b28Var.n1.setText(hi6.M0(2131750213, null));
            if (j > 0) {
                String b = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = b28Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                b28Var.s1 = true;
                editTextBoldCursor.setText(b);
                b28Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            b28Var.y0(b28Var.o1);
            b28VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = hi6.M0(2131750213, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131749582, null);
        alertDialog$Builder.j(hi6.M0(2131750383, null), new q1b(this, (byte) 0));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public final void T1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!c1()) {
            return;
        }
        b28[] b28VarArr = {new b28(this.a, this.H0, new j1b(this, b28VarArr, x1, (byte) 0), getContext())};
        gs gsVar = lj7.s1(this.a).n4;
        b28 b28Var = b28VarArr[0];
        if (x1 != null && x1.onchain_sale) {
            z = x1.fixed_sale;
        } else {
            z = gsVar.t.f;
        }
        b28Var.t1 = z;
        if (!b28Var.q1) {
            TextView textView = b28Var.n1;
            if (z) {
                i = 2131749457;
            } else {
                i = 2131749444;
            }
            textView.setText(hi6.M0(i, null));
        }
        b28Var.y0(b28Var.o1);
        b28VarArr[0].show();
    }

    public final void U1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            yxb yxbVar = this.H0;
            o61 o61Var = this.b2;
            Objects.requireNonNull(o61Var);
            lb7 lb7Var = new lb7(o61Var, (byte) 8);
            m41 j = j();
            a1b a1bVar = new a1b(this, (byte) 9);
            HashMap hashMap = v18.a;
            if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = x1.slug;
                v18.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(x1.fixed_sale), yxbVar, lb7Var, j, new fb5(x1, context, i, yxbVar, v18.j(x1), a1bVar), null);
            }
        }
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        d4b d4bVar;
        boolean z2;
        Runnable runnable;
        l61[] l61VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = hi6.M0(2131750338, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = hi6.M0(2131750331, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = hi6.M0(2131750339, null);
            z = false;
        } else {
            return;
        }
        if (!this.K2 && ((d4bVar = this.J2) == null || !d4bVar.o)) {
            boolean[] zArr = new boolean[1];
            k61[] k61VarArr = new k61[1];
            Integer[] numArr = new Integer[1];
            String v1 = v1(starGiftAttribute.rarity, numArr);
            if (this.M2 != null && (n1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                runnable = new ara(this, starGiftAttribute, (byte) 8);
            } else if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                runnable = new fy8(this, zArr, starGiftAttribute, k61VarArr, (byte) 28);
            } else {
                runnable = null;
            }
            Runnable runnable2 = runnable;
            TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, v1, runnable2, numArr[0]);
            k61VarArr[0] = (k61) ((gtb) f2.getChildAt(1)).getChildAt(0);
            if (z2 && f2.getChildCount() >= 2) {
                View childAt = f2.getChildAt(1);
                if (childAt instanceof gtb) {
                    gtb gtbVar = (gtb) childAt;
                    if (gtbVar.getChildCount() > 0 && (gtbVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) gtbVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (l61 l61Var : (l61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), l61.class)) {
                                l61Var.n = bm.M(1.0f);
                                int u0 = cyb.u0(cyb.C6, this.H0);
                                Integer num = l61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    l61Var.f = num;
                                }
                                if (num.intValue() == u0) {
                                    f = 0.12f;
                                } else {
                                    f = 0.14f;
                                }
                                l61Var.h = f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new z1b(textView, textView.getText(), (byte) 0));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    n91 n91Var = new n91(getContext(), cyb.u0(cyb.C6, this.H0));
                    n91Var.setContentDescription(hi6.M0(2131749682, null));
                    n91Var.setOnClickListener(new mra(f2, (byte) 4));
                    r9f.b(n91Var, 0.15f, 1.5f);
                    viewGroup.addView(n91Var, h3f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f2.setBackground(null);
                f2.setClickable(true);
                f2.setOnClickListener(new xn3(runnable2, (byte) 8));
                return;
            }
            return;
        }
        i4b i4bVar = new i4b(getContext(), this.H0, new g1b(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        jtb jtbVar = this.Z1;
        tableRow.addView(new itb(jtbVar, M0), layoutParams);
        tableRow.addView(new gtb(jtbVar, i4bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        jtbVar.addView(tableRow);
        d4b d4bVar2 = this.J2;
        if (d4bVar2 != null) {
            if (!z) {
                d4bVar2.d = i4bVar;
            }
            if (z) {
                d4bVar2.c = i4bVar;
            }
            if (z) {
                d4bVar2.b = i4bVar;
            }
        }
    }

    public final void V1(long j) {
        um5 um5Var = this.w3;
        if (um5Var != null) {
            um5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !rlc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == dlc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        yxb yxbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.s(imageView, i3, yxbVar, mode);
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
        linearLayout.addView(imageView, h3f.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = cyb.l5;
        ezb.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, h3f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232260);
            ezb.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, h3f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(boolean z, u11 u11Var, Runnable runnable) {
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
        twoStepVerificationActivity.a0 = o1();
        twoStepVerificationActivity.y0(new jza(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            d7b.v(this.a, false).M(m1());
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
                    j2(savedStarGift2, this.A2);
                    this.m3 = null;
                    this.K2 = false;
                    v6b v6bVar = this.A2;
                    if (v6bVar != null) {
                        v6bVar.d();
                    } else {
                        d7b.v(this.a, false).M(this.O1);
                    }
                    bm.f3(runnable);
                    return;
                }
            }
            if (this.A2 == null) {
                d7b.v(this.a, false).M(m1());
            }
            this.K2 = true;
            this.z2 = null;
            this.y2 = false;
            ab7 ab7Var = new ab7(this.a, message, false, false);
            ab7Var.P5();
            h2(ab7Var, this.A2);
            this.m3 = null;
            this.K2 = false;
            bm.f3(runnable);
            return;
        }
        d7b.v(this.a, false).M(m1());
        dismiss();
    }

    public final void X1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.X1():void");
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, a25 a25Var) {
        m41 j2;
        v6b v6bVar = this.A2;
        if (a25Var != null) {
            my0 my0Var = a25Var.c;
            bm.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        v18.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new n1b(this, a25Var, (byte) 0), j2, new o1b(this, a25Var, (byte) 0), new p1b(v6bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void Y1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, xmc xmcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder V2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(j));
            str = rlc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = lj7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new s3b(getContext(), x1, user), h3f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        ezb.X(textView, cyb.d5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = hi6.K("Gift2TransferPriceText", (int) j2, ',', o1(), si3.s(j));
            } else {
                a0 = hi6.a0(null, null, 2131749850, o1(), str);
            }
            V2 = bm.V2(a0);
        }
        textView.setText(V2);
        linearLayout.addView(textView, h3f.t(-1, -2, 48, 24, 4, 24, 4));
        jtb jtbVar = new jtb(getContext(), this.H0);
        U0(jtbVar, d7b.i(x1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(jtbVar, d7b.i(x1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(jtbVar, d7b.i(x1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(x1.slug) && (x1.flags & 256) != 0) {
            mj0.h();
            jtbVar.g(hi6.M0(2131749329, null), o40.j("~", mj0.f(x1.value_currency, mj0.h().g(x1.value_currency), x1.value_amount, true)), null, null);
        }
        linearLayout.addView(jtbVar, h3f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = j9b.U0(hi6.a0(null, null, 2131749857, Integer.valueOf((int) j2)));
        } else {
            M0 = hi6.M0(2131749858, null);
        }
        alertDialog$Builder.j(M0, new z72(xmcVar, (byte) 3));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final boolean Z0() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (q1() == null) {
            return false;
        }
        ab7 ab7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (ab7Var != null) {
            TLRPC.MessageAction messageAction = ab7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean Q3 = ab7Var.Q3();
                if (ab7.B0(this.B2.k) == dlc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) lj7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                if (((z || (Q3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !D1(this.a, si3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g2 = ((int) lj7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.O1;
                if (D1(i2, j)) {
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

    public final void Z1(long j, xmc xmcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            ab7 ab7Var = this.B2;
            if (ab7Var != null && (message = ab7Var.k) != null) {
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
        Y1(j, j2, null, true, xmcVar);
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || x1.crafted || v18.p(x1) || !D1(this.a, si3.n(x1.owner_id))) {
            return false;
        }
        ab7 ab7Var = this.B2;
        if (ab7Var != null) {
            TLRPC.Message message = ab7Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
            return false;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        if (i <= 0 || currentTime < i) {
            return false;
        }
        return true;
    }

    public final void a2() {
        TL_stars.InputSavedStarGift q1;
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
        um5 um5Var = this.w3;
        if (um5Var != null) {
            um5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 == null && (q1 = q1()) != null) {
            ab7 ab7Var = this.B2;
            long j4 = this.O1;
            if (ab7Var != null) {
                TLRPC.MessageAction messageAction = ab7Var.k.action;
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
                        if (si3.n(tL_messageActionStarGift.from_id) != this.B2.a1()) {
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
                    i = 2131750349;
                } else {
                    i = 2131750350;
                }
                textView.setText(hi6.M0(i, null));
            } else if (z2) {
                textView.setText(hi6.M0(2131750347, null));
            } else {
                textView.setText(hi6.M0(2131750348, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            yi2 yi2Var = this.q2;
            yi2Var.a(z5, false);
            if (this.m3 != null) {
                if (j3 > j || this.q3 != null) {
                    b2();
                    return;
                }
            } else {
                d7b.v(this.a, false).H(j2, new d1b(this, (byte) 2));
            }
            if (j3 <= j && this.q3 == null) {
                this.p3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = lj7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = q1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = fy0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new q2b(this, (byte) 0));
            }
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.b1():boolean");
    }

    public final void b2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.b2():void");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            if (this.a3 != null || E1(x1) || B1(x1) || (v18.A(x1) && C1(this.a, si3.n(x1.owner_id)))) {
                gs gsVar = lj7.s1(this.a).n4;
                if (gsVar.w0.f) {
                    if (gsVar.s.f || gsVar.t.f || E1(x1)) {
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

    public final void c2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!t2() && B2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
            ?? obj = new Object();
            obj.a = hi6.M0(2131749851, null);
            obj.b = true;
            obj.e = new l2b(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            t25 t25Var = new t25(context, i, false, zk0.a(i).b(), null, obj, this.H0);
            t25[] t25VarArr = {t25Var};
            t25Var.show();
        }
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (this.d2 && this.E2 && this.D2 != null && x1 != null && x1.resell_amount != null && w1() == dlc.h(this.a).e() && !A1(this.a, x1) && !E1(x1)) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.J3;
        o4b o4bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.A2 == ((u6b) objArr[1])) {
                q3b q3bVar = o4bVar.N;
                if (q3bVar == null || !q3bVar.j0) {
                    z2();
                }
            }
        } else if (i == rv7.e4) {
            o4bVar.setInWallet((this.d3 == null && this.a3 == null && u2(x1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.W2.c(4) && this.W1.N.j0) {
            return;
        }
        fm9 fm9Var = this.R2;
        if (fm9Var != null) {
            fm9Var.b();
            this.R2 = null;
        }
        e41.h(this.c);
        d4b d4bVar = this.J2;
        if (d4bVar != null) {
            d4bVar.a();
        }
        super.dismiss();
    }

    public final void e1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = hi6.M0(2131750215, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131750216, null);
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            alertDialog$Builder.j(hi6.M0(2131747447, null), new m2b(this, x1, (byte) 1));
        }
        ct8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder e2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = si3.q(lj7.s1(this.a).b2(si3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.Q2(hi6.a0(null, null, 2131749991, o40.j("@", q)), -1, 0, new k1b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void f1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, t25 t25Var) {
        boolean z;
        TL_wallet.nftItem B2 = B2();
        TL_stars.TL_starGiftUnique x1 = x1();
        if (B2 != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
            if (this.a3 != null) {
                z = true;
            } else {
                z = false;
            }
            String o1 = o1();
            u11Var.d();
            y1b y1bVar = new y1b(this, j2, u11Var, j, x1, B2, t25Var, z, o1);
            if (stargiftdepositpayload != null) {
                y1bVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = lj7.s1(this.a).j1(j);
            depositstargift.slug = x1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc((byte) 0), new wv0(this, u11Var, t25Var, y1bVar, (byte) 16));
        }
    }

    public final SpannableStringBuilder f2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return e2(starGift.released_by);
        }
        return null;
    }

    public final void g1(long j, xmc xmcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            } else {
                ab7 ab7Var = this.B2;
                if (ab7Var != null && (message = ab7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = si3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = q1;
                transferstargift.to_id = lj7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new uv6(this, xmcVar, j, j3, (byte) 2));
                return;
            }
            d7b v = d7b.v(this.a, false);
            if (!v.e) {
                v.o(new ba9(this, v, j, xmcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = q1;
            tL_inputInvoiceStarGiftTransfer.to_id = lj7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new kg5(this, tL_inputInvoiceStarGiftTransfer, j, j3, xmcVar));
        }
    }

    public final void h1() {
        TL_stars.InputSavedStarGift q1;
        long j;
        o61 o61Var = this.b2;
        if (!o61Var.R && (q1 = q1()) != null) {
            ab7 ab7Var = this.B2;
            String str = null;
            long j2 = 0;
            if (ab7Var != null) {
                TLRPC.MessageAction messageAction = ab7Var.k.action;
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
            if (i > 0 || this.q3 != null) {
                o61Var.setLoading(true);
                yi2 yi2Var = this.q2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = yi2Var.a.q;
                    upgradestargift.stargift = q1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new cs7(this, q1, (byte) 29));
                    return;
                }
                int i2 = 0;
                d7b v = d7b.v(this.a, false);
                if (!v.e) {
                    v.o(new ara(this, v, (byte) 12));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.q3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = lj7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = q1;
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.q3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ou0(this, str, q1, j2, (byte) 5));
            }
        }
    }

    public final void h2(defpackage.ab7 r59, defpackage.v6b r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.h2(ab7, v6b):void");
    }

    public final void i2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, v6b v6bVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        d4b d4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = v6bVar;
        if (this.d3 == null && tL_starGiftUnique.resell_amount != null && !C1(this.a, si3.n(tL_starGiftUnique.owner_id)) && !A1(this.a, tL_starGiftUnique) && !E1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.E2 = z;
        if (!this.K2 && (d4bVar = this.J2) != null && d4bVar.o && (tL_starGiftUnique2 = d4bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            d4bVar.a();
            this.J2 = null;
            o4b o4bVar = this.W1;
            o4bVar.b.setAlpha(1.0f);
            o4bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        k2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.d3;
        int i = 8;
        fd6 fd6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            fd6Var.setText(bm.H2(bm.Q2(hi6.M0(2131750130, null), -1, 0, new k1b(this, str3, (byte) 0), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            fd6Var.setVisibility(0);
            ezb.X(fd6Var, cyb.k5, this.H0);
        } else {
            f = 0.66f;
            fd6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        fd6 fd6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            fd6Var2.setText(bm.H2(bm.Q2(hi6.M0(2131750130, null), -1, 0, new k1b(this, str3, (byte) 1), null), true, bm.M(2.6666667f), bm.M(f)));
            fd6Var2.setVisibility(0);
        } else {
            fd6Var2.setVisibility(8);
        }
        A2();
        if (this.E2) {
            l2(tL_starGiftUnique);
            this.b2.setOnClickListener(new y0b(this, (byte) 15));
        }
        boolean d1 = d1();
        o61 o61Var = this.c2;
        if (o61Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != d1) {
            if (d1) {
                i = 0;
            }
            o61Var.setVisibility(i);
            a3b a3bVar = this.X1;
            int paddingLeft = a3bVar.getPaddingLeft();
            int paddingTop = a3bVar.getPaddingTop();
            int paddingRight = a3bVar.getPaddingRight();
            if (d1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            a3bVar.setPadding(paddingLeft, paddingTop, paddingRight, bm.M(f2));
        }
        if (this.Z2) {
            w2(0, false, null);
            this.i1.m0(1);
            this.Z2 = false;
        }
        z2();
    }

    @Override
    public m41 j() {
        return new m41(this.j2, this.H0);
    }

    public final void j2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r36, defpackage.v6b r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.j2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, v6b):void");
    }

    @Override
    public final void k0() {
        um5 um5Var = this.w3;
        if (um5Var != null) {
            um5Var.f(true);
            this.w3 = null;
        }
    }

    public final void k2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r40, boolean r41, org.telegram.tgnet.TLObject r42, org.telegram.tgnet.TLRPC.TL_textWithEntities r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.k2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            I(cyb.b5);
            o4b o4bVar = this.W1;
            if (o4bVar != null) {
                o4bVar.l();
            }
            ip2 ip2Var = this.Y2;
            if (ip2Var != null) {
                Drawable drawable = ip2Var.c;
                if (drawable instanceof p4b) {
                    ((p4b) drawable).d.setColor(cyb.u0(cyb.xi, this.H0));
                    o61 o61Var = this.b2;
                    if (o61Var != null) {
                        o61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final int l1() {
        if (this.W2.d(1)) {
            return this.m2.getMeasuredHeight();
        }
        if (this.W2.d(2)) {
            return this.v2.getMeasuredHeight();
        }
        if (this.W2.d(3)) {
            return this.x2.getMeasuredHeight();
        }
        if (this.W2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        jk jkVar = jk.b;
        CharSequence charSequence = null;
        o61 o61Var = this.b2;
        if (z) {
            o61Var.i(j9b.u1(j9b.W0(hi6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jkVar).d()), true), true), !this.Z2, true);
            if (!v18.p(tL_starGiftUnique)) {
                charSequence = j9b.U0(hi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            o61Var.g(charSequence, !this.Z2);
            return;
        }
        o61Var.i(j9b.U0(hi6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        ik resellAmount2 = tL_starGiftUnique.getResellAmount(jkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && v18.g(this.a, tL_starGiftUnique, w1())) {
            charSequence = j9b.u1(j9b.W0(hi6.a0(null, null, 2131745786, resellAmount2.d()), true), true);
        }
        o61Var.g(charSequence, !this.Z2);
    }

    public final long m1() {
        TLRPC.Peer peer;
        ab7 ab7Var = this.B2;
        if (ab7Var != null) {
            TLRPC.Message message = ab7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return si3.n(peer2);
                    }
                    if (ab7Var.Q3()) {
                        return ab7.B0(this.B2.k);
                    }
                    return dlc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return si3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return si3.n(peer3);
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
                return si3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
        if (tL_starGiftUnique != null) {
            return si3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void m2() {
        o4b o4bVar = this.W1;
        o4bVar.P = true;
        a3b a3bVar = this.X1;
        a3bVar.setPadding(a3bVar.getPaddingLeft(), bm.M(18.0f), a3bVar.getPaddingRight(), a3bVar.getPaddingBottom());
        jtb jtbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jtbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        jtbVar.setLayoutParams(marginLayoutParams);
        o4bVar.d[0].setOnClickListener(new y0b(this, (byte) 14));
        fd6 fd6Var = o4bVar.E[0];
        if (fd6Var != null) {
            fd6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift n1() {
        ab7 ab7Var = this.B2;
        if (ab7Var != null) {
            TLRPC.Message message = ab7Var.k;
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

    public final void n2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = dlc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        A2();
    }

    public final String o1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) n1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return d37.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void o2(boolean z) {
        int i;
        Object obj;
        d35 d35Var;
        d35 d35Var2;
        d35 d35Var3;
        int s1 = s1();
        if (s1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + s1;
            int i3 = this.P2;
            if (i3 >= 0 && (!z ? i3 < s1 : i3 > s1)) {
                i2 = i3;
            }
            v6b v6bVar = this.A2;
            if (v6bVar != null && i2 >= 0 && i2 < v6bVar.e()) {
                obj = this.A2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    d35Var = this.U1;
                } else {
                    d35Var = this.T1;
                }
                if (d35Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            d35Var3 = this.U1;
                        } else {
                            d35Var3 = this.T1;
                        }
                        if (i1(d35Var3.z2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            d35Var2 = this.U1;
                        } else {
                            d35Var2 = this.T1;
                        }
                        if (j1(d35Var2.D2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                d35 d35Var4 = new d35(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    d35Var4.m2();
                }
                dl9 dl9Var = this.M2;
                if (dl9Var != null) {
                    d35Var4.M2 = dl9Var;
                }
                if (this.d2) {
                    d35Var4.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    d35Var4.j2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    d35Var4.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                bm.E2(d35Var4.b);
                if (z) {
                    this.U1 = d35Var4;
                } else {
                    this.T1 = d35Var4;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.a).b(this, rv7.J3);
        rv7.f(this.a).b(this, rv7.e4);
    }

    @Override
    public final void onBackPressed() {
        o4b o4bVar;
        q3b q3bVar;
        if (this.W2.c(4) && (o4bVar = this.W1) != null && (q3bVar = o4bVar.N) != null) {
            if (q3bVar.j0) {
                return;
            }
            if (q3bVar.k0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.u2 && this.W2.b > 0 && !this.b2.R && !this.l3) {
            ab7 ab7Var = this.B2;
            if (ab7Var != null) {
                h2(ab7Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    j2(savedStarGift, this.A2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                    if (tL_starGiftUnique != null) {
                        i2(this.C2, tL_starGiftUnique, this.A2);
                    }
                }
            }
            w2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.a).n(this, rv7.J3);
        rv7.f(this.a).n(this, rv7.e4);
    }

    public final void p2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = si3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(hi6.a0(null, null, 2131749770, d37.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131749772, null));
        if (n == dlc.h(this.a).e() && !dlc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ip2 ip2Var = this.S2;
            if (ip2Var == null) {
                ip2Var = new ip2(2131232253, 0);
                this.S2 = ip2Var;
            }
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o61 o61Var = this.b2;
        o61Var.i(spannableStringBuilder, true, true);
        o61Var.g(null, true);
        o61Var.setOnClickListener(new y0b(this, (byte) 11));
        this.W1.setWearPreview(lj7.s1(this.a).b2(n));
        w2(2, false, null);
        this.u2 = true;
    }

    public final TL_stars.InputSavedStarGift q1() {
        TLRPC.Message message;
        long B0;
        TLRPC.Message message2;
        long B02;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = lj7.s1(this.a).j1(j);
            ab7 ab7Var = this.B2;
            if (ab7Var != null && (message3 = ab7Var.k) != null) {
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
        ab7 ab7Var2 = this.B2;
        if (ab7Var2 != null && (message2 = ab7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                lj7 s1 = lj7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = si3.n(peer);
                } else {
                    B02 = ab7.B0(this.B2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (ab7Var2 != null && (message = ab7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                lj7 s12 = lj7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = si3.n(peer2);
                } else {
                    B0 = ab7.B0(this.B2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        ab7 ab7Var3 = this.B2;
        if (ab7Var3 != null) {
            TLRPC.Message message4 = ab7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = ab7Var3.f1();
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

    public final void q2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique x1 = x1();
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 != null && x1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = q1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new jv0(this, charSequence, x1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 22));
        }
    }

    public final String r1() {
        TL_stars.StarGift n1 = n1();
        if ((n1 instanceof TL_stars.TL_starGiftUnique) && n1.slug != null) {
            return lj7.s1(this.a).P2 + "/nft/" + n1.slug;
        }
        return null;
    }

    public final void r2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        l61 l61Var;
        float primaryHorizontal;
        int i;
        um5 um5Var = this.w3;
        if ((um5Var == null || !um5Var.W || this.x3 != view) && view != null) {
            if (z) {
                if (view instanceof vva) {
                    vva vvaVar = (vva) view;
                    primaryHorizontal = (vvaVar.getRightDrawableWidth() / 2.0f) + vvaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof vva) {
                    layout = ((vva) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        l61[] l61VarArr = (l61[]) spanned.getSpans(0, spanned.length(), l61.class);
                        if (l61VarArr != null && l61VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(l61VarArr[l61VarArr.length - 1])) + view.getPaddingLeft() + (l61Var.a() / 2.0f);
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
            d3b d3bVar = this.P1;
            d3bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            um5 um5Var2 = this.w3;
            if (um5Var2 != null) {
                um5Var2.f(true);
                this.w3 = null;
            }
            um5 um5Var3 = new um5(getContext(), 3);
            um5Var3.q(!z);
            um5Var3.u(charSequence);
            um5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
            float M = (iArr2[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            um5Var3.setTranslationY(M + bm.M(i + 4.33f));
            um5Var3.d = 3000L;
            um5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
            um5Var3.r0 = new oh(um5Var3, (byte) 8);
            um5Var3.w();
            d3bVar.addView(um5Var3, h3f.c(100.0f, -1));
            this.w3 = um5Var3;
            this.x3 = view;
        }
    }

    public final int s1() {
        int indexOf;
        v6b v6bVar = this.A2;
        if (v6bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                indexOf = v6bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    indexOf = v6bVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift n1 = n1();
            for (int i = 0; i < this.A2.e(); i++) {
                Object obj = this.A2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.z2;
                    if (savedStarGift2 != null) {
                        if (i1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                            return i;
                        }
                    }
                    if (n1 != null) {
                        TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                        if (n1 != starGift) {
                            if ((n1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && n1.id == starGift.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && j1(this.D2, (TL_stars.TL_starGiftUnique) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final void s2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout i4 = ps9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i5 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i5, this.H0));
        azb M2 = ezb.M(i5);
        yxb yxbVar = this.H0;
        frameLayout.setBackground(H);
        ezb.j(frameLayout, H, M2, null, yxbVar);
        i4.addView(frameLayout, h3f.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624290, 42, 42, null);
        frameLayout.addView((View) imageView, h3f.r(64, 64, 17));
        imageView.d();
        TextView b = kbf.b(context, 20.0f, cyb.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749942;
        } else {
            i2 = 2131749848;
        }
        b.setText(hi6.M0(i2, null));
        i4.addView(b, h3f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = kbf.b(context, 14.0f, cyb.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749943;
        } else {
            i3 = 2131749849;
        }
        b2.setText(hi6.a0(null, null, i3, hi6.c0(Math.max(10, i))));
        i4.addView(b2, h3f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i4);
        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final void show() {
        ab7 ab7Var;
        TLRPC.Message message;
        String str;
        if (lj7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new hw8(this, nftitem, str, (byte) 19));
        }
        if (this.C2 != null && this.D2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new cs7(this, deVar, (byte) 27));
        } else if (this.z2 == null && (ab7Var = this.B2) != null && (message = ab7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new hw8(this, tL_messageActionStarGift, deVar2, (byte) 17));
                        return;
                    } else if (q1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        d7b.v(this.a, false).J(q1(), new to9(this, deVar3, (byte) 11));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override
    public final void t0(int i) {
        super.t0(i);
        bm.r3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift t1(boolean z) {
        int i;
        Object obj;
        int s1 = s1();
        if (s1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + s1;
            int i3 = this.P2;
            if (i3 >= 0 && (!z ? i3 < s1 : i3 > s1)) {
                i2 = i3;
            }
            v6b v6bVar = this.A2;
            if (v6bVar != null && i2 >= 0 && i2 < v6bVar.e()) {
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

    public final boolean t2() {
        if (!v18.p(x1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = hi6.M0(2131749855, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131749443, null);
        if (c1()) {
            alertDialog$Builder.j(hi6.M0(2131750383, null), new q1b(this, (byte) 2));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final TL_stars.TL_starGiftUnique u1(boolean z) {
        int i;
        Object obj;
        int s1 = s1();
        if (s1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + s1;
            int i3 = this.P2;
            if (i3 >= 0 && (!z ? i3 < s1 : i3 > s1)) {
                i2 = i3;
            }
            v6b v6bVar = this.A2;
            if (v6bVar != null && i2 >= 0 && i2 < v6bVar.e()) {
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

    public final boolean u2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (ct8.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !v18.p(tL_starGiftUnique)) {
            c D = c.D(this.a);
            if (c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v2(boolean z, de deVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        dlc h = dlc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            W1(z, u11Var, runnable);
        } else {
            z1(tmppassword2.tmp_password, null, z, new wa5(this, z, u11Var, runnable, deVar));
        }
    }

    public final long w1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return dlc.h(this.a).e();
    }

    public final void w2(int r13, boolean r14, defpackage.hc8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4b.w2(int, boolean, hc8):void");
    }

    public final TL_stars.TL_starGiftUnique x1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) n1;
        }
        return null;
    }

    public final void x2(boolean z) {
        s4b s4bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        lj7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean F1 = F1(this.a, x1());
        boolean z2 = !F1;
        boolean F12 = F1(this.a, x1());
        o61 o61Var = this.b2;
        if (F12) {
            lj7.s1(this.a).v5(m1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            s4bVar = this;
        } else {
            long m1 = m1();
            if (m1 >= 0) {
                if (!dlc.h(this.a).p()) {
                    e41 P = j().P(2131624214, bm.Q2(hi6.M0(2131750374, null), -1, 2, new a1b(this, (byte) 8), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                lj7 s1 = lj7.s1(this.a);
                o61Var.setLoading(true);
                lj7.s1(this.a).G0().a(m1, new vec(this, s1, m1, (byte) 8));
                return;
            }
            s4bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = x1.id;
            lj7.s1(s4bVar.a).v5(s4bVar.m1(), tL_inputEmojiStatusCollectible, x1, null);
        }
        n4b n4bVar = s4bVar.W1.J[1];
        if (!F1) {
            i = 2131231107;
            i2 = 2131750373;
        } else {
            i = 2131231108;
            i2 = 2131750376;
        }
        n4bVar.a(i, hi6.M0(i2, null), true);
        if (s4bVar.u2) {
            s4bVar.dismiss();
            return;
        }
        hc8 hc8Var = new hc8((byte) 15, s4bVar, z2);
        if (s4bVar.W2.c(0)) {
            hc8Var.run();
        } else {
            s4bVar.w2(0, true, hc8Var);
        }
        o61Var.i(hi6.M0(2131747473, null), !s4bVar.Z2, true);
        o61Var.g(null, !s4bVar.Z2);
        o61Var.setOnClickListener(new y0b(s4bVar, (byte) 16));
    }

    public final boolean y1(boolean z) {
        if (t1(z) == null && u1(z) == null) {
            return false;
        }
        return true;
    }

    public final void y2() {
        FrameLayout frameLayout = this.h2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.j2;
        FrameLayout frameLayout3 = this.f2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.W2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.W2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.W2.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void z1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, wa5 wa5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null) {
            if (wa5Var != null) {
                wa5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.v3;
            withdrawstargift.stargift = q1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = q1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ek1(this, wa5Var, twoStepVerificationActivity, z));
    }

    public final void z2() {
        boolean y1 = y1(false);
        z2b z2bVar = this.Q1;
        z2bVar.setPosition(y1 ? 1 : 0);
        z2bVar.D(false);
        if (this.A2 != null && !y1(true) && this.A2.e() < this.A2.c()) {
            this.A2.a();
        }
    }
}
