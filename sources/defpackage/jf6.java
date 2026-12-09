package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class jf6 {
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
            if6 if6Var = (if6) obj;
            if (if6Var.g > 0) {
                i = Math.min(i, if6Var.d);
                i2 = Math.max(i2, rl5.b(this.a, (int) if6Var.g, 0) + if6Var.d);
            }
        }
        Typeface typeface = bm.a;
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
            if6 if6Var = (if6) obj;
            long j = if6Var.g;
            if (j > 0 && currentTime - if6Var.d <= rl5.b(this.a, (int) j, 0)) {
                i += (int) if6Var.g;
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
            if6 if6Var = (if6) obj;
            if (if6Var.g > 0) {
                currentTime = Math.min(currentTime, if6Var.d);
            }
        }
        this.c = currentTime;
    }
}
