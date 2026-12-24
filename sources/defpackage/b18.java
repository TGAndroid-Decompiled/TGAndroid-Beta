package defpackage;

import java.util.concurrent.LinkedBlockingDeque;
public final class b18 extends LinkedBlockingDeque {
    @Override
    public final boolean offer(Object obj) {
        return offerFirst((Runnable) obj);
    }
}
