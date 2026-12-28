package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
public final class oaa extends ma {
    public final wie d;
    public final Context e;
    public kf9 f;
    public ArrayList n;
    public boolean s;
    public id5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public oaa(wie wieVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = wieVar;
        mo9 mo9Var = new mo9(this, (byte) 5);
        xl7 b0 = xl7.b0(b6f.w0);
        b0.a.b(new j20(b0, mo9Var, (byte) 11));
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(tub tubVar) {
        Integer num;
        int i;
        vub P0 = gj7.w1(b6f.w0).P0(tubVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(tubVar.id))) != null) {
            return num.intValue();
        }
        return tubVar.participants_count;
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
            return ((naa) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            naa naaVar = (naa) arrayList.get(i);
            int i4 = kg9Var.f;
            View view = kg9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                hba hbaVar = (hba) view;
                naaVar.getClass();
                qzc qzcVar = naaVar.c;
                if (qzcVar != null) {
                    hbaVar.setUser(qzcVar);
                    String str = naaVar.g;
                    if (str != null) {
                        hbaVar.setSubtitle(str);
                        cke.W(hbaVar.e, aje.l5, this.d);
                    }
                } else {
                    p5c p5cVar = naaVar.d;
                    if (p5cVar != null) {
                        if (p5cVar instanceof y5c) {
                            hbaVar.setUser(b6f.h(b6f.w0).f());
                        } else if (p5cVar instanceof z5c) {
                            hbaVar.setUser(gj7.w1(b6f.w0).b2(Long.valueOf(p5cVar.user_id)));
                        } else if (p5cVar instanceof v5c) {
                            tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.chat_id));
                            hbaVar.h(F(O0), O0);
                        } else if (p5cVar instanceof r5c) {
                            tub O02 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.channel_id));
                            hbaVar.h(F(O02), O02);
                        }
                    }
                }
                hbaVar.c(naaVar.j, false);
                hbaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((naa) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                hbaVar.setDivider(z);
                if (i6 < this.n.size() && ((naa) this.n.get(i6)).a == 7) {
                    hbaVar.setDivider(false);
                }
                hbaVar.setOptions(naaVar.m);
                q6f q6fVar = naaVar.n;
                q6f q6fVar2 = naaVar.o;
                ImageView imageView = hbaVar.J;
                ImageView imageView2 = hbaVar.H;
                if (q6fVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hbaVar.y = z2;
                if (z2 && hbaVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(q6fVar);
                if (q6fVar2 == null) {
                    z3 = false;
                }
                hbaVar.I = z3;
                if (z3 && hbaVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(q6fVar2);
                hbaVar.g(this.H, false);
            } else if (i4 == 6) {
                yaa yaaVar = (yaa) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((naa) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                yaaVar.w = naaVar.e;
                yaaVar.f();
                yaaVar.setDivider(z3);
                yaaVar.c(naaVar.j, false);
            } else if (i4 == -1) {
                int i7 = naaVar.k;
                if (i7 < 0) {
                    i7 = (int) (nm.q.y * 0.3f);
                }
                view.setLayoutParams(new wf9(-1, i7));
            } else if (i4 == 7) {
                ((aba) view).setLetter(naaVar.f);
            } else if (i4 == 5) {
                try {
                    ((zab) view).b.getImageReceiver().u0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                id5 id5Var = (id5) view;
                if (TextUtils.equals(id5Var.getText(), naaVar.f)) {
                    String str2 = naaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    id5Var.a(str2, naaVar.l);
                } else {
                    id5Var.setText(nz3.q(naaVar.f, id5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(naaVar.g)) {
                        String str3 = naaVar.g;
                        lde ldeVar = naaVar.l;
                        ck ckVar = id5Var.b;
                        ckVar.c(str3, false, true);
                        ckVar.setOnClickListener(ldeVar);
                        ckVar.setVisibility(0);
                    }
                }
                this.w = id5Var;
            } else if (i4 == 9) {
                tfe tfeVar = (tfe) view;
                tfeVar.g(aje.p6, aje.o6);
                tfeVar.o(naaVar.i, naaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != naaVar.p) {
                    nm.F2(naaVar.p);
                    frameLayout.addView(naaVar.p, nqh.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View id5Var;
        hba hbaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            hbaVar = view;
        } else if (i == 3) {
            hbaVar = new hba(this.e, this.x, this.y, this.d, this.s);
        } else {
            wie wieVar = this.d;
            if (i == 5) {
                zab zabVar = new zab(context, null, 1, wieVar);
                zabVar.d.setText(ki6.M0(2131747736, null));
                zabVar.e.setText(ki6.M0(2131745369, null));
                zabVar.a.setTranslationY(nm.M(24.0f));
                hbaVar = zabVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    id5Var = new aba(context, wieVar);
                    id5Var.setTag(-33024);
                    if (z) {
                        id5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    id5Var = new yaa(context, wieVar);
                    id5Var.setTag(-33024);
                    if (z) {
                        id5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    id5Var = new id5(context, wieVar);
                    id5Var.setTag(-33024);
                    if (z) {
                        id5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    tfe tfeVar = new tfe(context, wieVar);
                    tfeVar.n = (byte) 16;
                    tfeVar.y = 19;
                    hbaVar = tfeVar;
                } else if (i == 10) {
                    hbaVar = new FrameLayout(context);
                } else {
                    hbaVar = new View(context);
                }
                hbaVar = id5Var;
            }
        }
        return new kg9(hbaVar);
    }

    @Override
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof hba) {
            ((hba) view).g(this.H, false);
        }
    }
}
