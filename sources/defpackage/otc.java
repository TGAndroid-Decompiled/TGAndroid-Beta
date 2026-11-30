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
public final class otc extends ecc implements ap7 {
    public static Typeface Y0;
    public float A0;
    public float B0;
    public drb C0;
    public float D0;
    public View E;
    public d51 E0;
    public isb F;
    public d51 F0;
    public boolean G;
    public b G0;
    public u35 H0;
    public boolean I0;
    public View K0;
    public float L0;
    public float M0;
    public ValueAnimator N0;
    public doa P0;
    public q19 Q0;
    public int R0;
    public msc S;
    public zsc T;
    public FrameLayout U;
    public SpannableString U0;
    public TextView V;
    public boolean V0;
    public FrameLayout W;
    public boolean W0;
    public TextView X;
    public rl3 X0;
    public FrameLayout Y;
    public TextView Z;
    public s76 a0;
    public atc b0;
    public boolean c0;
    public FrameLayout d0;
    public ctc e;
    public FrameLayout e0;
    public atc f;
    public boolean g0;
    public int h;
    public llc h0;
    public FrameLayout i0;
    public hwc j0;
    public tvc k0;
    public float m0;
    public dtc n;
    public ValueAnimator n0;
    public msc o0;
    public int p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public boolean s;
    public kr1 s0;
    public ktc t0;
    public LinearLayout v0;
    public hn w0;
    public hn x0;
    public FrameLayout y;
    public ytc y0;
    public ftc z0;
    public final pxa w = new pxa(this, (byte) 14);
    public final qt3 x = new qt3(this, (byte) 3);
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
    public int f0 = 0;
    public String l0 = "";
    public final hcc[] u0 = new hcc[2];
    public final wrc J0 = new wrc(this, (byte) 0);
    public final wrc O0 = new wrc(this, (byte) 1);
    public final CharSequence[] S0 = new CharSequence[2];
    public final HashSet T0 = new HashSet();

