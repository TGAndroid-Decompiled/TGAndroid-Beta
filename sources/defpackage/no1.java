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
public final class no1 implements View.OnClickListener {
    public final byte a;
    public final yx1 b;

    public no1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void onClick(View view) {
        yx1 yx1Var;
        boolean z;
        int i;
        int i2;
        fi7 fi7Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                yx1 yx1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yx1Var2.r);
                yx1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                yx1 yx1Var3 = this.b;
                rh6.j1(yx1Var3, yx1Var3.W1, yx1Var3.X1, yx1Var3.p6, false);
                return;
            case 2:
                yx1 yx1Var4 = this.b;
                if (yx1Var4.d4 != null) {
                    yx1Var4.yc(!yx1Var4.Od.f);
                    return;
                }
                return;
            case 3:
                this.b.Sb(!yx1Var.H0.R);
                return;
            case 4:
                yx1 yx1Var5 = this.b;
                du1 du1Var = yx1Var5.b2;
                if (du1Var != null) {
                    du1Var.setReversed(true);
                    yx1Var5.b2.getAdapter().o0 = true;
                    yx1Var5.E5();
                }
                yx1Var5.l3.setVisibility(8);
                yx1Var5.m3.setVisibility(8);
                yx1Var5.G3 = true;
                yx1Var5.H3 = null;
                yx1Var5.I3 = null;
                yx1Var5.o0.setSearchFieldHint(xo6.M0(2131745316, null));
                yx1Var5.o0.setSearchFieldCaption(xo6.M0(2131745325, null));
                cn.I3(yx1Var5.o0.getSearchField());
                yx1Var5.o0.o();
                return;
            case 5:
                yx1 yx1Var6 = this.b;
                if (yx1Var6.getParentActivity() != null) {
                    t7 t7Var = yx1Var6.o0;
                    if (t7Var != null) {
                        cn.x1(t7Var.getSearchField());
                    }
                    yx1Var6.showDialog((i01) el.o(yx1Var6.getParentActivity(), new fv1(yx1Var6), yx1Var6.Ma).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                yx1 yx1Var7 = this.b;
                long j = yx1Var7.p6;
                TLRPC.User user = yx1Var7.f;
                TLRPC.Chat chat = yx1Var7.e;
                TLRPC.EncryptedChat encryptedChat = yx1Var7.h;
                if (yx1Var7.g2.getTag(2131296587) != null) {
                    z2 = true;
                }
                el.g0(yx1Var7, j, user, chat, encryptedChat, z2, yx1Var7.x8, new dq1(yx1Var7, (byte) 2), yx1Var7.Ma);
                return;
            case 8:
                this.b.F8();
                return;
            case 9:
                yx1 yx1Var8 = this.b;
                if (yx1Var8.v4 != null) {
                    qjc qjcVar = yx1Var8.getMessagesController().m4;
                    long j2 = yx1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = yx1Var8.v4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    qjcVar.A(i3, j2, false);
                } else {
                    z = false;
                }
                yx1Var8.Od();
                yx1Var8.bd(z);
                yx1Var8.Nd(true);
                return;
            case 10:
                yx1 yx1Var9 = this.b;
                long j3 = yx1Var9.p6;
                if (yx1Var9.h != null) {
                    j3 = yx1Var9.f.id;
                }
                yx1Var9.hd = false;
                yx1Var9.getMessagesController().i2(j3, yx1Var9.f, yx1Var9.e);
                yx1Var9.Nd(true);
                yx1Var9.kd(true);
                return;
            case 11:
                yx1 yx1Var10 = this.b;
                yx1Var10.V4 = true;
                if (yx1Var10.q8() && !yx1Var10.B4) {
                    yx1Var10.l((int) yx1Var10.w4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = yx1Var10.d5;
                if (i4 != 0) {
                    if (!yx1Var10.Z4.isEmpty()) {
                        if (i4 == ((Integer) y50.g(1, yx1Var10.Z4)).intValue()) {
                            i = ((Integer) yx1Var10.Z4.get(0)).intValue() + 1;
                            yx1Var10.g5 = true;
                        } else {
                            yx1Var10.g5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    yx1Var10.f5 = i;
                    if (!yx1Var10.g5) {
                        i = -i;
                    }
                    yx1Var10.l(i4, 0, true, 0, true, i);
                    yx1Var10.qd();
                    return;
                }
                return;
            case 12:
                this.b.Ea(false);
                return;
            case 13:
                this.b.E8();
                return;
            case 14:
                yx1 yx1Var11 = this.b;
                yx1Var11.showDialog(new z19((e) yx1Var11, 28, true));
                return;
            case 15:
                yx1 yx1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", yx1Var12.a());
                yx1Var12.presentFragment(new jd2(bundle2));
                return;
            case 16:
                this.b.N8();
                return;
            case 17:
                this.b.U9();
                return;
            case 18:
                this.b.V9();
                return;
            case 19:
                this.b.xa(false);
                return;
            case 20:
                yx1 yx1Var13 = this.b;
                SparseArray[] sparseArrayArr = yx1Var13.s6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (fi7Var == null && sparseArrayArr[i5].size() != 0) {
                        fi7Var = (fi7) yx1Var13.K6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    yx1Var13.t6[i5].clear();
                    yx1Var13.u6[i5].clear();
                }
                yx1Var13.H7();
                if (fi7Var != null && ((i2 = fi7Var.k.id) > 0 || (i2 < 0 && yx1Var13.h != null))) {
                    yx1Var13.oc(fi7Var);
                }
                yx1Var13.ud(0, true);
                yx1Var13.Ud(false);
                yx1Var13.Hd();
                return;
            case 21:
                this.b.S5(true);
                return;
            case 22:
                yx1 yx1Var14 = this.b;
                fi7 fi7Var2 = yx1Var14.z5;
                if (fi7Var2 != null) {
                    yx1Var14.fa(fi7Var2, false, false);
                    m31.t(yx1Var14.getParentActivity(), Uri.parse(yx1Var14.z5.T0), true, false, false, null, null, false, yx1Var14.getMessagesController().r4.P2.f, false, false);
                    return;
                }
                return;
            case 23:
                yx1 yx1Var15 = this.b;
                if (cn.g(yx1Var15.z5.W0)) {
                    new d61(p41.a(yx1Var15.getParentActivity()), yx1Var15.Ma).i(xo6.M0(2131743640, null)).j();
                    return;
                }
                return;
            case 24:
                yx1 yx1Var16 = this.b;
                if (cn.g(yx1Var16.z5.X0)) {
                    new d61(p41.a(yx1Var16.getParentActivity()), yx1Var16.Ma).i(xo6.M0(2131743640, null)).j();
                    return;
                }
                return;
            case 25:
                yx1 yx1Var17 = this.b;
                if (yx1Var17.q1 != null && yx1Var17.getParentActivity() != null) {
                    i01 h = dg9.h(1, null, yx1Var17.q1.getContext(), false);
                    Activity parentActivity = yx1Var17.getParentActivity();
                    wx1 wx1Var = yx1Var17.Ma;
                    final p89 p89Var = new p89(parentActivity, (byte) 10);
                    LinearLayout m = rl4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(xo6.M0(2131744704, null));
                    textView.setTypeface(cn.o());
                    int i6 = l8c.A6;
                    n9c.X(textView, i6, wx1Var);
                    textView.setTextSize(1, 20.0f);
                    vj6 vj6Var = new vj6(parentActivity, wx1Var);
                    vj6Var.setText(cn.L2(xo6.N0("SponsoredMessageInfo2Description1"), wx1Var, null));
                    n9c.G(vj6Var, l8c.Rc, wx1Var);
                    n9c.X(vj6Var, i6, wx1Var);
                    vj6Var.setTextSize(1, 14.0f);
                    vj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                    vj6Var.setOnLinkPressListener(new uj6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            p89 p89Var2 = p89Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                            }
                        }
                    });
                    vj6 vj6Var2 = new vj6(parentActivity, null);
                    vj6Var2.setText(cn.L2(xo6.N0("SponsoredMessageInfo2Description2"), wx1Var, null));
                    n9c.X(vj6Var2, i6, wx1Var);
                    vj6Var2.setTextSize(1, 14.0f);
                    vj6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
                    vj6Var2.setOnLinkPressListener(new uj6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            p89 p89Var2 = p89Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                            }
                        }
                    });
                    vj6 vj6Var3 = new vj6(parentActivity, null);
                    vj6Var3.setText(cn.L2(xo6.N0("SponsoredMessageInfo2Description3"), wx1Var, null));
                    n9c.X(vj6Var3, i6, wx1Var);
                    vj6Var3.setTextSize(1, 14.0f);
                    vj6Var3.setLineSpacing(cn.M(2.0f), 1.0f);
                    vj6Var3.setOnLinkPressListener(new uj6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            p89 p89Var2 = p89Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(p89Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = l8c.xi;
                    paint.setColor(l8c.u0(i7, wx1Var));
                    paint.setStrokeWidth(cn.M(1.0f));
                    a01 a01Var = new a01(parentActivity, paint);
                    a01Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    a01Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                    a01Var.setText(xo6.M0(2131744705, null));
                    n9c.X(a01Var, i7, wx1Var);
                    int i8 = l8c.b5;
                    l4a e = d8c.e(l8c.u0(i8, wx1Var), 4.0f);
                    j9c M = n9c.M(i8);
                    j9c e2 = n9c.e(i8);
                    a01Var.setBackground(e);
                    n9c.j(a01Var, e, M, e2, wx1Var);
                    a01Var.setTextSize(1, 14.0f);
                    a01Var.setGravity(16);
                    vj6 vj6Var4 = new vj6(parentActivity, null);
                    vj6Var4.setText(cn.L2(xo6.N0("SponsoredMessageInfo2Description4"), wx1Var, null));
                    vj6Var4.setLineSpacing(cn.M(2.0f), 1.0f);
                    n9c.X(vj6Var4, i6, wx1Var);
                    vj6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(textView);
                    vj6Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(vj6Var, mgf.t(-1, -2, 0, 0, 18, 0, 0));
                    vj6Var2.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(vj6Var2, mgf.t(-1, -2, 0, 0, 24, 0, 0));
                    vj6Var3.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(vj6Var3, mgf.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(a01Var, mgf.t(-2, 34, 1, 22, 14, 22, 0));
                    vj6Var4.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(vj6Var4, mgf.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(p89Var.getContext());
                    scrollView.addView(m);
                    p89Var.addView(scrollView, mgf.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.Q = p89Var;
                    h.show();
                    return;
                }
                return;
            case 26:
                this.b.S8();
                return;
            case 27:
                yx1 yx1Var18 = this.b;
                fi7 fi7Var3 = yx1Var18.L5;
                if (fi7Var3 != null) {
                    yx1Var18.l(fi7Var3.i1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                yx1 yx1Var19 = this.b;
                if (yx1Var19.p8()) {
                    str = "";
                }
                yx1Var19.Ia(str);
                return;
            default:
                yx1 yx1Var20 = this.b;
                yx1Var20.o6();
                yx1Var20.R3.m(yx1Var20.p6, xo6.M0(2131752823, null), 18);
                return;
        }
    }
}
