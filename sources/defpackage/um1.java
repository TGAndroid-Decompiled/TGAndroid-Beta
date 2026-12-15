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
public final class um1 implements View.OnClickListener {
    public final byte a;
    public final gw1 b;

    public um1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void onClick(View view) {
        gw1 gw1Var;
        boolean z;
        int i;
        int i2;
        db7 db7Var = null;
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
                eb6.i1(gw1Var3, gw1Var3.S1, gw1Var3.T1, gw1Var3.l6, false);
                return;
            case 2:
                gw1 gw1Var4 = this.b;
                if (gw1Var4.Z3 != null) {
                    gw1Var4.mc(!gw1Var4.Gd.f);
                    return;
                }
                return;
            case 3:
                this.b.Hb(!gw1Var.D0.O);
                return;
            case 4:
                gw1 gw1Var5 = this.b;
                os1 os1Var = gw1Var5.X1;
                if (os1Var != null) {
                    os1Var.setReversed(true);
                    gw1Var5.X1.getAdapter().l0 = true;
                    gw1Var5.x5();
                }
                gw1Var5.h3.setVisibility(8);
                gw1Var5.i3.setVisibility(8);
                gw1Var5.C3 = true;
                gw1Var5.D3 = null;
                gw1Var5.E3 = null;
                gw1Var5.k0.setSearchFieldHint(ki6.M0(2131745397, null));
                gw1Var5.k0.setSearchFieldCaption(ki6.M0(2131745406, null));
                bm.H3(gw1Var5.k0.getSearchField());
                gw1Var5.k0.o();
                return;
            case 5:
                gw1 gw1Var6 = this.b;
                if (gw1Var6.getParentActivity() != null) {
                    t7 t7Var = gw1Var6.k0;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    gw1Var6.showDialog((vy0) dk.o(gw1Var6.getParentActivity(), new pt1(gw1Var6), gw1Var6.Ga).a);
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
                dk.g0(gw1Var7, j, user, chat, encryptedChat, z2, gw1Var7.s8, new ko1(gw1Var7, (byte) 2), gw1Var7.Ga);
                return;
            case 8:
                this.b.v8();
                return;
            case 9:
                gw1 gw1Var8 = this.b;
                if (gw1Var8.r4 != null) {
                    d9c d9cVar = gw1Var8.getMessagesController().j4;
                    long j2 = gw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = gw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    d9cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                gw1Var8.Bd();
                gw1Var8.Oc(z);
                gw1Var8.Ad(true);
                return;
            case 10:
                gw1 gw1Var9 = this.b;
                long j3 = gw1Var9.l6;
                if (gw1Var9.h != null) {
                    j3 = gw1Var9.f.id;
                }
                gw1Var9.Zc = false;
                gw1Var9.getMessagesController().f2(j3, gw1Var9.f, gw1Var9.e);
                gw1Var9.Ad(true);
                gw1Var9.Xc(true);
                return;
            case 11:
                gw1 gw1Var10 = this.b;
                gw1Var10.R4 = true;
                if (gw1Var10.g8() && !gw1Var10.x4) {
                    gw1Var10.k((int) gw1Var10.s4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = gw1Var10.Z4;
                if (i4 != 0) {
                    if (!gw1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) o40.h(1, gw1Var10.V4)).intValue()) {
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
                    gw1Var10.dd();
                    return;
                }
                return;
            case 12:
                this.b.ua(false);
                return;
            case 13:
                this.b.u8();
                return;
            case 14:
                gw1 gw1Var11 = this.b;
                gw1Var11.showDialog(new ut8((e) gw1Var11, 28, true));
                return;
            case 15:
                gw1 gw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", gw1Var12.a());
                gw1Var12.presentFragment(new fb2(bundle2));
                return;
            case 16:
                this.b.D8();
                return;
            case 17:
                this.b.K9();
                return;
            case 18:
                this.b.L9();
                return;
            case 19:
                this.b.na(false);
                return;
            case 20:
                gw1 gw1Var13 = this.b;
                SparseArray[] sparseArrayArr = gw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (db7Var == null && sparseArrayArr[i5].size() != 0) {
                        db7Var = (db7) gw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    gw1Var13.p6[i5].clear();
                    gw1Var13.q6[i5].clear();
                }
                gw1Var13.y7();
                if (db7Var != null && ((i2 = db7Var.k.id) > 0 || (i2 < 0 && gw1Var13.h != null))) {
                    gw1Var13.cc(db7Var);
                }
                gw1Var13.hd(0, true);
                gw1Var13.Hd(false);
                gw1Var13.ud();
                return;
            case 21:
                this.b.L5(true);
                return;
            case 22:
                gw1 gw1Var14 = this.b;
                db7 db7Var2 = gw1Var14.v5;
                if (db7Var2 != null) {
                    gw1Var14.V9(db7Var2, false, false);
                    v11.t(gw1Var14.getParentActivity(), Uri.parse(gw1Var14.v5.T0), true, false, false, null, null, false, gw1Var14.getMessagesController().n4.J2.f, false, false);
                    return;
                }
                return;
            case 23:
                gw1 gw1Var15 = this.b;
                if (bm.g(gw1Var15.v5.W0)) {
                    new m41(x21.a(gw1Var15.getParentActivity()), gw1Var15.Ga).i(ki6.M0(2131743750, null)).j();
                    return;
                }
                return;
            case 24:
                gw1 gw1Var16 = this.b;
                if (bm.g(gw1Var16.v5.X0)) {
                    new m41(x21.a(gw1Var16.getParentActivity()), gw1Var16.Ga).i(ki6.M0(2131743750, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.I8();
                return;
            case 26:
                gw1 gw1Var17 = this.b;
                if (gw1Var17.m1 != null && gw1Var17.getParentActivity() != null) {
                    vy0 g = ss9.g(1, null, gw1Var17.m1.getContext(), false);
                    Activity parentActivity = gw1Var17.getParentActivity();
                    ew1 ew1Var = gw1Var17.Ga;
                    final m09 m09Var = new m09(parentActivity, (byte) 11);
                    LinearLayout k = zu2.k(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(ki6.M0(2131744814, null));
                    textView.setTypeface(bm.o());
                    int i6 = gyb.A6;
                    izb.X(textView, i6, ew1Var);
                    textView.setTextSize(1, 20.0f);
                    id6 id6Var = new id6(parentActivity, ew1Var);
                    id6Var.setText(bm.K2(ki6.N0("SponsoredMessageInfo2Description1"), ew1Var, null));
                    izb.G(id6Var, gyb.Rc, ew1Var);
                    izb.X(id6Var, i6, ew1Var);
                    id6Var.setTextSize(1, 14.0f);
                    id6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                    id6Var.setOnLinkPressListener(new hd6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            m09 m09Var2 = m09Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                            }
                        }
                    });
                    id6 id6Var2 = new id6(parentActivity, null);
                    id6Var2.setText(bm.K2(ki6.N0("SponsoredMessageInfo2Description2"), ew1Var, null));
                    izb.X(id6Var2, i6, ew1Var);
                    id6Var2.setTextSize(1, 14.0f);
                    id6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    id6Var2.setOnLinkPressListener(new hd6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            m09 m09Var2 = m09Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                            }
                        }
                    });
                    id6 id6Var3 = new id6(parentActivity, null);
                    id6Var3.setText(bm.K2(ki6.N0("SponsoredMessageInfo2Description3"), ew1Var, null));
                    izb.X(id6Var3, i6, ew1Var);
                    id6Var3.setTextSize(1, 14.0f);
                    id6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
                    id6Var3.setOnLinkPressListener(new hd6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            m09 m09Var2 = m09Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(m09Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = gyb.xi;
                    paint.setColor(gyb.u0(i7, ew1Var));
                    paint.setStrokeWidth(bm.M(1.0f));
                    ny0 ny0Var = new ny0(parentActivity, paint);
                    ny0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    ny0Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                    ny0Var.setText(ki6.M0(2131744815, null));
                    izb.X(ny0Var, i7, ew1Var);
                    int i8 = gyb.b5;
                    zv9 e = yxb.e(gyb.u0(i8, ew1Var), 4.0f);
                    ezb M = izb.M(i8);
                    ezb e2 = izb.e(i8);
                    ny0Var.setBackground(e);
                    izb.j(ny0Var, e, M, e2, ew1Var);
                    ny0Var.setTextSize(1, 14.0f);
                    ny0Var.setGravity(16);
                    id6 id6Var4 = new id6(parentActivity, null);
                    id6Var4.setText(bm.K2(ki6.N0("SponsoredMessageInfo2Description4"), ew1Var, null));
                    id6Var4.setLineSpacing(bm.M(2.0f), 1.0f);
                    izb.X(id6Var4, i6, ew1Var);
                    id6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(textView);
                    id6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(id6Var, l3f.t(-1, -2, 0, 0, 18, 0, 0));
                    id6Var2.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(id6Var2, l3f.t(-1, -2, 0, 0, 24, 0, 0));
                    id6Var3.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(id6Var3, l3f.t(-1, -2, 0, 0, 24, 0, 0));
                    k.addView(ny0Var, l3f.t(-2, 34, 1, 22, 14, 22, 0));
                    id6Var4.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(id6Var4, l3f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(m09Var.getContext());
                    scrollView.addView(k);
                    m09Var.addView(scrollView, l3f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.N = m09Var;
                    g.show();
                    return;
                }
                return;
            case 27:
                gw1 gw1Var18 = this.b;
                db7 db7Var3 = gw1Var18.H5;
                if (db7Var3 != null) {
                    gw1Var18.k(db7Var3.f1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                gw1 gw1Var19 = this.b;
                if (gw1Var19.f8()) {
                    str = "";
                }
                gw1Var19.ya(str);
                return;
            default:
                gw1 gw1Var20 = this.b;
                gw1Var20.h6();
                gw1Var20.N3.m(gw1Var20.l6, ki6.M0(2131752855, null), 18);
                return;
        }
    }
}
