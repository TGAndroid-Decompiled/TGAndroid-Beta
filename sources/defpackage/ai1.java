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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ai1 extends y85 implements uv7 {
    public final long V;
    public FrameLayout W;
    public ky4 X;
    public g82 Y;
    public xb Z;

    public ai1(long j) {
        this.V = j;
        this.Q = true;
        this.P = nm.M(60.0f);
    }

    public static int I0(ai1 ai1Var) {
        return ai1Var.currentAccount;
    }

    public static int J0(ai1 ai1Var) {
        return ai1Var.currentAccount;
    }

    public static wie K0(ai1 ai1Var) {
        return ai1Var.resourceProvider;
    }

    public static void R0(android.content.Context r34, int r35, final defpackage.kqc r36, long r37, defpackage.wie r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai1.R0(android.content.Context, int, kqc, long, wie, boolean):void");
    }

    public static dz0 S0(Context context, int i, qxb qxbVar, long j, wie wieVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        dz0 dz0Var;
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
        qxb qxbVar2;
        String str2;
        int i8;
        int i9;
        if (qxbVar == null || context == null) {
            return null;
        }
        dz0 h = g59.h(1, wieVar, context, false);
        qzc b2 = gj7.w1(i).b2(Long.valueOf(qxbVar.bot_id));
        LinearLayout j2 = g59.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = nm.M(40.0f);
        if (qxbVar.revoked) {
            i2 = aje.fk;
        } else {
            i2 = aje.xi;
        }
        Drawable I = aje.I(M, aje.u0(i2, wieVar));
        if (qxbVar.revoked) {
            i3 = aje.fk;
        } else {
            i3 = aje.xi;
        }
        yje M2 = cke.M(i3);
        view.setBackground(I);
        cke.j(view, I, M2, null, wieVar);
        frameLayout.addView(view, nqh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (qxbVar.revoked) {
            i4 = 2131232221;
        } else {
            i4 = 2131232215;
        }
        imageView.setImageResource(i4);
        if (qxbVar.revoked) {
            f = 2.0f;
        } else {
            f = 1.8f;
        }
        imageView.setScaleX(f);
        if (qxbVar.revoked) {
            f2 = 2.0f;
        } else {
            f2 = 1.8f;
        }
        imageView.setScaleY(f2);
        frameLayout.addView(imageView, nqh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (qxbVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = nm.M(50.0f);
            int i10 = aje.b5;
            Drawable Z = aje.Z(M3, aje.u0(i10, wieVar));
            yje M4 = cke.M(i10);
            frameLayout2.setBackground(Z);
            cke.j(frameLayout2, Z, M4, null, wieVar);
            frameLayout.addView(frameLayout2, nqh.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = nm.M(9.5f);
            if (qxbVar.revoked) {
                i8 = aje.fk;
            } else {
                i8 = aje.dk;
            }
            Drawable Z2 = aje.Z(M5, aje.u0(i8, wieVar));
            if (qxbVar.revoked) {
                i9 = aje.fk;
            } else {
                i9 = aje.dk;
            }
            yje M6 = cke.M(i9);
            textView.setBackground(Z2);
            cke.j(textView, Z2, M6, null, wieVar);
            textView.setTextColor(-1);
            textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            so2 so2Var = new so2(2131231984, 0);
            so2Var.L = 0.937f;
            so2Var.M = 0.937f;
            so2Var.r = -nm.M(1.33f);
            so2Var.s = nm.M(1.0f);
            so2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(qxbVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, nqh.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = aje.A6;
        cke.X(textView2, i11, wieVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131752419, null));
        textView2.setTypeface(nm.o());
        j2.addView(textView2, nqh.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = nm.M(28.0f);
        int i12 = aje.U6;
        ShapeDrawable Z3 = aje.Z(M7, aje.u0(i12, wieVar));
        yje M8 = cke.M(i12);
        linearLayout3.setBackground(Z3);
        cke.j(linearLayout3, Z3, M8, null, wieVar);
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(14.0f));
        sd0 sd0Var = new sd0((wie) null);
        linearLayout3.addView(cg0Var, nqh.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        cke.X(textView3, i11, wieVar);
        textView3.setText(fj3.k(i, qxbVar.bot_id));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout3.addView(textView3, nqh.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = aje.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView2, i13, wieVar, mode);
        imageView2.setImageResource(2131232728);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, nqh.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, nqh.t(-2, 28, 1, 4, 0, 4, 0));
        cxh.a(linearLayout3);
        TextView textView4 = new TextView(context);
        cke.X(textView4, i11, wieVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (qxbVar.revoked) {
            textView4.setText(nm.X2(ki6.M0(2131752421, null)));
            dz0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = qxbVar.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String R0 = dc.R0(i15);
                String r = n6f.r(b2);
                int i16 = qxbVar.duration_months;
                dz0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = ki6.M0(2131752438, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = ki6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = ki6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                g59.q(null, null, 2131752422, objArr, textView4);
            } else {
                dz0Var = h;
                i5 = i13;
                String R02 = dc.R0(i15);
                String r2 = n6f.r(b2);
                int i17 = qxbVar.duration_months;
                if (i17 <= 0) {
                    G = ki6.M0(2131752438, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = ki6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = ki6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                g59.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, nqh.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!qxbVar.revoked) {
            TextView textView5 = new TextView(context);
            cke.X(textView5, i11, wieVar);
            textView5.setTextSize(1, 14.0f);
            g59.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, nqh.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = aje.Z(nm.M(28.0f), aje.u0(i12, wieVar));
            yje M9 = cke.M(i12);
            linearLayout4.setBackground(Z4);
            cke.j(linearLayout4, Z4, M9, null, wieVar);
            cg0 cg0Var2 = new cg0(context);
            cg0Var2.setRoundRadius(nm.M(14.0f));
            sd0 sd0Var2 = new sd0((wie) null);
            linearLayout4.addView(cg0Var2, nqh.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            cke.X(textView6, i11, wieVar);
            if (j >= 0) {
                qzc b22 = gj7.w1(i).b2(Long.valueOf(j));
                sd0Var2.p(b22);
                cg0Var2.g(b22, sd0Var2);
                textView6.setText(n6f.r(b22));
                i7 = i12;
            } else {
                i7 = i12;
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                sd0Var2.o(O0);
                cg0Var2.g(O0, sd0Var2);
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, nqh.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            cke.s(imageView3, i5, wieVar, mode);
            imageView3.setImageResource(2131230877);
            linearLayout4.addView(imageView3, nqh.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, nqh.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        cke.X(textView7, i11, wieVar);
        int M10 = nm.M(8.0f);
        int i18 = i7;
        int u0 = aje.u0(i18, wieVar);
        int u02 = aje.u0(i18, wieVar);
        int i19 = aje.c6;
        int s = aje.s(u02, aje.u0(i19, wieVar));
        wu9 h0 = aje.h0(M10, M10, M10, M10, u0, s, s);
        yje M11 = cke.M(i18);
        yje p = cke.p(i18, i19);
        textView7.setBackground(h0);
        cke.j(textView7, h0, M11, p, wieVar);
        textView7.setPadding(nm.M(16.0f), nm.M(14.66f), nm.M(16.0f), nm.M(14.66f));
        String str3 = qxbVar.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = qxbVar.url.substring(8);
        } else {
            str = qxbVar.url;
        }
        textView7.setText(str);
        j2.addView(textView7, nqh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        v61 v61Var = new v61(wieVar, context, true);
        if (!qxbVar.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new so2(2131232119, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131752429, null));
            v61Var.i(spannableStringBuilder2, false, true);
        } else {
            v61Var.i(ki6.M0(2131752424, null), false, true);
        }
        j2.addView(v61Var, nqh.o(-1, 48));
        kd6 kd6Var = new kd6(context, wieVar);
        long j3 = qxbVar.participants;
        if (j3 <= 0) {
            G3 = ki6.a0(null, null, 2131752427, n6f.r(b2));
        } else {
            G3 = ki6.G((int) j3, "ChannelAffiliateProgramLinkOpened", n6f.r(b2));
        }
        kd6Var.setText(G3);
        kd6Var.setGravity(17);
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.v6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        j2.addView(kd6Var, nqh.t(-1, -2, 49, 14, 12, 14, 2));
        dz0 dz0Var2 = dz0Var;
        dz0Var2.Q = j2;
        cf7 cf7Var = new cf7(qxbVar, dz0Var2, wieVar, b2, (byte) 24);
        if (!qxbVar.revoked) {
            textView7.setOnClickListener(new o81(cf7Var, (byte) 8));
        }
        kh1 kh1Var = new kh1(qxbVar, i, dz0Var2, context, j, wieVar, cf7Var);
        dz0 dz0Var3 = dz0Var2;
        v61Var.setOnClickListener(kh1Var);
        dz0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bv0.g(i).n();
            bv0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            kh1 kh1Var2 = new kh1(i, dz0Var3, wieVar, linearLayout5, j, context, qxbVar);
            dz0Var3 = dz0Var3;
            qxbVar2 = qxbVar;
            linearLayout5.setOnClickListener(kh1Var2);
        } else {
            qxbVar2 = qxbVar;
        }
        linearLayout.setOnClickListener(new gd1(dz0Var3, qxbVar2, (byte) 1));
        dz0Var3.F(aje.b5);
        e T = LaunchActivity.T();
        if (!nm.S1() && T != null && !nm.w1(T)) {
            dz0Var3.U(T);
        }
        dz0Var3.show();
        return dz0Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.o4f r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai1.L0(java.util.ArrayList, o4f):void");
    }

    public final void M0(Context context, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof kqc) {
                R0(context, this.currentAccount, (kqc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof qxb) {
                S0(context, this.currentAccount, (qxb) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, ze zeVar) {
        if (tLObject instanceof ted) {
            ted tedVar = (ted) tLObject;
            bv0 g = bv0.g(this.currentAccount);
            long j = this.V;
            yu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            gj7.w1(i).q4(tedVar.users, false);
            for (int i2 = 0; i2 < tedVar.connected_bots.size(); i2++) {
                qxb qxbVar = tedVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    } else if (((qxb) arrayList.get(i3)).bot_id == qxbVar.bot_id) {
                        if (qxbVar.revoked) {
                            arrayList.remove(i3);
                            d.c = Math.max(d.c - 1, 0);
                        } else {
                            arrayList.set(i3, qxbVar);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            yv7.f(i).k(yv7.S3, Long.valueOf(d.b));
            d.a();
            zu0 e = bv0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        zeVar.dismiss();
    }

    public final void O0(qxb qxbVar) {
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.r(200L);
        ?? tLMethod = new TLMethod();
        tLMethod.link = qxbVar.url;
        tLMethod.peer = gj7.w1(this.currentAccount).n1(this.V);
        tLMethod.revoked = true;
        getConnectionsManager().sendRequest(tLMethod, new wm(this, zeVar, (byte) 10));
    }

    public final void P0(Context context, qzc qzcVar, qxb qxbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = ki6.M0(2131748646, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0(null, null, 2131748645, n6f.r(qzcVar)));
        alertDialog$Builder.j(ki6.M0(2131748644, null), new y11(this, qxbVar, (byte) 8));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof qxb) {
                qxb qxbVar = (qxb) obj;
                qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(qxbVar.bot_id));
                g16 K = g16.K(this, view);
                K.l(2131232087, ki6.M0(2131746272, null), new z11(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(2131232087, ki6.M0(2131752855, null), new z11(this, qxbVar, (byte) 23), !b2.bot_has_main_app);
                K.b(2131232219, ki6.M0(2131751685, null), new fx0(this, qxbVar, b2, (byte) 16), false);
                K.m(2131232210, new cf7(this, context, b2, qxbVar, (byte) 23), ki6.M0(2131748644, null), !qxbVar.revoked, true);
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
        this.I = nm.M(238.0f);
        g82 g82Var = new g82(context, (byte) 4);
        this.Y = g82Var;
        cke.h(aje.c5, null, g82Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        ky4 ky4Var = new ky4(context, 1, 3);
        this.X = ky4Var;
        ky4Var.setImportantForAccessibility(4);
        ay4 ay4Var = this.X.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, nqh.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(ki6.M0(2131752409, null), nm.X2(ki6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new y11(this, context, (byte) 9));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xb xbVar;
        int i3 = yv7.S3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                xb xbVar2 = this.Z;
                if (xbVar2 != null) {
                    xbVar2.O(true);
                }
                bv0.g(this.currentAccount).d(j).a();
            }
        } else if (i == yv7.R3 && ((Long) objArr[0]).longValue() == j && (xbVar = this.Z) != null) {
            xbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.S3);
        yv7.f(this.currentAccount).b(this, yv7.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.S3);
        yv7.f(this.currentAccount).n(this, yv7.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ky4 ky4Var = this.X;
        if (ky4Var != null) {
            ky4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ky4 ky4Var = this.X;
        if (ky4Var != null) {
            ky4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final of9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = xbVar;
        return xbVar;
    }

    @Override
    public final j3b u0() {
        wb wbVar = new wb(getParentActivity(), (byte) 1);
        wbVar.c();
        return wbVar;
    }
}
