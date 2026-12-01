package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class is3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public is3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            es3 es3Var = new es3(this, (byte) 0);
            vi7 a0 = vi7.a0(i);
            a0.a.c(new kd7((Object) a0, true, (Object) es3Var, (byte) 17));
        }
    }

    public final void a(hs3 hs3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        vi7 a0 = vi7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(hs3Var.a);
        sb2.append(" (edit=");
        sb2.append(hs3Var.G);
        if (hs3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(hs3Var.H);
            sb3.append(", ");
            if (hs3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = hs3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = hs3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(hs3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        ae4.b(sb2.toString());
        a0.a.c(new gs3(a0, hs3Var, (byte) 1));
        nr7.f(i).k(nr7.B5, new Object[0]);
    }

    public final void b(cdb cdbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(cdbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                cdb cdbVar = (cdb) arrayList.get(i);
                if (cdbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(cdbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(cdbVar.g);
                    if (cdbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(cdbVar.f);
                        sb3.append(", ");
                        if (cdbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = cdbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = cdbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(cdbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    ae4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(cdbVar.b));
                    cdbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            vi7 a0 = vi7.a0(i2);
            a0.a.c(new c51(a0, arrayList2, (byte) 1));
            nr7.f(i2).k(nr7.B5, new Object[0]);
        }
    }

    public final void d(cdb cdbVar) {
        if (cdbVar == null) {
            return;
        }
        e(cdbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(cdbVar);
        if (!cdbVar.w) {
            arrayList.add(0, cdbVar);
        }
        hs3 hs3Var = new hs3(cdbVar);
        int i = this.a;
        vi7 a0 = vi7.a0(i);
        a0.a.c(new gs3(a0, hs3Var, (byte) 0));
        nr7.f(i).k(nr7.B5, new Object[0]);
    }

    public final void e(cdb cdbVar) {
        String str;
        if (cdbVar == null) {
            return;
        }
        if (cdbVar.b == 0) {
            cdbVar.b = Utilities.b.nextLong();
        }
        cdbVar.d = System.currentTimeMillis();
        cdbVar.c = true;
        boolean z = cdbVar.M;
        File file = cdbVar.L;
        if (z) {
            cdbVar.L = f(file);
        } else if (file != null) {
            if (cdbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = cdb.w(this.a, str);
            try {
                gl.E(cdbVar.L, w);
                cdbVar.L = f(w);
                cdbVar.M = true;
            } catch (IOException e) {
                ae4.g(e, true);
            }
        }
        cdbVar.Z0 = f(cdbVar.Z0);
        cdbVar.P0 = f(cdbVar.P0);
        cdbVar.O0 = f(cdbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(vd4.A(4), "drafts");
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
