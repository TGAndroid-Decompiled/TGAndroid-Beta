package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class oj3 implements d8f {
    public final byte a;
    public final int b;

    public oj3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void a(Object obj) {
        ArrayList<azb> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                yj3 yj3Var = (yj3) ((View) obj);
                yj3Var.invalidate();
                yj3Var.H.setTextColor(i);
                return;
            default:
                obd obdVar = (obd) obj;
                if (obdVar != null && (arrayList = obdVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        azb azbVar = arrayList.get(i2);
                        i2++;
                        cn.g(i).b(azbVar.icon_emoji_id, null);
                    }
                    return;
                }
                return;
        }
    }
}
