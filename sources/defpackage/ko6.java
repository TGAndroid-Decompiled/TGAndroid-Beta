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
public final class ko6 extends uya {
    public final ImageView a;
    public final l61 b;
    public final ga4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final cp6 w;

    public ko6(cp6 cp6Var, Context context) {
        super(context);
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        k0c k0cVar4;
        this.w = cp6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, bm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, o6f.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, o6f.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231252);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = p0c.A6;
        k0cVar = ((e) cp6Var).resourceProvider;
        r1c.s(imageView, i, k0cVar, PorterDuff.Mode.SRC_IN);
        int i2 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.v0(null, i2, false), 1, -1);
        n1c M = r1c.M(i2);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, o6f.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        dc4 dc4Var = new dc4(context, 1, 1, (byte) 2);
        dc4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = p0c.vk;
        canvas.drawColor(fp2.f(0.5f, p0c.v0(null, i3, false), p0c.v0(null, p0c.b5, false)));
        dc4Var.setBackgroundBitmap(createBitmap);
        ex4 ex4Var = dc4Var.b;
        ex4Var.z = i3;
        ex4Var.A = p0c.uk;
        ex4Var.b();
        frameLayout.addView(dc4Var, o6f.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131745556, null));
        xu2.s(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, o6f.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        k0cVar2 = ((e) cp6Var).resourceProvider;
        ga4 ga4Var = new ga4(1, k0cVar2, context);
        ga4Var.a(2131231845, wi6.M0(2131745570, null), wi6.M0(2131745572, null));
        addView(r3[0], o6f.t(-1, -2, 55, 0, 0, 0, 6));
        k0cVar3 = ((e) cp6Var).resourceProvider;
        ga4 ga4Var2 = new ga4(1, k0cVar3, context);
        ga4Var2.a(2131231808, wi6.M0(2131745568, null), wi6.M0(2131745569, null));
        addView(r3[1], o6f.t(-1, -2, 55, 0, 0, 0, 6));
        k0cVar4 = ((e) cp6Var).resourceProvider;
        ga4 ga4Var3 = new ga4(1, k0cVar4, context);
        ga4[] ga4VarArr = {ga4Var, ga4Var2, ga4Var3};
        ga4Var3.a(2131231814, bm.I2(bm.R2(wi6.M0(2131745563, null), -1, 0, new go6(this, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)), wi6.M0(2131745567, null));
        addView(ga4VarArr[2], o6f.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), o6f.p(0, 0, 1.0f, 119));
        l61 i4 = m0c.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, o6f.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = wi6.i0(2131750472, string);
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
            ga4VarArr[0].c.setText(wi6.M0(2131745572, null));
            z2 = false;
        } else {
            z2 = false;
            ga4VarArr[0].c.setText(wi6.a0(null, null, 2131745571, str));
        }
        ga4 ga4Var = ga4VarArr[2];
        if (i == 7) {
            H = wi6.M0(2131745567, null);
        } else {
            H = wi6.H(',', "SMSFee3TextDays", i);
        }
        ga4Var.setSubtitle(H);
        this.a.setOnClickListener(new wg(this, str2, str4, string2, (byte) 12));
        l61 l61Var = this.b;
        l61Var.setEnabled(true);
        l61Var.setOnClickListener(null);
        if (l21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                l61Var.setVisibility(z3 ? 1 : 0);
                l61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = mj0.h().e(j, str5);
                l61Var.i(wi6.a0(null, null, 2131745557, objArr), z3, true);
                if (i == 7) {
                    H2 = wi6.M0(2131745561, null);
                } else {
                    H2 = wi6.H(',', "SMSFeePurchaseTextDays", i);
                }
                l61Var.g(H2, z3);
                l61Var.setOnClickListener(new dt0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            l61Var.setVisibility(z4 ? 1 : 0);
            l61Var.setLoading(z4);
            l61Var.setEnabled(z4);
            l61Var.i(wi6.M0(2131743390, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            l61Var.setVisibility(8);
            return;
        }
        l61Var.setVisibility(i2);
        l61Var.setLoading(true);
        ef7 ef7Var = new ef7(this, str3, str7, string2, i3, (byte) 21);
        if (!mj0.h().j()) {
            mj0.h().i.add(ef7Var);
        } else {
            ef7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkPaidAuth, new ef5(this, (byte) 7), 1096);
    }
}
