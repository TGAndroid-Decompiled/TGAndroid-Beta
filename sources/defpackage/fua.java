package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fua implements Runnable {
    public final byte a;
    public final hua b;

    public fua(hua huaVar, byte b) {
        this.a = b;
        this.b = huaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hua huaVar = this.b;
        switch (b) {
            case 0:
                if (huaVar.j.isEmpty()) {
                    huaVar.i = true;
                    hua.n = null;
                    gua guaVar = huaVar.f;
                    if (guaVar != null) {
                        guaVar.a = false;
                        huaVar.f = null;
                    }
                    huaVar.d.removeView(huaVar.e);
                    if (huaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) huaVar.d.getParent()).removeView(huaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = huaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
