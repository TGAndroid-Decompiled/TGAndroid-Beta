package defpackage;
public final class ftb {
    public static final ftb e = new ftb(false, new ctb(Integer.MIN_VALUE, -2147483647), itb.U, 0.0f);
    public final boolean a;
    public final ctb b;
    public final usb c;
    public final float d;

    public ftb(boolean z, ctb ctbVar, usb usbVar, float f) {
        this.a = z;
        this.b = ctbVar;
        this.c = usbVar;
        this.d = f;
    }

    public final usb a(boolean z) {
        usb usbVar = itb.U;
        usb usbVar2 = this.c;
        if (usbVar2 != usbVar) {
            return usbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return itb.V;
            }
            return itb.W;
        }
        return itb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ftb.class == obj.getClass()) {
                ftb ftbVar = (ftb) obj;
                if (this.c.equals(ftbVar.c) && this.b.equals(ftbVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
