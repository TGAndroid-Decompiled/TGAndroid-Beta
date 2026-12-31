package defpackage;

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class qq9 implements ss7 {
    public final int a;
    public final String b;
    public boolean c;

    public qq9(String str, int i) {
        this.a = i;
        this.b = str;
        ws7.f(i).a(this, ws7.W1);
        ws7.f(i).a(this, ws7.X1);
        le4.I(i).k0(false, 50331648, str, true);
    }

    public final void a() {
        int i = this.a;
        ws7.f(i).n(this, ws7.W1);
        ws7.f(i).n(this, ws7.X1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.W1) {
            String str = (String) objArr[0];
            if (!this.c && str.equals(this.b)) {
                k1c k1cVar = (k1c) objArr[1];
                ?? tLMethod = new TLMethod();
                tLMethod.file = k1cVar;
                tLMethod.file_name = k1cVar.name;
                String F = le4.F(new File(k1cVar.name));
                tLMethod.mime_type = F;
                if ("ogg".equals(F)) {
                    tLMethod.mime_type = "audio/ogg";
                } else {
                    tLMethod.mime_type = "audio/mpeg";
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zg5(this, (byte) 27));
            }
        }
    }
}
