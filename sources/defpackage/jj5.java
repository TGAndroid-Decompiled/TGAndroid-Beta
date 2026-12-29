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
public final class jj5 extends kg9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final lj5 M;
    public final Context c;
    public final q5a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public jj5(lj5 lj5Var, Context context) {
        bxb O0;
        String substring;
        String substring2;
        k2d b2;
        this.M = lj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        jx2 contactsController = lj5Var.getContactsController();
        boolean z = lj5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            k2d b22 = lj5Var.getMessagesController().b2(Long.valueOf(((zzb) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (lj5Var.T || lj5Var.S || z) {
            ArrayList arrayList2 = lj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    g0c g0cVar = (g0c) arrayList2.get(i2);
                    if (gj3.D(g0cVar.id) && !hashSet.contains(Long.valueOf(g0cVar.id)) && (b2 = lj5Var.getMessagesController().b2(Long.valueOf(g0cVar.id))) != null && !faf.z(b2) && !faf.D(b2) && !faf.v(b2) && !faf.C(g0cVar.id) && !mk7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    g0c g0cVar2 = (g0c) arrayList2.get(i3);
                    if (gj3.y(g0cVar2.id) && (O0 = lj5Var.getMessagesController().O0(Long.valueOf(-g0cVar2.id))) != null && O0.migrated_to == null && (!qe2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new b27((byte) 8));
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String b = b27.b(tLObject);
                    if (TextUtils.isEmpty(b)) {
                        substring = "";
                    } else {
                        substring = b.substring(0, 1);
                    }
                    String b3 = b27.b(tLObject2);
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
                String b4 = b27.b(tLObject2);
                arrayList3.add(i4, new kj5(TextUtils.isEmpty(b4) ? "" : b4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        q5a q5aVar = new q5a(false);
        this.f = q5aVar;
        q5aVar.a = new t15(this, (byte) 12);
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof sj5) {
            ((sj5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f != 0) {
            lj5 lj5Var = this.M;
            if (lj5Var.N != null) {
                View view = ci9Var.a;
                if (view instanceof sj5) {
                    Object object = ((sj5) view).getObject();
                    if ((object instanceof k2d) && lj5Var.N.h(((k2d) object).id) >= 0) {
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
                if (tLObject instanceof kj5) {
                    return ((kj5) tLObject).b;
                }
                if (tLObject instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject;
                    str = k2dVar.first_name;
                    str2 = k2dVar.last_name;
                } else {
                    str = ((bxb) tLObject).title;
                    str2 = "";
                }
                if (fj6.b0 == 1) {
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
    public final void G(ch9 ch9Var, float f, int[] iArr) {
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
        q5a q5aVar = this.f;
        lj5 lj5Var = this.M;
        if (!lj5Var.S && !lj5Var.T) {
            z = false;
        } else {
            z = true;
        }
        q5aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            js3 js3Var = Utilities.g;
            hj5 hj5Var = new hj5(this, str, (byte) 0);
            this.h = hj5Var;
            js3Var.c(hj5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        lj5 lj5Var = this.M;
        long j = lj5Var.L;
        long j2 = lj5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            q5a q5aVar = this.f;
            int size2 = q5aVar.d.size();
            int size3 = q5aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (lj5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (lj5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (lj5Var.a0) {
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
        if (lj5Var.V) {
            if (j2 != 0) {
                boolean y = qe2.y(3, lj5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                bxb O0 = lj5Var.getMessagesController().O0(Long.valueOf(j));
                if (qe2.y(3, O0) && !qe2.t0(O0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.I) instanceof kj5)) {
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
    public final void t(ci9 ci9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        ArrayList arrayList = this.r;
        lj5 lj5Var = this.M;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    pie pieVar = (pie) view;
                    if (i == this.x) {
                        pieVar.o(2131231854, fj6.M0(2131749127, null), false);
                        pieVar.g(yle.p6, yle.o6);
                        return;
                    } else if (this.J == 2) {
                        pieVar.o(2131232219, fj6.M0(2131752333, null), false);
                        pieVar.g(yle.g6, yle.A6);
                        return;
                    } else {
                        pieVar.o(2131232219, fj6.M0(2131748752, null), false);
                        pieVar.g(yle.g6, yle.A6);
                        return;
                    }
                }
                return;
            }
            sj5 sj5Var = (sj5) view;
            if (this.n) {
                int size = this.d.size();
                q5a q5aVar = this.f;
                ArrayList arrayList2 = q5aVar.e;
                ArrayList arrayList3 = q5aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) q5aVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof k2d) {
                        K = ((k2d) tLObject).username;
                    } else if (tLObject instanceof bxb) {
                        K = qe2.K((bxb) tLObject, false);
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
                        String str = q5aVar.c;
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
                                spannableStringBuilder3.setSpan(new bt4(yle.k6, null), C1, length + C1, 33);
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
                sj5Var.r = true;
                sj5Var.f = "premium";
                sj5Var.a.setImageDrawable(sj5.b(sj5Var.getContext(), false));
                sj5Var.b.l(fj6.M0(2131746313, null), false);
                bwa bwaVar = sj5Var.c;
                int i3 = yle.s6;
                bwaVar.setTag(Integer.valueOf(i3));
                if (sj5Var.O) {
                    i3 = yle.Xg;
                }
                ane.W(bwaVar, i3, sj5Var.Q);
                bwaVar.setEmojiColor(bwaVar.getTextColor());
                bwaVar.l(fj6.M0(2131746311, null), false);
                if (lj5Var.b0 == null) {
                    z2 = false;
                }
                sj5Var.c(z2, false);
                return;
            } else if (i == this.H) {
                sj5Var.s = true;
                sj5Var.f = "miniapps";
                cg0 cg0Var = sj5Var.a;
                sj5Var.getContext();
                cg0Var.setImageDrawable(sj5.a(false));
                sj5Var.b.l(fj6.M0(2131746339, null), false);
                bwa bwaVar2 = sj5Var.c;
                int i4 = yle.s6;
                bwaVar2.setTag(Integer.valueOf(i4));
                if (sj5Var.O) {
                    i4 = yle.Xg;
                }
                ane.W(bwaVar2, i4, sj5Var.Q);
                bwaVar2.setEmojiColor(bwaVar2.getTextColor());
                bwaVar2.l(fj6.M0(2131746338, null), false);
                if (lj5Var.c0 == null) {
                    z2 = false;
                }
                sj5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.I);
                spannableStringBuilder = null;
            }
            sj5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof k2d) {
                j = ((k2d) tLObject).id;
            } else if (tLObject instanceof bxb) {
                j = -((bxb) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                sp6 sp6Var = lj5Var.N;
                if (sp6Var != null && sp6Var.h(j) >= 0) {
                    sj5Var.c(true, false);
                    sj5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (lj5Var.d0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                sj5Var.c(z, false);
                sj5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        kd5 kd5Var = (kd5) view;
        if (this.n) {
            kd5Var.setText(fj6.M0(2131749194, null));
        } else if (i == this.s) {
            kd5Var.setText(fj6.M0(2131746301, null));
        } else {
            int i5 = i - this.I;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                if (tLObject2 instanceof kj5) {
                    kd5Var.setText(((kj5) tLObject2).b.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (lj5Var.b0 == null && lj5Var.d0.i()) {
                M0 = "";
            } else {
                M0 = fj6.M0(2131751380, null);
            }
            kd5Var.a(M0, new t35(this, (byte) 10));
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kd5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    kd5Var = new pie(context);
                } else {
                    ij5 ij5Var = new ij5(context, null, 0, null, (byte) 0);
                    ij5Var.setLayoutParams(new oh9(-1, -1));
                    ij5Var.e.setVisibility(8);
                    ij5Var.d.setText(fj6.M0(2131747759, null));
                    ij5Var.setAnimateLayoutChange(true);
                    kd5Var = ij5Var;
                }
            } else {
                kd5Var = new sj5(context, 1, 0, false);
            }
        } else {
            kd5Var = new kd5(context, null);
        }
        return new ci9(kd5Var);
    }
}
