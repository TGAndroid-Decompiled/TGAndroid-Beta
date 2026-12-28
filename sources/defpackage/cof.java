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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class cof extends q4f implements uv7 {
    public static Typeface h1;
    public ms1 A0;
    public xnf B0;
    public LinearLayout D0;
    public vo E0;
    public vo F0;
    public mof G0;
    public View H;
    public snf H0;
    public i8a I;
    public float I0;
    public boolean J;
    public float J0;
    public oje K0;
    public float L0;
    public v61 M0;
    public v61 N0;
    public b O0;
    public ja5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public ymf V;
    public ValueAnimator V0;
    public mnf W;
    public FrameLayout X;
    public tta X0;
    public TextView Y;
    public y79 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public pnf e;
    public TextView e0;
    public boolean e1;
    public nnf f;
    public esf f0;
    public k23 f1;
    public boolean g0;
    public zta g1;
    public int h;
    public kd6 i0;
    public nnf j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public qnf n;
    public boolean o0;
    public sff p0;
    public FrameLayout q0;
    public int r;
    public xqf r0;
    public boolean s;
    public hqf s0;
    public float u0;
    public ValueAnimator v0;
    public ymf w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final uaa w = new uaa(this, (byte) 21);
    public final vw3 x = new vw3(this, (byte) 3);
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
    public final kmf h0 = new kmf(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final t4f[] C0 = new t4f[2];
    public final kmf R0 = new kmf(this, (byte) 6);
    public final kmf W0 = new kmf(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                ml.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                h1 = build;
                return build;
            }
            Typeface r1 = nm.r1("fonts/rmono.ttf");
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

    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, y7f y7fVar, w7f w7fVar, byte[] bArr, vh2 vh2Var, wie wieVar) {
        TL_wallet.nftItem nftitem;
        String str;
        fs7[] fs7VarArr;
        View[] viewArr;
        w7f w7fVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                c3b c3bVar = new c3b(context, i, 0L, wieVar, null);
                c3bVar.j3 = wallettransaction;
                e28 c = e28.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                c3bVar.Z1.setStatusPill(str);
                c3bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                c3bVar.show();
                return;
            }
        }
        boolean z = true;
        fs7[] fs7VarArr2 = new fs7[1];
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
        if (y7fVar == null && vh2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232760).getPadding(rect);
            viewArr = viewArr2;
            ?? bnfVar = new bnf(context, wieVar, arrayList, J, i, rect, viewArr);
            bnfVar.setPosition(i2);
            fs7VarArr = fs7VarArr2;
            bnfVar.setAdapter(new cnf(arrayList, context, wieVar, rect, i, fs7VarArr2));
            w7fVar2 = w7fVar;
            s0 = bnfVar;
        } else {
            fs7VarArr = fs7VarArr2;
            viewArr = viewArr2;
            w7fVar2 = w7fVar;
            s0 = s0(context, i, wallettransaction, y7fVar, w7fVar, bArr, vh2Var, wieVar, fs7VarArr, false);
        }
        fs7[] fs7VarArr3 = fs7VarArr;
        dnf dnfVar = new dnf(context, s0, wieVar, s0, viewArr, context);
        fs7VarArr3[0] = dnfVar;
        if ((s0 instanceof tff) && w7fVar2 != null) {
            dnfVar.m(new qkf(w7fVar2, wallettransaction, (byte) 6));
        }
        fs7 fs7Var = fs7VarArr3[0];
        if (y7fVar == null) {
            z = false;
        }
        fs7Var.s0(z);
        fs7 fs7Var2 = fs7VarArr3[0];
        fs7Var2.U0 = false;
        fs7Var2.show();
    }

    public static void X0(Context context, wie wieVar) {
        dz0 h = g59.h(1, wieVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(16.0f);
        int i = aje.b5;
        Drawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        frameLayout.setBackground(Z);
        cke.j(frameLayout, Z, M2, null, wieVar);
        frameLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, nqh.c(-2.0f, -1));
        linearLayout.addView(new hpf(160, context, false), nqh.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131742539, null));
        cke.X(textView, aje.d5, wieVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(ki6.M0(2131742538, null));
        int i2 = aje.t6;
        cke.X(l, i2, wieVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(nm.M(1.0f), 1.0f);
        linearLayout.addView(l, nqh.t(-1, -2, 1, 0, 0, 0, 24));
        unf unfVar = new unf(context, wieVar);
        unfVar.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        unfVar.a(2131232870, ki6.M0(2131742441, null), ki6.M0(2131742440, null));
        linearLayout.addView(unfVar, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        unf unfVar2 = new unf(context, wieVar);
        unfVar2.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        unfVar2.a(2131232868, ki6.M0(2131742510, null), ki6.M0(2131742509, null));
        linearLayout.addView(unfVar2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        unf unfVar3 = new unf(context, wieVar);
        unfVar3.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        unfVar3.a(2131232872, ki6.M0(2131742626, null), ki6.M0(2131742625, null));
        linearLayout.addView(unfVar3, nqh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        v61 h2 = emb.h(24, wieVar, context, true);
        h2.setText(ki6.M0(2131742543, null));
        linearLayout.addView(h2, nqh.t(-1, 48, 1, 0, 0, 0, 0));
        cxh.b(h2, 0.02f, 1.1f);
        kd6 kd6Var = new kd6(context, null);
        cke.X(kd6Var, i2, wieVar);
        kd6Var.setTextSize(1, 13.0f);
        kd6Var.setGravity(17);
        kd6Var.setText(j1(ki6.M0(2131742366, null), aje.Rc, wieVar, new qh1(context, (byte) 26)));
        linearLayout.addView(kd6Var, nqh.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        dz0[] dz0VarArr = {h};
        dz0VarArr[0].o0(true);
        dz0VarArr[0].D();
        h2.setOnClickListener(new g5(dz0VarArr, (byte) 8));
        dz0VarArr[0].show();
    }

    public static void Y0(int i, wie wieVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, wieVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final o28 o28Var, final wie wieVar) {
        int i2;
        final dz0 dz0Var = new dz0(1, wieVar, context, false);
        dz0Var.p0(-12207881);
        dz0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new bof());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, nqh.f(-2.0f, -1, 55, nm.M(12.0f), nm.M(30.0f), nm.M(12.0f), nm.M(12.0f) + nm.n));
        aof aofVar = new aof(context, str);
        if (!z) {
            aofVar.b.setText(ki6.M0(2131746064, null));
        }
        linearLayout.addView(aofVar, nqh.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131742463, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(1.0f), 1.0f);
        linearLayout.addView(textView, nqh.t(-1, -2, 1, 24, 0, 24, 20));
        final v61 v61Var = new v61(null, context, true);
        v61Var.setRoundRadius(24);
        v61Var.setColor(-1);
        v61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new so2(2131232848, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131742624, null));
        } else {
            so2 so2Var = new so2(2131231970, 0);
            so2Var.c(nm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131742439, null));
        }
        v61Var.setText(spannableStringBuilder);
        linearLayout.addView(v61Var, nqh.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (o28Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            v61Var.setVisibility(i2);
        }
        View l = rh4.l(context, 2131231278);
        l.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        l.setContentDescription(ki6.M0(2131751964, null));
        cxh.a(l);
        frameLayout.addView(l, nqh.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        dz0Var.Q = frameLayout;
        dz0Var.w = true;
        dz0Var.w0 = false;
        dz0Var.x0 = false;
        dz0Var.E(-12207881);
        l.setOnClickListener(new ki(dz0Var, (byte) 7));
        aofVar.f = new nw2(str, (byte) 8);
        dz0Var.show();
        dz0Var.u0(-12207881);
        nm.t3(dz0Var, -12207881, false, null);
        nm.n3(dz0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && dz0Var.getWindow() != null) {
            dz0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        v61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                dz0 dz0Var2 = dz0Var;
                if (!z2) {
                    dz0Var2.dismiss();
                    o28Var.run();
                    return;
                }
                v61 v61Var2 = v61Var;
                if (v61Var2.U) {
                    return;
                }
                v61Var2.setLoading(true);
                rmf rmfVar = new rmf(v61Var2, dz0Var2, wieVar, (byte) 0);
                int i3 = i;
                c F = c.F(i3);
                F.H0(new ame(i3, rmfVar, F, (byte) 7));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, wie wieVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new uh1(i, wieVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(t4f t4fVar, boolean z) {
        boolean canScrollVertically = t4fVar.canScrollVertically(-1);
        t4fVar.j3.O(z);
        t4fVar.e0();
        if (!canScrollVertically) {
            t4fVar.i3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout s0(final android.content.Context r39, int r40, org.telegram.tgnet.tl.TL_wallet.walletTransaction r41, defpackage.y7f r42, defpackage.w7f r43, byte[] r44, defpackage.vh2 r45, defpackage.wie r46, defpackage.fs7[] r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cof.s0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, y7f, w7f, byte[], vh2, wie, fs7[], boolean):android.widget.LinearLayout");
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
            return ki6.M0(2131742333, null);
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

    public static SpannableStringBuilder x0(int i, long j, wie wieVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        so2 so2Var = new so2(2131232859, 2);
        so2Var.d = false;
        so2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new at4(aje.t6, wieVar), length, spannableStringBuilder.length(), 33);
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
        ymf ymfVar;
        if (!this.z0 && (ymfVar = this.w0) != null && ymfVar.isAttachedToWindow()) {
            ViewParent parent = this.w0.getParent();
            xa xaVar = this.a;
            if (parent == xaVar.i3.m(xaVar.j3.H.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C0() {
        View m;
        xa xaVar = this.a;
        if (xaVar != null && (m = xaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        ymf ymfVar = this.w0;
        if (ymfVar != null && this.a != null && (ymfVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void G0(Context context, tta ttaVar, View view) {
        boolean z;
        c F = c.F(this.currentAccount);
        final g16 L = g16.L(this, view);
        L.d0(0.0f, -nm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        g16 M = L.M();
        M.b(2131231249, ki6.M0(2131742636, null), new dp1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        djf djfVar = new djf(this, linearLayout, F, L, (byte) 2);
        M.r(scrollView, nqh.o(-1, 350));
        L.b(2131232856, ki6.M0(2131742591, null), new ocf(djfVar, L, M, (byte) 8), false);
        a8 B = L.B();
        p63 p63Var = F.h;
        String i = p63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new th6(nm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (p63Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final djf djfVar2 = new djf(F, new boolean[]{z}, B, djfVar, (byte) 3);
        this.b1.add(djfVar2);
        djfVar.run();
        L.b(2131232874, ki6.M0(2131747222, null), new Runnable(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g16 g16Var = L;
                cof cofVar = this.b;
                cofVar.getClass();
                switch (b) {
                    case 0:
                        g16Var.v();
                        cofVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        g16Var.v();
                        cofVar.presentFragment(new sqf());
                        return;
                    case 2:
                        g16Var.v();
                        cofVar.presentFragment(new e61((byte) 1));
                        return;
                    default:
                        g16Var.v();
                        cof.X0(cofVar.getParentActivity(), cofVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232867, ki6.M0(2131742522, null), new Runnable(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g16 g16Var = L;
                cof cofVar = this.b;
                cofVar.getClass();
                switch (b) {
                    case 0:
                        g16Var.v();
                        cofVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        g16Var.v();
                        cofVar.presentFragment(new sqf());
                        return;
                    case 2:
                        g16Var.v();
                        cofVar.presentFragment(new e61((byte) 1));
                        return;
                    default:
                        g16Var.v();
                        cof.X0(cofVar.getParentActivity(), cofVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232847, ki6.M0(2131742599, null), new Runnable(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g16 g16Var = L;
                cof cofVar = this.b;
                cofVar.getClass();
                switch (b) {
                    case 0:
                        g16Var.v();
                        cofVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        g16Var.v();
                        cofVar.presentFragment(new sqf());
                        return;
                    case 2:
                        g16Var.v();
                        cofVar.presentFragment(new e61((byte) 1));
                        return;
                    default:
                        g16Var.v();
                        cof.X0(cofVar.getParentActivity(), cofVar.getResourceProvider());
                        return;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        L.b(2131232860, ki6.M0(2131742306, null), new Runnable(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                g16 g16Var = L;
                cof cofVar = this.b;
                cofVar.getClass();
                switch (b) {
                    case 0:
                        g16Var.v();
                        cofVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        g16Var.v();
                        cofVar.presentFragment(new sqf());
                        return;
                    case 2:
                        g16Var.v();
                        cofVar.presentFragment(new e61((byte) 1));
                        return;
                    default:
                        g16Var.v();
                        cof.X0(cofVar.getParentActivity(), cofVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        vta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(nm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                mta mtaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                vta menuOverlay = mtaVar.getMenuOverlay();
                if (menuOverlay != null && ttaVar.getParent() == mtaVar.d) {
                    menuOverlay.h(mtaVar, ttaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new sy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final cof b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            djf djfVar3 = djfVar2;
                            cof cofVar = this.b;
                            switch (b) {
                                case 0:
                                    cofVar.b1.remove(djfVar3);
                                    return;
                                default:
                                    cofVar.b1.remove(djfVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                djf djfVar3 = djfVar2;
                cof cofVar = this.b;
                switch (b) {
                    case 0:
                        cofVar.b1.remove(djfVar3);
                        return;
                    default:
                        cofVar.b1.remove(djfVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        e21.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = za5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = z1d.walletStakingActionWithdraw;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cof.J0():void");
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        v61 v61Var = this.N0;
        if (v61Var.U) {
            return;
        }
        v61Var.setLoading(true);
        F.H0(new rb1((Object) F, (Object) new jl9(this, F, (byte) 29), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, g16 g16Var, LinearLayout linearLayout, uxb uxbVar) {
        String str2;
        float f;
        if (uxbVar == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(uxbVar.currency);
        if (!TextUtils.isEmpty(uxbVar.translatedTitle)) {
            str2 = uxbVar.translatedTitle;
        } else {
            str2 = uxbVar.title;
        }
        a8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, uxbVar.currency);
        TextView textView = a8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, nm.M(f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new k35(cVar, uxbVar, g16Var, (byte) 26));
        linearLayout.addView(a8Var, nqh.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, g16 g16Var) {
        uxb uxbVar;
        cof cofVar;
        ArrayList<uxb> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        ued f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                kp4 kp4Var = new kp4(getParentActivity(), getResourceProvider());
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(31);
                linearLayout2.addView(kp4Var, nqh.o(200, -2));
            }
            return;
        }
        p63 p63Var = cVar2.h;
        p63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        ued f2 = p63Var.f();
        uxb uxbVar2 = null;
        if (f2 != null && (arrayList = f2.rates) != null) {
            int size = arrayList.size();
            uxbVar = null;
            int i2 = 0;
            while (i2 < size) {
                uxb uxbVar3 = arrayList.get(i2);
                i2++;
                uxb uxbVar4 = uxbVar3;
                if (uxbVar4 != null) {
                    if (TextUtils.equals(uxbVar4.currency, "USD")) {
                        uxbVar2 = uxbVar4;
                    } else if (TextUtils.equals(uxbVar4.currency, "EUR")) {
                        uxbVar = uxbVar4;
                    }
                }
            }
        } else {
            uxbVar = null;
        }
        if (uxbVar2 == null) {
            uxbVar2 = p63.e();
        }
        arrayList2.add(uxbVar2);
        if (uxbVar != null) {
            arrayList2.add(uxbVar);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(p63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    p63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            p63.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            p63.a(linkedHashSet, (String) gj7.w1(p63Var.a).r4.f0.g);
            p63.c(linkedHashSet, ki6.D0().y);
            p63.c(linkedHashSet, ki6.D0().z);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<uxb> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            uxb uxbVar5 = arrayList3.get(i3);
                            i3++;
                            uxb uxbVar6 = uxbVar5;
                            if (uxbVar6 != null && TextUtils.equals(uxbVar6.currency, str)) {
                                arrayList2.add(uxbVar6);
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
            uxb uxbVar7 = (uxb) arrayList2.get(i4);
            if (uxbVar7 != null && hashSet.add(uxbVar7.currency)) {
                N0(g, cVar2, g16Var, linearLayout2, uxbVar7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            cofVar = this;
            linearLayout2.addView(new j8(getParentActivity(), cofVar.resourceProvider), nqh.o(-1, 8));
        } else {
            cofVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            uxb uxbVar8 = f.rates.get(i5);
            if (uxbVar8 != null && !hashSet.contains(uxbVar8.currency)) {
                cofVar.N0(g, cVar, g16Var, linearLayout2, uxbVar8);
            }
            i5++;
            cofVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            gj7.w1(i).e2().a(z1, null, new fs0(i, new omf(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new zc6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
        } else {
            nm.h3(new kmf(this, (byte) 18));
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
        wie resourceProvider = getResourceProvider();
        Pattern pattern = f7f.a;
        a7f a7fVar = new a7f(parentActivity, str, resourceProvider, true, i);
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.username = str;
        tLMethod.collectible = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new b95(a7fVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        t4f t4fVar = this.C0[0];
        if (t4fVar != null && t4fVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && t4fVar.i3.M0() >= t4fVar.j3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence T0(int i) {
        vo voVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                voVar = this.E0;
                f = 100.0f;
            } else {
                voVar = this.F0;
                f = 50.0f;
            }
            th6 th6Var = new th6(nm.M(f), voVar);
            th6Var.a(aje.q1(0.45f, -1), aje.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(th6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (za5.e(this.currentAccount).j()) {
            du2.v(null, 2131742373, u41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new dsf(z));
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
            c3b c3bVar = new c3b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            c3bVar.g3 = nftitem;
            if (this.s0 != null) {
                c3bVar.h3 = new knf(this, tL_starGiftUnique, nftitem);
                c3bVar.i3 = new lnf(this, nftitem);
            }
            c3bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(c3bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        wie resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = f7f.l(b6f.w0, nftitem);
            if (l != null) {
                int i6 = b6f.w0;
                a7f a7fVar = new a7f(parentActivity, l, resourceProvider, false, i6);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = l;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new b95(a7fVar, (byte) 2));
                return;
            }
            int i7 = aje.U6;
            int u0 = aje.u0(i7, resourceProvider);
            int i8 = aje.A6;
            aje.u0(i8, resourceProvider);
            dz0 dz0Var = new dz0(1, resourceProvider, (Context) parentActivity, false);
            dz0Var.d0 = i7;
            dz0Var.p0(u0);
            dz0Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(nm.M(12.0f), nm.M(28.0f), nm.M(12.0f), nm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            cg0 cg0Var = new cg0(parentActivity);
            cg0Var.setRoundRadius(nm.M(12.0f));
            cg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232876).mutate();
            int i9 = aje.t6;
            cke.x(cg0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            yt5 c = jn2.c(nftitem, false);
            if (c != null) {
                cg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                cg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(cg0Var, nqh.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = ki6.M0(2131742619, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            rh4.w(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, nqh.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            cke.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, nqh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, nqh.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = nm.M(16.0f);
                int i12 = aje.X5;
                int u02 = aje.u0(i12, resourceProvider);
                int i13 = aje.c6;
                int u03 = aje.u0(i13, resourceProvider);
                wu9 h0 = aje.h0(M, M, M, M, u02, u03, u03);
                yje M2 = cke.M(i12);
                yje M3 = cke.M(i13);
                linearLayout3.setBackground(h0);
                cke.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742341;
                } else {
                    i2 = 2131742445;
                }
                String M0 = ki6.M0(i2, str2);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232889;
                } else {
                    i3 = 2131232880;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = aje.A6;
                cke.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, nqh.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                rh4.w(textView3, i14, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, nqh.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, nqh.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                f = f2;
                i10 = 17;
                str2 = null;
            }
            ArrayList<djd> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                nee neeVar = new nee(parentActivity, resourceProvider);
                int M4 = nm.M(10.0f);
                int i15 = aje.X5;
                ShapeDrawable Z = aje.Z(M4, aje.u0(i15, resourceProvider));
                yje M5 = cke.M(i15);
                neeVar.setBackground(Z);
                cke.j(neeVar, Z, M5, null, resourceProvider);
                ArrayList<djd> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    djd djdVar = arrayList2.get(i16);
                    i16++;
                    djd djdVar2 = djdVar;
                    neeVar.g(djdVar2.trait_type, djdVar2.value, null, null);
                }
                linearLayout.addView(neeVar, nqh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            v61 v61Var = new v61(resourceProvider, parentActivity, true);
            v61Var.setRoundRadius(24);
            v61Var.setText(ki6.M0(2131742505, null));
            linearLayout.addView(v61Var, nqh.o(-1, 48));
            dz0Var.Q = scrollView;
            dz0Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new lde(dz0Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new kye(parentActivity, (byte) 3));
            v61Var.setOnClickListener(new kye(dz0Var, (byte) 4));
            dz0Var.show();
            dz0Var.E(u0);
            nm.t3(dz0Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = y79.k(this, this.X0, new tb((byte) 14), new omf(this, (byte) 3), new kmf(this, (byte) 14));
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
                this.A0.n(false);
            }
            if (z2 && this.u0 != f) {
                this.q0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
                this.v0 = ofFloat;
                ofFloat.setDuration(250L);
                this.v0.setInterpolator(h63.h);
                this.v0.addUpdateListener(new nmf(this, (byte) 0));
                this.v0.addListener(new t7(this, f, (byte) 8));
                this.v0.start();
            } else {
                c1(f);
                this.A0.n(false);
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
        int round = Math.round(nm.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        hqf hqfVar = this.s0;
        if ((hqfVar == null || !hqfVar.t0) && super.canBeginSlide()) {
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
        xnf xnfVar = this.B0;
        if (xnfVar != null) {
            xnfVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        t4f[] t4fVarArr = this.C0;
        t4fVarArr[0] = null;
        t4fVarArr[1] = null;
        ja5 ja5Var = this.P0;
        if (ja5Var != null && !ja5Var.a.isEmpty()) {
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
        hqf hqfVar = this.s0;
        if (hqfVar != null) {
            hqfVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        ynf ynfVar = new ynf(this, context);
        ynfVar.addView(createView, nqh.c(-1.0f, -1));
        this.fragmentView = ynfVar;
        cke.h(aje.U6, getResourceProvider(), ynfVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        sta E = this.simpleActionBar.E();
        tta a = E.a(2, 2131232709);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cof cofVar = this.b;
                switch (b) {
                    case 0:
                        cofVar.a1();
                        return;
                    case 1:
                        cofVar.presentFragment(new q2f(6, null));
                        return;
                    case 2:
                        cofVar.K0();
                        return;
                    case 3:
                        cofVar.L0();
                        return;
                    default:
                        cofVar.M0();
                        return;
                }
            }
        });
        tta a2 = E.a(1, 2131231253);
        a2.setOnClickListener(new k35(this, context, a2, (byte) 27));
        ymf ymfVar = new ymf(this, context, (byte) 1);
        this.V = ymfVar;
        ymfVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(4.0f));
        mnf mnfVar = new mnf(this, context);
        this.W = mnfVar;
        mnfVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new kmf(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(ki6.M0(2131742308, null));
        this.X = t0(this.Y, new kmf(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new kmf(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new kmf(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new kmf(this, (byte) 2));
        this.f0 = new esf(context, getResourceProvider(), new kmf(this, (byte) 3), new kmf(this, (byte) 4));
        this.V.addView(this.W, nqh.c(-2.0f, -1));
        kd6 kd6Var = new kd6(context, null);
        this.i0 = kd6Var;
        this.k0 = false;
        kd6Var.setAlpha(0.0f);
        kd6 kd6Var2 = this.i0;
        int i = aje.t6;
        cke.X(kd6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(ki6.M0(2131742366, null), aje.Rc, this.resourceProvider, new qh1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, nqh.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        nnf nnfVar = new nnf(this, context, (byte) 0);
        this.j0 = nnfVar;
        nnfVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = aje.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = aje.c6;
        wu9 X = aje.X(themedColor, aje.s(themedColor2, getThemedColor(i3)), 16, 16);
        yje M = cke.M(i2);
        yje p = cke.p(i2, i3);
        wie resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        cke.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, nqh.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = nm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232877);
        this.m0.addView(imageView, nqh.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        cke.X(textView5, aje.k7, this.resourceProvider);
        du2.q(16.0f, 1, 2131742466, textView5, null);
        this.m0.addView(textView5, nqh.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cof cofVar = this.b;
                switch (b) {
                    case 0:
                        cofVar.a1();
                        return;
                    case 1:
                        cofVar.presentFragment(new q2f(6, null));
                        return;
                    case 2:
                        cofVar.K0();
                        return;
                    case 3:
                        cofVar.L0();
                        return;
                    default:
                        cofVar.M0();
                        return;
                }
            }
        });
        cxh.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, nqh.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, nqh.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        i8a i8aVar = new i8a(this, context);
        this.I = i8aVar;
        i8aVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        pnf pnfVar = new pnf(this, context);
        this.e = pnfVar;
        pnfVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                cof cofVar = this.b;
                switch (b) {
                    case 0:
                        cofVar.a1();
                        return;
                    case 1:
                        cofVar.presentFragment(new q2f(6, null));
                        return;
                    case 2:
                        cofVar.K0();
                        return;
                    case 3:
                        cofVar.L0();
                        return;
                    default:
                        cofVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        nnf nnfVar2 = new nnf(this, context, (byte) 1);
        this.f = nnfVar2;
        nnfVar2.setImportantForAccessibility(2);
        qnf qnfVar = new qnf(this, context);
        this.n = qnfVar;
        qnfVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, nqh.c(-2.0f, -1));
        ynfVar.addView(this.n, nqh.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(n6f.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        oje ojeVar = new oje((byte) 23, context, this);
        this.K0 = ojeVar;
        ojeVar.setOrientation(0);
        this.K0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        v61 v61Var = new v61(this.resourceProvider, context, true);
        v61Var.setRoundRadius(24);
        this.M0 = v61Var;
        v61Var.setText(ki6.M0(2131742648, null));
        this.K0.addView(this.M0, nqh.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                cof cofVar = this.b;
                switch (b) {
                    case 0:
                        cofVar.a1();
                        return;
                    case 1:
                        cofVar.presentFragment(new q2f(6, null));
                        return;
                    case 2:
                        cofVar.K0();
                        return;
                    case 3:
                        cofVar.L0();
                        return;
                    default:
                        cofVar.M0();
                        return;
                }
            }
        });
        v61 v61Var2 = new v61(this.resourceProvider, context, true);
        v61Var2.setRoundRadius(24);
        this.N0 = v61Var2;
        v61Var2.setText(ki6.M0(2131742444, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final cof b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                cof cofVar = this.b;
                switch (b) {
                    case 0:
                        cofVar.a1();
                        return;
                    case 1:
                        cofVar.presentFragment(new q2f(6, null));
                        return;
                    case 2:
                        cofVar.K0();
                        return;
                    case 3:
                        cofVar.L0();
                        return;
                    default:
                        cofVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, nqh.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        hqf hqfVar2 = new hqf(this, this.e, new cj9(this, ynfVar, (byte) 15), null);
        this.s0 = hqfVar2;
        ynfVar.addView(hqfVar2, nqh.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new ymf(this, context, (byte) 0);
        ms1 ms1Var = new ms1(this, context, this.resourceProvider, (byte) 11);
        this.A0 = ms1Var;
        ms1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new ap0((byte) 12, context, this));
        this.glassEngine.c(this.A0);
        sff l = this.A0.l(-2, true);
        this.p0 = l;
        l.i(i, aje.A6, i, i3, i2);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        nn0 m = ksg.m(this.resourceProvider);
        sff sffVar = this.p0;
        in0 c = baseSimpleGlass.c.c(sffVar, null, false);
        c.q(m);
        c.s(nm.M(20.0f));
        sffVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(nm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        xqf xqfVar = new xqf(context, this.p0, this.resourceProvider, new omf(this, (byte) 0), new omf(this, (byte) 1), new omf(this, (byte) 2));
        this.r0 = xqfVar;
        xqfVar.setClipChildren(false);
        xqf xqfVar2 = this.r0;
        in0 c2 = baseSimpleGlass.c.c(xqfVar2, null, false);
        c2.q(m);
        c2.s(nm.M(20.0f));
        xqfVar2.y = c2;
        xqfVar2.invalidate();
        this.q0.addView(this.r0, nqh.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        hqf hqfVar3 = this.s0;
        if (hqfVar3 != null) {
            childCount = viewGroup.indexOfChild(hqfVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, nqh.e(-1, 40, 48));
        b1(this.o0);
        ja5 ja5Var2 = this.P0;
        if (ja5Var2 != null) {
            this.s0.a0(ja5Var2);
        }
        this.a.l(new hsa(this, (byte) 22));
        o4f o4fVar = this.a.j3;
        o4fVar.r = false;
        o4fVar.O(false);
        xnf xnfVar2 = new xnf(this);
        this.B0 = xnfVar2;
        xnfVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new kmf(this, (byte) 15));
        this.a.post(new kmf(this, (byte) 16));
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
        xa xaVar;
        o4f o4fVar;
        if (i2 == this.currentAccount) {
            if (i == yv7.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == yv7.E3) {
                x1();
            } else if (i == yv7.k4) {
                v1();
            } else if (i == yv7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof p3d) {
                        this.d1 = true;
                        this.e1 = ((p3d) obj).has_password;
                        xa xaVar2 = this.a;
                        if (xaVar2 != null && (o4fVar = xaVar2.j3) != null) {
                            o4fVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod(), new lc((byte) 0), new o7b(this, (byte) 15));
            } else if (i == yv7.j4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.O0;
                if (obj2 == bVar && (xaVar = this.a) != null && xaVar.j3 != null) {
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
        TL_wallet.walletStakingInfo d = za5.e(this.currentAccount).d();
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
            xqf xqfVar = this.r0;
            if (xqfVar != null) {
                xqfVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, h63.h);
                    return;
                }
                return;
            }
            this.a.I0();
            q0(true);
            kmf kmfVar = this.W0;
            nm.r(kmfVar);
            if (j > 0) {
                nm.i3(kmfVar, j + 260);
            }
        }
    }

    public final void g1(g16 g16Var, View view) {
        vta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(nm.M(20.0f));
            zta ztaVar = this.g1;
            if (ztaVar == null || ztaVar.H != simpleMenuOverlay) {
                ztaVar = new zta(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new wh0(this, (byte) 7));
                ztaVar.J = nm.O(3.33f);
                ztaVar.K = nm.M(4.0f);
                ztaVar.L = nm.M(11.0f);
                this.g1 = ztaVar;
            }
            vta vtaVar = ztaVar.H;
            if (!vtaVar.L) {
                if (vtaVar.g(ztaVar)) {
                    vtaVar.a(false);
                }
                ztaVar.M = view;
                if (!ztaVar.f) {
                    ztaVar.e = view;
                }
                ViewGroup viewGroup = g16Var.H;
                viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), Integer.MIN_VALUE), 0);
                int M = nm.M(6.0f) + viewGroup.getMeasuredHeight();
                vtaVar.c(((View) vtaVar.getParent()).getHeight());
                vtaVar.b(view);
                float[] fArr = vtaVar.t0;
                boolean z = true;
                float height = vtaVar.r0 - (fArr[1] + view.getHeight());
                float f = fArr[1] - vtaVar.q0;
                if (height >= M || f <= height) {
                    z = false;
                }
                ztaVar.N = z;
                g16Var.G0 = vtaVar;
                g16Var.H0 = ztaVar;
                g16Var.c0();
            }
            View view2 = this.fragmentView;
            if (view2 instanceof ynf) {
                ynf ynfVar = (ynf) view2;
                ynfVar.Q();
                ynfVar.c0 = g16Var;
                ynfVar.d0 = false;
                return;
            }
            return;
        }
        g16Var.c0();
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(d3f.m(this.V));
        this.h = arrayList.size();
        nnf nnfVar = this.f;
        d3f d3fVar = new d3f(-4);
        d3fVar.c = nnfVar;
        d3fVar.A = -1;
        d3fVar.e = true;
        arrayList.add(d3fVar);
        arrayList.add(d3f.m(this.K0));
        if (this.f0 != null && e1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            za5 e = za5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(d3f.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = ki6.M0(2131742441, null);
            String M02 = ki6.M0(2131742440, null);
            int i = tnf.b;
            d3f M = d3f.M(tnf.class);
            M.k = 2131232870;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = ki6.M0(2131742510, null);
            String M04 = ki6.M0(2131742509, null);
            d3f M2 = d3f.M(tnf.class);
            M2.k = 2131232868;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = ki6.M0(2131742626, null);
            String M06 = ki6.M0(2131742625, null);
            d3f M3 = d3f.M(tnf.class);
            M3.k = 2131232872;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(d3f.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(d3f.k(this.l0));
            }
            arrayList.add(d3f.r(this.w0, true));
        }
        kd6 kd6Var = this.i0;
        if (kd6Var != null) {
            this.k0 = false;
            kd6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void h1() {
        this.Q0 = false;
        xqf xqfVar = this.r0;
        if (xqfVar != null) {
            xqfVar.b(false);
        }
        this.n0 = 0;
        ms1 ms1Var = this.A0;
        if (ms1Var != null) {
            ms1Var.setPosition(0);
        }
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131742363, null);
    }

    public final void i1() {
        this.s = false;
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        pnf pnfVar = this.e;
        if (pnfVar != null) {
            pnfVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        ja5 ja5Var;
        Object obj = d3fVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
        } else if (d3fVar.d == -10001 && (ja5Var = this.P0) != null) {
            ja5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) d3fVar.H, null, null, null, null, getResourceProvider());
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        hqf hqfVar;
        if ((view instanceof upf) && (hqfVar = this.s0) != null) {
            hqfVar.T((upf) view);
            return true;
        }
        if (view instanceof jn2) {
            Object obj = d3fVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = f7f.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String q = ss6.q(gj7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                g16 K = g16.K(this, view);
                K.b(2131232237, ki6.M0(2131750432, null), new Runnable(this) {
                    public final cof b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = l;
                        cof cofVar = this.b;
                        switch (b) {
                            case 0:
                                cofVar.R0(str);
                                return;
                            case 1:
                                nm.g(str);
                                u41.b0(cofVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = cofVar.getParentActivity();
                                wie resourceProvider = cofVar.getResourceProvider();
                                String str2 = l;
                                cofVar.showDialog(new rma(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232218, ki6.M0(2131751685, null), new Runnable(this) {
                    public final cof b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = q;
                        cof cofVar = this.b;
                        switch (b) {
                            case 0:
                                cofVar.R0(str);
                                return;
                            case 1:
                                nm.g(str);
                                u41.b0(cofVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = cofVar.getParentActivity();
                                wie resourceProvider = cofVar.getResourceProvider();
                                String str2 = q;
                                cofVar.showDialog(new rma(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232378, ki6.M0(2131745015, null), new Runnable(this) {
                    public final cof b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = q;
                        cof cofVar = this.b;
                        switch (b) {
                            case 0:
                                cofVar.R0(str);
                                return;
                            case 1:
                                nm.g(str);
                                u41.b0(cofVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = cofVar.getParentActivity();
                                wie resourceProvider = cofVar.getResourceProvider();
                                String str2 = q;
                                cofVar.showDialog(new rma(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131231919, ki6.M0(2131742341, null), new qkf(this, nftitem, (byte) 9), false);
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
        v61 v61Var = this.N0;
        if (F.R() && F.e()) {
            z = true;
        } else {
            z = false;
        }
        v61Var.setEnabled(z);
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        za5.e(this.currentAccount).k(false);
        v1();
        ja5 ja5Var = this.P0;
        if (ja5Var != null && !ja5Var.h && !ja5Var.i && ja5Var.m == null) {
            ja5Var.f();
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
            pnf pnfVar = this.e;
            i8a i8aVar = this.I;
            Matrix matrix = this.L;
            if (pnfVar.g(i8aVar, matrix)) {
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
                i8a i8aVar2 = this.I;
                int[] iArr = this.S;
                i8aVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = mq1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float V1 = nm.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = V1;
                    int i6 = i5 + 1;
                    fArr3[i6] = nm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                pnf pnfVar2 = this.e;
                Matrix matrix4 = pnfVar2.c;
                Matrix matrix5 = pnfVar2.e;
                Matrix matrix6 = pnfVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!pnfVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        pnfVar2.n = true;
                        pnfVar2.R.invalidate();
                    }
                }
                float V12 = nm.V1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(V12);
                this.F0.setScaleY(V12);
            }
        }
    }

    public final void m1() {
        i8a i8aVar;
        float i;
        boolean z;
        float f;
        float f2;
        pnf pnfVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        pnf pnfVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (i8aVar = this.I) != null && this.simpleActionBar != null) {
            i8aVar.bringToFront();
            View m = this.a.i3.m(this.h);
            xa xaVar = this.a;
            if (m == null) {
                if (xaVar.i3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((xaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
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
            float M = nm.M(f);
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
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + nm.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float V1 = nm.V1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(pnfVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(V1);
            this.e.setScaleY(V1);
            this.e.setAlpha(1.0f - Utilities.l(nm.B1(i, 0.75f, 1.0f)));
            pnf pnfVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            pnfVar3.setVisibility(i2);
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
                float M2 = nm.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = ss6.d(0.9f - f5, this.e.getHeight(), 2.0f, f7);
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
                        nm.r(this.W0);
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
                    width = nm.V1(width, width2, l);
                    f7 = nm.V1(f7, y, l);
                    f5 = nm.V1(f5, 1.0f, l);
                    f4 = nm.V1(f4, 1.0f, l);
                }
                this.e.setPivotX(pnfVar2.getWidth() * 0.5f);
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
                nm.F2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    l1();
                } else {
                    pnf pnfVar4 = this.e;
                    pnfVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = pnfVar4.Q;
                    nm.F2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    lof lofVar = pnfVar4.S;
                    lofVar.setScaleX(1.0f);
                    lofVar.setScaleY(1.0f);
                    pnfVar4.I.addView(linearLayout2, pnfVar4.U);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-nm.M(8.0f)));
            }
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(aje.A6);
        this.E0.setTextColor(nm.f2(f, -1, themedColor));
        vo voVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = ro2.f(fArr[8], vpf.q(-7868417, 0, fArr), vpf.q(-7868417, 3, fArr));
        }
        voVar.setTextColor(nm.f2(f, i, ro2.p(themedColor, 143)));
        mof mofVar = this.G0;
        if (mofVar != null) {
            mofVar.y = nm.f2(f, -1, getThemedColor(aje.xi));
        }
        snf snfVar = this.H0;
        if (snfVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = ro2.f(fArr2[8], vpf.q(-9577217, 0, fArr2), vpf.q(-9577217, 3, fArr2));
            }
            snfVar.a = ro2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        boolean z;
        float f;
        float f2;
        if (this.M0 != null && this.N0 != null) {
            float f3 = vpf.k(getThemedColor(aje.U6))[0];
            if (f3 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int c = vpf.c(getThemedColor(aje.xi), fArr);
            if (z) {
                f2 = f3 + 0.25f;
                f = 1.0f;
            } else {
                f = f3 - 0.2f;
                f2 = 0.0f;
            }
            float[] k = vpf.k(c);
            float f4 = k[0];
            int i = -16777216;
            if (f4 < f2 || f4 > f) {
                c = (c & (-16777216)) | (vpf.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
            }
            if (c != this.Z0) {
                this.Z0 = c;
                if (ro2.h(c) <= 0.550000011920929d) {
                    i = getThemedColor(aje.Bi);
                }
                v61[] v61VarArr = {this.M0, this.N0};
                for (int i2 = 0; i2 < 2; i2++) {
                    v61 v61Var = v61VarArr[i2];
                    v61Var.setColor(c);
                    v61Var.setTextColor(i);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        y79 y79Var = this.Y0;
        if (y79Var != null) {
            if (z) {
                y79Var.e();
            }
            return false;
        }
        xqf xqfVar = this.r0;
        if (xqfVar != null && xqfVar.H) {
            if (z) {
                xqfVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        xnf xnfVar = this.B0;
        if (xnfVar != null) {
            xnfVar.c();
        }
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.I0();
        }
        t4f z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (eof.k0.compareAndSet(false, true)) {
            eof.l0.postRunnable(new qh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, yv7.i4);
        getNotificationCenter().b(this, yv7.E3);
        getNotificationCenter().b(this, yv7.j4);
        getNotificationCenter().b(this, yv7.k4);
        getNotificationCenter().b(this, yv7.s0);
        c F = c.F(this.currentAccount);
        ja5 D = F.D();
        this.P0 = D;
        kmf kmfVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(kmfVar)) {
            arrayList.add(kmfVar);
        }
        k23 k23Var = this.f1;
        if (k23Var != null) {
            k23Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new k23(F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod(), new lc((byte) 0), new o7b(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        y79 y79Var = this.Y0;
        if (y79Var != null) {
            y79Var.g();
            nm.F2(this.Y0);
            this.Y0 = null;
        }
        nm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hqf hqfVar = this.s0;
        if (hqfVar != null) {
            hqfVar.p();
        }
        pnf pnfVar = this.e;
        if (pnfVar != null) {
            pnfVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        ja5 ja5Var = this.P0;
        if (ja5Var != null) {
            ja5Var.d.remove(this.R0);
        }
        i1();
        xnf xnfVar = this.B0;
        if (xnfVar != null) {
            xnfVar.b(null);
        }
        getNotificationCenter().n(this, yv7.i4);
        getNotificationCenter().n(this, yv7.E3);
        getNotificationCenter().n(this, yv7.j4);
        getNotificationCenter().n(this, yv7.k4);
        getNotificationCenter().n(this, yv7.s0);
        nm.r(this.h0);
        nm.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        k23 k23Var = this.f1;
        if (k23Var != null) {
            k23Var.run();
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
        kd6 kd6Var = this.i0;
        if (kd6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kd6Var.getLayoutParams();
            layoutParams.bottomMargin = nm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        y79 y79Var = this.Y0;
        if (y79Var != null) {
            y79Var.g();
            nm.F2(this.Y0);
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
            alertDialog$Builder.a.X = nm.X2(ki6.M0(2131746067, null));
            alertDialog$Builder.j(ki6.M0(2131746865, null), new lmf(this));
            alertDialog$Builder.g(ki6.M0(2131751695, null), null);
            int i2 = aje.F5;
            alertDialog$Builder.l(2131624137, 72, aje.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.post(new kmf(this, (byte) 15));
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
            pnf pnfVar = this.e;
            if (pnfVar != null && this.M0 != null && this.N0 != null) {
                o1(pnfVar.getStickerStyle());
            }
            kd6 kd6Var = this.i0;
            if (kd6Var != null) {
                kd6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            mnf mnfVar = this.W;
            if (mnfVar != null) {
                mnfVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null && mtaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(nm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, nqh.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        mta mtaVar2 = this.simpleActionBar;
        if (mtaVar2 != null) {
            mtaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(nm.M(20.0f));
        }
        getBaseSimpleGlass().p = new cd0(this, (byte) 13);
    }

    public final void p1() {
        xa xaVar = this.a;
        if (xaVar != null && this.e != null) {
            float b = xaVar.H2.b(1);
            float min = Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
        }
    }

    public final void q0(boolean z) {
        float f;
        long j;
        h63 h63Var;
        nm.r(this.W0);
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
            h63Var = new h63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            h63Var = new h63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(h63Var);
        this.V0.addUpdateListener(new nmf(this, (byte) 1));
        this.V0.addListener(new igf(this, (byte) 9));
        this.V0.start();
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        xa xaVar = this.a;
        t4f[] t4fVarArr = this.C0;
        if (xaVar != null && this.z0 != d1) {
            this.z0 = d1;
            xaVar.I0();
            for (t4f t4fVar : t4fVarArr) {
                if (t4fVar != null) {
                    t4fVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new kmf(this, (byte) 16));
        }
        if (!d1) {
            for (t4f t4fVar2 : t4fVarArr) {
                if (t4fVar2 != null) {
                    r1(t4fVar2, z);
                }
            }
            ymf ymfVar = this.w0;
            if (ymfVar != null) {
                ymfVar.post(new kmf(this, (byte) 8));
                this.w0.post(new kmf(this, (byte) 9));
            }
        }
    }

    public final void r0() {
        mta mtaVar;
        if (this.I != null && (mtaVar = this.simpleActionBar) != null && (mtaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                nm.F2(this.I);
                this.simpleActionBar.addView(this.I, nqh.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new kmf(this, (byte) 16));
        }
    }

    public final void s1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        t4f t4fVar = this.C0[i];
        if (t4fVar != null) {
            xa xaVar = this.a;
            if (xaVar != null) {
                i2 = xaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = nm.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            xa xaVar2 = this.a;
            if (xaVar2 != null) {
                i4 = xaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = nm.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (t4fVar.getPaddingTop() != i7 || t4fVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = t4fVar.canScrollVertically(-1);
                if (i == 1) {
                    t4fVar.setPadding(nm.M(9.0f), i7, nm.M(9.0f), i8);
                } else {
                    t4fVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    t4fVar.i3.g1(0, 0);
                }
            }
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(16.0f), nm.M(14.0f), nm.M(16.0f), nm.M(14.0f));
        int i = aje.c6;
        wu9 d0 = aje.d0(getThemedColor(i), 2, -1);
        yje M = cke.M(i);
        wie resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        cke.j(frameLayout, d0, null, M, resourceProvider);
        cke.X(textView, aje.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        cke.s(imageView, aje.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, nqh.e(-2, -2, 21));
        frameLayout.setOnClickListener(new jo3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        cxh.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, nqh.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        View view;
        boolean z;
        int i;
        ymf ymfVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (ymfVar = this.w0) != null) {
                this.y0 = D0;
                ymfVar.invalidate();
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
            mta mtaVar = this.simpleActionBar;
            if (mtaVar != null) {
                i2 = mtaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + nm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + nm.M(2.0f);
                float M = (nm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        xqf xqfVar = this.r0;
        if (xqfVar != null && this.A0 != null && xqfVar.x != 0.0f) {
            xqfVar.x = 0.0f;
            xqfVar.c.setVisibility(8);
            xqfVar.invalidate();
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
        xa xaVar;
        o4f o4fVar;
        long max;
        TL_wallet.walletStakingInfo d;
        esf esfVar;
        za5 e = za5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (esfVar = this.f0) != null) {
            esfVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            za5 e2 = za5.e(this.currentAccount);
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
                pnf pnfVar = this.e;
                pnfVar.getClass();
                mof mofVar = new mof(pnfVar);
                this.G0 = mofVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(mofVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) oof.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749175, null));
            snf snfVar = this.H0;
            snf snfVar2 = snfVar;
            if (snfVar == null) {
                ?? characterStyle = new CharacterStyle();
                characterStyle.a = -9577217;
                this.H0 = characterStyle;
                snfVar2 = characterStyle;
            }
            spannableStringBuilder.setSpan(snfVar2, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            vo voVar = this.F0;
            if (isEmpty) {
                voVar.setText(T0(1));
            } else {
                voVar.setText(s);
            }
            n1(this.I0);
            pnf pnfVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            pnfVar2.k(max, j);
        }
        x1();
        if (e1 != this.g0 && (xaVar = this.a) != null && (o4fVar = xaVar.j3) != null) {
            o4fVar.O(true);
        }
    }

    public final void w1() {
        za5 e;
        TL_wallet.walletStakingInfo d;
        CharSequence V;
        kmf kmfVar = this.h0;
        nm.r(kmfVar);
        if (this.e0 != null && (d = (e = za5.e(this.currentAccount)).d()) != null && d.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            so2 so2Var = new so2(2131231969, 0);
            so2Var.d = false;
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
            spannableStringBuilder.setSpan(new at4(aje.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int o = e.o();
            TextView textView = this.e0;
            if (o > 0) {
                V = ki6.V(null, null, 2131742376, spannableStringBuilder, za5.c(o));
            } else {
                V = ki6.V(null, null, 2131742375, spannableStringBuilder);
            }
            textView.setText(V);
            if (o > 0) {
                nm.i3(kmfVar, 1000L);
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
        mnf mnfVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(F.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        mnfVar.j(frameLayout, z2, z);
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
                na5 na5Var = (na5) obj;
                if (!na5Var.e) {
                    long j2 = na5Var.c;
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
        long j3 = o5b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(y0(2131742542, j3));
        }
        this.W.j(this.b0, z4, z);
        TL_wallet.walletStakingInfo d = za5.e(this.currentAccount).d();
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
        so2 so2Var = new so2(2131231969, 0);
        so2Var.d = false;
        spannableStringBuilder.setSpan(so2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new at4(aje.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ki6.V(null, null, i, spannableStringBuilder);
    }

    public final t4f z0() {
        View currentView;
        if (B0()) {
            ms1 ms1Var = this.A0;
            if (ms1Var == null) {
                currentView = null;
            } else {
                currentView = ms1Var.getCurrentView();
            }
            if (currentView instanceof t4f) {
                return (t4f) currentView;
            }
        }
        return null;
    }
}
