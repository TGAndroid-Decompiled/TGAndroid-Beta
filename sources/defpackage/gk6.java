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
public final class gk6 extends bsa {
    public final ImageView a;
    public final o51 b;
    public final r84[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final yk6 w;

    public gk6(yk6 yk6Var, Context context) {
        super(context);
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        ysb ysbVar4;
        this.w = yk6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, gl.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, uxe.o(-1, 200));
        ub ubVar = new ub(context, (byte) 4);
        frameLayout.addView(ubVar, uxe.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = ctb.G6;
        ysbVar = ((e) yk6Var).resourceProvider;
        aub.s(imageView, i, ysbVar, PorterDuff.Mode.SRC_IN);
        int i2 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.w0(null, i2, false), 1, -1);
        wtb M = aub.M(i2);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, uxe.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        pa4 pa4Var = new pa4(context, 1, 1, (byte) 2);
        pa4Var.setStarParticlesView(ubVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = ctb.Dk;
        canvas.drawColor(yn2.f(0.5f, ctb.w0(null, i3, false), ctb.w0(null, ctb.h5, false)));
        pa4Var.setBackgroundBitmap(createBitmap);
        xu4 xu4Var = pa4Var.b;
        xu4Var.z = i3;
        xu4Var.A = ctb.Ck;
        xu4Var.b();
        frameLayout.addView(pa4Var, uxe.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131745686, null));
        of4.x(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, uxe.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        ysbVar2 = ((e) yk6Var).resourceProvider;
        r84 r84Var = new r84(1, ysbVar2, context);
        r84Var.a(2131231840, ve6.M0(2131745700, null), ve6.M0(2131745702, null));
        addView(r3[0], uxe.t(-1, -2, 55, 0, 0, 0, 6));
        ysbVar3 = ((e) yk6Var).resourceProvider;
        r84 r84Var2 = new r84(1, ysbVar3, context);
        r84Var2.a(2131231803, ve6.M0(2131745698, null), ve6.M0(2131745699, null));
        addView(r3[1], uxe.t(-1, -2, 55, 0, 0, 0, 6));
        ysbVar4 = ((e) yk6Var).resourceProvider;
        r84 r84Var3 = new r84(1, ysbVar4, context);
        r84[] r84VarArr = {r84Var, r84Var2, r84Var3};
        r84Var3.a(2131231809, gl.F2(gl.O2(ve6.M0(2131745693, null), -1, 0, new ck6(this, (byte) 1), null), true, gl.M(2.6666667f), gl.M(1.0f)), ve6.M0(2131745697, null));
        addView(r84VarArr[2], uxe.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), uxe.p(0, 0, 1.0f, 119));
        o51 i4 = nsb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, uxe.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = ve6.i0(2131750473, string);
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
        r84[] r84VarArr = this.c;
        if (isEmpty) {
            r84VarArr[0].c.setText(ve6.M0(2131745702, null));
            z2 = false;
        } else {
            z2 = false;
            r84VarArr[0].c.setText(ve6.a0(null, null, 2131745701, str));
        }
        r84 r84Var = r84VarArr[2];
        if (i == 7) {
            H = ve6.M0(2131745697, null);
        } else {
            H = ve6.H(',', "SMSFee3TextDays", i);
        }
        r84Var.setSubtitle(H);
        this.a.setOnClickListener(new bg(this, str2, str4, string2, (byte) 12));
        o51 o51Var = this.b;
        o51Var.setEnabled(true);
        o51Var.setOnClickListener(null);
        if (r11.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                o51Var.setVisibility(z3 ? 1 : 0);
                o51Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = ni0.h().e(j, str5);
                o51Var.i(ve6.a0(null, null, 2131745687, objArr), z3, true);
                if (i == 7) {
                    H2 = ve6.M0(2131745691, null);
                } else {
                    H2 = ve6.H(',', "SMSFeePurchaseTextDays", i);
                }
                o51Var.g(H2, z3);
                o51Var.setOnClickListener(new ks0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            o51Var.setVisibility(z4 ? 1 : 0);
            o51Var.setLoading(z4);
            o51Var.setEnabled(z4);
            o51Var.i(ve6.M0(2131743560, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            o51Var.setVisibility(8);
            return;
        }
        o51Var.setVisibility(i2);
        o51Var.setLoading(true);
        va7 va7Var = new va7(this, str3, str7, string2, i3, (byte) 21);
        if (!ni0.h().j()) {
            ni0.h().i.add(va7Var);
        } else {
            va7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk6.n(java.lang.String, java.lang.String, java.lang.String):void");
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
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new m45(this, (byte) 9), 1096);
    }
}
