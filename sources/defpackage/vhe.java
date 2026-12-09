package defpackage;
public enum vhe {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(v8e.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);
    
    public final Class a;

    static {
        v8e v8eVar = v8e.c;
    }

    vhe(Class cls) {
        this.a = cls;
    }
}
