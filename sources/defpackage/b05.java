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
public abstract class b05 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, krd krdVar) {
        int i2;
        int i3;
        String str2;
        String n;
        String f;
        String str3;
        String str4;
        fi fiVar;
        int i4;
        String n2;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, krdVar);
            return;
        }
        d01 d01Var = new d01(1, krdVar, (Context) activity, false);
        d01Var.G(ord.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(80.0f);
        int i5 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i5, krdVar));
        msd M2 = qsd.M(i5);
        frameLayout.setBackground(I);
        qsd.j(frameLayout, I, M2, null, krdVar);
        linearLayout.addView(frameLayout, tzg.t(80, 80, 1, 0, 16, 0, 16));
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
            imageView.setTranslationY(an.M(2.0f));
        }
        frameLayout.addView((View) imageView, tzg.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = zfe.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = vk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = vk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = qo6.a0(null, null, 2131750395, w50.i("@", str));
            String Q = qo6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                n2 = "";
            } else {
                n2 = qz6.n("(", e, ")");
            }
            str3 = qo6.a0(null, null, 2131750403, Q, e2, n2);
            f = qz6.p(kq7.w1(mfe.w0).S2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            wn8 g = wn8.g();
            String a02 = qo6.a0(null, null, 2131750434, g.f("+" + str));
            String Q2 = qo6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                n = "";
            } else {
                n = qz6.n("(", e, ")");
            }
            String a03 = qo6.a0(null, null, 2131750435, Q2, e2, n);
            wn8 g2 = wn8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            fiVar = new fi(f, i, d01Var, krdVar);
        } else {
            fiVar = null;
        }
        SpannableStringBuilder S2 = an.S2(str4, -1, 0, fiVar, null);
        SpannableString spannableString = new SpannableString("TON");
        hr2 hr2Var = new hr2(2131231969, 0);
        hr2Var.d = false;
        hr2Var.I = an.M(13.0f);
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = an.L2(an.X2(str3), spannableString, "TON");
        pj6 pj6Var = new pj6(activity, null);
        pj6Var.setTypeface(an.o());
        pj6Var.setGravity(17);
        int i6 = ord.d5;
        qsd.X(pj6Var, i6, krdVar);
        qsd.G(pj6Var, ord.i6, krdVar);
        pj6Var.setTextSize(1, 16.0f);
        pj6Var.setText(S2);
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = an.M(28.0f);
        int M4 = an.M(28.0f);
        int i7 = ord.Li;
        ShapeDrawable a04 = ord.a0(M3, M4, ord.u0(i7, krdVar));
        msd M5 = qsd.M(i7);
        frameLayout2.setBackground(a04);
        qsd.j(frameLayout2, a04, M5, null, krdVar);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        vg0Var.g(tLObject, je0Var);
        frameLayout2.addView(vg0Var, tzg.e(28, 28, 51));
        TextView textView = new TextView(activity);
        qsd.X(textView, i6, krdVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(p24.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, tzg.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, tzg.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        qsd.X(textView2, i6, krdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, tzg.t(-1, -2, 1, 32, 0, 32, 19));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        z71Var.i(qo6.M0(2131750402, null), false, true);
        z71Var.setOnClickListener(new qk3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(z71Var, tzg.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fiVar != null) {
            z71 z71Var2 = new z71(krdVar, activity, true);
            z71Var2.setRoundRadius(24);
            z71Var2.e();
            if (i == 0) {
                i4 = 2131750414;
            } else {
                i4 = 2131750436;
            }
            z71Var2.i(qo6.M0(i4, null), false, true);
            z71Var2.setOnClickListener(new qk3(fiVar, d01Var, (byte) 17));
            linearLayout.addView(z71Var2, tzg.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        d01Var.Q = linearLayout;
        d01Var.show();
    }

    public static wz4 b(Activity activity, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, final krd krdVar) {
        boolean z;
        CharSequence e;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        char c;
        int i2 = mfe.w0;
        kq7.w1(i2).q4(tL_collectibleInfo.users, false);
        kq7.w1(i2).j4(tL_collectibleInfo.chats, false);
        if (uge.c(i2, str)) {
            long e2 = uge.e(i2, str);
            if (!tL_collectibleInfo.bot_allowed) {
                if (e2 != 0) {
                    uge.f(i2, 5000L, str, 0);
                }
            } else if (e2 == 0) {
                uge.a(i2, str);
            } else {
                uge.b(i2, str, e2);
            }
        }
        final ?? d01Var = new d01(1, krdVar, (Context) activity, false);
        d01Var.k1 = tL_collectibleInfo;
        d01Var.G(ord.b5);
        d01Var.w0 = false;
        LinearLayout m = kl4.m(activity, 1);
        final String p = qz6.p(kq7.w1(mfe.w0).S2, "/", str, new StringBuilder());
        a05 a05Var = new a05(activity, str, tL_collectibleInfo.backdrop);
        m.addView(a05Var, tzg.o(-1, 198));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(ord.d0(553648127, 1, -1));
        imageView.setContentDescription(qo6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        wm0 wm0Var = new wm0(i2, (Object) str, (Serializable) zArr, (Dialog) d01Var, (Object) a05Var, (Object) activity, (Object) krdVar, (Object) tL_collectibleInfo, (byte) 2);
        wm0Var.run();
        if (!zArr[0]) {
            tge.c(i2, str, d01Var, wm0Var);
        }
        imageView.setOnClickListener(new sz4((wz4) d01Var, imageView, krdVar, zArr, i2, str, activity, tL_collectibleInfo));
        a05Var.addView(imageView, tzg.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        vk0 h = vk0.h();
        long j = tL_collectibleInfo.amount;
        String str2 = tL_collectibleInfo.currency;
        String f = vk0.f(str2, h.g(str2), j, true);
        if (!"TON".equals(tL_collectibleInfo.crypto_currency) && !"GRAM".equals(tL_collectibleInfo.crypto_currency)) {
            z = false;
        } else {
            z = true;
        }
        long j2 = tL_collectibleInfo.crypto_amount;
        if (z) {
            e = u1f.f(u1f.d(j2), false);
        } else {
            e = h.e(j2, tL_collectibleInfo.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new zw4(ord.t6, krdVar), length, spannableStringBuilder2.length(), 33);
        }
        wmd wmdVar = new wmd(activity, krdVar);
        vmd[] vmdVarArr = new vmd[1];
        if (!TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            final String str3 = tL_collectibleInfo.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = geb.V0(wmdVar, qo6.M0(2131749963, null), str3, 15.0f, -0.6f, krdVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), an.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            c = 0;
            V0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    krd krdVar2 = krdVar;
                    wz4 wz4Var = d01Var;
                    String str4 = str3;
                    switch (b) {
                        case 0:
                            an.g(str4);
                            sw2.v(null, 2131742646, new x51(wz4Var.c, krdVar2), 2131623994, 36);
                            return;
                        default:
                            an.g(str4);
                            new x51(wz4Var.c, krdVar2).k(false).j();
                            return;
                    }
                }
            });
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            c = 0;
        }
        wmdVar.g(qo6.M0(2131750401, null), qo6.f0(tL_collectibleInfo.purchase_date), vmdVarArr, null);
        vmdVarArr[c].setMinWidth(an.M(102.33f));
        wmdVar.g(qo6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(wmdVar, tzg.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        pj6 pj6Var = new pj6(activity, krdVar);
        pj6Var.setTextSize(1, 12.0f);
        pj6Var.setGravity(17);
        qsd.X(pj6Var, ord.s6, krdVar);
        qsd.G(pj6Var, ord.D6, krdVar);
        m.addView(pj6Var, tzg.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        z71Var.i(qo6.M0(2131750414, null), false, true);
        z71Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                krd krdVar2 = krdVar;
                wz4 wz4Var = d01Var;
                String str4 = p;
                switch (b) {
                    case 0:
                        an.g(str4);
                        sw2.v(null, 2131742646, new x51(wz4Var.c, krdVar2), 2131623994, 36);
                        return;
                    default:
                        an.g(str4);
                        new x51(wz4Var.c, krdVar2).k(false).j();
                        return;
                }
            }
        });
        m.addView(z71Var, tzg.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        tk7 tk7Var = new tk7((Object) d01Var, a05Var, i, pj6Var, krdVar, (byte) 14);
        d01Var.l1 = tk7Var;
        tk7Var.run();
        d01Var.Q = m;
        d01Var.show();
        Pattern pattern = tge.a;
        tge.c = new WeakReference(d01Var);
        tge.d = str;
        return d01Var;
    }

    public static int[] c(int i) {
        int[] iArr;
        int c = y51.c(a[i % 19][1]);
        if (c < 0) {
            iArr = null;
        } else {
            iArr = new int[]{y51.b[c], y51.c[c], y51.d[c], y51.e[c]};
        }
        if (iArr != null) {
            return iArr;
        }
        return new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
