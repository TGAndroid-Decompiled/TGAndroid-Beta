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
public final class nu6 extends o6b {
    public final ImageView a;
    public final f81 b;
    public final te4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final ev6 w;

    public nu6(ev6 ev6Var, Context context) {
        super(context);
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        this.w = ev6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, cn.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, mgf.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, mgf.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231253);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = l8c.A6;
        h8cVar = ((e) ev6Var).resourceProvider;
        n9c.s(imageView, i, h8cVar, PorterDuff.Mode.SRC_IN);
        int i2 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i2, false), 1, -1);
        j9c M = n9c.M(i2);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, mgf.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        xg4 xg4Var = new xg4(context, 1, 1, (byte) 2);
        xg4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = l8c.vk;
        canvas.drawColor(or2.f(0.5f, l8c.v0(null, i3, false), l8c.v0(null, l8c.b5, false)));
        xg4Var.setBackgroundBitmap(createBitmap);
        g25 g25Var = xg4Var.b;
        g25Var.z = i3;
        g25Var.A = l8c.uk;
        g25Var.b();
        frameLayout.addView(xg4Var, mgf.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131745525, null));
        rl4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        h8cVar2 = ((e) ev6Var).resourceProvider;
        te4 te4Var = new te4(1, h8cVar2, context);
        te4Var.a(2131231846, xo6.M0(2131745539, null), xo6.M0(2131745541, null));
        addView(r3[0], mgf.t(-1, -2, 55, 0, 0, 0, 6));
        h8cVar3 = ((e) ev6Var).resourceProvider;
        te4 te4Var2 = new te4(1, h8cVar3, context);
        te4Var2.a(2131231809, xo6.M0(2131745537, null), xo6.M0(2131745538, null));
        addView(r3[1], mgf.t(-1, -2, 55, 0, 0, 0, 6));
        h8cVar4 = ((e) ev6Var).resourceProvider;
        te4 te4Var3 = new te4(1, h8cVar4, context);
        te4[] te4VarArr = {te4Var, te4Var2, te4Var3};
        te4Var3.a(2131231815, cn.I2(cn.R2(xo6.M0(2131745532, null), -1, 0, new ju6(this, (byte) 1), null), true, cn.M(2.6666667f), cn.M(1.0f)), xo6.M0(2131745536, null));
        addView(te4VarArr[2], mgf.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), mgf.p(0, 0, 1.0f, 119));
        f81 g = xyb.g(24, null, context, true);
        this.b = g;
        g.setLoading(true);
        addView(g, mgf.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = xo6.i0(2131750439, string);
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
        te4[] te4VarArr = this.c;
        if (isEmpty) {
            te4VarArr[0].c.setText(xo6.M0(2131745541, null));
            z2 = false;
        } else {
            z2 = false;
            te4VarArr[0].c.setText(xo6.a0(null, null, 2131745540, str));
        }
        te4 te4Var = te4VarArr[2];
        if (i == 7) {
            H = xo6.M0(2131745536, null);
        } else {
            H = xo6.H(',', "SMSFee3TextDays", i);
        }
        te4Var.setSubtitle(H);
        this.a.setOnClickListener(new xh(this, str2, str4, string2, (byte) 12));
        f81 f81Var = this.b;
        f81Var.setEnabled(true);
        f81Var.setOnClickListener(null);
        if (g41.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                f81Var.setVisibility(z3 ? 1 : 0);
                f81Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = yk0.h().e(j, str5);
                f81Var.i(xo6.a0(null, null, 2131745526, objArr), z3, true);
                if (i == 7) {
                    H2 = xo6.M0(2131745530, null);
                } else {
                    H2 = xo6.H(',', "SMSFeePurchaseTextDays", i);
                }
                f81Var.g(H2, z3);
                f81Var.setOnClickListener(new vu0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            f81Var.setVisibility(z4 ? 1 : 0);
            f81Var.setLoading(z4);
            f81Var.setEnabled(z4);
            f81Var.i(xo6.M0(2131743359, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            f81Var.setVisibility(8);
            return;
        }
        f81Var.setVisibility(i2);
        f81Var.setLoading(true);
        fl7 fl7Var = new fl7(this, str3, str7, string2, i3, (byte) 21);
        if (!yk0.h().j()) {
            yk0.h().i.add(fl7Var);
        } else {
            fl7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkPaidAuth, new uk5(this, (byte) 7), 1096);
    }
}
