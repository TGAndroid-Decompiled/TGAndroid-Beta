package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class u6c implements View.OnClickListener {
    public final byte a;
    public final c7c b;

    public u6c(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                c7cVar.dismiss();
                return;
            case 1:
                c7cVar.dismiss();
                return;
            case 2:
                c7cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = c7cVar.X1;
                if (charSequence != null) {
                    c7cVar.Y1.a(charSequence);
                }
                c7cVar.dismiss();
                return;
            default:
                final c7c c7cVar2 = this.b;
                bw5 G = bw5.G(c7cVar2.c, c7cVar2.J0, view);
                G.d0 = hm.L(450.0f);
                int i = 0;
                G.t = false;
                G.e0 = true;
                ScrollView scrollView = new ScrollView(c7cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(c7cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                G.p(scrollView);
                for (int i2 = 0; i2 < c7cVar2.c2.length; i2++) {
                    if (c7cVar2.b2 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c7cVar2.Z0(G, linearLayout, z, c7cVar2.d2[i2], new rg7(c7cVar2, i2, (byte) 23));
                }
                View j8Var = new j8(c7cVar2.getContext(), c7cVar2.J0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, dve.o(-1, 8));
                ArrayList n = b8c.n(null);
                ArrayList m = b8c.m();
                if (!TextUtils.isEmpty(c7cVar2.a2)) {
                    c7cVar2.Z0(G, linearLayout, true, s6c.F0(s6c.K0(c7cVar2.a2, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final u7c u7cVar = (u7c) n.get(i3);
                    if (!TextUtils.equals(u7cVar.a, c7cVar2.a2)) {
                        c7cVar2.Z0(G, linearLayout, false, u7cVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                u7c u7cVar2 = u7cVar;
                                c7c c7cVar3 = c7cVar2;
                                switch (b2) {
                                    case 0:
                                        c7cVar3.a1();
                                        String str = u7cVar2.a;
                                        c7cVar3.a2 = str;
                                        s6c.P0(str);
                                        c7cVar3.b1();
                                        return;
                                    default:
                                        c7cVar3.a1();
                                        String str2 = u7cVar2.a;
                                        c7cVar3.a2 = str2;
                                        s6c.P0(str2);
                                        c7cVar3.b1();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(c7cVar2.getContext(), c7cVar2.J0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, dve.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final u7c u7cVar2 = (u7c) obj;
                    c7cVar2.Z0(G, linearLayout, TextUtils.equals(u7cVar2.a, c7cVar2.a2), u7cVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            u7c u7cVar22 = u7cVar2;
                            c7c c7cVar3 = c7cVar2;
                            switch (b2) {
                                case 0:
                                    c7cVar3.a1();
                                    String str = u7cVar22.a;
                                    c7cVar3.a2 = str;
                                    s6c.P0(str);
                                    c7cVar3.b1();
                                    return;
                                default:
                                    c7cVar3.a1();
                                    String str2 = u7cVar22.a;
                                    c7cVar3.a2 = str2;
                                    s6c.P0(str2);
                                    c7cVar3.b1();
                                    return;
                            }
                        }
                    });
                }
                G.a0();
                return;
        }
    }
}
