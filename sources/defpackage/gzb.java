package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class gzb {
    public final krd a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final gra i;

    public gzb(krd krdVar, gra graVar) {
        this.a = krdVar;
        this.i = graVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(qo6.M0(2131743794, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(qo6.M0(i, null));
    }

    public final void a(defpackage.vh7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gzb.a(vh7):void");
    }
}
