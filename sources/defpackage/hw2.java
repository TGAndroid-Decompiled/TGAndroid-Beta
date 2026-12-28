package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ContactsActivity;
public final class hw2 extends ff9 {
    public ArrayList H;
    public final boolean I;
    public byte J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public float Q;
    public final ContactsActivity S;
    public final Context s;
    public final int w;
    public final boolean x;
    public final xo6 y;
    public final int r = b6f.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public hw2(ContactsActivity contactsActivity, Context context, int i, boolean z, xo6 xo6Var, int i2) {
        boolean z2;
        this.S = contactsActivity;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = xo6Var;
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I = z2;
        this.K = i2 == 2;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList;
        if (this.J != 2 && !this.M) {
            int i2 = this.w;
            int i3 = this.r;
            if (i2 == 2) {
                arrayList = hx2.r(i3).n0;
            } else {
                arrayList = hx2.r(i3).l0;
            }
            int S = S(i);
            if (S == -1) {
                S = arrayList.size() - 1;
            }
            if (i2 != 0 && !this.I) {
                if (S >= 0 && S < arrayList.size()) {
                    return (String) arrayList.get(S);
                }
                return null;
            } else if (S > 0 && S <= arrayList.size()) {
                return (String) arrayList.get(S - 1);
            } else {
                return null;
            }
        }
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw2.M(int):int");
    }

