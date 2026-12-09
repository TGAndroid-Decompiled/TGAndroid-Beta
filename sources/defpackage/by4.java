package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class by4 {
    public static volatile by4 n;
    public static final xi2 o = new xi2((byte) 2);
    public final cy4 b;
    public xx4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final a01 l;
    public volatile boolean m;
    public final er3 a = new er3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final ok4 k = new ok4(this, (byte) 15);

    public by4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            mf4.g(e, true);
            str = null;
        }
        this.b = new cy4(new c67(a.b), new wx4(kh6.M0(2131754284, null), kh6.M0(2131754277, null), kh6.M0(2131754272, null), kh6.M0(2131748926, null), o), str);
    }

    public static by4 a() {
        by4 by4Var;
        by4 by4Var2 = n;
        if (by4Var2 == null) {
            synchronized (by4.class) {
                by4Var = n;
                if (by4Var == null) {
                    by4Var = new by4();
                    n = by4Var;
                }
            }
            return by4Var;
        }
        return by4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            c73 c73Var = new c73(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c73Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, c73Var);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(ay4 ay4Var) {
        this.c.remove(ay4Var);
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
        this.a.postRunnable(new md7(this, i, this.d, (ay4[]) this.c.toArray(new ay4[0]), iArr, (byte) 15));
    }
}
