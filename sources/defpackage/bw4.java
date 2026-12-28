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
import org.telegram.tgnet.TLObject;
public abstract class bw4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, j8d j8dVar, wie wieVar) {
        int i2;
        int i3;
        String str2;
        String o;
        String f;
        String str3;
        String str4;
        di diVar;
        int i4;
        String o2;
        if (i == 0) {
            b(activity, str, j8dVar, wieVar);
            return;
        }
        dz0 dz0Var = new dz0(1, wieVar, (Context) activity, false);
        dz0Var.F(aje.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(80.0f);
        int i5 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i5, wieVar));
        yje M2 = cke.M(i5);
        frameLayout.setBackground(I);
        cke.j(frameLayout, I, M2, null, wieVar);
        linearLayout.addView(frameLayout, nqh.t(80, 80, 1, 0, 16, 0, 16));
        ?? imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = 2131624045;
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
            imageView.setTranslationY(nm.M(2.0f));
        }
        frameLayout.addView((View) imageView, nqh.r(-1, -1, 17));
        if (tLObject instanceof qzc) {
            str2 = n6f.r((qzc) tLObject);
        } else if (!(tLObject instanceof tub)) {
            str2 = "";
        } else {
            str2 = ((tub) tLObject).title;
        }
        String e = ck0.h().e(j8dVar.amount, j8dVar.currency);
        String str5 = str2;
        String e2 = ck0.h().e(j8dVar.crypto_amount, j8dVar.crypto_currency);
        if (i == 0) {
            String a0 = ki6.a0(null, null, 2131750395, h50.i("@", str));
            String Q = ki6.Q(j8dVar.purchase_date);
            if (TextUtils.isEmpty(e)) {
                o2 = "";
            } else {
                o2 = ss6.o("(", e, ")");
            }
            str3 = ki6.a0(null, null, 2131750403, Q, e2, o2);
            f = ss6.q(gj7.w1(b6f.w0).S2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            sf8 g = sf8.g();
            String a02 = ki6.a0(null, null, 2131750434, g.f("+" + str));
            String Q2 = ki6.Q((long) j8dVar.purchase_date);
            if (TextUtils.isEmpty(e)) {
                o = "";
            } else {
                o = ss6.o("(", e, ")");
            }
            String a03 = ki6.a0(null, null, 2131750435, Q2, e2, o);
            sf8 g2 = sf8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            diVar = new di(f, i, dz0Var, wieVar);
        } else {
            diVar = null;
        }
        SpannableStringBuilder S2 = nm.S2(str4, -1, 0, diVar, null);
        SpannableString spannableString = new SpannableString("TON");
        so2 so2Var = new so2(2131231969, 0);
        so2Var.d = false;
        so2Var.I = nm.M(13.0f);
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = nm.L2(nm.X2(str3), spannableString, "TON");
        kd6 kd6Var = new kd6(activity, null);
        kd6Var.setTypeface(nm.o());
        kd6Var.setGravity(17);
        int i6 = aje.d5;
        cke.X(kd6Var, i6, wieVar);
        cke.G(kd6Var, aje.i6, wieVar);
        kd6Var.setTextSize(1, 16.0f);
        kd6Var.setText(S2);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = nm.M(28.0f);
        int M4 = nm.M(28.0f);
        int i7 = aje.Li;
        ShapeDrawable a04 = aje.a0(M3, M4, aje.u0(i7, wieVar));
        yje M5 = cke.M(i7);
        frameLayout2.setBackground(a04);
        cke.j(frameLayout2, a04, M5, null, wieVar);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        cg0Var.g(tLObject, sd0Var);
        frameLayout2.addView(cg0Var, nqh.e(28, 28, 51));
        TextView textView = new TextView(activity);
        cke.X(textView, i6, wieVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(nz3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, nqh.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, nqh.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        cke.X(textView2, i6, wieVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, nqh.t(-1, -2, 1, 32, 0, 32, 19));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131750402, null), false, true);
        v61Var.setOnClickListener(new uh3(activity, j8dVar, (byte) 16));
        linearLayout.addView(v61Var, nqh.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (diVar != null) {
            v61 v61Var2 = new v61(wieVar, activity, true);
            v61Var2.setRoundRadius(24);
            v61Var2.e();
            if (i == 0) {
                i4 = 2131750414;
            } else {
                i4 = 2131750436;
            }
            v61Var2.i(ki6.M0(i4, null), false, true);
            v61Var2.setOnClickListener(new uh3(diVar, dz0Var, (byte) 17));
            linearLayout.addView(v61Var2, nqh.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        dz0Var.Q = linearLayout;
        dz0Var.show();
    }

    public static wv4 b(Activity activity, String str, j8d j8dVar, final wie wieVar) {
        boolean z;
        CharSequence e;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        char c;
        int i2 = b6f.w0;
        gj7.w1(i2).q4(j8dVar.users, false);
        gj7.w1(i2).j4(j8dVar.chats, false);
        if (h7f.c(i2, str)) {
            long e2 = h7f.e(i2, str);
            if (!j8dVar.bot_allowed) {
                if (e2 != 0) {
                    h7f.f(i2, 5000L, str, 0);
                }
            } else if (e2 == 0) {
                h7f.a(i2, str);
            } else {
                h7f.b(i2, str, e2);
            }
        }
        final ?? dz0Var = new dz0(1, wieVar, (Context) activity, false);
        dz0Var.k1 = j8dVar;
        dz0Var.F(aje.b5);
        dz0Var.w0 = false;
        LinearLayout m = rh4.m(activity, 1);
        final String q = ss6.q(gj7.w1(b6f.w0).S2, "/", str, new StringBuilder());
        aw4 aw4Var = new aw4(activity, str, j8dVar.backdrop);
        m.addView(aw4Var, nqh.o(-1, 198));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(aje.d0(553648127, 1, -1));
        imageView.setContentDescription(ki6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        am0 am0Var = new am0(i2, (Object) str, (Serializable) zArr, (Dialog) dz0Var, (Object) aw4Var, (Object) activity, (Object) wieVar, (Object) j8dVar, (byte) 2);
        am0Var.run();
        if (!zArr[0]) {
            f7f.c(i2, str, dz0Var, am0Var);
        }
        imageView.setOnClickListener(new sv4((wv4) dz0Var, imageView, wieVar, zArr, i2, str, activity, j8dVar));
        aw4Var.addView(imageView, nqh.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ck0 h = ck0.h();
        long j = j8dVar.amount;
        String str2 = j8dVar.currency;
        String f = ck0.f(str2, h.g(str2), j, true);
        if (!"TON".equals(j8dVar.crypto_currency) && !"GRAM".equals(j8dVar.crypto_currency)) {
            z = false;
        } else {
            z = true;
        }
        long j2 = j8dVar.crypto_amount;
        if (z) {
            e = gsf.f(gsf.d(j2), false);
        } else {
            e = h.e(j2, j8dVar.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new at4(aje.t6, wieVar), length, spannableStringBuilder2.length(), 33);
        }
        nee neeVar = new nee(activity, wieVar);
        mee[] meeVarArr = new mee[1];
        if (!TextUtils.isEmpty(j8dVar.owner_address)) {
            final String str3 = j8dVar.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = c3b.V0(neeVar, ki6.M0(2131749963, null), str3, 15.0f, -0.6f, wieVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), nm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            c = 0;
            V0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    wie wieVar2 = wieVar;
                    wv4 wv4Var = dz0Var;
                    String str4 = str3;
                    switch (b) {
                        case 0:
                            nm.g(str4);
                            du2.v(null, 2131742646, new u41(wv4Var.c, wieVar2), 2131623994, 36);
                            return;
                        default:
                            nm.g(str4);
                            new u41(wv4Var.c, wieVar2).k(false).j();
                            return;
                    }
                }
            });
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            c = 0;
        }
        neeVar.g(ki6.M0(2131750401, null), ki6.f0(j8dVar.purchase_date), meeVarArr, null);
        meeVarArr[c].setMinWidth(nm.M(102.33f));
        neeVar.g(ki6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(neeVar, nqh.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        kd6 kd6Var = new kd6(activity, wieVar);
        kd6Var.setTextSize(1, 12.0f);
        kd6Var.setGravity(17);
        cke.X(kd6Var, aje.s6, wieVar);
        cke.G(kd6Var, aje.D6, wieVar);
        m.addView(kd6Var, nqh.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131750414, null), false, true);
        v61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                wie wieVar2 = wieVar;
                wv4 wv4Var = dz0Var;
                String str4 = q;
                switch (b) {
                    case 0:
                        nm.g(str4);
                        du2.v(null, 2131742646, new u41(wv4Var.c, wieVar2), 2131623994, 36);
                        return;
                    default:
                        nm.g(str4);
                        new u41(wv4Var.c, wieVar2).k(false).j();
                        return;
                }
            }
        });
        m.addView(v61Var, nqh.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        qd7 qd7Var = new qd7((Object) dz0Var, aw4Var, i, kd6Var, wieVar, (byte) 14);
        dz0Var.l1 = qd7Var;
        qd7Var.run();
        dz0Var.Q = m;
        dz0Var.show();
        f7f.c = new WeakReference(dz0Var);
        f7f.d = str;
        return dz0Var;
    }

    public static int[] c(int i) {
        int[] iArr;
        int c = v41.c(a[i % 19][1]);
        if (c < 0) {
            iArr = null;
        } else {
            iArr = new int[]{v41.b[c], v41.c[c], v41.d[c], v41.e[c]};
        }
        if (iArr != null) {
            return iArr;
        }
        return new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
