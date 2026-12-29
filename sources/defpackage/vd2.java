package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.util.StateSet;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;
public final class vd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ke0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final pd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public yz2 j;
    public es8 k;
    public ar8 l;
    public qr8 m;
    public qr8 n;
    public int o;
    public int p;
    public int q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public long y;
    public String z;

    public vd2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new ua((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                nd2 nd2Var = (nd2) arrayList.get(i2);
                int i3 = nd2Var.d;
                if (i3 > 0) {
                    nd2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        pd2 pd2Var = this.a;
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var != null) {
            TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                byte b = 0;
                if (pd2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), pd2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = pd2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                jmc jmcVar = tL_messageMediaPoll.results;
                boolean z5 = pd2Var.c5;
                if (!z5 && !pd2Var.d5 && this.w && jmcVar != null && jmcVar.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !pd2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                gmc gmcVar = tL_messageMediaPoll.poll;
                boolean z6 = gmcVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = fj6.M0(2131746708, null);
                    b = 84;
                } else if (z3 && (!gmcVar.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (dc7Var.M0) {
                            charSequence = nm.K2(fj6.M0(2131746642, null), false, -nm.M(2.6666667f), 0.0f, 1.0f, 2131232256);
                            b = 82;
                        } else {
                            charSequence = nm.I2(fj6.G(jmcVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = fj6.a0(null, null, 2131746636, Integer.valueOf(jmcVar.total_voters));
                        b = 80;
                    }
                } else if (gmcVar.multiple_choice && z4) {
                    charSequence = fj6.M0(2131746687, null);
                    b = 83;
                } else if (!pd2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (pd2Var.d5 && jmcVar.total_voters != 0))) {
                    charSequence = fj6.a0(null, null, 2131746636, Integer.valueOf(jmcVar.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        es8 es8Var = new es8(pd2Var, pd2Var.Dc);
                        this.k = es8Var;
                        es8Var.setCallback(pd2Var);
                        es8Var.a.setCallback(pd2Var);
                        es8Var.d.setCallback(pd2Var);
                    }
                    pd2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    pd2Var.x2 = true;
                    pd2Var.B2 = b;
                    pd2Var.z0();
                }
                pd2Var.a0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        qr8 qr8Var;
        qr8 qr8Var2;
        pd2 pd2Var = this.a;
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var != null && dc7Var.D == 17 && !dc7Var.B4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int V1 = (int) pd2Var.V1(motionEvent);
            qr8 qr8Var3 = this.m;
            if (qr8Var3 != null) {
                if (qr8Var3.b0 && qr8Var3.a.f && qr8Var3.O.e(x - qr8Var3.P, V1 - qr8Var3.Q, action)) {
                    if (action == 0) {
                        pd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
                qr8 qr8Var4 = this.m;
                if ((qr8Var4.b0 || qr8Var4.a0) && qr8Var4.k(x, V1, action)) {
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
            }
            if (pd2Var.W5.L0 && (qr8Var2 = this.n) != null) {
                if (qr8Var2.b0 && qr8Var2.a.f && qr8Var2.O.e(x - qr8Var2.P, V1 - qr8Var2.Q, action)) {
                    if (action == 0) {
                        pd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
                qr8 qr8Var5 = this.n;
                if ((qr8Var5.b0 || qr8Var5.a0) && qr8Var5.k(x, V1, action)) {
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                qr8 qr8Var6 = this.m;
                if (qr8Var6 != null && qr8Var6.W && qr8Var6.getBounds().contains(x, V1)) {
                    this.G = (byte) -2;
                    pd2Var.invalidate();
                    return true;
                } else if (pd2Var.W5.L0 && (qr8Var = this.n) != null && qr8Var.W && qr8Var.getBounds().contains(x, V1)) {
                    this.G = (byte) -3;
                    pd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                pd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    qr8 qr8Var7 = this.m;
                    ImageReceiver imageReceiver = qr8Var7.b;
                    TLRPC.MessageMedia messageMedia = qr8Var7.X;
                    id2 id2Var = pd2Var.Eb;
                    if (id2Var != null) {
                        id2Var.r(pd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    qr8 qr8Var8 = this.n;
                    ImageReceiver imageReceiver2 = qr8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = qr8Var8.X;
                    id2 id2Var2 = pd2Var.Eb;
                    if (id2Var2 != null) {
                        id2Var2.r(pd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                pd2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((nd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ar8 ar8Var = this.l;
        if (ar8Var != null) {
            ar8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.dc7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.i(dc7, boolean):void");
    }

    public final void j(long j) {
        ke0 ke0Var;
        dc7 dc7Var;
        float f;
        pd2 pd2Var = this.a;
        ArrayList arrayList = pd2Var.W4;
        if (pd2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = pd2Var.n5 + ((float) j);
            pd2Var.n5 = f2;
            if (f2 >= 500.0f) {
                pd2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (pd2Var.m5) {
                pd2Var.k5 = (nm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!pd2Var.l5) {
                    i = 270;
                }
                pd2Var.k5 = 4.0f - ((1.0f - nm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (pd2Var.n5 == 500.0f) {
                boolean z = pd2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    pd2Var.k5 = -266.0f;
                }
                pd2Var.m5 = !z;
                if (pd2Var.l5) {
                    pd2Var.l5 = false;
                }
                pd2Var.n5 = 0.0f;
            }
            pd2Var.invalidate();
        }
        if (pd2Var.x5 && ((dc7Var = pd2Var.W5) == null || !dc7Var.L0)) {
            float f3 = pd2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                pd2Var.y5 = f4;
                if (f4 > 1.0f) {
                    pd2Var.y5 = 1.0f;
                }
                pd2Var.invalidate();
            }
        } else {
            float f5 = pd2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                pd2Var.y5 = f6;
                if (f6 < 0.0f) {
                    pd2Var.y5 = 0.0f;
                }
                pd2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = pd2Var.X4 + ((float) j);
            pd2Var.X4 = f7;
            if (f7 >= 300.0f) {
                pd2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = nm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                pd2Var.f5 = false;
                if (pd2Var.h5 && pd2Var.i5 && (ke0Var = this.I) != null) {
                    ke0Var.d(null, false);
                }
                pd2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((nd2) arrayList.get(i2)).k = false;
                }
            }
            pd2Var.invalidate();
        }
    }
}
