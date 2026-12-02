package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class meb extends lz0 implements as7 {
    public j94 O1;
    public final bw3 P1;
    public final bw3 Q1;
    public final FrameLayout R1;
    public final a61 S1;
    public boolean T1;
    public boolean U1;
    public u65 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final heb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public meb(Context context, po5 po5Var, dhb dhbVar, u65 u65Var) {
        super(context, null, true, true, 2, po5Var);
        this.b2 = new heb(this, (byte) 0);
        this.V1 = u65Var;
        F();
        O0();
        this.y1 = ol.M(4.0f);
        this.z1 = ol.M(-15.0f);
        bw3 bw3Var = new bw3(context, pf6.M0(2131744272, null), true, false, -1, po5Var);
        this.P1 = bw3Var;
        heb hebVar = new heb(this, (byte) 1);
        aw3 aw3Var = bw3Var.d;
        aw3Var.setImeOptions(6);
        aw3Var.setOnEditorActionListener(new xy1(hebVar, (byte) 2));
        aw3Var.setHandlesColor(-12476440);
        aw3Var.setCursorColor(-11230757);
        aw3Var.setText("https://");
        aw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131747149, null));
        textView.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        textView.setGravity(17);
        int i = xtb.o6;
        int v0 = xtb.v0(i, this.H0);
        vub.X(textView, i, po5Var);
        int M = ol.M(6.0f);
        int p1 = xtb.p1(0.12f, v0);
        int p12 = xtb.p1(0.15f, v0);
        eg0 i0 = xtb.i0(M, M, M, M, p1, p12, p12);
        rub K = vub.K(0.12f, i);
        rub K2 = vub.K(0.15f, i);
        textView.setBackground(i0);
        vub.j(textView, i0, K, K2, po5Var);
        e5f.b(textView, 0.1f, 1.5f);
        bw3Var.addView(textView, tye.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        ieb iebVar = new ieb(this, textView, (byte) 0);
        textView.setOnClickListener(new w29(this, iebVar, (byte) 27));
        iebVar.run();
        aw3Var.addTextChangedListener(new pz(this, iebVar, (byte) 18));
        bw3 bw3Var2 = new bw3(context, pf6.M0(2131744276, null), true, false, -1, po5Var);
        this.Q1 = bw3Var2;
        heb hebVar2 = new heb(this, (byte) 1);
        aw3 aw3Var2 = bw3Var2.d;
        aw3Var2.setImeOptions(6);
        aw3Var2.setOnEditorActionListener(new xy1(hebVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        a61 a61Var = new a61(po5Var, context, true);
        this.S1 = a61Var;
        a61Var.i(pf6.M0(2131744285, null), false, true);
        a61Var.setOnClickListener(new geb(this, (byte) 1));
        a61Var.setEnabled(V0(bw3Var.getText().toString()));
        frameLayout.addView(a61Var, tye.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        jeb jebVar = new jeb(this);
        jebVar.m = false;
        jebVar.C = false;
        jebVar.o(j63.h);
        jebVar.n(350L);
        this.j1.setItemAnimator(jebVar);
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new ur((as7) this, context, (Object) dhbVar, (byte) 5));
        j94 j94Var = this.O1;
        if (j94Var != null) {
            j94Var.O(false);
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
    public final lc9 B0(mc9 mc9Var) {
        j94 j94Var = new j94(this.j1, getContext(), this.a, 0, true, new aab(this, (byte) 1), this.H0, (byte) 1);
        this.O1 = j94Var;
        return j94Var;
    }

    @Override
    public final CharSequence E0() {
        return pf6.M0(2131744282, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        heb hebVar = this.b2;
        ol.r(hebVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                j94 j94Var = this.O1;
                if (j94Var != null) {
                    j94Var.O(true);
                }
            }
            ol.e3(hebVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            j94 j94Var2 = this.O1;
            if (j94Var2 != null) {
                j94Var2.O(true);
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
        j94 j94Var = this.O1;
        if (j94Var != null) {
            j94Var.O(true);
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
            ea6 ea6Var = new ea6();
            ea6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            ea6Var.b = str;
            ea6Var.d = this.X1;
            ea6Var.e = this.f2;
            ea6Var.f = this.e2;
            this.V1.a(ea6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.w0 && this.W1 != 0) {
            am6 am6Var = (am6) objArr[0];
            for (int i3 = 0; i3 < am6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) am6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    j94 j94Var = this.O1;
                    if (j94Var != null) {
                        j94Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ol.u1(this.P1.d);
        ol.u1(this.Q1.d);
        super.dismiss();
        es7.f(this.a).n(this, es7.w0);
    }

    @Override
    public final void show() {
        super.show();
        es7.f(this.a).b(this, es7.w0);
        ol.e3(new heb(this, (byte) 2), 150L);
    }
}
