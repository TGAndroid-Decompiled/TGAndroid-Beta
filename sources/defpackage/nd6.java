package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class nd6 {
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
            md6 md6Var = (md6) obj;
            if (md6Var.g > 0) {
                i = Math.min(i, md6Var.d);
                i2 = Math.max(i2, xj5.b(this.a, (int) md6Var.g, 0) + md6Var.d);
            }
        }
        Typeface typeface = ol.a;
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
            md6 md6Var = (md6) obj;
            long j = md6Var.g;
            if (j > 0 && currentTime - md6Var.d <= xj5.b(this.a, (int) j, 0)) {
                i += (int) md6Var.g;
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
            md6 md6Var = (md6) obj;
            if (md6Var.g > 0) {
                currentTime = Math.min(currentTime, md6Var.d);
            }
        }
        this.c = currentTime;
    }
}
