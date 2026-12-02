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
public final class oh1 extends w45 implements as7 {
    public final long S;
    public FrameLayout T;
    public aw4 U;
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

    public static void J0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.stb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh1.J0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, stb, boolean):void");
    }

    public static ky0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, stb stbVar) {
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
        ky0 h = dn9.h(1, stbVar, context, false);
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = dn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = ol.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = xtb.nk;
        } else {
            i2 = xtb.Fi;
        }
        Drawable K = xtb.K(M, xtb.v0(i2, stbVar));
        if (connectedbotstarref.revoked) {
            i3 = xtb.nk;
        } else {
            i3 = xtb.Fi;
        }
        rub M2 = vub.M(i3);
        view.setBackground(K);
        vub.j(view, K, M2, null, stbVar);
        frameLayout.addView(view, tye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, tye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = ol.M(50.0f);
            int i10 = xtb.h5;
            Drawable b0 = xtb.b0(M3, xtb.v0(i10, stbVar));
            rub M4 = vub.M(i10);
            frameLayout2.setBackground(b0);
            vub.j(frameLayout2, b0, M4, null, stbVar);
            frameLayout.addView(frameLayout2, tye.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 12.0f);
            int M5 = ol.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = xtb.nk;
            } else {
                i8 = xtb.lk;
            }
            Drawable b02 = xtb.b0(M5, xtb.v0(i8, stbVar));
            if (connectedbotstarref.revoked) {
                i9 = xtb.nk;
            } else {
                i9 = xtb.lk;
            }
            rub M6 = vub.M(i9);
            textView.setBackground(b02);
            vub.j(textView, b02, M6, null, stbVar);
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
            frameLayout2.addView(textView, tye.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, tye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = xtb.G6;
        vub.X(textView2, i11, stbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(pf6.M0(2131752449, null));
        textView2.setTypeface(ol.o());
        j2.addView(textView2, tye.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = ol.M(28.0f);
        int i12 = xtb.a7;
        ShapeDrawable b03 = xtb.b0(M7, xtb.v0(i12, stbVar));
        rub M8 = vub.M(i12);
        linearLayout3.setBackground(b03);
        vub.j(linearLayout3, b03, M8, null, stbVar);
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(14.0f));
        oc0 oc0Var = new oc0((stb) null);
        linearLayout3.addView(af0Var, tye.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        vub.X(textView3, i11, stbVar);
        textView3.setText(uh3.k(i, connectedbotstarref.bot_id));
        oc0Var.q(X1);
        af0Var.g(X1, oc0Var);
        linearLayout3.addView(textView3, tye.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = xtb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(imageView2, i13, stbVar, mode);
        imageView2.setImageResource(2131232717);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, tye.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, tye.t(-2, 28, 1, 4, 0, 4, 0));
        e5f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        vub.X(textView4, i11, stbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(ol.T2(pf6.M0(2131752451, null)));
            ky0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String J0 = cc.J0(i15);
                String r = mhc.r(X1);
                int i16 = connectedbotstarref.duration_months;
                ky0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = pf6.M0(2131752468, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = pf6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = pf6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                dn9.r(null, null, 2131752452, objArr, textView4);
            } else {
                ky0Var = h;
                i5 = i13;
                String J02 = cc.J0(i15);
                String r2 = mhc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = pf6.M0(2131752468, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = pf6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = pf6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dn9.r(null, null, 2131752450, objArr2, textView4);
            }
        }
        j2.addView(textView4, tye.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            vub.X(textView5, i11, stbVar);
            textView5.setTextSize(1, 14.0f);
            dn9.q(textView5, 17, null, 2131752453);
            j2.addView(textView5, tye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = xtb.b0(ol.M(28.0f), xtb.v0(i12, stbVar));
            rub M9 = vub.M(i12);
            linearLayout4.setBackground(b04);
            vub.j(linearLayout4, b04, M9, null, stbVar);
            af0 af0Var2 = new af0(context);
            af0Var2.setRoundRadius(ol.M(14.0f));
            oc0 oc0Var2 = new oc0((stb) null);
            linearLayout4.addView(af0Var2, tye.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            vub.X(textView6, i11, stbVar);
            if (j >= 0) {
                TLRPC.User X12 = zg7.s1(i).X1(Long.valueOf(j));
                oc0Var2.q(X12);
                af0Var2.g(X12, oc0Var2);
                textView6.setText(mhc.r(X12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
                oc0Var2.p(M0);
                af0Var2.g(M0, oc0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, tye.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            vub.s(imageView3, i5, stbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, tye.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, tye.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        vub.X(textView7, i11, stbVar);
        int M10 = ol.M(8.0f);
        int i18 = i7;
        int v0 = xtb.v0(i18, stbVar);
        int v02 = xtb.v0(i18, stbVar);
        int i19 = xtb.i6;
        int v = xtb.v(v02, xtb.v0(i19, stbVar));
        eg0 i0 = xtb.i0(M10, M10, M10, M10, v0, v, v);
        rub M11 = vub.M(i18);
        rub p = vub.p(i18, i19);
        textView7.setBackground(i0);
        vub.j(textView7, i0, M11, p, stbVar);
        textView7.setPadding(ol.M(16.0f), ol.M(14.66f), ol.M(16.0f), ol.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, tye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        a61 a61Var = new a61(stbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new mo2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) pf6.M0(2131752459, null));
            a61Var.i(spannableStringBuilder2, false, true);
        } else {
            a61Var.i(pf6.M0(2131752454, null), false, true);
        }
        j2.addView(a61Var, tye.o(-1, 48));
        na6 na6Var = new na6(context, stbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = pf6.a0(null, null, 2131752457, mhc.r(X1));
        } else {
            G3 = pf6.G((int) j3, "ChannelAffiliateProgramLinkOpened", mhc.r(X1));
        }
        na6Var.setText(G3);
        na6Var.setGravity(17);
        na6Var.setTextSize(1, 12.0f);
        vub.X(na6Var, xtb.B6, stbVar);
        vub.G(na6Var, xtb.Xc, stbVar);
        j2.addView(na6Var, tye.t(-1, -2, 49, 14, 12, 14, 2));
        ky0 ky0Var2 = ky0Var;
        ky0Var2.N = j2;
        rd7 rd7Var = new rd7(connectedbotstarref, ky0Var2, stbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new r91(rd7Var, (byte) 6));
        }
        gh1 gh1Var = new gh1(connectedbotstarref, i, ky0Var2, context, j, stbVar, rd7Var);
        ky0 ky0Var3 = ky0Var2;
        a61Var.setOnClickListener(gh1Var);
        ky0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            iu0.g(i).n();
            iu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            gh1 gh1Var2 = new gh1(i, ky0Var3, stbVar, linearLayout5, j, context, connectedbotstarref);
            ky0Var3 = ky0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(gh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new rc1(ky0Var3, connectedbotstarref2, (byte) 1));
        ky0Var3.I(xtb.h5);
        e S = LaunchActivity.S();
        if (!ol.P1() && S != null && !ol.t1(S)) {
            ky0Var3.U(S);
        }
        ky0Var3.show();
        return ky0Var3;
    }

    public final void D0(java.util.ArrayList r18, defpackage.lfc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh1.D0(java.util.ArrayList, lfc):void");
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
            zg7.s1(i).i4(connectedstarrefbots.users, false);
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
            es7.f(i).k(es7.N3, Long.valueOf(d.b));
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
        editconnectedstarrefbot.peer = zg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new xl(this, pdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = pf6.M0(2131748750, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(pf6.a0(null, null, 2131748749, mhc.r(user)));
        alertDialog$Builder.j(pf6.M0(2131748748, null), new f11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = zg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                cy5 K = cy5.K(this, view);
                K.l(2131232080, pf6.M0(2131746422, null), new x31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, pf6.M0(2131752885, null), new x31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, pf6.M0(2131751719, null), new rv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new rd7(this, context, X1, connectedbotstarref, (byte) 23), pf6.M0(2131748748, null), !connectedbotstarref.revoked, true);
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
        vub.h(xtb.i5, null, h82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        aw4 aw4Var = new aw4(context, 1, 3);
        this.U = aw4Var;
        aw4Var.setImportantForAccessibility(4);
        qv4 qv4Var = this.U.b;
        qv4Var.z = xtb.Wk;
        qv4Var.A = xtb.Xk;
        qv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, tye.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(pf6.M0(2131752439, null), ol.T2(pf6.M0(2131752440, null)), this.T, null);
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
        int i3 = es7.N3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                wb wbVar2 = this.W;
                if (wbVar2 != null) {
                    wbVar2.O(true);
                }
                iu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == es7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
            wbVar.O(true);
        }
    }

    @Override
    public final sc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override
    public final x0b m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.N3);
        es7.f(this.currentAccount).b(this, es7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.N3);
        es7.f(this.currentAccount).n(this, es7.M3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        aw4 aw4Var = this.U;
        if (aw4Var != null) {
            aw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        aw4 aw4Var = this.U;
        if (aw4Var != null) {
            aw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
