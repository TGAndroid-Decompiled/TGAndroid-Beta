package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;
public final class kc3 implements bsf {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public boolean a;
    public byte b;
    public Object c;

    public static void d(int i, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            if (i2 < 7) {
                if (d[i2] == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 != -1 && !arrayList.contains(Integer.valueOf(i))) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    @Override
    public final void a() {
        this.a = true;
    }

    @Override
    public final void b() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.a = false;
    }

    @Override
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.b);
    }

    public final qq4 e(qq4 qq4Var) {
        String str;
        if (this.a && ((jri) this.c).l(qq4Var)) {
            pq4 a = qq4Var.a();
            String str2 = qq4Var.l;
            a.s = rj7.n("application/x-media3-cues");
            a.T = ((jri) this.c).C(qq4Var);
            StringBuilder sb = new StringBuilder();
            sb.append(qq4Var.t);
            if (str2 != null) {
                str = " ".concat(str2);
            } else {
                str = "";
            }
            sb.append(str);
            a.k = sb.toString();
            a.x = Long.MAX_VALUE;
            return new qq4(a);
        }
        return qq4Var;
    }
}
