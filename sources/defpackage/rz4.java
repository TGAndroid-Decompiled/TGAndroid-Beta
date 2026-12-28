package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class rz4 {
    public static volatile rz4 n;
    public static final ti2 o = new ti2((byte) 2);
    public final sz4 b;
    public nz4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final h01 l;
    public volatile boolean m;
    public final js3 a = new js3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final zk4 k = new zk4(this, (byte) 20);

    public rz4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            tg4.g(e, true);
            str = null;
        }
        this.b = new sz4(new p67(a.b), new mz4(ki6.M0(2131754252, null), ki6.M0(2131754245, null), ki6.M0(2131754240, null), ki6.M0(2131748830, null), o), str);
    }

    public static rz4 a() {
        rz4 rz4Var;
        rz4 rz4Var2 = n;
        if (rz4Var2 == null) {
            synchronized (rz4.class) {
                rz4Var = n;
                if (rz4Var == null) {
                    rz4Var = new rz4();
                    n = rz4Var;
                }
            }
            return rz4Var;
        }
        return rz4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            q63 q63Var = new q63(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, q63Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, q63Var);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(qz4 qz4Var) {
        this.c.remove(qz4Var);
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
        this.a.postRunnable(new qd7(this, i, this.d, (qz4[]) this.c.toArray(new qz4[0]), iArr, (byte) 15));
    }
}