    public static void H0(Context context, int i, TL_wallet.walletTransaction wallettransaction, bfc bfcVar, zec zecVar, byte[] bArr, yk1 yk1Var, kqb kqbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        um7[] um7VarArr;
        View[] viewArr;
        zec zecVar2;
        LinearLayout i0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                kxa kxaVar = new kxa(context, i, 0L, kqbVar, null);
                kxaVar.d3 = wallettransaction;
                fv7 c = fv7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                kxaVar.a2.setStatusPill(str);
                kxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                kxaVar.show();
                return;
            }
        }
        boolean z = true;
        um7[] um7VarArr2 = new um7[1];
        View[] viewArr2 = new View[1];
        b G = c.C(i).G();
        ArrayList arrayList = new ArrayList(G.c);
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (arrayList.get(i2) == wallettransaction || c.w0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (bfcVar == null && yk1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232747).getPadding(rect);
            viewArr = viewArr2;
            ?? pscVar = new psc(context, kqbVar, arrayList, G, i, rect, viewArr);
            pscVar.setPosition(i2);
            um7VarArr = um7VarArr2;
            pscVar.setAdapter(new qsc(arrayList, context, kqbVar, rect, i, um7VarArr2));
            zecVar2 = zecVar;
            i0 = pscVar;
        } else {
            um7VarArr = um7VarArr2;
            viewArr = viewArr2;
            zecVar2 = zecVar;
            i0 = i0(context, i, wallettransaction, bfcVar, zecVar, bArr, yk1Var, kqbVar, um7VarArr, false);
        }
        um7[] um7VarArr3 = um7VarArr;
        rsc rscVar = new rsc(context, i0, kqbVar, i0, viewArr, context);
        um7VarArr3[0] = rscVar;
        if ((i0 instanceof mlc) && zecVar2 != null) {
            rscVar.n(new fmc(zecVar2, wallettransaction, (byte) 14));
        }
        um7 um7Var = um7VarArr3[0];
        if (bfcVar == null) {
            z = false;
        }
        um7Var.w0(z);
        um7 um7Var2 = um7VarArr3[0];
        um7Var2.T0 = false;
        um7Var2.show();
    }

    public static void J0(Context context, kqb kqbVar) {
        nx0 h = ck9.h(1, kqbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(16.0f);
        int i = pqb.h5;
        Drawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        frameLayout.setBackground(b0);
        nrb.j(frameLayout, b0, M2, null, kqbVar);
        frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, que.c(-2.0f, -1));
        linearLayout.addView(new uuc(160, context, false), que.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131742739, null));
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(sc6.M0(2131742738, null));
        int i2 = pqb.z6;
        nrb.X(m, i2, kqbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(m, que.t(-1, -2, 1, 0, 0, 0, 24));
        htc htcVar = new htc(context, kqbVar);
        htcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        htcVar.a(2131232857, sc6.M0(2131742642, null), sc6.M0(2131742641, null));
        linearLayout.addView(htcVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        htc htcVar2 = new htc(context, kqbVar);
        htcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        htcVar2.a(2131232855, sc6.M0(2131742710, null), sc6.M0(2131742709, null));
        linearLayout.addView(htcVar2, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        htc htcVar3 = new htc(context, kqbVar);
        htcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        htcVar3.a(2131232859, sc6.M0(2131742825, null), sc6.M0(2131742824, null));
        linearLayout.addView(htcVar3, que.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        d51 i3 = mqb.i(24, kqbVar, context, true);
        i3.setText(sc6.M0(2131742743, null));
        linearLayout.addView(i3, que.t(-1, 48, 1, 0, 0, 0, 0));
        g1f.b(i3, 0.02f, 1.1f);
        s76 s76Var = new s76(context, null);
        nrb.X(s76Var, i2, kqbVar);
        s76Var.setTextSize(1, 13.0f);
        s76Var.setGravity(17);
        s76Var.setText(T0(sc6.M0(2131742629, null), pqb.Xc, kqbVar, new zf1(context, (byte) 25)));
        linearLayout.addView(s76Var, que.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.O = frameLayout;
        nx0[] nx0VarArr = {h};
        nx0VarArr[0].r0(true);
        nx0VarArr[0].J();
        i3.setOnClickListener(new g5(nx0VarArr, (byte) 9));
        nx0VarArr[0].show();
    }

    public static void K0(int i, kqb kqbVar, Context context) {
        c C = c.C(i);
        if (C.M()) {
            String x = C.x();
            if (TextUtils.isEmpty(x)) {
                return;
            }
            L0(context, i, x, true, null, kqbVar);
        }
    }

    public static void L0(Context context, final int i, String str, final boolean z, final a88 a88Var, final kqb kqbVar) {
        int i2;
        final nx0 nx0Var = new nx0(1, kqbVar, context, false);
        nx0Var.s0(-12207881);
        nx0Var.K(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new ntc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, que.f(-2.0f, -1, 55, gl.M(12.0f), gl.M(30.0f), gl.M(12.0f), gl.M(12.0f) + gl.n));
        mtc mtcVar = new mtc(context, str);
        if (!z) {
            mtcVar.b.setText(sc6.M0(2131746219, null));
        }
        linearLayout.addView(mtcVar, que.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131742664, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(textView, que.t(-1, -2, 1, 24, 0, 24, 20));
        final d51 d51Var = new d51(null, context, true);
        d51Var.setRoundRadius(24);
        d51Var.setColor(-1);
        d51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new fn2(2131232835, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131742823, null));
        } else {
            fn2 fn2Var = new fn2(2131231963, 0);
            fn2Var.c(gl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131742640, null));
        }
        d51Var.setText(spannableStringBuilder);
        linearLayout.addView(d51Var, que.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (a88Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            d51Var.setVisibility(i2);
        }
        View k = me4.k(context, 2131231275);
        k.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        k.setContentDescription(sc6.M0(2131751998, null));
        g1f.a(k);
        frameLayout.addView(k, que.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        nx0Var.O = frameLayout;
        nx0Var.x = true;
        nx0Var.v0 = false;
        nx0Var.w0 = false;
        nx0Var.K(-12207881);
        k.setOnClickListener(new qg(nx0Var, (byte) 7));
        mtcVar.f = new zu2(str, (byte) 8);
        nx0Var.show();
        nx0Var.y0(-12207881);
        gl.p3(nx0Var, -12207881, false, null);
        gl.j3(nx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && nx0Var.getWindow() != null) {
            nx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        d51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                nx0 nx0Var2 = nx0Var;
                if (!z2) {
                    nx0Var2.dismiss();
                    a88Var.run();
                    return;
                }
                d51 d51Var2 = d51Var;
                if (d51Var2.R) {
                    return;
                }
                d51Var2.setLoading(true);
                asc ascVar = new asc(d51Var2, nx0Var2, kqbVar, (byte) 0);
                int i3 = i;
                c C = c.C(i3);
                C.A0(new gsc(i3, ascVar, C, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder T0(String str, int i, kqb kqbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jg1(i, kqbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void b1(hcc hccVar, boolean z) {
        boolean canScrollVertically = hccVar.canScrollVertically(-1);
        hccVar.g3.O(z);
        hccVar.c0();
        if (!canScrollVertically) {
            hccVar.f3.g1(0, 0);
        }
    }

    public static Uri g1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (u0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String h1(Uri uri) {
        if (u0(uri.getHost())) {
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

    public static android.widget.LinearLayout i0(final android.content.Context r39, int r40, org.telegram.tgnet.tl.TL_wallet.walletTransaction r41, defpackage.bfc r42, defpackage.zec r43, byte[] r44, defpackage.yk1 r45, defpackage.kqb r46, defpackage.um7[] r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.otc.i0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, bfc, zec, byte[], yk1, kqb, um7[], boolean):android.widget.LinearLayout");
    }

    public static String l0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence m0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return sc6.M0(2131742596, null);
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

    public static SpannableStringBuilder n0(int i, long j, kqb kqbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        fn2 fn2Var = new fn2(2131232846, 2);
        fn2Var.d = false;
        fn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        spannableStringBuilder.append((CharSequence) stripTrailingZeros.toPlainString());
        CharSequence q = c.C(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new fp4(pqb.z6, kqbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface q0(Context context) {
        Typeface typeface = Y0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                fk.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                Y0 = build;
                return build;
            }
            Typeface o1 = gl.o1("fonts/rmono.ttf");
            Y0 = o1;
            return o1;
        }
        return typeface;
    }

    public static boolean u0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean w0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && u0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && h1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        K0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void B0() {
        c C = c.C(this.currentAccount);
        d51 d51Var = this.F0;
        if (d51Var.R) {
            return;
        }
        d51Var.setLoading(true);
        C.A0(new da1((Object) C, (Object) new tw9(this, C, (byte) 20), false, false, (byte) 3));
    }

    public final void C0(String str, c cVar, gv5 gv5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        a8Var.setText(currencyrate.currency);
        if (!TextUtils.isEmpty(currencyrate.translatedTitle)) {
            str2 = currencyrate.translatedTitle;
        } else {
            str2 = currencyrate.title;
        }
        a8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        TextView textView = a8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, gl.M(f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new ix4(cVar, currencyrate, gv5Var, (byte) 27));
        linearLayout.addView(a8Var, que.o(200, -2));
    }

    public final void D0(LinearLayout linearLayout, c cVar, gv5 gv5Var) {
        TL_wallet.currencyRate currencyrate;
        otc otcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                pl4 pl4Var = new pl4(getParentActivity(), getResourceProvider());
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(31);
                linearLayout2.addView(pl4Var, que.o(200, -2));
            }
            return;
        }
        b53 b53Var = cVar2.h;
        b53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = b53Var.f();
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
            currencyrate2 = b53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(b53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    b53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            b53.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            b53.a(linkedHashSet, ce7.s1(b53Var.a).l4.Z.f);
            b53.c(linkedHashSet, sc6.D0().y);
            b53.c(linkedHashSet, sc6.D0().z);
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
                C0(g, cVar2, gv5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            otcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), otcVar.resourceProvider), que.o(-1, 8));
        } else {
            otcVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                otcVar.C0(g, cVar, gv5Var, linearLayout2, currencyrate8);
            }
            i5++;
            otcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void E0(String str) {
        Uri g1 = g1(str);
        String h1 = h1(g1);
        if (h1 != null) {
            int i = this.currentAccount;
            ce7.s1(i).a2().a(h1, null, new jq0(i, new zrc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new h76((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(g1)) {
        } else {
            gl.d3(new wrc(this, (byte) 9));
        }
    }

    public final void F0() {
        b bVar;
        hcc hccVar = this.u0[0];
        if (hccVar != null && hccVar.H && (bVar = this.G0) != null && !bVar.k && !bVar.h && hccVar.f3.M0() >= hccVar.g3.E.size() - 3) {
            this.G0.h();
        }
    }

    public final CharSequence G0(int i) {
        hn hnVar;
        float f;
        CharSequence[] charSequenceArr = this.S0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                hnVar = this.w0;
                f = 100.0f;
            } else {
                hnVar = this.x0;
                f = 50.0f;
            }
            cc6 cc6Var = new cc6(gl.M(f), hnVar);
            cc6Var.a(pqb.p1(0.45f, -1), pqb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(cc6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void I0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            kxa kxaVar = new kxa(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            kxaVar.a3 = nftitem;
            if (this.k0 != null) {
                kxaVar.b3 = new xsc(this, tL_starGiftUnique, nftitem);
                kxaVar.c3 = new ysc(this, nftitem);
            }
            kxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(kxaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        kqb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = pqb.a7;
            int v0 = pqb.v0(i6, resourceProvider);
            int i7 = pqb.G6;
            pqb.v0(i7, resourceProvider);
            nx0 nx0Var = new nx0(1, resourceProvider, (Context) parentActivity, false);
            nx0Var.b0 = i6;
            nx0Var.s0(v0);
            nx0Var.K(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(gl.M(12.0f), gl.M(28.0f), gl.M(12.0f), gl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(gl.M(12.0f));
            de0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232863).mutate();
            int i8 = pqb.z6;
            nrb.x(de0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            io5 c = yl2.c(nftitem, false);
            if (c != null) {
                de0Var.n(c, "120_120", mutate, nftitem);
            } else {
                de0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(de0Var, que.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = sc6.M0(2131742819, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            me4.w(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, que.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            nrb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, que.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, que.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = gl.M(16.0f);
                int i11 = pqb.d6;
                int v02 = pqb.v0(i11, resourceProvider);
                int i12 = pqb.i6;
                int v03 = pqb.v0(i12, resourceProvider);
                hf0 i0 = pqb.i0(M, M, M, M, v02, v03, v03);
                jrb M2 = nrb.M(i11);
                jrb M3 = nrb.M(i12);
                linearLayout3.setBackground(i0);
                nrb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742604;
                } else {
                    i2 = 2131742646;
                }
                String M0 = sc6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232876;
                } else {
                    i3 = 2131232867;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = pqb.G6;
                nrb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, que.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                me4.w(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, que.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, que.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                xlb xlbVar = new xlb(parentActivity, resourceProvider);
                int M4 = gl.M(10.0f);
                int i14 = pqb.d6;
                ShapeDrawable b0 = pqb.b0(M4, pqb.v0(i14, resourceProvider));
                jrb M5 = nrb.M(i14);
                xlbVar.setBackground(b0);
                nrb.j(xlbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    xlbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(xlbVar, que.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            d51 d51Var = new d51(resourceProvider, parentActivity, true);
            d51Var.setRoundRadius(24);
            d51Var.setText(sc6.M0(2131742705, null));
            linearLayout.addView(d51Var, que.o(-1, 48));
            nx0Var.O = scrollView;
            nx0Var.T0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new slb(nx0Var, nftitem, (byte) 17));
            linearLayout2.getChildAt(1).setOnClickListener(new ava(parentActivity, (byte) 24));
            d51Var.setOnClickListener(new ava(nx0Var, (byte) 25));
            nx0Var.show();
            nx0Var.K(v0);
            gl.p3(nx0Var, v0, false, null);
        }
    }

    public final void M0() {
        if (getParentActivity() != null && this.Q0 == null && this.P0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Q0 = q19.k(this, this.P0, new rb((byte) 14), new zrc(this, (byte) 3), new wrc(this, (byte) 7));
            }
        }
    }

    public final void N0(boolean z) {
        float f;
        boolean z2;
        this.g0 = z;
        if (!z) {
            this.f0 = 0;
        }
        if (this.s0 != null && this.i0 != null) {
            if (!z) {
                this.j0.b(false);
                this.s0.setPosition(0);
            }
            e1();
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                this.n0 = null;
                valueAnimator.cancel();
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.o0.isAttachedToWindow() && this.o0.isLaidOut()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                this.s0.m(false);
            }
            if (z2 && this.m0 != f) {
                this.i0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m0, f);
                this.n0 = ofFloat;
                ofFloat.setDuration(250L);
                this.n0.setInterpolator(t43.h);
                this.n0.addUpdateListener(new yrc(this, (byte) 0));
                this.n0.addListener(new t7(this, f, (byte) 8));
                this.n0.start();
            } else {
                O0(f);
                this.s0.m(false);
            }
            if (this.a != null && this.r0 != P0()) {
                a1(false);
            }
        }
    }

    public final void O0(float f) {
        this.m0 = f;
        this.i0.setAlpha(f);
        d1();
        int round = Math.round(gl.M(46.0f) * f);
        if (this.p0 != round) {
            this.p0 = round;
            c1(0);
            c1(1);
        }
    }

    public final boolean P0() {
        b bVar;
        if (!this.g0 && (bVar = this.G0) != null && bVar.c.isEmpty()) {
            b bVar2 = this.G0;
            if (!bVar2.k && bVar2.h) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0(long j) {
        if (this.a != null) {
            hwc hwcVar = this.j0;
            if (hwcVar != null) {
                hwcVar.a();
            }
            if (this.M0 <= 0.0f && s0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.F0();
                if (top < 0) {
                    this.a.z0(0, top, t43.h);
                    return;
                }
                return;
            }
            this.a.F0();
            g0(true);
            wrc wrcVar = this.O0;
            gl.r(wrcVar);
            if (j > 0) {
                gl.e3(wrcVar, j + 260);
            }
        }
    }

    public final void R0() {
        this.I0 = false;
        hwc hwcVar = this.j0;
        if (hwcVar != null) {
            hwcVar.b(false);
        }
        this.f0 = 0;
        kr1 kr1Var = this.s0;
        if (kr1Var != null) {
            kr1Var.setPosition(0);
        }
    }

    public final void S0() {
        this.s = false;
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.setAdditionalTilt(0.0f);
        }
    }

    public final void U0() {
        boolean z;
        c C = c.C(this.currentAccount);
        f1();
        d51 d51Var = this.F0;
        if (C.M() && C.e()) {
            z = true;
        } else {
            z = false;
        }
        d51Var.setEnabled(z);
        if (!C.M()) {
            this.w0.setText(G0(0));
            this.x0.setText(G0(1));
            return;
        }
        long z2 = C.z();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.U0 == null) {
            this.U0 = new SpannableString("G");
            ctc ctcVar = this.e;
            ctcVar.getClass();
            ytc ytcVar = new ytc(ctcVar);
            this.y0 = ytcVar;
            SpannableString spannableString = this.U0;
            spannableString.setSpan(ytcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.U0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) auc.e(z2));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) sc6.M0(2131749279, null));
        ftc ftcVar = this.z0;
        ftc ftcVar2 = ftcVar;
        if (ftcVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.z0 = characterStyle;
            ftcVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(ftcVar2, length, spannableStringBuilder.length(), 33);
        this.w0.setText(spannableStringBuilder);
        CharSequence q = c.C(this.currentAccount).q(z2, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        hn hnVar = this.x0;
        if (isEmpty) {
            hnVar.setText(G0(1));
        } else {
            hnVar.setText(q);
        }
        X0(this.A0);
        u35 u35Var = this.H0;
        if (u35Var != null && !u35Var.h && !u35Var.i && u35Var.m == null) {
            u35Var.e();
        }
        String x = C.x();
        if (!TextUtils.isEmpty(x)) {
            this.e.setCardNumber(l0(x.toUpperCase()));
        }
    }

    public final void V0() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            ctc ctcVar = this.e;
            isb isbVar = this.F;
            Matrix matrix = this.I;
            if (ctcVar.g(isbVar, matrix)) {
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
                isb isbVar2 = this.F;
                int[] iArr = this.P;
                isbVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.A0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float v = dp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float S1 = gl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.A0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = S1;
                    int i6 = i5 + 1;
                    fArr3[i6] = gl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.A0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                ctc ctcVar2 = this.e;
                Matrix matrix4 = ctcVar2.c;
                Matrix matrix5 = ctcVar2.e;
                Matrix matrix6 = ctcVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!ctcVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        ctcVar2.n = true;
                        ctcVar2.O.invalidate();
                    }
                }
                float S12 = gl.S1(1.0f, 1.0952381f, this.A0);
                this.x0.setPivotX(0.0f);
                this.x0.setPivotY(0.0f);
                this.x0.setScaleX(S12);
                this.x0.setScaleY(S12);
            }
        }
    }

    public final void W0() {
        isb isbVar;
        float i;
        boolean z;
        float f;
        ctc ctcVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        ctc ctcVar2;
        if (this.a != null && this.e != null && this.v0 != null && this.E != null && (isbVar = this.F) != null && this.simpleActionBar != null) {
            isbVar.bringToFront();
            View m = this.a.f3.m(this.h);
            va vaVar = this.a;
            if (m == null) {
                if (vaVar.f3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((vaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
            }
            this.B0 = i;
            int i3 = (this.M0 > 0.0f ? 1 : (this.M0 == 0.0f ? 0 : -1));
            if (i3 <= 0 && this.L0 <= 0.0f) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (i3 > 0) {
                    i = 0.0f;
                } else {
                    i = (1.0f - this.L0) * i;
                }
            }
            this.A0 = i;
            Z0();
            if (m != null) {
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + gl.M(24.0f)) * this.A0;
            } else {
                f = 0.0f;
            }
            float S1 = gl.S1(1.0f, 0.8f, this.A0);
            this.e.setPivotX(ctcVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(S1);
            this.e.setScaleY(S1);
            this.e.setAlpha(1.0f - Utilities.l(gl.y1(i, 0.75f, 1.0f)));
            ctc ctcVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            ctcVar3.setVisibility(i2);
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
                if (this.M0 == 0.0f) {
                    z3 = r16;
                } else {
                    z3 = false;
                }
                float f3 = this.L0;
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
                float M = gl.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = uv6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        gl.r(this.O0);
                        ValueAnimator valueAnimator = this.N0;
                        if (valueAnimator != null) {
                            this.N0 = null;
                            valueAnimator.cancel();
                        }
                        this.L0 = 0.0f;
                        this.M0 = 0.0f;
                        W0();
                        return;
                    }
                    width = gl.S1(width, width2, l);
                    f6 = gl.S1(f6, y, l);
                    f4 = gl.S1(f4, 1.0f, l);
                    f3 = gl.S1(f3, 1.0f, l);
                }
                this.e.setPivotX(ctcVar2.getWidth() * 0.5f);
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
            if (this.G != z2 && (linearLayout = this.v0) != null) {
                Rect rect = this.H;
                if (z2) {
                    if (linearLayout.getWidth() != 0 && this.v0.getHeight() != 0) {
                        rect.set(this.v0.getLeft(), this.v0.getTop(), this.v0.getRight(), this.v0.getBottom());
                    }
                }
                this.e.setOnFrontContentPresented(null);
                gl.C2(this.v0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.v0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.v0.layout(0, 0, rect.width(), rect.height());
                    V0();
                } else {
                    ctc ctcVar4 = this.e;
                    ctcVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = ctcVar4.N;
                    gl.C2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    xtc xtcVar = ctcVar4.P;
                    xtcVar.setScaleX(1.0f);
                    xtcVar.setScaleY(1.0f);
                    ctcVar4.F.addView(linearLayout2, ctcVar4.Q);
                    this.v0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    V0();
                }
                this.F.invalidate();
            }
            X0(i);
            if (this.G) {
                V0();
            }
            float f7 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f7);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-gl.M(8.0f)));
            }
        }
    }

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        c C = c.C(this.currentAccount);
        f1();
        arrayList.add(tac.m(this.S));
        this.h = arrayList.size();
        atc atcVar = this.f;
        tac tacVar = new tac(-4);
        tacVar.c = atcVar;
        tacVar.A = -1;
        tacVar.e = true;
        arrayList.add(tacVar);
        arrayList.add(tac.m(this.C0));
        boolean P0 = P0();
        this.r0 = P0;
        if (P0) {
            String M0 = sc6.M0(2131742642, null);
            String M02 = sc6.M0(2131742641, null);
            int i = gtc.b;
            tac K = tac.K(gtc.class);
            K.k = 2131232857;
            K.m = M0;
            K.n = M02;
            arrayList.add(K);
            String M03 = sc6.M0(2131742710, null);
            String M04 = sc6.M0(2131742709, null);
            tac K2 = tac.K(gtc.class);
            K2.k = 2131232855;
            K2.m = M03;
            K2.n = M04;
            arrayList.add(K2);
            String M05 = sc6.M0(2131742825, null);
            String M06 = sc6.M0(2131742824, null);
            tac K3 = tac.K(gtc.class);
            K3.k = 2131232859;
            K3.m = M05;
            K3.n = M06;
            arrayList.add(K3);
            arrayList.add(tac.m(this.b0));
        } else if (this.o0 != null) {
            if (this.V0 && !this.W0 && C.z() > 500000000) {
                arrayList.add(tac.k(this.d0));
            }
            msc mscVar = this.o0;
            tac tacVar2 = new tac(-3);
            tacVar2.c = mscVar;
            tacVar2.A = 0;
            tacVar2.z = 1;
            arrayList.add(tacVar2);
        }
        s76 s76Var = this.a0;
        if (s76Var != null) {
            this.c0 = false;
            s76Var.animate().cancel();
            this.a0.setAlpha(0.0f);
            this.a0.setVisibility(4);
        }
    }

    public final void X0(float f) {
        int themedColor = getThemedColor(pqb.G6);
        this.w0.setTextColor(gl.c2(f, -1, themedColor));
        hn hnVar = this.x0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = en2.f(fArr[8], ivc.p(-7868417, 0, fArr), ivc.p(-7868417, 3, fArr));
        }
        hnVar.setTextColor(gl.c2(f, i, en2.o(themedColor, 143)));
        ytc ytcVar = this.y0;
        if (ytcVar != null) {
            ytcVar.y = gl.c2(f, -1, getThemedColor(pqb.Fi));
        }
        ftc ftcVar = this.z0;
        if (ftcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = en2.f(fArr2[8], ivc.p(-9577217, 0, fArr2), ivc.p(-9577217, 3, fArr2));
            }
            ftcVar.a = en2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.w0.invalidate();
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131742626, null);
    }

    public final void Y0(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.E0 != null && this.F0 != null) {
            float f2 = ivc.j(getThemedColor(pqb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(pqb.Fi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = ivc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = en2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = ivc.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (ivc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.R0) {
                this.R0 = themedColor;
                if (en2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(pqb.Ji);
                }
                d51[] d51VarArr = {this.E0, this.F0};
                for (int i4 = 0; i4 < 2; i4++) {
                    d51 d51Var = d51VarArr[i4];
                    d51Var.setColor(themedColor);
                    d51Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final void Z(tac tacVar, View view) {
        u35 u35Var;
        Object obj = tacVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            I0((TL_wallet.nftItem) obj);
        } else if (tacVar.d == -10001 && (u35Var = this.H0) != null) {
            u35Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            H0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) tacVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void Z0() {
        va vaVar = this.a;
        if (vaVar != null && this.e != null) {
            float b = vaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.A0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.A0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.A0, 0.33000001311302185d)));
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        tvc tvcVar;
        if ((view instanceof hvc) && (tvcVar = this.k0) != null) {
            tvcVar.T((hvc) view);
            return true;
        }
        return false;
    }

    public final void a1(boolean z) {
        boolean P0 = P0();
        va vaVar = this.a;
        hcc[] hccVarArr = this.u0;
        if (vaVar != null && this.r0 != P0) {
            this.r0 = P0;
            vaVar.F0();
            for (hcc hccVar : hccVarArr) {
                if (hccVar != null) {
                    hccVar.F0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new wrc(this, (byte) 6));
        }
        if (!P0) {
            for (hcc hccVar2 : hccVarArr) {
                if (hccVar2 != null) {
                    b1(hccVar2, z);
                }
            }
            msc mscVar = this.o0;
            if (mscVar != null) {
                mscVar.post(new wrc(this, (byte) 2));
                this.o0.post(new wrc(this, (byte) 3));
            }
        }
    }

    public final void c1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        hcc hccVar = this.u0[i];
        if (hccVar != null) {
            va vaVar = this.a;
            if (vaVar != null) {
                i2 = vaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.p0;
            if (i == 1) {
                i3 = gl.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            va vaVar2 = this.a;
            if (vaVar2 != null) {
                i4 = vaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = gl.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (hccVar.getPaddingTop() != i7 || hccVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = hccVar.canScrollVertically(-1);
                if (i == 1) {
                    hccVar.setPadding(gl.M(9.0f), i7, gl.M(9.0f), i8);
                } else {
                    hccVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    hccVar.f3.g1(0, 0);
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        tvc tvcVar = this.k0;
        if ((tvcVar == null || !tvcVar.q0) && super.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int childCount;
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        S0();
        ktc ktcVar = this.t0;
        if (ktcVar != null) {
            ktcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.o0 = null;
        this.s0 = null;
        hcc[] hccVarArr = this.u0;
        hccVarArr[0] = null;
        hccVarArr[1] = null;
        u35 u35Var = this.H0;
        if (u35Var != null && !u35Var.a.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (!z) {
            this.f0 = 0;
        } else if (this.I0) {
            this.f0 = 1;
        }
        tvc tvcVar = this.k0;
        if (tvcVar != null) {
            tvcVar.p();
        }
        this.k0 = null;
        View createView = super.createView(context);
        wd6 wd6Var = new wd6(this, context);
        wd6Var.addView(createView, que.c(-1.0f, -1));
        this.fragmentView = wd6Var;
        nrb.h(pqb.a7, getResourceProvider(), wd6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        coa v = this.simpleActionBar.v();
        doa a = v.a(2, 2131232697);
        this.P0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                otc otcVar = this.b;
                switch (b) {
                    case 0:
                        otcVar.M0();
                        return;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        return;
                    case 2:
                        otcVar.z0();
                        return;
                    case 3:
                        otcVar.A0();
                        return;
                    default:
                        otcVar.B0();
                        return;
                }
            }
        });
        doa a2 = v.a(1, 2131231250);
        a2.setOnClickListener(new ix4(this, context, a2, (byte) 26));
        msc mscVar = new msc(this, context, (byte) 1);
        this.S = mscVar;
        mscVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(4.0f));
        zsc zscVar = new zsc(this, context);
        this.T = zscVar;
        zscVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new wrc(this, (byte) 8));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(sc6.M0(2131742585, null));
        this.U = j0(this.V, new wrc(this, (byte) 10));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = j0(textView2, new wrc(this, (byte) 11));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = j0(textView3, new wrc(this, (byte) 12));
        this.S.addView(this.T, que.c(-2.0f, -1));
        s76 s76Var = new s76(context, null);
        this.a0 = s76Var;
        this.c0 = false;
        s76Var.setAlpha(0.0f);
        s76 s76Var2 = this.a0;
        int i = pqb.z6;
        nrb.X(s76Var2, i, this.resourceProvider);
        this.a0.setTextSize(1, 13.0f);
        this.a0.setGravity(17);
        this.a0.setText(T0(sc6.M0(2131742629, null), pqb.Xc, this.resourceProvider, new zf1(context, (byte) 26)));
        this.a0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.a0, que.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        atc atcVar = new atc(this, context, (byte) 0);
        this.b0 = atcVar;
        atcVar.setImportantForAccessibility(2);
        this.d0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e0 = frameLayout;
        int i2 = pqb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = pqb.i6;
        hf0 Z = pqb.Z(themedColor, pqb.v(themedColor2, getThemedColor(i3)), 16, 16);
        jrb M = nrb.M(i2);
        jrb p = nrb.p(i2, i3);
        kqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        nrb.j(frameLayout, Z, M, p, resourceProvider);
        this.d0.addView(this.e0, que.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = gl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232864);
        this.e0.addView(imageView, que.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView4 = new TextView(context);
        nrb.X(textView4, pqb.q7, this.resourceProvider);
        ks2.r(16.0f, 1, 2131742667, textView4, null);
        this.e0.addView(textView4, que.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                otc otcVar = this.b;
                switch (b) {
                    case 0:
                        otcVar.M0();
                        return;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        return;
                    case 2:
                        otcVar.z0();
                        return;
                    case 3:
                        otcVar.A0();
                        return;
                    default:
                        otcVar.B0();
                        return;
                }
            }
        });
        g1f.b(this.e0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, que.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, que.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        isb isbVar = new isb(this, context);
        this.F = isbVar;
        isbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        ctc ctcVar = new ctc(this, context);
        this.e = ctcVar;
        ctcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                otc otcVar = this.b;
                switch (b) {
                    case 0:
                        otcVar.M0();
                        return;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        return;
                    case 2:
                        otcVar.z0();
                        return;
                    case 3:
                        otcVar.A0();
                        return;
                    default:
                        otcVar.B0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        atc atcVar2 = new atc(this, context, (byte) 1);
        this.f = atcVar2;
        atcVar2.setImportantForAccessibility(2);
        dtc dtcVar = new dtc(this, context);
        this.n = dtcVar;
        dtcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, que.c(-2.0f, -1));
        wd6Var.addView(this.n, que.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.v0 = this.e.getBalanceLayout();
        this.w0 = this.e.getBalanceView();
        this.x0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(cec.r(getUserConfig().f()).toUpperCase());
        this.D0 = 0.0f;
        drb drbVar = new drb((byte) 24, context, this);
        this.C0 = drbVar;
        drbVar.setOrientation(0);
        this.C0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        d51Var.setRoundRadius(24);
        this.E0 = d51Var;
        d51Var.setText(sc6.M0(2131742847, null));
        this.C0.addView(this.E0, que.m(1.0f, 0, 48, 0, 4, 0));
        this.E0.setOnClickListener(new View.OnClickListener(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                otc otcVar = this.b;
                switch (b) {
                    case 0:
                        otcVar.M0();
                        return;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        return;
                    case 2:
                        otcVar.z0();
                        return;
                    case 3:
                        otcVar.A0();
                        return;
                    default:
                        otcVar.B0();
                        return;
                }
            }
        });
        d51 d51Var2 = new d51(this.resourceProvider, context, true);
        d51Var2.setRoundRadius(24);
        this.F0 = d51Var2;
        d51Var2.setText(sc6.M0(2131742645, null));
        this.F0.setEnabled(c.C(this.currentAccount).e());
        this.F0.setOnClickListener(new View.OnClickListener(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                otc otcVar = this.b;
                switch (b) {
                    case 0:
                        otcVar.M0();
                        return;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        return;
                    case 2:
                        otcVar.z0();
                        return;
                    case 3:
                        otcVar.A0();
                        return;
                    default:
                        otcVar.B0();
                        return;
                }
            }
        });
        this.C0.addView(this.F0, que.m(1.0f, 0, 48, 4, 0, 0));
        Y0(this.e.getStickerStyle());
        this.G0 = c.C(this.currentAccount).G();
        this.a.setDescendantFocusability(131072);
        tvc tvcVar2 = new tvc(this, this.e, new z9b(this, wd6Var, false, (byte) 7), null);
        this.k0 = tvcVar2;
        wd6Var.addView(tvcVar2, que.c(-1.0f, -1));
        this.l0 = "";
        this.o0 = new msc(this, context, (byte) 0);
        kr1 kr1Var = new kr1(this, context, this.resourceProvider, (byte) 10);
        this.s0 = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        this.s0.setAdapter(new bn0((byte) 11, context, this));
        this.glassEngine.c(this.s0);
        llc l = this.s0.l(-2, true);
        this.h0 = l;
        l.h(i, pqb.G6, i, i3, i2);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        ol0 l2 = awd.l(this.resourceProvider);
        llc llcVar = this.h0;
        jl0 c = baseSimpleGlass.c.c(llcVar, null, false);
        c.q(l2);
        c.s(gl.M(20.0f));
        llcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.i0 = frameLayout3;
        frameLayout3.setTranslationZ(gl.M(20.0f));
        this.i0.setClipChildren(false);
        this.i0.setClipToPadding(false);
        hwc hwcVar = new hwc(context, this.h0, this.resourceProvider, new zrc(this, (byte) 0), new zrc(this, (byte) 1), new zrc(this, (byte) 2));
        this.j0 = hwcVar;
        hwcVar.setClipChildren(false);
        hwc hwcVar2 = this.j0;
        jl0 c2 = baseSimpleGlass.c.c(hwcVar2, null, false);
        c2.q(l2);
        c2.s(gl.M(20.0f));
        hwcVar2.y = c2;
        hwcVar2.invalidate();
        this.i0.addView(this.j0, que.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.s0.setPosition(this.f0);
        e1();
        this.o0.addView(this.s0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.i0;
        tvc tvcVar3 = this.k0;
        if (tvcVar3 != null) {
            childCount = viewGroup.indexOfChild(tvcVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, que.e(-1, 40, 48));
        N0(this.g0);
        u35 u35Var2 = this.H0;
        if (u35Var2 != null) {
            this.k0.a0(u35Var2);
        }
        this.a.j(new v6b(this, (byte) 10));
        ccc cccVar = this.a.g3;
        cccVar.r = false;
        cccVar.O(false);
        ktc ktcVar2 = new ktc(this);
        this.t0 = ktcVar2;
        ktcVar2.b(this.a);
        U0();
        this.G0.h();
        this.simpleActionBar.post(new wrc(this, (byte) 5));
        this.a.post(new wrc(this, (byte) 6));
        return this.fragmentView;
    }

    public final void d1() {
        View view;
        boolean z;
        int i;
        msc mscVar;
        if (this.i0 != null) {
            boolean t0 = t0();
            if (this.q0 != t0 && (mscVar = this.o0) != null) {
                this.q0 = t0;
                mscVar.invalidate();
            }
            if (r0()) {
                view = (View) this.o0.getParent();
            } else {
                view = null;
            }
            int i2 = 0;
            if (view != null && (this.m0 > 0.0f || this.n0 != null)) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.i0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            View view2 = (View) this.a.getParent();
            vna vnaVar = this.simpleActionBar;
            if (vnaVar != null) {
                i2 = vnaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + gl.M(2.0f);
                this.i0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + gl.M(2.0f);
                float M = (gl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.m0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            k0(this.S);
            k0(this.C0);
            k0(this.d0);
            View view3 = this.K0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.K0.getLayoutParams().height = i2;
                this.K0.requestLayout();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        ccc cccVar;
        if (i2 == this.currentAccount) {
            if (i == ep7.d4 && this.w0 != null) {
                U0();
                Iterator it = this.T0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == ep7.A3) {
                f1();
            } else if (i == ep7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.V0 = true;
                        this.W0 = ((TL_account.Password) obj).has_password;
                        va vaVar2 = this.a;
                        if (vaVar2 != null && (cccVar = vaVar2.g3) != null) {
                            cccVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new bbb(this, (byte) 10));
            } else if (i == ep7.e4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.G0;
                if (obj2 == bVar && (vaVar = this.a) != null && vaVar.g3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.G0;
                        if (!bVar2.h) {
                            bVar2.h();
                        }
                    }
                    a1(true);
                }
            }
        }
    }

    public final void e1() {
        hwc hwcVar = this.j0;
        if (hwcVar != null && this.s0 != null && hwcVar.x != 0.0f) {
            hwcVar.x = 0.0f;
            hwcVar.c.setVisibility(8);
            hwcVar.invalidate();
        }
    }

    public final void f1() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.T == null) {
            return;
        }
        c C = c.C(this.currentAccount);
        boolean z4 = false;
        if (this.T.isAttachedToWindow() && this.T.isLaidOut()) {
            z = true;
        } else {
            z = false;
        }
        zsc zscVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = C.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(C.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        zscVar.j(frameLayout, z2, z);
        long j = 0;
        if (!TextUtils.isEmpty(C.x())) {
            ArrayList arrayList = C.J;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y35 y35Var = (y35) obj;
                if (!y35Var.e) {
                    long j3 = y35Var.c;
                    if (j3 >= 0) {
                        j2 += j3;
                    }
                }
            }
            j = j2;
        }
        if (j > 500000000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            this.X.setText(o0(2131742704, j));
        }
        this.T.j(this.W, z3, z);
        long j4 = wza.v(this.currentAccount, true).m().amount;
        if (j4 > 500000000) {
            z4 = true;
        }
        if (z4) {
            this.Z.setText(o0(2131742742, j4));
        }
        this.T.j(this.Y, z4, z);
    }

    public final void g0(boolean z) {
        float f;
        long j;
        t43 t43Var;
        gl.r(this.O0);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.M0 == f) {
            return;
        }
        this.M0 = f;
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        W0();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, f);
        this.N0 = ofFloat;
        if (z) {
            j = 260;
        } else {
            j = 120;
        }
        ofFloat.setDuration(j);
        ValueAnimator valueAnimator2 = this.N0;
        if (z) {
            t43Var = new t43(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            t43Var = new t43(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(t43Var);
        this.N0.addUpdateListener(new yrc(this, (byte) 1));
        this.N0.addListener(new epb(this, (byte) 25));
        this.N0.start();
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        vna vnaVar;
        if (this.F != null && (vnaVar = this.simpleActionBar) != null && (vnaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                gl.C2(this.F);
                this.simpleActionBar.addView(this.F, que.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new wrc(this, (byte) 6));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final FrameLayout j0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(16.0f), gl.M(14.0f), gl.M(16.0f), gl.M(14.0f));
        int i = pqb.i6;
        hf0 f0 = pqb.f0(getThemedColor(i), 2, -1);
        jrb M = nrb.M(i);
        kqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        nrb.j(frameLayout, f0, null, M, resourceProvider);
        nrb.X(textView, pqb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, que.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        nrb.s(imageView, pqb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, que.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ol3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        g1f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, que.o(-1, -2));
        return frameLayout;
    }

    public final void k0(ViewGroup viewGroup) {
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

    public final CharSequence o0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        fn2 fn2Var = new fn2(2131231962, 0);
        fn2Var.d = false;
        spannableStringBuilder.setSpan(fn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new fp4(pqb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return sc6.V(null, null, i, spannableStringBuilder);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q19 q19Var = this.Q0;
        if (q19Var != null) {
            if (z) {
                q19Var.e();
            }
            return false;
        }
        hwc hwcVar = this.j0;
        if (hwcVar != null && hwcVar.E) {
            if (z) {
                hwcVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        ktc ktcVar = this.t0;
        if (ktcVar != null) {
            ktcVar.c();
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.F0();
        }
        hcc p0 = p0();
        if (p0 != null) {
            p0.F0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (qtc.k0.compareAndSet(false, true)) {
            qtc.l0.postRunnable(new zf1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ep7.d4);
        getNotificationCenter().b(this, ep7.A3);
        getNotificationCenter().b(this, ep7.e4);
        getNotificationCenter().b(this, ep7.q0);
        c C = c.C(this.currentAccount);
        u35 A = C.A();
        this.H0 = A;
        wrc wrcVar = this.J0;
        ArrayList arrayList = A.d;
        if (!arrayList.contains(wrcVar)) {
            arrayList.add(wrcVar);
        }
        rl3 rl3Var = this.X0;
        if (rl3Var != null) {
            rl3Var.run();
        }
        int i = C.F;
        C.F = i + 1;
        HashSet hashSet = C.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            C.a0();
        }
        this.X0 = new rl3(C, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new bbb(this, (byte) 10));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        q19 q19Var = this.Q0;
        if (q19Var != null) {
            q19Var.g();
            gl.C2(this.Q0);
            this.Q0 = null;
        }
        gl.r(this.O0);
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        tvc tvcVar = this.k0;
        if (tvcVar != null) {
            tvcVar.p();
        }
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.n0;
        if (valueAnimator2 != null) {
            this.n0 = null;
            valueAnimator2.cancel();
        }
        u35 u35Var = this.H0;
        if (u35Var != null) {
            u35Var.d.remove(this.J0);
        }
        S0();
        ktc ktcVar = this.t0;
        if (ktcVar != null) {
            ktcVar.b(null);
        }
        getNotificationCenter().n(this, ep7.d4);
        getNotificationCenter().n(this, ep7.A3);
        getNotificationCenter().n(this, ep7.e4);
        getNotificationCenter().n(this, ep7.q0);
        gl.C2(this.F);
        b bVar = this.G0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        rl3 rl3Var = this.X0;
        if (rl3Var != null) {
            rl3Var.run();
            this.X0 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.o0 != null) {
            c1(0);
            c1(1);
            this.o0.requestLayout();
        }
        s76 s76Var = this.a0;
        if (s76Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s76Var.getLayoutParams();
            layoutParams.bottomMargin = gl.M(24.0f) + i4;
            this.a0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        q19 q19Var = this.Q0;
        if (q19Var != null) {
            q19Var.g();
            gl.C2(this.Q0);
            this.Q0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                M0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = gl.T2(sc6.M0(2131746222, null));
            alertDialog$Builder.j(sc6.M0(2131747019, null), new vrc(this));
            alertDialog$Builder.g(sc6.M0(2131751729, null), null);
            int i2 = pqb.L5;
            alertDialog$Builder.l(2131624119, 72, pqb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.post(new wrc(this, (byte) 5));
        }
        c.C(this.currentAccount).J();
        if (this.H0 != null && c.C(this.currentAccount).M()) {
            this.H0.d();
        }
        U0();
        if (this.a != null) {
            a1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.w0 != null && this.x0 != null && this.e != null) {
                X0(this.A0);
            }
            ctc ctcVar = this.e;
            if (ctcVar != null && this.E0 != null && this.F0 != null) {
                Y0(ctcVar.getStickerStyle());
            }
            s76 s76Var = this.a0;
            if (s76Var != null) {
                s76Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            zsc zscVar = this.T;
            if (zscVar != null) {
                zscVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null && vnaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.K0 = view2;
            view2.setOutlineProvider(null);
            this.K0.setTranslationZ(gl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.i0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.i0));
            }
            frameLayout.addView(this.K0, indexOfChild, que.e(-1, 0, 48));
            this.K0.setBackground(getBaseSimpleGlass().a(this.K0));
            this.simpleActionBar.setBackground(null);
        }
        vna vnaVar2 = this.simpleActionBar;
        if (vnaVar2 != null) {
            vnaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(gl.M(20.0f));
        }
        getBaseSimpleGlass().o = new mr0(this, (byte) 12);
    }

    public final hcc p0() {
        View currentView;
        if (r0()) {
            kr1 kr1Var = this.s0;
            if (kr1Var == null) {
                currentView = null;
            } else {
                currentView = kr1Var.getCurrentView();
            }
            if (currentView instanceof hcc) {
                return (hcc) currentView;
            }
        }
        return null;
    }

    public final boolean r0() {
        msc mscVar;
        if (!this.r0 && (mscVar = this.o0) != null && mscVar.isAttachedToWindow()) {
            ViewParent parent = this.o0.getParent();
            va vaVar = this.a;
            if (parent == vaVar.f3.m(vaVar.g3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean s0() {
        View m;
        va vaVar = this.a;
        if (vaVar != null && (m = vaVar.f3.m(this.h)) != null && this.B0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean t0() {
        msc mscVar = this.o0;
        if (mscVar != null && this.a != null && (mscVar.getParent() instanceof View) && ((View) this.o0.getParent()).getTop() <= this.a.getPaddingTop()) {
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

    public final void x0(Context context, doa doaVar, View view) {
        boolean z;
        c C = c.C(this.currentAccount);
        final gv5 L = gv5.L(this, view);
        L.d0(0.0f, -gl.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        gv5 M = L.M();
        M.b(2131231246, sc6.M0(2131742835, null), new xn1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        csc cscVar = new csc(this, linearLayout, C, L, (byte) 0);
        M.r(scrollView, que.o(-1, 350));
        L.b(2131232843, sc6.M0(2131742791, null), new nvb(cscVar, L, M, (byte) 23), false);
        a8 B = L.B();
        b53 b53Var = C.h;
        String i = b53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new cc6(gl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (b53Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final csc cscVar2 = new csc(C, new boolean[]{z}, B, cscVar);
        this.T0.add(cscVar2);
        cscVar.run();
        L.b(2131232861, sc6.M0(2131747376, null), new Runnable(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        return;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        return;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new ecc());
                        return;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232854, sc6.M0(2131742722, null), new Runnable(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        return;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        return;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new ecc());
                        return;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232834, sc6.M0(2131742799, null), new Runnable(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        return;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        return;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new ecc());
                        return;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        return;
                }
            }
        }, !C.g.d.isEmpty());
        L.k();
        L.b(2131232847, sc6.M0(2131742583, null), new Runnable(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        return;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        return;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new ecc());
                        return;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        foa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(gl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                vna vnaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                foa menuOverlay = vnaVar.getMenuOverlay();
                if (menuOverlay != null && doaVar.getParent() == vnaVar.d) {
                    menuOverlay.e(vnaVar, doaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new cx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final otc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            csc cscVar3 = cscVar2;
                            otc otcVar = this.b;
                            switch (b) {
                                case 0:
                                    otcVar.T0.remove(cscVar3);
                                    return;
                                default:
                                    otcVar.T0.remove(cscVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final otc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                csc cscVar3 = cscVar2;
                otc otcVar = this.b;
                switch (b) {
                    case 0:
                        otcVar.T0.remove(cscVar3);
                        return;
                    default:
                        otcVar.T0.remove(cscVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void y0() {
        n01.u(getParentActivity(), c.C(this.currentAccount).j);
    }

    public final void z0() {
        K0(this.currentAccount, getResourceProvider(), getParentActivity());
    }
}
