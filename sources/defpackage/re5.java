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
public final class re5 extends z99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final te5 J;
    public final Context c;
    public final jz9 f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public re5(te5 te5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = te5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        wv2 contactsController = te5Var.getContactsController();
        boolean z = te5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = te5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (te5Var.Q || te5Var.P || z) {
            ArrayList arrayList2 = te5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (ig3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = te5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !jfc.z(X1) && !jfc.D(X1) && !jfc.v(X1) && !jfc.C(dialog.id) && !ef7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (ig3.y(dialog2.id) && (M0 = te5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!gd2.T(M0) || M0.megagroup)) {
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
                    String a = me5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = me5.a(tLObject2);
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
                String a3 = me5.a(tLObject2);
                arrayList3.add(i4, new se5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        jz9 jz9Var = new jz9(false);
        this.f = jz9Var;
        jz9Var.a = new n25(this, (byte) 7);
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof df5) {
            ((df5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f != 0) {
            te5 te5Var = this.J;
            if (te5Var.K != null) {
                View view = ub9Var.a;
                if (view instanceof df5) {
                    Object object = ((df5) view).getObject();
                    if ((object instanceof TLRPC.User) && te5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof se5) {
                    return ((se5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (xd6.b0 == 1) {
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
    public final void G(ra9 ra9Var, float f, int[] iArr) {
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
        jz9 jz9Var = this.f;
        te5 te5Var = this.J;
        if (!te5Var.P && !te5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        jz9Var.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            gp3 gp3Var = Utilities.g;
            pe5 pe5Var = new pe5(this, str, (byte) 0);
            this.h = pe5Var;
            gp3Var.d(pe5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        te5 te5Var = this.J;
        long j = te5Var.I;
        long j2 = te5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            jz9 jz9Var = this.f;
            int size2 = jz9Var.d.size();
            int size3 = jz9Var.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (te5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (te5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (te5Var.X) {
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
        if (te5Var.S) {
            if (j2 != 0) {
                boolean y = gd2.y(3, te5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = te5Var.getMessagesController().M0(Long.valueOf(j));
                if (gd2.y(3, M0) && !gd2.t0(M0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof se5)) {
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
        this.J.v0();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList = this.r;
        te5 te5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    pob pobVar = (pob) view;
                    if (i == this.x) {
                        pobVar.o(2131231848, xd6.M0(2131749231, null), false);
                        pobVar.g(xrb.v6, xrb.u6);
                        return;
                    } else if (this.G == 2) {
                        pobVar.o(2131232212, xd6.M0(2131752366, null), false);
                        pobVar.g(xrb.m6, xrb.G6);
                        return;
                    } else {
                        pobVar.o(2131232212, xd6.M0(2131748856, null), false);
                        pobVar.g(xrb.m6, xrb.G6);
                        return;
                    }
                }
                return;
            }
            df5 df5Var = (df5) view;
            if (this.n) {
                int size = this.d.size();
                jz9 jz9Var = this.f;
                ArrayList arrayList2 = jz9Var.e;
                ArrayList arrayList3 = jz9Var.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) jz9Var.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = gd2.K((TLRPC.Chat) tLObject, false);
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
                        String str = jz9Var.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int z1 = hl.z1(K, str);
                            if (z1 != -1) {
                                int length = str.length();
                                if (z1 == 0) {
                                    length++;
                                } else {
                                    z1++;
                                }
                                spannableStringBuilder3.setSpan(new kp4(xrb.q6, null), z1, length + z1, 33);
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
                df5Var.r = true;
                df5Var.f = "premium";
                df5Var.a.setImageDrawable(df5.b(df5Var.getContext(), false));
                df5Var.b.l(xd6.M0(2131746501, null), false);
                xpa xpaVar = df5Var.c;
                int i3 = xrb.y6;
                xpaVar.setTag(Integer.valueOf(i3));
                if (df5Var.L) {
                    i3 = xrb.fh;
                }
                vsb.W(xpaVar, i3, df5Var.N);
                xpaVar.setEmojiColor(xpaVar.getTextColor());
                xpaVar.l(xd6.M0(2131746499, null), false);
                if (te5Var.Y == null) {
                    z2 = false;
                }
                df5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                df5Var.s = true;
                df5Var.f = "miniapps";
                de0 de0Var = df5Var.a;
                df5Var.getContext();
                de0Var.setImageDrawable(df5.a(false));
                df5Var.b.l(xd6.M0(2131746527, null), false);
                xpa xpaVar2 = df5Var.c;
                int i4 = xrb.y6;
                xpaVar2.setTag(Integer.valueOf(i4));
                if (df5Var.L) {
                    i4 = xrb.fh;
                }
                vsb.W(xpaVar2, i4, df5Var.N);
                xpaVar2.setEmojiColor(xpaVar2.getTextColor());
                xpaVar2.l(xd6.M0(2131746526, null), false);
                if (te5Var.Z == null) {
                    z2 = false;
                }
                df5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            df5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                ik6 ik6Var = te5Var.K;
                if (ik6Var != null && ik6Var.h(j) >= 0) {
                    df5Var.c(true, false);
                    df5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (te5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                df5Var.c(z, false);
                df5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        p75 p75Var = (p75) view;
        if (this.n) {
            p75Var.setText(xd6.M0(2131749298, null));
        } else if (i == this.s) {
            p75Var.setText(xd6.M0(2131746489, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof se5) {
                    p75Var.setText(((se5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (te5Var.Y == null && te5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = xd6.M0(2131751414, null);
            }
            p75Var.a(M0, new uc5(this, (byte) 5));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View p75Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    p75Var = new pob(context);
                } else {
                    qe5 qe5Var = new qe5(context, null, 0, null, (byte) 0);
                    qe5Var.setLayoutParams(new gb9(-1, -1));
                    qe5Var.e.setVisibility(8);
                    qe5Var.d.setText(xd6.M0(2131747946, null));
                    qe5Var.setAnimateLayoutChange(true);
                    p75Var = qe5Var;
                }
            } else {
                p75Var = new df5(context, 1, 0, false);
            }
        } else {
            p75Var = new p75(context, null);
        }
        return new ub9(p75Var);
    }
}
