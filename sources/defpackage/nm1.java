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
public final class nm1 implements View.OnClickListener {
    public final byte a;
    public final bw1 b;

    public nm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onClick(View view) {
        bw1 bw1Var;
        boolean z;
        int i;
        int i2;
        e97 e97Var = null;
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
                u86.i1(bw1Var3, bw1Var3.S1, bw1Var3.T1, bw1Var3.l6, false);
                return;
            case 2:
                bw1 bw1Var4 = this.b;
                if (bw1Var4.Z3 != null) {
                    bw1Var4.nc(!bw1Var4.Dd.f);
                    return;
                }
                return;
            case 3:
                this.b.Kb(!bw1Var.D0.O);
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
                bw1Var5.k0.setSearchFieldHint(ag6.M0(2131745429, null));
                bw1Var5.k0.setSearchFieldCaption(ag6.M0(2131745438, null));
                pl.G3(bw1Var5.k0.getSearchField());
                bw1Var5.k0.o();
                return;
            case 5:
                bw1 bw1Var6 = this.b;
                if (bw1Var6.getParentActivity() != null) {
                    s7 s7Var = bw1Var6.k0;
                    if (s7Var != null) {
                        pl.v1(s7Var.getSearchField());
                    }
                    bw1Var6.showDialog((ly0) rj.o(bw1Var6.getParentActivity(), new jt1(bw1Var6), bw1Var6.Da).a);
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
                rj.g0(bw1Var7, j, user, chat, encryptedChat, z2, bw1Var7.s8, new do1(bw1Var7, (byte) 2), bw1Var7.Da);
                return;
            case 8:
                this.b.y8();
                return;
            case 9:
                bw1 bw1Var8 = this.b;
                if (bw1Var8.r4 != null) {
                    e6c e6cVar = bw1Var8.getMessagesController().j4;
                    long j2 = bw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = bw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    e6cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                bw1Var8.Bd();
                bw1Var8.Pc(z);
                bw1Var8.Ad(true);
                return;
            case 10:
                bw1 bw1Var9 = this.b;
                long j3 = bw1Var9.l6;
                if (bw1Var9.h != null) {
                    j3 = bw1Var9.f.id;
                }
                bw1Var9.Wc = false;
                bw1Var9.getMessagesController().f2(j3, bw1Var9.f, bw1Var9.e);
                bw1Var9.Ad(true);
                bw1Var9.Xc(true);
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
                        if (i4 == ((Integer) a10.g(1, bw1Var10.V4)).intValue()) {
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
                    bw1Var10.dd();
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
                bw1Var11.showDialog(new mr8((e) bw1Var11, 28, true));
                return;
            case 15:
                bw1 bw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", bw1Var12.a());
                bw1Var12.presentFragment(new ua2(bundle2));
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
                bw1 bw1Var13 = this.b;
                SparseArray[] sparseArrayArr = bw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (e97Var == null && sparseArrayArr[i5].size() != 0) {
                        e97Var = (e97) bw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    bw1Var13.p6[i5].clear();
                    bw1Var13.q6[i5].clear();
                }
                bw1Var13.B7();
                if (e97Var != null && ((i2 = e97Var.k.id) > 0 || (i2 < 0 && bw1Var13.h != null))) {
                    bw1Var13.dc(e97Var);
                }
                bw1Var13.hd(0, true);
                bw1Var13.Hd(false);
                bw1Var13.ud();
                return;
            case 21:
                this.b.M5(true);
                return;
            case 22:
                bw1 bw1Var14 = this.b;
                e97 e97Var2 = bw1Var14.v5;
                if (e97Var2 != null) {
                    bw1Var14.Y9(e97Var2, false, false);
                    l11.t(bw1Var14.getParentActivity(), Uri.parse(bw1Var14.v5.T0), true, false, false, null, null, false, bw1Var14.getMessagesController().n4.L2.f, false, false);
                    return;
                }
                return;
            case 23:
                bw1 bw1Var15 = this.b;
                if (pl.g(bw1Var15.v5.W0)) {
                    new c41(n21.a(bw1Var15.getParentActivity()), bw1Var15.Da).i(ag6.M0(2131743788, null)).j();
                    return;
                }
                return;
            case 24:
                bw1 bw1Var16 = this.b;
                if (pl.g(bw1Var16.v5.X0)) {
                    new c41(n21.a(bw1Var16.getParentActivity()), bw1Var16.Da).i(ag6.M0(2131743788, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.L8();
                return;
            case 26:
                bw1 bw1Var17 = this.b;
                if (bw1Var17.m1 != null && bw1Var17.getParentActivity() != null) {
                    ly0 h = io9.h(1, null, bw1Var17.m1.getContext(), false);
                    Activity parentActivity = bw1Var17.getParentActivity();
                    zv1 zv1Var = bw1Var17.Da;
                    final yx8 yx8Var = new yx8(parentActivity, (byte) 11);
                    LinearLayout l = tg4.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(ag6.M0(2131744852, null));
                    textView.setTypeface(pl.o());
                    int i6 = lvb.G6;
                    jwb.X(textView, i6, zv1Var);
                    textView.setTextSize(1, 20.0f);
                    ya6 ya6Var = new ya6(parentActivity, zv1Var);
                    ya6Var.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description1"), zv1Var, null));
                    jwb.G(ya6Var, lvb.Xc, zv1Var);
                    jwb.X(ya6Var, i6, zv1Var);
                    ya6Var.setTextSize(1, 14.0f);
                    ya6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                    ya6Var.setOnLinkPressListener(new xa6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            yx8 yx8Var2 = yx8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                            }
                        }
                    });
                    ya6 ya6Var2 = new ya6(parentActivity, null);
                    ya6Var2.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description2"), zv1Var, null));
                    jwb.X(ya6Var2, i6, zv1Var);
                    ya6Var2.setTextSize(1, 14.0f);
                    ya6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
                    ya6Var2.setOnLinkPressListener(new xa6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            yx8 yx8Var2 = yx8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                            }
                        }
                    });
                    ya6 ya6Var3 = new ya6(parentActivity, null);
                    ya6Var3.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description3"), zv1Var, null));
                    jwb.X(ya6Var3, i6, zv1Var);
                    ya6Var3.setTextSize(1, 14.0f);
                    ya6Var3.setLineSpacing(pl.M(2.0f), 1.0f);
                    ya6Var3.setOnLinkPressListener(new xa6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            yx8 yx8Var2 = yx8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(yx8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = lvb.Fi;
                    paint.setColor(lvb.v0(i7, zv1Var));
                    paint.setStrokeWidth(pl.M(1.0f));
                    dy0 dy0Var = new dy0(parentActivity, paint);
                    dy0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    dy0Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                    dy0Var.setText(ag6.M0(2131744853, null));
                    jwb.X(dy0Var, i7, zv1Var);
                    int i8 = lvb.h5;
                    fg0 e = dvb.e(lvb.v0(i8, zv1Var), 4.0f);
                    fwb M = jwb.M(i8);
                    fwb e2 = jwb.e(i8);
                    dy0Var.setBackground(e);
                    jwb.j(dy0Var, e, M, e2, zv1Var);
                    dy0Var.setTextSize(1, 14.0f);
                    dy0Var.setGravity(16);
                    ya6 ya6Var4 = new ya6(parentActivity, null);
                    ya6Var4.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description4"), zv1Var, null));
                    ya6Var4.setLineSpacing(pl.M(2.0f), 1.0f);
                    jwb.X(ya6Var4, i6, zv1Var);
                    ya6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(textView);
                    ya6Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var, j0f.t(-1, -2, 0, 0, 18, 0, 0));
                    ya6Var2.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var2, j0f.t(-1, -2, 0, 0, 24, 0, 0));
                    ya6Var3.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var3, j0f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(dy0Var, j0f.t(-2, 34, 1, 22, 14, 22, 0));
                    ya6Var4.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var4, j0f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(yx8Var.getContext());
                    scrollView.addView(l);
                    yx8Var.addView(scrollView, j0f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = yx8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                bw1 bw1Var18 = this.b;
                e97 e97Var3 = bw1Var18.H5;
                if (e97Var3 != null) {
                    bw1Var18.k(e97Var3.f1(), 0, true, 0, true, 0);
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
                bw1Var20.N3.m(bw1Var20.l6, ag6.M0(2131752853, null), 18);
                return;
        }
    }
}
