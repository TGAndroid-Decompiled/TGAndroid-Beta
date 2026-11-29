package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class eib {
    public final wqb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public eib(wqb wqbVar) {
        this.a = wqbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(nd6.M0(2131743966, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(nd6.M0(i, null));
    }

    public final void a(defpackage.s67 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eib.a(s67):void");
    }
}
