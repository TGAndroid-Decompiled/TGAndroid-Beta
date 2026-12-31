package defpackage;

import org.telegram.ui.LaunchActivity;
public final class v36 implements yjf {
    public final byte a;
    public final m8a b;

    public v36(m8a m8aVar, byte b) {
        this.a = b;
        this.b = m8aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m8a m8aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (m8aVar != null && "paid".equals(str)) {
                    m8aVar.run();
                    return;
                }
                return;
            default:
                if (m8aVar != null && "paid".equals(str)) {
                    m8aVar.run();
                    return;
                }
                return;
        }
    }
}
