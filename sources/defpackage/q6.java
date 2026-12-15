package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class q6 implements Runnable {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public q6(Object obj, Object obj2, boolean z, byte b) {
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
                    actionBarLayout.f0(true, true, this.b);
                    return;
                }
                return;
            case 1:
                cd2 cd2Var = (cd2) this.d;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ue3 ue3Var = (ue3) obj;
                    cd2Var.S(ue3Var.a, ue3Var, this.b);
                }
                arrayList.clear();
                cd2Var.u.remove(arrayList);
                return;
            default:
                try {
                    ((yq7) this.d).a.bind(new InetSocketAddress(61578));
                    this.b = true;
                    do {
                        try {
                            Socket accept = ((yq7) this.d).a.accept();
                            accept.setSoTimeout(5000);
                            InputStream inputStream = accept.getInputStream();
                            yq7 yq7Var = (yq7) this.d;
                            yq7Var.c.u(new qq7(yq7Var, inputStream, accept));
                        } catch (IOException e) {
                            yq7.d.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((yq7) this.d).a.isClosed());
                    return;
                } catch (IOException e2) {
                    this.c = e2;
                    return;
                }
        }
    }

    public q6(yq7 yq7Var) {
        this.a = (byte) 2;
        this.d = yq7Var;
        this.b = false;
    }
}
