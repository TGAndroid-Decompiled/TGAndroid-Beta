package defpackage;
public abstract class a19 extends ga1 implements i06 {
    public final boolean a;

    public a19(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a19.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final i06 getReflected() {
        if (!this.a) {
            f06 compute = compute();
            if (compute != this) {
                return (i06) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        kic.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final f06 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a19) {
            a19 a19Var = (a19) obj;
            if (getOwner().equals(a19Var.getOwner()) && getName().equals(a19Var.getName()) && getSignature().equals(a19Var.getSignature()) && vu5.a(getBoundReceiver(), a19Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof i06)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        f06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
