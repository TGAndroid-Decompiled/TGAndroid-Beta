package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qw3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public qw3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            mw3 mw3Var = new mw3(this, (byte) 0);
            sr7 a0 = sr7.a0(i);
            a0.a.b(new hm7((Object) a0, true, (Object) mw3Var, (byte) 18));
        }
    }

    public final void a(pw3 pw3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        sr7 a0 = sr7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(pw3Var.a);
        sb2.append(" (edit=");
        sb2.append(pw3Var.G);
        if (pw3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(pw3Var.H);
            sb3.append(", ");
            if (pw3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = pw3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = pw3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(pw3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        pj4.b(sb2.toString());
        a0.a.b(new ow3(a0, pw3Var, (byte) 1));
        v18.f(i).k(v18.D5, new Object[0]);
    }

    public final void b(aqb aqbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(aqbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                aqb aqbVar = (aqb) arrayList.get(i);
                if (aqbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(aqbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(aqbVar.g);
                    if (aqbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(aqbVar.f);
                        sb3.append(", ");
                        if (aqbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = aqbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = aqbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(aqbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    pj4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(aqbVar.b));
                    aqbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            sr7 a0 = sr7.a0(i2);
            a0.a.b(new q61(a0, arrayList2, (byte) 1));
            v18.f(i2).k(v18.D5, new Object[0]);
        }
    }

    public final void d(aqb aqbVar) {
        if (aqbVar == null) {
            return;
        }
        e(aqbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(aqbVar);
        if (!aqbVar.w) {
            arrayList.add(0, aqbVar);
        }
        pw3 pw3Var = new pw3(aqbVar);
        int i = this.a;
        sr7 a0 = sr7.a0(i);
        a0.a.b(new ow3(a0, pw3Var, (byte) 0));
        v18.f(i).k(v18.D5, new Object[0]);
    }

    public final void e(aqb aqbVar) {
        String str;
        if (aqbVar == null) {
            return;
        }
        if (aqbVar.b == 0) {
            aqbVar.b = Utilities.b.nextLong();
        }
        aqbVar.d = System.currentTimeMillis();
        aqbVar.c = true;
        boolean z = aqbVar.M;
        File file = aqbVar.L;
        if (z) {
            aqbVar.L = f(file);
        } else if (file != null) {
            if (aqbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = aqb.w(this.a, str);
            try {
                cm.E(aqbVar.L, w);
                aqbVar.L = f(w);
                aqbVar.M = true;
            } catch (IOException e) {
                pj4.g(e, true);
            }
        }
        aqbVar.Z0 = f(aqbVar.Z0);
        aqbVar.P0 = f(aqbVar.P0);
        aqbVar.O0 = f(aqbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(kj4.A(4), "drafts");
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
