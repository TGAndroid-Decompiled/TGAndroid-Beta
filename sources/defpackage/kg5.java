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
public final class kg5 extends ub9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final mg5 J;
    public final Context c;
    public final c1a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public kg5(mg5 mg5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = mg5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        ix2 contactsController = mg5Var.getContactsController();
        boolean z = mg5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = mg5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (mg5Var.Q || mg5Var.P || z) {
            ArrayList arrayList2 = mg5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (uh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = mg5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !mhc.z(X1) && !mhc.D(X1) && !mhc.v(X1) && !mhc.C(dialog.id) && !zg7.J2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (uh3.y(dialog2.id) && (M0 = mg5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!ne2.T(M0) || M0.megagroup)) {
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
                    String a = fg5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = fg5.a(tLObject2);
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
                String a3 = fg5.a(tLObject2);
                arrayList3.add(i4, new lg5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        c1a c1aVar = new c1a(false);
        this.f = c1aVar;
        c1aVar.a = new o35(this, (byte) 8);
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof vg5) {
            ((vg5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 0) {
            mg5 mg5Var = this.J;
            if (mg5Var.K != null) {
                View view = pd9Var.a;
                if (view instanceof vg5) {
                    Object object = ((vg5) view).getObject();
                    if ((object instanceof TLRPC.User) && mg5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof lg5) {
                    return ((lg5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (pf6.b0 == 1) {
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
    public final void G(mc9 mc9Var, float f, int[] iArr) {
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
        c1a c1aVar = this.f;
        mg5 mg5Var = this.J;
        if (!mg5Var.P && !mg5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        c1aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            uq3 uq3Var = Utilities.g;
            ig5 ig5Var = new ig5(this, str, (byte) 0);
            this.h = ig5Var;
            uq3Var.d(ig5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        mg5 mg5Var = this.J;
        long j = mg5Var.I;
        long j2 = mg5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            c1a c1aVar = this.f;
            int size2 = c1aVar.d.size();
            int size3 = c1aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (mg5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (mg5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (mg5Var.X) {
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
        if (mg5Var.S) {
            if (j2 != 0) {
                boolean y = ne2.y(3, mg5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = mg5Var.getMessagesController().M0(Long.valueOf(j));
                if (ne2.y(3, M0) && !ne2.t0(M0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof lg5)) {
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
    public final void t(pd9 pd9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.r;
        mg5 mg5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    qqb qqbVar = (qqb) view;
                    if (i == this.x) {
                        qqbVar.o(2131231848, pf6.M0(2131749231, null), false);
                        qqbVar.g(xtb.v6, xtb.u6);
                        return;
                    } else if (this.G == 2) {
                        qqbVar.o(2131232212, pf6.M0(2131752366, null), false);
                        qqbVar.g(xtb.m6, xtb.G6);
                        return;
                    } else {
                        qqbVar.o(2131232212, pf6.M0(2131748856, null), false);
                        qqbVar.g(xtb.m6, xtb.G6);
                        return;
                    }
                }
                return;
            }
            vg5 vg5Var = (vg5) view;
            if (this.n) {
                int size = this.d.size();
                c1a c1aVar = this.f;
                ArrayList arrayList2 = c1aVar.e;
                ArrayList arrayList3 = c1aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) c1aVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = ne2.K((TLRPC.Chat) tLObject, false);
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
                        String str = c1aVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int z1 = ol.z1(K, str);
                            if (z1 != -1) {
                                int length = str.length();
                                if (z1 == 0) {
                                    length++;
                                } else {
                                    z1++;
                                }
                                spannableStringBuilder3.setSpan(new ar4(xtb.q6, null), z1, length + z1, 33);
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
                vg5Var.r = true;
                vg5Var.f = "premium";
                vg5Var.a.setImageDrawable(vg5.b(vg5Var.getContext(), false));
                vg5Var.b.l(pf6.M0(2131746496, null), false);
                ura uraVar = vg5Var.c;
                int i3 = xtb.y6;
                uraVar.setTag(Integer.valueOf(i3));
                if (vg5Var.L) {
                    i3 = xtb.fh;
                }
                vub.W(uraVar, i3, vg5Var.N);
                uraVar.setEmojiColor(uraVar.getTextColor());
                uraVar.l(pf6.M0(2131746494, null), false);
                if (mg5Var.Y == null) {
                    z2 = false;
                }
                vg5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                vg5Var.s = true;
                vg5Var.f = "miniapps";
                af0 af0Var = vg5Var.a;
                vg5Var.getContext();
                af0Var.setImageDrawable(vg5.a(false));
                vg5Var.b.l(pf6.M0(2131746522, null), false);
                ura uraVar2 = vg5Var.c;
                int i4 = xtb.y6;
                uraVar2.setTag(Integer.valueOf(i4));
                if (vg5Var.L) {
                    i4 = xtb.fh;
                }
                vub.W(uraVar2, i4, vg5Var.N);
                uraVar2.setEmojiColor(uraVar2.getTextColor());
                uraVar2.l(pf6.M0(2131746521, null), false);
                if (mg5Var.Z == null) {
                    z2 = false;
                }
                vg5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            vg5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                am6 am6Var = mg5Var.K;
                if (am6Var != null && am6Var.h(j) >= 0) {
                    vg5Var.c(true, false);
                    vg5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (mg5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                vg5Var.c(z, false);
                vg5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        h95 h95Var = (h95) view;
        if (this.n) {
            h95Var.setText(pf6.M0(2131749298, null));
        } else if (i == this.s) {
            h95Var.setText(pf6.M0(2131746484, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof lg5) {
                    h95Var.setText(((lg5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (mg5Var.Y == null && mg5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = pf6.M0(2131751414, null);
            }
            h95Var.a(M0, new ne5(this, (byte) 5));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View h95Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    h95Var = new qqb(context);
                } else {
                    jg5 jg5Var = new jg5(context, null, 0, null, (byte) 0);
                    jg5Var.setLayoutParams(new bd9(-1, -1));
                    jg5Var.e.setVisibility(8);
                    jg5Var.d.setText(pf6.M0(2131747941, null));
                    jg5Var.setAnimateLayoutChange(true);
                    h95Var = jg5Var;
                }
            } else {
                h95Var = new vg5(context, 1, 0, false);
            }
        } else {
            h95Var = new h95(context, null);
        }
        return new pd9(h95Var);
    }
}
