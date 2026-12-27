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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public class geb extends e11 implements a38 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final mcb A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public TL_stars.SavedStarGift C2;
    public ns5 C3;
    public kgb D2;
    public View D3;
    public vh7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public sdb M2;
    public boolean N2;
    public pcb O2;
    public boolean P2;
    public qt9 Q2;
    public final long R1;
    public final int[] R2;
    public final qcb S1;
    public zc S2;
    public final lcb T1;
    public int T2;
    public final hs4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public l85 W1;
    public final HashSet W2;
    public l85 X1;
    public su9 X2;
    public final ocb Y1;
    public hr2 Y2;
    public final ceb Z1;
    public boolean Z2;
    public final mcb a2;
    public ecb a3;
    public final pj6 b2;
    public Float b3;
    public final wmd c2;
    public idb c3;
    public final pj6 d2;
    public ValueAnimator d3;
    public final z71 e2;
    public hr2 e3;
    public final z71 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public b85 h2;
    public xwe h3;
    public final FrameLayout i2;
    public ywe i3;
    public final pj6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public eeb n2;
    public View n3;
    public boolean o2;
    public ab9 o3;
    public final mcb p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final wk2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final wk2 w2;
    public TLRPC.PaymentForm w3;
    public boolean x2;
    public final hr2[] x3;
    public final mcb y2;
    public final mab y3;
    public final TextView z2;
    public int z3;

    public geb(Context context, int i, long j, krd krdVar, View view) {
        super(context, (e) null, false, false, krdVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new idb(0, 0);
        this.f3 = true;
        this.x3 = new hr2[1];
        this.y3 = new mab(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, an.M(82.0f) / (an.q.y + an.m));
        this.w = true;
        this.b = new af6((byte) 26, context, this);
        qcb qcbVar = new qcb(this, context);
        this.S1 = qcbVar;
        lcb lcbVar = new lcb(this, context);
        this.T1 = lcbVar;
        lcbVar.setAdapter(new wp0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = ord.b5;
        qsd.h(i2, krdVar, view2);
        FrameLayout.LayoutParams e = tzg.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(lcbVar, tzg.e(-1, -1, 119));
        G(i2);
        an.F2(this.m1);
        qcbVar.addView(this.m1, tzg.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        mcb mcbVar = new mcb(this, context, (byte) 0);
        this.a2 = mcbVar;
        mcbVar.setOrientation(1);
        mcbVar.setPadding(an.M(14.0f) + this.v0, an.M(16.0f), an.M(14.0f) + this.v0, an.M(68.0f));
        qcbVar.addView(mcbVar, tzg.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        sw2.t(textView, 1, 40.0f);
        int i4 = ord.xi;
        qsd.X(textView, i4, krdVar);
        linearLayout.addView(textView, tzg.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.t6, krdVar);
        linearLayout.addView(textView2, tzg.t(-1, 20, 1, 0, 3, 0, 0));
        mcbVar.addView(linearLayout, tzg.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        pj6 pj6Var = new pj6(context, krdVar);
        this.b2 = pj6Var;
        int i5 = ord.k5;
        qsd.X(pj6Var, i5, krdVar);
        pj6Var.setTextSize(1, 12.0f);
        pj6Var.setGravity(17);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setDisablePaddingsOffsetY(true);
        mcbVar.addView(pj6Var, tzg.t(-2, -2, 1, 4, -2, 4, 16));
        pj6Var.setVisibility(8);
        wmd wmdVar = new wmd(context, krdVar);
        this.c2 = wmdVar;
        mcbVar.addView(wmdVar, tzg.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        pj6 pj6Var2 = new pj6(context, krdVar);
        this.d2 = pj6Var2;
        qsd.X(pj6Var2, i5, krdVar);
        pj6Var2.setTextSize(1, 12.0f);
        pj6Var2.setGravity(17);
        pj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        qsd.G(pj6Var2, i4, krdVar);
        pj6Var2.setDisablePaddingsOffsetY(true);
        pj6Var2.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        mcbVar.addView(pj6Var2, tzg.t(-2, -2, 1, 4, 2, 4, 8));
        pj6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = ord.c6;
        e4a W = ord.W(ord.u0(i6, krdVar), 21, 21);
        msd M = qsd.M(i6);
        linearLayout2.setBackground(W);
        qsd.j(linearLayout2, W, null, M, krdVar);
        wk2 wk2Var = new wk2(24, krdVar, context);
        this.w2 = wk2Var;
        int i7 = ord.b7;
        int i8 = ord.d7;
        int i9 = ord.e7;
        wk2Var.b(i7, i8, i9);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = ord.d5;
        qsd.X(textView3, i10, krdVar);
        sw2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        mcbVar.addView(linearLayout2, tzg.t(-2, -2, 1, 0, -4, 0, 4));
        m6h.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new jab(this, (byte) 26));
        linearLayout2.setVisibility(8);
        mcb mcbVar2 = new mcb(this, context, (byte) 1);
        this.p2 = mcbVar2;
        mcbVar2.setOrientation(1);
        mcbVar2.setPadding(an.M(4.0f) + this.v0, an.M(24.0f), an.M(4.0f) + this.v0, an.M(66.0f));
        qcbVar.addView(mcbVar2, tzg.e(-1, -1, 55));
        this.q2 = r7;
        ec ecVar = new ec(krdVar, context, false);
        ecVar.a(2131231834, qo6.M0(2131749731, null), qo6.M0(2131749234, null));
        mcbVar2.addView(r7[0], tzg.o(-1, -2));
        ec ecVar2 = new ec(krdVar, context, false);
        ecVar2.a(2131231830, qo6.M0(2131749725, null), qo6.M0(2131749232, null));
        mcbVar2.addView(r7[1], tzg.o(-1, -2));
        ec ecVar3 = new ec(krdVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231937, qo6.M0(2131749229, null), qo6.M0(2131749230, null));
        mcbVar2.addView(ecVarArr[2], tzg.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = ord.X6;
        qsd.h(i11, krdVar, view3);
        mcbVar2.addView(view3, tzg.n(1.0f / an.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout3.setOrientation(0);
        e4a W2 = ord.W(ord.u0(i6, krdVar), 6, 6);
        msd M2 = qsd.M(i6);
        linearLayout3.setBackground(W2);
        qsd.j(linearLayout3, W2, null, M2, krdVar);
        wk2 wk2Var2 = new wk2(24, krdVar, context);
        this.t2 = wk2Var2;
        wk2Var2.b(i7, i8, i9);
        wk2Var2.setDrawUnchecked(true);
        wk2Var2.a(false, false);
        wk2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(wk2Var2, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        qsd.X(textView4, i10, krdVar);
        sw2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        mcbVar2.addView(linearLayout3, tzg.t(-2, -2, 1, 0, 0, 0, 4));
        m6h.b(linearLayout3, 0.025f, 1.5f);
        mcb mcbVar3 = new mcb(this, context, (byte) 2);
        this.y2 = mcbVar3;
        mcbVar3.setOrientation(1);
        mcbVar3.setPadding(an.M(4.0f) + this.v0, an.M(20.0f), an.M(4.0f) + this.v0, an.M(66.0f));
        qcbVar.addView(mcbVar3, tzg.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        qsd.X(textView5, i10, krdVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(an.o());
        mcbVar3.addView(textView5, tzg.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        qsd.X(textView6, i10, krdVar);
        textView6.setTextSize(1, 14.0f);
        de9.p(textView6, 17, null, 2131749700);
        mcbVar3.addView(textView6, tzg.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(krdVar, context, false);
        ecVar4.a(2131231834, qo6.M0(2131749706, null), qo6.M0(2131749707, null));
        mcbVar3.addView(r6[0], tzg.o(-1, -2));
        ec ecVar5 = new ec(krdVar, context, false);
        ecVar5.a(2131231812, qo6.M0(2131749704, null), qo6.M0(2131749705, null));
        mcbVar3.addView(r6[1], tzg.o(-1, -2));
        ec ecVar6 = new ec(krdVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231924, qo6.M0(2131749702, null), qo6.M0(2131749703, null));
        mcbVar3.addView(ecVarArr2[2], tzg.o(-1, -2));
        mcb mcbVar4 = new mcb(this, context, (byte) 3);
        this.A2 = mcbVar4;
        mcbVar4.setOrientation(1);
        mcbVar4.setPadding(an.M(4.0f) + this.v0, an.M(10.0f), an.M(4.0f) + this.v0, an.M(92.0f));
        qcbVar.addView(mcbVar4, tzg.e(-1, -1, 55));
        ec ecVar7 = new ec(krdVar, context, false);
        ecVar7.a(2131231834, qo6.M0(2131749651, null), qo6.M0(2131749652, null));
        mcbVar4.addView(r7[0], tzg.o(-1, -2));
        ec ecVar8 = new ec(krdVar, context, false);
        ecVar8.a(2131231886, qo6.M0(2131749649, null), qo6.M0(2131749650, null));
        mcbVar4.addView(r7[1], tzg.o(-1, -2));
        ec ecVar9 = new ec(krdVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231808, qo6.M0(2131749647, null), qo6.M0(2131749648, null));
        mcbVar4.addView(ecVarArr3[2], tzg.o(-1, -2));
        mcbVar.setAlpha(1.0f);
        mcbVar2.setAlpha(0.0f);
        mcbVar3.setAlpha(0.0f);
        mcbVar4.setAlpha(0.0f);
        ceb cebVar = new ceb(context, krdVar, new mab(this, (byte) 16), new jab(this, (byte) 27), new jab(this, (byte) 28), new jab(this, (byte) 29), new xbb(this, (byte) 0), new xbb(this, (byte) 1), new xbb(this, (byte) 2), new xbb(this, (byte) 3));
        this.Z1 = cebVar;
        cebVar.Q.c.setOnClickListener(new jab(this, (byte) 23));
        int i12 = this.v0;
        cebVar.setPadding(i12, 0, i12, 0);
        qcbVar.addView(cebVar, tzg.e(-1, -2, 55));
        yt ytVar = this.l1;
        this.I1 = true;
        ytVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        qsd.h(i2, krdVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        qsd.h(i11, krdVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, tzg.a(-1.0f, 1.0f / an.p, 55));
        z71 g = ayb.g(24, krdVar, context, true);
        this.e2 = g;
        g.i(qo6.M0(2131747396, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = an.M(14.0f) + this.v0;
        d.rightMargin = an.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        qcbVar.addView(frameLayout, tzg.e(-1, 72, 87));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setRoundRadius(24);
        z71Var.e();
        this.f2 = z71Var;
        z71Var.i(qo6.M0(2131749601, null), false, true);
        z71Var.setVisibility(8);
        z71Var.setOnClickListener(new jab(this, (byte) 24));
        FrameLayout.LayoutParams d2 = tzg.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(z71Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        qsd.h(i2, krdVar, frameLayout2);
        pj6 pj6Var3 = new pj6(context, null);
        this.j2 = pj6Var3;
        pj6Var3.setTextSize(1, 12.0f);
        qsd.X(pj6Var3, i4, krdVar);
        qsd.G(pj6Var3, i4, krdVar);
        pj6Var3.setGravity(17);
        frameLayout2.addView(pj6Var3, tzg.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        qcbVar.addView(frameLayout2, tzg.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new ncb(this, (byte) 0));
        linearLayout3.setOnClickListener(new jab(this, (byte) 25));
        hs4 hs4Var = new hs4(context);
        this.U1 = hs4Var;
        qcbVar.addView(hs4Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        qcbVar.addView(frameLayout3, tzg.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        an.F2(this.n1);
        qcbVar.addView(this.n1, tzg.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        ocb ocbVar = new ocb(context);
        this.Y1 = ocbVar;
        qcbVar.addView(ocbVar, tzg.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        an.o2(new rx9(ocbVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (u98.p(starGift)) {
            ft ftVar = kq7.w1(i).r4;
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !ftVar.s.f;
        }
        return false;
    }

    public static boolean F1(int i, long j) {
        if (j >= 0) {
            if (mfe.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return yg2.w(5, kq7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (mfe.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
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
        long n = dm3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(wmd wmdVar, String str, String str2, float f, float f2, krd krdVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return wmdVar.g(str, str2, null, null);
        }
        float M = an.M(f);
        TextView hcbVar = new hcb(wmdVar.getContext(), M);
        hcbVar.setTypeface(an.r1("fonts/rmono.ttf"));
        int i = 0;
        hcbVar.setTextSize(0, M);
        hcbVar.setLineSpacing(an.O(f2), 1.0f);
        qsd.X(hcbVar, ord.A6, krdVar);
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
                spannableStringBuilder.setSpan(new zw4(ord.s6, krdVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        hcbVar.setText(spannableStringBuilder);
        return wmdVar.d(hcbVar, str);
    }

    public static void W0(wmd wmdVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qo6.M0(2131750267, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qo6.M0(2131750260, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = qo6.M0(2131750268, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        wmdVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
        spannableString.setSpan(new hr2(2131231186, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new hr2(2131231170, 0), 0, spannableString2.length(), 33);
        an.N2(spannableStringBuilder, spannableString, "👌");
        an.N2(spannableStringBuilder, spannableString2, "👍");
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
        qo6 D0 = qo6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return qo6.a0(null, null, 2131742129, r0.format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return qz6.l(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return qo6.M0(2131750070, null);
        }
    }

    public static String y1(z8c z8cVar, Integer[] numArr) {
        if (z8cVar instanceof e9c) {
            numArr[0] = -12539616;
            return qo6.M0(2131749308, null);
        } else if (z8cVar instanceof d9c) {
            numArr[0] = -15619394;
            return qo6.M0(2131749309, null);
        } else if (z8cVar instanceof b9c) {
            numArr[0] = -6988581;
            return qo6.M0(2131749311, null);
        } else if (z8cVar instanceof c9c) {
            numArr[0] = -4229632;
            return qo6.M0(2131749310, null);
        } else if (z8cVar instanceof a9c) {
            int i = ((a9c) z8cVar).permille;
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
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final TL_stars.TL_starGiftUnique A1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) q1;
        }
        return null;
    }

    public final boolean A2() {
        if (!u98.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = qo6.M0(2131749784, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(qo6.M0(2131750312, null), new cbb(this, (byte) 2));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final boolean B1(boolean z) {
        if (w1(z) == null && x1(z) == null) {
            return false;
        }
        return true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (g19.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !u98.p(tL_starGiftUnique)) {
            c F = c.F(this.a);
            if (c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        zc zcVar = new zc(this, (byte) 13);
        this.S2 = zcVar;
        return zcVar;
    }

    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, pg5 pg5Var) {
        TLMethod<?> tLMethod;
        t4c t1 = t1();
        if (t1 == null) {
            if (pg5Var != null) {
                pg5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.keep_on_profile = this.B3;
            tLMethod2.stargift = t1;
            tLMethod2.tmp_password = bArr;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.stargift = t1;
            tLMethod3.tmp_password = bArr;
            tLMethod = tLMethod3;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tl1(this, pg5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, df dfVar, f31 f31Var, Runnable runnable) {
        f31Var.d();
        mfe h = mfe.h(this.a);
        whc whcVar = h.y;
        if (whcVar != null && whcVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        whc whcVar2 = h.y;
        if (whcVar2 == null) {
            Z1(z, f31Var, runnable);
        } else {
            C1(whcVar2.tmp_password, null, z, new pg5(this, z, f31Var, runnable, dfVar));
        }
    }

    public final void D2(int r13, boolean r14, defpackage.vc8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.D2(int, boolean, vc8):void");
    }

    @Override
    public final int E0() {
        return an.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || dm3.n(peer) != mfe.h(this.a).e()) {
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
        geb gebVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        kq7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        z71 z71Var = this.e2;
        if (I12) {
            kq7.w1(this.a).B5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            gebVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!mfe.h(this.a).p()) {
                    q51 P = j().P(2131624228, an.S2(qo6.M0(2131750303, null), -1, 2, new mab(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                kq7 w1 = kq7.w1(this.a);
                z71Var.setLoading(true);
                kq7.w1(this.a).I0().a(p1, new z8e(this, w1, p1, (byte) 8));
                return;
            }
            gebVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            kq7.w1(gebVar.a).B5(gebVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        yf9 yf9Var = gebVar.Z1.M[1];
        if (!I1) {
            i = 2131231108;
            i2 = 2131750302;
        } else {
            i = 2131231109;
            i2 = 2131750305;
        }
        yf9Var.a(i, qo6.M0(i2, null), true);
        if (gebVar.x2) {
            gebVar.dismiss();
            return;
        }
        vc8 vc8Var = new vc8((byte) 15, gebVar, z2);
        if (gebVar.c3.c(0)) {
            vc8Var.run();
        } else {
            gebVar.D2(0, true, vc8Var);
        }
        z71Var.i(qo6.M0(2131747396, null), !gebVar.f3, true);
        z71Var.g(null, !gebVar.f3);
        z71Var.setOnClickListener(new jab(gebVar, (byte) 15));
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
        lcb lcbVar = this.T1;
        lcbVar.setPosition(B1 ? 1 : 0);
        lcbVar.D(false);
        if (this.D2 != null && !B1(true) && this.D2.e() < this.D2.c()) {
            this.D2.a();
        }
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (g19.B(tL_starGiftUnique) && u98.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.g3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || dm3.n(peer) != mfe.h(this.a).e()) {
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

    public final void K1(df dfVar, vh7 vh7Var) {
        dfVar.dismiss();
        this.J2 = true;
        l2(vh7Var, null);
        super.show();
    }

    public final void L1(df dfVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            dfVar.dismiss();
            this.L2 = true;
            n2(savedStarGift, null);
            super.show();
            return;
        }
        dfVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            q51 Q = x51.b0(T).Q(2131624012, 36, qo6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        il ilVar;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!this.e2.U && A1 != null && !D1(this.a, A1) && !H1(A1)) {
            if (u98.p(A1) && !kq7.w1(this.a).r4.D0.f) {
                e T = LaunchActivity.T();
                dismiss();
                if (T != null) {
                    T.presentFragment(new ild());
                }
            } else if (u98.p(A1)) {
                if (this.G2 != null && this.H2 && j != mfe.h(this.a).e()) {
                    g75 g75Var = new g75(getContext(), this.K0, A1, j);
                    g75Var.E1 = new pq1(this, g75Var, A1, j, (byte) 9);
                    g75Var.show();
                    return;
                }
                a1(A1, j, null, true, null);
            } else {
                if (A1.resale_ton_only) {
                    ilVar = il.b;
                } else {
                    ilVar = il.a;
                }
                il ilVar2 = ilVar;
                if (this.G2 != null && this.H2 && j != mfe.h(this.a).e()) {
                    g75 g75Var2 = new g75(getContext(), this.K0, A1, j);
                    g75Var2.E1 = new lr1(this, g75Var2, A1, j, ilVar2, (byte) 2);
                    g75Var2.show();
                    return;
                }
                this.e2.setLoading(true);
                sgb.u(this.a, ilVar2).E(A1, j, null, true, new vab(this, null, ilVar2, A1, j, null, true));
            }
        }
    }

    public final void N1() {
        ecb ecbVar = this.a3;
        if (ecbVar != null && !ecbVar.L) {
            ecbVar.dismiss();
        }
        String u1 = u1();
        ecb ecbVar2 = new ecb(this, getContext(), u1, u1, this.K0);
        this.a3 = ecbVar2;
        ecbVar2.m2 = new c89(this, (byte) 18);
        ecbVar2.show();
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.O1():void");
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
            x51.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new kab(this, twoStepVerificationActivity, z, (byte) 0), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                u98.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                ayb.v(null, 2131750605, x51.Y(), null);
            } else {
                x51.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = qo6.M0(2131749766, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = ord.d5;
            qsd.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(an.X2(qo6.M0(2131749770, null)));
            linearLayout.addView(textView, tzg.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231633);
            if (qo6.a0) {
                i2 = an.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = an.M(9.0f);
            if (qo6.a0) {
                M = 0;
            } else {
                M = an.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            qsd.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (qo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(an.X2(qo6.M0(2131749769, null)));
            if (qo6.a0) {
                linearLayout2.addView(textView2, tzg.o(-1, -2));
                linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, tzg.o(-2, -2));
                linearLayout2.addView(textView2, tzg.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231633);
            if (qo6.a0) {
                i4 = an.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = an.M(9.0f);
            if (qo6.a0) {
                M2 = 0;
            } else {
                M2 = an.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            qsd.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            qsd.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (qo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(an.X2(qo6.M0(2131749768, null)));
            if (qo6.a0) {
                linearLayout3.addView(textView3, tzg.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, tzg.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, tzg.o(-2, -2));
                linearLayout3.addView(textView3, tzg.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(qo6.M0(2131749765, null), new oga(this, (byte) 18));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                qsd.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (qo6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                de9.p(textView4, i7 | 48, null, 2131749767);
                linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(qo6.M0(2131747396, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(dfVar);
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
        if (u98.B(A1)) {
            if (f1()) {
                V1();
                return;
            } else {
                u98.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                return;
            }
        }
        wib.r1(getContext(), this.a, A1, new bcb(this, A1, (byte) 2), this.K0);
    }

    public final void R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.R1():void");
    }

    public final void S1() {
        if (mfe.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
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
        long n = dm3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(qo6.a0(null, null, 2131749699, qz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131749701, null));
        if (!mfe.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            hr2 hr2Var = this.Y2;
            if (hr2Var == null) {
                hr2Var = new hr2(2131232258, 0);
                this.Y2 = hr2Var;
            }
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z71 z71Var = this.e2;
        z71Var.i(spannableStringBuilder, true, true);
        z71Var.g(null, true);
        z71Var.setOnClickListener(new jab(this, (byte) 12));
        this.Z1.setWearPreview(kq7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        vh7 vh7Var = this.E2;
        int i2 = 0;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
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
            alertDialog$Builder.a.V = qo6.M0(2131749643, null);
            alertDialog$Builder.a.X = qo6.a0(null, null, 2131749644, qo6.x(i, true));
            w50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !kq7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = qo6.M0(2131749658, null);
            alertDialog$Builder2.a.X = qo6.M0(2131749659, null);
            w50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                fdb fdbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    fdbVar.getClass();
                } else {
                    while (true) {
                        ddb[] ddbVarArr = fdbVar.n;
                        if (i2 >= ddbVarArr.length) {
                            break;
                        }
                        ddb ddbVar = ddbVarArr[i2];
                        TL_stars.StarGift starGift = ddbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            ddbVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    fdbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new tab(this, (byte) 1));
        if (this.X2 == null) {
            su9 su9Var = new su9(this.a, A1.gift_id);
            this.X2 = su9Var;
            su9Var.a();
        }
        this.Z1.Q.setOnAddGift(new bcb(this, A1, (byte) 1));
        this.Z1.Q.setOnClose(new ybb(this, (byte) 1));
        this.Z1.Q.setOnPendingTap(new ybb(this, (byte) 2));
        D2(4, true, null);
    }

    public final x51 U0() {
        uz0 uz0Var = this.c;
        q51.a(uz0Var, new kcb(this, uz0Var));
        return new x51(uz0Var, this.K0);
    }

    public final void U1(long j) {
        if (j > 0 && zfe.c(kq7.w1(this.a).c2(j))) {
            j().Q(2131624012, 36, an.X2(qo6.a0(null, null, 2131743191, dm3.s(j)))).k(false);
        } else {
            new x85(getContext(), this.a, j, null, new pab(this, (byte) 0)).show();
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && A1.fixed_sale) {
            if (!f1()) {
                return;
            }
            aa8 aa8Var = new aa8(this.a, this.K0, new wab(this, r5, A1, (byte) 1), getContext());
            aa8[] aa8VarArr = {aa8Var};
            il ilVar = il.b;
            long j = A1.getResellAmount(ilVar).b;
            aa8Var.t1 = true;
            aa8Var.u1 = j;
            aa8Var.q1.setText(qo6.M0(2131750142, null));
            if (j > 0) {
                String b = hl.j(j, ilVar).b();
                EditTextBoldCursor editTextBoldCursor = aa8Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                aa8Var.v1 = true;
                editTextBoldCursor.setText(b);
                aa8Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            aa8Var.z0(aa8Var.r1);
            aa8VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = qo6.M0(2131750142, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131749515, null);
        alertDialog$Builder.j(qo6.M0(2131750312, null), new cbb(this, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void W1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!f1()) {
            return;
        }
        aa8[] aa8VarArr = {new aa8(this.a, this.K0, new wab(this, aa8VarArr, A1, (byte) 0), getContext())};
        ft ftVar = kq7.w1(this.a).r4;
        aa8 aa8Var = aa8VarArr[0];
        if (A1 != null && A1.onchain_sale) {
            z = A1.fixed_sale;
        } else {
            z = ftVar.t.f;
        }
        aa8Var.w1 = z;
        if (!aa8Var.t1) {
            TextView textView = aa8Var.q1;
            if (z) {
                i = 2131749390;
            } else {
                i = 2131749377;
            }
            textView.setText(qo6.M0(i, null));
        }
        aa8Var.z0(aa8Var.r1);
        aa8VarArr[0].show();
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        sdb sdbVar;
        boolean z2;
        Runnable runnable;
        Runnable l69Var;
        w71[] w71VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qo6.M0(2131750267, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qo6.M0(2131750260, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = qo6.M0(2131750268, null);
            z = false;
        } else {
            return;
        }
        if (!this.N2 && ((sdbVar = this.M2) == null || !sdbVar.o)) {
            boolean[] zArr = new boolean[1];
            v71[] v71VarArr = new v71[1];
            Integer[] numArr = new Integer[1];
            String y1 = y1(starGiftAttribute.rarity, numArr);
            if (this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                l69Var = new tja(this, starGiftAttribute, (byte) 29);
            } else if (starGiftAttribute.rarity instanceof a9c) {
                l69Var = new l69(this, zArr, starGiftAttribute, v71VarArr, (byte) 29);
            } else {
                runnable = null;
                TableRow f2 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                v71VarArr[0] = (v71) ((tmd) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof tmd) {
                        tmd tmdVar = (tmd) childAt;
                        if (tmdVar.getChildCount() > 0 && (tmdVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) tmdVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (w71 w71Var : (w71[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), w71.class)) {
                                    w71Var.n = an.M(1.0f);
                                    int u0 = ord.u0(ord.C6, this.K0);
                                    Integer num = w71Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        w71Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    w71Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new obb(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), an.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        ya1 ya1Var = new ya1(getContext(), ord.u0(ord.C6, this.K0));
                        ya1Var.setContentDescription(qo6.M0(2131749611, null));
                        ya1Var.setOnClickListener(new nta(f2, (byte) 8));
                        m6h.b(ya1Var, 0.15f, 1.5f);
                        viewGroup.addView(ya1Var, tzg.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new jr3(runnable, (byte) 10));
                    return;
                }
                return;
            }
            runnable = l69Var;
            TableRow f22 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
            v71VarArr[0] = (v71) ((tmd) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        xdb xdbVar = new xdb(getContext(), this.K0, new tab(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        wmd wmdVar = this.c2;
        tableRow.addView(new vmd(wmdVar, M0), layoutParams);
        tableRow.addView(new tmd(wmdVar, xdbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        wmdVar.addView(tableRow);
        sdb sdbVar2 = this.M2;
        if (sdbVar2 != null) {
            if (!z) {
                sdbVar2.d = xdbVar;
            }
            if (z) {
                sdbVar2.c = xdbVar;
            }
            if (z) {
                sdbVar2.b = xdbVar;
            }
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            krd krdVar = this.K0;
            z71 z71Var = this.e2;
            Objects.requireNonNull(z71Var);
            gi7 gi7Var = new gi7(z71Var, (byte) 8);
            x51 j = j();
            mab mabVar = new mab(this, (byte) 8);
            HashMap hashMap = u98.a;
            if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                ?? tLMethod = new TLMethod();
                tLMethod.slug = A1.slug;
                u98.s(context, i, tLMethod, Boolean.valueOf(A1.fixed_sale), krdVar, gi7Var, j, new xg5(A1, context, i, krdVar, u98.j(A1), mabVar), null);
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
        krd krdVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i3, krdVar, mode);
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
        linearLayout.addView(imageView, tzg.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = ord.l5;
        qsd.X(textView, i6, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232265);
            qsd.s(imageView2, i6, this.K0, mode);
            linearLayout.addView(imageView2, tzg.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T != null && !zfe.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == mfe.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            T.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void Z0(t4c t4cVar, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            sgb.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        x9c x9cVar = updates.update;
        if (x9cVar instanceof edc) {
            message = ((edc) x9cVar).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    x9c x9cVar2 = updates.updates.get(i);
                    if (x9cVar2 instanceof edc) {
                        message = ((edc) x9cVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null && (!(t4cVar instanceof w4c) ? !(!(t4cVar instanceof u4c) ? !(t4cVar instanceof v4c) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((v4c) t4cVar).slug) : savedStarGift.saved_id != ((u4c) t4cVar).saved_id) : savedStarGift.msg_id == ((w4c) t4cVar).msg_id)) {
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
                    kgb kgbVar = this.D2;
                    if (kgbVar != null) {
                        kgbVar.d();
                    } else {
                        sgb.v(this.a, false).M(this.R1);
                    }
                    an.h3(runnable);
                    return;
                }
            }
            if (this.D2 == null) {
                sgb.v(this.a, false).M(p1());
            }
            this.N2 = true;
            this.C2 = null;
            this.B2 = false;
            vh7 vh7Var = new vh7(this.a, message, false, false);
            vh7Var.Z5();
            l2(vh7Var, this.D2);
            this.s3 = null;
            this.N2 = false;
            an.h3(runnable);
            return;
        }
        sgb.v(this.a, false).M(p1());
        dismiss();
    }

    public final void Z1(boolean z, f31 f31Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        vi viVar = new vi(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = viVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new kta(this, runnable, f31Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, g75 g75Var) {
        x51 j2;
        kgb kgbVar = this.D2;
        if (g75Var != null) {
            uz0 uz0Var = g75Var.c;
            an.x1(uz0Var.findFocus());
            j2 = new x51(uz0Var, this.K0);
        } else {
            j2 = j();
        }
        u98.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new zab(this, g75Var, (byte) 0), j2, new abb(this, g75Var, (byte) 0), new bbb(kgbVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void a2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.a2():void");
    }

    public final boolean b1() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (t1() == null) {
            return false;
        }
        vh7 vh7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (vh7Var != null) {
            TLRPC.MessageAction messageAction = vh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean a4 = vh7Var.a4();
                if (vh7.E0(this.E2.k) == mfe.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) kq7.w1(this.a).r4.M3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                if (((z || (a4 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !G1(this.a, dm3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g2 = ((int) kq7.w1(this.a).r4.M3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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

    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, qhe qheVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder X2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
            str = zfe.l(b2);
            user = b2;
        } else {
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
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
        linearLayout.addView(new hdb(getContext(), A1, user), tzg.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        qsd.X(textView, ord.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = qo6.K("Gift2TransferPriceText", (int) j2, ',', r1(), dm3.s(j));
            } else {
                a0 = qo6.a0(null, null, 2131749779, r1(), str);
            }
            X2 = an.X2(a0);
        }
        textView.setText(X2);
        linearLayout.addView(textView, tzg.t(-1, -2, 48, 24, 4, 24, 4));
        wmd wmdVar = new wmd(getContext(), this.K0);
        W0(wmdVar, sgb.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(wmdVar, sgb.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(wmdVar, sgb.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            vk0.h();
            wmdVar.g(qo6.M0(2131749251, null), w50.i("~", vk0.f(A1.value_currency, vk0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(wmdVar, tzg.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = wib.b1(qo6.a0(null, null, 2131749786, Integer.valueOf((int) j2)));
        } else {
            M0 = qo6.M0(2131749787, null);
        }
        alertDialog$Builder.j(M0, new s92(qheVar, (byte) 3));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.Y0 = z;
        dfVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !A1.crafted && !u98.p(A1)) {
            if (kq7.w1(this.a).r4.D0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                        return true;
                    }
                }
            }
            if (G1(this.a, dm3.n(A1.owner_id))) {
                vh7 vh7Var = this.E2;
                if (vh7Var != null) {
                    TLRPC.Message message = vh7Var.k;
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

    public final void c2(long j, qhe qheVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            vh7 vh7Var = this.E2;
            if (vh7Var != null && (message = vh7Var.k) != null) {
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
        b2(j, j2, null, true, qheVar);
    }

    public final boolean d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.d1():boolean");
    }

    public final void d2() {
        t4c t1;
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
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 == null && (t1 = t1()) != null) {
            vh7 vh7Var = this.E2;
            long j4 = this.R1;
            if (vh7Var != null) {
                TLRPC.MessageAction messageAction = vh7Var.k.action;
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
                        if (dm3.n(tL_messageActionStarGift.from_id) != this.E2.d1()) {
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
                textView.setText(qo6.M0(i, null));
            } else if (z2) {
                textView.setText(qo6.M0(2131750276, null));
            } else {
                textView.setText(qo6.M0(2131750277, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            wk2 wk2Var = this.t2;
            wk2Var.a(z5, false);
            if (this.s3 != null) {
                if (j3 > j || this.w3 != null) {
                    e2();
                    return;
                }
            } else {
                sgb.v(this.a, false).H(j2, new pab(this, (byte) 2));
            }
            if (j3 <= j && this.w3 == null) {
                this.v3 = true;
                ?? tLMethod = new TLMethod();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = kq7.w1(this.a).n1(j4);
                    tLMethod.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = wk2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                    tLMethod.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = nz0.u(this.K0, false);
                if (u != null) {
                    ?? tLObject = new TLObject();
                    tLMethod.theme_params = tLObject;
                    tLObject.data = u.toString();
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new dcb(this, (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.M3;
        ceb cebVar = this.Z1;
        boolean z = true;
        if (i == i3) {
            if (this.D2 == ((jgb) objArr[1])) {
                fdb fdbVar = cebVar.Q;
                if (fdbVar == null || !fdbVar.m0) {
                    G2();
                }
            }
        } else if (i == e38.i4) {
            cebVar.setInWallet((this.j3 == null && this.g3 == null && B2(A1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        su9 su9Var = this.X2;
        if (su9Var != null) {
            su9Var.b();
            this.X2 = null;
        }
        q51.h(this.c);
        sdb sdbVar = this.M2;
        if (sdbVar != null) {
            sdbVar.a();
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
            if (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || dm3.n(peer) != mfe.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = b98.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && kq7.w1(i).r4.D0.f)) {
                long n = dm3.n(A12.owner_id);
                if ((n == 0 || n != mfe.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.e2():void");
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.g3 != null || H1(A1) || E1(A1) || (u98.B(A1) && F1(this.a, dm3.n(A1.owner_id)))) {
                ft ftVar = kq7.w1(this.a).r4;
                if (ftVar.D0.f) {
                    if (ftVar.s.f || ftVar.t.f || H1(A1)) {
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
            obj.a = qo6.M0(2131749780, null);
            obj.b = true;
            obj.e = new zbb(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            b85 b85Var = new b85(context, i, false, hm0.a(i).b(), null, obj, this.K0);
            b85[] b85VarArr = {b85Var};
            b85Var.show();
        }
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.g2 && this.H2 && this.G2 != null && A1 != null && A1.resell_amount != null && z1() == mfe.h(this.a).e() && !D1(this.a, A1) && !H1(A1)) {
            return true;
        }
        return false;
    }

    public final void g2(ArrayList arrayList, int i, mn7 mn7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        kt2 kt2Var = new kt2(this, arrayList, i, mn7Var, (byte) 8);
        mn7 mn7Var2 = new mn7(this, tL_starGiftUnique, mn7Var, (byte) 14);
        int i2 = this.a;
        c F = c.F(i2);
        long e = mfe.h(i2).e();
        jbb jbbVar = new jbb(kt2Var, mn7Var2, (byte) 4);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(i2).n1(e);
        tLMethod.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new ng5(this, jbbVar, F, i2, e, tL_starGiftUnique, kt2Var, mn7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = qo6.M0(2131750144, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(qo6.M0(2131747370, null), new acb(this, A1, (byte) 1));
        }
        g19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void i1(long j, qoc qocVar, long j2, f31 f31Var, b85 b85Var) {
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
            f31Var.d();
            ebb ebbVar = new ebb(this, j2, f31Var, j, A1, I2, b85Var, z, r1);
            if (qocVar != null) {
                ebbVar.a(qocVar);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = kq7.w1(this.a).n1(j);
            tLMethod.slug = A1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new oc((byte) 0), new ex0(this, f31Var, b85Var, ebbVar, (byte) 15));
        }
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = dm3.q(kq7.w1(this.a).f2(dm3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return an.S2(qo6.a0(null, null, 2131749920, w50.i("@", q)), -1, 0, new fbb(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override
    public x51 j() {
        return new x51(this.m2, this.K0);
    }

    public final void j1(long j, qhe qheVar) {
        TLRPC.Message message;
        long n;
        long j2;
        t4c t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            } else {
                vh7 vh7Var = this.E2;
                if (vh7Var != null && (message = vh7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = dm3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                ?? tLMethod = new TLMethod();
                tLMethod.stargift = t1;
                tLMethod.to_id = kq7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new u27(this, qheVar, j, j3, (byte) 2));
                return;
            }
            sgb v = sgb.v(this.a, false);
            if (!v.e) {
                v.o(new ni9(this, v, j, qheVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = kq7.w1(this.a).n1(j);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = nz0.u(this.K0, false);
            if (u != null) {
                ?? tLObject = new TLObject();
                tLMethod2.theme_params = tLObject;
                tLObject.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new fm5(this, tL_inputInvoiceStarGiftTransfer, j, j3, qheVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return i2(starGift.released_by);
        }
        return null;
    }

    public final void k1() {
        t4c t1;
        long j;
        z71 z71Var = this.e2;
        if (!z71Var.U && (t1 = t1()) != null) {
            vh7 vh7Var = this.E2;
            String str = null;
            long j2 = 0;
            if (vh7Var != null) {
                TLRPC.MessageAction messageAction = vh7Var.k.action;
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
                z71Var.setLoading(true);
                wk2 wk2Var = this.t2;
                if (i > 0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.keep_original_details = wk2Var.a.q;
                    tLMethod.stargift = t1;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new x3b(this, t1, (byte) 4));
                    return;
                }
                int i2 = 0;
                sgb v = sgb.v(this.a, false);
                if (!v.e) {
                    v.o(new jbb(this, v, (byte) 2));
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.form_id = this.w3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = kq7.w1(this.a).n1(this.R1);
                    tLMethod2.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = wk2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                    tLMethod2.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<u5c> arrayList = this.w3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    u5c u5cVar = arrayList.get(i2);
                    i2++;
                    j2 += u5cVar.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new wv0(this, str, t1, j2, (byte) 6));
            }
        }
    }

    @Override
    public final void l0() {
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
    }

    public final void l2(defpackage.vh7 r54, defpackage.kgb r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.l2(vh7, kgb):void");
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            G(ord.b5);
            ceb cebVar = this.Z1;
            if (cebVar != null) {
                cebVar.l();
            }
            hr2 hr2Var = this.e3;
            if (hr2Var != null) {
                Drawable drawable = hr2Var.c;
                if (drawable instanceof deb) {
                    ((deb) drawable).d.setColor(ord.u0(ord.xi, this.K0));
                    z71 z71Var = this.e2;
                    if (z71Var != null) {
                        z71Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, kgb kgbVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        sdb sdbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = kgbVar;
        if (this.j3 == null && tL_starGiftUnique.resell_amount != null && !F1(this.a, dm3.n(tL_starGiftUnique.owner_id)) && !D1(this.a, tL_starGiftUnique) && !H1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.H2 = z;
        if (!this.N2 && (sdbVar = this.M2) != null && sdbVar.o && (tL_starGiftUnique2 = sdbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            sdbVar.a();
            this.M2 = null;
            ceb cebVar = this.Z1;
            cebVar.b.setAlpha(1.0f);
            cebVar.c.setAlpha(0.0f);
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
        pj6 pj6Var = this.b2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            pj6Var.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str3, (byte) 0), null), true, an.M(2.6666667f), an.M(0.66f)));
            pj6Var.setVisibility(0);
            qsd.X(pj6Var, ord.k5, this.K0);
        } else {
            f = 0.66f;
            pj6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        pj6 pj6Var2 = this.d2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            pj6Var2.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str3, (byte) 1), null), true, an.M(2.6666667f), an.M(f)));
            pj6Var2.setVisibility(0);
        } else {
            pj6Var2.setVisibility(8);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new jab(this, (byte) 17));
        }
        boolean g1 = g1();
        z71 z71Var = this.f2;
        if (z71Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != g1) {
            if (g1) {
                i = 0;
            }
            z71Var.setVisibility(i);
            mcb mcbVar = this.a2;
            int paddingLeft = mcbVar.getPaddingLeft();
            int paddingTop = mcbVar.getPaddingTop();
            int paddingRight = mcbVar.getPaddingRight();
            if (g1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            mcbVar.setPadding(paddingLeft, paddingTop, paddingRight, an.M(f2));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        G2();
    }

    public final void n2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r36, defpackage.kgb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.n2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, kgb):void");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.o2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.M3);
        e38.f(this.a).b(this, e38.i4);
    }

    @Override
    public final void onBackPressed() {
        ceb cebVar;
        fdb fdbVar;
        if (this.c3.c(4) && (cebVar = this.Z1) != null && (fdbVar = cebVar.Q) != null) {
            if (fdbVar.m0) {
                return;
            }
            if (fdbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.x2 && this.c3.b > 0 && !this.e2.U && !this.r3) {
            vh7 vh7Var = this.E2;
            if (vh7Var != null) {
                l2(vh7Var, null);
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
        e38.f(this.a).n(this, e38.M3);
        e38.f(this.a).n(this, e38.i4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        vh7 vh7Var = this.E2;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return dm3.n(peer2);
                    }
                    if (vh7Var.a4()) {
                        return vh7.E0(this.E2.k);
                    }
                    return mfe.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return dm3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return dm3.n(peer3);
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
                return dm3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.R1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
        if (tL_starGiftUnique != null) {
            return dm3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        hl resellAmount = tL_starGiftUnique.getResellAmount(il.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        il ilVar = il.b;
        CharSequence charSequence = null;
        z71 z71Var = this.e2;
        if (z) {
            z71Var.i(wib.B1(wib.d1(qo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(ilVar).d()), true), true), !this.f3, true);
            if (!u98.p(tL_starGiftUnique)) {
                charSequence = wib.b1(qo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            z71Var.g(charSequence, !this.f3);
            return;
        }
        z71Var.i(wib.b1(qo6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        hl resellAmount2 = tL_starGiftUnique.getResellAmount(ilVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && u98.g(this.a, tL_starGiftUnique, z1())) {
            charSequence = wib.B1(wib.d1(qo6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        z71Var.g(charSequence, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        vh7 vh7Var = this.E2;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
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
        ceb cebVar = this.Z1;
        cebVar.S = true;
        mcb mcbVar = this.a2;
        mcbVar.setPadding(mcbVar.getPaddingLeft(), an.M(18.0f), mcbVar.getPaddingRight(), mcbVar.getPaddingBottom());
        wmd wmdVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wmdVar.getLayoutParams();
        marginLayoutParams.bottomMargin = an.M(9.33f);
        wmdVar.setLayoutParams(marginLayoutParams);
        cebVar.d[0].setOnClickListener(new xbb(this, (byte) 4));
        pj6 pj6Var = cebVar.H[0];
        if (pj6Var != null) {
            pj6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return qz6.l(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = mfe.h(this.a).e();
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
        l85 l85Var;
        l85 l85Var2;
        l85 l85Var3;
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
            kgb kgbVar = this.D2;
            if (kgbVar != null && i2 >= 0 && i2 < kgbVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    l85Var = this.X1;
                } else {
                    l85Var = this.W1;
                }
                if (l85Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            l85Var3 = this.X1;
                        } else {
                            l85Var3 = this.W1;
                        }
                        if (l1(l85Var3.C2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            l85Var2 = this.X1;
                        } else {
                            l85Var2 = this.W1;
                        }
                        if (m1(l85Var2.G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                l85 l85Var4 = new l85(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    l85Var4.q2();
                }
                qt9 qt9Var = this.Q2;
                if (qt9Var != null) {
                    l85Var4.Q2 = qt9Var;
                }
                if (this.g2) {
                    l85Var4.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    l85Var4.n2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    l85Var4.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                an.F2(l85Var4.b);
                if (z) {
                    this.X1 = l85Var4;
                } else {
                    this.W1 = l85Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        vh7 vh7Var;
        TLRPC.Message message;
        String str;
        if (kq7.w1(this.a).B2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ui8((a38) this, (Object) nftitem, str, (byte) 21));
        }
        if (this.F2 != null && this.G2 == null) {
            df dfVar = new df(3, null, getContext());
            dfVar.r(500L);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new x3b(this, dfVar, (byte) 2));
        } else if (this.C2 == null && (vh7Var = this.E2) != null && (message = vh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        df dfVar2 = new df(3, null, getContext());
                        dfVar2.r(500L);
                        c7d c7dVar = new c7d();
                        c7dVar.id.add(kq7.l1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(c7dVar, new ui8(this, tL_messageActionStarGift, dfVar2, (byte) 20));
                        return;
                    } else if (t1() != null) {
                        df dfVar3 = new df(3, null, getContext());
                        dfVar3.r(500L);
                        sgb.v(this.a, false).J(t1(), new pu9(this, dfVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final t4c t1() {
        TLRPC.Message message;
        long E0;
        TLRPC.Message message2;
        long E02;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            ?? tLObject = new TLObject();
            tLObject.peer = kq7.w1(this.a).n1(j);
            vh7 vh7Var = this.E2;
            if (vh7Var != null && (message3 = vh7Var.k) != null) {
                TLRPC.MessageAction messageAction = message3.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    if ((tL_messageActionStarGift.flags & 4096) == 0) {
                        return null;
                    }
                    tLObject.saved_id = tL_messageActionStarGift.saved_id;
                    return tLObject;
                } else if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return null;
                } else {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                        return null;
                    }
                    tLObject.saved_id = tL_messageActionStarGiftUnique.saved_id;
                    return tLObject;
                }
            }
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                if ((savedStarGift.flags & 2048) == 0) {
                    return null;
                }
                tLObject.saved_id = savedStarGift.saved_id;
                return tLObject;
            } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
                ?? tLObject2 = new TLObject();
                tLObject2.slug = this.F2;
                return tLObject2;
            } else {
                return tLObject;
            }
        }
        vh7 vh7Var2 = this.E2;
        if (vh7Var2 != null && (message2 = vh7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                ?? tLObject3 = new TLObject();
                kq7 w1 = kq7.w1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    E02 = dm3.n(peer);
                } else {
                    E02 = vh7.E0(this.E2.k);
                }
                tLObject3.peer = w1.n1(E02);
                tLObject3.saved_id = tL_messageActionStarGift2.saved_id;
                return tLObject3;
            }
        }
        if (vh7Var2 != null && (message = vh7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                ?? tLObject4 = new TLObject();
                kq7 w12 = kq7.w1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    E0 = dm3.n(peer2);
                } else {
                    E0 = vh7.E0(this.E2.k);
                }
                tLObject4.peer = w12.n1(E0);
                tLObject4.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tLObject4;
            }
        }
        ?? tLObject5 = new TLObject();
        vh7 vh7Var3 = this.E2;
        if (vh7Var3 != null) {
            TLRPC.Message message4 = vh7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tLObject5.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tLObject5;
                }
            }
            tLObject5.msg_id = vh7Var3.i1();
            return tLObject5;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.C2;
        if (savedStarGift2 != null) {
            tLObject5.msg_id = savedStarGift2.msg_id;
            return tLObject5;
        } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
            ?? tLObject6 = new TLObject();
            tLObject6.slug = this.F2;
            return tLObject6;
        } else {
            return tLObject5;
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
        long n = dm3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(qo6.a0(null, null, 2131749699, qz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131749701, null));
        if (n == mfe.h(this.a).e() && !mfe.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            hr2 hr2Var = this.Y2;
            if (hr2Var == null) {
                hr2Var = new hr2(2131232258, 0);
                this.Y2 = hr2Var;
            }
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z71 z71Var = this.e2;
        z71Var.i(spannableStringBuilder, true, true);
        z71Var.g(null, true);
        z71Var.setOnClickListener(new jab(this, (byte) 13));
        this.Z1.setWearPreview(kq7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    @Override
    public final void u0(int i) {
        super.u0(i);
        an.t3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if ((q1 instanceof TL_stars.TL_starGiftUnique) && q1.slug != null) {
            return kq7.w1(this.a).S2 + "/nft/" + q1.slug;
        }
        return null;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new ua3(), getContext());
        String M0 = qo6.M0(2131749618, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.M0(2131749620, null));
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        kgb kgbVar = this.D2;
        if (kgbVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                indexOf = kgbVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    indexOf = kgbVar.indexOf(tL_starGiftUnique);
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
        t4c t1 = t1();
        if (t1 != null && A1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = t1;
            ?? tLMethod = new TLMethod();
            tLMethod.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = nz0.u(this.K0, false);
            if (u != null) {
                ?? tLObject = new TLObject();
                tLMethod.theme_params = tLObject;
                tLObject.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new rw0(this, charSequence, A1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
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
            kgb kgbVar = this.D2;
            if (kgbVar != null && i2 >= 0 && i2 < kgbVar.e()) {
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
        new o75(this.a, dm3.n(A1.owner_id), new mab(this, (byte) 6), this.K0, context, A1).show();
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
            kgb kgbVar = this.D2;
            if (kgbVar != null && i2 >= 0 && i2 < kgbVar.e()) {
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
        w71 w71Var;
        float primaryHorizontal;
        int i;
        ns5 ns5Var = this.C3;
        if ((ns5Var == null || !ns5Var.c0 || this.D3 != view) && view != null) {
            if (z) {
                if (view instanceof i5b) {
                    i5b i5bVar = (i5b) view;
                    primaryHorizontal = (i5bVar.getRightDrawableWidth() / 2.0f) + i5bVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof i5b) {
                    layout = ((i5b) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        w71[] w71VarArr = (w71[]) spanned.getSpans(0, spanned.length(), w71.class);
                        if (w71VarArr != null && w71VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(w71VarArr[w71VarArr.length - 1])) + view.getPaddingLeft() + (w71Var.a() / 2.0f);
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
            qcb qcbVar = this.S1;
            qcbVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            ns5 ns5Var2 = this.C3;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
                this.C3 = null;
            }
            ns5 ns5Var3 = new ns5(getContext(), 3);
            ns5Var3.r(!z);
            ns5Var3.v(charSequence);
            ns5Var3.q(0.0f, (iArr2[0] + primaryHorizontal) - (an.M(16.0f) + this.v0));
            float M = (iArr2[1] - an.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            ns5Var3.setTranslationY(M + an.M(i + 4.33f));
            ns5Var3.d = 3000L;
            ns5Var3.setPadding(an.M(16.0f) + this.v0, 0, an.M(16.0f) + this.v0, 0);
            ns5Var3.u0 = new oi(ns5Var3, (byte) 8);
            ns5Var3.y();
            qcbVar.addView(ns5Var3, tzg.c(100.0f, -1));
            this.C3 = ns5Var3;
            this.D3 = view;
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new z98(this.a, dm3.n(A1.owner_id), new mab(this, (byte) 3), this.K0, context, A1).show();
    }

    @Override
    public final boolean z() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final long z1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return mfe.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(64.0f);
        int i4 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i4, this.K0));
        msd M2 = qsd.M(i4);
        krd krdVar = this.K0;
        frameLayout.setBackground(I);
        qsd.j(frameLayout, I, M2, null, krdVar);
        j.addView(frameLayout, tzg.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624304, 42, 42, null);
        frameLayout.addView((View) imageView, tzg.r(64, 64, 17));
        imageView.d();
        TextView b = c9h.b(context, 20.0f, ord.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749871;
        } else {
            i2 = 2131749777;
        }
        b.setText(qo6.M0(i2, null));
        j.addView(b, tzg.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = c9h.b(context, 14.0f, ord.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749872;
        } else {
            i3 = 2131749778;
        }
        b2.setText(qo6.a0(null, null, i3, qo6.c0(Math.max(10, i))));
        j.addView(b2, tzg.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
