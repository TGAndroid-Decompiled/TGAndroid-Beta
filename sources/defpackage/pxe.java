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
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class pxe extends yde implements a38 {
    public static Typeface h1;
    public zt1 A0;
    public kxe B0;
    public LinearLayout D0;
    public ip E0;
    public ip F0;
    public aye G0;
    public View H;
    public fxe H0;
    public mtd I;
    public float I0;
    public boolean J;
    public float J0;
    public csd K0;
    public float L0;
    public z71 M0;
    public z71 N0;
    public b O0;
    public me5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public lwe V;
    public ValueAnimator V0;
    public zwe W;
    public FrameLayout X;
    public u4b X0;
    public TextView Y;
    public zg9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public cxe e;
    public TextView e0;
    public boolean e1;
    public axe f;
    public s1f f0;
    public f53 f1;
    public boolean g0;
    public a5b g1;
    public int h;
    public pj6 i0;
    public axe j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public dxe n;
    public boolean o0;
    public epe p0;
    public FrameLayout q0;
    public int r;
    public k0f r0;
    public boolean s;
    public uze s0;
    public float u0;
    public ValueAnimator v0;
    public lwe w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final d3b w = new d3b(this, (byte) 17);
    public final wz3 x = new wz3(this, (byte) 3);
    public final Rect K = new Rect();
    public final Matrix L = new Matrix();
    public final Matrix M = new Matrix();
    public final Matrix N = new Matrix();
    public final float[] O = new float[8];
    public final float[] P = new float[8];
    public final float[] Q = new float[8];
    public final int[] R = new int[2];
    public final int[] S = new int[2];
    public final int[] T = new int[2];
    public final int[] U = new int[2];
    public final xve h0 = new xve(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final cee[] C0 = new cee[2];
    public final xve R0 = new xve(this, (byte) 6);
    public final xve W0 = new xve(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                zl.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                h1 = build;
                return build;
            }
            Typeface r1 = an.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        return typeface;
    }

    public static boolean E0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean F0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && E0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && z1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, lhe lheVar, jhe jheVar, byte[] bArr, ik2 ik2Var, krd krdVar) {
        TL_wallet.nftItem nftitem;
        String str;
        lz7[] lz7VarArr;
        View[] viewArr;
        jhe jheVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                geb gebVar = new geb(context, i, 0L, krdVar, null);
                gebVar.j3 = wallettransaction;
                v98 c = v98.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                gebVar.Z1.setStatusPill(str);
                gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                gebVar.show();
                return;
            }
        }
        boolean z = true;
        lz7[] lz7VarArr2 = new lz7[1];
        View[] viewArr2 = new View[1];
        b J = c.F(i).J();
        ArrayList arrayList = new ArrayList(J.c);
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (arrayList.get(i2) == wallettransaction || c.D0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (lheVar == null && ik2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232760).getPadding(rect);
            viewArr = viewArr2;
            ?? oweVar = new owe(context, krdVar, arrayList, J, i, rect, viewArr);
            oweVar.setPosition(i2);
            lz7VarArr = lz7VarArr2;
            oweVar.setAdapter(new pwe(arrayList, context, krdVar, rect, i, lz7VarArr2));
            jheVar2 = jheVar;
            s0 = oweVar;
        } else {
            lz7VarArr = lz7VarArr2;
            viewArr = viewArr2;
            jheVar2 = jheVar;
            s0 = s0(context, i, wallettransaction, lheVar, jheVar, bArr, ik2Var, krdVar, lz7VarArr, false);
        }
        lz7[] lz7VarArr3 = lz7VarArr;
        qwe qweVar = new qwe(context, s0, krdVar, s0, viewArr, context);
        lz7VarArr3[0] = qweVar;
        if ((s0 instanceof fpe) && jheVar2 != null) {
            qweVar.m(new lse(jheVar2, wallettransaction, (byte) 9));
        }
        lz7 lz7Var = lz7VarArr3[0];
        if (lheVar == null) {
            z = false;
        }
        lz7Var.s0(z);
        lz7 lz7Var2 = lz7VarArr3[0];
        lz7Var2.U0 = false;
        lz7Var2.show();
    }

    public static void X0(Context context, krd krdVar) {
        d01 h = de9.h(1, krdVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(16.0f);
        int i = ord.b5;
        Drawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        frameLayout.setBackground(Z);
        qsd.j(frameLayout, Z, M2, null, krdVar);
        frameLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, tzg.c(-2.0f, -1));
        linearLayout.addView(new vye(160, context, false), tzg.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131742539, null));
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(qo6.M0(2131742538, null));
        int i2 = ord.t6;
        qsd.X(l, i2, krdVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(an.M(1.0f), 1.0f);
        linearLayout.addView(l, tzg.t(-1, -2, 1, 0, 0, 0, 24));
        hxe hxeVar = new hxe(context, krdVar);
        hxeVar.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        hxeVar.a(2131232870, qo6.M0(2131742441, null), qo6.M0(2131742440, null));
        linearLayout.addView(hxeVar, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hxe hxeVar2 = new hxe(context, krdVar);
        hxeVar2.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        hxeVar2.a(2131232868, qo6.M0(2131742510, null), qo6.M0(2131742509, null));
        linearLayout.addView(hxeVar2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hxe hxeVar3 = new hxe(context, krdVar);
        hxeVar3.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        hxeVar3.a(2131232872, qo6.M0(2131742626, null), qo6.M0(2131742625, null));
        linearLayout.addView(hxeVar3, tzg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131742543, null));
        linearLayout.addView(g, tzg.t(-1, 48, 1, 0, 0, 0, 0));
        m6h.b(g, 0.02f, 1.1f);
        pj6 pj6Var = new pj6(context, null);
        qsd.X(pj6Var, i2, krdVar);
        pj6Var.setTextSize(1, 13.0f);
        pj6Var.setGravity(17);
        pj6Var.setText(j1(qo6.M0(2131742366, null), ord.Rc, krdVar, new cj1(context, (byte) 26)));
        linearLayout.addView(pj6Var, tzg.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        d01[] d01VarArr = {h};
        d01VarArr[0].o0(true);
        d01VarArr[0].D();
        g.setOnClickListener(new g5(d01VarArr, (byte) 8));
        d01VarArr[0].show();
    }

    public static void Y0(int i, krd krdVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, krdVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final zc9 zc9Var, final krd krdVar) {
        int i2;
        final d01 d01Var = new d01(1, krdVar, context, false);
        d01Var.p0(-12207881);
        d01Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new oxe());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, tzg.f(-2.0f, -1, 55, an.M(12.0f), an.M(30.0f), an.M(12.0f), an.M(12.0f) + an.n));
        nxe nxeVar = new nxe(context, str);
        if (!z) {
            nxeVar.b.setText(qo6.M0(2131746064, null));
        }
        linearLayout.addView(nxeVar, tzg.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131742463, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(an.M(1.0f), 1.0f);
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 24, 0, 24, 20));
        final z71 z71Var = new z71(null, context, true);
        z71Var.setRoundRadius(24);
        z71Var.setColor(-1);
        z71Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new hr2(2131232848, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131742624, null));
        } else {
            hr2 hr2Var = new hr2(2131231970, 0);
            hr2Var.c(an.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131742439, null));
        }
        z71Var.setText(spannableStringBuilder);
        linearLayout.addView(z71Var, tzg.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (zc9Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            z71Var.setVisibility(i2);
        }
        View l = kl4.l(context, 2131231278);
        l.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        l.setContentDescription(qo6.M0(2131751964, null));
        m6h.a(l);
        frameLayout.addView(l, tzg.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        d01Var.Q = frameLayout;
        d01Var.w = true;
        d01Var.w0 = false;
        d01Var.x0 = false;
        d01Var.E(-12207881);
        l.setOnClickListener(new li(d01Var, (byte) 7));
        nxeVar.f = new hz2(str, (byte) 8);
        d01Var.show();
        d01Var.u0(-12207881);
        an.t3(d01Var, -12207881, false, null);
        an.n3(d01Var, false);
        if (Build.VERSION.SDK_INT >= 29 && d01Var.getWindow() != null) {
            d01Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        z71Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                d01 d01Var2 = d01Var;
                if (!z2) {
                    d01Var2.dismiss();
                    zc9Var.run();
                    return;
                }
                z71 z71Var2 = z71Var;
                if (z71Var2.U) {
                    return;
                }
                z71Var2.setLoading(true);
                ewe eweVar = new ewe(z71Var2, d01Var2, krdVar, (byte) 0);
                int i3 = i;
                c F = c.F(i3);
                F.H0(new uud(i3, eweVar, F, (byte) 7));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, krd krdVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new fj1(i, krdVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(cee ceeVar, boolean z) {
        boolean canScrollVertically = ceeVar.canScrollVertically(-1);
        ceeVar.j3.O(z);
        ceeVar.e0();
        if (!canScrollVertically) {
            ceeVar.i3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout s0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.lhe r40, defpackage.jhe r41, byte[] r42, defpackage.ik2 r43, defpackage.krd r44, defpackage.lz7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pxe.s0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, lhe, jhe, byte[], ik2, krd, lz7[], boolean):android.widget.LinearLayout");
    }

    public static String v0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence w0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return qo6.M0(2131742333, null);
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
                spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) 10), 0, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        }
    }

    public static SpannableStringBuilder x0(int i, long j, krd krdVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        hr2 hr2Var = new hr2(2131232859, 2);
        hr2Var.d = false;
        hr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        spannableStringBuilder.append((CharSequence) stripTrailingZeros.toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new zw4(ord.t6, krdVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Uri y1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (E0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String z1(Uri uri) {
        if (E0(uri.getHost())) {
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

    public final boolean B0() {
        lwe lweVar;
        if (!this.z0 && (lweVar = this.w0) != null && lweVar.isAttachedToWindow()) {
            ViewParent parent = this.w0.getParent();
            za zaVar = this.a;
            if (parent == zaVar.i3.m(zaVar.j3.H.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C0() {
        View m;
        za zaVar = this.a;
        if (zaVar != null && (m = zaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        lwe lweVar = this.w0;
        if (lweVar != null && this.a != null && (lweVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void G0(Context context, u4b u4bVar, View view) {
        boolean z;
        c F = c.F(this.currentAccount);
        final y66 L = y66.L(this, view);
        L.d0(0.0f, -an.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        y66 M = L.M();
        M.b(2131231249, qo6.M0(2131742636, null), new sq1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        ose oseVar = new ose(this, linearLayout, F, L, (byte) 2);
        M.r(scrollView, tzg.o(-1, 350));
        L.b(2131232856, qo6.M0(2131742591, null), new yle(oseVar, L, M, (byte) 9), false);
        c8 B = L.B();
        l93 l93Var = F.h;
        String i = l93Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new zn6(an.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (l93Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final ose oseVar2 = new ose(F, new boolean[]{z}, B, oseVar, (byte) 3);
        this.b1.add(oseVar2);
        oseVar.run();
        L.b(2131232874, qo6.M0(2131747222, null), new Runnable(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        return;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new yde());
                        return;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232867, qo6.M0(2131742522, null), new Runnable(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        return;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new yde());
                        return;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232847, qo6.M0(2131742599, null), new Runnable(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        return;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new yde());
                        return;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        return;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        L.b(2131232860, qo6.M0(2131742306, null), new Runnable(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        return;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new yde());
                        return;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        w4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(an.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                n4b n4bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                w4b menuOverlay = n4bVar.getMenuOverlay();
                if (menuOverlay != null && u4bVar.getParent() == n4bVar.d) {
                    menuOverlay.h(n4bVar, u4bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new sz0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final pxe b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            ose oseVar3 = oseVar2;
                            pxe pxeVar = this.b;
                            switch (b) {
                                case 0:
                                    pxeVar.b1.remove(oseVar3);
                                    return;
                                default:
                                    pxeVar.b1.remove(oseVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ose oseVar3 = oseVar2;
                pxe pxeVar = this.b;
                switch (b) {
                    case 0:
                        pxeVar.b1.remove(oseVar3);
                        return;
                    default:
                        pxeVar.b1.remove(oseVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        g31.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = pgc.walletStakingActionWithdraw;
            wallettransaction.peer = wallettransactionpeerstaking;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        } else {
            wallettransaction = null;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            V0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pxe.J0():void");
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        z71 z71Var = this.N0;
        if (z71Var.U) {
            return;
        }
        z71Var.setLoading(true);
        F.H0(new zc1((Object) F, (Object) new pu9(this, F, (byte) 29), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, y66 y66Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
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
        textView.setPadding(0, 0, an.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new l75(cVar, currencyrate, y66Var, (byte) 27));
        linearLayout.addView(c8Var, tzg.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, y66 y66Var) {
        TL_wallet.currencyRate currencyrate;
        pxe pxeVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        coc f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                it4 it4Var = new it4(getParentActivity(), getResourceProvider());
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(31);
                linearLayout2.addView(it4Var, tzg.o(200, -2));
            }
            return;
        }
        l93 l93Var = cVar2.h;
        l93Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        coc f2 = l93Var.f();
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
            currencyrate2 = l93.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(l93Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    l93.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            l93.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            l93.a(linkedHashSet, kq7.w1(l93Var.a).r4.g0.f);
            l93.c(linkedHashSet, qo6.D0().y);
            l93.c(linkedHashSet, qo6.D0().z);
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
                N0(g, cVar2, y66Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            pxeVar = this;
            linearLayout2.addView(new l8(getParentActivity(), pxeVar.resourceProvider), tzg.o(-1, 8));
        } else {
            pxeVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                pxeVar.N0(g, cVar, y66Var, linearLayout2, currencyrate8);
            }
            i5++;
            pxeVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            kq7.w1(i).e2().a(z1, null, new dt0(i, new bwe(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new ej6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
        } else {
            an.h3(new xve(this, (byte) 18));
        }
    }

    public final Integer Q0() {
        int bottom = this.simpleActionBar.getBottom();
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            bottom = Math.max(bottom, (int) (frameLayout.getY() + this.q0.getHeight()));
        }
        return Integer.valueOf(bottom);
    }

    public final void R0(String str) {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        krd resourceProvider = getResourceProvider();
        Pattern pattern = tge.a;
        nge ngeVar = new nge(parentActivity, str, resourceProvider, true, i);
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.username = str;
        tLMethod.collectible = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ed5(ngeVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        cee ceeVar = this.C0[0];
        if (ceeVar != null && ceeVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && ceeVar.i3.M0() >= ceeVar.j3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence T0(int i) {
        ip ipVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                ipVar = this.E0;
                f = 100.0f;
            } else {
                ipVar = this.F0;
                f = 50.0f;
            }
            zn6 zn6Var = new zn6(an.M(f), ipVar);
            zn6Var.a(ord.q1(0.45f, -1), ord.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(zn6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (df5.e(this.currentAccount).j()) {
            sw2.v(null, 2131742373, x51.b0(this), 2131624012, 36);
        } else {
            presentFragment(new r1f(z));
        }
    }

    public final void W0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        String str2 = null;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            geb gebVar = new geb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            gebVar.g3 = nftitem;
            if (this.s0 != null) {
                gebVar.h3 = new xwe(this, tL_starGiftUnique, nftitem);
                gebVar.i3 = new ywe(this, nftitem);
            }
            gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(gebVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        krd resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = tge.l(mfe.w0, nftitem);
            if (l != null) {
                int i6 = mfe.w0;
                nge ngeVar = new nge(parentActivity, l, resourceProvider, false, i6);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = l;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new ed5(ngeVar, (byte) 2));
                return;
            }
            int i7 = ord.U6;
            int u0 = ord.u0(i7, resourceProvider);
            int i8 = ord.A6;
            ord.u0(i8, resourceProvider);
            d01 d01Var = new d01(1, resourceProvider, (Context) parentActivity, false);
            d01Var.d0 = i7;
            d01Var.p0(u0);
            d01Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(an.M(12.0f), an.M(28.0f), an.M(12.0f), an.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            vg0 vg0Var = new vg0(parentActivity);
            vg0Var.setRoundRadius(an.M(12.0f));
            vg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232876).mutate();
            int i9 = ord.t6;
            qsd.x(vg0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            oz5 c = yp2.c(nftitem, false);
            if (c != null) {
                vg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                vg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(vg0Var, tzg.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = qo6.M0(2131742619, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            kl4.w(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, tzg.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            qsd.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, tzg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, tzg.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = an.M(16.0f);
                int i12 = ord.X5;
                int u02 = ord.u0(i12, resourceProvider);
                int i13 = ord.c6;
                int u03 = ord.u0(i13, resourceProvider);
                e4a h0 = ord.h0(M, M, M, M, u02, u03, u03);
                msd M2 = qsd.M(i12);
                msd M3 = qsd.M(i13);
                linearLayout3.setBackground(h0);
                qsd.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742341;
                } else {
                    i2 = 2131742445;
                }
                String M0 = qo6.M0(i2, str2);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232889;
                } else {
                    i3 = 2131232880;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = ord.A6;
                qsd.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, tzg.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                kl4.w(textView3, i14, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                if (i11 == 0) {
                    i4 = 0;
                } else {
                    i4 = 4;
                }
                if (i11 == 0) {
                    i5 = 4;
                } else {
                    i5 = 0;
                }
                linearLayout2.addView(linearLayout3, tzg.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                f = f2;
                i10 = 17;
                str2 = null;
            }
            ArrayList<uqc> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                wmd wmdVar = new wmd(parentActivity, resourceProvider);
                int M4 = an.M(10.0f);
                int i15 = ord.X5;
                ShapeDrawable Z = ord.Z(M4, ord.u0(i15, resourceProvider));
                msd M5 = qsd.M(i15);
                wmdVar.setBackground(Z);
                qsd.j(wmdVar, Z, M5, null, resourceProvider);
                ArrayList<uqc> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    uqc uqcVar = arrayList2.get(i16);
                    i16++;
                    uqc uqcVar2 = uqcVar;
                    wmdVar.g(uqcVar2.trait_type, uqcVar2.value, null, null);
                }
                linearLayout.addView(wmdVar, tzg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            z71 z71Var = new z71(resourceProvider, parentActivity, true);
            z71Var.setRoundRadius(24);
            z71Var.setText(qo6.M0(2131742505, null));
            linearLayout.addView(z71Var, tzg.o(-1, 48));
            d01Var.Q = scrollView;
            d01Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new tld(d01Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new i7e(parentActivity, (byte) 3));
            z71Var.setOnClickListener(new i7e(d01Var, (byte) 4));
            d01Var.show();
            d01Var.E(u0);
            an.t3(d01Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = zg9.k(this, this.X0, new vb((byte) 14), new bwe(this, (byte) 3), new xve(this, (byte) 14));
            }
        }
    }

    public final void b1(boolean z) {
        float f;
        boolean z2;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        }
        if (this.A0 != null && this.q0 != null) {
            if (!z) {
                this.r0.b(false);
                this.A0.setPosition(0);
            }
            u1();
            ValueAnimator valueAnimator = this.v0;
            if (valueAnimator != null) {
                this.v0 = null;
                valueAnimator.cancel();
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.w0.isAttachedToWindow() && this.w0.isLaidOut()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                this.A0.m(false);
            }
            if (z2 && this.u0 != f) {
                this.q0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
                this.v0 = ofFloat;
                ofFloat.setDuration(250L);
                this.v0.setInterpolator(d93.h);
                this.v0.addUpdateListener(new awe(this, (byte) 0));
                this.v0.addListener(new v7(this, f, (byte) 8));
                this.v0.start();
            } else {
                c1(f);
                this.A0.m(false);
            }
            if (this.a != null && this.z0 != d1()) {
                q1(false);
            }
        }
    }

    public final void c1(float f) {
        this.u0 = f;
        this.q0.setAlpha(f);
        t1();
        int round = Math.round(an.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        uze uzeVar = this.s0;
        if ((uzeVar == null || !uzeVar.t0) && super.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int childCount;
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        kxe kxeVar = this.B0;
        if (kxeVar != null) {
            kxeVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        cee[] ceeVarArr = this.C0;
        ceeVarArr[0] = null;
        ceeVarArr[1] = null;
        me5 me5Var = this.P0;
        if (me5Var != null && !me5Var.a.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        uze uzeVar = this.s0;
        if (uzeVar != null) {
            uzeVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        lxe lxeVar = new lxe(this, context);
        lxeVar.addView(createView, tzg.c(-1.0f, -1));
        this.fragmentView = lxeVar;
        qsd.h(ord.U6, getResourceProvider(), lxeVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        t4b E = this.simpleActionBar.E();
        u4b a = E.a(2, 2131232709);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pxe pxeVar = this.b;
                switch (b) {
                    case 0:
                        pxeVar.a1();
                        return;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        return;
                    case 2:
                        pxeVar.K0();
                        return;
                    case 3:
                        pxeVar.L0();
                        return;
                    default:
                        pxeVar.M0();
                        return;
                }
            }
        });
        u4b a2 = E.a(1, 2131231253);
        a2.setOnClickListener(new l75(this, context, a2, (byte) 26));
        lwe lweVar = new lwe(this, context, (byte) 1);
        this.V = lweVar;
        lweVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(4.0f));
        zwe zweVar = new zwe(this, context);
        this.W = zweVar;
        zweVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new xve(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(qo6.M0(2131742308, null));
        this.X = t0(this.Y, new xve(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new xve(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new xve(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new xve(this, (byte) 2));
        this.f0 = new s1f(context, getResourceProvider(), new xve(this, (byte) 3), new xve(this, (byte) 4));
        this.V.addView(this.W, tzg.c(-2.0f, -1));
        pj6 pj6Var = new pj6(context, null);
        this.i0 = pj6Var;
        this.k0 = false;
        pj6Var.setAlpha(0.0f);
        pj6 pj6Var2 = this.i0;
        int i = ord.t6;
        qsd.X(pj6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(qo6.M0(2131742366, null), ord.Rc, this.resourceProvider, new cj1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, tzg.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        axe axeVar = new axe(this, context, (byte) 0);
        this.j0 = axeVar;
        axeVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = ord.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ord.c6;
        e4a X = ord.X(themedColor, ord.s(themedColor2, getThemedColor(i3)), 16, 16);
        msd M = qsd.M(i2);
        msd p = qsd.p(i2, i3);
        krd resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        qsd.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, tzg.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = an.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232877);
        this.m0.addView(imageView, tzg.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        qsd.X(textView5, ord.k7, this.resourceProvider);
        sw2.q(16.0f, 1, 2131742466, textView5, null);
        this.m0.addView(textView5, tzg.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pxe pxeVar = this.b;
                switch (b) {
                    case 0:
                        pxeVar.a1();
                        return;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        return;
                    case 2:
                        pxeVar.K0();
                        return;
                    case 3:
                        pxeVar.L0();
                        return;
                    default:
                        pxeVar.M0();
                        return;
                }
            }
        });
        m6h.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, tzg.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, tzg.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        mtd mtdVar = new mtd(this, context);
        this.I = mtdVar;
        mtdVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        cxe cxeVar = new cxe(this, context);
        this.e = cxeVar;
        cxeVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pxe pxeVar = this.b;
                switch (b) {
                    case 0:
                        pxeVar.a1();
                        return;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        return;
                    case 2:
                        pxeVar.K0();
                        return;
                    case 3:
                        pxeVar.L0();
                        return;
                    default:
                        pxeVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        axe axeVar2 = new axe(this, context, (byte) 1);
        this.f = axeVar2;
        axeVar2.setImportantForAccessibility(2);
        dxe dxeVar = new dxe(this, context);
        this.n = dxeVar;
        dxeVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, tzg.c(-2.0f, -1));
        lxeVar.addView(this.n, tzg.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(zfe.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        csd csdVar = new csd((byte) 23, context, this);
        this.K0 = csdVar;
        csdVar.setOrientation(0);
        this.K0.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        z71Var.setRoundRadius(24);
        this.M0 = z71Var;
        z71Var.setText(qo6.M0(2131742648, null));
        this.K0.addView(this.M0, tzg.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pxe pxeVar = this.b;
                switch (b) {
                    case 0:
                        pxeVar.a1();
                        return;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        return;
                    case 2:
                        pxeVar.K0();
                        return;
                    case 3:
                        pxeVar.L0();
                        return;
                    default:
                        pxeVar.M0();
                        return;
                }
            }
        });
        z71 z71Var2 = new z71(this.resourceProvider, context, true);
        z71Var2.setRoundRadius(24);
        this.N0 = z71Var2;
        z71Var2.setText(qo6.M0(2131742444, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final pxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pxe pxeVar = this.b;
                switch (b) {
                    case 0:
                        pxeVar.a1();
                        return;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        return;
                    case 2:
                        pxeVar.K0();
                        return;
                    case 3:
                        pxeVar.L0();
                        return;
                    default:
                        pxeVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, tzg.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        uze uzeVar2 = new uze(this, this.e, new l8b(this, lxeVar, false, (byte) 8), null);
        this.s0 = uzeVar2;
        lxeVar.addView(uzeVar2, tzg.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new lwe(this, context, (byte) 0);
        zt1 zt1Var = new zt1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = zt1Var;
        zt1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new wp0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        epe k = this.A0.k(-2, true);
        this.p0 = k;
        k.i(i, ord.A6, i, i3, i2);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        jo0 m = r1g.m(this.resourceProvider);
        epe epeVar = this.p0;
        eo0 c = baseSimpleGlass.c.c(epeVar, null, false);
        c.q(m);
        c.s(an.M(20.0f));
        epeVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(an.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        k0f k0fVar = new k0f(context, this.p0, this.resourceProvider, new bwe(this, (byte) 0), new bwe(this, (byte) 1), new bwe(this, (byte) 2));
        this.r0 = k0fVar;
        k0fVar.setClipChildren(false);
        k0f k0fVar2 = this.r0;
        eo0 c2 = baseSimpleGlass.c.c(k0fVar2, null, false);
        c2.q(m);
        c2.s(an.M(20.0f));
        k0fVar2.y = c2;
        k0fVar2.invalidate();
        this.q0.addView(this.r0, tzg.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        uze uzeVar3 = this.s0;
        if (uzeVar3 != null) {
            childCount = viewGroup.indexOfChild(uzeVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, tzg.e(-1, 40, 48));
        b1(this.o0);
        me5 me5Var2 = this.P0;
        if (me5Var2 != null) {
            this.s0.a0(me5Var2);
        }
        this.a.l(new ncb(this, (byte) 16));
        wde wdeVar = this.a.j3;
        wdeVar.r = false;
        wdeVar.O(false);
        kxe kxeVar2 = new kxe(this);
        this.B0 = kxeVar2;
        kxeVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new xve(this, (byte) 15));
        this.a.post(new xve(this, (byte) 16));
        return this.fragmentView;
    }

    public final boolean d1() {
        b bVar;
        if (!this.o0 && (bVar = this.O0) != null && bVar.c.isEmpty()) {
            b bVar2 = this.O0;
            if (!bVar2.l && bVar2.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        wde wdeVar;
        if (i2 == this.currentAccount) {
            if (i == e38.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == e38.E3) {
                x1();
            } else if (i == e38.k4) {
                v1();
            } else if (i == e38.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (wdeVar = zaVar2.j3) != null) {
                            wdeVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod(), new oc((byte) 0), new sib(this, (byte) 15));
            } else if (i == e38.j4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.O0;
                if (obj2 == bVar && (zaVar = this.a) != null && zaVar.j3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.O0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    q1(true);
                }
            }
        }
    }

    public final boolean e1() {
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d != null) {
            if (d.staked <= 0) {
                if (!d.halted && !d.deposits_closed) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void f1(long j) {
        if (this.a != null) {
            k0f k0fVar = this.r0;
            if (k0fVar != null) {
                k0fVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, d93.h);
                    return;
                }
                return;
            }
            this.a.I0();
            q0(true);
            xve xveVar = this.W0;
            an.r(xveVar);
            if (j > 0) {
                an.i3(xveVar, j + 260);
            }
        }
    }

    public final void g1(y66 y66Var, View view) {
        w4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(an.M(20.0f));
            a5b a5bVar = this.g1;
            if (a5bVar == null || a5bVar.H != simpleMenuOverlay) {
                a5bVar = new a5b(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new pi0(this, (byte) 7));
                a5bVar.J = an.O(3.33f);
                a5bVar.K = an.M(4.0f);
                a5bVar.L = an.M(11.0f);
                this.g1 = a5bVar;
            }
            w4b w4bVar = a5bVar.H;
            if (!w4bVar.L) {
                if (w4bVar.g(a5bVar)) {
                    w4bVar.a(false);
                }
                a5bVar.M = view;
                if (!a5bVar.f) {
                    a5bVar.e = view;
                }
                ViewGroup viewGroup = y66Var.H;
                viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), Integer.MIN_VALUE), 0);
                int M = an.M(6.0f) + viewGroup.getMeasuredHeight();
                w4bVar.c(((View) w4bVar.getParent()).getHeight());
                w4bVar.b(view);
                float[] fArr = w4bVar.t0;
                boolean z = true;
                float height = w4bVar.r0 - (fArr[1] + view.getHeight());
                float f = fArr[1] - w4bVar.q0;
                if (height >= M || f <= height) {
                    z = false;
                }
                a5bVar.N = z;
                y66Var.G0 = w4bVar;
                y66Var.H0 = a5bVar;
                y66Var.c0();
            }
            View view2 = this.fragmentView;
            if (view2 instanceof lxe) {
                lxe lxeVar = (lxe) view2;
                lxeVar.R();
                lxeVar.c0 = y66Var;
                lxeVar.d0 = false;
                return;
            }
            return;
        }
        y66Var.c0();
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(lce.m(this.V));
        this.h = arrayList.size();
        axe axeVar = this.f;
        lce lceVar = new lce(-4);
        lceVar.c = axeVar;
        lceVar.A = -1;
        lceVar.e = true;
        arrayList.add(lceVar);
        arrayList.add(lce.m(this.K0));
        if (this.f0 != null && e1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            df5 e = df5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(lce.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = qo6.M0(2131742441, null);
            String M02 = qo6.M0(2131742440, null);
            int i = gxe.b;
            lce M = lce.M(gxe.class);
            M.k = 2131232870;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = qo6.M0(2131742510, null);
            String M04 = qo6.M0(2131742509, null);
            lce M2 = lce.M(gxe.class);
            M2.k = 2131232868;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = qo6.M0(2131742626, null);
            String M06 = qo6.M0(2131742625, null);
            lce M3 = lce.M(gxe.class);
            M3.k = 2131232872;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(lce.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(lce.k(this.l0));
            }
            arrayList.add(lce.r(this.w0, true));
        }
        pj6 pj6Var = this.i0;
        if (pj6Var != null) {
            this.k0 = false;
            pj6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void h1() {
        this.Q0 = false;
        k0f k0fVar = this.r0;
        if (k0fVar != null) {
            k0fVar.b(false);
        }
        this.n0 = 0;
        zt1 zt1Var = this.A0;
        if (zt1Var != null) {
            zt1Var.setPosition(0);
        }
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131742363, null);
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        cxe cxeVar = this.e;
        if (cxeVar != null) {
            cxeVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        me5 me5Var;
        Object obj = lceVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
        } else if (lceVar.d == -10001 && (me5Var = this.P0) != null) {
            me5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) lceVar.H, null, null, null, null, getResourceProvider());
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        uze uzeVar;
        if ((view instanceof ize) && (uzeVar = this.s0) != null) {
            uzeVar.T((ize) view);
            return true;
        }
        if (view instanceof yp2) {
            Object obj = lceVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = tge.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String p = qz6.p(kq7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                y66 K = y66.K(this, view);
                K.b(2131232237, qo6.M0(2131750432, null), new Runnable(this) {
                    public final pxe b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = l;
                        pxe pxeVar = this.b;
                        switch (b) {
                            case 0:
                                pxeVar.R0(str);
                                return;
                            case 1:
                                an.g(str);
                                x51.b0(pxeVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = pxeVar.getParentActivity();
                                krd resourceProvider = pxeVar.getResourceProvider();
                                String str2 = l;
                                pxeVar.showDialog(new bxa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232218, qo6.M0(2131751685, null), new Runnable(this) {
                    public final pxe b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = p;
                        pxe pxeVar = this.b;
                        switch (b) {
                            case 0:
                                pxeVar.R0(str);
                                return;
                            case 1:
                                an.g(str);
                                x51.b0(pxeVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = pxeVar.getParentActivity();
                                krd resourceProvider = pxeVar.getResourceProvider();
                                String str2 = p;
                                pxeVar.showDialog(new bxa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232378, qo6.M0(2131745015, null), new Runnable(this) {
                    public final pxe b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = p;
                        pxe pxeVar = this.b;
                        switch (b) {
                            case 0:
                                pxeVar.R0(str);
                                return;
                            case 1:
                                an.g(str);
                                x51.b0(pxeVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = pxeVar.getParentActivity();
                                krd resourceProvider = pxeVar.getResourceProvider();
                                String str2 = p;
                                pxeVar.showDialog(new bxa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131231919, qo6.M0(2131742341, null), new lse(this, nftitem, (byte) 12), false);
                g1(K, view);
                return true;
            }
        }
        return false;
    }

    public final void k1() {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        z71 z71Var = this.N0;
        if (F.R() && F.e()) {
            z = true;
        } else {
            z = false;
        }
        z71Var.setEnabled(z);
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        df5.e(this.currentAccount).k(false);
        v1();
        me5 me5Var = this.P0;
        if (me5Var != null && !me5Var.h && !me5Var.i && me5Var.m == null) {
            me5Var.f();
        }
        String A = F.A();
        if (!TextUtils.isEmpty(A)) {
            this.e.setCardNumber(v0(A.toUpperCase()));
        }
    }

    public final void l1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.K;
        if (!rect.isEmpty() && this.H.isAttachedToWindow()) {
            cxe cxeVar = this.e;
            mtd mtdVar = this.I;
            Matrix matrix = this.L;
            if (cxeVar.g(mtdVar, matrix)) {
                float width = rect.width();
                float height = rect.height();
                int i = 0;
                while (true) {
                    fArr = this.O;
                    fArr2 = this.P;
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
                mtd mtdVar2 = this.I;
                int[] iArr = this.S;
                mtdVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = xr1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float V1 = an.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = V1;
                    int i6 = i5 + 1;
                    fArr3[i6] = an.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                cxe cxeVar2 = this.e;
                Matrix matrix4 = cxeVar2.c;
                Matrix matrix5 = cxeVar2.e;
                Matrix matrix6 = cxeVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!cxeVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        cxeVar2.n = true;
                        cxeVar2.R.invalidate();
                    }
                }
                float V12 = an.V1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(V12);
                this.F0.setScaleY(V12);
            }
        }
    }

    public final void m1() {
        mtd mtdVar;
        float i;
        boolean z;
        float f;
        float f2;
        cxe cxeVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        cxe cxeVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (mtdVar = this.I) != null && this.simpleActionBar != null) {
            mtdVar.bringToFront();
            View m = this.a.i3.m(this.h);
            za zaVar = this.a;
            if (m == null) {
                if (zaVar.i3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((zaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
            }
            this.J0 = i;
            int i3 = (this.U0 > 0.0f ? 1 : (this.U0 == 0.0f ? 0 : -1));
            if (i3 <= 0 && this.T0 <= 0.0f) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (i3 > 0) {
                    i = 0.0f;
                } else {
                    i = (1.0f - this.T0) * i;
                }
            }
            if (z) {
                f = 15.0f;
            } else {
                f = 20.0f;
            }
            float M = an.M(f);
            FrameLayout frameLayout = this.q0;
            if (frameLayout != null) {
                frameLayout.setTranslationZ(M);
            }
            View view = this.S0;
            if (view != null) {
                view.setTranslationZ(M);
            }
            this.I0 = i;
            p1();
            if (m != null) {
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + an.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float V1 = an.V1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(cxeVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(V1);
            this.e.setScaleY(V1);
            this.e.setAlpha(1.0f - Utilities.l(an.B1(i, 0.75f, 1.0f)));
            cxe cxeVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            cxeVar3.setVisibility(i2);
            int[] iArr = this.U;
            int[] iArr2 = this.T;
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                r16 = 1;
                this.e.setTranslationX(((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]));
                this.e.setTranslationY(this.f.getY() + m.getY() + (iArr2[1] - iArr[1]) + f2);
            } else {
                r16 = 1;
            }
            if (z) {
                if (this.U0 == 0.0f) {
                    z3 = r16;
                } else {
                    z3 = false;
                }
                float f4 = this.T0;
                if (z3) {
                    min = 0.3f * f4;
                    f3 = 0.6f;
                } else {
                    min = Math.min(1.0f, 1.8f * f4) * 0.06f;
                    f3 = 0.84f;
                }
                float f5 = min + f3;
                this.simpleActionBar.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                float M2 = an.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = qz6.c(0.9f - f5, this.e.getHeight(), 2.0f, f7);
                }
                float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
                if (!z3) {
                    f4 = Math.min(1.0f, f4 * 2.0f);
                }
                if (m != null) {
                    this.a.getLocationInWindow(iArr2);
                    float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                    float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                    float l = Utilities.l(1.0f - ((f7 - y) / (this.e.getHeight() * 0.5f)));
                    if (l >= 1.0f) {
                        an.r(this.W0);
                        ValueAnimator valueAnimator = this.V0;
                        if (valueAnimator != null) {
                            this.V0 = null;
                            valueAnimator.cancel();
                        }
                        this.T0 = 0.0f;
                        this.U0 = 0.0f;
                        m1();
                        return;
                    }
                    width = an.V1(width, width2, l);
                    f7 = an.V1(f7, y, l);
                    f5 = an.V1(f5, 1.0f, l);
                    f4 = an.V1(f4, 1.0f, l);
                }
                this.e.setPivotX(cxeVar2.getWidth() * 0.5f);
                this.e.setPivotY(0.0f);
                this.e.setScaleX(f5);
                this.e.setScaleY(f5);
                this.e.setTranslationX(width);
                this.e.setTranslationY(f7);
                this.e.setAlpha(f4);
            }
            if (i > 0.0f) {
                z2 = r16;
            } else {
                z2 = false;
            }
            if (this.J != z2 && (linearLayout = this.D0) != null) {
                Rect rect = this.K;
                if (z2) {
                    if (linearLayout.getWidth() != 0 && this.D0.getHeight() != 0) {
                        rect.set(this.D0.getLeft(), this.D0.getTop(), this.D0.getRight(), this.D0.getBottom());
                    }
                }
                this.e.setOnFrontContentPresented(null);
                an.F2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    l1();
                } else {
                    cxe cxeVar4 = this.e;
                    cxeVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = cxeVar4.Q;
                    an.F2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    zxe zxeVar = cxeVar4.S;
                    zxeVar.setScaleX(1.0f);
                    zxeVar.setScaleY(1.0f);
                    cxeVar4.I.addView(linearLayout2, cxeVar4.U);
                    this.D0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    l1();
                }
                this.I.invalidate();
            }
            n1(i);
            if (this.J) {
                l1();
            }
            float f8 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f8);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-an.M(8.0f)));
            }
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(ord.A6);
        this.E0.setTextColor(an.f2(f, -1, themedColor));
        ip ipVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = gr2.f(fArr[8], jze.q(-7868417, 0, fArr), jze.q(-7868417, 3, fArr));
        }
        ipVar.setTextColor(an.f2(f, i, gr2.p(themedColor, 143)));
        aye ayeVar = this.G0;
        if (ayeVar != null) {
            ayeVar.y = an.f2(f, -1, getThemedColor(ord.xi));
        }
        fxe fxeVar = this.H0;
        if (fxeVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = gr2.f(fArr2[8], jze.q(-9577217, 0, fArr2), jze.q(-9577217, 3, fArr2));
            }
            fxeVar.a = gr2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        boolean z;
        float f;
        float f2;
        if (this.M0 != null && this.N0 != null) {
            float f3 = jze.k(getThemedColor(ord.U6))[0];
            if (f3 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int c = jze.c(getThemedColor(ord.xi), fArr);
            if (z) {
                f2 = f3 + 0.25f;
                f = 1.0f;
            } else {
                f = f3 - 0.2f;
                f2 = 0.0f;
            }
            float[] k = jze.k(c);
            float f4 = k[0];
            int i = -16777216;
            if (f4 < f2 || f4 > f) {
                c = (c & (-16777216)) | (jze.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
            }
            if (c != this.Z0) {
                this.Z0 = c;
                if (gr2.h(c) <= 0.550000011920929d) {
                    i = getThemedColor(ord.Bi);
                }
                z71[] z71VarArr = {this.M0, this.N0};
                for (int i2 = 0; i2 < 2; i2++) {
                    z71 z71Var = z71VarArr[i2];
                    z71Var.setColor(c);
                    z71Var.setTextColor(i);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zg9 zg9Var = this.Y0;
        if (zg9Var != null) {
            if (z) {
                zg9Var.e();
            }
            return false;
        }
        k0f k0fVar = this.r0;
        if (k0fVar != null && k0fVar.H) {
            if (z) {
                k0fVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        kxe kxeVar = this.B0;
        if (kxeVar != null) {
            kxeVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        cee z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (rxe.k0.compareAndSet(false, true)) {
            rxe.l0.postRunnable(new cj1(context, (byte) 27));
        }
        getNotificationCenter().b(this, e38.i4);
        getNotificationCenter().b(this, e38.E3);
        getNotificationCenter().b(this, e38.j4);
        getNotificationCenter().b(this, e38.k4);
        getNotificationCenter().b(this, e38.s0);
        c F = c.F(this.currentAccount);
        me5 D = F.D();
        this.P0 = D;
        xve xveVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(xveVar)) {
            arrayList.add(xveVar);
        }
        f53 f53Var = this.f1;
        if (f53Var != null) {
            f53Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new f53(F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod(), new oc((byte) 0), new sib(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zg9 zg9Var = this.Y0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.Y0);
            this.Y0 = null;
        }
        an.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        uze uzeVar = this.s0;
        if (uzeVar != null) {
            uzeVar.p();
        }
        cxe cxeVar = this.e;
        if (cxeVar != null) {
            cxeVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        me5 me5Var = this.P0;
        if (me5Var != null) {
            me5Var.d.remove(this.R0);
        }
        i1();
        kxe kxeVar = this.B0;
        if (kxeVar != null) {
            kxeVar.b(null);
        }
        getNotificationCenter().n(this, e38.i4);
        getNotificationCenter().n(this, e38.E3);
        getNotificationCenter().n(this, e38.j4);
        getNotificationCenter().n(this, e38.k4);
        getNotificationCenter().n(this, e38.s0);
        an.r(this.h0);
        an.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        f53 f53Var = this.f1;
        if (f53Var != null) {
            f53Var.run();
            this.f1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.w0 != null) {
            s1(0);
            s1(1);
            this.w0.requestLayout();
        }
        pj6 pj6Var = this.i0;
        if (pj6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pj6Var.getLayoutParams();
            layoutParams.bottomMargin = an.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        zg9 zg9Var = this.Y0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.Y0);
            this.Y0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                a1();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
            alertDialog$Builder.j(qo6.M0(2131746865, null), new yve(this));
            alertDialog$Builder.g(qo6.M0(2131751695, null), null);
            int i2 = ord.F5;
            alertDialog$Builder.l(2131624137, 72, ord.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.post(new xve(this, (byte) 15));
        }
        c.F(this.currentAccount).O();
        if (this.P0 != null && c.F(this.currentAccount).R()) {
            this.P0.d();
        }
        k1();
        if (this.a != null) {
            q1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.E0 != null && this.F0 != null && this.e != null) {
                n1(this.I0);
            }
            cxe cxeVar = this.e;
            if (cxeVar != null && this.M0 != null && this.N0 != null) {
                o1(cxeVar.getStickerStyle());
            }
            pj6 pj6Var = this.i0;
            if (pj6Var != null) {
                pj6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            zwe zweVar = this.W;
            if (zweVar != null) {
                zweVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null && n4bVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(an.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, tzg.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        n4b n4bVar2 = this.simpleActionBar;
        if (n4bVar2 != null) {
            n4bVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(an.M(20.0f));
        }
        getBaseSimpleGlass().p = new sd0(this, (byte) 13);
    }

    public final void p1() {
        za zaVar = this.a;
        if (zaVar != null && this.e != null) {
            float b = zaVar.H2.b(1);
            float min = Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
        }
    }

    public final void q0(boolean z) {
        float f;
        long j;
        d93 d93Var;
        an.r(this.W0);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.U0 == f) {
            return;
        }
        this.U0 = f;
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        m1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T0, f);
        this.V0 = ofFloat;
        if (z) {
            j = 260;
        } else {
            j = 120;
        }
        ofFloat.setDuration(j);
        ValueAnimator valueAnimator2 = this.V0;
        if (z) {
            d93Var = new d93(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            d93Var = new d93(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(d93Var);
        this.V0.addUpdateListener(new awe(this, (byte) 1));
        this.V0.addListener(new dqe(this, (byte) 7));
        this.V0.start();
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        cee[] ceeVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (cee ceeVar : ceeVarArr) {
                if (ceeVar != null) {
                    ceeVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new xve(this, (byte) 16));
        }
        if (!d1) {
            for (cee ceeVar2 : ceeVarArr) {
                if (ceeVar2 != null) {
                    r1(ceeVar2, z);
                }
            }
            lwe lweVar = this.w0;
            if (lweVar != null) {
                lweVar.post(new xve(this, (byte) 8));
                this.w0.post(new xve(this, (byte) 9));
            }
        }
    }

    public final void r0() {
        n4b n4bVar;
        if (this.I != null && (n4bVar = this.simpleActionBar) != null && (n4bVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                an.F2(this.I);
                this.simpleActionBar.addView(this.I, tzg.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new xve(this, (byte) 16));
        }
    }

    public final void s1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        cee ceeVar = this.C0[i];
        if (ceeVar != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                i2 = zaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = an.M(4.0f);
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
                i5 = an.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (ceeVar.getPaddingTop() != i7 || ceeVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = ceeVar.canScrollVertically(-1);
                if (i == 1) {
                    ceeVar.setPadding(an.M(9.0f), i7, an.M(9.0f), i8);
                } else {
                    ceeVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    ceeVar.i3.g1(0, 0);
                }
            }
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(16.0f), an.M(14.0f), an.M(16.0f), an.M(14.0f));
        int i = ord.c6;
        e4a d0 = ord.d0(getThemedColor(i), 2, -1);
        msd M = qsd.M(i);
        krd resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        qsd.j(frameLayout, d0, null, M, resourceProvider);
        qsd.X(textView, ord.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(19);
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        qsd.s(imageView, ord.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, tzg.e(-2, -2, 21));
        frameLayout.setOnClickListener(new jr3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        m6h.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, tzg.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        View view;
        boolean z;
        int i;
        lwe lweVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (lweVar = this.w0) != null) {
                this.y0 = D0;
                lweVar.invalidate();
            }
            if (B0()) {
                view = (View) this.w0.getParent();
            } else {
                view = null;
            }
            int i2 = 0;
            if (view != null && (this.u0 > 0.0f || this.v0 != null)) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.q0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            View view2 = (View) this.a.getParent();
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar != null) {
                i2 = n4bVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + an.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + an.M(2.0f);
                float M = (an.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            u0(this.V);
            u0(this.K0);
            u0(this.l0);
            View view3 = this.S0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.S0.getLayoutParams().height = i2;
                this.S0.requestLayout();
            }
        }
    }

    public final void u0(ViewGroup viewGroup) {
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

    public final void u1() {
        k0f k0fVar = this.r0;
        if (k0fVar != null && this.A0 != null && k0fVar.x != 0.0f) {
            k0fVar.x = 0.0f;
            k0fVar.c.setVisibility(8);
            k0fVar.invalidate();
        }
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v1() {
        za zaVar;
        wde wdeVar;
        long max;
        TL_wallet.walletStakingInfo d;
        s1f s1fVar;
        df5 e = df5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (s1fVar = this.f0) != null) {
            s1fVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            df5 e2 = df5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
            long j = 0;
            if (d2 == null) {
                max = 0;
            } else {
                max = Math.max(0L, d2.staked);
            }
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                cxe cxeVar = this.e;
                cxeVar.getClass();
                aye ayeVar = new aye(cxeVar);
                this.G0 = ayeVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(ayeVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) cye.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749175, null));
            fxe fxeVar = this.H0;
            fxe fxeVar2 = fxeVar;
            if (fxeVar == null) {
                ?? characterStyle = new CharacterStyle();
                characterStyle.a = -9577217;
                this.H0 = characterStyle;
                fxeVar2 = characterStyle;
            }
            spannableStringBuilder.setSpan(fxeVar2, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            ip ipVar = this.F0;
            if (isEmpty) {
                ipVar.setText(T0(1));
            } else {
                ipVar.setText(s);
            }
            n1(this.I0);
            cxe cxeVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            cxeVar2.k(max, j);
        }
        x1();
        if (e1 != this.g0 && (zaVar = this.a) != null && (wdeVar = zaVar.j3) != null) {
            wdeVar.O(true);
        }
    }

    public final void w1() {
        df5 e;
        TL_wallet.walletStakingInfo d;
        CharSequence V;
        xve xveVar = this.h0;
        an.r(xveVar);
        if (this.e0 != null && (d = (e = df5.e(this.currentAccount)).d()) != null && d.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            hr2 hr2Var = new hr2(2131231969, 0);
            hr2Var.d = false;
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
            spannableStringBuilder.setSpan(new zw4(ord.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int o = e.o();
            TextView textView = this.e0;
            if (o > 0) {
                V = qo6.V(null, null, 2131742376, spannableStringBuilder, df5.c(o));
            } else {
                V = qo6.V(null, null, 2131742375, spannableStringBuilder);
            }
            textView.setText(V);
            if (o > 0) {
                an.i3(xveVar, 1000L);
            }
        }
    }

    public final void x1() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        if (this.W == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        boolean z5 = false;
        if (this.W.isAttachedToWindow() && this.W.isLaidOut()) {
            z = true;
        } else {
            z = false;
        }
        zwe zweVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(F.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        zweVar.j(frameLayout, z2, z);
        if (TextUtils.isEmpty(F.A())) {
            j = 0;
        } else {
            ArrayList arrayList = F.K;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qe5 qe5Var = (qe5) obj;
                if (!qe5Var.e) {
                    long j2 = qe5Var.c;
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
            this.a0.setText(y0(2131742504, j));
        }
        this.W.j(this.Z, z3, z);
        long j3 = sgb.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(y0(2131742542, j3));
        }
        this.W.j(this.b0, z4, z);
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z5 = true;
        }
        w1();
        this.W.j(this.d0, z5, z);
    }

    public final CharSequence y0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        hr2 hr2Var = new hr2(2131231969, 0);
        hr2Var.d = false;
        spannableStringBuilder.setSpan(hr2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new zw4(ord.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return qo6.V(null, null, i, spannableStringBuilder);
    }

    public final cee z0() {
        View currentView;
        if (B0()) {
            zt1 zt1Var = this.A0;
            if (zt1Var == null) {
                currentView = null;
            } else {
                currentView = zt1Var.getCurrentView();
            }
            if (currentView instanceof cee) {
                return (cee) currentView;
            }
        }
        return null;
    }
}
