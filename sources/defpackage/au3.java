package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class au3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public au3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            wt3 wt3Var = new wt3(this, (byte) 0);
            cm7 a0 = cm7.a0(i);
            a0.a.b(new sg7((Object) a0, true, (Object) wt3Var, (byte) 17));
        }
    }

    public final void a(zt3 zt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        cm7 a0 = cm7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(zt3Var.a);
        sb2.append(" (edit=");
        sb2.append(zt3Var.G);
        if (zt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(zt3Var.H);
            sb3.append(", ");
            if (zt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = zt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = zt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(zt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        cg4.b(sb2.toString());
        a0.a.b(new yt3(a0, zt3Var, (byte) 1));
        uv7.f(i).k(uv7.D5, new Object[0]);
    }

    public final void b(iib iibVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(iibVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                iib iibVar = (iib) arrayList.get(i);
                if (iibVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(iibVar.b);
                    sb2.append(" (edit=");
                    sb2.append(iibVar.g);
                    if (iibVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(iibVar.f);
                        sb3.append(", ");
                        if (iibVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = iibVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = iibVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(iibVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    cg4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(iibVar.b));
                    iibVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            cm7 a0 = cm7.a0(i2);
            a0.a.b(new z51(a0, arrayList2, (byte) 1));
            uv7.f(i2).k(uv7.D5, new Object[0]);
        }
    }

    public final void d(iib iibVar) {
        if (iibVar == null) {
            return;
        }
        e(iibVar);
        ArrayList arrayList = this.b;
        arrayList.remove(iibVar);
        if (!iibVar.w) {
            arrayList.add(0, iibVar);
        }
        zt3 zt3Var = new zt3(iibVar);
        int i = this.a;
        cm7 a0 = cm7.a0(i);
        a0.a.b(new yt3(a0, zt3Var, (byte) 0));
        uv7.f(i).k(uv7.D5, new Object[0]);
    }

    public final void e(iib iibVar) {
        String str;
        if (iibVar == null) {
            return;
        }
        if (iibVar.b == 0) {
            iibVar.b = Utilities.b.nextLong();
        }
        iibVar.d = System.currentTimeMillis();
        iibVar.c = true;
        boolean z = iibVar.M;
        File file = iibVar.L;
        if (z) {
            iibVar.L = f(file);
        } else if (file != null) {
            if (iibVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = iib.w(this.a, str);
            try {
                bm.E(iibVar.L, w);
                iibVar.L = f(w);
                iibVar.M = true;
            } catch (IOException e) {
                cg4.g(e, true);
            }
        }
        iibVar.Z0 = f(iibVar.Z0);
        iibVar.P0 = f(iibVar.P0);
        iibVar.O0 = f(iibVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(xf4.A(4), "drafts");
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
