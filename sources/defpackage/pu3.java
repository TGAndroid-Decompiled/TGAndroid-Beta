package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pu3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public pu3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            lu3 lu3Var = new lu3(this, (byte) 0);
            xl7 b0 = xl7.b0(i);
            b0.a.b(new eg7((Object) b0, true, (Object) lu3Var, (byte) 18));
        }
    }

    public final void a(ou3 ou3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        xl7 b0 = xl7.b0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(ou3Var.a);
        sb2.append(" (edit=");
        sb2.append(ou3Var.G);
        if (ou3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(ou3Var.H);
            sb3.append(", ");
            if (ou3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = ou3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = ou3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(ou3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        tg4.b(sb2.toString());
        b0.a.b(new nu3(b0, ou3Var, (byte) 1));
        yv7.f(i).k(yv7.H5, new Object[0]);
    }

    public final void b(kgb kgbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(kgbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                kgb kgbVar = (kgb) arrayList.get(i);
                if (kgbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(kgbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(kgbVar.g);
                    if (kgbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(kgbVar.f);
                        sb3.append(", ");
                        if (kgbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = kgbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = kgbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(kgbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    tg4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(kgbVar.b));
                    kgbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            xl7 b0 = xl7.b0(i2);
            b0.a.b(new h61(b0, arrayList2, (byte) 1));
            yv7.f(i2).k(yv7.H5, new Object[0]);
        }
    }

    public final void d(kgb kgbVar) {
        if (kgbVar == null) {
            return;
        }
        e(kgbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(kgbVar);
        if (!kgbVar.w) {
            arrayList.add(0, kgbVar);
        }
        ou3 ou3Var = new ou3(kgbVar);
        int i = this.a;
        xl7 b0 = xl7.b0(i);
        b0.a.b(new nu3(b0, ou3Var, (byte) 0));
        yv7.f(i).k(yv7.H5, new Object[0]);
    }

    public final void e(kgb kgbVar) {
        String str;
        if (kgbVar == null) {
            return;
        }
        if (kgbVar.b == 0) {
            kgbVar.b = Utilities.b.nextLong();
        }
        kgbVar.d = System.currentTimeMillis();
        kgbVar.c = true;
        boolean z = kgbVar.M;
        File file = kgbVar.L;
        if (z) {
            kgbVar.L = f(file);
        } else if (file != null) {
            if (kgbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = kgb.w(this.a, str);
            try {
                nm.E(kgbVar.L, w);
                kgbVar.L = f(w);
                kgbVar.M = true;
            } catch (IOException e) {
                tg4.g(e, true);
            }
        }
        kgbVar.Z0 = f(kgbVar.Z0);
        kgbVar.P0 = f(kgbVar.P0);
        kgbVar.O0 = f(kgbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(og4.B(4), "drafts");
            this.g = file2;
            if (!file2.exists()) {
                this.g.mkdir();
            }
        }
        if (!file.getAbsolutePath().startsWith(this.g.getAbsolutePath())) {
            File file3 = new File(this.g, file.getName());
            if (file.renameTo(file3)) {
                return file3;
            }
        }
        return file;
    }
}
