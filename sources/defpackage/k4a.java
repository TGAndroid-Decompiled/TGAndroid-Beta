package defpackage;

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_uploadRingtone;
public final class k4a implements f38 {
    public final int a;
    public final String b;
    public boolean c;

    public k4a(String str, int i) {
        this.a = i;
        this.b = str;
        j38.f(i).a(this, j38.W1);
        j38.f(i).a(this, j38.X1);
        ok4.I(i).k0(false, 50331648, str, true);
    }

    public final void a() {
        int i = this.a;
        j38.f(i).n(this, j38.W1);
        j38.f(i).n(this, j38.X1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.W1) {
            String str = (String) objArr[0];
            if (!this.c && str.equals(this.b)) {
                TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
                TLMethod_account_uploadRingtone tLMethod_account_uploadRingtone = new TLMethod_account_uploadRingtone();
                tLMethod_account_uploadRingtone.file = inputFile;
                tLMethod_account_uploadRingtone.file_name = inputFile.name;
                String F = ok4.F(new File(inputFile.name));
                tLMethod_account_uploadRingtone.mime_type = F;
                if ("ogg".equals(F)) {
                    tLMethod_account_uploadRingtone.mime_type = "audio/ogg";
                } else {
                    tLMethod_account_uploadRingtone.mime_type = "audio/mpeg";
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_uploadRingtone, new uk5(this, (byte) 28));
            }
        }
    }
}
