package defpackage;
public final class cve implements kt7 {
    public final String a;
    public final String b;

    public cve(String str, String str2) {
        this.a = xzf.d(str);
        this.b = str2;
    }

    @Override
    public final cx4 a() {
        return null;
    }

    @Override
    public final void b(r67 r67Var) {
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
                Integer g = wxg.g(str2);
                if (g != null) {
                    r67Var.p = g;
                    return;
                }
                return;
            case 1:
                Integer g2 = wxg.g(str2);
                if (g2 != null) {
                    r67Var.E = g2;
                    return;
                }
                return;
            case 2:
                Integer g3 = wxg.g(str2);
                if (g3 != null) {
                    r67Var.o = g3;
                    return;
                }
                return;
            case 3:
                r67Var.c = str2;
                return;
            case 4:
                r67Var.F = str2;
                return;
            case 5:
                r67Var.a = str2;
                return;
            case 6:
                r67Var.g = str2;
                return;
            case 7:
                r67Var.C = str2;
                return;
            case '\b':
                Integer g4 = wxg.g(str2);
                if (g4 != null) {
                    r67Var.D = g4;
                    return;
                }
                return;
            case '\t':
                r67Var.d = str2;
                return;
            case '\n':
                r67Var.b = str2;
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
        if (obj != null && cve.class == obj.getClass()) {
            cve cveVar = (cve) obj;
            if (this.a.equals(cveVar.a) && this.b.equals(cveVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + sw2.k(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
