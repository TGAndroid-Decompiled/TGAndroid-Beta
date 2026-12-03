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
public final class ph1 extends x45 implements as7 {
    public final long S;
    public FrameLayout T;
    public bw4 U;
    public i82 V;
    public wb W;

    public ph1(long j) {
        this.S = j;
        this.N = true;
        this.M = pl.M(60.0f);
    }

    public static int A0(ph1 ph1Var) {
        return ph1Var.currentAccount;
    }

    public static int B0(ph1 ph1Var) {
        return ph1Var.currentAccount;
    }

    public static void J0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.stb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph1.J0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, stb, boolean):void");
    }

    public static ly0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, stb stbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ly0 ly0Var;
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
        ly0 g = ep9.g(1, stbVar, context, false);
        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i10 = ep9.i(context, 1);
        i10.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i10.setClipChildren(false);
        i10.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = pl.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = wtb.nk;
        } else {
            i2 = wtb.Fi;
        }
        Drawable K = wtb.K(M, wtb.v0(i2, stbVar));
        if (connectedbotstarref.revoked) {
            i3 = wtb.nk;
        } else {
            i3 = wtb.Fi;
        }
        qub M2 = uub.M(i3);
        view.setBackground(K);
        uub.j(view, K, M2, null, stbVar);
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
            int M3 = pl.M(50.0f);
            int i11 = wtb.h5;
            Drawable b0 = wtb.b0(M3, wtb.v0(i11, stbVar));
            qub M4 = uub.M(i11);
            frameLayout2.setBackground(b0);
            uub.j(frameLayout2, b0, M4, null, stbVar);
            frameLayout.addView(frameLayout2, sye.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(pl.o());
            textView.setTextSize(1, 12.0f);
            int M5 = pl.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = wtb.nk;
            } else {
                i8 = wtb.lk;
            }
            Drawable b02 = wtb.b0(M5, wtb.v0(i8, stbVar));
            if (connectedbotstarref.revoked) {
                i9 = wtb.nk;
            } else {
                i9 = wtb.lk;
            }
            qub M6 = uub.M(i9);
            textView.setBackground(b02);
            uub.j(textView, b02, M6, null, stbVar);
            textView.setTextColor(-1);
            textView.setPadding(pl.M(6.66f), 0, pl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            no2 no2Var = new no2(2131231977, 0);
            no2Var.I = 0.937f;
            no2Var.J = 0.937f;
            no2Var.r = -pl.M(1.33f);
            no2Var.s = pl.M(1.0f);
            no2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, sye.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i10.addView(frameLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i12 = wtb.G6;
        uub.X(textView2, i12, stbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(qf6.M0(2131752449, null));
        textView2.setTypeface(pl.o());
        i10.addView(textView2, sye.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = pl.M(28.0f);
        int i13 = wtb.a7;
        ShapeDrawable b03 = wtb.b0(M7, wtb.v0(i13, stbVar));
        qub M8 = uub.M(i13);
        linearLayout3.setBackground(b03);
        uub.j(linearLayout3, b03, M8, null, stbVar);
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(14.0f));
        pc0 pc0Var = new pc0((stb) null);
        linearLayout3.addView(bf0Var, sye.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        uub.X(textView3, i12, stbVar);
        textView3.setText(vh3.k(i, connectedbotstarref.bot_id));
        pc0Var.q(X1);
        bf0Var.g(X1, pc0Var);
        linearLayout3.addView(textView3, sye.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i14 = wtb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView2, i14, stbVar, mode);
        imageView2.setImageResource(2131232717);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 5, 0, 8, 0));
        i10.addView(linearLayout3, sye.t(-2, 28, 1, 4, 0, 4, 0));
        d5f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        uub.X(textView4, i12, stbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(pl.U2(qf6.M0(2131752451, null)));
            ly0Var = g;
            i5 = i14;
            linearLayout = linearLayout3;
        } else {
            int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i16 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i15 < 0) {
                String J0 = cc.J0(i16);
                String r = mhc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                ly0Var = g;
                i5 = i14;
                if (i17 <= 0) {
                    G2 = qf6.M0(2131752468, null);
                    c2 = 0;
                } else if (i17 >= 12 && i17 % 12 == 0) {
                    c2 = 0;
                    G2 = qf6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = qf6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                ep9.q(null, null, 2131752452, objArr, textView4);
            } else {
                ly0Var = g;
                i5 = i14;
                String J02 = cc.J0(i16);
                String r2 = mhc.r(X1);
                int i18 = connectedbotstarref.duration_months;
                if (i18 <= 0) {
                    G = qf6.M0(2131752468, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i18 >= 12 && i18 % 12 == 0) {
                        c = 0;
                        G = qf6.G(i18 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = qf6.G(i18, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                ep9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i10.addView(textView4, sye.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            uub.X(textView5, i12, stbVar);
            textView5.setTextSize(1, 14.0f);
            ep9.p(textView5, 17, null, 2131752453);
            i10.addView(textView5, sye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = wtb.b0(pl.M(28.0f), wtb.v0(i13, stbVar));
            qub M9 = uub.M(i13);
            linearLayout4.setBackground(b04);
            uub.j(linearLayout4, b04, M9, null, stbVar);
            bf0 bf0Var2 = new bf0(context);
            bf0Var2.setRoundRadius(pl.M(14.0f));
            pc0 pc0Var2 = new pc0((stb) null);
            linearLayout4.addView(bf0Var2, sye.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            uub.X(textView6, i12, stbVar);
            if (j >= 0) {
                TLRPC.User X12 = ah7.s1(i).X1(Long.valueOf(j));
                pc0Var2.q(X12);
                bf0Var2.g(X12, pc0Var2);
                textView6.setText(mhc.r(X12));
                i7 = i13;
            } else {
                i7 = i13;
                TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
                pc0Var2.p(M0);
                bf0Var2.g(M0, pc0Var2);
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
            uub.s(imageView3, i5, stbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, sye.t(-2, -2, 16, 2, 0, 5, 0));
            i10.addView(linearLayout4, sye.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i13;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        uub.X(textView7, i12, stbVar);
        int M10 = pl.M(8.0f);
        int i19 = i7;
        int v0 = wtb.v0(i19, stbVar);
        int v02 = wtb.v0(i19, stbVar);
        int i20 = wtb.i6;
        int v = wtb.v(v02, wtb.v0(i20, stbVar));
        fg0 i0 = wtb.i0(M10, M10, M10, M10, v0, v, v);
        qub M11 = uub.M(i19);
        qub p = uub.p(i19, i20);
        textView7.setBackground(i0);
        uub.j(textView7, i0, M11, p, stbVar);
        textView7.setPadding(pl.M(16.0f), pl.M(14.66f), pl.M(16.0f), pl.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        i10.addView(textView7, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        b61 b61Var = new b61(stbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new no2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131752459, null));
            b61Var.i(spannableStringBuilder2, false, true);
        } else {
            b61Var.i(qf6.M0(2131752454, null), false, true);
        }
        i10.addView(b61Var, sye.o(-1, 48));
        oa6 oa6Var = new oa6(context, stbVar);
        long j2 = connectedbotstarref.participants;
        if (j2 <= 0) {
            G3 = qf6.a0(null, null, 2131752457, mhc.r(X1));
        } else {
            G3 = qf6.G((int) j2, "ChannelAffiliateProgramLinkOpened", mhc.r(X1));
        }
        oa6Var.setText(G3);
        oa6Var.setGravity(17);
        oa6Var.setTextSize(1, 12.0f);
        uub.X(oa6Var, wtb.B6, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        i10.addView(oa6Var, sye.t(-1, -2, 49, 14, 12, 14, 2));
        ly0 ly0Var2 = ly0Var;
        ly0Var2.N = i10;
        dd7 dd7Var = new dd7(connectedbotstarref, ly0Var2, stbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new s91(dd7Var, (byte) 6));
        }
        hh1 hh1Var = new hh1(connectedbotstarref, i, ly0Var2, context, j, stbVar, dd7Var);
        ly0 ly0Var3 = ly0Var2;
        b61Var.setOnClickListener(hh1Var);
        ly0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            ju0.g(i).n();
            ju0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            hh1 hh1Var2 = new hh1(i, ly0Var3, stbVar, linearLayout5, j, context, connectedbotstarref);
            ly0Var3 = ly0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new sc1(ly0Var3, connectedbotstarref2, (byte) 1));
        ly0Var3.I(wtb.h5);
        e S = LaunchActivity.S();
        if (!pl.Q1() && S != null && !pl.u1(S)) {
            ly0Var3.U(S);
        }
        ly0Var3.show();
        return ly0Var3;
    }

    public final void D0(java.util.ArrayList r18, defpackage.lfc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph1.D0(java.util.ArrayList, lfc):void");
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

    public final void F0(TLObject tLObject, qd qdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            ju0 g = ju0.g(this.currentAccount);
            long j = this.S;
            gu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ah7.s1(i).k4(connectedstarrefbots.users, false);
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
            hu0 e = ju0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        qdVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        qd qdVar = new qd(3, null, getParentActivity());
        qdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ah7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new yl(this, qdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = qf6.M0(2131748750, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.a0(null, null, 2131748749, mhc.r(user)));
        alertDialog$Builder.j(qf6.M0(2131748748, null), new g11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                dy5 K = dy5.K(this, view);
                K.l(2131232080, qf6.M0(2131746422, null), new y31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, qf6.M0(2131752885, null), new y31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, qf6.M0(2131751719, null), new sv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new dd7(this, context, X1, connectedbotstarref, (byte) 23), qf6.M0(2131748748, null), !connectedbotstarref.revoked, true);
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
        this.F = pl.M(238.0f);
        i82 i82Var = new i82(context, (byte) 4);
        this.V = i82Var;
        uub.h(wtb.i5, null, i82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        bw4 bw4Var = new bw4(context, 1, 3);
        this.U = bw4Var;
        bw4Var.setImportantForAccessibility(4);
        rv4 rv4Var = this.U.b;
        rv4Var.z = wtb.Wk;
        rv4Var.A = wtb.Xk;
        rv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, sye.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(qf6.M0(2131752439, null), pl.U2(qf6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new g11(this, context, (byte) 8));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.c.setItemAnimator(zd3Var);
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
                ju0.g(this.currentAccount).d(j).a();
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
        bw4 bw4Var = this.U;
        if (bw4Var != null) {
            bw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        bw4 bw4Var = this.U;
        if (bw4Var != null) {
            bw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
