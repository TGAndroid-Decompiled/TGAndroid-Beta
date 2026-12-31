package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class p39 {
    public static final p39[] f = new p39[4];
    public boolean a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public p39(int i, byte b) {
        switch (b) {
            case 2:
                this.e = new ArrayList();
                this.d = new ArrayList();
                this.c = i;
                return;
            default:
                this.e = new ArrayList();
                this.c = i;
                String string = gg7.w1(i).d4.getString("qrBackdrops", null);
                if (!TextUtils.isEmpty(string)) {
                    try {
                        SerializedData serializedData = new SerializedData(Utilities.w(string));
                        svc a = svc.a(serializedData, serializedData.readInt32(false), false);
                        if (a instanceof tvc) {
                            this.d = (tvc) a;
                        }
                        serializedData.cleanup();
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
