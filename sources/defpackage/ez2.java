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
public abstract class ez2 extends jo9 {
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
    public final fv6 y;
    public final int r = mfe.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public ez2(Context context, int i, boolean z, fv6 fv6Var, int i2) {
        boolean z2;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = fv6Var;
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
                arrayList = b03.r(i3).n0;
            } else {
                arrayList = b03.r(i3).l0;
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
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez2.M(int):int");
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
        if (z && i == 1 && i2 > 1 && i2 - 2 < b03.r(i4).e0.size()) {
            return b03.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        b03 r = b03.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = b03.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = b03.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return kq7.w1(i4).b2(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.J == 2) {
                if (i == 1) {
                    if (i2 < this.H.size()) {
                        return kq7.w1(i4).b2(Long.valueOf(((TLRPC.TL_contact) this.H.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return kq7.w1(i4).b2(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < b03.r(i4).e0.size()) {
                return b03.r(i4).e0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez2.P(int, int):int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        b03.r(i3);
        b03 r = b03.r(i3);
        if (i2 == 2) {
            arrayList = r.n0;
        } else {
            arrayList = r.l0;
        }
        View view2 = view;
        if (view == null) {
            ?? frameLayout = new FrameLayout(this.s);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(an.M(76.0f), an.M(64.0f)));
            TextView textView = new TextView(frameLayout.getContext());
            frameLayout.a = textView;
            sw2.t(textView, 1, 22.0f);
            qsd.X(textView, ord.v6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, tzg.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(frameLayout);
            view2 = frameLayout;
        }
        qf6 qf6Var = (qf6) view2;
        float f = this.Q;
        if (f > 0.0f) {
            qf6Var.setLetterTextSize(f);
        }
        qf6Var.setLetterProgress(this.P);
        if (this.J != 2 && !this.L && !this.M) {
            if (i2 != 0 && !this.I) {
                if (i < arrayList.size()) {
                    qf6Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                qf6Var.setLetter("");
                return view2;
            } else if (i == 0) {
                qf6Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    qf6Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                qf6Var.setLetter("");
                return view2;
            }
        }
        qf6Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, pp9 pp9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.O) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            b03 r = b03.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = b03.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = b03.r(i3).l0;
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
    public final void W(int i, int i2, pp9 pp9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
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
                                d66 d66Var = (d66) view;
                                int i7 = i2 - 2;
                                if (i7 >= 0 && i7 < b03.r(i6).e0.size()) {
                                    d66Var.a((yz2) b03.r(i6).e0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        or5 or5Var = (or5) view;
                        if (this.O && i2 == 1 && i == 1) {
                            or5Var.setText(qo6.M0(2131748793, null));
                            return;
                        } else if (this.J == 1) {
                            or5Var.setText(qo6.M0(2131744811, null));
                            return;
                        } else {
                            or5Var.setText(qo6.M0(2131744812, null));
                            return;
                        }
                    }
                    if (!this.N) {
                        f = 96.0f;
                    } else {
                        f = 25.0f;
                    }
                    view.setPadding(0, an.M(f), 0, an.M(18.0f));
                    return;
                }
                mh5 mh5Var = (mh5) view;
                byte b = this.J;
                if (b == 0) {
                    mh5Var.setText(qo6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    mh5Var.setText(qo6.M0(2131744811, null));
                    return;
                } else {
                    mh5Var.setText(qo6.M0(2131744812, null));
                    return;
                }
            }
            hod hodVar = (hod) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = ord.Rl;
                hodVar.g(i8, i8);
            } else {
                int i9 = ord.A6;
                hodVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        hodVar.r(qo6.M0(2131748793, null), "", false, 2131232743, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        hodVar.r(qo6.M0(2131745933, null), "", false, 2131232731, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.K) {
                        hodVar.o(2131232219, qo6.M0(2131752333, null), false);
                        return;
                    } else {
                        hodVar.o(2131232219, qo6.M0(2131748752, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    hodVar.r(qo6.M0(2131747907, null), "", false, 2131232742, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    hodVar.r(qo6.M0(2131747920, null), "", false, 2131232732, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            yz2 yz2Var = (yz2) b03.r(i6).e0.get(i2);
            String str = yz2Var.i;
            if (str != null) {
                String str2 = yz2Var.j;
                if (str2 != null) {
                    hodVar.k(yz2Var.i + " " + yz2Var.j, false);
                    return;
                } else if (str2 == null) {
                    hodVar.k(str, false);
                    return;
                }
            }
            hodVar.k(yz2Var.j, false);
            return;
        }
        jfe jfeVar = (jfe) view;
        jfeVar.a0.a = false;
        if (this.J != 2 && !this.L) {
            i5 = 58;
        }
        jfeVar.b(i5, 1);
        if (this.J == 2) {
            arrayList2 = this.H;
        } else {
            int i10 = this.w;
            b03 r = b03.r(i6);
            if (i10 == 2) {
                hashMap = r.m0;
                arrayList = b03.r(i6).n0;
            } else {
                hashMap = r.k0;
                arrayList = b03.r(i6).l0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        TLRPC.User b2 = kq7.w1(i6).b2(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
        jfeVar.d(b2, null, null, false);
        if (this.y.h(b2.id) < 0) {
            z2 = false;
        }
        jfeVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.J = i;
        if (i == 2) {
            if (this.H == null || z) {
                int i2 = this.r;
                this.H = new ArrayList(b03.r(i2).i0);
                long j = mfe.h(i2).n;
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
            Collections.sort(this.H, new dz2(kq7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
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
                                        view = new iva(context, (de9) null);
                                    } else {
                                        View ga2Var = new ga2(context, (byte) 5);
                                        ga2Var.setId(9);
                                        ga2Var.setTag(-33024);
                                        view = ga2Var;
                                    }
                                } else {
                                    view = new d66(context, false);
                                }
                            } else {
                                view = new or5(this.s, ord.F6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout pgaVar = new pga(this, context, viewGroup, (byte) 10);
                            pgaVar.addView(new c03(context), tzg.e(-1, -2, 17));
                            pgaVar.setLayoutParams(new bp9(-1, -2));
                            pgaVar.setTag(-33024);
                            view = pgaVar;
                        }
                    } else {
                        View xv3Var = new xv3(context, null);
                        float f2 = 72.0f;
                        if (qo6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = an.M(f);
                        int M2 = an.M(8.0f);
                        if (!qo6.a0) {
                            f2 = 28.0f;
                        }
                        xv3Var.setPadding(M, M2, an.M(f2), an.M(8.0f));
                        view = xv3Var;
                    }
                } else {
                    view = new mh5(context, null);
                }
            } else {
                view = new hod(context);
            }
        } else {
            jfe jfeVar = new jfe(context, 58, 1, false);
            jfeVar.setCallCellStyle(58);
            view = jfeVar;
        }
        return new pp9(view);
    }
}
