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
public final class md5 extends qb9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final rd5 Q;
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

    public md5(rd5 rd5Var, LaunchActivity launchActivity) {
        this.Q = rd5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        iqb iqbVar;
        iqb iqbVar2;
        rd5 rd5Var = this.Q;
        ArrayList arrayList = rd5Var.i2;
        ed2 ed2Var = rd5Var.S2;
        if (ed2Var != null && !ed2Var.k() && !rd5Var.k2) {
            this.x = -1;
            this.y = -1;
            this.H = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            boolean z = false;
            this.J = 0;
            if (rd5Var.S2.d.h(z77.G1(rd5Var.t2)) >= 0) {
                z = true;
            }
            this.P = z;
            if (rd5Var.c1()) {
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
            if (!arrayList.isEmpty() && rd5Var.B0() && rd5Var.S2.b.participants_count > gg7.w1(rd5Var.m1.a).r4.e1.f()) {
                int i4 = this.J;
                this.J = i4 + 1;
                this.N = i4;
            }
            int i5 = this.J;
            this.d = i5;
            int size2 = rd5Var.S2.g.size() + i5;
            this.J = size2;
            this.e = size2;
            if (rd5Var.S2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.J;
                this.f = i6;
                int size3 = rd5Var.S2.j.size() + i6;
                this.J = size3;
                this.h = size3;
            }
            if (rd5Var.S2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.J;
                this.n = i7;
                int size4 = rd5Var.S2.m.size() + i7;
                this.J = size4;
                this.r = size4;
            }
            if (rd5Var.S2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.J;
                this.s = i8;
                int size5 = rd5Var.S2.l.size() + i8;
                this.J = size5;
                this.w = size5;
            }
            if (rd5Var.c1()) {
                int i9 = this.J;
                this.y = i9;
                this.J = i9 + 2;
                this.H = i9 + 1;
            } else if (((!gd2.T(rd5Var.R2) || ((iqbVar2 = rd5Var.R2) != null && iqbVar2.megagroup)) && gd2.B(rd5Var.R2)) || (gd2.T(rd5Var.R2) && (iqbVar = rd5Var.R2) != null && !iqbVar.megagroup && gd2.t0(iqbVar))) {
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
    public final void t(defpackage.rc9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md5.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        b72 b72Var;
        wb wbVar;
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
                            rd5 rd5Var = this.Q;
                            if (i != 6) {
                                if (i != 7) {
                                    b72Var = new View(launchActivity);
                                } else {
                                    if (rd5Var.h2 == null) {
                                        rd5Var.h2 = new fd5();
                                    }
                                    wbVar = new wb(launchActivity, rd5Var.h2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, pm.M(10.0f));
                                boolean W = gd2.W(rd5Var.R2);
                                l5 l5Var = rd5Var.m1;
                                if (W) {
                                    textView.setText(rf6.a0(null, null, 2131742857, rf6.G(gg7.w1(l5Var.a).r4.e1.f(), "Participants", new Object[0])));
                                    wbVar = textView;
                                } else {
                                    textView.setText(rf6.a0(null, null, 2131742633, rf6.G(gg7.w1(l5Var.a).r4.e1.f(), "Members", new Object[0])));
                                    wbVar = textView;
                                }
                            }
                        } else {
                            b72Var = new b72(launchActivity, (byte) 10);
                        }
                    } else {
                        wbVar = new ld5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = ave.ah;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(ave.v0(null, ave.Pg, false));
                    frameLayout.e = new nd0((wue) null);
                    wf0 wf0Var = new wf0(launchActivity);
                    frameLayout.a = wf0Var;
                    wf0Var.setRoundRadius(pm.M(24.0f));
                    boolean z = rf6.a0;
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
                    frameLayout.addView(wf0Var, g2i.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    kpa kpaVar = new kpa(launchActivity);
                    frameLayout.b = kpaVar;
                    bwe.W(kpaVar, ave.Wg, null);
                    kpaVar.setTypeface(pm.o());
                    kpaVar.setTextSize(16);
                    if (rf6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    kpaVar.setGravity(i4 | 48);
                    boolean z2 = rf6.a0;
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
                    frameLayout.addView(kpaVar, g2i.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    kpa kpaVar2 = new kpa(launchActivity);
                    frameLayout.c = kpaVar2;
                    kpaVar2.setTextSize(15);
                    if (rf6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    kpaVar2.setGravity(i6 | 48);
                    kpaVar2.setTextColor(ave.v0(null, frameLayout.n, false));
                    kpaVar2.l(rf6.M0(2131748747, null), false);
                    boolean z3 = rf6.a0;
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
                    frameLayout.addView(kpaVar2, g2i.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232207);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, pm.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(ave.v0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!rf6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, g2i.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    b72Var = frameLayout;
                }
            } else {
                wbVar = new jd5(this, launchActivity);
            }
            b72Var = wbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(ave.v0(null, ave.Pg, false));
            frameLayout2.e = (byte) 23;
            kpa kpaVar3 = new kpa(launchActivity);
            frameLayout2.a = kpaVar3;
            bwe.W(kpaVar3, ave.A6, null);
            kpaVar3.setTextSize(16);
            if (rf6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            kpaVar3.setGravity(i2);
            kpaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(kpaVar3);
            kpa kpaVar4 = new kpa(launchActivity);
            frameLayout2.b = kpaVar4;
            bwe.W(kpaVar4, ave.C6, null);
            kpaVar4.setTextSize(16);
            if (!rf6.a0) {
                i8 = 5;
            }
            kpaVar4.setGravity(i8);
            kpaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(kpaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            bwe.s(imageView2, ave.g6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            b72Var = frameLayout2;
        }
        return zo6.j(b72Var, b72Var, -1, -2);
    }

    @Override
    public final void y(rc9 rc9Var) {
        int i;
        int i2;
        pz0 pz0Var = this.Q.G1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = false;
        if (i3 == 1) {
            vf5 vf5Var = (vf5) view;
            if (pz0Var.getTag() != null) {
                i2 = ave.ah;
            } else {
                i2 = ave.Vg;
            }
            vf5Var.f(i2, ave.v0(null, i2, false));
            if (rc9Var.b() != this.J - 2) {
                z = true;
            }
            vf5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            yd5 yd5Var = (yd5) view;
            if (pz0Var.getTag() != null) {
                i = ave.ah;
            } else {
                i = ave.Vg;
            }
            yd5Var.a(i, ave.v0(null, i, false));
            if (rc9Var.b() != this.J - 2) {
                z = true;
            }
            yd5Var.setDrawDivider(z);
        }
    }
}
