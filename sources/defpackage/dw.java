package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class dw extends hh8 {
    public final int[] a = new int[2];
    public final List b;
    public final o c;

    public dw(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override
    public final void C() {
        this.c.k();
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                o oVar = this.c;
                int[] iArr = this.a;
                ImageReceiver e0 = e0(oVar.v0[0].b, (TL_iv.PageBlock) list.get(i), iArr);
                if (e0 != null) {
                    oh8 oh8Var = new oh8();
                    oh8Var.b = iArr[0];
                    oh8Var.c = iArr[1];
                    oh8Var.d = oVar.v0[0].b;
                    oh8Var.a = e0;
                    oh8Var.e = e0.p();
                    oh8Var.h = e0.z();
                    oh8Var.j = oVar.K0;
                    return oh8Var;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Z(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw.Z(int):void");
    }

    public final ImageReceiver e0(ViewGroup viewGroup, TL_iv.PageBlock pageBlock, int[] iArr) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageReceiver f0 = f0(viewGroup.getChildAt(i), pageBlock, iArr);
            if (f0 != null) {
                return f0;
            }
        }
        return null;
    }

    public final ImageReceiver f0(View view, TL_iv.PageBlock pageBlock, int[] iArr) {
        ab9 ab9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof bv) {
            bv bvVar = (bv) view;
            if (bvVar.O == pageBlock) {
                view.getLocationInWindow(iArr);
                return bvVar.e;
            }
            return null;
        } else if (view instanceof wv) {
            wv wvVar = (wv) view;
            ImageReceiver imageReceiver = wvVar.e;
            TextureView textureView = wvVar.n;
            if (wvVar.M == pageBlock) {
                view.getLocationInWindow(iArr);
                o oVar = this.c;
                if (wvVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Surface surface = new Surface(textureView.getSurfaceTexture());
                        Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        gl.y0(surface, createBitmap);
                        surface.release();
                        imageReceiver.f0(createBitmap);
                    } else {
                        imageReceiver.f0(textureView.getBitmap());
                    }
                    textureView.setAlpha(0.0f);
                }
                return imageReceiver;
            }
            return null;
        } else if (view instanceof lu) {
            ImageReceiver e0 = e0(((lu) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        } else if (view instanceof ov) {
            ImageReceiver e02 = e0(((ov) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        } else if (view instanceof wu) {
            ab9 ab9Var2 = ((wu) view).d;
            if (ab9Var2 != null && (f02 = f0(ab9Var2.a, pageBlock, iArr)) != null) {
                return f02;
            }
            return null;
        } else if ((view instanceof zu) && (ab9Var = ((zu) view).d) != null && (f0 = f0(ab9Var.a, pageBlock, iArr)) != null) {
            return f0;
        } else {
            return null;
        }
    }
}
