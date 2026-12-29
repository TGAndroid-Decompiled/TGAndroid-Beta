package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class sz4 {
    public static volatile sz4 n;
    public static final ui2 o = new ui2((byte) 2);
    public final tz4 b;
    public oz4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final h01 l;
    public volatile boolean m;
    public final ks3 a = new ks3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final al4 k = new al4(this, (byte) 20);

    public sz4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            ug4.g(e, true);
            str = null;
        }
        this.b = new tz4(new w77(a.b), new nz4(fj6.M0(2131754252, null), fj6.M0(2131754245, null), fj6.M0(2131754240, null), fj6.M0(2131748830, null), o), str);
    }

    public static sz4 a() {
        sz4 sz4Var;
        sz4 sz4Var2 = n;
        if (sz4Var2 == null) {
            synchronized (sz4.class) {
                sz4Var = n;
                if (sz4Var == null) {
                    sz4Var = new sz4();
                    n = sz4Var;
                }
            }
            return sz4Var;
        }
        return sz4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            r63 r63Var = new r63(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, r63Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, r63Var);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(rz4 rz4Var) {
        this.c.remove(rz4Var);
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
        this.a.postRunnable(new xe7(this, i, this.d, (rz4[]) this.c.toArray(new rz4[0]), iArr, (byte) 15));
    }
}
