package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class j8f extends ib4 {
    public final byte X;
    public final Object Y;

    public j8f() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final owa B1(int i) {
        switch (this.X) {
            case 2:
                owa owaVar = (owa) this.Y;
                owaVar.b = 100.0f;
                owaVar.a = 100.0f;
                return owaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(jj2 jj2Var, zh9 zh9Var, View view, v4 v4Var) {
        j75 j75Var;
        switch (this.X) {
            case 2:
                super.S(jj2Var, zh9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    j75Var = new j75(collectionItemInfo, (byte) 3);
                } else {
                    j75Var = null;
                }
                if (j75Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) j75Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(jj2Var, zh9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(zh9 zh9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((l8f) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(zh9Var);
            case 1:
                if (((l8f) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(zh9Var);
            default:
                return super.V0(zh9Var);
        }
    }

    @Override
    public final void y0(zh9 zh9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(zh9Var, iArr);
                iArr[1] = Math.max(iArr[1], rsa.a(1) << 1);
                return;
            default:
                super.y0(zh9Var, iArr);
                return;
        }
    }

    @Override
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    public j8f(l8f l8fVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = l8fVar;
    }
}
