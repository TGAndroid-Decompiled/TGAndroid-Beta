package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class thb extends ma {
    public final Context d;
    public final wie e;
    public final rhb f;
    public kf9 h;
    public final xhb n;

    public thb(xhb xhbVar, Context context, wie wieVar, rhb rhbVar, pe8 pe8Var) {
        this.n = xhbVar;
        this.d = context;
        this.e = wieVar;
        this.f = rhbVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if ((i != 3 || !this.n.d0.y1) && i != 7 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return ((nhb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        nhb nhbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        xhb xhbVar = this.n;
        cib cibVar = xhbVar.d0;
        ArrayList arrayList = xhbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            nhb nhbVar2 = (nhb) arrayList.get(i);
            int i5 = kg9Var.f;
            View view = kg9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                nhbVar = (nhb) arrayList.get(i6);
            } else {
                nhbVar = null;
            }
            if (nhbVar != null && ((i4 = nhbVar.a) == i5 || (i4 == 9 && nhbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                bib bibVar = (bib) view;
                boolean z3 = nhbVar2.n;
                bibVar.d(z3, !z3);
                byte b = nhbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    bibVar.e(b, nhbVar2.j, nhbVar2.g);
                    bibVar.b(false, 1.0f);
                } else {
                    qzc qzcVar = nhbVar2.g;
                    if (qzcVar != null) {
                        bibVar.setUser(qzcVar);
                        if (nhbVar2.l && !nhbVar2.k) {
                            f = 0.5f;
                        }
                        bibVar.b(false, f);
                    } else {
                        tub tubVar = nhbVar2.h;
                        if (tubVar != null) {
                            int i7 = cib.W1;
                            bibVar.a(cibVar.F0(tubVar), tubVar);
                        }
                    }
                }
                if (!nhbVar2.k && !nhbVar2.l) {
                    z2 = false;
                }
                bibVar.c(z2, false);
                bibVar.setDivider(z);
                bibVar.setRedCheckbox(nhbVar2.m);
                bibVar.w = cibVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                } else if (i5 == -1) {
                    if (nhbVar2.o > 0) {
                        kf9 kf9Var = this.h;
                        if (kf9Var != null && kf9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + xhbVar.a0;
                        } else {
                            i3 = nm.q.y;
                        }
                        i2 = Math.max(i3 - nhbVar2.o, nm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = nhbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (nm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new wf9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new wf9(-1, Math.min(nm.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    mhb mhbVar = (mhb) view;
                    CharSequence charSequence = nhbVar2.e;
                    CharSequence charSequence2 = nhbVar2.f;
                    mhbVar.a.setText(charSequence);
                    mhbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    mhb mhbVar2 = (mhb) view;
                    mhbVar2.a.setText(nhbVar2.e);
                    mhbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((zab) view).b.getImageReceiver().u0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    jge jgeVar = (jge) view;
                    if (nhbVar2.e == null) {
                        jgeVar.setFixedSize(12);
                        jgeVar.setText(null);
                        return;
                    }
                    jgeVar.setFixedSize(0);
                    jgeVar.setText(nhbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = nhbVar2.c;
                    if (b2 == 0) {
                        ((tfe) view).l(nhbVar2.e, cibVar.v1, z);
                    } else if (b2 == 1) {
                        ((tfe) view).l(nhbVar2.e, cibVar.w1, z);
                    } else if (b2 == 2) {
                        ((tfe) view).l(nhbVar2.e, cibVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = nhbVar2.d;
                    if (bitmapDrawable != null) {
                        ((tfe) view).v(nhbVar2.e, bitmapDrawable, z);
                    } else {
                        ((tfe) view).q(nhbVar2.e, nhbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((zl5) view).setText(nhbVar2.e);
                } else if (i5 == 10) {
                    int i8 = cib.W1;
                    int f2 = (int) gj7.w1(cibVar.a).r4.X1.f();
                    int[] a = eva.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(cibVar.A1, f2, 0);
                    t6a t6aVar = new t6a((byte) 25);
                    dva dvaVar = new dva();
                    dvaVar.c = a;
                    dvaVar.d = (byte) 20;
                    dvaVar.e = t6aVar;
                    ((eva) view).d(j, dvaVar, new mo9(this, (byte) 21));
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View tfeVar;
        zab zabVar;
        Context context = this.d;
        if (i == -1) {
            zabVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            zabVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            zabVar = view2;
        } else {
            wie wieVar = this.e;
            if (i == 3) {
                zabVar = new bib(context, wieVar);
            } else if (i == 4) {
                zabVar = new mhb(wieVar, context, true);
            } else if (i == 11) {
                zabVar = new mhb(wieVar, context, false);
            } else if (i == 8) {
                View zl5Var = new zl5(context, wieVar);
                cke.h(aje.b5, wieVar, zl5Var);
                zabVar = zl5Var;
            } else if (i == 5) {
                zab zabVar2 = new zab(context, null, 1, wieVar);
                zabVar2.d.setText(ki6.M0(2131747736, null));
                zabVar2.e.setText(ki6.M0(2131745369, null));
                zabVar2.a.setTranslationY(nm.M(24.0f));
                zabVar = zabVar2;
            } else if (i == 6) {
                View jgeVar = new jge(context, wieVar);
                jgeVar.setBackgroundColor(-15921907);
                zabVar = jgeVar;
            } else {
                if (i == 7) {
                    tfeVar = new tfe(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    tfeVar = new tfe(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    zabVar = new eva(context, wieVar);
                } else {
                    zabVar = new g82(context, (byte) 27);
                }
                zabVar = tfeVar;
            }
        }
        return new kg9(zabVar);
    }
}
