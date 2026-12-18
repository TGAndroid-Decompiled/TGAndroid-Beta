package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fia extends TLRPC.Document {
    public final CharSequence a;

    public fia(CharSequence charSequence) {
        this.a = charSequence;
    }
}
