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
import org.telegram.ui.l;
public final class jx extends ei8 {
    public final int[] a = new int[2];
    public final List b;
    public final l c;

    public jx(l lVar, List list) {
        this.c = lVar;
        this.b = list;
    }

    @Override
    public final void C() {
        this.c.k();
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                l lVar = this.c;
                int[] iArr = this.a;
                ImageReceiver e0 = e0(lVar.y0[0].b, (wjc) list.get(i), iArr);
                if (e0 != null) {
                    li8 li8Var = new li8();
                    li8Var.b = iArr[0];
                    li8Var.c = iArr[1];
                    li8Var.d = lVar.y0[0].b;
                    li8Var.a = e0;
                    li8Var.e = e0.o();
                    li8Var.h = e0.y();
                    li8Var.j = lVar.N0;
                    return li8Var;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Z(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx.Z(int):void");
    }

    public final ImageReceiver e0(ViewGroup viewGroup, wjc wjcVar, int[] iArr) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageReceiver f0 = f0(viewGroup.getChildAt(i), wjcVar, iArr);
            if (f0 != null) {
                return f0;
            }
        }
        return null;
    }

    public final ImageReceiver f0(View view, wjc wjcVar, int[] iArr) {
        bb9 bb9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof kw) {
            kw kwVar = (kw) view;
            if (kwVar.R == wjcVar) {
                view.getLocationInWindow(iArr);
                return kwVar.e;
            }
            return null;
        } else if (view instanceof cx) {
            cx cxVar = (cx) view;
            ImageReceiver imageReceiver = cxVar.e;
            TextureView textureView = cxVar.n;
            if (cxVar.P == wjcVar) {
                view.getLocationInWindow(iArr);
                l lVar = this.c;
                if (cxVar == lVar.y && (videoPlayerHolderBase = lVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Surface surface = new Surface(textureView.getSurfaceTexture());
                        Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        pm.z0(surface, createBitmap);
                        surface.release();
                        imageReceiver.d0(createBitmap);
                    } else {
                        imageReceiver.d0(textureView.getBitmap());
                    }
                    textureView.setAlpha(0.0f);
                }
                return imageReceiver;
            }
            return null;
        } else if (view instanceof uv) {
            ImageReceiver e0 = e0(((uv) view).a, wjcVar, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        } else if (view instanceof vw) {
            ImageReceiver e02 = e0(((vw) view).b, wjcVar, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        } else if (view instanceof fw) {
            bb9 bb9Var2 = ((fw) view).d;
            if (bb9Var2 != null && (f02 = f0(bb9Var2.a, wjcVar, iArr)) != null) {
                return f02;
            }
            return null;
        } else if ((view instanceof iw) && (bb9Var = ((iw) view).d) != null && (f0 = f0(bb9Var.a, wjcVar, iArr)) != null) {
            return f0;
        } else {
            return null;
        }
    }
}
