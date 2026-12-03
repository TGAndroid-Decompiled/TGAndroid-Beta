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
public final class bl6 extends vsa {
    public final ImageView a;
    public final b61 b;
    public final m94[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final tl6 w;

    public bl6(tl6 tl6Var, Context context) {
        super(context);
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        this.w = tl6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, pl.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, sye.o(-1, 200));
        vb vbVar = new vb(context, (byte) 4);
        frameLayout.addView(vbVar, sye.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = wtb.G6;
        stbVar = ((e) tl6Var).resourceProvider;
        uub.s(imageView, i, stbVar, PorterDuff.Mode.SRC_IN);
        int i2 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.w0(null, i2, false), 1, -1);
        qub M = uub.M(i2);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, sye.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        jb4 jb4Var = new jb4(context, 1, 1, (byte) 2);
        jb4Var.setStarParticlesView(vbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = wtb.Dk;
        canvas.drawColor(mo2.f(0.5f, wtb.w0(null, i3, false), wtb.w0(null, wtb.h5, false)));
        jb4Var.setBackgroundBitmap(createBitmap);
        rv4 rv4Var = jb4Var.b;
        rv4Var.z = i3;
        rv4Var.A = wtb.Ck;
        rv4Var.b();
        frameLayout.addView(jb4Var, sye.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131745678, null));
        zt2.t(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, sye.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        stbVar2 = ((e) tl6Var).resourceProvider;
        m94 m94Var = new m94(1, stbVar2, context);
        m94Var.a(2131231840, qf6.M0(2131745692, null), qf6.M0(2131745694, null));
        addView(r3[0], sye.t(-1, -2, 55, 0, 0, 0, 6));
        stbVar3 = ((e) tl6Var).resourceProvider;
        m94 m94Var2 = new m94(1, stbVar3, context);
        m94Var2.a(2131231803, qf6.M0(2131745690, null), qf6.M0(2131745691, null));
        addView(r3[1], sye.t(-1, -2, 55, 0, 0, 0, 6));
        stbVar4 = ((e) tl6Var).resourceProvider;
        m94 m94Var3 = new m94(1, stbVar4, context);
        m94[] m94VarArr = {m94Var, m94Var2, m94Var3};
        m94Var3.a(2131231809, pl.G2(pl.P2(qf6.M0(2131745685, null), -1, 0, new xk6(this, (byte) 1), null), true, pl.M(2.6666667f), pl.M(1.0f)), qf6.M0(2131745689, null));
        addView(m94VarArr[2], sye.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), sye.p(0, 0, 1.0f, 119));
        b61 i4 = zzb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, sye.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = qf6.i0(2131750473, string);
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
        m94[] m94VarArr = this.c;
        if (isEmpty) {
            m94VarArr[0].c.setText(qf6.M0(2131745694, null));
            z2 = false;
        } else {
            z2 = false;
            m94VarArr[0].c.setText(qf6.a0(null, null, 2131745693, str));
        }
        m94 m94Var = m94VarArr[2];
        if (i == 7) {
            H = qf6.M0(2131745689, null);
        } else {
            H = qf6.H(',', "SMSFee3TextDays", i);
        }
        m94Var.setSubtitle(H);
        this.a.setOnClickListener(new kg(this, str2, str4, string2, (byte) 12));
        b61 b61Var = this.b;
        b61Var.setEnabled(true);
        b61Var.setOnClickListener(null);
        if (e21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                b61Var.setVisibility(z3 ? 1 : 0);
                b61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = bj0.h().e(j, str5);
                b61Var.i(qf6.a0(null, null, 2131745679, objArr), z3, true);
                if (i == 7) {
                    H2 = qf6.M0(2131745683, null);
                } else {
                    H2 = qf6.H(',', "SMSFeePurchaseTextDays", i);
                }
                b61Var.g(H2, z3);
                b61Var.setOnClickListener(new xs0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            b61Var.setVisibility(z4 ? 1 : 0);
            b61Var.setLoading(z4);
            b61Var.setEnabled(z4);
            b61Var.i(qf6.M0(2131743551, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            b61Var.setVisibility(8);
            return;
        }
        b61Var.setVisibility(i2);
        b61Var.setLoading(true);
        ob7 ob7Var = new ob7(this, str3, str7, string2, i3, (byte) 21);
        if (!bj0.h().j()) {
            bj0.h().i.add(ob7Var);
        } else {
            ob7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new h55(this, (byte) 9), 1096);
    }
}
