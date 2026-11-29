package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pbb extends nz0 implements kp7 {
    public l84 S1;
    public final iv3 T1;
    public final iv3 U1;
    public final FrameLayout V1;
    public final c61 W1;
    public boolean X1;
    public boolean Y1;
    public i45 Z1;
    public long a2;
    public TLRPC.WebPage b2;
    public boolean c2;
    public int d2;
    public String e2;
    public final lbb f2;
    public Pattern g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;

    public pbb(Context context, om5 om5Var, heb hebVar, i45 i45Var) {
        super(context, null, true, true, 2, om5Var);
        this.f2 = new lbb(this, (byte) 0);
        this.Z1 = i45Var;
        J();
        U0();
        this.C1 = hm.L(4.0f);
        this.D1 = hm.L(-15.0f);
        iv3 iv3Var = new iv3(context, nd6.M0(2131744254, null), true, false, -1, om5Var);
        this.T1 = iv3Var;
        iv3Var.d(new lbb(this, (byte) 1));
        hv3 hv3Var = iv3Var.d;
        hv3Var.setHandlesColor(-12476440);
        hv3Var.setCursorColor(-11230757);
        hv3Var.setText("https://");
        hv3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131747130, null));
        textView.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        textView.setGravity(17);
        int i = brb.o6;
        int v0 = brb.v0(i, this.J0);
        asb.X(textView, i, om5Var);
        int L = hm.L(6.0f);
        int p1 = brb.p1(0.12f, v0);
        int p12 = brb.p1(0.15f, v0);
        hg0 i0 = brb.i0(L, L, L, L, p1, p12, p12);
        wrb K = asb.K(0.12f, i);
        wrb K2 = asb.K(0.15f, i);
        textView.setBackground(i0);
        asb.j(textView, i0, K, K2, om5Var);
        s1f.b(textView, 0.1f, 1.5f);
        iv3Var.addView(textView, dve.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        e5b e5bVar = new e5b(this, textView, (byte) 26);
        textView.setOnClickListener(new y09(this, e5bVar, (byte) 25));
        e5bVar.run();
        hv3Var.addTextChangedListener(new qz(this, e5bVar, (byte) 18));
        iv3 iv3Var2 = new iv3(context, nd6.M0(2131744258, null), true, false, -1, om5Var);
        this.U1 = iv3Var2;
        iv3Var2.d(new lbb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        c61 c61Var = new c61(om5Var, context, true);
        this.W1 = c61Var;
        c61Var.i(nd6.M0(2131744267, null), false, true);
        c61Var.setOnClickListener(new kbb(this, (byte) 1));
        c61Var.setEnabled(b1(iv3Var.getText().toString()));
        frameLayout.addView(c61Var, dve.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.u1 = 0.2f;
        this.I1 = true;
        this.Q0 = true;
        this.R0 = true;
        mbb mbbVar = new mbb(this);
        mbbVar.m = false;
        mbbVar.C = false;
        mbbVar.o(r53.h);
        mbbVar.n(350L);
        this.n1.setItemAnimator(mbbVar);
        u99 u99Var = this.n1;
        int i2 = this.u0;
        u99Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new is((kp7) this, context, (Object) hebVar, (byte) 5));
        l84 l84Var = this.S1;
        if (l84Var != null) {
            l84Var.O(false);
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
    public final t99 H0(u99 u99Var) {
        l84 l84Var = new l84(this.n1, getContext(), this.a, 0, true, new jbb(this, (byte) 0), this.J0, (byte) 1);
        this.S1 = l84Var;
        return l84Var;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131744264, null);
    }

    public final void Z0(String str) {
        if (str == null || TextUtils.equals(str, this.e2)) {
            return;
        }
        this.e2 = str;
        boolean b1 = b1(str);
        lbb lbbVar = this.f2;
        hm.r(lbbVar);
        boolean z = this.c2;
        if (b1) {
            if (!z || this.b2 != null) {
                this.c2 = true;
                this.b2 = null;
                l84 l84Var = this.S1;
                if (l84Var != null) {
                    l84Var.O(true);
                }
            }
            hm.d3(lbbVar, 700L);
        } else if (z || this.b2 != null) {
            this.c2 = false;
            this.b2 = null;
            if (this.d2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.d2, true);
                this.d2 = 0;
            }
            l84 l84Var2 = this.S1;
            if (l84Var2 != null) {
                l84Var2.O(true);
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
        l84 l84Var = this.S1;
        if (l84Var != null) {
            l84Var.O(true);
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
            e86 e86Var = new e86();
            e86Var.c = this.T1.d.getText().toString();
            if (this.h2) {
                str = this.U1.d.getText().toString();
            } else {
                str = null;
            }
            e86Var.b = str;
            e86Var.d = this.b2;
            e86Var.e = this.j2;
            e86Var.f = this.i2;
            this.Z1.a(e86Var);
            this.Z1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.w0 && this.a2 != 0) {
            zj6 zj6Var = (zj6) objArr[0];
            for (int i3 = 0; i3 < zj6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) zj6Var.n(i3);
                if (webPage != null && this.a2 == webPage.id) {
                    if (c1(webPage)) {
                        webPage = null;
                    }
                    this.b2 = webPage;
                    this.c2 = false;
                    this.a2 = 0L;
                    l84 l84Var = this.S1;
                    if (l84Var != null) {
                        l84Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        hm.t1(this.T1.d);
        hm.t1(this.U1.d);
        super.dismiss();
        op7.f(this.a).n(this, op7.w0);
    }

    @Override
    public final void show() {
        super.show();
        op7.f(this.a).b(this, op7.w0);
        hm.d3(new lbb(this, (byte) 2), 150L);
    }
}
