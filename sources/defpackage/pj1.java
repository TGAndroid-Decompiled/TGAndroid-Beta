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
public final class pj1 extends ed5 implements r28 {
    public final long V;
    public FrameLayout W;
    public o25 X;
    public la2 Y;
    public zb Z;

    public pj1(long j) {
        this.V = j;
        this.Q = true;
        this.P = cn.M(60.0f);
    }

    public static int I0(pj1 pj1Var) {
        return pj1Var.currentAccount;
    }

    public static int J0(pj1 pj1Var) {
        return pj1Var.currentAccount;
    }

    public static z6c K0(pj1 pj1Var) {
        return pj1Var.resourceProvider;
    }

    public static void R0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.z6c r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj1.R0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, z6c, boolean):void");
    }

    public static h01 S0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, z6c z6cVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        h01 h01Var;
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
        h01 h = hd9.h(1, z6cVar, context, false);
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = cn.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = d7c.fk;
        } else {
            i2 = d7c.xi;
        }
        Drawable I = d7c.I(M, d7c.u0(i2, z6cVar));
        if (connectedbotstarref.revoked) {
            i3 = d7c.fk;
        } else {
            i3 = d7c.xi;
        }
        b8c M2 = f8c.M(i3);
        view.setBackground(I);
        f8c.j(view, I, M2, null, z6cVar);
        frameLayout.addView(view, eff.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, eff.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = cn.M(50.0f);
            int i10 = d7c.b5;
            Drawable Z = d7c.Z(M3, d7c.u0(i10, z6cVar));
            b8c M4 = f8c.M(i10);
            frameLayout2.setBackground(Z);
            f8c.j(frameLayout2, Z, M4, null, z6cVar);
            frameLayout.addView(frameLayout2, eff.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 12.0f);
            int M5 = cn.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = d7c.fk;
            } else {
                i8 = d7c.dk;
            }
            Drawable Z2 = d7c.Z(M5, d7c.u0(i8, z6cVar));
            if (connectedbotstarref.revoked) {
                i9 = d7c.fk;
            } else {
                i9 = d7c.dk;
            }
            b8c M6 = f8c.M(i9);
            textView.setBackground(Z2);
            f8c.j(textView, Z2, M6, null, z6cVar);
            textView.setTextColor(-1);
            textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            nr2 nr2Var = new nr2(2131231984, 0);
            nr2Var.L = 0.937f;
            nr2Var.M = 0.937f;
            nr2Var.r = -cn.M(1.33f);
            nr2Var.s = cn.M(1.0f);
            nr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, eff.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, eff.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = d7c.A6;
        f8c.X(textView2, i11, z6cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131752419, null));
        textView2.setTypeface(cn.o());
        j2.addView(textView2, eff.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = cn.M(28.0f);
        int i12 = d7c.U6;
        ShapeDrawable Z3 = d7c.Z(M7, d7c.u0(i12, z6cVar));
        b8c M8 = f8c.M(i12);
        linearLayout3.setBackground(Z3);
        f8c.j(linearLayout3, Z3, M8, null, z6cVar);
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(14.0f));
        le0 le0Var = new le0((z6c) null);
        linearLayout3.addView(yg0Var, eff.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        f8c.X(textView3, i11, z6cVar);
        textView3.setText(im3.k(i, connectedbotstarref.bot_id));
        le0Var.q(b2);
        yg0Var.g(b2, le0Var);
        linearLayout3.addView(textView3, eff.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = d7c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView2, i13, z6cVar, mode);
        imageView2.setImageResource(2131232728);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, eff.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, eff.t(-2, 28, 1, 4, 0, 4, 0));
        slf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        f8c.X(textView4, i11, z6cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(cn.W2(uo6.M0(2131752421, null)));
            h01Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String R0 = fc.R0(i15);
                String r = lvc.r(b2);
                int i16 = connectedbotstarref.duration_months;
                h01Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = uo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = uo6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = uo6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                hd9.q(null, null, 2131752422, objArr, textView4);
            } else {
                h01Var = h;
                i5 = i13;
                String R02 = fc.R0(i15);
                String r2 = lvc.r(b2);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = uo6.M0(2131752438, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = uo6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = uo6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                hd9.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, eff.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            f8c.X(textView5, i11, z6cVar);
            textView5.setTextSize(1, 14.0f);
            hd9.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, eff.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = d7c.Z(cn.M(28.0f), d7c.u0(i12, z6cVar));
            b8c M9 = f8c.M(i12);
            linearLayout4.setBackground(Z4);
            f8c.j(linearLayout4, Z4, M9, null, z6cVar);
            yg0 yg0Var2 = new yg0(context);
            yg0Var2.setRoundRadius(cn.M(14.0f));
            le0 le0Var2 = new le0((z6c) null);
            linearLayout4.addView(yg0Var2, eff.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            f8c.X(textView6, i11, z6cVar);
            if (j >= 0) {
                TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(j));
                le0Var2.q(b22);
                yg0Var2.g(b22, le0Var2);
                textView6.setText(lvc.r(b22));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                le0Var2.p(O0);
                yg0Var2.g(O0, le0Var2);
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, eff.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            f8c.s(imageView3, i5, z6cVar, mode);
            imageView3.setImageResource(2131230877);
            linearLayout4.addView(imageView3, eff.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, eff.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        f8c.X(textView7, i11, z6cVar);
        int M10 = cn.M(8.0f);
        int i18 = i7;
        int u0 = d7c.u0(i18, z6cVar);
        int u02 = d7c.u0(i18, z6cVar);
        int i19 = d7c.c6;
        int s = d7c.s(u02, d7c.u0(i19, z6cVar));
        k3a h0 = d7c.h0(M10, M10, M10, M10, u0, s, s);
        b8c M11 = f8c.M(i18);
        b8c p = f8c.p(i18, i19);
        textView7.setBackground(h0);
        f8c.j(textView7, h0, M11, p, z6cVar);
        textView7.setPadding(cn.M(16.0f), cn.M(14.66f), cn.M(16.0f), cn.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, eff.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        d81 d81Var = new d81(z6cVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new nr2(2131232119, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) uo6.M0(2131752429, null));
            d81Var.i(spannableStringBuilder2, false, true);
        } else {
            d81Var.i(uo6.M0(2131752424, null), false, true);
        }
        j2.addView(d81Var, eff.o(-1, 48));
        tj6 tj6Var = new tj6(context, z6cVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = uo6.a0(null, null, 2131752427, lvc.r(b2));
        } else {
            G3 = uo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", lvc.r(b2));
        }
        tj6Var.setText(G3);
        tj6Var.setGravity(17);
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.v6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        j2.addView(tj6Var, eff.t(-1, -2, 49, 14, 12, 14, 2));
        h01 h01Var2 = h01Var;
        h01Var2.Q = j2;
        xl7 xl7Var = new xl7(connectedbotstarref, h01Var2, z6cVar, b2, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new x91(xl7Var, (byte) 8));
        }
        hj1 hj1Var = new hj1(connectedbotstarref, i, h01Var2, context, j, z6cVar, xl7Var);
        h01 h01Var3 = h01Var2;
        d81Var.setOnClickListener(hj1Var);
        h01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            fw0.g(i).n();
            fw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            hj1 hj1Var2 = new hj1(i, h01Var3, z6cVar, linearLayout5, j, context, connectedbotstarref);
            h01Var3 = h01Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hj1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new te1(h01Var3, connectedbotstarref2, (byte) 1));
        h01Var3.H(d7c.b5);
        e T = LaunchActivity.T();
        if (!cn.S1() && T != null && !cn.w1(T)) {
            h01Var3.U(T);
        }
        h01Var3.show();
        return h01Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.jtc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj1.L0(java.util.ArrayList, jtc):void");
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
            fw0 g = fw0.g(this.currentAccount);
            long j = this.V;
            cw0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            cq7.w1(i).p4(connectedstarrefbots.users, false);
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
            v28.f(i).k(v28.S3, Long.valueOf(d.b));
            d.a();
            dw0 e = fw0.g(this.currentAccount).e(j);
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
        tLMethod_payments_editConnectedStarRefBot.peer = cq7.w1(this.currentAccount).n1(this.V);
        tLMethod_payments_editConnectedStarRefBot.revoked = true;
        getConnectionsManager().sendRequest(tLMethod_payments_editConnectedStarRefBot, new ln(this, efVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = uo6.M0(2131748646, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.a0(null, null, 2131748645, lvc.r(user)));
        alertDialog$Builder.j(uo6.M0(2131748644, null), new e31(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(connectedbotstarref.bot_id));
                d76 K = d76.K(this, view);
                K.l(2131232087, uo6.M0(2131746272, null), new f31(this, b2, (byte) 23), b2.bot_has_main_app);
                K.l(2131232087, uo6.M0(2131752855, null), new f31(this, connectedbotstarref, (byte) 24), !b2.bot_has_main_app);
                K.b(2131232219, uo6.M0(2131751685, null), new jy0(this, connectedbotstarref, b2, (byte) 16), false);
                K.m(2131232210, new xl7(this, context, b2, connectedbotstarref, (byte) 23), uo6.M0(2131748644, null), !connectedbotstarref.revoked, true);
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
        la2 la2Var = new la2(context, (byte) 4);
        this.Y = la2Var;
        f8c.h(d7c.c5, null, la2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        o25 o25Var = new o25(context, 1, 3);
        this.X = o25Var;
        o25Var.setImportantForAccessibility(4);
        e25 e25Var = this.X.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, eff.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(uo6.M0(2131752409, null), cn.W2(uo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new e31(this, context, (byte) 8));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.c.setItemAnimator(rh3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = v28.S3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.Z;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                fw0.g(this.currentAccount).d(j).a();
            }
        } else if (i == v28.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.S3);
        v28.f(this.currentAccount).b(this, v28.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.S3);
        v28.f(this.currentAccount).n(this, v28.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        o25 o25Var = this.X;
        if (o25Var != null) {
            o25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        o25 o25Var = this.X;
        if (o25Var != null) {
            o25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final zn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override
    public final udb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
