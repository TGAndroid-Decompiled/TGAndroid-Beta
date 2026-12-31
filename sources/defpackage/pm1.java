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
public final class pm1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public pm1(wu1 wu1Var, s8d s8dVar, String str, boolean z, int i) {
        this.d = wu1Var;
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
                wu1 wu1Var = (wu1) eVar;
                String str = (String) serializable;
                Pattern pattern = sk.a;
                if (wu1Var.getParentActivity() != null) {
                    sy0 j = qp8.j(wu1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752117;
                    } else {
                        i = 2131752116;
                    }
                    j.R = rf6.M0(i, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(wu1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(wu1Var.getParentActivity());
                    linearLayout.addView(textView, g2i.t(-1, -1, 0, 21, 0, 21, 8));
                    bwe.X(textView, ave.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pm.X2(rf6.a0("ChatWithAdminMessage", null, 2131752115, str, rf6.s(i3, false))));
                    TextView textView2 = new TextView(wu1Var.getParentActivity());
                    textView2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pm.o());
                    textView2.setText(rf6.M0(2131748916, null));
                    bwe.X(textView2, ave.Bi, null);
                    int M = pm.M(8.0f);
                    int i4 = ave.xi;
                    int v0 = ave.v0(null, i4, false);
                    int i5 = ave.zi;
                    int v02 = ave.v0(null, i5, false);
                    rq9 h0 = ave.h0(M, M, M, M, v0, v02, v02);
                    xve M2 = bwe.M(i4);
                    xve M3 = bwe.M(i5);
                    textView2.setBackground(h0);
                    bwe.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, g2i.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new mi(j, (byte) 0));
                    return;
                }
                return;
            default:
                jl3 jl3Var = (jl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = rf6.M0(2131743320, null);
                int i6 = ave.pj;
                SpannableStringBuilder S2 = pm.S2(M0, i6, 0, new xi3(jl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                fn2 fn2Var = new fn2(2131230879, 0);
                fn2Var.y = ave.v0(null, i6, false);
                fn2Var.L = 0.7f;
                fn2Var.M = 0.7f;
                fn2Var.I = pm.M(12.0f);
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                pm.L2(S2, spannableString, ">");
                j41 b0 = j41.b0(jl3Var);
                if (z) {
                    i2 = 2131743321;
                } else {
                    i2 = 2131743322;
                }
                b0.I(2131623990, rf6.M0(i2, null), S2).j();
                gg7.w1(i3).V1().f(true, arrayList, new q6f((byte) 1));
                gg7.w1(i3).V1().a();
                return;
        }
    }

    public pm1(jl3 jl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = jl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
