package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class i2b implements qmc {
    public final byte a;
    public final p4b b;
    public final r25[] c;

    public i2b(p4b p4bVar, r25[] r25VarArr, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = r25VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r25[] r25VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                r25 r25Var = r25VarArr[0];
                if (r25Var != null) {
                    r25Var.dismiss();
                }
                this.b.J1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                p4b p4bVar = this.b;
                if (i == 0) {
                    r25 r25Var2 = r25VarArr[0];
                    TL_stars.TL_starGiftUnique x1 = p4bVar.x1();
                    if (p4bVar.B2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
                        long e = wkc.h(p4bVar.a).e();
                        TextView textView = new TextView(p4bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = vxb.l5;
                        xyb.X(textView, i2, p4bVar.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new oh6(bm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = ij7.s1(p4bVar.a).j1(e);
                        depositstargift.slug = x1.slug;
                        ConnectionsManager.getInstance(p4bVar.a).sendRequestTyped(depositstargift, new tc((byte) 0), new ca5(p4bVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p4bVar.H0, p4bVar.getContext());
                        String M0 = fi6.M0(2131750056, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = fi6.M0(2131750054, null);
                        TLRPC.User f = wkc.h(p4bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(p4bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(p4bVar.getContext());
                        int M = bm.M(20.0f);
                        int i3 = vxb.d5;
                        ShapeDrawable Y = vxb.Y(M, vxb.p1(0.045f, vxb.u0(i3, p4bVar.H0)));
                        tyb K = xyb.K(0.045f, i3);
                        rxb rxbVar = p4bVar.H0;
                        frameLayout.setBackground(Y);
                        xyb.j(frameLayout, Y, K, null, rxbVar);
                        mf0 mf0Var = new mf0(p4bVar.getContext());
                        mf0Var.setRoundRadius(bm.M(21.0f));
                        ad0 ad0Var = new ad0((rxb) null);
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout.addView(mf0Var, x2f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(p4bVar.getContext());
                        zu2.r(textView2, 1, 16.0f);
                        xyb.X(textView2, i3, p4bVar.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(oy3.m(klc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, x2f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(p4bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        xyb.X(textView3, i2, p4bVar.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                sf8 g = sf8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (klc.p(f) != null) {
                                textView3.setText("@" + klc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, x2f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, x2f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(p4bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        xyb.X(textView4, i3, p4bVar.H0);
                        ms9.p(textView4, 17, null, 2131750057);
                        linearLayout.addView(textView4, x2f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(p4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        p4bVar.W0(linearLayout2, 2131232276, 14, i2, fi6.M0(2131748013, null), true);
                        p4bVar.W0(linearLayout2, 2131231835, 14, i2, fi6.M0(2131746318, null), false);
                        linearLayout.addView(linearLayout2, x2f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, x2f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        deVar.H = (byte) 20;
                        alertDialog$Builder.j(fi6.M0(2131750058, null), new xp1(p4bVar, e, stargiftdepositpayloadArr, jArr, r25Var2));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        deVar.setOnDismissListener(new bg(zArr, runnableArr, (byte) 15));
                        deVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    r25 r25Var3 = r25VarArr[0];
                    TL_stars.TL_starGiftUnique x12 = p4bVar.x1();
                    if (p4bVar.B2() != null && x12 != null && !TextUtils.isEmpty(x12.slug)) {
                        de deVar2 = new de(3, p4bVar.H0, p4bVar.getContext());
                        deVar2.r(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = ij7.s1(p4bVar.a).j1(longValue);
                        depositstargift2.slug = x12.slug;
                        ConnectionsManager.getInstance(p4bVar.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new so3(p4bVar, deVar2, r25Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
