package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ldb extends la {
    public final Context d;
    public final trb e;
    public final jdb f;
    public ra9 h;
    public final pdb n;

    public ldb(pdb pdbVar, Context context, trb trbVar, jdb jdbVar, g98 g98Var) {
        this.n = pdbVar;
        this.d = context;
        this.e = trbVar;
        this.f = jdbVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
            return ((fdb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        fdb fdbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        pdb pdbVar = this.n;
        udb udbVar = pdbVar.a0;
        ArrayList arrayList = pdbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            fdb fdbVar2 = (fdb) arrayList.get(i);
            int i5 = ub9Var.f;
            View view = ub9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                fdbVar = (fdb) arrayList.get(i6);
            } else {
                fdbVar = null;
            }
            if (fdbVar != null && ((i4 = fdbVar.a) == i5 || (i4 == 9 && fdbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                tdb tdbVar = (tdb) view;
                boolean z3 = fdbVar2.n;
                tdbVar.d(z3, !z3);
                byte b = fdbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    tdbVar.e(b, fdbVar2.j, fdbVar2.g);
                    tdbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = fdbVar2.g;
                    if (user != null) {
                        tdbVar.setUser(user);
                        if (fdbVar2.l && !fdbVar2.k) {
                            f = 0.5f;
                        }
                        tdbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = fdbVar2.h;
                        if (chat != null) {
                            int i7 = udb.X1;
                            tdbVar.a(udbVar.K0(chat), chat);
                        }
                    }
                }
                if (!fdbVar2.k && !fdbVar2.l) {
                    z2 = false;
                }
                tdbVar.c(z2, false);
                tdbVar.setDivider(z);
                tdbVar.setRedCheckbox(fdbVar2.m);
                tdbVar.w = udbVar.z1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                } else if (i5 == -1) {
                    if (fdbVar2.o > 0) {
                        ra9 ra9Var = this.h;
                        if (ra9Var != null && ra9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + pdbVar.U;
                        } else {
                            i3 = hl.q.y;
                        }
                        i2 = Math.max(i3 - fdbVar2.o, hl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = fdbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (hl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new gb9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new gb9(-1, Math.min(hl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    edb edbVar = (edb) view;
                    CharSequence charSequence = fdbVar2.e;
                    CharSequence charSequence2 = fdbVar2.f;
                    edbVar.a.setText(charSequence);
                    edbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    edb edbVar2 = (edb) view;
                    edbVar2.a.setText(fdbVar2.e);
                    edbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((u6b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    fpb fpbVar = (fpb) view;
                    if (fdbVar2.e == null) {
                        fpbVar.setFixedSize(12);
                        fpbVar.setText(null);
                        return;
                    }
                    fpbVar.setFixedSize(0);
                    fpbVar.setText(fdbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = fdbVar2.c;
                    if (b2 == 0) {
                        ((pob) view).l(fdbVar2.e, udbVar.w1, z);
                    } else if (b2 == 1) {
                        ((pob) view).l(fdbVar2.e, udbVar.x1, z);
                    } else if (b2 == 2) {
                        ((pob) view).l(fdbVar2.e, udbVar.v1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = fdbVar2.d;
                    if (bitmapDrawable != null) {
                        ((pob) view).v(fdbVar2.e, bitmapDrawable, z);
                    } else {
                        ((pob) view).q(fdbVar2.e, fdbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((oh5) view).setText(fdbVar2.e);
                } else if (i5 == 10) {
                    int i8 = udb.X1;
                    int f2 = (int) ef7.s1(udbVar.a).l4.Q1.f();
                    int[] a = wqa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(udbVar.B1, f2, 0);
                    qja qjaVar = new qja((byte) 14);
                    vqa vqaVar = new vqa();
                    vqaVar.c = a;
                    vqaVar.d = (byte) 20;
                    vqaVar.e = qjaVar;
                    ((wqa) view).d(j, vqaVar, new hl9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View pobVar;
        u6b u6bVar;
        Context context = this.d;
        if (i == -1) {
            u6bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            u6bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            u6bVar = view2;
        } else {
            trb trbVar = this.e;
            if (i == 3) {
                u6bVar = new tdb(context, trbVar);
            } else if (i == 4) {
                u6bVar = new edb(trbVar, context, true);
            } else if (i == 11) {
                u6bVar = new edb(trbVar, context, false);
            } else if (i == 8) {
                View oh5Var = new oh5(context, trbVar);
                vsb.h(xrb.h5, trbVar, oh5Var);
                u6bVar = oh5Var;
            } else if (i == 5) {
                u6b u6bVar2 = new u6b(context, null, 1, trbVar);
                u6bVar2.d.setText(xd6.M0(2131747890, null));
                u6bVar2.e.setText(xd6.M0(2131745527, null));
                u6bVar2.a.setTranslationY(hl.M(24.0f));
                u6bVar = u6bVar2;
            } else if (i == 6) {
                View fpbVar = new fpb(context, trbVar);
                fpbVar.setBackgroundColor(-15921907);
                u6bVar = fpbVar;
            } else {
                if (i == 7) {
                    pobVar = new pob(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pobVar = new pob(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    u6bVar = new wqa(context, trbVar);
                } else {
                    u6bVar = new a72(context, (byte) 26);
                }
                u6bVar = pobVar;
            }
        }
        return new ub9(u6bVar);
    }
}
