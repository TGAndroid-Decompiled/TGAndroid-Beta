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
public final class ec5 extends tb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final jc5 N;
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

    public ec5(jc5 jc5Var, LaunchActivity launchActivity) {
        this.N = jc5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        jc5 jc5Var = this.N;
        ArrayList arrayList = jc5Var.f2;
        yd2 yd2Var = jc5Var.P2;
        if (yd2Var != null && !yd2Var.k() && !jc5Var.h2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (jc5Var.P2.d.h(z77.B1(jc5Var.q2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (jc5Var.b1()) {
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
            if (!arrayList.isEmpty() && jc5Var.B0() && jc5Var.P2.b.participants_count > fg7.s1(jc5Var.j1.a).l4.V0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = jc5Var.P2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (jc5Var.P2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = jc5Var.P2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (jc5Var.P2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = jc5Var.P2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (jc5Var.P2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = jc5Var.P2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (jc5Var.b1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!ae2.T(jc5Var.O2) || ((chat2 = jc5Var.O2) != null && chat2.megagroup)) && ae2.B(jc5Var.O2)) || (ae2.T(jc5Var.O2) && (chat = jc5Var.O2) != null && !chat.megagroup && ae2.t0(chat))) {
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
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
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
    public final void t(defpackage.zc9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        int i2;
        u72 u72Var;
        sb sbVar;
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
                            jc5 jc5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    u72Var = new View(launchActivity);
                                } else {
                                    if (jc5Var.e2 == null) {
                                        jc5Var.e2 = new xb5();
                                    }
                                    sbVar = new sb(launchActivity, jc5Var.e2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, gl.M(10.0f));
                                boolean W = ae2.W(jc5Var.O2);
                                k5 k5Var = jc5Var.j1;
                                if (W) {
                                    textView.setText(ue6.a0(null, null, 2131743088, ue6.G(fg7.s1(k5Var.a).l4.V0.f(), "Participants", new Object[0])));
                                    sbVar = textView;
                                } else {
                                    textView.setText(ue6.a0(null, null, 2131742864, ue6.G(fg7.s1(k5Var.a).l4.V0.f(), "Members", new Object[0])));
                                    sbVar = textView;
                                }
                            }
                        } else {
                            u72Var = new u72(launchActivity, (byte) 9);
                        }
                    } else {
                        sbVar = new dc5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = etb.ih;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(etb.w0(null, etb.Xg, false));
                    frameLayout.e = new bc0((atb) null);
                    ne0 ne0Var = new ne0(launchActivity);
                    frameLayout.a = ne0Var;
                    ne0Var.setRoundRadius(gl.M(24.0f));
                    boolean z = ue6.a0;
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
                    frameLayout.addView(ne0Var, vxe.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    era eraVar = new era(launchActivity);
                    frameLayout.b = eraVar;
                    cub.W(eraVar, etb.eh, null);
                    eraVar.setTypeface(gl.o());
                    eraVar.setTextSize(16);
                    if (ue6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    eraVar.setGravity(i4 | 48);
                    boolean z2 = ue6.a0;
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
                    frameLayout.addView(eraVar, vxe.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    era eraVar2 = new era(launchActivity);
                    frameLayout.c = eraVar2;
                    eraVar2.setTextSize(15);
                    if (ue6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    eraVar2.setGravity(i6 | 48);
                    eraVar2.setTextColor(etb.w0(null, frameLayout.n, false));
                    eraVar2.l(ue6.M0(2131748851, null), false);
                    boolean z3 = ue6.a0;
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
                    frameLayout.addView(eraVar2, vxe.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232200);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, gl.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(etb.w0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!ue6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, vxe.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    u72Var = frameLayout;
                }
            } else {
                sbVar = new bc5(this, launchActivity);
            }
            u72Var = sbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(etb.w0(null, etb.Xg, false));
            frameLayout2.e = (byte) 23;
            era eraVar3 = new era(launchActivity);
            frameLayout2.a = eraVar3;
            cub.W(eraVar3, etb.G6, null);
            eraVar3.setTextSize(16);
            if (ue6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            eraVar3.setGravity(i2);
            eraVar3.setImportantForAccessibility(2);
            frameLayout2.addView(eraVar3);
            era eraVar4 = new era(launchActivity);
            frameLayout2.b = eraVar4;
            cub.W(eraVar4, etb.I6, null);
            eraVar4.setTextSize(16);
            if (!ue6.a0) {
                i8 = 5;
            }
            eraVar4.setGravity(i8);
            eraVar4.setImportantForAccessibility(2);
            frameLayout2.addView(eraVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            cub.s(imageView2, etb.m6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            u72Var = frameLayout2;
        }
        return rw6.h(u72Var, u72Var, -1, -2);
    }

    @Override
    public final void y(zc9 zc9Var) {
        int i;
        int i2;
        cb5 cb5Var = this.N.D1;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = false;
        if (i3 == 1) {
            ze5 ze5Var = (ze5) view;
            if (cb5Var.getTag() != null) {
                i2 = etb.ih;
            } else {
                i2 = etb.dh;
            }
            ze5Var.f(i2, etb.w0(null, i2, false));
            if (zc9Var.b() != this.G - 2) {
                z = true;
            }
            ze5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            rc5 rc5Var = (rc5) view;
            if (cb5Var.getTag() != null) {
                i = etb.ih;
            } else {
                i = etb.dh;
            }
            rc5Var.a(i, etb.w0(null, i, false));
            if (zc9Var.b() != this.G - 2) {
                z = true;
            }
            rc5Var.setDrawDivider(z);
        }
    }
}
