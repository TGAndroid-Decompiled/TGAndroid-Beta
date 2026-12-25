package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class osb extends oa {
    public final Context d;
    public final z6c e;
    public final msb f;
    public un9 h;
    public final ssb n;

    public osb(ssb ssbVar, Context context, z6c z6cVar, msb msbVar, xl8 xl8Var) {
        this.n = ssbVar;
        this.d = context;
        this.e = z6cVar;
        this.f = msbVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
            return ((isb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        isb isbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        ssb ssbVar = this.n;
        ysb ysbVar = ssbVar.d0;
        ArrayList arrayList = ssbVar.P;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            isb isbVar2 = (isb) arrayList.get(i);
            int i5 = vo9Var.f;
            View view = vo9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                isbVar = (isb) arrayList.get(i6);
            } else {
                isbVar = null;
            }
            if (isbVar != null && ((i4 = isbVar.a) == i5 || (i4 == 9 && isbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                xsb xsbVar = (xsb) view;
                boolean z3 = isbVar2.n;
                xsbVar.d(z3, !z3);
                byte b = isbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    xsbVar.e(b, isbVar2.j, isbVar2.g);
                    xsbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = isbVar2.g;
                    if (user != null) {
                        xsbVar.setUser(user);
                        if (isbVar2.l && !isbVar2.k) {
                            f = 0.5f;
                        }
                        xsbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = isbVar2.h;
                        if (chat != null) {
                            int i7 = ysb.W1;
                            xsbVar.a(ysbVar.F0(chat), chat);
                        }
                    }
                }
                if (!isbVar2.k && !isbVar2.l) {
                    z2 = false;
                }
                xsbVar.c(z2, false);
                xsbVar.setDivider(z);
                xsbVar.setRedCheckbox(isbVar2.m);
                xsbVar.w = ysbVar.y1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                } else if (i5 == -1) {
                    if (isbVar2.o > 0) {
                        un9 un9Var = this.h;
                        if (un9Var != null && un9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + ssbVar.a0;
                        } else {
                            i3 = cn.q.y;
                        }
                        i2 = Math.max(i3 - isbVar2.o, cn.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = isbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (cn.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new ho9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new ho9(-1, Math.min(cn.M(150.0f), this.f.O)));
                } else if (i5 == 4) {
                    hsb hsbVar = (hsb) view;
                    CharSequence charSequence = isbVar2.e;
                    CharSequence charSequence2 = isbVar2.f;
                    hsbVar.a.setText(charSequence);
                    hsbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    hsb hsbVar2 = (hsb) view;
                    hsbVar2.a.setText(isbVar2.e);
                    hsbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((plb) view).b.getImageReceiver().v0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    m4c m4cVar = (m4c) view;
                    if (isbVar2.e == null) {
                        m4cVar.setFixedSize(12);
                        m4cVar.setText(null);
                        return;
                    }
                    m4cVar.setFixedSize(0);
                    m4cVar.setText(isbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = isbVar2.c;
                    if (b2 == 0) {
                        ((w3c) view).l(isbVar2.e, ysbVar.v1, z);
                    } else if (b2 == 1) {
                        ((w3c) view).l(isbVar2.e, ysbVar.w1, z);
                    } else if (b2 == 2) {
                        ((w3c) view).l(isbVar2.e, ysbVar.u1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = isbVar2.d;
                    if (bitmapDrawable != null) {
                        ((w3c) view).v(isbVar2.e, bitmapDrawable, z);
                    } else {
                        ((w3c) view).q(isbVar2.e, isbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((tr5) view).setText(isbVar2.e);
                } else if (i5 == 10) {
                    int i8 = ysb.W1;
                    int f2 = (int) cq7.w1(ysbVar.a).r4.W1.f();
                    int[] a = o5b.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(ysbVar.A1, f2, 0);
                    wfa wfaVar = new wfa((byte) 25);
                    n5b n5bVar = new n5b();
                    n5bVar.c = a;
                    n5bVar.d = (byte) 20;
                    n5bVar.e = wfaVar;
                    ((o5b) view).d(j, n5bVar, new yw9(this, (byte) 21));
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View w3cVar;
        plb plbVar;
        Context context = this.d;
        if (i == -1) {
            plbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            plbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            plbVar = view2;
        } else {
            z6c z6cVar = this.e;
            if (i == 3) {
                plbVar = new xsb(context, z6cVar);
            } else if (i == 4) {
                plbVar = new hsb(z6cVar, context, true);
            } else if (i == 11) {
                plbVar = new hsb(z6cVar, context, false);
            } else if (i == 8) {
                View tr5Var = new tr5(context, z6cVar);
                f8c.h(d7c.b5, z6cVar, tr5Var);
                plbVar = tr5Var;
            } else if (i == 5) {
                plb plbVar2 = new plb(context, null, 1, z6cVar);
                plbVar2.d.setText(uo6.M0(2131747736, null));
                plbVar2.e.setText(uo6.M0(2131745369, null));
                plbVar2.a.setTranslationY(cn.M(24.0f));
                plbVar = plbVar2;
            } else if (i == 6) {
                View m4cVar = new m4c(context, z6cVar);
                m4cVar.setBackgroundColor(-15921907);
                plbVar = m4cVar;
            } else {
                if (i == 7) {
                    w3cVar = new w3c(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    w3cVar = new w3c(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    plbVar = new o5b(context, z6cVar);
                } else {
                    plbVar = new la2(context, (byte) 26);
                }
                plbVar = w3cVar;
            }
        }
        return new vo9(plbVar);
    }
}
