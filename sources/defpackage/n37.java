package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n37 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public n37(l47 l47Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = l47Var;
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
                l47 l47Var = (l47) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    long j = 1000;
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        cm.g3(new t17(l47Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 0L);
                        if (tL_messages_stickerSet == null) {
                            return;
                        }
                    }
                }
                if (tL_messages_stickerSet != null) {
                    if (!z) {
                        l47Var.J1(str, tL_messages_stickerSet, i);
                    }
                    cm.f3(new qs6(l47Var, str, tL_messages_stickerSet, (byte) 5));
                    return;
                } else if (!z) {
                    l47Var.J1(str, null, i);
                    return;
                } else {
                    return;
                }
            case 1:
                ((pd7) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                return;
            default:
                cm.f3(new stb(j6c.n1((e6c) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 14));
                return;
        }
    }

    public n37(pd7 pd7Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = pd7Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public n37(e6c e6cVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = e6cVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
