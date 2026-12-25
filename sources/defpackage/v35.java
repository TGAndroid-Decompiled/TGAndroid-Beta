package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class v35 {
    public static volatile v35 n;
    public static final nl2 o = new nl2((byte) 2);
    public final w35 b;
    public r35 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final n11 l;
    public volatile boolean m;
    public final ov3 a = new ov3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final yo4 k = new yo4(this, (byte) 20);

    public v35() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            rk4.g(e, true);
            str = null;
        }
        this.b = new w35(new fd7(a.b), new q35(uo6.M0(2131754252, null), uo6.M0(2131754245, null), uo6.M0(2131754240, null), uo6.M0(2131748830, null), o), str);
    }

    public static v35 a() {
        v35 v35Var;
        v35 v35Var2 = n;
        if (v35Var2 == null) {
            synchronized (v35.class) {
                v35Var = n;
                if (v35Var == null) {
                    v35Var = new v35();
                    n = v35Var;
                }
            }
            return v35Var;
        }
        return v35Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            t93 t93Var = new t93(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, t93Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, t93Var);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(u35 u35Var) {
        this.c.remove(u35Var);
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
        this.a.postRunnable(new pk7(this, i, this.d, (u35[]) this.c.toArray(new u35[0]), iArr, (byte) 15));
    }
}
