package defpackage;
public final class ki6 implements Runnable {
    public final byte a;
    public final ui6 b;

    public ki6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                ri6 ri6Var = ui6Var.a;
                vi6 vi6Var = ui6Var.h0;
                ri6 ri6Var2 = ui6Var.b;
                if (ri6Var2 != null) {
                    if (vi6Var.d0) {
                        ri6Var.clearFocus();
                        ri6Var2.clearFocus();
                    } else if (ri6Var.length() != 0) {
                        ri6Var2.requestFocus();
                        if (!ui6Var.U) {
                            ri6Var2.setSelection(ri6Var2.length());
                        }
                        vi6Var.L1(ri6Var2);
                    } else {
                        ri6Var.requestFocus();
                        vi6Var.L1(ri6Var);
                    }
                }
                if (vi6Var.G == 0) {
                    ui6Var.s();
                    return;
                }
                return;
            case 1:
                ui6Var.postDelayed(new ki6(ui6Var, (byte) 2), 200L);
                return;
            case 2:
                ui6Var.h(null);
                return;
            case 3:
                ui6Var.t(true);
                return;
            default:
                ui6Var.h0.L1(ui6Var.b);
                return;
        }
    }
}
