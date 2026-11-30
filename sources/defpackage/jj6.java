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
public final class jj6 extends xqa {
    public final ImageView a;
    public final d51 b;
    public final v74[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final ak6 w;

    public jj6(ak6 ak6Var, Context context) {
        super(context);
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        trb trbVar4;
        this.w = ak6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, hl.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, rwe.o(-1, 200));
        vb vbVar = new vb(context, (byte) 4);
        frameLayout.addView(vbVar, rwe.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = xrb.G6;
        trbVar = ((e) ak6Var).resourceProvider;
        vsb.s(imageView, i, trbVar, PorterDuff.Mode.SRC_IN);
        int i2 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.w0(null, i2, false), 1, -1);
        rsb M = vsb.M(i2);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        t94 t94Var = new t94(context, 1, 1, (byte) 2);
        t94Var.setStarParticlesView(vbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = xrb.Dk;
        canvas.drawColor(fn2.f(0.5f, xrb.w0(null, i3, false), xrb.w0(null, xrb.h5, false)));
        t94Var.setBackgroundBitmap(createBitmap);
        au4 au4Var = t94Var.b;
        au4Var.z = i3;
        au4Var.A = xrb.Ck;
        au4Var.b();
        frameLayout.addView(t94Var, rwe.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131745686, null));
        se4.x(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        trbVar2 = ((e) ak6Var).resourceProvider;
        v74 v74Var = new v74(1, trbVar2, context);
        v74Var.a(2131231840, xd6.M0(2131745700, null), xd6.M0(2131745702, null));
        addView(r3[0], rwe.t(-1, -2, 55, 0, 0, 0, 6));
        trbVar3 = ((e) ak6Var).resourceProvider;
        v74 v74Var2 = new v74(1, trbVar3, context);
        v74Var2.a(2131231803, xd6.M0(2131745698, null), xd6.M0(2131745699, null));
        addView(r3[1], rwe.t(-1, -2, 55, 0, 0, 0, 6));
        trbVar4 = ((e) ak6Var).resourceProvider;
        v74 v74Var3 = new v74(1, trbVar4, context);
        v74[] v74VarArr = {v74Var, v74Var2, v74Var3};
        v74Var3.a(2131231809, hl.F2(hl.O2(xd6.M0(2131745693, null), -1, 0, new ej6(this, (byte) 1), null), true, hl.M(2.6666667f), hl.M(1.0f)), xd6.M0(2131745697, null));
        addView(v74VarArr[2], rwe.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), rwe.p(0, 0, 1.0f, 119));
        d51 i4 = irb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, rwe.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = xd6.i0(2131750473, string);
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
        v74[] v74VarArr = this.c;
        if (isEmpty) {
            v74VarArr[0].c.setText(xd6.M0(2131745702, null));
            z2 = false;
        } else {
            z2 = false;
            v74VarArr[0].c.setText(xd6.a0(null, null, 2131745701, str));
        }
        v74 v74Var = v74VarArr[2];
        if (i == 7) {
            H = xd6.M0(2131745697, null);
        } else {
            H = xd6.H(',', "SMSFee3TextDays", i);
        }
        v74Var.setSubtitle(H);
        this.a.setOnClickListener(new cg(this, str2, str4, string2, (byte) 12));
        d51 d51Var = this.b;
        d51Var.setEnabled(true);
        d51Var.setOnClickListener(null);
        if (g11.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                d51Var.setVisibility(z3 ? 1 : 0);
                d51Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = di0.h().e(j, str5);
                d51Var.i(xd6.a0(null, null, 2131745687, objArr), z3, true);
                if (i == 7) {
                    H2 = xd6.M0(2131745691, null);
                } else {
                    H2 = xd6.H(',', "SMSFeePurchaseTextDays", i);
                }
                d51Var.g(H2, z3);
                d51Var.setOnClickListener(new yr0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            d51Var.setVisibility(z4 ? 1 : 0);
            d51Var.setLoading(z4);
            d51Var.setEnabled(z4);
            d51Var.i(xd6.M0(2131743560, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            d51Var.setVisibility(8);
            return;
        }
        d51Var.setVisibility(i2);
        d51Var.setLoading(true);
        u97 u97Var = new u97(this, str3, str7, string2, i3, (byte) 21);
        if (!di0.h().j()) {
            di0.h().i.add(u97Var);
        } else {
            u97Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new o35(this, (byte) 9), 1096);
    }
}
