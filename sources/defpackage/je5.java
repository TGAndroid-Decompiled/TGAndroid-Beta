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
public final class je5 extends c99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final le5 J;
    public final Context c;
    public final ky9 f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public je5(le5 le5Var, Context context) {
        TLRPC.Chat N0;
        String substring;
        String substring2;
        TLRPC.User Y1;
        this.J = le5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        rw2 contactsController = le5Var.getContactsController();
        boolean z = le5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User Y12 = le5Var.getMessagesController().Y1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (Y12 != null && !Y12.self && !Y12.deleted) {
                this.r.add(Y12);
                hashSet.add(Long.valueOf(Y12.id));
            }
        }
        if (le5Var.Q || le5Var.P || z) {
            ArrayList arrayList2 = le5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (fh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (Y1 = le5Var.getMessagesController().Y1(Long.valueOf(dialog.id))) != null && !nec.z(Y1) && !nec.D(Y1) && !nec.v(Y1) && !nec.C(dialog.id) && !ye7.L2(Y1)) {
                        this.r.add(Y1);
                        hashSet.add(Long.valueOf(Y1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (fh3.y(dialog2.id) && (N0 = le5Var.getMessagesController().N0(Long.valueOf(-dialog2.id))) != null && N0.migrated_to == null && (!de2.T(N0) || N0.megagroup)) {
                        this.r.add(N0);
                    }
                }
            }
            Collections.sort(this.r, new Object());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = ee5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = ee5.a(tLObject2);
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
                String a3 = ee5.a(tLObject2);
                arrayList3.add(i4, new ke5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        ky9 ky9Var = new ky9(false);
        this.f = ky9Var;
        ky9Var.a = new ux4(this, (byte) 11);
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ue5) {
            ((ue5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 0) {
            le5 le5Var = this.J;
            if (le5Var.K != null) {
                View view = xa9Var.a;
                if (view instanceof ue5) {
                    Object object = ((ue5) view).getObject();
                    if ((object instanceof TLRPC.User) && le5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof ke5) {
                    return ((ke5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (nd6.b0 == 1) {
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
    public final void G(u99 u99Var, float f, int[] iArr) {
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
        ky9 ky9Var = this.f;
        le5 le5Var = this.J;
        if (!le5Var.P && !le5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        ky9Var.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            aq3 aq3Var = Utilities.g;
            he5 he5Var = new he5(this, str, (byte) 0);
            this.h = he5Var;
            aq3Var.d(he5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        le5 le5Var = this.J;
        long j = le5Var.I;
        long j2 = le5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            ky9 ky9Var = this.f;
            int size2 = ky9Var.d.size();
            int size3 = ky9Var.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (le5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (le5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (le5Var.X) {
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
        if (le5Var.S) {
            if (j2 != 0) {
                boolean y = de2.y(3, le5Var.getMessagesController().N0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat N0 = le5Var.getMessagesController().N0(Long.valueOf(j));
                if (de2.y(3, N0) && !de2.t0(N0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof ke5)) {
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
    public final void t(xa9 xa9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        ArrayList arrayList = this.r;
        le5 le5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    tnb tnbVar = (tnb) view;
                    if (i == this.x) {
                        tnbVar.o(2131231846, nd6.M0(2131749207, null), false);
                        tnbVar.g(brb.v6, brb.u6);
                        return;
                    } else if (this.G == 2) {
                        tnbVar.o(2131232210, nd6.M0(2131752342, null), false);
                        tnbVar.g(brb.m6, brb.G6);
                        return;
                    } else {
                        tnbVar.o(2131232210, nd6.M0(2131748832, null), false);
                        tnbVar.g(brb.m6, brb.G6);
                        return;
                    }
                }
                return;
            }
            ue5 ue5Var = (ue5) view;
            if (this.n) {
                int size = this.d.size();
                ky9 ky9Var = this.f;
                ArrayList arrayList2 = ky9Var.e;
                ArrayList arrayList3 = ky9Var.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) ky9Var.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = de2.K((TLRPC.Chat) tLObject, false);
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
                        String str = ky9Var.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int y1 = hm.y1(K, str);
                            if (y1 != -1) {
                                int length = str.length();
                                if (y1 == 0) {
                                    length++;
                                } else {
                                    y1++;
                                }
                                spannableStringBuilder3.setSpan(new kp4(brb.q6, null), y1, length + y1, 33);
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
                ue5Var.r = true;
                ue5Var.f = "premium";
                ue5Var.a.setImageDrawable(ue5.b(ue5Var.getContext(), false));
                ue5Var.b.l(nd6.M0(2131746477, null), false);
                yoa yoaVar = ue5Var.c;
                int i3 = brb.y6;
                yoaVar.setTag(Integer.valueOf(i3));
                if (ue5Var.L) {
                    i3 = brb.fh;
                }
                asb.W(yoaVar, i3, ue5Var.N);
                yoaVar.setEmojiColor(yoaVar.getTextColor());
                yoaVar.l(nd6.M0(2131746475, null), false);
                if (le5Var.Y == null) {
                    z2 = false;
                }
                ue5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                ue5Var.s = true;
                ue5Var.f = "miniapps";
                df0 df0Var = ue5Var.a;
                ue5Var.getContext();
                df0Var.setImageDrawable(ue5.a(false));
                ue5Var.b.l(nd6.M0(2131746503, null), false);
                yoa yoaVar2 = ue5Var.c;
                int i4 = brb.y6;
                yoaVar2.setTag(Integer.valueOf(i4));
                if (ue5Var.L) {
                    i4 = brb.fh;
                }
                asb.W(yoaVar2, i4, ue5Var.N);
                yoaVar2.setEmojiColor(yoaVar2.getTextColor());
                yoaVar2.l(nd6.M0(2131746502, null), false);
                if (le5Var.Z == null) {
                    z2 = false;
                }
                ue5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            ue5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                zj6 zj6Var = le5Var.K;
                if (zj6Var != null && zj6Var.h(j) >= 0) {
                    ue5Var.c(true, false);
                    ue5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (le5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ue5Var.c(z, false);
                ue5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        h75 h75Var = (h75) view;
        if (this.n) {
            h75Var.setText(nd6.M0(2131749274, null));
        } else if (i == this.s) {
            h75Var.setText(nd6.M0(2131746465, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof ke5) {
                    h75Var.setText(((ke5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (le5Var.Y == null && le5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = nd6.M0(2131751390, null);
            }
            h75Var.a(M0, new fc5(this, (byte) 6));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View h75Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    h75Var = new tnb(context);
                } else {
                    ie5 ie5Var = new ie5(context, null, 0, null, (byte) 0);
                    ie5Var.setLayoutParams(new ja9(-1, -1));
                    ie5Var.e.setVisibility(8);
                    ie5Var.d.setText(nd6.M0(2131747922, null));
                    ie5Var.setAnimateLayoutChange(true);
                    h75Var = ie5Var;
                }
            } else {
                h75Var = new ue5(context, 1, 0, false);
            }
        } else {
            h75Var = new h75(context, null);
        }
        return new xa9(h75Var);
    }
}
