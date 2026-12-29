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
public final class bi1 extends z85 implements ax7 {
    public final long V;
    public FrameLayout W;
    public ly4 X;
    public h82 Y;
    public xb Z;

    public bi1(long j) {
        this.V = j;
        this.Q = true;
        this.P = nm.M(60.0f);
    }

    public static int I0(bi1 bi1Var) {
        return bi1Var.currentAccount;
    }

    public static int J0(bi1 bi1Var) {
        return bi1Var.currentAccount;
    }

    public static ule K0(bi1 bi1Var) {
        return bi1Var.resourceProvider;
    }

    public static void R0(android.content.Context r34, int r35, final defpackage.ctc r36, long r37, defpackage.ule r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi1.R0(android.content.Context, int, ctc, long, ule, boolean):void");
    }

    public static dz0 S0(Context context, int i, yzb yzbVar, long j, ule uleVar) {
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
        yzb yzbVar2;
        String str2;
        int i8;
        int i9;
        if (yzbVar == null || context == null) {
            return null;
        }
        dz0 h = y69.h(1, uleVar, context, false);
        k2d b2 = mk7.w1(i).b2(Long.valueOf(yzbVar.bot_id));
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = nm.M(40.0f);
        if (yzbVar.revoked) {
            i2 = yle.fk;
        } else {
            i2 = yle.xi;
        }
        Drawable I = yle.I(M, yle.u0(i2, uleVar));
        if (yzbVar.revoked) {
            i3 = yle.fk;
        } else {
            i3 = yle.xi;
        }
        wme M2 = ane.M(i3);
        view.setBackground(I);
        ane.j(view, I, M2, null, uleVar);
        frameLayout.addView(view, euh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (yzbVar.revoked) {
            i4 = 2131232221;
        } else {
            i4 = 2131232215;
        }
        imageView.setImageResource(i4);
        if (yzbVar.revoked) {
            f = 2.0f;
        } else {
            f = 1.8f;
        }
        imageView.setScaleX(f);
        if (yzbVar.revoked) {
            f2 = 2.0f;
        } else {
            f2 = 1.8f;
        }
        imageView.setScaleY(f2);
        frameLayout.addView(imageView, euh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (yzbVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = nm.M(50.0f);
            int i10 = yle.b5;
            Drawable Z = yle.Z(M3, yle.u0(i10, uleVar));
            wme M4 = ane.M(i10);
            frameLayout2.setBackground(Z);
            ane.j(frameLayout2, Z, M4, null, uleVar);
            frameLayout.addView(frameLayout2, euh.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = nm.M(9.5f);
            if (yzbVar.revoked) {
                i8 = yle.fk;
            } else {
                i8 = yle.dk;
            }
            Drawable Z2 = yle.Z(M5, yle.u0(i8, uleVar));
            if (yzbVar.revoked) {
                i9 = yle.fk;
            } else {
                i9 = yle.dk;
            }
            wme M6 = ane.M(i9);
            textView.setBackground(Z2);
            ane.j(textView, Z2, M6, null, uleVar);
            textView.setTextColor(-1);
            textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            to2 to2Var = new to2(2131231984, 0);
            to2Var.L = 0.937f;
            to2Var.M = 0.937f;
            to2Var.r = -nm.M(1.33f);
            to2Var.s = nm.M(1.0f);
            to2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(yzbVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, euh.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, euh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = yle.A6;
        ane.X(textView2, i11, uleVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(fj6.M0(2131752419, null));
        textView2.setTypeface(nm.o());
        j2.addView(textView2, euh.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = nm.M(28.0f);
        int i12 = yle.U6;
        ShapeDrawable Z3 = yle.Z(M7, yle.u0(i12, uleVar));
        wme M8 = ane.M(i12);
        linearLayout3.setBackground(Z3);
        ane.j(linearLayout3, Z3, M8, null, uleVar);
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(14.0f));
        sd0 sd0Var = new sd0((ule) null);
        linearLayout3.addView(cg0Var, euh.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        ane.X(textView3, i11, uleVar);
        textView3.setText(gj3.k(i, yzbVar.bot_id));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout3.addView(textView3, euh.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = yle.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView2, i13, uleVar, mode);
        imageView2.setImageResource(2131232728);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, euh.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, euh.t(-2, 28, 1, 4, 0, 4, 0));
        u0i.a(linearLayout3);
        TextView textView4 = new TextView(context);
        ane.X(textView4, i11, uleVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (yzbVar.revoked) {
            textView4.setText(nm.X2(fj6.M0(2131752421, null)));
            dz0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = yzbVar.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String R0 = dc.R0(i15);
                String r = faf.r(b2);
                int i16 = yzbVar.duration_months;
                dz0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = fj6.M0(2131752438, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = fj6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = fj6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                y69.q(null, null, 2131752422, objArr, textView4);
            } else {
                dz0Var = h;
                i5 = i13;
                String R02 = dc.R0(i15);
                String r2 = faf.r(b2);
                int i17 = yzbVar.duration_months;
                if (i17 <= 0) {
                    G = fj6.M0(2131752438, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = fj6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = fj6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                y69.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, euh.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!yzbVar.revoked) {
            TextView textView5 = new TextView(context);
            ane.X(textView5, i11, uleVar);
            textView5.setTextSize(1, 14.0f);
            y69.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, euh.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = yle.Z(nm.M(28.0f), yle.u0(i12, uleVar));
            wme M9 = ane.M(i12);
            linearLayout4.setBackground(Z4);
            ane.j(linearLayout4, Z4, M9, null, uleVar);
            cg0 cg0Var2 = new cg0(context);
            cg0Var2.setRoundRadius(nm.M(14.0f));
            sd0 sd0Var2 = new sd0((ule) null);
            linearLayout4.addView(cg0Var2, euh.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            ane.X(textView6, i11, uleVar);
            if (j >= 0) {
                k2d b22 = mk7.w1(i).b2(Long.valueOf(j));
                sd0Var2.p(b22);
                cg0Var2.g(b22, sd0Var2);
                textView6.setText(faf.r(b22));
                i7 = i12;
            } else {
                i7 = i12;
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                sd0Var2.o(O0);
                cg0Var2.g(O0, sd0Var2);
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, euh.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            ane.s(imageView3, i5, uleVar, mode);
            imageView3.setImageResource(2131230877);
            linearLayout4.addView(imageView3, euh.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, euh.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        ane.X(textView7, i11, uleVar);
        int M10 = nm.M(8.0f);
        int i18 = i7;
        int u0 = yle.u0(i18, uleVar);
        int u02 = yle.u0(i18, uleVar);
        int i19 = yle.c6;
        int s = yle.s(u02, yle.u0(i19, uleVar));
        qw9 h0 = yle.h0(M10, M10, M10, M10, u0, s, s);
        wme M11 = ane.M(i18);
        wme p = ane.p(i18, i19);
        textView7.setBackground(h0);
        ane.j(textView7, h0, M11, p, uleVar);
        textView7.setPadding(nm.M(16.0f), nm.M(14.66f), nm.M(16.0f), nm.M(14.66f));
        String str3 = yzbVar.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = yzbVar.url.substring(8);
        } else {
            str = yzbVar.url;
        }
        textView7.setText(str);
        j2.addView(textView7, euh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        w61 w61Var = new w61(uleVar, context, true);
        if (!yzbVar.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new to2(2131232119, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131752429, null));
            w61Var.i(spannableStringBuilder2, false, true);
        } else {
            w61Var.i(fj6.M0(2131752424, null), false, true);
        }
        j2.addView(w61Var, euh.o(-1, 48));
        od6 od6Var = new od6(context, uleVar);
        long j3 = yzbVar.participants;
        if (j3 <= 0) {
            G3 = fj6.a0(null, null, 2131752427, faf.r(b2));
        } else {
            G3 = fj6.G((int) j3, "ChannelAffiliateProgramLinkOpened", faf.r(b2));
        }
        od6Var.setText(G3);
        od6Var.setGravity(17);
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.v6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        j2.addView(od6Var, euh.t(-1, -2, 49, 14, 12, 14, 2));
        dz0 dz0Var2 = dz0Var;
        dz0Var2.Q = j2;
        jg7 jg7Var = new jg7(yzbVar, dz0Var2, uleVar, b2, (byte) 24);
        if (!yzbVar.revoked) {
            textView7.setOnClickListener(new p81(jg7Var, (byte) 8));
        }
        lh1 lh1Var = new lh1(yzbVar, i, dz0Var2, context, j, uleVar, jg7Var);
        dz0 dz0Var3 = dz0Var2;
        w61Var.setOnClickListener(lh1Var);
        dz0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bv0.g(i).n();
            bv0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            lh1 lh1Var2 = new lh1(i, dz0Var3, uleVar, linearLayout5, j, context, yzbVar);
            dz0Var3 = dz0Var3;
            yzbVar2 = yzbVar;
            linearLayout5.setOnClickListener(lh1Var2);
        } else {
            yzbVar2 = yzbVar;
        }
        linearLayout.setOnClickListener(new hd1(dz0Var3, yzbVar2, (byte) 1));
        dz0Var3.F(yle.b5);
        e T = LaunchActivity.T();
        if (!nm.S1() && T != null && !nm.w1(T)) {
            dz0Var3.U(T);
        }
        dz0Var3.show();
        return dz0Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.f8f r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi1.L0(java.util.ArrayList, f8f):void");
    }

    public final void M0(Context context, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof ctc) {
                R0(context, this.currentAccount, (ctc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof yzb) {
                S0(context, this.currentAccount, (yzb) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, ze zeVar) {
        if (tLObject instanceof nhd) {
            nhd nhdVar = (nhd) tLObject;
            bv0 g = bv0.g(this.currentAccount);
            long j = this.V;
            yu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            mk7.w1(i).o4(nhdVar.users, false);
            for (int i2 = 0; i2 < nhdVar.connected_bots.size(); i2++) {
                yzb yzbVar = nhdVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    } else if (((yzb) arrayList.get(i3)).bot_id == yzbVar.bot_id) {
                        if (yzbVar.revoked) {
                            arrayList.remove(i3);
                            d.c = Math.max(d.c - 1, 0);
                        } else {
                            arrayList.set(i3, yzbVar);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            ex7.f(i).k(ex7.S3, Long.valueOf(d.b));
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

    public final void O0(yzb yzbVar) {
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.r(200L);
        ?? tLMethod = new TLMethod();
        tLMethod.link = yzbVar.url;
        tLMethod.peer = mk7.w1(this.currentAccount).n1(this.V);
        tLMethod.revoked = true;
        getConnectionsManager().sendRequest(tLMethod, new wm(this, zeVar, (byte) 10));
    }

    public final void P0(Context context, k2d k2dVar, yzb yzbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = fj6.M0(2131748643, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(fj6.a0(null, null, 2131748642, faf.r(k2dVar)));
        alertDialog$Builder.j(fj6.M0(2131748641, null), new z11(this, yzbVar, (byte) 8));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof yzb) {
                yzb yzbVar = (yzb) obj;
                k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(yzbVar.bot_id));
                h16 K = h16.K(this, view);
                K.l(2131232087, fj6.M0(2131746239, null), new a21(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(2131232087, fj6.M0(2131752855, null), new a21(this, yzbVar, (byte) 23), !b2.bot_has_main_app);
                K.b(2131232219, fj6.M0(2131751685, null), new kw0(this, yzbVar, b2, (byte) 17), false);
                K.m(2131232210, new jg7(this, context, b2, yzbVar, (byte) 23), fj6.M0(2131748641, null), !yzbVar.revoked, true);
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
        h82 h82Var = new h82(context, (byte) 4);
        this.Y = h82Var;
        ane.h(yle.c5, null, h82Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        ly4 ly4Var = new ly4(context, 1, 3);
        this.X = ly4Var;
        ly4Var.setImportantForAccessibility(4);
        by4 by4Var = this.X.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, euh.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(fj6.M0(2131752409, null), nm.X2(fj6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new z11(this, context, (byte) 9));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xb xbVar;
        int i3 = ex7.S3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                xb xbVar2 = this.Z;
                if (xbVar2 != null) {
                    xbVar2.O(true);
                }
                bv0.g(this.currentAccount).d(j).a();
            }
        } else if (i == ex7.R3 && ((Long) objArr[0]).longValue() == j && (xbVar = this.Z) != null) {
            xbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.S3);
        ex7.f(this.currentAccount).b(this, ex7.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.S3);
        ex7.f(this.currentAccount).n(this, ex7.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ly4 ly4Var = this.X;
        if (ly4Var != null) {
            ly4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ly4 ly4Var = this.X;
        if (ly4Var != null) {
            ly4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final gh9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = xbVar;
        return xbVar;
    }

    @Override
    public final c5b u0() {
        wb wbVar = new wb(getParentActivity(), (byte) 1);
        wbVar.c();
        return wbVar;
    }
}
