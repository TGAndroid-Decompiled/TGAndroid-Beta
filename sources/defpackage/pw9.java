package defpackage;

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class pw9 implements ax7 {
    public final int a;
    public final String b;
    public boolean c;

    public pw9(String str, int i) {
        this.a = i;
        this.b = str;
        ex7.f(i).a(this, ex7.W1);
        ex7.f(i).a(this, ex7.X1);
        pg4.I(i).k0(false, 50331648, str, true);
    }

    public final void a() {
        int i = this.a;
        ex7.f(i).n(this, ex7.W1);
        ex7.f(i).n(this, ex7.X1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.W1) {
            String str = (String) objArr[0];
            if (!this.c && str.equals(this.b)) {
                g6c g6cVar = (g6c) objArr[1];
                ?? tLMethod = new TLMethod();
                tLMethod.file = g6cVar;
                tLMethod.file_name = g6cVar.name;
                String F = pg4.F(new File(g6cVar.name));
                tLMethod.mime_type = F;
                if ("ogg".equals(F)) {
                    tLMethod.mime_type = "audio/ogg";
                } else {
                    tLMethod.mime_type = "audio/mpeg";
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new yj5(this, (byte) 27));
            }
        }
    }
}
