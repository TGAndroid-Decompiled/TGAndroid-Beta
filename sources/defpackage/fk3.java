package defpackage;

import java.util.concurrent.Callable;
import org.telegram.ui.Dictation.DictationLid;
public final class fk3 implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fk3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                return ((gk3) obj3).a.submit(new uj3((Callable) obj2, (hk3) obj, (byte) 1));
            default:
                return DictationLid.e((byte[]) obj3, (int[]) obj2, (String) obj);
        }
    }
}
