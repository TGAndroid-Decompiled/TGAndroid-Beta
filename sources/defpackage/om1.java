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
public final class om1 implements View.OnClickListener {
    public final byte a;
    public final cw1 b;

    public om1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void onClick(View view) {
        cw1 cw1Var;
        boolean z;
        int i;
        int i2;
        u87 u87Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                cw1 cw1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", cw1Var2.r);
                cw1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                cw1 cw1Var3 = this.b;
                k86.i1(cw1Var3, cw1Var3.S1, cw1Var3.T1, cw1Var3.l6, false);
                return;
            case 2:
                cw1 cw1Var4 = this.b;
                if (cw1Var4.Z3 != null) {
                    cw1Var4.mc(!cw1Var4.yd.f);
                    return;
                }
                return;
            case 3:
                this.b.Jb(!cw1Var.D0.O);
                return;
            case 4:
                cw1 cw1Var5 = this.b;
                gs1 gs1Var = cw1Var5.X1;
                if (gs1Var != null) {
                    gs1Var.setReversed(true);
                    cw1Var5.X1.getAdapter().l0 = true;
                    cw1Var5.y5();
                }
                cw1Var5.h3.setVisibility(8);
                cw1Var5.i3.setVisibility(8);
                cw1Var5.C3 = true;
                cw1Var5.D3 = null;
                cw1Var5.E3 = null;
                cw1Var5.k0.setSearchFieldHint(qf6.M0(2131745470, null));
                cw1Var5.k0.setSearchFieldCaption(qf6.M0(2131745479, null));
                pl.G3(cw1Var5.k0.getSearchField());
                cw1Var5.k0.o();
                return;
            case 5:
                cw1 cw1Var6 = this.b;
                if (cw1Var6.getParentActivity() != null) {
                    r7 r7Var = cw1Var6.k0;
                    if (r7Var != null) {
                        pl.v1(r7Var.getSearchField());
                    }
                    cw1Var6.showDialog((ly0) rj.o(cw1Var6.getParentActivity(), new kt1(cw1Var6), cw1Var6.Da).a);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                cw1 cw1Var7 = this.b;
                long j = cw1Var7.l6;
                TLRPC.User user = cw1Var7.f;
                TLRPC.Chat chat = cw1Var7.e;
                TLRPC.EncryptedChat encryptedChat = cw1Var7.h;
                if (cw1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                rj.g0(cw1Var7, j, user, chat, encryptedChat, z2, cw1Var7.s8, new fo1(cw1Var7, (byte) 2), cw1Var7.Da);
                return;
            case 8:
                this.b.y8();
                return;
            case 9:
                cw1 cw1Var8 = this.b;
                if (cw1Var8.r4 != null) {
                    q4c q4cVar = cw1Var8.getMessagesController().j4;
                    long j2 = cw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = cw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    q4cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                cw1Var8.Ad();
                cw1Var8.Oc(z);
                cw1Var8.zd(true);
                return;
            case 10:
                cw1 cw1Var9 = this.b;
                long j3 = cw1Var9.l6;
                if (cw1Var9.h != null) {
                    j3 = cw1Var9.f.id;
                }
                cw1Var9.Rc = false;
                cw1Var9.getMessagesController().f2(j3, cw1Var9.f, cw1Var9.e);
                cw1Var9.zd(true);
                cw1Var9.Wc(true);
                return;
            case 11:
                cw1 cw1Var10 = this.b;
                cw1Var10.R4 = true;
                if (cw1Var10.j8() && !cw1Var10.x4) {
                    cw1Var10.k((int) cw1Var10.s4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = cw1Var10.Z4;
                if (i4 != 0) {
                    if (!cw1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) a10.g(1, cw1Var10.V4)).intValue()) {
                            i = ((Integer) cw1Var10.V4.get(0)).intValue() + 1;
                            cw1Var10.c5 = true;
                        } else {
                            cw1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    cw1Var10.b5 = i;
                    if (!cw1Var10.c5) {
                        i = -i;
                    }
                    cw1Var10.k(i4, 0, true, 0, true, i);
                    cw1Var10.cd();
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
                cw1 cw1Var11 = this.b;
                cw1Var11.showDialog(new dq8((e) cw1Var11, 28, true));
                return;
            case 15:
                cw1 cw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", cw1Var12.a());
                cw1Var12.presentFragment(new va2(bundle2));
                return;
            case 16:
                this.b.G8();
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
                cw1 cw1Var13 = this.b;
                SparseArray[] sparseArrayArr = cw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (u87Var == null && sparseArrayArr[i5].size() != 0) {
                        u87Var = (u87) cw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    cw1Var13.p6[i5].clear();
                    cw1Var13.q6[i5].clear();
                }
                cw1Var13.B7();
                if (u87Var != null && ((i2 = u87Var.k.id) > 0 || (i2 < 0 && cw1Var13.h != null))) {
                    cw1Var13.cc(u87Var);
                }
                cw1Var13.gd(0, true);
                cw1Var13.Gd(false);
                cw1Var13.td();
                return;
            case 21:
                this.b.M5(true);
                return;
            case 22:
                cw1 cw1Var14 = this.b;
                u87 u87Var2 = cw1Var14.v5;
                if (u87Var2 != null) {
                    cw1Var14.Y9(u87Var2, false, false);
                    l11.t(cw1Var14.getParentActivity(), Uri.parse(cw1Var14.v5.T0), true, false, false, null, null, false, cw1Var14.getMessagesController().n4.K2.f, false, false);
                    return;
                }
                return;
            case 23:
                cw1 cw1Var15 = this.b;
                if (pl.g(cw1Var15.v5.W0)) {
                    new c41(n21.a(cw1Var15.getParentActivity()), cw1Var15.Da).i(qf6.M0(2131743831, null)).j();
                    return;
                }
                return;
            case 24:
                cw1 cw1Var16 = this.b;
                if (pl.g(cw1Var16.v5.X0)) {
                    new c41(n21.a(cw1Var16.getParentActivity()), cw1Var16.Da).i(qf6.M0(2131743831, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.L8();
                return;
            case 26:
                cw1 cw1Var17 = this.b;
                if (cw1Var17.m1 != null && cw1Var17.getParentActivity() != null) {
                    ly0 g = ep9.g(1, null, cw1Var17.m1.getContext(), false);
                    Activity parentActivity = cw1Var17.getParentActivity();
                    aw1 aw1Var = cw1Var17.Da;
                    final sw8 sw8Var = new sw8(parentActivity, (byte) 11);
                    LinearLayout l = zt2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(qf6.M0(2131744895, null));
                    textView.setTypeface(pl.o());
                    int i6 = wtb.G6;
                    uub.X(textView, i6, aw1Var);
                    textView.setTextSize(1, 20.0f);
                    oa6 oa6Var = new oa6(parentActivity, aw1Var);
                    oa6Var.setText(pl.J2(qf6.N0("SponsoredMessageInfo2Description1"), aw1Var, null));
                    uub.G(oa6Var, wtb.Xc, aw1Var);
                    uub.X(oa6Var, i6, aw1Var);
                    oa6Var.setTextSize(1, 14.0f);
                    oa6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                    oa6Var.setOnLinkPressListener(new na6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            sw8 sw8Var2 = sw8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                            }
                        }
                    });
                    oa6 oa6Var2 = new oa6(parentActivity, null);
                    oa6Var2.setText(pl.J2(qf6.N0("SponsoredMessageInfo2Description2"), aw1Var, null));
                    uub.X(oa6Var2, i6, aw1Var);
                    oa6Var2.setTextSize(1, 14.0f);
                    oa6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
                    oa6Var2.setOnLinkPressListener(new na6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            sw8 sw8Var2 = sw8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                            }
                        }
                    });
                    oa6 oa6Var3 = new oa6(parentActivity, null);
                    oa6Var3.setText(pl.J2(qf6.N0("SponsoredMessageInfo2Description3"), aw1Var, null));
                    uub.X(oa6Var3, i6, aw1Var);
                    oa6Var3.setTextSize(1, 14.0f);
                    oa6Var3.setLineSpacing(pl.M(2.0f), 1.0f);
                    oa6Var3.setOnLinkPressListener(new na6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            sw8 sw8Var2 = sw8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(sw8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = wtb.Fi;
                    paint.setColor(wtb.v0(i7, aw1Var));
                    paint.setStrokeWidth(pl.M(1.0f));
                    dy0 dy0Var = new dy0(parentActivity, paint);
                    dy0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    dy0Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                    dy0Var.setText(qf6.M0(2131744896, null));
                    uub.X(dy0Var, i7, aw1Var);
                    int i8 = wtb.h5;
                    fg0 e = otb.e(wtb.v0(i8, aw1Var), 4.0f);
                    qub M = uub.M(i8);
                    qub e2 = uub.e(i8);
                    dy0Var.setBackground(e);
                    uub.j(dy0Var, e, M, e2, aw1Var);
                    dy0Var.setTextSize(1, 14.0f);
                    dy0Var.setGravity(16);
                    oa6 oa6Var4 = new oa6(parentActivity, null);
                    oa6Var4.setText(pl.J2(qf6.N0("SponsoredMessageInfo2Description4"), aw1Var, null));
                    oa6Var4.setLineSpacing(pl.M(2.0f), 1.0f);
                    uub.X(oa6Var4, i6, aw1Var);
                    oa6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(textView);
                    oa6Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(oa6Var, sye.t(-1, -2, 0, 0, 18, 0, 0));
                    oa6Var2.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(oa6Var2, sye.t(-1, -2, 0, 0, 24, 0, 0));
                    oa6Var3.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(oa6Var3, sye.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(dy0Var, sye.t(-2, 34, 1, 22, 14, 22, 0));
                    oa6Var4.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(oa6Var4, sye.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(sw8Var.getContext());
                    scrollView.addView(l);
                    sw8Var.addView(scrollView, sye.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.N = sw8Var;
                    g.show();
                    return;
                }
                return;
            case 27:
                cw1 cw1Var18 = this.b;
                u87 u87Var3 = cw1Var18.H5;
                if (u87Var3 != null) {
                    cw1Var18.k(u87Var3.f1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                cw1 cw1Var19 = this.b;
                if (cw1Var19.i8()) {
                    str = "";
                }
                cw1Var19.Ba(str);
                return;
            default:
                cw1 cw1Var20 = this.b;
                cw1Var20.i6();
                cw1Var20.N3.m(cw1Var20.l6, qf6.M0(2131752853, null), 18);
                return;
        }
    }
}
