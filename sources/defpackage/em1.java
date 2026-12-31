package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class em1 implements View.OnClickListener {
    public final byte a;
    public final wu1 b;

    public em1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void onClick(View view) {
        wu1 wu1Var;
        boolean z;
        int i;
        int i2;
        z77 z77Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                wu1 wu1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wu1Var2.r);
                wu1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                wu1 wu1Var3 = this.b;
                z76.j1(wu1Var3, wu1Var3.W1, wu1Var3.X1, wu1Var3.q6, false);
                return;
            case 2:
                wu1 wu1Var4 = this.b;
                if (wu1Var4.d4 != null) {
                    wu1Var4.Ec(!wu1Var4.Pd.f);
                    return;
                }
                return;
            case 3:
                this.b.Wb(!wu1Var.H0.R);
                return;
            case 4:
                wu1 wu1Var5 = this.b;
                qr1 qr1Var = wu1Var5.b2;
                if (qr1Var != null) {
                    qr1Var.setReversed(true);
                    wu1Var5.b2.getAdapter().o0 = true;
                    wu1Var5.F5();
                }
                wu1Var5.l3.setVisibility(8);
                wu1Var5.m3.setVisibility(8);
                wu1Var5.G3 = true;
                wu1Var5.H3 = null;
                wu1Var5.I3 = null;
                wu1Var5.o0.setSearchFieldHint(rf6.M0(2131745286, null));
                wu1Var5.o0.setSearchFieldCaption(rf6.M0(2131745295, null));
                pm.J3(wu1Var5.o0.getSearchField());
                wu1Var5.o0.o();
                return;
            case 5:
                wu1 wu1Var6 = this.b;
                if (wu1Var6.getParentActivity() != null) {
                    t7 t7Var = wu1Var6.o0;
                    if (t7Var != null) {
                        pm.x1(t7Var.getSearchField());
                    }
                    wu1Var6.showDialog((sy0) sk.o(wu1Var6.getParentActivity(), new os1(wu1Var6), wu1Var6.Na).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                wu1 wu1Var7 = this.b;
                long j = wu1Var7.q6;
                s8d s8dVar = wu1Var7.f;
                iqb iqbVar = wu1Var7.e;
                TLRPC.EncryptedChat encryptedChat = wu1Var7.h;
                if (wu1Var7.g2.getTag(2131296587) != null) {
                    z2 = true;
                }
                sk.g0(wu1Var7, j, s8dVar, iqbVar, encryptedChat, z2, wu1Var7.y8, new tn1(wu1Var7, (byte) 2), wu1Var7.Na);
                return;
            case 8:
                this.b.J8();
                return;
            case 9:
                wu1 wu1Var8 = this.b;
                if (wu1Var8.v4 != null) {
                    r5f r5fVar = wu1Var8.getMessagesController().m4;
                    long j2 = wu1Var8.e.id;
                    fyb fybVar = wu1Var8.v4;
                    int i3 = fybVar.id;
                    z = false;
                    fybVar.closed = false;
                    r5fVar.A(i3, j2, false);
                } else {
                    z = false;
                }
                wu1Var8.Vd();
                wu1Var8.hd(z);
                wu1Var8.Ud(true);
                return;
            case 10:
                wu1 wu1Var9 = this.b;
                long j3 = wu1Var9.q6;
                if (wu1Var9.h != null) {
                    j3 = wu1Var9.f.id;
                }
                wu1Var9.id = false;
                wu1Var9.getMessagesController().j2(j3, wu1Var9.f, wu1Var9.e);
                wu1Var9.Ud(true);
                wu1Var9.rd(true);
                return;
            case 11:
                wu1 wu1Var10 = this.b;
                wu1Var10.W4 = true;
                if (wu1Var10.u8() && !wu1Var10.B4) {
                    wu1Var10.k((int) wu1Var10.w4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = wu1Var10.e5;
                if (i4 != 0) {
                    if (!wu1Var10.a5.isEmpty()) {
                        if (i4 == ((Integer) c50.g(1, wu1Var10.a5)).intValue()) {
                            i = ((Integer) wu1Var10.a5.get(0)).intValue() + 1;
                            wu1Var10.h5 = true;
                        } else {
                            wu1Var10.h5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    wu1Var10.g5 = i;
                    if (!wu1Var10.h5) {
                        i = -i;
                    }
                    wu1Var10.k(i4, 0, true, 0, true, i);
                    wu1Var10.xd();
                    return;
                }
                return;
            case 12:
                this.b.Ia(false);
                return;
            case 13:
                this.b.I8();
                return;
            case 14:
                wu1 wu1Var11 = this.b;
                wu1Var11.showDialog(new gq8((e) wu1Var11, 28, true));
                return;
            case 15:
                wu1 wu1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", wu1Var12.a());
                wu1Var12.presentFragment(new u92(bundle2));
                return;
            case 16:
                this.b.R8();
                return;
            case 17:
                this.b.Y9();
                return;
            case 18:
                this.b.Z9();
                return;
            case 19:
                this.b.Ba(false);
                return;
            case 20:
                wu1 wu1Var13 = this.b;
                SparseArray[] sparseArrayArr = wu1Var13.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (z77Var == null && sparseArrayArr[i5].size() != 0) {
                        z77Var = (z77) wu1Var13.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    wu1Var13.u6[i5].clear();
                    wu1Var13.v6[i5].clear();
                }
                wu1Var13.K7();
                if (z77Var != null && ((i2 = z77Var.k.id) > 0 || (i2 < 0 && wu1Var13.h != null))) {
                    wu1Var13.uc(z77Var);
                }
                wu1Var13.Bd(0, true);
                wu1Var13.be(false);
                wu1Var13.Od();
                return;
            case 21:
                this.b.T5(true);
                return;
            case 22:
                wu1 wu1Var14 = this.b;
                z77 z77Var2 = wu1Var14.A5;
                if (z77Var2 != null) {
                    wu1Var14.ja(z77Var2, false, false);
                    j4h.t(wu1Var14.getParentActivity(), Uri.parse(wu1Var14.A5.T0), true, false, false, null, null, false, wu1Var14.getMessagesController().r4.S2.f, false, false);
                    return;
                }
                return;
            case 23:
                this.b.W8();
                return;
            case 24:
                wu1 wu1Var15 = this.b;
                if (pm.g(wu1Var15.A5.W0)) {
                    new j41(w21.a(wu1Var15.getParentActivity()), wu1Var15.Na).i(rf6.M0(2131743607, null)).j();
                    return;
                }
                return;
            case 25:
                wu1 wu1Var16 = this.b;
                if (pm.g(wu1Var16.A5.X0)) {
                    new j41(w21.a(wu1Var16.getParentActivity()), wu1Var16.Na).i(rf6.M0(2131743607, null)).j();
                    return;
                }
                return;
            case 26:
                wu1 wu1Var17 = this.b;
                if (wu1Var17.q1 != null && wu1Var17.getParentActivity() != null) {
                    sy0 g = dd8.g(1, null, wu1Var17.q1.getContext(), false);
                    Activity parentActivity = wu1Var17.getParentActivity();
                    uu1 uu1Var = wu1Var17.Na;
                    final yi8 yi8Var = new yi8(parentActivity, (byte) 16);
                    LinearLayout n = of4.n(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(rf6.M0(2131744672, null));
                    textView.setTypeface(pm.o());
                    int i6 = ave.A6;
                    bwe.X(textView, i6, uu1Var);
                    textView.setTextSize(1, 20.0f);
                    aa6 aa6Var = new aa6(parentActivity, uu1Var);
                    aa6Var.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description1"), uu1Var, null));
                    bwe.G(aa6Var, ave.Rc, uu1Var);
                    bwe.X(aa6Var, i6, uu1Var);
                    aa6Var.setTextSize(1, 14.0f);
                    aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                    aa6Var.setOnLinkPressListener(new z96() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            yi8 yi8Var2 = yi8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                            }
                        }
                    });
                    aa6 aa6Var2 = new aa6(parentActivity, null);
                    aa6Var2.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description2"), uu1Var, null));
                    bwe.X(aa6Var2, i6, uu1Var);
                    aa6Var2.setTextSize(1, 14.0f);
                    aa6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
                    aa6Var2.setOnLinkPressListener(new z96() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            yi8 yi8Var2 = yi8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                            }
                        }
                    });
                    aa6 aa6Var3 = new aa6(parentActivity, null);
                    aa6Var3.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description3"), uu1Var, null));
                    bwe.X(aa6Var3, i6, uu1Var);
                    aa6Var3.setTextSize(1, 14.0f);
                    aa6Var3.setLineSpacing(pm.M(2.0f), 1.0f);
                    aa6Var3.setOnLinkPressListener(new z96() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            yi8 yi8Var2 = yi8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(yi8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = ave.xi;
                    paint.setColor(ave.u0(i7, uu1Var));
                    paint.setStrokeWidth(pm.M(1.0f));
                    ky0 ky0Var = new ky0(parentActivity, paint);
                    ky0Var.setOnClickListener(new i6(parentActivity, (byte) 17));
                    ky0Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                    ky0Var.setText(rf6.M0(2131744673, null));
                    bwe.X(ky0Var, i7, uu1Var);
                    int i8 = ave.b5;
                    rq9 e = sue.e(ave.u0(i8, uu1Var), 4.0f);
                    xve M = bwe.M(i8);
                    xve e2 = bwe.e(i8);
                    ky0Var.setBackground(e);
                    bwe.j(ky0Var, e, M, e2, uu1Var);
                    ky0Var.setTextSize(1, 14.0f);
                    ky0Var.setGravity(16);
                    aa6 aa6Var4 = new aa6(parentActivity, null);
                    aa6Var4.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description4"), uu1Var, null));
                    aa6Var4.setLineSpacing(pm.M(2.0f), 1.0f);
                    bwe.X(aa6Var4, i6, uu1Var);
                    aa6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(textView);
                    aa6Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var, g2i.t(-1, -2, 0, 0, 18, 0, 0));
                    aa6Var2.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var2, g2i.t(-1, -2, 0, 0, 24, 0, 0));
                    aa6Var3.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var3, g2i.t(-1, -2, 0, 0, 24, 0, 0));
                    n.addView(ky0Var, g2i.t(-2, 34, 1, 22, 14, 22, 0));
                    aa6Var4.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var4, g2i.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(yi8Var.getContext());
                    scrollView.addView(n);
                    yi8Var.addView(scrollView, g2i.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.Q = yi8Var;
                    g.show();
                    return;
                }
                return;
            case 27:
                wu1 wu1Var18 = this.b;
                z77 z77Var3 = wu1Var18.M5;
                if (z77Var3 != null) {
                    wu1Var18.k(z77Var3.j1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                wu1 wu1Var19 = this.b;
                if (wu1Var19.t8()) {
                    str = "";
                }
                wu1Var19.Ma(str);
                return;
            default:
                wu1 wu1Var20 = this.b;
                wu1Var20.o6();
                wu1Var20.R3.m(wu1Var20.q6, rf6.M0(2131752823, null), 18);
                return;
        }
    }
}
