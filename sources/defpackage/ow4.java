package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class ow4 {
    public static volatile ow4 n;
    public static final bi2 o = new bi2((byte) 2);
    public final pw4 b;
    public kw4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final dz0 l;
    public volatile boolean m;
    public final bq3 a = new bq3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final ql4 k = new ql4(this, (byte) 11);

    public ow4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            ae4.g(e, true);
            str = null;
        }
        this.b = new pw4(new o37(a.b), new jw4(ve6.M0(2131754284, null), ve6.M0(2131754277, null), ve6.M0(2131754272, null), ve6.M0(2131748934, null), o), str);
    }

    public static ow4 a() {
        ow4 ow4Var;
        ow4 ow4Var2 = n;
        if (ow4Var2 == null) {
            synchronized (ow4.class) {
                ow4Var = n;
                if (ow4Var == null) {
                    ow4Var = new ow4();
                    n = ow4Var;
                }
            }
            return ow4Var;
        }
        return ow4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            z53 z53Var = new z53(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, z53Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, z53Var);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(nw4 nw4Var) {
        this.c.remove(nw4Var);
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
        this.a.postRunnable(new va7(this, i, this.d, (nw4[]) this.c.toArray(new nw4[0]), iArr, (byte) 15));
    }
}
