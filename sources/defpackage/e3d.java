package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e3d implements glc {
    public final byte a;
    public final i3d b;

    public e3d(i3d i3dVar, byte b) {
        this.a = b;
        this.b = i3dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        i3d i3dVar = this.b;
        switch (b) {
            case 0:
                i3dVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!i3dVar.isFinished && (n7Var = i3dVar.O) != null) {
                    if (user == null) {
                        bm.f3(new f3d(i3dVar, (byte) 1));
                        return;
                    }
                    bm.w1(n7Var);
                    i3dVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
