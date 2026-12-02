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
public final class dwc extends sec implements kr7 {
    public static Typeface d1;
    public LinearLayout A0;
    public hn B0;
    public hn C0;
    public nwc D0;
    public View E;
    public uvc E0;
    public xub F;
    public float F0;
    public boolean G;
    public float G0;
    public stb H0;
    public float I0;
    public o51 J0;
    public o51 K0;
    public b L0;
    public m55 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public avc S;
    public ValueAnimator S0;
    public ovc T;
    public FrameLayout U;
    public sqa U0;
    public TextView V;
    public d49 V0;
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
    public f0d c0;
    public lm3 c1;
    public boolean d0;
    public rvc e;
    public pvc f;
    public t96 f0;
    public pvc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public aoc m0;
    public svc n;
    public FrameLayout n0;
    public yyc o0;
    public iyc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public avc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public vr1 x0;
    public FrameLayout y;
    public zvc y0;
    public final apa w = new apa(this, (byte) 17);
    public final ou3 x = new ou3(this, (byte) 3);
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
    public final luc e0 = new luc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final vec[] z0 = new vec[2];
    public final luc O0 = new luc(this, (byte) 6);
    public final luc T0 = new luc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, qhc qhcVar, ohc ohcVar, byte[] bArr, kl1 kl1Var, atb atbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        wo7[] wo7VarArr;
        View[] viewArr;
        ohc ohcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                xza xzaVar = new xza(context, i, 0L, atbVar, null);
                xzaVar.Z2 = wallettransaction;
                rx7 c = rx7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                xzaVar.W1.setStatusPill(str);
                xzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                xzaVar.show();
                return;
            }
        }
        boolean z = true;
        wo7[] wo7VarArr2 = new wo7[1];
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
        if (qhcVar == null && kl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232748).getPadding(rect);
            viewArr = viewArr2;
            ?? dvcVar = new dvc(context, atbVar, arrayList, H, i, rect, viewArr);
            dvcVar.setPosition(i2);
            wo7VarArr = wo7VarArr2;
            dvcVar.setAdapter(new evc(arrayList, context, atbVar, rect, i, wo7VarArr2));
            ohcVar2 = ohcVar;
            k0 = dvcVar;
        } else {
            wo7VarArr = wo7VarArr2;
            viewArr = viewArr2;
            ohcVar2 = ohcVar;
            k0 = k0(context, i, wallettransaction, qhcVar, ohcVar, bArr, kl1Var, atbVar, wo7VarArr, false);
        }
        wo7[] wo7VarArr3 = wo7VarArr;
        fvc fvcVar = new fvc(context, k0, atbVar, k0, viewArr, context);
        wo7VarArr3[0] = fvcVar;
        if ((k0 instanceof boc) && ohcVar2 != null) {
            fvcVar.n(new olc(ohcVar2, wallettransaction, (byte) 16));
        }
        wo7 wo7Var = wo7VarArr3[0];
        if (qhcVar == null) {
            z = false;
        }
        wo7Var.r0(z);
        wo7 wo7Var2 = wo7VarArr3[0];
        wo7Var2.R0 = false;
        wo7Var2.show();
    }

    public static void N0(Context context, atb atbVar) {
        yx0 h = nm9.h(1, atbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(16.0f);
        int i = etb.h5;
        Drawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        frameLayout.setBackground(b0);
        cub.j(frameLayout, b0, M2, null, atbVar);
        frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, vxe.c(-2.0f, -1));
        linearLayout.addView(new jxc(160, context, false), vxe.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131742734, null));
        cub.X(textView, etb.j5, atbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(ue6.M0(2131742733, null));
        int i2 = etb.z6;
        cub.X(m, i2, atbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(m, vxe.t(-1, -2, 1, 0, 0, 0, 24));
        wvc wvcVar = new wvc(context, atbVar);
        wvcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        wvcVar.a(2131232858, ue6.M0(2131742637, null), ue6.M0(2131742636, null));
        linearLayout.addView(wvcVar, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        wvc wvcVar2 = new wvc(context, atbVar);
        wvcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        wvcVar2.a(2131232856, ue6.M0(2131742705, null), ue6.M0(2131742704, null));
        linearLayout.addView(wvcVar2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        wvc wvcVar3 = new wvc(context, atbVar);
        wvcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        wvcVar3.a(2131232860, ue6.M0(2131742820, null), ue6.M0(2131742819, null));
        linearLayout.addView(wvcVar3, vxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        o51 i3 = psb.i(24, atbVar, context, true);
        i3.setText(ue6.M0(2131742738, null));
        linearLayout.addView(i3, vxe.t(-1, 48, 1, 0, 0, 0, 0));
        g4f.b(i3, 0.02f, 1.1f);
        t96 t96Var = new t96(context, null);
        cub.X(t96Var, i2, atbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setGravity(17);
        t96Var.setText(Y0(ue6.M0(2131742565, null), etb.Xc, atbVar, new lg1(context, (byte) 26)));
        linearLayout.addView(t96Var, vxe.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        yx0[] yx0VarArr = {h};
        yx0VarArr[0].n0(true);
        yx0VarArr[0].G();
        i3.setOnClickListener(new g5(yx0VarArr, (byte) 9));
        yx0VarArr[0].show();
    }

    public static void O0(int i, atb atbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, atbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final la8 la8Var, final atb atbVar) {
        int i2;
        final yx0 yx0Var = new yx0(1, atbVar, context, false);
        yx0Var.o0(-12207881);
        yx0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new cwc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, vxe.f(-2.0f, -1, 55, gl.M(12.0f), gl.M(30.0f), gl.M(12.0f), gl.M(12.0f) + gl.n));
        bwc bwcVar = new bwc(context, str);
        if (!z) {
            bwcVar.b.setText(ue6.M0(2131746214, null));
        }
        linearLayout.addView(bwcVar, vxe.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131742659, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(textView, vxe.t(-1, -2, 1, 24, 0, 24, 20));
        final o51 o51Var = new o51(null, context, true);
        o51Var.setRoundRadius(24);
        o51Var.setColor(-1);
        o51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new zn2(2131232836, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131742818, null));
        } else {
            zn2 zn2Var = new zn2(2131231963, 0);
            zn2Var.c(gl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131742635, null));
        }
        o51Var.setText(spannableStringBuilder);
        linearLayout.addView(o51Var, vxe.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (la8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o51Var.setVisibility(i2);
        }
        View k = nf4.k(context, 2131231275);
        k.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        k.setContentDescription(ue6.M0(2131751998, null));
        g4f.a(k);
        frameLayout.addView(k, vxe.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        yx0Var.N = frameLayout;
        yx0Var.w = true;
        yx0Var.t0 = false;
        yx0Var.u0 = false;
        yx0Var.H(-12207881);
        k.setOnClickListener(new qg(yx0Var, (byte) 7));
        bwcVar.f = new uv2(str, (byte) 8);
        yx0Var.show();
        yx0Var.t0(-12207881);
        gl.p3(yx0Var, -12207881, false, null);
        gl.j3(yx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && yx0Var.getWindow() != null) {
            yx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        o51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                yx0 yx0Var2 = yx0Var;
                if (!z2) {
                    yx0Var2.dismiss();
                    la8Var.run();
                    return;
                }
                o51 o51Var2 = o51Var;
                if (o51Var2.R) {
                    return;
                }
                o51Var2.setLoading(true);
                tuc tucVar = new tuc(o51Var2, yx0Var2, atbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new ogc(i3, tucVar, D));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, atb atbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new vg1(i, atbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(vec vecVar, boolean z) {
        boolean canScrollVertically = vecVar.canScrollVertically(-1);
        vecVar.g3.O(z);
        vecVar.c0();
        if (!canScrollVertically) {
            vecVar.f3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout k0(final android.content.Context r36, int r37, org.telegram.tgnet.tl.TL_wallet.walletTransaction r38, defpackage.qhc r39, defpackage.ohc r40, byte[] r41, defpackage.kl1 r42, defpackage.atb r43, defpackage.wo7[] r44, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwc.k0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, qhc, ohc, byte[], kl1, atb, wo7[], boolean):android.widget.LinearLayout");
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
            return ue6.M0(2131742532, null);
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

    public static SpannableStringBuilder p0(int i, long j, atb atbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        zn2 zn2Var = new zn2(2131232847, 2);
        zn2Var.d = false;
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new gq4(etb.z6, atbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                fk.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface o1 = gl.o1("fonts/rmono.ttf");
            d1 = o1;
            return o1;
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
        TL_wallet.walletStakingInfo b = e65.c(this.currentAccount).b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwc.B0():void");
    }

    public final void C0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        c D = c.D(this.currentAccount);
        o51 o51Var = this.K0;
        if (o51Var.R) {
            return;
        }
        o51Var.setLoading(true);
        D.D0(new pa1((Object) D, (Object) new zv9(this, D, (byte) 21), false, false, (byte) 3));
    }

    public final void F0(String str, c cVar, hx5 hx5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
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
        a8Var.setOnClickListener(new zy4(cVar, currencyrate, hx5Var, (byte) 27));
        linearLayout.addView(a8Var, vxe.o(200, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, hx5 hx5Var) {
        TL_wallet.currencyRate currencyrate;
        dwc dwcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                rm4 rm4Var = new rm4(getParentActivity(), getResourceProvider());
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(31);
                linearLayout2.addView(rm4Var, vxe.o(200, -2));
            }
            return;
        }
        y53 y53Var = cVar2.h;
        y53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = y53Var.f();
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
            currencyrate2 = y53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(y53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    y53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            y53.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            y53.a(linkedHashSet, fg7.s1(y53Var.a).l4.Z.f);
            y53.c(linkedHashSet, ue6.D0().y);
            y53.c(linkedHashSet, ue6.D0().z);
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
                F0(g, cVar2, hx5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            dwcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), dwcVar.resourceProvider), vxe.o(-1, 8));
        } else {
            dwcVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                dwcVar.F0(g, cVar, hx5Var, linearLayout2, currencyrate8);
            }
            i5++;
            dwcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            fg7.s1(i).a2().a(o1, null, new uq0(i, new puc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new i96((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
        } else {
            gl.d3(new luc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        vec vecVar = this.z0[0];
        if (vecVar != null && vecVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && vecVar.f3.M0() >= vecVar.g3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence J0(int i) {
        hn hnVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                hnVar = this.B0;
                f = 100.0f;
            } else {
                hnVar = this.C0;
                f = 50.0f;
            }
            de6 de6Var = new de6(gl.M(f), hnVar);
            de6Var.a(etb.p1(0.45f, -1), etb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(de6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (e65.c(this.currentAccount).f()) {
            et2.u(null, 2131742572, p31.b0(this), 2131624012, 36);
        } else {
            presentFragment(new e0d(z));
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
            xza xzaVar = new xza(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            xzaVar.W2 = nftitem;
            if (this.p0 != null) {
                xzaVar.X2 = new mvc(this, tL_starGiftUnique, nftitem);
                xzaVar.Y2 = new nvc(this, nftitem);
            }
            xzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(xzaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        atb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = etb.a7;
            int v0 = etb.v0(i6, resourceProvider);
            int i7 = etb.G6;
            etb.v0(i7, resourceProvider);
            yx0 yx0Var = new yx0(1, resourceProvider, (Context) parentActivity, false);
            yx0Var.a0 = i6;
            yx0Var.o0(v0);
            yx0Var.H(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(gl.M(12.0f), gl.M(28.0f), gl.M(12.0f), gl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(12.0f));
            ne0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232864).mutate();
            int i8 = etb.z6;
            cub.x(ne0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            iq5 c = sm2.c(nftitem, false);
            if (c != null) {
                ne0Var.n(c, "120_120", mutate, nftitem);
            } else {
                ne0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(ne0Var, vxe.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = ue6.M0(2131742814, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            nf4.x(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, vxe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            cub.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, vxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, vxe.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = gl.M(16.0f);
                int i11 = etb.d6;
                int v02 = etb.v0(i11, resourceProvider);
                int i12 = etb.i6;
                int v03 = etb.v0(i12, resourceProvider);
                rf0 i0 = etb.i0(M, M, M, M, v02, v03, v03);
                ytb M2 = cub.M(i11);
                ytb M3 = cub.M(i12);
                linearLayout3.setBackground(i0);
                cub.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742540;
                } else {
                    i2 = 2131742641;
                }
                String M0 = ue6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232877;
                } else {
                    i3 = 2131232868;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = etb.G6;
                cub.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, vxe.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                nf4.x(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, vxe.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, vxe.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                lob lobVar = new lob(parentActivity, resourceProvider);
                int M4 = gl.M(10.0f);
                int i14 = etb.d6;
                ShapeDrawable b0 = etb.b0(M4, etb.v0(i14, resourceProvider));
                ytb M5 = cub.M(i14);
                lobVar.setBackground(b0);
                cub.j(lobVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    lobVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(lobVar, vxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            o51 o51Var = new o51(resourceProvider, parentActivity, true);
            o51Var.setRoundRadius(24);
            o51Var.setText(ue6.M0(2131742700, null));
            linearLayout.addView(o51Var, vxe.o(-1, 48));
            yx0Var.N = scrollView;
            yx0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new hnb(yx0Var, nftitem, (byte) 18));
            linearLayout2.getChildAt(1).setOnClickListener(new nxa(parentActivity, (byte) 24));
            o51Var.setOnClickListener(new nxa(yx0Var, (byte) 25));
            yx0Var.show();
            yx0Var.H(v0);
            gl.p3(yx0Var, v0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = d49.k(this, this.U0, new rb((byte) 14), new puc(this, (byte) 3), new luc(this, (byte) 14));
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
                this.s0.setInterpolator(q53.h);
                this.s0.addUpdateListener(new ouc(this, (byte) 0));
                this.s0.addListener(new t7(this, f, (byte) 8));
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
        int round = Math.round(gl.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = e65.c(this.currentAccount).b();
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
            yyc yycVar = this.o0;
            if (yycVar != null) {
                yycVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, q53.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            luc lucVar = this.T0;
            gl.r(lucVar);
            if (j > 0) {
                gl.e3(lucVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        yyc yycVar = this.o0;
        if (yycVar != null) {
            yycVar.b(false);
        }
        this.k0 = 0;
        vr1 vr1Var = this.x0;
        if (vr1Var != null) {
            vr1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        rvc rvcVar = this.e;
        if (rvcVar != null) {
            rvcVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, qec qecVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(hdc.m(this.S));
        this.h = arrayList.size();
        pvc pvcVar = this.f;
        hdc hdcVar = new hdc(-4);
        hdcVar.c = pvcVar;
        hdcVar.A = -1;
        hdcVar.e = true;
        arrayList.add(hdcVar);
        arrayList.add(hdc.m(this.H0));
        if (this.c0 != null && U0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            e65 c = e65.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(hdc.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = ue6.M0(2131742637, null);
            String M02 = ue6.M0(2131742636, null);
            int i = vvc.b;
            hdc L = hdc.L(vvc.class);
            L.k = 2131232858;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = ue6.M0(2131742705, null);
            String M04 = ue6.M0(2131742704, null);
            hdc L2 = hdc.L(vvc.class);
            L2.k = 2131232856;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = ue6.M0(2131742820, null);
            String M06 = ue6.M0(2131742819, null);
            hdc L3 = hdc.L(vvc.class);
            L3.k = 2131232860;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(hdc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(hdc.k(this.i0));
            }
            arrayList.add(hdc.r(this.t0, true));
        }
        t96 t96Var = this.f0;
        if (t96Var != null) {
            this.h0 = false;
            t96Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Z0() {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        o51 o51Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        o51Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(J0(0));
            this.C0.setText(J0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            rvc rvcVar = this.e;
            rvcVar.getClass();
            nwc nwcVar = new nwc(rvcVar);
            this.D0 = nwcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(nwcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) pwc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ue6.M0(2131749279, null));
        uvc uvcVar = this.E0;
        uvc uvcVar2 = uvcVar;
        if (uvcVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            uvcVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(uvcVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        hn hnVar = this.C0;
        if (isEmpty) {
            hnVar.setText(J0(1));
        } else {
            hnVar.setText(q);
        }
        c1(this.F0);
        e65.c(this.currentAccount).g(false);
        k1();
        m55 m55Var = this.M0;
        if (m55Var != null && !m55Var.h && !m55Var.i && m55Var.m == null) {
            m55Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(n0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131742562, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            rvc rvcVar = this.e;
            xub xubVar = this.F;
            Matrix matrix = this.I;
            if (rvcVar.g(xubVar, matrix)) {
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
                xub xubVar2 = this.F;
                int[] iArr = this.P;
                xubVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float v = pp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float S1 = gl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = S1;
                    int i6 = i5 + 1;
                    fArr3[i6] = gl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                rvc rvcVar2 = this.e;
                Matrix matrix4 = rvcVar2.c;
                Matrix matrix5 = rvcVar2.e;
                Matrix matrix6 = rvcVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!rvcVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        rvcVar2.n = true;
                        rvcVar2.O.invalidate();
                    }
                }
                float S12 = gl.S1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(S12);
                this.C0.setScaleY(S12);
            }
        }
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        m55 m55Var;
        Object obj = hdcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
        } else if (hdcVar.d == -10001 && (m55Var = this.M0) != null) {
            m55Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) hdcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1() {
        xub xubVar;
        float i;
        boolean z;
        float f;
        rvc rvcVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        rvc rvcVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (xubVar = this.F) != null && this.simpleActionBar != null) {
            xubVar.bringToFront();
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
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + gl.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float S1 = gl.S1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(rvcVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(S1);
            this.e.setScaleY(S1);
            this.e.setAlpha(1.0f - Utilities.l(gl.y1(i, 0.75f, 1.0f)));
            rvc rvcVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            rvcVar3.setVisibility(i2);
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
                float M = gl.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = rw6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        gl.r(this.T0);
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
                    width = gl.S1(width, width2, l);
                    f6 = gl.S1(f6, y, l);
                    f4 = gl.S1(f4, 1.0f, l);
                    f3 = gl.S1(f3, 1.0f, l);
                }
                this.e.setPivotX(rvcVar2.getWidth() * 0.5f);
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
                gl.C2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    a1();
                } else {
                    rvc rvcVar4 = this.e;
                    rvcVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = rvcVar4.N;
                    gl.C2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    mwc mwcVar = rvcVar4.P;
                    mwcVar.setScaleX(1.0f);
                    mwcVar.setScaleY(1.0f);
                    rvcVar4.F.addView(linearLayout2, rvcVar4.Q);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-gl.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean c0(hdc hdcVar, View view) {
        iyc iycVar;
        if ((view instanceof wxc) && (iycVar = this.p0) != null) {
            iycVar.T((wxc) view);
            return true;
        }
        return false;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(etb.G6);
        this.B0.setTextColor(gl.c2(f, -1, themedColor));
        hn hnVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = yn2.f(fArr[8], xxc.p(-7868417, 0, fArr), xxc.p(-7868417, 3, fArr));
        }
        hnVar.setTextColor(gl.c2(f, i, yn2.o(themedColor, 143)));
        nwc nwcVar = this.D0;
        if (nwcVar != null) {
            nwcVar.y = gl.c2(f, -1, getThemedColor(etb.Fi));
        }
        uvc uvcVar = this.E0;
        if (uvcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = yn2.f(fArr2[8], xxc.p(-9577217, 0, fArr2), xxc.p(-9577217, 3, fArr2));
            }
            uvcVar.a = yn2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final boolean canBeginSlide() {
        iyc iycVar = this.p0;
        if ((iycVar == null || !iycVar.q0) && super.canBeginSlide()) {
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
        zvc zvcVar = this.y0;
        if (zvcVar != null) {
            zvcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        vec[] vecVarArr = this.z0;
        vecVarArr[0] = null;
        vecVarArr[1] = null;
        m55 m55Var = this.M0;
        if (m55Var != null && !m55Var.a.isEmpty()) {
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
        iyc iycVar = this.p0;
        if (iycVar != null) {
            iycVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        yf6 yf6Var = new yf6(this, context);
        yf6Var.addView(createView, vxe.c(-1.0f, -1));
        this.fragmentView = yf6Var;
        cub.h(etb.a7, getResourceProvider(), yf6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        rqa F = this.simpleActionBar.F();
        sqa a = F.a(2, 2131232698);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dwc dwcVar = this.b;
                switch (b) {
                    case 0:
                        dwcVar.Q0();
                        return;
                    case 1:
                        dwcVar.presentFragment(new ucc(6, null));
                        return;
                    case 2:
                        dwcVar.C0();
                        return;
                    case 3:
                        dwcVar.D0();
                        return;
                    default:
                        dwcVar.E0();
                        return;
                }
            }
        });
        sqa a2 = F.a(1, 2131231250);
        a2.setOnClickListener(new zy4(this, context, a2, (byte) 26));
        avc avcVar = new avc(this, context, (byte) 1);
        this.S = avcVar;
        avcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(4.0f));
        ovc ovcVar = new ovc(this, context);
        this.T = ovcVar;
        ovcVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new luc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(ue6.M0(2131742507, null));
        this.U = l0(this.V, new luc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new luc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new luc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new luc(this, (byte) 2));
        this.c0 = new f0d(context, getResourceProvider(), new luc(this, (byte) 3), new luc(this, (byte) 4));
        this.S.addView(this.T, vxe.c(-2.0f, -1));
        t96 t96Var = new t96(context, null);
        this.f0 = t96Var;
        this.h0 = false;
        t96Var.setAlpha(0.0f);
        t96 t96Var2 = this.f0;
        int i = etb.z6;
        cub.X(t96Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(ue6.M0(2131742565, null), etb.Xc, this.resourceProvider, new lg1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, vxe.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        pvc pvcVar = new pvc(this, context, (byte) 0);
        this.g0 = pvcVar;
        pvcVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = etb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = etb.i6;
        rf0 Z = etb.Z(themedColor, etb.v(themedColor2, getThemedColor(i3)), 16, 16);
        ytb M = cub.M(i2);
        ytb p = cub.p(i2, i3);
        atb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        cub.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, vxe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = gl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232865);
        this.j0.addView(imageView, vxe.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        cub.X(textView5, etb.q7, this.resourceProvider);
        et2.q(16.0f, 1, 2131742662, textView5, null);
        this.j0.addView(textView5, vxe.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dwc dwcVar = this.b;
                switch (b) {
                    case 0:
                        dwcVar.Q0();
                        return;
                    case 1:
                        dwcVar.presentFragment(new ucc(6, null));
                        return;
                    case 2:
                        dwcVar.C0();
                        return;
                    case 3:
                        dwcVar.D0();
                        return;
                    default:
                        dwcVar.E0();
                        return;
                }
            }
        });
        g4f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, vxe.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, vxe.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        xub xubVar = new xub(this, context);
        this.F = xubVar;
        xubVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        rvc rvcVar = new rvc(this, context);
        this.e = rvcVar;
        rvcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dwc dwcVar = this.b;
                switch (b) {
                    case 0:
                        dwcVar.Q0();
                        return;
                    case 1:
                        dwcVar.presentFragment(new ucc(6, null));
                        return;
                    case 2:
                        dwcVar.C0();
                        return;
                    case 3:
                        dwcVar.D0();
                        return;
                    default:
                        dwcVar.E0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        pvc pvcVar2 = new pvc(this, context, (byte) 1);
        this.f = pvcVar2;
        pvcVar2.setImportantForAccessibility(2);
        svc svcVar = new svc(this, context);
        this.n = svcVar;
        svcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, vxe.c(-2.0f, -1));
        yf6Var.addView(this.n, vxe.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(rgc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        stb stbVar = new stb((byte) 24, context, this);
        this.H0 = stbVar;
        stbVar.setOrientation(0);
        this.H0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        o51Var.setRoundRadius(24);
        this.J0 = o51Var;
        o51Var.setText(ue6.M0(2131742842, null));
        this.H0.addView(this.J0, vxe.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dwc dwcVar = this.b;
                switch (b) {
                    case 0:
                        dwcVar.Q0();
                        return;
                    case 1:
                        dwcVar.presentFragment(new ucc(6, null));
                        return;
                    case 2:
                        dwcVar.C0();
                        return;
                    case 3:
                        dwcVar.D0();
                        return;
                    default:
                        dwcVar.E0();
                        return;
                }
            }
        });
        o51 o51Var2 = new o51(this.resourceProvider, context, true);
        o51Var2.setRoundRadius(24);
        this.K0 = o51Var2;
        o51Var2.setText(ue6.M0(2131742640, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dwc dwcVar = this.b;
                switch (b) {
                    case 0:
                        dwcVar.Q0();
                        return;
                    case 1:
                        dwcVar.presentFragment(new ucc(6, null));
                        return;
                    case 2:
                        dwcVar.C0();
                        return;
                    case 3:
                        dwcVar.D0();
                        return;
                    default:
                        dwcVar.E0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, vxe.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        iyc iycVar2 = new iyc(this, this.e, new xhb(this, yf6Var, (byte) 6), null);
        this.p0 = iycVar2;
        yf6Var.addView(iycVar2, vxe.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new avc(this, context, (byte) 0);
        vr1 vr1Var = new vr1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new mn0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        aoc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, etb.G6, i, i3, i2);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        zl0 l = izd.l(this.resourceProvider);
        aoc aocVar = this.m0;
        ul0 c = baseSimpleGlass.c.c(aocVar, null, false);
        c.q(l);
        c.s(gl.M(20.0f));
        aocVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(gl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        yyc yycVar = new yyc(context, this.m0, this.resourceProvider, new puc(this, (byte) 0), new puc(this, (byte) 1), new puc(this, (byte) 2));
        this.o0 = yycVar;
        yycVar.setClipChildren(false);
        yyc yycVar2 = this.o0;
        ul0 c2 = baseSimpleGlass.c.c(yycVar2, null, false);
        c2.q(l);
        c2.s(gl.M(20.0f));
        yycVar2.y = c2;
        yycVar2.invalidate();
        this.n0.addView(this.o0, vxe.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        iyc iycVar3 = this.p0;
        if (iycVar3 != null) {
            childCount = viewGroup.indexOfChild(iycVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, vxe.e(-1, 40, 48));
        R0(this.l0);
        m55 m55Var2 = this.M0;
        if (m55Var2 != null) {
            this.p0.a0(m55Var2);
        }
        this.a.j(new x5b(this, (byte) 11));
        qec qecVar = this.a.g3;
        qecVar.r = false;
        qecVar.O(false);
        zvc zvcVar2 = new zvc(this);
        this.y0 = zvcVar2;
        zvcVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new luc(this, (byte) 15));
        this.a.post(new luc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = xxc.j(getThemedColor(etb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(etb.Fi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = xxc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = yn2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = xxc.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (xxc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (yn2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(etb.Ji);
                }
                o51[] o51VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    o51 o51Var = o51VarArr[i4];
                    o51Var.setColor(themedColor);
                    o51Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        qec qecVar;
        if (i2 == this.currentAccount) {
            if (i == or7.c4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == or7.z3) {
                m1();
            } else if (i == or7.e4) {
                k1();
            } else if (i == or7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        va vaVar2 = this.a;
                        if (vaVar2 != null && (qecVar = vaVar2.g3) != null) {
                            qecVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new h9b(this, (byte) 11));
            } else if (i == or7.d4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (vaVar = this.a) != null && vaVar.g3 != null) {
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
        va vaVar = this.a;
        if (vaVar != null && this.e != null) {
            float b = vaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        va vaVar = this.a;
        vec[] vecVarArr = this.z0;
        if (vaVar != null && this.w0 != T0) {
            this.w0 = T0;
            vaVar.G0();
            for (vec vecVar : vecVarArr) {
                if (vecVar != null) {
                    vecVar.G0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new luc(this, (byte) 16));
        }
        if (!T0) {
            for (vec vecVar2 : vecVarArr) {
                if (vecVar2 != null) {
                    g1(vecVar2, z);
                }
            }
            avc avcVar = this.t0;
            if (avcVar != null) {
                avcVar.post(new luc(this, (byte) 8));
                this.t0.post(new luc(this, (byte) 9));
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        vec vecVar = this.z0[i];
        if (vecVar != null) {
            va vaVar = this.a;
            if (vaVar != null) {
                i2 = vaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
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
            if (vecVar.getPaddingTop() != i7 || vecVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = vecVar.canScrollVertically(-1);
                if (i == 1) {
                    vecVar.setPadding(gl.M(9.0f), i7, gl.M(9.0f), i8);
                } else {
                    vecVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    vecVar.f3.g1(0, 0);
                }
            }
        }
    }

    public final void i0(boolean z) {
        float f;
        long j;
        q53 q53Var;
        gl.r(this.T0);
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
            q53Var = new q53(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            q53Var = new q53(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(q53Var);
        this.S0.addUpdateListener(new ouc(this, (byte) 1));
        this.S0.addListener(new reb(this, (byte) 27));
        this.S0.start();
    }

    public final void i1() {
        View view;
        boolean z;
        int i;
        avc avcVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (avcVar = this.t0) != null) {
                this.v0 = v0;
                avcVar.invalidate();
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
            lqa lqaVar = this.simpleActionBar;
            if (lqaVar != null) {
                i2 = lqaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + gl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + gl.M(2.0f);
                float M = (gl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        lqa lqaVar;
        if (this.F != null && (lqaVar = this.simpleActionBar) != null && (lqaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                gl.C2(this.F);
                this.simpleActionBar.addView(this.F, vxe.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new luc(this, (byte) 16));
        }
    }

    public final void j1() {
        yyc yycVar = this.o0;
        if (yycVar != null && this.x0 != null && yycVar.x != 0.0f) {
            yycVar.x = 0.0f;
            yycVar.c.setVisibility(8);
            yycVar.invalidate();
        }
    }

    public final void k1() {
        va vaVar;
        qec qecVar;
        f0d f0dVar;
        e65 c = e65.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (f0dVar = this.c0) != null) {
            f0dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 != this.d0 && (vaVar = this.a) != null && (qecVar = vaVar.g3) != null) {
            qecVar.O(true);
        }
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(16.0f), gl.M(14.0f), gl.M(16.0f), gl.M(14.0f));
        int i = etb.i6;
        rf0 f0 = etb.f0(getThemedColor(i), 2, -1);
        ytb M = cub.M(i);
        atb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        cub.j(frameLayout, f0, null, M, resourceProvider);
        cub.X(textView, etb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, vxe.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        cub.s(imageView, etb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, vxe.e(-2, -2, 21));
        frameLayout.setOnClickListener(new im3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        g4f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, vxe.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        e65 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        luc lucVar = this.e0;
        gl.r(lucVar);
        if (this.b0 != null && (b = (c = e65.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            zn2 zn2Var = new zn2(2131231962, 0);
            zn2Var.d = false;
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new gq4(etb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = ue6.V(null, null, 2131742575, spannableStringBuilder, e65.a(k));
            } else {
                V = ue6.V(null, null, 2131742574, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                gl.e3(lucVar, 1000L);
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
        ovc ovcVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ovcVar.j(frameLayout, z2, z);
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
                q55 q55Var = (q55) obj;
                if (!q55Var.e) {
                    long j2 = q55Var.c;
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
            this.X.setText(q0(2131742699, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = j2b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(q0(2131742737, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = e65.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        l1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        d49 d49Var = this.V0;
        if (d49Var != null) {
            if (z) {
                d49Var.e();
            }
            return false;
        }
        yyc yycVar = this.o0;
        if (yycVar != null && yycVar.E) {
            if (z) {
                yycVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        zvc zvcVar = this.y0;
        if (zvcVar != null) {
            zvcVar.c();
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.G0();
        }
        vec r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (fwc.k0.compareAndSet(false, true)) {
            fwc.l0.postRunnable(new lg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, or7.c4);
        getNotificationCenter().b(this, or7.z3);
        getNotificationCenter().b(this, or7.d4);
        getNotificationCenter().b(this, or7.e4);
        getNotificationCenter().b(this, or7.q0);
        c D = c.D(this.currentAccount);
        m55 B = D.B();
        this.M0 = B;
        luc lucVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(lucVar)) {
            arrayList.add(lucVar);
        }
        lm3 lm3Var = this.c1;
        if (lm3Var != null) {
            lm3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new lm3(D, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new h9b(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        d49 d49Var = this.V0;
        if (d49Var != null) {
            d49Var.g();
            gl.C2(this.V0);
            this.V0 = null;
        }
        gl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        iyc iycVar = this.p0;
        if (iycVar != null) {
            iycVar.p();
        }
        rvc rvcVar = this.e;
        if (rvcVar != null) {
            rvcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        m55 m55Var = this.M0;
        if (m55Var != null) {
            m55Var.d.remove(this.O0);
        }
        X0();
        zvc zvcVar = this.y0;
        if (zvcVar != null) {
            zvcVar.b(null);
        }
        getNotificationCenter().n(this, or7.c4);
        getNotificationCenter().n(this, or7.z3);
        getNotificationCenter().n(this, or7.d4);
        getNotificationCenter().n(this, or7.e4);
        getNotificationCenter().n(this, or7.q0);
        gl.r(this.e0);
        gl.C2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        lm3 lm3Var = this.c1;
        if (lm3Var != null) {
            lm3Var.run();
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
        t96 t96Var = this.f0;
        if (t96Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t96Var.getLayoutParams();
            layoutParams.bottomMargin = gl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        d49 d49Var = this.V0;
        if (d49Var != null) {
            d49Var.g();
            gl.C2(this.V0);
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
            alertDialog$Builder.a.U = gl.T2(ue6.M0(2131746217, null));
            alertDialog$Builder.j(ue6.M0(2131747014, null), new muc(this));
            alertDialog$Builder.g(ue6.M0(2131751729, null), null);
            int i2 = etb.L5;
            alertDialog$Builder.l(2131624119, 72, etb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            lqaVar.post(new luc(this, (byte) 15));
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
            rvc rvcVar = this.e;
            if (rvcVar != null && this.J0 != null && this.K0 != null) {
                d1(rvcVar.getStickerStyle());
            }
            t96 t96Var = this.f0;
            if (t96Var != null) {
                t96Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            ovc ovcVar = this.T;
            if (ovcVar != null) {
                ovcVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null && lqaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(gl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, vxe.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        lqa lqaVar2 = this.simpleActionBar;
        if (lqaVar2 != null) {
            lqaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(gl.M(20.0f));
        }
        getBaseSimpleGlass().o = new xr0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        zn2 zn2Var = new zn2(2131231962, 0);
        zn2Var.d = false;
        spannableStringBuilder.setSpan(zn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new gq4(etb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ue6.V(null, null, i, spannableStringBuilder);
    }

    public final vec r0() {
        View currentView;
        if (t0()) {
            vr1 vr1Var = this.x0;
            if (vr1Var == null) {
                currentView = null;
            } else {
                currentView = vr1Var.getCurrentView();
            }
            if (currentView instanceof vec) {
                return (vec) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        avc avcVar;
        if (!this.w0 && (avcVar = this.t0) != null && avcVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            va vaVar = this.a;
            if (parent == vaVar.f3.m(vaVar.g3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u0() {
        View m;
        va vaVar = this.a;
        if (vaVar != null && (m = vaVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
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
        avc avcVar = this.t0;
        if (avcVar != null && this.a != null && (avcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void y0(Context context, sqa sqaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final hx5 L = hx5.L(this, view);
        L.d0(0.0f, -gl.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        hx5 M = L.M();
        M.b(2131231246, ue6.M0(2131742830, null), new jo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        ruc rucVar = new ruc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, vxe.o(-1, 350));
        L.b(2131232844, ue6.M0(2131742786, null), new byb(rucVar, L, M, (byte) 23), false);
        a8 B = L.B();
        y53 y53Var = D.h;
        String i = y53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new de6(gl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (y53Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final ruc rucVar2 = new ruc(D, new boolean[]{z}, B, rucVar);
        this.Y0.add(rucVar2);
        rucVar.run();
        L.b(2131232862, ue6.M0(2131747371, null), new Runnable(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                dwc dwcVar = this.b;
                dwcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        dwcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        hx5Var.v();
                        dwcVar.presentFragment(new syc());
                        return;
                    case 2:
                        hx5Var.v();
                        dwcVar.presentFragment(new sec());
                        return;
                    default:
                        hx5Var.v();
                        dwc.N0(dwcVar.getParentActivity(), dwcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232855, ue6.M0(2131742717, null), new Runnable(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                dwc dwcVar = this.b;
                dwcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        dwcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        hx5Var.v();
                        dwcVar.presentFragment(new syc());
                        return;
                    case 2:
                        hx5Var.v();
                        dwcVar.presentFragment(new sec());
                        return;
                    default:
                        hx5Var.v();
                        dwc.N0(dwcVar.getParentActivity(), dwcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232835, ue6.M0(2131742794, null), new Runnable(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                dwc dwcVar = this.b;
                dwcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        dwcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        hx5Var.v();
                        dwcVar.presentFragment(new syc());
                        return;
                    case 2:
                        hx5Var.v();
                        dwcVar.presentFragment(new sec());
                        return;
                    default:
                        hx5Var.v();
                        dwc.N0(dwcVar.getParentActivity(), dwcVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232848, ue6.M0(2131742505, null), new Runnable(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                dwc dwcVar = this.b;
                dwcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        dwcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        hx5Var.v();
                        dwcVar.presentFragment(new syc());
                        return;
                    case 2:
                        hx5Var.v();
                        dwcVar.presentFragment(new sec());
                        return;
                    default:
                        hx5Var.v();
                        dwc.N0(dwcVar.getParentActivity(), dwcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        uqa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(gl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                lqa lqaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                uqa menuOverlay = lqaVar.getMenuOverlay();
                if (menuOverlay != null && sqaVar.getParent() == lqaVar.d) {
                    menuOverlay.f(lqaVar, sqaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new nx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final dwc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            ruc rucVar3 = rucVar2;
                            dwc dwcVar = this.b;
                            switch (b) {
                                case 0:
                                    dwcVar.Y0.remove(rucVar3);
                                    return;
                                default:
                                    dwcVar.Y0.remove(rucVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final dwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ruc rucVar3 = rucVar2;
                dwc dwcVar = this.b;
                switch (b) {
                    case 0:
                        dwcVar.Y0.remove(rucVar3);
                        return;
                    default:
                        dwcVar.Y0.remove(rucVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        y01.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
