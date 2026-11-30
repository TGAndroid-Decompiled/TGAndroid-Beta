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
public final class ei6 extends ppa {
    public final ImageView a;
    public final d51 b;
    public final t74[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final vi6 w;

    public ei6(vi6 vi6Var, Context context) {
        super(context);
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        this.w = vi6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, gl.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, que.o(-1, 200));
        ub ubVar = new ub(context, (byte) 4);
        frameLayout.addView(ubVar, que.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = pqb.G6;
        kqbVar = ((e) vi6Var).resourceProvider;
        nrb.s(imageView, i, kqbVar, PorterDuff.Mode.SRC_IN);
        int i2 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.w0(null, i2, false), 1, -1);
        jrb M = nrb.M(i2);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, que.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        r94 r94Var = new r94(context, 1, 1, (byte) 2);
        r94Var.setStarParticlesView(ubVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = pqb.Dk;
        canvas.drawColor(en2.f(0.5f, pqb.w0(null, i3, false), pqb.w0(null, pqb.h5, false)));
        r94Var.setBackgroundBitmap(createBitmap);
        vt4 vt4Var = r94Var.b;
        vt4Var.z = i3;
        vt4Var.A = pqb.Ck;
        vt4Var.b();
        frameLayout.addView(r94Var, que.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131745686, null));
        me4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, que.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        kqbVar2 = ((e) vi6Var).resourceProvider;
        t74 t74Var = new t74(1, kqbVar2, context);
        t74Var.a(2131231840, sc6.M0(2131745700, null), sc6.M0(2131745702, null));
        addView(r3[0], que.t(-1, -2, 55, 0, 0, 0, 6));
        kqbVar3 = ((e) vi6Var).resourceProvider;
        t74 t74Var2 = new t74(1, kqbVar3, context);
        t74Var2.a(2131231803, sc6.M0(2131745698, null), sc6.M0(2131745699, null));
        addView(r3[1], que.t(-1, -2, 55, 0, 0, 0, 6));
        kqbVar4 = ((e) vi6Var).resourceProvider;
        t74 t74Var3 = new t74(1, kqbVar4, context);
        t74[] t74VarArr = {t74Var, t74Var2, t74Var3};
        t74Var3.a(2131231809, gl.F2(gl.O2(sc6.M0(2131745693, null), -1, 0, new zh6(this, (byte) 1), null), true, gl.M(2.6666667f), gl.M(1.0f)), sc6.M0(2131745697, null));
        addView(t74VarArr[2], que.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), que.p(0, 0, 1.0f, 119));
        d51 i4 = mqb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, que.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = sc6.i0(2131750473, string);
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
        t74[] t74VarArr = this.c;
        if (isEmpty) {
            t74VarArr[0].c.setText(sc6.M0(2131745702, null));
            z2 = false;
        } else {
            z2 = false;
            t74VarArr[0].c.setText(sc6.a0(null, null, 2131745701, str));
        }
        t74 t74Var = t74VarArr[2];
        if (i == 7) {
            H = sc6.M0(2131745697, null);
        } else {
            H = sc6.H(',', "SMSFee3TextDays", i);
        }
        t74Var.setSubtitle(H);
        this.a.setOnClickListener(new bg(this, str2, str4, string2, (byte) 12));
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
                d51Var.i(sc6.a0(null, null, 2131745687, objArr), z3, true);
                if (i == 7) {
                    H2 = sc6.M0(2131745691, null);
                } else {
                    H2 = sc6.H(',', "SMSFeePurchaseTextDays", i);
                }
                d51Var.g(H2, z3);
                d51Var.setOnClickListener(new yr0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            d51Var.setVisibility(z4 ? 1 : 0);
            d51Var.setLoading(z4);
            d51Var.setEnabled(z4);
            d51Var.i(sc6.M0(2131743560, null), z4, true);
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
        s87 s87Var = new s87(this, str3, str7, string2, i3, (byte) 20);
        if (!di0.h().j()) {
            di0.h().i.add(s87Var);
        } else {
            s87Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new t25(this, (byte) 9), 1096);
    }
}
