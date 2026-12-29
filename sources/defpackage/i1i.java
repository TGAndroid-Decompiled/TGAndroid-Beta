package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class i1i {
    public static ArrayList a(bne bneVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, i));
        }
        return arrayList;
    }
}
