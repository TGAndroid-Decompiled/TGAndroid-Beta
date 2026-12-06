package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class r7f {
    public static ArrayList a(rwb rwbVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, i));
        }
        return arrayList;
    }
}
