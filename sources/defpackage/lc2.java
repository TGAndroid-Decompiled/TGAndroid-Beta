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
public final class lc2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public lc0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final fc2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public my2 j;
    public ll8 k;
    public gk8 l;
    public xk8 m;
    public xk8 n;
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

    public lc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new ta((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                ec2 ec2Var = (ec2) arrayList.get(i2);
                int i3 = ec2Var.d;
                if (i3 > 0) {
                    ec2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        fc2 fc2Var = this.a;
        a77 a77Var = fc2Var.Q5;
        if (a77Var != null) {
            TLRPC.MessageMedia m1 = a77.m1(a77Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (fc2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), fc2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = fc2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = fc2Var.W4;
                if (!z5 && !fc2Var.X4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !fc2Var.X4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = xd6.M0(2131746896, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (a77Var.M0) {
                            charSequence = hl.G2(xd6.M0(2131746830, null), false, -hl.M(2.6666667f), 0.0f, 1.0f, 2131232249);
                            b = 82;
                        } else {
                            charSequence = hl.E2(xd6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = xd6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = xd6.M0(2131746875, null);
                    b = 83;
                } else if (!fc2Var.j6 && z6 && ((z5 && (!this.v || this.w)) || (fc2Var.X4 && pollResults.total_voters != 0))) {
                    charSequence = xd6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ll8 ll8Var = new ll8(fc2Var, fc2Var.dc);
                        this.k = ll8Var;
                        ll8Var.setCallback(fc2Var);
                        ll8Var.a.setCallback(fc2Var);
                        ll8Var.d.setCallback(fc2Var);
                    }
                    fc2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    fc2Var.u2 = true;
                    fc2Var.y2 = b;
                    fc2Var.y0();
                }
                fc2Var.c0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        xk8 xk8Var;
        xk8 xk8Var2;
        fc2 fc2Var = this.a;
        a77 a77Var = fc2Var.Q5;
        if (a77Var != null && a77Var.D == 17 && !a77Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) fc2Var.P1(motionEvent);
            xk8 xk8Var3 = this.m;
            if (xk8Var3 != null) {
                if (xk8Var3.Y && xk8Var3.a.f && xk8Var3.L.e(x - xk8Var3.M, P1 - xk8Var3.N, action)) {
                    if (action == 0) {
                        fc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
                xk8 xk8Var4 = this.m;
                if ((xk8Var4.Y || xk8Var4.X) && xk8Var4.k(x, P1, action)) {
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
            }
            if (fc2Var.Q5.L0 && (xk8Var2 = this.n) != null) {
                if (xk8Var2.Y && xk8Var2.a.f && xk8Var2.L.e(x - xk8Var2.M, P1 - xk8Var2.N, action)) {
                    if (action == 0) {
                        fc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
                xk8 xk8Var5 = this.n;
                if ((xk8Var5.Y || xk8Var5.X) && xk8Var5.k(x, P1, action)) {
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                xk8 xk8Var6 = this.m;
                if (xk8Var6 != null && xk8Var6.T && xk8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    fc2Var.invalidate();
                    return true;
                } else if (fc2Var.Q5.L0 && (xk8Var = this.n) != null && xk8Var.T && xk8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    fc2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                fc2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    xk8 xk8Var7 = this.m;
                    ImageReceiver imageReceiver = xk8Var7.b;
                    TLRPC.MessageMedia messageMedia = xk8Var7.U;
                    zb2 zb2Var = fc2Var.fb;
                    if (zb2Var != null) {
                        zb2Var.m(fc2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    xk8 xk8Var8 = this.n;
                    ImageReceiver imageReceiver2 = xk8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = xk8Var8.U;
                    zb2 zb2Var2 = fc2Var.fb;
                    if (zb2Var2 != null) {
                        zb2Var2.m(fc2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                fc2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ec2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        gk8 gk8Var = this.l;
        if (gk8Var != null) {
            gk8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.a77 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.i(a77, boolean):void");
    }

    public final void j(long j) {
        lc0 lc0Var;
        a77 a77Var;
        float f;
        fc2 fc2Var = this.a;
        ArrayList arrayList = fc2Var.Q4;
        if (fc2Var.Z4) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = fc2Var.h5 + ((float) j);
            fc2Var.h5 = f2;
            if (f2 >= 500.0f) {
                fc2Var.h5 = 500.0f;
                f2 = 500.0f;
            }
            if (fc2Var.g5) {
                fc2Var.e5 = (hl.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!fc2Var.f5) {
                    i = 270;
                }
                fc2Var.e5 = 4.0f - ((1.0f - hl.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (fc2Var.h5 == 500.0f) {
                boolean z = fc2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    fc2Var.e5 = -266.0f;
                }
                fc2Var.g5 = !z;
                if (fc2Var.f5) {
                    fc2Var.f5 = false;
                }
                fc2Var.h5 = 0.0f;
            }
            fc2Var.invalidate();
        }
        if (fc2Var.r5 && ((a77Var = fc2Var.Q5) == null || !a77Var.L0)) {
            float f3 = fc2Var.s5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                fc2Var.s5 = f4;
                if (f4 > 1.0f) {
                    fc2Var.s5 = 1.0f;
                }
                fc2Var.invalidate();
            }
        } else {
            float f5 = fc2Var.s5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                fc2Var.s5 = f6;
                if (f6 < 0.0f) {
                    fc2Var.s5 = 0.0f;
                }
                fc2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = fc2Var.R4 + ((float) j);
            fc2Var.R4 = f7;
            if (f7 >= 300.0f) {
                fc2Var.R4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = hl.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                fc2Var.Z4 = false;
                if (fc2Var.b5 && fc2Var.c5 && (lc0Var = this.I) != null) {
                    lc0Var.d(null, false);
                }
                fc2Var.b5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((ec2) arrayList.get(i2)).k = false;
                }
            }
            fc2Var.invalidate();
        }
    }
}
