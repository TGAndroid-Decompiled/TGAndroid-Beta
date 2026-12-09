package defpackage;

import org.telegram.ui.ActionBar.e;
public final class q79 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final glc c;
    public final e d;

    public q79(String str, glc glcVar, e eVar) {
        this.b = str;
        this.c = glcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        glc glcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                s79.p(eVar, 0, new q79(str, glcVar, eVar));
                return;
            default:
                if (str != null) {
                    glcVar.a(str);
                    return;
                } else {
                    m41.b0(eVar).N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                    return;
                }
        }
    }

    public q79(e eVar, String str, glc glcVar) {
        this.d = eVar;
        this.b = str;
        this.c = glcVar;
    }
}
