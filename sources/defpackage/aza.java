package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class aza implements Runnable {
    public final byte a;
    public final cza b;

    public aza(cza czaVar, byte b) {
        this.a = b;
        this.b = czaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cza czaVar = this.b;
        switch (b) {
            case 0:
                if (czaVar.j.isEmpty()) {
                    czaVar.i = true;
                    cza.n = null;
                    bza bzaVar = czaVar.f;
                    if (bzaVar != null) {
                        bzaVar.a = false;
                        czaVar.f = null;
                    }
                    czaVar.d.removeView(czaVar.e);
                    if (czaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) czaVar.d.getParent()).removeView(czaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = czaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
