package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class dvb implements pic {
    public final byte a;
    public final mwb b;

    public dvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.p1 = ((Float) obj).floatValue();
                mwbVar.z0.invalidate();
                mwbVar.X0();
                return;
            case 1:
                mwbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                mwbVar.W1 = true;
                mwbVar.m1(true);
                mwbVar.V1 = false;
                return;
            default:
                mwbVar.Y0((xh1) obj);
                return;
        }
    }
}
