package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class hzc extends thc implements nu7 {
    public static Typeface d1;
    public LinearLayout A0;
    public io B0;
    public io C0;
    public rzc D0;
    public View E;
    public yyc E0;
    public y2b F;
    public float F0;
    public boolean G;
    public float G0;
    public xwb H0;
    public float I0;
    public l61 J0;
    public l61 K0;
    public b L0;
    public b85 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public dyc S;
    public ValueAnimator S0;
    public syc T;
    public FrameLayout U;
    public xta U0;
    public TextView V;
    public i79 V0;
    public FrameLayout W;
    public int W0;
    public TextView X;
    public FrameLayout Y;
    public TextView Z;
    public SpannableString Z0;
    public FrameLayout a0;
    public boolean a1;
    public TextView b0;
    public boolean b1;
    public h3d c0;
    public t23 c1;
    public boolean d0;
    public vyc e;
    public tyc f;
    public hc6 f0;
    public tyc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public brc m0;
    public wyc n;
    public FrameLayout n0;
    public y1d o0;
    public k1d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public dyc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public rs1 x0;
    public FrameLayout y;
    public dzc y0;
    public final osa w = new osa(this, (byte) 15);
    public final qv3 x = new qv3(this, (byte) 3);
    public final Rect H = new Rect();
    public final Matrix I = new Matrix();
    public final Matrix J = new Matrix();
    public final Matrix K = new Matrix();
    public final float[] L = new float[8];
    public final float[] M = new float[8];
    public final float[] N = new float[8];
    public final int[] O = new int[2];
    public final int[] P = new int[2];
    public final int[] Q = new int[2];
    public final int[] R = new int[2];
    public final nxc e0 = new nxc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final whc[] z0 = new whc[2];
    public final nxc O0 = new nxc(this, (byte) 6);
    public final nxc T0 = new nxc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void M0(Context context, int i, TL_wallet.walletTransaction wallettransaction, skc skcVar, qkc qkcVar, byte[] bArr, fm1 fm1Var, ewb ewbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        yq7[] yq7VarArr;
        View[] viewArr;
        qkc qkcVar2;
        LinearLayout l0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                d3b d3bVar = new d3b(context, i, 0L, ewbVar, null);
                d3bVar.d3 = wallettransaction;
                r08 c = r08.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                d3bVar.W1.setStatusPill(str);
                d3bVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                d3bVar.show();
                return;
            }
        }
        boolean z = true;
        yq7[] yq7VarArr2 = new yq7[1];
        View[] viewArr2 = new View[1];
        b H = c.D(i).H();
        ArrayList arrayList = new ArrayList(H.c);
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (arrayList.get(i2) == wallettransaction || c.z0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (skcVar == null && fm1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232755).getPadding(rect);
            viewArr = viewArr2;
            ?? gycVar = new gyc(context, ewbVar, arrayList, H, i, rect, viewArr);
            gycVar.setPosition(i2);
            yq7VarArr = yq7VarArr2;
            gycVar.setAdapter(new hyc(arrayList, context, ewbVar, rect, i, yq7VarArr2));
            qkcVar2 = qkcVar;
            l0 = gycVar;
        } else {
            yq7VarArr = yq7VarArr2;
            viewArr = viewArr2;
            qkcVar2 = qkcVar;
            l0 = l0(context, i, wallettransaction, skcVar, qkcVar, bArr, fm1Var, ewbVar, yq7VarArr, false);
        }
        yq7[] yq7VarArr3 = yq7VarArr;
        iyc iycVar = new iyc(context, l0, ewbVar, l0, viewArr, context);
        yq7VarArr3[0] = iycVar;
        if ((l0 instanceof crc) && qkcVar2 != null) {
            iycVar.n(new xvc(qkcVar2, wallettransaction, (byte) 7));
        }
        yq7 yq7Var = yq7VarArr3[0];
        if (skcVar == null) {
            z = false;
        }
        yq7Var.r0(z);
        yq7 yq7Var2 = yq7VarArr3[0];
        yq7Var2.R0 = false;
        yq7Var2.show();
    }

    public static void O0(Context context, ewb ewbVar) {
        vy0 h = gp9.h(1, ewbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(16.0f);
        int i = jwb.h5;
        Drawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        frameLayout.setBackground(b0);
        hxb.j(frameLayout, b0, M2, null, ewbVar);
        frameLayout.setPadding(am.M(36.0f), 0, am.M(36.0f), am.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, b1f.c(-2.0f, -1));
        linearLayout.addView(new m0d(160, context, false), b1f.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131742666, null));
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(am.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(jh6.M0(2131742665, null));
        int i2 = jwb.z6;
        hxb.X(m, i2, ewbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(am.M(1.0f), 1.0f);
        linearLayout.addView(m, b1f.t(-1, -2, 1, 0, 0, 0, 24));
        azc azcVar = new azc(context, ewbVar);
        azcVar.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
        azcVar.a(2131232865, jh6.M0(2131742569, null), jh6.M0(2131742568, null));
        linearLayout.addView(azcVar, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        azc azcVar2 = new azc(context, ewbVar);
        azcVar2.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
        azcVar2.a(2131232863, jh6.M0(2131742637, null), jh6.M0(2131742636, null));
        linearLayout.addView(azcVar2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        azc azcVar3 = new azc(context, ewbVar);
        azcVar3.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
        azcVar3.a(2131232867, jh6.M0(2131742752, null), jh6.M0(2131742751, null));
        linearLayout.addView(azcVar3, b1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        l61 i3 = gwb.i(24, ewbVar, context, true);
        i3.setText(jh6.M0(2131742670, null));
        linearLayout.addView(i3, b1f.t(-1, 48, 1, 0, 0, 0, 0));
        n7f.b(i3, 0.02f, 1.1f);
        hc6 hc6Var = new hc6(context, null);
        hxb.X(hc6Var, i2, ewbVar);
        hc6Var.setTextSize(1, 13.0f);
        hc6Var.setGravity(17);
        hc6Var.setText(Z0(jh6.M0(2131742497, null), jwb.Xc, ewbVar, new gh1(context, (byte) 26)));
        linearLayout.addView(hc6Var, b1f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        vy0[] vy0VarArr = {h};
        vy0VarArr[0].n0(true);
        vy0VarArr[0].F();
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 9));
        vy0VarArr[0].show();
    }

    public static void P0(int i, ewb ewbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            Q0(context, i, y, true, null, ewbVar);
        }
    }

    public static void Q0(Context context, final int i, String str, final boolean z, final p98 p98Var, final ewb ewbVar) {
        int i2;
        final vy0 vy0Var = new vy0(1, ewbVar, context, false);
        vy0Var.o0(-12207881);
        vy0Var.G(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new gzc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, b1f.f(-2.0f, -1, 55, am.M(12.0f), am.M(30.0f), am.M(12.0f), am.M(12.0f) + am.n));
        fzc fzcVar = new fzc(context, str);
        if (!z) {
            fzcVar.b.setText(jh6.M0(2131746158, null));
        }
        linearLayout.addView(fzcVar, b1f.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131742591, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(am.M(1.0f), 1.0f);
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 24, 0, 24, 20));
        final l61 l61Var = new l61(null, context, true);
        l61Var.setRoundRadius(24);
        l61Var.setColor(-1);
        l61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new wo2(2131232843, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131742750, null));
        } else {
            wo2 wo2Var = new wo2(2131231965, 0);
            wo2Var.c(am.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131742567, null));
        }
        l61Var.setText(spannableStringBuilder);
        linearLayout.addView(l61Var, b1f.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (p98Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            l61Var.setVisibility(i2);
        }
        View k = ah4.k(context, 2131231275);
        k.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        k.setContentDescription(jh6.M0(2131752000, null));
        n7f.a(k);
        frameLayout.addView(k, b1f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        vy0Var.N = frameLayout;
        vy0Var.w = true;
        vy0Var.t0 = false;
        vy0Var.u0 = false;
        vy0Var.G(-12207881);
        k.setOnClickListener(new kh(vy0Var, (byte) 7));
        fzcVar.f = new vw2(str, (byte) 8);
        vy0Var.show();
        vy0Var.t0(-12207881);
        am.r3(vy0Var, -12207881, false, null);
        am.l3(vy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && vy0Var.getWindow() != null) {
            vy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        l61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                vy0 vy0Var2 = vy0Var;
                if (!z2) {
                    vy0Var2.dismiss();
                    p98Var.run();
                    return;
                }
                l61 l61Var2 = l61Var;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                wxc wxcVar = new wxc(l61Var2, vy0Var2, ewbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new o1c(i3, wxcVar, D, (byte) 3));
            }
        });
    }

    public static SpannableStringBuilder Z0(String str, int i, ewb ewbVar, Runnable runnable) {
        int i2;
        int i3;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf >= 0 && indexOf2 >= 0 && (i3 = indexOf2 - indexOf) > 2) {
            i2 = i3 - 2;
        } else {
            indexOf = -1;
            i2 = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new qh1(i, ewbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void h1(whc whcVar, boolean z) {
        boolean canScrollVertically = whcVar.canScrollVertically(-1);
        whcVar.h3.O(z);
        whcVar.c0();
        if (!canScrollVertically) {
            whcVar.g3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout l0(final android.content.Context r36, int r37, org.telegram.tgnet.tl.TL_wallet.walletTransaction r38, defpackage.skc r39, defpackage.qkc r40, byte[] r41, defpackage.fm1 r42, defpackage.ewb r43, defpackage.yq7[] r44, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzc.l0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, skc, qkc, byte[], fm1, ewb, yq7[], boolean):android.widget.LinearLayout");
    }

    public static String o0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri o1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (x0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence p0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return jh6.M0(2131742464, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (true) {
            char c = '\n';
            if (i < str.length()) {
                if (i > 0 && i % 4 == 0) {
                    if (i % 16 != 0) {
                        c = ' ';
                    }
                    spannableStringBuilder.append(c);
                    spannableStringBuilder.length();
                }
                spannableStringBuilder.append(str.charAt(i));
                if (i % 4 == 3) {
                    spannableStringBuilder.length();
                }
                i++;
            } else {
                spannableStringBuilder.setSpan(new r1((Object) str, runnable, (byte) 10), 0, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        }
    }

    public static String p1(Uri uri) {
        if (x0(uri.getHost())) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() == 1) {
                String str = pathSegments.get(0);
                if (!"sendgrams".equalsIgnoreCase(str) && str.matches("[a-zA-Z][a-zA-Z0-9_]{3,31}")) {
                    return str;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static SpannableStringBuilder q0(int i, long j, ewb ewbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        wo2 wo2Var = new wo2(2131232854, 2);
        wo2Var.d = false;
        wo2Var.c(am.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        spannableStringBuilder.append((CharSequence) stripTrailingZeros.toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new pr4(jwb.z6, ewbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface t0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                zk.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface q1 = am.q1("fonts/rmono.ttf");
            d1 = q1;
            return q1;
        }
        return typeface;
    }

    public static boolean x0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean y0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && x0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && p1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        v11.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void B0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = wallettransactionpeerstaking;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        } else {
            wallettransaction = null;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            M0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzc.C0():void");
    }

    public final void D0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void F0() {
        c D = c.D(this.currentAccount);
        l61 l61Var = this.K0;
        if (l61Var.R) {
            return;
        }
        l61Var.setLoading(true);
        D.D0(new mb1((Object) D, (Object) new yn9(this, D, (byte) 22), false, false, (byte) 3));
    }

    public final void G0(String str, c cVar, uz5 uz5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        if (!TextUtils.isEmpty(currencyrate.translatedTitle)) {
            str2 = currencyrate.translatedTitle;
        } else {
            str2 = currencyrate.title;
        }
        c8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        TextView textView = c8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, am.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new n15(cVar, currencyrate, uz5Var, (byte) 27));
        linearLayout.addView(c8Var, b1f.o(200, -2));
    }

    public final void H0(LinearLayout linearLayout, c cVar, uz5 uz5Var) {
        TL_wallet.currencyRate currencyrate;
        hzc hzcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                ao4 ao4Var = new ao4(getParentActivity(), getResourceProvider());
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(31);
                linearLayout2.addView(ao4Var, b1f.o(200, -2));
            }
            return;
        }
        z63 z63Var = cVar2.h;
        z63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = z63Var.f();
        TL_wallet.currencyRate currencyrate2 = null;
        if (f2 != null && (arrayList = f2.rates) != null) {
            int size = arrayList.size();
            currencyrate = null;
            int i2 = 0;
            while (i2 < size) {
                TL_wallet.currencyRate currencyrate3 = arrayList.get(i2);
                i2++;
                TL_wallet.currencyRate currencyrate4 = currencyrate3;
                if (currencyrate4 != null) {
                    if (TextUtils.equals(currencyrate4.currency, "USD")) {
                        currencyrate2 = currencyrate4;
                    } else if (TextUtils.equals(currencyrate4.currency, "EUR")) {
                        currencyrate = currencyrate4;
                    }
                }
            }
        } else {
            currencyrate = null;
        }
        if (currencyrate2 == null) {
            currencyrate2 = z63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(z63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    z63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            z63.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            z63.a(linkedHashSet, li7.s1(z63Var.a).n4.b0.f);
            z63.c(linkedHashSet, jh6.D0().y);
            z63.c(linkedHashSet, jh6.D0().z);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<TL_wallet.currencyRate> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            TL_wallet.currencyRate currencyrate5 = arrayList3.get(i3);
                            i3++;
                            TL_wallet.currencyRate currencyrate6 = currencyrate5;
                            if (currencyrate6 != null && TextUtils.equals(currencyrate6.currency, str)) {
                                arrayList2.add(currencyrate6);
                                break;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            TL_wallet.currencyRate currencyrate7 = (TL_wallet.currencyRate) arrayList2.get(i4);
            if (currencyrate7 != null && hashSet.add(currencyrate7.currency)) {
                G0(g, cVar2, uz5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            hzcVar = this;
            linearLayout2.addView(new l8(getParentActivity(), hzcVar.resourceProvider), b1f.o(-1, 8));
        } else {
            hzcVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                hzcVar.G0(g, cVar, uz5Var, linearLayout2, currencyrate8);
            }
            i5++;
            hzcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void I0(String str) {
        Uri o1 = o1(str);
        String p1 = p1(o1);
        if (p1 != null) {
            int i = this.currentAccount;
            li7.s1(i).a2().a(p1, null, new sr0(i, new rxc(this, (byte) 4), (byte) 7));
        } else if ((getParentActivity() instanceof LaunchActivity) && new wb6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(o1)) {
        } else {
            am.f3(new nxc(this, (byte) 17));
        }
    }

    public final void J0() {
        b bVar;
        whc whcVar = this.z0[0];
        if (whcVar != null && whcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && whcVar.g3.M0() >= whcVar.h3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence K0(int i) {
        io ioVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                ioVar = this.B0;
                f = 100.0f;
            } else {
                ioVar = this.C0;
                f = 50.0f;
            }
            sg6 sg6Var = new sg6(am.M(f), ioVar);
            sg6Var.a(jwb.r1(0.45f, -1), jwb.r1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(sg6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void L0(boolean z) {
        if (s85.c(this.currentAccount).f()) {
            ku2.u(null, 2131742504, m41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new g3d(z));
        }
    }

    public final void N0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            d3b d3bVar = new d3b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            d3bVar.a3 = nftitem;
            if (this.p0 != null) {
                d3bVar.b3 = new qyc(this, tL_starGiftUnique, nftitem);
                d3bVar.c3 = new ryc(this, nftitem);
            }
            d3bVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(d3bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ewb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = jwb.a7;
            int w0 = jwb.w0(i6, resourceProvider);
            int i7 = jwb.G6;
            jwb.w0(i7, resourceProvider);
            vy0 vy0Var = new vy0(1, resourceProvider, (Context) parentActivity, false);
            vy0Var.a0 = i6;
            vy0Var.o0(w0);
            vy0Var.G(w0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(am.M(12.0f), am.M(28.0f), am.M(12.0f), am.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(am.M(12.0f));
            lf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232871).mutate();
            int i8 = jwb.z6;
            hxb.x(lf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            vs5 c = pn2.c(nftitem, false);
            if (c != null) {
                lf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                lf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(lf0Var, b1f.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = jh6.M0(2131742746, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            ah4.w(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, b1f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            hxb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, b1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, b1f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = am.M(16.0f);
                int i11 = jwb.d6;
                int w02 = jwb.w0(i11, resourceProvider);
                int i12 = jwb.i6;
                int w03 = jwb.w0(i12, resourceProvider);
                pg0 i0 = jwb.i0(M, M, M, M, w02, w03, w03);
                dxb M2 = hxb.M(i11);
                dxb M3 = hxb.M(i12);
                linearLayout3.setBackground(i0);
                hxb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742472;
                } else {
                    i2 = 2131742573;
                }
                String M0 = jh6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232884;
                } else {
                    i3 = 2131232875;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = jwb.G6;
                hxb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, b1f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                ah4.w(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                if (i10 == 0) {
                    i4 = 0;
                } else {
                    i4 = 4;
                }
                if (i10 == 0) {
                    i5 = 4;
                } else {
                    i5 = 0;
                }
                linearLayout2.addView(linearLayout3, b1f.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                qrb qrbVar = new qrb(parentActivity, resourceProvider);
                int M4 = am.M(10.0f);
                int i14 = jwb.d6;
                ShapeDrawable b0 = jwb.b0(M4, jwb.w0(i14, resourceProvider));
                dxb M5 = hxb.M(i14);
                qrbVar.setBackground(b0);
                hxb.j(qrbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    qrbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(qrbVar, b1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(jh6.M0(2131742632, null));
            linearLayout.addView(l61Var, b1f.o(-1, 48));
            vy0Var.N = scrollView;
            vy0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new tib(vy0Var, nftitem, (byte) 20));
            linearLayout2.getChildAt(1).setOnClickListener(new sxc(parentActivity, (byte) 0));
            l61Var.setOnClickListener(new sxc(vy0Var, (byte) 1));
            vy0Var.show();
            vy0Var.G(w0);
            am.r3(vy0Var, w0, false, null);
        }
    }

    public final void R0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = i79.k(this, this.U0, new ub((byte) 14), new rxc(this, (byte) 3), new nxc(this, (byte) 14));
            }
        }
    }

    public final void S0(boolean z) {
        float f;
        boolean z2;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        }
        if (this.x0 != null && this.n0 != null) {
            if (!z) {
                this.o0.b(false);
                this.x0.setPosition(0);
            }
            k1();
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                this.s0 = null;
                valueAnimator.cancel();
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.t0.isAttachedToWindow() && this.t0.isLaidOut()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                this.x0.l(false);
            }
            if (z2 && this.r0 != f) {
                this.n0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
                this.s0 = ofFloat;
                ofFloat.setDuration(250L);
                this.s0.setInterpolator(r63.h);
                this.s0.addUpdateListener(new qxc(this, (byte) 0));
                this.s0.addListener(new v7(this, f, (byte) 8));
                this.s0.start();
            } else {
                T0(f);
                this.x0.l(false);
            }
            if (this.a != null && this.w0 != U0()) {
                g1(false);
            }
        }
    }

    public final void T0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        j1();
        int round = Math.round(am.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            i1(0);
            i1(1);
        }
    }

    public final boolean U0() {
        b bVar;
        if (!this.l0 && (bVar = this.L0) != null && bVar.c.isEmpty()) {
            b bVar2 = this.L0;
            if (!bVar2.l && bVar2.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean V0() {
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
        if (b != null) {
            if (b.staked <= 0) {
                if (!b.halted && !b.deposits_closed) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void W0(long j) {
        if (this.a != null) {
            y1d y1dVar = this.o0;
            if (y1dVar != null) {
                y1dVar.a();
            }
            if (this.R0 <= 0.0f && v0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, r63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            j0(true);
            nxc nxcVar = this.T0;
            am.r(nxcVar);
            if (j > 0) {
                am.g3(nxcVar, j + 260);
            }
        }
    }

    public final void X0() {
        this.N0 = false;
        y1d y1dVar = this.o0;
        if (y1dVar != null) {
            y1dVar.b(false);
        }
        this.k0 = 0;
        rs1 rs1Var = this.x0;
        if (rs1Var != null) {
            rs1Var.setPosition(0);
        }
    }

    public final void Y0() {
        this.s = false;
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        vyc vycVar = this.e;
        if (vycVar != null) {
            vycVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        n1();
        arrayList.add(ggc.m(this.S));
        this.h = arrayList.size();
        tyc tycVar = this.f;
        ggc ggcVar = new ggc(-4);
        ggcVar.c = tycVar;
        ggcVar.A = -1;
        ggcVar.e = true;
        arrayList.add(ggcVar);
        arrayList.add(ggc.m(this.H0));
        if (this.c0 != null && V0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            s85 c = s85.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(ggc.m(this.c0));
        }
        boolean U0 = U0();
        this.w0 = U0;
        if (U0) {
            String M0 = jh6.M0(2131742569, null);
            String M02 = jh6.M0(2131742568, null);
            int i = zyc.b;
            ggc L = ggc.L(zyc.class);
            L.k = 2131232865;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = jh6.M0(2131742637, null);
            String M04 = jh6.M0(2131742636, null);
            ggc L2 = ggc.L(zyc.class);
            L2.k = 2131232863;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = jh6.M0(2131742752, null);
            String M06 = jh6.M0(2131742751, null);
            ggc L3 = ggc.L(zyc.class);
            L3.k = 2131232867;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(ggc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(ggc.k(this.i0));
            }
            arrayList.add(ggc.r(this.t0, true));
        }
        hc6 hc6Var = this.f0;
        if (hc6Var != null) {
            this.h0 = false;
            hc6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void a1() {
        boolean z;
        c D = c.D(this.currentAccount);
        n1();
        l61 l61Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        l61Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(K0(0));
            this.C0.setText(K0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            vyc vycVar = this.e;
            vycVar.getClass();
            rzc rzcVar = new rzc(vycVar);
            this.D0 = rzcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(rzcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) tzc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131749263, null));
        yyc yycVar = this.E0;
        yyc yycVar2 = yycVar;
        if (yycVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            yycVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(yycVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        io ioVar = this.C0;
        if (isEmpty) {
            ioVar.setText(K0(1));
        } else {
            ioVar.setText(q);
        }
        d1(this.F0);
        s85.c(this.currentAccount).g(false);
        l1();
        b85 b85Var = this.M0;
        if (b85Var != null && !b85Var.h && !b85Var.i && b85Var.m == null) {
            b85Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(o0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131742494, null);
    }

    public final void b1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            vyc vycVar = this.e;
            y2b y2bVar = this.F;
            Matrix matrix = this.I;
            if (vycVar.g(y2bVar, matrix)) {
                float width = rect.width();
                float height = rect.height();
                int i = 0;
                while (true) {
                    fArr = this.L;
                    fArr2 = this.M;
                    float f2 = 0.0f;
                    if (i >= 4) {
                        break;
                    }
                    if (i != 1 && i != 2) {
                        f = 0.0f;
                    } else {
                        f = width;
                    }
                    if (i >= 2) {
                        f2 = height;
                    }
                    int i2 = i << 1;
                    fArr[i2] = f;
                    int i3 = i2 + 1;
                    fArr[i3] = f2;
                    fArr2[i2] = rect.left + f;
                    fArr2[i3] = rect.top + f2;
                    i++;
                }
                matrix.mapPoints(fArr2);
                y2b y2bVar2 = this.F;
                int[] iArr = this.P;
                y2bVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float h = kq1.h(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float U1 = am.U1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = U1;
                    int i6 = i5 + 1;
                    fArr3[i6] = am.U1(fArr2[i6], (fArr[i6] * 0.7826087f) + h, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                vyc vycVar2 = this.e;
                Matrix matrix4 = vycVar2.c;
                Matrix matrix5 = vycVar2.e;
                Matrix matrix6 = vycVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!vycVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        vycVar2.n = true;
                        vycVar2.O.invalidate();
                    }
                }
                float U12 = am.U1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(U12);
                this.C0.setScaleY(U12);
            }
        }
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        b85 b85Var;
        Object obj = ggcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            N0((TL_wallet.nftItem) obj);
        } else if (ggcVar.d == -10001 && (b85Var = this.M0) != null) {
            b85Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            M0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) ggcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void c1() {
        y2b y2bVar;
        float i;
        boolean z;
        float f;
        vyc vycVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        vyc vycVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (y2bVar = this.F) != null && this.simpleActionBar != null) {
            y2bVar.bringToFront();
            View m = this.a.g3.m(this.h);
            ya yaVar = this.a;
            if (m == null) {
                if (yaVar.g3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((yaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
            }
            this.G0 = i;
            int i3 = (this.R0 > 0.0f ? 1 : (this.R0 == 0.0f ? 0 : -1));
            if (i3 <= 0 && this.Q0 <= 0.0f) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (i3 > 0) {
                    i = 0.0f;
                } else {
                    i = (1.0f - this.Q0) * i;
                }
            }
            this.F0 = i;
            f1();
            if (m != null) {
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + am.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float U1 = am.U1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(vycVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(U1);
            this.e.setScaleY(U1);
            this.e.setAlpha(1.0f - Utilities.l(am.A1(i, 0.75f, 1.0f)));
            vyc vycVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            vycVar3.setVisibility(i2);
            int[] iArr = this.R;
            int[] iArr2 = this.Q;
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                r16 = 1;
                this.e.setTranslationX(((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]));
                this.e.setTranslationY(this.f.getY() + m.getY() + (iArr2[1] - iArr[1]) + f);
            } else {
                r16 = 1;
            }
            if (z) {
                if (this.R0 == 0.0f) {
                    z3 = r16;
                } else {
                    z3 = false;
                }
                float f3 = this.Q0;
                if (z3) {
                    min = 0.3f * f3;
                    f2 = 0.6f;
                } else {
                    min = Math.min(1.0f, 1.8f * f3) * 0.06f;
                    f2 = 0.84f;
                }
                float f4 = min + f2;
                this.simpleActionBar.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                float M = am.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = xz6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
                }
                float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
                if (!z3) {
                    f3 = Math.min(1.0f, f3 * 2.0f);
                }
                if (m != null) {
                    this.a.getLocationInWindow(iArr2);
                    float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                    float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                    float l = Utilities.l(1.0f - ((f6 - y) / (this.e.getHeight() * 0.5f)));
                    if (l >= 1.0f) {
                        am.r(this.T0);
                        ValueAnimator valueAnimator = this.S0;
                        if (valueAnimator != null) {
                            this.S0 = null;
                            valueAnimator.cancel();
                        }
                        this.Q0 = 0.0f;
                        this.R0 = 0.0f;
                        c1();
                        return;
                    }
                    width = am.U1(width, width2, l);
                    f6 = am.U1(f6, y, l);
                    f4 = am.U1(f4, 1.0f, l);
                    f3 = am.U1(f3, 1.0f, l);
                }
                this.e.setPivotX(vycVar2.getWidth() * 0.5f);
                this.e.setPivotY(0.0f);
                this.e.setScaleX(f4);
                this.e.setScaleY(f4);
                this.e.setTranslationX(width);
                this.e.setTranslationY(f6);
                this.e.setAlpha(f3);
            }
            if (i > 0.0f) {
                z2 = r16;
            } else {
                z2 = false;
            }
            if (this.G != z2 && (linearLayout = this.A0) != null) {
                Rect rect = this.H;
                if (z2) {
                    if (linearLayout.getWidth() != 0 && this.A0.getHeight() != 0) {
                        rect.set(this.A0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                    }
                }
                this.e.setOnFrontContentPresented(null);
                am.E2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    b1();
                } else {
                    vyc vycVar4 = this.e;
                    vycVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = vycVar4.N;
                    am.E2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    qzc qzcVar = vycVar4.P;
                    qzcVar.setScaleX(1.0f);
                    qzcVar.setScaleY(1.0f);
                    vycVar4.F.addView(linearLayout2, vycVar4.Q);
                    this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    b1();
                }
                this.F.invalidate();
            }
            d1(i);
            if (this.G) {
                b1();
            }
            float f7 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f7);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-am.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        k1d k1dVar = this.p0;
        if ((k1dVar == null || !k1dVar.q0) && super.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int childCount;
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        Y0();
        dzc dzcVar = this.y0;
        if (dzcVar != null) {
            dzcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        whc[] whcVarArr = this.z0;
        whcVarArr[0] = null;
        whcVarArr[1] = null;
        b85 b85Var = this.M0;
        if (b85Var != null && !b85Var.a.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        k1d k1dVar = this.p0;
        if (k1dVar != null) {
            k1dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        ni6 ni6Var = new ni6(this, context);
        ni6Var.addView(createView, b1f.c(-1.0f, -1));
        this.fragmentView = ni6Var;
        hxb.h(jwb.a7, getResourceProvider(), ni6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        wta D = this.simpleActionBar.D();
        xta a = D.a(2, 2131232704);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hzc hzcVar = this.b;
                switch (b) {
                    case 0:
                        hzcVar.R0();
                        return;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        return;
                    case 2:
                        hzcVar.D0();
                        return;
                    case 3:
                        hzcVar.E0();
                        return;
                    default:
                        hzcVar.F0();
                        return;
                }
            }
        });
        xta a2 = D.a(1, 2131231250);
        a2.setOnClickListener(new n15(this, context, a2, (byte) 26));
        dyc dycVar = new dyc(this, context, (byte) 1);
        this.S = dycVar;
        dycVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(4.0f));
        syc sycVar = new syc(this, context);
        this.T = sycVar;
        sycVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new nxc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(jh6.M0(2131742439, null));
        this.U = m0(this.V, new nxc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = m0(textView2, new nxc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = m0(textView3, new nxc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = m0(textView4, new nxc(this, (byte) 2));
        this.c0 = new h3d(context, getResourceProvider(), new nxc(this, (byte) 3), new nxc(this, (byte) 4));
        this.S.addView(this.T, b1f.c(-2.0f, -1));
        hc6 hc6Var = new hc6(context, null);
        this.f0 = hc6Var;
        this.h0 = false;
        hc6Var.setAlpha(0.0f);
        hc6 hc6Var2 = this.f0;
        int i = jwb.z6;
        hxb.X(hc6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Z0(jh6.M0(2131742497, null), jwb.Xc, this.resourceProvider, new gh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, b1f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        tyc tycVar = new tyc(this, context, (byte) 0);
        this.g0 = tycVar;
        tycVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = jwb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = jwb.i6;
        pg0 Z = jwb.Z(themedColor, jwb.v(themedColor2, getThemedColor(i3)), 16, 16);
        dxb M = hxb.M(i2);
        dxb p = hxb.p(i2, i3);
        ewb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        hxb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, b1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = am.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232872);
        this.j0.addView(imageView, b1f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        hxb.X(textView5, jwb.q7, this.resourceProvider);
        ku2.q(16.0f, 1, 2131742594, textView5, null);
        this.j0.addView(textView5, b1f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hzc hzcVar = this.b;
                switch (b) {
                    case 0:
                        hzcVar.R0();
                        return;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        return;
                    case 2:
                        hzcVar.D0();
                        return;
                    case 3:
                        hzcVar.E0();
                        return;
                    default:
                        hzcVar.F0();
                        return;
                }
            }
        });
        n7f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, b1f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, b1f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        y2b y2bVar = new y2b(this, context);
        this.F = y2bVar;
        y2bVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        vyc vycVar = new vyc(this, context);
        this.e = vycVar;
        vycVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hzc hzcVar = this.b;
                switch (b) {
                    case 0:
                        hzcVar.R0();
                        return;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        return;
                    case 2:
                        hzcVar.D0();
                        return;
                    case 3:
                        hzcVar.E0();
                        return;
                    default:
                        hzcVar.F0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        tyc tycVar2 = new tyc(this, context, (byte) 1);
        this.f = tycVar2;
        tycVar2.setImportantForAccessibility(2);
        wyc wycVar = new wyc(this, context);
        this.n = wycVar;
        wycVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, b1f.c(-2.0f, -1));
        ni6Var.addView(this.n, b1f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(rjc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        xwb xwbVar = new xwb((byte) 22, context, this);
        this.H0 = xwbVar;
        xwbVar.setOrientation(0);
        this.H0.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.J0 = l61Var;
        l61Var.setText(jh6.M0(2131742774, null));
        this.H0.addView(this.J0, b1f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hzc hzcVar = this.b;
                switch (b) {
                    case 0:
                        hzcVar.R0();
                        return;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        return;
                    case 2:
                        hzcVar.D0();
                        return;
                    case 3:
                        hzcVar.E0();
                        return;
                    default:
                        hzcVar.F0();
                        return;
                }
            }
        });
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.K0 = l61Var2;
        l61Var2.setText(jh6.M0(2131742572, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hzc hzcVar = this.b;
                switch (b) {
                    case 0:
                        hzcVar.R0();
                        return;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        return;
                    case 2:
                        hzcVar.D0();
                        return;
                    case 3:
                        hzcVar.E0();
                        return;
                    default:
                        hzcVar.F0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, b1f.m(1.0f, 0, 48, 4, 0, 0));
        e1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        k1d k1dVar2 = new k1d(this, this.e, new qec(this, ni6Var, (byte) 4), null);
        this.p0 = k1dVar2;
        ni6Var.addView(k1dVar2, b1f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new dyc(this, context, (byte) 0);
        rs1 rs1Var = new rs1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new ko0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        brc k = this.x0.k(-2, true);
        this.m0 = k;
        k.i(i, jwb.G6, i, i3, i2);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        xm0 l = o2e.l(this.resourceProvider);
        brc brcVar = this.m0;
        rm0 c = baseSimpleGlass.c.c(brcVar, null, false);
        c.q(l);
        c.s(am.M(20.0f));
        brcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(am.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        y1d y1dVar = new y1d(context, this.m0, this.resourceProvider, new rxc(this, (byte) 0), new rxc(this, (byte) 1), new rxc(this, (byte) 2));
        this.o0 = y1dVar;
        y1dVar.setClipChildren(false);
        y1d y1dVar2 = this.o0;
        rm0 c2 = baseSimpleGlass.c.c(y1dVar2, null, false);
        c2.q(l);
        c2.s(am.M(20.0f));
        y1dVar2.y = c2;
        y1dVar2.invalidate();
        this.n0.addView(this.o0, b1f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        k1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        k1d k1dVar3 = this.p0;
        if (k1dVar3 != null) {
            childCount = viewGroup.indexOfChild(k1dVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, b1f.e(-1, 40, 48));
        S0(this.l0);
        b85 b85Var2 = this.M0;
        if (b85Var2 != null) {
            this.p0.a0(b85Var2);
        }
        this.a.j(new y6b(this, (byte) 13));
        rhc rhcVar = this.a.h3;
        rhcVar.r = false;
        rhcVar.O(false);
        dzc dzcVar2 = new dzc(this);
        this.y0 = dzcVar2;
        dzcVar2.b(this.a);
        a1();
        this.L0.i();
        this.simpleActionBar.post(new nxc(this, (byte) 15));
        this.a.post(new nxc(this, (byte) 16));
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        k1d k1dVar;
        if ((view instanceof y0d) && (k1dVar = this.p0) != null) {
            k1dVar.T((y0d) view);
            return true;
        }
        return false;
    }

    public final void d1(float f) {
        int themedColor = getThemedColor(jwb.G6);
        this.B0.setTextColor(am.e2(f, -1, themedColor));
        io ioVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = vo2.f(fArr[8], z0d.p(-7868417, 0, fArr), z0d.p(-7868417, 3, fArr));
        }
        ioVar.setTextColor(am.e2(f, i, vo2.o(themedColor, 143)));
        rzc rzcVar = this.D0;
        if (rzcVar != null) {
            rzcVar.y = am.e2(f, -1, getThemedColor(jwb.Di));
        }
        yyc yycVar = this.E0;
        if (yycVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = vo2.f(fArr2[8], z0d.p(-9577217, 0, fArr2), z0d.p(-9577217, 3, fArr2));
            }
            yycVar.a = vo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        rhc rhcVar;
        if (i2 == this.currentAccount) {
            if (i == ru7.e4 && this.B0 != null) {
                a1();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == ru7.B3) {
                n1();
            } else if (i == ru7.g4) {
                l1();
            } else if (i == ru7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        ya yaVar2 = this.a;
                        if (yaVar2 != null && (rhcVar = yaVar2.h3) != null) {
                            rhcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc((byte) 0), new p7b(this, (byte) 12));
            } else if (i == ru7.f4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (yaVar = this.a) != null && yaVar.h3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.L0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    g1(true);
                }
            }
        }
    }

    public final void e1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = z0d.j(getThemedColor(jwb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(jwb.Di);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = z0d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = vo2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = z0d.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (z0d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (vo2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(jwb.Hi);
                }
                l61[] l61VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    l61 l61Var = l61VarArr[i4];
                    l61Var.setColor(themedColor);
                    l61Var.setTextColor(i3);
                }
            }
        }
    }

    public final void f1() {
        ya yaVar = this.a;
        if (yaVar != null && this.e != null) {
            float b = yaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void g1(boolean z) {
        boolean U0 = U0();
        ya yaVar = this.a;
        whc[] whcVarArr = this.z0;
        if (yaVar != null && this.w0 != U0) {
            this.w0 = U0;
            yaVar.G0();
            for (whc whcVar : whcVarArr) {
                if (whcVar != null) {
                    whcVar.G0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new nxc(this, (byte) 16));
        }
        if (!U0) {
            for (whc whcVar2 : whcVarArr) {
                if (whcVar2 != null) {
                    h1(whcVar2, z);
                }
            }
            dyc dycVar = this.t0;
            if (dycVar != null) {
                dycVar.post(new nxc(this, (byte) 8));
                this.t0.post(new nxc(this, (byte) 9));
            }
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        whc whcVar = this.z0[i];
        if (whcVar != null) {
            ya yaVar = this.a;
            if (yaVar != null) {
                i2 = yaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = am.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            ya yaVar2 = this.a;
            if (yaVar2 != null) {
                i4 = yaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = am.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (whcVar.getPaddingTop() != i7 || whcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = whcVar.canScrollVertically(-1);
                if (i == 1) {
                    whcVar.setPadding(am.M(9.0f), i7, am.M(9.0f), i8);
                } else {
                    whcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    whcVar.g3.g1(0, 0);
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        float f;
        long j;
        r63 r63Var;
        am.r(this.T0);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.R0 == f) {
            return;
        }
        this.R0 = f;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        if (z) {
            j = 260;
        } else {
            j = 120;
        }
        ofFloat.setDuration(j);
        ValueAnimator valueAnimator2 = this.S0;
        if (z) {
            r63Var = new r63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            r63Var = new r63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(r63Var);
        this.S0.addUpdateListener(new qxc(this, (byte) 1));
        this.S0.addListener(new ivc(this, (byte) 2));
        this.S0.start();
    }

    public final void j1() {
        View view;
        boolean z;
        int i;
        dyc dycVar;
        if (this.n0 != null) {
            boolean w0 = w0();
            if (this.v0 != w0 && (dycVar = this.t0) != null) {
                this.v0 = w0;
                dycVar.invalidate();
            }
            if (u0()) {
                view = (View) this.t0.getParent();
            } else {
                view = null;
            }
            int i2 = 0;
            if (view != null && (this.r0 > 0.0f || this.s0 != null)) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.n0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            View view2 = (View) this.a.getParent();
            qta qtaVar = this.simpleActionBar;
            if (qtaVar != null) {
                i2 = qtaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + am.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + am.M(2.0f);
                float M = (am.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            n0(this.S);
            n0(this.H0);
            n0(this.i0);
            View view3 = this.P0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.P0.getLayoutParams().height = i2;
                this.P0.requestLayout();
            }
        }
    }

    public final void k0() {
        qta qtaVar;
        if (this.F != null && (qtaVar = this.simpleActionBar) != null && (qtaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                am.E2(this.F);
                this.simpleActionBar.addView(this.F, b1f.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new nxc(this, (byte) 16));
        }
    }

    public final void k1() {
        y1d y1dVar = this.o0;
        if (y1dVar != null && this.x0 != null && y1dVar.x != 0.0f) {
            y1dVar.x = 0.0f;
            y1dVar.c.setVisibility(8);
            y1dVar.invalidate();
        }
    }

    public final void l1() {
        ya yaVar;
        rhc rhcVar;
        h3d h3dVar;
        s85 c = s85.c(this.currentAccount);
        boolean V0 = V0();
        if (V0 && (h3dVar = this.c0) != null) {
            h3dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        n1();
        if (V0 != this.d0 && (yaVar = this.a) != null && (rhcVar = yaVar.h3) != null) {
            rhcVar.O(true);
        }
    }

    public final FrameLayout m0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(am.M(16.0f), am.M(14.0f), am.M(16.0f), am.M(14.0f));
        int i = jwb.i6;
        pg0 f0 = jwb.f0(getThemedColor(i), 2, -1);
        dxb M = hxb.M(i);
        ewb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        hxb.j(frameLayout, f0, null, M, resourceProvider);
        hxb.X(textView, jwb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setGravity(19);
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        hxb.s(imageView, jwb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, b1f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new kn3(runnable, (byte) 11));
        textView.setDuplicateParentStateEnabled(true);
        n7f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, b1f.o(-1, -2));
        return frameLayout;
    }

    public final void m1() {
        s85 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        nxc nxcVar = this.e0;
        am.r(nxcVar);
        if (this.b0 != null && (b = (c = s85.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            wo2 wo2Var = new wo2(2131231964, 0);
            wo2Var.d = false;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new pr4(jwb.Di, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = jh6.V(null, null, 2131742507, spannableStringBuilder, s85.a(k));
            } else {
                V = jh6.V(null, null, 2131742506, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                am.g3(nxcVar, 1000L);
            }
        }
    }

    public final void n0(ViewGroup viewGroup) {
        float f;
        if (viewGroup != null) {
            float f2 = 0.0f;
            ViewGroup viewGroup2 = viewGroup;
            while (true) {
                if (viewGroup2 == 0) {
                    break;
                } else if (viewGroup2 != this.a) {
                    f2 += viewGroup2.getY();
                    if (viewGroup2.getParent() instanceof View) {
                        viewGroup2 = (View) viewGroup2.getParent();
                    } else {
                        viewGroup2 = 0;
                    }
                } else if (viewGroup.getHeight() > 0) {
                    f = Utilities.l(((f2 + viewGroup.getHeight()) - this.a.getPaddingTop()) / viewGroup.getHeight());
                }
            }
            f = 1.0f;
            if (viewGroup.getAlpha() != f) {
                viewGroup.setAlpha(f);
            }
        }
    }

    public final void n1() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        if (this.T == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        boolean z5 = false;
        if (this.T.isAttachedToWindow() && this.T.isLaidOut()) {
            z = true;
        } else {
            z = false;
        }
        syc sycVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        sycVar.j(frameLayout, z2, z);
        if (TextUtils.isEmpty(D.y())) {
            j = 0;
        } else {
            ArrayList arrayList = D.J;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f85 f85Var = (f85) obj;
                if (!f85Var.e) {
                    long j2 = f85Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        if (j > 500000000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            this.X.setText(r0(2131742631, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = o5b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(r0(2131742669, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        m1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        i79 i79Var = this.V0;
        if (i79Var != null) {
            if (z) {
                i79Var.e();
            }
            return false;
        }
        y1d y1dVar = this.o0;
        if (y1dVar != null && y1dVar.E) {
            if (z) {
                y1dVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        dzc dzcVar = this.y0;
        if (dzcVar != null) {
            dzcVar.c();
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.G0();
        }
        whc s0 = s0();
        if (s0 != null) {
            s0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (jzc.k0.compareAndSet(false, true)) {
            jzc.l0.postRunnable(new gh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ru7.e4);
        getNotificationCenter().b(this, ru7.B3);
        getNotificationCenter().b(this, ru7.f4);
        getNotificationCenter().b(this, ru7.g4);
        getNotificationCenter().b(this, ru7.s0);
        c D = c.D(this.currentAccount);
        b85 B = D.B();
        this.M0 = B;
        nxc nxcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(nxcVar)) {
            arrayList.add(nxcVar);
        }
        t23 t23Var = this.c1;
        if (t23Var != null) {
            t23Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new t23(D, i, (byte) 14);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc((byte) 0), new p7b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        i79 i79Var = this.V0;
        if (i79Var != null) {
            i79Var.g();
            am.E2(this.V0);
            this.V0 = null;
        }
        am.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        k1d k1dVar = this.p0;
        if (k1dVar != null) {
            k1dVar.p();
        }
        vyc vycVar = this.e;
        if (vycVar != null) {
            vycVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        b85 b85Var = this.M0;
        if (b85Var != null) {
            b85Var.d.remove(this.O0);
        }
        Y0();
        dzc dzcVar = this.y0;
        if (dzcVar != null) {
            dzcVar.b(null);
        }
        getNotificationCenter().n(this, ru7.e4);
        getNotificationCenter().n(this, ru7.B3);
        getNotificationCenter().n(this, ru7.f4);
        getNotificationCenter().n(this, ru7.g4);
        getNotificationCenter().n(this, ru7.s0);
        am.r(this.e0);
        am.E2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        t23 t23Var = this.c1;
        if (t23Var != null) {
            t23Var.run();
            this.c1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            i1(0);
            i1(1);
            this.t0.requestLayout();
        }
        hc6 hc6Var = this.f0;
        if (hc6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hc6Var.getLayoutParams();
            layoutParams.bottomMargin = am.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        i79 i79Var = this.V0;
        if (i79Var != null) {
            i79Var.g();
            am.E2(this.V0);
            this.V0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                R0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = am.V2(jh6.M0(2131746161, null));
            alertDialog$Builder.j(jh6.M0(2131746958, null), new oxc(this));
            alertDialog$Builder.g(jh6.M0(2131751731, null), null);
            int i2 = jwb.L5;
            alertDialog$Builder.l(2131624120, 72, jwb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.post(new nxc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        a1();
        if (this.a != null) {
            g1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                d1(this.F0);
            }
            vyc vycVar = this.e;
            if (vycVar != null && this.J0 != null && this.K0 != null) {
                e1(vycVar.getStickerStyle());
            }
            hc6 hc6Var = this.f0;
            if (hc6Var != null) {
                hc6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            syc sycVar = this.T;
            if (sycVar != null) {
                sycVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null && qtaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(am.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, b1f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        qta qtaVar2 = this.simpleActionBar;
        if (qtaVar2 != null) {
            qtaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(am.M(20.0f));
        }
        getBaseSimpleGlass().p = new ic0(this, (byte) 13);
    }

    public final CharSequence r0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        wo2 wo2Var = new wo2(2131231964, 0);
        wo2Var.d = false;
        spannableStringBuilder.setSpan(wo2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new pr4(jwb.Di, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return jh6.V(null, null, i, spannableStringBuilder);
    }

    public final whc s0() {
        View currentView;
        if (u0()) {
            rs1 rs1Var = this.x0;
            if (rs1Var == null) {
                currentView = null;
            } else {
                currentView = rs1Var.getCurrentView();
            }
            if (currentView instanceof whc) {
                return (whc) currentView;
            }
        }
        return null;
    }

    public final boolean u0() {
        dyc dycVar;
        if (!this.w0 && (dycVar = this.t0) != null && dycVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            ya yaVar = this.a;
            if (parent == yaVar.g3.m(yaVar.h3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean v0() {
        View m;
        ya yaVar = this.a;
        if (yaVar != null && (m = yaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean w0() {
        dyc dycVar = this.t0;
        if (dycVar != null && this.a != null && (dycVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void z0(Context context, xta xtaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final uz5 L = uz5.L(this, view);
        L.d0(0.0f, -am.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        uz5 M = L.M();
        M.b(2131231246, jh6.M0(2131742762, null), new vo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        p0b p0bVar = new p0b(this, linearLayout, D, L, (byte) 29);
        M.r(scrollView, b1f.o(-1, 350));
        L.b(2131232851, jh6.M0(2131742718, null), new ezb(p0bVar, L, M, (byte) 26), false);
        c8 B = L.B();
        z63 z63Var = D.h;
        String i = z63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131748506, null));
            spannableStringBuilder.setSpan(new sg6(am.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (z63Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final uxc uxcVar = new uxc(D, new boolean[]{z}, B, p0bVar, (byte) 0);
        this.Y0.add(uxcVar);
        p0bVar.run();
        L.b(2131232869, jh6.M0(2131747315, null), new Runnable(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        return;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new thc());
                        return;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232862, jh6.M0(2131742649, null), new Runnable(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        return;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new thc());
                        return;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232842, jh6.M0(2131742726, null), new Runnable(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        return;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new thc());
                        return;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232855, jh6.M0(2131742437, null), new Runnable(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        return;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new thc());
                        return;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        zta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(am.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                qta qtaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                zta menuOverlay = qtaVar.getMenuOverlay();
                if (menuOverlay != null && xtaVar.getParent() == qtaVar.d) {
                    menuOverlay.f(qtaVar, xtaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ky0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final hzc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            uxc uxcVar2 = uxcVar;
                            hzc hzcVar = this.b;
                            switch (b) {
                                case 0:
                                    hzcVar.Y0.remove(uxcVar2);
                                    return;
                                default:
                                    hzcVar.Y0.remove(uxcVar2);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final hzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                uxc uxcVar2 = uxcVar;
                hzc hzcVar = this.b;
                switch (b) {
                    case 0:
                        hzcVar.Y0.remove(uxcVar2);
                        return;
                    default:
                        hzcVar.Y0.remove(uxcVar2);
                        return;
                }
            }
        };
        L.c0();
    }
}
