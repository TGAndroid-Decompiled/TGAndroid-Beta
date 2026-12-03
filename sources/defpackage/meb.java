package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class meb extends mz0 implements as7 {
    public k94 O1;
    public final cw3 P1;
    public final cw3 Q1;
    public final FrameLayout R1;
    public final b61 S1;
    public boolean T1;
    public boolean U1;
    public v65 V1;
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

    public meb(Context context, qo5 qo5Var, dhb dhbVar, v65 v65Var) {
        super(context, null, true, true, 2, qo5Var);
        this.b2 = new heb(this, (byte) 0);
        this.V1 = v65Var;
        F();
        O0();
        this.y1 = pl.M(4.0f);
        this.z1 = pl.M(-15.0f);
        cw3 cw3Var = new cw3(context, qf6.M0(2131744270, null), true, false, -1, qo5Var);
        this.P1 = cw3Var;
        heb hebVar = new heb(this, (byte) 1);
        bw3 bw3Var = cw3Var.d;
        bw3Var.setImeOptions(6);
        bw3Var.setOnEditorActionListener(new yy1(hebVar, (byte) 2));
        bw3Var.setHandlesColor(-12476440);
        bw3Var.setCursorColor(-11230757);
        bw3Var.setText("https://");
        bw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pl.o());
        textView.setText(qf6.M0(2131747149, null));
        textView.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        textView.setGravity(17);
        int i = wtb.o6;
        int v0 = wtb.v0(i, this.H0);
        uub.X(textView, i, qo5Var);
        int M = pl.M(6.0f);
        int p1 = wtb.p1(0.12f, v0);
        int p12 = wtb.p1(0.15f, v0);
        fg0 i0 = wtb.i0(M, M, M, M, p1, p12, p12);
        qub K = uub.K(0.12f, i);
        qub K2 = uub.K(0.15f, i);
        textView.setBackground(i0);
        uub.j(textView, i0, K, K2, qo5Var);
        d5f.b(textView, 0.1f, 1.5f);
        cw3Var.addView(textView, sye.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        ieb iebVar = new ieb(this, textView, (byte) 0);
        textView.setOnClickListener(new w29(this, iebVar, (byte) 27));
        iebVar.run();
        bw3Var.addTextChangedListener(new qz(this, iebVar, (byte) 18));
        cw3 cw3Var2 = new cw3(context, qf6.M0(2131744274, null), true, false, -1, qo5Var);
        this.Q1 = cw3Var2;
        heb hebVar2 = new heb(this, (byte) 1);
        bw3 bw3Var2 = cw3Var2.d;
        bw3Var2.setImeOptions(6);
        bw3Var2.setOnEditorActionListener(new yy1(hebVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        b61 b61Var = new b61(qo5Var, context, true);
        this.S1 = b61Var;
        b61Var.i(qf6.M0(2131744283, null), false, true);
        b61Var.setOnClickListener(new geb(this, (byte) 1));
        b61Var.setEnabled(V0(cw3Var.getText().toString()));
        frameLayout.addView(b61Var, sye.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        jeb jebVar = new jeb(this);
        jebVar.m = false;
        jebVar.C = false;
        jebVar.o(k63.h);
        jebVar.n(350L);
        this.j1.setItemAnimator(jebVar);
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new vr((as7) this, context, (Object) dhbVar, (byte) 5));
        k94 k94Var = this.O1;
        if (k94Var != null) {
            k94Var.O(false);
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
        k94 k94Var = new k94(this.j1, getContext(), this.a, 0, true, new aab(this, (byte) 1), this.H0, (byte) 1);
        this.O1 = k94Var;
        return k94Var;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131744280, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        heb hebVar = this.b2;
        pl.r(hebVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                k94 k94Var = this.O1;
                if (k94Var != null) {
                    k94Var.O(true);
                }
            }
            pl.f3(hebVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            k94 k94Var2 = this.O1;
            if (k94Var2 != null) {
                k94Var2.O(true);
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
        k94 k94Var = this.O1;
        if (k94Var != null) {
            k94Var.O(true);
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
            fa6 fa6Var = new fa6();
            fa6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            fa6Var.b = str;
            fa6Var.d = this.X1;
            fa6Var.e = this.f2;
            fa6Var.f = this.e2;
            this.V1.a(fa6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.w0 && this.W1 != 0) {
            bm6 bm6Var = (bm6) objArr[0];
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) bm6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    k94 k94Var = this.O1;
                    if (k94Var != null) {
                        k94Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        pl.v1(this.P1.d);
        pl.v1(this.Q1.d);
        super.dismiss();
        es7.f(this.a).n(this, es7.w0);
    }

    @Override
    public final void show() {
        super.show();
        es7.f(this.a).b(this, es7.w0);
        pl.f3(new heb(this, (byte) 2), 150L);
    }
}
