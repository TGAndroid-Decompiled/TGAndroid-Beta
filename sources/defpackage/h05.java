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
public abstract class h05 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, h8c h8cVar) {
        int i2;
        int i3;
        String str2;
        String m;
        String f;
        String str3;
        String str4;
        gi giVar;
        int i4;
        String m2;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, h8cVar);
            return;
        }
        i01 i01Var = new i01(1, h8cVar, (Context) activity, false);
        i01Var.H(l8c.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cn.M(80.0f);
        int i5 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i5, h8cVar));
        j9c M2 = n9c.M(i5);
        frameLayout.setBackground(I);
        n9c.j(frameLayout, I, M2, null, h8cVar);
        linearLayout.addView(frameLayout, mgf.t(80, 80, 1, 0, 16, 0, 16));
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
        frameLayout.addView((View) imageView, mgf.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = uwc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = yk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = yk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = xo6.a0(null, null, 2131750396, y50.i("@", str));
            String Q = xo6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                m2 = "";
            } else {
                m2 = yz6.m("(", e, ")");
            }
            str3 = xo6.a0(null, null, 2131750404, Q, e2, m2);
            f = yz6.o(pq7.v1(hwc.w0).S2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            ao8 g = ao8.g();
            String a02 = xo6.a0(null, null, 2131750434, g.f("+" + str));
            String Q2 = xo6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                m = "";
            } else {
                m = yz6.m("(", e, ")");
            }
            String a03 = xo6.a0(null, null, 2131750435, Q2, e2, m);
            ao8 g2 = ao8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            giVar = new gi(f, i, i01Var, h8cVar);
        } else {
            giVar = null;
        }
        SpannableStringBuilder R2 = cn.R2(str4, -1, 0, giVar, null);
        SpannableString spannableString = new SpannableString("TON");
        pr2 pr2Var = new pr2(2131231969, 0);
        pr2Var.d = false;
        pr2Var.I = cn.M(13.0f);
        spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder K2 = cn.K2(cn.W2(str3), spannableString, "TON");
        vj6 vj6Var = new vj6(activity, null);
        vj6Var.setTypeface(cn.o());
        vj6Var.setGravity(17);
        int i6 = l8c.d5;
        n9c.X(vj6Var, i6, h8cVar);
        n9c.G(vj6Var, l8c.i6, h8cVar);
        vj6Var.setTextSize(1, 16.0f);
        vj6Var.setText(R2);
        linearLayout.addView(vj6Var, mgf.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = cn.M(28.0f);
        int M4 = cn.M(28.0f);
        int i7 = l8c.Li;
        ShapeDrawable a04 = l8c.a0(M3, M4, l8c.u0(i7, h8cVar));
        j9c M5 = n9c.M(i7);
        frameLayout2.setBackground(a04);
        n9c.j(frameLayout2, a04, M5, null, h8cVar);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        le0 le0Var = new le0((h8c) null);
        le0Var.k(tLObject);
        yg0Var.g(tLObject, le0Var);
        frameLayout2.addView(yg0Var, mgf.e(28, 28, 51));
        TextView textView = new TextView(activity);
        n9c.X(textView, i6, h8cVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(u24.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, mgf.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, mgf.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        n9c.X(textView2, i6, h8cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(K2);
        linearLayout.addView(textView2, mgf.t(-1, -2, 1, 32, 0, 32, 19));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        f81Var.i(xo6.M0(2131750403, null), false, true);
        f81Var.setOnClickListener(new yk3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(f81Var, mgf.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (giVar != null) {
            f81 f81Var2 = new f81(h8cVar, activity, true);
            f81Var2.setRoundRadius(24);
            f81Var2.e();
            if (i == 0) {
                i4 = 2131750415;
            } else {
                i4 = 2131750436;
            }
            f81Var2.i(xo6.M0(i4, null), false, true);
            f81Var2.setOnClickListener(new yk3(giVar, i01Var, (byte) 17));
            linearLayout.addView(f81Var2, mgf.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        i01Var.Q = linearLayout;
        i01Var.show();
    }

    public static void b(Activity activity, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, final h8c h8cVar) {
        boolean z;
        CharSequence e;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        char c;
        int i2 = hwc.w0;
        pq7.v1(i2).o4(tL_collectibleInfo.users, false);
        pq7.v1(i2).h4(tL_collectibleInfo.chats, false);
        if (oxc.c(i2, str)) {
            long e2 = oxc.e(i2, str);
            if (!tL_collectibleInfo.bot_allowed) {
                if (e2 != 0) {
                    oxc.f(i2, 5000L, str, 0);
                }
            } else if (e2 == 0) {
                oxc.a(i2, str);
            } else {
                oxc.b(i2, str, e2);
            }
        }
        final ?? i01Var = new i01(1, h8cVar, (Context) activity, false);
        i01Var.k1 = tL_collectibleInfo;
        i01Var.H(l8c.b5);
        i01Var.w0 = false;
        LinearLayout m = rl4.m(activity, 1);
        final String o = yz6.o(pq7.v1(hwc.w0).S2, "/", str, new StringBuilder());
        g05 g05Var = new g05(activity, str, tL_collectibleInfo.backdrop);
        m.addView(g05Var, mgf.o(-1, 198));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(l8c.d0(553648127, 1, -1));
        imageView.setContentDescription(xo6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        an0 an0Var = new an0(i2, (Object) str, (Serializable) zArr, (Dialog) i01Var, (Object) g05Var, (Object) activity, (Object) h8cVar, (Object) tL_collectibleInfo, (byte) 2);
        an0Var.run();
        if (!zArr[0]) {
            nxc.c(i2, str, i01Var, an0Var);
        }
        imageView.setOnClickListener(new yz4((c05) i01Var, imageView, h8cVar, zArr, i2, str, activity, tL_collectibleInfo));
        g05Var.addView(imageView, mgf.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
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
            e = mid.f(mid.d(j2), false);
        } else {
            e = h.e(j2, tL_collectibleInfo.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new fx4(l8c.t6, h8cVar), length, spannableStringBuilder2.length(), 33);
        }
        r3c r3cVar = new r3c(activity, h8cVar);
        q3c[] q3cVarArr = new q3c[1];
        if (!TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            final String str3 = tL_collectibleInfo.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = meb.V0(r3cVar, xo6.M0(2131749964, null), str3, 15.0f, -0.6f, h8cVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), cn.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            c = 0;
            V0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    h8c h8cVar2 = h8cVar;
                    c05 c05Var = i01Var;
                    String str4 = str3;
                    switch (b) {
                        case 0:
                            cn.g(str4);
                            ax2.v(null, 2131742643, new d61(c05Var.c, h8cVar2), 2131623994, 36);
                            return;
                        default:
                            cn.g(str4);
                            new d61(c05Var.c, h8cVar2).k(false).j();
                            return;
                    }
                }
            });
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            c = 0;
        }
        r3cVar.g(xo6.M0(2131750402, null), xo6.f0(tL_collectibleInfo.purchase_date), q3cVarArr, null);
        q3cVarArr[c].setMinWidth(cn.M(102.33f));
        r3cVar.g(xo6.M0(2131750417, null), spannableStringBuilder, null, null);
        m.addView(r3cVar, mgf.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        vj6 vj6Var = new vj6(activity, h8cVar);
        vj6Var.setTextSize(1, 12.0f);
        vj6Var.setGravity(17);
        n9c.X(vj6Var, l8c.s6, h8cVar);
        n9c.G(vj6Var, l8c.D6, h8cVar);
        m.addView(vj6Var, mgf.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        f81Var.i(xo6.M0(2131750415, null), false, true);
        f81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                h8c h8cVar2 = h8cVar;
                c05 c05Var = i01Var;
                String str4 = o;
                switch (b) {
                    case 0:
                        cn.g(str4);
                        ax2.v(null, 2131742643, new d61(c05Var.c, h8cVar2), 2131623994, 36);
                        return;
                    default:
                        cn.g(str4);
                        new d61(c05Var.c, h8cVar2).k(false).j();
                        return;
                }
            }
        });
        m.addView(f81Var, mgf.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        fl7 fl7Var = new fl7((Object) i01Var, g05Var, i, vj6Var, h8cVar, (byte) 14);
        i01Var.l1 = fl7Var;
        fl7Var.run();
        i01Var.Q = m;
        i01Var.show();
        nxc.c = new WeakReference(i01Var);
        nxc.d = str;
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
