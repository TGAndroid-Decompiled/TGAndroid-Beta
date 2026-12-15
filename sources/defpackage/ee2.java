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
public final class ee2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ud0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final yd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public s03 j;
    public uq8 k;
    public qp8 l;
    public gq8 m;
    public gq8 n;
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

    public ee2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                xd2 xd2Var = (xd2) arrayList.get(i2);
                int i3 = xd2Var.d;
                if (i3 > 0) {
                    xd2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        yd2 yd2Var = this.a;
        ab7 ab7Var = yd2Var.T5;
        if (ab7Var != null) {
            TLRPC.MessageMedia n1 = ab7.n1(ab7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (yd2Var.k7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), yd2Var.k7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = yd2Var.k7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = yd2Var.Z4;
                if (!z5 && !yd2Var.a5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !yd2Var.a5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = hi6.M0(2131746819, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (ab7Var.M0) {
                            charSequence = bm.I2(hi6.M0(2131746753, null), false, -bm.M(2.6666667f), 0.0f, 1.0f, 2131232251);
                            b = 82;
                        } else {
                            charSequence = bm.G2(hi6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = hi6.a0(null, null, 2131746747, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = hi6.M0(2131746798, null);
                    b = 83;
                } else if (!yd2Var.m6 && z6 && ((z5 && (!this.v || this.w)) || (yd2Var.a5 && pollResults.total_voters != 0))) {
                    charSequence = hi6.a0(null, null, 2131746747, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        uq8 uq8Var = new uq8(yd2Var, yd2Var.ic);
                        this.k = uq8Var;
                        uq8Var.setCallback(yd2Var);
                        uq8Var.a.setCallback(yd2Var);
                        uq8Var.d.setCallback(yd2Var);
                    }
                    yd2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    yd2Var.u2 = true;
                    yd2Var.y2 = b;
                    yd2Var.x0();
                }
                yd2Var.Z(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        gq8 gq8Var;
        gq8 gq8Var2;
        yd2 yd2Var = this.a;
        ab7 ab7Var = yd2Var.T5;
        if (ab7Var != null && ab7Var.D == 17 && !ab7Var.p4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int O1 = (int) yd2Var.O1(motionEvent);
            gq8 gq8Var3 = this.m;
            if (gq8Var3 != null) {
                if (gq8Var3.Y && gq8Var3.a.f && gq8Var3.L.e(x - gq8Var3.M, O1 - gq8Var3.N, action)) {
                    if (action == 0) {
                        yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
                gq8 gq8Var4 = this.m;
                if ((gq8Var4.Y || gq8Var4.X) && gq8Var4.k(x, O1, action)) {
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
            }
            if (yd2Var.T5.L0 && (gq8Var2 = this.n) != null) {
                if (gq8Var2.Y && gq8Var2.a.f && gq8Var2.L.e(x - gq8Var2.M, O1 - gq8Var2.N, action)) {
                    if (action == 0) {
                        yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
                gq8 gq8Var5 = this.n;
                if ((gq8Var5.Y || gq8Var5.X) && gq8Var5.k(x, O1, action)) {
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                gq8 gq8Var6 = this.m;
                if (gq8Var6 != null && gq8Var6.T && gq8Var6.getBounds().contains(x, O1)) {
                    this.G = (byte) -2;
                    yd2Var.invalidate();
                    return true;
                } else if (yd2Var.T5.L0 && (gq8Var = this.n) != null && gq8Var.T && gq8Var.getBounds().contains(x, O1)) {
                    this.G = (byte) -3;
                    yd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                yd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    gq8 gq8Var7 = this.m;
                    ImageReceiver imageReceiver = gq8Var7.b;
                    TLRPC.MessageMedia messageMedia = gq8Var7.U;
                    sd2 sd2Var = yd2Var.kb;
                    if (sd2Var != null) {
                        sd2Var.t(yd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    gq8 gq8Var8 = this.n;
                    ImageReceiver imageReceiver2 = gq8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = gq8Var8.U;
                    sd2 sd2Var2 = yd2Var.kb;
                    if (sd2Var2 != null) {
                        sd2Var2.t(yd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                yd2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.T4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((xd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        qp8 qp8Var = this.l;
        if (qp8Var != null) {
            qp8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.ab7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee2.i(ab7, boolean):void");
    }

    public final void j(long j) {
        ud0 ud0Var;
        ab7 ab7Var;
        float f;
        yd2 yd2Var = this.a;
        ArrayList arrayList = yd2Var.T4;
        if (yd2Var.c5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = yd2Var.k5 + ((float) j);
            yd2Var.k5 = f2;
            if (f2 >= 500.0f) {
                yd2Var.k5 = 500.0f;
                f2 = 500.0f;
            }
            if (yd2Var.j5) {
                yd2Var.h5 = (bm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!yd2Var.i5) {
                    i = 270;
                }
                yd2Var.h5 = 4.0f - ((1.0f - bm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (yd2Var.k5 == 500.0f) {
                boolean z = yd2Var.j5;
                if (z) {
                    this.E += 270.0f;
                    yd2Var.h5 = -266.0f;
                }
                yd2Var.j5 = !z;
                if (yd2Var.i5) {
                    yd2Var.i5 = false;
                }
                yd2Var.k5 = 0.0f;
            }
            yd2Var.invalidate();
        }
        if (yd2Var.u5 && ((ab7Var = yd2Var.T5) == null || !ab7Var.L0)) {
            float f3 = yd2Var.v5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                yd2Var.v5 = f4;
                if (f4 > 1.0f) {
                    yd2Var.v5 = 1.0f;
                }
                yd2Var.invalidate();
            }
        } else {
            float f5 = yd2Var.v5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                yd2Var.v5 = f6;
                if (f6 < 0.0f) {
                    yd2Var.v5 = 0.0f;
                }
                yd2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = yd2Var.U4 + ((float) j);
            yd2Var.U4 = f7;
            if (f7 >= 300.0f) {
                yd2Var.U4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = bm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                yd2Var.c5 = false;
                if (yd2Var.e5 && yd2Var.f5 && (ud0Var = this.I) != null) {
                    ud0Var.d(null, false);
                }
                yd2Var.e5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((xd2) arrayList.get(i2)).k = false;
                }
            }
            yd2Var.invalidate();
        }
    }
}
