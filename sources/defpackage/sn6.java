package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sn6 extends pwa {
    public final ImageView a;
    public final o61 b;
    public final ga4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final io6 w;

    public sn6(io6 io6Var, Context context) {
        super(context);
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        rxb rxbVar4;
        this.w = io6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, bm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, x2f.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, x2f.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = vxb.A6;
        rxbVar = ((e) io6Var).resourceProvider;
        xyb.s(imageView, i, rxbVar, PorterDuff.Mode.SRC_IN);
        int i2 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.v0(null, i2, false), 1, -1);
        tyb M = xyb.M(i2);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, null);
        frameLayout.addView(imageView, x2f.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        dc4 dc4Var = new dc4(context, 1, 1, (byte) 2);
        dc4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = vxb.vk;
        canvas.drawColor(hp2.f(0.5f, vxb.v0(null, i3, false), vxb.v0(null, vxb.b5, false)));
        dc4Var.setBackgroundBitmap(createBitmap);
        uw4 uw4Var = dc4Var.b;
        uw4Var.z = i3;
        uw4Var.A = vxb.uk;
        uw4Var.b();
        frameLayout.addView(dc4Var, x2f.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131745606, null));
        zu2.s(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, x2f.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        rxbVar2 = ((e) io6Var).resourceProvider;
        ga4 ga4Var = new ga4(1, rxbVar2, context);
        ga4Var.a(2131231841, fi6.M0(2131745620, null), fi6.M0(2131745622, null));
        addView(r3[0], x2f.t(-1, -2, 55, 0, 0, 0, 6));
        rxbVar3 = ((e) io6Var).resourceProvider;
        ga4 ga4Var2 = new ga4(1, rxbVar3, context);
        ga4Var2.a(2131231804, fi6.M0(2131745618, null), fi6.M0(2131745619, null));
        addView(r3[1], x2f.t(-1, -2, 55, 0, 0, 0, 6));
        rxbVar4 = ((e) io6Var).resourceProvider;
        ga4 ga4Var3 = new ga4(1, rxbVar4, context);
        ga4[] ga4VarArr = {ga4Var, ga4Var2, ga4Var3};
        ga4Var3.a(2131231810, bm.H2(bm.Q2(fi6.M0(2131745613, null), -1, 0, new nn6(this, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)), fi6.M0(2131745617, null));
        addView(ga4VarArr[2], x2f.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), x2f.p(0, 0, 1.0f, 119));
        o61 i4 = c4c.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, x2f.t(-1, 48, 7, 0, 16, 0, 16));
    }

    @Override
    public final void g() {
        int i;
        if (this.s >= 0) {
            i = ((e) this.w).currentAccount;
            ConnectionsManager.getInstance(i).cancelRequest(this.s, true);
            this.s = -1;
        }
        this.f = false;
        this.b.setLoading(false);
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        String string;
        String string2;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        String str5;
        String str6;
        boolean z2;
        String H;
        String H2;
        this.d = bundle;
        if (bundle == null) {
            string = null;
        } else {
            string = bundle.getString("country");
        }
        String i0 = fi6.i0(2131750475, string);
        if (bundle == null) {
            str = i0;
            str2 = null;
            str4 = null;
            string2 = null;
            str3 = null;
            str6 = null;
            str5 = null;
            i = 0;
            j = 0;
        } else {
            String string3 = bundle.getString("product");
            string2 = bundle.getString("phoneFormated");
            String string4 = bundle.getString("phoneHash");
            String string5 = bundle.getString("support_email_email");
            String string6 = bundle.getString("support_email_subject");
            String string7 = bundle.getString("currency");
            long j2 = bundle.getLong("amount");
            i = bundle.getInt("premium_days");
            str = i0;
            str2 = string5;
            str3 = string3;
            str4 = string6;
            j = j2;
            str5 = string7;
            str6 = string4;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ga4[] ga4VarArr = this.c;
        if (isEmpty) {
            ga4VarArr[0].c.setText(fi6.M0(2131745622, null));
            z2 = false;
        } else {
            z2 = false;
            ga4VarArr[0].c.setText(fi6.a0(null, null, 2131745621, str));
        }
        ga4 ga4Var = ga4VarArr[2];
        if (i == 7) {
            H = fi6.M0(2131745617, null);
        } else {
            H = fi6.H(',', "SMSFee3TextDays", i);
        }
        ga4Var.setSubtitle(H);
        this.a.setOnClickListener(new wg(this, str2, str4, string2, (byte) 12));
        o61 o61Var = this.b;
        o61Var.setEnabled(true);
        o61Var.setOnClickListener(null);
        if (o21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                o61Var.setVisibility(z3 ? 1 : 0);
                o61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = mj0.h().e(j, str5);
                o61Var.i(fi6.a0(null, null, 2131745607, objArr), z3, true);
                if (i == 7) {
                    H2 = fi6.M0(2131745611, null);
                } else {
                    H2 = fi6.H(',', "SMSFeePurchaseTextDays", i);
                }
                o61Var.g(H2, z3);
                o61Var.setOnClickListener(new ht0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            o61Var.setVisibility(z4 ? 1 : 0);
            o61Var.setLoading(z4);
            o61Var.setEnabled(z4);
            o61Var.i(fi6.M0(2131743471, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            o61Var.setVisibility(8);
            return;
        }
        o61Var.setVisibility(i2);
        o61Var.setLoading(true);
        xd7 xd7Var = new xd7(this, str3, str7, string2, i3, (byte) 21);
        if (!mj0.h().j()) {
            mj0.h().i.add(xd7Var);
        } else {
            xd7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn6.n(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void o() {
        int i;
        if (!this.f) {
            return;
        }
        TLRPC.TL_checkPaidAuth tL_checkPaidAuth = new TLRPC.TL_checkPaidAuth();
        tL_checkPaidAuth.form_id = this.r;
        tL_checkPaidAuth.phone_number = this.h;
        tL_checkPaidAuth.phone_code_hash = this.n;
        i = ((e) this.w).currentAccount;
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new p75(this, (byte) 9), 1096);
    }
}
