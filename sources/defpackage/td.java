package defpackage;

import j$.util.Base64;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
public final class td {
    public final int a;
    public long c;
    public boolean d;
    public boolean e;
    public final ArrayList b = new ArrayList();
    public int f = -1;
    public long g = 0;

    public td(int i) {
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
                String string = gg7.w1(i).d4.getString("ai_styles", null);
                if (string != null) {
                    SerializedData serializedData = new SerializedData(Base64.getDecoder().decode(string));
                    bgd a = bgd.a(serializedData, serializedData.readInt32(true), true);
                    if (a instanceof cgd) {
                        this.c = ((cgd) a).hash;
                        arrayList.clear();
                        arrayList.addAll(((cgd) a).tones);
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (this.f < 0 && System.currentTimeMillis() - this.g >= 1800000) {
            ?? tLMethod = new TLMethod();
            tLMethod.hash = this.c;
            this.f = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new d(this, (byte) 9));
        }
    }

    public final void c() {
        ws7.f(this.a).k(ws7.f4, this);
    }

    public final void d() {
        cgd cgdVar = new cgd();
        cgdVar.hash = this.c;
        cgdVar.tones.addAll(this.b);
        SerializedData serializedData = new SerializedData(cgdVar.getObjectSize());
        cgdVar.serializeToStream(serializedData);
        gg7.w1(this.a).d4.edit().putString("ai_styles", Base64.getEncoder().encodeToString(serializedData.toByteArray())).apply();
    }
}
