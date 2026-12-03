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
public class q0b extends mz0 implements as7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public c0b G2;
    public boolean H2;
    public cza I2;
    public final int[] J2;
    public my0 K2;
    public int L2;
    public String M2;
    public wi9 N2;
    public final long O1;
    public no2 O2;
    public final dza P1;
    public boolean P2;
    public final zya Q1;
    public tya Q2;
    public final mm4 R1;
    public Float R2;
    public final View S1;
    public sza S2;
    public w05 T1;
    public ValueAnimator T2;
    public w05 U1;
    public no2 U2;
    public final bza V1;
    public boolean V2;
    public final m0b W1;
    public TL_wallet.nftItem W2;
    public final aza X1;
    public hwc X2;
    public final oa6 Y1;
    public iwc Y2;
    public final epb Z1;
    public TL_wallet.walletTransaction Z2;
    public final oa6 a2;
    public final LinearLayout a3;
    public final b61 b2;
    public final TextView b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final oa6 d2;
    public View d3;
    public final FrameLayout e2;
    public bz8 e3;
    public final View f2;
    public boolean f3;
    public final FrameLayout g2;
    public Boolean g3;
    public o0b h2;
    public boolean h3;
    public boolean i2;
    public ArrayList i3;
    public final aza j2;
    public ArrayList j3;
    public final bc[] k2;
    public ArrayList k3;
    public final View l2;
    public boolean l3;
    public final LinearLayout m2;
    public TLRPC.PaymentForm m3;
    public final ei2 n2;
    public final no2[] n3;
    public final TextView o2;
    public final bxa o3;
    public final LinearLayout p2;
    public int p3;
    public final ei2 q2;
    public Boolean q3;
    public boolean r2;
    public boolean r3;
    public final aza s2;
    public gk5 s3;
    public final TextView t2;
    public View t3;
    public final aza u2;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public u2b x2;
    public u87 y2;
    public String z2;

    public q0b(Context context, int i, long j, stb stbVar, View view) {
        super(context, null, false, false, stbVar);
        this.i2 = false;
        this.J2 = new int[2];
        this.L2 = -1;
        this.M2 = "";
        this.S2 = new sza(0, 0);
        this.V2 = true;
        this.n3 = new no2[1];
        this.o3 = new bxa(this, (byte) 15);
        this.r3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, pl.M(82.0f) / (pl.q.y + pl.m));
        this.w = true;
        this.b = new b66((byte) 26, context, this);
        dza dzaVar = new dza(this, context);
        this.P1 = dzaVar;
        zya zyaVar = new zya(this, context);
        this.Q1 = zyaVar;
        zyaVar.setAdapter(new zn0((byte) 7, context, this));
        x2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = wtb.h5;
        uub.h(i2, stbVar, view2);
        FrameLayout.LayoutParams e = sye.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(zyaVar, sye.e(-1, -1, 119));
        I(i2);
        pl.D2(this.j1);
        dzaVar.addView(this.j1, sye.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        aza azaVar = new aza(this, context, (byte) 0);
        this.X1 = azaVar;
        azaVar.setOrientation(1);
        azaVar.setPadding(pl.M(14.0f) + this.s0, pl.M(16.0f), pl.M(14.0f) + this.s0, pl.M(68.0f));
        dzaVar.addView(azaVar, sye.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.a3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.b3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        zt2.s(textView, 1, 40.0f);
        int i4 = wtb.Fi;
        uub.X(textView, i4, stbVar);
        linearLayout.addView(textView, sye.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.c3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.z6, stbVar);
        linearLayout.addView(textView2, sye.t(-1, 20, 1, 0, 3, 0, 0));
        azaVar.addView(linearLayout, sye.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        oa6 oa6Var = new oa6(context, stbVar);
        this.Y1 = oa6Var;
        int i5 = wtb.q5;
        uub.X(oa6Var, i5, stbVar);
        oa6Var.setTextSize(1, 12.0f);
        oa6Var.setGravity(17);
        oa6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        uub.G(oa6Var, wtb.Xc, stbVar);
        oa6Var.setDisablePaddingsOffsetY(true);
        azaVar.addView(oa6Var, sye.t(-2, -2, 1, 4, -2, 4, 16));
        oa6Var.setVisibility(8);
        epb epbVar = new epb(context, stbVar);
        this.Z1 = epbVar;
        azaVar.addView(epbVar, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        oa6 oa6Var2 = new oa6(context, stbVar);
        this.a2 = oa6Var2;
        uub.X(oa6Var2, i5, stbVar);
        oa6Var2.setTextSize(1, 12.0f);
        oa6Var2.setGravity(17);
        oa6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        uub.G(oa6Var2, i4, stbVar);
        oa6Var2.setDisablePaddingsOffsetY(true);
        oa6Var2.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        azaVar.addView(oa6Var2, sye.t(-2, -2, 1, 4, 2, 4, 8));
        oa6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = wtb.i6;
        fg0 Y = wtb.Y(wtb.v0(i6, stbVar), 21, 21);
        qub M = uub.M(i6);
        linearLayout2.setBackground(Y);
        uub.j(linearLayout2, Y, null, M, stbVar);
        ei2 ei2Var = new ei2(24, stbVar, context);
        this.q2 = ei2Var;
        int i7 = wtb.h7;
        int i8 = wtb.j7;
        int i9 = wtb.k7;
        ei2Var.b(i7, i8, i9);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(false, false);
        ei2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ei2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = wtb.j5;
        uub.X(textView3, i10, stbVar);
        zt2.q(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, sye.t(-2, -2, 16, 9, 0, 0, 0));
        azaVar.addView(linearLayout2, sye.t(-2, -2, 1, 0, -4, 0, 4));
        d5f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new zwa(this, (byte) 21));
        linearLayout2.setVisibility(8);
        aza azaVar2 = new aza(this, context, (byte) 1);
        this.j2 = azaVar2;
        azaVar2.setOrientation(1);
        azaVar2.setPadding(pl.M(4.0f) + this.s0, pl.M(24.0f), pl.M(4.0f) + this.s0, pl.M(66.0f));
        dzaVar.addView(azaVar2, sye.e(-1, -1, 55));
        this.k2 = r6;
        bc bcVar = new bc(stbVar, context, false);
        bcVar.a(2131231828, qf6.M0(2131749803, null), qf6.M0(2131749338, null));
        azaVar2.addView(r6[0], sye.o(-1, -2));
        bc bcVar2 = new bc(stbVar, context, false);
        bcVar2.a(2131231824, qf6.M0(2131749797, null), qf6.M0(2131749336, null));
        azaVar2.addView(r6[1], sye.o(-1, -2));
        bc bcVar3 = new bc(stbVar, context, false);
        bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
        bcVar3.a(2131231931, qf6.M0(2131749333, null), qf6.M0(2131749334, null));
        azaVar2.addView(bcVarArr[2], sye.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = wtb.d7;
        uub.h(i11, stbVar, view3);
        azaVar2.addView(view3, sye.n(1.0f / pl.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout3.setOrientation(0);
        fg0 Y2 = wtb.Y(wtb.v0(i6, stbVar), 6, 6);
        qub M2 = uub.M(i6);
        linearLayout3.setBackground(Y2);
        uub.j(linearLayout3, Y2, null, M2, stbVar);
        ei2 ei2Var2 = new ei2(24, stbVar, context);
        this.n2 = ei2Var2;
        ei2Var2.b(i7, i8, i9);
        ei2Var2.setDrawUnchecked(true);
        ei2Var2.a(false, false);
        ei2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ei2Var2, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        uub.X(textView4, i10, stbVar);
        zt2.q(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, sye.t(-2, -2, 16, 9, 0, 0, 0));
        azaVar2.addView(linearLayout3, sye.t(-2, -2, 1, 0, 0, 0, 4));
        d5f.b(linearLayout3, 0.025f, 1.5f);
        aza azaVar3 = new aza(this, context, (byte) 2);
        this.s2 = azaVar3;
        azaVar3.setOrientation(1);
        azaVar3.setPadding(pl.M(4.0f) + this.s0, pl.M(20.0f), pl.M(4.0f) + this.s0, pl.M(66.0f));
        dzaVar.addView(azaVar3, sye.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        uub.X(textView5, i10, stbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(pl.o());
        azaVar3.addView(textView5, sye.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        uub.X(textView6, i10, stbVar);
        textView6.setTextSize(1, 14.0f);
        ep9.p(textView6, 17, null, 2131749772);
        azaVar3.addView(textView6, sye.t(-1, -2, 7, 20, 6, 20, 24));
        bc bcVar4 = new bc(stbVar, context, false);
        bcVar4.a(2131231828, qf6.M0(2131749778, null), qf6.M0(2131749779, null));
        azaVar3.addView(r6[0], sye.o(-1, -2));
        bc bcVar5 = new bc(stbVar, context, false);
        bcVar5.a(2131231806, qf6.M0(2131749776, null), qf6.M0(2131749777, null));
        azaVar3.addView(r6[1], sye.o(-1, -2));
        bc bcVar6 = new bc(stbVar, context, false);
        bc[] bcVarArr2 = {bcVar4, bcVar5, bcVar6};
        bcVar6.a(2131231918, qf6.M0(2131749774, null), qf6.M0(2131749775, null));
        azaVar3.addView(bcVarArr2[2], sye.o(-1, -2));
        aza azaVar4 = new aza(this, context, (byte) 3);
        this.u2 = azaVar4;
        azaVar4.setOrientation(1);
        azaVar4.setPadding(pl.M(4.0f) + this.s0, pl.M(10.0f), pl.M(4.0f) + this.s0, pl.M(92.0f));
        dzaVar.addView(azaVar4, sye.e(-1, -1, 55));
        bc bcVar7 = new bc(stbVar, context, false);
        bcVar7.a(2131231828, qf6.M0(2131749723, null), qf6.M0(2131749724, null));
        azaVar4.addView(r7[0], sye.o(-1, -2));
        bc bcVar8 = new bc(stbVar, context, false);
        bcVar8.a(2131231880, qf6.M0(2131749721, null), qf6.M0(2131749722, null));
        azaVar4.addView(r7[1], sye.o(-1, -2));
        bc bcVar9 = new bc(stbVar, context, false);
        bc[] bcVarArr3 = {bcVar7, bcVar8, bcVar9};
        bcVar9.a(2131231802, qf6.M0(2131749719, null), qf6.M0(2131749720, null));
        azaVar4.addView(bcVarArr3[2], sye.o(-1, -2));
        azaVar.setAlpha(1.0f);
        azaVar2.setAlpha(0.0f);
        azaVar3.setAlpha(0.0f);
        azaVar4.setAlpha(0.0f);
        m0b m0bVar = new m0b(context, stbVar, new bxa(this, (byte) 16), new zwa(this, (byte) 22), new zwa(this, (byte) 23), new zwa(this, (byte) 24), new zwa(this, (byte) 25), new zwa(this, (byte) 26), new zwa(this, (byte) 27), new zwa(this, (byte) 28));
        this.W1 = m0bVar;
        m0bVar.N.c.setOnClickListener(new zwa(this, (byte) 19));
        int i12 = this.s0;
        m0bVar.setPadding(i12, 0, i12, 0);
        dzaVar.addView(m0bVar, sye.e(-1, -2, 55));
        ms msVar = this.i1;
        this.F1 = true;
        msVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        uub.h(i2, stbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        uub.h(i11, stbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, sye.a(-1.0f, 1.0f / pl.p, 55));
        b61 i13 = zzb.i(24, stbVar, context, true);
        this.b2 = i13;
        i13.i(qf6.M0(2131747545, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = pl.M(14.0f) + this.s0;
        d.rightMargin = pl.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        dzaVar.addView(frameLayout, sye.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        uub.h(i2, stbVar, frameLayout2);
        oa6 oa6Var3 = new oa6(context, null);
        this.d2 = oa6Var3;
        oa6Var3.setTextSize(1, 12.0f);
        uub.X(oa6Var3, i4, stbVar);
        uub.G(oa6Var3, i4, stbVar);
        oa6Var3.setGravity(17);
        frameLayout2.addView(oa6Var3, sye.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        dzaVar.addView(frameLayout2, sye.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new mu7(this, (byte) 27));
        linearLayout3.setOnClickListener(new zwa(this, (byte) 20));
        mm4 mm4Var = new mm4(context);
        this.R1 = mm4Var;
        dzaVar.addView(mm4Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        dzaVar.addView(frameLayout3, sye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        pl.D2(this.k1);
        dzaVar.addView(this.k1, sye.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        bza bzaVar = new bza(context);
        this.V1 = bzaVar;
        dzaVar.addView(bzaVar, sye.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        pl.m2(new bn9(bzaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        if (j >= 0) {
            if (ygc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return oe2.w(5, ah7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            if (ygc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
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
        long n = vh3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(epb epbVar, String str, String str2, stb stbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return epbVar.g(str, str2, null, null);
        }
        float M = pl.M(14.0f);
        TextView wyaVar = new wya(epbVar.getContext(), M);
        wyaVar.setTypeface(pl.p1("fonts/rmono.ttf"));
        int i = 0;
        wyaVar.setTextSize(0, M);
        wyaVar.setLineSpacing(pl.M(2.0f), 1.0f);
        uub.X(wyaVar, wtb.G6, stbVar);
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
                spannableStringBuilder.setSpan(new br4(wtb.y6, stbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        wyaVar.setText(spannableStringBuilder);
        return epbVar.d(wyaVar, str);
    }

    public static void U0(epb epbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qf6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qf6.M0(2131750333, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = qf6.M0(2131750341, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        epbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
            spannableStringBuilder.setSpan(new ua2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new no2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new no2(2131231169, 0), 0, spannableString2.length(), 33);
        pl.K2(spannableStringBuilder, spannableString, "👌");
        pl.K2(spannableStringBuilder, spannableString2, "👍");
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
        qf6 D0 = qf6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return qf6.a0(null, null, 2131742325, r0.format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return x07.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return qf6.M0(2131750143, null);
        }
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return qf6.M0(2131749400, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return qf6.M0(2131749401, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return qf6.M0(2131749403, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return qf6.M0(2131749402, null);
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
        if (gy7.n(starGift)) {
            tr trVar = ah7.s1(i).n4;
            if (!trVar.w0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !trVar.s.f;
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
    public final lc9 B0(mc9 mc9Var) {
        my0 my0Var = new my0(this, (byte) 10);
        this.K2 = my0Var;
        return my0Var;
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (op8.A(tL_starGiftUnique) && gy7.n(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.W2 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || vh3.n(peer) != ygc.h(this.a).e()) {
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
        return pl.M(12.0f);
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

    public final void F1(qd qdVar, u87 u87Var) {
        qdVar.dismiss();
        this.D2 = true;
        g2(u87Var, null);
        super.show();
    }

    public final void G1(qd qdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            qdVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        qdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            u31 Q = c41.b0(S).Q(2131624012, 36, qf6.M0(2131748295, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        xj xjVar;
        TL_stars.TL_starGiftUnique v1 = v1();
        b61 b61Var = this.b2;
        if (!b61Var.R && v1 != null && !y1(this.a, v1) && !C1(v1)) {
            boolean n = gy7.n(v1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            long j = this.O1;
            if (n) {
                if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                    j = ygc.h(this.a).e();
                }
                long j2 = j;
                if (this.A2 != null && this.B2 && j2 != ygc.h(this.a).e()) {
                    rz4 rz4Var = new rz4(getContext(), this.H0, v1, j2);
                    rz4Var.A1 = new qo1(this, rz4Var, v1, j2, (byte) 9);
                    rz4Var.show();
                    return;
                }
                Y0(v1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = ygc.h(this.a).e();
            }
            long j3 = j;
            if (v1.resale_ton_only) {
                xjVar = xj.b;
            } else {
                xjVar = xj.a;
            }
            xj xjVar2 = xjVar;
            if (this.A2 != null && this.B2 && j3 != ygc.h(this.a).e()) {
                rz4 rz4Var2 = new rz4(getContext(), this.H0, v1, j3);
                rz4Var2.A1 = new rp1(this, rz4Var2, v1, j3, xjVar2, (byte) 3);
                rz4Var2.show();
                return;
            }
            b61Var.setLoading(true);
            c3b.u(this.a, xjVar2).E(v1, j3, null, true, new hxa(this, null, xjVar2, v1, j3, null, true));
        }
    }

    public final void I1() {
        tya tyaVar = this.Q2;
        if (tyaVar != null && !tyaVar.I) {
            tyaVar.dismiss();
        }
        String q1 = q1();
        tya tyaVar2 = new tya(this, getContext(), q1, q1, this.H0);
        this.Q2 = tyaVar2;
        tyaVar2.j2 = new yc9(this, (byte) 11);
        tyaVar2.show();
    }

    public final void J1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.J1():void");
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
            c41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new kya(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                gy7.t(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                zzb.x(null, 2131750639, c41.Y(), null);
            } else {
                c41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = qf6.M0(2131749838, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = wtb.j5;
            uub.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (qf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(pl.U2(qf6.M0(2131749842, null)));
            linearLayout.addView(textView, sye.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (qf6.a0) {
                i2 = pl.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = pl.M(9.0f);
            if (qf6.a0) {
                M = 0;
            } else {
                M = pl.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            uub.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (qf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(pl.U2(qf6.M0(2131749841, null)));
            if (qf6.a0) {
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
            if (qf6.a0) {
                i4 = pl.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = pl.M(9.0f);
            if (qf6.a0) {
                M2 = 0;
            } else {
                M2 = pl.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            uub.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            uub.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (qf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(pl.U2(qf6.M0(2131749840, null)));
            if (qf6.a0) {
                linearLayout3.addView(textView3, sye.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, sye.o(-2, -2));
                linearLayout3.addView(textView3, sye.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(qf6.M0(2131749837, null), new cqa(this));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                uub.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (qf6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                ep9.p(textView4, i7 | 48, null, 2131749839);
                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(qf6.M0(2131747545, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(qdVar);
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
        if (gy7.y(v1)) {
            if (c1()) {
                Q1();
                return;
            } else {
                gy7.t(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
                return;
            }
        }
        f5b.j1(getContext(), this.a, v1, new oya(this, v1, (byte) 2), this.H0);
    }

    public final void M1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.M1():void");
    }

    public final void N1() {
        if (ygc.h(this.a).p() && (D1(this.a, v1()) || this.P2)) {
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
        long n = vh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(qf6.a0(null, null, 2131749771, x07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131749773, null));
        if (!ygc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            no2 no2Var = this.O2;
            if (no2Var == null) {
                no2Var = new no2(2131232251, 0);
                this.O2 = no2Var;
            }
            spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        b61 b61Var = this.b2;
        b61Var.i(spannableStringBuilder, true, true);
        b61Var.g(null, true);
        b61Var.setOnClickListener(new zwa(this, (byte) 8));
        this.W1.setWearPreview(ah7.s1(this.a).b2(n));
        u2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        u87 u87Var = this.y2;
        int i2 = 0;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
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
            alertDialog$Builder.a.S = qf6.M0(2131749715, null);
            alertDialog$Builder.a.U = qf6.a0(null, null, 2131749716, qf6.x(i, true));
            a10.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !ah7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = qf6.M0(2131749730, null);
            alertDialog$Builder2.a.U = qf6.M0(2131749731, null);
            a10.u(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                pza pzaVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    pzaVar.getClass();
                } else {
                    while (true) {
                        nza[] nzaVarArr = pzaVar.n;
                        if (i2 >= nzaVarArr.length) {
                            break;
                        }
                        nza nzaVar = nzaVarArr[i2];
                        TL_stars.StarGift starGift = nzaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            nzaVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    pzaVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new gxa(this, (byte) 1));
        if (this.N2 == null) {
            wi9 wi9Var = new wi9(this.a, v1.gift_id);
            this.N2 = wi9Var;
            wi9Var.a();
        }
        this.W1.N.setOnAddGift(new oya(this, v1, (byte) 1));
        this.W1.N.setOnClose(new mya(this, (byte) 1));
        u2(4, true, null);
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        if (j > 0 && mhc.c(ah7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, pl.U2(qf6.a0(null, null, 2131743381, vh3.s(j)))).k(false);
        } else {
            new i15(getContext(), this.a, j, null, new exa(this, (byte) 0)).show();
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && v1.fixed_sale) {
            if (!c1()) {
                return;
            }
            ny7 ny7Var = new ny7(this.a, this.H0, new kxa(this, r5, v1, (byte) 1), getContext());
            ny7[] ny7VarArr = {ny7Var};
            xj xjVar = xj.b;
            long j = v1.getResellAmount(xjVar).b;
            ny7Var.q1 = true;
            ny7Var.r1 = j;
            ny7Var.n1.setText(qf6.M0(2131750215, null));
            if (j > 0) {
                String b = wj.j(j, xjVar).b();
                EditTextBoldCursor editTextBoldCursor = ny7Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                ny7Var.s1 = true;
                editTextBoldCursor.setText(b);
                ny7Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            ny7Var.y0(ny7Var.o1);
            ny7VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = qf6.M0(2131750215, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131749604, null);
        alertDialog$Builder.j(qf6.M0(2131750385, null), new qxa(this, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void R1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!c1()) {
            return;
        }
        ny7[] ny7VarArr = {new ny7(this.a, this.H0, new kxa(this, ny7VarArr, v1, (byte) 0), getContext())};
        tr trVar = ah7.s1(this.a).n4;
        ny7 ny7Var = ny7VarArr[0];
        if (v1 != null && v1.onchain_sale) {
            z = v1.fixed_sale;
        } else {
            z = trVar.t.f;
        }
        ny7Var.t1 = z;
        if (!ny7Var.q1) {
            TextView textView = ny7Var.n1;
            if (z) {
                i = 2131749482;
            } else {
                i = 2131749469;
            }
            textView.setText(qf6.M0(i, null));
        }
        ny7Var.y0(ny7Var.o1);
        ny7VarArr[0].show();
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            stb stbVar = this.H0;
            b61 b61Var = this.b2;
            Objects.requireNonNull(b61Var);
            lm7 lm7Var = new lm7(b61Var, (byte) 7);
            c41 j = j();
            bxa bxaVar = new bxa(this, (byte) 7);
            HashMap hashMap = gy7.a;
            if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = v1.slug;
                gy7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), stbVar, lm7Var, j, new u85(v1, context, i, stbVar, gy7.i(v1), bxaVar));
            }
        }
    }

    public final void T1(long j) {
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
            this.s3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !mhc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == ygc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void U1(boolean z, k11 k11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        jh jhVar = new jh(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = jhVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new jya(this, runnable, k11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        c0b c0bVar;
        q0b q0bVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        uu8 uu8Var;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qf6.M0(2131750340, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qf6.M0(2131750333, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = qf6.M0(2131750341, null);
            z = false;
        } else {
            return;
        }
        if (!this.H2 && ((c0bVar = this.G2) == null || !c0bVar.o)) {
            boolean[] zArr = new boolean[1];
            x51[] x51VarArr = new x51[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                q0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = new uu8(q0bVar, zArr, starGiftAttribute2, x51VarArr, (byte) 26);
            } else {
                q0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = null;
            }
            x51VarArr[0] = (x51) ((bpb) q0bVar.Z1.f(M0, starGiftAttribute2.name, u1, uu8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        h0b h0bVar = new h0b(getContext(), this.H0, new gxa(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        epb epbVar = this.Z1;
        tableRow.addView(new dpb(epbVar, M0), layoutParams);
        tableRow.addView(new bpb(epbVar, h0bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        epbVar.addView(tableRow);
        c0b c0bVar2 = this.G2;
        if (c0bVar2 != null) {
            if (!z) {
                c0bVar2.d = h0bVar;
            }
            if (z) {
                c0bVar2.c = h0bVar;
            }
            if (z) {
                c0bVar2.b = h0bVar;
            }
        }
    }

    public final void V1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.V1():void");
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        stb stbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i3, stbVar, mode);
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

    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, qic qicVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder U2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(j));
            str = mhc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = ah7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new rza(getContext(), v1, user), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        uub.X(textView, wtb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            U2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = qf6.K("Gift2TransferPriceText", (int) j2, ',', n1(), vh3.s(j));
            } else {
                a0 = qf6.a0(null, null, 2131749851, n1(), str);
            }
            U2 = pl.U2(a0);
        }
        textView.setText(U2);
        linearLayout.addView(textView, sye.t(-1, -2, 48, 24, 4, 24, 4));
        epb epbVar = new epb(getContext(), this.H0);
        U0(epbVar, c3b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(epbVar, c3b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(epbVar, c3b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            bj0.h();
            epbVar.g(qf6.M0(2131749354, null), a10.i("~", bj0.f(v1.value_currency, bj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(epbVar, sye.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = f5b.T0(qf6.a0(null, null, 2131749858, Integer.valueOf((int) j2)));
        } else {
            M0 = qf6.M0(2131749859, null);
        }
        alertDialog$Builder.j(M0, new u72(qicVar, (byte) 2));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.Y0 = z;
        qdVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            c3b.v(this.a, false).M(l1());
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
                    u2b u2bVar = this.x2;
                    if (u2bVar != null) {
                        u2bVar.d();
                    } else {
                        c3b.v(this.a, false).M(this.O1);
                    }
                    pl.e3(runnable);
                    return;
                }
            }
            if (this.x2 == null) {
                c3b.v(this.a, false).M(l1());
            }
            this.H2 = true;
            this.w2 = null;
            this.v2 = false;
            u87 u87Var = new u87(this.a, message, false, false);
            u87Var.M5();
            g2(u87Var, this.x2);
            this.i3 = null;
            this.H2 = false;
            pl.e3(runnable);
            return;
        }
        c3b.v(this.a, false).M(l1());
        dismiss();
    }

    public final void X1(long j, qic qicVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            u87 u87Var = this.y2;
            if (u87Var != null && (message = u87Var.k) != null) {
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
        W1(j, j2, null, true, qicVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rz4 rz4Var) {
        c41 j2;
        u2b u2bVar = this.x2;
        if (rz4Var != null) {
            cy0 cy0Var = rz4Var.c;
            pl.v1(cy0Var.findFocus());
            j2 = new c41(cy0Var, this.H0);
        } else {
            j2 = j();
        }
        gy7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new nxa(this, rz4Var, (byte) 0), j2, new oxa(this, rz4Var, (byte) 0), new pxa(u2bVar, tL_starGiftUnique, (byte) 0));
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
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
            this.s3 = null;
        }
        if (this.T2 == null && (p1 = p1()) != null) {
            u87 u87Var = this.y2;
            long j4 = this.O1;
            if (u87Var != null) {
                TLRPC.MessageAction messageAction = u87Var.k.action;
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
                        if (vh3.n(tL_messageActionStarGift.from_id) != this.y2.a1()) {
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
                textView.setText(qf6.M0(i, null));
            } else if (z2) {
                textView.setText(qf6.M0(2131750349, null));
            } else {
                textView.setText(qf6.M0(2131750350, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            ei2 ei2Var = this.n2;
            ei2Var.a(z5, false);
            if (this.i3 != null) {
                if (j3 > j || this.m3 != null) {
                    Z1();
                    return;
                }
            } else {
                c3b.v(this.a, false).H(j2, new exa(this, (byte) 2));
            }
            if (j3 <= j && this.m3 == null) {
                this.l3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ah7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = ei2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = vx0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new rya(this, (byte) 0));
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
        u87 u87Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (u87Var != null) {
            TLRPC.MessageAction messageAction = u87Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean P3 = u87Var.P3();
                if (u87.B0(this.y2.k) == ygc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) ah7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                if (((z || (P3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !B1(this.a, vh3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g2 = ((int) ah7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.Z1():void");
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || gy7.n(v1) || !B1(this.a, vh3.n(v1.owner_id))) {
            return false;
        }
        u87 u87Var = this.y2;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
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
            obj.a = qf6.M0(2131749852, null);
            obj.b = true;
            obj.e = new pw9(this, r1, (byte) 10);
            Context context = getContext();
            int i = this.a;
            l05 l05Var = new l05(context, i, false, ok0.a(i).b(), null, obj, this.H0);
            l05[] l05VarArr = {l05Var};
            l05Var.show();
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.b1():boolean");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.W2 != null || C1(v1) || z1(v1) || (gy7.y(v1) && A1(this.a, vh3.n(v1.owner_id)))) {
                tr trVar = ah7.s1(this.a).n4;
                if (trVar.w0.f) {
                    if (trVar.s.f || trVar.t.f || C1(v1)) {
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
            String q = vh3.q(ah7.s1(this.a).b2(vh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return pl.P2(qf6.a0(null, null, 2131749993, a10.i("@", q)), -1, 0, new lxa(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = qf6.M0(2131750217, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(qf6.M0(2131747519, null), new nya(this, v1, (byte) 1));
        }
        op8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return c2(starGift.released_by);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.H3;
        m0b m0bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.x2 == ((t2b) objArr[1])) {
                pza pzaVar = m0bVar.N;
                if (pzaVar == null || !pzaVar.i0) {
                    x2();
                }
            }
        } else if (i == es7.c4) {
            m0bVar.setInWallet((this.Z2 == null && this.W2 == null && s2(v1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return;
        }
        wi9 wi9Var = this.N2;
        if (wi9Var != null) {
            wi9Var.b();
            this.N2 = null;
        }
        c0b c0bVar = this.G2;
        if (c0bVar != null) {
            c0bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, k11 k11Var, l05 l05Var) {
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
            k11Var.d();
            yxa yxaVar = new yxa(this, j2, k11Var, j, v1, z2, l05Var, z, n1);
            if (stargiftdepositpayload != null) {
                yxaVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = ah7.s1(this.a).j1(j);
            depositstargift.slug = v1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new qc((byte) 0), new mv0(this, k11Var, l05Var, yxaVar, (byte) 16));
        }
    }

    public final void f1(long j, qic qicVar) {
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
                u87 u87Var = this.y2;
                if (u87Var != null && (message = u87Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = vh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.to_id = ah7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new nt6(this, qicVar, j, j3, (byte) 2));
                return;
            }
            c3b v = c3b.v(this.a, false);
            if (!v.e) {
                v.o(new j69(this, v, j, qicVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = ah7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = vx0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new vd5(this, tL_inputInvoiceStarGiftTransfer, j, j3, qicVar));
        }
    }

    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        b61 b61Var = this.b2;
        if (!b61Var.R && (p1 = p1()) != null) {
            u87 u87Var = this.y2;
            String str = null;
            long j2 = 0;
            if (u87Var != null) {
                TLRPC.MessageAction messageAction = u87Var.k.action;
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
                b61Var.setLoading(true);
                int i2 = 0;
                ei2 ei2Var = this.n2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = ei2Var.a.q;
                    upgradestargift.stargift = p1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new zxa(this, p1, (byte) 0));
                    return;
                }
                c3b v = c3b.v(this.a, false);
                if (!v.e) {
                    v.o(new kca(this, v, (byte) 19));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.m3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ah7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = ei2Var.a.q;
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
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new eu0(this, str, p1, j2, (byte) 5));
            }
        }
    }

    public final void g2(defpackage.u87 r58, defpackage.u2b r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.g2(u87, u2b):void");
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, u2b u2bVar) {
        boolean z;
        boolean z2;
        float f;
        c0b c0bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = u2bVar;
        if (this.Z2 == null && tL_starGiftUnique.resell_amount != null && !A1(this.a, vh3.n(tL_starGiftUnique.owner_id)) && !y1(this.a, tL_starGiftUnique) && !C1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.B2 = z;
        if (!this.H2 && (c0bVar = this.G2) != null && c0bVar.o && (tL_starGiftUnique2 = c0bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            c0bVar.a();
            this.G2 = null;
            m0b m0bVar = this.W1;
            m0bVar.b.setAlpha(1.0f);
            m0bVar.c.setAlpha(0.0f);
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
        oa6 oa6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            oa6Var.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str3, (byte) 0), null), true, pl.M(2.6666667f), pl.M(0.66f)));
            oa6Var.setVisibility(0);
            uub.X(oa6Var, wtb.q5, this.H0);
        } else {
            f = 0.66f;
            oa6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.Z2;
        oa6 oa6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            oa6Var2.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str3, (byte) 1), null), true, pl.M(2.6666667f), pl.M(f)));
            oa6Var2.setVisibility(0);
        } else {
            oa6Var2.setVisibility(8);
        }
        y2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new zwa(this, (byte) 12));
        }
        if (this.V2) {
            u2(0, false, null);
            this.i1.m0(1);
            this.V2 = false;
        }
        x2();
    }

    public final void i2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.u2b r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.i2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, u2b):void");
    }

    @Override
    public c41 j() {
        return new c41(this.g2, this.H0);
    }

    public final void j2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r43, boolean r44, org.telegram.tgnet.TLObject r45, org.telegram.tgnet.TLRPC.TL_textWithEntities r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.j2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void k0() {
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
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
        wj resellAmount = tL_starGiftUnique.getResellAmount(xj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        SpannableStringBuilder spannableStringBuilder = null;
        b61 b61Var = this.b2;
        if (z) {
            b61Var.i(f5b.t1(f5b.V0(qf6.a0(null, null, 2131745858, tL_starGiftUnique.getResellAmount(xj.b).d()), true), true), !this.V2, true);
            if (!gy7.n(tL_starGiftUnique)) {
                spannableStringBuilder = f5b.T0(qf6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            b61Var.g(spannableStringBuilder, !this.V2);
            return;
        }
        b61Var.i(f5b.T0(qf6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.V2, true);
        b61Var.g(null, !this.V2);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            I(wtb.h5);
            m0b m0bVar = this.W1;
            if (m0bVar != null) {
                m0bVar.l();
            }
            no2 no2Var = this.U2;
            if (no2Var != null) {
                Drawable drawable = no2Var.c;
                if (drawable instanceof n0b) {
                    ((n0b) drawable).d.setColor(wtb.v0(wtb.Fi, this.H0));
                    b61 b61Var = this.b2;
                    if (b61Var != null) {
                        b61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        u87 u87Var = this.y2;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return vh3.n(peer2);
                    }
                    if (u87Var.P3()) {
                        return u87.B0(this.y2.k);
                    }
                    return ygc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return vh3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return vh3.n(peer3);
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
                return vh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        if (tL_starGiftUnique != null) {
            return vh3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = ygc.h(this.a).e();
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
        u87 u87Var = this.y2;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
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
        w05 w05Var;
        w05 w05Var2;
        w05 w05Var3;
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
            u2b u2bVar = this.x2;
            if (u2bVar != null && i2 >= 0 && i2 < u2bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    w05Var = this.U1;
                } else {
                    w05Var = this.T1;
                }
                if (w05Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            w05Var3 = this.U1;
                        } else {
                            w05Var3 = this.T1;
                        }
                        if (h1(w05Var3.w2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            w05Var2 = this.U1;
                        } else {
                            w05Var2 = this.T1;
                        }
                        if (i1(w05Var2.A2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                w05 w05Var4 = new w05(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    w05Var4.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    w05Var4.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                pl.D2(w05Var4.b);
                if (z) {
                    this.U1 = w05Var4;
                } else {
                    this.T1 = w05Var4;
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
            return x07.m(tL_starGiftUnique.num, ',', sb);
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
        long n = vh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(qf6.a0(null, null, 2131749771, x07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131749773, null));
        if (n == ygc.h(this.a).e() && !ygc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            no2 no2Var = this.O2;
            if (no2Var == null) {
                no2Var = new no2(2131232251, 0);
                this.O2 = no2Var;
            }
            spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        b61 b61Var = this.b2;
        b61Var.i(spannableStringBuilder, true, true);
        b61Var.g(null, true);
        b61Var.setOnClickListener(new zwa(this, (byte) 9));
        this.W1.setWearPreview(ah7.s1(this.a).b2(n));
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
            JSONObject u = vx0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new zu0(this, charSequence, v1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.H3);
        es7.f(this.a).b(this, es7.c4);
    }

    @Override
    public final void onBackPressed() {
        m0b m0bVar;
        pza pzaVar;
        if (this.S2.c(4) && (m0bVar = this.W1) != null && (pzaVar = m0bVar.N) != null) {
            if (pzaVar.i0) {
                return;
            }
            if (pzaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.r2 && this.S2.b > 0 && !this.b2.R && !this.h3) {
            u87 u87Var = this.y2;
            if (u87Var != null) {
                g2(u87Var, null);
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
        es7.f(this.a).n(this, es7.H3);
        es7.f(this.a).n(this, es7.c4);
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
            tL_inputSavedStarGiftChat.peer = ah7.s1(this.a).j1(j);
            u87 u87Var = this.y2;
            if (u87Var != null && (message3 = u87Var.k) != null) {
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
        u87 u87Var2 = this.y2;
        if (u87Var2 != null && (message2 = u87Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ah7 s1 = ah7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = vh3.n(peer);
                } else {
                    B02 = u87.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (u87Var2 != null && (message = u87Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ah7 s12 = ah7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = vh3.n(peer2);
                } else {
                    B0 = u87.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        u87 u87Var3 = this.y2;
        if (u87Var3 != null) {
            TLRPC.Message message4 = u87Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = u87Var3.f1();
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
        y51 y51Var;
        float primaryHorizontal;
        int i;
        gk5 gk5Var = this.s3;
        if ((gk5Var == null || !gk5Var.W || this.t3 != view) && view != null) {
            if (z) {
                if (view instanceof ura) {
                    ura uraVar = (ura) view;
                    primaryHorizontal = (uraVar.getRightDrawableWidth() / 2.0f) + uraVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof ura) {
                    layout = ((ura) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        y51[] y51VarArr = (y51[]) spanned.getSpans(0, spanned.length(), y51.class);
                        if (y51VarArr != null && y51VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(y51VarArr[y51VarArr.length - 1])) + view.getPaddingLeft() + (y51Var.a() / 2.0f);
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
            dza dzaVar = this.P1;
            dzaVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            gk5 gk5Var2 = this.s3;
            if (gk5Var2 != null) {
                gk5Var2.f(true);
                this.s3 = null;
            }
            gk5 gk5Var3 = new gk5(getContext(), 3);
            gk5Var3.q(!z);
            gk5Var3.u(charSequence);
            gk5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (pl.M(16.0f) + this.s0));
            float M = (iArr2[1] - pl.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            gk5Var3.setTranslationY(M + pl.M(i + 4.33f));
            gk5Var3.d = 3000L;
            gk5Var3.setPadding(pl.M(16.0f) + this.s0, 0, pl.M(16.0f) + this.s0, 0);
            gk5Var3.r0 = new ch(gk5Var3, (byte) 8);
            gk5Var3.w();
            dzaVar.addView(gk5Var3, sye.c(100.0f, -1));
            this.s3 = gk5Var3;
            this.t3 = view;
        }
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if ((m1 instanceof TL_stars.TL_starGiftUnique) && m1.slug != null) {
            return ah7.s1(this.a).P2 + "/nft/" + m1.slug;
        }
        return null;
    }

    public final void q2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout i4 = ep9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(64.0f);
        int i5 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i5, this.H0));
        qub M2 = uub.M(i5);
        stb stbVar = this.H0;
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, stbVar);
        i4.addView(frameLayout, sye.t(64, 64, 49, 0, 6, 0, 0));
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
        b.setText(qf6.M0(i2, null));
        i4.addView(b, sye.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = t6f.b(context, 14.0f, wtb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749944;
        } else {
            i3 = 2131749850;
        }
        b2.setText(qf6.a0(null, null, i3, qf6.c0(Math.max(10, i))));
        i4.addView(b2, sye.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i4);
        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
        alertDialog$Builder.o();
    }

    public final int r1() {
        int indexOf;
        u2b u2bVar = this.x2;
        if (u2bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                indexOf = u2bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                if (tL_starGiftUnique != null) {
                    indexOf = u2bVar.indexOf(tL_starGiftUnique);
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
        if (!gy7.n(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = qf6.M0(2131749856, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131749468, null);
        if (c1()) {
            alertDialog$Builder.j(qf6.M0(2131750385, null), new qxa(this, (byte) 2));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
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
            u2b u2bVar = this.x2;
            if (u2bVar != null && i2 >= 0 && i2 < u2bVar.e()) {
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
        if (op8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !gy7.n(tL_starGiftUnique)) {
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
        u87 u87Var;
        TLRPC.Message message;
        String str;
        if (ah7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ts8(this, nftitem, str, (byte) 17));
        }
        if (this.z2 != null && this.A2 == null) {
            qd qdVar = new qd(3, null, getContext());
            qdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new rp7(this, qdVar, (byte) 28));
        } else if (this.w2 == null && (u87Var = this.y2) != null && (message = u87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        qd qdVar2 = new qd(3, null, getContext());
                        qdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ts8(this, tL_messageActionStarGift, qdVar2, (byte) 15));
                        return;
                    } else if (p1() != null) {
                        qd qdVar3 = new qd(3, null, getContext());
                        qdVar3.q(500L);
                        c3b.v(this.a, false).J(p1(), new pw9(this, qdVar3, (byte) 8));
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
        pl.q3(this, 0, false, null);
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
            u2b u2bVar = this.x2;
            if (u2bVar != null && i2 >= 0 && i2 < u2bVar.e()) {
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

    public final void t2(boolean z, qd qdVar, k11 k11Var, Runnable runnable) {
        k11Var.d();
        ygc h = ygc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, k11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new l85(this, z, k11Var, runnable, qdVar));
        }
    }

    public final void u2(int r13, boolean r14, defpackage.r88 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0b.u2(int, boolean, r88):void");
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
        ah7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z3 = !D1;
        boolean D12 = D1(this.a, v1());
        b61 b61Var = this.b2;
        if (D12) {
            ah7.s1(this.a).v5(l1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long l1 = l1();
            if (l1 >= 0) {
                if (!ygc.h(this.a).p()) {
                    u31 P = j().P(2131624213, pl.P2(qf6.M0(2131750376, null), -1, 2, new bxa(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ah7 s1 = ah7.s1(this.a);
                b61Var.setLoading(true);
                ah7.s1(this.a).G0().a(l1, new oac(this, s1, l1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            ah7.s1(this.a).v5(l1(), tL_inputEmojiStatusCollectible, v1);
        }
        fu fuVar = this.W1.J[1];
        if (!D1) {
            i = 2131231107;
            i2 = 2131750375;
        } else {
            i = 2131231108;
            i2 = 2131750378;
        }
        fuVar.e(i, qf6.M0(i2, null), true);
        if (this.r2) {
            dismiss();
            return;
        }
        r88 r88Var = new r88((byte) 15, this, z2);
        if (this.S2.c(0)) {
            r88Var.run();
        } else {
            u2(0, true, r88Var);
        }
        b61Var.i(qf6.M0(2131747545, null), !this.V2, true);
        b61Var.g(null, !this.V2);
        b61Var.setOnClickListener(new zwa(this, (byte) 13));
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

    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, l85 l85Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (l85Var != null) {
                l85Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new uj1(this, l85Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        boolean w1 = w1(false);
        zya zyaVar = this.Q1;
        zyaVar.setPosition(w1 ? 1 : 0);
        zyaVar.C(false);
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
                if (peer == null || vh3.n(peer) != ygc.h(this.a).e()) {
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
