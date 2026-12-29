package defpackage;

import j$.util.Base64;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
public final class rd {
    public final int a;
    public long c;
    public boolean d;
    public boolean e;
    public final ArrayList b = new ArrayList();
    public int f = -1;
    public long g = 0;

    public rd(int i) {
        this.a = i;
    }

    public final void a() {
        this.g = 0L;
        if (this.d) {
            b();
        }
    }

    public final void b() {
        ArrayList arrayList = this.b;
        boolean z = this.e;
        int i = this.a;
        if (!z) {
            this.e = true;
            try {
                String string = mk7.w1(i).d4.getString("ai_styles", null);
                if (string != null) {
                    SerializedData serializedData = new SerializedData(Base64.getDecoder().decode(string));
                    z7d a = z7d.a(serializedData, serializedData.readInt32(true), true);
                    if (a instanceof a8d) {
                        this.c = ((a8d) a).hash;
                        arrayList.clear();
                        arrayList.addAll(((a8d) a).tones);
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        if (this.f < 0 && System.currentTimeMillis() - this.g >= 1800000) {
            ?? tLMethod = new TLMethod();
            tLMethod.hash = this.c;
            this.f = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new d(this, (byte) 9));
        }
    }

    public final void c() {
        ex7.f(this.a).k(ex7.f4, this);
    }

    public final void d() {
        a8d a8dVar = new a8d();
        a8dVar.hash = this.c;
        a8dVar.tones.addAll(this.b);
        SerializedData serializedData = new SerializedData(a8dVar.getObjectSize());
        a8dVar.serializeToStream(serializedData);
        mk7.w1(this.a).d4.edit().putString("ai_styles", Base64.getEncoder().encodeToString(serializedData.toByteArray())).apply();
    }
}
