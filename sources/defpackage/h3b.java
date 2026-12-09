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
public class h3b extends wz0 implements zu7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public t2b G2;
    public boolean H2;
    public t1b I2;
    public ik9 J2;
    public final int[] K2;
    public wy0 L2;
    public int M2;
    public String N2;
    public final long O1;
    public hl9 O2;
    public final u1b P1;
    public wo2 P2;
    public final q1b Q1;
    public boolean Q2;
    public final bn4 R1;
    public k1b R2;
    public final View S1;
    public Float S2;
    public o25 T1;
    public j2b T2;
    public o25 U1;
    public ValueAnimator U2;
    public final s1b V1;
    public wo2 V2;
    public final d3b W1;
    public boolean W2;
    public final r1b X1;
    public TL_wallet.nftItem X2;
    public final ic6 Y1;
    public xyc Y2;
    public final urb Z1;
    public yyc Z2;
    public final ic6 a2;
    public TL_wallet.walletTransaction a3;
    public final l61 b2;
    public final LinearLayout b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final ic6 d2;
    public final TextView d3;
    public final FrameLayout e2;
    public View e3;
    public final View f2;
    public a29 f3;
    public final FrameLayout g2;
    public boolean g3;
    public f3b h2;
    public Boolean h3;
    public boolean i2;
    public boolean i3;
    public final r1b j2;
    public ArrayList j3;
    public final ec[] k2;
    public ArrayList k3;
    public final View l2;
    public ArrayList l3;
    public final LinearLayout m2;
    public boolean m3;
    public final mi2 n2;
    public TLRPC.PaymentForm n3;
    public final TextView o2;
    public final wo2[] o3;
    public final LinearLayout p2;
    public final tza p3;
    public final mi2 q2;
    public int q3;
    public boolean r2;
    public Boolean r3;
    public final r1b s2;
    public boolean s3;
    public final TextView t2;
    public yl5 t3;
    public final r1b u2;
    public View u3;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public k5b x2;
    public pa7 y2;
    public String z2;

    public h3b(Context context, int i, long j, iwb iwbVar, View view) {
        super(context, null, false, false, iwbVar);
        this.i2 = false;
        this.K2 = new int[2];
        this.M2 = -1;
        this.N2 = "";
        this.T2 = new j2b(0, 0);
        this.W2 = true;
        this.o3 = new wo2[1];
        this.p3 = new tza(this, (byte) 14);
        this.s3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new i46((byte) 27, context, this);
        u1b u1bVar = new u1b(this, context);
        this.P1 = u1bVar;
        q1b q1bVar = new q1b(this, context);
        this.Q1 = q1bVar;
        q1bVar.setAdapter(new jo0((byte) 7, context, this));
        y2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = nwb.h5;
        lxb.h(i2, iwbVar, view2);
        FrameLayout.LayoutParams e = k1f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(q1bVar, k1f.e(-1, -1, 119));
        I(i2);
        bm.E2(this.j1);
        u1bVar.addView(this.j1, k1f.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        r1b r1bVar = new r1b(this, context, (byte) 0);
        this.X1 = r1bVar;
        r1bVar.setOrientation(1);
        r1bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        u1bVar.addView(r1bVar, k1f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.c3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        lu2.s(textView, 1, 40.0f);
        int i4 = nwb.Di;
        lxb.X(textView, i4, iwbVar);
        linearLayout.addView(textView, k1f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.d3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.z6, iwbVar);
        linearLayout.addView(textView2, k1f.t(-1, 20, 1, 0, 3, 0, 0));
        r1bVar.addView(linearLayout, k1f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        ic6 ic6Var = new ic6(context, iwbVar);
        this.Y1 = ic6Var;
        int i5 = nwb.q5;
        lxb.X(ic6Var, i5, iwbVar);
        ic6Var.setTextSize(1, 12.0f);
        ic6Var.setGravity(17);
        ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setDisablePaddingsOffsetY(true);
        r1bVar.addView(ic6Var, k1f.t(-2, -2, 1, 4, -2, 4, 16));
        ic6Var.setVisibility(8);
        urb urbVar = new urb(context, iwbVar);
        this.Z1 = urbVar;
        r1bVar.addView(urbVar, k1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        ic6 ic6Var2 = new ic6(context, iwbVar);
        this.a2 = ic6Var2;
        lxb.X(ic6Var2, i5, iwbVar);
        ic6Var2.setTextSize(1, 12.0f);
        ic6Var2.setGravity(17);
        ic6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        lxb.G(ic6Var2, i4, iwbVar);
        ic6Var2.setDisablePaddingsOffsetY(true);
        ic6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        r1bVar.addView(ic6Var2, k1f.t(-2, -2, 1, 4, 2, 4, 8));
        ic6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = nwb.i6;
        pg0 Y = nwb.Y(nwb.w0(i6, iwbVar), 21, 21);
        hxb M = lxb.M(i6);
        linearLayout2.setBackground(Y);
        lxb.j(linearLayout2, Y, null, M, iwbVar);
        mi2 mi2Var = new mi2(24, iwbVar, context);
        this.q2 = mi2Var;
        int i7 = nwb.h7;
        int i8 = nwb.j7;
        int i9 = nwb.k7;
        mi2Var.b(i7, i8, i9);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = nwb.j5;
        lxb.X(textView3, i10, iwbVar);
        lu2.q(14.0f, 1, 2131750343, textView3, null);
        linearLayout2.addView(textView3, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        r1bVar.addView(linearLayout2, k1f.t(-2, -2, 1, 0, -4, 0, 4));
        w7f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new rza(this, (byte) 22));
        linearLayout2.setVisibility(8);
        r1b r1bVar2 = new r1b(this, context, (byte) 1);
        this.j2 = r1bVar2;
        r1bVar2.setOrientation(1);
        r1bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        u1bVar.addView(r1bVar2, k1f.e(-1, -1, 55));
        this.k2 = r6;
        ec ecVar = new ec(iwbVar, context, false);
        ecVar.a(2131231829, kh6.M0(2131749805, null), kh6.M0(2131749330, null));
        r1bVar2.addView(r6[0], k1f.o(-1, -2));
        ec ecVar2 = new ec(iwbVar, context, false);
        ecVar2.a(2131231825, kh6.M0(2131749799, null), kh6.M0(2131749328, null));
        r1bVar2.addView(r6[1], k1f.o(-1, -2));
        ec ecVar3 = new ec(iwbVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231932, kh6.M0(2131749325, null), kh6.M0(2131749326, null));
        r1bVar2.addView(ecVarArr[2], k1f.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = nwb.d7;
        lxb.h(i11, iwbVar, view3);
        r1bVar2.addView(view3, k1f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        pg0 Y2 = nwb.Y(nwb.w0(i6, iwbVar), 6, 6);
        hxb M2 = lxb.M(i6);
        linearLayout3.setBackground(Y2);
        lxb.j(linearLayout3, Y2, null, M2, iwbVar);
        mi2 mi2Var2 = new mi2(24, iwbVar, context);
        this.n2 = mi2Var2;
        mi2Var2.b(i7, i8, i9);
        mi2Var2.setDrawUnchecked(true);
        mi2Var2.a(false, false);
        mi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(mi2Var2, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        lxb.X(textView4, i10, iwbVar);
        lu2.q(14.0f, 1, 2131750351, textView4, null);
        linearLayout3.addView(textView4, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        r1bVar2.addView(linearLayout3, k1f.t(-2, -2, 1, 0, 0, 0, 4));
        w7f.b(linearLayout3, 0.025f, 1.5f);
        r1b r1bVar3 = new r1b(this, context, (byte) 2);
        this.s2 = r1bVar3;
        r1bVar3.setOrientation(1);
        r1bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        u1bVar.addView(r1bVar3, k1f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        lxb.X(textView5, i10, iwbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        r1bVar3.addView(textView5, k1f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        lxb.X(textView6, i10, iwbVar);
        textView6.setTextSize(1, 14.0f);
        op9.q(textView6, 17, null, 2131749774);
        r1bVar3.addView(textView6, k1f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(iwbVar, context, false);
        ecVar4.a(2131231829, kh6.M0(2131749780, null), kh6.M0(2131749781, null));
        r1bVar3.addView(r6[0], k1f.o(-1, -2));
        ec ecVar5 = new ec(iwbVar, context, false);
        ecVar5.a(2131231807, kh6.M0(2131749778, null), kh6.M0(2131749779, null));
        r1bVar3.addView(r6[1], k1f.o(-1, -2));
        ec ecVar6 = new ec(iwbVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231919, kh6.M0(2131749776, null), kh6.M0(2131749777, null));
        r1bVar3.addView(ecVarArr2[2], k1f.o(-1, -2));
        r1b r1bVar4 = new r1b(this, context, (byte) 3);
        this.u2 = r1bVar4;
        r1bVar4.setOrientation(1);
        r1bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        u1bVar.addView(r1bVar4, k1f.e(-1, -1, 55));
        ec ecVar7 = new ec(iwbVar, context, false);
        ecVar7.a(2131231829, kh6.M0(2131749725, null), kh6.M0(2131749726, null));
        r1bVar4.addView(r7[0], k1f.o(-1, -2));
        ec ecVar8 = new ec(iwbVar, context, false);
        ecVar8.a(2131231881, kh6.M0(2131749723, null), kh6.M0(2131749724, null));
        r1bVar4.addView(r7[1], k1f.o(-1, -2));
        ec ecVar9 = new ec(iwbVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231803, kh6.M0(2131749721, null), kh6.M0(2131749722, null));
        r1bVar4.addView(ecVarArr3[2], k1f.o(-1, -2));
        r1bVar.setAlpha(1.0f);
        r1bVar2.setAlpha(0.0f);
        r1bVar3.setAlpha(0.0f);
        r1bVar4.setAlpha(0.0f);
        d3b d3bVar = new d3b(context, iwbVar, new tza(this, (byte) 15), new rza(this, (byte) 23), new rza(this, (byte) 24), new rza(this, (byte) 25), new rza(this, (byte) 26), new rza(this, (byte) 27), new rza(this, (byte) 28), new rza(this, (byte) 29));
        this.W1 = d3bVar;
        d3bVar.N.c.setOnClickListener(new rza(this, (byte) 20));
        int i12 = this.s0;
        d3bVar.setPadding(i12, 0, i12, 0);
        u1bVar.addView(d3bVar, k1f.e(-1, -2, 55));
        xs xsVar = this.i1;
        this.F1 = true;
        xsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        lxb.h(i2, iwbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        lxb.h(i11, iwbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, k1f.a(-1.0f, 1.0f / bm.p, 55));
        l61 i13 = kwb.i(24, iwbVar, context, true);
        this.b2 = i13;
        i13.i(kh6.M0(2131747497, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        u1bVar.addView(frameLayout, k1f.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        lxb.h(i2, iwbVar, frameLayout2);
        ic6 ic6Var3 = new ic6(context, null);
        this.d2 = ic6Var3;
        ic6Var3.setTextSize(1, 12.0f);
        lxb.X(ic6Var3, i4, iwbVar);
        lxb.G(ic6Var3, i4, iwbVar);
        ic6Var3.setGravity(17);
        frameLayout2.addView(ic6Var3, k1f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        u1bVar.addView(frameLayout2, k1f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new no7(this, (byte) 29));
        linearLayout3.setOnClickListener(new rza(this, (byte) 21));
        bn4 bn4Var = new bn4(context);
        this.R1 = bn4Var;
        u1bVar.addView(bn4Var, k1f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        u1bVar.addView(frameLayout3, k1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.E2(this.k1);
        u1bVar.addView(this.k1, k1f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        s1b s1bVar = new s1b(context);
        this.V1 = s1bVar;
        u1bVar.addView(s1bVar, k1f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.n2(new xx9(s1bVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        if (j >= 0) {
            if (njc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return we2.w(5, xi7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            if (njc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || !M0.creator) {
            return false;
        }
        return true;
    }

    public static boolean D1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = gi3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(urb urbVar, String str, String str2, iwb iwbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return urbVar.g(str, str2, null, null);
        }
        float M = bm.M(14.0f);
        TextView n1bVar = new n1b(urbVar.getContext(), M);
        n1bVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        int i = 0;
        n1bVar.setTextSize(0, M);
        n1bVar.setLineSpacing(bm.M(2.0f), 1.0f);
        lxb.X(n1bVar, nwb.G6, iwbVar);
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
                spannableStringBuilder.setSpan(new rr4(nwb.y6, iwbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        n1bVar.setText(spannableStringBuilder);
        return urbVar.d(n1bVar, str);
    }

    public static void U0(urb urbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = kh6.M0(2131750341, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = kh6.M0(2131750334, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = kh6.M0(2131750342, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        urbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void b2(e eVar) {
        e S = LaunchActivity.S();
        if (S == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        S.showAsSheet(eVar, obj);
    }

    public static SpannableStringBuilder e2(String str) {
        int i;
        int i2;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf >= 0 && indexOf2 >= 0 && (i2 = indexOf2 - indexOf) > 2) {
            i = i2 - 2;
        } else {
            indexOf = -1;
            i = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new db2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new wo2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new wo2(2131231169, 0), 0, spannableString2.length(), 33);
        bm.L2(spannableStringBuilder, spannableString, "👌");
        bm.L2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean h1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean i1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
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

    public static String j1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        kh6 D0 = kh6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return kh6.a0(null, null, 2131742274, r0.format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return j07.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return kh6.M0(2131750144, null);
        }
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return kh6.M0(2131749392, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return kh6.M0(2131749393, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return kh6.M0(2131749395, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return kh6.M0(2131749394, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return fc.J0(i);
        } else {
            return "";
        }
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (b18.o(starGift)) {
            fs fsVar = xi7.s1(i).n4;
            if (!fsVar.x0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !fsVar.s.f;
        }
        return false;
    }

    @Override
    public final boolean A() {
        if (this.T2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final TL_wallet.nftItem A2() {
        TL_wallet.nftItem nftitem = this.X2;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (t2(v1)) {
            c D = c.D(this.a);
            if (v1 != null && !TextUtils.isEmpty(v1.gift_address)) {
                ArrayList arrayList = D.B().b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
                    if (c.b(nftitem2.address, v1.gift_address)) {
                        return nftitem2;
                    }
                }
                TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
                nftitem3.address = v1.gift_address;
                nftitem3.owner_address = D.y();
                nftitem3.index = "";
                nftitem3.name = v1.title + " #" + v1.num;
                nftitem3.gift = v1;
                return nftitem3;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean B() {
        if (this.T2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        wy0 wy0Var = new wy0(this, (byte) 11);
        this.L2 = wy0Var;
        return wy0Var;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (js8.A(tL_starGiftUnique) && b18.o(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.X2 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || gi3.n(peer) != njc.h(this.a).e()) {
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

    @Override
    public final int D0() {
        return bm.M(12.0f);
    }

    @Override
    public final boolean E(MotionEvent motionEvent) {
        if (this.T2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override
    public final CharSequence E0() {
        return this.N2;
    }

    public final void E1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.A2 = tL_starGiftUnique;
        j2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void F1(de deVar, pa7 pa7Var) {
        deVar.dismiss();
        this.D2 = true;
        g2(pa7Var, null);
        super.show();
    }

    public final void G1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(2131624012, 36, kh6.M0(2131748287, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        jk jkVar;
        TL_stars.TL_starGiftUnique v1 = v1();
        l61 l61Var = this.b2;
        if (!l61Var.R && v1 != null && !y1(this.a, v1) && !C1(v1)) {
            boolean o = b18.o(v1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            long j = this.O1;
            if (o) {
                if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                    j = njc.h(this.a).e();
                }
                long j2 = j;
                if (this.A2 != null && this.B2 && j2 != njc.h(this.a).e()) {
                    j15 j15Var = new j15(getContext(), this.H0, v1, j2);
                    j15Var.A1 = new kp1(this, j15Var, v1, j2, (byte) 9);
                    j15Var.show();
                    return;
                }
                Y0(v1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = njc.h(this.a).e();
            }
            long j3 = j;
            if (v1.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            jk jkVar2 = jkVar;
            if (this.A2 != null && this.B2 && j3 != njc.h(this.a).e()) {
                j15 j15Var2 = new j15(getContext(), this.H0, v1, j3);
                j15Var2.A1 = new aq1(this, j15Var2, v1, j3, jkVar2, (byte) 4);
                j15Var2.show();
                return;
            }
            l61Var.setLoading(true);
            s5b.u(this.a, jkVar2).E(v1, j3, null, true, new b0b(this, null, jkVar2, v1, j3, null, true));
        }
    }

    public final void I1() {
        k1b k1bVar = this.R2;
        if (k1bVar != null && !k1bVar.I) {
            k1bVar.dismiss();
        }
        String q1 = q1();
        k1b k1bVar2 = new k1b(this, getContext(), q1, q1, this.H0);
        this.R2 = k1bVar2;
        k1bVar2.j2 = new dk9(this, (byte) 10);
        k1bVar2.show();
    }

    public final void J1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.J1():void");
    }

    public final void K1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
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
                twoStepVerificationActivity.t0();
            }
            m41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new c1b(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                b18.u(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                kwb.x(null, 2131750640, m41.Y(), null);
            } else {
                m41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = kh6.M0(2131749840, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = nwb.j5;
            lxb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (kh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(bm.V2(kh6.M0(2131749844, null)));
            linearLayout.addView(textView, k1f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (kh6.a0) {
                i2 = bm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = bm.M(9.0f);
            if (kh6.a0) {
                M = 0;
            } else {
                M = bm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            lxb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (kh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(bm.V2(kh6.M0(2131749843, null)));
            if (kh6.a0) {
                linearLayout2.addView(textView2, k1f.o(-1, -2));
                linearLayout2.addView(imageView, k1f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, k1f.o(-2, -2));
                linearLayout2.addView(textView2, k1f.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (kh6.a0) {
                i4 = bm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = bm.M(9.0f);
            if (kh6.a0) {
                M2 = 0;
            } else {
                M2 = bm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            lxb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            lxb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (kh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(bm.V2(kh6.M0(2131749842, null)));
            if (kh6.a0) {
                linearLayout3.addView(textView3, k1f.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, k1f.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, k1f.o(-2, -2));
                linearLayout3.addView(textView3, k1f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(kh6.M0(2131749839, null), new zma(this));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                lxb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (kh6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                op9.q(textView4, i7 | 48, null, 2131749841);
                linearLayout.addView(textView4, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(kh6.M0(2131747497, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(deVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    public final void L1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (b18.z(v1)) {
            if (c1()) {
                Q1();
                return;
            } else {
                b18.u(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
                return;
            }
        }
        y7b.j1(getContext(), this.a, v1, new f1b(this, v1, (byte) 2), this.H0);
    }

    public final void M1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.M1():void");
    }

    public final void N1() {
        if (njc.h(this.a).p() && (D1(this.a, v1()) || this.Q2)) {
            w2(false);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = gi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(kh6.a0(null, null, 2131749773, j07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749775, null));
        if (!njc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.P2;
            if (wo2Var == null) {
                wo2Var = new wo2(2131232253, 0);
                this.P2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new rza(this, (byte) 8));
        this.W1.setWearPreview(xi7.s1(this.a).b2(n));
        v2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        pa7 pa7Var = this.y2;
        int i2 = 0;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder.a.S = kh6.M0(2131749717, null);
            alertDialog$Builder.a.U = kh6.a0(null, null, 2131749718, kh6.x(i, true));
            k10.u(null, 2131747497, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !xi7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = kh6.M0(2131749732, null);
            alertDialog$Builder2.a.U = kh6.M0(2131749733, null);
            k10.u(null, 2131747497, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                g2b g2bVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    g2bVar.getClass();
                } else {
                    while (true) {
                        e2b[] e2bVarArr = g2bVar.n;
                        if (i2 >= e2bVarArr.length) {
                            break;
                        }
                        e2b e2bVar = e2bVarArr[i2];
                        TL_stars.StarGift starGift = e2bVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            e2bVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    g2bVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new a0b(this, (byte) 1));
        if (this.O2 == null) {
            hl9 hl9Var = new hl9(this.a, v1.gift_id);
            this.O2 = hl9Var;
            hl9Var.a();
        }
        this.W1.N.setOnAddGift(new f1b(this, v1, (byte) 1));
        this.W1.N.setOnClose(new h1b(this, (byte) 1));
        v2(4, true, null);
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        if (j > 0 && bkc.c(xi7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, bm.V2(kh6.a0(null, null, 2131743330, gi3.s(j)))).k(false);
        } else {
            new a35(getContext(), this.a, j, null, new wza(this, (byte) 0)).show();
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && v1.fixed_sale) {
            if (!c1()) {
                return;
            }
            h18 h18Var = new h18(this.a, this.H0, new d0b(this, r5, v1, (byte) 1), getContext());
            h18[] h18VarArr = {h18Var};
            jk jkVar = jk.b;
            long j = v1.getResellAmount(jkVar).b;
            h18Var.q1 = true;
            h18Var.r1 = j;
            h18Var.n1.setText(kh6.M0(2131750216, null));
            if (j > 0) {
                String b = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = h18Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                h18Var.s1 = true;
                editTextBoldCursor.setText(b);
                h18Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            h18Var.y0(h18Var.o1);
            h18VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = kh6.M0(2131750216, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131749596, null);
        alertDialog$Builder.j(kh6.M0(2131750386, null), new j0b(this, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    public final void R1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!c1()) {
            return;
        }
        h18[] h18VarArr = {new h18(this.a, this.H0, new d0b(this, h18VarArr, v1, (byte) 0), getContext())};
        fs fsVar = xi7.s1(this.a).n4;
        h18 h18Var = h18VarArr[0];
        if (v1 != null && v1.onchain_sale) {
            z = v1.fixed_sale;
        } else {
            z = fsVar.t.f;
        }
        h18Var.t1 = z;
        if (!h18Var.q1) {
            TextView textView = h18Var.n1;
            if (z) {
                i = 2131749474;
            } else {
                i = 2131749461;
            }
            textView.setText(kh6.M0(i, null));
        }
        h18Var.y0(h18Var.o1);
        h18VarArr[0].show();
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            iwb iwbVar = this.H0;
            l61 l61Var = this.b2;
            Objects.requireNonNull(l61Var);
            io7 io7Var = new io7(l61Var, (byte) 6);
            m41 j = j();
            tza tzaVar = new tza(this, (byte) 7);
            HashMap hashMap = b18.a;
            if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = v1.slug;
                b18.r(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), iwbVar, io7Var, j, new na5(v1, context, i, iwbVar, b18.j(v1), tzaVar));
            }
        }
    }

    public final void T1(long j) {
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !bkc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == njc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void U1(boolean z, u11 u11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        vh vhVar = new vh(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = vhVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new n0b(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        t2b t2bVar;
        boolean z2;
        Runnable runnable;
        Runnable nx8Var;
        i61[] i61VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = kh6.M0(2131750341, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = kh6.M0(2131750334, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = kh6.M0(2131750342, null);
            z = false;
        } else {
            return;
        }
        if (!this.H2 && ((t2bVar = this.G2) == null || !t2bVar.o)) {
            boolean[] zArr = new boolean[1];
            h61[] h61VarArr = new h61[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (this.J2 != null && (m1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                nx8Var = new fqa(this, starGiftAttribute, (byte) 6);
            } else if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                nx8Var = new nx8(this, zArr, starGiftAttribute, h61VarArr, (byte) 26);
            } else {
                runnable = null;
                TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, u1, runnable, numArr[0]);
                h61VarArr[0] = (h61) ((rrb) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof rrb) {
                        rrb rrbVar = (rrb) childAt;
                        if (rrbVar.getChildCount() > 0 && (rrbVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) rrbVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (i61 i61Var : (i61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), i61.class)) {
                                    i61Var.n = bm.M(1.0f);
                                    int w0 = nwb.w0(nwb.I6, this.H0);
                                    Integer num = i61Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(w0);
                                        i61Var.f = num;
                                    }
                                    if (num.intValue() == w0) {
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
                            textView.addOnLayoutChangeListener(new s0b(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        k91 k91Var = new k91(getContext(), nwb.w0(nwb.I6, this.H0));
                        k91Var.setContentDescription(kh6.M0(2131749689, null));
                        k91Var.setOnClickListener(new lra(f2, (byte) 3));
                        w7f.b(k91Var, 0.15f, 1.5f);
                        viewGroup.addView(k91Var, k1f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new ln3(runnable, (byte) 8));
                    return;
                }
                return;
            }
            runnable = nx8Var;
            TableRow f22 = this.Z1.f(M0, starGiftAttribute.name, u1, runnable, numArr[0]);
            h61VarArr[0] = (h61) ((rrb) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        y2b y2bVar = new y2b(getContext(), this.H0, new a0b(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        urb urbVar = this.Z1;
        tableRow.addView(new trb(urbVar, M0), layoutParams);
        tableRow.addView(new rrb(urbVar, y2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        urbVar.addView(tableRow);
        t2b t2bVar2 = this.G2;
        if (t2bVar2 != null) {
            if (!z) {
                t2bVar2.d = y2bVar;
            }
            if (z) {
                t2bVar2.c = y2bVar;
            }
            if (z) {
                t2bVar2.b = y2bVar;
            }
        }
    }

    public final void V1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.V1():void");
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        iwb iwbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView, i3, iwbVar, mode);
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
        linearLayout.addView(imageView, k1f.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = nwb.r5;
        lxb.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232260);
            lxb.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, k1f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, glc glcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder V2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
            str = bkc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = xi7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new i2b(getContext(), v1, user), k1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        lxb.X(textView, nwb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = kh6.K("Gift2TransferPriceText", (int) j2, ',', n1(), gi3.s(j));
            } else {
                a0 = kh6.a0(null, null, 2131749853, n1(), str);
            }
            V2 = bm.V2(a0);
        }
        textView.setText(V2);
        linearLayout.addView(textView, k1f.t(-1, -2, 48, 24, 4, 24, 4));
        urb urbVar = new urb(getContext(), this.H0);
        U0(urbVar, s5b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(urbVar, s5b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(urbVar, s5b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            lj0.h();
            urbVar.g(kh6.M0(2131749346, null), k10.i("~", lj0.f(v1.value_currency, lj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(urbVar, k1f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = y7b.T0(kh6.a0(null, null, 2131749860, Integer.valueOf((int) j2)));
        } else {
            M0 = kh6.M0(2131749861, null);
        }
        alertDialog$Builder.j(M0, new c82(glcVar, (byte) 3));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            s5b.v(this.a, false).M(l1());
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
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    this.H2 = true;
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.SavedStarGift savedStarGift2 = this.w2;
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
                    i2(savedStarGift2, this.x2);
                    this.j3 = null;
                    this.H2 = false;
                    k5b k5bVar = this.x2;
                    if (k5bVar != null) {
                        k5bVar.d();
                    } else {
                        s5b.v(this.a, false).M(this.O1);
                    }
                    bm.f3(runnable);
                    return;
                }
            }
            if (this.x2 == null) {
                s5b.v(this.a, false).M(l1());
            }
            this.H2 = true;
            this.w2 = null;
            this.v2 = false;
            pa7 pa7Var = new pa7(this.a, message, false, false);
            pa7Var.M5();
            g2(pa7Var, this.x2);
            this.j3 = null;
            this.H2 = false;
            bm.f3(runnable);
            return;
        }
        s5b.v(this.a, false).M(l1());
        dismiss();
    }

    public final void X1(long j, glc glcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            pa7 pa7Var = this.y2;
            if (pa7Var != null && (message = pa7Var.k) != null) {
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
        W1(j, j2, null, true, glcVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j15 j15Var) {
        m41 j2;
        k5b k5bVar = this.x2;
        if (j15Var != null) {
            my0 my0Var = j15Var.c;
            bm.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        b18.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new g0b(this, j15Var, (byte) 0), j2, new h0b(this, j15Var, (byte) 0), new i0b(k5bVar, tL_starGiftUnique, (byte) 0));
    }

    public final void Y1() {
        TL_stars.InputSavedStarGift p1;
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
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
        if (this.U2 == null && (p1 = p1()) != null) {
            pa7 pa7Var = this.y2;
            long j4 = this.O1;
            if (pa7Var != null) {
                TLRPC.MessageAction messageAction = pa7Var.k.action;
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
                        if (gi3.n(tL_messageActionStarGift.from_id) != this.y2.a1()) {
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
                TL_stars.SavedStarGift savedStarGift = this.w2;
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
                    TL_stars.SavedStarGift savedStarGift2 = this.w2;
                    str = savedStarGift2.prepaid_upgrade_hash;
                    z4 = savedStarGift2.upgrade_separate;
                } else {
                    return;
                }
            }
            TextView textView = this.o2;
            if (z) {
                if (z3) {
                    i = 2131750352;
                } else {
                    i = 2131750353;
                }
                textView.setText(kh6.M0(i, null));
            } else if (z2) {
                textView.setText(kh6.M0(2131750350, null));
            } else {
                textView.setText(kh6.M0(2131750351, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            mi2 mi2Var = this.n2;
            mi2Var.a(z5, false);
            if (this.j3 != null) {
                if (j3 > j || this.n3 != null) {
                    Z1();
                    return;
                }
            } else {
                s5b.v(this.a, false).H(j2, new wza(this, (byte) 2));
            }
            if (j3 <= j && this.n3 == null) {
                this.m3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = xi7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = fy0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new i1b(this, (byte) 0));
            }
        }
    }

    public final boolean Z0() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (p1() == null) {
            return false;
        }
        pa7 pa7Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (pa7Var != null) {
            TLRPC.MessageAction messageAction = pa7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean P3 = pa7Var.P3();
                if (pa7.B0(this.y2.k) == njc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) xi7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                if (((z || (P3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !B1(this.a, gi3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g2 = ((int) xi7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.O1;
                if (B1(i2, j)) {
                    int i3 = this.w2.flags;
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

    public final void Z1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.Z1():void");
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || b18.o(v1) || !B1(this.a, gi3.n(v1.owner_id))) {
            return false;
        }
        pa7 pa7Var = this.y2;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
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
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!s2() && A2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
            ?? obj = new Object();
            obj.a = kh6.M0(2131749854, null);
            obj.b = true;
            obj.e = new jp9(this, r1, (byte) 11);
            Context context = getContext();
            int i = this.a;
            d25 d25Var = new d25(context, i, false, yk0.a(i).b(), null, obj, this.H0);
            d25[] d25VarArr = {d25Var};
            d25Var.show();
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.b1():boolean");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.X2 != null || C1(v1) || z1(v1) || (b18.z(v1) && A1(this.a, gi3.n(v1.owner_id)))) {
                fs fsVar = xi7.s1(this.a).n4;
                if (fsVar.x0.f) {
                    if (fsVar.s.f || fsVar.t.f || C1(v1)) {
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

    public final SpannableStringBuilder c2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = gi3.q(xi7.s1(this.a).b2(gi3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.Q2(kh6.a0(null, null, 2131749994, k10.i("@", q)), -1, 0, new c0b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = kh6.M0(2131750218, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131750219, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(kh6.M0(2131747471, null), new e1b(this, v1, (byte) 1));
        }
        js8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return c2(starGift.released_by);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.J3;
        d3b d3bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.x2 == ((j5b) objArr[1])) {
                g2b g2bVar = d3bVar.N;
                if (g2bVar == null || !g2bVar.i0) {
                    y2();
                }
            }
        } else if (i == dv7.e4) {
            d3bVar.setInWallet((this.a3 == null && this.X2 == null && t2(v1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.T2.c(4) && this.W1.N.i0) {
            return;
        }
        hl9 hl9Var = this.O2;
        if (hl9Var != null) {
            hl9Var.b();
            this.O2 = null;
        }
        t2b t2bVar = this.G2;
        if (t2bVar != null) {
            t2bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, d25 d25Var) {
        boolean z;
        TL_wallet.nftItem A2 = A2();
        TL_stars.TL_starGiftUnique v1 = v1();
        if (A2 != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.X2 != null) {
                z = true;
            } else {
                z = false;
            }
            String n1 = n1();
            u11Var.d();
            r0b r0bVar = new r0b(this, j2, u11Var, j, v1, A2, d25Var, z, n1);
            if (stargiftdepositpayload != null) {
                r0bVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = xi7.s1(this.a).j1(j);
            depositstargift.slug = v1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc((byte) 0), new wv0(this, u11Var, d25Var, r0bVar, (byte) 16));
        }
    }

    public final void f1(long j, glc glcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            } else {
                pa7 pa7Var = this.y2;
                if (pa7Var != null && (message = pa7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = gi3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.stargift = p1;
                transferstargift.to_id = xi7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new iv6(this, glcVar, j, j3, (byte) 2));
                return;
            }
            s5b v = s5b.v(this.a, false);
            if (!v.e) {
                v.o(new g99(this, v, j, glcVar, (byte) 4));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = xi7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new nf5(this, tL_inputInvoiceStarGiftTransfer, j, j3, glcVar));
        }
    }

    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        l61 l61Var = this.b2;
        if (!l61Var.R && (p1 = p1()) != null) {
            pa7 pa7Var = this.y2;
            String str = null;
            long j2 = 0;
            if (pa7Var != null) {
                TLRPC.MessageAction messageAction = pa7Var.k.action;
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
                TL_stars.SavedStarGift savedStarGift = this.w2;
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
            if (i > 0 || this.n3 != null) {
                l61Var.setLoading(true);
                int i2 = 0;
                mi2 mi2Var = this.n2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = mi2Var.a.q;
                    upgradestargift.stargift = p1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new u0b(this, p1, (byte) 0));
                    return;
                }
                s5b v = s5b.v(this.a, false);
                if (!v.e) {
                    v.o(new fqa(this, v, (byte) 9));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.n3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = xi7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.n3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ou0(this, str, p1, j2, (byte) 5));
            }
        }
    }

    public final void g2(defpackage.pa7 r58, defpackage.k5b r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.g2(pa7, k5b):void");
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, k5b k5bVar) {
        boolean z;
        boolean z2;
        float f;
        t2b t2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = k5bVar;
        if (this.a3 == null && tL_starGiftUnique.resell_amount != null && !A1(this.a, gi3.n(tL_starGiftUnique.owner_id)) && !y1(this.a, tL_starGiftUnique) && !C1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.B2 = z;
        if (!this.H2 && (t2bVar = this.G2) != null && t2bVar.o && (tL_starGiftUnique2 = t2bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            t2bVar.a();
            this.G2 = null;
            d3b d3bVar = this.W1;
            d3bVar.b.setAlpha(1.0f);
            d3bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.w2);
        j2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.a3;
        ic6 ic6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            ic6Var.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str3, (byte) 0), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            ic6Var.setVisibility(0);
            lxb.X(ic6Var, nwb.q5, this.H0);
        } else {
            f = 0.66f;
            ic6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.a3;
        ic6 ic6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            ic6Var2.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str3, (byte) 1), null), true, bm.M(2.6666667f), bm.M(f)));
            ic6Var2.setVisibility(0);
        } else {
            ic6Var2.setVisibility(8);
        }
        z2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new rza(this, (byte) 12));
        }
        if (this.W2) {
            v2(0, false, null);
            this.i1.m0(1);
            this.W2 = false;
        }
        y2();
    }

    public final void i2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.k5b r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.i2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, k5b):void");
    }

    @Override
    public m41 j() {
        return new m41(this.g2, this.H0);
    }

    public final void j2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r40, boolean r41, org.telegram.tgnet.TLObject r42, org.telegram.tgnet.TLRPC.TL_textWithEntities r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.j2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void k0() {
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
    }

    public final int k1() {
        if (this.T2.d(1)) {
            return this.j2.getMeasuredHeight();
        }
        if (this.T2.d(2)) {
            return this.s2.getMeasuredHeight();
        }
        if (this.T2.d(3)) {
            return this.u2.getMeasuredHeight();
        }
        if (this.T2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void k2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.k2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique):void");
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            I(nwb.h5);
            d3b d3bVar = this.W1;
            if (d3bVar != null) {
                d3bVar.l();
            }
            wo2 wo2Var = this.V2;
            if (wo2Var != null) {
                Drawable drawable = wo2Var.c;
                if (drawable instanceof e3b) {
                    ((e3b) drawable).d.setColor(nwb.w0(nwb.Di, this.H0));
                    l61 l61Var = this.b2;
                    if (l61Var != null) {
                        l61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        pa7 pa7Var = this.y2;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return gi3.n(peer2);
                    }
                    if (pa7Var.P3()) {
                        return pa7.B0(this.y2.k);
                    }
                    return njc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return gi3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return gi3.n(peer3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return gi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        if (tL_starGiftUnique != null) {
            return gi3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void l2() {
        d3b d3bVar = this.W1;
        d3bVar.P = true;
        r1b r1bVar = this.X1;
        r1bVar.setPadding(r1bVar.getPaddingLeft(), bm.M(18.0f), r1bVar.getPaddingRight(), r1bVar.getPaddingBottom());
        urb urbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) urbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        urbVar.setLayoutParams(marginLayoutParams);
        d3bVar.d[0].setOnClickListener(new rza(this, (byte) 11));
        ic6 ic6Var = d3bVar.E[0];
        if (ic6Var != null) {
            ic6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift m1() {
        pa7 pa7Var = this.y2;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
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
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void m2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = njc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        z2();
    }

    public final String n1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) m1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return j07.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void n2(boolean z) {
        int i;
        Object obj;
        o25 o25Var;
        o25 o25Var2;
        o25 o25Var3;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.M2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            k5b k5bVar = this.x2;
            if (k5bVar != null && i2 >= 0 && i2 < k5bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    o25Var = this.U1;
                } else {
                    o25Var = this.T1;
                }
                if (o25Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            o25Var3 = this.U1;
                        } else {
                            o25Var3 = this.T1;
                        }
                        if (h1(o25Var3.w2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            o25Var2 = this.U1;
                        } else {
                            o25Var2 = this.T1;
                        }
                        if (i1(o25Var2.A2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                o25 o25Var4 = new o25(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    o25Var4.l2();
                }
                ik9 ik9Var = this.J2;
                if (ik9Var != null) {
                    o25Var4.J2 = ik9Var;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o25Var4.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o25Var4.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                bm.E2(o25Var4.b);
                if (z) {
                    this.U1 = o25Var4;
                } else {
                    this.T1 = o25Var4;
                }
            }
        }
    }

    public final void o2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = gi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(kh6.a0(null, null, 2131749773, j07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749775, null));
        if (n == njc.h(this.a).e() && !njc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.P2;
            if (wo2Var == null) {
                wo2Var = new wo2(2131232253, 0);
                this.P2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new rza(this, (byte) 9));
        this.W1.setWearPreview(xi7.s1(this.a).b2(n));
        v2(2, false, null);
        this.r2 = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.J3);
        dv7.f(this.a).b(this, dv7.e4);
    }

    @Override
    public final void onBackPressed() {
        d3b d3bVar;
        g2b g2bVar;
        if (this.T2.c(4) && (d3bVar = this.W1) != null && (g2bVar = d3bVar.N) != null) {
            if (g2bVar.i0) {
                return;
            }
            if (g2bVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.r2 && this.T2.b > 0 && !this.b2.R && !this.i3) {
            pa7 pa7Var = this.y2;
            if (pa7Var != null) {
                g2(pa7Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    i2(savedStarGift, this.x2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                    if (tL_starGiftUnique != null) {
                        h2(this.z2, tL_starGiftUnique, this.x2);
                    }
                }
            }
            v2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.J3);
        dv7.f(this.a).n(this, dv7.e4);
    }

    public final TL_stars.InputSavedStarGift p1() {
        TLRPC.Message message;
        long B0;
        TLRPC.Message message2;
        long B02;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = xi7.s1(this.a).j1(j);
            pa7 pa7Var = this.y2;
            if (pa7Var != null && (message3 = pa7Var.k) != null) {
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
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                if ((savedStarGift.flags & 2048) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            } else if (this.A2 != null && !TextUtils.isEmpty(this.z2)) {
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.z2;
                return tL_inputSavedStarGiftSlug;
            } else {
                return tL_inputSavedStarGiftChat;
            }
        }
        pa7 pa7Var2 = this.y2;
        if (pa7Var2 != null && (message2 = pa7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                xi7 s1 = xi7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = gi3.n(peer);
                } else {
                    B02 = pa7.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (pa7Var2 != null && (message = pa7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                xi7 s12 = xi7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = gi3.n(peer2);
                } else {
                    B0 = pa7.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        pa7 pa7Var3 = this.y2;
        if (pa7Var3 != null) {
            TLRPC.Message message4 = pa7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = pa7Var3.f1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.w2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        } else if (this.A2 != null && !TextUtils.isEmpty(this.z2)) {
            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
            tL_inputSavedStarGiftSlug2.slug = this.z2;
            return tL_inputSavedStarGiftSlug2;
        } else {
            return tL_inputSavedStarGiftUser;
        }
    }

    public final void p2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null && v1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = p1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new jv0(this, charSequence, v1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 23));
        }
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if ((m1 instanceof TL_stars.TL_starGiftUnique) && m1.slug != null) {
            return xi7.s1(this.a).P2 + "/nft/" + m1.slug;
        }
        return null;
    }

    public final void q2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        i61 i61Var;
        float primaryHorizontal;
        int i;
        yl5 yl5Var = this.t3;
        if ((yl5Var == null || !yl5Var.W || this.u3 != view) && view != null) {
            if (z) {
                if (view instanceof qua) {
                    qua quaVar = (qua) view;
                    primaryHorizontal = (quaVar.getRightDrawableWidth() / 2.0f) + quaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof qua) {
                    layout = ((qua) view).getLayout();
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
            u1b u1bVar = this.P1;
            u1bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            yl5 yl5Var2 = this.t3;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
                this.t3 = null;
            }
            yl5 yl5Var3 = new yl5(getContext(), 3);
            yl5Var3.q(!z);
            yl5Var3.u(charSequence);
            yl5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
            float M = (iArr2[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            yl5Var3.setTranslationY(M + bm.M(i + 4.33f));
            yl5Var3.d = 3000L;
            yl5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
            yl5Var3.r0 = new oh(yl5Var3, (byte) 8);
            yl5Var3.w();
            u1bVar.addView(yl5Var3, k1f.c(100.0f, -1));
            this.t3 = yl5Var3;
            this.u3 = view;
        }
    }

    public final int r1() {
        int indexOf;
        k5b k5bVar = this.x2;
        if (k5bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                indexOf = k5bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                if (tL_starGiftUnique != null) {
                    indexOf = k5bVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift m1 = m1();
            for (int i = 0; i < this.x2.e(); i++) {
                Object obj = this.x2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.w2;
                    if (savedStarGift2 != null) {
                        if (h1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                            return i;
                        }
                    }
                    if (m1 != null) {
                        TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                        if (m1 != starGift) {
                            if ((m1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && m1.id == starGift.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && i1(this.A2, (TL_stars.TL_starGiftUnique) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final void r2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = op9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i4 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i4, this.H0));
        hxb M2 = lxb.M(i4);
        iwb iwbVar = this.H0;
        frameLayout.setBackground(K);
        lxb.j(frameLayout, K, M2, null, iwbVar);
        j.addView(frameLayout, k1f.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624290, 42, 42, null);
        frameLayout.addView((View) imageView, k1f.r(64, 64, 17));
        imageView.d();
        TextView b = n9f.b(context, 20.0f, nwb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749945;
        } else {
            i2 = 2131749851;
        }
        b.setText(kh6.M0(i2, null));
        j.addView(b, k1f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = n9f.b(context, 14.0f, nwb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749946;
        } else {
            i3 = 2131749852;
        }
        b2.setText(kh6.a0(null, null, i3, kh6.c0(Math.max(10, i))));
        j.addView(b2, k1f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        alertDialog$Builder.o();
    }

    public final TL_stars.SavedStarGift s1(boolean z) {
        int i;
        Object obj;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.M2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            k5b k5bVar = this.x2;
            if (k5bVar != null && i2 >= 0 && i2 < k5bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean s2() {
        if (!b18.o(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = kh6.M0(2131749858, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131749460, null);
        if (c1()) {
            alertDialog$Builder.j(kh6.M0(2131750386, null), new j0b(this, (byte) 2));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final void show() {
        pa7 pa7Var;
        TLRPC.Message message;
        String str;
        if (xi7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.X2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ov8(this, nftitem, str, (byte) 19));
        }
        if (this.z2 != null && this.A2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new qr7(this, deVar, (byte) 28));
        } else if (this.w2 == null && (pa7Var = this.y2) != null && (message = pa7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ov8(this, tL_messageActionStarGift, deVar2, (byte) 17));
                        return;
                    } else if (p1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        s5b.v(this.a, false).J(p1(), new jp9(this, deVar3, (byte) 9));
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

    public final TL_stars.TL_starGiftUnique t1(boolean z) {
        int i;
        Object obj;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.M2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            k5b k5bVar = this.x2;
            if (k5bVar != null && i2 >= 0 && i2 < k5bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final boolean t2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (js8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !b18.o(tL_starGiftUnique)) {
            c D = c.D(this.a);
            if (c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u2(boolean z, de deVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        njc h = njc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, u11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new ea5(this, z, u11Var, runnable, deVar));
        }
    }

    public final TL_stars.TL_starGiftUnique v1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) m1;
        }
        return null;
    }

    public final void v2(int r13, boolean r14, defpackage.lb8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.v2(int, boolean, lb8):void");
    }

    public final boolean w1(boolean z) {
        if (s1(z) == null && t1(z) == null) {
            return false;
        }
        return true;
    }

    public final void w2(boolean z) {
        h3b h3bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        xi7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z2 = !D1;
        boolean D12 = D1(this.a, v1());
        l61 l61Var = this.b2;
        if (D12) {
            xi7.s1(this.a).v5(l1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            h3bVar = this;
        } else {
            long l1 = l1();
            if (l1 >= 0) {
                if (!njc.h(this.a).p()) {
                    e41 P = j().P(2131624214, bm.Q2(kh6.M0(2131750377, null), -1, 2, new tza(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                xi7 s1 = xi7.s1(this.a);
                l61Var.setLoading(true);
                xi7.s1(this.a).G0().a(l1, new bdc(this, s1, l1, (byte) 8));
                return;
            }
            h3bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            xi7.s1(h3bVar.a).v5(h3bVar.l1(), tL_inputEmojiStatusCollectible, v1, null);
        }
        pu puVar = h3bVar.W1.J[1];
        if (!D1) {
            i = 2131231107;
            i2 = 2131750376;
        } else {
            i = 2131231108;
            i2 = 2131750379;
        }
        puVar.e(i, kh6.M0(i2, null), true);
        if (h3bVar.r2) {
            h3bVar.dismiss();
            return;
        }
        lb8 lb8Var = new lb8((byte) 15, h3bVar, z2);
        if (h3bVar.T2.c(0)) {
            lb8Var.run();
        } else {
            h3bVar.v2(0, true, lb8Var);
        }
        l61Var.i(kh6.M0(2131747497, null), !h3bVar.W2, true);
        l61Var.g(null, !h3bVar.W2);
        l61Var.setOnClickListener(new rza(h3bVar, (byte) 14));
    }

    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ea5 ea5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (ea5Var != null) {
                ea5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.s3;
            withdrawstargift.stargift = p1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = p1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ek1(this, ea5Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        FrameLayout frameLayout = this.e2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.g2;
        FrameLayout frameLayout3 = this.c2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.T2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.T2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.T2.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void y2() {
        boolean w1 = w1(false);
        q1b q1bVar = this.Q1;
        q1bVar.setPosition(w1 ? 1 : 0);
        q1bVar.D(false);
        if (this.x2 != null && !w1(true) && this.x2.e() < this.x2.c()) {
            this.x2.a();
        }
    }

    public final boolean z1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || gi3.n(peer) != njc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void z2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_wallet.nftItem nftitem = this.X2;
        LinearLayout linearLayout = this.p2;
        if (nftitem != null && v1 != null) {
            this.Y1.setVisibility(8);
            this.a2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (v1.host_id != null) {
                z = true;
            }
            this.q2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }
}
