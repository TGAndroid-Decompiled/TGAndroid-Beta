package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class pm6 {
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
            om6 om6Var = (om6) obj;
            if (om6Var.g > 0) {
                i = Math.min(i, om6Var.d);
                i2 = Math.max(i2, gs5.b(this.a, (int) om6Var.g, 0) + om6Var.d);
            }
        }
        Typeface typeface = an.a;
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
            om6 om6Var = (om6) obj;
            long j = om6Var.g;
            if (j > 0 && currentTime - om6Var.d <= gs5.b(this.a, (int) j, 0)) {
                i += (int) om6Var.g;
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
            om6 om6Var = (om6) obj;
            if (om6Var.g > 0) {
                currentTime = Math.min(currentTime, om6Var.d);
            }
        }
        this.c = currentTime;
    }
}
