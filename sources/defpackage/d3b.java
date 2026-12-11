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
public class d3b extends wz0 implements nu7 {
    public g5b A2;
    public ca7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public o2b J2;
    public boolean K2;
    public o1b L2;
    public zj9 M2;
    public final int[] N2;
    public final long O1;
    public wy0 O2;
    public final p1b P1;
    public int P2;
    public final l1b Q1;
    public String Q2;
    public final an4 R1;
    public zk9 R2;
    public final View S1;
    public wo2 S2;
    public o25 T1;
    public boolean T2;
    public o25 U1;
    public e1b U2;
    public final n1b V1;
    public Float V2;
    public final z2b W1;
    public e2b W2;
    public final m1b X1;
    public ValueAnimator X2;
    public final hc6 Y1;
    public wo2 Y2;
    public final qrb Z1;
    public boolean Z2;
    public final hc6 a2;
    public TL_wallet.nftItem a3;
    public final l61 b2;
    public qyc b3;
    public final l61 c2;
    public ryc c3;
    public boolean d2;
    public TL_wallet.walletTransaction d3;
    public d25 e2;
    public final LinearLayout e3;
    public final FrameLayout f2;
    public final TextView f3;
    public final hc6 g2;
    public final TextView g3;
    public final FrameLayout h2;
    public View h3;
    public final View i2;
    public p19 i3;
    public final FrameLayout j2;
    public boolean j3;
    public b3b k2;
    public Boolean k3;
    public boolean l2;
    public boolean l3;
    public final m1b m2;
    public ArrayList m3;
    public final dc[] n2;
    public ArrayList n3;
    public final View o2;
    public ArrayList o3;
    public final LinearLayout p2;
    public boolean p3;
    public final mi2 q2;
    public TLRPC.PaymentForm q3;
    public final TextView r2;
    public final wo2[] r3;
    public final LinearLayout s2;
    public final nza s3;
    public final mi2 t2;
    public int t3;
    public boolean u2;
    public Boolean u3;
    public final m1b v2;
    public boolean v3;
    public final TextView w2;
    public xl5 w3;
    public final m1b x2;
    public View x3;
    public boolean y2;
    public TL_stars.SavedStarGift z2;

