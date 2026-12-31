package defpackage;

import android.graphics.Typeface;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class nu1 {
    public z77 a;
    public int b;
    public int c;
    public byte[] e;
    public boolean f;
    public boolean h;
    public String i;
    public ArrayList j;
    public p1d k;
    public toc l;
    public boolean m;
    public ArrayList n;
    public int o;
    public boolean g = false;
    public int d = -1;

    public nu1(int i, int i2, z77 z77Var) {
        fac facVar;
        this.a = z77Var;
        this.b = i;
        this.c = i2;
        boolean z = false;
        if (z77Var != null && (facVar = z77Var.k) != null && facVar.rich_message != null) {
            z = true;
        }
        this.m = z;
        f();
    }

    public static nu1 b(int i, int i2, z77 z77Var) {
        if (z77Var == null) {
            return null;
        }
        z77.E0(z77Var.k);
        return new nu1(i, i2, z77Var);
    }

    public static nu1 c(z77 z77Var) {
        fac facVar = z77Var.k;
        if (facVar != null) {
            if (facVar.message != null || (facVar != null && facVar.rich_message != null)) {
                return b(0, Math.min(gg7.w1(z77Var.K1).r4.f2.f(), d(z77Var)), z77Var);
            }
            return null;
        }
        return null;
    }

    public static int d(z77 z77Var) {
        CharSequence charSequence;
        fac facVar = z77Var.k;
        if (facVar != null) {
            if (facVar != null && facVar.rich_message != null) {
                fp9 fp9Var = z77Var.z2;
                if (fp9Var != null && (charSequence = fp9Var.q) != null) {
                    return charSequence.length();
                }
                return 0;
            }
            String str = facVar.message;
            if (str == null) {
                return 0;
            }
            return str.length();
        }
        return 0;
    }

    public final void a(z77 z77Var) {
        String str;
        int i;
        int i2;
        trc trcVar;
        kp9 kp9Var;
        int[] iArr;
        boolean z = this.m;
        fac facVar = z77Var.k;
        if (z) {
            if (facVar != null && (trcVar = facVar.rich_message) != null) {
                this.a = z77Var;
                String str2 = this.i;
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    ArrayList e = kp9.e(trcVar);
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    while (true) {
                        kp9Var = null;
                        if (i3 >= e.size()) {
                            break;
                        }
                        if (i3 > 0) {
                            sb.append('\n');
                        }
                        kp9.b((urc) e.get(i3), sb, null);
                        i3++;
                    }
                    if (sb.indexOf(str2) >= 0) {
                        if (kp9.c(z77Var)) {
                            iArr = kp9.g(z77Var, this.i, this.o);
                        } else {
                            iArr = null;
                        }
                        if (iArr != null) {
                            kp9Var = kp9.l(iArr[0], iArr[1], z77Var);
                        }
                        if (kp9Var != null) {
                            this.b = iArr[0];
                            this.c = iArr[1];
                            e(kp9Var.b, kp9Var.a);
                        } else {
                            this.b = -1;
                            this.c = -1;
                        }
                        this.f = false;
                        return;
                    }
                }
                this.b = 0;
                this.c = Math.min(gg7.w1(z77Var.K1).r4.f2.f(), d(z77Var));
                this.f = true;
                return;
            }
            qe4.d("ReplyQuote.checkEdit: rich message is null");
            this.f = false;
        } else if (facVar != null && (str = facVar.message) != null) {
            int i4 = this.c;
            if (i4 >= this.b && i4 <= str.length() && this.b <= z77Var.k.message.length() && (i = this.b) >= 0 && (i2 = this.c) >= 0) {
                if (TextUtils.equals(this.i, z77Var.k.message.substring(i, i2))) {
                    this.a = z77Var;
                    f();
                    this.f = false;
                    return;
                }
                int indexOf = z77Var.k.message.indexOf(this.i);
                if (indexOf >= 0) {
                    this.a = z77Var;
                    this.c = (this.c - this.b) + indexOf;
                    this.b = indexOf;
                    f();
                    this.f = false;
                    return;
                }
                this.a = z77Var;
                this.b = 0;
                this.c = z77Var.k.message.length();
                f();
                this.f = true;
                return;
            }
            qe4.d("ReplyQuote.checkEdit: start/end are invalid (" + this.b + ", " + this.c + ", len=" + z77Var.k.message.length() + ")");
            this.f = false;
        } else {
            qe4.d("ReplyQuote.checkEdit: message is null");
            this.f = false;
        }
    }

    public final void e(int i, ArrayList arrayList) {
        this.n = arrayList;
        this.o = i;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            this.j = arrayList2;
            this.i = kp9.i(arrayList, arrayList2);
            return;
        }
        this.n = null;
        this.i = null;
        this.j = null;
    }

    public final void f() {
        fac facVar;
        String str;
        int i;
        ?? r5;
        int i2;
        if (this.m) {
            int i3 = this.b;
            if (i3 >= 0 && (i2 = this.c) >= 0) {
                kp9 l = kp9.l(i3, i2, this.a);
                if (l == null) {
                    qe4.d("ReplyQuote: failed to build a rich quote (" + this.b + ", " + this.c + ")");
                    e(0, null);
                    return;
                }
                e(l.b, l.a);
                return;
            }
            return;
        }
        z77 z77Var = this.a;
        if (z77Var != null && (facVar = z77Var.k) != null && (str = facVar.message) != null) {
            if (this.g) {
                p1d a0 = z77.a0(this.d, z77Var);
                if (a0 == null) {
                    qe4.d("ReplyQuote: todo task is not found");
                    return;
                } else {
                    this.k = a0;
                    return;
                }
            } else if (this.h) {
                toc Y = z77.Y(z77Var, this.e);
                if (Y == null) {
                    qe4.d("ReplyQuote: poll item is not found");
                    return;
                } else {
                    this.l = Y;
                    return;
                }
            } else {
                int i4 = this.c;
                if (i4 >= this.b && i4 <= str.length() && this.b <= this.a.k.message.length() && (i = this.b) >= 0 && this.c >= 0) {
                    String str2 = this.a.k.message;
                    int max = Math.max(0, i);
                    while (max < this.c && Character.isWhitespace(str2.charAt(max))) {
                        max++;
                    }
                    int min = Math.min(this.c, str2.length());
                    while (min > max && Character.isWhitespace(str2.charAt(min - 1))) {
                        min--;
                    }
                    if (max == min) {
                        qe4.d("ReplyQuote: message is full of whitespace");
                        return;
                    }
                    this.i = this.a.k.message.substring(max, min);
                    ArrayList arrayList = this.j;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList<fec> arrayList2 = this.a.k.entities;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        for (int i5 = 0; i5 < this.a.k.entities.size(); i5++) {
                            fec fecVar = this.a.k.entities.get(i5);
                            int i6 = fecVar.offset;
                            int i7 = fecVar.length + i6;
                            Typeface typeface = pm.a;
                            if (Math.max(max, min) >= Math.min(i6, i7) && Math.max(i6, i7) >= Math.min(max, min)) {
                                if (fecVar instanceof jec) {
                                    r5 = new TLObject();
                                } else if (fecVar instanceof uec) {
                                    r5 = new TLObject();
                                } else if (fecVar instanceof dfc) {
                                    r5 = new TLObject();
                                } else if (fecVar instanceof afc) {
                                    r5 = new TLObject();
                                } else if (fecVar instanceof zec) {
                                    r5 = new TLObject();
                                } else if (fecVar instanceof nec) {
                                    ?? tLObject = new TLObject();
                                    nec necVar = (nec) fecVar;
                                    tLObject.document_id = necVar.document_id;
                                    tLObject.document = necVar.document;
                                    r5 = tLObject;
                                }
                                int i8 = fecVar.offset;
                                int i9 = i8 - max;
                                int i10 = (i8 + fecVar.length) - max;
                                if ((i9 >= 0 || i10 >= 0) && (i9 <= min || i10 <= min)) {
                                    r5.offset = Math.max(0, i9);
                                    r5.length = Math.min(i10, min - max) - r5.offset;
                                    ArrayList arrayList3 = this.j;
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        this.j = arrayList3;
                                    }
                                    arrayList3.add(r5);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                qe4.d("ReplyQuote: start/end are invalid (" + this.b + ", " + this.c + ", len=" + this.a.k.message.length() + ")");
                return;
            }
        }
        qe4.d("ReplyQuote: message is null");
    }
}
