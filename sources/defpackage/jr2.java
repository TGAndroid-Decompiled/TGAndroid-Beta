package defpackage;

import java.util.UUID;
public final class jr2 implements rt4 {
    public final byte a;
    public final Object b;

    public jr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((sr2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((kl4) obj).a.await();
                return jec.a;
            default:
                ((yhc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
