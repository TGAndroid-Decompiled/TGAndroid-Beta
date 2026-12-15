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
public final class m2b implements zmc {
    public final byte a;
    public final t4b b;
    public final u25[] c;

    public m2b(t4b t4bVar, u25[] u25VarArr, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = u25VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u25[] u25VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                u25 u25Var = u25VarArr[0];
                if (u25Var != null) {
                    u25Var.dismiss();
                }
                this.b.J1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                t4b t4bVar = this.b;
                if (i == 0) {
                    u25 u25Var2 = u25VarArr[0];
                    TL_stars.TL_starGiftUnique x1 = t4bVar.x1();
                    if (t4bVar.B2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
                        long e = glc.h(t4bVar.a).e();
                        TextView textView = new TextView(t4bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = eyb.l5;
                        gzb.X(textView, i2, t4bVar.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new rh6(bm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = mj7.s1(t4bVar.a).j1(e);
                        depositstargift.slug = x1.slug;
                        ConnectionsManager.getInstance(t4bVar.a).sendRequestTyped(depositstargift, new tc((byte) 0), new fa5(t4bVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                        String M0 = ii6.M0(2131750056, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ii6.M0(2131750054, null);
                        TLRPC.User f = glc.h(t4bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(t4bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(t4bVar.getContext());
                        int M = bm.M(20.0f);
                        int i3 = eyb.d5;
                        ShapeDrawable Y = eyb.Y(M, eyb.p1(0.045f, eyb.u0(i3, t4bVar.H0)));
                        czb K = gzb.K(0.045f, i3);
                        ayb aybVar = t4bVar.H0;
                        frameLayout.setBackground(Y);
                        gzb.j(frameLayout, Y, K, null, aybVar);
                        mf0 mf0Var = new mf0(t4bVar.getContext());
                        mf0Var.setRoundRadius(bm.M(21.0f));
                        ad0 ad0Var = new ad0((ayb) null);
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout.addView(mf0Var, j3f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(t4bVar.getContext());
                        zu2.r(textView2, 1, 16.0f);
                        gzb.X(textView2, i3, t4bVar.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(ry3.m(tlc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, j3f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(t4bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        gzb.X(textView3, i2, t4bVar.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                wf8 g = wf8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (tlc.p(f) != null) {
                                textView3.setText("@" + tlc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, j3f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, j3f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(t4bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        gzb.X(textView4, i3, t4bVar.H0);
                        qs9.p(textView4, 17, null, 2131750057);
                        linearLayout.addView(textView4, j3f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(t4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        t4bVar.W0(linearLayout2, 2131232276, 14, i2, ii6.M0(2131748013, null), true);
                        t4bVar.W0(linearLayout2, 2131231835, 14, i2, ii6.M0(2131746318, null), false);
                        linearLayout.addView(linearLayout2, j3f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, j3f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        deVar.H = (byte) 20;
                        alertDialog$Builder.j(ii6.M0(2131750058, null), new xp1(t4bVar, e, stargiftdepositpayloadArr, jArr, u25Var2));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        deVar.setOnDismissListener(new bg(zArr, runnableArr, (byte) 15));
                        deVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    u25 u25Var3 = u25VarArr[0];
                    TL_stars.TL_starGiftUnique x12 = t4bVar.x1();
                    if (t4bVar.B2() != null && x12 != null && !TextUtils.isEmpty(x12.slug)) {
                        de deVar2 = new de(3, t4bVar.H0, t4bVar.getContext());
                        deVar2.r(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = mj7.s1(t4bVar.a).j1(longValue);
                        depositstargift2.slug = x12.slug;
                        ConnectionsManager.getInstance(t4bVar.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new so3(t4bVar, deVar2, u25Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
