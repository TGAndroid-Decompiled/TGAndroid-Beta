package defpackage;
public final class jsb implements phc {
    public final byte a;
    public final boolean b;
    public final String c;

    public jsb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xsb xsbVar = null;
        usb usbVar = null;
        String str = this.c;
        boolean z = this.b;
        n0d n0dVar = (n0d) obj;
        switch (b) {
            case 0:
                if (n0dVar != null && z && zsb.Dm.add(str)) {
                    ysb ysbVar = zsb.I;
                    if (ysbVar != null) {
                        xsbVar = ysbVar.i(false);
                    }
                    if (xsbVar != null && str.equals(xsbVar.o)) {
                        zsb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (n0dVar != null && z && zsb.Dm.add(str)) {
                    ysb ysbVar2 = zsb.I;
                    if (ysbVar2 != null) {
                        usbVar = ysbVar2.j0;
                    }
                    if (usbVar != null && str.equals(usbVar.c)) {
                        zsb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
