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
import org.telegram.tgnet.TLRPC;
public abstract class jy2 extends wm9 {
    public ArrayList H;
    public final boolean I;
    public byte J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public float Q;
    public final Context s;
    public final int w;
    public final boolean x;
    public final cu6 y;
    public final int r = ztc.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public jy2(Context context, int i, boolean z, cu6 cu6Var, int i2) {
        boolean z2;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = cu6Var;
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
                arrayList = gz2.r(i3).n0;
            } else {
                arrayList = gz2.r(i3).l0;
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
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy2.M(int):int");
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
        if (z && i == 1 && i2 > 1 && i2 - 2 < gz2.r(i4).e0.size()) {
            return gz2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        gz2 r = gz2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = gz2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = gz2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.J == 2) {
                if (i == 1) {
                    if (i2 < this.H.size()) {
                        return ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) this.H.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < gz2.r(i4).e0.size()) {
                return gz2.r(i4).e0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy2.P(int, int):int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        gz2.r(i3);
        gz2 r = gz2.r(i3);
        if (i2 == 2) {
            arrayList = r.n0;
        } else {
            arrayList = r.l0;
        }
        View view2 = view;
        if (view == null) {
            ?? frameLayout = new FrameLayout(this.s);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(cm.M(76.0f), cm.M(64.0f)));
            TextView textView = new TextView(frameLayout.getContext());
            frameLayout.a = textView;
            xv2.t(textView, 1, 22.0f);
            m7c.X(textView, j6c.v6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, zdf.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(frameLayout);
            view2 = frameLayout;
        }
        pe6 pe6Var = (pe6) view2;
        float f = this.Q;
        if (f > 0.0f) {
            pe6Var.setLetterTextSize(f);
        }
        pe6Var.setLetterProgress(this.P);
        if (this.J != 2 && !this.L && !this.M) {
            if (i2 != 0 && !this.I) {
                if (i < arrayList.size()) {
                    pe6Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                pe6Var.setLetter("");
                return view2;
            } else if (i == 0) {
                pe6Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    pe6Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                pe6Var.setLetter("");
                return view2;
            }
        }
        pe6Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, co9 co9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.O) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            gz2 r = gz2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = gz2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = gz2.r(i3).l0;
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
    public final void W(int i, int i2, co9 co9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = co9Var.f;
        View view = co9Var.a;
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
                                d56 d56Var = (d56) view;
                                int i7 = i2 - 2;
                                if (i7 >= 0 && i7 < gz2.r(i6).e0.size()) {
                                    d56Var.a((dz2) gz2.r(i6).e0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        qq5 qq5Var = (qq5) view;
                        if (this.O && i2 == 1 && i == 1) {
                            qq5Var.setText(on6.M0(2131748836, null));
                            return;
                        } else if (this.J == 1) {
                            qq5Var.setText(on6.M0(2131744882, null));
                            return;
                        } else {
                            qq5Var.setText(on6.M0(2131744883, null));
                            return;
                        }
                    }
                    if (!this.N) {
                        f = 96.0f;
                    } else {
                        f = 25.0f;
                    }
                    view.setPadding(0, cm.M(f), 0, cm.M(18.0f));
                    return;
                }
                og5 og5Var = (og5) view;
                byte b = this.J;
                if (b == 0) {
                    og5Var.setText(on6.M0(2131751739, null));
                    return;
                } else if (b == 1) {
                    og5Var.setText(on6.M0(2131744882, null));
                    return;
                } else {
                    og5Var.setText(on6.M0(2131744883, null));
                    return;
                }
            }
            b3c b3cVar = (b3c) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = j6c.Rl;
                b3cVar.g(i8, i8);
            } else {
                int i9 = j6c.A6;
                b3cVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        b3cVar.r(on6.M0(2131748836, null), "", false, 2131232742, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        b3cVar.r(on6.M0(2131745975, null), "", false, 2131232730, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.K) {
                        b3cVar.o(2131232218, on6.M0(2131752368, null), false);
                        return;
                    } else {
                        b3cVar.o(2131232218, on6.M0(2131748795, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    b3cVar.r(on6.M0(2131747948, null), "", false, 2131232741, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    b3cVar.r(on6.M0(2131747961, null), "", false, 2131232731, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            dz2 dz2Var = (dz2) gz2.r(i6).e0.get(i2);
            String str = dz2Var.i;
            if (str != null) {
                String str2 = dz2Var.j;
                if (str2 != null) {
                    b3cVar.k(dz2Var.i + " " + dz2Var.j, false);
                    return;
                } else if (str2 == null) {
                    b3cVar.k(str, false);
                    return;
                }
            }
            b3cVar.k(dz2Var.j, false);
            return;
        }
        wtc wtcVar = (wtc) view;
        wtcVar.a0.a = false;
        if (this.J != 2 && !this.L) {
            i5 = 58;
        }
        wtcVar.b(i5, 1);
        if (this.J == 2) {
            arrayList2 = this.H;
        } else {
            int i10 = this.w;
            gz2 r = gz2.r(i6);
            if (i10 == 2) {
                hashMap = r.m0;
                arrayList = gz2.r(i6).n0;
            } else {
                hashMap = r.k0;
                arrayList = gz2.r(i6).l0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        TLRPC.User X1 = ep7.s1(i6).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
        wtcVar.d(X1, null, null, false);
        if (this.y.h(X1.id) < 0) {
            z2 = false;
        }
        wtcVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.J = i;
        if (i == 2) {
            if (this.H == null || z) {
                int i2 = this.r;
                this.H = new ArrayList(gz2.r(i2).i0);
                long j = ztc.h(i2).n;
                int size = this.H.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (((TLRPC.TL_contact) this.H.get(i3)).user_id == j) {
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
            Collections.sort(this.H, new iy2(ep7.s1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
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
                                        view = new aua(context, (le9) null);
                                    } else {
                                        View q92Var = new q92(context, (byte) 5);
                                        q92Var.setId(9);
                                        q92Var.setTag(-33024);
                                        view = q92Var;
                                    }
                                } else {
                                    view = new d56(context, false);
                                }
                            } else {
                                view = new qq5(this.s, j6c.F6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout gfaVar = new gfa(this, context, viewGroup, (byte) 10);
                            gfaVar.addView(new hz2(context), zdf.e(-1, -2, 17));
                            gfaVar.setLayoutParams(new on9(-1, -2));
                            gfaVar.setTag(-33024);
                            view = gfaVar;
                        }
                    } else {
                        View wu3Var = new wu3(context, null);
                        float f2 = 72.0f;
                        if (on6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = cm.M(f);
                        int M2 = cm.M(8.0f);
                        if (!on6.a0) {
                            f2 = 28.0f;
                        }
                        wu3Var.setPadding(M, M2, cm.M(f2), cm.M(8.0f));
                        view = wu3Var;
                    }
                } else {
                    view = new og5(context, null);
                }
            } else {
                view = new b3c(context);
            }
        } else {
            wtc wtcVar = new wtc(context, 58, 1, false);
            wtcVar.setCallCellStyle(58);
            view = wtcVar;
        }
        return new co9(view);
    }
}
