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
            ui7 a0 = ui7.a0(i);
            a0.a.c(new kd7((Object) a0, true, (Object) ds3Var, (byte) 17));
        }
    }

    public final void a(gs3 gs3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        ui7 a0 = ui7.a0(i);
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
        kr7.f(i).k(kr7.B5, new Object[0]);
    }

    public final void b(zcb zcbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(zcbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                zcb zcbVar = (zcb) arrayList.get(i);
                if (zcbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(zcbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(zcbVar.g);
                    if (zcbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(zcbVar.f);
                        sb3.append(", ");
                        if (zcbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = zcbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = zcbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(zcbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    zd4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(zcbVar.b));
                    zcbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            ui7 a0 = ui7.a0(i2);
            a0.a.c(new c51(a0, arrayList2, (byte) 1));
            kr7.f(i2).k(kr7.B5, new Object[0]);
        }
    }

    public final void d(zcb zcbVar) {
        if (zcbVar == null) {
            return;
        }
        e(zcbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(zcbVar);
        if (!zcbVar.w) {
            arrayList.add(0, zcbVar);
        }
        gs3 gs3Var = new gs3(zcbVar);
        int i = this.a;
        ui7 a0 = ui7.a0(i);
        a0.a.c(new fs3(a0, gs3Var, (byte) 0));
        kr7.f(i).k(kr7.B5, new Object[0]);
    }

    public final void e(zcb zcbVar) {
        String str;
        if (zcbVar == null) {
            return;
        }
        if (zcbVar.b == 0) {
            zcbVar.b = Utilities.b.nextLong();
        }
        zcbVar.d = System.currentTimeMillis();
        zcbVar.c = true;
        boolean z = zcbVar.M;
        File file = zcbVar.L;
        if (z) {
            zcbVar.L = f(file);
        } else if (file != null) {
            if (zcbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = zcb.w(this.a, str);
            try {
                gl.E(zcbVar.L, w);
                zcbVar.L = f(w);
                zcbVar.M = true;
            } catch (IOException e) {
                zd4.g(e, true);
            }
        }
        zcbVar.Z0 = f(zcbVar.Z0);
        zcbVar.P0 = f(zcbVar.P0);
        zcbVar.O0 = f(zcbVar.O0);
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
