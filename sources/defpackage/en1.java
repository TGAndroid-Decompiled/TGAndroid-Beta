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
public final class en1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public en1(gw1 gw1Var, TLRPC.User user, String str, boolean z, int i) {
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
                Pattern pattern = dk.a;
                if (gw1Var.getParentActivity() != null) {
                    vy0 i4 = zs8.i(gw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752153;
                    } else {
                        i = 2131752152;
                    }
                    i4.O = fi6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(gw1Var.getParentActivity());
                    linearLayout.addView(textView, x2f.t(-1, -1, 0, 21, 0, 21, 8));
                    xyb.X(textView, vxb.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(bm.V2(fi6.a0("ChatWithAdminMessage", null, 2131752151, str, fi6.s(i3, false))));
                    TextView textView2 = new TextView(gw1Var.getParentActivity());
                    textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(bm.o());
                    textView2.setText(fi6.M0(2131748995, null));
                    xyb.X(textView2, vxb.Bi, null);
                    int M = bm.M(8.0f);
                    int i5 = vxb.xi;
                    int v0 = vxb.v0(null, i5, false);
                    int i6 = vxb.zi;
                    int v02 = vxb.v0(null, i6, false);
                    tv9 g0 = vxb.g0(M, M, M, M, v0, v02, v02);
                    tyb M2 = xyb.M(i5);
                    tyb M3 = xyb.M(i6);
                    textView2.setBackground(g0);
                    xyb.j(textView2, g0, M2, M3, null);
                    linearLayout.addView(textView2, x2f.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new lh(i4, (byte) 0));
                    return;
                }
                return;
            default:
                nm3 nm3Var = (nm3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = fi6.M0(2131743465, null);
                int i7 = vxb.pj;
                SpannableStringBuilder Q2 = bm.Q2(M0, i7, 0, new xj3(nm3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                ip2 ip2Var = new ip2(2131230878, 0);
                ip2Var.y = vxb.v0(null, i7, false);
                ip2Var.I = 0.7f;
                ip2Var.J = 0.7f;
                ip2Var.F = bm.M(12.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                bm.J2(Q2, spannableString, ">");
                m41 b0 = m41.b0(nm3Var);
                if (z) {
                    i2 = 2131743466;
                } else {
                    i2 = 2131743467;
                }
                b0.I(2131623990, fi6.M0(i2, null), Q2).j();
                ij7.s1(i3).R1().f(true, arrayList, new tic((byte) 0));
                ij7.s1(i3).R1().a();
                return;
        }
    }

    public en1(nm3 nm3Var, boolean z, int i, ArrayList arrayList) {
        this.d = nm3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
