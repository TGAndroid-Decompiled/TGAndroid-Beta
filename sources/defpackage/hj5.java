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
public final class hj5 extends se9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final jj5 M;
    public final Context c;
    public final v3a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public hj5(jj5 jj5Var, Context context) {
        tub O0;
        String substring;
        String substring2;
        qzc b2;
        this.M = jj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        hx2 contactsController = jj5Var.getContactsController();
        boolean z = jj5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            qzc b22 = jj5Var.getMessagesController().b2(Long.valueOf(((rxb) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (jj5Var.T || jj5Var.S || z) {
            ArrayList arrayList2 = jj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    yxb yxbVar = (yxb) arrayList2.get(i2);
                    if (fj3.D(yxbVar.id) && !hashSet.contains(Long.valueOf(yxbVar.id)) && (b2 = jj5Var.getMessagesController().b2(Long.valueOf(yxbVar.id))) != null && !n6f.z(b2) && !n6f.D(b2) && !n6f.v(b2) && !n6f.C(yxbVar.id) && !gj7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    yxb yxbVar2 = (yxb) arrayList2.get(i3);
                    if (fj3.y(yxbVar2.id) && (O0 = jj5Var.getMessagesController().O0(Long.valueOf(-yxbVar2.id))) != null && O0.migrated_to == null && (!pe2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new u07((byte) 8));
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String b = u07.b(tLObject);
                    if (TextUtils.isEmpty(b)) {
                        substring = "";
                    } else {
                        substring = b.substring(0, 1);
                    }
                    String b3 = u07.b(tLObject2);
                    if (TextUtils.isEmpty(b3)) {
                        substring2 = "";
                    } else {
                        substring2 = b3.substring(0, 1);
                    }
                    if (substring.equals(substring2)) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String b4 = u07.b(tLObject2);
                arrayList3.add(i4, new ij5(TextUtils.isEmpty(b4) ? "" : b4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        v3a v3aVar = new v3a(false);
        this.f = v3aVar;
        v3aVar.a = new s15(this, (byte) 12);
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof qj5) {
            ((qj5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f != 0) {
            jj5 jj5Var = this.M;
            if (jj5Var.N != null) {
                View view = kg9Var.a;
                if (view instanceof qj5) {
                    Object object = ((qj5) view).getObject();
                    if ((object instanceof qzc) && jj5Var.N.h(((qzc) object).id) >= 0) {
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
        if (!this.n && i >= this.I) {
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            int i2 = this.I;
            if (i < size + i2) {
                TLObject tLObject = (TLObject) arrayList.get(i - i2);
                if (tLObject instanceof ij5) {
                    return ((ij5) tLObject).b;
                }
                if (tLObject instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject;
                    str = qzcVar.first_name;
                    str2 = qzcVar.last_name;
                } else {
                    str = ((tub) tLObject).title;
                    str2 = "";
                }
                if (ki6.b0 == 1) {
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
    public final void G(kf9 kf9Var, float f, int[] iArr) {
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
        v3a v3aVar = this.f;
        jj5 jj5Var = this.M;
        if (!jj5Var.S && !jj5Var.T) {
            z = false;
        } else {
            z = true;
        }
        v3aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            is3 is3Var = Utilities.g;
            fj5 fj5Var = new fj5(this, str, (byte) 0);
            this.h = fj5Var;
            is3Var.c(fj5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        jj5 jj5Var = this.M;
        long j = jj5Var.L;
        long j2 = jj5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            v3a v3aVar = this.f;
            int size2 = v3aVar.d.size();
            int size3 = v3aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (jj5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (jj5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (jj5Var.a0) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.H = i4;
        } else {
            this.w = i;
        }
        this.I = i;
        int size4 = this.r.size() + i;
        if (jj5Var.V) {
            if (j2 != 0) {
                boolean y = pe2.y(3, jj5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                tub O0 = jj5Var.getMessagesController().O0(Long.valueOf(j));
                if (pe2.y(3, O0) && !pe2.t0(O0)) {
                    r0 = 2;
                } else {
                    r0 = 0;
                }
                this.J = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.J = 0;
                z = false;
            }
            if (z) {
                this.I++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.K = 0;
            size4++;
        }
        this.L = size4;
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
                if (i != this.y && i != this.H) {
                    if (this.J != 0 && i == 0) {
                        return 2;
                    }
                    if (this.K == i) {
                        return 3;
                    }
                    int i2 = i - this.I;
                    if (i2 >= 0) {
                        ArrayList arrayList = this.r;
                        if (i2 < arrayList.size() && (arrayList.get(i - this.I) instanceof ij5)) {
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
        this.M.E0();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        ArrayList arrayList = this.r;
        jj5 jj5Var = this.M;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    tfe tfeVar = (tfe) view;
                    if (i == this.x) {
                        tfeVar.o(2131231854, ki6.M0(2131749127, null), false);
                        tfeVar.g(aje.p6, aje.o6);
                        return;
                    } else if (this.J == 2) {
                        tfeVar.o(2131232219, ki6.M0(2131752333, null), false);
                        tfeVar.g(aje.g6, aje.A6);
                        return;
                    } else {
                        tfeVar.o(2131232219, ki6.M0(2131748752, null), false);
                        tfeVar.g(aje.g6, aje.A6);
                        return;
                    }
                }
                return;
            }
            qj5 qj5Var = (qj5) view;
            if (this.n) {
                int size = this.d.size();
                v3a v3aVar = this.f;
                ArrayList arrayList2 = v3aVar.e;
                ArrayList arrayList3 = v3aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) v3aVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof qzc) {
                        K = ((qzc) tLObject).username;
                    } else if (tLObject instanceof tub) {
                        K = pe2.K((tub) tLObject, false);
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
                        String str = v3aVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int C1 = nm.C1(K, str);
                            if (C1 != -1) {
                                int length = str.length();
                                if (C1 == 0) {
                                    length++;
                                } else {
                                    C1++;
                                }
                                spannableStringBuilder3.setSpan(new at4(aje.k6, null), C1, length + C1, 33);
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
                qj5Var.r = true;
                qj5Var.f = "premium";
                qj5Var.a.setImageDrawable(qj5.b(qj5Var.getContext(), false));
                qj5Var.b.l(ki6.M0(2131746346, null), false);
                hua huaVar = qj5Var.c;
                int i3 = aje.s6;
                huaVar.setTag(Integer.valueOf(i3));
                if (qj5Var.O) {
                    i3 = aje.Xg;
                }
                cke.W(huaVar, i3, qj5Var.Q);
                huaVar.setEmojiColor(huaVar.getTextColor());
                huaVar.l(ki6.M0(2131746344, null), false);
                if (jj5Var.b0 == null) {
                    z2 = false;
                }
                qj5Var.c(z2, false);
                return;
            } else if (i == this.H) {
                qj5Var.s = true;
                qj5Var.f = "miniapps";
                cg0 cg0Var = qj5Var.a;
                qj5Var.getContext();
                cg0Var.setImageDrawable(qj5.a(false));
                qj5Var.b.l(ki6.M0(2131746372, null), false);
                hua huaVar2 = qj5Var.c;
                int i4 = aje.s6;
                huaVar2.setTag(Integer.valueOf(i4));
                if (qj5Var.O) {
                    i4 = aje.Xg;
                }
                cke.W(huaVar2, i4, qj5Var.Q);
                huaVar2.setEmojiColor(huaVar2.getTextColor());
                huaVar2.l(ki6.M0(2131746371, null), false);
                if (jj5Var.c0 == null) {
                    z2 = false;
                }
                qj5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.I);
                spannableStringBuilder = null;
            }
            qj5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof qzc) {
                j = ((qzc) tLObject).id;
            } else if (tLObject instanceof tub) {
                j = -((tub) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                xo6 xo6Var = jj5Var.N;
                if (xo6Var != null && xo6Var.h(j) >= 0) {
                    qj5Var.c(true, false);
                    qj5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (jj5Var.d0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                qj5Var.c(z, false);
                qj5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        id5 id5Var = (id5) view;
        if (this.n) {
            id5Var.setText(ki6.M0(2131749194, null));
        } else if (i == this.s) {
            id5Var.setText(ki6.M0(2131746334, null));
        } else {
            int i5 = i - this.I;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                if (tLObject2 instanceof ij5) {
                    id5Var.setText(((ij5) tLObject2).b.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (jj5Var.b0 == null && jj5Var.d0.i()) {
                M0 = "";
            } else {
                M0 = ki6.M0(2131751380, null);
            }
            id5Var.a(M0, new s35(this, (byte) 10));
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View id5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    id5Var = new tfe(context);
                } else {
                    gj5 gj5Var = new gj5(context, null, 0, null, (byte) 0);
                    gj5Var.setLayoutParams(new wf9(-1, -1));
                    gj5Var.e.setVisibility(8);
                    gj5Var.d.setText(ki6.M0(2131747792, null));
                    gj5Var.setAnimateLayoutChange(true);
                    id5Var = gj5Var;
                }
            } else {
                id5Var = new qj5(context, 1, 0, false);
            }
        } else {
            id5Var = new id5(context, null);
        }
        return new kg9(id5Var);
    }
}
