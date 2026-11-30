package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kr3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public kr3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            gr3 gr3Var = new gr3(this, (byte) 0);
            rg7 a0 = rg7.a0(i);
            a0.a.c(new hb7((Object) a0, true, (Object) gr3Var, (byte) 17));
        }
    }

    public final void a(jr3 jr3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        rg7 a0 = rg7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(jr3Var.a);
        sb2.append(" (edit=");
        sb2.append(jr3Var.G);
        if (jr3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(jr3Var.H);
            sb3.append(", ");
            if (jr3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = jr3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = jr3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(jr3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        yc4.b(sb2.toString());
        a0.a.c(new ir3(a0, jr3Var, (byte) 1));
        ep7.f(i).k(ep7.B5, new Object[0]);
    }

    public final void b(rab rabVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(rabVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                rab rabVar = (rab) arrayList.get(i);
                if (rabVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(rabVar.b);
                    sb2.append(" (edit=");
                    sb2.append(rabVar.g);
                    if (rabVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(rabVar.f);
                        sb3.append(", ");
                        if (rabVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = rabVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = rabVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(rabVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    yc4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(rabVar.b));
                    rabVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            rg7 a0 = rg7.a0(i2);
            a0.a.c(new r41(a0, arrayList2, (byte) 1));
            ep7.f(i2).k(ep7.B5, new Object[0]);
        }
    }

    public final void d(rab rabVar) {
        if (rabVar == null) {
            return;
        }
        e(rabVar);
        ArrayList arrayList = this.b;
        arrayList.remove(rabVar);
        if (!rabVar.w) {
            arrayList.add(0, rabVar);
        }
        jr3 jr3Var = new jr3(rabVar);
        int i = this.a;
        rg7 a0 = rg7.a0(i);
        a0.a.c(new ir3(a0, jr3Var, (byte) 0));
        ep7.f(i).k(ep7.B5, new Object[0]);
    }

    public final void e(rab rabVar) {
        String str;
        if (rabVar == null) {
            return;
        }
        if (rabVar.b == 0) {
            rabVar.b = Utilities.b.nextLong();
        }
        rabVar.d = System.currentTimeMillis();
        rabVar.c = true;
        boolean z = rabVar.M;
        File file = rabVar.L;
        if (z) {
            rabVar.L = f(file);
        } else if (file != null) {
            if (rabVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = rab.w(this.a, str);
            try {
                gl.E(rabVar.L, w);
                rabVar.L = f(w);
                rabVar.M = true;
            } catch (IOException e) {
                yc4.g(e, true);
            }
        }
        rabVar.Z0 = f(rabVar.Z0);
        rabVar.P0 = f(rabVar.P0);
        rabVar.O0 = f(rabVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(tc4.A(4), "drafts");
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
