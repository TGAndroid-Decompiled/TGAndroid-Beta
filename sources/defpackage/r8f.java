package defpackage;

import java.util.concurrent.Executor;
public abstract class r8f {
    public static a1e a(mmb mmbVar) {
        wud wudVar = (wud) zl7.c().a(wud.class);
        fsf b = nsf.b();
        ?? em7Var = new em7((i0f) wudVar.a.c(mmbVar), (Executor) wudVar.b.a.get());
        ?? obj = new Object();
        obj.c = jif.TYPE_THIN;
        sxa sxaVar = new sxa((byte) 21, false);
        sxaVar.c = mmbVar.a();
        sxaVar.b = ajf.NO_ERROR;
        obj.d = new lof(sxaVar);
        gwb.c(1, new ne1(b, new ny((qg4) obj, 1), djf.ON_DEVICE_SUBJECT_SEGMENTATION_CREATE, b.c(), (byte) 5));
        return em7Var;
    }
}
