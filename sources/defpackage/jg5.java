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
public final class jg5 extends tb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final lg5 J;
    public final Context c;
    public final b1a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public jg5(lg5 lg5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = lg5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        ix2 contactsController = lg5Var.getContactsController();
        boolean z = lg5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = lg5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (lg5Var.Q || lg5Var.P || z) {
            ArrayList arrayList2 = lg5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (uh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = lg5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !lhc.z(X1) && !lhc.D(X1) && !lhc.v(X1) && !lhc.C(dialog.id) && !yg7.J2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (uh3.y(dialog2.id) && (M0 = lg5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!ne2.T(M0) || M0.megagroup)) {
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
                    String a = eg5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = eg5.a(tLObject2);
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
                String a3 = eg5.a(tLObject2);
                arrayList3.add(i4, new kg5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        b1a b1aVar = new b1a(false);
        this.f = b1aVar;
        b1aVar.a = new n35(this, (byte) 8);
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof ug5) {
            ((ug5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f != 0) {
            lg5 lg5Var = this.J;
            if (lg5Var.K != null) {
                View view = od9Var.a;
                if (view instanceof ug5) {
                    Object object = ((ug5) view).getObject();
                    if ((object instanceof TLRPC.User) && lg5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof kg5) {
                    return ((kg5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (of6.b0 == 1) {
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
    public final void G(lc9 lc9Var, float f, int[] iArr) {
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
        b1a b1aVar = this.f;
        lg5 lg5Var = this.J;
        if (!lg5Var.P && !lg5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        b1aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            uq3 uq3Var = Utilities.g;
            hg5 hg5Var = new hg5(this, str, (byte) 0);
            this.h = hg5Var;
            uq3Var.d(hg5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        lg5 lg5Var = this.J;
        long j = lg5Var.I;
        long j2 = lg5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            b1a b1aVar = this.f;
            int size2 = b1aVar.d.size();
            int size3 = b1aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (lg5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (lg5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (lg5Var.X) {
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
        if (lg5Var.S) {
            if (j2 != 0) {
                boolean y = ne2.y(3, lg5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = lg5Var.getMessagesController().M0(Long.valueOf(j));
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof kg5)) {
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
    public final void t(od9 od9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = od9Var.f;
        View view = od9Var.a;
        ArrayList arrayList = this.r;
        lg5 lg5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    pqb pqbVar = (pqb) view;
                    if (i == this.x) {
                        pqbVar.o(2131231848, of6.M0(2131749231, null), false);
                        pqbVar.g(wtb.v6, wtb.u6);
                        return;
                    } else if (this.G == 2) {
                        pqbVar.o(2131232212, of6.M0(2131752366, null), false);
                        pqbVar.g(wtb.m6, wtb.G6);
                        return;
                    } else {
                        pqbVar.o(2131232212, of6.M0(2131748856, null), false);
                        pqbVar.g(wtb.m6, wtb.G6);
                        return;
                    }
                }
                return;
            }
            ug5 ug5Var = (ug5) view;
            if (this.n) {
                int size = this.d.size();
                b1a b1aVar = this.f;
                ArrayList arrayList2 = b1aVar.e;
                ArrayList arrayList3 = b1aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) b1aVar.e.get(((i - size) - size3) - 1);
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
                        String str = b1aVar.c;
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
                                spannableStringBuilder3.setSpan(new zq4(wtb.q6, null), z1, length + z1, 33);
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
                ug5Var.r = true;
                ug5Var.f = "premium";
                ug5Var.a.setImageDrawable(ug5.b(ug5Var.getContext(), false));
                ug5Var.b.l(of6.M0(2131746496, null), false);
                tra traVar = ug5Var.c;
                int i3 = wtb.y6;
                traVar.setTag(Integer.valueOf(i3));
                if (ug5Var.L) {
                    i3 = wtb.fh;
                }
                uub.W(traVar, i3, ug5Var.N);
                traVar.setEmojiColor(traVar.getTextColor());
                traVar.l(of6.M0(2131746494, null), false);
                if (lg5Var.Y == null) {
                    z2 = false;
                }
                ug5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                ug5Var.s = true;
                ug5Var.f = "miniapps";
                af0 af0Var = ug5Var.a;
                ug5Var.getContext();
                af0Var.setImageDrawable(ug5.a(false));
                ug5Var.b.l(of6.M0(2131746522, null), false);
                tra traVar2 = ug5Var.c;
                int i4 = wtb.y6;
                traVar2.setTag(Integer.valueOf(i4));
                if (ug5Var.L) {
                    i4 = wtb.fh;
                }
                uub.W(traVar2, i4, ug5Var.N);
                traVar2.setEmojiColor(traVar2.getTextColor());
                traVar2.l(of6.M0(2131746521, null), false);
                if (lg5Var.Z == null) {
                    z2 = false;
                }
                ug5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            ug5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                zl6 zl6Var = lg5Var.K;
                if (zl6Var != null && zl6Var.h(j) >= 0) {
                    ug5Var.c(true, false);
                    ug5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (lg5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ug5Var.c(z, false);
                ug5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        g95 g95Var = (g95) view;
        if (this.n) {
            g95Var.setText(of6.M0(2131749298, null));
        } else if (i == this.s) {
            g95Var.setText(of6.M0(2131746484, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof kg5) {
                    g95Var.setText(((kg5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (lg5Var.Y == null && lg5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = of6.M0(2131751414, null);
            }
            g95Var.a(M0, new me5(this, (byte) 5));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View g95Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    g95Var = new pqb(context);
                } else {
                    ig5 ig5Var = new ig5(context, null, 0, null, (byte) 0);
                    ig5Var.setLayoutParams(new ad9(-1, -1));
                    ig5Var.e.setVisibility(8);
                    ig5Var.d.setText(of6.M0(2131747941, null));
                    ig5Var.setAnimateLayoutChange(true);
                    g95Var = ig5Var;
                }
            } else {
                g95Var = new ug5(context, 1, 0, false);
            }
        } else {
            g95Var = new g95(context, null);
        }
        return new od9(g95Var);
    }
}
