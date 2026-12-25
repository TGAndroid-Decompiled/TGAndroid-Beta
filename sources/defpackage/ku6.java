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
import org.telegram.tlgen.TLMethod_auth_checkPaidAuth;
import org.telegram.ui.ActionBar.e;
public final class ku6 extends p5b {
    public final ImageView a;
    public final d81 b;
    public final re4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final bv6 w;

    public ku6(bv6 bv6Var, Context context) {
        super(context);
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        this.w = bv6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, cn.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, eff.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, eff.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231253);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = d7c.A6;
        z6cVar = ((e) bv6Var).resourceProvider;
        f8c.s(imageView, i, z6cVar, PorterDuff.Mode.SRC_IN);
        int i2 = d7c.c6;
        k3a d0 = d7c.d0(d7c.v0(null, i2, false), 1, -1);
        b8c M = f8c.M(i2);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, eff.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        vg4 vg4Var = new vg4(context, 1, 1, (byte) 2);
        vg4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = d7c.vk;
        canvas.drawColor(mr2.f(0.5f, d7c.v0(null, i3, false), d7c.v0(null, d7c.b5, false)));
        vg4Var.setBackgroundBitmap(createBitmap);
        e25 e25Var = vg4Var.b;
        e25Var.z = i3;
        e25Var.A = d7c.uk;
        e25Var.b();
        frameLayout.addView(vg4Var, eff.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131745528, null));
        pl4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, eff.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        z6cVar2 = ((e) bv6Var).resourceProvider;
        re4 re4Var = new re4(1, z6cVar2, context);
        re4Var.a(2131231846, uo6.M0(2131745542, null), uo6.M0(2131745544, null));
        addView(r3[0], eff.t(-1, -2, 55, 0, 0, 0, 6));
        z6cVar3 = ((e) bv6Var).resourceProvider;
        re4 re4Var2 = new re4(1, z6cVar3, context);
        re4Var2.a(2131231809, uo6.M0(2131745540, null), uo6.M0(2131745541, null));
        addView(r3[1], eff.t(-1, -2, 55, 0, 0, 0, 6));
        z6cVar4 = ((e) bv6Var).resourceProvider;
        re4 re4Var3 = new re4(1, z6cVar4, context);
        re4[] re4VarArr = {re4Var, re4Var2, re4Var3};
        re4Var3.a(2131231815, cn.I2(cn.R2(uo6.M0(2131745535, null), -1, 0, new gu6(this, (byte) 1), null), true, cn.M(2.6666667f), cn.M(1.0f)), uo6.M0(2131745539, null));
        addView(re4VarArr[2], eff.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), eff.p(0, 0, 1.0f, 119));
        d81 g = bxb.g(24, null, context, true);
        this.b = g;
        g.setLoading(true);
        addView(g, eff.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = uo6.i0(2131750439, string);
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
        re4[] re4VarArr = this.c;
        if (isEmpty) {
            re4VarArr[0].c.setText(uo6.M0(2131745544, null));
            z2 = false;
        } else {
            z2 = false;
            re4VarArr[0].c.setText(uo6.a0(null, null, 2131745543, str));
        }
        re4 re4Var = re4VarArr[2];
        if (i == 7) {
            H = uo6.M0(2131745539, null);
        } else {
            H = uo6.H(',', "SMSFee3TextDays", i);
        }
        re4Var.setSubtitle(H);
        this.a.setOnClickListener(new xh(this, str2, str4, string2, (byte) 12));
        d81 d81Var = this.b;
        d81Var.setEnabled(true);
        d81Var.setOnClickListener(null);
        if (e41.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                d81Var.setVisibility(z3 ? 1 : 0);
                d81Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = yk0.h().e(j, str5);
                d81Var.i(uo6.a0(null, null, 2131745529, objArr), z3, true);
                if (i == 7) {
                    H2 = uo6.M0(2131745533, null);
                } else {
                    H2 = uo6.H(',', "SMSFeePurchaseTextDays", i);
                }
                d81Var.g(H2, z3);
                d81Var.setOnClickListener(new uu0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            d81Var.setVisibility(z4 ? 1 : 0);
            d81Var.setLoading(z4);
            d81Var.setEnabled(z4);
            d81Var.i(uo6.M0(2131743362, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            d81Var.setVisibility(8);
            return;
        }
        d81Var.setVisibility(i2);
        d81Var.setLoading(true);
        pk7 pk7Var = new pk7(this, str3, str7, string2, i3, (byte) 21);
        if (!yk0.h().j()) {
            yk0.h().i.add(pk7Var);
        } else {
            pk7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku6.n(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void o() {
        int i;
        if (!this.f) {
            return;
        }
        TLMethod_auth_checkPaidAuth tLMethod_auth_checkPaidAuth = new TLMethod_auth_checkPaidAuth();
        tLMethod_auth_checkPaidAuth.form_id = this.r;
        tLMethod_auth_checkPaidAuth.phone_number = this.h;
        tLMethod_auth_checkPaidAuth.phone_code_hash = this.n;
        i = ((e) this.w).currentAccount;
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkPaidAuth, new qk5(this, (byte) 7), 1096);
    }
}
