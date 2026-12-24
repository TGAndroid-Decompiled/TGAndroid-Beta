package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class nzb {
    public final h8c a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final ora i;

    public nzb(h8c h8cVar, ora oraVar) {
        this.a = h8cVar;
        this.i = oraVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(xo6.M0(2131743791, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(xo6.M0(i, null));
    }

    public final void a(defpackage.fi7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzb.a(fi7):void");
    }
}
