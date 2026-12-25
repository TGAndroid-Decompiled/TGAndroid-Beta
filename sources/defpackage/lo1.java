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
public final class lo1 implements View.OnClickListener {
    public final byte a;
    public final wx1 b;

    public lo1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void onClick(View view) {
        wx1 wx1Var;
        boolean z;
        int i;
        int i2;
        qh7 qh7Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                wx1 wx1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wx1Var2.r);
                wx1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                wx1 wx1Var3 = this.b;
                ph6.j1(wx1Var3, wx1Var3.W1, wx1Var3.X1, wx1Var3.p6, false);
                return;
            case 2:
                wx1 wx1Var4 = this.b;
                if (wx1Var4.d4 != null) {
                    wx1Var4.zc(!wx1Var4.Od.f);
                    return;
                }
                return;
            case 3:
                this.b.Tb(!wx1Var.H0.R);
                return;
            case 4:
                wx1 wx1Var5 = this.b;
                bu1 bu1Var = wx1Var5.b2;
                if (bu1Var != null) {
                    bu1Var.setReversed(true);
                    wx1Var5.b2.getAdapter().o0 = true;
                    wx1Var5.E5();
                }
                wx1Var5.l3.setVisibility(8);
                wx1Var5.m3.setVisibility(8);
                wx1Var5.G3 = true;
                wx1Var5.H3 = null;
                wx1Var5.I3 = null;
                wx1Var5.o0.setSearchFieldHint(uo6.M0(2131745319, null));
                wx1Var5.o0.setSearchFieldCaption(uo6.M0(2131745328, null));
                cn.I3(wx1Var5.o0.getSearchField());
                wx1Var5.o0.o();
                return;
            case 5:
                wx1 wx1Var6 = this.b;
                if (wx1Var6.getParentActivity() != null) {
                    t7 t7Var = wx1Var6.o0;
                    if (t7Var != null) {
                        cn.x1(t7Var.getSearchField());
                    }
                    wx1Var6.showDialog((h01) el.o(wx1Var6.getParentActivity(), new dv1(wx1Var6), wx1Var6.Ma).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                wx1 wx1Var7 = this.b;
                long j = wx1Var7.p6;
                TLRPC.User user = wx1Var7.f;
                TLRPC.Chat chat = wx1Var7.e;
                TLRPC.EncryptedChat encryptedChat = wx1Var7.h;
                if (wx1Var7.g2.getTag(2131296587) != null) {
                    z2 = true;
                }
                el.g0(wx1Var7, j, user, chat, encryptedChat, z2, wx1Var7.x8, new bq1(wx1Var7, (byte) 2), wx1Var7.Ma);
                return;
            case 8:
                this.b.G8();
                return;
            case 9:
                wx1 wx1Var8 = this.b;
                if (wx1Var8.v4 != null) {
                    gic gicVar = wx1Var8.getMessagesController().m4;
                    long j2 = wx1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = wx1Var8.v4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    gicVar.A(i3, j2, false);
                } else {
                    z = false;
                }
                wx1Var8.Pd();
                wx1Var8.cd(z);
                wx1Var8.Od(true);
                return;
            case 10:
                wx1 wx1Var9 = this.b;
                long j3 = wx1Var9.p6;
                if (wx1Var9.h != null) {
                    j3 = wx1Var9.f.id;
                }
                wx1Var9.hd = false;
                wx1Var9.getMessagesController().j2(j3, wx1Var9.f, wx1Var9.e);
                wx1Var9.Od(true);
                wx1Var9.ld(true);
                return;
            case 11:
                wx1 wx1Var10 = this.b;
                wx1Var10.V4 = true;
                if (wx1Var10.r8() && !wx1Var10.B4) {
                    wx1Var10.l((int) wx1Var10.w4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = wx1Var10.d5;
                if (i4 != 0) {
                    if (!wx1Var10.Z4.isEmpty()) {
                        if (i4 == ((Integer) y50.g(1, wx1Var10.Z4)).intValue()) {
                            i = ((Integer) wx1Var10.Z4.get(0)).intValue() + 1;
                            wx1Var10.g5 = true;
                        } else {
                            wx1Var10.g5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    wx1Var10.f5 = i;
                    if (!wx1Var10.g5) {
                        i = -i;
                    }
                    wx1Var10.l(i4, 0, true, 0, true, i);
                    wx1Var10.rd();
                    return;
                }
                return;
            case 12:
                this.b.Fa(false);
                return;
            case 13:
                this.b.F8();
                return;
            case 14:
                wx1 wx1Var11 = this.b;
                wx1Var11.showDialog(new a19((e) wx1Var11, 28, true));
                return;
            case 15:
                wx1 wx1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", wx1Var12.a());
                wx1Var12.presentFragment(new id2(bundle2));
                return;
            case 16:
                this.b.O8();
                return;
            case 17:
                this.b.V9();
                return;
            case 18:
                this.b.W9();
                return;
            case 19:
                this.b.ya(false);
                return;
            case 20:
                wx1 wx1Var13 = this.b;
                SparseArray[] sparseArrayArr = wx1Var13.s6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (qh7Var == null && sparseArrayArr[i5].size() != 0) {
                        qh7Var = (qh7) wx1Var13.K6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    wx1Var13.t6[i5].clear();
                    wx1Var13.u6[i5].clear();
                }
                wx1Var13.H7();
                if (qh7Var != null && ((i2 = qh7Var.k.id) > 0 || (i2 < 0 && wx1Var13.h != null))) {
                    wx1Var13.pc(qh7Var);
                }
                wx1Var13.vd(0, true);
                wx1Var13.Vd(false);
                wx1Var13.Id();
                return;
            case 21:
                this.b.S5(true);
                return;
            case 22:
                wx1 wx1Var14 = this.b;
                qh7 qh7Var2 = wx1Var14.z5;
                if (qh7Var2 != null) {
                    wx1Var14.ga(qh7Var2, false, false);
                    k31.t(wx1Var14.getParentActivity(), Uri.parse(wx1Var14.z5.T0), true, false, false, null, null, false, wx1Var14.getMessagesController().r4.P2.f, false, false);
                    return;
                }
                return;
            case 23:
                wx1 wx1Var15 = this.b;
                if (cn.g(wx1Var15.z5.W0)) {
                    new b61(n41.a(wx1Var15.getParentActivity()), wx1Var15.Ma).i(uo6.M0(2131743643, null)).j();
                    return;
                }
                return;
            case 24:
                wx1 wx1Var16 = this.b;
                if (cn.g(wx1Var16.z5.X0)) {
                    new b61(n41.a(wx1Var16.getParentActivity()), wx1Var16.Ma).i(uo6.M0(2131743643, null)).j();
                    return;
                }
                return;
            case 25:
                wx1 wx1Var17 = this.b;
                if (wx1Var17.q1 != null && wx1Var17.getParentActivity() != null) {
                    h01 h = hd9.h(1, null, wx1Var17.q1.getContext(), false);
                    Activity parentActivity = wx1Var17.getParentActivity();
                    ux1 ux1Var = wx1Var17.Ma;
                    final s79 s79Var = new s79(parentActivity, (byte) 10);
                    LinearLayout m = pl4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(uo6.M0(2131744707, null));
                    textView.setTypeface(cn.o());
                    int i6 = d7c.A6;
                    f8c.X(textView, i6, ux1Var);
                    textView.setTextSize(1, 20.0f);
                    tj6 tj6Var = new tj6(parentActivity, ux1Var);
                    tj6Var.setText(cn.L2(uo6.N0("SponsoredMessageInfo2Description1"), ux1Var, null));
                    f8c.G(tj6Var, d7c.Rc, ux1Var);
                    f8c.X(tj6Var, i6, ux1Var);
                    tj6Var.setTextSize(1, 14.0f);
                    tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                    tj6Var.setOnLinkPressListener(new sj6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            s79 s79Var2 = s79Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                            }
                        }
                    });
                    tj6 tj6Var2 = new tj6(parentActivity, null);
                    tj6Var2.setText(cn.L2(uo6.N0("SponsoredMessageInfo2Description2"), ux1Var, null));
                    f8c.X(tj6Var2, i6, ux1Var);
                    tj6Var2.setTextSize(1, 14.0f);
                    tj6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
                    tj6Var2.setOnLinkPressListener(new sj6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            s79 s79Var2 = s79Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                            }
                        }
                    });
                    tj6 tj6Var3 = new tj6(parentActivity, null);
                    tj6Var3.setText(cn.L2(uo6.N0("SponsoredMessageInfo2Description3"), ux1Var, null));
                    f8c.X(tj6Var3, i6, ux1Var);
                    tj6Var3.setTextSize(1, 14.0f);
                    tj6Var3.setLineSpacing(cn.M(2.0f), 1.0f);
                    tj6Var3.setOnLinkPressListener(new sj6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            s79 s79Var2 = s79Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(s79Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = d7c.xi;
                    paint.setColor(d7c.u0(i7, ux1Var));
                    paint.setStrokeWidth(cn.M(1.0f));
                    zz0 zz0Var = new zz0(parentActivity, paint);
                    zz0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    zz0Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                    zz0Var.setText(uo6.M0(2131744708, null));
                    f8c.X(zz0Var, i7, ux1Var);
                    int i8 = d7c.b5;
                    k3a e = v6c.e(d7c.u0(i8, ux1Var), 4.0f);
                    b8c M = f8c.M(i8);
                    b8c e2 = f8c.e(i8);
                    zz0Var.setBackground(e);
                    f8c.j(zz0Var, e, M, e2, ux1Var);
                    zz0Var.setTextSize(1, 14.0f);
                    zz0Var.setGravity(16);
                    tj6 tj6Var4 = new tj6(parentActivity, null);
                    tj6Var4.setText(cn.L2(uo6.N0("SponsoredMessageInfo2Description4"), ux1Var, null));
                    tj6Var4.setLineSpacing(cn.M(2.0f), 1.0f);
                    f8c.X(tj6Var4, i6, ux1Var);
                    tj6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(textView);
                    tj6Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(tj6Var, eff.t(-1, -2, 0, 0, 18, 0, 0));
                    tj6Var2.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(tj6Var2, eff.t(-1, -2, 0, 0, 24, 0, 0));
                    tj6Var3.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(tj6Var3, eff.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(zz0Var, eff.t(-2, 34, 1, 22, 14, 22, 0));
                    tj6Var4.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    m.addView(tj6Var4, eff.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(s79Var.getContext());
                    scrollView.addView(m);
                    s79Var.addView(scrollView, eff.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.Q = s79Var;
                    h.show();
                    return;
                }
                return;
            case 26:
                this.b.T8();
                return;
            case 27:
                wx1 wx1Var18 = this.b;
                qh7 qh7Var3 = wx1Var18.L5;
                if (qh7Var3 != null) {
                    wx1Var18.l(qh7Var3.i1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                wx1 wx1Var19 = this.b;
                if (wx1Var19.q8()) {
                    str = "";
                }
                wx1Var19.Ja(str);
                return;
            default:
                wx1 wx1Var20 = this.b;
                wx1Var20.o6();
                wx1Var20.R3.m(wx1Var20.p6, uo6.M0(2131752823, null), 18);
                return;
        }
    }
}
