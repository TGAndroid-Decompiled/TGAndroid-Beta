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
public final class pf5 extends cb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final rf5 J;
    public final Context c;
    public final m0a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public pf5(rf5 rf5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = rf5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        pw2 contactsController = rf5Var.getContactsController();
        boolean z = rf5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = rf5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (rf5Var.Q || rf5Var.P || z) {
            ArrayList arrayList2 = rf5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (bh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = rf5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !rgc.z(X1) && !rgc.D(X1) && !rgc.v(X1) && !rgc.C(dialog.id) && !fg7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (bh3.y(dialog2.id) && (M0 = rf5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!ae2.T(M0) || M0.megagroup)) {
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
                    String a = kf5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = kf5.a(tLObject2);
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
                String a3 = kf5.a(tLObject2);
                arrayList3.add(i4, new qf5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        m0a m0aVar = new m0a(false);
        this.f = m0aVar;
        m0aVar.a = new t25(this, (byte) 8);
    }

    @Override
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof ag5) {
            ((ag5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f != 0) {
            rf5 rf5Var = this.J;
            if (rf5Var.K != null) {
                View view = zc9Var.a;
                if (view instanceof ag5) {
                    Object object = ((ag5) view).getObject();
                    if ((object instanceof TLRPC.User) && rf5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof qf5) {
                    return ((qf5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (ue6.b0 == 1) {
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
    public final void G(ub9 ub9Var, float f, int[] iArr) {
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
        m0a m0aVar = this.f;
        rf5 rf5Var = this.J;
        if (!rf5Var.P && !rf5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        m0aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            zp3 zp3Var = Utilities.g;
            nf5 nf5Var = new nf5(this, str, (byte) 0);
            this.h = nf5Var;
            zp3Var.d(nf5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        rf5 rf5Var = this.J;
        long j = rf5Var.I;
        long j2 = rf5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            m0a m0aVar = this.f;
            int size2 = m0aVar.d.size();
            int size3 = m0aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (rf5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (rf5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (rf5Var.X) {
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
        if (rf5Var.S) {
            if (j2 != 0) {
                boolean y = ae2.y(3, rf5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = rf5Var.getMessagesController().M0(Long.valueOf(j));
                if (ae2.y(3, M0) && !ae2.t0(M0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof qf5)) {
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
        this.J.w0();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        ArrayList arrayList = this.r;
        rf5 rf5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    xpb xpbVar = (xpb) view;
                    if (i == this.x) {
                        xpbVar.o(2131231848, ue6.M0(2131749231, null), false);
                        xpbVar.g(etb.v6, etb.u6);
                        return;
                    } else if (this.G == 2) {
                        xpbVar.o(2131232212, ue6.M0(2131752366, null), false);
                        xpbVar.g(etb.m6, etb.G6);
                        return;
                    } else {
                        xpbVar.o(2131232212, ue6.M0(2131748856, null), false);
                        xpbVar.g(etb.m6, etb.G6);
                        return;
                    }
                }
                return;
            }
            ag5 ag5Var = (ag5) view;
            if (this.n) {
                int size = this.d.size();
                m0a m0aVar = this.f;
                ArrayList arrayList2 = m0aVar.e;
                ArrayList arrayList3 = m0aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) m0aVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = ae2.K((TLRPC.Chat) tLObject, false);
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
                        String str = m0aVar.c;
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
                                spannableStringBuilder3.setSpan(new gq4(etb.q6, null), z1, length + z1, 33);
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
                ag5Var.r = true;
                ag5Var.f = "premium";
                ag5Var.a.setImageDrawable(ag5.b(ag5Var.getContext(), false));
                ag5Var.b.l(ue6.M0(2131746496, null), false);
                era eraVar = ag5Var.c;
                int i3 = etb.y6;
                eraVar.setTag(Integer.valueOf(i3));
                if (ag5Var.L) {
                    i3 = etb.fh;
                }
                cub.W(eraVar, i3, ag5Var.N);
                eraVar.setEmojiColor(eraVar.getTextColor());
                eraVar.l(ue6.M0(2131746494, null), false);
                if (rf5Var.Y == null) {
                    z2 = false;
                }
                ag5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                ag5Var.s = true;
                ag5Var.f = "miniapps";
                ne0 ne0Var = ag5Var.a;
                ag5Var.getContext();
                ne0Var.setImageDrawable(ag5.a(false));
                ag5Var.b.l(ue6.M0(2131746522, null), false);
                era eraVar2 = ag5Var.c;
                int i4 = etb.y6;
                eraVar2.setTag(Integer.valueOf(i4));
                if (ag5Var.L) {
                    i4 = etb.fh;
                }
                cub.W(eraVar2, i4, ag5Var.N);
                eraVar2.setEmojiColor(eraVar2.getTextColor());
                eraVar2.l(ue6.M0(2131746521, null), false);
                if (rf5Var.Z == null) {
                    z2 = false;
                }
                ag5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            ag5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                fl6 fl6Var = rf5Var.K;
                if (fl6Var != null && fl6Var.h(j) >= 0) {
                    ag5Var.c(true, false);
                    ag5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (rf5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ag5Var.c(z, false);
                ag5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        m85 m85Var = (m85) view;
        if (this.n) {
            m85Var.setText(ue6.M0(2131749298, null));
        } else if (i == this.s) {
            m85Var.setText(ue6.M0(2131746484, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof qf5) {
                    m85Var.setText(((qf5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (rf5Var.Y == null && rf5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = ue6.M0(2131751414, null);
            }
            m85Var.a(M0, new sd5(this, (byte) 5));
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View m85Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    m85Var = new xpb(context);
                } else {
                    of5 of5Var = new of5(context, null, 0, null, (byte) 0);
                    of5Var.setLayoutParams(new lc9(-1, -1));
                    of5Var.e.setVisibility(8);
                    of5Var.d.setText(ue6.M0(2131747941, null));
                    of5Var.setAnimateLayoutChange(true);
                    m85Var = of5Var;
                }
            } else {
                m85Var = new ag5(context, 1, 0, false);
            }
        } else {
            m85Var = new m85(context, null);
        }
        return new zc9(m85Var);
    }
}
