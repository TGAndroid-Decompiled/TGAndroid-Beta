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
public class v4b extends d01 implements ax7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final e3b A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public voc C2;
    public an5 C3;
    public z6b D2;
    public View D3;
    public dc7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public h4b M2;
    public boolean N2;
    public g3b O2;
    public boolean P2;
    public em9 Q2;
    public final long R1;
    public final int[] R2;
    public final h3b S1;
    public vc S2;
    public final d3b T1;
    public int T2;
    public final mo4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public k45 W1;
    public final HashSet W2;
    public k45 X1;
    public fn9 X2;
    public final f3b Y1;
    public to2 Y2;
    public final r4b Z1;
    public boolean Z2;
    public final e3b a2;
    public v2b a3;
    public final od6 b2;
    public Float b3;
    public final jhe c2;
    public x3b c3;
    public final od6 d2;
    public ValueAnimator d3;
    public final w61 e2;
    public to2 e3;
    public final w61 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public a45 h2;
    public erf h3;
    public final FrameLayout i2;
    public frf i3;
    public final od6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public t4b n2;
    public View n3;
    public boolean o2;
    public y39 o3;
    public final e3b p2;
    public boolean p3;
    public final cc[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final ki2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final ki2 w2;
    public shd w3;
    public boolean x2;
    public final to2[] x3;
    public final e3b y2;
    public final f1b y3;
    public final TextView z2;
    public int z3;

    public v4b(Context context, int i, long j, ule uleVar, View view) {
        super(context, (e) null, false, false, uleVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new x3b(0, 0);
        this.f3 = true;
        this.x3 = new to2[1];
        this.y3 = new f1b(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, nm.M(82.0f) / (nm.q.y + nm.m));
        this.w = true;
        this.b = new c3b((byte) 0, context, this);
        h3b h3bVar = new h3b(this, context);
        this.S1 = h3bVar;
        d3b d3bVar = new d3b(this, context);
        this.T1 = d3bVar;
        d3bVar.setAdapter(new ap0((byte) 8, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = yle.b5;
        ane.h(i2, uleVar, view2);
        FrameLayout.LayoutParams e = euh.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(d3bVar, euh.e(-1, -1, 119));
        F(i2);
        nm.F2(this.m1);
        h3bVar.addView(this.m1, euh.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        e3b e3bVar = new e3b(this, context, (byte) 0);
        this.a2 = e3bVar;
        e3bVar.setOrientation(1);
        e3bVar.setPadding(nm.M(14.0f) + this.v0, nm.M(16.0f), nm.M(14.0f) + this.v0, nm.M(68.0f));
        h3bVar.addView(e3bVar, euh.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        eu2.t(textView, 1, 40.0f);
        int i4 = yle.xi;
        ane.X(textView, i4, uleVar);
        linearLayout.addView(textView, euh.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.t6, uleVar);
        linearLayout.addView(textView2, euh.t(-1, 20, 1, 0, 3, 0, 0));
        e3bVar.addView(linearLayout, euh.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        od6 od6Var = new od6(context, uleVar);
        this.b2 = od6Var;
        int i5 = yle.k5;
        ane.X(od6Var, i5, uleVar);
        od6Var.setTextSize(1, 12.0f);
        od6Var.setGravity(17);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setDisablePaddingsOffsetY(true);
        e3bVar.addView(od6Var, euh.t(-2, -2, 1, 4, -2, 4, 16));
        od6Var.setVisibility(8);
        jhe jheVar = new jhe(context, uleVar);
        this.c2 = jheVar;
        e3bVar.addView(jheVar, euh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        od6 od6Var2 = new od6(context, uleVar);
        this.d2 = od6Var2;
        ane.X(od6Var2, i5, uleVar);
        od6Var2.setTextSize(1, 12.0f);
        od6Var2.setGravity(17);
        od6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        ane.G(od6Var2, i4, uleVar);
        od6Var2.setDisablePaddingsOffsetY(true);
        od6Var2.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        e3bVar.addView(od6Var2, euh.t(-2, -2, 1, 4, 2, 4, 8));
        od6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = yle.c6;
        qw9 W = yle.W(yle.u0(i6, uleVar), 21, 21);
        wme M = ane.M(i6);
        linearLayout2.setBackground(W);
        ane.j(linearLayout2, W, null, M, uleVar);
        ki2 ki2Var = new ki2(24, uleVar, context);
        this.w2 = ki2Var;
        int i7 = yle.b7;
        int i8 = yle.d7;
        int i9 = yle.e7;
        ki2Var.b(i7, i8, i9);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(false, false);
        ki2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = yle.d5;
        ane.X(textView3, i10, uleVar);
        eu2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, euh.t(-2, -2, 16, 9, 0, 0, 0));
        e3bVar.addView(linearLayout2, euh.t(-2, -2, 1, 0, -4, 0, 4));
        u0i.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new b1b(this, (byte) 27));
        linearLayout2.setVisibility(8);
        e3b e3bVar2 = new e3b(this, context, (byte) 1);
        this.p2 = e3bVar2;
        e3bVar2.setOrientation(1);
        e3bVar2.setPadding(nm.M(4.0f) + this.v0, nm.M(24.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        h3bVar.addView(e3bVar2, euh.e(-1, -1, 55));
        this.q2 = r8;
        cc ccVar = new cc(uleVar, context, false);
        ccVar.a(2131231834, fj6.M0(2131749731, null), fj6.M0(2131749234, null));
        e3bVar2.addView(r8[0], euh.o(-1, -2));
        cc ccVar2 = new cc(uleVar, context, false);
        ccVar2.a(2131231830, fj6.M0(2131749725, null), fj6.M0(2131749232, null));
        e3bVar2.addView(r8[1], euh.o(-1, -2));
        cc ccVar3 = new cc(uleVar, context, false);
        cc[] ccVarArr = {ccVar, ccVar2, ccVar3};
        ccVar3.a(2131231937, fj6.M0(2131749229, null), fj6.M0(2131749230, null));
        e3bVar2.addView(ccVarArr[2], euh.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = yle.X6;
        ane.h(i11, uleVar, view3);
        e3bVar2.addView(view3, euh.n(1.0f / nm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout3.setOrientation(0);
        qw9 W2 = yle.W(yle.u0(i6, uleVar), 6, 6);
        wme M2 = ane.M(i6);
        linearLayout3.setBackground(W2);
        ane.j(linearLayout3, W2, null, M2, uleVar);
        ki2 ki2Var2 = new ki2(24, uleVar, context);
        this.t2 = ki2Var2;
        ki2Var2.b(i7, i8, i9);
        ki2Var2.setDrawUnchecked(true);
        ki2Var2.a(false, false);
        ki2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ki2Var2, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        ane.X(textView4, i10, uleVar);
        eu2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, euh.t(-2, -2, 16, 9, 0, 0, 0));
        e3bVar2.addView(linearLayout3, euh.t(-2, -2, 1, 0, 0, 0, 4));
        u0i.b(linearLayout3, 0.025f, 1.5f);
        e3b e3bVar3 = new e3b(this, context, (byte) 2);
        this.y2 = e3bVar3;
        e3bVar3.setOrientation(1);
        e3bVar3.setPadding(nm.M(4.0f) + this.v0, nm.M(20.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        h3bVar.addView(e3bVar3, euh.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        ane.X(textView5, i10, uleVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(nm.o());
        e3bVar3.addView(textView5, euh.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        ane.X(textView6, i10, uleVar);
        textView6.setTextSize(1, 14.0f);
        y69.p(textView6, 17, null, 2131749700);
        e3bVar3.addView(textView6, euh.t(-1, -2, 7, 20, 6, 20, 24));
        cc ccVar4 = new cc(uleVar, context, false);
        ccVar4.a(2131231834, fj6.M0(2131749706, null), fj6.M0(2131749707, null));
        e3bVar3.addView(r6[0], euh.o(-1, -2));
        cc ccVar5 = new cc(uleVar, context, false);
        ccVar5.a(2131231812, fj6.M0(2131749704, null), fj6.M0(2131749705, null));
        e3bVar3.addView(r6[1], euh.o(-1, -2));
        cc ccVar6 = new cc(uleVar, context, false);
        cc[] ccVarArr2 = {ccVar4, ccVar5, ccVar6};
        ccVar6.a(2131231924, fj6.M0(2131749702, null), fj6.M0(2131749703, null));
        e3bVar3.addView(ccVarArr2[2], euh.o(-1, -2));
        e3b e3bVar4 = new e3b(this, context, (byte) 3);
        this.A2 = e3bVar4;
        e3bVar4.setOrientation(1);
        e3bVar4.setPadding(nm.M(4.0f) + this.v0, nm.M(10.0f), nm.M(4.0f) + this.v0, nm.M(92.0f));
        h3bVar.addView(e3bVar4, euh.e(-1, -1, 55));
        cc ccVar7 = new cc(uleVar, context, false);
        ccVar7.a(2131231834, fj6.M0(2131749651, null), fj6.M0(2131749652, null));
        e3bVar4.addView(r7[0], euh.o(-1, -2));
        cc ccVar8 = new cc(uleVar, context, false);
        ccVar8.a(2131231886, fj6.M0(2131749649, null), fj6.M0(2131749650, null));
        e3bVar4.addView(r7[1], euh.o(-1, -2));
        cc ccVar9 = new cc(uleVar, context, false);
        cc[] ccVarArr3 = {ccVar7, ccVar8, ccVar9};
        ccVar9.a(2131231808, fj6.M0(2131749647, null), fj6.M0(2131749648, null));
        e3bVar4.addView(ccVarArr3[2], euh.o(-1, -2));
        e3bVar.setAlpha(1.0f);
        e3bVar2.setAlpha(0.0f);
        e3bVar3.setAlpha(0.0f);
        e3bVar4.setAlpha(0.0f);
        r4b r4bVar = new r4b(context, uleVar, new f1b(this, (byte) 16), new b1b(this, (byte) 28), new b1b(this, (byte) 29), new o2b(this, (byte) 0), new o2b(this, (byte) 1), new o2b(this, (byte) 2), new o2b(this, (byte) 3), new o2b(this, (byte) 4));
        this.Z1 = r4bVar;
        r4bVar.Q.c.setOnClickListener(new b1b(this, (byte) 24));
        int i12 = this.v0;
        r4bVar.setPadding(i12, 0, i12, 0);
        h3bVar.addView(r4bVar, euh.e(-1, -2, 55));
        lt ltVar = this.l1;
        this.I1 = true;
        ltVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        ane.h(i2, uleVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        ane.h(i11, uleVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, euh.a(-1.0f, 1.0f / nm.p, 55));
        w61 h = mob.h(24, uleVar, context, true);
        this.e2 = h;
        h.i(fj6.M0(2131747363, null), false, true);
        h.g(null, false);
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = nm.M(14.0f) + this.v0;
        d.rightMargin = nm.M(14.0f) + this.v0;
        frameLayout.addView(h, d);
        h3bVar.addView(frameLayout, euh.e(-1, 72, 87));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        w61Var.e();
        this.f2 = w61Var;
        w61Var.i(fj6.M0(2131749601, null), false, true);
        w61Var.setVisibility(8);
        w61Var.setOnClickListener(new b1b(this, (byte) 25));
        FrameLayout.LayoutParams d2 = euh.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(w61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        ane.h(i2, uleVar, frameLayout2);
        od6 od6Var3 = new od6(context, null);
        this.j2 = od6Var3;
        od6Var3.setTextSize(1, 12.0f);
        ane.X(od6Var3, i4, uleVar);
        ane.G(od6Var3, i4, uleVar);
        od6Var3.setGravity(17);
        frameLayout2.addView(od6Var3, euh.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        h3bVar.addView(frameLayout2, euh.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new aua(this, (byte) 3));
        linearLayout3.setOnClickListener(new b1b(this, (byte) 26));
        mo4 mo4Var = new mo4(context);
        this.U1 = mo4Var;
        h3bVar.addView(mo4Var, euh.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        h3bVar.addView(frameLayout3, euh.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        nm.F2(this.n1);
        h3bVar.addView(this.n1, euh.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        f3b f3bVar = new f3b(context);
        this.Y1 = f3bVar;
        h3bVar.addView(f3bVar, euh.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        nm.o2(new fq9(f3bVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!v38.p(starGift)) {
            return false;
        }
        ss ssVar = mk7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !ssVar.s.f;
    }

    public static boolean F1(int i, long j) {
        if (j >= 0) {
            if (t9f.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return qe2.w(5, mk7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (t9f.h(i).e() != j) {
                return false;
            }
            return true;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !O0.creator) {
            return false;
        }
        return true;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        ukc ukcVar = tL_starGiftUnique.owner_id;
        if (ukcVar == null) {
            ukcVar = tL_starGiftUnique.host_id;
        }
        long n = gj3.n(ukcVar);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(jhe jheVar, String str, String str2, float f, float f2, ule uleVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return jheVar.g(str, str2, null, null);
        }
        float M = nm.M(f);
        TextView y2bVar = new y2b(jheVar.getContext(), M);
        y2bVar.setTypeface(nm.r1("fonts/rmono.ttf"));
        int i = 0;
        y2bVar.setTextSize(0, M);
        y2bVar.setLineSpacing(nm.O(f2), 1.0f);
        ane.X(y2bVar, yle.A6, uleVar);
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
                spannableStringBuilder.setSpan(new bt4(yle.s6, uleVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        y2bVar.setText(spannableStringBuilder);
        return jheVar.d(y2bVar, str);
    }

    public static void X0(jhe jheVar, xrc xrcVar) {
        String M0;
        if (xrcVar instanceof lsc) {
            M0 = fj6.M0(2131750267, null);
        } else if (xrcVar instanceof psc) {
            M0 = fj6.M0(2131750260, null);
        } else if (xrcVar instanceof jsc) {
            M0 = fj6.M0(2131750268, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        jheVar.f(str, xrcVar.name, y1(xrcVar.rarity, numArr), null, numArr[0]);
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
        spannableString.setSpan(new to2(2131231186, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new to2(2131231170, 0), 0, spannableString2.length(), 33);
        nm.N2(spannableStringBuilder, spannableString, "👌");
        nm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean l1(voc vocVar, voc vocVar2) {
        if (vocVar != vocVar2) {
            if (vocVar != null) {
                TL_stars.StarGift starGift = vocVar.gift;
                TL_stars.StarGift starGift2 = vocVar2.gift;
                if (starGift != starGift2) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) {
                        if (starGift.id == starGift2.id) {
                            return true;
                        }
                        return false;
                    } else if ((starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && vocVar.date == vocVar2.date) {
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
        fj6 D0 = fj6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return fj6.a0(null, null, 2131742094, r0.format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return zt6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return fj6.M0(2131750070, null);
        }
    }

    public static String y1(dsc dscVar, Integer[] numArr) {
        if (dscVar instanceof isc) {
            numArr[0] = -12539616;
            return fj6.M0(2131749308, null);
        } else if (dscVar instanceof hsc) {
            numArr[0] = -15619394;
            return fj6.M0(2131749309, null);
        } else if (dscVar instanceof fsc) {
            numArr[0] = -6988581;
            return fj6.M0(2131749311, null);
        } else if (dscVar instanceof gsc) {
            numArr[0] = -4229632;
            return fj6.M0(2131749310, null);
        } else if (dscVar instanceof esc) {
            int i = ((esc) dscVar).permille;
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
        if (!v38.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = fj6.M0(2131749784, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(fj6.M0(2131750312, null), new x1b(this, (byte) 2));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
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
        if (nu8.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !v38.p(tL_starGiftUnique)) {
            c F = c.F(this.a);
            if (c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        vc vcVar = new vc(this, (byte) 18);
        this.S2 = vcVar;
        return vcVar;
    }

    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, mc5 mc5Var) {
        TLMethod<?> tLMethod;
        w9c t1 = t1();
        if (t1 == null) {
            if (mc5Var != null) {
                mc5Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new jk1(this, mc5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ze zeVar, e21 e21Var, Runnable runnable) {
        e21Var.d();
        t9f h = t9f.h(this.a);
        j7d j7dVar = h.y;
        if (j7dVar != null && j7dVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        j7d j7dVar2 = h.y;
        if (j7dVar2 == null) {
            Z1(z, e21Var, runnable);
        } else {
            C1(j7dVar2.tmp_password, null, z, new mc5(this, z, e21Var, runnable, zeVar));
        }
    }

    public final void D2(int r13, boolean r14, defpackage.f18 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.D2(int, boolean, f18):void");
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
                ukc ukcVar = tL_starGiftUnique.host_id;
                if (ukcVar == null || gj3.n(ukcVar) != t9f.h(this.a).e()) {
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
        v4b v4bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        mk7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        w61 w61Var = this.e2;
        if (I12) {
            mk7.w1(this.a).z5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            v4bVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!t9f.h(this.a).p()) {
                    o41 P = i().P(2131624228, nm.S2(fj6.M0(2131750303, null), -1, 2, new f1b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                mk7 w1 = mk7.w1(this.a);
                w61Var.setLoading(true);
                mk7.w1(this.a).I0().a(p1, new i3f(this, w1, p1, (byte) 8));
                return;
            }
            v4bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            mk7.w1(v4bVar.a).z5(v4bVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        r89 r89Var = v4bVar.Z1.M[1];
        if (!I1) {
            i = 2131231108;
            i2 = 2131750302;
        } else {
            i = 2131231109;
            i2 = 2131750305;
        }
        r89Var.a(i, fj6.M0(i2, null), true);
        if (v4bVar.x2) {
            v4bVar.dismiss();
            return;
        }
        f18 f18Var = new f18(v4bVar, z2, (byte) 16);
        if (v4bVar.c3.c(0)) {
            f18Var.run();
        } else {
            v4bVar.D2(0, true, f18Var);
        }
        w61Var.i(fj6.M0(2131747363, null), !v4bVar.f3, true);
        w61Var.g(null, !v4bVar.f3);
        w61Var.setOnClickListener(new b1b(v4bVar, (byte) 16));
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
        d3b d3bVar = this.T1;
        d3bVar.setPosition(B1 ? 1 : 0);
        d3bVar.D(false);
        if (this.D2 != null && !B1(true) && this.D2.e() < this.D2.c()) {
            this.D2.a();
        }
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (nu8.B(tL_starGiftUnique) && v38.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.g3 == null) {
                ukc ukcVar = tL_starGiftUnique.host_id;
                if (ukcVar == null || gj3.n(ukcVar) != t9f.h(this.a).e()) {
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

    public final void J1(djd djdVar) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) djdVar.gift;
        this.G2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(ze zeVar, dc7 dc7Var) {
        zeVar.dismiss();
        this.J2 = true;
        l2(dc7Var, null);
        super.show();
    }

    public final void L1(ze zeVar, voc vocVar) {
        if (vocVar != null) {
            zeVar.dismiss();
            this.L2 = true;
            m2(vocVar, null);
            super.show();
            return;
        }
        zeVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            o41 Q = v41.b0(T).Q(2131624012, 36, fj6.M0(2131748158, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        vk vkVar;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (!this.e2.U && A1 != null && !D1(this.a, A1) && !H1(A1)) {
            if (v38.p(A1) && !mk7.w1(this.a).r4.D0.f) {
                e T = LaunchActivity.T();
                dismiss();
                if (T != null) {
                    T.presentFragment(new wfe());
                }
            } else if (v38.p(A1)) {
                if (this.G2 != null && this.H2 && j != t9f.h(this.a).e()) {
                    g35 g35Var = new g35(getContext(), this.K0, A1, j);
                    g35Var.E1 = new fp1(this, g35Var, A1, j, (byte) 9);
                    g35Var.show();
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
                if (this.G2 != null && this.H2 && j != t9f.h(this.a).e()) {
                    g35 g35Var2 = new g35(getContext(), this.K0, A1, j);
                    g35Var2.E1 = new cq1(this, g35Var2, A1, j, vkVar2, (byte) 3);
                    g35Var2.show();
                    return;
                }
                this.e2.setLoading(true);
                h7b.u(this.a, vkVar2).E(A1, j, null, true, new q1b(this, null, vkVar2, A1, j, null, true));
            }
        }
    }

    public final void N1() {
        v2b v2bVar = this.a3;
        if (v2bVar != null && !v2bVar.L) {
            v2bVar.dismiss();
        }
        String u1 = u1();
        v2b v2bVar2 = new v2b(this, getContext(), u1, u1, this.K0);
        this.a3 = v2bVar2;
        v2bVar2.m2 = new hj8(this, (byte) 21);
        v2bVar2.show();
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.O1():void");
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
            v41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new d1b(this, twoStepVerificationActivity, z, (byte) 0), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                v38.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                mob.w(null, 2131750605, v41.Y(), null);
            } else {
                v41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = fj6.M0(2131749766, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = yle.d5;
            ane.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(nm.X2(fj6.M0(2131749770, null)));
            linearLayout.addView(textView, euh.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231633);
            if (fj6.a0) {
                i2 = nm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = nm.M(9.0f);
            if (fj6.a0) {
                M = 0;
            } else {
                M = nm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ane.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            ane.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (fj6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(nm.X2(fj6.M0(2131749769, null)));
            if (fj6.a0) {
                linearLayout2.addView(textView2, euh.o(-1, -2));
                linearLayout2.addView(imageView, euh.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, euh.o(-2, -2));
                linearLayout2.addView(textView2, euh.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231633);
            if (fj6.a0) {
                i4 = nm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = nm.M(9.0f);
            if (fj6.a0) {
                M2 = 0;
            } else {
                M2 = nm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            ane.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            ane.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (fj6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(nm.X2(fj6.M0(2131749768, null)));
            if (fj6.a0) {
                linearLayout3.addView(textView3, euh.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, euh.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, euh.o(-2, -2));
                linearLayout3.addView(textView3, euh.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(fj6.M0(2131749765, null), new xha(this, (byte) 17));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                ane.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (fj6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                y69.p(textView4, i7 | 48, null, 2131749767);
                linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(fj6.M0(2131747363, null), null);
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
        if (v38.B(A1)) {
            if (f1()) {
                V1();
                return;
            } else {
                v38.v(getContext(), this.a, this.K0, i(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                return;
            }
        }
        l9b.r1(getContext(), this.a, A1, new s2b(this, A1, (byte) 2), this.K0);
    }

    public final void R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.R1():void");
    }

    public final void S1() {
        if (t9f.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
            E2(false);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        ukc ukcVar = A1.owner_id;
        if (ukcVar == null) {
            ukcVar = A1.host_id;
        }
        long n = gj3.n(ukcVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(fj6.a0(null, null, 2131749699, zt6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749701, null));
        if (!t9f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            to2 to2Var = this.Y2;
            if (to2Var == null) {
                to2Var = new to2(2131232258, 0);
                this.Y2 = to2Var;
            }
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        w61 w61Var = this.e2;
        w61Var.i(spannableStringBuilder, true, true);
        w61Var.g(null, true);
        w61Var.setOnClickListener(new b1b(this, (byte) 13));
        this.Z1.setWearPreview(mk7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        dc7 dc7Var = this.E2;
        int i2 = 0;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message != null) {
                aec aecVar = message.action;
                if (aecVar instanceof ygc) {
                    i = ((ygc) aecVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                i = vocVar.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = fj6.M0(2131749643, null);
            alertDialog$Builder.a.X = fj6.a0(null, null, 2131749644, fj6.x(i, true));
            h50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !mk7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = fj6.M0(2131749658, null);
            alertDialog$Builder2.a.X = fj6.M0(2131749659, null);
            h50.v(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                u3b u3bVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    u3bVar.getClass();
                } else {
                    while (true) {
                        s3b[] s3bVarArr = u3bVar.n;
                        if (i2 >= s3bVarArr.length) {
                            break;
                        }
                        s3b s3bVar = s3bVarArr[i2];
                        TL_stars.StarGift starGift = s3bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            s3bVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    u3bVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new n1b(this, (byte) 1));
        if (this.X2 == null) {
            fn9 fn9Var = new fn9(this.a, A1.gift_id);
            this.X2 = fn9Var;
            fn9Var.a();
        }
        this.Z1.Q.setOnAddGift(new s2b(this, A1, (byte) 1));
        this.Z1.Q.setOnClose(new p2b(this, (byte) 1));
        this.Z1.Q.setOnPendingTap(new p2b(this, (byte) 2));
        D2(4, true, null);
    }

    public final v41 U0() {
        uy0 uy0Var = this.c;
        o41.a(uy0Var, new b3b(this, uy0Var));
        return new v41(uy0Var, this.K0);
    }

    public final void U1(long j) {
        if (j > 0 && faf.c(mk7.w1(this.a).c2(j))) {
            i().Q(2131624012, 36, nm.X2(fj6.a0(null, null, 2131743157, gj3.s(j)))).k(false);
        } else {
            new x45(getContext(), this.a, j, null, new i1b(this, (byte) 0)).show();
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && A1.fixed_sale) {
            if (!f1()) {
                return;
            }
            b48 b48Var = new b48(this.a, this.K0, new r1b(this, r5, A1, (byte) 1), getContext());
            b48[] b48VarArr = {b48Var};
            vk vkVar = vk.b;
            long j = A1.getResellAmount(vkVar).b;
            b48Var.t1 = true;
            b48Var.u1 = j;
            b48Var.q1.setText(fj6.M0(2131750142, null));
            if (j > 0) {
                String b = uk.j(j, vkVar).b();
                EditTextBoldCursor editTextBoldCursor = b48Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                b48Var.v1 = true;
                editTextBoldCursor.setText(b);
                b48Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            b48Var.z0(b48Var.r1);
            b48VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = fj6.M0(2131750142, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131749515, null);
        alertDialog$Builder.j(fj6.M0(2131750312, null), new x1b(this, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void W0(xrc xrcVar) {
        String M0;
        boolean z;
        h4b h4bVar;
        boolean z2;
        Runnable runnable;
        Runnable p1bVar;
        t61[] t61VarArr;
        float f;
        if (xrcVar instanceof lsc) {
            M0 = fj6.M0(2131750267, null);
            z = true;
        } else if (xrcVar instanceof psc) {
            M0 = fj6.M0(2131750260, null);
            z = true;
        } else if (xrcVar instanceof jsc) {
            M0 = fj6.M0(2131750268, null);
            z = false;
        } else {
            return;
        }
        if (!this.N2 && ((h4bVar = this.M2) == null || !h4bVar.o)) {
            boolean[] zArr = new boolean[1];
            s61[] s61VarArr = new s61[1];
            Integer[] numArr = new Integer[1];
            String y1 = y1(xrcVar.rarity, numArr);
            if (this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                p1bVar = new o1b(this, xrcVar, (byte) 0);
            } else if (xrcVar.rarity instanceof esc) {
                p1bVar = new p1b(this, zArr, xrcVar, s61VarArr, (byte) 0);
            } else {
                runnable = null;
                TableRow f2 = this.c2.f(M0, xrcVar.name, y1, runnable, numArr[0]);
                s61VarArr[0] = (s61) ((ghe) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof ghe) {
                        ghe gheVar = (ghe) childAt;
                        if (gheVar.getChildCount() > 0 && (gheVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) gheVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (t61 t61Var : (t61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), t61.class)) {
                                    t61Var.n = nm.M(1.0f);
                                    int u0 = yle.u0(yle.C6, this.K0);
                                    Integer num = t61Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        t61Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    t61Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new g2b(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), nm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        u91 u91Var = new u91(getContext(), yle.u0(yle.C6, this.K0));
                        u91Var.setContentDescription(fj6.M0(2131749611, null));
                        u91Var.setOnClickListener(new yka(f2, (byte) 8));
                        u0i.b(u91Var, 0.15f, 1.5f);
                        viewGroup.addView(u91Var, euh.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new ko3(runnable, (byte) 10));
                    return;
                }
                return;
            }
            runnable = p1bVar;
            TableRow f22 = this.c2.f(M0, xrcVar.name, y1, runnable, numArr[0]);
            s61VarArr[0] = (s61) ((ghe) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        m4b m4bVar = new m4b(getContext(), this.K0, new n1b(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        jhe jheVar = this.c2;
        tableRow.addView(new ihe(jheVar, M0), layoutParams);
        tableRow.addView(new ghe(jheVar, m4bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        jheVar.addView(tableRow);
        h4b h4bVar2 = this.M2;
        if (h4bVar2 != null) {
            if (!z) {
                h4bVar2.d = m4bVar;
            }
            if (z) {
                h4bVar2.c = m4bVar;
            }
            if (z) {
                h4bVar2.b = m4bVar;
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
        b48[] b48VarArr = {new b48(this.a, this.K0, new r1b(this, b48VarArr, A1, (byte) 0), getContext())};
        ss ssVar = mk7.w1(this.a).r4;
        b48 b48Var = b48VarArr[0];
        if (A1 != null && A1.onchain_sale) {
            z = A1.fixed_sale;
        } else {
            z = ssVar.t.f;
        }
        b48Var.w1 = z;
        if (!b48Var.t1) {
            TextView textView = b48Var.q1;
            if (z) {
                i = 2131749390;
            } else {
                i = 2131749377;
            }
            textView.setText(fj6.M0(i, null));
        }
        b48Var.z0(b48Var.r1);
        b48VarArr[0].show();
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            ule uleVar = this.K0;
            w61 w61Var = this.e2;
            Objects.requireNonNull(w61Var);
            mc7 mc7Var = new mc7(w61Var, (byte) 8);
            v41 i2 = i();
            f1b f1bVar = new f1b(this, (byte) 8);
            HashMap hashMap = v38.a;
            if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                ?? tLMethod = new TLMethod();
                tLMethod.slug = A1.slug;
                v38.s(context, i, tLMethod, Boolean.valueOf(A1.fixed_sale), uleVar, mc7Var, i2, new vc5(A1, context, i, uleVar, v38.j(A1), f1bVar), null);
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
        ule uleVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i3, uleVar, mode);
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
        linearLayout.addView(imageView, euh.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = yle.l5;
        ane.X(textView, i6, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232265);
            ane.s(imageView2, i6, this.K0, mode);
            linearLayout.addView(imageView2, euh.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T != null && !faf.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == t9f.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            T.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void Z0(w9c w9cVar, y1d y1dVar, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (y1dVar == null) {
            h7b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        rvc rvcVar = y1dVar.update;
        if (rvcVar instanceof zyc) {
            message = ((zyc) rvcVar).message;
        } else {
            if (y1dVar.updates != null) {
                for (int i = 0; i < y1dVar.updates.size(); i++) {
                    rvc rvcVar2 = y1dVar.updates.get(i);
                    if (rvcVar2 instanceof zyc) {
                        message = ((zyc) rvcVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message != null) {
            voc vocVar = this.C2;
            if (vocVar != null && (!(w9cVar instanceof z9c) ? !(!(w9cVar instanceof x9c) ? !(w9cVar instanceof y9c) || (starGift = vocVar.gift) == null || !TextUtils.equals(starGift.slug, ((y9c) w9cVar).slug) : vocVar.saved_id != ((x9c) w9cVar).saved_id) : vocVar.msg_id == ((z9c) w9cVar).msg_id)) {
                aec aecVar = message.action;
                if (aecVar instanceof ygc) {
                    this.N2 = true;
                    ygc ygcVar = (ygc) aecVar;
                    voc vocVar2 = this.C2;
                    vocVar2.gift = ygcVar.gift;
                    vocVar2.msg_id = message.id;
                    vocVar2.flags = (vocVar2.flags | 8) & (-2049);
                    vocVar2.saved_id = 0L;
                    vocVar2.unsaved = !ygcVar.saved;
                    vocVar2.refunded = ygcVar.refunded;
                    vocVar2.can_upgrade = false;
                    vocVar2.can_resell_at = ygcVar.can_resell_at;
                    vocVar2.can_transfer_at = ygcVar.can_transfer_at;
                    vocVar2.can_export_at = ygcVar.can_export_at;
                    m2(vocVar2, this.D2);
                    this.s3 = null;
                    this.N2 = false;
                    z6b z6bVar = this.D2;
                    if (z6bVar != null) {
                        z6bVar.d();
                    } else {
                        h7b.v(this.a, false).M(this.R1);
                    }
                    nm.h3(runnable);
                    return;
                }
            }
            if (this.D2 == null) {
                h7b.v(this.a, false).M(p1());
            }
            this.N2 = true;
            this.C2 = null;
            this.B2 = false;
            dc7 dc7Var = new dc7(this.a, message, false, false);
            dc7Var.b6();
            l2(dc7Var, this.D2);
            this.s3 = null;
            this.N2 = false;
            nm.h3(runnable);
            return;
        }
        h7b.v(this.a, false).M(p1());
        dismiss();
    }

    public final void Z1(boolean z, e21 e21Var, Runnable runnable) {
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
        twoStepVerificationActivity.F0(new uka(this, runnable, e21Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, g35 g35Var) {
        v41 i;
        z6b z6bVar = this.D2;
        if (g35Var != null) {
            uy0 uy0Var = g35Var.c;
            nm.x1(uy0Var.findFocus());
            i = new v41(uy0Var, this.K0);
        } else {
            i = i();
        }
        v38.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new u1b(this, g35Var, (byte) 0), i, new v1b(this, g35Var, (byte) 0), new w1b(z6bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void a2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.a2():void");
    }

    public final boolean b1() {
        int i;
        boolean z;
        boolean z2;
        ukc ukcVar;
        if (t1() == null) {
            return false;
        }
        dc7 dc7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (dc7Var != null) {
            aec aecVar = dc7Var.k.action;
            if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                if (ugcVar.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean c4 = dc7Var.c4();
                if (dc7.E0(this.E2.k) == t9f.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) mk7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                if (((z || (c4 && !z2)) && ((ukcVar = ugcVar.peer) == null || !G1(this.a, gj3.n(ukcVar)))) || ugcVar.converted || ugcVar.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                int g2 = ((int) mk7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - vocVar.date);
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

    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, ubf ubfVar) {
        String str;
        k2d k2dVar;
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
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
            str = faf.l(b2);
            k2dVar = b2;
        } else {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                k2dVar = O0;
            } else {
                str = O0.title;
                k2dVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new w3b(getContext(), A1, k2dVar), euh.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        ane.X(textView, yle.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = fj6.K("Gift2TransferPriceText", (int) j2, ',', r1(), gj3.s(j));
            } else {
                a0 = fj6.a0(null, null, 2131749779, r1(), str);
            }
            X2 = nm.X2(a0);
        }
        textView.setText(X2);
        linearLayout.addView(textView, euh.t(-1, -2, 48, 24, 4, 24, 4));
        jhe jheVar = new jhe(getContext(), this.K0);
        X0(jheVar, h7b.i(A1.attributes, lsc.class));
        X0(jheVar, h7b.i(A1.attributes, jsc.class));
        X0(jheVar, h7b.i(A1.attributes, psc.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            ck0.h();
            jheVar.g(fj6.M0(2131749251, null), h50.i("~", ck0.f(A1.value_currency, ck0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(jheVar, euh.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = l9b.b1(fj6.a0(null, null, 2131749786, Integer.valueOf((int) j2)));
        } else {
            M0 = fj6.M0(2131749787, null);
        }
        alertDialog$Builder.j(M0, new t72(ubfVar, (byte) 3));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.Y0 = z;
        zeVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !A1.crafted && !v38.p(A1)) {
            if (mk7.w1(this.a).r4.D0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                        return true;
                    }
                }
            }
            if (G1(this.a, gj3.n(A1.owner_id))) {
                dc7 dc7Var = this.E2;
                if (dc7Var != null) {
                    TLRPC.Message message = dc7Var.k;
                    if (message != null) {
                        aec aecVar = message.action;
                        if (aecVar instanceof ygc) {
                            i = ((ygc) aecVar).can_craft_at;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    voc vocVar = this.C2;
                    if (vocVar != null && (vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                        i = vocVar.can_craft_at;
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

    public final void c2(long j, ubf ubfVar) {
        TLRPC.Message message;
        long j2;
        voc vocVar = this.C2;
        if (vocVar != null && (vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = vocVar.transfer_stars;
        } else {
            dc7 dc7Var = this.E2;
            if (dc7Var != null && (message = dc7Var.k) != null) {
                aec aecVar = message.action;
                if (aecVar instanceof ygc) {
                    ygc ygcVar = (ygc) aecVar;
                    if (ygcVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        j2 = ygcVar.transfer_stars;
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
        b2(j, j2, null, true, ubfVar);
    }

    public final boolean d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.d1():boolean");
    }

    public final void d2() {
        w9c t1;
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
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 == null && (t1 = t1()) != null) {
            dc7 dc7Var = this.E2;
            long j4 = this.R1;
            if (dc7Var != null) {
                aec aecVar = dc7Var.k.action;
                if (aecVar instanceof ugc) {
                    ugc ugcVar = (ugc) aecVar;
                    j2 = ugcVar.gift.id;
                    j3 = ugcVar.upgrade_stars;
                    z = ugcVar.name_hidden;
                    TLRPC.TL_textWithEntities tL_textWithEntities = ugcVar.message;
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j = 0;
                    z3 = ugcVar.peer instanceof hlc;
                    str = ugcVar.prepaid_upgrade_hash;
                    if (ugcVar.prepaid_upgrade) {
                        if (gj3.n(ugcVar.from_id) != this.E2.d1()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = ugcVar.upgrade_separate;
                    }
                } else {
                    return;
                }
            } else {
                j = 0;
                voc vocVar = this.C2;
                if (vocVar != null) {
                    TL_stars.StarGift starGift = vocVar.gift;
                    j2 = starGift.id;
                    j3 = vocVar.upgrade_stars;
                    if ((starGift instanceof TL_stars.TL_starGift) && vocVar.name_hidden) {
                        z = true;
                    } else {
                        z = false;
                    }
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = vocVar.message;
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
                    voc vocVar2 = this.C2;
                    str = vocVar2.prepaid_upgrade_hash;
                    z4 = vocVar2.upgrade_separate;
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
                textView.setText(fj6.M0(i, null));
            } else if (z2) {
                textView.setText(fj6.M0(2131750276, null));
            } else {
                textView.setText(fj6.M0(2131750277, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            ki2 ki2Var = this.t2;
            ki2Var.a(z5, false);
            if (this.s3 != null) {
                if (j3 > j || this.w3 != null) {
                    e2();
                    return;
                }
            } else {
                h7b.v(this.a, false).H(j2, new i1b(this, (byte) 2));
            }
            if (j3 <= j && this.w3 == null) {
                this.v3 = true;
                ?? tLMethod = new TLMethod();
                if (!TextUtils.isEmpty(str)) {
                    ?? tLObject = new TLObject();
                    tLObject.hash = str;
                    tLObject.peer = mk7.w1(this.a).n1(j4);
                    tLMethod.invoice = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.keep_original_details = ki2Var.a.q;
                    tLObject2.stargift = t1;
                    tLMethod.invoice = tLObject2;
                }
                JSONObject u = ny0.u(this.K0, false);
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new u2b(this, (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.M3;
        r4b r4bVar = this.Z1;
        boolean z = true;
        if (i == i3) {
            if (this.D2 == ((y6b) objArr[1])) {
                u3b u3bVar = r4bVar.Q;
                if (u3bVar == null || !u3bVar.m0) {
                    G2();
                }
            }
        } else if (i == ex7.i4) {
            r4bVar.setInWallet((this.j3 == null && this.g3 == null && B2(A1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        fn9 fn9Var = this.X2;
        if (fn9Var != null) {
            fn9Var.b();
            this.X2 = null;
        }
        o41.h(this.c);
        h4b h4bVar = this.M2;
        if (h4bVar != null) {
            h4bVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        boolean z;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        ukc ukcVar;
        if (this.j3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            if (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (ukcVar = A1.host_id) == null || gj3.n(ukcVar) != t9f.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = d38.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && mk7.w1(i).r4.D0.f)) {
                long n = gj3.n(A12.owner_id);
                if ((n == 0 || n != t9f.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.e2():void");
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            if (this.g3 != null || H1(A1) || E1(A1) || (v38.B(A1) && F1(this.a, gj3.n(A1.owner_id)))) {
                ss ssVar = mk7.w1(this.a).r4;
                if (ssVar.D0.f) {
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
            obj.a = fj6.M0(2131749780, null);
            obj.b = true;
            obj.e = new q2b(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            a45 a45Var = new a45(context, i, false, ml0.a(i).b(), null, obj, this.K0);
            a45[] a45VarArr = {a45Var};
            a45Var.show();
        }
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.g2 && this.H2 && this.G2 != null && A1 != null && A1.resell_amount != null && z1() == t9f.h(this.a).e() && !D1(this.a, A1) && !H1(A1)) {
            return true;
        }
        return false;
    }

    public final void g2(ArrayList arrayList, int i, wy6 wy6Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        wq2 wq2Var = new wq2(this, arrayList, i, wy6Var, (byte) 8);
        wy6 wy6Var2 = new wy6(this, tL_starGiftUnique, wy6Var, (byte) 16);
        int i2 = this.a;
        c F = c.F(i2);
        long e = t9f.h(i2).e();
        o1b o1bVar = new o1b(wq2Var, wy6Var2, (byte) 5);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(i2).n1(e);
        tLMethod.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new kc5(this, o1bVar, F, i2, e, tL_starGiftUnique, wq2Var, wy6Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = fj6.M0(2131750144, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(fj6.M0(2131747337, null), new r2b(this, A1, (byte) 1));
        }
        nu8.z(null, 2131752532, alertDialog$Builder, null);
    }

    @Override
    public v41 i() {
        return new v41(this.m2, this.K0);
    }

    public final void i1(long j, lid lidVar, long j2, e21 e21Var, a45 a45Var) {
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
            e21Var.d();
            z1b z1bVar = new z1b(this, j2, e21Var, j, A1, I2, a45Var, z, r1);
            if (lidVar != null) {
                z1bVar.a(lidVar);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = mk7.w1(this.a).n1(j);
            tLMethod.slug = A1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(this, e21Var, a45Var, z1bVar, (byte) 15));
        }
    }

    public final SpannableStringBuilder i2(ukc ukcVar) {
        if (ukcVar != null) {
            String q = gj3.q(mk7.w1(this.a).f2(gj3.n(ukcVar)));
            if (!TextUtils.isEmpty(q)) {
                return nm.S2(fj6.a0(null, null, 2131749920, h50.i("@", q)), -1, 0, new c1b(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    public final void j1(long j, ubf ubfVar) {
        TLRPC.Message message;
        long n;
        long j2;
        w9c t1 = t1();
        if (t1 != null) {
            voc vocVar = this.C2;
            if (vocVar != null && (vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = vocVar.transfer_stars;
                n = this.R1;
            } else {
                dc7 dc7Var = this.E2;
                if (dc7Var != null && (message = dc7Var.k) != null) {
                    aec aecVar = message.action;
                    if (aecVar instanceof ygc) {
                        ygc ygcVar = (ygc) aecVar;
                        n = gj3.n(ygcVar.gift.owner_id);
                        j2 = ygcVar.transfer_stars;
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
                tLMethod.to_id = mk7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ex6(this, ubfVar, j, j3, (byte) 2));
                return;
            }
            h7b v = h7b.v(this.a, false);
            if (!v.e) {
                v.o(new hb9(this, v, j, ubfVar, (byte) 3));
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.stargift = t1;
            tLObject.to_id = mk7.w1(this.a).n1(j);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.invoice = tLObject;
            JSONObject u = ny0.u(this.K0, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod2.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new ch5(this, (o7c) tLObject, j, j3, ubfVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return i2(starGift.released_by);
        }
        return null;
    }

    public final void k1() {
        w9c t1;
        long j;
        w61 w61Var = this.e2;
        if (!w61Var.U && (t1 = t1()) != null) {
            dc7 dc7Var = this.E2;
            String str = null;
            long j2 = 0;
            if (dc7Var != null) {
                aec aecVar = dc7Var.k.action;
                if (aecVar instanceof ugc) {
                    ugc ugcVar = (ugc) aecVar;
                    j = ugcVar.upgrade_stars;
                    if (j <= 0) {
                        str = ugcVar.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            } else {
                voc vocVar = this.C2;
                if (vocVar != null) {
                    j = vocVar.upgrade_stars;
                    if (j <= 0) {
                        str = vocVar.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0 || this.w3 != null) {
                w61Var.setLoading(true);
                ki2 ki2Var = this.t2;
                if (i > 0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.keep_original_details = ki2Var.a.q;
                    tLMethod.stargift = t1;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sua(this, t1, (byte) 4));
                    return;
                }
                int i2 = 0;
                h7b v = h7b.v(this.a, false);
                if (!v.e) {
                    v.o(new o1b(this, v, (byte) 3));
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.form_id = this.w3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLObject = new TLObject();
                    tLObject.hash = str;
                    tLObject.peer = mk7.w1(this.a).n1(this.R1);
                    tLMethod2.invoice = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.keep_original_details = ki2Var.a.q;
                    tLObject2.stargift = t1;
                    tLMethod2.invoice = tLObject2;
                }
                ArrayList<ddc> arrayList = this.w3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    ddc ddcVar = arrayList.get(i2);
                    i2++;
                    j2 += ddcVar.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new wu0(this, str, t1, j2, (byte) 6));
            }
        }
    }

    @Override
    public final void l0() {
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
    }

    public final void l2(defpackage.dc7 r59, defpackage.z6b r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.l2(dc7, z6b):void");
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            F(yle.b5);
            r4b r4bVar = this.Z1;
            if (r4bVar != null) {
                r4bVar.l();
            }
            to2 to2Var = this.e3;
            if (to2Var != null) {
                Drawable drawable = to2Var.c;
                if (drawable instanceof s4b) {
                    ((s4b) drawable).d.setColor(yle.u0(yle.xi, this.K0));
                    w61 w61Var = this.e2;
                    if (w61Var != null) {
                        w61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void m2(defpackage.voc r36, defpackage.z6b r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.m2(voc, z6b):void");
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, z6b z6bVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        h4b h4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = z6bVar;
        if (this.j3 == null && tL_starGiftUnique.resell_amount != null && !F1(this.a, gj3.n(tL_starGiftUnique.owner_id)) && !D1(this.a, tL_starGiftUnique) && !H1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.H2 = z;
        if (!this.N2 && (h4bVar = this.M2) != null && h4bVar.o && (tL_starGiftUnique2 = h4bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            h4bVar.a();
            this.M2 = null;
            r4b r4bVar = this.Z1;
            r4bVar.b.setAlpha(1.0f);
            r4bVar.c.setAlpha(0.0f);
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
        od6 od6Var = this.b2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            od6Var.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str3, (byte) 3), null), true, nm.M(2.6666667f), nm.M(0.66f)));
            od6Var.setVisibility(0);
            ane.X(od6Var, yle.k5, this.K0);
        } else {
            f = 0.66f;
            od6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        od6 od6Var2 = this.d2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            od6Var2.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str3, (byte) 4), null), true, nm.M(2.6666667f), nm.M(f)));
            od6Var2.setVisibility(0);
        } else {
            od6Var2.setVisibility(8);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new b1b(this, (byte) 18));
        }
        boolean g1 = g1();
        w61 w61Var = this.f2;
        if (w61Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != g1) {
            if (g1) {
                i = 0;
            }
            w61Var.setVisibility(i);
            e3b e3bVar = this.a2;
            int paddingLeft = e3bVar.getPaddingLeft();
            int paddingTop = e3bVar.getPaddingTop();
            int paddingRight = e3bVar.getPaddingRight();
            if (g1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            e3bVar.setPadding(paddingLeft, paddingTop, paddingRight, nm.M(f2));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.o2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.M3);
        ex7.f(this.a).b(this, ex7.i4);
    }

    @Override
    public final void onBackPressed() {
        r4b r4bVar;
        u3b u3bVar;
        if (this.c3.c(4) && (r4bVar = this.Z1) != null && (u3bVar = r4bVar.Q) != null) {
            if (u3bVar.m0) {
                return;
            }
            if (u3bVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.x2 && this.c3.b > 0 && !this.e2.U && !this.r3) {
            dc7 dc7Var = this.E2;
            if (dc7Var != null) {
                l2(dc7Var, null);
            } else {
                voc vocVar = this.C2;
                if (vocVar != null) {
                    m2(vocVar, this.D2);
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
        ex7.f(this.a).n(this, ex7.M3);
        ex7.f(this.a).n(this, ex7.i4);
    }

    public final long p1() {
        ukc ukcVar;
        dc7 dc7Var = this.E2;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message != null) {
                aec aecVar = message.action;
                if (aecVar instanceof ugc) {
                    ukc ukcVar2 = ((ugc) aecVar).peer;
                    if (ukcVar2 != null) {
                        return gj3.n(ukcVar2);
                    }
                    if (dc7Var.c4()) {
                        return dc7.E0(this.E2.k);
                    }
                    return t9f.h(this.a).e();
                } else if (aecVar instanceof ygc) {
                    ygc ygcVar = (ygc) aecVar;
                    TL_stars.StarGift starGift = ygcVar.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (ukcVar = starGift.owner_id) != null) {
                        return gj3.n(ukcVar);
                    }
                    ukc ukcVar3 = ygcVar.peer;
                    if (ukcVar3 != null) {
                        return gj3.n(ukcVar3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        voc vocVar = this.C2;
        if (vocVar != null) {
            TL_stars.StarGift starGift2 = vocVar.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return gj3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.R1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
        if (tL_starGiftUnique != null) {
            return gj3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        vk vkVar = vk.b;
        CharSequence charSequence = null;
        w61 w61Var = this.e2;
        if (z) {
            w61Var.i(l9b.B1(l9b.d1(fj6.a0(null, null, 2131745674, tL_starGiftUnique.getResellAmount(vkVar).d()), true), true), !this.f3, true);
            if (!v38.p(tL_starGiftUnique)) {
                charSequence = l9b.b1(fj6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            w61Var.g(charSequence, !this.f3);
            return;
        }
        w61Var.i(l9b.b1(fj6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        uk resellAmount2 = tL_starGiftUnique.getResellAmount(vkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && v38.g(this.a, tL_starGiftUnique, z1())) {
            charSequence = l9b.B1(l9b.d1(fj6.a0(null, null, 2131745675, resellAmount2.d()), true), true);
        }
        w61Var.g(charSequence, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        dc7 dc7Var = this.E2;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message == null) {
                return null;
            }
            aec aecVar = message.action;
            if (aecVar instanceof ugc) {
                return ((ugc) aecVar).gift;
            }
            if (aecVar instanceof ygc) {
                return ((ygc) aecVar).gift;
            }
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                return vocVar.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        r4b r4bVar = this.Z1;
        r4bVar.S = true;
        e3b e3bVar = this.a2;
        e3bVar.setPadding(e3bVar.getPaddingLeft(), nm.M(18.0f), e3bVar.getPaddingRight(), e3bVar.getPaddingBottom());
        jhe jheVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jheVar.getLayoutParams();
        marginLayoutParams.bottomMargin = nm.M(9.33f);
        jheVar.setLayoutParams(marginLayoutParams);
        r4bVar.d[0].setOnClickListener(new o2b(this, (byte) 5));
        od6 od6Var = r4bVar.H[0];
        if (od6Var != null) {
            od6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return zt6.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            ?? tLObject = new TLObject();
            tLObject.user_id = t9f.h(this.a).e();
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
        k45 k45Var;
        k45 k45Var2;
        k45 k45Var3;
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
            z6b z6bVar = this.D2;
            if (z6bVar != null && i2 >= 0 && i2 < z6bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    k45Var = this.X1;
                } else {
                    k45Var = this.W1;
                }
                if (k45Var != null) {
                    if (obj instanceof voc) {
                        if (z) {
                            k45Var3 = this.X1;
                        } else {
                            k45Var3 = this.W1;
                        }
                        if (l1(k45Var3.C2, (voc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            k45Var2 = this.X1;
                        } else {
                            k45Var2 = this.W1;
                        }
                        if (m1(k45Var2.G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                k45 k45Var4 = new k45(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    k45Var4.q2();
                }
                em9 em9Var = this.Q2;
                if (em9Var != null) {
                    k45Var4.Q2 = em9Var;
                }
                if (this.g2) {
                    k45Var4.g2 = true;
                }
                if (obj instanceof voc) {
                    k45Var4.m2((voc) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    k45Var4.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                nm.F2(k45Var4.b);
                if (z) {
                    this.X1 = k45Var4;
                } else {
                    this.W1 = k45Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        dc7 dc7Var;
        TLRPC.Message message;
        String str;
        if (mk7.w1(this.a).B2()) {
            csg.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new pc8((ax7) this, (Object) nftitem, str, (byte) 21));
        }
        if (this.F2 != null && this.G2 == null) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(500L);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new sua(this, zeVar, (byte) 2));
        } else if (this.C2 == null && (dc7Var = this.E2) != null && (message = dc7Var.k) != null) {
            aec aecVar = message.action;
            if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                if (ugcVar.upgraded) {
                    if (ugcVar.upgrade_msg_id != 0) {
                        ze zeVar2 = new ze(3, null, getContext());
                        zeVar2.r(500L);
                        y1e y1eVar = new y1e();
                        y1eVar.id.add(mk7.l1(ugcVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(y1eVar, new pc8(this, ugcVar, zeVar2, (byte) 20));
                        return;
                    } else if (t1() != null) {
                        ze zeVar3 = new ze(3, null, getContext());
                        zeVar3.r(500L);
                        h7b.v(this.a, false).J(t1(), new yn9(this, zeVar3, (byte) 13));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final w9c t1() {
        TLRPC.Message message;
        long E0;
        TLRPC.Message message2;
        long E02;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            ?? tLObject = new TLObject();
            tLObject.peer = mk7.w1(this.a).n1(j);
            dc7 dc7Var = this.E2;
            if (dc7Var != null && (message3 = dc7Var.k) != null) {
                aec aecVar = message3.action;
                if (aecVar instanceof ugc) {
                    ugc ugcVar = (ugc) aecVar;
                    if ((ugcVar.flags & 4096) == 0) {
                        return null;
                    }
                    tLObject.saved_id = ugcVar.saved_id;
                    return tLObject;
                } else if (!(aecVar instanceof ygc)) {
                    return null;
                } else {
                    ygc ygcVar = (ygc) aecVar;
                    if ((ygcVar.flags & 128) == 0) {
                        return null;
                    }
                    tLObject.saved_id = ygcVar.saved_id;
                    return tLObject;
                }
            }
            voc vocVar = this.C2;
            if (vocVar != null) {
                if ((vocVar.flags & 2048) == 0) {
                    return null;
                }
                tLObject.saved_id = vocVar.saved_id;
                return tLObject;
            } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
                ?? tLObject2 = new TLObject();
                tLObject2.slug = this.F2;
                return tLObject2;
            } else {
                return tLObject;
            }
        }
        dc7 dc7Var2 = this.E2;
        if (dc7Var2 != null && (message2 = dc7Var2.k) != null) {
            aec aecVar2 = message2.action;
            if ((aecVar2 instanceof ugc) && (aecVar2.flags & 4096) != 0) {
                ugc ugcVar2 = (ugc) aecVar2;
                ?? tLObject3 = new TLObject();
                mk7 w1 = mk7.w1(this.a);
                ukc ukcVar = ugcVar2.peer;
                if (ukcVar != null) {
                    E02 = gj3.n(ukcVar);
                } else {
                    E02 = dc7.E0(this.E2.k);
                }
                tLObject3.peer = w1.n1(E02);
                tLObject3.saved_id = ugcVar2.saved_id;
                return tLObject3;
            }
        }
        if (dc7Var2 != null && (message = dc7Var2.k) != null) {
            aec aecVar3 = message.action;
            if ((aecVar3 instanceof ygc) && (aecVar3.flags & 128) != 0) {
                ygc ygcVar2 = (ygc) aecVar3;
                ?? tLObject4 = new TLObject();
                mk7 w12 = mk7.w1(this.a);
                ukc ukcVar2 = ygcVar2.peer;
                if (ukcVar2 != null) {
                    E0 = gj3.n(ukcVar2);
                } else {
                    E0 = dc7.E0(this.E2.k);
                }
                tLObject4.peer = w12.n1(E0);
                tLObject4.saved_id = ygcVar2.saved_id;
                return tLObject4;
            }
        }
        ?? tLObject5 = new TLObject();
        dc7 dc7Var3 = this.E2;
        if (dc7Var3 != null) {
            TLRPC.Message message4 = dc7Var3.k;
            if (message4 != null) {
                aec aecVar4 = message4.action;
                if ((aecVar4 instanceof ugc) && (aecVar4.flags & 32768) != 0) {
                    tLObject5.msg_id = ((ugc) aecVar4).gift_msg_id;
                    return tLObject5;
                }
            }
            tLObject5.msg_id = dc7Var3.j1();
            return tLObject5;
        }
        voc vocVar2 = this.C2;
        if (vocVar2 != null) {
            tLObject5.msg_id = vocVar2.msg_id;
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
        ukc ukcVar = A1.owner_id;
        if (ukcVar == null) {
            ukcVar = A1.host_id;
        }
        long n = gj3.n(ukcVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(fj6.a0(null, null, 2131749699, zt6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749701, null));
        if (n == t9f.h(this.a).e() && !t9f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            to2 to2Var = this.Y2;
            if (to2Var == null) {
                to2Var = new to2(2131232258, 0);
                this.Y2 = to2Var;
            }
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        w61 w61Var = this.e2;
        w61Var.i(spannableStringBuilder, true, true);
        w61Var.g(null, true);
        w61Var.setOnClickListener(new b1b(this, (byte) 14));
        this.Z1.setWearPreview(mk7.w1(this.a).f2(n));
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
            return mk7.w1(this.a).S2 + "/nft/" + q1.slug;
        }
        return null;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new y73(), getContext());
        String M0 = fj6.M0(2131749618, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(fj6.M0(2131749620, null));
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        z6b z6bVar = this.D2;
        if (z6bVar != null) {
            voc vocVar = this.C2;
            if (vocVar != null) {
                indexOf = z6bVar.indexOf(vocVar);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    indexOf = z6bVar.indexOf(tL_starGiftUnique);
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
                if (obj instanceof voc) {
                    voc vocVar2 = this.C2;
                    if (vocVar2 != null) {
                        if (l1(vocVar2, (voc) obj)) {
                            return i;
                        }
                    }
                    if (q1 != null) {
                        TL_stars.StarGift starGift = ((voc) obj).gift;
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
        w9c t1 = t1();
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

    public final voc w1(boolean z) {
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
            z6b z6bVar = this.D2;
            if (z6bVar != null && i2 >= 0 && i2 < z6bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof voc) {
                return (voc) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new o35(this.a, gj3.n(A1.owner_id), new f1b(this, (byte) 6), this.K0, context, A1).show();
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
            z6b z6bVar = this.D2;
            if (z6bVar != null && i2 >= 0 && i2 < z6bVar.e()) {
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
        t61 t61Var;
        float primaryHorizontal;
        int i;
        an5 an5Var = this.C3;
        if ((an5Var == null || !an5Var.c0 || this.D3 != view) && view != null) {
            if (z) {
                if (view instanceof bwa) {
                    bwa bwaVar = (bwa) view;
                    primaryHorizontal = (bwaVar.getRightDrawableWidth() / 2.0f) + bwaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof bwa) {
                    layout = ((bwa) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        t61[] t61VarArr = (t61[]) spanned.getSpans(0, spanned.length(), t61.class);
                        if (t61VarArr != null && t61VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(t61VarArr[t61VarArr.length - 1])) + view.getPaddingLeft() + (t61Var.a() / 2.0f);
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
            h3b h3bVar = this.S1;
            h3bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            an5 an5Var2 = this.C3;
            if (an5Var2 != null) {
                an5Var2.f(true);
                this.C3 = null;
            }
            an5 an5Var3 = new an5(getContext(), 3);
            an5Var3.r(!z);
            an5Var3.v(charSequence);
            an5Var3.q(0.0f, (iArr2[0] + primaryHorizontal) - (nm.M(16.0f) + this.v0));
            float M = (iArr2[1] - nm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            an5Var3.setTranslationY(M + nm.M(i + 4.33f));
            an5Var3.d = 3000L;
            an5Var3.setPadding(nm.M(16.0f) + this.v0, 0, nm.M(16.0f) + this.v0, 0);
            an5Var3.u0 = new ni(an5Var3, (byte) 8);
            an5Var3.y();
            h3bVar.addView(an5Var3, euh.c(100.0f, -1));
            this.C3 = an5Var3;
            this.D3 = view;
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new a48(this.a, gj3.n(A1.owner_id), new f1b(this, (byte) 3), this.K0, context, A1).show();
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
        return t9f.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = y69.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(64.0f);
        int i4 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i4, this.K0));
        wme M2 = ane.M(i4);
        ule uleVar = this.K0;
        frameLayout.setBackground(I);
        ane.j(frameLayout, I, M2, null, uleVar);
        j.addView(frameLayout, euh.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624304, 42, 42, null);
        frameLayout.addView((View) imageView, euh.r(64, 64, 17));
        imageView.d();
        TextView b = s3i.b(context, 20.0f, yle.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749871;
        } else {
            i2 = 2131749777;
        }
        b.setText(fj6.M0(i2, null));
        j.addView(b, euh.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = s3i.b(context, 14.0f, yle.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749872;
        } else {
            i3 = 2131749778;
        }
        b2.setText(fj6.a0(null, null, i3, fj6.c0(Math.max(10, i))));
        j.addView(b2, euh.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        alertDialog$Builder.o();
    }
}
