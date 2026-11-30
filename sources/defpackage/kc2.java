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
public final class kc2 {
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
    public final ec2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public ky2 j;
    public ck8 k;
    public yi8 l;
    public oj8 m;
    public oj8 n;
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

    public kc2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new sa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                dc2 dc2Var = (dc2) arrayList.get(i2);
                int i3 = dc2Var.d;
                if (i3 > 0) {
                    dc2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        ec2 ec2Var = this.a;
        y57 y57Var = ec2Var.Q5;
        if (y57Var != null) {
            TLRPC.MessageMedia m1 = y57.m1(y57Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (ec2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), ec2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = ec2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = ec2Var.W4;
                if (!z5 && !ec2Var.X4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !ec2Var.X4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = sc6.M0(2131746896, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (y57Var.M0) {
                            charSequence = gl.G2(sc6.M0(2131746830, null), false, -gl.M(2.6666667f), 0.0f, 1.0f, 2131232249);
                            b = 82;
                        } else {
                            charSequence = gl.E2(sc6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = sc6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = sc6.M0(2131746875, null);
                    b = 83;
                } else if (!ec2Var.j6 && z6 && ((z5 && (!this.v || this.w)) || (ec2Var.X4 && pollResults.total_voters != 0))) {
                    charSequence = sc6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ck8 ck8Var = new ck8(ec2Var, ec2Var.dc);
                        this.k = ck8Var;
                        ck8Var.setCallback(ec2Var);
                        ck8Var.a.setCallback(ec2Var);
                        ck8Var.d.setCallback(ec2Var);
                    }
                    ec2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    ec2Var.u2 = true;
                    ec2Var.y2 = b;
                    ec2Var.y0();
                }
                ec2Var.b0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        oj8 oj8Var;
        oj8 oj8Var2;
        ec2 ec2Var = this.a;
        y57 y57Var = ec2Var.Q5;
        if (y57Var != null && y57Var.D == 17 && !y57Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) ec2Var.P1(motionEvent);
            oj8 oj8Var3 = this.m;
            if (oj8Var3 != null) {
                if (oj8Var3.Y && oj8Var3.a.f && oj8Var3.L.e(x - oj8Var3.M, P1 - oj8Var3.N, action)) {
                    if (action == 0) {
                        ec2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
                oj8 oj8Var4 = this.m;
                if ((oj8Var4.Y || oj8Var4.X) && oj8Var4.k(x, P1, action)) {
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
            }
            if (ec2Var.Q5.L0 && (oj8Var2 = this.n) != null) {
                if (oj8Var2.Y && oj8Var2.a.f && oj8Var2.L.e(x - oj8Var2.M, P1 - oj8Var2.N, action)) {
                    if (action == 0) {
                        ec2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
                oj8 oj8Var5 = this.n;
                if ((oj8Var5.Y || oj8Var5.X) && oj8Var5.k(x, P1, action)) {
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                oj8 oj8Var6 = this.m;
                if (oj8Var6 != null && oj8Var6.T && oj8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    ec2Var.invalidate();
                    return true;
                } else if (ec2Var.Q5.L0 && (oj8Var = this.n) != null && oj8Var.T && oj8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    ec2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                ec2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    oj8 oj8Var7 = this.m;
                    ImageReceiver imageReceiver = oj8Var7.b;
                    TLRPC.MessageMedia messageMedia = oj8Var7.U;
                    yb2 yb2Var = ec2Var.fb;
                    if (yb2Var != null) {
                        yb2Var.m(ec2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    oj8 oj8Var8 = this.n;
                    ImageReceiver imageReceiver2 = oj8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = oj8Var8.U;
                    yb2 yb2Var2 = ec2Var.fb;
                    if (yb2Var2 != null) {
                        yb2Var2.m(ec2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                ec2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((dc2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        yi8 yi8Var = this.l;
        if (yi8Var != null) {
            yi8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.y57 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.i(y57, boolean):void");
    }

    public final void j(long j) {
        lc0 lc0Var;
        y57 y57Var;
        float f;
        ec2 ec2Var = this.a;
        ArrayList arrayList = ec2Var.Q4;
        if (ec2Var.Z4) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = ec2Var.h5 + ((float) j);
            ec2Var.h5 = f2;
            if (f2 >= 500.0f) {
                ec2Var.h5 = 500.0f;
                f2 = 500.0f;
            }
            if (ec2Var.g5) {
                ec2Var.e5 = (gl.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!ec2Var.f5) {
                    i = 270;
                }
                ec2Var.e5 = 4.0f - ((1.0f - gl.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (ec2Var.h5 == 500.0f) {
                boolean z = ec2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    ec2Var.e5 = -266.0f;
                }
                ec2Var.g5 = !z;
                if (ec2Var.f5) {
                    ec2Var.f5 = false;
                }
                ec2Var.h5 = 0.0f;
            }
            ec2Var.invalidate();
        }
        if (ec2Var.r5 && ((y57Var = ec2Var.Q5) == null || !y57Var.L0)) {
            float f3 = ec2Var.s5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                ec2Var.s5 = f4;
                if (f4 > 1.0f) {
                    ec2Var.s5 = 1.0f;
                }
                ec2Var.invalidate();
            }
        } else {
            float f5 = ec2Var.s5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                ec2Var.s5 = f6;
                if (f6 < 0.0f) {
                    ec2Var.s5 = 0.0f;
                }
                ec2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = ec2Var.R4 + ((float) j);
            ec2Var.R4 = f7;
            if (f7 >= 300.0f) {
                ec2Var.R4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = gl.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                ec2Var.Z4 = false;
                if (ec2Var.b5 && ec2Var.c5 && (lc0Var = this.I) != null) {
                    lc0Var.d(null, false);
                }
                ec2Var.b5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((dc2) arrayList.get(i2)).k = false;
                }
            }
            ec2Var.invalidate();
        }
    }
}
