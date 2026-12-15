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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qf5 extends dg9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final vf5 N;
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

    public qf5(vf5 vf5Var, LaunchActivity launchActivity) {
        this.N = vf5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        vf5 vf5Var = this.N;
        ArrayList arrayList = vf5Var.f2;
        ze2 ze2Var = vf5Var.P2;
        if (ze2Var != null && !ze2Var.k() && !vf5Var.h2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (vf5Var.P2.d.h(bb7.C1(vf5Var.q2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (vf5Var.b1()) {
                int i = this.G;
                this.G = i + 1;
                this.L = i;
            }
            int i2 = this.G;
            this.H = i2;
            int size = arrayList.size() + i2;
            this.G = size;
            this.I = size;
            if (arrayList.size() > 0) {
                int i3 = this.G;
                this.G = i3 + 1;
                this.J = i3;
            }
            if (!arrayList.isEmpty() && vf5Var.B0() && vf5Var.P2.b.participants_count > mj7.s1(vf5Var.j1.a).n4.V0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = vf5Var.P2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (vf5Var.P2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = vf5Var.P2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (vf5Var.P2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = vf5Var.P2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (vf5Var.P2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = vf5Var.P2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (vf5Var.b1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!bf2.T(vf5Var.O2) || ((chat2 = vf5Var.O2) != null && chat2.megagroup)) && bf2.B(vf5Var.O2)) || (bf2.T(vf5Var.O2) && (chat = vf5Var.O2) != null && !chat.megagroup && bf2.t0(chat))) {
                int i10 = this.G;
                this.G = i10 + 1;
                this.x = i10;
            }
            int i11 = this.G;
            this.G = i11 + 1;
            this.F = i11;
        }
    }

    @Override
    public final int b() {
        return this.G;
    }

    @Override
    public final int d(int i) {
        if (i == this.F) {
            return 3;
        }
        if (i != this.x && i != this.y && i != this.E) {
            if (i == this.J) {
                return 5;
            }
            if (i >= this.d && i < this.e) {
                return 1;
            }
            if (i >= this.H && i < this.I) {
                return 4;
            }
            if (i == this.K) {
                return 6;
            }
            if (i == this.L) {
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
    public final void t(defpackage.fh9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf5.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        int i2;
        n82 n82Var;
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
                            vf5 vf5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    n82Var = new View(launchActivity);
                                } else {
                                    if (vf5Var.e2 == null) {
                                        vf5Var.e2 = new jf5();
                                    }
                                    wbVar = new wb(launchActivity, vf5Var.e2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, bm.M(10.0f));
                                boolean W = bf2.W(vf5Var.O2);
                                k5 k5Var = vf5Var.j1;
                                if (W) {
                                    textView.setText(ii6.a0(null, null, 2131743003, ii6.G(mj7.s1(k5Var.a).n4.V0.f(), "Participants", new Object[0])));
                                    wbVar = textView;
                                } else {
                                    textView.setText(ii6.a0(null, null, 2131742779, ii6.G(mj7.s1(k5Var.a).n4.V0.f(), "Members", new Object[0])));
                                    wbVar = textView;
                                }
                            }
                        } else {
                            n82Var = new n82(launchActivity, (byte) 9);
                        }
                    } else {
                        wbVar = new pf5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = eyb.ah;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(eyb.v0(null, eyb.Pg, false));
                    frameLayout.e = new ad0((ayb) null);
                    mf0 mf0Var = new mf0(launchActivity);
                    frameLayout.a = mf0Var;
                    mf0Var.setRoundRadius(bm.M(24.0f));
                    boolean z = ii6.a0;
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
                    frameLayout.addView(mf0Var, j3f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    wva wvaVar = new wva(launchActivity);
                    frameLayout.b = wvaVar;
                    gzb.W(wvaVar, eyb.Wg, null);
                    wvaVar.setTypeface(bm.o());
                    wvaVar.setTextSize(16);
                    if (ii6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    wvaVar.setGravity(i4 | 48);
                    boolean z2 = ii6.a0;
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
                    frameLayout.addView(wvaVar, j3f.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    wva wvaVar2 = new wva(launchActivity);
                    frameLayout.c = wvaVar2;
                    wvaVar2.setTextSize(15);
                    if (ii6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    wvaVar2.setGravity(i6 | 48);
                    wvaVar2.setTextColor(eyb.v0(null, frameLayout.n, false));
                    wvaVar2.l(ii6.M0(2131748826, null), false);
                    boolean z3 = ii6.a0;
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
                    frameLayout.addView(wvaVar2, j3f.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232202);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, bm.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!ii6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, j3f.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    n82Var = frameLayout;
                }
            } else {
                wbVar = new nf5(this, launchActivity);
            }
            n82Var = wbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(eyb.v0(null, eyb.Pg, false));
            frameLayout2.e = (byte) 23;
            wva wvaVar3 = new wva(launchActivity);
            frameLayout2.a = wvaVar3;
            gzb.W(wvaVar3, eyb.A6, null);
            wvaVar3.setTextSize(16);
            if (ii6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            wvaVar3.setGravity(i2);
            wvaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(wvaVar3);
            wva wvaVar4 = new wva(launchActivity);
            frameLayout2.b = wvaVar4;
            gzb.W(wvaVar4, eyb.C6, null);
            wvaVar4.setTextSize(16);
            if (!ii6.a0) {
                i8 = 5;
            }
            wvaVar4.setGravity(i8);
            wvaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(wvaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            gzb.s(imageView2, eyb.g6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            n82Var = frameLayout2;
        }
        return e37.h(n82Var, n82Var, -1, -2);
    }

    @Override
    public final void y(fh9 fh9Var) {
        int i;
        int i2;
        pe5 pe5Var = this.N.D1;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = false;
        if (i3 == 1) {
            ki5 ki5Var = (ki5) view;
            if (pe5Var.getTag() != null) {
                i2 = eyb.ah;
            } else {
                i2 = eyb.Vg;
            }
            ki5Var.f(i2, eyb.v0(null, i2, false));
            if (fh9Var.b() != this.G - 2) {
                z = true;
            }
            ki5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            dg5 dg5Var = (dg5) view;
            if (pe5Var.getTag() != null) {
                i = eyb.ah;
            } else {
                i = eyb.Vg;
            }
            dg5Var.a(i, eyb.v0(null, i, false));
            if (fh9Var.b() != this.G - 2) {
                z = true;
            }
            dg5Var.setDrawDivider(z);
        }
    }
}
