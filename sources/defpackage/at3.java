package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class at3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public at3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            ws3 ws3Var = new ws3(this, (byte) 0);
            wi7 c0 = wi7.c0(i);
            c0.a.b(new kd7((Object) c0, true, (Object) ws3Var, (byte) 18));
        }
    }

    public final void a(zs3 zs3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        wi7 c0 = wi7.c0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(zs3Var.a);
        sb2.append(" (edit=");
        sb2.append(zs3Var.G);
        if (zs3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(zs3Var.H);
            sb3.append(", ");
            if (zs3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = zs3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = zs3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(zs3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        qe4.b(sb2.toString());
        c0.a.b(new ys3(c0, zs3Var, (byte) 1));
        ws7.f(i).k(ws7.H5, new Object[0]);
    }

    public final void b(bbb bbbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bbbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                bbb bbbVar = (bbb) arrayList.get(i);
                if (bbbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(bbbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(bbbVar.g);
                    if (bbbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(bbbVar.f);
                        sb3.append(", ");
                        if (bbbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = bbbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = bbbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(bbbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    qe4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(bbbVar.b));
                    bbbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            wi7 c0 = wi7.c0(i2);
            c0.a.b(new w51(c0, arrayList2, (byte) 1));
            ws7.f(i2).k(ws7.H5, new Object[0]);
        }
    }

    public final void d(bbb bbbVar) {
        if (bbbVar == null) {
            return;
        }
        e(bbbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(bbbVar);
        if (!bbbVar.w) {
            arrayList.add(0, bbbVar);
        }
        zs3 zs3Var = new zs3(bbbVar);
        int i = this.a;
        wi7 c0 = wi7.c0(i);
        c0.a.b(new ys3(c0, zs3Var, (byte) 0));
        ws7.f(i).k(ws7.H5, new Object[0]);
    }

    public final void e(bbb bbbVar) {
        String str;
        if (bbbVar == null) {
            return;
        }
        if (bbbVar.b == 0) {
            bbbVar.b = Utilities.b.nextLong();
        }
        bbbVar.d = System.currentTimeMillis();
        bbbVar.c = true;
        boolean z = bbbVar.M;
        File file = bbbVar.L;
        if (z) {
            bbbVar.L = f(file);
        } else if (file != null) {
            if (bbbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = bbb.w(this.a, str);
            try {
                pm.E(bbbVar.L, w);
                bbbVar.L = f(w);
                bbbVar.M = true;
            } catch (IOException e) {
                qe4.g(e, true);
            }
        }
        bbbVar.Z0 = f(bbbVar.Z0);
        bbbVar.P0 = f(bbbVar.P0);
        bbbVar.O0 = f(bbbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(le4.B(4), "drafts");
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
