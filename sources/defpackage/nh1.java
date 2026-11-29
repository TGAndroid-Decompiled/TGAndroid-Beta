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
public final class nh1 extends e35 implements kp7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public w72 V;
    public wb W;

    public nh1(long j) {
        this.S = j;
        this.N = true;
        this.M = hm.L(60.0f);
    }

    public static int A0(nh1 nh1Var) {
        return nh1Var.currentAccount;
    }

    public static int B0(nh1 nh1Var) {
        return nh1Var.currentAccount;
    }

    public static void J0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.wqb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh1.J0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, wqb, boolean):void");
    }

    public static my0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, wqb wqbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        my0 my0Var;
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
        my0 h = mk9.h(1, wqbVar, context, false);
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int L = hm.L(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = brb.nk;
        } else {
            i2 = brb.Fi;
        }
        Drawable K = brb.K(L, brb.v0(i2, wqbVar));
        if (connectedbotstarref.revoked) {
            i3 = brb.nk;
        } else {
            i3 = brb.Fi;
        }
        wrb M = asb.M(i3);
        view.setBackground(K);
        asb.j(view, K, M, null, wqbVar);
        frameLayout.addView(view, dve.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (connectedbotstarref.revoked) {
            i4 = 2131232212;
        } else {
            i4 = 2131232206;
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
        frameLayout.addView(imageView, dve.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int L2 = hm.L(50.0f);
            int i10 = brb.h5;
            Drawable b0 = brb.b0(L2, brb.v0(i10, wqbVar));
            wrb M2 = asb.M(i10);
            frameLayout2.setBackground(b0);
            asb.j(frameLayout2, b0, M2, null, wqbVar);
            frameLayout.addView(frameLayout2, dve.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(hm.o());
            textView.setTextSize(1, 12.0f);
            int L3 = hm.L(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = brb.nk;
            } else {
                i8 = brb.lk;
            }
            Drawable b02 = brb.b0(L3, brb.v0(i8, wqbVar));
            if (connectedbotstarref.revoked) {
                i9 = brb.nk;
            } else {
                i9 = brb.lk;
            }
            wrb M3 = asb.M(i9);
            textView.setBackground(b02);
            asb.j(textView, b02, M3, null, wqbVar);
            textView.setTextColor(-1);
            textView.setPadding(hm.L(6.66f), 0, hm.L(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            do2 do2Var = new do2(2131231975, 0);
            do2Var.I = 0.937f;
            do2Var.J = 0.937f;
            do2Var.r = -hm.L(1.33f);
            do2Var.s = hm.L(1.0f);
            do2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, dve.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, dve.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = brb.G6;
        asb.X(textView2, i11, wqbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131752425, null));
        textView2.setTypeface(hm.o());
        j2.addView(textView2, dve.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int L4 = hm.L(28.0f);
        int i12 = brb.a7;
        ShapeDrawable b03 = brb.b0(L4, brb.v0(i12, wqbVar));
        wrb M4 = asb.M(i12);
        linearLayout3.setBackground(b03);
        asb.j(linearLayout3, b03, M4, null, wqbVar);
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(14.0f));
        rc0 rc0Var = new rc0((wqb) null);
        linearLayout3.addView(df0Var, dve.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        asb.X(textView3, i11, wqbVar);
        textView3.setText(fh3.k(i, connectedbotstarref.bot_id));
        rc0Var.q(Y1);
        df0Var.g(Y1, rc0Var);
        linearLayout3.addView(textView3, dve.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = brb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView2, i13, wqbVar, mode);
        imageView2.setImageResource(2131232714);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, dve.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, dve.t(-2, 28, 1, 4, 0, 4, 0));
        s1f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        asb.X(textView4, i11, wqbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(hm.S2(nd6.M0(2131752427, null)));
            my0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String J0 = cc.J0(i15);
                String r = nec.r(Y1);
                int i16 = connectedbotstarref.duration_months;
                my0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = nd6.M0(2131752444, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = nd6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = nd6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                mk9.r(null, null, 2131752428, objArr, textView4);
            } else {
                my0Var = h;
                i5 = i13;
                String J02 = cc.J0(i15);
                String r2 = nec.r(Y1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = nd6.M0(2131752444, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = nd6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = nd6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                mk9.r(null, null, 2131752426, objArr2, textView4);
            }
        }
        j2.addView(textView4, dve.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            asb.X(textView5, i11, wqbVar);
            textView5.setTextSize(1, 14.0f);
            mk9.q(textView5, 17, null, 2131752429);
            j2.addView(textView5, dve.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = brb.b0(hm.L(28.0f), brb.v0(i12, wqbVar));
            wrb M5 = asb.M(i12);
            linearLayout4.setBackground(b04);
            asb.j(linearLayout4, b04, M5, null, wqbVar);
            df0 df0Var2 = new df0(context);
            df0Var2.setRoundRadius(hm.L(14.0f));
            rc0 rc0Var2 = new rc0((wqb) null);
            linearLayout4.addView(df0Var2, dve.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            asb.X(textView6, i11, wqbVar);
            if (j >= 0) {
                TLRPC.User Y12 = ye7.t1(i).Y1(Long.valueOf(j));
                rc0Var2.q(Y12);
                df0Var2.g(Y12, rc0Var2);
                textView6.setText(nec.r(Y12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                rc0Var2.p(N0);
                df0Var2.g(N0, rc0Var2);
                if (N0 == null) {
                    str2 = "";
                } else {
                    str2 = N0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, dve.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            asb.s(imageView3, i5, wqbVar, mode);
            imageView3.setImageResource(2131230874);
            linearLayout4.addView(imageView3, dve.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, dve.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        asb.X(textView7, i11, wqbVar);
        int L5 = hm.L(8.0f);
        int i18 = i7;
        int v0 = brb.v0(i18, wqbVar);
        int v02 = brb.v0(i18, wqbVar);
        int i19 = brb.i6;
        int v = brb.v(v02, brb.v0(i19, wqbVar));
        hg0 i0 = brb.i0(L5, L5, L5, L5, v0, v, v);
        wrb M6 = asb.M(i18);
        wrb p = asb.p(i18, i19);
        textView7.setBackground(i0);
        asb.j(textView7, i0, M6, p, wqbVar);
        textView7.setPadding(hm.L(16.0f), hm.L(14.66f), hm.L(16.0f), hm.L(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, dve.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        c61 c61Var = new c61(wqbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new do2(2131232110, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) nd6.M0(2131752435, null));
            c61Var.i(spannableStringBuilder2, false, true);
        } else {
            c61Var.i(nd6.M0(2131752430, null), false, true);
        }
        j2.addView(c61Var, dve.o(-1, 48));
        n86 n86Var = new n86(context, wqbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = nd6.a0(null, null, 2131752433, nec.r(Y1));
        } else {
            G3 = nd6.G((int) j3, "ChannelAffiliateProgramLinkOpened", nec.r(Y1));
        }
        n86Var.setText(G3);
        n86Var.setGravity(17);
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.B6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        j2.addView(n86Var, dve.t(-1, -2, 49, 14, 12, 14, 2));
        my0 my0Var2 = my0Var;
        my0Var2.O = j2;
        rb7 rb7Var = new rb7(connectedbotstarref, my0Var2, wqbVar, Y1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new l81(rb7Var, (byte) 7));
        }
        fh1 fh1Var = new fh1(connectedbotstarref, i, my0Var2, context, j, wqbVar, rb7Var);
        my0 my0Var3 = my0Var2;
        c61Var.setOnClickListener(fh1Var);
        my0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            ku0.g(i).n();
            ku0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            fh1 fh1Var2 = new fh1(i, my0Var3, wqbVar, linearLayout5, j, context, connectedbotstarref);
            my0Var3 = my0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(fh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new tc1(my0Var3, connectedbotstarref2, (byte) 1));
        my0Var3.L(brb.h5);
        e S = LaunchActivity.S();
        if (!hm.O1() && S != null && !hm.s1(S)) {
            my0Var3.Y(S);
        }
        my0Var3.show();
        return my0Var3;
    }

    public final void D0(java.util.ArrayList r18, defpackage.ncc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh1.D0(java.util.ArrayList, ncc):void");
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

    public final void F0(TLObject tLObject, ie ieVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            ku0 g = ku0.g(this.currentAccount);
            long j = this.S;
            hu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ye7.t1(i).k4(connectedstarrefbots.users, false);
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
            op7.f(i).k(op7.N3, Long.valueOf(d.b));
            d.a();
            iu0 e = ku0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        ieVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ie ieVar = new ie(3, null, getParentActivity());
        ieVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ye7.t1(this.currentAccount).k1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new qm(this, ieVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = nd6.M0(2131748729, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0(null, null, 2131748728, nec.r(user)));
        alertDialog$Builder.j(nd6.M0(2131748727, null), new h11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(connectedbotstarref.bot_id));
                bw5 I = bw5.I(this, view);
                I.k(2131232078, nd6.M0(2131746403, null), new z31(this, Y1, (byte) 21), Y1.bot_has_main_app);
                I.k(2131232078, nd6.M0(2131752861, null), new z31(this, connectedbotstarref, (byte) 22), !Y1.bot_has_main_app);
                I.b(2131232210, nd6.M0(2131751695, null), new tv0(this, connectedbotstarref, Y1, (byte) 17), false);
                I.l(2131232201, new rb7(this, context, Y1, connectedbotstarref, (byte) 23), nd6.M0(2131748727, null), !connectedbotstarref.revoked, true);
                I.W(5);
                I.a0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = hm.L(238.0f);
        w72 w72Var = new w72(context, (byte) 4);
        this.V = w72Var;
        asb.h(brb.i5, null, w72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        ku4Var.setImportantForAccessibility(4);
        au4 au4Var = this.U.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, dve.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(nd6.M0(2131752415, null), hm.S2(nd6.M0(2131752416, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new h11(this, context, (byte) 8));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = op7.N3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                wb wbVar2 = this.W;
                if (wbVar2 != null) {
                    wbVar2.O(true);
                }
                ku0.g(this.currentAccount).d(j).a();
            }
        } else if (i == op7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
            wbVar.O(true);
        }
    }

    @Override
    public final aa9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override
    public final zxa m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.N3);
        op7.f(this.currentAccount).b(this, op7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.N3);
        op7.f(this.currentAccount).n(this, op7.M3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
