package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class rv4 {
    public static volatile rv4 n;
    public final sv4 b;
    public nv4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final sy0 l;
    public volatile boolean m;
    public final hp3 a = new hp3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final qm4 k = new qm4(this, (byte) 10);

    public rv4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            ed4.g(e, true);
            str = null;
        }
        this.b = new sv4(new p27(a.b), new mv4(xd6.M0(2131754284, null), xd6.M0(2131754277, null), xd6.M0(2131754272, null)), str);
    }

    public static rv4 a() {
        rv4 rv4Var;
        rv4 rv4Var2 = n;
        if (rv4Var2 == null) {
            synchronized (rv4.class) {
                rv4Var = n;
                if (rv4Var == null) {
                    rv4Var = new rv4();
                    n = rv4Var;
                }
            }
            return rv4Var;
        }
        return rv4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            e53 e53Var = new e53(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, e53Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, e53Var);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(qv4 qv4Var) {
        this.c.remove(qv4Var);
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
        this.a.postRunnable(new u97(this, i, this.d, (qv4[]) this.c.toArray(new qv4[0]), iArr, (byte) 15));
    }
}
