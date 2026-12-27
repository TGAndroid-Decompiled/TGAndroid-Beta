package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class s35 {
    public static volatile s35 n;
    public static final gl2 o = new gl2((byte) 2);
    public final t35 b;
    public o35 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final i11 l;
    public volatile boolean m;
    public final kv3 a = new kv3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final bp4 k = new bp4(this, (byte) 18);

    public s35() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            mk4.g(e, true);
            str = null;
        }
        this.b = new t35(new md7(a.b), new n35(qo6.M0(2131754252, null), qo6.M0(2131754245, null), qo6.M0(2131754240, null), qo6.M0(2131748830, null), o), str);
    }

    public static s35 a() {
        s35 s35Var;
        s35 s35Var2 = n;
        if (s35Var2 == null) {
            synchronized (s35.class) {
                s35Var = n;
                if (s35Var == null) {
                    s35Var = new s35();
                    n = s35Var;
                }
            }
            return s35Var;
        }
        return s35Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            m93 m93Var = new m93(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, m93Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, m93Var);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(r35 r35Var) {
        this.c.remove(r35Var);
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
        this.a.postRunnable(new tk7(this, i, this.d, (r35[]) this.c.toArray(new r35[0]), iArr, (byte) 15));
    }
}
