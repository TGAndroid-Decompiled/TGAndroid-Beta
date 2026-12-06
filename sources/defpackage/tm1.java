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
public final class tm1 implements View.OnClickListener {
    public final byte a;
    public final gw1 b;

    public tm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void onClick(View view) {
        gw1 gw1Var;
        boolean z;
        int i;
        int i2;
        k97 k97Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                gw1 gw1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", gw1Var2.r);
                gw1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                gw1 gw1Var3 = this.b;
                z86.i1(gw1Var3, gw1Var3.S1, gw1Var3.T1, gw1Var3.l6, false);
                return;
            case 2:
                gw1 gw1Var4 = this.b;
                if (gw1Var4.Z3 != null) {
                    gw1Var4.oc(!gw1Var4.Dd.f);
                    return;
                }
                return;
            case 3:
                this.b.Kb(!gw1Var.D0.O);
                return;
            case 4:
                gw1 gw1Var5 = this.b;
                ls1 ls1Var = gw1Var5.X1;
                if (ls1Var != null) {
                    ls1Var.setReversed(true);
                    gw1Var5.X1.getAdapter().l0 = true;
                    gw1Var5.y5();
                }
                gw1Var5.h3.setVisibility(8);
                gw1Var5.i3.setVisibility(8);
                gw1Var5.C3 = true;
                gw1Var5.D3 = null;
                gw1Var5.E3 = null;
                gw1Var5.k0.setSearchFieldHint(fg6.M0(2131745430, null));
                gw1Var5.k0.setSearchFieldCaption(fg6.M0(2131745439, null));
                ul.G3(gw1Var5.k0.getSearchField());
                gw1Var5.k0.o();
                return;
            case 5:
                gw1 gw1Var6 = this.b;
                if (gw1Var6.getParentActivity() != null) {
                    t7 t7Var = gw1Var6.k0;
                    if (t7Var != null) {
                        ul.v1(t7Var.getSearchField());
                    }
                    gw1Var6.showDialog((qy0) xj.o(gw1Var6.getParentActivity(), new ot1(gw1Var6), gw1Var6.Da).a);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                gw1 gw1Var7 = this.b;
                long j = gw1Var7.l6;
                TLRPC.User user = gw1Var7.f;
                TLRPC.Chat chat = gw1Var7.e;
                TLRPC.EncryptedChat encryptedChat = gw1Var7.h;
                if (gw1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                xj.g0(gw1Var7, j, user, chat, encryptedChat, z2, gw1Var7.s8, new jo1(gw1Var7, (byte) 2), gw1Var7.Da);
                return;
            case 8:
                this.b.y8();
                return;
            case 9:
                gw1 gw1Var8 = this.b;
                if (gw1Var8.r4 != null) {
                    l6c l6cVar = gw1Var8.getMessagesController().j4;
                    long j2 = gw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = gw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    l6cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                gw1Var8.Cd();
                gw1Var8.Qc(z);
                gw1Var8.Bd(true);
                return;
            case 10:
                gw1 gw1Var9 = this.b;
                long j3 = gw1Var9.l6;
                if (gw1Var9.h != null) {
                    j3 = gw1Var9.f.id;
                }
                gw1Var9.Wc = false;
                gw1Var9.getMessagesController().f2(j3, gw1Var9.f, gw1Var9.e);
                gw1Var9.Bd(true);
                gw1Var9.Yc(true);
                return;
            case 11:
                gw1 gw1Var10 = this.b;
                gw1Var10.R4 = true;
                if (gw1Var10.j8() && !gw1Var10.x4) {
                    gw1Var10.k((int) gw1Var10.s4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = gw1Var10.Z4;
                if (i4 != 0) {
                    if (!gw1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) f10.g(1, gw1Var10.V4)).intValue()) {
                            i = ((Integer) gw1Var10.V4.get(0)).intValue() + 1;
                            gw1Var10.c5 = true;
                        } else {
                            gw1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    gw1Var10.b5 = i;
                    if (!gw1Var10.c5) {
                        i = -i;
                    }
                    gw1Var10.k(i4, 0, true, 0, true, i);
                    gw1Var10.ed();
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
                gw1 gw1Var11 = this.b;
                gw1Var11.showDialog(new tr8((e) gw1Var11, 28, true));
                return;
            case 15:
                gw1 gw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", gw1Var12.a());
                gw1Var12.presentFragment(new za2(bundle2));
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
                gw1 gw1Var13 = this.b;
                SparseArray[] sparseArrayArr = gw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (k97Var == null && sparseArrayArr[i5].size() != 0) {
                        k97Var = (k97) gw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    gw1Var13.p6[i5].clear();
                    gw1Var13.q6[i5].clear();
                }
                gw1Var13.B7();
                if (k97Var != null && ((i2 = k97Var.k.id) > 0 || (i2 < 0 && gw1Var13.h != null))) {
                    gw1Var13.ec(k97Var);
                }
                gw1Var13.id(0, true);
                gw1Var13.Id(false);
                gw1Var13.vd();
                return;
            case 21:
                this.b.M5(true);
                return;
            case 22:
                gw1 gw1Var14 = this.b;
                k97 k97Var2 = gw1Var14.v5;
                if (k97Var2 != null) {
                    gw1Var14.Y9(k97Var2, false, false);
                    q11.t(gw1Var14.getParentActivity(), Uri.parse(gw1Var14.v5.T0), true, false, false, null, null, false, gw1Var14.getMessagesController().n4.L2.f, false, false);
                    return;
                }
                return;
            case 23:
                gw1 gw1Var15 = this.b;
                if (ul.g(gw1Var15.v5.W0)) {
                    new h41(s21.a(gw1Var15.getParentActivity()), gw1Var15.Da).i(fg6.M0(2131743789, null)).j();
                    return;
                }
                return;
            case 24:
                gw1 gw1Var16 = this.b;
                if (ul.g(gw1Var16.v5.X0)) {
                    new h41(s21.a(gw1Var16.getParentActivity()), gw1Var16.Da).i(fg6.M0(2131743789, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.L8();
                return;
            case 26:
                gw1 gw1Var17 = this.b;
                if (gw1Var17.m1 != null && gw1Var17.getParentActivity() != null) {
                    qy0 h = to9.h(1, null, gw1Var17.m1.getContext(), false);
                    Activity parentActivity = gw1Var17.getParentActivity();
                    ew1 ew1Var = gw1Var17.Da;
                    final gy8 gy8Var = new gy8(parentActivity, (byte) 11);
                    LinearLayout l = gu2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(fg6.M0(2131744853, null));
                    textView.setTypeface(ul.o());
                    int i6 = svb.G6;
                    qwb.X(textView, i6, ew1Var);
                    textView.setTextSize(1, 20.0f);
                    db6 db6Var = new db6(parentActivity, ew1Var);
                    db6Var.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description1"), ew1Var, null));
                    qwb.G(db6Var, svb.Xc, ew1Var);
                    qwb.X(db6Var, i6, ew1Var);
                    db6Var.setTextSize(1, 14.0f);
                    db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                    db6Var.setOnLinkPressListener(new cb6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            gy8 gy8Var2 = gy8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                            }
                        }
                    });
                    db6 db6Var2 = new db6(parentActivity, null);
                    db6Var2.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description2"), ew1Var, null));
                    qwb.X(db6Var2, i6, ew1Var);
                    db6Var2.setTextSize(1, 14.0f);
                    db6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
                    db6Var2.setOnLinkPressListener(new cb6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            gy8 gy8Var2 = gy8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                            }
                        }
                    });
                    db6 db6Var3 = new db6(parentActivity, null);
                    db6Var3.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description3"), ew1Var, null));
                    qwb.X(db6Var3, i6, ew1Var);
                    db6Var3.setTextSize(1, 14.0f);
                    db6Var3.setLineSpacing(ul.M(2.0f), 1.0f);
                    db6Var3.setOnLinkPressListener(new cb6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            gy8 gy8Var2 = gy8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(gy8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = svb.Di;
                    paint.setColor(svb.w0(i7, ew1Var));
                    paint.setStrokeWidth(ul.M(1.0f));
                    iy0 iy0Var = new iy0(parentActivity, paint);
                    iy0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    iy0Var.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                    iy0Var.setText(fg6.M0(2131744854, null));
                    qwb.X(iy0Var, i7, ew1Var);
                    int i8 = svb.h5;
                    kg0 e = jvb.e(svb.w0(i8, ew1Var), 4.0f);
                    mwb M = qwb.M(i8);
                    mwb e2 = qwb.e(i8);
                    iy0Var.setBackground(e);
                    qwb.j(iy0Var, e, M, e2, ew1Var);
                    iy0Var.setTextSize(1, 14.0f);
                    iy0Var.setGravity(16);
                    db6 db6Var4 = new db6(parentActivity, null);
                    db6Var4.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description4"), ew1Var, null));
                    db6Var4.setLineSpacing(ul.M(2.0f), 1.0f);
                    qwb.X(db6Var4, i6, ew1Var);
                    db6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(textView);
                    db6Var.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var, n0f.t(-1, -2, 0, 0, 18, 0, 0));
                    db6Var2.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var2, n0f.t(-1, -2, 0, 0, 24, 0, 0));
                    db6Var3.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var3, n0f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(iy0Var, n0f.t(-2, 34, 1, 22, 14, 22, 0));
                    db6Var4.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var4, n0f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(gy8Var.getContext());
                    scrollView.addView(l);
                    gy8Var.addView(scrollView, n0f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = gy8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                gw1 gw1Var18 = this.b;
                k97 k97Var3 = gw1Var18.H5;
                if (k97Var3 != null) {
                    gw1Var18.k(k97Var3.f1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                gw1 gw1Var19 = this.b;
                if (gw1Var19.i8()) {
                    str = "";
                }
                gw1Var19.Ba(str);
                return;
            default:
                gw1 gw1Var20 = this.b;
                gw1Var20.i6();
                gw1Var20.N3.m(gw1Var20.l6, fg6.M0(2131752854, null), 18);
                return;
        }
    }
}
