package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class lt3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public lt3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            ht3 ht3Var = new ht3(this, (byte) 0);
            ml7 a0 = ml7.a0(i);
            a0.a.b(new bg7((Object) a0, true, (Object) ht3Var, (byte) 17));
        }
    }

    public final void a(kt3 kt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        ml7 a0 = ml7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(kt3Var.a);
        sb2.append(" (edit=");
        sb2.append(kt3Var.G);
        if (kt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(kt3Var.H);
            sb3.append(", ");
            if (kt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = kt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = kt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(kt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        mf4.b(sb2.toString());
        a0.a.b(new jt3(a0, kt3Var, (byte) 1));
        dv7.f(i).k(dv7.D5, new Object[0]);
    }

    public final void b(pgb pgbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(pgbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                pgb pgbVar = (pgb) arrayList.get(i);
                if (pgbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(pgbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(pgbVar.g);
                    if (pgbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(pgbVar.f);
                        sb3.append(", ");
                        if (pgbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = pgbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = pgbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(pgbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    mf4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(pgbVar.b));
                    pgbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            ml7 a0 = ml7.a0(i2);
            a0.a.b(new z51(a0, arrayList2, (byte) 1));
            dv7.f(i2).k(dv7.D5, new Object[0]);
        }
    }

    public final void d(pgb pgbVar) {
        if (pgbVar == null) {
            return;
        }
        e(pgbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(pgbVar);
        if (!pgbVar.w) {
            arrayList.add(0, pgbVar);
        }
        kt3 kt3Var = new kt3(pgbVar);
        int i = this.a;
        ml7 a0 = ml7.a0(i);
        a0.a.b(new jt3(a0, kt3Var, (byte) 0));
        dv7.f(i).k(dv7.D5, new Object[0]);
    }

    public final void e(pgb pgbVar) {
        String str;
        if (pgbVar == null) {
            return;
        }
        if (pgbVar.b == 0) {
            pgbVar.b = Utilities.b.nextLong();
        }
        pgbVar.d = System.currentTimeMillis();
        pgbVar.c = true;
        boolean z = pgbVar.M;
        File file = pgbVar.L;
        if (z) {
            pgbVar.L = f(file);
        } else if (file != null) {
            if (pgbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = pgb.w(this.a, str);
            try {
                bm.E(pgbVar.L, w);
                pgbVar.L = f(w);
                pgbVar.M = true;
            } catch (IOException e) {
                mf4.g(e, true);
            }
        }
        pgbVar.Z0 = f(pgbVar.Z0);
        pgbVar.P0 = f(pgbVar.P0);
        pgbVar.O0 = f(pgbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(hf4.A(4), "drafts");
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
