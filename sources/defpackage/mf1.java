package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class mf1 implements RequestDelegate {
    public final byte a;

    public mf1(byte b) {
        this.a = b;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                Paint paint = yf1.L;
                return;
            case 1:
                int i = fa2.m3;
                return;
            case 2:
                return;
            case 3:
                pm.h3(new ud((byte) 10));
                return;
            case 4:
                pm.h3(new sj1(jxbVar, (byte) 1));
                return;
            case 5:
                pm.h3(new oc7(tLObject, (byte) 1));
                return;
            case 6:
                RectF rectF = ProfileActivity.o7;
                return;
            case 7:
                pm.h3(new ud((byte) 10));
                return;
            case 8:
                pm.h3(new ud((byte) 10));
                return;
            case 9:
                pm.h3(new ud((byte) 10));
                return;
            case 10:
                pm.h3(new ud((byte) 10));
                return;
            case 11:
                pm.h3(new ud((byte) 10));
                return;
            case 12:
                pm.h3(new ud((byte) 10));
                return;
            case 13:
                pm.h3(new ud((byte) 10));
                return;
            case 14:
                VoIPService.lambda$createGroupInstance$71(tLObject, jxbVar);
                return;
            default:
                VoIPService.lambda$callFailed$111(tLObject, jxbVar);
                return;
        }
    }

    private final void a(jxb jxbVar, TLObject tLObject) {
    }
}
