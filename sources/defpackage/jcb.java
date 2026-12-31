package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class jcb extends oa {
    public final Context d;
    public final wue e;
    public final hcb f;
    public rb9 h;
    public final ncb n;

    public jcb(ncb ncbVar, Context context, wue wueVar, hcb hcbVar, lb8 lb8Var) {
        this.n = ncbVar;
        this.d = context;
        this.e = wueVar;
        this.f = hcbVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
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
            return ((dcb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        dcb dcbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        ncb ncbVar = this.n;
        tcb tcbVar = ncbVar.d0;
        ArrayList arrayList = ncbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            dcb dcbVar2 = (dcb) arrayList.get(i);
            int i5 = rc9Var.f;
            View view = rc9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                dcbVar = (dcb) arrayList.get(i6);
            } else {
                dcbVar = null;
            }
            if (dcbVar != null && ((i4 = dcbVar.a) == i5 || (i4 == 9 && dcbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                scb scbVar = (scb) view;
                boolean z3 = dcbVar2.n;
                scbVar.d(z3, !z3);
                byte b = dcbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    scbVar.e(b, dcbVar2.j, dcbVar2.g);
                    scbVar.b(false, 1.0f);
                } else {
                    s8d s8dVar = dcbVar2.g;
                    if (s8dVar != null) {
                        scbVar.setUser(s8dVar);
                        if (dcbVar2.l && !dcbVar2.k) {
                            f = 0.5f;
                        }
                        scbVar.b(false, f);
                    } else {
                        iqb iqbVar = dcbVar2.h;
                        if (iqbVar != null) {
                            int i7 = tcb.W1;
                            scbVar.a(tcbVar.E0(iqbVar), iqbVar);
                        }
                    }
                }
                if (!dcbVar2.k && !dcbVar2.l) {
                    z2 = false;
                }
                scbVar.c(z2, false);
                scbVar.setDivider(z);
                scbVar.setRedCheckbox(dcbVar2.m);
                scbVar.w = tcbVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                } else if (i5 == -1) {
                    if (dcbVar2.o > 0) {
                        rb9 rb9Var = this.h;
                        if (rb9Var != null && rb9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + ncbVar.a0;
                        } else {
                            i3 = pm.q.y;
                        }
                        i2 = Math.max(i3 - dcbVar2.o, pm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = dcbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (pm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new dc9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new dc9(-1, Math.min(pm.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    ccb ccbVar = (ccb) view;
                    CharSequence charSequence = dcbVar2.e;
                    CharSequence charSequence2 = dcbVar2.f;
                    ccbVar.a.setText(charSequence);
                    ccbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    ccb ccbVar2 = (ccb) view;
                    ccbVar2.a.setText(dcbVar2.e);
                    ccbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((r5b) view).b.getImageReceiver().u0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    hse hseVar = (hse) view;
                    if (dcbVar2.e == null) {
                        hseVar.setFixedSize(12);
                        hseVar.setText(null);
                        return;
                    }
                    hseVar.setFixedSize(0);
                    hseVar.setText(dcbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = dcbVar2.c;
                    if (b2 == 0) {
                        ((rre) view).l(dcbVar2.e, tcbVar.v1, z);
                    } else if (b2 == 1) {
                        ((rre) view).l(dcbVar2.e, tcbVar.w1, z);
                    } else if (b2 == 2) {
                        ((rre) view).l(dcbVar2.e, tcbVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = dcbVar2.d;
                    if (bitmapDrawable != null) {
                        ((rre) view).v(dcbVar2.e, bitmapDrawable, z);
                    } else {
                        ((rre) view).q(dcbVar2.e, dcbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((xi5) view).setText(dcbVar2.e);
                } else if (i5 == 10) {
                    int i8 = tcb.W1;
                    int f2 = (int) gg7.w1(tcbVar.a).r4.Z1.f();
                    int[] a = hqa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(tcbVar.A1, f2, 0);
                    qba qbaVar = new qba((byte) 24);
                    gqa gqaVar = new gqa();
                    gqaVar.c = a;
                    gqaVar.d = (byte) 20;
                    gqaVar.e = qbaVar;
                    ((hqa) view).d(j, gqaVar, new pk9(this, (byte) 21));
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View rreVar;
        r5b r5bVar;
        Context context = this.d;
        if (i == -1) {
            r5bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            r5bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            r5bVar = view2;
        } else {
            wue wueVar = this.e;
            if (i == 3) {
                r5bVar = new scb(context, wueVar);
            } else if (i == 4) {
                r5bVar = new ccb(wueVar, context, true);
            } else if (i == 11) {
                r5bVar = new ccb(wueVar, context, false);
            } else if (i == 8) {
                View xi5Var = new xi5(context, wueVar);
                bwe.h(ave.b5, wueVar, xi5Var);
                r5bVar = xi5Var;
            } else if (i == 5) {
                r5b r5bVar2 = new r5b(context, null, 1, wueVar);
                r5bVar2.d.setText(rf6.M0(2131747703, null));
                r5bVar2.e.setText(rf6.M0(2131745336, null));
                r5bVar2.a.setTranslationY(pm.M(24.0f));
                r5bVar = r5bVar2;
            } else if (i == 6) {
                View hseVar = new hse(context, wueVar);
                hseVar.setBackgroundColor(-15921907);
                r5bVar = hseVar;
            } else {
                if (i == 7) {
                    rreVar = new rre(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    rreVar = new rre(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    r5bVar = new hqa(context, wueVar);
                } else {
                    r5bVar = new b72(context, (byte) 27);
                }
                r5bVar = rreVar;
            }
        }
        return new rc9(r5bVar);
    }
}
