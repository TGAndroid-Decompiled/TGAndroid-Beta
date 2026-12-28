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
public final class ud2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ke0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final od2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public wz2 j;
    public mq8 k;
    public ip8 l;
    public yp8 m;
    public yp8 n;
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

    public ud2(od2 od2Var) {
        this.a = od2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new ua((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                md2 md2Var = (md2) arrayList.get(i2);
                int i3 = md2Var.d;
                if (i3 > 0) {
                    md2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        od2 od2Var = this.a;
        xa7 xa7Var = od2Var.W5;
        if (xa7Var != null) {
            TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                byte b = 0;
                if (od2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), od2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = od2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                rjc rjcVar = tL_messageMediaPoll.results;
                boolean z5 = od2Var.c5;
                if (!z5 && !od2Var.d5 && this.w && rjcVar != null && rjcVar.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !od2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ojc ojcVar = tL_messageMediaPoll.poll;
                boolean z6 = ojcVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = ki6.M0(2131746741, null);
                    b = 84;
                } else if (z3 && (!ojcVar.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (xa7Var.M0) {
                            charSequence = nm.K2(ki6.M0(2131746675, null), false, -nm.M(2.6666667f), 0.0f, 1.0f, 2131232256);
                            b = 82;
                        } else {
                            charSequence = nm.I2(ki6.G(rjcVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = ki6.a0(null, null, 2131746669, Integer.valueOf(rjcVar.total_voters));
                        b = 80;
                    }
                } else if (ojcVar.multiple_choice && z4) {
                    charSequence = ki6.M0(2131746720, null);
                    b = 83;
                } else if (!od2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (od2Var.d5 && rjcVar.total_voters != 0))) {
                    charSequence = ki6.a0(null, null, 2131746669, Integer.valueOf(rjcVar.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        mq8 mq8Var = new mq8(od2Var, od2Var.pc);
                        this.k = mq8Var;
                        mq8Var.setCallback(od2Var);
                        mq8Var.a.setCallback(od2Var);
                        mq8Var.d.setCallback(od2Var);
                    }
                    od2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    od2Var.x2 = true;
                    od2Var.B2 = b;
                    od2Var.z0();
                }
                od2Var.Z(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        yp8 yp8Var;
        yp8 yp8Var2;
        od2 od2Var = this.a;
        xa7 xa7Var = od2Var.W5;
        if (xa7Var != null && xa7Var.D == 17 && !xa7Var.A4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int T1 = (int) od2Var.T1(motionEvent);
            yp8 yp8Var3 = this.m;
            if (yp8Var3 != null) {
                if (yp8Var3.b0 && yp8Var3.a.f && yp8Var3.O.e(x - yp8Var3.P, T1 - yp8Var3.Q, action)) {
                    if (action == 0) {
                        od2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
                yp8 yp8Var4 = this.m;
                if ((yp8Var4.b0 || yp8Var4.a0) && yp8Var4.k(x, T1, action)) {
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
            }
            if (od2Var.W5.L0 && (yp8Var2 = this.n) != null) {
                if (yp8Var2.b0 && yp8Var2.a.f && yp8Var2.O.e(x - yp8Var2.P, T1 - yp8Var2.Q, action)) {
                    if (action == 0) {
                        od2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
                yp8 yp8Var5 = this.n;
                if ((yp8Var5.b0 || yp8Var5.a0) && yp8Var5.k(x, T1, action)) {
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                yp8 yp8Var6 = this.m;
                if (yp8Var6 != null && yp8Var6.W && yp8Var6.getBounds().contains(x, T1)) {
                    this.G = (byte) -2;
                    od2Var.invalidate();
                    return true;
                } else if (od2Var.W5.L0 && (yp8Var = this.n) != null && yp8Var.W && yp8Var.getBounds().contains(x, T1)) {
                    this.G = (byte) -3;
                    od2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                od2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    yp8 yp8Var7 = this.m;
                    ImageReceiver imageReceiver = yp8Var7.b;
                    TLRPC.MessageMedia messageMedia = yp8Var7.X;
                    hd2 hd2Var = od2Var.rb;
                    if (hd2Var != null) {
                        hd2Var.r(od2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    yp8 yp8Var8 = this.n;
                    ImageReceiver imageReceiver2 = yp8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = yp8Var8.X;
                    hd2 hd2Var2 = od2Var.rb;
                    if (hd2Var2 != null) {
                        hd2Var2.r(od2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                od2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((md2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ip8 ip8Var = this.l;
        if (ip8Var != null) {
            ip8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.xa7 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud2.i(xa7, boolean):void");
    }

    public final void j(long j) {
        ke0 ke0Var;
        xa7 xa7Var;
        float f;
        od2 od2Var = this.a;
        ArrayList arrayList = od2Var.W4;
        if (od2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = od2Var.n5 + ((float) j);
            od2Var.n5 = f2;
            if (f2 >= 500.0f) {
                od2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (od2Var.m5) {
                od2Var.k5 = (nm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!od2Var.l5) {
                    i = 270;
                }
                od2Var.k5 = 4.0f - ((1.0f - nm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (od2Var.n5 == 500.0f) {
                boolean z = od2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    od2Var.k5 = -266.0f;
                }
                od2Var.m5 = !z;
                if (od2Var.l5) {
                    od2Var.l5 = false;
                }
                od2Var.n5 = 0.0f;
            }
            od2Var.invalidate();
        }
        if (od2Var.x5 && ((xa7Var = od2Var.W5) == null || !xa7Var.L0)) {
            float f3 = od2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                od2Var.y5 = f4;
                if (f4 > 1.0f) {
                    od2Var.y5 = 1.0f;
                }
                od2Var.invalidate();
            }
        } else {
            float f5 = od2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                od2Var.y5 = f6;
                if (f6 < 0.0f) {
                    od2Var.y5 = 0.0f;
                }
                od2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = od2Var.X4 + ((float) j);
            od2Var.X4 = f7;
            if (f7 >= 300.0f) {
                od2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = nm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                od2Var.f5 = false;
                if (od2Var.h5 && od2Var.i5 && (ke0Var = this.I) != null) {
                    ke0Var.d(null, false);
                }
                od2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((md2) arrayList.get(i2)).k = false;
                }
            }
            od2Var.invalidate();
        }
    }
}
