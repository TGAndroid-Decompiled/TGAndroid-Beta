package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class u5f {
    public static ArrayList a(vub vubVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, i));
        }
        return arrayList;
    }
}
