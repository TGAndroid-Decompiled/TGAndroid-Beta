package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class hkb {
    public final atb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public hkb(atb atbVar) {
        this.a = atbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(ue6.M0(2131743988, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(ue6.M0(i, null));
    }

    public final void a(defpackage.z77 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hkb.a(z77):void");
    }
}
