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
public final class mm1 implements View.OnClickListener {
    public final byte a;
    public final bw1 b;

    public mm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onClick(View view) {
        bw1 bw1Var;
        boolean z;
        int i;
        int i2;
        s87 s87Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                bw1 bw1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bw1Var2.r);
                bw1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                bw1 bw1Var3 = this.b;
                i86.i1(bw1Var3, bw1Var3.S1, bw1Var3.T1, bw1Var3.l6, false);
                return;
            case 2:
                bw1 bw1Var4 = this.b;
                if (bw1Var4.Z3 != null) {
                    bw1Var4.nc(!bw1Var4.yd.f);
                    return;
                }
                return;
            case 3:
                this.b.Jb(!bw1Var.D0.O);
                return;
            case 4:
                bw1 bw1Var5 = this.b;
                fs1 fs1Var = bw1Var5.X1;
                if (fs1Var != null) {
                    fs1Var.setReversed(true);
                    bw1Var5.X1.getAdapter().l0 = true;
                    bw1Var5.y5();
                }
                bw1Var5.h3.setVisibility(8);
                bw1Var5.i3.setVisibility(8);
                bw1Var5.C3 = true;
                bw1Var5.D3 = null;
                bw1Var5.E3 = null;
                bw1Var5.k0.setSearchFieldHint(of6.M0(2131745472, null));
                bw1Var5.k0.setSearchFieldCaption(of6.M0(2131745481, null));
                ol.F3(bw1Var5.k0.getSearchField());
                bw1Var5.k0.o();
                return;
            case 5:
                bw1 bw1Var6 = this.b;
                if (bw1Var6.getParentActivity() != null) {
                    r7 r7Var = bw1Var6.k0;
                    if (r7Var != null) {
                        ol.u1(r7Var.getSearchField());
                    }
                    bw1Var6.showDialog((ky0) qj.o(bw1Var6.getParentActivity(), new jt1(bw1Var6), bw1Var6.Da).a);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                bw1 bw1Var7 = this.b;
                long j = bw1Var7.l6;
                TLRPC.User user = bw1Var7.f;
                TLRPC.Chat chat = bw1Var7.e;
                TLRPC.EncryptedChat encryptedChat = bw1Var7.h;
                if (bw1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                qj.g0(bw1Var7, j, user, chat, encryptedChat, z2, bw1Var7.s8, new do1(bw1Var7, (byte) 2), bw1Var7.Da);
                return;
            case 8:
                this.b.y8();
                return;
            case 9:
                bw1 bw1Var8 = this.b;
                if (bw1Var8.r4 != null) {
                    p4c p4cVar = bw1Var8.getMessagesController().h4;
                    long j2 = bw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = bw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    p4cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                bw1Var8.Ad();
                bw1Var8.Pc(z);
                bw1Var8.zd(true);
                return;
            case 10:
                bw1 bw1Var9 = this.b;
                long j3 = bw1Var9.l6;
                if (bw1Var9.h != null) {
                    j3 = bw1Var9.f.id;
                }
                bw1Var9.Rc = false;
                bw1Var9.getMessagesController().f2(j3, bw1Var9.f, bw1Var9.e);
                bw1Var9.zd(true);
                bw1Var9.Wc(true);
                return;
            case 11:
                bw1 bw1Var10 = this.b;
                bw1Var10.R4 = true;
                if (bw1Var10.j8() && !bw1Var10.x4) {
                    bw1Var10.k((int) bw1Var10.s4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = bw1Var10.Z4;
                if (i4 != 0) {
                    if (!bw1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) z00.g(1, bw1Var10.V4)).intValue()) {
                            i = ((Integer) bw1Var10.V4.get(0)).intValue() + 1;
                            bw1Var10.c5 = true;
                        } else {
                            bw1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    bw1Var10.b5 = i;
                    if (!bw1Var10.c5) {
                        i = -i;
                    }
                    bw1Var10.k(i4, 0, true, 0, true, i);
                    bw1Var10.cd();
                    return;
                }
                return;
            case 12:
                this.b.xa(false);
                return;
            case 13:
                this.b.x8();
                return;
            case 14:
                bw1 bw1Var11 = this.b;
                bw1Var11.showDialog(new cq8((e) bw1Var11, 28, true));
                return;
            case 15:
                this.b.G8();
                return;
            case 16:
                bw1 bw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", bw1Var12.a());
                bw1Var12.presentFragment(new ua2(bundle2));
                return;
            case 17:
                this.b.N9();
                return;
            case 18:
                this.b.O9();
                return;
            case 19:
                this.b.qa(false);
                return;
            case 20:
                bw1 bw1Var13 = this.b;
                SparseArray[] sparseArrayArr = bw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (s87Var == null && sparseArrayArr[i5].size() != 0) {
                        s87Var = (s87) bw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    bw1Var13.p6[i5].clear();
                    bw1Var13.q6[i5].clear();
                }
                bw1Var13.B7();
                if (s87Var != null && ((i2 = s87Var.k.id) > 0 || (i2 < 0 && bw1Var13.h != null))) {
                    bw1Var13.dc(s87Var);
                }
                bw1Var13.gd(0, true);
                bw1Var13.Gd(false);
                bw1Var13.td();
                return;
            case 21:
                this.b.M5(true);
                return;
            case 22:
                bw1 bw1Var14 = this.b;
                s87 s87Var2 = bw1Var14.v5;
                if (s87Var2 != null) {
                    bw1Var14.Y9(s87Var2, false, false);
                    k11.t(bw1Var14.getParentActivity(), Uri.parse(bw1Var14.v5.T0), true, false, false, null, null, false, bw1Var14.getMessagesController().l4.K2.f, false, false);
                    return;
                }
                return;
            case 23:
                this.b.L8();
                return;
            case 24:
                bw1 bw1Var15 = this.b;
                if (ol.g(bw1Var15.v5.W0)) {
                    new b41(m21.a(bw1Var15.getParentActivity()), bw1Var15.Da).i(of6.M0(2131743833, null)).j();
                    return;
                }
                return;
            case 25:
                bw1 bw1Var16 = this.b;
                if (ol.g(bw1Var16.v5.X0)) {
                    new b41(m21.a(bw1Var16.getParentActivity()), bw1Var16.Da).i(of6.M0(2131743833, null)).j();
                    return;
                }
                return;
            case 26:
                bw1 bw1Var17 = this.b;
                if (bw1Var17.m1 != null && bw1Var17.getParentActivity() != null) {
                    ky0 h = cn9.h(1, null, bw1Var17.m1.getContext(), false);
                    Activity parentActivity = bw1Var17.getParentActivity();
                    zv1 zv1Var = bw1Var17.Da;
                    final rw8 rw8Var = new rw8(parentActivity, (byte) 11);
                    LinearLayout m = wt2.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(of6.M0(2131744897, null));
                    textView.setTypeface(ol.o());
                    int i6 = wtb.G6;
                    uub.X(textView, i6, zv1Var);
                    textView.setTextSize(1, 20.0f);
                    ma6 ma6Var = new ma6(parentActivity, zv1Var);
                    ma6Var.setText(ol.I2(of6.N0("SponsoredMessageInfo2Description1"), zv1Var, null));
                    uub.G(ma6Var, wtb.Xc, zv1Var);
                    uub.X(ma6Var, i6, zv1Var);
                    ma6Var.setTextSize(1, 14.0f);
                    ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
                    ma6Var.setOnLinkPressListener(new la6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            rw8 rw8Var2 = rw8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                            }
                        }
                    });
                    ma6 ma6Var2 = new ma6(parentActivity, null);
                    ma6Var2.setText(ol.I2(of6.N0("SponsoredMessageInfo2Description2"), zv1Var, null));
                    uub.X(ma6Var2, i6, zv1Var);
                    ma6Var2.setTextSize(1, 14.0f);
                    ma6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
                    ma6Var2.setOnLinkPressListener(new la6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            rw8 rw8Var2 = rw8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                            }
                        }
                    });
                    ma6 ma6Var3 = new ma6(parentActivity, null);
                    ma6Var3.setText(ol.I2(of6.N0("SponsoredMessageInfo2Description3"), zv1Var, null));
                    uub.X(ma6Var3, i6, zv1Var);
                    ma6Var3.setTextSize(1, 14.0f);
                    ma6Var3.setLineSpacing(ol.M(2.0f), 1.0f);
                    ma6Var3.setOnLinkPressListener(new la6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            rw8 rw8Var2 = rw8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(rw8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = wtb.Fi;
                    paint.setColor(wtb.v0(i7, zv1Var));
                    paint.setStrokeWidth(ol.M(1.0f));
                    cy0 cy0Var = new cy0(parentActivity, paint);
                    cy0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    cy0Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
                    cy0Var.setText(of6.M0(2131744898, null));
                    uub.X(cy0Var, i7, zv1Var);
                    int i8 = wtb.h5;
                    eg0 e = ntb.e(wtb.v0(i8, zv1Var), 4.0f);
                    qub M = uub.M(i8);
                    qub e2 = uub.e(i8);
                    cy0Var.setBackground(e);
                    uub.j(cy0Var, e, M, e2, zv1Var);
                    cy0Var.setTextSize(1, 14.0f);
                    cy0Var.setGravity(16);
                    ma6 ma6Var4 = new ma6(parentActivity, null);
                    ma6Var4.setText(ol.I2(of6.N0("SponsoredMessageInfo2Description4"), zv1Var, null));
                    ma6Var4.setLineSpacing(ol.M(2.0f), 1.0f);
                    uub.X(ma6Var4, i6, zv1Var);
                    ma6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                    m.addView(textView);
                    ma6Var.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                    m.addView(ma6Var, sye.t(-1, -2, 0, 0, 18, 0, 0));
                    ma6Var2.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                    m.addView(ma6Var2, sye.t(-1, -2, 0, 0, 24, 0, 0));
                    ma6Var3.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                    m.addView(ma6Var3, sye.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(cy0Var, sye.t(-2, 34, 1, 22, 14, 22, 0));
                    ma6Var4.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                    m.addView(ma6Var4, sye.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(rw8Var.getContext());
                    scrollView.addView(m);
                    rw8Var.addView(scrollView, sye.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = rw8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                bw1 bw1Var18 = this.b;
                s87 s87Var3 = bw1Var18.H5;
                if (s87Var3 != null) {
                    bw1Var18.k(s87Var3.e1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                bw1 bw1Var19 = this.b;
                if (bw1Var19.i8()) {
                    str = "";
                }
                bw1Var19.Ba(str);
                return;
            default:
                bw1 bw1Var20 = this.b;
                bw1Var20.i6();
                bw1Var20.N3.m(bw1Var20.l6, of6.M0(2131752853, null), 18);
                return;
        }
    }
}
