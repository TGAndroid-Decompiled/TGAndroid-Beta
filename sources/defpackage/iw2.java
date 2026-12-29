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
public final class iw2 extends xg9 {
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
    public final sp6 y;
    public final int r = t9f.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public iw2(ContactsActivity contactsActivity, Context context, int i, boolean z, sp6 sp6Var, int i2) {
        boolean z2;
        this.S = contactsActivity;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = sp6Var;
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
                arrayList = jx2.r(i3).n0;
            } else {
                arrayList = jx2.r(i3).l0;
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
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw2.M(int):int");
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
        if (z && i == 1 && i2 > 1 && i2 - 2 < jx2.r(i4).e0.size()) {
            return jx2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        jx2 r = jx2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = jx2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = jx2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return mk7.w1(i4).b2(Long.valueOf(((zzb) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.J == 2) {
                if (i == 1) {
                    if (i2 < this.H.size()) {
                        return mk7.w1(i4).b2(Long.valueOf(((zzb) this.H.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return mk7.w1(i4).b2(Long.valueOf(((zzb) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < jx2.r(i4).e0.size()) {
                return jx2.r(i4).e0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw2.P(int, int):int");
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw2.R():int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        jx2.r(i3);
        jx2 r = jx2.r(i3);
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
            eu2.t(textView, 1, 22.0f);
            ane.X(textView, yle.v6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, euh.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(frameLayout);
            view2 = frameLayout;
        }
        s96 s96Var = (s96) view2;
        float f = this.Q;
        if (f > 0.0f) {
            s96Var.setLetterTextSize(f);
        }
        s96Var.setLetterProgress(this.P);
        if (this.J != 2 && !this.L && !this.M) {
            if (i2 != 0 && !this.I) {
                if (i < arrayList.size()) {
                    s96Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                s96Var.setLetter("");
                return view2;
            } else if (i == 0) {
                s96Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    s96Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                s96Var.setLetter("");
                return view2;
            }
        }
        s96Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, ci9 ci9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.O) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            jx2 r = jx2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = jx2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = jx2.r(i3).l0;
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
    public final void W(int i, int i2, ci9 ci9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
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
                                m06 m06Var = (m06) view;
                                int i7 = i2 - 2;
                                if (i7 >= 0 && i7 < jx2.r(i6).e0.size()) {
                                    m06Var.a((gx2) jx2.r(i6).e0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        bm5 bm5Var = (bm5) view;
                        if (this.O && i2 == 1 && i == 1) {
                            bm5Var.setText(fj6.M0(2131748793, null));
                            return;
                        } else if (this.J == 1) {
                            bm5Var.setText(fj6.M0(2131744778, null));
                            return;
                        } else {
                            bm5Var.setText(fj6.M0(2131744779, null));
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
                kd5 kd5Var = (kd5) view;
                byte b = this.J;
                if (b == 0) {
                    kd5Var.setText(fj6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    kd5Var.setText(fj6.M0(2131744778, null));
                    return;
                } else {
                    kd5Var.setText(fj6.M0(2131744779, null));
                    return;
                }
            }
            pie pieVar = (pie) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = yle.Rl;
                pieVar.g(i8, i8);
            } else {
                int i9 = yle.A6;
                pieVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        pieVar.r(fj6.M0(2131748793, null), "", false, 2131232743, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        pieVar.r(fj6.M0(2131745900, null), "", false, 2131232731, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.K) {
                        pieVar.o(2131232219, fj6.M0(2131752333, null), false);
                        return;
                    } else {
                        pieVar.o(2131232219, fj6.M0(2131748752, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    pieVar.r(fj6.M0(2131747874, null), "", false, 2131232742, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    pieVar.r(fj6.M0(2131747887, null), "", false, 2131232732, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            gx2 gx2Var = (gx2) jx2.r(i6).e0.get(i2);
            String str = gx2Var.i;
            if (str != null) {
                String str2 = gx2Var.j;
                if (str2 != null) {
                    pieVar.k(gx2Var.i + " " + gx2Var.j, false);
                    return;
                } else if (str2 == null) {
                    pieVar.k(str, false);
                    return;
                }
            }
            pieVar.k(gx2Var.j, false);
            return;
        }
        q9f q9fVar = (q9f) view;
        q9fVar.a0.a = false;
        if (this.J != 2 && !this.L) {
            i5 = 58;
        }
        q9fVar.b(i5, 1);
        if (this.J == 2) {
            arrayList2 = this.H;
        } else {
            int i10 = this.w;
            jx2 r = jx2.r(i6);
            if (i10 == 2) {
                hashMap = r.m0;
                arrayList = jx2.r(i6).n0;
            } else {
                hashMap = r.k0;
                arrayList = jx2.r(i6).l0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        k2d b2 = mk7.w1(i6).b2(Long.valueOf(((zzb) arrayList2.get(i2)).user_id));
        q9fVar.e(b2, null, null, false);
        if (this.y.h(b2.id) < 0) {
            z2 = false;
        }
        q9fVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.J = i;
        if (i == 2) {
            if (this.H == null || z) {
                int i2 = this.r;
                this.H = new ArrayList(jx2.r(i2).i0);
                long j = t9f.h(i2).n;
                int size = this.H.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (((zzb) this.H.get(i3)).user_id == j) {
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
            Collections.sort(this.H, new lw2(mk7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.S;
        ch9 ch9Var = contactsActivity.d;
        if (ch9Var != null && ch9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.J;
            ch9 ch9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                ch9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            ch9Var2.setFastScrollVisible(z);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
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
                                        view = new tma(context, (y69) null);
                                    } else {
                                        View h82Var = new h82(context, (byte) 5);
                                        h82Var.setId(9);
                                        h82Var.setTag(-33024);
                                        view = h82Var;
                                    }
                                } else {
                                    view = new m06(context, false);
                                }
                            } else {
                                view = new bm5(this.s, yle.F6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout p8aVar = new p8a(this, context, viewGroup, (byte) 10);
                            p8aVar.addView(new kx2(context), euh.e(-1, -2, 17));
                            p8aVar.setLayoutParams(new oh9(-1, -2));
                            p8aVar.setTag(-33024);
                            view = p8aVar;
                        }
                    } else {
                        View xs3Var = new xs3(context, null);
                        float f2 = 72.0f;
                        if (fj6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = nm.M(f);
                        int M2 = nm.M(8.0f);
                        if (!fj6.a0) {
                            f2 = 28.0f;
                        }
                        xs3Var.setPadding(M, M2, nm.M(f2), nm.M(8.0f));
                        view = xs3Var;
                    }
                } else {
                    view = new kd5(context, null);
                }
            } else {
                view = new pie(context);
            }
        } else {
            q9f q9fVar = new q9f(context, 58, 1, false);
            q9fVar.setCallCellStyle(58);
            view = q9fVar;
        }
        return new ci9(view);
    }
}
