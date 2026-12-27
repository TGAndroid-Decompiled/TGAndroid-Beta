package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class oda {
    public nda a;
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
    public final fv6 f = new fv6();
    public final ArrayList g = new ArrayList();
    public final fv6 h = new fv6();
    public final fv6 i = new fv6();
    public final ArrayList j = new ArrayList();
    public final int m = mfe.w0;
    public boolean p = true;
    public boolean s = false;

    public oda(boolean z) {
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
                mda mdaVar = (mda) this.r.get(charSequence2);
                if (mdaVar == 0) {
                    mdaVar = new Object();
                    mdaVar.a = charSequence2;
                    this.r.put(charSequence2, mdaVar);
                } else {
                    this.q.remove((Object) mdaVar);
                }
                mdaVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, mdaVar);
                z = true;
            }
            if (z) {
                at7.b0(this.m).a.b(new wy9(this, this.q, (byte) 22));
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
        at7.b0(this.m).a.b(new lda(this, (byte) 1));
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
        fv6 fv6Var = this.f;
        if (fv6Var.m() != 0) {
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
                if (obj instanceof xr3) {
                    obj = ((xr3) obj).a;
                }
                if (obj instanceof qwa) {
                    obj = ((qwa) obj).b;
                }
                boolean z = obj instanceof TLRPC.User;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    TLRPC.User user = (TLRPC.User) obj;
                    TLRPC.User user2 = (TLRPC.User) fv6Var.f(user.id);
                    if (user2 != null) {
                        arrayList4.remove(user2);
                        arrayList3.remove(user2);
                        fv6Var.l(user2.id);
                    }
                    long j = user.id;
                    fv6 fv6Var2 = this.h;
                    TLObject tLObject = (TLObject) fv6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        fv6Var2.l(user.id);
                    }
                    long j2 = user.id;
                    fv6 fv6Var3 = this.i;
                    Object f = fv6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        fv6Var3.l(user.id);
                    }
                } else if ((obj instanceof TLRPC.Chat) && (chat = (TLRPC.Chat) fv6Var.f(-((TLRPC.Chat) obj).id)) != null) {
                    arrayList4.remove(chat);
                    arrayList3.remove(chat);
                    fv6Var.l(-chat.id);
                }
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    public final void h(final java.lang.String r22, boolean r23, final boolean r24, final boolean r25, boolean r26, final boolean r27, long r28, boolean r30, int r31, final int r32, final long r33, final java.lang.Runnable r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oda.h(java.lang.String, boolean, boolean, boolean, boolean, boolean, long, boolean, int, int, long, java.lang.Runnable):void");
    }

    public final void i() {
        fv6 fv6Var = this.f;
        if (fv6Var.m() != 0) {
            fv6 fv6Var2 = this.h;
            int m = fv6Var2.m();
            for (int i = 0; i < m; i++) {
                TLRPC.User user = (TLRPC.User) fv6Var.f(fv6Var2.j(i));
                if (user != null) {
                    this.e.remove(user);
                    this.d.remove(user);
                    fv6Var.l(user.id);
                }
            }
        }
    }
}
