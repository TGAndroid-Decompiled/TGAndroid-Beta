package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class lrb extends oa {
    public final Context d;
    public final f6c e;
    public final jrb f;
    public bn9 h;
    public final prb n;

    public lrb(prb prbVar, Context context, f6c f6cVar, jrb jrbVar, ll8 ll8Var) {
        this.n = prbVar;
        this.d = context;
        this.e = f6cVar;
        this.f = jrbVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
            return ((erb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        erb erbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        prb prbVar = this.n;
        urb urbVar = prbVar.d0;
        ArrayList arrayList = prbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            erb erbVar2 = (erb) arrayList.get(i);
            int i5 = co9Var.f;
            View view = co9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                erbVar = (erb) arrayList.get(i6);
            } else {
                erbVar = null;
            }
            if (erbVar != null && ((i4 = erbVar.a) == i5 || (i4 == 9 && erbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                trb trbVar = (trb) view;
                boolean z3 = erbVar2.n;
                trbVar.d(z3, !z3);
                byte b = erbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    trbVar.e(b, erbVar2.j, erbVar2.g);
                    trbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = erbVar2.g;
                    if (user != null) {
                        trbVar.setUser(user);
                        if (erbVar2.l && !erbVar2.k) {
                            f = 0.5f;
                        }
                        trbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = erbVar2.h;
                        if (chat != null) {
                            int i7 = urb.W1;
                            trbVar.a(urbVar.E0(chat), chat);
                        }
                    }
                }
                if (!erbVar2.k && !erbVar2.l) {
                    z2 = false;
                }
                trbVar.c(z2, false);
                trbVar.setDivider(z);
                trbVar.setRedCheckbox(erbVar2.m);
                trbVar.w = urbVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new on9(-1, cm.M(56.0f)));
                } else if (i5 == -1) {
                    if (erbVar2.o > 0) {
                        bn9 bn9Var = this.h;
                        if (bn9Var != null && bn9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + prbVar.a0;
                        } else {
                            i3 = cm.q.y;
                        }
                        i2 = Math.max(i3 - erbVar2.o, cm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = erbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (cm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new on9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new on9(-1, Math.min(cm.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    drb drbVar = (drb) view;
                    CharSequence charSequence = erbVar2.e;
                    CharSequence charSequence2 = erbVar2.f;
                    drbVar.a.setText(charSequence);
                    drbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    drb drbVar2 = (drb) view;
                    drbVar2.a.setText(erbVar2.e);
                    drbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((rkb) view).b.getImageReceiver().v0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    r3c r3cVar = (r3c) view;
                    if (erbVar2.e == null) {
                        r3cVar.setFixedSize(12);
                        r3cVar.setText(null);
                        return;
                    }
                    r3cVar.setFixedSize(0);
                    r3cVar.setText(erbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = erbVar2.c;
                    if (b2 == 0) {
                        ((b3c) view).l(erbVar2.e, urbVar.v1, z);
                    } else if (b2 == 1) {
                        ((b3c) view).l(erbVar2.e, urbVar.w1, z);
                    } else if (b2 == 2) {
                        ((b3c) view).l(erbVar2.e, urbVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = erbVar2.d;
                    if (bitmapDrawable != null) {
                        ((b3c) view).v(erbVar2.e, bitmapDrawable, z);
                    } else {
                        ((b3c) view).q(erbVar2.e, erbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((qq5) view).setText(erbVar2.e);
                } else if (i5 == 10) {
                    int i8 = urb.W1;
                    int f2 = (int) ep7.s1(urbVar.a).q4.R1.f();
                    int[] a = q4b.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(urbVar.A1, f2, 0);
                    ffa ffaVar = new ffa((byte) 25);
                    p4b p4bVar = new p4b();
                    p4bVar.c = a;
                    p4bVar.d = (byte) 20;
                    p4bVar.e = ffaVar;
                    ((q4b) view).d(j, p4bVar, new nx9(this, (byte) 18));
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View b3cVar;
        rkb rkbVar;
        Context context = this.d;
        if (i == -1) {
            rkbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            rkbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            rkbVar = view2;
        } else {
            f6c f6cVar = this.e;
            if (i == 3) {
                rkbVar = new trb(context, f6cVar);
            } else if (i == 4) {
                rkbVar = new drb(f6cVar, context, true);
            } else if (i == 11) {
                rkbVar = new drb(f6cVar, context, false);
            } else if (i == 8) {
                View qq5Var = new qq5(context, f6cVar);
                m7c.h(j6c.b5, f6cVar, qq5Var);
                rkbVar = qq5Var;
            } else if (i == 5) {
                rkb rkbVar2 = new rkb(context, null, 1, f6cVar);
                rkbVar2.d.setText(on6.M0(2131747777, null));
                rkbVar2.e.setText(on6.M0(2131745411, null));
                rkbVar2.a.setTranslationY(cm.M(24.0f));
                rkbVar = rkbVar2;
            } else if (i == 6) {
                View r3cVar = new r3c(context, f6cVar);
                r3cVar.setBackgroundColor(-15921907);
                rkbVar = r3cVar;
            } else {
                if (i == 7) {
                    b3cVar = new b3c(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    b3cVar = new b3c(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    rkbVar = new q4b(context, f6cVar);
                } else {
                    rkbVar = new q92(context, (byte) 26);
                }
                rkbVar = b3cVar;
            }
        }
        return new co9(rkbVar);
    }
}
