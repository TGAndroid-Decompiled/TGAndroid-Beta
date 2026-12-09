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
public abstract class uw2 extends cf9 {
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
    public final wn6 y;
    public final int r = njc.t0;
    public float M = 1.0f;
    public final ArrayList O = new ArrayList();

    public uw2(Context context, int i, boolean z, wn6 wn6Var, int i2) {
        boolean z2;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = wn6Var;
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
                arrayList = sx2.r(i3).k0;
            } else {
                arrayList = sx2.r(i3).i0;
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
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw2.M(int):int");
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
        if (z && i == 1 && i2 > 1 && i2 - 2 < sx2.r(i4).b0.size()) {
            return sx2.r(i4).b0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        sx2 r = sx2.r(i4);
        if (i5 == 2) {
            hashMap = r.j0;
            arrayList = sx2.r(i4).k0;
        } else {
            hashMap = r.h0;
            arrayList = sx2.r(i4).i0;
        }
        if (i5 != 0 && !this.F) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return xi7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.G == 2) {
                if (i == 1) {
                    if (i2 < this.E.size()) {
                        return xi7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) this.E.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return xi7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < sx2.r(i4).b0.size()) {
                return sx2.r(i4).b0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw2.P(int, int):int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        sx2.r(i3);
        sx2 r = sx2.r(i3);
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
            lu2.s(textView, 1, 22.0f);
            lxb.X(textView, nwb.B6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, k1f.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.O.add(frameLayout);
            view2 = frameLayout;
        }
        m86 m86Var = (m86) view2;
        float f = this.N;
        if (f > 0.0f) {
            m86Var.setLetterTextSize(f);
        }
        m86Var.setLetterProgress(this.M);
        if (this.G != 2 && !this.I && !this.J) {
            if (i2 != 0 && !this.F) {
                if (i < arrayList.size()) {
                    m86Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                m86Var.setLetter("");
                return view2;
            } else if (i == 0) {
                m86Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    m86Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                m86Var.setLetter("");
                return view2;
            }
        }
        m86Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, ig9 ig9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.L) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            sx2 r = sx2.r(i3);
            if (i4 == 2) {
                hashMap = r.j0;
                arrayList = sx2.r(i3).k0;
            } else {
                hashMap = r.h0;
                arrayList = sx2.r(i3).i0;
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
    public final void W(int i, int i2, ig9 ig9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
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
                                bz5 bz5Var = (bz5) view;
                                int i7 = i2 - 2;
                                if (i7 >= 0 && i7 < sx2.r(i6).b0.size()) {
                                    bz5Var.a((px2) sx2.r(i6).b0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        zk5 zk5Var = (zk5) view;
                        if (this.L && i2 == 1 && i == 1) {
                            zk5Var.setText(kh6.M0(2131748889, null));
                            return;
                        } else if (this.G == 1) {
                            zk5Var.setText(kh6.M0(2131744948, null));
                            return;
                        } else {
                            zk5Var.setText(kh6.M0(2131744949, null));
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
                bb5 bb5Var = (bb5) view;
                byte b = this.G;
                if (b == 0) {
                    bb5Var.setText(kh6.M0(2131751738, null));
                    return;
                } else if (b == 1) {
                    bb5Var.setText(kh6.M0(2131744948, null));
                    return;
                } else {
                    bb5Var.setText(kh6.M0(2131744949, null));
                    return;
                }
            }
            gtb gtbVar = (gtb) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = nwb.Xl;
                gtbVar.g(i8, i8);
            } else {
                int i9 = nwb.G6;
                gtbVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        gtbVar.r(kh6.M0(2131748889, null), "", false, 2131232738, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        gtbVar.r(kh6.M0(2131746035, null), "", false, 2131232726, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.H) {
                        gtbVar.o(2131232214, kh6.M0(2131752367, null), false);
                        return;
                    } else {
                        gtbVar.o(2131232214, kh6.M0(2131748848, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    gtbVar.r(kh6.M0(2131748008, null), "", false, 2131232737, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    gtbVar.r(kh6.M0(2131748021, null), "", false, 2131232727, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            px2 px2Var = (px2) sx2.r(i6).b0.get(i2);
            String str = px2Var.i;
            if (str != null) {
                String str2 = px2Var.j;
                if (str2 != null) {
                    gtbVar.k(px2Var.i + " " + px2Var.j, false);
                    return;
                } else if (str2 == null) {
                    gtbVar.k(str, false);
                    return;
                }
            }
            gtbVar.k(px2Var.j, false);
            return;
        }
        kjc kjcVar = (kjc) view;
        kjcVar.U.a = false;
        if (this.G != 2 && !this.I) {
            i5 = 58;
        }
        kjcVar.b(i5, 1);
        if (this.G == 2) {
            arrayList2 = this.E;
        } else {
            int i10 = this.w;
            sx2 r = sx2.r(i6);
            if (i10 == 2) {
                hashMap = r.j0;
                arrayList = sx2.r(i6).k0;
            } else {
                hashMap = r.h0;
                arrayList = sx2.r(i6).i0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        TLRPC.User X1 = xi7.s1(i6).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
        kjcVar.d(X1, null, null, false);
        if (this.y.h(X1.id) < 0) {
            z2 = false;
        }
        kjcVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.G = i;
        if (i == 2) {
            if (this.E == null || z) {
                int i2 = this.r;
                this.E = new ArrayList(sx2.r(i2).f0);
                long j = njc.h(i2).n;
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
            Collections.sort(this.E, new tw2(xi7.s1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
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
                                        view = new ska(context, (op9) null);
                                    } else {
                                        View q82Var = new q82(context, (byte) 5);
                                        q82Var.setId(9);
                                        q82Var.setTag(-33024);
                                        view = q82Var;
                                    }
                                } else {
                                    view = new bz5(context, false);
                                }
                            } else {
                                view = new zk5(this.s, nwb.L6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout puVar = new pu(this, context, viewGroup, (byte) 9);
                            puVar.addView(new tx2(context), k1f.e(-1, -2, 17));
                            puVar.setLayoutParams(new uf9(-1, -2));
                            puVar.setTag(-33024);
                            view = puVar;
                        }
                    } else {
                        View rr3Var = new rr3(context, null);
                        float f2 = 72.0f;
                        if (kh6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = bm.M(f);
                        int M2 = bm.M(8.0f);
                        if (!kh6.a0) {
                            f2 = 28.0f;
                        }
                        rr3Var.setPadding(M, M2, bm.M(f2), bm.M(8.0f));
                        view = rr3Var;
                    }
                } else {
                    view = new bb5(context, null);
                }
            } else {
                view = new gtb(context);
            }
        } else {
            kjc kjcVar = new kjc(context, 58, 1, false);
            kjcVar.setCallCellStyle(58);
            view = kjcVar;
        }
        return new ig9(view);
    }
}
