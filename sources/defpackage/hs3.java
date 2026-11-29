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
            nh7 a0 = nh7.a0(i);
            a0.a.c(new ec7((Object) a0, true, (Object) ds3Var, (byte) 17));
        }
    }

    public final void a(gs3 gs3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        nh7 a0 = nh7.a0(i);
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
        fd4.b(sb2.toString());
        a0.a.c(new fs3(a0, gs3Var, (byte) 1));
        op7.f(i).k(op7.B5, new Object[0]);
    }

    public final void b(zab zabVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(zabVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                zab zabVar = (zab) arrayList.get(i);
                if (zabVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(zabVar.b);
                    sb2.append(" (edit=");
                    sb2.append(zabVar.g);
                    if (zabVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(zabVar.f);
                        sb3.append(", ");
                        if (zabVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = zabVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = zabVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(zabVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    fd4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(zabVar.b));
                    zabVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            nh7 a0 = nh7.a0(i2);
            a0.a.c(new q51(a0, arrayList2, (byte) 1));
            op7.f(i2).k(op7.B5, new Object[0]);
        }
    }

    public final void d(zab zabVar) {
        if (zabVar == null) {
            return;
        }
        e(zabVar);
        ArrayList arrayList = this.b;
        arrayList.remove(zabVar);
        if (!zabVar.w) {
            arrayList.add(0, zabVar);
        }
        gs3 gs3Var = new gs3(zabVar);
        int i = this.a;
        nh7 a0 = nh7.a0(i);
        a0.a.c(new fs3(a0, gs3Var, (byte) 0));
        op7.f(i).k(op7.B5, new Object[0]);
    }

    public final void e(zab zabVar) {
        String str;
        if (zabVar == null) {
            return;
        }
        if (zabVar.b == 0) {
            zabVar.b = Utilities.b.nextLong();
        }
        zabVar.d = System.currentTimeMillis();
        zabVar.c = true;
        boolean z = zabVar.M;
        File file = zabVar.L;
        if (z) {
            zabVar.L = f(file);
        } else if (file != null) {
            if (zabVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = zab.w(this.a, str);
            try {
                hm.E(zabVar.L, w);
                zabVar.L = f(w);
                zabVar.M = true;
            } catch (IOException e) {
                fd4.g(e, true);
            }
        }
        zabVar.Z0 = f(zabVar.Z0);
        zabVar.P0 = f(zabVar.P0);
        zabVar.O0 = f(zabVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(ad4.z(4), "drafts");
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
