package defpackage;

import android.graphics.Canvas;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Pair;
import android.view.View;
import java.io.Serializable;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Locale;
public final class fc6 {
    public Object c;
    public Object d;
    public Serializable e = new ArrayList();
    public int a = 0;
    public Serializable f = new ArrayList();
    public int b = 0;

    public fc6(View view) {
        this.c = view;
    }

    public static qg6 j(Layout layout, CharacterStyle characterStyle, float f) {
        if (layout != null && characterStyle != null && (layout.getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) layout.getText();
            yb6 yb6Var = new yb6(true);
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            yb6Var.d(layout, spanStart, f);
            layout.getSelectionPath(spanStart, spanEnd, yb6Var);
            qg6 qg6Var = new qg6();
            qg6Var.l(yb6Var);
            qg6Var.D = true;
            qg6Var.j(4.0f);
            qg6Var.k();
            return qg6Var;
        }
        return null;
    }

    public final void a(jc6 jc6Var, Object obj) {
        ((ArrayList) this.e).add(new Pair(jc6Var, obj));
        this.a++;
        i(obj, true);
    }

    public final void b(qg6 qg6Var, Object obj) {
        ((ArrayList) this.f).add(new Pair(qg6Var, obj));
        this.b++;
        i(obj, true);
    }

    public final u59 c() {
        String str;
        String str2;
        if (this.a == 3) {
            String str3 = (String) this.c;
            boolean z = true;
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            } else {
                int indexOf = str3.indexOf(47);
                if (indexOf >= 0) {
                    str2 = str3.substring(0, indexOf);
                    str = str3.substring(indexOf + 1);
                } else {
                    str = null;
                    str2 = str3;
                }
                if (!TextUtils.isEmpty(str2) && str2.indexOf(58) < 0 && str2.indexOf(63) < 0 && str2.indexOf(35) < 0 && (str == null || (str.length() <= 128 && u59.g.matcher(str).matches()))) {
                    try {
                        String lowerCase = IDN.toASCII(str2, 3).toLowerCase(Locale.US);
                        if (str == null) {
                            str3 = lowerCase;
                        } else {
                            str3 = lowerCase + '/' + str;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
            this.c = str3;
            if (str3 == null || str3.indexOf(47) < 0) {
                z = false;
            }
            String str4 = (String) this.f;
            if (z) {
                String b = u59.b(str4);
                if (b == null) {
                    b = ((String) this.f).toLowerCase(Locale.US);
                }
                this.f = b;
            } else {
                this.f = str4.toLowerCase(Locale.US);
            }
        }
        return new u59(this);
    }

    public final void d() {
        e(true);
    }

    public final void e(boolean z) {
        ArrayList arrayList = (ArrayList) this.e;
        if (z) {
            for (int i = 0; i < this.a; i++) {
                k(i);
            }
        } else if (this.a > 0) {
            for (int i2 = 0; i2 < this.a; i2++) {
                ((jc6) ((Pair) arrayList.get(i2)).first).c();
                i(((Pair) arrayList.get(i2)).second, false);
            }
            arrayList.clear();
            this.a = 0;
            i(null, true);
        }
    }

    public final void f() {
        for (int i = 0; i < this.b; i++) {
            n(i, true);
        }
    }

    public final boolean g(Canvas canvas) {
        int i = 0;
        boolean z = false;
        while (i < this.b) {
            ((qg6) ((Pair) ((ArrayList) this.f).get(i)).first).draw(canvas);
            i++;
            z = true;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            if (!((jc6) ((Pair) ((ArrayList) this.e).get(i2)).first).a(canvas) && !z) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public final boolean h(Canvas canvas, Object obj) {
        boolean z;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        boolean z2 = false;
        for (int i = 0; i < this.b; i++) {
            if (((Pair) arrayList2.get(i)).second == obj) {
                ((qg6) ((Pair) arrayList2.get(i)).first).draw(canvas);
                z2 = true;
            }
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            if (((Pair) arrayList.get(i2)).second == obj) {
                if (!((jc6) ((Pair) arrayList.get(i2)).first).a(canvas) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        i(obj, false);
        return z2;
    }

    public final void i(Object obj, boolean z) {
        View view;
        View view2;
        if (obj instanceof View) {
            ((View) obj).invalidate();
        } else if (obj instanceof yw) {
            yw ywVar = (yw) obj;
            if (!ywVar.c && (view2 = ywVar.b) != null) {
                view2.invalidate();
            }
        } else if (z && (view = (View) this.c) != null) {
            view.invalidate();
        }
        fd2 fd2Var = (fd2) this.d;
        if (fd2Var != null) {
            fd2Var.run();
        }
    }

    public final void k(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (i >= 0 && i < this.a) {
            Pair pair = (Pair) arrayList.get(i);
            jc6 jc6Var = (jc6) pair.first;
            if (jc6Var.p < 0) {
                jc6Var.p = Math.max(jc6Var.o + jc6Var.q, SystemClock.elapsedRealtime());
                i(pair.second, true);
                bm.g3(new ec6(this, jc6Var, (byte) 1), Math.max(0L, (jc6Var.p - SystemClock.elapsedRealtime()) + 175));
            }
        }
    }

    public final void l(jc6 jc6Var, boolean z) {
        Pair pair;
        ArrayList arrayList = (ArrayList) this.e;
        if (jc6Var != null) {
            int i = 0;
            while (true) {
                if (i < this.a) {
                    if (((Pair) arrayList.get(i)).first == jc6Var) {
                        pair = (Pair) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    pair = null;
                    break;
                }
            }
            if (pair != null) {
                if (z) {
                    if (jc6Var.p < 0) {
                        jc6Var.p = Math.max(jc6Var.o + jc6Var.q, SystemClock.elapsedRealtime());
                        i(pair.second, true);
                        bm.g3(new ec6(this, jc6Var, (byte) 0), Math.max(0L, (jc6Var.p - SystemClock.elapsedRealtime()) + 175));
                        return;
                    }
                    return;
                }
                arrayList.remove(pair);
                jc6Var.c();
                this.a = arrayList.size();
                i(pair.second, true);
            }
        }
    }

    public final void m(qg6 qg6Var, boolean z) {
        if (qg6Var != null) {
            for (int i = 0; i < this.b; i++) {
                if (((Pair) ((ArrayList) this.f).get(i)).first == qg6Var) {
                    n(i, z);
                    return;
                }
            }
        }
    }

    public final void n(int i, boolean z) {
        Pair pair;
        ArrayList arrayList = (ArrayList) this.f;
        if (i >= 0 && i < this.b && (pair = (Pair) arrayList.get(i)) != null) {
            qg6 qg6Var = (qg6) pair.first;
            if (z) {
                if (!qg6Var.c()) {
                    if (!qg6Var.d()) {
                        qg6Var.a();
                    }
                    g76 g76Var = new g76(this, qg6Var, (byte) 8);
                    long j = 0;
                    if (qg6Var.c > 0) {
                        j = 320 - (SystemClock.elapsedRealtime() - qg6Var.c);
                    }
                    bm.g3(g76Var, j);
                    return;
                }
                m(qg6Var, false);
                return;
            }
            arrayList.remove(pair);
            qg6Var.b = -1L;
            qg6Var.c = -1L;
            this.b = arrayList.size();
            i(pair.second, true);
        }
    }

    public final void o(int i) {
        if (i == 0) {
            i = 1;
        }
        this.a = i;
    }

    public fc6() {
    }
}
