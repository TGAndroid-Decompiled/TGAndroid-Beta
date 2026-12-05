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
public final class ml6 extends hua {
    public final ImageView a;
    public final b61 b;
    public final l94[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final dm6 w;

    public ml6(dm6 dm6Var, Context context) {
        super(context);
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        this.w = dm6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, pl.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, j0f.o(-1, 200));
        vb vbVar = new vb(context, (byte) 4);
        frameLayout.addView(vbVar, j0f.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = lvb.G6;
        hvbVar = ((e) dm6Var).resourceProvider;
        jwb.s(imageView, i, hvbVar, PorterDuff.Mode.SRC_IN);
        int i2 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.w0(null, i2, false), 1, -1);
        fwb M = jwb.M(i2);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, j0f.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        ib4 ib4Var = new ib4(context, 1, 1, (byte) 2);
        ib4Var.setStarParticlesView(vbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = lvb.Dk;
        canvas.drawColor(mo2.f(0.5f, lvb.w0(null, i3, false), lvb.w0(null, lvb.h5, false)));
        ib4Var.setBackgroundBitmap(createBitmap);
        zv4 zv4Var = ib4Var.b;
        zv4Var.z = i3;
        zv4Var.A = lvb.Ck;
        zv4Var.b();
        frameLayout.addView(ib4Var, j0f.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131745638, null));
        tg4.x(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, j0f.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        hvbVar2 = ((e) dm6Var).resourceProvider;
        l94 l94Var = new l94(1, hvbVar2, context);
        l94Var.a(2131231840, ag6.M0(2131745652, null), ag6.M0(2131745654, null));
        addView(r3[0], j0f.t(-1, -2, 55, 0, 0, 0, 6));
        hvbVar3 = ((e) dm6Var).resourceProvider;
        l94 l94Var2 = new l94(1, hvbVar3, context);
        l94Var2.a(2131231803, ag6.M0(2131745650, null), ag6.M0(2131745651, null));
        addView(r3[1], j0f.t(-1, -2, 55, 0, 0, 0, 6));
        hvbVar4 = ((e) dm6Var).resourceProvider;
        l94 l94Var3 = new l94(1, hvbVar4, context);
        l94[] l94VarArr = {l94Var, l94Var2, l94Var3};
        l94Var3.a(2131231809, pl.G2(pl.P2(ag6.M0(2131745645, null), -1, 0, new hl6(this, (byte) 1), null), true, pl.M(2.6666667f), pl.M(1.0f)), ag6.M0(2131745649, null));
        addView(l94VarArr[2], j0f.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), j0f.p(0, 0, 1.0f, 119));
        b61 i4 = wub.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, j0f.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = ag6.i0(2131750473, string);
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
            l94VarArr[0].c.setText(ag6.M0(2131745654, null));
            z2 = false;
        } else {
            z2 = false;
            l94VarArr[0].c.setText(ag6.a0(null, null, 2131745653, str));
        }
        l94 l94Var = l94VarArr[2];
        if (i == 7) {
            H = ag6.M0(2131745649, null);
        } else {
            H = ag6.H(',', "SMSFee3TextDays", i);
        }
        l94Var.setSubtitle(H);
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
                b61Var.i(ag6.a0(null, null, 2131745639, objArr), z3, true);
                if (i == 7) {
                    H2 = ag6.M0(2131745643, null);
                } else {
                    H2 = ag6.H(',', "SMSFeePurchaseTextDays", i);
                }
                b61Var.g(H2, z3);
                b61Var.setOnClickListener(new xs0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            b61Var.setVisibility(z4 ? 1 : 0);
            b61Var.setLoading(z4);
            b61Var.setEnabled(z4);
            b61Var.i(ag6.M0(2131743509, null), z4, true);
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
        zb7 zb7Var = new zb7(this, str3, str7, string2, i3, (byte) 21);
        if (!bj0.h().j()) {
            bj0.h().i.add(zb7Var);
        } else {
            zb7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new p55(this, (byte) 9), 1096);
    }
}
