package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class nmb {
    public final hvb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public nmb(hvb hvbVar) {
        this.a = hvbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(ag6.M0(2131743939, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(ag6.M0(i, null));
    }

    public final void a(defpackage.e97 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nmb.a(e97):void");
    }
}
