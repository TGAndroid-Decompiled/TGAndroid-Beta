package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rx3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public rx3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            nx3 nx3Var = new nx3(this, (byte) 0);
            at7 b0 = at7.b0(i);
            b0.a.b(new pn7((Object) b0, true, (Object) nx3Var, (byte) 18));
        }
    }

    public final void a(qx3 qx3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        at7 b0 = at7.b0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(qx3Var.a);
        sb2.append(" (edit=");
        sb2.append(qx3Var.G);
        if (qx3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(qx3Var.H);
            sb3.append(", ");
            if (qx3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = qx3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = qx3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(qx3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        mk4.b(sb2.toString());
        b0.a.b(new px3(b0, qx3Var, (byte) 1));
        e38.f(i).k(e38.H5, new Object[0]);
    }

    public final void b(urb urbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(urbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                urb urbVar = (urb) arrayList.get(i);
                if (urbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(urbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(urbVar.g);
                    if (urbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(urbVar.f);
                        sb3.append(", ");
                        if (urbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = urbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = urbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(urbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    mk4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(urbVar.b));
                    urbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            at7 b0 = at7.b0(i2);
            b0.a.b(new k71(b0, arrayList2, (byte) 1));
            e38.f(i2).k(e38.H5, new Object[0]);
        }
    }

    public final void d(urb urbVar) {
        if (urbVar == null) {
            return;
        }
        e(urbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(urbVar);
        if (!urbVar.w) {
            arrayList.add(0, urbVar);
        }
        qx3 qx3Var = new qx3(urbVar);
        int i = this.a;
        at7 b0 = at7.b0(i);
        b0.a.b(new px3(b0, qx3Var, (byte) 0));
        e38.f(i).k(e38.H5, new Object[0]);
    }

    public final void e(urb urbVar) {
        String str;
        if (urbVar == null) {
            return;
        }
        if (urbVar.b == 0) {
            urbVar.b = Utilities.b.nextLong();
        }
        urbVar.d = System.currentTimeMillis();
        urbVar.c = true;
        boolean z = urbVar.M;
        File file = urbVar.L;
        if (z) {
            urbVar.L = f(file);
        } else if (file != null) {
            if (urbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = urb.w(this.a, str);
            try {
                an.E(urbVar.L, w);
                urbVar.L = f(w);
                urbVar.M = true;
            } catch (IOException e) {
                mk4.g(e, true);
            }
        }
        urbVar.Z0 = f(urbVar.Z0);
        urbVar.P0 = f(urbVar.P0);
        urbVar.O0 = f(urbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(hk4.B(4), "drafts");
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
