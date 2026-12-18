package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class t25 {
    public static volatile t25 n;
    public static final mk2 o = new mk2((byte) 2);
    public final u25 b;
    public p25 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final o01 l;
    public volatile boolean m;
    public final ju3 a = new ju3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final cp4 k = new cp4(this, (byte) 14);

    public t25() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            pj4.g(e, true);
            str = null;
        }
        this.b = new u25(new hc7(a.b), new o25(on6.M0(2131754284, null), on6.M0(2131754277, null), on6.M0(2131754272, null), on6.M0(2131748873, null), o), str);
    }

    public static t25 a() {
        t25 t25Var;
        t25 t25Var2 = n;
        if (t25Var2 == null) {
            synchronized (t25.class) {
                t25Var = n;
                if (t25Var == null) {
                    t25Var = new t25();
                    n = t25Var;
                }
            }
            return t25Var;
        }
        return t25Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            r83 r83Var = new r83(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, r83Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, r83Var);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(s25 s25Var) {
        this.c.remove(s25Var);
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
        this.a.postRunnable(new tj7(this, i, this.d, (s25[]) this.c.toArray(new s25[0]), iArr, (byte) 15));
    }
}
