package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ojb extends ma {
    public final Context d;
    public final ule e;
    public final mjb f;
    public ch9 h;
    public final sjb n;

    public ojb(sjb sjbVar, Context context, ule uleVar, mjb mjbVar, hg8 hg8Var) {
        this.n = sjbVar;
        this.d = context;
        this.e = uleVar;
        this.f = mjbVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
            return ((ijb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        ijb ijbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        sjb sjbVar = this.n;
        xjb xjbVar = sjbVar.d0;
        ArrayList arrayList = sjbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            ijb ijbVar2 = (ijb) arrayList.get(i);
            int i5 = ci9Var.f;
            View view = ci9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                ijbVar = (ijb) arrayList.get(i6);
            } else {
                ijbVar = null;
            }
            if (ijbVar != null && ((i4 = ijbVar.a) == i5 || (i4 == 9 && ijbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                wjb wjbVar = (wjb) view;
                boolean z3 = ijbVar2.n;
                wjbVar.d(z3, !z3);
                byte b = ijbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    wjbVar.e(b, ijbVar2.j, ijbVar2.g);
                    wjbVar.b(false, 1.0f);
                } else {
                    k2d k2dVar = ijbVar2.g;
                    if (k2dVar != null) {
                        wjbVar.setUser(k2dVar);
                        if (ijbVar2.l && !ijbVar2.k) {
                            f = 0.5f;
                        }
                        wjbVar.b(false, f);
                    } else {
                        bxb bxbVar = ijbVar2.h;
                        if (bxbVar != null) {
                            int i7 = xjb.W1;
                            wjbVar.a(xjbVar.F0(bxbVar), bxbVar);
                        }
                    }
                }
                if (!ijbVar2.k && !ijbVar2.l) {
                    z2 = false;
                }
                wjbVar.c(z2, false);
                wjbVar.setDivider(z);
                wjbVar.setRedCheckbox(ijbVar2.m);
                wjbVar.w = xjbVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                } else if (i5 == -1) {
                    if (ijbVar2.o > 0) {
                        ch9 ch9Var = this.h;
                        if (ch9Var != null && ch9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + sjbVar.a0;
                        } else {
                            i3 = nm.q.y;
                        }
                        i2 = Math.max(i3 - ijbVar2.o, nm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = ijbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (nm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new oh9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new oh9(-1, Math.min(nm.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    hjb hjbVar = (hjb) view;
                    CharSequence charSequence = ijbVar2.e;
                    CharSequence charSequence2 = ijbVar2.f;
                    hjbVar.a.setText(charSequence);
                    hjbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    hjb hjbVar2 = (hjb) view;
                    hjbVar2.a.setText(ijbVar2.e);
                    hjbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((scb) view).b.getImageReceiver().u0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    fje fjeVar = (fje) view;
                    if (ijbVar2.e == null) {
                        fjeVar.setFixedSize(12);
                        fjeVar.setText(null);
                        return;
                    }
                    fjeVar.setFixedSize(0);
                    fjeVar.setText(ijbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = ijbVar2.c;
                    if (b2 == 0) {
                        ((pie) view).l(ijbVar2.e, xjbVar.v1, z);
                    } else if (b2 == 1) {
                        ((pie) view).l(ijbVar2.e, xjbVar.w1, z);
                    } else if (b2 == 2) {
                        ((pie) view).l(ijbVar2.e, xjbVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = ijbVar2.d;
                    if (bitmapDrawable != null) {
                        ((pie) view).v(ijbVar2.e, bitmapDrawable, z);
                    } else {
                        ((pie) view).q(ijbVar2.e, ijbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((bm5) view).setText(ijbVar2.e);
                } else if (i5 == 10) {
                    int i8 = xjb.W1;
                    int f2 = (int) mk7.w1(xjbVar.a).r4.Z1.f();
                    int[] a = zwa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(xjbVar.A1, f2, 0);
                    xha xhaVar = new xha((byte) 24);
                    ywa ywaVar = new ywa();
                    ywaVar.c = a;
                    ywaVar.d = (byte) 20;
                    ywaVar.e = xhaVar;
                    ((zwa) view).d(j, ywaVar, new fq9(this, (byte) 21));
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View pieVar;
        scb scbVar;
        Context context = this.d;
        if (i == -1) {
            scbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            scbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            scbVar = view2;
        } else {
            ule uleVar = this.e;
            if (i == 3) {
                scbVar = new wjb(context, uleVar);
            } else if (i == 4) {
                scbVar = new hjb(uleVar, context, true);
            } else if (i == 11) {
                scbVar = new hjb(uleVar, context, false);
            } else if (i == 8) {
                View bm5Var = new bm5(context, uleVar);
                ane.h(yle.b5, uleVar, bm5Var);
                scbVar = bm5Var;
            } else if (i == 5) {
                scb scbVar2 = new scb(context, null, 1, uleVar);
                scbVar2.d.setText(fj6.M0(2131747703, null));
                scbVar2.e.setText(fj6.M0(2131745336, null));
                scbVar2.a.setTranslationY(nm.M(24.0f));
                scbVar = scbVar2;
            } else if (i == 6) {
                View fjeVar = new fje(context, uleVar);
                fjeVar.setBackgroundColor(-15921907);
                scbVar = fjeVar;
            } else {
                if (i == 7) {
                    pieVar = new pie(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pieVar = new pie(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    scbVar = new zwa(context, uleVar);
                } else {
                    scbVar = new h82(context, (byte) 27);
                }
                scbVar = pieVar;
            }
        }
        return new ci9(scbVar);
    }
}
