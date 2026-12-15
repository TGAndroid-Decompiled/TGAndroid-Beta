package defpackage;
public enum qje {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(qae.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);
    
    public final Class a;

    static {
        qae qaeVar = qae.c;
    }

    qje(Class cls) {
        this.a = cls;
    }
}
