package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ifb extends la {
    public final Context d;
    public final stb e;
    public final gfb f;
    public mc9 h;
    public final nfb n;

    public ifb(nfb nfbVar, Context context, stb stbVar, gfb gfbVar, ab8 ab8Var) {
        this.n = nfbVar;
        this.d = context;
        this.e = stbVar;
        this.f = gfbVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
            return ((cfb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        cfb cfbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        nfb nfbVar = this.n;
        sfb sfbVar = nfbVar.a0;
        ArrayList arrayList = nfbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            cfb cfbVar2 = (cfb) arrayList.get(i);
            int i5 = pd9Var.f;
            View view = pd9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                cfbVar = (cfb) arrayList.get(i6);
            } else {
                cfbVar = null;
            }
            if (cfbVar != null && ((i4 = cfbVar.a) == i5 || (i4 == 9 && cfbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                rfb rfbVar = (rfb) view;
                boolean z3 = cfbVar2.n;
                rfbVar.d(z3, !z3);
                byte b = cfbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    rfbVar.e(b, cfbVar2.j, cfbVar2.g);
                    rfbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = cfbVar2.g;
                    if (user != null) {
                        rfbVar.setUser(user);
                        if (cfbVar2.l && !cfbVar2.k) {
                            f = 0.5f;
                        }
                        rfbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = cfbVar2.h;
                        if (chat != null) {
                            int i7 = sfb.T1;
                            rfbVar.a(sfbVar.E0(chat), chat);
                        }
                    }
                }
                if (!cfbVar2.k && !cfbVar2.l) {
                    z2 = false;
                }
                rfbVar.c(z2, false);
                rfbVar.setDivider(z);
                rfbVar.setRedCheckbox(cfbVar2.m);
                rfbVar.w = sfbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                } else if (i5 == -1) {
                    if (cfbVar2.o > 0) {
                        mc9 mc9Var = this.h;
                        if (mc9Var != null && mc9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + nfbVar.U;
                        } else {
                            i3 = pl.q.y;
                        }
                        i2 = Math.max(i3 - cfbVar2.o, pl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = cfbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (pl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new bd9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new bd9(-1, Math.min(pl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    bfb bfbVar = (bfb) view;
                    CharSequence charSequence = cfbVar2.e;
                    CharSequence charSequence2 = cfbVar2.f;
                    bfbVar.a.setText(charSequence);
                    bfbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    bfb bfbVar2 = (bfb) view;
                    bfbVar2.a.setText(cfbVar2.e);
                    bfbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((t8b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    grb grbVar = (grb) view;
                    if (cfbVar2.e == null) {
                        grbVar.setFixedSize(12);
                        grbVar.setText(null);
                        return;
                    }
                    grbVar.setFixedSize(0);
                    grbVar.setText(cfbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = cfbVar2.c;
                    if (b2 == 0) {
                        ((qqb) view).l(cfbVar2.e, sfbVar.s1, z);
                    } else if (b2 == 1) {
                        ((qqb) view).l(cfbVar2.e, sfbVar.t1, z);
                    } else if (b2 == 2) {
                        ((qqb) view).l(cfbVar2.e, sfbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = cfbVar2.d;
                    if (bitmapDrawable != null) {
                        ((qqb) view).v(cfbVar2.e, bitmapDrawable, z);
                    } else {
                        ((qqb) view).q(cfbVar2.e, cfbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((hj5) view).setText(cfbVar2.e);
                } else if (i5 == 10) {
                    int i8 = sfb.T1;
                    int f2 = (int) ah7.s1(sfbVar.a).n4.R1.f();
                    int[] a = usa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(sfbVar.x1, f2, 0);
                    cqa cqaVar = new cqa((byte) 13);
                    tsa tsaVar = new tsa();
                    tsaVar.c = a;
                    tsaVar.d = (byte) 20;
                    tsaVar.e = cqaVar;
                    ((usa) view).d(j, tsaVar, new bn9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View qqbVar;
        t8b t8bVar;
        Context context = this.d;
        if (i == -1) {
            t8bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            t8bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            t8bVar = view2;
        } else {
            stb stbVar = this.e;
            if (i == 3) {
                t8bVar = new rfb(context, stbVar);
            } else if (i == 4) {
                t8bVar = new bfb(stbVar, context, true);
            } else if (i == 11) {
                t8bVar = new bfb(stbVar, context, false);
            } else if (i == 8) {
                View hj5Var = new hj5(context, stbVar);
                uub.h(wtb.h5, stbVar, hj5Var);
                t8bVar = hj5Var;
            } else if (i == 5) {
                t8b t8bVar2 = new t8b(context, null, 1, stbVar);
                t8bVar2.d.setText(qf6.M0(2131747885, null));
                t8bVar2.e.setText(qf6.M0(2131745519, null));
                t8bVar2.a.setTranslationY(pl.M(24.0f));
                t8bVar = t8bVar2;
            } else if (i == 6) {
                View grbVar = new grb(context, stbVar);
                grbVar.setBackgroundColor(-15921907);
                t8bVar = grbVar;
            } else {
                if (i == 7) {
                    qqbVar = new qqb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    qqbVar = new qqb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    t8bVar = new usa(context, stbVar);
                } else {
                    t8bVar = new i82(context, (byte) 26);
                }
                t8bVar = qqbVar;
            }
        }
        return new pd9(t8bVar);
    }
}
