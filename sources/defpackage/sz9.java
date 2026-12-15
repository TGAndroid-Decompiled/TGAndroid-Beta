package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class sz9 implements vd, yz7 {
    public final f0a a;

    public sz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        uv7.e().k(uv7.w2, new Object[0]);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 g = rddVar.a.g(647);
        f0a f0aVar = this.a;
        f0aVar.R = g;
        f0aVar.f.requestLayout();
        return rdd.b;
    }
}
