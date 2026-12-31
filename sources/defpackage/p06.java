package defpackage;

import java.util.List;
import java.util.Map;
public interface p06 extends o06 {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    u06 getReturnType();

    List getTypeParameters();

    v06 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();
}
