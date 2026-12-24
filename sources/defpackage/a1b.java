package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class a1b implements Runnable {
    public final byte a;
    public final c1b b;

    public a1b(c1b c1bVar, byte b) {
        this.a = b;
        this.b = c1bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                if (c1bVar.j.isEmpty()) {
                    c1bVar.i = true;
                    c1b.n = null;
                    b1b b1bVar = c1bVar.f;
                    if (b1bVar != null) {
                        b1bVar.a = false;
                        c1bVar.f = null;
                    }
                    c1bVar.d.removeView(c1bVar.e);
                    if (c1bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) c1bVar.d.getParent()).removeView(c1bVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = c1bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
