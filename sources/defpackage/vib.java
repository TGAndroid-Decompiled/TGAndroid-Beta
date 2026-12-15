package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class vib extends wz0 implements ov7 {
    public ha4 O1;
    public final ax3 P1;
    public final ax3 Q1;
    public final FrameLayout R1;
    public final o61 S1;
    public boolean T1;
    public boolean U1;
    public m85 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final rib b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public vib(Context context, er5 er5Var, mlb mlbVar, m85 m85Var) {
        super(context, null, true, true, 2, er5Var);
        this.b2 = new rib(this, (byte) 0);
        this.V1 = m85Var;
        G();
        O0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-15.0f);
        ax3 ax3Var = new ax3(context, ii6.M0(2131744189, null), true, false, -1, er5Var);
        this.P1 = ax3Var;
        ax3Var.d(new rib(this, (byte) 1));
        zw3 zw3Var = ax3Var.d;
        zw3Var.setHandlesColor(-12476440);
        zw3Var.setCursorColor(-11230757);
        zw3Var.setText("https://");
        zw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(ii6.M0(2131747077, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i = eyb.i6;
        int u0 = eyb.u0(i, this.H0);
        gzb.X(textView, i, er5Var);
        int M = bm.M(6.0f);
        int p1 = eyb.p1(0.12f, u0);
        int p12 = eyb.p1(0.15f, u0);
        xv9 g0 = eyb.g0(M, M, M, M, p1, p12, p12);
        czb K = gzb.K(0.12f, i);
        czb K2 = gzb.K(0.15f, i);
        textView.setBackground(g0);
        gzb.j(textView, g0, K, K2, er5Var);
        t9f.b(textView, 0.1f, 1.5f);
        ax3Var.addView(textView, j3f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        teb tebVar = new teb(this, textView, (byte) 22);
        textView.setOnClickListener(new ly8(this, tebVar, (byte) 28));
        tebVar.run();
        zw3Var.addTextChangedListener(new b00(this, tebVar, (byte) 14));
        ax3 ax3Var2 = new ax3(context, ii6.M0(2131744193, null), true, false, -1, er5Var);
        this.Q1 = ax3Var2;
        ax3Var2.d(new rib(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        o61 o61Var = new o61(er5Var, context, true);
        this.S1 = o61Var;
        o61Var.i(ii6.M0(2131744202, null), false, true);
        o61Var.setOnClickListener(new qib(this, (byte) 1));
        o61Var.setEnabled(V0(ax3Var.getText().toString()));
        frameLayout.addView(o61Var, j3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        sib sibVar = new sib(this);
        sibVar.m = false;
        sibVar.C = false;
        sibVar.o(f73.h);
        sibVar.n(350L);
        this.j1.setItemAnimator(sibVar);
        eg9 eg9Var = this.j1;
        int i2 = this.s0;
        eg9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new is((ov7) this, context, (Object) mlbVar, (byte) 5));
        ha4 ha4Var = this.O1;
        if (ha4Var != null) {
            ha4Var.O(false);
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
    public final dg9 B0(eg9 eg9Var) {
        ha4 ha4Var = new ha4(this.j1, getContext(), this.a, 0, true, new g9b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = ha4Var;
        return ha4Var;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131744199, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        rib ribVar = this.b2;
        bm.r(ribVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                ha4 ha4Var = this.O1;
                if (ha4Var != null) {
                    ha4Var.O(true);
                }
            }
            bm.g3(ribVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            ha4 ha4Var2 = this.O1;
            if (ha4Var2 != null) {
                ha4Var2.O(true);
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
        ha4 ha4Var = this.O1;
        if (ha4Var != null) {
            ha4Var.O(true);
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
            xc6 xc6Var = new xc6();
            xc6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            xc6Var.b = str;
            xc6Var.d = this.X1;
            xc6Var.e = this.f2;
            xc6Var.f = this.e2;
            this.V1.a(xc6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.y0 && this.W1 != 0) {
            uo6 uo6Var = (uo6) objArr[0];
            for (int i3 = 0; i3 < uo6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) uo6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    ha4 ha4Var = this.O1;
                    if (ha4Var != null) {
                        ha4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        bm.w1(this.P1.d);
        bm.w1(this.Q1.d);
        super.dismiss();
        sv7.f(this.a).n(this, sv7.y0);
    }

    @Override
    public final void show() {
        super.show();
        sv7.f(this.a).b(this, sv7.y0);
        bm.g3(new rib(this, (byte) 2), 150L);
    }
}
