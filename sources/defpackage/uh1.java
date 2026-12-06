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
public final class uh1 extends l55 implements ut7 {
    public final long S;
    public FrameLayout T;
    public ow4 U;
    public m82 V;
    public yb W;

    public uh1(long j) {
        this.S = j;
        this.N = true;
        this.M = ul.M(60.0f);
    }

    public static int A0(uh1 uh1Var) {
        return uh1Var.currentAccount;
    }

    public static int B0(uh1 uh1Var) {
        return uh1Var.currentAccount;
    }

    public static void J0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.nvb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh1.J0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, nvb, boolean):void");
    }

    public static qy0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, nvb nvbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        qy0 qy0Var;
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
        qy0 h = to9.h(1, nvbVar, context, false);
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = ul.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = svb.lk;
        } else {
            i2 = svb.Di;
        }
        Drawable K = svb.K(M, svb.w0(i2, nvbVar));
        if (connectedbotstarref.revoked) {
            i3 = svb.lk;
        } else {
            i3 = svb.Di;
        }
        mwb M2 = qwb.M(i3);
        view.setBackground(K);
        qwb.j(view, K, M2, null, nvbVar);
        frameLayout.addView(view, n0f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, n0f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = ul.M(50.0f);
            int i10 = svb.h5;
            Drawable b0 = svb.b0(M3, svb.w0(i10, nvbVar));
            mwb M4 = qwb.M(i10);
            frameLayout2.setBackground(b0);
            qwb.j(frameLayout2, b0, M4, null, nvbVar);
            frameLayout.addView(frameLayout2, n0f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(ul.o());
            textView.setTextSize(1, 12.0f);
            int M5 = ul.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = svb.lk;
            } else {
                i8 = svb.jk;
            }
            Drawable b02 = svb.b0(M5, svb.w0(i8, nvbVar));
            if (connectedbotstarref.revoked) {
                i9 = svb.lk;
            } else {
                i9 = svb.jk;
            }
            mwb M6 = qwb.M(i9);
            textView.setBackground(b02);
            qwb.j(textView, b02, M6, null, nvbVar);
            textView.setTextColor(-1);
            textView.setPadding(ul.M(6.66f), 0, ul.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            ro2 ro2Var = new ro2(2131231977, 0);
            ro2Var.I = 0.937f;
            ro2Var.J = 0.937f;
            ro2Var.r = -ul.M(1.33f);
            ro2Var.s = ul.M(1.0f);
            ro2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, n0f.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, n0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = svb.G6;
        qwb.X(textView2, i11, nvbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(fg6.M0(2131752450, null));
        textView2.setTypeface(ul.o());
        j2.addView(textView2, n0f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = ul.M(28.0f);
        int i12 = svb.a7;
        ShapeDrawable b03 = svb.b0(M7, svb.w0(i12, nvbVar));
        mwb M8 = qwb.M(i12);
        linearLayout3.setBackground(b03);
        qwb.j(linearLayout3, b03, M8, null, nvbVar);
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(14.0f));
        uc0 uc0Var = new uc0((nvb) null);
        linearLayout3.addView(gf0Var, n0f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        qwb.X(textView3, i11, nvbVar);
        textView3.setText(ai3.k(i, connectedbotstarref.bot_id));
        uc0Var.q(X1);
        gf0Var.g(X1, uc0Var);
        linearLayout3.addView(textView3, n0f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = svb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView2, i13, nvbVar, mode);
        imageView2.setImageResource(2131232721);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, n0f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, n0f.t(-2, 28, 1, 4, 0, 4, 0));
        b7f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        qwb.X(textView4, i11, nvbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(ul.U2(fg6.M0(2131752452, null)));
            qy0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String J0 = ec.J0(i15);
                String r = ijc.r(X1);
                int i16 = connectedbotstarref.duration_months;
                qy0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = fg6.M0(2131752469, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = fg6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = fg6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                to9.r(null, null, 2131752453, objArr, textView4);
            } else {
                qy0Var = h;
                i5 = i13;
                String J02 = ec.J0(i15);
                String r2 = ijc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = fg6.M0(2131752469, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = fg6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = fg6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                to9.r(null, null, 2131752451, objArr2, textView4);
            }
        }
        j2.addView(textView4, n0f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            qwb.X(textView5, i11, nvbVar);
            textView5.setTextSize(1, 14.0f);
            to9.q(textView5, 17, null, 2131752454);
            j2.addView(textView5, n0f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = svb.b0(ul.M(28.0f), svb.w0(i12, nvbVar));
            mwb M9 = qwb.M(i12);
            linearLayout4.setBackground(b04);
            qwb.j(linearLayout4, b04, M9, null, nvbVar);
            gf0 gf0Var2 = new gf0(context);
            gf0Var2.setRoundRadius(ul.M(14.0f));
            uc0 uc0Var2 = new uc0((nvb) null);
            linearLayout4.addView(gf0Var2, n0f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            qwb.X(textView6, i11, nvbVar);
            if (j >= 0) {
                TLRPC.User X12 = qh7.s1(i).X1(Long.valueOf(j));
                uc0Var2.q(X12);
                gf0Var2.g(X12, uc0Var2);
                textView6.setText(ijc.r(X12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                uc0Var2.p(M0);
                gf0Var2.g(M0, uc0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, n0f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            qwb.s(imageView3, i5, nvbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, n0f.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, n0f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        qwb.X(textView7, i11, nvbVar);
        int M10 = ul.M(8.0f);
        int i18 = i7;
        int w0 = svb.w0(i18, nvbVar);
        int w02 = svb.w0(i18, nvbVar);
        int i19 = svb.i6;
        int v = svb.v(w02, svb.w0(i19, nvbVar));
        kg0 i0 = svb.i0(M10, M10, M10, M10, w0, v, v);
        mwb M11 = qwb.M(i18);
        mwb p = qwb.p(i18, i19);
        textView7.setBackground(i0);
        qwb.j(textView7, i0, M11, p, nvbVar);
        textView7.setPadding(ul.M(16.0f), ul.M(14.66f), ul.M(16.0f), ul.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, n0f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        g61 g61Var = new g61(nvbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new ro2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fg6.M0(2131752460, null));
            g61Var.i(spannableStringBuilder2, false, true);
        } else {
            g61Var.i(fg6.M0(2131752455, null), false, true);
        }
        j2.addView(g61Var, n0f.o(-1, 48));
        db6 db6Var = new db6(context, nvbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = fg6.a0(null, null, 2131752458, ijc.r(X1));
        } else {
            G3 = fg6.G((int) j3, "ChannelAffiliateProgramLinkOpened", ijc.r(X1));
        }
        db6Var.setText(G3);
        db6Var.setGravity(17);
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.B6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        j2.addView(db6Var, n0f.t(-1, -2, 49, 14, 12, 14, 2));
        qy0 qy0Var2 = qy0Var;
        qy0Var2.N = j2;
        ie7 ie7Var = new ie7(connectedbotstarref, qy0Var2, nvbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new x91(ie7Var, (byte) 6));
        }
        mh1 mh1Var = new mh1(connectedbotstarref, i, qy0Var2, context, j, nvbVar, ie7Var);
        qy0 qy0Var3 = qy0Var2;
        g61Var.setOnClickListener(mh1Var);
        qy0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            ou0.g(i).n();
            ou0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            mh1 mh1Var2 = new mh1(i, qy0Var3, nvbVar, linearLayout5, j, context, connectedbotstarref);
            qy0Var3 = qy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(mh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new xc1(qy0Var3, connectedbotstarref2, (byte) 1));
        qy0Var3.H(svb.h5);
        e S = LaunchActivity.S();
        if (!ul.Q1() && S != null && !ul.u1(S)) {
            qy0Var3.U(S);
        }
        qy0Var3.show();
        return qy0Var3;
    }

    public final void D0(java.util.ArrayList r18, defpackage.hhc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh1.D0(java.util.ArrayList, hhc):void");
    }

    public final void E0(Context context, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, wd wdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            ou0 g = ou0.g(this.currentAccount);
            long j = this.S;
            lu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            qh7.s1(i).k4(connectedstarrefbots.users, false);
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
            yt7.f(i).k(yt7.P3, Long.valueOf(d.b));
            d.a();
            mu0 e = ou0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        wdVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        wd wdVar = new wd(3, null, getParentActivity());
        wdVar.t(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = qh7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new dm(this, wdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = fg6.M0(2131748751, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.a0(null, null, 2131748750, ijc.r(user)));
        alertDialog$Builder.j(fg6.M0(2131748749, null), new l11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                sy5 K = sy5.K(this, view);
                K.l(2131232080, fg6.M0(2131746383, null), new d41(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, fg6.M0(2131752886, null), new d41(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, fg6.M0(2131751720, null), new xv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new ie7(this, context, X1, connectedbotstarref, (byte) 23), fg6.M0(2131748749, null), !connectedbotstarref.revoked, true);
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
        this.F = ul.M(238.0f);
        m82 m82Var = new m82(context, (byte) 4);
        this.V = m82Var;
        qwb.h(svb.i5, null, m82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ow4 ow4Var = new ow4(context, 1, 3);
        this.U = ow4Var;
        ow4Var.setImportantForAccessibility(4);
        ew4 ew4Var = this.U.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, n0f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(fg6.M0(2131752440, null), ul.U2(fg6.M0(2131752441, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new l11(this, context, (byte) 8));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb ybVar;
        int i3 = yt7.P3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                yb ybVar2 = this.W;
                if (ybVar2 != null) {
                    ybVar2.O(true);
                }
                ou0.g(this.currentAccount).d(j).a();
            }
        } else if (i == yt7.O3 && ((Long) objArr[0]).longValue() == j && (ybVar = this.W) != null) {
            ybVar.O(true);
        }
    }

    @Override
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = ybVar;
        return ybVar;
    }

    @Override
    public final t2b m0() {
        xb xbVar = new xb(getParentActivity(), (byte) 1);
        xbVar.c();
        return xbVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.P3);
        yt7.f(this.currentAccount).b(this, yt7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.P3);
        yt7.f(this.currentAccount).n(this, yt7.O3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
