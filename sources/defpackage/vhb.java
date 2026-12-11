package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class vhb extends na {
    public final Context d;
    public final ewb e;
    public final thb f;
    public ye9 h;
    public final zhb n;

    public vhb(zhb zhbVar, Context context, ewb ewbVar, thb thbVar, nd8 nd8Var) {
        this.n = zhbVar;
        this.d = context;
        this.e = ewbVar;
        this.f = thbVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
            return ((phb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        phb phbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        zhb zhbVar = this.n;
        eib eibVar = zhbVar.a0;
        ArrayList arrayList = zhbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            phb phbVar2 = (phb) arrayList.get(i);
            int i5 = zf9Var.f;
            View view = zf9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                phbVar = (phb) arrayList.get(i6);
            } else {
                phbVar = null;
            }
            if (phbVar != null && ((i4 = phbVar.a) == i5 || (i4 == 9 && phbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                dib dibVar = (dib) view;
                boolean z3 = phbVar2.n;
                dibVar.d(z3, !z3);
                byte b = phbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    dibVar.e(b, phbVar2.j, phbVar2.g);
                    dibVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = phbVar2.g;
                    if (user != null) {
                        dibVar.setUser(user);
                        if (phbVar2.l && !phbVar2.k) {
                            f = 0.5f;
                        }
                        dibVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = phbVar2.h;
                        if (chat != null) {
                            int i7 = eib.T1;
                            dibVar.a(eibVar.E0(chat), chat);
                        }
                    }
                }
                if (!phbVar2.k && !phbVar2.l) {
                    z2 = false;
                }
                dibVar.c(z2, false);
                dibVar.setDivider(z);
                dibVar.setRedCheckbox(phbVar2.m);
                dibVar.w = eibVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new lf9(-1, am.M(56.0f)));
                } else if (i5 == -1) {
                    if (phbVar2.o > 0) {
                        ye9 ye9Var = this.h;
                        if (ye9Var != null && ye9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + zhbVar.U;
                        } else {
                            i3 = am.q.y;
                        }
                        i2 = Math.max(i3 - phbVar2.o, am.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = phbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (am.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new lf9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new lf9(-1, Math.min(am.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    ohb ohbVar = (ohb) view;
                    CharSequence charSequence = phbVar2.e;
                    CharSequence charSequence2 = phbVar2.f;
                    ohbVar.a.setText(charSequence);
                    ohbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    ohb ohbVar2 = (ohb) view;
                    ohbVar2.a.setText(phbVar2.e);
                    ohbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((gbb) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    rtb rtbVar = (rtb) view;
                    if (phbVar2.e == null) {
                        rtbVar.setFixedSize(12);
                        rtbVar.setText(null);
                        return;
                    }
                    rtbVar.setFixedSize(0);
                    rtbVar.setText(phbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = phbVar2.c;
                    if (b2 == 0) {
                        ((btb) view).l(phbVar2.e, eibVar.s1, z);
                    } else if (b2 == 1) {
                        ((btb) view).l(phbVar2.e, eibVar.t1, z);
                    } else if (b2 == 2) {
                        ((btb) view).l(phbVar2.e, eibVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = phbVar2.d;
                    if (bitmapDrawable != null) {
                        ((btb) view).v(phbVar2.e, bitmapDrawable, z);
                    } else {
                        ((btb) view).q(phbVar2.e, phbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((yk5) view).setText(phbVar2.e);
                } else if (i5 == 10) {
                    int i8 = eib.T1;
                    int f2 = (int) li7.s1(eibVar.a).n4.R1.f();
                    int[] a = gva.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(eibVar.x1, f2, 0);
                    sma smaVar = new sma((byte) 18);
                    fva fvaVar = new fva();
                    fvaVar.c = a;
                    fvaVar.d = (byte) 20;
                    fvaVar.e = smaVar;
                    ((gva) view).d(j, fvaVar, new ox9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View btbVar;
        gbb gbbVar;
        Context context = this.d;
        if (i == -1) {
            gbbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            gbbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            gbbVar = view2;
        } else {
            ewb ewbVar = this.e;
            if (i == 3) {
                gbbVar = new dib(context, ewbVar);
            } else if (i == 4) {
                gbbVar = new ohb(ewbVar, context, true);
            } else if (i == 11) {
                gbbVar = new ohb(ewbVar, context, false);
            } else if (i == 8) {
                View yk5Var = new yk5(context, ewbVar);
                hxb.h(jwb.h5, ewbVar, yk5Var);
                gbbVar = yk5Var;
            } else if (i == 5) {
                gbb gbbVar2 = new gbb(context, null, 1, ewbVar);
                gbbVar2.d.setText(jh6.M0(2131747829, null));
                gbbVar2.e.setText(jh6.M0(2131745463, null));
                gbbVar2.a.setTranslationY(am.M(24.0f));
                gbbVar = gbbVar2;
            } else if (i == 6) {
                View rtbVar = new rtb(context, ewbVar);
                rtbVar.setBackgroundColor(-15921907);
                gbbVar = rtbVar;
            } else {
                if (i == 7) {
                    btbVar = new btb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    btbVar = new btb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    gbbVar = new gva(context, ewbVar);
                } else {
                    gbbVar = new n82(context, (byte) 26);
                }
                gbbVar = btbVar;
            }
        }
        return new zf9(gbbVar);
    }
}
