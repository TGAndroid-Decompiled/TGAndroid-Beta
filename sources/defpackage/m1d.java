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
public final class m1d extends xjc implements qv7 {
    public static Typeface d1;
    public LinearLayout A0;
    public jo B0;
    public jo C0;
    public w1d D0;
    public View E;
    public d1d E0;
    public q4b F;
    public float F0;
    public boolean G;
    public float G0;
    public uyb H0;
    public float I0;
    public o61 J0;
    public o61 K0;
    public b L0;
    public w85 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public j0d S;
    public ValueAnimator S0;
    public x0d T;
    public FrameLayout U;
    public lva U0;
    public TextView V;
    public p89 V0;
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
    public o5d c0;
    public f33 c1;
    public boolean d0;
    public a1d e;
    public y0d f;
    public id6 f0;
    public y0d g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public gtc m0;
    public b1d n;
    public FrameLayout n0;
    public g4d o0;
    public r3d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public j0d t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public rs1 x0;
    public FrameLayout y;
    public i1d y0;
    public final dua w = new dua(this, (byte) 16);
    public final hw3 x = new hw3(this, (byte) 3);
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
    public final tzc e0 = new tzc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final akc[] z0 = new akc[2];
    public final tzc O0 = new tzc(this, (byte) 6);
    public final tzc T0 = new tzc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void M0(Context context, int i, TL_wallet.walletTransaction wallettransaction, xmc xmcVar, vmc vmcVar, byte[] bArr, ki2 ki2Var, cyb cybVar) {
        TL_wallet.nftItem nftitem;
        String str;
        as7[] as7VarArr;
        View[] viewArr;
        vmc vmcVar2;
        LinearLayout l0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                v4b v4bVar = new v4b(context, i, 0L, cybVar, null);
                v4bVar.d3 = wallettransaction;
                z18 c = z18.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                v4bVar.W1.setStatusPill(str);
                v4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                v4bVar.show();
                return;
            }
        }
        boolean z = true;
        as7[] as7VarArr2 = new as7[1];
        View[] viewArr2 = new View[1];
        b H = c.D(i).H();
        ArrayList arrayList = new ArrayList(H.c);
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (arrayList.get(i2) == wallettransaction || c.A0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (xmcVar == null && ki2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232755).getPadding(rect);
            viewArr = viewArr2;
            ?? m0dVar = new m0d(context, cybVar, arrayList, H, i, rect, viewArr);
            m0dVar.setPosition(i2);
            as7VarArr = as7VarArr2;
            m0dVar.setAdapter(new n0d(arrayList, context, cybVar, rect, i, as7VarArr2));
            vmcVar2 = vmcVar;
            l0 = m0dVar;
        } else {
            as7VarArr = as7VarArr2;
            viewArr = viewArr2;
            vmcVar2 = vmcVar;
            l0 = l0(context, i, wallettransaction, xmcVar, vmcVar, bArr, ki2Var, cybVar, as7VarArr, false);
        }
        as7[] as7VarArr3 = as7VarArr;
        o0d o0dVar = new o0d(context, l0, cybVar, l0, viewArr, context);
        as7VarArr3[0] = o0dVar;
        if ((l0 instanceof htc) && vmcVar2 != null) {
            o0dVar.n(new kwc(vmcVar2, wallettransaction, (byte) 8));
        }
        as7 as7Var = as7VarArr3[0];
        if (xmcVar == null) {
            z = false;
        }
        as7Var.r0(z);
        as7 as7Var2 = as7VarArr3[0];
        as7Var2.R0 = false;
        as7Var2.show();
    }

    public static void O0(Context context, cyb cybVar) {
        vy0 g = ss9.g(1, cybVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(16.0f);
        int i = gyb.b5;
        Drawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        frameLayout.setBackground(Y);
        izb.j(frameLayout, Y, M2, null, cybVar);
        frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, l3f.c(-2.0f, -1));
        linearLayout.addView(new t2d(160, context, false), l3f.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131742649, null));
        izb.X(textView, gyb.d5, cybVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = ft8.m(linearLayout, textView, l3f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(ki6.M0(2131742648, null));
        int i2 = gyb.t6;
        izb.X(m, i2, cybVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(m, l3f.t(-1, -2, 1, 0, 0, 0, 24));
        f1d f1dVar = new f1d(context, cybVar);
        f1dVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        f1dVar.a(2131232865, ki6.M0(2131742552, null), ki6.M0(2131742551, null));
        linearLayout.addView(f1dVar, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        f1d f1dVar2 = new f1d(context, cybVar);
        f1dVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        f1dVar2.a(2131232863, ki6.M0(2131742620, null), ki6.M0(2131742619, null));
        linearLayout.addView(f1dVar2, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        f1d f1dVar3 = new f1d(context, cybVar);
        f1dVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        f1dVar3.a(2131232867, ki6.M0(2131742735, null), ki6.M0(2131742734, null));
        linearLayout.addView(f1dVar3, l3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        o61 i3 = n4c.i(24, cybVar, context, true);
        i3.setText(ki6.M0(2131742653, null));
        linearLayout.addView(i3, l3f.t(-1, 48, 1, 0, 0, 0, 0));
        v9f.b(i3, 0.02f, 1.1f);
        id6 id6Var = new id6(context, null);
        izb.X(id6Var, i2, cybVar);
        id6Var.setTextSize(1, 13.0f);
        id6Var.setGravity(17);
        id6Var.setText(Z0(ki6.M0(2131742477, null), gyb.Rc, cybVar, new jh1(context, (byte) 26)));
        linearLayout.addView(id6Var, l3f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.N = frameLayout;
        vy0[] vy0VarArr = {g};
        vy0VarArr[0].n0(true);
        vy0VarArr[0].G();
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 8));
        vy0VarArr[0].show();
    }

    public static void P0(int i, cyb cybVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            Q0(context, i, y, true, null, cybVar);
        }
    }

    public static void Q0(Context context, final int i, String str, final boolean z, final xa8 xa8Var, final cyb cybVar) {
        int i2;
        final vy0 vy0Var = new vy0(1, cybVar, context, false);
        vy0Var.o0(-12207881);
        vy0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new l1d());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, l3f.f(-2.0f, -1, 55, bm.M(12.0f), bm.M(30.0f), bm.M(12.0f), bm.M(12.0f) + bm.n));
        k1d k1dVar = new k1d(context, str);
        if (!z) {
            k1dVar.b.setText(ki6.M0(2131746142, null));
        }
        linearLayout.addView(k1dVar, l3f.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131742574, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(textView, l3f.t(-1, -2, 1, 24, 0, 24, 20));
        final o61 o61Var = new o61(null, context, true);
        o61Var.setRoundRadius(24);
        o61Var.setColor(-1);
        o61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new ip2(2131232843, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131742733, null));
        } else {
            ip2 ip2Var = new ip2(2131231965, 0);
            ip2Var.c(bm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131742550, null));
        }
        o61Var.setText(spannableStringBuilder);
        linearLayout.addView(o61Var, l3f.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (xa8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o61Var.setVisibility(i2);
        }
        View k = jo4.k(context, 2131231275);
        k.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        k.setContentDescription(ki6.M0(2131752000, null));
        v9f.a(k);
        frameLayout.addView(k, l3f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        vy0Var.N = frameLayout;
        vy0Var.w = true;
        vy0Var.t0 = false;
        vy0Var.u0 = false;
        vy0Var.H(-12207881);
        k.setOnClickListener(new lh(vy0Var, (byte) 7));
        k1dVar.f = new ix2(str, (byte) 8);
        vy0Var.show();
        vy0Var.t0(-12207881);
        bm.r3(vy0Var, -12207881, false, null);
        bm.l3(vy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && vy0Var.getWindow() != null) {
            vy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        o61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                vy0 vy0Var2 = vy0Var;
                if (!z2) {
                    vy0Var2.dismiss();
                    xa8Var.run();
                    return;
                }
                o61 o61Var2 = o61Var;
                if (o61Var2.R) {
                    return;
                }
                o61Var2.setLoading(true);
                b0d b0dVar = new b0d(o61Var2, vy0Var2, cybVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.E0(new o2c(i3, b0dVar, D, (byte) 4));
            }
        });
    }

    public static SpannableStringBuilder Z0(String str, int i, cyb cybVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new th1(i, cybVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void h1(akc akcVar, boolean z) {
        boolean canScrollVertically = akcVar.canScrollVertically(-1);
        akcVar.h3.O(z);
        akcVar.d0();
        if (!canScrollVertically) {
            akcVar.g3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout l0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.xmc r40, defpackage.vmc r41, byte[] r42, defpackage.ki2 r43, defpackage.cyb r44, defpackage.as7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1d.l0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, xmc, vmc, byte[], ki2, cyb, as7[], boolean):android.widget.LinearLayout");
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
            return ki6.M0(2131742444, null);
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

    public static SpannableStringBuilder q0(int i, long j, cyb cybVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        ip2 ip2Var = new ip2(2131232854, 2);
        ip2Var.d = false;
        ip2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new fs4(gyb.t6, cybVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface t0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                al.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface q1 = bm.q1("fonts/rmono.ttf");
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
        TL_wallet.walletStakingInfo b = o95.c(this.currentAccount).b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1d.C0():void");
    }

    public final void D0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void F0() {
        c D = c.D(this.currentAccount);
        o61 o61Var = this.K0;
        if (o61Var.R) {
            return;
        }
        o61Var.setLoading(true);
        D.E0(new pb1((Object) D, (Object) new wo9(this, D, (byte) 24), false, false, (byte) 3));
    }

    public final void G0(String str, c cVar, v06 v06Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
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
        textView.setPadding(0, 0, bm.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new wx4(cVar, currencyrate, v06Var, (byte) 28));
        linearLayout.addView(c8Var, l3f.o(200, -2));
    }

    public final void H0(LinearLayout linearLayout, c cVar, v06 v06Var) {
        TL_wallet.currencyRate currencyrate;
        m1d m1dVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                ro4 ro4Var = new ro4(getParentActivity(), getResourceProvider());
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(31);
                linearLayout2.addView(ro4Var, l3f.o(200, -2));
            }
            return;
        }
        n73 n73Var = cVar2.h;
        n73Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = n73Var.f();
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
            currencyrate2 = n73.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(n73Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    n73.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            n73.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            n73.a(linkedHashSet, oj7.s1(n73Var.a).n4.b0.f);
            n73.c(linkedHashSet, ki6.D0().y);
            n73.c(linkedHashSet, ki6.D0().z);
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
                G0(g, cVar2, v06Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            m1dVar = this;
            linearLayout2.addView(new l8(getParentActivity(), m1dVar.resourceProvider), l3f.o(-1, 8));
        } else {
            m1dVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                m1dVar.G0(g, cVar, v06Var, linearLayout2, currencyrate8);
            }
            i5++;
            m1dVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void I0(String str) {
        Uri o1 = o1(str);
        String p1 = p1(o1);
        if (p1 != null) {
            int i = this.currentAccount;
            oj7.s1(i).a2().a(p1, null, new sr0(i, new xzc(this, (byte) 4), (byte) 7));
        } else if ((getParentActivity() instanceof LaunchActivity) && new xc6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(o1)) {
        } else {
            bm.f3(new tzc(this, (byte) 17));
        }
    }

    public final void J0() {
        b bVar;
        akc akcVar = this.z0[0];
        if (akcVar != null && akcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && akcVar.g3.M0() >= akcVar.h3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence K0(int i) {
        jo joVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                joVar = this.B0;
                f = 100.0f;
            } else {
                joVar = this.C0;
                f = 50.0f;
            }
            th6 th6Var = new th6(bm.M(f), joVar);
            th6Var.a(gyb.p1(0.45f, -1), gyb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(th6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void L0(boolean z) {
        if (o95.c(this.currentAccount).f()) {
            zu2.u(null, 2131742484, m41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new n5d(z));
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
            v4b v4bVar = new v4b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            v4bVar.a3 = nftitem;
            if (this.p0 != null) {
                v4bVar.b3 = new v0d(this, tL_starGiftUnique, nftitem);
                v4bVar.c3 = new w0d(this, nftitem);
            }
            v4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(v4bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        cyb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = gyb.U6;
            int u0 = gyb.u0(i6, resourceProvider);
            int i7 = gyb.A6;
            gyb.u0(i7, resourceProvider);
            vy0 vy0Var = new vy0(1, resourceProvider, (Context) parentActivity, false);
            vy0Var.a0 = i6;
            vy0Var.o0(u0);
            vy0Var.H(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(bm.M(12.0f), bm.M(28.0f), bm.M(12.0f), bm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(12.0f));
            mf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232871).mutate();
            int i8 = gyb.t6;
            izb.x(mf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            vt5 c = bo2.c(nftitem, false);
            if (c != null) {
                mf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                mf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(mf0Var, l3f.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = ki6.M0(2131742729, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            zu2.s(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, l3f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            izb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, l3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, l3f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = bm.M(16.0f);
                int i11 = gyb.X5;
                int u02 = gyb.u0(i11, resourceProvider);
                int i12 = gyb.c6;
                int u03 = gyb.u0(i12, resourceProvider);
                zv9 g0 = gyb.g0(M, M, M, M, u02, u03, u03);
                ezb M2 = izb.M(i11);
                ezb M3 = izb.M(i12);
                linearLayout3.setBackground(g0);
                izb.j(linearLayout3, g0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742452;
                } else {
                    i2 = 2131742556;
                }
                String M0 = ki6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232884;
                } else {
                    i3 = 2131232875;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = gyb.A6;
                izb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, l3f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                zu2.s(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, l3f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, l3f.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                ptb ptbVar = new ptb(parentActivity, resourceProvider);
                int M4 = bm.M(10.0f);
                int i14 = gyb.X5;
                ShapeDrawable Y = gyb.Y(M4, gyb.u0(i14, resourceProvider));
                ezb M5 = izb.M(i14);
                ptbVar.setBackground(Y);
                izb.j(ptbVar, Y, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    ptbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(ptbVar, l3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            o61 o61Var = new o61(resourceProvider, parentActivity, true);
            o61Var.setRoundRadius(24);
            o61Var.setText(ki6.M0(2131742615, null));
            linearLayout.addView(o61Var, l3f.o(-1, 48));
            vy0Var.N = scrollView;
            vy0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new msb(vy0Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new pra(parentActivity, (byte) 28));
            o61Var.setOnClickListener(new pra(vy0Var, (byte) 29));
            vy0Var.show();
            vy0Var.H(u0);
            bm.r3(vy0Var, u0, false, null);
        }
    }

    public final void R0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = p89.k(this, this.U0, new vb((byte) 14), new xzc(this, (byte) 3), new tzc(this, (byte) 14));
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
                this.x0.m(false);
            }
            if (z2 && this.r0 != f) {
                this.n0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
                this.s0 = ofFloat;
                ofFloat.setDuration(250L);
                this.s0.setInterpolator(f73.h);
                this.s0.addUpdateListener(new wzc(this, (byte) 0));
                this.s0.addListener(new v7(this, f, (byte) 8));
                this.s0.start();
            } else {
                T0(f);
                this.x0.m(false);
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
        int round = Math.round(bm.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = o95.c(this.currentAccount).b();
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
            g4d g4dVar = this.o0;
            if (g4dVar != null) {
                g4dVar.a();
            }
            if (this.R0 <= 0.0f && v0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.H0();
                if (top < 0) {
                    this.a.B0(0, top, f73.h);
                    return;
                }
                return;
            }
            this.a.H0();
            j0(true);
            tzc tzcVar = this.T0;
            bm.r(tzcVar);
            if (j > 0) {
                bm.g3(tzcVar, j + 260);
            }
        }
    }

    public final void X0() {
        this.N0 = false;
        g4d g4dVar = this.o0;
        if (g4dVar != null) {
            g4dVar.b(false);
        }
        this.k0 = 0;
        rs1 rs1Var = this.x0;
        if (rs1Var != null) {
            rs1Var.setPosition(0);
        }
    }

    public final void Y0() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            a1dVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        n1();
        arrayList.add(kic.m(this.S));
        this.h = arrayList.size();
        y0d y0dVar = this.f;
        kic kicVar = new kic(-4);
        kicVar.c = y0dVar;
        kicVar.A = -1;
        kicVar.e = true;
        arrayList.add(kicVar);
        arrayList.add(kic.m(this.H0));
        if (this.c0 != null && V0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            o95 c = o95.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(kic.m(this.c0));
        }
        boolean U0 = U0();
        this.w0 = U0;
        if (U0) {
            String M0 = ki6.M0(2131742552, null);
            String M02 = ki6.M0(2131742551, null);
            int i = e1d.b;
            kic M = kic.M(e1d.class);
            M.k = 2131232865;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = ki6.M0(2131742620, null);
            String M04 = ki6.M0(2131742619, null);
            kic M2 = kic.M(e1d.class);
            M2.k = 2131232863;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = ki6.M0(2131742735, null);
            String M06 = ki6.M0(2131742734, null);
            kic M3 = kic.M(e1d.class);
            M3.k = 2131232867;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(kic.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(kic.k(this.i0));
            }
            arrayList.add(kic.r(this.t0, true));
        }
        id6 id6Var = this.f0;
        if (id6Var != null) {
            this.h0 = false;
            id6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void a1() {
        boolean z;
        c D = c.D(this.currentAccount);
        n1();
        o61 o61Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        o61Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(K0(0));
            this.C0.setText(K0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            a1d a1dVar = this.e;
            a1dVar.getClass();
            w1d w1dVar = new w1d(a1dVar);
            this.D0 = w1dVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(w1dVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) y1d.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749254, null));
        d1d d1dVar = this.E0;
        d1d d1dVar2 = d1dVar;
        if (d1dVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            d1dVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(d1dVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        jo joVar = this.C0;
        if (isEmpty) {
            joVar.setText(K0(1));
        } else {
            joVar.setText(q);
        }
        d1(this.F0);
        o95.c(this.currentAccount).g(false);
        l1();
        w85 w85Var = this.M0;
        if (w85Var != null && !w85Var.h && !w85Var.i && w85Var.m == null) {
            w85Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(o0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence b0() {
        return ki6.M0(2131742474, null);
    }

    public final void b1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            a1d a1dVar = this.e;
            q4b q4bVar = this.F;
            Matrix matrix = this.I;
            if (a1dVar.g(q4bVar, matrix)) {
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
                q4b q4bVar2 = this.F;
                int[] iArr = this.P;
                q4bVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float i4 = ds1.i(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i5 = 0; i5 < 4; i5++) {
                    int i6 = i5 << 1;
                    float U1 = bm.U1(fArr2[i6], (fArr[i6] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i6] = U1;
                    int i7 = i6 + 1;
                    fArr3[i7] = bm.U1(fArr2[i7], (fArr[i7] * 0.7826087f) + i4, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                a1d a1dVar2 = this.e;
                Matrix matrix4 = a1dVar2.c;
                Matrix matrix5 = a1dVar2.e;
                Matrix matrix6 = a1dVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!a1dVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        a1dVar2.n = true;
                        a1dVar2.O.invalidate();
                    }
                }
                float U12 = bm.U1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(U12);
                this.C0.setScaleY(U12);
            }
        }
    }

    @Override
    public final void c0(kic kicVar, View view) {
        w85 w85Var;
        Object obj = kicVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            N0((TL_wallet.nftItem) obj);
        } else if (kicVar.d == -10001 && (w85Var = this.M0) != null) {
            w85Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            M0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) kicVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void c1() {
        q4b q4bVar;
        float i;
        boolean z;
        float f;
        a1d a1dVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        a1d a1dVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (q4bVar = this.F) != null && this.simpleActionBar != null) {
            q4bVar.bringToFront();
            View m = this.a.g3.m(this.h);
            za zaVar = this.a;
            if (m == null) {
                if (zaVar.g3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((zaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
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
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + bm.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float U1 = bm.U1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(a1dVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(U1);
            this.e.setScaleY(U1);
            this.e.setAlpha(1.0f - Utilities.l(bm.A1(i, 0.75f, 1.0f)));
            a1d a1dVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            a1dVar3.setVisibility(i2);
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
                float M = bm.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = jo4.A(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        bm.r(this.T0);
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
                    width = bm.U1(width, width2, l);
                    f6 = bm.U1(f6, y, l);
                    f4 = bm.U1(f4, 1.0f, l);
                    f3 = bm.U1(f3, 1.0f, l);
                }
                this.e.setPivotX(a1dVar2.getWidth() * 0.5f);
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
                bm.E2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    b1();
                } else {
                    a1d a1dVar4 = this.e;
                    a1dVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = a1dVar4.N;
                    bm.E2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    v1d v1dVar = a1dVar4.P;
                    v1dVar.setScaleX(1.0f);
                    v1dVar.setScaleY(1.0f);
                    a1dVar4.F.addView(linearLayout2, a1dVar4.Q);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-bm.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        r3d r3dVar = this.p0;
        if ((r3dVar == null || !r3dVar.q0) && super.canBeginSlide()) {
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
        i1d i1dVar = this.y0;
        if (i1dVar != null) {
            i1dVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        akc[] akcVarArr = this.z0;
        akcVarArr[0] = null;
        akcVarArr[1] = null;
        w85 w85Var = this.M0;
        if (w85Var != null && !w85Var.a.isEmpty()) {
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
        r3d r3dVar = this.p0;
        if (r3dVar != null) {
            r3dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        oj6 oj6Var = new oj6(this, context);
        oj6Var.addView(createView, l3f.c(-1.0f, -1));
        this.fragmentView = oj6Var;
        izb.h(gyb.U6, getResourceProvider(), oj6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        kva D = this.simpleActionBar.D();
        lva a = D.a(2, 2131232704);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m1d m1dVar = this.b;
                switch (b) {
                    case 0:
                        m1dVar.R0();
                        return;
                    case 1:
                        m1dVar.presentFragment(new xhc(6, null));
                        return;
                    case 2:
                        m1dVar.D0();
                        return;
                    case 3:
                        m1dVar.E0();
                        return;
                    default:
                        m1dVar.F0();
                        return;
                }
            }
        });
        lva a2 = D.a(1, 2131231250);
        a2.setOnClickListener(new wx4(this, context, a2, (byte) 27));
        j0d j0dVar = new j0d(this, context, (byte) 1);
        this.S = j0dVar;
        j0dVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(4.0f));
        x0d x0dVar = new x0d(this, context);
        this.T = x0dVar;
        x0dVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new tzc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(ki6.M0(2131742419, null));
        this.U = m0(this.V, new tzc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = m0(textView2, new tzc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = m0(textView3, new tzc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = m0(textView4, new tzc(this, (byte) 2));
        this.c0 = new o5d(context, getResourceProvider(), new tzc(this, (byte) 3), new tzc(this, (byte) 4));
        this.S.addView(this.T, l3f.c(-2.0f, -1));
        id6 id6Var = new id6(context, null);
        this.f0 = id6Var;
        this.h0 = false;
        id6Var.setAlpha(0.0f);
        id6 id6Var2 = this.f0;
        int i = gyb.t6;
        izb.X(id6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Z0(ki6.M0(2131742477, null), gyb.Rc, this.resourceProvider, new jh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, l3f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        y0d y0dVar = new y0d(this, context, (byte) 0);
        this.g0 = y0dVar;
        y0dVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = gyb.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = gyb.c6;
        zv9 W = gyb.W(themedColor, gyb.s(themedColor2, getThemedColor(i3)), 16, 16);
        ezb M = izb.M(i2);
        ezb p = izb.p(i2, i3);
        cyb resourceProvider = getResourceProvider();
        frameLayout.setBackground(W);
        izb.j(frameLayout, W, M, p, resourceProvider);
        this.i0.addView(this.j0, l3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = bm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232872);
        this.j0.addView(imageView, l3f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        izb.X(textView5, gyb.k7, this.resourceProvider);
        zu2.p(16.0f, 1, 2131742577, textView5, null);
        this.j0.addView(textView5, l3f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m1d m1dVar = this.b;
                switch (b) {
                    case 0:
                        m1dVar.R0();
                        return;
                    case 1:
                        m1dVar.presentFragment(new xhc(6, null));
                        return;
                    case 2:
                        m1dVar.D0();
                        return;
                    case 3:
                        m1dVar.E0();
                        return;
                    default:
                        m1dVar.F0();
                        return;
                }
            }
        });
        v9f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, l3f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, l3f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        q4b q4bVar = new q4b(this, context);
        this.F = q4bVar;
        q4bVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        a1d a1dVar = new a1d(this, context);
        this.e = a1dVar;
        a1dVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                m1d m1dVar = this.b;
                switch (b) {
                    case 0:
                        m1dVar.R0();
                        return;
                    case 1:
                        m1dVar.presentFragment(new xhc(6, null));
                        return;
                    case 2:
                        m1dVar.D0();
                        return;
                    case 3:
                        m1dVar.E0();
                        return;
                    default:
                        m1dVar.F0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        y0d y0dVar2 = new y0d(this, context, (byte) 1);
        this.f = y0dVar2;
        y0dVar2.setImportantForAccessibility(2);
        b1d b1dVar = new b1d(this, context);
        this.n = b1dVar;
        b1dVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, l3f.c(-2.0f, -1));
        oj6Var.addView(this.n, l3f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(wlc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        uyb uybVar = new uyb((byte) 22, context, this);
        this.H0 = uybVar;
        uybVar.setOrientation(0);
        this.H0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        o61Var.setRoundRadius(24);
        this.J0 = o61Var;
        o61Var.setText(ki6.M0(2131742757, null));
        this.H0.addView(this.J0, l3f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                m1d m1dVar = this.b;
                switch (b) {
                    case 0:
                        m1dVar.R0();
                        return;
                    case 1:
                        m1dVar.presentFragment(new xhc(6, null));
                        return;
                    case 2:
                        m1dVar.D0();
                        return;
                    case 3:
                        m1dVar.E0();
                        return;
                    default:
                        m1dVar.F0();
                        return;
                }
            }
        });
        o61 o61Var2 = new o61(this.resourceProvider, context, true);
        o61Var2.setRoundRadius(24);
        this.K0 = o61Var2;
        o61Var2.setText(ki6.M0(2131742555, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                m1d m1dVar = this.b;
                switch (b) {
                    case 0:
                        m1dVar.R0();
                        return;
                    case 1:
                        m1dVar.presentFragment(new xhc(6, null));
                        return;
                    case 2:
                        m1dVar.D0();
                        return;
                    case 3:
                        m1dVar.E0();
                        return;
                    default:
                        m1dVar.F0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, l3f.m(1.0f, 0, 48, 4, 0, 0));
        e1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        r3d r3dVar2 = new r3d(this, this.e, new ugc(this, oj6Var, (byte) 4), null);
        this.p0 = r3dVar2;
        oj6Var.addView(r3dVar2, l3f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new j0d(this, context, (byte) 0);
        rs1 rs1Var = new rs1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new ko0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        gtc l = this.x0.l(-2, true);
        this.m0 = l;
        l.i(i, gyb.A6, i, i3, i2);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        xm0 l2 = u4e.l(this.resourceProvider);
        gtc gtcVar = this.m0;
        rm0 c = baseSimpleGlass.c.c(gtcVar, null, false);
        c.q(l2);
        c.s(bm.M(20.0f));
        gtcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(bm.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        g4d g4dVar = new g4d(context, this.m0, this.resourceProvider, new xzc(this, (byte) 0), new xzc(this, (byte) 1), new xzc(this, (byte) 2));
        this.o0 = g4dVar;
        g4dVar.setClipChildren(false);
        g4d g4dVar2 = this.o0;
        rm0 c2 = baseSimpleGlass.c.c(g4dVar2, null, false);
        c2.q(l2);
        c2.s(bm.M(20.0f));
        g4dVar2.y = c2;
        g4dVar2.invalidate();
        this.n0.addView(this.o0, l3f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        k1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        r3d r3dVar3 = this.p0;
        if (r3dVar3 != null) {
            childCount = viewGroup.indexOfChild(r3dVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, l3f.e(-1, 40, 48));
        S0(this.l0);
        w85 w85Var2 = this.M0;
        if (w85Var2 != null) {
            this.p0.a0(w85Var2);
        }
        this.a.k(new r8b(this, (byte) 13));
        vjc vjcVar = this.a.h3;
        vjcVar.r = false;
        vjcVar.O(false);
        i1d i1dVar2 = new i1d(this);
        this.y0 = i1dVar2;
        i1dVar2.b(this.a);
        a1();
        this.L0.i();
        this.simpleActionBar.post(new tzc(this, (byte) 15));
        this.a.post(new tzc(this, (byte) 16));
        return this.fragmentView;
    }

    @Override
    public final boolean d0(kic kicVar, View view) {
        r3d r3dVar;
        if ((view instanceof f3d) && (r3dVar = this.p0) != null) {
            r3dVar.T((f3d) view);
            return true;
        }
        return false;
    }

    public final void d1(float f) {
        int themedColor = getThemedColor(gyb.A6);
        this.B0.setTextColor(bm.e2(f, -1, themedColor));
        jo joVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = hp2.f(fArr[8], g3d.p(-7868417, 0, fArr), g3d.p(-7868417, 3, fArr));
        }
        joVar.setTextColor(bm.e2(f, i, hp2.o(themedColor, 143)));
        w1d w1dVar = this.D0;
        if (w1dVar != null) {
            w1dVar.y = bm.e2(f, -1, getThemedColor(gyb.xi));
        }
        d1d d1dVar = this.E0;
        if (d1dVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = hp2.f(fArr2[8], g3d.p(-9577217, 0, fArr2), g3d.p(-9577217, 3, fArr2));
            }
            d1dVar.a = hp2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        vjc vjcVar;
        if (i2 == this.currentAccount) {
            if (i == uv7.e4 && this.B0 != null) {
                a1();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == uv7.B3) {
                n1();
            } else if (i == uv7.g4) {
                l1();
            } else if (i == uv7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (vjcVar = zaVar2.h3) != null) {
                            vjcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new i9b(this, (byte) 12));
            } else if (i == uv7.f4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (zaVar = this.a) != null && zaVar.h3 != null) {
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
            float f2 = g3d.j(getThemedColor(gyb.U6))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(gyb.xi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = g3d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = hp2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = g3d.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (g3d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (hp2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(gyb.Bi);
                }
                o61[] o61VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    o61 o61Var = o61VarArr[i4];
                    o61Var.setColor(themedColor);
                    o61Var.setTextColor(i3);
                }
            }
        }
    }

    public final void f1() {
        za zaVar = this.a;
        if (zaVar != null && this.e != null) {
            float b = zaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void g1(boolean z) {
        boolean U0 = U0();
        za zaVar = this.a;
        akc[] akcVarArr = this.z0;
        if (zaVar != null && this.w0 != U0) {
            this.w0 = U0;
            zaVar.H0();
            for (akc akcVar : akcVarArr) {
                if (akcVar != null) {
                    akcVar.H0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new tzc(this, (byte) 16));
        }
        if (!U0) {
            for (akc akcVar2 : akcVarArr) {
                if (akcVar2 != null) {
                    h1(akcVar2, z);
                }
            }
            j0d j0dVar = this.t0;
            if (j0dVar != null) {
                j0dVar.post(new tzc(this, (byte) 8));
                this.t0.post(new tzc(this, (byte) 9));
            }
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        akc akcVar = this.z0[i];
        if (akcVar != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                i2 = zaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = bm.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            za zaVar2 = this.a;
            if (zaVar2 != null) {
                i4 = zaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = bm.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (akcVar.getPaddingTop() != i7 || akcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = akcVar.canScrollVertically(-1);
                if (i == 1) {
                    akcVar.setPadding(bm.M(9.0f), i7, bm.M(9.0f), i8);
                } else {
                    akcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    akcVar.g3.g1(0, 0);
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
        f73 f73Var;
        bm.r(this.T0);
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
            f73Var = new f73(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            f73Var = new f73(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(f73Var);
        this.S0.addUpdateListener(new wzc(this, (byte) 1));
        this.S0.addListener(new exc(this, (byte) 4));
        this.S0.start();
    }

    public final void j1() {
        View view;
        boolean z;
        int i;
        j0d j0dVar;
        if (this.n0 != null) {
            boolean w0 = w0();
            if (this.v0 != w0 && (j0dVar = this.t0) != null) {
                this.v0 = w0;
                j0dVar.invalidate();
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
            eva evaVar = this.simpleActionBar;
            if (evaVar != null) {
                i2 = evaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + bm.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + bm.M(2.0f);
                float M = (bm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        eva evaVar;
        if (this.F != null && (evaVar = this.simpleActionBar) != null && (evaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                bm.E2(this.F);
                this.simpleActionBar.addView(this.F, l3f.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new tzc(this, (byte) 16));
        }
    }

    public final void k1() {
        g4d g4dVar = this.o0;
        if (g4dVar != null && this.x0 != null && g4dVar.x != 0.0f) {
            g4dVar.x = 0.0f;
            g4dVar.c.setVisibility(8);
            g4dVar.invalidate();
        }
    }

    public final void l1() {
        za zaVar;
        vjc vjcVar;
        o5d o5dVar;
        o95 c = o95.c(this.currentAccount);
        boolean V0 = V0();
        if (V0 && (o5dVar = this.c0) != null) {
            o5dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        n1();
        if (V0 != this.d0 && (zaVar = this.a) != null && (vjcVar = zaVar.h3) != null) {
            vjcVar.O(true);
        }
    }

    public final FrameLayout m0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(16.0f), bm.M(14.0f), bm.M(16.0f), bm.M(14.0f));
        int i = gyb.c6;
        zv9 c0 = gyb.c0(getThemedColor(i), 2, -1);
        ezb M = izb.M(i);
        cyb resourceProvider = getResourceProvider();
        frameLayout.setBackground(c0);
        izb.j(frameLayout, c0, null, M, resourceProvider);
        izb.X(textView, gyb.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, l3f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        izb.s(imageView, gyb.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, l3f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new xn3(runnable, (byte) 11));
        textView.setDuplicateParentStateEnabled(true);
        v9f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, l3f.o(-1, -2));
        return frameLayout;
    }

    public final void m1() {
        o95 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        tzc tzcVar = this.e0;
        bm.r(tzcVar);
        if (this.b0 != null && (b = (c = o95.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            ip2 ip2Var = new ip2(2131231964, 0);
            ip2Var.d = false;
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new fs4(gyb.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = ki6.V(null, null, 2131742487, spannableStringBuilder, o95.a(k));
            } else {
                V = ki6.V(null, null, 2131742486, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                bm.g3(tzcVar, 1000L);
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
        x0d x0dVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        x0dVar.j(frameLayout, z2, z);
        if (TextUtils.isEmpty(D.y())) {
            j = 0;
        } else {
            ArrayList arrayList = D.K;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a95 a95Var = (a95) obj;
                if (!a95Var.e) {
                    long j2 = a95Var.c;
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
            this.X.setText(r0(2131742614, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = g7b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(r0(2131742652, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = o95.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        m1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        p89 p89Var = this.V0;
        if (p89Var != null) {
            if (z) {
                p89Var.e();
            }
            return false;
        }
        g4d g4dVar = this.o0;
        if (g4dVar != null && g4dVar.E) {
            if (z) {
                g4dVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        i1d i1dVar = this.y0;
        if (i1dVar != null) {
            i1dVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H0();
        }
        akc s0 = s0();
        if (s0 != null) {
            s0.H0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (o1d.k0.compareAndSet(false, true)) {
            o1d.l0.postRunnable(new jh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, uv7.e4);
        getNotificationCenter().b(this, uv7.B3);
        getNotificationCenter().b(this, uv7.f4);
        getNotificationCenter().b(this, uv7.g4);
        getNotificationCenter().b(this, uv7.s0);
        c D = c.D(this.currentAccount);
        w85 B = D.B();
        this.M0 = B;
        tzc tzcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(tzcVar)) {
            arrayList.add(tzcVar);
        }
        f33 f33Var = this.c1;
        if (f33Var != null) {
            f33Var.run();
        }
        int i = D.G;
        D.G = i + 1;
        HashSet hashSet = D.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new f33(D, i, (byte) 14);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new i9b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        p89 p89Var = this.V0;
        if (p89Var != null) {
            p89Var.g();
            bm.E2(this.V0);
            this.V0 = null;
        }
        bm.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        r3d r3dVar = this.p0;
        if (r3dVar != null) {
            r3dVar.p();
        }
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            a1dVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        w85 w85Var = this.M0;
        if (w85Var != null) {
            w85Var.d.remove(this.O0);
        }
        Y0();
        i1d i1dVar = this.y0;
        if (i1dVar != null) {
            i1dVar.b(null);
        }
        getNotificationCenter().n(this, uv7.e4);
        getNotificationCenter().n(this, uv7.B3);
        getNotificationCenter().n(this, uv7.f4);
        getNotificationCenter().n(this, uv7.g4);
        getNotificationCenter().n(this, uv7.s0);
        bm.r(this.e0);
        bm.E2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        f33 f33Var = this.c1;
        if (f33Var != null) {
            f33Var.run();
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
        id6 id6Var = this.f0;
        if (id6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) id6Var.getLayoutParams();
            layoutParams.bottomMargin = bm.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        p89 p89Var = this.V0;
        if (p89Var != null) {
            p89Var.g();
            bm.E2(this.V0);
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
            alertDialog$Builder.a.U = bm.V2(ki6.M0(2131746145, null));
            alertDialog$Builder.j(ki6.M0(2131746942, null), new uzc(this));
            alertDialog$Builder.g(ki6.M0(2131751731, null), null);
            int i2 = gyb.F5;
            alertDialog$Builder.l(2131624120, 72, gyb.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.post(new tzc(this, (byte) 15));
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
            a1d a1dVar = this.e;
            if (a1dVar != null && this.J0 != null && this.K0 != null) {
                e1(a1dVar.getStickerStyle());
            }
            id6 id6Var = this.f0;
            if (id6Var != null) {
                id6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            x0d x0dVar = this.T;
            if (x0dVar != null) {
                x0dVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        eva evaVar = this.simpleActionBar;
        if (evaVar != null && evaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(bm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, l3f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        eva evaVar2 = this.simpleActionBar;
        if (evaVar2 != null) {
            evaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(bm.M(20.0f));
        }
        getBaseSimpleGlass().p = new jc0(this, (byte) 13);
    }

    public final CharSequence r0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        ip2 ip2Var = new ip2(2131231964, 0);
        ip2Var.d = false;
        spannableStringBuilder.setSpan(ip2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new fs4(gyb.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ki6.V(null, null, i, spannableStringBuilder);
    }

    public final akc s0() {
        View currentView;
        if (u0()) {
            rs1 rs1Var = this.x0;
            if (rs1Var == null) {
                currentView = null;
            } else {
                currentView = rs1Var.getCurrentView();
            }
            if (currentView instanceof akc) {
                return (akc) currentView;
            }
        }
        return null;
    }

    public final boolean u0() {
        j0d j0dVar;
        if (!this.w0 && (j0dVar = this.t0) != null && j0dVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            za zaVar = this.a;
            if (parent == zaVar.g3.m(zaVar.h3.E.size() - 1)) {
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
        za zaVar = this.a;
        if (zaVar != null && (m = zaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean w0() {
        j0d j0dVar = this.t0;
        if (j0dVar != null && this.a != null && (j0dVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void z0(Context context, lva lvaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final v06 L = v06.L(this, view);
        L.d0(0.0f, -bm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        v06 M = L.M();
        M.b(2131231246, ki6.M0(2131742745, null), new uo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        zzc zzcVar = new zzc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, l3f.o(-1, 350));
        L.b(2131232851, ki6.M0(2131742701, null), new jub(zzcVar, L, M, (byte) 28), false);
        c8 B = L.B();
        n73 n73Var = D.h;
        String i = n73Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new th6(bm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (n73Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final zzc zzcVar2 = new zzc(D, new boolean[]{z}, B, zzcVar);
        this.Y0.add(zzcVar2);
        zzcVar.run();
        L.b(2131232869, ki6.M0(2131747299, null), new Runnable(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                v06 v06Var = L;
                m1d m1dVar = this.b;
                m1dVar.getClass();
                switch (b) {
                    case 0:
                        v06Var.v();
                        m1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        v06Var.v();
                        m1dVar.presentFragment(new b4d());
                        return;
                    case 2:
                        v06Var.v();
                        m1dVar.presentFragment(new xjc());
                        return;
                    default:
                        v06Var.v();
                        m1d.O0(m1dVar.getParentActivity(), m1dVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232862, ki6.M0(2131742632, null), new Runnable(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                v06 v06Var = L;
                m1d m1dVar = this.b;
                m1dVar.getClass();
                switch (b) {
                    case 0:
                        v06Var.v();
                        m1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        v06Var.v();
                        m1dVar.presentFragment(new b4d());
                        return;
                    case 2:
                        v06Var.v();
                        m1dVar.presentFragment(new xjc());
                        return;
                    default:
                        v06Var.v();
                        m1d.O0(m1dVar.getParentActivity(), m1dVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232842, ki6.M0(2131742709, null), new Runnable(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                v06 v06Var = L;
                m1d m1dVar = this.b;
                m1dVar.getClass();
                switch (b) {
                    case 0:
                        v06Var.v();
                        m1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        v06Var.v();
                        m1dVar.presentFragment(new b4d());
                        return;
                    case 2:
                        v06Var.v();
                        m1dVar.presentFragment(new xjc());
                        return;
                    default:
                        v06Var.v();
                        m1d.O0(m1dVar.getParentActivity(), m1dVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232855, ki6.M0(2131742417, null), new Runnable(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                v06 v06Var = L;
                m1d m1dVar = this.b;
                m1dVar.getClass();
                switch (b) {
                    case 0:
                        v06Var.v();
                        m1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        v06Var.v();
                        m1dVar.presentFragment(new b4d());
                        return;
                    case 2:
                        v06Var.v();
                        m1dVar.presentFragment(new xjc());
                        return;
                    default:
                        v06Var.v();
                        m1d.O0(m1dVar.getParentActivity(), m1dVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        nva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(bm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                eva evaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                nva menuOverlay = evaVar.getMenuOverlay();
                if (menuOverlay != null && lvaVar.getParent() == evaVar.d) {
                    menuOverlay.f(evaVar, lvaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ky0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final m1d b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            zzc zzcVar3 = zzcVar2;
                            m1d m1dVar = this.b;
                            switch (b) {
                                case 0:
                                    m1dVar.Y0.remove(zzcVar3);
                                    return;
                                default:
                                    m1dVar.Y0.remove(zzcVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final m1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                zzc zzcVar3 = zzcVar2;
                m1d m1dVar = this.b;
                switch (b) {
                    case 0:
                        m1dVar.Y0.remove(zzcVar3);
                        return;
                    default:
                        m1dVar.Y0.remove(zzcVar3);
                        return;
                }
            }
        };
        L.c0();
    }
}
