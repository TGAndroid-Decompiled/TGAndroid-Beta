package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class ix4 {
    public static volatile ix4 n;
    public static final oi2 o = new oi2((byte) 2);
    public final jx4 b;
    public ex4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final pz0 l;
    public volatile boolean m;
    public final vq3 a = new vq3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final vl4 k = new vl4(this, (byte) 12);

    public ix4() {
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
        this.b = new jx4(new h47(a.b), new dx4(pf6.M0(2131754284, null), pf6.M0(2131754277, null), pf6.M0(2131754272, null), pf6.M0(2131748934, null), o), str);
    }

    public static ix4 a() {
        ix4 ix4Var;
        ix4 ix4Var2 = n;
        if (ix4Var2 == null) {
            synchronized (ix4.class) {
                ix4Var = n;
                if (ix4Var == null) {
                    ix4Var = new ix4();
                    n = ix4Var;
                }
            }
            return ix4Var;
        }
        return ix4Var2;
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
                ve4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(hx4 hx4Var) {
        this.c.remove(hx4Var);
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
        this.a.postRunnable(new ob7(this, i, this.d, (hx4[]) this.c.toArray(new hx4[0]), iArr, (byte) 15));
    }
}
