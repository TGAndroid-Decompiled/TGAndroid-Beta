package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class vmb {
    public final nvb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public vmb(nvb nvbVar) {
        this.a = nvbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(fg6.M0(2131743940, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(fg6.M0(i, null));
    }

    public final void a(defpackage.k97 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vmb.a(k97):void");
    }
}
