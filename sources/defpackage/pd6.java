package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class pd6 {
    public int a;
    public long b;
    public int c;
    public long d;
    public int e;
    public ArrayList f;

    public final float a() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = currentTime;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            od6 od6Var = (od6) obj;
            if (od6Var.g > 0) {
                i = Math.min(i, od6Var.d);
                i2 = Math.max(i2, zj5.b(this.a, (int) od6Var.g, 0) + od6Var.d);
            }
        }
        Typeface typeface = pl.a;
        return (currentTime - i2) / (i - i2);
    }

    public final int b() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            od6 od6Var = (od6) obj;
            long j = od6Var.g;
            if (j > 0 && currentTime - od6Var.d <= zj5.b(this.a, (int) j, 0)) {
                i += (int) od6Var.g;
            }
        }
        this.d = Math.max(this.d, i);
        return i;
    }

    public final void c() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            od6 od6Var = (od6) obj;
            if (od6Var.g > 0) {
                currentTime = Math.min(currentTime, od6Var.d);
            }
        }
        this.c = currentTime;
    }
}
