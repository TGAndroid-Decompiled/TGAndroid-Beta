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
import org.telegram.tlgen.TLMethod_payments_editConnectedStarRefBot;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rj1 extends hd5 implements f38 {
    public final long V;
    public FrameLayout W;
    public q25 X;
    public na2 Y;
    public zb Z;

    public rj1(long j) {
        this.V = j;
        this.Q = true;
        this.P = cn.M(60.0f);
    }

    public static int I0(rj1 rj1Var) {
        return rj1Var.currentAccount;
    }

    public static int J0(rj1 rj1Var) {
        return rj1Var.currentAccount;
    }

    public static h8c K0(rj1 rj1Var) {
        return rj1Var.resourceProvider;
    }

    public static void R0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.h8c r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj1.R0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, h8c, boolean):void");
    }

    public static i01 S0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, h8c h8cVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        i01 i01Var;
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
        i01 h = dg9.h(1, h8cVar, context, false);
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = cn.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = l8c.fk;
        } else {
            i2 = l8c.xi;
        }
        Drawable I = l8c.I(M, l8c.u0(i2, h8cVar));
        if (connectedbotstarref.revoked) {
            i3 = l8c.fk;
        } else {
            i3 = l8c.xi;
        }
        j9c M2 = n9c.M(i3);
        view.setBackground(I);
        n9c.j(view, I, M2, null, h8cVar);
        frameLayout.addView(view, mgf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (connectedbotstarref.revoked) {
            i4 = 2131232221;
        } else {
            i4 = 2131232215;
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
        frameLayout.addView(imageView, mgf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = cn.M(50.0f);
            int i10 = l8c.b5;
            Drawable Z = l8c.Z(M3, l8c.u0(i10, h8cVar));
            j9c M4 = n9c.M(i10);
            frameLayout2.setBackground(Z);
            n9c.j(frameLayout2, Z, M4, null, h8cVar);
            frameLayout.addView(frameLayout2, mgf.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 12.0f);
            int M5 = cn.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = l8c.fk;
            } else {
                i8 = l8c.dk;
            }
            Drawable Z2 = l8c.Z(M5, l8c.u0(i8, h8cVar));
            if (connectedbotstarref.revoked) {
                i9 = l8c.fk;
            } else {
                i9 = l8c.dk;
            }
            j9c M6 = n9c.M(i9);
            textView.setBackground(Z2);
            n9c.j(textView, Z2, M6, null, h8cVar);
            textView.setTextColor(-1);
            textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            pr2 pr2Var = new pr2(2131231984, 0);
            pr2Var.L = 0.937f;
            pr2Var.M = 0.937f;
            pr2Var.r = -cn.M(1.33f);
            pr2Var.s = cn.M(1.0f);
            pr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, mgf.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, mgf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = l8c.A6;
        n9c.X(textView2, i11, h8cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(xo6.M0(2131752419, null));
        textView2.setTypeface(cn.o());
        j2.addView(textView2, mgf.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = cn.M(28.0f);
        int i12 = l8c.U6;
        ShapeDrawable Z3 = l8c.Z(M7, l8c.u0(i12, h8cVar));
        j9c M8 = n9c.M(i12);
        linearLayout3.setBackground(Z3);
        n9c.j(linearLayout3, Z3, M8, null, h8cVar);
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(14.0f));
        le0 le0Var = new le0((h8c) null);
        linearLayout3.addView(yg0Var, mgf.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        n9c.X(textView3, i11, h8cVar);
        textView3.setText(km3.k(i, connectedbotstarref.bot_id));
        le0Var.q(a2);
        yg0Var.g(a2, le0Var);
        linearLayout3.addView(textView3, mgf.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = l8c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView2, i13, h8cVar, mode);
        imageView2.setImageResource(2131232728);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, mgf.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, mgf.t(-2, 28, 1, 4, 0, 4, 0));
        anf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        n9c.X(textView4, i11, h8cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(cn.W2(xo6.M0(2131752421, null)));
            i01Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String R0 = fc.R0(i15);
                String r = uwc.r(a2);
                int i16 = connectedbotstarref.duration_months;
                i01Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = xo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = xo6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = xo6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                dg9.r(null, null, 2131752422, objArr, textView4);
            } else {
                i01Var = h;
                i5 = i13;
                String R02 = fc.R0(i15);
                String r2 = uwc.r(a2);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = xo6.M0(2131752438, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = xo6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = xo6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dg9.r(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, mgf.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            n9c.X(textView5, i11, h8cVar);
            textView5.setTextSize(1, 14.0f);
            dg9.q(textView5, 17, null, 2131752423);
            j2.addView(textView5, mgf.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = l8c.Z(cn.M(28.0f), l8c.u0(i12, h8cVar));
            j9c M9 = n9c.M(i12);
            linearLayout4.setBackground(Z4);
            n9c.j(linearLayout4, Z4, M9, null, h8cVar);
            yg0 yg0Var2 = new yg0(context);
            yg0Var2.setRoundRadius(cn.M(14.0f));
            le0 le0Var2 = new le0((h8c) null);
            linearLayout4.addView(yg0Var2, mgf.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            n9c.X(textView6, i11, h8cVar);
            if (j >= 0) {
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(j));
                le0Var2.q(a22);
                yg0Var2.g(a22, le0Var2);
                textView6.setText(uwc.r(a22));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                le0Var2.p(N0);
                yg0Var2.g(N0, le0Var2);
                if (N0 == null) {
                    str2 = "";
                } else {
                    str2 = N0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, mgf.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            n9c.s(imageView3, i5, h8cVar, mode);
            imageView3.setImageResource(2131230877);
            linearLayout4.addView(imageView3, mgf.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, mgf.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        n9c.X(textView7, i11, h8cVar);
        int M10 = cn.M(8.0f);
        int i18 = i7;
        int u0 = l8c.u0(i18, h8cVar);
        int u02 = l8c.u0(i18, h8cVar);
        int i19 = l8c.c6;
        int s = l8c.s(u02, l8c.u0(i19, h8cVar));
        l4a h0 = l8c.h0(M10, M10, M10, M10, u0, s, s);
        j9c M11 = n9c.M(i18);
        j9c p = n9c.p(i18, i19);
        textView7.setBackground(h0);
        n9c.j(textView7, h0, M11, p, h8cVar);
        textView7.setPadding(cn.M(16.0f), cn.M(14.66f), cn.M(16.0f), cn.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, mgf.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        f81 f81Var = new f81(h8cVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new pr2(2131232119, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131752429, null));
            f81Var.i(spannableStringBuilder2, false, true);
        } else {
            f81Var.i(xo6.M0(2131752424, null), false, true);
        }
        j2.addView(f81Var, mgf.o(-1, 48));
        vj6 vj6Var = new vj6(context, h8cVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = xo6.a0(null, null, 2131752427, uwc.r(a2));
        } else {
            G3 = xo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", uwc.r(a2));
        }
        vj6Var.setText(G3);
        vj6Var.setGravity(17);
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.v6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        j2.addView(vj6Var, mgf.t(-1, -2, 49, 14, 12, 14, 2));
        i01 i01Var2 = i01Var;
        i01Var2.Q = j2;
        om7 om7Var = new om7(connectedbotstarref, i01Var2, h8cVar, a2, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new z91(om7Var, (byte) 8));
        }
        jj1 jj1Var = new jj1(connectedbotstarref, i, i01Var2, context, j, h8cVar, om7Var);
        i01 i01Var3 = i01Var2;
        f81Var.setOnClickListener(jj1Var);
        i01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            gw0.g(i).n();
            gw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            jj1 jj1Var2 = new jj1(i, i01Var3, h8cVar, linearLayout5, j, context, connectedbotstarref);
            i01Var3 = i01Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(jj1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new ve1(i01Var3, connectedbotstarref2, (byte) 1));
        i01Var3.H(l8c.b5);
        e T = LaunchActivity.T();
        if (!cn.S1() && T != null && !cn.w1(T)) {
            i01Var3.U(T);
        }
        i01Var3.show();
        return i01Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.suc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj1.L0(java.util.ArrayList, suc):void");
    }

    public final void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                R0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                S0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, ef efVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            gw0 g = gw0.g(this.currentAccount);
            long j = this.V;
            dw0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            pq7.v1(i).o4(connectedstarrefbots.users, false);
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
            j38.f(i).k(j38.S3, Long.valueOf(d.b));
            d.a();
            ew0 e = gw0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        efVar.dismiss();
    }

    public final void O0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ef efVar = new ef(3, null, getParentActivity());
        efVar.r(200L);
        TLMethod_payments_editConnectedStarRefBot tLMethod_payments_editConnectedStarRefBot = new TLMethod_payments_editConnectedStarRefBot();
        tLMethod_payments_editConnectedStarRefBot.link = connectedbotstarref.url;
        tLMethod_payments_editConnectedStarRefBot.peer = pq7.v1(this.currentAccount).m1(this.V);
        tLMethod_payments_editConnectedStarRefBot.revoked = true;
        getConnectionsManager().sendRequest(tLMethod_payments_editConnectedStarRefBot, new ln(this, efVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = xo6.M0(2131748643, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.a0(null, null, 2131748642, uwc.r(user)));
        alertDialog$Builder.j(xo6.M0(2131748641, null), new g31(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(connectedbotstarref.bot_id));
                g76 K = g76.K(this, view);
                K.l(2131232087, xo6.M0(2131746269, null), new h31(this, a2, (byte) 23), a2.bot_has_main_app);
                K.l(2131232087, xo6.M0(2131752855, null), new h31(this, connectedbotstarref, (byte) 24), !a2.bot_has_main_app);
                K.b(2131232219, xo6.M0(2131751685, null), new ky0(this, connectedbotstarref, a2, (byte) 16), false);
                K.m(2131232210, new om7(this, context, a2, connectedbotstarref, (byte) 23), xo6.M0(2131748641, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.K = false;
        this.I = cn.M(238.0f);
        na2 na2Var = new na2(context, (byte) 4);
        this.Y = na2Var;
        n9c.h(l8c.c5, null, na2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        q25 q25Var = new q25(context, 1, 3);
        this.X = q25Var;
        q25Var.setImportantForAccessibility(4);
        g25 g25Var = this.X.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, mgf.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(xo6.M0(2131752409, null), cn.W2(xo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new g31(this, context, (byte) 8));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = j38.S3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.Z;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                gw0.g(this.currentAccount).d(j).a();
            }
        } else if (i == j38.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.S3);
        j38.f(this.currentAccount).b(this, j38.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.S3);
        j38.f(this.currentAccount).n(this, j38.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        q25 q25Var = this.X;
        if (q25Var != null) {
            q25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        q25 q25Var = this.X;
        if (q25Var != null) {
            q25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final zo9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override
    public final teb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
