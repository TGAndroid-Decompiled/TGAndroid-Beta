package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class hbb extends oy0 implements ap7 {
    public r74 S1;
    public final ju3 T1;
    public final ju3 U1;
    public final FrameLayout V1;
    public final d51 W1;
    public boolean X1;
    public boolean Y1;
    public s45 Z1;
    public long a2;
    public TLRPC.WebPage b2;
    public boolean c2;
    public int d2;
    public String e2;
    public final dbb f2;
    public Pattern g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;

    public hbb(Context context, tl5 tl5Var, ydb ydbVar, s45 s45Var) {
        super(context, null, true, true, 2, tl5Var);
        this.f2 = new dbb(this, (byte) 0);
        this.Z1 = s45Var;
        J();
        U0();
        this.C1 = gl.M(4.0f);
        this.D1 = gl.M(-15.0f);
        ju3 ju3Var = new ju3(context, sc6.M0(2131744278, null), true, false, -1, tl5Var);
        this.T1 = ju3Var;
        dbb dbbVar = new dbb(this, (byte) 1);
        iu3 iu3Var = ju3Var.d;
        iu3Var.setImeOptions(6);
        iu3Var.setOnEditorActionListener(new yx1(dbbVar, (byte) 2));
        iu3Var.setHandlesColor(-12476440);
        iu3Var.setCursorColor(-11230757);
        iu3Var.setText("https://");
        iu3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131747154, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i = pqb.o6;
        int v0 = pqb.v0(i, this.J0);
        nrb.X(textView, i, tl5Var);
        int M = gl.M(6.0f);
        int p1 = pqb.p1(0.12f, v0);
        int p12 = pqb.p1(0.15f, v0);
        hf0 i0 = pqb.i0(M, M, M, M, p1, p12, p12);
        jrb K = nrb.K(0.12f, i);
        jrb K2 = nrb.K(0.15f, i);
        textView.setBackground(i0);
        nrb.j(textView, i0, K, K2, tl5Var);
        g1f.b(textView, 0.1f, 1.5f);
        ju3Var.addView(textView, que.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        h0b h0bVar = new h0b(this, textView, (byte) 28);
        textView.setOnClickListener(new sz8(this, h0bVar, (byte) 26));
        h0bVar.run();
        iu3Var.addTextChangedListener(new qy(this, h0bVar, (byte) 18));
        ju3 ju3Var2 = new ju3(context, sc6.M0(2131744282, null), true, false, -1, tl5Var);
        this.U1 = ju3Var2;
        dbb dbbVar2 = new dbb(this, (byte) 1);
        iu3 iu3Var2 = ju3Var2.d;
        iu3Var2.setImeOptions(6);
        iu3Var2.setOnEditorActionListener(new yx1(dbbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        d51 d51Var = new d51(tl5Var, context, true);
        this.W1 = d51Var;
        d51Var.i(sc6.M0(2131744291, null), false, true);
        d51Var.setOnClickListener(new cbb(this, (byte) 1));
        d51Var.setEnabled(b1(ju3Var.getText().toString()));
        frameLayout.addView(d51Var, que.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.u1 = 0.2f;
        this.I1 = true;
        this.Q0 = true;
        this.R0 = true;
        ebb ebbVar = new ebb(this);
        ebbVar.m = false;
        ebbVar.C = false;
        ebbVar.o(t43.h);
        ebbVar.n(350L);
        this.n1.setItemAnimator(ebbVar);
        l99 l99Var = this.n1;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new ir((ap7) this, context, (Object) ydbVar, (byte) 5));
        r74 r74Var = this.S1;
        if (r74Var != null) {
            r74Var.O(false);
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
    public final k99 H0(l99 l99Var) {
        r74 r74Var = new r74(this.n1, getContext(), this.a, 0, true, new bbb(this, (byte) 0), this.J0, (byte) 1);
        this.S1 = r74Var;
        return r74Var;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131744288, null);
    }

    public final void Z0(String str) {
        if (str == null || TextUtils.equals(str, this.e2)) {
            return;
        }
        this.e2 = str;
        boolean b1 = b1(str);
        dbb dbbVar = this.f2;
        gl.r(dbbVar);
        boolean z = this.c2;
        if (b1) {
            if (!z || this.b2 != null) {
                this.c2 = true;
                this.b2 = null;
                r74 r74Var = this.S1;
                if (r74Var != null) {
                    r74Var.O(true);
                }
            }
            gl.e3(dbbVar, 700L);
        } else if (z || this.b2 != null) {
            this.c2 = false;
            this.b2 = null;
            if (this.d2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.d2, true);
                this.d2 = 0;
            }
            r74 r74Var2 = this.S1;
            if (r74Var2 != null) {
                r74Var2.O(true);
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
        r74 r74Var = this.S1;
        if (r74Var != null) {
            r74Var.O(true);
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
            j76 j76Var = new j76();
            j76Var.c = this.T1.d.getText().toString();
            if (this.h2) {
                str = this.U1.d.getText().toString();
            } else {
                str = null;
            }
            j76Var.b = str;
            j76Var.d = this.b2;
            j76Var.e = this.j2;
            j76Var.f = this.i2;
            this.Z1.a(j76Var);
            this.Z1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.w0 && this.a2 != 0) {
            ej6 ej6Var = (ej6) objArr[0];
            for (int i3 = 0; i3 < ej6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ej6Var.n(i3);
                if (webPage != null && this.a2 == webPage.id) {
                    if (c1(webPage)) {
                        webPage = null;
                    }
                    this.b2 = webPage;
                    this.c2 = false;
                    this.a2 = 0L;
                    r74 r74Var = this.S1;
                    if (r74Var != null) {
                        r74Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.T1.d);
        gl.u1(this.U1.d);
        super.dismiss();
        ep7.f(this.a).n(this, ep7.w0);
    }

    @Override
    public final void show() {
        super.show();
        ep7.f(this.a).b(this, ep7.w0);
        gl.e3(new dbb(this, (byte) 2), 150L);
    }
}
