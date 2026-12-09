package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class rnb {
    public final iwb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public rnb(iwb iwbVar) {
        this.a = iwbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(kh6.M0(2131743931, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(kh6.M0(i, null));
    }

    public final void a(defpackage.pa7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnb.a(pa7):void");
    }
}
