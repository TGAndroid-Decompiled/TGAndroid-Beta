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
public class ndb extends j11 implements r28 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final vbb A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public TL_stars.SavedStarGift C2;
    public ss5 C3;
    public rfb D2;
    public View D3;
    public qh7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public zcb M2;
    public boolean N2;
    public ybb O2;
    public boolean P2;
    public us9 Q2;
    public final long R1;
    public final int[] R2;
    public final zbb S1;
    public i01 S2;
    public final ubb T1;
    public int T2;
    public final ns4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public o85 W1;
    public final HashSet W2;
    public o85 X1;
    public xt9 X2;
    public final xbb Y1;
    public nr2 Y2;
    public final jdb Z1;
    public boolean Z2;
    public final vbb a2;
    public nbb a3;
    public final tj6 b2;
    public Float b3;
    public final l2c c2;
    public pcb c3;
    public final tj6 d2;
    public ValueAnimator d3;
    public final d81 e2;
    public nr2 e3;
    public final d81 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public e85 h2;
    public gcd h3;
    public final FrameLayout i2;
    public hcd i3;
    public final tj6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public ldb n2;
    public View n3;
    public boolean o2;
    public fa9 o3;
    public final vbb p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final dl2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final dl2 w2;
    public TLRPC.PaymentForm w3;
    public boolean x2;
    public final nr2[] x3;
    public final vbb y2;
    public final u9b y3;
    public final TextView z2;
    public int z3;

    public ndb(Context context, int i, long j, z6c z6cVar, View view) {
        super(context, (e) null, false, false, z6cVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new pcb(0, 0);
        this.f3 = true;
        this.x3 = new nr2[1];
        this.y3 = new u9b(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, cn.M(82.0f) / (cn.q.y + cn.m));
        this.w = true;
        this.b = new ff6((byte) 26, context, this);
        zbb zbbVar = new zbb(this, context);
        this.S1 = zbbVar;
        ubb ubbVar = new ubb(this, context);
        this.T1 = ubbVar;
        ubbVar.setAdapter(new zp0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = d7c.b5;
        f8c.h(i2, z6cVar, view2);
        FrameLayout.LayoutParams e = eff.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(ubbVar, eff.e(-1, -1, 119));
        H(i2);
        cn.F2(this.m1);
        zbbVar.addView(this.m1, eff.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        vbb vbbVar = new vbb(this, context, (byte) 0);
        this.a2 = vbbVar;
        vbbVar.setOrientation(1);
        vbbVar.setPadding(cn.M(14.0f) + this.v0, cn.M(16.0f), cn.M(14.0f) + this.v0, cn.M(68.0f));
        zbbVar.addView(vbbVar, eff.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        yw2.t(textView, 1, 40.0f);
        int i4 = d7c.xi;
        f8c.X(textView, i4, z6cVar);
        linearLayout.addView(textView, eff.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.t6, z6cVar);
        linearLayout.addView(textView2, eff.t(-1, 20, 1, 0, 3, 0, 0));
        vbbVar.addView(linearLayout, eff.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        tj6 tj6Var = new tj6(context, z6cVar);
        this.b2 = tj6Var;
        int i5 = d7c.k5;
        f8c.X(tj6Var, i5, z6cVar);
        tj6Var.setTextSize(1, 12.0f);
        tj6Var.setGravity(17);
        tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setDisablePaddingsOffsetY(true);
        vbbVar.addView(tj6Var, eff.t(-2, -2, 1, 4, -2, 4, 16));
        tj6Var.setVisibility(8);
        l2c l2cVar = new l2c(context, z6cVar);
        this.c2 = l2cVar;
        vbbVar.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        tj6 tj6Var2 = new tj6(context, z6cVar);
        this.d2 = tj6Var2;
        f8c.X(tj6Var2, i5, z6cVar);
        tj6Var2.setTextSize(1, 12.0f);
        tj6Var2.setGravity(17);
        tj6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        f8c.G(tj6Var2, i4, z6cVar);
        tj6Var2.setDisablePaddingsOffsetY(true);
        tj6Var2.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        vbbVar.addView(tj6Var2, eff.t(-2, -2, 1, 4, 2, 4, 8));
        tj6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = d7c.c6;
        k3a W = d7c.W(d7c.u0(i6, z6cVar), 21, 21);
        b8c M = f8c.M(i6);
        linearLayout2.setBackground(W);
        f8c.j(linearLayout2, W, null, M, z6cVar);
        dl2 dl2Var = new dl2(24, z6cVar, context);
        this.w2 = dl2Var;
        int i7 = d7c.b7;
        int i8 = d7c.d7;
        int i9 = d7c.e7;
        dl2Var.b(i7, i8, i9);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = d7c.d5;
        f8c.X(textView3, i10, z6cVar);
        yw2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, eff.t(-2, -2, 16, 9, 0, 0, 0));
        vbbVar.addView(linearLayout2, eff.t(-2, -2, 1, 0, -4, 0, 4));
        slf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new r9b(this, (byte) 26));
        linearLayout2.setVisibility(8);
        vbb vbbVar2 = new vbb(this, context, (byte) 1);
        this.p2 = vbbVar2;
        vbbVar2.setOrientation(1);
        vbbVar2.setPadding(cn.M(4.0f) + this.v0, cn.M(24.0f), cn.M(4.0f) + this.v0, cn.M(66.0f));
        zbbVar.addView(vbbVar2, eff.e(-1, -1, 55));
        this.q2 = r7;
        ec ecVar = new ec(z6cVar, context, false);
        ecVar.a(2131231834, uo6.M0(2131749731, null), uo6.M0(2131749234, null));
        vbbVar2.addView(r7[0], eff.o(-1, -2));
        ec ecVar2 = new ec(z6cVar, context, false);
        ecVar2.a(2131231830, uo6.M0(2131749725, null), uo6.M0(2131749232, null));
        vbbVar2.addView(r7[1], eff.o(-1, -2));
        ec ecVar3 = new ec(z6cVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231937, uo6.M0(2131749229, null), uo6.M0(2131749230, null));
        vbbVar2.addView(ecVarArr[2], eff.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = d7c.X6;
        f8c.h(i11, z6cVar, view3);
        vbbVar2.addView(view3, eff.n(1.0f / cn.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout3.setOrientation(0);
        k3a W2 = d7c.W(d7c.u0(i6, z6cVar), 6, 6);
        b8c M2 = f8c.M(i6);
        linearLayout3.setBackground(W2);
        f8c.j(linearLayout3, W2, null, M2, z6cVar);
        dl2 dl2Var2 = new dl2(24, z6cVar, context);
        this.t2 = dl2Var2;
        dl2Var2.b(i7, i8, i9);
        dl2Var2.setDrawUnchecked(true);
        dl2Var2.a(false, false);
        dl2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(dl2Var2, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        f8c.X(textView4, i10, z6cVar);
        yw2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, eff.t(-2, -2, 16, 9, 0, 0, 0));
        vbbVar2.addView(linearLayout3, eff.t(-2, -2, 1, 0, 0, 0, 4));
        slf.b(linearLayout3, 0.025f, 1.5f);
        vbb vbbVar3 = new vbb(this, context, (byte) 2);
        this.y2 = vbbVar3;
        vbbVar3.setOrientation(1);
        vbbVar3.setPadding(cn.M(4.0f) + this.v0, cn.M(20.0f), cn.M(4.0f) + this.v0, cn.M(66.0f));
        zbbVar.addView(vbbVar3, eff.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        f8c.X(textView5, i10, z6cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(cn.o());
        vbbVar3.addView(textView5, eff.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        f8c.X(textView6, i10, z6cVar);
        textView6.setTextSize(1, 14.0f);
        hd9.p(textView6, 17, null, 2131749700);
        vbbVar3.addView(textView6, eff.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(z6cVar, context, false);
        ecVar4.a(2131231834, uo6.M0(2131749706, null), uo6.M0(2131749707, null));
        vbbVar3.addView(r6[0], eff.o(-1, -2));
        ec ecVar5 = new ec(z6cVar, context, false);
        ecVar5.a(2131231812, uo6.M0(2131749704, null), uo6.M0(2131749705, null));
        vbbVar3.addView(r6[1], eff.o(-1, -2));
        ec ecVar6 = new ec(z6cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231924, uo6.M0(2131749702, null), uo6.M0(2131749703, null));
        vbbVar3.addView(ecVarArr2[2], eff.o(-1, -2));
        vbb vbbVar4 = new vbb(this, context, (byte) 3);
        this.A2 = vbbVar4;
        vbbVar4.setOrientation(1);
        vbbVar4.setPadding(cn.M(4.0f) + this.v0, cn.M(10.0f), cn.M(4.0f) + this.v0, cn.M(92.0f));
        zbbVar.addView(vbbVar4, eff.e(-1, -1, 55));
        ec ecVar7 = new ec(z6cVar, context, false);
        ecVar7.a(2131231834, uo6.M0(2131749651, null), uo6.M0(2131749652, null));
        vbbVar4.addView(r7[0], eff.o(-1, -2));
        ec ecVar8 = new ec(z6cVar, context, false);
        ecVar8.a(2131231886, uo6.M0(2131749649, null), uo6.M0(2131749650, null));
        vbbVar4.addView(r7[1], eff.o(-1, -2));
        ec ecVar9 = new ec(z6cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231808, uo6.M0(2131749647, null), uo6.M0(2131749648, null));
        vbbVar4.addView(ecVarArr3[2], eff.o(-1, -2));
        vbbVar.setAlpha(1.0f);
        vbbVar2.setAlpha(0.0f);
        vbbVar3.setAlpha(0.0f);
        vbbVar4.setAlpha(0.0f);
        jdb jdbVar = new jdb(context, z6cVar, new u9b(this, (byte) 16), new r9b(this, (byte) 27), new r9b(this, (byte) 28), new r9b(this, (byte) 29), new gbb(this, (byte) 0), new gbb(this, (byte) 1), new gbb(this, (byte) 2), new gbb(this, (byte) 3));
        this.Z1 = jdbVar;
        jdbVar.Q.c.setOnClickListener(new r9b(this, (byte) 23));
        int i12 = this.v0;
        jdbVar.setPadding(i12, 0, i12, 0);
        zbbVar.addView(jdbVar, eff.e(-1, -2, 55));
        au auVar = this.l1;
        this.I1 = true;
        auVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        f8c.h(i2, z6cVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        f8c.h(i11, z6cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, eff.a(-1.0f, 1.0f / cn.p, 55));
        d81 g = bxb.g(24, z6cVar, context, true);
        this.e2 = g;
        g.i(uo6.M0(2131747396, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = cn.M(14.0f) + this.v0;
        d.rightMargin = cn.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        zbbVar.addView(frameLayout, eff.e(-1, 72, 87));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.setRoundRadius(24);
        d81Var.e();
        this.f2 = d81Var;
        d81Var.i(uo6.M0(2131749601, null), false, true);
        d81Var.setVisibility(8);
        d81Var.setOnClickListener(new r9b(this, (byte) 24));
        FrameLayout.LayoutParams d2 = eff.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(d81Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        f8c.h(i2, z6cVar, frameLayout2);
        tj6 tj6Var3 = new tj6(context, null);
        this.j2 = tj6Var3;
        tj6Var3.setTextSize(1, 12.0f);
        f8c.X(tj6Var3, i4, z6cVar);
        f8c.G(tj6Var3, i4, z6cVar);
        tj6Var3.setGravity(17);
        frameLayout2.addView(tj6Var3, eff.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        zbbVar.addView(frameLayout2, eff.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new wbb(this, (byte) 0));
        linearLayout3.setOnClickListener(new r9b(this, (byte) 25));
        ns4 ns4Var = new ns4(context);
        this.U1 = ns4Var;
        zbbVar.addView(ns4Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        zbbVar.addView(frameLayout3, eff.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        cn.F2(this.n1);
        zbbVar.addView(this.n1, eff.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        xbb xbbVar = new xbb(context);
        this.Y1 = xbbVar;
        zbbVar.addView(xbbVar, eff.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        cn.o2(new yw9(xbbVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (b98.p(starGift)) {
            ht htVar = cq7.w1(i).r4;
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !htVar.s.f;
        }
        return false;
    }

    public static boolean F1(int i, long j) {
        if (j >= 0) {
            if (yuc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return fh2.w(5, cq7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (yuc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !O0.creator) {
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
        long n = im3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(l2c l2cVar, String str, String str2, float f, float f2, z6c z6cVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return l2cVar.g(str, str2, null, null);
        }
        float M = cn.M(f);
        TextView qbbVar = new qbb(l2cVar.getContext(), M);
        qbbVar.setTypeface(cn.r1("fonts/rmono.ttf"));
        int i = 0;
        qbbVar.setTextSize(0, M);
        qbbVar.setLineSpacing(cn.O(f2), 1.0f);
        f8c.X(qbbVar, d7c.A6, z6cVar);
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
                spannableStringBuilder.setSpan(new dx4(d7c.s6, z6cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        qbbVar.setText(spannableStringBuilder);
        return l2cVar.d(qbbVar, str);
    }

    public static void W0(l2c l2cVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = uo6.M0(2131750267, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = uo6.M0(2131750260, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = uo6.M0(2131750268, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        l2cVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
        spannableString.setSpan(new nr2(2131231186, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new nr2(2131231170, 0), 0, spannableString2.length(), 33);
        cn.M2(spannableStringBuilder, spannableString, "👌");
        cn.M2(spannableStringBuilder, spannableString2, "👍");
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
        uo6 D0 = uo6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return uo6.a0(null, null, 2131742129, r0.format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return jz6.l(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return uo6.M0(2131750070, null);
        }
    }

    public static String y1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return uo6.M0(2131749308, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return uo6.M0(2131749309, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return uo6.M0(2131749311, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return uo6.M0(2131749310, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return fc.R0(i);
        } else {
            return "";
        }
    }

    @Override
    public final boolean A() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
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
        if (!b98.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = uo6.M0(2131749784, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(uo6.M0(2131750312, null), new mab(this, (byte) 2));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean B() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final boolean B1(boolean z) {
        if (w1(z) == null && x1(z) == null) {
            return false;
        }
        return true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (k09.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !b98.p(tL_starGiftUnique)) {
            c F = c.F(this.a);
            if (c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        i01 i01Var = new i01(this, (byte) 10);
        this.S2 = i01Var;
        return i01Var;
    }

    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, tg5 tg5Var) {
        TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 == null) {
            if (tg5Var != null) {
                tg5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TLMethod_payments_withdrawStarGift tLMethod_payments_withdrawStarGift = new TLMethod_payments_withdrawStarGift();
            tLMethod_payments_withdrawStarGift.keep_on_profile = this.B3;
            tLMethod_payments_withdrawStarGift.stargift = t1;
            tLMethod_payments_withdrawStarGift.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_withdrawStarGift;
        } else {
            TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl2 = new TLMethod_payments_getStarGiftWithdrawalUrl();
            tLMethod_payments_getStarGiftWithdrawalUrl2.stargift = t1;
            tLMethod_payments_getStarGiftWithdrawalUrl2.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_getStarGiftWithdrawalUrl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftWithdrawalUrl, new xl1(this, tg5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ef efVar, j31 j31Var, Runnable runnable) {
        j31Var.d();
        yuc h = yuc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            Z1(z, j31Var, runnable);
        } else {
            C1(tmppassword2.tmp_password, null, z, new tg5(this, z, j31Var, runnable, efVar));
        }
    }

    public final void D2(int r13, boolean r14, defpackage.mj8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.D2(int, boolean, mj8):void");
    }

    @Override
    public final int E0() {
        return cn.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || im3.n(peer) != yuc.h(this.a).e()) {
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
        ndb ndbVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        cq7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        d81 d81Var = this.e2;
        if (I12) {
            cq7.w1(this.a).A5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            ndbVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!yuc.h(this.a).p()) {
                    u51 P = j().P(2131624228, cn.R2(uo6.M0(2131750303, null), -1, 2, new u9b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                cq7 w1 = cq7.w1(this.a);
                d81Var.setLoading(true);
                cq7.w1(this.a).I0().a(p1, new moc(this, w1, p1, (byte) 8));
                return;
            }
            ndbVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            cq7.w1(ndbVar.a).A5(ndbVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        cf9 cf9Var = ndbVar.Z1.M[1];
        if (!I1) {
            i = 2131231108;
            i2 = 2131750302;
        } else {
            i = 2131231109;
            i2 = 2131750305;
        }
        cf9Var.a(i, uo6.M0(i2, null), true);
        if (ndbVar.x2) {
            ndbVar.dismiss();
            return;
        }
        mj8 mj8Var = new mj8((byte) 14, ndbVar, z2);
        if (ndbVar.c3.c(0)) {
            mj8Var.run();
        } else {
            ndbVar.D2(0, true, mj8Var);
        }
        d81Var.i(uo6.M0(2131747396, null), !ndbVar.f3, true);
        d81Var.g(null, !ndbVar.f3);
        d81Var.setOnClickListener(new r9b(ndbVar, (byte) 15));
    }

    @Override
    public final CharSequence F0() {
        return this.U2;
    }

    public final void F2() {
        FrameLayout frameLayout = this.k2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.m2;
        FrameLayout frameLayout3 = this.i2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.c3.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void G2() {
        boolean B1 = B1(false);
        ubb ubbVar = this.T1;
        ubbVar.setPosition(B1 ? 1 : 0);
        ubbVar.D(false);
        if (this.D2 != null && !B1(true) && this.D2.e() < this.D2.c()) {
            this.D2.a();
        }
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (k09.B(tL_starGiftUnique) && b98.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.g3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || im3.n(peer) != yuc.h(this.a).e()) {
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
        TL_wallet.nftItem nftitem = this.g3;
        LinearLayout linearLayout = this.v2;
        if (nftitem != null && A1 != null) {
            this.b2.setVisibility(8);
            this.d2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (A1.host_id != null) {
                z = true;
            }
            this.w2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final TL_wallet.nftItem I2() {
        TL_wallet.nftItem nftitem = this.g3;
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
        this.G2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(ef efVar, qh7 qh7Var) {
        efVar.dismiss();
        this.J2 = true;
        l2(qh7Var, null);
        super.show();
    }

    public final void L1(ef efVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            efVar.dismiss();
            this.L2 = true;
            n2(savedStarGift, null);
            super.show();
            return;
        }
        efVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            u51 Q = b61.b0(T).Q(2131624012, 36, uo6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        kl klVar;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!this.e2.U && A1 != null && !D1(this.a, A1) && !H1(A1)) {
            if (b98.p(A1) && !cq7.w1(this.a).r4.B0.f) {
                e T = LaunchActivity.T();
                dismiss();
                if (T != null) {
                    T.presentFragment(new x0c());
                }
            } else if (b98.p(A1)) {
                if (this.G2 != null && this.H2 && j != yuc.h(this.a).e()) {
                    j75 j75Var = new j75(getContext(), this.K0, A1, j);
                    j75Var.E1 = new tq1(this, j75Var, A1, j, (byte) 9);
                    j75Var.show();
                    return;
                }
                a1(A1, j, null, true, null);
            } else {
                if (A1.resale_ton_only) {
                    klVar = kl.b;
                } else {
                    klVar = kl.a;
                }
                kl klVar2 = klVar;
                if (this.G2 != null && this.H2 && j != yuc.h(this.a).e()) {
                    j75 j75Var2 = new j75(getContext(), this.K0, A1, j);
                    j75Var2.E1 = new pr1(this, j75Var2, A1, j, klVar2, (byte) 3);
                    j75Var2.show();
                    return;
                }
                this.e2.setLoading(true);
                zfb.u(this.a, klVar2).E(A1, j, null, true, new dab(this, null, klVar2, A1, j, null, true));
            }
        }
    }

    public final void N1() {
        nbb nbbVar = this.a3;
        if (nbbVar != null && !nbbVar.L) {
            nbbVar.dismiss();
        }
        String u1 = u1();
        nbb nbbVar2 = new nbb(this, getContext(), u1, u1, this.K0);
        this.a3 = nbbVar2;
        nbbVar2.m2 = new dv8(this, (byte) 21);
        nbbVar2.show();
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.O1():void");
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
                twoStepVerificationActivity.B0();
            }
            b61.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getPassword(), new s9b(this, twoStepVerificationActivity, z, (byte) 0), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                b98.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                bxb.v(null, 2131750605, b61.Y(), null);
            } else {
                b61.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = uo6.M0(2131749766, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = d7c.d5;
            f8c.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(cn.W2(uo6.M0(2131749770, null)));
            linearLayout.addView(textView, eff.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231633);
            if (uo6.a0) {
                i2 = cn.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = cn.M(9.0f);
            if (uo6.a0) {
                M = 0;
            } else {
                M = cn.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            f8c.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (uo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(cn.W2(uo6.M0(2131749769, null)));
            if (uo6.a0) {
                linearLayout2.addView(textView2, eff.o(-1, -2));
                linearLayout2.addView(imageView, eff.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, eff.o(-2, -2));
                linearLayout2.addView(textView2, eff.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231633);
            if (uo6.a0) {
                i4 = cn.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = cn.M(9.0f);
            if (uo6.a0) {
                M2 = 0;
            } else {
                M2 = cn.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            f8c.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            f8c.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (uo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(cn.W2(uo6.M0(2131749768, null)));
            if (uo6.a0) {
                linearLayout3.addView(textView3, eff.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, eff.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, eff.o(-2, -2));
                linearLayout3.addView(textView3, eff.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(uo6.M0(2131749765, null), new wfa(this, (byte) 18));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                f8c.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (uo6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                hd9.p(textView4, i7 | 48, null, 2131749767);
                linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(uo6.M0(2131747396, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(efVar);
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
        if (b98.B(A1)) {
            if (f1()) {
                V1();
                return;
            } else {
                b98.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                return;
            }
        }
        eib.r1(getContext(), this.a, A1, new kbb(this, A1, (byte) 2), this.K0);
    }

    public final void R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.R1():void");
    }

    public final void S1() {
        if (yuc.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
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
        long n = im3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(uo6.a0(null, null, 2131749699, jz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131749701, null));
        if (!yuc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            nr2 nr2Var = this.Y2;
            if (nr2Var == null) {
                nr2Var = new nr2(2131232258, 0);
                this.Y2 = nr2Var;
            }
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d81 d81Var = this.e2;
        d81Var.i(spannableStringBuilder, true, true);
        d81Var.g(null, true);
        d81Var.setOnClickListener(new r9b(this, (byte) 12));
        this.Z1.setWearPreview(cq7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        qh7 qh7Var = this.E2;
        int i2 = 0;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = uo6.M0(2131749643, null);
            alertDialog$Builder.a.X = uo6.a0(null, null, 2131749644, uo6.x(i, true));
            y50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !cq7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = uo6.M0(2131749658, null);
            alertDialog$Builder2.a.X = uo6.M0(2131749659, null);
            y50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                mcb mcbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    mcbVar.getClass();
                } else {
                    while (true) {
                        kcb[] kcbVarArr = mcbVar.n;
                        if (i2 >= kcbVarArr.length) {
                            break;
                        }
                        kcb kcbVar = kcbVarArr[i2];
                        TL_stars.StarGift starGift = kcbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            kcbVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    mcbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new aab(this, (byte) 1));
        if (this.X2 == null) {
            xt9 xt9Var = new xt9(this.a, A1.gift_id);
            this.X2 = xt9Var;
            xt9Var.a();
        }
        this.Z1.Q.setOnAddGift(new kbb(this, A1, (byte) 1));
        this.Z1.Q.setOnClose(new hbb(this, (byte) 1));
        this.Z1.Q.setOnPendingTap(new hbb(this, (byte) 2));
        D2(4, true, null);
    }

    public final b61 U0() {
        yz0 yz0Var = this.c;
        u51.a(yz0Var, new tbb(this, yz0Var));
        return new b61(yz0Var, this.K0);
    }

    public final void U1(long j) {
        if (j > 0 && lvc.c(cq7.w1(this.a).c2(j))) {
            j().Q(2131624012, 36, cn.W2(uo6.a0(null, null, 2131743191, im3.s(j)))).k(false);
        } else {
            new b95(getContext(), this.a, j, null, new x9b(this, (byte) 0)).show();
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && A1.fixed_sale) {
            if (!f1()) {
                return;
            }
            h98 h98Var = new h98(this.a, this.K0, new eab(this, r5, A1, (byte) 1), getContext());
            h98[] h98VarArr = {h98Var};
            kl klVar = kl.b;
            long j = A1.getResellAmount(klVar).b;
            h98Var.t1 = true;
            h98Var.u1 = j;
            h98Var.q1.setText(uo6.M0(2131750142, null));
            if (j > 0) {
                String b = jl.j(j, klVar).b();
                EditTextBoldCursor editTextBoldCursor = h98Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                h98Var.v1 = true;
                editTextBoldCursor.setText(b);
                h98Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            h98Var.z0(h98Var.r1);
            h98VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = uo6.M0(2131750142, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131749515, null);
        alertDialog$Builder.j(uo6.M0(2131750312, null), new mab(this, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void W1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!f1()) {
            return;
        }
        h98[] h98VarArr = {new h98(this.a, this.K0, new eab(this, h98VarArr, A1, (byte) 0), getContext())};
        ht htVar = cq7.w1(this.a).r4;
        h98 h98Var = h98VarArr[0];
        if (A1 != null && A1.onchain_sale) {
            z = A1.fixed_sale;
        } else {
            z = htVar.t.f;
        }
        h98Var.w1 = z;
        if (!h98Var.t1) {
            TextView textView = h98Var.q1;
            if (z) {
                i = 2131749390;
            } else {
                i = 2131749377;
            }
            textView.setText(uo6.M0(i, null));
        }
        h98Var.z0(h98Var.r1);
        h98VarArr[0].show();
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        zcb zcbVar;
        boolean z2;
        Runnable runnable;
        Runnable babVar;
        a81[] a81VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = uo6.M0(2131750267, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = uo6.M0(2131750260, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = uo6.M0(2131750268, null);
            z = false;
        } else {
            return;
        }
        if (!this.N2 && ((zcbVar = this.M2) == null || !zcbVar.o)) {
            boolean[] zArr = new boolean[1];
            z71[] z71VarArr = new z71[1];
            Integer[] numArr = new Integer[1];
            String y1 = y1(starGiftAttribute.rarity, numArr);
            if (this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                babVar = new yka(this, starGiftAttribute, (byte) 27);
            } else if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                babVar = new bab(this, zArr, starGiftAttribute, z71VarArr, (byte) 0);
            } else {
                runnable = null;
                TableRow f2 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                z71VarArr[0] = (z71) ((i2c) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof i2c) {
                        i2c i2cVar = (i2c) childAt;
                        if (i2cVar.getChildCount() > 0 && (i2cVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) i2cVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (a81 a81Var : (a81[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), a81.class)) {
                                    a81Var.n = cn.M(1.0f);
                                    int u0 = d7c.u0(d7c.C6, this.K0);
                                    Integer num = a81Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        a81Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    a81Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new wab(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), cn.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        cb1 cb1Var = new cb1(getContext(), d7c.u0(d7c.C6, this.K0));
                        cb1Var.setContentDescription(uo6.M0(2131749611, null));
                        cb1Var.setOnClickListener(new usa(f2, (byte) 8));
                        slf.b(cb1Var, 0.15f, 1.5f);
                        viewGroup.addView(cb1Var, eff.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new or3(runnable, (byte) 10));
                    return;
                }
                return;
            }
            runnable = babVar;
            TableRow f22 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
            z71VarArr[0] = (z71) ((i2c) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        edb edbVar = new edb(getContext(), this.K0, new aab(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        l2c l2cVar = this.c2;
        tableRow.addView(new k2c(l2cVar, M0), layoutParams);
        tableRow.addView(new i2c(l2cVar, edbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        l2cVar.addView(tableRow);
        zcb zcbVar2 = this.M2;
        if (zcbVar2 != null) {
            if (!z) {
                zcbVar2.d = edbVar;
            }
            if (z) {
                zcbVar2.c = edbVar;
            }
            if (z) {
                zcbVar2.b = edbVar;
            }
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            z6c z6cVar = this.K0;
            d81 d81Var = this.e2;
            Objects.requireNonNull(d81Var);
            bi7 bi7Var = new bi7(d81Var, (byte) 8);
            b61 j = j();
            u9b u9bVar = new u9b(this, (byte) 8);
            HashMap hashMap = b98.a;
            if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                TLMethod_payments_cancelStarGiftOnchainSale tLMethod_payments_cancelStarGiftOnchainSale = new TLMethod_payments_cancelStarGiftOnchainSale();
                tLMethod_payments_cancelStarGiftOnchainSale.slug = A1.slug;
                b98.s(context, i, tLMethod_payments_cancelStarGiftOnchainSale, Boolean.valueOf(A1.fixed_sale), z6cVar, bi7Var, j, new ch5(A1, context, i, z6cVar, b98.j(A1), u9bVar), null);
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
        z6c z6cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i3, z6cVar, mode);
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
        linearLayout.addView(imageView, eff.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = d7c.l5;
        f8c.X(textView, i6, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232265);
            f8c.s(imageView2, i6, this.K0, mode);
            linearLayout.addView(imageView2, eff.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T != null && !lvc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == yuc.h(this.a).e()) {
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
            zfb.v(this.a, false).M(p1());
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
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    this.N2 = true;
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.SavedStarGift savedStarGift2 = this.C2;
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
                    n2(savedStarGift2, this.D2);
                    this.s3 = null;
                    this.N2 = false;
                    rfb rfbVar = this.D2;
                    if (rfbVar != null) {
                        rfbVar.d();
                    } else {
                        zfb.v(this.a, false).M(this.R1);
                    }
                    cn.g3(runnable);
                    return;
                }
            }
            if (this.D2 == null) {
                zfb.v(this.a, false).M(p1());
            }
            this.N2 = true;
            this.C2 = null;
            this.B2 = false;
            qh7 qh7Var = new qh7(this.a, message, false, false);
            qh7Var.Z5();
            l2(qh7Var, this.D2);
            this.s3 = null;
            this.N2 = false;
            cn.g3(runnable);
            return;
        }
        zfb.v(this.a, false).M(p1());
        dismiss();
    }

    public final void Z1(boolean z, j31 j31Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        wi wiVar = new wi(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = wiVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new pxa(this, runnable, j31Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j75 j75Var) {
        b61 j2;
        rfb rfbVar = this.D2;
        if (j75Var != null) {
            yz0 yz0Var = j75Var.c;
            cn.x1(yz0Var.findFocus());
            j2 = new b61(yz0Var, this.K0);
        } else {
            j2 = j();
        }
        b98.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new jab(this, j75Var, (byte) 0), j2, new kab(this, j75Var, (byte) 0), new lab(rfbVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void a2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.a2():void");
    }

    public final boolean b1() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (t1() == null) {
            return false;
        }
        qh7 qh7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (qh7Var != null) {
            TLRPC.MessageAction messageAction = qh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean a4 = qh7Var.a4();
                if (qh7.E0(this.E2.k) == yuc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) cq7.w1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                if (((z || (a4 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !G1(this.a, im3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g2 = ((int) cq7.w1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.R1;
                if (G1(i2, j)) {
                    int i3 = this.C2.flags;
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

    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, cxc cxcVar) {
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
            TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
            str = lvc.l(b2);
            user = b2;
        } else {
            TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                user = O0;
            } else {
                str = O0.title;
                user = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new ocb(getContext(), A1, user), eff.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        f8c.X(textView, d7c.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            W2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = uo6.K("Gift2TransferPriceText", (int) j2, ',', r1(), im3.s(j));
            } else {
                a0 = uo6.a0(null, null, 2131749779, r1(), str);
            }
            W2 = cn.W2(a0);
        }
        textView.setText(W2);
        linearLayout.addView(textView, eff.t(-1, -2, 48, 24, 4, 24, 4));
        l2c l2cVar = new l2c(getContext(), this.K0);
        W0(l2cVar, zfb.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(l2cVar, zfb.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(l2cVar, zfb.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            yk0.h();
            l2cVar.g(uo6.M0(2131749251, null), y50.i("~", yk0.f(A1.value_currency, yk0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(l2cVar, eff.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = eib.b1(uo6.a0(null, null, 2131749786, Integer.valueOf((int) j2)));
        } else {
            M0 = uo6.M0(2131749787, null);
        }
        alertDialog$Builder.j(M0, new x92(cxcVar, (byte) 3));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.Y0 = z;
        efVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !A1.crafted && !b98.p(A1)) {
            if (cq7.w1(this.a).r4.B0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                        return true;
                    }
                }
            }
            if (G1(this.a, im3.n(A1.owner_id))) {
                qh7 qh7Var = this.E2;
                if (qh7Var != null) {
                    TLRPC.Message message = qh7Var.k;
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
                    TL_stars.SavedStarGift savedStarGift = this.C2;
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

    public final void c2(long j, cxc cxcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            qh7 qh7Var = this.E2;
            if (qh7Var != null && (message = qh7Var.k) != null) {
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
        b2(j, j2, null, true, cxcVar);
    }

    public final boolean d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.d1():boolean");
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
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 == null && (t1 = t1()) != null) {
            qh7 qh7Var = this.E2;
            long j4 = this.R1;
            if (qh7Var != null) {
                TLRPC.MessageAction messageAction = qh7Var.k.action;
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
                        if (im3.n(tL_messageActionStarGift.from_id) != this.E2.d1()) {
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
                TL_stars.SavedStarGift savedStarGift = this.C2;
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
                    TL_stars.SavedStarGift savedStarGift2 = this.C2;
                    str = savedStarGift2.prepaid_upgrade_hash;
                    z4 = savedStarGift2.upgrade_separate;
                } else {
                    return;
                }
            }
            TextView textView = this.u2;
            if (z) {
                if (z3) {
                    i = 2131750278;
                } else {
                    i = 2131750279;
                }
                textView.setText(uo6.M0(i, null));
            } else if (z2) {
                textView.setText(uo6.M0(2131750276, null));
            } else {
                textView.setText(uo6.M0(2131750277, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            dl2 dl2Var = this.t2;
            dl2Var.a(z5, false);
            if (this.s3 != null) {
                if (j3 > j || this.w3 != null) {
                    e2();
                    return;
                }
            } else {
                zfb.v(this.a, false).H(j2, new x9b(this, (byte) 2));
            }
            if (j3 <= j && this.w3 == null) {
                this.v3 = true;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = cq7.w1(this.a).n1(j4);
                    tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = dl2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                    tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = rz0.u(this.K0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new mbb(this, (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.M3;
        jdb jdbVar = this.Z1;
        boolean z = true;
        if (i == i3) {
            if (this.D2 == ((qfb) objArr[1])) {
                mcb mcbVar = jdbVar.Q;
                if (mcbVar == null || !mcbVar.m0) {
                    G2();
                }
            }
        } else if (i == v28.i4) {
            jdbVar.setInWallet((this.j3 == null && this.g3 == null && B2(A1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        xt9 xt9Var = this.X2;
        if (xt9Var != null) {
            xt9Var.b();
            this.X2 = null;
        }
        u51.h(this.c);
        zcb zcbVar = this.M2;
        if (zcbVar != null) {
            zcbVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        boolean z;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        TLRPC.Peer peer;
        if (this.j3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            if (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || im3.n(peer) != yuc.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = j88.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && cq7.w1(i).r4.B0.f)) {
                long n = im3.n(A12.owner_id);
                if ((n == 0 || n != yuc.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.e2():void");
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.g3 != null || H1(A1) || E1(A1) || (b98.B(A1) && F1(this.a, im3.n(A1.owner_id)))) {
                ht htVar = cq7.w1(this.a).r4;
                if (htVar.B0.f) {
                    if (htVar.s.f || htVar.t.f || H1(A1)) {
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
            obj.a = uo6.M0(2131749780, null);
            obj.b = true;
            obj.e = new ibb(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            e85 e85Var = new e85(context, i, false, km0.a(i).b(), null, obj, this.K0);
            e85[] e85VarArr = {e85Var};
            e85Var.show();
        }
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.g2 && this.H2 && this.G2 != null && A1 != null && A1.resell_amount != null && z1() == yuc.h(this.a).e() && !D1(this.a, A1) && !H1(A1)) {
            return true;
        }
        return false;
    }

    public final void g2(ArrayList arrayList, int i, z08 z08Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        qt2 qt2Var = new qt2(this, arrayList, i, z08Var, (byte) 8);
        z08 z08Var2 = new z08(this, tL_starGiftUnique, z08Var, (byte) 13);
        int i2 = this.a;
        c F = c.F(i2);
        long e = yuc.h(i2).e();
        xab xabVar = new xab(qt2Var, z08Var2, (byte) 2);
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = cq7.w1(i2).n1(e);
        tLMethod_payments_depositStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_depositStarGift, new oc((byte) 0), new rg5(this, xabVar, F, i2, e, tL_starGiftUnique, qt2Var, z08Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = uo6.M0(2131750144, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(uo6.M0(2131747370, null), new jbb(this, A1, (byte) 1));
        }
        k09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void i1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, j31 j31Var, e85 e85Var) {
        boolean z;
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.g3 != null) {
                z = true;
            } else {
                z = false;
            }
            String r1 = r1();
            j31Var.d();
            vab vabVar = new vab(this, j2, j31Var, j, A1, I2, e85Var, z, r1);
            if (stargiftdepositpayload != null) {
                vabVar.a(stargiftdepositpayload);
                return;
            }
            TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
            tLMethod_payments_depositStarGift.peer = cq7.w1(this.a).n1(j);
            tLMethod_payments_depositStarGift.slug = A1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_payments_depositStarGift, new oc((byte) 0), new ix0(this, j31Var, e85Var, vabVar, (byte) 16));
        }
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = im3.q(cq7.w1(this.a).f2(im3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return cn.R2(uo6.a0(null, null, 2131749920, y50.i("@", q)), -1, 0, new pab(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override
    public b61 j() {
        return new b61(this.m2, this.K0);
    }

    public final void j1(long j, cxc cxcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            } else {
                qh7 qh7Var = this.E2;
                if (qh7Var != null && (message = qh7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = im3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                tLMethod_payments_transferStarGift.to_id = cq7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_transferStarGift, new n27(this, cxcVar, j, j3, (byte) 2));
                return;
            }
            zfb v = zfb.v(this.a, false);
            if (!v.e) {
                v.o(new th9(this, v, j, cxcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = cq7.w1(this.a).n1(j);
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = rz0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new km5(this, tL_inputInvoiceStarGiftTransfer, j, j3, cxcVar));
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
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
    }

    public final void k1() {
        TL_stars.InputSavedStarGift t1;
        long j;
        d81 d81Var = this.e2;
        if (!d81Var.U && (t1 = t1()) != null) {
            qh7 qh7Var = this.E2;
            String str = null;
            long j2 = 0;
            if (qh7Var != null) {
                TLRPC.MessageAction messageAction = qh7Var.k.action;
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
                TL_stars.SavedStarGift savedStarGift = this.C2;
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
            if (i > 0 || this.w3 != null) {
                d81Var.setLoading(true);
                dl2 dl2Var = this.t2;
                if (i > 0) {
                    TLMethod_payments_upgradeStarGift tLMethod_payments_upgradeStarGift = new TLMethod_payments_upgradeStarGift();
                    tLMethod_payments_upgradeStarGift.keep_original_details = dl2Var.a.q;
                    tLMethod_payments_upgradeStarGift.stargift = t1;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_upgradeStarGift, new g3b(this, t1, (byte) 3));
                    return;
                }
                int i2 = 0;
                zfb v = zfb.v(this.a, false);
                if (!v.e) {
                    v.o(new xab(this, v, (byte) 0));
                    return;
                }
                TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                tLMethod_payments_sendStarsForm.form_id = this.w3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = cq7.w1(this.a).n1(this.R1);
                    tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = dl2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                    tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.w3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new aw0(this, str, t1, j2, (byte) 5));
            }
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            H(d7c.b5);
            jdb jdbVar = this.Z1;
            if (jdbVar != null) {
                jdbVar.l();
            }
            nr2 nr2Var = this.e3;
            if (nr2Var != null) {
                Drawable drawable = nr2Var.c;
                if (drawable instanceof kdb) {
                    ((kdb) drawable).d.setColor(d7c.u0(d7c.xi, this.K0));
                    d81 d81Var = this.e2;
                    if (d81Var != null) {
                        d81Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void l2(defpackage.qh7 r54, defpackage.rfb r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.l2(qh7, rfb):void");
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, rfb rfbVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        zcb zcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = rfbVar;
        if (this.j3 == null && tL_starGiftUnique.resell_amount != null && !F1(this.a, im3.n(tL_starGiftUnique.owner_id)) && !D1(this.a, tL_starGiftUnique) && !H1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.H2 = z;
        if (!this.N2 && (zcbVar = this.M2) != null && zcbVar.o && (tL_starGiftUnique2 = zcbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            zcbVar.a();
            this.M2 = null;
            jdb jdbVar = this.Z1;
            jdbVar.b.setAlpha(1.0f);
            jdbVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.j3;
        int i = 8;
        tj6 tj6Var = this.b2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            tj6Var.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str3, (byte) 0), null), true, cn.M(2.6666667f), cn.M(0.66f)));
            tj6Var.setVisibility(0);
            f8c.X(tj6Var, d7c.k5, this.K0);
        } else {
            f = 0.66f;
            tj6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        tj6 tj6Var2 = this.d2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            tj6Var2.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str3, (byte) 1), null), true, cn.M(2.6666667f), cn.M(f)));
            tj6Var2.setVisibility(0);
        } else {
            tj6Var2.setVisibility(8);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new r9b(this, (byte) 17));
        }
        boolean g1 = g1();
        d81 d81Var = this.f2;
        if (d81Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != g1) {
            if (g1) {
                i = 0;
            }
            d81Var.setVisibility(i);
            vbb vbbVar = this.a2;
            int paddingLeft = vbbVar.getPaddingLeft();
            int paddingTop = vbbVar.getPaddingTop();
            int paddingRight = vbbVar.getPaddingRight();
            if (g1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            vbbVar.setPadding(paddingLeft, paddingTop, paddingRight, cn.M(f2));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        G2();
    }

    public final void n2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r36, defpackage.rfb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.n2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, rfb):void");
    }

    public final int o1() {
        if (this.c3.d(1)) {
            return this.p2.getMeasuredHeight();
        }
        if (this.c3.d(2)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.c3.d(3)) {
            return this.A2.getMeasuredHeight();
        }
        if (this.c3.d(4)) {
            return 0;
        }
        return this.a2.getMeasuredHeight();
    }

    public final void o2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r47, boolean r48, org.telegram.tgnet.TLObject r49, org.telegram.tgnet.TLRPC.TL_textWithEntities r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.o2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.M3);
        v28.f(this.a).b(this, v28.i4);
    }

    @Override
    public final void onBackPressed() {
        jdb jdbVar;
        mcb mcbVar;
        if (this.c3.c(4) && (jdbVar = this.Z1) != null && (mcbVar = jdbVar.Q) != null) {
            if (mcbVar.m0) {
                return;
            }
            if (mcbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.x2 && this.c3.b > 0 && !this.e2.U && !this.r3) {
            qh7 qh7Var = this.E2;
            if (qh7Var != null) {
                l2(qh7Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    n2(savedStarGift, this.D2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                    if (tL_starGiftUnique != null) {
                        m2(this.F2, tL_starGiftUnique, this.D2);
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
        v28.f(this.a).n(this, v28.M3);
        v28.f(this.a).n(this, v28.i4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        qh7 qh7Var = this.E2;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return im3.n(peer2);
                    }
                    if (qh7Var.a4()) {
                        return qh7.E0(this.E2.k);
                    }
                    return yuc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return im3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return im3.n(peer3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return im3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.R1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
        if (tL_starGiftUnique != null) {
            return im3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        jl resellAmount = tL_starGiftUnique.getResellAmount(kl.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        kl klVar = kl.b;
        CharSequence charSequence = null;
        d81 d81Var = this.e2;
        if (z) {
            d81Var.i(eib.B1(eib.d1(uo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(klVar).d()), true), true), !this.f3, true);
            if (!b98.p(tL_starGiftUnique)) {
                charSequence = eib.b1(uo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            d81Var.g(charSequence, !this.f3);
            return;
        }
        d81Var.i(eib.b1(uo6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        jl resellAmount2 = tL_starGiftUnique.getResellAmount(klVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && b98.g(this.a, tL_starGiftUnique, z1())) {
            charSequence = eib.B1(eib.d1(uo6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        d81Var.g(charSequence, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        qh7 qh7Var = this.E2;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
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
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        jdb jdbVar = this.Z1;
        jdbVar.S = true;
        vbb vbbVar = this.a2;
        vbbVar.setPadding(vbbVar.getPaddingLeft(), cn.M(18.0f), vbbVar.getPaddingRight(), vbbVar.getPaddingBottom());
        l2c l2cVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l2cVar.getLayoutParams();
        marginLayoutParams.bottomMargin = cn.M(9.33f);
        l2cVar.setLayoutParams(marginLayoutParams);
        jdbVar.d[0].setOnClickListener(new gbb(this, (byte) 4));
        tj6 tj6Var = jdbVar.H[0];
        if (tj6Var != null) {
            tj6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return jz6.l(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = yuc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        H2();
    }

    public final void s2(boolean z) {
        int i;
        Object obj;
        o85 o85Var;
        o85 o85Var2;
        o85 o85Var3;
        int v1 = v1();
        if (v1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + v1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < v1 : i3 > v1)) {
                i2 = i3;
            }
            rfb rfbVar = this.D2;
            if (rfbVar != null && i2 >= 0 && i2 < rfbVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    o85Var = this.X1;
                } else {
                    o85Var = this.W1;
                }
                if (o85Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            o85Var3 = this.X1;
                        } else {
                            o85Var3 = this.W1;
                        }
                        if (l1(o85Var3.C2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            o85Var2 = this.X1;
                        } else {
                            o85Var2 = this.W1;
                        }
                        if (m1(o85Var2.G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                o85 o85Var4 = new o85(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    o85Var4.q2();
                }
                us9 us9Var = this.Q2;
                if (us9Var != null) {
                    o85Var4.Q2 = us9Var;
                }
                if (this.g2) {
                    o85Var4.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o85Var4.n2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o85Var4.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                cn.F2(o85Var4.b);
                if (z) {
                    this.X1 = o85Var4;
                } else {
                    this.W1 = o85Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        qh7 qh7Var;
        TLRPC.Message message;
        String str;
        if (cq7.w1(this.a).B2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift, new q39(this, nftitem, str, (byte) 19));
        }
        if (this.F2 != null && this.G2 == null) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(500L);
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift2 = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift2, new g3b(this, efVar, (byte) 1));
        } else if (this.C2 == null && (qh7Var = this.E2) != null && (message = qh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ef efVar2 = new ef(3, null, getContext());
                        efVar2.r(500L);
                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                        tLMethod_messages_getMessages.id.add(cq7.l1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new q39(this, tL_messageActionStarGift, efVar2, (byte) 18));
                        return;
                    } else if (t1() != null) {
                        ef efVar3 = new ef(3, null, getContext());
                        efVar3.r(500L);
                        zfb.v(this.a, false).J(t1(), new ut9(this, efVar3, (byte) 14));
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
        cn.s3(this, 0, false, null);
    }

    public final TL_stars.InputSavedStarGift t1() {
        TLRPC.Message message;
        long E0;
        TLRPC.Message message2;
        long E02;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = cq7.w1(this.a).n1(j);
            qh7 qh7Var = this.E2;
            if (qh7Var != null && (message3 = qh7Var.k) != null) {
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
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                if ((savedStarGift.flags & 2048) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.F2;
                return tL_inputSavedStarGiftSlug;
            } else {
                return tL_inputSavedStarGiftChat;
            }
        }
        qh7 qh7Var2 = this.E2;
        if (qh7Var2 != null && (message2 = qh7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                cq7 w1 = cq7.w1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    E02 = im3.n(peer);
                } else {
                    E02 = qh7.E0(this.E2.k);
                }
                tL_inputSavedStarGiftChat2.peer = w1.n1(E02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (qh7Var2 != null && (message = qh7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                cq7 w12 = cq7.w1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    E0 = im3.n(peer2);
                } else {
                    E0 = qh7.E0(this.E2.k);
                }
                tL_inputSavedStarGiftChat3.peer = w12.n1(E0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        qh7 qh7Var3 = this.E2;
        if (qh7Var3 != null) {
            TLRPC.Message message4 = qh7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = qh7Var3.i1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.C2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
            tL_inputSavedStarGiftSlug2.slug = this.F2;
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
        long n = im3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(uo6.a0(null, null, 2131749699, jz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131749701, null));
        if (n == yuc.h(this.a).e() && !yuc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            nr2 nr2Var = this.Y2;
            if (nr2Var == null) {
                nr2Var = new nr2(2131232258, 0);
                this.Y2 = nr2Var;
            }
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d81 d81Var = this.e2;
        d81Var.i(spannableStringBuilder, true, true);
        d81Var.g(null, true);
        d81Var.setOnClickListener(new r9b(this, (byte) 13));
        this.Z1.setWearPreview(cq7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if ((q1 instanceof TL_stars.TL_starGiftUnique) && q1.slug != null) {
            return cq7.w1(this.a).S2 + "/nft/" + q1.slug;
        }
        return null;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new ab3(), getContext());
        String M0 = uo6.M0(2131749618, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.M0(2131749620, null));
        y50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        rfb rfbVar = this.D2;
        if (rfbVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                indexOf = rfbVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    indexOf = rfbVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift q1 = q1();
            for (int i = 0; i < this.D2.e(); i++) {
                Object obj = this.D2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.C2;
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
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && m1(this.G2, (TL_stars.TL_starGiftUnique) obj)) {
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
            JSONObject u = rz0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new vw0(this, charSequence, A1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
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
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < v1 : i3 > v1)) {
                i2 = i3;
            }
            rfb rfbVar = this.D2;
            if (rfbVar != null && i2 >= 0 && i2 < rfbVar.e()) {
                obj = this.D2.get(i2);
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
        new r75(this.a, im3.n(A1.owner_id), new u9b(this, (byte) 6), this.K0, context, A1).show();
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
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < v1 : i3 > v1)) {
                i2 = i3;
            }
            rfb rfbVar = this.D2;
            if (rfbVar != null && i2 >= 0 && i2 < rfbVar.e()) {
                obj = this.D2.get(i2);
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
        a81 a81Var;
        float primaryHorizontal;
        int i;
        ss5 ss5Var = this.C3;
        if ((ss5Var == null || !ss5Var.c0 || this.D3 != view) && view != null) {
            if (z) {
                if (view instanceof q4b) {
                    q4b q4bVar = (q4b) view;
                    primaryHorizontal = (q4bVar.getRightDrawableWidth() / 2.0f) + q4bVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof q4b) {
                    layout = ((q4b) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        a81[] a81VarArr = (a81[]) spanned.getSpans(0, spanned.length(), a81.class);
                        if (a81VarArr != null && a81VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(a81VarArr[a81VarArr.length - 1])) + view.getPaddingLeft() + (a81Var.a() / 2.0f);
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
            zbb zbbVar = this.S1;
            zbbVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            ss5 ss5Var2 = this.C3;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
                this.C3 = null;
            }
            ss5 ss5Var3 = new ss5(getContext(), 3);
            ss5Var3.r(!z);
            ss5Var3.v(charSequence);
            ss5Var3.q(0.0f, (iArr2[0] + primaryHorizontal) - (cn.M(16.0f) + this.v0));
            float M = (iArr2[1] - cn.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            ss5Var3.setTranslationY(M + cn.M(i + 4.33f));
            ss5Var3.d = 3000L;
            ss5Var3.setPadding(cn.M(16.0f) + this.v0, 0, cn.M(16.0f) + this.v0, 0);
            ss5Var3.u0 = new pi(ss5Var3, (byte) 8);
            ss5Var3.y();
            zbbVar.addView(ss5Var3, eff.c(100.0f, -1));
            this.C3 = ss5Var3;
            this.D3 = view;
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new g98(this.a, im3.n(A1.owner_id), new u9b(this, (byte) 3), this.K0, context, A1).show();
    }

    public final long z1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return yuc.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = hd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(64.0f);
        int i4 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i4, this.K0));
        b8c M2 = f8c.M(i4);
        z6c z6cVar = this.K0;
        frameLayout.setBackground(I);
        f8c.j(frameLayout, I, M2, null, z6cVar);
        j.addView(frameLayout, eff.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624304, 42, 42, null);
        frameLayout.addView((View) imageView, eff.r(64, 64, 17));
        imageView.d();
        TextView b = eof.b(context, 20.0f, d7c.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749871;
        } else {
            i2 = 2131749777;
        }
        b.setText(uo6.M0(i2, null));
        j.addView(b, eff.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = eof.b(context, 14.0f, d7c.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749872;
        } else {
            i3 = 2131749778;
        }
        b2.setText(uo6.a0(null, null, i3, uo6.c0(Math.max(10, i))));
        j.addView(b2, eff.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
