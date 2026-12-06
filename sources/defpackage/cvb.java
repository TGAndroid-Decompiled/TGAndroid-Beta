package defpackage;
public final class cvb implements mkc {
    public final byte a;
    public final boolean b;
    public final String c;

    public cvb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qvb qvbVar = null;
        mvb mvbVar = null;
        String str = this.c;
        boolean z = this.b;
        j3d j3dVar = (j3d) obj;
        switch (b) {
            case 0:
                if (j3dVar != null && z && svb.Bm.add(str)) {
                    rvb rvbVar = svb.I;
                    if (rvbVar != null) {
                        qvbVar = rvbVar.i(false);
                    }
                    if (qvbVar != null && str.equals(qvbVar.o)) {
                        svb.u1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (j3dVar != null && z && svb.Bm.add(str)) {
                    rvb rvbVar2 = svb.I;
                    if (rvbVar2 != null) {
                        mvbVar = rvbVar2.j0;
                    }
                    if (mvbVar != null && str.equals(mvbVar.c)) {
                        svb.u1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
