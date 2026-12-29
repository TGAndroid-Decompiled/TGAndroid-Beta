package defpackage;

import android.os.FileObserver;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public final class vq7 extends FileObserver {
    public static final Object b = new Object();
    public static final LinkedHashMap c = new LinkedHashMap();
    public final CopyOnWriteArrayList a;

    public vq7(String str) {
        super(str, 128);
        this.a = new CopyOnWriteArrayList();
    }

    @Override
    public final void onEvent(int i, String str) {
        for (xw4 xw4Var : this.a) {
            xw4Var.invoke(str);
        }
    }
}
