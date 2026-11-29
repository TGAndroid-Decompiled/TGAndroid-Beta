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
public final class vm1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public vm1(zv1 zv1Var, TLRPC.User user, String str, boolean z, int i) {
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
                Pattern pattern = jk.a;
                if (zv1Var.getParentActivity() != null) {
                    my0 i4 = um8.i(zv1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752127;
                    } else {
                        i = 2131752126;
                    }
                    i4.P = nd6.M0(i, null);
                    i4.Q = true;
                    LinearLayout linearLayout = new LinearLayout(zv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(zv1Var.getParentActivity());
                    linearLayout.addView(textView, dve.t(-1, -1, 0, 21, 0, 21, 8));
                    asb.X(textView, brb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(hm.S2(nd6.a0("ChatWithAdminMessage", null, 2131752125, str, nd6.s(i3, false))));
                    TextView textView2 = new TextView(zv1Var.getParentActivity());
                    textView2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(hm.o());
                    textView2.setText(nd6.M0(2131748996, null));
                    asb.X(textView2, brb.Ji, null);
                    int L = hm.L(8.0f);
                    int i5 = brb.Fi;
                    int w0 = brb.w0(null, i5, false);
                    int i6 = brb.Hi;
                    int w02 = brb.w0(null, i6, false);
                    hg0 i0 = brb.i0(L, L, L, L, w0, w02, w02);
                    wrb M = asb.M(i5);
                    wrb M2 = asb.M(i6);
                    textView2.setBackground(i0);
                    asb.j(textView2, i0, M, M2, null);
                    linearLayout.addView(textView2, dve.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.O = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new rh(i4, (byte) 0));
                    return;
                }
                return;
            default:
                bl3 bl3Var = (bl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = nd6.M0(2131743530, null);
                int i7 = brb.xj;
                SpannableStringBuilder N2 = hm.N2(M0, i7, 0, new ki3(bl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                do2 do2Var = new do2(2131230876, 0);
                do2Var.y = brb.w0(null, i7, false);
                do2Var.I = 0.7f;
                do2Var.J = 0.7f;
                do2Var.F = hm.L(12.0f);
                spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
                hm.G2(N2, spannableString, ">");
                d41 b0 = d41.b0(bl3Var);
                if (z) {
                    i2 = 2131743531;
                } else {
                    i2 = 2131743532;
                }
                b0.I(2131623990, nd6.M0(i2, null), N2).j();
                ye7.t1(i3).S1().f(true, arrayList, new c3c((byte) 1));
                ye7.t1(i3).S1().a();
                return;
        }
    }

    public vm1(bl3 bl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = bl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
