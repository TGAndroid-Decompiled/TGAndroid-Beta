package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public abstract class jmf {
    public static ArrayList a(g8c g8cVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, i));
        }
        return arrayList;
    }
}
