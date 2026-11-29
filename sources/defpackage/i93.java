package defpackage;

import java.io.File;
public final class i93 extends yib implements kt4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public i93(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                i93 i93Var = new i93((w93) obj2, fy2Var, (byte) 0);
                i93Var.c = obj;
                return i93Var;
            default:
                i93 i93Var2 = new i93((File) obj2, fy2Var, (byte) 1);
                i93Var2.c = obj;
                return i93Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((i93) create((qn4) obj, (fy2) obj2)).invokeSuspend(iccVar);
            default:
                return ((i93) create((gr8) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
