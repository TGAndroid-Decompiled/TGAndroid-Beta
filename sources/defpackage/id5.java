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
public final class id5 extends sd9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final nd5 N;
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

    public id5(nd5 nd5Var, LaunchActivity launchActivity) {
        this.N = nd5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        nd5 nd5Var = this.N;
        ArrayList arrayList = nd5Var.f2;
        le2 le2Var = nd5Var.P2;
        if (le2Var != null && !le2Var.k() && !nd5Var.h2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (nd5Var.P2.d.h(e97.C1(nd5Var.q2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (nd5Var.b1()) {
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
            if (!arrayList.isEmpty() && nd5Var.B0() && nd5Var.P2.b.participants_count > kh7.s1(nd5Var.j1.a).n4.X0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = nd5Var.P2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (nd5Var.P2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = nd5Var.P2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (nd5Var.P2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = nd5Var.P2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (nd5Var.P2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = nd5Var.P2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (nd5Var.b1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!ne2.T(nd5Var.O2) || ((chat2 = nd5Var.O2) != null && chat2.megagroup)) && ne2.B(nd5Var.O2)) || (ne2.T(nd5Var.O2) && (chat = nd5Var.O2) != null && !chat.megagroup && ne2.t0(chat))) {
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
    public final void t(defpackage.ue9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id5.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        int i2;
        h82 h82Var;
        tb tbVar;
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
                            nd5 nd5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    h82Var = new View(launchActivity);
                                } else {
                                    if (nd5Var.e2 == null) {
                                        nd5Var.e2 = new bd5();
                                    }
                                    tbVar = new tb(launchActivity, nd5Var.e2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, pl.M(10.0f));
                                boolean W = ne2.W(nd5Var.O2);
                                k5 k5Var = nd5Var.j1;
                                if (W) {
                                    textView.setText(ag6.a0(null, null, 2131743042, ag6.G(kh7.s1(k5Var.a).n4.X0.f(), "Participants", new Object[0])));
                                    tbVar = textView;
                                } else {
                                    textView.setText(ag6.a0(null, null, 2131742818, ag6.G(kh7.s1(k5Var.a).n4.X0.f(), "Members", new Object[0])));
                                    tbVar = textView;
                                }
                            }
                        } else {
                            h82Var = new h82(launchActivity, (byte) 9);
                        }
                    } else {
                        tbVar = new hd5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = lvb.ih;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(lvb.w0(null, lvb.Xg, false));
                    frameLayout.e = new pc0((hvb) null);
                    bf0 bf0Var = new bf0(launchActivity);
                    frameLayout.a = bf0Var;
                    bf0Var.setRoundRadius(pl.M(24.0f));
                    boolean z = ag6.a0;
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
                    frameLayout.addView(bf0Var, j0f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    gta gtaVar = new gta(launchActivity);
                    frameLayout.b = gtaVar;
                    jwb.W(gtaVar, lvb.eh, null);
                    gtaVar.setTypeface(pl.o());
                    gtaVar.setTextSize(16);
                    if (ag6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    gtaVar.setGravity(i4 | 48);
                    boolean z2 = ag6.a0;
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
                    frameLayout.addView(gtaVar, j0f.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    gta gtaVar2 = new gta(launchActivity);
                    frameLayout.c = gtaVar2;
                    gtaVar2.setTextSize(15);
                    if (ag6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    gtaVar2.setGravity(i6 | 48);
                    gtaVar2.setTextColor(lvb.w0(null, frameLayout.n, false));
                    gtaVar2.l(ag6.M0(2131748851, null), false);
                    boolean z3 = ag6.a0;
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
                    frameLayout.addView(gtaVar2, j0f.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232200);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, pl.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!ag6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, j0f.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    h82Var = frameLayout;
                }
            } else {
                tbVar = new fd5(this, launchActivity);
            }
            h82Var = tbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(lvb.w0(null, lvb.Xg, false));
            frameLayout2.e = (byte) 23;
            gta gtaVar3 = new gta(launchActivity);
            frameLayout2.a = gtaVar3;
            jwb.W(gtaVar3, lvb.G6, null);
            gtaVar3.setTextSize(16);
            if (ag6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            gtaVar3.setGravity(i2);
            gtaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(gtaVar3);
            gta gtaVar4 = new gta(launchActivity);
            frameLayout2.b = gtaVar4;
            jwb.W(gtaVar4, lvb.I6, null);
            gtaVar4.setTextSize(16);
            if (!ag6.a0) {
                i8 = 5;
            }
            gtaVar4.setGravity(i8);
            gtaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(gtaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            jwb.s(imageView2, lvb.m6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            h82Var = frameLayout2;
        }
        return wx6.h(h82Var, h82Var, -1, -2);
    }

    @Override
    public final void y(ue9 ue9Var) {
        int i;
        int i2;
        gc5 gc5Var = this.N.D1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = false;
        if (i3 == 1) {
            cg5 cg5Var = (cg5) view;
            if (gc5Var.getTag() != null) {
                i2 = lvb.ih;
            } else {
                i2 = lvb.dh;
            }
            cg5Var.f(i2, lvb.w0(null, i2, false));
            if (ue9Var.b() != this.G - 2) {
                z = true;
            }
            cg5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            vd5 vd5Var = (vd5) view;
            if (gc5Var.getTag() != null) {
                i = lvb.ih;
            } else {
                i = lvb.dh;
            }
            vd5Var.a(i, lvb.w0(null, i, false));
            if (ue9Var.b() != this.G - 2) {
                z = true;
            }
            vd5Var.setDrawDivider(z);
        }
    }
}
