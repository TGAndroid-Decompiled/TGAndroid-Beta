package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class srb extends j11 implements r28 {
    public pe4 R1;
    public final t04 S1;
    public final t04 T1;
    public final FrameLayout U1;
    public final d81 V1;
    public boolean W1;
    public boolean X1;
    public fe5 Y1;
    public long Z1;
    public TLRPC.WebPage a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final orb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public srb(Context context, bx5 bx5Var, jub jubVar, fe5 fe5Var) {
        super(context, null, true, true, 2, bx5Var);
        this.e2 = new orb(this, (byte) 0);
        this.Y1 = fe5Var;
        E();
        P0();
        this.B1 = cn.M(4.0f);
        this.C1 = cn.M(-15.0f);
        t04 t04Var = new t04(context, uo6.M0(2131744082, null), true, false, -1, bx5Var);
        this.S1 = t04Var;
        t04Var.d(new orb(this, (byte) 1));
        s04 s04Var = t04Var.d;
        s04Var.setHandlesColor(-12476440);
        s04Var.setCursorColor(-11230757);
        s04Var.setText("https://");
        s04Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131747000, null));
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView.setGravity(17);
        int i = d7c.i6;
        int u0 = d7c.u0(i, this.K0);
        f8c.X(textView, i, bx5Var);
        int M = cn.M(6.0f);
        int q1 = d7c.q1(0.12f, u0);
        int q12 = d7c.q1(0.15f, u0);
        k3a h0 = d7c.h0(M, M, M, M, q1, q12, q12);
        b8c K = f8c.K(0.12f, i);
        b8c K2 = f8c.K(0.15f, i);
        textView.setBackground(h0);
        f8c.j(textView, h0, K, K2, bx5Var);
        slf.b(textView, 0.1f, 1.5f);
        t04Var.addView(textView, eff.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        epb epbVar = new epb(this, textView, (byte) 13);
        textView.setOnClickListener(new t59(this, epbVar, (byte) 28));
        epbVar.run();
        s04Var.addTextChangedListener(new h10(this, epbVar, (byte) 14));
        t04 t04Var2 = new t04(context, uo6.M0(2131744086, null), true, false, -1, bx5Var);
        this.T1 = t04Var2;
        t04Var2.d(new orb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        d81 d81Var = new d81(bx5Var, context, true);
        this.V1 = d81Var;
        d81Var.i(uo6.M0(2131744095, null), false, true);
        d81Var.setOnClickListener(new nrb(this, (byte) 1));
        d81Var.setEnabled(W0(t04Var.getText().toString()));
        frameLayout.addView(d81Var, eff.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        prb prbVar = new prb(this);
        prbVar.m = false;
        prbVar.C = false;
        prbVar.o(k93.h);
        prbVar.n(350L);
        this.m1.setItemAnimator(prbVar);
        un9 un9Var = this.m1;
        int i2 = this.v0;
        un9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new kt((r28) this, context, (Object) jubVar, (byte) 5));
        pe4 pe4Var = this.R1;
        if (pe4Var != null) {
            pe4Var.O(false);
        }
    }

    public static boolean X0(TLRPC.WebPage webPage) {
        if (!(webPage instanceof TLRPC.TL_webPagePending)) {
            if (!TextUtils.isEmpty(webPage.title) || !TextUtils.isEmpty(webPage.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        pe4 pe4Var = new pe4(this.m1, getContext(), this.a, 0, true, new aib(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = pe4Var;
        return pe4Var;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131744092, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        orb orbVar = this.e2;
        cn.r(orbVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                pe4 pe4Var = this.R1;
                if (pe4Var != null) {
                    pe4Var.O(true);
                }
            }
            cn.h3(orbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            pe4 pe4Var2 = this.R1;
            if (pe4Var2 != null) {
                pe4Var2.O(true);
            }
        }
        this.V1.setEnabled(W0);
    }

    public final void V0() {
        this.b2 = false;
        this.a2 = null;
        if (this.c2 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
            this.c2 = 0;
        }
        pe4 pe4Var = this.R1;
        if (pe4Var != null) {
            pe4Var.O(true);
        }
    }

    public final boolean W0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Pattern pattern = this.f2;
        if (pattern == null) {
            pattern = Pattern.compile("((https?)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?]?.+)");
            this.f2 = pattern;
        }
        return pattern.matcher(str).find();
    }

    public final void Y0() {
        String str;
        if (!this.V1.h0) {
            return;
        }
        if (this.Y1 != null) {
            kj6 kj6Var = new kj6();
            kj6Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            kj6Var.b = str;
            kj6Var.d = this.a2;
            kj6Var.e = this.i2;
            kj6Var.f = this.h2;
            this.Y1.a(kj6Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.y0 && this.Z1 != 0) {
            jv6 jv6Var = (jv6) objArr[0];
            for (int i3 = 0; i3 < jv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) jv6Var.n(i3);
                if (webPage != null && this.Z1 == webPage.id) {
                    if (X0(webPage)) {
                        webPage = null;
                    }
                    this.a2 = webPage;
                    this.b2 = false;
                    this.Z1 = 0L;
                    pe4 pe4Var = this.R1;
                    if (pe4Var != null) {
                        pe4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        cn.x1(this.S1.d);
        cn.x1(this.T1.d);
        super.dismiss();
        v28.f(this.a).n(this, v28.y0);
    }

    @Override
    public final void show() {
        super.show();
        v28.f(this.a).b(this, v28.y0);
        cn.h3(new orb(this, (byte) 2), 150L);
    }
}
