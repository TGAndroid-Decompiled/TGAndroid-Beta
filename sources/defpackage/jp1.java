package defpackage;

import android.content.SharedPreferences;
import org.telegram.ui.Dictation.DictationAsr;
public final class jp1 implements Runnable {
    public final byte a;
    public final boolean[] b;

    public jp1(boolean[] zArr, byte b) {
        this.a = b;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                zArr[0] = true;
                return;
            case 1:
                ys3[] ys3VarArr = DictationAsr.a;
                zArr[0] = true;
                return;
            case 2:
                ys3[] ys3VarArr2 = DictationAsr.a;
                zArr[0] = true;
                return;
            case 3:
                zArr[0] = true;
                return;
            case 4:
                zArr[0] = true;
                return;
            case 5:
                zArr[0] = true;
                return;
            case 6:
                zArr[0] = true;
                return;
            case 7:
                zArr[0] = true;
                return;
            case 8:
                if (!zArr[0]) {
                    SharedPreferences g1 = kq7.g1();
                    g1.edit().putInt("showchattagsinfo", g1.getInt("showchattagsinfo", 3) - 1).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                zArr[0] = true;
                return;
        }
    }
}
