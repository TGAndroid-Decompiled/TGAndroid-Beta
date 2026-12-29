package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qu3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public qu3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            mu3 mu3Var = new mu3(this, (byte) 0);
            cn7 c0 = cn7.c0(i);
            c0.a.b(new lh7((Object) c0, true, (Object) mu3Var, (byte) 18));
        }
    }

    public final void a(pu3 pu3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        cn7 c0 = cn7.c0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(pu3Var.a);
        sb2.append(" (edit=");
        sb2.append(pu3Var.G);
        if (pu3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(pu3Var.H);
            sb3.append(", ");
            if (pu3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = pu3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = pu3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(pu3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        ug4.b(sb2.toString());
        c0.a.b(new ou3(c0, pu3Var, (byte) 1));
        ex7.f(i).k(ex7.H5, new Object[0]);
    }

    public final void b(fib fibVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(fibVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                fib fibVar = (fib) arrayList.get(i);
                if (fibVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(fibVar.b);
                    sb2.append(" (edit=");
                    sb2.append(fibVar.g);
                    if (fibVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(fibVar.f);
                        sb3.append(", ");
                        if (fibVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = fibVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = fibVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(fibVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    ug4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(fibVar.b));
                    fibVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            cn7 c0 = cn7.c0(i2);
            c0.a.b(new i61(c0, arrayList2, (byte) 1));
            ex7.f(i2).k(ex7.H5, new Object[0]);
        }
    }

    public final void d(fib fibVar) {
        if (fibVar == null) {
            return;
        }
        e(fibVar);
        ArrayList arrayList = this.b;
        arrayList.remove(fibVar);
        if (!fibVar.w) {
            arrayList.add(0, fibVar);
        }
        pu3 pu3Var = new pu3(fibVar);
        int i = this.a;
        cn7 c0 = cn7.c0(i);
        c0.a.b(new ou3(c0, pu3Var, (byte) 0));
        ex7.f(i).k(ex7.H5, new Object[0]);
    }

    public final void e(fib fibVar) {
        String str;
        if (fibVar == null) {
            return;
        }
        if (fibVar.b == 0) {
            fibVar.b = Utilities.b.nextLong();
        }
        fibVar.d = System.currentTimeMillis();
        fibVar.c = true;
        boolean z = fibVar.M;
        File file = fibVar.L;
        if (z) {
            fibVar.L = f(file);
        } else if (file != null) {
            if (fibVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = fib.w(this.a, str);
            try {
                nm.E(fibVar.L, w);
                fibVar.L = f(w);
                fibVar.M = true;
            } catch (IOException e) {
                ug4.g(e, true);
            }
        }
        fibVar.Z0 = f(fibVar.Z0);
        fibVar.P0 = f(fibVar.P0);
        fibVar.O0 = f(fibVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(pg4.B(4), "drafts");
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
