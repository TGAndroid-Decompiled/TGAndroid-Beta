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
public final class kg5 extends za9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final mg5 M;
    public final Context c;
    public final sz9 f;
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
        iqb O0;
        String substring;
        String substring2;
        s8d b2;
        this.M = mg5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        uv2 contactsController = mg5Var.getContactsController();
        boolean z = mg5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            s8d b22 = mg5Var.getMessagesController().b2(Long.valueOf(((jub) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (mg5Var.T || mg5Var.S || z) {
            ArrayList arrayList2 = mg5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    qub qubVar = (qub) arrayList2.get(i2);
                    if (nth.D(qubVar.id) && !hashSet.contains(Long.valueOf(qubVar.id)) && (b2 = mg5Var.getMessagesController().b2(Long.valueOf(qubVar.id))) != null && !iif.z(b2) && !iif.D(b2) && !iif.v(b2) && !iif.C(qubVar.id) && !gg7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    qub qubVar2 = (qub) arrayList2.get(i3);
                    if (nth.y(qubVar2.id) && (O0 = mg5Var.getMessagesController().O0(Long.valueOf(-qubVar2.id))) != null && O0.migrated_to == null && (!gd2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new ey6((byte) 8));
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String b = ey6.b(tLObject);
                    if (TextUtils.isEmpty(b)) {
                        substring = "";
                    } else {
                        substring = b.substring(0, 1);
                    }
                    String b3 = ey6.b(tLObject2);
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
                String b4 = ey6.b(tLObject2);
                arrayList3.add(i4, new lg5(TextUtils.isEmpty(b4) ? "" : b4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        sz9 sz9Var = new sz9(false);
        this.f = sz9Var;
        sz9Var.a = new dz4(this, (byte) 12);
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof tg5) {
            ((tg5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f != 0) {
            mg5 mg5Var = this.M;
            if (mg5Var.N != null) {
                View view = rc9Var.a;
                if (view instanceof tg5) {
                    Object object = ((tg5) view).getObject();
                    if ((object instanceof s8d) && mg5Var.N.h(((s8d) object).id) >= 0) {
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
                if (tLObject instanceof lg5) {
                    return ((lg5) tLObject).b;
                }
                if (tLObject instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject;
                    str = s8dVar.first_name;
                    str2 = s8dVar.last_name;
                } else {
                    str = ((iqb) tLObject).title;
                    str2 = "";
                }
                if (rf6.b0 == 1) {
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
    public final void G(rb9 rb9Var, float f, int[] iArr) {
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
        sz9 sz9Var = this.f;
        mg5 mg5Var = this.M;
        if (!mg5Var.S && !mg5Var.T) {
            z = false;
        } else {
            z = true;
        }
        sz9Var.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            tq3 tq3Var = Utilities.g;
            ig5 ig5Var = new ig5(this, str, (byte) 0);
            this.h = ig5Var;
            tq3Var.c(ig5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        mg5 mg5Var = this.M;
        long j = mg5Var.L;
        long j2 = mg5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            sz9 sz9Var = this.f;
            int size2 = sz9Var.d.size();
            int size3 = sz9Var.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (mg5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (mg5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (mg5Var.a0) {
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
        if (mg5Var.V) {
            if (j2 != 0) {
                boolean y = gd2.y(3, mg5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                iqb O0 = mg5Var.getMessagesController().O0(Long.valueOf(j));
                if (gd2.y(3, O0) && !gd2.t0(O0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.I) instanceof lg5)) {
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
        this.M.D0();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        ArrayList arrayList = this.r;
        mg5 mg5Var = this.M;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    rre rreVar = (rre) view;
                    if (i == this.x) {
                        rreVar.o(2131231854, rf6.M0(2131749127, null), false);
                        rreVar.g(ave.p6, ave.o6);
                        return;
                    } else if (this.J == 2) {
                        rreVar.o(2131232219, rf6.M0(2131752333, null), false);
                        rreVar.g(ave.g6, ave.A6);
                        return;
                    } else {
                        rreVar.o(2131232219, rf6.M0(2131748752, null), false);
                        rreVar.g(ave.g6, ave.A6);
                        return;
                    }
                }
                return;
            }
            tg5 tg5Var = (tg5) view;
            if (this.n) {
                int size = this.d.size();
                sz9 sz9Var = this.f;
                ArrayList arrayList2 = sz9Var.e;
                ArrayList arrayList3 = sz9Var.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) sz9Var.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof s8d) {
                        K = ((s8d) tLObject).username;
                    } else if (tLObject instanceof iqb) {
                        K = gd2.K(false, (iqb) tLObject);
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
                        String str = sz9Var.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int C1 = pm.C1(K, str);
                            if (C1 != -1) {
                                int length = str.length();
                                if (C1 == 0) {
                                    length++;
                                } else {
                                    C1++;
                                }
                                spannableStringBuilder3.setSpan(new nq4(ave.k6, null), C1, length + C1, 33);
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
                tg5Var.r = true;
                tg5Var.f = "premium";
                tg5Var.a.setImageDrawable(tg5.b(tg5Var.getContext(), false));
                tg5Var.b.l(rf6.M0(2131746313, null), false);
                kpa kpaVar = tg5Var.c;
                int i3 = ave.s6;
                kpaVar.setTag(Integer.valueOf(i3));
                if (tg5Var.O) {
                    i3 = ave.Xg;
                }
                bwe.W(kpaVar, i3, tg5Var.Q);
                kpaVar.setEmojiColor(kpaVar.getTextColor());
                kpaVar.l(rf6.M0(2131746311, null), false);
                if (mg5Var.b0 == null) {
                    z2 = false;
                }
                tg5Var.c(z2, false);
                return;
            } else if (i == this.H) {
                tg5Var.s = true;
                tg5Var.f = "miniapps";
                wf0 wf0Var = tg5Var.a;
                tg5Var.getContext();
                wf0Var.setImageDrawable(tg5.a(false));
                tg5Var.b.l(rf6.M0(2131746339, null), false);
                kpa kpaVar2 = tg5Var.c;
                int i4 = ave.s6;
                kpaVar2.setTag(Integer.valueOf(i4));
                if (tg5Var.O) {
                    i4 = ave.Xg;
                }
                bwe.W(kpaVar2, i4, tg5Var.Q);
                kpaVar2.setEmojiColor(kpaVar2.getTextColor());
                kpaVar2.l(rf6.M0(2131746338, null), false);
                if (mg5Var.c0 == null) {
                    z2 = false;
                }
                tg5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.I);
                spannableStringBuilder = null;
            }
            tg5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof s8d) {
                j = ((s8d) tLObject).id;
            } else if (tLObject instanceof iqb) {
                j = -((iqb) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                bm6 bm6Var = mg5Var.N;
                if (bm6Var != null && bm6Var.h(j) >= 0) {
                    tg5Var.c(true, false);
                    tg5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (mg5Var.d0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                tg5Var.c(z, false);
                tg5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        qa5 qa5Var = (qa5) view;
        if (this.n) {
            qa5Var.setText(rf6.M0(2131749194, null));
        } else if (i == this.s) {
            qa5Var.setText(rf6.M0(2131746301, null));
        } else {
            int i5 = i - this.I;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                if (tLObject2 instanceof lg5) {
                    qa5Var.setText(((lg5) tLObject2).b.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (mg5Var.b0 == null && mg5Var.d0.i()) {
                M0 = "";
            } else {
                M0 = rf6.M0(2131751380, null);
            }
            qa5Var.a(M0, new c15(this, (byte) 10));
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View qa5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    qa5Var = new rre(context);
                } else {
                    jg5 jg5Var = new jg5(context, null, 0, null, (byte) 0);
                    jg5Var.setLayoutParams(new dc9(-1, -1));
                    jg5Var.e.setVisibility(8);
                    jg5Var.d.setText(rf6.M0(2131747759, null));
                    jg5Var.setAnimateLayoutChange(true);
                    qa5Var = jg5Var;
                }
            } else {
                qa5Var = new tg5(context, 1, 0, false);
            }
        } else {
            qa5Var = new qa5(context, null);
        }
        return new rc9(qa5Var);
    }
}
