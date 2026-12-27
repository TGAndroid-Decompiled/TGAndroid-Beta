package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p47 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public p47(q57 q57Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = q57Var;
        this.c = z;
        this.f = tL_messages_stickerSet;
        this.b = i;
        this.h = str;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Serializable serializable = this.h;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                q57 q57Var = (q57) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    long j = 1000;
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        an.i3(new v27(q57Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 0L);
                        if (tL_messages_stickerSet == null) {
                            return;
                        }
                    }
                }
                if (tL_messages_stickerSet != null) {
                    if (!z) {
                        q57Var.K1(str, tL_messages_stickerSet, i);
                    }
                    an.h3(new rt6(q57Var, str, tL_messages_stickerSet, (byte) 8));
                    return;
                } else if (!z) {
                    q57Var.K1(str, null, i);
                    return;
                } else {
                    return;
                }
            case 1:
                ((ue7) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                return;
            default:
                an.h3(new oub(ord.o1((jrd) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 17));
                return;
        }
    }

    public p47(ue7 ue7Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = ue7Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public p47(jrd jrdVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = jrdVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
