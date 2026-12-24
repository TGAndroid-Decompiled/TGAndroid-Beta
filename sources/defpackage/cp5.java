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
public final class cp5 extends co9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final ep5 M;
    public final Context c;
    public final wda f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public cp5(ep5 ep5Var, Context context) {
        TLRPC.Chat N0;
        String substring;
        String substring2;
        TLRPC.User a2;
        this.M = ep5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        j03 contactsController = ep5Var.getContactsController();
        boolean z = ep5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User a22 = ep5Var.getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (a22 != null && !a22.self && !a22.deleted) {
                this.r.add(a22);
                hashSet.add(Long.valueOf(a22.id));
            }
        }
        if (ep5Var.T || ep5Var.S || z) {
            ArrayList arrayList2 = ep5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (km3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (a2 = ep5Var.getMessagesController().a2(Long.valueOf(dialog.id))) != null && !uwc.z(a2) && !uwc.D(a2) && !uwc.v(a2) && !uwc.C(dialog.id) && !pq7.N2(a2)) {
                        this.r.add(a2);
                        hashSet.add(Long.valueOf(a2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (km3.y(dialog2.id) && (N0 = ep5Var.getMessagesController().N0(Long.valueOf(-dialog2.id))) != null && N0.migrated_to == null && (!hh2.T(N0) || N0.megagroup)) {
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
                    String a = xo5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a3 = xo5.a(tLObject2);
                    if (TextUtils.isEmpty(a3)) {
                        substring2 = "";
                    } else {
                        substring2 = a3.substring(0, 1);
                    }
                    if (substring.equals(substring2)) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a4 = xo5.a(tLObject2);
                arrayList3.add(i4, new dp5(TextUtils.isEmpty(a4) ? "" : a4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        wda wdaVar = new wda(false);
        this.f = wdaVar;
        wdaVar.a = new g75(this, (byte) 11);
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof mp5) {
            ((mp5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 0) {
            ep5 ep5Var = this.M;
            if (ep5Var.N != null) {
                View view = vp9Var.a;
                if (view instanceof mp5) {
                    Object object = ((mp5) view).getObject();
                    if ((object instanceof TLRPC.User) && ep5Var.N.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof dp5) {
                    return ((dp5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (xo6.b0 == 1) {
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
    public final void G(uo9 uo9Var, float f, int[] iArr) {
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
        wda wdaVar = this.f;
        ep5 ep5Var = this.M;
        if (!ep5Var.S && !ep5Var.T) {
            z = false;
        } else {
            z = true;
        }
        wdaVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            pv3 pv3Var = Utilities.g;
            ap5 ap5Var = new ap5(this, str, (byte) 0);
            this.h = ap5Var;
            pv3Var.c(ap5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        ep5 ep5Var = this.M;
        long j = ep5Var.L;
        long j2 = ep5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            wda wdaVar = this.f;
            int size2 = wdaVar.d.size();
            int size3 = wdaVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (ep5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ep5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ep5Var.a0) {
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
        if (ep5Var.V) {
            if (j2 != 0) {
                boolean y = hh2.y(3, ep5Var.getMessagesController().N0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat N0 = ep5Var.getMessagesController().N0(Long.valueOf(j));
                if (hh2.y(3, N0) && !hh2.t0(N0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.I) instanceof dp5)) {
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
    public final void t(vp9 vp9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList = this.r;
        ep5 ep5Var = this.M;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    c5c c5cVar = (c5c) view;
                    if (i == this.x) {
                        c5cVar.o(2131231854, xo6.M0(2131749124, null), false);
                        c5cVar.g(l8c.p6, l8c.o6);
                        return;
                    } else if (this.J == 2) {
                        c5cVar.o(2131232219, xo6.M0(2131752333, null), false);
                        c5cVar.g(l8c.g6, l8c.A6);
                        return;
                    } else {
                        c5cVar.o(2131232219, xo6.M0(2131748749, null), false);
                        c5cVar.g(l8c.g6, l8c.A6);
                        return;
                    }
                }
                return;
            }
            mp5 mp5Var = (mp5) view;
            if (this.n) {
                int size = this.d.size();
                wda wdaVar = this.f;
                ArrayList arrayList2 = wdaVar.e;
                ArrayList arrayList3 = wdaVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) wdaVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = hh2.K((TLRPC.Chat) tLObject, false);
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
                        String str = wdaVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int C1 = cn.C1(K, str);
                            if (C1 != -1) {
                                int length = str.length();
                                if (C1 == 0) {
                                    length++;
                                } else {
                                    C1++;
                                }
                                spannableStringBuilder3.setSpan(new fx4(l8c.k6, null), C1, length + C1, 33);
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
                mp5Var.r = true;
                mp5Var.f = "premium";
                mp5Var.a.setImageDrawable(mp5.b(mp5Var.getContext(), false));
                mp5Var.b.l(xo6.M0(2131746343, null), false);
                p5b p5bVar = mp5Var.c;
                int i3 = l8c.s6;
                p5bVar.setTag(Integer.valueOf(i3));
                if (mp5Var.O) {
                    i3 = l8c.Xg;
                }
                n9c.W(p5bVar, i3, mp5Var.Q);
                p5bVar.setEmojiColor(p5bVar.getTextColor());
                p5bVar.l(xo6.M0(2131746341, null), false);
                if (ep5Var.b0 == null) {
                    z2 = false;
                }
                mp5Var.c(z2, false);
                return;
            } else if (i == this.H) {
                mp5Var.s = true;
                mp5Var.f = "miniapps";
                yg0 yg0Var = mp5Var.a;
                mp5Var.getContext();
                yg0Var.setImageDrawable(mp5.a(false));
                mp5Var.b.l(xo6.M0(2131746369, null), false);
                p5b p5bVar2 = mp5Var.c;
                int i4 = l8c.s6;
                p5bVar2.setTag(Integer.valueOf(i4));
                if (mp5Var.O) {
                    i4 = l8c.Xg;
                }
                n9c.W(p5bVar2, i4, mp5Var.Q);
                p5bVar2.setEmojiColor(p5bVar2.getTextColor());
                p5bVar2.l(xo6.M0(2131746368, null), false);
                if (ep5Var.c0 == null) {
                    z2 = false;
                }
                mp5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.I);
                spannableStringBuilder = null;
            }
            mp5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                mv6 mv6Var = ep5Var.N;
                if (mv6Var != null && mv6Var.h(j) >= 0) {
                    mp5Var.c(true, false);
                    mp5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (ep5Var.d0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                mp5Var.c(z, false);
                mp5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        vh5 vh5Var = (vh5) view;
        if (this.n) {
            vh5Var.setText(xo6.M0(2131749191, null));
        } else if (i == this.s) {
            vh5Var.setText(xo6.M0(2131746331, null));
        } else {
            int i5 = i - this.I;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                if (tLObject2 instanceof dp5) {
                    vh5Var.setText(((dp5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (ep5Var.b0 == null && ep5Var.d0.i()) {
                M0 = "";
            } else {
                M0 = xo6.M0(2131751380, null);
            }
            vh5Var.a(M0, new e95(this, (byte) 9));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View vh5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    vh5Var = new c5c(context);
                } else {
                    bp5 bp5Var = new bp5(context, null, 0, null, (byte) 0);
                    bp5Var.setLayoutParams(new hp9(-1, -1));
                    bp5Var.e.setVisibility(8);
                    bp5Var.d.setText(xo6.M0(2131747789, null));
                    bp5Var.setAnimateLayoutChange(true);
                    vh5Var = bp5Var;
                }
            } else {
                vh5Var = new mp5(context, 1, 0, false);
            }
        } else {
            vh5Var = new vh5(context, null);
        }
        return new vp9(vh5Var);
    }
}
