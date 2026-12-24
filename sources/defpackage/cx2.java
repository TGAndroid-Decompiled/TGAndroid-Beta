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
public abstract class cx2 extends wh9 {
    public ArrayList E;
    public final boolean F;
    public byte G;
    public final boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float N;
    public final Context s;
    public final int w;
    public final boolean x;
    public final kp6 y;
    public final int r = znc.t0;
    public float M = 1.0f;
    public final ArrayList O = new ArrayList();

    public cx2(Context context, int i, boolean z, kp6 kp6Var, int i2) {
        boolean z2;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = kp6Var;
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.F = z2;
        this.H = i2 == 2;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList;
        if (this.G != 2 && !this.J) {
            int i2 = this.w;
            int i3 = this.r;
            if (i2 == 2) {
                arrayList = yx2.r(i3).k0;
            } else {
                arrayList = yx2.r(i3).i0;
            }
            int S = S(i);
            if (S == -1) {
                S = arrayList.size() - 1;
            }
            if (i2 != 0 && !this.F) {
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
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx2.M(int):int");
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
        boolean z = this.L;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < yx2.r(i4).b0.size()) {
            return yx2.r(i4).b0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        yx2 r = yx2.r(i4);
        if (i5 == 2) {
            hashMap = r.j0;
            arrayList = yx2.r(i4).k0;
        } else {
            hashMap = r.h0;
            arrayList = yx2.r(i4).i0;
        }
        if (i5 != 0 && !this.F) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return pk7.u1(i4).Z1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.G == 2) {
                if (i == 1) {
                    if (i2 < this.E.size()) {
                        return pk7.u1(i4).Z1(Long.valueOf(((TLRPC.TL_contact) this.E.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return pk7.u1(i4).Z1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < yx2.r(i4).b0.size()) {
                return yx2.r(i4).b0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx2.P(int, int):int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        yx2.r(i3);
        yx2 r = yx2.r(i3);
        if (i2 == 2) {
            arrayList = r.k0;
        } else {
            arrayList = r.i0;
        }
        View view2 = view;
        if (view == null) {
            ?? frameLayout = new FrameLayout(this.s);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(bm.M(76.0f), bm.M(64.0f)));
            TextView textView = new TextView(frameLayout.getContext());
            frameLayout.a = textView;
            xu2.r(textView, 1, 22.0f);
            r1c.X(textView, p0c.v6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, o6f.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.O.add(frameLayout);
            view2 = frameLayout;
        }
        x96 x96Var = (x96) view2;
        float f = this.N;
        if (f > 0.0f) {
            x96Var.setLetterTextSize(f);
        }
        x96Var.setLetterProgress(this.M);
        if (this.G != 2 && !this.I && !this.J) {
            if (i2 != 0 && !this.F) {
                if (i < arrayList.size()) {
                    x96Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                x96Var.setLetter("");
                return view2;
            } else if (i == 0) {
                x96Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    x96Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                x96Var.setLetter("");
                return view2;
            }
        }
        x96Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, cj9 cj9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.L) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            yx2 r = yx2.r(i3);
            if (i4 == 2) {
                hashMap = r.j0;
                arrayList = yx2.r(i3).k0;
            } else {
                hashMap = r.h0;
                arrayList = yx2.r(i3).i0;
            }
            boolean z = this.F;
            if (i4 != 0 && !z) {
                if (this.J || i2 >= ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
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
            } else if (!this.J) {
                if (this.G == 2) {
                    if (i == 1 && i2 >= this.E.size()) {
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
    public final void W(int i, int i2, cj9 cj9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        int i5 = 7;
        boolean z = this.F;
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
                                if (i7 >= 0 && i7 < yx2.r(i6).b0.size()) {
                                    l06Var.a((vx2) yx2.r(i6).b0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        jm5 jm5Var = (jm5) view;
                        if (this.L && i2 == 1 && i == 1) {
                            jm5Var.setText(wi6.M0(2131748823, null));
                            return;
                        } else if (this.G == 1) {
                            jm5Var.setText(wi6.M0(2131744839, null));
                            return;
                        } else {
                            jm5Var.setText(wi6.M0(2131744840, null));
                            return;
                        }
                    }
                    if (!this.K) {
                        f = 96.0f;
                    } else {
                        f = 25.0f;
                    }
                    view.setPadding(0, bm.M(f), 0, bm.M(18.0f));
                    return;
                }
                ec5 ec5Var = (ec5) view;
                byte b = this.G;
                if (b == 0) {
                    ec5Var.setText(wi6.M0(2131751736, null));
                    return;
                } else if (b == 1) {
                    ec5Var.setText(wi6.M0(2131744839, null));
                    return;
                } else {
                    ec5Var.setText(wi6.M0(2131744840, null));
                    return;
                }
            }
            gxb gxbVar = (gxb) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = p0c.Rl;
                gxbVar.g(i8, i8);
            } else {
                int i9 = p0c.A6;
                gxbVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        gxbVar.r(wi6.M0(2131748823, null), "", false, 2131232742, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        gxbVar.r(wi6.M0(2131745961, null), "", false, 2131232730, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.H) {
                        gxbVar.o(2131232218, wi6.M0(2131752365, null), false);
                        return;
                    } else {
                        gxbVar.o(2131232218, wi6.M0(2131748782, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    gxbVar.r(wi6.M0(2131747935, null), "", false, 2131232741, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    gxbVar.r(wi6.M0(2131747948, null), "", false, 2131232731, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            vx2 vx2Var = (vx2) yx2.r(i6).b0.get(i2);
            String str = vx2Var.i;
            if (str != null) {
                String str2 = vx2Var.j;
                if (str2 != null) {
                    gxbVar.k(vx2Var.i + " " + vx2Var.j, false);
                    return;
                } else if (str2 == null) {
                    gxbVar.k(str, false);
                    return;
                }
            }
            gxbVar.k(vx2Var.j, false);
            return;
        }
        wnc wncVar = (wnc) view;
        wncVar.U.a = false;
        if (this.G != 2 && !this.I) {
            i5 = 58;
        }
        wncVar.b(i5, 1);
        if (this.G == 2) {
            arrayList2 = this.E;
        } else {
            int i10 = this.w;
            yx2 r = yx2.r(i6);
            if (i10 == 2) {
                hashMap = r.j0;
                arrayList = yx2.r(i6).k0;
            } else {
                hashMap = r.h0;
                arrayList = yx2.r(i6).i0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        TLRPC.User Z1 = pk7.u1(i6).Z1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
        wncVar.d(Z1, null, null, false);
        if (this.y.h(Z1.id) < 0) {
            z2 = false;
        }
        wncVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.G = i;
        if (i == 2) {
            if (this.E == null || z) {
                int i2 = this.r;
                this.E = new ArrayList(yx2.r(i2).f0);
                long j = znc.h(i2).n;
                int size = this.E.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (((TLRPC.TL_contact) this.E.get(i3)).user_id == j) {
                        this.E.remove(i3);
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
        if (this.E == null) {
            return;
        }
        try {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            Collections.sort(this.E, new bx2(pk7.u1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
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
                                        view = new aoa(context, (nu9) null);
                                    } else {
                                        View i82Var = new i82(context, (byte) 5);
                                        i82Var.setId(9);
                                        i82Var.setTag(-33024);
                                        view = i82Var;
                                    }
                                } else {
                                    view = new l06(context, false);
                                }
                            } else {
                                view = new jm5(this.s, p0c.F6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout k9aVar = new k9a(this, context, viewGroup, (byte) 10);
                            k9aVar.addView(new zx2(context), o6f.e(-1, -2, 17));
                            k9aVar.setLayoutParams(new oi9(-1, -2));
                            k9aVar.setTag(-33024);
                            view = k9aVar;
                        }
                    } else {
                        View ks3Var = new ks3(context, null);
                        float f2 = 72.0f;
                        if (wi6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = bm.M(f);
                        int M2 = bm.M(8.0f);
                        if (!wi6.a0) {
                            f2 = 28.0f;
                        }
                        ks3Var.setPadding(M, M2, bm.M(f2), bm.M(8.0f));
                        view = ks3Var;
                    }
                } else {
                    view = new ec5(context, null);
                }
            } else {
                view = new gxb(context);
            }
        } else {
            wnc wncVar = new wnc(context, 58, 1, false);
            wncVar.setCallCellStyle(58);
            view = wncVar;
        }
        return new cj9(view);
    }
}
