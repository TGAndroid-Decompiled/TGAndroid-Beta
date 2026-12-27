package defpackage;

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class d4a implements a38 {
    public final int a;
    public final String b;
    public boolean c;

    public d4a(String str, int i) {
        this.a = i;
        this.b = str;
        e38.f(i).a(this, e38.W1);
        e38.f(i).a(this, e38.X1);
        hk4.I(i).k0(false, 50331648, str, true);
    }

    public final void a() {
        int i = this.a;
        e38.f(i).n(this, e38.W1);
        e38.f(i).n(this, e38.X1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.W1) {
            String str = (String) objArr[0];
            if (!this.c && str.equals(this.b)) {
                TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
                ?? tLMethod = new TLMethod();
                tLMethod.file = inputFile;
                tLMethod.file_name = inputFile.name;
                String F = hk4.F(new File(inputFile.name));
                tLMethod.mime_type = F;
                if ("ogg".equals(F)) {
                    tLMethod.mime_type = "audio/ogg";
                } else {
                    tLMethod.mime_type = "audio/mpeg";
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new lk5(this, (byte) 28));
            }
        }
    }
}
