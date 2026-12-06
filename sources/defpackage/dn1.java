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
public final class dn1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public dn1(gw1 gw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = gw1Var;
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
                gw1 gw1Var = (gw1) eVar;
                String str = (String) serializable;
                Pattern pattern = xj.a;
                if (gw1Var.getParentActivity() != null) {
                    qy0 i4 = er8.i(gw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752152;
                    } else {
                        i = 2131752151;
                    }
                    i4.O = fg6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(gw1Var.getParentActivity());
                    linearLayout.addView(textView, n0f.t(-1, -1, 0, 21, 0, 21, 8));
                    qwb.X(textView, svb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(ul.U2(fg6.a0("ChatWithAdminMessage", null, 2131752150, str, fg6.s(i3, false))));
                    TextView textView2 = new TextView(gw1Var.getParentActivity());
                    textView2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(ul.o());
                    textView2.setText(fg6.M0(2131749021, null));
                    qwb.X(textView2, svb.Hi, null);
                    int M = ul.M(8.0f);
                    int i5 = svb.Di;
                    int x0 = svb.x0(null, i5, false);
                    int i6 = svb.Fi;
                    int x02 = svb.x0(null, i6, false);
                    kg0 i0 = svb.i0(M, M, M, M, x0, x02, x02);
                    mwb M2 = qwb.M(i5);
                    mwb M3 = qwb.M(i6);
                    textView2.setBackground(i0);
                    qwb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, n0f.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new fh(i4, (byte) 0));
                    return;
                }
                return;
            default:
                xl3 xl3Var = (xl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = fg6.M0(2131743504, null);
                int i7 = svb.vj;
                SpannableStringBuilder P2 = ul.P2(M0, i7, 0, new gj3(xl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                ro2 ro2Var = new ro2(2131230878, 0);
                ro2Var.y = svb.x0(null, i7, false);
                ro2Var.I = 0.7f;
                ro2Var.J = 0.7f;
                ro2Var.F = ul.M(12.0f);
                spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
                ul.I2(P2, spannableString, ">");
                h41 b0 = h41.b0(xl3Var);
                if (z) {
                    i2 = 2131743505;
                } else {
                    i2 = 2131743506;
                }
                b0.I(2131623990, fg6.M0(i2, null), P2).j();
                qh7.s1(i3).R1().f(true, arrayList, new t7c((byte) 1));
                qh7.s1(i3).R1().a();
                return;
        }
    }

    public dn1(xl3 xl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = xl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
