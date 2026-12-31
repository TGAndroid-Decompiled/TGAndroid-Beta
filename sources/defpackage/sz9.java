package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
public class sz9 {
    public rz9 a;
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
    public final bm6 f = new bm6();
    public final ArrayList g = new ArrayList();
    public final bm6 h = new bm6();
    public final bm6 i = new bm6();
    public final ArrayList j = new ArrayList();
    public final int m = zhf.w0;
    public boolean p = true;
    public boolean s = false;

    public sz9(boolean z) {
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
                qz9 qz9Var = (qz9) this.r.get(charSequence2);
                if (qz9Var == 0) {
                    qz9Var = new Object();
                    qz9Var.a = charSequence2;
                    this.r.put(charSequence2, qz9Var);
                } else {
                    this.q.remove((Object) qz9Var);
                }
                qz9Var.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, qz9Var);
                z = true;
            }
            if (z) {
                wi7.c0(this.m).a.b(new cj9(this, this.q, (byte) 24));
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
        wi7.c0(this.m).a.b(new pz9(this, (byte) 1));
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
        iqb iqbVar;
        this.k = arrayList;
        this.l = arrayList2;
        bm6 bm6Var = this.f;
        if (bm6Var.m() != 0) {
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
                if (obj instanceof hn3) {
                    obj = ((hn3) obj).a;
                }
                if (obj instanceof rha) {
                    obj = ((rha) obj).b;
                }
                boolean z = obj instanceof s8d;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    s8d s8dVar = (s8d) obj;
                    s8d s8dVar2 = (s8d) bm6Var.f(s8dVar.id);
                    if (s8dVar2 != null) {
                        arrayList4.remove(s8dVar2);
                        arrayList3.remove(s8dVar2);
                        bm6Var.l(s8dVar2.id);
                    }
                    long j = s8dVar.id;
                    bm6 bm6Var2 = this.h;
                    TLObject tLObject = (TLObject) bm6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        bm6Var2.l(s8dVar.id);
                    }
                    long j2 = s8dVar.id;
                    bm6 bm6Var3 = this.i;
                    Object f = bm6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        bm6Var3.l(s8dVar.id);
                    }
                } else if ((obj instanceof iqb) && (iqbVar = (iqb) bm6Var.f(-((iqb) obj).id)) != null) {
                    arrayList4.remove(iqbVar);
                    arrayList3.remove(iqbVar);
                    bm6Var.l(-iqbVar.id);
                }
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    public final void h(final java.lang.String r22, boolean r23, final boolean r24, final boolean r25, final boolean r26, final boolean r27, long r28, boolean r30, int r31, final int r32, final long r33, final java.lang.Runnable r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz9.h(java.lang.String, boolean, boolean, boolean, boolean, boolean, long, boolean, int, int, long, java.lang.Runnable):void");
    }

    public final void i() {
        bm6 bm6Var = this.f;
        if (bm6Var.m() != 0) {
            bm6 bm6Var2 = this.h;
            int m = bm6Var2.m();
            for (int i = 0; i < m; i++) {
                s8d s8dVar = (s8d) bm6Var.f(bm6Var2.j(i));
                if (s8dVar != null) {
                    this.e.remove(s8dVar);
                    this.d.remove(s8dVar);
                    bm6Var.l(s8dVar.id);
                }
            }
        }
    }
}
