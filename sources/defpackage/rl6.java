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
public final class rl6 extends qua {
    public final ImageView a;
    public final g61 b;
    public final p94[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final im6 w;

    public rl6(im6 im6Var, Context context) {
        super(context);
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        this.w = im6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, ul.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, n0f.o(-1, 200));
        xb xbVar = new xb(context, (byte) 4);
        frameLayout.addView(xbVar, n0f.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = svb.G6;
        nvbVar = ((e) im6Var).resourceProvider;
        qwb.s(imageView, i, nvbVar, PorterDuff.Mode.SRC_IN);
        int i2 = svb.i6;
        kg0 f0 = svb.f0(svb.x0(null, i2, false), 1, -1);
        mwb M = qwb.M(i2);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, n0f.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        mb4 mb4Var = new mb4(context, 1, 1, (byte) 2);
        mb4Var.setStarParticlesView(xbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = svb.Bk;
        canvas.drawColor(qo2.f(0.5f, svb.x0(null, i3, false), svb.x0(null, svb.h5, false)));
        mb4Var.setBackgroundBitmap(createBitmap);
        ew4 ew4Var = mb4Var.b;
        ew4Var.z = i3;
        ew4Var.A = svb.Ak;
        ew4Var.b();
        frameLayout.addView(mb4Var, n0f.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131745639, null));
        xg4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        nvbVar2 = ((e) im6Var).resourceProvider;
        p94 p94Var = new p94(1, nvbVar2, context);
        p94Var.a(2131231840, fg6.M0(2131745653, null), fg6.M0(2131745655, null));
        addView(r3[0], n0f.t(-1, -2, 55, 0, 0, 0, 6));
        nvbVar3 = ((e) im6Var).resourceProvider;
        p94 p94Var2 = new p94(1, nvbVar3, context);
        p94Var2.a(2131231803, fg6.M0(2131745651, null), fg6.M0(2131745652, null));
        addView(r3[1], n0f.t(-1, -2, 55, 0, 0, 0, 6));
        nvbVar4 = ((e) im6Var).resourceProvider;
        p94 p94Var3 = new p94(1, nvbVar4, context);
        p94[] p94VarArr = {p94Var, p94Var2, p94Var3};
        p94Var3.a(2131231809, ul.G2(ul.P2(fg6.M0(2131745646, null), -1, 0, new ml6(this, (byte) 1), null), true, ul.M(2.6666667f), ul.M(1.0f)), fg6.M0(2131745650, null));
        addView(p94VarArr[2], n0f.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), n0f.p(0, 0, 1.0f, 119));
        g61 i4 = pvb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, n0f.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = fg6.i0(2131750474, string);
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
        p94[] p94VarArr = this.c;
        if (isEmpty) {
            p94VarArr[0].c.setText(fg6.M0(2131745655, null));
            z2 = false;
        } else {
            z2 = false;
            p94VarArr[0].c.setText(fg6.a0(null, null, 2131745654, str));
        }
        p94 p94Var = p94VarArr[2];
        if (i == 7) {
            H = fg6.M0(2131745650, null);
        } else {
            H = fg6.H(',', "SMSFee3TextDays", i);
        }
        p94Var.setSubtitle(H);
        this.a.setOnClickListener(new qg(this, str2, str4, string2, (byte) 12));
        g61 g61Var = this.b;
        g61Var.setEnabled(true);
        g61Var.setOnClickListener(null);
        if (j21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                g61Var.setVisibility(z3 ? 1 : 0);
                g61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = gj0.h().e(j, str5);
                g61Var.i(fg6.a0(null, null, 2131745640, objArr), z3, true);
                if (i == 7) {
                    H2 = fg6.M0(2131745644, null);
                } else {
                    H2 = fg6.H(',', "SMSFeePurchaseTextDays", i);
                }
                g61Var.g(H2, z3);
                g61Var.setOnClickListener(new ct0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            g61Var.setVisibility(z4 ? 1 : 0);
            g61Var.setLoading(z4);
            g61Var.setEnabled(z4);
            g61Var.i(fg6.M0(2131743510, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            g61Var.setVisibility(8);
            return;
        }
        g61Var.setVisibility(i2);
        g61Var.setLoading(true);
        hc7 hc7Var = new hc7(this, str3, str7, string2, i3, (byte) 21);
        if (!gj0.h().j()) {
            gj0.h().i.add(hc7Var);
        } else {
            hc7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new v55(this, (byte) 9), 1096);
    }
}
