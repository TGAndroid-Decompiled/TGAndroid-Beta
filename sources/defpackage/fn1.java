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
public final class fn1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public fn1(hw1 hw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = hw1Var;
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
                hw1 hw1Var = (hw1) eVar;
                String str = (String) serializable;
                Pattern pattern = ck.a;
                if (hw1Var.getParentActivity() != null) {
                    vy0 i4 = zr8.i(hw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752153;
                    } else {
                        i = 2131752152;
                    }
                    i4.O = jh6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(hw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(hw1Var.getParentActivity());
                    linearLayout.addView(textView, b1f.t(-1, -1, 0, 21, 0, 21, 8));
                    hxb.X(textView, jwb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(am.V2(jh6.a0("ChatWithAdminMessage", null, 2131752151, str, jh6.s(i3, false))));
                    TextView textView2 = new TextView(hw1Var.getParentActivity());
                    textView2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(am.o());
                    textView2.setText(jh6.M0(2131749004, null));
                    hxb.X(textView2, jwb.Hi, null);
                    int M = am.M(8.0f);
                    int i5 = jwb.Di;
                    int x0 = jwb.x0(null, i5, false);
                    int i6 = jwb.Fi;
                    int x02 = jwb.x0(null, i6, false);
                    pg0 i0 = jwb.i0(M, M, M, M, x0, x02, x02);
                    dxb M2 = hxb.M(i5);
                    dxb M3 = hxb.M(i6);
                    textView2.setBackground(i0);
                    hxb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, b1f.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new kh(i4, (byte) 0));
                    return;
                }
                return;
            default:
                am3 am3Var = (am3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = jh6.M0(2131743481, null);
                int i7 = jwb.vj;
                SpannableStringBuilder Q2 = am.Q2(M0, i7, 0, new kj3(am3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                wo2 wo2Var = new wo2(2131230878, 0);
                wo2Var.y = jwb.x0(null, i7, false);
                wo2Var.I = 0.7f;
                wo2Var.J = 0.7f;
                wo2Var.F = am.M(12.0f);
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                am.J2(Q2, spannableString, ">");
                m41 b0 = m41.b0(am3Var);
                if (z) {
                    i2 = 2131743482;
                } else {
                    i2 = 2131743483;
                }
                b0.I(2131623990, jh6.M0(i2, null), Q2).j();
                li7.s1(i3).R1().f(true, arrayList, new ahc((byte) 0));
                li7.s1(i3).R1().a();
                return;
        }
    }

    public fn1(am3 am3Var, boolean z, int i, ArrayList arrayList) {
        this.d = am3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
