package defpackage;

import java.util.List;
import java.util.Map;
public interface o16 extends n16 {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    t16 getReturnType();

    List getTypeParameters();

    u16 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();
}
