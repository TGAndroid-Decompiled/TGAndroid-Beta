package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class jpb {
    public final ayb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final yha i;

    public jpb(ayb aybVar, yha yhaVar) {
        this.a = aybVar;
        this.i = yhaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(ii6.M0(2131743901, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(ii6.M0(i, null));
    }

    public final void a(defpackage.bb7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jpb.a(bb7):void");
    }
}
