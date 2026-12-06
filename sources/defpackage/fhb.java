package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class fhb extends na {
    public final Context d;
    public final nvb e;
    public final dhb f;
    public ce9 h;
    public final jhb n;

    public fhb(jhb jhbVar, Context context, nvb nvbVar, dhb dhbVar, rc8 rc8Var) {
        this.n = jhbVar;
        this.d = context;
        this.e = nvbVar;
        this.f = dhbVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if ((i != 3 || !this.n.a0.v1) && i != 7 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return ((zgb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        zgb zgbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        jhb jhbVar = this.n;
        ohb ohbVar = jhbVar.a0;
        ArrayList arrayList = jhbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            zgb zgbVar2 = (zgb) arrayList.get(i);
            int i5 = ef9Var.f;
            View view = ef9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                zgbVar = (zgb) arrayList.get(i6);
            } else {
                zgbVar = null;
            }
            if (zgbVar != null && ((i4 = zgbVar.a) == i5 || (i4 == 9 && zgbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                nhb nhbVar = (nhb) view;
                boolean z3 = zgbVar2.n;
                nhbVar.d(z3, !z3);
                byte b = zgbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    nhbVar.e(b, zgbVar2.j, zgbVar2.g);
                    nhbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = zgbVar2.g;
                    if (user != null) {
                        nhbVar.setUser(user);
                        if (zgbVar2.l && !zgbVar2.k) {
                            f = 0.5f;
                        }
                        nhbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = zgbVar2.h;
                        if (chat != null) {
                            int i7 = ohb.T1;
                            nhbVar.a(ohbVar.E0(chat), chat);
                        }
                    }
                }
                if (!zgbVar2.k && !zgbVar2.l) {
                    z2 = false;
                }
                nhbVar.c(z2, false);
                nhbVar.setDivider(z);
                nhbVar.setRedCheckbox(zgbVar2.m);
                nhbVar.w = ohbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                } else if (i5 == -1) {
                    if (zgbVar2.o > 0) {
                        ce9 ce9Var = this.h;
                        if (ce9Var != null && ce9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + jhbVar.U;
                        } else {
                            i3 = ul.q.y;
                        }
                        i2 = Math.max(i3 - zgbVar2.o, ul.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = zgbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (ul.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new qe9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new qe9(-1, Math.min(ul.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    ygb ygbVar = (ygb) view;
                    CharSequence charSequence = zgbVar2.e;
                    CharSequence charSequence2 = zgbVar2.f;
                    ygbVar.a.setText(charSequence);
                    ygbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    ygb ygbVar2 = (ygb) view;
                    ygbVar2.a.setText(zgbVar2.e);
                    ygbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((pab) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    atb atbVar = (atb) view;
                    if (zgbVar2.e == null) {
                        atbVar.setFixedSize(12);
                        atbVar.setText(null);
                        return;
                    }
                    atbVar.setFixedSize(0);
                    atbVar.setText(zgbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = zgbVar2.c;
                    if (b2 == 0) {
                        ((ksb) view).l(zgbVar2.e, ohbVar.s1, z);
                    } else if (b2 == 1) {
                        ((ksb) view).l(zgbVar2.e, ohbVar.t1, z);
                    } else if (b2 == 2) {
                        ((ksb) view).l(zgbVar2.e, ohbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = zgbVar2.d;
                    if (bitmapDrawable != null) {
                        ((ksb) view).v(zgbVar2.e, bitmapDrawable, z);
                    } else {
                        ((ksb) view).q(zgbVar2.e, zgbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((vj5) view).setText(zgbVar2.e);
                } else if (i5 == 10) {
                    int i8 = ohb.T1;
                    int f2 = (int) qh7.s1(ohbVar.a).n4.S1.f();
                    int[] a = pua.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(ohbVar.x1, f2, 0);
                    dma dmaVar = new dma((byte) 17);
                    oua ouaVar = new oua();
                    ouaVar.c = a;
                    ouaVar.d = (byte) 20;
                    ouaVar.e = dmaVar;
                    ((pua) view).d(j, ouaVar, new ax9(this, (byte) 16));
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        pab pabVar;
        Context context = this.d;
        if (i == -1) {
            pabVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            pabVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            pabVar = view2;
        } else {
            nvb nvbVar = this.e;
            if (i == 3) {
                pabVar = new nhb(context, nvbVar);
            } else if (i == 4) {
                pabVar = new ygb(nvbVar, context, true);
            } else if (i == 11) {
                pabVar = new ygb(nvbVar, context, false);
            } else if (i == 8) {
                View vj5Var = new vj5(context, nvbVar);
                qwb.h(svb.h5, nvbVar, vj5Var);
                pabVar = vj5Var;
            } else if (i == 5) {
                pab pabVar2 = new pab(context, null, 1, nvbVar);
                pabVar2.d.setText(fg6.M0(2131747846, null));
                pabVar2.e.setText(fg6.M0(2131745480, null));
                pabVar2.a.setTranslationY(ul.M(24.0f));
                pabVar = pabVar2;
            } else if (i == 6) {
                View atbVar = new atb(context, nvbVar);
                atbVar.setBackgroundColor(-15921907);
                pabVar = atbVar;
            } else {
                if (i == 7) {
                    ksbVar = new ksb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    ksbVar = new ksb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    pabVar = new pua(context, nvbVar);
                } else {
                    pabVar = new m82(context, (byte) 26);
                }
                pabVar = ksbVar;
            }
        }
        return new ef9(pabVar);
    }
}
