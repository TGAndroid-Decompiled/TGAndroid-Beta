package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ntb extends oa {
    public final Context d;
    public final h8c e;
    public final ltb f;
    public uo9 h;
    public final rtb n;

    public ntb(rtb rtbVar, Context context, h8c h8cVar, ltb ltbVar, xm8 xm8Var) {
        this.n = rtbVar;
        this.d = context;
        this.e = h8cVar;
        this.f = ltbVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
            return ((htb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        htb htbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        rtb rtbVar = this.n;
        wtb wtbVar = rtbVar.d0;
        ArrayList arrayList = rtbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            htb htbVar2 = (htb) arrayList.get(i);
            int i5 = vp9Var.f;
            View view = vp9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                htbVar = (htb) arrayList.get(i6);
            } else {
                htbVar = null;
            }
            if (htbVar != null && ((i4 = htbVar.a) == i5 || (i4 == 9 && htbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                vtb vtbVar = (vtb) view;
                boolean z3 = htbVar2.n;
                vtbVar.d(z3, !z3);
                byte b = htbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    vtbVar.e(b, htbVar2.j, htbVar2.g);
                    vtbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = htbVar2.g;
                    if (user != null) {
                        vtbVar.setUser(user);
                        if (htbVar2.l && !htbVar2.k) {
                            f = 0.5f;
                        }
                        vtbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = htbVar2.h;
                        if (chat != null) {
                            int i7 = wtb.W1;
                            vtbVar.a(wtbVar.F0(chat), chat);
                        }
                    }
                }
                if (!htbVar2.k && !htbVar2.l) {
                    z2 = false;
                }
                vtbVar.c(z2, false);
                vtbVar.setDivider(z);
                vtbVar.setRedCheckbox(htbVar2.m);
                vtbVar.w = wtbVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                } else if (i5 == -1) {
                    if (htbVar2.o > 0) {
                        uo9 uo9Var = this.h;
                        if (uo9Var != null && uo9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + rtbVar.a0;
                        } else {
                            i3 = cn.q.y;
                        }
                        i2 = Math.max(i3 - htbVar2.o, cn.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = htbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (cn.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new hp9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new hp9(-1, Math.min(cn.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    gtb gtbVar = (gtb) view;
                    CharSequence charSequence = htbVar2.e;
                    CharSequence charSequence2 = htbVar2.f;
                    gtbVar.a.setText(charSequence);
                    gtbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    gtb gtbVar2 = (gtb) view;
                    gtbVar2.a.setText(htbVar2.e);
                    gtbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((omb) view).b.getImageReceiver().v0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    s5c s5cVar = (s5c) view;
                    if (htbVar2.e == null) {
                        s5cVar.setFixedSize(12);
                        s5cVar.setText(null);
                        return;
                    }
                    s5cVar.setFixedSize(0);
                    s5cVar.setText(htbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = htbVar2.c;
                    if (b2 == 0) {
                        ((c5c) view).l(htbVar2.e, wtbVar.v1, z);
                    } else if (b2 == 1) {
                        ((c5c) view).l(htbVar2.e, wtbVar.w1, z);
                    } else if (b2 == 2) {
                        ((c5c) view).l(htbVar2.e, wtbVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = htbVar2.d;
                    if (bitmapDrawable != null) {
                        ((c5c) view).v(htbVar2.e, bitmapDrawable, z);
                    } else {
                        ((c5c) view).q(htbVar2.e, htbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((xr5) view).setText(htbVar2.e);
                } else if (i5 == 10) {
                    int i8 = wtb.W1;
                    int f2 = (int) pq7.v1(wtbVar.a).r4.W1.f();
                    int[] a = n6b.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(wtbVar.A1, f2, 0);
                    vga vgaVar = new vga((byte) 25);
                    m6b m6bVar = new m6b();
                    m6bVar.c = a;
                    m6bVar.d = (byte) 20;
                    m6bVar.e = vgaVar;
                    ((n6b) view).d(j, m6bVar, new fz9(this, (byte) 21));
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View c5cVar;
        omb ombVar;
        Context context = this.d;
        if (i == -1) {
            ombVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            ombVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            ombVar = view2;
        } else {
            h8c h8cVar = this.e;
            if (i == 3) {
                ombVar = new vtb(context, h8cVar);
            } else if (i == 4) {
                ombVar = new gtb(h8cVar, context, true);
            } else if (i == 11) {
                ombVar = new gtb(h8cVar, context, false);
            } else if (i == 8) {
                View xr5Var = new xr5(context, h8cVar);
                n9c.h(l8c.b5, h8cVar, xr5Var);
                ombVar = xr5Var;
            } else if (i == 5) {
                omb ombVar2 = new omb(context, null, 1, h8cVar);
                ombVar2.d.setText(xo6.M0(2131747733, null));
                ombVar2.e.setText(xo6.M0(2131745366, null));
                ombVar2.a.setTranslationY(cn.M(24.0f));
                ombVar = ombVar2;
            } else if (i == 6) {
                View s5cVar = new s5c(context, h8cVar);
                s5cVar.setBackgroundColor(-15921907);
                ombVar = s5cVar;
            } else {
                if (i == 7) {
                    c5cVar = new c5c(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    c5cVar = new c5c(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    ombVar = new n6b(context, h8cVar);
                } else {
                    ombVar = new na2(context, (byte) 26);
                }
                ombVar = c5cVar;
            }
        }
        return new vp9(ombVar);
    }
}
