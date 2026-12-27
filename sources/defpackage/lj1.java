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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lj1 extends bd5 implements a38 {
    public final long V;
    public FrameLayout W;
    public k25 X;
    public ga2 Y;
    public zb Z;

    public lj1(long j) {
        this.V = j;
        this.Q = true;
        this.P = an.M(60.0f);
    }

    public static int I0(lj1 lj1Var) {
        return lj1Var.currentAccount;
    }

    public static int J0(lj1 lj1Var) {
        return lj1Var.currentAccount;
    }

    public static krd K0(lj1 lj1Var) {
        return lj1Var.resourceProvider;
    }

    public static void R0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.krd r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj1.R0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, krd, boolean):void");
    }

    public static d01 S0(Context context, int i, j2c j2cVar, long j, krd krdVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        d01 d01Var;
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
        j2c j2cVar2;
        String str2;
        int i8;
        int i9;
        if (j2cVar == null || context == null) {
            return null;
        }
        d01 h = de9.h(1, krdVar, context, false);
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j2cVar.bot_id));
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = an.M(40.0f);
        if (j2cVar.revoked) {
            i2 = ord.fk;
        } else {
            i2 = ord.xi;
        }
        Drawable I = ord.I(M, ord.u0(i2, krdVar));
        if (j2cVar.revoked) {
            i3 = ord.fk;
        } else {
            i3 = ord.xi;
        }
        msd M2 = qsd.M(i3);
        view.setBackground(I);
        qsd.j(view, I, M2, null, krdVar);
        frameLayout.addView(view, tzg.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (j2cVar.revoked) {
            i4 = 2131232221;
        } else {
            i4 = 2131232215;
        }
        imageView.setImageResource(i4);
        if (j2cVar.revoked) {
            f = 2.0f;
        } else {
            f = 1.8f;
        }
        imageView.setScaleX(f);
        if (j2cVar.revoked) {
            f2 = 2.0f;
        } else {
            f2 = 1.8f;
        }
        imageView.setScaleY(f2);
        frameLayout.addView(imageView, tzg.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (j2cVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = an.M(50.0f);
            int i10 = ord.b5;
            Drawable Z = ord.Z(M3, ord.u0(i10, krdVar));
            msd M4 = qsd.M(i10);
            frameLayout2.setBackground(Z);
            qsd.j(frameLayout2, Z, M4, null, krdVar);
            frameLayout.addView(frameLayout2, tzg.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 12.0f);
            int M5 = an.M(9.5f);
            if (j2cVar.revoked) {
                i8 = ord.fk;
            } else {
                i8 = ord.dk;
            }
            Drawable Z2 = ord.Z(M5, ord.u0(i8, krdVar));
            if (j2cVar.revoked) {
                i9 = ord.fk;
            } else {
                i9 = ord.dk;
            }
            msd M6 = qsd.M(i9);
            textView.setBackground(Z2);
            qsd.j(textView, Z2, M6, null, krdVar);
            textView.setTextColor(-1);
            textView.setPadding(an.M(6.66f), 0, an.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            hr2 hr2Var = new hr2(2131231984, 0);
            hr2Var.L = 0.937f;
            hr2Var.M = 0.937f;
            hr2Var.r = -an.M(1.33f);
            hr2Var.s = an.M(1.0f);
            hr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(j2cVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, tzg.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, tzg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = ord.A6;
        qsd.X(textView2, i11, krdVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(qo6.M0(2131752419, null));
        textView2.setTypeface(an.o());
        j2.addView(textView2, tzg.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = an.M(28.0f);
        int i12 = ord.U6;
        ShapeDrawable Z3 = ord.Z(M7, ord.u0(i12, krdVar));
        msd M8 = qsd.M(i12);
        linearLayout3.setBackground(Z3);
        qsd.j(linearLayout3, Z3, M8, null, krdVar);
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(14.0f));
        je0 je0Var = new je0((krd) null);
        linearLayout3.addView(vg0Var, tzg.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        qsd.X(textView3, i11, krdVar);
        textView3.setText(dm3.k(i, j2cVar.bot_id));
        je0Var.q(b2);
        vg0Var.g(b2, je0Var);
        linearLayout3.addView(textView3, tzg.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = ord.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView2, i13, krdVar, mode);
        imageView2.setImageResource(2131232728);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, tzg.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, tzg.t(-2, 28, 1, 4, 0, 4, 0));
        m6h.a(linearLayout3);
        TextView textView4 = new TextView(context);
        qsd.X(textView4, i11, krdVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (j2cVar.revoked) {
            textView4.setText(an.X2(qo6.M0(2131752421, null)));
            d01Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = j2cVar.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String R0 = fc.R0(i15);
                String r = zfe.r(b2);
                int i16 = j2cVar.duration_months;
                d01Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = qo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = qo6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = qo6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                de9.q(null, null, 2131752422, objArr, textView4);
            } else {
                d01Var = h;
                i5 = i13;
                String R02 = fc.R0(i15);
                String r2 = zfe.r(b2);
                int i17 = j2cVar.duration_months;
                if (i17 <= 0) {
                    G = qo6.M0(2131752438, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = qo6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = qo6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                de9.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, tzg.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!j2cVar.revoked) {
            TextView textView5 = new TextView(context);
            qsd.X(textView5, i11, krdVar);
            textView5.setTextSize(1, 14.0f);
            de9.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, tzg.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = ord.Z(an.M(28.0f), ord.u0(i12, krdVar));
            msd M9 = qsd.M(i12);
            linearLayout4.setBackground(Z4);
            qsd.j(linearLayout4, Z4, M9, null, krdVar);
            vg0 vg0Var2 = new vg0(context);
            vg0Var2.setRoundRadius(an.M(14.0f));
            je0 je0Var2 = new je0((krd) null);
            linearLayout4.addView(vg0Var2, tzg.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            qsd.X(textView6, i11, krdVar);
            if (j >= 0) {
                TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(j));
                je0Var2.q(b22);
                vg0Var2.g(b22, je0Var2);
                textView6.setText(zfe.r(b22));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                je0Var2.p(O0);
                vg0Var2.g(O0, je0Var2);
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, tzg.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            qsd.s(imageView3, i5, krdVar, mode);
            imageView3.setImageResource(2131230877);
            linearLayout4.addView(imageView3, tzg.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, tzg.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        qsd.X(textView7, i11, krdVar);
        int M10 = an.M(8.0f);
        int i18 = i7;
        int u0 = ord.u0(i18, krdVar);
        int u02 = ord.u0(i18, krdVar);
        int i19 = ord.c6;
        int s = ord.s(u02, ord.u0(i19, krdVar));
        e4a h0 = ord.h0(M10, M10, M10, M10, u0, s, s);
        msd M11 = qsd.M(i18);
        msd p = qsd.p(i18, i19);
        textView7.setBackground(h0);
        qsd.j(textView7, h0, M11, p, krdVar);
        textView7.setPadding(an.M(16.0f), an.M(14.66f), an.M(16.0f), an.M(14.66f));
        String str3 = j2cVar.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = j2cVar.url.substring(8);
        } else {
            str = j2cVar.url;
        }
        textView7.setText(str);
        j2.addView(textView7, tzg.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        z71 z71Var = new z71(krdVar, context, true);
        if (!j2cVar.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new hr2(2131232119, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qo6.M0(2131752429, null));
            z71Var.i(spannableStringBuilder2, false, true);
        } else {
            z71Var.i(qo6.M0(2131752424, null), false, true);
        }
        j2.addView(z71Var, tzg.o(-1, 48));
        pj6 pj6Var = new pj6(context, krdVar);
        long j3 = j2cVar.participants;
        if (j3 <= 0) {
            G3 = qo6.a0(null, null, 2131752427, zfe.r(b2));
        } else {
            G3 = qo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", zfe.r(b2));
        }
        pj6Var.setText(G3);
        pj6Var.setGravity(17);
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.v6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        j2.addView(pj6Var, tzg.t(-1, -2, 49, 14, 12, 14, 2));
        d01 d01Var2 = d01Var;
        d01Var2.Q = j2;
        dm7 dm7Var = new dm7(j2cVar, d01Var2, krdVar, b2, (byte) 23);
        if (!j2cVar.revoked) {
            textView7.setOnClickListener(new t91(dm7Var, (byte) 8));
        }
        wi1 wi1Var = new wi1(j2cVar, i, d01Var2, context, j, krdVar, dm7Var);
        d01 d01Var3 = d01Var2;
        z71Var.setOnClickListener(wi1Var);
        d01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bw0.g(i).n();
            bw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            wi1 wi1Var2 = new wi1(i, d01Var3, krdVar, linearLayout5, j, context, j2cVar);
            d01Var3 = d01Var3;
            j2cVar2 = j2cVar;
            linearLayout5.setOnClickListener(wi1Var2);
        } else {
            j2cVar2 = j2cVar;
        }
        linearLayout.setOnClickListener(new pe1(d01Var3, j2cVar2, (byte) 1));
        d01Var3.G(ord.b5);
        e T = LaunchActivity.T();
        if (!an.S1() && T != null && !an.w1(T)) {
            d01Var3.U(T);
        }
        d01Var3.show();
        return d01Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.wde r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj1.L0(java.util.ArrayList, wde):void");
    }

    public final void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                R0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof j2c) {
                S0(context, this.currentAccount, (j2c) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, df dfVar) {
        if (tLObject instanceof boc) {
            boc bocVar = (boc) tLObject;
            bw0 g = bw0.g(this.currentAccount);
            long j = this.V;
            yv0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            kq7.w1(i).q4(bocVar.users, false);
            for (int i2 = 0; i2 < bocVar.connected_bots.size(); i2++) {
                j2c j2cVar = bocVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    } else if (((j2c) arrayList.get(i3)).bot_id == j2cVar.bot_id) {
                        if (j2cVar.revoked) {
                            arrayList.remove(i3);
                            d.c = Math.max(d.c - 1, 0);
                        } else {
                            arrayList.set(i3, j2cVar);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            e38.f(i).k(e38.S3, Long.valueOf(d.b));
            d.a();
            zv0 e = bw0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        dfVar.dismiss();
    }

    public final void O0(j2c j2cVar) {
        df dfVar = new df(3, null, getParentActivity());
        dfVar.r(200L);
        ?? tLMethod = new TLMethod();
        tLMethod.link = j2cVar.url;
        tLMethod.peer = kq7.w1(this.currentAccount).n1(this.V);
        tLMethod.revoked = true;
        getConnectionsManager().sendRequest(tLMethod, new jn(this, dfVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, j2c j2cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = qo6.M0(2131748646, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0(null, null, 2131748645, zfe.r(user)));
        alertDialog$Builder.j(qo6.M0(2131748644, null), new a31(this, j2cVar, (byte) 9));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof j2c) {
                j2c j2cVar = (j2c) obj;
                TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(j2cVar.bot_id));
                y66 K = y66.K(this, view);
                K.l(2131232087, qo6.M0(2131746272, null), new b31(this, b2, (byte) 23), b2.bot_has_main_app);
                K.l(2131232087, qo6.M0(2131752855, null), new b31(this, j2cVar, (byte) 24), !b2.bot_has_main_app);
                K.b(2131232219, qo6.M0(2131751685, null), new fy0(this, j2cVar, b2, (byte) 17), false);
                K.m(2131232210, new dm7(this, context, b2, j2cVar, (byte) 24), qo6.M0(2131748644, null), !j2cVar.revoked, true);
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
        this.I = an.M(238.0f);
        ga2 ga2Var = new ga2(context, (byte) 4);
        this.Y = ga2Var;
        qsd.h(ord.c5, null, ga2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        k25 k25Var = new k25(context, 1, 3);
        this.X = k25Var;
        k25Var.setImportantForAccessibility(4);
        a25 a25Var = this.X.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, tzg.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(qo6.M0(2131752409, null), an.X2(qo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new a31(this, context, (byte) 8));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = e38.S3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.Z;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                bw0.g(this.currentAccount).d(j).a();
            }
        } else if (i == e38.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.S3);
        e38.f(this.currentAccount).b(this, e38.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.S3);
        e38.f(this.currentAccount).n(this, e38.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        k25 k25Var = this.X;
        if (k25Var != null) {
            k25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        k25 k25Var = this.X;
        if (k25Var != null) {
            k25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final to9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override
    public final neb u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
