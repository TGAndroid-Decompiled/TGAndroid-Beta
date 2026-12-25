package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class gyb {
    public final z6c a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final oqa i;

    public gyb(z6c z6cVar, oqa oqaVar) {
        this.a = z6cVar;
        this.i = oqaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(uo6.M0(2131743794, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(uo6.M0(i, null));
    }

    public final void a(defpackage.qh7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyb.a(qh7):void");
    }
}
