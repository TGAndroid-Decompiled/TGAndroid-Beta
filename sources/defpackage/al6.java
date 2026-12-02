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
public final class al6 extends vsa {
    public final ImageView a;
    public final a61 b;
    public final l94[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final sl6 w;

    public al6(sl6 sl6Var, Context context) {
        super(context);
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        this.w = sl6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, ol.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, tye.o(-1, 200));
        vb vbVar = new vb(context, (byte) 4);
        frameLayout.addView(vbVar, tye.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = xtb.G6;
        stbVar = ((e) sl6Var).resourceProvider;
        vub.s(imageView, i, stbVar, PorterDuff.Mode.SRC_IN);
        int i2 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.w0(null, i2, false), 1, -1);
        rub M = vub.M(i2);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, tye.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        jb4 jb4Var = new jb4(context, 1, 1, (byte) 2);
        jb4Var.setStarParticlesView(vbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = xtb.Dk;
        canvas.drawColor(lo2.f(0.5f, xtb.w0(null, i3, false), xtb.w0(null, xtb.h5, false)));
        jb4Var.setBackgroundBitmap(createBitmap);
        qv4 qv4Var = jb4Var.b;
        qv4Var.z = i3;
        qv4Var.A = xtb.Ck;
        qv4Var.b();
        frameLayout.addView(jb4Var, tye.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131745681, null));
        jg4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, tye.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        stbVar2 = ((e) sl6Var).resourceProvider;
        l94 l94Var = new l94(1, stbVar2, context);
        l94Var.a(2131231840, pf6.M0(2131745695, null), pf6.M0(2131745697, null));
        addView(r3[0], tye.t(-1, -2, 55, 0, 0, 0, 6));
        stbVar3 = ((e) sl6Var).resourceProvider;
        l94 l94Var2 = new l94(1, stbVar3, context);
        l94Var2.a(2131231803, pf6.M0(2131745693, null), pf6.M0(2131745694, null));
        addView(r3[1], tye.t(-1, -2, 55, 0, 0, 0, 6));
        stbVar4 = ((e) sl6Var).resourceProvider;
        l94 l94Var3 = new l94(1, stbVar4, context);
        l94[] l94VarArr = {l94Var, l94Var2, l94Var3};
        l94Var3.a(2131231809, ol.F2(ol.O2(pf6.M0(2131745688, null), -1, 0, new wk6(this, (byte) 1), null), true, ol.M(2.6666667f), ol.M(1.0f)), pf6.M0(2131745692, null));
        addView(l94VarArr[2], tye.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), tye.p(0, 0, 1.0f, 119));
        a61 i4 = utb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, tye.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = pf6.i0(2131750473, string);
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
        l94[] l94VarArr = this.c;
        if (isEmpty) {
            l94VarArr[0].c.setText(pf6.M0(2131745697, null));
            z2 = false;
        } else {
            z2 = false;
            l94VarArr[0].c.setText(pf6.a0(null, null, 2131745696, str));
        }
        l94 l94Var = l94VarArr[2];
        if (i == 7) {
            H = pf6.M0(2131745692, null);
        } else {
            H = pf6.H(',', "SMSFee3TextDays", i);
        }
        l94Var.setSubtitle(H);
        this.a.setOnClickListener(new jg(this, str2, str4, string2, (byte) 12));
        a61 a61Var = this.b;
        a61Var.setEnabled(true);
        a61Var.setOnClickListener(null);
        if (d21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                a61Var.setVisibility(z3 ? 1 : 0);
                a61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = aj0.h().e(j, str5);
                a61Var.i(pf6.a0(null, null, 2131745682, objArr), z3, true);
                if (i == 7) {
                    H2 = pf6.M0(2131745686, null);
                } else {
                    H2 = pf6.H(',', "SMSFeePurchaseTextDays", i);
                }
                a61Var.g(H2, z3);
                a61Var.setOnClickListener(new ws0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            a61Var.setVisibility(z4 ? 1 : 0);
            a61Var.setLoading(z4);
            a61Var.setEnabled(z4);
            a61Var.i(pf6.M0(2131743554, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            a61Var.setVisibility(8);
            return;
        }
        a61Var.setVisibility(i2);
        a61Var.setLoading(true);
        ob7 ob7Var = new ob7(this, str3, str7, string2, i3, (byte) 21);
        if (!aj0.h().j()) {
            aj0.h().i.add(ob7Var);
        } else {
            ob7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new g55(this, (byte) 9), 1096);
    }
}
