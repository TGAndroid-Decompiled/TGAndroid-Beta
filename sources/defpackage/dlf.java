package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class dlf {
    public static ArrayList a(n7c n7cVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, i));
        }
        return arrayList;
    }
}
