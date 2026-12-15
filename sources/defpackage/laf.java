package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class laf {
    public static ArrayList a(hzb hzbVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, i));
        }
        return arrayList;
    }
}
