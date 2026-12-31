package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
public final class qbb extends sz0 implements ss7 {
    public v84 R1;
    public final zv3 S1;
    public final zv3 T1;
    public final FrameLayout U1;
    public final k61 V1;
    public boolean W1;
    public boolean X1;
    public i75 Y1;
    public long Z1;
    public tcd a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final mbb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public qbb(Context context, do5 do5Var, deb debVar, i75 i75Var) {
        super(context, null, true, true, 2, do5Var);
        this.e2 = new mbb(this, (byte) 0);
        this.Y1 = i75Var;
        D();
        P0();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-15.0f);
        zv3 zv3Var = new zv3(context, rf6.M0(2131744046, null), true, false, -1, do5Var);
        this.S1 = zv3Var;
        zv3Var.d(new mbb(this, (byte) 1));
        yv3 yv3Var = zv3Var.d;
        yv3Var.setHandlesColor(-12476440);
        yv3Var.setCursorColor(-11230757);
        yv3Var.setText("https://");
        yv3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131746967, null));
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView.setGravity(17);
        int i = ave.i6;
        int u0 = ave.u0(i, this.K0);
        bwe.X(textView, i, do5Var);
        int M = pm.M(6.0f);
        int q1 = ave.q1(0.12f, u0);
        int q12 = ave.q1(0.15f, u0);
        rq9 h0 = ave.h0(M, M, M, M, q1, q12, q12);
        xve K = bwe.K(0.12f, i);
        xve K2 = bwe.K(0.15f, i);
        textView.setBackground(h0);
        bwe.j(textView, h0, K, K2, do5Var);
        u8i.b(textView, 0.1f, 1.5f);
        zv3Var.addView(textView, g2i.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        q8b q8bVar = new q8b(this, textView, (byte) 17);
        textView.setOnClickListener(new su8(this, q8bVar, (byte) 27));
        q8bVar.run();
        yv3Var.addTextChangedListener(new m00(this, q8bVar, (byte) 16));
        zv3 zv3Var2 = new zv3(context, rf6.M0(2131744050, null), true, false, -1, do5Var);
        this.T1 = zv3Var2;
        zv3Var2.d(new mbb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        k61 k61Var = new k61(do5Var, context, true);
        this.V1 = k61Var;
        k61Var.i(rf6.M0(2131744059, null), false, true);
        k61Var.setOnClickListener(new lbb(this, (byte) 1));
        k61Var.setEnabled(W0(zv3Var.getText().toString()));
        frameLayout.addView(k61Var, g2i.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        nbb nbbVar = new nbb(this);
        nbbVar.m = false;
        nbbVar.C = false;
        nbbVar.o(t43.h);
        nbbVar.n(350L);
        this.m1.setItemAnimator(nbbVar);
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new ws((ss7) this, context, (Object) debVar, (byte) 5));
        v84 v84Var = this.R1;
        if (v84Var != null) {
            v84Var.O(false);
        }
    }

    public static boolean X0(tcd tcdVar) {
        if (!(tcdVar instanceof jdd)) {
            if (!TextUtils.isEmpty(tcdVar.title) || !TextUtils.isEmpty(tcdVar.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        v84 v84Var = new v84(this.m1, getContext(), this.a, 0, true, new j2b(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = v84Var;
        return v84Var;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131744056, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        mbb mbbVar = this.e2;
        pm.r(mbbVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                v84 v84Var = this.R1;
                if (v84Var != null) {
                    v84Var.O(true);
                }
            }
            pm.i3(mbbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            v84 v84Var2 = this.R1;
            if (v84Var2 != null) {
                v84Var2.O(true);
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
        v84 v84Var = this.R1;
        if (v84Var != null) {
            v84Var.O(true);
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
            r96 r96Var = new r96();
            r96Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            r96Var.b = str;
            r96Var.d = this.a2;
            r96Var.e = this.i2;
            r96Var.f = this.h2;
            this.Y1.a(r96Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.y0 && this.Z1 != 0) {
            bm6 bm6Var = (bm6) objArr[0];
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                tcd tcdVar = (tcd) bm6Var.n(i3);
                if (tcdVar != null && this.Z1 == tcdVar.id) {
                    if (X0(tcdVar)) {
                        tcdVar = null;
                    }
                    this.a2 = tcdVar;
                    this.b2 = false;
                    this.Z1 = 0L;
                    v84 v84Var = this.R1;
                    if (v84Var != null) {
                        v84Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        pm.x1(this.S1.d);
        pm.x1(this.T1.d);
        super.dismiss();
        ws7.f(this.a).n(this, ws7.y0);
    }

    @Override
    public final void show() {
        super.show();
        ws7.f(this.a).b(this, ws7.y0);
        pm.i3(new mbb(this, (byte) 2), 150L);
    }
}
