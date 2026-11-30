package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class bjb {
    public final trb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public bjb(trb trbVar) {
        this.a = trbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(xd6.M0(2131743990, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(xd6.M0(i, null));
    }

    public final void a(defpackage.a77 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.a(a77):void");
    }
}
