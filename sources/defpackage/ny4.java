package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class ny4 {
    public static volatile ny4 n;
    public static final jj2 o = new jj2((byte) 2);
    public final oy4 b;
    public jy4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final a01 l;
    public volatile boolean m;
    public final rr3 a = new rr3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final il4 k = new il4(this, (byte) 13);

    public ny4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            zf4.g(e, true);
            str = null;
        }
        this.b = new oy4(new l67(a.b), new iy4(fi6.M0(2131754284, null), fi6.M0(2131754277, null), fi6.M0(2131754272, null), fi6.M0(2131748909, null), o), str);
    }

    public static ny4 a() {
        ny4 ny4Var;
        ny4 ny4Var2 = n;
        if (ny4Var2 == null) {
            synchronized (ny4.class) {
                ny4Var = n;
                if (ny4Var == null) {
                    ny4Var = new ny4();
                    n = ny4Var;
                }
            }
            return ny4Var;
        }
        return ny4Var2;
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
                zf4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(my4 my4Var) {
        this.c.remove(my4Var);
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
        this.a.postRunnable(new xd7(this, i, this.d, (my4[]) this.c.toArray(new my4[0]), iArr, (byte) 15));
    }
}
