package defpackage;
public enum mbe {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(m2e.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);
    
    public final Class a;

    static {
        m2e m2eVar = m2e.c;
    }

    mbe(Class cls) {
        this.a = cls;
    }
}
