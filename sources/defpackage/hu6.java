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
public final class hu6 extends h6b {
    public final ImageView a;
    public final z71 b;
    public final me4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final xu6 w;

    public hu6(xu6 xu6Var, Context context) {
        super(context);
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        krd krdVar4;
        this.w = xu6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, an.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, tzg.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, tzg.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231253);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = ord.A6;
        krdVar = ((e) xu6Var).resourceProvider;
        qsd.s(imageView, i, krdVar, PorterDuff.Mode.SRC_IN);
        int i2 = ord.c6;
        e4a d0 = ord.d0(ord.v0(null, i2, false), 1, -1);
        msd M = qsd.M(i2);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, tzg.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        qg4 qg4Var = new qg4(context, 1, 1, (byte) 2);
        qg4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = ord.vk;
        canvas.drawColor(gr2.f(0.5f, ord.v0(null, i3, false), ord.v0(null, ord.b5, false)));
        qg4Var.setBackgroundBitmap(createBitmap);
        a25 a25Var = qg4Var.b;
        a25Var.z = i3;
        a25Var.A = ord.uk;
        a25Var.b();
        frameLayout.addView(qg4Var, tzg.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131745528, null));
        kl4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        krdVar2 = ((e) xu6Var).resourceProvider;
        me4 me4Var = new me4(1, krdVar2, context);
        me4Var.a(2131231846, qo6.M0(2131745542, null), qo6.M0(2131745544, null));
        addView(r3[0], tzg.t(-1, -2, 55, 0, 0, 0, 6));
        krdVar3 = ((e) xu6Var).resourceProvider;
        me4 me4Var2 = new me4(1, krdVar3, context);
        me4Var2.a(2131231809, qo6.M0(2131745540, null), qo6.M0(2131745541, null));
        addView(r3[1], tzg.t(-1, -2, 55, 0, 0, 0, 6));
        krdVar4 = ((e) xu6Var).resourceProvider;
        me4 me4Var3 = new me4(1, krdVar4, context);
        me4[] me4VarArr = {me4Var, me4Var2, me4Var3};
        me4Var3.a(2131231815, an.J2(an.S2(qo6.M0(2131745535, null), -1, 0, new du6(this, (byte) 1), null), true, an.M(2.6666667f), an.M(1.0f)), qo6.M0(2131745539, null));
        addView(me4VarArr[2], tzg.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), tzg.p(0, 0, 1.0f, 119));
        z71 g = ayb.g(24, null, context, true);
        this.b = g;
        g.setLoading(true);
        addView(g, tzg.t(-1, 48, 7, 0, 16, 0, 16));
    }

    @Override
    public final void f() {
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
        String i0 = qo6.i0(2131750439, string);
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
        me4[] me4VarArr = this.c;
        if (isEmpty) {
            me4VarArr[0].c.setText(qo6.M0(2131745544, null));
            z2 = false;
        } else {
            z2 = false;
            me4VarArr[0].c.setText(qo6.a0(null, null, 2131745543, str));
        }
        me4 me4Var = me4VarArr[2];
        if (i == 7) {
            H = qo6.M0(2131745539, null);
        } else {
            H = qo6.H(',', "SMSFee3TextDays", i);
        }
        me4Var.setSubtitle(H);
        this.a.setOnClickListener(new wh(this, str2, str4, string2, (byte) 12));
        z71 z71Var = this.b;
        z71Var.setEnabled(true);
        z71Var.setOnClickListener(null);
        if (a41.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                z71Var.setVisibility(z3 ? 1 : 0);
                z71Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = vk0.h().e(j, str5);
                z71Var.i(qo6.a0(null, null, 2131745529, objArr), z3, true);
                if (i == 7) {
                    H2 = qo6.M0(2131745533, null);
                } else {
                    H2 = qo6.H(',', "SMSFeePurchaseTextDays", i);
                }
                z71Var.g(H2, z3);
                z71Var.setOnClickListener(new vu0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            z71Var.setVisibility(z4 ? 1 : 0);
            z71Var.setLoading(z4);
            z71Var.setEnabled(z4);
            z71Var.i(qo6.M0(2131743362, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            z71Var.setVisibility(8);
            return;
        }
        z71Var.setVisibility(i2);
        z71Var.setLoading(true);
        tk7 tk7Var = new tk7(this, str3, str7, string2, i3, (byte) 21);
        if (!vk0.h().j()) {
            vk0.h().i.add(tk7Var);
        } else {
            tk7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new lk5(this, (byte) 7), 1096);
    }
}
