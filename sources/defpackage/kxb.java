package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class kxb {
    public final f6c a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final xpa i;

    public kxb(f6c f6cVar, xpa xpaVar) {
        this.a = f6cVar;
        this.i = xpaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(on6.M0(2131743865, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(on6.M0(i, null));
    }

    public final void a(defpackage.ug7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxb.a(ug7):void");
    }
}
