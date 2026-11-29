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
public final class hd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ld0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final bd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public hz2 j;
    public mk8 k;
    public ij8 l;
    public yj8 m;
    public yj8 n;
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

    public hd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new ta((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                ad2 ad2Var = (ad2) arrayList.get(i2);
                int i3 = ad2Var.d;
                if (i3 > 0) {
                    ad2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        bd2 bd2Var = this.a;
        s67 s67Var = bd2Var.Q5;
        if (s67Var != null) {
            TLRPC.MessageMedia m1 = s67.m1(s67Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (bd2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), bd2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = bd2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = bd2Var.W4;
                if (!z5 && !bd2Var.X4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !bd2Var.X4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = nd6.M0(2131746872, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (s67Var.M0) {
                            charSequence = hm.F2(nd6.M0(2131746806, null), false, -hm.L(2.6666667f), 0.0f, 1.0f, 2131232247);
                            b = 82;
                        } else {
                            charSequence = hm.D2(nd6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = nd6.a0(null, null, 2131746800, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = nd6.M0(2131746851, null);
                    b = 83;
                } else if (!bd2Var.j6 && z6 && ((z5 && (!this.v || this.w)) || (bd2Var.X4 && pollResults.total_voters != 0))) {
                    charSequence = nd6.a0(null, null, 2131746800, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        mk8 mk8Var = new mk8(bd2Var, bd2Var.dc);
                        this.k = mk8Var;
                        mk8Var.setCallback(bd2Var);
                        mk8Var.a.setCallback(bd2Var);
                        mk8Var.d.setCallback(bd2Var);
                    }
                    bd2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    bd2Var.u2 = true;
                    bd2Var.y2 = b;
                    bd2Var.y0();
                }
                bd2Var.c0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        yj8 yj8Var;
        yj8 yj8Var2;
        bd2 bd2Var = this.a;
        s67 s67Var = bd2Var.Q5;
        if (s67Var != null && s67Var.D == 17 && !s67Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) bd2Var.P1(motionEvent);
            yj8 yj8Var3 = this.m;
            if (yj8Var3 != null) {
                if (yj8Var3.Y && yj8Var3.a.f && yj8Var3.L.e(x - yj8Var3.M, P1 - yj8Var3.N, action)) {
                    if (action == 0) {
                        bd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
                yj8 yj8Var4 = this.m;
                if ((yj8Var4.Y || yj8Var4.X) && yj8Var4.k(x, P1, action)) {
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
            }
            if (bd2Var.Q5.L0 && (yj8Var2 = this.n) != null) {
                if (yj8Var2.Y && yj8Var2.a.f && yj8Var2.L.e(x - yj8Var2.M, P1 - yj8Var2.N, action)) {
                    if (action == 0) {
                        bd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
                yj8 yj8Var5 = this.n;
                if ((yj8Var5.Y || yj8Var5.X) && yj8Var5.k(x, P1, action)) {
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                yj8 yj8Var6 = this.m;
                if (yj8Var6 != null && yj8Var6.T && yj8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    bd2Var.invalidate();
                    return true;
                } else if (bd2Var.Q5.L0 && (yj8Var = this.n) != null && yj8Var.T && yj8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    bd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                bd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    yj8 yj8Var7 = this.m;
                    ImageReceiver imageReceiver = yj8Var7.b;
                    TLRPC.MessageMedia messageMedia = yj8Var7.U;
                    vc2 vc2Var = bd2Var.fb;
                    if (vc2Var != null) {
                        vc2Var.m(bd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    yj8 yj8Var8 = this.n;
                    ImageReceiver imageReceiver2 = yj8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = yj8Var8.U;
                    vc2 vc2Var2 = bd2Var.fb;
                    if (vc2Var2 != null) {
                        vc2Var2.m(bd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                bd2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ad2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ij8 ij8Var = this.l;
        if (ij8Var != null) {
            ij8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.s67 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.i(s67, boolean):void");
    }

    public final void j(long j) {
        ld0 ld0Var;
        s67 s67Var;
        float f;
        bd2 bd2Var = this.a;
        ArrayList arrayList = bd2Var.Q4;
        if (bd2Var.Z4) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = bd2Var.h5 + ((float) j);
            bd2Var.h5 = f2;
            if (f2 >= 500.0f) {
                bd2Var.h5 = 500.0f;
                f2 = 500.0f;
            }
            if (bd2Var.g5) {
                bd2Var.e5 = (hm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!bd2Var.f5) {
                    i = 270;
                }
                bd2Var.e5 = 4.0f - ((1.0f - hm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (bd2Var.h5 == 500.0f) {
                boolean z = bd2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    bd2Var.e5 = -266.0f;
                }
                bd2Var.g5 = !z;
                if (bd2Var.f5) {
                    bd2Var.f5 = false;
                }
                bd2Var.h5 = 0.0f;
            }
            bd2Var.invalidate();
        }
        if (bd2Var.r5 && ((s67Var = bd2Var.Q5) == null || !s67Var.L0)) {
            float f3 = bd2Var.s5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                bd2Var.s5 = f4;
                if (f4 > 1.0f) {
                    bd2Var.s5 = 1.0f;
                }
                bd2Var.invalidate();
            }
        } else {
            float f5 = bd2Var.s5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                bd2Var.s5 = f6;
                if (f6 < 0.0f) {
                    bd2Var.s5 = 0.0f;
                }
                bd2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = bd2Var.R4 + ((float) j);
            bd2Var.R4 = f7;
            if (f7 >= 300.0f) {
                bd2Var.R4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = hm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                bd2Var.Z4 = false;
                if (bd2Var.b5 && bd2Var.c5 && (ld0Var = this.I) != null) {
                    ld0Var.d(null, false);
                }
                bd2Var.b5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((ad2) arrayList.get(i2)).k = false;
                }
            }
            bd2Var.invalidate();
        }
    }
}
