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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public abstract class f05 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, z6c z6cVar) {
        int i2;
        int i3;
        String str2;
        String n;
        String f;
        String str3;
        String str4;
        gi giVar;
        int i4;
        String n2;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, z6cVar);
            return;
        }
        h01 h01Var = new h01(1, z6cVar, (Context) activity, false);
        h01Var.H(d7c.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cn.M(80.0f);
        int i5 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i5, z6cVar));
        b8c M2 = f8c.M(i5);
        frameLayout.setBackground(I);
        f8c.j(frameLayout, I, M2, null, z6cVar);
        linearLayout.addView(frameLayout, eff.t(80, 80, 1, 0, 16, 0, 16));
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
            imageView.setTranslationY(cn.M(2.0f));
        }
        frameLayout.addView((View) imageView, eff.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = lvc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = yk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = yk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = uo6.a0(null, null, 2131750395, y50.i("@", str));
            String Q = uo6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                n2 = "";
            } else {
                n2 = jz6.n("(", e, ")");
            }
            str3 = uo6.a0(null, null, 2131750403, Q, e2, n2);
            f = jz6.p(cq7.w1(yuc.w0).S2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            an8 g = an8.g();
            String a02 = uo6.a0(null, null, 2131750434, g.f("+" + str));
            String Q2 = uo6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                n = "";
            } else {
                n = jz6.n("(", e, ")");
            }
            String a03 = uo6.a0(null, null, 2131750435, Q2, e2, n);
            an8 g2 = an8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            giVar = new gi(f, i, h01Var, z6cVar);
        } else {
            giVar = null;
        }
        SpannableStringBuilder R2 = cn.R2(str4, -1, 0, giVar, null);
        SpannableString spannableString = new SpannableString("TON");
        nr2 nr2Var = new nr2(2131231969, 0);
        nr2Var.d = false;
        nr2Var.I = cn.M(13.0f);
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder K2 = cn.K2(cn.W2(str3), spannableString, "TON");
        tj6 tj6Var = new tj6(activity, null);
        tj6Var.setTypeface(cn.o());
        tj6Var.setGravity(17);
        int i6 = d7c.d5;
        f8c.X(tj6Var, i6, z6cVar);
        f8c.G(tj6Var, d7c.i6, z6cVar);
        tj6Var.setTextSize(1, 16.0f);
        tj6Var.setText(R2);
        linearLayout.addView(tj6Var, eff.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = cn.M(28.0f);
        int M4 = cn.M(28.0f);
        int i7 = d7c.Li;
        ShapeDrawable a04 = d7c.a0(M3, M4, d7c.u0(i7, z6cVar));
        b8c M5 = f8c.M(i7);
        frameLayout2.setBackground(a04);
        f8c.j(frameLayout2, a04, M5, null, z6cVar);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.k(tLObject);
        yg0Var.g(tLObject, le0Var);
        frameLayout2.addView(yg0Var, eff.e(28, 28, 51));
        TextView textView = new TextView(activity);
        f8c.X(textView, i6, z6cVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(s24.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, eff.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, eff.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        f8c.X(textView2, i6, z6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(K2);
        linearLayout.addView(textView2, eff.t(-1, -2, 1, 32, 0, 32, 19));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        d81Var.i(uo6.M0(2131750402, null), false, true);
        d81Var.setOnClickListener(new wk3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(d81Var, eff.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (giVar != null) {
            d81 d81Var2 = new d81(z6cVar, activity, true);
            d81Var2.setRoundRadius(24);
            d81Var2.e();
            if (i == 0) {
                i4 = 2131750414;
            } else {
                i4 = 2131750436;
            }
            d81Var2.i(uo6.M0(i4, null), false, true);
            d81Var2.setOnClickListener(new wk3(giVar, h01Var, (byte) 17));
            linearLayout.addView(d81Var2, eff.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        h01Var.Q = linearLayout;
        h01Var.show();
    }

    public static a05 b(Activity activity, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, final z6c z6cVar) {
        boolean z;
        CharSequence e;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        char c;
        int i2 = yuc.w0;
        cq7.w1(i2).p4(tL_collectibleInfo.users, false);
        cq7.w1(i2).i4(tL_collectibleInfo.chats, false);
        if (gwc.c(i2, str)) {
            long e2 = gwc.e(i2, str);
            if (!tL_collectibleInfo.bot_allowed) {
                if (e2 != 0) {
                    gwc.f(i2, 5000L, str, 0);
                }
            } else if (e2 == 0) {
                gwc.a(i2, str);
            } else {
                gwc.b(i2, str, e2);
            }
        }
        final ?? h01Var = new h01(1, z6cVar, (Context) activity, false);
        h01Var.k1 = tL_collectibleInfo;
        h01Var.H(d7c.b5);
        h01Var.w0 = false;
        LinearLayout m = pl4.m(activity, 1);
        final String p = jz6.p(cq7.w1(yuc.w0).S2, "/", str, new StringBuilder());
        e05 e05Var = new e05(activity, str, tL_collectibleInfo.backdrop);
        m.addView(e05Var, eff.o(-1, 198));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(d7c.d0(553648127, 1, -1));
        imageView.setContentDescription(uo6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        zm0 zm0Var = new zm0(i2, (Object) str, (Serializable) zArr, (Dialog) h01Var, (Object) e05Var, (Object) activity, (Object) z6cVar, (Object) tL_collectibleInfo, (byte) 2);
        zm0Var.run();
        if (!zArr[0]) {
            fwc.c(i2, str, h01Var, zm0Var);
        }
        imageView.setOnClickListener(new wz4((a05) h01Var, imageView, z6cVar, zArr, i2, str, activity, tL_collectibleInfo));
        e05Var.addView(imageView, eff.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        yk0 h = yk0.h();
        long j = tL_collectibleInfo.amount;
        String str2 = tL_collectibleInfo.currency;
        String f = yk0.f(str2, h.g(str2), j, true);
        if (!"TON".equals(tL_collectibleInfo.crypto_currency) && !"GRAM".equals(tL_collectibleInfo.crypto_currency)) {
            z = false;
        } else {
            z = true;
        }
        long j2 = tL_collectibleInfo.crypto_amount;
        if (z) {
            e = dhd.f(dhd.d(j2), false);
        } else {
            e = h.e(j2, tL_collectibleInfo.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new dx4(d7c.t6, z6cVar), length, spannableStringBuilder2.length(), 33);
        }
        l2c l2cVar = new l2c(activity, z6cVar);
        k2c[] k2cVarArr = new k2c[1];
        if (!TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            final String str3 = tL_collectibleInfo.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = ndb.V0(l2cVar, uo6.M0(2131749963, null), str3, 15.0f, -0.6f, z6cVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), cn.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            c = 0;
            V0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    z6c z6cVar2 = z6cVar;
                    a05 a05Var = h01Var;
                    String str4 = str3;
                    switch (b) {
                        case 0:
                            cn.g(str4);
                            yw2.v(null, 2131742646, new b61(a05Var.c, z6cVar2), 2131623994, 36);
                            return;
                        default:
                            cn.g(str4);
                            new b61(a05Var.c, z6cVar2).k(false).j();
                            return;
                    }
                }
            });
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            c = 0;
        }
        l2cVar.g(uo6.M0(2131750401, null), uo6.f0(tL_collectibleInfo.purchase_date), k2cVarArr, null);
        k2cVarArr[c].setMinWidth(cn.M(102.33f));
        l2cVar.g(uo6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(l2cVar, eff.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        tj6 tj6Var = new tj6(activity, z6cVar);
        tj6Var.setTextSize(1, 12.0f);
        tj6Var.setGravity(17);
        f8c.X(tj6Var, d7c.s6, z6cVar);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        m.addView(tj6Var, eff.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        d81Var.i(uo6.M0(2131750414, null), false, true);
        d81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                z6c z6cVar2 = z6cVar;
                a05 a05Var = h01Var;
                String str4 = p;
                switch (b) {
                    case 0:
                        cn.g(str4);
                        yw2.v(null, 2131742646, new b61(a05Var.c, z6cVar2), 2131623994, 36);
                        return;
                    default:
                        cn.g(str4);
                        new b61(a05Var.c, z6cVar2).k(false).j();
                        return;
                }
            }
        });
        m.addView(d81Var, eff.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        pk7 pk7Var = new pk7((Object) h01Var, e05Var, i, tj6Var, z6cVar, (byte) 14);
        h01Var.l1 = pk7Var;
        pk7Var.run();
        h01Var.Q = m;
        h01Var.show();
        fwc.c = new WeakReference(h01Var);
        fwc.d = str;
        return h01Var;
    }

    public static int[] c(int i) {
        int[] iArr;
        int b = hg0.b(a[i % 19][1]);
        if (b < 0) {
            iArr = null;
        } else {
            iArr = new int[]{hg0.b[b], hg0.c[b], hg0.d[b], hg0.e[b]};
        }
        if (iArr != null) {
            return iArr;
        }
        return new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
