package defpackage;
public final class pi7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final g0c c;

    public pi7(mk7 mk7Var, g0c g0cVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = g0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g0c g0cVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                if (z21.a) {
                    ug4.b("checkLastDialogMessage for " + g0cVar.id + " has not message");
                }
                if (mk7Var.getMediaDataController().U(g0cVar.id, 0L) == null) {
                    g0c g0cVar2 = (g0c) mk7Var.W.f(g0cVar.id);
                    if (g0cVar2 == null) {
                        if (z21.a) {
                            ug4.b("checkLastDialogMessage for " + g0cVar.id + " current dialog not found");
                        }
                        cn7 messagesStorage = mk7Var.getMessagesStorage();
                        messagesStorage.a.b(new oj6(messagesStorage, g0cVar.id, new pi7(mk7Var, g0cVar, (byte) 2), (byte) 21));
                        return;
                    }
                    if (z21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(g0cVar.id);
                        sb.append(" current dialog top message ");
                        h50.q(g0cVar2.top_message, sb);
                    }
                    if (g0cVar2.top_message == 0) {
                        mk7Var.V(3, g0cVar.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mk7Var.Z0.e(g0cVar.id);
                return;
            default:
                mk7Var.V(3, g0cVar.id, false);
                return;
        }
    }
}
