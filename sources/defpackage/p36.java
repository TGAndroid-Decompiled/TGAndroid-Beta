package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p36 implements shc {
    public final byte a;
    public final m9a b;

    public p36(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m9a m9aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (m9aVar != null && "paid".equals(str)) {
                    m9aVar.run();
                    return;
                }
                return;
            default:
                if (m9aVar != null && "paid".equals(str)) {
                    m9aVar.run();
                    return;
                }
                return;
        }
    }
}
