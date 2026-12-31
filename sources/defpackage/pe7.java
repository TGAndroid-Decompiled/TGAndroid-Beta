package defpackage;
public final class pe7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final qub c;

    public pe7(gg7 gg7Var, qub qubVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = qubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qub qubVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                if (n21.a) {
                    qe4.b("checkLastDialogMessage for " + qubVar.id + " has not message");
                }
                if (gg7Var.getMediaDataController().U(qubVar.id, 0L) == null) {
                    qub qubVar2 = (qub) gg7Var.W.f(qubVar.id);
                    if (qubVar2 == null) {
                        if (n21.a) {
                            qe4.b("checkLastDialogMessage for " + qubVar.id + " current dialog not found");
                        }
                        wi7 messagesStorage = gg7Var.getMessagesStorage();
                        messagesStorage.a.b(new ag6(messagesStorage, qubVar.id, new pe7(gg7Var, qubVar, (byte) 2), (byte) 20));
                        return;
                    }
                    if (n21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(qubVar.id);
                        sb.append(" current dialog top message ");
                        c50.q(qubVar2.top_message, sb);
                    }
                    if (qubVar2.top_message == 0) {
                        gg7Var.V(3, qubVar.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gg7Var.Z0.e(qubVar.id);
                return;
            default:
                gg7Var.V(3, qubVar.id, false);
                return;
        }
    }
}
