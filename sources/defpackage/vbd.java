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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class vbd extends msc implements r18 {
    public static Typeface g1;
    public jt1 A0;
    public rbd B0;
    public LinearLayout D0;
    public ko E0;
    public ko F0;
    public fcd G0;
    public View H;
    public mbd H0;
    public i8c I;
    public float I0;
    public boolean J;
    public float J0;
    public y6c K0;
    public float L0;
    public f71 M0;
    public f71 N0;
    public b O0;
    public kd5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public sad V;
    public ValueAnimator V0;
    public gbd W;
    public FrameLayout X;
    public g3b X0;
    public TextView Y;
    public jf9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public jbd e;
    public TextView e0;
    public boolean e1;
    public hbd f;
    public wfd f0;
    public k43 f1;
    public boolean g0;
    public int h;
    public mi6 i0;
    public hbd j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public kbd n;
    public boolean o0;
    public o3d p0;
    public FrameLayout q0;
    public int r;
    public ped r0;
    public boolean s;
    public zdd s0;
    public float u0;
    public ValueAnimator v0;
    public sad w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final x1b w = new x1b(this, (byte) 16);
    public final uy3 x = new uy3(this, (byte) 3);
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
    public final dad h0 = new dad(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final qsc[] C0 = new qsc[2];
    public final dad R0 = new dad(this, (byte) 6);
    public final dad W0 = new dad(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = g1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                bl.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                g1 = build;
                return build;
            }
            Typeface q1 = cm.q1("fonts/rmono.ttf");
            g1 = q1;
            return q1;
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

    public static void T0(Context context, int i, TL_wallet.walletTransaction wallettransaction, tvc tvcVar, rvc rvcVar, byte[] bArr, nj2 nj2Var, f6c f6cVar) {
        TL_wallet.nftItem nftitem;
        String str;
        dy7[] dy7VarArr;
        View[] viewArr;
        rvc rvcVar2;
        LinearLayout r0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                pcb pcbVar = new pcb(context, i, 0L, f6cVar, null);
                pcbVar.h3 = wallettransaction;
                k88 c = k88.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                pcbVar.Z1.setStatusPill(str);
                pcbVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                pcbVar.show();
                return;
            }
        }
        boolean z = true;
        dy7[] dy7VarArr2 = new dy7[1];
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
        if (tvcVar == null && nj2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232759).getPadding(rect);
            viewArr = viewArr2;
            ?? vadVar = new vad(context, f6cVar, arrayList, H, i, rect, viewArr);
            vadVar.setPosition(i2);
            dy7VarArr = dy7VarArr2;
            vadVar.setAdapter(new wad(arrayList, context, f6cVar, rect, i, dy7VarArr2));
            rvcVar2 = rvcVar;
            r0 = vadVar;
        } else {
            dy7VarArr = dy7VarArr2;
            viewArr = viewArr2;
            rvcVar2 = rvcVar;
            r0 = r0(context, i, wallettransaction, tvcVar, rvcVar, bArr, nj2Var, f6cVar, dy7VarArr, false);
        }
        dy7[] dy7VarArr3 = dy7VarArr;
        xad xadVar = new xad(context, r0, f6cVar, r0, viewArr, context);
        dy7VarArr3[0] = xadVar;
        if ((r0 instanceof p3d) && rvcVar2 != null) {
            xadVar.m(new gyc(rvcVar2, wallettransaction, (byte) 29));
        }
        dy7 dy7Var = dy7VarArr3[0];
        if (tvcVar == null) {
            z = false;
        }
        dy7Var.q0(z);
        dy7 dy7Var2 = dy7VarArr3[0];
        dy7Var2.U0 = false;
        dy7Var2.show();
    }

    public static void V0(Context context, f6c f6cVar) {
        jz0 i = le9.i(1, f6cVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cm.M(16.0f);
        int i2 = j6c.b5;
        Drawable Y = j6c.Y(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        frameLayout.setBackground(Y);
        m7c.j(frameLayout, Y, M2, null, f6cVar);
        frameLayout.setPadding(cm.M(36.0f), 0, cm.M(36.0f), cm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, zdf.c(-2.0f, -1));
        linearLayout.addView(new add(160, context, false), zdf.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131742612, null));
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cm.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(on6.M0(2131742611, null));
        int i3 = j6c.t6;
        m7c.X(m, i3, f6cVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(cm.M(1.0f), 1.0f);
        linearLayout.addView(m, zdf.t(-1, -2, 1, 0, 0, 0, 24));
        obd obdVar = new obd(context, f6cVar);
        obdVar.setPadding(cm.M(0.0f), cm.M(8.0f), cm.M(0.0f), cm.M(8.0f));
        obdVar.a(2131232869, on6.M0(2131742514, null), on6.M0(2131742513, null));
        linearLayout.addView(obdVar, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        obd obdVar2 = new obd(context, f6cVar);
        obdVar2.setPadding(cm.M(0.0f), cm.M(8.0f), cm.M(0.0f), cm.M(8.0f));
        obdVar2.a(2131232867, on6.M0(2131742583, null), on6.M0(2131742582, null));
        linearLayout.addView(obdVar2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        obd obdVar3 = new obd(context, f6cVar);
        obdVar3.setPadding(cm.M(0.0f), cm.M(8.0f), cm.M(0.0f), cm.M(8.0f));
        obdVar3.a(2131232871, on6.M0(2131742699, null), on6.M0(2131742698, null));
        linearLayout.addView(obdVar3, zdf.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        f71 f = cyb.f(24, f6cVar, context, true);
        f.setText(on6.M0(2131742616, null));
        linearLayout.addView(f, zdf.t(-1, 48, 1, 0, 0, 0, 0));
        nkf.b(f, 0.02f, 1.1f);
        mi6 mi6Var = new mi6(context, null);
        m7c.X(mi6Var, i3, f6cVar);
        mi6Var.setTextSize(1, 13.0f);
        mi6Var.setGravity(17);
        mi6Var.setText(g1(on6.M0(2131742439, null), j6c.Rc, f6cVar, new di1(context, (byte) 26)));
        linearLayout.addView(mi6Var, zdf.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        i.Q = frameLayout;
        jz0[] jz0VarArr = {i};
        jz0VarArr[0].m0(true);
        jz0VarArr[0].D();
        f.setOnClickListener(new g5(jz0VarArr, (byte) 8));
        jz0VarArr[0].show();
    }

    public static void W0(int i, f6c f6cVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            X0(context, i, y, true, null, f6cVar);
        }
    }

    public static void X0(Context context, final int i, String str, final boolean z, final yf8 yf8Var, final f6c f6cVar) {
        int i2;
        final jz0 jz0Var = new jz0(1, f6cVar, context, false);
        jz0Var.n0(-12207881);
        jz0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new ubd());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, zdf.f(-2.0f, -1, 55, cm.M(12.0f), cm.M(30.0f), cm.M(12.0f), cm.M(12.0f) + cm.n));
        tbd tbdVar = new tbd(context, str);
        if (!z) {
            tbdVar.b.setText(on6.M0(2131746106, null));
        }
        linearLayout.addView(tbdVar, zdf.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131742536, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(cm.M(1.0f), 1.0f);
        linearLayout.addView(textView, zdf.t(-1, -2, 1, 24, 0, 24, 20));
        final f71 f71Var = new f71(null, context, true);
        f71Var.setRoundRadius(24);
        f71Var.setColor(-1);
        f71Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new mq2(2131232847, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131742697, null));
        } else {
            mq2 mq2Var = new mq2(2131231969, 0);
            mq2Var.c(cm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) on6.M0(2131742512, null));
        }
        f71Var.setText(spannableStringBuilder);
        linearLayout.addView(f71Var, zdf.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (yf8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            f71Var.setVisibility(i2);
        }
        View l = nk4.l(context, 2131231277);
        l.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        l.setContentDescription(on6.M0(2131752000, null));
        nkf.a(l);
        frameLayout.addView(l, zdf.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        jz0Var.Q = frameLayout;
        jz0Var.w = true;
        jz0Var.w0 = false;
        jz0Var.x0 = false;
        jz0Var.E(-12207881);
        l.setOnClickListener(new mh(jz0Var, (byte) 7));
        tbdVar.f = new my2(str, (byte) 8);
        jz0Var.show();
        jz0Var.s0(-12207881);
        cm.r3(jz0Var, -12207881, false, null);
        cm.l3(jz0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && jz0Var.getWindow() != null) {
            jz0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        f71Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                jz0 jz0Var2 = jz0Var;
                if (!z2) {
                    jz0Var2.dismiss();
                    yf8Var.run();
                    return;
                }
                f71 f71Var2 = f71Var;
                if (f71Var2.U) {
                    return;
                }
                f71Var2.setLoading(true);
                kad kadVar = new kad(f71Var2, jz0Var2, f6cVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.E0(new xac(i3, kadVar, D, (byte) 5));
            }
        });
    }

    public static SpannableStringBuilder g1(String str, int i, f6c f6cVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new ni1(i, f6cVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void o1(qsc qscVar, boolean z) {
        boolean canScrollVertically = qscVar.canScrollVertically(-1);
        qscVar.k3.O(z);
        qscVar.e0();
        if (!canScrollVertically) {
            qscVar.j3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout r0(final android.content.Context r41, int r42, org.telegram.tgnet.tl.TL_wallet.walletTransaction r43, defpackage.tvc r44, defpackage.rvc r45, byte[] r46, defpackage.nj2 r47, final defpackage.f6c r48, defpackage.dy7[] r49, boolean r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbd.r0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, tvc, rvc, byte[], nj2, f6c, dy7[], boolean):android.widget.LinearLayout");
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

    public static CharSequence v0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return on6.M0(2131742406, null);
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

    public static SpannableStringBuilder w0(int i, long j, f6c f6cVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        mq2 mq2Var = new mq2(2131232858, 2);
        mq2Var.d = false;
        mq2Var.c(cm.M(16.0f));
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new bw4(j6c.t6, f6cVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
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

    public final boolean B0() {
        sad sadVar;
        if (!this.z0 && (sadVar = this.w0) != null && sadVar.isAttachedToWindow()) {
            ViewParent parent = this.w0.getParent();
            za zaVar = this.a;
            if (parent == zaVar.j3.m(zaVar.k3.H.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C0() {
        View m;
        za zaVar = this.a;
        if (zaVar != null && (m = zaVar.j3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        sad sadVar = this.w0;
        if (sadVar != null && this.a != null && (sadVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void G0(Context context, g3b g3bVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final y56 L = y56.L(this, view);
        L.d0(0.0f, -cm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        y56 M = L.M();
        M.b(2131231248, on6.M0(2131742709, null), new aq1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        u6d u6dVar = new u6d(this, linearLayout, D, L, (byte) 1);
        M.r(scrollView, zdf.o(-1, 350));
        L.b(2131232855, on6.M0(2131742664, null), new i4d(u6dVar, L, M, (byte) 3), false);
        c8 B = L.B();
        q83 q83Var = D.h;
        String i = q83Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131748461, null));
            spannableStringBuilder.setSpan(new xm6(cm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (q83Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final u6d u6dVar2 = new u6d(D, new boolean[]{z}, B, u6dVar, (byte) 2);
        this.b1.add(u6dVar2);
        u6dVar.run();
        L.b(2131232873, on6.M0(2131747263, null), new Runnable(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y56 y56Var = L;
                vbd vbdVar = this.b;
                vbdVar.getClass();
                switch (b) {
                    case 0:
                        y56Var.v();
                        vbdVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        y56Var.v();
                        vbdVar.presentFragment(new jed());
                        return;
                    case 2:
                        y56Var.v();
                        vbdVar.presentFragment(new msc());
                        return;
                    default:
                        y56Var.v();
                        vbd.V0(vbdVar.getParentActivity(), vbdVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232866, on6.M0(2131742595, null), new Runnable(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y56 y56Var = L;
                vbd vbdVar = this.b;
                vbdVar.getClass();
                switch (b) {
                    case 0:
                        y56Var.v();
                        vbdVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        y56Var.v();
                        vbdVar.presentFragment(new jed());
                        return;
                    case 2:
                        y56Var.v();
                        vbdVar.presentFragment(new msc());
                        return;
                    default:
                        y56Var.v();
                        vbd.V0(vbdVar.getParentActivity(), vbdVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232846, on6.M0(2131742672, null), new Runnable(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y56 y56Var = L;
                vbd vbdVar = this.b;
                vbdVar.getClass();
                switch (b) {
                    case 0:
                        y56Var.v();
                        vbdVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        y56Var.v();
                        vbdVar.presentFragment(new jed());
                        return;
                    case 2:
                        y56Var.v();
                        vbdVar.presentFragment(new msc());
                        return;
                    default:
                        y56Var.v();
                        vbd.V0(vbdVar.getParentActivity(), vbdVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232859, on6.M0(2131742379, null), new Runnable(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                y56 y56Var = L;
                vbd vbdVar = this.b;
                vbdVar.getClass();
                switch (b) {
                    case 0:
                        y56Var.v();
                        vbdVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        y56Var.v();
                        vbdVar.presentFragment(new jed());
                        return;
                    case 2:
                        y56Var.v();
                        vbdVar.presentFragment(new msc());
                        return;
                    default:
                        y56Var.v();
                        vbd.V0(vbdVar.getParentActivity(), vbdVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        i3b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(cm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                z2b z2bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                i3b menuOverlay = z2bVar.getMenuOverlay();
                if (menuOverlay != null && g3bVar.getParent() == z2bVar.d) {
                    menuOverlay.f(z2bVar, g3bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new yy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final vbd b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            u6d u6dVar3 = u6dVar2;
                            vbd vbdVar = this.b;
                            switch (b) {
                                case 0:
                                    vbdVar.b1.remove(u6dVar3);
                                    return;
                                default:
                                    vbdVar.b1.remove(u6dVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                u6d u6dVar3 = u6dVar2;
                vbd vbdVar = this.b;
                switch (b) {
                    case 0:
                        vbdVar.b1.remove(u6dVar3);
                        return;
                    default:
                        vbdVar.b1.remove(u6dVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        l21.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = ce5.c(this.currentAccount).b();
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
            T0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbd.J0():void");
    }

    public final void K0() {
        W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c D = c.D(this.currentAccount);
        f71 f71Var = this.N0;
        if (f71Var.U) {
            return;
        }
        f71Var.setLoading(true);
        D.E0(new gc1((Object) D, (Object) new tv9(this, D, (byte) 24), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, y56 y56Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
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
        textView.setPadding(0, 0, cm.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new i65(cVar, currencyrate, y56Var, (byte) 27));
        linearLayout.addView(c8Var, zdf.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, y56 y56Var) {
        TL_wallet.currencyRate currencyrate;
        vbd vbdVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                js4 js4Var = new js4(getParentActivity(), getResourceProvider());
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(31);
                linearLayout2.addView(js4Var, zdf.o(200, -2));
            }
            return;
        }
        q83 q83Var = cVar2.h;
        q83Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = q83Var.f();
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
            currencyrate2 = q83.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(q83Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    q83.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            q83.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            q83.a(linkedHashSet, ep7.s1(q83Var.a).q4.c0.f);
            q83.c(linkedHashSet, on6.D0().y);
            q83.c(linkedHashSet, on6.D0().z);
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
                N0(g, cVar2, y56Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            vbdVar = this;
            linearLayout2.addView(new l8(getParentActivity(), vbdVar.resourceProvider), zdf.o(-1, 8));
        } else {
            vbdVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                vbdVar.N0(g, cVar, y56Var, linearLayout2, currencyrate8);
            }
            i5++;
            vbdVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri v1 = v1(str);
        String w1 = w1(v1);
        if (w1 != null) {
            int i = this.currentAccount;
            ep7.s1(i).a2().a(w1, null, new is0(i, new had(this, (byte) 4), (byte) 7));
        } else if ((getParentActivity() instanceof LaunchActivity) && new bi6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(v1)) {
        } else {
            cm.f3(new dad(this, (byte) 17));
        }
    }

    public final void Q0() {
        b bVar;
        qsc qscVar = this.C0[0];
        if (qscVar != null && qscVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && qscVar.j3.M0() >= qscVar.k3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence R0(int i) {
        ko koVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                koVar = this.E0;
                f = 100.0f;
            } else {
                koVar = this.F0;
                f = 50.0f;
            }
            xm6 xm6Var = new xm6(cm.M(f), koVar);
            xm6Var.a(j6c.p1(0.45f, -1), j6c.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(xm6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void S0(boolean z) {
        if (ce5.c(this.currentAccount).f()) {
            xv2.v(null, 2131742446, d51.b0(this), 2131624012, 36);
        } else {
            presentFragment(new vfd(z));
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
            pcb pcbVar = new pcb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            pcbVar.e3 = nftitem;
            if (this.s0 != null) {
                pcbVar.f3 = new ebd(this, tL_starGiftUnique, nftitem);
                pcbVar.g3 = new fbd(this, nftitem);
            }
            pcbVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(pcbVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        f6c resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String j = bvc.j(nftitem);
            if (j != null) {
                int i6 = ztc.w0;
                TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = j;
                tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i6).sendRequest(tL_getCollectibleInfo, new xv0((Object) parentActivity, j, (Object) resourceProvider, (Object) null, (byte) 29));
                return;
            }
            int i7 = j6c.U6;
            int u0 = j6c.u0(i7, resourceProvider);
            int i8 = j6c.A6;
            j6c.u0(i8, resourceProvider);
            jz0 jz0Var = new jz0(1, resourceProvider, (Context) parentActivity, false);
            jz0Var.d0 = i7;
            jz0Var.n0(u0);
            jz0Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(cm.M(12.0f), cm.M(28.0f), cm.M(12.0f), cm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            xf0 xf0Var = new xf0(parentActivity);
            xf0Var.setRoundRadius(cm.M(12.0f));
            xf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232875).mutate();
            int i9 = j6c.t6;
            m7c.x(xf0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            qy5 c = ep2.c(nftitem, false);
            if (c != null) {
                xf0Var.m(c, "120_120", mutate, nftitem);
            } else {
                xf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(xf0Var, zdf.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = on6.M0(2131742692, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            nk4.w(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, zdf.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            m7c.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, zdf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, zdf.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = cm.M(16.0f);
                int i12 = j6c.X5;
                int u02 = j6c.u0(i12, resourceProvider);
                int i13 = j6c.c6;
                int u03 = j6c.u0(i13, resourceProvider);
                w2a g0 = j6c.g0(M, M, M, M, u02, u03, u03);
                i7c M2 = m7c.M(i12);
                i7c M3 = m7c.M(i13);
                linearLayout3.setBackground(g0);
                m7c.j(linearLayout3, g0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742414;
                } else {
                    i2 = 2131742518;
                }
                String M0 = on6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232888;
                } else {
                    i3 = 2131232879;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = j6c.A6;
                m7c.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, zdf.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                nk4.w(textView3, i14, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, zdf.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, zdf.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                i10 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                q1c q1cVar = new q1c(parentActivity, resourceProvider);
                int M4 = cm.M(10.0f);
                int i15 = j6c.X5;
                ShapeDrawable Y = j6c.Y(M4, j6c.u0(i15, resourceProvider));
                i7c M5 = m7c.M(i15);
                q1cVar.setBackground(Y);
                m7c.j(q1cVar, Y, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i16);
                    i16++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    q1cVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(q1cVar, zdf.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            f71 f71Var = new f71(resourceProvider, parentActivity, true);
            f71Var.setRoundRadius(24);
            f71Var.setText(on6.M0(2131742578, null));
            linearLayout.addView(f71Var, zdf.o(-1, 48));
            jz0Var.Q = scrollView;
            jz0Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new n0c(jz0Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new avc(parentActivity, (byte) 1));
            f71Var.setOnClickListener(new avc(jz0Var, (byte) 2));
            jz0Var.show();
            jz0Var.E(u0);
            cm.r3(jz0Var, u0, false, null);
        }
    }

    public final void Y0() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = jf9.k(this, this.X0, new vb((byte) 14), new had(this, (byte) 3), new dad(this, (byte) 14));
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
                this.A0.o(false);
            }
            if (z2 && this.u0 != f) {
                this.q0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
                this.v0 = ofFloat;
                ofFloat.setDuration(250L);
                this.v0.setInterpolator(i83.h);
                this.v0.addUpdateListener(new gad(this, (byte) 0));
                this.v0.addListener(new v7(this, f, (byte) 8));
                this.v0.start();
            } else {
                a1(f);
                this.A0.o(false);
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
        int round = Math.round(cm.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = ce5.c(this.currentAccount).b();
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

    @Override
    public final boolean canBeginSlide() {
        zdd zddVar = this.s0;
        if ((zddVar == null || !zddVar.t0) && super.canBeginSlide()) {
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
        rbd rbdVar = this.B0;
        if (rbdVar != null) {
            rbdVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        qsc[] qscVarArr = this.C0;
        qscVarArr[0] = null;
        qscVarArr[1] = null;
        kd5 kd5Var = this.P0;
        if (kd5Var != null && !kd5Var.a.isEmpty()) {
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
        zdd zddVar = this.s0;
        if (zddVar != null) {
            zddVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        to6 to6Var = new to6(this, context);
        to6Var.addView(createView, zdf.c(-1.0f, -1));
        this.fragmentView = to6Var;
        m7c.h(j6c.U6, getResourceProvider(), to6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        f3b C = this.simpleActionBar.C();
        g3b a = C.a(2, 2131232708);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vbd vbdVar = this.b;
                switch (b) {
                    case 0:
                        vbdVar.Y0();
                        return;
                    case 1:
                        vbdVar.presentFragment(new mqc(6, null));
                        return;
                    case 2:
                        vbdVar.K0();
                        return;
                    case 3:
                        vbdVar.L0();
                        return;
                    default:
                        vbdVar.M0();
                        return;
                }
            }
        });
        g3b a2 = C.a(1, 2131231252);
        a2.setOnClickListener(new i65(this, context, a2, (byte) 26));
        sad sadVar = new sad(this, context, (byte) 1);
        this.V = sadVar;
        sadVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(4.0f));
        gbd gbdVar = new gbd(this, context);
        this.W = gbdVar;
        gbdVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new dad(this, (byte) 18));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(on6.M0(2131742381, null));
        this.X = s0(this.Y, new dad(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = s0(textView2, new dad(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = s0(textView3, new dad(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = s0(textView4, new dad(this, (byte) 2));
        this.f0 = new wfd(context, getResourceProvider(), new dad(this, (byte) 3), new dad(this, (byte) 4));
        this.V.addView(this.W, zdf.c(-2.0f, -1));
        mi6 mi6Var = new mi6(context, null);
        this.i0 = mi6Var;
        this.k0 = false;
        mi6Var.setAlpha(0.0f);
        mi6 mi6Var2 = this.i0;
        int i = j6c.t6;
        m7c.X(mi6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(g1(on6.M0(2131742439, null), j6c.Rc, this.resourceProvider, new di1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, zdf.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        hbd hbdVar = new hbd(this, context, (byte) 0);
        this.j0 = hbdVar;
        hbdVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = j6c.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = j6c.c6;
        w2a W = j6c.W(themedColor, j6c.s(themedColor2, getThemedColor(i3)), 16, 16);
        i7c M = m7c.M(i2);
        i7c p = m7c.p(i2, i3);
        f6c resourceProvider = getResourceProvider();
        frameLayout.setBackground(W);
        m7c.j(frameLayout, W, M, p, resourceProvider);
        this.l0.addView(this.m0, zdf.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = cm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232876);
        this.m0.addView(imageView, zdf.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        m7c.X(textView5, j6c.k7, this.resourceProvider);
        xv2.q(16.0f, 1, 2131742539, textView5, null);
        this.m0.addView(textView5, zdf.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vbd vbdVar = this.b;
                switch (b) {
                    case 0:
                        vbdVar.Y0();
                        return;
                    case 1:
                        vbdVar.presentFragment(new mqc(6, null));
                        return;
                    case 2:
                        vbdVar.K0();
                        return;
                    case 3:
                        vbdVar.L0();
                        return;
                    default:
                        vbdVar.M0();
                        return;
                }
            }
        });
        nkf.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, zdf.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, zdf.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        i8c i8cVar = new i8c(this, context);
        this.I = i8cVar;
        i8cVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        jbd jbdVar = new jbd(this, context);
        this.e = jbdVar;
        jbdVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vbd vbdVar = this.b;
                switch (b) {
                    case 0:
                        vbdVar.Y0();
                        return;
                    case 1:
                        vbdVar.presentFragment(new mqc(6, null));
                        return;
                    case 2:
                        vbdVar.K0();
                        return;
                    case 3:
                        vbdVar.L0();
                        return;
                    default:
                        vbdVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        hbd hbdVar2 = new hbd(this, context, (byte) 1);
        this.f = hbdVar2;
        hbdVar2.setImportantForAccessibility(2);
        kbd kbdVar = new kbd(this, context);
        this.n = kbdVar;
        kbdVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, zdf.c(-2.0f, -1));
        to6Var.addView(this.n, zdf.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(muc.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        y6c y6cVar = new y6c((byte) 23, context, this);
        this.K0 = y6cVar;
        y6cVar.setOrientation(0);
        this.K0.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(12.0f));
        f71 f71Var = new f71(this.resourceProvider, context, true);
        f71Var.setRoundRadius(24);
        this.M0 = f71Var;
        f71Var.setText(on6.M0(2131742721, null));
        this.K0.addView(this.M0, zdf.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vbd vbdVar = this.b;
                switch (b) {
                    case 0:
                        vbdVar.Y0();
                        return;
                    case 1:
                        vbdVar.presentFragment(new mqc(6, null));
                        return;
                    case 2:
                        vbdVar.K0();
                        return;
                    case 3:
                        vbdVar.L0();
                        return;
                    default:
                        vbdVar.M0();
                        return;
                }
            }
        });
        f71 f71Var2 = new f71(this.resourceProvider, context, true);
        f71Var2.setRoundRadius(24);
        this.N0 = f71Var2;
        f71Var2.setText(on6.M0(2131742517, null));
        this.N0.setEnabled(c.D(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final vbd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vbd vbdVar = this.b;
                switch (b) {
                    case 0:
                        vbdVar.Y0();
                        return;
                    case 1:
                        vbdVar.presentFragment(new mqc(6, null));
                        return;
                    case 2:
                        vbdVar.K0();
                        return;
                    case 3:
                        vbdVar.L0();
                        return;
                    default:
                        vbdVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, zdf.m(1.0f, 0, 48, 4, 0, 0));
        l1(this.e.getStickerStyle());
        this.O0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        zdd zddVar2 = new zdd(this, this.e, new iga(this, to6Var, false, (byte) 11), null);
        this.s0 = zddVar2;
        to6Var.addView(zddVar2, zdf.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new sad(this, context, (byte) 0);
        jt1 jt1Var = new jt1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = jt1Var;
        jt1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new ap0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        o3d n = this.A0.n(-2, true);
        this.p0 = n;
        n.i(i, j6c.A6, i, i3, i2);
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        nn0 l = pfe.l(this.resourceProvider);
        o3d o3dVar = this.p0;
        hn0 c = baseSimpleGlass.c.c(o3dVar, null, false);
        c.q(l);
        c.s(cm.M(20.0f));
        o3dVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(cm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        ped pedVar = new ped(context, this.p0, this.resourceProvider, new had(this, (byte) 0), new had(this, (byte) 1), new had(this, (byte) 2));
        this.r0 = pedVar;
        pedVar.setClipChildren(false);
        ped pedVar2 = this.r0;
        hn0 c2 = baseSimpleGlass.c.c(pedVar2, null, false);
        c2.q(l);
        c2.s(cm.M(20.0f));
        pedVar2.y = c2;
        pedVar2.invalidate();
        this.q0.addView(this.r0, zdf.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        r1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        zdd zddVar3 = this.s0;
        if (zddVar3 != null) {
            childCount = viewGroup.indexOfChild(zddVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, zdf.e(-1, 40, 48));
        Z0(this.o0);
        kd5 kd5Var2 = this.P0;
        if (kd5Var2 != null) {
            this.s0.a0(kd5Var2);
        }
        this.a.l(new kgb(this, (byte) 14));
        ksc kscVar = this.a.k3;
        kscVar.r = false;
        kscVar.O(false);
        rbd rbdVar2 = new rbd(this);
        this.B0 = rbdVar2;
        rbdVar2.b(this.a);
        h1();
        this.O0.i();
        this.simpleActionBar.post(new dad(this, (byte) 15));
        this.a.post(new dad(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(long j) {
        if (this.a != null) {
            ped pedVar = this.r0;
            if (pedVar != null) {
                pedVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.j3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, i83.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            dad dadVar = this.W0;
            cm.r(dadVar);
            if (j > 0) {
                cm.g3(dadVar, j + 260);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        ksc kscVar;
        if (i2 == this.currentAccount) {
            if (i == v18.e4 && this.E0 != null) {
                h1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == v18.B3) {
                u1();
            } else if (i == v18.g4) {
                s1();
            } else if (i == v18.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (kscVar = zaVar2.k3) != null) {
                            kscVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new bhb(this, (byte) 14));
            } else if (i == v18.f4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.O0;
                if (obj2 == bVar && (zaVar = this.a) != null && zaVar.k3 != null) {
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
        ped pedVar = this.r0;
        if (pedVar != null) {
            pedVar.b(false);
        }
        this.n0 = 0;
        jt1 jt1Var = this.A0;
        if (jt1Var != null) {
            jt1Var.setPosition(0);
        }
    }

    public final void f1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        jbd jbdVar = this.e;
        if (jbdVar != null) {
            jbdVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        u1();
        arrayList.add(zqc.m(this.V));
        this.h = arrayList.size();
        hbd hbdVar = this.f;
        zqc zqcVar = new zqc(-4);
        zqcVar.c = hbdVar;
        zqcVar.A = -1;
        zqcVar.e = true;
        arrayList.add(zqcVar);
        arrayList.add(zqc.m(this.K0));
        if (this.f0 != null && c1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            ce5 c = ce5.c(this.currentAccount);
            this.f0.a(c.b(), D.A(), c.f());
            arrayList.add(zqc.m(this.f0));
        }
        boolean b1 = b1();
        this.z0 = b1;
        if (b1) {
            String M0 = on6.M0(2131742514, null);
            String M02 = on6.M0(2131742513, null);
            int i = nbd.b;
            zqc M = zqc.M(nbd.class);
            M.k = 2131232869;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = on6.M0(2131742583, null);
            String M04 = on6.M0(2131742582, null);
            zqc M2 = zqc.M(nbd.class);
            M2.k = 2131232867;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = on6.M0(2131742699, null);
            String M06 = on6.M0(2131742698, null);
            zqc M3 = zqc.M(nbd.class);
            M3.k = 2131232871;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(zqc.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && D.A() > 500000000) {
                arrayList.add(zqc.k(this.l0));
            }
            arrayList.add(zqc.r(this.w0, true));
        }
        mi6 mi6Var = this.i0;
        if (mi6Var != null) {
            this.k0 = false;
            mi6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131742436, null);
    }

    public final void h1() {
        boolean z;
        c D = c.D(this.currentAccount);
        u1();
        f71 f71Var = this.N0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        f71Var.setEnabled(z);
        if (!D.P()) {
            this.E0.setText(R0(0));
            this.F0.setText(R0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.c1 == null) {
            this.c1 = new SpannableString("G");
            jbd jbdVar = this.e;
            jbdVar.getClass();
            fcd fcdVar = new fcd(jbdVar);
            this.G0 = fcdVar;
            SpannableString spannableString = this.c1;
            spannableString.setSpan(fcdVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.c1);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) hcd.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) on6.M0(2131749218, null));
        mbd mbdVar = this.H0;
        mbd mbdVar2 = mbdVar;
        if (mbdVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.H0 = characterStyle;
            mbdVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(mbdVar2, length, spannableStringBuilder.length(), 33);
        this.E0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        ko koVar = this.F0;
        if (isEmpty) {
            koVar.setText(R0(1));
        } else {
            koVar.setText(q);
        }
        k1(this.I0);
        ce5.c(this.currentAccount).g(false);
        s1();
        kd5 kd5Var = this.P0;
        if (kd5Var != null && !kd5Var.h && !kd5Var.i && kd5Var.m == null) {
            kd5Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(u0(y.toUpperCase()));
        }
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        kd5 kd5Var;
        Object obj = zqcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            U0((TL_wallet.nftItem) obj);
        } else if (zqcVar.d == -10001 && (kd5Var = this.P0) != null) {
            kd5Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            T0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) zqcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void i1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.K;
        if (!rect.isEmpty() && this.H.isAttachedToWindow()) {
            jbd jbdVar = this.e;
            i8c i8cVar = this.I;
            Matrix matrix = this.L;
            if (jbdVar.g(i8cVar, matrix)) {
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
                i8c i8cVar2 = this.I;
                int[] iArr = this.S;
                i8cVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = fr1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float U1 = cm.U1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = U1;
                    int i6 = i5 + 1;
                    fArr3[i6] = cm.U1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                jbd jbdVar2 = this.e;
                Matrix matrix4 = jbdVar2.c;
                Matrix matrix5 = jbdVar2.e;
                Matrix matrix6 = jbdVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!jbdVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        jbdVar2.n = true;
                        jbdVar2.R.invalidate();
                    }
                }
                float U12 = cm.U1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(U12);
                this.F0.setScaleY(U12);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        zdd zddVar;
        if ((view instanceof mdd) && (zddVar = this.s0) != null) {
            zddVar.T((mdd) view);
            return true;
        }
        return false;
    }

    public final void j1() {
        i8c i8cVar;
        float i;
        boolean z;
        float f;
        float f2;
        jbd jbdVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        jbd jbdVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (i8cVar = this.I) != null && this.simpleActionBar != null) {
            i8cVar.bringToFront();
            View m = this.a.j3.m(this.h);
            za zaVar = this.a;
            if (m == null) {
                if (zaVar.j3.K0() > this.h) {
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
            float M = cm.M(f);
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
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + cm.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float U1 = cm.U1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(jbdVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(U1);
            this.e.setScaleY(U1);
            this.e.setAlpha(1.0f - Utilities.l(cm.A1(i, 0.75f, 1.0f)));
            jbd jbdVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            jbdVar3.setVisibility(i2);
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
                float M2 = cm.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = ny6.b(0.9f - f5, this.e.getHeight(), 2.0f, f7);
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
                        cm.r(this.W0);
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
                    width = cm.U1(width, width2, l);
                    f7 = cm.U1(f7, y, l);
                    f5 = cm.U1(f5, 1.0f, l);
                    f4 = cm.U1(f4, 1.0f, l);
                }
                this.e.setPivotX(jbdVar2.getWidth() * 0.5f);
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
                cm.E2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    i1();
                } else {
                    jbd jbdVar4 = this.e;
                    jbdVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = jbdVar4.Q;
                    cm.E2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    ecd ecdVar = jbdVar4.S;
                    ecdVar.setScaleX(1.0f);
                    ecdVar.setScaleY(1.0f);
                    jbdVar4.I.addView(linearLayout2, jbdVar4.U);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-cm.M(8.0f)));
            }
        }
    }

    public final void k1(float f) {
        int themedColor = getThemedColor(j6c.A6);
        this.E0.setTextColor(cm.e2(f, -1, themedColor));
        ko koVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = lq2.f(fArr[8], ndd.p(-7868417, 0, fArr), ndd.p(-7868417, 3, fArr));
        }
        koVar.setTextColor(cm.e2(f, i, lq2.o(themedColor, 143)));
        fcd fcdVar = this.G0;
        if (fcdVar != null) {
            fcdVar.y = cm.e2(f, -1, getThemedColor(j6c.xi));
        }
        mbd mbdVar = this.H0;
        if (mbdVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = lq2.f(fArr2[8], ndd.p(-9577217, 0, fArr2), ndd.p(-9577217, 3, fArr2));
            }
            mbdVar.a = lq2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void l1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.M0 != null && this.N0 != null) {
            float f2 = ndd.j(getThemedColor(j6c.U6))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(j6c.xi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = ndd.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = lq2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = ndd.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (ndd.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.Z0) {
                this.Z0 = themedColor;
                if (lq2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(j6c.Bi);
                }
                f71[] f71VarArr = {this.M0, this.N0};
                for (int i4 = 0; i4 < 2; i4++) {
                    f71 f71Var = f71VarArr[i4];
                    f71Var.setColor(themedColor);
                    f71Var.setTextColor(i3);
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
        qsc[] qscVarArr = this.C0;
        if (zaVar != null && this.z0 != b1) {
            this.z0 = b1;
            zaVar.I0();
            for (qsc qscVar : qscVarArr) {
                if (qscVar != null) {
                    qscVar.I0();
                }
            }
            this.a.k3.O(false);
            this.a.j3.g1(0, 0);
            this.a.post(new dad(this, (byte) 16));
        }
        if (!b1) {
            for (qsc qscVar2 : qscVarArr) {
                if (qscVar2 != null) {
                    o1(qscVar2, z);
                }
            }
            sad sadVar = this.w0;
            if (sadVar != null) {
                sadVar.post(new dad(this, (byte) 8));
                this.w0.post(new dad(this, (byte) 9));
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        jf9 jf9Var = this.Y0;
        if (jf9Var != null) {
            if (z) {
                jf9Var.e();
            }
            return false;
        }
        ped pedVar = this.r0;
        if (pedVar != null && pedVar.H) {
            if (z) {
                pedVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        rbd rbdVar = this.B0;
        if (rbdVar != null) {
            rbdVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        qsc y0 = y0();
        if (y0 != null) {
            y0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (xbd.k0.compareAndSet(false, true)) {
            xbd.l0.postRunnable(new di1(context, (byte) 27));
        }
        getNotificationCenter().b(this, v18.e4);
        getNotificationCenter().b(this, v18.B3);
        getNotificationCenter().b(this, v18.f4);
        getNotificationCenter().b(this, v18.g4);
        getNotificationCenter().b(this, v18.s0);
        c D = c.D(this.currentAccount);
        kd5 B = D.B();
        this.P0 = B;
        dad dadVar = this.R0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(dadVar)) {
            arrayList.add(dadVar);
        }
        k43 k43Var = this.f1;
        if (k43Var != null) {
            k43Var.run();
        }
        int i = D.G;
        D.G = i + 1;
        HashSet hashSet = D.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.f1 = new k43(D, i, (byte) 14);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new bhb(this, (byte) 14));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        jf9 jf9Var = this.Y0;
        if (jf9Var != null) {
            jf9Var.g();
            cm.E2(this.Y0);
            this.Y0 = null;
        }
        cm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zdd zddVar = this.s0;
        if (zddVar != null) {
            zddVar.p();
        }
        jbd jbdVar = this.e;
        if (jbdVar != null) {
            jbdVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        kd5 kd5Var = this.P0;
        if (kd5Var != null) {
            kd5Var.d.remove(this.R0);
        }
        f1();
        rbd rbdVar = this.B0;
        if (rbdVar != null) {
            rbdVar.b(null);
        }
        getNotificationCenter().n(this, v18.e4);
        getNotificationCenter().n(this, v18.B3);
        getNotificationCenter().n(this, v18.f4);
        getNotificationCenter().n(this, v18.g4);
        getNotificationCenter().n(this, v18.s0);
        cm.r(this.h0);
        cm.E2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        k43 k43Var = this.f1;
        if (k43Var != null) {
            k43Var.run();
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
        mi6 mi6Var = this.i0;
        if (mi6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mi6Var.getLayoutParams();
            layoutParams.bottomMargin = cm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        jf9 jf9Var = this.Y0;
        if (jf9Var != null) {
            jf9Var.g();
            cm.E2(this.Y0);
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
            alertDialog$Builder.a.X = cm.V2(on6.M0(2131746109, null));
            alertDialog$Builder.j(on6.M0(2131746906, null), new ead(this));
            alertDialog$Builder.g(on6.M0(2131751731, null), null);
            int i2 = j6c.F5;
            alertDialog$Builder.l(2131624136, 72, j6c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.post(new dad(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.P0 != null && c.D(this.currentAccount).P()) {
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
            jbd jbdVar = this.e;
            if (jbdVar != null && this.M0 != null && this.N0 != null) {
                l1(jbdVar.getStickerStyle());
            }
            mi6 mi6Var = this.i0;
            if (mi6Var != null) {
                mi6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            gbd gbdVar = this.W;
            if (gbdVar != null) {
                gbdVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null && z2bVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(cm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, zdf.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        z2b z2bVar2 = this.simpleActionBar;
        if (z2bVar2 != null) {
            z2bVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(cm.M(20.0f));
        }
        getBaseSimpleGlass().p = new uc0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        float f;
        long j;
        i83 i83Var;
        cm.r(this.W0);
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
            i83Var = new i83(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            i83Var = new i83(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(i83Var);
        this.V0.addUpdateListener(new gad(this, (byte) 1));
        this.V0.addListener(new n7d(this, (byte) 4));
        this.V0.start();
    }

    public final void p1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        qsc qscVar = this.C0[i];
        if (qscVar != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                i2 = zaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = cm.M(4.0f);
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
                i5 = cm.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (qscVar.getPaddingTop() != i7 || qscVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = qscVar.canScrollVertically(-1);
                if (i == 1) {
                    qscVar.setPadding(cm.M(9.0f), i7, cm.M(9.0f), i8);
                } else {
                    qscVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    qscVar.j3.g1(0, 0);
                }
            }
        }
    }

    public final void q0() {
        z2b z2bVar;
        if (this.I != null && (z2bVar = this.simpleActionBar) != null && (z2bVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                cm.E2(this.I);
                this.simpleActionBar.addView(this.I, zdf.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new dad(this, (byte) 16));
        }
    }

    public final void q1() {
        View view;
        boolean z;
        int i;
        sad sadVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (sadVar = this.w0) != null) {
                this.y0 = D0;
                sadVar.invalidate();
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
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar != null) {
                i2 = z2bVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + cm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + cm.M(2.0f);
                float M = (cm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        ped pedVar = this.r0;
        if (pedVar != null && this.A0 != null && pedVar.x != 0.0f) {
            pedVar.x = 0.0f;
            pedVar.c.setVisibility(8);
            pedVar.invalidate();
        }
    }

    public final FrameLayout s0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cm.M(16.0f), cm.M(14.0f), cm.M(16.0f), cm.M(14.0f));
        int i = j6c.c6;
        w2a c0 = j6c.c0(getThemedColor(i), 2, -1);
        i7c M = m7c.M(i);
        f6c resourceProvider = getResourceProvider();
        frameLayout.setBackground(c0);
        m7c.j(frameLayout, c0, null, M, resourceProvider);
        m7c.X(textView, j6c.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        m7c.s(imageView, j6c.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, zdf.e(-2, -2, 21));
        frameLayout.setOnClickListener(new lq3(runnable, (byte) 12));
        textView.setDuplicateParentStateEnabled(true);
        nkf.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, zdf.o(-1, -2));
        return frameLayout;
    }

    public final void s1() {
        za zaVar;
        ksc kscVar;
        wfd wfdVar;
        ce5 c = ce5.c(this.currentAccount);
        boolean c1 = c1();
        if (c1 && (wfdVar = this.f0) != null) {
            wfdVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        u1();
        if (c1 != this.g0 && (zaVar = this.a) != null && (kscVar = zaVar.k3) != null) {
            kscVar.O(true);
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
        ce5 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        dad dadVar = this.h0;
        cm.r(dadVar);
        if (this.e0 != null && (b = (c = ce5.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            mq2 mq2Var = new mq2(2131231968, 0);
            mq2Var.d = false;
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new bw4(j6c.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.e0;
            if (k > 0) {
                V = on6.V(null, null, 2131742449, spannableStringBuilder, ce5.a(k));
            } else {
                V = on6.V(null, null, 2131742448, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                cm.g3(dadVar, 1000L);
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
        c D = c.D(this.currentAccount);
        boolean z5 = false;
        if (this.W.isAttachedToWindow() && this.W.isLaidOut()) {
            z = true;
        } else {
            z = false;
        }
        gbd gbdVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        gbdVar.j(frameLayout, z2, z);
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
                od5 od5Var = (od5) obj;
                if (!od5Var.e) {
                    long j2 = od5Var.c;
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
            this.a0.setText(x0(2131742577, j));
        }
        this.W.j(this.Z, z3, z);
        long j3 = afb.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(x0(2131742615, j3));
        }
        this.W.j(this.b0, z4, z);
        TL_wallet.walletStakingInfo b = ce5.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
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

    public final CharSequence x0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        mq2 mq2Var = new mq2(2131231968, 0);
        mq2Var.d = false;
        spannableStringBuilder.setSpan(mq2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new bw4(j6c.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return on6.V(null, null, i, spannableStringBuilder);
    }

    public final qsc y0() {
        View currentView;
        if (B0()) {
            jt1 jt1Var = this.A0;
            if (jt1Var == null) {
                currentView = null;
            } else {
                currentView = jt1Var.getCurrentView();
            }
            if (currentView instanceof qsc) {
                return (qsc) currentView;
            }
        }
        return null;
    }
}
