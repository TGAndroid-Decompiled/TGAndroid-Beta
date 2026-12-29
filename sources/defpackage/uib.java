package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
public final class uib extends d01 implements ax7 {
    public wa4 R1;
    public final qx3 S1;
    public final qx3 T1;
    public final FrameLayout U1;
    public final w61 V1;
    public boolean W1;
    public boolean X1;
    public ca5 Y1;
    public long Z1;
    public d5d a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final qib e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public uib(Context context, jr5 jr5Var, hlb hlbVar, ca5 ca5Var) {
        super(context, null, true, true, 2, jr5Var);
        this.e2 = new qib(this, (byte) 0);
        this.Y1 = ca5Var;
        D();
        P0();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-15.0f);
        qx3 qx3Var = new qx3(context, fj6.M0(2131744048, null), true, false, -1, jr5Var);
        this.S1 = qx3Var;
        qx3Var.d(new qib(this, (byte) 1));
        px3 px3Var = qx3Var.d;
        px3Var.setHandlesColor(-12476440);
        px3Var.setCursorColor(-11230757);
        px3Var.setText("https://");
        px3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131746967, null));
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView.setGravity(17);
        int i = yle.i6;
        int u0 = yle.u0(i, this.K0);
        ane.X(textView, i, jr5Var);
        int M = nm.M(6.0f);
        int q1 = yle.q1(0.12f, u0);
        int q12 = yle.q1(0.15f, u0);
        qw9 h0 = yle.h0(M, M, M, M, q1, q12, q12);
        wme K = ane.K(0.12f, i);
        wme K2 = ane.K(0.15f, i);
        textView.setBackground(h0);
        ane.j(textView, h0, K, K2, jr5Var);
        u0i.b(textView, 0.1f, 1.5f);
        qx3Var.addView(textView, euh.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        ufb ufbVar = new ufb(this, textView, (byte) 17);
        textView.setOnClickListener(new rz8(this, ufbVar, (byte) 28));
        ufbVar.run();
        px3Var.addTextChangedListener(new q00(this, ufbVar, (byte) 15));
        qx3 qx3Var2 = new qx3(context, fj6.M0(2131744052, null), true, false, -1, jr5Var);
        this.T1 = qx3Var2;
        qx3Var2.d(new qib(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        w61 w61Var = new w61(jr5Var, context, true);
        this.V1 = w61Var;
        w61Var.i(fj6.M0(2131744061, null), false, true);
        w61Var.setOnClickListener(new pib(this, (byte) 1));
        w61Var.setEnabled(W0(qx3Var.getText().toString()));
        frameLayout.addView(w61Var, euh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        rib ribVar = new rib(this);
        ribVar.m = false;
        ribVar.C = false;
        ribVar.o(i63.h);
        ribVar.n(350L);
        this.m1.setItemAnimator(ribVar);
        ch9 ch9Var = this.m1;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new us((ax7) this, context, (Object) hlbVar, (byte) 5));
        wa4 wa4Var = this.R1;
        if (wa4Var != null) {
            wa4Var.O(false);
        }
    }

    public static boolean X0(d5d d5dVar) {
        if (!(d5dVar instanceof j5d)) {
            if (!TextUtils.isEmpty(d5dVar.title) || !TextUtils.isEmpty(d5dVar.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        wa4 wa4Var = new wa4(this.m1, getContext(), this.a, 0, true, new h9b(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = wa4Var;
        return wa4Var;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131744058, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        qib qibVar = this.e2;
        nm.r(qibVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                wa4 wa4Var = this.R1;
                if (wa4Var != null) {
                    wa4Var.O(true);
                }
            }
            nm.i3(qibVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            wa4 wa4Var2 = this.R1;
            if (wa4Var2 != null) {
                wa4Var2.O(true);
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
        wa4 wa4Var = this.R1;
        if (wa4Var != null) {
            wa4Var.O(true);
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
            fd6 fd6Var = new fd6();
            fd6Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            fd6Var.b = str;
            fd6Var.d = this.a2;
            fd6Var.e = this.i2;
            fd6Var.f = this.h2;
            this.Y1.a(fd6Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.y0 && this.Z1 != 0) {
            sp6 sp6Var = (sp6) objArr[0];
            for (int i3 = 0; i3 < sp6Var.m(); i3++) {
                d5d d5dVar = (d5d) sp6Var.n(i3);
                if (d5dVar != null && this.Z1 == d5dVar.id) {
                    if (X0(d5dVar)) {
                        d5dVar = null;
                    }
                    this.a2 = d5dVar;
                    this.b2 = false;
                    this.Z1 = 0L;
                    wa4 wa4Var = this.R1;
                    if (wa4Var != null) {
                        wa4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        nm.x1(this.S1.d);
        nm.x1(this.T1.d);
        super.dismiss();
        ex7.f(this.a).n(this, ex7.y0);
    }

    @Override
    public final void show() {
        super.show();
        ex7.f(this.a).b(this, ex7.y0);
        nm.i3(new qib(this, (byte) 2), 150L);
    }
}
