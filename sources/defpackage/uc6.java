package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class uc6 {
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
            tc6 tc6Var = (tc6) obj;
            if (tc6Var.g > 0) {
                i = Math.min(i, tc6Var.d);
                i2 = Math.max(i2, ej5.b(this.a, (int) tc6Var.g, 0) + tc6Var.d);
            }
        }
        Typeface typeface = gl.a;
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
            tc6 tc6Var = (tc6) obj;
            long j = tc6Var.g;
            if (j > 0 && currentTime - tc6Var.d <= ej5.b(this.a, (int) j, 0)) {
                i += (int) tc6Var.g;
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
            tc6 tc6Var = (tc6) obj;
            if (tc6Var.g > 0) {
                currentTime = Math.min(currentTime, tc6Var.d);
            }
        }
        this.c = currentTime;
    }
}
