package defpackage;
public abstract class kzd {
    public static final ezd a;
    public static final ezd b;

    static {
        ezd ezdVar = null;
        try {
            ezdVar = (ezd) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ezdVar;
        b = new Object();
    }
}
