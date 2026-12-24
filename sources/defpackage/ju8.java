package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ju8 extends lsb implements ow4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final ow4 d;

    public ju8(ow4 ow4Var, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.d = ow4Var;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        ow4 ow4Var = this.d;
        switch (b) {
            case 0:
                ju8 ju8Var = new ju8(ow4Var, nz2Var, (byte) 0);
                ju8Var.c = obj;
                return ju8Var;
            default:
                ju8 ju8Var2 = new ju8(ow4Var, nz2Var, (byte) 1);
                ju8Var2.c = obj;
                return ju8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        ir7 ir7Var = (ir7) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((ju8) create(ir7Var, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((ju8) create(ir7Var, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ow4 ow4Var = this.d;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jcf.b(obj);
                    } else {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jcf.b(obj);
                    this.b = true;
                    obj = ow4Var.invoke((ir7) this.c, this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                }
                ir7 ir7Var = (ir7) obj;
                ir7Var.getClass();
                ((AtomicBoolean) ir7Var.b.b).set(true);
                return ir7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        ir7 ir7Var2 = (ir7) this.c;
                        jcf.b(obj);
                        return ir7Var2;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                ir7 ir7Var3 = new ir7(new LinkedHashMap(((ir7) this.c).a()), false);
                this.c = ir7Var3;
                this.b = true;
                if (ow4Var.invoke(ir7Var3, this) == j03Var) {
                    return j03Var;
                }
                return ir7Var3;
        }
    }
}