    public d3b(Context context, int i, long j, ewb ewbVar, View view) {
        super(context, null, false, false, ewbVar);
        this.l2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new e2b(0, 0);
        this.Z2 = true;
        this.r3 = new wo2[1];
        this.s3 = new nza(this, (byte) 14);
        this.v3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, am.M(82.0f) / (am.q.y + am.m));
        this.w = true;
        this.b = new u76((byte) 26, context, this);
        p1b p1bVar = new p1b(this, context);
        this.P1 = p1bVar;
        l1b l1bVar = new l1b(this, context);
        this.Q1 = l1bVar;
        l1bVar.setAdapter(new ko0((byte) 7, context, this));
        A2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = jwb.h5;
        hxb.h(i2, ewbVar, view2);
        FrameLayout.LayoutParams e = b1f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(l1bVar, b1f.e(-1, -1, 119));
        H(i2);
        am.E2(this.j1);
        p1bVar.addView(this.j1, b1f.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        m1b m1bVar = new m1b(this, context, (byte) 0);
        this.X1 = m1bVar;
        m1bVar.setOrientation(1);
        m1bVar.setPadding(am.M(14.0f) + this.s0, am.M(16.0f), am.M(14.0f) + this.s0, am.M(68.0f));
        p1bVar.addView(m1bVar, b1f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ku2.s(textView, 1, 40.0f);
        int i4 = jwb.Di;
        hxb.X(textView, i4, ewbVar);
        linearLayout.addView(textView, b1f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.z6, ewbVar);
        linearLayout.addView(textView2, b1f.t(-1, 20, 1, 0, 3, 0, 0));
        m1bVar.addView(linearLayout, b1f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        hc6 hc6Var = new hc6(context, ewbVar);
        this.Y1 = hc6Var;
        int i5 = jwb.q5;
        hxb.X(hc6Var, i5, ewbVar);
        hc6Var.setTextSize(1, 12.0f);
        hc6Var.setGravity(17);
        hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setDisablePaddingsOffsetY(true);
        m1bVar.addView(hc6Var, b1f.t(-2, -2, 1, 4, -2, 4, 16));
        hc6Var.setVisibility(8);
        qrb qrbVar = new qrb(context, ewbVar);
        this.Z1 = qrbVar;
        m1bVar.addView(qrbVar, b1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        this.a2 = hc6Var2;
        hxb.X(hc6Var2, i5, ewbVar);
        hc6Var2.setTextSize(1, 12.0f);
        hc6Var2.setGravity(17);
        hc6Var2.setLineSpacing(am.M(2.0f), 1.0f);
        hxb.G(hc6Var2, i4, ewbVar);
        hc6Var2.setDisablePaddingsOffsetY(true);
        hc6Var2.setPadding(am.M(5.0f), 0, am.M(5.0f), 0);
        m1bVar.addView(hc6Var2, b1f.t(-2, -2, 1, 4, 2, 4, 8));
        hc6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = jwb.i6;
        pg0 Y = jwb.Y(jwb.w0(i6, ewbVar), 21, 21);
        dxb M = hxb.M(i6);
        linearLayout2.setBackground(Y);
        hxb.j(linearLayout2, Y, null, M, ewbVar);
        mi2 mi2Var = new mi2(24, ewbVar, context);
        this.t2 = mi2Var;
        int i7 = jwb.h7;
        int i8 = jwb.j7;
        int i9 = jwb.k7;
        mi2Var.b(i7, i8, i9);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = jwb.j5;
        hxb.X(textView3, i10, ewbVar);
        ku2.q(14.0f, 1, 2131750344, textView3, null);
        linearLayout2.addView(textView3, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        m1bVar.addView(linearLayout2, b1f.t(-2, -2, 1, 0, -4, 0, 4));
        n7f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new lza(this, (byte) 25));
        linearLayout2.setVisibility(8);
        m1b m1bVar2 = new m1b(this, context, (byte) 1);
        this.m2 = m1bVar2;
        m1bVar2.setOrientation(1);
        m1bVar2.setPadding(am.M(4.0f) + this.s0, am.M(24.0f), am.M(4.0f) + this.s0, am.M(66.0f));
        p1bVar.addView(m1bVar2, b1f.e(-1, -1, 55));
        this.n2 = r6;
        dc dcVar = new dc(ewbVar, context, false);
        dcVar.a(2131231829, jh6.M0(2131749806, null), jh6.M0(2131749322, null));
        m1bVar2.addView(r6[0], b1f.o(-1, -2));
        dc dcVar2 = new dc(ewbVar, context, false);
        dcVar2.a(2131231825, jh6.M0(2131749800, null), jh6.M0(2131749320, null));
        m1bVar2.addView(r6[1], b1f.o(-1, -2));
        dc dcVar3 = new dc(ewbVar, context, false);
        dc[] dcVarArr = {dcVar, dcVar2, dcVar3};
        dcVar3.a(2131231932, jh6.M0(2131749317, null), jh6.M0(2131749318, null));
        m1bVar2.addView(dcVarArr[2], b1f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = jwb.d7;
        hxb.h(i11, ewbVar, view3);
        m1bVar2.addView(view3, b1f.n(1.0f / am.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        linearLayout3.setOrientation(0);
        pg0 Y2 = jwb.Y(jwb.w0(i6, ewbVar), 6, 6);
        dxb M2 = hxb.M(i6);
        linearLayout3.setBackground(Y2);
        hxb.j(linearLayout3, Y2, null, M2, ewbVar);
        mi2 mi2Var2 = new mi2(24, ewbVar, context);
        this.q2 = mi2Var2;
        mi2Var2.b(i7, i8, i9);
        mi2Var2.setDrawUnchecked(true);
        mi2Var2.a(false, false);
        mi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(mi2Var2, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        hxb.X(textView4, i10, ewbVar);
        ku2.q(14.0f, 1, 2131750352, textView4, null);
        linearLayout3.addView(textView4, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        m1bVar2.addView(linearLayout3, b1f.t(-2, -2, 1, 0, 0, 0, 4));
        n7f.b(linearLayout3, 0.025f, 1.5f);
        m1b m1bVar3 = new m1b(this, context, (byte) 2);
        this.v2 = m1bVar3;
        m1bVar3.setOrientation(1);
        m1bVar3.setPadding(am.M(4.0f) + this.s0, am.M(20.0f), am.M(4.0f) + this.s0, am.M(66.0f));
        p1bVar.addView(m1bVar3, b1f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        hxb.X(textView5, i10, ewbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(am.o());
        m1bVar3.addView(textView5, b1f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        hxb.X(textView6, i10, ewbVar);
        textView6.setTextSize(1, 14.0f);
        gp9.q(textView6, 17, null, 2131749775);
        m1bVar3.addView(textView6, b1f.t(-1, -2, 7, 20, 6, 20, 24));
        dc dcVar4 = new dc(ewbVar, context, false);
        dcVar4.a(2131231829, jh6.M0(2131749781, null), jh6.M0(2131749782, null));
        m1bVar3.addView(r6[0], b1f.o(-1, -2));
        dc dcVar5 = new dc(ewbVar, context, false);
        dcVar5.a(2131231807, jh6.M0(2131749779, null), jh6.M0(2131749780, null));
        m1bVar3.addView(r6[1], b1f.o(-1, -2));
        dc dcVar6 = new dc(ewbVar, context, false);
        dc[] dcVarArr2 = {dcVar4, dcVar5, dcVar6};
        dcVar6.a(2131231919, jh6.M0(2131749777, null), jh6.M0(2131749778, null));
        m1bVar3.addView(dcVarArr2[2], b1f.o(-1, -2));
        m1b m1bVar4 = new m1b(this, context, (byte) 3);
        this.x2 = m1bVar4;
        m1bVar4.setOrientation(1);
        m1bVar4.setPadding(am.M(4.0f) + this.s0, am.M(10.0f), am.M(4.0f) + this.s0, am.M(92.0f));
        p1bVar.addView(m1bVar4, b1f.e(-1, -1, 55));
        dc dcVar7 = new dc(ewbVar, context, false);
        dcVar7.a(2131231829, jh6.M0(2131749726, null), jh6.M0(2131749727, null));
        m1bVar4.addView(r7[0], b1f.o(-1, -2));
        dc dcVar8 = new dc(ewbVar, context, false);
        dcVar8.a(2131231881, jh6.M0(2131749724, null), jh6.M0(2131749725, null));
        m1bVar4.addView(r7[1], b1f.o(-1, -2));
        dc dcVar9 = new dc(ewbVar, context, false);
        dc[] dcVarArr3 = {dcVar7, dcVar8, dcVar9};
        dcVar9.a(2131231803, jh6.M0(2131749722, null), jh6.M0(2131749723, null));
        m1bVar4.addView(dcVarArr3[2], b1f.o(-1, -2));
        m1bVar.setAlpha(1.0f);
        m1bVar2.setAlpha(0.0f);
        m1bVar3.setAlpha(0.0f);
        m1bVar4.setAlpha(0.0f);
        z2b z2bVar = new z2b(context, ewbVar, new nza(this, (byte) 15), new lza(this, (byte) 26), new lza(this, (byte) 27), new lza(this, (byte) 28), new lza(this, (byte) 29), new w0b(this, (byte) 0), new w0b(this, (byte) 1), new w0b(this, (byte) 2));
        this.W1 = z2bVar;
        z2bVar.N.c.setOnClickListener(new lza(this, (byte) 22));
        int i12 = this.s0;
        z2bVar.setPadding(i12, 0, i12, 0);
        p1bVar.addView(z2bVar, b1f.e(-1, -2, 55));
        xs xsVar = this.i1;
        this.F1 = true;
        xsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        hxb.h(i2, ewbVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        hxb.h(i11, ewbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, b1f.a(-1.0f, 1.0f / am.p, 55));
        l61 i13 = gwb.i(24, ewbVar, context, true);
        this.b2 = i13;
        i13.i(jh6.M0(2131747489, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = am.M(14.0f) + this.s0;
        d.rightMargin = am.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        p1bVar.addView(frameLayout, b1f.e(-1, 72, 87));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        this.c2 = l61Var;
        l61Var.i(jh6.M0(2131749681, null), false, true);
        l61Var.setVisibility(8);
        l61Var.setOnClickListener(new lza(this, (byte) 23));
        FrameLayout.LayoutParams d2 = b1f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(l61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        hxb.h(i2, ewbVar, frameLayout2);
        hc6 hc6Var3 = new hc6(context, null);
        this.g2 = hc6Var3;
        hc6Var3.setTextSize(1, 12.0f);
        hxb.X(hc6Var3, i4, ewbVar);
        hxb.G(hc6Var3, i4, ewbVar);
        hc6Var3.setGravity(17);
        frameLayout2.addView(hc6Var3, b1f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        p1bVar.addView(frameLayout2, b1f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new ao7(this, (byte) 29));
        linearLayout3.setOnClickListener(new lza(this, (byte) 24));
        an4 an4Var = new an4(context);
        this.R1 = an4Var;
        p1bVar.addView(an4Var, b1f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(am.M(6.0f) + this.s0, 0, am.M(6.0f) + this.s0, 0);
        p1bVar.addView(frameLayout3, b1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        am.E2(this.k1);
        p1bVar.addView(this.k1, b1f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        n1b n1bVar = new n1b(context);
        this.V1 = n1bVar;
        p1bVar.addView(n1bVar, b1f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        am.n2(new ox9(n1bVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, TL_stars.StarGift starGift) {
        if (q08.p(starGift)) {
            fs fsVar = li7.s1(i).n4;
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !fsVar.s.f;
        }
        return false;
    }

    public static boolean C1(int i, long j) {
        if (j >= 0) {
            if (djc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return ve2.w(5, li7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean D1(int i, long j) {
        if (j >= 0) {
            if (djc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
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
        long n = fi3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(qrb qrbVar, String str, String str2, ewb ewbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return qrbVar.g(str, str2, null, null);
        }
        float M = am.M(14.0f);
        TextView i1bVar = new i1b(qrbVar.getContext(), M);
        i1bVar.setTypeface(am.q1("fonts/rmono.ttf"));
        int i = 0;
        i1bVar.setTextSize(0, M);
        i1bVar.setLineSpacing(am.M(2.0f), 1.0f);
        hxb.X(i1bVar, jwb.G6, ewbVar);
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
                spannableStringBuilder.setSpan(new pr4(jwb.y6, ewbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        i1bVar.setText(spannableStringBuilder);
        return qrbVar.d(i1bVar, str);
    }

    public static void U0(qrb qrbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = jh6.M0(2131750342, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = jh6.M0(2131750335, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = jh6.M0(2131750343, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        qrbVar.f(str, starGiftAttribute.name, v1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
            spannableStringBuilder.setSpan(new bb2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new wo2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new wo2(2131231169, 0), 0, spannableString2.length(), 33);
        am.L2(spannableStringBuilder, spannableString, "👌");
        am.L2(spannableStringBuilder, spannableString2, "👍");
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
        jh6 D0 = jh6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return jh6.a0(null, null, 2131742260, r0.format(date), D0.o0().format(date));
    }

    public static String p1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return xz6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return jh6.M0(2131750145, null);
        }
    }

    public static String v1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return jh6.M0(2131749384, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return jh6.M0(2131749385, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return jh6.M0(2131749387, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return jh6.M0(2131749386, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return ec.K0(i);
        } else {
            return "";
        }
    }

    @Override
    public final boolean A() {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final void A2() {
        boolean y1 = y1(false);
        l1b l1bVar = this.Q1;
        l1bVar.setPosition(y1 ? 1 : 0);
        l1bVar.B(false);
        if (this.A2 != null && !y1(true) && this.A2.e() < this.A2.c()) {
            this.A2.a();
        }
    }

    @Override
    public final boolean B() {
        if (this.W2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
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
                if (peer == null || fi3.n(peer) != djc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void B2() {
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

    public final TL_wallet.nftItem C2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (v2(x1)) {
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
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override
    public final int D0() {
        return am.M(12.0f);
    }

    @Override
    public final CharSequence E0() {
        return this.Q2;
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (zr8.A(tL_starGiftUnique) && q08.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.a3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || fi3.n(peer) != djc.h(this.a).e()) {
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
        l2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void H1(ce ceVar, ca7 ca7Var) {
        ceVar.dismiss();
        this.G2 = true;
        i2(ca7Var, null);
        super.show();
    }

    public final void I1(ce ceVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            ceVar.dismiss();
            this.I2 = true;
            k2(savedStarGift, null);
            super.show();
            return;
        }
        ceVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(2131624012, 36, jh6.M0(2131748279, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void J1(long j) {
        ik ikVar;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!this.b2.R && x1 != null && !A1(this.a, x1) && !E1(x1)) {
            if (q08.p(x1) && !li7.s1(this.a).n4.w0.f) {
                e S = LaunchActivity.S();
                dismiss();
                if (S != null) {
                    S.presentFragment(new cqb());
                }
            } else if (q08.p(x1)) {
                if (this.D2 != null && this.E2 && j != djc.h(this.a).e()) {
                    j15 j15Var = new j15(getContext(), this.H0, x1, j);
                    j15Var.A1 = new hp1(this, j15Var, x1, j, (byte) 9);
                    j15Var.show();
                    return;
                }
                Y0(x1, j, null, true, null);
            } else {
                if (x1.resale_ton_only) {
                    ikVar = ik.b;
                } else {
                    ikVar = ik.a;
                }
                ik ikVar2 = ikVar;
                if (this.D2 != null && this.E2 && j != djc.h(this.a).e()) {
                    j15 j15Var2 = new j15(getContext(), this.H0, x1, j);
                    j15Var2.A1 = new yp1(this, j15Var2, x1, j, ikVar2, (byte) 4);
                    j15Var2.show();
                    return;
                }
                this.b2.setLoading(true);
                o5b.u(this.a, ikVar2).E(x1, j, null, true, new tza(this, null, ikVar2, x1, j, null, true));
            }
        }
    }

    public final void K1() {
        e1b e1bVar = this.U2;
        if (e1bVar != null && !e1bVar.I) {
            e1bVar.dismiss();
        }
        String r1 = r1();
        e1b e1bVar2 = new e1b(this, getContext(), r1, r1, this.H0);
        this.U2 = e1bVar2;
        e1bVar2.j2 = new uj9(this, (byte) 10);
        e1bVar2.show();
    }

    public final void L1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.L1():void");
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
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new v0b(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                q08.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                gwb.x(null, 2131750641, m41.Y(), null);
            } else {
                m41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = jh6.M0(2131749841, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(am.M(24.0f), am.M(2.0f), am.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = jwb.j5;
            hxb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(am.V2(jh6.M0(2131749845, null)));
            linearLayout.addView(textView, b1f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (jh6.a0) {
                i2 = am.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = am.M(9.0f);
            if (jh6.a0) {
                M = 0;
            } else {
                M = am.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            hxb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (jh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(am.V2(jh6.M0(2131749844, null)));
            if (jh6.a0) {
                linearLayout2.addView(textView2, b1f.o(-1, -2));
                linearLayout2.addView(imageView, b1f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, b1f.o(-2, -2));
                linearLayout2.addView(textView2, b1f.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (jh6.a0) {
                i4 = am.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = am.M(9.0f);
            if (jh6.a0) {
                M2 = 0;
            } else {
                M2 = am.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            hxb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            hxb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (jh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(am.V2(jh6.M0(2131749843, null)));
            if (jh6.a0) {
                linearLayout3.addView(textView3, b1f.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, b1f.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, b1f.o(-2, -2));
                linearLayout3.addView(textView3, b1f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(jh6.M0(2131749840, null), new sma(this));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                hxb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (jh6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                gp9.q(textView4, i7 | 48, null, 2131749842);
                linearLayout.addView(textView4, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(jh6.M0(2131747489, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(ceVar);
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
        if (q08.A(x1)) {
            if (c1()) {
                S1();
                return;
            } else {
                q08.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                return;
            }
        }
        t7b.k1(getContext(), this.a, x1, new a1b(this, x1, (byte) 2), this.H0);
    }

    public final void O1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.O1():void");
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1() {
        if (djc.h(this.a).p() && (F1(this.a, x1()) || this.T2)) {
            y2(false);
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
        long n = fi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(jh6.a0(null, null, 2131749774, xz6.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131749776, null));
        if (!djc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.S2;
            if (wo2Var == null) {
                wo2Var = new wo2(2131232253, 0);
                this.S2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new lza(this, (byte) 10));
        this.W1.setWearPreview(li7.s1(this.a).b2(n));
        x2(2, true, null);
    }

    public final void Q1(boolean z) {
        int i;
        ca7 ca7Var = this.B2;
        int i2 = 0;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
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
            alertDialog$Builder.a.S = jh6.M0(2131749718, null);
            alertDialog$Builder.a.U = jh6.a0(null, null, 2131749719, jh6.x(i, true));
            j10.u(null, 2131747489, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(x1.gift_address) && !li7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = jh6.M0(2131749733, null);
            alertDialog$Builder2.a.U = jh6.M0(2131749734, null);
            j10.u(null, 2131747489, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, x1.gift_id, x1.getDocument(), x1.title);
            if (a1()) {
                b2b b2bVar = this.W1.N;
                TL_stars.TL_starGiftUnique x12 = x1();
                if (x12 == null) {
                    b2bVar.getClass();
                } else {
                    while (true) {
                        z1b[] z1bVarArr = b2bVar.n;
                        if (i2 >= z1bVarArr.length) {
                            break;
                        }
                        z1b z1bVar = z1bVarArr[i2];
                        TL_stars.StarGift starGift = z1bVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            z1bVar.a(x12, true);
                            break;
                        }
                        i2++;
                    }
                    b2bVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new sza(this, (byte) 1));
        if (this.R2 == null) {
            zk9 zk9Var = new zk9(this.a, x1.gift_id);
            this.R2 = zk9Var;
            zk9Var.a();
        }
        this.W1.N.setOnAddGift(new a1b(this, x1, (byte) 1));
        this.W1.N.setOnClose(new x0b(this, (byte) 1));
        x2(4, true, null);
    }

    public final void R1(long j) {
        if (j > 0 && rjc.c(li7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, am.V2(jh6.a0(null, null, 2131743316, fi3.s(j)))).k(false);
        } else {
            new a35(getContext(), this.a, j, null, new qza(this, (byte) 0)).show();
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && x1.fixed_sale) {
            if (!c1()) {
                return;
            }
            w08 w08Var = new w08(this.a, this.H0, new wza(this, r5, x1, (byte) 1), getContext());
            w08[] w08VarArr = {w08Var};
            ik ikVar = ik.b;
            long j = x1.getResellAmount(ikVar).b;
            w08Var.q1 = true;
            w08Var.r1 = j;
            w08Var.n1.setText(jh6.M0(2131750217, null));
            if (j > 0) {
                String b = hk.j(j, ikVar).b();
                EditTextBoldCursor editTextBoldCursor = w08Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                w08Var.s1 = true;
                editTextBoldCursor.setText(b);
                w08Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            w08Var.y0(w08Var.o1);
            w08VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = jh6.M0(2131750217, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131749591, null);
        alertDialog$Builder.j(jh6.M0(2131750387, null), new c0b(this, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public final void T1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!c1()) {
            return;
        }
        w08[] w08VarArr = {new w08(this.a, this.H0, new wza(this, w08VarArr, x1, (byte) 0), getContext())};
        fs fsVar = li7.s1(this.a).n4;
        w08 w08Var = w08VarArr[0];
        if (x1 != null && x1.onchain_sale) {
            z = x1.fixed_sale;
        } else {
            z = fsVar.t.f;
        }
        w08Var.t1 = z;
        if (!w08Var.q1) {
            TextView textView = w08Var.n1;
            if (z) {
                i = 2131749466;
            } else {
                i = 2131749453;
            }
            textView.setText(jh6.M0(i, null));
        }
        w08Var.y0(w08Var.o1);
        w08VarArr[0].show();
    }

    public final void U1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            ewb ewbVar = this.H0;
            l61 l61Var = this.b2;
            Objects.requireNonNull(l61Var);
            vn7 vn7Var = new vn7(l61Var, (byte) 6);
            m41 j = j();
            nza nzaVar = new nza(this, (byte) 7);
            HashMap hashMap = q08.a;
            if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = x1.slug;
                q08.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(x1.fixed_sale), ewbVar, vn7Var, j, new ma5(x1, context, i, ewbVar, q08.j(x1), nzaVar), null);
            }
        }
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        o2b o2bVar;
        boolean z2;
        Runnable runnable;
        Runnable ex8Var;
        i61[] i61VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = jh6.M0(2131750342, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = jh6.M0(2131750335, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = jh6.M0(2131750343, null);
            z = false;
        } else {
            return;
        }
        if (!this.K2 && ((o2bVar = this.J2) == null || !o2bVar.o)) {
            boolean[] zArr = new boolean[1];
            h61[] h61VarArr = new h61[1];
            Integer[] numArr = new Integer[1];
            String v1 = v1(starGiftAttribute.rarity, numArr);
            if (this.M2 != null && (n1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                ex8Var = new zpa(this, starGiftAttribute, (byte) 6);
            } else if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                ex8Var = new ex8(this, zArr, starGiftAttribute, h61VarArr, (byte) 26);
            } else {
                runnable = null;
                TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, v1, runnable, numArr[0]);
                h61VarArr[0] = (h61) ((nrb) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof nrb) {
                        nrb nrbVar = (nrb) childAt;
                        if (nrbVar.getChildCount() > 0 && (nrbVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) nrbVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (i61 i61Var : (i61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), i61.class)) {
                                    i61Var.n = am.M(1.0f);
                                    int w0 = jwb.w0(jwb.I6, this.H0);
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
                            textView.addOnLayoutChangeListener(new n0b(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), am.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        k91 k91Var = new k91(getContext(), jwb.w0(jwb.I6, this.H0));
                        k91Var.setContentDescription(jh6.M0(2131749689, null));
                        k91Var.setOnClickListener(new opa(f2, (byte) 5));
                        n7f.b(k91Var, 0.15f, 1.5f);
                        viewGroup.addView(k91Var, b1f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new kn3(runnable, (byte) 8));
                    return;
                }
                return;
            }
            runnable = ex8Var;
            TableRow f22 = this.Z1.f(M0, starGiftAttribute.name, v1, runnable, numArr[0]);
            h61VarArr[0] = (h61) ((nrb) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        t2b t2bVar = new t2b(getContext(), this.H0, new sza(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        qrb qrbVar = this.Z1;
        tableRow.addView(new prb(qrbVar, M0), layoutParams);
        tableRow.addView(new nrb(qrbVar, t2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        qrbVar.addView(tableRow);
        o2b o2bVar2 = this.J2;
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

    public final void V1(long j) {
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !rjc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == djc.h(this.a).e()) {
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
        ewb ewbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView, i3, ewbVar, mode);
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
        linearLayout.addView(imageView, b1f.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = jwb.r5;
        hxb.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232260);
            hxb.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, b1f.t(11, 11, 16, 5, 0, 2, 0));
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
        uh uhVar = new uh(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.Z = b;
        twoStepVerificationActivity.b0 = uhVar;
        twoStepVerificationActivity.a0 = o1();
        twoStepVerificationActivity.y0(new j0b(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            o5b.v(this.a, false).M(m1());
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
                    k2(savedStarGift2, this.A2);
                    this.m3 = null;
                    this.K2 = false;
                    g5b g5bVar = this.A2;
                    if (g5bVar != null) {
                        g5bVar.d();
                    } else {
                        o5b.v(this.a, false).M(this.O1);
                    }
                    am.f3(runnable);
                    return;
                }
            }
            if (this.A2 == null) {
                o5b.v(this.a, false).M(m1());
            }
            this.K2 = true;
            this.z2 = null;
            this.y2 = false;
            ca7 ca7Var = new ca7(this.a, message, false, false);
            ca7Var.N5();
            i2(ca7Var, this.A2);
            this.m3 = null;
            this.K2 = false;
            am.f3(runnable);
            return;
        }
        o5b.v(this.a, false).M(m1());
        dismiss();
    }

    public final void X1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.X1():void");
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j15 j15Var) {
        m41 j2;
        g5b g5bVar = this.A2;
        if (j15Var != null) {
            my0 my0Var = j15Var.c;
            am.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        q08.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new zza(this, j15Var, (byte) 0), j2, new a0b(this, j15Var, (byte) 0), new b0b(g5bVar, tL_starGiftUnique, (byte) 0));
    }

    public final void Y1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, xkc xkcVar) {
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
            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
            str = rjc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new d2b(getContext(), x1, user), b1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        hxb.X(textView, jwb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = jh6.K("Gift2TransferPriceText", (int) j2, ',', o1(), fi3.s(j));
            } else {
                a0 = jh6.a0(null, null, 2131749854, o1(), str);
            }
            V2 = am.V2(a0);
        }
        textView.setText(V2);
        linearLayout.addView(textView, b1f.t(-1, -2, 48, 24, 4, 24, 4));
        qrb qrbVar = new qrb(getContext(), this.H0);
        U0(qrbVar, o5b.i(x1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(qrbVar, o5b.i(x1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(qrbVar, o5b.i(x1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(x1.slug) && (x1.flags & 256) != 0) {
            mj0.h();
            qrbVar.g(jh6.M0(2131749338, null), j10.i("~", mj0.f(x1.value_currency, mj0.h().g(x1.value_currency), x1.value_amount, true)), null, null);
        }
        linearLayout.addView(qrbVar, b1f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = t7b.U0(jh6.a0(null, null, 2131749861, Integer.valueOf((int) j2)));
        } else {
            M0 = jh6.M0(2131749862, null);
        }
        alertDialog$Builder.j(M0, new z72(xkcVar, (byte) 3));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.V0 = z;
        ceVar.show();
    }

    public final boolean Z0() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (q1() == null) {
            return false;
        }
        ca7 ca7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (ca7Var != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean P3 = ca7Var.P3();
                if (ca7.B0(this.B2.k) == djc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) li7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                if (((z || (P3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !D1(this.a, fi3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g2 = ((int) li7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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

    public final void Z1(long j, xkc xkcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            ca7 ca7Var = this.B2;
            if (ca7Var != null && (message = ca7Var.k) != null) {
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
        Y1(j, j2, null, true, xkcVar);
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || x1.crafted || q08.p(x1) || !D1(this.a, fi3.n(x1.owner_id))) {
            return false;
        }
        ca7 ca7Var = this.B2;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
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
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 == null && (q1 = q1()) != null) {
            ca7 ca7Var = this.B2;
            long j4 = this.O1;
            if (ca7Var != null) {
                TLRPC.MessageAction messageAction = ca7Var.k.action;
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
                        if (fi3.n(tL_messageActionStarGift.from_id) != this.B2.a1()) {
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
                    i = 2131750353;
                } else {
                    i = 2131750354;
                }
                textView.setText(jh6.M0(i, null));
            } else if (z2) {
                textView.setText(jh6.M0(2131750351, null));
            } else {
                textView.setText(jh6.M0(2131750352, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            mi2 mi2Var = this.q2;
            mi2Var.a(z5, false);
            if (this.m3 != null) {
                if (j3 > j || this.q3 != null) {
                    b2();
                    return;
                }
            } else {
                o5b.v(this.a, false).H(j2, new qza(this, (byte) 2));
            }
            if (j3 <= j && this.q3 == null) {
                this.p3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = li7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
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
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new d1b(this, (byte) 0));
            }
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.b1():boolean");
    }

    public final void b2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.b2():void");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            if (this.a3 != null || E1(x1) || B1(x1) || (q08.A(x1) && C1(this.a, fi3.n(x1.owner_id)))) {
                fs fsVar = li7.s1(this.a).n4;
                if (fsVar.w0.f) {
                    if (fsVar.s.f || fsVar.t.f || E1(x1)) {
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
        if (!u2() && C2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
            ?? obj = new Object();
            obj.a = jh6.M0(2131749855, null);
            obj.b = true;
            obj.e = new y0b(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            d25 d25Var = new d25(context, i, false, zk0.a(i).b(), null, obj, this.H0);
            d25[] d25VarArr = {d25Var};
            d25Var.show();
        }
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (this.d2 && this.E2 && this.D2 != null && x1 != null && x1.resell_amount != null && w1() == djc.h(this.a).e() && !A1(this.a, x1) && !E1(x1)) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.J3;
        z2b z2bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.A2 == ((f5b) objArr[1])) {
                b2b b2bVar = z2bVar.N;
                if (b2bVar == null || !b2bVar.i0) {
                    A2();
                }
            }
        } else if (i == ru7.e4) {
            z2bVar.setInWallet((this.d3 == null && this.a3 == null && v2(x1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.W2.c(4) && this.W1.N.i0) {
            return;
        }
        zk9 zk9Var = this.R2;
        if (zk9Var != null) {
            zk9Var.b();
            this.R2 = null;
        }
        o2b o2bVar = this.J2;
        if (o2bVar != null) {
            o2bVar.a();
        }
        super.dismiss();
    }

    public final void e1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = jh6.M0(2131750219, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131750220, null);
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            alertDialog$Builder.j(jh6.M0(2131747463, null), new z0b(this, x1, (byte) 1));
        }
        zr8.y(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder e2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = fi3.q(li7.s1(this.a).b2(fi3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return am.Q2(jh6.a0(null, null, 2131749995, j10.i("@", q)), -1, 0, new xza(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void f1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, d25 d25Var) {
        boolean z;
        TL_wallet.nftItem C2 = C2();
        TL_stars.TL_starGiftUnique x1 = x1();
        if (C2 != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
            if (this.a3 != null) {
                z = true;
            } else {
                z = false;
            }
            String o1 = o1();
            u11Var.d();
            m0b m0bVar = new m0b(this, j2, u11Var, j, x1, C2, d25Var, z, o1);
            if (stargiftdepositpayload != null) {
                m0bVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = li7.s1(this.a).j1(j);
            depositstargift.slug = x1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new sc((byte) 0), new wv0(this, u11Var, d25Var, m0bVar, (byte) 16));
        }
    }

    public final SpannableStringBuilder f2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return e2(starGift.released_by);
        }
        return null;
    }

    public final void g1(long j, xkc xkcVar) {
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
                ca7 ca7Var = this.B2;
                if (ca7Var != null && (message = ca7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = fi3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.to_id = li7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new wu6(this, xkcVar, j, j3, (byte) 2));
                return;
            }
            o5b v = o5b.v(this.a, false);
            if (!v.e) {
                v.o(new x89(this, v, j, xkcVar, (byte) 4));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = q1;
            tL_inputInvoiceStarGiftTransfer.to_id = li7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new nf5(this, tL_inputInvoiceStarGiftTransfer, j, j3, xkcVar));
        }
    }

    public final void h1() {
        TL_stars.InputSavedStarGift q1;
        long j;
        l61 l61Var = this.b2;
        if (!l61Var.R && (q1 = q1()) != null) {
            ca7 ca7Var = this.B2;
            String str = null;
            long j2 = 0;
            if (ca7Var != null) {
                TLRPC.MessageAction messageAction = ca7Var.k.action;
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
                l61Var.setLoading(true);
                mi2 mi2Var = this.q2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = mi2Var.a.q;
                    upgradestargift.stargift = q1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new dr7(this, q1, (byte) 29));
                    return;
                }
                int i2 = 0;
                o5b v = o5b.v(this.a, false);
                if (!v.e) {
                    v.o(new zpa(this, v, (byte) 9));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.q3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = li7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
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

    public final void i2(defpackage.ca7 r58, defpackage.g5b r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.i2(ca7, g5b):void");
    }

    @Override
    public m41 j() {
        return new m41(this.j2, this.H0);
    }

    public final void j2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, g5b g5bVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        o2b o2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = g5bVar;
        if (this.d3 == null && tL_starGiftUnique.resell_amount != null && !C1(this.a, fi3.n(tL_starGiftUnique.owner_id)) && !A1(this.a, tL_starGiftUnique) && !E1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.E2 = z;
        if (!this.K2 && (o2bVar = this.J2) != null && o2bVar.o && (tL_starGiftUnique2 = o2bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            o2bVar.a();
            this.J2 = null;
            z2b z2bVar = this.W1;
            z2bVar.b.setAlpha(1.0f);
            z2bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        l2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.d3;
        int i = 8;
        hc6 hc6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            hc6Var.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str3, (byte) 0), null), true, am.M(2.6666667f), am.M(0.66f)));
            hc6Var.setVisibility(0);
            hxb.X(hc6Var, jwb.q5, this.H0);
        } else {
            f = 0.66f;
            hc6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        hc6 hc6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            hc6Var2.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str3, (byte) 1), null), true, am.M(2.6666667f), am.M(f)));
            hc6Var2.setVisibility(0);
        } else {
            hc6Var2.setVisibility(8);
        }
        B2();
        if (this.E2) {
            m2(tL_starGiftUnique);
            this.b2.setOnClickListener(new lza(this, (byte) 15));
        }
        boolean d1 = d1();
        l61 l61Var = this.c2;
        if (l61Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != d1) {
            if (d1) {
                i = 0;
            }
            l61Var.setVisibility(i);
            m1b m1bVar = this.X1;
            int paddingLeft = m1bVar.getPaddingLeft();
            int paddingTop = m1bVar.getPaddingTop();
            int paddingRight = m1bVar.getPaddingRight();
            if (d1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            m1bVar.setPadding(paddingLeft, paddingTop, paddingRight, am.M(f2));
        }
        if (this.Z2) {
            x2(0, false, null);
            this.i1.m0(1);
            this.Z2 = false;
        }
        A2();
    }

    @Override
    public final void k0() {
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
    }

    public final void k2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r36, defpackage.g5b r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.k2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, g5b):void");
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            H(jwb.h5);
            z2b z2bVar = this.W1;
            if (z2bVar != null) {
                z2bVar.l();
            }
            wo2 wo2Var = this.Y2;
            if (wo2Var != null) {
                Drawable drawable = wo2Var.c;
                if (drawable instanceof a3b) {
                    ((a3b) drawable).d.setColor(jwb.w0(jwb.Di, this.H0));
                    l61 l61Var = this.b2;
                    if (l61Var != null) {
                        l61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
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

    public final void l2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r41, boolean r42, org.telegram.tgnet.TLObject r43, org.telegram.tgnet.TLRPC.TL_textWithEntities r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.l2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    public final long m1() {
        TLRPC.Peer peer;
        ca7 ca7Var = this.B2;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return fi3.n(peer2);
                    }
                    if (ca7Var.P3()) {
                        return ca7.B0(this.B2.k);
                    }
                    return djc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return fi3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return fi3.n(peer3);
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
                return fi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
        if (tL_starGiftUnique != null) {
            return fi3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void m2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        hk resellAmount = tL_starGiftUnique.getResellAmount(ik.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        ik ikVar = ik.b;
        CharSequence charSequence = null;
        l61 l61Var = this.b2;
        if (z) {
            l61Var.i(t7b.u1(t7b.W0(jh6.a0(null, null, 2131745801, tL_starGiftUnique.getResellAmount(ikVar).d()), true), true), !this.Z2, true);
            if (!q08.p(tL_starGiftUnique)) {
                charSequence = t7b.U0(jh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            l61Var.g(charSequence, !this.Z2);
            return;
        }
        l61Var.i(t7b.U0(jh6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        hk resellAmount2 = tL_starGiftUnique.getResellAmount(ikVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && q08.g(this.a, tL_starGiftUnique, w1())) {
            charSequence = t7b.u1(t7b.W0(jh6.a0(null, null, 2131745802, resellAmount2.d()), true), true);
        }
        l61Var.g(charSequence, !this.Z2);
    }

    public final TL_stars.StarGift n1() {
        ca7 ca7Var = this.B2;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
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

    public final void n2() {
        z2b z2bVar = this.W1;
        z2bVar.P = true;
        m1b m1bVar = this.X1;
        m1bVar.setPadding(m1bVar.getPaddingLeft(), am.M(18.0f), m1bVar.getPaddingRight(), m1bVar.getPaddingBottom());
        qrb qrbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qrbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = am.M(9.33f);
        qrbVar.setLayoutParams(marginLayoutParams);
        z2bVar.d[0].setOnClickListener(new lza(this, (byte) 14));
        hc6 hc6Var = z2bVar.E[0];
        if (hc6Var != null) {
            hc6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String o1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) n1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return xz6.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = djc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        B2();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.J3);
        ru7.f(this.a).b(this, ru7.e4);
    }

    @Override
    public final void onBackPressed() {
        z2b z2bVar;
        b2b b2bVar;
        if (this.W2.c(4) && (z2bVar = this.W1) != null && (b2bVar = z2bVar.N) != null) {
            if (b2bVar.i0) {
                return;
            }
            if (b2bVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.u2 && this.W2.b > 0 && !this.b2.R && !this.l3) {
            ca7 ca7Var = this.B2;
            if (ca7Var != null) {
                i2(ca7Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    k2(savedStarGift, this.A2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                    if (tL_starGiftUnique != null) {
                        j2(this.C2, tL_starGiftUnique, this.A2);
                    }
                }
            }
            x2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.J3);
        ru7.f(this.a).n(this, ru7.e4);
    }

    public final void p2(boolean z) {
        int i;
        Object obj;
        o25 o25Var;
        o25 o25Var2;
        o25 o25Var3;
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
            g5b g5bVar = this.A2;
            if (g5bVar != null && i2 >= 0 && i2 < g5bVar.e()) {
                obj = this.A2.get(i2);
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
                        if (i1(o25Var3.z2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            o25Var2 = this.U1;
                        } else {
                            o25Var2 = this.T1;
                        }
                        if (j1(o25Var2.D2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                o25 o25Var4 = new o25(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    o25Var4.n2();
                }
                zj9 zj9Var = this.M2;
                if (zj9Var != null) {
                    o25Var4.M2 = zj9Var;
                }
                if (this.d2) {
                    o25Var4.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o25Var4.k2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o25Var4.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                am.E2(o25Var4.b);
                if (z) {
                    this.U1 = o25Var4;
                } else {
                    this.T1 = o25Var4;
                }
            }
        }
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
            tL_inputSavedStarGiftChat.peer = li7.s1(this.a).j1(j);
            ca7 ca7Var = this.B2;
            if (ca7Var != null && (message3 = ca7Var.k) != null) {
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
        ca7 ca7Var2 = this.B2;
        if (ca7Var2 != null && (message2 = ca7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                li7 s1 = li7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = fi3.n(peer);
                } else {
                    B02 = ca7.B0(this.B2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (ca7Var2 != null && (message = ca7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                li7 s12 = li7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = fi3.n(peer2);
                } else {
                    B0 = ca7.B0(this.B2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        ca7 ca7Var3 = this.B2;
        if (ca7Var3 != null) {
            TLRPC.Message message4 = ca7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = ca7Var3.f1();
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

    public final void q2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = fi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(jh6.a0(null, null, 2131749774, xz6.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131749776, null));
        if (n == djc.h(this.a).e() && !djc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.S2;
            if (wo2Var == null) {
                wo2Var = new wo2(2131232253, 0);
                this.S2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new lza(this, (byte) 11));
        this.W1.setWearPreview(li7.s1(this.a).b2(n));
        x2(2, false, null);
        this.u2 = true;
    }

    public final String r1() {
        TL_stars.StarGift n1 = n1();
        if ((n1 instanceof TL_stars.TL_starGiftUnique) && n1.slug != null) {
            return li7.s1(this.a).P2 + "/nft/" + n1.slug;
        }
        return null;
    }

    public final void r2(CharSequence charSequence) {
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

    public final int s1() {
        int indexOf;
        g5b g5bVar = this.A2;
        if (g5bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                indexOf = g5bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    indexOf = g5bVar.indexOf(tL_starGiftUnique);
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

    public final void s2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        i61 i61Var;
        float primaryHorizontal;
        int i;
        xl5 xl5Var = this.w3;
        if ((xl5Var == null || !xl5Var.W || this.x3 != view) && view != null) {
            if (z) {
                if (view instanceof kua) {
                    kua kuaVar = (kua) view;
                    primaryHorizontal = (kuaVar.getRightDrawableWidth() / 2.0f) + kuaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof kua) {
                    layout = ((kua) view).getLayout();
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
            p1b p1bVar = this.P1;
            p1bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            xl5 xl5Var2 = this.w3;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
                this.w3 = null;
            }
            xl5 xl5Var3 = new xl5(getContext(), 3);
            xl5Var3.q(!z);
            xl5Var3.u(charSequence);
            xl5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (am.M(16.0f) + this.s0));
            float M = (iArr2[1] - am.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            xl5Var3.setTranslationY(M + am.M(i + 4.33f));
            xl5Var3.d = 3000L;
            xl5Var3.setPadding(am.M(16.0f) + this.s0, 0, am.M(16.0f) + this.s0, 0);
            xl5Var3.r0 = new nh(xl5Var3, (byte) 8);
            xl5Var3.w();
            p1bVar.addView(xl5Var3, b1f.c(100.0f, -1));
            this.w3 = xl5Var3;
            this.x3 = view;
        }
    }

    @Override
    public final void show() {
        ca7 ca7Var;
        TLRPC.Message message;
        String str;
        if (li7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new fv8(this, nftitem, str, (byte) 19));
        }
        if (this.C2 != null && this.D2 == null) {
            ce ceVar = new ce(3, null, getContext());
            ceVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new dr7(this, ceVar, (byte) 27));
        } else if (this.z2 == null && (ca7Var = this.B2) != null && (message = ca7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ce ceVar2 = new ce(3, null, getContext());
                        ceVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new fv8(this, tL_messageActionStarGift, ceVar2, (byte) 17));
                        return;
                    } else if (q1() != null) {
                        ce ceVar3 = new ce(3, null, getContext());
                        ceVar3.r(500L);
                        o5b.v(this.a, false).J(q1(), new yn9(this, ceVar3, (byte) 10));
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
        am.r3(this, 0, false, null);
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
            g5b g5bVar = this.A2;
            if (g5bVar != null && i2 >= 0 && i2 < g5bVar.e()) {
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

    public final void t2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(64.0f);
        int i4 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i4, this.H0));
        dxb M2 = hxb.M(i4);
        ewb ewbVar = this.H0;
        frameLayout.setBackground(K);
        hxb.j(frameLayout, K, M2, null, ewbVar);
        j.addView(frameLayout, b1f.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624290, 42, 42, null);
        frameLayout.addView((View) imageView, b1f.r(64, 64, 17));
        imageView.d();
        TextView b = e9f.b(context, 20.0f, jwb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749946;
        } else {
            i2 = 2131749852;
        }
        b.setText(jh6.M0(i2, null));
        j.addView(b, b1f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = e9f.b(context, 14.0f, jwb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749947;
        } else {
            i3 = 2131749853;
        }
        b2.setText(jh6.a0(null, null, i3, jh6.c0(Math.max(10, i))));
        j.addView(b2, b1f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        alertDialog$Builder.o();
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
            g5b g5bVar = this.A2;
            if (g5bVar != null && i2 >= 0 && i2 < g5bVar.e()) {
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

    public final boolean u2() {
        if (!q08.p(x1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = jh6.M0(2131749859, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131749452, null);
        if (c1()) {
            alertDialog$Builder.j(jh6.M0(2131750387, null), new c0b(this, (byte) 2));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final boolean v2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (zr8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !q08.p(tL_starGiftUnique)) {
            c D = c.D(this.a);
            if (c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long w1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return djc.h(this.a).e();
    }

    public final void w2(boolean z, ce ceVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        djc h = djc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            W1(z, u11Var, runnable);
        } else {
            z1(tmppassword2.tmp_password, null, z, new da5(this, z, u11Var, runnable, ceVar));
        }
    }

    public final TL_stars.TL_starGiftUnique x1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) n1;
        }
        return null;
    }

    public final void x2(int r13, boolean r14, defpackage.cb8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3b.x2(int, boolean, cb8):void");
    }

    public final boolean y1(boolean z) {
        if (t1(z) == null && u1(z) == null) {
            return false;
        }
        return true;
    }

    public final void y2(boolean z) {
        d3b d3bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        li7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean F1 = F1(this.a, x1());
        boolean z2 = !F1;
        boolean F12 = F1(this.a, x1());
        l61 l61Var = this.b2;
        if (F12) {
            li7.s1(this.a).v5(m1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            d3bVar = this;
        } else {
            long m1 = m1();
            if (m1 >= 0) {
                if (!djc.h(this.a).p()) {
                    e41 P = j().P(2131624214, am.Q2(jh6.M0(2131750378, null), -1, 2, new nza(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                li7 s1 = li7.s1(this.a);
                l61Var.setLoading(true);
                li7.s1(this.a).G0().a(m1, new vcc(this, s1, m1, (byte) 8));
                return;
            }
            d3bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = x1.id;
            li7.s1(d3bVar.a).v5(d3bVar.m1(), tL_inputEmojiStatusCollectible, x1, null);
        }
        y2b y2bVar = d3bVar.W1.J[1];
        if (!F1) {
            i = 2131231107;
            i2 = 2131750377;
        } else {
            i = 2131231108;
            i2 = 2131750380;
        }
        y2bVar.a(i, jh6.M0(i2, null), true);
        if (d3bVar.u2) {
            d3bVar.dismiss();
            return;
        }
        cb8 cb8Var = new cb8((byte) 15, d3bVar, z2);
        if (d3bVar.W2.c(0)) {
            cb8Var.run();
        } else {
            d3bVar.x2(0, true, cb8Var);
        }
        l61Var.i(jh6.M0(2131747489, null), !d3bVar.Z2, true);
        l61Var.g(null, !d3bVar.Z2);
        l61Var.setOnClickListener(new lza(d3bVar, (byte) 16));
    }

    public final void z1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, da5 da5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null) {
            if (da5Var != null) {
                da5Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new bk1(this, da5Var, twoStepVerificationActivity, z));
    }

    public final void z2() {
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
}
