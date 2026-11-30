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
public final class pg1 extends j25 implements ap7 {
    public final long S;
    public FrameLayout T;
    public fu4 U;
    public z62 V;
    public vb W;

    public pg1(long j) {
        this.S = j;
        this.N = true;
        this.M = gl.M(60.0f);
    }

    public static int A0(pg1 pg1Var) {
        return pg1Var.currentAccount;
    }

    public static void I0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.kqb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg1.I0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, kqb, boolean):void");
    }

    public static nx0 J0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, kqb kqbVar) {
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
        nx0 h = ck9.h(1, kqbVar, context, false);
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = gl.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = pqb.nk;
        } else {
            i2 = pqb.Fi;
        }
        Drawable K = pqb.K(M, pqb.v0(i2, kqbVar));
        if (connectedbotstarref.revoked) {
            i3 = pqb.nk;
        } else {
            i3 = pqb.Fi;
        }
        jrb M2 = nrb.M(i3);
        view.setBackground(K);
        nrb.j(view, K, M2, null, kqbVar);
        frameLayout.addView(view, que.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, que.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = gl.M(50.0f);
            int i10 = pqb.h5;
            Drawable b0 = pqb.b0(M3, pqb.v0(i10, kqbVar));
            jrb M4 = nrb.M(i10);
            frameLayout2.setBackground(b0);
            nrb.j(frameLayout2, b0, M4, null, kqbVar);
            frameLayout.addView(frameLayout2, que.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 12.0f);
            int M5 = gl.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = pqb.nk;
            } else {
                i8 = pqb.lk;
            }
            Drawable b02 = pqb.b0(M5, pqb.v0(i8, kqbVar));
            if (connectedbotstarref.revoked) {
                i9 = pqb.nk;
            } else {
                i9 = pqb.lk;
            }
            jrb M6 = nrb.M(i9);
            textView.setBackground(b02);
            nrb.j(textView, b02, M6, null, kqbVar);
            textView.setTextColor(-1);
            textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            fn2 fn2Var = new fn2(2131231977, 0);
            fn2Var.I = 0.937f;
            fn2Var.J = 0.937f;
            fn2Var.r = -gl.M(1.33f);
            fn2Var.s = gl.M(1.0f);
            fn2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, que.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, que.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = pqb.G6;
        nrb.X(textView2, i11, kqbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131752449, null));
        textView2.setTypeface(gl.o());
        j2.addView(textView2, que.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = gl.M(28.0f);
        int i12 = pqb.a7;
        ShapeDrawable b03 = pqb.b0(M7, pqb.v0(i12, kqbVar));
        jrb M8 = nrb.M(i12);
        linearLayout3.setBackground(b03);
        nrb.j(linearLayout3, b03, M8, null, kqbVar);
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(14.0f));
        rb0 rb0Var = new rb0((kqb) null);
        linearLayout3.addView(de0Var, que.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        nrb.X(textView3, i11, kqbVar);
        textView3.setText(fg3.k(i, connectedbotstarref.bot_id));
        rb0Var.q(X1);
        de0Var.g(X1, rb0Var);
        linearLayout3.addView(textView3, que.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = pqb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView2, i13, kqbVar, mode);
        imageView2.setImageResource(2131232716);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, que.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, que.t(-2, 28, 1, 4, 0, 4, 0));
        g1f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        nrb.X(textView4, i11, kqbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(gl.T2(sc6.M0(2131752451, null)));
            nx0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String I0 = bc.I0(i15);
                String r = cec.r(X1);
                int i16 = connectedbotstarref.duration_months;
                nx0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = sc6.M0(2131752468, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = sc6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = sc6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = I0;
                objArr[1] = r;
                objArr[2] = G2;
                ck9.r(null, null, 2131752452, objArr, textView4);
            } else {
                nx0Var = h;
                i5 = i13;
                String I02 = bc.I0(i15);
                String r2 = cec.r(X1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = sc6.M0(2131752468, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = sc6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = sc6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = I02;
                objArr2[1] = r2;
                objArr2[2] = G;
                ck9.r(null, null, 2131752450, objArr2, textView4);
            }
        }
        j2.addView(textView4, que.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            nrb.X(textView5, i11, kqbVar);
            textView5.setTextSize(1, 14.0f);
            ck9.q(textView5, 17, null, 2131752453);
            j2.addView(textView5, que.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = pqb.b0(gl.M(28.0f), pqb.v0(i12, kqbVar));
            jrb M9 = nrb.M(i12);
            linearLayout4.setBackground(b04);
            nrb.j(linearLayout4, b04, M9, null, kqbVar);
            de0 de0Var2 = new de0(context);
            de0Var2.setRoundRadius(gl.M(14.0f));
            rb0 rb0Var2 = new rb0((kqb) null);
            linearLayout4.addView(de0Var2, que.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            nrb.X(textView6, i11, kqbVar);
            if (j >= 0) {
                TLRPC.User X12 = ce7.s1(i).X1(Long.valueOf(j));
                rb0Var2.q(X12);
                de0Var2.g(X12, rb0Var2);
                textView6.setText(cec.r(X12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
                rb0Var2.p(M0);
                de0Var2.g(M0, rb0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, que.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            nrb.s(imageView3, i5, kqbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, que.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, que.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        nrb.X(textView7, i11, kqbVar);
        int M10 = gl.M(8.0f);
        int i18 = i7;
        int v0 = pqb.v0(i18, kqbVar);
        int v02 = pqb.v0(i18, kqbVar);
        int i19 = pqb.i6;
        int v = pqb.v(v02, pqb.v0(i19, kqbVar));
        hf0 i0 = pqb.i0(M10, M10, M10, M10, v0, v, v);
        jrb M11 = nrb.M(i18);
        jrb p = nrb.p(i18, i19);
        textView7.setBackground(i0);
        nrb.j(textView7, i0, M11, p, kqbVar);
        textView7.setPadding(gl.M(16.0f), gl.M(14.66f), gl.M(16.0f), gl.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, que.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        d51 d51Var = new d51(kqbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new fn2(2131232112, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) sc6.M0(2131752459, null));
            d51Var.i(spannableStringBuilder2, false, true);
        } else {
            d51Var.i(sc6.M0(2131752454, null), false, true);
        }
        j2.addView(d51Var, que.o(-1, 48));
        s76 s76Var = new s76(context, kqbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = sc6.a0(null, null, 2131752457, cec.r(X1));
        } else {
            G3 = sc6.G((int) j3, "ChannelAffiliateProgramLinkOpened", cec.r(X1));
        }
        s76Var.setText(G3);
        s76Var.setGravity(17);
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.B6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        j2.addView(s76Var, que.t(-1, -2, 49, 14, 12, 14, 2));
        nx0 nx0Var2 = nx0Var;
        nx0Var2.O = j2;
        va7 va7Var = new va7(connectedbotstarref, nx0Var2, kqbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new t81(va7Var, (byte) 6));
        }
        hg1 hg1Var = new hg1(connectedbotstarref, i, nx0Var2, context, j, kqbVar, va7Var);
        nx0 nx0Var3 = nx0Var2;
        d51Var.setOnClickListener(hg1Var);
        nx0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            kt0.g(i).n();
            kt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            hg1 hg1Var2 = new hg1(i, nx0Var3, kqbVar, linearLayout5, j, context, connectedbotstarref);
            nx0Var3 = nx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new ub1(nx0Var3, connectedbotstarref2, (byte) 1));
        nx0Var3.L(pqb.h5);
        e S = LaunchActivity.S();
        if (!gl.P1() && S != null && !gl.t1(S)) {
            nx0Var3.X(S);
        }
        nx0Var3.show();
        return nx0Var3;
    }

    public static int z0(pg1 pg1Var) {
        return pg1Var.currentAccount;
    }

    public final void C0(java.util.ArrayList r18, defpackage.ccc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg1.C0(java.util.ArrayList, ccc):void");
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
            kt0 g = kt0.g(this.currentAccount);
            long j = this.S;
            ht0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ce7.s1(i).j4(connectedstarrefbots.users, false);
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
            ep7.f(i).k(ep7.O3, Long.valueOf(d.b));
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
        hdVar.dismiss();
    }

    public final void F0(TL_payments.connectedBotStarRef connectedbotstarref) {
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ce7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new pl(this, hdVar, (byte) 10));
    }

    public final void G0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = sc6.M0(2131748753, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.a0(null, null, 2131748752, cec.r(user)));
        alertDialog$Builder.j(sc6.M0(2131748751, null), new i01(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean H0(Context context, View view, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                gv5 K = gv5.K(this, view);
                K.l(2131232080, sc6.M0(2131746427, null), new a31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(2131232080, sc6.M0(2131752885, null), new a31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(2131232212, sc6.M0(2131751719, null), new tu0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232203, new va7(this, context, X1, connectedbotstarref, (byte) 23), sc6.M0(2131748751, null), !connectedbotstarref.revoked, true);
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
        z62 z62Var = new z62(context, (byte) 4);
        this.V = z62Var;
        nrb.h(pqb.i5, null, z62Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        fu4 fu4Var = new fu4(context, 1, 3);
        this.U = fu4Var;
        fu4Var.setImportantForAccessibility(4);
        vt4 vt4Var = this.U.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, que.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        h0(sc6.M0(2131752439, null), gl.T2(sc6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new i01(this, context, (byte) 8));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vb vbVar;
        int i3 = ep7.O3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                vb vbVar2 = this.W;
                if (vbVar2 != null) {
                    vbVar2.O(true);
                }
                kt0.g(this.currentAccount).d(j).a();
            }
        } else if (i == ep7.N3 && ((Long) objArr[0]).longValue() == j && (vbVar = this.W) != null) {
            vbVar.O(true);
        }
    }

    @Override
    public final r99 i0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = vbVar;
        return vbVar;
    }

    @Override
    public final sxa k0() {
        ub ubVar = new ub(getParentActivity(), (byte) 1);
        ubVar.c();
        return ubVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.O3);
        ep7.f(this.currentAccount).b(this, ep7.N3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.O3);
        ep7.f(this.currentAccount).n(this, ep7.N3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        fu4 fu4Var = this.U;
        if (fu4Var != null) {
            fu4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        fu4 fu4Var = this.U;
        if (fu4Var != null) {
            fu4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
