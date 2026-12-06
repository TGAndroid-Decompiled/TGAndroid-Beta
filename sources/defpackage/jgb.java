package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class jgb extends rz0 implements ut7 {
    public n94 O1;
    public final hw3 P1;
    public final hw3 Q1;
    public final FrameLayout R1;
    public final g61 S1;
    public boolean T1;
    public boolean U1;
    public j75 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final fgb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public jgb(Context context, dp5 dp5Var, zib zibVar, j75 j75Var) {
        super(context, null, true, true, 2, dp5Var);
        this.b2 = new fgb(this, (byte) 0);
        this.V1 = j75Var;
        F();
        O0();
        this.y1 = ul.M(4.0f);
        this.z1 = ul.M(-15.0f);
        hw3 hw3Var = new hw3(context, fg6.M0(2131744228, null), true, false, -1, dp5Var);
        this.P1 = hw3Var;
        fgb fgbVar = new fgb(this, (byte) 1);
        gw3 gw3Var = hw3Var.d;
        gw3Var.setImeOptions(6);
        gw3Var.setOnEditorActionListener(new cz1(fgbVar, (byte) 2));
        gw3Var.setHandlesColor(-12476440);
        gw3Var.setCursorColor(-11230757);
        gw3Var.setText("https://");
        gw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131747110, null));
        textView.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        textView.setGravity(17);
        int i = svb.o6;
        int w0 = svb.w0(i, this.H0);
        qwb.X(textView, i, dp5Var);
        int M = ul.M(6.0f);
        int r1 = svb.r1(0.12f, w0);
        int r12 = svb.r1(0.15f, w0);
        kg0 i0 = svb.i0(M, M, M, M, r1, r12, r12);
        mwb K = qwb.K(0.12f, i);
        mwb K2 = qwb.K(0.15f, i);
        textView.setBackground(i0);
        qwb.j(textView, i0, K, K2, dp5Var);
        b7f.b(textView, 0.1f, 1.5f);
        hw3Var.addView(textView, n0f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        geb gebVar = new geb(this, textView, (byte) 11);
        textView.setOnClickListener(new x39(this, gebVar, (byte) 28));
        gebVar.run();
        gw3Var.addTextChangedListener(new vz(this, gebVar, (byte) 18));
        hw3 hw3Var2 = new hw3(context, fg6.M0(2131744232, null), true, false, -1, dp5Var);
        this.Q1 = hw3Var2;
        fgb fgbVar2 = new fgb(this, (byte) 1);
        gw3 gw3Var2 = hw3Var2.d;
        gw3Var2.setImeOptions(6);
        gw3Var2.setOnEditorActionListener(new cz1(fgbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        g61 g61Var = new g61(dp5Var, context, true);
        this.S1 = g61Var;
        g61Var.i(fg6.M0(2131744241, null), false, true);
        g61Var.setOnClickListener(new egb(this, (byte) 1));
        g61Var.setEnabled(V0(hw3Var.getText().toString()));
        frameLayout.addView(g61Var, n0f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        ggb ggbVar = new ggb(this);
        ggbVar.m = false;
        ggbVar.C = false;
        ggbVar.o(n63.h);
        ggbVar.n(350L);
        this.j1.setItemAnimator(ggbVar);
        ce9 ce9Var = this.j1;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new as((ut7) this, context, (Object) zibVar, (byte) 5));
        n94 n94Var = this.O1;
        if (n94Var != null) {
            n94Var.O(false);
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
    public final be9 B0(ce9 ce9Var) {
        n94 n94Var = new n94(this.j1, getContext(), this.a, 0, true, new x6b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = n94Var;
        return n94Var;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131744238, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        fgb fgbVar = this.b2;
        ul.r(fgbVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                n94 n94Var = this.O1;
                if (n94Var != null) {
                    n94Var.O(true);
                }
            }
            ul.f3(fgbVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            n94 n94Var2 = this.O1;
            if (n94Var2 != null) {
                n94Var2.O(true);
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
        n94 n94Var = this.O1;
        if (n94Var != null) {
            n94Var.O(true);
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
            ua6 ua6Var = new ua6();
            ua6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            ua6Var.b = str;
            ua6Var.d = this.X1;
            ua6Var.e = this.f2;
            ua6Var.f = this.e2;
            this.V1.a(ua6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.y0 && this.W1 != 0) {
            qm6 qm6Var = (qm6) objArr[0];
            for (int i3 = 0; i3 < qm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) qm6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    n94 n94Var = this.O1;
                    if (n94Var != null) {
                        n94Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ul.v1(this.P1.d);
        ul.v1(this.Q1.d);
        super.dismiss();
        yt7.f(this.a).n(this, yt7.y0);
    }

    @Override
    public final void show() {
        super.show();
        yt7.f(this.a).b(this, yt7.y0);
        ul.f3(new fgb(this, (byte) 2), 150L);
    }
}
