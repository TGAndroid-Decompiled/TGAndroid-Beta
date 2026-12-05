package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class m7f {
    public static ArrayList a(kwb kwbVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, i));
        }
        return arrayList;
    }
}
