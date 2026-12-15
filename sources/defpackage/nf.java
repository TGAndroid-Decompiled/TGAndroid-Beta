package defpackage;

import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
public final class nf implements Runnable {
    public final byte a;
    public final ArrayList b;

    public nf(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        ur3 ur3Var;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList != null && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new nf(arrayList, (byte) 1));
                return;
            case 3:
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((Bitmap) obj2).recycle();
                }
                return;
            case 4:
                vr3 vr3Var = vr3.k;
                vr3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!vr3Var.c.isEmpty() && (vr3Var.g / 2 <= vr3Var.c.size() || (vr3Var.a.isEmpty() && vr3Var.e >= vr3Var.d))) {
                            ur3Var = (ur3) vr3Var.c.remove(0);
                        } else if (vr3Var.a.isEmpty()) {
                            ur3Var = new ur3("DispatchQueuePoolThreadSafety_" + vr3Var.f + "_" + Utilities.b.nextInt(), true);
                            ur3Var.setPriority(10);
                            vr3Var.e = vr3Var.e + 1;
                        } else {
                            ur3Var = (ur3) vr3Var.a.remove(0);
                        }
                        if (!vr3Var.h) {
                            Utilities.e.c(vr3Var.i, 30000L);
                            vr3Var.h = true;
                        }
                        vr3Var.g++;
                        vr3Var.c.add(ur3Var);
                        vr3Var.b.put(ur3Var.index, vr3Var.b.get(ur3Var.index, 0) + 1);
                        if (dp5.b) {
                            ur3Var.setPriority(1);
                        } else if (ur3Var.getPriority() != 10) {
                            ur3Var.setPriority(10);
                        }
                        ur3Var.postRunnable(new g33(vr3Var, runnable, ur3Var, (byte) 10));
                    }
                }
                arrayList.clear();
                bm.f3(new nf(arrayList, (byte) 5));
                return;
            case 5:
                vr3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                uv7.e().k(261, arrayList);
                return;
            case 8:
                m48.h = arrayList;
                m48.i = false;
                uv7.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).o3(false, false);
                        ((yd2) arrayList.get(i3)).q3(false, false, false);
                    }
                }
                return;
        }
        while (i < arrayList.size()) {
            Bitmap bitmap = (Bitmap) ((WeakReference) arrayList.get(i)).get();
            ((WeakReference) arrayList.get(i)).clear();
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    bitmap.recycle();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            i++;
        }
    }
}
