package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class alb {
    public final stb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public alb(stb stbVar) {
        this.a = stbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(qf6.M0(2131743981, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(qf6.M0(i, null));
    }

    public final void a(defpackage.u87 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.alb.a(u87):void");
    }
}
