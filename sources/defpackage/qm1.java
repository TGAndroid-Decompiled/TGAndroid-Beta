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
public final class qm1 implements View.OnClickListener {
    public final byte a;
    public final zv1 b;

    public qm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onClick(View view) {
        zv1 zv1Var;
        boolean z;
        int i;
        int i2;
        fc7 fc7Var = null;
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
                qb6.j1(zv1Var3, zv1Var3.T1, zv1Var3.U1, zv1Var3.m6, false);
                return;
            case 2:
                zv1 zv1Var4 = this.b;
                if (zv1Var4.a4 != null) {
                    zv1Var4.pc(!zv1Var4.Jd.f);
                    return;
                }
                return;
            case 3:
                this.b.Kb(!zv1Var.E0.O);
                return;
            case 4:
                zv1 zv1Var5 = this.b;
                hs1 hs1Var = zv1Var5.Y1;
                if (hs1Var != null) {
                    hs1Var.setReversed(true);
                    zv1Var5.Y1.getAdapter().l0 = true;
                    zv1Var5.x5();
                }
                zv1Var5.i3.setVisibility(8);
                zv1Var5.j3.setVisibility(8);
                zv1Var5.D3 = true;
                zv1Var5.E3 = null;
                zv1Var5.F3 = null;
                zv1Var5.l0.setSearchFieldHint(wi6.M0(2131745347, null));
                zv1Var5.l0.setSearchFieldCaption(wi6.M0(2131745356, null));
                bm.I3(zv1Var5.l0.getSearchField());
                zv1Var5.l0.o();
                return;
            case 5:
                zv1 zv1Var6 = this.b;
                if (zv1Var6.getParentActivity() != null) {
                    t7 t7Var = zv1Var6.l0;
                    if (t7Var != null) {
                        bm.x1(t7Var.getSearchField());
                    }
                    zv1Var6.showDialog((ry0) dk.o(zv1Var6.getParentActivity(), new it1(zv1Var6), zv1Var6.Ia).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                zv1 zv1Var7 = this.b;
                long j = zv1Var7.m6;
                TLRPC.User user = zv1Var7.f;
                TLRPC.Chat chat = zv1Var7.e;
                TLRPC.EncryptedChat encryptedChat = zv1Var7.h;
                if (zv1Var7.d2.getTag(2131296587) != null) {
                    z2 = true;
                }
                dk.g0(zv1Var7, j, user, chat, encryptedChat, z2, zv1Var7.u8, new go1(zv1Var7, (byte) 2), zv1Var7.Ia);
                return;
            case 8:
                this.b.x8();
                return;
            case 9:
                zv1 zv1Var8 = this.b;
                if (zv1Var8.s4 != null) {
                    sbc sbcVar = zv1Var8.getMessagesController().j4;
                    long j2 = zv1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = zv1Var8.s4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    sbcVar.A(i3, j2, false);
                } else {
                    z = false;
                }
                zv1Var8.Fd();
                zv1Var8.Sc(z);
                zv1Var8.Ed(true);
                return;
            case 10:
                zv1 zv1Var9 = this.b;
                long j3 = zv1Var9.m6;
                if (zv1Var9.h != null) {
                    j3 = zv1Var9.f.id;
                }
                zv1Var9.cd = false;
                zv1Var9.getMessagesController().h2(j3, zv1Var9.f, zv1Var9.e);
                zv1Var9.Ed(true);
                zv1Var9.bd(true);
                return;
            case 11:
                zv1 zv1Var10 = this.b;
                zv1Var10.S4 = true;
                if (zv1Var10.i8() && !zv1Var10.y4) {
                    zv1Var10.k((int) zv1Var10.t4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = zv1Var10.a5;
                if (i4 != 0) {
                    if (!zv1Var10.W4.isEmpty()) {
                        if (i4 == ((Integer) o40.h(1, zv1Var10.W4)).intValue()) {
                            i = ((Integer) zv1Var10.W4.get(0)).intValue() + 1;
                            zv1Var10.d5 = true;
                        } else {
                            zv1Var10.d5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    zv1Var10.c5 = i;
                    if (!zv1Var10.d5) {
                        i = -i;
                    }
                    zv1Var10.k(i4, 0, true, 0, true, i);
                    zv1Var10.hd();
                    return;
                }
                return;
            case 12:
                this.b.wa(false);
                return;
            case 13:
                this.b.w8();
                return;
            case 14:
                zv1 zv1Var11 = this.b;
                zv1Var11.showDialog(new lv8((e) zv1Var11, 28, true));
                return;
            case 15:
                zv1 zv1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", zv1Var12.a());
                zv1Var12.presentFragment(new eb2(bundle2));
                return;
            case 16:
                this.b.F8();
                return;
            case 17:
                this.b.M9();
                return;
            case 18:
                this.b.N9();
                return;
            case 19:
                this.b.pa(false);
                return;
            case 20:
                zv1 zv1Var13 = this.b;
                SparseArray[] sparseArrayArr = zv1Var13.p6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (fc7Var == null && sparseArrayArr[i5].size() != 0) {
                        fc7Var = (fc7) zv1Var13.H6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    zv1Var13.q6[i5].clear();
                    zv1Var13.r6[i5].clear();
                }
                zv1Var13.z7();
                if (fc7Var != null && ((i2 = fc7Var.k.id) > 0 || (i2 < 0 && zv1Var13.h != null))) {
                    zv1Var13.fc(fc7Var);
                }
                zv1Var13.ld(0, true);
                zv1Var13.Ld(false);
                zv1Var13.yd();
                return;
            case 21:
                this.b.L5(true);
                return;
            case 22:
                zv1 zv1Var14 = this.b;
                fc7 fc7Var2 = zv1Var14.w5;
                if (fc7Var2 != null) {
                    zv1Var14.X9(fc7Var2, false, false);
                    s11.t(zv1Var14.getParentActivity(), Uri.parse(zv1Var14.w5.T0), true, false, false, null, null, false, zv1Var14.getMessagesController().n4.P2.f, false, false);
                    return;
                }
                return;
            case 23:
                zv1 zv1Var15 = this.b;
                if (bm.g(zv1Var15.w5.W0)) {
                    new j41(u21.a(zv1Var15.getParentActivity()), zv1Var15.Ia).i(wi6.M0(2131743671, null)).j();
                    return;
                }
                return;
            case 24:
                zv1 zv1Var16 = this.b;
                if (bm.g(zv1Var16.w5.X0)) {
                    new j41(u21.a(zv1Var16.getParentActivity()), zv1Var16.Ia).i(wi6.M0(2131743671, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.K8();
                return;
            case 26:
                zv1 zv1Var17 = this.b;
                if (zv1Var17.n1 != null && zv1Var17.getParentActivity() != null) {
                    ry0 g = nu9.g(1, null, zv1Var17.n1.getContext(), false);
                    Activity parentActivity = zv1Var17.getParentActivity();
                    xv1 xv1Var = zv1Var17.Ia;
                    final y19 y19Var = new y19(parentActivity, (byte) 10);
                    LinearLayout k = xu2.k(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(wi6.M0(2131744735, null));
                    textView.setTypeface(bm.o());
                    int i6 = p0c.A6;
                    r1c.X(textView, i6, xv1Var);
                    textView.setTextSize(1, 20.0f);
                    ud6 ud6Var = new ud6(parentActivity, xv1Var);
                    ud6Var.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description1"), xv1Var, null));
                    r1c.G(ud6Var, p0c.Rc, xv1Var);
                    r1c.X(ud6Var, i6, xv1Var);
                    ud6Var.setTextSize(1, 14.0f);
                    ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                    ud6Var.setOnLinkPressListener(new td6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            y19 y19Var2 = y19Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                            }
                        }
                    });
                    ud6 ud6Var2 = new ud6(parentActivity, null);
                    ud6Var2.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description2"), xv1Var, null));
                    r1c.X(ud6Var2, i6, xv1Var);
                    ud6Var2.setTextSize(1, 14.0f);
                    ud6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    ud6Var2.setOnLinkPressListener(new td6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            y19 y19Var2 = y19Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                            }
                        }
                    });
                    ud6 ud6Var3 = new ud6(parentActivity, null);
                    ud6Var3.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description3"), xv1Var, null));
                    r1c.X(ud6Var3, i6, xv1Var);
                    ud6Var3.setTextSize(1, 14.0f);
                    ud6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
                    ud6Var3.setOnLinkPressListener(new td6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            y19 y19Var2 = y19Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(y19Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = p0c.xi;
                    paint.setColor(p0c.u0(i7, xv1Var));
                    paint.setStrokeWidth(bm.M(1.0f));
                    jy0 jy0Var = new jy0(parentActivity, paint);
                    jy0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    jy0Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                    jy0Var.setText(wi6.M0(2131744736, null));
                    r1c.X(jy0Var, i7, xv1Var);
                    int i8 = p0c.b5;
                    tx9 e = g0c.e(p0c.u0(i8, xv1Var), 4.0f);
                    n1c M = r1c.M(i8);
                    n1c e2 = r1c.e(i8);
                    jy0Var.setBackground(e);
                    r1c.j(jy0Var, e, M, e2, xv1Var);
                    jy0Var.setTextSize(1, 14.0f);
                    jy0Var.setGravity(16);
                    ud6 ud6Var4 = new ud6(parentActivity, null);
                    ud6Var4.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description4"), xv1Var, null));
                    ud6Var4.setLineSpacing(bm.M(2.0f), 1.0f);
                    r1c.X(ud6Var4, i6, xv1Var);
                    ud6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(textView);
                    ud6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var, n6f.t(-1, -2, 0, 0, 18, 0, 0));
                    ud6Var2.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var2, n6f.t(-1, -2, 0, 0, 24, 0, 0));
                    ud6Var3.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var3, n6f.t(-1, -2, 0, 0, 24, 0, 0));
                    k.addView(jy0Var, n6f.t(-2, 34, 1, 22, 14, 22, 0));
                    ud6Var4.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var4, n6f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(y19Var.getContext());
                    scrollView.addView(k);
                    y19Var.addView(scrollView, n6f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.N = y19Var;
                    g.show();
                    return;
                }
                return;
            case 27:
                zv1 zv1Var18 = this.b;
                fc7 fc7Var3 = zv1Var18.I5;
                if (fc7Var3 != null) {
                    zv1Var18.k(fc7Var3.i1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                zv1 zv1Var19 = this.b;
                if (zv1Var19.h8()) {
                    str = "";
                }
                zv1Var19.Aa(str);
                return;
            default:
                zv1 zv1Var20 = this.b;
                zv1Var20.h6();
                zv1Var20.O3.m(zv1Var20.m6, wi6.M0(2131752855, null), 18);
                return;
        }
    }
}
