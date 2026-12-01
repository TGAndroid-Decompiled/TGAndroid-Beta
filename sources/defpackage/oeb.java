package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class oeb extends ka {
    public final Context d;
    public final ysb e;
    public final meb f;
    public tb9 h;
    public final teb n;

    public oeb(teb tebVar, Context context, ysb ysbVar, meb mebVar, ja8 ja8Var) {
        this.n = tebVar;
        this.d = context;
        this.e = ysbVar;
        this.f = mebVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
            return ((ieb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        ieb iebVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        teb tebVar = this.n;
        yeb yebVar = tebVar.a0;
        ArrayList arrayList = tebVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            ieb iebVar2 = (ieb) arrayList.get(i);
            int i5 = yc9Var.f;
            View view = yc9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                iebVar = (ieb) arrayList.get(i6);
            } else {
                iebVar = null;
            }
            if (iebVar != null && ((i4 = iebVar.a) == i5 || (i4 == 9 && iebVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                xeb xebVar = (xeb) view;
                boolean z3 = iebVar2.n;
                xebVar.d(z3, !z3);
                byte b = iebVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    xebVar.e(b, iebVar2.j, iebVar2.g);
                    xebVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = iebVar2.g;
                    if (user != null) {
                        xebVar.setUser(user);
                        if (iebVar2.l && !iebVar2.k) {
                            f = 0.5f;
                        }
                        xebVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = iebVar2.h;
                        if (chat != null) {
                            int i7 = yeb.T1;
                            xebVar.a(yebVar.E0(chat), chat);
                        }
                    }
                }
                if (!iebVar2.k && !iebVar2.l) {
                    z2 = false;
                }
                xebVar.c(z2, false);
                xebVar.setDivider(z);
                xebVar.setRedCheckbox(iebVar2.m);
                xebVar.w = yebVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                } else if (i5 == -1) {
                    if (iebVar2.o > 0) {
                        tb9 tb9Var = this.h;
                        if (tb9Var != null && tb9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + tebVar.U;
                        } else {
                            i3 = gl.q.y;
                        }
                        i2 = Math.max(i3 - iebVar2.o, gl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = iebVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (gl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new kc9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new kc9(-1, Math.min(gl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    heb hebVar = (heb) view;
                    CharSequence charSequence = iebVar2.e;
                    CharSequence charSequence2 = iebVar2.f;
                    hebVar.a.setText(charSequence);
                    hebVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    heb hebVar2 = (heb) view;
                    hebVar2.a.setText(iebVar2.e);
                    hebVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((z7b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    lqb lqbVar = (lqb) view;
                    if (iebVar2.e == null) {
                        lqbVar.setFixedSize(12);
                        lqbVar.setText(null);
                        return;
                    }
                    lqbVar.setFixedSize(0);
                    lqbVar.setText(iebVar2.e);
                } else if (i5 == 7) {
                    byte b2 = iebVar2.c;
                    if (b2 == 0) {
                        ((vpb) view).l(iebVar2.e, yebVar.s1, z);
                    } else if (b2 == 1) {
                        ((vpb) view).l(iebVar2.e, yebVar.t1, z);
                    } else if (b2 == 2) {
                        ((vpb) view).l(iebVar2.e, yebVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = iebVar2.d;
                    if (bitmapDrawable != null) {
                        ((vpb) view).v(iebVar2.e, bitmapDrawable, z);
                    } else {
                        ((vpb) view).q(iebVar2.e, iebVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((mi5) view).setText(iebVar2.e);
                } else if (i5 == 10) {
                    int i8 = yeb.T1;
                    int f2 = (int) fg7.s1(yebVar.a).l4.Q1.f();
                    int[] a = asa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(yebVar.x1, f2, 0);
                    vka vkaVar = new vka((byte) 14);
                    zra zraVar = new zra();
                    zraVar.c = a;
                    zraVar.d = (byte) 20;
                    zraVar.e = vkaVar;
                    ((asa) view).d(j, zraVar, new km9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View vpbVar;
        z7b z7bVar;
        Context context = this.d;
        if (i == -1) {
            z7bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            z7bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            z7bVar = view2;
        } else {
            ysb ysbVar = this.e;
            if (i == 3) {
                z7bVar = new xeb(context, ysbVar);
            } else if (i == 4) {
                z7bVar = new heb(ysbVar, context, true);
            } else if (i == 11) {
                z7bVar = new heb(ysbVar, context, false);
            } else if (i == 8) {
                View mi5Var = new mi5(context, ysbVar);
                aub.h(ctb.h5, ysbVar, mi5Var);
                z7bVar = mi5Var;
            } else if (i == 5) {
                z7b z7bVar2 = new z7b(context, null, 1, ysbVar);
                z7bVar2.d.setText(ve6.M0(2131747890, null));
                z7bVar2.e.setText(ve6.M0(2131745527, null));
                z7bVar2.a.setTranslationY(gl.M(24.0f));
                z7bVar = z7bVar2;
            } else if (i == 6) {
                View lqbVar = new lqb(context, ysbVar);
                lqbVar.setBackgroundColor(-15921907);
                z7bVar = lqbVar;
            } else {
                if (i == 7) {
                    vpbVar = new vpb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    vpbVar = new vpb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    z7bVar = new asa(context, ysbVar);
                } else {
                    z7bVar = new u72(context, (byte) 26);
                }
                z7bVar = vpbVar;
            }
        }
        return new yc9(z7bVar);
    }
}
