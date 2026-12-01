package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class hs3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public hs3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            ds3 ds3Var = new ds3(this, (byte) 0);
            vi7 a0 = vi7.a0(i);
            a0.a.c(new kd7((Object) a0, true, (Object) ds3Var, (byte) 17));
        }
    }

    public final void a(gs3 gs3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        vi7 a0 = vi7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(gs3Var.a);
        sb2.append(" (edit=");
        sb2.append(gs3Var.G);
        if (gs3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(gs3Var.H);
            sb3.append(", ");
            if (gs3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = gs3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = gs3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(gs3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        zd4.b(sb2.toString());
        a0.a.c(new fs3(a0, gs3Var, (byte) 1));
        or7.f(i).k(or7.B5, new Object[0]);
    }

    public final void b(ddb ddbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(ddbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                ddb ddbVar = (ddb) arrayList.get(i);
                if (ddbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(ddbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(ddbVar.g);
                    if (ddbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(ddbVar.f);
                        sb3.append(", ");
                        if (ddbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = ddbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = ddbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(ddbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    zd4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(ddbVar.b));
                    ddbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            vi7 a0 = vi7.a0(i2);
            a0.a.c(new c51(a0, arrayList2, (byte) 1));
            or7.f(i2).k(or7.B5, new Object[0]);
        }
    }

    public final void d(ddb ddbVar) {
        if (ddbVar == null) {
            return;
        }
        e(ddbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(ddbVar);
        if (!ddbVar.w) {
            arrayList.add(0, ddbVar);
        }
        gs3 gs3Var = new gs3(ddbVar);
        int i = this.a;
        vi7 a0 = vi7.a0(i);
        a0.a.c(new fs3(a0, gs3Var, (byte) 0));
        or7.f(i).k(or7.B5, new Object[0]);
    }

    public final void e(ddb ddbVar) {
        String str;
        if (ddbVar == null) {
            return;
        }
        if (ddbVar.b == 0) {
            ddbVar.b = Utilities.b.nextLong();
        }
        ddbVar.d = System.currentTimeMillis();
        ddbVar.c = true;
        boolean z = ddbVar.M;
        File file = ddbVar.L;
        if (z) {
            ddbVar.L = f(file);
        } else if (file != null) {
            if (ddbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = ddb.w(this.a, str);
            try {
                gl.E(ddbVar.L, w);
                ddbVar.L = f(w);
                ddbVar.M = true;
            } catch (IOException e) {
                zd4.g(e, true);
            }
        }
        ddbVar.Z0 = f(ddbVar.Z0);
        ddbVar.P0 = f(ddbVar.P0);
        ddbVar.O0 = f(ddbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(ud4.A(4), "drafts");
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
