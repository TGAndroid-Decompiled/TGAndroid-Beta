package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class hfb {
    public final ArrayList a;
    public float b;
    public float c;
    public float d;
    public float e;

    public hfb(e0d e0dVar) {
        for (int i = 0; i < e0dVar.media_areas.size(); i++) {
            if (e0dVar.media_areas.get(i) instanceof bac) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new ffb(this, (bac) e0dVar.media_areas.get(i)));
            } else if (e0dVar.media_areas.get(i) instanceof eac) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new ffb(this, (eac) e0dVar.media_areas.get(i)));
            }
        }
    }

    public final void a(ImageReceiver imageReceiver) {
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ffb ffbVar = (ffb) arrayList.get(i);
                View view = imageReceiver.e;
                switch (ffbVar.a) {
                    case 0:
                        l89 l89Var = (l89) ffbVar.e;
                        if (l89Var.f == view) {
                            break;
                        } else if (l89Var.g) {
                            l89Var.b(false);
                            l89Var.f = view;
                            l89Var.b(true);
                            break;
                        } else {
                            l89Var.f = view;
                            break;
                        }
                    default:
                        ffbVar.e = view;
                        break;
                }
                ((ffb) arrayList.get(i)).a(true);
            }
        }
    }
}
