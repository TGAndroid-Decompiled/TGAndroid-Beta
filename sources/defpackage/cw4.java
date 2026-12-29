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
public abstract class cw4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, dbd dbdVar, ule uleVar) {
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
            b(activity, str, dbdVar, uleVar);
            return;
        }
        dz0 dz0Var = new dz0(1, uleVar, (Context) activity, false);
        dz0Var.F(yle.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(80.0f);
        int i5 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i5, uleVar));
        wme M2 = ane.M(i5);
        frameLayout.setBackground(I);
        ane.j(frameLayout, I, M2, null, uleVar);
        linearLayout.addView(frameLayout, euh.t(80, 80, 1, 0, 16, 0, 16));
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
        frameLayout.addView((View) imageView, euh.r(-1, -1, 17));
        if (tLObject instanceof k2d) {
            str2 = faf.r((k2d) tLObject);
        } else if (!(tLObject instanceof bxb)) {
            str2 = "";
        } else {
            str2 = ((bxb) tLObject).title;
        }
        String e = ck0.h().e(dbdVar.amount, dbdVar.currency);
        String str5 = str2;
        String e2 = ck0.h().e(dbdVar.crypto_amount, dbdVar.crypto_currency);
        if (i == 0) {
            String a0 = fj6.a0(null, null, 2131750395, h50.i("@", str));
            String Q = fj6.Q(dbdVar.purchase_date);
            if (TextUtils.isEmpty(e)) {
                o2 = "";
            } else {
                o2 = zt6.o("(", e, ")");
            }
            str3 = fj6.a0(null, null, 2131750403, Q, e2, o2);
            f = zt6.q(mk7.w1(t9f.w0).S2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            kh8 g = kh8.g();
            String a02 = fj6.a0(null, null, 2131750434, g.f("+" + str));
            String Q2 = fj6.Q((long) dbdVar.purchase_date);
            if (TextUtils.isEmpty(e)) {
                o = "";
            } else {
                o = zt6.o("(", e, ")");
            }
            String a03 = fj6.a0(null, null, 2131750435, Q2, e2, o);
            kh8 g2 = kh8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            diVar = new di(f, i, dz0Var, uleVar);
        } else {
            diVar = null;
        }
        SpannableStringBuilder S2 = nm.S2(str4, -1, 0, diVar, null);
        SpannableString spannableString = new SpannableString("TON");
        to2 to2Var = new to2(2131231969, 0);
        to2Var.d = false;
        to2Var.I = nm.M(13.0f);
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = nm.L2(nm.X2(str3), spannableString, "TON");
        od6 od6Var = new od6(activity, null);
        od6Var.setTypeface(nm.o());
        od6Var.setGravity(17);
        int i6 = yle.d5;
        ane.X(od6Var, i6, uleVar);
        ane.G(od6Var, yle.i6, uleVar);
        od6Var.setTextSize(1, 16.0f);
        od6Var.setText(S2);
        linearLayout.addView(od6Var, euh.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = nm.M(28.0f);
        int M4 = nm.M(28.0f);
        int i7 = yle.Li;
        ShapeDrawable a04 = yle.a0(M3, M4, yle.u0(i7, uleVar));
        wme M5 = ane.M(i7);
        frameLayout2.setBackground(a04);
        ane.j(frameLayout2, a04, M5, null, uleVar);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        cg0Var.g(tLObject, sd0Var);
        frameLayout2.addView(cg0Var, euh.e(28, 28, 51));
        TextView textView = new TextView(activity);
        ane.X(textView, i6, uleVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(oz3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, euh.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, euh.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ane.X(textView2, i6, uleVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, euh.t(-1, -2, 1, 32, 0, 32, 19));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131750402, null), false, true);
        w61Var.setOnClickListener(new vh3(activity, dbdVar, (byte) 16));
        linearLayout.addView(w61Var, euh.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (diVar != null) {
            w61 w61Var2 = new w61(uleVar, activity, true);
            w61Var2.setRoundRadius(24);
            w61Var2.e();
            if (i == 0) {
                i4 = 2131750414;
            } else {
                i4 = 2131750436;
            }
            w61Var2.i(fj6.M0(i4, null), false, true);
            w61Var2.setOnClickListener(new vh3(diVar, dz0Var, (byte) 17));
            linearLayout.addView(w61Var2, euh.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        dz0Var.Q = linearLayout;
        dz0Var.show();
    }

    public static xv4 b(Activity activity, String str, dbd dbdVar, final ule uleVar) {
        boolean z;
        CharSequence e;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        char c;
        int i2 = t9f.w0;
        mk7.w1(i2).o4(dbdVar.users, false);
        mk7.w1(i2).h4(dbdVar.chats, false);
        if (zaf.c(i2, str)) {
            long e2 = zaf.e(i2, str);
            if (!dbdVar.bot_allowed) {
                if (e2 != 0) {
                    zaf.f(i2, 5000L, str, 0);
                }
            } else if (e2 == 0) {
                zaf.a(i2, str);
            } else {
                zaf.b(i2, str, e2);
            }
        }
        final ?? dz0Var = new dz0(1, uleVar, (Context) activity, false);
        dz0Var.k1 = dbdVar;
        dz0Var.F(yle.b5);
        dz0Var.w0 = false;
        LinearLayout m = sh4.m(activity, 1);
        final String q = zt6.q(mk7.w1(t9f.w0).S2, "/", str, new StringBuilder());
        bw4 bw4Var = new bw4(activity, str, dbdVar.backdrop);
        m.addView(bw4Var, euh.o(-1, 198));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(yle.d0(553648127, 1, -1));
        imageView.setContentDescription(fj6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        am0 am0Var = new am0(i2, (Object) str, (Serializable) zArr, (Dialog) dz0Var, (Object) bw4Var, (Object) activity, (Object) uleVar, (Object) dbdVar, (byte) 2);
        am0Var.run();
        if (!zArr[0]) {
            yaf.c(i2, str, dz0Var, am0Var);
        }
        imageView.setOnClickListener(new tv4((xv4) dz0Var, imageView, uleVar, zArr, i2, str, activity, dbdVar));
        bw4Var.addView(imageView, euh.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ck0 h = ck0.h();
        long j = dbdVar.amount;
        String str2 = dbdVar.currency;
        String f = ck0.f(str2, h.g(str2), j, true);
        if (!"TON".equals(dbdVar.crypto_currency) && !"GRAM".equals(dbdVar.crypto_currency)) {
            z = false;
        } else {
            z = true;
        }
        long j2 = dbdVar.crypto_amount;
        if (z) {
            e = awf.f(awf.d(j2), false);
        } else {
            e = h.e(j2, dbdVar.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new bt4(yle.t6, uleVar), length, spannableStringBuilder2.length(), 33);
        }
        jhe jheVar = new jhe(activity, uleVar);
        ihe[] iheVarArr = new ihe[1];
        if (!TextUtils.isEmpty(dbdVar.owner_address)) {
            final String str3 = dbdVar.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = v4b.V0(jheVar, fj6.M0(2131749963, null), str3, 15.0f, -0.6f, uleVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), nm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            c = 0;
            V0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    ule uleVar2 = uleVar;
                    xv4 xv4Var = dz0Var;
                    String str4 = str3;
                    switch (b) {
                        case 0:
                            nm.g(str4);
                            eu2.v(null, 2131742611, new v41(xv4Var.c, uleVar2), 2131623994, 36);
                            return;
                        default:
                            nm.g(str4);
                            new v41(xv4Var.c, uleVar2).k(false).j();
                            return;
                    }
                }
            });
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            c = 0;
        }
        jheVar.g(fj6.M0(2131750401, null), fj6.f0(dbdVar.purchase_date), iheVarArr, null);
        iheVarArr[c].setMinWidth(nm.M(102.33f));
        jheVar.g(fj6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(jheVar, euh.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        od6 od6Var = new od6(activity, uleVar);
        od6Var.setTextSize(1, 12.0f);
        od6Var.setGravity(17);
        ane.X(od6Var, yle.s6, uleVar);
        ane.G(od6Var, yle.D6, uleVar);
        m.addView(od6Var, euh.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131750414, null), false, true);
        w61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                ule uleVar2 = uleVar;
                xv4 xv4Var = dz0Var;
                String str4 = q;
                switch (b) {
                    case 0:
                        nm.g(str4);
                        eu2.v(null, 2131742611, new v41(xv4Var.c, uleVar2), 2131623994, 36);
                        return;
                    default:
                        nm.g(str4);
                        new v41(xv4Var.c, uleVar2).k(false).j();
                        return;
                }
            }
        });
        m.addView(w61Var, euh.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        xe7 xe7Var = new xe7((Object) dz0Var, bw4Var, i, od6Var, uleVar, (byte) 14);
        dz0Var.l1 = xe7Var;
        xe7Var.run();
        dz0Var.Q = m;
        dz0Var.show();
        yaf.c = new WeakReference(dz0Var);
        yaf.d = str;
        return dz0Var;
    }

    public static int[] c(int i) {
        int[] iArr;
        int c = w41.c(a[i % 19][1]);
        if (c < 0) {
            iArr = null;
        } else {
            iArr = new int[]{w41.b[c], w41.c[c], w41.d[c], w41.e[c]};
        }
        if (iArr != null) {
            return iArr;
        }
        return new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
