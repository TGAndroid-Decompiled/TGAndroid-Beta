package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class qpb {
    public final ule a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final xia i;

    public qpb(ule uleVar, xia xiaVar) {
        this.a = uleVar;
        this.i = xiaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(fj6.M0(2131743760, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(fj6.M0(i, null));
    }

    public final void a(defpackage.dc7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpb.a(dc7):void");
    }
}
