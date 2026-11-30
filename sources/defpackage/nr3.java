package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nr3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public nr3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            jr3 jr3Var = new jr3(this, (byte) 0);
            uh7 a0 = uh7.a0(i);
            a0.a.c(new jc7((Object) a0, true, (Object) jr3Var, (byte) 17));
        }
    }

    public final void a(mr3 mr3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        uh7 a0 = uh7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(mr3Var.a);
        sb2.append(" (edit=");
        sb2.append(mr3Var.G);
        if (mr3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(mr3Var.H);
            sb3.append(", ");
            if (mr3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = mr3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = mr3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(mr3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        ed4.b(sb2.toString());
        a0.a.c(new lr3(a0, mr3Var, (byte) 1));
        lq7.f(i).k(lq7.B5, new Object[0]);
    }

    public final void b(zbb zbbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(zbbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                zbb zbbVar = (zbb) arrayList.get(i);
                if (zbbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(zbbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(zbbVar.g);
                    if (zbbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(zbbVar.f);
                        sb3.append(", ");
                        if (zbbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = zbbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = zbbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(zbbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    ed4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(zbbVar.b));
                    zbbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            uh7 a0 = uh7.a0(i2);
            a0.a.c(new r41(a0, arrayList2, (byte) 1));
            lq7.f(i2).k(lq7.B5, new Object[0]);
        }
    }

    public final void d(zbb zbbVar) {
        if (zbbVar == null) {
            return;
        }
        e(zbbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(zbbVar);
        if (!zbbVar.w) {
            arrayList.add(0, zbbVar);
        }
        mr3 mr3Var = new mr3(zbbVar);
        int i = this.a;
        uh7 a0 = uh7.a0(i);
        a0.a.c(new lr3(a0, mr3Var, (byte) 0));
        lq7.f(i).k(lq7.B5, new Object[0]);
    }

    public final void e(zbb zbbVar) {
        String str;
        if (zbbVar == null) {
            return;
        }
        if (zbbVar.b == 0) {
            zbbVar.b = Utilities.b.nextLong();
        }
        zbbVar.d = System.currentTimeMillis();
        zbbVar.c = true;
        boolean z = zbbVar.M;
        File file = zbbVar.L;
        if (z) {
            zbbVar.L = f(file);
        } else if (file != null) {
            if (zbbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = zbb.w(this.a, str);
            try {
                hl.E(zbbVar.L, w);
                zbbVar.L = f(w);
                zbbVar.M = true;
            } catch (IOException e) {
                ed4.g(e, true);
            }
        }
        zbbVar.Z0 = f(zbbVar.Z0);
        zbbVar.P0 = f(zbbVar.P0);
        zbbVar.O0 = f(zbbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(zc4.A(4), "drafts");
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
