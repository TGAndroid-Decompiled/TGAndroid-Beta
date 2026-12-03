package defpackage;
public abstract class r19 extends sa1 implements b16 {
    public final boolean a;

    public r19(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r19.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final b16 getReflected() {
        if (!this.a) {
            y06 compute = compute();
            if (compute != this) {
                return (b16) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        qkc.e("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final y06 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r19) {
            r19 r19Var = (r19) obj;
            if (getOwner().equals(r19Var.getOwner()) && getName().equals(r19Var.getName()) && getSignature().equals(r19Var.getSignature()) && ov5.a(getBoundReceiver(), r19Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof b16)) {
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
        y06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
