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
public final class jm1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public jm1(ov1 ov1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = ov1Var;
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
                ov1 ov1Var = (ov1) eVar;
                String str = (String) serializable;
                Pattern pattern = ij.a;
                if (ov1Var.getParentActivity() != null) {
                    yx0 i4 = zo8.i(ov1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752151;
                    } else {
                        i = 2131752150;
                    }
                    i4.O = ue6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(ov1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(ov1Var.getParentActivity());
                    linearLayout.addView(textView, vxe.t(-1, -1, 0, 21, 0, 21, 8));
                    cub.X(textView, etb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(gl.T2(ue6.a0("ChatWithAdminMessage", null, 2131752149, str, ue6.s(i3, false))));
                    TextView textView2 = new TextView(ov1Var.getParentActivity());
                    textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(gl.o());
                    textView2.setText(ue6.M0(2131749020, null));
                    cub.X(textView2, etb.Ji, null);
                    int M = gl.M(8.0f);
                    int i5 = etb.Fi;
                    int w0 = etb.w0(null, i5, false);
                    int i6 = etb.Hi;
                    int w02 = etb.w0(null, i6, false);
                    rf0 i0 = etb.i0(M, M, M, M, w0, w02, w02);
                    ytb M2 = cub.M(i5);
                    ytb M3 = cub.M(i6);
                    textView2.setBackground(i0);
                    cub.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, vxe.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new qg(i4, (byte) 0));
                    return;
                }
                return;
            default:
                yk3 yk3Var = (yk3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = ue6.M0(2131743549, null);
                int i7 = etb.xj;
                SpannableStringBuilder O2 = gl.O2(M0, i7, 0, new hi3(yk3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                zn2 zn2Var = new zn2(2131230878, 0);
                zn2Var.y = etb.w0(null, i7, false);
                zn2Var.I = 0.7f;
                zn2Var.J = 0.7f;
                zn2Var.F = gl.M(12.0f);
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
                gl.H2(O2, spannableString, ">");
                p31 b0 = p31.b0(yk3Var);
                if (z) {
                    i2 = 2131743550;
                } else {
                    i2 = 2131743551;
                }
                b0.I(2131623990, ue6.M0(i2, null), O2).j();
                fg7.s1(i3).R1().f(true, arrayList, new g5c((byte) 1));
                fg7.s1(i3).R1().a();
                return;
        }
    }

    public jm1(yk3 yk3Var, boolean z, int i, ArrayList arrayList) {
        this.d = yk3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
