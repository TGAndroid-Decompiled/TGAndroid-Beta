package defpackage;
public final class nsc implements di7 {
    public final String a;
    public final String b;

    public nsc(String str, String str2) {
        this.a = dwd.d(str);
        this.b = str2;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final void b(rv6 rv6Var) {
        String str = this.a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c = 0;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c = 1;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c = 2;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 3;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c = 4;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c = 5;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c = 6;
                    break;
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    c = 7;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c = '\b';
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = '\t';
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = '\n';
                    break;
                }
                break;
        }
        String str2 = this.b;
        switch (c) {
            case 0:
                Integer f = que.f(str2);
                if (f != null) {
                    rv6Var.p = f;
                    return;
                }
                return;
            case 1:
                Integer f2 = que.f(str2);
                if (f2 != null) {
                    rv6Var.E = f2;
                    return;
                }
                return;
            case 2:
                Integer f3 = que.f(str2);
                if (f3 != null) {
                    rv6Var.o = f3;
                    return;
                }
                return;
            case 3:
                rv6Var.c = str2;
                return;
            case 4:
                rv6Var.F = str2;
                return;
            case 5:
                rv6Var.a = str2;
                return;
            case 6:
                rv6Var.g = str2;
                return;
            case 7:
                rv6Var.C = str2;
                return;
            case '\b':
                Integer f4 = que.f(str2);
                if (f4 != null) {
                    rv6Var.D = f4;
                    return;
                }
                return;
            case '\t':
                rv6Var.d = str2;
                return;
            case '\n':
                rv6Var.b = str2;
                return;
            default:
                return;
        }
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nsc.class == obj.getClass()) {
            nsc nscVar = (nsc) obj;
            if (this.a.equals(nscVar.a) && this.b.equals(nscVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ls2.j(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
