package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class py4 {
    public static volatile py4 n;
    public static final jj2 o = new jj2((byte) 2);
    public final qy4 b;
    public ly4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final a01 l;
    public volatile boolean m;
    public final tr3 a = new tr3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final kl4 k = new kl4(this, (byte) 13);

    public py4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            bg4.g(e, true);
            str = null;
        }
        this.b = new qy4(new o67(a.b), new ky4(hi6.M0(2131754284, null), hi6.M0(2131754277, null), hi6.M0(2131754272, null), hi6.M0(2131748909, null), o), str);
    }

    public static py4 a() {
        py4 py4Var;
        py4 py4Var2 = n;
        if (py4Var2 == null) {
            synchronized (py4.class) {
                py4Var = n;
                if (py4Var == null) {
                    py4Var = new py4();
                    n = py4Var;
                }
            }
            return py4Var;
        }
        return py4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            o73 o73Var = new o73(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, o73Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, o73Var);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(oy4 oy4Var) {
        this.c.remove(oy4Var);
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
        this.a.postRunnable(new ae7(this, i, this.d, (oy4[]) this.c.toArray(new oy4[0]), iArr, (byte) 15));
    }
}
