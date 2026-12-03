package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class jx4 {
    public static volatile jx4 n;
    public static final pi2 o = new pi2((byte) 2);
    public final kx4 b;
    public fx4 d;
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
    public final vl4 k = new vl4(this, (byte) 12);

    public jx4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            ve4.g(e, true);
            str = null;
        }
        this.b = new kx4(new i47(a.b), new ex4(qf6.M0(2131754284, null), qf6.M0(2131754277, null), qf6.M0(2131754272, null), qf6.M0(2131748934, null), o), str);
    }

    public static jx4 a() {
        jx4 jx4Var;
        jx4 jx4Var2 = n;
        if (jx4Var2 == null) {
            synchronized (jx4.class) {
                jx4Var = n;
                if (jx4Var == null) {
                    jx4Var = new jx4();
                    n = jx4Var;
                }
            }
            return jx4Var;
        }
        return jx4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            t63 t63Var = new t63(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, t63Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, t63Var);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(ix4 ix4Var) {
        this.c.remove(ix4Var);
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
        this.a.postRunnable(new ob7(this, i, this.d, (ix4[]) this.c.toArray(new ix4[0]), iArr, (byte) 15));
    }
}
