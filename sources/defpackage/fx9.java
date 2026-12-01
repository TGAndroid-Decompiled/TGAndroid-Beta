package defpackage;

import android.os.Process;
import java.util.ArrayDeque;
import java.util.Deque;
public final class fx9 implements Runnable {
    public final byte a;
    public final Runnable b;

    public fx9(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                    return;
                } catch (Exception e) {
                    jye.b("Executor", "Background execution failure.", e);
                    return;
                }
            case 1:
                runnable.run();
                return;
            case 2:
                Process.setThreadPriority(0);
                runnable.run();
                return;
            case 3:
                Deque deque = (Deque) wj7.b.get();
                t1f.h(deque);
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                    return;
                }
                return;
            default:
                wj7.b.set(new ArrayDeque());
                runnable.run();
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b.toString();
            default:
                return super.toString();
        }
    }
}
