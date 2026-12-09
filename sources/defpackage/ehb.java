package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ehb extends wz0 implements zu7 {
    public r94 O1;
    public final lw3 P1;
    public final lw3 Q1;
    public final FrameLayout R1;
    public final l61 S1;
    public boolean T1;
    public boolean U1;
    public u75 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final zgb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public ehb(Context context, hq5 hq5Var, vjb vjbVar, u75 u75Var) {
        super(context, null, true, true, 2, hq5Var);
        this.b2 = new zgb(this, (byte) 0);
        this.V1 = u75Var;
        G();
        O0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-15.0f);
        lw3 lw3Var = new lw3(context, kh6.M0(2131744219, null), true, false, -1, hq5Var);
        this.P1 = lw3Var;
        zgb zgbVar = new zgb(this, (byte) 1);
        kw3 kw3Var = lw3Var.d;
        kw3Var.setImeOptions(6);
        kw3Var.setOnEditorActionListener(new gz1(zgbVar, (byte) 2));
        kw3Var.setHandlesColor(-12476440);
        kw3Var.setCursorColor(-11230757);
        kw3Var.setText("https://");
        kw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(kh6.M0(2131747101, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i = nwb.o6;
        int w0 = nwb.w0(i, this.H0);
        lxb.X(textView, i, hq5Var);
        int M = bm.M(6.0f);
        int r1 = nwb.r1(0.12f, w0);
        int r12 = nwb.r1(0.15f, w0);
        pg0 i0 = nwb.i0(M, M, M, M, r1, r12, r12);
        hxb K = lxb.K(0.12f, i);
        hxb K2 = lxb.K(0.15f, i);
        textView.setBackground(i0);
        lxb.j(textView, i0, K, K2, hq5Var);
        w7f.b(textView, 0.1f, 1.5f);
        lw3Var.addView(textView, k1f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        xdb xdbVar = new xdb(this, textView, (byte) 21);
        textView.setOnClickListener(new ahb(this, xdbVar, (byte) 0));
        xdbVar.run();
        kw3Var.addTextChangedListener(new b00(this, xdbVar, (byte) 14));
        lw3 lw3Var2 = new lw3(context, kh6.M0(2131744223, null), true, false, -1, hq5Var);
        this.Q1 = lw3Var2;
        zgb zgbVar2 = new zgb(this, (byte) 1);
        kw3 kw3Var2 = lw3Var2.d;
        kw3Var2.setImeOptions(6);
        kw3Var2.setOnEditorActionListener(new gz1(zgbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        l61 l61Var = new l61(hq5Var, context, true);
        this.S1 = l61Var;
        l61Var.i(kh6.M0(2131744232, null), false, true);
        l61Var.setOnClickListener(new ygb(this, (byte) 1));
        l61Var.setEnabled(V0(lw3Var.getText().toString()));
        frameLayout.addView(l61Var, k1f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        bhb bhbVar = new bhb(this);
        bhbVar.m = false;
        bhbVar.C = false;
        bhbVar.o(t63.h);
        bhbVar.n(350L);
        this.j1.setItemAnimator(bhbVar);
        hf9 hf9Var = this.j1;
        int i2 = this.s0;
        hf9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new hs((zu7) this, context, (Object) vjbVar, (byte) 5));
        r94 r94Var = this.O1;
        if (r94Var != null) {
            r94Var.O(false);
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
    public final gf9 B0(hf9 hf9Var) {
        r94 r94Var = new r94(this.j1, getContext(), this.a, 0, true, new u7b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = r94Var;
        return r94Var;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131744229, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        zgb zgbVar = this.b2;
        bm.r(zgbVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                r94 r94Var = this.O1;
                if (r94Var != null) {
                    r94Var.O(true);
                }
            }
            bm.g3(zgbVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            r94 r94Var2 = this.O1;
            if (r94Var2 != null) {
                r94Var2.O(true);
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
        r94 r94Var = this.O1;
        if (r94Var != null) {
            r94Var.O(true);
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
            zb6 zb6Var = new zb6();
            zb6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            zb6Var.b = str;
            zb6Var.d = this.X1;
            zb6Var.e = this.f2;
            zb6Var.f = this.e2;
            this.V1.a(zb6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.y0 && this.W1 != 0) {
            wn6 wn6Var = (wn6) objArr[0];
            for (int i3 = 0; i3 < wn6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) wn6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    r94 r94Var = this.O1;
                    if (r94Var != null) {
                        r94Var.O(true);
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
        dv7.f(this.a).n(this, dv7.y0);
    }

    @Override
    public final void show() {
        super.show();
        dv7.f(this.a).b(this, dv7.y0);
        bm.g3(new zgb(this, (byte) 2), 150L);
    }
}
