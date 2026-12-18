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
public final class dt6 extends r4b {
    public final ImageView a;
    public final f71 b;
    public final od4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final ut6 w;

    public dt6(ut6 ut6Var, Context context) {
        super(context);
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        this.w = ut6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, cm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, zdf.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, zdf.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231252);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = j6c.A6;
        f6cVar = ((e) ut6Var).resourceProvider;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.SRC_IN);
        int i2 = j6c.c6;
        w2a c0 = j6c.c0(j6c.v0(null, i2, false), 1, -1);
        i7c M = m7c.M(i2);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, null);
        frameLayout.addView(imageView, zdf.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        tf4 tf4Var = new tf4(context, 1, 1, (byte) 2);
        tf4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = j6c.vk;
        canvas.drawColor(lq2.f(0.5f, j6c.v0(null, i3, false), j6c.v0(null, j6c.b5, false)));
        tf4Var.setBackgroundBitmap(createBitmap);
        b15 b15Var = tf4Var.b;
        b15Var.z = i3;
        b15Var.A = j6c.uk;
        b15Var.b();
        frameLayout.addView(tf4Var, zdf.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131745570, null));
        nk4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        f6cVar2 = ((e) ut6Var).resourceProvider;
        od4 od4Var = new od4(1, f6cVar2, context);
        od4Var.a(2131231845, on6.M0(2131745584, null), on6.M0(2131745586, null));
        addView(r3[0], zdf.t(-1, -2, 55, 0, 0, 0, 6));
        f6cVar3 = ((e) ut6Var).resourceProvider;
        od4 od4Var2 = new od4(1, f6cVar3, context);
        od4Var2.a(2131231808, on6.M0(2131745582, null), on6.M0(2131745583, null));
        addView(r3[1], zdf.t(-1, -2, 55, 0, 0, 0, 6));
        f6cVar4 = ((e) ut6Var).resourceProvider;
        od4 od4Var3 = new od4(1, f6cVar4, context);
        od4[] od4VarArr = {od4Var, od4Var2, od4Var3};
        od4Var3.a(2131231814, cm.H2(cm.Q2(on6.M0(2131745577, null), -1, 0, new zs6(this, (byte) 1), null), true, cm.M(2.6666667f), cm.M(1.0f)), on6.M0(2131745581, null));
        addView(od4VarArr[2], zdf.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), zdf.p(0, 0, 1.0f, 119));
        f71 f = cyb.f(24, null, context, true);
        this.b = f;
        f.setLoading(true);
        addView(f, zdf.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = on6.i0(2131750475, string);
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
        od4[] od4VarArr = this.c;
        if (isEmpty) {
            od4VarArr[0].c.setText(on6.M0(2131745586, null));
            z2 = false;
        } else {
            z2 = false;
            od4VarArr[0].c.setText(on6.a0(null, null, 2131745585, str));
        }
        od4 od4Var = od4VarArr[2];
        if (i == 7) {
            H = on6.M0(2131745581, null);
        } else {
            H = on6.H(',', "SMSFee3TextDays", i);
        }
        od4Var.setSubtitle(H);
        this.a.setOnClickListener(new xg(this, str2, str4, string2, (byte) 12));
        f71 f71Var = this.b;
        f71Var.setEnabled(true);
        f71Var.setOnClickListener(null);
        if (g31.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                f71Var.setVisibility(z3 ? 1 : 0);
                f71Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = yj0.h().e(j, str5);
                f71Var.i(on6.a0(null, null, 2131745571, objArr), z3, true);
                if (i == 7) {
                    H2 = on6.M0(2131745575, null);
                } else {
                    H2 = on6.H(',', "SMSFeePurchaseTextDays", i);
                }
                f71Var.g(H2, z3);
                f71Var.setOnClickListener(new vt0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            f71Var.setVisibility(z4 ? 1 : 0);
            f71Var.setLoading(z4);
            f71Var.setEnabled(z4);
            f71Var.i(on6.M0(2131743435, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            f71Var.setVisibility(8);
            return;
        }
        f71Var.setVisibility(i2);
        f71Var.setLoading(true);
        tj7 tj7Var = new tj7(this, str3, str7, string2, i3, (byte) 21);
        if (!yj0.h().j()) {
            yj0.h().i.add(tj7Var);
        } else {
            tj7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new ic5(this, (byte) 9), 1096);
    }
}
