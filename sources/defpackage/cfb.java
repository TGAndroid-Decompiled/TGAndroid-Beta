package defpackage;
public final class cfb implements Runnable {
    public final byte a;
    public final mfb b;

    public cfb(mfb mfbVar, byte b) {
        this.a = b;
        this.b = mfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mfb mfbVar = this.b;
        switch (b) {
            case 0:
                mfbVar.V = false;
                return;
            case 1:
                rfb rfbVar = mfbVar.a0;
                t31.h(rfbVar.c);
                super/*ky0*/.dismiss();
                return;
            case 2:
                mfbVar.w.setLoading(false);
                rfb rfbVar2 = mfbVar.a0;
                rfbVar2.A0();
                rfbVar2.h1.D(0);
                return;
            case 3:
                rfb rfbVar3 = mfbVar.a0;
                rfbVar3.C1 = 6;
                rfbVar3.h1.D(1);
                return;
            case 4:
                mfbVar.n.g(2);
                mfbVar.f.forceLayout();
                mfbVar.k();
                return;
            default:
                int i = mfbVar.a;
                rfb rfbVar4 = mfbVar.a0;
                if (i == 0) {
                    rfbVar4.dismiss();
                    return;
                } else {
                    rfbVar4.onBackPressed();
                    return;
                }
        }
    }
}
