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
public final class kg2 {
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
    public final eg2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public z23 j;
    public bz8 k;
    public xx8 l;
    public ny8 m;
    public ny8 n;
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

    public kg2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                cg2 cg2Var = (cg2) arrayList.get(i2);
                int i3 = cg2Var.d;
                if (i3 > 0) {
                    cg2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        eg2 eg2Var = this.a;
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var != null) {
            TLRPC.MessageMedia q1 = fi7.q1(fi7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
                byte b = 0;
                if (eg2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), eg2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = eg2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = eg2Var.c5;
                if (!z5 && !eg2Var.d5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !eg2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = xo6.M0(2131746738, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (fi7Var.M0) {
                            charSequence = cn.J2(xo6.M0(2131746672, null), false, -cn.M(2.6666667f), 0.0f, 1.0f, 2131232256);
                            b = 82;
                        } else {
                            charSequence = cn.H2(xo6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = xo6.a0(null, null, 2131746666, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = xo6.M0(2131746717, null);
                    b = 83;
                } else if (!eg2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (eg2Var.d5 && pollResults.total_voters != 0))) {
                    charSequence = xo6.a0(null, null, 2131746666, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        bz8 bz8Var = new bz8(eg2Var, eg2Var.pc);
                        this.k = bz8Var;
                        bz8Var.setCallback(eg2Var);
                        bz8Var.a.setCallback(eg2Var);
                        bz8Var.d.setCallback(eg2Var);
                    }
                    eg2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    eg2Var.x2 = true;
                    eg2Var.B2 = b;
                    eg2Var.y0();
                }
                eg2Var.X(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        ny8 ny8Var;
        ny8 ny8Var2;
        eg2 eg2Var = this.a;
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var != null && fi7Var.D == 17 && !fi7Var.z4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int S1 = (int) eg2Var.S1(motionEvent);
            ny8 ny8Var3 = this.m;
            if (ny8Var3 != null) {
                if (ny8Var3.b0 && ny8Var3.a.f && ny8Var3.O.e(x - ny8Var3.P, S1 - ny8Var3.Q, action)) {
                    if (action == 0) {
                        eg2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
                ny8 ny8Var4 = this.m;
                if ((ny8Var4.b0 || ny8Var4.a0) && ny8Var4.h(x, S1, action)) {
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
            }
            if (eg2Var.W5.L0 && (ny8Var2 = this.n) != null) {
                if (ny8Var2.b0 && ny8Var2.a.f && ny8Var2.O.e(x - ny8Var2.P, S1 - ny8Var2.Q, action)) {
                    if (action == 0) {
                        eg2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
                ny8 ny8Var5 = this.n;
                if ((ny8Var5.b0 || ny8Var5.a0) && ny8Var5.h(x, S1, action)) {
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                ny8 ny8Var6 = this.m;
                if (ny8Var6 != null && ny8Var6.W && ny8Var6.getBounds().contains(x, S1)) {
                    this.G = (byte) -2;
                    eg2Var.invalidate();
                    return true;
                } else if (eg2Var.W5.L0 && (ny8Var = this.n) != null && ny8Var.W && ny8Var.getBounds().contains(x, S1)) {
                    this.G = (byte) -3;
                    eg2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                eg2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    ny8 ny8Var7 = this.m;
                    ImageReceiver imageReceiver = ny8Var7.b;
                    TLRPC.MessageMedia messageMedia = ny8Var7.X;
                    xf2 xf2Var = eg2Var.rb;
                    if (xf2Var != null) {
                        xf2Var.o(eg2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    ny8 ny8Var8 = this.n;
                    ImageReceiver imageReceiver2 = ny8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = ny8Var8.X;
                    xf2 xf2Var2 = eg2Var.rb;
                    if (xf2Var2 != null) {
                        xf2Var2.o(eg2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                eg2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((cg2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        xx8 xx8Var = this.l;
        if (xx8Var != null) {
            xx8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.fi7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.i(fi7, boolean):void");
    }

    public final void j(long j) {
        ff0 ff0Var;
        fi7 fi7Var;
        float f;
        eg2 eg2Var = this.a;
        ArrayList arrayList = eg2Var.W4;
        if (eg2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = eg2Var.n5 + ((float) j);
            eg2Var.n5 = f2;
            if (f2 >= 500.0f) {
                eg2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (eg2Var.m5) {
                eg2Var.k5 = (cn.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!eg2Var.l5) {
                    i = 270;
                }
                eg2Var.k5 = 4.0f - ((1.0f - cn.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (eg2Var.n5 == 500.0f) {
                boolean z = eg2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    eg2Var.k5 = -266.0f;
                }
                eg2Var.m5 = !z;
                if (eg2Var.l5) {
                    eg2Var.l5 = false;
                }
                eg2Var.n5 = 0.0f;
            }
            eg2Var.invalidate();
        }
        if (eg2Var.x5 && ((fi7Var = eg2Var.W5) == null || !fi7Var.L0)) {
            float f3 = eg2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                eg2Var.y5 = f4;
                if (f4 > 1.0f) {
                    eg2Var.y5 = 1.0f;
                }
                eg2Var.invalidate();
            }
        } else {
            float f5 = eg2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                eg2Var.y5 = f6;
                if (f6 < 0.0f) {
                    eg2Var.y5 = 0.0f;
                }
                eg2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = eg2Var.X4 + ((float) j);
            eg2Var.X4 = f7;
            if (f7 >= 300.0f) {
                eg2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = cn.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                eg2Var.f5 = false;
                if (eg2Var.h5 && eg2Var.i5 && (ff0Var = this.I) != null) {
                    ff0Var.d(null, false);
                }
                eg2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((cg2) arrayList.get(i2)).k = false;
                }
            }
            eg2Var.invalidate();
        }
    }
}
