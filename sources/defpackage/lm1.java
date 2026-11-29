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
public final class lm1 implements View.OnClickListener {
    public final byte a;
    public final zv1 b;

    public lm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onClick(View view) {
        zv1 zv1Var;
        boolean z;
        int i;
        int i2;
        s67 s67Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                zv1 zv1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zv1Var2.r);
                zv1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                zv1 zv1Var3 = this.b;
                j66.o1(zv1Var3, zv1Var3.S1, zv1Var3.T1, zv1Var3.l6, false);
                return;
            case 2:
                zv1 zv1Var4 = this.b;
                if (zv1Var4.Z3 != null) {
                    zv1Var4.oc(!zv1Var4.xd.f);
                    return;
                }
                return;
            case 3:
                this.b.Jb(!zv1Var.D0.O);
                return;
            case 4:
                zv1 zv1Var5 = this.b;
                fs1 fs1Var = zv1Var5.X1;
                if (fs1Var != null) {
                    fs1Var.setReversed(true);
                    zv1Var5.X1.getAdapter().l0 = true;
                    zv1Var5.y5();
                }
                zv1Var5.h3.setVisibility(8);
                zv1Var5.i3.setVisibility(8);
                zv1Var5.C3 = true;
                zv1Var5.D3 = null;
                zv1Var5.E3 = null;
                zv1Var5.k0.setSearchFieldHint(nd6.M0(2131745453, null));
                zv1Var5.k0.setSearchFieldCaption(nd6.M0(2131745462, null));
                hm.E3(zv1Var5.k0.getSearchField());
                zv1Var5.k0.o();
                return;
            case 5:
                zv1 zv1Var6 = this.b;
                if (zv1Var6.getParentActivity() != null) {
                    r7 r7Var = zv1Var6.k0;
                    if (r7Var != null) {
                        hm.t1(r7Var.getSearchField());
                    }
                    zv1Var6.showDialog((my0) jk.o(zv1Var6.getParentActivity(), new it1(zv1Var6), zv1Var6.Ca).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                zv1 zv1Var7 = this.b;
                long j = zv1Var7.l6;
                TLRPC.User user = zv1Var7.f;
                TLRPC.Chat chat = zv1Var7.e;
                TLRPC.EncryptedChat encryptedChat = zv1Var7.h;
                if (zv1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                jk.g0(zv1Var7, j, user, chat, encryptedChat, z2, zv1Var7.r8, new co1(zv1Var7, (byte) 2), zv1Var7.Ca);
                return;
            case 8:
                this.b.z8();
                return;
            case 9:
                zv1 zv1Var8 = this.b;
                if (zv1Var8.r4 != null) {
                    s1c s1cVar = zv1Var8.getMessagesController().h4;
                    long j2 = zv1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = zv1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    s1cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                zv1Var8.Bd();
                zv1Var8.Qc(z);
                zv1Var8.Ad(true);
                return;
            case 10:
                zv1 zv1Var9 = this.b;
                long j3 = zv1Var9.l6;
                if (zv1Var9.h != null) {
                    j3 = zv1Var9.f.id;
                }
                zv1Var9.Qc = false;
                zv1Var9.getMessagesController().g2(j3, zv1Var9.f, zv1Var9.e);
                zv1Var9.Ad(true);
                zv1Var9.Xc(true);
                return;
            case 11:
                zv1 zv1Var10 = this.b;
                zv1Var10.R4 = true;
                if (zv1Var10.k8() && !zv1Var10.x4) {
                    zv1Var10.J((int) zv1Var10.s4, 0, 0, 0, true, true);
                    return;
                }
                int i4 = zv1Var10.Z4;
                if (i4 != 0) {
                    if (!zv1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) b10.g(1, zv1Var10.V4)).intValue()) {
                            i = ((Integer) zv1Var10.V4.get(0)).intValue() + 1;
                            zv1Var10.c5 = true;
                        } else {
                            zv1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    zv1Var10.b5 = i;
                    if (!zv1Var10.c5) {
                        i = -i;
                    }
                    zv1Var10.J(i4, 0, 0, i, true, true);
                    zv1Var10.dd();
                    return;
                }
                return;
            case 12:
                this.b.ya(false);
                return;
            case 13:
                this.b.y8();
                return;
            case 14:
                zv1 zv1Var11 = this.b;
                zv1Var11.showDialog(new jn8((e) zv1Var11, 28, true));
                return;
            case 15:
                this.b.H8();
                return;
            case 16:
                zv1 zv1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", zv1Var12.a());
                zv1Var12.presentFragment(new ja2(bundle2));
                return;
            case 17:
                this.b.O9();
                return;
            case 18:
                this.b.P9();
                return;
            case 19:
                this.b.ra(false);
                return;
            case 20:
                zv1 zv1Var13 = this.b;
                SparseArray[] sparseArrayArr = zv1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (s67Var == null && sparseArrayArr[i5].size() != 0) {
                        s67Var = (s67) zv1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    zv1Var13.p6[i5].clear();
                    zv1Var13.q6[i5].clear();
                }
                zv1Var13.C7();
                if (s67Var != null && ((i2 = s67Var.k.id) > 0 || (i2 < 0 && zv1Var13.h != null))) {
                    zv1Var13.ec(s67Var);
                }
                zv1Var13.hd(0, true);
                zv1Var13.Hd(false);
                zv1Var13.ud();
                return;
            case 21:
                this.b.M5(true);
                return;
            case 22:
                zv1 zv1Var14 = this.b;
                s67 s67Var2 = zv1Var14.v5;
                if (s67Var2 != null) {
                    zv1Var14.Z9(s67Var2, false, false);
                    m11.t(zv1Var14.getParentActivity(), Uri.parse(zv1Var14.v5.T0), true, false, false, null, null, false, zv1Var14.getMessagesController().m4.I2.f, false, false);
                    return;
                }
                return;
            case 23:
                this.b.M8();
                return;
            case 24:
                zv1 zv1Var15 = this.b;
                if (hm.g(zv1Var15.v5.W0)) {
                    new d41(o21.a(zv1Var15.getParentActivity()), zv1Var15.Ca).i(nd6.M0(2131743815, null)).j();
                    return;
                }
                return;
            case 25:
                zv1 zv1Var16 = this.b;
                if (hm.g(zv1Var16.v5.X0)) {
                    new d41(o21.a(zv1Var16.getParentActivity()), zv1Var16.Ca).i(nd6.M0(2131743815, null)).j();
                    return;
                }
                return;
            case 26:
                zv1 zv1Var17 = this.b;
                if (zv1Var17.m1 != null && zv1Var17.getParentActivity() != null) {
                    my0 h = mk9.h(1, null, zv1Var17.m1.getContext(), false);
                    Activity parentActivity = zv1Var17.getParentActivity();
                    xv1 xv1Var = zv1Var17.Ca;
                    final xt8 xt8Var = new xt8(parentActivity, (byte) 11);
                    LinearLayout m = ht2.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(nd6.M0(2131744879, null));
                    textView.setTypeface(hm.o());
                    int i6 = brb.G6;
                    asb.X(textView, i6, xv1Var);
                    textView.setTextSize(1, 20.0f);
                    n86 n86Var = new n86(parentActivity, xv1Var);
                    n86Var.setText(hm.H2(nd6.N0("SponsoredMessageInfo2Description1"), xv1Var, null));
                    asb.G(n86Var, brb.Xc, xv1Var);
                    asb.X(n86Var, i6, xv1Var);
                    n86Var.setTextSize(1, 14.0f);
                    n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
                    n86Var.setOnLinkPressListener(new m86() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            xt8 xt8Var2 = xt8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                            }
                        }
                    });
                    n86 n86Var2 = new n86(parentActivity, null);
                    n86Var2.setText(hm.H2(nd6.N0("SponsoredMessageInfo2Description2"), xv1Var, null));
                    asb.X(n86Var2, i6, xv1Var);
                    n86Var2.setTextSize(1, 14.0f);
                    n86Var2.setLineSpacing(hm.L(2.0f), 1.0f);
                    n86Var2.setOnLinkPressListener(new m86() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            xt8 xt8Var2 = xt8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                            }
                        }
                    });
                    n86 n86Var3 = new n86(parentActivity, null);
                    n86Var3.setText(hm.H2(nd6.N0("SponsoredMessageInfo2Description3"), xv1Var, null));
                    asb.X(n86Var3, i6, xv1Var);
                    n86Var3.setTextSize(1, 14.0f);
                    n86Var3.setLineSpacing(hm.L(2.0f), 1.0f);
                    n86Var3.setOnLinkPressListener(new m86() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            xt8 xt8Var2 = xt8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(xt8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = brb.Fi;
                    paint.setColor(brb.v0(i7, xv1Var));
                    paint.setStrokeWidth(hm.L(1.0f));
                    ey0 ey0Var = new ey0(parentActivity, paint);
                    ey0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    ey0Var.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
                    ey0Var.setText(nd6.M0(2131744880, null));
                    asb.X(ey0Var, i7, xv1Var);
                    int i8 = brb.h5;
                    hg0 e = sqb.e(brb.v0(i8, xv1Var), 4.0f);
                    wrb M = asb.M(i8);
                    wrb e2 = asb.e(i8);
                    ey0Var.setBackground(e);
                    asb.j(ey0Var, e, M, e2, xv1Var);
                    ey0Var.setTextSize(1, 14.0f);
                    ey0Var.setGravity(16);
                    n86 n86Var4 = new n86(parentActivity, null);
                    n86Var4.setText(hm.H2(nd6.N0("SponsoredMessageInfo2Description4"), xv1Var, null));
                    n86Var4.setLineSpacing(hm.L(2.0f), 1.0f);
                    asb.X(n86Var4, i6, xv1Var);
                    n86Var4.setTextSize(1, 14.0f);
                    textView.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                    m.addView(textView);
                    n86Var.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                    m.addView(n86Var, dve.t(-1, -2, 0, 0, 18, 0, 0));
                    n86Var2.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                    m.addView(n86Var2, dve.t(-1, -2, 0, 0, 24, 0, 0));
                    n86Var3.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                    m.addView(n86Var3, dve.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(ey0Var, dve.t(-2, 34, 1, 22, 14, 22, 0));
                    n86Var4.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                    m.addView(n86Var4, dve.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(xt8Var.getContext());
                    scrollView.addView(m);
                    xt8Var.addView(scrollView, dve.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.O = xt8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                zv1 zv1Var18 = this.b;
                s67 s67Var3 = zv1Var18.H5;
                if (s67Var3 != null) {
                    zv1Var18.J(s67Var3.e1(), 0, 0, 0, true, true);
                    return;
                }
                return;
            case 28:
                zv1 zv1Var19 = this.b;
                if (zv1Var19.j8()) {
                    str = "";
                }
                zv1Var19.Ca(str);
                return;
            default:
                zv1 zv1Var20 = this.b;
                zv1Var20.i6();
                zv1Var20.N3.m(zv1Var20.l6, nd6.M0(2131752829, null), 18);
                return;
        }
    }
}
