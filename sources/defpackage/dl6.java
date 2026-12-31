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
public final class dl6 extends iqa {
    public final ImageView a;
    public final k61 b;
    public final x84[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final tl6 w;

    public dl6(tl6 tl6Var, Context context) {
        super(context);
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        wue wueVar4;
        this.w = tl6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, pm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, g2i.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, g2i.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231253);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = ave.A6;
        wueVar = ((e) tl6Var).resourceProvider;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.SRC_IN);
        int i2 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i2, false), 1, -1);
        xve M = bwe.M(i2);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, g2i.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        ya4 ya4Var = new ya4(context, 1, 1, (byte) 2);
        ya4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = ave.vk;
        canvas.drawColor(en2.f(0.5f, ave.v0(null, i3, false), ave.v0(null, ave.b5, false)));
        ya4Var.setBackgroundBitmap(createBitmap);
        lv4 lv4Var = ya4Var.b;
        lv4Var.z = i3;
        lv4Var.A = ave.uk;
        lv4Var.b();
        frameLayout.addView(ya4Var, g2i.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131745495, null));
        of4.x(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        wueVar2 = ((e) tl6Var).resourceProvider;
        x84 x84Var = new x84(1, wueVar2, context);
        x84Var.a(2131231846, rf6.M0(2131745509, null), rf6.M0(2131745511, null));
        addView(r3[0], g2i.t(-1, -2, 55, 0, 0, 0, 6));
        wueVar3 = ((e) tl6Var).resourceProvider;
        x84 x84Var2 = new x84(1, wueVar3, context);
        x84Var2.a(2131231809, rf6.M0(2131745507, null), rf6.M0(2131745508, null));
        addView(r3[1], g2i.t(-1, -2, 55, 0, 0, 0, 6));
        wueVar4 = ((e) tl6Var).resourceProvider;
        x84 x84Var3 = new x84(1, wueVar4, context);
        x84[] x84VarArr = {x84Var, x84Var2, x84Var3};
        x84Var3.a(2131231815, pm.J2(pm.S2(rf6.M0(2131745502, null), -1, 0, new zk6(this, (byte) 1), null), true, pm.M(2.6666667f), pm.M(1.0f)), rf6.M0(2131745506, null));
        addView(x84VarArr[2], g2i.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), g2i.p(0, 0, 1.0f, 119));
        k61 i4 = loa.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, g2i.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = rf6.i0(2131750439, string);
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
        x84[] x84VarArr = this.c;
        if (isEmpty) {
            x84VarArr[0].c.setText(rf6.M0(2131745511, null));
            z2 = false;
        } else {
            z2 = false;
            x84VarArr[0].c.setText(rf6.a0(null, null, 2131745510, str));
        }
        x84 x84Var = x84VarArr[2];
        if (i == 7) {
            H = rf6.M0(2131745506, null);
        } else {
            H = rf6.H(',', "SMSFee3TextDays", i);
        }
        x84Var.setSubtitle(H);
        this.a.setOnClickListener(new vh(this, str2, str4, string2, (byte) 12));
        k61 k61Var = this.b;
        k61Var.setEnabled(true);
        k61Var.setOnClickListener(null);
        if (n21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                k61Var.setVisibility(z3 ? 1 : 0);
                k61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = wj0.h().e(j, str5);
                k61Var.i(rf6.a0(null, null, 2131745496, objArr), z3, true);
                if (i == 7) {
                    H2 = rf6.M0(2131745500, null);
                } else {
                    H2 = rf6.H(',', "SMSFeePurchaseTextDays", i);
                }
                k61Var.g(H2, z3);
                k61Var.setOnClickListener(new mt0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            k61Var.setVisibility(z4 ? 1 : 0);
            k61Var.setLoading(z4);
            k61Var.setEnabled(z4);
            k61Var.i(rf6.M0(2131743326, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            k61Var.setVisibility(8);
            return;
        }
        k61Var.setVisibility(i2);
        k61Var.setLoading(true);
        ua7 ua7Var = new ua7(this, str3, str7, string2, i3, (byte) 21);
        if (!wj0.h().j()) {
            wj0.h().i.add(ua7Var);
        } else {
            ua7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zg5(this, (byte) 6), 1096);
    }
}
