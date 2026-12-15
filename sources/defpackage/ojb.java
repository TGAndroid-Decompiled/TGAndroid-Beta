package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ojb extends oa {
    public final Context d;
    public final yxb e;
    public final mjb f;
    public dg9 h;
    public final sjb n;

    public ojb(sjb sjbVar, Context context, yxb yxbVar, mjb mjbVar, se8 se8Var) {
        this.n = sjbVar;
        this.d = context;
        this.e = yxbVar;
        this.f = mjbVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
            return ((ijb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        ijb ijbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        sjb sjbVar = this.n;
        yjb yjbVar = sjbVar.a0;
        ArrayList arrayList = sjbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            ijb ijbVar2 = (ijb) arrayList.get(i);
            int i5 = eh9Var.f;
            View view = eh9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                ijbVar = (ijb) arrayList.get(i6);
            } else {
                ijbVar = null;
            }
            if (ijbVar != null && ((i4 = ijbVar.a) == i5 || (i4 == 9 && ijbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                xjb xjbVar = (xjb) view;
                boolean z3 = ijbVar2.n;
                xjbVar.d(z3, !z3);
                byte b = ijbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    xjbVar.e(b, ijbVar2.j, ijbVar2.g);
                    xjbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = ijbVar2.g;
                    if (user != null) {
                        xjbVar.setUser(user);
                        if (ijbVar2.l && !ijbVar2.k) {
                            f = 0.5f;
                        }
                        xjbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = ijbVar2.h;
                        if (chat != null) {
                            int i7 = yjb.T1;
                            xjbVar.a(yjbVar.E0(chat), chat);
                        }
                    }
                }
                if (!ijbVar2.k && !ijbVar2.l) {
                    z2 = false;
                }
                xjbVar.c(z2, false);
                xjbVar.setDivider(z);
                xjbVar.setRedCheckbox(ijbVar2.m);
                xjbVar.w = yjbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                } else if (i5 == -1) {
                    if (ijbVar2.o > 0) {
                        dg9 dg9Var = this.h;
                        if (dg9Var != null && dg9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + sjbVar.U;
                        } else {
                            i3 = bm.q.y;
                        }
                        i2 = Math.max(i3 - ijbVar2.o, bm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = ijbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (bm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new qg9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new qg9(-1, Math.min(bm.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    hjb hjbVar = (hjb) view;
                    CharSequence charSequence = ijbVar2.e;
                    CharSequence charSequence2 = ijbVar2.f;
                    hjbVar.a.setText(charSequence);
                    hjbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    hjb hjbVar2 = (hjb) view;
                    hjbVar2.a.setText(ijbVar2.e);
                    hjbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((wcb) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    mvb mvbVar = (mvb) view;
                    if (ijbVar2.e == null) {
                        mvbVar.setFixedSize(12);
                        mvbVar.setText(null);
                        return;
                    }
                    mvbVar.setFixedSize(0);
                    mvbVar.setText(ijbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = ijbVar2.c;
                    if (b2 == 0) {
                        ((wub) view).l(ijbVar2.e, yjbVar.s1, z);
                    } else if (b2 == 1) {
                        ((wub) view).l(ijbVar2.e, yjbVar.t1, z);
                    } else if (b2 == 2) {
                        ((wub) view).l(ijbVar2.e, yjbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = ijbVar2.d;
                    if (bitmapDrawable != null) {
                        ((wub) view).v(ijbVar2.e, bitmapDrawable, z);
                    } else {
                        ((wub) view).q(ijbVar2.e, ijbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((vl5) view).setText(ijbVar2.e);
                } else if (i5 == 10) {
                    int i8 = yjb.T1;
                    int f2 = (int) lj7.s1(yjbVar.a).n4.Q1.f();
                    int[] a = rwa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(yjbVar.x1, f2, 0);
                    jja jjaVar = new jja((byte) 20);
                    qwa qwaVar = new qwa();
                    qwaVar.c = a;
                    qwaVar.d = (byte) 20;
                    qwaVar.e = jjaVar;
                    ((rwa) view).d(j, qwaVar, new hp9(this, (byte) 19));
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wubVar;
        wcb wcbVar;
        Context context = this.d;
        if (i == -1) {
            wcbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            wcbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            wcbVar = view2;
        } else {
            yxb yxbVar = this.e;
            if (i == 3) {
                wcbVar = new xjb(context, yxbVar);
            } else if (i == 4) {
                wcbVar = new hjb(yxbVar, context, true);
            } else if (i == 11) {
                wcbVar = new hjb(yxbVar, context, false);
            } else if (i == 8) {
                View vl5Var = new vl5(context, yxbVar);
                ezb.h(cyb.b5, yxbVar, vl5Var);
                wcbVar = vl5Var;
            } else if (i == 5) {
                wcb wcbVar2 = new wcb(context, null, 1, yxbVar);
                wcbVar2.d.setText(hi6.M0(2131747813, null));
                wcbVar2.e.setText(hi6.M0(2131745447, null));
                wcbVar2.a.setTranslationY(bm.M(24.0f));
                wcbVar = wcbVar2;
            } else if (i == 6) {
                View mvbVar = new mvb(context, yxbVar);
                mvbVar.setBackgroundColor(-15921907);
                wcbVar = mvbVar;
            } else {
                if (i == 7) {
                    wubVar = new wub(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    wubVar = new wub(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    wcbVar = new rwa(context, yxbVar);
                } else {
                    wcbVar = new n82(context, (byte) 26);
                }
                wcbVar = wubVar;
            }
        }
        return new eh9(wcbVar);
    }
}
