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
public final class ed2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public vc0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final yc2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public fz2 j;
    public qm8 k;
    public ml8 l;
    public cm8 m;
    public cm8 n;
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

    public ed2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new sa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                xc2 xc2Var = (xc2) arrayList.get(i2);
                int i3 = xc2Var.d;
                if (i3 > 0) {
                    xc2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        yc2 yc2Var = this.a;
        z77 z77Var = yc2Var.Q5;
        if (z77Var != null) {
            TLRPC.MessageMedia m1 = z77.m1(z77Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (yc2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), yc2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = yc2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = yc2Var.W4;
                if (!z5 && !yc2Var.X4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !yc2Var.X4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = ue6.M0(2131746891, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (z77Var.M0) {
                            charSequence = gl.G2(ue6.M0(2131746825, null), false, -gl.M(2.6666667f), 0.0f, 1.0f, 2131232249);
                            b = 82;
                        } else {
                            charSequence = gl.E2(ue6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = ue6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = ue6.M0(2131746870, null);
                    b = 83;
                } else if (!yc2Var.j6 && z6 && ((z5 && (!this.v || this.w)) || (yc2Var.X4 && pollResults.total_voters != 0))) {
                    charSequence = ue6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        qm8 qm8Var = new qm8(yc2Var, yc2Var.dc);
                        this.k = qm8Var;
                        qm8Var.setCallback(yc2Var);
                        qm8Var.a.setCallback(yc2Var);
                        qm8Var.d.setCallback(yc2Var);
                    }
                    yc2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    yc2Var.u2 = true;
                    yc2Var.y2 = b;
                    yc2Var.x0();
                }
                yc2Var.a0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        cm8 cm8Var;
        cm8 cm8Var2;
        yc2 yc2Var = this.a;
        z77 z77Var = yc2Var.Q5;
        if (z77Var != null && z77Var.D == 17 && !z77Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) yc2Var.P1(motionEvent);
            cm8 cm8Var3 = this.m;
            if (cm8Var3 != null) {
                if (cm8Var3.Y && cm8Var3.a.f && cm8Var3.L.e(x - cm8Var3.M, P1 - cm8Var3.N, action)) {
                    if (action == 0) {
                        yc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
                cm8 cm8Var4 = this.m;
                if ((cm8Var4.Y || cm8Var4.X) && cm8Var4.k(x, P1, action)) {
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
            }
            if (yc2Var.Q5.L0 && (cm8Var2 = this.n) != null) {
                if (cm8Var2.Y && cm8Var2.a.f && cm8Var2.L.e(x - cm8Var2.M, P1 - cm8Var2.N, action)) {
                    if (action == 0) {
                        yc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
                cm8 cm8Var5 = this.n;
                if ((cm8Var5.Y || cm8Var5.X) && cm8Var5.k(x, P1, action)) {
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                cm8 cm8Var6 = this.m;
                if (cm8Var6 != null && cm8Var6.T && cm8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    yc2Var.invalidate();
                    return true;
                } else if (yc2Var.Q5.L0 && (cm8Var = this.n) != null && cm8Var.T && cm8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    yc2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                yc2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    cm8 cm8Var7 = this.m;
                    ImageReceiver imageReceiver = cm8Var7.b;
                    TLRPC.MessageMedia messageMedia = cm8Var7.U;
                    sc2 sc2Var = yc2Var.fb;
                    if (sc2Var != null) {
                        sc2Var.m(yc2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    cm8 cm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = cm8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = cm8Var8.U;
                    sc2 sc2Var2 = yc2Var.fb;
                    if (sc2Var2 != null) {
                        sc2Var2.m(yc2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                yc2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((xc2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ml8 ml8Var = this.l;
        if (ml8Var != null) {
            ml8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.z77 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.i(z77, boolean):void");
    }

    public final void j(long j) {
        vc0 vc0Var;
        z77 z77Var;
        float f;
        yc2 yc2Var = this.a;
        ArrayList arrayList = yc2Var.Q4;
        if (yc2Var.Z4) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = yc2Var.h5 + ((float) j);
            yc2Var.h5 = f2;
            if (f2 >= 500.0f) {
                yc2Var.h5 = 500.0f;
                f2 = 500.0f;
            }
            if (yc2Var.g5) {
                yc2Var.e5 = (gl.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!yc2Var.f5) {
                    i = 270;
                }
                yc2Var.e5 = 4.0f - ((1.0f - gl.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (yc2Var.h5 == 500.0f) {
                boolean z = yc2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    yc2Var.e5 = -266.0f;
                }
                yc2Var.g5 = !z;
                if (yc2Var.f5) {
                    yc2Var.f5 = false;
                }
                yc2Var.h5 = 0.0f;
            }
            yc2Var.invalidate();
        }
        if (yc2Var.r5 && ((z77Var = yc2Var.Q5) == null || !z77Var.L0)) {
            float f3 = yc2Var.s5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                yc2Var.s5 = f4;
                if (f4 > 1.0f) {
                    yc2Var.s5 = 1.0f;
                }
                yc2Var.invalidate();
            }
        } else {
            float f5 = yc2Var.s5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                yc2Var.s5 = f6;
                if (f6 < 0.0f) {
                    yc2Var.s5 = 0.0f;
                }
                yc2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = yc2Var.R4 + ((float) j);
            yc2Var.R4 = f7;
            if (f7 >= 300.0f) {
                yc2Var.R4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = gl.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                yc2Var.Z4 = false;
                if (yc2Var.b5 && yc2Var.c5 && (vc0Var = this.I) != null) {
                    vc0Var.d(null, false);
                }
                yc2Var.b5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((xc2) arrayList.get(i2)).k = false;
                }
            }
            yc2Var.invalidate();
        }
    }
}
