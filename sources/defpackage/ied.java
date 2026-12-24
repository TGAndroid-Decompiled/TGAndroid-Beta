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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class ied extends uuc implements f38 {
    public static Typeface g1;
    public gu1 A0;
    public eed B0;
    public LinearLayout D0;
    public kp E0;
    public kp F0;
    public ted G0;
    public View H;
    public zdd H0;
    public kac I;
    public float I0;
    public boolean J;
    public float J0;
    public z8c K0;
    public float L0;
    public f81 M0;
    public f81 N0;
    public b O0;
    public te5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public fdd V;
    public ValueAnimator V0;
    public tdd W;
    public FrameLayout X;
    public c5b X0;
    public TextView Y;
    public eh9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public wdd e;
    public TextView e0;
    public boolean e1;
    public udd f;
    public kid f0;
    public n53 f1;
    public boolean g0;
    public int h;
    public vj6 i0;
    public udd j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public xdd n;
    public boolean o0;
    public y5d p0;
    public FrameLayout q0;
    public int r;
    public chd r0;
    public boolean s;
    public mgd s0;
    public float u0;
    public ValueAnimator v0;
    public fdd w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final l3b w = new l3b(this, (byte) 17);
    public final c04 x = new c04(this, (byte) 3);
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
    public final pcd h0 = new pcd(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final yuc[] C0 = new yuc[2];
    public final pcd R0 = new pcd(this, (byte) 6);
    public final pcd W0 = new pcd(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = g1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                bm.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                g1 = build;
                return build;
            }
            Typeface r1 = cn.r1("fonts/rmono.ttf");
            g1 = r1;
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
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && w1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void T0(Context context, int i, TL_wallet.walletTransaction wallettransaction, fyc fycVar, dyc dycVar, byte[] bArr, rk2 rk2Var, h8c h8cVar) {
        TL_wallet.nftItem nftitem;
        String str;
        oz7[] oz7VarArr;
        View[] viewArr;
        dyc dycVar2;
        LinearLayout r0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                meb mebVar = new meb(context, i, 0L, h8cVar, null);
                mebVar.j3 = wallettransaction;
                aa8 c = aa8.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                mebVar.Z1.setStatusPill(str);
                mebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                mebVar.show();
                return;
            }
        }
        boolean z = true;
        oz7[] oz7VarArr2 = new oz7[1];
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
        if (fycVar == null && rk2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232760).getPadding(rect);
            viewArr = viewArr2;
            ?? iddVar = new idd(context, h8cVar, arrayList, J, i, rect, viewArr);
            iddVar.setPosition(i2);
            oz7VarArr = oz7VarArr2;
            iddVar.setAdapter(new jdd(arrayList, context, h8cVar, rect, i, oz7VarArr2));
            dycVar2 = dycVar;
            r0 = iddVar;
        } else {
            oz7VarArr = oz7VarArr2;
            viewArr = viewArr2;
            dycVar2 = dycVar;
            r0 = r0(context, i, wallettransaction, fycVar, dycVar, bArr, rk2Var, h8cVar, oz7VarArr, false);
        }
        oz7[] oz7VarArr3 = oz7VarArr;
        kdd kddVar = new kdd(context, r0, h8cVar, r0, viewArr, context);
        oz7VarArr3[0] = kddVar;
        if ((r0 instanceof z5d) && dycVar2 != null) {
            kddVar.m(new a9d(dycVar2, wallettransaction, (byte) 10));
        }
        oz7 oz7Var = oz7VarArr3[0];
        if (fycVar == null) {
            z = false;
        }
        oz7Var.r0(z);
        oz7 oz7Var2 = oz7VarArr3[0];
        oz7Var2.U0 = false;
        oz7Var2.show();
    }

    public static void V0(Context context, h8c h8cVar) {
        i01 h = dg9.h(1, h8cVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(16.0f);
        int i = l8c.b5;
        Drawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        frameLayout.setBackground(Z);
        n9c.j(frameLayout, Z, M2, null, h8cVar);
        frameLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, mgf.c(-2.0f, -1));
        linearLayout.addView(new ofd(160, context, false), mgf.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131742536, null));
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(xo6.M0(2131742535, null));
        int i2 = l8c.t6;
        n9c.X(l, i2, h8cVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(cn.M(1.0f), 1.0f);
        linearLayout.addView(l, mgf.t(-1, -2, 1, 0, 0, 0, 24));
        bed bedVar = new bed(context, h8cVar);
        bedVar.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        bedVar.a(2131232870, xo6.M0(2131742438, null), xo6.M0(2131742437, null));
        linearLayout.addView(bedVar, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        bed bedVar2 = new bed(context, h8cVar);
        bedVar2.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        bedVar2.a(2131232868, xo6.M0(2131742507, null), xo6.M0(2131742506, null));
        linearLayout.addView(bedVar2, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        bed bedVar3 = new bed(context, h8cVar);
        bedVar3.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        bedVar3.a(2131232872, xo6.M0(2131742623, null), xo6.M0(2131742622, null));
        linearLayout.addView(bedVar3, mgf.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        f81 g = xyb.g(24, h8cVar, context, true);
        g.setText(xo6.M0(2131742540, null));
        linearLayout.addView(g, mgf.t(-1, 48, 1, 0, 0, 0, 0));
        anf.b(g, 0.02f, 1.1f);
        vj6 vj6Var = new vj6(context, null);
        n9c.X(vj6Var, i2, h8cVar);
        vj6Var.setTextSize(1, 13.0f);
        vj6Var.setGravity(17);
        vj6Var.setText(g1(xo6.M0(2131742363, null), l8c.Rc, h8cVar, new bj1(context, (byte) 26)));
        linearLayout.addView(vj6Var, mgf.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        i01[] i01VarArr = {h};
        i01VarArr[0].n0(true);
        i01VarArr[0].E();
        g.setOnClickListener(new g5(i01VarArr, (byte) 8));
        i01VarArr[0].show();
    }

    public static void W0(int i, h8c h8cVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            X0(context, i, A, true, null, h8cVar);
        }
    }

    public static void X0(Context context, final int i, String str, final boolean z, final dd9 dd9Var, final h8c h8cVar) {
        int i2;
        final i01 i01Var = new i01(1, h8cVar, context, false);
        i01Var.o0(-12207881);
        i01Var.F(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new hed());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, mgf.f(-2.0f, -1, 55, cn.M(12.0f), cn.M(30.0f), cn.M(12.0f), cn.M(12.0f) + cn.n));
        ged gedVar = new ged(context, str);
        if (!z) {
            gedVar.b.setText(xo6.M0(2131746061, null));
        }
        linearLayout.addView(gedVar, mgf.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131742460, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(1.0f), 1.0f);
        linearLayout.addView(textView, mgf.t(-1, -2, 1, 24, 0, 24, 20));
        final f81 f81Var = new f81(null, context, true);
        f81Var.setRoundRadius(24);
        f81Var.setColor(-1);
        f81Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new pr2(2131232848, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.M0(2131742621, null));
        } else {
            pr2 pr2Var = new pr2(2131231970, 0);
            pr2Var.c(cn.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131742436, null));
        }
        f81Var.setText(spannableStringBuilder);
        linearLayout.addView(f81Var, mgf.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (dd9Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            f81Var.setVisibility(i2);
        }
        View l = rl4.l(context, 2131231278);
        l.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        l.setContentDescription(xo6.M0(2131751964, null));
        anf.a(l);
        frameLayout.addView(l, mgf.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        i01Var.Q = frameLayout;
        i01Var.w = true;
        i01Var.w0 = false;
        i01Var.x0 = false;
        i01Var.F(-12207881);
        l.setOnClickListener(new mi(i01Var, (byte) 7));
        gedVar.f = new pz2(str, (byte) 8);
        i01Var.show();
        i01Var.t0(-12207881);
        cn.s3(i01Var, -12207881, false, null);
        cn.m3(i01Var, false);
        if (Build.VERSION.SDK_INT >= 29 && i01Var.getWindow() != null) {
            i01Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        f81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                i01 i01Var2 = i01Var;
                if (!z2) {
                    i01Var2.dismiss();
                    dd9Var.run();
                    return;
                }
                f81 f81Var2 = f81Var;
                if (f81Var2.U) {
                    return;
                }
                f81Var2.setLoading(true);
                xcd xcdVar = new xcd(f81Var2, i01Var2, h8cVar, (byte) 0);
                int i3 = i;
                c F = c.F(i3);
                F.H0(new fec(i3, xcdVar, F, (byte) 5));
            }
        });
    }

    public static SpannableStringBuilder g1(String str, int i, h8c h8cVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new lj1(i, h8cVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void o1(yuc yucVar, boolean z) {
        boolean canScrollVertically = yucVar.canScrollVertically(-1);
        yucVar.j3.O(z);
        yucVar.e0();
        if (!canScrollVertically) {
            yucVar.i3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout r0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.fyc r40, defpackage.dyc r41, byte[] r42, defpackage.rk2 r43, defpackage.h8c r44, defpackage.oz7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ied.r0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, fyc, dyc, byte[], rk2, h8c, oz7[], boolean):android.widget.LinearLayout");
    }

    public static String u0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri v1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (E0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence w0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return xo6.M0(2131742330, null);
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

    public static String w1(Uri uri) {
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

    public static SpannableStringBuilder x0(int i, long j, h8c h8cVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        pr2 pr2Var = new pr2(2131232859, 2);
        pr2Var.d = false;
        pr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new fx4(l8c.t6, h8cVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final boolean B0() {
        fdd fddVar;
        if (!this.z0 && (fddVar = this.w0) != null && fddVar.isAttachedToWindow()) {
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
        fdd fddVar = this.w0;
        if (fddVar != null && this.a != null && (fddVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void G0(Context context, c5b c5bVar, View view) {
        boolean z;
        c F = c.F(this.currentAccount);
        final g76 L = g76.L(this, view);
        L.d0(0.0f, -cn.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        g76 M = L.M();
        M.b(2131231249, xo6.M0(2131742633, null), new yq1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        h9d h9dVar = new h9d(this, linearLayout, F, L, (byte) 2);
        M.r(scrollView, mgf.o(-1, 350));
        L.b(2131232856, xo6.M0(2131742588, null), new d0d(h9dVar, L, M, (byte) 11), false);
        c8 B = L.B();
        u93 u93Var = F.h;
        String i = u93Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new go6(cn.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (u93Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final h9d h9dVar2 = new h9d(F, new boolean[]{z}, B, h9dVar, (byte) 3);
        this.b1.add(h9dVar2);
        h9dVar.run();
        L.b(2131232874, xo6.M0(2131747219, null), new Runnable(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g76 g76Var = L;
                ied iedVar = this.b;
                iedVar.getClass();
                switch (b) {
                    case 0:
                        g76Var.v();
                        iedVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        g76Var.v();
                        iedVar.presentFragment(new wgd());
                        return;
                    case 2:
                        g76Var.v();
                        iedVar.presentFragment(new uuc());
                        return;
                    default:
                        g76Var.v();
                        ied.V0(iedVar.getParentActivity(), iedVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232867, xo6.M0(2131742519, null), new Runnable(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g76 g76Var = L;
                ied iedVar = this.b;
                iedVar.getClass();
                switch (b) {
                    case 0:
                        g76Var.v();
                        iedVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        g76Var.v();
                        iedVar.presentFragment(new wgd());
                        return;
                    case 2:
                        g76Var.v();
                        iedVar.presentFragment(new uuc());
                        return;
                    default:
                        g76Var.v();
                        ied.V0(iedVar.getParentActivity(), iedVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232847, xo6.M0(2131742596, null), new Runnable(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g76 g76Var = L;
                ied iedVar = this.b;
                iedVar.getClass();
                switch (b) {
                    case 0:
                        g76Var.v();
                        iedVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        g76Var.v();
                        iedVar.presentFragment(new wgd());
                        return;
                    case 2:
                        g76Var.v();
                        iedVar.presentFragment(new uuc());
                        return;
                    default:
                        g76Var.v();
                        ied.V0(iedVar.getParentActivity(), iedVar.getResourceProvider());
                        return;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        L.b(2131232860, xo6.M0(2131742303, null), new Runnable(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g76 g76Var = L;
                ied iedVar = this.b;
                iedVar.getClass();
                switch (b) {
                    case 0:
                        g76Var.v();
                        iedVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        g76Var.v();
                        iedVar.presentFragment(new wgd());
                        return;
                    case 2:
                        g76Var.v();
                        iedVar.presentFragment(new uuc());
                        return;
                    default:
                        g76Var.v();
                        ied.V0(iedVar.getParentActivity(), iedVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        e5b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(cn.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                v4b v4bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                e5b menuOverlay = v4bVar.getMenuOverlay();
                if (menuOverlay != null && c5bVar.getParent() == v4bVar.d) {
                    menuOverlay.f(v4bVar, c5bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new xz0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final ied b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            h9d h9dVar3 = h9dVar2;
                            ied iedVar = this.b;
                            switch (b) {
                                case 0:
                                    iedVar.b1.remove(h9dVar3);
                                    return;
                                default:
                                    iedVar.b1.remove(h9dVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                h9d h9dVar3 = h9dVar2;
                ied iedVar = this.b;
                switch (b) {
                    case 0:
                        iedVar.b1.remove(h9dVar3);
                        return;
                    default:
                        iedVar.b1.remove(h9dVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        m31.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = lf5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = wallettransactionpeerstaking;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        } else {
            wallettransaction = null;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            T0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ied.J0():void");
    }

    public final void K0() {
        W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        f81 f81Var = this.N0;
        if (f81Var.U) {
            return;
        }
        f81Var.setLoading(true);
        F.H0(new fd1((Object) F, (Object) new scd(this, F, (byte) 0), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, g76 g76Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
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
        textView.setPadding(0, 0, cn.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new r75(cVar, currencyrate, g76Var, (byte) 27));
        linearLayout.addView(c8Var, mgf.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, g76 g76Var) {
        TL_wallet.currencyRate currencyrate;
        ied iedVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                pt4 pt4Var = new pt4(getParentActivity(), getResourceProvider());
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(31);
                linearLayout2.addView(pt4Var, mgf.o(200, -2));
            }
            return;
        }
        u93 u93Var = cVar2.h;
        u93Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = u93Var.f();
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
            currencyrate2 = u93.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(u93Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    u93.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            u93.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            u93.a(linkedHashSet, pq7.v1(u93Var.a).r4.g0.f);
            u93.c(linkedHashSet, xo6.D0().y);
            u93.c(linkedHashSet, xo6.D0().z);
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
                N0(g, cVar2, g76Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            iedVar = this;
            linearLayout2.addView(new l8(getParentActivity(), iedVar.resourceProvider), mgf.o(-1, 8));
        } else {
            iedVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                iedVar.N0(g, cVar, g76Var, linearLayout2, currencyrate8);
            }
            i5++;
            iedVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri v1 = v1(str);
        String w1 = w1(v1);
        if (w1 != null) {
            int i = this.currentAccount;
            pq7.v1(i).d2().a(w1, null, new it0(i, new ucd(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new kj6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(v1)) {
        } else {
            cn.g3(new pcd(this, (byte) 17));
        }
    }

    public final void Q0() {
        b bVar;
        yuc yucVar = this.C0[0];
        if (yucVar != null && yucVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && yucVar.i3.M0() >= yucVar.j3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence R0(int i) {
        kp kpVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                kpVar = this.E0;
                f = 100.0f;
            } else {
                kpVar = this.F0;
                f = 50.0f;
            }
            go6 go6Var = new go6(cn.M(f), kpVar);
            go6Var.a(l8c.q1(0.45f, -1), l8c.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(go6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void S0(boolean z) {
        if (lf5.e(this.currentAccount).i()) {
            ax2.v(null, 2131742370, d61.b0(this), 2131624012, 36);
        } else {
            presentFragment(new jid(z));
        }
    }

    public final void U0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            meb mebVar = new meb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            mebVar.g3 = nftitem;
            if (this.s0 != null) {
                mebVar.h3 = new rdd(this, tL_starGiftUnique, nftitem);
                mebVar.i3 = new sdd(this, nftitem);
            }
            mebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(mebVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        h8c resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = nxc.l(hwc.w0, nftitem);
            if (l != null) {
                int i6 = hwc.w0;
                o oVar = new o(parentActivity, l, resourceProvider, (byte) 29);
                TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = l;
                tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i6).sendRequest(tLMethod_fragment_getCollectibleInfo, new kd5(oVar, (byte) 1));
                return;
            }
            int i7 = l8c.U6;
            int u0 = l8c.u0(i7, resourceProvider);
            int i8 = l8c.A6;
            l8c.u0(i8, resourceProvider);
            i01 i01Var = new i01(1, resourceProvider, (Context) parentActivity, false);
            i01Var.d0 = i7;
            i01Var.o0(u0);
            i01Var.F(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(cn.M(12.0f), cn.M(28.0f), cn.M(12.0f), cn.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(12.0f));
            yg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232876).mutate();
            int i9 = l8c.t6;
            n9c.x(yg0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            xz5 c = gq2.c(nftitem, false);
            if (c != null) {
                yg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                yg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(yg0Var, mgf.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = xo6.M0(2131742616, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            rl4.w(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, mgf.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            n9c.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, mgf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, mgf.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = cn.M(16.0f);
                int i12 = l8c.X5;
                int u02 = l8c.u0(i12, resourceProvider);
                int i13 = l8c.c6;
                int u03 = l8c.u0(i13, resourceProvider);
                l4a h0 = l8c.h0(M, M, M, M, u02, u03, u03);
                j9c M2 = n9c.M(i12);
                j9c M3 = n9c.M(i13);
                linearLayout3.setBackground(h0);
                n9c.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742338;
                } else {
                    i2 = 2131742442;
                }
                String M0 = xo6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232889;
                } else {
                    i3 = 2131232880;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = l8c.A6;
                n9c.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, mgf.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                rl4.w(textView3, i14, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, mgf.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, mgf.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                i10 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                r3c r3cVar = new r3c(parentActivity, resourceProvider);
                int M4 = cn.M(10.0f);
                int i15 = l8c.X5;
                ShapeDrawable Z = l8c.Z(M4, l8c.u0(i15, resourceProvider));
                j9c M5 = n9c.M(i15);
                r3cVar.setBackground(Z);
                n9c.j(r3cVar, Z, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i16);
                    i16++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    r3cVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(r3cVar, mgf.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            f81 f81Var = new f81(resourceProvider, parentActivity, true);
            f81Var.setRoundRadius(24);
            f81Var.setText(xo6.M0(2131742502, null));
            linearLayout.addView(f81Var, mgf.o(-1, 48));
            i01Var.Q = scrollView;
            i01Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new o2c(i01Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new hpc(parentActivity, (byte) 2));
            f81Var.setOnClickListener(new hpc(i01Var, (byte) 3));
            i01Var.show();
            i01Var.F(u0);
            cn.s3(i01Var, u0, false, null);
        }
    }

    public final void Y0() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = eh9.k(this, this.X0, new vb((byte) 14), new ucd(this, (byte) 3), new pcd(this, (byte) 14));
            }
        }
    }

    public final void Z0(boolean z) {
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
            r1();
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
                this.A0.n(false);
            }
            if (z2 && this.u0 != f) {
                this.q0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
                this.v0 = ofFloat;
                ofFloat.setDuration(250L);
                this.v0.setInterpolator(m93.h);
                this.v0.addUpdateListener(new tcd(this, (byte) 0));
                this.v0.addListener(new v7(this, f, (byte) 8));
                this.v0.start();
            } else {
                a1(f);
                this.A0.n(false);
            }
            if (this.a != null && this.z0 != b1()) {
                n1(false);
            }
        }
    }

    public final void a1(float f) {
        this.u0 = f;
        this.q0.setAlpha(f);
        q1();
        int round = Math.round(cn.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            p1(0);
            p1(1);
        }
    }

    public final boolean b1() {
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

    public final boolean c1() {
        TL_wallet.walletStakingInfo d = lf5.e(this.currentAccount).d();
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

    @Override
    public final boolean canBeginSlide() {
        mgd mgdVar = this.s0;
        if ((mgdVar == null || !mgdVar.t0) && super.canBeginSlide()) {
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
        f1();
        eed eedVar = this.B0;
        if (eedVar != null) {
            eedVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        yuc[] yucVarArr = this.C0;
        yucVarArr[0] = null;
        yucVarArr[1] = null;
        te5 te5Var = this.P0;
        if (te5Var != null && !te5Var.a.isEmpty()) {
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
        mgd mgdVar = this.s0;
        if (mgdVar != null) {
            mgdVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        cq6 cq6Var = new cq6(this, context);
        cq6Var.addView(createView, mgf.c(-1.0f, -1));
        this.fragmentView = cq6Var;
        n9c.h(l8c.U6, getResourceProvider(), cq6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        b5b E = this.simpleActionBar.E();
        c5b a = E.a(2, 2131232709);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ied iedVar = this.b;
                switch (b) {
                    case 0:
                        iedVar.Y0();
                        return;
                    case 1:
                        iedVar.presentFragment(new usc(6, null));
                        return;
                    case 2:
                        iedVar.K0();
                        return;
                    case 3:
                        iedVar.L0();
                        return;
                    default:
                        iedVar.M0();
                        return;
                }
            }
        });
        c5b a2 = E.a(1, 2131231253);
        a2.setOnClickListener(new r75(this, context, a2, (byte) 26));
        fdd fddVar = new fdd(this, context, (byte) 1);
        this.V = fddVar;
        fddVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(4.0f));
        tdd tddVar = new tdd(this, context);
        this.W = tddVar;
        tddVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new pcd(this, (byte) 18));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(xo6.M0(2131742305, null));
        this.X = s0(this.Y, new pcd(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = s0(textView2, new pcd(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = s0(textView3, new pcd(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = s0(textView4, new pcd(this, (byte) 2));
        this.f0 = new kid(context, getResourceProvider(), new pcd(this, (byte) 3), new pcd(this, (byte) 4));
        this.V.addView(this.W, mgf.c(-2.0f, -1));
        vj6 vj6Var = new vj6(context, null);
        this.i0 = vj6Var;
        this.k0 = false;
        vj6Var.setAlpha(0.0f);
        vj6 vj6Var2 = this.i0;
        int i = l8c.t6;
        n9c.X(vj6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(g1(xo6.M0(2131742363, null), l8c.Rc, this.resourceProvider, new bj1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, mgf.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        udd uddVar = new udd(this, context, (byte) 0);
        this.j0 = uddVar;
        uddVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = l8c.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = l8c.c6;
        l4a X = l8c.X(themedColor, l8c.s(themedColor2, getThemedColor(i3)), 16, 16);
        j9c M = n9c.M(i2);
        j9c p = n9c.p(i2, i3);
        h8c resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        n9c.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, mgf.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = cn.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232877);
        this.m0.addView(imageView, mgf.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        n9c.X(textView5, l8c.k7, this.resourceProvider);
        ax2.q(16.0f, 1, 2131742463, textView5, null);
        this.m0.addView(textView5, mgf.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ied iedVar = this.b;
                switch (b) {
                    case 0:
                        iedVar.Y0();
                        return;
                    case 1:
                        iedVar.presentFragment(new usc(6, null));
                        return;
                    case 2:
                        iedVar.K0();
                        return;
                    case 3:
                        iedVar.L0();
                        return;
                    default:
                        iedVar.M0();
                        return;
                }
            }
        });
        anf.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, mgf.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, mgf.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        kac kacVar = new kac(this, context);
        this.I = kacVar;
        kacVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        wdd wddVar = new wdd(this, context);
        this.e = wddVar;
        wddVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ied iedVar = this.b;
                switch (b) {
                    case 0:
                        iedVar.Y0();
                        return;
                    case 1:
                        iedVar.presentFragment(new usc(6, null));
                        return;
                    case 2:
                        iedVar.K0();
                        return;
                    case 3:
                        iedVar.L0();
                        return;
                    default:
                        iedVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        udd uddVar2 = new udd(this, context, (byte) 1);
        this.f = uddVar2;
        uddVar2.setImportantForAccessibility(2);
        xdd xddVar = new xdd(this, context);
        this.n = xddVar;
        xddVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, mgf.c(-2.0f, -1));
        cq6Var.addView(this.n, mgf.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(uwc.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        z8c z8cVar = new z8c((byte) 23, context, this);
        this.K0 = z8cVar;
        z8cVar.setOrientation(0);
        this.K0.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        f81 f81Var = new f81(this.resourceProvider, context, true);
        f81Var.setRoundRadius(24);
        this.M0 = f81Var;
        f81Var.setText(xo6.M0(2131742645, null));
        this.K0.addView(this.M0, mgf.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ied iedVar = this.b;
                switch (b) {
                    case 0:
                        iedVar.Y0();
                        return;
                    case 1:
                        iedVar.presentFragment(new usc(6, null));
                        return;
                    case 2:
                        iedVar.K0();
                        return;
                    case 3:
                        iedVar.L0();
                        return;
                    default:
                        iedVar.M0();
                        return;
                }
            }
        });
        f81 f81Var2 = new f81(this.resourceProvider, context, true);
        f81Var2.setRoundRadius(24);
        this.N0 = f81Var2;
        f81Var2.setText(xo6.M0(2131742441, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final ied b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ied iedVar = this.b;
                switch (b) {
                    case 0:
                        iedVar.Y0();
                        return;
                    case 1:
                        iedVar.presentFragment(new usc(6, null));
                        return;
                    case 2:
                        iedVar.K0();
                        return;
                    case 3:
                        iedVar.L0();
                        return;
                    default:
                        iedVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, mgf.m(1.0f, 0, 48, 4, 0, 0));
        l1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        mgd mgdVar2 = new mgd(this, this.e, new s8b(this, cq6Var, false, (byte) 8), null);
        this.s0 = mgdVar2;
        cq6Var.addView(mgdVar2, mgf.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new fdd(this, context, (byte) 0);
        gu1 gu1Var = new gu1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = gu1Var;
        gu1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new aq0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        y5d m = this.A0.m(-2, true);
        this.p0 = m;
        m.i(i, l8c.A6, i, i3, i2);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        no0 m2 = fie.m(this.resourceProvider);
        y5d y5dVar = this.p0;
        io0 c = baseSimpleGlass.c.c(y5dVar, null, false);
        c.q(m2);
        c.s(cn.M(20.0f));
        y5dVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(cn.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        chd chdVar = new chd(context, this.p0, this.resourceProvider, new ucd(this, (byte) 0), new ucd(this, (byte) 1), new ucd(this, (byte) 2));
        this.r0 = chdVar;
        chdVar.setClipChildren(false);
        chd chdVar2 = this.r0;
        io0 c2 = baseSimpleGlass.c.c(chdVar2, null, false);
        c2.q(m2);
        c2.s(cn.M(20.0f));
        chdVar2.y = c2;
        chdVar2.invalidate();
        this.q0.addView(this.r0, mgf.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        r1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        mgd mgdVar3 = this.s0;
        if (mgdVar3 != null) {
            childCount = viewGroup.indexOfChild(mgdVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, mgf.e(-1, 40, 48));
        Z0(this.o0);
        te5 te5Var2 = this.P0;
        if (te5Var2 != null) {
            this.s0.a0(te5Var2);
        }
        this.a.l(new ucb(this, (byte) 16));
        suc sucVar = this.a.j3;
        sucVar.r = false;
        sucVar.O(false);
        eed eedVar2 = new eed(this);
        this.B0 = eedVar2;
        eedVar2.b(this.a);
        h1();
        this.O0.i();
        this.simpleActionBar.post(new pcd(this, (byte) 15));
        this.a.post(new pcd(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(long j) {
        if (this.a != null) {
            chd chdVar = this.r0;
            if (chdVar != null) {
                chdVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, m93.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            pcd pcdVar = this.W0;
            cn.r(pcdVar);
            if (j > 0) {
                cn.h3(pcdVar, j + 260);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        suc sucVar;
        if (i2 == this.currentAccount) {
            if (i == j38.i4 && this.E0 != null) {
                h1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == j38.E3) {
                u1();
            } else if (i == j38.k4) {
                s1();
            } else if (i == j38.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (sucVar = zaVar2.j3) != null) {
                            sucVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new oc((byte) 0), new zib(this, (byte) 14));
            } else if (i == j38.j4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.O0;
                if (obj2 == bVar && (zaVar = this.a) != null && zaVar.j3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.O0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    n1(true);
                }
            }
        }
    }

    public final void e1() {
        this.Q0 = false;
        chd chdVar = this.r0;
        if (chdVar != null) {
            chdVar.b(false);
        }
        this.n0 = 0;
        gu1 gu1Var = this.A0;
        if (gu1Var != null) {
            gu1Var.setPosition(0);
        }
    }

    public final void f1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        wdd wddVar = this.e;
        if (wddVar != null) {
            wddVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        boolean z;
        c F = c.F(this.currentAccount);
        u1();
        arrayList.add(htc.m(this.V));
        this.h = arrayList.size();
        udd uddVar = this.f;
        htc htcVar = new htc(-4);
        htcVar.c = uddVar;
        htcVar.A = -1;
        htcVar.e = true;
        arrayList.add(htcVar);
        arrayList.add(htc.m(this.K0));
        if (this.f0 != null && c1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            lf5 e = lf5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.i());
            arrayList.add(htc.m(this.f0));
        }
        boolean b1 = b1();
        this.z0 = b1;
        if (b1) {
            String M0 = xo6.M0(2131742438, null);
            String M02 = xo6.M0(2131742437, null);
            int i = aed.b;
            htc M = htc.M(aed.class);
            M.k = 2131232870;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = xo6.M0(2131742507, null);
            String M04 = xo6.M0(2131742506, null);
            htc M2 = htc.M(aed.class);
            M2.k = 2131232868;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = xo6.M0(2131742623, null);
            String M06 = xo6.M0(2131742622, null);
            htc M3 = htc.M(aed.class);
            M3.k = 2131232872;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(htc.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(htc.k(this.l0));
            }
            arrayList.add(htc.r(this.w0, true));
        }
        vj6 vj6Var = this.i0;
        if (vj6Var != null) {
            this.k0 = false;
            vj6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131742360, null);
    }

    public final void h1() {
        boolean z;
        c F = c.F(this.currentAccount);
        u1();
        f81 f81Var = this.N0;
        if (F.R() && F.e()) {
            z = true;
        } else {
            z = false;
        }
        f81Var.setEnabled(z);
        if (!F.R()) {
            this.E0.setText(R0(0));
            this.F0.setText(R0(1));
            this.e.k(0L, 0L);
            return;
        }
        lf5.e(this.currentAccount).j(false);
        s1();
        te5 te5Var = this.P0;
        if (te5Var != null && !te5Var.h && !te5Var.i && te5Var.m == null) {
            te5Var.f();
        }
        String A = F.A();
        if (!TextUtils.isEmpty(A)) {
            this.e.setCardNumber(u0(A.toUpperCase()));
        }
    }

    @Override
    public final void i0(htc htcVar, View view) {
        te5 te5Var;
        Object obj = htcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            U0((TL_wallet.nftItem) obj);
        } else if (htcVar.d == -10001 && (te5Var = this.P0) != null) {
            te5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            T0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) htcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void i1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.K;
        if (!rect.isEmpty() && this.H.isAttachedToWindow()) {
            wdd wddVar = this.e;
            kac kacVar = this.I;
            Matrix matrix = this.L;
            if (wddVar.g(kacVar, matrix)) {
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
                kac kacVar2 = this.I;
                int[] iArr = this.S;
                kacVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = ds1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float V1 = cn.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = V1;
                    int i6 = i5 + 1;
                    fArr3[i6] = cn.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                wdd wddVar2 = this.e;
                Matrix matrix4 = wddVar2.c;
                Matrix matrix5 = wddVar2.e;
                Matrix matrix6 = wddVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!wddVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        wddVar2.n = true;
                        wddVar2.R.invalidate();
                    }
                }
                float V12 = cn.V1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(V12);
                this.F0.setScaleY(V12);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        mgd mgdVar;
        if ((view instanceof agd) && (mgdVar = this.s0) != null) {
            mgdVar.T((agd) view);
            return true;
        }
        return false;
    }

    public final void j1() {
        kac kacVar;
        float i;
        boolean z;
        float f;
        float f2;
        wdd wddVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        wdd wddVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (kacVar = this.I) != null && this.simpleActionBar != null) {
            kacVar.bringToFront();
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
            float M = cn.M(f);
            FrameLayout frameLayout = this.q0;
            if (frameLayout != null) {
                frameLayout.setTranslationZ(M);
            }
            View view = this.S0;
            if (view != null) {
                view.setTranslationZ(M);
            }
            this.I0 = i;
            m1();
            if (m != null) {
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + cn.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float V1 = cn.V1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(wddVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(V1);
            this.e.setScaleY(V1);
            this.e.setAlpha(1.0f - Utilities.l(cn.B1(i, 0.75f, 1.0f)));
            wdd wddVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            wddVar3.setVisibility(i2);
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
                float M2 = cn.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = yz6.b(0.9f - f5, this.e.getHeight(), 2.0f, f7);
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
                        cn.r(this.W0);
                        ValueAnimator valueAnimator = this.V0;
                        if (valueAnimator != null) {
                            this.V0 = null;
                            valueAnimator.cancel();
                        }
                        this.T0 = 0.0f;
                        this.U0 = 0.0f;
                        j1();
                        return;
                    }
                    width = cn.V1(width, width2, l);
                    f7 = cn.V1(f7, y, l);
                    f5 = cn.V1(f5, 1.0f, l);
                    f4 = cn.V1(f4, 1.0f, l);
                }
                this.e.setPivotX(wddVar2.getWidth() * 0.5f);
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
                cn.F2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    i1();
                } else {
                    wdd wddVar4 = this.e;
                    wddVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = wddVar4.Q;
                    cn.F2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    sed sedVar = wddVar4.S;
                    sedVar.setScaleX(1.0f);
                    sedVar.setScaleY(1.0f);
                    wddVar4.I.addView(linearLayout2, wddVar4.U);
                    this.D0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    i1();
                }
                this.I.invalidate();
            }
            k1(i);
            if (this.J) {
                i1();
            }
            float f8 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f8);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-cn.M(8.0f)));
            }
        }
    }

    public final void k1(float f) {
        int themedColor = getThemedColor(l8c.A6);
        this.E0.setTextColor(cn.f2(f, -1, themedColor));
        kp kpVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = or2.f(fArr[8], bgd.q(-7868417, 0, fArr), bgd.q(-7868417, 3, fArr));
        }
        kpVar.setTextColor(cn.f2(f, i, or2.p(themedColor, 143)));
        ted tedVar = this.G0;
        if (tedVar != null) {
            tedVar.y = cn.f2(f, -1, getThemedColor(l8c.xi));
        }
        zdd zddVar = this.H0;
        if (zddVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = or2.f(fArr2[8], bgd.q(-9577217, 0, fArr2), bgd.q(-9577217, 3, fArr2));
            }
            zddVar.a = or2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void l1(float[] fArr) {
        boolean z;
        float f;
        float f2;
        if (this.M0 != null && this.N0 != null) {
            float f3 = bgd.k(getThemedColor(l8c.U6))[0];
            if (f3 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int c = bgd.c(getThemedColor(l8c.xi), fArr);
            if (z) {
                f2 = f3 + 0.25f;
                f = 1.0f;
            } else {
                f = f3 - 0.2f;
                f2 = 0.0f;
            }
            float[] k = bgd.k(c);
            float f4 = k[0];
            int i = -16777216;
            if (f4 < f2 || f4 > f) {
                c = (c & (-16777216)) | (bgd.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
            }
            if (c != this.Z0) {
                this.Z0 = c;
                if (or2.h(c) <= 0.550000011920929d) {
                    i = getThemedColor(l8c.Bi);
                }
                f81[] f81VarArr = {this.M0, this.N0};
                for (int i2 = 0; i2 < 2; i2++) {
                    f81 f81Var = f81VarArr[i2];
                    f81Var.setColor(c);
                    f81Var.setTextColor(i);
                }
            }
        }
    }

    public final void m1() {
        za zaVar = this.a;
        if (zaVar != null && this.e != null) {
            float b = zaVar.H2.b(1);
            float min = Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
        }
    }

    public final void n1(boolean z) {
        boolean b1 = b1();
        za zaVar = this.a;
        yuc[] yucVarArr = this.C0;
        if (zaVar != null && this.z0 != b1) {
            this.z0 = b1;
            zaVar.I0();
            for (yuc yucVar : yucVarArr) {
                if (yucVar != null) {
                    yucVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new pcd(this, (byte) 16));
        }
        if (!b1) {
            for (yuc yucVar2 : yucVarArr) {
                if (yucVar2 != null) {
                    o1(yucVar2, z);
                }
            }
            fdd fddVar = this.w0;
            if (fddVar != null) {
                fddVar.post(new pcd(this, (byte) 8));
                this.w0.post(new pcd(this, (byte) 9));
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        eh9 eh9Var = this.Y0;
        if (eh9Var != null) {
            if (z) {
                eh9Var.e();
            }
            return false;
        }
        chd chdVar = this.r0;
        if (chdVar != null && chdVar.H) {
            if (z) {
                chdVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        eed eedVar = this.B0;
        if (eedVar != null) {
            eedVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        yuc z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (ked.k0.compareAndSet(false, true)) {
            ked.l0.postRunnable(new bj1(context, (byte) 27));
        }
        getNotificationCenter().b(this, j38.i4);
        getNotificationCenter().b(this, j38.E3);
        getNotificationCenter().b(this, j38.j4);
        getNotificationCenter().b(this, j38.k4);
        getNotificationCenter().b(this, j38.s0);
        c F = c.F(this.currentAccount);
        te5 D = F.D();
        this.P0 = D;
        pcd pcdVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(pcdVar)) {
            arrayList.add(pcdVar);
        }
        n53 n53Var = this.f1;
        if (n53Var != null) {
            n53Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new n53(F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new oc((byte) 0), new zib(this, (byte) 14));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        eh9 eh9Var = this.Y0;
        if (eh9Var != null) {
            eh9Var.g();
            cn.F2(this.Y0);
            this.Y0 = null;
        }
        cn.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mgd mgdVar = this.s0;
        if (mgdVar != null) {
            mgdVar.p();
        }
        wdd wddVar = this.e;
        if (wddVar != null) {
            wddVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        te5 te5Var = this.P0;
        if (te5Var != null) {
            te5Var.d.remove(this.R0);
        }
        f1();
        eed eedVar = this.B0;
        if (eedVar != null) {
            eedVar.b(null);
        }
        getNotificationCenter().n(this, j38.i4);
        getNotificationCenter().n(this, j38.E3);
        getNotificationCenter().n(this, j38.j4);
        getNotificationCenter().n(this, j38.k4);
        getNotificationCenter().n(this, j38.s0);
        cn.r(this.h0);
        cn.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        n53 n53Var = this.f1;
        if (n53Var != null) {
            n53Var.run();
            this.f1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.w0 != null) {
            p1(0);
            p1(1);
            this.w0.requestLayout();
        }
        vj6 vj6Var = this.i0;
        if (vj6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vj6Var.getLayoutParams();
            layoutParams.bottomMargin = cn.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        eh9 eh9Var = this.Y0;
        if (eh9Var != null) {
            eh9Var.g();
            cn.F2(this.Y0);
            this.Y0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                Y0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746064, null));
            alertDialog$Builder.j(xo6.M0(2131746862, null), new qcd(this));
            alertDialog$Builder.g(xo6.M0(2131751695, null), null);
            int i2 = l8c.F5;
            alertDialog$Builder.l(2131624137, 72, l8c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.post(new pcd(this, (byte) 15));
        }
        c.F(this.currentAccount).O();
        if (this.P0 != null && c.F(this.currentAccount).R()) {
            this.P0.d();
        }
        h1();
        if (this.a != null) {
            n1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.E0 != null && this.F0 != null && this.e != null) {
                k1(this.I0);
            }
            wdd wddVar = this.e;
            if (wddVar != null && this.M0 != null && this.N0 != null) {
                l1(wddVar.getStickerStyle());
            }
            vj6 vj6Var = this.i0;
            if (vj6Var != null) {
                vj6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            tdd tddVar = this.W;
            if (tddVar != null) {
                tddVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null && v4bVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(cn.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, mgf.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        v4b v4bVar2 = this.simpleActionBar;
        if (v4bVar2 != null) {
            v4bVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(cn.M(20.0f));
        }
        getBaseSimpleGlass().p = new ud0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        float f;
        long j;
        m93 m93Var;
        cn.r(this.W0);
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
        j1();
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
            m93Var = new m93(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            m93Var = new m93(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(m93Var);
        this.V0.addUpdateListener(new tcd(this, (byte) 1));
        this.V0.addListener(new q9d(this, (byte) 6));
        this.V0.start();
    }

    public final void p1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        yuc yucVar = this.C0[i];
        if (yucVar != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                i2 = zaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = cn.M(4.0f);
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
                i5 = cn.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (yucVar.getPaddingTop() != i7 || yucVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = yucVar.canScrollVertically(-1);
                if (i == 1) {
                    yucVar.setPadding(cn.M(9.0f), i7, cn.M(9.0f), i8);
                } else {
                    yucVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    yucVar.i3.g1(0, 0);
                }
            }
        }
    }

    public final void q0() {
        v4b v4bVar;
        if (this.I != null && (v4bVar = this.simpleActionBar) != null && (v4bVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                cn.F2(this.I);
                this.simpleActionBar.addView(this.I, mgf.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new pcd(this, (byte) 16));
        }
    }

    public final void q1() {
        View view;
        boolean z;
        int i;
        fdd fddVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (fddVar = this.w0) != null) {
                this.y0 = D0;
                fddVar.invalidate();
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
            v4b v4bVar = this.simpleActionBar;
            if (v4bVar != null) {
                i2 = v4bVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + cn.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + cn.M(2.0f);
                float M = (cn.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            t0(this.V);
            t0(this.K0);
            t0(this.l0);
            View view3 = this.S0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.S0.getLayoutParams().height = i2;
                this.S0.requestLayout();
            }
        }
    }

    public final void r1() {
        chd chdVar = this.r0;
        if (chdVar != null && this.A0 != null && chdVar.x != 0.0f) {
            chdVar.x = 0.0f;
            chdVar.c.setVisibility(8);
            chdVar.invalidate();
        }
    }

    public final FrameLayout s0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(16.0f), cn.M(14.0f), cn.M(16.0f), cn.M(14.0f));
        int i = l8c.c6;
        l4a d0 = l8c.d0(getThemedColor(i), 2, -1);
        j9c M = n9c.M(i);
        h8c resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        n9c.j(frameLayout, d0, null, M, resourceProvider);
        n9c.X(textView, l8c.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(19);
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        n9c.s(imageView, l8c.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, mgf.e(-2, -2, 21));
        frameLayout.setOnClickListener(new qr3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        anf.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, mgf.o(-1, -2));
        return frameLayout;
    }

    public final void s1() {
        za zaVar;
        suc sucVar;
        long max;
        TL_wallet.walletStakingInfo d;
        kid kidVar;
        lf5 e = lf5.e(this.currentAccount);
        boolean c1 = c1();
        if (c1 && (kidVar = this.f0) != null) {
            kidVar.a(e.d(), c.F(this.currentAccount).C(), e.i());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            lf5 e2 = lf5.e(this.currentAccount);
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
                wdd wddVar = this.e;
                wddVar.getClass();
                ted tedVar = new ted(wddVar);
                this.G0 = tedVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(tedVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ved.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749172, null));
            zdd zddVar = this.H0;
            zdd zddVar2 = zddVar;
            if (zddVar == null) {
                ?? characterStyle = new CharacterStyle();
                characterStyle.a = -9577217;
                this.H0 = characterStyle;
                zddVar2 = characterStyle;
            }
            spannableStringBuilder.setSpan(zddVar2, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            kp kpVar = this.F0;
            if (isEmpty) {
                kpVar.setText(R0(1));
            } else {
                kpVar.setText(s);
            }
            k1(this.I0);
            wdd wddVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            wddVar2.k(max, j);
        }
        u1();
        if (c1 != this.g0 && (zaVar = this.a) != null && (sucVar = zaVar.j3) != null) {
            sucVar.O(true);
        }
    }

    public final void t0(ViewGroup viewGroup) {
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

    public final void t1() {
        lf5 e;
        TL_wallet.walletStakingInfo d;
        CharSequence V;
        pcd pcdVar = this.h0;
        cn.r(pcdVar);
        if (this.e0 != null && (d = (e = lf5.e(this.currentAccount)).d()) != null && d.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            pr2 pr2Var = new pr2(2131231969, 0);
            pr2Var.d = false;
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
            spannableStringBuilder.setSpan(new fx4(l8c.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int n = e.n();
            TextView textView = this.e0;
            if (n > 0) {
                V = xo6.V(null, null, 2131742373, spannableStringBuilder, lf5.c(n));
            } else {
                V = xo6.V(null, null, 2131742372, spannableStringBuilder);
            }
            textView.setText(V);
            if (n > 0) {
                cn.h3(pcdVar, 1000L);
            }
        }
    }

    public final void u1() {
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
        tdd tddVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(F.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        tddVar.j(frameLayout, z2, z);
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
                xe5 xe5Var = (xe5) obj;
                if (!xe5Var.e) {
                    long j2 = xe5Var.c;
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
            this.a0.setText(y0(2131742501, j));
        }
        this.W.j(this.Z, z3, z);
        long j3 = ygb.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(y0(2131742539, j3));
        }
        this.W.j(this.b0, z4, z);
        TL_wallet.walletStakingInfo d = lf5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z5 = true;
        }
        t1();
        this.W.j(this.d0, z5, z);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final CharSequence y0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        pr2 pr2Var = new pr2(2131231969, 0);
        pr2Var.d = false;
        spannableStringBuilder.setSpan(pr2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new fx4(l8c.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return xo6.V(null, null, i, spannableStringBuilder);
    }

    public final yuc z0() {
        View currentView;
        if (B0()) {
            gu1 gu1Var = this.A0;
            if (gu1Var == null) {
                currentView = null;
            } else {
                currentView = gu1Var.getCurrentView();
            }
            if (currentView instanceof yuc) {
                return (yuc) currentView;
            }
        }
        return null;
    }
}
