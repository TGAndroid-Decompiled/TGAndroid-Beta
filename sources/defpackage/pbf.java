package defpackage;
public abstract class pbf {
    public static int a(wsd wsdVar) {
        int i;
        int i2 = 0;
        for (Object obj : wsdVar) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }
}
