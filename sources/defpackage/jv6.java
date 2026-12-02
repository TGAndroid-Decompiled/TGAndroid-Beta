package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jv6 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public jv6(hw6 hw6Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = hw6Var;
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
                hw6 hw6Var = (hw6) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    long j = 1000;
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        ol.e3(new pt6(hw6Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 0L);
                        if (tL_messages_stickerSet == null) {
                            return;
                        }
                    }
                }
                if (tL_messages_stickerSet != null) {
                    if (!z) {
                        hw6Var.J1(str, tL_messages_stickerSet, i);
                    }
                    ol.d3(new jl6(hw6Var, str, tL_messages_stickerSet, (byte) 2));
                    return;
                } else if (!z) {
                    hw6Var.J1(str, null, i);
                    return;
                } else {
                    return;
                }
            case 1:
                ((p57) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                return;
            default:
                ol.d3(new ocb(xtb.n1((rtb) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 25));
                return;
        }
    }

    public jv6(p57 p57Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = p57Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public jv6(rtb rtbVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = rtbVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
