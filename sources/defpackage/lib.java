package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class lib extends wz0 implements kv7 {
    public ea4 O1;
    public final xw3 P1;
    public final xw3 Q1;
    public final FrameLayout R1;
    public final o61 S1;
    public boolean T1;
    public boolean U1;
    public j85 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final hib b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public lib(Context context, br5 br5Var, clb clbVar, j85 j85Var) {
        super(context, null, true, true, 2, br5Var);
        this.b2 = new hib(this, (byte) 0);
        this.V1 = j85Var;
        G();
        O0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-15.0f);
        xw3 xw3Var = new xw3(context, fi6.M0(2131744189, null), true, false, -1, br5Var);
        this.P1 = xw3Var;
        xw3Var.d(new hib(this, (byte) 1));
        ww3 ww3Var = xw3Var.d;
        ww3Var.setHandlesColor(-12476440);
        ww3Var.setCursorColor(-11230757);
        ww3Var.setText("https://");
        ww3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(2131747077, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i = vxb.i6;
        int u0 = vxb.u0(i, this.H0);
        xyb.X(textView, i, br5Var);
        int M = bm.M(6.0f);
        int p1 = vxb.p1(0.12f, u0);
        int p12 = vxb.p1(0.15f, u0);
        tv9 g0 = vxb.g0(M, M, M, M, p1, p12, p12);
        tyb K = xyb.K(0.12f, i);
        tyb K2 = xyb.K(0.15f, i);
        textView.setBackground(g0);
        xyb.j(textView, g0, K, K2, br5Var);
        h9f.b(textView, 0.1f, 1.5f);
        xw3Var.addView(textView, x2f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        efb efbVar = new efb(this, textView, (byte) 21);
        textView.setOnClickListener(new gy8(this, efbVar, (byte) 28));
        efbVar.run();
        ww3Var.addTextChangedListener(new b00(this, efbVar, (byte) 14));
        xw3 xw3Var2 = new xw3(context, fi6.M0(2131744193, null), true, false, -1, br5Var);
        this.Q1 = xw3Var2;
        xw3Var2.d(new hib(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        o61 o61Var = new o61(br5Var, context, true);
        this.S1 = o61Var;
        o61Var.i(fi6.M0(2131744202, null), false, true);
        o61Var.setOnClickListener(new gib(this, (byte) 1));
        o61Var.setEnabled(V0(xw3Var.getText().toString()));
        frameLayout.addView(o61Var, x2f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        iib iibVar = new iib(this);
        iibVar.m = false;
        iibVar.C = false;
        iibVar.o(f73.h);
        iibVar.n(350L);
        this.j1.setItemAnimator(iibVar);
        ag9 ag9Var = this.j1;
        int i2 = this.s0;
        ag9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new is((kv7) this, context, (Object) clbVar, (byte) 5));
        ea4 ea4Var = this.O1;
        if (ea4Var != null) {
            ea4Var.O(false);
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
    public final zf9 B0(ag9 ag9Var) {
        ea4 ea4Var = new ea4(this.j1, getContext(), this.a, 0, true, new c9b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = ea4Var;
        return ea4Var;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131744199, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        hib hibVar = this.b2;
        bm.r(hibVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                ea4 ea4Var = this.O1;
                if (ea4Var != null) {
                    ea4Var.O(true);
                }
            }
            bm.g3(hibVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            ea4 ea4Var2 = this.O1;
            if (ea4Var2 != null) {
                ea4Var2.O(true);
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
        ea4 ea4Var = this.O1;
        if (ea4Var != null) {
            ea4Var.O(true);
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
            uc6 uc6Var = new uc6();
            uc6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            uc6Var.b = str;
            uc6Var.d = this.X1;
            uc6Var.e = this.f2;
            uc6Var.f = this.e2;
            this.V1.a(uc6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.y0 && this.W1 != 0) {
            ro6 ro6Var = (ro6) objArr[0];
            for (int i3 = 0; i3 < ro6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ro6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    ea4 ea4Var = this.O1;
                    if (ea4Var != null) {
                        ea4Var.O(true);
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
        ov7.f(this.a).n(this, ov7.y0);
    }

    @Override
    public final void show() {
        super.show();
        ov7.f(this.a).b(this, ov7.y0);
        bm.g3(new hib(this, (byte) 2), 150L);
    }
}
