package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
public class v3a {
    public u3a a;
    public ArrayList k;
    public ArrayList l;
    public String n;
    public final boolean o;
    public ArrayList q;
    public HashMap r;
    public final ArrayList b = new ArrayList();
    public String c = null;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final xo6 f = new xo6();
    public final ArrayList g = new ArrayList();
    public final xo6 h = new xo6();
    public final xo6 i = new xo6();
    public final ArrayList j = new ArrayList();
    public final int m = b6f.w0;
    public boolean p = true;
    public boolean s = false;

    public v3a(boolean z) {
        this.o = z;
    }

    public final void a(CharSequence charSequence) {
        if (charSequence != null) {
            Matcher matcher = Pattern.compile("(^|\\s)#[^0-9][\\w@.]+").matcher(charSequence);
            boolean z = false;
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                if (charSequence.charAt(start) != '@' && charSequence.charAt(start) != '#') {
                    start++;
                }
                String charSequence2 = charSequence.subSequence(start, end).toString();
                if (this.r == null) {
                    this.r = new HashMap();
                    this.q = new ArrayList();
                }
                t3a t3aVar = (t3a) this.r.get(charSequence2);
                if (t3aVar == 0) {
                    t3aVar = new Object();
                    t3aVar.a = charSequence2;
                    this.r.put(charSequence2, t3aVar);
                } else {
                    this.q.remove((Object) t3aVar);
                }
                t3aVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, t3aVar);
                z = true;
            }
            if (z) {
                xl7.b0(this.m).a.b(new or9(this, this.q, (byte) 19));
            }
        }
    }

    public final void b() {
        this.e.clear();
        this.f.b();
        this.d.clear();
    }

    public final void c() {
        this.q = new ArrayList();
        this.r = new HashMap();
        xl7.b0(this.m).a.b(new s3a(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        if (this.b.size() > 0) {
            return true;
        }
        return false;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        int size2;
        Object obj;
        tub tubVar;
        this.k = arrayList;
        this.l = arrayList2;
        xo6 xo6Var = this.f;
        if (xo6Var.m() != 0) {
            if (arrayList == null) {
                if (arrayList2 != null) {
                    size = 0;
                } else {
                    return;
                }
            } else {
                size = arrayList.size();
            }
            if (arrayList2 == null) {
                size2 = 0;
            } else {
                size2 = arrayList2.size();
            }
            int i = size2 + size;
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 < size) {
                    obj = arrayList.get(i2);
                } else {
                    obj = arrayList2.get(i2 - size);
                }
                if (obj instanceof wo3) {
                    obj = ((wo3) obj).a;
                }
                if (obj instanceof gma) {
                    obj = ((gma) obj).b;
                }
                boolean z = obj instanceof qzc;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    qzc qzcVar = (qzc) obj;
                    qzc qzcVar2 = (qzc) xo6Var.f(qzcVar.id);
                    if (qzcVar2 != null) {
                        arrayList4.remove(qzcVar2);
                        arrayList3.remove(qzcVar2);
                        xo6Var.l(qzcVar2.id);
                    }
                    long j = qzcVar.id;
                    xo6 xo6Var2 = this.h;
                    TLObject tLObject = (TLObject) xo6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        xo6Var2.l(qzcVar.id);
                    }
                    long j2 = qzcVar.id;
                    xo6 xo6Var3 = this.i;
                    Object f = xo6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        xo6Var3.l(qzcVar.id);
                    }
                } else if ((obj instanceof tub) && (tubVar = (tub) xo6Var.f(-((tub) obj).id)) != null) {
                    arrayList4.remove(tubVar);
                    arrayList3.remove(tubVar);
                    xo6Var.l(-tubVar.id);
                }
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    public final void h(final java.lang.String r22, boolean r23, final boolean r24, final boolean r25, final boolean r26, final boolean r27, long r28, boolean r30, int r31, final int r32, final long r33, final java.lang.Runnable r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v3a.h(java.lang.String, boolean, boolean, boolean, boolean, boolean, long, boolean, int, int, long, java.lang.Runnable):void");
    }

    public final void i() {
        xo6 xo6Var = this.f;
        if (xo6Var.m() != 0) {
            xo6 xo6Var2 = this.h;
            int m = xo6Var2.m();
            for (int i = 0; i < m; i++) {
                qzc qzcVar = (qzc) xo6Var.f(xo6Var2.j(i));
                if (qzcVar != null) {
                    this.e.remove(qzcVar);
                    this.d.remove(qzcVar);
                    xo6Var.l(qzcVar.id);
                }
            }
        }
    }
}
