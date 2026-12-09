package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class bib extends oa {
    public final Context d;
    public final iwb e;
    public final zhb f;
    public hf9 h;
    public final fib n;

    public bib(fib fibVar, Context context, iwb iwbVar, zhb zhbVar, vd8 vd8Var) {
        this.n = fibVar;
        this.d = context;
        this.e = iwbVar;
        this.f = zhbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
            return ((uhb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        uhb uhbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        fib fibVar = this.n;
        kib kibVar = fibVar.a0;
        ArrayList arrayList = fibVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            uhb uhbVar2 = (uhb) arrayList.get(i);
            int i5 = ig9Var.f;
            View view = ig9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                uhbVar = (uhb) arrayList.get(i6);
            } else {
                uhbVar = null;
            }
            if (uhbVar != null && ((i4 = uhbVar.a) == i5 || (i4 == 9 && uhbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                jib jibVar = (jib) view;
                boolean z3 = uhbVar2.n;
                jibVar.d(z3, !z3);
                byte b = uhbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    jibVar.e(b, uhbVar2.j, uhbVar2.g);
                    jibVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = uhbVar2.g;
                    if (user != null) {
                        jibVar.setUser(user);
                        if (uhbVar2.l && !uhbVar2.k) {
                            f = 0.5f;
                        }
                        jibVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = uhbVar2.h;
                        if (chat != null) {
                            int i7 = kib.T1;
                            jibVar.a(kibVar.E0(chat), chat);
                        }
                    }
                }
                if (!uhbVar2.k && !uhbVar2.l) {
                    z2 = false;
                }
                jibVar.c(z2, false);
                jibVar.setDivider(z);
                jibVar.setRedCheckbox(uhbVar2.m);
                jibVar.w = kibVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                } else if (i5 == -1) {
                    if (uhbVar2.o > 0) {
                        hf9 hf9Var = this.h;
                        if (hf9Var != null && hf9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + fibVar.U;
                        } else {
                            i3 = bm.q.y;
                        }
                        i2 = Math.max(i3 - uhbVar2.o, bm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = uhbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (bm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new uf9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new uf9(-1, Math.min(bm.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    thb thbVar = (thb) view;
                    CharSequence charSequence = uhbVar2.e;
                    CharSequence charSequence2 = uhbVar2.f;
                    thbVar.a.setText(charSequence);
                    thbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    thb thbVar2 = (thb) view;
                    thbVar2.a.setText(uhbVar2.e);
                    thbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((kbb) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    wtb wtbVar = (wtb) view;
                    if (uhbVar2.e == null) {
                        wtbVar.setFixedSize(12);
                        wtbVar.setText(null);
                        return;
                    }
                    wtbVar.setFixedSize(0);
                    wtbVar.setText(uhbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = uhbVar2.c;
                    if (b2 == 0) {
                        ((gtb) view).l(uhbVar2.e, kibVar.s1, z);
                    } else if (b2 == 1) {
                        ((gtb) view).l(uhbVar2.e, kibVar.t1, z);
                    } else if (b2 == 2) {
                        ((gtb) view).l(uhbVar2.e, kibVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = uhbVar2.d;
                    if (bitmapDrawable != null) {
                        ((gtb) view).v(uhbVar2.e, bitmapDrawable, z);
                    } else {
                        ((gtb) view).q(uhbVar2.e, uhbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((zk5) view).setText(uhbVar2.e);
                } else if (i5 == 10) {
                    int i8 = kib.T1;
                    int f2 = (int) xi7.s1(kibVar.a).n4.S1.f();
                    int[] a = mva.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(kibVar.x1, f2, 0);
                    zma zmaVar = new zma((byte) 17);
                    lva lvaVar = new lva();
                    lvaVar.c = a;
                    lvaVar.d = (byte) 20;
                    lvaVar.e = zmaVar;
                    ((mva) view).d(j, lvaVar, new xx9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View gtbVar;
        kbb kbbVar;
        Context context = this.d;
        if (i == -1) {
            kbbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            kbbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            kbbVar = view2;
        } else {
            iwb iwbVar = this.e;
            if (i == 3) {
                kbbVar = new jib(context, iwbVar);
            } else if (i == 4) {
                kbbVar = new thb(iwbVar, context, true);
            } else if (i == 11) {
                kbbVar = new thb(iwbVar, context, false);
            } else if (i == 8) {
                View zk5Var = new zk5(context, iwbVar);
                lxb.h(nwb.h5, iwbVar, zk5Var);
                kbbVar = zk5Var;
            } else if (i == 5) {
                kbb kbbVar2 = new kbb(context, null, 1, iwbVar);
                kbbVar2.d.setText(kh6.M0(2131747837, null));
                kbbVar2.e.setText(kh6.M0(2131745471, null));
                kbbVar2.a.setTranslationY(bm.M(24.0f));
                kbbVar = kbbVar2;
            } else if (i == 6) {
                View wtbVar = new wtb(context, iwbVar);
                wtbVar.setBackgroundColor(-15921907);
                kbbVar = wtbVar;
            } else {
                if (i == 7) {
                    gtbVar = new gtb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    gtbVar = new gtb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    kbbVar = new mva(context, iwbVar);
                } else {
                    kbbVar = new q82(context, (byte) 26);
                }
                kbbVar = gtbVar;
            }
        }
        return new ig9(kbbVar);
    }
}
