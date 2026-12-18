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
public final class pn1 implements View.OnClickListener {
    public final byte a;
    public final zw1 b;

    public pn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void onClick(View view) {
        zw1 zw1Var;
        boolean z;
        int i;
        int i2;
        ug7 ug7Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                zw1 zw1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zw1Var2.r);
                zw1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                zw1 zw1Var3 = this.b;
                ig6.i1(zw1Var3, zw1Var3.V1, zw1Var3.W1, zw1Var3.o6, false);
                return;
            case 2:
                zw1 zw1Var4 = this.b;
                if (zw1Var4.c4 != null) {
                    zw1Var4.tc(!zw1Var4.Kd.f);
                    return;
                }
                return;
            case 3:
                this.b.Pb(!zw1Var.G0.R);
                return;
            case 4:
                zw1 zw1Var5 = this.b;
                gt1 gt1Var = zw1Var5.a2;
                if (gt1Var != null) {
                    gt1Var.setReversed(true);
                    zw1Var5.a2.getAdapter().o0 = true;
                    zw1Var5.E5();
                }
                zw1Var5.k3.setVisibility(8);
                zw1Var5.l3.setVisibility(8);
                zw1Var5.F3 = true;
                zw1Var5.G3 = null;
                zw1Var5.H3 = null;
                zw1Var5.n0.setSearchFieldHint(on6.M0(2131745361, null));
                zw1Var5.n0.setSearchFieldCaption(on6.M0(2131745370, null));
                cm.H3(zw1Var5.n0.getSearchField());
                zw1Var5.n0.o();
                return;
            case 5:
                zw1 zw1Var6 = this.b;
                if (zw1Var6.getParentActivity() != null) {
                    t7 t7Var = zw1Var6.n0;
                    if (t7Var != null) {
                        cm.w1(t7Var.getSearchField());
                    }
                    zw1Var6.showDialog((jz0) ek.o(zw1Var6.getParentActivity(), new hu1(zw1Var6), zw1Var6.Ka).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                zw1 zw1Var7 = this.b;
                long j = zw1Var7.o6;
                TLRPC.User user = zw1Var7.f;
                TLRPC.Chat chat = zw1Var7.e;
                TLRPC.EncryptedChat encryptedChat = zw1Var7.h;
                if (zw1Var7.f2.getTag(2131296587) != null) {
                    z2 = true;
                }
                ek.g0(zw1Var7, j, user, chat, encryptedChat, z2, zw1Var7.v8, new fp1(zw1Var7, (byte) 2), zw1Var7.Ka);
                return;
            case 8:
                this.b.C8();
                return;
            case 9:
                zw1 zw1Var8 = this.b;
                if (zw1Var8.u4 != null) {
                    khc khcVar = zw1Var8.getMessagesController().m4;
                    long j2 = zw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = zw1Var8.u4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    khcVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                zw1Var8.Id();
                zw1Var8.Vc(z);
                zw1Var8.Hd(true);
                return;
            case 10:
                zw1 zw1Var9 = this.b;
                long j3 = zw1Var9.o6;
                if (zw1Var9.h != null) {
                    j3 = zw1Var9.f.id;
                }
                zw1Var9.dd = false;
                zw1Var9.getMessagesController().f2(j3, zw1Var9.f, zw1Var9.e);
                zw1Var9.Hd(true);
                zw1Var9.ed(true);
                return;
            case 11:
                zw1 zw1Var10 = this.b;
                zw1Var10.U4 = true;
                if (zw1Var10.n8() && !zw1Var10.A4) {
                    zw1Var10.l((int) zw1Var10.v4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = zw1Var10.c5;
                if (i4 != 0) {
                    if (!zw1Var10.Y4.isEmpty()) {
                        if (i4 == ((Integer) y40.g(1, zw1Var10.Y4)).intValue()) {
                            i = ((Integer) zw1Var10.Y4.get(0)).intValue() + 1;
                            zw1Var10.f5 = true;
                        } else {
                            zw1Var10.f5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    zw1Var10.e5 = i;
                    if (!zw1Var10.f5) {
                        i = -i;
                    }
                    zw1Var10.l(i4, 0, true, 0, true, i);
                    zw1Var10.kd();
                    return;
                }
                return;
            case 12:
                this.b.Ba(false);
                return;
            case 13:
                this.b.B8();
                return;
            case 14:
                zw1 zw1Var11 = this.b;
                zw1Var11.showDialog(new m09((e) zw1Var11, 28, true));
                return;
            case 15:
                zw1 zw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", zw1Var12.a());
                zw1Var12.presentFragment(new ic2(bundle2));
                return;
            case 16:
                this.b.K8();
                return;
            case 17:
                this.b.R9();
                return;
            case 18:
                this.b.S9();
                return;
            case 19:
                this.b.ua(false);
                return;
            case 20:
                zw1 zw1Var13 = this.b;
                SparseArray[] sparseArrayArr = zw1Var13.r6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (ug7Var == null && sparseArrayArr[i5].size() != 0) {
                        ug7Var = (ug7) zw1Var13.J6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    zw1Var13.s6[i5].clear();
                    zw1Var13.t6[i5].clear();
                }
                zw1Var13.F7();
                if (ug7Var != null && ((i2 = ug7Var.k.id) > 0 || (i2 < 0 && zw1Var13.h != null))) {
                    zw1Var13.jc(ug7Var);
                }
                zw1Var13.od(0, true);
                zw1Var13.Od(false);
                zw1Var13.Bd();
                return;
            case 21:
                this.b.S5(true);
                return;
            case 22:
                zw1 zw1Var14 = this.b;
                ug7 ug7Var2 = zw1Var14.y5;
                if (ug7Var2 != null) {
                    zw1Var14.ca(ug7Var2, false, false);
                    l21.t(zw1Var14.getParentActivity(), Uri.parse(zw1Var14.y5.T0), true, false, false, null, null, false, zw1Var14.getMessagesController().q4.K2.f, false, false);
                    return;
                }
                return;
            case 23:
                zw1 zw1Var15 = this.b;
                if (cm.g(zw1Var15.y5.W0)) {
                    new d51(p31.a(zw1Var15.getParentActivity()), zw1Var15.Ka).i(on6.M0(2131743714, null)).j();
                    return;
                }
                return;
            case 24:
                zw1 zw1Var16 = this.b;
                if (cm.g(zw1Var16.y5.X0)) {
                    new d51(p31.a(zw1Var16.getParentActivity()), zw1Var16.Ka).i(on6.M0(2131743714, null)).j();
                    return;
                }
                return;
            case 25:
                zw1 zw1Var17 = this.b;
                if (zw1Var17.p1 != null && zw1Var17.getParentActivity() != null) {
                    jz0 i6 = le9.i(1, null, zw1Var17.p1.getContext(), false);
                    Activity parentActivity = zw1Var17.getParentActivity();
                    xw1 xw1Var = zw1Var17.Ka;
                    final d79 d79Var = new d79(parentActivity, (byte) 10);
                    LinearLayout m = nk4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(on6.M0(2131744778, null));
                    textView.setTypeface(cm.o());
                    int i7 = j6c.A6;
                    m7c.X(textView, i7, xw1Var);
                    textView.setTextSize(1, 20.0f);
                    mi6 mi6Var = new mi6(parentActivity, xw1Var);
                    mi6Var.setText(cm.K2(on6.N0("SponsoredMessageInfo2Description1"), xw1Var, null));
                    m7c.G(mi6Var, j6c.Rc, xw1Var);
                    m7c.X(mi6Var, i7, xw1Var);
                    mi6Var.setTextSize(1, 14.0f);
                    mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
                    mi6Var.setOnLinkPressListener(new li6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            d79 d79Var2 = d79Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                            }
                        }
                    });
                    mi6 mi6Var2 = new mi6(parentActivity, null);
                    mi6Var2.setText(cm.K2(on6.N0("SponsoredMessageInfo2Description2"), xw1Var, null));
                    m7c.X(mi6Var2, i7, xw1Var);
                    mi6Var2.setTextSize(1, 14.0f);
                    mi6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
                    mi6Var2.setOnLinkPressListener(new li6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            d79 d79Var2 = d79Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                            }
                        }
                    });
                    mi6 mi6Var3 = new mi6(parentActivity, null);
                    mi6Var3.setText(cm.K2(on6.N0("SponsoredMessageInfo2Description3"), xw1Var, null));
                    m7c.X(mi6Var3, i7, xw1Var);
                    mi6Var3.setTextSize(1, 14.0f);
                    mi6Var3.setLineSpacing(cm.M(2.0f), 1.0f);
                    mi6Var3.setOnLinkPressListener(new li6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            d79 d79Var2 = d79Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(d79Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i8 = j6c.xi;
                    paint.setColor(j6c.u0(i8, xw1Var));
                    paint.setStrokeWidth(cm.M(1.0f));
                    bz0 bz0Var = new bz0(parentActivity, paint);
                    bz0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    bz0Var.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                    bz0Var.setText(on6.M0(2131744779, null));
                    m7c.X(bz0Var, i8, xw1Var);
                    int i9 = j6c.b5;
                    w2a e = b6c.e(j6c.u0(i9, xw1Var), 4.0f);
                    i7c M = m7c.M(i9);
                    i7c e2 = m7c.e(i9);
                    bz0Var.setBackground(e);
                    m7c.j(bz0Var, e, M, e2, xw1Var);
                    bz0Var.setTextSize(1, 14.0f);
                    bz0Var.setGravity(16);
                    mi6 mi6Var4 = new mi6(parentActivity, null);
                    mi6Var4.setText(cm.K2(on6.N0("SponsoredMessageInfo2Description4"), xw1Var, null));
                    mi6Var4.setLineSpacing(cm.M(2.0f), 1.0f);
                    m7c.X(mi6Var4, i7, xw1Var);
                    mi6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                    m.addView(textView);
                    mi6Var.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                    m.addView(mi6Var, zdf.t(-1, -2, 0, 0, 18, 0, 0));
                    mi6Var2.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                    m.addView(mi6Var2, zdf.t(-1, -2, 0, 0, 24, 0, 0));
                    mi6Var3.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                    m.addView(mi6Var3, zdf.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(bz0Var, zdf.t(-2, 34, 1, 22, 14, 22, 0));
                    mi6Var4.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                    m.addView(mi6Var4, zdf.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(d79Var.getContext());
                    scrollView.addView(m);
                    d79Var.addView(scrollView, zdf.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    i6.Q = d79Var;
                    i6.show();
                    return;
                }
                return;
            case 26:
                this.b.P8();
                return;
            case 27:
                zw1 zw1Var18 = this.b;
                ug7 ug7Var3 = zw1Var18.K5;
                if (ug7Var3 != null) {
                    zw1Var18.l(ug7Var3.f1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                zw1 zw1Var19 = this.b;
                if (zw1Var19.m8()) {
                    str = "";
                }
                zw1Var19.Fa(str);
                return;
            default:
                zw1 zw1Var20 = this.b;
                zw1Var20.o6();
                zw1Var20.Q3.m(zw1Var20.o6, on6.M0(2131752855, null), 18);
                return;
        }
    }
}
