package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class fbc implements View.OnClickListener {
    public final byte a;
    public final nbc b;

    public fbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.dismiss();
                return;
            case 1:
                nbcVar.dismiss();
                return;
            case 2:
                nbcVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = nbcVar.T1;
                if (charSequence != null) {
                    nbcVar.U1.a(charSequence);
                }
                nbcVar.dismiss();
                return;
            default:
                final nbc nbcVar2 = this.b;
                ny5 I = ny5.I(nbcVar2.c, nbcVar2.H0, view);
                I.o0 = pl.M(450.0f);
                int i = 0;
                I.t = false;
                I.p0 = true;
                ScrollView scrollView = new ScrollView(nbcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(nbcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < nbcVar2.Y1.length; i2++) {
                    if (nbcVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nbcVar2.T0(I, linearLayout, z, nbcVar2.Z1[i2], new yi7(nbcVar2, i2, (byte) 28));
                }
                View k8Var = new k8(nbcVar2.getContext(), nbcVar2.H0);
                k8Var.setTag(2131296439, 1);
                linearLayout.addView(k8Var, j0f.o(-1, 8));
                ArrayList o = ncc.o(null);
                ArrayList n = ncc.n();
                if (!TextUtils.isEmpty(nbcVar2.W1)) {
                    nbcVar2.T0(I, linearLayout, true, dbc.A0(dbc.F0(nbcVar2.W1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final fcc fccVar = (fcc) o.get(i3);
                    if (!TextUtils.equals(fccVar.a, nbcVar2.W1)) {
                        nbcVar2.T0(I, linearLayout, false, fccVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                fcc fccVar2 = fccVar;
                                nbc nbcVar3 = nbcVar2;
                                switch (b2) {
                                    case 0:
                                        nbcVar3.U0();
                                        String str = fccVar2.a;
                                        nbcVar3.W1 = str;
                                        dbc.K0(str);
                                        nbcVar3.V0();
                                        return;
                                    default:
                                        nbcVar3.U0();
                                        String str2 = fccVar2.a;
                                        nbcVar3.W1 = str2;
                                        dbc.K0(str2);
                                        nbcVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View k8Var2 = new k8(nbcVar2.getContext(), nbcVar2.H0);
                k8Var2.setTag(2131296439, 1);
                linearLayout.addView(k8Var2, j0f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final fcc fccVar2 = (fcc) obj;
                    nbcVar2.T0(I, linearLayout, TextUtils.equals(fccVar2.a, nbcVar2.W1), fccVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            fcc fccVar22 = fccVar2;
                            nbc nbcVar3 = nbcVar2;
                            switch (b2) {
                                case 0:
                                    nbcVar3.U0();
                                    String str = fccVar22.a;
                                    nbcVar3.W1 = str;
                                    dbc.K0(str);
                                    nbcVar3.V0();
                                    return;
                                default:
                                    nbcVar3.U0();
                                    String str2 = fccVar22.a;
                                    nbcVar3.W1 = str2;
                                    dbc.K0(str2);
                                    nbcVar3.V0();
                                    return;
                            }
                        }
                    });
                }
                I.c0();
                return;
        }
    }
}
