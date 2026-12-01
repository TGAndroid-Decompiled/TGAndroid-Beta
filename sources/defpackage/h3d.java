package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h3d implements vhc {
    public final byte a;
    public final i3d b;

    public h3d(i3d i3dVar, byte b) {
        this.a = b;
        this.b = i3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        i3d i3dVar = this.b;
        k3d k3dVar = (k3d) obj;
        switch (b) {
            case 0:
                i3dVar.l = null;
                i3dVar.i = true;
                TLRPC.TL_webPage tL_webPage = i3dVar.j;
                if (tL_webPage != null) {
                    k3d.o(tL_webPage);
                }
                i3dVar.j = k3dVar.c;
                i3dVar.c();
                return;
            default:
                i3dVar.l = null;
                i3dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = i3dVar.j;
                if (tL_webPage2 != null) {
                    k3d.o(tL_webPage2);
                }
                i3dVar.j = k3dVar.c;
                i3dVar.c();
                return;
        }
    }
}
