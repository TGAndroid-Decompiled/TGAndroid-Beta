package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class oh1 extends v45 implements zr7 {
    public final long S;
    public FrameLayout T;
    public zv4 U;
    public h82 V;
    public wb W;

    public oh1(long j) {
        this.S = j;
        this.N = true;
        this.M = ol.M(60.0f);
    }

    public static int A0(oh1 oh1Var) {
        return oh1Var.currentAccount;
    }

    public static int B0(oh1 oh1Var) {
        return oh1Var.currentAccount;
    }

    public static void J0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.rtb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh1.J0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, rtb, boolean):void");
    }

    public static ky0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, rtb rtbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ky0 ky0Var;
        int i5;
        char c;
        String G;
        int i6;
        char c2;
        String G2;
        int i7;
        LinearLayout linearLayout2;
        String str;
        String G3;
        TL_payments.connectedBotStarRef connectedbotstarref2;
        String str2;
        int i8;
        int i9;
        if (connectedbotstarref == null || context == null) {
            return null;
        }
        ky0 h = cn9.h(1, rtbVar, context, false);
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = cn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = ol.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = wtb.nk;
        } else {
            i2 = wtb.Fi;
        }
        Drawable K = wtb.K(M, wtb.v0(i2, rtbVar));
        if (connectedbotstarref.revoked) {
            i3 = wtb.nk;
        } else {
            i3 = wtb.Fi;
        }
        qub M2 = uub.M(i3);
        view.setBackground(K);
        uub.j(view, K, M2, null, rtbVar);
        frameLayout.addView(view, sye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (connectedbotstarref.revoked) {
            i4 = 2131232214;
        } else {
            i4 = 2131232208;
        }
        imageView.setImageResource(i4);
        if (connectedbotstarref.revoked) {
            f = 2.0f;
        } else {
            f = 1.8f;
        }
        imageView.setScaleX(f);
        if (connectedbotstarref.revoked) {
            f2 = 2.0f;
        } else {
            f2 = 1.8f;
        }
        imageView.setScaleY(f2);
        frameLayout.addView(imageView, sye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = ol.M(50.0f);
            int i10 = wtb.h5;
            Drawable b0 = wtb.b0(M3, wtb.v0(i10, rtbVar));
            qub M4 = uub.M(i10);
            frameLayout2.setBackground(b0);
            uub.j(frameLayout2, b0, M4, null, rtbVar);
            frameLayout.addView(frameLayout2, sye.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 12.0f);
            int M5 = ol.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = wtb.nk;
            } else {
                i8 = wtb.lk;
            }
            Drawable b02 = wtb.b0(M5, wtb.v0(i8, rtbVar));
            if (connectedbotstarref.revoked) {
                i9 = wtb.nk;
            } else {
                i9 = wtb.lk;
            }
            qub M6 = uub.M(i9);
            textView.setBackground(b02);
            uub.j(textView, b02, M6, null, rtbVar);
            textView.setTextColor(-1);
            textView.setPadding(ol.M(6.66f), 0, ol.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            mo2 mo2Var = new mo2(2131231977, 0);
            mo2Var.I = 0.937f;
            mo2Var.J = 0.937f;
            mo2Var.r = -ol.M(1.33f);
            mo2Var.s = ol.M(1.0f);
            mo2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, sye.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = wtb.G6;
        uub.X(textView2, i11, rtbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131752449, null));
        textView2.setTypeface(ol.o());
        j2.addView(textView2, sye.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = ol.M(28.0f);
        int i12 = wtb.a7;
        ShapeDrawable b03 = wtb.b0(M7, wtb.v0(i12, rtbVar));
        qub M8 = uub.M(i12);
        linearLayout3.setBackground(b03);
        uub.j(linearLayout3, b03, M8, null, rtbVar);
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(14.0f));
        oc0 oc0Var = new oc0((rtb) null);
        linearLayout3.addView(af0Var, sye.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        uub.X(textView3, i11, rtbVar);
        textView3.setText(uh3.k(i, connectedbotstarref.bot_id));
        oc0Var.q(X1);
        af0Var.g(X1, oc0Var);
        linearLayout3.addView(textView3, sye.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = wtb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView2, i13, rtbVar, mode);
        imageView2.setImageResource(2131232717);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, sye.t(-2, 28, 1, 4, 0, 4, 0));
        d5f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        uub.X(textView4, i11, rtbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(ol.T2(of6.M0(2131752451, null)));
            ky0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String J0 = cc.J0(i15);
                String r = lhc.r(X1);
                int i16 = connectedbotstarref.duration_months;
                ky0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = of6.M0(2131752468, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = of6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = of6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                cn9.r(null, null, 2131752452, objArr, textView4);
            } else {
                ky0Var = h;
                i5 = i13;
                String J02 = cc.J0(i15);
                String r2 = lhc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = of6.M0(2131752468, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = of6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = of6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                cn9.r(null, null, 2131752450, objArr2, textView4);
            }
        }
        j2.addView(textView4, sye.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            uub.X(textView5, i11, rtbVar);
            textView5.setTextSize(1, 14.0f);
            cn9.q(textView5, 17, null, 2131752453);
            j2.addView(textView5, sye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = wtb.b0(ol.M(28.0f), wtb.v0(i12, rtbVar));
            qub M9 = uub.M(i12);
            linearLayout4.setBackground(b04);
            uub.j(linearLayout4, b04, M9, null, rtbVar);
            af0 af0Var2 = new af0(context);
            af0Var2.setRoundRadius(ol.M(14.0f));
            oc0 oc0Var2 = new oc0((rtb) null);
            linearLayout4.addView(af0Var2, sye.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            uub.X(textView6, i11, rtbVar);
            if (j >= 0) {
                TLRPC.User X12 = yg7.s1(i).X1(Long.valueOf(j));
                oc0Var2.q(X12);
                af0Var2.g(X12, oc0Var2);
                textView6.setText(lhc.r(X12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
                oc0Var2.p(M0);
                af0Var2.g(M0, oc0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, sye.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            uub.s(imageView3, i5, rtbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, sye.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, sye.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        uub.X(textView7, i11, rtbVar);
        int M10 = ol.M(8.0f);
        int i18 = i7;
        int v0 = wtb.v0(i18, rtbVar);
        int v02 = wtb.v0(i18, rtbVar);
        int i19 = wtb.i6;
        int v = wtb.v(v02, wtb.v0(i19, rtbVar));
        eg0 i0 = wtb.i0(M10, M10, M10, M10, v0, v, v);
        qub M11 = uub.M(i18);
        qub p = uub.p(i18, i19);
        textView7.setBackground(i0);
        uub.j(textView7, i0, M11, p, rtbVar);
        textView7.setPadding(ol.M(16.0f), ol.M(14.66f), ol.M(16.0f), ol.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        a61 a61Var = new a61(rtbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new mo2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) of6.M0(2131752459, null));
            a61Var.i(spannableStringBuilder2, false, true);
        } else {
            a61Var.i(of6.M0(2131752454, null), false, true);
        }
        j2.addView(a61Var, sye.o(-1, 48));
        ma6 ma6Var = new ma6(context, rtbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = of6.a0(null, null, 2131752457, lhc.r(X1));
        } else {
            G3 = of6.G((int) j3, "ChannelAffiliateProgramLinkOpened", lhc.r(X1));
        }
        ma6Var.setText(G3);
        ma6Var.setGravity(17);
        ma6Var.setTextSize(1, 12.0f);
        uub.X(ma6Var, wtb.B6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        j2.addView(ma6Var, sye.t(-1, -2, 49, 14, 12, 14, 2));
        ky0 ky0Var2 = ky0Var;
        ky0Var2.N = j2;
        qd7 qd7Var = new qd7(connectedbotstarref, ky0Var2, rtbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new r91(qd7Var, (byte) 6));
        }
        gh1 gh1Var = new gh1(connectedbotstarref, i, ky0Var2, context, j, rtbVar, qd7Var);
        ky0 ky0Var3 = ky0Var2;
        a61Var.setOnClickListener(gh1Var);
        ky0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            iu0.g(i).n();
            iu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            gh1 gh1Var2 = new gh1(i, ky0Var3, rtbVar, linearLayout5, j, context, connectedbotstarref);
            ky0Var3 = ky0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(gh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new rc1(ky0Var3, connectedbotstarref2, (byte) 1));
        ky0Var3.I(wtb.h5);
        e S = LaunchActivity.S();
        if (!ol.P1() && S != null && !ol.t1(S)) {
            ky0Var3.U(S);
        }
        ky0Var3.show();
        return ky0Var3;
    }

    public final void D0(java.util.ArrayList r18, defpackage.kfc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh1.D0(java.util.ArrayList, kfc):void");
    }

    public final void E0(Context context, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, pd pdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            iu0 g = iu0.g(this.currentAccount);
            long j = this.S;
            fu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            yg7.s1(i).i4(connectedstarrefbots.users, false);
            for (int i2 = 0; i2 < connectedstarrefbots.connected_bots.size(); i2++) {
                TL_payments.connectedBotStarRef connectedbotstarref = connectedstarrefbots.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    } else if (((TL_payments.connectedBotStarRef) arrayList.get(i3)).bot_id == connectedbotstarref.bot_id) {
                        if (connectedbotstarref.revoked) {
                            arrayList.remove(i3);
                            d.c = Math.max(d.c - 1, 0);
                        } else {
                            arrayList.set(i3, connectedbotstarref);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            ds7.f(i).k(ds7.N3, Long.valueOf(d.b));
            d.a();
            gu0 e = iu0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        pdVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        pd pdVar = new pd(3, null, getParentActivity());
        pdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = yg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new xl(this, pdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = of6.M0(2131748750, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(of6.a0(null, null, 2131748749, lhc.r(user)));
        alertDialog$Builder.j(of6.M0(2131748748, null), new f11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = yg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                by5 K = by5.K(this, view);
                K.l(2131232080, of6.M0(2131746422, null), new x31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, of6.M0(2131752885, null), new x31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, of6.M0(2131751719, null), new rv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new qd7(this, context, X1, connectedbotstarref, (byte) 23), of6.M0(2131748748, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = ol.M(238.0f);
        h82 h82Var = new h82(context, (byte) 4);
        this.V = h82Var;
        uub.h(wtb.i5, null, h82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        zv4 zv4Var = new zv4(context, 1, 3);
        this.U = zv4Var;
        zv4Var.setImportantForAccessibility(4);
        pv4 pv4Var = this.U.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, sye.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(of6.M0(2131752439, null), ol.T2(of6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new f11(this, context, (byte) 8));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = ds7.N3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                wb wbVar2 = this.W;
                if (wbVar2 != null) {
                    wbVar2.O(true);
                }
                iu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == ds7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
            wbVar.O(true);
        }
    }

    @Override
    public final rc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override
    public final w0b m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.N3);
        ds7.f(this.currentAccount).b(this, ds7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.N3);
        ds7.f(this.currentAccount).n(this, ds7.M3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        zv4 zv4Var = this.U;
        if (zv4Var != null) {
            zv4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        zv4 zv4Var = this.U;
        if (zv4Var != null) {
            zv4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
