package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class jg5 extends bh9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final og5 Q;
    public final LaunchActivity c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public jg5(og5 og5Var, LaunchActivity launchActivity) {
        this.Q = og5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        bxb bxbVar;
        bxb bxbVar2;
        og5 og5Var = this.Q;
        ArrayList arrayList = og5Var.i2;
        oe2 oe2Var = og5Var.S2;
        if (oe2Var != null && !oe2Var.k() && !og5Var.k2) {
            this.x = -1;
            this.y = -1;
            this.H = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            boolean z = false;
            this.J = 0;
            if (og5Var.S2.d.h(dc7.G1(og5Var.t2)) >= 0) {
                z = true;
            }
            this.P = z;
            if (og5Var.c1()) {
                int i = this.J;
                this.J = i + 1;
                this.O = i;
            }
            int i2 = this.J;
            this.K = i2;
            int size = arrayList.size() + i2;
            this.J = size;
            this.L = size;
            if (arrayList.size() > 0) {
                int i3 = this.J;
                this.J = i3 + 1;
                this.M = i3;
            }
            if (!arrayList.isEmpty() && og5Var.C0() && og5Var.S2.b.participants_count > mk7.w1(og5Var.m1.a).r4.e1.f()) {
                int i4 = this.J;
                this.J = i4 + 1;
                this.N = i4;
            }
            int i5 = this.J;
            this.d = i5;
            int size2 = og5Var.S2.g.size() + i5;
            this.J = size2;
            this.e = size2;
            if (og5Var.S2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.J;
                this.f = i6;
                int size3 = og5Var.S2.j.size() + i6;
                this.J = size3;
                this.h = size3;
            }
            if (og5Var.S2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.J;
                this.n = i7;
                int size4 = og5Var.S2.m.size() + i7;
                this.J = size4;
                this.r = size4;
            }
            if (og5Var.S2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.J;
                this.s = i8;
                int size5 = og5Var.S2.l.size() + i8;
                this.J = size5;
                this.w = size5;
            }
            if (og5Var.c1()) {
                int i9 = this.J;
                this.y = i9;
                this.J = i9 + 2;
                this.H = i9 + 1;
            } else if (((!qe2.T(og5Var.R2) || ((bxbVar2 = og5Var.R2) != null && bxbVar2.megagroup)) && qe2.B(og5Var.R2)) || (qe2.T(og5Var.R2) && (bxbVar = og5Var.R2) != null && !bxbVar.megagroup && qe2.t0(bxbVar))) {
                int i10 = this.J;
                this.J = i10 + 1;
                this.x = i10;
            }
            int i11 = this.J;
            this.J = i11 + 1;
            this.I = i11;
        }
    }

    @Override
    public final int b() {
        return this.J;
    }

    @Override
    public final int d(int i) {
        if (i == this.I) {
            return 3;
        }
        if (i != this.x && i != this.y && i != this.H) {
            if (i == this.M) {
                return 5;
            }
            if (i >= this.d && i < this.e) {
                return 1;
            }
            if (i >= this.K && i < this.L) {
                return 4;
            }
            if (i == this.N) {
                return 6;
            }
            if (i == this.O) {
                return 7;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    @Override
    public final void t(defpackage.ci9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        h82 h82Var;
        ub ubVar;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        int i6;
        int i7;
        float f5;
        float f6;
        int i8 = 3;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            og5 og5Var = this.Q;
                            if (i != 6) {
                                if (i != 7) {
                                    h82Var = new View(launchActivity);
                                } else {
                                    if (og5Var.h2 == null) {
                                        og5Var.h2 = new cg5();
                                    }
                                    ubVar = new ub(launchActivity, og5Var.h2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, nm.M(10.0f));
                                boolean W = qe2.W(og5Var.R2);
                                j5 j5Var = og5Var.m1;
                                if (W) {
                                    textView.setText(fj6.a0(null, null, 2131742859, fj6.G(mk7.w1(j5Var.a).r4.e1.f(), "Participants", new Object[0])));
                                    ubVar = textView;
                                } else {
                                    textView.setText(fj6.a0(null, null, 2131742635, fj6.G(mk7.w1(j5Var.a).r4.e1.f(), "Members", new Object[0])));
                                    ubVar = textView;
                                }
                            }
                        } else {
                            h82Var = new h82(launchActivity, (byte) 10);
                        }
                    } else {
                        ubVar = new ig5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = yle.ah;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(yle.v0(null, yle.Pg, false));
                    frameLayout.e = new sd0((ule) null);
                    cg0 cg0Var = new cg0(launchActivity);
                    frameLayout.a = cg0Var;
                    cg0Var.setRoundRadius(nm.M(24.0f));
                    boolean z = fj6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    int i9 = i3 | 48;
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 11.0f;
                    }
                    if (z) {
                        f2 = 11.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    frameLayout.addView(cg0Var, euh.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    bwa bwaVar = new bwa(launchActivity);
                    frameLayout.b = bwaVar;
                    ane.W(bwaVar, yle.Wg, null);
                    bwaVar.setTypeface(nm.o());
                    bwaVar.setTextSize(16);
                    if (fj6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    bwaVar.setGravity(i4 | 48);
                    boolean z2 = fj6.a0;
                    if (z2) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    int i10 = i5 | 48;
                    if (z2) {
                        f3 = 54.0f;
                    } else {
                        f3 = 67.0f;
                    }
                    if (z2) {
                        f4 = 67.0f;
                    } else {
                        f4 = 54.0f;
                    }
                    frameLayout.addView(bwaVar, euh.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    bwa bwaVar2 = new bwa(launchActivity);
                    frameLayout.c = bwaVar2;
                    bwaVar2.setTextSize(15);
                    if (fj6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    bwaVar2.setGravity(i6 | 48);
                    bwaVar2.setTextColor(yle.v0(null, frameLayout.n, false));
                    bwaVar2.l(fj6.M0(2131748747, null), false);
                    boolean z3 = fj6.a0;
                    if (z3) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    int i11 = i7 | 48;
                    if (z3) {
                        f5 = 54.0f;
                    } else {
                        f5 = 67.0f;
                    }
                    if (z3) {
                        f6 = 67.0f;
                    } else {
                        f6 = 54.0f;
                    }
                    frameLayout.addView(bwaVar2, euh.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232207);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, nm.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(yle.v0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!fj6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, euh.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    h82Var = frameLayout;
                }
            } else {
                ubVar = new gg5(this, launchActivity);
            }
            h82Var = ubVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(yle.v0(null, yle.Pg, false));
            frameLayout2.e = (byte) 23;
            bwa bwaVar3 = new bwa(launchActivity);
            frameLayout2.a = bwaVar3;
            ane.W(bwaVar3, yle.A6, null);
            bwaVar3.setTextSize(16);
            if (fj6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            bwaVar3.setGravity(i2);
            bwaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(bwaVar3);
            bwa bwaVar4 = new bwa(launchActivity);
            frameLayout2.b = bwaVar4;
            ane.W(bwaVar4, yle.C6, null);
            bwaVar4.setTextSize(16);
            if (!fj6.a0) {
                i8 = 5;
            }
            bwaVar4.setGravity(i8);
            bwaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(bwaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            ane.s(imageView2, yle.g6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            h82Var = frameLayout2;
        }
        return zt6.i(h82Var, h82Var, -1, -2);
    }

    @Override
    public final void y(ci9 ci9Var) {
        int i;
        int i2;
        a01 a01Var = this.Q.G1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = false;
        if (i3 == 1) {
            ui5 ui5Var = (ui5) view;
            if (a01Var.getTag() != null) {
                i2 = yle.ah;
            } else {
                i2 = yle.Vg;
            }
            ui5Var.f(i2, yle.v0(null, i2, false));
            if (ci9Var.b() != this.J - 2) {
                z = true;
            }
            ui5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            vg5 vg5Var = (vg5) view;
            if (a01Var.getTag() != null) {
                i = yle.ah;
            } else {
                i = yle.Vg;
            }
            vg5Var.a(i, yle.v0(null, i, false));
            if (ci9Var.b() != this.J - 2) {
                z = true;
            }
            vg5Var.setDrawDivider(z);
        }
    }
}
