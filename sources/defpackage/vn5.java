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
public final class vn5 extends jm9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final xn5 M;
    public final Context c;
    public final ica f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public vn5(xn5 xn5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.M = xn5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        gz2 contactsController = xn5Var.getContactsController();
        boolean z = xn5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = xn5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (xn5Var.T || xn5Var.S || z) {
            ArrayList arrayList2 = xn5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (gl3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = xn5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !muc.z(X1) && !muc.D(X1) && !muc.v(X1) && !muc.C(dialog.id) && !ep7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (gl3.y(dialog2.id) && (M0 = xn5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!dg2.T(M0) || M0.megagroup)) {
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
                    String a = qn5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = qn5.a(tLObject2);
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
                String a3 = qn5.a(tLObject2);
                arrayList3.add(i4, new wn5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        ica icaVar = new ica(false);
        this.f = icaVar;
        icaVar.a = new qa5(this, (byte) 8);
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof fo5) {
            ((fo5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 0) {
            xn5 xn5Var = this.M;
            if (xn5Var.N != null) {
                View view = co9Var.a;
                if (view instanceof fo5) {
                    Object object = ((fo5) view).getObject();
                    if ((object instanceof TLRPC.User) && xn5Var.N.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof wn5) {
                    return ((wn5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (on6.b0 == 1) {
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
    public final void G(bn9 bn9Var, float f, int[] iArr) {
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
        ica icaVar = this.f;
        xn5 xn5Var = this.M;
        if (!xn5Var.S && !xn5Var.T) {
            z = false;
        } else {
            z = true;
        }
        icaVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            iu3 iu3Var = Utilities.g;
            tn5 tn5Var = new tn5(this, str, (byte) 0);
            this.h = tn5Var;
            iu3Var.c(tn5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        xn5 xn5Var = this.M;
        long j = xn5Var.L;
        long j2 = xn5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            ica icaVar = this.f;
            int size2 = icaVar.d.size();
            int size3 = icaVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (xn5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (xn5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (xn5Var.a0) {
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
        if (xn5Var.V) {
            if (j2 != 0) {
                boolean y = dg2.y(3, xn5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = xn5Var.getMessagesController().M0(Long.valueOf(j));
                if (dg2.y(3, M0) && !dg2.t0(M0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.I) instanceof wn5)) {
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
    public final void t(co9 co9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = co9Var.f;
        View view = co9Var.a;
        ArrayList arrayList = this.r;
        xn5 xn5Var = this.M;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    b3c b3cVar = (b3c) view;
                    if (i == this.x) {
                        b3cVar.o(2131231853, on6.M0(2131749170, null), false);
                        b3cVar.g(j6c.p6, j6c.o6);
                        return;
                    } else if (this.J == 2) {
                        b3cVar.o(2131232218, on6.M0(2131752368, null), false);
                        b3cVar.g(j6c.g6, j6c.A6);
                        return;
                    } else {
                        b3cVar.o(2131232218, on6.M0(2131748795, null), false);
                        b3cVar.g(j6c.g6, j6c.A6);
                        return;
                    }
                }
                return;
            }
            fo5 fo5Var = (fo5) view;
            if (this.n) {
                int size = this.d.size();
                ica icaVar = this.f;
                ArrayList arrayList2 = icaVar.e;
                ArrayList arrayList3 = icaVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) icaVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = dg2.K((TLRPC.Chat) tLObject, false);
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
                        String str = icaVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int B1 = cm.B1(K, str);
                            if (B1 != -1) {
                                int length = str.length();
                                if (B1 == 0) {
                                    length++;
                                } else {
                                    B1++;
                                }
                                spannableStringBuilder3.setSpan(new bw4(j6c.k6, null), B1, length + B1, 33);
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
                fo5Var.r = true;
                fo5Var.f = "premium";
                fo5Var.a.setImageDrawable(fo5.b(fo5Var.getContext(), false));
                fo5Var.b.l(on6.M0(2131746388, null), false);
                t3b t3bVar = fo5Var.c;
                int i3 = j6c.s6;
                t3bVar.setTag(Integer.valueOf(i3));
                if (fo5Var.O) {
                    i3 = j6c.Xg;
                }
                m7c.W(t3bVar, i3, fo5Var.Q);
                t3bVar.setEmojiColor(t3bVar.getTextColor());
                t3bVar.l(on6.M0(2131746386, null), false);
                if (xn5Var.b0 == null) {
                    z2 = false;
                }
                fo5Var.c(z2, false);
                return;
            } else if (i == this.H) {
                fo5Var.s = true;
                fo5Var.f = "miniapps";
                xf0 xf0Var = fo5Var.a;
                fo5Var.getContext();
                xf0Var.setImageDrawable(fo5.a(false));
                fo5Var.b.l(on6.M0(2131746414, null), false);
                t3b t3bVar2 = fo5Var.c;
                int i4 = j6c.s6;
                t3bVar2.setTag(Integer.valueOf(i4));
                if (fo5Var.O) {
                    i4 = j6c.Xg;
                }
                m7c.W(t3bVar2, i4, fo5Var.Q);
                t3bVar2.setEmojiColor(t3bVar2.getTextColor());
                t3bVar2.l(on6.M0(2131746413, null), false);
                if (xn5Var.c0 == null) {
                    z2 = false;
                }
                fo5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.I);
                spannableStringBuilder = null;
            }
            fo5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                cu6 cu6Var = xn5Var.N;
                if (cu6Var != null && cu6Var.h(j) >= 0) {
                    fo5Var.c(true, false);
                    fo5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (xn5Var.d0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                fo5Var.c(z, false);
                fo5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        og5 og5Var = (og5) view;
        if (this.n) {
            og5Var.setText(on6.M0(2131749237, null));
        } else if (i == this.s) {
            og5Var.setText(on6.M0(2131746376, null));
        } else {
            int i5 = i - this.I;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                if (tLObject2 instanceof wn5) {
                    og5Var.setText(((wn5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (xn5Var.b0 == null && xn5Var.d0.i()) {
                M0 = "";
            } else {
                M0 = on6.M0(2131751416, null);
            }
            og5Var.a(M0, new ck5(this, (byte) 8));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View og5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    og5Var = new b3c(context);
                } else {
                    un5 un5Var = new un5(context, null, 0, null, (byte) 0);
                    un5Var.setLayoutParams(new on9(-1, -1));
                    un5Var.e.setVisibility(8);
                    un5Var.d.setText(on6.M0(2131747833, null));
                    un5Var.setAnimateLayoutChange(true);
                    og5Var = un5Var;
                }
            } else {
                og5Var = new fo5(context, 1, 0, false);
            }
        } else {
            og5Var = new og5(context, null);
        }
        return new co9(og5Var);
    }
}
