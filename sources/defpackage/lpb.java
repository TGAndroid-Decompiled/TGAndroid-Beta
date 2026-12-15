package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class lpb {
    public final cyb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final aia i;

    public lpb(cyb cybVar, aia aiaVar) {
        this.a = cybVar;
        this.i = aiaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(ki6.M0(2131743901, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(ki6.M0(i, null));
    }

    public final void a(defpackage.db7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpb.a(db7):void");
    }
}
