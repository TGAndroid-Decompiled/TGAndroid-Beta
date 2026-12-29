package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
public class q5a {
    public p5a a;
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
    public final sp6 f = new sp6();
    public final ArrayList g = new ArrayList();
    public final sp6 h = new sp6();
    public final sp6 i = new sp6();
    public final ArrayList j = new ArrayList();
    public final int m = t9f.w0;
    public boolean p = true;
    public boolean s = false;

    public q5a(boolean z) {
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
                o5a o5aVar = (o5a) this.r.get(charSequence2);
                if (o5aVar == 0) {
                    o5aVar = new Object();
                    o5aVar.a = charSequence2;
                    this.r.put(charSequence2, o5aVar);
                } else {
                    this.q.remove((Object) o5aVar);
                }
                o5aVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, o5aVar);
                z = true;
            }
            if (z) {
                cn7.c0(this.m).a.b(new po9(this, this.q, (byte) 24));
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
        cn7.c0(this.m).a.b(new n5a(this, (byte) 1));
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
        bxb bxbVar;
        this.k = arrayList;
        this.l = arrayList2;
        sp6 sp6Var = this.f;
        if (sp6Var.m() != 0) {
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
                if (obj instanceof xo3) {
                    obj = ((xo3) obj).a;
                }
                if (obj instanceof coa) {
                    obj = ((coa) obj).b;
                }
                boolean z = obj instanceof k2d;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    k2d k2dVar = (k2d) obj;
                    k2d k2dVar2 = (k2d) sp6Var.f(k2dVar.id);
                    if (k2dVar2 != null) {
                        arrayList4.remove(k2dVar2);
                        arrayList3.remove(k2dVar2);
                        sp6Var.l(k2dVar2.id);
                    }
                    long j = k2dVar.id;
                    sp6 sp6Var2 = this.h;
                    TLObject tLObject = (TLObject) sp6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        sp6Var2.l(k2dVar.id);
                    }
                    long j2 = k2dVar.id;
                    sp6 sp6Var3 = this.i;
                    Object f = sp6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        sp6Var3.l(k2dVar.id);
                    }
                } else if ((obj instanceof bxb) && (bxbVar = (bxb) sp6Var.f(-((bxb) obj).id)) != null) {
                    arrayList4.remove(bxbVar);
                    arrayList3.remove(bxbVar);
                    sp6Var.l(-bxbVar.id);
                }
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    public final void h(final java.lang.String r22, boolean r23, final boolean r24, final boolean r25, final boolean r26, final boolean r27, long r28, boolean r30, int r31, final int r32, final long r33, final java.lang.Runnable r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5a.h(java.lang.String, boolean, boolean, boolean, boolean, boolean, long, boolean, int, int, long, java.lang.Runnable):void");
    }

    public final void i() {
        sp6 sp6Var = this.f;
        if (sp6Var.m() != 0) {
            sp6 sp6Var2 = this.h;
            int m = sp6Var2.m();
            for (int i = 0; i < m; i++) {
                k2d k2dVar = (k2d) sp6Var.f(sp6Var2.j(i));
                if (k2dVar != null) {
                    this.e.remove(k2dVar);
                    this.d.remove(k2dVar);
                    sp6Var.l(k2dVar.id);
                }
            }
        }
    }
}
