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
public final class rd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public id0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final ld2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public yz2 j;
    public gn8 k;
    public cm8 l;
    public sm8 m;
    public sm8 n;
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

    public rd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new ta((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                kd2 kd2Var = (kd2) arrayList.get(i2);
                int i3 = kd2Var.d;
                if (i3 > 0) {
                    kd2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        ld2 ld2Var = this.a;
        t87 t87Var = ld2Var.T5;
        if (t87Var != null) {
            TLRPC.MessageMedia m1 = t87.m1(t87Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (ld2Var.i7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), ld2Var.i7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = ld2Var.i7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = ld2Var.Z4;
                if (!z5 && !ld2Var.a5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !ld2Var.a5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = pf6.M0(2131746891, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (t87Var.M0) {
                            charSequence = ol.G2(pf6.M0(2131746825, null), false, -ol.M(2.6666667f), 0.0f, 1.0f, 2131232249);
                            b = 82;
                        } else {
                            charSequence = ol.E2(pf6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = pf6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = pf6.M0(2131746870, null);
                    b = 83;
                } else if (!ld2Var.m6 && z6 && ((z5 && (!this.v || this.w)) || (ld2Var.a5 && pollResults.total_voters != 0))) {
                    charSequence = pf6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        gn8 gn8Var = new gn8(ld2Var, ld2Var.gc);
                        this.k = gn8Var;
                        gn8Var.setCallback(ld2Var);
                        gn8Var.a.setCallback(ld2Var);
                        gn8Var.d.setCallback(ld2Var);
                    }
                    ld2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    ld2Var.u2 = true;
                    ld2Var.y2 = b;
                    ld2Var.y0();
                }
                ld2Var.c0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        sm8 sm8Var;
        sm8 sm8Var2;
        ld2 ld2Var = this.a;
        t87 t87Var = ld2Var.T5;
        if (t87Var != null && t87Var.D == 17 && !t87Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) ld2Var.P1(motionEvent);
            sm8 sm8Var3 = this.m;
            if (sm8Var3 != null) {
                if (sm8Var3.Y && sm8Var3.a.f && sm8Var3.L.e(x - sm8Var3.M, P1 - sm8Var3.N, action)) {
                    if (action == 0) {
                        ld2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
                sm8 sm8Var4 = this.m;
                if ((sm8Var4.Y || sm8Var4.X) && sm8Var4.k(x, P1, action)) {
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
            }
            if (ld2Var.T5.L0 && (sm8Var2 = this.n) != null) {
                if (sm8Var2.Y && sm8Var2.a.f && sm8Var2.L.e(x - sm8Var2.M, P1 - sm8Var2.N, action)) {
                    if (action == 0) {
                        ld2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
                sm8 sm8Var5 = this.n;
                if ((sm8Var5.Y || sm8Var5.X) && sm8Var5.k(x, P1, action)) {
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                sm8 sm8Var6 = this.m;
                if (sm8Var6 != null && sm8Var6.T && sm8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    ld2Var.invalidate();
                    return true;
                } else if (ld2Var.T5.L0 && (sm8Var = this.n) != null && sm8Var.T && sm8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    ld2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                ld2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    sm8 sm8Var7 = this.m;
                    ImageReceiver imageReceiver = sm8Var7.b;
                    TLRPC.MessageMedia messageMedia = sm8Var7.U;
                    fd2 fd2Var = ld2Var.ib;
                    if (fd2Var != null) {
                        fd2Var.p(ld2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    sm8 sm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = sm8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = sm8Var8.U;
                    fd2 fd2Var2 = ld2Var.ib;
                    if (fd2Var2 != null) {
                        fd2Var2.p(ld2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                ld2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.T4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((kd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        cm8 cm8Var = this.l;
        if (cm8Var != null) {
            cm8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.t87 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.i(t87, boolean):void");
    }

    public final void j(long j) {
        id0 id0Var;
        t87 t87Var;
        float f;
        ld2 ld2Var = this.a;
        ArrayList arrayList = ld2Var.T4;
        if (ld2Var.c5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = ld2Var.k5 + ((float) j);
            ld2Var.k5 = f2;
            if (f2 >= 500.0f) {
                ld2Var.k5 = 500.0f;
                f2 = 500.0f;
            }
            if (ld2Var.j5) {
                ld2Var.h5 = (ol.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!ld2Var.i5) {
                    i = 270;
                }
                ld2Var.h5 = 4.0f - ((1.0f - ol.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (ld2Var.k5 == 500.0f) {
                boolean z = ld2Var.j5;
                if (z) {
                    this.E += 270.0f;
                    ld2Var.h5 = -266.0f;
                }
                ld2Var.j5 = !z;
                if (ld2Var.i5) {
                    ld2Var.i5 = false;
                }
                ld2Var.k5 = 0.0f;
            }
            ld2Var.invalidate();
        }
        if (ld2Var.u5 && ((t87Var = ld2Var.T5) == null || !t87Var.L0)) {
            float f3 = ld2Var.v5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                ld2Var.v5 = f4;
                if (f4 > 1.0f) {
                    ld2Var.v5 = 1.0f;
                }
                ld2Var.invalidate();
            }
        } else {
            float f5 = ld2Var.v5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                ld2Var.v5 = f6;
                if (f6 < 0.0f) {
                    ld2Var.v5 = 0.0f;
                }
                ld2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = ld2Var.U4 + ((float) j);
            ld2Var.U4 = f7;
            if (f7 >= 300.0f) {
                ld2Var.U4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = ol.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                ld2Var.c5 = false;
                if (ld2Var.e5 && ld2Var.f5 && (id0Var = this.I) != null) {
                    id0Var.d(null, false);
                }
                ld2Var.e5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((kd2) arrayList.get(i2)).k = false;
                }
            }
            ld2Var.invalidate();
        }
    }
}
