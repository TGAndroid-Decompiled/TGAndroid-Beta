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
import org.telegram.ui.l;
public final class nx extends zm8 {
    public final int[] a = new int[2];
    public final List b;
    public final l c;

    public nx(l lVar, List list) {
        this.c = lVar;
        this.b = list;
    }

    @Override
    public final void C() {
        this.c.k();
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                l lVar = this.c;
                int[] iArr = this.a;
                ImageReceiver e0 = e0(lVar.y0[0].b, (TL_iv.PageBlock) list.get(i), iArr);
                if (e0 != null) {
                    gn8 gn8Var = new gn8();
                    gn8Var.b = iArr[0];
                    gn8Var.c = iArr[1];
                    gn8Var.d = lVar.y0[0].b;
                    gn8Var.a = e0;
                    gn8Var.e = e0.o();
                    gn8Var.h = e0.y();
                    gn8Var.j = lVar.N0;
                    return gn8Var;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Z(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx.Z(int):void");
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
        mg9 mg9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof lw) {
            lw lwVar = (lw) view;
            if (lwVar.R == pageBlock) {
                view.getLocationInWindow(iArr);
                return lwVar.e;
            }
            return null;
        } else if (view instanceof gx) {
            gx gxVar = (gx) view;
            ImageReceiver imageReceiver = gxVar.e;
            TextureView textureView = gxVar.n;
            if (gxVar.P == pageBlock) {
                view.getLocationInWindow(iArr);
                l lVar = this.c;
                if (gxVar == lVar.y && (videoPlayerHolderBase = lVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Surface surface = new Surface(textureView.getSurfaceTexture());
                        Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        nm.z0(surface, createBitmap);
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
        } else if (view instanceof vv) {
            ImageReceiver e0 = e0(((vv) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        } else if (view instanceof yw) {
            ImageReceiver e02 = e0(((yw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        } else if (view instanceof gw) {
            mg9 mg9Var2 = ((gw) view).d;
            if (mg9Var2 != null && (f02 = f0(mg9Var2.a, pageBlock, iArr)) != null) {
                return f02;
            }
            return null;
        } else if ((view instanceof jw) && (mg9Var = ((jw) view).d) != null && (f0 = f0(mg9Var.a, pageBlock, iArr)) != null) {
            return f0;
        } else {
            return null;
        }
    }
}
