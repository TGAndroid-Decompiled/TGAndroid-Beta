package defpackage;

import android.os.Process;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.LinkedList;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class hp3 implements Runnable {
    public final byte a;

    public hp3(l56 l56Var) {
        this.a = (byte) 20;
    }

    private final void d() {
        LinkedList linkedList;
        boolean z;
        re6 re6Var;
        String str;
        int i = LocalTranslate.a;
        try {
            Process.setThreadPriority(9);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        while (true) {
            synchronized (LocalTranslate.b) {
                while (true) {
                    linkedList = LocalTranslate.b;
                    boolean isEmpty = linkedList.isEmpty();
                    z = LocalTranslate.g;
                    if (!isEmpty) {
                        break;
                    }
                    if (z) {
                        LocalTranslate.e();
                        LocalTranslate.g = false;
                    }
                    try {
                        linkedList.wait(30000L);
                    } catch (InterruptedException unused) {
                    }
                    if (LocalTranslate.b.isEmpty()) {
                        LocalTranslate.e();
                    }
                }
                if (z) {
                    LocalTranslate.e();
                    LocalTranslate.g = false;
                }
                re6Var = (re6) linkedList.removeFirst();
            }
            if (!re6Var.f) {
                try {
                    str = LocalTranslate.k(re6Var);
                } catch (Throwable th) {
                    qe4.e("LocalTranslate: translation failed", th);
                    str = null;
                }
                if (!re6Var.f) {
                    pm.h3(new me6(re6Var, str, (byte) 1));
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp3.run():void");
    }

    public hp3(byte b) {
        this.a = b;
    }

    public hp3(View view, ba6 ba6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
