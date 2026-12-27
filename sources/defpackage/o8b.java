package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class o8b implements Runnable {
    public final byte a;
    public final q8b b;

    public o8b(q8b q8bVar, byte b) {
        this.a = b;
        this.b = q8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q8b q8bVar = this.b;
        switch (b) {
            case 0:
                if (q8bVar.j.isEmpty()) {
                    q8bVar.i = true;
                    q8b.n = null;
                    p8b p8bVar = q8bVar.f;
                    if (p8bVar != null) {
                        p8bVar.a = false;
                        q8bVar.f = null;
                    }
                    q8bVar.d.removeView(q8bVar.e);
                    if (q8bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) q8bVar.d.getParent()).removeView(q8bVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = q8bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
