package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class pj3 implements ubf {
    public final byte a;
    public final int b;

    public pj3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void a(Object obj) {
        ArrayList<r1c> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                zj3 zj3Var = (zj3) ((View) obj);
                zj3Var.invalidate();
                zj3Var.H.setTextColor(i);
                return;
            default:
                ied iedVar = (ied) obj;
                if (iedVar != null && (arrayList = iedVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        r1c r1cVar = arrayList.get(i2);
                        i2++;
                        cn.g(i).b(r1cVar.icon_emoji_id, null);
                    }
                    return;
                }
                return;
        }
    }
}
