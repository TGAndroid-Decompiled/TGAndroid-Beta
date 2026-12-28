package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.e;
public final class hn1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public hn1(yv1 yv1Var, qzc qzcVar, String str, boolean z, int i) {
        this.d = yv1Var;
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
                yv1 yv1Var = (yv1) eVar;
                String str = (String) serializable;
                Pattern pattern = qk.a;
                if (yv1Var.getParentActivity() != null) {
                    dz0 j = vs8.j(yv1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752117;
                    } else {
                        i = 2131752116;
                    }
                    j.R = ki6.M0(i, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(yv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(yv1Var.getParentActivity());
                    linearLayout.addView(textView, nqh.t(-1, -1, 0, 21, 0, 21, 8));
                    cke.X(textView, aje.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(nm.X2(ki6.a0("ChatWithAdminMessage", null, 2131752115, str, ki6.s(i3, false))));
                    TextView textView2 = new TextView(yv1Var.getParentActivity());
                    textView2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(nm.o());
                    textView2.setText(ki6.M0(2131748916, null));
                    cke.X(textView2, aje.Bi, null);
                    int M = nm.M(8.0f);
                    int i4 = aje.xi;
                    int v0 = aje.v0(null, i4, false);
                    int i5 = aje.zi;
                    int v02 = aje.v0(null, i5, false);
                    wu9 h0 = aje.h0(M, M, M, M, v0, v02, v02);
                    yje M2 = cke.M(i4);
                    yje M3 = cke.M(i5);
                    textView2.setBackground(h0);
                    cke.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, nqh.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new ki(j, (byte) 0));
                    return;
                }
                return;
            default:
                zm3 zm3Var = (zm3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = ki6.M0(2131743356, null);
                int i6 = aje.pj;
                SpannableStringBuilder S2 = nm.S2(M0, i6, 0, new nk3(zm3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                so2 so2Var = new so2(2131230879, 0);
                so2Var.y = aje.v0(null, i6, false);
                so2Var.L = 0.7f;
                so2Var.M = 0.7f;
                so2Var.I = nm.M(12.0f);
                spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
                nm.L2(S2, spannableString, ">");
                u41 b0 = u41.b0(zm3Var);
                if (z) {
                    i2 = 2131743357;
                } else {
                    i2 = 2131743358;
                }
                b0.I(2131623990, ki6.M0(i2, null), S2).j();
                gj7.w1(i3).V1().f(true, arrayList, new x3f((byte) 0));
                gj7.w1(i3).V1().a();
                return;
        }
    }

    public hn1(zm3 zm3Var, boolean z, int i, ArrayList arrayList) {
        this.d = zm3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
