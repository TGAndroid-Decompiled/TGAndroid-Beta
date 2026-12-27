package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ksb extends e11 implements a38 {
    public ke4 R1;
    public final q04 S1;
    public final q04 T1;
    public final FrameLayout U1;
    public final z71 V1;
    public boolean W1;
    public boolean X1;
    public ee5 Y1;
    public long Z1;
    public TLRPC.WebPage a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final gsb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public ksb(Context context, ww5 ww5Var, bvb bvbVar, ee5 ee5Var) {
        super(context, null, true, true, 2, ww5Var);
        this.e2 = new gsb(this, (byte) 0);
        this.Y1 = ee5Var;
        D();
        P0();
        this.B1 = an.M(4.0f);
        this.C1 = an.M(-15.0f);
        q04 q04Var = new q04(context, qo6.M0(2131744082, null), true, false, -1, ww5Var);
        this.S1 = q04Var;
        q04Var.d(new gsb(this, (byte) 1));
        p04 p04Var = q04Var.d;
        p04Var.setHandlesColor(-12476440);
        p04Var.setCursorColor(-11230757);
        p04Var.setText("https://");
        p04Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131747000, null));
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView.setGravity(17);
        int i = ord.i6;
        int u0 = ord.u0(i, this.K0);
        qsd.X(textView, i, ww5Var);
        int M = an.M(6.0f);
        int q1 = ord.q1(0.12f, u0);
        int q12 = ord.q1(0.15f, u0);
        e4a h0 = ord.h0(M, M, M, M, q1, q12, q12);
        msd K = qsd.K(0.12f, i);
        msd K2 = qsd.K(0.15f, i);
        textView.setBackground(h0);
        qsd.j(textView, h0, K, K2, ww5Var);
        m6h.b(textView, 0.1f, 1.5f);
        q04Var.addView(textView, tzg.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        lpb lpbVar = new lpb(this, textView, (byte) 15);
        textView.setOnClickListener(new n69(this, lpbVar, (byte) 28));
        lpbVar.run();
        p04Var.addTextChangedListener(new f10(this, lpbVar, (byte) 14));
        q04 q04Var2 = new q04(context, qo6.M0(2131744086, null), true, false, -1, ww5Var);
        this.T1 = q04Var2;
        q04Var2.d(new gsb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        z71 z71Var = new z71(ww5Var, context, true);
        this.V1 = z71Var;
        z71Var.i(qo6.M0(2131744095, null), false, true);
        z71Var.setOnClickListener(new fsb(this, (byte) 1));
        z71Var.setEnabled(W0(q04Var.getText().toString()));
        frameLayout.addView(z71Var, tzg.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        hsb hsbVar = new hsb(this);
        hsbVar.m = false;
        hsbVar.C = false;
        hsbVar.o(d93.h);
        hsbVar.n(350L);
        this.m1.setItemAnimator(hsbVar);
        oo9 oo9Var = this.m1;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new ht((a38) this, context, (Object) bvbVar, (byte) 5));
        ke4 ke4Var = this.R1;
        if (ke4Var != null) {
            ke4Var.O(false);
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
    public final no9 C0(oo9 oo9Var) {
        ke4 ke4Var = new ke4(this.m1, getContext(), this.a, 0, true, new sib(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = ke4Var;
        return ke4Var;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131744092, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        gsb gsbVar = this.e2;
        an.r(gsbVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                ke4 ke4Var = this.R1;
                if (ke4Var != null) {
                    ke4Var.O(true);
                }
            }
            an.i3(gsbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            ke4 ke4Var2 = this.R1;
            if (ke4Var2 != null) {
                ke4Var2.O(true);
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
        ke4 ke4Var = this.R1;
        if (ke4Var != null) {
            ke4Var.O(true);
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
            gj6 gj6Var = new gj6();
            gj6Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            gj6Var.b = str;
            gj6Var.d = this.a2;
            gj6Var.e = this.i2;
            gj6Var.f = this.h2;
            this.Y1.a(gj6Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.y0 && this.Z1 != 0) {
            fv6 fv6Var = (fv6) objArr[0];
            for (int i3 = 0; i3 < fv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) fv6Var.n(i3);
                if (webPage != null && this.Z1 == webPage.id) {
                    if (X0(webPage)) {
                        webPage = null;
                    }
                    this.a2 = webPage;
                    this.b2 = false;
                    this.Z1 = 0L;
                    ke4 ke4Var = this.R1;
                    if (ke4Var != null) {
                        ke4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        an.x1(this.S1.d);
        an.x1(this.T1.d);
        super.dismiss();
        e38.f(this.a).n(this, e38.y0);
    }

    @Override
    public final void show() {
        super.show();
        e38.f(this.a).b(this, e38.y0);
        an.i3(new gsb(this, (byte) 2), 150L);
    }
}
