package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class qy4 {
    public static volatile qy4 n;
    public static final jj2 o = new jj2((byte) 2);
    public final ry4 b;
    public my4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final a01 l;
    public volatile boolean m;
    public final ur3 a = new ur3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final ll4 k = new ll4(this, (byte) 13);

    public qy4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            cg4.g(e, true);
            str = null;
        }
        this.b = new ry4(new p67(a.b), new ly4(ii6.M0(2131754284, null), ii6.M0(2131754277, null), ii6.M0(2131754272, null), ii6.M0(2131748909, null), o), str);
    }

    public static qy4 a() {
        qy4 qy4Var;
        qy4 qy4Var2 = n;
        if (qy4Var2 == null) {
            synchronized (qy4.class) {
                qy4Var = n;
                if (qy4Var == null) {
                    qy4Var = new qy4();
                    n = qy4Var;
                }
            }
            return qy4Var;
        }
        return qy4Var2;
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
                cg4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(py4 py4Var) {
        this.c.remove(py4Var);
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
        this.a.postRunnable(new be7(this, i, this.d, (py4[]) this.c.toArray(new py4[0]), iArr, (byte) 15));
    }
}
