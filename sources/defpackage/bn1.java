package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bn1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public bn1(zv1 zv1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = zv1Var;
        this.e = str;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        byte b = this.a;
        Serializable serializable = this.e;
        int i3 = this.c;
        boolean z = this.b;
        e eVar = this.d;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) eVar;
                String str = (String) serializable;
                Pattern pattern = dk.a;
                if (zv1Var.getParentActivity() != null) {
                    ry0 j = vu8.j(zv1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752150;
                    } else {
                        i = 2131752149;
                    }
                    j.O = wi6.M0(i, null);
                    j.P = true;
                    LinearLayout linearLayout = new LinearLayout(zv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(zv1Var.getParentActivity());
                    linearLayout.addView(textView, n6f.t(-1, -1, 0, 21, 0, 21, 8));
                    r1c.X(textView, p0c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(bm.W2(wi6.a0("ChatWithAdminMessage", null, 2131752148, str, wi6.s(i3, false))));
                    TextView textView2 = new TextView(zv1Var.getParentActivity());
                    textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(bm.o());
                    textView2.setText(wi6.M0(2131748946, null));
                    r1c.X(textView2, p0c.Bi, null);
                    int M = bm.M(8.0f);
                    int i4 = p0c.xi;
                    int v0 = p0c.v0(null, i4, false);
                    int i5 = p0c.zi;
                    int v02 = p0c.v0(null, i5, false);
                    tx9 h0 = p0c.h0(M, M, M, M, v0, v02, v02);
                    n1c M2 = r1c.M(i4);
                    n1c M3 = r1c.M(i5);
                    textView2.setBackground(h0);
                    r1c.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, n6f.t(-1, 48, 0, 16, 12, 16, 8));
                    j.N = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new lh(j, (byte) 0));
                    return;
                }
                return;
            default:
                om3 om3Var = (om3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = wi6.M0(2131743384, null);
                int i6 = p0c.pj;
                SpannableStringBuilder R2 = bm.R2(M0, i6, 0, new yj3(om3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                gp2 gp2Var = new gp2(2131230878, 0);
                gp2Var.y = p0c.v0(null, i6, false);
                gp2Var.I = 0.7f;
                gp2Var.J = 0.7f;
                gp2Var.F = bm.M(12.0f);
                spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
                bm.K2(R2, spannableString, ">");
                j41 b0 = j41.b0(om3Var);
                if (z) {
                    i2 = 2131743385;
                } else {
                    i2 = 2131743386;
                }
                b0.I(2131623990, wi6.M0(i2, null), R2).j();
                pk7.u1(i3).T1().f(true, arrayList, new slc((byte) 0));
                pk7.u1(i3).T1().a();
                return;
        }
    }

    public bn1(om3 om3Var, boolean z, int i, ArrayList arrayList) {
        this.d = om3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
