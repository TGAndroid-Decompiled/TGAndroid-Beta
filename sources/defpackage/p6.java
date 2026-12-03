package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class p6 implements Runnable {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public p6(Object obj, Object obj2, boolean z, byte b) {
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
                pc2 pc2Var = (pc2) this.d;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xd3 xd3Var = (xd3) obj;
                    pc2Var.S(xd3Var.a, xd3Var, this.b);
                }
                arrayList.clear();
                pc2Var.u.remove(arrayList);
                return;
            default:
                try {
                    ((po7) this.d).a.bind(new InetSocketAddress(61578));
                    this.b = true;
                    do {
                        try {
                            Socket accept = ((po7) this.d).a.accept();
                            accept.setSoTimeout(5000);
                            InputStream inputStream = accept.getInputStream();
                            po7 po7Var = (po7) this.d;
                            po7Var.c.x(new io7(po7Var, inputStream, accept));
                        } catch (IOException e) {
                            po7.d.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((po7) this.d).a.isClosed());
                    return;
                } catch (IOException e2) {
                    this.c = e2;
                    return;
                }
        }
    }

    public p6(po7 po7Var) {
        this.a = (byte) 2;
        this.d = po7Var;
        this.b = false;
    }
}
