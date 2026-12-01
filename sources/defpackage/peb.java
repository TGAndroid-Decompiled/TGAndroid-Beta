package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class peb extends ka {
    public final Context d;
    public final atb e;
    public final neb f;
    public ub9 h;
    public final ueb n;

    public peb(ueb uebVar, Context context, atb atbVar, neb nebVar, ka8 ka8Var) {
        this.n = uebVar;
        this.d = context;
        this.e = atbVar;
        this.f = nebVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
            return ((jeb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        jeb jebVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        ueb uebVar = this.n;
        zeb zebVar = uebVar.a0;
        ArrayList arrayList = uebVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            jeb jebVar2 = (jeb) arrayList.get(i);
            int i5 = zc9Var.f;
            View view = zc9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                jebVar = (jeb) arrayList.get(i6);
            } else {
                jebVar = null;
            }
            if (jebVar != null && ((i4 = jebVar.a) == i5 || (i4 == 9 && jebVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                yeb yebVar = (yeb) view;
                boolean z3 = jebVar2.n;
                yebVar.d(z3, !z3);
                byte b = jebVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    yebVar.e(b, jebVar2.j, jebVar2.g);
                    yebVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = jebVar2.g;
                    if (user != null) {
                        yebVar.setUser(user);
                        if (jebVar2.l && !jebVar2.k) {
                            f = 0.5f;
                        }
                        yebVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = jebVar2.h;
                        if (chat != null) {
                            int i7 = zeb.T1;
                            yebVar.a(zebVar.E0(chat), chat);
                        }
                    }
                }
                if (!jebVar2.k && !jebVar2.l) {
                    z2 = false;
                }
                yebVar.c(z2, false);
                yebVar.setDivider(z);
                yebVar.setRedCheckbox(jebVar2.m);
                yebVar.w = zebVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new lc9(-1, gl.M(56.0f)));
                } else if (i5 == -1) {
                    if (jebVar2.o > 0) {
                        ub9 ub9Var = this.h;
                        if (ub9Var != null && ub9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + uebVar.U;
                        } else {
                            i3 = gl.q.y;
                        }
                        i2 = Math.max(i3 - jebVar2.o, gl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = jebVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (gl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new lc9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new lc9(-1, Math.min(gl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    ieb iebVar = (ieb) view;
                    CharSequence charSequence = jebVar2.e;
                    CharSequence charSequence2 = jebVar2.f;
                    iebVar.a.setText(charSequence);
                    iebVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    ieb iebVar2 = (ieb) view;
                    iebVar2.a.setText(jebVar2.e);
                    iebVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((a8b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    nqb nqbVar = (nqb) view;
                    if (jebVar2.e == null) {
                        nqbVar.setFixedSize(12);
                        nqbVar.setText(null);
                        return;
                    }
                    nqbVar.setFixedSize(0);
                    nqbVar.setText(jebVar2.e);
                } else if (i5 == 7) {
                    byte b2 = jebVar2.c;
                    if (b2 == 0) {
                        ((xpb) view).l(jebVar2.e, zebVar.s1, z);
                    } else if (b2 == 1) {
                        ((xpb) view).l(jebVar2.e, zebVar.t1, z);
                    } else if (b2 == 2) {
                        ((xpb) view).l(jebVar2.e, zebVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = jebVar2.d;
                    if (bitmapDrawable != null) {
                        ((xpb) view).v(jebVar2.e, bitmapDrawable, z);
                    } else {
                        ((xpb) view).q(jebVar2.e, jebVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((li5) view).setText(jebVar2.e);
                } else if (i5 == 10) {
                    int i8 = zeb.T1;
                    int f2 = (int) fg7.s1(zebVar.a).l4.Q1.f();
                    int[] a = bsa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(zebVar.x1, f2, 0);
                    wka wkaVar = new wka((byte) 14);
                    asa asaVar = new asa();
                    asaVar.c = a;
                    asaVar.d = (byte) 20;
                    asaVar.e = wkaVar;
                    ((bsa) view).d(j, asaVar, new lm9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View xpbVar;
        a8b a8bVar;
        Context context = this.d;
        if (i == -1) {
            a8bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            a8bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            a8bVar = view2;
        } else {
            atb atbVar = this.e;
            if (i == 3) {
                a8bVar = new yeb(context, atbVar);
            } else if (i == 4) {
                a8bVar = new ieb(atbVar, context, true);
            } else if (i == 11) {
                a8bVar = new ieb(atbVar, context, false);
            } else if (i == 8) {
                View li5Var = new li5(context, atbVar);
                cub.h(etb.h5, atbVar, li5Var);
                a8bVar = li5Var;
            } else if (i == 5) {
                a8b a8bVar2 = new a8b(context, null, 1, atbVar);
                a8bVar2.d.setText(ue6.M0(2131747888, null));
                a8bVar2.e.setText(ue6.M0(2131745525, null));
                a8bVar2.a.setTranslationY(gl.M(24.0f));
                a8bVar = a8bVar2;
            } else if (i == 6) {
                View nqbVar = new nqb(context, atbVar);
                nqbVar.setBackgroundColor(-15921907);
                a8bVar = nqbVar;
            } else {
                if (i == 7) {
                    xpbVar = new xpb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    xpbVar = new xpb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    a8bVar = new bsa(context, atbVar);
                } else {
                    a8bVar = new u72(context, (byte) 26);
                }
                a8bVar = xpbVar;
            }
        }
        return new zc9(a8bVar);
    }
}
