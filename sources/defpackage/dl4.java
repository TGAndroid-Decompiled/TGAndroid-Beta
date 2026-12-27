package defpackage;

import java.util.ArrayList;
public final class dl4 implements Runnable {
    public final byte a;
    public final jl4 b;
    public final y1d c;
    public final Object[] d;

    public dl4(jl4 jl4Var, y1d y1dVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = jl4Var;
        this.c = y1dVar;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        jl4 jl4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                jl4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (ipa) objArr[4], booleanValue);
                return;
            default:
                jl4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (ipa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
