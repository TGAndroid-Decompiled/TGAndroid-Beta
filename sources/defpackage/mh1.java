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
public final class mh1 extends e65 implements ss7 {
    public final long V;
    public FrameLayout W;
    public vv4 X;
    public b72 Y;
    public zb Z;

    public mh1(long j) {
        this.V = j;
        this.Q = true;
        this.P = pm.M(60.0f);
    }

    public static int I0(mh1 mh1Var) {
        return mh1Var.currentAccount;
    }

    public static int J0(mh1 mh1Var) {
        return mh1Var.currentAccount;
    }

    public static wue K0(mh1 mh1Var) {
        return mh1Var.resourceProvider;
    }

    public static void R0(android.content.Context r34, int r35, final defpackage.wxc r36, long r37, defpackage.wue r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh1.R0(android.content.Context, int, wxc, long, wue, boolean):void");
    }

    public static sy0 S0(Context context, int i, iub iubVar, long j, wue wueVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        sy0 sy0Var;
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
        iub iubVar2;
        String str2;
        int i8;
        int i9;
        if (iubVar == null || context == null) {
            return null;
        }
        sy0 g = dd8.g(1, wueVar, context, false);
        s8d b2 = gg7.w1(i).b2(Long.valueOf(iubVar.bot_id));
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = pm.M(40.0f);
        if (iubVar.revoked) {
            i2 = ave.fk;
        } else {
            i2 = ave.xi;
        }
        Drawable I = ave.I(M, ave.u0(i2, wueVar));
        if (iubVar.revoked) {
            i3 = ave.fk;
        } else {
            i3 = ave.xi;
        }
        xve M2 = bwe.M(i3);
        view.setBackground(I);
        bwe.j(view, I, M2, null, wueVar);
        frameLayout.addView(view, g2i.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (iubVar.revoked) {
            i4 = 2131232221;
        } else {
            i4 = 2131232215;
        }
        imageView.setImageResource(i4);
        if (iubVar.revoked) {
            f = 2.0f;
        } else {
            f = 1.8f;
        }
        imageView.setScaleX(f);
        if (iubVar.revoked) {
            f2 = 2.0f;
        } else {
            f2 = 1.8f;
        }
        imageView.setScaleY(f2);
        frameLayout.addView(imageView, g2i.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (iubVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = pm.M(50.0f);
            int i10 = ave.b5;
            Drawable Z = ave.Z(M3, ave.u0(i10, wueVar));
            xve M4 = bwe.M(i10);
            frameLayout2.setBackground(Z);
            bwe.j(frameLayout2, Z, M4, null, wueVar);
            frameLayout.addView(frameLayout2, g2i.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(pm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = pm.M(9.5f);
            if (iubVar.revoked) {
                i8 = ave.fk;
            } else {
                i8 = ave.dk;
            }
            Drawable Z2 = ave.Z(M5, ave.u0(i8, wueVar));
            if (iubVar.revoked) {
                i9 = ave.fk;
            } else {
                i9 = ave.dk;
            }
            xve M6 = bwe.M(i9);
            textView.setBackground(Z2);
            bwe.j(textView, Z2, M6, null, wueVar);
            textView.setTextColor(-1);
            textView.setPadding(pm.M(6.66f), 0, pm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            fn2 fn2Var = new fn2(2131231984, 0);
            fn2Var.L = 0.937f;
            fn2Var.M = 0.937f;
            fn2Var.r = -pm.M(1.33f);
            fn2Var.s = pm.M(1.0f);
            fn2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(iubVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, g2i.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, g2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = ave.A6;
        bwe.X(textView2, i11, wueVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(rf6.M0(2131752419, null));
        textView2.setTypeface(pm.o());
        j2.addView(textView2, g2i.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = pm.M(28.0f);
        int i12 = ave.U6;
        ShapeDrawable Z3 = ave.Z(M7, ave.u0(i12, wueVar));
        xve M8 = bwe.M(i12);
        linearLayout3.setBackground(Z3);
        bwe.j(linearLayout3, Z3, M8, null, wueVar);
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(14.0f));
        nd0 nd0Var = new nd0((wue) null);
        linearLayout3.addView(wf0Var, g2i.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        bwe.X(textView3, i11, wueVar);
        textView3.setText(nth.k(i, iubVar.bot_id));
        nd0Var.p(b2);
        wf0Var.g(b2, nd0Var);
        linearLayout3.addView(textView3, g2i.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = ave.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView2, i13, wueVar, mode);
        imageView2.setImageResource(2131232728);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, g2i.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, g2i.t(-2, 28, 1, 4, 0, 4, 0));
        u8i.a(linearLayout3);
        TextView textView4 = new TextView(context);
        bwe.X(textView4, i11, wueVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (iubVar.revoked) {
            textView4.setText(pm.X2(rf6.M0(2131752421, null)));
            sy0Var = g;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = iubVar.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String R0 = fc.R0(i15);
                String r = iif.r(b2);
                int i16 = iubVar.duration_months;
                sy0Var = g;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = rf6.M0(2131752438, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = rf6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = rf6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                dd8.p(null, null, 2131752422, objArr, textView4);
            } else {
                sy0Var = g;
                i5 = i13;
                String R02 = fc.R0(i15);
                String r2 = iif.r(b2);
                int i17 = iubVar.duration_months;
                if (i17 <= 0) {
                    G = rf6.M0(2131752438, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = rf6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = rf6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dd8.p(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, g2i.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!iubVar.revoked) {
            TextView textView5 = new TextView(context);
            bwe.X(textView5, i11, wueVar);
            textView5.setTextSize(1, 14.0f);
            dd8.o(textView5, 17, null, 2131752423);
            j2.addView(textView5, g2i.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = ave.Z(pm.M(28.0f), ave.u0(i12, wueVar));
            xve M9 = bwe.M(i12);
            linearLayout4.setBackground(Z4);
            bwe.j(linearLayout4, Z4, M9, null, wueVar);
            wf0 wf0Var2 = new wf0(context);
            wf0Var2.setRoundRadius(pm.M(14.0f));
            nd0 nd0Var2 = new nd0((wue) null);
            linearLayout4.addView(wf0Var2, g2i.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            bwe.X(textView6, i11, wueVar);
            if (j >= 0) {
                s8d b22 = gg7.w1(i).b2(Long.valueOf(j));
                nd0Var2.p(b22);
                wf0Var2.g(b22, nd0Var2);
                textView6.setText(iif.r(b22));
                i7 = i12;
            } else {
                i7 = i12;
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                nd0Var2.o(O0);
                wf0Var2.g(O0, nd0Var2);
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, g2i.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            bwe.s(imageView3, i5, wueVar, mode);
            imageView3.setImageResource(2131230877);
            linearLayout4.addView(imageView3, g2i.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, g2i.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        bwe.X(textView7, i11, wueVar);
        int M10 = pm.M(8.0f);
        int i18 = i7;
        int u0 = ave.u0(i18, wueVar);
        int u02 = ave.u0(i18, wueVar);
        int i19 = ave.c6;
        int s = ave.s(u02, ave.u0(i19, wueVar));
        rq9 h0 = ave.h0(M10, M10, M10, M10, u0, s, s);
        xve M11 = bwe.M(i18);
        xve p = bwe.p(i18, i19);
        textView7.setBackground(h0);
        bwe.j(textView7, h0, M11, p, wueVar);
        textView7.setPadding(pm.M(16.0f), pm.M(14.66f), pm.M(16.0f), pm.M(14.66f));
        String str3 = iubVar.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = iubVar.url.substring(8);
        } else {
            str = iubVar.url;
        }
        textView7.setText(str);
        j2.addView(textView7, g2i.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        k61 k61Var = new k61(wueVar, context, true);
        if (!iubVar.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new fn2(2131232119, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131752429, null));
            k61Var.i(spannableStringBuilder2, false, true);
        } else {
            k61Var.i(rf6.M0(2131752424, null), false, true);
        }
        j2.addView(k61Var, g2i.o(-1, 48));
        aa6 aa6Var = new aa6(context, wueVar);
        long j3 = iubVar.participants;
        if (j3 <= 0) {
            G3 = rf6.a0(null, null, 2131752427, iif.r(b2));
        } else {
            G3 = rf6.G((int) j3, "ChannelAffiliateProgramLinkOpened", iif.r(b2));
        }
        aa6Var.setText(G3);
        aa6Var.setGravity(17);
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.v6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        j2.addView(aa6Var, g2i.t(-1, -2, 49, 14, 12, 14, 2));
        sy0 sy0Var2 = sy0Var;
        sy0Var2.Q = j2;
        ic7 ic7Var = new ic7(iubVar, sy0Var2, wueVar, b2, (byte) 24);
        if (!iubVar.revoked) {
            textView7.setOnClickListener(new d81(ic7Var, (byte) 8));
        }
        wg1 wg1Var = new wg1(iubVar, i, sy0Var2, context, j, wueVar, ic7Var);
        sy0 sy0Var3 = sy0Var2;
        k61Var.setOnClickListener(wg1Var);
        sy0Var3.setOnDismissListener(new j5((byte) 6));
        if (linearLayout2 != null) {
            qu0.g(i).n();
            qu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            wg1 wg1Var2 = new wg1(i, sy0Var3, wueVar, linearLayout5, j, context, iubVar);
            sy0Var3 = sy0Var3;
            iubVar2 = iubVar;
            linearLayout5.setOnClickListener(wg1Var2);
        } else {
            iubVar2 = iubVar;
        }
        linearLayout.setOnClickListener(new sc1(sy0Var3, iubVar2, (byte) 1));
        sy0Var3.F(ave.b5);
        e T = LaunchActivity.T();
        if (!pm.S1() && T != null && !pm.w1(T)) {
            sy0Var3.U(T);
        }
        sy0Var3.show();
        return sy0Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.kgf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh1.L0(java.util.ArrayList, kgf):void");
    }

    public final void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof wxc) {
                R0(context, this.currentAccount, (wxc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof iub) {
                S0(context, this.currentAccount, (iub) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, bf bfVar) {
        if (tLObject instanceof cqd) {
            cqd cqdVar = (cqd) tLObject;
            qu0 g = qu0.g(this.currentAccount);
            long j = this.V;
            nu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            gg7.w1(i).o4(cqdVar.users, false);
            for (int i2 = 0; i2 < cqdVar.connected_bots.size(); i2++) {
                iub iubVar = cqdVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    } else if (((iub) arrayList.get(i3)).bot_id == iubVar.bot_id) {
                        if (iubVar.revoked) {
                            arrayList.remove(i3);
                            d.c = Math.max(d.c - 1, 0);
                        } else {
                            arrayList.set(i3, iubVar);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            ws7.f(i).k(ws7.S3, Long.valueOf(d.b));
            d.a();
            ou0 e = qu0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        bfVar.dismiss();
    }

    public final void O0(iub iubVar) {
        bf bfVar = new bf(3, null, getParentActivity());
        bfVar.r(200L);
        ?? tLMethod = new TLMethod();
        tLMethod.link = iubVar.url;
        tLMethod.peer = gg7.w1(this.currentAccount).n1(this.V);
        tLMethod.revoked = true;
        getConnectionsManager().sendRequest(tLMethod, new ym(this, bfVar, (byte) 10));
    }

    public final void P0(Context context, s8d s8dVar, iub iubVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = rf6.M0(2131748643, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0(null, null, 2131748642, iif.r(s8dVar)));
        alertDialog$Builder.j(rf6.M0(2131748641, null), new o11(this, iubVar, (byte) 8));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof iub) {
                iub iubVar = (iub) obj;
                s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(iubVar.bot_id));
                wx5 K = wx5.K(this, view);
                K.l(2131232087, rf6.M0(2131746239, null), new p11(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(2131232087, rf6.M0(2131752855, null), new p11(this, iubVar, (byte) 23), !b2.bot_has_main_app);
                K.b(2131232219, rf6.M0(2131751685, null), new zv0(this, iubVar, b2, (byte) 17), false);
                K.m(2131232210, new ic7(this, context, b2, iubVar, (byte) 23), rf6.M0(2131748641, null), !iubVar.revoked, true);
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
        this.I = pm.M(238.0f);
        b72 b72Var = new b72(context, (byte) 4);
        this.Y = b72Var;
        bwe.h(ave.c5, null, b72Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        vv4 vv4Var = new vv4(context, 1, 3);
        this.X = vv4Var;
        vv4Var.setImportantForAccessibility(4);
        lv4 lv4Var = this.X.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, g2i.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(rf6.M0(2131752409, null), pm.X2(rf6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new o11(this, context, (byte) 9));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = ws7.S3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.Z;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                qu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == ws7.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.S3);
        ws7.f(this.currentAccount).b(this, ws7.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.S3);
        ws7.f(this.currentAccount).n(this, ws7.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        vv4 vv4Var = this.X;
        if (vv4Var != null) {
            vv4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vv4 vv4Var = this.X;
        if (vv4Var != null) {
            vv4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override
    public final gya t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
