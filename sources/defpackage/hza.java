package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class hza implements Runnable {
    public final byte a;
    public final jza b;

    public hza(jza jzaVar, byte b) {
        this.a = b;
        this.b = jzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jza jzaVar = this.b;
        switch (b) {
            case 0:
                if (jzaVar.j.isEmpty()) {
                    jzaVar.i = true;
                    jza.n = null;
                    iza izaVar = jzaVar.f;
                    if (izaVar != null) {
                        izaVar.a = false;
                        jzaVar.f = null;
                    }
                    jzaVar.d.removeView(jzaVar.e);
                    if (jzaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) jzaVar.d.getParent()).removeView(jzaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = jzaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
