package defpackage;

import android.app.Activity;
public final class hm8 implements yvc {
    public final byte a;
    public final String[] b;
    public final Activity c;
    public final yvc d;

    public hm8(String[] strArr, Activity activity, yvc yvcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = yvcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        yvc yvcVar = this.d;
        Activity activity = this.c;
        String[] strArr = this.b;
        int[] iArr = (int[]) obj;
        switch (b) {
            case 0:
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (activity.checkSelfPermission(strArr[i]) == 0) {
                            z = true;
                        } else {
                            i++;
                        }
                    }
                }
                yvcVar.a(Boolean.valueOf(z));
                return;
            default:
                int length2 = strArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length2) {
                        if (activity.checkSelfPermission(strArr[i2]) == 0) {
                            i2++;
                        }
                    } else {
                        z = true;
                    }
                }
                yvcVar.a(Boolean.valueOf(z));
                return;
        }
    }
}
