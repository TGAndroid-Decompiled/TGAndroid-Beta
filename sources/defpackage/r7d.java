package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class r7d implements Runnable {
    public final byte a;
    public final e8d b;

    public r7d(e8d e8dVar, byte b) {
        this.a = b;
        this.b = e8dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        e8d e8dVar = this.b;
        switch (b) {
            case 0:
                if (e8dVar.J && (editTextBoldCursor = e8dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && e8dVar.I.hasWindowFocus()) {
                    e8dVar.I.requestFocus();
                    if (bm.I3(e8dVar.I)) {
                        e8dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = e8dVar.c0;
                if (f < 1.0f && e8dVar.b0 == null) {
                    l1b l1bVar = new l1b(new to4(f));
                    e8dVar.b0 = l1bVar;
                    m1b m1bVar = new m1b(1.0f);
                    m1bVar.a(0.55f);
                    m1bVar.b(65.0f);
                    l1bVar.m = m1bVar;
                    e8dVar.b0.f(0.001f);
                    e8dVar.b0.b(new p20(e8dVar, (byte) 20));
                    e8dVar.b0.a(new mx0(e8dVar, (byte) 15));
                    e8dVar.b0.h();
                    return;
                }
                return;
            case 2:
                e8dVar.e0.setLoading(false);
                return;
            case 3:
                e8dVar.e0.setLoading(false);
                return;
            case 4:
                e8dVar.w0();
                return;
            case 5:
                e8dVar.presentFragment(zv1.fa(e8dVar.f.id));
                return;
            default:
                xu2.u(null, 2131742673, j41.b0(e8dVar), 2131623994, 36);
                return;
        }
    }
}
