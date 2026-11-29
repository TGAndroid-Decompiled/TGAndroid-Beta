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
                fc2 fc2Var = (fc2) this.d;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gd3 gd3Var = (gd3) obj;
                    fc2Var.S(gd3Var.a, gd3Var, this.b);
                }
                arrayList.clear();
                fc2Var.u.remove(arrayList);
                return;
            default:
                try {
                    ((tm7) this.d).a.bind(new InetSocketAddress(61578));
                    this.b = true;
                    do {
                        try {
                            Socket accept = ((tm7) this.d).a.accept();
                            accept.setSoTimeout(5000);
                            InputStream inputStream = accept.getInputStream();
                            tm7 tm7Var = (tm7) this.d;
                            tm7Var.c.v(new mm7(tm7Var, inputStream, accept));
                        } catch (IOException e) {
                            tm7.d.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((tm7) this.d).a.isClosed());
                    return;
                } catch (IOException e2) {
                    this.c = e2;
                    return;
                }
        }
    }

    public p6(tm7 tm7Var) {
        this.a = (byte) 2;
        this.d = tm7Var;
        this.b = false;
    }
}
