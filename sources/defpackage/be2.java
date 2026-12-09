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
public final class be2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public td0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final vd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public i03 j;
    public bq8 k;
    public xo8 l;
    public np8 m;
    public np8 n;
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

    public be2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                ud2 ud2Var = (ud2) arrayList.get(i2);
                int i3 = ud2Var.d;
                if (i3 > 0) {
                    ud2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        vd2 vd2Var = this.a;
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var != null) {
            TLRPC.MessageMedia n1 = pa7.n1(pa7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (vd2Var.h7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), vd2Var.h7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = vd2Var.h7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = vd2Var.Y4;
                if (!z5 && !vd2Var.Z4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !vd2Var.Z4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = kh6.M0(2131746843, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (pa7Var.M0) {
                            charSequence = bm.I2(kh6.M0(2131746777, null), false, -bm.M(2.6666667f), 0.0f, 1.0f, 2131232251);
                            b = 82;
                        } else {
                            charSequence = bm.G2(kh6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = kh6.a0(null, null, 2131746771, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = kh6.M0(2131746822, null);
                    b = 83;
                } else if (!vd2Var.l6 && z6 && ((z5 && (!this.v || this.w)) || (vd2Var.Z4 && pollResults.total_voters != 0))) {
                    charSequence = kh6.a0(null, null, 2131746771, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        bq8 bq8Var = new bq8(vd2Var, vd2Var.fc);
                        this.k = bq8Var;
                        bq8Var.setCallback(vd2Var);
                        bq8Var.a.setCallback(vd2Var);
                        bq8Var.d.setCallback(vd2Var);
                    }
                    vd2Var.y2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    vd2Var.t2 = true;
                    vd2Var.x2 = b;
                    vd2Var.w0();
                }
                vd2Var.Z(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        np8 np8Var;
        np8 np8Var2;
        vd2 vd2Var = this.a;
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var != null && pa7Var.D == 17 && !pa7Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int O1 = (int) vd2Var.O1(motionEvent);
            np8 np8Var3 = this.m;
            if (np8Var3 != null) {
                if (np8Var3.Y && np8Var3.a.f && np8Var3.L.e(x - np8Var3.M, O1 - np8Var3.N, action)) {
                    if (action == 0) {
                        vd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
                np8 np8Var4 = this.m;
                if ((np8Var4.Y || np8Var4.X) && np8Var4.k(x, O1, action)) {
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
            }
            if (vd2Var.S5.L0 && (np8Var2 = this.n) != null) {
                if (np8Var2.Y && np8Var2.a.f && np8Var2.L.e(x - np8Var2.M, O1 - np8Var2.N, action)) {
                    if (action == 0) {
                        vd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
                np8 np8Var5 = this.n;
                if ((np8Var5.Y || np8Var5.X) && np8Var5.k(x, O1, action)) {
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                np8 np8Var6 = this.m;
                if (np8Var6 != null && np8Var6.T && np8Var6.getBounds().contains(x, O1)) {
                    this.G = (byte) -2;
                    vd2Var.invalidate();
                    return true;
                } else if (vd2Var.S5.L0 && (np8Var = this.n) != null && np8Var.T && np8Var.getBounds().contains(x, O1)) {
                    this.G = (byte) -3;
                    vd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                vd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    np8 np8Var7 = this.m;
                    ImageReceiver imageReceiver = np8Var7.b;
                    TLRPC.MessageMedia messageMedia = np8Var7.U;
                    pd2 pd2Var = vd2Var.hb;
                    if (pd2Var != null) {
                        pd2Var.m(vd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    np8 np8Var8 = this.n;
                    ImageReceiver imageReceiver2 = np8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = np8Var8.U;
                    pd2 pd2Var2 = vd2Var.hb;
                    if (pd2Var2 != null) {
                        pd2Var2.m(vd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                vd2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.S4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ud2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        xo8 xo8Var = this.l;
        if (xo8Var != null) {
            xo8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.pa7 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.i(pa7, boolean):void");
    }

    public final void j(long j) {
        td0 td0Var;
        pa7 pa7Var;
        float f;
        vd2 vd2Var = this.a;
        ArrayList arrayList = vd2Var.S4;
        if (vd2Var.b5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = vd2Var.j5 + ((float) j);
            vd2Var.j5 = f2;
            if (f2 >= 500.0f) {
                vd2Var.j5 = 500.0f;
                f2 = 500.0f;
            }
            if (vd2Var.i5) {
                vd2Var.g5 = (bm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!vd2Var.h5) {
                    i = 270;
                }
                vd2Var.g5 = 4.0f - ((1.0f - bm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (vd2Var.j5 == 500.0f) {
                boolean z = vd2Var.i5;
                if (z) {
                    this.E += 270.0f;
                    vd2Var.g5 = -266.0f;
                }
                vd2Var.i5 = !z;
                if (vd2Var.h5) {
                    vd2Var.h5 = false;
                }
                vd2Var.j5 = 0.0f;
            }
            vd2Var.invalidate();
        }
        if (vd2Var.t5 && ((pa7Var = vd2Var.S5) == null || !pa7Var.L0)) {
            float f3 = vd2Var.u5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                vd2Var.u5 = f4;
                if (f4 > 1.0f) {
                    vd2Var.u5 = 1.0f;
                }
                vd2Var.invalidate();
            }
        } else {
            float f5 = vd2Var.u5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                vd2Var.u5 = f6;
                if (f6 < 0.0f) {
                    vd2Var.u5 = 0.0f;
                }
                vd2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = vd2Var.T4 + ((float) j);
            vd2Var.T4 = f7;
            if (f7 >= 300.0f) {
                vd2Var.T4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = bm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                vd2Var.b5 = false;
                if (vd2Var.d5 && vd2Var.e5 && (td0Var = this.I) != null) {
                    td0Var.d(null, false);
                }
                vd2Var.d5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((ud2) arrayList.get(i2)).k = false;
                }
            }
            vd2Var.invalidate();
        }
    }
}
