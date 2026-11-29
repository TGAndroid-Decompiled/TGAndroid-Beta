package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class mcb extends la {
    public final Context d;
    public final wqb e;
    public final kcb f;
    public u99 h;
    public final rcb n;

    public mcb(rcb rcbVar, Context context, wqb wqbVar, kcb kcbVar, k88 k88Var) {
        this.n = rcbVar;
        this.d = context;
        this.e = wqbVar;
        this.f = kcbVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
            return ((gcb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        gcb gcbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        rcb rcbVar = this.n;
        wcb wcbVar = rcbVar.a0;
        ArrayList arrayList = rcbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            gcb gcbVar2 = (gcb) arrayList.get(i);
            int i5 = xa9Var.f;
            View view = xa9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                gcbVar = (gcb) arrayList.get(i6);
            } else {
                gcbVar = null;
            }
            if (gcbVar != null && ((i4 = gcbVar.a) == i5 || (i4 == 9 && gcbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                vcb vcbVar = (vcb) view;
                boolean z3 = gcbVar2.n;
                vcbVar.d(z3, !z3);
                byte b = gcbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    vcbVar.e(b, gcbVar2.j, gcbVar2.g);
                    vcbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = gcbVar2.g;
                    if (user != null) {
                        vcbVar.setUser(user);
                        if (gcbVar2.l && !gcbVar2.k) {
                            f = 0.5f;
                        }
                        vcbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = gcbVar2.h;
                        if (chat != null) {
                            int i7 = wcb.X1;
                            vcbVar.a(wcbVar.K0(chat), chat);
                        }
                    }
                }
                if (!gcbVar2.k && !gcbVar2.l) {
                    z2 = false;
                }
                vcbVar.c(z2, false);
                vcbVar.setDivider(z);
                vcbVar.setRedCheckbox(gcbVar2.m);
                vcbVar.w = wcbVar.z1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                } else if (i5 == -1) {
                    if (gcbVar2.o > 0) {
                        u99 u99Var = this.h;
                        if (u99Var != null && u99Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + rcbVar.U;
                        } else {
                            i3 = hm.q.y;
                        }
                        i2 = Math.max(i3 - gcbVar2.o, hm.L(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = gcbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (hm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new ja9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new ja9(-1, Math.min(hm.L(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    fcb fcbVar = (fcb) view;
                    CharSequence charSequence = gcbVar2.e;
                    CharSequence charSequence2 = gcbVar2.f;
                    fcbVar.a.setText(charSequence);
                    fcbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    fcb fcbVar2 = (fcb) view;
                    fcbVar2.a.setText(gcbVar2.e);
                    fcbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((v5b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    job jobVar = (job) view;
                    if (gcbVar2.e == null) {
                        jobVar.setFixedSize(12);
                        jobVar.setText(null);
                        return;
                    }
                    jobVar.setFixedSize(0);
                    jobVar.setText(gcbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = gcbVar2.c;
                    if (b2 == 0) {
                        ((tnb) view).l(gcbVar2.e, wcbVar.w1, z);
                    } else if (b2 == 1) {
                        ((tnb) view).l(gcbVar2.e, wcbVar.x1, z);
                    } else if (b2 == 2) {
                        ((tnb) view).l(gcbVar2.e, wcbVar.v1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = gcbVar2.d;
                    if (bitmapDrawable != null) {
                        ((tnb) view).v(gcbVar2.e, bitmapDrawable, z);
                    } else {
                        ((tnb) view).q(gcbVar2.e, gcbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((fh5) view).setText(gcbVar2.e);
                } else if (i5 == 10) {
                    int i8 = wcb.X1;
                    int f2 = (int) ye7.t1(wcbVar.a).m4.P1.f();
                    int[] a = xpa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(wcbVar.B1, f2, 0);
                    vpa vpaVar = new vpa((byte) 9);
                    wpa wpaVar = new wpa();
                    wpaVar.c = a;
                    wpaVar.d = (byte) 20;
                    wpaVar.e = vpaVar;
                    ((xpa) view).d(j, wpaVar, new kk9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View tnbVar;
        v5b v5bVar;
        Context context = this.d;
        if (i == -1) {
            v5bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            v5bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            v5bVar = view2;
        } else {
            wqb wqbVar = this.e;
            if (i == 3) {
                v5bVar = new vcb(context, wqbVar);
            } else if (i == 4) {
                v5bVar = new fcb(wqbVar, context, true);
            } else if (i == 11) {
                v5bVar = new fcb(wqbVar, context, false);
            } else if (i == 8) {
                View fh5Var = new fh5(context, wqbVar);
                asb.h(brb.h5, wqbVar, fh5Var);
                v5bVar = fh5Var;
            } else if (i == 5) {
                v5b v5bVar2 = new v5b(context, null, 1, wqbVar);
                v5bVar2.d.setText(nd6.M0(2131747866, null));
                v5bVar2.e.setText(nd6.M0(2131745503, null));
                v5bVar2.a.setTranslationY(hm.L(24.0f));
                v5bVar = v5bVar2;
            } else if (i == 6) {
                View jobVar = new job(context, wqbVar);
                jobVar.setBackgroundColor(-15921907);
                v5bVar = jobVar;
            } else {
                if (i == 7) {
                    tnbVar = new tnb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    tnbVar = new tnb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    v5bVar = new xpa(context, wqbVar);
                } else {
                    v5bVar = new w72(context, (byte) 26);
                }
                v5bVar = tnbVar;
            }
        }
        return new xa9(v5bVar);
    }
}
