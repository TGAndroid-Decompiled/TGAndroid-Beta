package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class jg6 {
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
            ig6 ig6Var = (ig6) obj;
            if (ig6Var.g > 0) {
                i = Math.min(i, ig6Var.d);
                i2 = Math.max(i2, rm5.b(this.a, (int) ig6Var.g, 0) + ig6Var.d);
            }
        }
        Typeface typeface = nm.a;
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
            ig6 ig6Var = (ig6) obj;
            long j = ig6Var.g;
            if (j > 0 && currentTime - ig6Var.d <= rm5.b(this.a, (int) j, 0)) {
                i += (int) ig6Var.g;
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
            ig6 ig6Var = (ig6) obj;
            if (ig6Var.g > 0) {
                currentTime = Math.min(currentTime, ig6Var.d);
            }
        }
        this.c = currentTime;
    }
}
