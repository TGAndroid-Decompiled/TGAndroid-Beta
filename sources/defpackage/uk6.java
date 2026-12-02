package defpackage;

import java.util.TimerTask;
public final class uk6 extends TimerTask {
    public final byte a;
    public final vk6 b;

    public uk6(vk6 vk6Var, byte b) {
        this.a = b;
        this.b = vk6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new qc6(this, (byte) 11));
                return;
            default:
                if (this.b.U != null) {
                    ol.d3(new qc6(this, (byte) 12));
                    return;
                }
                return;
        }
    }
}
