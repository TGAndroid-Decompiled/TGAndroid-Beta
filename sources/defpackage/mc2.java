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
import org.telegram.ui.Components.CheckBoxBase;
public final class mc2 {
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
    public final hc2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public jy2 j;
    public jn8 k;
    public gm8 l;
    public wm8 m;
    public wm8 n;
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

    public mc2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new wa((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                fc2 fc2Var = (fc2) arrayList.get(i2);
                int i3 = fc2Var.d;
                if (i3 > 0) {
                    fc2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        hc2 hc2Var = this.a;
        z77 z77Var = hc2Var.W5;
        if (z77Var != null) {
            mfc r1 = z77.r1(z77Var);
            if (r1 instanceof hgc) {
                hgc hgcVar = (hgc) r1;
                byte b = 0;
                if (hc2Var.n7 != null) {
                    int min = Math.min(hgcVar.poll.answers.size(), hc2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = hc2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                apc apcVar = hgcVar.results;
                boolean z5 = hc2Var.c5;
                if (!z5 && !hc2Var.d5 && this.w && apcVar != null && apcVar.total_voters != 0 && hgcVar.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !hc2Var.d5 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                soc socVar = hgcVar.poll;
                boolean z6 = socVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = rf6.M0(2131746708, null);
                    b = 84;
                } else if (z3 && (!socVar.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (z77Var.M0) {
                            charSequence = pm.K2(rf6.M0(2131746642, null), false, -pm.M(2.6666667f), 0.0f, 1.0f, 2131232256);
                            b = 82;
                        } else {
                            charSequence = pm.I2(rf6.G(apcVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = rf6.a0(null, null, 2131746636, Integer.valueOf(apcVar.total_voters));
                        b = 80;
                    }
                } else if (socVar.multiple_choice && z4) {
                    charSequence = rf6.M0(2131746687, null);
                    b = 83;
                } else if (!hc2Var.p6 && z6 && ((z5 && (!this.v || this.w)) || (hc2Var.d5 && apcVar.total_voters != 0))) {
                    charSequence = rf6.a0(null, null, 2131746636, Integer.valueOf(apcVar.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        jn8 jn8Var = new jn8(hc2Var, hc2Var.Dc);
                        this.k = jn8Var;
                        jn8Var.setCallback(hc2Var);
                        jn8Var.a.setCallback(hc2Var);
                        jn8Var.d.setCallback(hc2Var);
                    }
                    hc2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    hc2Var.x2 = true;
                    hc2Var.B2 = b;
                    hc2Var.y0();
                }
                hc2Var.Y(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        wm8 wm8Var;
        wm8 wm8Var2;
        hc2 hc2Var = this.a;
        z77 z77Var = hc2Var.W5;
        if (z77Var != null && z77Var.D == 17 && !z77Var.B4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int V1 = (int) hc2Var.V1(motionEvent);
            wm8 wm8Var3 = this.m;
            if (wm8Var3 != null) {
                if (wm8Var3.b0 && wm8Var3.a.f && wm8Var3.O.e(x - wm8Var3.P, V1 - wm8Var3.Q, action)) {
                    if (action == 0) {
                        hc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
                wm8 wm8Var4 = this.m;
                if ((wm8Var4.b0 || wm8Var4.a0) && wm8Var4.k(x, V1, action)) {
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
            }
            if (hc2Var.W5.L0 && (wm8Var2 = this.n) != null) {
                if (wm8Var2.b0 && wm8Var2.a.f && wm8Var2.O.e(x - wm8Var2.P, V1 - wm8Var2.Q, action)) {
                    if (action == 0) {
                        hc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
                wm8 wm8Var5 = this.n;
                if ((wm8Var5.b0 || wm8Var5.a0) && wm8Var5.k(x, V1, action)) {
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                wm8 wm8Var6 = this.m;
                if (wm8Var6 != null && wm8Var6.W && wm8Var6.getBounds().contains(x, V1)) {
                    this.G = (byte) -2;
                    hc2Var.invalidate();
                    return true;
                } else if (hc2Var.W5.L0 && (wm8Var = this.n) != null && wm8Var.W && wm8Var.getBounds().contains(x, V1)) {
                    this.G = (byte) -3;
                    hc2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                hc2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    wm8 wm8Var7 = this.m;
                    ImageReceiver imageReceiver = wm8Var7.b;
                    mfc mfcVar = wm8Var7.X;
                    ac2 ac2Var = hc2Var.Eb;
                    if (ac2Var != null) {
                        ac2Var.M0(hc2Var, null, mfcVar, -2);
                    }
                } else if (b == -3) {
                    wm8 wm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = wm8Var8.b;
                    mfc mfcVar2 = wm8Var8.X;
                    ac2 ac2Var2 = hc2Var.Eb;
                    if (ac2Var2 != null) {
                        ac2Var2.M0(hc2Var, null, mfcVar2, -3);
                    }
                }
                this.G = (byte) -1;
                hc2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((fc2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        gm8 gm8Var = this.l;
        if (gm8Var != null) {
            gm8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.z77 r59, boolean r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.i(z77, boolean):void");
    }

    public final void j(long j) {
        fe0 fe0Var;
        z77 z77Var;
        float f;
        hc2 hc2Var = this.a;
        ArrayList arrayList = hc2Var.W4;
        if (hc2Var.f5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = hc2Var.n5 + ((float) j);
            hc2Var.n5 = f2;
            if (f2 >= 500.0f) {
                hc2Var.n5 = 500.0f;
                f2 = 500.0f;
            }
            if (hc2Var.m5) {
                hc2Var.k5 = (pm.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!hc2Var.l5) {
                    i = 270;
                }
                hc2Var.k5 = 4.0f - ((1.0f - pm.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (hc2Var.n5 == 500.0f) {
                boolean z = hc2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    hc2Var.k5 = -266.0f;
                }
                hc2Var.m5 = !z;
                if (hc2Var.l5) {
                    hc2Var.l5 = false;
                }
                hc2Var.n5 = 0.0f;
            }
            hc2Var.invalidate();
        }
        if (hc2Var.x5 && ((z77Var = hc2Var.W5) == null || !z77Var.L0)) {
            float f3 = hc2Var.y5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                hc2Var.y5 = f4;
                if (f4 > 1.0f) {
                    hc2Var.y5 = 1.0f;
                }
                hc2Var.invalidate();
            }
        } else {
            float f5 = hc2Var.y5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                hc2Var.y5 = f6;
                if (f6 < 0.0f) {
                    hc2Var.y5 = 0.0f;
                }
                hc2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = hc2Var.X4 + ((float) j);
            hc2Var.X4 = f7;
            if (f7 >= 300.0f) {
                hc2Var.X4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = pm.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                hc2Var.f5 = false;
                if (hc2Var.h5 && hc2Var.i5 && (fe0Var = this.I) != null) {
                    fe0Var.d(null, false);
                }
                hc2Var.h5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((fc2) arrayList.get(i2)).k = false;
                }
            }
            hc2Var.invalidate();
        }
    }
}
