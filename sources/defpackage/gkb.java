package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class gkb {
    public final ysb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public gkb(ysb ysbVar) {
        this.a = ysbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(ve6.M0(2131743990, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(ve6.M0(i, null));
    }

    public final void a(defpackage.a87 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.a(a87):void");
    }
}
