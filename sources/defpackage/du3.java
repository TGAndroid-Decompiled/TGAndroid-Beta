package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class du3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public du3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            zt3 zt3Var = new zt3(this, (byte) 0);
            en7 a0 = en7.a0(i);
            a0.a.b(new vh7((Object) a0, true, (Object) zt3Var, (byte) 17));
        }
    }

    public final void a(cu3 cu3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        en7 a0 = en7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(cu3Var.a);
        sb2.append(" (edit=");
        sb2.append(cu3Var.G);
        if (cu3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(cu3Var.H);
            sb3.append(", ");
            if (cu3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = cu3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = cu3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(cu3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        zf4.b(sb2.toString());
        a0.a.b(new bu3(a0, cu3Var, (byte) 1));
        xw7.f(i).k(xw7.G5, new Object[0]);
    }

    public final void b(hkb hkbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(hkbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                hkb hkbVar = (hkb) arrayList.get(i);
                if (hkbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(hkbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(hkbVar.g);
                    if (hkbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(hkbVar.f);
                        sb3.append(", ");
                        if (hkbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = hkbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = hkbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(hkbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    zf4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(hkbVar.b));
                    hkbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            en7 a0 = en7.a0(i2);
            a0.a.b(new w51(a0, arrayList2, (byte) 1));
            xw7.f(i2).k(xw7.G5, new Object[0]);
        }
    }

    public final void d(hkb hkbVar) {
        if (hkbVar == null) {
            return;
        }
        e(hkbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(hkbVar);
        if (!hkbVar.w) {
            arrayList.add(0, hkbVar);
        }
        cu3 cu3Var = new cu3(hkbVar);
        int i = this.a;
        en7 a0 = en7.a0(i);
        a0.a.b(new bu3(a0, cu3Var, (byte) 0));
        xw7.f(i).k(xw7.G5, new Object[0]);
    }

    public final void e(hkb hkbVar) {
        String str;
        if (hkbVar == null) {
            return;
        }
        if (hkbVar.b == 0) {
            hkbVar.b = Utilities.b.nextLong();
        }
        hkbVar.d = System.currentTimeMillis();
        hkbVar.c = true;
        boolean z = hkbVar.M;
        File file = hkbVar.L;
        if (z) {
            hkbVar.L = f(file);
        } else if (file != null) {
            if (hkbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = hkb.w(this.a, str);
            try {
                bm.E(hkbVar.L, w);
                hkbVar.L = f(w);
                hkbVar.M = true;
            } catch (IOException e) {
                zf4.g(e, true);
            }
        }
        hkbVar.Z0 = f(hkbVar.Z0);
        hkbVar.P0 = f(hkbVar.P0);
        hkbVar.O0 = f(hkbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(uf4.B(4), "drafts");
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
