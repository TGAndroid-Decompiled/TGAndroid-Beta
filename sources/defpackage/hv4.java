package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public abstract class hv4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, k0c k0cVar) {
        int i2;
        int i3;
        String str2;
        String x;
        String f;
        String str3;
        String str4;
        fh fhVar;
        int i4;
        String x2;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, k0cVar);
            return;
        }
        ry0 ry0Var = new ry0(1, k0cVar, (Context) activity, false);
        ry0Var.H(p0c.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i5 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i5, k0cVar));
        n1c M2 = r1c.M(i5);
        frameLayout.setBackground(I);
        r1c.j(frameLayout, I, M2, null, k0cVar);
        linearLayout.addView(frameLayout, n6f.t(80, 80, 1, 0, 16, 0, 16));
        ?? imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = 2131624031;
        } else {
            i2 = 78;
            i3 = 2131624030;
        }
        imageView.f(i3, i2, i2, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            imageView.setScaleX(0.86f);
            imageView.setScaleY(0.86f);
        } else {
            imageView.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView((View) imageView, n6f.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = moc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = wi6.a0(null, null, 2131750429, o40.j("@", str));
            String Q = wi6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                x2 = "";
            } else {
                x2 = ho4.x("(", e, ")");
            }
            str3 = wi6.a0(null, null, 2131750437, Q, e2, x2);
            f = j47.o(pk7.u1(znc.t0).P2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            mh8 g = mh8.g();
            String a02 = wi6.a0(null, null, 2131750467, g.f("+" + str));
            String Q2 = wi6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                x = "";
            } else {
                x = ho4.x("(", e, ")");
            }
            String a03 = wi6.a0(null, null, 2131750468, Q2, e2, x);
            mh8 g2 = mh8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            fhVar = new fh(f, i, ry0Var, k0cVar);
        } else {
            fhVar = null;
        }
        SpannableStringBuilder R2 = bm.R2(str4, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        gp2 gp2Var = new gp2(2131231968, 0);
        gp2Var.d = false;
        gp2Var.F = bm.M(13.0f);
        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder K2 = bm.K2(bm.W2(str3), spannableString, "TON");
        ud6 ud6Var = new ud6(activity, null);
        ud6Var.setTypeface(bm.o());
        ud6Var.setGravity(17);
        int i6 = p0c.d5;
        r1c.X(ud6Var, i6, k0cVar);
        r1c.G(ud6Var, p0c.i6, k0cVar);
        ud6Var.setTextSize(1, 16.0f);
        ud6Var.setText(R2);
        linearLayout.addView(ud6Var, n6f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i7 = p0c.Li;
        ShapeDrawable a04 = p0c.a0(M3, M4, p0c.u0(i7, k0cVar));
        n1c M5 = r1c.M(i7);
        frameLayout2.setBackground(a04);
        r1c.j(frameLayout2, a04, M5, null, k0cVar);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        mf0Var.g(tLObject, ad0Var);
        frameLayout2.addView(mf0Var, n6f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        r1c.X(textView, i6, k0cVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(sy3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, n6f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, n6f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        r1c.X(textView2, i6, k0cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(K2);
        linearLayout.addView(textView2, n6f.t(-1, -2, 1, 32, 0, 32, 19));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(wi6.M0(2131750436, null), false, true);
        l61Var.setOnClickListener(new bh3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(l61Var, n6f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            l61 l61Var2 = new l61(k0cVar, activity, true);
            l61Var2.setRoundRadius(24);
            l61Var2.e();
            if (i == 0) {
                i4 = 2131750448;
            } else {
                i4 = 2131750469;
            }
            l61Var2.i(wi6.M0(i4, null), false, true);
            l61Var2.setOnClickListener(new bh3(fhVar, ry0Var, (byte) 17));
            linearLayout.addView(l61Var2, n6f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ry0Var.N = linearLayout;
        ry0Var.show();
    }

    public static void b(Activity activity, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, final k0c k0cVar) {
        boolean z;
        CharSequence e;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        char c;
        int i2 = znc.t0;
        pk7.u1(i2).m4(tL_collectibleInfo.users, false);
        pk7.u1(i2).f4(tL_collectibleInfo.chats, false);
        if (fpc.c(i2, str)) {
            long e2 = fpc.e(i2, str);
            if (!tL_collectibleInfo.bot_allowed) {
                if (e2 != 0) {
                    fpc.f(i2, 5000L, str, 0);
                }
            } else if (e2 == 0) {
                fpc.a(i2, str);
            } else {
                fpc.b(i2, str, e2);
            }
        }
        final ?? ry0Var = new ry0(1, k0cVar, (Context) activity, false);
        ry0Var.h1 = tL_collectibleInfo;
        ry0Var.H(p0c.b5);
        ry0Var.t0 = false;
        LinearLayout k = xu2.k(activity, 1);
        final String o = j47.o(pk7.u1(znc.t0).P2, "/", str, new StringBuilder());
        gv4 gv4Var = new gv4(activity, str, tL_collectibleInfo.backdrop);
        k.addView(gv4Var, n6f.o(-1, 198));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(p0c.d0(553648127, 1, -1));
        imageView.setContentDescription(wi6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        jl0 jl0Var = new jl0(i2, (Object) str, (Serializable) zArr, (Dialog) ry0Var, (Object) gv4Var, (Object) activity, (Object) k0cVar, (Object) tL_collectibleInfo, (byte) 2);
        jl0Var.run();
        if (!zArr[0]) {
            epc.c(i2, str, ry0Var, jl0Var);
        }
        imageView.setOnClickListener(new yu4((cv4) ry0Var, imageView, k0cVar, zArr, i2, str, activity, tL_collectibleInfo));
        gv4Var.addView(imageView, n6f.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        mj0 h = mj0.h();
        long j = tL_collectibleInfo.amount;
        String str2 = tL_collectibleInfo.currency;
        String f = mj0.f(str2, h.g(str2), j, true);
        if (!"TON".equals(tL_collectibleInfo.crypto_currency) && !"GRAM".equals(tL_collectibleInfo.crypto_currency)) {
            z = false;
        } else {
            z = true;
        }
        long j2 = tL_collectibleInfo.crypto_amount;
        if (z) {
            e = x8d.f(x8d.d(j2), false);
        } else {
            e = h.e(j2, tL_collectibleInfo.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new fs4(p0c.t6, k0cVar), length, spannableStringBuilder2.length(), 33);
        }
        vvb vvbVar = new vvb(activity, k0cVar);
        uvb[] uvbVarArr = new uvb[1];
        if (!TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            final String str3 = tL_collectibleInfo.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = o6b.V0(vvbVar, wi6.M0(2131749997, null), str3, 15.0f, -0.6f, k0cVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), bm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            c = 0;
            V0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    k0c k0cVar2 = k0cVar;
                    cv4 cv4Var = ry0Var;
                    String str4 = str3;
                    switch (b) {
                        case 0:
                            bm.g(str4);
                            xu2.u(null, 2131742674, new j41(cv4Var.c, k0cVar2), 2131623994, 36);
                            return;
                        default:
                            bm.g(str4);
                            new j41(cv4Var.c, k0cVar2).k(false).j();
                            return;
                    }
                }
            });
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            c = 0;
        }
        vvbVar.g(wi6.M0(2131750435, null), wi6.f0(tL_collectibleInfo.purchase_date), uvbVarArr, null);
        uvbVarArr[c].setMinWidth(bm.M(102.33f));
        vvbVar.g(wi6.M0(2131750450, null), spannableStringBuilder, null, null);
        k.addView(vvbVar, n6f.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        ud6 ud6Var = new ud6(activity, k0cVar);
        ud6Var.setTextSize(1, 12.0f);
        ud6Var.setGravity(17);
        r1c.X(ud6Var, p0c.s6, k0cVar);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        k.addView(ud6Var, n6f.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(wi6.M0(2131750448, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                k0c k0cVar2 = k0cVar;
                cv4 cv4Var = ry0Var;
                String str4 = o;
                switch (b) {
                    case 0:
                        bm.g(str4);
                        xu2.u(null, 2131742674, new j41(cv4Var.c, k0cVar2), 2131623994, 36);
                        return;
                    default:
                        bm.g(str4);
                        new j41(cv4Var.c, k0cVar2).k(false).j();
                        return;
                }
            }
        });
        k.addView(l61Var, n6f.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        ef7 ef7Var = new ef7((Object) ry0Var, gv4Var, i, ud6Var, k0cVar, (byte) 14);
        ry0Var.i1 = ef7Var;
        ef7Var.run();
        ry0Var.N = k;
        ry0Var.show();
        Pattern pattern = epc.a;
        epc.c = new WeakReference(ry0Var);
        epc.d = str;
    }

    public static int[] c(int i) {
        int[] iArr;
        int b = we0.b(a[i % 19][1]);
        if (b < 0) {
            iArr = null;
        } else {
            iArr = new int[]{we0.b[b], we0.c[b], we0.d[b], we0.e[b]};
        }
        if (iArr != null) {
            return iArr;
        }
        return new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
