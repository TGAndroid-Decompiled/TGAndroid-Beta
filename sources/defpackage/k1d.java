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
public final class k1d extends vjc implements ov7 {
    public static Typeface d1;
    public LinearLayout A0;
    public jo B0;
    public jo C0;
    public u1d D0;
    public View E;
    public b1d E0;
    public o4b F;
    public float F0;
    public boolean G;
    public float G0;
    public syb H0;
    public float I0;
    public o61 J0;
    public o61 K0;
    public b L0;
    public u85 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public h0d S;
    public ValueAnimator S0;
    public v0d T;
    public FrameLayout U;
    public jva U0;
    public TextView V;
    public n89 V0;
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
    public m5d c0;
    public f33 c1;
    public boolean d0;
    public y0d e;
    public w0d f;
    public gd6 f0;
    public w0d g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public etc m0;
    public z0d n;
    public FrameLayout n0;
    public e4d o0;
    public p3d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public h0d t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public rs1 x0;
    public FrameLayout y;
    public g1d y0;
    public final bua w = new bua(this, (byte) 16);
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
    public final rzc e0 = new rzc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final yjc[] z0 = new yjc[2];
    public final rzc O0 = new rzc(this, (byte) 6);
    public final rzc T0 = new rzc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void M0(Context context, int i, TL_wallet.walletTransaction wallettransaction, umc umcVar, smc smcVar, byte[] bArr, ki2 ki2Var, ayb aybVar) {
        TL_wallet.nftItem nftitem;
        String str;
        yr7[] yr7VarArr;
        View[] viewArr;
        smc smcVar2;
        LinearLayout l0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                t4b t4bVar = new t4b(context, i, 0L, aybVar, null);
                t4bVar.d3 = wallettransaction;
                x18 c = x18.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                t4bVar.W1.setStatusPill(str);
                t4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                t4bVar.show();
                return;
            }
        }
        boolean z = true;
        yr7[] yr7VarArr2 = new yr7[1];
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
        if (umcVar == null && ki2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232755).getPadding(rect);
            viewArr = viewArr2;
            ?? k0dVar = new k0d(context, aybVar, arrayList, H, i, rect, viewArr);
            k0dVar.setPosition(i2);
            yr7VarArr = yr7VarArr2;
            k0dVar.setAdapter(new l0d(arrayList, context, aybVar, rect, i, yr7VarArr2));
            smcVar2 = smcVar;
            l0 = k0dVar;
        } else {
            yr7VarArr = yr7VarArr2;
            viewArr = viewArr2;
            smcVar2 = smcVar;
            l0 = l0(context, i, wallettransaction, umcVar, smcVar, bArr, ki2Var, aybVar, yr7VarArr, false);
        }
        yr7[] yr7VarArr3 = yr7VarArr;
        m0d m0dVar = new m0d(context, l0, aybVar, l0, viewArr, context);
        yr7VarArr3[0] = m0dVar;
        if ((l0 instanceof ftc) && smcVar2 != null) {
            m0dVar.n(new iwc(smcVar2, wallettransaction, (byte) 8));
        }
        yr7 yr7Var = yr7VarArr3[0];
        if (umcVar == null) {
            z = false;
        }
        yr7Var.r0(z);
        yr7 yr7Var2 = yr7VarArr3[0];
        yr7Var2.R0 = false;
        yr7Var2.show();
    }

    public static void O0(Context context, ayb aybVar) {
        vy0 g = qs9.g(1, aybVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(16.0f);
        int i = eyb.b5;
        Drawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        frameLayout.setBackground(Y);
        gzb.j(frameLayout, Y, M2, null, aybVar);
        frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, j3f.c(-2.0f, -1));
        linearLayout.addView(new q2d(160, context, false), j3f.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131742649, null));
        gzb.X(textView, eyb.d5, aybVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = dt8.m(linearLayout, textView, j3f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(ii6.M0(2131742648, null));
        int i2 = eyb.t6;
        gzb.X(m, i2, aybVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(m, j3f.t(-1, -2, 1, 0, 0, 0, 24));
        d1d d1dVar = new d1d(context, aybVar);
        d1dVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        d1dVar.a(2131232865, ii6.M0(2131742552, null), ii6.M0(2131742551, null));
        linearLayout.addView(d1dVar, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        d1d d1dVar2 = new d1d(context, aybVar);
        d1dVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        d1dVar2.a(2131232863, ii6.M0(2131742620, null), ii6.M0(2131742619, null));
        linearLayout.addView(d1dVar2, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        d1d d1dVar3 = new d1d(context, aybVar);
        d1dVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        d1dVar3.a(2131232867, ii6.M0(2131742735, null), ii6.M0(2131742734, null));
        linearLayout.addView(d1dVar3, j3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        o61 i3 = l4c.i(24, aybVar, context, true);
        i3.setText(ii6.M0(2131742653, null));
        linearLayout.addView(i3, j3f.t(-1, 48, 1, 0, 0, 0, 0));
        t9f.b(i3, 0.02f, 1.1f);
        gd6 gd6Var = new gd6(context, null);
        gzb.X(gd6Var, i2, aybVar);
        gd6Var.setTextSize(1, 13.0f);
        gd6Var.setGravity(17);
        gd6Var.setText(Z0(ii6.M0(2131742477, null), eyb.Rc, aybVar, new jh1(context, (byte) 26)));
        linearLayout.addView(gd6Var, j3f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.N = frameLayout;
        vy0[] vy0VarArr = {g};
        vy0VarArr[0].n0(true);
        vy0VarArr[0].G();
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 8));
        vy0VarArr[0].show();
    }

    public static void P0(int i, ayb aybVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            Q0(context, i, y, true, null, aybVar);
        }
    }

    public static void Q0(Context context, final int i, String str, final boolean z, final va8 va8Var, final ayb aybVar) {
        int i2;
        final vy0 vy0Var = new vy0(1, aybVar, context, false);
        vy0Var.o0(-12207881);
        vy0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new j1d());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, j3f.f(-2.0f, -1, 55, bm.M(12.0f), bm.M(30.0f), bm.M(12.0f), bm.M(12.0f) + bm.n));
        i1d i1dVar = new i1d(context, str);
        if (!z) {
            i1dVar.b.setText(ii6.M0(2131746142, null));
        }
        linearLayout.addView(i1dVar, j3f.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131742574, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(textView, j3f.t(-1, -2, 1, 24, 0, 24, 20));
        final o61 o61Var = new o61(null, context, true);
        o61Var.setRoundRadius(24);
        o61Var.setColor(-1);
        o61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new ip2(2131232843, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ii6.M0(2131742733, null));
        } else {
            ip2 ip2Var = new ip2(2131231965, 0);
            ip2Var.c(bm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ii6.M0(2131742550, null));
        }
        o61Var.setText(spannableStringBuilder);
        linearLayout.addView(o61Var, j3f.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (va8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o61Var.setVisibility(i2);
        }
        View k = jo4.k(context, 2131231275);
        k.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        k.setContentDescription(ii6.M0(2131752000, null));
        t9f.a(k);
        frameLayout.addView(k, j3f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        vy0Var.N = frameLayout;
        vy0Var.w = true;
        vy0Var.t0 = false;
        vy0Var.u0 = false;
        vy0Var.H(-12207881);
        k.setOnClickListener(new lh(vy0Var, (byte) 7));
        i1dVar.f = new ix2(str, (byte) 8);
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
                    va8Var.run();
                    return;
                }
                o61 o61Var2 = o61Var;
                if (o61Var2.R) {
                    return;
                }
                o61Var2.setLoading(true);
                zzc zzcVar = new zzc(o61Var2, vy0Var2, aybVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.E0(new m2c(i3, zzcVar, D, (byte) 4));
            }
        });
    }

    public static SpannableStringBuilder Z0(String str, int i, ayb aybVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new th1(i, aybVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void h1(yjc yjcVar, boolean z) {
        boolean canScrollVertically = yjcVar.canScrollVertically(-1);
        yjcVar.h3.O(z);
        yjcVar.d0();
        if (!canScrollVertically) {
            yjcVar.g3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout l0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.umc r40, defpackage.smc r41, byte[] r42, defpackage.ki2 r43, defpackage.ayb r44, defpackage.yr7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1d.l0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, umc, smc, byte[], ki2, ayb, yr7[], boolean):android.widget.LinearLayout");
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
            return ii6.M0(2131742444, null);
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

    public static SpannableStringBuilder q0(int i, long j, ayb aybVar) {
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
            spannableStringBuilder.setSpan(new fs4(eyb.t6, aybVar), length, spannableStringBuilder.length(), 33);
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
        TL_wallet.walletStakingInfo b = m95.c(this.currentAccount).b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1d.C0():void");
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
        D.E0(new pb1((Object) D, (Object) new uo9(this, D, (byte) 24), false, false, (byte) 3));
    }

    public final void G0(String str, c cVar, t06 t06Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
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
        c8Var.setOnClickListener(new ux4(cVar, currencyrate, t06Var, (byte) 28));
        linearLayout.addView(c8Var, j3f.o(200, -2));
    }

    public final void H0(LinearLayout linearLayout, c cVar, t06 t06Var) {
        TL_wallet.currencyRate currencyrate;
        k1d k1dVar;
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
                linearLayout2.addView(ro4Var, j3f.o(200, -2));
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
            n73.a(linkedHashSet, mj7.s1(n73Var.a).n4.b0.f);
            n73.c(linkedHashSet, ii6.D0().y);
            n73.c(linkedHashSet, ii6.D0().z);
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
                G0(g, cVar2, t06Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            k1dVar = this;
            linearLayout2.addView(new l8(getParentActivity(), k1dVar.resourceProvider), j3f.o(-1, 8));
        } else {
            k1dVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                k1dVar.G0(g, cVar, t06Var, linearLayout2, currencyrate8);
            }
            i5++;
            k1dVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void I0(String str) {
        Uri o1 = o1(str);
        String p1 = p1(o1);
        if (p1 != null) {
            int i = this.currentAccount;
            mj7.s1(i).a2().a(p1, null, new sr0(i, new vzc(this, (byte) 4), (byte) 7));
        } else if ((getParentActivity() instanceof LaunchActivity) && new vc6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(o1)) {
        } else {
            bm.f3(new rzc(this, (byte) 17));
        }
    }

    public final void J0() {
        b bVar;
        yjc yjcVar = this.z0[0];
        if (yjcVar != null && yjcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && yjcVar.g3.M0() >= yjcVar.h3.E.size() - 3) {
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
            rh6 rh6Var = new rh6(bm.M(f), joVar);
            rh6Var.a(eyb.p1(0.45f, -1), eyb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(rh6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void L0(boolean z) {
        if (m95.c(this.currentAccount).f()) {
            zu2.u(null, 2131742484, m41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new l5d(z));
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
            t4b t4bVar = new t4b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            t4bVar.a3 = nftitem;
            if (this.p0 != null) {
                t4bVar.b3 = new t0d(this, tL_starGiftUnique, nftitem);
                t4bVar.c3 = new u0d(this, nftitem);
            }
            t4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(t4bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ayb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = eyb.U6;
            int u0 = eyb.u0(i6, resourceProvider);
            int i7 = eyb.A6;
            eyb.u0(i7, resourceProvider);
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
            int i8 = eyb.t6;
            gzb.x(mf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            tt5 c = bo2.c(nftitem, false);
            if (c != null) {
                mf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                mf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(mf0Var, j3f.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = ii6.M0(2131742729, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            zu2.s(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, j3f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            gzb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, j3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, j3f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = bm.M(16.0f);
                int i11 = eyb.X5;
                int u02 = eyb.u0(i11, resourceProvider);
                int i12 = eyb.c6;
                int u03 = eyb.u0(i12, resourceProvider);
                xv9 g0 = eyb.g0(M, M, M, M, u02, u03, u03);
                czb M2 = gzb.M(i11);
                czb M3 = gzb.M(i12);
                linearLayout3.setBackground(g0);
                gzb.j(linearLayout3, g0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742452;
                } else {
                    i2 = 2131742556;
                }
                String M0 = ii6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232884;
                } else {
                    i3 = 2131232875;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = eyb.A6;
                gzb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, j3f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                zu2.s(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, j3f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, j3f.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                mtb mtbVar = new mtb(parentActivity, resourceProvider);
                int M4 = bm.M(10.0f);
                int i14 = eyb.X5;
                ShapeDrawable Y = eyb.Y(M4, eyb.u0(i14, resourceProvider));
                czb M5 = gzb.M(i14);
                mtbVar.setBackground(Y);
                gzb.j(mtbVar, Y, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    mtbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(mtbVar, j3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            o61 o61Var = new o61(resourceProvider, parentActivity, true);
            o61Var.setRoundRadius(24);
            o61Var.setText(ii6.M0(2131742615, null));
            linearLayout.addView(o61Var, j3f.o(-1, 48));
            vy0Var.N = scrollView;
            vy0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new jsb(vy0Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new nra(parentActivity, (byte) 28));
            o61Var.setOnClickListener(new nra(vy0Var, (byte) 29));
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
                this.V0 = n89.k(this, this.U0, new vb((byte) 14), new vzc(this, (byte) 3), new rzc(this, (byte) 14));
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
                this.s0.addUpdateListener(new uzc(this, (byte) 0));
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
        TL_wallet.walletStakingInfo b = m95.c(this.currentAccount).b();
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
            e4d e4dVar = this.o0;
            if (e4dVar != null) {
                e4dVar.a();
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
            rzc rzcVar = this.T0;
            bm.r(rzcVar);
            if (j > 0) {
                bm.g3(rzcVar, j + 260);
            }
        }
    }

    public final void X0() {
        this.N0 = false;
        e4d e4dVar = this.o0;
        if (e4dVar != null) {
            e4dVar.b(false);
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
        y0d y0dVar = this.e;
        if (y0dVar != null) {
            y0dVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        n1();
        arrayList.add(iic.m(this.S));
        this.h = arrayList.size();
        w0d w0dVar = this.f;
        iic iicVar = new iic(-4);
        iicVar.c = w0dVar;
        iicVar.A = -1;
        iicVar.e = true;
        arrayList.add(iicVar);
        arrayList.add(iic.m(this.H0));
        if (this.c0 != null && V0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            m95 c = m95.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(iic.m(this.c0));
        }
        boolean U0 = U0();
        this.w0 = U0;
        if (U0) {
            String M0 = ii6.M0(2131742552, null);
            String M02 = ii6.M0(2131742551, null);
            int i = c1d.b;
            iic M = iic.M(c1d.class);
            M.k = 2131232865;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = ii6.M0(2131742620, null);
            String M04 = ii6.M0(2131742619, null);
            iic M2 = iic.M(c1d.class);
            M2.k = 2131232863;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = ii6.M0(2131742735, null);
            String M06 = ii6.M0(2131742734, null);
            iic M3 = iic.M(c1d.class);
            M3.k = 2131232867;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(iic.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(iic.k(this.i0));
            }
            arrayList.add(iic.r(this.t0, true));
        }
        gd6 gd6Var = this.f0;
        if (gd6Var != null) {
            this.h0 = false;
            gd6Var.animate().cancel();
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
            y0d y0dVar = this.e;
            y0dVar.getClass();
            u1d u1dVar = new u1d(y0dVar);
            this.D0 = u1dVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(u1dVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) w1d.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ii6.M0(2131749254, null));
        b1d b1dVar = this.E0;
        b1d b1dVar2 = b1dVar;
        if (b1dVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            b1dVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(b1dVar2, length, spannableStringBuilder.length(), 33);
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
        m95.c(this.currentAccount).g(false);
        l1();
        u85 u85Var = this.M0;
        if (u85Var != null && !u85Var.h && !u85Var.i && u85Var.m == null) {
            u85Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(o0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131742474, null);
    }

    public final void b1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            y0d y0dVar = this.e;
            o4b o4bVar = this.F;
            Matrix matrix = this.I;
            if (y0dVar.g(o4bVar, matrix)) {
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
                o4b o4bVar2 = this.F;
                int[] iArr = this.P;
                o4bVar2.getLocationInWindow(iArr);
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
                y0d y0dVar2 = this.e;
                Matrix matrix4 = y0dVar2.c;
                Matrix matrix5 = y0dVar2.e;
                Matrix matrix6 = y0dVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!y0dVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        y0dVar2.n = true;
                        y0dVar2.O.invalidate();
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
    public final void c0(iic iicVar, View view) {
        u85 u85Var;
        Object obj = iicVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            N0((TL_wallet.nftItem) obj);
        } else if (iicVar.d == -10001 && (u85Var = this.M0) != null) {
            u85Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            M0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) iicVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void c1() {
        o4b o4bVar;
        float i;
        boolean z;
        float f;
        y0d y0dVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        y0d y0dVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (o4bVar = this.F) != null && this.simpleActionBar != null) {
            o4bVar.bringToFront();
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
            this.e.setPivotX(y0dVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(U1);
            this.e.setScaleY(U1);
            this.e.setAlpha(1.0f - Utilities.l(bm.A1(i, 0.75f, 1.0f)));
            y0d y0dVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            y0dVar3.setVisibility(i2);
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
                this.e.setPivotX(y0dVar2.getWidth() * 0.5f);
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
                    y0d y0dVar4 = this.e;
                    y0dVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = y0dVar4.N;
                    bm.E2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    t1d t1dVar = y0dVar4.P;
                    t1dVar.setScaleX(1.0f);
                    t1dVar.setScaleY(1.0f);
                    y0dVar4.F.addView(linearLayout2, y0dVar4.Q);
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
        p3d p3dVar = this.p0;
        if ((p3dVar == null || !p3dVar.q0) && super.canBeginSlide()) {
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
        g1d g1dVar = this.y0;
        if (g1dVar != null) {
            g1dVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        yjc[] yjcVarArr = this.z0;
        yjcVarArr[0] = null;
        yjcVarArr[1] = null;
        u85 u85Var = this.M0;
        if (u85Var != null && !u85Var.a.isEmpty()) {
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
        p3d p3dVar = this.p0;
        if (p3dVar != null) {
            p3dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        mj6 mj6Var = new mj6(this, context);
        mj6Var.addView(createView, j3f.c(-1.0f, -1));
        this.fragmentView = mj6Var;
        gzb.h(eyb.U6, getResourceProvider(), mj6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        iva D = this.simpleActionBar.D();
        jva a = D.a(2, 2131232704);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k1d k1dVar = this.b;
                switch (b) {
                    case 0:
                        k1dVar.R0();
                        return;
                    case 1:
                        k1dVar.presentFragment(new vhc(6, null));
                        return;
                    case 2:
                        k1dVar.D0();
                        return;
                    case 3:
                        k1dVar.E0();
                        return;
                    default:
                        k1dVar.F0();
                        return;
                }
            }
        });
        jva a2 = D.a(1, 2131231250);
        a2.setOnClickListener(new ux4(this, context, a2, (byte) 27));
        h0d h0dVar = new h0d(this, context, (byte) 1);
        this.S = h0dVar;
        h0dVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(4.0f));
        v0d v0dVar = new v0d(this, context);
        this.T = v0dVar;
        v0dVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new rzc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(ii6.M0(2131742419, null));
        this.U = m0(this.V, new rzc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = m0(textView2, new rzc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = m0(textView3, new rzc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = m0(textView4, new rzc(this, (byte) 2));
        this.c0 = new m5d(context, getResourceProvider(), new rzc(this, (byte) 3), new rzc(this, (byte) 4));
        this.S.addView(this.T, j3f.c(-2.0f, -1));
        gd6 gd6Var = new gd6(context, null);
        this.f0 = gd6Var;
        this.h0 = false;
        gd6Var.setAlpha(0.0f);
        gd6 gd6Var2 = this.f0;
        int i = eyb.t6;
        gzb.X(gd6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Z0(ii6.M0(2131742477, null), eyb.Rc, this.resourceProvider, new jh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, j3f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        w0d w0dVar = new w0d(this, context, (byte) 0);
        this.g0 = w0dVar;
        w0dVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = eyb.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = eyb.c6;
        xv9 W = eyb.W(themedColor, eyb.s(themedColor2, getThemedColor(i3)), 16, 16);
        czb M = gzb.M(i2);
        czb p = gzb.p(i2, i3);
        ayb resourceProvider = getResourceProvider();
        frameLayout.setBackground(W);
        gzb.j(frameLayout, W, M, p, resourceProvider);
        this.i0.addView(this.j0, j3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = bm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232872);
        this.j0.addView(imageView, j3f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        gzb.X(textView5, eyb.k7, this.resourceProvider);
        zu2.p(16.0f, 1, 2131742577, textView5, null);
        this.j0.addView(textView5, j3f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k1d k1dVar = this.b;
                switch (b) {
                    case 0:
                        k1dVar.R0();
                        return;
                    case 1:
                        k1dVar.presentFragment(new vhc(6, null));
                        return;
                    case 2:
                        k1dVar.D0();
                        return;
                    case 3:
                        k1dVar.E0();
                        return;
                    default:
                        k1dVar.F0();
                        return;
                }
            }
        });
        t9f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, j3f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, j3f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        o4b o4bVar = new o4b(this, context);
        this.F = o4bVar;
        o4bVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        y0d y0dVar = new y0d(this, context);
        this.e = y0dVar;
        y0dVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k1d k1dVar = this.b;
                switch (b) {
                    case 0:
                        k1dVar.R0();
                        return;
                    case 1:
                        k1dVar.presentFragment(new vhc(6, null));
                        return;
                    case 2:
                        k1dVar.D0();
                        return;
                    case 3:
                        k1dVar.E0();
                        return;
                    default:
                        k1dVar.F0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        w0d w0dVar2 = new w0d(this, context, (byte) 1);
        this.f = w0dVar2;
        w0dVar2.setImportantForAccessibility(2);
        z0d z0dVar = new z0d(this, context);
        this.n = z0dVar;
        z0dVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, j3f.c(-2.0f, -1));
        mj6Var.addView(this.n, j3f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(tlc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        syb sybVar = new syb((byte) 22, context, this);
        this.H0 = sybVar;
        sybVar.setOrientation(0);
        this.H0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        o61Var.setRoundRadius(24);
        this.J0 = o61Var;
        o61Var.setText(ii6.M0(2131742757, null));
        this.H0.addView(this.J0, j3f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k1d k1dVar = this.b;
                switch (b) {
                    case 0:
                        k1dVar.R0();
                        return;
                    case 1:
                        k1dVar.presentFragment(new vhc(6, null));
                        return;
                    case 2:
                        k1dVar.D0();
                        return;
                    case 3:
                        k1dVar.E0();
                        return;
                    default:
                        k1dVar.F0();
                        return;
                }
            }
        });
        o61 o61Var2 = new o61(this.resourceProvider, context, true);
        o61Var2.setRoundRadius(24);
        this.K0 = o61Var2;
        o61Var2.setText(ii6.M0(2131742555, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k1d k1dVar = this.b;
                switch (b) {
                    case 0:
                        k1dVar.R0();
                        return;
                    case 1:
                        k1dVar.presentFragment(new vhc(6, null));
                        return;
                    case 2:
                        k1dVar.D0();
                        return;
                    case 3:
                        k1dVar.E0();
                        return;
                    default:
                        k1dVar.F0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, j3f.m(1.0f, 0, 48, 4, 0, 0));
        e1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        p3d p3dVar2 = new p3d(this, this.e, new sgc(this, mj6Var, (byte) 4), null);
        this.p0 = p3dVar2;
        mj6Var.addView(p3dVar2, j3f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new h0d(this, context, (byte) 0);
        rs1 rs1Var = new rs1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new ko0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        etc l = this.x0.l(-2, true);
        this.m0 = l;
        l.i(i, eyb.A6, i, i3, i2);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        xm0 l2 = s4e.l(this.resourceProvider);
        etc etcVar = this.m0;
        rm0 c = baseSimpleGlass.c.c(etcVar, null, false);
        c.q(l2);
        c.s(bm.M(20.0f));
        etcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(bm.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        e4d e4dVar = new e4d(context, this.m0, this.resourceProvider, new vzc(this, (byte) 0), new vzc(this, (byte) 1), new vzc(this, (byte) 2));
        this.o0 = e4dVar;
        e4dVar.setClipChildren(false);
        e4d e4dVar2 = this.o0;
        rm0 c2 = baseSimpleGlass.c.c(e4dVar2, null, false);
        c2.q(l2);
        c2.s(bm.M(20.0f));
        e4dVar2.y = c2;
        e4dVar2.invalidate();
        this.n0.addView(this.o0, j3f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        k1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        p3d p3dVar3 = this.p0;
        if (p3dVar3 != null) {
            childCount = viewGroup.indexOfChild(p3dVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, j3f.e(-1, 40, 48));
        S0(this.l0);
        u85 u85Var2 = this.M0;
        if (u85Var2 != null) {
            this.p0.a0(u85Var2);
        }
        this.a.k(new o8b(this, (byte) 13));
        tjc tjcVar = this.a.h3;
        tjcVar.r = false;
        tjcVar.O(false);
        g1d g1dVar2 = new g1d(this);
        this.y0 = g1dVar2;
        g1dVar2.b(this.a);
        a1();
        this.L0.i();
        this.simpleActionBar.post(new rzc(this, (byte) 15));
        this.a.post(new rzc(this, (byte) 16));
        return this.fragmentView;
    }

    @Override
    public final boolean d0(iic iicVar, View view) {
        p3d p3dVar;
        if ((view instanceof d3d) && (p3dVar = this.p0) != null) {
            p3dVar.T((d3d) view);
            return true;
        }
        return false;
    }

    public final void d1(float f) {
        int themedColor = getThemedColor(eyb.A6);
        this.B0.setTextColor(bm.e2(f, -1, themedColor));
        jo joVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = hp2.f(fArr[8], e3d.p(-7868417, 0, fArr), e3d.p(-7868417, 3, fArr));
        }
        joVar.setTextColor(bm.e2(f, i, hp2.o(themedColor, 143)));
        u1d u1dVar = this.D0;
        if (u1dVar != null) {
            u1dVar.y = bm.e2(f, -1, getThemedColor(eyb.xi));
        }
        b1d b1dVar = this.E0;
        if (b1dVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = hp2.f(fArr2[8], e3d.p(-9577217, 0, fArr2), e3d.p(-9577217, 3, fArr2));
            }
            b1dVar.a = hp2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        tjc tjcVar;
        if (i2 == this.currentAccount) {
            if (i == sv7.e4 && this.B0 != null) {
                a1();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == sv7.B3) {
                n1();
            } else if (i == sv7.g4) {
                l1();
            } else if (i == sv7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (tjcVar = zaVar2.h3) != null) {
                            tjcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new g9b(this, (byte) 12));
            } else if (i == sv7.f4 && objArr.length > 0) {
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
            float f2 = e3d.j(getThemedColor(eyb.U6))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(eyb.xi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = e3d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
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
            float[] j = e3d.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (e3d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (hp2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(eyb.Bi);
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
        yjc[] yjcVarArr = this.z0;
        if (zaVar != null && this.w0 != U0) {
            this.w0 = U0;
            zaVar.H0();
            for (yjc yjcVar : yjcVarArr) {
                if (yjcVar != null) {
                    yjcVar.H0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new rzc(this, (byte) 16));
        }
        if (!U0) {
            for (yjc yjcVar2 : yjcVarArr) {
                if (yjcVar2 != null) {
                    h1(yjcVar2, z);
                }
            }
            h0d h0dVar = this.t0;
            if (h0dVar != null) {
                h0dVar.post(new rzc(this, (byte) 8));
                this.t0.post(new rzc(this, (byte) 9));
            }
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        yjc yjcVar = this.z0[i];
        if (yjcVar != null) {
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
            if (yjcVar.getPaddingTop() != i7 || yjcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = yjcVar.canScrollVertically(-1);
                if (i == 1) {
                    yjcVar.setPadding(bm.M(9.0f), i7, bm.M(9.0f), i8);
                } else {
                    yjcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    yjcVar.g3.g1(0, 0);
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
        this.S0.addUpdateListener(new uzc(this, (byte) 1));
        this.S0.addListener(new cxc(this, (byte) 4));
        this.S0.start();
    }

    public final void j1() {
        View view;
        boolean z;
        int i;
        h0d h0dVar;
        if (this.n0 != null) {
            boolean w0 = w0();
            if (this.v0 != w0 && (h0dVar = this.t0) != null) {
                this.v0 = w0;
                h0dVar.invalidate();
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
            cva cvaVar = this.simpleActionBar;
            if (cvaVar != null) {
                i2 = cvaVar.getHeight();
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
        cva cvaVar;
        if (this.F != null && (cvaVar = this.simpleActionBar) != null && (cvaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                bm.E2(this.F);
                this.simpleActionBar.addView(this.F, j3f.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new rzc(this, (byte) 16));
        }
    }

    public final void k1() {
        e4d e4dVar = this.o0;
        if (e4dVar != null && this.x0 != null && e4dVar.x != 0.0f) {
            e4dVar.x = 0.0f;
            e4dVar.c.setVisibility(8);
            e4dVar.invalidate();
        }
    }

    public final void l1() {
        za zaVar;
        tjc tjcVar;
        m5d m5dVar;
        m95 c = m95.c(this.currentAccount);
        boolean V0 = V0();
        if (V0 && (m5dVar = this.c0) != null) {
            m5dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        n1();
        if (V0 != this.d0 && (zaVar = this.a) != null && (tjcVar = zaVar.h3) != null) {
            tjcVar.O(true);
        }
    }

    public final FrameLayout m0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(16.0f), bm.M(14.0f), bm.M(16.0f), bm.M(14.0f));
        int i = eyb.c6;
        xv9 c0 = eyb.c0(getThemedColor(i), 2, -1);
        czb M = gzb.M(i);
        ayb resourceProvider = getResourceProvider();
        frameLayout.setBackground(c0);
        gzb.j(frameLayout, c0, null, M, resourceProvider);
        gzb.X(textView, eyb.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, j3f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        gzb.s(imageView, eyb.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, j3f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new xn3(runnable, (byte) 11));
        textView.setDuplicateParentStateEnabled(true);
        t9f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, j3f.o(-1, -2));
        return frameLayout;
    }

    public final void m1() {
        m95 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        rzc rzcVar = this.e0;
        bm.r(rzcVar);
        if (this.b0 != null && (b = (c = m95.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            ip2 ip2Var = new ip2(2131231964, 0);
            ip2Var.d = false;
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new fs4(eyb.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = ii6.V(null, null, 2131742487, spannableStringBuilder, m95.a(k));
            } else {
                V = ii6.V(null, null, 2131742486, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                bm.g3(rzcVar, 1000L);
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
        v0d v0dVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        v0dVar.j(frameLayout, z2, z);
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
                y85 y85Var = (y85) obj;
                if (!y85Var.e) {
                    long j2 = y85Var.c;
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
        long j3 = e7b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(r0(2131742652, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = m95.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        m1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        n89 n89Var = this.V0;
        if (n89Var != null) {
            if (z) {
                n89Var.e();
            }
            return false;
        }
        e4d e4dVar = this.o0;
        if (e4dVar != null && e4dVar.E) {
            if (z) {
                e4dVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        g1d g1dVar = this.y0;
        if (g1dVar != null) {
            g1dVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H0();
        }
        yjc s0 = s0();
        if (s0 != null) {
            s0.H0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (m1d.k0.compareAndSet(false, true)) {
            m1d.l0.postRunnable(new jh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, sv7.e4);
        getNotificationCenter().b(this, sv7.B3);
        getNotificationCenter().b(this, sv7.f4);
        getNotificationCenter().b(this, sv7.g4);
        getNotificationCenter().b(this, sv7.s0);
        c D = c.D(this.currentAccount);
        u85 B = D.B();
        this.M0 = B;
        rzc rzcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(rzcVar)) {
            arrayList.add(rzcVar);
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
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new g9b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        n89 n89Var = this.V0;
        if (n89Var != null) {
            n89Var.g();
            bm.E2(this.V0);
            this.V0 = null;
        }
        bm.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        p3d p3dVar = this.p0;
        if (p3dVar != null) {
            p3dVar.p();
        }
        y0d y0dVar = this.e;
        if (y0dVar != null) {
            y0dVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        u85 u85Var = this.M0;
        if (u85Var != null) {
            u85Var.d.remove(this.O0);
        }
        Y0();
        g1d g1dVar = this.y0;
        if (g1dVar != null) {
            g1dVar.b(null);
        }
        getNotificationCenter().n(this, sv7.e4);
        getNotificationCenter().n(this, sv7.B3);
        getNotificationCenter().n(this, sv7.f4);
        getNotificationCenter().n(this, sv7.g4);
        getNotificationCenter().n(this, sv7.s0);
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
        gd6 gd6Var = this.f0;
        if (gd6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gd6Var.getLayoutParams();
            layoutParams.bottomMargin = bm.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        n89 n89Var = this.V0;
        if (n89Var != null) {
            n89Var.g();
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
            alertDialog$Builder.a.U = bm.V2(ii6.M0(2131746145, null));
            alertDialog$Builder.j(ii6.M0(2131746942, null), new szc(this));
            alertDialog$Builder.g(ii6.M0(2131751731, null), null);
            int i2 = eyb.F5;
            alertDialog$Builder.l(2131624120, 72, eyb.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.post(new rzc(this, (byte) 15));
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
            y0d y0dVar = this.e;
            if (y0dVar != null && this.J0 != null && this.K0 != null) {
                e1(y0dVar.getStickerStyle());
            }
            gd6 gd6Var = this.f0;
            if (gd6Var != null) {
                gd6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            v0d v0dVar = this.T;
            if (v0dVar != null) {
                v0dVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null && cvaVar.getParent() == view) {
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
            frameLayout.addView(this.P0, indexOfChild, j3f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        cva cvaVar2 = this.simpleActionBar;
        if (cvaVar2 != null) {
            cvaVar2.setOutlineProvider(null);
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
        spannableStringBuilder.setSpan(new fs4(eyb.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ii6.V(null, null, i, spannableStringBuilder);
    }

    public final yjc s0() {
        View currentView;
        if (u0()) {
            rs1 rs1Var = this.x0;
            if (rs1Var == null) {
                currentView = null;
            } else {
                currentView = rs1Var.getCurrentView();
            }
            if (currentView instanceof yjc) {
                return (yjc) currentView;
            }
        }
        return null;
    }

    public final boolean u0() {
        h0d h0dVar;
        if (!this.w0 && (h0dVar = this.t0) != null && h0dVar.isAttachedToWindow()) {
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
        h0d h0dVar = this.t0;
        if (h0dVar != null && this.a != null && (h0dVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void z0(Context context, jva jvaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final t06 L = t06.L(this, view);
        L.d0(0.0f, -bm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        t06 M = L.M();
        M.b(2131231246, ii6.M0(2131742745, null), new uo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        xzc xzcVar = new xzc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, j3f.o(-1, 350));
        L.b(2131232851, ii6.M0(2131742701, null), new hub(xzcVar, L, M, (byte) 28), false);
        c8 B = L.B();
        n73 n73Var = D.h;
        String i = n73Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new rh6(bm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (n73Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final xzc xzcVar2 = new xzc(D, new boolean[]{z}, B, xzcVar);
        this.Y0.add(xzcVar2);
        xzcVar.run();
        L.b(2131232869, ii6.M0(2131747299, null), new Runnable(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                t06 t06Var = L;
                k1d k1dVar = this.b;
                k1dVar.getClass();
                switch (b) {
                    case 0:
                        t06Var.v();
                        k1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        t06Var.v();
                        k1dVar.presentFragment(new z3d());
                        return;
                    case 2:
                        t06Var.v();
                        k1dVar.presentFragment(new vjc());
                        return;
                    default:
                        t06Var.v();
                        k1d.O0(k1dVar.getParentActivity(), k1dVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232862, ii6.M0(2131742632, null), new Runnable(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                t06 t06Var = L;
                k1d k1dVar = this.b;
                k1dVar.getClass();
                switch (b) {
                    case 0:
                        t06Var.v();
                        k1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        t06Var.v();
                        k1dVar.presentFragment(new z3d());
                        return;
                    case 2:
                        t06Var.v();
                        k1dVar.presentFragment(new vjc());
                        return;
                    default:
                        t06Var.v();
                        k1d.O0(k1dVar.getParentActivity(), k1dVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232842, ii6.M0(2131742709, null), new Runnable(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                t06 t06Var = L;
                k1d k1dVar = this.b;
                k1dVar.getClass();
                switch (b) {
                    case 0:
                        t06Var.v();
                        k1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        t06Var.v();
                        k1dVar.presentFragment(new z3d());
                        return;
                    case 2:
                        t06Var.v();
                        k1dVar.presentFragment(new vjc());
                        return;
                    default:
                        t06Var.v();
                        k1d.O0(k1dVar.getParentActivity(), k1dVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232855, ii6.M0(2131742417, null), new Runnable(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                t06 t06Var = L;
                k1d k1dVar = this.b;
                k1dVar.getClass();
                switch (b) {
                    case 0:
                        t06Var.v();
                        k1dVar.presentFragment(PasscodeActivity.o0());
                        return;
                    case 1:
                        t06Var.v();
                        k1dVar.presentFragment(new z3d());
                        return;
                    case 2:
                        t06Var.v();
                        k1dVar.presentFragment(new vjc());
                        return;
                    default:
                        t06Var.v();
                        k1d.O0(k1dVar.getParentActivity(), k1dVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        lva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(bm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                cva cvaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                lva menuOverlay = cvaVar.getMenuOverlay();
                if (menuOverlay != null && jvaVar.getParent() == cvaVar.d) {
                    menuOverlay.f(cvaVar, jvaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ky0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final k1d b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            xzc xzcVar3 = xzcVar2;
                            k1d k1dVar = this.b;
                            switch (b) {
                                case 0:
                                    k1dVar.Y0.remove(xzcVar3);
                                    return;
                                default:
                                    k1dVar.Y0.remove(xzcVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final k1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                xzc xzcVar3 = xzcVar2;
                k1d k1dVar = this.b;
                switch (b) {
                    case 0:
                        k1dVar.Y0.remove(xzcVar3);
                        return;
                    default:
                        k1dVar.Y0.remove(xzcVar3);
                        return;
                }
            }
        };
        L.c0();
    }
}
