package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class sib extends wz0 implements nv7 {
    public ga4 O1;
    public final zw3 P1;
    public final zw3 Q1;
    public final FrameLayout R1;
    public final o61 S1;
    public boolean T1;
    public boolean U1;
    public l85 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final oib b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public sib(Context context, dr5 dr5Var, jlb jlbVar, l85 l85Var) {
        super(context, null, true, true, 2, dr5Var);
        this.b2 = new oib(this, (byte) 0);
        this.V1 = l85Var;
        G();
        O0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-15.0f);
        zw3 zw3Var = new zw3(context, hi6.M0(2131744189, null), true, false, -1, dr5Var);
        this.P1 = zw3Var;
        zw3Var.d(new oib(this, (byte) 1));
        yw3 yw3Var = zw3Var.d;
        yw3Var.setHandlesColor(-12476440);
        yw3Var.setCursorColor(-11230757);
        yw3Var.setText("https://");
        yw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(hi6.M0(2131747077, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i = cyb.i6;
        int u0 = cyb.u0(i, this.H0);
        ezb.X(textView, i, dr5Var);
        int M = bm.M(6.0f);
        int p1 = cyb.p1(0.12f, u0);
        int p12 = cyb.p1(0.15f, u0);
        wv9 g0 = cyb.g0(M, M, M, M, p1, p12, p12);
        azb K = ezb.K(0.12f, i);
        azb K2 = ezb.K(0.15f, i);
        textView.setBackground(g0);
        ezb.j(textView, g0, K, K2, dr5Var);
        r9f.b(textView, 0.1f, 1.5f);
        zw3Var.addView(textView, h3f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        seb sebVar = new seb(this, textView, (byte) 21);
        textView.setOnClickListener(new ky8(this, sebVar, (byte) 28));
        sebVar.run();
        yw3Var.addTextChangedListener(new b00(this, sebVar, (byte) 14));
        zw3 zw3Var2 = new zw3(context, hi6.M0(2131744193, null), true, false, -1, dr5Var);
        this.Q1 = zw3Var2;
        zw3Var2.d(new oib(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        o61 o61Var = new o61(dr5Var, context, true);
        this.S1 = o61Var;
        o61Var.i(hi6.M0(2131744202, null), false, true);
        o61Var.setOnClickListener(new nib(this, (byte) 1));
        o61Var.setEnabled(V0(zw3Var.getText().toString()));
        frameLayout.addView(o61Var, h3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        pib pibVar = new pib(this);
        pibVar.m = false;
        pibVar.C = false;
        pibVar.o(f73.h);
        pibVar.n(350L);
        this.j1.setItemAnimator(pibVar);
        dg9 dg9Var = this.j1;
        int i2 = this.s0;
        dg9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new is((nv7) this, context, (Object) jlbVar, (byte) 5));
        ga4 ga4Var = this.O1;
        if (ga4Var != null) {
            ga4Var.O(false);
        }
    }

    public static boolean W0(TLRPC.WebPage webPage) {
        if (!(webPage instanceof TLRPC.TL_webPagePending)) {
            if (!TextUtils.isEmpty(webPage.title) || !TextUtils.isEmpty(webPage.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        ga4 ga4Var = new ga4(this.j1, getContext(), this.a, 0, true, new f9b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = ga4Var;
        return ga4Var;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131744199, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        oib oibVar = this.b2;
        bm.r(oibVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                ga4 ga4Var = this.O1;
                if (ga4Var != null) {
                    ga4Var.O(true);
                }
            }
            bm.g3(oibVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            ga4 ga4Var2 = this.O1;
            if (ga4Var2 != null) {
                ga4Var2.O(true);
            }
        }
        this.S1.setEnabled(V0);
    }

    public final void U0() {
        this.Y1 = false;
        this.X1 = null;
        if (this.Z1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
            this.Z1 = 0;
        }
        ga4 ga4Var = this.O1;
        if (ga4Var != null) {
            ga4Var.O(true);
        }
    }

    public final boolean V0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Pattern pattern = this.c2;
        if (pattern == null) {
            pattern = Pattern.compile("((https?)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?]?.+)");
            this.c2 = pattern;
        }
        return pattern.matcher(str).find();
    }

    public final void X0() {
        String str;
        if (!this.S1.e0) {
            return;
        }
        if (this.V1 != null) {
            wc6 wc6Var = new wc6();
            wc6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            wc6Var.b = str;
            wc6Var.d = this.X1;
            wc6Var.e = this.f2;
            wc6Var.f = this.e2;
            this.V1.a(wc6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.y0 && this.W1 != 0) {
            to6 to6Var = (to6) objArr[0];
            for (int i3 = 0; i3 < to6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) to6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    ga4 ga4Var = this.O1;
                    if (ga4Var != null) {
                        ga4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        bm.w1(this.P1.d);
        bm.w1(this.Q1.d);
        super.dismiss();
        rv7.f(this.a).n(this, rv7.y0);
    }

    @Override
    public final void show() {
        super.show();
        rv7.f(this.a).b(this, rv7.y0);
        bm.g3(new oib(this, (byte) 2), 150L);
    }
}
