package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class dx {
    public long a;
    public Bitmap b;

    public static dx a(VideoPlayerHolderBase videoPlayerHolderBase, cx cxVar) {
        ?? obj = new Object();
        obj.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = cxVar.n;
            TextureView textureView2 = cxVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    pm.z0(surface, createBitmap);
                    surface.release();
                    obj.b = createBitmap;
                    return obj;
                }
                obj.b = textureView2.getBitmap();
            }
        }
        return obj;
    }
}
