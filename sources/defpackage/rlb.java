package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class rlb extends oa {
    public final Context d;
    public final k0c e;
    public final plb f;
    public bi9 h;
    public final vlb n;

    public rlb(vlb vlbVar, Context context, k0c k0cVar, plb plbVar, jg8 jg8Var) {
        this.n = vlbVar;
        this.d = context;
        this.e = k0cVar;
        this.f = plbVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
            return ((llb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        llb llbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        vlb vlbVar = this.n;
        bmb bmbVar = vlbVar.a0;
        ArrayList arrayList = vlbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            llb llbVar2 = (llb) arrayList.get(i);
            int i5 = cj9Var.f;
            View view = cj9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                llbVar = (llb) arrayList.get(i6);
            } else {
                llbVar = null;
            }
            if (llbVar != null && ((i4 = llbVar.a) == i5 || (i4 == 9 && llbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                amb ambVar = (amb) view;
                boolean z3 = llbVar2.n;
                ambVar.d(z3, !z3);
                byte b = llbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    ambVar.e(b, llbVar2.j, llbVar2.g);
                    ambVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = llbVar2.g;
                    if (user != null) {
                        ambVar.setUser(user);
                        if (llbVar2.l && !llbVar2.k) {
                            f = 0.5f;
                        }
                        ambVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = llbVar2.h;
                        if (chat != null) {
                            int i7 = bmb.T1;
                            ambVar.a(bmbVar.F0(chat), chat);
                        }
                    }
                }
                if (!llbVar2.k && !llbVar2.l) {
                    z2 = false;
                }
                ambVar.c(z2, false);
                ambVar.setDivider(z);
                ambVar.setRedCheckbox(llbVar2.m);
                ambVar.w = bmbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                } else if (i5 == -1) {
                    if (llbVar2.o > 0) {
                        bi9 bi9Var = this.h;
                        if (bi9Var != null && bi9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + vlbVar.U;
                        } else {
                            i3 = bm.q.y;
                        }
                        i2 = Math.max(i3 - llbVar2.o, bm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = llbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (bm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new oi9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new oi9(-1, Math.min(bm.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    klb klbVar = (klb) view;
                    CharSequence charSequence = llbVar2.e;
                    CharSequence charSequence2 = llbVar2.f;
                    klbVar.a.setText(charSequence);
                    klbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    klb klbVar2 = (klb) view;
                    klbVar2.a.setText(llbVar2.e);
                    klbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((teb) view).b.getImageReceiver().u0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    wxb wxbVar = (wxb) view;
                    if (llbVar2.e == null) {
                        wxbVar.setFixedSize(12);
                        wxbVar.setText(null);
                        return;
                    }
                    wxbVar.setFixedSize(0);
                    wxbVar.setText(llbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = llbVar2.c;
                    if (b2 == 0) {
                        ((gxb) view).l(llbVar2.e, bmbVar.s1, z);
                    } else if (b2 == 1) {
                        ((gxb) view).l(llbVar2.e, bmbVar.t1, z);
                    } else if (b2 == 2) {
                        ((gxb) view).l(llbVar2.e, bmbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = llbVar2.d;
                    if (bitmapDrawable != null) {
                        ((gxb) view).v(llbVar2.e, bitmapDrawable, z);
                    } else {
                        ((gxb) view).q(llbVar2.e, llbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((jm5) view).setText(llbVar2.e);
                } else if (i5 == 10) {
                    int i8 = bmb.T1;
                    int f2 = (int) pk7.u1(bmbVar.a).n4.W1.f();
                    int[] a = tya.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(bmbVar.x1, f2, 0);
                    ila ilaVar = new ila((byte) 20);
                    sya syaVar = new sya();
                    syaVar.c = a;
                    syaVar.d = (byte) 20;
                    syaVar.e = ilaVar;
                    ((tya) view).d(j, syaVar, new gr9(this, (byte) 22));
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View gxbVar;
        teb tebVar;
        Context context = this.d;
        if (i == -1) {
            tebVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            tebVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            tebVar = view2;
        } else {
            k0c k0cVar = this.e;
            if (i == 3) {
                tebVar = new amb(context, k0cVar);
            } else if (i == 4) {
                tebVar = new klb(k0cVar, context, true);
            } else if (i == 11) {
                tebVar = new klb(k0cVar, context, false);
            } else if (i == 8) {
                View jm5Var = new jm5(context, k0cVar);
                r1c.h(p0c.b5, k0cVar, jm5Var);
                tebVar = jm5Var;
            } else if (i == 5) {
                teb tebVar2 = new teb(context, null, 1, k0cVar);
                tebVar2.d.setText(wi6.M0(2131747764, null));
                tebVar2.e.setText(wi6.M0(2131745397, null));
                tebVar2.a.setTranslationY(bm.M(24.0f));
                tebVar = tebVar2;
            } else if (i == 6) {
                View wxbVar = new wxb(context, k0cVar);
                wxbVar.setBackgroundColor(-15921907);
                tebVar = wxbVar;
            } else {
                if (i == 7) {
                    gxbVar = new gxb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    gxbVar = new gxb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    tebVar = new tya(context, k0cVar);
                } else {
                    tebVar = new i82(context, (byte) 26);
                }
                tebVar = gxbVar;
            }
        }
        return new cj9(tebVar);
    }
}
