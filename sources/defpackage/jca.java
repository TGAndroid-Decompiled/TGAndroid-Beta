package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
public final class jca extends ma {
    public final ule d;
    public final Context e;
    public ch9 f;
    public ArrayList n;
    public boolean s;
    public kd5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public jca(ule uleVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = uleVar;
        fq9 fq9Var = new fq9(this, (byte) 5);
        cn7 c0 = cn7.c0(t9f.w0);
        c0.a.b(new j20(c0, fq9Var, (byte) 11));
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(bxb bxbVar) {
        Integer num;
        int i;
        dxb P0 = mk7.w1(t9f.w0).P0(bxbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(bxbVar.id))) != null) {
            return num.intValue();
        }
        return bxbVar.participants_count;
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            g(this.n.size() - 1);
        }
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            return ((ica) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            ica icaVar = (ica) arrayList.get(i);
            int i4 = ci9Var.f;
            View view = ci9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                bda bdaVar = (bda) view;
                icaVar.getClass();
                k2d k2dVar = icaVar.c;
                if (k2dVar != null) {
                    bdaVar.setUser(k2dVar);
                    String str = icaVar.g;
                    if (str != null) {
                        bdaVar.setSubtitle(str);
                        ane.W(bdaVar.e, yle.l5, this.d);
                    }
                } else {
                    g8c g8cVar = icaVar.d;
                    if (g8cVar != null) {
                        if (g8cVar instanceof p8c) {
                            bdaVar.setUser(t9f.h(t9f.w0).f());
                        } else if (g8cVar instanceof q8c) {
                            bdaVar.setUser(mk7.w1(t9f.w0).b2(Long.valueOf(g8cVar.user_id)));
                        } else if (g8cVar instanceof m8c) {
                            bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.chat_id));
                            bdaVar.h(F(O0), O0);
                        } else if (g8cVar instanceof i8c) {
                            bxb O02 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.channel_id));
                            bdaVar.h(F(O02), O02);
                        }
                    }
                }
                bdaVar.c(icaVar.j, false);
                bdaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((ica) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                bdaVar.setDivider(z);
                if (i6 < this.n.size() && ((ica) this.n.get(i6)).a == 7) {
                    bdaVar.setDivider(false);
                }
                bdaVar.setOptions(icaVar.m);
                iaf iafVar = icaVar.n;
                iaf iafVar2 = icaVar.o;
                ImageView imageView = bdaVar.J;
                ImageView imageView2 = bdaVar.H;
                if (iafVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bdaVar.y = z2;
                if (z2 && bdaVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(iafVar);
                if (iafVar2 == null) {
                    z3 = false;
                }
                bdaVar.I = z3;
                if (z3 && bdaVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(iafVar2);
                bdaVar.g(this.H, false);
            } else if (i4 == 6) {
                sca scaVar = (sca) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((ica) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                scaVar.w = icaVar.e;
                scaVar.f();
                scaVar.setDivider(z3);
                scaVar.c(icaVar.j, false);
            } else if (i4 == -1) {
                int i7 = icaVar.k;
                if (i7 < 0) {
                    i7 = (int) (nm.q.y * 0.3f);
                }
                view.setLayoutParams(new oh9(-1, i7));
            } else if (i4 == 7) {
                ((uca) view).setLetter(icaVar.f);
            } else if (i4 == 5) {
                try {
                    ((scb) view).b.getImageReceiver().u0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                kd5 kd5Var = (kd5) view;
                if (TextUtils.equals(kd5Var.getText(), icaVar.f)) {
                    String str2 = icaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    kd5Var.a(str2, icaVar.l);
                } else {
                    kd5Var.setText(oz3.q(icaVar.f, kd5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(icaVar.g)) {
                        String str3 = icaVar.g;
                        hge hgeVar = icaVar.l;
                        ck ckVar = kd5Var.b;
                        ckVar.c(str3, false, true);
                        ckVar.setOnClickListener(hgeVar);
                        ckVar.setVisibility(0);
                    }
                }
                this.w = kd5Var;
            } else if (i4 == 9) {
                pie pieVar = (pie) view;
                pieVar.g(yle.p6, yle.o6);
                pieVar.o(icaVar.i, icaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != icaVar.p) {
                    nm.F2(icaVar.p);
                    frameLayout.addView(icaVar.p, euh.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kd5Var;
        bda bdaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            bdaVar = view;
        } else if (i == 3) {
            bdaVar = new bda(this.e, this.x, this.y, this.d, this.s);
        } else {
            ule uleVar = this.d;
            if (i == 5) {
                scb scbVar = new scb(context, null, 1, uleVar);
                scbVar.d.setText(fj6.M0(2131747703, null));
                scbVar.e.setText(fj6.M0(2131745336, null));
                scbVar.a.setTranslationY(nm.M(24.0f));
                bdaVar = scbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    kd5Var = new uca(context, uleVar);
                    kd5Var.setTag(-33024);
                    if (z) {
                        kd5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    kd5Var = new sca(context, uleVar);
                    kd5Var.setTag(-33024);
                    if (z) {
                        kd5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    kd5Var = new kd5(context, uleVar);
                    kd5Var.setTag(-33024);
                    if (z) {
                        kd5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pie pieVar = new pie(context, uleVar);
                    pieVar.n = (byte) 16;
                    pieVar.y = 19;
                    bdaVar = pieVar;
                } else if (i == 10) {
                    bdaVar = new FrameLayout(context);
                } else {
                    bdaVar = new View(context);
                }
                bdaVar = kd5Var;
            }
        }
        return new ci9(bdaVar);
    }

    @Override
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof bda) {
            ((bda) view).g(this.H, false);
        }
    }
}
