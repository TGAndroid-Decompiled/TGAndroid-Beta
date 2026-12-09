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
public final class ozc extends dic implements zu7 {
    public static Typeface d1;
    public LinearLayout A0;
    public io B0;
    public io C0;
    public zzc D0;
    public View E;
    public fzc E0;
    public gyb F;
    public float F0;
    public boolean G;
    public float G0;
    public bxb H0;
    public float I0;
    public l61 J0;
    public l61 K0;
    public b L0;
    public c85 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public lyc S;
    public ValueAnimator S0;
    public zyc T;
    public FrameLayout U;
    public eua U0;
    public TextView V;
    public s79 V0;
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
    public r3d c0;
    public v23 c1;
    public boolean d0;
    public czc e;
    public azc f;
    public ic6 f0;
    public azc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public lrc m0;
    public dzc n;
    public FrameLayout n0;
    public i2d o0;
    public t1d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public lyc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public ts1 x0;
    public FrameLayout y;
    public kzc y0;
    public final fsa w = new fsa(this, (byte) 16);
    public final sv3 x = new sv3(this, (byte) 3);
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
    public final wxc e0 = new wxc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final gic[] z0 = new gic[2];
    public final wxc O0 = new wxc(this, (byte) 6);
    public final wxc T0 = new wxc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, blc blcVar, zkc zkcVar, byte[] bArr, im1 im1Var, iwb iwbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        lr7[] lr7VarArr;
        View[] viewArr;
        zkc zkcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                h3b h3bVar = new h3b(context, i, 0L, iwbVar, null);
                h3bVar.a3 = wallettransaction;
                c18 c = c18.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                h3bVar.W1.setStatusPill(str);
                h3bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                h3bVar.show();
                return;
            }
        }
        boolean z = true;
        lr7[] lr7VarArr2 = new lr7[1];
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
        if (blcVar == null && im1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232755).getPadding(rect);
            viewArr = viewArr2;
            ?? oycVar = new oyc(context, iwbVar, arrayList, H, i, rect, viewArr);
            oycVar.setPosition(i2);
            lr7VarArr = lr7VarArr2;
            oycVar.setAdapter(new pyc(arrayList, context, iwbVar, rect, i, lr7VarArr2));
            zkcVar2 = zkcVar;
            k0 = oycVar;
        } else {
            lr7VarArr = lr7VarArr2;
            viewArr = viewArr2;
            zkcVar2 = zkcVar;
            k0 = k0(context, i, wallettransaction, blcVar, zkcVar, bArr, im1Var, iwbVar, lr7VarArr, false);
        }
        lr7[] lr7VarArr3 = lr7VarArr;
        qyc qycVar = new qyc(context, k0, iwbVar, k0, viewArr, context);
        lr7VarArr3[0] = qycVar;
        if ((k0 instanceof mrc) && zkcVar2 != null) {
            qycVar.n(new gwc(zkcVar2, wallettransaction, (byte) 7));
        }
        lr7 lr7Var = lr7VarArr3[0];
        if (blcVar == null) {
            z = false;
        }
        lr7Var.r0(z);
        lr7 lr7Var2 = lr7VarArr3[0];
        lr7Var2.R0 = false;
        lr7Var2.show();
    }

    public static void N0(Context context, iwb iwbVar) {
        vy0 h = op9.h(1, iwbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(16.0f);
        int i = nwb.h5;
        Drawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        frameLayout.setBackground(b0);
        lxb.j(frameLayout, b0, M2, null, iwbVar);
        frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, k1f.c(-2.0f, -1));
        linearLayout.addView(new v0d(160, context, false), k1f.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131742680, null));
        lxb.X(textView, nwb.j5, iwbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(kh6.M0(2131742679, null));
        int i2 = nwb.z6;
        lxb.X(m, i2, iwbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(m, k1f.t(-1, -2, 1, 0, 0, 0, 24));
        hzc hzcVar = new hzc(context, iwbVar);
        hzcVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        hzcVar.a(2131232865, kh6.M0(2131742583, null), kh6.M0(2131742582, null));
        linearLayout.addView(hzcVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hzc hzcVar2 = new hzc(context, iwbVar);
        hzcVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        hzcVar2.a(2131232863, kh6.M0(2131742651, null), kh6.M0(2131742650, null));
        linearLayout.addView(hzcVar2, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hzc hzcVar3 = new hzc(context, iwbVar);
        hzcVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        hzcVar3.a(2131232867, kh6.M0(2131742766, null), kh6.M0(2131742765, null));
        linearLayout.addView(hzcVar3, k1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        l61 i3 = kwb.i(24, iwbVar, context, true);
        i3.setText(kh6.M0(2131742684, null));
        linearLayout.addView(i3, k1f.t(-1, 48, 1, 0, 0, 0, 0));
        w7f.b(i3, 0.02f, 1.1f);
        ic6 ic6Var = new ic6(context, null);
        lxb.X(ic6Var, i2, iwbVar);
        ic6Var.setTextSize(1, 13.0f);
        ic6Var.setGravity(17);
        ic6Var.setText(Y0(kh6.M0(2131742511, null), nwb.Xc, iwbVar, new ih1(context, (byte) 26)));
        linearLayout.addView(ic6Var, k1f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        vy0[] vy0VarArr = {h};
        vy0VarArr[0].n0(true);
        vy0VarArr[0].G();
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 9));
        vy0VarArr[0].show();
    }

    public static void O0(int i, iwb iwbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, iwbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final wd8 wd8Var, final iwb iwbVar) {
        int i2;
        final vy0 vy0Var = new vy0(1, iwbVar, context, false);
        vy0Var.o0(-12207881);
        vy0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new nzc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, k1f.f(-2.0f, -1, 55, bm.M(12.0f), bm.M(30.0f), bm.M(12.0f), bm.M(12.0f) + bm.n));
        mzc mzcVar = new mzc(context, str);
        if (!z) {
            mzcVar.b.setText(kh6.M0(2131746166, null));
        }
        linearLayout.addView(mzcVar, k1f.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131742605, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(textView, k1f.t(-1, -2, 1, 24, 0, 24, 20));
        final l61 l61Var = new l61(null, context, true);
        l61Var.setRoundRadius(24);
        l61Var.setColor(-1);
        l61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new wo2(2131232843, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131742764, null));
        } else {
            wo2 wo2Var = new wo2(2131231965, 0);
            wo2Var.c(bm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131742581, null));
        }
        l61Var.setText(spannableStringBuilder);
        linearLayout.addView(l61Var, k1f.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (wd8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            l61Var.setVisibility(i2);
        }
        View k = bh4.k(context, 2131231275);
        k.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        k.setContentDescription(kh6.M0(2131751999, null));
        w7f.a(k);
        frameLayout.addView(k, k1f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        vy0Var.N = frameLayout;
        vy0Var.w = true;
        vy0Var.t0 = false;
        vy0Var.u0 = false;
        vy0Var.H(-12207881);
        k.setOnClickListener(new lh(vy0Var, (byte) 7));
        mzcVar.f = new xw2(str, (byte) 8);
        vy0Var.show();
        vy0Var.t0(-12207881);
        bm.r3(vy0Var, -12207881, false, null);
        bm.l3(vy0Var, false);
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
                    wd8Var.run();
                    return;
                }
                l61 l61Var2 = l61Var;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                eyc eycVar = new eyc(l61Var2, vy0Var2, iwbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new u1c(i3, eycVar, D, (byte) 3));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, iwb iwbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new sh1(i, iwbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(gic gicVar, boolean z) {
        boolean canScrollVertically = gicVar.canScrollVertically(-1);
        gicVar.h3.O(z);
        gicVar.c0();
        if (!canScrollVertically) {
            gicVar.g3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout k0(final android.content.Context r36, int r37, org.telegram.tgnet.tl.TL_wallet.walletTransaction r38, defpackage.blc r39, defpackage.zkc r40, byte[] r41, defpackage.im1 r42, defpackage.iwb r43, defpackage.lr7[] r44, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ozc.k0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, blc, zkc, byte[], im1, iwb, lr7[], boolean):android.widget.LinearLayout");
    }

    public static String n0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri n1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (w0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence o0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return kh6.M0(2131742478, null);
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

    public static String o1(Uri uri) {
        if (w0(uri.getHost())) {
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

    public static SpannableStringBuilder p0(int i, long j, iwb iwbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        wo2 wo2Var = new wo2(2131232854, 2);
        wo2Var.d = false;
        wo2Var.c(bm.M(16.0f));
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
            spannableStringBuilder.setSpan(new rr4(nwb.z6, iwbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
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

    public static boolean w0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean x0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && w0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && o1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = t85.c(this.currentAccount).b();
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
            L0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ozc.B0():void");
    }

    public final void C0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        c D = c.D(this.currentAccount);
        l61 l61Var = this.K0;
        if (l61Var.R) {
            return;
        }
        l61Var.setLoading(true);
        D.D0(new mb1((Object) D, (Object) new jp9(this, D, (byte) 22), false, false, (byte) 3));
    }

    public final void F0(String str, c cVar, wz5 wz5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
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
        c8Var.setOnClickListener(new n15(cVar, currencyrate, wz5Var, (byte) 27));
        linearLayout.addView(c8Var, k1f.o(200, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, wz5 wz5Var) {
        TL_wallet.currencyRate currencyrate;
        ozc ozcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                bo4 bo4Var = new bo4(getParentActivity(), getResourceProvider());
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(31);
                linearLayout2.addView(bo4Var, k1f.o(200, -2));
            }
            return;
        }
        b73 b73Var = cVar2.h;
        b73Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = b73Var.f();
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
            currencyrate2 = b73.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(b73Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    b73.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            b73.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            b73.a(linkedHashSet, xi7.s1(b73Var.a).n4.b0.f);
            b73.c(linkedHashSet, kh6.D0().y);
            b73.c(linkedHashSet, kh6.D0().z);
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
                F0(g, cVar2, wz5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            ozcVar = this;
            linearLayout2.addView(new l8(getParentActivity(), ozcVar.resourceProvider), k1f.o(-1, 8));
        } else {
            ozcVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                ozcVar.F0(g, cVar, wz5Var, linearLayout2, currencyrate8);
            }
            i5++;
            ozcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            xi7.s1(i).a2().a(o1, null, new rr0(i, new ayc(this, (byte) 4), (byte) 7));
        } else if ((getParentActivity() instanceof LaunchActivity) && new xb6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
        } else {
            bm.f3(new wxc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        gic gicVar = this.z0[0];
        if (gicVar != null && gicVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && gicVar.g3.M0() >= gicVar.h3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence J0(int i) {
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
            tg6 tg6Var = new tg6(bm.M(f), ioVar);
            tg6Var.a(nwb.r1(0.45f, -1), nwb.r1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(tg6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (t85.c(this.currentAccount).f()) {
            lu2.u(null, 2131742518, m41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new q3d(z));
        }
    }

    public final void M0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            h3b h3bVar = new h3b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            h3bVar.X2 = nftitem;
            if (this.p0 != null) {
                h3bVar.Y2 = new xyc(this, tL_starGiftUnique, nftitem);
                h3bVar.Z2 = new yyc(this, nftitem);
            }
            h3bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(h3bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        iwb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = nwb.a7;
            int w0 = nwb.w0(i6, resourceProvider);
            int i7 = nwb.G6;
            nwb.w0(i7, resourceProvider);
            vy0 vy0Var = new vy0(1, resourceProvider, (Context) parentActivity, false);
            vy0Var.a0 = i6;
            vy0Var.o0(w0);
            vy0Var.H(w0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(bm.M(12.0f), bm.M(28.0f), bm.M(12.0f), bm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(bm.M(12.0f));
            lf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232871).mutate();
            int i8 = nwb.z6;
            lxb.x(lf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            ws5 c = pn2.c(nftitem, false);
            if (c != null) {
                lf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                lf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(lf0Var, k1f.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = kh6.M0(2131742760, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            bh4.w(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, k1f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            lxb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, k1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, k1f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = bm.M(16.0f);
                int i11 = nwb.d6;
                int w02 = nwb.w0(i11, resourceProvider);
                int i12 = nwb.i6;
                int w03 = nwb.w0(i12, resourceProvider);
                pg0 i0 = nwb.i0(M, M, M, M, w02, w03, w03);
                hxb M2 = lxb.M(i11);
                hxb M3 = lxb.M(i12);
                linearLayout3.setBackground(i0);
                lxb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742486;
                } else {
                    i2 = 2131742587;
                }
                String M0 = kh6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232884;
                } else {
                    i3 = 2131232875;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = nwb.G6;
                lxb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, k1f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                bh4.w(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, k1f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, k1f.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                urb urbVar = new urb(parentActivity, resourceProvider);
                int M4 = bm.M(10.0f);
                int i14 = nwb.d6;
                ShapeDrawable b0 = nwb.b0(M4, nwb.w0(i14, resourceProvider));
                hxb M5 = lxb.M(i14);
                urbVar.setBackground(b0);
                lxb.j(urbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    urbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(urbVar, k1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(kh6.M0(2131742646, null));
            linearLayout.addView(l61Var, k1f.o(-1, 48));
            vy0Var.N = scrollView;
            vy0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new ahb(vy0Var, nftitem, (byte) 21));
            linearLayout2.getChildAt(1).setOnClickListener(new lra(parentActivity, (byte) 28));
            l61Var.setOnClickListener(new lra(vy0Var, (byte) 29));
            vy0Var.show();
            vy0Var.H(w0);
            bm.r3(vy0Var, w0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = s79.k(this, this.U0, new vb((byte) 14), new ayc(this, (byte) 3), new wxc(this, (byte) 14));
            }
        }
    }

    public final void R0(boolean z) {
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
            j1();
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
                this.s0.setInterpolator(t63.h);
                this.s0.addUpdateListener(new zxc(this, (byte) 0));
                this.s0.addListener(new v7(this, f, (byte) 8));
                this.s0.start();
            } else {
                S0(f);
                this.x0.l(false);
            }
            if (this.a != null && this.w0 != T0()) {
                f1(false);
            }
        }
    }

    public final void S0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        i1();
        int round = Math.round(bm.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            h1(0);
            h1(1);
        }
    }

    public final boolean T0() {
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

    public final boolean U0() {
        TL_wallet.walletStakingInfo b = t85.c(this.currentAccount).b();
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

    public final void V0(long j) {
        if (this.a != null) {
            i2d i2dVar = this.o0;
            if (i2dVar != null) {
                i2dVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, t63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            wxc wxcVar = this.T0;
            bm.r(wxcVar);
            if (j > 0) {
                bm.g3(wxcVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        i2d i2dVar = this.o0;
        if (i2dVar != null) {
            i2dVar.b(false);
        }
        this.k0 = 0;
        ts1 ts1Var = this.x0;
        if (ts1Var != null) {
            ts1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        czc czcVar = this.e;
        if (czcVar != null) {
            czcVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(sgc.m(this.S));
        this.h = arrayList.size();
        azc azcVar = this.f;
        sgc sgcVar = new sgc(-4);
        sgcVar.c = azcVar;
        sgcVar.A = -1;
        sgcVar.e = true;
        arrayList.add(sgcVar);
        arrayList.add(sgc.m(this.H0));
        if (this.c0 != null && U0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            t85 c = t85.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(sgc.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = kh6.M0(2131742583, null);
            String M02 = kh6.M0(2131742582, null);
            int i = gzc.b;
            sgc L = sgc.L(gzc.class);
            L.k = 2131232865;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = kh6.M0(2131742651, null);
            String M04 = kh6.M0(2131742650, null);
            sgc L2 = sgc.L(gzc.class);
            L2.k = 2131232863;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = kh6.M0(2131742766, null);
            String M06 = kh6.M0(2131742765, null);
            sgc L3 = sgc.L(gzc.class);
            L3.k = 2131232867;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(sgc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(sgc.k(this.i0));
            }
            arrayList.add(sgc.r(this.t0, true));
        }
        ic6 ic6Var = this.f0;
        if (ic6Var != null) {
            this.h0 = false;
            ic6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Z0() {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        l61 l61Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        l61Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(J0(0));
            this.C0.setText(J0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            czc czcVar = this.e;
            czcVar.getClass();
            zzc zzcVar = new zzc(czcVar);
            this.D0 = zzcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(zzcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) b0d.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) kh6.M0(2131749271, null));
        fzc fzcVar = this.E0;
        fzc fzcVar2 = fzcVar;
        if (fzcVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            fzcVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(fzcVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        io ioVar = this.C0;
        if (isEmpty) {
            ioVar.setText(J0(1));
        } else {
            ioVar.setText(q);
        }
        c1(this.F0);
        t85.c(this.currentAccount).g(false);
        k1();
        c85 c85Var = this.M0;
        if (c85Var != null && !c85Var.h && !c85Var.i && c85Var.m == null) {
            c85Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(n0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131742508, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            czc czcVar = this.e;
            gyb gybVar = this.F;
            Matrix matrix = this.I;
            if (czcVar.g(gybVar, matrix)) {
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
                gyb gybVar2 = this.F;
                int[] iArr = this.P;
                gybVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float h = nq1.h(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float U1 = bm.U1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = U1;
                    int i6 = i5 + 1;
                    fArr3[i6] = bm.U1(fArr2[i6], (fArr[i6] * 0.7826087f) + h, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                czc czcVar2 = this.e;
                Matrix matrix4 = czcVar2.c;
                Matrix matrix5 = czcVar2.e;
                Matrix matrix6 = czcVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!czcVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        czcVar2.n = true;
                        czcVar2.O.invalidate();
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
    public final void b0(sgc sgcVar, View view) {
        c85 c85Var;
        Object obj = sgcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
        } else if (sgcVar.d == -10001 && (c85Var = this.M0) != null) {
            c85Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) sgcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1() {
        gyb gybVar;
        float i;
        boolean z;
        float f;
        czc czcVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        czc czcVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (gybVar = this.F) != null && this.simpleActionBar != null) {
            gybVar.bringToFront();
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
            e1();
            if (m != null) {
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + bm.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float U1 = bm.U1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(czcVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(U1);
            this.e.setScaleY(U1);
            this.e.setAlpha(1.0f - Utilities.l(bm.A1(i, 0.75f, 1.0f)));
            czc czcVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            czcVar3.setVisibility(i2);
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
                    f6 = j07.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        b1();
                        return;
                    }
                    width = bm.U1(width, width2, l);
                    f6 = bm.U1(f6, y, l);
                    f4 = bm.U1(f4, 1.0f, l);
                    f3 = bm.U1(f3, 1.0f, l);
                }
                this.e.setPivotX(czcVar2.getWidth() * 0.5f);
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
                    a1();
                } else {
                    czc czcVar4 = this.e;
                    czcVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = czcVar4.N;
                    bm.E2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    yzc yzcVar = czcVar4.P;
                    yzcVar.setScaleX(1.0f);
                    yzcVar.setScaleY(1.0f);
                    czcVar4.F.addView(linearLayout2, czcVar4.Q);
                    this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    a1();
                }
                this.F.invalidate();
            }
            c1(i);
            if (this.G) {
                a1();
            }
            float f7 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f7);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-bm.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        t1d t1dVar;
        if ((view instanceof h1d) && (t1dVar = this.p0) != null) {
            t1dVar.T((h1d) view);
            return true;
        }
        return false;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(nwb.G6);
        this.B0.setTextColor(bm.e2(f, -1, themedColor));
        io ioVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = vo2.f(fArr[8], i1d.p(-7868417, 0, fArr), i1d.p(-7868417, 3, fArr));
        }
        ioVar.setTextColor(bm.e2(f, i, vo2.o(themedColor, 143)));
        zzc zzcVar = this.D0;
        if (zzcVar != null) {
            zzcVar.y = bm.e2(f, -1, getThemedColor(nwb.Di));
        }
        fzc fzcVar = this.E0;
        if (fzcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = vo2.f(fArr2[8], i1d.p(-9577217, 0, fArr2), i1d.p(-9577217, 3, fArr2));
            }
            fzcVar.a = vo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final boolean canBeginSlide() {
        t1d t1dVar = this.p0;
        if ((t1dVar == null || !t1dVar.q0) && super.canBeginSlide()) {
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
        X0();
        kzc kzcVar = this.y0;
        if (kzcVar != null) {
            kzcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        gic[] gicVarArr = this.z0;
        gicVarArr[0] = null;
        gicVarArr[1] = null;
        c85 c85Var = this.M0;
        if (c85Var != null && !c85Var.a.isEmpty()) {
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
        t1d t1dVar = this.p0;
        if (t1dVar != null) {
            t1dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        oi6 oi6Var = new oi6(this, context);
        oi6Var.addView(createView, k1f.c(-1.0f, -1));
        this.fragmentView = oi6Var;
        lxb.h(nwb.a7, getResourceProvider(), oi6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        dua E = this.simpleActionBar.E();
        eua a = E.a(2, 2131232704);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ozc ozcVar = this.b;
                switch (b) {
                    case 0:
                        ozcVar.Q0();
                        return;
                    case 1:
                        ozcVar.presentFragment(new fgc(6, null));
                        return;
                    case 2:
                        ozcVar.C0();
                        return;
                    case 3:
                        ozcVar.D0();
                        return;
                    default:
                        ozcVar.E0();
                        return;
                }
            }
        });
        eua a2 = E.a(1, 2131231250);
        a2.setOnClickListener(new n15(this, context, a2, (byte) 26));
        lyc lycVar = new lyc(this, context, (byte) 1);
        this.S = lycVar;
        lycVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(4.0f));
        zyc zycVar = new zyc(this, context);
        this.T = zycVar;
        zycVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new wxc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(kh6.M0(2131742453, null));
        this.U = l0(this.V, new wxc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new wxc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new wxc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new wxc(this, (byte) 2));
        this.c0 = new r3d(context, getResourceProvider(), new wxc(this, (byte) 3), new wxc(this, (byte) 4));
        this.S.addView(this.T, k1f.c(-2.0f, -1));
        ic6 ic6Var = new ic6(context, null);
        this.f0 = ic6Var;
        this.h0 = false;
        ic6Var.setAlpha(0.0f);
        ic6 ic6Var2 = this.f0;
        int i = nwb.z6;
        lxb.X(ic6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(kh6.M0(2131742511, null), nwb.Xc, this.resourceProvider, new ih1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, k1f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        azc azcVar = new azc(this, context, (byte) 0);
        this.g0 = azcVar;
        azcVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = nwb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = nwb.i6;
        pg0 Z = nwb.Z(themedColor, nwb.v(themedColor2, getThemedColor(i3)), 16, 16);
        hxb M = lxb.M(i2);
        hxb p = lxb.p(i2, i3);
        iwb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        lxb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, k1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = bm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232872);
        this.j0.addView(imageView, k1f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        lxb.X(textView5, nwb.q7, this.resourceProvider);
        lu2.q(16.0f, 1, 2131742608, textView5, null);
        this.j0.addView(textView5, k1f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ozc ozcVar = this.b;
                switch (b) {
                    case 0:
                        ozcVar.Q0();
                        return;
                    case 1:
                        ozcVar.presentFragment(new fgc(6, null));
                        return;
                    case 2:
                        ozcVar.C0();
                        return;
                    case 3:
                        ozcVar.D0();
                        return;
                    default:
                        ozcVar.E0();
                        return;
                }
            }
        });
        w7f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, k1f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, k1f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        gyb gybVar = new gyb(this, context);
        this.F = gybVar;
        gybVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        czc czcVar = new czc(this, context);
        this.e = czcVar;
        czcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ozc ozcVar = this.b;
                switch (b) {
                    case 0:
                        ozcVar.Q0();
                        return;
                    case 1:
                        ozcVar.presentFragment(new fgc(6, null));
                        return;
                    case 2:
                        ozcVar.C0();
                        return;
                    case 3:
                        ozcVar.D0();
                        return;
                    default:
                        ozcVar.E0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        azc azcVar2 = new azc(this, context, (byte) 1);
        this.f = azcVar2;
        azcVar2.setImportantForAccessibility(2);
        dzc dzcVar = new dzc(this, context);
        this.n = dzcVar;
        dzcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, k1f.c(-2.0f, -1));
        oi6Var.addView(this.n, k1f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(bkc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        bxb bxbVar = new bxb((byte) 24, context, this);
        this.H0 = bxbVar;
        bxbVar.setOrientation(0);
        this.H0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.J0 = l61Var;
        l61Var.setText(kh6.M0(2131742788, null));
        this.H0.addView(this.J0, k1f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ozc ozcVar = this.b;
                switch (b) {
                    case 0:
                        ozcVar.Q0();
                        return;
                    case 1:
                        ozcVar.presentFragment(new fgc(6, null));
                        return;
                    case 2:
                        ozcVar.C0();
                        return;
                    case 3:
                        ozcVar.D0();
                        return;
                    default:
                        ozcVar.E0();
                        return;
                }
            }
        });
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.K0 = l61Var2;
        l61Var2.setText(kh6.M0(2131742586, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ozc ozcVar = this.b;
                switch (b) {
                    case 0:
                        ozcVar.Q0();
                        return;
                    case 1:
                        ozcVar.presentFragment(new fgc(6, null));
                        return;
                    case 2:
                        ozcVar.C0();
                        return;
                    case 3:
                        ozcVar.D0();
                        return;
                    default:
                        ozcVar.E0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, k1f.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        t1d t1dVar2 = new t1d(this, this.e, new vec(this, oi6Var, (byte) 4), null);
        this.p0 = t1dVar2;
        oi6Var.addView(t1dVar2, k1f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new lyc(this, context, (byte) 0);
        ts1 ts1Var = new ts1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = ts1Var;
        ts1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new jo0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        lrc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, nwb.G6, i, i3, i2);
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        wm0 l = v2e.l(this.resourceProvider);
        lrc lrcVar = this.m0;
        qm0 c = baseSimpleGlass.c.c(lrcVar, null, false);
        c.q(l);
        c.s(bm.M(20.0f));
        lrcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(bm.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        i2d i2dVar = new i2d(context, this.m0, this.resourceProvider, new ayc(this, (byte) 0), new ayc(this, (byte) 1), new ayc(this, (byte) 2));
        this.o0 = i2dVar;
        i2dVar.setClipChildren(false);
        i2d i2dVar2 = this.o0;
        qm0 c2 = baseSimpleGlass.c.c(i2dVar2, null, false);
        c2.q(l);
        c2.s(bm.M(20.0f));
        i2dVar2.y = c2;
        i2dVar2.invalidate();
        this.n0.addView(this.o0, k1f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        t1d t1dVar3 = this.p0;
        if (t1dVar3 != null) {
            childCount = viewGroup.indexOfChild(t1dVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, k1f.e(-1, 40, 48));
        R0(this.l0);
        c85 c85Var2 = this.M0;
        if (c85Var2 != null) {
            this.p0.a0(c85Var2);
        }
        this.a.j(new c7b(this, (byte) 13));
        bic bicVar = this.a.h3;
        bicVar.r = false;
        bicVar.O(false);
        kzc kzcVar2 = new kzc(this);
        this.y0 = kzcVar2;
        kzcVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new wxc(this, (byte) 15));
        this.a.post(new wxc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = i1d.j(getThemedColor(nwb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(nwb.Di);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = i1d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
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
            float[] j = i1d.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (i1d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (vo2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(nwb.Hi);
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        bic bicVar;
        if (i2 == this.currentAccount) {
            if (i == dv7.e4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == dv7.B3) {
                m1();
            } else if (i == dv7.g4) {
                k1();
            } else if (i == dv7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (bicVar = zaVar2.h3) != null) {
                            bicVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new u7b(this, (byte) 12));
            } else if (i == dv7.f4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (zaVar = this.a) != null && zaVar.h3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.L0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    f1(true);
                }
            }
        }
    }

    public final void e1() {
        za zaVar = this.a;
        if (zaVar != null && this.e != null) {
            float b = zaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        za zaVar = this.a;
        gic[] gicVarArr = this.z0;
        if (zaVar != null && this.w0 != T0) {
            this.w0 = T0;
            zaVar.G0();
            for (gic gicVar : gicVarArr) {
                if (gicVar != null) {
                    gicVar.G0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new wxc(this, (byte) 16));
        }
        if (!T0) {
            for (gic gicVar2 : gicVarArr) {
                if (gicVar2 != null) {
                    g1(gicVar2, z);
                }
            }
            lyc lycVar = this.t0;
            if (lycVar != null) {
                lycVar.post(new wxc(this, (byte) 8));
                this.t0.post(new wxc(this, (byte) 9));
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        gic gicVar = this.z0[i];
        if (gicVar != null) {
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
            if (gicVar.getPaddingTop() != i7 || gicVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = gicVar.canScrollVertically(-1);
                if (i == 1) {
                    gicVar.setPadding(bm.M(9.0f), i7, bm.M(9.0f), i8);
                } else {
                    gicVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    gicVar.g3.g1(0, 0);
                }
            }
        }
    }

    public final void i0(boolean z) {
        float f;
        long j;
        t63 t63Var;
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
        b1();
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
            t63Var = new t63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            t63Var = new t63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(t63Var);
        this.S0.addUpdateListener(new zxc(this, (byte) 1));
        this.S0.addListener(new mvc(this, (byte) 3));
        this.S0.start();
    }

    public final void i1() {
        View view;
        boolean z;
        int i;
        lyc lycVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (lycVar = this.t0) != null) {
                this.v0 = v0;
                lycVar.invalidate();
            }
            if (t0()) {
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
            xta xtaVar = this.simpleActionBar;
            if (xtaVar != null) {
                i2 = xtaVar.getHeight();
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
            m0(this.S);
            m0(this.H0);
            m0(this.i0);
            View view3 = this.P0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.P0.getLayoutParams().height = i2;
                this.P0.requestLayout();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        xta xtaVar;
        if (this.F != null && (xtaVar = this.simpleActionBar) != null && (xtaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                bm.E2(this.F);
                this.simpleActionBar.addView(this.F, k1f.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new wxc(this, (byte) 16));
        }
    }

    public final void j1() {
        i2d i2dVar = this.o0;
        if (i2dVar != null && this.x0 != null && i2dVar.x != 0.0f) {
            i2dVar.x = 0.0f;
            i2dVar.c.setVisibility(8);
            i2dVar.invalidate();
        }
    }

    public final void k1() {
        za zaVar;
        bic bicVar;
        r3d r3dVar;
        t85 c = t85.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (r3dVar = this.c0) != null) {
            r3dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 != this.d0 && (zaVar = this.a) != null && (bicVar = zaVar.h3) != null) {
            bicVar.O(true);
        }
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(16.0f), bm.M(14.0f), bm.M(16.0f), bm.M(14.0f));
        int i = nwb.i6;
        pg0 f0 = nwb.f0(getThemedColor(i), 2, -1);
        hxb M = lxb.M(i);
        iwb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        lxb.j(frameLayout, f0, null, M, resourceProvider);
        lxb.X(textView, nwb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, k1f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        lxb.s(imageView, nwb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, k1f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ln3(runnable, (byte) 11));
        textView.setDuplicateParentStateEnabled(true);
        w7f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, k1f.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        t85 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        wxc wxcVar = this.e0;
        bm.r(wxcVar);
        if (this.b0 != null && (b = (c = t85.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            wo2 wo2Var = new wo2(2131231964, 0);
            wo2Var.d = false;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new rr4(nwb.Di, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = kh6.V(null, null, 2131742521, spannableStringBuilder, t85.a(k));
            } else {
                V = kh6.V(null, null, 2131742520, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                bm.g3(wxcVar, 1000L);
            }
        }
    }

    public final void m0(ViewGroup viewGroup) {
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

    public final void m1() {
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
        zyc zycVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        zycVar.j(frameLayout, z2, z);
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
                g85 g85Var = (g85) obj;
                if (!g85Var.e) {
                    long j2 = g85Var.c;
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
            this.X.setText(q0(2131742645, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = s5b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(q0(2131742683, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = t85.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        l1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        s79 s79Var = this.V0;
        if (s79Var != null) {
            if (z) {
                s79Var.e();
            }
            return false;
        }
        i2d i2dVar = this.o0;
        if (i2dVar != null && i2dVar.E) {
            if (z) {
                i2dVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        kzc kzcVar = this.y0;
        if (kzcVar != null) {
            kzcVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.G0();
        }
        gic r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (qzc.k0.compareAndSet(false, true)) {
            qzc.l0.postRunnable(new ih1(context, (byte) 27));
        }
        getNotificationCenter().b(this, dv7.e4);
        getNotificationCenter().b(this, dv7.B3);
        getNotificationCenter().b(this, dv7.f4);
        getNotificationCenter().b(this, dv7.g4);
        getNotificationCenter().b(this, dv7.s0);
        c D = c.D(this.currentAccount);
        c85 B = D.B();
        this.M0 = B;
        wxc wxcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(wxcVar)) {
            arrayList.add(wxcVar);
        }
        v23 v23Var = this.c1;
        if (v23Var != null) {
            v23Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new v23(D, i, (byte) 14);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new u7b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        s79 s79Var = this.V0;
        if (s79Var != null) {
            s79Var.g();
            bm.E2(this.V0);
            this.V0 = null;
        }
        bm.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        t1d t1dVar = this.p0;
        if (t1dVar != null) {
            t1dVar.p();
        }
        czc czcVar = this.e;
        if (czcVar != null) {
            czcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        c85 c85Var = this.M0;
        if (c85Var != null) {
            c85Var.d.remove(this.O0);
        }
        X0();
        kzc kzcVar = this.y0;
        if (kzcVar != null) {
            kzcVar.b(null);
        }
        getNotificationCenter().n(this, dv7.e4);
        getNotificationCenter().n(this, dv7.B3);
        getNotificationCenter().n(this, dv7.f4);
        getNotificationCenter().n(this, dv7.g4);
        getNotificationCenter().n(this, dv7.s0);
        bm.r(this.e0);
        bm.E2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        v23 v23Var = this.c1;
        if (v23Var != null) {
            v23Var.run();
            this.c1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            h1(0);
            h1(1);
            this.t0.requestLayout();
        }
        ic6 ic6Var = this.f0;
        if (ic6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ic6Var.getLayoutParams();
            layoutParams.bottomMargin = bm.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        s79 s79Var = this.V0;
        if (s79Var != null) {
            s79Var.g();
            bm.E2(this.V0);
            this.V0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                Q0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.V2(kh6.M0(2131746169, null));
            alertDialog$Builder.j(kh6.M0(2131746966, null), new xxc(this));
            alertDialog$Builder.g(kh6.M0(2131751730, null), null);
            int i2 = nwb.L5;
            alertDialog$Builder.l(2131624120, 72, nwb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.post(new wxc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        Z0();
        if (this.a != null) {
            f1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                c1(this.F0);
            }
            czc czcVar = this.e;
            if (czcVar != null && this.J0 != null && this.K0 != null) {
                d1(czcVar.getStickerStyle());
            }
            ic6 ic6Var = this.f0;
            if (ic6Var != null) {
                ic6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            zyc zycVar = this.T;
            if (zycVar != null) {
                zycVar.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null && xtaVar.getParent() == view) {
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
            frameLayout.addView(this.P0, indexOfChild, k1f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        xta xtaVar2 = this.simpleActionBar;
        if (xtaVar2 != null) {
            xtaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(bm.M(20.0f));
        }
        getBaseSimpleGlass().p = new us0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        wo2 wo2Var = new wo2(2131231964, 0);
        wo2Var.d = false;
        spannableStringBuilder.setSpan(wo2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new rr4(nwb.Di, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return kh6.V(null, null, i, spannableStringBuilder);
    }

    public final gic r0() {
        View currentView;
        if (t0()) {
            ts1 ts1Var = this.x0;
            if (ts1Var == null) {
                currentView = null;
            } else {
                currentView = ts1Var.getCurrentView();
            }
            if (currentView instanceof gic) {
                return (gic) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        lyc lycVar;
        if (!this.w0 && (lycVar = this.t0) != null && lycVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            za zaVar = this.a;
            if (parent == zaVar.g3.m(zaVar.h3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u0() {
        View m;
        za zaVar = this.a;
        if (zaVar != null && (m = zaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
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
        lyc lycVar = this.t0;
        if (lycVar != null && this.a != null && (lycVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void y0(Context context, eua euaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final wz5 L = wz5.L(this, view);
        L.d0(0.0f, -bm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        wz5 M = L.M();
        M.b(2131231246, kh6.M0(2131742776, null), new zo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        cyc cycVar = new cyc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, k1f.o(-1, 350));
        L.b(2131232851, kh6.M0(2131742732, null), new izb(cycVar, L, M, (byte) 25), false);
        c8 B = L.B();
        b73 b73Var = D.h;
        String i = b73Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131748514, null));
            spannableStringBuilder.setSpan(new tg6(bm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (b73Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final cyc cycVar2 = new cyc(D, new boolean[]{z}, B, cycVar);
        this.Y0.add(cycVar2);
        cycVar.run();
        L.b(2131232869, kh6.M0(2131747323, null), new Runnable(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wz5 wz5Var = L;
                ozc ozcVar = this.b;
                ozcVar.getClass();
                switch (b) {
                    case 0:
                        wz5Var.v();
                        ozcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        wz5Var.v();
                        ozcVar.presentFragment(new c2d());
                        return;
                    case 2:
                        wz5Var.v();
                        ozcVar.presentFragment(new dic());
                        return;
                    default:
                        wz5Var.v();
                        ozc.N0(ozcVar.getParentActivity(), ozcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232862, kh6.M0(2131742663, null), new Runnable(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wz5 wz5Var = L;
                ozc ozcVar = this.b;
                ozcVar.getClass();
                switch (b) {
                    case 0:
                        wz5Var.v();
                        ozcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        wz5Var.v();
                        ozcVar.presentFragment(new c2d());
                        return;
                    case 2:
                        wz5Var.v();
                        ozcVar.presentFragment(new dic());
                        return;
                    default:
                        wz5Var.v();
                        ozc.N0(ozcVar.getParentActivity(), ozcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232842, kh6.M0(2131742740, null), new Runnable(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wz5 wz5Var = L;
                ozc ozcVar = this.b;
                ozcVar.getClass();
                switch (b) {
                    case 0:
                        wz5Var.v();
                        ozcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        wz5Var.v();
                        ozcVar.presentFragment(new c2d());
                        return;
                    case 2:
                        wz5Var.v();
                        ozcVar.presentFragment(new dic());
                        return;
                    default:
                        wz5Var.v();
                        ozc.N0(ozcVar.getParentActivity(), ozcVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232855, kh6.M0(2131742451, null), new Runnable(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wz5 wz5Var = L;
                ozc ozcVar = this.b;
                ozcVar.getClass();
                switch (b) {
                    case 0:
                        wz5Var.v();
                        ozcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        wz5Var.v();
                        ozcVar.presentFragment(new c2d());
                        return;
                    case 2:
                        wz5Var.v();
                        ozcVar.presentFragment(new dic());
                        return;
                    default:
                        wz5Var.v();
                        ozc.N0(ozcVar.getParentActivity(), ozcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        gua simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(bm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                xta xtaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                gua menuOverlay = xtaVar.getMenuOverlay();
                if (menuOverlay != null && euaVar.getParent() == xtaVar.d) {
                    menuOverlay.f(xtaVar, euaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ky0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final ozc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            cyc cycVar3 = cycVar2;
                            ozc ozcVar = this.b;
                            switch (b) {
                                case 0:
                                    ozcVar.Y0.remove(cycVar3);
                                    return;
                                default:
                                    ozcVar.Y0.remove(cycVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final ozc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                cyc cycVar3 = cycVar2;
                ozc ozcVar = this.b;
                switch (b) {
                    case 0:
                        ozcVar.Y0.remove(cycVar3);
                        return;
                    default:
                        ozcVar.Y0.remove(cycVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        v11.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
