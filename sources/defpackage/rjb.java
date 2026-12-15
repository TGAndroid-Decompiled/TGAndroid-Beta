package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class rjb extends oa {
    public final Context d;
    public final ayb e;
    public final pjb f;
    public eg9 h;
    public final vjb n;

    public rjb(vjb vjbVar, Context context, ayb aybVar, pjb pjbVar, te8 te8Var) {
        this.n = vjbVar;
        this.d = context;
        this.e = aybVar;
        this.f = pjbVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
            return ((ljb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        ljb ljbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        vjb vjbVar = this.n;
        bkb bkbVar = vjbVar.a0;
        ArrayList arrayList = vjbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            ljb ljbVar2 = (ljb) arrayList.get(i);
            int i5 = fh9Var.f;
            View view = fh9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                ljbVar = (ljb) arrayList.get(i6);
            } else {
                ljbVar = null;
            }
            if (ljbVar != null && ((i4 = ljbVar.a) == i5 || (i4 == 9 && ljbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                akb akbVar = (akb) view;
                boolean z3 = ljbVar2.n;
                akbVar.d(z3, !z3);
                byte b = ljbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    akbVar.e(b, ljbVar2.j, ljbVar2.g);
                    akbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = ljbVar2.g;
                    if (user != null) {
                        akbVar.setUser(user);
                        if (ljbVar2.l && !ljbVar2.k) {
                            f = 0.5f;
                        }
                        akbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = ljbVar2.h;
                        if (chat != null) {
                            int i7 = bkb.T1;
                            akbVar.a(bkbVar.E0(chat), chat);
                        }
                    }
                }
                if (!ljbVar2.k && !ljbVar2.l) {
                    z2 = false;
                }
                akbVar.c(z2, false);
                akbVar.setDivider(z);
                akbVar.setRedCheckbox(ljbVar2.m);
                akbVar.w = bkbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new rg9(-1, bm.M(56.0f)));
                } else if (i5 == -1) {
                    if (ljbVar2.o > 0) {
                        eg9 eg9Var = this.h;
                        if (eg9Var != null && eg9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + vjbVar.U;
                        } else {
                            i3 = bm.q.y;
                        }
                        i2 = Math.max(i3 - ljbVar2.o, bm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = ljbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (bm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new rg9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new rg9(-1, Math.min(bm.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    kjb kjbVar = (kjb) view;
                    CharSequence charSequence = ljbVar2.e;
                    CharSequence charSequence2 = ljbVar2.f;
                    kjbVar.a.setText(charSequence);
                    kjbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    kjb kjbVar2 = (kjb) view;
                    kjbVar2.a.setText(ljbVar2.e);
                    kjbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((xcb) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    ovb ovbVar = (ovb) view;
                    if (ljbVar2.e == null) {
                        ovbVar.setFixedSize(12);
                        ovbVar.setText(null);
                        return;
                    }
                    ovbVar.setFixedSize(0);
                    ovbVar.setText(ljbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = ljbVar2.c;
                    if (b2 == 0) {
                        ((yub) view).l(ljbVar2.e, bkbVar.s1, z);
                    } else if (b2 == 1) {
                        ((yub) view).l(ljbVar2.e, bkbVar.t1, z);
                    } else if (b2 == 2) {
                        ((yub) view).l(ljbVar2.e, bkbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = ljbVar2.d;
                    if (bitmapDrawable != null) {
                        ((yub) view).v(ljbVar2.e, bitmapDrawable, z);
                    } else {
                        ((yub) view).q(ljbVar2.e, ljbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((wl5) view).setText(ljbVar2.e);
                } else if (i5 == 10) {
                    int i8 = bkb.T1;
                    int f2 = (int) mj7.s1(bkbVar.a).n4.Q1.f();
                    int[] a = swa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(bkbVar.x1, f2, 0);
                    kja kjaVar = new kja((byte) 20);
                    rwa rwaVar = new rwa();
                    rwaVar.c = a;
                    rwaVar.d = (byte) 20;
                    rwaVar.e = kjaVar;
                    ((swa) view).d(j, rwaVar, new ip9(this, (byte) 19));
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View yubVar;
        xcb xcbVar;
        Context context = this.d;
        if (i == -1) {
            xcbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            xcbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            xcbVar = view2;
        } else {
            ayb aybVar = this.e;
            if (i == 3) {
                xcbVar = new akb(context, aybVar);
            } else if (i == 4) {
                xcbVar = new kjb(aybVar, context, true);
            } else if (i == 11) {
                xcbVar = new kjb(aybVar, context, false);
            } else if (i == 8) {
                View wl5Var = new wl5(context, aybVar);
                gzb.h(eyb.b5, aybVar, wl5Var);
                xcbVar = wl5Var;
            } else if (i == 5) {
                xcb xcbVar2 = new xcb(context, null, 1, aybVar);
                xcbVar2.d.setText(ii6.M0(2131747813, null));
                xcbVar2.e.setText(ii6.M0(2131745447, null));
                xcbVar2.a.setTranslationY(bm.M(24.0f));
                xcbVar = xcbVar2;
            } else if (i == 6) {
                View ovbVar = new ovb(context, aybVar);
                ovbVar.setBackgroundColor(-15921907);
                xcbVar = ovbVar;
            } else {
                if (i == 7) {
                    yubVar = new yub(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    yubVar = new yub(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    xcbVar = new swa(context, aybVar);
                } else {
                    xcbVar = new n82(context, (byte) 26);
                }
                xcbVar = yubVar;
            }
        }
        return new fh9(xcbVar);
    }
}
