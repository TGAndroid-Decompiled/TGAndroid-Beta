package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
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
public class p0b extends lz0 implements zr7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public b0b G2;
    public boolean H2;
    public bza I2;
    public final int[] J2;
    public ly0 K2;
    public int L2;
    public String M2;
    public vi9 N2;
    public final long O1;
    public mo2 O2;
    public final cza P1;
    public boolean P2;
    public final yya Q1;
    public sya Q2;
    public final lm4 R1;
    public Float R2;
    public final View S1;
    public rza S2;
    public u05 T1;
    public ValueAnimator T2;
    public u05 U1;
    public mo2 U2;
    public final aza V1;
    public boolean V2;
    public final l0b W1;
    public TL_wallet.nftItem W2;
    public final zya X1;
    public gwc X2;
    public final ma6 Y1;
    public hwc Y2;
    public final dpb Z1;
    public TL_wallet.walletTransaction Z2;
    public final ma6 a2;
    public final LinearLayout a3;
    public final a61 b2;
    public final TextView b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final ma6 d2;
    public View d3;
    public final FrameLayout e2;
    public zy8 e3;
    public final View f2;
    public boolean f3;
    public final FrameLayout g2;
    public Boolean g3;
    public n0b h2;
    public boolean h3;
    public boolean i2;
    public ArrayList i3;
    public final zya j2;
    public ArrayList j3;
    public final bc[] k2;
    public ArrayList k3;
    public final View l2;
    public boolean l3;
    public final LinearLayout m2;
    public TLRPC.PaymentForm m3;
    public final di2 n2;
    public final mo2[] n3;
    public final TextView o2;
    public final axa o3;
    public final LinearLayout p2;
    public int p3;
    public final di2 q2;
    public Boolean q3;
    public boolean r2;
    public boolean r3;
    public final zya s2;
    public ek5 s3;
    public final TextView t2;
    public View t3;
    public final zya u2;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public t2b x2;
    public s87 y2;
    public String z2;

    public p0b(Context context, int i, long j, rtb rtbVar, View view) {
        super(context, null, false, false, rtbVar);
        this.i2 = false;
        this.J2 = new int[2];
        this.L2 = -1;
        this.M2 = "";
        this.S2 = new rza(0, 0);
        this.V2 = true;
        this.n3 = new mo2[1];
        this.o3 = new axa(this, (byte) 15);
        this.r3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, ol.M(82.0f) / (ol.q.y + ol.m));
        this.w = true;
        this.b = new z56((byte) 26, context, this);
        cza czaVar = new cza(this, context);
        this.P1 = czaVar;
        yya yyaVar = new yya(this, context);
        this.Q1 = yyaVar;
        yyaVar.setAdapter(new yn0((byte) 7, context, this));
        x2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = wtb.h5;
        uub.h(i2, rtbVar, view2);
        FrameLayout.LayoutParams e = sye.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(yyaVar, sye.e(-1, -1, 119));
        I(i2);
        ol.C2(this.j1);
        czaVar.addView(this.j1, sye.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        zya zyaVar = new zya(this, context, (byte) 0);
        this.X1 = zyaVar;
        zyaVar.setOrientation(1);
        zyaVar.setPadding(ol.M(14.0f) + this.s0, ol.M(16.0f), ol.M(14.0f) + this.s0, ol.M(68.0f));
        czaVar.addView(zyaVar, sye.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.a3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.b3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        wt2.t(textView, 1, 40.0f);
        int i4 = wtb.Fi;
        uub.X(textView, i4, rtbVar);
        linearLayout.addView(textView, sye.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.c3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.z6, rtbVar);
        linearLayout.addView(textView2, sye.t(-1, 20, 1, 0, 3, 0, 0));
        zyaVar.addView(linearLayout, sye.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        ma6 ma6Var = new ma6(context, rtbVar);
        this.Y1 = ma6Var;
        int i5 = wtb.q5;
        uub.X(ma6Var, i5, rtbVar);
        ma6Var.setTextSize(1, 12.0f);
        ma6Var.setGravity(17);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setDisablePaddingsOffsetY(true);
        zyaVar.addView(ma6Var, sye.t(-2, -2, 1, 4, -2, 4, 16));
        ma6Var.setVisibility(8);
        dpb dpbVar = new dpb(context, rtbVar);
        this.Z1 = dpbVar;
        zyaVar.addView(dpbVar, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        ma6 ma6Var2 = new ma6(context, rtbVar);
        this.a2 = ma6Var2;
        uub.X(ma6Var2, i5, rtbVar);
        ma6Var2.setTextSize(1, 12.0f);
        ma6Var2.setGravity(17);
        ma6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
        uub.G(ma6Var2, i4, rtbVar);
        ma6Var2.setDisablePaddingsOffsetY(true);
        ma6Var2.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        zyaVar.addView(ma6Var2, sye.t(-2, -2, 1, 4, 2, 4, 8));
        ma6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = wtb.i6;
        eg0 Y = wtb.Y(wtb.v0(i6, rtbVar), 21, 21);
        qub M = uub.M(i6);
        linearLayout2.setBackground(Y);
        uub.j(linearLayout2, Y, null, M, rtbVar);
        di2 di2Var = new di2(24, rtbVar, context);
        this.q2 = di2Var;
        int i7 = wtb.h7;
        int i8 = wtb.j7;
        int i9 = wtb.k7;
        di2Var.b(i7, i8, i9);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(di2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = wtb.j5;
        uub.X(textView3, i10, rtbVar);
        wt2.r(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, sye.t(-2, -2, 16, 9, 0, 0, 0));
        zyaVar.addView(linearLayout2, sye.t(-2, -2, 1, 0, -4, 0, 4));
        d5f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new ywa(this, (byte) 21));
        linearLayout2.setVisibility(8);
        zya zyaVar2 = new zya(this, context, (byte) 1);
        this.j2 = zyaVar2;
        zyaVar2.setOrientation(1);
        zyaVar2.setPadding(ol.M(4.0f) + this.s0, ol.M(24.0f), ol.M(4.0f) + this.s0, ol.M(66.0f));
        czaVar.addView(zyaVar2, sye.e(-1, -1, 55));
        this.k2 = r6;
        bc bcVar = new bc(rtbVar, context, false);
        bcVar.a(2131231828, of6.M0(2131749803, null), of6.M0(2131749338, null));
        zyaVar2.addView(r6[0], sye.o(-1, -2));
        bc bcVar2 = new bc(rtbVar, context, false);
        bcVar2.a(2131231824, of6.M0(2131749797, null), of6.M0(2131749336, null));
        zyaVar2.addView(r6[1], sye.o(-1, -2));
        bc bcVar3 = new bc(rtbVar, context, false);
        bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
        bcVar3.a(2131231931, of6.M0(2131749333, null), of6.M0(2131749334, null));
        zyaVar2.addView(bcVarArr[2], sye.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = wtb.d7;
        uub.h(i11, rtbVar, view3);
        zyaVar2.addView(view3, sye.n(1.0f / ol.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        linearLayout3.setOrientation(0);
        eg0 Y2 = wtb.Y(wtb.v0(i6, rtbVar), 6, 6);
        qub M2 = uub.M(i6);
        linearLayout3.setBackground(Y2);
        uub.j(linearLayout3, Y2, null, M2, rtbVar);
        di2 di2Var2 = new di2(24, rtbVar, context);
        this.n2 = di2Var2;
        di2Var2.b(i7, i8, i9);
        di2Var2.setDrawUnchecked(true);
        di2Var2.a(false, false);
        di2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(di2Var2, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        uub.X(textView4, i10, rtbVar);
        wt2.r(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, sye.t(-2, -2, 16, 9, 0, 0, 0));
        zyaVar2.addView(linearLayout3, sye.t(-2, -2, 1, 0, 0, 0, 4));
        d5f.b(linearLayout3, 0.025f, 1.5f);
        zya zyaVar3 = new zya(this, context, (byte) 2);
        this.s2 = zyaVar3;
        zyaVar3.setOrientation(1);
        zyaVar3.setPadding(ol.M(4.0f) + this.s0, ol.M(20.0f), ol.M(4.0f) + this.s0, ol.M(66.0f));
        czaVar.addView(zyaVar3, sye.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        uub.X(textView5, i10, rtbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(ol.o());
        zyaVar3.addView(textView5, sye.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        uub.X(textView6, i10, rtbVar);
        textView6.setTextSize(1, 14.0f);
        cn9.q(textView6, 17, null, 2131749772);
        zyaVar3.addView(textView6, sye.t(-1, -2, 7, 20, 6, 20, 24));
        bc bcVar4 = new bc(rtbVar, context, false);
        bcVar4.a(2131231828, of6.M0(2131749778, null), of6.M0(2131749779, null));
        zyaVar3.addView(r6[0], sye.o(-1, -2));
        bc bcVar5 = new bc(rtbVar, context, false);
        bcVar5.a(2131231806, of6.M0(2131749776, null), of6.M0(2131749777, null));
        zyaVar3.addView(r6[1], sye.o(-1, -2));
        bc bcVar6 = new bc(rtbVar, context, false);
        bc[] bcVarArr2 = {bcVar4, bcVar5, bcVar6};
        bcVar6.a(2131231918, of6.M0(2131749774, null), of6.M0(2131749775, null));
        zyaVar3.addView(bcVarArr2[2], sye.o(-1, -2));
        zya zyaVar4 = new zya(this, context, (byte) 3);
        this.u2 = zyaVar4;
        zyaVar4.setOrientation(1);
        zyaVar4.setPadding(ol.M(4.0f) + this.s0, ol.M(10.0f), ol.M(4.0f) + this.s0, ol.M(92.0f));
        czaVar.addView(zyaVar4, sye.e(-1, -1, 55));
        bc bcVar7 = new bc(rtbVar, context, false);
        bcVar7.a(2131231828, of6.M0(2131749723, null), of6.M0(2131749724, null));
        zyaVar4.addView(r7[0], sye.o(-1, -2));
        bc bcVar8 = new bc(rtbVar, context, false);
        bcVar8.a(2131231880, of6.M0(2131749721, null), of6.M0(2131749722, null));
        zyaVar4.addView(r7[1], sye.o(-1, -2));
        bc bcVar9 = new bc(rtbVar, context, false);
        bc[] bcVarArr3 = {bcVar7, bcVar8, bcVar9};
        bcVar9.a(2131231802, of6.M0(2131749719, null), of6.M0(2131749720, null));
        zyaVar4.addView(bcVarArr3[2], sye.o(-1, -2));
        zyaVar.setAlpha(1.0f);
        zyaVar2.setAlpha(0.0f);
        zyaVar3.setAlpha(0.0f);
        zyaVar4.setAlpha(0.0f);
        l0b l0bVar = new l0b(context, rtbVar, new axa(this, (byte) 16), new ywa(this, (byte) 22), new ywa(this, (byte) 23), new ywa(this, (byte) 24), new ywa(this, (byte) 25), new ywa(this, (byte) 26), new ywa(this, (byte) 27), new ywa(this, (byte) 28));
        this.W1 = l0bVar;
        l0bVar.N.c.setOnClickListener(new ywa(this, (byte) 19));
        int i12 = this.s0;
        l0bVar.setPadding(i12, 0, i12, 0);
        czaVar.addView(l0bVar, sye.e(-1, -2, 55));
        ls lsVar = this.i1;
        this.F1 = true;
        lsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        uub.h(i2, rtbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        uub.h(i11, rtbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, sye.a(-1.0f, 1.0f / ol.p, 55));
        a61 i13 = ttb.i(24, rtbVar, context, true);
        this.b2 = i13;
        i13.i(of6.M0(2131747545, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = ol.M(14.0f) + this.s0;
        d.rightMargin = ol.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        czaVar.addView(frameLayout, sye.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        uub.h(i2, rtbVar, frameLayout2);
        ma6 ma6Var3 = new ma6(context, null);
        this.d2 = ma6Var3;
        ma6Var3.setTextSize(1, 12.0f);
        uub.X(ma6Var3, i4, rtbVar);
        uub.G(ma6Var3, i4, rtbVar);
        ma6Var3.setGravity(17);
        frameLayout2.addView(ma6Var3, sye.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        czaVar.addView(frameLayout2, sye.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new lu7(this, (byte) 27));
        linearLayout3.setOnClickListener(new ywa(this, (byte) 20));
        lm4 lm4Var = new lm4(context);
        this.R1 = lm4Var;
        czaVar.addView(lm4Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        czaVar.addView(frameLayout3, sye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ol.C2(this.k1);
        czaVar.addView(this.k1, sye.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        aza azaVar = new aza(context);
        this.V1 = azaVar;
        czaVar.addView(azaVar, sye.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        ol.l2(new an9(azaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        if (j >= 0) {
            if (xgc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return ne2.w(5, yg7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            if (xgc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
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
        long n = uh3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(dpb dpbVar, String str, String str2, rtb rtbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return dpbVar.g(str, str2, null, null);
        }
        float M = ol.M(14.0f);
        TextView vyaVar = new vya(dpbVar.getContext(), M);
        vyaVar.setTypeface(ol.o1("fonts/rmono.ttf"));
        int i = 0;
        vyaVar.setTextSize(0, M);
        vyaVar.setLineSpacing(ol.M(2.0f), 1.0f);
        uub.X(vyaVar, wtb.G6, rtbVar);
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
                spannableStringBuilder.setSpan(new zq4(wtb.y6, rtbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        vyaVar.setText(spannableStringBuilder);
        return dpbVar.d(vyaVar, str);
    }

    public static void U0(dpb dpbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = of6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = of6.M0(2131750333, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = of6.M0(2131750341, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        dpbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
            spannableStringBuilder.setSpan(new ta2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new mo2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new mo2(2131231169, 0), 0, spannableString2.length(), 33);
        ol.J2(spannableStringBuilder, spannableString, "👌");
        ol.J2(spannableStringBuilder, spannableString2, "👍");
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
        of6 D0 = of6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return of6.a0(null, null, 2131742327, r0.format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return my6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return of6.M0(2131750143, null);
        }
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return of6.M0(2131749400, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return of6.M0(2131749401, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return of6.M0(2131749403, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return of6.M0(2131749402, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return cc.J0(i);
        } else {
            return "";
        }
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (fy7.n(starGift)) {
            sr srVar = yg7.s1(i).l4;
            if (!srVar.w0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !srVar.s.f;
        }
        return false;
    }

    @Override
    public final boolean A() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        ly0 ly0Var = new ly0(this, (byte) 10);
        this.K2 = ly0Var;
        return ly0Var;
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (np8.A(tL_starGiftUnique) && fy7.n(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.W2 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || uh3.n(peer) != xgc.h(this.a).e()) {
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
        return ol.M(12.0f);
    }

    @Override
    public final CharSequence E0() {
        return this.M2;
    }

    public final void E1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.A2 = tL_starGiftUnique;
        j2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void F1(pd pdVar, s87 s87Var) {
        pdVar.dismiss();
        this.D2 = true;
        g2(s87Var, null);
        super.show();
    }

    public final void G1(pd pdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            pdVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        pdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            t31 Q = b41.b0(S).Q(2131624012, 36, of6.M0(2131748295, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        wj wjVar;
        TL_stars.TL_starGiftUnique v1 = v1();
        a61 a61Var = this.b2;
        if (!a61Var.R && v1 != null && !y1(this.a, v1) && !C1(v1)) {
            boolean n = fy7.n(v1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            long j = this.O1;
            if (n) {
                if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                    j = xgc.h(this.a).e();
                }
                long j2 = j;
                if (this.A2 != null && this.B2 && j2 != xgc.h(this.a).e()) {
                    pz4 pz4Var = new pz4(getContext(), this.H0, v1, j2);
                    pz4Var.A1 = new ko1(this, pz4Var, v1, j2, (byte) 9);
                    pz4Var.show();
                    return;
                }
                Y0(v1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = xgc.h(this.a).e();
            }
            long j3 = j;
            if (v1.resale_ton_only) {
                wjVar = wj.b;
            } else {
                wjVar = wj.a;
            }
            wj wjVar2 = wjVar;
            if (this.A2 != null && this.B2 && j3 != xgc.h(this.a).e()) {
                pz4 pz4Var2 = new pz4(getContext(), this.H0, v1, j3);
                pz4Var2.A1 = new pp1(this, pz4Var2, v1, j3, wjVar2, (byte) 3);
                pz4Var2.show();
                return;
            }
            a61Var.setLoading(true);
            b3b.u(this.a, wjVar2).E(v1, j3, null, true, new gxa(this, null, wjVar2, v1, j3, null, true));
        }
    }

    public final void I1() {
        sya syaVar = this.Q2;
        if (syaVar != null && !syaVar.I) {
            syaVar.dismiss();
        }
        String q1 = q1();
        sya syaVar2 = new sya(this, getContext(), q1, q1, this.H0);
        this.Q2 = syaVar2;
        syaVar2.j2 = new xc9(this, (byte) 11);
        syaVar2.show();
    }

    public final void J1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.J1():void");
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
            b41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new jya(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                fy7.t(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                ttb.x(null, 2131750639, b41.Y(), null);
            } else {
                b41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = of6.M0(2131749838, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = wtb.j5;
            uub.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (of6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(ol.T2(of6.M0(2131749842, null)));
            linearLayout.addView(textView, sye.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (of6.a0) {
                i2 = ol.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = ol.M(9.0f);
            if (of6.a0) {
                M = 0;
            } else {
                M = ol.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            uub.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (of6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(ol.T2(of6.M0(2131749841, null)));
            if (of6.a0) {
                linearLayout2.addView(textView2, sye.o(-1, -2));
                linearLayout2.addView(imageView, sye.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, sye.o(-2, -2));
                linearLayout2.addView(textView2, sye.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (of6.a0) {
                i4 = ol.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = ol.M(9.0f);
            if (of6.a0) {
                M2 = 0;
            } else {
                M2 = ol.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            uub.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            uub.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (of6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(ol.T2(of6.M0(2131749840, null)));
            if (of6.a0) {
                linearLayout3.addView(textView3, sye.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, sye.o(-2, -2));
                linearLayout3.addView(textView3, sye.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(of6.M0(2131749837, null), new bqa(this));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                uub.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (of6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                cn9.q(textView4, i7 | 48, null, 2131749839);
                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(of6.M0(2131747545, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(pdVar);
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
        if (fy7.y(v1)) {
            if (c1()) {
                Q1();
                return;
            } else {
                fy7.t(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
                return;
            }
        }
        e5b.j1(getContext(), this.a, v1, new nya(this, v1, (byte) 2), this.H0);
    }

    public final void M1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.M1():void");
    }

    public final void N1() {
        if (xgc.h(this.a).p() && (D1(this.a, v1()) || this.P2)) {
            v2(false);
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
        long n = uh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(of6.a0(null, null, 2131749771, my6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749773, null));
        if (!xgc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mo2 mo2Var = this.O2;
            if (mo2Var == null) {
                mo2Var = new mo2(2131232251, 0);
                this.O2 = mo2Var;
            }
            spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        a61 a61Var = this.b2;
        a61Var.i(spannableStringBuilder, true, true);
        a61Var.g(null, true);
        a61Var.setOnClickListener(new ywa(this, (byte) 8));
        this.W1.setWearPreview(yg7.s1(this.a).b2(n));
        u2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        s87 s87Var = this.y2;
        int i2 = 0;
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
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
            alertDialog$Builder.a.S = of6.M0(2131749715, null);
            alertDialog$Builder.a.U = of6.a0(null, null, 2131749716, of6.x(i, true));
            z00.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !yg7.s1(this.a).l4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = of6.M0(2131749730, null);
            alertDialog$Builder2.a.U = of6.M0(2131749731, null);
            z00.u(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                oza ozaVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    ozaVar.getClass();
                } else {
                    while (true) {
                        mza[] mzaVarArr = ozaVar.n;
                        if (i2 >= mzaVarArr.length) {
                            break;
                        }
                        mza mzaVar = mzaVarArr[i2];
                        TL_stars.StarGift starGift = mzaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            mzaVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    ozaVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new fxa(this, (byte) 1));
        if (this.N2 == null) {
            vi9 vi9Var = new vi9(this.a, v1.gift_id);
            this.N2 = vi9Var;
            vi9Var.a();
        }
        this.W1.N.setOnAddGift(new nya(this, v1, (byte) 1));
        this.W1.N.setOnClose(new lya(this, (byte) 1));
        u2(4, true, null);
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        if (j > 0 && lhc.c(yg7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, ol.T2(of6.a0(null, null, 2131743383, uh3.s(j)))).k(false);
        } else {
            new g15(getContext(), this.a, j, null, new dxa(this, (byte) 0)).show();
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && v1.fixed_sale) {
            if (!c1()) {
                return;
            }
            my7 my7Var = new my7(this.a, this.H0, new jxa(this, r5, v1, (byte) 1), getContext());
            my7[] my7VarArr = {my7Var};
            wj wjVar = wj.b;
            long j = v1.getResellAmount(wjVar).b;
            my7Var.q1 = true;
            my7Var.r1 = j;
            my7Var.n1.setText(of6.M0(2131750215, null));
            if (j > 0) {
                String b = vj.j(j, wjVar).b();
                EditTextBoldCursor editTextBoldCursor = my7Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                my7Var.s1 = true;
                editTextBoldCursor.setText(b);
                my7Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            my7Var.y0(my7Var.o1);
            my7VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = of6.M0(2131750215, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131749604, null);
        alertDialog$Builder.j(of6.M0(2131750385, null), new pxa(this, (byte) 0));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void R1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!c1()) {
            return;
        }
        my7[] my7VarArr = {new my7(this.a, this.H0, new jxa(this, my7VarArr, v1, (byte) 0), getContext())};
        sr srVar = yg7.s1(this.a).l4;
        my7 my7Var = my7VarArr[0];
        if (v1 != null && v1.onchain_sale) {
            z = v1.fixed_sale;
        } else {
            z = srVar.t.f;
        }
        my7Var.t1 = z;
        if (!my7Var.q1) {
            TextView textView = my7Var.n1;
            if (z) {
                i = 2131749482;
            } else {
                i = 2131749469;
            }
            textView.setText(of6.M0(i, null));
        }
        my7Var.y0(my7Var.o1);
        my7VarArr[0].show();
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            rtb rtbVar = this.H0;
            a61 a61Var = this.b2;
            Objects.requireNonNull(a61Var);
            km7 km7Var = new km7(a61Var, (byte) 7);
            b41 j = j();
            axa axaVar = new axa(this, (byte) 7);
            HashMap hashMap = fy7.a;
            if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = v1.slug;
                fy7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), rtbVar, km7Var, j, new s85(v1, context, i, rtbVar, fy7.i(v1), axaVar));
            }
        }
    }

    public final void T1(long j) {
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !lhc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == xgc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void U1(boolean z, j11 j11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        ih ihVar = new ih(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = ihVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new iya(this, runnable, j11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        b0b b0bVar;
        p0b p0bVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        uu8 uu8Var;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = of6.M0(2131750340, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = of6.M0(2131750333, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = of6.M0(2131750341, null);
            z = false;
        } else {
            return;
        }
        if (!this.H2 && ((b0bVar = this.G2) == null || !b0bVar.o)) {
            boolean[] zArr = new boolean[1];
            w51[] w51VarArr = new w51[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                p0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = new uu8(p0bVar, zArr, starGiftAttribute2, w51VarArr, (byte) 26);
            } else {
                p0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = null;
            }
            w51VarArr[0] = (w51) ((apb) p0bVar.Z1.f(M0, starGiftAttribute2.name, u1, uu8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        g0b g0bVar = new g0b(getContext(), this.H0, new fxa(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        dpb dpbVar = this.Z1;
        tableRow.addView(new cpb(dpbVar, M0), layoutParams);
        tableRow.addView(new apb(dpbVar, g0bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        dpbVar.addView(tableRow);
        b0b b0bVar2 = this.G2;
        if (b0bVar2 != null) {
            if (!z) {
                b0bVar2.d = g0bVar;
            }
            if (z) {
                b0bVar2.c = g0bVar;
            }
            if (z) {
                b0bVar2.b = g0bVar;
            }
        }
    }

    public final void V1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.V1():void");
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        rtb rtbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i3, rtbVar, mode);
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
        linearLayout.addView(imageView, sye.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = wtb.r5;
        uub.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, sye.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232258);
            uub.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, sye.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, pic picVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder T2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(j));
            str = lhc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = yg7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new qza(getContext(), v1, user), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        uub.X(textView, wtb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            T2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = of6.K("Gift2TransferPriceText", (int) j2, ',', n1(), uh3.s(j));
            } else {
                a0 = of6.a0(null, null, 2131749851, n1(), str);
            }
            T2 = ol.T2(a0);
        }
        textView.setText(T2);
        linearLayout.addView(textView, sye.t(-1, -2, 48, 24, 4, 24, 4));
        dpb dpbVar = new dpb(getContext(), this.H0);
        U0(dpbVar, b3b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(dpbVar, b3b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(dpbVar, b3b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            aj0.h();
            dpbVar.g(of6.M0(2131749354, null), z00.i("~", aj0.f(v1.value_currency, aj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(dpbVar, sye.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = e5b.T0(of6.a0(null, null, 2131749858, Integer.valueOf((int) j2)));
        } else {
            M0 = of6.M0(2131749859, null);
        }
        alertDialog$Builder.j(M0, new t72(picVar, (byte) 2));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.Y0 = z;
        pdVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            b3b.v(this.a, false).M(l1());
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
                    this.i3 = null;
                    this.H2 = false;
                    t2b t2bVar = this.x2;
                    if (t2bVar != null) {
                        t2bVar.d();
                    } else {
                        b3b.v(this.a, false).M(this.O1);
                    }
                    ol.d3(runnable);
                    return;
                }
            }
            if (this.x2 == null) {
                b3b.v(this.a, false).M(l1());
            }
            this.H2 = true;
            this.w2 = null;
            this.v2 = false;
            s87 s87Var = new s87(this.a, message, false, false);
            s87Var.L5();
            g2(s87Var, this.x2);
            this.i3 = null;
            this.H2 = false;
            ol.d3(runnable);
            return;
        }
        b3b.v(this.a, false).M(l1());
        dismiss();
    }

    public final void X1(long j, pic picVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            s87 s87Var = this.y2;
            if (s87Var != null && (message = s87Var.k) != null) {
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
        W1(j, j2, null, true, picVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, pz4 pz4Var) {
        b41 j2;
        t2b t2bVar = this.x2;
        if (pz4Var != null) {
            by0 by0Var = pz4Var.c;
            ol.u1(by0Var.findFocus());
            j2 = new b41(by0Var, this.H0);
        } else {
            j2 = j();
        }
        fy7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new mxa(this, pz4Var, (byte) 0), j2, new nxa(this, pz4Var, (byte) 0), new oxa(t2bVar, tL_starGiftUnique, (byte) 0));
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
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
        if (this.T2 == null && (p1 = p1()) != null) {
            s87 s87Var = this.y2;
            long j4 = this.O1;
            if (s87Var != null) {
                TLRPC.MessageAction messageAction = s87Var.k.action;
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
                        if (uh3.n(tL_messageActionStarGift.from_id) != this.y2.Z0()) {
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
                    i = 2131750351;
                } else {
                    i = 2131750352;
                }
                textView.setText(of6.M0(i, null));
            } else if (z2) {
                textView.setText(of6.M0(2131750349, null));
            } else {
                textView.setText(of6.M0(2131750350, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            di2 di2Var = this.n2;
            di2Var.a(z5, false);
            if (this.i3 != null) {
                if (j3 > j || this.m3 != null) {
                    Z1();
                    return;
                }
            } else {
                b3b.v(this.a, false).H(j2, new dxa(this, (byte) 2));
            }
            if (j3 <= j && this.m3 == null) {
                this.l3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = yg7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = di2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = ux0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new qya(this, (byte) 0));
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
        s87 s87Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (s87Var != null) {
            TLRPC.MessageAction messageAction = s87Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean O3 = s87Var.O3();
                if (s87.B0(this.y2.k) == xgc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) yg7.s1(this.a).l4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                if (((z || (O3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !B1(this.a, uh3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g2 = ((int) yg7.s1(this.a).l4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.Z1():void");
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || fy7.n(v1) || !B1(this.a, uh3.n(v1.owner_id))) {
            return false;
        }
        s87 s87Var = this.y2;
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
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
        if (!r2() && z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
            ?? obj = new Object();
            obj.a = of6.M0(2131749852, null);
            obj.b = true;
            obj.e = new ow9(this, r1, (byte) 10);
            Context context = getContext();
            int i = this.a;
            j05 j05Var = new j05(context, i, false, nk0.a(i).b(), null, obj, this.H0);
            j05[] j05VarArr = {j05Var};
            j05Var.show();
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.b1():boolean");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.W2 != null || C1(v1) || z1(v1) || (fy7.y(v1) && A1(this.a, uh3.n(v1.owner_id)))) {
                sr srVar = yg7.s1(this.a).l4;
                if (srVar.w0.f) {
                    if (srVar.s.f || srVar.t.f || C1(v1)) {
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
            String q = uh3.q(yg7.s1(this.a).b2(uh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return ol.O2(of6.a0(null, null, 2131749993, z00.i("@", q)), -1, 0, new kxa(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = of6.M0(2131750217, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(of6.M0(2131747519, null), new mya(this, v1, (byte) 1));
        }
        np8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return c2(starGift.released_by);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.H3;
        l0b l0bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.x2 == ((s2b) objArr[1])) {
                oza ozaVar = l0bVar.N;
                if (ozaVar == null || !ozaVar.i0) {
                    x2();
                }
            }
        } else if (i == ds7.c4) {
            l0bVar.setInWallet((this.Z2 == null && this.W2 == null && s2(v1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return;
        }
        vi9 vi9Var = this.N2;
        if (vi9Var != null) {
            vi9Var.b();
            this.N2 = null;
        }
        b0b b0bVar = this.G2;
        if (b0bVar != null) {
            b0bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, j11 j11Var, j05 j05Var) {
        boolean z;
        TL_wallet.nftItem z2 = z2();
        TL_stars.TL_starGiftUnique v1 = v1();
        if (z2 != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.W2 != null) {
                z = true;
            } else {
                z = false;
            }
            String n1 = n1();
            j11Var.d();
            xxa xxaVar = new xxa(this, j2, j11Var, j, v1, z2, j05Var, z, n1);
            if (stargiftdepositpayload != null) {
                xxaVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = yg7.s1(this.a).j1(j);
            depositstargift.slug = v1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new pc((byte) 0), new lv0(this, j11Var, j05Var, xxaVar, (byte) 16));
        }
    }

    public final void f1(long j, pic picVar) {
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
                s87 s87Var = this.y2;
                if (s87Var != null && (message = s87Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = uh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.to_id = yg7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new lt6(this, picVar, j, j3, (byte) 2));
                return;
            }
            b3b v = b3b.v(this.a, false);
            if (!v.e) {
                v.o(new i69(this, v, j, picVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = yg7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = ux0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new td5(this, tL_inputInvoiceStarGiftTransfer, j, j3, picVar));
        }
    }

    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        a61 a61Var = this.b2;
        if (!a61Var.R && (p1 = p1()) != null) {
            s87 s87Var = this.y2;
            String str = null;
            long j2 = 0;
            if (s87Var != null) {
                TLRPC.MessageAction messageAction = s87Var.k.action;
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
            if (i > 0 || this.m3 != null) {
                a61Var.setLoading(true);
                int i2 = 0;
                di2 di2Var = this.n2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = di2Var.a.q;
                    upgradestargift.stargift = p1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new yxa(this, p1, (byte) 0));
                    return;
                }
                b3b v = b3b.v(this.a, false);
                if (!v.e) {
                    v.o(new jca(this, v, (byte) 19));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.m3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = yg7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = di2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.m3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new du0(this, str, p1, j2, (byte) 5));
            }
        }
    }

    public final void g2(defpackage.s87 r58, defpackage.t2b r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.g2(s87, t2b):void");
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, t2b t2bVar) {
        boolean z;
        boolean z2;
        float f;
        b0b b0bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = t2bVar;
        if (this.Z2 == null && tL_starGiftUnique.resell_amount != null && !A1(this.a, uh3.n(tL_starGiftUnique.owner_id)) && !y1(this.a, tL_starGiftUnique) && !C1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.B2 = z;
        if (!this.H2 && (b0bVar = this.G2) != null && b0bVar.o && (tL_starGiftUnique2 = b0bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            b0bVar.a();
            this.G2 = null;
            l0b l0bVar = this.W1;
            l0bVar.b.setAlpha(1.0f);
            l0bVar.c.setAlpha(0.0f);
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
        TL_wallet.walletTransaction wallettransaction = this.Z2;
        ma6 ma6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            ma6Var.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str3, (byte) 0), null), true, ol.M(2.6666667f), ol.M(0.66f)));
            ma6Var.setVisibility(0);
            uub.X(ma6Var, wtb.q5, this.H0);
        } else {
            f = 0.66f;
            ma6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.Z2;
        ma6 ma6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            ma6Var2.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str3, (byte) 1), null), true, ol.M(2.6666667f), ol.M(f)));
            ma6Var2.setVisibility(0);
        } else {
            ma6Var2.setVisibility(8);
        }
        y2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new ywa(this, (byte) 12));
        }
        if (this.V2) {
            u2(0, false, null);
            this.i1.m0(1);
            this.V2 = false;
        }
        x2();
    }

    public final void i2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.t2b r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.i2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, t2b):void");
    }

    @Override
    public b41 j() {
        return new b41(this.g2, this.H0);
    }

    public final void j2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r43, boolean r44, org.telegram.tgnet.TLObject r45, org.telegram.tgnet.TLRPC.TL_textWithEntities r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.j2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void k0() {
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
    }

    public final int k1() {
        if (this.S2.d(1)) {
            return this.j2.getMeasuredHeight();
        }
        if (this.S2.d(2)) {
            return this.s2.getMeasuredHeight();
        }
        if (this.S2.d(3)) {
            return this.u2.getMeasuredHeight();
        }
        if (this.S2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        vj resellAmount = tL_starGiftUnique.getResellAmount(wj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        SpannableStringBuilder spannableStringBuilder = null;
        a61 a61Var = this.b2;
        if (z) {
            a61Var.i(e5b.t1(e5b.V0(of6.a0(null, null, 2131745860, tL_starGiftUnique.getResellAmount(wj.b).d()), true), true), !this.V2, true);
            if (!fy7.n(tL_starGiftUnique)) {
                spannableStringBuilder = e5b.T0(of6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            a61Var.g(spannableStringBuilder, !this.V2);
            return;
        }
        a61Var.i(e5b.T0(of6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.V2, true);
        a61Var.g(null, !this.V2);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            I(wtb.h5);
            l0b l0bVar = this.W1;
            if (l0bVar != null) {
                l0bVar.l();
            }
            mo2 mo2Var = this.U2;
            if (mo2Var != null) {
                Drawable drawable = mo2Var.c;
                if (drawable instanceof m0b) {
                    ((m0b) drawable).d.setColor(wtb.v0(wtb.Fi, this.H0));
                    a61 a61Var = this.b2;
                    if (a61Var != null) {
                        a61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        s87 s87Var = this.y2;
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return uh3.n(peer2);
                    }
                    if (s87Var.O3()) {
                        return s87.B0(this.y2.k);
                    }
                    return xgc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return uh3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return uh3.n(peer3);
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
                return uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        if (tL_starGiftUnique != null) {
            return uh3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = xgc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        y2();
    }

    public final TL_stars.StarGift m1() {
        s87 s87Var = this.y2;
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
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

    public final void m2(boolean z) {
        int i;
        Object obj;
        u05 u05Var;
        u05 u05Var2;
        u05 u05Var3;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.L2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            t2b t2bVar = this.x2;
            if (t2bVar != null && i2 >= 0 && i2 < t2bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    u05Var = this.U1;
                } else {
                    u05Var = this.T1;
                }
                if (u05Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            u05Var3 = this.U1;
                        } else {
                            u05Var3 = this.T1;
                        }
                        if (h1(u05Var3.w2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            u05Var2 = this.U1;
                        } else {
                            u05Var2 = this.T1;
                        }
                        if (i1(u05Var2.A2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                u05 u05Var4 = new u05(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    u05Var4.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    u05Var4.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                ol.C2(u05Var4.b);
                if (z) {
                    this.U1 = u05Var4;
                } else {
                    this.T1 = u05Var4;
                }
            }
        }
    }

    public final String n1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) m1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return my6.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void n2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = uh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(of6.a0(null, null, 2131749771, my6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749773, null));
        if (n == xgc.h(this.a).e() && !xgc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mo2 mo2Var = this.O2;
            if (mo2Var == null) {
                mo2Var = new mo2(2131232251, 0);
                this.O2 = mo2Var;
            }
            spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        a61 a61Var = this.b2;
        a61Var.i(spannableStringBuilder, true, true);
        a61Var.g(null, true);
        a61Var.setOnClickListener(new ywa(this, (byte) 9));
        this.W1.setWearPreview(yg7.s1(this.a).b2(n));
        u2(2, false, null);
        this.r2 = true;
    }

    public final void o2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null && v1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = p1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = ux0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new yu0(this, charSequence, v1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.H3);
        ds7.f(this.a).b(this, ds7.c4);
    }

    @Override
    public final void onBackPressed() {
        l0b l0bVar;
        oza ozaVar;
        if (this.S2.c(4) && (l0bVar = this.W1) != null && (ozaVar = l0bVar.N) != null) {
            if (ozaVar.i0) {
                return;
            }
            if (ozaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.r2 && this.S2.b > 0 && !this.b2.R && !this.h3) {
            s87 s87Var = this.y2;
            if (s87Var != null) {
                g2(s87Var, null);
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
            u2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.a).n(this, ds7.H3);
        ds7.f(this.a).n(this, ds7.c4);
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
            tL_inputSavedStarGiftChat.peer = yg7.s1(this.a).j1(j);
            s87 s87Var = this.y2;
            if (s87Var != null && (message3 = s87Var.k) != null) {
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
        s87 s87Var2 = this.y2;
        if (s87Var2 != null && (message2 = s87Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                yg7 s1 = yg7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = uh3.n(peer);
                } else {
                    B02 = s87.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (s87Var2 != null && (message = s87Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                yg7 s12 = yg7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = uh3.n(peer2);
                } else {
                    B0 = s87.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        s87 s87Var3 = this.y2;
        if (s87Var3 != null) {
            TLRPC.Message message4 = s87Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = s87Var3.e1();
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

    public final void p2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        x51 x51Var;
        float primaryHorizontal;
        int i;
        ek5 ek5Var = this.s3;
        if ((ek5Var == null || !ek5Var.W || this.t3 != view) && view != null) {
            if (z) {
                if (view instanceof tra) {
                    tra traVar = (tra) view;
                    primaryHorizontal = (traVar.getRightDrawableWidth() / 2.0f) + traVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof tra) {
                    layout = ((tra) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        x51[] x51VarArr = (x51[]) spanned.getSpans(0, spanned.length(), x51.class);
                        if (x51VarArr != null && x51VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(x51VarArr[x51VarArr.length - 1])) + view.getPaddingLeft() + (x51Var.a() / 2.0f);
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
            cza czaVar = this.P1;
            czaVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            ek5 ek5Var2 = this.s3;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
                this.s3 = null;
            }
            ek5 ek5Var3 = new ek5(getContext(), 3);
            ek5Var3.q(!z);
            ek5Var3.u(charSequence);
            ek5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (ol.M(16.0f) + this.s0));
            float M = (iArr2[1] - ol.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            ek5Var3.setTranslationY(M + ol.M(i + 4.33f));
            ek5Var3.d = 3000L;
            ek5Var3.setPadding(ol.M(16.0f) + this.s0, 0, ol.M(16.0f) + this.s0, 0);
            ek5Var3.r0 = new bh(ek5Var3, (byte) 8);
            ek5Var3.w();
            czaVar.addView(ek5Var3, sye.c(100.0f, -1));
            this.s3 = ek5Var3;
            this.t3 = view;
        }
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if ((m1 instanceof TL_stars.TL_starGiftUnique) && m1.slug != null) {
            return yg7.s1(this.a).N2 + "/nft/" + m1.slug;
        }
        return null;
    }

    public final void q2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = cn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ol.M(64.0f);
        int i4 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i4, this.H0));
        qub M2 = uub.M(i4);
        rtb rtbVar = this.H0;
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, rtbVar);
        j.addView(frameLayout, sye.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624289, 42, 42, null);
        frameLayout.addView((View) imageView, sye.r(64, 64, 17));
        imageView.d();
        TextView b = t6f.b(context, 20.0f, wtb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749943;
        } else {
            i2 = 2131749849;
        }
        b.setText(of6.M0(i2, null));
        j.addView(b, sye.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = t6f.b(context, 14.0f, wtb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749944;
        } else {
            i3 = 2131749850;
        }
        b2.setText(of6.a0(null, null, i3, of6.c0(Math.max(10, i))));
        j.addView(b2, sye.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        alertDialog$Builder.o();
    }

    public final int r1() {
        int indexOf;
        t2b t2bVar = this.x2;
        if (t2bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                indexOf = t2bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                if (tL_starGiftUnique != null) {
                    indexOf = t2bVar.indexOf(tL_starGiftUnique);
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

    public final boolean r2() {
        if (!fy7.n(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = of6.M0(2131749856, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131749468, null);
        if (c1()) {
            alertDialog$Builder.j(of6.M0(2131750385, null), new pxa(this, (byte) 2));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(of6.M0(2131747545, null), null);
        }
        alertDialog$Builder.o();
        return true;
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
            int i3 = this.L2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            t2b t2bVar = this.x2;
            if (t2bVar != null && i2 >= 0 && i2 < t2bVar.e()) {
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

    public final boolean s2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (np8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !fy7.n(tL_starGiftUnique)) {
            c D = c.D(this.a);
            if (c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void show() {
        s87 s87Var;
        TLRPC.Message message;
        String str;
        if (yg7.s1(this.a).w2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ss8(this, nftitem, str, (byte) 17));
        }
        if (this.z2 != null && this.A2 == null) {
            pd pdVar = new pd(3, null, getContext());
            pdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new qp7(this, pdVar, (byte) 28));
        } else if (this.w2 == null && (s87Var = this.y2) != null && (message = s87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        pd pdVar2 = new pd(3, null, getContext());
                        pdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ss8(this, tL_messageActionStarGift, pdVar2, (byte) 15));
                        return;
                    } else if (p1() != null) {
                        pd pdVar3 = new pd(3, null, getContext());
                        pdVar3.q(500L);
                        b3b.v(this.a, false).J(p1(), new ow9(this, pdVar3, (byte) 8));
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
        ol.p3(this, 0, false, null);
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
            int i3 = this.L2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            t2b t2bVar = this.x2;
            if (t2bVar != null && i2 >= 0 && i2 < t2bVar.e()) {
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

    public final void t2(boolean z, pd pdVar, j11 j11Var, Runnable runnable) {
        j11Var.d();
        xgc h = xgc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, j11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new j85(this, z, j11Var, runnable, pdVar));
        }
    }

    public final void u2(int r13, boolean r14, defpackage.q88 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.u2(int, boolean, q88):void");
    }

    public final TL_stars.TL_starGiftUnique v1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) m1;
        }
        return null;
    }

    public final void v2(boolean z) {
        boolean z2;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        yg7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z3 = !D1;
        boolean D12 = D1(this.a, v1());
        a61 a61Var = this.b2;
        if (D12) {
            yg7.s1(this.a).t5(l1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long l1 = l1();
            if (l1 >= 0) {
                if (!xgc.h(this.a).p()) {
                    t31 P = j().P(2131624213, ol.O2(of6.M0(2131750376, null), -1, 2, new axa(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                yg7 s1 = yg7.s1(this.a);
                a61Var.setLoading(true);
                yg7.s1(this.a).G0().a(l1, new nac(this, s1, l1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            yg7.s1(this.a).t5(l1(), tL_inputEmojiStatusCollectible, v1);
        }
        eu euVar = this.W1.J[1];
        if (!D1) {
            i = 2131231107;
            i2 = 2131750375;
        } else {
            i = 2131231108;
            i2 = 2131750378;
        }
        euVar.e(i, of6.M0(i2, null), true);
        if (this.r2) {
            dismiss();
            return;
        }
        q88 q88Var = new q88((byte) 18, this, z2);
        if (this.S2.c(0)) {
            q88Var.run();
        } else {
            u2(0, true, q88Var);
        }
        a61Var.i(of6.M0(2131747545, null), !this.V2, true);
        a61Var.g(null, !this.V2);
        a61Var.setOnClickListener(new ywa(this, (byte) 13));
    }

    public final boolean w1(boolean z) {
        if (s1(z) == null && t1(z) == null) {
            return false;
        }
        return true;
    }

    public final void w2() {
        FrameLayout frameLayout = this.e2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.g2;
        FrameLayout frameLayout3 = this.c2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.S2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.S2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.S2.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, j85 j85Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (j85Var != null) {
                j85Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.r3;
            withdrawstargift.stargift = p1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = p1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new tj1(this, j85Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        boolean w1 = w1(false);
        yya yyaVar = this.Q1;
        yyaVar.setPosition(w1 ? 1 : 0);
        yyaVar.C(false);
        if (this.x2 != null && !w1(true) && this.x2.e() < this.x2.c()) {
            this.x2.a();
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_wallet.nftItem nftitem = this.W2;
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

    @Override
    public final boolean z() {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final boolean z1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || uh3.n(peer) != xgc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem z2() {
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (s2(v1)) {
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
}
