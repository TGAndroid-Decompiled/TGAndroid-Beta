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
public final class jg2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ff0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final dg2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public x23 j;
    public by8 k;
    public xw8 l;
    public nx8 m;
    public nx8 n;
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

    public jg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                bg2 bg2Var = (bg2) arrayList.get(i2);
                int i3 = bg2Var.d;
                if (i3 > 0) {
                    bg2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        dg2 dg2Var = this.a;
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var != null) {
            TLRPC.MessageMedia q1 = qh7.q1(qh7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
                byte b = 0;
                if (dg2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), dg2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = dg2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = dg2Var.c5;
                if (!z5 && !dg2Var.d5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !dg2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = uo6.M0(2131746741, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (qh7Var.M0) {
                            charSequence = cn.J2(uo6.M0(2131746675, null), false, -cn.M(2.6666667f), 0.0f, 1.0f, 2131232256);
                            b = 82;
                        } else {
                            charSequence = cn.H2(uo6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = uo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = uo6.M0(2131746720, null);
                    b = 83;
                } else if (!dg2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (dg2Var.d5 && pollResults.total_voters != 0))) {
                    charSequence = uo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        by8 by8Var = new by8(dg2Var, dg2Var.pc);
                        this.k = by8Var;
                        by8Var.setCallback(dg2Var);
                        by8Var.a.setCallback(dg2Var);
                        by8Var.d.setCallback(dg2Var);
                    }
                    dg2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    dg2Var.x2 = true;
                    dg2Var.B2 = b;
                    dg2Var.y0();
                }
                dg2Var.X(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        nx8 nx8Var;
        nx8 nx8Var2;
        dg2 dg2Var = this.a;
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var != null && qh7Var.D == 17 && !qh7Var.z4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int S1 = (int) dg2Var.S1(motionEvent);
            nx8 nx8Var3 = this.m;
            if (nx8Var3 != null) {
                if (nx8Var3.b0 && nx8Var3.a.f && nx8Var3.O.e(x - nx8Var3.P, S1 - nx8Var3.Q, action)) {
                    if (action == 0) {
                        dg2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    dg2Var.j1 = true;
                    dg2Var.invalidate();
                    return true;
                }
                nx8 nx8Var4 = this.m;
                if ((nx8Var4.b0 || nx8Var4.a0) && nx8Var4.h(x, S1, action)) {
                    dg2Var.j1 = true;
                    dg2Var.invalidate();
                    return true;
                }
            }
            if (dg2Var.W5.L0 && (nx8Var2 = this.n) != null) {
                if (nx8Var2.b0 && nx8Var2.a.f && nx8Var2.O.e(x - nx8Var2.P, S1 - nx8Var2.Q, action)) {
                    if (action == 0) {
                        dg2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    dg2Var.j1 = true;
                    dg2Var.invalidate();
                    return true;
                }
                nx8 nx8Var5 = this.n;
                if ((nx8Var5.b0 || nx8Var5.a0) && nx8Var5.h(x, S1, action)) {
                    dg2Var.j1 = true;
                    dg2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                nx8 nx8Var6 = this.m;
                if (nx8Var6 != null && nx8Var6.W && nx8Var6.getBounds().contains(x, S1)) {
                    this.G = (byte) -2;
                    dg2Var.invalidate();
                    return true;
                } else if (dg2Var.W5.L0 && (nx8Var = this.n) != null && nx8Var.W && nx8Var.getBounds().contains(x, S1)) {
                    this.G = (byte) -3;
                    dg2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                dg2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    nx8 nx8Var7 = this.m;
                    ImageReceiver imageReceiver = nx8Var7.b;
                    TLRPC.MessageMedia messageMedia = nx8Var7.X;
                    wf2 wf2Var = dg2Var.rb;
                    if (wf2Var != null) {
                        wf2Var.o(dg2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    nx8 nx8Var8 = this.n;
                    ImageReceiver imageReceiver2 = nx8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = nx8Var8.X;
                    wf2 wf2Var2 = dg2Var.rb;
                    if (wf2Var2 != null) {
                        wf2Var2.o(dg2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                dg2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((bg2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        xw8 xw8Var = this.l;
        if (xw8Var != null) {
            xw8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.qh7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.i(qh7, boolean):void");
    }

    public final void j(long j) {
        ff0 ff0Var;
        qh7 qh7Var;
        float f;
        dg2 dg2Var = this.a;
        ArrayList arrayList = dg2Var.W4;
        if (dg2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = dg2Var.n5 + ((float) j);
            dg2Var.n5 = f2;
            if (f2 >= 500.0f) {
                dg2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (dg2Var.m5) {
                dg2Var.k5 = (cn.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!dg2Var.l5) {
                    i = 270;
                }
                dg2Var.k5 = 4.0f - ((1.0f - cn.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (dg2Var.n5 == 500.0f) {
                boolean z = dg2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    dg2Var.k5 = -266.0f;
                }
                dg2Var.m5 = !z;
                if (dg2Var.l5) {
                    dg2Var.l5 = false;
                }
                dg2Var.n5 = 0.0f;
            }
            dg2Var.invalidate();
        }
        if (dg2Var.x5 && ((qh7Var = dg2Var.W5) == null || !qh7Var.L0)) {
            float f3 = dg2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                dg2Var.y5 = f4;
                if (f4 > 1.0f) {
                    dg2Var.y5 = 1.0f;
                }
                dg2Var.invalidate();
            }
        } else {
            float f5 = dg2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                dg2Var.y5 = f6;
                if (f6 < 0.0f) {
                    dg2Var.y5 = 0.0f;
                }
                dg2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = dg2Var.X4 + ((float) j);
            dg2Var.X4 = f7;
            if (f7 >= 300.0f) {
                dg2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = cn.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                dg2Var.f5 = false;
                if (dg2Var.h5 && dg2Var.i5 && (ff0Var = this.I) != null) {
                    ff0Var.d(null, false);
                }
                dg2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((bg2) arrayList.get(i2)).k = false;
                }
            }
            dg2Var.invalidate();
        }
    }
}
