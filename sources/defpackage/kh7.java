package defpackage;
public final class kh7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final yxb c;

    public kh7(gj7 gj7Var, yxb yxbVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = yxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                if (y21.a) {
                    tg4.b("checkLastDialogMessage for " + yxbVar.id + " has not message");
                }
                if (gj7Var.getMediaDataController().U(yxbVar.id, 0L) == null) {
                    yxb yxbVar2 = (yxb) gj7Var.W.f(yxbVar.id);
                    if (yxbVar2 == null) {
                        if (y21.a) {
                            tg4.b("checkLastDialogMessage for " + yxbVar.id + " current dialog not found");
                        }
                        xl7 messagesStorage = gj7Var.getMessagesStorage();
                        messagesStorage.a.b(new ti6(messagesStorage, yxbVar.id, new kh7(gj7Var, yxbVar, (byte) 2), (byte) 21));
                        return;
                    }
                    if (y21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(yxbVar.id);
                        sb.append(" current dialog top message ");
                        h50.q(yxbVar2.top_message, sb);
                    }
                    if (yxbVar2.top_message == 0) {
                        gj7Var.V(3, yxbVar.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gj7Var.Z0.e(yxbVar.id);
                return;
            default:
                gj7Var.V(3, yxbVar.id, false);
                return;
        }
    }
}
