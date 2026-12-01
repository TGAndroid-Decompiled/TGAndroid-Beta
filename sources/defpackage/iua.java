package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class iua implements Runnable {
    public final byte a;
    public final kua b;

    public iua(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                if (kuaVar.j.isEmpty()) {
                    kuaVar.i = true;
                    kua.n = null;
                    jua juaVar = kuaVar.f;
                    if (juaVar != null) {
                        juaVar.a = false;
                        kuaVar.f = null;
                    }
                    kuaVar.d.removeView(kuaVar.e);
                    if (kuaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) kuaVar.d.getParent()).removeView(kuaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = kuaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
