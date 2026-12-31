package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
public final class j6a extends oa {
    public final wue d;
    public final Context e;
    public rb9 f;
    public ArrayList n;
    public boolean s;
    public qa5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public j6a(wue wueVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = wueVar;
        pk9 pk9Var = new pk9(this, (byte) 5);
        wi7 c0 = wi7.c0(zhf.w0);
        c0.a.b(new e20(c0, pk9Var, (byte) 11));
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(iqb iqbVar) {
        Integer num;
        int i;
        lqb P0 = gg7.w1(zhf.w0).P0(iqbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(iqbVar.id))) != null) {
            return num.intValue();
        }
        return iqbVar.participants_count;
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
            return ((i6a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            i6a i6aVar = (i6a) arrayList.get(i);
            int i4 = rc9Var.f;
            View view = rc9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                b7a b7aVar = (b7a) view;
                i6aVar.getClass();
                s8d s8dVar = i6aVar.c;
                if (s8dVar != null) {
                    b7aVar.setUser(s8dVar);
                    String str = i6aVar.g;
                    if (str != null) {
                        b7aVar.setSubtitle(str);
                        bwe.W(b7aVar.e, ave.l5, this.d);
                    }
                } else {
                    h4c h4cVar = i6aVar.d;
                    if (h4cVar != null) {
                        if (h4cVar instanceof q4c) {
                            b7aVar.setUser(zhf.h(zhf.w0).f());
                        } else if (h4cVar instanceof r4c) {
                            b7aVar.setUser(gg7.w1(zhf.w0).b2(Long.valueOf(h4cVar.user_id)));
                        } else if (h4cVar instanceof n4c) {
                            iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(h4cVar.chat_id));
                            b7aVar.h(F(O0), O0);
                        } else if (h4cVar instanceof j4c) {
                            iqb O02 = gg7.w1(zhf.w0).O0(Long.valueOf(h4cVar.channel_id));
                            b7aVar.h(F(O02), O02);
                        }
                    }
                }
                b7aVar.c(i6aVar.j, false);
                b7aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((i6a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                b7aVar.setDivider(z);
                if (i6 < this.n.size() && ((i6a) this.n.get(i6)).a == 7) {
                    b7aVar.setDivider(false);
                }
                b7aVar.setOptions(i6aVar.m);
                lif lifVar = i6aVar.n;
                lif lifVar2 = i6aVar.o;
                ImageView imageView = b7aVar.J;
                ImageView imageView2 = b7aVar.H;
                if (lifVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b7aVar.y = z2;
                if (z2 && b7aVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(lifVar);
                if (lifVar2 == null) {
                    z3 = false;
                }
                b7aVar.I = z3;
                if (z3 && b7aVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(lifVar2);
                b7aVar.g(this.H, false);
            } else if (i4 == 6) {
                s6a s6aVar = (s6a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((i6a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                s6aVar.w = i6aVar.e;
                s6aVar.f();
                s6aVar.setDivider(z3);
                s6aVar.c(i6aVar.j, false);
            } else if (i4 == -1) {
                int i7 = i6aVar.k;
                if (i7 < 0) {
                    i7 = (int) (pm.q.y * 0.3f);
                }
                view.setLayoutParams(new dc9(-1, i7));
            } else if (i4 == 7) {
                ((u6a) view).setLetter(i6aVar.f);
            } else if (i4 == 5) {
                try {
                    ((r5b) view).b.getImageReceiver().u0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                qa5 qa5Var = (qa5) view;
                if (TextUtils.equals(qa5Var.getText(), i6aVar.f)) {
                    String str2 = i6aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    qa5Var.a(str2, i6aVar.l);
                } else {
                    qa5Var.setText(wx3.q(i6aVar.f, qa5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(i6aVar.g)) {
                        String str3 = i6aVar.g;
                        kpe kpeVar = i6aVar.l;
                        ek ekVar = qa5Var.b;
                        ekVar.c(str3, false, true);
                        ekVar.setOnClickListener(kpeVar);
                        ekVar.setVisibility(0);
                    }
                }
                this.w = qa5Var;
            } else if (i4 == 9) {
                rre rreVar = (rre) view;
                rreVar.g(ave.p6, ave.o6);
                rreVar.o(i6aVar.i, i6aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != i6aVar.p) {
                    pm.F2(i6aVar.p);
                    frameLayout.addView(i6aVar.p, g2i.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View qa5Var;
        b7a b7aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            b7aVar = view;
        } else if (i == 3) {
            b7aVar = new b7a(this.e, this.x, this.y, this.d, this.s);
        } else {
            wue wueVar = this.d;
            if (i == 5) {
                r5b r5bVar = new r5b(context, null, 1, wueVar);
                r5bVar.d.setText(rf6.M0(2131747703, null));
                r5bVar.e.setText(rf6.M0(2131745336, null));
                r5bVar.a.setTranslationY(pm.M(24.0f));
                b7aVar = r5bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    qa5Var = new u6a(context, wueVar);
                    qa5Var.setTag(-33024);
                    if (z) {
                        qa5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    qa5Var = new s6a(context, wueVar);
                    qa5Var.setTag(-33024);
                    if (z) {
                        qa5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    qa5Var = new qa5(context, wueVar);
                    qa5Var.setTag(-33024);
                    if (z) {
                        qa5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    rre rreVar = new rre(context, wueVar);
                    rreVar.n = (byte) 16;
                    rreVar.y = 19;
                    b7aVar = rreVar;
                } else if (i == 10) {
                    b7aVar = new FrameLayout(context);
                } else {
                    b7aVar = new View(context);
                }
                b7aVar = qa5Var;
            }
        }
        return new rc9(b7aVar);
    }

    @Override
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof b7a) {
            ((b7a) view).g(this.H, false);
        }
    }
}
