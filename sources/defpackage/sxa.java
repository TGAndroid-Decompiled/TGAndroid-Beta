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
public class sxa extends nz0 implements kp7 {
    public TL_stars.SavedStarGift A2;
    public wza B2;
    public s67 C2;
    public String D2;
    public TL_stars.TL_starGiftUnique E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public exa K2;
    public boolean L2;
    public dwa M2;
    public final int[] N2;
    public ny0 O2;
    public int P2;
    public String Q2;
    public fg9 R2;
    public final long S1;
    public do2 S2;
    public final ewa T1;
    public boolean T2;
    public final awa U1;
    public uva U2;
    public final xk4 V1;
    public Float V2;
    public final View W1;
    public uwa W2;
    public fz4 X1;
    public ValueAnimator X2;
    public fz4 Y1;
    public do2 Y2;
    public final cwa Z1;
    public boolean Z2;
    public final oxa a2;
    public TL_wallet.nftItem a3;
    public final bwa b2;
    public htc b3;
    public final n86 c2;
    public itc c3;
    public final hmb d2;
    public TL_wallet.walletTransaction d3;
    public final n86 e2;
    public final LinearLayout e3;
    public final c61 f2;
    public final TextView f3;
    public final FrameLayout g2;
    public final TextView g3;
    public final n86 h2;
    public View h3;
    public final FrameLayout i2;
    public gw8 i3;
    public final View j2;
    public boolean j3;
    public final FrameLayout k2;
    public Boolean k3;
    public qxa l2;
    public boolean l3;
    public boolean m2;
    public ArrayList m3;
    public final bwa n2;
    public ArrayList n3;
    public final bc[] o2;
    public ArrayList o3;
    public final View p2;
    public boolean p3;
    public final LinearLayout q2;
    public TLRPC.PaymentForm q3;
    public final vh2 r2;
    public final do2[] r3;
    public final TextView s2;
    public final eua s3;
    public final LinearLayout t2;
    public int t3;
    public final vh2 u2;
    public Boolean u3;
    public boolean v2;
    public boolean v3;
    public final bwa w2;
    public ei5 w3;
    public final TextView x2;
    public View x3;
    public final bwa y2;
    public boolean z2;

