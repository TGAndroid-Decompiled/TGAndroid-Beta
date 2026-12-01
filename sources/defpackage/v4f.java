package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class v4f {
    public static ArrayList a(bub bubVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, i));
        }
        return arrayList;
    }
}
