package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dt3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public dt3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            zs3 zs3Var = new zs3(this, (byte) 0);
            ak7 a0 = ak7.a0(i);
            a0.a.b(new re7((Object) a0, true, (Object) zs3Var, (byte) 17));
        }
    }

    public final void a(ct3 ct3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        ak7 a0 = ak7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(ct3Var.a);
        sb2.append(" (edit=");
        sb2.append(ct3Var.G);
        if (ct3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(ct3Var.H);
            sb3.append(", ");
            if (ct3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = ct3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = ct3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(ct3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        ef4.b(sb2.toString());
        a0.a.b(new bt3(a0, ct3Var, (byte) 1));
        rt7.f(i).k(rt7.D5, new Object[0]);
    }

    public final void b(lfb lfbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(lfbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                lfb lfbVar = (lfb) arrayList.get(i);
                if (lfbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(lfbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(lfbVar.g);
                    if (lfbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(lfbVar.f);
                        sb3.append(", ");
                        if (lfbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = lfbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = lfbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(lfbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    ef4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(lfbVar.b));
                    lfbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            ak7 a0 = ak7.a0(i2);
            a0.a.b(new p51(a0, arrayList2, (byte) 1));
            rt7.f(i2).k(rt7.D5, new Object[0]);
        }
    }

    public final void d(lfb lfbVar) {
        if (lfbVar == null) {
            return;
        }
        e(lfbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(lfbVar);
        if (!lfbVar.w) {
            arrayList.add(0, lfbVar);
        }
        ct3 ct3Var = new ct3(lfbVar);
        int i = this.a;
        ak7 a0 = ak7.a0(i);
        a0.a.b(new bt3(a0, ct3Var, (byte) 0));
        rt7.f(i).k(rt7.D5, new Object[0]);
    }

    public final void e(lfb lfbVar) {
        String str;
        if (lfbVar == null) {
            return;
        }
        if (lfbVar.b == 0) {
            lfbVar.b = Utilities.b.nextLong();
        }
        lfbVar.d = System.currentTimeMillis();
        lfbVar.c = true;
        boolean z = lfbVar.M;
        File file = lfbVar.L;
        if (z) {
            lfbVar.L = f(file);
        } else if (file != null) {
            if (lfbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = lfb.w(this.a, str);
            try {
                pl.E(lfbVar.L, w);
                lfbVar.L = f(w);
                lfbVar.M = true;
            } catch (IOException e) {
                ef4.g(e, true);
            }
        }
        lfbVar.Z0 = f(lfbVar.Z0);
        lfbVar.P0 = f(lfbVar.P0);
        lfbVar.O0 = f(lfbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(ze4.A(4), "drafts");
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
