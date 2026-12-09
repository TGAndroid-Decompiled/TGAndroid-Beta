package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rm {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public long i;
    public boolean j;
    public float k;
    public final sm l;

    public rm(sm smVar) {
        this.l = smVar;
    }

    public final void a() {
        float f;
        long j;
        sm smVar = this.l;
        boolean z = smVar.f;
        ArrayList arrayList = smVar.c;
        Rect rect = smVar.b;
        float f2 = 0.0f;
        this.h = 0.0f;
        float b = b();
        float c = c();
        for (int i = 0; i < 20; i++) {
            float b2 = b();
            float c2 = c();
            float f3 = 2.1474836E9f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                float f4 = ((rm) arrayList.get(i2)).c - b2;
                float f5 = ((rm) arrayList.get(i2)).d - c2;
                float f6 = (f5 * f5) + (f4 * f4);
                if (f6 < f3) {
                    f3 = f6;
                }
            }
            if (f3 > f2) {
                b = b2;
                c = c2;
                f2 = f3;
            }
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.5f;
        }
        this.c = b;
        if (b > rect.width() * f) {
            this.a = rect.width() * f;
        } else {
            float width = rect.width() * f;
            this.a = width;
            if (this.c > width) {
                this.c = width - 0.1f;
            }
        }
        ucd ucdVar = Utilities.c;
        this.b = k10.B(Math.abs(((int) ucdVar.nextLong()) % 100), 100.0f, rect.height() * 0.1f, rect.height() * 0.45f);
        if (z) {
            float B = k10.B(Math.abs(((int) ucdVar.nextLong()) % 100), 100.0f, rect.width() * 0.1f, rect.width() * 0.05f);
            this.f = B;
            this.g = (((Math.abs(((int) ucdVar.nextLong()) % 100) / 100.0f) * 1.5f) + 1.5f) * B;
            this.d = k10.B(Math.abs(((int) ucdVar.nextLong()) % 100), 100.0f, rect.height() * 0.1f, this.f / 2.0f);
            this.e = rect.height() + this.f;
            j = Math.abs(((int) ucdVar.nextLong()) % 600) + 1000;
            this.i = j;
        } else {
            float B2 = k10.B(Math.abs(((int) ucdVar.nextLong()) % 100), 100.0f, rect.width() * 0.1f, rect.width() * 0.05f);
            this.f = B2;
            this.g = (((Math.abs(((int) ucdVar.nextLong()) % 100) / 100.0f) * 0.5f) + 1.5f) * B2;
            this.d = c;
            this.e = c + rect.height();
            j = 1800;
            this.i = 1800L;
        }
        this.i = ((float) j) / 1.75f;
        this.j = ucdVar.nextBoolean();
        this.k = ((((int) ucdVar.nextLong()) % 100) / 100.0f) * 20.0f;
    }

    public final float b() {
        sm smVar = this.l;
        boolean z = smVar.f;
        Rect rect = smVar.b;
        if (z) {
            float width = rect.width() * 1.5f;
            return k10.B(Math.abs(((int) Utilities.c.nextLong()) % 100), 100.0f, width, rect.width() * (-0.25f));
        }
        return (Math.abs(((int) Utilities.c.nextLong()) % 100) / 100.0f) * rect.width();
    }

    public final float c() {
        return (Math.abs(((int) Utilities.c.nextLong()) % 100) / 100.0f) * this.l.b.height() * 0.5f;
    }
}
