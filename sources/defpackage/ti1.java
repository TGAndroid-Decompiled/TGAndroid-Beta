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
public final class ti1 extends yb5 implements r18 {
    public final long V;
    public FrameLayout W;
    public m15 X;
    public q92 Y;
    public zb Z;

    public ti1(long j) {
        this.V = j;
        this.Q = true;
        this.P = cm.M(60.0f);
    }

    public static int I0(ti1 ti1Var) {
        return ti1Var.currentAccount;
    }

    public static int J0(ti1 ti1Var) {
        return ti1Var.currentAccount;
    }

    public static void R0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.f6c r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.R0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, f6c, boolean):void");
    }

    public static jz0 S0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, f6c f6cVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        jz0 jz0Var;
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
        jz0 i10 = le9.i(1, f6cVar, context, false);
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = cm.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = j6c.fk;
        } else {
            i2 = j6c.xi;
        }
        Drawable H = j6c.H(M, j6c.u0(i2, f6cVar));
        if (connectedbotstarref.revoked) {
            i3 = j6c.fk;
        } else {
            i3 = j6c.xi;
        }
        i7c M2 = m7c.M(i3);
        view.setBackground(H);
        m7c.j(view, H, M2, null, f6cVar);
        frameLayout.addView(view, zdf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (connectedbotstarref.revoked) {
            i4 = 2131232220;
        } else {
            i4 = 2131232214;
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
        frameLayout.addView(imageView, zdf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = cm.M(50.0f);
            int i11 = j6c.b5;
            Drawable Y = j6c.Y(M3, j6c.u0(i11, f6cVar));
            i7c M4 = m7c.M(i11);
            frameLayout2.setBackground(Y);
            m7c.j(frameLayout2, Y, M4, null, f6cVar);
            frameLayout.addView(frameLayout2, zdf.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(cm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = cm.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = j6c.fk;
            } else {
                i8 = j6c.dk;
            }
            Drawable Y2 = j6c.Y(M5, j6c.u0(i8, f6cVar));
            if (connectedbotstarref.revoked) {
                i9 = j6c.fk;
            } else {
                i9 = j6c.dk;
            }
            i7c M6 = m7c.M(i9);
            textView.setBackground(Y2);
            m7c.j(textView, Y2, M6, null, f6cVar);
            textView.setTextColor(-1);
            textView.setPadding(cm.M(6.66f), 0, cm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            mq2 mq2Var = new mq2(2131231983, 0);
            mq2Var.L = 0.937f;
            mq2Var.M = 0.937f;
            mq2Var.r = -cm.M(1.33f);
            mq2Var.s = cm.M(1.0f);
            mq2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, zdf.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        k.addView(frameLayout, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i12 = j6c.A6;
        m7c.X(textView2, i12, f6cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131752451, null));
        textView2.setTypeface(cm.o());
        k.addView(textView2, zdf.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = cm.M(28.0f);
        int i13 = j6c.U6;
        ShapeDrawable Y3 = j6c.Y(M7, j6c.u0(i13, f6cVar));
        i7c M8 = m7c.M(i13);
        linearLayout3.setBackground(Y3);
        m7c.j(linearLayout3, Y3, M8, null, f6cVar);
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(14.0f));
        ld0 ld0Var = new ld0((f6c) null);
        linearLayout3.addView(xf0Var, zdf.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        m7c.X(textView3, i12, f6cVar);
        textView3.setText(gl3.k(i, connectedbotstarref.bot_id));
        ld0Var.q(X1);
        xf0Var.g(X1, ld0Var);
        linearLayout3.addView(textView3, zdf.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i14 = j6c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView2, i14, f6cVar, mode);
        imageView2.setImageResource(2131232727);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, zdf.t(-2, -2, 16, 5, 0, 8, 0));
        k.addView(linearLayout3, zdf.t(-2, 28, 1, 4, 0, 4, 0));
        nkf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        m7c.X(textView4, i12, f6cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(cm.V2(on6.M0(2131752453, null)));
            jz0Var = i10;
            i5 = i14;
            linearLayout = linearLayout3;
        } else {
            int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i16 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i15 < 0) {
                String R0 = fc.R0(i16);
                String r = muc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                jz0Var = i10;
                i5 = i14;
                if (i17 <= 0) {
                    G2 = on6.M0(2131752470, null);
                    c2 = 0;
                } else if (i17 >= 12 && i17 % 12 == 0) {
                    c2 = 0;
                    G2 = on6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = on6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                le9.r(null, null, 2131752454, objArr, textView4);
            } else {
                jz0Var = i10;
                i5 = i14;
                String R02 = fc.R0(i16);
                String r2 = muc.r(X1);
                int i18 = connectedbotstarref.duration_months;
                if (i18 <= 0) {
                    G = on6.M0(2131752470, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i18 >= 12 && i18 % 12 == 0) {
                        c = 0;
                        G = on6.G(i18 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = on6.G(i18, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                le9.r(null, null, 2131752452, objArr2, textView4);
            }
        }
        k.addView(textView4, zdf.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            m7c.X(textView5, i12, f6cVar);
            textView5.setTextSize(1, 14.0f);
            le9.q(textView5, 17, null, 2131752455);
            k.addView(textView5, zdf.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Y4 = j6c.Y(cm.M(28.0f), j6c.u0(i13, f6cVar));
            i7c M9 = m7c.M(i13);
            linearLayout4.setBackground(Y4);
            m7c.j(linearLayout4, Y4, M9, null, f6cVar);
            xf0 xf0Var2 = new xf0(context);
            xf0Var2.setRoundRadius(cm.M(14.0f));
            ld0 ld0Var2 = new ld0((f6c) null);
            linearLayout4.addView(xf0Var2, zdf.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            m7c.X(textView6, i12, f6cVar);
            if (j >= 0) {
                TLRPC.User X12 = ep7.s1(i).X1(Long.valueOf(j));
                ld0Var2.q(X12);
                xf0Var2.g(X12, ld0Var2);
                textView6.setText(muc.r(X12));
                i7 = i13;
            } else {
                i7 = i13;
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                ld0Var2.p(M0);
                xf0Var2.g(M0, ld0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, zdf.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            m7c.s(imageView3, i5, f6cVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, zdf.t(-2, -2, 16, 2, 0, 5, 0));
            k.addView(linearLayout4, zdf.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i13;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        m7c.X(textView7, i12, f6cVar);
        int M10 = cm.M(8.0f);
        int i19 = i7;
        int u0 = j6c.u0(i19, f6cVar);
        int u02 = j6c.u0(i19, f6cVar);
        int i20 = j6c.c6;
        int s = j6c.s(u02, j6c.u0(i20, f6cVar));
        w2a g0 = j6c.g0(M10, M10, M10, M10, u0, s, s);
        i7c M11 = m7c.M(i19);
        i7c p = m7c.p(i19, i20);
        textView7.setBackground(g0);
        m7c.j(textView7, g0, M11, p, f6cVar);
        textView7.setPadding(cm.M(16.0f), cm.M(14.66f), cm.M(16.0f), cm.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        k.addView(textView7, zdf.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        f71 f71Var = new f71(f6cVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new mq2(2131232118, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) on6.M0(2131752461, null));
            f71Var.i(spannableStringBuilder2, false, true);
        } else {
            f71Var.i(on6.M0(2131752456, null), false, true);
        }
        k.addView(f71Var, zdf.o(-1, 48));
        mi6 mi6Var = new mi6(context, f6cVar);
        long j2 = connectedbotstarref.participants;
        if (j2 <= 0) {
            G3 = on6.a0(null, null, 2131752459, muc.r(X1));
        } else {
            G3 = on6.G((int) j2, "ChannelAffiliateProgramLinkOpened", muc.r(X1));
        }
        mi6Var.setText(G3);
        mi6Var.setGravity(17);
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.v6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        k.addView(mi6Var, zdf.t(-1, -2, 49, 14, 12, 14, 2));
        jz0 jz0Var2 = jz0Var;
        jz0Var2.Q = k;
        tl7 tl7Var = new tl7(connectedbotstarref, jz0Var2, f6cVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new o91(tl7Var, (byte) 7));
        }
        li1 li1Var = new li1(connectedbotstarref, i, jz0Var2, context, j, f6cVar, tl7Var);
        jz0 jz0Var3 = jz0Var2;
        f71Var.setOnClickListener(li1Var);
        jz0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            hv0.g(i).n();
            hv0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            li1 li1Var2 = new li1(i, jz0Var3, f6cVar, linearLayout5, j, context, connectedbotstarref);
            jz0Var3 = jz0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(li1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new wd1(jz0Var3, connectedbotstarref2, (byte) 1));
        jz0Var3.G(j6c.b5);
        e S = LaunchActivity.S();
        if (!cm.R1() && S != null && !cm.v1(S)) {
            jz0Var3.T(S);
        }
        jz0Var3.show();
        return jz0Var3;
    }

    public final void L0(java.util.ArrayList r18, defpackage.ksc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.L0(java.util.ArrayList, ksc):void");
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

    public final void N0(TLObject tLObject, ee eeVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            hv0 g = hv0.g(this.currentAccount);
            long j = this.V;
            ev0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ep7.s1(i).k4(connectedstarrefbots.users, false);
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
            v18.f(i).k(v18.P3, Long.valueOf(d.b));
            d.a();
            fv0 e = hv0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        eeVar.dismiss();
    }

    public final void O0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ee eeVar = new ee(3, null, getParentActivity());
        eeVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ep7.s1(this.currentAccount).j1(this.V);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new lm(this, eeVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = on6.M0(2131748689, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0(null, null, 2131748688, muc.r(user)));
        alertDialog$Builder.j(on6.M0(2131748687, null), new g21(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                y56 K = y56.K(this, view);
                K.l(2131232086, on6.M0(2131746314, null), new m21(this, X1, (byte) 22), X1.bot_has_main_app);
                K.l(2131232086, on6.M0(2131752887, null), new m21(this, connectedbotstarref, (byte) 23), !X1.bot_has_main_app);
                K.b(2131232218, on6.M0(2131751721, null), new lx0(this, connectedbotstarref, X1, (byte) 16), false);
                K.m(2131232209, new tl7(this, context, X1, connectedbotstarref, (byte) 23), on6.M0(2131748687, null), !connectedbotstarref.revoked, true);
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
        this.I = cm.M(238.0f);
        q92 q92Var = new q92(context, (byte) 4);
        this.Y = q92Var;
        m7c.h(j6c.c5, null, q92Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        m15 m15Var = new m15(context, 1, 3);
        this.X = m15Var;
        m15Var.setImportantForAccessibility(4);
        b15 b15Var = this.X.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, zdf.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(on6.M0(2131752441, null), cm.V2(on6.M0(2131752442, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new g21(this, context, (byte) 8));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setOnScrollListener(new x(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = v18.P3;
        long j = this.V;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.Z;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                hv0.g(this.currentAccount).d(j).a();
            }
        } else if (i == v18.O3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.P3);
        v18.f(this.currentAccount).b(this, v18.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.P3);
        v18.f(this.currentAccount).n(this, v18.O3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        m15 m15Var = this.X;
        if (m15Var != null) {
            m15Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        m15 m15Var = this.X;
        if (m15Var != null) {
            m15Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final gn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override
    public final wcb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
