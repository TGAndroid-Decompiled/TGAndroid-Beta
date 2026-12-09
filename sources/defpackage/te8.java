package defpackage;
public final class te8 implements zu7 {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public te8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                if (i == 324) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    String[] strArr = (String[]) objArr[1];
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == i3) {
                        glc glcVar = (glc) obj2;
                        if (glcVar != null) {
                            glcVar.a(iArr);
                        }
                        dv7.e().n(((zu7[]) obj)[0], 324);
                        return;
                    }
                    return;
                }
                return;
            default:
                jl9 c0 = jl9.c0(i3);
                if (c0 != null) {
                    ((dv7) obj2).n(this, 233);
                    ((xx9) obj).a(c0);
                    return;
                }
                return;
        }
    }
}
