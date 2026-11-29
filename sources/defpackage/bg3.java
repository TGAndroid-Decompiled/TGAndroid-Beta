package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
@Retention(RetentionPolicy.RUNTIME)
public @interface bg3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
