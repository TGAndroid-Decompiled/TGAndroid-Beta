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
public final class cy extends st8 {
    public final int[] a = new int[2];
    public final List b;
    public final o c;

    public cy(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override
    public final void C() {
        this.c.k();
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                o oVar = this.c;
                int[] iArr = this.a;
                ImageReceiver e0 = e0(oVar.y0[0].b, (TL_iv.PageBlock) list.get(i), iArr);
                if (e0 != null) {
                    zt8 zt8Var = new zt8();
                    zt8Var.b = iArr[0];
                    zt8Var.c = iArr[1];
                    zt8Var.d = oVar.y0[0].b;
                    zt8Var.a = e0;
                    zt8Var.e = e0.o();
                    zt8Var.h = e0.y();
                    zt8Var.j = oVar.N0;
                    return zt8Var;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Z(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy.Z(int):void");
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
        yn9 yn9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof zw) {
            zw zwVar = (zw) view;
            if (zwVar.R == pageBlock) {
                view.getLocationInWindow(iArr);
                return zwVar.e;
            }
            return null;
        } else if (view instanceof ux) {
            ux uxVar = (ux) view;
            ImageReceiver imageReceiver = uxVar.e;
            TextureView textureView = uxVar.n;
            if (uxVar.P == pageBlock) {
                view.getLocationInWindow(iArr);
                o oVar = this.c;
                if (uxVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Surface surface = new Surface(textureView.getSurfaceTexture());
                        Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        an.z0(surface, createBitmap);
                        surface.release();
                        imageReceiver.e0(createBitmap);
                    } else {
                        imageReceiver.e0(textureView.getBitmap());
                    }
                    textureView.setAlpha(0.0f);
                }
                return imageReceiver;
            }
            return null;
        } else if (view instanceof jw) {
            ImageReceiver e0 = e0(((jw) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        } else if (view instanceof mx) {
            ImageReceiver e02 = e0(((mx) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        } else if (view instanceof uw) {
            yn9 yn9Var2 = ((uw) view).d;
            if (yn9Var2 != null && (f02 = f0(yn9Var2.a, pageBlock, iArr)) != null) {
                return f02;
            }
            return null;
        } else if ((view instanceof xw) && (yn9Var = ((xw) view).d) != null && (f0 = f0(yn9Var.a, pageBlock, iArr)) != null) {
            return f0;
        } else {
            return null;
        }
    }
}
