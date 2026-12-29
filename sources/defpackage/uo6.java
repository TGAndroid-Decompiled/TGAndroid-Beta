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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class uo6 extends axa {
    public final ImageView a;
    public final w61 b;
    public final ya4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final kp6 w;

    public uo6(kp6 kp6Var, Context context) {
        super(context);
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        ule uleVar4;
        this.w = kp6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, nm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, euh.o(-1, 200));
        wb wbVar = new wb(context, (byte) 4);
        frameLayout.addView(wbVar, euh.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231253);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = yle.A6;
        uleVar = ((e) kp6Var).resourceProvider;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.SRC_IN);
        int i2 = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i2, false), 1, -1);
        wme M = ane.M(i2);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, euh.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        zc4 zc4Var = new zc4(context, 1, 1, (byte) 2);
        zc4Var.setStarParticlesView(wbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = yle.vk;
        canvas.drawColor(so2.f(0.5f, yle.v0(null, i3, false), yle.v0(null, yle.b5, false)));
        zc4Var.setBackgroundBitmap(createBitmap);
        by4 by4Var = zc4Var.b;
        by4Var.z = i3;
        by4Var.A = yle.uk;
        by4Var.b();
        frameLayout.addView(zc4Var, euh.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131745495, null));
        sh4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, euh.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        uleVar2 = ((e) kp6Var).resourceProvider;
        ya4 ya4Var = new ya4(1, uleVar2, context);
        ya4Var.a(2131231846, fj6.M0(2131745509, null), fj6.M0(2131745511, null));
        addView(r3[0], euh.t(-1, -2, 55, 0, 0, 0, 6));
        uleVar3 = ((e) kp6Var).resourceProvider;
        ya4 ya4Var2 = new ya4(1, uleVar3, context);
        ya4Var2.a(2131231809, fj6.M0(2131745507, null), fj6.M0(2131745508, null));
        addView(r3[1], euh.t(-1, -2, 55, 0, 0, 0, 6));
        uleVar4 = ((e) kp6Var).resourceProvider;
        ya4 ya4Var3 = new ya4(1, uleVar4, context);
        ya4[] ya4VarArr = {ya4Var, ya4Var2, ya4Var3};
        ya4Var3.a(2131231815, nm.J2(nm.S2(fj6.M0(2131745502, null), -1, 0, new qo6(this, (byte) 1), null), true, nm.M(2.6666667f), nm.M(1.0f)), fj6.M0(2131745506, null));
        addView(ya4VarArr[2], euh.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), euh.p(0, 0, 1.0f, 119));
        w61 h = mob.h(24, null, context, true);
        this.b = h;
        h.setLoading(true);
        addView(h, euh.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = fj6.i0(2131750439, string);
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
        ya4[] ya4VarArr = this.c;
        if (isEmpty) {
            ya4VarArr[0].c.setText(fj6.M0(2131745511, null));
            z2 = false;
        } else {
            z2 = false;
            ya4VarArr[0].c.setText(fj6.a0(null, null, 2131745510, str));
        }
        ya4 ya4Var = ya4VarArr[2];
        if (i == 7) {
            H = fj6.M0(2131745506, null);
        } else {
            H = fj6.H(',', "SMSFee3TextDays", i);
        }
        ya4Var.setSubtitle(H);
        this.a.setOnClickListener(new th(this, str2, str4, string2, (byte) 12));
        w61 w61Var = this.b;
        w61Var.setEnabled(true);
        w61Var.setOnClickListener(null);
        if (z21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                w61Var.setVisibility(z3 ? 1 : 0);
                w61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = ck0.h().e(j, str5);
                w61Var.i(fj6.a0(null, null, 2131745496, objArr), z3, true);
                if (i == 7) {
                    H2 = fj6.M0(2131745500, null);
                } else {
                    H2 = fj6.H(',', "SMSFeePurchaseTextDays", i);
                }
                w61Var.g(H2, z3);
                w61Var.setOnClickListener(new xt0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            w61Var.setVisibility(z4 ? 1 : 0);
            w61Var.setLoading(z4);
            w61Var.setEnabled(z4);
            w61Var.i(fj6.M0(2131743328, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            w61Var.setVisibility(8);
            return;
        }
        w61Var.setVisibility(i2);
        w61Var.setLoading(true);
        xe7 xe7Var = new xe7(this, str3, str7, string2, i3, (byte) 21);
        if (!ck0.h().j()) {
            ck0.h().i.add(xe7Var);
        } else {
            xe7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo6.n(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void o() {
        int i;
        if (!this.f) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.form_id = this.r;
        tLMethod.phone_number = this.h;
        tLMethod.phone_code_hash = this.n;
        i = ((e) this.w).currentAccount;
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new yj5(this, (byte) 6), 1096);
    }
}
