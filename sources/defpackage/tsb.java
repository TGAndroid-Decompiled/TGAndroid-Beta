package defpackage;

import android.content.Context;
public final class tsb extends db6 {
    public final byte M;
    public final usb N;

    public tsb(usb usbVar, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.M = b;
        this.N = usbVar;
    }

    @Override
    public final int c() {
        byte b = this.M;
        usb usbVar = this.N;
        switch (b) {
            case 0:
                return usbVar.a(super.c());
            default:
                return usbVar.a(super.c());
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.M;
        usb usbVar = this.N;
        switch (b) {
            case 0:
                return usbVar.a(i);
            default:
                return usbVar.a(i);
        }
    }
}
