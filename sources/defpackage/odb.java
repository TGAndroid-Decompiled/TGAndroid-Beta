package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class odb extends zy0 implements gr7 {
    public o84 O1;
    public final hv3 P1;
    public final hv3 Q1;
    public final FrameLayout R1;
    public final o51 S1;
    public boolean T1;
    public boolean U1;
    public z55 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final kdb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public odb(Context context, un5 un5Var, ggb ggbVar, z55 z55Var) {
        super(context, null, true, true, 2, un5Var);
        this.b2 = new kdb(this, (byte) 0);
        this.V1 = z55Var;
        G();
        O0();
        this.y1 = gl.M(4.0f);
        this.z1 = gl.M(-15.0f);
        hv3 hv3Var = new hv3(context, ue6.M0(2131744278, null), true, false, -1, un5Var);
        this.P1 = hv3Var;
        kdb kdbVar = new kdb(this, (byte) 1);
        gv3 gv3Var = hv3Var.d;
        gv3Var.setImeOptions(6);
        gv3Var.setOnEditorActionListener(new ky1(kdbVar, (byte) 2));
        gv3Var.setHandlesColor(-12476440);
        gv3Var.setCursorColor(-11230757);
        gv3Var.setText("https://");
        gv3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131747154, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i = zsb.o6;
        int v0 = zsb.v0(i, this.H0);
        xtb.X(textView, i, un5Var);
        int M = gl.M(6.0f);
        int p1 = zsb.p1(0.12f, v0);
        int p12 = zsb.p1(0.15f, v0);
        rf0 i0 = zsb.i0(M, M, M, M, p1, p12, p12);
        ttb K = xtb.K(0.12f, i);
        ttb K2 = xtb.K(0.15f, i);
        textView.setBackground(i0);
        xtb.j(textView, i0, K, K2, un5Var);
        c4f.b(textView, 0.1f, 1.5f);
        hv3Var.addView(textView, rxe.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        v1b v1bVar = new v1b(this, textView, (byte) 29);
        textView.setOnClickListener(new b29(this, v1bVar, (byte) 27));
        v1bVar.run();
        gv3Var.addTextChangedListener(new cz(this, v1bVar, (byte) 18));
        hv3 hv3Var2 = new hv3(context, ue6.M0(2131744282, null), true, false, -1, un5Var);
        this.Q1 = hv3Var2;
        kdb kdbVar2 = new kdb(this, (byte) 1);
        gv3 gv3Var2 = hv3Var2.d;
        gv3Var2.setImeOptions(6);
        gv3Var2.setOnEditorActionListener(new ky1(kdbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        o51 o51Var = new o51(un5Var, context, true);
        this.S1 = o51Var;
        o51Var.i(ue6.M0(2131744291, null), false, true);
        o51Var.setOnClickListener(new jdb(this, (byte) 1));
        o51Var.setEnabled(V0(hv3Var.getText().toString()));
        frameLayout.addView(o51Var, rxe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        ldb ldbVar = new ldb(this);
        ldbVar.m = false;
        ldbVar.C = false;
        ldbVar.o(q53.h);
        ldbVar.n(350L);
        this.j1.setItemAnimator(ldbVar);
        qb9 qb9Var = this.j1;
        int i2 = this.s0;
        qb9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new hr((gr7) this, context, (Object) ggbVar, (byte) 5));
        o84 o84Var = this.O1;
        if (o84Var != null) {
            o84Var.O(false);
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
    public final pb9 B0(qb9 qb9Var) {
        o84 o84Var = new o84(this.j1, getContext(), this.a, 0, true, new d9b(this, (byte) 1), this.H0, (byte) 1);
        this.O1 = o84Var;
        return o84Var;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131744288, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        kdb kdbVar = this.b2;
        gl.r(kdbVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                o84 o84Var = this.O1;
                if (o84Var != null) {
                    o84Var.O(true);
                }
            }
            gl.e3(kdbVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            o84 o84Var2 = this.O1;
            if (o84Var2 != null) {
                o84Var2.O(true);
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
        o84 o84Var = this.O1;
        if (o84Var != null) {
            o84Var.O(true);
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
        if (i == kr7.w0 && this.W1 != 0) {
            fl6 fl6Var = (fl6) objArr[0];
            for (int i3 = 0; i3 < fl6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) fl6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    o84 o84Var = this.O1;
                    if (o84Var != null) {
                        o84Var.O(true);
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
        kr7.f(this.a).n(this, kr7.w0);
    }

    @Override
    public final void show() {
        super.show();
        kr7.f(this.a).b(this, kr7.w0);
        gl.e3(new kdb(this, (byte) 2), 150L);
    }
}
