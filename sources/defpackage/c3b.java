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
import java.util.Locale;
import java.util.Set;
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
public class c3b extends d01 implements uv7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final l1b A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public dmc C2;
    public ym5 C3;
    public g5b D2;
    public View D3;
    public xa7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public o2b M2;
    public boolean N2;
    public n1b O2;
    public boolean P2;
    public mk9 Q2;
    public final long R1;
    public final int[] R2;
    public final o1b S1;
    public vc S2;
    public final k1b T1;
    public int T2;
    public final lo4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public j45 W1;
    public final HashSet W2;
    public j45 X1;
    public ml9 X2;
    public final m1b Y1;
    public so2 Y2;
    public final y2b Z1;
    public boolean Z2;
    public final l1b a2;
    public c1b a3;
    public final kd6 b2;
    public Float b3;
    public final nee c2;
    public e2b c3;
    public final kd6 d2;
    public ValueAnimator d3;
    public final v61 e2;
    public so2 e3;
    public final v61 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public z35 h2;
    public knf h3;
    public final FrameLayout i2;
    public lnf i3;
    public final kd6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public a3b n2;
    public View n3;
    public boolean o2;
    public h29 o3;
    public final l1b p2;
    public boolean p3;
    public final cc[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final ji2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final ji2 w2;
    public yed w3;
    public boolean x2;
    public final so2[] x3;
    public final l1b y2;
    public final lza y3;
    public final TextView z2;
    public int z3;

    public c3b(Context context, int i, long j, wie wieVar, View view) {
        super(context, (e) null, false, false, wieVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new e2b(0, 0);
        this.f3 = true;
        this.x3 = new so2[1];
        this.y3 = new lza(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, nm.M(82.0f) / (nm.q.y + nm.m));
        this.w = true;
        this.b = new j1b((byte) 0, context, this);
        o1b o1bVar = new o1b(this, context);
        this.S1 = o1bVar;
        k1b k1bVar = new k1b(this, context);
        this.T1 = k1bVar;
        k1bVar.setAdapter(new ap0((byte) 8, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = aje.b5;
        cke.h(i2, wieVar, view2);
        FrameLayout.LayoutParams e = nqh.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(k1bVar, nqh.e(-1, -1, 119));
        F(i2);
        nm.F2(this.m1);
        o1bVar.addView(this.m1, nqh.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        l1b l1bVar = new l1b(this, context, (byte) 0);
        this.a2 = l1bVar;
        l1bVar.setOrientation(1);
        l1bVar.setPadding(nm.M(14.0f) + this.v0, nm.M(16.0f), nm.M(14.0f) + this.v0, nm.M(68.0f));
        o1bVar.addView(l1bVar, nqh.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        du2.t(textView, 1, 40.0f);
        int i4 = aje.xi;
        cke.X(textView, i4, wieVar);
        linearLayout.addView(textView, nqh.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.t6, wieVar);
        linearLayout.addView(textView2, nqh.t(-1, 20, 1, 0, 3, 0, 0));
        l1bVar.addView(linearLayout, nqh.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        kd6 kd6Var = new kd6(context, wieVar);
        this.b2 = kd6Var;
        int i5 = aje.k5;
        cke.X(kd6Var, i5, wieVar);
        kd6Var.setTextSize(1, 12.0f);
        kd6Var.setGravity(17);
        kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setDisablePaddingsOffsetY(true);
        l1bVar.addView(kd6Var, nqh.t(-2, -2, 1, 4, -2, 4, 16));
        kd6Var.setVisibility(8);
        nee neeVar = new nee(context, wieVar);
        this.c2 = neeVar;
        l1bVar.addView(neeVar, nqh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        kd6 kd6Var2 = new kd6(context, wieVar);
        this.d2 = kd6Var2;
        cke.X(kd6Var2, i5, wieVar);
        kd6Var2.setTextSize(1, 12.0f);
        kd6Var2.setGravity(17);
        kd6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        cke.G(kd6Var2, i4, wieVar);
        kd6Var2.setDisablePaddingsOffsetY(true);
        kd6Var2.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        l1bVar.addView(kd6Var2, nqh.t(-2, -2, 1, 4, 2, 4, 8));
        kd6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = aje.c6;
        wu9 W = aje.W(aje.u0(i6, wieVar), 21, 21);
        yje M = cke.M(i6);
        linearLayout2.setBackground(W);
        cke.j(linearLayout2, W, null, M, wieVar);
        ji2 ji2Var = new ji2(24, wieVar, context);
        this.w2 = ji2Var;
        int i7 = aje.b7;
        int i8 = aje.d7;
        int i9 = aje.e7;
        ji2Var.b(i7, i8, i9);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = aje.d5;
        cke.X(textView3, i10, wieVar);
        du2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        l1bVar.addView(linearLayout2, nqh.t(-2, -2, 1, 0, -4, 0, 4));
        cxh.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new hza(this, (byte) 27));
        linearLayout2.setVisibility(8);
        l1b l1bVar2 = new l1b(this, context, (byte) 1);
        this.p2 = l1bVar2;
        l1bVar2.setOrientation(1);
        l1bVar2.setPadding(nm.M(4.0f) + this.v0, nm.M(24.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        o1bVar.addView(l1bVar2, nqh.e(-1, -1, 55));
        this.q2 = r8;
        cc ccVar = new cc(wieVar, context, false);
        ccVar.a(2131231834, ki6.M0(2131749731, null), ki6.M0(2131749234, null));
        l1bVar2.addView(r8[0], nqh.o(-1, -2));
        cc ccVar2 = new cc(wieVar, context, false);
        ccVar2.a(2131231830, ki6.M0(2131749725, null), ki6.M0(2131749232, null));
        l1bVar2.addView(r8[1], nqh.o(-1, -2));
        cc ccVar3 = new cc(wieVar, context, false);
        cc[] ccVarArr = {ccVar, ccVar2, ccVar3};
        ccVar3.a(2131231937, ki6.M0(2131749229, null), ki6.M0(2131749230, null));
        l1bVar2.addView(ccVarArr[2], nqh.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = aje.X6;
        cke.h(i11, wieVar, view3);
        l1bVar2.addView(view3, nqh.n(1.0f / nm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout3.setOrientation(0);
        wu9 W2 = aje.W(aje.u0(i6, wieVar), 6, 6);
        yje M2 = cke.M(i6);
        linearLayout3.setBackground(W2);
        cke.j(linearLayout3, W2, null, M2, wieVar);
        ji2 ji2Var2 = new ji2(24, wieVar, context);
        this.t2 = ji2Var2;
        ji2Var2.b(i7, i8, i9);
        ji2Var2.setDrawUnchecked(true);
        ji2Var2.a(false, false);
        ji2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ji2Var2, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        cke.X(textView4, i10, wieVar);
        du2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        l1bVar2.addView(linearLayout3, nqh.t(-2, -2, 1, 0, 0, 0, 4));
        cxh.b(linearLayout3, 0.025f, 1.5f);
        l1b l1bVar3 = new l1b(this, context, (byte) 2);
        this.y2 = l1bVar3;
        l1bVar3.setOrientation(1);
        l1bVar3.setPadding(nm.M(4.0f) + this.v0, nm.M(20.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        o1bVar.addView(l1bVar3, nqh.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        cke.X(textView5, i10, wieVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(nm.o());
        l1bVar3.addView(textView5, nqh.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        cke.X(textView6, i10, wieVar);
        textView6.setTextSize(1, 14.0f);
        g59.p(textView6, 17, null, 2131749700);
        l1bVar3.addView(textView6, nqh.t(-1, -2, 7, 20, 6, 20, 24));
        cc ccVar4 = new cc(wieVar, context, false);
        ccVar4.a(2131231834, ki6.M0(2131749706, null), ki6.M0(2131749707, null));
        l1bVar3.addView(r6[0], nqh.o(-1, -2));
        cc ccVar5 = new cc(wieVar, context, false);
        ccVar5.a(2131231812, ki6.M0(2131749704, null), ki6.M0(2131749705, null));
        l1bVar3.addView(r6[1], nqh.o(-1, -2));
        cc ccVar6 = new cc(wieVar, context, false);
        cc[] ccVarArr2 = {ccVar4, ccVar5, ccVar6};
        ccVar6.a(2131231924, ki6.M0(2131749702, null), ki6.M0(2131749703, null));
        l1bVar3.addView(ccVarArr2[2], nqh.o(-1, -2));
        l1b l1bVar4 = new l1b(this, context, (byte) 3);
        this.A2 = l1bVar4;
        l1bVar4.setOrientation(1);
        l1bVar4.setPadding(nm.M(4.0f) + this.v0, nm.M(10.0f), nm.M(4.0f) + this.v0, nm.M(92.0f));
        o1bVar.addView(l1bVar4, nqh.e(-1, -1, 55));
        cc ccVar7 = new cc(wieVar, context, false);
        ccVar7.a(2131231834, ki6.M0(2131749651, null), ki6.M0(2131749652, null));
        l1bVar4.addView(r7[0], nqh.o(-1, -2));
        cc ccVar8 = new cc(wieVar, context, false);
        ccVar8.a(2131231886, ki6.M0(2131749649, null), ki6.M0(2131749650, null));
        l1bVar4.addView(r7[1], nqh.o(-1, -2));
        cc ccVar9 = new cc(wieVar, context, false);
        cc[] ccVarArr3 = {ccVar7, ccVar8, ccVar9};
        ccVar9.a(2131231808, ki6.M0(2131749647, null), ki6.M0(2131749648, null));
        l1bVar4.addView(ccVarArr3[2], nqh.o(-1, -2));
        l1bVar.setAlpha(1.0f);
        l1bVar2.setAlpha(0.0f);
        l1bVar3.setAlpha(0.0f);
        l1bVar4.setAlpha(0.0f);
        y2b y2bVar = new y2b(context, wieVar, new lza(this, (byte) 16), new hza(this, (byte) 28), new hza(this, (byte) 29), new v0b(this, (byte) 0), new v0b(this, (byte) 1), new v0b(this, (byte) 2), new v0b(this, (byte) 3), new v0b(this, (byte) 4));
        this.Z1 = y2bVar;
        y2bVar.Q.c.setOnClickListener(new hza(this, (byte) 24));
        int i12 = this.v0;
        y2bVar.setPadding(i12, 0, i12, 0);
        o1bVar.addView(y2bVar, nqh.e(-1, -2, 55));
        lt ltVar = this.l1;
        this.I1 = true;
        ltVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        cke.h(i2, wieVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        cke.h(i11, wieVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, nqh.a(-1.0f, 1.0f / nm.p, 55));
        v61 h = emb.h(24, wieVar, context, true);
        this.e2 = h;
        h.i(ki6.M0(2131747396, null), false, true);
        h.g(null, false);
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = nm.M(14.0f) + this.v0;
        d.rightMargin = nm.M(14.0f) + this.v0;
        frameLayout.addView(h, d);
        o1bVar.addView(frameLayout, nqh.e(-1, 72, 87));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setRoundRadius(24);
        v61Var.e();
        this.f2 = v61Var;
        v61Var.i(ki6.M0(2131749601, null), false, true);
        v61Var.setVisibility(8);
        v61Var.setOnClickListener(new hza(this, (byte) 25));
        FrameLayout.LayoutParams d2 = nqh.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(v61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        cke.h(i2, wieVar, frameLayout2);
        kd6 kd6Var3 = new kd6(context, null);
        this.j2 = kd6Var3;
        kd6Var3.setTextSize(1, 12.0f);
        cke.X(kd6Var3, i4, wieVar);
        cke.G(kd6Var3, i4, wieVar);
        kd6Var3.setGravity(17);
        frameLayout2.addView(kd6Var3, nqh.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        o1bVar.addView(frameLayout2, nqh.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new hsa(this, (byte) 3));
        linearLayout3.setOnClickListener(new hza(this, (byte) 26));
        lo4 lo4Var = new lo4(context);
        this.U1 = lo4Var;
        o1bVar.addView(lo4Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        o1bVar.addView(frameLayout3, nqh.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        nm.F2(this.n1);
        o1bVar.addView(this.n1, nqh.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        m1b m1bVar = new m1b(context);
        this.Y1 = m1bVar;
        o1bVar.addView(m1bVar, nqh.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        nm.o2(new mo9(m1bVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!d28.p(starGift)) {
            return false;
        }
        ss ssVar = gj7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !ssVar.s.f;
    }

    public static boolean F1(int i, long j) {
        if (j >= 0) {
            if (b6f.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return pe2.w(5, gj7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (b6f.h(i).e() != j) {
                return false;
            }
            return true;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !O0.creator) {
            return false;
        }
        return true;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        cic cicVar = tL_starGiftUnique.owner_id;
        if (cicVar == null) {
            cicVar = tL_starGiftUnique.host_id;
        }
        long n = fj3.n(cicVar);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(nee neeVar, String str, String str2, float f, float f2, wie wieVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return neeVar.g(str, str2, null, null);
        }
        float M = nm.M(f);
        TextView f1bVar = new f1b(neeVar.getContext(), M);
        f1bVar.setTypeface(nm.r1("fonts/rmono.ttf"));
        int i = 0;
        f1bVar.setTextSize(0, M);
        f1bVar.setLineSpacing(nm.O(f2), 1.0f);
        cke.X(f1bVar, aje.A6, wieVar);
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
                spannableStringBuilder.setSpan(new at4(aje.s6, wieVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        f1bVar.setText(spannableStringBuilder);
        return neeVar.d(f1bVar, str);
    }

    public static void X0(nee neeVar, fpc fpcVar) {
        String M0;
        if (fpcVar instanceof tpc) {
            M0 = ki6.M0(2131750267, null);
        } else if (fpcVar instanceof xpc) {
            M0 = ki6.M0(2131750260, null);
        } else if (fpcVar instanceof rpc) {
            M0 = ki6.M0(2131750268, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        neeVar.f(str, fpcVar.name, y1(fpcVar.rarity, numArr), null, numArr[0]);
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
        spannableString.setSpan(new so2(2131231186, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new so2(2131231170, 0), 0, spannableString2.length(), 33);
        nm.N2(spannableStringBuilder, spannableString, "👌");
        nm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean l1(dmc dmcVar, dmc dmcVar2) {
        if (dmcVar != dmcVar2) {
            if (dmcVar != null) {
                TL_stars.StarGift starGift = dmcVar.gift;
                TL_stars.StarGift starGift2 = dmcVar2.gift;
                if (starGift != starGift2) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) {
                        if (starGift.id == starGift2.id) {
                            return true;
                        }
                        return false;
                    } else if ((starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && dmcVar.date == dmcVar2.date) {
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
        ki6 D0 = ki6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return ki6.a0(null, null, 2131742129, r0.format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ss6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return ki6.M0(2131750070, null);
        }
    }

    public static String y1(lpc lpcVar, Integer[] numArr) {
        if (lpcVar instanceof qpc) {
            numArr[0] = -12539616;
            return ki6.M0(2131749308, null);
        } else if (lpcVar instanceof ppc) {
            numArr[0] = -15619394;
            return ki6.M0(2131749309, null);
        } else if (lpcVar instanceof npc) {
            numArr[0] = -6988581;
            return ki6.M0(2131749311, null);
        } else if (lpcVar instanceof opc) {
            numArr[0] = -4229632;
            return ki6.M0(2131749310, null);
        } else if (lpcVar instanceof mpc) {
            int i = ((mpc) lpcVar).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return dc.R0(i);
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
        if (!d28.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = ki6.M0(2131749784, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(ki6.M0(2131750312, null), new b0b(this, (byte) 2));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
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
        if (vs8.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !d28.p(tL_starGiftUnique)) {
            c F = c.F(this.a);
            if (c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        vc vcVar = new vc(this, (byte) 18);
        this.S2 = vcVar;
        return vcVar;
    }

    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, kc5 kc5Var) {
        TLMethod<?> tLMethod;
        f7c t1 = t1();
        if (t1 == null) {
            if (kc5Var != null) {
                kc5Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ik1(this, kc5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ze zeVar, d21 d21Var, Runnable runnable) {
        d21Var.d();
        b6f h = b6f.h(this.a);
        p4d p4dVar = h.y;
        if (p4dVar != null && p4dVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        p4d p4dVar2 = h.y;
        if (p4dVar2 == null) {
            Z1(z, d21Var, runnable);
        } else {
            C1(p4dVar2.tmp_password, null, z, new kc5(this, z, d21Var, runnable, zeVar));
        }
    }

    public final void D2(int r13, boolean r14, defpackage.dc8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.D2(int, boolean, dc8):void");
    }

    @Override
    public final int E0() {
        return nm.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                cic cicVar = tL_starGiftUnique.host_id;
                if (cicVar == null || fj3.n(cicVar) != b6f.h(this.a).e()) {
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
        c3b c3bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        gj7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        v61 v61Var = this.e2;
        if (I12) {
            gj7.w1(this.a).B5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            c3bVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!b6f.h(this.a).p()) {
                    n41 P = i().P(2131624228, nm.S2(ki6.M0(2131750303, null), -1, 2, new lza(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                gj7 w1 = gj7.w1(this.a);
                v61Var.setLoading(true);
                gj7.w1(this.a).I0().a(p1, new wze(this, w1, p1, (byte) 8));
                return;
            }
            c3bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            gj7.w1(c3bVar.a).B5(c3bVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        y69 y69Var = c3bVar.Z1.M[1];
        if (!I1) {
            i = 2131231108;
            i2 = 2131750302;
        } else {
            i = 2131231109;
            i2 = 2131750305;
        }
        y69Var.a(i, ki6.M0(i2, null), true);
        if (c3bVar.x2) {
            c3bVar.dismiss();
            return;
        }
        dc8 dc8Var = new dc8(c3bVar, z2, (byte) 14);
        if (c3bVar.c3.c(0)) {
            dc8Var.run();
        } else {
            c3bVar.D2(0, true, dc8Var);
        }
        v61Var.i(ki6.M0(2131747396, null), !c3bVar.f3, true);
        v61Var.g(null, !c3bVar.f3);
        v61Var.setOnClickListener(new hza(c3bVar, (byte) 16));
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
        k1b k1bVar = this.T1;
        k1bVar.setPosition(B1 ? 1 : 0);
        k1bVar.D(false);
        if (this.D2 != null && !B1(true) && this.D2.e() < this.D2.c()) {
            this.D2.a();
        }
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (vs8.B(tL_starGiftUnique) && d28.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.g3 == null) {
                cic cicVar = tL_starGiftUnique.host_id;
                if (cicVar == null || fj3.n(cicVar) != b6f.h(this.a).e()) {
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

    public final void J1(jgd jgdVar) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) jgdVar.gift;
        this.G2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(ze zeVar, xa7 xa7Var) {
        zeVar.dismiss();
        this.J2 = true;
        l2(xa7Var, null);
        super.show();
    }

    public final void L1(ze zeVar, dmc dmcVar) {
        if (dmcVar != null) {
            zeVar.dismiss();
            this.L2 = true;
            m2(dmcVar, null);
            super.show();
            return;
        }
        zeVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            n41 Q = u41.b0(T).Q(2131624012, 36, ki6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        vk vkVar;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!this.e2.U && A1 != null && !D1(this.a, A1) && !H1(A1)) {
            if (d28.p(A1) && !gj7.w1(this.a).r4.C0.f) {
                e T = LaunchActivity.T();
                dismiss();
                if (T != null) {
                    T.presentFragment(new ade());
                }
            } else if (d28.p(A1)) {
                if (this.G2 != null && this.H2 && j != b6f.h(this.a).e()) {
                    f35 f35Var = new f35(getContext(), this.K0, A1, j);
                    f35Var.E1 = new ip1(this, f35Var, A1, j, (byte) 9);
                    f35Var.show();
                    return;
                }
                a1(A1, j, null, true, null);
            } else {
                if (A1.resale_ton_only) {
                    vkVar = vk.b;
                } else {
                    vkVar = vk.a;
                }
                vk vkVar2 = vkVar;
                if (this.G2 != null && this.H2 && j != b6f.h(this.a).e()) {
                    f35 f35Var2 = new f35(getContext(), this.K0, A1, j);
                    f35Var2.E1 = new aq1(this, f35Var2, A1, j, vkVar2, (byte) 3);
                    f35Var2.show();
                    return;
                }
                this.e2.setLoading(true);
                o5b.u(this.a, vkVar2).E(A1, j, null, true, new uza(this, null, vkVar2, A1, j, null, true));
            }
        }
    }

    public final void N1() {
        c1b c1bVar = this.a3;
        if (c1bVar != null && !c1bVar.L) {
            c1bVar.dismiss();
        }
        String u1 = u1();
        c1b c1bVar2 = new c1b(this, getContext(), u1, u1, this.K0);
        this.a3 = c1bVar2;
        c1bVar2.m2 = new ph8(this, (byte) 21);
        c1bVar2.show();
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.O1():void");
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
            u41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new jza(this, twoStepVerificationActivity, z, (byte) 0), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                d28.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                emb.w(null, 2131750605, u41.Y(), null);
            } else {
                u41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = ki6.M0(2131749766, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = aje.d5;
            cke.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(nm.X2(ki6.M0(2131749770, null)));
            linearLayout.addView(textView, nqh.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231633);
            if (ki6.a0) {
                i2 = nm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = nm.M(9.0f);
            if (ki6.a0) {
                M = 0;
            } else {
                M = nm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            cke.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (ki6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(nm.X2(ki6.M0(2131749769, null)));
            if (ki6.a0) {
                linearLayout2.addView(textView2, nqh.o(-1, -2));
                linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, nqh.o(-2, -2));
                linearLayout2.addView(textView2, nqh.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231633);
            if (ki6.a0) {
                i4 = nm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = nm.M(9.0f);
            if (ki6.a0) {
                M2 = 0;
            } else {
                M2 = nm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            cke.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            cke.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (ki6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(nm.X2(ki6.M0(2131749768, null)));
            if (ki6.a0) {
                linearLayout3.addView(textView3, nqh.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, nqh.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, nqh.o(-2, -2));
                linearLayout3.addView(textView3, nqh.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(ki6.M0(2131749765, null), new t6a(this, (byte) 18));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                cke.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (ki6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                g59.p(textView4, i7 | 48, null, 2131749767);
                linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(ki6.M0(2131747396, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(zeVar);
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
        if (d28.B(A1)) {
            if (f1()) {
                V1();
                return;
            } else {
                d28.v(getContext(), this.a, this.K0, i(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                return;
            }
        }
        s7b.r1(getContext(), this.a, A1, new z0b(this, A1, (byte) 2), this.K0);
    }

    public final void R1() {
        int i;
        CharSequence V;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        TL_wallet.nftItem nftitem;
        String str5;
        knf knfVar = this.h3;
        if (knfVar != null) {
            i = ((e) knfVar.c).currentAccount;
            if (!hqf.G(i, knfVar.a.slug)) {
                knf knfVar2 = this.h3;
                hqf hqfVar = knfVar2.c.s0;
                if (hqfVar == null || (nftitem = knfVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(hqfVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    u41 i3 = i();
                    wie wieVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList = new ArrayList((Set) gj7.w1(i2).r4.F0.g);
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    boolean z = 0;
                    int i4 = 0;
                    while (i4 < size) {
                        int i5 = i4 + 1;
                        String str6 = (String) arrayList.get(i4);
                        String str7 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str6.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (A1 != null && (str4 = A1.title) != null && lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            str = A1.title;
                            j = A1.gift_id;
                            tL_starGiftUnique = A1;
                        } else {
                            o5b v = o5b.v(i2, z);
                            v.U();
                            ArrayList arrayList3 = v.H;
                            int size2 = arrayList3.size();
                            int i6 = z;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj = arrayList3.get(i6);
                                    int i7 = i6 + 1;
                                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                                    tL_starGiftUnique = A1;
                                    if (starGift != null && (str3 = starGift.title) != null) {
                                        str2 = str7;
                                        if (lowerCase.equals(str3.replaceAll(str7, "").toLowerCase(Locale.ROOT))) {
                                            str = starGift.title;
                                            j = starGift.id;
                                            break;
                                        }
                                    } else {
                                        str2 = str7;
                                    }
                                    A1 = tL_starGiftUnique;
                                    str7 = str2;
                                    i6 = i7;
                                } else {
                                    tL_starGiftUnique = A1;
                                    j = 0;
                                    str = null;
                                    break;
                                }
                            }
                        }
                        if (str == null) {
                            str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                        }
                        String str8 = str;
                        SpannableString spannableString = new SpannableString(str8);
                        spannableString.setSpan(new e1b(new boolean[1], i2, context, wieVar, j, str8, str6), 0, spannableString.length(), 33);
                        arrayList2.add(spannableString);
                        z = 0;
                        i4 = i5;
                        A1 = tL_starGiftUnique;
                    }
                    int i8 = z;
                    if (arrayList2.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i8] = arrayList2.get(i8);
                        V = ki6.V(null, null, 2131742549, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i9 = 0;
                        for (int i10 = 1; i9 < arrayList2.size() - i10; i10 = 1) {
                            if (i9 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i9));
                            i9++;
                        }
                        V = ki6.V(null, null, 2131742550, spannableStringBuilder, h50.g(1, arrayList2));
                    }
                    n41 M = i3.M(context.getResources().getDrawable(2131231100).mutate(), V);
                    s31 s31Var = M.e;
                    if (s31Var instanceof u31) {
                        TextView textView = ((u31) s31Var).b;
                        textView.setMaxLines(Integer.MAX_VALUE);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            knf knfVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(knfVar3);
            nm.i3(new zya(knfVar3, (byte) 1), 250L);
        }
    }

    public final void S1() {
        if (b6f.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
            E2(false);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        cic cicVar = A1.owner_id;
        if (cicVar == null) {
            cicVar = A1.host_id;
        }
        long n = fj3.n(cicVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(ki6.a0(null, null, 2131749699, ss6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749701, null));
        if (!b6f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            so2 so2Var = this.Y2;
            if (so2Var == null) {
                so2Var = new so2(2131232258, 0);
                this.Y2 = so2Var;
            }
            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        v61 v61Var = this.e2;
        v61Var.i(spannableStringBuilder, true, true);
        v61Var.g(null, true);
        v61Var.setOnClickListener(new hza(this, (byte) 13));
        this.Z1.setWearPreview(gj7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        xa7 xa7Var = this.E2;
        int i2 = 0;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message != null) {
                ibc ibcVar = message.action;
                if (ibcVar instanceof gec) {
                    i = ((gec) ibcVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                i = dmcVar.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = ki6.M0(2131749643, null);
            alertDialog$Builder.a.X = ki6.a0(null, null, 2131749644, ki6.x(i, true));
            h50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !gj7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = ki6.M0(2131749658, null);
            alertDialog$Builder2.a.X = ki6.M0(2131749659, null);
            h50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                b2b b2bVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    b2bVar.getClass();
                } else {
                    while (true) {
                        z1b[] z1bVarArr = b2bVar.n;
                        if (i2 >= z1bVarArr.length) {
                            break;
                        }
                        z1b z1bVar = z1bVarArr[i2];
                        TL_stars.StarGift starGift = z1bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            z1bVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    b2bVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new tza(this, (byte) 1));
        if (this.X2 == null) {
            ml9 ml9Var = new ml9(this.a, A1.gift_id);
            this.X2 = ml9Var;
            ml9Var.a();
        }
        this.Z1.Q.setOnAddGift(new z0b(this, A1, (byte) 1));
        this.Z1.Q.setOnClose(new w0b(this, (byte) 1));
        this.Z1.Q.setOnPendingTap(new w0b(this, (byte) 2));
        D2(4, true, null);
    }

    public final u41 U0() {
        uy0 uy0Var = this.c;
        n41.a(uy0Var, new i1b(this, uy0Var));
        return new u41(uy0Var, this.K0);
    }

    public final void U1(long j) {
        if (j > 0 && n6f.c(gj7.w1(this.a).c2(j))) {
            i().Q(2131624012, 36, nm.X2(ki6.a0(null, null, 2131743191, fj3.s(j)))).k(false);
        } else {
            new w45(getContext(), this.a, j, null, new oza(this, (byte) 0)).show();
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && A1.fixed_sale) {
            if (!f1()) {
                return;
            }
            j28 j28Var = new j28(this.a, this.K0, new vza(this, r5, A1, (byte) 1), getContext());
            j28[] j28VarArr = {j28Var};
            vk vkVar = vk.b;
            long j = A1.getResellAmount(vkVar).b;
            j28Var.t1 = true;
            j28Var.u1 = j;
            j28Var.q1.setText(ki6.M0(2131750142, null));
            if (j > 0) {
                String b = uk.j(j, vkVar).b();
                EditTextBoldCursor editTextBoldCursor = j28Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                j28Var.v1 = true;
                editTextBoldCursor.setText(b);
                j28Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            j28Var.z0(j28Var.r1);
            j28VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = ki6.M0(2131750142, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131749515, null);
        alertDialog$Builder.j(ki6.M0(2131750312, null), new b0b(this, (byte) 0));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void W0(fpc fpcVar) {
        String M0;
        boolean z;
        o2b o2bVar;
        boolean z2;
        Runnable runnable;
        Runnable xx8Var;
        s61[] s61VarArr;
        float f;
        if (fpcVar instanceof tpc) {
            M0 = ki6.M0(2131750267, null);
            z = true;
        } else if (fpcVar instanceof xpc) {
            M0 = ki6.M0(2131750260, null);
            z = true;
        } else if (fpcVar instanceof rpc) {
            M0 = ki6.M0(2131750268, null);
            z = false;
        } else {
            return;
        }
        if (!this.N2 && ((o2bVar = this.M2) == null || !o2bVar.o)) {
            boolean[] zArr = new boolean[1];
            r61[] r61VarArr = new r61[1];
            Integer[] numArr = new Integer[1];
            String y1 = y1(fpcVar.rarity, numArr);
            if (this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                xx8Var = new mda(this, fpcVar, (byte) 25);
            } else if (fpcVar.rarity instanceof mpc) {
                xx8Var = new xx8(this, zArr, fpcVar, r61VarArr, (byte) 29);
            } else {
                runnable = null;
                TableRow f2 = this.c2.f(M0, fpcVar.name, y1, runnable, numArr[0]);
                r61VarArr[0] = (r61) ((kee) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof kee) {
                        kee keeVar = (kee) childAt;
                        if (keeVar.getChildCount() > 0 && (keeVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) keeVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (s61 s61Var : (s61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), s61.class)) {
                                    s61Var.n = nm.M(1.0f);
                                    int u0 = aje.u0(aje.C6, this.K0);
                                    Integer num = s61Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        s61Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    s61Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new l0b(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), nm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        t91 t91Var = new t91(getContext(), aje.u0(aje.C6, this.K0));
                        t91Var.setContentDescription(ki6.M0(2131749611, null));
                        t91Var.setOnClickListener(new dja(f2, (byte) 8));
                        cxh.b(t91Var, 0.15f, 1.5f);
                        viewGroup.addView(t91Var, nqh.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new jo3(runnable, (byte) 10));
                    return;
                }
                return;
            }
            runnable = xx8Var;
            TableRow f22 = this.c2.f(M0, fpcVar.name, y1, runnable, numArr[0]);
            r61VarArr[0] = (r61) ((kee) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        t2b t2bVar = new t2b(getContext(), this.K0, new tza(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        nee neeVar = this.c2;
        tableRow.addView(new mee(neeVar, M0), layoutParams);
        tableRow.addView(new kee(neeVar, t2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        neeVar.addView(tableRow);
        o2b o2bVar2 = this.M2;
        if (o2bVar2 != null) {
            if (!z) {
                o2bVar2.d = t2bVar;
            }
            if (z) {
                o2bVar2.c = t2bVar;
            }
            if (z) {
                o2bVar2.b = t2bVar;
            }
        }
    }

    public final void W1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!f1()) {
            return;
        }
        j28[] j28VarArr = {new j28(this.a, this.K0, new vza(this, j28VarArr, A1, (byte) 0), getContext())};
        ss ssVar = gj7.w1(this.a).r4;
        j28 j28Var = j28VarArr[0];
        if (A1 != null && A1.onchain_sale) {
            z = A1.fixed_sale;
        } else {
            z = ssVar.t.f;
        }
        j28Var.w1 = z;
        if (!j28Var.t1) {
            TextView textView = j28Var.q1;
            if (z) {
                i = 2131749390;
            } else {
                i = 2131749377;
            }
            textView.setText(ki6.M0(i, null));
        }
        j28Var.z0(j28Var.r1);
        j28VarArr[0].show();
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            wie wieVar = this.K0;
            v61 v61Var = this.e2;
            Objects.requireNonNull(v61Var);
            gb7 gb7Var = new gb7(v61Var, (byte) 8);
            u41 i2 = i();
            lza lzaVar = new lza(this, (byte) 8);
            HashMap hashMap = d28.a;
            if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                ?? tLMethod = new TLMethod();
                tLMethod.slug = A1.slug;
                d28.s(context, i, tLMethod, Boolean.valueOf(A1.fixed_sale), wieVar, gb7Var, i2, new tc5(A1, context, i, wieVar, d28.j(A1), lzaVar), null);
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
        wie wieVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i3, wieVar, mode);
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
        linearLayout.addView(imageView, nqh.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = aje.l5;
        cke.X(textView, i6, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232265);
            cke.s(imageView2, i6, this.K0, mode);
            linearLayout.addView(imageView2, nqh.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T != null && !n6f.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == b6f.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            T.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void Z0(f7c f7cVar, ezc ezcVar, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (ezcVar == null) {
            o5b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        zsc zscVar = ezcVar.update;
        if (zscVar instanceof gwc) {
            message = ((gwc) zscVar).message;
        } else {
            if (ezcVar.updates != null) {
                for (int i = 0; i < ezcVar.updates.size(); i++) {
                    zsc zscVar2 = ezcVar.updates.get(i);
                    if (zscVar2 instanceof gwc) {
                        message = ((gwc) zscVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message != null) {
            dmc dmcVar = this.C2;
            if (dmcVar != null && (!(f7cVar instanceof i7c) ? !(!(f7cVar instanceof g7c) ? !(f7cVar instanceof h7c) || (starGift = dmcVar.gift) == null || !TextUtils.equals(starGift.slug, ((h7c) f7cVar).slug) : dmcVar.saved_id != ((g7c) f7cVar).saved_id) : dmcVar.msg_id == ((i7c) f7cVar).msg_id)) {
                ibc ibcVar = message.action;
                if (ibcVar instanceof gec) {
                    this.N2 = true;
                    gec gecVar = (gec) ibcVar;
                    dmc dmcVar2 = this.C2;
                    dmcVar2.gift = gecVar.gift;
                    dmcVar2.msg_id = message.id;
                    dmcVar2.flags = (dmcVar2.flags | 8) & (-2049);
                    dmcVar2.saved_id = 0L;
                    dmcVar2.unsaved = !gecVar.saved;
                    dmcVar2.refunded = gecVar.refunded;
                    dmcVar2.can_upgrade = false;
                    dmcVar2.can_resell_at = gecVar.can_resell_at;
                    dmcVar2.can_transfer_at = gecVar.can_transfer_at;
                    dmcVar2.can_export_at = gecVar.can_export_at;
                    m2(dmcVar2, this.D2);
                    this.s3 = null;
                    this.N2 = false;
                    g5b g5bVar = this.D2;
                    if (g5bVar != null) {
                        g5bVar.d();
                    } else {
                        o5b.v(this.a, false).M(this.R1);
                    }
                    nm.h3(runnable);
                    return;
                }
            }
            if (this.D2 == null) {
                o5b.v(this.a, false).M(p1());
            }
            this.N2 = true;
            this.C2 = null;
            this.B2 = false;
            xa7 xa7Var = new xa7(this.a, message, false, false);
            xa7Var.a6();
            l2(xa7Var, this.D2);
            this.s3 = null;
            this.N2 = false;
            nm.h3(runnable);
            return;
        }
        o5b.v(this.a, false).M(p1());
        dismiss();
    }

    public final void Z1(boolean z, d21 d21Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        ii iiVar = new ii(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = iiVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new xna(this, runnable, d21Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f35 f35Var) {
        u41 i;
        g5b g5bVar = this.D2;
        if (f35Var != null) {
            uy0 uy0Var = f35Var.c;
            nm.x1(uy0Var.findFocus());
            i = new u41(uy0Var, this.K0);
        } else {
            i = i();
        }
        d28.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new yza(this, f35Var, (byte) 0), i, new zza(this, f35Var, (byte) 0), new a0b(g5bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void a2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.a2():void");
    }

    public final boolean b1() {
        int i;
        boolean z;
        boolean z2;
        cic cicVar;
        if (t1() == null) {
            return false;
        }
        xa7 xa7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (xa7Var != null) {
            ibc ibcVar = xa7Var.k.action;
            if (ibcVar instanceof cec) {
                cec cecVar = (cec) ibcVar;
                if (cecVar.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean b4 = xa7Var.b4();
                if (xa7.E0(this.E2.k) == b6f.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) gj7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                if (((z || (b4 && !z2)) && ((cicVar = cecVar.peer) == null || !G1(this.a, fj3.n(cicVar)))) || cecVar.converted || cecVar.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                int g2 = ((int) gj7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - dmcVar.date);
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

    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, d8f d8fVar) {
        String str;
        qzc qzcVar;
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
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
            str = n6f.l(b2);
            qzcVar = b2;
        } else {
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                qzcVar = O0;
            } else {
                str = O0.title;
                qzcVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new d2b(getContext(), A1, qzcVar), nqh.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        cke.X(textView, aje.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = ki6.K("Gift2TransferPriceText", (int) j2, ',', r1(), fj3.s(j));
            } else {
                a0 = ki6.a0(null, null, 2131749779, r1(), str);
            }
            X2 = nm.X2(a0);
        }
        textView.setText(X2);
        linearLayout.addView(textView, nqh.t(-1, -2, 48, 24, 4, 24, 4));
        nee neeVar = new nee(getContext(), this.K0);
        X0(neeVar, o5b.i(A1.attributes, tpc.class));
        X0(neeVar, o5b.i(A1.attributes, rpc.class));
        X0(neeVar, o5b.i(A1.attributes, xpc.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            ck0.h();
            neeVar.g(ki6.M0(2131749251, null), h50.i("~", ck0.f(A1.value_currency, ck0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(neeVar, nqh.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = s7b.b1(ki6.a0(null, null, 2131749786, Integer.valueOf((int) j2)));
        } else {
            M0 = ki6.M0(2131749787, null);
        }
        alertDialog$Builder.j(M0, new s72(d8fVar, (byte) 3));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.Y0 = z;
        zeVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !A1.crafted && !d28.p(A1)) {
            if (gj7.w1(this.a).r4.C0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                        return true;
                    }
                }
            }
            if (G1(this.a, fj3.n(A1.owner_id))) {
                xa7 xa7Var = this.E2;
                if (xa7Var != null) {
                    TLRPC.Message message = xa7Var.k;
                    if (message != null) {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof gec) {
                            i = ((gec) ibcVar).can_craft_at;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    dmc dmcVar = this.C2;
                    if (dmcVar != null && (dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                        i = dmcVar.can_craft_at;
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

    public final void c2(long j, d8f d8fVar) {
        TLRPC.Message message;
        long j2;
        dmc dmcVar = this.C2;
        if (dmcVar != null && (dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = dmcVar.transfer_stars;
        } else {
            xa7 xa7Var = this.E2;
            if (xa7Var != null && (message = xa7Var.k) != null) {
                ibc ibcVar = message.action;
                if (ibcVar instanceof gec) {
                    gec gecVar = (gec) ibcVar;
                    if (gecVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        j2 = gecVar.transfer_stars;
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
        b2(j, j2, null, true, d8fVar);
    }

    public final boolean d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.d1():boolean");
    }

    public final void d2() {
        f7c t1;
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
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 == null && (t1 = t1()) != null) {
            xa7 xa7Var = this.E2;
            long j4 = this.R1;
            if (xa7Var != null) {
                ibc ibcVar = xa7Var.k.action;
                if (ibcVar instanceof cec) {
                    cec cecVar = (cec) ibcVar;
                    j2 = cecVar.gift.id;
                    j3 = cecVar.upgrade_stars;
                    z = cecVar.name_hidden;
                    TLRPC.TL_textWithEntities tL_textWithEntities = cecVar.message;
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j = 0;
                    z3 = cecVar.peer instanceof pic;
                    str = cecVar.prepaid_upgrade_hash;
                    if (cecVar.prepaid_upgrade) {
                        if (fj3.n(cecVar.from_id) != this.E2.d1()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = cecVar.upgrade_separate;
                    }
                } else {
                    return;
                }
            } else {
                j = 0;
                dmc dmcVar = this.C2;
                if (dmcVar != null) {
                    TL_stars.StarGift starGift = dmcVar.gift;
                    j2 = starGift.id;
                    j3 = dmcVar.upgrade_stars;
                    if ((starGift instanceof TL_stars.TL_starGift) && dmcVar.name_hidden) {
                        z = true;
                    } else {
                        z = false;
                    }
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = dmcVar.message;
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
                    dmc dmcVar2 = this.C2;
                    str = dmcVar2.prepaid_upgrade_hash;
                    z4 = dmcVar2.upgrade_separate;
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
                textView.setText(ki6.M0(i, null));
            } else if (z2) {
                textView.setText(ki6.M0(2131750276, null));
            } else {
                textView.setText(ki6.M0(2131750277, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            ji2 ji2Var = this.t2;
            ji2Var.a(z5, false);
            if (this.s3 != null) {
                if (j3 > j || this.w3 != null) {
                    e2();
                    return;
                }
            } else {
                o5b.v(this.a, false).H(j2, new oza(this, (byte) 2));
            }
            if (j3 <= j && this.w3 == null) {
                this.v3 = true;
                ?? tLMethod = new TLMethod();
                if (!TextUtils.isEmpty(str)) {
                    ?? tLObject = new TLObject();
                    tLObject.hash = str;
                    tLObject.peer = gj7.w1(this.a).n1(j4);
                    tLMethod.invoice = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.keep_original_details = ji2Var.a.q;
                    tLObject2.stargift = t1;
                    tLMethod.invoice = tLObject2;
                }
                JSONObject u = ny0.u(this.K0, false);
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new b1b(this, (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.M3;
        y2b y2bVar = this.Z1;
        boolean z = true;
        if (i == i3) {
            if (this.D2 == ((f5b) objArr[1])) {
                b2b b2bVar = y2bVar.Q;
                if (b2bVar == null || !b2bVar.m0) {
                    G2();
                }
            }
        } else if (i == yv7.i4) {
            y2bVar.setInWallet((this.j3 == null && this.g3 == null && B2(A1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        ml9 ml9Var = this.X2;
        if (ml9Var != null) {
            ml9Var.b();
            this.X2 = null;
        }
        n41.h(this.c);
        o2b o2bVar = this.M2;
        if (o2bVar != null) {
            o2bVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        boolean z;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        cic cicVar;
        if (this.j3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            if (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (cicVar = A1.host_id) == null || fj3.n(cicVar) != b6f.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = l18.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && gj7.w1(i).r4.C0.f)) {
                long n = fj3.n(A12.owner_id);
                if ((n == 0 || n != b6f.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.e2():void");
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.g3 != null || H1(A1) || E1(A1) || (d28.B(A1) && F1(this.a, fj3.n(A1.owner_id)))) {
                ss ssVar = gj7.w1(this.a).r4;
                if (ssVar.C0.f) {
                    if (ssVar.s.f || ssVar.t.f || H1(A1)) {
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
            obj.a = ki6.M0(2131749780, null);
            obj.b = true;
            obj.e = new x0b(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            z35 z35Var = new z35(context, i, false, ml0.a(i).b(), null, obj, this.K0);
            z35[] z35VarArr = {z35Var};
            z35Var.show();
        }
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.g2 && this.H2 && this.G2 != null && A1 != null && A1.resell_amount != null && z1() == b6f.h(this.a).e() && !D1(this.a, A1) && !H1(A1)) {
            return true;
        }
        return false;
    }

    public final void g2(ArrayList arrayList, int i, bg7 bg7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        vq2 vq2Var = new vq2(this, arrayList, i, bg7Var, (byte) 8);
        bg7 bg7Var2 = new bg7(this, tL_starGiftUnique, bg7Var, (byte) 14);
        int i2 = this.a;
        c F = c.F(i2);
        long e = b6f.h(i2).e();
        r0b r0bVar = new r0b(vq2Var, bg7Var2, (byte) 0);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(i2).n1(e);
        tLMethod.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new ic5(this, r0bVar, F, i2, e, tL_starGiftUnique, vq2Var, bg7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = ki6.M0(2131750144, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(ki6.M0(2131747370, null), new y0b(this, A1, (byte) 1));
        }
        vs8.z(null, 2131752532, alertDialog$Builder, null);
    }

    @Override
    public u41 i() {
        return new u41(this.m2, this.K0);
    }

    public final void i1(long j, rfd rfdVar, long j2, d21 d21Var, z35 z35Var) {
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
            d21Var.d();
            d0b d0bVar = new d0b(this, j2, d21Var, j, A1, I2, z35Var, z, r1);
            if (rfdVar != null) {
                d0bVar.a(rfdVar);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gj7.w1(this.a).n1(j);
            tLMethod.slug = A1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(this, d21Var, z35Var, d0bVar, (byte) 15));
        }
    }

    public final SpannableStringBuilder i2(cic cicVar) {
        if (cicVar != null) {
            String q = fj3.q(gj7.w1(this.a).f2(fj3.n(cicVar)));
            if (!TextUtils.isEmpty(q)) {
                return nm.S2(ki6.a0(null, null, 2131749920, h50.i("@", q)), -1, 0, new iza(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    public final void j1(long j, d8f d8fVar) {
        TLRPC.Message message;
        long n;
        long j2;
        f7c t1 = t1();
        if (t1 != null) {
            dmc dmcVar = this.C2;
            if (dmcVar != null && (dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = dmcVar.transfer_stars;
                n = this.R1;
            } else {
                xa7 xa7Var = this.E2;
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    ibc ibcVar = message.action;
                    if (ibcVar instanceof gec) {
                        gec gecVar = (gec) ibcVar;
                        n = fj3.n(gecVar.gift.owner_id);
                        j2 = gecVar.transfer_stars;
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
                tLMethod.to_id = gj7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new yv6(this, d8fVar, j, j3, (byte) 2));
                return;
            }
            o5b v = o5b.v(this.a, false);
            if (!v.e) {
                v.o(new o99(this, v, j, d8fVar, (byte) 3));
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.stargift = t1;
            tLObject.to_id = gj7.w1(this.a).n1(j);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.invoice = tLObject;
            JSONObject u = ny0.u(this.K0, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod2.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new ah5(this, (x4c) tLObject, j, j3, d8fVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return i2(starGift.released_by);
        }
        return null;
    }

    public final void k1() {
        f7c t1;
        long j;
        v61 v61Var = this.e2;
        if (!v61Var.U && (t1 = t1()) != null) {
            xa7 xa7Var = this.E2;
            String str = null;
            long j2 = 0;
            if (xa7Var != null) {
                ibc ibcVar = xa7Var.k.action;
                if (ibcVar instanceof cec) {
                    cec cecVar = (cec) ibcVar;
                    j = cecVar.upgrade_stars;
                    if (j <= 0) {
                        str = cecVar.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            } else {
                dmc dmcVar = this.C2;
                if (dmcVar != null) {
                    j = dmcVar.upgrade_stars;
                    if (j <= 0) {
                        str = dmcVar.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0 || this.w3 != null) {
                v61Var.setLoading(true);
                ji2 ji2Var = this.t2;
                if (i > 0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.keep_original_details = ji2Var.a.q;
                    tLMethod.stargift = t1;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ata(this, t1, (byte) 3));
                    return;
                }
                int i2 = 0;
                o5b v = o5b.v(this.a, false);
                if (!v.e) {
                    v.o(new mda(this, v, (byte) 28));
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.form_id = this.w3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLObject = new TLObject();
                    tLObject.hash = str;
                    tLObject.peer = gj7.w1(this.a).n1(this.R1);
                    tLMethod2.invoice = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.keep_original_details = ji2Var.a.q;
                    tLObject2.stargift = t1;
                    tLMethod2.invoice = tLObject2;
                }
                ArrayList<mac> arrayList = this.w3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    mac macVar = arrayList.get(i2);
                    i2++;
                    j2 += macVar.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new wu0(this, str, t1, j2, (byte) 5));
            }
        }
    }

    @Override
    public final void l0() {
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
    }

    public final void l2(defpackage.xa7 r59, defpackage.g5b r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.l2(xa7, g5b):void");
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            F(aje.b5);
            y2b y2bVar = this.Z1;
            if (y2bVar != null) {
                y2bVar.l();
            }
            so2 so2Var = this.e3;
            if (so2Var != null) {
                Drawable drawable = so2Var.c;
                if (drawable instanceof z2b) {
                    ((z2b) drawable).d.setColor(aje.u0(aje.xi, this.K0));
                    v61 v61Var = this.e2;
                    if (v61Var != null) {
                        v61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void m2(defpackage.dmc r36, defpackage.g5b r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.m2(dmc, g5b):void");
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, g5b g5bVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        o2b o2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = g5bVar;
        if (this.j3 == null && tL_starGiftUnique.resell_amount != null && !F1(this.a, fj3.n(tL_starGiftUnique.owner_id)) && !D1(this.a, tL_starGiftUnique) && !H1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.H2 = z;
        if (!this.N2 && (o2bVar = this.M2) != null && o2bVar.o && (tL_starGiftUnique2 = o2bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            o2bVar.a();
            this.M2 = null;
            y2b y2bVar = this.Z1;
            y2bVar.b.setAlpha(1.0f);
            y2bVar.c.setAlpha(0.0f);
        }
        this.Y1.a(this.a, this.C2);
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
        kd6 kd6Var = this.b2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            kd6Var.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str3, (byte) 3), null), true, nm.M(2.6666667f), nm.M(0.66f)));
            kd6Var.setVisibility(0);
            cke.X(kd6Var, aje.k5, this.K0);
        } else {
            f = 0.66f;
            kd6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        kd6 kd6Var2 = this.d2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            kd6Var2.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str3, (byte) 4), null), true, nm.M(2.6666667f), nm.M(f)));
            kd6Var2.setVisibility(0);
        } else {
            kd6Var2.setVisibility(8);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new hza(this, (byte) 18));
        }
        boolean g1 = g1();
        v61 v61Var = this.f2;
        if (v61Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != g1) {
            if (g1) {
                i = 0;
            }
            v61Var.setVisibility(i);
            l1b l1bVar = this.a2;
            int paddingLeft = l1bVar.getPaddingLeft();
            int paddingTop = l1bVar.getPaddingTop();
            int paddingRight = l1bVar.getPaddingRight();
            if (g1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            l1bVar.setPadding(paddingLeft, paddingTop, paddingRight, nm.M(f2));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        G2();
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

    public final void o2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r50, boolean r51, org.telegram.tgnet.TLObject r52, org.telegram.tgnet.TLRPC.TL_textWithEntities r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3b.o2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.M3);
        yv7.f(this.a).b(this, yv7.i4);
    }

    @Override
    public final void onBackPressed() {
        y2b y2bVar;
        b2b b2bVar;
        if (this.c3.c(4) && (y2bVar = this.Z1) != null && (b2bVar = y2bVar.Q) != null) {
            if (b2bVar.m0) {
                return;
            }
            if (b2bVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.x2 && this.c3.b > 0 && !this.e2.U && !this.r3) {
            xa7 xa7Var = this.E2;
            if (xa7Var != null) {
                l2(xa7Var, null);
            } else {
                dmc dmcVar = this.C2;
                if (dmcVar != null) {
                    m2(dmcVar, this.D2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                    if (tL_starGiftUnique != null) {
                        n2(this.F2, tL_starGiftUnique, this.D2);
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
        yv7.f(this.a).n(this, yv7.M3);
        yv7.f(this.a).n(this, yv7.i4);
    }

    public final long p1() {
        cic cicVar;
        xa7 xa7Var = this.E2;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message != null) {
                ibc ibcVar = message.action;
                if (ibcVar instanceof cec) {
                    cic cicVar2 = ((cec) ibcVar).peer;
                    if (cicVar2 != null) {
                        return fj3.n(cicVar2);
                    }
                    if (xa7Var.b4()) {
                        return xa7.E0(this.E2.k);
                    }
                    return b6f.h(this.a).e();
                } else if (ibcVar instanceof gec) {
                    gec gecVar = (gec) ibcVar;
                    TL_stars.StarGift starGift = gecVar.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (cicVar = starGift.owner_id) != null) {
                        return fj3.n(cicVar);
                    }
                    cic cicVar3 = gecVar.peer;
                    if (cicVar3 != null) {
                        return fj3.n(cicVar3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        dmc dmcVar = this.C2;
        if (dmcVar != null) {
            TL_stars.StarGift starGift2 = dmcVar.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return fj3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.R1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
        if (tL_starGiftUnique != null) {
            return fj3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        vk vkVar = vk.b;
        CharSequence charSequence = null;
        v61 v61Var = this.e2;
        if (z) {
            v61Var.i(s7b.B1(s7b.d1(ki6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(vkVar).d()), true), true), !this.f3, true);
            if (!d28.p(tL_starGiftUnique)) {
                charSequence = s7b.b1(ki6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            v61Var.g(charSequence, !this.f3);
            return;
        }
        v61Var.i(s7b.b1(ki6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        uk resellAmount2 = tL_starGiftUnique.getResellAmount(vkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && d28.g(this.a, tL_starGiftUnique, z1())) {
            charSequence = s7b.B1(s7b.d1(ki6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        v61Var.g(charSequence, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        xa7 xa7Var = this.E2;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message == null) {
                return null;
            }
            ibc ibcVar = message.action;
            if (ibcVar instanceof cec) {
                return ((cec) ibcVar).gift;
            }
            if (ibcVar instanceof gec) {
                return ((gec) ibcVar).gift;
            }
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                return dmcVar.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        y2b y2bVar = this.Z1;
        y2bVar.S = true;
        l1b l1bVar = this.a2;
        l1bVar.setPadding(l1bVar.getPaddingLeft(), nm.M(18.0f), l1bVar.getPaddingRight(), l1bVar.getPaddingBottom());
        nee neeVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) neeVar.getLayoutParams();
        marginLayoutParams.bottomMargin = nm.M(9.33f);
        neeVar.setLayoutParams(marginLayoutParams);
        y2bVar.d[0].setOnClickListener(new v0b(this, (byte) 5));
        kd6 kd6Var = y2bVar.H[0];
        if (kd6Var != null) {
            kd6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ss6.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            ?? tLObject = new TLObject();
            tLObject.user_id = b6f.h(this.a).e();
            tL_starGiftUnique.host_id = tLObject;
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
        j45 j45Var;
        j45 j45Var2;
        j45 j45Var3;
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
            g5b g5bVar = this.D2;
            if (g5bVar != null && i2 >= 0 && i2 < g5bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    j45Var = this.X1;
                } else {
                    j45Var = this.W1;
                }
                if (j45Var != null) {
                    if (obj instanceof dmc) {
                        if (z) {
                            j45Var3 = this.X1;
                        } else {
                            j45Var3 = this.W1;
                        }
                        if (l1(j45Var3.C2, (dmc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            j45Var2 = this.X1;
                        } else {
                            j45Var2 = this.W1;
                        }
                        if (m1(j45Var2.G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                j45 j45Var4 = new j45(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    j45Var4.q2();
                }
                mk9 mk9Var = this.Q2;
                if (mk9Var != null) {
                    j45Var4.Q2 = mk9Var;
                }
                if (this.g2) {
                    j45Var4.g2 = true;
                }
                if (obj instanceof dmc) {
                    j45Var4.m2((dmc) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    j45Var4.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                nm.F2(j45Var4.b);
                if (z) {
                    this.X1 = j45Var4;
                } else {
                    this.W1 = j45Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        xa7 xa7Var;
        TLRPC.Message message;
        String str;
        if (gj7.w1(this.a).B2()) {
            jog.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zv8(this, nftitem, str, (byte) 18));
        }
        if (this.F2 != null && this.G2 == null) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(500L);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new ata(this, zeVar, (byte) 1));
        } else if (this.C2 == null && (xa7Var = this.E2) != null && (message = xa7Var.k) != null) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof cec) {
                cec cecVar = (cec) ibcVar;
                if (cecVar.upgraded) {
                    if (cecVar.upgrade_msg_id != 0) {
                        ze zeVar2 = new ze(3, null, getContext());
                        zeVar2.r(500L);
                        bzd bzdVar = new bzd();
                        bzdVar.id.add(gj7.l1(cecVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(bzdVar, new zv8(this, cecVar, zeVar2, (byte) 17));
                        return;
                    } else if (t1() != null) {
                        ze zeVar3 = new ze(3, null, getContext());
                        zeVar3.r(500L);
                        o5b.v(this.a, false).J(t1(), new jl9(this, zeVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final f7c t1() {
        TLRPC.Message message;
        long E0;
        TLRPC.Message message2;
        long E02;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            ?? tLObject = new TLObject();
            tLObject.peer = gj7.w1(this.a).n1(j);
            xa7 xa7Var = this.E2;
            if (xa7Var != null && (message3 = xa7Var.k) != null) {
                ibc ibcVar = message3.action;
                if (ibcVar instanceof cec) {
                    cec cecVar = (cec) ibcVar;
                    if ((cecVar.flags & 4096) == 0) {
                        return null;
                    }
                    tLObject.saved_id = cecVar.saved_id;
                    return tLObject;
                } else if (!(ibcVar instanceof gec)) {
                    return null;
                } else {
                    gec gecVar = (gec) ibcVar;
                    if ((gecVar.flags & 128) == 0) {
                        return null;
                    }
                    tLObject.saved_id = gecVar.saved_id;
                    return tLObject;
                }
            }
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                if ((dmcVar.flags & 2048) == 0) {
                    return null;
                }
                tLObject.saved_id = dmcVar.saved_id;
                return tLObject;
            } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
                ?? tLObject2 = new TLObject();
                tLObject2.slug = this.F2;
                return tLObject2;
            } else {
                return tLObject;
            }
        }
        xa7 xa7Var2 = this.E2;
        if (xa7Var2 != null && (message2 = xa7Var2.k) != null) {
            ibc ibcVar2 = message2.action;
            if ((ibcVar2 instanceof cec) && (ibcVar2.flags & 4096) != 0) {
                cec cecVar2 = (cec) ibcVar2;
                ?? tLObject3 = new TLObject();
                gj7 w1 = gj7.w1(this.a);
                cic cicVar = cecVar2.peer;
                if (cicVar != null) {
                    E02 = fj3.n(cicVar);
                } else {
                    E02 = xa7.E0(this.E2.k);
                }
                tLObject3.peer = w1.n1(E02);
                tLObject3.saved_id = cecVar2.saved_id;
                return tLObject3;
            }
        }
        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
            ibc ibcVar3 = message.action;
            if ((ibcVar3 instanceof gec) && (ibcVar3.flags & 128) != 0) {
                gec gecVar2 = (gec) ibcVar3;
                ?? tLObject4 = new TLObject();
                gj7 w12 = gj7.w1(this.a);
                cic cicVar2 = gecVar2.peer;
                if (cicVar2 != null) {
                    E0 = fj3.n(cicVar2);
                } else {
                    E0 = xa7.E0(this.E2.k);
                }
                tLObject4.peer = w12.n1(E0);
                tLObject4.saved_id = gecVar2.saved_id;
                return tLObject4;
            }
        }
        ?? tLObject5 = new TLObject();
        xa7 xa7Var3 = this.E2;
        if (xa7Var3 != null) {
            TLRPC.Message message4 = xa7Var3.k;
            if (message4 != null) {
                ibc ibcVar4 = message4.action;
                if ((ibcVar4 instanceof cec) && (ibcVar4.flags & 32768) != 0) {
                    tLObject5.msg_id = ((cec) ibcVar4).gift_msg_id;
                    return tLObject5;
                }
            }
            tLObject5.msg_id = xa7Var3.j1();
            return tLObject5;
        }
        dmc dmcVar2 = this.C2;
        if (dmcVar2 != null) {
            tLObject5.msg_id = dmcVar2.msg_id;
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
        cic cicVar = A1.owner_id;
        if (cicVar == null) {
            cicVar = A1.host_id;
        }
        long n = fj3.n(cicVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(ki6.a0(null, null, 2131749699, ss6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749701, null));
        if (n == b6f.h(this.a).e() && !b6f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            so2 so2Var = this.Y2;
            if (so2Var == null) {
                so2Var = new so2(2131232258, 0);
                this.Y2 = so2Var;
            }
            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        v61 v61Var = this.e2;
        v61Var.i(spannableStringBuilder, true, true);
        v61Var.g(null, true);
        v61Var.setOnClickListener(new hza(this, (byte) 14));
        this.Z1.setWearPreview(gj7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    @Override
    public final void u0(int i) {
        super.u0(i);
        nm.t3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if ((q1 instanceof TL_stars.TL_starGiftUnique) && q1.slug != null) {
            return gj7.w1(this.a).S2 + "/nft/" + q1.slug;
        }
        return null;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new x73(), getContext());
        String M0 = ki6.M0(2131749618, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.M0(2131749620, null));
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        g5b g5bVar = this.D2;
        if (g5bVar != null) {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                indexOf = g5bVar.indexOf(dmcVar);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    indexOf = g5bVar.indexOf(tL_starGiftUnique);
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
                if (obj instanceof dmc) {
                    dmc dmcVar2 = this.C2;
                    if (dmcVar2 != null) {
                        if (l1(dmcVar2, (dmc) obj)) {
                            return i;
                        }
                    }
                    if (q1 != null) {
                        TL_stars.StarGift starGift = ((dmc) obj).gift;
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
        f7c t1 = t1();
        if (t1 != null && A1 != null) {
            ?? tLObject = new TLObject();
            tLObject.stargift = t1;
            ?? tLMethod = new TLMethod();
            tLMethod.invoice = tLObject;
            JSONObject u = ny0.u(this.K0, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new rv0(this, charSequence, A1, (Object) tLObject, (byte) 20));
        }
    }

    public final dmc w1(boolean z) {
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
            g5b g5bVar = this.D2;
            if (g5bVar != null && i2 >= 0 && i2 < g5bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof dmc) {
                return (dmc) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new n35(this.a, fj3.n(A1.owner_id), new lza(this, (byte) 6), this.K0, context, A1).show();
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
            g5b g5bVar = this.D2;
            if (g5bVar != null && i2 >= 0 && i2 < g5bVar.e()) {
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
        s61 s61Var;
        float primaryHorizontal;
        int i;
        ym5 ym5Var = this.C3;
        if ((ym5Var == null || !ym5Var.c0 || this.D3 != view) && view != null) {
            if (z) {
                if (view instanceof hua) {
                    hua huaVar = (hua) view;
                    primaryHorizontal = (huaVar.getRightDrawableWidth() / 2.0f) + huaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof hua) {
                    layout = ((hua) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        s61[] s61VarArr = (s61[]) spanned.getSpans(0, spanned.length(), s61.class);
                        if (s61VarArr != null && s61VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(s61VarArr[s61VarArr.length - 1])) + view.getPaddingLeft() + (s61Var.a() / 2.0f);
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
            o1b o1bVar = this.S1;
            o1bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            ym5 ym5Var2 = this.C3;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
                this.C3 = null;
            }
            ym5 ym5Var3 = new ym5(getContext(), 3);
            ym5Var3.r(!z);
            ym5Var3.v(charSequence);
            ym5Var3.q(0.0f, (iArr2[0] + primaryHorizontal) - (nm.M(16.0f) + this.v0));
            float M = (iArr2[1] - nm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            ym5Var3.setTranslationY(M + nm.M(i + 4.33f));
            ym5Var3.d = 3000L;
            ym5Var3.setPadding(nm.M(16.0f) + this.v0, 0, nm.M(16.0f) + this.v0, 0);
            ym5Var3.u0 = new ni(ym5Var3, (byte) 8);
            ym5Var3.y();
            o1bVar.addView(ym5Var3, nqh.c(100.0f, -1));
            this.C3 = ym5Var3;
            this.D3 = view;
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new i28(this.a, fj3.n(A1.owner_id), new lza(this, (byte) 3), this.K0, context, A1).show();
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
        return b6f.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = g59.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(64.0f);
        int i4 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i4, this.K0));
        yje M2 = cke.M(i4);
        wie wieVar = this.K0;
        frameLayout.setBackground(I);
        cke.j(frameLayout, I, M2, null, wieVar);
        j.addView(frameLayout, nqh.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624304, 42, 42, null);
        frameLayout.addView((View) imageView, nqh.r(64, 64, 17));
        imageView.d();
        TextView b = c0i.b(context, 20.0f, aje.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749871;
        } else {
            i2 = 2131749777;
        }
        b.setText(ki6.M0(i2, null));
        j.addView(b, nqh.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = c0i.b(context, 14.0f, aje.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749872;
        } else {
            i3 = 2131749778;
        }
        b2.setText(ki6.a0(null, null, i3, ki6.c0(Math.max(10, i))));
        j.addView(b2, nqh.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
