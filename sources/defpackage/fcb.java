package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class fcb extends ka {
    public final Context d;
    public final kqb e;
    public final dcb f;
    public l99 h;
    public final jcb n;

    public fcb(jcb jcbVar, Context context, kqb kqbVar, dcb dcbVar, z78 z78Var) {
        this.n = jcbVar;
        this.d = context;
        this.e = kqbVar;
        this.f = dcbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if ((i != 3 || !this.n.a0.z1) && i != 7 && i != 9 && i != 10) {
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
            return ((zbb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        zbb zbbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        jcb jcbVar = this.n;
        ocb ocbVar = jcbVar.a0;
        ArrayList arrayList = jcbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            zbb zbbVar2 = (zbb) arrayList.get(i);
            int i5 = na9Var.f;
            View view = na9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                zbbVar = (zbb) arrayList.get(i6);
            } else {
                zbbVar = null;
            }
            if (zbbVar != null && ((i4 = zbbVar.a) == i5 || (i4 == 9 && zbbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                ncb ncbVar = (ncb) view;
                boolean z3 = zbbVar2.n;
                ncbVar.d(z3, !z3);
                byte b = zbbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    ncbVar.e(b, zbbVar2.j, zbbVar2.g);
                    ncbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = zbbVar2.g;
                    if (user != null) {
                        ncbVar.setUser(user);
                        if (zbbVar2.l && !zbbVar2.k) {
                            f = 0.5f;
                        }
                        ncbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = zbbVar2.h;
                        if (chat != null) {
                            int i7 = ocb.X1;
                            ncbVar.a(ocbVar.K0(chat), chat);
                        }
                    }
                }
                if (!zbbVar2.k && !zbbVar2.l) {
                    z2 = false;
                }
                ncbVar.c(z2, false);
                ncbVar.setDivider(z);
                ncbVar.setRedCheckbox(zbbVar2.m);
                ncbVar.w = ocbVar.z1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new z99(-1, gl.M(56.0f)));
                } else if (i5 == -1) {
                    if (zbbVar2.o > 0) {
                        l99 l99Var = this.h;
                        if (l99Var != null && l99Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + jcbVar.U;
                        } else {
                            i3 = gl.q.y;
                        }
                        i2 = Math.max(i3 - zbbVar2.o, gl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = zbbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (gl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new z99(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new z99(-1, Math.min(gl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    ybb ybbVar = (ybb) view;
                    CharSequence charSequence = zbbVar2.e;
                    CharSequence charSequence2 = zbbVar2.f;
                    ybbVar.a.setText(charSequence);
                    ybbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    ybb ybbVar2 = (ybb) view;
                    ybbVar2.a.setText(zbbVar2.e);
                    ybbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((o5b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    xnb xnbVar = (xnb) view;
                    if (zbbVar2.e == null) {
                        xnbVar.setFixedSize(12);
                        xnbVar.setText(null);
                        return;
                    }
                    xnbVar.setFixedSize(0);
                    xnbVar.setText(zbbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = zbbVar2.c;
                    if (b2 == 0) {
                        ((hnb) view).l(zbbVar2.e, ocbVar.w1, z);
                    } else if (b2 == 1) {
                        ((hnb) view).l(zbbVar2.e, ocbVar.x1, z);
                    } else if (b2 == 2) {
                        ((hnb) view).l(zbbVar2.e, ocbVar.v1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = zbbVar2.d;
                    if (bitmapDrawable != null) {
                        ((hnb) view).v(zbbVar2.e, bitmapDrawable, z);
                    } else {
                        ((hnb) view).q(zbbVar2.e, zbbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((kg5) view).setText(zbbVar2.e);
                } else if (i5 == 10) {
                    int i8 = ocb.X1;
                    int f2 = (int) ce7.s1(ocbVar.a).l4.P1.f();
                    int[] a = opa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(ocbVar.B1, f2, 0);
                    p0b p0bVar = new p0b((byte) 3);
                    npa npaVar = new npa();
                    npaVar.c = a;
                    npaVar.d = (byte) 20;
                    npaVar.e = p0bVar;
                    ((opa) view).d(j, npaVar, new ak9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View hnbVar;
        o5b o5bVar;
        Context context = this.d;
        if (i == -1) {
            o5bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            o5bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            o5bVar = view2;
        } else {
            kqb kqbVar = this.e;
            if (i == 3) {
                o5bVar = new ncb(context, kqbVar);
            } else if (i == 4) {
                o5bVar = new ybb(kqbVar, context, true);
            } else if (i == 11) {
                o5bVar = new ybb(kqbVar, context, false);
            } else if (i == 8) {
                View kg5Var = new kg5(context, kqbVar);
                nrb.h(pqb.h5, kqbVar, kg5Var);
                o5bVar = kg5Var;
            } else if (i == 5) {
                o5b o5bVar2 = new o5b(context, null, 1, kqbVar);
                o5bVar2.d.setText(sc6.M0(2131747890, null));
                o5bVar2.e.setText(sc6.M0(2131745527, null));
                o5bVar2.a.setTranslationY(gl.M(24.0f));
                o5bVar = o5bVar2;
            } else if (i == 6) {
                View xnbVar = new xnb(context, kqbVar);
                xnbVar.setBackgroundColor(-15921907);
                o5bVar = xnbVar;
            } else {
                if (i == 7) {
                    hnbVar = new hnb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    hnbVar = new hnb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    o5bVar = new opa(context, kqbVar);
                } else {
                    o5bVar = new z62(context, (byte) 26);
                }
                o5bVar = hnbVar;
            }
        }
        return new na9(o5bVar);
    }
}
