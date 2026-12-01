package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class leb extends ka {
    public final Context d;
    public final vsb e;
    public final jeb f;
    public qb9 h;
    public final qeb n;

    public leb(qeb qebVar, Context context, vsb vsbVar, jeb jebVar, ga8 ga8Var) {
        this.n = qebVar;
        this.d = context;
        this.e = vsbVar;
        this.f = jebVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
            return ((feb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        feb febVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        qeb qebVar = this.n;
        veb vebVar = qebVar.a0;
        ArrayList arrayList = qebVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            feb febVar2 = (feb) arrayList.get(i);
            int i5 = vc9Var.f;
            View view = vc9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                febVar = (feb) arrayList.get(i6);
            } else {
                febVar = null;
            }
            if (febVar != null && ((i4 = febVar.a) == i5 || (i4 == 9 && febVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                ueb uebVar = (ueb) view;
                boolean z3 = febVar2.n;
                uebVar.d(z3, !z3);
                byte b = febVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    uebVar.e(b, febVar2.j, febVar2.g);
                    uebVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = febVar2.g;
                    if (user != null) {
                        uebVar.setUser(user);
                        if (febVar2.l && !febVar2.k) {
                            f = 0.5f;
                        }
                        uebVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = febVar2.h;
                        if (chat != null) {
                            int i7 = veb.T1;
                            uebVar.a(vebVar.E0(chat), chat);
                        }
                    }
                }
                if (!febVar2.k && !febVar2.l) {
                    z2 = false;
                }
                uebVar.c(z2, false);
                uebVar.setDivider(z);
                uebVar.setRedCheckbox(febVar2.m);
                uebVar.w = vebVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new hc9(-1, gl.M(56.0f)));
                } else if (i5 == -1) {
                    if (febVar2.o > 0) {
                        qb9 qb9Var = this.h;
                        if (qb9Var != null && qb9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + qebVar.U;
                        } else {
                            i3 = gl.q.y;
                        }
                        i2 = Math.max(i3 - febVar2.o, gl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = febVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (gl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new hc9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new hc9(-1, Math.min(gl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    eeb eebVar = (eeb) view;
                    CharSequence charSequence = febVar2.e;
                    CharSequence charSequence2 = febVar2.f;
                    eebVar.a.setText(charSequence);
                    eebVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    eeb eebVar2 = (eeb) view;
                    eebVar2.a.setText(febVar2.e);
                    eebVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((w7b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    iqb iqbVar = (iqb) view;
                    if (febVar2.e == null) {
                        iqbVar.setFixedSize(12);
                        iqbVar.setText(null);
                        return;
                    }
                    iqbVar.setFixedSize(0);
                    iqbVar.setText(febVar2.e);
                } else if (i5 == 7) {
                    byte b2 = febVar2.c;
                    if (b2 == 0) {
                        ((spb) view).l(febVar2.e, vebVar.s1, z);
                    } else if (b2 == 1) {
                        ((spb) view).l(febVar2.e, vebVar.t1, z);
                    } else if (b2 == 2) {
                        ((spb) view).l(febVar2.e, vebVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = febVar2.d;
                    if (bitmapDrawable != null) {
                        ((spb) view).v(febVar2.e, bitmapDrawable, z);
                    } else {
                        ((spb) view).q(febVar2.e, febVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((li5) view).setText(febVar2.e);
                } else if (i5 == 10) {
                    int i8 = veb.T1;
                    int f2 = (int) fg7.s1(vebVar.a).l4.Q1.f();
                    int[] a = xra.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(vebVar.x1, f2, 0);
                    ska skaVar = new ska((byte) 14);
                    wra wraVar = new wra();
                    wraVar.c = a;
                    wraVar.d = (byte) 20;
                    wraVar.e = skaVar;
                    ((xra) view).d(j, wraVar, new hm9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View spbVar;
        w7b w7bVar;
        Context context = this.d;
        if (i == -1) {
            w7bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            w7bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            w7bVar = view2;
        } else {
            vsb vsbVar = this.e;
            if (i == 3) {
                w7bVar = new ueb(context, vsbVar);
            } else if (i == 4) {
                w7bVar = new eeb(vsbVar, context, true);
            } else if (i == 11) {
                w7bVar = new eeb(vsbVar, context, false);
            } else if (i == 8) {
                View li5Var = new li5(context, vsbVar);
                xtb.h(zsb.h5, vsbVar, li5Var);
                w7bVar = li5Var;
            } else if (i == 5) {
                w7b w7bVar2 = new w7b(context, null, 1, vsbVar);
                w7bVar2.d.setText(ue6.M0(2131747890, null));
                w7bVar2.e.setText(ue6.M0(2131745527, null));
                w7bVar2.a.setTranslationY(gl.M(24.0f));
                w7bVar = w7bVar2;
            } else if (i == 6) {
                View iqbVar = new iqb(context, vsbVar);
                iqbVar.setBackgroundColor(-15921907);
                w7bVar = iqbVar;
            } else {
                if (i == 7) {
                    spbVar = new spb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    spbVar = new spb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    w7bVar = new xra(context, vsbVar);
                } else {
                    w7bVar = new u72(context, (byte) 26);
                }
                w7bVar = spbVar;
            }
        }
        return new vc9(w7bVar);
    }
}
