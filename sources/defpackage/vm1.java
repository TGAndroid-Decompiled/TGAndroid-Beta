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
public final class vm1 implements View.OnClickListener {
    public final byte a;
    public final hw1 b;

    public vm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void onClick(View view) {
        hw1 hw1Var;
        boolean z;
        int i;
        int i2;
        ca7 ca7Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                hw1 hw1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hw1Var2.r);
                hw1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                hw1 hw1Var3 = this.b;
                da6.i1(hw1Var3, hw1Var3.S1, hw1Var3.T1, hw1Var3.l6, false);
                return;
            case 2:
                hw1 hw1Var4 = this.b;
                if (hw1Var4.Z3 != null) {
                    hw1Var4.pc(!hw1Var4.Hd.f);
                    return;
                }
                return;
            case 3:
                this.b.Lb(!hw1Var.D0.O);
                return;
            case 4:
                hw1 hw1Var5 = this.b;
                os1 os1Var = hw1Var5.X1;
                if (os1Var != null) {
                    os1Var.setReversed(true);
                    hw1Var5.X1.getAdapter().l0 = true;
                    hw1Var5.z5();
                }
                hw1Var5.h3.setVisibility(8);
                hw1Var5.i3.setVisibility(8);
                hw1Var5.C3 = true;
                hw1Var5.D3 = null;
                hw1Var5.E3 = null;
                hw1Var5.k0.setSearchFieldHint(jh6.M0(2131745413, null));
                hw1Var5.k0.setSearchFieldCaption(jh6.M0(2131745422, null));
                am.H3(hw1Var5.k0.getSearchField());
                hw1Var5.k0.o();
                return;
            case 5:
                hw1 hw1Var6 = this.b;
                if (hw1Var6.getParentActivity() != null) {
                    t7 t7Var = hw1Var6.k0;
                    if (t7Var != null) {
                        am.w1(t7Var.getSearchField());
                    }
                    hw1Var6.showDialog((vy0) ck.o(hw1Var6.getParentActivity(), new pt1(hw1Var6), hw1Var6.Ha).a);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                hw1 hw1Var7 = this.b;
                long j = hw1Var7.l6;
                TLRPC.User user = hw1Var7.f;
                TLRPC.Chat chat = hw1Var7.e;
                TLRPC.EncryptedChat encryptedChat = hw1Var7.h;
                if (hw1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                ck.g0(hw1Var7, j, user, chat, encryptedChat, z2, hw1Var7.s8, new lo1(hw1Var7, (byte) 2), hw1Var7.Ha);
                return;
            case 8:
                this.b.z8();
                return;
            case 9:
                hw1 hw1Var8 = this.b;
                if (hw1Var8.r4 != null) {
                    z6c z6cVar = hw1Var8.getMessagesController().j4;
                    long j2 = hw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = hw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    z6cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                hw1Var8.Dd();
                hw1Var8.Rc(z);
                hw1Var8.Cd(true);
                return;
            case 10:
                hw1 hw1Var9 = this.b;
                long j3 = hw1Var9.l6;
                if (hw1Var9.h != null) {
                    j3 = hw1Var9.f.id;
                }
                hw1Var9.ad = false;
                hw1Var9.getMessagesController().f2(j3, hw1Var9.f, hw1Var9.e);
                hw1Var9.Cd(true);
                hw1Var9.Zc(true);
                return;
            case 11:
                hw1 hw1Var10 = this.b;
                hw1Var10.R4 = true;
                if (hw1Var10.k8() && !hw1Var10.x4) {
                    hw1Var10.k((int) hw1Var10.s4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = hw1Var10.Z4;
                if (i4 != 0) {
                    if (!hw1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) j10.g(1, hw1Var10.V4)).intValue()) {
                            i = ((Integer) hw1Var10.V4.get(0)).intValue() + 1;
                            hw1Var10.c5 = true;
                        } else {
                            hw1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    hw1Var10.b5 = i;
                    if (!hw1Var10.c5) {
                        i = -i;
                    }
                    hw1Var10.k(i4, 0, true, 0, true, i);
                    hw1Var10.fd();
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
                hw1 hw1Var11 = this.b;
                hw1Var11.showDialog(new os8((e) hw1Var11, 28, true));
                return;
            case 15:
                hw1 hw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", hw1Var12.a());
                hw1Var12.presentFragment(new cb2(bundle2));
                return;
            case 16:
                this.b.H8();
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
                hw1 hw1Var13 = this.b;
                SparseArray[] sparseArrayArr = hw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (ca7Var == null && sparseArrayArr[i5].size() != 0) {
                        ca7Var = (ca7) hw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    hw1Var13.p6[i5].clear();
                    hw1Var13.q6[i5].clear();
                }
                hw1Var13.C7();
                if (ca7Var != null && ((i2 = ca7Var.k.id) > 0 || (i2 < 0 && hw1Var13.h != null))) {
                    hw1Var13.fc(ca7Var);
                }
                hw1Var13.jd(0, true);
                hw1Var13.Jd(false);
                hw1Var13.wd();
                return;
            case 21:
                this.b.N5(true);
                return;
            case 22:
                hw1 hw1Var14 = this.b;
                ca7 ca7Var2 = hw1Var14.v5;
                if (ca7Var2 != null) {
                    hw1Var14.Z9(ca7Var2, false, false);
                    v11.t(hw1Var14.getParentActivity(), Uri.parse(hw1Var14.v5.T0), true, false, false, null, null, false, hw1Var14.getMessagesController().n4.K2.f, false, false);
                    return;
                }
                return;
            case 23:
                hw1 hw1Var15 = this.b;
                if (am.g(hw1Var15.v5.W0)) {
                    new m41(x21.a(hw1Var15.getParentActivity()), hw1Var15.Ha).i(jh6.M0(2131743766, null)).j();
                    return;
                }
                return;
            case 24:
                hw1 hw1Var16 = this.b;
                if (am.g(hw1Var16.v5.X0)) {
                    new m41(x21.a(hw1Var16.getParentActivity()), hw1Var16.Ha).i(jh6.M0(2131743766, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.M8();
                return;
            case 26:
                hw1 hw1Var17 = this.b;
                if (hw1Var17.m1 != null && hw1Var17.getParentActivity() != null) {
                    vy0 h = gp9.h(1, null, hw1Var17.m1.getContext(), false);
                    Activity parentActivity = hw1Var17.getParentActivity();
                    fw1 fw1Var = hw1Var17.Ha;
                    final dz8 dz8Var = new dz8(parentActivity, (byte) 11);
                    LinearLayout l = ku2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(jh6.M0(2131744830, null));
                    textView.setTypeface(am.o());
                    int i6 = jwb.G6;
                    hxb.X(textView, i6, fw1Var);
                    textView.setTextSize(1, 20.0f);
                    hc6 hc6Var = new hc6(parentActivity, fw1Var);
                    hc6Var.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description1"), fw1Var, null));
                    hxb.G(hc6Var, jwb.Xc, fw1Var);
                    hxb.X(hc6Var, i6, fw1Var);
                    hc6Var.setTextSize(1, 14.0f);
                    hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
                    hc6Var.setOnLinkPressListener(new gc6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            dz8 dz8Var2 = dz8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                            }
                        }
                    });
                    hc6 hc6Var2 = new hc6(parentActivity, null);
                    hc6Var2.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description2"), fw1Var, null));
                    hxb.X(hc6Var2, i6, fw1Var);
                    hc6Var2.setTextSize(1, 14.0f);
                    hc6Var2.setLineSpacing(am.M(2.0f), 1.0f);
                    hc6Var2.setOnLinkPressListener(new gc6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            dz8 dz8Var2 = dz8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                            }
                        }
                    });
                    hc6 hc6Var3 = new hc6(parentActivity, null);
                    hc6Var3.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description3"), fw1Var, null));
                    hxb.X(hc6Var3, i6, fw1Var);
                    hc6Var3.setTextSize(1, 14.0f);
                    hc6Var3.setLineSpacing(am.M(2.0f), 1.0f);
                    hc6Var3.setOnLinkPressListener(new gc6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            dz8 dz8Var2 = dz8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(dz8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = jwb.Di;
                    paint.setColor(jwb.w0(i7, fw1Var));
                    paint.setStrokeWidth(am.M(1.0f));
                    ny0 ny0Var = new ny0(parentActivity, paint);
                    ny0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    ny0Var.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                    ny0Var.setText(jh6.M0(2131744831, null));
                    hxb.X(ny0Var, i7, fw1Var);
                    int i8 = jwb.h5;
                    pg0 e = awb.e(jwb.w0(i8, fw1Var), 4.0f);
                    dxb M = hxb.M(i8);
                    dxb e2 = hxb.e(i8);
                    ny0Var.setBackground(e);
                    hxb.j(ny0Var, e, M, e2, fw1Var);
                    ny0Var.setTextSize(1, 14.0f);
                    ny0Var.setGravity(16);
                    hc6 hc6Var4 = new hc6(parentActivity, null);
                    hc6Var4.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description4"), fw1Var, null));
                    hc6Var4.setLineSpacing(am.M(2.0f), 1.0f);
                    hxb.X(hc6Var4, i6, fw1Var);
                    hc6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(textView);
                    hc6Var.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var, b1f.t(-1, -2, 0, 0, 18, 0, 0));
                    hc6Var2.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var2, b1f.t(-1, -2, 0, 0, 24, 0, 0));
                    hc6Var3.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var3, b1f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(ny0Var, b1f.t(-2, 34, 1, 22, 14, 22, 0));
                    hc6Var4.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var4, b1f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(dz8Var.getContext());
                    scrollView.addView(l);
                    dz8Var.addView(scrollView, b1f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = dz8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                hw1 hw1Var18 = this.b;
                ca7 ca7Var3 = hw1Var18.H5;
                if (ca7Var3 != null) {
                    hw1Var18.k(ca7Var3.f1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                hw1 hw1Var19 = this.b;
                if (hw1Var19.j8()) {
                    str = "";
                }
                hw1Var19.Ca(str);
                return;
            default:
                hw1 hw1Var20 = this.b;
                hw1Var20.j6();
                hw1Var20.N3.m(hw1Var20.l6, jh6.M0(2131752855, null), 18);
                return;
        }
    }
}