    public sxa(Context context, int i, long j, wqb wqbVar, View view) {
        super(context, null, false, false, wqbVar);
        this.m2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new uwa(0, 0);
        this.Z2 = true;
        this.r3 = new do2[1];
        this.s3 = new eua(this, (byte) 15);
        this.v3 = true;
        this.a = i;
        this.S1 = j;
        this.u1 = Math.max(0.05f, hm.L(82.0f) / (hm.q.y + hm.m));
        this.x = true;
        this.b = new a46((byte) 26, context, this);
        ewa ewaVar = new ewa(this, context);
        this.T1 = ewaVar;
        awa awaVar = new awa(this, context);
        this.U1 = awaVar;
        awaVar.setAdapter(new bo0((byte) 7, context, this));
        D2();
        View view2 = new View(context);
        this.W1 = view2;
        int i2 = brb.h5;
        asb.h(i2, wqbVar, view2);
        FrameLayout.LayoutParams e = dve.e(-1, 50, 80);
        int i3 = this.u0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(awaVar, dve.e(-1, -1, 119));
        L(i2);
        hm.B2(this.n1);
        ewaVar.addView(this.n1, dve.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.n1.setDefaultFocusHighlightEnabled(false);
        }
        bwa bwaVar = new bwa(this, context, (byte) 0);
        this.b2 = bwaVar;
        bwaVar.setOrientation(1);
        bwaVar.setPadding(hm.L(14.0f) + this.u0, hm.L(16.0f), hm.L(14.0f) + this.u0, hm.L(68.0f));
        ewaVar.addView(bwaVar, dve.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ht2.t(textView, 1, 40.0f);
        int i4 = brb.Fi;
        asb.X(textView, i4, wqbVar);
        linearLayout.addView(textView, dve.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.z6, wqbVar);
        linearLayout.addView(textView2, dve.t(-1, 20, 1, 0, 3, 0, 0));
        bwaVar.addView(linearLayout, dve.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        n86 n86Var = new n86(context, wqbVar);
        this.c2 = n86Var;
        int i5 = brb.q5;
        asb.X(n86Var, i5, wqbVar);
        n86Var.setTextSize(1, 12.0f);
        n86Var.setGravity(17);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setDisablePaddingsOffsetY(true);
        bwaVar.addView(n86Var, dve.t(-2, -2, 1, 4, -2, 4, 16));
        n86Var.setVisibility(8);
        hmb hmbVar = new hmb(context, wqbVar);
        this.d2 = hmbVar;
        bwaVar.addView(hmbVar, dve.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        n86 n86Var2 = new n86(context, wqbVar);
        this.e2 = n86Var2;
        asb.X(n86Var2, i5, wqbVar);
        n86Var2.setTextSize(1, 12.0f);
        n86Var2.setGravity(17);
        n86Var2.setLineSpacing(hm.L(2.0f), 1.0f);
        asb.G(n86Var2, i4, wqbVar);
        n86Var2.setDisablePaddingsOffsetY(true);
        n86Var2.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        bwaVar.addView(n86Var2, dve.t(-2, -2, 1, 4, 2, 4, 8));
        n86Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.t2 = linearLayout2;
        linearLayout2.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = brb.i6;
        hg0 Y = brb.Y(brb.v0(i6, wqbVar), 21, 21);
        wrb M = asb.M(i6);
        linearLayout2.setBackground(Y);
        asb.j(linearLayout2, Y, null, M, wqbVar);
        vh2 vh2Var = new vh2(24, wqbVar, context);
        this.u2 = vh2Var;
        int i7 = brb.h7;
        int i8 = brb.j7;
        int i9 = brb.k7;
        vh2Var.b(i7, i8, i9);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = brb.j5;
        asb.X(textView3, i10, wqbVar);
        ht2.r(14.0f, 1, 2131750318, textView3, null);
        linearLayout2.addView(textView3, dve.t(-2, -2, 16, 9, 0, 0, 0));
        bwaVar.addView(linearLayout2, dve.t(-2, -2, 1, 0, -4, 0, 4));
        s1f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new cua(this, (byte) 21));
        linearLayout2.setVisibility(8);
        bwa bwaVar2 = new bwa(this, context, (byte) 1);
        this.n2 = bwaVar2;
        bwaVar2.setOrientation(1);
        bwaVar2.setPadding(hm.L(4.0f) + this.u0, hm.L(24.0f), hm.L(4.0f) + this.u0, hm.L(66.0f));
        ewaVar.addView(bwaVar2, dve.e(-1, -1, 55));
        this.o2 = r6;
        bc bcVar = new bc(wqbVar, context, false);
        bcVar.a(2131231826, nd6.M0(2131749779, null), nd6.M0(2131749314, null));
        bwaVar2.addView(r6[0], dve.o(-1, -2));
        bc bcVar2 = new bc(wqbVar, context, false);
        bcVar2.a(2131231822, nd6.M0(2131749773, null), nd6.M0(2131749312, null));
        bwaVar2.addView(r6[1], dve.o(-1, -2));
        bc bcVar3 = new bc(wqbVar, context, false);
        bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
        bcVar3.a(2131231929, nd6.M0(2131749309, null), nd6.M0(2131749310, null));
        bwaVar2.addView(bcVarArr[2], dve.o(-1, -2));
        View view3 = new View(context);
        this.p2 = view3;
        int i11 = brb.d7;
        asb.h(i11, wqbVar, view3);
        bwaVar2.addView(view3, dve.n(1.0f / hm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.q2 = linearLayout3;
        linearLayout3.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        linearLayout3.setOrientation(0);
        hg0 Y2 = brb.Y(brb.v0(i6, wqbVar), 6, 6);
        wrb M2 = asb.M(i6);
        linearLayout3.setBackground(Y2);
        asb.j(linearLayout3, Y2, null, M2, wqbVar);
        vh2 vh2Var2 = new vh2(24, wqbVar, context);
        this.r2 = vh2Var2;
        vh2Var2.b(i7, i8, i9);
        vh2Var2.setDrawUnchecked(true);
        vh2Var2.a(false, false);
        vh2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(vh2Var2, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.s2 = textView4;
        asb.X(textView4, i10, wqbVar);
        ht2.r(14.0f, 1, 2131750326, textView4, null);
        linearLayout3.addView(textView4, dve.t(-2, -2, 16, 9, 0, 0, 0));
        bwaVar2.addView(linearLayout3, dve.t(-2, -2, 1, 0, 0, 0, 4));
        s1f.b(linearLayout3, 0.025f, 1.5f);
        bwa bwaVar3 = new bwa(this, context, (byte) 2);
        this.w2 = bwaVar3;
        bwaVar3.setOrientation(1);
        bwaVar3.setPadding(hm.L(4.0f) + this.u0, hm.L(20.0f), hm.L(4.0f) + this.u0, hm.L(66.0f));
        ewaVar.addView(bwaVar3, dve.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.x2 = textView5;
        asb.X(textView5, i10, wqbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(hm.o());
        bwaVar3.addView(textView5, dve.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        asb.X(textView6, i10, wqbVar);
        textView6.setTextSize(1, 14.0f);
        mk9.q(textView6, 17, null, 2131749748);
        bwaVar3.addView(textView6, dve.t(-1, -2, 7, 20, 6, 20, 24));
        bc bcVar4 = new bc(wqbVar, context, false);
        bcVar4.a(2131231826, nd6.M0(2131749754, null), nd6.M0(2131749755, null));
        bwaVar3.addView(r6[0], dve.o(-1, -2));
        bc bcVar5 = new bc(wqbVar, context, false);
        bcVar5.a(2131231804, nd6.M0(2131749752, null), nd6.M0(2131749753, null));
        bwaVar3.addView(r6[1], dve.o(-1, -2));
        bc bcVar6 = new bc(wqbVar, context, false);
        bc[] bcVarArr2 = {bcVar4, bcVar5, bcVar6};
        bcVar6.a(2131231916, nd6.M0(2131749750, null), nd6.M0(2131749751, null));
        bwaVar3.addView(bcVarArr2[2], dve.o(-1, -2));
        bwa bwaVar4 = new bwa(this, context, (byte) 3);
        this.y2 = bwaVar4;
        bwaVar4.setOrientation(1);
        bwaVar4.setPadding(hm.L(4.0f) + this.u0, hm.L(10.0f), hm.L(4.0f) + this.u0, hm.L(92.0f));
        ewaVar.addView(bwaVar4, dve.e(-1, -1, 55));
        bc bcVar7 = new bc(wqbVar, context, false);
        bcVar7.a(2131231826, nd6.M0(2131749699, null), nd6.M0(2131749700, null));
        bwaVar4.addView(r7[0], dve.o(-1, -2));
        bc bcVar8 = new bc(wqbVar, context, false);
        bcVar8.a(2131231878, nd6.M0(2131749697, null), nd6.M0(2131749698, null));
        bwaVar4.addView(r7[1], dve.o(-1, -2));
        bc bcVar9 = new bc(wqbVar, context, false);
        bc[] bcVarArr3 = {bcVar7, bcVar8, bcVar9};
        bcVar9.a(2131231800, nd6.M0(2131749695, null), nd6.M0(2131749696, null));
        bwaVar4.addView(bcVarArr3[2], dve.o(-1, -2));
        bwaVar.setAlpha(1.0f);
        bwaVar2.setAlpha(0.0f);
        bwaVar3.setAlpha(0.0f);
        bwaVar4.setAlpha(0.0f);
        oxa oxaVar = new oxa(context, wqbVar, new eua(this, (byte) 16), new cua(this, (byte) 22), new cua(this, (byte) 23), new cua(this, (byte) 24), new cua(this, (byte) 25), new cua(this, (byte) 26), new cua(this, (byte) 27), new cua(this, (byte) 28));
        this.a2 = oxaVar;
        oxaVar.N.c.setOnClickListener(new cua(this, (byte) 19));
        int i12 = this.u0;
        oxaVar.setPadding(i12, 0, i12, 0);
        ewaVar.addView(oxaVar, dve.e(-1, -2, 55));
        zs zsVar = this.m1;
        this.J1 = true;
        zsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        asb.h(i2, wqbVar, frameLayout);
        View view4 = new View(context);
        this.j2 = view4;
        asb.h(i11, wqbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, dve.a(-1.0f, 1.0f / hm.p, 55));
        c61 i13 = yqb.i(24, wqbVar, context, true);
        this.f2 = i13;
        i13.i(nd6.M0(2131747526, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = hm.L(14.0f) + this.u0;
        d.rightMargin = hm.L(14.0f) + this.u0;
        frameLayout.addView(i13, d);
        ewaVar.addView(frameLayout, dve.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        asb.h(i2, wqbVar, frameLayout2);
        n86 n86Var3 = new n86(context, null);
        this.h2 = n86Var3;
        n86Var3.setTextSize(1, 12.0f);
        asb.X(n86Var3, i4, wqbVar);
        asb.G(n86Var3, i4, wqbVar);
        n86Var3.setGravity(17);
        frameLayout2.addView(n86Var3, dve.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        ewaVar.addView(frameLayout2, dve.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.n1.setOnScrollListener(new ur7(this, (byte) 26));
        linearLayout3.setOnClickListener(new cua(this, (byte) 20));
        xk4 xk4Var = new xk4(context);
        this.V1 = xk4Var;
        ewaVar.addView(xk4Var, dve.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.k2 = frameLayout3;
        frameLayout3.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        ewaVar.addView(frameLayout3, dve.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        hm.B2(this.o1);
        ewaVar.addView(this.o1, dve.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        cwa cwaVar = new cwa(context);
        this.Z1 = cwaVar;
        ewaVar.addView(cwaVar, dve.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        hm.k2(new kk9(cwaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static String A1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return nd6.M0(2131749376, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return nd6.M0(2131749377, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return nd6.M0(2131749379, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return nd6.M0(2131749378, null);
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

    public static boolean E1(int i, TL_stars.StarGift starGift) {
        if (nv7.n(starGift)) {
            gs gsVar = ye7.t1(i).m4;
            if (!gsVar.v0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !gsVar.s.f;
        }
        return false;
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (aec.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return de2.w(5, ye7.t1(i).N0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            if (aec.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        if (N0 == null || !N0.creator) {
            return false;
        }
        return true;
    }

    public static boolean J1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = fh3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(n));
            if (Y1 != null) {
                TLRPC.EmojiStatus emojiStatus = Y1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-n));
            if (N0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow Z0(hmb hmbVar, String str, String str2, wqb wqbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return hmbVar.g(str, str2, null, null);
        }
        float L = hm.L(14.0f);
        TextView xvaVar = new xva(hmbVar.getContext(), L);
        xvaVar.setTypeface(hm.n1("fonts/rmono.ttf"));
        int i = 0;
        xvaVar.setTextSize(0, L);
        xvaVar.setLineSpacing(hm.L(2.0f), 1.0f);
        asb.X(xvaVar, brb.G6, wqbVar);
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
                spannableStringBuilder.setSpan(new kp4(brb.y6, wqbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        xvaVar.setText(spannableStringBuilder);
        return hmbVar.d(xvaVar, str);
    }

    public static void a1(hmb hmbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = nd6.M0(2131750316, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = nd6.M0(2131750309, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = nd6.M0(2131750317, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        hmbVar.f(str, starGiftAttribute.name, A1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e S = LaunchActivity.S();
        if (S == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        S.showAsSheet(eVar, obj);
    }

    public static SpannableStringBuilder k2(String str) {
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
            spannableStringBuilder.setSpan(new ia2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new do2(2131231183, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new do2(2131231167, 0), 0, spannableString2.length(), 33);
        hm.I2(spannableStringBuilder, spannableString, "👌");
        hm.I2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean n1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean o1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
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

    public static String p1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        nd6 D0 = nd6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return nd6.a0(null, null, 2131742382, r0.format(date), D0.o0().format(date));
    }

    public static String u1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ow6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return nd6.M0(2131750119, null);
        }
    }

    public final void A2(int r13, boolean r14, defpackage.z58 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.A2(int, boolean, z58):void");
    }

    public final TL_stars.TL_starGiftUnique B1() {
        TL_stars.StarGift s1 = s1();
        if (s1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) s1;
        }
        return null;
    }

    public final void B2(boolean z) {
        boolean z2;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        ye7.f1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z3 = !J1;
        boolean J12 = J1(this.a, B1());
        c61 c61Var = this.f2;
        if (J12) {
            ye7.t1(this.a).v5(r1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long r1 = r1();
            if (r1 >= 0) {
                if (!aec.h(this.a).p()) {
                    v31 P = j().P(2131624211, hm.N2(nd6.M0(2131750352, null), -1, 2, new eua(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ye7 t1 = ye7.t1(this.a);
                c61Var.setLoading(true);
                ye7.t1(this.a).H0().a(r1, new q7c(this, t1, r1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = B1.id;
            ye7.t1(this.a).v5(r1(), tL_inputEmojiStatusCollectible, B1);
        }
        su suVar = this.a2.J[1];
        if (!J1) {
            i = 2131231105;
            i2 = 2131750351;
        } else {
            i = 2131231106;
            i2 = 2131750354;
        }
        suVar.e(i, nd6.M0(i2, null), true);
        if (this.v2) {
            dismiss();
            return;
        }
        z58 z58Var = new z58((byte) 18, this, z2);
        if (this.W2.c(0)) {
            z58Var.run();
        } else {
            A2(0, true, z58Var);
        }
        c61Var.i(nd6.M0(2131747526, null), !this.Z2, true);
        c61Var.g(null, !this.Z2);
        c61Var.setOnClickListener(new cua(this, (byte) 13));
    }

    public final boolean C1(boolean z) {
        if (y1(z) == null && z1(z) == null) {
            return false;
        }
        return true;
    }

    public final void C2() {
        FrameLayout frameLayout = this.i2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.k2;
        FrameLayout frameLayout3 = this.g2;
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

    @Override
    public final boolean D() {
        if (this.W2.c(4)) {
            boolean z = this.a2.N.i0;
        }
        return false;
    }

    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, k65 k65Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 == null) {
            if (k65Var != null) {
                k65Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.v3;
            withdrawstargift.stargift = v1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = v1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new sj1(this, k65Var, twoStepVerificationActivity, z));
    }

    public final void D2() {
        boolean C1 = C1(false);
        awa awaVar = this.U1;
        awaVar.setPosition(C1 ? 1 : 0);
        awaVar.E(false);
        if (this.B2 != null && !C1(true) && this.B2.e() < this.B2.c()) {
            this.B2.a();
        }
    }

    @Override
    public final boolean E() {
        if (this.W2.c(4) && this.a2.N.i0) {
            return false;
        }
        return this.d0;
    }

    public final void E2() {
        TL_stars.TL_starGiftUnique B1 = B1();
        TL_wallet.nftItem nftitem = this.a3;
        LinearLayout linearLayout = this.t2;
        if (nftitem != null && B1 != null) {
            this.c2.setVisibility(8);
            this.e2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (B1.host_id != null) {
                z = true;
            }
            this.u2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    @Override
    public final boolean F(MotionEvent motionEvent) {
        if (this.W2.c(4)) {
            boolean z = this.a2.N.i0;
        }
        return false;
    }

    public final boolean F1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c C = c.C(this.a);
            String x = C.x();
            if (TextUtils.isEmpty(x)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || fh3.n(peer) != aec.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, x) || C.A().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem F2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (y2(B1)) {
            c C = c.C(this.a);
            if (B1 != null && !TextUtils.isEmpty(B1.gift_address)) {
                ArrayList arrayList = C.A().b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
                    if (c.b(nftitem2.address, B1.gift_address)) {
                        return nftitem2;
                    }
                }
                TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
                nftitem3.address = B1.gift_address;
                nftitem3.owner_address = C.x();
                nftitem3.index = "";
                nftitem3.name = B1.title + " #" + B1.num;
                nftitem3.gift = B1;
                return nftitem3;
            }
            return null;
        }
        return null;
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ny0 ny0Var = new ny0(this, (byte) 10);
        this.O2 = ny0Var;
        return ny0Var;
    }

    public final boolean I1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (um8.A(tL_starGiftUnique) && nv7.n(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.a3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || fh3.n(peer) != aec.h(this.a).e()) {
                    if (!TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.C(this.a).x())) {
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
    public final int J0() {
        return hm.L(12.0f);
    }

    @Override
    public final CharSequence K0() {
        return this.Q2;
    }

    public final void K1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.E2 = tL_starGiftUnique;
        p2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void L1(ie ieVar, s67 s67Var) {
        ieVar.dismiss();
        this.H2 = true;
        m2(s67Var, null);
        super.show();
    }

    public final void M1(ie ieVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            ieVar.dismiss();
            this.J2 = true;
            o2(savedStarGift, null);
            super.show();
            return;
        }
        ieVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            v31 Q = d41.b0(S).Q(2131624012, 36, nd6.M0(2131748274, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1() {
        pk pkVar;
        TL_stars.TL_starGiftUnique B1 = B1();
        c61 c61Var = this.f2;
        if (!c61Var.R && B1 != null && !E1(this.a, B1) && !I1(B1)) {
            boolean n = nv7.n(B1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            long j = this.S1;
            if (n) {
                if (tL_starGiftUnique == null || !this.F2 || j == 0) {
                    j = aec.h(this.a).e();
                }
                long j2 = j;
                if (this.E2 != null && this.F2 && j2 != aec.h(this.a).e()) {
                    ay4 ay4Var = new ay4(getContext(), this.J0, B1, j2);
                    ay4Var.E1 = new jo1(this, ay4Var, B1, j2, (byte) 8);
                    ay4Var.show();
                    return;
                }
                e1(B1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.F2 || j == 0) {
                j = aec.h(this.a).e();
            }
            long j3 = j;
            if (B1.resale_ton_only) {
                pkVar = pk.b;
            } else {
                pkVar = pk.a;
            }
            pk pkVar2 = pkVar;
            if (this.E2 != null && this.F2 && j3 != aec.h(this.a).e()) {
                ay4 ay4Var2 = new ay4(getContext(), this.J0, B1, j3);
                ay4Var2.E1 = new op1(this, ay4Var2, B1, j3, pkVar2, (byte) 3);
                ay4Var2.show();
                return;
            }
            c61Var.setLoading(true);
            e0b.u(this.a, pkVar2).E(B1, j3, null, true, new kua(this, null, pkVar2, B1, j3, null, true));
        }
    }

    public final void O1() {
        uva uvaVar = this.U2;
        if (uvaVar != null && !uvaVar.J) {
            uvaVar.dismiss();
        }
        String w1 = w1();
        uva uvaVar2 = new uva(this, getContext(), w1, w1, this.J0);
        this.U2 = uvaVar2;
        uvaVar2.n2 = new et8(this, (byte) 15);
        uvaVar2.show();
    }

    public final void P1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.P1():void");
    }

    public final void Q1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        int i2;
        int L;
        int i3;
        int i4;
        int L2;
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
            d41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new lva(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                nv7.t(getContext(), this.a, this.J0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                yqb.x(null, 2131750615, d41.Y(), null);
            } else {
                d41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = nd6.M0(2131749814, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = brb.j5;
            asb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(hm.S2(nd6.M0(2131749818, null)));
            linearLayout.addView(textView, dve.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231628);
            if (nd6.a0) {
                i2 = hm.L(11.0f);
            } else {
                i2 = 0;
            }
            int L3 = hm.L(9.0f);
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(11.0f);
            }
            imageView.setPadding(i2, L3, L, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            asb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (nd6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(hm.S2(nd6.M0(2131749817, null)));
            if (nd6.a0) {
                linearLayout2.addView(textView2, dve.o(-1, -2));
                linearLayout2.addView(imageView, dve.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, dve.o(-2, -2));
                linearLayout2.addView(textView2, dve.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231628);
            if (nd6.a0) {
                i4 = hm.L(11.0f);
            } else {
                i4 = 0;
            }
            int L4 = hm.L(9.0f);
            if (nd6.a0) {
                L2 = 0;
            } else {
                L2 = hm.L(11.0f);
            }
            imageView2.setPadding(i4, L4, L2, 0);
            asb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            asb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (nd6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(hm.S2(nd6.M0(2131749816, null)));
            if (nd6.a0) {
                linearLayout3.addView(textView3, dve.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, dve.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, dve.o(-2, -2));
                linearLayout3.addView(textView3, dve.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(nd6.M0(2131749813, null), new vpa(this));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                asb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (nd6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                mk9.q(textView4, i7 | 48, null, 2131749815);
                linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(nd6.M0(2131747526, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(ieVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    public final void R1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (nv7.y(B1)) {
            if (i1()) {
                W1();
                return;
            } else {
                nv7.t(getContext(), this.a, this.J0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
                return;
            }
        }
        h2b.j1(getContext(), this.a, B1, new pva(this, B1, (byte) 2), this.J0);
    }

    public final void S1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.S1():void");
    }

    public final void T1() {
        if (aec.h(this.a).p() && (J1(this.a, B1()) || this.T2)) {
            B2(false);
            return;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        TLRPC.Peer peer = B1.owner_id;
        if (peer == null) {
            peer = B1.host_id;
        }
        long n = fh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(nd6.a0(null, null, 2131749747, ow6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749749, null));
        if (!aec.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            do2 do2Var = this.S2;
            if (do2Var == null) {
                do2Var = new do2(2131232249, 0);
                this.S2 = do2Var;
            }
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        c61 c61Var = this.f2;
        c61Var.i(spannableStringBuilder, true, true);
        c61Var.g(null, true);
        c61Var.setOnClickListener(new cua(this, (byte) 8));
        this.a2.setWearPreview(ye7.t1(this.a).c2(n));
        A2(2, true, null);
    }

    public final void U1(boolean z) {
        int i;
        s67 s67Var = this.C2;
        int i2 = 0;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            alertDialog$Builder.a.S = nd6.M0(2131749691, null);
            alertDialog$Builder.a.U = nd6.a0(null, null, 2131749692, nd6.x(i, true));
            b10.u(null, 2131747526, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !ye7.t1(this.a).m4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.J0, getContext());
            alertDialog$Builder2.a.S = nd6.M0(2131749706, null);
            alertDialog$Builder2.a.U = nd6.M0(2131749707, null);
            b10.u(null, 2131747526, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.a2.N.a(this.a, B1.gift_id, B1.getDocument(), B1.title);
            if (g1()) {
                rwa rwaVar = this.a2.N;
                TL_stars.TL_starGiftUnique B12 = B1();
                if (B12 == null) {
                    rwaVar.getClass();
                } else {
                    while (true) {
                        pwa[] pwaVarArr = rwaVar.n;
                        if (i2 >= pwaVarArr.length) {
                            break;
                        }
                        pwa pwaVar = pwaVarArr[i2];
                        TL_stars.StarGift starGift = pwaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            pwaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    rwaVar.d(true);
                }
            }
        }
        this.a2.N.setOnCraft(new jua(this, (byte) 1));
        if (this.R2 == null) {
            fg9 fg9Var = new fg9(this.a, B1.gift_id);
            this.R2 = fg9Var;
            fg9Var.a();
        }
        this.a2.N.setOnAddGift(new pva(this, B1, (byte) 1));
        this.a2.N.setOnClose(new nva(this, (byte) 1));
        A2(4, true, null);
    }

    @Override
    public final boolean V0() {
        return false;
    }

    public final void V1(long j) {
        if (j > 0 && nec.c(ye7.t1(this.a).Z1(j))) {
            j().Q(2131624012, 36, hm.S2(nd6.a0(null, null, 2131743365, fh3.s(j)))).k(false);
        } else {
            new rz4(getContext(), this.a, j, null, new hua(this, (byte) 0)).show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && B1.fixed_sale) {
            if (!i1()) {
                return;
            }
            uv7 uv7Var = new uv7(this.a, this.J0, new nua(this, r5, B1, (byte) 1), getContext());
            uv7[] uv7VarArr = {uv7Var};
            pk pkVar = pk.b;
            long j = B1.getResellAmount(pkVar).b;
            uv7Var.u1 = true;
            uv7Var.v1 = j;
            uv7Var.r1.setText(nd6.M0(2131750191, null));
            if (j > 0) {
                String b = ok.j(j, pkVar).b();
                EditTextBoldCursor editTextBoldCursor = uv7Var.n1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                uv7Var.w1 = true;
                editTextBoldCursor.setText(b);
                uv7Var.w1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            uv7Var.E0(uv7Var.s1);
            uv7VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = nd6.M0(2131750191, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131749580, null);
        alertDialog$Builder.j(nd6.M0(2131750361, null), new tua(this, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    public final void X1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (!i1()) {
            return;
        }
        uv7[] uv7VarArr = {new uv7(this.a, this.J0, new nua(this, uv7VarArr, B1, (byte) 0), getContext())};
        gs gsVar = ye7.t1(this.a).m4;
        uv7 uv7Var = uv7VarArr[0];
        if (B1 != null && B1.onchain_sale) {
            z = B1.fixed_sale;
        } else {
            z = gsVar.t.f;
        }
        uv7Var.x1 = z;
        if (!uv7Var.u1) {
            TextView textView = uv7Var.r1;
            if (z) {
                i = 2131749458;
            } else {
                i = 2131749445;
            }
            textView.setText(nd6.M0(i, null));
        }
        uv7Var.E0(uv7Var.s1);
        uv7VarArr[0].show();
    }

    public final void Y1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (i1()) {
            Context context = getContext();
            int i = this.a;
            wqb wqbVar = this.J0;
            c61 c61Var = this.f2;
            Objects.requireNonNull(c61Var);
            nk7 nk7Var = new nk7(c61Var, (byte) 7);
            d41 j = j();
            eua euaVar = new eua(this, (byte) 7);
            HashMap hashMap = nv7.a;
            if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = B1.slug;
                nv7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(B1.fixed_sale), wqbVar, nk7Var, j, new t65(B1, context, i, wqbVar, nv7.i(B1), euaVar));
            }
        }
    }

    public final void Z1(long j) {
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !nec.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == aec.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void a2(boolean z, l11 l11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        bi biVar = new bi(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = biVar;
        twoStepVerificationActivity.b0 = t1();
        twoStepVerificationActivity.x0(new cu9(this, runnable, l11Var, twoStepVerificationActivity));
    }

    public final void b1(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        exa exaVar;
        sxa sxaVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        as8 as8Var;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = nd6.M0(2131750316, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = nd6.M0(2131750309, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = nd6.M0(2131750317, null);
            z = false;
        } else {
            return;
        }
        if (!this.L2 && ((exaVar = this.K2) == null || !exaVar.o)) {
            boolean[] zArr = new boolean[1];
            y51[] y51VarArr = new y51[1];
            Integer[] numArr = new Integer[1];
            String A1 = A1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                sxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                as8Var = new as8(sxaVar, zArr, starGiftAttribute2, y51VarArr, (byte) 25);
            } else {
                sxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                as8Var = null;
            }
            y51VarArr[0] = (y51) ((emb) sxaVar.d2.f(M0, starGiftAttribute2.name, A1, as8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        jxa jxaVar = new jxa(getContext(), this.J0, new jua(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        hmb hmbVar = this.d2;
        tableRow.addView(new gmb(hmbVar, M0), layoutParams);
        tableRow.addView(new emb(hmbVar, jxaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        hmbVar.addView(tableRow);
        exa exaVar2 = this.K2;
        if (exaVar2 != null) {
            if (!z) {
                exaVar2.d = jxaVar;
            }
            if (z) {
                exaVar2.c = jxaVar;
            }
            if (z) {
                exaVar2.b = jxaVar;
            }
        }
    }

    public final void b2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.b2():void");
    }

    public final void c1(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        wqb wqbVar = this.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i3, wqbVar, mode);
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
        linearLayout.addView(imageView, dve.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = brb.r5;
        asb.X(textView, i6, this.J0);
        textView.setText(str);
        linearLayout.addView(textView, dve.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232256);
            asb.s(imageView2, i6, this.J0, mode);
            linearLayout.addView(imageView2, dve.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, rfc rfcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder S2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
            str = nec.l(Y1);
            user = Y1;
        } else {
            TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
            if (N0 == null) {
                str = "";
                user = N0;
            } else {
                str = N0.title;
                user = N0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new twa(getContext(), B1, user), dve.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        asb.X(textView, brb.j5, this.J0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            S2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = nd6.K("Gift2TransferPriceText", (int) j2, ',', t1(), fh3.s(j));
            } else {
                a0 = nd6.a0(null, null, 2131749827, t1(), str);
            }
            S2 = hm.S2(a0);
        }
        textView.setText(S2);
        linearLayout.addView(textView, dve.t(-1, -2, 48, 24, 4, 24, 4));
        hmb hmbVar = new hmb(getContext(), this.J0);
        a1(hmbVar, e0b.i(B1.attributes, TL_stars.starGiftAttributeModel.class));
        a1(hmbVar, e0b.i(B1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        a1(hmbVar, e0b.i(B1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            dj0.h();
            hmbVar.g(nd6.M0(2131749330, null), b10.i("~", dj0.f(B1.value_currency, dj0.h().g(B1.value_currency), B1.value_amount, true)), null, null);
        }
        linearLayout.addView(hmbVar, dve.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = h2b.T0(nd6.a0(null, null, 2131749834, Integer.valueOf((int) j2)));
        } else {
            M0 = nd6.M0(2131749835, null);
        }
        alertDialog$Builder.j(M0, new i72(rfcVar, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.Y0 = z;
        ieVar.show();
    }

    public final void d1(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            e0b.v(this.a, false).M(r1());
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
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    this.L2 = true;
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.SavedStarGift savedStarGift2 = this.A2;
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
                    o2(savedStarGift2, this.B2);
                    this.m3 = null;
                    this.L2 = false;
                    wza wzaVar = this.B2;
                    if (wzaVar != null) {
                        wzaVar.d();
                    } else {
                        e0b.v(this.a, false).M(this.S1);
                    }
                    hm.c3(runnable);
                    return;
                }
            }
            if (this.B2 == null) {
                e0b.v(this.a, false).M(r1());
            }
            this.L2 = true;
            this.A2 = null;
            this.z2 = false;
            s67 s67Var = new s67(this.a, message, false, false);
            s67Var.K5();
            m2(s67Var, this.B2);
            this.m3 = null;
            this.L2 = false;
            hm.c3(runnable);
            return;
        }
        e0b.v(this.a, false).M(r1());
        dismiss();
    }

    public final void d2(long j, rfc rfcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            s67 s67Var = this.C2;
            if (s67Var != null && (message = s67Var.k) != null) {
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
        c2(j, j2, null, true, rfcVar);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.H3;
        oxa oxaVar = this.a2;
        boolean z = true;
        if (i == i3) {
            if (this.B2 == ((vza) objArr[1])) {
                rwa rwaVar = oxaVar.N;
                if (rwaVar == null || !rwaVar.i0) {
                    D2();
                }
            }
        } else if (i == op7.d4) {
            oxaVar.setInWallet((this.d3 == null && this.a3 == null && y2(B1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.W2.c(4) && this.a2.N.i0) {
            return;
        }
        fg9 fg9Var = this.R2;
        if (fg9Var != null) {
            fg9Var.b();
            this.R2 = null;
        }
        exa exaVar = this.K2;
        if (exaVar != null) {
            exaVar.a();
        }
        super.dismiss();
    }

    public final void e1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ay4 ay4Var) {
        d41 j2;
        wza wzaVar = this.B2;
        if (ay4Var != null) {
            dy0 dy0Var = ay4Var.c;
            hm.t1(dy0Var.findFocus());
            j2 = new d41(dy0Var, this.J0);
        } else {
            j2 = j();
        }
        nv7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.J0, new qua(this, ay4Var, (byte) 0), j2, new rua(this, ay4Var, (byte) 0), new sua(wzaVar, tL_starGiftUnique, (byte) 0));
    }

    public final void e2() {
        TL_stars.InputSavedStarGift v1;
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
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 == null && (v1 = v1()) != null) {
            s67 s67Var = this.C2;
            long j4 = this.S1;
            if (s67Var != null) {
                TLRPC.MessageAction messageAction = s67Var.k.action;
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
                        if (fh3.n(tL_messageActionStarGift.from_id) != this.C2.Z0()) {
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
                TL_stars.SavedStarGift savedStarGift = this.A2;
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
                    TL_stars.SavedStarGift savedStarGift2 = this.A2;
                    str = savedStarGift2.prepaid_upgrade_hash;
                    z4 = savedStarGift2.upgrade_separate;
                } else {
                    return;
                }
            }
            TextView textView = this.s2;
            if (z) {
                if (z3) {
                    i = 2131750327;
                } else {
                    i = 2131750328;
                }
                textView.setText(nd6.M0(i, null));
            } else if (z2) {
                textView.setText(nd6.M0(2131750325, null));
            } else {
                textView.setText(nd6.M0(2131750326, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            vh2 vh2Var = this.r2;
            vh2Var.a(z5, false);
            if (this.m3 != null) {
                if (j3 > j || this.q3 != null) {
                    f2();
                    return;
                }
            } else {
                e0b.v(this.a, false).H(j2, new hua(this, (byte) 2));
            }
            if (j3 <= j && this.q3 == null) {
                this.p3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ye7.t1(this.a).k1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = vh2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = v1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = wx0.u(this.J0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new sva(this, (byte) 0));
            }
        }
    }

    public final boolean f1() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (v1() == null) {
            return false;
        }
        s67 s67Var = this.C2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (s67Var != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean O3 = s67Var.O3();
                if (s67.B0(this.C2.k) == aec.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) ye7.t1(this.a).m4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.C2.k.date);
                if (((z || (O3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !H1(this.a, fh3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                int g2 = ((int) ye7.t1(this.a).m4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.S1;
                if (H1(i2, j)) {
                    int i3 = this.A2.flags;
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

    public final void f2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.f2():void");
    }

    public final boolean g1() {
        int i;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null || B1.crafted || nv7.n(B1) || !H1(this.a, fh3.n(B1.owner_id))) {
            return false;
        }
        s67 s67Var = this.C2;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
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

    public final void g2() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (!x2() && F2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
            ?? obj = new Object();
            obj.a = nd6.M0(2131749828, null);
            obj.b = true;
            obj.e = new xt9(this, r1, (byte) 10);
            Context context = getContext();
            int i = this.a;
            uy4 uy4Var = new uy4(context, i, false, pk0.a(i).b(), null, obj, this.J0);
            uy4[] uy4VarArr = {uy4Var};
            uy4Var.show();
        }
    }

    public final boolean h1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.h1():boolean");
    }

    public final boolean i1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            if (this.a3 != null || I1(B1) || F1(B1) || (nv7.y(B1) && G1(this.a, fh3.n(B1.owner_id)))) {
                gs gsVar = ye7.t1(this.a).m4;
                if (gsVar.v0.f) {
                    if (gsVar.s.f || gsVar.t.f || I1(B1)) {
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

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = fh3.q(ye7.t1(this.a).c2(fh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return hm.N2(nd6.a0(null, null, 2131749969, b10.i("@", q)), -1, 0, new oua(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override
    public d41 j() {
        return new d41(this.k2, this.J0);
    }

    public final void j1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = nd6.M0(2131750193, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131750194, null);
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(nd6.M0(2131747500, null), new ova(this, B1, (byte) 1));
        }
        um8.y(null, 2131752538, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return i2(starGift.released_by);
        }
        return null;
    }

    public final void k1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, l11 l11Var, uy4 uy4Var) {
        boolean z;
        TL_wallet.nftItem F2 = F2();
        TL_stars.TL_starGiftUnique B1 = B1();
        if (F2 != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
            if (this.a3 != null) {
                z = true;
            } else {
                z = false;
            }
            String t1 = t1();
            l11Var.d();
            cva cvaVar = new cva(this, j2, l11Var, j, B1, F2, uy4Var, z, t1);
            if (stargiftdepositpayload != null) {
                cvaVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = ye7.t1(this.a).k1(j);
            depositstargift.slug = B1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new lc((byte) 0), new nv0(this, l11Var, uy4Var, cvaVar, (byte) 15));
        }
    }

    public final void l1(long j, rfc rfcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.S1;
            } else {
                s67 s67Var = this.C2;
                if (s67Var != null && (message = s67Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = fh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.stargift = v1;
                transferstargift.to_id = ye7.t1(this.a).k1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new mr6(this, rfcVar, j, j3, (byte) 2));
                return;
            }
            e0b v = e0b.v(this.a, false);
            if (!v.e) {
                v.o(new o39(this, v, j, rfcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = v1;
            tL_inputInvoiceStarGiftTransfer.to_id = ye7.t1(this.a).k1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = wx0.u(this.J0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new tb5(this, tL_inputInvoiceStarGiftTransfer, j, j3, rfcVar));
        }
    }

    public final void m1() {
        TL_stars.InputSavedStarGift v1;
        long j;
        c61 c61Var = this.f2;
        if (!c61Var.R && (v1 = v1()) != null) {
            s67 s67Var = this.C2;
            String str = null;
            long j2 = 0;
            if (s67Var != null) {
                TLRPC.MessageAction messageAction = s67Var.k.action;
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
                TL_stars.SavedStarGift savedStarGift = this.A2;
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
                c61Var.setLoading(true);
                int i2 = 0;
                vh2 vh2Var = this.r2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = vh2Var.a.q;
                    upgradestargift.stargift = v1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new dva(this, v1, (byte) 0));
                    return;
                }
                e0b v = e0b.v(this.a, false);
                if (!v.e) {
                    v.o(new naa(this, v, (byte) 15));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.q3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ye7.t1(this.a).k1(this.S1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = vh2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = v1;
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.q3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new fu0(this, str, v1, j2, (byte) 5));
            }
        }
    }

    public final void m2(defpackage.s67 r58, defpackage.wza r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.m2(s67, wza):void");
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, wza wzaVar) {
        boolean z;
        boolean z2;
        float f;
        exa exaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.D2 = str;
        this.E2 = tL_starGiftUnique;
        this.B2 = wzaVar;
        if (this.d3 == null && tL_starGiftUnique.resell_amount != null && !G1(this.a, fh3.n(tL_starGiftUnique.owner_id)) && !E1(this.a, tL_starGiftUnique) && !I1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.F2 = z;
        if (!this.L2 && (exaVar = this.K2) != null && exaVar.o && (tL_starGiftUnique2 = exaVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            exaVar.a();
            this.K2 = null;
            oxa oxaVar = this.a2;
            oxaVar.b.setAlpha(1.0f);
            oxaVar.c.setAlpha(0.0f);
        }
        this.Z1.b(this.a, this.A2);
        p2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.d3;
        n86 n86Var = this.c2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            n86Var.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str3, (byte) 0), null), true, hm.L(2.6666667f), hm.L(0.66f)));
            n86Var.setVisibility(0);
            asb.X(n86Var, brb.q5, this.J0);
        } else {
            f = 0.66f;
            n86Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        n86 n86Var2 = this.e2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            n86Var2.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str3, (byte) 1), null), true, hm.L(2.6666667f), hm.L(f)));
            n86Var2.setVisibility(0);
        } else {
            n86Var2.setVisibility(8);
        }
        E2();
        if (this.F2) {
            q2(tL_starGiftUnique);
            this.f2.setOnClickListener(new cua(this, (byte) 12));
        }
        if (this.Z2) {
            A2(0, false, null);
            this.m1.m0(1);
            this.Z2 = false;
        }
        D2();
    }

    public final void o2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.wza r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.o2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, wza):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.H3);
        op7.f(this.a).b(this, op7.d4);
    }

    @Override
    public final void onBackPressed() {
        oxa oxaVar;
        rwa rwaVar;
        if (this.W2.c(4) && (oxaVar = this.a2) != null && (rwaVar = oxaVar.N) != null) {
            if (rwaVar.i0) {
                return;
            }
            if (rwaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.v2 && this.W2.b > 0 && !this.f2.R && !this.l3) {
            s67 s67Var = this.C2;
            if (s67Var != null) {
                m2(s67Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.A2;
                if (savedStarGift != null) {
                    o2(savedStarGift, this.B2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
                    if (tL_starGiftUnique != null) {
                        n2(this.D2, tL_starGiftUnique, this.B2);
                    }
                }
            }
            A2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.H3);
        op7.f(this.a).n(this, op7.d4);
    }

    @Override
    public final void p0() {
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
    }

    public final void p2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r43, boolean r44, org.telegram.tgnet.TLObject r45, org.telegram.tgnet.TLRPC.TL_textWithEntities r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxa.p2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            L(brb.h5);
            oxa oxaVar = this.a2;
            if (oxaVar != null) {
                oxaVar.l();
            }
            do2 do2Var = this.Y2;
            if (do2Var != null) {
                Drawable drawable = do2Var.c;
                if (drawable instanceof pxa) {
                    ((pxa) drawable).d.setColor(brb.v0(brb.Fi, this.J0));
                    c61 c61Var = this.f2;
                    if (c61Var != null) {
                        c61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final int q1() {
        if (this.W2.d(1)) {
            return this.n2.getMeasuredHeight();
        }
        if (this.W2.d(2)) {
            return this.w2.getMeasuredHeight();
        }
        if (this.W2.d(3)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.W2.d(4)) {
            return 0;
        }
        return this.b2.getMeasuredHeight();
    }

    public final void q2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ok resellAmount = tL_starGiftUnique.getResellAmount(pk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        SpannableStringBuilder spannableStringBuilder = null;
        c61 c61Var = this.f2;
        if (z) {
            c61Var.i(h2b.t1(h2b.V0(nd6.a0(null, null, 2131745841, tL_starGiftUnique.getResellAmount(pk.b).d()), true), true), !this.Z2, true);
            if (!nv7.n(tL_starGiftUnique)) {
                spannableStringBuilder = h2b.T0(nd6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            c61Var.g(spannableStringBuilder, !this.Z2);
            return;
        }
        c61Var.i(h2b.T0(nd6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        c61Var.g(null, !this.Z2);
    }

    public final long r1() {
        TLRPC.Peer peer;
        s67 s67Var = this.C2;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return fh3.n(peer2);
                    }
                    if (s67Var.O3()) {
                        return s67.B0(this.C2.k);
                    }
                    return aec.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return fh3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return fh3.n(peer3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return fh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.S1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
        if (tL_starGiftUnique != null) {
            return fh3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = aec.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.a2.setWalletDisplayed(z);
        E2();
    }

    public final TL_stars.StarGift s1() {
        s67 s67Var = this.C2;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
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
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void s2(boolean z) {
        int i;
        Object obj;
        fz4 fz4Var;
        fz4 fz4Var2;
        fz4 fz4Var3;
        int x1 = x1();
        if (x1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + x1;
            int i3 = this.P2;
            if (i3 >= 0 && (!z ? i3 < x1 : i3 > x1)) {
                i2 = i3;
            }
            wza wzaVar = this.B2;
            if (wzaVar != null && i2 >= 0 && i2 < wzaVar.e()) {
                obj = this.B2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    fz4Var = this.Y1;
                } else {
                    fz4Var = this.X1;
                }
                if (fz4Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            fz4Var3 = this.Y1;
                        } else {
                            fz4Var3 = this.X1;
                        }
                        if (n1(fz4Var3.A2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            fz4Var2 = this.Y1;
                        } else {
                            fz4Var2 = this.X1;
                        }
                        if (o1(fz4Var2.E2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                fz4 fz4Var4 = new fz4(this, getContext(), this.a, this.S1, this.J0, this.T1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    fz4Var4.o2((TL_stars.SavedStarGift) obj, this.B2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    fz4Var4.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.B2);
                }
                hm.B2(fz4Var4.b);
                if (z) {
                    this.Y1 = fz4Var4;
                } else {
                    this.X1 = fz4Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        s67 s67Var;
        TLRPC.Message message;
        String str;
        if (ye7.t1(this.a).y2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.D2) != null && this.E2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new dq8(this, nftitem, str, (byte) 16));
        }
        if (this.D2 != null && this.E2 == null) {
            ie ieVar = new ie(3, null, getContext());
            ieVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.D2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new un7(this, ieVar, (byte) 28));
        } else if (this.A2 == null && (s67Var = this.C2) != null && (message = s67Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ie ieVar2 = new ie(3, null, getContext());
                        ieVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new dq8((Object) this, (Object) tL_messageActionStarGift, ieVar2, (byte) 14));
                        return;
                    } else if (v1() != null) {
                        ie ieVar3 = new ie(3, null, getContext());
                        ieVar3.q(500L);
                        e0b.v(this.a, false).J(v1(), new xt9(this, ieVar3, (byte) 8));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final String t1() {
        TL_stars.StarGift s1 = s1();
        if (s1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) s1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ow6.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void t2() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        TLRPC.Peer peer = B1.owner_id;
        if (peer == null) {
            peer = B1.host_id;
        }
        long n = fh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(nd6.a0(null, null, 2131749747, ow6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749749, null));
        if (n == aec.h(this.a).e() && !aec.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            do2 do2Var = this.S2;
            if (do2Var == null) {
                do2Var = new do2(2131232249, 0);
                this.S2 = do2Var;
            }
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        c61 c61Var = this.f2;
        c61Var.i(spannableStringBuilder, true, true);
        c61Var.g(null, true);
        c61Var.setOnClickListener(new cua(this, (byte) 9));
        this.a2.setWearPreview(ye7.t1(this.a).c2(n));
        A2(2, false, null);
        this.v2 = true;
    }

    public final void u2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique B1 = B1();
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 != null && B1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = v1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = wx0.u(this.J0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new av0(this, charSequence, B1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
        }
    }

    public final TL_stars.InputSavedStarGift v1() {
        TLRPC.Message message;
        long B0;
        TLRPC.Message message2;
        long B02;
        TLRPC.Message message3;
        long j = this.S1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ye7.t1(this.a).k1(j);
            s67 s67Var = this.C2;
            if (s67Var != null && (message3 = s67Var.k) != null) {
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
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                if ((savedStarGift.flags & 2048) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            } else if (this.E2 != null && !TextUtils.isEmpty(this.D2)) {
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.D2;
                return tL_inputSavedStarGiftSlug;
            } else {
                return tL_inputSavedStarGiftChat;
            }
        }
        s67 s67Var2 = this.C2;
        if (s67Var2 != null && (message2 = s67Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ye7 t1 = ye7.t1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = fh3.n(peer);
                } else {
                    B02 = s67.B0(this.C2.k);
                }
                tL_inputSavedStarGiftChat2.peer = t1.k1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (s67Var2 != null && (message = s67Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ye7 t12 = ye7.t1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = fh3.n(peer2);
                } else {
                    B0 = s67.B0(this.C2.k);
                }
                tL_inputSavedStarGiftChat3.peer = t12.k1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        s67 s67Var3 = this.C2;
        if (s67Var3 != null) {
            TLRPC.Message message4 = s67Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = s67Var3.e1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.A2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        } else if (this.E2 != null && !TextUtils.isEmpty(this.D2)) {
            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
            tL_inputSavedStarGiftSlug2.slug = this.D2;
            return tL_inputSavedStarGiftSlug2;
        } else {
            return tL_inputSavedStarGiftUser;
        }
    }

    public final void v2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        z51 z51Var;
        float primaryHorizontal;
        int i;
        ei5 ei5Var = this.w3;
        if ((ei5Var == null || !ei5Var.W || this.x3 != view) && view != null) {
            if (z) {
                if (view instanceof yoa) {
                    yoa yoaVar = (yoa) view;
                    primaryHorizontal = (yoaVar.getRightDrawableWidth() / 2.0f) + yoaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof yoa) {
                    layout = ((yoa) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        z51[] z51VarArr = (z51[]) spanned.getSpans(0, spanned.length(), z51.class);
                        if (z51VarArr != null && z51VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(z51VarArr[z51VarArr.length - 1])) + view.getPaddingLeft() + (z51Var.a() / 2.0f);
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
            ewa ewaVar = this.T1;
            ewaVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            ei5 ei5Var2 = this.w3;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
                this.w3 = null;
            }
            ei5 ei5Var3 = new ei5(getContext(), 3);
            ei5Var3.q(!z);
            ei5Var3.u(charSequence);
            ei5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (hm.L(16.0f) + this.u0));
            float L = (iArr2[1] - hm.L(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            ei5Var3.setTranslationY(L + hm.L(i + 4.33f));
            ei5Var3.d = 3000L;
            ei5Var3.setPadding(hm.L(16.0f) + this.u0, 0, hm.L(16.0f) + this.u0, 0);
            ei5Var3.r0 = new uh(ei5Var3, (byte) 8);
            ei5Var3.w();
            ewaVar.addView(ei5Var3, dve.c(100.0f, -1));
            this.w3 = ei5Var3;
            this.x3 = view;
        }
    }

    public final String w1() {
        TL_stars.StarGift s1 = s1();
        if ((s1 instanceof TL_stars.TL_starGiftUnique) && s1.slug != null) {
            return ye7.t1(this.a).N2 + "/nft/" + s1.slug;
        }
        return null;
    }

    public final void w2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int L = hm.L(64.0f);
        int i4 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i4, this.J0));
        wrb M = asb.M(i4);
        wqb wqbVar = this.J0;
        frameLayout.setBackground(K);
        asb.j(frameLayout, K, M, null, wqbVar);
        j.addView(frameLayout, dve.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624287, 42, 42, null);
        frameLayout.addView((View) imageView, dve.r(64, 64, 17));
        imageView.d();
        TextView b = k3f.b(context, 20.0f, brb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749919;
        } else {
            i2 = 2131749825;
        }
        b.setText(nd6.M0(i2, null));
        j.addView(b, dve.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = k3f.b(context, 14.0f, brb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749920;
        } else {
            i3 = 2131749826;
        }
        b2.setText(nd6.a0(null, null, i3, nd6.c0(Math.max(10, i))));
        j.addView(b2, dve.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        alertDialog$Builder.o();
    }

    public final int x1() {
        int indexOf;
        wza wzaVar = this.B2;
        if (wzaVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                indexOf = wzaVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
                if (tL_starGiftUnique != null) {
                    indexOf = wzaVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift s1 = s1();
            for (int i = 0; i < this.B2.e(); i++) {
                Object obj = this.B2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.A2;
                    if (savedStarGift2 != null) {
                        if (n1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                            return i;
                        }
                    }
                    if (s1 != null) {
                        TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                        if (s1 != starGift) {
                            if ((s1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && s1.id == starGift.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && o1(this.E2, (TL_stars.TL_starGiftUnique) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final boolean x2() {
        if (!nv7.n(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = nd6.M0(2131749832, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131749444, null);
        if (i1()) {
            alertDialog$Builder.j(nd6.M0(2131750361, null), new tua(this, (byte) 2));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        } else {
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final void y0(int i) {
        super.y0(i);
        hm.o3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift y1(boolean z) {
        int i;
        Object obj;
        int x1 = x1();
        if (x1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + x1;
            int i3 = this.P2;
            if (i3 >= 0 && (!z ? i3 < x1 : i3 > x1)) {
                i2 = i3;
            }
            wza wzaVar = this.B2;
            if (wzaVar != null && i2 >= 0 && i2 < wzaVar.e()) {
                obj = this.B2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean y2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (um8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !nv7.n(tL_starGiftUnique)) {
            c C = c.C(this.a);
            if (c.b(tL_starGiftUnique.owner_address, C.x()) || C.A().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final TL_stars.TL_starGiftUnique z1(boolean z) {
        int i;
        Object obj;
        int x1 = x1();
        if (x1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + x1;
            int i3 = this.P2;
            if (i3 >= 0 && (!z ? i3 < x1 : i3 > x1)) {
                i2 = i3;
            }
            wza wzaVar = this.B2;
            if (wzaVar != null && i2 >= 0 && i2 < wzaVar.e()) {
                obj = this.B2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void z2(boolean z, ie ieVar, l11 l11Var, Runnable runnable) {
        l11Var.d();
        aec h = aec.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            a2(z, l11Var, runnable);
        } else {
            D1(tmppassword2.tmp_password, null, z, new k65(this, z, l11Var, runnable, ieVar));
        }
    }
}
