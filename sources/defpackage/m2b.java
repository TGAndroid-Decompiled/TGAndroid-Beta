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
public class m2b extends rz0 implements ut7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public y1b G2;
    public boolean H2;
    public y0b I2;
    public final int[] J2;
    public ry0 K2;
    public int L2;
    public String M2;
    public nk9 N2;
    public final long O1;
    public ro2 O2;
    public final z0b P1;
    public boolean P2;
    public final v0b Q1;
    public p0b Q2;
    public final xm4 R1;
    public Float R2;
    public final View S1;
    public o1b S2;
    public k15 T1;
    public ValueAnimator T2;
    public k15 U1;
    public ro2 U2;
    public final x0b V1;
    public boolean V2;
    public final i2b W1;
    public TL_wallet.nftItem W2;
    public final w0b X1;
    public fyc X2;
    public final db6 Y1;
    public gyc Y2;
    public final zqb Z1;
    public TL_wallet.walletTransaction Z2;
    public final db6 a2;
    public final LinearLayout a3;
    public final g61 b2;
    public final TextView b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final db6 d2;
    public View d3;
    public final FrameLayout e2;
    public r09 e3;
    public final View f2;
    public boolean f3;
    public final FrameLayout g2;
    public Boolean g3;
    public k2b h2;
    public boolean h3;
    public boolean i2;
    public ArrayList i3;
    public final w0b j2;
    public ArrayList j3;
    public final dc[] k2;
    public ArrayList k3;
    public final View l2;
    public boolean l3;
    public final LinearLayout m2;
    public TLRPC.PaymentForm m3;
    public final ii2 n2;
    public final ro2[] n3;
    public final TextView o2;
    public final yya o3;
    public final LinearLayout p2;
    public int p3;
    public final ii2 q2;
    public Boolean q3;
    public boolean r2;
    public boolean r3;
    public final w0b s2;
    public uk5 s3;
    public final TextView t2;
    public View t3;
    public final w0b u2;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public p4b x2;
    public k97 y2;
    public String z2;

    public m2b(Context context, int i, long j, nvb nvbVar, View view) {
        super(context, null, false, false, nvbVar);
        this.i2 = false;
        this.J2 = new int[2];
        this.L2 = -1;
        this.M2 = "";
        this.S2 = new o1b(0, 0);
        this.V2 = true;
        this.n3 = new ro2[1];
        this.o3 = new yya(this, (byte) 15);
        this.r3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, ul.M(82.0f) / (ul.q.y + ul.m));
        this.w = true;
        this.b = new p66((byte) 26, context, this);
        z0b z0bVar = new z0b(this, context);
        this.P1 = z0bVar;
        v0b v0bVar = new v0b(this, context);
        this.Q1 = v0bVar;
        v0bVar.setAdapter(new eo0((byte) 7, context, this));
        x2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = svb.h5;
        qwb.h(i2, nvbVar, view2);
        FrameLayout.LayoutParams e = n0f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(v0bVar, n0f.e(-1, -1, 119));
        H(i2);
        ul.D2(this.j1);
        z0bVar.addView(this.j1, n0f.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        w0b w0bVar = new w0b(this, context, (byte) 0);
        this.X1 = w0bVar;
        w0bVar.setOrientation(1);
        w0bVar.setPadding(ul.M(14.0f) + this.s0, ul.M(16.0f), ul.M(14.0f) + this.s0, ul.M(68.0f));
        z0bVar.addView(w0bVar, n0f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.a3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.b3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        gu2.s(textView, 1, 40.0f);
        int i4 = svb.Di;
        qwb.X(textView, i4, nvbVar);
        linearLayout.addView(textView, n0f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.c3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.z6, nvbVar);
        linearLayout.addView(textView2, n0f.t(-1, 20, 1, 0, 3, 0, 0));
        w0bVar.addView(linearLayout, n0f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        db6 db6Var = new db6(context, nvbVar);
        this.Y1 = db6Var;
        int i5 = svb.q5;
        qwb.X(db6Var, i5, nvbVar);
        db6Var.setTextSize(1, 12.0f);
        db6Var.setGravity(17);
        db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
        qwb.G(db6Var, svb.Xc, nvbVar);
        db6Var.setDisablePaddingsOffsetY(true);
        w0bVar.addView(db6Var, n0f.t(-2, -2, 1, 4, -2, 4, 16));
        db6Var.setVisibility(8);
        zqb zqbVar = new zqb(context, nvbVar);
        this.Z1 = zqbVar;
        w0bVar.addView(zqbVar, n0f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        db6 db6Var2 = new db6(context, nvbVar);
        this.a2 = db6Var2;
        qwb.X(db6Var2, i5, nvbVar);
        db6Var2.setTextSize(1, 12.0f);
        db6Var2.setGravity(17);
        db6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
        qwb.G(db6Var2, i4, nvbVar);
        db6Var2.setDisablePaddingsOffsetY(true);
        db6Var2.setPadding(ul.M(5.0f), 0, ul.M(5.0f), 0);
        w0bVar.addView(db6Var2, n0f.t(-2, -2, 1, 4, 2, 4, 8));
        db6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = svb.i6;
        kg0 Y = svb.Y(svb.w0(i6, nvbVar), 21, 21);
        mwb M = qwb.M(i6);
        linearLayout2.setBackground(Y);
        qwb.j(linearLayout2, Y, null, M, nvbVar);
        ii2 ii2Var = new ii2(24, nvbVar, context);
        this.q2 = ii2Var;
        int i7 = svb.h7;
        int i8 = svb.j7;
        int i9 = svb.k7;
        ii2Var.b(i7, i8, i9);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(false, false);
        ii2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = svb.j5;
        qwb.X(textView3, i10, nvbVar);
        gu2.q(14.0f, 1, 2131750343, textView3, null);
        linearLayout2.addView(textView3, n0f.t(-2, -2, 16, 9, 0, 0, 0));
        w0bVar.addView(linearLayout2, n0f.t(-2, -2, 1, 0, -4, 0, 4));
        b7f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new wya(this, (byte) 21));
        linearLayout2.setVisibility(8);
        w0b w0bVar2 = new w0b(this, context, (byte) 1);
        this.j2 = w0bVar2;
        w0bVar2.setOrientation(1);
        w0bVar2.setPadding(ul.M(4.0f) + this.s0, ul.M(24.0f), ul.M(4.0f) + this.s0, ul.M(66.0f));
        z0bVar.addView(w0bVar2, n0f.e(-1, -1, 55));
        this.k2 = r6;
        dc dcVar = new dc(nvbVar, context, false);
        dcVar.a(2131231828, fg6.M0(2131749804, null), fg6.M0(2131749339, null));
        w0bVar2.addView(r6[0], n0f.o(-1, -2));
        dc dcVar2 = new dc(nvbVar, context, false);
        dcVar2.a(2131231824, fg6.M0(2131749798, null), fg6.M0(2131749337, null));
        w0bVar2.addView(r6[1], n0f.o(-1, -2));
        dc dcVar3 = new dc(nvbVar, context, false);
        dc[] dcVarArr = {dcVar, dcVar2, dcVar3};
        dcVar3.a(2131231931, fg6.M0(2131749334, null), fg6.M0(2131749335, null));
        w0bVar2.addView(dcVarArr[2], n0f.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = svb.d7;
        qwb.h(i11, nvbVar, view3);
        w0bVar2.addView(view3, n0f.n(1.0f / ul.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        linearLayout3.setOrientation(0);
        kg0 Y2 = svb.Y(svb.w0(i6, nvbVar), 6, 6);
        mwb M2 = qwb.M(i6);
        linearLayout3.setBackground(Y2);
        qwb.j(linearLayout3, Y2, null, M2, nvbVar);
        ii2 ii2Var2 = new ii2(24, nvbVar, context);
        this.n2 = ii2Var2;
        ii2Var2.b(i7, i8, i9);
        ii2Var2.setDrawUnchecked(true);
        ii2Var2.a(false, false);
        ii2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ii2Var2, n0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        qwb.X(textView4, i10, nvbVar);
        gu2.q(14.0f, 1, 2131750351, textView4, null);
        linearLayout3.addView(textView4, n0f.t(-2, -2, 16, 9, 0, 0, 0));
        w0bVar2.addView(linearLayout3, n0f.t(-2, -2, 1, 0, 0, 0, 4));
        b7f.b(linearLayout3, 0.025f, 1.5f);
        w0b w0bVar3 = new w0b(this, context, (byte) 2);
        this.s2 = w0bVar3;
        w0bVar3.setOrientation(1);
        w0bVar3.setPadding(ul.M(4.0f) + this.s0, ul.M(20.0f), ul.M(4.0f) + this.s0, ul.M(66.0f));
        z0bVar.addView(w0bVar3, n0f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        qwb.X(textView5, i10, nvbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(ul.o());
        w0bVar3.addView(textView5, n0f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        qwb.X(textView6, i10, nvbVar);
        textView6.setTextSize(1, 14.0f);
        to9.q(textView6, 17, null, 2131749773);
        w0bVar3.addView(textView6, n0f.t(-1, -2, 7, 20, 6, 20, 24));
        dc dcVar4 = new dc(nvbVar, context, false);
        dcVar4.a(2131231828, fg6.M0(2131749779, null), fg6.M0(2131749780, null));
        w0bVar3.addView(r6[0], n0f.o(-1, -2));
        dc dcVar5 = new dc(nvbVar, context, false);
        dcVar5.a(2131231806, fg6.M0(2131749777, null), fg6.M0(2131749778, null));
        w0bVar3.addView(r6[1], n0f.o(-1, -2));
        dc dcVar6 = new dc(nvbVar, context, false);
        dc[] dcVarArr2 = {dcVar4, dcVar5, dcVar6};
        dcVar6.a(2131231918, fg6.M0(2131749775, null), fg6.M0(2131749776, null));
        w0bVar3.addView(dcVarArr2[2], n0f.o(-1, -2));
        w0b w0bVar4 = new w0b(this, context, (byte) 3);
        this.u2 = w0bVar4;
        w0bVar4.setOrientation(1);
        w0bVar4.setPadding(ul.M(4.0f) + this.s0, ul.M(10.0f), ul.M(4.0f) + this.s0, ul.M(92.0f));
        z0bVar.addView(w0bVar4, n0f.e(-1, -1, 55));
        dc dcVar7 = new dc(nvbVar, context, false);
        dcVar7.a(2131231828, fg6.M0(2131749724, null), fg6.M0(2131749725, null));
        w0bVar4.addView(r7[0], n0f.o(-1, -2));
        dc dcVar8 = new dc(nvbVar, context, false);
        dcVar8.a(2131231880, fg6.M0(2131749722, null), fg6.M0(2131749723, null));
        w0bVar4.addView(r7[1], n0f.o(-1, -2));
        dc dcVar9 = new dc(nvbVar, context, false);
        dc[] dcVarArr3 = {dcVar7, dcVar8, dcVar9};
        dcVar9.a(2131231802, fg6.M0(2131749720, null), fg6.M0(2131749721, null));
        w0bVar4.addView(dcVarArr3[2], n0f.o(-1, -2));
        w0bVar.setAlpha(1.0f);
        w0bVar2.setAlpha(0.0f);
        w0bVar3.setAlpha(0.0f);
        w0bVar4.setAlpha(0.0f);
        i2b i2bVar = new i2b(context, nvbVar, new yya(this, (byte) 16), new wya(this, (byte) 22), new wya(this, (byte) 23), new wya(this, (byte) 24), new wya(this, (byte) 25), new wya(this, (byte) 26), new wya(this, (byte) 27), new wya(this, (byte) 28));
        this.W1 = i2bVar;
        i2bVar.N.c.setOnClickListener(new wya(this, (byte) 19));
        int i12 = this.s0;
        i2bVar.setPadding(i12, 0, i12, 0);
        z0bVar.addView(i2bVar, n0f.e(-1, -2, 55));
        rs rsVar = this.i1;
        this.F1 = true;
        rsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        qwb.h(i2, nvbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        qwb.h(i11, nvbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, n0f.a(-1.0f, 1.0f / ul.p, 55));
        g61 i13 = pvb.i(24, nvbVar, context, true);
        this.b2 = i13;
        i13.i(fg6.M0(2131747506, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = ul.M(14.0f) + this.s0;
        d.rightMargin = ul.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        z0bVar.addView(frameLayout, n0f.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        qwb.h(i2, nvbVar, frameLayout2);
        db6 db6Var3 = new db6(context, null);
        this.d2 = db6Var3;
        db6Var3.setTextSize(1, 12.0f);
        qwb.X(db6Var3, i4, nvbVar);
        qwb.G(db6Var3, i4, nvbVar);
        db6Var3.setGravity(17);
        frameLayout2.addView(db6Var3, n0f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        z0bVar.addView(frameLayout2, n0f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new wr7(this, (byte) 28));
        linearLayout3.setOnClickListener(new wya(this, (byte) 20));
        xm4 xm4Var = new xm4(context);
        this.R1 = xm4Var;
        z0bVar.addView(xm4Var, n0f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(ul.M(6.0f) + this.s0, 0, ul.M(6.0f) + this.s0, 0);
        z0bVar.addView(frameLayout3, n0f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ul.D2(this.k1);
        z0bVar.addView(this.k1, n0f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        x0b x0bVar = new x0b(context);
        this.V1 = x0bVar;
        z0bVar.addView(x0bVar, n0f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        ul.m2(new ax9(x0bVar, (byte) 7), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        if (j >= 0) {
            if (uic.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return se2.w(5, qh7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            if (uic.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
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
        long n = ai3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(zqb zqbVar, String str, String str2, nvb nvbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return zqbVar.g(str, str2, null, null);
        }
        float M = ul.M(14.0f);
        TextView s0bVar = new s0b(zqbVar.getContext(), M);
        s0bVar.setTypeface(ul.p1("fonts/rmono.ttf"));
        int i = 0;
        s0bVar.setTextSize(0, M);
        s0bVar.setLineSpacing(ul.M(2.0f), 1.0f);
        qwb.X(s0bVar, svb.G6, nvbVar);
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
                spannableStringBuilder.setSpan(new lr4(svb.y6, nvbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        s0bVar.setText(spannableStringBuilder);
        return zqbVar.d(s0bVar, str);
    }

    public static void U0(zqb zqbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = fg6.M0(2131750341, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = fg6.M0(2131750334, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = fg6.M0(2131750342, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        zqbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
            spannableStringBuilder.setSpan(new ya2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new ro2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new ro2(2131231169, 0), 0, spannableString2.length(), 33);
        ul.K2(spannableStringBuilder, spannableString, "👌");
        ul.K2(spannableStringBuilder, spannableString2, "👍");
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
        fg6 D0 = fg6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return fg6.a0(null, null, 2131742283, r0.format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ez6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return fg6.M0(2131750144, null);
        }
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return fg6.M0(2131749401, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return fg6.M0(2131749402, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return fg6.M0(2131749404, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return fg6.M0(2131749403, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return ec.J0(i);
        } else {
            return "";
        }
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (wz7.o(starGift)) {
            yr yrVar = qh7.s1(i).n4;
            if (!yrVar.x0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !yrVar.s.f;
        }
        return false;
    }

    @Override
    public final boolean A() {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override
    public final boolean B() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        ry0 ry0Var = new ry0(this, (byte) 10);
        this.K2 = ry0Var;
        return ry0Var;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (er8.A(tL_starGiftUnique) && wz7.o(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.W2 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || ai3.n(peer) != uic.h(this.a).e()) {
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
    public final boolean D(MotionEvent motionEvent) {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override
    public final int D0() {
        return ul.M(12.0f);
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

    public final void F1(wd wdVar, k97 k97Var) {
        wdVar.dismiss();
        this.D2 = true;
        g2(k97Var, null);
        super.show();
    }

    public final void G1(wd wdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            wdVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        wdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            z31 Q = h41.b0(S).Q(2131624012, 36, fg6.M0(2131748296, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        dk dkVar;
        TL_stars.TL_starGiftUnique v1 = v1();
        g61 g61Var = this.b2;
        if (!g61Var.R && v1 != null && !y1(this.a, v1) && !C1(v1)) {
            boolean o = wz7.o(v1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            long j = this.O1;
            if (o) {
                if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                    j = uic.h(this.a).e();
                }
                long j2 = j;
                if (this.A2 != null && this.B2 && j2 != uic.h(this.a).e()) {
                    f05 f05Var = new f05(getContext(), this.H0, v1, j2);
                    f05Var.A1 = new fp1(this, f05Var, v1, j2, (byte) 9);
                    f05Var.show();
                    return;
                }
                Y0(v1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = uic.h(this.a).e();
            }
            long j3 = j;
            if (v1.resale_ton_only) {
                dkVar = dk.b;
            } else {
                dkVar = dk.a;
            }
            dk dkVar2 = dkVar;
            if (this.A2 != null && this.B2 && j3 != uic.h(this.a).e()) {
                f05 f05Var2 = new f05(getContext(), this.H0, v1, j3);
                f05Var2.A1 = new wp1(this, f05Var2, v1, j3, dkVar2, (byte) 3);
                f05Var2.show();
                return;
            }
            g61Var.setLoading(true);
            x4b.u(this.a, dkVar2).E(v1, j3, null, true, new eza(this, null, dkVar2, v1, j3, null, true));
        }
    }

    public final void I1() {
        p0b p0bVar = this.Q2;
        if (p0bVar != null && !p0bVar.I) {
            p0bVar.dismiss();
        }
        String q1 = q1();
        p0b p0bVar2 = new p0b(this, getContext(), q1, q1, this.H0);
        this.Q2 = p0bVar2;
        p0bVar2.j2 = new sg9(this, (byte) 11);
        p0bVar2.show();
    }

    public final void J1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.J1():void");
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
            h41.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new g0b(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                wz7.u(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                pvb.x(null, 2131750640, h41.Y(), null);
            } else {
                h41.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = fg6.M0(2131749839, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(ul.M(24.0f), ul.M(2.0f), ul.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = svb.j5;
            qwb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (fg6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(ul.U2(fg6.M0(2131749843, null)));
            linearLayout.addView(textView, n0f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (fg6.a0) {
                i2 = ul.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = ul.M(9.0f);
            if (fg6.a0) {
                M = 0;
            } else {
                M = ul.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            qwb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (fg6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(ul.U2(fg6.M0(2131749842, null)));
            if (fg6.a0) {
                linearLayout2.addView(textView2, n0f.o(-1, -2));
                linearLayout2.addView(imageView, n0f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, n0f.o(-2, -2));
                linearLayout2.addView(textView2, n0f.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (fg6.a0) {
                i4 = ul.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = ul.M(9.0f);
            if (fg6.a0) {
                M2 = 0;
            } else {
                M2 = ul.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            qwb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            qwb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (fg6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(ul.U2(fg6.M0(2131749841, null)));
            if (fg6.a0) {
                linearLayout3.addView(textView3, n0f.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, n0f.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, n0f.o(-2, -2));
                linearLayout3.addView(textView3, n0f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(fg6.M0(2131749838, null), new dma(this));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                qwb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (fg6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                to9.q(textView4, i7 | 48, null, 2131749840);
                linearLayout.addView(textView4, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(fg6.M0(2131747506, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(wdVar);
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
        if (wz7.z(v1)) {
            if (c1()) {
                Q1();
                return;
            } else {
                wz7.u(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
                return;
            }
        }
        c7b.j1(getContext(), this.a, v1, new k0b(this, v1, (byte) 2), this.H0);
    }

    public final void M1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.M1():void");
    }

    public final void N1() {
        if (uic.h(this.a).p() && (D1(this.a, v1()) || this.P2)) {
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
        long n = ai3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(fg6.a0(null, null, 2131749772, ez6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131749774, null));
        if (!uic.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ro2 ro2Var = this.O2;
            if (ro2Var == null) {
                ro2Var = new ro2(2131232251, 0);
                this.O2 = ro2Var;
            }
            spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        g61 g61Var = this.b2;
        g61Var.i(spannableStringBuilder, true, true);
        g61Var.g(null, true);
        g61Var.setOnClickListener(new wya(this, (byte) 8));
        this.W1.setWearPreview(qh7.s1(this.a).b2(n));
        u2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        k97 k97Var = this.y2;
        int i2 = 0;
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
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
            alertDialog$Builder.a.S = fg6.M0(2131749716, null);
            alertDialog$Builder.a.U = fg6.a0(null, null, 2131749717, fg6.x(i, true));
            f10.u(null, 2131747506, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !qh7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = fg6.M0(2131749731, null);
            alertDialog$Builder2.a.U = fg6.M0(2131749732, null);
            f10.u(null, 2131747506, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                l1b l1bVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    l1bVar.getClass();
                } else {
                    while (true) {
                        j1b[] j1bVarArr = l1bVar.n;
                        if (i2 >= j1bVarArr.length) {
                            break;
                        }
                        j1b j1bVar = j1bVarArr[i2];
                        TL_stars.StarGift starGift = j1bVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            j1bVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    l1bVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new dza(this, (byte) 1));
        if (this.N2 == null) {
            nk9 nk9Var = new nk9(this.a, v1.gift_id);
            this.N2 = nk9Var;
            nk9Var.a();
        }
        this.W1.N.setOnAddGift(new k0b(this, v1, (byte) 1));
        this.W1.N.setOnClose(new i0b(this, (byte) 1));
        u2(4, true, null);
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        if (j > 0 && ijc.c(qh7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, ul.U2(fg6.a0(null, null, 2131743339, ai3.s(j)))).k(false);
        } else {
            new w15(getContext(), this.a, j, null, new bza(this, (byte) 0)).show();
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && v1.fixed_sale) {
            if (!c1()) {
                return;
            }
            c08 c08Var = new c08(this.a, this.H0, new hza(this, r5, v1, (byte) 1), getContext());
            c08[] c08VarArr = {c08Var};
            dk dkVar = dk.b;
            long j = v1.getResellAmount(dkVar).b;
            c08Var.q1 = true;
            c08Var.r1 = j;
            c08Var.n1.setText(fg6.M0(2131750216, null));
            if (j > 0) {
                String b = ck.j(j, dkVar).b();
                EditTextBoldCursor editTextBoldCursor = c08Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                c08Var.s1 = true;
                editTextBoldCursor.setText(b);
                c08Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            c08Var.y0(c08Var.o1);
            c08VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fg6.M0(2131750216, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131749605, null);
        alertDialog$Builder.j(fg6.M0(2131750386, null), new nza(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    public final void R1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!c1()) {
            return;
        }
        c08[] c08VarArr = {new c08(this.a, this.H0, new hza(this, c08VarArr, v1, (byte) 0), getContext())};
        yr yrVar = qh7.s1(this.a).n4;
        c08 c08Var = c08VarArr[0];
        if (v1 != null && v1.onchain_sale) {
            z = v1.fixed_sale;
        } else {
            z = yrVar.t.f;
        }
        c08Var.t1 = z;
        if (!c08Var.q1) {
            TextView textView = c08Var.n1;
            if (z) {
                i = 2131749483;
            } else {
                i = 2131749470;
            }
            textView.setText(fg6.M0(i, null));
        }
        c08Var.y0(c08Var.o1);
        c08VarArr[0].show();
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            nvb nvbVar = this.H0;
            g61 g61Var = this.b2;
            Objects.requireNonNull(g61Var);
            cn7 cn7Var = new cn7(g61Var, (byte) 6);
            h41 j = j();
            yya yyaVar = new yya(this, (byte) 7);
            HashMap hashMap = wz7.a;
            if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = v1.slug;
                wz7.r(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), nvbVar, cn7Var, j, new i95(v1, context, i, nvbVar, wz7.j(v1), yyaVar));
            }
        }
    }

    public final void T1(long j) {
        uk5 uk5Var = this.s3;
        if (uk5Var != null) {
            uk5Var.f(true);
            this.s3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !ijc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == uic.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void U1(boolean z, p11 p11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        ph phVar = new ph(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = phVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new vza(this, runnable, p11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        y1b y1bVar;
        m2b m2bVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        iw8 iw8Var;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = fg6.M0(2131750341, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = fg6.M0(2131750334, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = fg6.M0(2131750342, null);
            z = false;
        } else {
            return;
        }
        if (!this.H2 && ((y1bVar = this.G2) == null || !y1bVar.o)) {
            boolean[] zArr = new boolean[1];
            c61[] c61VarArr = new c61[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                m2bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                iw8Var = new iw8(m2bVar, zArr, starGiftAttribute2, c61VarArr, (byte) 26);
            } else {
                m2bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                iw8Var = null;
            }
            c61VarArr[0] = (c61) ((wqb) m2bVar.Z1.f(M0, starGiftAttribute2.name, u1, iw8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        d2b d2bVar = new d2b(getContext(), this.H0, new dza(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        zqb zqbVar = this.Z1;
        tableRow.addView(new yqb(zqbVar, M0), layoutParams);
        tableRow.addView(new wqb(zqbVar, d2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        zqbVar.addView(tableRow);
        y1b y1bVar2 = this.G2;
        if (y1bVar2 != null) {
            if (!z) {
                y1bVar2.d = d2bVar;
            }
            if (z) {
                y1bVar2.c = d2bVar;
            }
            if (z) {
                y1bVar2.b = d2bVar;
            }
        }
    }

    public final void V1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.V1():void");
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        nvb nvbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i3, nvbVar, mode);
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
        linearLayout.addView(imageView, n0f.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = svb.r5;
        qwb.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232258);
            qwb.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, n0f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, mkc mkcVar) {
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
            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
            str = ijc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = qh7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new n1b(getContext(), v1, user), n0f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        qwb.X(textView, svb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            U2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = fg6.K("Gift2TransferPriceText", (int) j2, ',', n1(), ai3.s(j));
            } else {
                a0 = fg6.a0(null, null, 2131749852, n1(), str);
            }
            U2 = ul.U2(a0);
        }
        textView.setText(U2);
        linearLayout.addView(textView, n0f.t(-1, -2, 48, 24, 4, 24, 4));
        zqb zqbVar = new zqb(getContext(), this.H0);
        U0(zqbVar, x4b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(zqbVar, x4b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(zqbVar, x4b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            gj0.h();
            zqbVar.g(fg6.M0(2131749355, null), f10.i("~", gj0.f(v1.value_currency, gj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(zqbVar, n0f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = c7b.T0(fg6.a0(null, null, 2131749859, Integer.valueOf((int) j2)));
        } else {
            M0 = fg6.M0(2131749860, null);
        }
        alertDialog$Builder.j(M0, new y72(mkcVar, (byte) 3));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.V0 = z;
        wdVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            x4b.v(this.a, false).M(l1());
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
                    p4b p4bVar = this.x2;
                    if (p4bVar != null) {
                        p4bVar.d();
                    } else {
                        x4b.v(this.a, false).M(this.O1);
                    }
                    ul.e3(runnable);
                    return;
                }
            }
            if (this.x2 == null) {
                x4b.v(this.a, false).M(l1());
            }
            this.H2 = true;
            this.w2 = null;
            this.v2 = false;
            k97 k97Var = new k97(this.a, message, false, false);
            k97Var.M5();
            g2(k97Var, this.x2);
            this.i3 = null;
            this.H2 = false;
            ul.e3(runnable);
            return;
        }
        x4b.v(this.a, false).M(l1());
        dismiss();
    }

    public final void X1(long j, mkc mkcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            k97 k97Var = this.y2;
            if (k97Var != null && (message = k97Var.k) != null) {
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
        W1(j, j2, null, true, mkcVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f05 f05Var) {
        h41 j2;
        p4b p4bVar = this.x2;
        if (f05Var != null) {
            hy0 hy0Var = f05Var.c;
            ul.v1(hy0Var.findFocus());
            j2 = new h41(hy0Var, this.H0);
        } else {
            j2 = j();
        }
        wz7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new kza(this, f05Var, (byte) 0), j2, new lza(this, f05Var, (byte) 0), new mza(p4bVar, tL_starGiftUnique, (byte) 0));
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
        uk5 uk5Var = this.s3;
        if (uk5Var != null) {
            uk5Var.f(true);
            this.s3 = null;
        }
        if (this.T2 == null && (p1 = p1()) != null) {
            k97 k97Var = this.y2;
            long j4 = this.O1;
            if (k97Var != null) {
                TLRPC.MessageAction messageAction = k97Var.k.action;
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
                        if (ai3.n(tL_messageActionStarGift.from_id) != this.y2.a1()) {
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
                textView.setText(fg6.M0(i, null));
            } else if (z2) {
                textView.setText(fg6.M0(2131750350, null));
            } else {
                textView.setText(fg6.M0(2131750351, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            ii2 ii2Var = this.n2;
            ii2Var.a(z5, false);
            if (this.i3 != null) {
                if (j3 > j || this.m3 != null) {
                    Z1();
                    return;
                }
            } else {
                x4b.v(this.a, false).H(j2, new bza(this, (byte) 2));
            }
            if (j3 <= j && this.m3 == null) {
                this.l3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = qh7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = ii2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = ay0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new n0b(this, (byte) 0));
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
        k97 k97Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (k97Var != null) {
            TLRPC.MessageAction messageAction = k97Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean P3 = k97Var.P3();
                if (k97.B0(this.y2.k) == uic.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) qh7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                if (((z || (P3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !B1(this.a, ai3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g2 = ((int) qh7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.Z1():void");
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || wz7.o(v1) || !B1(this.a, ai3.n(v1.owner_id))) {
            return false;
        }
        k97 k97Var = this.y2;
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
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
            obj.a = fg6.M0(2131749853, null);
            obj.b = true;
            obj.e = new iy9(this, r1, (byte) 10);
            Context context = getContext();
            int i = this.a;
            z05 z05Var = new z05(context, i, false, tk0.a(i).b(), null, obj, this.H0);
            z05[] z05VarArr = {z05Var};
            z05Var.show();
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.b1():boolean");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.W2 != null || C1(v1) || z1(v1) || (wz7.z(v1) && A1(this.a, ai3.n(v1.owner_id)))) {
                yr yrVar = qh7.s1(this.a).n4;
                if (yrVar.x0.f) {
                    if (yrVar.s.f || yrVar.t.f || C1(v1)) {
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
            String q = ai3.q(qh7.s1(this.a).b2(ai3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return ul.P2(fg6.a0(null, null, 2131749994, f10.i("@", q)), -1, 0, new iza(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fg6.M0(2131750218, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131750219, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(fg6.M0(2131747480, null), new j0b(this, v1, (byte) 1));
        }
        er8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return c2(starGift.released_by);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.J3;
        i2b i2bVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.x2 == ((o4b) objArr[1])) {
                l1b l1bVar = i2bVar.N;
                if (l1bVar == null || !l1bVar.i0) {
                    x2();
                }
            }
        } else if (i == yt7.e4) {
            i2bVar.setInWallet((this.Z2 == null && this.W2 == null && s2(v1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return;
        }
        nk9 nk9Var = this.N2;
        if (nk9Var != null) {
            nk9Var.b();
            this.N2 = null;
        }
        y1b y1bVar = this.G2;
        if (y1bVar != null) {
            y1bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, p11 p11Var, z05 z05Var) {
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
            p11Var.d();
            wza wzaVar = new wza(this, j2, p11Var, j, v1, z2, z05Var, z, n1);
            if (stargiftdepositpayload != null) {
                wzaVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = qh7.s1(this.a).j1(j);
            depositstargift.slug = v1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new sc((byte) 0), new rv0(this, p11Var, z05Var, wzaVar, (byte) 16));
        }
    }

    public final void f1(long j, mkc mkcVar) {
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
                k97 k97Var = this.y2;
                if (k97Var != null && (message = k97Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = ai3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.to_id = qh7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new du6(this, mkcVar, j, j3, (byte) 2));
                return;
            }
            x4b v = x4b.v(this.a, false);
            if (!v.e) {
                v.o(new b89(this, v, j, mkcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = qh7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = ay0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new je5(this, tL_inputInvoiceStarGiftTransfer, j, j3, mkcVar));
        }
    }

    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        g61 g61Var = this.b2;
        if (!g61Var.R && (p1 = p1()) != null) {
            k97 k97Var = this.y2;
            String str = null;
            long j2 = 0;
            if (k97Var != null) {
                TLRPC.MessageAction messageAction = k97Var.k.action;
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
                g61Var.setLoading(true);
                int i2 = 0;
                ii2 ii2Var = this.n2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = ii2Var.a.q;
                    upgradestargift.stargift = p1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new xza(this, p1, (byte) 0));
                    return;
                }
                x4b v = x4b.v(this.a, false);
                if (!v.e) {
                    v.o(new yza(this, v, (byte) 0));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.m3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = qh7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = ii2Var.a.q;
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
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ju0(this, str, p1, j2, (byte) 5));
            }
        }
    }

    public final void g2(defpackage.k97 r58, defpackage.p4b r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.g2(k97, p4b):void");
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, p4b p4bVar) {
        boolean z;
        boolean z2;
        float f;
        y1b y1bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = p4bVar;
        if (this.Z2 == null && tL_starGiftUnique.resell_amount != null && !A1(this.a, ai3.n(tL_starGiftUnique.owner_id)) && !y1(this.a, tL_starGiftUnique) && !C1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.B2 = z;
        if (!this.H2 && (y1bVar = this.G2) != null && y1bVar.o && (tL_starGiftUnique2 = y1bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            y1bVar.a();
            this.G2 = null;
            i2b i2bVar = this.W1;
            i2bVar.b.setAlpha(1.0f);
            i2bVar.c.setAlpha(0.0f);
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
        db6 db6Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            db6Var.setText(ul.G2(ul.P2(fg6.M0(2131750133, null), -1, 0, new iza(this, str3, (byte) 0), null), true, ul.M(2.6666667f), ul.M(0.66f)));
            db6Var.setVisibility(0);
            qwb.X(db6Var, svb.q5, this.H0);
        } else {
            f = 0.66f;
            db6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.Z2;
        db6 db6Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            db6Var2.setText(ul.G2(ul.P2(fg6.M0(2131750133, null), -1, 0, new iza(this, str3, (byte) 1), null), true, ul.M(2.6666667f), ul.M(f)));
            db6Var2.setVisibility(0);
        } else {
            db6Var2.setVisibility(8);
        }
        y2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new wya(this, (byte) 12));
        }
        if (this.V2) {
            u2(0, false, null);
            this.i1.m0(1);
            this.V2 = false;
        }
        x2();
    }

    public final void i2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.p4b r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.i2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, p4b):void");
    }

    @Override
    public h41 j() {
        return new h41(this.g2, this.H0);
    }

    public final void j2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r43, boolean r44, org.telegram.tgnet.TLObject r45, org.telegram.tgnet.TLRPC.TL_textWithEntities r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.j2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void k0() {
        uk5 uk5Var = this.s3;
        if (uk5Var != null) {
            uk5Var.f(true);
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

    public final void k2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.k2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique):void");
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            H(svb.h5);
            i2b i2bVar = this.W1;
            if (i2bVar != null) {
                i2bVar.l();
            }
            ro2 ro2Var = this.U2;
            if (ro2Var != null) {
                Drawable drawable = ro2Var.c;
                if (drawable instanceof j2b) {
                    ((j2b) drawable).d.setColor(svb.w0(svb.Di, this.H0));
                    g61 g61Var = this.b2;
                    if (g61Var != null) {
                        g61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        k97 k97Var = this.y2;
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return ai3.n(peer2);
                    }
                    if (k97Var.P3()) {
                        return k97.B0(this.y2.k);
                    }
                    return uic.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return ai3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return ai3.n(peer3);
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
                return ai3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        if (tL_starGiftUnique != null) {
            return ai3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = uic.h(this.a).e();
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
        k97 k97Var = this.y2;
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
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
        k15 k15Var;
        k15 k15Var2;
        k15 k15Var3;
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
            p4b p4bVar = this.x2;
            if (p4bVar != null && i2 >= 0 && i2 < p4bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    k15Var = this.U1;
                } else {
                    k15Var = this.T1;
                }
                if (k15Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            k15Var3 = this.U1;
                        } else {
                            k15Var3 = this.T1;
                        }
                        if (h1(k15Var3.w2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            k15Var2 = this.U1;
                        } else {
                            k15Var2 = this.T1;
                        }
                        if (i1(k15Var2.A2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                k15 k15Var4 = new k15(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    k15Var4.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    k15Var4.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                ul.D2(k15Var4.b);
                if (z) {
                    this.U1 = k15Var4;
                } else {
                    this.T1 = k15Var4;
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
            return ez6.m(tL_starGiftUnique.num, ',', sb);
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
        long n = ai3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(fg6.a0(null, null, 2131749772, ez6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131749774, null));
        if (n == uic.h(this.a).e() && !uic.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ro2 ro2Var = this.O2;
            if (ro2Var == null) {
                ro2Var = new ro2(2131232251, 0);
                this.O2 = ro2Var;
            }
            spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        g61 g61Var = this.b2;
        g61Var.i(spannableStringBuilder, true, true);
        g61Var.g(null, true);
        g61Var.setOnClickListener(new wya(this, (byte) 9));
        this.W1.setWearPreview(qh7.s1(this.a).b2(n));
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
            JSONObject u = ay0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new ev0(this, charSequence, v1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.J3);
        yt7.f(this.a).b(this, yt7.e4);
    }

    @Override
    public final void onBackPressed() {
        i2b i2bVar;
        l1b l1bVar;
        if (this.S2.c(4) && (i2bVar = this.W1) != null && (l1bVar = i2bVar.N) != null) {
            if (l1bVar.i0) {
                return;
            }
            if (l1bVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.r2 && this.S2.b > 0 && !this.b2.R && !this.h3) {
            k97 k97Var = this.y2;
            if (k97Var != null) {
                g2(k97Var, null);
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
        yt7.f(this.a).n(this, yt7.J3);
        yt7.f(this.a).n(this, yt7.e4);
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
            tL_inputSavedStarGiftChat.peer = qh7.s1(this.a).j1(j);
            k97 k97Var = this.y2;
            if (k97Var != null && (message3 = k97Var.k) != null) {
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
        k97 k97Var2 = this.y2;
        if (k97Var2 != null && (message2 = k97Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                qh7 s1 = qh7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = ai3.n(peer);
                } else {
                    B02 = k97.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (k97Var2 != null && (message = k97Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                qh7 s12 = qh7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = ai3.n(peer2);
                } else {
                    B0 = k97.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        k97 k97Var3 = this.y2;
        if (k97Var3 != null) {
            TLRPC.Message message4 = k97Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = k97Var3.f1();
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
        d61 d61Var;
        float primaryHorizontal;
        int i;
        uk5 uk5Var = this.s3;
        if ((uk5Var == null || !uk5Var.W || this.t3 != view) && view != null) {
            if (z) {
                if (view instanceof tta) {
                    tta ttaVar = (tta) view;
                    primaryHorizontal = (ttaVar.getRightDrawableWidth() / 2.0f) + ttaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof tta) {
                    layout = ((tta) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        d61[] d61VarArr = (d61[]) spanned.getSpans(0, spanned.length(), d61.class);
                        if (d61VarArr != null && d61VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(d61VarArr[d61VarArr.length - 1])) + view.getPaddingLeft() + (d61Var.a() / 2.0f);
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
            z0b z0bVar = this.P1;
            z0bVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            uk5 uk5Var2 = this.s3;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
                this.s3 = null;
            }
            uk5 uk5Var3 = new uk5(getContext(), 3);
            uk5Var3.q(!z);
            uk5Var3.u(charSequence);
            uk5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (ul.M(16.0f) + this.s0));
            float M = (iArr2[1] - ul.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            uk5Var3.setTranslationY(M + ul.M(i + 4.33f));
            uk5Var3.d = 3000L;
            uk5Var3.setPadding(ul.M(16.0f) + this.s0, 0, ul.M(16.0f) + this.s0, 0);
            uk5Var3.r0 = new ih(uk5Var3, (byte) 8);
            uk5Var3.w();
            z0bVar.addView(uk5Var3, n0f.c(100.0f, -1));
            this.s3 = uk5Var3;
            this.t3 = view;
        }
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if ((m1 instanceof TL_stars.TL_starGiftUnique) && m1.slug != null) {
            return qh7.s1(this.a).P2 + "/nft/" + m1.slug;
        }
        return null;
    }

    public final void q2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = to9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ul.M(64.0f);
        int i4 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i4, this.H0));
        mwb M2 = qwb.M(i4);
        nvb nvbVar = this.H0;
        frameLayout.setBackground(K);
        qwb.j(frameLayout, K, M2, null, nvbVar);
        j.addView(frameLayout, n0f.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624290, 42, 42, null);
        frameLayout.addView((View) imageView, n0f.r(64, 64, 17));
        imageView.d();
        TextView b = s8f.b(context, 20.0f, svb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749944;
        } else {
            i2 = 2131749850;
        }
        b.setText(fg6.M0(i2, null));
        j.addView(b, n0f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = s8f.b(context, 14.0f, svb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749945;
        } else {
            i3 = 2131749851;
        }
        b2.setText(fg6.a0(null, null, i3, fg6.c0(Math.max(10, i))));
        j.addView(b2, n0f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        alertDialog$Builder.o();
    }

    public final int r1() {
        int indexOf;
        p4b p4bVar = this.x2;
        if (p4bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                indexOf = p4bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                if (tL_starGiftUnique != null) {
                    indexOf = p4bVar.indexOf(tL_starGiftUnique);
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
        if (!wz7.o(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fg6.M0(2131749857, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131749469, null);
        if (c1()) {
            alertDialog$Builder.j(fg6.M0(2131750386, null), new nza(this, (byte) 2));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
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
            p4b p4bVar = this.x2;
            if (p4bVar != null && i2 >= 0 && i2 < p4bVar.e()) {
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
        if (er8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !wz7.o(tL_starGiftUnique)) {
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
        k97 k97Var;
        TLRPC.Message message;
        String str;
        if (qh7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ju8(this, nftitem, str, (byte) 18));
        }
        if (this.z2 != null && this.A2 == null) {
            wd wdVar = new wd(3, null, getContext());
            wdVar.t(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new iq7(this, wdVar, (byte) 28));
        } else if (this.w2 == null && (k97Var = this.y2) != null && (message = k97Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        wd wdVar2 = new wd(3, null, getContext());
                        wdVar2.t(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ju8(this, tL_messageActionStarGift, wdVar2, (byte) 16));
                        return;
                    } else if (p1() != null) {
                        wd wdVar3 = new wd(3, null, getContext());
                        wdVar3.t(500L);
                        x4b.v(this.a, false).J(p1(), new iy9(this, wdVar3, (byte) 8));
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
        ul.q3(this, 0, false, null);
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
            p4b p4bVar = this.x2;
            if (p4bVar != null && i2 >= 0 && i2 < p4bVar.e()) {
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

    public final void t2(boolean z, wd wdVar, p11 p11Var, Runnable runnable) {
        p11Var.d();
        uic h = uic.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, p11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new z85(this, z, p11Var, runnable, wdVar));
        }
    }

    public final void u2(int r13, boolean r14, defpackage.ga8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2b.u2(int, boolean, ga8):void");
    }

    public final TL_stars.TL_starGiftUnique v1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) m1;
        }
        return null;
    }

    public final void v2(boolean z) {
        m2b m2bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        qh7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z2 = !D1;
        boolean D12 = D1(this.a, v1());
        g61 g61Var = this.b2;
        if (D12) {
            qh7.s1(this.a).v5(l1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            m2bVar = this;
        } else {
            long l1 = l1();
            if (l1 >= 0) {
                if (!uic.h(this.a).p()) {
                    z31 P = j().P(2131624214, ul.P2(fg6.M0(2131750377, null), -1, 2, new yya(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                qh7 s1 = qh7.s1(this.a);
                g61Var.setLoading(true);
                qh7.s1(this.a).G0().a(l1, new hcc(this, s1, l1, (byte) 8));
                return;
            }
            m2bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            qh7.s1(m2bVar.a).v5(m2bVar.l1(), tL_inputEmojiStatusCollectible, v1, null);
        }
        ku kuVar = m2bVar.W1.J[1];
        if (!D1) {
            i = 2131231107;
            i2 = 2131750376;
        } else {
            i = 2131231108;
            i2 = 2131750379;
        }
        kuVar.e(i, fg6.M0(i2, null), true);
        if (m2bVar.r2) {
            m2bVar.dismiss();
            return;
        }
        ga8 ga8Var = new ga8((byte) 15, m2bVar, z2);
        if (m2bVar.S2.c(0)) {
            ga8Var.run();
        } else {
            m2bVar.u2(0, true, ga8Var);
        }
        g61Var.i(fg6.M0(2131747506, null), !m2bVar.V2, true);
        g61Var.g(null, !m2bVar.V2);
        g61Var.setOnClickListener(new wya(m2bVar, (byte) 13));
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

    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, z85 z85Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (z85Var != null) {
                z85Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new zj1(this, z85Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        boolean w1 = w1(false);
        v0b v0bVar = this.Q1;
        v0bVar.setPosition(w1 ? 1 : 0);
        v0bVar.D(false);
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

    public final boolean z1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || ai3.n(peer) != uic.h(this.a).e()) {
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
