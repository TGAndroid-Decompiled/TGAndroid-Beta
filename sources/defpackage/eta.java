package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class eta implements Runnable {
    public final byte a;
    public final gta b;

    public eta(gta gtaVar, byte b) {
        this.a = b;
        this.b = gtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gta gtaVar = this.b;
        switch (b) {
            case 0:
                if (gtaVar.j.isEmpty()) {
                    gtaVar.i = true;
                    gta.n = null;
                    fta ftaVar = gtaVar.f;
                    if (ftaVar != null) {
                        ftaVar.a = false;
                        gtaVar.f = null;
                    }
                    gtaVar.d.removeView(gtaVar.e);
                    if (gtaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) gtaVar.d.getParent()).removeView(gtaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = gtaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
