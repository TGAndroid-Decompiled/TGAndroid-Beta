package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class nw4 {
    public static volatile nw4 n;
    public static final bi2 o = new bi2((byte) 2);
    public final ow4 b;
    public jw4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final dz0 l;
    public volatile boolean m;
    public final aq3 a = new aq3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final lj4 k = new lj4(this, (byte) 13);

    public nw4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            zd4.g(e, true);
            str = null;
        }
        this.b = new ow4(new n37(a.b), new iw4(ue6.M0(2131754284, null), ue6.M0(2131754277, null), ue6.M0(2131754272, null), ue6.M0(2131748934, null), o), str);
    }

    public static nw4 a() {
        nw4 nw4Var;
        nw4 nw4Var2 = n;
        if (nw4Var2 == null) {
            synchronized (nw4.class) {
                nw4Var = n;
                if (nw4Var == null) {
                    nw4Var = new nw4();
                    n = nw4Var;
                }
            }
            return nw4Var;
        }
        return nw4Var2;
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
                zd4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(mw4 mw4Var) {
        this.c.remove(mw4Var);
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
        this.a.postRunnable(new va7(this, i, this.d, (mw4[]) this.c.toArray(new mw4[0]), iArr, (byte) 15));
    }
}
