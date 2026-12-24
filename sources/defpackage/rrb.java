package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class rrb {
    public final k0c a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final wja i;

    public rrb(k0c k0cVar, wja wjaVar) {
        this.a = k0cVar;
        this.i = wjaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(wi6.M0(2131743822, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(wi6.M0(i, null));
    }

    public final void a(defpackage.fc7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rrb.a(fc7):void");
    }
}
