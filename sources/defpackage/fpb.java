package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class fpb {
    public final yxb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final xha i;

    public fpb(yxb yxbVar, xha xhaVar) {
        this.a = yxbVar;
        this.i = xhaVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(hi6.M0(2131743901, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(hi6.M0(i, null));
    }

    public final void a(defpackage.ab7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpb.a(ab7):void");
    }
}
