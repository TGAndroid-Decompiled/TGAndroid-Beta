package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class vr9 implements yt3 {
    public static ColorMatrixColorFilter Y;
    public final boolean H;
    public final float I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public final int R;
    public final int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public View W;
    public final bt9 X;
    public final ft9 a;
    public final TL_iv.PageBlock b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public Bitmap e;
    public RadialProgress2 f;
    public final TLRPC.Photo h;
    public final TLRPC.PhotoSize n;
    public final TLRPC.TL_photoStrippedSize r;
    public final TLRPC.Document s;
    public final TLRPC.PhotoSize w;
    public final TLRPC.TL_photoStrippedSize x;
    public final boolean y;

    public vr9(ft9 ft9Var, TL_iv.pageBlockVideo pageblockvideo) {
        boolean z;
        float f;
        int i;
        this.c = new ImageReceiver(null);
        this.d = new ImageReceiver(null);
        this.O = -1;
        this.R = nm.M(48.0f);
        this.X = new bt9();
        this.a = ft9Var;
        this.b = pageblockvideo;
        this.h = null;
        this.n = null;
        this.r = null;
        TLRPC.Document s = ft9Var.s(pageblockvideo.video_id);
        this.s = s;
        boolean X4 = xa7.X4(s);
        this.H = X4;
        if (!X4 && !xa7.F3(s, false)) {
            z = false;
        } else {
            z = true;
        }
        this.y = z;
        if (s != null) {
            this.w = og4.y(s.thumbs, 320, false, null, true);
            this.x = og4.T(s.thumbs);
        } else {
            this.w = null;
            this.x = null;
        }
        if (s != null) {
            for (int i2 = 0; i2 < this.s.attributes.size(); i2++) {
                TLRPC.DocumentAttribute documentAttribute = this.s.attributes.get(i2);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && (i = documentAttribute.h) > 0) {
                    f = documentAttribute.w / i;
                    break;
                }
            }
        }
        f = 1.0f;
        this.I = f;
        this.S = au3.q(ft9Var.a).k();
        ImageReceiver imageReceiver = this.c;
        imageReceiver.C1 = true;
        this.d.C1 = true;
        imageReceiver.k1 = new ur9(this);
    }

    @Override
    public final void H(boolean z) {
        m(this.W, false);
    }

    @Override
    public final void T(String str) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.n(true, 1.0f);
        }
        if (this.y && (a() || this.V)) {
            b(true);
        }
        m(this.W, true);
    }

    public final boolean a() {
        if (this.H) {
            boolean z = fna.a;
            return crh.e(1024);
        }
        boolean z2 = fna.a;
        return crh.e(2048);
    }

    public final void b(boolean z) {
        yt5 yt5Var;
        TLRPC.PhotoSize photoSize;
        ImageReceiver imageReceiver = this.c;
        yt5 yt5Var2 = null;
        ft9 ft9Var = this.a;
        TLRPC.Photo photo = this.h;
        if (photo != null && (photoSize = this.n) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.r;
            if (tL_photoStrippedSize != null) {
                yt5Var2 = yt5.i(tL_photoStrippedSize, photo);
            }
            yt5 yt5Var3 = yt5Var2;
            imageReceiver.R = yt5.i(photoSize, photo);
            if (z) {
                imageReceiver.W(null, null, yt5.i(photoSize, photo), null, yt5Var3, "b1", null, photoSize.size, null, ft9Var.b, 1);
                return;
            } else {
                imageReceiver.W(null, null, null, null, yt5Var3, "b1", null, photoSize.size, null, ft9Var.b, 1);
                return;
            }
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize2 = this.x;
            if (tL_photoStrippedSize2 != null) {
                yt5Var = yt5.c(tL_photoStrippedSize2, document);
            } else {
                yt5Var = null;
            }
            TLRPC.PhotoSize photoSize2 = this.w;
            if (photoSize2 != null) {
                yt5Var2 = yt5.c(photoSize2, document);
            }
            imageReceiver.R = yt5.b(document);
            if (z && this.y && (a() || this.V)) {
                imageReceiver.x0 = true;
                imageReceiver.L(1);
                imageReceiver.W(yt5.b(document), "g", yt5Var2, null, yt5Var, "b1", null, document.size, "mp4", ft9Var.b, 1);
                return;
            }
            imageReceiver.W(null, null, yt5Var2, null, yt5Var, "b1", null, document.size, "mp4", ft9Var.b, 1);
        }
    }

    public final void c(Canvas canvas) {
        Bitmap m;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g(canvas);
        if (h()) {
            bt9 bt9Var = this.X;
            if (!bt9Var.b()) {
                ImageReceiver imageReceiver2 = this.d;
                if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m = imageReceiver.m()) != null && !m.isRecycled() && (m != this.e || imageReceiver2.m() == null)) {
                    this.e = m;
                    imageReceiver2.d0(Utilities.E(m, false));
                    ColorMatrixColorFilter colorMatrixColorFilter = Y;
                    if (colorMatrixColorFilter == null) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        nm.p2(colorMatrix, 0.9f);
                        nm.i(colorMatrix, 0.6f);
                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                        Y = colorMatrixColorFilter2;
                        colorMatrixColorFilter = colorMatrixColorFilter2;
                    }
                    imageReceiver2.r1 = colorMatrixColorFilter;
                }
                float f = imageReceiver.O0;
                float f2 = imageReceiver.P0;
                float f3 = imageReceiver.Q0;
                float f4 = imageReceiver.R0;
                if (f3 > 0.0f && f4 > 0.0f) {
                    canvas.save();
                    canvas.clipRect(f, f2, f + f3, f2 + f4);
                    bt9Var.a(canvas);
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.g0(f, f2, f3, f4);
                        imageReceiver2.setAlpha(imageReceiver.l1);
                        imageReceiver2.g(canvas);
                    }
                    ft9 ft9Var = this.a;
                    View view = ft9Var.Q;
                    oxa oxaVar = null;
                    if (view != null) {
                        oxa oxaVar2 = ft9Var.R;
                        if (oxaVar2 != null && oxaVar2.i) {
                            ft9Var.R = null;
                        } else {
                            oxaVar = oxaVar2;
                        }
                        if (oxaVar == null) {
                            oxaVar = oxa.e(view);
                            ft9Var.R = oxaVar;
                        }
                    }
                    if (oxaVar != null) {
                        canvas.translate(f, f2);
                        oxaVar.c(canvas, this.W, Math.round(f3), Math.round(f4), imageReceiver.l1, false);
                    }
                    canvas.restore();
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null && this.O != -1) {
            radialProgress2.draw(canvas);
        }
    }

    public final void d(View view) {
        RadialProgress2 radialProgress2 = this.f;
        int i = this.R;
        if (radialProgress2 == null && view != null) {
            RadialProgress2 radialProgress22 = new RadialProgress2(view, null);
            this.f = radialProgress22;
            radialProgress22.d = -1;
            radialProgress22.setColors(1711276032, 2130706432, -1, -2500135);
            RadialProgress2 radialProgress23 = this.f;
            int i2 = this.P;
            int i3 = this.Q;
            radialProgress23.o(i2, i3, i2 + i, i + i3);
        } else if (radialProgress2 != null && view != null) {
            radialProgress2.l(view);
            RadialProgress2 radialProgress24 = this.f;
            int i4 = this.P;
            int i5 = this.Q;
            radialProgress24.o(i4, i5, i4 + i, i + i5);
        }
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr9.e():boolean");
    }

    public final CharSequence f() {
        int i;
        if (this.y) {
            i = 2131753886;
        } else {
            i = 2131753901;
        }
        String M0 = ki6.M0(i, null);
        if (h() && !this.X.b()) {
            return TextUtils.concat(M0, ", ", ki6.M0(2131744715, null));
        }
        return M0;
    }

    public final boolean g(float f, float f2) {
        int i = this.J;
        if (f >= i && f <= i + this.L) {
            int i2 = this.K;
            if (f2 >= i2 && f2 <= i2 + this.M) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int getObserverTag() {
        return this.S;
    }

    public final boolean h() {
        TL_iv.PageBlock pageBlock = this.b;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            return ((TL_iv.pageBlockPhoto) pageBlock).spoiler;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            return ((TL_iv.pageBlockVideo) pageBlock).spoiler;
        }
        return false;
    }

    public final boolean i(View view) {
        if (h()) {
            bt9 bt9Var = this.X;
            if (!bt9Var.b && bt9Var.f == null) {
                ImageReceiver imageReceiver = this.c;
                float f = imageReceiver.Q0;
                float f2 = imageReceiver.R0;
                bt9Var.c(view, (f / 2.0f) + imageReceiver.O0, (f2 / 2.0f) + imageReceiver.P0, f, f2);
                return true;
            }
        }
        ft9 ft9Var = this.a;
        hd2 hd2Var = ft9Var.F;
        if (hd2Var != null) {
            hd2Var.a1(ft9Var.E, this.b);
            return true;
        }
        return false;
    }

    @Override
    public final void j(long j, long j2) {
        float f;
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            if (j2 <= 0) {
                f = 0.0f;
            } else {
                f = ((float) j) / ((float) j2);
            }
            radialProgress2.n(true, Math.min(1.0f, f));
        }
        if (this.O != 1) {
            m(this.W, true);
        }
    }

    public final boolean k(android.view.View r13, android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr9.k(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void l(int i, int i2, int i3, int i4) {
        boolean z;
        this.J = i;
        this.K = i2;
        this.L = i3;
        this.M = i4;
        this.c.g0(i, i2, i3, i4);
        int i5 = this.R;
        int h = vs8.h(i3, i5, 2, i);
        this.P = h;
        int h2 = vs8.h(i4, i5, 2, i2);
        this.Q = h2;
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.o(h, h2, h + i5, i5 + h2);
        }
        int i6 = this.a.a;
        boolean z2 = true;
        TLRPC.Document document = this.s;
        if (document == null ? (au3.q(i6).m() & 1) != 0 : !(this.y && (!a() || !au3.q(i6).c(4, document.size)))) {
            z = true;
        } else {
            z = false;
        }
        this.N = z;
        if (!z && !e()) {
            z2 = false;
        }
        b(z2);
    }

    public final void m(View view, boolean z) {
        String str;
        boolean z2;
        int i = this.a.a;
        if (view == null) {
            view = this.W;
        }
        d(view);
        TLRPC.PhotoSize photoSize = this.n;
        if (photoSize != null) {
            str = og4.t(null, photoSize);
        } else {
            TLRPC.Document document = this.s;
            if (document != null) {
                str = og4.t(null, document);
            } else {
                str = null;
            }
        }
        if (TextUtils.isEmpty(str)) {
            this.O = -1;
            RadialProgress2 radialProgress2 = this.f;
            if (radialProgress2 != null) {
                radialProgress2.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.c;
        rn l = imageReceiver.l();
        if (l != null && (l.s() || imageReceiver.E())) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean e = e();
        boolean z3 = this.H;
        boolean z4 = this.y;
        if (!e && (!z4 || !z2)) {
            au3.q(i).a(str, null, this);
            float f = 0.0f;
            if (!this.N && !this.V && !og4.I(i).V(str)) {
                if (z3) {
                    this.O = 3;
                    RadialProgress2 radialProgress22 = this.f;
                    if (radialProgress22 != null) {
                        radialProgress22.setIcon(0, true, z);
                    }
                } else {
                    this.O = 0;
                    RadialProgress2 radialProgress23 = this.f;
                    if (radialProgress23 != null) {
                        radialProgress23.setIcon(2, true, z);
                    }
                }
            } else {
                this.O = 1;
                Float s = xt5.z().s(str);
                if (s != null) {
                    f = s.floatValue();
                }
                RadialProgress2 radialProgress24 = this.f;
                if (radialProgress24 != null) {
                    radialProgress24.setIcon(3, true, z);
                }
            }
            RadialProgress2 radialProgress25 = this.f;
            if (radialProgress25 != null) {
                radialProgress25.n(false, f);
            }
        } else {
            au3.q(i).v(this);
            if (z3 && !z2) {
                this.O = 3;
                RadialProgress2 radialProgress26 = this.f;
                if (radialProgress26 != null) {
                    radialProgress26.setIcon(0, false, z);
                }
            } else if (z4 && !z2 && !a() && !this.V) {
                this.O = 2;
                RadialProgress2 radialProgress27 = this.f;
                if (radialProgress27 != null) {
                    radialProgress27.setIcon(8, false, z);
                }
            } else {
                this.O = -1;
                RadialProgress2 radialProgress28 = this.f;
                if (radialProgress28 != null) {
                    radialProgress28.setIcon(4, false, z);
                }
            }
        }
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }

    public vr9(ft9 ft9Var, TL_iv.pageBlockPhoto pageblockphoto) {
        TLRPC.PhotoSize photoSize;
        int i;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.O = -1;
        this.R = nm.M(48.0f);
        this.X = new bt9();
        this.a = ft9Var;
        this.b = pageblockphoto;
        TLRPC.Photo u = ft9Var.u(pageblockphoto.photo_id);
        this.h = u;
        if (u != null) {
            photoSize = og4.y(u.sizes, nm.b1(false), false, null, false);
            this.n = photoSize;
            this.r = og4.T(u.sizes);
        } else {
            this.n = null;
            this.r = null;
            photoSize = null;
        }
        this.s = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.I = (photoSize == null || (i = photoSize.h) <= 0) ? 1.0f : photoSize.w / i;
        this.S = au3.q(ft9Var.a).k();
        imageReceiver.C1 = true;
        imageReceiver2.C1 = true;
    }
}
