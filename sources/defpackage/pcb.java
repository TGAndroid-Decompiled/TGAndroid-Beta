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
public class pcb extends k01 implements r18 {
    public static final int C3 = 0;
    public final xab A2;
    public pr5 A3;
    public boolean B2;
    public View B3;
    public TL_stars.SavedStarGift C2;
    public seb D2;
    public ug7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public bcb M2;
    public boolean N2;
    public zab O2;
    public boolean P2;
    public cs9 Q2;
    public final long R1;
    public final int[] R2;
    public final abb S1;
    public kz0 S2;
    public final wab T1;
    public int T2;
    public final jr4 U1;
    public String U2;
    public final View V1;
    public gt9 V2;
    public i75 W1;
    public mq2 W2;
    public i75 X1;
    public boolean X2;
    public final yab Y1;
    public pab Y2;
    public final lcb Z1;
    public Float Z2;
    public final xab a2;
    public rbb a3;
    public final mi6 b2;
    public ValueAnimator b3;
    public final q1c c2;
    public mq2 c3;
    public final mi6 d2;
    public boolean d3;
    public final f71 e2;
    public TL_wallet.nftItem e3;
    public final f71 f2;
    public ebd f3;
    public boolean g2;
    public fbd g3;
    public y65 h2;
    public TL_wallet.walletTransaction h3;
    public final FrameLayout i2;
    public final LinearLayout i3;
    public final mi6 j2;
    public final TextView j3;
    public final FrameLayout k2;
    public final TextView k3;
    public final View l2;
    public View l3;
    public final FrameLayout m2;
    public q99 m3;
    public ncb n2;
    public boolean n3;
    public boolean o2;
    public Boolean o3;
    public final xab p2;
    public boolean p3;
    public final ec[] q2;
    public ArrayList q3;
    public final View r2;
    public ArrayList r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final ck2 t2;
    public boolean t3;
    public final TextView u2;
    public TLRPC.PaymentForm u3;
    public final LinearLayout v2;
    public final mq2[] v3;
    public final ck2 w2;
    public final u8b w3;
    public boolean x2;
    public int x3;
    public final xab y2;
    public Boolean y3;
    public final TextView z2;
    public boolean z3;

