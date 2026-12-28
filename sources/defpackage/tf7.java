package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
public final class tf7 implements Runnable {
    public final byte a;
    public final TLObject b;

    public tf7(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof o5d) {
                    o5d o5dVar = (o5d) tLObject;
                    if (o5dVar.future_auth_token != null) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                        int i = sharedPreferences.getInt("count", 0);
                        SerializedData serializedData = new SerializedData(o5dVar.getObjectSize());
                        o5dVar.serializeToStream(serializedData);
                        sharedPreferences.edit().putString(emb.j(i, "log_out_token_"), Utilities.f(serializedData.toByteArray())).putInt("count", i + 1).apply();
                        BackupAgent.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (tLObject instanceof a9d) {
                    a9d a9dVar = (a9d) tLObject;
                    String str = a9dVar.countries_langs.data;
                    int i2 = a9dVar.hash;
                    fna.e0 = null;
                    fna.d0 = str;
                    fna.f0 = i2;
                    fna.z();
                    fna.n();
                    return;
                }
                fna.n();
                return;
        }
    }
}
