package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class oqb extends k01 implements r18 {
    public md4 R1;
    public final nz3 S1;
    public final nz3 T1;
    public final FrameLayout U1;
    public final f71 V1;
    public boolean W1;
    public boolean X1;
    public cd5 Y1;
    public long Z1;
    public TLRPC.WebPage a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final kqb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public oqb(Context context, yv5 yv5Var, gtb gtbVar, cd5 cd5Var) {
        super(context, null, true, true, 2, yv5Var);
        this.e2 = new kqb(this, (byte) 0);
        this.Y1 = cd5Var;
        D();
        O0();
        this.B1 = cm.M(4.0f);
        this.C1 = cm.M(-15.0f);
        nz3 nz3Var = new nz3(context, on6.M0(2131744153, null), true, false, -1, yv5Var);
        this.S1 = nz3Var;
        nz3Var.d(new kqb(this, (byte) 1));
        mz3 mz3Var = nz3Var.d;
        mz3Var.setHandlesColor(-12476440);
        mz3Var.setCursorColor(-11230757);
        mz3Var.setText("https://");
        mz3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131747041, null));
        textView.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView.setGravity(17);
        int i = j6c.i6;
        int u0 = j6c.u0(i, this.K0);
        m7c.X(textView, i, yv5Var);
        int M = cm.M(6.0f);
        int p1 = j6c.p1(0.12f, u0);
        int p12 = j6c.p1(0.15f, u0);
        w2a g0 = j6c.g0(M, M, M, M, p1, p12, p12);
        i7c K = m7c.K(0.12f, i);
        i7c K2 = m7c.K(0.15f, i);
        textView.setBackground(g0);
        m7c.j(textView, g0, K, K2, yv5Var);
        nkf.b(textView, 0.1f, 1.5f);
        nz3Var.addView(textView, zdf.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        hob hobVar = new hob(this, textView, (byte) 7);
        textView.setOnClickListener(new g59(this, hobVar, (byte) 28));
        hobVar.run();
        mz3Var.addTextChangedListener(new h00(this, hobVar, (byte) 14));
        nz3 nz3Var2 = new nz3(context, on6.M0(2131744157, null), true, false, -1, yv5Var);
        this.T1 = nz3Var2;
        nz3Var2.d(new kqb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        f71 f71Var = new f71(yv5Var, context, true);
        this.V1 = f71Var;
        f71Var.i(on6.M0(2131744166, null), false, true);
        f71Var.setOnClickListener(new jqb(this, (byte) 1));
        f71Var.setEnabled(V0(nz3Var.getText().toString()));
        frameLayout.addView(f71Var, zdf.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        lqb lqbVar = new lqb(this);
        lqbVar.m = false;
        lqbVar.C = false;
        lqbVar.o(i83.h);
        lqbVar.n(350L);
        this.m1.setItemAnimator(lqbVar);
        bn9 bn9Var = this.m1;
        int i2 = this.v0;
        bn9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new js((r18) this, context, (Object) gtbVar, (byte) 5));
        md4 md4Var = this.R1;
        if (md4Var != null) {
            md4Var.O(false);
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
    public final an9 B0(bn9 bn9Var) {
        md4 md4Var = new md4(this.m1, getContext(), this.a, 0, true, new bhb(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = md4Var;
        return md4Var;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131744163, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean V0 = V0(str);
        kqb kqbVar = this.e2;
        cm.r(kqbVar);
        boolean z = this.b2;
        if (V0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                md4 md4Var = this.R1;
                if (md4Var != null) {
                    md4Var.O(true);
                }
            }
            cm.g3(kqbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            md4 md4Var2 = this.R1;
            if (md4Var2 != null) {
                md4Var2.O(true);
            }
        }
        this.V1.setEnabled(V0);
    }

    public final void U0() {
        this.b2 = false;
        this.a2 = null;
        if (this.c2 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
            this.c2 = 0;
        }
        md4 md4Var = this.R1;
        if (md4Var != null) {
            md4Var.O(true);
        }
    }

    public final boolean V0(String str) {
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

    public final void X0() {
        String str;
        if (!this.V1.h0) {
            return;
        }
        if (this.Y1 != null) {
            di6 di6Var = new di6();
            di6Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            di6Var.b = str;
            di6Var.d = this.a2;
            di6Var.e = this.i2;
            di6Var.f = this.h2;
            this.Y1.a(di6Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.y0 && this.Z1 != 0) {
            cu6 cu6Var = (cu6) objArr[0];
            for (int i3 = 0; i3 < cu6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) cu6Var.n(i3);
                if (webPage != null && this.Z1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.a2 = webPage;
                    this.b2 = false;
                    this.Z1 = 0L;
                    md4 md4Var = this.R1;
                    if (md4Var != null) {
                        md4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        cm.w1(this.S1.d);
        cm.w1(this.T1.d);
        super.dismiss();
        v18.f(this.a).n(this, v18.y0);
    }

    @Override
    public final void show() {
        super.show();
        v18.f(this.a).b(this, v18.y0);
        cm.g3(new kqb(this, (byte) 2), 150L);
    }
}
