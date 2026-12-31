package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class cx4 {
    public static volatile cx4 n;
    public static final hh2 o = new hh2((byte) 2);
    public final dx4 b;
    public yw4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final wz0 l;
    public volatile boolean m;
    public final uq3 a = new uq3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final lj4 k = new lj4(this, (byte) 17);

    public cx4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            qe4.g(e, true);
            str = null;
        }
        this.b = new dx4(new z37(a.b), new xw4(rf6.M0(2131754252, null), rf6.M0(2131754245, null), rf6.M0(2131754240, null), rf6.M0(2131748830, null), o), str);
    }

    public static cx4 a() {
        cx4 cx4Var;
        cx4 cx4Var2 = n;
        if (cx4Var2 == null) {
            synchronized (cx4.class) {
                cx4Var = n;
                if (cx4Var == null) {
                    cx4Var = new cx4();
                    n = cx4Var;
                }
            }
            return cx4Var;
        }
        return cx4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            c53 c53Var = new c53(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c53Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, c53Var);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(bx4 bx4Var) {
        this.c.remove(bx4Var);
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
        this.a.postRunnable(new ua7(this, i, this.d, (bx4[]) this.c.toArray(new bx4[0]), iArr, (byte) 15));
    }
}
