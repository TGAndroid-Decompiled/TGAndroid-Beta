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
public final class bj6 extends ypa {
    public final ImageView a;
    public final c61 b;
    public final n84[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final rj6 w;

    public bj6(rj6 rj6Var, Context context) {
        super(context);
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        this.w = rj6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, hm.L(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, dve.o(-1, 200));
        vb vbVar = new vb(context, (byte) 4);
        frameLayout.addView(vbVar, dve.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231248);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = brb.G6;
        wqbVar = ((e) rj6Var).resourceProvider;
        asb.s(imageView, i, wqbVar, PorterDuff.Mode.SRC_IN);
        int i2 = brb.i6;
        hg0 f0 = brb.f0(brb.w0(null, i2, false), 1, -1);
        wrb M = asb.M(i2);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, dve.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        la4 la4Var = new la4(context, 1, 1, (byte) 2);
        la4Var.setStarParticlesView(vbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = brb.Dk;
        canvas.drawColor(co2.f(0.5f, brb.w0(null, i3, false), brb.w0(null, brb.h5, false)));
        la4Var.setBackgroundBitmap(createBitmap);
        au4 au4Var = la4Var.b;
        au4Var.z = i3;
        au4Var.A = brb.Ck;
        au4Var.b();
        frameLayout.addView(la4Var, dve.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131745662, null));
        te4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, dve.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        wqbVar2 = ((e) rj6Var).resourceProvider;
        n84 n84Var = new n84(1, wqbVar2, context);
        n84Var.a(2131231838, nd6.M0(2131745676, null), nd6.M0(2131745678, null));
        addView(r3[0], dve.t(-1, -2, 55, 0, 0, 0, 6));
        wqbVar3 = ((e) rj6Var).resourceProvider;
        n84 n84Var2 = new n84(1, wqbVar3, context);
        n84Var2.a(2131231801, nd6.M0(2131745674, null), nd6.M0(2131745675, null));
        addView(r3[1], dve.t(-1, -2, 55, 0, 0, 0, 6));
        wqbVar4 = ((e) rj6Var).resourceProvider;
        n84 n84Var3 = new n84(1, wqbVar4, context);
        n84[] n84VarArr = {n84Var, n84Var2, n84Var3};
        n84Var3.a(2131231807, hm.E2(hm.N2(nd6.M0(2131745669, null), -1, 0, new wi6(this, (byte) 1), null), true, hm.L(2.6666667f), hm.L(1.0f)), nd6.M0(2131745673, null));
        addView(n84VarArr[2], dve.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), dve.p(0, 0, 1.0f, 119));
        c61 i4 = yqb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, dve.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = nd6.i0(2131750449, string);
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
        n84[] n84VarArr = this.c;
        if (isEmpty) {
            n84VarArr[0].c.setText(nd6.M0(2131745678, null));
            z2 = false;
        } else {
            z2 = false;
            n84VarArr[0].c.setText(nd6.a0(null, null, 2131745677, str));
        }
        n84 n84Var = n84VarArr[2];
        if (i == 7) {
            H = nd6.M0(2131745673, null);
        } else {
            H = nd6.H(',', "SMSFee3TextDays", i);
        }
        n84Var.setSubtitle(H);
        this.a.setOnClickListener(new ch(this, str2, str4, string2, (byte) 12));
        c61 c61Var = this.b;
        c61Var.setEnabled(true);
        c61Var.setOnClickListener(null);
        if (f21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                c61Var.setVisibility(z3 ? 1 : 0);
                c61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = dj0.h().e(j, str5);
                c61Var.i(nd6.a0(null, null, 2131745663, objArr), z3, true);
                if (i == 7) {
                    H2 = nd6.M0(2131745667, null);
                } else {
                    H2 = nd6.H(',', "SMSFeePurchaseTextDays", i);
                }
                c61Var.g(H2, z3);
                c61Var.setOnClickListener(new zs0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            c61Var.setVisibility(z4 ? 1 : 0);
            c61Var.setLoading(z4);
            c61Var.setEnabled(z4);
            c61Var.i(nd6.M0(2131743536, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            c61Var.setVisibility(8);
            return;
        }
        c61Var.setVisibility(i2);
        c61Var.setLoading(true);
        o97 o97Var = new o97(this, str3, str7, string2, i3, (byte) 21);
        if (!dj0.h().j()) {
            dj0.h().i.add(o97Var);
        } else {
            o97Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
