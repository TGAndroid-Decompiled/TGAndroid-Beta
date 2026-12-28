package defpackage;

import android.app.Activity;
public final class lf8 implements d8f {
    public final byte a;
    public final String[] b;
    public final Activity c;
    public final d8f d;

    public lf8(String[] strArr, Activity activity, d8f d8fVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = d8fVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        d8f d8fVar = this.d;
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
                d8fVar.a(Boolean.valueOf(z));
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
                d8fVar.a(Boolean.valueOf(z));
                return;
        }
    }
}
