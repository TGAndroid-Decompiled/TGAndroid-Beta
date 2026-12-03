package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class c1a {
    public b1a a;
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
    public final int m = ygc.t0;
    public boolean p = true;
    public boolean s = false;

    public c1a(boolean z) {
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
                a1a a1aVar = (a1a) this.r.get(charSequence2);
                if (a1aVar == 0) {
                    a1aVar = new Object();
                    a1aVar.a = charSequence2;
                    this.r.put(charSequence2, a1aVar);
                } else {
                    this.q.remove((Object) a1aVar);
                }
                a1aVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, a1aVar);
                z = true;
            }
            if (z) {
                pj7.a0(this.m).a.b(new zo9(this, this.q, (byte) 18));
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
        pj7.a0(this.m).a.b(new z0a(this, (byte) 1));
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
        TLRPC.Chat chat;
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
                if (obj instanceof qn3) {
                    obj = ((qn3) obj).a;
                }
                if (obj instanceof oja) {
                    obj = ((oja) obj).b;
                }
                boolean z = obj instanceof TLRPC.User;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    TLRPC.User user = (TLRPC.User) obj;
                    TLRPC.User user2 = (TLRPC.User) bm6Var.f(user.id);
                    if (user2 != null) {
                        arrayList4.remove(user2);
                        arrayList3.remove(user2);
                        bm6Var.l(user2.id);
                    }
                    long j = user.id;
                    bm6 bm6Var2 = this.h;
                    TLObject tLObject = (TLObject) bm6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        bm6Var2.l(user.id);
                    }
                    long j2 = user.id;
                    bm6 bm6Var3 = this.i;
                    Object f = bm6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        bm6Var3.l(user.id);
                    }
                } else if ((obj instanceof TLRPC.Chat) && (chat = (TLRPC.Chat) bm6Var.f(-((TLRPC.Chat) obj).id)) != null) {
                    arrayList4.remove(chat);
                    arrayList3.remove(chat);
                    bm6Var.l(-chat.id);
                }
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    public final void h(final java.lang.String r22, boolean r23, final boolean r24, final boolean r25, boolean r26, final boolean r27, long r28, boolean r30, int r31, final int r32, final long r33, final java.lang.Runnable r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1a.h(java.lang.String, boolean, boolean, boolean, boolean, boolean, long, boolean, int, int, long, java.lang.Runnable):void");
    }

    public final void i() {
        bm6 bm6Var = this.f;
        if (bm6Var.m() != 0) {
            bm6 bm6Var2 = this.h;
            int m = bm6Var2.m();
            for (int i = 0; i < m; i++) {
                TLRPC.User user = (TLRPC.User) bm6Var.f(bm6Var2.j(i));
                if (user != null) {
                    this.e.remove(user);
                    this.d.remove(user);
                    bm6Var.l(user.id);
                }
            }
        }
    }
}
