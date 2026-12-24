package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class vkb extends sz0 implements tw7 {
    public ea4 O1;
    public final bx3 P1;
    public final bx3 Q1;
    public final FrameLayout R1;
    public final l61 S1;
    public boolean T1;
    public boolean U1;
    public w85 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final rkb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public vkb(Context context, rr5 rr5Var, nnb nnbVar, w85 w85Var) {
        super(context, null, true, true, 2, rr5Var);
        this.b2 = new rkb(this, (byte) 0);
        this.V1 = w85Var;
        F();
        P0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-15.0f);
        bx3 bx3Var = new bx3(context, wi6.M0(2131744110, null), true, false, -1, rr5Var);
        this.P1 = bx3Var;
        bx3Var.d(new rkb(this, (byte) 1));
        ax3 ax3Var = bx3Var.d;
        ax3Var.setHandlesColor(-12476440);
        ax3Var.setCursorColor(-11230757);
        ax3Var.setText("https://");
        ax3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131747028, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i = p0c.i6;
        int u0 = p0c.u0(i, this.H0);
        r1c.X(textView, i, rr5Var);
        int M = bm.M(6.0f);
        int p1 = p0c.p1(0.12f, u0);
        int p12 = p0c.p1(0.15f, u0);
        tx9 h0 = p0c.h0(M, M, M, M, p1, p12, p12);
        n1c K = r1c.K(0.12f, i);
        n1c K2 = r1c.K(0.15f, i);
        textView.setBackground(h0);
        r1c.j(textView, h0, K, K2, rr5Var);
        cdf.b(textView, 0.1f, 1.5f);
        bx3Var.addView(textView, o6f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        ijb ijbVar = new ijb(this, textView, (byte) 3);
        textView.setOnClickListener(new b09(this, ijbVar, (byte) 28));
        ijbVar.run();
        ax3Var.addTextChangedListener(new c00(this, ijbVar, (byte) 14));
        bx3 bx3Var2 = new bx3(context, wi6.M0(2131744114, null), true, false, -1, rr5Var);
        this.Q1 = bx3Var2;
        bx3Var2.d(new rkb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        l61 l61Var = new l61(rr5Var, context, true);
        this.S1 = l61Var;
        l61Var.i(wi6.M0(2131744123, null), false, true);
        l61Var.setOnClickListener(new qkb(this, (byte) 1));
        l61Var.setEnabled(W0(bx3Var.getText().toString()));
        frameLayout.addView(l61Var, o6f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        skb skbVar = new skb(this);
        skbVar.m = false;
        skbVar.C = false;
        skbVar.o(a73.h);
        skbVar.n(350L);
        this.j1.setItemAnimator(skbVar);
        bi9 bi9Var = this.j1;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new is((tw7) this, context, (Object) nnbVar, (byte) 5));
        ea4 ea4Var = this.O1;
        if (ea4Var != null) {
            ea4Var.O(false);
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
    public final ai9 C0(bi9 bi9Var) {
        ea4 ea4Var = new ea4(this.j1, getContext(), this.a, 0, true, new bbb(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = ea4Var;
        return ea4Var;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131744120, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean W0 = W0(str);
        rkb rkbVar = this.b2;
        bm.r(rkbVar);
        boolean z = this.Y1;
        if (W0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                ea4 ea4Var = this.O1;
                if (ea4Var != null) {
                    ea4Var.O(true);
                }
            }
            bm.h3(rkbVar, 700L);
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
        this.S1.setEnabled(W0);
    }

    public final void V0() {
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

    public final boolean W0(String str) {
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

    public final void Y0() {
        String str;
        if (!this.S1.e0) {
            return;
        }
        if (this.V1 != null) {
            ld6 ld6Var = new ld6();
            ld6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            ld6Var.b = str;
            ld6Var.d = this.X1;
            ld6Var.e = this.f2;
            ld6Var.f = this.e2;
            this.V1.a(ld6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.y0 && this.W1 != 0) {
            kp6 kp6Var = (kp6) objArr[0];
            for (int i3 = 0; i3 < kp6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) kp6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (X0(webPage)) {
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
        bm.x1(this.P1.d);
        bm.x1(this.Q1.d);
        super.dismiss();
        xw7.f(this.a).n(this, xw7.y0);
    }

    @Override
    public final void show() {
        super.show();
        xw7.f(this.a).b(this, xw7.y0);
        bm.h3(new rkb(this, (byte) 2), 150L);
    }
}
