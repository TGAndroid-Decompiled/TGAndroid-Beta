package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
public class fsb extends Path {
    public static ArrayList d;
    public float a;
    public final ArrayList b;
    public int c;

    private fsb() {
        this.a = 0.0f;
        this.b = new ArrayList(1);
        this.c = 0;
    }

    @Override
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        RectF rectF;
        ArrayList arrayList = d;
        if (arrayList != null && arrayList.size() > 0) {
            rectF = (RectF) d.remove(0);
        } else {
            rectF = new RectF();
        }
        rectF.set(f, f2, f3, f4);
        this.b.add(rectF);
        this.c++;
        super.addRect(f, f2, f3, f4, direction);
        if (f4 > this.a) {
            this.a = f4;
        }
    }

    @Override
    public final void reset() {
        super.reset();
        ArrayList arrayList = d;
        ArrayList arrayList2 = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList(arrayList2.size());
            d = arrayList;
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.c = 0;
        this.a = 0.0f;
    }

    public fsb(int i) {
        this();
    }
}
