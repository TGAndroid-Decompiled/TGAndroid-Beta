package defpackage;

import java.util.ArrayList;
public final class ln4 {
    public final ArrayList a;

    public ln4(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                return;
            default:
                this.a = new ArrayList();
                return;
        }
    }

    public final void a(StringBuilder sb) {
        String str;
        if (((Boolean) tg4.m(1, this.a)).booleanValue()) {
            str = "</ol>";
        } else {
            str = "</ul>";
        }
        sb.append(str);
    }

    public final void b(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            a(sb);
        }
    }
}
