package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class raf implements View.OnClickListener {
    public final byte a;
    public final zaf b;

    public raf(zaf zafVar, byte b) {
        this.a = b;
        this.b = zafVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        zaf zafVar = this.b;
        switch (b) {
            case 0:
                zafVar.dismiss();
                return;
            case 1:
                zafVar.dismiss();
                return;
            case 2:
                zafVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = zafVar.W1;
                if (charSequence != null) {
                    zafVar.X1.a(charSequence);
                }
                zafVar.dismiss();
                return;
            default:
                final zaf zafVar2 = this.b;
                wx5 I = wx5.I(zafVar2.c, zafVar2.K0, view);
                I.p0 = pm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(zafVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(zafVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < zafVar2.b2.length; i2++) {
                    if (zafVar2.a2 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zafVar2.U0(I, linearLayout, z, zafVar2.c2[i2], new y9f(zafVar2, i2, (byte) 1));
                }
                View l8Var = new l8(zafVar2.getContext(), zafVar2.K0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, g2i.o(-1, 8));
                ArrayList q = ecf.q(null);
                ArrayList p = ecf.p();
                if (!TextUtils.isEmpty(zafVar2.Z1)) {
                    zafVar2.U0(I, linearLayout, true, paf.A0(paf.H0(zafVar2.Z1, null, null)), null);
                }
                int size = q.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final xbf xbfVar = (xbf) q.get(i3);
                    if (!TextUtils.equals(xbfVar.a, zafVar2.Z1)) {
                        zafVar2.U0(I, linearLayout, false, xbfVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                xbf xbfVar2 = xbfVar;
                                zaf zafVar3 = zafVar2;
                                switch (b2) {
                                    case 0:
                                        zafVar3.V0();
                                        String str = xbfVar2.a;
                                        zafVar3.Z1 = str;
                                        paf.P0(str);
                                        zafVar3.W0();
                                        return;
                                    default:
                                        zafVar3.V0();
                                        String str2 = xbfVar2.a;
                                        zafVar3.Z1 = str2;
                                        paf.P0(str2);
                                        zafVar3.W0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(zafVar2.getContext(), zafVar2.K0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, g2i.o(-1, 8));
                int size2 = p.size();
                while (i < size2) {
                    Object obj = p.get(i);
                    i++;
                    final xbf xbfVar2 = (xbf) obj;
                    zafVar2.U0(I, linearLayout, TextUtils.equals(xbfVar2.a, zafVar2.Z1), xbfVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            xbf xbfVar22 = xbfVar2;
                            zaf zafVar3 = zafVar2;
                            switch (b2) {
                                case 0:
                                    zafVar3.V0();
                                    String str = xbfVar22.a;
                                    zafVar3.Z1 = str;
                                    paf.P0(str);
                                    zafVar3.W0();
                                    return;
                                default:
                                    zafVar3.V0();
                                    String str2 = xbfVar22.a;
                                    zafVar3.Z1 = str2;
                                    paf.P0(str2);
                                    zafVar3.W0();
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
