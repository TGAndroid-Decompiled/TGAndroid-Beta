package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ct3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public ct3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            ys3 ys3Var = new ys3(this, (byte) 0);
            pj7 a0 = pj7.a0(i);
            a0.a.b(new ie7((Object) a0, true, (Object) ys3Var, (byte) 17));
        }
    }

    public final void a(bt3 bt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        pj7 a0 = pj7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(bt3Var.a);
        sb2.append(" (edit=");
        sb2.append(bt3Var.G);
        if (bt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(bt3Var.H);
            sb3.append(", ");
            if (bt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = bt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = bt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(bt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        ve4.b(sb2.toString());
        a0.a.b(new at3(a0, bt3Var, (byte) 1));
        es7.f(i).k(es7.B5, new Object[0]);
    }

    public final void b(wdb wdbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(wdbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                wdb wdbVar = (wdb) arrayList.get(i);
                if (wdbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(wdbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(wdbVar.g);
                    if (wdbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(wdbVar.f);
                        sb3.append(", ");
                        if (wdbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = wdbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = wdbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(wdbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    ve4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(wdbVar.b));
                    wdbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            pj7 a0 = pj7.a0(i2);
            a0.a.b(new p51(a0, arrayList2, (byte) 1));
            es7.f(i2).k(es7.B5, new Object[0]);
        }
    }

    public final void d(wdb wdbVar) {
        if (wdbVar == null) {
            return;
        }
        e(wdbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(wdbVar);
        if (!wdbVar.w) {
            arrayList.add(0, wdbVar);
        }
        bt3 bt3Var = new bt3(wdbVar);
        int i = this.a;
        pj7 a0 = pj7.a0(i);
        a0.a.b(new at3(a0, bt3Var, (byte) 0));
        es7.f(i).k(es7.B5, new Object[0]);
    }

    public final void e(wdb wdbVar) {
        String str;
        if (wdbVar == null) {
            return;
        }
        if (wdbVar.b == 0) {
            wdbVar.b = Utilities.b.nextLong();
        }
        wdbVar.d = System.currentTimeMillis();
        wdbVar.c = true;
        boolean z = wdbVar.M;
        File file = wdbVar.L;
        if (z) {
            wdbVar.L = f(file);
        } else if (file != null) {
            if (wdbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = wdb.w(this.a, str);
            try {
                pl.E(wdbVar.L, w);
                wdbVar.L = f(w);
                wdbVar.M = true;
            } catch (IOException e) {
                ve4.g(e, true);
            }
        }
        wdbVar.Z0 = f(wdbVar.Z0);
        wdbVar.P0 = f(wdbVar.P0);
        wdbVar.O0 = f(wdbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(qe4.A(4), "drafts");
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
