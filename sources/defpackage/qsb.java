package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qsb extends k11 implements f38 {
    public re4 R1;
    public final v04 S1;
    public final v04 T1;
    public final FrameLayout U1;
    public final f81 V1;
    public boolean W1;
    public boolean X1;
    public je5 Y1;
    public long Z1;
    public TLRPC.WebPage a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final msb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public qsb(Context context, fx5 fx5Var, ivb ivbVar, je5 je5Var) {
        super(context, null, true, true, 2, fx5Var);
        this.e2 = new msb(this, (byte) 0);
        this.Y1 = je5Var;
        E();
        P0();
        this.B1 = cn.M(4.0f);
        this.C1 = cn.M(-15.0f);
        v04 v04Var = new v04(context, xo6.M0(2131744079, null), true, false, -1, fx5Var);
        this.S1 = v04Var;
        v04Var.d(new msb(this, (byte) 1));
        u04 u04Var = v04Var.d;
        u04Var.setHandlesColor(-12476440);
        u04Var.setCursorColor(-11230757);
        u04Var.setText("https://");
        u04Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131746997, null));
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView.setGravity(17);
        int i = l8c.i6;
        int u0 = l8c.u0(i, this.K0);
        n9c.X(textView, i, fx5Var);
        int M = cn.M(6.0f);
        int q1 = l8c.q1(0.12f, u0);
        int q12 = l8c.q1(0.15f, u0);
        l4a h0 = l8c.h0(M, M, M, M, q1, q12, q12);
        j9c K = n9c.K(0.12f, i);
        j9c K2 = n9c.K(0.15f, i);
        textView.setBackground(h0);
        n9c.j(textView, h0, K, K2, fx5Var);
        anf.b(textView, 0.1f, 1.5f);
        v04Var.addView(textView, mgf.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        rpb rpbVar = new rpb(this, textView, (byte) 17);
        textView.setOnClickListener(new s69(this, rpbVar, (byte) 28));
        rpbVar.run();
        u04Var.addTextChangedListener(new h10(this, rpbVar, (byte) 14));
        v04 v04Var2 = new v04(context, xo6.M0(2131744083, null), true, false, -1, fx5Var);
        this.T1 = v04Var2;
        v04Var2.d(new msb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        f81 f81Var = new f81(fx5Var, context, true);
        this.V1 = f81Var;
        f81Var.i(xo6.M0(2131744092, null), false, true);
        f81Var.setOnClickListener(new lsb(this, (byte) 1));
        f81Var.setEnabled(W0(v04Var.getText().toString()));
        frameLayout.addView(f81Var, mgf.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        nsb nsbVar = new nsb(this);
        nsbVar.m = false;
        nsbVar.C = false;
        nsbVar.o(m93.h);
        nsbVar.n(350L);
        this.m1.setItemAnimator(nsbVar);
        uo9 uo9Var = this.m1;
        int i2 = this.v0;
        uo9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new kt((f38) this, context, (Object) ivbVar, (byte) 5));
        re4 re4Var = this.R1;
        if (re4Var != null) {
            re4Var.O(false);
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
    public final to9 C0(uo9 uo9Var) {
        re4 re4Var = new re4(this.m1, getContext(), this.a, 0, true, new zib(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = re4Var;
        return re4Var;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131744089, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        msb msbVar = this.e2;
        cn.r(msbVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                re4 re4Var = this.R1;
                if (re4Var != null) {
                    re4Var.O(true);
                }
            }
            cn.h3(msbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            re4 re4Var2 = this.R1;
            if (re4Var2 != null) {
                re4Var2.O(true);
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
        re4 re4Var = this.R1;
        if (re4Var != null) {
            re4Var.O(true);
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
            mj6 mj6Var = new mj6();
            mj6Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            mj6Var.b = str;
            mj6Var.d = this.a2;
            mj6Var.e = this.i2;
            mj6Var.f = this.h2;
            this.Y1.a(mj6Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.y0 && this.Z1 != 0) {
            mv6 mv6Var = (mv6) objArr[0];
            for (int i3 = 0; i3 < mv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) mv6Var.n(i3);
                if (webPage != null && this.Z1 == webPage.id) {
                    if (X0(webPage)) {
                        webPage = null;
                    }
                    this.a2 = webPage;
                    this.b2 = false;
                    this.Z1 = 0L;
                    re4 re4Var = this.R1;
                    if (re4Var != null) {
                        re4Var.O(true);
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
        j38.f(this.a).n(this, j38.y0);
    }

    @Override
    public final void show() {
        super.show();
        j38.f(this.a).b(this, j38.y0);
        cn.h3(new msb(this, (byte) 2), 150L);
    }
}
