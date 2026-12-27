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
public final class cg2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public df0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final wf2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public r23 j;
    public wy8 k;
    public sx8 l;
    public iy8 m;
    public iy8 n;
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

    public cg2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                uf2 uf2Var = (uf2) arrayList.get(i2);
                int i3 = uf2Var.d;
                if (i3 > 0) {
                    uf2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        wf2 wf2Var = this.a;
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var != null) {
            TLRPC.MessageMedia q1 = vh7.q1(vh7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
                byte b = 0;
                if (wf2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), wf2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = wf2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = wf2Var.c5;
                if (!z5 && !wf2Var.d5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !wf2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = qo6.M0(2131746741, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (vh7Var.M0) {
                            charSequence = an.K2(qo6.M0(2131746675, null), false, -an.M(2.6666667f), 0.0f, 1.0f, 2131232256);
                            b = 82;
                        } else {
                            charSequence = an.I2(qo6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = qo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = qo6.M0(2131746720, null);
                    b = 83;
                } else if (!wf2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (wf2Var.d5 && pollResults.total_voters != 0))) {
                    charSequence = qo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        wy8 wy8Var = new wy8(wf2Var, wf2Var.pc);
                        this.k = wy8Var;
                        wy8Var.setCallback(wf2Var);
                        wy8Var.a.setCallback(wf2Var);
                        wy8Var.d.setCallback(wf2Var);
                    }
                    wf2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    wf2Var.x2 = true;
                    wf2Var.B2 = b;
                    wf2Var.y0();
                }
                wf2Var.X(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        iy8 iy8Var;
        iy8 iy8Var2;
        wf2 wf2Var = this.a;
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var != null && vh7Var.D == 17 && !vh7Var.z4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int T1 = (int) wf2Var.T1(motionEvent);
            iy8 iy8Var3 = this.m;
            if (iy8Var3 != null) {
                if (iy8Var3.b0 && iy8Var3.a.f && iy8Var3.O.e(x - iy8Var3.P, T1 - iy8Var3.Q, action)) {
                    if (action == 0) {
                        wf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
                iy8 iy8Var4 = this.m;
                if ((iy8Var4.b0 || iy8Var4.a0) && iy8Var4.h(x, T1, action)) {
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
            }
            if (wf2Var.W5.L0 && (iy8Var2 = this.n) != null) {
                if (iy8Var2.b0 && iy8Var2.a.f && iy8Var2.O.e(x - iy8Var2.P, T1 - iy8Var2.Q, action)) {
                    if (action == 0) {
                        wf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
                iy8 iy8Var5 = this.n;
                if ((iy8Var5.b0 || iy8Var5.a0) && iy8Var5.h(x, T1, action)) {
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                iy8 iy8Var6 = this.m;
                if (iy8Var6 != null && iy8Var6.W && iy8Var6.getBounds().contains(x, T1)) {
                    this.G = (byte) -2;
                    wf2Var.invalidate();
                    return true;
                } else if (wf2Var.W5.L0 && (iy8Var = this.n) != null && iy8Var.W && iy8Var.getBounds().contains(x, T1)) {
                    this.G = (byte) -3;
                    wf2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                wf2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    iy8 iy8Var7 = this.m;
                    ImageReceiver imageReceiver = iy8Var7.b;
                    TLRPC.MessageMedia messageMedia = iy8Var7.X;
                    pf2 pf2Var = wf2Var.rb;
                    if (pf2Var != null) {
                        pf2Var.q(wf2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    iy8 iy8Var8 = this.n;
                    ImageReceiver imageReceiver2 = iy8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = iy8Var8.X;
                    pf2 pf2Var2 = wf2Var.rb;
                    if (pf2Var2 != null) {
                        pf2Var2.q(wf2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                wf2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((uf2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        sx8 sx8Var = this.l;
        if (sx8Var != null) {
            sx8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.vh7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.i(vh7, boolean):void");
    }

    public final void j(long j) {
        df0 df0Var;
        vh7 vh7Var;
        float f;
        wf2 wf2Var = this.a;
        ArrayList arrayList = wf2Var.W4;
        if (wf2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = wf2Var.n5 + ((float) j);
            wf2Var.n5 = f2;
            if (f2 >= 500.0f) {
                wf2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (wf2Var.m5) {
                wf2Var.k5 = (an.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!wf2Var.l5) {
                    i = 270;
                }
                wf2Var.k5 = 4.0f - ((1.0f - an.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (wf2Var.n5 == 500.0f) {
                boolean z = wf2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    wf2Var.k5 = -266.0f;
                }
                wf2Var.m5 = !z;
                if (wf2Var.l5) {
                    wf2Var.l5 = false;
                }
                wf2Var.n5 = 0.0f;
            }
            wf2Var.invalidate();
        }
        if (wf2Var.x5 && ((vh7Var = wf2Var.W5) == null || !vh7Var.L0)) {
            float f3 = wf2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                wf2Var.y5 = f4;
                if (f4 > 1.0f) {
                    wf2Var.y5 = 1.0f;
                }
                wf2Var.invalidate();
            }
        } else {
            float f5 = wf2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                wf2Var.y5 = f6;
                if (f6 < 0.0f) {
                    wf2Var.y5 = 0.0f;
                }
                wf2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = wf2Var.X4 + ((float) j);
            wf2Var.X4 = f7;
            if (f7 >= 300.0f) {
                wf2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = an.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                wf2Var.f5 = false;
                if (wf2Var.h5 && wf2Var.i5 && (df0Var = this.I) != null) {
                    df0Var.d(null, false);
                }
                wf2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((uf2) arrayList.get(i2)).k = false;
                }
            }
            wf2Var.invalidate();
        }
    }
}
