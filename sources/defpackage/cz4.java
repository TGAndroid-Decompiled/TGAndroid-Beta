package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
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
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
public abstract class cz4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        int i2;
        int i3;
        String str2;
        String m;
        String f;
        String str3;
        String str4;
        gh ghVar;
        int i4;
        String m2;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, f6cVar);
            return;
        }
        jz0 jz0Var = new jz0(1, f6cVar, (Context) activity, false);
        jz0Var.G(j6c.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cm.M(80.0f);
        int i5 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i5, f6cVar));
        i7c M2 = m7c.M(i5);
        frameLayout.setBackground(H);
        m7c.j(frameLayout, H, M2, null, f6cVar);
        linearLayout.addView(frameLayout, zdf.t(80, 80, 1, 0, 16, 0, 16));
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
            imageView.setTranslationY(cm.M(2.0f));
        }
        frameLayout.addView((View) imageView, zdf.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = muc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = yj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = yj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = on6.a0(null, null, 2131750442, y40.i("@", str));
            String Q = on6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                m2 = "";
            } else {
                m2 = ny6.m("(", e, ")");
            }
            str3 = on6.a0(null, null, 2131750450, Q, e2, m2);
            f = ny6.o(ep7.s1(ztc.w0).S2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            om8 g = om8.g();
            String a02 = on6.a0(null, null, 2131750471, g.f("+" + str));
            String Q2 = on6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                m = "";
            } else {
                m = ny6.m("(", e, ")");
            }
            String a03 = on6.a0(null, null, 2131750472, Q2, e2, m);
            om8 g2 = om8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            ghVar = new gh(f, i, jz0Var, f6cVar);
        } else {
            ghVar = null;
        }
        SpannableStringBuilder Q22 = cm.Q2(str4, -1, 0, ghVar, null);
        SpannableString spannableString = new SpannableString("TON");
        mq2 mq2Var = new mq2(2131231968, 0);
        mq2Var.d = false;
        mq2Var.I = cm.M(13.0f);
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = cm.J2(cm.V2(str3), spannableString, "TON");
        mi6 mi6Var = new mi6(activity, null);
        mi6Var.setTypeface(cm.o());
        mi6Var.setGravity(17);
        int i6 = j6c.d5;
        m7c.X(mi6Var, i6, f6cVar);
        m7c.G(mi6Var, j6c.i6, f6cVar);
        mi6Var.setTextSize(1, 16.0f);
        mi6Var.setText(Q22);
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = cm.M(28.0f);
        int M4 = cm.M(28.0f);
        int i7 = j6c.Li;
        ShapeDrawable Z = j6c.Z(M3, M4, j6c.u0(i7, f6cVar));
        i7c M5 = m7c.M(i7);
        frameLayout2.setBackground(Z);
        m7c.j(frameLayout2, Z, M5, null, f6cVar);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(28.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        xf0Var.g(tLObject, ld0Var);
        frameLayout2.addView(xf0Var, zdf.e(28, 28, 51));
        TextView textView = new TextView(activity);
        m7c.X(textView, i6, f6cVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(m14.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, zdf.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, zdf.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        m7c.X(textView2, i6, f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, zdf.t(-1, -2, 1, 32, 0, 32, 19));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        f71Var.i(on6.M0(2131750449, null), false, true);
        f71Var.setOnClickListener(new tj3(activity, tL_collectibleInfo, (byte) 17));
        linearLayout.addView(f71Var, zdf.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (ghVar != null) {
            f71 f71Var2 = new f71(f6cVar, activity, true);
            f71Var2.setRoundRadius(24);
            f71Var2.e();
            if (i == 0) {
                i4 = 2131750461;
            } else {
                i4 = 2131750473;
            }
            f71Var2.i(on6.M0(i4, null), false, true);
            f71Var2.setOnClickListener(new tj3(ghVar, jz0Var, (byte) 16));
            linearLayout.addView(f71Var2, zdf.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        jz0Var.Q = linearLayout;
        jz0Var.show();
    }

    public static jz0 b(final Context context, final String str, final TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        boolean z;
        jz0 jz0Var;
        TL_wallet.nftItem nftitem;
        boolean z2;
        boolean z3;
        CharSequence e;
        p1c[] p1cVarArr;
        int i;
        String str2;
        float f;
        int i2;
        String str3;
        int i3;
        final int i4 = ztc.w0;
        ep7.s1(i4).k4(tL_collectibleInfo.users, false);
        ep7.s1(i4).d4(tL_collectibleInfo.chats, false);
        jz0 jz0Var2 = new jz0(1, f6cVar, context, false);
        jz0Var2.G(j6c.b5);
        jz0Var2.w0 = false;
        LinearLayout k = le9.k(context, 1);
        String o = ny6.o(ep7.s1(ztc.w0).S2, "/", str, new StringBuilder());
        bz4 bz4Var = new bz4(context, str, tL_collectibleInfo.backdrop);
        k.addView(bz4Var, zdf.o(-1, 198));
        final ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(j6c.c0(553648127, 1, -1));
        imageView.setContentDescription(on6.M0(2131754834, null));
        Pattern pattern = bvc.a;
        if (!tL_collectibleInfo.is_assigned_to_my_wallet && bvc.e(i4, str) == null) {
            z = false;
        } else {
            z = true;
        }
        TL_wallet.nftItem e2 = bvc.e(i4, str);
        if (e2 != null) {
            hm4 hm4Var = new hm4(jz0Var2, e2, (byte) 18);
            jz0Var = jz0Var2;
            nftitem = e2;
            uy4 uy4Var = new uy4(context, i4, jz0Var, str, tL_collectibleInfo, f6cVar, (byte) 1);
            vy4 vy4Var = new vy4(context, tL_collectibleInfo, (byte) 1);
            LinearLayout linearLayout = new LinearLayout(bz4Var.getContext());
            linearLayout.setOrientation(0);
            z2 = true;
            boolean z4 = false;
            int[] iArr = {2131231127, 2131231187, 2131231124};
            String[] strArr = {on6.M0(2131742414, null), on6.M0(2131750469, null), on6.M0(2131742518, null)};
            Runnable[] runnableArr = {hm4Var, uy4Var, vy4Var};
            bz4Var.w = new je9[3];
            int i5 = 0;
            while (true) {
                je9[] je9VarArr = bz4Var.w;
                if (i5 >= je9VarArr.length) {
                    break;
                }
                Runnable runnable = runnableArr[i5];
                String[] strArr2 = strArr;
                je9VarArr[i5] = new je9(bz4Var.getContext());
                bz4Var.w[i5].a(iArr[i5], strArr2[i5], z4);
                je9 je9Var = bz4Var.w[i5];
                je9Var.b = 11.0f;
                ((TextView) je9Var.d).setTranslationY(cm.M(-1.0f));
                je9 je9Var2 = bz4Var.w[i5];
                int[] iArr2 = bz4Var.L;
                je9Var2.setBackground(j6c.W(lq2.f(0.25f, iArr2[1], iArr2[2]), 285212671, 16, 16));
                bz4Var.w[i5].setOnClickListener(new lq3(runnable, (byte) 4));
                nkf.b(bz4Var.w[i5], 0.075f, 1.5f);
                LinearLayout.LayoutParams p = zdf.p(0, 56, 1.0f, 119);
                if (i5 != bz4Var.w.length - 1) {
                    i3 = cm.M(7.33f);
                } else {
                    i3 = 0;
                }
                p.rightMargin = i3;
                linearLayout.addView(bz4Var.w[i5], p);
                i5++;
                strArr = strArr2;
                z4 = false;
            }
            bz4Var.addView(linearLayout, zdf.d(-1, 56.0f, 80, 9.0f, 0.0f, 9.0f, 14.0f));
            bz4Var.x = 9.67f;
            bz4Var.b();
            bz4Var.getLayoutParams().height = cm.M(268.0f);
        } else {
            jz0Var = jz0Var2;
            nftitem = e2;
            z2 = true;
        }
        final jz0 jz0Var3 = jz0Var;
        final boolean z5 = z;
        final TL_wallet.nftItem nftitem2 = nftitem;
        final f6c f6cVar2 = f6cVar;
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z6;
                jz0 jz0Var4 = jz0.this;
                az0 az0Var = jz0Var4.c;
                f6c f6cVar3 = f6cVar2;
                ImageView imageView2 = imageView;
                y56 I = y56.I(az0Var, f6cVar3, imageView2);
                if (z5 && nftitem2 == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                String M0 = on6.M0(2131750469, null);
                Context context2 = context;
                int i6 = i4;
                String str4 = str;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = tL_collectibleInfo;
                I.l(2131231918, M0, new uy4(context2, i6, jz0Var4, str4, tL_collectibleInfo2, f6cVar3, (byte) 0), z6);
                I.b(2131232279, on6.M0(2131750441, null), new vy4(context2, tL_collectibleInfo2, (byte) 0), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                jz0Var4.v0(imageView2, I, true);
            }
        });
        bz4Var.addView(imageView, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        yj0 h = yj0.h();
        long j = tL_collectibleInfo.amount;
        String str4 = tL_collectibleInfo.currency;
        String f2 = yj0.f(str4, h.g(str4), j, z2);
        if (!"TON".equals(tL_collectibleInfo.crypto_currency) && !"GRAM".equals(tL_collectibleInfo.crypto_currency)) {
            z3 = false;
        } else {
            z3 = true;
        }
        long j2 = tL_collectibleInfo.crypto_amount;
        if (z3) {
            e = yfd.f(yfd.d(j2), false);
        } else {
            e = h.e(j2, tL_collectibleInfo.crypto_currency);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e);
        if (!TextUtils.isEmpty(f2)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append((CharSequence) f2);
            spannableStringBuilder.setSpan(new bw4(j6c.t6, f6cVar2), length, spannableStringBuilder.length(), 33);
        }
        q1c q1cVar = new q1c(context, f6cVar2);
        p1c[] p1cVarArr2 = new p1c[1];
        if (!TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            final String str5 = tL_collectibleInfo.owner_address;
            p1cVarArr = p1cVarArr2;
            TableRow T0 = pcb.T0(q1cVar, on6.M0(2131750010, null), str5, 15.0f, -0.6f, f6cVar);
            f6cVar2 = f6cVar;
            View childAt = T0.getChildAt(0);
            i = i4;
            str2 = o;
            childAt.setPadding(childAt.getPaddingLeft(), cm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            T0.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    f6c f6cVar3 = f6cVar2;
                    jz0 jz0Var4 = jz0Var3;
                    String str6 = str5;
                    switch (b) {
                        case 0:
                            cm.g(str6);
                            xv2.v(null, 2131742719, new d51(jz0Var4.c, f6cVar3), 2131623994, 36);
                            return;
                        default:
                            cm.g(str6);
                            new d51(jz0Var4.c, f6cVar3).k(false).j();
                            return;
                    }
                }
            });
        } else {
            p1cVarArr = p1cVarArr2;
            i = i4;
            str2 = o;
        }
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer != null) {
            long n = gl3.n(peer);
            ju juVar = new ju(jz0Var3, n, (byte) 16);
            TLObject b2 = ep7.s1(i).b2(n);
            if (b2 instanceof TLRPC.User) {
                str3 = muc.k((TLRPC.User) b2, true);
            } else if (b2 instanceof TLRPC.Chat) {
                str3 = ((TLRPC.Chat) b2).title;
            } else {
                str3 = "";
            }
            LinearLayout linearLayout2 = new LinearLayout(bz4Var.getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            GradientDrawable gradientDrawable = new GradientDrawable();
            bz4Var.r = gradientDrawable;
            gradientDrawable.setCornerRadius(cm.M(10.0f));
            GradientDrawable gradientDrawable2 = bz4Var.r;
            int[] iArr3 = bz4Var.L;
            String str6 = str3;
            gradientDrawable2.setColor(lq2.f(0.25f, iArr3[1], iArr3[2]));
            linearLayout2.setBackground(bz4Var.r);
            linearLayout2.setOnClickListener(new kk3(juVar, (byte) 22));
            xf0 xf0Var = new xf0(bz4Var.getContext());
            xf0Var.setRoundRadius(cm.M(8.0f));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.k(b2);
            xf0Var.g(b2, ld0Var);
            linearLayout2.addView(xf0Var, zdf.s(16, 16, 16, 3.33f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(bz4Var.getContext());
            textView.setTextColor(-1);
            textView.setTextSize(1, 11.0f);
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setText(m14.m(cm.V2(on6.a0(null, null, 2131750464, str6)), textView.getPaint().getFontMetricsInt(), false, null, 0));
            textView.setTranslationY(-cm.M(1.0f));
            linearLayout2.addView(textView, zdf.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
            bz4Var.addView(linearLayout2, zdf.d(-2, 20.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f));
            bz4Var.s = linearLayout2;
            bz4Var.b();
        }
        q1cVar.g(on6.M0(2131750448, null), on6.f0(tL_collectibleInfo.purchase_date), p1cVarArr, null);
        p1cVarArr[0].setMinWidth(cm.M(102.33f));
        q1cVar.g(on6.M0(2131750463, null), spannableStringBuilder, null, null);
        k.addView(q1cVar, zdf.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        boolean z6 = tL_collectibleInfo.is_assigned_to_my_wallet;
        if (z6) {
            mi6 mi6Var = new mi6(context, f6cVar2);
            mi6Var.setTextSize(1, 12.0f);
            mi6Var.setGravity(17);
            m7c.X(mi6Var, j6c.s6, f6cVar2);
            m7c.G(mi6Var, j6c.D6, f6cVar2);
            if (tL_collectibleInfo.assigned_to == null) {
                i2 = 2131750456;
            } else {
                i2 = 2131750470;
            }
            mi6Var.setText(cm.G2(cm.Q2(on6.M0(i2, null), -1, 0, new wy0(jz0Var3, (byte) 4), f6cVar2), true));
            k.addView(mi6Var, zdf.k(14.0f, 12.0f, 14.0f, 0.0f, -1, -2));
        }
        f71 f3 = cyb.f(24, f6cVar2, context, true);
        f3.i(on6.M0(2131750461, null), false, true);
        final String str7 = str2;
        f3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                f6c f6cVar3 = f6cVar2;
                jz0 jz0Var4 = jz0Var3;
                String str62 = str7;
                switch (b) {
                    case 0:
                        cm.g(str62);
                        xv2.v(null, 2131742719, new d51(jz0Var4.c, f6cVar3), 2131623994, 36);
                        return;
                    default:
                        cm.g(str62);
                        new d51(jz0Var4.c, f6cVar3).k(false).j();
                        return;
                }
            }
        });
        if (z6) {
            f = 16.0f;
        } else {
            f = 14.0f;
        }
        k.addView(f3, zdf.k(14.0f, f, 14.0f, 8.0f, -1, 48));
        jz0Var3.Q = k;
        jz0Var3.show();
        return jz0Var3;
    }

    public static int[] c(int i) {
        int[] iArr;
        int b = hf0.b(a[i % 19][1]);
        if (b < 0) {
            iArr = null;
        } else {
            iArr = new int[]{hf0.b[b], hf0.c[b], hf0.d[b], hf0.e[b]};
        }
        if (iArr != null) {
            return iArr;
        }
        return new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
