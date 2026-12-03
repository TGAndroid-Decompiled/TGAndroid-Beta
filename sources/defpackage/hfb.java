package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class hfb extends la {
    public final Context d;
    public final rtb e;
    public final ffb f;
    public lc9 h;
    public final mfb n;

    public hfb(mfb mfbVar, Context context, rtb rtbVar, ffb ffbVar, za8 za8Var) {
        this.n = mfbVar;
        this.d = context;
        this.e = rtbVar;
        this.f = ffbVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
            return ((bfb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        bfb bfbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        mfb mfbVar = this.n;
        rfb rfbVar = mfbVar.a0;
        ArrayList arrayList = mfbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            bfb bfbVar2 = (bfb) arrayList.get(i);
            int i5 = od9Var.f;
            View view = od9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                bfbVar = (bfb) arrayList.get(i6);
            } else {
                bfbVar = null;
            }
            if (bfbVar != null && ((i4 = bfbVar.a) == i5 || (i4 == 9 && bfbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                qfb qfbVar = (qfb) view;
                boolean z3 = bfbVar2.n;
                qfbVar.d(z3, !z3);
                byte b = bfbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    qfbVar.e(b, bfbVar2.j, bfbVar2.g);
                    qfbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = bfbVar2.g;
                    if (user != null) {
                        qfbVar.setUser(user);
                        if (bfbVar2.l && !bfbVar2.k) {
                            f = 0.5f;
                        }
                        qfbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = bfbVar2.h;
                        if (chat != null) {
                            int i7 = rfb.T1;
                            qfbVar.a(rfbVar.E0(chat), chat);
                        }
                    }
                }
                if (!bfbVar2.k && !bfbVar2.l) {
                    z2 = false;
                }
                qfbVar.c(z2, false);
                qfbVar.setDivider(z);
                qfbVar.setRedCheckbox(bfbVar2.m);
                qfbVar.w = rfbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                } else if (i5 == -1) {
                    if (bfbVar2.o > 0) {
                        lc9 lc9Var = this.h;
                        if (lc9Var != null && lc9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + mfbVar.U;
                        } else {
                            i3 = ol.q.y;
                        }
                        i2 = Math.max(i3 - bfbVar2.o, ol.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = bfbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (ol.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new ad9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new ad9(-1, Math.min(ol.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    afb afbVar = (afb) view;
                    CharSequence charSequence = bfbVar2.e;
                    CharSequence charSequence2 = bfbVar2.f;
                    afbVar.a.setText(charSequence);
                    afbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    afb afbVar2 = (afb) view;
                    afbVar2.a.setText(bfbVar2.e);
                    afbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((s8b) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    frb frbVar = (frb) view;
                    if (bfbVar2.e == null) {
                        frbVar.setFixedSize(12);
                        frbVar.setText(null);
                        return;
                    }
                    frbVar.setFixedSize(0);
                    frbVar.setText(bfbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = bfbVar2.c;
                    if (b2 == 0) {
                        ((pqb) view).l(bfbVar2.e, rfbVar.s1, z);
                    } else if (b2 == 1) {
                        ((pqb) view).l(bfbVar2.e, rfbVar.t1, z);
                    } else if (b2 == 2) {
                        ((pqb) view).l(bfbVar2.e, rfbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = bfbVar2.d;
                    if (bitmapDrawable != null) {
                        ((pqb) view).v(bfbVar2.e, bitmapDrawable, z);
                    } else {
                        ((pqb) view).q(bfbVar2.e, bfbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((fj5) view).setText(bfbVar2.e);
                } else if (i5 == 10) {
                    int i8 = rfb.T1;
                    int f2 = (int) yg7.s1(rfbVar.a).l4.R1.f();
                    int[] a = tsa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(rfbVar.x1, f2, 0);
                    bqa bqaVar = new bqa((byte) 13);
                    ssa ssaVar = new ssa();
                    ssaVar.c = a;
                    ssaVar.d = (byte) 20;
                    ssaVar.e = bqaVar;
                    ((tsa) view).d(j, ssaVar, new an9(this, (byte) 17));
                }
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View pqbVar;
        s8b s8bVar;
        Context context = this.d;
        if (i == -1) {
            s8bVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            s8bVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            s8bVar = view2;
        } else {
            rtb rtbVar = this.e;
            if (i == 3) {
                s8bVar = new qfb(context, rtbVar);
            } else if (i == 4) {
                s8bVar = new afb(rtbVar, context, true);
            } else if (i == 11) {
                s8bVar = new afb(rtbVar, context, false);
            } else if (i == 8) {
                View fj5Var = new fj5(context, rtbVar);
                uub.h(wtb.h5, rtbVar, fj5Var);
                s8bVar = fj5Var;
            } else if (i == 5) {
                s8b s8bVar2 = new s8b(context, null, 1, rtbVar);
                s8bVar2.d.setText(of6.M0(2131747885, null));
                s8bVar2.e.setText(of6.M0(2131745522, null));
                s8bVar2.a.setTranslationY(ol.M(24.0f));
                s8bVar = s8bVar2;
            } else if (i == 6) {
                View frbVar = new frb(context, rtbVar);
                frbVar.setBackgroundColor(-15921907);
                s8bVar = frbVar;
            } else {
                if (i == 7) {
                    pqbVar = new pqb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pqbVar = new pqb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    s8bVar = new tsa(context, rtbVar);
                } else {
                    s8bVar = new h82(context, (byte) 26);
                }
                s8bVar = pqbVar;
            }
        }
        return new od9(s8bVar);
    }
}
