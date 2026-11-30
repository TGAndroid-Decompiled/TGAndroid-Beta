package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nd5 extends t89 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final pd5 J;
    public final Context c;
    public final cy9 f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public nd5(pd5 pd5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = pd5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        uv2 contactsController = pd5Var.getContactsController();
        boolean z = pd5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = pd5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (pd5Var.Q || pd5Var.P || z) {
            ArrayList arrayList2 = pd5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (fg3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = pd5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !cec.z(X1) && !cec.D(X1) && !cec.v(X1) && !cec.C(dialog.id) && !ce7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (fg3.y(dialog2.id) && (M0 = pd5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!fd2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new Object());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = id5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = id5.a(tLObject2);
                    if (TextUtils.isEmpty(a2)) {
                        substring2 = "";
                    } else {
                        substring2 = a2.substring(0, 1);
                    }
                    if (substring.equals(substring2)) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = id5.a(tLObject2);
                arrayList3.add(i4, new od5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        cy9 cy9Var = new cy9(false);
        this.f = cy9Var;
        cy9Var.a = new b15(this, (byte) 8);
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof zd5) {
            ((zd5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 0) {
            pd5 pd5Var = this.J;
            if (pd5Var.K != null) {
                View view = na9Var.a;
                if (view instanceof zd5) {
                    Object object = ((zd5) view).getObject();
                    if ((object instanceof TLRPC.User) && pd5Var.K.h(((TLRPC.User) object).id) >= 0) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        String str;
        String str2;
        if (!this.n && i >= this.F) {
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            int i2 = this.F;
            if (i < size + i2) {
                TLObject tLObject = (TLObject) arrayList.get(i - i2);
                if (tLObject instanceof od5) {
                    return ((od5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (sc6.b0 == 1) {
                    if (!TextUtils.isEmpty(str)) {
                        return str.substring(0, 1).toUpperCase();
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        return str2.substring(0, 1).toUpperCase();
                    }
                } else if (!TextUtils.isEmpty(str2)) {
                    return str2.substring(0, 1).toUpperCase();
                } else {
                    if (!TextUtils.isEmpty(str)) {
                        return str.substring(0, 1).toUpperCase();
                    }
                }
                return "";
            }
            return null;
        }
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        boolean z;
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        cy9 cy9Var = this.f;
        pd5 pd5Var = this.J;
        if (!pd5Var.P && !pd5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        cy9Var.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            dp3 dp3Var = Utilities.g;
            ld5 ld5Var = new ld5(this, str, (byte) 0);
            this.h = ld5Var;
            dp3Var.d(ld5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        pd5 pd5Var = this.J;
        long j = pd5Var.I;
        long j2 = pd5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            cy9 cy9Var = this.f;
            int size2 = cy9Var.d.size();
            int size3 = cy9Var.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (pd5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (pd5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (pd5Var.X) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.E = i4;
        } else {
            this.w = i;
        }
        this.F = i;
        int size4 = this.r.size() + i;
        if (pd5Var.S) {
            if (j2 != 0) {
                boolean y = fd2.y(3, pd5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = pd5Var.getMessagesController().M0(Long.valueOf(j));
                if (fd2.y(3, M0) && !fd2.t0(M0)) {
                    r0 = 2;
                } else {
                    r0 = 0;
                }
                this.G = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.G = 0;
                z = false;
            }
            if (z) {
                this.F++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.H = 0;
            size4++;
        }
        this.I = size4;
        return size4;
    }

    @Override
    public final int d(int i) {
        if (this.n) {
            if (i == this.f.d.size() + this.d.size()) {
                return 0;
            }
            return 1;
        } else if (i != this.x) {
            if (i != this.s) {
                if (i != this.y && i != this.E) {
                    if (this.G != 0 && i == 0) {
                        return 2;
                    }
                    if (this.H == i) {
                        return 3;
                    }
                    int i2 = i - this.F;
                    if (i2 >= 0) {
                        ArrayList arrayList = this.r;
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof od5)) {
                            return 0;
                        }
                        return 1;
                    }
                    return 1;
                }
                return 1;
            }
            return 0;
        } else {
            return 2;
        }
    }

    @Override
    public final void f() {
        super.f();
        this.J.u0();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = na9Var.f;
        View view = na9Var.a;
        ArrayList arrayList = this.r;
        pd5 pd5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    hnb hnbVar = (hnb) view;
                    if (i == this.x) {
                        hnbVar.o(2131231848, sc6.M0(2131749231, null), false);
                        hnbVar.g(pqb.v6, pqb.u6);
                        return;
                    } else if (this.G == 2) {
                        hnbVar.o(2131232212, sc6.M0(2131752366, null), false);
                        hnbVar.g(pqb.m6, pqb.G6);
                        return;
                    } else {
                        hnbVar.o(2131232212, sc6.M0(2131748856, null), false);
                        hnbVar.g(pqb.m6, pqb.G6);
                        return;
                    }
                }
                return;
            }
            zd5 zd5Var = (zd5) view;
            if (this.n) {
                int size = this.d.size();
                cy9 cy9Var = this.f;
                ArrayList arrayList2 = cy9Var.e;
                ArrayList arrayList3 = cy9Var.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) cy9Var.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = fd2.K((TLRPC.Chat) tLObject, false);
                    } else {
                        return;
                    }
                    if (i < size) {
                        charSequence = (CharSequence) this.e.get(i);
                        if (charSequence != null && !TextUtils.isEmpty(K)) {
                            if (charSequence.toString().startsWith("@" + K)) {
                                spannableStringBuilder2 = charSequence;
                                charSequence = null;
                            }
                        }
                    } else if (i > size && !TextUtils.isEmpty(K)) {
                        String str = cy9Var.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int z1 = gl.z1(K, str);
                            if (z1 != -1) {
                                int length = str.length();
                                if (z1 == 0) {
                                    length++;
                                } else {
                                    z1++;
                                }
                                spannableStringBuilder3.setSpan(new fp4(pqb.q6, null), z1, length + z1, 33);
                            }
                            charSequence = null;
                            spannableStringBuilder2 = spannableStringBuilder3;
                        } catch (Exception unused) {
                            charSequence = null;
                            spannableStringBuilder2 = K;
                        }
                    }
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    spannableStringBuilder2 = charSequence;
                    spannableStringBuilder = spannableStringBuilder4;
                }
                charSequence = null;
                SpannableStringBuilder spannableStringBuilder42 = spannableStringBuilder2;
                spannableStringBuilder2 = charSequence;
                spannableStringBuilder = spannableStringBuilder42;
            } else if (i == this.y) {
                zd5Var.r = true;
                zd5Var.f = "premium";
                zd5Var.a.setImageDrawable(zd5.b(zd5Var.getContext(), false));
                zd5Var.b.l(sc6.M0(2131746501, null), false);
                qoa qoaVar = zd5Var.c;
                int i3 = pqb.y6;
                qoaVar.setTag(Integer.valueOf(i3));
                if (zd5Var.L) {
                    i3 = pqb.fh;
                }
                nrb.W(qoaVar, i3, zd5Var.N);
                qoaVar.setEmojiColor(qoaVar.getTextColor());
                qoaVar.l(sc6.M0(2131746499, null), false);
                if (pd5Var.Y == null) {
                    z2 = false;
                }
                zd5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                zd5Var.s = true;
                zd5Var.f = "miniapps";
                de0 de0Var = zd5Var.a;
                zd5Var.getContext();
                de0Var.setImageDrawable(zd5.a(false));
                zd5Var.b.l(sc6.M0(2131746527, null), false);
                qoa qoaVar2 = zd5Var.c;
                int i4 = pqb.y6;
                qoaVar2.setTag(Integer.valueOf(i4));
                if (zd5Var.L) {
                    i4 = pqb.fh;
                }
                nrb.W(qoaVar2, i4, zd5Var.N);
                qoaVar2.setEmojiColor(qoaVar2.getTextColor());
                qoaVar2.l(sc6.M0(2131746526, null), false);
                if (pd5Var.Z == null) {
                    z2 = false;
                }
                zd5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            zd5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                ej6 ej6Var = pd5Var.K;
                if (ej6Var != null && ej6Var.h(j) >= 0) {
                    zd5Var.c(true, false);
                    zd5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (pd5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                zd5Var.c(z, false);
                zd5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        m65 m65Var = (m65) view;
        if (this.n) {
            m65Var.setText(sc6.M0(2131749298, null));
        } else if (i == this.s) {
            m65Var.setText(sc6.M0(2131746489, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof od5) {
                    m65Var.setText(((od5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (pd5Var.Y == null && pd5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = sc6.M0(2131751414, null);
            }
            m65Var.a(M0, new qb5(this, (byte) 5));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View m65Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    m65Var = new hnb(context);
                } else {
                    md5 md5Var = new md5(context, null, 0, null, (byte) 0);
                    md5Var.setLayoutParams(new z99(-1, -1));
                    md5Var.e.setVisibility(8);
                    md5Var.d.setText(sc6.M0(2131747946, null));
                    md5Var.setAnimateLayoutChange(true);
                    m65Var = md5Var;
                }
            } else {
                m65Var = new zd5(context, 1, 0, false);
            }
        } else {
            m65Var = new m65(context, null);
        }
        return new na9(m65Var);
    }
}
