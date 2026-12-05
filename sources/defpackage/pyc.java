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
public final class pyc extends chc implements nt7 {
    public static Typeface d1;
    public LinearLayout A0;
    public vn B0;
    public vn C0;
    public azc D0;
    public View E;
    public gyc E0;
    public fxb F;
    public float F0;
    public boolean G;
    public float G0;
    public zvb H0;
    public float I0;
    public b61 J0;
    public b61 K0;
    public b L0;
    public q65 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public mxc S;
    public ValueAnimator S0;
    public ayc T;
    public FrameLayout U;
    public usa U0;
    public TextView V;
    public d69 V0;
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
    public p2d c0;
    public en3 c1;
    public boolean d0;
    public dyc e;
    public byc f;
    public ya6 f0;
    public byc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public lqc m0;
    public eyc n;
    public FrameLayout n0;
    public h1d o0;
    public t0d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public mxc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public is1 x0;
    public FrameLayout y;
    public lyc y0;
    public final wqa w = new wqa(this, (byte) 17);
    public final kv3 x = new kv3(this, (byte) 3);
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
    public final wwc e0 = new wwc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final fhc[] z0 = new fhc[2];
    public final wwc O0 = new wwc(this, (byte) 6);
    public final wwc T0 = new wwc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, akc akcVar, yjc yjcVar, byte[] bArr, xl1 xl1Var, hvb hvbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        xp7[] xp7VarArr;
        View[] viewArr;
        yjc yjcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                d2b d2bVar = new d2b(context, i, 0L, hvbVar, null);
                d2bVar.Z2 = wallettransaction;
                qz7 c = qz7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                d2bVar.W1.setStatusPill(str);
                d2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                d2bVar.show();
                return;
            }
        }
        boolean z = true;
        xp7[] xp7VarArr2 = new xp7[1];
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
        if (akcVar == null && xl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232752).getPadding(rect);
            viewArr = viewArr2;
            ?? pxcVar = new pxc(context, hvbVar, arrayList, H, i, rect, viewArr);
            pxcVar.setPosition(i2);
            xp7VarArr = xp7VarArr2;
            pxcVar.setAdapter(new qxc(arrayList, context, hvbVar, rect, i, xp7VarArr2));
            yjcVar2 = yjcVar;
            k0 = pxcVar;
        } else {
            xp7VarArr = xp7VarArr2;
            viewArr = viewArr2;
            yjcVar2 = yjcVar;
            k0 = k0(context, i, wallettransaction, akcVar, yjcVar, bArr, xl1Var, hvbVar, xp7VarArr, false);
        }
        xp7[] xp7VarArr3 = xp7VarArr;
        rxc rxcVar = new rxc(context, k0, hvbVar, k0, viewArr, context);
        xp7VarArr3[0] = rxcVar;
        if ((k0 instanceof mqc) && yjcVar2 != null) {
            rxcVar.n(new umc(yjcVar2, wallettransaction, (byte) 27));
        }
        xp7 xp7Var = xp7VarArr3[0];
        if (akcVar == null) {
            z = false;
        }
        xp7Var.r0(z);
        xp7 xp7Var2 = xp7VarArr3[0];
        xp7Var2.R0 = false;
        xp7Var2.show();
    }

    public static void N0(Context context, hvb hvbVar) {
        ly0 h = io9.h(1, hvbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(16.0f);
        int i = lvb.h5;
        Drawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        frameLayout.setBackground(b0);
        jwb.j(frameLayout, b0, M2, null, hvbVar);
        frameLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, j0f.c(-2.0f, -1));
        linearLayout.addView(new vzc(160, context, false), j0f.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131742688, null));
        jwb.X(textView, lvb.j5, hvbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pl.p1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(ag6.M0(2131742687, null));
        int i2 = lvb.z6;
        jwb.X(m, i2, hvbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(pl.M(1.0f), 1.0f);
        linearLayout.addView(m, j0f.t(-1, -2, 1, 0, 0, 0, 24));
        iyc iycVar = new iyc(context, hvbVar);
        iycVar.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
        iycVar.a(2131232862, ag6.M0(2131742591, null), ag6.M0(2131742590, null));
        linearLayout.addView(iycVar, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        iyc iycVar2 = new iyc(context, hvbVar);
        iycVar2.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
        iycVar2.a(2131232860, ag6.M0(2131742659, null), ag6.M0(2131742658, null));
        linearLayout.addView(iycVar2, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        iyc iycVar3 = new iyc(context, hvbVar);
        iycVar3.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
        iycVar3.a(2131232864, ag6.M0(2131742774, null), ag6.M0(2131742773, null));
        linearLayout.addView(iycVar3, j0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        b61 i3 = wub.i(24, hvbVar, context, true);
        i3.setText(ag6.M0(2131742692, null));
        linearLayout.addView(i3, j0f.t(-1, 48, 1, 0, 0, 0, 0));
        x6f.b(i3, 0.02f, 1.1f);
        ya6 ya6Var = new ya6(context, null);
        jwb.X(ya6Var, i2, hvbVar);
        ya6Var.setTextSize(1, 13.0f);
        ya6Var.setGravity(17);
        ya6Var.setText(Y0(ag6.M0(2131742519, null), lvb.Xc, hvbVar, new yg1(context, (byte) 26)));
        linearLayout.addView(ya6Var, j0f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        ly0[] ly0VarArr = {h};
        ly0VarArr[0].n0(true);
        ly0VarArr[0].F();
        i3.setOnClickListener(new g5(ly0VarArr, (byte) 9));
        ly0VarArr[0].show();
    }

    public static void O0(int i, hvb hvbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, hvbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final bc8 bc8Var, final hvb hvbVar) {
        int i2;
        final ly0 ly0Var = new ly0(1, hvbVar, context, false);
        ly0Var.o0(-12207881);
        ly0Var.G(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new oyc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, j0f.f(-2.0f, -1, 55, pl.M(12.0f), pl.M(30.0f), pl.M(12.0f), pl.M(12.0f) + pl.n));
        nyc nycVar = new nyc(context, str);
        if (!z) {
            nycVar.b.setText(ag6.M0(2131746174, null));
        }
        linearLayout.addView(nycVar, j0f.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131742613, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(1.0f), 1.0f);
        linearLayout.addView(textView, j0f.t(-1, -2, 1, 24, 0, 24, 20));
        final b61 b61Var = new b61(null, context, true);
        b61Var.setRoundRadius(24);
        b61Var.setColor(-1);
        b61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new no2(2131232840, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131742772, null));
        } else {
            no2 no2Var = new no2(2131231963, 0);
            no2Var.c(pl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ag6.M0(2131742589, null));
        }
        b61Var.setText(spannableStringBuilder);
        linearLayout.addView(b61Var, j0f.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (bc8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            b61Var.setVisibility(i2);
        }
        View k = tg4.k(context, 2131231275);
        k.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        k.setContentDescription(ag6.M0(2131751998, null));
        x6f.a(k);
        frameLayout.addView(k, j0f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        ly0Var.N = frameLayout;
        ly0Var.w = true;
        ly0Var.t0 = false;
        ly0Var.u0 = false;
        ly0Var.G(-12207881);
        k.setOnClickListener(new zg(ly0Var, (byte) 7));
        nycVar.f = new nw2(str, (byte) 8);
        ly0Var.show();
        ly0Var.t0(-12207881);
        pl.q3(ly0Var, -12207881, false, null);
        pl.k3(ly0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && ly0Var.getWindow() != null) {
            ly0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        b61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                ly0 ly0Var2 = ly0Var;
                if (!z2) {
                    ly0Var2.dismiss();
                    bc8Var.run();
                    return;
                }
                b61 b61Var2 = b61Var;
                if (b61Var2.R) {
                    return;
                }
                b61Var2.setLoading(true);
                exc excVar = new exc(b61Var2, ly0Var2, hvbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new yic(i3, excVar, D));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, hvb hvbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new ih1(i, hvbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(fhc fhcVar, boolean z) {
        boolean canScrollVertically = fhcVar.canScrollVertically(-1);
        fhcVar.g3.O(z);
        fhcVar.c0();
        if (!canScrollVertically) {
            fhcVar.f3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout k0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.akc r40, defpackage.yjc r41, byte[] r42, defpackage.xl1 r43, defpackage.hvb r44, defpackage.xp7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pyc.k0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, akc, yjc, byte[], xl1, hvb, xp7[], boolean):android.widget.LinearLayout");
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
            return ag6.M0(2131742486, null);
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

    public static SpannableStringBuilder p0(int i, long j, hvb hvbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        no2 no2Var = new no2(2131232851, 2);
        no2Var.d = false;
        no2Var.c(pl.M(16.0f));
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new jr4(lvb.z6, hvbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                ok.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface p1 = pl.p1("fonts/rmono.ttf");
            d1 = p1;
            return p1;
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
        TL_wallet.walletStakingInfo b = i75.c(this.currentAccount).b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pyc.B0():void");
    }

    public final void C0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        c D = c.D(this.currentAccount);
        b61 b61Var = this.K0;
        if (b61Var.R) {
            return;
        }
        b61Var.setLoading(true);
        D.D0(new cb1((Object) D, (Object) new xx9(this, D, (byte) 21), false, false, (byte) 3));
    }

    public final void F0(String str, c cVar, ny5 ny5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        b8 b8Var = new b8(2, this.resourceProvider, getParentActivity(), false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        b8Var.setText(currencyrate.currency);
        if (!TextUtils.isEmpty(currencyrate.translatedTitle)) {
            str2 = currencyrate.translatedTitle;
        } else {
            str2 = currencyrate.title;
        }
        b8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        TextView textView = b8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, pl.M(f), 0);
        b8Var.setChecked(equals);
        b8Var.setOnClickListener(new d05(cVar, currencyrate, ny5Var, (byte) 27));
        linearLayout.addView(b8Var, j0f.o(200, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, ny5 ny5Var) {
        TL_wallet.currencyRate currencyrate;
        pyc pycVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                vn4 vn4Var = new vn4(getParentActivity(), getResourceProvider());
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(31);
                linearLayout2.addView(vn4Var, j0f.o(200, -2));
            }
            return;
        }
        r63 r63Var = cVar2.h;
        r63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = r63Var.f();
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
            currencyrate2 = r63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(r63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    r63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            r63.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
            r63.a(linkedHashSet, kh7.s1(r63Var.a).n4.b0.f);
            r63.c(linkedHashSet, ag6.D0().y);
            r63.c(linkedHashSet, ag6.D0().z);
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
                F0(g, cVar2, ny5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            pycVar = this;
            linearLayout2.addView(new k8(getParentActivity(), pycVar.resourceProvider), j0f.o(-1, 8));
        } else {
            pycVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                pycVar.F0(g, cVar, ny5Var, linearLayout2, currencyrate8);
            }
            i5++;
            pycVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            kh7.s1(i).a2().a(o1, null, new hr0(i, new axc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new na6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
        } else {
            pl.e3(new wwc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        fhc fhcVar = this.z0[0];
        if (fhcVar != null && fhcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && fhcVar.f3.M0() >= fhcVar.g3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence J0(int i) {
        vn vnVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                vnVar = this.B0;
                f = 100.0f;
            } else {
                vnVar = this.C0;
                f = 50.0f;
            }
            jf6 jf6Var = new jf6(pl.M(f), vnVar);
            jf6Var.a(lvb.p1(0.45f, -1), lvb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(jf6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (i75.c(this.currentAccount).f()) {
            zt2.u(null, 2131742526, c41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new n2d(z));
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
            d2b d2bVar = new d2b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            d2bVar.W2 = nftitem;
            if (this.p0 != null) {
                d2bVar.X2 = new yxc(this, tL_starGiftUnique, nftitem);
                d2bVar.Y2 = new zxc(this, nftitem);
            }
            d2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(d2bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        hvb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = lvb.a7;
            int v0 = lvb.v0(i6, resourceProvider);
            int i7 = lvb.G6;
            lvb.v0(i7, resourceProvider);
            ly0 ly0Var = new ly0(1, resourceProvider, (Context) parentActivity, false);
            ly0Var.a0 = i6;
            ly0Var.o0(v0);
            ly0Var.G(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(pl.M(12.0f), pl.M(28.0f), pl.M(12.0f), pl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            bf0 bf0Var = new bf0(parentActivity);
            bf0Var.setRoundRadius(pl.M(12.0f));
            bf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232868).mutate();
            int i8 = lvb.z6;
            jwb.x(bf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            lr5 c = gn2.c(nftitem, false);
            if (c != null) {
                bf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                bf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(bf0Var, j0f.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = ag6.M0(2131742768, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            tg4.x(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, j0f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            jwb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, j0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, j0f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = pl.M(16.0f);
                int i11 = lvb.d6;
                int v02 = lvb.v0(i11, resourceProvider);
                int i12 = lvb.i6;
                int v03 = lvb.v0(i12, resourceProvider);
                fg0 i0 = lvb.i0(M, M, M, M, v02, v03, v03);
                fwb M2 = jwb.M(i11);
                fwb M3 = jwb.M(i12);
                linearLayout3.setBackground(i0);
                jwb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742494;
                } else {
                    i2 = 2131742595;
                }
                String M0 = ag6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232881;
                } else {
                    i3 = 2131232872;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = lvb.G6;
                jwb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, j0f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                tg4.x(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, j0f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, j0f.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                rqb rqbVar = new rqb(parentActivity, resourceProvider);
                int M4 = pl.M(10.0f);
                int i14 = lvb.d6;
                ShapeDrawable b0 = lvb.b0(M4, lvb.v0(i14, resourceProvider));
                fwb M5 = jwb.M(i14);
                rqbVar.setBackground(b0);
                jwb.j(rqbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    rqbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(rqbVar, j0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            b61 b61Var = new b61(resourceProvider, parentActivity, true);
            b61Var.setRoundRadius(24);
            b61Var.setText(ag6.M0(2131742654, null));
            linearLayout.addView(b61Var, j0f.o(-1, 48));
            ly0Var.N = scrollView;
            ly0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new npb(ly0Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new dya(parentActivity, (byte) 25));
            b61Var.setOnClickListener(new dya(ly0Var, (byte) 26));
            ly0Var.show();
            ly0Var.G(v0);
            pl.q3(ly0Var, v0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = d69.k(this, this.U0, new sb((byte) 14), new axc(this, (byte) 3), new wwc(this, (byte) 14));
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
                this.s0.setInterpolator(j63.h);
                this.s0.addUpdateListener(new zwc(this, (byte) 0));
                this.s0.addListener(new u7(this, f, (byte) 8));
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
        int round = Math.round(pl.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = i75.c(this.currentAccount).b();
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
            h1d h1dVar = this.o0;
            if (h1dVar != null) {
                h1dVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, j63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            wwc wwcVar = this.T0;
            pl.r(wwcVar);
            if (j > 0) {
                pl.f3(wwcVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        h1d h1dVar = this.o0;
        if (h1dVar != null) {
            h1dVar.b(false);
        }
        this.k0 = 0;
        is1 is1Var = this.x0;
        if (is1Var != null) {
            is1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        dyc dycVar = this.e;
        if (dycVar != null) {
            dycVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(rfc.m(this.S));
        this.h = arrayList.size();
        byc bycVar = this.f;
        rfc rfcVar = new rfc(-4);
        rfcVar.c = bycVar;
        rfcVar.A = -1;
        rfcVar.e = true;
        arrayList.add(rfcVar);
        arrayList.add(rfc.m(this.H0));
        if (this.c0 != null && U0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            i75 c = i75.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(rfc.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = ag6.M0(2131742591, null);
            String M02 = ag6.M0(2131742590, null);
            int i = hyc.b;
            rfc L = rfc.L(hyc.class);
            L.k = 2131232862;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = ag6.M0(2131742659, null);
            String M04 = ag6.M0(2131742658, null);
            rfc L2 = rfc.L(hyc.class);
            L2.k = 2131232860;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = ag6.M0(2131742774, null);
            String M06 = ag6.M0(2131742773, null);
            rfc L3 = rfc.L(hyc.class);
            L3.k = 2131232864;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(rfc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(rfc.k(this.i0));
            }
            arrayList.add(rfc.r(this.t0, true));
        }
        ya6 ya6Var = this.f0;
        if (ya6Var != null) {
            this.h0 = false;
            ya6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Z0() {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        b61 b61Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        b61Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(J0(0));
            this.C0.setText(J0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            dyc dycVar = this.e;
            dycVar.getClass();
            azc azcVar = new azc(dycVar);
            this.D0 = azcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(azcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) czc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ag6.M0(2131749279, null));
        gyc gycVar = this.E0;
        gyc gycVar2 = gycVar;
        if (gycVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            gycVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(gycVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        vn vnVar = this.C0;
        if (isEmpty) {
            vnVar.setText(J0(1));
        } else {
            vnVar.setText(q);
        }
        c1(this.F0);
        i75.c(this.currentAccount).g(false);
        k1();
        q65 q65Var = this.M0;
        if (q65Var != null && !q65Var.h && !q65Var.i && q65Var.m == null) {
            q65Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(n0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131742516, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            dyc dycVar = this.e;
            fxb fxbVar = this.F;
            Matrix matrix = this.I;
            if (dycVar.g(fxbVar, matrix)) {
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
                fxb fxbVar2 = this.F;
                int[] iArr = this.P;
                fxbVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float g = cq1.g(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float T1 = pl.T1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = T1;
                    int i6 = i5 + 1;
                    fArr3[i6] = pl.T1(fArr2[i6], (fArr[i6] * 0.7826087f) + g, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                dyc dycVar2 = this.e;
                Matrix matrix4 = dycVar2.c;
                Matrix matrix5 = dycVar2.e;
                Matrix matrix6 = dycVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!dycVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        dycVar2.n = true;
                        dycVar2.O.invalidate();
                    }
                }
                float T12 = pl.T1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(T12);
                this.C0.setScaleY(T12);
            }
        }
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        q65 q65Var;
        Object obj = rfcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
        } else if (rfcVar.d == -10001 && (q65Var = this.M0) != null) {
            q65Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) rfcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1() {
        fxb fxbVar;
        float i;
        boolean z;
        float f;
        dyc dycVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        dyc dycVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (fxbVar = this.F) != null && this.simpleActionBar != null) {
            fxbVar.bringToFront();
            View m = this.a.f3.m(this.h);
            wa waVar = this.a;
            if (m == null) {
                if (waVar.f3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((waVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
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
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + pl.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float T1 = pl.T1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(dycVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(T1);
            this.e.setScaleY(T1);
            this.e.setAlpha(1.0f - Utilities.l(pl.z1(i, 0.75f, 1.0f)));
            dyc dycVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            dycVar3.setVisibility(i2);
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
                float M = pl.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = wx6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        pl.r(this.T0);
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
                    width = pl.T1(width, width2, l);
                    f6 = pl.T1(f6, y, l);
                    f4 = pl.T1(f4, 1.0f, l);
                    f3 = pl.T1(f3, 1.0f, l);
                }
                this.e.setPivotX(dycVar2.getWidth() * 0.5f);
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
                pl.D2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    a1();
                } else {
                    dyc dycVar4 = this.e;
                    dycVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = dycVar4.N;
                    pl.D2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    zyc zycVar = dycVar4.P;
                    zycVar.setScaleX(1.0f);
                    zycVar.setScaleY(1.0f);
                    dycVar4.F.addView(linearLayout2, dycVar4.Q);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-pl.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        t0d t0dVar;
        if ((view instanceof h0d) && (t0dVar = this.p0) != null) {
            t0dVar.T((h0d) view);
            return true;
        }
        return false;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(lvb.G6);
        this.B0.setTextColor(pl.d2(f, -1, themedColor));
        vn vnVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = mo2.f(fArr[8], i0d.p(-7868417, 0, fArr), i0d.p(-7868417, 3, fArr));
        }
        vnVar.setTextColor(pl.d2(f, i, mo2.o(themedColor, 143)));
        azc azcVar = this.D0;
        if (azcVar != null) {
            azcVar.y = pl.d2(f, -1, getThemedColor(lvb.Fi));
        }
        gyc gycVar = this.E0;
        if (gycVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = mo2.f(fArr2[8], i0d.p(-9577217, 0, fArr2), i0d.p(-9577217, 3, fArr2));
            }
            gycVar.a = mo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final boolean canBeginSlide() {
        t0d t0dVar = this.p0;
        if ((t0dVar == null || !t0dVar.q0) && super.canBeginSlide()) {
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
        lyc lycVar = this.y0;
        if (lycVar != null) {
            lycVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        fhc[] fhcVarArr = this.z0;
        fhcVarArr[0] = null;
        fhcVarArr[1] = null;
        q65 q65Var = this.M0;
        if (q65Var != null && !q65Var.a.isEmpty()) {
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
        t0d t0dVar = this.p0;
        if (t0dVar != null) {
            t0dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        eh6 eh6Var = new eh6(this, context);
        eh6Var.addView(createView, j0f.c(-1.0f, -1));
        this.fragmentView = eh6Var;
        jwb.h(lvb.a7, getResourceProvider(), eh6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        tsa D = this.simpleActionBar.D();
        usa a = D.a(2, 2131232702);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pyc pycVar = this.b;
                switch (b) {
                    case 0:
                        pycVar.Q0();
                        return;
                    case 1:
                        pycVar.presentFragment(new efc(6, null));
                        return;
                    case 2:
                        pycVar.C0();
                        return;
                    case 3:
                        pycVar.D0();
                        return;
                    default:
                        pycVar.E0();
                        return;
                }
            }
        });
        usa a2 = D.a(1, 2131231250);
        a2.setOnClickListener(new d05(this, context, a2, (byte) 26));
        mxc mxcVar = new mxc(this, context, (byte) 1);
        this.S = mxcVar;
        mxcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(4.0f));
        ayc aycVar = new ayc(this, context);
        this.T = aycVar;
        aycVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new wwc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(ag6.M0(2131742461, null));
        this.U = l0(this.V, new wwc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new wwc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new wwc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new wwc(this, (byte) 2));
        this.c0 = new p2d(context, getResourceProvider(), new wwc(this, (byte) 3), new wwc(this, (byte) 4));
        this.S.addView(this.T, j0f.c(-2.0f, -1));
        ya6 ya6Var = new ya6(context, null);
        this.f0 = ya6Var;
        this.h0 = false;
        ya6Var.setAlpha(0.0f);
        ya6 ya6Var2 = this.f0;
        int i = lvb.z6;
        jwb.X(ya6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(ag6.M0(2131742519, null), lvb.Xc, this.resourceProvider, new yg1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, j0f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        byc bycVar = new byc(this, context, (byte) 0);
        this.g0 = bycVar;
        bycVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = lvb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = lvb.i6;
        fg0 Z = lvb.Z(themedColor, lvb.v(themedColor2, getThemedColor(i3)), 16, 16);
        fwb M = jwb.M(i2);
        fwb p = jwb.p(i2, i3);
        hvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        jwb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, j0f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = pl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232869);
        this.j0.addView(imageView, j0f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        jwb.X(textView5, lvb.q7, this.resourceProvider);
        zt2.q(16.0f, 1, 2131742616, textView5, null);
        this.j0.addView(textView5, j0f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pyc pycVar = this.b;
                switch (b) {
                    case 0:
                        pycVar.Q0();
                        return;
                    case 1:
                        pycVar.presentFragment(new efc(6, null));
                        return;
                    case 2:
                        pycVar.C0();
                        return;
                    case 3:
                        pycVar.D0();
                        return;
                    default:
                        pycVar.E0();
                        return;
                }
            }
        });
        x6f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, j0f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, j0f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        fxb fxbVar = new fxb(this, context);
        this.F = fxbVar;
        fxbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        dyc dycVar = new dyc(this, context);
        this.e = dycVar;
        dycVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pyc pycVar = this.b;
                switch (b) {
                    case 0:
                        pycVar.Q0();
                        return;
                    case 1:
                        pycVar.presentFragment(new efc(6, null));
                        return;
                    case 2:
                        pycVar.C0();
                        return;
                    case 3:
                        pycVar.D0();
                        return;
                    default:
                        pycVar.E0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        byc bycVar2 = new byc(this, context, (byte) 1);
        this.f = bycVar2;
        bycVar2.setImportantForAccessibility(2);
        eyc eycVar = new eyc(this, context);
        this.n = eycVar;
        eycVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, j0f.c(-2.0f, -1));
        eh6Var.addView(this.n, j0f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(bjc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        zvb zvbVar = new zvb((byte) 24, context, this);
        this.H0 = zvbVar;
        zvbVar.setOrientation(0);
        this.H0.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f));
        b61 b61Var = new b61(this.resourceProvider, context, true);
        b61Var.setRoundRadius(24);
        this.J0 = b61Var;
        b61Var.setText(ag6.M0(2131742796, null));
        this.H0.addView(this.J0, j0f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pyc pycVar = this.b;
                switch (b) {
                    case 0:
                        pycVar.Q0();
                        return;
                    case 1:
                        pycVar.presentFragment(new efc(6, null));
                        return;
                    case 2:
                        pycVar.C0();
                        return;
                    case 3:
                        pycVar.D0();
                        return;
                    default:
                        pycVar.E0();
                        return;
                }
            }
        });
        b61 b61Var2 = new b61(this.resourceProvider, context, true);
        b61Var2.setRoundRadius(24);
        this.K0 = b61Var2;
        b61Var2.setText(ag6.M0(2131742594, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pyc pycVar = this.b;
                switch (b) {
                    case 0:
                        pycVar.Q0();
                        return;
                    case 1:
                        pycVar.presentFragment(new efc(6, null));
                        return;
                    case 2:
                        pycVar.C0();
                        return;
                    case 3:
                        pycVar.D0();
                        return;
                    default:
                        pycVar.E0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, j0f.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        t0d t0dVar2 = new t0d(this, this.e, new dkb(this, eh6Var, (byte) 6), null);
        this.p0 = t0dVar2;
        eh6Var.addView(t0dVar2, j0f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new mxc(this, context, (byte) 0);
        is1 is1Var = new is1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new zn0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        lqc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, lvb.G6, i, i3, i2);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        mm0 l = x1e.l(this.resourceProvider);
        lqc lqcVar = this.m0;
        hm0 c = baseSimpleGlass.c.c(lqcVar, null, false);
        c.q(l);
        c.s(pl.M(20.0f));
        lqcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(pl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        h1d h1dVar = new h1d(context, this.m0, this.resourceProvider, new axc(this, (byte) 0), new axc(this, (byte) 1), new axc(this, (byte) 2));
        this.o0 = h1dVar;
        h1dVar.setClipChildren(false);
        h1d h1dVar2 = this.o0;
        hm0 c2 = baseSimpleGlass.c.c(h1dVar2, null, false);
        c2.q(l);
        c2.s(pl.M(20.0f));
        h1dVar2.y = c2;
        h1dVar2.invalidate();
        this.n0.addView(this.o0, j0f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        t0d t0dVar3 = this.p0;
        if (t0dVar3 != null) {
            childCount = viewGroup.indexOfChild(t0dVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, j0f.e(-1, 40, 48));
        R0(this.l0);
        q65 q65Var2 = this.M0;
        if (q65Var2 != null) {
            this.p0.a0(q65Var2);
        }
        this.a.j(new p6b(this, (byte) 12));
        ahc ahcVar = this.a.g3;
        ahcVar.r = false;
        ahcVar.O(false);
        lyc lycVar2 = new lyc(this);
        this.y0 = lycVar2;
        lycVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new wwc(this, (byte) 15));
        this.a.post(new wwc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = i0d.j(getThemedColor(lvb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(lvb.Fi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = i0d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = mo2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = i0d.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (i0d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (mo2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(lvb.Ji);
                }
                b61[] b61VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    b61 b61Var = b61VarArr[i4];
                    b61Var.setColor(themedColor);
                    b61Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        ahc ahcVar;
        if (i2 == this.currentAccount) {
            if (i == rt7.e4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == rt7.B3) {
                m1();
            } else if (i == rt7.g4) {
                k1();
            } else if (i == rt7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        wa waVar2 = this.a;
                        if (waVar2 != null && (ahcVar = waVar2.g3) != null) {
                            ahcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new qc((byte) 0), new o6b(this, (byte) 12));
            } else if (i == rt7.f4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (waVar = this.a) != null && waVar.g3 != null) {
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
        wa waVar = this.a;
        if (waVar != null && this.e != null) {
            float b = waVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        wa waVar = this.a;
        fhc[] fhcVarArr = this.z0;
        if (waVar != null && this.w0 != T0) {
            this.w0 = T0;
            waVar.G0();
            for (fhc fhcVar : fhcVarArr) {
                if (fhcVar != null) {
                    fhcVar.G0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new wwc(this, (byte) 16));
        }
        if (!T0) {
            for (fhc fhcVar2 : fhcVarArr) {
                if (fhcVar2 != null) {
                    g1(fhcVar2, z);
                }
            }
            mxc mxcVar = this.t0;
            if (mxcVar != null) {
                mxcVar.post(new wwc(this, (byte) 8));
                this.t0.post(new wwc(this, (byte) 9));
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        fhc fhcVar = this.z0[i];
        if (fhcVar != null) {
            wa waVar = this.a;
            if (waVar != null) {
                i2 = waVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = pl.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            wa waVar2 = this.a;
            if (waVar2 != null) {
                i4 = waVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = pl.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (fhcVar.getPaddingTop() != i7 || fhcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = fhcVar.canScrollVertically(-1);
                if (i == 1) {
                    fhcVar.setPadding(pl.M(9.0f), i7, pl.M(9.0f), i8);
                } else {
                    fhcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    fhcVar.f3.g1(0, 0);
                }
            }
        }
    }

    public final void i0(boolean z) {
        float f;
        long j;
        j63 j63Var;
        pl.r(this.T0);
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
            j63Var = new j63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            j63Var = new j63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(j63Var);
        this.S0.addUpdateListener(new zwc(this, (byte) 1));
        this.S0.addListener(new qwc(this, (byte) 1));
        this.S0.start();
    }

    public final void i1() {
        View view;
        boolean z;
        int i;
        mxc mxcVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (mxcVar = this.t0) != null) {
                this.v0 = v0;
                mxcVar.invalidate();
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
            nsa nsaVar = this.simpleActionBar;
            if (nsaVar != null) {
                i2 = nsaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + pl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + pl.M(2.0f);
                float M = (pl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        nsa nsaVar;
        if (this.F != null && (nsaVar = this.simpleActionBar) != null && (nsaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                pl.D2(this.F);
                this.simpleActionBar.addView(this.F, j0f.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new wwc(this, (byte) 16));
        }
    }

    public final void j1() {
        h1d h1dVar = this.o0;
        if (h1dVar != null && this.x0 != null && h1dVar.x != 0.0f) {
            h1dVar.x = 0.0f;
            h1dVar.c.setVisibility(8);
            h1dVar.invalidate();
        }
    }

    public final void k1() {
        wa waVar;
        ahc ahcVar;
        p2d p2dVar;
        i75 c = i75.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (p2dVar = this.c0) != null) {
            p2dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 != this.d0 && (waVar = this.a) != null && (ahcVar = waVar.g3) != null) {
            ahcVar.O(true);
        }
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(16.0f), pl.M(14.0f), pl.M(16.0f), pl.M(14.0f));
        int i = lvb.i6;
        fg0 f0 = lvb.f0(getThemedColor(i), 2, -1);
        fwb M = jwb.M(i);
        hvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        jwb.j(frameLayout, f0, null, M, resourceProvider);
        jwb.X(textView, lvb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, j0f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        jwb.s(imageView, lvb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, j0f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new bn3(runnable, (byte) 10));
        textView.setDuplicateParentStateEnabled(true);
        x6f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, j0f.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        i75 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        wwc wwcVar = this.e0;
        pl.r(wwcVar);
        if (this.b0 != null && (b = (c = i75.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            no2 no2Var = new no2(2131231962, 0);
            no2Var.d = false;
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new jr4(lvb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = ag6.V(null, null, 2131742529, spannableStringBuilder, i75.a(k));
            } else {
                V = ag6.V(null, null, 2131742528, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                pl.f3(wwcVar, 1000L);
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
        ayc aycVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        aycVar.j(frameLayout, z2, z);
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
                u65 u65Var = (u65) obj;
                if (!u65Var.e) {
                    long j2 = u65Var.c;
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
            this.X.setText(q0(2131742653, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = o4b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(q0(2131742691, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = i75.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        l1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        d69 d69Var = this.V0;
        if (d69Var != null) {
            if (z) {
                d69Var.e();
            }
            return false;
        }
        h1d h1dVar = this.o0;
        if (h1dVar != null && h1dVar.E) {
            if (z) {
                h1dVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        lyc lycVar = this.y0;
        if (lycVar != null) {
            lycVar.c();
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.G0();
        }
        fhc r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (ryc.k0.compareAndSet(false, true)) {
            ryc.l0.postRunnable(new yg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, rt7.e4);
        getNotificationCenter().b(this, rt7.B3);
        getNotificationCenter().b(this, rt7.f4);
        getNotificationCenter().b(this, rt7.g4);
        getNotificationCenter().b(this, rt7.s0);
        c D = c.D(this.currentAccount);
        q65 B = D.B();
        this.M0 = B;
        wwc wwcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(wwcVar)) {
            arrayList.add(wwcVar);
        }
        en3 en3Var = this.c1;
        if (en3Var != null) {
            en3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new en3(D, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new qc((byte) 0), new o6b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        d69 d69Var = this.V0;
        if (d69Var != null) {
            d69Var.g();
            pl.D2(this.V0);
            this.V0 = null;
        }
        pl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        t0d t0dVar = this.p0;
        if (t0dVar != null) {
            t0dVar.p();
        }
        dyc dycVar = this.e;
        if (dycVar != null) {
            dycVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        q65 q65Var = this.M0;
        if (q65Var != null) {
            q65Var.d.remove(this.O0);
        }
        X0();
        lyc lycVar = this.y0;
        if (lycVar != null) {
            lycVar.b(null);
        }
        getNotificationCenter().n(this, rt7.e4);
        getNotificationCenter().n(this, rt7.B3);
        getNotificationCenter().n(this, rt7.f4);
        getNotificationCenter().n(this, rt7.g4);
        getNotificationCenter().n(this, rt7.s0);
        pl.r(this.e0);
        pl.D2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        en3 en3Var = this.c1;
        if (en3Var != null) {
            en3Var.run();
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
        ya6 ya6Var = this.f0;
        if (ya6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ya6Var.getLayoutParams();
            layoutParams.bottomMargin = pl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        d69 d69Var = this.V0;
        if (d69Var != null) {
            d69Var.g();
            pl.D2(this.V0);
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
            alertDialog$Builder.a.U = pl.U2(ag6.M0(2131746177, null));
            alertDialog$Builder.j(ag6.M0(2131746974, null), new xwc(this));
            alertDialog$Builder.g(ag6.M0(2131751729, null), null);
            int i2 = lvb.L5;
            alertDialog$Builder.l(2131624119, 72, lvb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.post(new wwc(this, (byte) 15));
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
            dyc dycVar = this.e;
            if (dycVar != null && this.J0 != null && this.K0 != null) {
                d1(dycVar.getStickerStyle());
            }
            ya6 ya6Var = this.f0;
            if (ya6Var != null) {
                ya6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            ayc aycVar = this.T;
            if (aycVar != null) {
                aycVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null && nsaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(pl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, j0f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        nsa nsaVar2 = this.simpleActionBar;
        if (nsaVar2 != null) {
            nsaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(pl.M(20.0f));
        }
        getBaseSimpleGlass().o = new ks0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        no2 no2Var = new no2(2131231962, 0);
        no2Var.d = false;
        spannableStringBuilder.setSpan(no2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new jr4(lvb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ag6.V(null, null, i, spannableStringBuilder);
    }

    public final fhc r0() {
        View currentView;
        if (t0()) {
            is1 is1Var = this.x0;
            if (is1Var == null) {
                currentView = null;
            } else {
                currentView = is1Var.getCurrentView();
            }
            if (currentView instanceof fhc) {
                return (fhc) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        mxc mxcVar;
        if (!this.w0 && (mxcVar = this.t0) != null && mxcVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            wa waVar = this.a;
            if (parent == waVar.f3.m(waVar.g3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u0() {
        View m;
        wa waVar = this.a;
        if (waVar != null && (m = waVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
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
        mxc mxcVar = this.t0;
        if (mxcVar != null && this.a != null && (mxcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void y0(Context context, usa usaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final ny5 L = ny5.L(this, view);
        L.d0(0.0f, -pl.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        ny5 M = L.M();
        M.b(2131231246, ag6.M0(2131742784, null), new oo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        cxc cxcVar = new cxc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, j0f.o(-1, 350));
        L.b(2131232848, ag6.M0(2131742740, null), new hyb(cxcVar, L, M, (byte) 25), false);
        b8 B = L.B();
        r63 r63Var = D.h;
        String i = r63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new jf6(pl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (r63Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final cxc cxcVar2 = new cxc(D, new boolean[]{z}, B, cxcVar);
        this.Y0.add(cxcVar2);
        cxcVar.run();
        L.b(2131232866, ag6.M0(2131747331, null), new Runnable(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ny5 ny5Var = L;
                pyc pycVar = this.b;
                pycVar.getClass();
                switch (b) {
                    case 0:
                        ny5Var.v();
                        pycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        ny5Var.v();
                        pycVar.presentFragment(new c1d());
                        return;
                    case 2:
                        ny5Var.v();
                        pycVar.presentFragment(new chc());
                        return;
                    default:
                        ny5Var.v();
                        pyc.N0(pycVar.getParentActivity(), pycVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232859, ag6.M0(2131742671, null), new Runnable(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ny5 ny5Var = L;
                pyc pycVar = this.b;
                pycVar.getClass();
                switch (b) {
                    case 0:
                        ny5Var.v();
                        pycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        ny5Var.v();
                        pycVar.presentFragment(new c1d());
                        return;
                    case 2:
                        ny5Var.v();
                        pycVar.presentFragment(new chc());
                        return;
                    default:
                        ny5Var.v();
                        pyc.N0(pycVar.getParentActivity(), pycVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232839, ag6.M0(2131742748, null), new Runnable(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ny5 ny5Var = L;
                pyc pycVar = this.b;
                pycVar.getClass();
                switch (b) {
                    case 0:
                        ny5Var.v();
                        pycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        ny5Var.v();
                        pycVar.presentFragment(new c1d());
                        return;
                    case 2:
                        ny5Var.v();
                        pycVar.presentFragment(new chc());
                        return;
                    default:
                        ny5Var.v();
                        pyc.N0(pycVar.getParentActivity(), pycVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232852, ag6.M0(2131742459, null), new Runnable(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ny5 ny5Var = L;
                pyc pycVar = this.b;
                pycVar.getClass();
                switch (b) {
                    case 0:
                        ny5Var.v();
                        pycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        ny5Var.v();
                        pycVar.presentFragment(new c1d());
                        return;
                    case 2:
                        ny5Var.v();
                        pycVar.presentFragment(new chc());
                        return;
                    default:
                        ny5Var.v();
                        pyc.N0(pycVar.getParentActivity(), pycVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        wsa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(pl.M(20.0f));
            ViewGroup viewGroup = L.G;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                nsa nsaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                wsa menuOverlay = nsaVar.getMenuOverlay();
                if (menuOverlay != null && usaVar.getParent() == nsaVar.d) {
                    menuOverlay.f(nsaVar, usaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ay0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final pyc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            cxc cxcVar3 = cxcVar2;
                            pyc pycVar = this.b;
                            switch (b) {
                                case 0:
                                    pycVar.Y0.remove(cxcVar3);
                                    return;
                                default:
                                    pycVar.Y0.remove(cxcVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final pyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                cxc cxcVar3 = cxcVar2;
                pyc pycVar = this.b;
                switch (b) {
                    case 0:
                        pycVar.Y0.remove(cxcVar3);
                        return;
                    default:
                        pycVar.Y0.remove(cxcVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        l11.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
