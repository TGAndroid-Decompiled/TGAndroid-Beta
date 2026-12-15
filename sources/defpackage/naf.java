package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class naf {
    public static ArrayList a(jzb jzbVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, i));
        }
        return arrayList;
    }
}
