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
public final class qf5 extends bb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final sf5 J;
    public final Context c;
    public final l0a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public qf5(sf5 sf5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = sf5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        pw2 contactsController = sf5Var.getContactsController();
        boolean z = sf5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = sf5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (sf5Var.Q || sf5Var.P || z) {
            ArrayList arrayList2 = sf5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (bh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = sf5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !ogc.z(X1) && !ogc.D(X1) && !ogc.v(X1) && !ogc.C(dialog.id) && !fg7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (bh3.y(dialog2.id) && (M0 = sf5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!ae2.T(M0) || M0.megagroup)) {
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
                    String a = lf5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = lf5.a(tLObject2);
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
                String a3 = lf5.a(tLObject2);
                arrayList3.add(i4, new rf5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        l0a l0aVar = new l0a(false);
        this.f = l0aVar;
        l0aVar.a = new u25(this, (byte) 8);
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof bg5) {
            ((bg5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f != 0) {
            sf5 sf5Var = this.J;
            if (sf5Var.K != null) {
                View view = yc9Var.a;
                if (view instanceof bg5) {
                    Object object = ((bg5) view).getObject();
                    if ((object instanceof TLRPC.User) && sf5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof rf5) {
                    return ((rf5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (ve6.b0 == 1) {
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
    public final void G(tb9 tb9Var, float f, int[] iArr) {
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
        l0a l0aVar = this.f;
        sf5 sf5Var = this.J;
        if (!sf5Var.P && !sf5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        l0aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            aq3 aq3Var = Utilities.g;
            of5 of5Var = new of5(this, str, (byte) 0);
            this.h = of5Var;
            aq3Var.d(of5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        sf5 sf5Var = this.J;
        long j = sf5Var.I;
        long j2 = sf5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            l0a l0aVar = this.f;
            int size2 = l0aVar.d.size();
            int size3 = l0aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (sf5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (sf5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (sf5Var.X) {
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
        if (sf5Var.S) {
            if (j2 != 0) {
                boolean y = ae2.y(3, sf5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = sf5Var.getMessagesController().M0(Long.valueOf(j));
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof rf5)) {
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
    public final void t(yc9 yc9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        ArrayList arrayList = this.r;
        sf5 sf5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    vpb vpbVar = (vpb) view;
                    if (i == this.x) {
                        vpbVar.o(2131231848, ve6.M0(2131749231, null), false);
                        vpbVar.g(ctb.v6, ctb.u6);
                        return;
                    } else if (this.G == 2) {
                        vpbVar.o(2131232212, ve6.M0(2131752366, null), false);
                        vpbVar.g(ctb.m6, ctb.G6);
                        return;
                    } else {
                        vpbVar.o(2131232212, ve6.M0(2131748856, null), false);
                        vpbVar.g(ctb.m6, ctb.G6);
                        return;
                    }
                }
                return;
            }
            bg5 bg5Var = (bg5) view;
            if (this.n) {
                int size = this.d.size();
                l0a l0aVar = this.f;
                ArrayList arrayList2 = l0aVar.e;
                ArrayList arrayList3 = l0aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) l0aVar.e.get(((i - size) - size3) - 1);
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
                        String str = l0aVar.c;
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
                                spannableStringBuilder3.setSpan(new hq4(ctb.q6, null), z1, length + z1, 33);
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
                bg5Var.r = true;
                bg5Var.f = "premium";
                bg5Var.a.setImageDrawable(bg5.b(bg5Var.getContext(), false));
                bg5Var.b.l(ve6.M0(2131746501, null), false);
                dra draVar = bg5Var.c;
                int i3 = ctb.y6;
                draVar.setTag(Integer.valueOf(i3));
                if (bg5Var.L) {
                    i3 = ctb.fh;
                }
                aub.W(draVar, i3, bg5Var.N);
                draVar.setEmojiColor(draVar.getTextColor());
                draVar.l(ve6.M0(2131746499, null), false);
                if (sf5Var.Y == null) {
                    z2 = false;
                }
                bg5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                bg5Var.s = true;
                bg5Var.f = "miniapps";
                ne0 ne0Var = bg5Var.a;
                bg5Var.getContext();
                ne0Var.setImageDrawable(bg5.a(false));
                bg5Var.b.l(ve6.M0(2131746527, null), false);
                dra draVar2 = bg5Var.c;
                int i4 = ctb.y6;
                draVar2.setTag(Integer.valueOf(i4));
                if (bg5Var.L) {
                    i4 = ctb.fh;
                }
                aub.W(draVar2, i4, bg5Var.N);
                draVar2.setEmojiColor(draVar2.getTextColor());
                draVar2.l(ve6.M0(2131746526, null), false);
                if (sf5Var.Z == null) {
                    z2 = false;
                }
                bg5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            bg5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                gl6 gl6Var = sf5Var.K;
                if (gl6Var != null && gl6Var.h(j) >= 0) {
                    bg5Var.c(true, false);
                    bg5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (sf5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                bg5Var.c(z, false);
                bg5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        n85 n85Var = (n85) view;
        if (this.n) {
            n85Var.setText(ve6.M0(2131749298, null));
        } else if (i == this.s) {
            n85Var.setText(ve6.M0(2131746489, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof rf5) {
                    n85Var.setText(((rf5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (sf5Var.Y == null && sf5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = ve6.M0(2131751414, null);
            }
            n85Var.a(M0, new td5(this, (byte) 5));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View n85Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    n85Var = new vpb(context);
                } else {
                    pf5 pf5Var = new pf5(context, null, 0, null, (byte) 0);
                    pf5Var.setLayoutParams(new kc9(-1, -1));
                    pf5Var.e.setVisibility(8);
                    pf5Var.d.setText(ve6.M0(2131747946, null));
                    pf5Var.setAnimateLayoutChange(true);
                    n85Var = pf5Var;
                }
            } else {
                n85Var = new bg5(context, 1, 0, false);
            }
        } else {
            n85Var = new n85(context, null);
        }
        return new yc9(n85Var);
    }
}
