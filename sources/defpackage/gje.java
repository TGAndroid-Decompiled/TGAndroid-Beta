package defpackage;
public enum gje {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(gae.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);
    
    public final Class a;

    static {
        gae gaeVar = gae.c;
    }

    gje(Class cls) {
        this.a = cls;
    }
}
