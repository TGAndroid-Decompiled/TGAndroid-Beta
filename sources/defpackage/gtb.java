package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class gtb extends oa {
    public final Context d;
    public final krd e;
    public final etb f;
    public oo9 h;
    public final ktb n;

    public gtb(ktb ktbVar, Context context, krd krdVar, etb etbVar, tm8 tm8Var) {
        this.n = ktbVar;
        this.d = context;
        this.e = krdVar;
        this.f = etbVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
            return ((atb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        atb atbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        ktb ktbVar = this.n;
        ptb ptbVar = ktbVar.d0;
        ArrayList arrayList = ktbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            atb atbVar2 = (atb) arrayList.get(i);
            int i5 = pp9Var.f;
            View view = pp9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                atbVar = (atb) arrayList.get(i6);
            } else {
                atbVar = null;
            }
            if (atbVar != null && ((i4 = atbVar.a) == i5 || (i4 == 9 && atbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                otb otbVar = (otb) view;
                boolean z3 = atbVar2.n;
                otbVar.d(z3, !z3);
                byte b = atbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    otbVar.e(b, atbVar2.j, atbVar2.g);
                    otbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = atbVar2.g;
                    if (user != null) {
                        otbVar.setUser(user);
                        if (atbVar2.l && !atbVar2.k) {
                            f = 0.5f;
                        }
                        otbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = atbVar2.h;
                        if (chat != null) {
                            int i7 = ptb.W1;
                            otbVar.a(ptbVar.F0(chat), chat);
                        }
                    }
                }
                if (!atbVar2.k && !atbVar2.l) {
                    z2 = false;
                }
                otbVar.c(z2, false);
                otbVar.setDivider(z);
                otbVar.setRedCheckbox(atbVar2.m);
                otbVar.w = ptbVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new bp9(-1, an.M(56.0f)));
                } else if (i5 == -1) {
                    if (atbVar2.o > 0) {
                        oo9 oo9Var = this.h;
                        if (oo9Var != null && oo9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + ktbVar.a0;
                        } else {
                            i3 = an.q.y;
                        }
                        i2 = Math.max(i3 - atbVar2.o, an.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = atbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (an.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new bp9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new bp9(-1, Math.min(an.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    zsb zsbVar = (zsb) view;
                    CharSequence charSequence = atbVar2.e;
                    CharSequence charSequence2 = atbVar2.f;
                    zsbVar.a.setText(charSequence);
                    zsbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    zsb zsbVar2 = (zsb) view;
                    zsbVar2.a.setText(atbVar2.e);
                    zsbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((hmb) view).b.getImageReceiver().v0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    xod xodVar = (xod) view;
                    if (atbVar2.e == null) {
                        xodVar.setFixedSize(12);
                        xodVar.setText(null);
                        return;
                    }
                    xodVar.setFixedSize(0);
                    xodVar.setText(atbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = atbVar2.c;
                    if (b2 == 0) {
                        ((hod) view).l(atbVar2.e, ptbVar.v1, z);
                    } else if (b2 == 1) {
                        ((hod) view).l(atbVar2.e, ptbVar.w1, z);
                    } else if (b2 == 2) {
                        ((hod) view).l(atbVar2.e, ptbVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = atbVar2.d;
                    if (bitmapDrawable != null) {
                        ((hod) view).v(atbVar2.e, bitmapDrawable, z);
                    } else {
                        ((hod) view).q(atbVar2.e, atbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((or5) view).setText(atbVar2.e);
                } else if (i5 == 10) {
                    int i8 = ptb.W1;
                    int f2 = (int) kq7.w1(ptbVar.a).r4.Y1.f();
                    int[] a = g6b.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(ptbVar.A1, f2, 0);
                    oga ogaVar = new oga((byte) 25);
                    f6b f6bVar = new f6b();
                    f6bVar.c = a;
                    f6bVar.d = (byte) 20;
                    f6bVar.e = ogaVar;
                    ((g6b) view).d(j, f6bVar, new rx9(this, (byte) 21));
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View hodVar;
        hmb hmbVar;
        Context context = this.d;
        if (i == -1) {
            hmbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            hmbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            hmbVar = view2;
        } else {
            krd krdVar = this.e;
            if (i == 3) {
                hmbVar = new otb(context, krdVar);
            } else if (i == 4) {
                hmbVar = new zsb(krdVar, context, true);
            } else if (i == 11) {
                hmbVar = new zsb(krdVar, context, false);
            } else if (i == 8) {
                View or5Var = new or5(context, krdVar);
                qsd.h(ord.b5, krdVar, or5Var);
                hmbVar = or5Var;
            } else if (i == 5) {
                hmb hmbVar2 = new hmb(context, null, 1, krdVar);
                hmbVar2.d.setText(qo6.M0(2131747736, null));
                hmbVar2.e.setText(qo6.M0(2131745369, null));
                hmbVar2.a.setTranslationY(an.M(24.0f));
                hmbVar = hmbVar2;
            } else if (i == 6) {
                View xodVar = new xod(context, krdVar);
                xodVar.setBackgroundColor(-15921907);
                hmbVar = xodVar;
            } else {
                if (i == 7) {
                    hodVar = new hod(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    hodVar = new hod(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    hmbVar = new g6b(context, krdVar);
                } else {
                    hmbVar = new ga2(context, (byte) 26);
                }
                hmbVar = hodVar;
            }
        }
        return new pp9(hmbVar);
    }
}
