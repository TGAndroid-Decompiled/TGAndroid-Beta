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
public final class sd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public jd0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final md2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public zz2 j;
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

    public sd2(md2 md2Var) {
        this.a = md2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new ta((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                ld2 ld2Var = (ld2) arrayList.get(i2);
                int i3 = ld2Var.d;
                if (i3 > 0) {
                    ld2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        md2 md2Var = this.a;
        u87 u87Var = md2Var.T5;
        if (u87Var != null) {
            TLRPC.MessageMedia n1 = u87.n1(u87Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (md2Var.i7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), md2Var.i7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = md2Var.i7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = md2Var.Z4;
                if (!z5 && !md2Var.a5 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !md2Var.a5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = qf6.M0(2131746891, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (u87Var.M0) {
                            charSequence = pl.H2(qf6.M0(2131746825, null), false, -pl.M(2.6666667f), 0.0f, 1.0f, 2131232249);
                            b = 82;
                        } else {
                            charSequence = pl.F2(qf6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = qf6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = qf6.M0(2131746870, null);
                    b = 83;
                } else if (!md2Var.m6 && z6 && ((z5 && (!this.v || this.w)) || (md2Var.a5 && pollResults.total_voters != 0))) {
                    charSequence = qf6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        gn8 gn8Var = new gn8(md2Var, md2Var.gc);
                        this.k = gn8Var;
                        gn8Var.setCallback(md2Var);
                        gn8Var.a.setCallback(md2Var);
                        gn8Var.d.setCallback(md2Var);
                    }
                    md2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    md2Var.u2 = true;
                    md2Var.y2 = b;
                    md2Var.y0();
                }
                md2Var.c0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        sm8 sm8Var;
        sm8 sm8Var2;
        md2 md2Var = this.a;
        u87 u87Var = md2Var.T5;
        if (u87Var != null && u87Var.D == 17 && !u87Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) md2Var.P1(motionEvent);
            sm8 sm8Var3 = this.m;
            if (sm8Var3 != null) {
                if (sm8Var3.Y && sm8Var3.a.f && sm8Var3.L.e(x - sm8Var3.M, P1 - sm8Var3.N, action)) {
                    if (action == 0) {
                        md2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    md2Var.g1 = true;
                    md2Var.invalidate();
                    return true;
                }
                sm8 sm8Var4 = this.m;
                if ((sm8Var4.Y || sm8Var4.X) && sm8Var4.k(x, P1, action)) {
                    md2Var.g1 = true;
                    md2Var.invalidate();
                    return true;
                }
            }
            if (md2Var.T5.L0 && (sm8Var2 = this.n) != null) {
                if (sm8Var2.Y && sm8Var2.a.f && sm8Var2.L.e(x - sm8Var2.M, P1 - sm8Var2.N, action)) {
                    if (action == 0) {
                        md2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    md2Var.g1 = true;
                    md2Var.invalidate();
                    return true;
                }
                sm8 sm8Var5 = this.n;
                if ((sm8Var5.Y || sm8Var5.X) && sm8Var5.k(x, P1, action)) {
                    md2Var.g1 = true;
                    md2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                sm8 sm8Var6 = this.m;
                if (sm8Var6 != null && sm8Var6.T && sm8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    md2Var.invalidate();
                    return true;
                } else if (md2Var.T5.L0 && (sm8Var = this.n) != null && sm8Var.T && sm8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    md2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                md2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    sm8 sm8Var7 = this.m;
                    ImageReceiver imageReceiver = sm8Var7.b;
                    TLRPC.MessageMedia messageMedia = sm8Var7.U;
                    gd2 gd2Var = md2Var.ib;
                    if (gd2Var != null) {
                        gd2Var.p(md2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    sm8 sm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = sm8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = sm8Var8.U;
                    gd2 gd2Var2 = md2Var.ib;
                    if (gd2Var2 != null) {
                        gd2Var2.p(md2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                md2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.T4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ld2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        cm8 cm8Var = this.l;
        if (cm8Var != null) {
            cm8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.u87 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd2.i(u87, boolean):void");
    }

    public final void j(long j) {
        jd0 jd0Var;
        u87 u87Var;
        float f;
        md2 md2Var = this.a;
        ArrayList arrayList = md2Var.T4;
        if (md2Var.c5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = md2Var.k5 + ((float) j);
            md2Var.k5 = f2;
            if (f2 >= 500.0f) {
                md2Var.k5 = 500.0f;
                f2 = 500.0f;
            }
            if (md2Var.j5) {
                md2Var.h5 = (pl.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!md2Var.i5) {
                    i = 270;
                }
                md2Var.h5 = 4.0f - ((1.0f - pl.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (md2Var.k5 == 500.0f) {
                boolean z = md2Var.j5;
                if (z) {
                    this.E += 270.0f;
                    md2Var.h5 = -266.0f;
                }
                md2Var.j5 = !z;
                if (md2Var.i5) {
                    md2Var.i5 = false;
                }
                md2Var.k5 = 0.0f;
            }
            md2Var.invalidate();
        }
        if (md2Var.u5 && ((u87Var = md2Var.T5) == null || !u87Var.L0)) {
            float f3 = md2Var.v5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                md2Var.v5 = f4;
                if (f4 > 1.0f) {
                    md2Var.v5 = 1.0f;
                }
                md2Var.invalidate();
            }
        } else {
            float f5 = md2Var.v5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                md2Var.v5 = f6;
                if (f6 < 0.0f) {
                    md2Var.v5 = 0.0f;
                }
                md2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = md2Var.U4 + ((float) j);
            md2Var.U4 = f7;
            if (f7 >= 300.0f) {
                md2Var.U4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = pl.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                md2Var.c5 = false;
                if (md2Var.e5 && md2Var.f5 && (jd0Var = this.I) != null) {
                    jd0Var.d(null, false);
                }
                md2Var.e5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((ld2) arrayList.get(i2)).k = false;
                }
            }
            md2Var.invalidate();
        }
    }
}
