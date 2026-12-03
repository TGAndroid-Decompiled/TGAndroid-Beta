package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bt3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public bt3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            xs3 xs3Var = new xs3(this, (byte) 0);
            oj7 a0 = oj7.a0(i);
            a0.a.c(new ce7((Object) a0, true, (Object) xs3Var, (byte) 17));
        }
    }

    public final void a(at3 at3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        oj7 a0 = oj7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(at3Var.a);
        sb2.append(" (edit=");
        sb2.append(at3Var.G);
        if (at3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(at3Var.H);
            sb3.append(", ");
            if (at3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = at3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = at3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(at3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        ue4.b(sb2.toString());
        a0.a.c(new zs3(a0, at3Var, (byte) 1));
        ds7.f(i).k(ds7.B5, new Object[0]);
    }

    public final void b(vdb vdbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(vdbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                vdb vdbVar = (vdb) arrayList.get(i);
                if (vdbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(vdbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(vdbVar.g);
                    if (vdbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(vdbVar.f);
                        sb3.append(", ");
                        if (vdbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = vdbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = vdbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(vdbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    ue4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(vdbVar.b));
                    vdbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            oj7 a0 = oj7.a0(i2);
            a0.a.c(new o51(a0, arrayList2, (byte) 1));
            ds7.f(i2).k(ds7.B5, new Object[0]);
        }
    }

    public final void d(vdb vdbVar) {
        if (vdbVar == null) {
            return;
        }
        e(vdbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(vdbVar);
        if (!vdbVar.w) {
            arrayList.add(0, vdbVar);
        }
        at3 at3Var = new at3(vdbVar);
        int i = this.a;
        oj7 a0 = oj7.a0(i);
        a0.a.c(new zs3(a0, at3Var, (byte) 0));
        ds7.f(i).k(ds7.B5, new Object[0]);
    }

    public final void e(vdb vdbVar) {
        String str;
        if (vdbVar == null) {
            return;
        }
        if (vdbVar.b == 0) {
            vdbVar.b = Utilities.b.nextLong();
        }
        vdbVar.d = System.currentTimeMillis();
        vdbVar.c = true;
        boolean z = vdbVar.M;
        File file = vdbVar.L;
        if (z) {
            vdbVar.L = f(file);
        } else if (file != null) {
            if (vdbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = vdb.w(this.a, str);
            try {
                ol.E(vdbVar.L, w);
                vdbVar.L = f(w);
                vdbVar.M = true;
            } catch (IOException e) {
                ue4.g(e, true);
            }
        }
        vdbVar.Z0 = f(vdbVar.Z0);
        vdbVar.P0 = f(vdbVar.P0);
        vdbVar.O0 = f(vdbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(pe4.A(4), "drafts");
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
