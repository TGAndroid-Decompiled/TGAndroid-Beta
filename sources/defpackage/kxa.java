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
public class kxa extends oy0 implements ap7 {
    public TL_stars.SavedStarGift A2;
    public oza B2;
    public y57 C2;
    public String D2;
    public TL_stars.TL_starGiftUnique E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public wwa K2;
    public boolean L2;
    public wva M2;
    public final int[] N2;
    public ox0 O2;
    public int P2;
    public String Q2;
    public vf9 R2;
    public final long S1;
    public fn2 S2;
    public final xva T1;
    public boolean T2;
    public final tva U1;
    public nva U2;
    public final pk4 V1;
    public Float V2;
    public final View W1;
    public mwa W2;
    public jy4 X1;
    public ValueAnimator X2;
    public jy4 Y1;
    public fn2 Y2;
    public final vva Z1;
    public boolean Z2;
    public final gxa a2;
    public TL_wallet.nftItem a3;
    public final uva b2;
    public xsc b3;
    public final s76 c2;
    public ysc c3;
    public final xlb d2;
    public TL_wallet.walletTransaction d3;
    public final s76 e2;
    public final LinearLayout e3;
    public final d51 f2;
    public final TextView f3;
    public final FrameLayout g2;
    public final TextView g3;
    public final s76 h2;
    public View h3;
    public final FrameLayout i2;
    public wv8 i3;
    public final View j2;
    public boolean j3;
    public final FrameLayout k2;
    public Boolean k3;
    public ixa l2;
    public boolean l3;
    public boolean m2;
    public ArrayList m3;
    public final uva n2;
    public ArrayList n3;
    public final ac[] o2;
    public ArrayList o3;
    public final View p2;
    public boolean p3;
    public final LinearLayout q2;
    public TLRPC.PaymentForm q3;
    public final xg2 r2;
    public final fn2[] r3;
    public final TextView s2;
    public final vta s3;
    public final LinearLayout t2;
    public int t3;
    public final xg2 u2;
    public Boolean u3;
    public boolean v2;
    public boolean v3;
    public final uva w2;
    public jh5 w3;
    public final TextView x2;
    public View x3;
    public final uva y2;
    public boolean z2;