    @Override
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.O;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < hx2.r(i4).e0.size()) {
            return hx2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        hx2 r = hx2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = hx2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = hx2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return gj7.w1(i4).b2(Long.valueOf(((rxb) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.J == 2) {
                if (i == 1) {
                    if (i2 < this.H.size()) {
                        return gj7.w1(i4).b2(Long.valueOf(((rxb) this.H.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return gj7.w1(i4).b2(Long.valueOf(((rxb) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < hx2.r(i4).e0.size()) {
                return hx2.r(i4).e0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw2.P(int, int):int");
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw2.R():int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        hx2.r(i3);
        hx2 r = hx2.r(i3);
        if (i2 == 2) {
            arrayList = r.n0;
        } else {
            arrayList = r.l0;
        }
        View view2 = view;
        if (view == null) {
            ?? frameLayout = new FrameLayout(this.s);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(nm.M(76.0f), nm.M(64.0f)));
            TextView textView = new TextView(frameLayout.getContext());
            frameLayout.a = textView;
            du2.t(textView, 1, 22.0f);
            cke.X(textView, aje.v6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, nqh.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(frameLayout);
            view2 = frameLayout;
        }
        o96 o96Var = (o96) view2;
        float f = this.Q;
        if (f > 0.0f) {
            o96Var.setLetterTextSize(f);
        }
        o96Var.setLetterProgress(this.P);
        if (this.J != 2 && !this.L && !this.M) {
            if (i2 != 0 && !this.I) {
                if (i < arrayList.size()) {
                    o96Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                o96Var.setLetter("");
                return view2;
            } else if (i == 0) {
                o96Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    o96Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                o96Var.setLetter("");
                return view2;
            }
        }
        o96Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, kg9 kg9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.O) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            hx2 r = hx2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = hx2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = hx2.r(i3).l0;
            }
            boolean z = this.I;
            if (i4 != 0 && !z) {
                if (this.M || i2 >= ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
                    return false;
                }
            } else if (i == 0) {
                if (z) {
                    if (i2 >= 1) {
                        return false;
                    }
                } else if (this.x) {
                    if (i2 >= 2) {
                        return false;
                    }
                } else if (i2 >= 3) {
                    return false;
                }
            } else if (!this.M) {
                if (this.J == 2) {
                    if (i == 1 && i2 >= this.H.size()) {
                        return false;
                    }
                } else {
                    int i5 = i - 1;
                    if (i5 < arrayList.size() && i2 >= ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, kg9 kg9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        int i5 = 7;
        boolean z = this.I;
        int i6 = this.r;
        boolean z2 = true;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 4) {
                        if (i4 != 7) {
                            if (i4 == 8) {
                                l06 l06Var = (l06) view;
                                int i7 = i2 - 2;
                                if (i7 >= 0 && i7 < hx2.r(i6).e0.size()) {
                                    l06Var.a((ex2) hx2.r(i6).e0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        zl5 zl5Var = (zl5) view;
                        if (this.O && i2 == 1 && i == 1) {
                            zl5Var.setText(ki6.M0(2131748793, null));
                            return;
                        } else if (this.J == 1) {
                            zl5Var.setText(ki6.M0(2131744811, null));
                            return;
                        } else {
                            zl5Var.setText(ki6.M0(2131744812, null));
                            return;
                        }
                    }
                    if (!this.N) {
                        f = 96.0f;
                    } else {
                        f = 25.0f;
                    }
                    view.setPadding(0, nm.M(f), 0, nm.M(18.0f));
                    return;
                }
                id5 id5Var = (id5) view;
                byte b = this.J;
                if (b == 0) {
                    id5Var.setText(ki6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    id5Var.setText(ki6.M0(2131744811, null));
                    return;
                } else {
                    id5Var.setText(ki6.M0(2131744812, null));
                    return;
                }
            }
            tfe tfeVar = (tfe) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = aje.Rl;
                tfeVar.g(i8, i8);
            } else {
                int i9 = aje.A6;
                tfeVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        tfeVar.r(ki6.M0(2131748793, null), "", false, 2131232743, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        tfeVar.r(ki6.M0(2131745933, null), "", false, 2131232731, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.K) {
                        tfeVar.o(2131232219, ki6.M0(2131752333, null), false);
                        return;
                    } else {
                        tfeVar.o(2131232219, ki6.M0(2131748752, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    tfeVar.r(ki6.M0(2131747907, null), "", false, 2131232742, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    tfeVar.r(ki6.M0(2131747920, null), "", false, 2131232732, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            ex2 ex2Var = (ex2) hx2.r(i6).e0.get(i2);
            String str = ex2Var.i;
            if (str != null) {
                String str2 = ex2Var.j;
                if (str2 != null) {
                    tfeVar.k(ex2Var.i + " " + ex2Var.j, false);
                    return;
                } else if (str2 == null) {
                    tfeVar.k(str, false);
                    return;
                }
            }
            tfeVar.k(ex2Var.j, false);
            return;
        }
        y5f y5fVar = (y5f) view;
        y5fVar.a0.a = false;
        if (this.J != 2 && !this.L) {
            i5 = 58;
        }
        y5fVar.b(i5, 1);
        if (this.J == 2) {
            arrayList2 = this.H;
        } else {
            int i10 = this.w;
            hx2 r = hx2.r(i6);
            if (i10 == 2) {
                hashMap = r.m0;
                arrayList = hx2.r(i6).n0;
            } else {
                hashMap = r.k0;
                arrayList = hx2.r(i6).l0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        qzc b2 = gj7.w1(i6).b2(Long.valueOf(((rxb) arrayList2.get(i2)).user_id));
        y5fVar.e(b2, null, null, false);
        if (this.y.h(b2.id) < 0) {
            z2 = false;
        }
        y5fVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.J = i;
        if (i == 2) {
            if (this.H == null || z) {
                int i2 = this.r;
                this.H = new ArrayList(hx2.r(i2).i0);
                long j = b6f.h(i2).n;
                int size = this.H.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (((rxb) this.H.get(i3)).user_id == j) {
                        this.H.remove(i3);
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            Z();
            return;
        }
        f();
    }

    public final void Z() {
        int i = this.r;
        if (this.H == null) {
            return;
        }
        try {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            Collections.sort(this.H, new kw2(gj7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.S;
        kf9 kf9Var = contactsActivity.d;
        if (kf9Var != null && kf9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.J;
            kf9 kf9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                kf9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            kf9Var2.setFastScrollVisible(z);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                if (i != 8) {
                                    if (i != 9) {
                                        view = new yka(context, (g59) null);
                                    } else {
                                        View g82Var = new g82(context, (byte) 5);
                                        g82Var.setId(9);
                                        g82Var.setTag(-33024);
                                        view = g82Var;
                                    }
                                } else {
                                    view = new l06(context, false);
                                }
                            } else {
                                view = new zl5(this.s, aje.F6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout u6aVar = new u6a(this, context, viewGroup, (byte) 10);
                            u6aVar.addView(new ix2(context), nqh.e(-1, -2, 17));
                            u6aVar.setLayoutParams(new wf9(-1, -2));
                            u6aVar.setTag(-33024);
                            view = u6aVar;
                        }
                    } else {
                        View ws3Var = new ws3(context, null);
                        float f2 = 72.0f;
                        if (ki6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = nm.M(f);
                        int M2 = nm.M(8.0f);
                        if (!ki6.a0) {
                            f2 = 28.0f;
                        }
                        ws3Var.setPadding(M, M2, nm.M(f2), nm.M(8.0f));
                        view = ws3Var;
                    }
                } else {
                    view = new id5(context, null);
                }
            } else {
                view = new tfe(context);
            }
        } else {
            y5f y5fVar = new y5f(context, 58, 1, false);
            y5fVar.setCallCellStyle(58);
            view = y5fVar;
        }
        return new kg9(view);
    }
}
