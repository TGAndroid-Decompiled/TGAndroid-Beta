package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class agb extends mz0 implements nt7 {
    public j94 O1;
    public final dw3 P1;
    public final dw3 Q1;
    public final FrameLayout R1;
    public final b61 S1;
    public boolean T1;
    public boolean U1;
    public d75 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final wfb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public agb(Context context, xo5 xo5Var, qib qibVar, d75 d75Var) {
        super(context, null, true, true, 2, xo5Var);
        this.b2 = new wfb(this, (byte) 0);
        this.V1 = d75Var;
        F();
        O0();
        this.y1 = pl.M(4.0f);
        this.z1 = pl.M(-15.0f);
        dw3 dw3Var = new dw3(context, ag6.M0(2131744227, null), true, false, -1, xo5Var);
        this.P1 = dw3Var;
        wfb wfbVar = new wfb(this, (byte) 1);
        cw3 cw3Var = dw3Var.d;
        cw3Var.setImeOptions(6);
        cw3Var.setOnEditorActionListener(new xy1(wfbVar, (byte) 2));
        cw3Var.setHandlesColor(-12476440);
        cw3Var.setCursorColor(-11230757);
        cw3Var.setText("https://");
        cw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131747109, null));
        textView.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        textView.setGravity(17);
        int i = lvb.o6;
        int v0 = lvb.v0(i, this.H0);
        jwb.X(textView, i, xo5Var);
        int M = pl.M(6.0f);
        int p1 = lvb.p1(0.12f, v0);
        int p12 = lvb.p1(0.15f, v0);
        fg0 i0 = lvb.i0(M, M, M, M, p1, p12, p12);
        fwb K = jwb.K(0.12f, i);
        fwb K2 = jwb.K(0.15f, i);
        textView.setBackground(i0);
        jwb.j(textView, i0, K, K2, xo5Var);
        x6f.b(textView, 0.1f, 1.5f);
        dw3Var.addView(textView, j0f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        xdb xdbVar = new xdb(this, textView, (byte) 11);
        textView.setOnClickListener(new o39(this, xdbVar, (byte) 28));
        xdbVar.run();
        cw3Var.addTextChangedListener(new qz(this, xdbVar, (byte) 18));
        dw3 dw3Var2 = new dw3(context, ag6.M0(2131744231, null), true, false, -1, xo5Var);
        this.Q1 = dw3Var2;
        wfb wfbVar2 = new wfb(this, (byte) 1);
        cw3 cw3Var2 = dw3Var2.d;
        cw3Var2.setImeOptions(6);
        cw3Var2.setOnEditorActionListener(new xy1(wfbVar2, (byte) 2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        b61 b61Var = new b61(xo5Var, context, true);
        this.S1 = b61Var;
        b61Var.i(ag6.M0(2131744240, null), false, true);
        b61Var.setOnClickListener(new vfb(this, (byte) 1));
        b61Var.setEnabled(V0(dw3Var.getText().toString()));
        frameLayout.addView(b61Var, j0f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        xfb xfbVar = new xfb(this);
        xfbVar.m = false;
        xfbVar.C = false;
        xfbVar.o(j63.h);
        xfbVar.n(350L);
        this.j1.setItemAnimator(xfbVar);
        td9 td9Var = this.j1;
        int i2 = this.s0;
        td9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new vr((nt7) this, context, (Object) qibVar, (byte) 5));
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
    public final sd9 B0(td9 td9Var) {
        j94 j94Var = new j94(this.j1, getContext(), this.a, 0, true, new o6b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = j94Var;
        return j94Var;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131744237, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        wfb wfbVar = this.b2;
        pl.r(wfbVar);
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
            pl.f3(wfbVar, 700L);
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
            pa6 pa6Var = new pa6();
            pa6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            pa6Var.b = str;
            pa6Var.d = this.X1;
            pa6Var.e = this.f2;
            pa6Var.f = this.e2;
            this.V1.a(pa6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.y0 && this.W1 != 0) {
            lm6 lm6Var = (lm6) objArr[0];
            for (int i3 = 0; i3 < lm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) lm6Var.n(i3);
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
        pl.v1(this.P1.d);
        pl.v1(this.Q1.d);
        super.dismiss();
        rt7.f(this.a).n(this, rt7.y0);
    }

    @Override
    public final void show() {
        super.show();
        rt7.f(this.a).b(this, rt7.y0);
        pl.f3(new wfb(this, (byte) 2), 150L);
    }
}
