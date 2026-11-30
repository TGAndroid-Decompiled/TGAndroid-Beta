package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class uhb {
    public final kqb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public uhb(kqb kqbVar) {
        this.a = kqbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(sc6.M0(2131743990, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(sc6.M0(i, null));
    }

    public final void a(defpackage.y57 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhb.a(y57):void");
    }
}