    public pcb(Context context, int i, long j, f6c f6cVar, View view) {
        super(context, null, false, false, f6cVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.a3 = new rbb(0, 0);
        this.d3 = true;
        this.v3 = new mq2[1];
        this.w3 = new u8b(this, (byte) 16);
        this.z3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, cm.M(82.0f) / (cm.q.y + cm.m));
        this.w = true;
        this.b = new la6((byte) 27, context, this);
        abb abbVar = new abb(this, context);
        this.S1 = abbVar;
        wab wabVar = new wab(this, context);
        this.T1 = wabVar;
        wabVar.setAdapter(new ap0((byte) 7, context, this));
        C2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = j6c.b5;
        m7c.h(i2, f6cVar, view2);
        FrameLayout.LayoutParams e = zdf.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(wabVar, zdf.e(-1, -1, 119));
        G(i2);
        cm.E2(this.m1);
        abbVar.addView(this.m1, zdf.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        xab xabVar = new xab(this, context, (byte) 0);
        this.a2 = xabVar;
        xabVar.setOrientation(1);
        xabVar.setPadding(cm.M(14.0f) + this.v0, cm.M(16.0f), cm.M(14.0f) + this.v0, cm.M(68.0f));
        abbVar.addView(xabVar, zdf.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.i3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.j3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        xv2.t(textView, 1, 40.0f);
        int i4 = j6c.xi;
        m7c.X(textView, i4, f6cVar);
        linearLayout.addView(textView, zdf.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.k3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.t6, f6cVar);
        linearLayout.addView(textView2, zdf.t(-1, 20, 1, 0, 3, 0, 0));
        xabVar.addView(linearLayout, zdf.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        mi6 mi6Var = new mi6(context, f6cVar);
        this.b2 = mi6Var;
        int i5 = j6c.k5;
        m7c.X(mi6Var, i5, f6cVar);
        mi6Var.setTextSize(1, 12.0f);
        mi6Var.setGravity(17);
        mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setDisablePaddingsOffsetY(true);
        xabVar.addView(mi6Var, zdf.t(-2, -2, 1, 4, -2, 4, 16));
        mi6Var.setVisibility(8);
        q1c q1cVar = new q1c(context, f6cVar);
        this.c2 = q1cVar;
        xabVar.addView(q1cVar, zdf.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        mi6 mi6Var2 = new mi6(context, f6cVar);
        this.d2 = mi6Var2;
        m7c.X(mi6Var2, i5, f6cVar);
        mi6Var2.setTextSize(1, 12.0f);
        mi6Var2.setGravity(17);
        mi6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
        m7c.G(mi6Var2, i4, f6cVar);
        mi6Var2.setDisablePaddingsOffsetY(true);
        mi6Var2.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        xabVar.addView(mi6Var2, zdf.t(-2, -2, 1, 4, 2, 4, 8));
        mi6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i6, f6cVar), 21, 21);
        i7c M = m7c.M(i6);
        linearLayout2.setBackground(V);
        m7c.j(linearLayout2, V, null, M, f6cVar);
        ck2 ck2Var = new ck2(24, f6cVar, context);
        this.w2 = ck2Var;
        int i7 = j6c.b7;
        int i8 = j6c.d7;
        int i9 = j6c.e7;
        ck2Var.b(i7, i8, i9);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = j6c.d5;
        m7c.X(textView3, i10, f6cVar);
        xv2.q(14.0f, 1, 2131750316, textView3, null);
        linearLayout2.addView(textView3, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        xabVar.addView(linearLayout2, zdf.t(-2, -2, 1, 0, -4, 0, 4));
        nkf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new v8b(this, (byte) 26));
        linearLayout2.setVisibility(8);
        xab xabVar2 = new xab(this, context, (byte) 1);
        this.p2 = xabVar2;
        xabVar2.setOrientation(1);
        xabVar2.setPadding(cm.M(4.0f) + this.v0, cm.M(24.0f), cm.M(4.0f) + this.v0, cm.M(66.0f));
        abbVar.addView(xabVar2, zdf.e(-1, -1, 55));
        this.q2 = r7;
        ec ecVar = new ec(f6cVar, context, false);
        ecVar.a(2131231833, on6.M0(2131749778, null), on6.M0(2131749277, null));
        xabVar2.addView(r7[0], zdf.o(-1, -2));
        ec ecVar2 = new ec(f6cVar, context, false);
        ecVar2.a(2131231829, on6.M0(2131749772, null), on6.M0(2131749275, null));
        xabVar2.addView(r7[1], zdf.o(-1, -2));
        ec ecVar3 = new ec(f6cVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231936, on6.M0(2131749272, null), on6.M0(2131749273, null));
        xabVar2.addView(ecVarArr[2], zdf.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = j6c.X6;
        m7c.h(i11, f6cVar, view3);
        xabVar2.addView(view3, zdf.n(1.0f / cm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        linearLayout3.setOrientation(0);
        w2a V2 = j6c.V(j6c.u0(i6, f6cVar), 6, 6);
        i7c M2 = m7c.M(i6);
        linearLayout3.setBackground(V2);
        m7c.j(linearLayout3, V2, null, M2, f6cVar);
        ck2 ck2Var2 = new ck2(24, f6cVar, context);
        this.t2 = ck2Var2;
        ck2Var2.b(i7, i8, i9);
        ck2Var2.setDrawUnchecked(true);
        ck2Var2.a(false, false);
        ck2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ck2Var2, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        m7c.X(textView4, i10, f6cVar);
        xv2.q(14.0f, 1, 2131750324, textView4, null);
        linearLayout3.addView(textView4, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        xabVar2.addView(linearLayout3, zdf.t(-2, -2, 1, 0, 0, 0, 4));
        nkf.b(linearLayout3, 0.025f, 1.5f);
        xab xabVar3 = new xab(this, context, (byte) 2);
        this.y2 = xabVar3;
        xabVar3.setOrientation(1);
        xabVar3.setPadding(cm.M(4.0f) + this.v0, cm.M(20.0f), cm.M(4.0f) + this.v0, cm.M(66.0f));
        abbVar.addView(xabVar3, zdf.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        m7c.X(textView5, i10, f6cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(cm.o());
        xabVar3.addView(textView5, zdf.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        m7c.X(textView6, i10, f6cVar);
        textView6.setTextSize(1, 14.0f);
        le9.q(textView6, 17, null, 2131749747);
        xabVar3.addView(textView6, zdf.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(f6cVar, context, false);
        ecVar4.a(2131231833, on6.M0(2131749753, null), on6.M0(2131749754, null));
        xabVar3.addView(r6[0], zdf.o(-1, -2));
        ec ecVar5 = new ec(f6cVar, context, false);
        ecVar5.a(2131231811, on6.M0(2131749751, null), on6.M0(2131749752, null));
        xabVar3.addView(r6[1], zdf.o(-1, -2));
        ec ecVar6 = new ec(f6cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231923, on6.M0(2131749749, null), on6.M0(2131749750, null));
        xabVar3.addView(ecVarArr2[2], zdf.o(-1, -2));
        xab xabVar4 = new xab(this, context, (byte) 3);
        this.A2 = xabVar4;
        xabVar4.setOrientation(1);
        xabVar4.setPadding(cm.M(4.0f) + this.v0, cm.M(10.0f), cm.M(4.0f) + this.v0, cm.M(92.0f));
        abbVar.addView(xabVar4, zdf.e(-1, -1, 55));
        ec ecVar7 = new ec(f6cVar, context, false);
        ecVar7.a(2131231833, on6.M0(2131749698, null), on6.M0(2131749699, null));
        xabVar4.addView(r7[0], zdf.o(-1, -2));
        ec ecVar8 = new ec(f6cVar, context, false);
        ecVar8.a(2131231885, on6.M0(2131749696, null), on6.M0(2131749697, null));
        xabVar4.addView(r7[1], zdf.o(-1, -2));
        ec ecVar9 = new ec(f6cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231807, on6.M0(2131749694, null), on6.M0(2131749695, null));
        xabVar4.addView(ecVarArr3[2], zdf.o(-1, -2));
        xabVar.setAlpha(1.0f);
        xabVar2.setAlpha(0.0f);
        xabVar3.setAlpha(0.0f);
        xabVar4.setAlpha(0.0f);
        lcb lcbVar = new lcb(context, f6cVar, new u8b(this, (byte) 17), new v8b(this, (byte) 27), new v8b(this, (byte) 28), new v8b(this, (byte) 29), new hab(this, (byte) 0), new hab(this, (byte) 1), new hab(this, (byte) 2), new hab(this, (byte) 3));
        this.Z1 = lcbVar;
        lcbVar.Q.c.setOnClickListener(new v8b(this, (byte) 23));
        int i12 = this.v0;
        lcbVar.setPadding(i12, 0, i12, 0);
        abbVar.addView(lcbVar, zdf.e(-1, -2, 55));
        zs zsVar = this.l1;
        this.I1 = true;
        zsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        m7c.h(i2, f6cVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        m7c.h(i11, f6cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, zdf.a(-1.0f, 1.0f / cm.p, 55));
        f71 f = cyb.f(24, f6cVar, context, true);
        this.e2 = f;
        f.i(on6.M0(2131747437, null), false, true);
        f.g(null, false);
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = cm.M(14.0f) + this.v0;
        d.rightMargin = cm.M(14.0f) + this.v0;
        frameLayout.addView(f, d);
        abbVar.addView(frameLayout, zdf.e(-1, 72, 87));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setRoundRadius(24);
        f71Var.e();
        this.f2 = f71Var;
        f71Var.i(on6.M0(2131749648, null), false, true);
        f71Var.setVisibility(8);
        f71Var.setOnClickListener(new v8b(this, (byte) 24));
        FrameLayout.LayoutParams d2 = zdf.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(f71Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        m7c.h(i2, f6cVar, frameLayout2);
        mi6 mi6Var3 = new mi6(context, null);
        this.j2 = mi6Var3;
        mi6Var3.setTextSize(1, 12.0f);
        m7c.X(mi6Var3, i4, f6cVar);
        m7c.G(mi6Var3, i4, f6cVar);
        mi6Var3.setGravity(17);
        frameLayout2.addView(mi6Var3, zdf.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        abbVar.addView(frameLayout2, zdf.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new xu7(this, (byte) 29));
        linearLayout3.setOnClickListener(new v8b(this, (byte) 25));
        jr4 jr4Var = new jr4(context);
        this.U1 = jr4Var;
        abbVar.addView(jr4Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(cm.M(6.0f) + this.v0, 0, cm.M(6.0f) + this.v0, 0);
        abbVar.addView(frameLayout3, zdf.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        cm.E2(this.n1);
        abbVar.addView(this.n1, zdf.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        yab yabVar = new yab(context);
        this.Y1 = yabVar;
        abbVar.addView(yabVar, zdf.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        cm.n2(new nx9(yabVar, (byte) 9), 12.0f, 12, arrayList);
    }

    public static boolean B1(int i, TL_stars.StarGift starGift) {
        if (j88.p(starGift)) {
            hs hsVar = ep7.s1(i).q4;
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !hsVar.s.f;
        }
        return false;
    }

    public static boolean D1(int i, long j) {
        if (j >= 0) {
            if (ztc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return dg2.w(5, ep7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean E1(int i, long j) {
        if (j >= 0) {
            if (ztc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || !M0.creator) {
            return false;
        }
        return true;
    }

    public static boolean G1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = gl3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(q1c q1cVar, String str, String str2, float f, float f2, f6c f6cVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return q1cVar.g(str, str2, null, null);
        }
        float M = cm.M(f);
        TextView sabVar = new sab(q1cVar.getContext(), M);
        sabVar.setTypeface(cm.q1("fonts/rmono.ttf"));
        int i = 0;
        sabVar.setTextSize(0, M);
        sabVar.setLineSpacing(cm.O(f2), 1.0f);
        m7c.X(sabVar, j6c.A6, f6cVar);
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
                spannableStringBuilder.setSpan(new bw4(j6c.s6, f6cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        sabVar.setText(spannableStringBuilder);
        return q1cVar.d(sabVar, str);
    }

    public static void U0(q1c q1cVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = on6.M0(2131750314, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = on6.M0(2131750307, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = on6.M0(2131750315, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        q1cVar.f(str, starGiftAttribute.name, w1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void e2(e eVar) {
        e S = LaunchActivity.S();
        if (S == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        S.showAsSheet(eVar, obj);
    }

    public static SpannableStringBuilder h2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new mq2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new mq2(2131231169, 0), 0, spannableString2.length(), 33);
        cm.L2(spannableStringBuilder, spannableString, "👌");
        cm.L2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean j1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean k1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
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

    public static String l1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        on6 D0 = on6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return on6.a0(null, null, 2131742202, r0.format(date), D0.o0().format(date));
    }

    public static String q1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ny6.k(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return on6.M0(2131750117, null);
        }
    }

    public static String w1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return on6.M0(2131749351, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return on6.M0(2131749352, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return on6.M0(2131749354, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return on6.M0(2131749353, null);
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
        if (this.a3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final void A1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, of5 of5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift r1 = r1();
        if (r1 == null) {
            if (of5Var != null) {
                of5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.z3;
            withdrawstargift.stargift = r1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = r1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new al1(this, of5Var, twoStepVerificationActivity, z));
    }

    public final void A2(boolean z) {
        pcb pcbVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        ep7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean G1 = G1(this.a, y1());
        boolean z2 = !G1;
        boolean G12 = G1(this.a, y1());
        f71 f71Var = this.e2;
        if (G12) {
            ep7.s1(this.a).v5(n1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            pcbVar = this;
        } else {
            long n1 = n1();
            if (n1 >= 0) {
                if (!ztc.h(this.a).p()) {
                    w41 P = j().P(2131624227, cm.Q2(on6.M0(2131750350, null), -1, 2, new u8b(this, (byte) 9), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ep7 s1 = ep7.s1(this.a);
                f71Var.setLoading(true);
                ep7.s1(this.a).G0().a(n1, new pnc(this, s1, n1, (byte) 8));
                return;
            }
            pcbVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = y1.id;
            ep7.s1(pcbVar.a).v5(pcbVar.n1(), tL_inputEmojiStatusCollectible, y1, null);
        }
        je9 je9Var = pcbVar.Z1.M[1];
        if (!G1) {
            i = 2131231107;
            i2 = 2131750349;
        } else {
            i = 2131231108;
            i2 = 2131750352;
        }
        je9Var.a(i, on6.M0(i2, null), true);
        if (pcbVar.x2) {
            pcbVar.dismiss();
            return;
        }
        lb8 lb8Var = new lb8((byte) 15, pcbVar, z2);
        if (pcbVar.a3.c(0)) {
            lb8Var.run();
        } else {
            pcbVar.z2(0, true, lb8Var);
        }
        f71Var.i(on6.M0(2131747437, null), !pcbVar.d3, true);
        f71Var.g(null, !pcbVar.d3);
        f71Var.setOnClickListener(new v8b(pcbVar, (byte) 17));
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        if (this.a3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        kz0 kz0Var = new kz0(this, (byte) 10);
        this.S2 = kz0Var;
        return kz0Var;
    }

    public final void B2() {
        FrameLayout frameLayout = this.k2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.m2;
        FrameLayout frameLayout3 = this.i2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.a3.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.a3.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.a3.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || gl3.n(peer) != ztc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void C2() {
        boolean z1 = z1(false);
        wab wabVar = this.T1;
        wabVar.setPosition(z1 ? 1 : 0);
        wabVar.D(false);
        if (this.D2 != null && !z1(true) && this.D2.e() < this.D2.c()) {
            this.D2.a();
        }
    }

    @Override
    public final int D0() {
        return cm.M(12.0f);
    }

    public final void D2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        TL_wallet.nftItem nftitem = this.e3;
        LinearLayout linearLayout = this.v2;
        if (nftitem != null && y1 != null) {
            this.b2.setVisibility(8);
            this.d2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (y1.host_id != null) {
                z = true;
            }
            this.w2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    @Override
    public final CharSequence E0() {
        return this.U2;
    }

    public final TL_wallet.nftItem E2() {
        TL_wallet.nftItem nftitem = this.e3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique y1 = y1();
        if (x2(y1)) {
            c D = c.D(this.a);
            if (y1 != null && !TextUtils.isEmpty(y1.gift_address)) {
                ArrayList arrayList = D.B().b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
                    if (c.b(nftitem2.address, y1.gift_address)) {
                        return nftitem2;
                    }
                }
                TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
                nftitem3.address = y1.gift_address;
                nftitem3.owner_address = D.y();
                nftitem3.index = "";
                nftitem3.name = y1.title + " #" + y1.num;
                nftitem3.gift = y1;
                return nftitem3;
            }
            return null;
        }
        return null;
    }

    public final boolean F1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (wz8.B(tL_starGiftUnique) && j88.p(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.e3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || gl3.n(peer) != ztc.h(this.a).e()) {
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

    public final void H1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.G2 = tL_starGiftUnique;
        l2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void I1(ee eeVar, ug7 ug7Var) {
        eeVar.dismiss();
        this.J2 = true;
        i2(ug7Var, null);
        super.show();
    }

    public final void J1(ee eeVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            eeVar.dismiss();
            this.L2 = true;
            k2(savedStarGift, null);
            super.show();
            return;
        }
        eeVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            w41 Q = d51.b0(S).Q(2131624012, 36, on6.M0(2131748234, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void K1(long j) {
        kk kkVar;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (!this.e2.U && y1 != null && !B1(this.a, y1) && !F1(y1)) {
            if (j88.p(y1) && !ep7.s1(this.a).q4.x0.f) {
                e S = LaunchActivity.S();
                dismiss();
                if (S != null) {
                    S.presentFragment(new c0c());
                }
            } else if (j88.p(y1)) {
                if (this.G2 != null && this.H2 && j != ztc.h(this.a).e()) {
                    e65 e65Var = new e65(getContext(), this.K0, y1, j);
                    e65Var.D1 = new yp1(this, e65Var, y1, j, (byte) 9);
                    e65Var.show();
                    return;
                }
                Y0(y1, j, null, true, null);
            } else {
                if (y1.resale_ton_only) {
                    kkVar = kk.b;
                } else {
                    kkVar = kk.a;
                }
                kk kkVar2 = kkVar;
                if (this.G2 != null && this.H2 && j != ztc.h(this.a).e()) {
                    e65 e65Var2 = new e65(getContext(), this.K0, y1, j);
                    e65Var2.D1 = new tq1(this, e65Var2, y1, j, kkVar2, (byte) 4);
                    e65Var2.show();
                    return;
                }
                this.e2.setLoading(true);
                afb.u(this.a, kkVar2).E(y1, j, null, true, new c9b(this, null, kkVar2, y1, j, null, true));
            }
        }
    }

    public final void L1() {
        pab pabVar = this.Y2;
        if (pabVar != null && !pabVar.L) {
            pabVar.dismiss();
        }
        String s1 = s1();
        pab pabVar2 = new pab(this, getContext(), s1, s1, this.K0);
        this.Y2 = pabVar2;
        pabVar2.m2 = new it8(this, (byte) 20);
        pabVar2.show();
    }

    public final void M1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.M1():void");
    }

    public final void N1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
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
            d51.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new fab(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                j88.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                cyb.v(null, 2131750641, d51.Y(), null);
            } else {
                d51.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = on6.M0(2131749813, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = j6c.d5;
            m7c.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (on6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(cm.V2(on6.M0(2131749817, null)));
            linearLayout.addView(textView, zdf.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231632);
            if (on6.a0) {
                i2 = cm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = cm.M(9.0f);
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            m7c.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (on6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(cm.V2(on6.M0(2131749816, null)));
            if (on6.a0) {
                linearLayout2.addView(textView2, zdf.o(-1, -2));
                linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, zdf.o(-2, -2));
                linearLayout2.addView(textView2, zdf.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231632);
            if (on6.a0) {
                i4 = cm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = cm.M(9.0f);
            if (on6.a0) {
                M2 = 0;
            } else {
                M2 = cm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            m7c.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            m7c.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (on6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(cm.V2(on6.M0(2131749815, null)));
            if (on6.a0) {
                linearLayout3.addView(textView3, zdf.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, zdf.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, zdf.o(-2, -2));
                linearLayout3.addView(textView3, zdf.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(on6.M0(2131749812, null), new ffa(this, (byte) 18));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                m7c.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (on6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                le9.q(textView4, i7 | 48, null, 2131749814);
                linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(on6.M0(2131747437, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(eeVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    public final void O1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        if (j88.A(y1)) {
            if (d1()) {
                T1();
                return;
            } else {
                j88.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(y1.fixed_sale));
                return;
            }
        }
        fhb.r1(getContext(), this.a, y1, new mab(this, y1, (byte) 2), this.K0);
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.P1():void");
    }

    public final void Q1() {
        if (ztc.h(this.a).p() && (G1(this.a, y1()) || this.X2)) {
            A2(false);
            return;
        }
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        TLRPC.Peer peer = y1.owner_id;
        if (peer == null) {
            peer = y1.host_id;
        }
        long n = gl3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(y1.title);
        sb.append(" #");
        this.z2.setText(on6.a0(null, null, 2131749746, ny6.k(y1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131749748, null));
        if (!ztc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mq2 mq2Var = this.W2;
            if (mq2Var == null) {
                mq2Var = new mq2(2131232257, 0);
                this.W2 = mq2Var;
            }
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        f71 f71Var = this.e2;
        f71Var.i(spannableStringBuilder, true, true);
        f71Var.g(null, true);
        f71Var.setOnClickListener(new v8b(this, (byte) 11));
        this.Z1.setWearPreview(ep7.s1(this.a).b2(n));
        z2(2, true, null);
    }

    public final void R1(boolean z) {
        int i;
        ug7 ug7Var = this.E2;
        int i2 = 0;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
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
            alertDialog$Builder.a.V = on6.M0(2131749690, null);
            alertDialog$Builder.a.X = on6.a0(null, null, 2131749691, on6.x(i, true));
            y40.v(null, 2131747437, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(y1.gift_address) && !ep7.s1(this.a).q4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = on6.M0(2131749705, null);
            alertDialog$Builder2.a.X = on6.M0(2131749706, null);
            y40.v(null, 2131747437, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, y1.gift_id, y1.getDocument(), y1.title);
            if (a1()) {
                obb obbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique y12 = y1();
                if (y12 == null) {
                    obbVar.getClass();
                } else {
                    while (true) {
                        mbb[] mbbVarArr = obbVar.n;
                        if (i2 >= mbbVarArr.length) {
                            break;
                        }
                        mbb mbbVar = mbbVarArr[i2];
                        TL_stars.StarGift starGift = mbbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            mbbVar.a(y12, true);
                            break;
                        }
                        i2++;
                    }
                    obbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new b9b(this, (byte) 1));
        if (this.V2 == null) {
            gt9 gt9Var = new gt9(this.a, y1.gift_id);
            this.V2 = gt9Var;
            gt9Var.a();
        }
        this.Z1.Q.setOnAddGift(new mab(this, y1, (byte) 1));
        this.Z1.Q.setOnClose(new jab(this, (byte) 2));
        this.Z1.Q.setOnPendingTap(new jab(this, (byte) 3));
        z2(4, true, null);
    }

    public final void S1(long j) {
        if (j > 0 && muc.c(ep7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, cm.V2(on6.a0(null, null, 2131743264, gl3.s(j)))).k(false);
        } else {
            new u75(getContext(), this.a, j, null, new z8b(this, (byte) 0)).show();
        }
    }

    public final void T1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 != null && y1.fixed_sale) {
            if (!d1()) {
                return;
            }
            q88 q88Var = new q88(this.a, this.K0, new g9b(this, r5, y1, (byte) 1), getContext());
            q88[] q88VarArr = {q88Var};
            kk kkVar = kk.b;
            long j = y1.getResellAmount(kkVar).b;
            q88Var.t1 = true;
            q88Var.u1 = j;
            q88Var.q1.setText(on6.M0(2131750189, null));
            if (j > 0) {
                String b = jk.j(j, kkVar).b();
                EditTextBoldCursor editTextBoldCursor = q88Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                q88Var.v1 = true;
                editTextBoldCursor.setText(b);
                q88Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            q88Var.x0(q88Var.r1);
            q88VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = on6.M0(2131750189, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131749558, null);
        alertDialog$Builder.j(on6.M0(2131750359, null), new l9b(this, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public final void U1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (!d1()) {
            return;
        }
        q88[] q88VarArr = {new q88(this.a, this.K0, new g9b(this, q88VarArr, y1, (byte) 0), getContext())};
        hs hsVar = ep7.s1(this.a).q4;
        q88 q88Var = q88VarArr[0];
        if (y1 != null && y1.onchain_sale) {
            z = y1.fixed_sale;
        } else {
            z = hsVar.t.f;
        }
        q88Var.w1 = z;
        if (!q88Var.t1) {
            TextView textView = q88Var.q1;
            if (z) {
                i = 2131749433;
            } else {
                i = 2131749420;
            }
            textView.setText(on6.M0(i, null));
        }
        q88Var.x0(q88Var.r1);
        q88VarArr[0].show();
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        bcb bcbVar;
        boolean z2;
        Runnable runnable;
        Runnable y49Var;
        c71[] c71VarArr;
        float f;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = on6.M0(2131750314, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = on6.M0(2131750307, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = on6.M0(2131750315, null);
            z = false;
        } else {
            return;
        }
        if (!this.N2 && ((bcbVar = this.M2) == null || !bcbVar.o)) {
            boolean[] zArr = new boolean[1];
            b71[] b71VarArr = new b71[1];
            Integer[] numArr = new Integer[1];
            String w1 = w1(starGiftAttribute.rarity, numArr);
            if (this.Q2 != null && (o1() instanceof TL_stars.TL_starGiftUnique)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                y49Var = new gka(this, starGiftAttribute, (byte) 22);
            } else if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                y49Var = new y49(this, zArr, starGiftAttribute, b71VarArr, (byte) 28);
            } else {
                runnable = null;
                TableRow f2 = this.c2.f(M0, starGiftAttribute.name, w1, runnable, numArr[0]);
                b71VarArr[0] = (b71) ((n1c) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof n1c) {
                        n1c n1cVar = (n1c) childAt;
                        if (n1cVar.getChildCount() > 0 && (n1cVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) n1cVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (c71 c71Var : (c71[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), c71.class)) {
                                    c71Var.n = cm.M(1.0f);
                                    int u0 = j6c.u0(j6c.C6, this.K0);
                                    Integer num = c71Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        c71Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    c71Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new w9b(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), cm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        ea1 ea1Var = new ea1(getContext(), j6c.u0(j6c.C6, this.K0));
                        ea1Var.setContentDescription(on6.M0(2131749658, null));
                        ea1Var.setOnClickListener(new wya(f2, (byte) 5));
                        nkf.b(ea1Var, 0.15f, 1.5f);
                        viewGroup.addView(ea1Var, zdf.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new lq3(runnable, (byte) 9));
                    return;
                }
                return;
            }
            runnable = y49Var;
            TableRow f22 = this.c2.f(M0, starGiftAttribute.name, w1, runnable, numArr[0]);
            b71VarArr[0] = (b71) ((n1c) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        gcb gcbVar = new gcb(getContext(), this.K0, new b9b(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        q1c q1cVar = this.c2;
        tableRow.addView(new p1c(q1cVar, M0), layoutParams);
        tableRow.addView(new n1c(q1cVar, gcbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        q1cVar.addView(tableRow);
        bcb bcbVar2 = this.M2;
        if (bcbVar2 != null) {
            if (!z) {
                bcbVar2.d = gcbVar;
            }
            if (z) {
                bcbVar2.c = gcbVar;
            }
            if (z) {
                bcbVar2.b = gcbVar;
            }
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (d1()) {
            Context context = getContext();
            int i = this.a;
            f6c f6cVar = this.K0;
            f71 f71Var = this.e2;
            Objects.requireNonNull(f71Var);
            hi7 hi7Var = new hi7(f71Var, (byte) 7);
            d51 j = j();
            u8b u8bVar = new u8b(this, (byte) 10);
            HashMap hashMap = j88.a;
            if (y1 != null && !TextUtils.isEmpty(y1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = y1.slug;
                j88.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(y1.fixed_sale), f6cVar, hi7Var, j, new xf5(y1, context, i, f6cVar, j88.j(y1), u8bVar), null);
            }
        }
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        f6c f6cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i3, f6cVar, mode);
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
        linearLayout.addView(imageView, zdf.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = j6c.l5;
        m7c.X(textView, i6, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232264);
            m7c.s(imageView2, i6, this.K0, mode);
            linearLayout.addView(imageView2, zdf.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(long j) {
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !muc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == ztc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            afb.v(this.a, false).M(n1());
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
                    k2(savedStarGift2, this.D2);
                    this.q3 = null;
                    this.N2 = false;
                    seb sebVar = this.D2;
                    if (sebVar != null) {
                        sebVar.d();
                    } else {
                        afb.v(this.a, false).M(this.R1);
                    }
                    cm.f3(runnable);
                    return;
                }
            }
            if (this.D2 == null) {
                afb.v(this.a, false).M(n1());
            }
            this.N2 = true;
            this.C2 = null;
            this.B2 = false;
            ug7 ug7Var = new ug7(this.a, message, false, false);
            ug7Var.S5();
            i2(ug7Var, this.D2);
            this.q3 = null;
            this.N2 = false;
            cm.f3(runnable);
            return;
        }
        afb.v(this.a, false).M(n1());
        dismiss();
    }

    public final void X1(boolean z, k21 k21Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        wh whVar = new wh(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = whVar;
        twoStepVerificationActivity.d0 = p1();
        twoStepVerificationActivity.F0(new eza(this, runnable, k21Var, twoStepVerificationActivity));
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, e65 e65Var) {
        d51 j2;
        seb sebVar = this.D2;
        if (e65Var != null) {
            az0 az0Var = e65Var.c;
            cm.w1(az0Var.findFocus());
            j2 = new d51(az0Var, this.K0);
        } else {
            j2 = j();
        }
        j88.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new i9b(this, e65Var, (byte) 0), j2, new j9b(this, e65Var, (byte) 0), new k9b(sebVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    public final void Y1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.Y1():void");
    }

    public final boolean Z0() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (r1() == null) {
            return false;
        }
        ug7 ug7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (ug7Var != null) {
            TLRPC.MessageAction messageAction = ug7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean T3 = ug7Var.T3();
                if (ug7.B0(this.E2.k) == ztc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) ep7.s1(this.a).q4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                if (((z || (T3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !E1(this.a, gl3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g2 = ((int) ep7.s1(this.a).q4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.R1;
                if (E1(i2, j)) {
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

    public final void Z1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, yvc yvcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder V2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
            str = muc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = ep7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new qbb(getContext(), y1, user), zdf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        m7c.X(textView, j6c.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = on6.K("Gift2TransferPriceText", (int) j2, ',', p1(), gl3.s(j));
            } else {
                a0 = on6.a0(null, null, 2131749826, p1(), str);
            }
            V2 = cm.V2(a0);
        }
        textView.setText(V2);
        linearLayout.addView(textView, zdf.t(-1, -2, 48, 24, 4, 24, 4));
        q1c q1cVar = new q1c(getContext(), this.K0);
        U0(q1cVar, afb.i(y1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(q1cVar, afb.i(y1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(q1cVar, afb.i(y1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(y1.slug) && (y1.flags & 256) != 0) {
            yj0.h();
            q1cVar.g(on6.M0(2131749294, null), y40.i("~", yj0.f(y1.value_currency, yj0.h().g(y1.value_currency), y1.value_amount, true)), null, null);
        }
        linearLayout.addView(q1cVar, zdf.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = fhb.b1(on6.a0(null, null, 2131749833, Integer.valueOf((int) j2)));
        } else {
            M0 = on6.M0(2131749834, null);
        }
        alertDialog$Builder.j(M0, new c92(yvcVar, (byte) 3));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.Y0 = z;
        eeVar.show();
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null || y1.crafted || j88.p(y1) || !E1(this.a, gl3.n(y1.owner_id))) {
            return false;
        }
        ug7 ug7Var = this.E2;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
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

    public final void a2(long j, yvc yvcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            ug7 ug7Var = this.E2;
            if (ug7Var != null && (message = ug7Var.k) != null) {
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
        Z1(j, j2, null, true, yvcVar);
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.b1():boolean");
    }

    public final void b2() {
        TL_stars.InputSavedStarGift r1;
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
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
        if (this.b3 == null && (r1 = r1()) != null) {
            ug7 ug7Var = this.E2;
            long j4 = this.R1;
            if (ug7Var != null) {
                TLRPC.MessageAction messageAction = ug7Var.k.action;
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
                        if (gl3.n(tL_messageActionStarGift.from_id) != this.E2.a1()) {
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
                    i = 2131750325;
                } else {
                    i = 2131750326;
                }
                textView.setText(on6.M0(i, null));
            } else if (z2) {
                textView.setText(on6.M0(2131750323, null));
            } else {
                textView.setText(on6.M0(2131750324, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            ck2 ck2Var = this.t2;
            ck2Var.a(z5, false);
            if (this.q3 != null) {
                if (j3 > j || this.u3 != null) {
                    c2();
                    return;
                }
            } else {
                afb.v(this.a, false).H(j2, new z8b(this, (byte) 2));
            }
            if (j3 <= j && this.u3 == null) {
                this.t3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ep7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = ck2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = r1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = ty0.u(this.K0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new oab(this, (byte) 0));
            }
        }
    }

    public final boolean c1() {
        boolean z;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique y1;
        TLRPC.Peer peer;
        if (this.h3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique y12 = y1();
            if (this.e3 == null && !C1(y1()) && ((y1 = y1()) == null || (peer = y1.host_id) == null || gl3.n(peer) != ztc.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = r78.a;
            if (y12 != null && !TextUtils.isEmpty(y12.gift_address) && !TextUtils.isEmpty(y12.owner_address) && !TextUtils.isEmpty(y12.slug) && !z && y12.offer_min_amount > 0 && (((arrayList = y12.resell_amount) == null || arrayList.isEmpty()) && ep7.s1(i).q4.x0.f)) {
                long n = gl3.n(y12.owner_id);
                if ((n == 0 || n != ztc.h(i).e()) && (TextUtils.isEmpty(y12.owner_address) || (y = c.D(i).y()) == null || !c.b(y12.owner_address, y))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.c2():void");
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 != null && !TextUtils.isEmpty(y1.slug)) {
            if (this.e3 != null || F1(y1) || C1(y1) || (j88.A(y1) && D1(this.a, gl3.n(y1.owner_id)))) {
                hs hsVar = ep7.s1(this.a).q4;
                if (hsVar.x0.f) {
                    if (hsVar.s.f || hsVar.t.f || F1(y1)) {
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

    public final void d2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (!w2() && E2() != null && y1 != null && !TextUtils.isEmpty(y1.slug)) {
            ?? obj = new Object();
            obj.a = on6.M0(2131749827, null);
            obj.b = true;
            obj.e = new kab(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            y65 y65Var = new y65(context, i, false, kl0.a(i).b(), null, obj, this.K0);
            y65[] y65VarArr = {y65Var};
            y65Var.show();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.J3;
        lcb lcbVar = this.Z1;
        boolean z = true;
        if (i == i3) {
            if (this.D2 == ((reb) objArr[1])) {
                obb obbVar = lcbVar.Q;
                if (obbVar == null || !obbVar.m0) {
                    C2();
                }
            }
        } else if (i == v18.e4) {
            lcbVar.setInWallet((this.h3 == null && this.e3 == null && x2(y1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.a3.c(4) && this.Z1.Q.m0) {
            return;
        }
        gt9 gt9Var = this.V2;
        if (gt9Var != null) {
            gt9Var.b();
            this.V2 = null;
        }
        w41.h(this.c);
        bcb bcbVar = this.M2;
        if (bcbVar != null) {
            bcbVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (this.g2 && this.H2 && this.G2 != null && y1 != null && y1.resell_amount != null && x1() == ztc.h(this.a).e() && !B1(this.a, y1) && !F1(y1)) {
            return true;
        }
        return false;
    }

    public final void f1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = on6.M0(2131750191, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131750192, null);
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 != null && !TextUtils.isEmpty(y1.slug)) {
            alertDialog$Builder.j(on6.M0(2131747411, null), new lab(this, y1, (byte) 1));
        }
        wz8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder f2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = gl3.q(ep7.s1(this.a).b2(gl3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return cm.Q2(on6.a0(null, null, 2131749967, y40.i("@", q)), -1, 0, new f9b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void g1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, k21 k21Var, y65 y65Var) {
        boolean z;
        TL_wallet.nftItem E2 = E2();
        TL_stars.TL_starGiftUnique y1 = y1();
        if (E2 != null && y1 != null && !TextUtils.isEmpty(y1.slug)) {
            if (this.e3 != null) {
                z = true;
            } else {
                z = false;
            }
            String p1 = p1();
            k21Var.d();
            v9b v9bVar = new v9b(this, j2, k21Var, j, y1, E2, y65Var, z, p1);
            if (stargiftdepositpayload != null) {
                v9bVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = ep7.s1(this.a).j1(j);
            depositstargift.slug = y1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc((byte) 0), new kw0(this, k21Var, y65Var, v9bVar, (byte) 16));
        }
    }

    public final SpannableStringBuilder g2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return f2(starGift.released_by);
        }
        return null;
    }

    public final void h1(long j, yvc yvcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift r1 = r1();
        if (r1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            } else {
                ug7 ug7Var = this.E2;
                if (ug7Var != null && (message = ug7Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = gl3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.stargift = r1;
                transferstargift.to_id = ep7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new q17(this, yvcVar, j, j3, (byte) 2));
                return;
            }
            afb v = afb.v(this.a, false);
            if (!v.e) {
                v.o(new zg9(this, v, j, yvcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = r1;
            tL_inputInvoiceStarGiftTransfer.to_id = ep7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = ty0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new hl5(this, tL_inputInvoiceStarGiftTransfer, j, j3, yvcVar));
        }
    }

    public final void i1() {
        TL_stars.InputSavedStarGift r1;
        long j;
        f71 f71Var = this.e2;
        if (!f71Var.U && (r1 = r1()) != null) {
            ug7 ug7Var = this.E2;
            String str = null;
            long j2 = 0;
            if (ug7Var != null) {
                TLRPC.MessageAction messageAction = ug7Var.k.action;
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
            if (i > 0 || this.u3 != null) {
                f71Var.setLoading(true);
                int i2 = 0;
                ck2 ck2Var = this.t2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = ck2Var.a.q;
                    upgradestargift.stargift = r1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new x9b(this, r1, (byte) 0));
                    return;
                }
                afb v = afb.v(this.a, false);
                if (!v.e) {
                    v.o(new gka(this, v, (byte) 25));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.u3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ep7.s1(this.a).j1(this.R1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = ck2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = r1;
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.u3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new cv0(this, str, r1, j2, (byte) 6));
            }
        }
    }

    public final void i2(defpackage.ug7 r58, defpackage.seb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.i2(ug7, seb):void");
    }

    @Override
    public d51 j() {
        return new d51(this.m2, this.K0);
    }

    @Override
    public final void j0() {
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
    }

    public final void j2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, seb sebVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        bcb bcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = sebVar;
        if (this.h3 == null && tL_starGiftUnique.resell_amount != null && !D1(this.a, gl3.n(tL_starGiftUnique.owner_id)) && !B1(this.a, tL_starGiftUnique) && !F1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.H2 = z;
        if (!this.N2 && (bcbVar = this.M2) != null && bcbVar.o && (tL_starGiftUnique2 = bcbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            bcbVar.a();
            this.M2 = null;
            lcb lcbVar = this.Z1;
            lcbVar.b.setAlpha(1.0f);
            lcbVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        l2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.h3;
        int i = 8;
        mi6 mi6Var = this.b2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            mi6Var.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str3, (byte) 0), null), true, cm.M(2.6666667f), cm.M(0.66f)));
            mi6Var.setVisibility(0);
            m7c.X(mi6Var, j6c.k5, this.K0);
        } else {
            f = 0.66f;
            mi6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.h3;
        mi6 mi6Var2 = this.d2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            mi6Var2.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str3, (byte) 1), null), true, cm.M(2.6666667f), cm.M(f)));
            mi6Var2.setVisibility(0);
        } else {
            mi6Var2.setVisibility(8);
        }
        D2();
        if (this.H2) {
            m2(tL_starGiftUnique);
            this.e2.setOnClickListener(new v8b(this, (byte) 16));
        }
        boolean e1 = e1();
        f71 f71Var = this.f2;
        if (f71Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != e1) {
            if (e1) {
                i = 0;
            }
            f71Var.setVisibility(i);
            xab xabVar = this.a2;
            int paddingLeft = xabVar.getPaddingLeft();
            int paddingTop = xabVar.getPaddingTop();
            int paddingRight = xabVar.getPaddingRight();
            if (e1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            xabVar.setPadding(paddingLeft, paddingTop, paddingRight, cm.M(f2));
        }
        if (this.d3) {
            z2(0, false, null);
            this.l1.m0(1);
            this.d3 = false;
        }
        C2();
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            G(j6c.b5);
            lcb lcbVar = this.Z1;
            if (lcbVar != null) {
                lcbVar.l();
            }
            mq2 mq2Var = this.c3;
            if (mq2Var != null) {
                Drawable drawable = mq2Var.c;
                if (drawable instanceof mcb) {
                    ((mcb) drawable).d.setColor(j6c.u0(j6c.xi, this.K0));
                    f71 f71Var = this.e2;
                    if (f71Var != null) {
                        f71Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void k2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r36, defpackage.seb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.k2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, seb):void");
    }

    public final void l2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r40, boolean r41, org.telegram.tgnet.TLObject r42, org.telegram.tgnet.TLRPC.TL_textWithEntities r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.l2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    public final int m1() {
        if (this.a3.d(1)) {
            return this.p2.getMeasuredHeight();
        }
        if (this.a3.d(2)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.a3.d(3)) {
            return this.A2.getMeasuredHeight();
        }
        if (this.a3.d(4)) {
            return 0;
        }
        return this.a2.getMeasuredHeight();
    }

    public final void m2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        jk resellAmount = tL_starGiftUnique.getResellAmount(kk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        kk kkVar = kk.b;
        CharSequence charSequence = null;
        f71 f71Var = this.e2;
        if (z) {
            f71Var.i(fhb.B1(fhb.d1(on6.a0(null, null, 2131745749, tL_starGiftUnique.getResellAmount(kkVar).d()), true), true), !this.d3, true);
            if (!j88.p(tL_starGiftUnique)) {
                charSequence = fhb.b1(on6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            f71Var.g(charSequence, !this.d3);
            return;
        }
        f71Var.i(fhb.b1(on6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.d3, true);
        jk resellAmount2 = tL_starGiftUnique.getResellAmount(kkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && j88.g(this.a, tL_starGiftUnique, x1())) {
            charSequence = fhb.B1(fhb.d1(on6.a0(null, null, 2131745750, resellAmount2.d()), true), true);
        }
        f71Var.g(charSequence, !this.d3);
    }

    public final long n1() {
        TLRPC.Peer peer;
        ug7 ug7Var = this.E2;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return gl3.n(peer2);
                    }
                    if (ug7Var.T3()) {
                        return ug7.B0(this.E2.k);
                    }
                    return ztc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return gl3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return gl3.n(peer3);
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
                return gl3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.R1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
        if (tL_starGiftUnique != null) {
            return gl3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void n2() {
        lcb lcbVar = this.Z1;
        lcbVar.S = true;
        xab xabVar = this.a2;
        xabVar.setPadding(xabVar.getPaddingLeft(), cm.M(18.0f), xabVar.getPaddingRight(), xabVar.getPaddingBottom());
        q1c q1cVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q1cVar.getLayoutParams();
        marginLayoutParams.bottomMargin = cm.M(9.33f);
        q1cVar.setLayoutParams(marginLayoutParams);
        lcbVar.d[0].setOnClickListener(new v8b(this, (byte) 15));
        mi6 mi6Var = lcbVar.H[0];
        if (mi6Var != null) {
            mi6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift o1() {
        ug7 ug7Var = this.E2;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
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

    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = ztc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        D2();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.J3);
        v18.f(this.a).b(this, v18.e4);
    }

    @Override
    public final void onBackPressed() {
        lcb lcbVar;
        obb obbVar;
        if (this.a3.c(4) && (lcbVar = this.Z1) != null && (obbVar = lcbVar.Q) != null) {
            if (obbVar.m0) {
                return;
            }
            if (obbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.x2 && this.a3.b > 0 && !this.e2.U && !this.p3) {
            ug7 ug7Var = this.E2;
            if (ug7Var != null) {
                i2(ug7Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    k2(savedStarGift, this.D2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                    if (tL_starGiftUnique != null) {
                        j2(this.F2, tL_starGiftUnique, this.D2);
                    }
                }
            }
            z2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.J3);
        v18.f(this.a).n(this, v18.e4);
    }

    public final String p1() {
        TL_stars.StarGift o1 = o1();
        if (o1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) o1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return ny6.k(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void p2(boolean z) {
        int i;
        Object obj;
        i75 i75Var;
        i75 i75Var2;
        i75 i75Var3;
        int t1 = t1();
        if (t1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + t1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < t1 : i3 > t1)) {
                i2 = i3;
            }
            seb sebVar = this.D2;
            if (sebVar != null && i2 >= 0 && i2 < sebVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    i75Var = this.X1;
                } else {
                    i75Var = this.W1;
                }
                if (i75Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            i75Var3 = this.X1;
                        } else {
                            i75Var3 = this.W1;
                        }
                        if (j1(i75Var3.C2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            i75Var2 = this.X1;
                        } else {
                            i75Var2 = this.W1;
                        }
                        if (k1(i75Var2.G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                i75 i75Var4 = new i75(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    i75Var4.n2();
                }
                cs9 cs9Var = this.Q2;
                if (cs9Var != null) {
                    i75Var4.Q2 = cs9Var;
                }
                if (this.g2) {
                    i75Var4.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    i75Var4.k2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    i75Var4.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                cm.E2(i75Var4.b);
                if (z) {
                    this.X1 = i75Var4;
                } else {
                    this.W1 = i75Var4;
                }
            }
        }
    }

    public final void q2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        TLRPC.Peer peer = y1.owner_id;
        if (peer == null) {
            peer = y1.host_id;
        }
        long n = gl3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(y1.title);
        sb.append(" #");
        this.z2.setText(on6.a0(null, null, 2131749746, ny6.k(y1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131749748, null));
        if (n == ztc.h(this.a).e() && !ztc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mq2 mq2Var = this.W2;
            if (mq2Var == null) {
                mq2Var = new mq2(2131232257, 0);
                this.W2 = mq2Var;
            }
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        f71 f71Var = this.e2;
        f71Var.i(spannableStringBuilder, true, true);
        f71Var.g(null, true);
        f71Var.setOnClickListener(new v8b(this, (byte) 12));
        this.Z1.setWearPreview(ep7.s1(this.a).b2(n));
        z2(2, false, null);
        this.x2 = true;
    }

    public final TL_stars.InputSavedStarGift r1() {
        TLRPC.Message message;
        long B0;
        TLRPC.Message message2;
        long B02;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ep7.s1(this.a).j1(j);
            ug7 ug7Var = this.E2;
            if (ug7Var != null && (message3 = ug7Var.k) != null) {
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
        ug7 ug7Var2 = this.E2;
        if (ug7Var2 != null && (message2 = ug7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ep7 s1 = ep7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = gl3.n(peer);
                } else {
                    B02 = ug7.B0(this.E2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (ug7Var2 != null && (message = ug7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ep7 s12 = ep7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = gl3.n(peer2);
                } else {
                    B0 = ug7.B0(this.E2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        ug7 ug7Var3 = this.E2;
        if (ug7Var3 != null) {
            TLRPC.Message message4 = ug7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = ug7Var3.f1();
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

    public final void r2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique y1 = y1();
        TL_stars.InputSavedStarGift r1 = r1();
        if (r1 != null && y1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = r1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = ty0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new xv0(this, charSequence, y1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
        }
    }

    @Override
    public final void s0(int i) {
        super.s0(i);
        cm.r3(this, 0, false, null);
    }

    public final String s1() {
        TL_stars.StarGift o1 = o1();
        if ((o1 instanceof TL_stars.TL_starGiftUnique) && o1.slug != null) {
            return ep7.s1(this.a).S2 + "/nft/" + o1.slug;
        }
        return null;
    }

    public final void s2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        Context context = getContext();
        new l65(this.a, gl3.n(y1.owner_id), new u8b(this, (byte) 7), this.K0, context, y1).show();
    }

    @Override
    public final void show() {
        ug7 ug7Var;
        TLRPC.Message message;
        String str;
        if (ep7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.e3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new nh8((r18) this, (Object) nftitem, str, (byte) 22));
        }
        if (this.F2 != null && this.G2 == null) {
            ee eeVar = new ee(3, null, getContext());
            eeVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new ym7(this, eeVar, (byte) 28));
        } else if (this.C2 == null && (ug7Var = this.E2) != null && (message = ug7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ee eeVar2 = new ee(3, null, getContext());
                        eeVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new nh8(this, tL_messageActionStarGift, eeVar2, (byte) 20));
                        return;
                    } else if (r1() != null) {
                        ee eeVar3 = new ee(3, null, getContext());
                        eeVar3.r(500L);
                        afb.v(this.a, false).J(r1(), new tv9(this, eeVar3, (byte) 11));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final int t1() {
        int indexOf;
        seb sebVar = this.D2;
        if (sebVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                indexOf = sebVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    indexOf = sebVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift o1 = o1();
            for (int i = 0; i < this.D2.e(); i++) {
                Object obj = this.D2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.C2;
                    if (savedStarGift2 != null) {
                        if (j1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                            return i;
                        }
                    }
                    if (o1 != null) {
                        TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                        if (o1 != starGift) {
                            if ((o1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && o1.id == starGift.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && k1(this.G2, (TL_stars.TL_starGiftUnique) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final void t2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        c71 c71Var;
        float primaryHorizontal;
        int i;
        pr5 pr5Var = this.A3;
        if ((pr5Var == null || !pr5Var.c0 || this.B3 != view) && view != null) {
            if (z) {
                if (view instanceof t3b) {
                    t3b t3bVar = (t3b) view;
                    primaryHorizontal = (t3bVar.getRightDrawableWidth() / 2.0f) + t3bVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof t3b) {
                    layout = ((t3b) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        c71[] c71VarArr = (c71[]) spanned.getSpans(0, spanned.length(), c71.class);
                        if (c71VarArr != null && c71VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(c71VarArr[c71VarArr.length - 1])) + view.getPaddingLeft() + (c71Var.a() / 2.0f);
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
            abb abbVar = this.S1;
            abbVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            pr5 pr5Var2 = this.A3;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
                this.A3 = null;
            }
            pr5 pr5Var3 = new pr5(getContext(), 3);
            pr5Var3.r(!z);
            pr5Var3.v(charSequence);
            pr5Var3.q(0.0f, (iArr2[0] + primaryHorizontal) - (cm.M(16.0f) + this.v0));
            float M = (iArr2[1] - cm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            pr5Var3.setTranslationY(M + cm.M(i + 4.33f));
            pr5Var3.d = 3000L;
            pr5Var3.setPadding(cm.M(16.0f) + this.v0, 0, cm.M(16.0f) + this.v0, 0);
            pr5Var3.u0 = new ph(pr5Var3, (byte) 8);
            pr5Var3.x();
            abbVar.addView(pr5Var3, zdf.c(100.0f, -1));
            this.A3 = pr5Var3;
            this.B3 = view;
        }
    }

    public final TL_stars.SavedStarGift u1(boolean z) {
        int i;
        Object obj;
        int t1 = t1();
        if (t1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + t1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < t1 : i3 > t1)) {
                i2 = i3;
            }
            seb sebVar = this.D2;
            if (sebVar != null && i2 >= 0 && i2 < sebVar.e()) {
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

    public final void u2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        Context context = getContext();
        new o88(this.a, gl3.n(y1.owner_id), new u8b(this, (byte) 4), this.K0, context, y1).show();
    }

    public final TL_stars.TL_starGiftUnique v1(boolean z) {
        int i;
        Object obj;
        int t1 = t1();
        if (t1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + t1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < t1 : i3 > t1)) {
                i2 = i3;
            }
            seb sebVar = this.D2;
            if (sebVar != null && i2 >= 0 && i2 < sebVar.e()) {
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

    public final void v2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout k = le9.k(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cm.M(64.0f);
        int i4 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i4, this.K0));
        i7c M2 = m7c.M(i4);
        f6c f6cVar = this.K0;
        frameLayout.setBackground(H);
        m7c.j(frameLayout, H, M2, null, f6cVar);
        k.addView(frameLayout, zdf.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624303, 42, 42, null);
        frameLayout.addView((View) imageView, zdf.r(64, 64, 17));
        imageView.d();
        TextView b = ymf.b(context, 20.0f, j6c.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749918;
        } else {
            i2 = 2131749824;
        }
        b.setText(on6.M0(i2, null));
        k.addView(b, zdf.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = ymf.b(context, 14.0f, j6c.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749919;
        } else {
            i3 = 2131749825;
        }
        b2.setText(on6.a0(null, null, i3, on6.c0(Math.max(10, i))));
        k.addView(b2, zdf.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        alertDialog$Builder.o();
    }

    public final boolean w2() {
        if (!j88.p(y1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = on6.M0(2131749831, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131749419, null);
        if (d1()) {
            alertDialog$Builder.j(on6.M0(2131750359, null), new l9b(this, (byte) 2));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final long x1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return ztc.h(this.a).e();
    }

    public final boolean x2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (wz8.B(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !j88.p(tL_starGiftUnique)) {
            c D = c.D(this.a);
            if (c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final TL_stars.TL_starGiftUnique y1() {
        TL_stars.StarGift o1 = o1();
        if (o1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) o1;
        }
        return null;
    }

    public final void y2(boolean z, ee eeVar, k21 k21Var, Runnable runnable) {
        k21Var.d();
        ztc h = ztc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            X1(z, k21Var, runnable);
        } else {
            A1(tmppassword2.tmp_password, null, z, new of5(this, z, k21Var, runnable, eeVar));
        }
    }

    @Override
    public final boolean z() {
        if (this.a3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final boolean z1(boolean z) {
        if (u1(z) == null && v1(z) == null) {
            return false;
        }
        return true;
    }

    public final void z2(int r13, boolean r14, defpackage.lb8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcb.z2(int, boolean, lb8):void");
    }
}
