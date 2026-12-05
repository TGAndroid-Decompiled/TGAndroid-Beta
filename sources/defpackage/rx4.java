package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class rx4 {
    public static volatile rx4 n;
    public static final oi2 o = new oi2((byte) 2);
    public final sx4 b;
    public nx4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final qz0 l;
    public volatile boolean m;
    public final wq3 a = new wq3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final qk4 k = new qk4(this, (byte) 13);

    public rx4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            ef4.g(e, true);
            str = null;
        }
        this.b = new sx4(new s47(a.b), new mx4(ag6.M0(2131754284, null), ag6.M0(2131754277, null), ag6.M0(2131754272, null), ag6.M0(2131748934, null), o), str);
    }

    public static rx4 a() {
        rx4 rx4Var;
        rx4 rx4Var2 = n;
        if (rx4Var2 == null) {
            synchronized (rx4.class) {
                rx4Var = n;
                if (rx4Var == null) {
                    rx4Var = new rx4();
                    n = rx4Var;
                }
            }
            return rx4Var;
        }
        return rx4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            s63 s63Var = new s63(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, s63Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, s63Var);
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(qx4 qx4Var) {
        this.c.remove(qx4Var);
    }

    public final void d(int i, int i2) {
        if (i2 != 0) {
            Integer valueOf = Integer.valueOf(i2);
            ArrayList arrayList = this.h;
            if (!arrayList.contains(valueOf)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        this.g = Math.max(this.g, i);
        if (!this.f) {
            e();
        }
    }

    public final void e() {
        int i = this.g;
        if (i < 0) {
            return;
        }
        this.g = -1;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        arrayList.clear();
        this.f = true;
        this.a.postRunnable(new zb7(this, i, this.d, (qx4[]) this.c.toArray(new qx4[0]), iArr, (byte) 15));
    }
}
