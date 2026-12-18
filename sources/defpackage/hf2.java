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
public final class hf2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public fe0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final bf2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public x13 j;
    public ox8 k;
    public kw8 l;
    public ax8 m;
    public ax8 n;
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

    public hf2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                af2 af2Var = (af2) arrayList.get(i2);
                int i3 = af2Var.d;
                if (i3 > 0) {
                    af2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        bf2 bf2Var = this.a;
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var != null) {
            TLRPC.MessageMedia n1 = ug7.n1(ug7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (bf2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), bf2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = bf2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = bf2Var.c5;
                if (!z5 && !bf2Var.d5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !bf2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = on6.M0(2131746783, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (ug7Var.M0) {
                            charSequence = cm.I2(on6.M0(2131746717, null), false, -cm.M(2.6666667f), 0.0f, 1.0f, 2131232255);
                            b = 82;
                        } else {
                            charSequence = cm.G2(on6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = on6.a0(null, null, 2131746711, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = on6.M0(2131746762, null);
                    b = 83;
                } else if (!bf2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (bf2Var.d5 && pollResults.total_voters != 0))) {
                    charSequence = on6.a0(null, null, 2131746711, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ox8 ox8Var = new ox8(bf2Var, bf2Var.pc);
                        this.k = ox8Var;
                        ox8Var.setCallback(bf2Var);
                        ox8Var.a.setCallback(bf2Var);
                        ox8Var.d.setCallback(bf2Var);
                    }
                    bf2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    bf2Var.x2 = true;
                    bf2Var.B2 = b;
                    bf2Var.w0();
                }
                bf2Var.Y(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        ax8 ax8Var;
        ax8 ax8Var2;
        bf2 bf2Var = this.a;
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var != null && ug7Var.D == 17 && !ug7Var.s4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) bf2Var.P1(motionEvent);
            ax8 ax8Var3 = this.m;
            if (ax8Var3 != null) {
                if (ax8Var3.b0 && ax8Var3.a.f && ax8Var3.O.e(x - ax8Var3.P, P1 - ax8Var3.Q, action)) {
                    if (action == 0) {
                        bf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
                ax8 ax8Var4 = this.m;
                if ((ax8Var4.b0 || ax8Var4.a0) && ax8Var4.k(x, P1, action)) {
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
            }
            if (bf2Var.W5.L0 && (ax8Var2 = this.n) != null) {
                if (ax8Var2.b0 && ax8Var2.a.f && ax8Var2.O.e(x - ax8Var2.P, P1 - ax8Var2.Q, action)) {
                    if (action == 0) {
                        bf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
                ax8 ax8Var5 = this.n;
                if ((ax8Var5.b0 || ax8Var5.a0) && ax8Var5.k(x, P1, action)) {
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                ax8 ax8Var6 = this.m;
                if (ax8Var6 != null && ax8Var6.W && ax8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    bf2Var.invalidate();
                    return true;
                } else if (bf2Var.W5.L0 && (ax8Var = this.n) != null && ax8Var.W && ax8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    bf2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                bf2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    ax8 ax8Var7 = this.m;
                    ImageReceiver imageReceiver = ax8Var7.b;
                    TLRPC.MessageMedia messageMedia = ax8Var7.X;
                    ve2 ve2Var = bf2Var.rb;
                    if (ve2Var != null) {
                        ve2Var.p(bf2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    ax8 ax8Var8 = this.n;
                    ImageReceiver imageReceiver2 = ax8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = ax8Var8.X;
                    ve2 ve2Var2 = bf2Var.rb;
                    if (ve2Var2 != null) {
                        ve2Var2.p(bf2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                bf2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((af2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        kw8 kw8Var = this.l;
        if (kw8Var != null) {
            kw8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.ug7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf2.i(ug7, boolean):void");
    }

    public final void j(long j) {
        fe0 fe0Var;
        ug7 ug7Var;
        float f;
        bf2 bf2Var = this.a;
        ArrayList arrayList = bf2Var.W4;
        if (bf2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = bf2Var.n5 + ((float) j);
            bf2Var.n5 = f2;
            if (f2 >= 500.0f) {
                bf2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (bf2Var.m5) {
                bf2Var.k5 = (cm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!bf2Var.l5) {
                    i = 270;
                }
                bf2Var.k5 = 4.0f - ((1.0f - cm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (bf2Var.n5 == 500.0f) {
                boolean z = bf2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    bf2Var.k5 = -266.0f;
                }
                bf2Var.m5 = !z;
                if (bf2Var.l5) {
                    bf2Var.l5 = false;
                }
                bf2Var.n5 = 0.0f;
            }
            bf2Var.invalidate();
        }
        if (bf2Var.x5 && ((ug7Var = bf2Var.W5) == null || !ug7Var.L0)) {
            float f3 = bf2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                bf2Var.y5 = f4;
                if (f4 > 1.0f) {
                    bf2Var.y5 = 1.0f;
                }
                bf2Var.invalidate();
            }
        } else {
            float f5 = bf2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                bf2Var.y5 = f6;
                if (f6 < 0.0f) {
                    bf2Var.y5 = 0.0f;
                }
                bf2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = bf2Var.X4 + ((float) j);
            bf2Var.X4 = f7;
            if (f7 >= 300.0f) {
                bf2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = cm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                bf2Var.f5 = false;
                if (bf2Var.h5 && bf2Var.i5 && (fe0Var = this.I) != null) {
                    fe0Var.d(null, false);
                }
                bf2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((af2) arrayList.get(i2)).k = false;
                }
            }
            bf2Var.invalidate();
        }
    }
}
