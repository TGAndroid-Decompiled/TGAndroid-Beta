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
public final class bh1 extends c45 implements jr7 {
    public final long S;
    public FrameLayout T;
    public hv4 U;
    public u72 V;
    public vb W;

    public bh1(long j) {
        this.S = j;
        this.N = true;
        this.M = gl.M(60.0f);
    }

    public static int A0(bh1 bh1Var) {
        return bh1Var.currentAccount;
    }

    public static void I0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.ysb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.I0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, ysb, boolean):void");
    }

    public static yx0 J0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, ysb ysbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        yx0 yx0Var;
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
        yx0 h = mm9.h(1, ysbVar, context, false);
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i10 = mm9.i(context, 1);
        i10.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i10.setClipChildren(false);
        i10.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = gl.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = ctb.nk;
        } else {
            i2 = ctb.Fi;
        }
        Drawable K = ctb.K(M, ctb.v0(i2, ysbVar));
        if (connectedbotstarref.revoked) {
            i3 = ctb.nk;
        } else {
            i3 = ctb.Fi;
        }
        wtb M2 = aub.M(i3);
        view.setBackground(K);
        aub.j(view, K, M2, null, ysbVar);
        frameLayout.addView(view, uxe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, uxe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = gl.M(50.0f);
            int i11 = ctb.h5;
            Drawable b0 = ctb.b0(M3, ctb.v0(i11, ysbVar));
            wtb M4 = aub.M(i11);
            frameLayout2.setBackground(b0);
            aub.j(frameLayout2, b0, M4, null, ysbVar);
            frameLayout.addView(frameLayout2, uxe.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 12.0f);
            int M5 = gl.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = ctb.nk;
            } else {
                i8 = ctb.lk;
            }
            Drawable b02 = ctb.b0(M5, ctb.v0(i8, ysbVar));
            if (connectedbotstarref.revoked) {
                i9 = ctb.nk;
            } else {
                i9 = ctb.lk;
            }
            wtb M6 = aub.M(i9);
            textView.setBackground(b02);
            aub.j(textView, b02, M6, null, ysbVar);
            textView.setTextColor(-1);
            textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            zn2 zn2Var = new zn2(2131231977, 0);
            zn2Var.I = 0.937f;
            zn2Var.J = 0.937f;
            zn2Var.r = -gl.M(1.33f);
            zn2Var.s = gl.M(1.0f);
            zn2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, uxe.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i10.addView(frameLayout, uxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i12 = ctb.G6;
        aub.X(textView2, i12, ysbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(ve6.M0(2131752449, null));
        textView2.setTypeface(gl.o());
        i10.addView(textView2, uxe.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = gl.M(28.0f);
        int i13 = ctb.a7;
        ShapeDrawable b03 = ctb.b0(M7, ctb.v0(i13, ysbVar));
        wtb M8 = aub.M(i13);
        linearLayout3.setBackground(b03);
        aub.j(linearLayout3, b03, M8, null, ysbVar);
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(14.0f));
        bc0 bc0Var = new bc0((ysb) null);
        linearLayout3.addView(ne0Var, uxe.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        aub.X(textView3, i12, ysbVar);
        textView3.setText(bh3.k(i, connectedbotstarref.bot_id));
        bc0Var.q(X1);
        ne0Var.g(X1, bc0Var);
        linearLayout3.addView(textView3, uxe.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i14 = ctb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView2, i14, ysbVar, mode);
        imageView2.setImageResource(2131232716);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, uxe.t(-2, -2, 16, 5, 0, 8, 0));
        i10.addView(linearLayout3, uxe.t(-2, 28, 1, 4, 0, 4, 0));
        f4f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        aub.X(textView4, i12, ysbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(gl.T2(ve6.M0(2131752451, null)));
            yx0Var = h;
            i5 = i14;
            linearLayout = linearLayout3;
        } else {
            int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i16 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i15 < 0) {
                String I0 = bc.I0(i16);
                String r = ogc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                yx0Var = h;
                i5 = i14;
                if (i17 <= 0) {
                    G2 = ve6.M0(2131752468, null);
                    c2 = 0;
                } else if (i17 >= 12 && i17 % 12 == 0) {
                    c2 = 0;
                    G2 = ve6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = ve6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = I0;
                objArr[1] = r;
                objArr[2] = G2;
                mm9.q(null, null, 2131752452, objArr, textView4);
            } else {
                yx0Var = h;
                i5 = i14;
                String I02 = bc.I0(i16);
                String r2 = ogc.r(X1);
                int i18 = connectedbotstarref.duration_months;
                if (i18 <= 0) {
                    G = ve6.M0(2131752468, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i18 >= 12 && i18 % 12 == 0) {
                        c = 0;
                        G = ve6.G(i18 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = ve6.G(i18, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = I02;
                objArr2[1] = r2;
                objArr2[2] = G;
                mm9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i10.addView(textView4, uxe.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            aub.X(textView5, i12, ysbVar);
            textView5.setTextSize(1, 14.0f);
            mm9.p(textView5, 17, null, 2131752453);
            i10.addView(textView5, uxe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = ctb.b0(gl.M(28.0f), ctb.v0(i13, ysbVar));
            wtb M9 = aub.M(i13);
            linearLayout4.setBackground(b04);
            aub.j(linearLayout4, b04, M9, null, ysbVar);
            ne0 ne0Var2 = new ne0(context);
            ne0Var2.setRoundRadius(gl.M(14.0f));
            bc0 bc0Var2 = new bc0((ysb) null);
            linearLayout4.addView(ne0Var2, uxe.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            aub.X(textView6, i12, ysbVar);
            if (j >= 0) {
                TLRPC.User X12 = fg7.s1(i).X1(Long.valueOf(j));
                bc0Var2.q(X12);
                ne0Var2.g(X12, bc0Var2);
                textView6.setText(ogc.r(X12));
                i7 = i13;
            } else {
                i7 = i13;
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                bc0Var2.p(M0);
                ne0Var2.g(M0, bc0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, uxe.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            aub.s(imageView3, i5, ysbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, uxe.t(-2, -2, 16, 2, 0, 5, 0));
            i10.addView(linearLayout4, uxe.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i13;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        aub.X(textView7, i12, ysbVar);
        int M10 = gl.M(8.0f);
        int i19 = i7;
        int v0 = ctb.v0(i19, ysbVar);
        int v02 = ctb.v0(i19, ysbVar);
        int i20 = ctb.i6;
        int v = ctb.v(v02, ctb.v0(i20, ysbVar));
        rf0 i0 = ctb.i0(M10, M10, M10, M10, v0, v, v);
        wtb M11 = aub.M(i19);
        wtb p = aub.p(i19, i20);
        textView7.setBackground(i0);
        aub.j(textView7, i0, M11, p, ysbVar);
        textView7.setPadding(gl.M(16.0f), gl.M(14.66f), gl.M(16.0f), gl.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        i10.addView(textView7, uxe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        o51 o51Var = new o51(ysbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new zn2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ve6.M0(2131752459, null));
            o51Var.i(spannableStringBuilder2, false, true);
        } else {
            o51Var.i(ve6.M0(2131752454, null), false, true);
        }
        i10.addView(o51Var, uxe.o(-1, 48));
        t96 t96Var = new t96(context, ysbVar);
        long j2 = connectedbotstarref.participants;
        if (j2 <= 0) {
            G3 = ve6.a0(null, null, 2131752457, ogc.r(X1));
        } else {
            G3 = ve6.G((int) j2, "ChannelAffiliateProgramLinkOpened", ogc.r(X1));
        }
        t96Var.setText(G3);
        t96Var.setGravity(17);
        t96Var.setTextSize(1, 12.0f);
        aub.X(t96Var, ctb.B6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        i10.addView(t96Var, uxe.t(-1, -2, 49, 14, 12, 14, 2));
        yx0 yx0Var2 = yx0Var;
        yx0Var2.N = i10;
        yc7 yc7Var = new yc7(connectedbotstarref, yx0Var2, ysbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new f91(yc7Var, (byte) 6));
        }
        tg1 tg1Var = new tg1(connectedbotstarref, i, yx0Var2, context, j, ysbVar, yc7Var);
        yx0 yx0Var3 = yx0Var2;
        o51Var.setOnClickListener(tg1Var);
        yx0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            wt0.g(i).n();
            wt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            tg1 tg1Var2 = new tg1(i, yx0Var3, ysbVar, linearLayout5, j, context, connectedbotstarref);
            yx0Var3 = yx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(tg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new fc1(yx0Var3, connectedbotstarref2, (byte) 1));
        yx0Var3.I(ctb.h5);
        e S = LaunchActivity.S();
        if (!gl.P1() && S != null && !gl.t1(S)) {
            yx0Var3.U(S);
        }
        yx0Var3.show();
        return yx0Var3;
    }

    public static int z0(bh1 bh1Var) {
        return bh1Var.currentAccount;
    }

    public final void C0(java.util.ArrayList r18, defpackage.oec r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.C0(java.util.ArrayList, oec):void");
    }

    public final void D0(Context context, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                I0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                J0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void E0(TLObject tLObject, hd hdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            wt0 g = wt0.g(this.currentAccount);
            long j = this.S;
            tt0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            fg7.s1(i).j4(connectedstarrefbots.users, false);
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
            nr7.f(i).k(nr7.N3, Long.valueOf(d.b));
            d.a();
            ut0 e = wt0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        hdVar.dismiss();
    }

    public final void F0(TL_payments.connectedBotStarRef connectedbotstarref) {
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = fg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new pl(this, hdVar, (byte) 10));
    }

    public final void G0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = ve6.M0(2131748753, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ve6.a0(null, null, 2131748752, ogc.r(user)));
        alertDialog$Builder.j(ve6.M0(2131748751, null), new t01(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean H0(Context context, View view, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                ix5 K = ix5.K(this, view);
                K.l(2131232080, ve6.M0(2131746427, null), new l31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, ve6.M0(2131752885, null), new l31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, ve6.M0(2131751719, null), new fv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new yc7(this, context, X1, connectedbotstarref, (byte) 23), ve6.M0(2131748751, null), !connectedbotstarref.revoked, true);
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
        this.F = gl.M(238.0f);
        u72 u72Var = new u72(context, (byte) 4);
        this.V = u72Var;
        aub.h(ctb.i5, null, u72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        hv4 hv4Var = new hv4(context, 1, 3);
        this.U = hv4Var;
        hv4Var.setImportantForAccessibility(4);
        xu4 xu4Var = this.U.b;
        xu4Var.z = ctb.Wk;
        xu4Var.A = ctb.Xk;
        xu4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, uxe.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        i0(ve6.M0(2131752439, null), gl.T2(ve6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new t01(this, context, (byte) 8));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vb vbVar;
        int i3 = nr7.N3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                vb vbVar2 = this.W;
                if (vbVar2 != null) {
                    vbVar2.O(true);
                }
                wt0.g(this.currentAccount).d(j).a();
            }
        } else if (i == nr7.M3 && ((Long) objArr[0]).longValue() == j && (vbVar = this.W) != null) {
            vbVar.O(true);
        }
    }

    @Override
    public final bc9 j0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = vbVar;
        return vbVar;
    }

    @Override
    public final d0b l0() {
        ub ubVar = new ub(getParentActivity(), (byte) 1);
        ubVar.c();
        return ubVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.N3);
        nr7.f(this.currentAccount).b(this, nr7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.N3);
        nr7.f(this.currentAccount).n(this, nr7.M3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        hv4 hv4Var = this.U;
        if (hv4Var != null) {
            hv4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hv4 hv4Var = this.U;
        if (hv4Var != null) {
            hv4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
