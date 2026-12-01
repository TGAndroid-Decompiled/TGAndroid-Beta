package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class rdb extends zy0 implements jr7 {
    public p84 O1;
    public final iv3 P1;
    public final iv3 Q1;
    public final FrameLayout R1;
    public final o51 S1;
    public boolean T1;
    public boolean U1;
    public a65 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final ndb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public rdb(Context context, vn5 vn5Var, jgb jgbVar, a65 a65Var) {
        super(context, null, true, true, 2, vn5Var);
        this.b2 = new ndb(this, (byte) 0);
        this.V1 = a65Var;
        G();
        O0();
        this.y1 = gl.M(4.0f);
        this.z1 = gl.M(-15.0f);
        iv3 iv3Var = new iv3(context, ve6.M0(2131744278, null), true, false, -1, vn5Var);
        this.P1 = iv3Var;
        ndb ndbVar = new ndb(this, (byte) 1);
        hv3 hv3Var = iv3Var.d;
        hv3Var.setImeOptions(6);
        hv3Var.setOnEditorActionListener(new ky1(ndbVar, (byte) 2));
        hv3Var.setHandlesColor(-12476440);
        hv3Var.setCursorColor(-11230757);
        hv3Var.setText("https://");
        hv3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131747154, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i = ctb.o6;
        int v0 = ctb.v0(i, this.H0);
        aub.X(textView, i, vn5Var);
        int M = gl.M(6.0f);
        int p1 = ctb.p1(0.12f, v0);
        int p12 = ctb.p1(0.15f, v0);
        rf0 i0 = ctb.i0(M, M, M, M, p1, p12, p12);
        wtb K = aub.K(0.12f, i);
        wtb K2 = aub.K(0.15f, i);
        textView.setBackground(i0);
        aub.j(textView, i0, K, K2, vn5Var);
        f4f.b(textView, 0.1f, 1.5f);
        iv3Var.addView(textView, uxe.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        y1b y1bVar = new y1b(this, textView, (byte) 29);
        textView.setOnClickListener(new e29(this, y1bVar, (byte) 27));
        y1bVar.run();
        hv3Var.addTextChangedListener(new cz(this, y1bVar, (byte) 18));
        iv3 iv3Var2 = new iv3(context, ve6.M0(2131744282, null), true, false, -1, vn5Var);
        this.Q1 = iv3Var2;
        ndb ndbVar2 = new ndb(this, (byte) 1);
        hv3 hv3Var2 = iv3Var2.d;
        hv3Var2.setImeOptions(6);
        hv3Var2.setOnEditorActionListener(new ky1(ndbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        o51 o51Var = new o51(vn5Var, context, true);
        this.S1 = o51Var;
        o51Var.i(ve6.M0(2131744291, null), false, true);
        o51Var.setOnClickListener(new mdb(this, (byte) 1));
        o51Var.setEnabled(V0(iv3Var.getText().toString()));
        frameLayout.addView(o51Var, uxe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        odb odbVar = new odb(this);
        odbVar.m = false;
        odbVar.C = false;
        odbVar.o(q53.h);
        odbVar.n(350L);
        this.j1.setItemAnimator(odbVar);
        tb9 tb9Var = this.j1;
        int i2 = this.s0;
        tb9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new hr((jr7) this, context, (Object) jgbVar, (byte) 5));
        p84 p84Var = this.O1;
        if (p84Var != null) {
            p84Var.O(false);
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
    public final sb9 B0(tb9 tb9Var) {
        p84 p84Var = new p84(this.j1, getContext(), this.a, 0, true, new g9b(this, (byte) 1), this.H0, (byte) 1);
        this.O1 = p84Var;
        return p84Var;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131744288, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        ndb ndbVar = this.b2;
        gl.r(ndbVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                p84 p84Var = this.O1;
                if (p84Var != null) {
                    p84Var.O(true);
                }
            }
            gl.e3(ndbVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            p84 p84Var2 = this.O1;
            if (p84Var2 != null) {
                p84Var2.O(true);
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
        p84 p84Var = this.O1;
        if (p84Var != null) {
            p84Var.O(true);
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
            k96 k96Var = new k96();
            k96Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            k96Var.b = str;
            k96Var.d = this.X1;
            k96Var.e = this.f2;
            k96Var.f = this.e2;
            this.V1.a(k96Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.w0 && this.W1 != 0) {
            gl6 gl6Var = (gl6) objArr[0];
            for (int i3 = 0; i3 < gl6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) gl6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    p84 p84Var = this.O1;
                    if (p84Var != null) {
                        p84Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.P1.d);
        gl.u1(this.Q1.d);
        super.dismiss();
        nr7.f(this.a).n(this, nr7.w0);
    }

    @Override
    public final void show() {
        super.show();
        nr7.f(this.a).b(this, nr7.w0);
        gl.e3(new ndb(this, (byte) 2), 150L);
    }
}
