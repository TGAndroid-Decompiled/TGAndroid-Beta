package defpackage;
public abstract class ad9 extends uc1 implements ea6 {
    public final boolean a;

    public ad9(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad9.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final ea6 getReflected() {
        if (!this.a) {
            ba6 compute = compute();
            if (compute != this) {
                return (ea6) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        bid.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final ba6 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ad9) {
            ad9 ad9Var = (ad9) obj;
            if (getOwner().equals(ad9Var.getOwner()) && getName().equals(ad9Var.getName()) && getSignature().equals(ad9Var.getSignature()) && n46.a(getBoundReceiver(), ad9Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof ea6)) {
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
        ba6 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
