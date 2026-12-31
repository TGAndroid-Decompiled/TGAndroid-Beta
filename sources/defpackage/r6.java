package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class r6 implements Runnable {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public r6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.d;
                if (actionBarLayout.e == this) {
                    actionBarLayout.e = null;
                    ((e) this.c).onTransitionAnimationStart(true, false);
                    actionBarLayout.g0(true, true, this.b);
                    return;
                }
                return;
            case 1:
                jb2 jb2Var = (jb2) this.d;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zc3 zc3Var = (zc3) obj;
                    jb2Var.S(zc3Var.a, zc3Var, this.b);
                }
                arrayList.clear();
                jb2Var.u.remove(arrayList);
                return;
            default:
                try {
                    ((io7) this.d).a.bind(new InetSocketAddress(61578));
                    this.b = true;
                    do {
                        try {
                            Socket accept = ((io7) this.d).a.accept();
                            accept.setSoTimeout(5000);
                            InputStream inputStream = accept.getInputStream();
                            io7 io7Var = (io7) this.d;
                            io7Var.c.D(new do7(io7Var, inputStream, accept));
                        } catch (IOException e) {
                            io7.d.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((io7) this.d).a.isClosed());
                    return;
                } catch (IOException e2) {
                    this.c = e2;
                    return;
                }
        }
    }

    public r6(io7 io7Var) {
        this.a = (byte) 2;
        this.d = io7Var;
        this.b = false;
    }
}
