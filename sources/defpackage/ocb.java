package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ocb extends oy0 implements hq7 {
    public t74 S1;
    public final nu3 T1;
    public final nu3 U1;
    public final FrameLayout V1;
    public final d51 W1;
    public boolean X1;
    public boolean Y1;
    public c55 Z1;
    public long a2;
    public TLRPC.WebPage b2;
    public boolean c2;
    public int d2;
    public String e2;
    public final kcb f2;
    public Pattern g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;

    public ocb(Context context, xm5 xm5Var, ffb ffbVar, c55 c55Var) {
        super(context, null, true, true, 2, xm5Var);
        this.f2 = new kcb(this, (byte) 0);
        this.Z1 = c55Var;
        J();
        U0();
        this.C1 = hl.M(4.0f);
        this.D1 = hl.M(-15.0f);
        nu3 nu3Var = new nu3(context, xd6.M0(2131744278, null), true, false, -1, xm5Var);
        this.T1 = nu3Var;
        kcb kcbVar = new kcb(this, (byte) 1);
        mu3 mu3Var = nu3Var.d;
        mu3Var.setImeOptions(6);
        mu3Var.setOnEditorActionListener(new yx1(kcbVar, (byte) 2));
        mu3Var.setHandlesColor(-12476440);
        mu3Var.setCursorColor(-11230757);
        mu3Var.setText("https://");
        mu3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(2131747154, null));
        textView.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        textView.setGravity(17);
        int i = xrb.o6;
        int v0 = xrb.v0(i, this.J0);
        vsb.X(textView, i, xm5Var);
        int M = hl.M(6.0f);
        int p1 = xrb.p1(0.12f, v0);
        int p12 = xrb.p1(0.15f, v0);
        hf0 i0 = xrb.i0(M, M, M, M, p1, p12, p12);
        rsb K = vsb.K(0.12f, i);
        rsb K2 = vsb.K(0.15f, i);
        textView.setBackground(i0);
        vsb.j(textView, i0, K, K2, xm5Var);
        c3f.b(textView, 0.1f, 1.5f);
        nu3Var.addView(textView, rwe.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        u0b u0bVar = new u0b(this, textView, (byte) 29);
        textView.setOnClickListener(new b19(this, u0bVar, (byte) 26));
        u0bVar.run();
        mu3Var.addTextChangedListener(new qy(this, u0bVar, (byte) 18));
        nu3 nu3Var2 = new nu3(context, xd6.M0(2131744282, null), true, false, -1, xm5Var);
        this.U1 = nu3Var2;
        kcb kcbVar2 = new kcb(this, (byte) 1);
        mu3 mu3Var2 = nu3Var2.d;
        mu3Var2.setImeOptions(6);
        mu3Var2.setOnEditorActionListener(new yx1(kcbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        d51 d51Var = new d51(xm5Var, context, true);
        this.W1 = d51Var;
        d51Var.i(xd6.M0(2131744291, null), false, true);
        d51Var.setOnClickListener(new jcb(this, (byte) 1));
        d51Var.setEnabled(b1(nu3Var.getText().toString()));
        frameLayout.addView(d51Var, rwe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.u1 = 0.2f;
        this.I1 = true;
        this.Q0 = true;
        this.R0 = true;
        lcb lcbVar = new lcb(this);
        lcbVar.m = false;
        lcbVar.C = false;
        lcbVar.o(v43.h);
        lcbVar.n(350L);
        this.n1.setItemAnimator(lcbVar);
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new ir((hq7) this, context, (Object) ffbVar, (byte) 5));
        t74 t74Var = this.S1;
        if (t74Var != null) {
            t74Var.O(false);
        }
    }

    public static boolean c1(TLRPC.WebPage webPage) {
        if (!(webPage instanceof TLRPC.TL_webPagePending)) {
            if (!TextUtils.isEmpty(webPage.title) || !TextUtils.isEmpty(webPage.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        t74 t74Var = new t74(this.n1, getContext(), this.a, 0, true, new b8b(this, (byte) 1), this.J0, (byte) 1);
        this.S1 = t74Var;
        return t74Var;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131744288, null);
    }

    public final void Z0(String str) {
        if (str == null || TextUtils.equals(str, this.e2)) {
            return;
        }
        this.e2 = str;
        boolean b1 = b1(str);
        kcb kcbVar = this.f2;
        hl.r(kcbVar);
        boolean z = this.c2;
        if (b1) {
            if (!z || this.b2 != null) {
                this.c2 = true;
                this.b2 = null;
                t74 t74Var = this.S1;
                if (t74Var != null) {
                    t74Var.O(true);
                }
            }
            hl.e3(kcbVar, 700L);
        } else if (z || this.b2 != null) {
            this.c2 = false;
            this.b2 = null;
            if (this.d2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.d2, true);
                this.d2 = 0;
            }
            t74 t74Var2 = this.S1;
            if (t74Var2 != null) {
                t74Var2.O(true);
            }
        }
        this.W1.setEnabled(b1);
    }

    public final void a1() {
        this.c2 = false;
        this.b2 = null;
        if (this.d2 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.d2, true);
            this.d2 = 0;
        }
        t74 t74Var = this.S1;
        if (t74Var != null) {
            t74Var.O(true);
        }
    }

    public final boolean b1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Pattern pattern = this.g2;
        if (pattern == null) {
            pattern = Pattern.compile("((https?)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?]?.+)");
            this.g2 = pattern;
        }
        return pattern.matcher(str).find();
    }

    public final void d1() {
        String str;
        if (!this.W1.e0) {
            return;
        }
        if (this.Z1 != null) {
            m86 m86Var = new m86();
            m86Var.c = this.T1.d.getText().toString();
            if (this.h2) {
                str = this.U1.d.getText().toString();
            } else {
                str = null;
            }
            m86Var.b = str;
            m86Var.d = this.b2;
            m86Var.e = this.j2;
            m86Var.f = this.i2;
            this.Z1.a(m86Var);
            this.Z1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.w0 && this.a2 != 0) {
            ik6 ik6Var = (ik6) objArr[0];
            for (int i3 = 0; i3 < ik6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ik6Var.n(i3);
                if (webPage != null && this.a2 == webPage.id) {
                    if (c1(webPage)) {
                        webPage = null;
                    }
                    this.b2 = webPage;
                    this.c2 = false;
                    this.a2 = 0L;
                    t74 t74Var = this.S1;
                    if (t74Var != null) {
                        t74Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        hl.u1(this.T1.d);
        hl.u1(this.U1.d);
        super.dismiss();
        lq7.f(this.a).n(this, lq7.w0);
    }

    @Override
    public final void show() {
        super.show();
        lq7.f(this.a).b(this, lq7.w0);
        hl.e3(new kcb(this, (byte) 2), 150L);
    }
}