    public kxa(Context context, int i, long j, kqb kqbVar, View view) {
        super(context, null, false, false, kqbVar);
        this.m2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new mwa(0, 0);
        this.Z2 = true;
        this.r3 = new fn2[1];
        this.s3 = new vta(this, (byte) 15);
        this.v3 = true;
        this.a = i;
        this.S1 = j;
        this.u1 = Math.max(0.05f, gl.M(82.0f) / (gl.q.y + gl.m));
        this.x = true;
        this.b = new f36((byte) 26, context, this);
        xva xvaVar = new xva(this, context);
        this.T1 = xvaVar;
        tva tvaVar = new tva(this, context);
        this.U1 = tvaVar;
        tvaVar.setAdapter(new bn0((byte) 7, context, this));
        D2();
        View view2 = new View(context);
        this.W1 = view2;
        int i2 = pqb.h5;
        nrb.h(i2, kqbVar, view2);
        FrameLayout.LayoutParams e = que.e(-1, 50, 80);
        int i3 = this.u0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(tvaVar, que.e(-1, -1, 119));
        L(i2);
        gl.C2(this.n1);
        xvaVar.addView(this.n1, que.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.n1.setDefaultFocusHighlightEnabled(false);
        }
        uva uvaVar = new uva(this, context, (byte) 0);
        this.b2 = uvaVar;
        uvaVar.setOrientation(1);
        uvaVar.setPadding(gl.M(14.0f) + this.u0, gl.M(16.0f), gl.M(14.0f) + this.u0, gl.M(68.0f));
        xvaVar.addView(uvaVar, que.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ks2.t(textView, 1, 40.0f);
        int i4 = pqb.Fi;
        nrb.X(textView, i4, kqbVar);
        linearLayout.addView(textView, que.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.z6, kqbVar);
        linearLayout.addView(textView2, que.t(-1, 20, 1, 0, 3, 0, 0));
        uvaVar.addView(linearLayout, que.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        s76 s76Var = new s76(context, kqbVar);
        this.c2 = s76Var;
        int i5 = pqb.q5;
        nrb.X(s76Var, i5, kqbVar);
        s76Var.setTextSize(1, 12.0f);
        s76Var.setGravity(17);
        s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setDisablePaddingsOffsetY(true);
        uvaVar.addView(s76Var, que.t(-2, -2, 1, 4, -2, 4, 16));
        s76Var.setVisibility(8);
        xlb xlbVar = new xlb(context, kqbVar);
        this.d2 = xlbVar;
        uvaVar.addView(xlbVar, que.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        s76 s76Var2 = new s76(context, kqbVar);
        this.e2 = s76Var2;
        nrb.X(s76Var2, i5, kqbVar);
        s76Var2.setTextSize(1, 12.0f);
        s76Var2.setGravity(17);
        s76Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        nrb.G(s76Var2, i4, kqbVar);
        s76Var2.setDisablePaddingsOffsetY(true);
        s76Var2.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        uvaVar.addView(s76Var2, que.t(-2, -2, 1, 4, 2, 4, 8));
        s76Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.t2 = linearLayout2;
        linearLayout2.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = pqb.i6;
        hf0 Y = pqb.Y(pqb.v0(i6, kqbVar), 21, 21);
        jrb M = nrb.M(i6);
        linearLayout2.setBackground(Y);
        nrb.j(linearLayout2, Y, null, M, kqbVar);
        xg2 xg2Var = new xg2(24, kqbVar, context);
        this.u2 = xg2Var;
        int i7 = pqb.h7;
        int i8 = pqb.j7;
        int i9 = pqb.k7;
        xg2Var.b(i7, i8, i9);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = pqb.j5;
        nrb.X(textView3, i10, kqbVar);
        ks2.r(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, que.t(-2, -2, 16, 9, 0, 0, 0));
        uvaVar.addView(linearLayout2, que.t(-2, -2, 1, 0, -4, 0, 4));
        g1f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new tta(this, (byte) 21));
        linearLayout2.setVisibility(8);
        uva uvaVar2 = new uva(this, context, (byte) 1);
        this.n2 = uvaVar2;
        uvaVar2.setOrientation(1);
        uvaVar2.setPadding(gl.M(4.0f) + this.u0, gl.M(24.0f), gl.M(4.0f) + this.u0, gl.M(66.0f));
        xvaVar.addView(uvaVar2, que.e(-1, -1, 55));
        this.o2 = r6;
        ac acVar = new ac(kqbVar, context, false);
        acVar.a(2131231828, sc6.M0(2131749803, null), sc6.M0(2131749338, null));
        uvaVar2.addView(r6[0], que.o(-1, -2));
        ac acVar2 = new ac(kqbVar, context, false);
        acVar2.a(2131231824, sc6.M0(2131749797, null), sc6.M0(2131749336, null));
        uvaVar2.addView(r6[1], que.o(-1, -2));
        ac acVar3 = new ac(kqbVar, context, false);
        ac[] acVarArr = {acVar, acVar2, acVar3};
        acVar3.a(2131231931, sc6.M0(2131749333, null), sc6.M0(2131749334, null));
        uvaVar2.addView(acVarArr[2], que.o(-1, -2));
        View view3 = new View(context);
        this.p2 = view3;
        int i11 = pqb.d7;
        nrb.h(i11, kqbVar, view3);
        uvaVar2.addView(view3, que.n(1.0f / gl.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.q2 = linearLayout3;
        linearLayout3.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout3.setOrientation(0);
        hf0 Y2 = pqb.Y(pqb.v0(i6, kqbVar), 6, 6);
        jrb M2 = nrb.M(i6);
        linearLayout3.setBackground(Y2);
        nrb.j(linearLayout3, Y2, null, M2, kqbVar);
        xg2 xg2Var2 = new xg2(24, kqbVar, context);
        this.r2 = xg2Var2;
        xg2Var2.b(i7, i8, i9);
        xg2Var2.setDrawUnchecked(true);
        xg2Var2.a(false, false);
        xg2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(xg2Var2, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.s2 = textView4;
        nrb.X(textView4, i10, kqbVar);
        ks2.r(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, que.t(-2, -2, 16, 9, 0, 0, 0));
        uvaVar2.addView(linearLayout3, que.t(-2, -2, 1, 0, 0, 0, 4));
        g1f.b(linearLayout3, 0.025f, 1.5f);
        uva uvaVar3 = new uva(this, context, (byte) 2);
        this.w2 = uvaVar3;
        uvaVar3.setOrientation(1);
        uvaVar3.setPadding(gl.M(4.0f) + this.u0, gl.M(20.0f), gl.M(4.0f) + this.u0, gl.M(66.0f));
        xvaVar.addView(uvaVar3, que.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.x2 = textView5;
        nrb.X(textView5, i10, kqbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(gl.o());
        uvaVar3.addView(textView5, que.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        nrb.X(textView6, i10, kqbVar);
        textView6.setTextSize(1, 14.0f);
        ck9.q(textView6, 17, null, 2131749772);
        uvaVar3.addView(textView6, que.t(-1, -2, 7, 20, 6, 20, 24));
        ac acVar4 = new ac(kqbVar, context, false);
        acVar4.a(2131231828, sc6.M0(2131749778, null), sc6.M0(2131749779, null));
        uvaVar3.addView(r6[0], que.o(-1, -2));
        ac acVar5 = new ac(kqbVar, context, false);
        acVar5.a(2131231806, sc6.M0(2131749776, null), sc6.M0(2131749777, null));
        uvaVar3.addView(r6[1], que.o(-1, -2));
        ac acVar6 = new ac(kqbVar, context, false);
        ac[] acVarArr2 = {acVar4, acVar5, acVar6};
        acVar6.a(2131231918, sc6.M0(2131749774, null), sc6.M0(2131749775, null));
        uvaVar3.addView(acVarArr2[2], que.o(-1, -2));
        uva uvaVar4 = new uva(this, context, (byte) 3);
        this.y2 = uvaVar4;
        uvaVar4.setOrientation(1);
        uvaVar4.setPadding(gl.M(4.0f) + this.u0, gl.M(10.0f), gl.M(4.0f) + this.u0, gl.M(92.0f));
        xvaVar.addView(uvaVar4, que.e(-1, -1, 55));
        ac acVar7 = new ac(kqbVar, context, false);
        acVar7.a(2131231828, sc6.M0(2131749723, null), sc6.M0(2131749724, null));
        uvaVar4.addView(r7[0], que.o(-1, -2));
        ac acVar8 = new ac(kqbVar, context, false);
        acVar8.a(2131231880, sc6.M0(2131749721, null), sc6.M0(2131749722, null));
        uvaVar4.addView(r7[1], que.o(-1, -2));
        ac acVar9 = new ac(kqbVar, context, false);
        ac[] acVarArr3 = {acVar7, acVar8, acVar9};
        acVar9.a(2131231802, sc6.M0(2131749719, null), sc6.M0(2131749720, null));
        uvaVar4.addView(acVarArr3[2], que.o(-1, -2));
        uvaVar.setAlpha(1.0f);
        uvaVar2.setAlpha(0.0f);
        uvaVar3.setAlpha(0.0f);
        uvaVar4.setAlpha(0.0f);
        gxa gxaVar = new gxa(context, kqbVar, new vta(this, (byte) 16), new tta(this, (byte) 22), new tta(this, (byte) 23), new tta(this, (byte) 24), new tta(this, (byte) 25), new tta(this, (byte) 26), new tta(this, (byte) 27), new tta(this, (byte) 28));
        this.a2 = gxaVar;
        gxaVar.N.c.setOnClickListener(new tta(this, (byte) 19));
        int i12 = this.u0;
        gxaVar.setPadding(i12, 0, i12, 0);
        xvaVar.addView(gxaVar, que.e(-1, -2, 55));
        zr zrVar = this.m1;
        this.J1 = true;
        zrVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        nrb.h(i2, kqbVar, frameLayout);
        View view4 = new View(context);
        this.j2 = view4;
        nrb.h(i11, kqbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, que.a(-1.0f, 1.0f / gl.p, 55));
        d51 i13 = mqb.i(24, kqbVar, context, true);
        this.f2 = i13;
        i13.i(sc6.M0(2131747550, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = gl.M(14.0f) + this.u0;
        d.rightMargin = gl.M(14.0f) + this.u0;
        frameLayout.addView(i13, d);
        xvaVar.addView(frameLayout, que.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        nrb.h(i2, kqbVar, frameLayout2);
        s76 s76Var3 = new s76(context, null);
        this.h2 = s76Var3;
        s76Var3.setTextSize(1, 12.0f);
        nrb.X(s76Var3, i4, kqbVar);
        nrb.G(s76Var3, i4, kqbVar);
        s76Var3.setGravity(17);
        frameLayout2.addView(s76Var3, que.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        xvaVar.addView(frameLayout2, que.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.n1.setOnScrollListener(new cb8(this, (byte) 26));
        linearLayout3.setOnClickListener(new tta(this, (byte) 20));
        pk4 pk4Var = new pk4(context);
        this.V1 = pk4Var;
        xvaVar.addView(pk4Var, que.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.k2 = frameLayout3;
        frameLayout3.setPadding(gl.M(6.0f) + this.u0, 0, gl.M(6.0f) + this.u0, 0);
        xvaVar.addView(frameLayout3, que.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        gl.C2(this.o1);
        xvaVar.addView(this.o1, que.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.Z1 = vvaVar;
        xvaVar.addView(vvaVar, que.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        gl.l2(new ak9(vvaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static String A1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return sc6.M0(2131749400, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return sc6.M0(2131749401, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return sc6.M0(2131749403, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return sc6.M0(2131749402, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return bc.I0(i);
        } else {
            return "";
        }
    }

    public static boolean E1(int i, TL_stars.StarGift starGift) {
        if (ev7.n(starGift)) {
            gr grVar = ce7.s1(i).l4;
            if (!grVar.v0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !grVar.s.f;
        }
        return false;
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (pdc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return fd2.w(5, ce7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            if (pdc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || !M0.creator) {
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
        long n = fg3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow Z0(xlb xlbVar, String str, String str2, kqb kqbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return xlbVar.g(str, str2, null, null);
        }
        float M = gl.M(14.0f);
        TextView qvaVar = new qva(xlbVar.getContext(), M);
        qvaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        int i = 0;
        qvaVar.setTextSize(0, M);
        qvaVar.setLineSpacing(gl.M(2.0f), 1.0f);
        nrb.X(qvaVar, pqb.G6, kqbVar);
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
                spannableStringBuilder.setSpan(new fp4(pqb.y6, kqbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        qvaVar.setText(spannableStringBuilder);
        return xlbVar.d(qvaVar, str);
    }

    public static void a1(xlb xlbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = sc6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = sc6.M0(2131750333, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = sc6.M0(2131750341, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        xlbVar.f(str, starGiftAttribute.name, A1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
            spannableStringBuilder.setSpan(new l92((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new fn2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new fn2(2131231169, 0), 0, spannableString2.length(), 33);
        gl.J2(spannableStringBuilder, spannableString, "👌");
        gl.J2(spannableStringBuilder, spannableString2, "👍");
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
        sc6 D0 = sc6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return sc6.a0(null, null, 2131742406, r0.format(date), D0.o0().format(date));
    }

    public static String u1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return uv6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return sc6.M0(2131750143, null);
        }
    }

    public final void A2(int r13, boolean r14, defpackage.q58 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.A2(int, boolean, q58):void");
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
        ce7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z3 = !J1;
        boolean J12 = J1(this.a, B1());
        d51 d51Var = this.f2;
        if (J12) {
            ce7.s1(this.a).u5(r1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long r1 = r1();
            if (r1 >= 0) {
                if (!pdc.h(this.a).p()) {
                    w21 P = j().P(2131624213, gl.O2(sc6.M0(2131750376, null), -1, 2, new vta(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ce7 s1 = ce7.s1(this.a);
                d51Var.setLoading(true);
                ce7.s1(this.a).G0().a(r1, new g7c(this, s1, r1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = B1.id;
            ce7.s1(this.a).u5(r1(), tL_inputEmojiStatusCollectible, B1);
        }
        st stVar = this.a2.J[1];
        if (!J1) {
            i = 2131231107;
            i2 = 2131750375;
        } else {
            i = 2131231108;
            i2 = 2131750378;
        }
        stVar.e(i, sc6.M0(i2, null), true);
        if (this.v2) {
            dismiss();
            return;
        }
        q58 q58Var = new q58((byte) 18, this, z2);
        if (this.W2.c(0)) {
            q58Var.run();
        } else {
            A2(0, true, q58Var);
        }
        d51Var.i(sc6.M0(2131747550, null), !this.Z2, true);
        d51Var.g(null, !this.Z2);
        d51Var.setOnClickListener(new tta(this, (byte) 13));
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

    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, p55 p55Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 == null) {
            if (p55Var != null) {
                p55Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ui1(this, p55Var, twoStepVerificationActivity, z));
    }

    public final void D2() {
        boolean C1 = C1(false);
        tva tvaVar = this.U1;
        tvaVar.setPosition(C1 ? 1 : 0);
        tvaVar.E(false);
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
                if (peer == null || fg3.n(peer) != pdc.h(this.a).e()) {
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
    public final k99 H0(l99 l99Var) {
        ox0 ox0Var = new ox0(this, (byte) 10);
        this.O2 = ox0Var;
        return ox0Var;
    }

    public final boolean I1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (km8.A(tL_starGiftUnique) && ev7.n(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.a3 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || fg3.n(peer) != pdc.h(this.a).e()) {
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
        return gl.M(12.0f);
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

    public final void L1(hd hdVar, y57 y57Var) {
        hdVar.dismiss();
        this.H2 = true;
        m2(y57Var, null);
        super.show();
    }

    public final void M1(hd hdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            hdVar.dismiss();
            this.J2 = true;
            o2(savedStarGift, null);
            super.show();
            return;
        }
        hdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            w21 Q = e31.b0(S).Q(2131624012, 36, sc6.M0(2131748298, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1() {
        oj ojVar;
        TL_stars.TL_starGiftUnique B1 = B1();
        d51 d51Var = this.f2;
        if (!d51Var.R && B1 != null && !E1(this.a, B1) && !I1(B1)) {
            boolean n = ev7.n(B1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            long j = this.S1;
            if (n) {
                if (tL_starGiftUnique == null || !this.F2 || j == 0) {
                    j = pdc.h(this.a).e();
                }
                long j2 = j;
                if (this.E2 != null && this.F2 && j2 != pdc.h(this.a).e()) {
                    ex4 ex4Var = new ex4(getContext(), this.J0, B1, j2);
                    ex4Var.E1 = new ln1(this, ex4Var, B1, j2, (byte) 9);
                    ex4Var.show();
                    return;
                }
                e1(B1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.F2 || j == 0) {
                j = pdc.h(this.a).e();
            }
            long j3 = j;
            if (B1.resale_ton_only) {
                ojVar = oj.b;
            } else {
                ojVar = oj.a;
            }
            oj ojVar2 = ojVar;
            if (this.E2 != null && this.F2 && j3 != pdc.h(this.a).e()) {
                ex4 ex4Var2 = new ex4(getContext(), this.J0, B1, j3);
                ex4Var2.E1 = new qo1(this, ex4Var2, B1, j3, ojVar2, (byte) 3);
                ex4Var2.show();
                return;
            }
            d51Var.setLoading(true);
            wza.u(this.a, ojVar2).E(B1, j3, null, true, new bua(this, null, ojVar2, B1, j3, null, true));
        }
    }

    public final void O1() {
        nva nvaVar = this.U2;
        if (nvaVar != null && !nvaVar.J) {
            nvaVar.dismiss();
        }
        String w1 = w1();
        nva nvaVar2 = new nva(this, getContext(), w1, w1, this.J0);
        this.U2 = nvaVar2;
        nvaVar2.n2 = new us8(this, (byte) 17);
        nvaVar2.show();
    }

    public final void P1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.P1():void");
    }

    public final void Q1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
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
                twoStepVerificationActivity.r0();
            }
            e31.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new eva(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.r0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                ev7.t(getContext(), this.a, this.J0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                mqb.x(null, 2131750639, e31.Y(), null);
            } else {
                e31.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.r0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = sc6.M0(2131749838, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = pqb.j5;
            nrb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (sc6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(gl.T2(sc6.M0(2131749842, null)));
            linearLayout.addView(textView, que.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (sc6.a0) {
                i2 = gl.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = gl.M(9.0f);
            if (sc6.a0) {
                M = 0;
            } else {
                M = gl.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            nrb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (sc6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(gl.T2(sc6.M0(2131749841, null)));
            if (sc6.a0) {
                linearLayout2.addView(textView2, que.o(-1, -2));
                linearLayout2.addView(imageView, que.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, que.o(-2, -2));
                linearLayout2.addView(textView2, que.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (sc6.a0) {
                i4 = gl.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = gl.M(9.0f);
            if (sc6.a0) {
                M2 = 0;
            } else {
                M2 = gl.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            nrb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            nrb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (sc6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(gl.T2(sc6.M0(2131749840, null)));
            if (sc6.a0) {
                linearLayout3.addView(textView3, que.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, que.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, que.o(-2, -2));
                linearLayout3.addView(textView3, que.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(sc6.M0(2131749837, null), new eu9(this, (byte) 26));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                nrb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (sc6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                ck9.q(textView4, i7 | 48, null, 2131749839);
                linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(sc6.M0(2131747550, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(hdVar);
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
        if (ev7.y(B1)) {
            if (i1()) {
                W1();
                return;
            } else {
                ev7.t(getContext(), this.a, this.J0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
                return;
            }
        }
        b2b.i1(getContext(), this.a, B1, new iva(this, B1, (byte) 2), this.J0);
    }

    public final void S1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.S1():void");
    }

    public final void T1() {
        if (pdc.h(this.a).p() && (J1(this.a, B1()) || this.T2)) {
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
        long n = fg3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(sc6.a0(null, null, 2131749771, uv6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131749773, null));
        if (!pdc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.S2;
            if (fn2Var == null) {
                fn2Var = new fn2(2131232251, 0);
                this.S2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d51 d51Var = this.f2;
        d51Var.i(spannableStringBuilder, true, true);
        d51Var.g(null, true);
        d51Var.setOnClickListener(new tta(this, (byte) 8));
        this.a2.setWearPreview(ce7.s1(this.a).b2(n));
        A2(2, true, null);
    }

    public final void U1(boolean z) {
        int i;
        y57 y57Var = this.C2;
        int i2 = 0;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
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
            alertDialog$Builder.a.S = sc6.M0(2131749715, null);
            alertDialog$Builder.a.U = sc6.a0(null, null, 2131749716, sc6.x(i, true));
            b00.u(null, 2131747550, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !ce7.s1(this.a).l4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.J0, getContext());
            alertDialog$Builder2.a.S = sc6.M0(2131749730, null);
            alertDialog$Builder2.a.U = sc6.M0(2131749731, null);
            b00.u(null, 2131747550, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.a2.N.a(this.a, B1.gift_id, B1.getDocument(), B1.title);
            if (g1()) {
                jwa jwaVar = this.a2.N;
                TL_stars.TL_starGiftUnique B12 = B1();
                if (B12 == null) {
                    jwaVar.getClass();
                } else {
                    while (true) {
                        hwa[] hwaVarArr = jwaVar.n;
                        if (i2 >= hwaVarArr.length) {
                            break;
                        }
                        hwa hwaVar = hwaVarArr[i2];
                        TL_stars.StarGift starGift = hwaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            hwaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    jwaVar.d(true);
                }
            }
        }
        this.a2.N.setOnCraft(new aua(this, (byte) 1));
        if (this.R2 == null) {
            vf9 vf9Var = new vf9(this.a, B1.gift_id);
            this.R2 = vf9Var;
            vf9Var.a();
        }
        this.a2.N.setOnAddGift(new iva(this, B1, (byte) 1));
        this.a2.N.setOnClose(new gva(this, (byte) 1));
        A2(4, true, null);
    }

    @Override
    public final boolean V0() {
        return false;
    }

    public final void V1(long j) {
        if (j > 0 && cec.c(ce7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, gl.T2(sc6.a0(null, null, 2131743389, fg3.s(j)))).k(false);
        } else {
            new vy4(getContext(), this.a, j, null, new yta(this, (byte) 0)).show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && B1.fixed_sale) {
            if (!i1()) {
                return;
            }
            lv7 lv7Var = new lv7(this.a, this.J0, new eua(this, r5, B1, (byte) 1), getContext());
            lv7[] lv7VarArr = {lv7Var};
            oj ojVar = oj.b;
            long j = B1.getResellAmount(ojVar).b;
            lv7Var.u1 = true;
            lv7Var.v1 = j;
            lv7Var.r1.setText(sc6.M0(2131750215, null));
            if (j > 0) {
                String b = nj.j(j, ojVar).b();
                EditTextBoldCursor editTextBoldCursor = lv7Var.n1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                lv7Var.w1 = true;
                editTextBoldCursor.setText(b);
                lv7Var.w1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            lv7Var.E0(lv7Var.s1);
            lv7VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = sc6.M0(2131750215, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131749604, null);
        alertDialog$Builder.j(sc6.M0(2131750385, null), new kua(this, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void X1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (!i1()) {
            return;
        }
        lv7[] lv7VarArr = {new lv7(this.a, this.J0, new eua(this, lv7VarArr, B1, (byte) 0), getContext())};
        gr grVar = ce7.s1(this.a).l4;
        lv7 lv7Var = lv7VarArr[0];
        if (B1 != null && B1.onchain_sale) {
            z = B1.fixed_sale;
        } else {
            z = grVar.t.f;
        }
        lv7Var.x1 = z;
        if (!lv7Var.u1) {
            TextView textView = lv7Var.r1;
            if (z) {
                i = 2131749482;
            } else {
                i = 2131749469;
            }
            textView.setText(sc6.M0(i, null));
        }
        lv7Var.E0(lv7Var.s1);
        lv7VarArr[0].show();
    }

    public final void Y1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (i1()) {
            Context context = getContext();
            int i = this.a;
            kqb kqbVar = this.J0;
            d51 d51Var = this.f2;
            Objects.requireNonNull(d51Var);
            sj7 sj7Var = new sj7(d51Var, (byte) 7);
            e31 j = j();
            vta vtaVar = new vta(this, (byte) 7);
            HashMap hashMap = ev7.a;
            if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = B1.slug;
                ev7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(B1.fixed_sale), kqbVar, sj7Var, j, new y55(B1, context, i, kqbVar, ev7.i(B1), vtaVar));
            }
        }
    }

    public final void Z1(long j) {
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !cec.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == pdc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void a2(boolean z, m01 m01Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        ah ahVar = new ah(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = ahVar;
        twoStepVerificationActivity.b0 = t1();
        twoStepVerificationActivity.w0(new dva(this, runnable, m01Var, twoStepVerificationActivity));
    }

    public final void b1(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        wwa wwaVar;
        kxa kxaVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        rr8 rr8Var;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = sc6.M0(2131750340, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = sc6.M0(2131750333, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = sc6.M0(2131750341, null);
            z = false;
        } else {
            return;
        }
        if (!this.L2 && ((wwaVar = this.K2) == null || !wwaVar.o)) {
            boolean[] zArr = new boolean[1];
            z41[] z41VarArr = new z41[1];
            Integer[] numArr = new Integer[1];
            String A1 = A1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                kxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                rr8Var = new rr8(kxaVar, zArr, starGiftAttribute2, z41VarArr, (byte) 26);
            } else {
                kxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                rr8Var = null;
            }
            z41VarArr[0] = (z41) ((ulb) kxaVar.d2.f(M0, starGiftAttribute2.name, A1, rr8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        bxa bxaVar = new bxa(getContext(), this.J0, new aua(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        xlb xlbVar = this.d2;
        tableRow.addView(new wlb(xlbVar, M0), layoutParams);
        tableRow.addView(new ulb(xlbVar, bxaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        xlbVar.addView(tableRow);
        wwa wwaVar2 = this.K2;
        if (wwaVar2 != null) {
            if (!z) {
                wwaVar2.d = bxaVar;
            }
            if (z) {
                wwaVar2.c = bxaVar;
            }
            if (z) {
                wwaVar2.b = bxaVar;
            }
        }
    }

    public final void b2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.b2():void");
    }

    public final void c1(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        kqb kqbVar = this.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView, i3, kqbVar, mode);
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
        linearLayout.addView(imageView, que.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = pqb.r5;
        nrb.X(textView, i6, this.J0);
        textView.setText(str);
        linearLayout.addView(textView, que.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232258);
            nrb.s(imageView2, i6, this.J0, mode);
            linearLayout.addView(imageView2, que.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, gfc gfcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder T2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
            str = cec.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = ce7.s1(i2).M0(Long.valueOf(-j));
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
        linearLayout.addView(new lwa(getContext(), B1, user), que.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        nrb.X(textView, pqb.j5, this.J0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            T2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = sc6.K("Gift2TransferPriceText", (int) j2, ',', t1(), fg3.s(j));
            } else {
                a0 = sc6.a0(null, null, 2131749851, t1(), str);
            }
            T2 = gl.T2(a0);
        }
        textView.setText(T2);
        linearLayout.addView(textView, que.t(-1, -2, 48, 24, 4, 24, 4));
        xlb xlbVar = new xlb(getContext(), this.J0);
        a1(xlbVar, wza.i(B1.attributes, TL_stars.starGiftAttributeModel.class));
        a1(xlbVar, wza.i(B1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        a1(xlbVar, wza.i(B1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            di0.h();
            xlbVar.g(sc6.M0(2131749354, null), b00.i("~", di0.f(B1.value_currency, di0.h().g(B1.value_currency), B1.value_amount, true)), null, null);
        }
        linearLayout.addView(xlbVar, que.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = b2b.S0(sc6.a0(null, null, 2131749858, Integer.valueOf((int) j2)));
        } else {
            M0 = sc6.M0(2131749859, null);
        }
        alertDialog$Builder.j(M0, new l62(gfcVar, (byte) 2));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.Y0 = z;
        hdVar.show();
    }

    public final void d1(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            wza.v(this.a, false).M(r1());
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
                    oza ozaVar = this.B2;
                    if (ozaVar != null) {
                        ozaVar.d();
                    } else {
                        wza.v(this.a, false).M(this.S1);
                    }
                    gl.d3(runnable);
                    return;
                }
            }
            if (this.B2 == null) {
                wza.v(this.a, false).M(r1());
            }
            this.L2 = true;
            this.A2 = null;
            this.z2 = false;
            y57 y57Var = new y57(this.a, message, false, false);
            y57Var.K5();
            m2(y57Var, this.B2);
            this.m3 = null;
            this.L2 = false;
            gl.d3(runnable);
            return;
        }
        wza.v(this.a, false).M(r1());
        dismiss();
    }

    public final void d2(long j, gfc gfcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            y57 y57Var = this.C2;
            if (y57Var != null && (message = y57Var.k) != null) {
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
        c2(j, j2, null, true, gfcVar);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.I3;
        gxa gxaVar = this.a2;
        boolean z = true;
        if (i == i3) {
            if (this.B2 == ((nza) objArr[1])) {
                jwa jwaVar = gxaVar.N;
                if (jwaVar == null || !jwaVar.i0) {
                    D2();
                }
            }
        } else if (i == ep7.d4) {
            gxaVar.setInWallet((this.d3 == null && this.a3 == null && y2(B1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.W2.c(4) && this.a2.N.i0) {
            return;
        }
        vf9 vf9Var = this.R2;
        if (vf9Var != null) {
            vf9Var.b();
            this.R2 = null;
        }
        wwa wwaVar = this.K2;
        if (wwaVar != null) {
            wwaVar.a();
        }
        super.dismiss();
    }

    public final void e1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ex4 ex4Var) {
        e31 j2;
        oza ozaVar = this.B2;
        if (ex4Var != null) {
            ex0 ex0Var = ex4Var.c;
            gl.u1(ex0Var.findFocus());
            j2 = new e31(ex0Var, this.J0);
        } else {
            j2 = j();
        }
        ev7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.J0, new hua(this, ex4Var, (byte) 0), j2, new iua(this, ex4Var, (byte) 0), new jua(ozaVar, tL_starGiftUnique, (byte) 0));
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
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 == null && (v1 = v1()) != null) {
            y57 y57Var = this.C2;
            long j4 = this.S1;
            if (y57Var != null) {
                TLRPC.MessageAction messageAction = y57Var.k.action;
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
                        if (fg3.n(tL_messageActionStarGift.from_id) != this.C2.Z0()) {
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
                    i = 2131750351;
                } else {
                    i = 2131750352;
                }
                textView.setText(sc6.M0(i, null));
            } else if (z2) {
                textView.setText(sc6.M0(2131750349, null));
            } else {
                textView.setText(sc6.M0(2131750350, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            xg2 xg2Var = this.r2;
            xg2Var.a(z5, false);
            if (this.m3 != null) {
                if (j3 > j || this.q3 != null) {
                    f2();
                    return;
                }
            } else {
                wza.v(this.a, false).H(j2, new yta(this, (byte) 2));
            }
            if (j3 <= j && this.q3 == null) {
                this.p3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ce7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = xg2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = v1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = xw0.u(this.J0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new lva(this, (byte) 0));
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
        y57 y57Var = this.C2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (y57Var != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean O3 = y57Var.O3();
                if (y57.B0(this.C2.k) == pdc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) ce7.s1(this.a).l4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.C2.k.date);
                if (((z || (O3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !H1(this.a, fg3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                int g2 = ((int) ce7.s1(this.a).l4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.f2():void");
    }

    public final boolean g1() {
        int i;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null || B1.crafted || ev7.n(B1) || !H1(this.a, fg3.n(B1.owner_id))) {
            return false;
        }
        y57 y57Var = this.C2;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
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
            obj.a = sc6.M0(2131749852, null);
            obj.b = true;
            obj.e = new tw9(this, r1, (byte) 9);
            Context context = getContext();
            int i = this.a;
            yx4 yx4Var = new yx4(context, i, false, pj0.a(i).b(), null, obj, this.J0);
            yx4[] yx4VarArr = {yx4Var};
            yx4Var.show();
        }
    }

    public final boolean h1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.h1():boolean");
    }

    public final boolean i1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            if (this.a3 != null || I1(B1) || F1(B1) || (ev7.y(B1) && G1(this.a, fg3.n(B1.owner_id)))) {
                gr grVar = ce7.s1(this.a).l4;
                if (grVar.v0.f) {
                    if (grVar.s.f || grVar.t.f || I1(B1)) {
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
            String q = fg3.q(ce7.s1(this.a).b2(fg3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return gl.O2(sc6.a0(null, null, 2131749993, b00.i("@", q)), -1, 0, new fua(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override
    public e31 j() {
        return new e31(this.k2, this.J0);
    }

    public final void j1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = sc6.M0(2131750217, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(sc6.M0(2131747524, null), new hva(this, B1, (byte) 1));
        }
        km8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return i2(starGift.released_by);
        }
        return null;
    }

    public final void k1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, m01 m01Var, yx4 yx4Var) {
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
            m01Var.d();
            sua suaVar = new sua(this, j2, m01Var, j, B1, F2, yx4Var, z, t1);
            if (stargiftdepositpayload != null) {
                suaVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = ce7.s1(this.a).j1(j);
            depositstargift.slug = B1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new hc((byte) 0), new nu0(this, m01Var, yx4Var, suaVar, (byte) 16));
        }
    }

    public final void l1(long j, gfc gfcVar) {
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
                y57 y57Var = this.C2;
                if (y57Var != null && (message = y57Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = fg3.n(tL_messageActionStarGiftUnique.gift.owner_id);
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
                transferstargift.to_id = ce7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new sq6(this, gfcVar, j, j3, (byte) 2));
                return;
            }
            wza v = wza.v(this.a, false);
            if (!v.e) {
                v.o(new h39(this, v, j, gfcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = v1;
            tL_inputInvoiceStarGiftTransfer.to_id = ce7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = xw0.u(this.J0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new xa5(this, tL_inputInvoiceStarGiftTransfer, j, j3, gfcVar));
        }
    }

    public final void m1() {
        TL_stars.InputSavedStarGift v1;
        long j;
        d51 d51Var = this.f2;
        if (!d51Var.R && (v1 = v1()) != null) {
            y57 y57Var = this.C2;
            String str = null;
            long j2 = 0;
            if (y57Var != null) {
                TLRPC.MessageAction messageAction = y57Var.k.action;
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
                d51Var.setLoading(true);
                int i2 = 0;
                xg2 xg2Var = this.r2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = xg2Var.a.q;
                    upgradestargift.stargift = v1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new tua(this, v1, (byte) 0));
                    return;
                }
                wza v = wza.v(this.a, false);
                if (!v.e) {
                    v.o(new x9a(this, v, (byte) 17));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.q3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ce7.s1(this.a).j1(this.S1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = xg2Var.a.q;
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
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ft0(this, str, v1, j2, (byte) 5));
            }
        }
    }

    public final void m2(defpackage.y57 r58, defpackage.oza r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.m2(y57, oza):void");
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, oza ozaVar) {
        boolean z;
        boolean z2;
        float f;
        wwa wwaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.D2 = str;
        this.E2 = tL_starGiftUnique;
        this.B2 = ozaVar;
        if (this.d3 == null && tL_starGiftUnique.resell_amount != null && !G1(this.a, fg3.n(tL_starGiftUnique.owner_id)) && !E1(this.a, tL_starGiftUnique) && !I1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.F2 = z;
        if (!this.L2 && (wwaVar = this.K2) != null && wwaVar.o && (tL_starGiftUnique2 = wwaVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            wwaVar.a();
            this.K2 = null;
            gxa gxaVar = this.a2;
            gxaVar.b.setAlpha(1.0f);
            gxaVar.c.setAlpha(0.0f);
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
        s76 s76Var = this.c2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            s76Var.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str3, (byte) 0), null), true, gl.M(2.6666667f), gl.M(0.66f)));
            s76Var.setVisibility(0);
            nrb.X(s76Var, pqb.q5, this.J0);
        } else {
            f = 0.66f;
            s76Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        s76 s76Var2 = this.e2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            s76Var2.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str3, (byte) 1), null), true, gl.M(2.6666667f), gl.M(f)));
            s76Var2.setVisibility(0);
        } else {
            s76Var2.setVisibility(8);
        }
        E2();
        if (this.F2) {
            q2(tL_starGiftUnique);
            this.f2.setOnClickListener(new tta(this, (byte) 12));
        }
        if (this.Z2) {
            A2(0, false, null);
            this.m1.m0(1);
            this.Z2 = false;
        }
        D2();
    }

    @Override
    public final void o0() {
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
    }

    public final void o2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.oza r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.o2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, oza):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.a).b(this, ep7.I3);
        ep7.f(this.a).b(this, ep7.d4);
    }

    @Override
    public final void onBackPressed() {
        gxa gxaVar;
        jwa jwaVar;
        if (this.W2.c(4) && (gxaVar = this.a2) != null && (jwaVar = gxaVar.N) != null) {
            if (jwaVar.i0) {
                return;
            }
            if (jwaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.v2 && this.W2.b > 0 && !this.f2.R && !this.l3) {
            y57 y57Var = this.C2;
            if (y57Var != null) {
                m2(y57Var, null);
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
        ep7.f(this.a).n(this, ep7.I3);
        ep7.f(this.a).n(this, ep7.d4);
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            L(pqb.h5);
            gxa gxaVar = this.a2;
            if (gxaVar != null) {
                gxaVar.l();
            }
            fn2 fn2Var = this.Y2;
            if (fn2Var != null) {
                Drawable drawable = fn2Var.c;
                if (drawable instanceof hxa) {
                    ((hxa) drawable).d.setColor(pqb.v0(pqb.Fi, this.J0));
                    d51 d51Var = this.f2;
                    if (d51Var != null) {
                        d51Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r43, boolean r44, org.telegram.tgnet.TLObject r45, org.telegram.tgnet.TLRPC.TL_textWithEntities r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.p2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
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
        nj resellAmount = tL_starGiftUnique.getResellAmount(oj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        SpannableStringBuilder spannableStringBuilder = null;
        d51 d51Var = this.f2;
        if (z) {
            d51Var.i(b2b.s1(b2b.U0(sc6.a0(null, null, 2131745865, tL_starGiftUnique.getResellAmount(oj.b).d()), true), true), !this.Z2, true);
            if (!ev7.n(tL_starGiftUnique)) {
                spannableStringBuilder = b2b.S0(sc6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            d51Var.g(spannableStringBuilder, !this.Z2);
            return;
        }
        d51Var.i(b2b.S0(sc6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        d51Var.g(null, !this.Z2);
    }

    public final long r1() {
        TLRPC.Peer peer;
        y57 y57Var = this.C2;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return fg3.n(peer2);
                    }
                    if (y57Var.O3()) {
                        return y57.B0(this.C2.k);
                    }
                    return pdc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return fg3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return fg3.n(peer3);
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
                return fg3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.S1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
        if (tL_starGiftUnique != null) {
            return fg3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = pdc.h(this.a).e();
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
        y57 y57Var = this.C2;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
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
        jy4 jy4Var;
        jy4 jy4Var2;
        jy4 jy4Var3;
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
            oza ozaVar = this.B2;
            if (ozaVar != null && i2 >= 0 && i2 < ozaVar.e()) {
                obj = this.B2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    jy4Var = this.Y1;
                } else {
                    jy4Var = this.X1;
                }
                if (jy4Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            jy4Var3 = this.Y1;
                        } else {
                            jy4Var3 = this.X1;
                        }
                        if (n1(jy4Var3.A2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            jy4Var2 = this.Y1;
                        } else {
                            jy4Var2 = this.X1;
                        }
                        if (o1(jy4Var2.E2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                jy4 jy4Var4 = new jy4(this, getContext(), this.a, this.S1, this.J0, this.T1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    jy4Var4.o2((TL_stars.SavedStarGift) obj, this.B2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    jy4Var4.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.B2);
                }
                gl.C2(jy4Var4.b);
                if (z) {
                    this.Y1 = jy4Var4;
                } else {
                    this.X1 = jy4Var4;
                }
            }
        }
    }

    @Override
    public final void show() {
        y57 y57Var;
        TLRPC.Message message;
        String str;
        if (ce7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.D2) != null && this.E2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new qp8(this, nftitem, str, (byte) 17));
        }
        if (this.D2 != null && this.E2 == null) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.D2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new zm7(this, hdVar, (byte) 28));
        } else if (this.A2 == null && (y57Var = this.C2) != null && (message = y57Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        hd hdVar2 = new hd(3, null, getContext());
                        hdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new qp8(this, tL_messageActionStarGift, hdVar2, (byte) 15));
                        return;
                    } else if (v1() != null) {
                        hd hdVar3 = new hd(3, null, getContext());
                        hdVar3.q(500L);
                        wza.v(this.a, false).J(v1(), new tw9(this, hdVar3, (byte) 7));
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
            return uv6.m(tL_starGiftUnique.num, ',', sb);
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
        long n = fg3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(sc6.a0(null, null, 2131749771, uv6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131749773, null));
        if (n == pdc.h(this.a).e() && !pdc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.S2;
            if (fn2Var == null) {
                fn2Var = new fn2(2131232251, 0);
                this.S2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d51 d51Var = this.f2;
        d51Var.i(spannableStringBuilder, true, true);
        d51Var.g(null, true);
        d51Var.setOnClickListener(new tta(this, (byte) 9));
        this.a2.setWearPreview(ce7.s1(this.a).b2(n));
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
            JSONObject u = xw0.u(this.J0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new au0(this, charSequence, B1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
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
            tL_inputSavedStarGiftChat.peer = ce7.s1(this.a).j1(j);
            y57 y57Var = this.C2;
            if (y57Var != null && (message3 = y57Var.k) != null) {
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
        y57 y57Var2 = this.C2;
        if (y57Var2 != null && (message2 = y57Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ce7 s1 = ce7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = fg3.n(peer);
                } else {
                    B02 = y57.B0(this.C2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (y57Var2 != null && (message = y57Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ce7 s12 = ce7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = fg3.n(peer2);
                } else {
                    B0 = y57.B0(this.C2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        y57 y57Var3 = this.C2;
        if (y57Var3 != null) {
            TLRPC.Message message4 = y57Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = y57Var3.e1();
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
        a51 a51Var;
        float primaryHorizontal;
        int i;
        jh5 jh5Var = this.w3;
        if ((jh5Var == null || !jh5Var.W || this.x3 != view) && view != null) {
            if (z) {
                if (view instanceof qoa) {
                    qoa qoaVar = (qoa) view;
                    primaryHorizontal = (qoaVar.getRightDrawableWidth() / 2.0f) + qoaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof qoa) {
                    layout = ((qoa) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        a51[] a51VarArr = (a51[]) spanned.getSpans(0, spanned.length(), a51.class);
                        if (a51VarArr != null && a51VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(a51VarArr[a51VarArr.length - 1])) + view.getPaddingLeft() + (a51Var.a() / 2.0f);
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
            xva xvaVar = this.T1;
            xvaVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            jh5 jh5Var2 = this.w3;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
                this.w3 = null;
            }
            jh5 jh5Var3 = new jh5(getContext(), 3);
            jh5Var3.q(!z);
            jh5Var3.u(charSequence);
            jh5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (gl.M(16.0f) + this.u0));
            float M = (iArr2[1] - gl.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            jh5Var3.setTranslationY(M + gl.M(i + 4.33f));
            jh5Var3.d = 3000L;
            jh5Var3.setPadding(gl.M(16.0f) + this.u0, 0, gl.M(16.0f) + this.u0, 0);
            jh5Var3.r0 = new tg(jh5Var3, (byte) 8);
            jh5Var3.w();
            xvaVar.addView(jh5Var3, que.c(100.0f, -1));
            this.w3 = jh5Var3;
            this.x3 = view;
        }
    }

    public final String w1() {
        TL_stars.StarGift s1 = s1();
        if ((s1 instanceof TL_stars.TL_starGiftUnique) && s1.slug != null) {
            return ce7.s1(this.a).N2 + "/nft/" + s1.slug;
        }
        return null;
    }

    public final void w2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = ck9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(64.0f);
        int i4 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i4, this.J0));
        jrb M2 = nrb.M(i4);
        kqb kqbVar = this.J0;
        frameLayout.setBackground(K);
        nrb.j(frameLayout, K, M2, null, kqbVar);
        j.addView(frameLayout, que.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624289, 42, 42, null);
        frameLayout.addView((View) imageView, que.r(64, 64, 17));
        imageView.d();
        TextView b = y2f.b(context, 20.0f, pqb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749943;
        } else {
            i2 = 2131749849;
        }
        b.setText(sc6.M0(i2, null));
        j.addView(b, que.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = y2f.b(context, 14.0f, pqb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749944;
        } else {
            i3 = 2131749850;
        }
        b2.setText(sc6.a0(null, null, i3, sc6.c0(Math.max(10, i))));
        j.addView(b2, que.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        alertDialog$Builder.o();
    }

    public final int x1() {
        int indexOf;
        oza ozaVar = this.B2;
        if (ozaVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                indexOf = ozaVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
                if (tL_starGiftUnique != null) {
                    indexOf = ozaVar.indexOf(tL_starGiftUnique);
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
        if (!ev7.n(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = sc6.M0(2131749856, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131749468, null);
        if (i1()) {
            alertDialog$Builder.j(sc6.M0(2131750385, null), new kua(this, (byte) 2));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final void y0(int i) {
        super.y0(i);
        gl.p3(this, 0, false, null);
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
            oza ozaVar = this.B2;
            if (ozaVar != null && i2 >= 0 && i2 < ozaVar.e()) {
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
        if (km8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !ev7.n(tL_starGiftUnique)) {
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
            oza ozaVar = this.B2;
            if (ozaVar != null && i2 >= 0 && i2 < ozaVar.e()) {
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

    public final void z2(boolean z, hd hdVar, m01 m01Var, Runnable runnable) {
        m01Var.d();
        pdc h = pdc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            a2(z, m01Var, runnable);
        } else {
            D1(tmppassword2.tmp_password, null, z, new p55(this, z, m01Var, runnable, hdVar));
        }
    }
}
