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
public final class pg1 extends e35 implements hq7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public a72 V;
    public wb W;

    public pg1(long j) {
        this.S = j;
        this.N = true;
        this.M = hl.M(60.0f);
    }

    public static int A0(pg1 pg1Var) {
        return pg1Var.currentAccount;
    }

    public static void I0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.trb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg1.I0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, trb, boolean):void");
    }

    public static nx0 J0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, trb trbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        nx0 nx0Var;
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
        nx0 h = jl9.h(1, trbVar, context, false);
        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i10 = jl9.i(context, 1);
        i10.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
        i10.setClipChildren(false);
        i10.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = hl.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = xrb.nk;
        } else {
            i2 = xrb.Fi;
        }
        Drawable K = xrb.K(M, xrb.v0(i2, trbVar));
        if (connectedbotstarref.revoked) {
            i3 = xrb.nk;
        } else {
            i3 = xrb.Fi;
        }
        rsb M2 = vsb.M(i3);
        view.setBackground(K);
        vsb.j(view, K, M2, null, trbVar);
        frameLayout.addView(view, rwe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, rwe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = hl.M(50.0f);
            int i11 = xrb.h5;
            Drawable b0 = xrb.b0(M3, xrb.v0(i11, trbVar));
            rsb M4 = vsb.M(i11);
            frameLayout2.setBackground(b0);
            vsb.j(frameLayout2, b0, M4, null, trbVar);
            frameLayout.addView(frameLayout2, rwe.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(hl.o());
            textView.setTextSize(1, 12.0f);
            int M5 = hl.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = xrb.nk;
            } else {
                i8 = xrb.lk;
            }
            Drawable b02 = xrb.b0(M5, xrb.v0(i8, trbVar));
            if (connectedbotstarref.revoked) {
                i9 = xrb.nk;
            } else {
                i9 = xrb.lk;
            }
            rsb M6 = vsb.M(i9);
            textView.setBackground(b02);
            vsb.j(textView, b02, M6, null, trbVar);
            textView.setTextColor(-1);
            textView.setPadding(hl.M(6.66f), 0, hl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            gn2 gn2Var = new gn2(2131231977, 0);
            gn2Var.I = 0.937f;
            gn2Var.J = 0.937f;
            gn2Var.r = -hl.M(1.33f);
            gn2Var.s = hl.M(1.0f);
            gn2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, rwe.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i10.addView(frameLayout, rwe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i12 = xrb.G6;
        vsb.X(textView2, i12, trbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131752449, null));
        textView2.setTypeface(hl.o());
        i10.addView(textView2, rwe.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = hl.M(28.0f);
        int i13 = xrb.a7;
        ShapeDrawable b03 = xrb.b0(M7, xrb.v0(i13, trbVar));
        rsb M8 = vsb.M(i13);
        linearLayout3.setBackground(b03);
        vsb.j(linearLayout3, b03, M8, null, trbVar);
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(14.0f));
        rb0 rb0Var = new rb0((trb) null);
        linearLayout3.addView(de0Var, rwe.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        vsb.X(textView3, i12, trbVar);
        textView3.setText(ig3.k(i, connectedbotstarref.bot_id));
        rb0Var.q(X1);
        de0Var.g(X1, rb0Var);
        linearLayout3.addView(textView3, rwe.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i14 = xrb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView2, i14, trbVar, mode);
        imageView2.setImageResource(2131232716);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, rwe.t(-2, -2, 16, 5, 0, 8, 0));
        i10.addView(linearLayout3, rwe.t(-2, 28, 1, 4, 0, 4, 0));
        c3f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        vsb.X(textView4, i12, trbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(hl.T2(xd6.M0(2131752451, null)));
            nx0Var = h;
            i5 = i14;
            linearLayout = linearLayout3;
        } else {
            int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i16 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i15 < 0) {
                String I0 = cc.I0(i16);
                String r = jfc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                nx0Var = h;
                i5 = i14;
                if (i17 <= 0) {
                    G2 = xd6.M0(2131752468, null);
                    c2 = 0;
                } else if (i17 >= 12 && i17 % 12 == 0) {
                    c2 = 0;
                    G2 = xd6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = xd6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = I0;
                objArr[1] = r;
                objArr[2] = G2;
                jl9.q(null, null, 2131752452, objArr, textView4);
            } else {
                nx0Var = h;
                i5 = i14;
                String I02 = cc.I0(i16);
                String r2 = jfc.r(X1);
                int i18 = connectedbotstarref.duration_months;
                if (i18 <= 0) {
                    G = xd6.M0(2131752468, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i18 >= 12 && i18 % 12 == 0) {
                        c = 0;
                        G = xd6.G(i18 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = xd6.G(i18, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = I02;
                objArr2[1] = r2;
                objArr2[2] = G;
                jl9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i10.addView(textView4, rwe.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            vsb.X(textView5, i12, trbVar);
            textView5.setTextSize(1, 14.0f);
            jl9.p(textView5, 17, null, 2131752453);
            i10.addView(textView5, rwe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = xrb.b0(hl.M(28.0f), xrb.v0(i13, trbVar));
            rsb M9 = vsb.M(i13);
            linearLayout4.setBackground(b04);
            vsb.j(linearLayout4, b04, M9, null, trbVar);
            de0 de0Var2 = new de0(context);
            de0Var2.setRoundRadius(hl.M(14.0f));
            rb0 rb0Var2 = new rb0((trb) null);
            linearLayout4.addView(de0Var2, rwe.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            vsb.X(textView6, i12, trbVar);
            if (j >= 0) {
                TLRPC.User X12 = ef7.s1(i).X1(Long.valueOf(j));
                rb0Var2.q(X12);
                de0Var2.g(X12, rb0Var2);
                textView6.setText(jfc.r(X12));
                i7 = i13;
            } else {
                i7 = i13;
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
                rb0Var2.p(M0);
                de0Var2.g(M0, rb0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, rwe.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            vsb.s(imageView3, i5, trbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, rwe.t(-2, -2, 16, 2, 0, 5, 0));
            i10.addView(linearLayout4, rwe.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i13;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        vsb.X(textView7, i12, trbVar);
        int M10 = hl.M(8.0f);
        int i19 = i7;
        int v0 = xrb.v0(i19, trbVar);
        int v02 = xrb.v0(i19, trbVar);
        int i20 = xrb.i6;
        int v = xrb.v(v02, xrb.v0(i20, trbVar));
        hf0 i0 = xrb.i0(M10, M10, M10, M10, v0, v, v);
        rsb M11 = vsb.M(i19);
        rsb p = vsb.p(i19, i20);
        textView7.setBackground(i0);
        vsb.j(textView7, i0, M11, p, trbVar);
        textView7.setPadding(hl.M(16.0f), hl.M(14.66f), hl.M(16.0f), hl.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        i10.addView(textView7, rwe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        d51 d51Var = new d51(trbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new gn2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xd6.M0(2131752459, null));
            d51Var.i(spannableStringBuilder2, false, true);
        } else {
            d51Var.i(xd6.M0(2131752454, null), false, true);
        }
        i10.addView(d51Var, rwe.o(-1, 48));
        v86 v86Var = new v86(context, trbVar);
        long j2 = connectedbotstarref.participants;
        if (j2 <= 0) {
            G3 = xd6.a0(null, null, 2131752457, jfc.r(X1));
        } else {
            G3 = xd6.G((int) j2, "ChannelAffiliateProgramLinkOpened", jfc.r(X1));
        }
        v86Var.setText(G3);
        v86Var.setGravity(17);
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.B6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        i10.addView(v86Var, rwe.t(-1, -2, 49, 14, 12, 14, 2));
        nx0 nx0Var2 = nx0Var;
        nx0Var2.O = i10;
        xb7 xb7Var = new xb7(connectedbotstarref, nx0Var2, trbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new t81(xb7Var, (byte) 6));
        }
        hg1 hg1Var = new hg1(connectedbotstarref, i, nx0Var2, context, j, trbVar, xb7Var);
        nx0 nx0Var3 = nx0Var2;
        d51Var.setOnClickListener(hg1Var);
        nx0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            kt0.g(i).n();
            kt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            hg1 hg1Var2 = new hg1(i, nx0Var3, trbVar, linearLayout5, j, context, connectedbotstarref);
            nx0Var3 = nx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new ub1(nx0Var3, connectedbotstarref2, (byte) 1));
        nx0Var3.L(xrb.h5);
        e S = LaunchActivity.S();
        if (!hl.P1() && S != null && !hl.t1(S)) {
            nx0Var3.Y(S);
        }
        nx0Var3.show();
        return nx0Var3;
    }

    public static int z0(pg1 pg1Var) {
        return pg1Var.currentAccount;
    }

    public final void C0(java.util.ArrayList r18, defpackage.jdc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg1.C0(java.util.ArrayList, jdc):void");
    }

    public final void D0(Context context, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                I0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                J0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void E0(TLObject tLObject, id idVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            kt0 g = kt0.g(this.currentAccount);
            long j = this.S;
            ht0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ef7.s1(i).j4(connectedstarrefbots.users, false);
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
            lq7.f(i).k(lq7.N3, Long.valueOf(d.b));
            d.a();
            it0 e = kt0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        idVar.dismiss();
    }

    public final void F0(TL_payments.connectedBotStarRef connectedbotstarref) {
        id idVar = new id(3, null, getParentActivity());
        idVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ef7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new ql(this, idVar, (byte) 10));
    }

    public final void G0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = xd6.M0(2131748753, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0(null, null, 2131748752, jfc.r(user)));
        alertDialog$Builder.j(xd6.M0(2131748751, null), new i01(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean H0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                jw5 K = jw5.K(this, view);
                K.l(2131232080, xd6.M0(2131746427, null), new a31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, xd6.M0(2131752885, null), new a31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, xd6.M0(2131751719, null), new tu0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new xb7(this, context, X1, connectedbotstarref, (byte) 23), xd6.M0(2131748751, null), !connectedbotstarref.revoked, true);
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
        this.F = hl.M(238.0f);
        a72 a72Var = new a72(context, (byte) 4);
        this.V = a72Var;
        vsb.h(xrb.i5, null, a72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        ku4Var.setImportantForAccessibility(4);
        au4 au4Var = this.U.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, rwe.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        i0(xd6.M0(2131752439, null), hl.T2(xd6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new i01(this, context, (byte) 8));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = lq7.N3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                wb wbVar2 = this.W;
                if (wbVar2 != null) {
                    wbVar2.O(true);
                }
                kt0.g(this.currentAccount).d(j).a();
            }
        } else if (i == lq7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
            wbVar.O(true);
        }
    }

    @Override
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override
    public final zya l0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.N3);
        lq7.f(this.currentAccount).b(this, lq7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.N3);
        lq7.f(this.currentAccount).n(this, lq7.M3);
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
