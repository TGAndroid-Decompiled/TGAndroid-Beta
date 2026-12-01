package defpackage;
public abstract class qbf {
    public static int a(xsd xsdVar) {
        int i;
        int i2 = 0;
        for (Object obj : xsdVar) {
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
