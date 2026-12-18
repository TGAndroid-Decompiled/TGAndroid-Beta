package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dq7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        ((pz7) this.b).o1((TLObject) this.c);
    }

    private final void b() {
        ((pz7) this.b).j1((kz7) this.c);
    }

    private final void c() {
        d51.b0((e) this.b).Q(2131624126, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((e08) this.b).a.presentFragment(zw1.ka(((TLRPC.User) this.c).id));
    }

    private final void e() {
        ((e08) this.b).a.presentFragment(ProfileActivity.i3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void f() {
        l21.r(((e08) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
    }

    private final void g() {
        ((kf5) this.b).a((TLRPC.User) this.c);
    }

    private final void h() {
        ((hw0) this.b).a((String) this.c);
    }

    private final void i() {
        t08 t08Var = (t08) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        try {
            SerializedData serializedData = new SerializedData();
            serializedData.writeInt32(1);
            serializedData.writeInt32(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Map.Entry entry = (Map.Entry) obj;
                serializedData.writeString((String) entry.getKey());
                serializedData.writeString(((u08) entry.getValue()).a);
                ((u08) entry.getValue()).b.serializeToStream(serializedData);
            }
            File file = new File(t08Var.a().getPath() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(serializedData.toByteArray());
            fileOutputStream.close();
            serializedData.cleanup();
            if (!file.renameTo(t08Var.a())) {
                pj4.b("news translations: can't save");
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq7.run():void");
    }
}
